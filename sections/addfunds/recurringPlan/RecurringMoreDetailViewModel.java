package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.paging.PagingConfig;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreState;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanIntent;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringRoutes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: RecurringMoreDetailViewModel.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0000¢\u0006\u0002\b\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringMoreDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "route", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringRoutes$RecurringMoreDetails;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "<init>", "(Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringRoutes$RecurringMoreDetails;Lcom/moneyfarm/domain/repository/TradingRepository;)V", "pagingConfig", "Landroidx/paging/PagingConfig;", "getPagingConfig", "()Landroidx/paging/PagingConfig;", "_effects", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanEffect;", "effects", "Lkotlinx/coroutines/flow/Flow;", "getEffects", "()Lkotlinx/coroutines/flow/Flow;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringMoreState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "fetchInitialData", "", "onIntent", "intent", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "onIntent$app_playStoreRelease", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringMoreDetailViewModel extends ViewModel {
    public static final int $stable = 8;
    private final Channel<RecurringPlanEffect> _effects;
    private final MutableStateFlow<RecurringMoreState> _uiState;
    private final Flow<RecurringPlanEffect> effects;
    private final RecurringRoutes.RecurringMoreDetails route;
    private final TradingRepository tradingRepository;
    private final StateFlow<RecurringMoreState> uiState;

    public RecurringMoreDetailViewModel(RecurringRoutes.RecurringMoreDetails route, TradingRepository tradingRepository) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        this.route = route;
        this.tradingRepository = tradingRepository;
        Channel<RecurringPlanEffect> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._effects = Channel$default;
        this.effects = FlowKt.receiveAsFlow(Channel$default);
        MutableStateFlow<RecurringMoreState> MutableStateFlow = StateFlowKt.MutableStateFlow(RecurringMoreState.Loading.INSTANCE);
        this._uiState = MutableStateFlow;
        this.uiState = MutableStateFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PagingConfig getPagingConfig() {
        return new PagingConfig(50, 5, false, 50, 0, 0, 52, null);
    }

    public final Flow<RecurringPlanEffect> getEffects() {
        return this.effects;
    }

    public final StateFlow<RecurringMoreState> getUiState() {
        return this.uiState;
    }

    public final void fetchInitialData() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecurringMoreDetailViewModel$fetchInitialData$1(this, null), 3, null);
    }

    public final void onIntent$app_playStoreRelease(RecurringPlanIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if ((intent instanceof RecurringPlanIntent.AddInvestment) || (intent instanceof RecurringPlanIntent.AdjustPaymentAmount) || (intent instanceof RecurringPlanIntent.BannerUpdate) || (intent instanceof RecurringPlanIntent.CancelPayment) || Intrinsics.areEqual(intent, RecurringPlanIntent.CreatePortfolio.INSTANCE) || Intrinsics.areEqual(intent, RecurringPlanIntent.DismissBottomSheet.INSTANCE) || (intent instanceof RecurringPlanIntent.EditPlanPeriod) || (intent instanceof RecurringPlanIntent.GenericAddFunds) || (intent instanceof RecurringPlanIntent.ManageRecurringPayment) || Intrinsics.areEqual(intent, RecurringPlanIntent.NavigateToSeeMore.INSTANCE) || (intent instanceof RecurringPlanIntent.SelectPaymentBottomSheet) || (intent instanceof RecurringPlanIntent.SetPayment) || (intent instanceof RecurringPlanIntent.ShowCancelBottomSheet)) {
            return;
        }
        if (intent instanceof RecurringPlanIntent.OpenRecurringOrderPage) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecurringMoreDetailViewModel$onIntent$1(this, intent, null), 3, null);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }
}
