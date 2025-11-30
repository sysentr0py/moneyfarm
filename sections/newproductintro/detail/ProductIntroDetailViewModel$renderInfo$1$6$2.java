package com.moneyfarm.sections.newproductintro.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroDetailViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
final /* synthetic */ class ProductIntroDetailViewModel$renderInfo$1$6$2 extends FunctionReferenceImpl implements Function1<ProductIntroDetailViewModel.Action, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public ProductIntroDetailViewModel$renderInfo$1$6$2(Object obj) {
        super(1, obj, ProductIntroDetailViewModel.class, "onAction", "onAction(Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ProductIntroDetailViewModel.Action action) {
        invoke2(action);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ProductIntroDetailViewModel.Action p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ProductIntroDetailViewModel) this.receiver).onAction(p0);
    }
}
