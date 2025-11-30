package com.moneyfarm.domain.entities.trading;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTradingRulesEntity.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001dB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity;", "", "currency", "", "tradableCash", "Ljava/math/BigDecimal;", "unsettledCash", "amountRule", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule;", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule;)V", "getCurrency", "()Ljava/lang/String;", "getTradableCash", "()Ljava/math/BigDecimal;", "getUnsettledCash", "getAmountRule", "()Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "AmountRule", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class InstrumentTradingRulesEntity {
    private final AmountRule amountRule;
    private final String currency;
    private final BigDecimal tradableCash;
    private final BigDecimal unsettledCash;

    public static /* synthetic */ InstrumentTradingRulesEntity copy$default(InstrumentTradingRulesEntity instrumentTradingRulesEntity, String str, BigDecimal bigDecimal, BigDecimal bigDecimal2, AmountRule amountRule, int i, Object obj) {
        if ((i & 1) != 0) {
            str = instrumentTradingRulesEntity.currency;
        }
        if ((i & 2) != 0) {
            bigDecimal = instrumentTradingRulesEntity.tradableCash;
        }
        if ((i & 4) != 0) {
            bigDecimal2 = instrumentTradingRulesEntity.unsettledCash;
        }
        if ((i & 8) != 0) {
            amountRule = instrumentTradingRulesEntity.amountRule;
        }
        return instrumentTradingRulesEntity.copy(str, bigDecimal, bigDecimal2, amountRule);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getTradableCash() {
        return this.tradableCash;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getUnsettledCash() {
        return this.unsettledCash;
    }

    /* renamed from: component4, reason: from getter */
    public final AmountRule getAmountRule() {
        return this.amountRule;
    }

    public final InstrumentTradingRulesEntity copy(String currency, BigDecimal tradableCash, BigDecimal unsettledCash, AmountRule amountRule) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(tradableCash, "tradableCash");
        Intrinsics.checkNotNullParameter(unsettledCash, "unsettledCash");
        Intrinsics.checkNotNullParameter(amountRule, "amountRule");
        return new InstrumentTradingRulesEntity(currency, tradableCash, unsettledCash, amountRule);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentTradingRulesEntity)) {
            return false;
        }
        InstrumentTradingRulesEntity instrumentTradingRulesEntity = (InstrumentTradingRulesEntity) other;
        return Intrinsics.areEqual(this.currency, instrumentTradingRulesEntity.currency) && Intrinsics.areEqual(this.tradableCash, instrumentTradingRulesEntity.tradableCash) && Intrinsics.areEqual(this.unsettledCash, instrumentTradingRulesEntity.unsettledCash) && Intrinsics.areEqual(this.amountRule, instrumentTradingRulesEntity.amountRule);
    }

    public int hashCode() {
        return (((((this.currency.hashCode() * 31) + this.tradableCash.hashCode()) * 31) + this.unsettledCash.hashCode()) * 31) + this.amountRule.hashCode();
    }

    public String toString() {
        return "InstrumentTradingRulesEntity(currency=" + this.currency + ", tradableCash=" + this.tradableCash + ", unsettledCash=" + this.unsettledCash + ", amountRule=" + this.amountRule + ")";
    }

    public InstrumentTradingRulesEntity(String currency, BigDecimal tradableCash, BigDecimal unsettledCash, AmountRule amountRule) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(tradableCash, "tradableCash");
        Intrinsics.checkNotNullParameter(unsettledCash, "unsettledCash");
        Intrinsics.checkNotNullParameter(amountRule, "amountRule");
        this.currency = currency;
        this.tradableCash = tradableCash;
        this.unsettledCash = unsettledCash;
        this.amountRule = amountRule;
    }

    public final AmountRule getAmountRule() {
        return this.amountRule;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final BigDecimal getTradableCash() {
        return this.tradableCash;
    }

    public final BigDecimal getUnsettledCash() {
        return this.unsettledCash;
    }

    /* compiled from: InstrumentTradingRulesEntity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002./BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jp\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0006HÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u00060"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule;", "", "minimum", "Ljava/math/BigDecimal;", "maximum", "fractionalPrecision", "", "volatilityReserve", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule$VolatilityReserve;", "costsBreakdown", "", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule$FeeBreakdownList;", "availableCashToInvest", "maximumAllowedInvestment", "maximumSuitableInvestment", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Integer;Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule$VolatilityReserve;Ljava/util/List;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getMinimum", "()Ljava/math/BigDecimal;", "getMaximum", "getFractionalPrecision", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVolatilityReserve", "()Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule$VolatilityReserve;", "getCostsBreakdown", "()Ljava/util/List;", "getAvailableCashToInvest", "getMaximumAllowedInvestment", "getMaximumSuitableInvestment", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Integer;Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule$VolatilityReserve;Ljava/util/List;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "FeeBreakdownList", "VolatilityReserve", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class AmountRule {
        private final BigDecimal availableCashToInvest;
        private final List<FeeBreakdownList> costsBreakdown;
        private final Integer fractionalPrecision;
        private final BigDecimal maximum;
        private final BigDecimal maximumAllowedInvestment;
        private final BigDecimal maximumSuitableInvestment;
        private final BigDecimal minimum;
        private final VolatilityReserve volatilityReserve;

        public static /* synthetic */ AmountRule copy$default(AmountRule amountRule, BigDecimal bigDecimal, BigDecimal bigDecimal2, Integer num, VolatilityReserve volatilityReserve, List list, BigDecimal bigDecimal3, BigDecimal bigDecimal4, BigDecimal bigDecimal5, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = amountRule.minimum;
            }
            if ((i & 2) != 0) {
                bigDecimal2 = amountRule.maximum;
            }
            if ((i & 4) != 0) {
                num = amountRule.fractionalPrecision;
            }
            if ((i & 8) != 0) {
                volatilityReserve = amountRule.volatilityReserve;
            }
            if ((i & 16) != 0) {
                list = amountRule.costsBreakdown;
            }
            if ((i & 32) != 0) {
                bigDecimal3 = amountRule.availableCashToInvest;
            }
            if ((i & 64) != 0) {
                bigDecimal4 = amountRule.maximumAllowedInvestment;
            }
            if ((i & 128) != 0) {
                bigDecimal5 = amountRule.maximumSuitableInvestment;
            }
            BigDecimal bigDecimal6 = bigDecimal4;
            BigDecimal bigDecimal7 = bigDecimal5;
            List list2 = list;
            BigDecimal bigDecimal8 = bigDecimal3;
            return amountRule.copy(bigDecimal, bigDecimal2, num, volatilityReserve, list2, bigDecimal8, bigDecimal6, bigDecimal7);
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getMinimum() {
            return this.minimum;
        }

        /* renamed from: component2, reason: from getter */
        public final BigDecimal getMaximum() {
            return this.maximum;
        }

        /* renamed from: component3, reason: from getter */
        public final Integer getFractionalPrecision() {
            return this.fractionalPrecision;
        }

        /* renamed from: component4, reason: from getter */
        public final VolatilityReserve getVolatilityReserve() {
            return this.volatilityReserve;
        }

        public final List<FeeBreakdownList> component5() {
            return this.costsBreakdown;
        }

        /* renamed from: component6, reason: from getter */
        public final BigDecimal getAvailableCashToInvest() {
            return this.availableCashToInvest;
        }

        /* renamed from: component7, reason: from getter */
        public final BigDecimal getMaximumAllowedInvestment() {
            return this.maximumAllowedInvestment;
        }

        /* renamed from: component8, reason: from getter */
        public final BigDecimal getMaximumSuitableInvestment() {
            return this.maximumSuitableInvestment;
        }

        public final AmountRule copy(BigDecimal minimum, BigDecimal maximum, Integer fractionalPrecision, VolatilityReserve volatilityReserve, List<FeeBreakdownList> costsBreakdown, BigDecimal availableCashToInvest, BigDecimal maximumAllowedInvestment, BigDecimal maximumSuitableInvestment) {
            Intrinsics.checkNotNullParameter(minimum, "minimum");
            Intrinsics.checkNotNullParameter(maximum, "maximum");
            return new AmountRule(minimum, maximum, fractionalPrecision, volatilityReserve, costsBreakdown, availableCashToInvest, maximumAllowedInvestment, maximumSuitableInvestment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AmountRule)) {
                return false;
            }
            AmountRule amountRule = (AmountRule) other;
            return Intrinsics.areEqual(this.minimum, amountRule.minimum) && Intrinsics.areEqual(this.maximum, amountRule.maximum) && Intrinsics.areEqual(this.fractionalPrecision, amountRule.fractionalPrecision) && Intrinsics.areEqual(this.volatilityReserve, amountRule.volatilityReserve) && Intrinsics.areEqual(this.costsBreakdown, amountRule.costsBreakdown) && Intrinsics.areEqual(this.availableCashToInvest, amountRule.availableCashToInvest) && Intrinsics.areEqual(this.maximumAllowedInvestment, amountRule.maximumAllowedInvestment) && Intrinsics.areEqual(this.maximumSuitableInvestment, amountRule.maximumSuitableInvestment);
        }

        public int hashCode() {
            int hashCode = ((this.minimum.hashCode() * 31) + this.maximum.hashCode()) * 31;
            Integer num = this.fractionalPrecision;
            int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
            VolatilityReserve volatilityReserve = this.volatilityReserve;
            int hashCode3 = (hashCode2 + (volatilityReserve == null ? 0 : volatilityReserve.hashCode())) * 31;
            List<FeeBreakdownList> list = this.costsBreakdown;
            int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            BigDecimal bigDecimal = this.availableCashToInvest;
            int hashCode5 = (hashCode4 + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31;
            BigDecimal bigDecimal2 = this.maximumAllowedInvestment;
            int hashCode6 = (hashCode5 + (bigDecimal2 == null ? 0 : bigDecimal2.hashCode())) * 31;
            BigDecimal bigDecimal3 = this.maximumSuitableInvestment;
            return hashCode6 + (bigDecimal3 != null ? bigDecimal3.hashCode() : 0);
        }

        public String toString() {
            return "AmountRule(minimum=" + this.minimum + ", maximum=" + this.maximum + ", fractionalPrecision=" + this.fractionalPrecision + ", volatilityReserve=" + this.volatilityReserve + ", costsBreakdown=" + this.costsBreakdown + ", availableCashToInvest=" + this.availableCashToInvest + ", maximumAllowedInvestment=" + this.maximumAllowedInvestment + ", maximumSuitableInvestment=" + this.maximumSuitableInvestment + ")";
        }

        public AmountRule(BigDecimal minimum, BigDecimal maximum, Integer num, VolatilityReserve volatilityReserve, List<FeeBreakdownList> list, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3) {
            Intrinsics.checkNotNullParameter(minimum, "minimum");
            Intrinsics.checkNotNullParameter(maximum, "maximum");
            this.minimum = minimum;
            this.maximum = maximum;
            this.fractionalPrecision = num;
            this.volatilityReserve = volatilityReserve;
            this.costsBreakdown = list;
            this.availableCashToInvest = bigDecimal;
            this.maximumAllowedInvestment = bigDecimal2;
            this.maximumSuitableInvestment = bigDecimal3;
        }

        public final BigDecimal getMinimum() {
            return this.minimum;
        }

        public final BigDecimal getMaximum() {
            return this.maximum;
        }

        public final Integer getFractionalPrecision() {
            return this.fractionalPrecision;
        }

        public final VolatilityReserve getVolatilityReserve() {
            return this.volatilityReserve;
        }

        public final List<FeeBreakdownList> getCostsBreakdown() {
            return this.costsBreakdown;
        }

        public final BigDecimal getAvailableCashToInvest() {
            return this.availableCashToInvest;
        }

        public final BigDecimal getMaximumAllowedInvestment() {
            return this.maximumAllowedInvestment;
        }

        public final BigDecimal getMaximumSuitableInvestment() {
            return this.maximumSuitableInvestment;
        }

        /* compiled from: InstrumentTradingRulesEntity.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule$FeeBreakdownList;", "", "type", "Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity;", "maximumAmount", "Ljava/math/BigDecimal;", "<init>", "(Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity;Ljava/math/BigDecimal;)V", "getType", "()Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity;", "getMaximumAmount", "()Ljava/math/BigDecimal;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class FeeBreakdownList {
            private final BigDecimal maximumAmount;
            private final MarketFeeTypeEntity type;

            public static /* synthetic */ FeeBreakdownList copy$default(FeeBreakdownList feeBreakdownList, MarketFeeTypeEntity marketFeeTypeEntity, BigDecimal bigDecimal, int i, Object obj) {
                if ((i & 1) != 0) {
                    marketFeeTypeEntity = feeBreakdownList.type;
                }
                if ((i & 2) != 0) {
                    bigDecimal = feeBreakdownList.maximumAmount;
                }
                return feeBreakdownList.copy(marketFeeTypeEntity, bigDecimal);
            }

            /* renamed from: component1, reason: from getter */
            public final MarketFeeTypeEntity getType() {
                return this.type;
            }

            /* renamed from: component2, reason: from getter */
            public final BigDecimal getMaximumAmount() {
                return this.maximumAmount;
            }

            public final FeeBreakdownList copy(MarketFeeTypeEntity type, BigDecimal maximumAmount) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(maximumAmount, "maximumAmount");
                return new FeeBreakdownList(type, maximumAmount);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FeeBreakdownList)) {
                    return false;
                }
                FeeBreakdownList feeBreakdownList = (FeeBreakdownList) other;
                return this.type == feeBreakdownList.type && Intrinsics.areEqual(this.maximumAmount, feeBreakdownList.maximumAmount);
            }

            public int hashCode() {
                return (this.type.hashCode() * 31) + this.maximumAmount.hashCode();
            }

            public String toString() {
                return "FeeBreakdownList(type=" + this.type + ", maximumAmount=" + this.maximumAmount + ")";
            }

            public FeeBreakdownList(MarketFeeTypeEntity type, BigDecimal maximumAmount) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(maximumAmount, "maximumAmount");
                this.type = type;
                this.maximumAmount = maximumAmount;
            }

            public final BigDecimal getMaximumAmount() {
                return this.maximumAmount;
            }

            public final MarketFeeTypeEntity getType() {
                return this.type;
            }
        }

        /* compiled from: InstrumentTradingRulesEntity.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule$VolatilityReserve;", "Landroid/os/Parcelable;", "adjustmentPercentage", "Ljava/math/BigDecimal;", "maximumAmount", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getAdjustmentPercentage", "()Ljava/math/BigDecimal;", "getMaximumAmount", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class VolatilityReserve implements Parcelable {
            public static final Parcelable.Creator<VolatilityReserve> CREATOR = new Creator();
            private final BigDecimal adjustmentPercentage;
            private final BigDecimal maximumAmount;

            /* compiled from: InstrumentTradingRulesEntity.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Creator implements Parcelable.Creator<VolatilityReserve> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final VolatilityReserve createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new VolatilityReserve((BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final VolatilityReserve[] newArray(int i) {
                    return new VolatilityReserve[i];
                }
            }

            public static /* synthetic */ VolatilityReserve copy$default(VolatilityReserve volatilityReserve, BigDecimal bigDecimal, BigDecimal bigDecimal2, int i, Object obj) {
                if ((i & 1) != 0) {
                    bigDecimal = volatilityReserve.adjustmentPercentage;
                }
                if ((i & 2) != 0) {
                    bigDecimal2 = volatilityReserve.maximumAmount;
                }
                return volatilityReserve.copy(bigDecimal, bigDecimal2);
            }

            /* renamed from: component1, reason: from getter */
            public final BigDecimal getAdjustmentPercentage() {
                return this.adjustmentPercentage;
            }

            /* renamed from: component2, reason: from getter */
            public final BigDecimal getMaximumAmount() {
                return this.maximumAmount;
            }

            public final VolatilityReserve copy(BigDecimal adjustmentPercentage, BigDecimal maximumAmount) {
                Intrinsics.checkNotNullParameter(adjustmentPercentage, "adjustmentPercentage");
                return new VolatilityReserve(adjustmentPercentage, maximumAmount);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof VolatilityReserve)) {
                    return false;
                }
                VolatilityReserve volatilityReserve = (VolatilityReserve) other;
                return Intrinsics.areEqual(this.adjustmentPercentage, volatilityReserve.adjustmentPercentage) && Intrinsics.areEqual(this.maximumAmount, volatilityReserve.maximumAmount);
            }

            public int hashCode() {
                int hashCode = this.adjustmentPercentage.hashCode() * 31;
                BigDecimal bigDecimal = this.maximumAmount;
                return hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode());
            }

            public String toString() {
                return "VolatilityReserve(adjustmentPercentage=" + this.adjustmentPercentage + ", maximumAmount=" + this.maximumAmount + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeSerializable(this.adjustmentPercentage);
                dest.writeSerializable(this.maximumAmount);
            }

            public VolatilityReserve(BigDecimal adjustmentPercentage, BigDecimal bigDecimal) {
                Intrinsics.checkNotNullParameter(adjustmentPercentage, "adjustmentPercentage");
                this.adjustmentPercentage = adjustmentPercentage;
                this.maximumAmount = bigDecimal;
            }

            public final BigDecimal getAdjustmentPercentage() {
                return this.adjustmentPercentage;
            }

            public final BigDecimal getMaximumAmount() {
                return this.maximumAmount;
            }
        }
    }
}
