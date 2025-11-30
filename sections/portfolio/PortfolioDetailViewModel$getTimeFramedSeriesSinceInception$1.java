package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel", f = "PortfolioDetailViewModel.kt", i = {0, 0, 0, 0}, l = {2243}, m = "getTimeFramedSeriesSinceInception", n = {"type", "performanceType", "exclusions", "retrievePerformanceHistory"}, s = {"L$0", "L$1", "L$2", "Z$0"})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$getTimeFramedSeriesSinceInception$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$getTimeFramedSeriesSinceInception$1(PortfolioDetailViewModel portfolioDetailViewModel, Continuation<? super PortfolioDetailViewModel$getTimeFramedSeriesSinceInception$1> continuation) {
        super(continuation);
        this.this$0 = portfolioDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object timeFramedSeriesSinceInception;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        timeFramedSeriesSinceInception = this.this$0.getTimeFramedSeriesSinceInception(false, null, null, null, this);
        return timeFramedSeriesSinceInception;
    }
}
