package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PickPaymentMethodPreviewDefaultGroupPickPaymentMethodPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PickPaymentMethodPreviewDefaultGroupPickPaymentMethodPreviewKt {
    public static final ComposableSingletons$PickPaymentMethodPreviewDefaultGroupPickPaymentMethodPreviewKt INSTANCE = new ComposableSingletons$PickPaymentMethodPreviewDefaultGroupPickPaymentMethodPreviewKt();

    /* renamed from: lambda$-1409331946, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f486lambda$1409331946 = ComposableLambdaKt.composableLambdaInstance(-1409331946, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$PickPaymentMethodPreviewDefaultGroupPickPaymentMethodPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1409331946$lambda$0;
            lambda__1409331946$lambda$0 = ComposableSingletons$PickPaymentMethodPreviewDefaultGroupPickPaymentMethodPreviewKt.lambda__1409331946$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1409331946$lambda$0;
        }
    });

    /* renamed from: getLambda$-1409331946$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18286getLambda$1409331946$app_playStoreRelease() {
        return f486lambda$1409331946;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1409331946$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@710L26:PickPaymentMethodPreviewDefaultGroupPickPaymentMethodPreview.kt#14zc68");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1409331946, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$PickPaymentMethodPreviewDefaultGroupPickPaymentMethodPreviewKt.lambda$-1409331946.<anonymous> (PickPaymentMethodPreviewDefaultGroupPickPaymentMethodPreview.kt:14)");
            }
            RecurringPlanBottomSheetKt.PickPaymentMethodPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
