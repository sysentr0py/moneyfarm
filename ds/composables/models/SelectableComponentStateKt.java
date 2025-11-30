package com.moneyfarm.ds.composables.models;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.SelectableComponentState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectableComponentState.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0007¢\u0006\u0002\u0010\u0007\u001a\u0019\u0010\b\u001a\u00020\t*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"isSelectedOrPartial", "", "Lcom/moneyfarm/ds/composables/models/SelectableComponentState;", "backgroundColorFor", "Landroidx/compose/ui/graphics/Color;", "Lcom/moneyfarm/ds/composables/models/ActionCardStyle;", "state", "(Lcom/moneyfarm/ds/composables/models/ActionCardStyle;Lcom/moneyfarm/ds/composables/models/SelectableComponentState;Landroidx/compose/runtime/Composer;I)J", "cardBorderFor", "Lcom/moneyfarm/ds/composables/models/CardBorder;", "(Lcom/moneyfarm/ds/composables/models/ActionCardStyle;Lcom/moneyfarm/ds/composables/models/SelectableComponentState;Landroidx/compose/runtime/Composer;I)Lcom/moneyfarm/ds/composables/models/CardBorder;", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SelectableComponentStateKt {
    private static final boolean isSelectedOrPartial(SelectableComponentState selectableComponentState) {
        if (selectableComponentState == SelectableComponentState.Checkbox.Filled || selectableComponentState == SelectableComponentState.Checkbox.Partial || selectableComponentState == SelectableComponentState.RadioButton.Filled) {
            return true;
        }
        if (selectableComponentState == SelectableComponentState.Checkbox.Empty || selectableComponentState == SelectableComponentState.RadioButton.Empty) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final long backgroundColorFor(ActionCardStyle actionCardStyle, SelectableComponentState state, Composer composer, int i) {
        long background;
        Intrinsics.checkNotNullParameter(actionCardStyle, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        ComposerKt.sourceInformationMarkerStart(composer, 1285985576, "C(backgroundColorFor)N(state):SelectableComponentState.kt#513gic");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1285985576, i, -1, "com.moneyfarm.ds.composables.models.backgroundColorFor (SelectableComponentState.kt:30)");
        }
        if (isSelectedOrPartial(state)) {
            composer.startReplaceGroup(-1118438884);
            ComposerKt.sourceInformation(composer, "30@831L20");
            background = ActionCardStyleKt.selectedBackground(actionCardStyle, composer, i & 14);
        } else {
            composer.startReplaceGroup(-1118438060);
            ComposerKt.sourceInformation(composer, "30@857L12");
            background = ActionCardStyleKt.background(actionCardStyle, composer, i & 14);
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return background;
    }

    public static final CardBorder cardBorderFor(ActionCardStyle actionCardStyle, SelectableComponentState state, Composer composer, int i) {
        CardBorder border;
        Intrinsics.checkNotNullParameter(actionCardStyle, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        ComposerKt.sourceInformationMarkerStart(composer, 553653856, "C(cardBorderFor)N(state):SelectableComponentState.kt#513gic");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(553653856, i, -1, "com.moneyfarm.ds.composables.models.cardBorderFor (SelectableComponentState.kt:33)");
        }
        if (isSelectedOrPartial(state)) {
            composer.startReplaceGroup(-514585424);
            ComposerKt.sourceInformation(composer, "33@985L16");
            border = ActionCardStyleKt.selectedBorder(actionCardStyle, composer, i & 14);
        } else {
            composer.startReplaceGroup(-514584728);
            ComposerKt.sourceInformation(composer, "33@1007L8");
            border = ActionCardStyleKt.border(actionCardStyle, composer, i & 14);
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return border;
    }
}
