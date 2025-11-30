package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class EntryInvestmentsPortfolioPlaceholderBinding implements ViewBinding {
    public final Guideline guideline;
    public final ButtonSimple portfolioPlaceholderCta;
    public final CardView portfolioPlaceholderEntryCard;
    public final ConstraintLayout portfolioPlaceholderEntryMainContent;
    public final TextView portfolioPlaceholderInfo;
    public final TextView portfolioPlaceholderName;
    private final CardView rootView;

    private EntryInvestmentsPortfolioPlaceholderBinding(CardView cardView, Guideline guideline, ButtonSimple buttonSimple, CardView cardView2, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = cardView;
        this.guideline = guideline;
        this.portfolioPlaceholderCta = buttonSimple;
        this.portfolioPlaceholderEntryCard = cardView2;
        this.portfolioPlaceholderEntryMainContent = constraintLayout;
        this.portfolioPlaceholderInfo = textView;
        this.portfolioPlaceholderName = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryInvestmentsPortfolioPlaceholderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryInvestmentsPortfolioPlaceholderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_investments_portfolio_placeholder, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryInvestmentsPortfolioPlaceholderBinding bind(View view) {
        int i = R.id.guideline;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
        if (guideline != null) {
            i = R.id.portfolioPlaceholderCta;
            ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple != null) {
                CardView cardView = (CardView) view;
                i = R.id.portfolioPlaceholderEntryMainContent;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout != null) {
                    i = R.id.portfolioPlaceholderInfo;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.portfolioPlaceholderName;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            return new EntryInvestmentsPortfolioPlaceholderBinding(cardView, guideline, buttonSimple, cardView, constraintLayout, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
