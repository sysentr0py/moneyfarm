package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewExpectedPerfDetailBinding implements ViewBinding {
    public final ScrollView expectedPerfDetail;
    public final ScreenPortfolioPreviewCollapsableHeaderBinding expectedPerfDetailHeader;
    private final ScrollView rootView;
    public final ScreenPortfolioPreviewExpectedPerfContentBinding screenPortfolioPreviewExpectedPerfContent;
    public final ScreenPortfolioPreviewSippIllustrationContentBinding screenPortfolioPreviewSippIllustrationContent;

    private ScreenPortfolioPreviewExpectedPerfDetailBinding(ScrollView scrollView, ScrollView scrollView2, ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding, ScreenPortfolioPreviewExpectedPerfContentBinding screenPortfolioPreviewExpectedPerfContentBinding, ScreenPortfolioPreviewSippIllustrationContentBinding screenPortfolioPreviewSippIllustrationContentBinding) {
        this.rootView = scrollView;
        this.expectedPerfDetail = scrollView2;
        this.expectedPerfDetailHeader = screenPortfolioPreviewCollapsableHeaderBinding;
        this.screenPortfolioPreviewExpectedPerfContent = screenPortfolioPreviewExpectedPerfContentBinding;
        this.screenPortfolioPreviewSippIllustrationContent = screenPortfolioPreviewSippIllustrationContentBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewExpectedPerfDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewExpectedPerfDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_expected_perf_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewExpectedPerfDetailBinding bind(View view) {
        ScrollView scrollView = (ScrollView) view;
        int i = R.id.expectedPerfDetailHeader;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            ScreenPortfolioPreviewCollapsableHeaderBinding bind = ScreenPortfolioPreviewCollapsableHeaderBinding.bind(findChildViewById);
            i = R.id.screen_portfolio_preview_expected_perf_content;
            View findChildViewById2 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById2 != null) {
                ScreenPortfolioPreviewExpectedPerfContentBinding bind2 = ScreenPortfolioPreviewExpectedPerfContentBinding.bind(findChildViewById2);
                i = R.id.screen_portfolio_preview_sipp_illustration_content;
                View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById3 != null) {
                    return new ScreenPortfolioPreviewExpectedPerfDetailBinding(scrollView, scrollView, bind, bind2, ScreenPortfolioPreviewSippIllustrationContentBinding.bind(findChildViewById3));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
