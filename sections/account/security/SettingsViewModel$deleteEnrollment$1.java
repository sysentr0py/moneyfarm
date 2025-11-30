package com.moneyfarm.sections.account.security;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.auth0.android.authentication.AuthenticationException;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.core.mappers.Auth0ErrorMapper;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SettingsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.security.SettingsViewModel$deleteEnrollment$1", f = "SettingsViewModel.kt", i = {1, 2, 2}, l = {262, 264, 266}, m = "invokeSuspend", n = {"email", "email", OnfidoLauncher.KEY_RESULT}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class SettingsViewModel$deleteEnrollment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $confirmedPassword;
    final /* synthetic */ String $enrollmentId;
    final /* synthetic */ boolean $generateNewToken;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SettingsViewModel this$0;

    /* compiled from: SettingsViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MfError.TYPE.values().length];
            try {
                iArr[MfError.TYPE.MfaRequired.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel$deleteEnrollment$1(SettingsViewModel settingsViewModel, String str, String str2, boolean z, Continuation<? super SettingsViewModel$deleteEnrollment$1> continuation) {
        super(2, continuation);
        this.this$0 = settingsViewModel;
        this.$confirmedPassword = str;
        this.$enrollmentId = str2;
        this.$generateNewToken = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsViewModel$deleteEnrollment$1(this.this$0, this.$confirmedPassword, this.$enrollmentId, this.$generateNewToken, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsViewModel$deleteEnrollment$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a2, code lost:
    
        if (r12.this$0.getDataManager().suspendableRefreshToken(r12) == r0) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0087 A[Catch: Exception -> 0x0033, TryCatch #0 {Exception -> 0x0033, blocks: (B:8:0x001a, B:9:0x00a5, B:16:0x002b, B:17:0x0081, B:19:0x0087, B:22:0x00b4, B:24:0x00b8, B:26:0x00c1, B:30:0x00d5, B:32:0x00e9, B:33:0x00ef, B:34:0x00fc, B:35:0x0103, B:36:0x00cb, B:38:0x0104, B:39:0x0109, B:40:0x002f, B:41:0x004c, B:43:0x0056, B:45:0x005c, B:47:0x0062, B:51:0x010a, B:52:0x0111, B:54:0x003a), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b4 A[Catch: Exception -> 0x0033, TryCatch #0 {Exception -> 0x0033, blocks: (B:8:0x001a, B:9:0x00a5, B:16:0x002b, B:17:0x0081, B:19:0x0087, B:22:0x00b4, B:24:0x00b8, B:26:0x00c1, B:30:0x00d5, B:32:0x00e9, B:33:0x00ef, B:34:0x00fc, B:35:0x0103, B:36:0x00cb, B:38:0x0104, B:39:0x0109, B:40:0x002f, B:41:0x004c, B:43:0x0056, B:45:0x005c, B:47:0x0062, B:51:0x010a, B:52:0x0111, B:54:0x003a), top: B:2:0x000a }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        LiveEvent liveEvent;
        UserEntity.Contacts contacts;
        String email;
        String str;
        ApiResult apiResult;
        LiveEvent liveEvent2;
        LiveEvent liveEvent3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            liveEvent = this.this$0.mGuardianEnrollmentLiveData;
            liveEvent.setValue(new LiveDataResult.ErrorException(e));
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.getUserDataSource().getUser(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                liveEvent3 = this.this$0.mGuardianEnrollmentLiveData;
                liveEvent3.setValue(new LiveDataResult.Success(null));
                return Unit.INSTANCE;
            }
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            apiResult = (ApiResult) obj;
            if (apiResult instanceof ApiResult.Success) {
                if (!(apiResult instanceof ApiResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                MfError mfError = ((ApiResult.Error) apiResult).getMfError();
                MfError.TYPE type = mfError != null ? mfError.getType() : null;
                if ((type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) == 1) {
                    liveEvent2 = this.this$0.mGuardianEnrollmentLiveData;
                    Auth0ErrorMapper auth0ErrorMapper = this.this$0.getAuth0ErrorMapper();
                    MfError mfError2 = ((ApiResult.Error) apiResult).getMfError();
                    if (mfError2 == null) {
                        mfError2 = MfError.INSTANCE.get();
                    }
                    liveEvent2.setValue(new LiveDataResult.Failure(auth0ErrorMapper.mapFrom(mfError2)));
                    return Unit.INSTANCE;
                }
                throw new AuthenticationException("Error", (Exception) null, 2, (DefaultConstructorMarker) null);
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.L$1 = SpillingKt.nullOutSpilledVariable(apiResult);
            this.label = 3;
        }
        UserEntity userEntity = (UserEntity) ((Either) obj).getOrNull();
        if (userEntity == null || (contacts = userEntity.getContacts()) == null || (email = contacts.getEmail()) == null) {
            throw new IllegalStateException("Email cannot be null");
        }
        this.L$0 = SpillingKt.nullOutSpilledVariable(email);
        this.label = 2;
        obj = this.this$0.getDataManager().deleteMFAAuthenticators(email, this.$confirmedPassword, this.$enrollmentId, this.$generateNewToken, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        str = email;
        apiResult = (ApiResult) obj;
        if (apiResult instanceof ApiResult.Success) {
        }
    }
}
