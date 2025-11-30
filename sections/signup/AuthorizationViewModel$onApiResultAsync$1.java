package com.moneyfarm.sections.signup;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import arrow.core.Either;
import com.moneyfarm.core.mappers.Auth0ErrorMapper;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: AuthorizationViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/LiveDataResult;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.signup.AuthorizationViewModel$onApiResultAsync$1", f = "AuthorizationViewModel.kt", i = {3, 3}, l = {113, 115, 117, 118}, m = "invokeSuspend", n = {SentryBaseEvent.JsonKeys.USER, "$i$a$-let-AuthorizationViewModel$onApiResultAsync$1$1"}, s = {"L$0", "I$0"})
/* loaded from: classes11.dex */
public final class AuthorizationViewModel$onApiResultAsync$1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveDataResult<T>>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ ApiResult<T> $apiResult;
    final /* synthetic */ String $intent;
    final /* synthetic */ boolean $isNew;
    final /* synthetic */ String $journey;
    final /* synthetic */ boolean $updateGuardianEnroll;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ AuthorizationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AuthorizationViewModel$onApiResultAsync$1(ApiResult<? extends T> apiResult, boolean z, AuthorizationViewModel authorizationViewModel, Activity activity, boolean z2, String str, String str2, Continuation<? super AuthorizationViewModel$onApiResultAsync$1> continuation) {
        super(2, continuation);
        this.$apiResult = apiResult;
        this.$updateGuardianEnroll = z;
        this.this$0 = authorizationViewModel;
        this.$activity = activity;
        this.$isNew = z2;
        this.$journey = str;
        this.$intent = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthorizationViewModel$onApiResultAsync$1(this.$apiResult, this.$updateGuardianEnroll, this.this$0, this.$activity, this.$isNew, this.$journey, this.$intent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveDataResult<T>> continuation) {
        return ((AuthorizationViewModel$onApiResultAsync$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0099, code lost:
    
        if (r10 == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x009b, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0072, code lost:
    
        if (r10 == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r9.this$0.getGetAppPreferencesUseCase().execute((java.lang.Void) null, (kotlin.coroutines.Continuation<? super java.lang.Boolean>) r9) == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004d, code lost:
    
        if (r10 == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c4, code lost:
    
        if (r10 == null) goto L41;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MfErrorEntity.EmptyError emptyError;
        Auth0ErrorMapper auth0ErrorMapper;
        Object updateMfaEnrollment;
        AuthorizationViewModel$onApiResultAsync$1<T> authorizationViewModel$onApiResultAsync$1;
        Object updateFeatureProviders;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ApiResult<T> apiResult = this.$apiResult;
            if (apiResult instanceof ApiResult.Success) {
                if (this.$updateGuardianEnroll) {
                    this.label = 1;
                    updateMfaEnrollment = this.this$0.updateMfaEnrollment(this.$activity, this);
                }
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
                return new LiveDataResult.Failure(emptyError);
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    authorizationViewModel$onApiResultAsync$1 = this;
                    return new LiveDataResult.Success(((ApiResult.Success) authorizationViewModel$onApiResultAsync$1.$apiResult).getValue());
                }
                ResultKt.throwOnFailure(obj);
                UserEntity userEntity = (UserEntity) ((Either) obj).getOrNull();
                if (userEntity != null) {
                    AuthorizationViewModel authorizationViewModel = this.this$0;
                    boolean z = this.$isNew;
                    String str = this.$journey;
                    String str2 = this.$intent;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                    this.I$0 = 0;
                    this.label = 4;
                    authorizationViewModel$onApiResultAsync$1 = this;
                    updateFeatureProviders = authorizationViewModel.updateFeatureProviders(userEntity, z, str, str2, authorizationViewModel$onApiResultAsync$1);
                }
                authorizationViewModel$onApiResultAsync$1 = this;
                return new LiveDataResult.Success(((ApiResult.Success) authorizationViewModel$onApiResultAsync$1.$apiResult).getValue());
            }
            ResultKt.throwOnFailure(obj);
            this.label = 3;
            obj = this.this$0.getUserDataSource().getUser(this);
        }
        this.label = 2;
    }
}
