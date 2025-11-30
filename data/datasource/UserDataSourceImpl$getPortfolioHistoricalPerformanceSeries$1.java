package com.moneyfarm.data.datasource;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UserDataSourceImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.datasource.UserDataSourceImpl", f = "UserDataSourceImpl.kt", i = {0, 0, 0, 0}, l = {350}, m = "getPortfolioHistoricalPerformanceSeries", n = {"portfolioId", "type", "from", TypedValues.TransitionType.S_TO}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes9.dex */
public final class UserDataSourceImpl$getPortfolioHistoricalPerformanceSeries$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserDataSourceImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDataSourceImpl$getPortfolioHistoricalPerformanceSeries$1(UserDataSourceImpl userDataSourceImpl, Continuation<? super UserDataSourceImpl$getPortfolioHistoricalPerformanceSeries$1> continuation) {
        super(continuation);
        this.this$0 = userDataSourceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getPortfolioHistoricalPerformanceSeries(null, null, null, null, this);
    }
}
