package com.moneyfarm.sections.wizard.components.portfolioPreview.composables;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.domain.fees.FeesUtils;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPreviewExAnteBreakdownScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$PortfolioPreviewExAnteBreakdownScreenKt {
    public static final ComposableSingletons$PortfolioPreviewExAnteBreakdownScreenKt INSTANCE = new ComposableSingletons$PortfolioPreviewExAnteBreakdownScreenKt();

    /* renamed from: lambda$-1559103304, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f858lambda$1559103304 = ComposableLambdaKt.composableLambdaInstance(-1559103304, false, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.ComposableSingletons$PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1559103304$lambda$0;
            lambda__1559103304$lambda$0 = ComposableSingletons$PortfolioPreviewExAnteBreakdownScreenKt.lambda__1559103304$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1559103304$lambda$0;
        }
    });

    /* renamed from: lambda$-925428575, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f860lambda$925428575 = ComposableLambdaKt.composableLambdaInstance(-925428575, false, new Function3() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.ComposableSingletons$PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__925428575$lambda$1;
            lambda__925428575$lambda$1 = ComposableSingletons$PortfolioPreviewExAnteBreakdownScreenKt.lambda__925428575$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__925428575$lambda$1;
        }
    });

    /* renamed from: lambda$-494400335, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f859lambda$494400335 = ComposableLambdaKt.composableLambdaInstance(-494400335, false, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.ComposableSingletons$PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__494400335$lambda$2;
            lambda__494400335$lambda$2 = ComposableSingletons$PortfolioPreviewExAnteBreakdownScreenKt.lambda__494400335$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__494400335$lambda$2;
        }
    });

    /* renamed from: getLambda$-1559103304$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21157getLambda$1559103304$app_playStoreRelease() {
        return f858lambda$1559103304;
    }

    /* renamed from: getLambda$-494400335$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21158getLambda$494400335$app_playStoreRelease() {
        return f859lambda$494400335;
    }

    /* renamed from: getLambda$-925428575$app_playStoreRelease, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m21159getLambda$925428575$app_playStoreRelease() {
        return f860lambda$925428575;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1559103304$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C96@4380L15:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1559103304, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.ComposableSingletons$PortfolioPreviewExAnteBreakdownScreenKt.lambda$-1559103304.<anonymous> (PortfolioPreviewExAnteBreakdownScreen.kt:96)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__925428575$lambda$1(RowScope MfToolbar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MfToolbar, "$this$MfToolbar");
        ComposerKt.sourceInformation(composer, "C:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-925428575, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.ComposableSingletons$PortfolioPreviewExAnteBreakdownScreenKt.lambda$-925428575.<anonymous> (PortfolioPreviewExAnteBreakdownScreen.kt:98)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__494400335$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C420@16455L326:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-494400335, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.ComposableSingletons$PortfolioPreviewExAnteBreakdownScreenKt.lambda$-494400335.<anonymous> (PortfolioPreviewExAnteBreakdownScreen.kt:420)");
            }
            PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreen(PortfolioPreviewExAnteBreakdownScreenKt.portfolioPreviewExAnteBreakdownScreenData(), new FeesUtils.FeesUI.Success(new FeesTableBottomSheet.BottomSheetData(null, null, null, null, CollectionsKt.emptyList(), null, null, "", b.o, null)), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
