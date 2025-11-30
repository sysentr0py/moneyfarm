package com.moneyfarm.sections.recommendationReview;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.navigation.routing.RouteById;
import com.moneyfarm.sections.recommendationReview.ReviewRecommendationConfirmFragmentArgs;
import com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragmentArgs;
import com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragmentArgs;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewSummary;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReviewRecommendationRoute.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0013\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationRoute;", "Lcom/moneyfarm/navigation/routing/RouteById;", "id", "", "<init>", "(I)V", "EditRecommendation", "EditSummary", "EditConfirm", "Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationRoute$EditConfirm;", "Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationRoute$EditRecommendation;", "Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationRoute$EditSummary;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class ReviewRecommendationRoute extends RouteById {
    public static final int $stable = 0;

    public /* synthetic */ ReviewRecommendationRoute(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    private ReviewRecommendationRoute(int i) {
        super(i);
    }

    /* compiled from: ReviewRecommendationRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationRoute$EditRecommendation;", "Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationRoute;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class EditRecommendation extends ReviewRecommendationRoute {
        public static final int $stable = 0;
        private final String portfolioId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EditRecommendation(String portfolioId) {
            super(R.id.review_recommendation_edit, null);
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.portfolioId = portfolioId;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new ReviewRecommendationEditFragmentArgs.Builder(this.portfolioId).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: ReviewRecommendationRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationRoute$EditSummary;", "Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationRoute;", "summary", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary;", "<init>", "(Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary;)V", "getSummary", "()Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewSummary;", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class EditSummary extends ReviewRecommendationRoute {
        public static final int $stable = 0;
        private final RecommendationReviewSummary summary;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EditSummary(RecommendationReviewSummary summary) {
            super(R.id.review_recommendation_summary, null);
            Intrinsics.checkNotNullParameter(summary, "summary");
            this.summary = summary;
        }

        public final RecommendationReviewSummary getSummary() {
            return this.summary;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new ReviewRecommendationSummaryFragmentArgs.Builder(this.summary).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: ReviewRecommendationRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationRoute$EditConfirm;", "Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationRoute;", "title", "", "markdown", "ctaLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMarkdown", "getCtaLabel", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class EditConfirm extends ReviewRecommendationRoute {
        public static final int $stable = 0;
        private final String ctaLabel;
        private final String markdown;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EditConfirm(String title, String markdown, String ctaLabel) {
            super(R.id.review_recommendation_confirm, null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
            this.title = title;
            this.markdown = markdown;
            this.ctaLabel = ctaLabel;
        }

        public final String getCtaLabel() {
            return this.ctaLabel;
        }

        public final String getMarkdown() {
            return this.markdown;
        }

        public final String getTitle() {
            return this.title;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new ReviewRecommendationConfirmFragmentArgs.Builder(this.title, this.markdown, this.ctaLabel).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }
}
