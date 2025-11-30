package com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown;

import android.app.Activity;
import androidx.activity.compose.LocalActivityKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.core.interactors.portfolio.GetModelPortfolioBreakdownUseCase;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.data.mappers.portfolio.AssetClassPublicIdMapper;
import com.moneyfarm.data.publicApi.ModelPortfolioBreakdownEntity;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.entities.portfolio.PortfolioCommons;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.models.ButtonIcon;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdown;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.compose.KoinApplicationKt;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ModelPortfolioBreakdownScreen.kt */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001a)\u0010\u0000\u001a\u00020\u00012\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\u0007¢\u0006\u0002\u0010\u0007\u001a-\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0002\u0010\u0010\u001a'\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0002\u0010\u0015\u001a\r\u0010\u0016\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017¨\u0006\u0018²\u0006\n\u0010\u0019\u001a\u00020\u0004X\u008a\u0084\u0002"}, d2 = {"ModelPortfolioBreakdownScreen", "", "viewModel", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/portfolioanalytics/modelportfoliobreakdown/ModelPortfolioBreakdown$State;", "", "Lcom/moneyfarm/sections/portfolioanalytics/modelportfoliobreakdown/ModelPortfolioBreakdown$UserIntent;", "(Lcom/moneyfarm/MviViewModel;Landroidx/compose/runtime/Composer;II)V", "AssetClassCard", "assetClassId", "", "instruments", "", "Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity$Instrument;", "activity", "Landroid/app/Activity;", "(Ljava/lang/String;Ljava/util/List;Landroid/app/Activity;Landroidx/compose/runtime/Composer;I)V", "InstrumentRow", "index", "", "instrument", "(ILcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity$Instrument;Landroid/app/Activity;Landroidx/compose/runtime/Composer;I)V", "ModelPortfolioBreakdownScreen_Preview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "state"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ModelPortfolioBreakdownScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetClassCard$lambda$21(String str, List list, Activity activity, int i, Composer composer, int i2) {
        AssetClassCard(str, list, activity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentRow$lambda$27(int i, ModelPortfolioBreakdownEntity.Instrument instrument, Activity activity, int i2, Composer composer, int i3) {
        InstrumentRow(i, instrument, activity, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelPortfolioBreakdownScreen$lambda$16(MviViewModel mviViewModel, int i, int i2, Composer composer, int i3) {
        ModelPortfolioBreakdownScreen(mviViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelPortfolioBreakdownScreen_Preview$lambda$28(int i, Composer composer, int i2) {
        ModelPortfolioBreakdownScreen_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        if ((r35 & 1) != 0) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ModelPortfolioBreakdownScreen(MviViewModel mviViewModel, Composer composer, final int i, final int i2) {
        final MviViewModel mviViewModel2;
        int i3;
        Composer composer2;
        int i4;
        Composer startRestartGroup = composer.startRestartGroup(-35872951);
        ComposerKt.sourceInformation(startRestartGroup, "C(ModelPortfolioBreakdownScreen)N(viewModel)55@2634L16,56@2678L7,57@2719L7,64@2986L195,70@3188L2771,63@2957L3002:ModelPortfolioBreakdownScreen.kt#geipcj");
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                mviViewModel2 = mviViewModel;
                if (startRestartGroup.changedInstance(mviViewModel2)) {
                    i4 = 4;
                    i3 = i4 | i;
                }
            } else {
                mviViewModel2 = mviViewModel;
            }
            i4 = 2;
            i3 = i4 | i;
        } else {
            mviViewModel2 = mviViewModel;
            i3 = i;
        }
        if (startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "53@2547L49");
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    startRestartGroup.startReplaceableGroup(-924953623);
                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, LocalViewModelStoreOwner.$stable);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ModelPortfolioBreakdownViewModel.class), current.getViewModelStore(), null, CreationExtrasExtKt.defaultExtras(current), null, KoinApplicationKt.currentKoinScope(startRestartGroup, 0), null);
                    startRestartGroup.endReplaceableGroup();
                    mviViewModel2 = (MviViewModel) resolveViewModel;
                    i3 &= -15;
                }
                MviViewModel mviViewModel3 = mviViewModel2;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-35872951, i3, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreen (ModelPortfolioBreakdownScreen.kt:54)");
                }
                final State collectAsState = SnapshotStateKt.collectAsState(mviViewModel3.getState(), null, startRestartGroup, 0, 1);
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = startRestartGroup.consume(localActivity);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final Activity activity = (Activity) consume2;
                List<ModelPortfolioBreakdownEntity.Instrument> instruments = ModelPortfolioBreakdownScreen$lambda$0(collectAsState).getBreakdown().getInstruments();
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : instruments) {
                    String assetClassId = ((ModelPortfolioBreakdownEntity.Instrument) obj).getAssetClassId();
                    Object obj2 = linkedHashMap.get(assetClassId);
                    if (obj2 == null) {
                        obj2 = (List) new ArrayList();
                        linkedHashMap.put(assetClassId, obj2);
                    }
                    ((List) obj2).add(obj);
                }
                final String str = GetModelPortfolioBreakdownUseCase.INSTANCE.getCDN_BASE_URL() + DomExceptionUtils.SEPARATOR + ModelPortfolioBreakdownScreen$lambda$0(collectAsState).getBreakdown().getKidUrl();
                composer2 = startRestartGroup;
                MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(825420424, true, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Unit ModelPortfolioBreakdownScreen$lambda$3;
                        ModelPortfolioBreakdownScreen$lambda$3 = ModelPortfolioBreakdownScreenKt.ModelPortfolioBreakdownScreen$lambda$3(SmithersContext.this, (Composer) obj3, ((Integer) obj4).intValue());
                        return ModelPortfolioBreakdownScreen$lambda$3;
                    }
                }, startRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-207538047, true, new Function3() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        Unit ModelPortfolioBreakdownScreen$lambda$15;
                        ModelPortfolioBreakdownScreen$lambda$15 = ModelPortfolioBreakdownScreenKt.ModelPortfolioBreakdownScreen$lambda$15(SmithersContext.this, collectAsState, activity, str, linkedHashMap, (PaddingValues) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        return ModelPortfolioBreakdownScreen$lambda$15;
                    }
                }, startRestartGroup, 54), composer2, 3072, 100663296, 262135);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                mviViewModel2 = mviViewModel3;
            } else {
                startRestartGroup.skipToGroupEnd();
            }
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Unit ModelPortfolioBreakdownScreen$lambda$16;
                    ModelPortfolioBreakdownScreen$lambda$16 = ModelPortfolioBreakdownScreenKt.ModelPortfolioBreakdownScreen$lambda$16(MviViewModel.this, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                    return ModelPortfolioBreakdownScreen$lambda$16;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelPortfolioBreakdownScreen$lambda$3(final SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C66@3035L67,65@3000L171:ModelPortfolioBreakdownScreen.kt#geipcj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(825420424, i, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreen.<anonymous> (ModelPortfolioBreakdownScreen.kt:65)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(-3849345, true, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ModelPortfolioBreakdownScreen$lambda$3$lambda$2;
                    ModelPortfolioBreakdownScreen$lambda$3$lambda$2 = ModelPortfolioBreakdownScreenKt.ModelPortfolioBreakdownScreen$lambda$3$lambda$2(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return ModelPortfolioBreakdownScreen$lambda$3$lambda$2;
                }
            }, composer, 54), null, null, false, ComposableSingletons$ModelPortfolioBreakdownScreenKt.INSTANCE.getLambda$738967803$app_playStoreRelease(), null, null, composer, 24582, b.n);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelPortfolioBreakdownScreen$lambda$3$lambda$2(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C66@3037L63:ModelPortfolioBreakdownScreen.kt#geipcj");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-3849345, i, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreen.<anonymous>.<anonymous> (ModelPortfolioBreakdownScreen.kt:66)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14961getPortfolioAssetAllocationTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelPortfolioBreakdownScreen$lambda$15(final SmithersContext smithersContext, final State state, final Activity activity, final String str, final Map map, PaddingValues paddingValues, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        ComposerKt.sourceInformation(composer, "CN(paddingValues)76@3396L2557,71@3215L2738:ModelPortfolioBreakdownScreen.kt#geipcj");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(paddingValues) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-207538047, i2, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreen.<anonymous> (ModelPortfolioBreakdownScreen.kt:71)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), paddingValues), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1875558338, "CC(remember):ModelPortfolioBreakdownScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(smithersContext) | composer.changed(state) | composer.changedInstance(activity) | composer.changed(str) | composer.changedInstance(map);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13;
                        ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13 = ModelPortfolioBreakdownScreenKt.ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13(map, smithersContext, activity, str, state, (LazyListScope) obj);
                        return ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyColumn(m1223paddingVpY3zN4$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue, composer, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13(Map map, final SmithersContext smithersContext, final Activity activity, final String str, final State state, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-232564778, true, new Function3() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$4;
                ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$4 = ModelPortfolioBreakdownScreenKt.ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$4(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$4;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1256173171, true, new Function3() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$10;
                ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$10 = ModelPortfolioBreakdownScreenKt.ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$10(SmithersContext.this, activity, str, state, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$10;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1619470094, true, new Function3() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$11;
                ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$11 = ModelPortfolioBreakdownScreenKt.ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$11(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$11;
            }
        }), 3, null);
        final List list = CollectionsKt.toList(map.entrySet());
        final ModelPortfolioBreakdownScreenKt$ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$$inlined$items$default$1 modelPortfolioBreakdownScreenKt$ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(Map.Entry<? extends String, ? extends List<? extends ModelPortfolioBreakdownEntity.Instrument>> entry) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((Map.Entry<? extends String, ? extends List<? extends ModelPortfolioBreakdownEntity.Instrument>>) obj);
            }
        };
        LazyColumn.items(list.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                Map.Entry entry = (Map.Entry) list.get(i);
                composer.startReplaceGroup(-1258182434);
                ComposerKt.sourceInformation(composer, "C*132@5673L169,137@5859L9:ModelPortfolioBreakdownScreen.kt#geipcj");
                ModelPortfolioBreakdownScreenKt.AssetClassCard((String) entry.getKey(), (List) entry.getValue(), activity, composer, 0);
                SpacersKt.Spacer8(composer, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$ModelPortfolioBreakdownScreenKt.INSTANCE.getLambda$200146063$app_playStoreRelease(), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$4(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C78@3433L10,81@3607L10,82@3668L6,79@3460L255,84@3732L10:ModelPortfolioBreakdownScreen.kt#geipcj");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-232564778, i, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelPortfolioBreakdownScreen.kt:78)");
            }
            SpacersKt.Spacer16(composer, 0);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15979getPortfolioSippv2BreakdownHeaderDescriptionJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65530);
            SpacersKt.Spacer16(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$10(final SmithersContext smithersContext, final Activity activity, final String str, final State state, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C90@3942L10,91@4004L6,88@3793L254,93@4064L9,98@4225L958,95@4091L1092,119@5200L10:ModelPortfolioBreakdownScreen.kt#geipcj");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1256173171, i, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelPortfolioBreakdownScreen.kt:88)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15980getPortfolioSippv2BreakdownInvestmentFundTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel2(), composer, 0, 0, 65530);
            SpacersKt.Spacer8(composer, 0);
            CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(407438975, true, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9;
                    ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9 = ModelPortfolioBreakdownScreenKt.ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9(SmithersContext.this, activity, str, state, (Composer) obj, ((Integer) obj2).intValue());
                    return ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9;
                }
            }, composer, 54), composer, 3126, 4);
            SpacersKt.Spacer16(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9(SmithersContext smithersContext, final Activity activity, final String str, State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C99@4247L918:ModelPortfolioBreakdownScreen.kt#geipcj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(407438975, i, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelPortfolioBreakdownScreen.kt:99)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1516058133, "C106@4564L10,107@4630L6,104@4446L235,109@4706L9,114@5019L124,110@4740L403:ModelPortfolioBreakdownScreen.kt#geipcj");
            TextKt.m2626Text4IGK_g(ModelPortfolioBreakdownScreen$lambda$0(state).getBreakdown().getFundName(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65530);
            SpacersKt.Spacer8(composer, 0);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15981getPortfolioSippv2BreakdownKidJxLJQgU(), new MfSParam[0]);
            Arrangement.Horizontal end = Arrangement.INSTANCE.getEnd();
            ButtonIcon.Left left = new ButtonIcon.Left(HugeIcons.INSTANCE.getIcon("download-square-02"));
            ComposerKt.sourceInformationMarkerStart(composer, 1157301521, "CC(remember):ModelPortfolioBreakdownScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(activity) | composer.changed(str);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                        ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6 = ModelPortfolioBreakdownScreenKt.ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(activity, str);
                        return ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LinkSimpleKt.m12065LinkSimple64BRcE(mo10998smithersCeaDx_A, null, 0, end, null, null, left, false, (Function0) rememberedValue, composer, (ButtonIcon.Left.$stable << 18) | 3072, 182);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(Activity activity, String str) {
        if (activity != null) {
            CommonUtils.Companion.startUrlCustomTab$default(CommonUtils.INSTANCE, activity, str, false, false, false, 0L, 60, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelPortfolioBreakdownScreen$lambda$15$lambda$14$lambda$13$lambda$11(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C125@5417L10,126@5479L6,123@5261L261,128@5539L9:ModelPortfolioBreakdownScreen.kt#geipcj");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1619470094, i, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelPortfolioBreakdownScreen.kt:123)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15982getPortfolioSippv2BreakdownUnderlyingInstrumentsTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel2(), composer, 0, 0, 65530);
            SpacersKt.Spacer8(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void AssetClassCard(final String assetClassId, final List<ModelPortfolioBreakdownEntity.Instrument> instruments, final Activity activity, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(assetClassId, "assetClassId");
        Intrinsics.checkNotNullParameter(instruments, "instruments");
        Composer startRestartGroup = composer.startRestartGroup(1805509105);
        ComposerKt.sourceInformation(startRestartGroup, "C(AssetClassCard)N(assetClassId,instruments,activity)149@6136L7,152@6323L12,157@6439L1143,154@6341L1241:ModelPortfolioBreakdownScreen.kt#geipcj");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(assetClassId) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(instruments) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(activity) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1805509105, i2, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.AssetClassCard (ModelPortfolioBreakdownScreen.kt:148)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            final String str = "assetclass." + new AssetClassPublicIdMapper().mapFrom(assetClassId) + ".title";
            final long composeColor = DomainmodelExtensionsKt.getComposeColor(PortfolioCommons.Asset.INSTANCE.asset(assetClassId), startRestartGroup, 0);
            CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-1125991745, true, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AssetClassCard$lambda$20;
                    AssetClassCard$lambda$20 = ModelPortfolioBreakdownScreenKt.AssetClassCard$lambda$20(composeColor, smithersContext, str, instruments, activity, (Composer) obj, ((Integer) obj2).intValue());
                    return AssetClassCard$lambda$20;
                }
            }, startRestartGroup, 54), startRestartGroup, 3126, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AssetClassCard$lambda$21;
                    AssetClassCard$lambda$21 = ModelPortfolioBreakdownScreenKt.AssetClassCard$lambda$21(assetClassId, instruments, activity, i, (Composer) obj, ((Integer) obj2).intValue());
                    return AssetClassCard$lambda$21;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetClassCard$lambda$20(long j, SmithersContext smithersContext, String str, List list, Activity activity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C158@6449L1127:ModelPortfolioBreakdownScreen.kt#geipcj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1125991745, i, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.AssetClassCard.<anonymous> (ModelPortfolioBreakdownScreen.kt:158)");
            }
            Modifier height = IntrinsicKt.height(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), IntrinsicSize.Min);
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, height);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -972529837, "C163@6585L180,170@6779L787:ModelPortfolioBreakdownScreen.kt#geipcj");
            BoxKt.Box(BackgroundKt.m646backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.m1278width3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM()), 0.0f, 1, null), j, null, 2, null), composer, 0);
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1809071956, "C177@7048L10,178@7110L6,175@6934L219:ModelPortfolioBreakdownScreen.kt#geipcj");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.m12703constructorimpl(str), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel2(), composer, 0, 0, 65530);
            if (list.isEmpty()) {
                composer.startReplaceGroup(1802173277);
            } else {
                composer.startReplaceGroup(1809328542);
                ComposerKt.sourceInformation(composer, "182@7223L10,*184@7328L184");
                SpacersKt.Spacer12(composer, 0);
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    InstrumentRow(i2, (ModelPortfolioBreakdownEntity.Instrument) obj, activity, composer, 0);
                    i2 = i3;
                }
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void InstrumentRow(final int i, final ModelPortfolioBreakdownEntity.Instrument instrument, final Activity activity, Composer composer, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        Composer startRestartGroup = composer.startRestartGroup(109274625);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentRow)N(index,instrument,activity)198@7741L7,209@8029L804,206@7931L902:ModelPortfolioBreakdownScreen.kt#geipcj");
        if ((i2 & 6) == 0) {
            i3 = (startRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(instrument) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(activity) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(109274625, i3, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.InstrumentRow (ModelPortfolioBreakdownScreen.kt:197)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            final String str = GetModelPortfolioBreakdownUseCase.INSTANCE.getCDN_BASE_URL() + DomExceptionUtils.SEPARATOR + instrument.getKidUrl();
            if (i > 0) {
                startRestartGroup.startReplaceGroup(-184545689);
                ComposerKt.sourceInformation(startRestartGroup, "203@7909L10");
                SpacersKt.Spacer16(startRestartGroup, 0);
            } else {
                startRestartGroup.startReplaceGroup(-192383295);
            }
            startRestartGroup.endReplaceGroup();
            CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(435503951, true, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentRow$lambda$26;
                    InstrumentRow$lambda$26 = ModelPortfolioBreakdownScreenKt.InstrumentRow$lambda$26(ModelPortfolioBreakdownEntity.Instrument.this, smithersContext, activity, str, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentRow$lambda$26;
                }
            }, startRestartGroup, 54), startRestartGroup, 3126, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentRow$lambda$27;
                    InstrumentRow$lambda$27 = ModelPortfolioBreakdownScreenKt.InstrumentRow$lambda$27(i, instrument, activity, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentRow$lambda$27;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentRow$lambda$26(ModelPortfolioBreakdownEntity.Instrument instrument, SmithersContext smithersContext, final Activity activity, final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C210@8039L788:ModelPortfolioBreakdownScreen.kt#geipcj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(435503951, i, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.InstrumentRow.<anonymous> (ModelPortfolioBreakdownScreen.kt:210)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2075744144, "C217@8373L10,218@8430L6,214@8201L270,225@8716L101,221@8485L332:ModelPortfolioBreakdownScreen.kt#geipcj");
            TextKt.m2626Text4IGK_g(instrument.getDisplayName(), PaddingKt.m1225paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 11, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65528);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15981getPortfolioSippv2BreakdownKidJxLJQgU(), new MfSParam[0]);
            Arrangement.Horizontal end = Arrangement.INSTANCE.getEnd();
            ButtonIcon.Left left = new ButtonIcon.Left(HugeIcons.INSTANCE.getIcon("download-square-02"));
            ComposerKt.sourceInformationMarkerStart(composer, -1457045200, "CC(remember):ModelPortfolioBreakdownScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(activity) | composer.changed(str);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit InstrumentRow$lambda$26$lambda$25$lambda$24$lambda$23;
                        InstrumentRow$lambda$26$lambda$25$lambda$24$lambda$23 = ModelPortfolioBreakdownScreenKt.InstrumentRow$lambda$26$lambda$25$lambda$24$lambda$23(activity, str);
                        return InstrumentRow$lambda$26$lambda$25$lambda$24$lambda$23;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LinkSimpleKt.m12065LinkSimple64BRcE(mo10998smithersCeaDx_A, null, 0, end, null, null, left, false, (Function0) rememberedValue, composer, (ButtonIcon.Left.$stable << 18) | 3072, 182);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentRow$lambda$26$lambda$25$lambda$24$lambda$23(Activity activity, String str) {
        if (activity != null) {
            CommonUtils.Companion.startUrlCustomTab$default(CommonUtils.INSTANCE, activity, str, false, false, false, 0L, 60, null);
        }
        return Unit.INSTANCE;
    }

    public static final void ModelPortfolioBreakdownScreen_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1865288854);
        ComposerKt.sourceInformation(startRestartGroup, "C(ModelPortfolioBreakdownScreen_Preview)236@8958L2140:ModelPortfolioBreakdownScreen.kt#geipcj");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1865288854, i, -1, "com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreen_Preview (ModelPortfolioBreakdownScreen.kt:235)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$ModelPortfolioBreakdownScreenKt.INSTANCE.m20437getLambda$1812000135$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ModelPortfolioBreakdownScreen_Preview$lambda$28;
                    ModelPortfolioBreakdownScreen_Preview$lambda$28 = ModelPortfolioBreakdownScreenKt.ModelPortfolioBreakdownScreen_Preview$lambda$28(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ModelPortfolioBreakdownScreen_Preview$lambda$28;
                }
            });
        }
    }

    private static final ModelPortfolioBreakdown.State ModelPortfolioBreakdownScreen$lambda$0(State<ModelPortfolioBreakdown.State> state) {
        return state.getValue();
    }
}
