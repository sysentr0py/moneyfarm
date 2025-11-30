package com.moneyfarm.data.datasource;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UserDataSourceImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.datasource.UserDataSourceImpl", f = "UserDataSourceImpl.kt", i = {0}, l = {343}, m = "getPortfolioHistoricalNetContributionSeries", n = {"portfolioId"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class UserDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserDataSourceImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1(UserDataSourceImpl userDataSourceImpl, Continuation<? super UserDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1> continuation) {
        super(continuation);
        this.this$0 = userDataSourceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getPortfolioHistoricalNetContributionSeries(null, this);
    }
}
