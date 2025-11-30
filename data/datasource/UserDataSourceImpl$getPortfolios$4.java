package com.moneyfarm.data.datasource;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UserDataSourceImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.datasource.UserDataSourceImpl", f = "UserDataSourceImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {263, 264}, m = "getPortfolios", n = {"accountId", "accountIds", "raise$iv$iv$iv", "$this$getPortfolios_u24lambda_u2432", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-UserDataSourceImpl$getPortfolios$5", "accountId", "accountIds", "raise$iv$iv$iv", "$this$getPortfolios_u24lambda_u2432", "$this$flatMap$iv", "$this$flatMapTo$iv$iv", "destination$iv$iv", "element$iv$iv", g.h, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-UserDataSourceImpl$getPortfolios$5", "$i$f$flatMap", "$i$f$flatMapTo", "$i$a$-flatMap-UserDataSourceImpl$getPortfolios$5$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8"})
/* loaded from: classes9.dex */
public final class UserDataSourceImpl$getPortfolios$4 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    int I$7;
    int I$8;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserDataSourceImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDataSourceImpl$getPortfolios$4(UserDataSourceImpl userDataSourceImpl, Continuation<? super UserDataSourceImpl$getPortfolios$4> continuation) {
        super(continuation);
        this.this$0 = userDataSourceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getPortfolios((String) null, (String[]) null, this);
    }
}
