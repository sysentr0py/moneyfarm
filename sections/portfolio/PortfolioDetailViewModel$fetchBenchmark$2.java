package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.domain.entities.portfolio.BenchmarkPerformanceHistoryEntity;
import com.moneyfarm.sections.portfolio.common.PerformanceBenchmarkComparisonData;
import com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$fetchBenchmark$2", f = "PortfolioDetailViewModel.kt", i = {}, l = {2279}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$fetchBenchmark$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $code;
    int label;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$fetchBenchmark$2(PortfolioDetailViewModel portfolioDetailViewModel, String str, Continuation<? super PortfolioDetailViewModel$fetchBenchmark$2> continuation) {
        super(2, continuation);
        this.this$0 = portfolioDetailViewModel;
        this.$code = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioDetailViewModel$fetchBenchmark$2(this.this$0, this.$code, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioDetailViewModel$fetchBenchmark$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object benchmarkHistoricalPerformance;
        MutableLiveData mPortfolioChartLiveData;
        MutableLiveData mPortfolioChartLiveData2;
        MutableLiveData mPortfolioChartLiveData3;
        MutableLiveData mPortfolioChartLiveData4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            benchmarkHistoricalPerformance = this.this$0.getBenchmarkHistoricalPerformance(this.$code, this);
            if (benchmarkHistoricalPerformance == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            benchmarkHistoricalPerformance = obj;
        }
        Either either = (Either) benchmarkHistoricalPerformance;
        PortfolioDetailViewModel portfolioDetailViewModel = this.this$0;
        String str = this.$code;
        if (either.isRight()) {
            BenchmarkPerformanceHistoryEntity benchmarkPerformanceHistoryEntity = (BenchmarkPerformanceHistoryEntity) ((Either.Right) either).getValue();
            mPortfolioChartLiveData3 = portfolioDetailViewModel.getMPortfolioChartLiveData();
            T value = mPortfolioChartLiveData3.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel");
            PortfolioChartViewHolderModel portfolioChartViewHolderModel = (PortfolioChartViewHolderModel) value;
            mPortfolioChartLiveData4 = portfolioDetailViewModel.getMPortfolioChartLiveData();
            mPortfolioChartLiveData4.setValue(PortfolioChartViewHolderModel.cloneWithParams$default(portfolioChartViewHolderModel, null, null, null, null, PerformanceBenchmarkComparisonData.copy$default(portfolioChartViewHolderModel.getPerformanceBenchmarkComparisonData(), null, null, null, null, null, MapsKt.plus(portfolioChartViewHolderModel.getPerformanceBenchmarkComparisonData().getBenchmarkPerformanceHistory(), TuplesKt.to(str, new PerformanceBenchmarkComparisonData.BenchmarkData.Data(benchmarkPerformanceHistoryEntity.getItems()))), null, null, 223, null), null, false, b.o, null));
        }
        PortfolioDetailViewModel portfolioDetailViewModel2 = this.this$0;
        String str2 = this.$code;
        if (either.isLeft()) {
            mPortfolioChartLiveData = portfolioDetailViewModel2.getMPortfolioChartLiveData();
            T value2 = mPortfolioChartLiveData.getValue();
            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel");
            PortfolioChartViewHolderModel portfolioChartViewHolderModel2 = (PortfolioChartViewHolderModel) value2;
            mPortfolioChartLiveData2 = portfolioDetailViewModel2.getMPortfolioChartLiveData();
            mPortfolioChartLiveData2.setValue(PortfolioChartViewHolderModel.cloneWithParams$default(portfolioChartViewHolderModel2, null, null, null, null, PerformanceBenchmarkComparisonData.copy$default(portfolioChartViewHolderModel2.getPerformanceBenchmarkComparisonData(), null, null, null, null, null, MapsKt.plus(portfolioChartViewHolderModel2.getPerformanceBenchmarkComparisonData().getBenchmarkPerformanceHistory(), TuplesKt.to(str2, PerformanceBenchmarkComparisonData.BenchmarkData.Error.INSTANCE)), null, null, 223, null), null, false, b.o, null));
        }
        return Unit.INSTANCE;
    }
}
