package com.moneyfarm.sections.instrument.discovery.advancedFilters;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFilterViewState;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilter;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilterGroup;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterListScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$FilterListScreenKt {
    public static final ComposableSingletons$FilterListScreenKt INSTANCE = new ComposableSingletons$FilterListScreenKt();

    /* renamed from: lambda$-1760884366, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f626lambda$1760884366 = ComposableLambdaKt.composableLambdaInstance(-1760884366, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ComposableSingletons$FilterListScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1760884366$lambda$20;
            lambda__1760884366$lambda$20 = ComposableSingletons$FilterListScreenKt.lambda__1760884366$lambda$20((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1760884366$lambda$20;
        }
    });

    /* renamed from: getLambda$-1760884366$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19337getLambda$1760884366$app_playStoreRelease() {
        return f626lambda$1760884366;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1760884366$lambda$20(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C180@7351L2,181@7378L2,182@7405L2,185@7526L2,186@7563L2,188@7644L2,187@7606L2,183@7435L14,184@7476L14,189@7668L2,172@7099L577:FilterListScreen.kt#kbvmi9");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1760884366, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.ComposableSingletons$FilterListScreenKt.lambda$-1760884366.<anonymous> (FilterListScreen.kt:172)");
            }
            AdvancedFilterViewState.FiltersReady filtersReady = new AdvancedFilterViewState.FiltersReady(new AdvancedFiltersState(AdvancedFiltersViewModel.INSTANCE.getALL_FILTERS$app_playStoreRelease(), MapsKt.emptyMap(), MapsKt.emptyMap()), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 7247156, "CC(remember):FilterListScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ComposableSingletons$FilterListScreenKt$$ExternalSyntheticLambda2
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
            ComposerKt.sourceInformationMarkerStart(composer, 7248020, "CC(remember):FilterListScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ComposableSingletons$FilterListScreenKt$$ExternalSyntheticLambda3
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
            ComposerKt.sourceInformationMarkerStart(composer, 7248884, "CC(remember):FilterListScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ComposableSingletons$FilterListScreenKt$$ExternalSyntheticLambda4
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
            ComposerKt.sourceInformationMarkerStart(composer, 7252756, "CC(remember):FilterListScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ComposableSingletons$FilterListScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function0 function04 = (Function0) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 7253940, "CC(remember):FilterListScreen.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ComposableSingletons$FilterListScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function0 function05 = (Function0) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 7256532, "CC(remember):FilterListScreen.kt#9igjgp");
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ComposableSingletons$FilterListScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            Function0 function06 = (Function0) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 7255316, "CC(remember):FilterListScreen.kt#9igjgp");
            Object rememberedValue7 = composer.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ComposableSingletons$FilterListScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            Function0 function07 = (Function0) rememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 7249856, "CC(remember):FilterListScreen.kt#9igjgp");
            Object rememberedValue8 = composer.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ComposableSingletons$FilterListScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit lambda__1760884366$lambda$20$lambda$15$lambda$14;
                        lambda__1760884366$lambda$20$lambda$15$lambda$14 = ComposableSingletons$FilterListScreenKt.lambda__1760884366$lambda$20$lambda$15$lambda$14((String) obj, (AdvancedFilter) obj2, ((Boolean) obj3).booleanValue());
                        return lambda__1760884366$lambda$20$lambda$15$lambda$14;
                    }
                };
                composer.updateRememberedValue(rememberedValue8);
            }
            Function3 function3 = (Function3) rememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 7251168, "CC(remember):FilterListScreen.kt#9igjgp");
            Object rememberedValue9 = composer.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ComposableSingletons$FilterListScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit lambda__1760884366$lambda$20$lambda$17$lambda$16;
                        lambda__1760884366$lambda$20$lambda$17$lambda$16 = ComposableSingletons$FilterListScreenKt.lambda__1760884366$lambda$20$lambda$17$lambda$16((String) obj, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        return lambda__1760884366$lambda$20$lambda$17$lambda$16;
                    }
                };
                composer.updateRememberedValue(rememberedValue9);
            }
            Function3 function32 = (Function3) rememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 7257300, "CC(remember):FilterListScreen.kt#9igjgp");
            Object rememberedValue10 = composer.rememberedValue();
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ComposableSingletons$FilterListScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1760884366$lambda$20$lambda$19$lambda$18;
                        lambda__1760884366$lambda$20$lambda$19$lambda$18 = ComposableSingletons$FilterListScreenKt.lambda__1760884366$lambda$20$lambda$19$lambda$18((AdvancedFilterGroup) obj);
                        return lambda__1760884366$lambda$20$lambda$19$lambda$18;
                    }
                };
                composer.updateRememberedValue(rememberedValue10);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FilterListScreenKt.FilterListLayout(filtersReady, function0, function02, function03, function04, function05, function06, function07, function3, function32, (Function1) rememberedValue10, composer, 920350128, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1760884366$lambda$20$lambda$15$lambda$14(String str, AdvancedFilter advancedFilter, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(advancedFilter, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1760884366$lambda$20$lambda$17$lambda$16(String str, float f, float f2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1760884366$lambda$20$lambda$19$lambda$18(AdvancedFilterGroup it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
