package com.moneyfarm.core.interactors.push;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DeletePushDeviceUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.push.DeletePushDeviceUseCase", f = "DeletePushDeviceUseCase.kt", i = {0, 0}, l = {14}, m = "execute", n = {"input", "deviceId"}, s = {"L$0", "L$1"})
/* loaded from: classes9.dex */
public final class DeletePushDeviceUseCase$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DeletePushDeviceUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeletePushDeviceUseCase$execute$1(DeletePushDeviceUseCase deletePushDeviceUseCase, Continuation<? super DeletePushDeviceUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = deletePushDeviceUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((Unit) null, (Continuation<? super Unit>) this);
    }
}
