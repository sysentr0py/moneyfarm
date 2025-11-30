package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailLinearChartPastAndFutureReturnsAnnualizedEntryBinding implements ViewBinding {
    public final TextView label;
    private final LinearLayout rootView;
    public final TextView value;

    private EntryPortfolioDetailLinearChartPastAndFutureReturnsAnnualizedEntryBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.label = textView;
        this.value = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailLinearChartPastAndFutureReturnsAnnualizedEntryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailLinearChartPastAndFutureReturnsAnnualizedEntryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_linear_chart_past_and_future_returns_annualized_entry, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailLinearChartPastAndFutureReturnsAnnualizedEntryBinding bind(View view) {
        int i = R.id.label;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.value;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                return new EntryPortfolioDetailLinearChartPastAndFutureReturnsAnnualizedEntryBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
