package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ManagePreviewDefaultGroupManagePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ManagePreviewDefaultGroupManagePreviewKt {
    public static final ComposableSingletons$ManagePreviewDefaultGroupManagePreviewKt INSTANCE = new ComposableSingletons$ManagePreviewDefaultGroupManagePreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$336760662 = ComposableLambdaKt.composableLambdaInstance(336760662, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$ManagePreviewDefaultGroupManagePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_336760662$lambda$0;
            lambda_336760662$lambda$0 = ComposableSingletons$ManagePreviewDefaultGroupManagePreviewKt.lambda_336760662$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_336760662$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$336760662$app_playStoreRelease() {
        return lambda$336760662;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_336760662$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@655L15:ManagePreviewDefaultGroupManagePreview.kt#14zc68");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(336760662, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$ManagePreviewDefaultGroupManagePreviewKt.lambda$336760662.<anonymous> (ManagePreviewDefaultGroupManagePreview.kt:14)");
            }
            RecurringPlanBottomSheetKt.ManagePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
