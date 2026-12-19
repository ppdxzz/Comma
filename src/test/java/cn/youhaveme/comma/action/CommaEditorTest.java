package cn.youhaveme.comma.action;

import cn.youhaveme.comma.settings.CommaSettingsConfigurable;
import cn.youhaveme.comma.settings.CommaSettingsState;
import com.intellij.openapi.ide.CopyPasteManager;
import com.intellij.openapi.options.ConfigurationException;
import com.intellij.testFramework.fixtures.BasePlatformTestCase;

import javax.swing.JTextField;
import java.awt.datatransfer.StringSelection;

public class CommaEditorTest extends BasePlatformTestCase {
    /**
     * 选区优先于剪贴板，空白选区不应意外插入剪贴板内容。
     */
    public void testSelection() {
        CopyPasteManager.getInstance().setContents(new StringSelection("clipboard"));
        myFixture.configureByText("query.txt", "IN <selection>O'Brien\nLi</selection> AND");
        myFixture.testAction(new CommaConvertAction());
        assertEquals("IN ('O''Brien', 'Li'); AND", myFixture.getEditor().getDocument().getText());
        myFixture.configureByText("blank.txt", "a<selection>   </selection>b");
        myFixture.testAction(new CommaConvertAction());
        assertEquals("a   b", myFixture.getEditor().getDocument().getText());
    }

    /**
     * 未选中文本时在光标处插入转换结果，保留前后内容。
     */
    public void testClipboard() {
        CopyPasteManager.getInstance().setContents(new StringSelection("1\r\n2"));
        myFixture.configureByText("query.txt", "IN <caret> -- end");
        myFixture.testAction(new CommaConvertAction());
        assertEquals("IN ('1', '2'); -- end", myFixture.getEditor().getDocument().getText());
    }

    /**
     * 验证超过后台处理阈值的选区仍能完整替换。
     */
    public void testLargeSelection() {
        myFixture.configureByText("query.txt", "<selection>" + "1001\n".repeat(15000) + "</selection>");
        myFixture.testAction(new CommaConvertAction());
        assertEquals("('1001'" + ",\n '1001'".repeat(14999) + ");", myFixture.getEditor().getDocument().getText());
    }

    /**
     * 验证设置页拒绝无效行数，保留原配置。
     */
    public void testInvalidSettings() {
        CommaSettingsConfigurable panel = new CommaSettingsConfigurable();
        panel.createComponent();
        try {
            panel.reset();
            JTextField field = (JTextField) panel.getPreferredFocusedComponent();
            String original = field.getText();
            for (String invalid : new String[]{"", "2147483648"}) {
                field.setText(invalid);
                try {
                    panel.apply();
                    fail("无效行数不应保存");
                } catch (ConfigurationException expected) {
                    assertEquals(original, CommaSettingsState.getInstance().getState().limitMergeLines);
                }
            }
        } finally {
            panel.disposeUIResources();
        }
    }

    /**
     * 重复触发时保留数值列表，避免向编辑器写入多余的括号。
     */
    public void testRepeatedConversion() {
        myFixture.configureByText("query.txt", "IN <selection>(1, 2);</selection>");
        myFixture.testAction(new CommaConvertAction());
        assertEquals("IN (1, 2);", myFixture.getEditor().getDocument().getText());
    }
}
