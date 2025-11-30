package com.moneyfarm.sections.instrument.discovery;

import android.content.Context;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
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
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.PaddingUtilsKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.InfoSmallCardKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.models.ButtonIcon;
import com.moneyfarm.ds.composables.models.CardStyle;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.discovery.XOCollectionGroupUIModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryParentModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import com.moneyfarm.sections.instrument.discovery.XOUIStateModel;
import com.moneyfarm.ui.models.ImageModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

/* compiled from: XODiscoveryHomePage.kt */
@Metadata(d1 = {"\u0000¢\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u001a/\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\u0010\n\u001a)\u0010\u000b\u001a\u00020\u0001*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010\f\u001a\u0096\u0001\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112*\u0010\u0012\u001a&\u0012\u0004\u0012\u00020\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0013j\u0012\u0012\u0004\u0012\u00020\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0015`\u00162!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0018H\u0003¢\u0006\u0002\u0010 \u001a\u001f\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0002\u0010&\u001a\u001b\u0010'\u001a\u00020\u0019*\u00020(2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0003¢\u0006\u0002\u0010)\u001a^\u0010*\u001a\u00020\u00012\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010+\u001a\u00020(2!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00010\u00182\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010-2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010-H\u0003¢\u0006\u0002\u0010.\u001a9\u00103\u001a\u00020\u00012\u0006\u0010+\u001a\u0002002\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u00010\u00182\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010-H\u0003¢\u0006\u0004\b6\u00107\u001a1\u00108\u001a\u00020\u00012\u0006\u00109\u001a\u00020\u00192\b\b\u0002\u0010:\u001a\u00020;2\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010-H\u0003¢\u0006\u0002\u0010<\u001a%\u0010=\u001a\u00020\u00012\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00010-H\u0003¢\u0006\u0002\u0010?\u001a+\u0010@\u001a\u00020\u00012\u0006\u0010+\u001a\u00020A2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u00010\u0018H\u0003¢\u0006\u0004\bC\u0010D\"\u0015\u0010/\u001a\u00020\u0019*\u0002008G¢\u0006\u0006\u001a\u0004\b1\u00102¨\u0006E²\u0006\u0012\u0010F\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010GX\u008a\u0084\u0002"}, d2 = {"XODiscoveryHomePage", "", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "navController", "Landroidx/navigation/NavController;", "parentViewModel", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;", "viewModel", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomePageViewModel;", "(Lcom/moneyfarm/ds/delegators/AppRouter;Landroidx/navigation/NavController;Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomePageViewModel;Landroidx/compose/runtime/Composer;II)V", "HandleSideEffects", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomePageViewModel;Lcom/moneyfarm/ds/delegators/AppRouter;Landroidx/navigation/NavController;Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;Landroidx/compose/runtime/Composer;I)V", "Sections", "padding", "Landroidx/compose/foundation/layout/PaddingValues;", XODiscoveryRoute.AllAssetsFilters.SELECT_ASSET_TYPE_PARAM, "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "sections", "Ljava/util/LinkedHashMap;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionId;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel;", "Lkotlin/collections/LinkedHashMap;", "onInstrumentClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "id", "onNavigationRequest", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute;", "reloadSection", "(Landroidx/compose/foundation/layout/PaddingValues;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/util/LinkedHashMap;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "PromoBanner", "uiModel", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$PromoCard;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$PromoCard;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "header", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection;", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "Collection", "data", "onExpand", "Lkotlin/Function0;", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "sectionTitle", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CollectionGroup;", "getSectionTitle", "(Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "CollectionGroup", "onCollectionClick", "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Item;", "CollectionGroup-E70m_QA", "(Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Header", "label", "shimmer", "", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "BrowseAllButton", "onClick", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CuratedCollections", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CuratedCollections;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CuratedCollections$Item;", "CuratedCollections-Re7M2HI", "(Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "uiState", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XODiscoveryHomePageKt {

    /* compiled from: XODiscoveryHomePage.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AssetTypeEntity.values().length];
            try {
                iArr[AssetTypeEntity.ETF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AssetTypeEntity.STOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AssetTypeEntity.BOND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AssetTypeEntity.CERTIFICATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AssetTypeEntity.RIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AssetTypeEntity.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[XOCollectionGroupUIModel.Type.values().length];
            try {
                iArr2[XOCollectionGroupUIModel.Type.Sectors.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[XOCollectionGroupUIModel.Type.Geographies.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowseAllButton$lambda$60$lambda$59(AssetTypeEntity assetTypeEntity, Function0 function0, int i, Composer composer, int i2) {
        BrowseAllButton(assetTypeEntity, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowseAllButton$lambda$61(AssetTypeEntity assetTypeEntity, Function0 function0, int i, Composer composer, int i2) {
        BrowseAllButton(assetTypeEntity, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Collection$lambda$45(AssetTypeEntity assetTypeEntity, XODiscoveryHomeUIModel.SectionUIModel.SingleCollection singleCollection, Function1 function1, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        Collection(assetTypeEntity, singleCollection, function1, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionGroup_E70m_QA$lambda$55(XOCollectionGroupUIModel xOCollectionGroupUIModel, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        m19232CollectionGroupE70m_QA(xOCollectionGroupUIModel, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CuratedCollections_Re7M2HI$lambda$63(XOUIStateModel xOUIStateModel, Function1 function1, int i, Composer composer, int i2) {
        m19233CuratedCollectionsRe7M2HI(xOUIStateModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleSideEffects$lambda$18(XODiscoveryHomePageViewModel xODiscoveryHomePageViewModel, AppRouter appRouter, NavController navController, XODiscoveryParentViewModel xODiscoveryParentViewModel, int i, Composer composer, int i2) {
        HandleSideEffects(xODiscoveryHomePageViewModel, appRouter, navController, xODiscoveryParentViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Header$lambda$58(String str, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        Header(str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PromoBanner$lambda$40(XODiscoveryHomeUIModel.SectionUIModel.PromoCard promoCard, Modifier modifier, int i, int i2, Composer composer, int i3) {
        PromoBanner(promoCard, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Sections$lambda$36(PaddingValues paddingValues, AssetTypeEntity assetTypeEntity, LinkedHashMap linkedHashMap, Function1 function1, Function1 function12, Function1 function13, int i, Composer composer, int i2) {
        Sections(paddingValues, assetTypeEntity, linkedHashMap, function1, function12, function13, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XODiscoveryHomePage$lambda$16(AppRouter appRouter, NavController navController, XODiscoveryParentViewModel xODiscoveryParentViewModel, XODiscoveryHomePageViewModel xODiscoveryHomePageViewModel, int i, int i2, Composer composer, int i3) {
        XODiscoveryHomePage(appRouter, navController, xODiscoveryParentViewModel, xODiscoveryHomePageViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void XODiscoveryHomePage(AppRouter appRouter, final NavController navController, final XODiscoveryParentViewModel parentViewModel, final XODiscoveryHomePageViewModel viewModel, Composer composer, final int i, final int i2) {
        AppRouter appRouter2;
        int i3;
        final AppRouter appRouter3;
        int i4;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(parentViewModel, "parentViewModel");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(-3548151);
        ComposerKt.sourceInformation(startRestartGroup, "C(XODiscoveryHomePage)N(appRouter,navController,parentViewModel,viewModel)52@2580L7,53@2629L29,54@2690L7,56@2713L29,57@2757L60,60@2852L1064,88@3923L869,59@2823L1969:XODiscoveryHomePage.kt#6i9sck");
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                appRouter2 = appRouter;
                if (startRestartGroup.changedInstance(appRouter2)) {
                    i4 = 4;
                    i3 = i4 | i;
                }
            } else {
                appRouter2 = appRouter;
            }
            i4 = 2;
            i3 = i4 | i;
        } else {
            appRouter2 = appRouter;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(navController) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(parentViewModel) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(viewModel) ? 2048 : 1024;
        }
        if (startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "51@2421L12");
            if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            } else if ((i2 & 1) != 0) {
                startRestartGroup.startReplaceableGroup(-1168520582);
                Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                startRestartGroup.startReplaceableGroup(855682618);
                boolean changed = startRestartGroup.changed((Object) null) | startRestartGroup.changed(currentKoinScope);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = Scope.get$default(currentKoinScope, Reflection.getOrCreateKotlinClass(AppRouter.class), null, null, 4, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                startRestartGroup.endReplaceableGroup();
                startRestartGroup.endReplaceableGroup();
                i3 &= -15;
                appRouter2 = (AppRouter) rememberedValue;
            }
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-3548151, i3, -1, "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePage (XODiscoveryHomePage.kt:51)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            final State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume2;
            int i5 = (i3 >> 9) & 14;
            XOPageCommonUI.INSTANCE.BindToParent(viewModel, parentViewModel, startRestartGroup, i5 | 384 | ((i3 >> 3) & b.p));
            int i6 = i3 << 3;
            final AppRouter appRouter4 = appRouter2;
            HandleSideEffects(viewModel, appRouter4, navController, parentViewModel, startRestartGroup, (i6 & 7168) | (i6 & b.p) | i5 | (i6 & 896));
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(956917162, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XODiscoveryHomePage$lambda$8;
                    XODiscoveryHomePage$lambda$8 = XODiscoveryHomePageKt.XODiscoveryHomePage$lambda$8(SmithersContext.this, navController, collectAsStateWithLifecycle, viewModel, (Composer) obj, ((Integer) obj2).intValue());
                    return XODiscoveryHomePage$lambda$8;
                }
            }, startRestartGroup, 54);
            Function3 function3 = new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit XODiscoveryHomePage$lambda$15;
                    XODiscoveryHomePage$lambda$15 = XODiscoveryHomePageKt.XODiscoveryHomePage$lambda$15(XODiscoveryParentViewModel.this, appRouter4, context, navController, viewModel, collectAsStateWithLifecycle, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return XODiscoveryHomePage$lambda$15;
                }
            };
            appRouter3 = appRouter4;
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, rememberComposableLambda, null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1732406831, true, function3, startRestartGroup, 54), startRestartGroup, 3072, 100663296, 262135);
            startRestartGroup = startRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
            appRouter3 = appRouter2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XODiscoveryHomePage$lambda$16;
                    XODiscoveryHomePage$lambda$16 = XODiscoveryHomePageKt.XODiscoveryHomePage$lambda$16(AppRouter.this, navController, parentViewModel, viewModel, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return XODiscoveryHomePage$lambda$16;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XODiscoveryHomePage$lambda$8(final SmithersContext smithersContext, final NavController navController, State state, final XODiscoveryHomePageViewModel xODiscoveryHomePageViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C62@2901L146,70@3165L182,61@2866L1040:XODiscoveryHomePage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(956917162, i, -1, "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePage.<anonymous> (XODiscoveryHomePage.kt:61)");
            }
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(267993235, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XODiscoveryHomePage$lambda$8$lambda$1;
                    XODiscoveryHomePage$lambda$8$lambda$1 = XODiscoveryHomePageKt.XODiscoveryHomePage$lambda$8$lambda$1(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return XODiscoveryHomePage$lambda$8$lambda$1;
                }
            }, composer, 54);
            Function2<Composer, Integer, Unit> lambda$558737047$app_playStoreRelease = ComposableSingletons$XODiscoveryHomePageKt.INSTANCE.getLambda$558737047$app_playStoreRelease();
            ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(377239488, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit XODiscoveryHomePage$lambda$8$lambda$4;
                    XODiscoveryHomePage$lambda$8$lambda$4 = XODiscoveryHomePageKt.XODiscoveryHomePage$lambda$8$lambda$4(NavController.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return XODiscoveryHomePage$lambda$8$lambda$4;
                }
            }, composer, 54);
            LiveDataResult<XODiscoveryHomeUIModel> XODiscoveryHomePage$lambda$0 = XODiscoveryHomePage$lambda$0(state);
            ComposableLambda composableLambda = null;
            LiveDataResult.Success success = XODiscoveryHomePage$lambda$0 instanceof LiveDataResult.Success ? (LiveDataResult.Success) XODiscoveryHomePage$lambda$0 : null;
            final XODiscoveryHomeUIModel xODiscoveryHomeUIModel = success != null ? (XODiscoveryHomeUIModel) success.getData() : null;
            if (xODiscoveryHomeUIModel == null) {
                composer.startReplaceGroup(1821805757);
            } else {
                composer.startReplaceGroup(1821805758);
                ComposerKt.sourceInformation(composer, "*76@3444L430");
                composableLambda = ComposableLambdaKt.rememberComposableLambda(-437447311, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit XODiscoveryHomePage$lambda$8$lambda$7$lambda$6;
                        XODiscoveryHomePage$lambda$8$lambda$7$lambda$6 = XODiscoveryHomePageKt.XODiscoveryHomePage$lambda$8$lambda$7$lambda$6(SmithersContext.this, xODiscoveryHomeUIModel, xODiscoveryHomePageViewModel, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return XODiscoveryHomePage$lambda$8$lambda$7$lambda$6;
                    }
                }, composer, 54);
            }
            composer.endReplaceGroup();
            MfToolbarKt.MfToolbar(rememberComposableLambda, null, null, false, lambda$558737047$app_playStoreRelease, rememberComposableLambda2, composableLambda, composer, 221190, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XODiscoveryHomePage$lambda$8$lambda$1(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C63@2923L106:XODiscoveryHomePage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(267993235, i, -1, "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePage.<anonymous>.<anonymous> (XODiscoveryHomePage.kt:63)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13615getDiscoverExecutionOnlyTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XODiscoveryHomePage$lambda$8$lambda$4(final NavController navController, RowScope MfToolbar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MfToolbar, "$this$MfToolbar");
        ComposerKt.sourceInformation(composer, "C72@3250L57,71@3202L127:XODiscoveryHomePage.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(377239488, i, -1, "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePage.<anonymous>.<anonymous> (XODiscoveryHomePage.kt:71)");
            }
            XOPageCommonUI xOPageCommonUI = XOPageCommonUI.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1749897881, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(navController);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit XODiscoveryHomePage$lambda$8$lambda$4$lambda$3$lambda$2;
                        XODiscoveryHomePage$lambda$8$lambda$4$lambda$3$lambda$2 = XODiscoveryHomePageKt.XODiscoveryHomePage$lambda$8$lambda$4$lambda$3$lambda$2(NavController.this);
                        return XODiscoveryHomePage$lambda$8$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            xOPageCommonUI.SearchButton((Function0) rememberedValue, null, composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XODiscoveryHomePage$lambda$8$lambda$4$lambda$3$lambda$2(NavController navController) {
        NavController.navigate$default(navController, new XODiscoveryRoute.Search(null), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XODiscoveryHomePage$lambda$8$lambda$7$lambda$6(SmithersContext smithersContext, XODiscoveryHomeUIModel xODiscoveryHomeUIModel, XODiscoveryHomePageViewModel xODiscoveryHomePageViewModel, ColumnScope let, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(let, "$this$let");
        ComposerKt.sourceInformation(composer, "C82@3800L26,77@3485L367:XODiscoveryHomePage.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-437447311, i, -1, "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePage.<anonymous>.<anonymous>.<anonymous> (XODiscoveryHomePage.kt:77)");
            }
            XOPageCommonUI xOPageCommonUI = XOPageCommonUI.INSTANCE;
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 7, null);
            List<XODiscoveryParentModel.AssetTypeConfig> supportedAssetTypes = xODiscoveryHomeUIModel.getSupportedAssetTypes();
            AssetTypeEntity selectedAssetType = xODiscoveryHomeUIModel.getSelectedAssetType();
            ComposerKt.sourceInformationMarkerStart(composer, 519940555, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(xODiscoveryHomePageViewModel);
            XODiscoveryHomePageKt$XODiscoveryHomePage$1$3$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new XODiscoveryHomePageKt$XODiscoveryHomePage$1$3$1$1$1(xODiscoveryHomePageViewModel);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            xOPageCommonUI.AssetTypeChips(m1225paddingqDBjuR0$default, smithersContext, supportedAssetTypes, selectedAssetType, (Function1) ((KFunction) rememberedValue), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XODiscoveryHomePage$lambda$15(final XODiscoveryParentViewModel xODiscoveryParentViewModel, final AppRouter appRouter, final Context context, NavController navController, XODiscoveryHomePageViewModel xODiscoveryHomePageViewModel, State state, PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding):XODiscoveryHomePage.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1732406831, i2, -1, "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePage.<anonymous> (XODiscoveryHomePage.kt:90)");
            }
            LiveDataResult<XODiscoveryHomeUIModel> XODiscoveryHomePage$lambda$0 = XODiscoveryHomePage$lambda$0(state);
            if ((XODiscoveryHomePage$lambda$0 instanceof LiveDataResult.ErrorException) || (XODiscoveryHomePage$lambda$0 instanceof LiveDataResult.Failure)) {
                composer.startReplaceGroup(1604350786);
                ComposerKt.sourceInformation(composer, "93@4133L27,91@4061L113");
                XOPageCommonUI xOPageCommonUI = XOPageCommonUI.INSTANCE;
                Modifier padding2 = PaddingKt.padding(Modifier.INSTANCE, padding);
                ComposerKt.sourceInformationMarkerStart(composer, 1604353004, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(xODiscoveryParentViewModel);
                XODiscoveryHomePageKt$XODiscoveryHomePage$2$1$1 rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new XODiscoveryHomePageKt$XODiscoveryHomePage$2$1$1(xODiscoveryParentViewModel);
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                xOPageCommonUI.ErrorScreen(padding2, (Function0) ((KFunction) rememberedValue), composer, 384, 0);
                composer.endReplaceGroup();
            } else if ((XODiscoveryHomePage$lambda$0 instanceof LiveDataResult.Loading) || XODiscoveryHomePage$lambda$0 == null) {
                composer.startReplaceGroup(1604356386);
                ComposerKt.sourceInformation(composer, "95@4237L81");
                XOPageCommonUI.INSTANCE.LoadingScreen(PaddingKt.padding(Modifier.INSTANCE, padding), composer, 48);
                composer.endReplaceGroup();
            } else {
                if (!(XODiscoveryHomePage$lambda$0 instanceof LiveDataResult.Success)) {
                    composer.startReplaceGroup(1604347802);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(1604360657);
                ComposerKt.sourceInformation(composer, "102@4488L191,107@4697L23,108@4738L24,98@4360L416");
                LiveDataResult.Success success = (LiveDataResult.Success) XODiscoveryHomePage$lambda$0;
                AssetTypeEntity selectedAssetType = ((XODiscoveryHomeUIModel) success.getData()).getSelectedAssetType();
                LinkedHashMap<XODiscoveryHomeUIModel.SectionId, XODiscoveryHomeUIModel.SectionUIModel<?>> sections = ((XODiscoveryHomeUIModel) success.getData()).getSections();
                ComposerKt.sourceInformationMarkerStart(composer, 1604364528, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(xODiscoveryParentViewModel) | composer.changedInstance(appRouter) | composer.changedInstance(context);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit XODiscoveryHomePage$lambda$15$lambda$12$lambda$11;
                            XODiscoveryHomePage$lambda$15$lambda$12$lambda$11 = XODiscoveryHomePageKt.XODiscoveryHomePage$lambda$15$lambda$12$lambda$11(XODiscoveryParentViewModel.this, appRouter, context, (String) obj);
                            return XODiscoveryHomePage$lambda$15$lambda$12$lambda$11;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                Function1 function1 = (Function1) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 1604371048, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
                boolean changedInstance3 = composer.changedInstance(navController);
                XODiscoveryHomePageKt$XODiscoveryHomePage$2$3$1 rememberedValue3 = composer.rememberedValue();
                if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new XODiscoveryHomePageKt$XODiscoveryHomePage$2$3$1(navController);
                    composer.updateRememberedValue(rememberedValue3);
                }
                Function1 function12 = (Function1) rememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 1604372361, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
                boolean changedInstance4 = composer.changedInstance(xODiscoveryHomePageViewModel);
                XODiscoveryHomePageKt$XODiscoveryHomePage$2$4$1 rememberedValue4 = composer.rememberedValue();
                if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new XODiscoveryHomePageKt$XODiscoveryHomePage$2$4$1(xODiscoveryHomePageViewModel);
                    composer.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Sections(padding, selectedAssetType, sections, function1, function12, (Function1) ((KFunction) rememberedValue4), composer, i2 & 14);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XODiscoveryHomePage$lambda$15$lambda$12$lambda$11(XODiscoveryParentViewModel xODiscoveryParentViewModel, AppRouter appRouter, Context context, String instrumentId) {
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        AppRoute instrumentRoute = XOPageViewModelCommon.INSTANCE.getInstrumentRoute(xODiscoveryParentViewModel, instrumentId);
        if (instrumentRoute != null) {
            AppRouter.navigateTo$default(appRouter, context, instrumentRoute, false, 4, null);
        }
        return Unit.INSTANCE;
    }

    private static final void HandleSideEffects(final XODiscoveryHomePageViewModel xODiscoveryHomePageViewModel, final AppRouter appRouter, final NavController navController, final XODiscoveryParentViewModel xODiscoveryParentViewModel, Composer composer, final int i) {
        int i2;
        Lifecycle lifecycle;
        Composer startRestartGroup = composer.startRestartGroup(-1325570757);
        ComposerKt.sourceInformation(startRestartGroup, "C(HandleSideEffects)N(appRouter,navController,parentViewModel)116@4997L7,117@5045L7,119@5100L788,119@5068L820:XODiscoveryHomePage.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(xODiscoveryHomePageViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(appRouter) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(navController) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(xODiscoveryParentViewModel) ? 2048 : 1024;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1325570757, i3, -1, "com.moneyfarm.sections.instrument.discovery.HandleSideEffects (XODiscoveryHomePage.kt:115)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume;
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Lifecycle lifecycle2 = ((LifecycleOwner) consume2).getLifecycle();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1731799951, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(xODiscoveryHomePageViewModel) | startRestartGroup.changedInstance(lifecycle2) | startRestartGroup.changedInstance(navController) | startRestartGroup.changedInstance(xODiscoveryParentViewModel) | startRestartGroup.changedInstance(appRouter) | startRestartGroup.changedInstance(context);
            XODiscoveryHomePageKt$HandleSideEffects$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                lifecycle = lifecycle2;
                rememberedValue = new XODiscoveryHomePageKt$HandleSideEffects$1$1(xODiscoveryHomePageViewModel, lifecycle, navController, xODiscoveryParentViewModel, appRouter, context, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            } else {
                lifecycle = lifecycle2;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(xODiscoveryHomePageViewModel, lifecycle, (Function2) rememberedValue, startRestartGroup, i3 & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit HandleSideEffects$lambda$18;
                    HandleSideEffects$lambda$18 = XODiscoveryHomePageKt.HandleSideEffects$lambda$18(XODiscoveryHomePageViewModel.this, appRouter, navController, xODiscoveryParentViewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                    return HandleSideEffects$lambda$18;
                }
            });
        }
    }

    private static final void Sections(final PaddingValues paddingValues, final AssetTypeEntity assetTypeEntity, final LinkedHashMap<XODiscoveryHomeUIModel.SectionId, XODiscoveryHomeUIModel.SectionUIModel<?>> linkedHashMap, final Function1<? super String, Unit> function1, final Function1<? super XODiscoveryRoute, Unit> function12, final Function1<? super XODiscoveryHomeUIModel.SectionId, Unit> function13, Composer composer, final int i) {
        int i2;
        Function1<? super String, Unit> function14;
        Function1<? super XODiscoveryRoute, Unit> function15;
        Function1<? super XODiscoveryHomeUIModel.SectionId, Unit> function16;
        Composer startRestartGroup = composer.startRestartGroup(-426998949);
        ComposerKt.sourceInformation(startRestartGroup, "C(Sections)N(padding,selectedAssetType,sections,onInstrumentClick,onNavigationRequest,reloadSection)155@6432L2338,150@6264L2506:XODiscoveryHomePage.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(paddingValues) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(assetTypeEntity == null ? -1 : assetTypeEntity.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(linkedHashMap) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function14 = function1;
            i2 |= startRestartGroup.changedInstance(function14) ? 2048 : 1024;
        } else {
            function14 = function1;
        }
        if ((i & 24576) == 0) {
            function15 = function12;
            i2 |= startRestartGroup.changedInstance(function15) ? 16384 : 8192;
        } else {
            function15 = function12;
        }
        if ((196608 & i) == 0) {
            function16 = function13;
            i2 |= startRestartGroup.changedInstance(function16) ? 131072 : 65536;
        } else {
            function16 = function13;
        }
        if (!startRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-426998949, i2, -1, "com.moneyfarm.sections.instrument.discovery.Sections (XODiscoveryHomePage.kt:150)");
            }
            PaddingValues plus = PaddingUtilsKt.plus(paddingValues, PaddingKt.m1216PaddingValuesYgX7TsA$default(0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null));
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1970890045, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(linkedHashMap) | ((57344 & i2) == 16384) | ((i2 & b.p) == 32) | ((i2 & 7168) == 2048) | ((i2 & 458752) == 131072);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                final Function1<? super String, Unit> function17 = function14;
                final Function1<? super XODiscoveryRoute, Unit> function18 = function15;
                final Function1<? super XODiscoveryHomeUIModel.SectionId, Unit> function19 = function16;
                Function1 function110 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Sections$lambda$35$lambda$34;
                        Sections$lambda$35$lambda$34 = XODiscoveryHomePageKt.Sections$lambda$35$lambda$34(linkedHashMap, function18, assetTypeEntity, function17, function19, (LazyListScope) obj);
                        return Sections$lambda$35$lambda$34;
                    }
                };
                startRestartGroup.updateRememberedValue(function110);
                rememberedValue = function110;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LazyDslKt.LazyColumn(null, null, plus, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, startRestartGroup, 0, 491);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Sections$lambda$36;
                    Sections$lambda$36 = XODiscoveryHomePageKt.Sections$lambda$36(PaddingValues.this, assetTypeEntity, linkedHashMap, function1, function12, function13, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Sections$lambda$36;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Sections$lambda$35$lambda$34(LinkedHashMap linkedHashMap, final Function1 function1, final AssetTypeEntity assetTypeEntity, final Function1 function12, final Function1 function13, LazyListScope lazyListScope) {
        LazyListScope LazyColumn = lazyListScope;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            final UUID value = ((XODiscoveryHomeUIModel.SectionId) entry.getKey()).getValue();
            final XODiscoveryHomeUIModel.SectionUIModel sectionUIModel = (XODiscoveryHomeUIModel.SectionUIModel) entry.getValue();
            LazyListScope.item$default(LazyColumn, XODiscoveryHomeUIModel.SectionId.m19240boximpl(value), null, ComposableLambdaKt.composableLambdaInstance(1928771787, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Sections$lambda$35$lambda$34$lambda$30$lambda$29;
                    Sections$lambda$35$lambda$34$lambda$30$lambda$29 = XODiscoveryHomePageKt.Sections$lambda$35$lambda$34$lambda$30$lambda$29(XODiscoveryHomeUIModel.SectionUIModel.this, function1, assetTypeEntity, function12, function13, value, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Sections$lambda$35$lambda$34$lambda$30$lambda$29;
                }
            }), 2, null);
            LazyColumn = lazyListScope;
        }
        LazyListScope.item$default(lazyListScope, null, null, ComposableLambdaKt.composableLambdaInstance(1917178352, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit Sections$lambda$35$lambda$34$lambda$33;
                Sections$lambda$35$lambda$34$lambda$33 = XODiscoveryHomePageKt.Sections$lambda$35$lambda$34$lambda$33(AssetTypeEntity.this, function1, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return Sections$lambda$35$lambda$34$lambda$33;
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Sections$lambda$35$lambda$34$lambda$30$lambda$29(final XODiscoveryHomeUIModel.SectionUIModel sectionUIModel, final Function1 function1, final AssetTypeEntity assetTypeEntity, Function1 function12, final Function1 function13, final UUID uuid, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C:XODiscoveryHomePage.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1928771787, i, -1, "com.moneyfarm.sections.instrument.discovery.Sections.<anonymous>.<anonymous>.<anonymous>.<anonymous> (XODiscoveryHomePage.kt:158)");
            }
            if (!(sectionUIModel instanceof XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections)) {
                if (sectionUIModel instanceof XODiscoveryHomeUIModel.SectionUIModel.SingleCollection) {
                    composer.startReplaceGroup(-1876167447);
                    ComposerKt.sourceInformation(composer, "172@7204L335,181@7577L21,168@7010L606");
                    XODiscoveryHomeUIModel.SectionUIModel.SingleCollection singleCollection = (XODiscoveryHomeUIModel.SectionUIModel.SingleCollection) sectionUIModel;
                    ComposerKt.sourceInformationMarkerStart(composer, -1876161510, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
                    boolean changed = composer.changed(assetTypeEntity != null ? assetTypeEntity.ordinal() : -1) | composer.changed(function1) | composer.changedInstance(sectionUIModel);
                    Object rememberedValue = composer.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$22$lambda$21;
                                Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$22$lambda$21 = XODiscoveryHomePageKt.Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$22$lambda$21(Function1.this, assetTypeEntity, sectionUIModel);
                                return Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$22$lambda$21;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue);
                    }
                    Function0 function0 = (Function0) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, -1876149888, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
                    boolean changed2 = composer.changed(function13) | composer.changedInstance(uuid);
                    Object rememberedValue2 = composer.rememberedValue();
                    if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$24$lambda$23;
                                Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$24$lambda$23 = XODiscoveryHomePageKt.Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$24$lambda$23(Function1.this, uuid);
                                return Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$24$lambda$23;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    Collection(assetTypeEntity, singleCollection, function12, function0, (Function0) rememberedValue2, composer, 0);
                    composer.endReplaceGroup();
                } else if (sectionUIModel instanceof XODiscoveryHomeUIModel.SectionUIModel.CollectionGroup) {
                    composer.startReplaceGroup(-1876145479);
                    ComposerKt.sourceInformation(composer, "186@7784L354,195@8171L191,184@7694L686");
                    XOCollectionGroupUIModel m19257unboximpl = ((XODiscoveryHomeUIModel.SectionUIModel.CollectionGroup) sectionUIModel).m19257unboximpl();
                    ComposerKt.sourceInformationMarkerStart(composer, -1876142931, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
                    boolean changed3 = composer.changed(function1) | composer.changed(assetTypeEntity == null ? -1 : assetTypeEntity.ordinal());
                    Object rememberedValue3 = composer.rememberedValue();
                    if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$26$lambda$25;
                                Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$26$lambda$25 = XODiscoveryHomePageKt.Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$26$lambda$25(Function1.this, assetTypeEntity, (XOCollectionGroupUIModel.Item) obj);
                                return Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$26$lambda$25;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue3);
                    }
                    Function1 function14 = (Function1) rememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, -1876130710, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
                    boolean changed4 = composer.changed(function1) | composer.changedInstance(sectionUIModel) | composer.changed(assetTypeEntity != null ? assetTypeEntity.ordinal() : -1);
                    Object rememberedValue4 = composer.rememberedValue();
                    if (changed4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$28$lambda$27;
                                Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$28$lambda$27 = XODiscoveryHomePageKt.Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$28$lambda$27(Function1.this, sectionUIModel, assetTypeEntity);
                                return Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$28$lambda$27;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    m19232CollectionGroupE70m_QA(m19257unboximpl, function14, (Function0) rememberedValue4, composer, 0);
                    composer.endReplaceGroup();
                } else {
                    if (!(sectionUIModel instanceof XODiscoveryHomeUIModel.SectionUIModel.PromoCard)) {
                        composer.startReplaceGroup(-1876182024);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(-1876121774);
                    ComposerKt.sourceInformation(composer, "202@8452L135");
                    PromoBanner((XODiscoveryHomeUIModel.SectionUIModel.PromoCard) sectionUIModel, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), composer, 0, 0);
                    composer.endReplaceGroup();
                }
            } else {
                composer.startReplaceGroup(-1876180810);
                ComposerKt.sourceInformation(composer, "159@6633L299,159@6601L331");
                XOUIStateModel state = ((XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections) sectionUIModel).getState();
                ComposerKt.sourceInformationMarkerStart(composer, -1876179818, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
                boolean changed5 = composer.changed(function1) | composer.changed(assetTypeEntity != null ? assetTypeEntity.ordinal() : -1);
                Object rememberedValue5 = composer.rememberedValue();
                if (changed5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$20$lambda$19;
                            Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$20$lambda$19 = XODiscoveryHomePageKt.Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$20$lambda$19(Function1.this, assetTypeEntity, (XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item) obj);
                            return Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$20$lambda$19;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                m19233CuratedCollectionsRe7M2HI(state, (Function1) rememberedValue5, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$20$lambda$19(Function1 function1, AssetTypeEntity assetTypeEntity, XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new XODiscoveryRoute.AllAssets(assetTypeEntity, it.getCollectionId(), it.getCollectionTitle()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$22$lambda$21(Function1 function1, AssetTypeEntity assetTypeEntity, XODiscoveryHomeUIModel.SectionUIModel sectionUIModel) {
        XODiscoveryHomeUIModel.SectionUIModel.SingleCollection singleCollection = (XODiscoveryHomeUIModel.SectionUIModel.SingleCollection) sectionUIModel;
        function1.invoke(new XODiscoveryRoute.AllAssets(assetTypeEntity, singleCollection.getCollectionId(), singleCollection.getCollectionTitle()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$24$lambda$23(Function1 function1, UUID uuid) {
        function1.invoke(XODiscoveryHomeUIModel.SectionId.m19240boximpl(uuid));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$26$lambda$25(Function1 function1, AssetTypeEntity assetTypeEntity, XOCollectionGroupUIModel.Item it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new XODiscoveryRoute.AllAssets(assetTypeEntity, it.getCollectionId(), it.getLabel()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Sections$lambda$35$lambda$34$lambda$30$lambda$29$lambda$28$lambda$27(Function1 function1, XODiscoveryHomeUIModel.SectionUIModel sectionUIModel, AssetTypeEntity assetTypeEntity) {
        function1.invoke(new XODiscoveryRoute.CollectionGroup(((XODiscoveryHomeUIModel.SectionUIModel.CollectionGroup) sectionUIModel).m19257unboximpl().getType(), assetTypeEntity));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Sections$lambda$35$lambda$34$lambda$33(final AssetTypeEntity assetTypeEntity, final Function1 function1, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C210@8672L90,210@8637L125:XODiscoveryHomePage.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1917178352, i, -1, "com.moneyfarm.sections.instrument.discovery.Sections.<anonymous>.<anonymous>.<anonymous> (XODiscoveryHomePage.kt:210)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -132572182, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changed(assetTypeEntity != null ? assetTypeEntity.ordinal() : -1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit Sections$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31;
                        Sections$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31 = XODiscoveryHomePageKt.Sections$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31(Function1.this, assetTypeEntity);
                        return Sections$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BrowseAllButton(assetTypeEntity, (Function0) rememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Sections$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31(Function1 function1, AssetTypeEntity assetTypeEntity) {
        function1.invoke(new XODiscoveryRoute.AllAssets(assetTypeEntity, (String) null, (String) null, 6, (DefaultConstructorMarker) null));
        return Unit.INSTANCE;
    }

    private static final void PromoBanner(final XODiscoveryHomeUIModel.SectionUIModel.PromoCard promoCard, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(452441876);
        ComposerKt.sourceInformation(startRestartGroup, "C(PromoBanner)N(uiModel,modifier)218@8926L7,219@8965L7,228@9315L198,221@8978L541:XODiscoveryHomePage.kt#6i9sck");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(promoCard) : startRestartGroup.changedInstance(promoCard) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(452441876, i3, -1, "com.moneyfarm.sections.instrument.discovery.PromoBanner (XODiscoveryHomePage.kt:217)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume2;
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(promoCard.m19272getTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(promoCard.m19271getDescriptionJxLJQgU(), new MfSParam[0]);
            ImageModel image = promoCard.getImage();
            ImageModel.Drawable drawable = image instanceof ImageModel.Drawable ? (ImageModel.Drawable) image : null;
            Integer valueOf = drawable != null ? Integer.valueOf(drawable.m21355unboximpl()) : null;
            ImageModel image2 = promoCard.getImage();
            String m21362unboximpl = image2 instanceof ImageModel.Remote ? ((ImageModel.Remote) image2).m21362unboximpl() : null;
            InfoSmallCardKt.InfoSmallCard(modifier2, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, valueOf, m21362unboximpl != null ? m21362unboximpl : null, CardStyle.Tertiary.INSTANCE, ComposableLambdaKt.rememberComposableLambda(251099452, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PromoBanner$lambda$39;
                    PromoBanner$lambda$39 = XODiscoveryHomePageKt.PromoBanner$lambda$39(SmithersContext.this, promoCard, context, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PromoBanner$lambda$39;
                }
            }, startRestartGroup, 54), startRestartGroup, ((i3 >> 3) & 14) | 1572864 | (CardStyle.Tertiary.$stable << 15), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PromoBanner$lambda$40;
                    PromoBanner$lambda$40 = XODiscoveryHomePageKt.PromoBanner$lambda$40(XODiscoveryHomeUIModel.SectionUIModel.PromoCard.this, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return PromoBanner$lambda$40;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PromoBanner$lambda$39(SmithersContext smithersContext, final XODiscoveryHomeUIModel.SectionUIModel.PromoCard promoCard, final Context context, ColumnScope InfoSmallCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(InfoSmallCard, "$this$InfoSmallCard");
        ComposerKt.sourceInformation(composer, "C229@9420L83,229@9329L174:XODiscoveryHomePage.kt#6i9sck");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(251099452, i, -1, "com.moneyfarm.sections.instrument.discovery.PromoBanner.<anonymous> (XODiscoveryHomePage.kt:229)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(promoCard.m19270getCtaLabelJxLJQgU(), new MfSParam[0]);
            ButtonIcon.Right right = new ButtonIcon.Right(HugeIcons.INSTANCE.getIcon("link-square-02"));
            ComposerKt.sourceInformationMarkerStart(composer, 788408239, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context) | composer.changedInstance(promoCard);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PromoBanner$lambda$39$lambda$38$lambda$37;
                        PromoBanner$lambda$39$lambda$38$lambda$37 = XODiscoveryHomePageKt.PromoBanner$lambda$39$lambda$38$lambda$37(context, promoCard);
                        return PromoBanner$lambda$39$lambda$38$lambda$37;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LinkSimpleKt.m12065LinkSimple64BRcE(mo10998smithersCeaDx_A, null, 0, null, null, null, right, false, (Function0) rememberedValue, composer, ButtonIcon.Right.$stable << 18, 190);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PromoBanner$lambda$39$lambda$38$lambda$37(Context context, XODiscoveryHomeUIModel.SectionUIModel.PromoCard promoCard) {
        CommonUtils.Companion.startUrlCustomTab$default(CommonUtils.INSTANCE, context, promoCard.getUrl(), false, false, false, 0L, 60, null);
        return Unit.INSTANCE;
    }

    private static final String header(XODiscoveryHomeUIModel.SectionUIModel.SingleCollection singleCollection, AssetTypeEntity assetTypeEntity, Composer composer, int i) {
        String str;
        String m13497getDiscoverExecutionOnlyAssetCountAllLabelJxLJQgU;
        composer.startReplaceGroup(-343362124);
        ComposerKt.sourceInformation(composer, "C(header)N(selectedAssetType):XODiscoveryHomePage.kt#6i9sck");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-343362124, i, -1, "com.moneyfarm.sections.instrument.discovery.header (XODiscoveryHomePage.kt:237)");
        }
        String collectionTitle = singleCollection.getCollectionTitle();
        if (collectionTitle != null) {
            str = collectionTitle + " • " + singleCollection.getTotalCount();
        } else {
            str = null;
        }
        if (str != null) {
            composer.startReplaceGroup(741485368);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1511259902);
            ComposerKt.sourceInformation(composer, "*253@10323L7");
            switch (assetTypeEntity != null ? WhenMappings.$EnumSwitchMapping$0[assetTypeEntity.ordinal()] : -1) {
                case -1:
                    m13497getDiscoverExecutionOnlyAssetCountAllLabelJxLJQgU = MfSSmithersKey.INSTANCE.m13497getDiscoverExecutionOnlyAssetCountAllLabelJxLJQgU();
                    break;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    m13497getDiscoverExecutionOnlyAssetCountAllLabelJxLJQgU = MfSSmithersKey.INSTANCE.m13500getDiscoverExecutionOnlyAssetCountEtfLabelJxLJQgU();
                    break;
                case 2:
                    m13497getDiscoverExecutionOnlyAssetCountAllLabelJxLJQgU = MfSSmithersKey.INSTANCE.m13501getDiscoverExecutionOnlyAssetCountMutualFundLabelJxLJQgU();
                    break;
                case 3:
                    m13497getDiscoverExecutionOnlyAssetCountAllLabelJxLJQgU = MfSSmithersKey.INSTANCE.m13503getDiscoverExecutionOnlyAssetCountStockLabelJxLJQgU();
                    break;
                case 4:
                    m13497getDiscoverExecutionOnlyAssetCountAllLabelJxLJQgU = MfSSmithersKey.INSTANCE.m13498getDiscoverExecutionOnlyAssetCountBondLabelJxLJQgU();
                    break;
                case 5:
                case 6:
                case 7:
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return "";
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            str = ((SmithersContext) consume).mo10998smithersCeaDx_A(m13497getDiscoverExecutionOnlyAssetCountAllLabelJxLJQgU, new MfSParam((MfSParam.Key) MfSParam.Key.Count.INSTANCE, singleCollection.getTotalCount()));
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return str;
    }

    private static final void Collection(final AssetTypeEntity assetTypeEntity, final XODiscoveryHomeUIModel.SectionUIModel.SingleCollection singleCollection, final Function1<? super String, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function02, Composer composer, final int i) {
        int i2;
        Function1<? super String, Unit> function12;
        Composer startRestartGroup = composer.startRestartGroup(-688162771);
        ComposerKt.sourceInformation(startRestartGroup, "C(Collection)N(selectedAssetType,data,onInstrumentClick,onExpand,reloadSection):XODiscoveryHomePage.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(assetTypeEntity == null ? -1 : assetTypeEntity.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? startRestartGroup.changed(singleCollection) : startRestartGroup.changedInstance(singleCollection) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function12 = function1;
            i2 |= startRestartGroup.changedInstance(function12) ? 256 : 128;
        } else {
            function12 = function1;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(function02) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-688162771, i2, -1, "com.moneyfarm.sections.instrument.discovery.Collection (XODiscoveryHomePage.kt:263)");
            }
            XOUIStateModel<List<? extends XOAssetItemUIModel>> state = singleCollection.getState();
            if (Intrinsics.areEqual(state, XOUIStateModel.Error.INSTANCE)) {
                startRestartGroup.startReplaceGroup(-1177905979);
                ComposerKt.sourceInformation(startRestartGroup, "266@10721L25,265@10696L93,269@10813L107");
                int i3 = i2 >> 3;
                Header(header(singleCollection, assetTypeEntity, startRestartGroup, (i3 & 14) | ((i2 << 3) & b.p)), false, function0, startRestartGroup, i3 & 896, 2);
                AssetsCarousel.INSTANCE.ErrorPlaceholder(singleCollection.getViewMode(), function02, null, startRestartGroup, ((i2 >> 9) & b.p) | 3072, 4);
                startRestartGroup = startRestartGroup;
                startRestartGroup.endReplaceGroup();
            } else if (Intrinsics.areEqual(state, XOUIStateModel.Loading.INSTANCE)) {
                startRestartGroup.startReplaceGroup(-1177638263);
                ComposerKt.sourceInformation(startRestartGroup, "275@10967L32,280@11153L2,276@11008L147");
                Header("Assets", true, null, startRestartGroup, 54, 4);
                AssetsCarousel assetsCarousel = AssetsCarousel.INSTANCE;
                XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode viewMode = singleCollection.getViewMode();
                List<XOAssetItemUIModel> dummyInstruments = AssetsCarousel.INSTANCE.getDummyInstruments();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 100565071, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit Collection$lambda$44$lambda$43;
                            Collection$lambda$44$lambda$43 = XODiscoveryHomePageKt.Collection$lambda$44$lambda$43((String) obj);
                            return Collection$lambda$44$lambda$43;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                assetsCarousel.invoke(viewMode, dummyInstruments, null, true, (Function1) rememberedValue, startRestartGroup, 224256, 4);
                startRestartGroup = startRestartGroup;
                startRestartGroup.endReplaceGroup();
            } else {
                if (!(state instanceof XOUIStateModel.Success)) {
                    startRestartGroup.startReplaceGroup(100549419);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(-1177400090);
                ComposerKt.sourceInformation(startRestartGroup, "284@11230L25,283@11205L93,287@11307L153");
                int i4 = i2 >> 3;
                Header(header(singleCollection, assetTypeEntity, startRestartGroup, (i4 & 14) | ((i2 << 3) & b.p)), false, function0, startRestartGroup, i4 & 896, 2);
                AssetsCarousel.INSTANCE.invoke(singleCollection.getViewMode(), (List) ((XOUIStateModel.Success) singleCollection.getState()).getResult(), null, false, function12, startRestartGroup, (57344 & (i2 << 6)) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 12);
                startRestartGroup = startRestartGroup;
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Collection$lambda$45;
                    Collection$lambda$45 = XODiscoveryHomePageKt.Collection$lambda$45(AssetTypeEntity.this, singleCollection, function1, function0, function02, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Collection$lambda$45;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Collection$lambda$44$lambda$43(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final String getSectionTitle(XOCollectionGroupUIModel sectionTitle, Composer composer, int i) {
        String m13613getDiscoverExecutionOnlySectorsTitleJxLJQgU;
        Intrinsics.checkNotNullParameter(sectionTitle, "$this$sectionTitle");
        ComposerKt.sourceInformationMarkerStart(composer, 135375498, "C(<get-sectionTitle>)296@11587L7:XODiscoveryHomePage.kt#6i9sck");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(135375498, i, -1, "com.moneyfarm.sections.instrument.discovery.<get-sectionTitle> (XODiscoveryHomePage.kt:296)");
        }
        ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localSmithers);
        ComposerKt.sourceInformationMarkerEnd(composer);
        SmithersContext smithersContext = (SmithersContext) consume;
        int i2 = WhenMappings.$EnumSwitchMapping$1[sectionTitle.getType().ordinal()];
        if (i2 == 1) {
            m13613getDiscoverExecutionOnlySectorsTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13613getDiscoverExecutionOnlySectorsTitleJxLJQgU();
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m13613getDiscoverExecutionOnlySectorsTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13535getDiscoverExecutionOnlyGeographyTitleJxLJQgU();
        }
        String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(m13613getDiscoverExecutionOnlySectorsTitleJxLJQgU, new MfSParam[0]);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return mo10998smithersCeaDx_A;
    }

    /* renamed from: CollectionGroup-E70m_QA, reason: not valid java name */
    private static final void m19232CollectionGroupE70m_QA(final XOCollectionGroupUIModel xOCollectionGroupUIModel, final Function1<? super XOCollectionGroupUIModel.Item, Unit> function1, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1823302546);
        ComposerKt.sourceInformation(startRestartGroup, "C(CollectionGroup)N(data:com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel.SectionUIModel.CollectionGroup,onCollectionClick,onExpand):XODiscoveryHomePage.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(xOCollectionGroupUIModel) : startRestartGroup.changedInstance(xOCollectionGroupUIModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1823302546, i3, -1, "com.moneyfarm.sections.instrument.discovery.CollectionGroup (XODiscoveryHomePage.kt:305)");
            }
            final XOUIStateModel<List<XOCollectionGroupUIModel.Item>> m19254getStateimpl = XODiscoveryHomeUIModel.SectionUIModel.CollectionGroup.m19254getStateimpl(xOCollectionGroupUIModel);
            if (Intrinsics.areEqual(m19254getStateimpl, XOUIStateModel.Error.INSTANCE)) {
                startRestartGroup.startReplaceGroup(152918066);
                startRestartGroup.endReplaceGroup();
            } else if (Intrinsics.areEqual(m19254getStateimpl, XOUIStateModel.Loading.INSTANCE)) {
                startRestartGroup.startReplaceGroup(445545731);
                ComposerKt.sourceInformation(startRestartGroup, "308@12175L12,308@12163L25,313@12426L178,309@12201L403");
                Header(getSectionTitle(xOCollectionGroupUIModel, startRestartGroup, i3 & 14), false, null, startRestartGroup, 0, 6);
                PaddingValues m1216PaddingValuesYgX7TsA$default = PaddingKt.m1216PaddingValuesYgX7TsA$default(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 152928352, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit CollectionGroup_E70m_QA$lambda$48$lambda$47;
                            CollectionGroup_E70m_QA$lambda$48$lambda$47 = XODiscoveryHomePageKt.CollectionGroup_E70m_QA$lambda$48$lambda$47((LazyListScope) obj);
                            return CollectionGroup_E70m_QA$lambda$48$lambda$47;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                LazyDslKt.LazyRow(null, null, m1216PaddingValuesYgX7TsA$default, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, startRestartGroup, 817889280, 363);
                startRestartGroup = startRestartGroup;
                startRestartGroup.endReplaceGroup();
            } else {
                if (!(m19254getStateimpl instanceof XOUIStateModel.Success)) {
                    startRestartGroup.startReplaceGroup(152917243);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(446046536);
                ComposerKt.sourceInformation(startRestartGroup, "322@12678L12,322@12666L46,326@12907L259,323@12725L441");
                Header(getSectionTitle(xOCollectionGroupUIModel, startRestartGroup, i3 & 14), false, function0, startRestartGroup, i3 & 896, 2);
                PaddingValues m1216PaddingValuesYgX7TsA$default2 = PaddingKt.m1216PaddingValuesYgX7TsA$default(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 152943825, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(m19254getStateimpl) | ((i3 & b.p) == 32);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit CollectionGroup_E70m_QA$lambda$54$lambda$53;
                            CollectionGroup_E70m_QA$lambda$54$lambda$53 = XODiscoveryHomePageKt.CollectionGroup_E70m_QA$lambda$54$lambda$53(XOUIStateModel.this, function1, (LazyListScope) obj);
                            return CollectionGroup_E70m_QA$lambda$54$lambda$53;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                LazyDslKt.LazyRow(null, null, m1216PaddingValuesYgX7TsA$default2, false, m1080spacedBy0680j_42, null, null, false, null, (Function1) rememberedValue2, startRestartGroup, 0, 491);
                startRestartGroup = startRestartGroup;
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CollectionGroup_E70m_QA$lambda$55;
                    CollectionGroup_E70m_QA$lambda$55 = XODiscoveryHomePageKt.CollectionGroup_E70m_QA$lambda$55(XOCollectionGroupUIModel.this, function1, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                    return CollectionGroup_E70m_QA$lambda$55;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionGroup_E70m_QA$lambda$48$lambda$47(LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        for (int i = 0; i < 5; i++) {
            LazyListScope.item$default(LazyRow, null, null, ComposableSingletons$XODiscoveryHomePageKt.INSTANCE.m19178getLambda$1080366882$app_playStoreRelease(), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionGroup_E70m_QA$lambda$54$lambda$53(XOUIStateModel xOUIStateModel, final Function1 function1, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        for (final XOCollectionGroupUIModel.Item item : (Iterable) ((XOUIStateModel.Success) xOUIStateModel).getResult()) {
            LazyListScope.item$default(LazyRow, null, null, ComposableLambdaKt.composableLambdaInstance(887255617, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit CollectionGroup_E70m_QA$lambda$54$lambda$53$lambda$52$lambda$51;
                    CollectionGroup_E70m_QA$lambda$54$lambda$53$lambda$52$lambda$51 = XODiscoveryHomePageKt.CollectionGroup_E70m_QA$lambda$54$lambda$53$lambda$52$lambda$51(XOCollectionGroupUIModel.Item.this, function1, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return CollectionGroup_E70m_QA$lambda$54$lambda$53$lambda$52$lambda$51;
                }
            }), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionGroup_E70m_QA$lambda$54$lambda$53$lambda$52$lambda$51(final XOCollectionGroupUIModel.Item item, final Function1 function1, LazyItemScope item2, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item2, "$this$item");
        ComposerKt.sourceInformation(composer, "C329@13035L77,329@13011L101:XODiscoveryHomePage.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(887255617, i, -1, "com.moneyfarm.sections.instrument.discovery.CollectionGroup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (XODiscoveryHomePage.kt:329)");
            }
            XOPageCommonUI xOPageCommonUI = XOPageCommonUI.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2045841810, "CC(remember):XODiscoveryHomePage.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changed(item);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CollectionGroup_E70m_QA$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50$lambda$49;
                        CollectionGroup_E70m_QA$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50$lambda$49 = XODiscoveryHomePageKt.CollectionGroup_E70m_QA$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50$lambda$49(Function1.this, item);
                        return CollectionGroup_E70m_QA$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50$lambda$49;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            xOPageCommonUI.CollectionGroupCard(item, null, false, (Function0) rememberedValue, composer, 24576, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionGroup_E70m_QA$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50$lambda$49(Function1 function1, XOCollectionGroupUIModel.Item item) {
        function1.invoke(item);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void Header(final String str, boolean z, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        String str2;
        int i3;
        boolean z2;
        int i4;
        Function0<Unit> function02;
        final boolean z3;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        int i5;
        boolean z4;
        Function0<Unit> function04;
        Composer startRestartGroup = composer.startRestartGroup(513217293);
        ComposerKt.sourceInformation(startRestartGroup, "C(Header)N(label,shimmer,onExpand)339@13290L768:XODiscoveryHomePage.kt#6i9sck");
        if ((i & 6) == 0) {
            str2 = str;
            i3 = (startRestartGroup.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            z2 = z;
            i3 |= startRestartGroup.changed(z2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                function02 = function0;
                i3 |= startRestartGroup.changedInstance(function02) ? 256 : 128;
                if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    z3 = z2;
                    function03 = function02;
                } else {
                    if (i6 != 0) {
                        i5 = i4;
                        z4 = false;
                    } else {
                        i5 = i4;
                        z4 = z2;
                    }
                    Function0<Unit> function05 = i5 != 0 ? null : function02;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(513217293, i3, -1, "com.moneyfarm.sections.instrument.discovery.Header (XODiscoveryHomePage.kt:339)");
                    }
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 2, null), 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, startRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor);
                    } else {
                        startRestartGroup.useNode();
                    }
                    Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                    Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                    }
                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -440629776, "C355@13737L18,356@13788L6,357@13846L10,350@13598L267:XODiscoveryHomePage.kt#6i9sck");
                    boolean z5 = z4;
                    TextKt.m2626Text4IGK_g(str2, MfShimmerKt.m12098mfShimmerFAJjwEA(rowScopeInstance.weight(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 11, null), 1.0f, false), z4, 0L, null, 0L, null, null, startRestartGroup, i3 & b.p, 62), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6(), startRestartGroup, i3 & 14, 0, 65528);
                    startRestartGroup = startRestartGroup;
                    if (function05 == null) {
                        startRestartGroup.startReplaceGroup(-440358776);
                        startRestartGroup.endReplaceGroup();
                        function04 = function05;
                    } else {
                        startRestartGroup.startReplaceGroup(-440358775);
                        ComposerKt.sourceInformation(startRestartGroup, "*361@13940L7,360@13894L156");
                        ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object consume = startRestartGroup.consume(localSmithers);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        function04 = function05;
                        LinkSimpleKt.m12065LinkSimple64BRcE(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13538getDiscoverExecutionOnlyHomeSectionExpandCtaJxLJQgU(), new MfSParam[0]), null, 0, null, null, null, null, false, function04, startRestartGroup, 0, 254);
                        startRestartGroup.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function03 = function04;
                    z3 = z5;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Header$lambda$58;
                            Header$lambda$58 = XODiscoveryHomePageKt.Header$lambda$58(str, z3, function03, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return Header$lambda$58;
                        }
                    });
                    return;
                }
                return;
            }
            function02 = function0;
            if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z2 = z;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function02 = function0;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x012e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void BrowseAllButton(final AssetTypeEntity assetTypeEntity, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope endRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        String m13504getDiscoverExecutionOnlyBrowseAllAllCtaJxLJQgU;
        Composer startRestartGroup = composer.startRestartGroup(1510165255);
        ComposerKt.sourceInformation(startRestartGroup, "C(BrowseAllButton)N(selectedAssetType,onClick)368@14160L889:XODiscoveryHomePage.kt#6i9sck");
        int currentMarker = startRestartGroup.getCurrentMarker();
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(assetTypeEntity == null ? -1 : assetTypeEntity.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1510165255, i2, -1, "com.moneyfarm.sections.instrument.discovery.BrowseAllButton (XODiscoveryHomePage.kt:368)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1223paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            startRestartGroup.startReplaceGroup(39252800);
            ComposerKt.sourceInformation(startRestartGroup, "C386@14937L7,385@14893L154:XODiscoveryHomePage.kt#6i9sck");
            switch (assetTypeEntity != null ? WhenMappings.$EnumSwitchMapping$0[assetTypeEntity.ordinal()] : -1) {
                case -1:
                    m13504getDiscoverExecutionOnlyBrowseAllAllCtaJxLJQgU = MfSSmithersKey.INSTANCE.m13504getDiscoverExecutionOnlyBrowseAllAllCtaJxLJQgU();
                    ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localSmithers);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(((SmithersContext) consume).mo10998smithersCeaDx_A(m13504getDiscoverExecutionOnlyBrowseAllAllCtaJxLJQgU, new MfSParam[0]), null, ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, function0, startRestartGroup, (ButtonSimpleStyle.Secondary.$stable << 6) | ((i2 << 21) & 234881024), 250);
                    startRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        break;
                    }
                    break;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    m13504getDiscoverExecutionOnlyBrowseAllAllCtaJxLJQgU = MfSSmithersKey.INSTANCE.m13506getDiscoverExecutionOnlyBrowseAllEtfCtaJxLJQgU();
                    ProvidableCompositionLocal<SmithersContext> localSmithers2 = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume2 = startRestartGroup.consume(localSmithers2);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(((SmithersContext) consume2).mo10998smithersCeaDx_A(m13504getDiscoverExecutionOnlyBrowseAllAllCtaJxLJQgU, new MfSParam[0]), null, ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, function0, startRestartGroup, (ButtonSimpleStyle.Secondary.$stable << 6) | ((i2 << 21) & 234881024), 250);
                    startRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    break;
                case 2:
                    m13504getDiscoverExecutionOnlyBrowseAllAllCtaJxLJQgU = MfSSmithersKey.INSTANCE.m13507getDiscoverExecutionOnlyBrowseAllMutualFundCtaJxLJQgU();
                    ProvidableCompositionLocal<SmithersContext> localSmithers22 = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume22 = startRestartGroup.consume(localSmithers22);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(((SmithersContext) consume22).mo10998smithersCeaDx_A(m13504getDiscoverExecutionOnlyBrowseAllAllCtaJxLJQgU, new MfSParam[0]), null, ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, function0, startRestartGroup, (ButtonSimpleStyle.Secondary.$stable << 6) | ((i2 << 21) & 234881024), 250);
                    startRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    break;
                case 3:
                    m13504getDiscoverExecutionOnlyBrowseAllAllCtaJxLJQgU = MfSSmithersKey.INSTANCE.m13508getDiscoverExecutionOnlyBrowseAllStockCtaJxLJQgU();
                    ProvidableCompositionLocal<SmithersContext> localSmithers222 = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume222 = startRestartGroup.consume(localSmithers222);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(((SmithersContext) consume222).mo10998smithersCeaDx_A(m13504getDiscoverExecutionOnlyBrowseAllAllCtaJxLJQgU, new MfSParam[0]), null, ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, function0, startRestartGroup, (ButtonSimpleStyle.Secondary.$stable << 6) | ((i2 << 21) & 234881024), 250);
                    startRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    break;
                case 4:
                    m13504getDiscoverExecutionOnlyBrowseAllAllCtaJxLJQgU = MfSSmithersKey.INSTANCE.m13505getDiscoverExecutionOnlyBrowseAllBondCtaJxLJQgU();
                    ProvidableCompositionLocal<SmithersContext> localSmithers2222 = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume2222 = startRestartGroup.consume(localSmithers2222);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(((SmithersContext) consume2222).mo10998smithersCeaDx_A(m13504getDiscoverExecutionOnlyBrowseAllAllCtaJxLJQgU, new MfSParam[0]), null, ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, function0, startRestartGroup, (ButtonSimpleStyle.Secondary.$stable << 6) | ((i2 << 21) & 234881024), 250);
                    startRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    break;
                case 5:
                case 6:
                case 7:
                    startRestartGroup.endToMarker(currentMarker);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup != null) {
                        function2 = new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda32
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit BrowseAllButton$lambda$60$lambda$59;
                                BrowseAllButton$lambda$60$lambda$59 = XODiscoveryHomePageKt.BrowseAllButton$lambda$60$lambda$59(AssetTypeEntity.this, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                                return BrowseAllButton$lambda$60$lambda$59;
                            }
                        };
                        endRestartGroup.updateScope(function2);
                    }
                    return;
            }
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            function2 = new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BrowseAllButton$lambda$61;
                    BrowseAllButton$lambda$61 = XODiscoveryHomePageKt.BrowseAllButton$lambda$61(AssetTypeEntity.this, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                    return BrowseAllButton$lambda$61;
                }
            };
            endRestartGroup.updateScope(function2);
        }
    }

    /* renamed from: CuratedCollections-Re7M2HI, reason: not valid java name */
    private static final void m19233CuratedCollectionsRe7M2HI(final XOUIStateModel<? extends List<? extends XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item>> xOUIStateModel, final Function1<? super XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1461572276);
        ComposerKt.sourceInformation(startRestartGroup, "C(CuratedCollections)N(data:com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections,onCollectionClick)395@15360L1564,395@15297L1627:XODiscoveryHomePage.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(xOUIStateModel) : startRestartGroup.changedInstance(xOUIStateModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1461572276, i2, -1, "com.moneyfarm.sections.instrument.discovery.CuratedCollections (XODiscoveryHomePage.kt:395)");
            }
            CompositionLocalKt.CompositionLocalProvider(OverscrollKt.getLocalOverscrollFactory().provides(null), ComposableLambdaKt.rememberComposableLambda(-2071150452, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CuratedCollections_Re7M2HI$lambda$62;
                    CuratedCollections_Re7M2HI$lambda$62 = XODiscoveryHomePageKt.CuratedCollections_Re7M2HI$lambda$62(XOUIStateModel.this, function1, (Composer) obj, ((Integer) obj2).intValue());
                    return CuratedCollections_Re7M2HI$lambda$62;
                }
            }, startRestartGroup, 54), startRestartGroup, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CuratedCollections_Re7M2HI$lambda$63;
                    CuratedCollections_Re7M2HI$lambda$63 = XODiscoveryHomePageKt.CuratedCollections_Re7M2HI$lambda$63(XOUIStateModel.this, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                    return CuratedCollections_Re7M2HI$lambda$63;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CuratedCollections_Re7M2HI$lambda$62(XOUIStateModel xOUIStateModel, Function1 function1, Composer composer, int i) {
        List<XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item> list;
        String str;
        boolean z;
        ComposerKt.sourceInformation(composer, "C396@15393L7,418@16241L80,426@16539L18,427@16594L6,428@16660L10,422@16330L356,430@16695L223:XODiscoveryHomePage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2071150452, i, -1, "com.moneyfarm.sections.instrument.discovery.CuratedCollections.<anonymous> (XODiscoveryHomePage.kt:396)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SmithersContext smithersContext = (SmithersContext) consume;
            if (Intrinsics.areEqual(xOUIStateModel, XOUIStateModel.Error.INSTANCE)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                return Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(xOUIStateModel, XOUIStateModel.Loading.INSTANCE)) {
                list = CuratedCollectionsCarousel.INSTANCE.getShimmerEntries();
                str = "Curated collections";
                z = true;
            } else {
                if (!(xOUIStateModel instanceof XOUIStateModel.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                XOUIStateModel.Success success = (XOUIStateModel.Success) xOUIStateModel;
                String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13533getDiscoverExecutionOnlyCuratedCollectionAssetCountTitleJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Count.INSTANCE, ((List) success.getResult()).size()));
                list = (List) success.getResult();
                str = mo10998smithersCeaDx_A;
                z = false;
            }
            Header(str, z, null, composer, 0, 4);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13534getDiscoverExecutionOnlyCuratedCollectionDescriptionJxLJQgU(), new MfSParam[0]), MfShimmerKt.m12098mfShimmerFAJjwEA(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), z, 0L, null, 0L, null, null, composer, 0, 62), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65528);
            CuratedCollectionsCarousel.INSTANCE.invoke$app_playStoreRelease(list, function1, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null), z, composer, 24576, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final LiveDataResult<XODiscoveryHomeUIModel> XODiscoveryHomePage$lambda$0(State<? extends LiveDataResult<XODiscoveryHomeUIModel>> state) {
        return state.getValue();
    }
}
