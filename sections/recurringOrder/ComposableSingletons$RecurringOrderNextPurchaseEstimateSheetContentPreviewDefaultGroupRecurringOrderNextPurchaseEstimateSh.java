package com.moneyfarm.sections.recurringOrder;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RecurringOrderNextPurchaseEstimateSheetContentPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetContentPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentPreviewKt {
    public static final ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetContentPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentPreviewKt INSTANCE = new ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetContentPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1332544426 = ComposableLambdaKt.composableLambdaInstance(1332544426, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetContentPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1332544426$lambda$0;
            lambda_1332544426$lambda$0 = ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetContentPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentPreviewKt.lambda_1332544426$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1332544426$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1332544426$app_playStoreRelease() {
        return lambda$1332544426;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1332544426$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@843L55:RecurringOrderNextPurchaseEstimateSheetContentPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentPreview.kt#hafpbo");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1332544426, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetContentPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentPreviewKt.lambda$1332544426.<anonymous> (RecurringOrderNextPurchaseEstimateSheetContentPreviewDefaultGroupRecurringOrderNextPurchaseEstimateSheetContentPreview.kt:15)");
            }
            RecurringOrderNextPurchaseEstimateSheetKt.RecurringOrderNextPurchaseEstimateSheetContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
