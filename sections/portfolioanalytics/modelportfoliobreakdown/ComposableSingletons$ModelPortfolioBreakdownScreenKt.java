package com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MockMviViewModel;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import com.moneyfarm.data.publicApi.ModelPortfolioBreakdownEntity;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdown;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelPortfolioBreakdownScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ModelPortfolioBreakdownScreenKt {
    public static final ComposableSingletons$ModelPortfolioBreakdownScreenKt INSTANCE = new ComposableSingletons$ModelPortfolioBreakdownScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$738967803 = ComposableLambdaKt.composableLambdaInstance(738967803, false, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ComposableSingletons$ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_738967803$lambda$0;
            lambda_738967803$lambda$0 = ComposableSingletons$ModelPortfolioBreakdownScreenKt.lambda_738967803$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_738967803$lambda$0;
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$200146063 = ComposableLambdaKt.composableLambdaInstance(200146063, false, new Function3() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ComposableSingletons$ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_200146063$lambda$1;
            lambda_200146063$lambda$1 = ComposableSingletons$ModelPortfolioBreakdownScreenKt.lambda_200146063$lambda$1((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_200146063$lambda$1;
        }
    });

    /* renamed from: lambda$-1812000135, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f757lambda$1812000135 = ComposableLambdaKt.composableLambdaInstance(-1812000135, false, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ComposableSingletons$ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1812000135$lambda$2;
            lambda__1812000135$lambda$2 = ComposableSingletons$ModelPortfolioBreakdownScreenKt.lambda__1812000135$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1812000135$lambda$2;
        }
    });

    /* renamed from: getLambda$-1812000135$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20437getLambda$1812000135$app_playStoreRelease() {
        return f757lambda$1812000135;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$200146063$app_playStoreRelease() {
        return lambda$200146063;
    }

    public final Function2<Composer, Integer, Unit> getLambda$738967803$app_playStoreRelease() {
        return lambda$738967803;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_738967803$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C67@3139L16:ModelPortfolioBreakdownScreen.kt#geipcj");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(738967803, i, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ComposableSingletons$ModelPortfolioBreakdownScreenKt.lambda$738967803.<anonymous> (ModelPortfolioBreakdownScreen.kt:67)");
            }
            NavBackButtonKt.NavCloseButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_200146063$lambda$1(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C141@5919L10:ModelPortfolioBreakdownScreen.kt#geipcj");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(200146063, i, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ComposableSingletons$ModelPortfolioBreakdownScreenKt.lambda$200146063.<anonymous> (ModelPortfolioBreakdownScreen.kt:141)");
            }
            SpacersKt.Spacer16(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1812000135$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C237@8983L2109:ModelPortfolioBreakdownScreen.kt#geipcj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1812000135, i, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ComposableSingletons$ModelPortfolioBreakdownScreenKt.lambda$-1812000135.<anonymous> (ModelPortfolioBreakdownScreen.kt:237)");
            }
            ModelPortfolioBreakdownScreenKt.ModelPortfolioBreakdownScreen(new MockMviViewModel(new ModelPortfolioBreakdown.State(new ModelPortfolioBreakdownEntity("Moneyfarm SIPP Balanced Fund", "documents/sipp/funds/balanced/kid.pdf", CollectionsKt.listOf((Object[]) new ModelPortfolioBreakdownEntity.Instrument[]{new ModelPortfolioBreakdownEntity.Instrument("cash-and-short-term-government-bonds", "L&G 0 to 5 year Gilt Index Fund", "documents/sipp/instruments/BS/kid.pdf", 0.1d), new ModelPortfolioBreakdownEntity.Instrument("developed-markets-equity", "BlackRock Aquila MSCI World", "documents/sipp/instruments/GB00BNBNW244/kid.pdf", 0.6d), new ModelPortfolioBreakdownEntity.Instrument("emerging-markets-equity", "L&G World Emerging Markets Index Fund", "documents/sipp/instruments/HN/kid.pdf", 0.15d), new ModelPortfolioBreakdownEntity.Instrument("investment-grade-corporate-bonds", "L&G Short Dated Sterling Corporate Bond Index Fund", "documents/sipp/instruments/CSAJ/kid.pdf", 0.15d)})), "gb-r5-c1-sipp-v2")), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
