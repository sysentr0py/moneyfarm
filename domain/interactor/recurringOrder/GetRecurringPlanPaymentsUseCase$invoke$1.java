package com.moneyfarm.domain.interactor.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetRecurringPlanPaymentsUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.domain.interactor.recurringOrder.GetRecurringPlanPaymentsUseCase", f = "GetRecurringPlanPaymentsUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {14, 15}, m = "invoke", n = {"portfolioId", "raise$iv$iv$iv", "$this$invoke_u24lambda_u242", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-GetRecurringPlanPaymentsUseCase$invoke$2", "portfolioId", "raise$iv$iv$iv", "$this$invoke_u24lambda_u242", "recurringTopUps", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-GetRecurringPlanPaymentsUseCase$invoke$2"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes9.dex */
public final class GetRecurringPlanPaymentsUseCase$invoke$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetRecurringPlanPaymentsUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRecurringPlanPaymentsUseCase$invoke$1(GetRecurringPlanPaymentsUseCase getRecurringPlanPaymentsUseCase, Continuation<? super GetRecurringPlanPaymentsUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = getRecurringPlanPaymentsUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.invoke(null, this);
    }
}
