package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailPerformanceSectionSelectionBottomsheetContentBinding implements ViewBinding {
    public final ButtonSimple ctaClose;
    private final ScrollView rootView;
    public final LinearLayout valuesContainer;

    private EntryPortfolioDetailPerformanceSectionSelectionBottomsheetContentBinding(ScrollView scrollView, ButtonSimple buttonSimple, LinearLayout linearLayout) {
        this.rootView = scrollView;
        this.ctaClose = buttonSimple;
        this.valuesContainer = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailPerformanceSectionSelectionBottomsheetContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailPerformanceSectionSelectionBottomsheetContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_performance_section_selection_bottomsheet_content, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailPerformanceSectionSelectionBottomsheetContentBinding bind(View view) {
        int i = R.id.cta_close;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.values_container;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                return new EntryPortfolioDetailPerformanceSectionSelectionBottomsheetContentBinding((ScrollView) view, buttonSimple, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
