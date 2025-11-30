package com.moneyfarm.core.utils;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Message;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfPagingSource.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.utils.MfPagingSource", f = "MfPagingSource.kt", i = {0, 0, 0}, l = {19}, m = "load", n = {Message.JsonKeys.PARAMS, TypedValues.CycleType.S_WAVE_OFFSET, "pageSize"}, s = {"L$0", "I$0", "I$1"})
/* loaded from: classes9.dex */
public final class MfPagingSource$load$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MfPagingSource<T> this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MfPagingSource$load$1(MfPagingSource<T> mfPagingSource, Continuation<? super MfPagingSource$load$1> continuation) {
        super(continuation);
        this.this$0 = mfPagingSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.load(null, this);
    }
}
