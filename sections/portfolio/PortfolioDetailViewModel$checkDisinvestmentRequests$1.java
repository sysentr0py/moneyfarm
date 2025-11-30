package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel", f = "PortfolioDetailViewModel.kt", i = {0}, l = {582}, m = "checkDisinvestmentRequests", n = {"portfolioId"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$checkDisinvestmentRequests$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$checkDisinvestmentRequests$1(PortfolioDetailViewModel portfolioDetailViewModel, Continuation<? super PortfolioDetailViewModel$checkDisinvestmentRequests$1> continuation) {
        super(continuation);
        this.this$0 = portfolioDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object checkDisinvestmentRequests;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        checkDisinvestmentRequests = this.this$0.checkDisinvestmentRequests(null, this);
        return checkDisinvestmentRequests;
    }
}
