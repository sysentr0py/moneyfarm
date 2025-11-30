package com.moneyfarm.sections.signup;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.moneyfarm.core.mappers.Auth0ErrorMapper;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
@DebugMetadata(c = "com.moneyfarm.sections.signup.AuthorizationViewModel$mfaLogin$1$1", f = "AuthorizationViewModel.kt", i = {1}, l = {280, 281}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class AuthorizationViewModel$mfaLogin$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ String $bindingCode;
    final /* synthetic */ String $mfaToken;
    final /* synthetic */ String $oobCode;
    final /* synthetic */ String $otpCode;
    final /* synthetic */ String $recoveryCode;
    final /* synthetic */ MutableLiveData<LiveDataResult<String>> $this_apply;
    final /* synthetic */ boolean $updateUser;
    Object L$0;
    int label;
    final /* synthetic */ AuthorizationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorizationViewModel$mfaLogin$1$1(String str, AuthorizationViewModel authorizationViewModel, String str2, String str3, String str4, String str5, boolean z, Activity activity, MutableLiveData<LiveDataResult<String>> mutableLiveData, Continuation<? super AuthorizationViewModel$mfaLogin$1$1> continuation) {
        super(2, continuation);
        this.$mfaToken = str;
        this.this$0 = authorizationViewModel;
        this.$recoveryCode = str2;
        this.$otpCode = str3;
        this.$oobCode = str4;
        this.$bindingCode = str5;
        this.$updateUser = z;
        this.$activity = activity;
        this.$this_apply = mutableLiveData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthorizationViewModel$mfaLogin$1$1(this.$mfaToken, this.this$0, this.$recoveryCode, this.$otpCode, this.$oobCode, this.$bindingCode, this.$updateUser, this.$activity, this.$this_apply, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AuthorizationViewModel$mfaLogin$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009b, code lost:
    
        if (r13 == null) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0066 A[Catch: Exception -> 0x0022, TryCatch #0 {Exception -> 0x0022, blocks: (B:7:0x0012, B:8:0x0062, B:10:0x0066, B:14:0x0070, B:16:0x0074, B:17:0x0085, B:19:0x0089, B:21:0x0091, B:23:0x00a1, B:24:0x009d, B:25:0x00ac, B:26:0x00b1, B:29:0x001e, B:30:0x004b, B:36:0x002d), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0070 A[Catch: Exception -> 0x0022, TryCatch #0 {Exception -> 0x0022, blocks: (B:7:0x0012, B:8:0x0062, B:10:0x0066, B:14:0x0070, B:16:0x0074, B:17:0x0085, B:19:0x0089, B:21:0x0091, B:23:0x00a1, B:24:0x009d, B:25:0x00ac, B:26:0x00b1, B:29:0x001e, B:30:0x004b, B:36:0x002d), top: B:2:0x0008 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object updateMfaEnrollment;
        ApiResult apiResult;
        MfErrorEntity.EmptyError emptyError;
        Auth0ErrorMapper auth0ErrorMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            this.$this_apply.postValue(new LiveDataResult.ErrorException(e));
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$mfaToken != null) {
                this.label = 1;
                obj = this.this$0.getDataManager().mfaLogin(this.$mfaToken, this.$recoveryCode, this.$otpCode, this.$oobCode, this.$bindingCode, this.$updateUser, this);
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
            if (!this.$updateUser) {
                this.this$0.onApiResult(this.$activity, apiResult, this.$this_apply);
            } else if (apiResult instanceof ApiResult.Success) {
                this.$this_apply.postValue(new LiveDataResult.Success(((ApiResult.Success) apiResult).getValue()));
            } else {
                if (!(apiResult instanceof ApiResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                MfError mfError = ((ApiResult.Error) apiResult).getMfError();
                if (mfError != null) {
                    auth0ErrorMapper = this.this$0.auth0ErrorMapper;
                    emptyError = auth0ErrorMapper.mapFrom(mfError);
                }
                emptyError = MfErrorEntity.EmptyError.INSTANCE;
                this.$this_apply.postValue(new LiveDataResult.Failure(emptyError));
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        ApiResult apiResult2 = (ApiResult) obj;
        this.L$0 = apiResult2;
        this.label = 2;
        updateMfaEnrollment = this.this$0.updateMfaEnrollment(this.$activity, this);
        if (updateMfaEnrollment != coroutine_suspended) {
            apiResult = apiResult2;
            if (!this.$updateUser) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
