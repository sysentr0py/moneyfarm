package com.moneyfarm.core.interactors.requiredactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RequiredActionsUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase", f = "RequiredActionsUseCase.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {275, 277, 279}, m = "fetchPensionPendingFindCheckTransfer", n = {"appRouterNavigationLiveEvent", "activityEventLiveEvent", "useSippV2", "appRouterNavigationLiveEvent", "activityEventLiveEvent", "useSippV2", "appRouterNavigationLiveEvent", "activityEventLiveEvent", "useSippV2"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
/* loaded from: classes9.dex */
public final class RequiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RequiredActionsUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1(RequiredActionsUseCase requiredActionsUseCase, Continuation<? super RequiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1> continuation) {
        super(continuation);
        this.this$0 = requiredActionsUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.fetchPensionPendingFindCheckTransfer(null, null, this);
    }
}
