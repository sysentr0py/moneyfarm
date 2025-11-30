package com.moneyfarm.sections.recurringOrder;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RecurringOrderNextPurchaseEstimateSheetContentErrorPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentErrorPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetContentErrorPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentErrorPreviewKt {
    public static final ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetContentErrorPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentErrorPreviewKt INSTANCE = new ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetContentErrorPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentErrorPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$813141078 = ComposableLambdaKt.composableLambdaInstance(813141078, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetContentErrorPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentErrorPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_813141078$lambda$0;
            lambda_813141078$lambda$0 = ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetContentErrorPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentErrorPreviewKt.lambda_813141078$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_813141078$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$813141078$app_playStoreRelease() {
        return lambda$813141078;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_813141078$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@868L60:RecurringOrderNextPurchaseEstimateSheetContentErrorPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentErrorPreview.kt#hafpbo");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(813141078, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetContentErrorPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentErrorPreviewKt.lambda$813141078.<anonymous> (RecurringOrderNextPurchaseEstimateSheetContentErrorPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentErrorPreview.kt:15)");
            }
            RecurringOrderNextPurchaseEstimateSheetKt.RecurringOrderNextPurchaseEstimateSheetContentErrorPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
