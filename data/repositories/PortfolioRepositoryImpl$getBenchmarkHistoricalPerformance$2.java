package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.portfolio.BenchmarkPerformanceHistoryMapper;
import com.moneyfarm.data.publicApi.BenchmarkPerformanceHistory;
import com.moneyfarm.domain.entities.portfolio.BenchmarkPerformanceHistoryEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PortfolioRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRepositoryImpl$getBenchmarkHistoricalPerformance$2", f = "PortfolioRepositoryImpl.kt", i = {}, l = {349}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PortfolioRepositoryImpl$getBenchmarkHistoricalPerformance$2 extends SuspendLambda implements Function1<Continuation<? super BenchmarkPerformanceHistoryEntity>, Object> {
    final /* synthetic */ String $code;
    final /* synthetic */ BenchmarkPerformanceHistoryEntity.TimeFrameSize $timeFrameSize;
    int label;
    final /* synthetic */ PortfolioRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioRepositoryImpl$getBenchmarkHistoricalPerformance$2(PortfolioRepositoryImpl portfolioRepositoryImpl, String str, BenchmarkPerformanceHistoryEntity.TimeFrameSize timeFrameSize, Continuation<? super PortfolioRepositoryImpl$getBenchmarkHistoricalPerformance$2> continuation) {
        super(1, continuation);
        this.this$0 = portfolioRepositoryImpl;
        this.$code = str;
        this.$timeFrameSize = timeFrameSize;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRepositoryImpl$getBenchmarkHistoricalPerformance$2(this.this$0, this.$code, this.$timeFrameSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BenchmarkPerformanceHistoryEntity> continuation) {
        return ((PortfolioRepositoryImpl$getBenchmarkHistoricalPerformance$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        BenchmarkPerformanceHistoryMapper benchmarkPerformanceHistoryMapper;
        BenchmarkPerformanceHistoryMapper benchmarkPerformanceHistoryMapper2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            String str = this.$code;
            benchmarkPerformanceHistoryMapper = this.this$0.benchmarkPerformanceHistoryMapper;
            this.label = 1;
            obj = mfClientManagerDelegate.getBenchmarkHistoricalPerformance(str, benchmarkPerformanceHistoryMapper.mapTimeFrameSize(this.$timeFrameSize), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        benchmarkPerformanceHistoryMapper2 = this.this$0.benchmarkPerformanceHistoryMapper;
        return benchmarkPerformanceHistoryMapper2.mapFrom((BenchmarkPerformanceHistory) obj);
    }
}
