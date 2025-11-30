package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.guidedjourney.uimodel.UiStep;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Step.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Step", "", "modifier", "Landroidx/compose/ui/Modifier;", AnalyticsPropertyKeys.STEP, "Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep;Landroidx/compose/runtime/Composer;II)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class StepKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Step$lambda$0(Modifier modifier, UiStep uiStep, int i, int i2, Composer composer, int i3) {
        Step(modifier, uiStep, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void Step(final Modifier modifier, final UiStep step, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(step, "step");
        Composer startRestartGroup = composer.startRestartGroup(-122418422);
        ComposerKt.sourceInformation(startRestartGroup, "C(Step)N(modifier,step):Step.kt#6rgw39");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? startRestartGroup.changed(step) : startRestartGroup.changedInstance(step) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-122418422, i3, -1, "com.moneyfarm.sections.guidedjourney.composables.Step (Step.kt:7)");
            }
            if (step instanceof UiStep.StepWithInfo) {
                startRestartGroup.startReplaceGroup(-1679982630);
                ComposerKt.sourceInformation(startRestartGroup, "9@317L80");
                StepWithInfoKt.StepWithInfo(modifier, (UiStep.StepWithInfo) step, startRestartGroup, i3 & 14, 0);
                startRestartGroup.endReplaceGroup();
            } else if (step instanceof UiStep.StepWithOptionList) {
                startRestartGroup.startReplaceGroup(-1679978720);
                ComposerKt.sourceInformation(startRestartGroup, "14@439L86");
                StepWithOptionListKt.StepWithOptionList(modifier, (UiStep.StepWithOptionList) step, startRestartGroup, i3 & 14, 0);
                startRestartGroup.endReplaceGroup();
            } else {
                if (!(step instanceof UiStep.StepWithSummary)) {
                    startRestartGroup.startReplaceGroup(-1679983862);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(-1679974723);
                ComposerKt.sourceInformation(startRestartGroup, "19@564L83");
                StepWithSummaryKt.StepWithSummary(modifier, (UiStep.StepWithSummary) step, startRestartGroup, i3 & 14, 0);
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Step$lambda$0;
                    Step$lambda$0 = StepKt.Step$lambda$0(Modifier.this, step, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return Step$lambda$0;
                }
            });
        }
    }
}
