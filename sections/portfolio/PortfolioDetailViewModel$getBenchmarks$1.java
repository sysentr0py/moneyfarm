package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel", f = "PortfolioDetailViewModel.kt", i = {0, 0}, l = {2257}, m = "getBenchmarks", n = {"product", "currency"}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$getBenchmarks$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$getBenchmarks$1(PortfolioDetailViewModel portfolioDetailViewModel, Continuation<? super PortfolioDetailViewModel$getBenchmarks$1> continuation) {
        super(continuation);
        this.this$0 = portfolioDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object benchmarks;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        benchmarks = this.this$0.getBenchmarks(null, null, this);
        return benchmarks;
    }
}
