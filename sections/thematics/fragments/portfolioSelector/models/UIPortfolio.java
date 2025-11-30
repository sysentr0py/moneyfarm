package com.moneyfarm.sections.thematics.fragments.portfolioSelector.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UIPortfolio.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u00016BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u000eHÆ\u0003J\t\u0010-\u001a\u00020\u0010HÆ\u0003J\t\u0010.\u001a\u00020\u0012HÆ\u0003Jm\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0013\u00100\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00067"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/models/UIPortfolio;", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/models/PortfolioSelectorModel;", "id", "", "info", "name", "threshold", "", "isEligibleForThemes", "", "performances", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/models/UIPortfolio$UIPerformance;", "ctaLabel", "ctaAction", "Landroid/view/View$OnClickListener;", "futureValueWithoutInterests", "", "productType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FZLcom/moneyfarm/sections/thematics/fragments/portfolioSelector/models/UIPortfolio$UIPerformance;Ljava/lang/String;Landroid/view/View$OnClickListener;DLcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;)V", "getId", "()Ljava/lang/String;", "getInfo", "getName", "getThreshold", "()F", "()Z", "getPerformances", "()Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/models/UIPortfolio$UIPerformance;", "getCtaLabel", "getCtaAction", "()Landroid/view/View$OnClickListener;", "getFutureValueWithoutInterests", "()D", "getProductType", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "UIPerformance", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class UIPortfolio extends PortfolioSelectorModel {
    public static final int $stable = 8;
    private final View.OnClickListener ctaAction;
    private final String ctaLabel;
    private final double futureValueWithoutInterests;
    private final String id;
    private final String info;
    private final boolean isEligibleForThemes;
    private final String name;
    private final UIPerformance performances;
    private final PortfolioTypeEntity productType;
    private final float threshold;

    public static /* synthetic */ UIPortfolio copy$default(UIPortfolio uIPortfolio, String str, String str2, String str3, float f, boolean z, UIPerformance uIPerformance, String str4, View.OnClickListener onClickListener, double d, PortfolioTypeEntity portfolioTypeEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uIPortfolio.id;
        }
        if ((i & 2) != 0) {
            str2 = uIPortfolio.info;
        }
        if ((i & 4) != 0) {
            str3 = uIPortfolio.name;
        }
        if ((i & 8) != 0) {
            f = uIPortfolio.threshold;
        }
        if ((i & 16) != 0) {
            z = uIPortfolio.isEligibleForThemes;
        }
        if ((i & 32) != 0) {
            uIPerformance = uIPortfolio.performances;
        }
        if ((i & 64) != 0) {
            str4 = uIPortfolio.ctaLabel;
        }
        if ((i & 128) != 0) {
            onClickListener = uIPortfolio.ctaAction;
        }
        if ((i & 256) != 0) {
            d = uIPortfolio.futureValueWithoutInterests;
        }
        if ((i & 512) != 0) {
            portfolioTypeEntity = uIPortfolio.productType;
        }
        PortfolioTypeEntity portfolioTypeEntity2 = portfolioTypeEntity;
        double d2 = d;
        String str5 = str4;
        View.OnClickListener onClickListener2 = onClickListener;
        boolean z2 = z;
        UIPerformance uIPerformance2 = uIPerformance;
        return uIPortfolio.copy(str, str2, str3, f, z2, uIPerformance2, str5, onClickListener2, d2, portfolioTypeEntity2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final PortfolioTypeEntity getProductType() {
        return this.productType;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    /* renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component4, reason: from getter */
    public final float getThreshold() {
        return this.threshold;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsEligibleForThemes() {
        return this.isEligibleForThemes;
    }

    /* renamed from: component6, reason: from getter */
    public final UIPerformance getPerformances() {
        return this.performances;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    /* renamed from: component8, reason: from getter */
    public final View.OnClickListener getCtaAction() {
        return this.ctaAction;
    }

    /* renamed from: component9, reason: from getter */
    public final double getFutureValueWithoutInterests() {
        return this.futureValueWithoutInterests;
    }

    public final UIPortfolio copy(String id, String info, String name, float threshold, boolean isEligibleForThemes, UIPerformance performances, String ctaLabel, View.OnClickListener ctaAction, double futureValueWithoutInterests, PortfolioTypeEntity productType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(performances, "performances");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        Intrinsics.checkNotNullParameter(ctaAction, "ctaAction");
        Intrinsics.checkNotNullParameter(productType, "productType");
        return new UIPortfolio(id, info, name, threshold, isEligibleForThemes, performances, ctaLabel, ctaAction, futureValueWithoutInterests, productType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UIPortfolio)) {
            return false;
        }
        UIPortfolio uIPortfolio = (UIPortfolio) other;
        return Intrinsics.areEqual(this.id, uIPortfolio.id) && Intrinsics.areEqual(this.info, uIPortfolio.info) && Intrinsics.areEqual(this.name, uIPortfolio.name) && Float.compare(this.threshold, uIPortfolio.threshold) == 0 && this.isEligibleForThemes == uIPortfolio.isEligibleForThemes && Intrinsics.areEqual(this.performances, uIPortfolio.performances) && Intrinsics.areEqual(this.ctaLabel, uIPortfolio.ctaLabel) && Intrinsics.areEqual(this.ctaAction, uIPortfolio.ctaAction) && Double.compare(this.futureValueWithoutInterests, uIPortfolio.futureValueWithoutInterests) == 0 && this.productType == uIPortfolio.productType;
    }

    public int hashCode() {
        return (((((((((((((((((this.id.hashCode() * 31) + this.info.hashCode()) * 31) + this.name.hashCode()) * 31) + Float.hashCode(this.threshold)) * 31) + Boolean.hashCode(this.isEligibleForThemes)) * 31) + this.performances.hashCode()) * 31) + this.ctaLabel.hashCode()) * 31) + this.ctaAction.hashCode()) * 31) + Double.hashCode(this.futureValueWithoutInterests)) * 31) + this.productType.hashCode();
    }

    public String toString() {
        return "UIPortfolio(id=" + this.id + ", info=" + this.info + ", name=" + this.name + ", threshold=" + this.threshold + ", isEligibleForThemes=" + this.isEligibleForThemes + ", performances=" + this.performances + ", ctaLabel=" + this.ctaLabel + ", ctaAction=" + this.ctaAction + ", futureValueWithoutInterests=" + this.futureValueWithoutInterests + ", productType=" + this.productType + ")";
    }

    public final String getId() {
        return this.id;
    }

    public final String getInfo() {
        return this.info;
    }

    public final String getName() {
        return this.name;
    }

    public final float getThreshold() {
        return this.threshold;
    }

    public final boolean isEligibleForThemes() {
        return this.isEligibleForThemes;
    }

    public final UIPerformance getPerformances() {
        return this.performances;
    }

    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final View.OnClickListener getCtaAction() {
        return this.ctaAction;
    }

    public final double getFutureValueWithoutInterests() {
        return this.futureValueWithoutInterests;
    }

    public final PortfolioTypeEntity getProductType() {
        return this.productType;
    }

    /* compiled from: UIPortfolio.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/models/UIPortfolio$UIPerformance;", "", "marketValue", "", "netContribution", "monthlyContributions", "themesPercentage", "performancesBefore", "performancesAfter", "<init>", "(DDDDDD)V", "getMarketValue", "()D", "getNetContribution", "getMonthlyContributions", "getThemesPercentage", "getPerformancesBefore", "getPerformancesAfter", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class UIPerformance {
        public static final int $stable = 0;
        private final double marketValue;
        private final double monthlyContributions;
        private final double netContribution;
        private final double performancesAfter;
        private final double performancesBefore;
        private final double themesPercentage;

        public static /* synthetic */ UIPerformance copy$default(UIPerformance uIPerformance, double d, double d2, double d3, double d4, double d5, double d6, int i, Object obj) {
            if ((i & 1) != 0) {
                d = uIPerformance.marketValue;
            }
            return uIPerformance.copy(d, (i & 2) != 0 ? uIPerformance.netContribution : d2, (i & 4) != 0 ? uIPerformance.monthlyContributions : d3, (i & 8) != 0 ? uIPerformance.themesPercentage : d4, (i & 16) != 0 ? uIPerformance.performancesBefore : d5, (i & 32) != 0 ? uIPerformance.performancesAfter : d6);
        }

        /* renamed from: component1, reason: from getter */
        public final double getMarketValue() {
            return this.marketValue;
        }

        /* renamed from: component2, reason: from getter */
        public final double getNetContribution() {
            return this.netContribution;
        }

        /* renamed from: component3, reason: from getter */
        public final double getMonthlyContributions() {
            return this.monthlyContributions;
        }

        /* renamed from: component4, reason: from getter */
        public final double getThemesPercentage() {
            return this.themesPercentage;
        }

        /* renamed from: component5, reason: from getter */
        public final double getPerformancesBefore() {
            return this.performancesBefore;
        }

        /* renamed from: component6, reason: from getter */
        public final double getPerformancesAfter() {
            return this.performancesAfter;
        }

        public final UIPerformance copy(double marketValue, double netContribution, double monthlyContributions, double themesPercentage, double performancesBefore, double performancesAfter) {
            return new UIPerformance(marketValue, netContribution, monthlyContributions, themesPercentage, performancesBefore, performancesAfter);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UIPerformance)) {
                return false;
            }
            UIPerformance uIPerformance = (UIPerformance) other;
            return Double.compare(this.marketValue, uIPerformance.marketValue) == 0 && Double.compare(this.netContribution, uIPerformance.netContribution) == 0 && Double.compare(this.monthlyContributions, uIPerformance.monthlyContributions) == 0 && Double.compare(this.themesPercentage, uIPerformance.themesPercentage) == 0 && Double.compare(this.performancesBefore, uIPerformance.performancesBefore) == 0 && Double.compare(this.performancesAfter, uIPerformance.performancesAfter) == 0;
        }

        public int hashCode() {
            return (((((((((Double.hashCode(this.marketValue) * 31) + Double.hashCode(this.netContribution)) * 31) + Double.hashCode(this.monthlyContributions)) * 31) + Double.hashCode(this.themesPercentage)) * 31) + Double.hashCode(this.performancesBefore)) * 31) + Double.hashCode(this.performancesAfter);
        }

        public String toString() {
            return "UIPerformance(marketValue=" + this.marketValue + ", netContribution=" + this.netContribution + ", monthlyContributions=" + this.monthlyContributions + ", themesPercentage=" + this.themesPercentage + ", performancesBefore=" + this.performancesBefore + ", performancesAfter=" + this.performancesAfter + ")";
        }

        public UIPerformance(double d, double d2, double d3, double d4, double d5, double d6) {
            this.marketValue = d;
            this.netContribution = d2;
            this.monthlyContributions = d3;
            this.themesPercentage = d4;
            this.performancesBefore = d5;
            this.performancesAfter = d6;
        }

        public final double getMarketValue() {
            return this.marketValue;
        }

        public final double getNetContribution() {
            return this.netContribution;
        }

        public final double getMonthlyContributions() {
            return this.monthlyContributions;
        }

        public final double getThemesPercentage() {
            return this.themesPercentage;
        }

        public final double getPerformancesBefore() {
            return this.performancesBefore;
        }

        public final double getPerformancesAfter() {
            return this.performancesAfter;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIPortfolio(String id, String info, String name, float f, boolean z, UIPerformance performances, String ctaLabel, View.OnClickListener ctaAction, double d, PortfolioTypeEntity productType) {
        super(null);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(performances, "performances");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        Intrinsics.checkNotNullParameter(ctaAction, "ctaAction");
        Intrinsics.checkNotNullParameter(productType, "productType");
        this.id = id;
        this.info = info;
        this.name = name;
        this.threshold = f;
        this.isEligibleForThemes = z;
        this.performances = performances;
        this.ctaLabel = ctaLabel;
        this.ctaAction = ctaAction;
        this.futureValueWithoutInterests = d;
        this.productType = productType;
    }
}
