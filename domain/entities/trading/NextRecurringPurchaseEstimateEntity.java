package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.TradingFeesEntity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NextRecurringPurchaseEstimateEntity.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u000223BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÂ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\rHÆ\u0003JW\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u000201HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\u001d\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00064"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity;", "", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "currentPrice", "Ljava/math/BigDecimal;", "estimatedQuantity", "marketFees", "Lcom/moneyfarm/domain/entities/trading/MarketFeesEntity;", "tradingFees", "Lcom/moneyfarm/domain/entities/portfolioInstrument/TradingFeesEntity;", "volatilityReserveAdjustmentPercentage", "problem", "Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity$Problem;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/trading/MarketFeesEntity;Lcom/moneyfarm/domain/entities/portfolioInstrument/TradingFeesEntity;Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity$Problem;)V", "getAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getCurrentPrice", "()Ljava/math/BigDecimal;", "getEstimatedQuantity", "getMarketFees", "()Lcom/moneyfarm/domain/entities/trading/MarketFeesEntity;", "getTradingFees", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/TradingFeesEntity;", "getProblem", "()Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity$Problem;", "estimatedAmount", "getEstimatedAmount", "estimatedTotal", "getEstimatedTotal", "estimatedVolatilityReserve", "Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity$VolatilityReserve;", "getEstimatedVolatilityReserve", "()Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity$VolatilityReserve;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Problem", "VolatilityReserve", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class NextRecurringPurchaseEstimateEntity {
    private final AssetTypeEntity assetType;
    private final BigDecimal currentPrice;
    private final BigDecimal estimatedAmount;
    private final BigDecimal estimatedQuantity;
    private final BigDecimal estimatedTotal;
    private final VolatilityReserve estimatedVolatilityReserve;
    private final MarketFeesEntity marketFees;
    private final Problem problem;
    private final TradingFeesEntity tradingFees;
    private final BigDecimal volatilityReserveAdjustmentPercentage;

    /* renamed from: component6, reason: from getter */
    private final BigDecimal getVolatilityReserveAdjustmentPercentage() {
        return this.volatilityReserveAdjustmentPercentage;
    }

    public static /* synthetic */ NextRecurringPurchaseEstimateEntity copy$default(NextRecurringPurchaseEstimateEntity nextRecurringPurchaseEstimateEntity, AssetTypeEntity assetTypeEntity, BigDecimal bigDecimal, BigDecimal bigDecimal2, MarketFeesEntity marketFeesEntity, TradingFeesEntity tradingFeesEntity, BigDecimal bigDecimal3, Problem problem, int i, Object obj) {
        if ((i & 1) != 0) {
            assetTypeEntity = nextRecurringPurchaseEstimateEntity.assetType;
        }
        if ((i & 2) != 0) {
            bigDecimal = nextRecurringPurchaseEstimateEntity.currentPrice;
        }
        if ((i & 4) != 0) {
            bigDecimal2 = nextRecurringPurchaseEstimateEntity.estimatedQuantity;
        }
        if ((i & 8) != 0) {
            marketFeesEntity = nextRecurringPurchaseEstimateEntity.marketFees;
        }
        if ((i & 16) != 0) {
            tradingFeesEntity = nextRecurringPurchaseEstimateEntity.tradingFees;
        }
        if ((i & 32) != 0) {
            bigDecimal3 = nextRecurringPurchaseEstimateEntity.volatilityReserveAdjustmentPercentage;
        }
        if ((i & 64) != 0) {
            problem = nextRecurringPurchaseEstimateEntity.problem;
        }
        BigDecimal bigDecimal4 = bigDecimal3;
        Problem problem2 = problem;
        TradingFeesEntity tradingFeesEntity2 = tradingFeesEntity;
        BigDecimal bigDecimal5 = bigDecimal2;
        return nextRecurringPurchaseEstimateEntity.copy(assetTypeEntity, bigDecimal, bigDecimal5, marketFeesEntity, tradingFeesEntity2, bigDecimal4, problem2);
    }

    /* renamed from: component1, reason: from getter */
    public final AssetTypeEntity getAssetType() {
        return this.assetType;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getCurrentPrice() {
        return this.currentPrice;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getEstimatedQuantity() {
        return this.estimatedQuantity;
    }

    /* renamed from: component4, reason: from getter */
    public final MarketFeesEntity getMarketFees() {
        return this.marketFees;
    }

    /* renamed from: component5, reason: from getter */
    public final TradingFeesEntity getTradingFees() {
        return this.tradingFees;
    }

    /* renamed from: component7, reason: from getter */
    public final Problem getProblem() {
        return this.problem;
    }

    public final NextRecurringPurchaseEstimateEntity copy(AssetTypeEntity assetType, BigDecimal currentPrice, BigDecimal estimatedQuantity, MarketFeesEntity marketFees, TradingFeesEntity tradingFees, BigDecimal volatilityReserveAdjustmentPercentage, Problem problem) {
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(currentPrice, "currentPrice");
        Intrinsics.checkNotNullParameter(estimatedQuantity, "estimatedQuantity");
        return new NextRecurringPurchaseEstimateEntity(assetType, currentPrice, estimatedQuantity, marketFees, tradingFees, volatilityReserveAdjustmentPercentage, problem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NextRecurringPurchaseEstimateEntity)) {
            return false;
        }
        NextRecurringPurchaseEstimateEntity nextRecurringPurchaseEstimateEntity = (NextRecurringPurchaseEstimateEntity) other;
        return this.assetType == nextRecurringPurchaseEstimateEntity.assetType && Intrinsics.areEqual(this.currentPrice, nextRecurringPurchaseEstimateEntity.currentPrice) && Intrinsics.areEqual(this.estimatedQuantity, nextRecurringPurchaseEstimateEntity.estimatedQuantity) && Intrinsics.areEqual(this.marketFees, nextRecurringPurchaseEstimateEntity.marketFees) && Intrinsics.areEqual(this.tradingFees, nextRecurringPurchaseEstimateEntity.tradingFees) && Intrinsics.areEqual(this.volatilityReserveAdjustmentPercentage, nextRecurringPurchaseEstimateEntity.volatilityReserveAdjustmentPercentage) && this.problem == nextRecurringPurchaseEstimateEntity.problem;
    }

    public int hashCode() {
        int hashCode = ((((this.assetType.hashCode() * 31) + this.currentPrice.hashCode()) * 31) + this.estimatedQuantity.hashCode()) * 31;
        MarketFeesEntity marketFeesEntity = this.marketFees;
        int hashCode2 = (hashCode + (marketFeesEntity == null ? 0 : marketFeesEntity.hashCode())) * 31;
        TradingFeesEntity tradingFeesEntity = this.tradingFees;
        int hashCode3 = (hashCode2 + (tradingFeesEntity == null ? 0 : tradingFeesEntity.hashCode())) * 31;
        BigDecimal bigDecimal = this.volatilityReserveAdjustmentPercentage;
        int hashCode4 = (hashCode3 + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31;
        Problem problem = this.problem;
        return hashCode4 + (problem != null ? problem.hashCode() : 0);
    }

    public String toString() {
        return "NextRecurringPurchaseEstimateEntity(assetType=" + this.assetType + ", currentPrice=" + this.currentPrice + ", estimatedQuantity=" + this.estimatedQuantity + ", marketFees=" + this.marketFees + ", tradingFees=" + this.tradingFees + ", volatilityReserveAdjustmentPercentage=" + this.volatilityReserveAdjustmentPercentage + ", problem=" + this.problem + ")";
    }

    public NextRecurringPurchaseEstimateEntity(AssetTypeEntity assetType, BigDecimal currentPrice, BigDecimal estimatedQuantity, MarketFeesEntity marketFeesEntity, TradingFeesEntity tradingFeesEntity, BigDecimal bigDecimal, Problem problem) {
        BigDecimal ZERO;
        BigDecimal amount;
        List<MarketFeeEntity> items;
        VolatilityReserve volatilityReserve;
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(currentPrice, "currentPrice");
        Intrinsics.checkNotNullParameter(estimatedQuantity, "estimatedQuantity");
        this.assetType = assetType;
        this.currentPrice = currentPrice;
        this.estimatedQuantity = estimatedQuantity;
        this.marketFees = marketFeesEntity;
        this.tradingFees = tradingFeesEntity;
        this.volatilityReserveAdjustmentPercentage = bigDecimal;
        this.problem = problem;
        BigDecimal multiply = currentPrice.multiply(estimatedQuantity);
        Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
        this.estimatedAmount = multiply;
        if (problem != null) {
            ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        } else {
            double d = 0.0d;
            if (marketFeesEntity != null && (items = marketFeesEntity.getItems()) != null) {
                Iterator<T> it = items.iterator();
                while (it.hasNext()) {
                    d += ((MarketFeeEntity) it.next()).getAmount();
                }
            }
            TradingFeesEntity tradingFeesEntity2 = this.tradingFees;
            if (tradingFeesEntity2 != null && (amount = tradingFeesEntity2.getAmount()) != null) {
                d += amount.doubleValue();
            }
            ZERO = this.estimatedAmount.add(new BigDecimal(String.valueOf(d)));
            Intrinsics.checkNotNullExpressionValue(ZERO, "add(...)");
        }
        this.estimatedTotal = ZERO;
        BigDecimal bigDecimal2 = this.volatilityReserveAdjustmentPercentage;
        if (bigDecimal2 != null) {
            BigDecimal multiply2 = this.estimatedAmount.multiply(bigDecimal2);
            Intrinsics.checkNotNullExpressionValue(multiply2, "multiply(...)");
            volatilityReserve = new VolatilityReserve(bigDecimal2, multiply2);
        } else {
            volatilityReserve = null;
        }
        this.estimatedVolatilityReserve = volatilityReserve;
    }

    public final AssetTypeEntity getAssetType() {
        return this.assetType;
    }

    public final BigDecimal getCurrentPrice() {
        return this.currentPrice;
    }

    public final BigDecimal getEstimatedQuantity() {
        return this.estimatedQuantity;
    }

    public final MarketFeesEntity getMarketFees() {
        return this.marketFees;
    }

    public final TradingFeesEntity getTradingFees() {
        return this.tradingFees;
    }

    public final Problem getProblem() {
        return this.problem;
    }

    public final BigDecimal getEstimatedAmount() {
        return this.estimatedAmount;
    }

    public final BigDecimal getEstimatedTotal() {
        return this.estimatedTotal;
    }

    public final VolatilityReserve getEstimatedVolatilityReserve() {
        return this.estimatedVolatilityReserve;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: NextRecurringPurchaseEstimateEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity$Problem;", "", "<init>", "(Ljava/lang/String;I)V", "InsufficientAmount", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Problem {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Problem[] $VALUES;
        public static final Problem InsufficientAmount = new Problem("InsufficientAmount", 0);

        private static final /* synthetic */ Problem[] $values() {
            return new Problem[]{InsufficientAmount};
        }

        public static EnumEntries<Problem> getEntries() {
            return $ENTRIES;
        }

        public static Problem valueOf(String str) {
            return (Problem) Enum.valueOf(Problem.class, str);
        }

        public static Problem[] values() {
            return (Problem[]) $VALUES.clone();
        }

        static {
            Problem[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Problem(String str, int i) {
        }
    }

    /* compiled from: NextRecurringPurchaseEstimateEntity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity$VolatilityReserve;", "", "percentage", "Ljava/math/BigDecimal;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getPercentage", "()Ljava/math/BigDecimal;", "getAmount", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class VolatilityReserve {
        private final BigDecimal amount;
        private final BigDecimal percentage;

        public static /* synthetic */ VolatilityReserve copy$default(VolatilityReserve volatilityReserve, BigDecimal bigDecimal, BigDecimal bigDecimal2, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = volatilityReserve.percentage;
            }
            if ((i & 2) != 0) {
                bigDecimal2 = volatilityReserve.amount;
            }
            return volatilityReserve.copy(bigDecimal, bigDecimal2);
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getPercentage() {
            return this.percentage;
        }

        /* renamed from: component2, reason: from getter */
        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final VolatilityReserve copy(BigDecimal percentage, BigDecimal amount) {
            Intrinsics.checkNotNullParameter(percentage, "percentage");
            Intrinsics.checkNotNullParameter(amount, "amount");
            return new VolatilityReserve(percentage, amount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VolatilityReserve)) {
                return false;
            }
            VolatilityReserve volatilityReserve = (VolatilityReserve) other;
            return Intrinsics.areEqual(this.percentage, volatilityReserve.percentage) && Intrinsics.areEqual(this.amount, volatilityReserve.amount);
        }

        public int hashCode() {
            return (this.percentage.hashCode() * 31) + this.amount.hashCode();
        }

        public String toString() {
            return "VolatilityReserve(percentage=" + this.percentage + ", amount=" + this.amount + ")";
        }

        public VolatilityReserve(BigDecimal percentage, BigDecimal amount) {
            Intrinsics.checkNotNullParameter(percentage, "percentage");
            Intrinsics.checkNotNullParameter(amount, "amount");
            this.percentage = percentage;
            this.amount = amount;
        }

        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final BigDecimal getPercentage() {
            return this.percentage;
        }
    }
}
