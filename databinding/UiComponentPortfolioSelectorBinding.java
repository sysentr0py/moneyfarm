package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.PerformanceInfoboxLayout;

/* loaded from: classes9.dex */
public final class UiComponentPortfolioSelectorBinding implements ViewBinding {
    public final ButtonSimple cta;
    public final ConstraintLayout header;
    public final PerformanceInfoboxLayout performanceLayout;
    public final TextView portfolioInfo;
    public final TextView portfolioName;
    public final CardView root;
    private final CardView rootView;

    private UiComponentPortfolioSelectorBinding(CardView cardView, ButtonSimple buttonSimple, ConstraintLayout constraintLayout, PerformanceInfoboxLayout performanceInfoboxLayout, TextView textView, TextView textView2, CardView cardView2) {
        this.rootView = cardView;
        this.cta = buttonSimple;
        this.header = constraintLayout;
        this.performanceLayout = performanceInfoboxLayout;
        this.portfolioInfo = textView;
        this.portfolioName = textView2;
        this.root = cardView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static UiComponentPortfolioSelectorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentPortfolioSelectorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_portfolio_selector, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentPortfolioSelectorBinding bind(View view) {
        int i = R.id.cta;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.header;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.performanceLayout;
                PerformanceInfoboxLayout performanceInfoboxLayout = (PerformanceInfoboxLayout) ViewBindings.findChildViewById(view, i);
                if (performanceInfoboxLayout != null) {
                    i = R.id.portfolioInfo;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.portfolioName;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            CardView cardView = (CardView) view;
                            return new UiComponentPortfolioSelectorBinding(cardView, buttonSimple, constraintLayout, performanceInfoboxLayout, textView, textView2, cardView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
