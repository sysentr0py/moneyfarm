package com.moneyfarm.sections.wizard.pages;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: PortfolioPreviewPage.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
final /* synthetic */ class PortfolioPreviewPage$mAdapter$2 extends FunctionReferenceImpl implements Function0<FragmentActivity> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PortfolioPreviewPage$mAdapter$2(Object obj) {
        super(0, obj, PortfolioPreviewPage.class, "getPageActivity", "getPageActivity()Landroidx/fragment/app/FragmentActivity;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final FragmentActivity invoke() {
        return ((PortfolioPreviewPage) this.receiver).getPageActivity();
    }
}
