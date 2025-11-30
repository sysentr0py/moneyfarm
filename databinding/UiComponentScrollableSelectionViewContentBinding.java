package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;

/* loaded from: classes9.dex */
public final class UiComponentScrollableSelectionViewContentBinding implements ViewBinding {
    public final MarkdownView markdown;
    private final ScrollView rootView;
    public final ScrollView uiComponentScrollableSelectionViewContent;

    private UiComponentScrollableSelectionViewContentBinding(ScrollView scrollView, MarkdownView markdownView, ScrollView scrollView2) {
        this.rootView = scrollView;
        this.markdown = markdownView;
        this.uiComponentScrollableSelectionViewContent = scrollView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static UiComponentScrollableSelectionViewContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentScrollableSelectionViewContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_scrollable_selection_view_content, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentScrollableSelectionViewContentBinding bind(View view) {
        int i = R.id.markdown;
        MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
        if (markdownView != null) {
            ScrollView scrollView = (ScrollView) view;
            return new UiComponentScrollableSelectionViewContentBinding(scrollView, markdownView, scrollView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
