package com.moneyfarm.core.interactors.activities;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetActivitiesUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.activities.GetActivitiesUseCase", f = "GetActivitiesUseCase.kt", i = {0, 0}, l = {581}, m = "destinationName", n = {"portfolioId", "revertToAvailableCash"}, s = {"L$0", "Z$0"})
/* loaded from: classes9.dex */
public final class GetActivitiesUseCase$destinationName$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetActivitiesUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetActivitiesUseCase$destinationName$1(GetActivitiesUseCase getActivitiesUseCase, Continuation<? super GetActivitiesUseCase$destinationName$1> continuation) {
        super(continuation);
        this.this$0 = getActivitiesUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object destinationName;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        destinationName = this.this$0.destinationName(null, false, this);
        return destinationName;
    }
}
