package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.BlurTextView;
import com.moneyfarm.views.RoundedProgressBar;

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailTaxAllowanceBinding implements ViewBinding {
    private final CardView rootView;
    public final RoundedProgressBar taxContributionProgress;
    public final TextView taxInvestedLabel;
    public final BlurTextView taxInvestedValue;
    public final TextView taxRemainingLabel;
    public final BlurTextView taxRemainingValue;

    private EntryPortfolioDetailTaxAllowanceBinding(CardView cardView, RoundedProgressBar roundedProgressBar, TextView textView, BlurTextView blurTextView, TextView textView2, BlurTextView blurTextView2) {
        this.rootView = cardView;
        this.taxContributionProgress = roundedProgressBar;
        this.taxInvestedLabel = textView;
        this.taxInvestedValue = blurTextView;
        this.taxRemainingLabel = textView2;
        this.taxRemainingValue = blurTextView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailTaxAllowanceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailTaxAllowanceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_tax_allowance, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailTaxAllowanceBinding bind(View view) {
        int i = R.id.taxContributionProgress;
        RoundedProgressBar roundedProgressBar = (RoundedProgressBar) ViewBindings.findChildViewById(view, i);
        if (roundedProgressBar != null) {
            i = R.id.taxInvestedLabel;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.taxInvestedValue;
                BlurTextView blurTextView = (BlurTextView) ViewBindings.findChildViewById(view, i);
                if (blurTextView != null) {
                    i = R.id.taxRemainingLabel;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.taxRemainingValue;
                        BlurTextView blurTextView2 = (BlurTextView) ViewBindings.findChildViewById(view, i);
                        if (blurTextView2 != null) {
                            return new EntryPortfolioDetailTaxAllowanceBinding((CardView) view, roundedProgressBar, textView, blurTextView, textView2, blurTextView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
