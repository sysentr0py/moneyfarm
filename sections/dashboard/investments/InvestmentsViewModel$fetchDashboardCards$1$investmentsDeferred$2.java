package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.PortfolioConstraintCreation;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.payment.PaymentEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioProductType;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InvestmentsViewModel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlin/Function0;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$fetchDashboardCards$1$investmentsDeferred$2", f = "InvestmentsViewModel.kt", i = {0}, l = {372}, m = "invokeSuspend", n = {"$this$async"}, s = {"L$0"})
/* loaded from: classes10.dex */
final class InvestmentsViewModel$fetchDashboardCards$1$investmentsDeferred$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Function0<? extends Unit>>>, Object> {
    final /* synthetic */ List<AccountEntity> $accounts;
    final /* synthetic */ List<PortfolioApplicationEntity> $applications;
    final /* synthetic */ List<PaymentEntity> $payments;
    final /* synthetic */ Map<String, String> $portfolioIdToGoalId;
    final /* synthetic */ Map<PortfolioProductType, PortfolioConstraintCreation[]> $suggestionRules;
    final /* synthetic */ UserEntity $user;
    final /* synthetic */ List<AbsDashboardViewHolderModel> $viewHoldersList;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$fetchDashboardCards$1$investmentsDeferred$2(InvestmentsViewModel investmentsViewModel, List<AbsDashboardViewHolderModel> list, UserEntity userEntity, List<AccountEntity> list2, List<PaymentEntity> list3, Map<PortfolioProductType, PortfolioConstraintCreation[]> map, Map<String, String> map2, List<PortfolioApplicationEntity> list4, Continuation<? super InvestmentsViewModel$fetchDashboardCards$1$investmentsDeferred$2> continuation) {
        super(2, continuation);
        this.this$0 = investmentsViewModel;
        this.$viewHoldersList = list;
        this.$user = userEntity;
        this.$accounts = list2;
        this.$payments = list3;
        this.$suggestionRules = map;
        this.$portfolioIdToGoalId = map2;
        this.$applications = list4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InvestmentsViewModel$fetchDashboardCards$1$investmentsDeferred$2 investmentsViewModel$fetchDashboardCards$1$investmentsDeferred$2 = new InvestmentsViewModel$fetchDashboardCards$1$investmentsDeferred$2(this.this$0, this.$viewHoldersList, this.$user, this.$accounts, this.$payments, this.$suggestionRules, this.$portfolioIdToGoalId, this.$applications, continuation);
        investmentsViewModel$fetchDashboardCards$1$investmentsDeferred$2.L$0 = obj;
        return investmentsViewModel$fetchDashboardCards$1$investmentsDeferred$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Function0<? extends Unit>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<? extends Function0<Unit>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<? extends Function0<Unit>>> continuation) {
        return ((InvestmentsViewModel$fetchDashboardCards$1$investmentsDeferred$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object addInvestments;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.label = 1;
        addInvestments = this.this$0.addInvestments(this.$viewHoldersList, this.$user, this.$accounts, this.$payments, this.$suggestionRules, this.$portfolioIdToGoalId, this.$applications, coroutineScope, this);
        return addInvestments == coroutine_suspended ? coroutine_suspended : addInvestments;
    }
}
