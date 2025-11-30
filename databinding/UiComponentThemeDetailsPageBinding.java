package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ui.TagView;
import com.moneyfarm.ui.ThematicsPastPerformanceCard;

/* loaded from: classes9.dex */
public final class UiComponentThemeDetailsPageBinding implements ViewBinding {
    public final TagView badge;
    public final LinkSimple ctaLearnMore;
    public final ImageView imageViewIllustration;
    public final MarkdownView markdownThemeDetails;
    public final MarkdownView markdownThemeTopics;
    private final ConstraintLayout rootView;
    public final ConstraintLayout storyMainContainer;
    public final TextView textViewPastPerformanceSectionTitle;
    public final TextView textViewThemeDetailsTitle;
    public final TextView textViewThemeTitle;
    public final ThematicsPastPerformanceCard thematicsPastPerformanceYears1;
    public final ThematicsPastPerformanceCard thematicsPastPerformanceYears3;
    public final NestedScrollView themeDetailsScrollView;

    private UiComponentThemeDetailsPageBinding(ConstraintLayout constraintLayout, TagView tagView, LinkSimple linkSimple, ImageView imageView, MarkdownView markdownView, MarkdownView markdownView2, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3, ThematicsPastPerformanceCard thematicsPastPerformanceCard, ThematicsPastPerformanceCard thematicsPastPerformanceCard2, NestedScrollView nestedScrollView) {
        this.rootView = constraintLayout;
        this.badge = tagView;
        this.ctaLearnMore = linkSimple;
        this.imageViewIllustration = imageView;
        this.markdownThemeDetails = markdownView;
        this.markdownThemeTopics = markdownView2;
        this.storyMainContainer = constraintLayout2;
        this.textViewPastPerformanceSectionTitle = textView;
        this.textViewThemeDetailsTitle = textView2;
        this.textViewThemeTitle = textView3;
        this.thematicsPastPerformanceYears1 = thematicsPastPerformanceCard;
        this.thematicsPastPerformanceYears3 = thematicsPastPerformanceCard2;
        this.themeDetailsScrollView = nestedScrollView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentThemeDetailsPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentThemeDetailsPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_theme_details_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentThemeDetailsPageBinding bind(View view) {
        int i = R.id.badge;
        TagView tagView = (TagView) ViewBindings.findChildViewById(view, i);
        if (tagView != null) {
            i = R.id.ctaLearnMore;
            LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
            if (linkSimple != null) {
                i = R.id.imageViewIllustration;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.markdownThemeDetails;
                    MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                    if (markdownView != null) {
                        i = R.id.markdownThemeTopics;
                        MarkdownView markdownView2 = (MarkdownView) ViewBindings.findChildViewById(view, i);
                        if (markdownView2 != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                            i = R.id.textViewPastPerformanceSectionTitle;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.textViewThemeDetailsTitle;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.textViewThemeTitle;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.thematicsPastPerformanceYears1;
                                        ThematicsPastPerformanceCard thematicsPastPerformanceCard = (ThematicsPastPerformanceCard) ViewBindings.findChildViewById(view, i);
                                        if (thematicsPastPerformanceCard != null) {
                                            i = R.id.thematicsPastPerformanceYears3;
                                            ThematicsPastPerformanceCard thematicsPastPerformanceCard2 = (ThematicsPastPerformanceCard) ViewBindings.findChildViewById(view, i);
                                            if (thematicsPastPerformanceCard2 != null) {
                                                i = R.id.themeDetailsScrollView;
                                                NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                                                if (nestedScrollView != null) {
                                                    return new UiComponentThemeDetailsPageBinding(constraintLayout, tagView, linkSimple, imageView, markdownView, markdownView2, constraintLayout, textView, textView2, textView3, thematicsPastPerformanceCard, thematicsPastPerformanceCard2, nestedScrollView);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
