package com.moneyfarm.sections.instrument.trading.instrumentDetail.polling;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment;
import com.moneyfarm.sections.instrument.trading.TradingRouting;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel;
import com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI;
import com.moneyfarm.sections.instrument.trading.model.InstrumentDetailTradingPollingSideEffect;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingResultUI;
import com.moneyfarm.sections.instrument.trading.model.StockDetailResultUIModel;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: InstrumentDetailTradingPollingFragment.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u0019²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/polling/InstrumentDetailTradingPollingFragment;", "Lcom/moneyfarm/sections/instrument/trading/TradingAbsNavigationFlowFragment;", "<init>", "()V", "viewModel", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/polling/InstrumentDetailTradingPollingViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/polling/InstrumentDetailTradingPollingViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "getTrackers", "()Lcom/moneyfarm/core/facilities/tracking/Trackers;", "trackers$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "app_playStoreRelease", "state", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentDetailTradingPollingSideEffect;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailTradingPollingFragment extends TradingAbsNavigationFlowFragment {
    public static final int $stable = 8;

    /* renamed from: trackers$delegate, reason: from kotlin metadata */
    private final Lazy trackers;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* compiled from: InstrumentDetailTradingPollingFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InstrumentTradingResultUI.values().length];
            try {
                iArr[InstrumentTradingResultUI.Executed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InstrumentTradingResultUI.Pending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InstrumentTradingResultUI.Accepted.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InstrumentTradingResultUI.Rejected.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InstrumentDetailTradingPollingFragment() {
        final InstrumentDetailTradingPollingFragment instrumentDetailTradingPollingFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InstrumentDetailTradingPollingViewModel>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final InstrumentDetailTradingPollingViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function0;
                Function0 function05 = function02;
                Function0 function06 = function03;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(InstrumentDetailTradingPollingViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        final InstrumentDetailTradingPollingFragment instrumentDetailTradingPollingFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier2 = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.trackers = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Trackers>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.facilities.tracking.Trackers, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final Trackers invoke() {
                ComponentCallbacks componentCallbacks = instrumentDetailTradingPollingFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(Trackers.class), qualifier2, objArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InstrumentDetailTradingPollingViewModel getViewModel() {
        return (InstrumentDetailTradingPollingViewModel) this.viewModel.getValue();
    }

    private final Trackers getTrackers() {
        return (Trackers) this.trackers.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-863530992, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreateView$lambda$7$lambda$6;
                onCreateView$lambda$7$lambda$6 = InstrumentDetailTradingPollingFragment.onCreateView$lambda$7$lambda$6(InstrumentDetailTradingPollingFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreateView$lambda$7$lambda$6;
            }
        }));
        return composeView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$7$lambda$6(final InstrumentDetailTradingPollingFragment instrumentDetailTradingPollingFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C48@2396L1968,48@2381L1983:InstrumentDetailTradingPollingFragment.kt#pvp9iy");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-863530992, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingFragment.onCreateView.<anonymous>.<anonymous> (InstrumentDetailTradingPollingFragment.kt:48)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1169393900, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$7$lambda$6$lambda$5;
                    onCreateView$lambda$7$lambda$6$lambda$5 = InstrumentDetailTradingPollingFragment.onCreateView$lambda$7$lambda$6$lambda$5(InstrumentDetailTradingPollingFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$7$lambda$6$lambda$5;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$7$lambda$6$lambda$5(final InstrumentDetailTradingPollingFragment instrumentDetailTradingPollingFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C49@2430L1920,49@2414L1936:InstrumentDetailTradingPollingFragment.kt#pvp9iy");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1169393900, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailTradingPollingFragment.kt:49)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1649843252, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$7$lambda$6$lambda$5$lambda$4;
                    onCreateView$lambda$7$lambda$6$lambda$5$lambda$4 = InstrumentDetailTradingPollingFragment.onCreateView$lambda$7$lambda$6$lambda$5$lambda$4(InstrumentDetailTradingPollingFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$7$lambda$6$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$7$lambda$6$lambda$5$lambda$4(InstrumentDetailTradingPollingFragment instrumentDetailTradingPollingFragment, Composer composer, int i) {
        TrackableEvent.ShareInvestingOrderSuccessful shareInvestingOrderSuccessful;
        ComposerKt.sourceInformation(composer, "C50@2490L29,52@2562L72,52@2541L93,56@2675L23,56@2656L42,78@4029L303:InstrumentDetailTradingPollingFragment.kt#pvp9iy");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1649843252, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailTradingPollingFragment.kt:50)");
            }
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(instrumentDetailTradingPollingFragment.getViewModel().getSideEffectFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 656437244, "CC(remember):InstrumentDetailTradingPollingFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(instrumentDetailTradingPollingFragment);
            InstrumentDetailTradingPollingFragment$onCreateView$1$1$1$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new InstrumentDetailTradingPollingFragment$onCreateView$1$1$1$1$1$1(instrumentDetailTradingPollingFragment, null);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, 656440811, "CC(remember):InstrumentDetailTradingPollingFragment.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingFragment$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit2;
                        unit2 = Unit.INSTANCE;
                        return unit2;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BackHandlerKt.BackHandler(false, (Function0) rememberedValue2, composer, 54, 0);
            InstrumentDetailTradingPollingSideEffect onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$0 = onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$0(collectAsStateWithLifecycle);
            if (onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$0 instanceof InstrumentDetailTradingPollingSideEffect.PollingCompleted) {
                InstrumentTradingViewModel parentViewModel = instrumentDetailTradingPollingFragment.getParentViewModel();
                InstrumentDetailTradingPollingSideEffect onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$02 = onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$0(collectAsStateWithLifecycle);
                Intrinsics.checkNotNull(onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$02, "null cannot be cast to non-null type com.moneyfarm.sections.instrument.trading.model.InstrumentDetailTradingPollingSideEffect.PollingCompleted");
                StockDetailResultUIModel stockDetailResult = parentViewModel.stockDetailResult(((InstrumentDetailTradingPollingSideEffect.PollingCompleted) onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$02).m19711unboximpl());
                Trackers trackers = instrumentDetailTradingPollingFragment.getTrackers();
                int i2 = WhenMappings.$EnumSwitchMapping$0[stockDetailResult.getStatus().ordinal()];
                if (i2 == 1) {
                    shareInvestingOrderSuccessful = new TrackableEvent.ShareInvestingOrderSuccessful();
                } else if (i2 == 2 || i2 == 3) {
                    shareInvestingOrderSuccessful = new TrackableEvent.ShareInvestingOrderPending();
                } else {
                    if (i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    shareInvestingOrderSuccessful = new TrackableEvent.ShareInvestingOrderRejected();
                }
                trackers.trackEvent(shareInvestingOrderSuccessful);
                instrumentDetailTradingPollingFragment.goToRoute(new TradingRouting.Result(stockDetailResult, instrumentDetailTradingPollingFragment.getParentViewModel().getStockDetailUIModel(), instrumentDetailTradingPollingFragment.getParentViewModel().getType()), TradingPageCommonUI.INSTANCE.getPopEntireBackStack());
            } else if (Intrinsics.areEqual(onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$0, InstrumentDetailTradingPollingSideEffect.PollingFailed.INSTANCE)) {
                InstrumentTradingViewModel.navigateToResultWithError$default(instrumentDetailTradingPollingFragment.getParentViewModel(), null, 1, null);
            } else if (!Intrinsics.areEqual(onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$0, InstrumentDetailTradingPollingSideEffect.Idle.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            InstrumentDetailTradingPollingFragmentKt.m19690PollingScreenMeNliHE(instrumentDetailTradingPollingFragment.getViewModel().getArgs().getFlowType().m19713getPageTitleKeyJxLJQgU(), MfSSmithersKey.INSTANCE.m15392getPortfolioAssetsInstrumentTradingPollingTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m15391getPortfolioAssetsInstrumentTradingPollingSubtitleJxLJQgU(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment, com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.PortfolioInstrument;
    }

    private static final InstrumentDetailTradingPollingSideEffect onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$0(State<? extends InstrumentDetailTradingPollingSideEffect> state) {
        return state.getValue();
    }
}
