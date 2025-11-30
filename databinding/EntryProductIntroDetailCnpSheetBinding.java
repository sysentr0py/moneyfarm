package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.PerformanceTable;

/* loaded from: classes9.dex */
public final class EntryProductIntroDetailCnpSheetBinding implements ViewBinding {
    public final ButtonSimple button;
    public final MarkdownView header;
    public final MarkdownView markdown;
    public final PerformanceTable performanceTable;
    private final LinearLayout rootView;
    public final TextView tableFooter;

    private EntryProductIntroDetailCnpSheetBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, MarkdownView markdownView, MarkdownView markdownView2, PerformanceTable performanceTable, TextView textView) {
        this.rootView = linearLayout;
        this.button = buttonSimple;
        this.header = markdownView;
        this.markdown = markdownView2;
        this.performanceTable = performanceTable;
        this.tableFooter = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryProductIntroDetailCnpSheetBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryProductIntroDetailCnpSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_product_intro_detail_cnp_sheet, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryProductIntroDetailCnpSheetBinding bind(View view) {
        int i = R.id.button;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.header;
            MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
            if (markdownView != null) {
                i = R.id.markdown;
                MarkdownView markdownView2 = (MarkdownView) ViewBindings.findChildViewById(view, i);
                if (markdownView2 != null) {
                    i = R.id.performanceTable;
                    PerformanceTable performanceTable = (PerformanceTable) ViewBindings.findChildViewById(view, i);
                    if (performanceTable != null) {
                        i = R.id.tableFooter;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            return new EntryProductIntroDetailCnpSheetBinding((LinearLayout) view, buttonSimple, markdownView, markdownView2, performanceTable, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
