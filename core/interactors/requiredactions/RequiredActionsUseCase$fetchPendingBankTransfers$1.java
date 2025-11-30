package com.moneyfarm.core.interactors.requiredactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RequiredActionsUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase", f = "RequiredActionsUseCase.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {214, 214}, m = "fetchPendingBankTransfers", n = {"appRouterNavigationLiveEvent", "activityEventLiveEvent", "$this$fetchPendingBankTransfers_u24lambda_u2410", "$i$a$-buildList-RequiredActionsUseCase$fetchPendingBankTransfers$2", "appRouterNavigationLiveEvent", "activityEventLiveEvent", "$this$fetchPendingBankTransfers_u24lambda_u2410", "$i$a$-buildList-RequiredActionsUseCase$fetchPendingBankTransfers$2"}, s = {"L$0", "L$1", "L$3", "I$0", "L$0", "L$1", "L$3", "I$0"})
/* loaded from: classes9.dex */
public final class RequiredActionsUseCase$fetchPendingBankTransfers$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RequiredActionsUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequiredActionsUseCase$fetchPendingBankTransfers$1(RequiredActionsUseCase requiredActionsUseCase, Continuation<? super RequiredActionsUseCase$fetchPendingBankTransfers$1> continuation) {
        super(continuation);
        this.this$0 = requiredActionsUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.fetchPendingBankTransfers(null, null, this);
    }
}
