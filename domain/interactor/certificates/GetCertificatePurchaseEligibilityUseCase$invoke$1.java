package com.moneyfarm.domain.interactor.certificates;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetCertificatePurchaseEligibilityUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.domain.interactor.certificates.GetCertificatePurchaseEligibilityUseCase", f = "GetCertificatePurchaseEligibilityUseCase.kt", i = {}, l = {10}, m = "invoke", n = {}, s = {})
/* loaded from: classes9.dex */
public final class GetCertificatePurchaseEligibilityUseCase$invoke$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetCertificatePurchaseEligibilityUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCertificatePurchaseEligibilityUseCase$invoke$1(GetCertificatePurchaseEligibilityUseCase getCertificatePurchaseEligibilityUseCase, Continuation<? super GetCertificatePurchaseEligibilityUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = getCertificatePurchaseEligibilityUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.invoke(this);
    }
}
