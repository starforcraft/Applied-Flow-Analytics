package com.ultramega.appliedflowanalytics.screen.sidebuttons;

import com.ultramega.appliedflowanalytics.container.AbstractFlowPartMenu;
import com.ultramega.appliedflowanalytics.container.FlowTerminalContainerMenu;
import com.ultramega.appliedflowanalytics.support.FlowSettings;

import static com.ultramega.appliedflowanalytics.part.FlowMonitorPart.VALUE_SCALE_TAG;

public final class ValueScaleSideButtonWidget extends FlowSideButtonWidget<ValueScale> {
    public ValueScaleSideButtonWidget(final AbstractFlowPartMenu<?> menu) {
        super(VALUE_SCALE_TAG, () -> menu.getConfigManager().getSetting(FlowSettings.VALUE_SCALE),
            value -> menu.setSetting(FlowSettings.VALUE_SCALE, value), ValueScale::next, null, ValueScale::getSprite);
    }

    public ValueScaleSideButtonWidget(final FlowTerminalContainerMenu menu) {
        super(VALUE_SCALE_TAG, menu::getValueScale, menu::setValueScale, ValueScale::next, null, ValueScale::getSprite);
    }
}
