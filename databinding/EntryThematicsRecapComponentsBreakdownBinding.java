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
public final class EntryThematicsRecapComponentsBreakdownBinding implements ViewBinding {
    public final CardView compositionBreakdownContentCard;
    public final PortfolioComponentsBreakdownView portfolioComponentsBreakdown;
    private final CardView rootView;

    private EntryThematicsRecapComponentsBreakdownBinding(CardView cardView, CardView cardView2, PortfolioComponentsBreakdownView portfolioComponentsBreakdownView) {
        this.rootView = cardView;
        this.compositionBreakdownContentCard = cardView2;
        this.portfolioComponentsBreakdown = portfolioComponentsBreakdownView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryThematicsRecapComponentsBreakdownBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryThematicsRecapComponentsBreakdownBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_thematics_recap_components_breakdown, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryThematicsRecapComponentsBreakdownBinding bind(View view) {
        CardView cardView = (CardView) view;
        int i = R.id.portfolioComponentsBreakdown;
        PortfolioComponentsBreakdownView portfolioComponentsBreakdownView = (PortfolioComponentsBreakdownView) ViewBindings.findChildViewById(view, i);
        if (portfolioComponentsBreakdownView != null) {
            return new EntryThematicsRecapComponentsBreakdownBinding(cardView, cardView, portfolioComponentsBreakdownView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
