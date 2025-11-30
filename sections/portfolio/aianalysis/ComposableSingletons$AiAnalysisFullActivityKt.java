package com.moneyfarm.sections.portfolio.aianalysis;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: AiAnalysisFullActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$AiAnalysisFullActivityKt {
    public static final ComposableSingletons$AiAnalysisFullActivityKt INSTANCE = new ComposableSingletons$AiAnalysisFullActivityKt();

    /* renamed from: lambda$-790909422, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f732lambda$790909422 = ComposableLambdaKt.composableLambdaInstance(-790909422, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisFullActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__790909422$lambda$0;
            lambda__790909422$lambda$0 = ComposableSingletons$AiAnalysisFullActivityKt.lambda__790909422$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__790909422$lambda$0;
        }
    });

    /* renamed from: lambda$-1172522654, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f731lambda$1172522654 = ComposableLambdaKt.composableLambdaInstance(-1172522654, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisFullActivityKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1172522654$lambda$1;
            lambda__1172522654$lambda$1 = ComposableSingletons$AiAnalysisFullActivityKt.lambda__1172522654$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1172522654$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$467872422 = ComposableLambdaKt.composableLambdaInstance(467872422, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisFullActivityKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_467872422$lambda$4;
            lambda_467872422$lambda$4 = ComposableSingletons$AiAnalysisFullActivityKt.lambda_467872422$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda_467872422$lambda$4;
        }
    });

    /* renamed from: getLambda$-1172522654$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20257getLambda$1172522654$app_playStoreRelease() {
        return f731lambda$1172522654;
    }

    /* renamed from: getLambda$-790909422$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20258getLambda$790909422$app_playStoreRelease() {
        return f732lambda$790909422;
    }

    public final Function2<Composer, Integer, Unit> getLambda$467872422$app_playStoreRelease() {
        return lambda$467872422;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1172522654$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C132@5466L88:AiAnalysisFullActivity.kt#f1cwjp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1172522654, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisFullActivityKt.lambda$-1172522654.<anonymous> (AiAnalysisFullActivity.kt:132)");
            }
            NavBackButtonKt.NavBackButton(null, f732lambda$790909422, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__790909422$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C133@5506L26:AiAnalysisFullActivity.kt#f1cwjp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-790909422, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisFullActivityKt.lambda$-790909422.<anonymous> (AiAnalysisFullActivity.kt:133)");
            }
            NavBackButtonKt.NavBackButtonDefaultIcon(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_467872422$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C231@9210L2,203@7891L1331:AiAnalysisFullActivity.kt#f1cwjp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(467872422, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisFullActivityKt.lambda$467872422.<anonymous> (AiAnalysisFullActivity.kt:203)");
            }
            Date date = new Date();
            ComposerKt.sourceInformationMarkerStart(composer, -1346126008, "CC(remember):AiAnalysisFullActivity.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisFullActivityKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AiAnalysisFullActivityKt.AiAnalysisFullScreen("# Portfolio Analysis\n\n## Performance Overview\nYour portfolio has shown strong performance over the last quarter, with a **12.5% increase** in overall value.\n\n## Key Insights\n- **Diversification**: Your portfolio is well-diversified across sectors\n- **Risk Level**: Currently at moderate risk, aligned with your profile\n- **Top Performers**: Technology and healthcare sectors leading gains\n\n## Recommendations\nConsider rebalancing to maintain optimal allocation.\n\n## Additional Details\nLorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.\n\n### Market Conditions\nCurrent market conditions are favorable for growth-oriented portfolios.\n\n### Risk Assessment\nYour current risk level is well-aligned with your investment goals and time horizon.", "05 Aug 2025", 3, date, "test-portfolio-id", (Function0) rememberedValue, composer, 221616);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
