package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;

/* loaded from: classes9.dex */
public final class EntrySuitabilityItemBinding implements ViewBinding {
    public final ImageView icon;
    public final MarkdownView markdown;
    private final LinearLayout rootView;

    private EntrySuitabilityItemBinding(LinearLayout linearLayout, ImageView imageView, MarkdownView markdownView) {
        this.rootView = linearLayout;
        this.icon = imageView;
        this.markdown = markdownView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntrySuitabilityItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntrySuitabilityItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_suitability_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntrySuitabilityItemBinding bind(View view) {
        int i = R.id.icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.markdown;
            MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
            if (markdownView != null) {
                return new EntrySuitabilityItemBinding((LinearLayout) view, imageView, markdownView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
