package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BaseRepositoryImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.BaseRepositoryImpl", f = "BaseRepositoryImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL, ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL}, m = "handleApiCall", n = {"retryPolicy", "apiCallBlock", "this_$iv", "retryPolicy$iv", "$i$f$retry", "it$iv", "$i$a$-repeat-BaseRepositoryImpl$retry$1$iv", "$i$a$-retry-BaseRepositoryImpl$handleApiCall$3", "retryPolicy", "apiCallBlock", "this_$iv", "retryPolicy$iv", "$i$f$retry", "$i$a$-retry-BaseRepositoryImpl$handleApiCall$3"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"})
/* loaded from: classes9.dex */
public final class BaseRepositoryImpl$handleApiCall$1<OutPut> extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BaseRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRepositoryImpl$handleApiCall$1(BaseRepositoryImpl baseRepositoryImpl, Continuation<? super BaseRepositoryImpl$handleApiCall$1> continuation) {
        super(continuation);
        this.this$0 = baseRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.handleApiCall(null, null, this);
    }
}
