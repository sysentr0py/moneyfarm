package com.moneyfarm.sections.instrument.discovery.advancedFilters.details;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFilterViewState;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersState;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersViewModel;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EtfIssuerClassDetail.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$EtfIssuerClassDetailKt {
    public static final ComposableSingletons$EtfIssuerClassDetailKt INSTANCE = new ComposableSingletons$EtfIssuerClassDetailKt();

    /* renamed from: lambda$-1352016793, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f643lambda$1352016793 = ComposableLambdaKt.composableLambdaInstance(-1352016793, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$EtfIssuerClassDetailKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1352016793$lambda$8;
            lambda__1352016793$lambda$8 = ComposableSingletons$EtfIssuerClassDetailKt.lambda__1352016793$lambda$8((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1352016793$lambda$8;
        }
    });

    /* renamed from: getLambda$-1352016793$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19451getLambda$1352016793$app_playStoreRelease() {
        return f643lambda$1352016793;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1352016793$lambda$8(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C207@9175L2,208@9202L2,209@9229L2,210@9259L14,199@8913L366:EtfIssuerClassDetail.kt#imud0d");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1352016793, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$EtfIssuerClassDetailKt.lambda$-1352016793.<anonymous> (EtfIssuerClassDetail.kt:199)");
            }
            AdvancedFilterViewState.FiltersReady filtersReady = new AdvancedFilterViewState.FiltersReady(new AdvancedFiltersState(AdvancedFiltersViewModel.INSTANCE.getETF_FILTERS$app_playStoreRelease(), MapsKt.emptyMap(), MapsKt.emptyMap()), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 2086961193, "CC(remember):EtfIssuerClassDetail.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$EtfIssuerClassDetailKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 2086962057, "CC(remember):EtfIssuerClassDetail.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$EtfIssuerClassDetailKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0 function02 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 2086962921, "CC(remember):EtfIssuerClassDetail.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$EtfIssuerClassDetailKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function0 function03 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 2086963893, "CC(remember):EtfIssuerClassDetail.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$EtfIssuerClassDetailKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit lambda__1352016793$lambda$8$lambda$7$lambda$6;
                        lambda__1352016793$lambda$8$lambda$7$lambda$6 = ComposableSingletons$EtfIssuerClassDetailKt.lambda__1352016793$lambda$8$lambda$7$lambda$6((String) obj, (AdvancedFilter) obj2, ((Boolean) obj3).booleanValue());
                        return lambda__1352016793$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EtfIssuerClassDetailKt.EtfIssuerClassDetailLayout(filtersReady, function0, function02, function03, (Function3) rememberedValue4, composer, 28080);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1352016793$lambda$8$lambda$7$lambda$6(String str, AdvancedFilter advancedFilter, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(advancedFilter, "<unused var>");
        return Unit.INSTANCE;
    }
}
