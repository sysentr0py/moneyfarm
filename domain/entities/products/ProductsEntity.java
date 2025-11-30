package com.moneyfarm.domain.entities.products;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import io.sentry.protocol.Request;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductsEntity.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/domain/entities/products/ProductsEntity;", "", ECommerceParamNames.PRODUCTS, "", "Lcom/moneyfarm/domain/entities/products/ProductsEntity$Product;", "investmentStrategies", "", "Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", "<init>", "(Ljava/util/List;Ljava/util/Set;)V", "getProducts", "()Ljava/util/List;", "getInvestmentStrategies", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Product", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class ProductsEntity {
    private final Set<InvestmentStrategyEntity> investmentStrategies;
    private final List<Product> products;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductsEntity copy$default(ProductsEntity productsEntity, List list, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            list = productsEntity.products;
        }
        if ((i & 2) != 0) {
            set = productsEntity.investmentStrategies;
        }
        return productsEntity.copy(list, set);
    }

    public final List<Product> component1() {
        return this.products;
    }

    public final Set<InvestmentStrategyEntity> component2() {
        return this.investmentStrategies;
    }

    public final ProductsEntity copy(List<Product> products, Set<? extends InvestmentStrategyEntity> investmentStrategies) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(investmentStrategies, "investmentStrategies");
        return new ProductsEntity(products, investmentStrategies);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductsEntity)) {
            return false;
        }
        ProductsEntity productsEntity = (ProductsEntity) other;
        return Intrinsics.areEqual(this.products, productsEntity.products) && Intrinsics.areEqual(this.investmentStrategies, productsEntity.investmentStrategies);
    }

    public int hashCode() {
        return (this.products.hashCode() * 31) + this.investmentStrategies.hashCode();
    }

    public String toString() {
        return "ProductsEntity(products=" + this.products + ", investmentStrategies=" + this.investmentStrategies + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProductsEntity(List<Product> products, Set<? extends InvestmentStrategyEntity> investmentStrategies) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(investmentStrategies, "investmentStrategies");
        this.products = products;
        this.investmentStrategies = investmentStrategies;
    }

    public final Set<InvestmentStrategyEntity> getInvestmentStrategies() {
        return this.investmentStrategies;
    }

    public final List<Product> getProducts() {
        return this.products;
    }

    /* compiled from: ProductsEntity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0086\b\u0018\u0000 22\u00020\u0001:\u000223BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\fHÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J\t\u0010,\u001a\u00020\u0010HÆ\u0003Jc\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010.\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\bHÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!¨\u00064"}, d2 = {"Lcom/moneyfarm/domain/entities/products/ProductsEntity$Product;", "", "id", "", "name", "legalEntity", "Lcom/moneyfarm/domain/entities/products/ProductsEntity$Product$LegalEntity;", "minNumberOfPortfolios", "", "maxNumberOfPortfolios", "maxNumberOfAccounts", "investmentStrategy", "Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", "investmentType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "canBeCreated", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/products/ProductsEntity$Product$LegalEntity;IIILcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;Z)V", "getId", "()Ljava/lang/String;", "getName", "getLegalEntity", "()Lcom/moneyfarm/domain/entities/products/ProductsEntity$Product$LegalEntity;", "getMinNumberOfPortfolios", "()I", "getMaxNumberOfPortfolios", "getMaxNumberOfAccounts", "getInvestmentStrategy", "()Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", "getInvestmentType", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "getCanBeCreated", "()Z", "canBeTransferred", "getCanBeTransferred", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "Companion", "LegalEntity", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Product {
        public static final int UNDEFINED_MAX = -1;
        private final boolean canBeCreated;
        private final boolean canBeTransferred;
        private final String id;
        private final InvestmentStrategyEntity investmentStrategy;
        private final PortfolioTypeEntity investmentType;
        private final LegalEntity legalEntity;
        private final int maxNumberOfAccounts;
        private final int maxNumberOfPortfolios;
        private final int minNumberOfPortfolios;
        private final String name;

        public static /* synthetic */ Product copy$default(Product product, String str, String str2, LegalEntity legalEntity, int i, int i2, int i3, InvestmentStrategyEntity investmentStrategyEntity, PortfolioTypeEntity portfolioTypeEntity, boolean z, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = product.id;
            }
            if ((i4 & 2) != 0) {
                str2 = product.name;
            }
            if ((i4 & 4) != 0) {
                legalEntity = product.legalEntity;
            }
            if ((i4 & 8) != 0) {
                i = product.minNumberOfPortfolios;
            }
            if ((i4 & 16) != 0) {
                i2 = product.maxNumberOfPortfolios;
            }
            if ((i4 & 32) != 0) {
                i3 = product.maxNumberOfAccounts;
            }
            if ((i4 & 64) != 0) {
                investmentStrategyEntity = product.investmentStrategy;
            }
            if ((i4 & 128) != 0) {
                portfolioTypeEntity = product.investmentType;
            }
            if ((i4 & 256) != 0) {
                z = product.canBeCreated;
            }
            PortfolioTypeEntity portfolioTypeEntity2 = portfolioTypeEntity;
            boolean z2 = z;
            int i5 = i3;
            InvestmentStrategyEntity investmentStrategyEntity2 = investmentStrategyEntity;
            int i6 = i2;
            LegalEntity legalEntity2 = legalEntity;
            return product.copy(str, str2, legalEntity2, i, i6, i5, investmentStrategyEntity2, portfolioTypeEntity2, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component3, reason: from getter */
        public final LegalEntity getLegalEntity() {
            return this.legalEntity;
        }

        /* renamed from: component4, reason: from getter */
        public final int getMinNumberOfPortfolios() {
            return this.minNumberOfPortfolios;
        }

        /* renamed from: component5, reason: from getter */
        public final int getMaxNumberOfPortfolios() {
            return this.maxNumberOfPortfolios;
        }

        /* renamed from: component6, reason: from getter */
        public final int getMaxNumberOfAccounts() {
            return this.maxNumberOfAccounts;
        }

        /* renamed from: component7, reason: from getter */
        public final InvestmentStrategyEntity getInvestmentStrategy() {
            return this.investmentStrategy;
        }

        /* renamed from: component8, reason: from getter */
        public final PortfolioTypeEntity getInvestmentType() {
            return this.investmentType;
        }

        /* renamed from: component9, reason: from getter */
        public final boolean getCanBeCreated() {
            return this.canBeCreated;
        }

        public final Product copy(String id, String name, LegalEntity legalEntity, int minNumberOfPortfolios, int maxNumberOfPortfolios, int maxNumberOfAccounts, InvestmentStrategyEntity investmentStrategy, PortfolioTypeEntity investmentType, boolean canBeCreated) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(legalEntity, "legalEntity");
            Intrinsics.checkNotNullParameter(investmentStrategy, "investmentStrategy");
            Intrinsics.checkNotNullParameter(investmentType, "investmentType");
            return new Product(id, name, legalEntity, minNumberOfPortfolios, maxNumberOfPortfolios, maxNumberOfAccounts, investmentStrategy, investmentType, canBeCreated);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Product)) {
                return false;
            }
            Product product = (Product) other;
            return Intrinsics.areEqual(this.id, product.id) && Intrinsics.areEqual(this.name, product.name) && this.legalEntity == product.legalEntity && this.minNumberOfPortfolios == product.minNumberOfPortfolios && this.maxNumberOfPortfolios == product.maxNumberOfPortfolios && this.maxNumberOfAccounts == product.maxNumberOfAccounts && this.investmentStrategy == product.investmentStrategy && this.investmentType == product.investmentType && this.canBeCreated == product.canBeCreated;
        }

        public int hashCode() {
            return (((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.legalEntity.hashCode()) * 31) + Integer.hashCode(this.minNumberOfPortfolios)) * 31) + Integer.hashCode(this.maxNumberOfPortfolios)) * 31) + Integer.hashCode(this.maxNumberOfAccounts)) * 31) + this.investmentStrategy.hashCode()) * 31) + this.investmentType.hashCode()) * 31) + Boolean.hashCode(this.canBeCreated);
        }

        public String toString() {
            return "Product(id=" + this.id + ", name=" + this.name + ", legalEntity=" + this.legalEntity + ", minNumberOfPortfolios=" + this.minNumberOfPortfolios + ", maxNumberOfPortfolios=" + this.maxNumberOfPortfolios + ", maxNumberOfAccounts=" + this.maxNumberOfAccounts + ", investmentStrategy=" + this.investmentStrategy + ", investmentType=" + this.investmentType + ", canBeCreated=" + this.canBeCreated + ")";
        }

        public Product(String id, String name, LegalEntity legalEntity, int i, int i2, int i3, InvestmentStrategyEntity investmentStrategy, PortfolioTypeEntity investmentType, boolean z) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(legalEntity, "legalEntity");
            Intrinsics.checkNotNullParameter(investmentStrategy, "investmentStrategy");
            Intrinsics.checkNotNullParameter(investmentType, "investmentType");
            this.id = id;
            this.name = name;
            this.legalEntity = legalEntity;
            this.minNumberOfPortfolios = i;
            this.maxNumberOfPortfolios = i2;
            this.maxNumberOfAccounts = i3;
            this.investmentStrategy = investmentStrategy;
            this.investmentType = investmentType;
            this.canBeCreated = z;
            this.canBeTransferred = CollectionsKt.listOf((Object[]) new PortfolioTypeEntity[]{PortfolioTypeEntity.ISA, PortfolioTypeEntity.JISA, PortfolioTypeEntity.SIPP}).contains(investmentType);
        }

        public /* synthetic */ Product(String str, String str2, LegalEntity legalEntity, int i, int i2, int i3, InvestmentStrategyEntity investmentStrategyEntity, PortfolioTypeEntity portfolioTypeEntity, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, legalEntity, i, i2, i3, investmentStrategyEntity, portfolioTypeEntity, (i4 & 256) != 0 ? false : z);
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final LegalEntity getLegalEntity() {
            return this.legalEntity;
        }

        public final int getMinNumberOfPortfolios() {
            return this.minNumberOfPortfolios;
        }

        public final int getMaxNumberOfPortfolios() {
            return this.maxNumberOfPortfolios;
        }

        public final int getMaxNumberOfAccounts() {
            return this.maxNumberOfAccounts;
        }

        public final InvestmentStrategyEntity getInvestmentStrategy() {
            return this.investmentStrategy;
        }

        public final PortfolioTypeEntity getInvestmentType() {
            return this.investmentType;
        }

        public final boolean getCanBeCreated() {
            return this.canBeCreated;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: ProductsEntity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/products/ProductsEntity$Product$LegalEntity;", "", "<init>", "(Ljava/lang/String;I)V", "MoneyfarmGB", "MoneyfarmIT", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class LegalEntity {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ LegalEntity[] $VALUES;
            public static final LegalEntity MoneyfarmGB = new LegalEntity("MoneyfarmGB", 0);
            public static final LegalEntity MoneyfarmIT = new LegalEntity("MoneyfarmIT", 1);

            private static final /* synthetic */ LegalEntity[] $values() {
                return new LegalEntity[]{MoneyfarmGB, MoneyfarmIT};
            }

            public static EnumEntries<LegalEntity> getEntries() {
                return $ENTRIES;
            }

            public static LegalEntity valueOf(String str) {
                return (LegalEntity) Enum.valueOf(LegalEntity.class, str);
            }

            public static LegalEntity[] values() {
                return (LegalEntity[]) $VALUES.clone();
            }

            private LegalEntity(String str, int i) {
            }

            static {
                LegalEntity[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        public final boolean getCanBeTransferred() {
            return this.canBeTransferred;
        }
    }
}
