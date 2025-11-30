package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.moneyfarm.R;
import com.moneyfarm.ui.FullScreenErrorState;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.InfoSmallCard;

/* loaded from: classes9.dex */
public final class ScreenThematicsPortfolioStepBinding implements ViewBinding {
    public final ConstraintLayout constraintLayout;
    public final InfoSmallCard createAnotherPortfofolioCard;
    public final UiComponentPortfolioSelectorCreateBinding createPortfolioCard;
    public final FullScreenErrorState errorState;
    public final HeaderSimpleMarkdown header;
    public final ViewPager2 pager;
    public final TabLayout pagerIndicator;
    private final ConstraintLayout rootView;
    public final ScreenThematicsPortfolioStepSkeletonBinding skeleton;

    private ScreenThematicsPortfolioStepBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, InfoSmallCard infoSmallCard, UiComponentPortfolioSelectorCreateBinding uiComponentPortfolioSelectorCreateBinding, FullScreenErrorState fullScreenErrorState, HeaderSimpleMarkdown headerSimpleMarkdown, ViewPager2 viewPager2, TabLayout tabLayout, ScreenThematicsPortfolioStepSkeletonBinding screenThematicsPortfolioStepSkeletonBinding) {
        this.rootView = constraintLayout;
        this.constraintLayout = constraintLayout2;
        this.createAnotherPortfofolioCard = infoSmallCard;
        this.createPortfolioCard = uiComponentPortfolioSelectorCreateBinding;
        this.errorState = fullScreenErrorState;
        this.header = headerSimpleMarkdown;
        this.pager = viewPager2;
        this.pagerIndicator = tabLayout;
        this.skeleton = screenThematicsPortfolioStepSkeletonBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ScreenThematicsPortfolioStepBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenThematicsPortfolioStepBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_thematics_portfolio_step, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenThematicsPortfolioStepBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.constraintLayout;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.createAnotherPortfofolioCard;
            InfoSmallCard infoSmallCard = (InfoSmallCard) ViewBindings.findChildViewById(view, i);
            if (infoSmallCard != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.createPortfolioCard))) != null) {
                UiComponentPortfolioSelectorCreateBinding bind = UiComponentPortfolioSelectorCreateBinding.bind(findChildViewById);
                i = R.id.errorState;
                FullScreenErrorState fullScreenErrorState = (FullScreenErrorState) ViewBindings.findChildViewById(view, i);
                if (fullScreenErrorState != null) {
                    i = R.id.header;
                    HeaderSimpleMarkdown headerSimpleMarkdown = (HeaderSimpleMarkdown) ViewBindings.findChildViewById(view, i);
                    if (headerSimpleMarkdown != null) {
                        i = R.id.pager;
                        ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                        if (viewPager2 != null) {
                            i = R.id.pagerIndicator;
                            TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
                            if (tabLayout != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.skeleton))) != null) {
                                return new ScreenThematicsPortfolioStepBinding((ConstraintLayout) view, constraintLayout, infoSmallCard, bind, fullScreenErrorState, headerSimpleMarkdown, viewPager2, tabLayout, ScreenThematicsPortfolioStepSkeletonBinding.bind(findChildViewById2));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
