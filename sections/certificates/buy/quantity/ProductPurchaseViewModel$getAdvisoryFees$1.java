package com.moneyfarm.sections.certificates.buy.quantity;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductPurchaseViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseViewModel", f = "ProductPurchaseViewModel.kt", i = {0}, l = {223}, m = "getAdvisoryFees", n = {"state"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class ProductPurchaseViewModel$getAdvisoryFees$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProductPurchaseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductPurchaseViewModel$getAdvisoryFees$1(ProductPurchaseViewModel productPurchaseViewModel, Continuation<? super ProductPurchaseViewModel$getAdvisoryFees$1> continuation) {
        super(continuation);
        this.this$0 = productPurchaseViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object advisoryFees;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        advisoryFees = this.this$0.getAdvisoryFees(null, this);
        return advisoryFees;
    }
}
