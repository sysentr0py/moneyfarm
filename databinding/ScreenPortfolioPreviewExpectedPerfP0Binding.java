package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewExpectedPerfP0Binding implements ViewBinding {
    public final FrameLayout expectedPerformanceP0Content;
    public final ScreenPortfolioPreviewExpectedPerfP0ContentBinding expectedPerformanceP0ContentCollapsed;
    public final ScreenPortfolioPreviewExpectedPerfP0ContentBinding expectedPerformanceP0ContentExpanded;
    private final FrameLayout rootView;

    private ScreenPortfolioPreviewExpectedPerfP0Binding(FrameLayout frameLayout, FrameLayout frameLayout2, ScreenPortfolioPreviewExpectedPerfP0ContentBinding screenPortfolioPreviewExpectedPerfP0ContentBinding, ScreenPortfolioPreviewExpectedPerfP0ContentBinding screenPortfolioPreviewExpectedPerfP0ContentBinding2) {
        this.rootView = frameLayout;
        this.expectedPerformanceP0Content = frameLayout2;
        this.expectedPerformanceP0ContentCollapsed = screenPortfolioPreviewExpectedPerfP0ContentBinding;
        this.expectedPerformanceP0ContentExpanded = screenPortfolioPreviewExpectedPerfP0ContentBinding2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewExpectedPerfP0Binding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewExpectedPerfP0Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_expected_perf_p0, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewExpectedPerfP0Binding bind(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.expected_performance_p0_content_collapsed;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            ScreenPortfolioPreviewExpectedPerfP0ContentBinding bind = ScreenPortfolioPreviewExpectedPerfP0ContentBinding.bind(findChildViewById);
            int i2 = R.id.expected_performance_p0_content_expanded;
            View findChildViewById2 = ViewBindings.findChildViewById(view, i2);
            if (findChildViewById2 != null) {
                return new ScreenPortfolioPreviewExpectedPerfP0Binding(frameLayout, frameLayout, bind, ScreenPortfolioPreviewExpectedPerfP0ContentBinding.bind(findChildViewById2));
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
