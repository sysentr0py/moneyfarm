package com.moneyfarm.sections.portfolioanalytics.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PortfolioAnalyticsScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PortfolioAnalyticsScreenKt {
    public static final ComposableSingletons$PortfolioAnalyticsScreenKt INSTANCE = new ComposableSingletons$PortfolioAnalyticsScreenKt();

    /* renamed from: lambda$-628124104, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f753lambda$628124104 = ComposableLambdaKt.composableLambdaInstance(-628124104, false, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.ComposableSingletons$PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__628124104$lambda$0;
            lambda__628124104$lambda$0 = ComposableSingletons$PortfolioAnalyticsScreenKt.lambda__628124104$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__628124104$lambda$0;
        }
    });

    /* renamed from: getLambda$-628124104$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20400getLambda$628124104$app_playStoreRelease() {
        return f753lambda$628124104;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__628124104$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C111@5116L16:PortfolioAnalyticsScreen.kt#9ovmz3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-628124104, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.ComposableSingletons$PortfolioAnalyticsScreenKt.lambda$-628124104.<anonymous> (PortfolioAnalyticsScreen.kt:111)");
            }
            NavBackButtonKt.NavCloseButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
