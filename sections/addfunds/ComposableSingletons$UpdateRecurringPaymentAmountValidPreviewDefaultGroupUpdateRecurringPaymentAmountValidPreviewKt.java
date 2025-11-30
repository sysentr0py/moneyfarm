package com.moneyfarm.sections.addfunds;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UpdateRecurringPaymentAmountValidPreviewDefaultGroupUpdateRecurringPaymentAmountValidPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$UpdateRecurringPaymentAmountValidPreviewDefaultGroupUpdateRecurringPaymentAmountValidPreviewKt {
    public static final ComposableSingletons$UpdateRecurringPaymentAmountValidPreviewDefaultGroupUpdateRecurringPaymentAmountValidPreviewKt INSTANCE = new ComposableSingletons$UpdateRecurringPaymentAmountValidPreviewDefaultGroupUpdateRecurringPaymentAmountValidPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$293063998 = ComposableLambdaKt.composableLambdaInstance(293063998, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$UpdateRecurringPaymentAmountValidPreviewDefaultGroupUpdateRecurringPaymentAmountValidPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_293063998$lambda$0;
            lambda_293063998$lambda$0 = ComposableSingletons$UpdateRecurringPaymentAmountValidPreviewDefaultGroupUpdateRecurringPaymentAmountValidPreviewKt.lambda_293063998$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_293063998$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$293063998$app_playStoreRelease() {
        return lambda$293063998;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_293063998$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@766L42:UpdateRecurringPaymentAmountValidPreviewDefaultGroupUpdateRecurringPaymentAmountValidPreview.kt#kpo5p4");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(293063998, i, -1, "com.moneyfarm.sections.addfunds.ComposableSingletons$UpdateRecurringPaymentAmountValidPreviewDefaultGroupUpdateRecurringPaymentAmountValidPreviewKt.lambda$293063998.<anonymous> (UpdateRecurringPaymentAmountValidPreviewDefaultGroupUpdateRecurringPaymentAmountValidPreview.kt:15)");
            }
            UpdateRecurringPaymentAmountScreenKt.UpdateRecurringPaymentAmountValidPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
