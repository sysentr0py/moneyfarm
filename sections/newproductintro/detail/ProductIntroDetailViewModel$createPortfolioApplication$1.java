package com.moneyfarm.sections.newproductintro.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductIntroDetailViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel", f = "ProductIntroDetailViewModel.kt", i = {0, 1, 1}, l = {536, 538}, m = "createPortfolioApplication", n = {"productIntroType", "productIntroType", SentryBaseEvent.JsonKeys.USER}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class ProductIntroDetailViewModel$createPortfolioApplication$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProductIntroDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroDetailViewModel$createPortfolioApplication$1(ProductIntroDetailViewModel productIntroDetailViewModel, Continuation<? super ProductIntroDetailViewModel$createPortfolioApplication$1> continuation) {
        super(continuation);
        this.this$0 = productIntroDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createPortfolioApplication;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        createPortfolioApplication = this.this$0.createPortfolioApplication(null, this);
        return createPortfolioApplication;
    }
}
