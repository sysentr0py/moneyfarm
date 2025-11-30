package com.moneyfarm.sections.newproductintro.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductIntroDetailViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel", f = "ProductIntroDetailViewModel.kt", i = {0, 0, 0}, l = {474}, m = "mustBePatched", n = {ECommerceParamNames.PRODUCTS, "product", "accountErrors"}, s = {"L$0", "L$1", "Z$0"})
/* loaded from: classes10.dex */
public final class ProductIntroDetailViewModel$mustBePatched$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProductIntroDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroDetailViewModel$mustBePatched$1(ProductIntroDetailViewModel productIntroDetailViewModel, Continuation<? super ProductIntroDetailViewModel$mustBePatched$1> continuation) {
        super(continuation);
        this.this$0 = productIntroDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object mustBePatched;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        mustBePatched = this.this$0.mustBePatched(null, null, false, this);
        return mustBePatched;
    }
}
