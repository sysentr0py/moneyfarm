package com.moneyfarm.core.interactors.mfa;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.guardian.sdk.Enrollment;
import com.auth0.android.guardian.sdk.ParcelableNotification;
import com.auth0.android.guardian.sdk.networking.Callback;
import com.moneyfarm.core.interactors.AbsUseCase;
import com.moneyfarm.data.preferences.EnrollmentManager;
import io.sentry.protocol.Response;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: GuardianAllowAuthorizationUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/core/interactors/mfa/GuardianAllowAuthorizationUseCase;", "Lcom/moneyfarm/core/interactors/AbsUseCase;", "Lcom/auth0/android/guardian/sdk/ParcelableNotification;", "", "guardian", "Lcom/moneyfarm/core/interactors/mfa/GuardianWrapper;", "enrollmentManager", "Lcom/moneyfarm/data/preferences/EnrollmentManager;", "<init>", "(Lcom/moneyfarm/core/interactors/mfa/GuardianWrapper;Lcom/moneyfarm/data/preferences/EnrollmentManager;)V", "execute", "input", "(Lcom/auth0/android/guardian/sdk/ParcelableNotification;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GuardianCallback", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GuardianAllowAuthorizationUseCase extends AbsUseCase<ParcelableNotification, Unit> {
    public static final int $stable = 8;
    private final EnrollmentManager enrollmentManager;
    private final GuardianWrapper guardian;

    public GuardianAllowAuthorizationUseCase(GuardianWrapper guardian, EnrollmentManager enrollmentManager) {
        Intrinsics.checkNotNullParameter(guardian, "guardian");
        Intrinsics.checkNotNullParameter(enrollmentManager, "enrollmentManager");
        this.guardian = guardian;
        this.enrollmentManager = enrollmentManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.core.interactors.AbsUseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute(ParcelableNotification parcelableNotification, Continuation<? super Unit> continuation) {
        GuardianAllowAuthorizationUseCase$execute$1 guardianAllowAuthorizationUseCase$execute$1;
        int i;
        if (continuation instanceof GuardianAllowAuthorizationUseCase$execute$1) {
            guardianAllowAuthorizationUseCase$execute$1 = (GuardianAllowAuthorizationUseCase$execute$1) continuation;
            if ((guardianAllowAuthorizationUseCase$execute$1.label & Integer.MIN_VALUE) != 0) {
                guardianAllowAuthorizationUseCase$execute$1.label -= Integer.MIN_VALUE;
                Object obj = guardianAllowAuthorizationUseCase$execute$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = guardianAllowAuthorizationUseCase$execute$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    guardianAllowAuthorizationUseCase$execute$1.L$0 = parcelableNotification;
                    guardianAllowAuthorizationUseCase$execute$1.I$0 = 0;
                    guardianAllowAuthorizationUseCase$execute$1.label = 1;
                    GuardianAllowAuthorizationUseCase$execute$1 guardianAllowAuthorizationUseCase$execute$12 = guardianAllowAuthorizationUseCase$execute$1;
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(guardianAllowAuthorizationUseCase$execute$12), 1);
                    cancellableContinuationImpl.initCancellability();
                    CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                    Enrollment enrollmentData = this.enrollmentManager.getEnrollmentData();
                    if (enrollmentData != null && parcelableNotification != null) {
                        this.guardian.allow(parcelableNotification, enrollmentData).start(new GuardianCallback(cancellableContinuationImpl2, this.guardian));
                    } else {
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuationImpl2.resumeWith(Result.m22924constructorimpl(ResultKt.createFailure(new IllegalStateException("Enrollment data or guardian notification are missing"))));
                    }
                    Object result = cancellableContinuationImpl.getResult();
                    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(guardianAllowAuthorizationUseCase$execute$12);
                    }
                    if (result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = guardianAllowAuthorizationUseCase$execute$1.I$0;
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }
        guardianAllowAuthorizationUseCase$execute$1 = new GuardianAllowAuthorizationUseCase$execute$1(this, continuation);
        Object obj2 = guardianAllowAuthorizationUseCase$execute$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = guardianAllowAuthorizationUseCase$execute$1.label;
        if (i != 0) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GuardianAllowAuthorizationUseCase.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/core/interactors/mfa/GuardianAllowAuthorizationUseCase$GuardianCallback;", "Lcom/auth0/android/guardian/sdk/networking/Callback;", "Ljava/lang/Void;", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "", "guardian", "Lcom/moneyfarm/core/interactors/mfa/GuardianWrapper;", "<init>", "(Lkotlinx/coroutines/CancellableContinuation;Lcom/moneyfarm/core/interactors/mfa/GuardianWrapper;)V", "onSuccess", Response.TYPE, "onFailure", "exception", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class GuardianCallback implements Callback<Void> {
        private final CancellableContinuation<Unit> continuation;
        private final GuardianWrapper guardian;

        /* JADX WARN: Multi-variable type inference failed */
        public GuardianCallback(CancellableContinuation<? super Unit> continuation, GuardianWrapper guardian) {
            Intrinsics.checkNotNullParameter(continuation, "continuation");
            Intrinsics.checkNotNullParameter(guardian, "guardian");
            this.continuation = continuation;
            this.guardian = guardian;
        }

        @Override // com.auth0.android.guardian.sdk.networking.Callback
        public void onSuccess(Void response) {
            CancellableContinuation<Unit> cancellableContinuation = this.continuation;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m22924constructorimpl(Unit.INSTANCE));
        }

        @Override // com.auth0.android.guardian.sdk.networking.Callback
        public void onFailure(Throwable exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.guardian.logException(exception);
            CancellableContinuation<Unit> cancellableContinuation = this.continuation;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m22924constructorimpl(ResultKt.createFailure(exception)));
        }
    }
}
