package com.moneyfarm.core.interactors.mfa;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.guardian.sdk.ParcelableNotification;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GuardianAllowAuthorizationUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.mfa.GuardianAllowAuthorizationUseCase", f = "GuardianAllowAuthorizationUseCase.kt", i = {0, 0}, l = {34}, m = "execute", n = {"input", "$i$f$suspendCancellableCoroutine"}, s = {"L$0", "I$0"})
/* loaded from: classes9.dex */
public final class GuardianAllowAuthorizationUseCase$execute$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GuardianAllowAuthorizationUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuardianAllowAuthorizationUseCase$execute$1(GuardianAllowAuthorizationUseCase guardianAllowAuthorizationUseCase, Continuation<? super GuardianAllowAuthorizationUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = guardianAllowAuthorizationUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((ParcelableNotification) null, (Continuation<? super Unit>) this);
    }
}
