package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;

/* loaded from: classes9.dex */
public final class UiComponentStorySliderContentBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final FrameLayout storySliderCustomContent;
    public final ImageView storySliderImage;
    public final MarkdownView storySliderMarkdown;

    private UiComponentStorySliderContentBinding(LinearLayout linearLayout, FrameLayout frameLayout, ImageView imageView, MarkdownView markdownView) {
        this.rootView = linearLayout;
        this.storySliderCustomContent = frameLayout;
        this.storySliderImage = imageView;
        this.storySliderMarkdown = markdownView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentStorySliderContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentStorySliderContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_story_slider_content, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentStorySliderContentBinding bind(View view) {
        int i = R.id.storySliderCustomContent;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.storySliderImage;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.storySliderMarkdown;
                MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                if (markdownView != null) {
                    return new UiComponentStorySliderContentBinding((LinearLayout) view, frameLayout, imageView, markdownView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
