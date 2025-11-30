package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class ScreenReviewRecommendationSummaryBinding implements ViewBinding {
    public final LinearLayout reviewRecommendationSummaryChanges;
    public final ButtonSimple reviewRecommendationSummaryCta;
    public final TextView reviewRecommendationSummaryTitle;
    public final LinearLayout reviewRecommendationSummaryUnchanged;
    public final CardView reviewRecommendationSummaryUnchangedCard;
    public final TextView reviewRecommendationSummaryUnchangedTitle;
    private final ScrollView rootView;
    public final EntrySuitabilityReportConfirmationCardBinding suitabilityReportConfirmation;

    private ScreenReviewRecommendationSummaryBinding(ScrollView scrollView, LinearLayout linearLayout, ButtonSimple buttonSimple, TextView textView, LinearLayout linearLayout2, CardView cardView, TextView textView2, EntrySuitabilityReportConfirmationCardBinding entrySuitabilityReportConfirmationCardBinding) {
        this.rootView = scrollView;
        this.reviewRecommendationSummaryChanges = linearLayout;
        this.reviewRecommendationSummaryCta = buttonSimple;
        this.reviewRecommendationSummaryTitle = textView;
        this.reviewRecommendationSummaryUnchanged = linearLayout2;
        this.reviewRecommendationSummaryUnchangedCard = cardView;
        this.reviewRecommendationSummaryUnchangedTitle = textView2;
        this.suitabilityReportConfirmation = entrySuitabilityReportConfirmationCardBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenReviewRecommendationSummaryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenReviewRecommendationSummaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_review_recommendation_summary, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenReviewRecommendationSummaryBinding bind(View view) {
        View findChildViewById;
        int i = R.id.review_recommendation_summary_changes;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.review_recommendation_summary_cta;
            ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple != null) {
                i = R.id.review_recommendation_summary_title;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.review_recommendation_summary_unchanged;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.review_recommendation_summary_unchanged_card;
                        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                        if (cardView != null) {
                            i = R.id.review_recommendation_summary_unchanged_title;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.suitability_report_confirmation))) != null) {
                                return new ScreenReviewRecommendationSummaryBinding((ScrollView) view, linearLayout, buttonSimple, textView, linearLayout2, cardView, textView2, EntrySuitabilityReportConfirmationCardBinding.bind(findChildViewById));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
