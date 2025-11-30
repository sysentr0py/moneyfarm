package com.moneyfarm.core.interactors.requiredactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RequiredActionsUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase", f = "RequiredActionsUseCase.kt", i = {0, 0}, l = {370}, m = "fetchW8BenFormEligibility", n = {"appRouterNavigationLiveEvent", "activityEventLiveEvent"}, s = {"L$0", "L$1"})
/* loaded from: classes9.dex */
public final class RequiredActionsUseCase$fetchW8BenFormEligibility$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RequiredActionsUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequiredActionsUseCase$fetchW8BenFormEligibility$1(RequiredActionsUseCase requiredActionsUseCase, Continuation<? super RequiredActionsUseCase$fetchW8BenFormEligibility$1> continuation) {
        super(continuation);
        this.this$0 = requiredActionsUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object fetchW8BenFormEligibility;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        fetchW8BenFormEligibility = this.this$0.fetchW8BenFormEligibility(null, null, this);
        return fetchW8BenFormEligibility;
    }
}
