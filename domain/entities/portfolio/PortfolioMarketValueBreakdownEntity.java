package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioMarketValueBreakdownEntity.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00013Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J}\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0006HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017¨\u00064"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioMarketValueBreakdownEntity;", "", "startDate", "", "endDate", "startMarketValue", "", "endMarketValue", "marketImpact", "investments", "disinvestments", "dividends", "coupons", "fees", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioMarketValueBreakdownEntity$Fee;", "taxes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/util/List;Ljava/lang/Number;)V", "getStartDate", "()Ljava/lang/String;", "getEndDate", "getStartMarketValue", "()Ljava/lang/Number;", "getEndMarketValue", "getMarketImpact", "getInvestments", "getDisinvestments", "getDividends", "getCoupons", "getFees", "()Ljava/util/List;", "getTaxes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Fee", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PortfolioMarketValueBreakdownEntity {
    private final Number coupons;
    private final Number disinvestments;
    private final Number dividends;
    private final String endDate;
    private final Number endMarketValue;
    private final List<Fee> fees;
    private final Number investments;
    private final Number marketImpact;
    private final String startDate;
    private final Number startMarketValue;
    private final Number taxes;

    public static /* synthetic */ PortfolioMarketValueBreakdownEntity copy$default(PortfolioMarketValueBreakdownEntity portfolioMarketValueBreakdownEntity, String str, String str2, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, Number number7, List list, Number number8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = portfolioMarketValueBreakdownEntity.startDate;
        }
        if ((i & 2) != 0) {
            str2 = portfolioMarketValueBreakdownEntity.endDate;
        }
        if ((i & 4) != 0) {
            number = portfolioMarketValueBreakdownEntity.startMarketValue;
        }
        if ((i & 8) != 0) {
            number2 = portfolioMarketValueBreakdownEntity.endMarketValue;
        }
        if ((i & 16) != 0) {
            number3 = portfolioMarketValueBreakdownEntity.marketImpact;
        }
        if ((i & 32) != 0) {
            number4 = portfolioMarketValueBreakdownEntity.investments;
        }
        if ((i & 64) != 0) {
            number5 = portfolioMarketValueBreakdownEntity.disinvestments;
        }
        if ((i & 128) != 0) {
            number6 = portfolioMarketValueBreakdownEntity.dividends;
        }
        if ((i & 256) != 0) {
            number7 = portfolioMarketValueBreakdownEntity.coupons;
        }
        if ((i & 512) != 0) {
            list = portfolioMarketValueBreakdownEntity.fees;
        }
        if ((i & 1024) != 0) {
            number8 = portfolioMarketValueBreakdownEntity.taxes;
        }
        List list2 = list;
        Number number9 = number8;
        Number number10 = number6;
        Number number11 = number7;
        Number number12 = number4;
        Number number13 = number5;
        Number number14 = number3;
        Number number15 = number;
        return portfolioMarketValueBreakdownEntity.copy(str, str2, number15, number2, number14, number12, number13, number10, number11, list2, number9);
    }

    /* renamed from: component1, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    public final List<Fee> component10() {
        return this.fees;
    }

    /* renamed from: component11, reason: from getter */
    public final Number getTaxes() {
        return this.taxes;
    }

    /* renamed from: component2, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    /* renamed from: component3, reason: from getter */
    public final Number getStartMarketValue() {
        return this.startMarketValue;
    }

    /* renamed from: component4, reason: from getter */
    public final Number getEndMarketValue() {
        return this.endMarketValue;
    }

    /* renamed from: component5, reason: from getter */
    public final Number getMarketImpact() {
        return this.marketImpact;
    }

    /* renamed from: component6, reason: from getter */
    public final Number getInvestments() {
        return this.investments;
    }

    /* renamed from: component7, reason: from getter */
    public final Number getDisinvestments() {
        return this.disinvestments;
    }

    /* renamed from: component8, reason: from getter */
    public final Number getDividends() {
        return this.dividends;
    }

    /* renamed from: component9, reason: from getter */
    public final Number getCoupons() {
        return this.coupons;
    }

    public final PortfolioMarketValueBreakdownEntity copy(String startDate, String endDate, Number startMarketValue, Number endMarketValue, Number marketImpact, Number investments, Number disinvestments, Number dividends, Number coupons, List<Fee> fees, Number taxes) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(startMarketValue, "startMarketValue");
        Intrinsics.checkNotNullParameter(endMarketValue, "endMarketValue");
        Intrinsics.checkNotNullParameter(marketImpact, "marketImpact");
        Intrinsics.checkNotNullParameter(investments, "investments");
        Intrinsics.checkNotNullParameter(disinvestments, "disinvestments");
        Intrinsics.checkNotNullParameter(dividends, "dividends");
        Intrinsics.checkNotNullParameter(coupons, "coupons");
        Intrinsics.checkNotNullParameter(fees, "fees");
        Intrinsics.checkNotNullParameter(taxes, "taxes");
        return new PortfolioMarketValueBreakdownEntity(startDate, endDate, startMarketValue, endMarketValue, marketImpact, investments, disinvestments, dividends, coupons, fees, taxes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioMarketValueBreakdownEntity)) {
            return false;
        }
        PortfolioMarketValueBreakdownEntity portfolioMarketValueBreakdownEntity = (PortfolioMarketValueBreakdownEntity) other;
        return Intrinsics.areEqual(this.startDate, portfolioMarketValueBreakdownEntity.startDate) && Intrinsics.areEqual(this.endDate, portfolioMarketValueBreakdownEntity.endDate) && Intrinsics.areEqual(this.startMarketValue, portfolioMarketValueBreakdownEntity.startMarketValue) && Intrinsics.areEqual(this.endMarketValue, portfolioMarketValueBreakdownEntity.endMarketValue) && Intrinsics.areEqual(this.marketImpact, portfolioMarketValueBreakdownEntity.marketImpact) && Intrinsics.areEqual(this.investments, portfolioMarketValueBreakdownEntity.investments) && Intrinsics.areEqual(this.disinvestments, portfolioMarketValueBreakdownEntity.disinvestments) && Intrinsics.areEqual(this.dividends, portfolioMarketValueBreakdownEntity.dividends) && Intrinsics.areEqual(this.coupons, portfolioMarketValueBreakdownEntity.coupons) && Intrinsics.areEqual(this.fees, portfolioMarketValueBreakdownEntity.fees) && Intrinsics.areEqual(this.taxes, portfolioMarketValueBreakdownEntity.taxes);
    }

    public int hashCode() {
        return (((((((((((((((((((this.startDate.hashCode() * 31) + this.endDate.hashCode()) * 31) + this.startMarketValue.hashCode()) * 31) + this.endMarketValue.hashCode()) * 31) + this.marketImpact.hashCode()) * 31) + this.investments.hashCode()) * 31) + this.disinvestments.hashCode()) * 31) + this.dividends.hashCode()) * 31) + this.coupons.hashCode()) * 31) + this.fees.hashCode()) * 31) + this.taxes.hashCode();
    }

    public String toString() {
        return "PortfolioMarketValueBreakdownEntity(startDate=" + this.startDate + ", endDate=" + this.endDate + ", startMarketValue=" + this.startMarketValue + ", endMarketValue=" + this.endMarketValue + ", marketImpact=" + this.marketImpact + ", investments=" + this.investments + ", disinvestments=" + this.disinvestments + ", dividends=" + this.dividends + ", coupons=" + this.coupons + ", fees=" + this.fees + ", taxes=" + this.taxes + ")";
    }

    public PortfolioMarketValueBreakdownEntity(String startDate, String endDate, Number startMarketValue, Number endMarketValue, Number marketImpact, Number investments, Number disinvestments, Number dividends, Number coupons, List<Fee> fees, Number taxes) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(startMarketValue, "startMarketValue");
        Intrinsics.checkNotNullParameter(endMarketValue, "endMarketValue");
        Intrinsics.checkNotNullParameter(marketImpact, "marketImpact");
        Intrinsics.checkNotNullParameter(investments, "investments");
        Intrinsics.checkNotNullParameter(disinvestments, "disinvestments");
        Intrinsics.checkNotNullParameter(dividends, "dividends");
        Intrinsics.checkNotNullParameter(coupons, "coupons");
        Intrinsics.checkNotNullParameter(fees, "fees");
        Intrinsics.checkNotNullParameter(taxes, "taxes");
        this.startDate = startDate;
        this.endDate = endDate;
        this.startMarketValue = startMarketValue;
        this.endMarketValue = endMarketValue;
        this.marketImpact = marketImpact;
        this.investments = investments;
        this.disinvestments = disinvestments;
        this.dividends = dividends;
        this.coupons = coupons;
        this.fees = fees;
        this.taxes = taxes;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final Number getStartMarketValue() {
        return this.startMarketValue;
    }

    public final Number getEndMarketValue() {
        return this.endMarketValue;
    }

    public final Number getMarketImpact() {
        return this.marketImpact;
    }

    public final Number getInvestments() {
        return this.investments;
    }

    public final Number getDisinvestments() {
        return this.disinvestments;
    }

    public final Number getDividends() {
        return this.dividends;
    }

    public final Number getCoupons() {
        return this.coupons;
    }

    public final List<Fee> getFees() {
        return this.fees;
    }

    public final Number getTaxes() {
        return this.taxes;
    }

    /* compiled from: PortfolioMarketValueBreakdownEntity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioMarketValueBreakdownEntity$Fee;", "", "type", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "<init>", "(Ljava/lang/String;Ljava/lang/Number;)V", "getType", "()Ljava/lang/String;", "getAmount", "()Ljava/lang/Number;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Fee {
        private final Number amount;
        private final String type;

        public static /* synthetic */ Fee copy$default(Fee fee, String str, Number number, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fee.type;
            }
            if ((i & 2) != 0) {
                number = fee.amount;
            }
            return fee.copy(str, number);
        }

        /* renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* renamed from: component2, reason: from getter */
        public final Number getAmount() {
            return this.amount;
        }

        public final Fee copy(String type, Number amount) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(amount, "amount");
            return new Fee(type, amount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Fee)) {
                return false;
            }
            Fee fee = (Fee) other;
            return Intrinsics.areEqual(this.type, fee.type) && Intrinsics.areEqual(this.amount, fee.amount);
        }

        public int hashCode() {
            return (this.type.hashCode() * 31) + this.amount.hashCode();
        }

        public String toString() {
            return "Fee(type=" + this.type + ", amount=" + this.amount + ")";
        }

        public Fee(String type, Number amount) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(amount, "amount");
            this.type = type;
            this.amount = amount;
        }

        public final Number getAmount() {
            return this.amount;
        }

        public final String getType() {
            return this.type;
        }
    }
}
