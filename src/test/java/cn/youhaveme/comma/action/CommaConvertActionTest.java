package cn.youhaveme.comma.action;

import cn.youhaveme.comma.settings.CommaSettingsState;
import org.junit.Test;

import static cn.youhaveme.comma.action.CommaConvertAction.handleSelectedText;
import static org.junit.Assert.assertEquals;

public class CommaConvertActionTest {
    private final CommaSettingsState.State settings = new CommaSettingsState.State();

    /**
     * 验证 Windows 换行、空白行以及合并阈值两侧的默认格式。
     */
    @Test
    public void mergeOnlyValidLines() {
        assertEquals("('1', '2', '3');", handleSelectedText(" 1\r\n \t\r\n2\r\n\r\n3 ", settings));
        assertEquals("('1',\n '2',\n '3',\n '4');", handleSelectedText("1\n2\n3\n4\n", settings));
        assertEquals("", handleSelectedText(" \n\t\r\n　", settings));
    }

    /**
     * 验证字符串中的引号、逗号和括号不会被误判为已转换列表。
     */
    @Test
    public void escapeOnlyQuotedValues() {
        assertEquals("('O''Brien',\n 'A(''B',\n 'X'')',\n 'a,b');", handleSelectedText("O'Brien\nA('B\nX')\na,b", settings));
        settings.symbolCheckBoxSelected = false;
        settings.semicolonCheckBoxSelected = false;
        assertEquals("(1, 2)", handleSelectedText("1\n \n2", settings));
        assertEquals("(O'Brien)", handleSelectedText("O'Brien", settings));
    }

    /**
     * 验证带转义引号和不同数字格式的列表再次转换时保持不变。
     */
    @Test
    public void skipCompleteLists() {
        for (String input : new String[]{"('O''Brien',\n 'a,b', 'it''s');", "(1, 2);", "  (-1.2,\n +3, .5, 2e-3)  ", "('')", "(42)"}) {
            assertEquals(input, handleSelectedText(input, settings));
        }
        settings.symbolCheckBoxSelected = false;
        assertEquals("(1, 2);", handleSelectedText("(1, 2);", settings));
    }

    /**
     * 验证零阈值下保留换行，分号开关独立生效。
     */
    @Test
    public void preserveMultilineOutput() {
        settings.limitMergeLines = "0";
        settings.semicolonCheckBoxSelected = false;
        assertEquals("('A',\n 'B')", handleSelectedText("A\nB", settings));
    }

    /**
     * 验证大批量转换的内容和重复识别，防止正则递归导致栈溢出。
     */
    @Test
    public void convertLargeListTwice() {
        String result = handleSelectedText("O'Brien\n".repeat(50000), settings);
        assertEquals("('O''Brien'" + ",\n 'O''Brien'".repeat(49999) + ");", result);
        assertEquals(result, handleSelectedText(result, settings));
    }
}
