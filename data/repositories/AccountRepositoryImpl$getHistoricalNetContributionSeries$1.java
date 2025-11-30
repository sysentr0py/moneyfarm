package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AccountRepositoryImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.AccountRepositoryImpl", f = "AccountRepositoryImpl.kt", i = {}, l = {37}, m = "getHistoricalNetContributionSeries", n = {}, s = {})
/* loaded from: classes9.dex */
public final class AccountRepositoryImpl$getHistoricalNetContributionSeries$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AccountRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountRepositoryImpl$getHistoricalNetContributionSeries$1(AccountRepositoryImpl accountRepositoryImpl, Continuation<? super AccountRepositoryImpl$getHistoricalNetContributionSeries$1> continuation) {
        super(continuation);
        this.this$0 = accountRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getHistoricalNetContributionSeries(this);
    }
}
