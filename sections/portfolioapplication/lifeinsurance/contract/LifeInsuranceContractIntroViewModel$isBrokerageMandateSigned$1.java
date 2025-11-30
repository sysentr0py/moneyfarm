package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LifeInsuranceContractIntroViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractIntroViewModel", f = "LifeInsuranceContractIntroViewModel.kt", i = {}, l = {24}, m = "isBrokerageMandateSigned", n = {}, s = {})
/* loaded from: classes10.dex */
public final class LifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LifeInsuranceContractIntroViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1(LifeInsuranceContractIntroViewModel lifeInsuranceContractIntroViewModel, Continuation<? super LifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1> continuation) {
        super(continuation);
        this.this$0 = lifeInsuranceContractIntroViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object isBrokerageMandateSigned;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        isBrokerageMandateSigned = this.this$0.isBrokerageMandateSigned(this);
        return isBrokerageMandateSigned;
    }
}
