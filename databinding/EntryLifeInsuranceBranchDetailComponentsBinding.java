package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;

/* loaded from: classes9.dex */
public final class EntryLifeInsuranceBranchDetailComponentsBinding implements ViewBinding {
    public final PortfolioComponentsBreakdownView portfolioComponentsBreakdown;
    private final CardView rootView;

    private EntryLifeInsuranceBranchDetailComponentsBinding(CardView cardView, PortfolioComponentsBreakdownView portfolioComponentsBreakdownView) {
        this.rootView = cardView;
        this.portfolioComponentsBreakdown = portfolioComponentsBreakdownView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryLifeInsuranceBranchDetailComponentsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryLifeInsuranceBranchDetailComponentsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_life_insurance_branch_detail_components, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryLifeInsuranceBranchDetailComponentsBinding bind(View view) {
        int i = R.id.portfolioComponentsBreakdown;
        PortfolioComponentsBreakdownView portfolioComponentsBreakdownView = (PortfolioComponentsBreakdownView) ViewBindings.findChildViewById(view, i);
        if (portfolioComponentsBreakdownView != null) {
            return new EntryLifeInsuranceBranchDetailComponentsBinding((CardView) view, portfolioComponentsBreakdownView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
