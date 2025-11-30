package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.StickyCTAs;

/* loaded from: classes9.dex */
public final class WizardPortfolioPreviewPageBinding implements ViewBinding {
    public final FrameLayout detailLayer;
    public final FrameLayout outerStickyTabHolder;
    public final ConstraintLayout portfolioPreviewContent;
    public final ScreenPortfolioPreviewLoadingScreenBinding portfolioPreviewLoadingLayer;
    public final StickyCTAs portfolioPreviewStickyCta;
    public final ScreenPortfolioPreviewUnsuitableStateScreenBinding portfolioPreviewUnsuitableSuggestionsLayer;
    private final FrameLayout rootView;

    private WizardPortfolioPreviewPageBinding(FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, ConstraintLayout constraintLayout, ScreenPortfolioPreviewLoadingScreenBinding screenPortfolioPreviewLoadingScreenBinding, StickyCTAs stickyCTAs, ScreenPortfolioPreviewUnsuitableStateScreenBinding screenPortfolioPreviewUnsuitableStateScreenBinding) {
        this.rootView = frameLayout;
        this.detailLayer = frameLayout2;
        this.outerStickyTabHolder = frameLayout3;
        this.portfolioPreviewContent = constraintLayout;
        this.portfolioPreviewLoadingLayer = screenPortfolioPreviewLoadingScreenBinding;
        this.portfolioPreviewStickyCta = stickyCTAs;
        this.portfolioPreviewUnsuitableSuggestionsLayer = screenPortfolioPreviewUnsuitableStateScreenBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WizardPortfolioPreviewPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WizardPortfolioPreviewPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wizard_portfolio_preview_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WizardPortfolioPreviewPageBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.detailLayer;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.outerStickyTabHolder;
            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout2 != null) {
                i = R.id.portfolioPreviewContent;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.portfolioPreviewLoadingLayer))) != null) {
                    ScreenPortfolioPreviewLoadingScreenBinding bind = ScreenPortfolioPreviewLoadingScreenBinding.bind(findChildViewById);
                    i = R.id.portfolioPreviewStickyCta;
                    StickyCTAs stickyCTAs = (StickyCTAs) ViewBindings.findChildViewById(view, i);
                    if (stickyCTAs != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.portfolioPreviewUnsuitableSuggestionsLayer))) != null) {
                        return new WizardPortfolioPreviewPageBinding((FrameLayout) view, frameLayout, frameLayout2, constraintLayout, bind, stickyCTAs, ScreenPortfolioPreviewUnsuitableStateScreenBinding.bind(findChildViewById2));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
