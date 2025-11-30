package com.moneyfarm.sections.certificates.buy.quantity;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$onViewCreated$1;
import com.moneyfarm.sections.certificates.buy.quantity.models.ProductPurchaseState;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductPurchaseFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$onViewCreated$1$1", f = "ProductPurchaseFragment.kt", i = {0}, l = {118}, m = "emit", n = {g.h}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class ProductPurchaseFragment$onViewCreated$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProductPurchaseFragment$onViewCreated$1.AnonymousClass1<T> this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProductPurchaseFragment$onViewCreated$1$1$emit$1(ProductPurchaseFragment$onViewCreated$1.AnonymousClass1<? super T> anonymousClass1, Continuation<? super ProductPurchaseFragment$onViewCreated$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((ProductPurchaseState) null, (Continuation<? super Unit>) this);
    }
}
