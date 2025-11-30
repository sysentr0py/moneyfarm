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

/* loaded from: classes9.dex */
public final class UiComponentSelectionViewContentMarkdownBinding implements ViewBinding {
    public final View dividerHeaderText;
    public final View dividerTextFooter;
    public final TextView footer;
    public final TextView header;
    public final MarkdownView markdown;
    private final LinearLayout rootView;
    public final LinearLayout uiComponentSelectionViewContent;

    private UiComponentSelectionViewContentMarkdownBinding(LinearLayout linearLayout, View view, View view2, TextView textView, TextView textView2, MarkdownView markdownView, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.dividerHeaderText = view;
        this.dividerTextFooter = view2;
        this.footer = textView;
        this.header = textView2;
        this.markdown = markdownView;
        this.uiComponentSelectionViewContent = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentSelectionViewContentMarkdownBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentSelectionViewContentMarkdownBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_selection_view_content_markdown, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentSelectionViewContentMarkdownBinding bind(View view) {
        View findChildViewById;
        int i = R.id.dividerHeaderText;
        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.dividerTextFooter))) != null) {
            i = R.id.footer;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.header;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.markdown;
                    MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                    if (markdownView != null) {
                        LinearLayout linearLayout = (LinearLayout) view;
                        return new UiComponentSelectionViewContentMarkdownBinding(linearLayout, findChildViewById2, findChildViewById, textView, textView2, markdownView, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
