package com.moneyfarm.core.interactors.mfa;

import android.content.Context;
import android.os.Build;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.guardian.sdk.CurrentDevice;
import com.auth0.android.guardian.sdk.Enrollment;
import com.auth0.android.guardian.sdk.networking.Callback;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.moneyfarm.core.interactors.AbsUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianEnrollUseCase;
import io.sentry.protocol.Request;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: GuardianEnrollUseCase.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\u0003J\u0018\u0010\u0011\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\u00030\u000f2\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/core/interactors/mfa/GuardianEnrollUseCase;", "Lcom/moneyfarm/core/interactors/AbsUseCase;", "Lcom/moneyfarm/core/interactors/mfa/GuardianEnrollUseCase$Input;", "Lcom/auth0/android/guardian/sdk/Enrollment;", "guardian", "Lcom/moneyfarm/core/interactors/mfa/GuardianWrapper;", RemoteConfigComponent.DEFAULT_NAMESPACE, "Lcom/google/firebase/messaging/FirebaseMessaging;", "<init>", "(Lcom/moneyfarm/core/interactors/mfa/GuardianWrapper;Lcom/google/firebase/messaging/FirebaseMessaging;)V", "execute", "input", "(Lcom/moneyfarm/core/interactors/mfa/GuardianEnrollUseCase$Input;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "success", "", "Lkotlinx/coroutines/CancellableContinuation;", "enrollment", "failure", "throwable", "", "Input", "FullFCMTokenException", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GuardianEnrollUseCase extends AbsUseCase<Input, Enrollment> {
    public static final int $stable = 8;
    private final FirebaseMessaging firebase;
    private final GuardianWrapper guardian;

    public GuardianEnrollUseCase(GuardianWrapper guardian, FirebaseMessaging firebase2) {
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

    /* compiled from: GuardianEnrollUseCase.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/core/interactors/mfa/GuardianEnrollUseCase$Input;", "", "context", "Landroid/content/Context;", "enrollmentUriFromQr", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "getEnrollmentUriFromQr", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Input {
        public static final int $stable = 8;
        private final Context context;
        private final String enrollmentUriFromQr;

        public static /* synthetic */ Input copy$default(Input input, Context context, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                context = input.context;
            }
            if ((i & 2) != 0) {
                str = input.enrollmentUriFromQr;
            }
            return input.copy(context, str);
        }

        /* renamed from: component1, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        /* renamed from: component2, reason: from getter */
        public final String getEnrollmentUriFromQr() {
            return this.enrollmentUriFromQr;
        }

        public final Input copy(Context context, String enrollmentUriFromQr) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(enrollmentUriFromQr, "enrollmentUriFromQr");
            return new Input(context, enrollmentUriFromQr);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.areEqual(this.context, input.context) && Intrinsics.areEqual(this.enrollmentUriFromQr, input.enrollmentUriFromQr);
        }

        public int hashCode() {
            return (this.context.hashCode() * 31) + this.enrollmentUriFromQr.hashCode();
        }

        public String toString() {
            return "Input(context=" + this.context + ", enrollmentUriFromQr=" + this.enrollmentUriFromQr + ")";
        }

        public Input(Context context, String enrollmentUriFromQr) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(enrollmentUriFromQr, "enrollmentUriFromQr");
            this.context = context;
            this.enrollmentUriFromQr = enrollmentUriFromQr;
        }

        public final Context getContext() {
            return this.context;
        }

        public final String getEnrollmentUriFromQr() {
            return this.enrollmentUriFromQr;
        }
    }

    /* compiled from: GuardianEnrollUseCase.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/core/interactors/mfa/GuardianEnrollUseCase$FullFCMTokenException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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
        this.firebase.getToken().addOnCompleteListener(new OnCompleteListener() { // from class: com.moneyfarm.core.interactors.mfa.GuardianEnrollUseCase$execute$2$1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task<String> task) {
                GuardianWrapper guardianWrapper;
                Intrinsics.checkNotNullParameter(task, "task");
                if (!task.isSuccessful()) {
                    GuardianEnrollUseCase guardianEnrollUseCase = GuardianEnrollUseCase.this;
                    CancellableContinuation<Enrollment> cancellableContinuation = cancellableContinuationImpl2;
                    GuardianEnrollUseCase.FullFCMTokenException exception = task.getException();
                    if (exception == null) {
                        exception = new GuardianEnrollUseCase.FullFCMTokenException();
                    }
                    guardianEnrollUseCase.failure(cancellableContinuation, exception);
                    return;
                }
                String result = task.getResult();
                GuardianEnrollUseCase.Input input2 = input;
                final GuardianEnrollUseCase guardianEnrollUseCase2 = GuardianEnrollUseCase.this;
                final CancellableContinuation<Enrollment> cancellableContinuation2 = cancellableContinuationImpl2;
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
                keyPairGenerator.initialize(2048);
                KeyPair generateKeyPair = keyPairGenerator.generateKeyPair();
                CurrentDevice currentDevice = new CurrentDevice(input2.getContext(), result, Build.MODEL);
                try {
                    guardianWrapper = guardianEnrollUseCase2.guardian;
                    String enrollmentUriFromQr = input2.getEnrollmentUriFromQr();
                    Intrinsics.checkNotNull(generateKeyPair);
                    guardianWrapper.enroll(enrollmentUriFromQr, currentDevice, generateKeyPair).start(new Callback<Enrollment>() { // from class: com.moneyfarm.core.interactors.mfa.GuardianEnrollUseCase$execute$2$1$1$1
                        @Override // com.auth0.android.guardian.sdk.networking.Callback
                        public void onSuccess(Enrollment response) {
                            Intrinsics.checkNotNullParameter(response, "response");
                            GuardianEnrollUseCase.this.success(cancellableContinuation2, response);
                        }

                        @Override // com.auth0.android.guardian.sdk.networking.Callback
                        public void onFailure(Throwable exception2) {
                            Intrinsics.checkNotNullParameter(exception2, "exception");
                            GuardianEnrollUseCase.this.failure(cancellableContinuation2, exception2);
                        }
                    });
                } catch (Exception e) {
                    guardianEnrollUseCase2.failure(cancellableContinuation2, e);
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
