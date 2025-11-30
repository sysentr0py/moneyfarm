package com.moneyfarm.sections.account.security;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.guardian.sdk.Enrollment;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.core.interactors.mfa.GuardianEnrollUseCase;
import com.moneyfarm.data.preferences.EnrollmentManager;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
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
/* compiled from: SettingsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.security.SettingsViewModel$continueDeviceEnrolling$1$1", f = "SettingsViewModel.kt", i = {1}, l = {198, 200}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class SettingsViewModel$continueDeviceEnrolling$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $qrCode;
    Object L$0;
    int label;
    final /* synthetic */ SettingsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel$continueDeviceEnrolling$1$1(SettingsViewModel settingsViewModel, Context context, String str, Continuation<? super SettingsViewModel$continueDeviceEnrolling$1$1> continuation) {
        super(2, continuation);
        this.this$0 = settingsViewModel;
        this.$context = context;
        this.$qrCode = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsViewModel$continueDeviceEnrolling$1$1(this.this$0, this.$context, this.$qrCode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsViewModel$continueDeviceEnrolling$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LiveEvent liveEvent;
        LiveEvent liveEvent2;
        EnrollmentManager enrollmentManager;
        Enrollment enrollment;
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
            liveEvent2 = this.this$0.mGuardianEnrollmentLiveData;
            liveEvent2.setValue(new LiveDataResult.Loading(false, null, 3, null));
            this.label = 1;
            obj = this.this$0.getGuardianEnrollUseCase().execute(new GuardianEnrollUseCase.Input(this.$context, this.$qrCode), (Continuation<? super Enrollment>) this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                enrollment = (Enrollment) this.L$0;
                ResultKt.throwOnFailure(obj);
                liveEvent3 = this.this$0.mGuardianEnrollmentLiveData;
                liveEvent3.setValue(new LiveDataResult.Success(enrollment));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        Enrollment enrollment2 = (Enrollment) obj;
        enrollmentManager = this.this$0.enrollmentManager;
        enrollmentManager.setEnrollmentData(enrollment2);
        this.L$0 = enrollment2;
        this.label = 2;
        if (this.this$0.getDataManager().suspendableRefreshToken(this) != coroutine_suspended) {
            enrollment = enrollment2;
            liveEvent3 = this.this$0.mGuardianEnrollmentLiveData;
            liveEvent3.setValue(new LiveDataResult.Success(enrollment));
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
