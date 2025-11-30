package com.moneyfarm.sections.signup;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AuthorizationViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.signup.AuthorizationViewModel", f = "AuthorizationViewModel.kt", i = {}, l = {146, 146}, m = "fetchReCaptchaToken-IoAF18A", n = {}, s = {})
/* loaded from: classes11.dex */
public final class AuthorizationViewModel$fetchReCaptchaToken$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AuthorizationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorizationViewModel$fetchReCaptchaToken$1(AuthorizationViewModel authorizationViewModel, Continuation<? super AuthorizationViewModel$fetchReCaptchaToken$1> continuation) {
        super(continuation);
        this.this$0 = authorizationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m20847fetchReCaptchaTokenIoAF18A;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        m20847fetchReCaptchaTokenIoAF18A = this.this$0.m20847fetchReCaptchaTokenIoAF18A(this);
        return m20847fetchReCaptchaTokenIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? m20847fetchReCaptchaTokenIoAF18A : Result.m22923boximpl(m20847fetchReCaptchaTokenIoAF18A);
    }
}
