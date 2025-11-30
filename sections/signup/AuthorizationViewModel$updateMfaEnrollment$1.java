package com.moneyfarm.sections.signup;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AuthorizationViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.signup.AuthorizationViewModel", f = "AuthorizationViewModel.kt", i = {0, 0}, l = {380}, m = "updateMfaEnrollment", n = {"context", "enrollment"}, s = {"L$0", "L$1"})
/* loaded from: classes11.dex */
public final class AuthorizationViewModel$updateMfaEnrollment$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AuthorizationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorizationViewModel$updateMfaEnrollment$1(AuthorizationViewModel authorizationViewModel, Continuation<? super AuthorizationViewModel$updateMfaEnrollment$1> continuation) {
        super(continuation);
        this.this$0 = authorizationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updateMfaEnrollment;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        updateMfaEnrollment = this.this$0.updateMfaEnrollment(null, this);
        return updateMfaEnrollment;
    }
}
