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
import com.moneyfarm.ds.components.PrivateTextView;

/* loaded from: classes9.dex */
public final class UiComponentInfoboxEntryBinding implements ViewBinding {
    public final PrivateTextView infoboxEntryLabel;
    public final MarkdownView infoboxEntryMarkdown;
    public final TextView infoboxEntryValue;
    public final LinearLayout rootLayout;
    private final LinearLayout rootView;

    private UiComponentInfoboxEntryBinding(LinearLayout linearLayout, PrivateTextView privateTextView, MarkdownView markdownView, TextView textView, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.infoboxEntryLabel = privateTextView;
        this.infoboxEntryMarkdown = markdownView;
        this.infoboxEntryValue = textView;
        this.rootLayout = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentInfoboxEntryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentInfoboxEntryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_infobox_entry, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentInfoboxEntryBinding bind(View view) {
        int i = R.id.infoboxEntryLabel;
        PrivateTextView privateTextView = (PrivateTextView) ViewBindings.findChildViewById(view, i);
        if (privateTextView != null) {
            i = R.id.infoboxEntryMarkdown;
            MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
            if (markdownView != null) {
                i = R.id.infoboxEntryValue;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    LinearLayout linearLayout = (LinearLayout) view;
                    return new UiComponentInfoboxEntryBinding(linearLayout, privateTextView, markdownView, textView, linearLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
