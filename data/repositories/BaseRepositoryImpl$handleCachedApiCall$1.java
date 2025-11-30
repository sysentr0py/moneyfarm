package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BaseRepositoryImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.BaseRepositoryImpl", f = "BaseRepositoryImpl.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {28, 38, 44, 38, 44}, m = "handleCachedApiCall", n = {"cachePolicy", "retryPolicy", "cacheKey", "cacheService", "apiCallBlock", "cachePolicy", "retryPolicy", "cacheKey", "cacheService", "apiCallBlock", "this_$iv", "retryPolicy$iv", "$i$f$retry", "it$iv", "$i$a$-repeat-BaseRepositoryImpl$retry$1$iv", "$i$a$-retry-BaseRepositoryImpl$handleCachedApiCall$3", "cachePolicy", "retryPolicy", "cacheKey", "cacheService", "apiCallBlock", "this_$iv", "retryPolicy$iv", "apiResult", "$i$f$retry", "it$iv", "$i$a$-repeat-BaseRepositoryImpl$retry$1$iv", "$i$a$-retry-BaseRepositoryImpl$handleCachedApiCall$3", "$i$a$-also-BaseRepositoryImpl$handleCachedApiCall$3$output$1", "cachePolicy", "retryPolicy", "cacheKey", "cacheService", "apiCallBlock", "this_$iv", "retryPolicy$iv", "$i$f$retry", "$i$a$-retry-BaseRepositoryImpl$handleCachedApiCall$3", "cachePolicy", "retryPolicy", "cacheKey", "cacheService", "apiCallBlock", "this_$iv", "retryPolicy$iv", "apiResult", "$i$f$retry", "$i$a$-retry-BaseRepositoryImpl$handleCachedApiCall$3", "$i$a$-also-BaseRepositoryImpl$handleCachedApiCall$3$output$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "I$0", "I$3", "I$4", "I$5", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "I$0", "I$1", "I$2"})
/* loaded from: classes9.dex */
public final class BaseRepositoryImpl$handleCachedApiCall$1<OutPut> extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    Object L$0;
    Object L$1;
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
    final /* synthetic */ BaseRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRepositoryImpl$handleCachedApiCall$1(BaseRepositoryImpl baseRepositoryImpl, Continuation<? super BaseRepositoryImpl$handleCachedApiCall$1> continuation) {
        super(continuation);
        this.this$0 = baseRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.handleCachedApiCall(null, null, null, null, null, this);
    }
}
