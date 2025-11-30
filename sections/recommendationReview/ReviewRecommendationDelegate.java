package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.recommendations.TimeHorizonEntity;
import kotlin.Metadata;

/* compiled from: ReviewRecommendationDelegate.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0007H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationDelegate;", "", "getPortfolioReviewRecommendations", "", "portfolioId", "", "forced", "", "selectPortfolioTimeHorizon", "timeHorizon", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "selectInvestmentStyle", "investmentStyle", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "selectSatellites", "selectPortfolioLevel", "level", "", "onChangeActivityManaged", "checked", "onShowChangesSummary", "submitReview", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface ReviewRecommendationDelegate {
    void getPortfolioReviewRecommendations(String portfolioId, boolean forced);

    void onChangeActivityManaged(boolean checked);

    void onShowChangesSummary();

    void selectInvestmentStyle(InvestmentStyleEntity investmentStyle);

    void selectPortfolioLevel(int level);

    void selectPortfolioTimeHorizon(TimeHorizonEntity timeHorizon);

    void selectSatellites();

    void submitReview();
}
