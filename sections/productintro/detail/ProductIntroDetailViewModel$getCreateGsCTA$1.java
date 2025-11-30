package com.moneyfarm.sections.productintro.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductIntroDetailViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.productintro.detail.ProductIntroDetailViewModel", f = "ProductIntroDetailViewModel.kt", i = {}, l = {122}, m = "getCreateGsCTA", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ProductIntroDetailViewModel$getCreateGsCTA$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProductIntroDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroDetailViewModel$getCreateGsCTA$1(ProductIntroDetailViewModel productIntroDetailViewModel, Continuation<? super ProductIntroDetailViewModel$getCreateGsCTA$1> continuation) {
        super(continuation);
        this.this$0 = productIntroDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createGsCTA;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        createGsCTA = this.this$0.getCreateGsCTA(this);
        return createGsCTA;
    }
}
