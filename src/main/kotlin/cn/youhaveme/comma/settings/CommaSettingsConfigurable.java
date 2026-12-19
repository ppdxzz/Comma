package cn.youhaveme.comma.settings;

import com.intellij.openapi.options.Configurable;
import com.intellij.openapi.options.ConfigurationException;
import com.intellij.openapi.util.NlsContexts;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.util.Objects;

/**
 * Provides controller functionality for application settings.
 */
public class CommaSettingsConfigurable implements Configurable {
    private CommaSettingsComponent commaSettingsComponent;

    @Override
    public @NlsContexts.ConfigurableName String getDisplayName() {
        return "Comma";
    }

    @Override
    public @Nullable JComponent getPreferredFocusedComponent() {
        return commaSettingsComponent.getPreferredFocusedComponent();
    }

    @Override
    public @Nullable JComponent createComponent() {
        commaSettingsComponent = new CommaSettingsComponent();
        return commaSettingsComponent.getPanel();
    }

    @Override
    public boolean isModified() {
        CommaSettingsState.State settings = Objects.requireNonNull(CommaSettingsState.getInstance().getState());
        boolean modified = !commaSettingsComponent.getLimitMergeLinesText().equals(settings.limitMergeLines);
        modified |= commaSettingsComponent.getSymbolCheckBoxSelected() != settings.symbolCheckBoxSelected;
        modified |= commaSettingsComponent.getSemicolonCheckBoxSelected() != settings.semicolonCheckBoxSelected;
        return modified;
    }

    @Override
    public void apply() throws ConfigurationException {
        String limitMergeLines = commaSettingsComponent.getLimitMergeLinesText();
        if (!CommaSettingsState.isValidMergeLines(limitMergeLines)) {
            throw new ConfigurationException("合并行数必须是 0 到 " + Integer.MAX_VALUE + " 之间的整数。");
        }
        CommaSettingsState.State settings = Objects.requireNonNull(CommaSettingsState.getInstance().getState());
        settings.limitMergeLines = limitMergeLines;
        settings.symbolCheckBoxSelected = commaSettingsComponent.getSymbolCheckBoxSelected();
        settings.semicolonCheckBoxSelected = commaSettingsComponent.getSemicolonCheckBoxSelected();
    }

    @Override
    public void reset() {
        CommaSettingsState.State settings = Objects.requireNonNull(CommaSettingsState.getInstance().getState());
        commaSettingsComponent.setLimitMergeLinesText(settings.limitMergeLines);
        commaSettingsComponent.setSymbolCheckBoxSelected(settings.symbolCheckBoxSelected);
        commaSettingsComponent.setSemicolonCheckBoxSelected(settings.semicolonCheckBoxSelected);
    }

    @Override
    public void disposeUIResources() {
        commaSettingsComponent = null;
    }
}
