package com.moneyfarm.sections.pension.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PensionSippPlanPreviewDefaultGroupPensionSippPlanPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PensionSippPlanPreviewDefaultGroupPensionSippPlanPreviewKt {
    public static final ComposableSingletons$PensionSippPlanPreviewDefaultGroupPensionSippPlanPreviewKt INSTANCE = new ComposableSingletons$PensionSippPlanPreviewDefaultGroupPensionSippPlanPreviewKt();

    /* renamed from: lambda$-1962352220, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f712lambda$1962352220 = ComposableLambdaKt.composableLambdaInstance(-1962352220, false, new Function2() { // from class: com.moneyfarm.sections.pension.screens.ComposableSingletons$PensionSippPlanPreviewDefaultGroupPensionSippPlanPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1962352220$lambda$0;
            lambda__1962352220$lambda$0 = ComposableSingletons$PensionSippPlanPreviewDefaultGroupPensionSippPlanPreviewKt.lambda__1962352220$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1962352220$lambda$0;
        }
    });

    /* renamed from: getLambda$-1962352220$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20083getLambda$1962352220$app_playStoreRelease() {
        return f712lambda$1962352220;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1962352220$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@689L25:PensionSippPlanPreviewDefaultGroupPensionSippPlanPreview.kt#r5id9o");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1962352220, i, -1, "com.moneyfarm.sections.pension.screens.ComposableSingletons$PensionSippPlanPreviewDefaultGroupPensionSippPlanPreviewKt.lambda$-1962352220.<anonymous> (PensionSippPlanPreviewDefaultGroupPensionSippPlanPreview.kt:14)");
            }
            PensionComponentsKt.PensionSippPlan_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
