package com.moneyfarm.sections.instrument.trading.recurring;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.moneyfarm.domain.entities.payment.InvestmentOrdersEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderPaymentMethodDetailsEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderWithBankAccountEntity;
import com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetState;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: InstrumentTradingUpdateRecurringPaymentSheetViewModel.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\nJ\u0012\u0010\u001a\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "navArgs", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs;", "existingPayments", "", "", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment;", "existingPaymentsList", "", "existingPaymentsTotalAmount", "Ljava/math/BigDecimal;", "_uiStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "selectPayment", "", "paymentId", "buildUiState", "paymentToUpdate", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentTradingUpdateRecurringPaymentSheetViewModel extends ViewModel {
    private final MutableStateFlow<InstrumentTradingUpdateRecurringPaymentSheetState> _uiStateFlow;
    private final Map<String, InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment> existingPayments;
    private final List<InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment> existingPaymentsList;
    private final BigDecimal existingPaymentsTotalAmount;
    private final InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs navArgs;
    private final StateFlow<InstrumentTradingUpdateRecurringPaymentSheetState> uiStateFlow;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public InstrumentTradingUpdateRecurringPaymentSheetViewModel(SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs fromSavedStateHandle = InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs.fromSavedStateHandle(savedStateHandle);
        Intrinsics.checkNotNullExpressionValue(fromSavedStateHandle, "fromSavedStateHandle(...)");
        this.navArgs = fromSavedStateHandle;
        Map createMapBuilder = MapsKt.createMapBuilder();
        PaymentOrderWithBankAccountEntity[] paymentOrdersWithBankInfo = fromSavedStateHandle.getPaymentOrdersWithBankInfo();
        Intrinsics.checkNotNullExpressionValue(paymentOrdersWithBankInfo, "getPaymentOrdersWithBankInfo(...)");
        for (PaymentOrderWithBankAccountEntity paymentOrderWithBankAccountEntity : paymentOrdersWithBankInfo) {
            String id = paymentOrderWithBankAccountEntity.getOrder().getId();
            Companion companion = INSTANCE;
            Intrinsics.checkNotNull(paymentOrderWithBankAccountEntity);
            createMapBuilder.put(id, companion.mapToUIModel(paymentOrderWithBankAccountEntity));
        }
        for (InvestmentOrdersEntity.InvestmentOrder investmentOrder : this.navArgs.getInvestmentOrders().getItems()) {
            createMapBuilder.put(investmentOrder.getId(), INSTANCE.mapToUIModel(investmentOrder));
        }
        Map<String, InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment> build = MapsKt.build(createMapBuilder);
        this.existingPayments = build;
        List<InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment> list = CollectionsKt.toList(build.values());
        this.existingPaymentsList = list;
        BigDecimal valueOf = BigDecimal.valueOf(0L);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            valueOf = valueOf.add(((InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment) it.next()).getAmount());
            Intrinsics.checkNotNullExpressionValue(valueOf, "add(...)");
        }
        this.existingPaymentsTotalAmount = valueOf;
        MutableStateFlow<InstrumentTradingUpdateRecurringPaymentSheetState> MutableStateFlow = StateFlowKt.MutableStateFlow(buildUiState((InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment) CollectionsKt.singleOrNull((List) this.existingPaymentsList)));
        this._uiStateFlow = MutableStateFlow;
        this.uiStateFlow = MutableStateFlow;
    }

    public final StateFlow<InstrumentTradingUpdateRecurringPaymentSheetState> getUiStateFlow() {
        return this.uiStateFlow;
    }

    public final void selectPayment(String paymentId) {
        Intrinsics.checkNotNullParameter(paymentId, "paymentId");
        this._uiStateFlow.setValue(buildUiState(this.existingPayments.get(paymentId)));
    }

    private final InstrumentTradingUpdateRecurringPaymentSheetState buildUiState(InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment paymentToUpdate) {
        BigDecimal recurringPlanTotalCost = this.navArgs.getRecurringPlanTotalCost();
        Intrinsics.checkNotNullExpressionValue(recurringPlanTotalCost, "getRecurringPlanTotalCost(...)");
        List<InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment> list = this.existingPaymentsList;
        InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs updatePaymentSpecs = null;
        if (list.size() <= 1) {
            list = null;
        }
        BigDecimal bigDecimal = this.existingPaymentsTotalAmount;
        if (paymentToUpdate != null) {
            BigDecimal recurringPlanTotalCost2 = this.navArgs.getRecurringPlanTotalCost();
            Intrinsics.checkNotNullExpressionValue(recurringPlanTotalCost2, "getRecurringPlanTotalCost(...)");
            BigDecimal subtract = recurringPlanTotalCost2.subtract(this.existingPaymentsTotalAmount);
            Intrinsics.checkNotNullExpressionValue(subtract, "subtract(...)");
            BigDecimal add = subtract.add(paymentToUpdate.getAmount());
            Intrinsics.checkNotNullExpressionValue(add, "add(...)");
            updatePaymentSpecs = new InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs(paymentToUpdate, add);
        }
        return new InstrumentTradingUpdateRecurringPaymentSheetState(recurringPlanTotalCost, list, bigDecimal, updatePaymentSpecs);
    }

    /* compiled from: InstrumentTradingUpdateRecurringPaymentSheetViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0002J\f\u0010\u0004\u001a\u00020\u0007*\u00020\bH\u0002¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetViewModel$Companion;", "", "<init>", "()V", "mapToUIModel", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment$Cash;", "Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity$InvestmentOrder;", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment$DirectDebit;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderWithBankAccountEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.Cash mapToUIModel(InvestmentOrdersEntity.InvestmentOrder investmentOrder) {
            return new InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.Cash(investmentOrder.getId(), investmentOrder.getAmount(), investmentOrder.getFrequency().getDay());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.DirectDebit mapToUIModel(PaymentOrderWithBankAccountEntity paymentOrderWithBankAccountEntity) {
            String id = paymentOrderWithBankAccountEntity.getOrder().getId();
            BigDecimal amount = paymentOrderWithBankAccountEntity.getOrder().getAmount();
            Integer day = paymentOrderWithBankAccountEntity.getOrder().getFrequency().getDay();
            PaymentOrderPaymentMethodDetailsEntity details = paymentOrderWithBankAccountEntity.getOrder().getPaymentMethod().getDetails();
            Intrinsics.checkNotNull(details, "null cannot be cast to non-null type com.moneyfarm.domain.entities.payment.PaymentOrderPaymentMethodDetailsEntity.DirectDebit");
            return new InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.DirectDebit(id, amount, day, ((PaymentOrderPaymentMethodDetailsEntity.DirectDebit) details).getDirectDebitMandateId(), paymentOrderWithBankAccountEntity.getBankAccount());
        }
    }
}
