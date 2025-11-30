package com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ModelPortfolioBreakdownScreenPreviewDefaultGroupModelPortfolioBreakdownScreenPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ModelPortfolioBreakdownScreenPreviewDefaultGroupModelPortfolioBreakdownScreenPreviewKt {
    public static final ComposableSingletons$ModelPortfolioBreakdownScreenPreviewDefaultGroupModelPortfolioBreakdownScreenPreviewKt INSTANCE = new ComposableSingletons$ModelPortfolioBreakdownScreenPreviewDefaultGroupModelPortfolioBreakdownScreenPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$641173897 = ComposableLambdaKt.composableLambdaInstance(641173897, false, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ComposableSingletons$ModelPortfolioBreakdownScreenPreviewDefaultGroupModelPortfolioBreakdownScreenPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_641173897$lambda$0;
            lambda_641173897$lambda$0 = ComposableSingletons$ModelPortfolioBreakdownScreenPreviewDefaultGroupModelPortfolioBreakdownScreenPreviewKt.lambda_641173897$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_641173897$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$641173897$app_playStoreRelease() {
        return lambda$641173897;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_641173897$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@813L39:ModelPortfolioBreakdownScreenPreviewDefaultGroupModelPortfolioBreakdownScreenPreview.kt#geipcj");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(641173897, i, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ComposableSingletons$ModelPortfolioBreakdownScreenPreviewDefaultGroupModelPortfolioBreakdownScreenPreviewKt.lambda$641173897.<anonymous> (ModelPortfolioBreakdownScreenPreviewDefaultGroupModelPortfolioBreakdownScreenPreview.kt:14)");
            }
            ModelPortfolioBreakdownScreenKt.ModelPortfolioBreakdownScreen_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
