package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.chip.ChipGroup;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class EntryReviewRecommendationSummaryBinding implements ViewBinding {
    public final TextView reviewRecommendationSummaryEntryLabel;
    public final ChipGroup reviewRecommendationSummaryEntryValues;
    private final LinearLayout rootView;

    private EntryReviewRecommendationSummaryBinding(LinearLayout linearLayout, TextView textView, ChipGroup chipGroup) {
        this.rootView = linearLayout;
        this.reviewRecommendationSummaryEntryLabel = textView;
        this.reviewRecommendationSummaryEntryValues = chipGroup;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryReviewRecommendationSummaryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryReviewRecommendationSummaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_review_recommendation_summary, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryReviewRecommendationSummaryBinding bind(View view) {
        int i = R.id.review_recommendation_summary_entry_label;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.review_recommendation_summary_entry_values;
            ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(view, i);
            if (chipGroup != null) {
                return new EntryReviewRecommendationSummaryBinding((LinearLayout) view, textView, chipGroup);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
