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

/* compiled from: CouponFrequencyClassDetail.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CouponFrequencyClassDetailKt {
    public static final ComposableSingletons$CouponFrequencyClassDetailKt INSTANCE = new ComposableSingletons$CouponFrequencyClassDetailKt();

    /* renamed from: lambda$-408531152, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f642lambda$408531152 = ComposableLambdaKt.composableLambdaInstance(-408531152, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$CouponFrequencyClassDetailKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__408531152$lambda$8;
            lambda__408531152$lambda$8 = ComposableSingletons$CouponFrequencyClassDetailKt.lambda__408531152$lambda$8((Composer) obj, ((Integer) obj2).intValue());
            return lambda__408531152$lambda$8;
        }
    });

    /* renamed from: getLambda$-408531152$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19448getLambda$408531152$app_playStoreRelease() {
        return f642lambda$408531152;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__408531152$lambda$8(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C207@9267L2,208@9294L2,209@9321L2,210@9351L14,199@8998L373:CouponFrequencyClassDetail.kt#imud0d");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-408531152, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$CouponFrequencyClassDetailKt.lambda$-408531152.<anonymous> (CouponFrequencyClassDetail.kt:199)");
            }
            AdvancedFilterViewState.FiltersReady filtersReady = new AdvancedFilterViewState.FiltersReady(new AdvancedFiltersState(AdvancedFiltersViewModel.INSTANCE.getBOND_FILTERS$app_playStoreRelease(), MapsKt.emptyMap(), MapsKt.emptyMap()), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1756404334, "CC(remember):CouponFrequencyClassDetail.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$CouponFrequencyClassDetailKt$$ExternalSyntheticLambda1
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
            ComposerKt.sourceInformationMarkerStart(composer, -1756403470, "CC(remember):CouponFrequencyClassDetail.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$CouponFrequencyClassDetailKt$$ExternalSyntheticLambda2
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
            ComposerKt.sourceInformationMarkerStart(composer, -1756402606, "CC(remember):CouponFrequencyClassDetail.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$CouponFrequencyClassDetailKt$$ExternalSyntheticLambda3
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
            ComposerKt.sourceInformationMarkerStart(composer, -1756401634, "CC(remember):CouponFrequencyClassDetail.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$CouponFrequencyClassDetailKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit lambda__408531152$lambda$8$lambda$7$lambda$6;
                        lambda__408531152$lambda$8$lambda$7$lambda$6 = ComposableSingletons$CouponFrequencyClassDetailKt.lambda__408531152$lambda$8$lambda$7$lambda$6((String) obj, (AdvancedFilter) obj2, ((Boolean) obj3).booleanValue());
                        return lambda__408531152$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CouponFrequencyClassDetailKt.CouponFrequencyClassDetailLayout(filtersReady, function0, function02, function03, (Function3) rememberedValue4, composer, 28080);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__408531152$lambda$8$lambda$7$lambda$6(String str, AdvancedFilter advancedFilter, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(advancedFilter, "<unused var>");
        return Unit.INSTANCE;
    }
}
