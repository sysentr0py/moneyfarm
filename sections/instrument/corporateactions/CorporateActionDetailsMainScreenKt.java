package com.moneyfarm.sections.instrument.corporateactions;

import android.content.Context;
import android.os.Build;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.SurfaceKt;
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
import androidx.compose.ui.graphics.Color;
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
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.R;
import com.moneyfarm.composeext.permissions.PermissionsRequester;
import com.moneyfarm.composeext.permissions.PermissionsRequesterKt;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.ds.PaddingUtilsKt;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.InstrumentHeaderKt;
import com.moneyfarm.ds.composables.TradingBreakdownSliceKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsEntryUIModel;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenState;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute;
import com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: CorporateActionDetailsMainScreen.kt */
@Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a/\u0010\t\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u000e\u001a§\u0001\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00010\u001326\u0010\u0018\u001a2\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00010\u00192!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00010\u00132\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010 \u001a\u001f\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010\f\u001a\u00020\rH\u0003¢\u0006\u0002\u0010$\u001a!\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010&\u001a\u001d\u0010'\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010(\u001a\r\u0010)\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010*\u001a\r\u0010+\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010*\u001a-\u0010,\u001a\u00020\u00012\b\u0010-\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u00100\u001a\u000201H\u0007¢\u0006\u0002\u00102\u001a\r\u00103\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010*\u001a\r\u00104\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010*\u001a\r\u00105\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010*¨\u00066²\u0006\u0012\u00107\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u000108X\u008a\u0084\u0002²\u0006\n\u00109\u001a\u000201X\u008a\u0084\u0002"}, d2 = {"CorporateActionDetailsMainScreen", "", "navController", "Landroidx/navigation/NavController;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "viewModel", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainViewModel;", "(Landroidx/navigation/NavController;Landroidx/compose/foundation/layout/PaddingValues;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainViewModel;Landroidx/compose/runtime/Composer;I)V", "CorporateActionDetailsMainScreenError", "onRetry", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;II)V", "CorporateActionDetailsMainScreenContent", "uiState", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState;", "onDownloadFile", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "onElectOption", "Lkotlin/Function2;", "portfolioId", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;", "option", "onPickOptions", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$ElectOptions$Multiple;", RRWebOptionsEvent.EVENT_TAG, "(Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;II)V", "Header", "header", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$Header;", "(Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$Header;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "CorporateActionDetailsMainScreenSkeleton", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;II)V", "SideEffectHandler", "(Landroidx/navigation/NavController;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainViewModel;Landroidx/compose/runtime/Composer;I)V", "CorporateActionDetailsMainScreenErrorPreview", "(Landroidx/compose/runtime/Composer;I)V", "CorporateActionDetailsMainScreenSkeletonPreview", "CorporateActionDetailsMainScreenContentBasePreview", "electOptions", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$ElectOptions;", "narrativeFileUrl", "isPastDeadline", "", "(Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$ElectOptions;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "CorporateActionDetailsMainScreenContentNoElectOptionsPreview", "CorporateActionDetailsMainScreenContentWithElectOptionsPreview", "CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreview", "app_playStoreRelease", "uiStateDelegate", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "isBusy"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CorporateActionDetailsMainScreenKt {

    /* compiled from: CorporateActionDetailsMainScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[CorporateActionDetailsEntryUIModel.ValueStyle.values().length];
            try {
                iArr[CorporateActionDetailsEntryUIModel.ValueStyle.Positive.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CorporateActionDetailsEntryUIModel.ValueStyle.Info.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CorporateActionDetailsEntryUIModel.ValueStyle.Regular.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DetailedInstrumentEntity.EtpType.values().length];
            try {
                iArr2[DetailedInstrumentEntity.EtpType.NOTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[DetailedInstrumentEntity.EtpType.COMMODITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[DetailedInstrumentEntity.EtpType.FUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[AssetTypeEntity.values().length];
            try {
                iArr3[AssetTypeEntity.ETF.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[AssetTypeEntity.BOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[AssetTypeEntity.CERTIFICATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[AssetTypeEntity.RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[AssetTypeEntity.STOCK.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[AssetTypeEntity.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreen$lambda$8(NavController navController, PaddingValues paddingValues, CorporateActionDetailsMainViewModel corporateActionDetailsMainViewModel, int i, Composer composer, int i2) {
        CorporateActionDetailsMainScreen(navController, paddingValues, corporateActionDetailsMainViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContent$lambda$31(CorporateActionDetailsMainScreenState corporateActionDetailsMainScreenState, Function1 function1, Function2 function2, Function1 function12, Modifier modifier, PaddingValues paddingValues, int i, int i2, Composer composer, int i3) {
        CorporateActionDetailsMainScreenContent(corporateActionDetailsMainScreenState, function1, function2, function12, modifier, paddingValues, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContentBasePreview$lambda$52(CorporateActionDetailsMainScreenState.ElectOptions electOptions, String str, boolean z, int i, int i2, Composer composer, int i3) {
        CorporateActionDetailsMainScreenContentBasePreview(electOptions, str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContentNoElectOptionsPreview$lambda$53(int i, Composer composer, int i2) {
        CorporateActionDetailsMainScreenContentNoElectOptionsPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreview$lambda$55(int i, Composer composer, int i2) {
        CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContentWithElectOptionsPreview$lambda$54(int i, Composer composer, int i2) {
        CorporateActionDetailsMainScreenContentWithElectOptionsPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenError$lambda$9(Function0 function0, Modifier modifier, PaddingValues paddingValues, int i, int i2, Composer composer, int i3) {
        CorporateActionDetailsMainScreenError(function0, modifier, paddingValues, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenErrorPreview$lambda$42(int i, Composer composer, int i2) {
        CorporateActionDetailsMainScreenErrorPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenSkeleton$lambda$39(Modifier modifier, PaddingValues paddingValues, int i, int i2, Composer composer, int i3) {
        CorporateActionDetailsMainScreenSkeleton(modifier, paddingValues, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenSkeletonPreview$lambda$43(int i, Composer composer, int i2) {
        CorporateActionDetailsMainScreenSkeletonPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Header$lambda$36(CorporateActionDetailsMainScreenState.Header header, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Header(header, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SideEffectHandler$lambda$41(NavController navController, CorporateActionDetailsMainViewModel corporateActionDetailsMainViewModel, int i, Composer composer, int i2) {
        SideEffectHandler(navController, corporateActionDetailsMainViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CorporateActionDetailsMainScreen(final NavController navController, PaddingValues paddingValues, final CorporateActionDetailsMainViewModel viewModel, Composer composer, final int i) {
        int i2;
        final CorporateActionDetailsMainViewModel corporateActionDetailsMainViewModel;
        int i3;
        Object obj;
        final PaddingValues contentPadding = paddingValues;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(1104735186);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionDetailsMainScreen)N(navController,contentPadding,viewModel)55@2731L29,56@2800L29,57@2861L30,58@2917L24,59@2973L7,109@5316L22,110@5343L43:CorporateActionDetailsMainScreen.kt#plyec");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(navController) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(contentPadding) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(viewModel) ? 256 : 128;
        }
        if (startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1104735186, i2, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreen (CorporateActionDetailsMainScreen.kt:54)");
            }
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            State collectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.isBusyFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            final PermissionsRequester rememberPermissionsRequester = PermissionsRequesterKt.rememberPermissionsRequester(startRestartGroup, 0);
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
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume;
            final LiveDataResult<CorporateActionDetailsMainScreenState> CorporateActionDetailsMainScreen$lambda$0 = CorporateActionDetailsMainScreen$lambda$0(collectAsStateWithLifecycle);
            if ((CorporateActionDetailsMainScreen$lambda$0 instanceof LiveDataResult.ErrorException) || (CorporateActionDetailsMainScreen$lambda$0 instanceof LiveDataResult.Failure)) {
                i3 = i2;
                corporateActionDetailsMainViewModel = viewModel;
                startRestartGroup.startReplaceGroup(793610347);
                ComposerKt.sourceInformation(startRestartGroup, "63@3142L17,63@3104L89");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 793611491, "CC(remember):CorporateActionDetailsMainScreen.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(corporateActionDetailsMainViewModel);
                CorporateActionDetailsMainScreenKt$CorporateActionDetailsMainScreen$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new CorporateActionDetailsMainScreenKt$CorporateActionDetailsMainScreen$1$1(corporateActionDetailsMainViewModel);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                CorporateActionDetailsMainScreenError((Function0) ((KFunction) rememberedValue2), null, contentPadding, startRestartGroup, (i3 << 3) & 896, 2);
                startRestartGroup.endReplaceGroup();
            } else if ((CorporateActionDetailsMainScreen$lambda$0 instanceof LiveDataResult.Loading) || CorporateActionDetailsMainScreen$lambda$0 == null) {
                i3 = i2;
                corporateActionDetailsMainViewModel = viewModel;
                startRestartGroup.startReplaceGroup(793614587);
                ComposerKt.sourceInformation(startRestartGroup, "64@3237L73");
                CorporateActionDetailsMainScreenSkeleton(null, contentPadding, startRestartGroup, i3 & b.p, 1);
                startRestartGroup.endReplaceGroup();
            } else {
                if (!(CorporateActionDetailsMainScreen$lambda$0 instanceof LiveDataResult.Success)) {
                    startRestartGroup.startReplaceGroup(793608775);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(793619991);
                ComposerKt.sourceInformation(startRestartGroup, "67@3454L922,86@4406L418,96@4854L364,65@3348L1925");
                CorporateActionDetailsMainScreenState corporateActionDetailsMainScreenState = (CorporateActionDetailsMainScreenState) ((LiveDataResult.Success) CorporateActionDetailsMainScreen$lambda$0).getData();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 793622380, "CC(remember):CorporateActionDetailsMainScreen.kt#9igjgp");
                boolean changedInstance2 = startRestartGroup.changedInstance(CorporateActionDetailsMainScreen$lambda$0) | startRestartGroup.changedInstance(viewModel) | startRestartGroup.changedInstance(coroutineScope) | startRestartGroup.changedInstance(rememberPermissionsRequester) | startRestartGroup.changedInstance(context);
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Unit CorporateActionDetailsMainScreen$lambda$4$lambda$3;
                            CorporateActionDetailsMainScreen$lambda$4$lambda$3 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreen$lambda$4$lambda$3(LiveDataResult.this, viewModel, coroutineScope, rememberPermissionsRequester, context, (String) obj2);
                            return CorporateActionDetailsMainScreen$lambda$4$lambda$3;
                        }
                    };
                    corporateActionDetailsMainViewModel = viewModel;
                    startRestartGroup.updateRememberedValue(obj);
                } else {
                    obj = rememberedValue3;
                    corporateActionDetailsMainViewModel = viewModel;
                }
                Function1 function1 = (Function1) obj;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 793652340, "CC(remember):CorporateActionDetailsMainScreen.kt#9igjgp");
                boolean changedInstance3 = startRestartGroup.changedInstance(navController) | startRestartGroup.changedInstance(corporateActionDetailsMainViewModel);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            Unit CorporateActionDetailsMainScreen$lambda$6$lambda$5;
                            CorporateActionDetailsMainScreen$lambda$6$lambda$5 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreen$lambda$6$lambda$5(NavController.this, corporateActionDetailsMainViewModel, (String) obj2, (CorporateActionElectOptionUIModel) obj3);
                            return CorporateActionDetailsMainScreen$lambda$6$lambda$5;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                Function2 function2 = (Function2) rememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 793666622, "CC(remember):CorporateActionDetailsMainScreen.kt#9igjgp");
                boolean changedInstance4 = startRestartGroup.changedInstance(navController) | startRestartGroup.changedInstance(corporateActionDetailsMainViewModel);
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (changedInstance4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = (Function1) new Function1<CorporateActionDetailsMainScreenState.ElectOptions.Multiple, Unit>() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$CorporateActionDetailsMainScreen$4$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(CorporateActionDetailsMainScreenState.ElectOptions.Multiple multiple) {
                            m19095invokexVNYfgI(multiple.getOptions());
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke-xVNYfgI, reason: not valid java name */
                        public final void m19095invokexVNYfgI(List<? extends CorporateActionPortfolioElectOptionsUIModel> it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            NavController.navigate$default(NavController.this, new CorporateActionDetailsRoute.OptionsPicker(corporateActionDetailsMainViewModel.getRoute().getInstrumentId(), corporateActionDetailsMainViewModel.getRoute().getCorporateActionId(), it).buildRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                i3 = i2;
                CorporateActionDetailsMainScreenContent(corporateActionDetailsMainScreenState, function1, function2, (Function1) rememberedValue5, null, contentPadding, startRestartGroup, 458752 & (i2 << 12), 16);
                contentPadding = contentPadding;
                startRestartGroup.endReplaceGroup();
            }
            CorporateActionDetailsUICommon.INSTANCE.LoadingOverlay(CorporateActionDetailsMainScreen$lambda$1(collectAsStateWithLifecycle2), startRestartGroup, 48);
            SideEffectHandler(navController, corporateActionDetailsMainViewModel, startRestartGroup, (i3 & 14) | ((i3 >> 3) & b.p));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            corporateActionDetailsMainViewModel = viewModel;
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit CorporateActionDetailsMainScreen$lambda$8;
                    CorporateActionDetailsMainScreen$lambda$8 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreen$lambda$8(NavController.this, contentPadding, corporateActionDetailsMainViewModel, i, (Composer) obj2, ((Integer) obj3).intValue());
                    return CorporateActionDetailsMainScreen$lambda$8;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreen$lambda$4$lambda$3(LiveDataResult liveDataResult, CorporateActionDetailsMainViewModel corporateActionDetailsMainViewModel, CoroutineScope coroutineScope, PermissionsRequester permissionsRequester, Context context, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String str = ((CorporateActionDetailsMainScreenState) ((LiveDataResult.Success) liveDataResult).getData()).getHeader().getInstrumentName() + "_" + corporateActionDetailsMainViewModel.getRoute().getCorporateActionId();
        if (Build.VERSION.SDK_INT < 29) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CorporateActionDetailsMainScreenKt$CorporateActionDetailsMainScreen$2$1$1(permissionsRequester, corporateActionDetailsMainViewModel, url, str, context, null), 3, null);
        } else {
            corporateActionDetailsMainViewModel.downloadNarrativeFile(url, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreen$lambda$6$lambda$5(NavController navController, CorporateActionDetailsMainViewModel corporateActionDetailsMainViewModel, String portfolioId, CorporateActionElectOptionUIModel option) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(option, "option");
        NavController.navigate$default(navController, new CorporateActionDetailsRoute.ElectOption(corporateActionDetailsMainViewModel.getRoute().getInstrumentId(), corporateActionDetailsMainViewModel.getRoute().getCorporateActionId(), portfolioId, option), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CorporateActionDetailsMainScreenError(final Function0<Unit> onRetry, Modifier modifier, PaddingValues paddingValues, Composer composer, final int i, final int i2) {
        int i3;
        PaddingValues paddingValues2;
        Composer composer2;
        final Modifier modifier2;
        final PaddingValues paddingValues3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        Composer startRestartGroup = composer.startRestartGroup(1585006326);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionDetailsMainScreenError)N(onRetry,modifier,contentPadding)116@5593L7,118@5606L482:CorporateActionDetailsMainScreen.kt#plyec");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(onRetry) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            paddingValues2 = paddingValues;
            i3 |= startRestartGroup.changed(paddingValues2) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier2 = modifier;
                paddingValues3 = paddingValues2;
            } else {
                Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier;
                PaddingValues m1216PaddingValuesYgX7TsA$default = i5 != 0 ? PaddingKt.m1216PaddingValuesYgX7TsA$default(0.0f, 0.0f, 3, null) : paddingValues2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1585006326, i3, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenError (CorporateActionDetailsMainScreen.kt:115)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                SmithersContext smithersContext = (SmithersContext) consume;
                EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]), onRetry, 1, null), PaddingKt.m1221padding3ABfNKs(PaddingKt.padding(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), m1216PaddingValuesYgX7TsA$default), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0, startRestartGroup, EmptyStateData.Error.$stable, 4);
                composer2 = startRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
                paddingValues3 = m1216PaddingValuesYgX7TsA$default;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CorporateActionDetailsMainScreenError$lambda$9;
                        CorporateActionDetailsMainScreenError$lambda$9 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenError$lambda$9(Function0.this, modifier2, paddingValues3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return CorporateActionDetailsMainScreenError$lambda$9;
                    }
                });
                return;
            }
            return;
        }
        paddingValues2 = paddingValues;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CorporateActionDetailsMainScreenContent(final CorporateActionDetailsMainScreenState uiState, final Function1<? super String, Unit> onDownloadFile, final Function2<? super String, ? super CorporateActionElectOptionUIModel, Unit> onElectOption, final Function1<? super CorporateActionDetailsMainScreenState.ElectOptions.Multiple, Unit> onPickOptions, Modifier modifier, PaddingValues paddingValues, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        PaddingValues paddingValues2;
        Composer composer2;
        final Modifier modifier3;
        final PaddingValues paddingValues3;
        ScopeUpdateScope endRestartGroup;
        String str;
        Function0 function0;
        Function0 function02;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(onDownloadFile, "onDownloadFile");
        Intrinsics.checkNotNullParameter(onElectOption, "onElectOption");
        Intrinsics.checkNotNullParameter(onPickOptions, "onPickOptions");
        Composer startRestartGroup = composer.startRestartGroup(1537832636);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionDetailsMainScreenContent)N(uiState,onDownloadFile,onElectOption,onPickOptions,modifier,contentPadding)142@6573L7,143@6612L7,145@6625L3854:CorporateActionDetailsMainScreen.kt#plyec");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(uiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onDownloadFile) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onElectOption) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onPickOptions) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((196608 & i) == 0) {
                paddingValues2 = paddingValues;
                i3 |= startRestartGroup.changed(paddingValues2) ? 131072 : 65536;
                if (!startRestartGroup.shouldExecute((i3 & 74899) != 74898, i3 & 1)) {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    paddingValues3 = paddingValues2;
                } else {
                    Modifier.Companion companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    PaddingValues m1216PaddingValuesYgX7TsA$default = i4 != 0 ? PaddingKt.m1216PaddingValuesYgX7TsA$default(0.0f, 0.0f, 3, null) : paddingValues2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1537832636, i3, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenContent (CorporateActionDetailsMainScreen.kt:141)");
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
                    Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.padding(companion, m1216PaddingValuesYgX7TsA$default), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 2, null);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1225paddingqDBjuR0$default);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier4 = companion;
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
                    Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                    }
                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -153510364, "C153@6951L2196,150@6812L2335:CorporateActionDetailsMainScreen.kt#plyec");
                    Modifier weight = columnScopeInstance.weight(Modifier.INSTANCE, 1.0f, true);
                    PaddingValues m1218PaddingValuesa9UjIt4$default = PaddingKt.m1218PaddingValuesa9UjIt4$default(0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1806064282, "CC(remember):CorporateActionDetailsMainScreen.kt#9igjgp");
                    boolean changedInstance = ((i3 & 14) == 4) | startRestartGroup.changedInstance(smithersContext) | startRestartGroup.changedInstance(context);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19;
                                CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19(CorporateActionDetailsMainScreenState.this, smithersContext, context, (LazyListScope) obj);
                                return CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    PaddingValues paddingValues4 = m1216PaddingValuesYgX7TsA$default;
                    LazyDslKt.LazyColumn(weight, null, m1218PaddingValuesa9UjIt4$default, false, null, null, null, false, null, (Function1) rememberedValue, startRestartGroup, 0, TypedValues.PositionType.TYPE_PERCENT_X);
                    composer2 = startRestartGroup;
                    final String narrativeFileUrl = uiState.getNarrativeFileUrl();
                    if (narrativeFileUrl == null) {
                        composer2.startReplaceGroup(-151261874);
                        composer2.endReplaceGroup();
                        str = "CC(remember):CorporateActionDetailsMainScreen.kt#9igjgp";
                    } else {
                        composer2.startReplaceGroup(-151261873);
                        ComposerKt.sourceInformation(composer2, "*203@9472L22,199@9201L293");
                        String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15141x1df2b624(), new MfSParam[0]);
                        Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
                        ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
                        str = "CC(remember):CorporateActionDetailsMainScreen.kt#9igjgp";
                        ComposerKt.sourceInformationMarkerStart(composer2, -613156118, str);
                        boolean changed = ((i3 & b.p) == 32) | composer2.changed(narrativeFileUrl);
                        Object rememberedValue2 = composer2.rememberedValue();
                        if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda27
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$23$lambda$22$lambda$21;
                                    CorporateActionDetailsMainScreenContent$lambda$30$lambda$23$lambda$22$lambda$21 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContent$lambda$30$lambda$23$lambda$22$lambda$21(Function1.this, narrativeFileUrl);
                                    return CorporateActionDetailsMainScreenContent$lambda$30$lambda$23$lambda$22$lambda$21;
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, fillMaxWidth$default, secondary, null, null, null, false, false, (Function0) rememberedValue2, composer2, ButtonSimpleStyle.Secondary.$stable << 6, 248);
                        composer2 = composer2;
                        Unit unit = Unit.INSTANCE;
                        composer2.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                    }
                    final CorporateActionDetailsMainScreenState.ElectOptions electOptions = uiState.getElectOptions();
                    if (electOptions == null) {
                        composer2.startReplaceGroup(-150873599);
                        composer2.endReplaceGroup();
                        function02 = null;
                    } else {
                        composer2.startReplaceGroup(-150873598);
                        ComposerKt.sourceInformation(composer2, "");
                        if (electOptions instanceof CorporateActionDetailsMainScreenState.ElectOptions.Multiple) {
                            composer2.startReplaceGroup(-275973662);
                            ComposerKt.sourceInformation(composer2, "");
                            if (((CorporateActionDetailsMainScreenState.ElectOptions.Multiple) electOptions).getOptions().isEmpty()) {
                                composer2.startReplaceGroup(-275930417);
                                composer2.endReplaceGroup();
                                function0 = null;
                            } else {
                                composer2.startReplaceGroup(-275872354);
                                ComposerKt.sourceInformation(composer2, "212@9813L21");
                                ComposerKt.sourceInformationMarkerStart(composer2, 268196340, str);
                                boolean changedInstance2 = ((i3 & 7168) == 2048) | composer2.changedInstance(electOptions);
                                Object rememberedValue3 = composer2.rememberedValue();
                                if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda28
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$28$lambda$25$lambda$24;
                                            CorporateActionDetailsMainScreenContent$lambda$30$lambda$28$lambda$25$lambda$24 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContent$lambda$30$lambda$28$lambda$25$lambda$24(Function1.this, electOptions);
                                            return CorporateActionDetailsMainScreenContent$lambda$30$lambda$28$lambda$25$lambda$24;
                                        }
                                    };
                                    composer2.updateRememberedValue(rememberedValue3);
                                }
                                function0 = (Function0) rememberedValue3;
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceGroup();
                            }
                            composer2.endReplaceGroup();
                        } else {
                            if (!(electOptions instanceof CorporateActionDetailsMainScreenState.ElectOptions.Single)) {
                                composer2.startReplaceGroup(268189553);
                                composer2.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composer2.startReplaceGroup(-275705233);
                            ComposerKt.sourceInformation(composer2, "216@9977L44");
                            ComposerKt.sourceInformationMarkerStart(composer2, 268201611, str);
                            boolean changedInstance3 = ((i3 & 896) == 256) | composer2.changedInstance(electOptions);
                            Object rememberedValue4 = composer2.rememberedValue();
                            if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda29
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$28$lambda$27$lambda$26;
                                        CorporateActionDetailsMainScreenContent$lambda$30$lambda$28$lambda$27$lambda$26 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContent$lambda$30$lambda$28$lambda$27$lambda$26(Function2.this, electOptions);
                                        return CorporateActionDetailsMainScreenContent$lambda$30$lambda$28$lambda$27$lambda$26;
                                    }
                                };
                                composer2.updateRememberedValue(rememberedValue4);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceGroup();
                            function0 = (Function0) rememberedValue4;
                        }
                        composer2.endReplaceGroup();
                        function02 = function0;
                    }
                    if (function02 == null) {
                        composer2.startReplaceGroup(-150365013);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-150365012);
                        ComposerKt.sourceInformation(composer2, "*221@10103L360");
                        Composer composer3 = composer2;
                        ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15140x3f3b719(), new MfSParam[0]), SizeKt.fillMaxWidth$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, uiState.getNarrativeFileUrl() == null ? Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM() : Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null), 0.0f, 1, null), null, null, null, null, !uiState.isPastDeadline(), false, function02, composer3, 0, 188);
                        composer2 = composer3;
                        Unit unit3 = Unit.INSTANCE;
                        composer2.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    paddingValues3 = paddingValues4;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit CorporateActionDetailsMainScreenContent$lambda$31;
                            CorporateActionDetailsMainScreenContent$lambda$31 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContent$lambda$31(CorporateActionDetailsMainScreenState.this, onDownloadFile, onElectOption, onPickOptions, modifier3, paddingValues3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return CorporateActionDetailsMainScreenContent$lambda$31;
                        }
                    });
                    return;
                }
                return;
            }
            paddingValues2 = paddingValues;
            if (!startRestartGroup.shouldExecute((i3 & 74899) != 74898, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        paddingValues2 = paddingValues;
        if (!startRestartGroup.shouldExecute((i3 & 74899) != 74898, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19(final CorporateActionDetailsMainScreenState corporateActionDetailsMainScreenState, final SmithersContext smithersContext, final Context context, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (corporateActionDetailsMainScreenState.isPastDeadline()) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(662606818, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$10;
                    CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$10 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$10(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$10;
                }
            }), 3, null);
        }
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(913560135, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$11;
                CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$11 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$11(CorporateActionDetailsMainScreenState.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$11;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$CorporateActionDetailsMainScreenKt.INSTANCE.m19042getLambda$771281218$app_playStoreRelease(), 3, null);
        final int i = 0;
        for (Object obj : corporateActionDetailsMainScreenState.getEntries()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final CorporateActionDetailsEntryUIModel corporateActionDetailsEntryUIModel = (CorporateActionDetailsEntryUIModel) obj;
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-530548108, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17;
                    CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17(CorporateActionDetailsEntryUIModel.this, i, corporateActionDetailsMainScreenState, smithersContext, context, (LazyItemScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17;
                }
            }), 3, null);
            i = i2;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$10(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C156@7038L268:CorporateActionDetailsMainScreen.kt#plyec");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(662606818, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionDetailsMainScreen.kt:156)");
            }
            AlertKt.Alert(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15132xdbca546(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), null, null, false, composer, 6, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$11(CorporateActionDetailsMainScreenState corporateActionDetailsMainScreenState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C163@7358L22:CorporateActionDetailsMainScreen.kt#plyec");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(913560135, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionDetailsMainScreen.kt:163)");
            }
            Header(corporateActionDetailsMainScreenState.getHeader(), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17(final CorporateActionDetailsEntryUIModel corporateActionDetailsEntryUIModel, int i, CorporateActionDetailsMainScreenState corporateActionDetailsMainScreenState, final SmithersContext smithersContext, final Context context, LazyItemScope item, Composer composer, int i2) {
        Function0 function0;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C168@7583L31,169@7640L871,167@7536L1569:CorporateActionDetailsMainScreen.kt#plyec");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-530548108, i2, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionDetailsMainScreen.kt:167)");
            }
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1934241851, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17$lambda$12;
                    CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17$lambda$12 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17$lambda$12(SmithersContext.this, corporateActionDetailsEntryUIModel, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17$lambda$12;
                }
            }, composer, 54);
            ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1841687578, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17$lambda$13;
                    CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17$lambda$13 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17$lambda$13(CorporateActionDetailsEntryUIModel.this, smithersContext, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17$lambda$13;
                }
            }, composer, 54);
            Pair<MfSSmithersKey, MfSSmithersKey> info = corporateActionDetailsEntryUIModel.getInfo();
            if (info == null) {
                composer.startReplaceGroup(-77988347);
                composer.endReplaceGroup();
                function0 = null;
            } else {
                composer.startReplaceGroup(-77988346);
                ComposerKt.sourceInformation(composer, "*183@8610L376");
                final String m12710unboximpl = info.component1().m12710unboximpl();
                final String m12710unboximpl2 = info.component2().m12710unboximpl();
                ComposerKt.sourceInformationMarkerStart(composer, 1986354036, "CC(remember):CorporateActionDetailsMainScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(context) | composer.changedInstance(smithersContext) | composer.changed(m12710unboximpl) | composer.changed(m12710unboximpl2);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14;
                            CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(context, smithersContext, m12710unboximpl, m12710unboximpl2);
                            return CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                function0 = (Function0) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            }
            TradingBreakdownSliceKt.TradingBreakdownSlice(rememberComposableLambda, rememberComposableLambda2, null, function0, false, i == CollectionsKt.getLastIndex(corporateActionDetailsMainScreenState.getEntries()), null, null, composer, 54, 212);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17$lambda$12(SmithersContext smithersContext, CorporateActionDetailsEntryUIModel corporateActionDetailsEntryUIModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C168@7585L27:CorporateActionDetailsMainScreen.kt#plyec");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1934241851, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionDetailsMainScreen.kt:168)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(corporateActionDetailsEntryUIModel.m19065getLabelJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17$lambda$13(CorporateActionDetailsEntryUIModel corporateActionDetailsEntryUIModel, SmithersContext smithersContext, Composer composer, int i) {
        String mo10998smithersCeaDx_A;
        long m12664getPositive0d7_KjU;
        ComposerKt.sourceInformation(composer, "C170@7670L815:CorporateActionDetailsMainScreen.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1841687578, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionDetailsMainScreen.kt:170)");
            }
            CorporateActionDetailsEntryUIModel.Value value = corporateActionDetailsEntryUIModel.getValue();
            if (value instanceof CorporateActionDetailsEntryUIModel.Value.Raw) {
                mo10998smithersCeaDx_A = CorporateActionDetailsEntryUIModel.Value.Raw.m19071invokeimpl(((CorporateActionDetailsEntryUIModel.Value.Raw) corporateActionDetailsEntryUIModel.getValue()).get_value());
            } else {
                if (!(value instanceof CorporateActionDetailsEntryUIModel.Value.Smithers)) {
                    throw new NoWhenBranchMatchedException();
                }
                mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(CorporateActionDetailsEntryUIModel.Value.Smithers.m19079invokeJxLJQgU(((CorporateActionDetailsEntryUIModel.Value.Smithers) corporateActionDetailsEntryUIModel.getValue()).get_value()), new MfSParam[0]);
            }
            int i2 = WhenMappings.$EnumSwitchMapping$0[corporateActionDetailsEntryUIModel.getStyle().ordinal()];
            if (i2 == 1) {
                composer.startReplaceGroup(335253602);
                ComposerKt.sourceInformation(composer, "176@8156L6");
                m12664getPositive0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12664getPositive0d7_KjU();
                composer.endReplaceGroup();
            } else if (i2 == 2) {
                composer.startReplaceGroup(335257822);
                ComposerKt.sourceInformation(composer, "177@8288L6");
                m12664getPositive0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12660getInfo0d7_KjU();
                composer.endReplaceGroup();
            } else {
                if (i2 != 3) {
                    composer.startReplaceGroup(335249380);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(335261157);
                composer.endReplaceGroup();
                m12664getPositive0d7_KjU = Color.INSTANCE.m6140getUnspecified0d7_KjU();
            }
            TextKt.m2626Text4IGK_g(mo10998smithersCeaDx_A, (Modifier) null, m12664getPositive0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(Context context, SmithersContext smithersContext, String str, String str2) {
        TradingPageCommonUI.showListEntryInfoSheet$default(TradingPageCommonUI.INSTANCE, context, smithersContext, smithersContext.mo10998smithersCeaDx_A(str, new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(str2, new MfSParam[0]), null, 16, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$23$lambda$22$lambda$21(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$28$lambda$25$lambda$24(Function1 function1, CorporateActionDetailsMainScreenState.ElectOptions electOptions) {
        function1.invoke(electOptions);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContent$lambda$30$lambda$28$lambda$27$lambda$26(Function2 function2, CorporateActionDetailsMainScreenState.ElectOptions electOptions) {
        CorporateActionDetailsMainScreenState.ElectOptions.Single single = (CorporateActionDetailsMainScreenState.ElectOptions.Single) electOptions;
        function2.invoke(single.getPortfolioId(), single.getOption());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x007e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void Header(final CorporateActionDetailsMainScreenState.Header header, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(-434302471);
        ComposerKt.sourceInformation(startRestartGroup, "C(Header)N(header,modifier)233@10628L7,252@11614L164,258@11795L31,259@11850L70,251@11581L374:CorporateActionDetailsMainScreen.kt#plyec");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(header) ? 4 : 2) | i;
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
                ComposerKt.traceEventStart(-434302471, i3, -1, "com.moneyfarm.sections.instrument.corporateactions.Header (CorporateActionDetailsMainScreen.kt:232)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            String str = null;
            switch (WhenMappings.$EnumSwitchMapping$2[header.getAssetType().ordinal()]) {
                case 1:
                    DetailedInstrumentEntity.EtpType etpType = header.getEtpType();
                    int i5 = etpType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[etpType.ordinal()];
                    if (i5 != -1) {
                        if (i5 == 1) {
                            str = MfSSmithersKey.INSTANCE.m13960getInstrumentAssetTypeEtnNameJxLJQgU();
                        } else if (i5 == 2) {
                            str = MfSSmithersKey.INSTANCE.m13958getInstrumentAssetTypeEtcNameJxLJQgU();
                        } else {
                            if (i5 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            str = MfSSmithersKey.INSTANCE.m13959getInstrumentAssetTypeEtfNameJxLJQgU();
                        }
                    }
                    if (str != null || (r10 = smithersContext.mo10998smithersCeaDx_A(str, new MfSParam[0])) == null) {
                        final String str2 = "";
                    }
                    InstrumentHeaderKt.InstrumentHeader(ComposableLambdaKt.rememberComposableLambda(-85075727, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit Header$lambda$33;
                            Header$lambda$33 = CorporateActionDetailsMainScreenKt.Header$lambda$33(CorporateActionDetailsMainScreenState.Header.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return Header$lambda$33;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(44274715, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Header$lambda$34;
                            Header$lambda$34 = CorporateActionDetailsMainScreenKt.Header$lambda$34(CorporateActionDetailsMainScreenState.Header.this, (Composer) obj, ((Integer) obj2).intValue());
                            return Header$lambda$34;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(767565148, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Header$lambda$35;
                            Header$lambda$35 = CorporateActionDetailsMainScreenKt.Header$lambda$35(str2, header, (Composer) obj, ((Integer) obj2).intValue());
                            return Header$lambda$35;
                        }
                    }, startRestartGroup, 54), modifier2, startRestartGroup, ((i3 << 6) & 7168) | 438, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier = modifier2;
                    break;
                case 2:
                    str = MfSSmithersKey.INSTANCE.m13956getInstrumentAssetTypeBondNameJxLJQgU();
                    if (str != null) {
                        break;
                    }
                    final String str22 = "";
                    InstrumentHeaderKt.InstrumentHeader(ComposableLambdaKt.rememberComposableLambda(-85075727, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit Header$lambda$33;
                            Header$lambda$33 = CorporateActionDetailsMainScreenKt.Header$lambda$33(CorporateActionDetailsMainScreenState.Header.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return Header$lambda$33;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(44274715, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Header$lambda$34;
                            Header$lambda$34 = CorporateActionDetailsMainScreenKt.Header$lambda$34(CorporateActionDetailsMainScreenState.Header.this, (Composer) obj, ((Integer) obj2).intValue());
                            return Header$lambda$34;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(767565148, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Header$lambda$35;
                            Header$lambda$35 = CorporateActionDetailsMainScreenKt.Header$lambda$35(str22, header, (Composer) obj, ((Integer) obj2).intValue());
                            return Header$lambda$35;
                        }
                    }, startRestartGroup, 54), modifier2, startRestartGroup, ((i3 << 6) & 7168) | 438, 0);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier = modifier2;
                    break;
                case 3:
                    str = MfSSmithersKey.INSTANCE.m13957getInstrumentAssetTypeCertificateNameJxLJQgU();
                    if (str != null) {
                    }
                    final String str222 = "";
                    InstrumentHeaderKt.InstrumentHeader(ComposableLambdaKt.rememberComposableLambda(-85075727, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit Header$lambda$33;
                            Header$lambda$33 = CorporateActionDetailsMainScreenKt.Header$lambda$33(CorporateActionDetailsMainScreenState.Header.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return Header$lambda$33;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(44274715, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Header$lambda$34;
                            Header$lambda$34 = CorporateActionDetailsMainScreenKt.Header$lambda$34(CorporateActionDetailsMainScreenState.Header.this, (Composer) obj, ((Integer) obj2).intValue());
                            return Header$lambda$34;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(767565148, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Header$lambda$35;
                            Header$lambda$35 = CorporateActionDetailsMainScreenKt.Header$lambda$35(str222, header, (Composer) obj, ((Integer) obj2).intValue());
                            return Header$lambda$35;
                        }
                    }, startRestartGroup, 54), modifier2, startRestartGroup, ((i3 << 6) & 7168) | 438, 0);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier = modifier2;
                    break;
                case 4:
                    str = MfSSmithersKey.INSTANCE.m13961getInstrumentAssetTypeMutualFundNameJxLJQgU();
                    if (str != null) {
                    }
                    final String str2222 = "";
                    InstrumentHeaderKt.InstrumentHeader(ComposableLambdaKt.rememberComposableLambda(-85075727, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit Header$lambda$33;
                            Header$lambda$33 = CorporateActionDetailsMainScreenKt.Header$lambda$33(CorporateActionDetailsMainScreenState.Header.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return Header$lambda$33;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(44274715, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Header$lambda$34;
                            Header$lambda$34 = CorporateActionDetailsMainScreenKt.Header$lambda$34(CorporateActionDetailsMainScreenState.Header.this, (Composer) obj, ((Integer) obj2).intValue());
                            return Header$lambda$34;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(767565148, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Header$lambda$35;
                            Header$lambda$35 = CorporateActionDetailsMainScreenKt.Header$lambda$35(str2222, header, (Composer) obj, ((Integer) obj2).intValue());
                            return Header$lambda$35;
                        }
                    }, startRestartGroup, 54), modifier2, startRestartGroup, ((i3 << 6) & 7168) | 438, 0);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier = modifier2;
                    break;
                case 5:
                    str = MfSSmithersKey.INSTANCE.m13962getInstrumentAssetTypeRightNameJxLJQgU();
                    if (str != null) {
                    }
                    final String str22222 = "";
                    InstrumentHeaderKt.InstrumentHeader(ComposableLambdaKt.rememberComposableLambda(-85075727, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit Header$lambda$33;
                            Header$lambda$33 = CorporateActionDetailsMainScreenKt.Header$lambda$33(CorporateActionDetailsMainScreenState.Header.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return Header$lambda$33;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(44274715, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Header$lambda$34;
                            Header$lambda$34 = CorporateActionDetailsMainScreenKt.Header$lambda$34(CorporateActionDetailsMainScreenState.Header.this, (Composer) obj, ((Integer) obj2).intValue());
                            return Header$lambda$34;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(767565148, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Header$lambda$35;
                            Header$lambda$35 = CorporateActionDetailsMainScreenKt.Header$lambda$35(str22222, header, (Composer) obj, ((Integer) obj2).intValue());
                            return Header$lambda$35;
                        }
                    }, startRestartGroup, 54), modifier2, startRestartGroup, ((i3 << 6) & 7168) | 438, 0);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier = modifier2;
                    break;
                case 6:
                    str = MfSSmithersKey.INSTANCE.m13963getInstrumentAssetTypeStockNameJxLJQgU();
                    if (str != null) {
                    }
                    final String str222222 = "";
                    InstrumentHeaderKt.InstrumentHeader(ComposableLambdaKt.rememberComposableLambda(-85075727, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit Header$lambda$33;
                            Header$lambda$33 = CorporateActionDetailsMainScreenKt.Header$lambda$33(CorporateActionDetailsMainScreenState.Header.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return Header$lambda$33;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(44274715, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Header$lambda$34;
                            Header$lambda$34 = CorporateActionDetailsMainScreenKt.Header$lambda$34(CorporateActionDetailsMainScreenState.Header.this, (Composer) obj, ((Integer) obj2).intValue());
                            return Header$lambda$34;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(767565148, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Header$lambda$35;
                            Header$lambda$35 = CorporateActionDetailsMainScreenKt.Header$lambda$35(str222222, header, (Composer) obj, ((Integer) obj2).intValue());
                            return Header$lambda$35;
                        }
                    }, startRestartGroup, 54), modifier2, startRestartGroup, ((i3 << 6) & 7168) | 438, 0);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier = modifier2;
                    break;
                case 7:
                    if (str != null) {
                    }
                    final String str2222222 = "";
                    InstrumentHeaderKt.InstrumentHeader(ComposableLambdaKt.rememberComposableLambda(-85075727, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit Header$lambda$33;
                            Header$lambda$33 = CorporateActionDetailsMainScreenKt.Header$lambda$33(CorporateActionDetailsMainScreenState.Header.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return Header$lambda$33;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(44274715, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Header$lambda$34;
                            Header$lambda$34 = CorporateActionDetailsMainScreenKt.Header$lambda$34(CorporateActionDetailsMainScreenState.Header.this, (Composer) obj, ((Integer) obj2).intValue());
                            return Header$lambda$34;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(767565148, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Header$lambda$35;
                            Header$lambda$35 = CorporateActionDetailsMainScreenKt.Header$lambda$35(str2222222, header, (Composer) obj, ((Integer) obj2).intValue());
                            return Header$lambda$35;
                        }
                    }, startRestartGroup, 54), modifier2, startRestartGroup, ((i3 << 6) & 7168) | 438, 0);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier = modifier2;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Header$lambda$36;
                    Header$lambda$36 = CorporateActionDetailsMainScreenKt.Header$lambda$36(CorporateActionDetailsMainScreenState.Header.this, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return Header$lambda$36;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Header$lambda$33(CorporateActionDetailsMainScreenState.Header header, BoxScope InstrumentHeader, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(InstrumentHeader, "$this$InstrumentHeader");
        ComposerKt.sourceInformation(composer, "C253@11628L140:CorporateActionDetailsMainScreen.kt#plyec");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-85075727, i, -1, "com.moneyfarm.sections.instrument.corporateactions.Header.<anonymous> (CorporateActionDetailsMainScreen.kt:253)");
            }
            InstrumentHeaderKt.InstrumentHeaderLogo(header.getLogoUrl(), header.getLogoPlaceholderRes(), null, composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Header$lambda$34(CorporateActionDetailsMainScreenState.Header header, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C258@11797L27:CorporateActionDetailsMainScreen.kt#plyec");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(44274715, i, -1, "com.moneyfarm.sections.instrument.corporateactions.Header.<anonymous> (CorporateActionDetailsMainScreen.kt:258)");
            }
            TextKt.m2626Text4IGK_g(header.getInstrumentName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Header$lambda$35(String str, CorporateActionDetailsMainScreenState.Header header, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C260@11864L46:CorporateActionDetailsMainScreen.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(767565148, i, -1, "com.moneyfarm.sections.instrument.corporateactions.Header.<anonymous> (CorporateActionDetailsMainScreen.kt:260)");
            }
            TextKt.m2626Text4IGK_g(str + " • " + header.getIsin(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CorporateActionDetailsMainScreenSkeleton(Modifier modifier, PaddingValues paddingValues, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        PaddingValues paddingValues2;
        final Modifier.Companion companion;
        final PaddingValues paddingValues3;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(937944163);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionDetailsMainScreenSkeleton)N(modifier,contentPadding)272@12257L362,268@12117L502:CorporateActionDetailsMainScreen.kt#plyec");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            paddingValues2 = paddingValues;
            i3 |= startRestartGroup.changed(paddingValues2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                companion = modifier2;
                paddingValues3 = paddingValues2;
            } else {
                companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                PaddingValues m1216PaddingValuesYgX7TsA$default = i5 != 0 ? PaddingKt.m1216PaddingValuesYgX7TsA$default(0.0f, 0.0f, 3, null) : paddingValues2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(937944163, i3, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenSkeleton (CorporateActionDetailsMainScreen.kt:268)");
                }
                PaddingValues plus = PaddingUtilsKt.plus(m1216PaddingValuesYgX7TsA$default, PaddingKt.m1214PaddingValues0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()));
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -578781619, "CC(remember):CorporateActionDetailsMainScreen.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit CorporateActionDetailsMainScreenSkeleton$lambda$38$lambda$37;
                            CorporateActionDetailsMainScreenSkeleton$lambda$38$lambda$37 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenSkeleton$lambda$38$lambda$37((LazyListScope) obj);
                            return CorporateActionDetailsMainScreenSkeleton$lambda$38$lambda$37;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                paddingValues3 = m1216PaddingValuesYgX7TsA$default;
                LazyDslKt.LazyColumn(companion, null, plus, false, null, null, null, false, null, (Function1) rememberedValue, startRestartGroup, (i3 & 14) | 817889280, 378);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CorporateActionDetailsMainScreenSkeleton$lambda$39;
                        CorporateActionDetailsMainScreenSkeleton$lambda$39 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenSkeleton$lambda$39(Modifier.this, paddingValues3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return CorporateActionDetailsMainScreenSkeleton$lambda$39;
                    }
                });
                return;
            }
            return;
        }
        paddingValues2 = paddingValues;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenSkeleton$lambda$38$lambda$37(LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$CorporateActionDetailsMainScreenKt.INSTANCE.getLambda$592996462$app_playStoreRelease(), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$CorporateActionDetailsMainScreenKt.INSTANCE.getLambda$1680847319$app_playStoreRelease(), 3, null);
        LazyListScope.items$default(LazyColumn, 5, null, null, ComposableSingletons$CorporateActionDetailsMainScreenKt.INSTANCE.getLambda$1258590085$app_playStoreRelease(), 6, null);
        return Unit.INSTANCE;
    }

    private static final void SideEffectHandler(final NavController navController, final CorporateActionDetailsMainViewModel corporateActionDetailsMainViewModel, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-891970145);
        ComposerKt.sourceInformation(startRestartGroup, "C(SideEffectHandler)N(navController,viewModel)290@12774L7,292@12828L359,292@12787L400:CorporateActionDetailsMainScreen.kt#plyec");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(navController) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(corporateActionDetailsMainViewModel) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-891970145, i2, -1, "com.moneyfarm.sections.instrument.corporateactions.SideEffectHandler (CorporateActionDetailsMainScreen.kt:289)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1810156838, "CC(remember):CorporateActionDetailsMainScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(corporateActionDetailsMainViewModel) | startRestartGroup.changedInstance(context);
            CorporateActionDetailsMainScreenKt$SideEffectHandler$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new CorporateActionDetailsMainScreenKt$SideEffectHandler$1$1(corporateActionDetailsMainViewModel, context, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(navController, corporateActionDetailsMainViewModel, (Function2) rememberedValue, startRestartGroup, i2 & WebSocketProtocol.PAYLOAD_SHORT);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SideEffectHandler$lambda$41;
                    SideEffectHandler$lambda$41 = CorporateActionDetailsMainScreenKt.SideEffectHandler$lambda$41(NavController.this, corporateActionDetailsMainViewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SideEffectHandler$lambda$41;
                }
            });
        }
    }

    public static final void CorporateActionDetailsMainScreenErrorPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(366776948);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionDetailsMainScreenErrorPreview)306@13284L128:CorporateActionDetailsMainScreen.kt#plyec");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(366776948, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenErrorPreview (CorporateActionDetailsMainScreen.kt:306)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CorporateActionDetailsMainScreenKt.INSTANCE.m19041getLambda$620664080$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionDetailsMainScreenErrorPreview$lambda$42;
                    CorporateActionDetailsMainScreenErrorPreview$lambda$42 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenErrorPreview$lambda$42(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionDetailsMainScreenErrorPreview$lambda$42;
                }
            });
        }
    }

    public static final void CorporateActionDetailsMainScreenSkeletonPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1306939931);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionDetailsMainScreenSkeletonPreview)317@13510L129:CorporateActionDetailsMainScreen.kt#plyec");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1306939931, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenSkeletonPreview (CorporateActionDetailsMainScreen.kt:317)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CorporateActionDetailsMainScreenKt.INSTANCE.getLambda$682285087$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionDetailsMainScreenSkeletonPreview$lambda$43;
                    CorporateActionDetailsMainScreenSkeletonPreview$lambda$43 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenSkeletonPreview$lambda$43(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionDetailsMainScreenSkeletonPreview$lambda$43;
                }
            });
        }
    }

    public static final void CorporateActionDetailsMainScreenContentBasePreview(final CorporateActionDetailsMainScreenState.ElectOptions electOptions, final String str, final boolean z, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(263101000);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionDetailsMainScreenContentBasePreview)N(electOptions,narrativeFileUrl,isPastDeadline)331@13923L2497,331@13908L2512:CorporateActionDetailsMainScreen.kt#plyec");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(electOptions) : startRestartGroup.changedInstance(electOptions) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(str) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                str = "https://example.com/narrative.pdf";
            }
            if (i5 != 0) {
                z = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(263101000, i3, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenContentBasePreview (CorporateActionDetailsMainScreen.kt:331)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-404242100, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionDetailsMainScreenContentBasePreview$lambda$51;
                    CorporateActionDetailsMainScreenContentBasePreview$lambda$51 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContentBasePreview$lambda$51(CorporateActionDetailsMainScreenState.ElectOptions.this, str, z, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionDetailsMainScreenContentBasePreview$lambda$51;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final String str2 = str;
        final boolean z2 = z;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionDetailsMainScreenContentBasePreview$lambda$52;
                    CorporateActionDetailsMainScreenContentBasePreview$lambda$52 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContentBasePreview$lambda$52(CorporateActionDetailsMainScreenState.ElectOptions.this, str2, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionDetailsMainScreenContentBasePreview$lambda$52;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContentBasePreview$lambda$51(final CorporateActionDetailsMainScreenState.ElectOptions electOptions, final String str, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C332@13945L2473,332@13929L2489:CorporateActionDetailsMainScreen.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-404242100, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenContentBasePreview.<anonymous> (CorporateActionDetailsMainScreen.kt:332)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1063511660, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50;
                    CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50(CorporateActionDetailsMainScreenState.ElectOptions.this, str, z, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50(final CorporateActionDetailsMainScreenState.ElectOptions electOptions, final String str, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C333@13963L2449,333@13955L2457:CorporateActionDetailsMainScreen.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1063511660, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenContentBasePreview.<anonymous>.<anonymous> (CorporateActionDetailsMainScreen.kt:333)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-455197008, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50$lambda$49;
                    CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50$lambda$49 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50$lambda$49(CorporateActionDetailsMainScreenState.ElectOptions.this, str, z, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50$lambda$49;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50$lambda$49(CorporateActionDetailsMainScreenState.ElectOptions electOptions, String str, boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C372@16304L3,373@16341L11,374@16386L2,334@13977L2425:CorporateActionDetailsMainScreen.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-455197008, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenContentBasePreview.<anonymous>.<anonymous>.<anonymous> (CorporateActionDetailsMainScreen.kt:334)");
            }
            CorporateActionDetailsMainScreenState corporateActionDetailsMainScreenState = new CorporateActionDetailsMainScreenState(new CorporateActionDetailsMainScreenState.Header("https://example.com/logo.png", R.drawable.ic_placeholder_stock, "Right????", AssetTypeEntity.RIGHT, "NO99999999999", null, 32, null), CollectionsKt.listOf((Object[]) new CorporateActionDetailsEntryUIModel[]{new CorporateActionDetailsEntryUIModel(MfSSmithersKey.INSTANCE.m15206xdc881f64(), CorporateActionDetailsEntryUIModel.Value.Smithers.m19074boximpl(CorporateActionDetailsEntryUIModel.Value.Smithers.m19075constructorimpl(MfSSmithersKey.INSTANCE.m15208xe9fcf25())), CorporateActionDetailsEntryUIModel.ValueStyle.Info, null, 8, null), new CorporateActionDetailsEntryUIModel(MfSSmithersKey.INSTANCE.m15206xdc881f64(), CorporateActionDetailsEntryUIModel.Value.Smithers.m19074boximpl(CorporateActionDetailsEntryUIModel.Value.Smithers.m19075constructorimpl(MfSSmithersKey.INSTANCE.m15205x91edfe28())), CorporateActionDetailsEntryUIModel.ValueStyle.Positive, null, 8, null), new CorporateActionDetailsEntryUIModel(MfSSmithersKey.INSTANCE.m15199x1a7040b5(), CorporateActionDetailsEntryUIModel.Value.Raw.m19066boximpl(CorporateActionDetailsEntryUIModel.Value.Raw.m19067constructorimpl("Never")), CorporateActionDetailsEntryUIModel.ValueStyle.Regular, new Pair(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15198x7abed08b()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15197xa1516e1b())), null)}), electOptions, str, z);
            ComposerKt.sourceInformationMarkerStart(composer, 642414419, "CC(remember):CorporateActionDetailsMainScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50$lambda$49$lambda$45$lambda$44;
                        CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50$lambda$49$lambda$45$lambda$44 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50$lambda$49$lambda$45$lambda$44((String) obj);
                        return CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50$lambda$49$lambda$45$lambda$44;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 642415611, "CC(remember):CorporateActionDetailsMainScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50$lambda$49$lambda$47$lambda$46;
                        CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50$lambda$49$lambda$47$lambda$46 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50$lambda$49$lambda$47$lambda$46((String) obj, (CorporateActionElectOptionUIModel) obj2);
                        return CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50$lambda$49$lambda$47$lambda$46;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function2 function2 = (Function2) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 642417042, "CC(remember):CorporateActionDetailsMainScreen.kt#9igjgp");
            CorporateActionDetailsMainScreenKt$CorporateActionDetailsMainScreenContentBasePreview$1$1$1$3$1 rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1<CorporateActionDetailsMainScreenState.ElectOptions.Multiple, Unit>() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$CorporateActionDetailsMainScreenContentBasePreview$1$1$1$3$1
                    /* renamed from: invoke-xVNYfgI, reason: not valid java name */
                    public final void m19096invokexVNYfgI(List<? extends CorporateActionPortfolioElectOptionsUIModel> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(CorporateActionDetailsMainScreenState.ElectOptions.Multiple multiple) {
                        m19096invokexVNYfgI(multiple.getOptions());
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CorporateActionDetailsMainScreenContent(corporateActionDetailsMainScreenState, function1, function2, (Function1) rememberedValue3, null, null, composer, 3504, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50$lambda$49$lambda$45$lambda$44(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsMainScreenContentBasePreview$lambda$51$lambda$50$lambda$49$lambda$47$lambda$46(String str, CorporateActionElectOptionUIModel corporateActionElectOptionUIModel) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(corporateActionElectOptionUIModel, "<unused var>");
        return Unit.INSTANCE;
    }

    public static final void CorporateActionDetailsMainScreenContentNoElectOptionsPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1628283603);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionDetailsMainScreenContentNoElectOptionsPreview)383@16531L174:CorporateActionDetailsMainScreen.kt#plyec");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1628283603, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenContentNoElectOptionsPreview (CorporateActionDetailsMainScreen.kt:383)");
            }
            CorporateActionDetailsMainScreenContentBasePreview(CorporateActionDetailsMainScreenState.ElectOptions.Multiple.m19097boximpl(CorporateActionDetailsMainScreenState.ElectOptions.Multiple.m19098constructorimpl(CollectionsKt.emptyList())), null, false, startRestartGroup, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionDetailsMainScreenContentNoElectOptionsPreview$lambda$53;
                    CorporateActionDetailsMainScreenContentNoElectOptionsPreview$lambda$53 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContentNoElectOptionsPreview$lambda$53(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionDetailsMainScreenContentNoElectOptionsPreview$lambda$53;
                }
            });
        }
    }

    public static final void CorporateActionDetailsMainScreenContentWithElectOptionsPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-833286354);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionDetailsMainScreenContentWithElectOptionsPreview)391@16818L874:CorporateActionDetailsMainScreen.kt#plyec");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-833286354, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenContentWithElectOptionsPreview (CorporateActionDetailsMainScreen.kt:391)");
            }
            BigDecimal bigDecimal = new BigDecimal(String.valueOf(69420.69d));
            BigDecimal valueOf = BigDecimal.valueOf(16);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            long j = 4;
            BigDecimal valueOf2 = BigDecimal.valueOf(j);
            Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
            BigDecimal valueOf3 = BigDecimal.valueOf(12);
            Intrinsics.checkNotNullExpressionValue(valueOf3, "valueOf(...)");
            BigDecimal valueOf4 = BigDecimal.valueOf(j);
            Intrinsics.checkNotNullExpressionValue(valueOf4, "valueOf(...)");
            BigDecimal valueOf5 = BigDecimal.valueOf(2);
            Intrinsics.checkNotNullExpressionValue(valueOf5, "valueOf(...)");
            CorporateActionDetailsMainScreenContentBasePreview(CorporateActionDetailsMainScreenState.ElectOptions.Multiple.m19097boximpl(CorporateActionDetailsMainScreenState.ElectOptions.Multiple.m19098constructorimpl(CollectionsKt.listOf(new CorporateActionPortfolioElectOptionsUIModel("portfolioId", "Portfolio Name", "Type", new CorporateActionElectOptionUIModel("d189hd", bigDecimal, valueOf, valueOf2, valueOf3, valueOf4, valueOf5, new BigDecimal(String.valueOf(11.3123d)), null))))), null, false, startRestartGroup, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionDetailsMainScreenContentWithElectOptionsPreview$lambda$54;
                    CorporateActionDetailsMainScreenContentWithElectOptionsPreview$lambda$54 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContentWithElectOptionsPreview$lambda$54(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionDetailsMainScreenContentWithElectOptionsPreview$lambda$54;
                }
            });
        }
    }

    public static final void CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1262224580);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreview)417@17817L700:CorporateActionDetailsMainScreen.kt#plyec");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1262224580, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreview (CorporateActionDetailsMainScreen.kt:417)");
            }
            BigDecimal bigDecimal = new BigDecimal(String.valueOf(69420.69d));
            BigDecimal valueOf = BigDecimal.valueOf(16);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            long j = 4;
            BigDecimal valueOf2 = BigDecimal.valueOf(j);
            Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
            BigDecimal valueOf3 = BigDecimal.valueOf(12);
            Intrinsics.checkNotNullExpressionValue(valueOf3, "valueOf(...)");
            BigDecimal valueOf4 = BigDecimal.valueOf(j);
            Intrinsics.checkNotNullExpressionValue(valueOf4, "valueOf(...)");
            BigDecimal valueOf5 = BigDecimal.valueOf(2);
            Intrinsics.checkNotNullExpressionValue(valueOf5, "valueOf(...)");
            CorporateActionDetailsMainScreenContentBasePreview(new CorporateActionDetailsMainScreenState.ElectOptions.Single("portfolioId", new CorporateActionElectOptionUIModel("d189hd", bigDecimal, valueOf, valueOf2, valueOf3, valueOf4, valueOf5, new BigDecimal(String.valueOf(11.3123d)), null)), null, true, startRestartGroup, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreview$lambda$55;
                    CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreview$lambda$55 = CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreview$lambda$55(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreview$lambda$55;
                }
            });
        }
    }

    private static final LiveDataResult<CorporateActionDetailsMainScreenState> CorporateActionDetailsMainScreen$lambda$0(State<? extends LiveDataResult<CorporateActionDetailsMainScreenState>> state) {
        return state.getValue();
    }

    private static final boolean CorporateActionDetailsMainScreen$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
