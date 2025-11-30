package com.moneyfarm.sections.wizard.pages;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.WizardPortfolioPreviewPageBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioPreviewPage.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* synthetic */ class PortfolioPreviewPage$mAdapter$1 extends FunctionReferenceImpl implements Function0<WizardPortfolioPreviewPageBinding> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PortfolioPreviewPage$mAdapter$1(Object obj) {
        super(0, obj, PortfolioPreviewPage.class, "getBinding", "getBinding()Lcom/moneyfarm/databinding/WizardPortfolioPreviewPageBinding;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final WizardPortfolioPreviewPageBinding invoke() {
        WizardPortfolioPreviewPageBinding binding;
        binding = ((PortfolioPreviewPage) this.receiver).getBinding();
        return binding;
    }
}
