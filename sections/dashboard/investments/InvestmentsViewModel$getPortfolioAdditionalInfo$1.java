package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.payment.InvestmentOrdersEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderEntity;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioRow;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$getPortfolioAdditionalInfo$1", f = "InvestmentsViewModel.kt", i = {1}, l = {465, 466}, m = "invokeSuspend", n = {"paymentOrders"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class InvestmentsViewModel$getPortfolioAdditionalInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AccountEntity $account;
    final /* synthetic */ String $portfolioId;
    Object L$0;
    int label;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$getPortfolioAdditionalInfo$1(InvestmentsViewModel investmentsViewModel, String str, AccountEntity accountEntity, Continuation<? super InvestmentsViewModel$getPortfolioAdditionalInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = investmentsViewModel;
        this.$portfolioId = str;
        this.$account = accountEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsViewModel$getPortfolioAdditionalInfo$1(this.this$0, this.$portfolioId, this.$account, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvestmentsViewModel$getPortfolioAdditionalInfo$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0033, code lost:
    
        if (r14 == r0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0067  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object fetchInvestmentOrders;
        List list;
        List list2;
        MutableStateFlow mutableStateFlow;
        InvestmentsViewModel investmentsViewModel;
        AccountEntity accountEntity;
        Object value;
        LiveDataResult liveDataResult;
        LiveDataResult.Success success;
        List list3;
        Iterator it;
        Object obj2;
        LiveDataResult update;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.fetchPaymentOrders(this.$portfolioId, this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list4 = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                list = list4;
                list2 = (List) obj;
                mutableStateFlow = this.this$0.mDashboardCardsFlow;
                investmentsViewModel = this.this$0;
                accountEntity = this.$account;
                String str = this.$portfolioId;
                do {
                    value = mutableStateFlow.getValue();
                    liveDataResult = (LiveDataResult) value;
                    success = !(liveDataResult instanceof LiveDataResult.Success) ? (LiveDataResult.Success) liveDataResult : null;
                    if (success != null && (list3 = (List) success.getData()) != null) {
                        it = list3.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = it.next();
                                AbsDashboardViewHolderModel absDashboardViewHolderModel = (AbsDashboardViewHolderModel) obj2;
                                if ((absDashboardViewHolderModel instanceof PortfolioRow) && Intrinsics.areEqual(((PortfolioRow) absDashboardViewHolderModel).getPortfolio().getId(), str)) {
                                    break;
                                }
                            } else {
                                obj2 = null;
                                break;
                            }
                        }
                        PortfolioRow portfolioRow = !(obj2 instanceof PortfolioRow) ? (PortfolioRow) obj2 : null;
                        update = portfolioRow != null ? investmentsViewModel.update(portfolioRow, (List<? extends AbsDashboardViewHolderModel>) list3, (List<PaymentOrderEntity>) list, (List<InvestmentOrdersEntity.InvestmentOrder>) list2, accountEntity) : null;
                        if (update != null) {
                            liveDataResult = update;
                        }
                    }
                } while (!mutableStateFlow.compareAndSet(value, liveDataResult));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        List list5 = (List) obj;
        this.L$0 = list5;
        this.label = 2;
        fetchInvestmentOrders = this.this$0.fetchInvestmentOrders(this.$portfolioId, this);
        if (fetchInvestmentOrders != coroutine_suspended) {
            list = list5;
            obj = fetchInvestmentOrders;
            list2 = (List) obj;
            mutableStateFlow = this.this$0.mDashboardCardsFlow;
            investmentsViewModel = this.this$0;
            accountEntity = this.$account;
            String str2 = this.$portfolioId;
            do {
                value = mutableStateFlow.getValue();
                liveDataResult = (LiveDataResult) value;
                if (!(liveDataResult instanceof LiveDataResult.Success)) {
                }
                if (success != null) {
                    it = list3.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                        }
                    }
                    if (!(obj2 instanceof PortfolioRow)) {
                    }
                    if (portfolioRow != null) {
                    }
                    if (update != null) {
                    }
                }
            } while (!mutableStateFlow.compareAndSet(value, liveDataResult));
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
