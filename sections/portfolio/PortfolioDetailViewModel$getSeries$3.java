package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel", f = "PortfolioDetailViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {2184, 2187, 2191, 2201}, m = "getSeries", n = {"portfolio", "supportedPerformanceTypes", "timeFrame", "raise$iv$iv$iv", "$this$getSeries_u24lambda_u24138", TypedValues.TransitionType.S_TO, "from", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioDetailViewModel$getSeries$4", "portfolio", "supportedPerformanceTypes", "timeFrame", "raise$iv$iv$iv", "$this$getSeries_u24lambda_u24138", TypedValues.TransitionType.S_TO, "marketValueSeries", "from", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioDetailViewModel$getSeries$4", "portfolio", "supportedPerformanceTypes", "timeFrame", "raise$iv$iv$iv", "$this$getSeries_u24lambda_u24138", TypedValues.TransitionType.S_TO, "marketValueSeries", "netContributionSeries", "from", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioDetailViewModel$getSeries$4", "portfolio", "supportedPerformanceTypes", "timeFrame", "raise$iv$iv$iv", "$this$getSeries_u24lambda_u24138", TypedValues.TransitionType.S_TO, "marketValueSeries", "netContributionSeries", "performanceMoneyWeightedSeries", "from", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioDetailViewModel$getSeries$4"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$getSeries$3 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$getSeries$3(PortfolioDetailViewModel portfolioDetailViewModel, Continuation<? super PortfolioDetailViewModel$getSeries$3> continuation) {
        super(continuation);
        this.this$0 = portfolioDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object series;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        series = this.this$0.getSeries(null, null, null, this);
        return series;
    }
}
