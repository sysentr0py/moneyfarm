package com.moneyfarm.sections.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.trading.NextRecurringPurchaseEstimateEntity;
import kotlin.Metadata;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: RecurringOrderNextPurchaseEstimateViewModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderNextPurchaseEstimateViewModel;", "Landroidx/lifecycle/ViewModel;", "estimateResult", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity;", "<init>", "(Larrow/core/Either;)V", "_uiStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderNextPurchaseEstimateSheetState;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringOrderNextPurchaseEstimateViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<RecurringOrderNextPurchaseEstimateSheetState> _uiStateFlow;
    private final StateFlow<RecurringOrderNextPurchaseEstimateSheetState> uiStateFlow;

    public RecurringOrderNextPurchaseEstimateViewModel(Either<? extends MfErrorEntity, NextRecurringPurchaseEstimateEntity> either) {
        NextRecurringPurchaseEstimateEntity orNull;
        MutableStateFlow<RecurringOrderNextPurchaseEstimateSheetState> MutableStateFlow = StateFlowKt.MutableStateFlow((either == null || (orNull = either.getOrNull()) == null) ? null : RecurringOrderNextPurchaseEstimateViewModelKt.mapToUIState(orNull));
        this._uiStateFlow = MutableStateFlow;
        this.uiStateFlow = MutableStateFlow;
    }

    public final StateFlow<RecurringOrderNextPurchaseEstimateSheetState> getUiStateFlow() {
        return this.uiStateFlow;
    }
}
