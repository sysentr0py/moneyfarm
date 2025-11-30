package com.moneyfarm.sections.wizard.components.portfolioPreview;

import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.ScreenPortfolioPreviewComponentsBreakdownBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPreviewComponentsBreakdown.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewComponentsBreakdown;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/AbsPortfolioPreviewCollapsableSection;", "<init>", "()V", "select", "", "binding", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewComponentsBreakdownBinding;", "portfolioPreviewState", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPreviewComponentsBreakdown extends AbsPortfolioPreviewCollapsableSection {
    public static final int $stable = 0;

    public final void select(ScreenPortfolioPreviewComponentsBreakdownBinding binding, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(portfolioPreviewState, "portfolioPreviewState");
        if (portfolioPreviewState.getComponents().isEmpty()) {
            CardView root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(8);
        } else {
            binding.portfolioComponentsBreakdown.setup(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17377xd3474990(), new MfSParam[0]), portfolioPreviewState.getComponents());
            CardView root2 = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            root2.setVisibility(0);
        }
    }
}
