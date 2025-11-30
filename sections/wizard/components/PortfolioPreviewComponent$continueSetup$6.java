package com.moneyfarm.sections.wizard.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioPreviewComponent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* synthetic */ class PortfolioPreviewComponent$continueSetup$6 extends FunctionReferenceImpl implements Function2<VMPortfolioPreview, VMPortfolioPreview.PortfolioPreviewState, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PortfolioPreviewComponent$continueSetup$6(Object obj) {
        super(2, obj, PortfolioPreviewComponent.class, "select", "select(Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview;Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(VMPortfolioPreview vMPortfolioPreview, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState) {
        invoke2(vMPortfolioPreview, portfolioPreviewState);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(VMPortfolioPreview p0, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PortfolioPreviewComponent) this.receiver).select(p0, portfolioPreviewState);
    }
}
