package com.moneyfarm.data.network;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AbsMfClient.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.network.AbsMfClient", f = "AbsMfClient.kt", i = {0, 0}, l = {16}, m = "handleApiCall$suspendImpl", n = {"$this", "apiBlock"}, s = {"L$0", "L$1"})
/* loaded from: classes9.dex */
public final class AbsMfClient$handleApiCall$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbsMfClient this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsMfClient$handleApiCall$1(AbsMfClient absMfClient, Continuation<? super AbsMfClient$handleApiCall$1> continuation) {
        super(continuation);
        this.this$0 = absMfClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbsMfClient.handleApiCall$suspendImpl(this.this$0, null, this);
    }
}
