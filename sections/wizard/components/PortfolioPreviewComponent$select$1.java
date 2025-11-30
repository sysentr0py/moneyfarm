package com.moneyfarm.sections.wizard.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioPreviewComponent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* synthetic */ class PortfolioPreviewComponent$select$1 extends FunctionReferenceImpl implements Function0<Fragment> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PortfolioPreviewComponent$select$1(Object obj) {
        super(0, obj, PortfolioPreviewComponent.class, "getPageFragment", "getPageFragment()Landroidx/fragment/app/Fragment;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Fragment invoke() {
        Fragment pageFragment;
        pageFragment = ((PortfolioPreviewComponent) this.receiver).getPageFragment();
        return pageFragment;
    }
}
