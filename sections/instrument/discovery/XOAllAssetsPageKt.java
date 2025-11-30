package com.moneyfarm.sections.instrument.discovery;

import android.content.Context;
import android.view.View;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.DividerKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.ModalBottomSheetKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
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
import androidx.core.view.PointerIconCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.TextFieldKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.discovery.XOAllAssetsCustomListItem;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

/* compiled from: XOAllAssetsPage.kt */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\u001a/\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\u0010\n\u001aµ\u0001\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\r2\u0014\u0010\u000e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u001a\u0010\u0016\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u00172\u0014\u0010\u001a\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00010\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u001e2\u0014\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00010\u001b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u001eH\u0003¢\u0006\u0002\u0010!\u001a\u0019\u0010\u0012\u001a\u00020\u0013*\u00020\"2\u0006\u0010#\u001a\u00020$H\u0003¢\u0006\u0002\u0010%\u001a\u001d\u0010&\u001a\u00020\u00012\u0006\u0010#\u001a\u00020$2\u0006\u0010'\u001a\u00020(H\u0003¢\u0006\u0002\u0010)\u001a\u0016\u0010*\u001a\u0004\u0018\u00010+*\u00020,2\u0006\u0010#\u001a\u00020$H\u0002\u001a5\u0010-\u001a\u00020\u00012\u0006\u0010#\u001a\u00020$2\b\u0010.\u001a\u0004\u0018\u00010\u00182\u0014\u0010/\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00010\u001bH\u0003¢\u0006\u0002\u00100\u001a\u0017\u00101\u001a\u00020\u00012\u0006\u0010'\u001a\u000202H\u0003¢\u0006\u0004\b3\u00104\u001a\r\u00105\u001a\u00020\u0001H\u0003¢\u0006\u0002\u00106\u001a\r\u00107\u001a\u00020\u0001H\u0003¢\u0006\u0002\u00106\u001a\r\u00108\u001a\u00020\u0001H\u0003¢\u0006\u0002\u00106¨\u00069²\u0006\u0018\u0010\u000e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000fX\u008a\u0084\u0002²\u0006\u0010\u0010:\u001a\b\u0012\u0004\u0012\u00020;0\u000fX\u008a\u0084\u0002"}, d2 = {"XOAllAssetsPage", "", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "navController", "Landroidx/navigation/NavController;", "parentViewModel", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;", "viewModel", "Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsPageViewModel;", "(Lcom/moneyfarm/ds/delegators/AppRouter;Landroidx/navigation/NavController;Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsPageViewModel;Landroidx/compose/runtime/Composer;II)V", "XOAllAssetsPageLayout", "modifier", "Landroidx/compose/ui/Modifier;", "uiState", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel;", "Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem;", "pageTitle", "", "searchSupported", "", "onNavigateToFilters", "Lkotlin/Function2;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "Lcom/moneyfarm/sections/instrument/discovery/XOFiltersUIModel;", "onAssetTypeSelected", "Lkotlin/Function1;", "onInstrumentClick", "onRetryClick", "Lkotlin/Function0;", "onBrowseAllClick", "onSearchClick", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/domain/entities/LiveDataResult;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$AllAssets;", "sm", "Lcom/moneyfarm/core/strings/SmithersContext;", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$AllAssets;Lcom/moneyfarm/core/strings/SmithersContext;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "AllAssetsHeader", "data", "Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem$Header;", "(Lcom/moneyfarm/core/strings/SmithersContext;Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem$Header;Landroidx/compose/runtime/Composer;I)V", "showInvestmentAdviceDisclaimer", "Lcom/moneyfarm/dialogs/BottomSheetDialog;", "Landroid/content/Context;", "BrowseAllButtonSection", XODiscoveryRoute.AllAssetsFilters.SELECT_ASSET_TYPE_PARAM, "onClick", "(Lcom/moneyfarm/core/strings/SmithersContext;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Footer", "Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem$Footer;", "Footer-DbDRdHg", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "XOAllAssetsPagePreview_Loading", "(Landroidx/compose/runtime/Composer;I)V", "XOAllAssetsPagePreview_Error", "XOAllAssetsPagePreview_Success", "app_playStoreRelease", "parentUiState", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XOAllAssetsPageKt {

    /* compiled from: XOAllAssetsPage.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AllAssetsHeader$lambda$55(SmithersContext smithersContext, XOAllAssetsCustomListItem.Header header, int i, Composer composer, int i2) {
        AllAssetsHeader(smithersContext, header, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowseAllButtonSection$lambda$62(SmithersContext smithersContext, AssetTypeEntity assetTypeEntity, Function1 function1, int i, Composer composer, int i2) {
        BrowseAllButtonSection(smithersContext, assetTypeEntity, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Footer_DbDRdHg$lambda$63(String str, int i, Composer composer, int i2) {
        m19216FooterDbDRdHg(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPage$lambda$15(AppRouter appRouter, NavController navController, XODiscoveryParentViewModel xODiscoveryParentViewModel, XOAllAssetsPageViewModel xOAllAssetsPageViewModel, int i, int i2, Composer composer, int i3) {
        XOAllAssetsPage(appRouter, navController, xODiscoveryParentViewModel, xOAllAssetsPageViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$48(Modifier modifier, LiveDataResult liveDataResult, String str, boolean z, Function2 function2, Function1 function1, Function1 function12, Function0 function0, Function1 function13, Function0 function02, int i, int i2, Composer composer, int i3) {
        XOAllAssetsPageLayout(modifier, liveDataResult, str, z, function2, function1, function12, function0, function13, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPagePreview_Error$lambda$65(int i, Composer composer, int i2) {
        XOAllAssetsPagePreview_Error(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPagePreview_Loading$lambda$64(int i, Composer composer, int i2) {
        XOAllAssetsPagePreview_Loading(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPagePreview_Success$lambda$66(int i, Composer composer, int i2) {
        XOAllAssetsPagePreview_Success(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0099, code lost:
    
        if ((r26 & 1) != 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00c8, code lost:
    
        if (r8 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void XOAllAssetsPage(AppRouter appRouter, final NavController navController, final XODiscoveryParentViewModel parentViewModel, final XOAllAssetsPageViewModel viewModel, Composer composer, final int i, final int i2) {
        final AppRouter appRouter2;
        int i3;
        Composer composer2;
        Object obj;
        int i4;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(parentViewModel, "parentViewModel");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(1367654644);
        ComposerKt.sourceInformation(startRestartGroup, "C(XOAllAssetsPage)N(appRouter,navController,parentViewModel,viewModel)64@3155L7,65@3204L29,66@3287L29,68@3332L29,69@3432L21,69@3402L52,73@3572L7,73@3548L32,75@3665L180,80@3877L26,81@3933L159,86@4117L307,95@4453L98,98@4577L108,71@3460L1231:XOAllAssetsPage.kt#6i9sck");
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
            ComposerKt.sourceInformation(startRestartGroup, "63@2996L12");
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    startRestartGroup.startReplaceableGroup(-1168520582);
                    Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                    startRestartGroup.startReplaceableGroup(855682618);
                    boolean changed = startRestartGroup.changed((Object) null) | startRestartGroup.changed(currentKoinScope);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (!changed) {
                        obj = rememberedValue;
                    }
                    Object obj2 = Scope.get$default(currentKoinScope, Reflection.getOrCreateKotlinClass(AppRouter.class), null, null, 4, null);
                    startRestartGroup.updateRememberedValue(obj2);
                    obj = obj2;
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    appRouter2 = (AppRouter) obj;
                    i3 &= -15;
                }
                int i5 = i3;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1367654644, i5, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPage (XOAllAssetsPage.kt:63)");
                }
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final Context context = (Context) consume;
                State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
                final State collectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(parentViewModel.getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
                int i6 = i5 >> 3;
                XOPageCommonUI.INSTANCE.BindToParent(viewModel, parentViewModel, startRestartGroup, ((i5 >> 9) & 14) | 384 | (i6 & b.p));
                XOAllAssetsFiltersSheetResultBridge xOAllAssetsFiltersSheetResultBridge = XOAllAssetsFiltersSheetResultBridge.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 56136329, "CC(remember):XOAllAssetsPage.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(viewModel);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = (KFunction) new XOAllAssetsPageKt$XOAllAssetsPage$1$1(viewModel);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                xOAllAssetsFiltersSheetResultBridge.ResultListener(navController, (Function1) ((KFunction) rememberedValue2), startRestartGroup, (i6 & 14) | 384);
                LiveDataResult<XOPagingUIModel<XOAllAssetsCustomListItem>> XOAllAssetsPage$lambda$0 = XOAllAssetsPage$lambda$0(collectAsStateWithLifecycle);
                XODiscoveryRoute.AllAssets navArgs = viewModel.getNavArgs();
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                String pageTitle = pageTitle(navArgs, (SmithersContext) consume2, startRestartGroup, 0);
                boolean searchSupported = viewModel.getSearchSupported();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 56143944, "CC(remember):XOAllAssetsPage.kt#9igjgp");
                boolean changedInstance2 = startRestartGroup.changedInstance(navController);
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            Unit XOAllAssetsPage$lambda$4$lambda$3;
                            XOAllAssetsPage$lambda$4$lambda$3 = XOAllAssetsPageKt.XOAllAssetsPage$lambda$4$lambda$3(NavController.this, (AssetTypeEntity) obj3, (XOFiltersUIModel) obj4);
                            return XOAllAssetsPage$lambda$4$lambda$3;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                Function2 function2 = (Function2) rememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 56150574, "CC(remember):XOAllAssetsPage.kt#9igjgp");
                boolean changedInstance3 = startRestartGroup.changedInstance(viewModel);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = (KFunction) new XOAllAssetsPageKt$XOAllAssetsPage$3$1(viewModel);
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Function1 function1 = (Function1) ((KFunction) rememberedValue4);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 56152499, "CC(remember):XOAllAssetsPage.kt#9igjgp");
                boolean changedInstance4 = startRestartGroup.changedInstance(parentViewModel) | startRestartGroup.changedInstance(appRouter2) | startRestartGroup.changedInstance(context);
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (changedInstance4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            Unit XOAllAssetsPage$lambda$8$lambda$7;
                            XOAllAssetsPage$lambda$8$lambda$7 = XOAllAssetsPageKt.XOAllAssetsPage$lambda$8$lambda$7(XODiscoveryParentViewModel.this, appRouter2, context, (String) obj3);
                            return XOAllAssetsPage$lambda$8$lambda$7;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue5);
                }
                Function1 function12 = (Function1) rememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 56158535, "CC(remember):XOAllAssetsPage.kt#9igjgp");
                boolean changed2 = startRestartGroup.changed(collectAsStateWithLifecycle2) | startRestartGroup.changedInstance(parentViewModel) | startRestartGroup.changedInstance(viewModel);
                Object rememberedValue6 = startRestartGroup.rememberedValue();
                if (changed2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit XOAllAssetsPage$lambda$10$lambda$9;
                            XOAllAssetsPage$lambda$10$lambda$9 = XOAllAssetsPageKt.XOAllAssetsPage$lambda$10$lambda$9(XODiscoveryParentViewModel.this, viewModel, collectAsStateWithLifecycle2);
                            return XOAllAssetsPage$lambda$10$lambda$9;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue6);
                }
                Function0 function0 = (Function0) rememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 56169078, "CC(remember):XOAllAssetsPage.kt#9igjgp");
                boolean changedInstance5 = startRestartGroup.changedInstance(navController);
                Object rememberedValue7 = startRestartGroup.rememberedValue();
                if (changedInstance5 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue7 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            Unit XOAllAssetsPage$lambda$12$lambda$11;
                            XOAllAssetsPage$lambda$12$lambda$11 = XOAllAssetsPageKt.XOAllAssetsPage$lambda$12$lambda$11(NavController.this, (AssetTypeEntity) obj3);
                            return XOAllAssetsPage$lambda$12$lambda$11;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue7);
                }
                Function1 function13 = (Function1) rememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 56173056, "CC(remember):XOAllAssetsPage.kt#9igjgp");
                boolean changedInstance6 = startRestartGroup.changedInstance(navController) | startRestartGroup.changedInstance(viewModel);
                Object rememberedValue8 = startRestartGroup.rememberedValue();
                if (changedInstance6 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue8 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit XOAllAssetsPage$lambda$14$lambda$13;
                            XOAllAssetsPage$lambda$14$lambda$13 = XOAllAssetsPageKt.XOAllAssetsPage$lambda$14$lambda$13(NavController.this, viewModel);
                            return XOAllAssetsPage$lambda$14$lambda$13;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                XOAllAssetsPageLayout(null, XOAllAssetsPage$lambda$0, pageTitle, searchSupported, function2, function1, function12, function0, function13, (Function0) rememberedValue8, startRestartGroup, 0, 1);
                Composer composer3 = startRestartGroup;
                composer2 = composer3;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    composer2 = composer3;
                }
            } else {
                startRestartGroup.skipToGroupEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
            composer2 = startRestartGroup;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Unit XOAllAssetsPage$lambda$15;
                    XOAllAssetsPage$lambda$15 = XOAllAssetsPageKt.XOAllAssetsPage$lambda$15(AppRouter.this, navController, parentViewModel, viewModel, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                    return XOAllAssetsPage$lambda$15;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPage$lambda$4$lambda$3(NavController navController, AssetTypeEntity assetTypeEntity, XOFiltersUIModel filtersUIModel) {
        Intrinsics.checkNotNullParameter(filtersUIModel, "filtersUIModel");
        NavController.navigate$default(navController, new XODiscoveryRoute.AllAssetsFilters(assetTypeEntity, filtersUIModel).buildRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPage$lambda$8$lambda$7(XODiscoveryParentViewModel xODiscoveryParentViewModel, AppRouter appRouter, Context context, String instrumentId) {
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        AppRoute instrumentRoute = XOPageViewModelCommon.INSTANCE.getInstrumentRoute(xODiscoveryParentViewModel, instrumentId);
        if (instrumentRoute != null) {
            AppRouter.navigateTo$default(appRouter, context, instrumentRoute, false, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPage$lambda$10$lambda$9(XODiscoveryParentViewModel xODiscoveryParentViewModel, XOAllAssetsPageViewModel xOAllAssetsPageViewModel, State state) {
        LiveDataResult<XODiscoveryParentModel> XOAllAssetsPage$lambda$1 = XOAllAssetsPage$lambda$1(state);
        if ((XOAllAssetsPage$lambda$1 instanceof LiveDataResult.ErrorException) || (XOAllAssetsPage$lambda$1 instanceof LiveDataResult.Failure)) {
            xODiscoveryParentViewModel.reloadPage();
        } else if (!(XOAllAssetsPage$lambda$1 instanceof LiveDataResult.Loading)) {
            if (!(XOAllAssetsPage$lambda$1 instanceof LiveDataResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            xOAllAssetsPageViewModel.reloadPage();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPage$lambda$12$lambda$11(NavController navController, AssetTypeEntity assetTypeEntity) {
        NavController.navigate$default(navController, new XODiscoveryRoute.AllAssets(assetTypeEntity, (String) null, (String) null, 6, (DefaultConstructorMarker) null), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPage$lambda$14$lambda$13(NavController navController, XOAllAssetsPageViewModel xOAllAssetsPageViewModel) {
        NavController.navigate$default(navController, new XODiscoveryRoute.Search(xOAllAssetsPageViewModel.getNavArgs().getSelectedAssetType()), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void XOAllAssetsPageLayout(Modifier modifier, final LiveDataResult<XOPagingUIModel<XOAllAssetsCustomListItem>> liveDataResult, final String str, final boolean z, final Function2<? super AssetTypeEntity, ? super XOFiltersUIModel, Unit> function2, final Function1<? super AssetTypeEntity, Unit> function1, final Function1<? super String, Unit> function12, final Function0<Unit> function0, final Function1<? super AssetTypeEntity, Unit> function13, final Function0<Unit> function02, Composer composer, final int i, final int i2) {
        int i3;
        Composer composer2;
        final Modifier modifier2;
        Composer startRestartGroup = composer.startRestartGroup(-597446416);
        ComposerKt.sourceInformation(startRestartGroup, "C(XOAllAssetsPageLayout)N(modifier,uiState,pageTitle,searchSupported,onNavigateToFilters,onAssetTypeSelected,onInstrumentClick,onRetryClick,onBrowseAllClick,onSearchClick)117@5210L7,118@5234L24,119@5286L106,124@5438L76,124@5398L116,133@5637L343,143@5987L5612,130@5520L6079:XOAllAssetsPage.kt#6i9sck");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(liveDataResult) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(function1) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(function12) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(function0) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(function13) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(function02) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
        }
        if (!startRestartGroup.shouldExecute((306783379 & i3) != 306783378, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-597446416, i3, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageLayout (XOAllAssetsPage.kt:116)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i5 = i3;
            final ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(ModalBottomSheetValue.Hidden, null, null, true, startRestartGroup, 3078, 6);
            boolean isVisible = rememberModalBottomSheetState.isVisible();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1379635740, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(coroutineScope) | startRestartGroup.changedInstance(rememberModalBottomSheetState);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit XOAllAssetsPageLayout$lambda$17$lambda$16;
                        XOAllAssetsPageLayout$lambda$17$lambda$16 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$17$lambda$16(CoroutineScope.this, rememberModalBottomSheetState);
                        return XOAllAssetsPageLayout$lambda$17$lambda$16;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BackHandlerKt.BackHandler(isVisible, (Function0) rememberedValue2, startRestartGroup, 0, 0);
            Modifier modifier4 = modifier3;
            MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(ComposableLambdaKt.rememberComposableLambda(1482946503, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOAllAssetsPageLayout$lambda$21;
                    XOAllAssetsPageLayout$lambda$21 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$21(LiveDataResult.this, rememberModalBottomSheetState, coroutineScope, (Composer) obj, ((Integer) obj2).intValue());
                    return XOAllAssetsPageLayout$lambda$21;
                }
            }, startRestartGroup, 54), modifier4, null, rememberModalBottomSheetState, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-885461730, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOAllAssetsPageLayout$lambda$47;
                    XOAllAssetsPageLayout$lambda$47 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$47(LiveDataResult.this, str, z, function02, function2, rememberModalBottomSheetState, coroutineScope, smithersContext, function1, function12, function0, function13, (Composer) obj, ((Integer) obj2).intValue());
                    return XOAllAssetsPageLayout$lambda$47;
                }
            }, startRestartGroup, 54), startRestartGroup, ((i5 << 3) & b.p) | 6 | (ModalBottomSheetState.$stable << 9), 6, PointerIconCompat.TYPE_NO_DROP);
            composer2 = startRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOAllAssetsPageLayout$lambda$48;
                    XOAllAssetsPageLayout$lambda$48 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$48(Modifier.this, liveDataResult, str, z, function2, function1, function12, function0, function13, function02, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return XOAllAssetsPageLayout$lambda$48;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$17$lambda$16(CoroutineScope coroutineScope, ModalBottomSheetState modalBottomSheetState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new XOAllAssetsPageKt$XOAllAssetsPageLayout$1$1$1(modalBottomSheetState, null), 3, null);
        return Unit.INSTANCE;
    }

    private static final void XOAllAssetsPageLayout$lambda$21$onClosed(ModalBottomSheetState modalBottomSheetState, CoroutineScope coroutineScope) {
        if (modalBottomSheetState.isVisible()) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new XOAllAssetsPageKt$XOAllAssetsPageLayout$2$onClosed$1(modalBottomSheetState, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$21(LiveDataResult liveDataResult, final ModalBottomSheetState modalBottomSheetState, final CoroutineScope coroutineScope, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:XOAllAssetsPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1482946503, i, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageLayout.<anonymous> (XOAllAssetsPage.kt:134)");
            }
            LiveDataResult.Success success = liveDataResult instanceof LiveDataResult.Success ? (LiveDataResult.Success) liveDataResult : null;
            XOPagingUIModel xOPagingUIModel = success != null ? (XOPagingUIModel) success.getData() : null;
            if (xOPagingUIModel == null) {
                composer.startReplaceGroup(425895571);
            } else {
                composer.startReplaceGroup(425895572);
                ComposerKt.sourceInformation(composer, "*140@5941L14,140@5889L67");
                AssetTypeEntity activeAssetType = xOPagingUIModel.getActiveAssetType();
                ComposerKt.sourceInformationMarkerStart(composer, 732568834, "CC(remember):XOAllAssetsPage.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(modalBottomSheetState) | composer.changedInstance(coroutineScope);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit XOAllAssetsPageLayout$lambda$21$lambda$20$lambda$19$lambda$18;
                            XOAllAssetsPageLayout$lambda$21$lambda$20$lambda$19$lambda$18 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$21$lambda$20$lambda$19$lambda$18(ModalBottomSheetState.this, coroutineScope);
                            return XOAllAssetsPageLayout$lambda$21$lambda$20$lambda$19$lambda$18;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                AdvancedFiltersContentKt.AdvanceFilterContent(activeAssetType, (Function0) rememberedValue, composer, 0);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$21$lambda$20$lambda$19$lambda$18(ModalBottomSheetState modalBottomSheetState, CoroutineScope coroutineScope) {
        XOAllAssetsPageLayout$lambda$21$onClosed(modalBottomSheetState, coroutineScope);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$47(final LiveDataResult liveDataResult, final String str, final boolean z, final Function0 function0, final Function2 function2, final ModalBottomSheetState modalBottomSheetState, final CoroutineScope coroutineScope, final SmithersContext smithersContext, final Function1 function1, final Function1 function12, final Function0 function02, final Function1 function13, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C145@6030L3164,209@9205L2388,144@5997L5596:XOAllAssetsPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-885461730, i, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageLayout.<anonymous> (XOAllAssetsPage.kt:144)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1450670785, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOAllAssetsPageLayout$lambda$47$lambda$35;
                    XOAllAssetsPageLayout$lambda$47$lambda$35 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$47$lambda$35(LiveDataResult.this, str, z, function0, function2, modalBottomSheetState, coroutineScope, smithersContext, function1, (Composer) obj, ((Integer) obj2).intValue());
                    return XOAllAssetsPageLayout$lambda$47$lambda$35;
                }
            }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(409990886, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit XOAllAssetsPageLayout$lambda$47$lambda$46;
                    XOAllAssetsPageLayout$lambda$47$lambda$46 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$47$lambda$46(LiveDataResult.this, function12, function02, z, smithersContext, function13, function0, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return XOAllAssetsPageLayout$lambda$47$lambda$46;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$47$lambda$35(final LiveDataResult liveDataResult, final String str, final boolean z, final Function0 function0, final Function2 function2, final ModalBottomSheetState modalBottomSheetState, final CoroutineScope coroutineScope, final SmithersContext smithersContext, final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C147@6087L19,151@6240L2150,146@6048L3132:XOAllAssetsPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1450670785, i, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageLayout.<anonymous>.<anonymous> (XOAllAssetsPage.kt:146)");
            }
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(765625000, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$22;
                    XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$22 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$22(str, (Composer) obj, ((Integer) obj2).intValue());
                    return XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$22;
                }
            }, composer, 54);
            Function2<Composer, Integer, Unit> m19172getLambda$1969757524$app_playStoreRelease = ComposableSingletons$XOAllAssetsPageKt.INSTANCE.m19172getLambda$1969757524$app_playStoreRelease();
            ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-780192171, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32;
                    XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32(LiveDataResult.this, z, function0, function2, modalBottomSheetState, coroutineScope, smithersContext, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32;
                }
            }, composer, 54);
            ComposableLambda composableLambda = null;
            LiveDataResult.Success success = liveDataResult instanceof LiveDataResult.Success ? (LiveDataResult.Success) liveDataResult : null;
            final XOPagingUIModel xOPagingUIModel = success != null ? (XOPagingUIModel) success.getData() : null;
            if (xOPagingUIModel == null) {
                composer.startReplaceGroup(-969986455);
            } else {
                composer.startReplaceGroup(-969986454);
                ComposerKt.sourceInformation(composer, "");
                if (xOPagingUIModel.getSelectableAssetTypes() == null) {
                    composer.startReplaceGroup(-17169166);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-17088752);
                    ComposerKt.sourceInformation(composer, "196@8628L486");
                    ComposableLambda rememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1359722275, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$34$lambda$33;
                            XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$34$lambda$33 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$34$lambda$33(SmithersContext.this, xOPagingUIModel, function1, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$34$lambda$33;
                        }
                    }, composer, 54);
                    composer.endReplaceGroup();
                    composableLambda = rememberComposableLambda3;
                }
            }
            composer.endReplaceGroup();
            MfToolbarKt.MfToolbar(rememberComposableLambda, null, null, false, m19172getLambda$1969757524$app_playStoreRelease, rememberComposableLambda2, composableLambda, composer, 221190, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$22(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C147@6089L15:XOAllAssetsPage.kt#6i9sck");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(765625000, i, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageLayout.<anonymous>.<anonymous>.<anonymous> (XOAllAssetsPage.kt:147)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32(LiveDataResult liveDataResult, boolean z, final Function0 function0, final Function2 function2, final ModalBottomSheetState modalBottomSheetState, final CoroutineScope coroutineScope, final SmithersContext smithersContext, RowScope MfToolbar, Composer composer, int i) {
        int i2;
        int i3;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(MfToolbar, "$this$MfToolbar");
        ComposerKt.sourceInformation(composer2, "C:XOAllAssetsPage.kt#6i9sck");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-780192171, i, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageLayout.<anonymous>.<anonymous>.<anonymous> (XOAllAssetsPage.kt:152)");
            }
            LiveDataResult.Success success = liveDataResult instanceof LiveDataResult.Success ? (LiveDataResult.Success) liveDataResult : null;
            final XOPagingUIModel xOPagingUIModel = success != null ? (XOPagingUIModel) success.getData() : null;
            if (xOPagingUIModel == null) {
                composer2.startReplaceGroup(1658172930);
            } else {
                composer2.startReplaceGroup(1658172931);
                ComposerKt.sourceInformation(composer2, "");
                if (!z || FeatureProviders.INSTANCE.isEnabled(new Feature.XoAdvancedFilters())) {
                    composer2.startReplaceGroup(-179808806);
                } else {
                    composer2.startReplaceGroup(-173425906);
                    ComposerKt.sourceInformation(composer2, "155@6534L95,154@6474L189");
                    XOPageCommonUI xOPageCommonUI = XOPageCommonUI.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 132956263, "CC(remember):XOAllAssetsPage.kt#9igjgp");
                    boolean changed = composer2.changed(function0);
                    Object rememberedValue = composer2.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$24$lambda$23;
                                XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$24$lambda$23 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$24$lambda$23(Function0.this);
                                return XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$24$lambda$23;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    xOPageCommonUI.SearchButton((Function0) rememberedValue, null, composer2, 384, 2);
                }
                composer2.endReplaceGroup();
                if (xOPagingUIModel.getFiltersUIModel() == null) {
                    i2 = 54;
                    i3 = -179808806;
                    composer2.startReplaceGroup(-179808806);
                } else {
                    composer2.startReplaceGroup(-173085805);
                    ComposerKt.sourceInformation(composer2, "163@6846L138,166@7019L416,162@6788L647");
                    ComposerKt.sourceInformationMarkerStart(composer2, 132966290, "CC(remember):XOAllAssetsPage.kt#9igjgp");
                    boolean changed2 = composer2.changed(function2) | composer2.changedInstance(xOPagingUIModel);
                    Object rememberedValue2 = composer2.rememberedValue();
                    if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$26$lambda$25;
                                XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$26$lambda$25 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$26$lambda$25(Function2.this, xOPagingUIModel);
                                return XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$26$lambda$25;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    i3 = -179808806;
                    i2 = 54;
                    IconButtonKt.IconButton((Function0) rememberedValue2, null, false, null, ComposableLambdaKt.rememberComposableLambda(1450134746, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$27;
                            XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$27 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$27(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                            return XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$27;
                        }
                    }, composer2, 54), composer, 24576, 14);
                    composer2 = composer;
                }
                composer2.endReplaceGroup();
                if (!xOPagingUIModel.getShowAdvancedFilters()) {
                    composer2.startReplaceGroup(i3);
                } else {
                    composer2.startReplaceGroup(-172319609);
                    ComposerKt.sourceInformation(composer2, "177@7615L241,182@7891L421,176@7557L755");
                    ComposerKt.sourceInformationMarkerStart(composer2, 132991001, "CC(remember):XOAllAssetsPage.kt#9igjgp");
                    boolean changedInstance = composer2.changedInstance(modalBottomSheetState) | composer2.changedInstance(coroutineScope);
                    Object rememberedValue3 = composer2.rememberedValue();
                    if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$29$lambda$28;
                                XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$29$lambda$28 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$29$lambda$28(ModalBottomSheetState.this, coroutineScope);
                                return XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$29$lambda$28;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    IconButtonKt.IconButton((Function0) rememberedValue3, null, false, null, ComposableLambdaKt.rememberComposableLambda(-1866484423, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$30;
                            XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$30 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$30(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                            return XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$30;
                        }
                    }, composer2, i2), composer2, 24576, 14);
                }
                composer2.endReplaceGroup();
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$24$lambda$23(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$26$lambda$25(Function2 function2, XOPagingUIModel xOPagingUIModel) {
        function2.invoke(xOPagingUIModel.getActiveAssetType(), xOPagingUIModel.getFiltersUIModel());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$27(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C167@7057L344:XOAllAssetsPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1450134746, i, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (XOAllAssetsPage.kt:167)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("sorting-05"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13532getDiscoverExecutionOnlyCollectionsSortModalTitleJxLJQgU(), new MfSParam[0]), SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12337getUniconSmallD9Ej5fM()), 0L, false, 0, composer, HugeIcons.$stable, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$29$lambda$28(ModalBottomSheetState modalBottomSheetState, CoroutineScope coroutineScope) {
        if (!modalBottomSheetState.isVisible()) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new XOAllAssetsPageKt$XOAllAssetsPageLayout$3$1$2$1$4$1$1(modalBottomSheetState, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$32$lambda$31$lambda$30(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C183@7929L349:XOAllAssetsPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1866484423, i, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (XOAllAssetsPage.kt:183)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("filter-vertical"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13532getDiscoverExecutionOnlyCollectionsSortModalTitleJxLJQgU(), new MfSParam[0]), SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12337getUniconSmallD9Ej5fM()), 0L, false, 0, composer, HugeIcons.$stable, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$47$lambda$35$lambda$34$lambda$33(SmithersContext smithersContext, XOPagingUIModel xOPagingUIModel, Function1 function1, ColumnScope let, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(let, "$this$let");
        ComposerKt.sourceInformation(composer, "C197@8677L407:XOAllAssetsPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1359722275, i, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous> (XOAllAssetsPage.kt:197)");
            }
            XOPageCommonUI.INSTANCE.AssetTypeChips(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 7, null), smithersContext, xOPagingUIModel.getSelectableAssetTypes(), xOPagingUIModel.getActiveAssetType(), function1, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$47$lambda$46(LiveDataResult liveDataResult, Function1 function1, Function0 function0, boolean z, final SmithersContext smithersContext, final Function1 function12, final Function0 function02, PaddingValues scaffoldPadding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(scaffoldPadding, "scaffoldPadding");
        ComposerKt.sourceInformation(composer, "CN(scaffoldPadding)210@9238L2345:XOAllAssetsPage.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(scaffoldPadding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(409990886, i2, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageLayout.<anonymous>.<anonymous> (XOAllAssetsPage.kt:210)");
            }
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1225paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -428970368, "C221@9720L473,215@9421L1082:XOAllAssetsPage.kt#6i9sck");
            XOPageCommonUI.INSTANCE.Content(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), scaffoldPadding, liveDataResult, function1, function0, ComposableLambdaKt.rememberComposableLambda(-920752562, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$36;
                    XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$36 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$36(SmithersContext.this, function12, (XOAllAssetsCustomListItem) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$36;
                }
            }, composer, 54), null, ComposableSingletons$XOAllAssetsPageKt.INSTANCE.getLambda$660046884$app_playStoreRelease(), composer, ((i2 << 3) & b.p) | 113442816, 64);
            Composer composer2 = composer;
            if (!z || !FeatureProviders.INSTANCE.isEnabled(new Feature.XoAdvancedFilters())) {
                composer2.startReplaceGroup(-438369166);
            } else {
                composer2.startReplaceGroup(-427821974);
                ComposerKt.sourceInformation(composer2, "240@10665L6,240@10623L928");
                Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getSpace().getSecondary().m12634getRegular0d7_KjU(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, m646backgroundbw27NRU$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor2);
                } else {
                    composer2.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer2);
                Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -82892193, "C241@10724L43,242@10792L10,250@11205L19,246@10973L19,251@11265L19,252@11332L136,243@10827L667,256@11519L10:XOAllAssetsPage.kt#6i9sck");
                DividerKt.m2371DivideroMI9zvI(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0.0f, 0.0f, composer, 6, 14);
                composer2 = composer;
                SpacersKt.Spacer16(composer2, 0);
                Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1937003314, "CC(remember):XOAllAssetsPage.kt#9igjgp");
                boolean changed = composer2.changed(function02);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$38$lambda$37;
                            XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$38$lambda$37 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$38$lambda$37(Function0.this);
                            return XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$38$lambda$37;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(m1223paddingVpY3zN4$default, false, null, null, null, (Function0) rememberedValue, 15, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1936995890, "CC(remember):XOAllAssetsPage.kt#9igjgp");
                boolean changed2 = composer2.changed(function02);
                Object rememberedValue2 = composer2.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$40$lambda$39;
                            XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$40$lambda$39 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$40$lambda$39(Function0.this, (String) obj);
                            return XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$40$lambda$39;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue2);
                }
                Function1 function13 = (Function1) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, 1937005234, "CC(remember):XOAllAssetsPage.kt#9igjgp");
                boolean changed3 = composer2.changed(function02);
                Object rememberedValue3 = composer2.rememberedValue();
                if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$42$lambda$41;
                            XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$42$lambda$41 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$42$lambda$41(Function0.this);
                            return XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$42$lambda$41;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                TextFieldKt.SearchTextField("", function13, m687clickableoSLSa3U$default, false, (Function0) rememberedValue3, ComposableLambdaKt.rememberComposableLambda(169365290, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$43;
                        XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$43 = XOAllAssetsPageKt.XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$43(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$43;
                    }
                }, composer2, 54), composer2, 199686, 0);
                SpacersKt.Spacer16(composer2, 0);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$36(SmithersContext smithersContext, Function1 function1, XOAllAssetsCustomListItem it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it):XOAllAssetsPage.kt#6i9sck");
        if ((i & 6) == 0) {
            i |= (i & 8) == 0 ? composer.changed(it) : composer.changedInstance(it) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-920752562, i, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous> (XOAllAssetsPage.kt:222)");
            }
            if (it instanceof XOAllAssetsCustomListItem.BrowseAllAction) {
                composer.startReplaceGroup(1816661882);
                ComposerKt.sourceInformation(composer, "224@9868L58");
                BrowseAllButtonSection(smithersContext, ((XOAllAssetsCustomListItem.BrowseAllAction) it).m19194unboximpl(), function1, composer, 0);
                composer.endReplaceGroup();
            } else if (it instanceof XOAllAssetsCustomListItem.Footer) {
                composer.startReplaceGroup(-79939329);
                ComposerKt.sourceInformation(composer, "227@10025L17");
                m19216FooterDbDRdHg(((XOAllAssetsCustomListItem.Footer) it).m19201unboximpl(), composer, 0);
                composer.endReplaceGroup();
            } else {
                if (!(it instanceof XOAllAssetsCustomListItem.Header)) {
                    composer.startReplaceGroup(-79947849);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(-79936591);
                ComposerKt.sourceInformation(composer, "228@10110L35");
                AllAssetsHeader(smithersContext, (XOAllAssetsCustomListItem.Header) it, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$40$lambda$39(Function0 function0, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$38$lambda$37(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$42$lambda$41(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsPageLayout$lambda$47$lambda$46$lambda$45$lambda$44$lambda$43(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C253@11366L72:XOAllAssetsPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(169365290, i, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (XOAllAssetsPage.kt:253)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13610getDiscoverExecutionOnlySearchPlaceholderJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0029. Please report as an issue. */
    private static final String pageTitle(XODiscoveryRoute.AllAssets allAssets, SmithersContext smithersContext, Composer composer, int i) {
        String m13490getDiscoverExecutionOnlyAllAssetsTitleJxLJQgU;
        String mo10998smithersCeaDx_A;
        ComposerKt.sourceInformationMarkerStart(composer, 2120901910, "C(pageTitle)N(sm):XOAllAssetsPage.kt#6i9sck");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2120901910, i, -1, "com.moneyfarm.sections.instrument.discovery.pageTitle (XOAllAssetsPage.kt:265)");
        }
        String collectionTitle = allAssets.getCollectionTitle();
        if (collectionTitle == null) {
            AssetTypeEntity selectedAssetType = allAssets.getSelectedAssetType();
            switch (selectedAssetType != null ? WhenMappings.$EnumSwitchMapping$0[selectedAssetType.ordinal()] : -1) {
                case -1:
                    m13490getDiscoverExecutionOnlyAllAssetsTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13490getDiscoverExecutionOnlyAllAssetsTitleJxLJQgU();
                    mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(m13490getDiscoverExecutionOnlyAllAssetsTitleJxLJQgU, new MfSParam[0]);
                    collectionTitle = mo10998smithersCeaDx_A;
                    break;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    m13490getDiscoverExecutionOnlyAllAssetsTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13565getDiscoverExecutionOnlySearchFilterEtfLabelJxLJQgU();
                    mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(m13490getDiscoverExecutionOnlyAllAssetsTitleJxLJQgU, new MfSParam[0]);
                    collectionTitle = mo10998smithersCeaDx_A;
                    break;
                case 2:
                    m13490getDiscoverExecutionOnlyAllAssetsTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13590getDiscoverExecutionOnlySearchFilterMutualFundLabelJxLJQgU();
                    mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(m13490getDiscoverExecutionOnlyAllAssetsTitleJxLJQgU, new MfSParam[0]);
                    collectionTitle = mo10998smithersCeaDx_A;
                    break;
                case 3:
                    m13490getDiscoverExecutionOnlyAllAssetsTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13601getDiscoverExecutionOnlySearchFilterStockLabelJxLJQgU();
                    mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(m13490getDiscoverExecutionOnlyAllAssetsTitleJxLJQgU, new MfSParam[0]);
                    collectionTitle = mo10998smithersCeaDx_A;
                    break;
                case 4:
                    m13490getDiscoverExecutionOnlyAllAssetsTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13556getDiscoverExecutionOnlySearchFilterBondLabelJxLJQgU();
                    mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(m13490getDiscoverExecutionOnlyAllAssetsTitleJxLJQgU, new MfSParam[0]);
                    collectionTitle = mo10998smithersCeaDx_A;
                    break;
                case 5:
                case 6:
                case 7:
                    mo10998smithersCeaDx_A = "";
                    collectionTitle = mo10998smithersCeaDx_A;
                    break;
            }
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return collectionTitle;
    }

    private static final void AllAssetsHeader(final SmithersContext smithersContext, final XOAllAssetsCustomListItem.Header header, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-567029012);
        ComposerKt.sourceInformation(startRestartGroup, "C(AllAssetsHeader)N(sm,data)290@12732L6,291@12790L10,284@12458L355:XOAllAssetsPage.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(header) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-567029012, i2, -1, "com.moneyfarm.sections.instrument.discovery.AllAssetsHeader (XOAllAssetsPage.kt:283)");
            }
            int i3 = i2;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13611getDiscoverExecutionOnlySearchResultCountJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Count.INSTANCE, header.getTotalAssetsCount())), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), startRestartGroup, 0, 0, 65528);
            String collectionDescription = header.getCollectionDescription();
            if (collectionDescription == null) {
                startRestartGroup.startReplaceGroup(-254391719);
                startRestartGroup.endReplaceGroup();
                composer2 = startRestartGroup;
            } else {
                startRestartGroup.startReplaceGroup(-254391718);
                ComposerKt.sourceInformation(startRestartGroup, "*296@12924L6,297@12990L10,294@12860L156,300@13053L7,304@13186L39,304@13246L82,301@13069L1015");
                TextKt.m2626Text4IGK_g(collectionDescription, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody2(), startRestartGroup, 0, 0, 65530);
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final Context context = (Context) consume;
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 7, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1373243669, "CC(remember):XOAllAssetsPage.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = InteractionSourceKt.MutableInteractionSource();
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1373245632, "CC(remember):XOAllAssetsPage.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(context) | ((i3 & 14) == 4 || ((i3 & 8) != 0 && startRestartGroup.changedInstance(smithersContext)));
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit AllAssetsHeader$lambda$54$lambda$52$lambda$51;
                            AllAssetsHeader$lambda$54$lambda$52$lambda$51 = XOAllAssetsPageKt.AllAssetsHeader$lambda$54$lambda$52$lambda$51(context, smithersContext);
                            return AllAssetsHeader$lambda$54$lambda$52$lambda$51;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Modifier m683clickableO2vRcR0$default = ClickableKt.m683clickableO2vRcR0$default(m1225paddingqDBjuR0$default, mutableInteractionSource, null, false, null, null, (Function0) rememberedValue2, 28, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m683clickableO2vRcR0$default);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1635169660, "C314@13697L6,315@13767L10,309@13413L384,321@14027L6,317@13810L264:XOAllAssetsPage.kt#6i9sck");
                composer2 = startRestartGroup;
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13518xa173f7bb(), new MfSParam[0]), rowScopeInstance.weight(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 11, null), 1.0f, false), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody2(), composer2, 0, 0, 65528);
                UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("information-circle"), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, composer2, HugeIcons.$stable | 48, 48);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AllAssetsHeader$lambda$55;
                    AllAssetsHeader$lambda$55 = XOAllAssetsPageKt.AllAssetsHeader$lambda$55(SmithersContext.this, header, i, (Composer) obj, ((Integer) obj2).intValue());
                    return AllAssetsHeader$lambda$55;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AllAssetsHeader$lambda$54$lambda$52$lambda$51(Context context, SmithersContext smithersContext) {
        showInvestmentAdviceDisclaimer(context, smithersContext);
        return Unit.INSTANCE;
    }

    private static final BottomSheetDialog showInvestmentAdviceDisclaimer(Context context, SmithersContext smithersContext) {
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity == null) {
            return null;
        }
        BottomSheetContent text = new BottomSheetContent(context).setHeader(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13517getDiscoverExecutionOnlyCollectionsModalInfoTitleJxLJQgU(), new MfSParam[0])).setText(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13516getDiscoverExecutionOnlyCollectionsModalInfoContentJxLJQgU(), new MfSParam[0]));
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog();
        FragmentManager supportFragmentManager = parentFragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(bottomSheetDialog.showEmpty(supportFragmentManager), text, null, 2, null);
        BottomSheetContent.setButton$default(text, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
        return customView$default;
    }

    private static final void BrowseAllButtonSection(final SmithersContext smithersContext, final AssetTypeEntity assetTypeEntity, final Function1<? super AssetTypeEntity, Unit> function1, Composer composer, final int i) {
        int i2;
        String m13509getDiscoverExecutionOnlyCollectionsBrowseAllAllCtaJxLJQgU;
        Composer startRestartGroup = composer.startRestartGroup(-503912510);
        ComposerKt.sourceInformation(startRestartGroup, "C(BrowseAllButtonSection)N(sm,selectedAssetType,onClick)340@14812L1047:XOAllAssetsPage.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(assetTypeEntity == null ? -1 : assetTypeEntity.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-503912510, i2, -1, "com.moneyfarm.sections.instrument.discovery.BrowseAllButtonSection (XOAllAssetsPage.kt:340)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m1223paddingVpY3zN4$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null), 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 1, null), 0.0f, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1424658180, "C358@15826L30,358@15774L83:XOAllAssetsPage.kt#6i9sck");
            switch (assetTypeEntity == null ? -1 : WhenMappings.$EnumSwitchMapping$0[assetTypeEntity.ordinal()]) {
                case -1:
                    m13509getDiscoverExecutionOnlyCollectionsBrowseAllAllCtaJxLJQgU = MfSSmithersKey.INSTANCE.m13509getDiscoverExecutionOnlyCollectionsBrowseAllAllCtaJxLJQgU();
                    break;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    m13509getDiscoverExecutionOnlyCollectionsBrowseAllAllCtaJxLJQgU = MfSSmithersKey.INSTANCE.m13511getDiscoverExecutionOnlyCollectionsBrowseAllEtfCtaJxLJQgU();
                    break;
                case 2:
                    m13509getDiscoverExecutionOnlyCollectionsBrowseAllAllCtaJxLJQgU = MfSSmithersKey.INSTANCE.m13512x632d3ab6();
                    break;
                case 3:
                    m13509getDiscoverExecutionOnlyCollectionsBrowseAllAllCtaJxLJQgU = MfSSmithersKey.INSTANCE.m13514getDiscoverExecutionOnlyCollectionsBrowseAllStockCtaJxLJQgU();
                    break;
                case 4:
                    m13509getDiscoverExecutionOnlyCollectionsBrowseAllAllCtaJxLJQgU = MfSSmithersKey.INSTANCE.m13510getDiscoverExecutionOnlyCollectionsBrowseAllBondCtaJxLJQgU();
                    break;
                case 5:
                case 7:
                    throw new IllegalStateException("Unsupported asset type " + assetTypeEntity);
                case 6:
                    m13509getDiscoverExecutionOnlyCollectionsBrowseAllAllCtaJxLJQgU = MfSSmithersKey.INSTANCE.m13513getDiscoverExecutionOnlyCollectionsBrowseAllRightCtaJxLJQgU();
                    break;
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(m13509getDiscoverExecutionOnlyCollectionsBrowseAllAllCtaJxLJQgU, new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -369659738, "CC(remember):XOAllAssetsPage.kt#9igjgp");
            boolean z = ((i2 & 896) == 256) | ((i2 & b.p) == 32);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit BrowseAllButtonSection$lambda$61$lambda$60$lambda$59;
                        BrowseAllButtonSection$lambda$61$lambda$60$lambda$59 = XOAllAssetsPageKt.BrowseAllButtonSection$lambda$61$lambda$60$lambda$59(Function1.this, assetTypeEntity);
                        return BrowseAllButtonSection$lambda$61$lambda$60$lambda$59;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LinkSimpleKt.m12065LinkSimple64BRcE(mo10998smithersCeaDx_A, null, 0, null, null, null, null, false, (Function0) rememberedValue, startRestartGroup, 0, 254);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda34
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BrowseAllButtonSection$lambda$62;
                    BrowseAllButtonSection$lambda$62 = XOAllAssetsPageKt.BrowseAllButtonSection$lambda$62(SmithersContext.this, assetTypeEntity, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                    return BrowseAllButtonSection$lambda$62;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowseAllButtonSection$lambda$61$lambda$60$lambda$59(Function1 function1, AssetTypeEntity assetTypeEntity) {
        function1.invoke(assetTypeEntity);
        return Unit.INSTANCE;
    }

    /* renamed from: Footer-DbDRdHg, reason: not valid java name */
    private static final void m19216FooterDbDRdHg(final String str, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(1405508548);
        ComposerKt.sourceInformation(startRestartGroup, "C(Footer)N(data:com.moneyfarm.sections.instrument.discovery.XOAllAssetsCustomListItem.Footer)365@16050L6,366@16105L10,362@15934L189:XOAllAssetsPage.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1405508548, i2, -1, "com.moneyfarm.sections.instrument.discovery.Footer (XOAllAssetsPage.kt:362)");
            }
            composer2 = startRestartGroup;
            TextKt.m2626Text4IGK_g(str, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getBody2(), composer2, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Footer_DbDRdHg$lambda$63;
                    Footer_DbDRdHg$lambda$63 = XOAllAssetsPageKt.Footer_DbDRdHg$lambda$63(str, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Footer_DbDRdHg$lambda$63;
                }
            });
        }
    }

    private static final void XOAllAssetsPagePreview_Loading(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1993120429);
        ComposerKt.sourceInformation(startRestartGroup, "C(XOAllAssetsPagePreview_Loading)373@16263L483:XOAllAssetsPage.kt#6i9sck");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1993120429, i, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPagePreview_Loading (XOAllAssetsPage.kt:372)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$XOAllAssetsPageKt.INSTANCE.getLambda$683765801$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOAllAssetsPagePreview_Loading$lambda$64;
                    XOAllAssetsPagePreview_Loading$lambda$64 = XOAllAssetsPageKt.XOAllAssetsPagePreview_Loading$lambda$64(i, (Composer) obj, ((Integer) obj2).intValue());
                    return XOAllAssetsPagePreview_Loading$lambda$64;
                }
            });
        }
    }

    private static final void XOAllAssetsPagePreview_Error(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1578344761);
        ComposerKt.sourceInformation(startRestartGroup, "C(XOAllAssetsPagePreview_Error)393@16872L516:XOAllAssetsPage.kt#6i9sck");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1578344761, i, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPagePreview_Error (XOAllAssetsPage.kt:392)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$XOAllAssetsPageKt.INSTANCE.getLambda$955753909$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOAllAssetsPagePreview_Error$lambda$65;
                    XOAllAssetsPagePreview_Error$lambda$65 = XOAllAssetsPageKt.XOAllAssetsPagePreview_Error$lambda$65(i, (Composer) obj, ((Integer) obj2).intValue());
                    return XOAllAssetsPagePreview_Error$lambda$65;
                }
            });
        }
    }

    private static final void XOAllAssetsPagePreview_Success(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2018269492);
        ComposerKt.sourceInformation(startRestartGroup, "C(XOAllAssetsPagePreview_Success)413@17535L1193:XOAllAssetsPage.kt#6i9sck");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2018269492, i, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPagePreview_Success (XOAllAssetsPage.kt:412)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$XOAllAssetsPageKt.INSTANCE.getLambda$708914864$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOAllAssetsPagePreview_Success$lambda$66;
                    XOAllAssetsPagePreview_Success$lambda$66 = XOAllAssetsPageKt.XOAllAssetsPagePreview_Success$lambda$66(i, (Composer) obj, ((Integer) obj2).intValue());
                    return XOAllAssetsPagePreview_Success$lambda$66;
                }
            });
        }
    }

    private static final LiveDataResult<XOPagingUIModel<XOAllAssetsCustomListItem>> XOAllAssetsPage$lambda$0(State<? extends LiveDataResult<XOPagingUIModel<XOAllAssetsCustomListItem>>> state) {
        return state.getValue();
    }

    private static final LiveDataResult<XODiscoveryParentModel> XOAllAssetsPage$lambda$1(State<? extends LiveDataResult<XODiscoveryParentModel>> state) {
        return state.getValue();
    }
}
