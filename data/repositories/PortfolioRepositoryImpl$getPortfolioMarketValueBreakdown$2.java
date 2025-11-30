package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.portfolio.PortfolioMarketValueBreakdownMapper;
import com.moneyfarm.data.publicApi.PortfolioMarketValueBreakdown;
import com.moneyfarm.domain.entities.portfolio.PortfolioMarketValueBreakdownEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PortfolioRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioMarketValueBreakdownEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRepositoryImpl$getPortfolioMarketValueBreakdown$2", f = "PortfolioRepositoryImpl.kt", i = {}, l = {228}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PortfolioRepositoryImpl$getPortfolioMarketValueBreakdown$2 extends SuspendLambda implements Function1<Continuation<? super PortfolioMarketValueBreakdownEntity>, Object> {
    final /* synthetic */ String $from;
    final /* synthetic */ String $portfolioId;
    final /* synthetic */ String $to;
    int label;
    final /* synthetic */ PortfolioRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioRepositoryImpl$getPortfolioMarketValueBreakdown$2(PortfolioRepositoryImpl portfolioRepositoryImpl, String str, String str2, String str3, Continuation<? super PortfolioRepositoryImpl$getPortfolioMarketValueBreakdown$2> continuation) {
        super(1, continuation);
        this.this$0 = portfolioRepositoryImpl;
        this.$portfolioId = str;
        this.$from = str2;
        this.$to = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRepositoryImpl$getPortfolioMarketValueBreakdown$2(this.this$0, this.$portfolioId, this.$from, this.$to, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PortfolioMarketValueBreakdownEntity> continuation) {
        return ((PortfolioRepositoryImpl$getPortfolioMarketValueBreakdown$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        PortfolioMarketValueBreakdownMapper portfolioMarketValueBreakdownMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.getPortfolioMarketValueBreakdown(this.$portfolioId, this.$from, this.$to, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        portfolioMarketValueBreakdownMapper = this.this$0.marketValueBreakdownMapper;
        return portfolioMarketValueBreakdownMapper.mapFrom((PortfolioMarketValueBreakdown) obj);
    }
}
