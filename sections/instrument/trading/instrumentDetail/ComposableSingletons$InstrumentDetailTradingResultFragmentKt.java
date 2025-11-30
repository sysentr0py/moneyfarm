package com.moneyfarm.sections.instrument.trading.instrumentDetail;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: InstrumentDetailTradingResultFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentDetailTradingResultFragmentKt {
    public static final ComposableSingletons$InstrumentDetailTradingResultFragmentKt INSTANCE = new ComposableSingletons$InstrumentDetailTradingResultFragmentKt();
    private static Function2<Composer, Integer, Unit> lambda$2120948338 = ComposableLambdaKt.composableLambdaInstance(2120948338, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.ComposableSingletons$InstrumentDetailTradingResultFragmentKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2120948338$lambda$2;
            lambda_2120948338$lambda$2 = ComposableSingletons$InstrumentDetailTradingResultFragmentKt.lambda_2120948338$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2120948338$lambda$2;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2120948338$app_playStoreRelease() {
        return lambda$2120948338;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2120948338$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C227@9462L2,218@9057L407:InstrumentDetailTradingResultFragment.kt#s30l2p");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2120948338, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.ComposableSingletons$InstrumentDetailTradingResultFragmentKt.lambda$2120948338.<anonymous> (InstrumentDetailTradingResultFragment.kt:218)");
            }
            String m15392getPortfolioAssetsInstrumentTradingPollingTitleJxLJQgU = MfSSmithersKey.INSTANCE.m15392getPortfolioAssetsInstrumentTradingPollingTitleJxLJQgU();
            LottieAnimationParam[] lottieAnimationParamArr = new LottieAnimationParam[0];
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1878099500, "CC(remember):InstrumentDetailTradingResultFragment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.ComposableSingletons$InstrumentDetailTradingResultFragmentKt$$ExternalSyntheticLambda0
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
            InstrumentDetailTradingResultFragmentKt.m19588InstrumentDetailTradingContentYLxRjrI(m15392getPortfolioAssetsInstrumentTradingPollingTitleJxLJQgU, -1, lottieAnimationParamArr, "Subtitle", "Caption", "Info text", "Button Text", primary, (Function0) rememberedValue, composer, (ButtonSimpleStyle.Primary.$stable << 21) | 102460464);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
