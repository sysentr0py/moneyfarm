package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel", f = "PortfolioDetailViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {1253}, m = "reloadAssetAllocation", n = {"portfolio", "investmentAllocation", "investmentStyle", "portfolioType", "components", "modelPortfolioBreakdown", g.h, "$i$a$-let-PortfolioDetailViewModel$reloadAssetAllocation$composition$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$reloadAssetAllocation$2 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$reloadAssetAllocation$2(PortfolioDetailViewModel portfolioDetailViewModel, Continuation<? super PortfolioDetailViewModel$reloadAssetAllocation$2> continuation) {
        super(continuation);
        this.this$0 = portfolioDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object reloadAssetAllocation;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        reloadAssetAllocation = this.this$0.reloadAssetAllocation(null, null, null, null, this);
        return reloadAssetAllocation;
    }
}
