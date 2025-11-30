package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderIconMarkdown;

/* loaded from: classes9.dex */
public final class ScreenReviewRecommendationConfirmBinding implements ViewBinding {
    public final ButtonSimple reviewRecommendationConfirmCta;
    public final HeaderIconMarkdown reviewRecommendationConfirmHeader;
    private final ConstraintLayout rootView;

    private ScreenReviewRecommendationConfirmBinding(ConstraintLayout constraintLayout, ButtonSimple buttonSimple, HeaderIconMarkdown headerIconMarkdown) {
        this.rootView = constraintLayout;
        this.reviewRecommendationConfirmCta = buttonSimple;
        this.reviewRecommendationConfirmHeader = headerIconMarkdown;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ScreenReviewRecommendationConfirmBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenReviewRecommendationConfirmBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_review_recommendation_confirm, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenReviewRecommendationConfirmBinding bind(View view) {
        int i = R.id.review_recommendation_confirm_cta;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.review_recommendation_confirm_header;
            HeaderIconMarkdown headerIconMarkdown = (HeaderIconMarkdown) ViewBindings.findChildViewById(view, i);
            if (headerIconMarkdown != null) {
                return new ScreenReviewRecommendationConfirmBinding((ConstraintLayout) view, buttonSimple, headerIconMarkdown);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
