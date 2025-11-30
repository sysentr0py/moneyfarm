package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import com.moneyfarm.R;
import com.moneyfarm.data.legacy.Asset;
import com.moneyfarm.data.mappers.portfolio.PortfolioCompositionLegacyMapper;
import com.moneyfarm.databinding.ScreenPortfolioOverviewAssetAllocationBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioOverview;
import com.moneyfarm.ui.common.ViewHolderAssetAllocation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioOverviewComponent.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/PortfolioOverviewComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/ScreenPortfolioOverviewAssetAllocationBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/ScreenPortfolioOverviewAssetAllocationBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mAssetAllocationObserver", "Landroidx/lifecycle/Observer;", "", "Lcom/moneyfarm/data/legacy/Asset;", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioOverviewComponent extends AbsComponent {
    public static final int $stable = 8;
    private final ScreenPortfolioOverviewAssetAllocationBinding binding;
    private final Observer<Asset[]> mAssetAllocationObserver;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ PortfolioOverviewComponent(ViewGroup viewGroup, ScreenPortfolioOverviewAssetAllocationBinding screenPortfolioOverviewAssetAllocationBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, screenPortfolioOverviewAssetAllocationBinding, multiComponentPageDelegate);
        if ((i & 2) != 0) {
            screenPortfolioOverviewAssetAllocationBinding = ScreenPortfolioOverviewAssetAllocationBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(screenPortfolioOverviewAssetAllocationBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PortfolioOverviewComponent(ViewGroup viewGroup, ScreenPortfolioOverviewAssetAllocationBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r2, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        this.mAssetAllocationObserver = new Observer() { // from class: com.moneyfarm.sections.wizard.components.PortfolioOverviewComponent$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PortfolioOverviewComponent.mAssetAllocationObserver$lambda$0(PortfolioOverviewComponent.this, (Asset[]) obj);
            }
        };
        this.itemView.setId(R.id.wizard_portfolio_overview_component);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mAssetAllocationObserver$lambda$0(PortfolioOverviewComponent portfolioOverviewComponent, Asset[] assetArr) {
        LinearLayout root = portfolioOverviewComponent.binding.assetAllocationOverview.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewHolderAssetAllocation.setItem$default(new ViewHolderAssetAllocation(root), portfolioOverviewComponent.getParent().getPageFragment(), ViewHolderAssetAllocation.Mode.NewExpanded, new PortfolioCompositionLegacyMapper().mapFrom(assetArr).getAssets(), null, null, null, null, null, 248, null);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMPortfolioOverview) {
            this.binding.assetAllocationOverviewTitle.setText(component.getTitle());
            this.binding.assetAllocationOverviewContribution.removeAllViews();
            VMPortfolioOverview vMPortfolioOverview = (VMPortfolioOverview) component;
            setupComponent$addContributionEntry(this, MfSSmithersKey.INSTANCE.m17772x8de4283b(), vMPortfolioOverview.getOneTimePersonal());
            setupComponent$addContributionEntry(this, MfSSmithersKey.INSTANCE.m17771xa0ab31f5(), vMPortfolioOverview.getMonthlyPersonal());
            vMPortfolioOverview.getAssetAllocationLiveData().observe(getParent().getPageFragment().getViewLifecycleOwner(), this.mAssetAllocationObserver);
            vMPortfolioOverview.fetchAssetAllocation();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x002d, code lost:
    
        if (r13 == null) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void setupComponent$addContributionEntry(PortfolioOverviewComponent portfolioOverviewComponent, String str, Double d) {
        String str2;
        LinearLayout linearLayout = portfolioOverviewComponent.binding.assetAllocationOverviewContribution;
        Context context = portfolioOverviewComponent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(str, new MfSParam[0]);
        if (d != null) {
            str2 = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d.doubleValue(), false, false, (String) null, false, 30, (Object) null);
        }
        str2 = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
        linearLayout.addView(portfolioOverviewComponent.createDetailContentRow(context, m12700smithersCeaDx_A, str2));
    }
}
