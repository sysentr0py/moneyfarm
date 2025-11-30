package com.moneyfarm.sections.portfolio.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EsgScorePreviewPortfoliodetailsStatusEsgScorePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$EsgScorePreviewPortfoliodetailsStatusEsgScorePreviewKt {
    public static final ComposableSingletons$EsgScorePreviewPortfoliodetailsStatusEsgScorePreviewKt INSTANCE = new ComposableSingletons$EsgScorePreviewPortfoliodetailsStatusEsgScorePreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1867024459 = ComposableLambdaKt.composableLambdaInstance(1867024459, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$EsgScorePreviewPortfoliodetailsStatusEsgScorePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1867024459$lambda$0;
            lambda_1867024459$lambda$0 = ComposableSingletons$EsgScorePreviewPortfoliodetailsStatusEsgScorePreviewKt.lambda_1867024459$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1867024459$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1867024459$app_playStoreRelease() {
        return lambda$1867024459;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1867024459$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@697L17:EsgScorePreviewPortfoliodetailsStatusEsgScorePreview.kt#ah8cpx");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1867024459, i, -1, "com.moneyfarm.sections.portfolio.composables.ComposableSingletons$EsgScorePreviewPortfoliodetailsStatusEsgScorePreviewKt.lambda$1867024459.<anonymous> (EsgScorePreviewPortfoliodetailsStatusEsgScorePreview.kt:14)");
            }
            EsgScoreContentKt.EsgScorePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
