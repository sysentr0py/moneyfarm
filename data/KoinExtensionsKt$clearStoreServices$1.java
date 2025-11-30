package com.moneyfarm.data;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: KoinExtensions.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.KoinExtensionsKt", f = "KoinExtensions.kt", i = {0, 0, 0, 0, 0}, l = {39}, m = "clearStoreServices", n = {"$this$forEach$iv", "element$iv", g.h, "$i$f$forEach", "$i$a$-forEach-KoinExtensionsKt$clearStoreServices$2"}, s = {"L$0", "L$2", "L$3", "I$0", "I$1"})
/* loaded from: classes9.dex */
public final class KoinExtensionsKt$clearStoreServices$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    /* JADX INFO: Access modifiers changed from: package-private */
    public KoinExtensionsKt$clearStoreServices$1(Continuation<? super KoinExtensionsKt$clearStoreServices$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return KoinExtensionsKt.clearStoreServices(this);
    }
}
