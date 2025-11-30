package com.moneyfarm.core.salesforcemessaging;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SalesForceMessagingManager.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager$initialize$1$1$1", f = "SalesForceMessagingManager.kt", i = {0}, l = {98}, m = "userVerificationChallenge", n = {"reason"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class SalesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SalesForceMessagingManager$initialize$1$1$1 this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SalesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1(SalesForceMessagingManager$initialize$1$1$1 salesForceMessagingManager$initialize$1$1$1, Continuation<? super SalesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1> continuation) {
        super(continuation);
        this.this$0 = salesForceMessagingManager$initialize$1$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.userVerificationChallenge(null, this);
    }
}
