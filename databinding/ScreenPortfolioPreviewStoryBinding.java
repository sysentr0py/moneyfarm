package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.StoryCardsSlider;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewStoryBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final ScreenPortfolioPreviewCollapsableHeaderBinding storyHeader;
    public final StoryCardsSlider storySlider;

    private ScreenPortfolioPreviewStoryBinding(LinearLayout linearLayout, ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding, StoryCardsSlider storyCardsSlider) {
        this.rootView = linearLayout;
        this.storyHeader = screenPortfolioPreviewCollapsableHeaderBinding;
        this.storySlider = storyCardsSlider;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewStoryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewStoryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_story, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewStoryBinding bind(View view) {
        int i = R.id.storyHeader;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            ScreenPortfolioPreviewCollapsableHeaderBinding bind = ScreenPortfolioPreviewCollapsableHeaderBinding.bind(findChildViewById);
            int i2 = R.id.storySlider;
            StoryCardsSlider storyCardsSlider = (StoryCardsSlider) ViewBindings.findChildViewById(view, i2);
            if (storyCardsSlider != null) {
                return new ScreenPortfolioPreviewStoryBinding((LinearLayout) view, bind, storyCardsSlider);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
