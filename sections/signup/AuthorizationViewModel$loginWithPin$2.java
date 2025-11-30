package com.moneyfarm.sections.signup;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.mappers.Auth0ErrorMapper;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.pdfview.subsamplincscaleimageview.SubsamplingScaleImageView;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AuthorizationViewModel.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.signup.AuthorizationViewModel$loginWithPin$2", f = "AuthorizationViewModel.kt", i = {1, 2, 3, 4, 4, 4, 5}, l = {176, 178, 179, SubsamplingScaleImageView.ORIENTATION_180, 181, 184}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT, SentryBaseEvent.JsonKeys.USER, "$i$a$-let-AuthorizationViewModel$loginWithPin$2$1", OnfidoLauncher.KEY_RESULT}, s = {"L$0", "L$0", "L$0", "L$0", "L$1", "I$0", "L$0"})
/* loaded from: classes11.dex */
public final class AuthorizationViewModel$loginWithPin$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveDataResult<Boolean>>, Object> {
    final /* synthetic */ Activity $activity;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AuthorizationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorizationViewModel$loginWithPin$2(AuthorizationViewModel authorizationViewModel, Activity activity, Continuation<? super AuthorizationViewModel$loginWithPin$2> continuation) {
        super(2, continuation);
        this.this$0 = authorizationViewModel;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthorizationViewModel$loginWithPin$2(this.this$0, this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveDataResult<Boolean>> continuation) {
        return ((AuthorizationViewModel$loginWithPin$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00fb, code lost:
    
        if (r13 == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00db, code lost:
    
        if (com.moneyfarm.sections.signup.AuthorizationViewModel.updateFeatureProviders$default(r4, r5, false, null, null, r9, 12, null) == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ae, code lost:
    
        if (r13 == r0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (r12.this$0.getGetAppPreferencesUseCase().execute((java.lang.Void) null, (kotlin.coroutines.Continuation<? super java.lang.Boolean>) r12) != r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0121, code lost:
    
        if (r13 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x005a, code lost:
    
        if (r13 == r0) goto L14;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00e7  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MfErrorEntity.EmptyError emptyError;
        Auth0ErrorMapper auth0ErrorMapper;
        Object updateMfaEnrollment;
        ApiResult apiResult;
        AuthorizationViewModel$loginWithPin$2 authorizationViewModel$loginWithPin$2;
        boolean isMFALoginEnabled;
        Object checkEnrollments;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.this$0.getDataManager().pinLogin(this);
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                ApiResult apiResult2 = (ApiResult) obj;
                if (apiResult2 instanceof ApiResult.Success) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(apiResult2);
                    this.label = 2;
                    updateMfaEnrollment = this.this$0.updateMfaEnrollment(this.$activity, this);
                    if (updateMfaEnrollment != coroutine_suspended) {
                        apiResult = apiResult2;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(apiResult);
                        this.label = 3;
                        break;
                    }
                    return coroutine_suspended;
                }
                if (!(apiResult2 instanceof ApiResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                MfError mfError = ((ApiResult.Error) apiResult2).getMfError();
                if (mfError != null) {
                    auth0ErrorMapper = this.this$0.auth0ErrorMapper;
                    emptyError = auth0ErrorMapper.mapFrom(mfError);
                    break;
                }
                emptyError = MfErrorEntity.EmptyError.INSTANCE;
                return new LiveDataResult.Failure(emptyError);
            case 2:
                apiResult = (ApiResult) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(apiResult);
                this.label = 3;
                break;
            case 3:
                apiResult = (ApiResult) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(apiResult);
                this.label = 4;
                obj = this.this$0.getUserDataSource().getUser(this);
                break;
            case 4:
                apiResult = (ApiResult) this.L$0;
                ResultKt.throwOnFailure(obj);
                UserEntity userEntity = (UserEntity) ((Either) obj).getOrNull();
                if (userEntity != null) {
                    AuthorizationViewModel authorizationViewModel = this.this$0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(apiResult);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity);
                    this.I$0 = 0;
                    this.label = 5;
                    authorizationViewModel$loginWithPin$2 = this;
                    break;
                }
                authorizationViewModel$loginWithPin$2 = this;
                isMFALoginEnabled = authorizationViewModel$loginWithPin$2.this$0.isMFALoginEnabled();
                if (isMFALoginEnabled) {
                    authorizationViewModel$loginWithPin$2.L$0 = SpillingKt.nullOutSpilledVariable(apiResult);
                    authorizationViewModel$loginWithPin$2.L$1 = null;
                    authorizationViewModel$loginWithPin$2.label = 6;
                    checkEnrollments = authorizationViewModel$loginWithPin$2.this$0.checkEnrollments(authorizationViewModel$loginWithPin$2);
                    break;
                }
                return new LiveDataResult.Success(Boxing.boxBoolean(true));
            case 5:
                apiResult = (ApiResult) this.L$0;
                ResultKt.throwOnFailure(obj);
                authorizationViewModel$loginWithPin$2 = this;
                isMFALoginEnabled = authorizationViewModel$loginWithPin$2.this$0.isMFALoginEnabled();
                if (isMFALoginEnabled) {
                }
                return new LiveDataResult.Success(Boxing.boxBoolean(true));
            case 6:
                ResultKt.throwOnFailure(obj);
                return new LiveDataResult.Success(Boxing.boxBoolean(true));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
