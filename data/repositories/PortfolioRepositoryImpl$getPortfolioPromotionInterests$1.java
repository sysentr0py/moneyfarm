package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioRepositoryImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRepositoryImpl", f = "PortfolioRepositoryImpl.kt", i = {0}, l = {245}, m = "getPortfolioPromotionInterests", n = {"portfolioId"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class PortfolioRepositoryImpl$getPortfolioPromotionInterests$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PortfolioRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioRepositoryImpl$getPortfolioPromotionInterests$1(PortfolioRepositoryImpl portfolioRepositoryImpl, Continuation<? super PortfolioRepositoryImpl$getPortfolioPromotionInterests$1> continuation) {
        super(continuation);
        this.this$0 = portfolioRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getPortfolioPromotionInterests(null, this);
    }
}
