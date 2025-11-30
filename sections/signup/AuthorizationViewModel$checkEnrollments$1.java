package com.moneyfarm.sections.signup;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AuthorizationViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.signup.AuthorizationViewModel", f = "AuthorizationViewModel.kt", i = {}, l = {TypedValues.CycleType.TYPE_ALPHA}, m = "checkEnrollments", n = {}, s = {})
/* loaded from: classes11.dex */
public final class AuthorizationViewModel$checkEnrollments$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AuthorizationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorizationViewModel$checkEnrollments$1(AuthorizationViewModel authorizationViewModel, Continuation<? super AuthorizationViewModel$checkEnrollments$1> continuation) {
        super(continuation);
        this.this$0 = authorizationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object checkEnrollments;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        checkEnrollments = this.this$0.checkEnrollments(this);
        return checkEnrollments;
    }
}
