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

/* compiled from: FilterAssetClassDetail.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$FilterAssetClassDetailKt {
    public static final ComposableSingletons$FilterAssetClassDetailKt INSTANCE = new ComposableSingletons$FilterAssetClassDetailKt();
    private static Function2<Composer, Integer, Unit> lambda$728102735 = ComposableLambdaKt.composableLambdaInstance(728102735, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$FilterAssetClassDetailKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_728102735$lambda$8;
            lambda_728102735$lambda$8 = ComposableSingletons$FilterAssetClassDetailKt.lambda_728102735$lambda$8((Composer) obj, ((Integer) obj2).intValue());
            return lambda_728102735$lambda$8;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$728102735$app_playStoreRelease() {
        return lambda$728102735;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_728102735$lambda$8(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C204@9097L2,205@9124L2,206@9151L2,207@9181L14,196@8833L368:FilterAssetClassDetail.kt#imud0d");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(728102735, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$FilterAssetClassDetailKt.lambda$728102735.<anonymous> (FilterAssetClassDetail.kt:196)");
            }
            AdvancedFilterViewState.FiltersReady filtersReady = new AdvancedFilterViewState.FiltersReady(new AdvancedFiltersState(AdvancedFiltersViewModel.INSTANCE.getALL_FILTERS$app_playStoreRelease(), MapsKt.emptyMap(), MapsKt.emptyMap()), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -372932271, "CC(remember):FilterAssetClassDetail.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$FilterAssetClassDetailKt$$ExternalSyntheticLambda1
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
            ComposerKt.sourceInformationMarkerStart(composer, -372931407, "CC(remember):FilterAssetClassDetail.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$FilterAssetClassDetailKt$$ExternalSyntheticLambda2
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
            ComposerKt.sourceInformationMarkerStart(composer, -372930543, "CC(remember):FilterAssetClassDetail.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$FilterAssetClassDetailKt$$ExternalSyntheticLambda3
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
            ComposerKt.sourceInformationMarkerStart(composer, -372929571, "CC(remember):FilterAssetClassDetail.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.ComposableSingletons$FilterAssetClassDetailKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit lambda_728102735$lambda$8$lambda$7$lambda$6;
                        lambda_728102735$lambda$8$lambda$7$lambda$6 = ComposableSingletons$FilterAssetClassDetailKt.lambda_728102735$lambda$8$lambda$7$lambda$6((String) obj, (AdvancedFilter) obj2, ((Boolean) obj3).booleanValue());
                        return lambda_728102735$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FilterAssetClassDetailKt.FilterAssetClassDetailLayout(filtersReady, function0, function02, function03, (Function3) rememberedValue4, composer, 28080);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_728102735$lambda$8$lambda$7$lambda$6(String str, AdvancedFilter advancedFilter, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(advancedFilter, "<unused var>");
        return Unit.INSTANCE;
    }
}
