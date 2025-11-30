package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LifeInsurancePortfolioApplicationViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationViewModel", f = "LifeInsurancePortfolioApplicationViewModel.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG}, m = "verifyIdDocumentStatus", n = {}, s = {})
/* loaded from: classes10.dex */
public final class LifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LifeInsurancePortfolioApplicationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1(LifeInsurancePortfolioApplicationViewModel lifeInsurancePortfolioApplicationViewModel, Continuation<? super LifeInsurancePortfolioApplicationViewModel$verifyIdDocumentStatus$1> continuation) {
        super(continuation);
        this.this$0 = lifeInsurancePortfolioApplicationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object verifyIdDocumentStatus;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        verifyIdDocumentStatus = this.this$0.verifyIdDocumentStatus(this);
        return verifyIdDocumentStatus;
    }
}
