package com.moneyfarm.sections.disinvestment.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreview1Kt {
    public static final ComposableSingletons$DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreview1Kt INSTANCE = new ComposableSingletons$DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$882832274 = ComposableLambdaKt.composableLambdaInstance(882832274, false, new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_882832274$lambda$0;
            lambda_882832274$lambda$0 = ComposableSingletons$DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreview1Kt.lambda_882832274$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_882832274$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$882832274$app_playStoreRelease() {
        return lambda$882832274;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_882832274$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@784L39:DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreview1.kt#vmrg1q");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(882832274, i, -1, "com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreview1Kt.lambda$882832274.<anonymous> (DisinvestmentCloseConfirmationPreviewDisinvestmentDisinvestmentCloseConfirmationPreview1.kt:14)");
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
