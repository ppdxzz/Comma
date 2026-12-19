package cn.youhaveme.comma.settings;

import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.components.PersistentStateComponent;
import com.intellij.openapi.components.State;
import com.intellij.openapi.components.Storage;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Supports storing the application settings in a persistent way.
 * The {@link State} and {@link Storage} annotations define the name of the data and the file name where
 * these persistent application settings are stored.
 */
@State(
    name = "cn.youhaveme.comma.settings.CommaSettingsState",
    storages = @Storage("SdkSettingsPlugin.xml")
)
public class CommaSettingsState implements PersistentStateComponent<CommaSettingsState.State> {

    private static final String DEFAULT_MERGE_LINES = "3";

    public static class State {
        /**
         * 默认最大合并行数
         */
        @NonNls
        public String limitMergeLines = DEFAULT_MERGE_LINES;
        /**
         * 默认添加符号
         */
        public boolean symbolCheckBoxSelected = true;
        /**
         * 默认结尾添加分号
         */
        public boolean semicolonCheckBoxSelected = true;
    }

    private State appState = new State();

    public static CommaSettingsState getInstance() {
        return ApplicationManager.getApplication().getService(CommaSettingsState.class);
    }

    @Override
    public @Nullable CommaSettingsState.State getState() {
        return appState;
    }

    @Override
    public void loadState(@NotNull State state) {
        // 兼容旧版本已保存的空值和超出整数范围的行数。
        if (!isValidMergeLines(state.limitMergeLines)) {
            state.limitMergeLines = DEFAULT_MERGE_LINES;
        }
        appState = state;
    }

    /**
     * 合并行数允许为零，且必须能用整数表示。
     */
    static boolean isValidMergeLines(String text) {
        try {
            return Integer.parseInt(text) >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
