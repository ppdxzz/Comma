package cn.youhaveme.comma.settings;

import org.junit.Test;

import static org.junit.Assert.*;

public class CommaSettingsStateTest {
    /**
     * 验证合并行数的上下界和无效值。
     */
    @Test
    public void validateMergeLines() {
        assertTrue(CommaSettingsState.isValidMergeLines("0"));
        assertTrue(CommaSettingsState.isValidMergeLines("2147483647"));
        assertFalse(CommaSettingsState.isValidMergeLines(""));
        assertFalse(CommaSettingsState.isValidMergeLines("2147483648"));
        assertFalse(CommaSettingsState.isValidMergeLines("-1"));
    }

    /**
     * 验证加载旧配置时只修复无效行数，不覆盖用户的其他选项。
     */
    @Test
    public void repairInvalidStoredLimit() {
        CommaSettingsState service = new CommaSettingsState();
        CommaSettingsState.State state = new CommaSettingsState.State();
        state.symbolCheckBoxSelected = false;
        state.semicolonCheckBoxSelected = false;
        for (String invalid : new String[]{"", "2147483648", "-1", "abc"}) {
            state.limitMergeLines = invalid;
            service.loadState(state);
            assertEquals("3", service.getState().limitMergeLines);
            assertFalse(service.getState().symbolCheckBoxSelected);
            assertFalse(service.getState().semicolonCheckBoxSelected);
        }
        state.limitMergeLines = "0";
        service.loadState(state);
        assertEquals("0", service.getState().limitMergeLines);
    }
}
