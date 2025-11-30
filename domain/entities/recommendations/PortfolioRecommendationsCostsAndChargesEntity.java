package com.moneyfarm.domain.entities.recommendations;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.Currency;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioRecommendationsCostsAndChargesEntity.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity;", "", "currency", "Lcom/moneyfarm/domain/entities/portfolio/Currency;", "costsAndCharges", "", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity$Item;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolio/Currency;Ljava/util/List;)V", "getCurrency", "()Lcom/moneyfarm/domain/entities/portfolio/Currency;", "getCostsAndCharges", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Item", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PortfolioRecommendationsCostsAndChargesEntity {
    private final List<Item> costsAndCharges;
    private final Currency currency;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PortfolioRecommendationsCostsAndChargesEntity copy$default(PortfolioRecommendationsCostsAndChargesEntity portfolioRecommendationsCostsAndChargesEntity, Currency currency, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            currency = portfolioRecommendationsCostsAndChargesEntity.currency;
        }
        if ((i & 2) != 0) {
            list = portfolioRecommendationsCostsAndChargesEntity.costsAndCharges;
        }
        return portfolioRecommendationsCostsAndChargesEntity.copy(currency, list);
    }

    /* renamed from: component1, reason: from getter */
    public final Currency getCurrency() {
        return this.currency;
    }

    public final List<Item> component2() {
        return this.costsAndCharges;
    }

    public final PortfolioRecommendationsCostsAndChargesEntity copy(Currency currency, List<Item> costsAndCharges) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(costsAndCharges, "costsAndCharges");
        return new PortfolioRecommendationsCostsAndChargesEntity(currency, costsAndCharges);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioRecommendationsCostsAndChargesEntity)) {
            return false;
        }
        PortfolioRecommendationsCostsAndChargesEntity portfolioRecommendationsCostsAndChargesEntity = (PortfolioRecommendationsCostsAndChargesEntity) other;
        return this.currency == portfolioRecommendationsCostsAndChargesEntity.currency && Intrinsics.areEqual(this.costsAndCharges, portfolioRecommendationsCostsAndChargesEntity.costsAndCharges);
    }

    public int hashCode() {
        return (this.currency.hashCode() * 31) + this.costsAndCharges.hashCode();
    }

    public String toString() {
        return "PortfolioRecommendationsCostsAndChargesEntity(currency=" + this.currency + ", costsAndCharges=" + this.costsAndCharges + ")";
    }

    public PortfolioRecommendationsCostsAndChargesEntity(Currency currency, List<Item> costsAndCharges) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(costsAndCharges, "costsAndCharges");
        this.currency = currency;
        this.costsAndCharges = costsAndCharges;
    }

    public final List<Item> getCostsAndCharges() {
        return this.costsAndCharges;
    }

    public final Currency getCurrency() {
        return this.currency;
    }

    /* compiled from: PortfolioRecommendationsCostsAndChargesEntity.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002%&B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006'"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity$Item;", "", "modelPortfolioId", "", TypedValues.CycleType.S_WAVE_PERIOD, "category", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity$Item$Category;", "subCategory", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity$Item$SubCategory;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "percentage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity$Item$Category;Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity$Item$SubCategory;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getModelPortfolioId", "()Ljava/lang/String;", "getPeriod", "getCategory", "()Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity$Item$Category;", "getSubCategory", "()Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity$Item$SubCategory;", "getAmount", "()Ljava/math/BigDecimal;", "getPercentage", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Category", "SubCategory", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Item {
        private final BigDecimal amount;
        private final Category category;
        private final String modelPortfolioId;
        private final BigDecimal percentage;
        private final String period;
        private final SubCategory subCategory;

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, Category category, SubCategory subCategory, BigDecimal bigDecimal, BigDecimal bigDecimal2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = item.modelPortfolioId;
            }
            if ((i & 2) != 0) {
                str2 = item.period;
            }
            if ((i & 4) != 0) {
                category = item.category;
            }
            if ((i & 8) != 0) {
                subCategory = item.subCategory;
            }
            if ((i & 16) != 0) {
                bigDecimal = item.amount;
            }
            if ((i & 32) != 0) {
                bigDecimal2 = item.percentage;
            }
            BigDecimal bigDecimal3 = bigDecimal;
            BigDecimal bigDecimal4 = bigDecimal2;
            return item.copy(str, str2, category, subCategory, bigDecimal3, bigDecimal4);
        }

        /* renamed from: component1, reason: from getter */
        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPeriod() {
            return this.period;
        }

        /* renamed from: component3, reason: from getter */
        public final Category getCategory() {
            return this.category;
        }

        /* renamed from: component4, reason: from getter */
        public final SubCategory getSubCategory() {
            return this.subCategory;
        }

        /* renamed from: component5, reason: from getter */
        public final BigDecimal getAmount() {
            return this.amount;
        }

        /* renamed from: component6, reason: from getter */
        public final BigDecimal getPercentage() {
            return this.percentage;
        }

        public final Item copy(String modelPortfolioId, String period, Category category, SubCategory subCategory, BigDecimal amount, BigDecimal percentage) {
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            Intrinsics.checkNotNullParameter(period, "period");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(subCategory, "subCategory");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(percentage, "percentage");
            return new Item(modelPortfolioId, period, category, subCategory, amount, percentage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.modelPortfolioId, item.modelPortfolioId) && Intrinsics.areEqual(this.period, item.period) && this.category == item.category && this.subCategory == item.subCategory && Intrinsics.areEqual(this.amount, item.amount) && Intrinsics.areEqual(this.percentage, item.percentage);
        }

        public int hashCode() {
            return (((((((((this.modelPortfolioId.hashCode() * 31) + this.period.hashCode()) * 31) + this.category.hashCode()) * 31) + this.subCategory.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.percentage.hashCode();
        }

        public String toString() {
            return "Item(modelPortfolioId=" + this.modelPortfolioId + ", period=" + this.period + ", category=" + this.category + ", subCategory=" + this.subCategory + ", amount=" + this.amount + ", percentage=" + this.percentage + ")";
        }

        public Item(String modelPortfolioId, String period, Category category, SubCategory subCategory, BigDecimal amount, BigDecimal percentage) {
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            Intrinsics.checkNotNullParameter(period, "period");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(subCategory, "subCategory");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(percentage, "percentage");
            this.modelPortfolioId = modelPortfolioId;
            this.period = period;
            this.category = category;
            this.subCategory = subCategory;
            this.amount = amount;
            this.percentage = percentage;
        }

        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final Category getCategory() {
            return this.category;
        }

        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        public final BigDecimal getPercentage() {
            return this.percentage;
        }

        public final String getPeriod() {
            return this.period;
        }

        public final SubCategory getSubCategory() {
            return this.subCategory;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: PortfolioRecommendationsCostsAndChargesEntity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity$Item$Category;", "", "<init>", "(Ljava/lang/String;I)V", "Service", "Product", "Undefined", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Category {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Category[] $VALUES;
            public static final Category Service = new Category("Service", 0);
            public static final Category Product = new Category("Product", 1);
            public static final Category Undefined = new Category("Undefined", 2);

            private static final /* synthetic */ Category[] $values() {
                return new Category[]{Service, Product, Undefined};
            }

            public static EnumEntries<Category> getEntries() {
                return $ENTRIES;
            }

            public static Category valueOf(String str) {
                return (Category) Enum.valueOf(Category.class, str);
            }

            public static Category[] values() {
                return (Category[]) $VALUES.clone();
            }

            static {
                Category[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private Category(String str, int i) {
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: PortfolioRecommendationsCostsAndChargesEntity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity$Item$SubCategory;", "", "<init>", "(Ljava/lang/String;I)V", "GlobalCustody", "OngoingCharge", "TransactionCost", "WealthPlatform", "Undefined", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class SubCategory {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ SubCategory[] $VALUES;
            public static final SubCategory GlobalCustody = new SubCategory("GlobalCustody", 0);
            public static final SubCategory OngoingCharge = new SubCategory("OngoingCharge", 1);
            public static final SubCategory TransactionCost = new SubCategory("TransactionCost", 2);
            public static final SubCategory WealthPlatform = new SubCategory("WealthPlatform", 3);
            public static final SubCategory Undefined = new SubCategory("Undefined", 4);

            private static final /* synthetic */ SubCategory[] $values() {
                return new SubCategory[]{GlobalCustody, OngoingCharge, TransactionCost, WealthPlatform, Undefined};
            }

            public static EnumEntries<SubCategory> getEntries() {
                return $ENTRIES;
            }

            public static SubCategory valueOf(String str) {
                return (SubCategory) Enum.valueOf(SubCategory.class, str);
            }

            public static SubCategory[] values() {
                return (SubCategory[]) $VALUES.clone();
            }

            static {
                SubCategory[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private SubCategory(String str, int i) {
            }
        }
    }
}
