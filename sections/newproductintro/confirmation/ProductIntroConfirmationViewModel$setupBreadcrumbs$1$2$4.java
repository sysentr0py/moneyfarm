package com.moneyfarm.sections.newproductintro.confirmation;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: ProductIntroConfirmationViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
final /* synthetic */ class ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$4 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$4(Object obj) {
        super(1, obj, ProductIntroConfirmationViewModel.class, "updateExpandableStatus", "updateExpandableStatus(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ((ProductIntroConfirmationViewModel) this.receiver).updateExpandableStatus(z);
    }
}
