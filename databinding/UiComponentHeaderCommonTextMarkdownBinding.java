package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;

/* loaded from: classes9.dex */
public final class UiComponentHeaderCommonTextMarkdownBinding implements ViewBinding {
    public final View captionDivider;
    public final MarkdownView markdown;
    private final View rootView;
    public final TextView subtitle;
    public final TextView title;
    public final View titleDivider;

    private UiComponentHeaderCommonTextMarkdownBinding(View view, View view2, MarkdownView markdownView, TextView textView, TextView textView2, View view3) {
        this.rootView = view;
        this.captionDivider = view2;
        this.markdown = markdownView;
        this.subtitle = textView;
        this.title = textView2;
        this.titleDivider = view3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static UiComponentHeaderCommonTextMarkdownBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.ui_component_header_common_text_markdown, viewGroup);
        return bind(viewGroup);
    }

    public static UiComponentHeaderCommonTextMarkdownBinding bind(View view) {
        View findChildViewById;
        int i = R.id.captionDivider;
        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById2 != null) {
            i = R.id.markdown;
            MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
            if (markdownView != null) {
                i = R.id.subtitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.title;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.titleDivider))) != null) {
                        return new UiComponentHeaderCommonTextMarkdownBinding(view, findChildViewById2, markdownView, textView, textView2, findChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
