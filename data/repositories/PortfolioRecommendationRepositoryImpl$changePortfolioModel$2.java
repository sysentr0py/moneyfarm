package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.publicApi.ChangePortfolioModelRequest;
import com.moneyfarm.domain.entities.Success;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PortfolioRecommendationRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/Success;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRecommendationRepositoryImpl$changePortfolioModel$2", f = "PortfolioRecommendationRepositoryImpl.kt", i = {0}, l = {84}, m = "invokeSuspend", n = {"request"}, s = {"L$0"})
/* loaded from: classes9.dex */
final class PortfolioRecommendationRepositoryImpl$changePortfolioModel$2 extends SuspendLambda implements Function1<Continuation<? super Success>, Object> {
    final /* synthetic */ String $modelPortfolioId;
    final /* synthetic */ String $portfolioId;
    final /* synthetic */ String $recommendationId;
    Object L$0;
    int label;
    final /* synthetic */ PortfolioRecommendationRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioRecommendationRepositoryImpl$changePortfolioModel$2(String str, String str2, PortfolioRecommendationRepositoryImpl portfolioRecommendationRepositoryImpl, String str3, Continuation<? super PortfolioRecommendationRepositoryImpl$changePortfolioModel$2> continuation) {
        super(1, continuation);
        this.$recommendationId = str;
        this.$modelPortfolioId = str2;
        this.this$0 = portfolioRecommendationRepositoryImpl;
        this.$portfolioId = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRecommendationRepositoryImpl$changePortfolioModel$2(this.$recommendationId, this.$modelPortfolioId, this.this$0, this.$portfolioId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Success> continuation) {
        return ((PortfolioRecommendationRepositoryImpl$changePortfolioModel$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ChangePortfolioModelRequest changePortfolioModelRequest = new ChangePortfolioModelRequest(this.$recommendationId, this.$modelPortfolioId);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.L$0 = SpillingKt.nullOutSpilledVariable(changePortfolioModelRequest);
            this.label = 1;
            if (mfClientManagerDelegate.changePortfolioModel(this.$portfolioId, changePortfolioModelRequest, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Success.INSTANCE;
    }
}
