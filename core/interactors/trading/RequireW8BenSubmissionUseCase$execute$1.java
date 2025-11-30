package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RequireW8BenSubmissionUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.trading.RequireW8BenSubmissionUseCase", f = "RequireW8BenSubmissionUseCase.kt", i = {0}, l = {16}, m = "execute", n = {"input"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class RequireW8BenSubmissionUseCase$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RequireW8BenSubmissionUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequireW8BenSubmissionUseCase$execute$1(RequireW8BenSubmissionUseCase requireW8BenSubmissionUseCase, Continuation<? super RequireW8BenSubmissionUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = requireW8BenSubmissionUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((RequestInstrumentTaxDocumentParams) null, (Continuation<? super Either<? extends MfErrorEntity, Boolean>>) this);
    }
}
