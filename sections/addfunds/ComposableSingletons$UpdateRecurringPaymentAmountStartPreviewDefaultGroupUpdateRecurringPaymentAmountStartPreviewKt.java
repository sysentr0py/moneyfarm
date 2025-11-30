package com.moneyfarm.sections.addfunds;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UpdateRecurringPaymentAmountStartPreviewDefaultGroupUpdateRecurringPaymentAmountStartPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$UpdateRecurringPaymentAmountStartPreviewDefaultGroupUpdateRecurringPaymentAmountStartPreviewKt {
    public static final ComposableSingletons$UpdateRecurringPaymentAmountStartPreviewDefaultGroupUpdateRecurringPaymentAmountStartPreviewKt INSTANCE = new ComposableSingletons$UpdateRecurringPaymentAmountStartPreviewDefaultGroupUpdateRecurringPaymentAmountStartPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1080912342 = ComposableLambdaKt.composableLambdaInstance(1080912342, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$UpdateRecurringPaymentAmountStartPreviewDefaultGroupUpdateRecurringPaymentAmountStartPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1080912342$lambda$0;
            lambda_1080912342$lambda$0 = ComposableSingletons$UpdateRecurringPaymentAmountStartPreviewDefaultGroupUpdateRecurringPaymentAmountStartPreviewKt.lambda_1080912342$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1080912342$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1080912342$app_playStoreRelease() {
        return lambda$1080912342;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1080912342$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@766L42:UpdateRecurringPaymentAmountStartPreviewDefaultGroupUpdateRecurringPaymentAmountStartPreview.kt#kpo5p4");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1080912342, i, -1, "com.moneyfarm.sections.addfunds.ComposableSingletons$UpdateRecurringPaymentAmountStartPreviewDefaultGroupUpdateRecurringPaymentAmountStartPreviewKt.lambda$1080912342.<anonymous> (UpdateRecurringPaymentAmountStartPreviewDefaultGroupUpdateRecurringPaymentAmountStartPreview.kt:15)");
            }
            UpdateRecurringPaymentAmountScreenKt.UpdateRecurringPaymentAmountStartPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
