package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.paging.LoadState;
import androidx.paging.PagingData;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryParentModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: XOAllAssetsPage.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$XOAllAssetsPageKt {
    public static final ComposableSingletons$XOAllAssetsPageKt INSTANCE = new ComposableSingletons$XOAllAssetsPageKt();

    /* renamed from: lambda$-1969757524, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f620lambda$1969757524 = ComposableLambdaKt.composableLambdaInstance(-1969757524, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1969757524$lambda$0;
            lambda__1969757524$lambda$0 = ComposableSingletons$XOAllAssetsPageKt.lambda__1969757524$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1969757524$lambda$0;
        }
    });
    private static Function5<PaddingValues, LoadState.Error, Function0<Unit>, Composer, Integer, Unit> lambda$660046884 = ComposableLambdaKt.composableLambdaInstance(660046884, false, new Function5() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            Unit lambda_660046884$lambda$1;
            lambda_660046884$lambda$1 = ComposableSingletons$XOAllAssetsPageKt.lambda_660046884$lambda$1((PaddingValues) obj, (LoadState.Error) obj2, (Function0) obj3, (Composer) obj4, ((Integer) obj5).intValue());
            return lambda_660046884$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$596496137 = ComposableLambdaKt.composableLambdaInstance(596496137, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_596496137$lambda$14;
            lambda_596496137$lambda$14 = ComposableSingletons$XOAllAssetsPageKt.lambda_596496137$lambda$14((Composer) obj, ((Integer) obj2).intValue());
            return lambda_596496137$lambda$14;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$683765801 = ComposableLambdaKt.composableLambdaInstance(683765801, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_683765801$lambda$15;
            lambda_683765801$lambda$15 = ComposableSingletons$XOAllAssetsPageKt.lambda_683765801$lambda$15((Composer) obj, ((Integer) obj2).intValue());
            return lambda_683765801$lambda$15;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1594768533 = ComposableLambdaKt.composableLambdaInstance(1594768533, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1594768533$lambda$28;
            lambda_1594768533$lambda$28 = ComposableSingletons$XOAllAssetsPageKt.lambda_1594768533$lambda$28((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1594768533$lambda$28;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$955753909 = ComposableLambdaKt.composableLambdaInstance(955753909, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_955753909$lambda$29;
            lambda_955753909$lambda$29 = ComposableSingletons$XOAllAssetsPageKt.lambda_955753909$lambda$29((Composer) obj, ((Integer) obj2).intValue());
            return lambda_955753909$lambda$29;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$621645200 = ComposableLambdaKt.composableLambdaInstance(621645200, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_621645200$lambda$42;
            lambda_621645200$lambda$42 = ComposableSingletons$XOAllAssetsPageKt.lambda_621645200$lambda$42((Composer) obj, ((Integer) obj2).intValue());
            return lambda_621645200$lambda$42;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$708914864 = ComposableLambdaKt.composableLambdaInstance(708914864, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_708914864$lambda$43;
            lambda_708914864$lambda$43 = ComposableSingletons$XOAllAssetsPageKt.lambda_708914864$lambda$43((Composer) obj, ((Integer) obj2).intValue());
            return lambda_708914864$lambda$43;
        }
    });

    /* renamed from: getLambda$-1969757524$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19172getLambda$1969757524$app_playStoreRelease() {
        return f620lambda$1969757524;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1594768533$app_playStoreRelease() {
        return lambda$1594768533;
    }

    public final Function2<Composer, Integer, Unit> getLambda$596496137$app_playStoreRelease() {
        return lambda$596496137;
    }

    public final Function2<Composer, Integer, Unit> getLambda$621645200$app_playStoreRelease() {
        return lambda$621645200;
    }

    public final Function5<PaddingValues, LoadState.Error, Function0<Unit>, Composer, Integer, Unit> getLambda$660046884$app_playStoreRelease() {
        return lambda$660046884;
    }

    public final Function2<Composer, Integer, Unit> getLambda$683765801$app_playStoreRelease() {
        return lambda$683765801;
    }

    public final Function2<Composer, Integer, Unit> getLambda$708914864$app_playStoreRelease() {
        return lambda$708914864;
    }

    public final Function2<Composer, Integer, Unit> getLambda$955753909$app_playStoreRelease() {
        return lambda$955753909;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1969757524$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C149@6171L15:XOAllAssetsPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1969757524, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt.lambda$-1969757524.<anonymous> (XOAllAssetsPage.kt:149)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_660046884$lambda$1(PaddingValues padding, LoadState.Error unused$var$, Function0 retryPaging, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
        Intrinsics.checkNotNullParameter(retryPaging, "retryPaging");
        ComposerKt.sourceInformation(composer, "CN(padding,retryPaging)232@10304L159:XOAllAssetsPage.kt#6i9sck");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(660046884, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt.lambda$660046884.<anonymous> (XOAllAssetsPage.kt:232)");
        }
        XOPageCommonUI.INSTANCE.ErrorScreen(PaddingKt.padding(Modifier.INSTANCE, padding), retryPaging, composer, ((i >> 3) & b.p) | 384, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_683765801$lambda$15(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C374@16288L452:XOAllAssetsPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(683765801, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt.lambda$683765801.<anonymous> (XOAllAssetsPage.kt:374)");
            }
            SmithersContextKt.SmithersContext(null, lambda$596496137, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_596496137$lambda$14(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C379@16513L11,380@16564L2,381@16604L2,382@16639L2,383@16678L2,384@16714L2,375@16318L412:XOAllAssetsPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(596496137, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt.lambda$596496137.<anonymous> (XOAllAssetsPage.kt:375)");
            }
            LiveDataResult.Loading loading = new LiveDataResult.Loading(false, null, 3, null);
            ComposerKt.sourceInformationMarkerStart(composer, 2002143988, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit lambda_596496137$lambda$14$lambda$3$lambda$2;
                        lambda_596496137$lambda$14$lambda$3$lambda$2 = ComposableSingletons$XOAllAssetsPageKt.lambda_596496137$lambda$14$lambda$3$lambda$2((AssetTypeEntity) obj, (XOFiltersUIModel) obj2);
                        return lambda_596496137$lambda$14$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function2 function2 = (Function2) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 2002145611, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_596496137$lambda$14$lambda$5$lambda$4;
                        lambda_596496137$lambda$14$lambda$5$lambda$4 = ComposableSingletons$XOAllAssetsPageKt.lambda_596496137$lambda$14$lambda$5$lambda$4((AssetTypeEntity) obj);
                        return lambda_596496137$lambda$14$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 2002146891, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_596496137$lambda$14$lambda$7$lambda$6;
                        lambda_596496137$lambda$14$lambda$7$lambda$6 = ComposableSingletons$XOAllAssetsPageKt.lambda_596496137$lambda$14$lambda$7$lambda$6((String) obj);
                        return lambda_596496137$lambda$14$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function1 function12 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 2002148011, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function0 function0 = (Function0) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 2002149259, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_596496137$lambda$14$lambda$11$lambda$10;
                        lambda_596496137$lambda$14$lambda$11$lambda$10 = ComposableSingletons$XOAllAssetsPageKt.lambda_596496137$lambda$14$lambda$11$lambda$10((AssetTypeEntity) obj);
                        return lambda_596496137$lambda$14$lambda$11$lambda$10;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function1 function13 = (Function1) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 2002150411, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            XOAllAssetsPageKt.XOAllAssetsPageLayout(null, loading, "All Assets", true, function2, function1, function12, function0, function13, (Function0) rememberedValue6, composer, 920350080, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_596496137$lambda$14$lambda$3$lambda$2(AssetTypeEntity assetTypeEntity, XOFiltersUIModel xOFiltersUIModel) {
        Intrinsics.checkNotNullParameter(xOFiltersUIModel, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_596496137$lambda$14$lambda$5$lambda$4(AssetTypeEntity assetTypeEntity) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_596496137$lambda$14$lambda$7$lambda$6(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_596496137$lambda$14$lambda$11$lambda$10(AssetTypeEntity assetTypeEntity) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_955753909$lambda$29(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C394@16897L485:XOAllAssetsPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(955753909, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt.lambda$955753909.<anonymous> (XOAllAssetsPage.kt:394)");
            }
            SmithersContextKt.SmithersContext(null, lambda$1594768533, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1594768533$lambda$28(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C399@17155L11,400@17206L2,401@17246L2,402@17281L2,403@17320L2,404@17356L2,395@16927L445:XOAllAssetsPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1594768533, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt.lambda$1594768533.<anonymous> (XOAllAssetsPage.kt:395)");
            }
            LiveDataResult.ErrorException errorException = new LiveDataResult.ErrorException(new Exception("Network error"));
            ComposerKt.sourceInformationMarkerStart(composer, -730756704, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit lambda_1594768533$lambda$28$lambda$17$lambda$16;
                        lambda_1594768533$lambda$28$lambda$17$lambda$16 = ComposableSingletons$XOAllAssetsPageKt.lambda_1594768533$lambda$28$lambda$17$lambda$16((AssetTypeEntity) obj, (XOFiltersUIModel) obj2);
                        return lambda_1594768533$lambda$28$lambda$17$lambda$16;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function2 function2 = (Function2) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -730755081, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1594768533$lambda$28$lambda$19$lambda$18;
                        lambda_1594768533$lambda$28$lambda$19$lambda$18 = ComposableSingletons$XOAllAssetsPageKt.lambda_1594768533$lambda$28$lambda$19$lambda$18((AssetTypeEntity) obj);
                        return lambda_1594768533$lambda$28$lambda$19$lambda$18;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -730753801, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1594768533$lambda$28$lambda$21$lambda$20;
                        lambda_1594768533$lambda$28$lambda$21$lambda$20 = ComposableSingletons$XOAllAssetsPageKt.lambda_1594768533$lambda$28$lambda$21$lambda$20((String) obj);
                        return lambda_1594768533$lambda$28$lambda$21$lambda$20;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function1 function12 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -730752681, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function0 function0 = (Function0) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -730751433, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1594768533$lambda$28$lambda$25$lambda$24;
                        lambda_1594768533$lambda$28$lambda$25$lambda$24 = ComposableSingletons$XOAllAssetsPageKt.lambda_1594768533$lambda$28$lambda$25$lambda$24((AssetTypeEntity) obj);
                        return lambda_1594768533$lambda$28$lambda$25$lambda$24;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function1 function13 = (Function1) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -730750281, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            XOAllAssetsPageKt.XOAllAssetsPageLayout(null, errorException, "All Assets", true, function2, function1, function12, function0, function13, (Function0) rememberedValue6, composer, 920350080, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1594768533$lambda$28$lambda$17$lambda$16(AssetTypeEntity assetTypeEntity, XOFiltersUIModel xOFiltersUIModel) {
        Intrinsics.checkNotNullParameter(xOFiltersUIModel, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1594768533$lambda$28$lambda$19$lambda$18(AssetTypeEntity assetTypeEntity) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1594768533$lambda$28$lambda$21$lambda$20(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1594768533$lambda$28$lambda$25$lambda$24(AssetTypeEntity assetTypeEntity) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_708914864$lambda$43(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C414@17560L1162:XOAllAssetsPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(708914864, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt.lambda$708914864.<anonymous> (XOAllAssetsPage.kt:414)");
            }
            SmithersContextKt.SmithersContext(null, lambda$621645200, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_621645200$lambda$42(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C431@18495L11,432@18546L2,433@18586L2,434@18621L2,435@18660L2,436@18696L2,415@17590L1122:XOAllAssetsPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(621645200, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt.lambda$621645200.<anonymous> (XOAllAssetsPage.kt:415)");
            }
            LiveDataResult.Success success = new LiveDataResult.Success(new XOPagingUIModel(CollectionsKt.listOf((Object[]) new XODiscoveryParentModel.AssetTypeConfig[]{new XODiscoveryParentModel.AssetTypeConfig(AssetTypeEntity.ETF, true), new XODiscoveryParentModel.AssetTypeConfig(AssetTypeEntity.STOCK, true), new XODiscoveryParentModel.AssetTypeConfig(AssetTypeEntity.BOND, false)}), AssetTypeEntity.ETF, FlowKt.flowOf(PagingData.INSTANCE.from(CollectionsKt.emptyList())), null, true));
            ComposerKt.sourceInformationMarkerStart(composer, 400612475, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit lambda_621645200$lambda$42$lambda$31$lambda$30;
                        lambda_621645200$lambda$42$lambda$31$lambda$30 = ComposableSingletons$XOAllAssetsPageKt.lambda_621645200$lambda$42$lambda$31$lambda$30((AssetTypeEntity) obj, (XOFiltersUIModel) obj2);
                        return lambda_621645200$lambda$42$lambda$31$lambda$30;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function2 function2 = (Function2) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 400614098, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_621645200$lambda$42$lambda$33$lambda$32;
                        lambda_621645200$lambda$42$lambda$33$lambda$32 = ComposableSingletons$XOAllAssetsPageKt.lambda_621645200$lambda$42$lambda$33$lambda$32((AssetTypeEntity) obj);
                        return lambda_621645200$lambda$42$lambda$33$lambda$32;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 400615378, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_621645200$lambda$42$lambda$35$lambda$34;
                        lambda_621645200$lambda$42$lambda$35$lambda$34 = ComposableSingletons$XOAllAssetsPageKt.lambda_621645200$lambda$42$lambda$35$lambda$34((String) obj);
                        return lambda_621645200$lambda$42$lambda$35$lambda$34;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function1 function12 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 400616498, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function0 function0 = (Function0) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 400617746, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_621645200$lambda$42$lambda$39$lambda$38;
                        lambda_621645200$lambda$42$lambda$39$lambda$38 = ComposableSingletons$XOAllAssetsPageKt.lambda_621645200$lambda$42$lambda$39$lambda$38((AssetTypeEntity) obj);
                        return lambda_621645200$lambda$42$lambda$39$lambda$38;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function1 function13 = (Function1) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 400618898, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsPageKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            XOAllAssetsPageKt.XOAllAssetsPageLayout(null, success, "ETFs", true, function2, function1, function12, function0, function13, (Function0) rememberedValue6, composer, 920350080, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_621645200$lambda$42$lambda$31$lambda$30(AssetTypeEntity assetTypeEntity, XOFiltersUIModel xOFiltersUIModel) {
        Intrinsics.checkNotNullParameter(xOFiltersUIModel, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_621645200$lambda$42$lambda$33$lambda$32(AssetTypeEntity assetTypeEntity) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_621645200$lambda$42$lambda$35$lambda$34(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_621645200$lambda$42$lambda$39$lambda$38(AssetTypeEntity assetTypeEntity) {
        return Unit.INSTANCE;
    }
}
