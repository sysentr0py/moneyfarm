package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailBenchmarkSelectionBottomsheetContentBinding implements ViewBinding {
    public final ButtonSimple ctaClose;
    public final MarkdownView markdown;
    private final ScrollView rootView;
    public final TextView title;
    public final LinearLayout valuesContainer;

    private EntryPortfolioDetailBenchmarkSelectionBottomsheetContentBinding(ScrollView scrollView, ButtonSimple buttonSimple, MarkdownView markdownView, TextView textView, LinearLayout linearLayout) {
        this.rootView = scrollView;
        this.ctaClose = buttonSimple;
        this.markdown = markdownView;
        this.title = textView;
        this.valuesContainer = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailBenchmarkSelectionBottomsheetContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailBenchmarkSelectionBottomsheetContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_benchmark_selection_bottomsheet_content, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailBenchmarkSelectionBottomsheetContentBinding bind(View view) {
        int i = R.id.cta_close;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.markdown;
            MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
            if (markdownView != null) {
                i = R.id.title;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.values_container;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        return new EntryPortfolioDetailBenchmarkSelectionBottomsheetContentBinding((ScrollView) view, buttonSimple, markdownView, textView, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
