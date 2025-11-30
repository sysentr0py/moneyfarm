package com.moneyfarm.core.interactors.mfa;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.guardian.sdk.Enrollment;
import com.auth0.android.guardian.sdk.networking.Callback;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.moneyfarm.core.interactors.AbsUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianUpdateEnrollUseCase;
import io.sentry.protocol.Request;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: GuardianUpdateEnrollUseCase.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0097@¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\u0003J\u0018\u0010\u0011\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\u00030\u000f2\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/core/interactors/mfa/GuardianUpdateEnrollUseCase;", "Lcom/moneyfarm/core/interactors/AbsUseCase;", "Lcom/moneyfarm/core/interactors/mfa/GuardianUpdateEnrollUseCase$Input;", "Lcom/auth0/android/guardian/sdk/Enrollment;", "guardian", "Lcom/moneyfarm/core/interactors/mfa/GuardianWrapper;", RemoteConfigComponent.DEFAULT_NAMESPACE, "Lcom/google/firebase/messaging/FirebaseMessaging;", "<init>", "(Lcom/moneyfarm/core/interactors/mfa/GuardianWrapper;Lcom/google/firebase/messaging/FirebaseMessaging;)V", "execute", "input", "(Lcom/moneyfarm/core/interactors/mfa/GuardianUpdateEnrollUseCase$Input;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "success", "", "Lkotlinx/coroutines/CancellableContinuation;", "enrollment", "failure", "throwable", "", "Input", "FullFCMTokenException", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GuardianUpdateEnrollUseCase extends AbsUseCase<Input, Enrollment> {
    public static final int $stable = 8;
    private final FirebaseMessaging firebase;
    private final GuardianWrapper guardian;

    public GuardianUpdateEnrollUseCase(GuardianWrapper guardian, FirebaseMessaging firebase2) {
        Intrinsics.checkNotNullParameter(guardian, "guardian");
        Intrinsics.checkNotNullParameter(firebase2, "firebase");
        this.guardian = guardian;
        this.firebase = firebase2;
    }

    public final void success(CancellableContinuation<? super Enrollment> cancellableContinuation, Enrollment enrollment) {
        Intrinsics.checkNotNullParameter(cancellableContinuation, "<this>");
        Intrinsics.checkNotNullParameter(enrollment, "enrollment");
        if (cancellableContinuation.isActive()) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m22924constructorimpl(enrollment));
        }
    }

    public final void failure(CancellableContinuation<? super Enrollment> cancellableContinuation, Throwable throwable) {
        Intrinsics.checkNotNullParameter(cancellableContinuation, "<this>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.guardian.logException(throwable);
        if (cancellableContinuation.isActive()) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m22924constructorimpl(ResultKt.createFailure(throwable)));
        }
    }

    /* compiled from: GuardianUpdateEnrollUseCase.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/core/interactors/mfa/GuardianUpdateEnrollUseCase$Input;", "", "enrollment", "Lcom/auth0/android/guardian/sdk/Enrollment;", "context", "Landroid/content/Context;", "<init>", "(Lcom/auth0/android/guardian/sdk/Enrollment;Landroid/content/Context;)V", "getEnrollment", "()Lcom/auth0/android/guardian/sdk/Enrollment;", "getContext", "()Landroid/content/Context;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Input {
        public static final int $stable = 8;
        private final Context context;
        private final Enrollment enrollment;

        public static /* synthetic */ Input copy$default(Input input, Enrollment enrollment, Context context, int i, Object obj) {
            if ((i & 1) != 0) {
                enrollment = input.enrollment;
            }
            if ((i & 2) != 0) {
                context = input.context;
            }
            return input.copy(enrollment, context);
        }

        /* renamed from: component1, reason: from getter */
        public final Enrollment getEnrollment() {
            return this.enrollment;
        }

        /* renamed from: component2, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        public final Input copy(Enrollment enrollment, Context context) {
            Intrinsics.checkNotNullParameter(enrollment, "enrollment");
            Intrinsics.checkNotNullParameter(context, "context");
            return new Input(enrollment, context);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.areEqual(this.enrollment, input.enrollment) && Intrinsics.areEqual(this.context, input.context);
        }

        public int hashCode() {
            return (this.enrollment.hashCode() * 31) + this.context.hashCode();
        }

        public String toString() {
            return "Input(enrollment=" + this.enrollment + ", context=" + this.context + ")";
        }

        public Input(Enrollment enrollment, Context context) {
            Intrinsics.checkNotNullParameter(enrollment, "enrollment");
            Intrinsics.checkNotNullParameter(context, "context");
            this.enrollment = enrollment;
            this.context = context;
        }

        public final Context getContext() {
            return this.context;
        }

        public final Enrollment getEnrollment() {
            return this.enrollment;
        }
    }

    /* compiled from: GuardianUpdateEnrollUseCase.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/core/interactors/mfa/GuardianUpdateEnrollUseCase$FullFCMTokenException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class FullFCMTokenException extends Exception {
        public static final int $stable = 8;

        public FullFCMTokenException() {
            super("FCM Token is null");
        }
    }

    @Override // com.moneyfarm.core.interactors.AbsUseCase
    public Object execute(final Input input, Continuation<? super Enrollment> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        this.firebase.getToken().addOnCompleteListener(new OnCompleteListener() { // from class: com.moneyfarm.core.interactors.mfa.GuardianUpdateEnrollUseCase$execute$2$1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task<String> task) {
                GuardianWrapper guardianWrapper;
                Intrinsics.checkNotNullParameter(task, "task");
                if (!task.isSuccessful()) {
                    GuardianUpdateEnrollUseCase guardianUpdateEnrollUseCase = GuardianUpdateEnrollUseCase.this;
                    CancellableContinuation<Enrollment> cancellableContinuation = cancellableContinuationImpl2;
                    GuardianUpdateEnrollUseCase.FullFCMTokenException exception = task.getException();
                    if (exception == null) {
                        exception = new GuardianUpdateEnrollUseCase.FullFCMTokenException();
                    }
                    guardianUpdateEnrollUseCase.failure(cancellableContinuation, exception);
                    return;
                }
                String result = task.getResult();
                final GuardianUpdateEnrollUseCase guardianUpdateEnrollUseCase2 = GuardianUpdateEnrollUseCase.this;
                final GuardianUpdateEnrollUseCase.Input input2 = input;
                final CancellableContinuation<Enrollment> cancellableContinuation2 = cancellableContinuationImpl2;
                String str = result;
                try {
                    guardianWrapper = guardianUpdateEnrollUseCase2.guardian;
                    guardianWrapper.update(input2.getEnrollment(), Settings.Secure.getString(input2.getContext().getContentResolver(), "android_id"), Build.MODEL, str).start(new Callback<Map<String, ? extends Object>>() { // from class: com.moneyfarm.core.interactors.mfa.GuardianUpdateEnrollUseCase$execute$2$1$1$1
                        @Override // com.auth0.android.guardian.sdk.networking.Callback
                        public void onSuccess(Map<String, ? extends Object> response) {
                            GuardianUpdateEnrollUseCase.this.success(cancellableContinuation2, input2.getEnrollment());
                        }

                        @Override // com.auth0.android.guardian.sdk.networking.Callback
                        public void onFailure(Throwable exception2) {
                            Intrinsics.checkNotNullParameter(exception2, "exception");
                            GuardianUpdateEnrollUseCase.this.failure(cancellableContinuation2, exception2);
                        }
                    });
                } catch (Exception e) {
                    guardianUpdateEnrollUseCase2.failure(cancellableContinuation2, e);
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
