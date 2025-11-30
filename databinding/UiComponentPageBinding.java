package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.chip.ChipGroup;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.MarkdownView;

/* loaded from: classes9.dex */
public final class UiComponentPageBinding implements ViewBinding {
    public final TextView pageCaption;
    public final ImageView pageCaptionSideImage;
    public final ConstraintLayout pageContent;
    public final View pageGuideline;
    public final ImageView pageIllustration;
    public final FrameLayout pageIllustrationContainer;
    public final LinkSimple pageLinkCta;
    public final MarkdownView pageMarkdown;
    public final LinearLayout pageOverlayContainer;
    public final ChipGroup pageTags;
    public final TextView pageTitle;
    private final LinearLayout rootView;

    private UiComponentPageBinding(LinearLayout linearLayout, TextView textView, ImageView imageView, ConstraintLayout constraintLayout, View view, ImageView imageView2, FrameLayout frameLayout, LinkSimple linkSimple, MarkdownView markdownView, LinearLayout linearLayout2, ChipGroup chipGroup, TextView textView2) {
        this.rootView = linearLayout;
        this.pageCaption = textView;
        this.pageCaptionSideImage = imageView;
        this.pageContent = constraintLayout;
        this.pageGuideline = view;
        this.pageIllustration = imageView2;
        this.pageIllustrationContainer = frameLayout;
        this.pageLinkCta = linkSimple;
        this.pageMarkdown = markdownView;
        this.pageOverlayContainer = linearLayout2;
        this.pageTags = chipGroup;
        this.pageTitle = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentPageBinding bind(View view) {
        View findChildViewById;
        int i = R.id.page_caption;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.page_caption_side_image;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.page_content;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.page_guideline))) != null) {
                    i = R.id.page_illustration;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.page_illustration_container;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout != null) {
                            i = R.id.page_link_cta;
                            LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                            if (linkSimple != null) {
                                i = R.id.page_markdown;
                                MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                                if (markdownView != null) {
                                    i = R.id.page_overlay_container;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout != null) {
                                        i = R.id.page_tags;
                                        ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(view, i);
                                        if (chipGroup != null) {
                                            i = R.id.page_title;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView2 != null) {
                                                return new UiComponentPageBinding((LinearLayout) view, textView, imageView, constraintLayout, findChildViewById, imageView2, frameLayout, linkSimple, markdownView, linearLayout, chipGroup, textView2);
                                            }
                                        }
                                    }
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
