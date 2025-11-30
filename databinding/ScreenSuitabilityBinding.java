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

/* loaded from: classes9.dex */
public final class ScreenSuitabilityBinding implements ViewBinding {
    public final ButtonSimple ctaReviewProfile;
    public final MarkdownView footer;
    public final MarkdownView introduction;
    public final MarkdownView listFooter;
    public final MarkdownView listHeader;
    public final LinearLayout listItems;
    private final LinearLayout rootView;
    public final TextView title;

    private ScreenSuitabilityBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, MarkdownView markdownView, MarkdownView markdownView2, MarkdownView markdownView3, MarkdownView markdownView4, LinearLayout linearLayout2, TextView textView) {
        this.rootView = linearLayout;
        this.ctaReviewProfile = buttonSimple;
        this.footer = markdownView;
        this.introduction = markdownView2;
        this.listFooter = markdownView3;
        this.listHeader = markdownView4;
        this.listItems = linearLayout2;
        this.title = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenSuitabilityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenSuitabilityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_suitability, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenSuitabilityBinding bind(View view) {
        int i = R.id.cta_review_profile;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.footer;
            MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
            if (markdownView != null) {
                i = R.id.introduction;
                MarkdownView markdownView2 = (MarkdownView) ViewBindings.findChildViewById(view, i);
                if (markdownView2 != null) {
                    i = R.id.list_footer;
                    MarkdownView markdownView3 = (MarkdownView) ViewBindings.findChildViewById(view, i);
                    if (markdownView3 != null) {
                        i = R.id.list_header;
                        MarkdownView markdownView4 = (MarkdownView) ViewBindings.findChildViewById(view, i);
                        if (markdownView4 != null) {
                            i = R.id.list_items;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                i = R.id.title;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    return new ScreenSuitabilityBinding((LinearLayout) view, buttonSimple, markdownView, markdownView2, markdownView3, markdownView4, linearLayout, textView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
