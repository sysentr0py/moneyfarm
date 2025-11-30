package com.moneyfarm.data.datasource;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UserDataSourceImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.datasource.UserDataSourceImpl", f = "UserDataSourceImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {656, 657, 658, 659}, m = "getAvailableProducts", n = {"portfolioApplicationsEnabledProducts", "raise$iv$iv$iv", "$this$getAvailableProducts_u24lambda_u24117", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-UserDataSourceImpl$getAvailableProducts$3", "portfolioApplicationsEnabledProducts", "raise$iv$iv$iv", "$this$getAvailableProducts_u24lambda_u24117", SentryBaseEvent.JsonKeys.USER, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-UserDataSourceImpl$getAvailableProducts$3", "portfolioApplicationsEnabledProducts", "raise$iv$iv$iv", "$this$getAvailableProducts_u24lambda_u24117", SentryBaseEvent.JsonKeys.USER, "accounts", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-UserDataSourceImpl$getAvailableProducts$3", "portfolioApplicationsEnabledProducts", "raise$iv$iv$iv", "$this$getAvailableProducts_u24lambda_u24117", SentryBaseEvent.JsonKeys.USER, "accounts", "applications", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-UserDataSourceImpl$getAvailableProducts$3"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes9.dex */
public final class UserDataSourceImpl$getAvailableProducts$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserDataSourceImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDataSourceImpl$getAvailableProducts$1(UserDataSourceImpl userDataSourceImpl, Continuation<? super UserDataSourceImpl$getAvailableProducts$1> continuation) {
        super(continuation);
        this.this$0 = userDataSourceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getAvailableProducts(null, this);
    }
}
