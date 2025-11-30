package com.moneyfarm.data.network.client;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfAuth0.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.network.client.MfAuth0", f = "MfAuth0.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {585, 590}, m = "onMfaRequired", n = {"email", "password", "error", "enrollment", "mfaToken", "otp", "$i$a$-let-MfAuth0$onMfaRequired$2", "email", "password", "error", "enrollment", "mfaToken"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes9.dex */
public final class MfAuth0$onMfaRequired$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MfAuth0 this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MfAuth0$onMfaRequired$1(MfAuth0 mfAuth0, Continuation<? super MfAuth0$onMfaRequired$1> continuation) {
        super(continuation);
        this.this$0 = mfAuth0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object onMfaRequired;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        onMfaRequired = this.this$0.onMfaRequired(null, null, null, this);
        return onMfaRequired;
    }
}
