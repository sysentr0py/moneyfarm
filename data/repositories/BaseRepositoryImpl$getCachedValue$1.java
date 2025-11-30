package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BaseRepositoryImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.BaseRepositoryImpl", f = "BaseRepositoryImpl.kt", i = {0, 0, 0}, l = {83}, m = "getCachedValue", n = {"cachePolicy", "cacheService", "cacheKey"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes9.dex */
public final class BaseRepositoryImpl$getCachedValue$1<OutPut> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BaseRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRepositoryImpl$getCachedValue$1(BaseRepositoryImpl baseRepositoryImpl, Continuation<? super BaseRepositoryImpl$getCachedValue$1> continuation) {
        super(continuation);
        this.this$0 = baseRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object cachedValue;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        cachedValue = this.this$0.getCachedValue(null, null, null, this);
        return cachedValue;
    }
}
