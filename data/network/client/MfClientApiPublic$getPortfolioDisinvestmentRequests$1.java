package com.moneyfarm.data.network.client;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.onfido.android.sdk.capture.ui.OnfidoActivity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfClientApiPublic.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.network.client.MfClientApiPublic", f = "MfClientApiPublic.kt", i = {0, 0}, l = {OnfidoActivity.RESULT_EXIT_INVALID_CERTIFICATE}, m = "getPortfolioDisinvestmentRequests", n = {"portfolioId", "status"}, s = {"L$0", "L$1"})
/* loaded from: classes9.dex */
public final class MfClientApiPublic$getPortfolioDisinvestmentRequests$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MfClientApiPublic this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MfClientApiPublic$getPortfolioDisinvestmentRequests$1(MfClientApiPublic mfClientApiPublic, Continuation<? super MfClientApiPublic$getPortfolioDisinvestmentRequests$1> continuation) {
        super(continuation);
        this.this$0 = mfClientApiPublic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getPortfolioDisinvestmentRequests(null, null, this);
    }
}
