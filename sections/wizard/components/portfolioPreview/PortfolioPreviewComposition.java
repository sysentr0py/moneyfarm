package com.moneyfarm.sections.wizard.components.portfolioPreview;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.moneyfarm.databinding.ScreenPortfolioPreviewCharacteristicsAndCompositionBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewCollapsableHeaderBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewCompositionBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewCompositionDetailBinding;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview;
import com.moneyfarm.ui.common.ViewHolderAssetAllocation;
import com.moneyfarm.ui.common.ViewHolderAssetBreakdown;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPreviewComposition.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0002J$\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J&\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewComposition;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/AbsPortfolioPreviewCollapsableSection;", "<init>", "()V", "mCharacteristicsAndComposition", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewCharacteristicsAndComposition;", "mCompositionDetailBinding", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewCompositionDetailBinding;", Session.JsonKeys.INIT, "", "binding", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewCompositionBinding;", "select", "portfolioPreviewState", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "getPageFragment", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPreviewComposition extends AbsPortfolioPreviewCollapsableSection {
    public static final int $stable = 8;
    private final PortfolioPreviewCharacteristicsAndComposition mCharacteristicsAndComposition = new PortfolioPreviewCharacteristicsAndComposition();
    private ScreenPortfolioPreviewCompositionDetailBinding mCompositionDetailBinding;

    public final void init(ScreenPortfolioPreviewCompositionBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding = binding.compositionHeader;
        screenPortfolioPreviewCollapsableHeaderBinding.portfolioPreviewCollapsableHeader.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17786getWizardComponentPortfolioPreviewCompositionTitleJxLJQgU(), new MfSParam[0]));
        LinkSimple portfolioPreviewCollapsableHeaderCTA = screenPortfolioPreviewCollapsableHeaderBinding.portfolioPreviewCollapsableHeaderCTA;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewCollapsableHeaderCTA, "portfolioPreviewCollapsableHeaderCTA");
        portfolioPreviewCollapsableHeaderCTA.setVisibility(8);
        binding.compositionCardContentCollapsed.compositionChart.setTouchEnabled(false);
    }

    private final void init(ScreenPortfolioPreviewCompositionDetailBinding binding) {
        ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding = binding.compositionDetailHeader;
        screenPortfolioPreviewCollapsableHeaderBinding.portfolioPreviewCollapsableHeader.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17783getWizardComponentPortfolioPreviewAssetsBreakdownTitleJxLJQgU(), new MfSParam[0]));
        LinkSimple portfolioPreviewCollapsableHeaderCTA = screenPortfolioPreviewCollapsableHeaderBinding.portfolioPreviewCollapsableHeaderCTA;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewCollapsableHeaderCTA, "portfolioPreviewCollapsableHeaderCTA");
        portfolioPreviewCollapsableHeaderCTA.setVisibility(8);
        PortfolioPreviewCharacteristicsAndComposition portfolioPreviewCharacteristicsAndComposition = this.mCharacteristicsAndComposition;
        ScreenPortfolioPreviewCharacteristicsAndCompositionBinding compositionDetailCardCharacteristicsAndComposition = binding.compositionDetailCardCharacteristicsAndComposition;
        Intrinsics.checkNotNullExpressionValue(compositionDetailCardCharacteristicsAndComposition, "compositionDetailCardCharacteristicsAndComposition");
        portfolioPreviewCharacteristicsAndComposition.init(compositionDetailCardCharacteristicsAndComposition);
        this.mCompositionDetailBinding = binding;
    }

    public final void select(ScreenPortfolioPreviewCompositionBinding binding, final VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState, final Function0<? extends Fragment> getPageFragment) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(portfolioPreviewState, "portfolioPreviewState");
        Intrinsics.checkNotNullParameter(getPageFragment, "getPageFragment");
        binding.compositionCardContent.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewComposition$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioPreviewComposition.select$lambda$4(PortfolioPreviewComposition.this, getPageFragment, portfolioPreviewState, view);
            }
        });
        ConstraintLayout root = binding.compositionCardContentCollapsed.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        new ViewHolderAssetBreakdown(root).setItem(getPageFragment.invoke(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17783getWizardComponentPortfolioPreviewAssetsBreakdownTitleJxLJQgU(), new MfSParam[0]), portfolioPreviewState.getComposition().getAssets(), ViewHolderAssetBreakdown.Mode.NewAssetBreakdownCard);
        ScreenPortfolioPreviewCompositionDetailBinding screenPortfolioPreviewCompositionDetailBinding = this.mCompositionDetailBinding;
        if (screenPortfolioPreviewCompositionDetailBinding != null) {
            select(screenPortfolioPreviewCompositionDetailBinding, portfolioPreviewState, getPageFragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void select$lambda$4(PortfolioPreviewComposition portfolioPreviewComposition, Function0 function0, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState, View view) {
        Fragment fragment = (Fragment) function0.invoke();
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17786getWizardComponentPortfolioPreviewCompositionTitleJxLJQgU(), new MfSParam[0]);
        ScreenPortfolioPreviewCompositionDetailBinding screenPortfolioPreviewCompositionDetailBinding = portfolioPreviewComposition.mCompositionDetailBinding;
        if (screenPortfolioPreviewCompositionDetailBinding == null) {
            screenPortfolioPreviewCompositionDetailBinding = ScreenPortfolioPreviewCompositionDetailBinding.inflate(LayoutInflater.from(view.getContext()));
            Intrinsics.checkNotNull(screenPortfolioPreviewCompositionDetailBinding);
            portfolioPreviewComposition.init(screenPortfolioPreviewCompositionDetailBinding);
            portfolioPreviewComposition.select(screenPortfolioPreviewCompositionDetailBinding, portfolioPreviewState, (Function0<? extends Fragment>) function0);
            Unit unit = Unit.INSTANCE;
        }
        ScrollView root = screenPortfolioPreviewCompositionDetailBinding.getRoot();
        root.scrollTo(0, 0);
        Unit unit2 = Unit.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(root, "also(...)");
        portfolioPreviewComposition.showDetail(fragment, m12700smithersCeaDx_A, root);
    }

    private final void select(ScreenPortfolioPreviewCompositionDetailBinding binding, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState, Function0<? extends Fragment> getPageFragment) {
        LinearLayout root = binding.compositionDetailAllocation.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewHolderAssetAllocation.setItem$default(new ViewHolderAssetAllocation(root), getPageFragment.invoke(), ViewHolderAssetAllocation.Mode.NewExpanded, portfolioPreviewState.getComposition().getAssets(), null, null, null, null, null, 248, null);
        PortfolioPreviewCharacteristicsAndComposition portfolioPreviewCharacteristicsAndComposition = this.mCharacteristicsAndComposition;
        ScreenPortfolioPreviewCharacteristicsAndCompositionBinding compositionDetailCardCharacteristicsAndComposition = binding.compositionDetailCardCharacteristicsAndComposition;
        Intrinsics.checkNotNullExpressionValue(compositionDetailCardCharacteristicsAndComposition, "compositionDetailCardCharacteristicsAndComposition");
        portfolioPreviewCharacteristicsAndComposition.select(compositionDetailCardCharacteristicsAndComposition, portfolioPreviewState);
    }
}
