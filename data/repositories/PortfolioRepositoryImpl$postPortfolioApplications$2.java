package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.portfolio.PortfolioApplicationMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioApplicationRequestMapper;
import com.moneyfarm.data.publicApi.PortfolioApplication;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationRequestEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PortfolioRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRepositoryImpl$postPortfolioApplications$2", f = "PortfolioRepositoryImpl.kt", i = {}, l = {289}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PortfolioRepositoryImpl$postPortfolioApplications$2 extends SuspendLambda implements Function1<Continuation<? super PortfolioApplicationEntity>, Object> {
    final /* synthetic */ PortfolioApplicationEntity.OrderType $initialOrderType;
    final /* synthetic */ PortfolioApplicationEntity.TargetType $initialTargetType;
    final /* synthetic */ String $instrumentId;
    final /* synthetic */ Boolean $isFindCheckTransfer;
    final /* synthetic */ Boolean $isTransfer;
    final /* synthetic */ Product $p;
    final /* synthetic */ String $portfolioName;
    int label;
    final /* synthetic */ PortfolioRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioRepositoryImpl$postPortfolioApplications$2(PortfolioRepositoryImpl portfolioRepositoryImpl, Product product, String str, Boolean bool, Boolean bool2, String str2, PortfolioApplicationEntity.TargetType targetType, PortfolioApplicationEntity.OrderType orderType, Continuation<? super PortfolioRepositoryImpl$postPortfolioApplications$2> continuation) {
        super(1, continuation);
        this.this$0 = portfolioRepositoryImpl;
        this.$p = product;
        this.$portfolioName = str;
        this.$isTransfer = bool;
        this.$isFindCheckTransfer = bool2;
        this.$instrumentId = str2;
        this.$initialTargetType = targetType;
        this.$initialOrderType = orderType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRepositoryImpl$postPortfolioApplications$2(this.this$0, this.$p, this.$portfolioName, this.$isTransfer, this.$isFindCheckTransfer, this.$instrumentId, this.$initialTargetType, this.$initialOrderType, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PortfolioApplicationEntity> continuation) {
        return ((PortfolioRepositoryImpl$postPortfolioApplications$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        PortfolioApplicationRequestMapper portfolioApplicationRequestMapper;
        PortfolioApplicationMapper portfolioApplicationMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            portfolioApplicationRequestMapper = this.this$0.portfolioApplicationRequestMapper;
            String key = this.$p.getKey();
            this.label = 1;
            obj = mfClientManagerDelegate.postPortfolioApplications(portfolioApplicationRequestMapper.mapTo(new PortfolioApplicationRequestEntity(this.$portfolioName, key, this.$isTransfer, this.$isFindCheckTransfer, this.$instrumentId, this.$initialTargetType, this.$initialOrderType)), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        portfolioApplicationMapper = this.this$0.portfolioApplicationMapper;
        return portfolioApplicationMapper.mapFrom((PortfolioApplication) obj);
    }
}
