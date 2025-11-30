package com.moneyfarm.sections.recommendationReview;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewSummary;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class ReviewRecommendationSummaryFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private ReviewRecommendationSummaryFragmentArgs() {
        this.arguments = new HashMap();
    }

    private ReviewRecommendationSummaryFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static ReviewRecommendationSummaryFragmentArgs fromBundle(Bundle bundle) {
        ReviewRecommendationSummaryFragmentArgs reviewRecommendationSummaryFragmentArgs = new ReviewRecommendationSummaryFragmentArgs();
        bundle.setClassLoader(ReviewRecommendationSummaryFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("summary")) {
            if (Parcelable.class.isAssignableFrom(RecommendationReviewSummary.class) || Serializable.class.isAssignableFrom(RecommendationReviewSummary.class)) {
                RecommendationReviewSummary recommendationReviewSummary = (RecommendationReviewSummary) bundle.get("summary");
                if (recommendationReviewSummary != null) {
                    reviewRecommendationSummaryFragmentArgs.arguments.put("summary", recommendationReviewSummary);
                    return reviewRecommendationSummaryFragmentArgs;
                }
                throw new IllegalArgumentException("Argument \"summary\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(RecommendationReviewSummary.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        throw new IllegalArgumentException("Required argument \"summary\" is missing and does not have an android:defaultValue");
    }

    public static ReviewRecommendationSummaryFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        ReviewRecommendationSummaryFragmentArgs reviewRecommendationSummaryFragmentArgs = new ReviewRecommendationSummaryFragmentArgs();
        if (savedStateHandle.contains("summary")) {
            RecommendationReviewSummary recommendationReviewSummary = (RecommendationReviewSummary) savedStateHandle.get("summary");
            if (recommendationReviewSummary != null) {
                reviewRecommendationSummaryFragmentArgs.arguments.put("summary", recommendationReviewSummary);
                return reviewRecommendationSummaryFragmentArgs;
            }
            throw new IllegalArgumentException("Argument \"summary\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"summary\" is missing and does not have an android:defaultValue");
    }

    public RecommendationReviewSummary getSummary() {
        return (RecommendationReviewSummary) this.arguments.get("summary");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("summary")) {
            RecommendationReviewSummary recommendationReviewSummary = (RecommendationReviewSummary) this.arguments.get("summary");
            if (Parcelable.class.isAssignableFrom(RecommendationReviewSummary.class) || recommendationReviewSummary == null) {
                bundle.putParcelable("summary", (Parcelable) Parcelable.class.cast(recommendationReviewSummary));
            } else {
                if (Serializable.class.isAssignableFrom(RecommendationReviewSummary.class)) {
                    bundle.putSerializable("summary", (Serializable) Serializable.class.cast(recommendationReviewSummary));
                    return bundle;
                }
                throw new UnsupportedOperationException(RecommendationReviewSummary.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("summary")) {
            RecommendationReviewSummary recommendationReviewSummary = (RecommendationReviewSummary) this.arguments.get("summary");
            if (Parcelable.class.isAssignableFrom(RecommendationReviewSummary.class) || recommendationReviewSummary == null) {
                savedStateHandle.set("summary", (Parcelable) Parcelable.class.cast(recommendationReviewSummary));
            } else {
                if (Serializable.class.isAssignableFrom(RecommendationReviewSummary.class)) {
                    savedStateHandle.set("summary", (Serializable) Serializable.class.cast(recommendationReviewSummary));
                    return savedStateHandle;
                }
                throw new UnsupportedOperationException(RecommendationReviewSummary.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        return savedStateHandle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ReviewRecommendationSummaryFragmentArgs reviewRecommendationSummaryFragmentArgs = (ReviewRecommendationSummaryFragmentArgs) obj;
        if (this.arguments.containsKey("summary") != reviewRecommendationSummaryFragmentArgs.arguments.containsKey("summary")) {
            return false;
        }
        return getSummary() == null ? reviewRecommendationSummaryFragmentArgs.getSummary() == null : getSummary().equals(reviewRecommendationSummaryFragmentArgs.getSummary());
    }

    public int hashCode() {
        return 31 + (getSummary() != null ? getSummary().hashCode() : 0);
    }

    public String toString() {
        return "ReviewRecommendationSummaryFragmentArgs{summary=" + getSummary() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(ReviewRecommendationSummaryFragmentArgs reviewRecommendationSummaryFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(reviewRecommendationSummaryFragmentArgs.arguments);
        }

        public Builder(RecommendationReviewSummary recommendationReviewSummary) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (recommendationReviewSummary == null) {
                throw new IllegalArgumentException("Argument \"summary\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("summary", recommendationReviewSummary);
        }

        public ReviewRecommendationSummaryFragmentArgs build() {
            return new ReviewRecommendationSummaryFragmentArgs(this.arguments);
        }

        public Builder setSummary(RecommendationReviewSummary recommendationReviewSummary) {
            if (recommendationReviewSummary == null) {
                throw new IllegalArgumentException("Argument \"summary\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("summary", recommendationReviewSummary);
            return this;
        }

        public RecommendationReviewSummary getSummary() {
            return (RecommendationReviewSummary) this.arguments.get("summary");
        }
    }
}
