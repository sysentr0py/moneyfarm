package com.moneyfarm.data.network.client;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.IConstantsKt;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfClientManager.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.network.client.MfClientManager", f = "MfClientManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {308, 309}, m = "signUp", n = {"email", "password", "reCaptchaToken", "platformKey", "firstName", "referralCode", IConstantsKt.ACCEPTED_MARKETING, "email", "password", "reCaptchaToken", "platformKey", "firstName", "referralCode", OnfidoLauncher.KEY_RESULT, IConstantsKt.ACCEPTED_MARKETING}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0"})
/* loaded from: classes9.dex */
public final class MfClientManager$signUp$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MfClientManager this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MfClientManager$signUp$1(MfClientManager mfClientManager, Continuation<? super MfClientManager$signUp$1> continuation) {
        super(continuation);
        this.this$0 = mfClientManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.signUp(null, null, null, null, null, false, null, this);
    }
}
