package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LifeInsuranceContractConsentViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentViewModel", f = "LifeInsuranceContractConsentViewModel.kt", i = {}, l = {81}, m = "getBrokerageMandateHtml", n = {}, s = {})
/* loaded from: classes10.dex */
public final class LifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LifeInsuranceContractConsentViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$1(LifeInsuranceContractConsentViewModel lifeInsuranceContractConsentViewModel, Continuation<? super LifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$1> continuation) {
        super(continuation);
        this.this$0 = lifeInsuranceContractConsentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getBrokerageMandateHtml(this);
    }
}
