package com.moneyfarm.data.network.client;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.authentication.ParameterBuilder;
import com.auth0.android.result.Credentials;
import com.moneyfarm.data.network.service.MfAuth0MfaApi;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfAuth0.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/auth0/android/result/Credentials;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.network.client.MfAuth0$mfaLogin$result$1", f = "MfAuth0.kt", i = {}, l = {258}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class MfAuth0$mfaLogin$result$1 extends SuspendLambda implements Function1<Continuation<? super Credentials>, Object> {
    final /* synthetic */ String $bindingCode;
    final /* synthetic */ String $mfaToken;
    final /* synthetic */ String $oobCode;
    final /* synthetic */ String $otpCode;
    final /* synthetic */ String $recoveryCode;
    int label;
    final /* synthetic */ MfAuth0 this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MfAuth0$mfaLogin$result$1(MfAuth0 mfAuth0, String str, String str2, String str3, String str4, String str5, Continuation<? super MfAuth0$mfaLogin$result$1> continuation) {
        super(1, continuation);
        this.this$0 = mfAuth0;
        this.$mfaToken = str;
        this.$recoveryCode = str2;
        this.$otpCode = str3;
        this.$oobCode = str4;
        this.$bindingCode = str5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MfAuth0$mfaLogin$result$1(this.this$0, this.$mfaToken, this.$recoveryCode, this.$otpCode, this.$oobCode, this.$bindingCode, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Credentials> continuation) {
        return ((MfAuth0$mfaLogin$result$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        MfAuth0MfaApi auth0Api = this.this$0.getAuth0Api();
        Map<String, Object> mutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(ParameterBuilder.CLIENT_ID_KEY, this.this$0.auth0.getClientId()), TuplesKt.to("mfa_token", this.$mfaToken));
        String str = this.$recoveryCode;
        String str2 = this.$otpCode;
        String str3 = this.$oobCode;
        String str4 = this.$bindingCode;
        if (str != null) {
            mutableMapOf.put(ParameterBuilder.GRANT_TYPE_KEY, "http://auth0.com/oauth/grant-type/mfa-recovery-code");
            mutableMapOf.put("recovery_code", str);
        }
        if (str2 != null) {
            mutableMapOf.put(ParameterBuilder.GRANT_TYPE_KEY, "http://auth0.com/oauth/grant-type/mfa-otp");
            mutableMapOf.put("otp", str2);
        }
        if (str3 != null) {
            mutableMapOf.put(ParameterBuilder.GRANT_TYPE_KEY, "http://auth0.com/oauth/grant-type/mfa-oob");
            mutableMapOf.put("oob_code", str3);
        }
        if (str4 != null) {
            mutableMapOf.put("binding_code", str4);
        }
        this.label = 1;
        Object mfaLogin = auth0Api.mfaLogin(mutableMapOf, this);
        return mfaLogin == coroutine_suspended ? coroutine_suspended : mfaLogin;
    }
}
