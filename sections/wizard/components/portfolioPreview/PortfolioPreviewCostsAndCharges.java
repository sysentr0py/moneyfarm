package com.moneyfarm.sections.wizard.components.portfolioPreview;

import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.moneyfarm.databinding.ScreenPortfolioPreviewCostsAndChargesBinding;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview;
import io.sentry.Session;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: PortfolioPreviewCostsAndCharges.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewCostsAndCharges;", "", "<init>", "()V", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview;", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", Session.JsonKeys.INIT, "", "binding", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewCostsAndChargesBinding;", "select", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPreviewCostsAndCharges {
    public static final int $stable = 8;
    private VMPortfolioRecommendationPreview component;
    private Fragment fragment;

    public final void init(VMPortfolioRecommendationPreview component, ScreenPortfolioPreviewCostsAndChargesBinding binding, Fragment fragment) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.component = component;
        this.fragment = fragment;
        binding.costsAndChargesContent.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new PortfolioPreviewCostsAndCharges$init$1(viewLifecycleOwner, component, binding, null), 3, null);
    }

    public final void select(VMPortfolioRecommendationPreview component) {
        Intrinsics.checkNotNullParameter(component, "component");
        component.selectCostsAndCharges();
    }
}
