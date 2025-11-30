package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.publicApi.InvestmentAllocation;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.sections.activities.models.Entry;
import com.moneyfarm.ui.models.TimeFrame;
import java.util.List;
import kotlin.Metadata;

/* compiled from: PortfolioDetailDelegate.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J&\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J4\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\"\u0010\u001b\u001a\u00020\u00032\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\f0\u001e0\u001dH&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0014H&J\b\u0010%\u001a\u00020\u0003H&J\u0018\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u0014H&J\b\u0010)\u001a\u00020\u0003H&¨\u0006*À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioDetailDelegate;", "", "fetchPortfolio", "", "reloadAll", "reloadNotifications", "reloadChart", "portfolio", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "account", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "disinvestmentRequests", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;", "reloadSuitabilityCard", "reloadIsaAllowance", "reloadJisaAllowance", "reloadAssetAllocation", "reloadInvestmentFocus", "portfolioUUID", "", "investmentAllocation", "Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "investmentStyle", "Lcom/moneyfarm/data/enum/InvestmentStyle;", "portfolioType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "registerActivitiesLiveData", "activitiesLiveData", "Landroidx/lifecycle/LiveData;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/activities/models/Entry;", "onChartTimeFrameChange", "timeFrame", "Lcom/moneyfarm/ui/models/TimeFrame;", "renamePortfolio", "newName", "deletePortfolio", "showInfoBottomSheet", "title", "markdown", "reloadSippTransfers", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface PortfolioDetailDelegate {
    void deletePortfolio();

    void fetchPortfolio();

    void onChartTimeFrameChange(TimeFrame timeFrame);

    void registerActivitiesLiveData(LiveData<LiveDataResult<List<Entry>>> activitiesLiveData);

    void reloadAll();

    void reloadAssetAllocation();

    void reloadAssetAllocation(String portfolioUUID, InvestmentAllocation investmentAllocation, InvestmentStyle investmentStyle, PortfolioTypeEntity portfolioType);

    void reloadChart();

    void reloadChart(PortfolioDefinition portfolio, AccountEntity account, List<? extends PortfolioDisinvestmentRequestEntity> disinvestmentRequests);

    void reloadInvestmentFocus();

    void reloadIsaAllowance();

    void reloadJisaAllowance();

    void reloadNotifications();

    void reloadSippTransfers();

    void reloadSuitabilityCard();

    void renamePortfolio(String newName);

    void showInfoBottomSheet(String title, String markdown);

    /* compiled from: PortfolioDetailDelegate.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class DefaultImpls {
    }

    static /* synthetic */ void reloadAssetAllocation$default(PortfolioDetailDelegate portfolioDetailDelegate, String str, InvestmentAllocation investmentAllocation, InvestmentStyle investmentStyle, PortfolioTypeEntity portfolioTypeEntity, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reloadAssetAllocation");
        }
        if ((i & 2) != 0) {
            investmentAllocation = null;
        }
        if ((i & 4) != 0) {
            investmentStyle = null;
        }
        if ((i & 8) != 0) {
            portfolioTypeEntity = null;
        }
        portfolioDetailDelegate.reloadAssetAllocation(str, investmentAllocation, investmentStyle, portfolioTypeEntity);
    }
}
