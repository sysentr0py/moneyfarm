package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UserRepositoryImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.UserRepositoryImpl", f = "UserRepositoryImpl.kt", i = {0, 0, 0, 0, 0, 0}, l = {219}, m = "getUserTermsAndConditionsStatus", n = {"raise$iv$iv$iv", "$this$getUserTermsAndConditionsStatus_u24lambda_u2426", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-UserRepositoryImpl$getUserTermsAndConditionsStatus$2"}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes9.dex */
public final class UserRepositoryImpl$getUserTermsAndConditionsStatus$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRepositoryImpl$getUserTermsAndConditionsStatus$1(UserRepositoryImpl userRepositoryImpl, Continuation<? super UserRepositoryImpl$getUserTermsAndConditionsStatus$1> continuation) {
        super(continuation);
        this.this$0 = userRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getUserTermsAndConditionsStatus(this);
    }
}
