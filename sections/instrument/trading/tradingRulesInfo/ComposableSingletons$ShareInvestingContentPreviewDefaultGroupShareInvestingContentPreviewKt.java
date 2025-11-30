package com.moneyfarm.sections.instrument.trading.tradingRulesInfo;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ShareInvestingContentPreviewDefaultGroupShareInvestingContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ShareInvestingContentPreviewDefaultGroupShareInvestingContentPreviewKt {
    public static final ComposableSingletons$ShareInvestingContentPreviewDefaultGroupShareInvestingContentPreviewKt INSTANCE = new ComposableSingletons$ShareInvestingContentPreviewDefaultGroupShareInvestingContentPreviewKt();

    /* renamed from: lambda$-1652465357, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f686lambda$1652465357 = ComposableLambdaKt.composableLambdaInstance(-1652465357, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$ShareInvestingContentPreviewDefaultGroupShareInvestingContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1652465357$lambda$0;
            lambda__1652465357$lambda$0 = ComposableSingletons$ShareInvestingContentPreviewDefaultGroupShareInvestingContentPreviewKt.lambda__1652465357$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1652465357$lambda$0;
        }
    });

    /* renamed from: getLambda$-1652465357$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19803getLambda$1652465357$app_playStoreRelease() {
        return f686lambda$1652465357;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1652465357$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@756L30:ShareInvestingContentPreviewDefaultGroupShareInvestingContentPreview.kt#2zv6bh");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1652465357, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$ShareInvestingContentPreviewDefaultGroupShareInvestingContentPreviewKt.lambda$-1652465357.<anonymous> (ShareInvestingContentPreviewDefaultGroupShareInvestingContentPreview.kt:14)");
            }
            TradingRulesInfoSheetContentKt.ShareInvestingContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
