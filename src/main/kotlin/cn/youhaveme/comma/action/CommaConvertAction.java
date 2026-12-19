package cn.youhaveme.comma.action;

import cn.youhaveme.comma.settings.CommaSettingsState;
import com.intellij.notification.Notification;
import com.intellij.notification.NotificationType;
import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.command.WriteCommandAction;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.editor.SelectionModel;
import com.intellij.openapi.ide.CopyPasteManager;
import com.intellij.openapi.progress.ProgressManager;
import com.intellij.util.concurrency.AppExecutorUtil;
import org.jetbrains.annotations.NotNull;

import java.awt.datatransfer.DataFlavor;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 查询值转 IN_SQL 插件
 * @author youhaveme.cn
 */
public class CommaConvertAction extends AnAction {
    // 只匹配完整的字符串或数值列表，重复部分使用占有量词，避免长列表递归回溯。
    private static final String SQL_VALUE = "(?:'(?:[^']++|'')*+'|[+-]?(?:\\d++(?:\\.\\d*+)?|\\.\\d++)(?:[eE][+-]?\\d++)?)";
    private static final Pattern CONVERTED_LIST = Pattern.compile("\\(\\s*" + SQL_VALUE + "(?:\\s*,\\s*" + SQL_VALUE + ")*+\\s*\\)\\s*;?");

    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        Editor editor = e.getData(CommonDataKeys.EDITOR);
        if (editor == null) {
            return;
        }
        SelectionModel selectionModel = editor.getSelectionModel();
        String selectedText = selectionModel.getSelectedText();
        String pendingText = selectedText == null ? CopyPasteManager.getInstance().getContents(DataFlavor.stringFlavor) : selectedText;
        if (pendingText == null || pendingText.isEmpty()) {
            return;
        }
        CommaSettingsState.State settings = Objects.requireNonNull(CommaSettingsState.getInstance().getState());
        String modifiedText;
        // 大文本交给可取消的后台任务，避免长时间占用编辑器事件线程。
        if (pendingText.length() >= 64 * 1024) {
            long stamp = editor.getDocument().getModificationStamp();
            int start = selectionModel.getSelectionStart();
            int end = selectionModel.getSelectionEnd();
            modifiedText = ProgressManager.getInstance().runProcessWithProgressSynchronously(() -> handleSelectedText(pendingText, settings), "Comma 正在转换文本", true, editor.getProject());
            // 等待期间文档、选区或插入位置发生变化时，放弃写回旧结果。
            if (editor.isDisposed() || stamp != editor.getDocument().getModificationStamp() || start != selectionModel.getSelectionStart() || end != selectionModel.getSelectionEnd()) {
                return;
            }
        } else {
            modifiedText = handleSelectedText(pendingText, settings);
        }
        if (modifiedText == null || modifiedText.isEmpty()) {
            return;
        }
        if (modifiedText.equals(pendingText)) {
            showNotification("", "重复转换", NotificationType.WARNING, true);
            return;
        }
        if (selectedText != null) {
            WriteCommandAction.runWriteCommandAction(editor.getProject(), () -> editor.getDocument().replaceString(selectionModel.getSelectionStart(), selectionModel.getSelectionEnd(), modifiedText));
        } else {
            WriteCommandAction.runWriteCommandAction(editor.getProject(), () -> editor.getDocument().insertString(editor.getCaretModel().getOffset(), modifiedText));
        }
    }

    /**
     * 弹框通知
     * @param title 标题
     * @param content 弹框内容
     * @param notificationType 弹框类型
     * @param isAutoClose 是否自动关闭
     */
    private void showNotification(String title, String content, NotificationType notificationType, boolean isAutoClose) {
        Notification notification = new Notification("Notice", title, content, notificationType);
        notification.notify(null);
        if (isAutoClose) {
            AppExecutorUtil.getAppScheduledExecutorService().schedule(notification::expire, 3, TimeUnit.SECONDS);
        }
    }

    /**
     * 已转换的列表原样返回，空白输入不产生结果，其余文本按有效行数决定是否合并。
     */
    static String handleSelectedText(String pendingText, CommaSettingsState.State settings) {
        if (CONVERTED_LIST.matcher(pendingText.strip()).matches()) {
            return pendingText;
        }
        Matcher lines = Pattern.compile(".+").matcher(pendingText);
        StringBuilder result = new StringBuilder("(");
        int count = 0;
        while (lines.find()) {
            ProgressManager.checkCanceled();
            String value = lines.group().strip();
            if (value.isEmpty()) {
                continue;
            }
            if (count > 0) {
                result.append(",\n ");
            }
            if (settings.symbolCheckBoxSelected) {
                result.append("'").append(value.replace("'", "''")).append("'");
            } else {
                result.append(value);
            }
            count++;
        }
        ProgressManager.checkCanceled();
        if (count == 0) {
            return "";
        }
        result.append(settings.semicolonCheckBoxSelected ? ");" : ")");
        return count > Integer.parseInt(settings.limitMergeLines) ? result.toString() : result.toString().replace("\n", "");
    }
}
