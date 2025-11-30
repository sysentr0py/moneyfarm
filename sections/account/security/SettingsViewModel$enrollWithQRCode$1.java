package com.moneyfarm.sections.account.security;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.auth0.android.guardian.sdk.Enrollment;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.core.interactors.mfa.GuardianEnrollUseCase;
import com.moneyfarm.data.preferences.EnrollmentManager;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.sections.account.security.SettingsViewModel;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SettingsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.security.SettingsViewModel$enrollWithQRCode$1", f = "SettingsViewModel.kt", i = {1, 2, 2}, l = {135, 151, 153}, m = "invokeSuspend", n = {"email", "email", OnfidoLauncher.KEY_RESULT}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class SettingsViewModel$enrollWithQRCode$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $decodedQrCode;
    final /* synthetic */ String $enrollmentUriFromQr;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SettingsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel$enrollWithQRCode$1(SettingsViewModel settingsViewModel, String str, Context context, String str2, Continuation<? super SettingsViewModel$enrollWithQRCode$1> continuation) {
        super(2, continuation);
        this.this$0 = settingsViewModel;
        this.$decodedQrCode = str;
        this.$context = context;
        this.$enrollmentUriFromQr = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsViewModel$enrollWithQRCode$1(this.this$0, this.$decodedQrCode, this.$context, this.$enrollmentUriFromQr, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsViewModel$enrollWithQRCode$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0048, code lost:
    
        if (r9 == r0) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        LiveEvent liveEvent;
        LiveEvent liveEvent2;
        LiveEvent liveEvent3;
        String str;
        LiveEvent liveEvent4;
        UserEntity.Contacts contacts;
        EnrollmentManager enrollmentManager;
        Enrollment enrollment;
        LiveEvent liveEvent5;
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
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    enrollment = (Enrollment) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    liveEvent5 = this.this$0.mGuardianEnrollmentLiveData;
                    liveEvent5.setValue(new LiveDataResult.Success(enrollment));
                    return Unit.INSTANCE;
                }
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                Enrollment enrollment2 = (Enrollment) obj;
                enrollmentManager = this.this$0.enrollmentManager;
                enrollmentManager.setEnrollmentData(enrollment2);
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = enrollment2;
                this.label = 3;
                if (this.this$0.getDataManager().suspendableRefreshToken(this) != coroutine_suspended) {
                    enrollment = enrollment2;
                    liveEvent5 = this.this$0.mGuardianEnrollmentLiveData;
                    liveEvent5.setValue(new LiveDataResult.Success(enrollment));
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            ResultKt.throwOnFailure(obj);
        }
        UserEntity userEntity = (UserEntity) ((Either) obj).getOrNull();
        String email = (userEntity == null || (contacts = userEntity.getContacts()) == null) ? null : contacts.getEmail();
        liveEvent2 = this.this$0.mGuardianEnrollmentLiveData;
        liveEvent2.setValue(new LiveDataResult.Loading(false, null, 3, null));
        String str2 = this.$decodedQrCode;
        Intrinsics.checkNotNull(str2);
        if (!StringsKt.startsWith$default(str2, "otpauth", false, 2, (Object) null)) {
            liveEvent4 = this.this$0.mGuardianEnrollmentLiveData;
            liveEvent4.setValue(new LiveDataResult.ErrorException(new SettingsViewModel.InvalidQRCodeException()));
        } else {
            if (email != null) {
                String str3 = this.$decodedQrCode;
                Intrinsics.checkNotNull(str3);
                if (StringsKt.contains$default((CharSequence) str3, (CharSequence) email, false, 2, (Object) null)) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(email);
                    this.label = 2;
                    Object execute = this.this$0.getGuardianEnrollUseCase().execute(new GuardianEnrollUseCase.Input(this.$context, this.$enrollmentUriFromQr), (Continuation<? super Enrollment>) this);
                    if (execute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = email;
                    obj = execute;
                    Enrollment enrollment22 = (Enrollment) obj;
                    enrollmentManager = this.this$0.enrollmentManager;
                    enrollmentManager.setEnrollmentData(enrollment22);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = enrollment22;
                    this.label = 3;
                    if (this.this$0.getDataManager().suspendableRefreshToken(this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
            }
            liveEvent3 = this.this$0.mGuardianEnrollmentLiveData;
            if (email == null) {
                email = "<null>";
            }
            liveEvent3.setValue(new LiveDataResult.ErrorException(new SettingsViewModel.UserMismatchException(email)));
        }
        return Unit.INSTANCE;
    }
}
