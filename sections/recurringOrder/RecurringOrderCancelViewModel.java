package com.moneyfarm.sections.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.SavedStateHandleKt;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsRoute;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: RecurringOrderCancelViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u001f\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderCancelViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/domain/repository/TradingRepository;)V", "route", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute$Cancel;", "getRoute", "()Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute$Cancel;", "_uiStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "sideEffectChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderCancelSideEffect;", "getSideEffectChannel$annotations", "()V", "getSideEffectChannel", "()Lkotlinx/coroutines/channels/Channel;", "sideEffectFlow", "Lkotlinx/coroutines/flow/Flow;", "getSideEffectFlow", "()Lkotlinx/coroutines/flow/Flow;", "cancelOrder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringOrderCancelViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<LiveDataResult<Unit>> _uiStateFlow;
    private final RecurringOrderDetailsRoute.Cancel route;
    private final Channel<RecurringOrderCancelSideEffect> sideEffectChannel;
    private final Flow<RecurringOrderCancelSideEffect> sideEffectFlow;
    private final TradingRepository tradingRepository;
    private final StateFlow<LiveDataResult<Unit>> uiStateFlow;

    public static /* synthetic */ void getSideEffectChannel$annotations() {
    }

    public RecurringOrderCancelViewModel(SavedStateHandle savedStateHandle, TradingRepository tradingRepository) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        this.tradingRepository = tradingRepository;
        this.route = (RecurringOrderDetailsRoute.Cancel) SavedStateHandleKt.toRoute(savedStateHandle, Reflection.getOrCreateKotlinClass(RecurringOrderDetailsRoute.Cancel.class), MapsKt.emptyMap());
        MutableStateFlow<LiveDataResult<Unit>> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._uiStateFlow = MutableStateFlow;
        this.uiStateFlow = MutableStateFlow;
        Channel<RecurringOrderCancelSideEffect> Channel$default = ChannelKt.Channel$default(-2, null, null, 6, null);
        this.sideEffectChannel = Channel$default;
        this.sideEffectFlow = FlowKt.receiveAsFlow(Channel$default);
        cancelOrder();
    }

    public final RecurringOrderDetailsRoute.Cancel getRoute() {
        return this.route;
    }

    public final StateFlow<LiveDataResult<Unit>> getUiStateFlow() {
        return this.uiStateFlow;
    }

    public final Channel<RecurringOrderCancelSideEffect> getSideEffectChannel() {
        return this.sideEffectChannel;
    }

    public final Flow<RecurringOrderCancelSideEffect> getSideEffectFlow() {
        return this.sideEffectFlow;
    }

    public final void cancelOrder() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecurringOrderCancelViewModel$cancelOrder$1(this, null), 3, null);
    }
}
