package com.moneyfarm.sections.instrument;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.ModalBottomSheetKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.TextKt;
import androidx.compose.material.pullrefresh.PullRefreshKt;
import androidx.compose.material.pullrefresh.PullRefreshState;
import androidx.compose.material.pullrefresh.PullRefreshStateKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.StickyButtonKt;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.BottomSheetAction;
import com.moneyfarm.sections.instrument.InstrumentDetailScreenAction;
import com.moneyfarm.sections.instrument.InstrumentDetailState;
import com.moneyfarm.sections.instrument.SectionInstrumentDetail;
import com.moneyfarm.sections.instrument.composable.BottomSheetEffect;
import com.moneyfarm.sections.instrument.composable.CorporateActionsCalendarKt;
import com.moneyfarm.sections.instrument.composable.InfoBottomSheetKt;
import com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt;
import com.moneyfarm.sections.instrument.composable.StickyDetailButtonKt;
import com.moneyfarm.sections.instrument.composable.atoms.InfoBoxItemModel;
import com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt;
import com.moneyfarm.sections.instrument.composable.atoms.InstrumentActiveRecurringOrderCardKt;
import com.moneyfarm.sections.instrument.composable.atoms.InstrumentContentAtomKt;
import com.moneyfarm.sections.instrument.composable.atoms.NotificationViewAtomKt;
import com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtomKt;
import com.moneyfarm.sections.instrument.composable.atoms.SectionModel;
import com.moneyfarm.sections.instrument.composable.atoms.SegmentedInformationModel;
import com.moneyfarm.sections.instrument.model.HistoriesUIModel;
import com.moneyfarm.sections.instrument.model.InstrumentInsightType;
import com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TradingInstrumentHeaderKt;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.ui.common.PerformanceLinearChartView;
import com.moneyfarm.ui.models.TimeFrame;
import com.onfido.android.sdk.capture.ui.camera.CaptureActivity;
import com.salesforce.marketingcloud.UrlHandler;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InstrumentDetailScreen.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a3\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0001¢\u0006\u0002\u0010\t\u001a\f\u0010\n\u001a\u00020\u0003*\u00020\u0003H\u0002\u001aÀ\u0001\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00010\u00072!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00010\u00072!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u001e\u001a;\u0010\u001f\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0010\u0010$\u001a\f\u0012\b\u0012\u00060&j\u0002`'0%H\u0003¢\u0006\u0002\u0010(\u001a\r\u0010)\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010*\u001a\r\u0010+\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010*\u001a\r\u0010,\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010*¨\u0006-²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010.\u001a\u00020\bX\u008a\u0084\u0002²\u0006\n\u0010/\u001a\u00020#X\u008a\u0084\u0002²\u0006\f\u00100\u001a\u0004\u0018\u000101X\u008a\u0084\u0002²\u0006\n\u00102\u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u00103\u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u00104\u001a\u000205X\u008a\u0084\u0002²\u0006\n\u00104\u001a\u000206X\u008a\u0084\u0002²\u0006\f\u00107\u001a\u0004\u0018\u000108X\u008a\u0084\u0002"}, d2 = {"InstrumentDetailScreen", "", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/moneyfarm/sections/instrument/InstrumentDetailsViewModel;", "onNavigateEvent", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailScreenAction;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/InstrumentDetailsViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "sectionPadding", "InstrumentDetailLayout", "state", "Lcom/moneyfarm/sections/instrument/InstrumentDetailState;", "bottomSheetEffect", "Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect;", "onTimeFrameChange", "Lcom/moneyfarm/ui/models/TimeFrame;", "onPullToRefreshTrigger", "Lkotlin/Function0;", "onModalHide", "onModalOpen", "Lcom/moneyfarm/sections/instrument/BottomSheetAction;", "Lkotlin/ParameterName;", "name", "info", UrlHandler.ACTION, "onInsightSelectionChange", "Lcom/moneyfarm/sections/instrument/model/InstrumentInsightType;", "type", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/InstrumentDetailState;Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "CreateBox", "expandable", "", "titleBox", "", "list", "", "Lcom/moneyfarm/sections/instrument/composable/atoms/InfoBoxItemModel;", "Lcom/moneyfarm/sections/instrument/InstrumentBox;", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Ljava/util/List;Landroidx/compose/runtime/Composer;II)V", "PreviewInstrumentDetailLayout", "(Landroidx/compose/runtime/Composer;I)V", "PreviewInstrumentDetailLayoutLoading", "PreviewInstrumentDetailLayoutError", "app_playStoreRelease", "navigationEffect", "isin", "stickyAlert", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Alert;", "isRefreshing", "willRefresh", "section", "Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Segmented;", "Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Text;", "buttonsSection", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$ButtonsSection;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailScreenKt {

    /* compiled from: InstrumentDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ModalBottomSheetValue.values().length];
            try {
                iArr[ModalBottomSheetValue.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModalBottomSheetValue.Expanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ModalBottomSheetValue.HalfExpanded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[XOProductEntity.values().length];
            try {
                iArr2[XOProductEntity.Isa.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[XOProductEntity.Gia.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreateBox$lambda$75(Modifier modifier, boolean z, String str, List list, int i, int i2, Composer composer, int i3) {
        CreateBox(modifier, z, str, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLayout$lambda$74(Modifier modifier, InstrumentDetailState instrumentDetailState, BottomSheetEffect bottomSheetEffect, Function1 function1, Function0 function0, Function0 function02, Function1 function12, Function1 function13, Function1 function14, int i, int i2, Composer composer, int i3) {
        InstrumentDetailLayout(modifier, instrumentDetailState, bottomSheetEffect, function1, function0, function02, function12, function13, function14, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailScreen$lambda$14(Modifier modifier, InstrumentDetailsViewModel instrumentDetailsViewModel, Function1 function1, int i, int i2, Composer composer, int i3) {
        InstrumentDetailScreen(modifier, instrumentDetailsViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewInstrumentDetailLayout$lambda$76(int i, Composer composer, int i2) {
        PreviewInstrumentDetailLayout(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewInstrumentDetailLayoutError$lambda$78(int i, Composer composer, int i2) {
        PreviewInstrumentDetailLayoutError(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewInstrumentDetailLayoutLoading$lambda$77(int i, Composer composer, int i2) {
        PreviewInstrumentDetailLayoutLoading(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void InstrumentDetailScreen(Modifier modifier, final InstrumentDetailsViewModel viewModel, final Function1<? super InstrumentDetailScreenAction, Unit> onNavigateEvent, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onNavigateEvent, "onNavigateEvent");
        Composer startRestartGroup = composer.startRestartGroup(1755877927);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentDetailScreen)N(modifier,viewModel,onNavigateEvent)108@6148L29,109@6235L29,110@6320L29,112@6388L56,112@6355L89,120@6601L30,124@6765L58,121@6655L75,128@6890L47,131@6974L62,116@6450L592:InstrumentDetailScreen.kt#auvev6");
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
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(viewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onNavigateEvent) ? 256 : 128;
        }
        int i5 = i3;
        if (!startRestartGroup.shouldExecute((i5 & 147) != 146, i5 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1755877927, i5, -1, "com.moneyfarm.sections.instrument.InstrumentDetailScreen (InstrumentDetailScreen.kt:107)");
            }
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getInstrumentDetailSections(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            State collectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getBottomSheetEffect(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            State collectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getNavigationEffect(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            InstrumentDetailScreenAction InstrumentDetailScreen$lambda$2 = InstrumentDetailScreen$lambda$2(collectAsStateWithLifecycle3);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -523444417, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            boolean changed = startRestartGroup.changed(collectAsStateWithLifecycle3) | ((i5 & 896) == 256);
            InstrumentDetailScreenKt$InstrumentDetailScreen$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new InstrumentDetailScreenKt$InstrumentDetailScreen$1$1(onNavigateEvent, collectAsStateWithLifecycle3, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(InstrumentDetailScreen$lambda$2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, 0);
            InstrumentDetailState InstrumentDetailScreen$lambda$0 = InstrumentDetailScreen$lambda$0(collectAsStateWithLifecycle);
            BottomSheetEffect InstrumentDetailScreen$lambda$1 = InstrumentDetailScreen$lambda$1(collectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -523437627, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(viewModel);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InstrumentDetailScreen$lambda$5$lambda$4;
                        InstrumentDetailScreen$lambda$5$lambda$4 = InstrumentDetailScreenKt.InstrumentDetailScreen$lambda$5$lambda$4(InstrumentDetailsViewModel.this, (TimeFrame) obj);
                        return InstrumentDetailScreen$lambda$5$lambda$4;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -523432351, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(viewModel);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit InstrumentDetailScreen$lambda$7$lambda$6;
                        InstrumentDetailScreen$lambda$7$lambda$6 = InstrumentDetailScreenKt.InstrumentDetailScreen$lambda$7$lambda$6(InstrumentDetailsViewModel.this);
                        return InstrumentDetailScreen$lambda$7$lambda$6;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            Function0 function0 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -523435854, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            boolean changedInstance3 = startRestartGroup.changedInstance(viewModel);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit InstrumentDetailScreen$lambda$9$lambda$8;
                        InstrumentDetailScreen$lambda$9$lambda$8 = InstrumentDetailScreenKt.InstrumentDetailScreen$lambda$9$lambda$8(InstrumentDetailsViewModel.this);
                        return InstrumentDetailScreen$lambda$9$lambda$8;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            Function0 function02 = (Function0) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -523428362, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            boolean changedInstance4 = startRestartGroup.changedInstance(viewModel);
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (changedInstance4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InstrumentDetailScreen$lambda$11$lambda$10;
                        InstrumentDetailScreen$lambda$11$lambda$10 = InstrumentDetailScreenKt.InstrumentDetailScreen$lambda$11$lambda$10(InstrumentDetailsViewModel.this, (BottomSheetAction) obj);
                        return InstrumentDetailScreen$lambda$11$lambda$10;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            Function1 function12 = (Function1) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -523425659, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            boolean changedInstance5 = startRestartGroup.changedInstance(viewModel);
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (changedInstance5 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InstrumentDetailScreen$lambda$13$lambda$12;
                        InstrumentDetailScreen$lambda$13$lambda$12 = InstrumentDetailScreenKt.InstrumentDetailScreen$lambda$13$lambda$12(InstrumentDetailsViewModel.this, (InstrumentInsightType) obj);
                        return InstrumentDetailScreen$lambda$13$lambda$12;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier modifier5 = modifier4;
            InstrumentDetailLayout(modifier5, InstrumentDetailScreen$lambda$0, InstrumentDetailScreen$lambda$1, function1, function0, function02, function12, onNavigateEvent, (Function1) rememberedValue6, startRestartGroup, (i5 & 14) | ((i5 << 15) & 29360128), 0);
            startRestartGroup = startRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier5;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailScreen$lambda$14;
                    InstrumentDetailScreen$lambda$14 = InstrumentDetailScreenKt.InstrumentDetailScreen$lambda$14(Modifier.this, viewModel, onNavigateEvent, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailScreen$lambda$14;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailScreen$lambda$5$lambda$4(InstrumentDetailsViewModel instrumentDetailsViewModel, TimeFrame it) {
        Intrinsics.checkNotNullParameter(it, "it");
        instrumentDetailsViewModel.setTimeFrame(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailScreen$lambda$9$lambda$8(InstrumentDetailsViewModel instrumentDetailsViewModel) {
        instrumentDetailsViewModel.sendEvent(BottomSheetAction.Hide.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailScreen$lambda$7$lambda$6(InstrumentDetailsViewModel instrumentDetailsViewModel) {
        instrumentDetailsViewModel.onPullToRefreshTrigger();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailScreen$lambda$11$lambda$10(InstrumentDetailsViewModel instrumentDetailsViewModel, BottomSheetAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        instrumentDetailsViewModel.sendEvent(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailScreen$lambda$13$lambda$12(InstrumentDetailsViewModel instrumentDetailsViewModel, InstrumentInsightType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        instrumentDetailsViewModel.onInsightSelectionChange(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier sectionPadding(Modifier modifier) {
        return PaddingKt.m1225paddingqDBjuR0$default(modifier, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InstrumentDetailLayout(Modifier modifier, final InstrumentDetailState instrumentDetailState, final BottomSheetEffect bottomSheetEffect, final Function1<? super TimeFrame, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function02, final Function1<? super BottomSheetAction, Unit> function12, final Function1<? super InstrumentDetailScreenAction, Unit> function13, final Function1<? super InstrumentInsightType, Unit> function14, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function1<? super TimeFrame, Unit> function15;
        Function0<Unit> function03;
        Function1<? super BottomSheetAction, Unit> function16;
        Composer composer2;
        final Modifier.Companion companion;
        Composer startRestartGroup = composer.startRestartGroup(1806849043);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentDetailLayout)N(modifier,state,bottomSheetEffect,onTimeFrameChange,onPullToRefreshTrigger,onModalHide,onModalOpen,onNavigateEvent,onInsightSelectionChange)152@7642L24,156@7825L257,153@7694L394,169@8172L1633,210@9851L34473,167@8094L36230:InstrumentDetailScreen.kt#auvev6");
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
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? startRestartGroup.changed(instrumentDetailState) : startRestartGroup.changedInstance(instrumentDetailState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? startRestartGroup.changed(bottomSheetEffect) : startRestartGroup.changedInstance(bottomSheetEffect) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function15 = function1;
            i3 |= startRestartGroup.changedInstance(function15) ? 2048 : 1024;
        } else {
            function15 = function1;
        }
        if ((i & 24576) == 0) {
            function03 = function0;
            i3 |= startRestartGroup.changedInstance(function03) ? 16384 : 8192;
        } else {
            function03 = function0;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(function02) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            function16 = function12;
            i3 |= startRestartGroup.changedInstance(function16) ? 1048576 : 524288;
        } else {
            function16 = function12;
        }
        if ((12582912 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(function13) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(function14) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if (!startRestartGroup.shouldExecute((38347923 & i3) != 38347922, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            companion = modifier2;
        } else {
            companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1806849043, i3, -1, "com.moneyfarm.sections.instrument.InstrumentDetailLayout (InstrumentDetailScreen.kt:151)");
            }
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
            ModalBottomSheetValue modalBottomSheetValue = ModalBottomSheetValue.Hidden;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1215165492, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            boolean z = (458752 & i3) == 131072;
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        boolean InstrumentDetailLayout$lambda$16$lambda$15;
                        InstrumentDetailLayout$lambda$16$lambda$15 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$16$lambda$15(Function0.this, (ModalBottomSheetValue) obj);
                        return Boolean.valueOf(InstrumentDetailLayout$lambda$16$lambda$15);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(modalBottomSheetValue, null, (Function1) rememberedValue2, true, startRestartGroup, 3078, 2);
            int i5 = i3;
            final Function1<? super TimeFrame, Unit> function17 = function15;
            final Function0<Unit> function04 = function03;
            final Function1<? super BottomSheetAction, Unit> function18 = function16;
            composer2 = startRestartGroup;
            MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(ComposableLambdaKt.rememberComposableLambda(595973098, true, new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailLayout$lambda$24;
                    InstrumentDetailLayout$lambda$24 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$24(BottomSheetEffect.this, coroutineScope, rememberModalBottomSheetState, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailLayout$lambda$24;
                }
            }, startRestartGroup, 54), companion, null, rememberModalBottomSheetState, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(1675067969, true, new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailLayout$lambda$73;
                    InstrumentDetailLayout$lambda$73 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$73(Modifier.this, instrumentDetailState, function04, function17, function18, function13, function14, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailLayout$lambda$73;
                }
            }, startRestartGroup, 54), composer2, ((i5 << 3) & b.p) | 6 | (ModalBottomSheetState.$stable << 9), 6, PointerIconCompat.TYPE_NO_DROP);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailLayout$lambda$74;
                    InstrumentDetailLayout$lambda$74 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$74(Modifier.this, instrumentDetailState, bottomSheetEffect, function1, function0, function02, function12, function13, function14, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailLayout$lambda$74;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean InstrumentDetailLayout$lambda$16$lambda$15(Function0 function0, ModalBottomSheetValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i = WhenMappings.$EnumSwitchMapping$0[it.ordinal()];
        if (i == 1) {
            function0.invoke();
        } else if (i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLayout$lambda$24(BottomSheetEffect bottomSheetEffect, final CoroutineScope coroutineScope, final ModalBottomSheetState modalBottomSheetState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:InstrumentDetailScreen.kt#auvev6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(595973098, i, -1, "com.moneyfarm.sections.instrument.InstrumentDetailLayout.<anonymous> (InstrumentDetailScreen.kt:170)");
            }
            if (bottomSheetEffect instanceof BottomSheetEffect.GenericMessage) {
                composer.startReplaceGroup(-760126676);
                ComposerKt.sourceInformation(composer, "176@8534L96,172@8290L362,181@8718L88,181@8674L132");
                BottomSheetEffect.GenericMessage genericMessage = (BottomSheetEffect.GenericMessage) bottomSheetEffect;
                String title = genericMessage.getTitle();
                String message = genericMessage.getMessage();
                String m18960getButtonMessageJxLJQgU = genericMessage.m18960getButtonMessageJxLJQgU();
                ComposerKt.sourceInformationMarkerStart(composer, 1499508490, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit InstrumentDetailLayout$lambda$24$lambda$18$lambda$17;
                            InstrumentDetailLayout$lambda$24$lambda$18$lambda$17 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$24$lambda$18$lambda$17(CoroutineScope.this, modalBottomSheetState);
                            return InstrumentDetailLayout$lambda$24$lambda$18$lambda$17;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                InfoBottomSheetKt.m18981InfoBottomSheetDVSSGEo(title, message, null, m18960getButtonMessageJxLJQgU, (Function0) rememberedValue, composer, 0, 4);
                Boolean valueOf = Boolean.valueOf(!modalBottomSheetState.isVisible());
                ComposerKt.sourceInformationMarkerStart(composer, 1499514370, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
                InstrumentDetailScreenKt$InstrumentDetailLayout$1$2$1 rememberedValue2 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new InstrumentDetailScreenKt$InstrumentDetailLayout$1$2$1(coroutineScope, modalBottomSheetState, null);
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, composer, 0);
                composer.endReplaceGroup();
            } else if ((bottomSheetEffect instanceof BottomSheetEffect.CancelMessage) || Intrinsics.areEqual(bottomSheetEffect, BottomSheetEffect.Hide.INSTANCE)) {
                composer.startReplaceGroup(-759491796);
                ComposerKt.sourceInformation(composer, "188@8986L88,188@8942L132");
                Boolean valueOf2 = Boolean.valueOf(!modalBottomSheetState.isVisible());
                ComposerKt.sourceInformationMarkerStart(composer, 1499522946, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
                boolean changedInstance3 = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
                InstrumentDetailScreenKt$InstrumentDetailLayout$1$3$1 rememberedValue3 = composer.rememberedValue();
                if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new InstrumentDetailScreenKt$InstrumentDetailLayout$1$3$1(coroutineScope, modalBottomSheetState, null);
                    composer.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, composer, 0);
                composer.endReplaceGroup();
            } else {
                if (!(bottomSheetEffect instanceof BottomSheetEffect.GenericKeyMessage)) {
                    composer.startReplaceGroup(1499498867);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(-759247485);
                ComposerKt.sourceInformation(composer, "195@9237L7,196@9331L7,198@9491L96,194@9174L435,203@9675L88,203@9631L132");
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = composer.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(composer);
                BottomSheetEffect.GenericKeyMessage genericKeyMessage = (BottomSheetEffect.GenericKeyMessage) bottomSheetEffect;
                String mo10998smithersCeaDx_A = ((SmithersContext) consume).mo10998smithersCeaDx_A(genericKeyMessage.m18956getTitleKeyJxLJQgU(), new MfSParam[0]);
                ProvidableCompositionLocal<SmithersContext> localSmithers2 = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = composer.consume(localSmithers2);
                ComposerKt.sourceInformationMarkerEnd(composer);
                String mo10998smithersCeaDx_A2 = ((SmithersContext) consume2).mo10998smithersCeaDx_A(genericKeyMessage.m18955getMessageKeyJxLJQgU(), new MfSParam[0]);
                String m18954getButtonMessageKeyJxLJQgU = genericKeyMessage.m18954getButtonMessageKeyJxLJQgU();
                ComposerKt.sourceInformationMarkerStart(composer, 1499539114, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
                boolean changedInstance4 = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
                Object rememberedValue4 = composer.rememberedValue();
                if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit InstrumentDetailLayout$lambda$24$lambda$22$lambda$21;
                            InstrumentDetailLayout$lambda$24$lambda$22$lambda$21 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$24$lambda$22$lambda$21(CoroutineScope.this, modalBottomSheetState);
                            return InstrumentDetailLayout$lambda$24$lambda$22$lambda$21;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                InfoBottomSheetKt.m18981InfoBottomSheetDVSSGEo(mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, null, m18954getButtonMessageKeyJxLJQgU, (Function0) rememberedValue4, composer, 0, 4);
                Boolean valueOf3 = Boolean.valueOf(!modalBottomSheetState.isVisible());
                ComposerKt.sourceInformationMarkerStart(composer, 1499544994, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
                boolean changedInstance5 = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
                InstrumentDetailScreenKt$InstrumentDetailLayout$1$5$1 rememberedValue5 = composer.rememberedValue();
                if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new InstrumentDetailScreenKt$InstrumentDetailLayout$1$5$1(coroutineScope, modalBottomSheetState, null);
                    composer.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.LaunchedEffect(valueOf3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLayout$lambda$24$lambda$18$lambda$17(CoroutineScope coroutineScope, ModalBottomSheetState modalBottomSheetState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InstrumentDetailScreenKt$InstrumentDetailLayout$1$1$1$1(modalBottomSheetState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLayout$lambda$24$lambda$22$lambda$21(CoroutineScope coroutineScope, ModalBottomSheetState modalBottomSheetState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InstrumentDetailScreenKt$InstrumentDetailLayout$1$4$1$1(modalBottomSheetState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLayout$lambda$73(final Modifier modifier, final InstrumentDetailState instrumentDetailState, final Function0 function0, final Function1 function1, final Function1 function12, final Function1 function13, final Function1 function14, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C213@9927L517,229@10455L33863,211@9861L34457:InstrumentDetailScreen.kt#auvev6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1675067969, i, -1, "com.moneyfarm.sections.instrument.InstrumentDetailLayout.<anonymous> (InstrumentDetailScreen.kt:211)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, modifier, null, ComposableLambdaKt.rememberComposableLambda(1105291618, true, new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailLayout$lambda$73$lambda$29;
                    InstrumentDetailLayout$lambda$73$lambda$29 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$73$lambda$29(InstrumentDetailState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailLayout$lambda$73$lambda$29;
                }
            }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-949206007, true, new Function3() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit InstrumentDetailLayout$lambda$73$lambda$72;
                    InstrumentDetailLayout$lambda$73$lambda$72 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$73$lambda$72(InstrumentDetailState.this, function0, function1, function12, function13, function14, modifier, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return InstrumentDetailLayout$lambda$73$lambda$72;
                }
            }, composer, 54), composer, 3072, 100663296, 262133);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLayout$lambda$73$lambda$29(final InstrumentDetailState instrumentDetailState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C215@9984L326,214@9945L485:InstrumentDetailScreen.kt#auvev6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1105291618, i, -1, "com.moneyfarm.sections.instrument.InstrumentDetailLayout.<anonymous>.<anonymous> (InstrumentDetailScreen.kt:214)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(247459275, true, new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailLayout$lambda$73$lambda$29$lambda$28;
                    InstrumentDetailLayout$lambda$73$lambda$29$lambda$28 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$73$lambda$29$lambda$28(InstrumentDetailState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailLayout$lambda$73$lambda$29$lambda$28;
                }
            }, composer, 54), null, null, false, ComposableSingletons$InstrumentDetailScreenKt.INSTANCE.m18893getLambda$1587082801$app_playStoreRelease(), null, null, composer, 24582, b.n);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLayout$lambda$73$lambda$29$lambda$28(final InstrumentDetailState instrumentDetailState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C216@10022L223,222@10271L17:InstrumentDetailScreen.kt#auvev6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(247459275, i, -1, "com.moneyfarm.sections.instrument.InstrumentDetailLayout.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailScreen.kt:216)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1585163434, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            boolean changed = composer.changed(instrumentDetailState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String InstrumentDetailLayout$lambda$73$lambda$29$lambda$28$lambda$26$lambda$25;
                        InstrumentDetailLayout$lambda$73$lambda$29$lambda$28$lambda$26$lambda$25 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$73$lambda$29$lambda$28$lambda$26$lambda$25(InstrumentDetailState.this);
                        return InstrumentDetailLayout$lambda$73$lambda$29$lambda$28$lambda$26$lambda$25;
                    }
                });
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(InstrumentDetailLayout$lambda$73$lambda$29$lambda$28$lambda$27((State) rememberedValue), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String InstrumentDetailLayout$lambda$73$lambda$29$lambda$28$lambda$26$lambda$25(InstrumentDetailState instrumentDetailState) {
        InstrumentDetailState.InstrumentContentState instrumentContentState = instrumentDetailState instanceof InstrumentDetailState.InstrumentContentState ? (InstrumentDetailState.InstrumentContentState) instrumentDetailState : null;
        String isin = instrumentContentState != null ? instrumentContentState.getIsin() : null;
        return isin == null ? "" : isin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0b44  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x085d  */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r2v72 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit InstrumentDetailLayout$lambda$73$lambda$72(final InstrumentDetailState instrumentDetailState, Function0 function0, final Function1 function1, final Function1 function12, final Function1 function13, final Function1 function14, Modifier modifier, PaddingValues innerPadding, Composer composer, int i) {
        String str;
        String str2;
        String str3;
        ?? r2;
        String str4;
        Object obj;
        String str5;
        String str6;
        Composer composer2;
        String str7;
        String str8;
        final State state;
        String str9;
        String str10;
        int i2;
        int i3;
        String str11;
        final InstrumentDetailState instrumentDetailState2;
        String str12;
        String str13;
        String str14;
        int i4;
        SectionInstrumentDetail.ButtonsSection buttonsSection;
        String str15;
        int i5;
        String str16;
        int i6;
        Composer composer3;
        boolean changed;
        Object rememberedValue;
        SectionInstrumentDetail.ButtonsSection InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$62;
        Object obj2;
        String infoMessage;
        Object obj3;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        Composer composer4 = composer;
        Intrinsics.checkNotNullParameter(innerPadding, "innerPadding");
        ComposerKt.sourceInformation(composer4, "CN(innerPadding)230@10485L33823:InstrumentDetailScreen.kt#auvev6");
        int i7 = (i & 6) == 0 ? i | (composer4.changed(innerPadding) ? 4 : 2) : i;
        if (!composer4.shouldExecute((i7 & 19) != 18, i7 & 1)) {
            composer4.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-949206007, i7, -1, "com.moneyfarm.sections.instrument.InstrumentDetailLayout.<anonymous>.<anonymous> (InstrumentDetailScreen.kt:230)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer4, 0);
            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
            CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer4, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                composer4.createNode(constructor);
            } else {
                composer4.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer4);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer4, -1927124484, "C232@10597L320,249@11280L197,254@11513L145,258@11694L138,263@11890L7,265@11943L702,265@11915L730,280@12662L22351,602@35079L286:InstrumentDetailScreen.kt#auvev6");
            ComposerKt.sourceInformationMarkerStart(composer4, 1046181555, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            boolean changed2 = composer4.changed(instrumentDetailState);
            Object rememberedValue2 = composer4.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        SectionInstrumentDetail.Alert InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$32$lambda$31;
                        InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$32$lambda$31 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$32$lambda$31(InstrumentDetailState.this);
                        return InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$32$lambda$31;
                    }
                });
                composer4.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            SectionInstrumentDetail.Alert InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$33 = InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$33((State) rememberedValue2);
            if (InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$33 == null) {
                composer4.startReplaceGroup(-1927764574);
                composer4.endReplaceGroup();
                str = "C89@4557L9:Column.kt#2w3rfo";
                str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                str2 = "CC(remember):InstrumentDetailScreen.kt#9igjgp";
                r2 = 0;
            } else {
                composer4.startReplaceGroup(-1927764573);
                ComposerKt.sourceInformation(composer4, "*240@10973L224");
                str = "C89@4557L9:Column.kt#2w3rfo";
                str2 = "CC(remember):InstrumentDetailScreen.kt#9igjgp";
                str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                r2 = 0;
                AlertKt.Alert(null, InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$33.getModel().getText(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), new AlertStyle.Tip(null, 1, null), null, false, composer, (AlertStyle.Tip.$stable << 9) | 390, 48);
                composer4 = composer;
                Unit unit = Unit.INSTANCE;
                composer4.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerStart(composer4, 1046203288, str2);
            boolean changed3 = composer4.changed(instrumentDetailState);
            Object rememberedValue3 = composer4.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$36$lambda$35;
                        InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$36$lambda$35 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$36$lambda$35(InstrumentDetailState.this);
                        return Boolean.valueOf(InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$36$lambda$35);
                    }
                });
                composer4.updateRememberedValue(rememberedValue3);
            }
            State state2 = (State) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer4);
            final PullRefreshState m2656rememberPullRefreshStateUuyPYSY = PullRefreshStateKt.m2656rememberPullRefreshStateUuyPYSY(InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$37(state2), function0, 0.0f, 0.0f, composer, 0, 12);
            ComposerKt.sourceInformationMarkerStart(composer, 1046216477, str2);
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$39$lambda$38;
                        InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$39$lambda$38 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$39$lambda$38(PullRefreshState.this);
                        return Boolean.valueOf(InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$39$lambda$38);
                    }
                });
                composer.updateRememberedValue(rememberedValue4);
            }
            State state3 = (State) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localHapticFeedback);
            ComposerKt.sourceInformationMarkerEnd(composer);
            HapticFeedback hapticFeedback = (HapticFeedback) consume;
            Boolean valueOf = Boolean.valueOf(InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$40(state3));
            ComposerKt.sourceInformationMarkerStart(composer, 1046225009, str2);
            boolean changedInstance = composer.changedInstance(hapticFeedback) | composer.changed(state2) | composer.changedInstance(m2656rememberPullRefreshStateUuyPYSY);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                str4 = "CC(<get-current>):CompositionLocal.kt#9igjgp";
                obj = (Function2) new InstrumentDetailScreenKt$InstrumentDetailLayout$2$2$1$2$1(hapticFeedback, m2656rememberPullRefreshStateUuyPYSY, state3, state2, null);
                composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue5;
                str4 = "CC(<get-current>):CompositionLocal.kt#9igjgp";
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) obj, composer, (int) r2);
            Modifier pullRefresh$default = PullRefreshKt.pullRefresh$default(ColumnScope.weight$default(columnScopeInstance, PaddingKt.padding(Modifier.INSTANCE, innerPadding), 1.0f, false, 2, null), m2656rememberPullRefreshStateUuyPYSY, r2, 2, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
            String str22 = str3;
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str22);
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, r2));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, pullRefresh$default);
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
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            String str23 = str;
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, str23);
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1906683569, "C287@12956L691,301@13691L7:InstrumentDetailScreen.kt#auvev6");
            Modifier m1259height3ABfNKs = SizeKt.m1259height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8848constructorimpl(MathKt.roundToInt(m2656rememberPullRefreshStateUuyPYSY.getProgress() * 100)));
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(center, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str22);
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m1259height3ABfNKs);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl3, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 243703313, "C:InstrumentDetailScreen.kt#auvev6");
            if (InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$37(state2)) {
                composer.startReplaceGroup(243720610);
                ComposerKt.sourceInformation(composer, "296@13463L6,294@13296L303");
                str6 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                state = state2;
                str9 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                i2 = 2023513938;
                str10 = str22;
                str7 = "C101@5233L9:Row.kt#2w3rfo";
                i3 = 1341605231;
                str5 = str23;
                str8 = str4;
                ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 0.0f, 0.0f, 13, null), Color.m6103copywmQWz5c$default(MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12668getSecondary0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 0L, StrokeCap.INSTANCE.m6475getRoundKaPHkGw(), composer, 0, 12);
                composer2 = composer;
            } else {
                str5 = str23;
                str6 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                composer2 = composer;
                str7 = "C101@5233L9:Row.kt#2w3rfo";
                str8 = str4;
                state = state2;
                str9 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str10 = str22;
                i2 = 2023513938;
                i3 = 1341605231;
                composer2.startReplaceGroup(230548617);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer2, i2, str8);
            Object consume2 = composer2.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SmithersContext smithersContext = (SmithersContext) consume2;
            if (instrumentDetailState instanceof InstrumentDetailState.InstrumentContentState) {
                composer2.startReplaceGroup(-1905898650);
                ComposerKt.sourceInformation(composer2, "304@13866L7,310@14204L19642,305@13902L19944");
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composer2, i2, str8);
                Object consume3 = composer2.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                final Context context = (Context) consume3;
                Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(ColumnScope.weight$default(columnScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composer2, 1739646935, str2);
                boolean changed4 = composer2.changed(state) | composer2.changedInstance(instrumentDetailState) | composer2.changed(function1) | composer2.changed(function12) | composer2.changedInstance(context) | composer2.changed(function13) | composer2.changed(function14);
                Object rememberedValue6 = composer2.rememberedValue();
                if (changed4 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    str17 = str2;
                    str18 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                    str19 = str5;
                    str20 = str8;
                    str21 = str6;
                    obj3 = new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            Unit InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55;
                            InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55(InstrumentDetailState.this, state, function1, function12, context, function13, function14, (LazyListScope) obj4);
                            return InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55;
                        }
                    };
                    composer2.updateRememberedValue(obj3);
                } else {
                    str21 = str6;
                    str20 = str8;
                    str18 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                    obj3 = rememberedValue6;
                    str19 = str5;
                    str17 = str2;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                instrumentDetailState2 = instrumentDetailState;
                str11 = str20;
                str12 = str17;
                str13 = str18;
                LazyDslKt.LazyColumn(m1223paddingVpY3zN4$default, null, null, false, null, centerHorizontally2, null, false, null, (Function1) obj3, composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 478);
                composer2.endReplaceGroup();
                str16 = str21;
                composer3 = composer2;
                str14 = str19;
                str15 = str10;
                i5 = 0;
                i4 = 1;
                buttonsSection = null;
            } else {
                str11 = str8;
                instrumentDetailState2 = instrumentDetailState;
                str12 = str2;
                str13 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                String str24 = str5;
                int i8 = i3;
                if (!Intrinsics.areEqual(instrumentDetailState2, InstrumentDetailState.Loading.INSTANCE)) {
                    String str25 = str6;
                    Composer composer5 = composer2;
                    str14 = str24;
                    String str26 = str10;
                    i4 = 1;
                    buttonsSection = null;
                    if (!Intrinsics.areEqual(instrumentDetailState2, InstrumentDetailState.Error.INSTANCE)) {
                        composer5.startReplaceGroup(1739633049);
                        composer5.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer5.startReplaceGroup(1740268155);
                    ComposerKt.sourceInformation(composer5, "587@34207L766");
                    Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical center2 = Arrangement.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer5, i8, str13);
                    MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(center2, Alignment.INSTANCE.getStart(), composer5, 6);
                    str15 = str26;
                    ComposerKt.sourceInformationMarkerStart(composer5, -1159599143, str15);
                    i5 = 0;
                    int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composer5.getCurrentCompositionLocalMap();
                    Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer5, fillMaxSize$default);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    str16 = str25;
                    ComposerKt.sourceInformationMarkerStart(composer5, -553112988, str16);
                    if (!(composer5.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer5.startReusableNode();
                    if (composer5.getInserting()) {
                        composer5.createNode(constructor4);
                    } else {
                        composer5.useNode();
                    }
                    Composer m5397constructorimpl4 = Updater.m5397constructorimpl(composer5);
                    Updater.m5404setimpl(m5397constructorimpl4, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl4.getInserting() || !Intrinsics.areEqual(m5397constructorimpl4.rememberedValue(), Integer.valueOf(hashCode4))) {
                        m5397constructorimpl4.updateRememberedValue(Integer.valueOf(hashCode4));
                        m5397constructorimpl4.apply(Integer.valueOf(hashCode4), setCompositeKeyHash4);
                    }
                    Updater.m5404setimpl(m5397constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    i6 = 2093002350;
                    ComposerKt.sourceInformationMarkerStart(composer5, 2093002350, str14);
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer5, -65812982, "C588@34321L626:InstrumentDetailScreen.kt#auvev6");
                    EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]), function0, 1, null), modifier.then(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM())), 0, composer5, EmptyStateData.Error.$stable, 4);
                    composer3 = composer5;
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    String str27 = str12;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1046964945, str27);
                    changed = composer3.changed(instrumentDetailState2);
                    rememberedValue = composer3.rememberedValue();
                    if (!changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                SectionInstrumentDetail.ButtonsSection InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$61$lambda$60;
                                InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$61$lambda$60 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$61$lambda$60(InstrumentDetailState.this);
                                return InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$61$lambda$60;
                            }
                        });
                        composer3.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$62 = InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$62((State) rememberedValue);
                    if (InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$62 != null || InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$62.getButtons().isEmpty()) {
                        InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$62 = buttonsSection;
                    }
                    if (InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$62 != null) {
                        composer3.startReplaceGroup(-1903207118);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-1903207117);
                        ComposerKt.sourceInformation(composer3, "*609@35460L8816");
                        Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i4, buttonsSection);
                        Alignment.Horizontal centerHorizontally3 = Alignment.INSTANCE.getCenterHorizontally();
                        Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, str13);
                        MeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, centerHorizontally3, composer3, 48);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str15);
                        int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, i5));
                        CompositionLocalMap currentCompositionLocalMap5 = composer3.getCurrentCompositionLocalMap();
                        Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer3, fillMaxWidth$default);
                        Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str16);
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor5);
                        } else {
                            composer3.useNode();
                        }
                        Composer m5397constructorimpl5 = Updater.m5397constructorimpl(composer3);
                        Updater.m5404setimpl(m5397constructorimpl5, columnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m5397constructorimpl5.getInserting() || !Intrinsics.areEqual(m5397constructorimpl5.rememberedValue(), Integer.valueOf(hashCode5))) {
                            m5397constructorimpl5.updateRememberedValue(Integer.valueOf(hashCode5));
                            m5397constructorimpl5.apply(Integer.valueOf(hashCode5), setCompositeKeyHash5);
                        }
                        Updater.m5404setimpl(m5397constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, i6, str14);
                        ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -667812830, "C614@35765L7,615@35797L8457:InstrumentDetailScreen.kt#auvev6");
                        ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composer3, 2023513938, str11);
                        Object consume4 = composer3.consume(localContext2);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        final Context context2 = (Context) consume4;
                        Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i4, buttonsSection);
                        Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, str9);
                        MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getTop(), composer3, i5);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str15);
                        int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, i5));
                        CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
                        Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer3, fillMaxWidth$default2);
                        Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str16);
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor6);
                        } else {
                            composer3.useNode();
                        }
                        Composer m5397constructorimpl6 = Updater.m5397constructorimpl(composer3);
                        Updater.m5404setimpl(m5397constructorimpl6, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m5397constructorimpl6.getInserting() || !Intrinsics.areEqual(m5397constructorimpl6.rememberedValue(), Integer.valueOf(hashCode6))) {
                            m5397constructorimpl6.updateRememberedValue(Integer.valueOf(hashCode6));
                            m5397constructorimpl6.apply(Integer.valueOf(hashCode6), setCompositeKeyHash6);
                        }
                        Updater.m5404setimpl(m5397constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, str7);
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -2063503828, "C732@43958L6,729@43781L447:InstrumentDetailScreen.kt#auvev6");
                        composer3.startReplaceGroup(-1452037477);
                        ComposerKt.sourceInformation(composer3, "*620@36120L7601");
                        Set<SectionInstrumentDetail.Performance.Button> buttons = InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$62.getButtons();
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(buttons, 10));
                        for (final SectionInstrumentDetail.Performance.Button button : buttons) {
                            ComposerKt.sourceInformationMarkerStart(composer3, 708871689, str27);
                            boolean changedInstance2 = composer3.changedInstance(button) | composer3.changed(function13) | composer3.changedInstance(context2);
                            Object rememberedValue7 = composer3.rememberedValue();
                            if (changedInstance2 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue7 = new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$66$lambda$65$lambda$64;
                                        InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$66$lambda$65$lambda$64 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$66$lambda$65$lambda$64(SectionInstrumentDetail.Performance.Button.this, function13, context2);
                                        return InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$66$lambda$65$lambda$64;
                                    }
                                };
                                composer3.updateRememberedValue(rememberedValue7);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            arrayList.add(StickyDetailButtonKt.toButtonSimpleModel(button, (Function0) rememberedValue7));
                        }
                        composer3.endReplaceGroup();
                        Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer3, MoneyfarmTheme.$stable).getSpace().getSecondary().m12634getRegular0d7_KjU(), null, 2, null);
                        ButtonSimpleModel[] buttonSimpleModelArr = (ButtonSimpleModel[]) arrayList.toArray(new ButtonSimpleModel[i5]);
                        ButtonSimpleModel[] buttonSimpleModelArr2 = (ButtonSimpleModel[]) Arrays.copyOf(buttonSimpleModelArr, buttonSimpleModelArr.length);
                        Iterator<T> it = InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$62.getButtons().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = buttonsSection;
                                break;
                            }
                            obj2 = it.next();
                            String message = ((SectionInstrumentDetail.Performance.Button) obj2).getMessage();
                            if (message != null && ((StringsKt.isBlank(message) ? 1 : 0) ^ i4) == i4) {
                                break;
                            }
                        }
                        SectionInstrumentDetail.Performance.Button button2 = (SectionInstrumentDetail.Performance.Button) obj2;
                        if (button2 == null || (infoMessage = button2.getMessage()) == null) {
                            infoMessage = InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$62.getInfoMessage();
                        }
                        StickyButtonKt.StickyButton(buttonSimpleModelArr2, m646backgroundbw27NRU$default, null, infoMessage, composer3, 0, 4);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Unit unit3 = Unit.INSTANCE;
                        composer3.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.startReplaceGroup(1740258776);
                    ComposerKt.sourceInformation(composer2, "583@33931L219");
                    i4 = 1;
                    buttonsSection = null;
                    Modifier fillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical center3 = Arrangement.INSTANCE.getCenter();
                    Alignment.Horizontal centerHorizontally4 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composer2, i8, str13);
                    MeasurePolicy columnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(center3, centerHorizontally4, composer2, 54);
                    String str28 = str10;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str28);
                    int hashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
                    Modifier materializeModifier7 = ComposedModifierKt.materializeModifier(composer2, fillMaxSize$default2);
                    Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                    String str29 = str6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str29);
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor7);
                    } else {
                        composer2.useNode();
                    }
                    Composer m5397constructorimpl7 = Updater.m5397constructorimpl(composer2);
                    Updater.m5404setimpl(m5397constructorimpl7, columnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl7.getInserting() || !Intrinsics.areEqual(m5397constructorimpl7.rememberedValue(), Integer.valueOf(hashCode7))) {
                        m5397constructorimpl7.updateRememberedValue(Integer.valueOf(hashCode7));
                        m5397constructorimpl7.apply(Integer.valueOf(hashCode7), setCompositeKeyHash7);
                    }
                    Updater.m5404setimpl(m5397constructorimpl7, materializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, str24);
                    ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 960756386, "C584@34097L27:InstrumentDetailScreen.kt#auvev6");
                    composer3 = composer2;
                    str14 = str24;
                    ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composer3, 0, 31);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                    str16 = str29;
                    str15 = str28;
                    i5 = 0;
                }
            }
            i6 = 2093002350;
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            String str272 = str12;
            ComposerKt.sourceInformationMarkerStart(composer3, 1046964945, str272);
            changed = composer3.changed(instrumentDetailState2);
            rememberedValue = composer3.rememberedValue();
            if (!changed) {
            }
            rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    SectionInstrumentDetail.ButtonsSection InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$61$lambda$60;
                    InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$61$lambda$60 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$61$lambda$60(InstrumentDetailState.this);
                    return InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$61$lambda$60;
                }
            });
            composer3.updateRememberedValue(rememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$62 = InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$62((State) rememberedValue);
            if (InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$62 != null) {
            }
            InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$62 = buttonsSection;
            if (InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$62 != null) {
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SectionInstrumentDetail.Alert InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$32$lambda$31(InstrumentDetailState instrumentDetailState) {
        List<SectionInstrumentDetail> items;
        Object obj = null;
        InstrumentDetailState.InstrumentContentState instrumentContentState = instrumentDetailState instanceof InstrumentDetailState.InstrumentContentState ? (InstrumentDetailState.InstrumentContentState) instrumentDetailState : null;
        if (instrumentContentState == null || (items = instrumentContentState.getItems()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : items) {
            if (obj2 instanceof SectionInstrumentDetail.Alert) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((SectionInstrumentDetail.Alert) next).isSticky()) {
                obj = next;
                break;
            }
        }
        return (SectionInstrumentDetail.Alert) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$36$lambda$35(InstrumentDetailState instrumentDetailState) {
        InstrumentDetailState.InstrumentContentState instrumentContentState = instrumentDetailState instanceof InstrumentDetailState.InstrumentContentState ? (InstrumentDetailState.InstrumentContentState) instrumentDetailState : null;
        return instrumentContentState != null && instrumentContentState.isRefreshing();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$39$lambda$38(PullRefreshState pullRefreshState) {
        return pullRefreshState.getProgress() > 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55(InstrumentDetailState instrumentDetailState, State state, final Function1 function1, final Function1 function12, final Context context, final Function1 function13, final Function1 function14, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (!InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$37(state)) {
            final List<SectionInstrumentDetail> items = ((InstrumentDetailState.InstrumentContentState) instrumentDetailState).getItems();
            final InstrumentDetailScreenKt$InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55$$inlined$items$default$1 instrumentDetailScreenKt$InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(SectionInstrumentDetail sectionInstrumentDetail) {
                    return null;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke((SectionInstrumentDetail) obj);
                }
            };
            LazyColumn.items(items.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55$$inlined$items$default$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i) {
                    return Function1.this.invoke(items.get(i));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55$$inlined$items$default$4
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                    int i3;
                    Modifier sectionPadding;
                    Modifier sectionPadding2;
                    Modifier sectionPadding3;
                    Modifier sectionPadding4;
                    Modifier sectionPadding5;
                    Modifier sectionPadding6;
                    Modifier sectionPadding7;
                    Modifier sectionPadding8;
                    Modifier sectionPadding9;
                    Modifier sectionPadding10;
                    Modifier sectionPadding11;
                    SectionModel.Text InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55$lambda$54$lambda$49;
                    Modifier sectionPadding12;
                    Modifier sectionPadding13;
                    Modifier sectionPadding14;
                    List<InfoBoxItemModel> emptyList;
                    Modifier sectionPadding15;
                    SectionModel.Segmented InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55$lambda$54$lambda$47;
                    Modifier sectionPadding16;
                    String str;
                    Modifier sectionPadding17;
                    Modifier sectionPadding18;
                    Modifier sectionPadding19;
                    Composer composer2 = composer;
                    ComposerKt.sourceInformation(composer2, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                    if ((i2 & 6) == 0) {
                        i3 = i2 | (composer2.changed(lazyItemScope) ? 4 : 2);
                    } else {
                        i3 = i2;
                    }
                    if ((i2 & 48) == 0) {
                        i3 |= composer2.changed(i) ? 32 : 16;
                    }
                    if (!composer2.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                    }
                    final SectionInstrumentDetail sectionInstrumentDetail = (SectionInstrumentDetail) items.get(i);
                    composer2.startReplaceGroup(593431721);
                    ComposerKt.sourceInformation(composer2, "CN(it):InstrumentDetailScreen.kt#auvev6");
                    if (sectionInstrumentDetail instanceof SectionInstrumentDetail.Header) {
                        composer2.startReplaceGroup(592953948);
                        ComposerKt.sourceInformation(composer2, "314@14463L552");
                        SectionInstrumentDetail.Header header = (SectionInstrumentDetail.Header) sectionInstrumentDetail;
                        String title = header.getTitle();
                        if (title == null) {
                            title = "";
                        }
                        String isin = header.getIsin();
                        str = isin != null ? isin : "";
                        TradingInstrumentHeaderKt.TradingInstrumentHeader(title, str, header.getLogoUrl(), header.getSector(), header.getPlaceholderRes(), header.getTextToCopy(), null, null, null, composer, 0, CaptureActivity.RESULT_EXIT_USER_FLOW);
                        composer2 = composer;
                        composer2.endReplaceGroup();
                        Unit unit = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.PerformanceChart) {
                        composer2.startReplaceGroup(593647976);
                        ComposerKt.sourceInformation(composer2, "");
                        SectionInstrumentDetail.PerformanceChart performanceChart = (SectionInstrumentDetail.PerformanceChart) sectionInstrumentDetail;
                        HistoriesUIModel historyUiModel = performanceChart.getHistoryUiModel();
                        if (historyUiModel instanceof HistoriesUIModel.Histories) {
                            composer2.startReplaceGroup(593792343);
                            ComposerKt.sourceInformation(composer2, "336@16371L170,325@15275L1613");
                            sectionPadding19 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                            List<HistoryMarketPriceEntity> series = ((HistoriesUIModel.Histories) performanceChart.getHistoryUiModel()).getSeries();
                            List<String> legendPoints = performanceChart.getLegendPoints();
                            List<TimeFrame> timeFrameOptions = performanceChart.getTimeFrameOptions();
                            BigDecimal previousPrice = performanceChart.getPreviousPrice();
                            TimeFrame timeFrameSelected = performanceChart.getTimeFrameSelected();
                            PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener = performanceChart.getOnPerformanceLinearChartListener();
                            boolean marketIsOpen = performanceChart.getMarketIsOpen();
                            HistoryMarketPriceEntity marketPrice = performanceChart.getMarketPrice();
                            boolean infoIconIsVisible = performanceChart.getInfoIconIsVisible();
                            boolean animateLine = performanceChart.getAnimateLine();
                            Float limitChartPrice = performanceChart.getLimitChartPrice();
                            Function1 function15 = function1;
                            ComposerKt.sourceInformationMarkerStart(composer2, -673548440, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
                            boolean changed = composer2.changed(function12);
                            Object rememberedValue = composer2.rememberedValue();
                            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                final Function1 function16 = function12;
                                rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$InstrumentDetailLayout$2$2$1$3$2$1$1$1$1
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        invoke2();
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        function16.invoke(BottomSheetAction.OnDataSource.INSTANCE);
                                    }
                                };
                                composer2.updateRememberedValue(rememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            PerformanceLinearChartKt.PerformanceLinearChartView(sectionPadding19, onPerformanceLinearChartListener, limitChartPrice, timeFrameSelected, previousPrice, marketPrice, series, legendPoints, timeFrameOptions, infoIconIsVisible, animateLine, marketIsOpen, function15, (Function0) rememberedValue, composer2, 0, 0, 0);
                            composer2 = composer2;
                            composer2.endReplaceGroup();
                            Unit unit2 = Unit.INSTANCE;
                        } else if (historyUiModel instanceof HistoriesUIModel.Failure) {
                            composer2.startReplaceGroup(-673528716);
                            composer2.endReplaceGroup();
                            MfAlertUtils.INSTANCE.showError(context, ((HistoriesUIModel.Failure) performanceChart.getHistoryUiModel()).getError());
                        } else {
                            if (!Intrinsics.areEqual(historyUiModel, HistoriesUIModel.Loading.INSTANCE)) {
                                composer2.startReplaceGroup(-673585222);
                                composer2.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composer2.startReplaceGroup(-673519428);
                            ComposerKt.sourceInformation(composer2, "349@17282L30");
                            PerformanceLinearChartKt.SkeletonPerformanceChartView(null, composer2, 0, 1);
                            composer2.endReplaceGroup();
                            Unit unit3 = Unit.INSTANCE;
                        }
                        composer2.endReplaceGroup();
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.Alert) {
                        composer2.startReplaceGroup(-673512455);
                        ComposerKt.sourceInformation(composer2, "");
                        SectionInstrumentDetail.Alert alert = (SectionInstrumentDetail.Alert) sectionInstrumentDetail;
                        if (!alert.isSticky()) {
                            composer2.startReplaceGroup(595972480);
                            ComposerKt.sourceInformation(composer2, "354@17563L228");
                            sectionPadding18 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                            NotificationViewAtomKt.NotificationViewAtom(alert, sectionPadding18, composer2, 0, 0);
                        } else {
                            composer2.startReplaceGroup(578588548);
                        }
                        composer2.endReplaceGroup();
                        composer2.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.ActiveRecurringPlan) {
                        composer2.startReplaceGroup(-673497487);
                        ComposerKt.sourceInformation(composer2, "365@18312L714,360@17933L1139");
                        SectionInstrumentDetail.ActiveRecurringPlan activeRecurringPlan = (SectionInstrumentDetail.ActiveRecurringPlan) sectionInstrumentDetail;
                        double m18941getTotalCostimpl = SectionInstrumentDetail.ActiveRecurringPlan.m18941getTotalCostimpl(activeRecurringPlan.m18944unboximpl());
                        Date m18940getNextExecutionDateimpl = SectionInstrumentDetail.ActiveRecurringPlan.m18940getNextExecutionDateimpl(activeRecurringPlan.m18944unboximpl());
                        sectionPadding17 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer2, -673485784, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
                        boolean changed2 = composer2.changed(function13) | composer2.changedInstance(sectionInstrumentDetail);
                        Object rememberedValue2 = composer2.rememberedValue();
                        if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            final Function1 function17 = function13;
                            rememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$InstrumentDetailLayout$2$2$1$3$2$1$1$2$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    function17.invoke(new InstrumentDetailScreenAction.Navigate(new AppRoute.RouteToRecurringOrderDetails(((SectionInstrumentDetail.ActiveRecurringPlan) sectionInstrumentDetail).m18944unboximpl().getPortfolioId(), ((SectionInstrumentDetail.ActiveRecurringPlan) sectionInstrumentDetail).m18944unboximpl().getInstrument().getId())));
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        InstrumentActiveRecurringOrderCardKt.InstrumentActiveRecurringOrderCard(m18941getTotalCostimpl, m18940getNextExecutionDateimpl, ClickableKt.m687clickableoSLSa3U$default(sectionPadding17, false, null, null, null, (Function0) rememberedValue2, 15, null), composer2, 0, 0);
                        composer2.endReplaceGroup();
                        Unit unit5 = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.PotentialRecurringPlan) {
                        composer2.startReplaceGroup(-673457181);
                        ComposerKt.sourceInformation(composer2, "380@19436L1518,377@19171L1829");
                        sectionPadding16 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                        String projectionValue = ((SectionInstrumentDetail.PotentialRecurringPlan) sectionInstrumentDetail).getProjectionValue();
                        str = projectionValue != null ? projectionValue : "";
                        ComposerKt.sourceInformationMarkerStart(composer2, -673449012, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
                        boolean changed3 = composer2.changed(function13) | composer2.changedInstance(sectionInstrumentDetail);
                        Object rememberedValue3 = composer2.rememberedValue();
                        if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            final Function1 function18 = function13;
                            rememberedValue3 = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$InstrumentDetailLayout$2$2$1$3$2$1$1$3$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    function18.invoke(new InstrumentDetailScreenAction.NavigateCompose(new InstrumentDetailRoute.PotentialOfPacScreen(((SectionInstrumentDetail.PotentialRecurringPlan) sectionInstrumentDetail).getPortfolioProductId(), ((SectionInstrumentDetail.PotentialRecurringPlan) sectionInstrumentDetail).getPortfolioId(), ((SectionInstrumentDetail.PotentialRecurringPlan) sectionInstrumentDetail).getPortfolioName(), ((SectionInstrumentDetail.PotentialRecurringPlan) sectionInstrumentDetail).getInstrumentId(), ((SectionInstrumentDetail.PotentialRecurringPlan) sectionInstrumentDetail).getHeader().getTitle(), ((SectionInstrumentDetail.PotentialRecurringPlan) sectionInstrumentDetail).getHeader().getSector(), ((SectionInstrumentDetail.PotentialRecurringPlan) sectionInstrumentDetail).getHeader().getIsin(), ((SectionInstrumentDetail.PotentialRecurringPlan) sectionInstrumentDetail).getHeader().getLogoUrl(), ((SectionInstrumentDetail.PotentialRecurringPlan) sectionInstrumentDetail).getHeader().getPlaceholderRes(), ((SectionInstrumentDetail.PotentialRecurringPlan) sectionInstrumentDetail).getHeader().getTextToCopy())));
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        PotentialOfPacAtomKt.PotentialOfPacAtom(sectionPadding16, str, (Function0) rememberedValue3, composer, 0, 0);
                        composer2 = composer;
                        composer2.endReplaceGroup();
                        Unit unit6 = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.YourInvestment) {
                        composer2.startReplaceGroup(599576137);
                        ComposerKt.sourceInformation(composer2, "");
                        SectionInstrumentDetail.YourInvestment yourInvestment = (SectionInstrumentDetail.YourInvestment) sectionInstrumentDetail;
                        if (yourInvestment.getSegmentedInformationModel().size() > 1) {
                            composer2.startReplaceGroup(599648119);
                            ComposerKt.sourceInformation(composer2, "402@21258L843,413@22154L246");
                            ComposerKt.sourceInformationMarkerStart(composer2, -673391383, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
                            Object rememberedValue4 = composer2.rememberedValue();
                            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue4 = SnapshotStateKt.derivedStateOf(new Function0<SectionModel.Segmented>() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$InstrumentDetailLayout$2$2$1$3$2$1$1$section$2$1
                                    /* JADX WARN: Can't rename method to resolve collision */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final SectionModel.Segmented invoke() {
                                        return new SectionModel.Segmented(new SectionModel.Title(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15515getPortfolioAssetsInstrumentYourInvestmentJxLJQgU(), new MfSParam[0]), null, 2, null), ((SectionInstrumentDetail.YourInvestment) SectionInstrumentDetail.this).getSegmentedInformationModel(), false, 0, 8, null);
                                    }
                                });
                                composer2.updateRememberedValue(rememberedValue4);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            sectionPadding15 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                            InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55$lambda$54$lambda$47 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55$lambda$54$lambda$47((State) rememberedValue4);
                            InformationBoxSectionComponentKt.InformationSection(InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55$lambda$54$lambda$47, sectionPadding15, composer2, 0, 0);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(600886476);
                            ComposerKt.sourceInformation(composer2, "418@22510L560");
                            sectionPadding14 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                            String m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15515getPortfolioAssetsInstrumentYourInvestmentJxLJQgU(), new MfSParam[0]);
                            SegmentedInformationModel segmentedInformationModel = (SegmentedInformationModel) CollectionsKt.firstOrNull((List) yourInvestment.getSegmentedInformationModel());
                            if (segmentedInformationModel == null || (emptyList = segmentedInformationModel.getValues()) == null) {
                                emptyList = CollectionsKt.emptyList();
                            }
                            InstrumentDetailScreenKt.CreateBox(sectionPadding14, false, m4toTextrcJrKQc, emptyList, composer2, 48, 0);
                            composer2.endReplaceGroup();
                        }
                        composer2.endReplaceGroup();
                        Unit unit7 = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.Overview) {
                        composer2.startReplaceGroup(-673328122);
                        ComposerKt.sourceInformation(composer2, "428@23251L328");
                        sectionPadding13 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                        InstrumentDetailScreenKt.CreateBox(sectionPadding13, false, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15232getPortfolioAssetsInstrumentOverviewJxLJQgU(), new MfSParam[0]), ((SectionInstrumentDetail.Overview) sectionInstrumentDetail).getList(), composer2, 0, 2);
                        composer2.endReplaceGroup();
                        Unit unit8 = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.Details) {
                        composer2.startReplaceGroup(-673314941);
                        ComposerKt.sourceInformation(composer2, "434@23663L325");
                        sectionPadding12 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                        InstrumentDetailScreenKt.CreateBox(sectionPadding12, false, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15269getPortfolioAssetsInstrumentStatsJxLJQgU(), new MfSParam[0]), ((SectionInstrumentDetail.Details) sectionInstrumentDetail).getList(), composer2, 0, 2);
                        composer2.endReplaceGroup();
                        Unit unit9 = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.About) {
                        composer2.startReplaceGroup(602503002);
                        ComposerKt.sourceInformation(composer2, "441@24135L768,452@24952L234");
                        ComposerKt.sourceInformationMarkerStart(composer2, -673299394, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
                        boolean changed4 = composer2.changed((SectionInstrumentDetail.About) sectionInstrumentDetail);
                        Object rememberedValue5 = composer2.rememberedValue();
                        if (changed4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue5 = SnapshotStateKt.derivedStateOf(new Function0<SectionModel.Text>() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$InstrumentDetailLayout$2$2$1$3$2$1$1$section$5$1
                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // kotlin.jvm.functions.Function0
                                public final SectionModel.Text invoke() {
                                    return new SectionModel.Text(new SectionModel.Title(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14973getPortfolioAssetsInstrumentAboutJxLJQgU(), new MfSParam[0]), null, 2, null), ((SectionInstrumentDetail.About) SectionInstrumentDetail.this).getAbout(), 5);
                                }
                            });
                            composer2.updateRememberedValue(rememberedValue5);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        sectionPadding11 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                        InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55$lambda$54$lambda$49 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55$lambda$54$lambda$49((State) rememberedValue5);
                        InformationBoxSectionComponentKt.InformationSection(InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55$lambda$54$lambda$49, sectionPadding11, composer2, 0, 0);
                        composer2.endReplaceGroup();
                        Unit unit10 = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.SSRI) {
                        composer2.startReplaceGroup(603727223);
                        ComposerKt.sourceInformation(composer2, "466@25910L234");
                        SectionModel.Text text = new SectionModel.Text(new SectionModel.Title(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15256getPortfolioAssetsInstrumentRiskJxLJQgU(), new MfSParam[0]), null, 2, null), String.valueOf(((SectionInstrumentDetail.SSRI) sectionInstrumentDetail).getProgress()), 5);
                        sectionPadding10 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                        InformationBoxSectionComponentKt.InformationSection(text, sectionPadding10, composer2, 0, 0);
                        composer2.endReplaceGroup();
                        Unit unit11 = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.Fees) {
                        composer2.startReplaceGroup(604684627);
                        ComposerKt.sourceInformation(composer2, "477@26675L477,473@26321L1009");
                        sectionPadding9 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                        HugeIcons icon = HugeIcons.INSTANCE.getIcon("information-circle");
                        ComposerKt.sourceInformationMarkerStart(composer2, -673218405, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
                        boolean changed5 = composer2.changed(function13) | composer2.changedInstance(sectionInstrumentDetail);
                        Object rememberedValue6 = composer2.rememberedValue();
                        if (changed5 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            final Function1 function19 = function13;
                            rememberedValue6 = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$InstrumentDetailLayout$2$2$1$3$2$1$1$4$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    function19.invoke(new InstrumentDetailScreenAction.ShowFeesBottomSheet(((SectionInstrumentDetail.Fees) sectionInstrumentDetail).getBottomSheetData()));
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ActionCardKt.ActionCard(sectionPadding9, new ActionCardInteraction.Icon(icon, null, (Function0) rememberedValue6, 2, null), null, null, ((SectionInstrumentDetail.Fees) sectionInstrumentDetail).getLabel(), null, null, null, null, composer2, 0, 492);
                        composer2 = composer2;
                        composer2.endReplaceGroup();
                        Unit unit12 = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.CertificateFeatures) {
                        composer2.startReplaceGroup(605854629);
                        ComposerKt.sourceInformation(composer2, "489@27472L415");
                        String m4toTextrcJrKQc2 = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15073getPortfolioAssetsInstrumentCertificateSelectorFeaturesJxLJQgU(), new MfSParam[0]);
                        List<InfoBoxItemModel> list = ((SectionInstrumentDetail.CertificateFeatures) sectionInstrumentDetail).getList();
                        sectionPadding8 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                        InstrumentDetailScreenKt.CreateBox(sectionPadding8, false, m4toTextrcJrKQc2, list, composer2, 48, 0);
                        composer2.endReplaceGroup();
                        Unit unit13 = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.CertificateInfo) {
                        composer2.startReplaceGroup(606357449);
                        ComposerKt.sourceInformation(composer2, "496@27979L411");
                        String m4toTextrcJrKQc3 = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15074getPortfolioAssetsInstrumentCertificateSelectorInfoJxLJQgU(), new MfSParam[0]);
                        List<InfoBoxItemModel> list2 = ((SectionInstrumentDetail.CertificateInfo) sectionInstrumentDetail).getList();
                        sectionPadding7 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                        InstrumentDetailScreenKt.CreateBox(sectionPadding7, false, m4toTextrcJrKQc3, list2, composer2, 48, 0);
                        composer2.endReplaceGroup();
                        Unit unit14 = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.CertificateStats) {
                        composer2.startReplaceGroup(606857448);
                        ComposerKt.sourceInformation(composer2, "503@28483L412");
                        String m4toTextrcJrKQc4 = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15075getPortfolioAssetsInstrumentCertificateSelectorStatsJxLJQgU(), new MfSParam[0]);
                        List<InfoBoxItemModel> list3 = ((SectionInstrumentDetail.CertificateStats) sectionInstrumentDetail).getList();
                        sectionPadding6 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                        InstrumentDetailScreenKt.CreateBox(sectionPadding6, false, m4toTextrcJrKQc4, list3, composer2, 48, 0);
                        composer2.endReplaceGroup();
                        Unit unit15 = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.CertificateCosts) {
                        composer2.startReplaceGroup(607356300);
                        ComposerKt.sourceInformation(composer2, "510@28988L344");
                        String m4toTextrcJrKQc5 = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15072getPortfolioAssetsInstrumentCertificateSelectorCostsJxLJQgU(), new MfSParam[0]);
                        List<InfoBoxItemModel> list4 = ((SectionInstrumentDetail.CertificateCosts) sectionInstrumentDetail).getList();
                        sectionPadding5 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                        InstrumentDetailScreenKt.CreateBox(sectionPadding5, false, m4toTextrcJrKQc5, list4, composer2, 0, 2);
                        composer2.endReplaceGroup();
                        Unit unit16 = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.CorporateActionsCalendar) {
                        composer2.startReplaceGroup(607819595);
                        ComposerKt.sourceInformation(composer2, "519@29679L757,516@29433L1049");
                        List<CorporateActionEntity> items2 = ((SectionInstrumentDetail.CorporateActionsCalendar) sectionInstrumentDetail).getItems();
                        sectionPadding4 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer2, -673121997, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
                        boolean changed6 = composer2.changed(function13) | composer2.changedInstance(sectionInstrumentDetail);
                        Object rememberedValue7 = composer2.rememberedValue();
                        if (changed6 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            final Function1 function110 = function13;
                            rememberedValue7 = (Function1) new Function1<CorporateActionEntity, Unit>() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$InstrumentDetailLayout$2$2$1$3$2$1$1$5$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(CorporateActionEntity corporateActionEntity) {
                                    invoke2(corporateActionEntity);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(CorporateActionEntity it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    function110.invoke(new InstrumentDetailScreenAction.Navigate(new AppRoute.RouteToInstrumentCorporateActionsDetails(((SectionInstrumentDetail.CorporateActionsCalendar) sectionInstrumentDetail).getStockDetailUIModel().getId(), it.getId(), ((SectionInstrumentDetail.CorporateActionsCalendar) sectionInstrumentDetail).getPortfolioId())));
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue7);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        CorporateActionsCalendarKt.CorporateActionsCalendar(items2, (Function1) rememberedValue7, sectionPadding4, composer, 0, 0);
                        composer2 = composer;
                        composer2.endReplaceGroup();
                        Unit unit17 = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.Kiid) {
                        composer2.startReplaceGroup(608940927);
                        ComposerKt.sourceInformation(composer2, "537@30962L438,533@30613L965");
                        sectionPadding3 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                        HugeIcons icon2 = HugeIcons.INSTANCE.getIcon("link-square-02");
                        ComposerKt.sourceInformationMarkerStart(composer2, -673081260, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
                        boolean changedInstance = composer2.changedInstance(context) | composer2.changedInstance(sectionInstrumentDetail);
                        Object rememberedValue8 = composer2.rememberedValue();
                        if (changedInstance || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            final Context context2 = context;
                            rememberedValue8 = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$InstrumentDetailLayout$2$2$1$3$2$1$1$6$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    CommonUtils.INSTANCE.startActivityURL(context2, ((SectionInstrumentDetail.Kiid) sectionInstrumentDetail).getDocumentUrl(), true);
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue8);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ActionCardKt.ActionCard(sectionPadding3, new ActionCardInteraction.Icon(icon2, null, (Function0) rememberedValue8, 2, null), null, null, ((SectionInstrumentDetail.Kiid) sectionInstrumentDetail).getLabel(), null, null, null, null, composer2, 0, 492);
                        composer2 = composer2;
                        composer2.endReplaceGroup();
                        Unit unit18 = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.CertificateProductBrochure) {
                        composer2.startReplaceGroup(610091089);
                        ComposerKt.sourceInformation(composer2, "552@31975L414,559@32464L7,550@31777L819");
                        sectionPadding2 = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer2, -673048868, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
                        boolean changedInstance2 = composer2.changedInstance(context) | composer2.changedInstance(sectionInstrumentDetail);
                        Object rememberedValue9 = composer2.rememberedValue();
                        if (changedInstance2 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            final Context context3 = context;
                            rememberedValue9 = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$InstrumentDetailLayout$2$2$1$3$2$1$1$7$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    CommonUtils.INSTANCE.startActivityURL(context3, ((SectionInstrumentDetail.CertificateProductBrochure) sectionInstrumentDetail).getDocumentUrl(), true);
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue9);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ActionCardInteraction.Chevron chevron = new ActionCardInteraction.Chevron((Function0) rememberedValue9);
                        ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                        ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object consume = composer2.consume(localSmithers);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ActionCardKt.ActionCard(sectionPadding2, chevron, null, null, ((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14995getPortfolioAssetsInstrumentCertificateBrochureLabelJxLJQgU(), new MfSParam[0]), null, null, null, null, composer, 0, 492);
                        composer2 = composer;
                        composer2.endReplaceGroup();
                        Unit unit19 = Unit.INSTANCE;
                    } else if (sectionInstrumentDetail instanceof SectionInstrumentDetail.InstrumentContent) {
                        composer2.startReplaceGroup(611082221);
                        ComposerKt.sourceInformation(composer2, "");
                        SectionInstrumentDetail.InstrumentContent instrumentContent = (SectionInstrumentDetail.InstrumentContent) sectionInstrumentDetail;
                        if (!instrumentContent.getAvailableSelections().isEmpty()) {
                            composer2.startReplaceGroup(611173051);
                            ComposerKt.sourceInformation(composer2, "565@32886L353");
                            sectionPadding = InstrumentDetailScreenKt.sectionPadding(Modifier.INSTANCE);
                            InstrumentContentAtomKt.InstrumentContentAtom(sectionPadding, instrumentContent, function14, composer, 0, 0);
                            composer2 = composer;
                        } else {
                            composer2.startReplaceGroup(578588548);
                        }
                        composer2.endReplaceGroup();
                        composer2.endReplaceGroup();
                        Unit unit20 = Unit.INSTANCE;
                    } else {
                        if (!(sectionInstrumentDetail instanceof SectionInstrumentDetail.DataSource) && !(sectionInstrumentDetail instanceof SectionInstrumentDetail.Performance) && !(sectionInstrumentDetail instanceof SectionInstrumentDetail.ButtonsSection)) {
                            composer2.startReplaceGroup(-673593702);
                            composer2.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composer2.startReplaceGroup(611976757);
                        composer2.endReplaceGroup();
                        Unit unit21 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SectionInstrumentDetail.ButtonsSection InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$61$lambda$60(InstrumentDetailState instrumentDetailState) {
        List<SectionInstrumentDetail> items;
        InstrumentDetailState.InstrumentContentState instrumentContentState = instrumentDetailState instanceof InstrumentDetailState.InstrumentContentState ? (InstrumentDetailState.InstrumentContentState) instrumentDetailState : null;
        if (instrumentContentState == null || (items = instrumentContentState.getItems()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (obj instanceof SectionInstrumentDetail.ButtonsSection) {
                arrayList.add(obj);
            }
        }
        return (SectionInstrumentDetail.ButtonsSection) CollectionsKt.firstOrNull((List) arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$66$lambda$65$lambda$64(SectionInstrumentDetail.Performance.Button button, Function1 function1, Context context) {
        ProductIntroType productIntroType;
        if (button instanceof SectionInstrumentDetail.Performance.Button.SellGS) {
            SectionInstrumentDetail.Performance.Button.SellGS sellGS = (SectionInstrumentDetail.Performance.Button.SellGS) button;
            function1.invoke(new InstrumentDetailScreenAction.Navigate(new AppRoute.RouteToGsSell(sellGS.getPortfolioId(), sellGS.getInstrumentDetail())));
        } else if (button instanceof SectionInstrumentDetail.Performance.Button.CreateXOPortfolio) {
            SectionInstrumentDetail.Performance.Button.CreateXOPortfolio createXOPortfolio = (SectionInstrumentDetail.Performance.Button.CreateXOPortfolio) button;
            int i = WhenMappings.$EnumSwitchMapping$1[createXOPortfolio.getProduct().ordinal()];
            if (i == 1) {
                productIntroType = ProductIntroType.ISA_XO;
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                productIntroType = ProductIntroType.GIA_XO;
            }
            function1.invoke(new InstrumentDetailScreenAction.Navigate(new AppRoute.RouteToNewProductIntroPage(productIntroType, AppRoute.RouteToNewProductIntroPage.LaunchMode.SkipToName, createXOPortfolio.getInstrumentId(), Boolean.valueOf(createXOPortfolio.isRecurring()))));
        } else if (button instanceof SectionInstrumentDetail.Performance.Button.ResumeXOApplication) {
            function1.invoke(new InstrumentDetailScreenAction.Navigate(new AppRoute.RouteToWizardShareInvesting("?applicationId=" + ((SectionInstrumentDetail.Performance.Button.ResumeXOApplication) button).getApplicationId())));
        } else if (button instanceof SectionInstrumentDetail.Performance.Button.Buy) {
            SectionInstrumentDetail.Performance.Button.Buy buy = (SectionInstrumentDetail.Performance.Button.Buy) button;
            if (buy.getRecurringPlanAvailable()) {
                function1.invoke(new InstrumentDetailScreenAction.ShowFragment(InstrumentStartTradingSheetFragment.INSTANCE.newInstance(buy.getPortfolioProductId(), buy.getPortfolioId(), buy.getPortfolioName(), buy.getPortfolioBasedStock())));
            } else {
                Trackers.INSTANCE.trackEvent(new TrackableEvent.ShareInvestingInitiateBuy());
                function1.invoke(new InstrumentDetailScreenAction.LaunchActivity(InstrumentTradingActivity.Companion.getIntent$default(InstrumentTradingActivity.INSTANCE, context, buy.getPortfolioProductId(), buy.getPortfolioId(), buy.getPortfolioName(), buy.getPortfolioBasedStock(), InstrumentTradingFlowTypeUI.Buy, null, null, null, null, null, 1984, null)));
            }
        } else if (button instanceof SectionInstrumentDetail.Performance.Button.AddToRecurringPlan) {
            Trackers.INSTANCE.trackEvent(new TrackableEvent.ShareInvestingInitiateRecurringOrder());
            SectionInstrumentDetail.Performance.Button.AddToRecurringPlan addToRecurringPlan = (SectionInstrumentDetail.Performance.Button.AddToRecurringPlan) button;
            function1.invoke(new InstrumentDetailScreenAction.LaunchActivity(InstrumentTradingActivity.Companion.getIntent$default(InstrumentTradingActivity.INSTANCE, context, addToRecurringPlan.getPortfolioProductId(), addToRecurringPlan.getPortfolioId(), addToRecurringPlan.getPortfolioName(), addToRecurringPlan.getPortfolioBasedStock(), InstrumentTradingFlowTypeUI.Buy, new TradingOrderTypeConfigUIState.Type.RecurringOrder(false, 1, null), null, null, null, null, IConstantsKt.UPLOAD_IMAGE_MAX_SIZE, null)));
        } else if (button instanceof SectionInstrumentDetail.Performance.Button.Sell) {
            Trackers.INSTANCE.trackEvent(new TrackableEvent.ShareInvestingInitiateSell());
            SectionInstrumentDetail.Performance.Button.Sell sell = (SectionInstrumentDetail.Performance.Button.Sell) button;
            function1.invoke(new InstrumentDetailScreenAction.LaunchActivity(InstrumentTradingActivity.Companion.getIntent$default(InstrumentTradingActivity.INSTANCE, context, sell.getPortfolioProductId(), sell.getPortfolioId(), sell.getPortfolioName(), sell.getPortfolioBasedStock(), InstrumentTradingFlowTypeUI.Sell, null, null, null, null, null, 1984, null)));
        } else {
            if (!(button instanceof SectionInstrumentDetail.Performance.Button.FillEtnForm)) {
                throw new NoWhenBranchMatchedException();
            }
            function1.invoke(new InstrumentDetailScreenAction.NavigateCompose(InstrumentDetailRoute.EtnForm.INSTANCE));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CreateBox(Modifier modifier, boolean z, final String str, final List<InfoBoxItemModel> list, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z2;
        Modifier.Companion companion;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-1677495527);
        ComposerKt.sourceInformation(startRestartGroup, "C(CreateBox)N(modifier,expandable,titleBox,list)753@44654L37:InstrumentDetailScreen.kt#auvev6");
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
            z2 = z;
            i3 |= startRestartGroup.changed(z2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changed(str) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(list) ? 2048 : 1024;
            }
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                companion = modifier2;
            } else {
                companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                boolean z3 = i5 == 0 ? z2 : true;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1677495527, i3, -1, "com.moneyfarm.sections.instrument.CreateBox (InstrumentDetailScreen.kt:745)");
                }
                InformationBoxSectionComponentKt.InformationSection(new SectionModel.Grid(new SectionModel.Title(str, null, 2, null), list, z3, 0, 8, null), companion, startRestartGroup, (i3 << 3) & b.p, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z2 = z3;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                final Modifier modifier3 = companion;
                final boolean z4 = z2;
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CreateBox$lambda$75;
                        CreateBox$lambda$75 = InstrumentDetailScreenKt.CreateBox$lambda$75(Modifier.this, z4, str, list, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return CreateBox$lambda$75;
                    }
                });
                return;
            }
            return;
        }
        z2 = z;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void PreviewInstrumentDetailLayout(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1445416162);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewInstrumentDetailLayout)759@44776L10904:InstrumentDetailScreen.kt#auvev6");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1445416162, i, -1, "com.moneyfarm.sections.instrument.PreviewInstrumentDetailLayout (InstrumentDetailScreen.kt:758)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentDetailScreenKt.INSTANCE.getLambda$766224026$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewInstrumentDetailLayout$lambda$76;
                    PreviewInstrumentDetailLayout$lambda$76 = InstrumentDetailScreenKt.PreviewInstrumentDetailLayout$lambda$76(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewInstrumentDetailLayout$lambda$76;
                }
            });
        }
    }

    public static final void PreviewInstrumentDetailLayoutLoading(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-310313030);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewInstrumentDetailLayoutLoading)973@55763L460:InstrumentDetailScreen.kt#auvev6");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-310313030, i, -1, "com.moneyfarm.sections.instrument.PreviewInstrumentDetailLayoutLoading (InstrumentDetailScreen.kt:972)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentDetailScreenKt.INSTANCE.m18895getLambda$401053506$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewInstrumentDetailLayoutLoading$lambda$77;
                    PreviewInstrumentDetailLayoutLoading$lambda$77 = InstrumentDetailScreenKt.PreviewInstrumentDetailLayoutLoading$lambda$77(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewInstrumentDetailLayoutLoading$lambda$77;
                }
            });
        }
    }

    public static final void PreviewInstrumentDetailLayoutError(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-2131237266);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewInstrumentDetailLayoutError)992@56304L458:InstrumentDetailScreen.kt#auvev6");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2131237266, i, -1, "com.moneyfarm.sections.instrument.PreviewInstrumentDetailLayoutError (InstrumentDetailScreen.kt:991)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentDetailScreenKt.INSTANCE.getLambda$228442226$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewInstrumentDetailLayoutError$lambda$78;
                    PreviewInstrumentDetailLayoutError$lambda$78 = InstrumentDetailScreenKt.PreviewInstrumentDetailLayoutError$lambda$78(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewInstrumentDetailLayoutError$lambda$78;
                }
            });
        }
    }

    private static final InstrumentDetailState InstrumentDetailScreen$lambda$0(State<? extends InstrumentDetailState> state) {
        return state.getValue();
    }

    private static final BottomSheetEffect InstrumentDetailScreen$lambda$1(State<? extends BottomSheetEffect> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstrumentDetailScreenAction InstrumentDetailScreen$lambda$2(State<? extends InstrumentDetailScreenAction> state) {
        return state.getValue();
    }

    private static final String InstrumentDetailLayout$lambda$73$lambda$29$lambda$28$lambda$27(State<String> state) {
        return state.getValue();
    }

    private static final SectionInstrumentDetail.Alert InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$33(State<SectionInstrumentDetail.Alert> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$37(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$40(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SectionModel.Segmented InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55$lambda$54$lambda$47(State<SectionModel.Segmented> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SectionModel.Text InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$59$lambda$56$lambda$55$lambda$54$lambda$49(State<SectionModel.Text> state) {
        return state.getValue();
    }

    private static final SectionInstrumentDetail.ButtonsSection InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$62(State<SectionInstrumentDetail.ButtonsSection> state) {
        return state.getValue();
    }
}
