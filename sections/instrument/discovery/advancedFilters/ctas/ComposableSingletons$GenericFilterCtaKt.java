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

/* compiled from: GenericFilterCta.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$GenericFilterCtaKt {
    public static final ComposableSingletons$GenericFilterCtaKt INSTANCE = new ComposableSingletons$GenericFilterCtaKt();

    /* renamed from: lambda$-1175626266, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f640lambda$1175626266 = ComposableLambdaKt.composableLambdaInstance(-1175626266, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.ComposableSingletons$GenericFilterCtaKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1175626266$lambda$2;
            lambda__1175626266$lambda$2 = ComposableSingletons$GenericFilterCtaKt.lambda__1175626266$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1175626266$lambda$2;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1663076102 = ComposableLambdaKt.composableLambdaInstance(1663076102, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.ComposableSingletons$GenericFilterCtaKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1663076102$lambda$3;
            lambda_1663076102$lambda$3 = ComposableSingletons$GenericFilterCtaKt.lambda_1663076102$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1663076102$lambda$3;
        }
    });

    /* renamed from: getLambda$-1175626266$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19435getLambda$1175626266$app_playStoreRelease() {
        return f640lambda$1175626266;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1663076102$app_playStoreRelease() {
        return lambda$1663076102;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1663076102$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C49@1918L404:GenericFilterCta.kt#lqp4ma");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1663076102, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.ComposableSingletons$GenericFilterCtaKt.lambda$1663076102.<anonymous> (GenericFilterCta.kt:49)");
            }
            SmithersContextKt.SmithersContext(null, f640lambda$1175626266, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1175626266$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@2310L2,50@1948L364:GenericFilterCta.kt#lqp4ma");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1175626266, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.ComposableSingletons$GenericFilterCtaKt.lambda$-1175626266.<anonymous> (GenericFilterCta.kt:50)");
            }
            FilterInfoMessage filterInfoMessage = new FilterInfoMessage(MfSSmithersKey.INSTANCE.m13563getDiscoverExecutionOnlySearchFilterDividendYieldJxLJQgU(), MfSSmithersKey.INSTANCE.m13564xf664debc(), MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), null);
            ComposerKt.sourceInformationMarkerStart(composer, -200430744, "CC(remember):GenericFilterCta.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.ComposableSingletons$GenericFilterCtaKt$$ExternalSyntheticLambda0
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
            GenericFilterCtaKt.GenericFilterCta(null, filterInfoMessage, (Function0) rememberedValue, composer, 384, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
