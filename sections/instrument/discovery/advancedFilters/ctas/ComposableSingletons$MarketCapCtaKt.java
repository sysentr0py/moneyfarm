package com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.FilterInfoMessage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: MarketCapCta.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$MarketCapCtaKt {
    public static final ComposableSingletons$MarketCapCtaKt INSTANCE = new ComposableSingletons$MarketCapCtaKt();
    private static Function2<Composer, Integer, Unit> lambda$352683128 = ComposableLambdaKt.composableLambdaInstance(352683128, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.ComposableSingletons$MarketCapCtaKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_352683128$lambda$2;
            lambda_352683128$lambda$2 = ComposableSingletons$MarketCapCtaKt.lambda_352683128$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_352683128$lambda$2;
        }
    });

    /* renamed from: lambda$-912915048, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f641lambda$912915048 = ComposableLambdaKt.composableLambdaInstance(-912915048, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.ComposableSingletons$MarketCapCtaKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__912915048$lambda$3;
            lambda__912915048$lambda$3 = ComposableSingletons$MarketCapCtaKt.lambda__912915048$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda__912915048$lambda$3;
        }
    });

    /* renamed from: getLambda$-912915048$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19437getLambda$912915048$app_playStoreRelease() {
        return f641lambda$912915048;
    }

    public final Function2<Composer, Integer, Unit> getLambda$352683128$app_playStoreRelease() {
        return lambda$352683128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__912915048$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C142@5835L384:MarketCapCta.kt#lqp4ma");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-912915048, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.ComposableSingletons$MarketCapCtaKt.lambda$-912915048.<anonymous> (MarketCapCta.kt:142)");
            }
            SmithersContextKt.SmithersContext(null, lambda$352683128, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_352683128$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C149@6207L2,143@5865L344:MarketCapCta.kt#lqp4ma");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(352683128, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.ComposableSingletons$MarketCapCtaKt.lambda$352683128.<anonymous> (MarketCapCta.kt:143)");
            }
            FilterInfoMessage filterInfoMessage = new FilterInfoMessage(MfSSmithersKey.INSTANCE.m13573getDiscoverExecutionOnlySearchFilterMarketCapJxLJQgU(), MfSSmithersKey.INSTANCE.m13574getDiscoverExecutionOnlySearchFilterMarketCapInfoJxLJQgU(), MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), null);
            ComposerKt.sourceInformationMarkerStart(composer, -373918982, "CC(remember):MarketCapCta.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.ComposableSingletons$MarketCapCtaKt$$ExternalSyntheticLambda0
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
            MarketCapCtaKt.MarketCapCta(null, filterInfoMessage, (Function0) rememberedValue, composer, 384, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
