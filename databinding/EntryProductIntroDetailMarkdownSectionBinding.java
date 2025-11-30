package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;

/* loaded from: classes9.dex */
public final class EntryProductIntroDetailMarkdownSectionBinding implements ViewBinding {
    public final MarkdownView infoFooterMarkdown;
    public final MarkdownView markdown;
    private final LinearLayout rootView;

    private EntryProductIntroDetailMarkdownSectionBinding(LinearLayout linearLayout, MarkdownView markdownView, MarkdownView markdownView2) {
        this.rootView = linearLayout;
        this.infoFooterMarkdown = markdownView;
        this.markdown = markdownView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryProductIntroDetailMarkdownSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryProductIntroDetailMarkdownSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_product_intro_detail_markdown_section, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryProductIntroDetailMarkdownSectionBinding bind(View view) {
        int i = R.id.info_footer_markdown;
        MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
        if (markdownView != null) {
            i = R.id.markdown;
            MarkdownView markdownView2 = (MarkdownView) ViewBindings.findChildViewById(view, i);
            if (markdownView2 != null) {
                return new EntryProductIntroDetailMarkdownSectionBinding((LinearLayout) view, markdownView, markdownView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
