package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentPortfolioPerformanceViewBinding implements ViewBinding {
    public final CardView portfolioPerformanceCard;
    public final UiComponentPerformanceCardBinding portfolioPerformanceContent;
    private final LinearLayout rootView;

    private UiComponentPortfolioPerformanceViewBinding(LinearLayout linearLayout, CardView cardView, UiComponentPerformanceCardBinding uiComponentPerformanceCardBinding) {
        this.rootView = linearLayout;
        this.portfolioPerformanceCard = cardView;
        this.portfolioPerformanceContent = uiComponentPerformanceCardBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentPortfolioPerformanceViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentPortfolioPerformanceViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_portfolio_performance_view, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentPortfolioPerformanceViewBinding bind(View view) {
        View findChildViewById;
        int i = R.id.portfolioPerformanceCard;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
        if (cardView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.portfolioPerformanceContent))) != null) {
            return new UiComponentPortfolioPerformanceViewBinding((LinearLayout) view, cardView, UiComponentPerformanceCardBinding.bind(findChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
