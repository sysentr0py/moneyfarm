package com.moneyfarm.core;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.IConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Datamanager.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.Datamanager", f = "Datamanager.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {373, 373}, m = "signUp", n = {"email", "password", "reCaptchaToken", "platformKey", "firstName", "referralCode", IConstantsKt.ACCEPTED_MARKETING, "email", "password", "reCaptchaToken", "platformKey", "firstName", "referralCode", IConstantsKt.ACCEPTED_MARKETING}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0"})
/* loaded from: classes9.dex */
public final class Datamanager$signUp$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Datamanager this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Datamanager$signUp$1(Datamanager datamanager, Continuation<? super Datamanager$signUp$1> continuation) {
        super(continuation);
        this.this$0 = datamanager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.signUp(null, null, null, null, null, false, null, this);
    }
}
