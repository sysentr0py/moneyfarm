package com.moneyfarm.core.interactors.fees;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetCustomManagementFeesUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.fees.GetCustomManagementFeesUseCase", f = "GetCustomManagementFeesUseCase.kt", i = {0, 0, 0, 0, 0, 0}, l = {26}, m = "invoke", n = {"platform", "cachePolicy", "product", "investmentStyle", "investmentAllocationList", "distributionChannel"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes9.dex */
public final class GetCustomManagementFeesUseCase$invoke$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetCustomManagementFeesUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCustomManagementFeesUseCase$invoke$1(GetCustomManagementFeesUseCase getCustomManagementFeesUseCase, Continuation<? super GetCustomManagementFeesUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = getCustomManagementFeesUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.invoke(null, null, null, null, null, null, this);
    }
}
