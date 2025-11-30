package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ExpectedPerformanceCard;
import com.moneyfarm.ui.PastPerformanceCard;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewPerformanceBinding implements ViewBinding {
    public final CardView performanceExpectedPerformanceCard;
    public final ExpectedPerformanceCard performanceExpectedPerformanceCardContent;
    public final ScreenPortfolioPreviewExpectedPerfP0Binding performanceExpectedPerformanceCardContentP0;
    public final ScreenPortfolioPreviewCollapsableHeaderBinding performanceHeader;
    public final CardView performancePastPerformanceCard;
    public final PastPerformanceCard performancePastPerformanceCardContent;
    private final LinearLayout rootView;

    private ScreenPortfolioPreviewPerformanceBinding(LinearLayout linearLayout, CardView cardView, ExpectedPerformanceCard expectedPerformanceCard, ScreenPortfolioPreviewExpectedPerfP0Binding screenPortfolioPreviewExpectedPerfP0Binding, ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding, CardView cardView2, PastPerformanceCard pastPerformanceCard) {
        this.rootView = linearLayout;
        this.performanceExpectedPerformanceCard = cardView;
        this.performanceExpectedPerformanceCardContent = expectedPerformanceCard;
        this.performanceExpectedPerformanceCardContentP0 = screenPortfolioPreviewExpectedPerfP0Binding;
        this.performanceHeader = screenPortfolioPreviewCollapsableHeaderBinding;
        this.performancePastPerformanceCard = cardView2;
        this.performancePastPerformanceCardContent = pastPerformanceCard;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewPerformanceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewPerformanceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_performance, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewPerformanceBinding bind(View view) {
        View findChildViewById;
        int i = R.id.performanceExpectedPerformanceCard;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
        if (cardView != null) {
            i = R.id.performanceExpectedPerformanceCardContent;
            ExpectedPerformanceCard expectedPerformanceCard = (ExpectedPerformanceCard) ViewBindings.findChildViewById(view, i);
            if (expectedPerformanceCard != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.performanceExpectedPerformanceCardContentP0))) != null) {
                ScreenPortfolioPreviewExpectedPerfP0Binding bind = ScreenPortfolioPreviewExpectedPerfP0Binding.bind(findChildViewById);
                i = R.id.performanceHeader;
                View findChildViewById2 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById2 != null) {
                    ScreenPortfolioPreviewCollapsableHeaderBinding bind2 = ScreenPortfolioPreviewCollapsableHeaderBinding.bind(findChildViewById2);
                    i = R.id.performancePastPerformanceCard;
                    CardView cardView2 = (CardView) ViewBindings.findChildViewById(view, i);
                    if (cardView2 != null) {
                        i = R.id.performancePastPerformanceCardContent;
                        PastPerformanceCard pastPerformanceCard = (PastPerformanceCard) ViewBindings.findChildViewById(view, i);
                        if (pastPerformanceCard != null) {
                            return new ScreenPortfolioPreviewPerformanceBinding((LinearLayout) view, cardView, expectedPerformanceCard, bind, bind2, cardView2, pastPerformanceCard);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
