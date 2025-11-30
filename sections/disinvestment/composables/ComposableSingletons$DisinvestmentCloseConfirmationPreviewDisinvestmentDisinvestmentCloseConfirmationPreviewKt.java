package com.moneyfarm.sections.disinvestment.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreviewKt {
    public static final ComposableSingletons$DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreviewKt INSTANCE = new ComposableSingletons$DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$19762116 = ComposableLambdaKt.composableLambdaInstance(19762116, false, new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_19762116$lambda$0;
            lambda_19762116$lambda$0 = ComposableSingletons$DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreviewKt.lambda_19762116$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_19762116$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$19762116$app_playStoreRelease() {
        return lambda$19762116;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_19762116$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@783L39:DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreview.kt#vmrg1q");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(19762116, i, -1, "com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreviewKt.lambda$19762116.<anonymous> (DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreview.kt:14)");
            }
            DisinvestmentCloseConfirmationKt.DisinvestmentCloseConfirmationPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
