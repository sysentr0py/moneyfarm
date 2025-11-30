package com.moneyfarm.core.interactors.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PensionsUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.pension.PensionsUseCase", f = "PensionsUseCase.kt", i = {0}, l = {56}, m = "getSippApplication", n = {"sippVersion"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class PensionsUseCase$getSippApplication$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PensionsUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PensionsUseCase$getSippApplication$1(PensionsUseCase pensionsUseCase, Continuation<? super PensionsUseCase$getSippApplication$1> continuation) {
        super(continuation);
        this.this$0 = pensionsUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getSippApplication(this);
    }
}
