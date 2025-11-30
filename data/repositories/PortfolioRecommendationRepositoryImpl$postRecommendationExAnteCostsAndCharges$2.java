package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.recommendations.PortfolioRecommendationsCostsAndChargesMapper;
import com.moneyfarm.data.publicApi.PortfolioRecommendationsCostsAndCharges;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsCostsAndChargesEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PortfolioRecommendationRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRecommendationRepositoryImpl$postRecommendationExAnteCostsAndCharges$2", f = "PortfolioRecommendationRepositoryImpl.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PortfolioRecommendationRepositoryImpl$postRecommendationExAnteCostsAndCharges$2 extends SuspendLambda implements Function1<Continuation<? super PortfolioRecommendationsCostsAndChargesEntity>, Object> {
    final /* synthetic */ List<String> $modelPortfolioIds;
    final /* synthetic */ List<Integer> $periodYears;
    final /* synthetic */ String $recommendationId;
    int label;
    final /* synthetic */ PortfolioRecommendationRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioRecommendationRepositoryImpl$postRecommendationExAnteCostsAndCharges$2(PortfolioRecommendationRepositoryImpl portfolioRecommendationRepositoryImpl, String str, List<Integer> list, List<String> list2, Continuation<? super PortfolioRecommendationRepositoryImpl$postRecommendationExAnteCostsAndCharges$2> continuation) {
        super(1, continuation);
        this.this$0 = portfolioRecommendationRepositoryImpl;
        this.$recommendationId = str;
        this.$periodYears = list;
        this.$modelPortfolioIds = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRecommendationRepositoryImpl$postRecommendationExAnteCostsAndCharges$2(this.this$0, this.$recommendationId, this.$periodYears, this.$modelPortfolioIds, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PortfolioRecommendationsCostsAndChargesEntity> continuation) {
        return ((PortfolioRecommendationRepositoryImpl$postRecommendationExAnteCostsAndCharges$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        PortfolioRecommendationsCostsAndChargesMapper portfolioRecommendationsCostsAndChargesMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.postRecommendationExAnteCostsAndCharges(this.$recommendationId, this.$periodYears, this.$modelPortfolioIds, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        portfolioRecommendationsCostsAndChargesMapper = this.this$0.costsAndChargesMapper;
        return portfolioRecommendationsCostsAndChargesMapper.mapFrom((PortfolioRecommendationsCostsAndCharges) obj);
    }
}
