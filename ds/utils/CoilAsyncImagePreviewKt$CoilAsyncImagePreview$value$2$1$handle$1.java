package com.moneyfarm.ds.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CoilAsyncImagePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.ds.utils.CoilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1", f = "CoilAsyncImagePreview.kt", i = {0, 0}, l = {28}, m = "handle", n = {"imageLoader", "request"}, s = {"L$0", "L$1"})
/* loaded from: classes9.dex */
public final class CoilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CoilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1 this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1(CoilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1 coilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1, Continuation<? super CoilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1$handle$1> continuation) {
        super(continuation);
        this.this$0 = coilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.handle(null, null, this);
    }
}
