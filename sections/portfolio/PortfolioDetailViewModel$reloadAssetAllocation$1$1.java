package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.product.InvestmentAllocationMapper;
import com.moneyfarm.data.mappers.product.InvestmentStyleMapper;
import com.moneyfarm.data.publicApi.InvestmentAllocation;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadAssetAllocation$1$1", f = "PortfolioDetailViewModel.kt", i = {}, l = {1204}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$reloadAssetAllocation$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AccountEntity $account;
    final /* synthetic */ PortfolioDefinition $portfolio;
    int label;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$reloadAssetAllocation$1$1(PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolioDefinition, AccountEntity accountEntity, Continuation<? super PortfolioDetailViewModel$reloadAssetAllocation$1$1> continuation) {
        super(2, continuation);
        this.this$0 = portfolioDetailViewModel;
        this.$portfolio = portfolioDefinition;
        this.$account = accountEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioDetailViewModel$reloadAssetAllocation$1$1(this.this$0, this.$portfolio, this.$account, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioDetailViewModel$reloadAssetAllocation$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InvestmentAllocationMapper investmentAllocationMapper;
        InvestmentStyleMapper investmentStyleMapper;
        Object reloadAssetAllocation;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PortfolioDetailViewModel portfolioDetailViewModel = this.this$0;
            PortfolioDefinition portfolioDefinition = this.$portfolio;
            investmentAllocationMapper = portfolioDetailViewModel.investmentAllocationMapper;
            InvestmentAllocation mapTo = investmentAllocationMapper.mapTo(((PortfolioEntity) this.$portfolio).getRecommendation().getInvestmentAllocation());
            investmentStyleMapper = this.this$0.investmentStyleMapper;
            this.label = 1;
            reloadAssetAllocation = portfolioDetailViewModel.reloadAssetAllocation(portfolioDefinition, mapTo, investmentStyleMapper.mapTo(((PortfolioEntity) this.$portfolio).getRecommendation().getInvestmentStyle()), this.$account.getProduct().getInvestmentType(), this);
            if (reloadAssetAllocation == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
