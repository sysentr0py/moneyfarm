package com.moneyfarm.data.network.client;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfAuth0.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.network.client.MfAuth0", f = "MfAuth0.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9}, l = {328, 330, 332, 339, 344, 351, 363, 372, 377, 384}, m = "deleteMFAAuthenticators", n = {"email", "password", "enrollmentId", "headers", g.h, "generateNewToken", "$i$a$-let-MfAuth0$deleteMFAAuthenticators$2", "email", "password", "enrollmentId", "headers", "$this$deleteMFAAuthenticators_u24lambda_u249", "generateNewToken", "$i$a$-run-MfAuth0$deleteMFAAuthenticators$3", "email", "password", "enrollmentId", "headers", "$this$deleteMFAAuthenticators_u24lambda_u249", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", g.h, "generateNewToken", "$i$a$-run-MfAuth0$deleteMFAAuthenticators$3", "$i$f$map", "$i$f$mapTo", "$i$a$-map-MfAuth0$deleteMFAAuthenticators$3$1", "email", "password", "enrollmentId", "headers", "generateNewToken", "email", "password", "enrollmentId", "generateNewToken", "email", "password", "enrollmentId", "mfaToken", "generateNewToken", "email", "password", "enrollmentId", "mfaToken", "authenticators", "authenticator", "otp", "generateNewToken", "$i$a$-let-MfAuth0$deleteMFAAuthenticators$5", "$i$a$-let-MfAuth0$deleteMFAAuthenticators$5$1", "email", "password", "enrollmentId", "mfaToken", "authenticators", "authenticator", "otp", "loginResult", "headers", g.h, "generateNewToken", "$i$a$-let-MfAuth0$deleteMFAAuthenticators$5", "$i$a$-let-MfAuth0$deleteMFAAuthenticators$5$1", "$i$a$-let-MfAuth0$deleteMFAAuthenticators$5$1$1", "email", "password", "enrollmentId", "mfaToken", "authenticators", "authenticator", "otp", "loginResult", "headers", "$this$deleteMFAAuthenticators_u24lambda_u2415_u24lambda_u2414_u24lambda_u2413", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", g.h, "generateNewToken", "$i$a$-let-MfAuth0$deleteMFAAuthenticators$5", "$i$a$-let-MfAuth0$deleteMFAAuthenticators$5$1", "$i$a$-run-MfAuth0$deleteMFAAuthenticators$5$1$2", "$i$f$map", "$i$f$mapTo", "$i$a$-map-MfAuth0$deleteMFAAuthenticators$5$1$2$1", "email", "password", "enrollmentId", "mfaToken", "authenticators", "authenticator", "otp", "loginResult", "headers", "generateNewToken", "$i$a$-let-MfAuth0$deleteMFAAuthenticators$5", "$i$a$-let-MfAuth0$deleteMFAAuthenticators$5$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "Z$0", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$14", "L$15", "Z$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "I$0", "I$1"})
/* loaded from: classes9.dex */
public final class MfAuth0$deleteMFAAuthenticators$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$16;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MfAuth0 this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MfAuth0$deleteMFAAuthenticators$1(MfAuth0 mfAuth0, Continuation<? super MfAuth0$deleteMFAAuthenticators$1> continuation) {
        super(continuation);
        this.this$0 = mfAuth0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteMFAAuthenticators(null, null, null, false, this);
    }
}
