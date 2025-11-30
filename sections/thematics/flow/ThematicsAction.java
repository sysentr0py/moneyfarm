package com.moneyfarm.sections.thematics.flow;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.moneyfarm.core.mvi.Action;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.sections.thematics.models.Theme;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicsAction.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\b\n\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/thematics/flow/ThematicsAction;", "Lcom/moneyfarm/core/mvi/Action;", "ConfirmThemes", "ConfirmPortfolio", "ConfirmAmount", "ShowBreakdownDetails", "ShowExpectedDetails", "ShowPastPerfDetails", "ConfirmRecommendedPortfolio", "OverrideState", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ConfirmAmount;", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ConfirmPortfolio;", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ConfirmRecommendedPortfolio;", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ConfirmThemes;", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$OverrideState;", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ShowBreakdownDetails;", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ShowExpectedDetails;", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ShowPastPerfDetails;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public interface ThematicsAction extends Action {

    /* compiled from: ThematicsAction.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ConfirmThemes;", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction;", "themesList", "", "Lcom/moneyfarm/sections/thematics/models/Theme;", "portfolioId", "", "thematicThreshold", "Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;)V", "getThemesList", "()Ljava/util/List;", "getPortfolioId", "()Ljava/lang/String;", "getThematicThreshold", "()Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ConfirmThemes implements ThematicsAction {
        public static final int $stable = 8;
        private final String portfolioId;
        private final PortfolioConstraintAmountRange thematicThreshold;
        private final List<Theme> themesList;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ConfirmThemes copy$default(ConfirmThemes confirmThemes, List list, String str, PortfolioConstraintAmountRange portfolioConstraintAmountRange, int i, Object obj) {
            if ((i & 1) != 0) {
                list = confirmThemes.themesList;
            }
            if ((i & 2) != 0) {
                str = confirmThemes.portfolioId;
            }
            if ((i & 4) != 0) {
                portfolioConstraintAmountRange = confirmThemes.thematicThreshold;
            }
            return confirmThemes.copy(list, str, portfolioConstraintAmountRange);
        }

        public final List<Theme> component1() {
            return this.themesList;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component3, reason: from getter */
        public final PortfolioConstraintAmountRange getThematicThreshold() {
            return this.thematicThreshold;
        }

        public final ConfirmThemes copy(List<Theme> themesList, String portfolioId, PortfolioConstraintAmountRange thematicThreshold) {
            Intrinsics.checkNotNullParameter(themesList, "themesList");
            Intrinsics.checkNotNullParameter(thematicThreshold, "thematicThreshold");
            return new ConfirmThemes(themesList, portfolioId, thematicThreshold);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConfirmThemes)) {
                return false;
            }
            ConfirmThemes confirmThemes = (ConfirmThemes) other;
            return Intrinsics.areEqual(this.themesList, confirmThemes.themesList) && Intrinsics.areEqual(this.portfolioId, confirmThemes.portfolioId) && Intrinsics.areEqual(this.thematicThreshold, confirmThemes.thematicThreshold);
        }

        public int hashCode() {
            int hashCode = this.themesList.hashCode() * 31;
            String str = this.portfolioId;
            return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.thematicThreshold.hashCode();
        }

        public String toString() {
            return "ConfirmThemes(themesList=" + this.themesList + ", portfolioId=" + this.portfolioId + ", thematicThreshold=" + this.thematicThreshold + ")";
        }

        public ConfirmThemes(List<Theme> themesList, String str, PortfolioConstraintAmountRange thematicThreshold) {
            Intrinsics.checkNotNullParameter(themesList, "themesList");
            Intrinsics.checkNotNullParameter(thematicThreshold, "thematicThreshold");
            this.themesList = themesList;
            this.portfolioId = str;
            this.thematicThreshold = thematicThreshold;
        }

        public /* synthetic */ ConfirmThemes(List list, String str, PortfolioConstraintAmountRange portfolioConstraintAmountRange, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i & 2) != 0 ? null : str, portfolioConstraintAmountRange);
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final PortfolioConstraintAmountRange getThematicThreshold() {
            return this.thematicThreshold;
        }

        public final List<Theme> getThemesList() {
            return this.themesList;
        }
    }

    /* compiled from: ThematicsAction.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ConfirmPortfolio;", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction;", "portfolio", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;", NotificationCompat.CATEGORY_RECOMMENDATION, "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity;", "portfolioModel", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;", "performancesAfter", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity;Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;)V", "getPortfolio", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;", "getRecommendation", "()Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity;", "getPortfolioModel", "()Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;", "getPerformancesAfter", "()Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ConfirmPortfolio implements ThematicsAction {
        public static final int $stable = 8;
        private final ModelPortfolioEntity.ExpectedPerformances performancesAfter;
        private final PortfolioEntity portfolio;
        private final ModelPortfolioEntity portfolioModel;
        private final PortfolioRecommendationsEntity recommendation;

        public static /* synthetic */ ConfirmPortfolio copy$default(ConfirmPortfolio confirmPortfolio, PortfolioEntity portfolioEntity, PortfolioRecommendationsEntity portfolioRecommendationsEntity, ModelPortfolioEntity modelPortfolioEntity, ModelPortfolioEntity.ExpectedPerformances expectedPerformances, int i, Object obj) {
            if ((i & 1) != 0) {
                portfolioEntity = confirmPortfolio.portfolio;
            }
            if ((i & 2) != 0) {
                portfolioRecommendationsEntity = confirmPortfolio.recommendation;
            }
            if ((i & 4) != 0) {
                modelPortfolioEntity = confirmPortfolio.portfolioModel;
            }
            if ((i & 8) != 0) {
                expectedPerformances = confirmPortfolio.performancesAfter;
            }
            return confirmPortfolio.copy(portfolioEntity, portfolioRecommendationsEntity, modelPortfolioEntity, expectedPerformances);
        }

        /* renamed from: component1, reason: from getter */
        public final PortfolioEntity getPortfolio() {
            return this.portfolio;
        }

        /* renamed from: component2, reason: from getter */
        public final PortfolioRecommendationsEntity getRecommendation() {
            return this.recommendation;
        }

        /* renamed from: component3, reason: from getter */
        public final ModelPortfolioEntity getPortfolioModel() {
            return this.portfolioModel;
        }

        /* renamed from: component4, reason: from getter */
        public final ModelPortfolioEntity.ExpectedPerformances getPerformancesAfter() {
            return this.performancesAfter;
        }

        public final ConfirmPortfolio copy(PortfolioEntity portfolio, PortfolioRecommendationsEntity recommendation, ModelPortfolioEntity portfolioModel, ModelPortfolioEntity.ExpectedPerformances performancesAfter) {
            Intrinsics.checkNotNullParameter(portfolio, "portfolio");
            Intrinsics.checkNotNullParameter(recommendation, "recommendation");
            Intrinsics.checkNotNullParameter(portfolioModel, "portfolioModel");
            Intrinsics.checkNotNullParameter(performancesAfter, "performancesAfter");
            return new ConfirmPortfolio(portfolio, recommendation, portfolioModel, performancesAfter);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConfirmPortfolio)) {
                return false;
            }
            ConfirmPortfolio confirmPortfolio = (ConfirmPortfolio) other;
            return Intrinsics.areEqual(this.portfolio, confirmPortfolio.portfolio) && Intrinsics.areEqual(this.recommendation, confirmPortfolio.recommendation) && Intrinsics.areEqual(this.portfolioModel, confirmPortfolio.portfolioModel) && Intrinsics.areEqual(this.performancesAfter, confirmPortfolio.performancesAfter);
        }

        public int hashCode() {
            return (((((this.portfolio.hashCode() * 31) + this.recommendation.hashCode()) * 31) + this.portfolioModel.hashCode()) * 31) + this.performancesAfter.hashCode();
        }

        public String toString() {
            return "ConfirmPortfolio(portfolio=" + this.portfolio + ", recommendation=" + this.recommendation + ", portfolioModel=" + this.portfolioModel + ", performancesAfter=" + this.performancesAfter + ")";
        }

        public ConfirmPortfolio(PortfolioEntity portfolio, PortfolioRecommendationsEntity recommendation, ModelPortfolioEntity portfolioModel, ModelPortfolioEntity.ExpectedPerformances performancesAfter) {
            Intrinsics.checkNotNullParameter(portfolio, "portfolio");
            Intrinsics.checkNotNullParameter(recommendation, "recommendation");
            Intrinsics.checkNotNullParameter(portfolioModel, "portfolioModel");
            Intrinsics.checkNotNullParameter(performancesAfter, "performancesAfter");
            this.portfolio = portfolio;
            this.recommendation = recommendation;
            this.portfolioModel = portfolioModel;
            this.performancesAfter = performancesAfter;
        }

        public final PortfolioEntity getPortfolio() {
            return this.portfolio;
        }

        public final PortfolioRecommendationsEntity getRecommendation() {
            return this.recommendation;
        }

        public final ModelPortfolioEntity getPortfolioModel() {
            return this.portfolioModel;
        }

        public final ModelPortfolioEntity.ExpectedPerformances getPerformancesAfter() {
            return this.performancesAfter;
        }
    }

    /* compiled from: ThematicsAction.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ConfirmAmount;", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "<init>", "(D)V", "getAmount", "()D", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ConfirmAmount implements ThematicsAction {
        public static final int $stable = 0;
        private final double amount;

        public static /* synthetic */ ConfirmAmount copy$default(ConfirmAmount confirmAmount, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                d = confirmAmount.amount;
            }
            return confirmAmount.copy(d);
        }

        /* renamed from: component1, reason: from getter */
        public final double getAmount() {
            return this.amount;
        }

        public final ConfirmAmount copy(double amount) {
            return new ConfirmAmount(amount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ConfirmAmount) && Double.compare(this.amount, ((ConfirmAmount) other).amount) == 0;
        }

        public int hashCode() {
            return Double.hashCode(this.amount);
        }

        public String toString() {
            return "ConfirmAmount(amount=" + this.amount + ")";
        }

        public ConfirmAmount(double d) {
            this.amount = d;
        }

        public final double getAmount() {
            return this.amount;
        }
    }

    /* compiled from: ThematicsAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ShowBreakdownDetails;", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class ShowBreakdownDetails implements ThematicsAction {
        public static final int $stable = 0;
        public static final ShowBreakdownDetails INSTANCE = new ShowBreakdownDetails();

        private ShowBreakdownDetails() {
        }
    }

    /* compiled from: ThematicsAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ShowExpectedDetails;", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class ShowExpectedDetails implements ThematicsAction {
        public static final int $stable = 0;
        public static final ShowExpectedDetails INSTANCE = new ShowExpectedDetails();

        private ShowExpectedDetails() {
        }
    }

    /* compiled from: ThematicsAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ShowPastPerfDetails;", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class ShowPastPerfDetails implements ThematicsAction {
        public static final int $stable = 0;
        public static final ShowPastPerfDetails INSTANCE = new ShowPastPerfDetails();

        private ShowPastPerfDetails() {
        }
    }

    /* compiled from: ThematicsAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ConfirmRecommendedPortfolio;", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class ConfirmRecommendedPortfolio implements ThematicsAction {
        public static final int $stable = 0;
        public static final ConfirmRecommendedPortfolio INSTANCE = new ConfirmRecommendedPortfolio();

        private ConfirmRecommendedPortfolio() {
        }
    }

    /* compiled from: ThematicsAction.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$OverrideState;", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction;", "thematicState", "Lcom/moneyfarm/sections/thematics/flow/ThematicState;", "<init>", "(Lcom/moneyfarm/sections/thematics/flow/ThematicState;)V", "getThematicState", "()Lcom/moneyfarm/sections/thematics/flow/ThematicState;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class OverrideState implements ThematicsAction {
        public static final int $stable = 8;
        private final ThematicState thematicState;

        public static /* synthetic */ OverrideState copy$default(OverrideState overrideState, ThematicState thematicState, int i, Object obj) {
            if ((i & 1) != 0) {
                thematicState = overrideState.thematicState;
            }
            return overrideState.copy(thematicState);
        }

        /* renamed from: component1, reason: from getter */
        public final ThematicState getThematicState() {
            return this.thematicState;
        }

        public final OverrideState copy(ThematicState thematicState) {
            Intrinsics.checkNotNullParameter(thematicState, "thematicState");
            return new OverrideState(thematicState);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OverrideState) && Intrinsics.areEqual(this.thematicState, ((OverrideState) other).thematicState);
        }

        public int hashCode() {
            return this.thematicState.hashCode();
        }

        public String toString() {
            return "OverrideState(thematicState=" + this.thematicState + ")";
        }

        public OverrideState(ThematicState thematicState) {
            Intrinsics.checkNotNullParameter(thematicState, "thematicState");
            this.thematicState = thematicState;
        }

        public final ThematicState getThematicState() {
            return this.thematicState;
        }
    }
}
