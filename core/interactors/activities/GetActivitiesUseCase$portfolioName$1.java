package com.moneyfarm.core.interactors.activities;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetActivitiesUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.activities.GetActivitiesUseCase", f = "GetActivitiesUseCase.kt", i = {0}, l = {584}, m = "portfolioName", n = {"portfolioId"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class GetActivitiesUseCase$portfolioName$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetActivitiesUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetActivitiesUseCase$portfolioName$1(GetActivitiesUseCase getActivitiesUseCase, Continuation<? super GetActivitiesUseCase$portfolioName$1> continuation) {
        super(continuation);
        this.this$0 = getActivitiesUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object portfolioName;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        portfolioName = this.this$0.portfolioName(null, this);
        return portfolioName;
    }
}
