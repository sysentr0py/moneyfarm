package com.moneyfarm.sections.portfolioanalytics.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PortfolioAnalyticsContent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PortfolioAnalyticsContentKt {
    public static final ComposableSingletons$PortfolioAnalyticsContentKt INSTANCE = new ComposableSingletons$PortfolioAnalyticsContentKt();
    private static Function2<Composer, Integer, Unit> lambda$1937264601 = ComposableLambdaKt.composableLambdaInstance(1937264601, false, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.ComposableSingletons$PortfolioAnalyticsContentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1937264601$lambda$0;
            lambda_1937264601$lambda$0 = ComposableSingletons$PortfolioAnalyticsContentKt.lambda_1937264601$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1937264601$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1252256448 = ComposableLambdaKt.composableLambdaInstance(1252256448, false, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.ComposableSingletons$PortfolioAnalyticsContentKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1252256448$lambda$1;
            lambda_1252256448$lambda$1 = ComposableSingletons$PortfolioAnalyticsContentKt.lambda_1252256448$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1252256448$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1007543156 = ComposableLambdaKt.composableLambdaInstance(1007543156, false, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.ComposableSingletons$PortfolioAnalyticsContentKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1007543156$lambda$2;
            lambda_1007543156$lambda$2 = ComposableSingletons$PortfolioAnalyticsContentKt.lambda_1007543156$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1007543156$lambda$2;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1007543156$app_playStoreRelease() {
        return lambda$1007543156;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1252256448$app_playStoreRelease() {
        return lambda$1252256448;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1937264601$app_playStoreRelease() {
        return lambda$1937264601;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1937264601$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C167@6286L38:PortfolioAnalyticsContent.kt#9ovmz3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1937264601, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.ComposableSingletons$PortfolioAnalyticsContentKt.lambda$1937264601.<anonymous> (PortfolioAnalyticsContent.kt:167)");
            }
            PortfolioAnalyticsContentKt.PortfolioAnalyticsContentSuccessData(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1252256448$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C192@7019L38:PortfolioAnalyticsContent.kt#9ovmz3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1252256448, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.ComposableSingletons$PortfolioAnalyticsContentKt.lambda$1252256448.<anonymous> (PortfolioAnalyticsContent.kt:192)");
            }
            PortfolioAnalyticsContentKt.PortfolioAnalyticsContentLoadingData(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1007543156$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C217@7788L36:PortfolioAnalyticsContent.kt#9ovmz3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1007543156, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.ComposableSingletons$PortfolioAnalyticsContentKt.lambda$1007543156.<anonymous> (PortfolioAnalyticsContent.kt:217)");
            }
            PortfolioAnalyticsContentKt.PortfolioAnalyticsContentErrorData(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
