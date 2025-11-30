package com.moneyfarm.data.repositories;

import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.product.InvestmentAllocationMapper;
import com.moneyfarm.data.mappers.product.InvestmentStyleMapper;
import com.moneyfarm.data.mappers.recommendations.PortfolioRecommendationsMapper;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.publicApi.InvestmentAllocation;
import com.moneyfarm.data.publicApi.PortfolioRecommendations;
import com.moneyfarm.data.publicApi.PortfolioRecommendationsRequest;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PortfolioRecommendationRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRecommendationRepositoryImpl$askPortfolioRecommendations$2", f = "PortfolioRecommendationRepositoryImpl.kt", i = {0}, l = {MenuKt.OutTransitionDuration}, m = "invokeSuspend", n = {"request"}, s = {"L$0"})
/* loaded from: classes9.dex */
final class PortfolioRecommendationRepositoryImpl$askPortfolioRecommendations$2 extends SuspendLambda implements Function1<Continuation<? super PortfolioRecommendationsEntity>, Object> {
    final /* synthetic */ Number $contributionMonthlyAmount;
    final /* synthetic */ Number $contributionOneOffAmount;
    final /* synthetic */ InvestmentAllocationEntity $investmentAllocationEntity;
    final /* synthetic */ InvestmentStyleEntity $investmentStyleEntity;
    final /* synthetic */ String $portfolioId;
    final /* synthetic */ List<String> $satellites;
    final /* synthetic */ int $timeHorizonYears;
    Object L$0;
    int label;
    final /* synthetic */ PortfolioRecommendationRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioRecommendationRepositoryImpl$askPortfolioRecommendations$2(PortfolioRecommendationRepositoryImpl portfolioRecommendationRepositoryImpl, InvestmentStyleEntity investmentStyleEntity, InvestmentAllocationEntity investmentAllocationEntity, Number number, int i, List<String> list, Number number2, String str, Continuation<? super PortfolioRecommendationRepositoryImpl$askPortfolioRecommendations$2> continuation) {
        super(1, continuation);
        this.this$0 = portfolioRecommendationRepositoryImpl;
        this.$investmentStyleEntity = investmentStyleEntity;
        this.$investmentAllocationEntity = investmentAllocationEntity;
        this.$contributionOneOffAmount = number;
        this.$timeHorizonYears = i;
        this.$satellites = list;
        this.$contributionMonthlyAmount = number2;
        this.$portfolioId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRecommendationRepositoryImpl$askPortfolioRecommendations$2(this.this$0, this.$investmentStyleEntity, this.$investmentAllocationEntity, this.$contributionOneOffAmount, this.$timeHorizonYears, this.$satellites, this.$contributionMonthlyAmount, this.$portfolioId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PortfolioRecommendationsEntity> continuation) {
        return ((PortfolioRecommendationRepositoryImpl$askPortfolioRecommendations$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InvestmentStyleMapper investmentStyleMapper;
        InvestmentAllocationMapper investmentAllocationMapper;
        MfClientManagerDelegate mfClientManagerDelegate;
        PortfolioRecommendationsMapper portfolioRecommendationsMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            investmentStyleMapper = this.this$0.investmentStyleMapper;
            InvestmentStyle mapTo = investmentStyleMapper.mapTo(this.$investmentStyleEntity);
            if (mapTo == null) {
                mapTo = InvestmentStyle.INSTANCE.getDEFAULT();
            }
            InvestmentStyle investmentStyle = mapTo;
            investmentAllocationMapper = this.this$0.investmentAllocationMapper;
            InvestmentAllocation mapTo2 = investmentAllocationMapper.mapTo(this.$investmentAllocationEntity);
            if (mapTo2 == null) {
                mapTo2 = InvestmentAllocation.INSTANCE.getDEFAULT();
            }
            InvestmentAllocation investmentAllocation = mapTo2;
            Integer boxInt = Boxing.boxInt(this.$contributionOneOffAmount.intValue());
            if (boxInt.intValue() <= 0) {
                boxInt = null;
            }
            PortfolioRecommendationsRequest portfolioRecommendationsRequest = new PortfolioRecommendationsRequest(investmentStyle, investmentAllocation, this.$timeHorizonYears, this.$satellites, boxInt, this.$contributionMonthlyAmount);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.L$0 = SpillingKt.nullOutSpilledVariable(portfolioRecommendationsRequest);
            this.label = 1;
            obj = mfClientManagerDelegate.askPortfolioRecommendations(this.$portfolioId, portfolioRecommendationsRequest, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        portfolioRecommendationsMapper = this.this$0.portfolioRecommendationsMapper;
        return portfolioRecommendationsMapper.mapFrom((PortfolioRecommendations) obj);
    }
}
