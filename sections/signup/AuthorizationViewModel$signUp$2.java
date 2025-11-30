package com.moneyfarm.sections.signup;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AuthorizationViewModel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.signup.AuthorizationViewModel$signUp$2", f = "AuthorizationViewModel.kt", i = {1, 1, 2}, l = {158, 160, 166}, m = "invokeSuspend", n = {"reCaptchaToken", "$i$a$-fold-AuthorizationViewModel$signUp$2$result$1", OnfidoLauncher.KEY_RESULT}, s = {"L$0", "I$0", "L$0"})
/* loaded from: classes11.dex */
public final class AuthorizationViewModel$signUp$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveDataResult<List<? extends Auth0Authenticator>>>, Object> {
    final /* synthetic */ boolean $acceptedMarketing;
    final /* synthetic */ String $firstName;
    final /* synthetic */ String $intent;
    final /* synthetic */ String $journey;
    final /* synthetic */ String $password;
    final /* synthetic */ Platform $platform;
    final /* synthetic */ String $referralCode;
    final /* synthetic */ String $username;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ AuthorizationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorizationViewModel$signUp$2(AuthorizationViewModel authorizationViewModel, String str, String str2, String str3, String str4, Platform platform, String str5, boolean z, String str6, Continuation<? super AuthorizationViewModel$signUp$2> continuation) {
        super(2, continuation);
        this.this$0 = authorizationViewModel;
        this.$journey = str;
        this.$intent = str2;
        this.$username = str3;
        this.$password = str4;
        this.$platform = platform;
        this.$firstName = str5;
        this.$acceptedMarketing = z;
        this.$referralCode = str6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthorizationViewModel$signUp$2(this.this$0, this.$journey, this.$intent, this.$username, this.$password, this.$platform, this.$firstName, this.$acceptedMarketing, this.$referralCode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveDataResult<List<? extends Auth0Authenticator>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super LiveDataResult<List<Auth0Authenticator>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveDataResult<List<Auth0Authenticator>>> continuation) {
        return ((AuthorizationViewModel$signUp$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0076, code lost:
    
        if (r14 == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ab A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m20847fetchReCaptchaTokenIoAF18A;
        AuthorizationViewModel$signUp$2 authorizationViewModel$signUp$2;
        ApiResult.Error error;
        Deferred onApiResultAsync;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            m20847fetchReCaptchaTokenIoAF18A = this.this$0.m20847fetchReCaptchaTokenIoAF18A(this);
            if (m20847fetchReCaptchaTokenIoAF18A == coroutine_suspended) {
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                authorizationViewModel$signUp$2 = this;
                error = (ApiResult) obj;
                ApiResult apiResult = error;
                onApiResultAsync = authorizationViewModel$signUp$2.this$0.onApiResultAsync(null, apiResult, true, false, authorizationViewModel$signUp$2.$journey, authorizationViewModel$signUp$2.$intent);
                authorizationViewModel$signUp$2.L$0 = SpillingKt.nullOutSpilledVariable(apiResult);
                authorizationViewModel$signUp$2.label = 3;
                Object await = onApiResultAsync.await(authorizationViewModel$signUp$2);
                return await != coroutine_suspended ? coroutine_suspended : await;
            }
            ResultKt.throwOnFailure(obj);
            m20847fetchReCaptchaTokenIoAF18A = ((Result) obj).getValue();
        }
        AuthorizationViewModel authorizationViewModel = this.this$0;
        String str = this.$username;
        String str2 = this.$password;
        Platform platform = this.$platform;
        String str3 = this.$firstName;
        boolean z = this.$acceptedMarketing;
        String str4 = this.$referralCode;
        Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m20847fetchReCaptchaTokenIoAF18A);
        if (m22927exceptionOrNullimpl == null) {
            String str5 = (String) m20847fetchReCaptchaTokenIoAF18A;
            Datamanager dataManager = authorizationViewModel.getDataManager();
            String key = platform.getKey();
            this.L$0 = SpillingKt.nullOutSpilledVariable(str5);
            this.I$0 = 0;
            this.label = 2;
            authorizationViewModel$signUp$2 = this;
            obj = dataManager.signUp(str, str2, str5, key, str3, z, str4, authorizationViewModel$signUp$2);
        } else {
            authorizationViewModel$signUp$2 = this;
            error = new ApiResult.Error(MfError.INSTANCE.parse(m22927exceptionOrNullimpl));
            ApiResult apiResult2 = error;
            onApiResultAsync = authorizationViewModel$signUp$2.this$0.onApiResultAsync(null, apiResult2, true, false, authorizationViewModel$signUp$2.$journey, authorizationViewModel$signUp$2.$intent);
            authorizationViewModel$signUp$2.L$0 = SpillingKt.nullOutSpilledVariable(apiResult2);
            authorizationViewModel$signUp$2.label = 3;
            Object await2 = onApiResultAsync.await(authorizationViewModel$signUp$2);
            if (await2 != coroutine_suspended) {
            }
        }
    }
}
