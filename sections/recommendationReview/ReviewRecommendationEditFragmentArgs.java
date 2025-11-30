package com.moneyfarm.sections.recommendationReview;

import android.os.Bundle;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class ReviewRecommendationEditFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private ReviewRecommendationEditFragmentArgs() {
        this.arguments = new HashMap();
    }

    private ReviewRecommendationEditFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static ReviewRecommendationEditFragmentArgs fromBundle(Bundle bundle) {
        ReviewRecommendationEditFragmentArgs reviewRecommendationEditFragmentArgs = new ReviewRecommendationEditFragmentArgs();
        bundle.setClassLoader(ReviewRecommendationEditFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("portfolioId")) {
            String string = bundle.getString("portfolioId");
            if (string != null) {
                reviewRecommendationEditFragmentArgs.arguments.put("portfolioId", string);
                return reviewRecommendationEditFragmentArgs;
            }
            throw new IllegalArgumentException("Argument \"portfolioId\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"portfolioId\" is missing and does not have an android:defaultValue");
    }

    public static ReviewRecommendationEditFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        ReviewRecommendationEditFragmentArgs reviewRecommendationEditFragmentArgs = new ReviewRecommendationEditFragmentArgs();
        if (savedStateHandle.contains("portfolioId")) {
            String str = (String) savedStateHandle.get("portfolioId");
            if (str != null) {
                reviewRecommendationEditFragmentArgs.arguments.put("portfolioId", str);
                return reviewRecommendationEditFragmentArgs;
            }
            throw new IllegalArgumentException("Argument \"portfolioId\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"portfolioId\" is missing and does not have an android:defaultValue");
    }

    public String getPortfolioId() {
        return (String) this.arguments.get("portfolioId");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("portfolioId")) {
            bundle.putString("portfolioId", (String) this.arguments.get("portfolioId"));
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("portfolioId")) {
            savedStateHandle.set("portfolioId", (String) this.arguments.get("portfolioId"));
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
        ReviewRecommendationEditFragmentArgs reviewRecommendationEditFragmentArgs = (ReviewRecommendationEditFragmentArgs) obj;
        if (this.arguments.containsKey("portfolioId") != reviewRecommendationEditFragmentArgs.arguments.containsKey("portfolioId")) {
            return false;
        }
        return getPortfolioId() == null ? reviewRecommendationEditFragmentArgs.getPortfolioId() == null : getPortfolioId().equals(reviewRecommendationEditFragmentArgs.getPortfolioId());
    }

    public int hashCode() {
        return 31 + (getPortfolioId() != null ? getPortfolioId().hashCode() : 0);
    }

    public String toString() {
        return "ReviewRecommendationEditFragmentArgs{portfolioId=" + getPortfolioId() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(ReviewRecommendationEditFragmentArgs reviewRecommendationEditFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(reviewRecommendationEditFragmentArgs.arguments);
        }

        public Builder(String str) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"portfolioId\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("portfolioId", str);
        }

        public ReviewRecommendationEditFragmentArgs build() {
            return new ReviewRecommendationEditFragmentArgs(this.arguments);
        }

        public Builder setPortfolioId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"portfolioId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("portfolioId", str);
            return this;
        }

        public String getPortfolioId() {
            return (String) this.arguments.get("portfolioId");
        }
    }
}
