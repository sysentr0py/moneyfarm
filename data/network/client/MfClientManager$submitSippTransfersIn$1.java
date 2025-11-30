package com.moneyfarm.data.network.client;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.onfido.android.sdk.capture.ui.OnfidoActivity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfClientManager.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.network.client.MfClientManager", f = "MfClientManager.kt", i = {}, l = {OnfidoActivity.RESULT_EXIT_INVALID_CERTIFICATE}, m = "submitSippTransfersIn", n = {}, s = {})
/* loaded from: classes9.dex */
public final class MfClientManager$submitSippTransfersIn$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MfClientManager this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MfClientManager$submitSippTransfersIn$1(MfClientManager mfClientManager, Continuation<? super MfClientManager$submitSippTransfersIn$1> continuation) {
        super(continuation);
        this.this$0 = mfClientManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.submitSippTransfersIn(this);
    }
}
