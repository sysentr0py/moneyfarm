package com.moneyfarm.sections.signup;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AuthorizationViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.signup.AuthorizationViewModel$loginWithOtp$1$1", f = "AuthorizationViewModel.kt", i = {1}, l = {265, 266}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class AuthorizationViewModel$loginWithOtp$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ String $mfaToken;
    final /* synthetic */ String $otp;
    final /* synthetic */ MutableLiveData<LiveDataResult<List<Auth0Authenticator>>> $this_apply;
    final /* synthetic */ boolean $updateUser;
    Object L$0;
    int label;
    final /* synthetic */ AuthorizationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorizationViewModel$loginWithOtp$1$1(String str, AuthorizationViewModel authorizationViewModel, String str2, boolean z, Activity activity, MutableLiveData<LiveDataResult<List<Auth0Authenticator>>> mutableLiveData, Continuation<? super AuthorizationViewModel$loginWithOtp$1$1> continuation) {
        super(2, continuation);
        this.$mfaToken = str;
        this.this$0 = authorizationViewModel;
        this.$otp = str2;
        this.$updateUser = z;
        this.$activity = activity;
        this.$this_apply = mutableLiveData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthorizationViewModel$loginWithOtp$1$1(this.$mfaToken, this.this$0, this.$otp, this.$updateUser, this.$activity, this.$this_apply, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AuthorizationViewModel$loginWithOtp$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updateMfaEnrollment;
        ApiResult apiResult;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            this.this$0.onApiResult(this.$activity, new ApiResult.Error(MfError.INSTANCE.parse(e)), this.$this_apply);
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$mfaToken != null) {
                this.label = 1;
                obj = this.this$0.getDataManager().loginWithOtp(this.$mfaToken, this.$otp, this.$updateUser, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            apiResult = (ApiResult) this.L$0;
            ResultKt.throwOnFailure(obj);
            this.this$0.onApiResult(this.$activity, apiResult, this.$this_apply);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        ApiResult apiResult2 = (ApiResult) obj;
        this.L$0 = apiResult2;
        this.label = 2;
        updateMfaEnrollment = this.this$0.updateMfaEnrollment(this.$activity, this);
        if (updateMfaEnrollment != coroutine_suspended) {
            apiResult = apiResult2;
            this.this$0.onApiResult(this.$activity, apiResult, this.$this_apply);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
