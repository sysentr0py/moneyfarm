package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.discovery.XOCollectionGroupUIModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import com.moneyfarm.sections.instrument.discovery.XOUIStateModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XOCollectionGroupPage.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\u000e\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u000f\"\u0015\u0010\t\u001a\u00020\n*\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"XOCollectionGroupPage", "", "navController", "Landroidx/navigation/NavController;", "parentViewModel", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;", "viewModel", "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupPageViewModel;", "(Landroidx/navigation/NavController;Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupPageViewModel;Landroidx/compose/runtime/Composer;I)V", "pageTitle", "", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$CollectionGroup;", "getPageTitle", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$CollectionGroup;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "CollectionsGridPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XOCollectionGroupPageKt {

    /* compiled from: XOCollectionGroupPage.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[XOCollectionGroupUIModel.Type.values().length];
            try {
                iArr[XOCollectionGroupUIModel.Type.Sectors.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XOCollectionGroupUIModel.Type.Geographies.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionsGridPreview$lambda$8(int i, Composer composer, int i2) {
        CollectionsGridPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOCollectionGroupPage$lambda$7(NavController navController, XODiscoveryParentViewModel xODiscoveryParentViewModel, XOCollectionGroupPageViewModel xOCollectionGroupPageViewModel, int i, Composer composer, int i2) {
        XOCollectionGroupPage(navController, xODiscoveryParentViewModel, xOCollectionGroupPageViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void XOCollectionGroupPage(final NavController navController, final XODiscoveryParentViewModel parentViewModel, final XOCollectionGroupPageViewModel viewModel, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(parentViewModel, "parentViewModel");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(531807733);
        ComposerKt.sourceInformation(startRestartGroup, "C(XOCollectionGroupPage)N(navController,parentViewModel,viewModel)35@1757L29,38@1821L200,46@2028L1191,37@1792L1427:XOCollectionGroupPage.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(navController) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(parentViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(viewModel) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(531807733, i2, -1, "com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPage (XOCollectionGroupPage.kt:34)");
            }
            XOPageCommonUI.INSTANCE.BindToParent(viewModel, parentViewModel, startRestartGroup, (i2 & b.p) | ((i2 >> 6) & 14) | 384);
            composer2 = startRestartGroup;
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(-961396714, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOCollectionGroupPage$lambda$1;
                    XOCollectionGroupPage$lambda$1 = XOCollectionGroupPageKt.XOCollectionGroupPage$lambda$1(XOCollectionGroupPageViewModel.this, (Composer) obj, ((Integer) obj2).intValue());
                    return XOCollectionGroupPage$lambda$1;
                }
            }, startRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-2043111491, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit XOCollectionGroupPage$lambda$6;
                    XOCollectionGroupPage$lambda$6 = XOCollectionGroupPageKt.XOCollectionGroupPage$lambda$6(XOCollectionGroupPageViewModel.this, parentViewModel, navController, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return XOCollectionGroupPage$lambda$6;
                }
            }, startRestartGroup, 54), composer2, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOCollectionGroupPage$lambda$7;
                    XOCollectionGroupPage$lambda$7 = XOCollectionGroupPageKt.XOCollectionGroupPage$lambda$7(NavController.this, parentViewModel, viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                    return XOCollectionGroupPage$lambda$7;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOCollectionGroupPage$lambda$1(final XOCollectionGroupPageViewModel xOCollectionGroupPageViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C43@1960L37,39@1835L176:XOCollectionGroupPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-961396714, i, -1, "com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPage.<anonymous> (XOCollectionGroupPage.kt:39)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(-359794817, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOCollectionGroupPage$lambda$1$lambda$0;
                    XOCollectionGroupPage$lambda$1$lambda$0 = XOCollectionGroupPageKt.XOCollectionGroupPage$lambda$1$lambda$0(XOCollectionGroupPageViewModel.this, (Composer) obj, ((Integer) obj2).intValue());
                    return XOCollectionGroupPage$lambda$1$lambda$0;
                }
            }, composer, 54), null, null, false, ComposableSingletons$XOCollectionGroupPageKt.INSTANCE.m19175getLambda$1158807677$app_playStoreRelease(), null, null, composer, 24582, b.n);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOCollectionGroupPage$lambda$1$lambda$0(XOCollectionGroupPageViewModel xOCollectionGroupPageViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C43@1985L9,43@1962L33:XOCollectionGroupPage.kt#6i9sck");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-359794817, i, -1, "com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPage.<anonymous>.<anonymous> (XOCollectionGroupPage.kt:43)");
            }
            TextKt.m2626Text4IGK_g(getPageTitle(xOCollectionGroupPageViewModel.getNavArgs(), composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOCollectionGroupPage$lambda$6(final XOCollectionGroupPageViewModel xOCollectionGroupPageViewModel, final XODiscoveryParentViewModel xODiscoveryParentViewModel, final NavController navController, PaddingValues padding, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)48@2086L29:XOCollectionGroupPage.kt#6i9sck");
        if ((i & 6) == 0) {
            i |= composer.changed(padding) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2043111491, i, -1, "com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPage.<anonymous> (XOCollectionGroupPage.kt:48)");
            }
            XOCollectionGroupUIModel xOCollectionGroupUIModel = (XOCollectionGroupUIModel) FlowExtKt.collectAsStateWithLifecycle(xOCollectionGroupPageViewModel.getUiModelFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7).getValue();
            XOUIStateModel<List<XOCollectionGroupUIModel.Item>> state = xOCollectionGroupUIModel != null ? xOCollectionGroupUIModel.getState() : null;
            if (Intrinsics.areEqual(state, XOUIStateModel.Error.INSTANCE)) {
                composer.startReplaceGroup(-630082172);
                ComposerKt.sourceInformation(composer, "53@2284L354,51@2215L423");
                XOPageCommonUI xOPageCommonUI = XOPageCommonUI.INSTANCE;
                Modifier padding2 = PaddingKt.padding(Modifier.INSTANCE, padding);
                ComposerKt.sourceInformationMarkerStart(composer, -630080033, "CC(remember):XOCollectionGroupPage.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(xODiscoveryParentViewModel) | composer.changedInstance(xOCollectionGroupPageViewModel);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit XOCollectionGroupPage$lambda$6$lambda$3$lambda$2;
                            XOCollectionGroupPage$lambda$6$lambda$3$lambda$2 = XOCollectionGroupPageKt.XOCollectionGroupPage$lambda$6$lambda$3$lambda$2(XODiscoveryParentViewModel.this, xOCollectionGroupPageViewModel);
                            return XOCollectionGroupPage$lambda$6$lambda$3$lambda$2;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                xOPageCommonUI.ErrorScreen(padding2, (Function0) rememberedValue, composer, 384, 0);
                composer.endReplaceGroup();
            } else if (Intrinsics.areEqual(state, XOUIStateModel.Loading.INSTANCE) || state == null) {
                composer.startReplaceGroup(-630067099);
                ComposerKt.sourceInformation(composer, "61@2698L40");
                XOPageCommonUI.INSTANCE.LoadingScreen(PaddingKt.padding(Modifier.INSTANCE, padding), composer, 48);
                composer.endReplaceGroup();
            } else {
                if (!(state instanceof XOUIStateModel.Success)) {
                    composer.startReplaceGroup(-630084201);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(-630064092);
                ComposerKt.sourceInformation(composer, "66@2892L311,62@2780L423");
                XOUIStateModel<List<XOCollectionGroupUIModel.Item>> xOUIStateModel = state;
                CollectionsGrid collectionsGrid = CollectionsGrid.INSTANCE;
                XOCollectionGroupUIModel.Type type = xOCollectionGroupUIModel.getType();
                List<XOCollectionGroupUIModel.Item> list = (List) ((XOUIStateModel.Success) xOUIStateModel).getResult();
                ComposerKt.sourceInformationMarkerStart(composer, -630060620, "CC(remember):XOCollectionGroupPage.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(navController) | composer.changedInstance(xOCollectionGroupPageViewModel);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit XOCollectionGroupPage$lambda$6$lambda$5$lambda$4;
                            XOCollectionGroupPage$lambda$6$lambda$5$lambda$4 = XOCollectionGroupPageKt.XOCollectionGroupPage$lambda$6$lambda$5$lambda$4(NavController.this, xOCollectionGroupPageViewModel, (XOCollectionGroupUIModel.Item) obj);
                            return XOCollectionGroupPage$lambda$6$lambda$5$lambda$4;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                collectionsGrid.invoke(padding, type, list, (Function1) rememberedValue2, composer, (i & 14) | 24576);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOCollectionGroupPage$lambda$6$lambda$3$lambda$2(XODiscoveryParentViewModel xODiscoveryParentViewModel, XOCollectionGroupPageViewModel xOCollectionGroupPageViewModel) {
        LiveDataResult<XODiscoveryParentModel> value = xODiscoveryParentViewModel.getUiStateFlow().getValue();
        if ((value instanceof LiveDataResult.ErrorException) || (value instanceof LiveDataResult.Failure)) {
            xODiscoveryParentViewModel.reloadPage();
        } else if (!(value instanceof LiveDataResult.Loading)) {
            if (!(value instanceof LiveDataResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            xOCollectionGroupPageViewModel.reloadPage();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOCollectionGroupPage$lambda$6$lambda$5$lambda$4(NavController navController, XOCollectionGroupPageViewModel xOCollectionGroupPageViewModel, XOCollectionGroupUIModel.Item it) {
        Intrinsics.checkNotNullParameter(it, "it");
        NavController.navigate$default(navController, new XODiscoveryRoute.AllAssets(xOCollectionGroupPageViewModel.getNavArgs().getSelectedAssetType(), it.getCollectionId(), it.getLabel()), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    public static final String getPageTitle(XODiscoveryRoute.CollectionGroup collectionGroup, Composer composer, int i) {
        String m13496getDiscoverExecutionOnlyAllSectorsTitleJxLJQgU;
        Intrinsics.checkNotNullParameter(collectionGroup, "<this>");
        ComposerKt.sourceInformationMarkerStart(composer, -573479434, "C(<get-pageTitle>)80@3316L7:XOCollectionGroupPage.kt#6i9sck");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-573479434, i, -1, "com.moneyfarm.sections.instrument.discovery.<get-pageTitle> (XOCollectionGroupPage.kt:80)");
        }
        ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localSmithers);
        ComposerKt.sourceInformationMarkerEnd(composer);
        SmithersContext smithersContext = (SmithersContext) consume;
        int i2 = WhenMappings.$EnumSwitchMapping$0[collectionGroup.getType().ordinal()];
        if (i2 == 1) {
            m13496getDiscoverExecutionOnlyAllSectorsTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13496getDiscoverExecutionOnlyAllSectorsTitleJxLJQgU();
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m13496getDiscoverExecutionOnlyAllSectorsTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13493getDiscoverExecutionOnlyAllGeographiesTitleJxLJQgU();
        }
        String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(m13496getDiscoverExecutionOnlyAllSectorsTitleJxLJQgU, new MfSParam[0]);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return mo10998smithersCeaDx_A;
    }

    private static final void CollectionsGridPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(530616244);
        ComposerKt.sourceInformation(startRestartGroup, "C(CollectionsGridPreview)215@8156L250:XOCollectionGroupPage.kt#6i9sck");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(530616244, i, -1, "com.moneyfarm.sections.instrument.discovery.CollectionsGridPreview (XOCollectionGroupPage.kt:215)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$XOCollectionGroupPageKt.INSTANCE.m19176getLambda$91974608$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CollectionsGridPreview$lambda$8;
                    CollectionsGridPreview$lambda$8 = XOCollectionGroupPageKt.CollectionsGridPreview$lambda$8(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CollectionsGridPreview$lambda$8;
                }
            });
        }
    }
}
