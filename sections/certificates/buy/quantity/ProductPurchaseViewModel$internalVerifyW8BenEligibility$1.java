package com.moneyfarm.sections.certificates.buy.quantity;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductPurchaseViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseViewModel", f = "ProductPurchaseViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {328}, m = "internalVerifyW8BenEligibility", n = {"raise$iv$iv$iv", "$this$internalVerifyW8BenEligibility_u24lambda_u248", g.h, "productId", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ProductPurchaseViewModel$internalVerifyW8BenEligibility$2", "$i$a$-let-ProductPurchaseViewModel$internalVerifyW8BenEligibility$2$1", "instrumentCurrency"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5"})
/* loaded from: classes10.dex */
public final class ProductPurchaseViewModel$internalVerifyW8BenEligibility$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProductPurchaseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductPurchaseViewModel$internalVerifyW8BenEligibility$1(ProductPurchaseViewModel productPurchaseViewModel, Continuation<? super ProductPurchaseViewModel$internalVerifyW8BenEligibility$1> continuation) {
        super(continuation);
        this.this$0 = productPurchaseViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object internalVerifyW8BenEligibility;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        internalVerifyW8BenEligibility = this.this$0.internalVerifyW8BenEligibility(this);
        return internalVerifyW8BenEligibility;
    }
}
