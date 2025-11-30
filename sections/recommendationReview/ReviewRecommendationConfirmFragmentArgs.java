package com.moneyfarm.sections.recommendationReview;

import android.os.Bundle;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class ReviewRecommendationConfirmFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private ReviewRecommendationConfirmFragmentArgs() {
        this.arguments = new HashMap();
    }

    private ReviewRecommendationConfirmFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static ReviewRecommendationConfirmFragmentArgs fromBundle(Bundle bundle) {
        ReviewRecommendationConfirmFragmentArgs reviewRecommendationConfirmFragmentArgs = new ReviewRecommendationConfirmFragmentArgs();
        bundle.setClassLoader(ReviewRecommendationConfirmFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("title")) {
            String string = bundle.getString("title");
            if (string != null) {
                reviewRecommendationConfirmFragmentArgs.arguments.put("title", string);
                if (bundle.containsKey("markdown")) {
                    String string2 = bundle.getString("markdown");
                    if (string2 != null) {
                        reviewRecommendationConfirmFragmentArgs.arguments.put("markdown", string2);
                        if (bundle.containsKey("ctaLabel")) {
                            String string3 = bundle.getString("ctaLabel");
                            if (string3 != null) {
                                reviewRecommendationConfirmFragmentArgs.arguments.put("ctaLabel", string3);
                                return reviewRecommendationConfirmFragmentArgs;
                            }
                            throw new IllegalArgumentException("Argument \"ctaLabel\" is marked as non-null but was passed a null value.");
                        }
                        throw new IllegalArgumentException("Required argument \"ctaLabel\" is missing and does not have an android:defaultValue");
                    }
                    throw new IllegalArgumentException("Argument \"markdown\" is marked as non-null but was passed a null value.");
                }
                throw new IllegalArgumentException("Required argument \"markdown\" is missing and does not have an android:defaultValue");
            }
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"title\" is missing and does not have an android:defaultValue");
    }

    public static ReviewRecommendationConfirmFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        ReviewRecommendationConfirmFragmentArgs reviewRecommendationConfirmFragmentArgs = new ReviewRecommendationConfirmFragmentArgs();
        if (savedStateHandle.contains("title")) {
            String str = (String) savedStateHandle.get("title");
            if (str != null) {
                reviewRecommendationConfirmFragmentArgs.arguments.put("title", str);
                if (savedStateHandle.contains("markdown")) {
                    String str2 = (String) savedStateHandle.get("markdown");
                    if (str2 != null) {
                        reviewRecommendationConfirmFragmentArgs.arguments.put("markdown", str2);
                        if (savedStateHandle.contains("ctaLabel")) {
                            String str3 = (String) savedStateHandle.get("ctaLabel");
                            if (str3 != null) {
                                reviewRecommendationConfirmFragmentArgs.arguments.put("ctaLabel", str3);
                                return reviewRecommendationConfirmFragmentArgs;
                            }
                            throw new IllegalArgumentException("Argument \"ctaLabel\" is marked as non-null but was passed a null value.");
                        }
                        throw new IllegalArgumentException("Required argument \"ctaLabel\" is missing and does not have an android:defaultValue");
                    }
                    throw new IllegalArgumentException("Argument \"markdown\" is marked as non-null but was passed a null value.");
                }
                throw new IllegalArgumentException("Required argument \"markdown\" is missing and does not have an android:defaultValue");
            }
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"title\" is missing and does not have an android:defaultValue");
    }

    public String getTitle() {
        return (String) this.arguments.get("title");
    }

    public String getMarkdown() {
        return (String) this.arguments.get("markdown");
    }

    public String getCtaLabel() {
        return (String) this.arguments.get("ctaLabel");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("title")) {
            bundle.putString("title", (String) this.arguments.get("title"));
        }
        if (this.arguments.containsKey("markdown")) {
            bundle.putString("markdown", (String) this.arguments.get("markdown"));
        }
        if (this.arguments.containsKey("ctaLabel")) {
            bundle.putString("ctaLabel", (String) this.arguments.get("ctaLabel"));
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("title")) {
            savedStateHandle.set("title", (String) this.arguments.get("title"));
        }
        if (this.arguments.containsKey("markdown")) {
            savedStateHandle.set("markdown", (String) this.arguments.get("markdown"));
        }
        if (this.arguments.containsKey("ctaLabel")) {
            savedStateHandle.set("ctaLabel", (String) this.arguments.get("ctaLabel"));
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
        ReviewRecommendationConfirmFragmentArgs reviewRecommendationConfirmFragmentArgs = (ReviewRecommendationConfirmFragmentArgs) obj;
        if (this.arguments.containsKey("title") != reviewRecommendationConfirmFragmentArgs.arguments.containsKey("title")) {
            return false;
        }
        if (getTitle() == null ? reviewRecommendationConfirmFragmentArgs.getTitle() != null : !getTitle().equals(reviewRecommendationConfirmFragmentArgs.getTitle())) {
            return false;
        }
        if (this.arguments.containsKey("markdown") != reviewRecommendationConfirmFragmentArgs.arguments.containsKey("markdown")) {
            return false;
        }
        if (getMarkdown() == null ? reviewRecommendationConfirmFragmentArgs.getMarkdown() != null : !getMarkdown().equals(reviewRecommendationConfirmFragmentArgs.getMarkdown())) {
            return false;
        }
        if (this.arguments.containsKey("ctaLabel") != reviewRecommendationConfirmFragmentArgs.arguments.containsKey("ctaLabel")) {
            return false;
        }
        return getCtaLabel() == null ? reviewRecommendationConfirmFragmentArgs.getCtaLabel() == null : getCtaLabel().equals(reviewRecommendationConfirmFragmentArgs.getCtaLabel());
    }

    public int hashCode() {
        return (((((getTitle() != null ? getTitle().hashCode() : 0) + 31) * 31) + (getMarkdown() != null ? getMarkdown().hashCode() : 0)) * 31) + (getCtaLabel() != null ? getCtaLabel().hashCode() : 0);
    }

    public String toString() {
        return "ReviewRecommendationConfirmFragmentArgs{title=" + getTitle() + ", markdown=" + getMarkdown() + ", ctaLabel=" + getCtaLabel() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(ReviewRecommendationConfirmFragmentArgs reviewRecommendationConfirmFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(reviewRecommendationConfirmFragmentArgs.arguments);
        }

        public Builder(String str, String str2, String str3) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("title", str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"markdown\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("markdown", str2);
            if (str3 == null) {
                throw new IllegalArgumentException("Argument \"ctaLabel\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("ctaLabel", str3);
        }

        public ReviewRecommendationConfirmFragmentArgs build() {
            return new ReviewRecommendationConfirmFragmentArgs(this.arguments);
        }

        public Builder setTitle(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("title", str);
            return this;
        }

        public Builder setMarkdown(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"markdown\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("markdown", str);
            return this;
        }

        public Builder setCtaLabel(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"ctaLabel\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("ctaLabel", str);
            return this;
        }

        public String getTitle() {
            return (String) this.arguments.get("title");
        }

        public String getMarkdown() {
            return (String) this.arguments.get("markdown");
        }

        public String getCtaLabel() {
            return (String) this.arguments.get("ctaLabel");
        }
    }
}
