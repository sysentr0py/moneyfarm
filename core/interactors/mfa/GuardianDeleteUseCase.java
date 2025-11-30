package com.moneyfarm.core.interactors.mfa;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.guardian.sdk.Enrollment;
import com.auth0.android.guardian.sdk.networking.Callback;
import com.moneyfarm.core.interactors.AbsUseCase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: GuardianDeleteUseCase.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\nJ\u0012\u0010\u000b\u001a\u00020\f*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\rJ\u001a\u0010\u000e\u001a\u00020\f*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\r2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/core/interactors/mfa/GuardianDeleteUseCase;", "Lcom/moneyfarm/core/interactors/AbsUseCase;", "Lcom/auth0/android/guardian/sdk/Enrollment;", "Ljava/lang/Void;", "guardian", "Lcom/moneyfarm/core/interactors/mfa/GuardianWrapper;", "<init>", "(Lcom/moneyfarm/core/interactors/mfa/GuardianWrapper;)V", "execute", "input", "(Lcom/auth0/android/guardian/sdk/Enrollment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "success", "", "Lkotlinx/coroutines/CancellableContinuation;", "failure", "throwable", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GuardianDeleteUseCase extends AbsUseCase<Enrollment, Void> {
    public static final int $stable = 8;
    private final GuardianWrapper guardian;

    public GuardianDeleteUseCase(GuardianWrapper guardian) {
        Intrinsics.checkNotNullParameter(guardian, "guardian");
        this.guardian = guardian;
    }

    public final void success(CancellableContinuation<? super Void> cancellableContinuation) {
        Intrinsics.checkNotNullParameter(cancellableContinuation, "<this>");
        if (cancellableContinuation.isActive()) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m22924constructorimpl(null));
        }
    }

    public final void failure(CancellableContinuation<? super Void> cancellableContinuation, Throwable throwable) {
        Intrinsics.checkNotNullParameter(cancellableContinuation, "<this>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.guardian.logException(throwable);
        if (cancellableContinuation.isActive()) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m22924constructorimpl(ResultKt.createFailure(throwable)));
        }
    }

    @Override // com.moneyfarm.core.interactors.AbsUseCase
    public Object execute(Enrollment enrollment, Continuation<? super Void> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        this.guardian.delete(enrollment).start(new Callback<Void>() { // from class: com.moneyfarm.core.interactors.mfa.GuardianDeleteUseCase$execute$2$1
            @Override // com.auth0.android.guardian.sdk.networking.Callback
            public void onSuccess(Void response) {
                GuardianDeleteUseCase.this.success(cancellableContinuationImpl2);
            }

            @Override // com.auth0.android.guardian.sdk.networking.Callback
            public void onFailure(Throwable exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                GuardianDeleteUseCase.this.failure(cancellableContinuationImpl2, exception);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
