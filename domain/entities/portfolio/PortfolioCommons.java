package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import io.sentry.protocol.Request;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioCommons.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005*\b\u0012\u0004\u0012\u00020\b0\u0005J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\u0005*\b\u0012\u0004\u0012\u00020\t0\u0005H\u0007¢\u0006\u0002\b\nJ\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons;", "", "<init>", "()V", "sortByShares", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity$Asset$Instrument;", "sortById", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity$Asset;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioAssetClassEntity;", "sortByIdPortfolioAssetClassEntity", "asset", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Asset;", "assetId", "", "getAssetCategory", "Category", "Asset", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioCommons {
    public static final PortfolioCommons INSTANCE = new PortfolioCommons();

    private PortfolioCommons() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioCommons.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Category;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "Bonds", "Equity", "Other", "Companion", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Category {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Category[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final String id;
        public static final Category Bonds = new Category("Bonds", 0, "bonds");
        public static final Category Equity = new Category("Equity", 1, "equity");
        public static final Category Other = new Category("Other", 2, Request.JsonKeys.OTHER);

        private static final /* synthetic */ Category[] $values() {
            return new Category[]{Bonds, Equity, Other};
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

        private Category(String str, int i, String str2) {
            this.id = str2;
        }

        public final String getId() {
            return this.id;
        }

        static {
            Category[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
            INSTANCE = new Companion(null);
        }

        /* compiled from: PortfolioCommons.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Category$Companion;", "", "<init>", "()V", "category", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Category;", "categoryId", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Category category(String categoryId) {
                Object obj;
                Intrinsics.checkNotNullParameter(categoryId, "categoryId");
                Iterator<E> it = Category.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.areEqual(((Category) obj).getId(), categoryId)) {
                        break;
                    }
                }
                Category category = (Category) obj;
                return category == null ? Category.Other : category;
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioCommons.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Asset;", "", "id", "", "category", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Category;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Category;)V", "getId", "()Ljava/lang/String;", "getCategory", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Category;", "CashAndShortTermGovernmentBonds", "DevelopedMarketsGovernmentBonds", "InflationLinkedBonds", "InvestmentGradeCorporateBonds", "HighYieldAndEmergingMarketsBonds", "DevelopedMarketsEquity", "EmergingMarketsEquity", "CommoditiesAndRealEstate", "Cash", "Certificate", "IndividualBonds", "Other", "MultiAsset", "Companion", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Asset {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Asset[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final Category category;
        private final String id;
        public static final Asset CashAndShortTermGovernmentBonds = new Asset("CashAndShortTermGovernmentBonds", 0, "cash-and-short-term-government-bonds", Category.Bonds);
        public static final Asset DevelopedMarketsGovernmentBonds = new Asset("DevelopedMarketsGovernmentBonds", 1, "developed-markets-government-bonds", Category.Bonds);
        public static final Asset InflationLinkedBonds = new Asset("InflationLinkedBonds", 2, "inflation-linked-bonds", Category.Bonds);
        public static final Asset InvestmentGradeCorporateBonds = new Asset("InvestmentGradeCorporateBonds", 3, "investment-grade-corporate-bonds", Category.Bonds);
        public static final Asset HighYieldAndEmergingMarketsBonds = new Asset("HighYieldAndEmergingMarketsBonds", 4, "high-yield-and-emerging-markets-bonds", Category.Bonds);
        public static final Asset DevelopedMarketsEquity = new Asset("DevelopedMarketsEquity", 5, "developed-markets-equity", Category.Equity);
        public static final Asset EmergingMarketsEquity = new Asset("EmergingMarketsEquity", 6, "emerging-markets-equity", Category.Equity);
        public static final Asset CommoditiesAndRealEstate = new Asset("CommoditiesAndRealEstate", 7, "commodities-and-real-estate", Category.Other);
        public static final Asset Cash = new Asset("Cash", 8, InvestmentStyleKt.CASH_KEY, Category.Other);
        public static final Asset Certificate = new Asset("Certificate", 9, "certificate", Category.Other);
        public static final Asset IndividualBonds = new Asset("IndividualBonds", 10, "individual-bond", Category.Bonds);
        public static final Asset Other = new Asset("Other", 11, Request.JsonKeys.OTHER, Category.Other);
        public static final Asset MultiAsset = new Asset("MultiAsset", 12, "multi-asset", Category.Other);

        private static final /* synthetic */ Asset[] $values() {
            return new Asset[]{CashAndShortTermGovernmentBonds, DevelopedMarketsGovernmentBonds, InflationLinkedBonds, InvestmentGradeCorporateBonds, HighYieldAndEmergingMarketsBonds, DevelopedMarketsEquity, EmergingMarketsEquity, CommoditiesAndRealEstate, Cash, Certificate, IndividualBonds, Other, MultiAsset};
        }

        public static EnumEntries<Asset> getEntries() {
            return $ENTRIES;
        }

        public static Asset valueOf(String str) {
            return (Asset) Enum.valueOf(Asset.class, str);
        }

        public static Asset[] values() {
            return (Asset[]) $VALUES.clone();
        }

        private Asset(String str, int i, String str2, Category category) {
            this.id = str2;
            this.category = category;
        }

        public final Category getCategory() {
            return this.category;
        }

        public final String getId() {
            return this.id;
        }

        static {
            Asset[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
            INSTANCE = new Companion(null);
        }

        /* compiled from: PortfolioCommons.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Asset$Companion;", "", "<init>", "()V", "asset", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Asset;", "assetId", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Asset asset(String assetId) {
                Object obj;
                Intrinsics.checkNotNullParameter(assetId, "assetId");
                Iterator<E> it = Asset.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.areEqual(((Asset) obj).getId(), assetId)) {
                        break;
                    }
                }
                Asset asset = (Asset) obj;
                return asset == null ? Asset.Other : asset;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sortByShares$lambda$1(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public final List<PortfolioCompositionEntity.Asset.Instrument> sortByShares(List<PortfolioCompositionEntity.Asset.Instrument> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        final Function2 function2 = new Function2() { // from class: com.moneyfarm.domain.entities.portfolio.PortfolioCommons$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int sortByShares$lambda$0;
                sortByShares$lambda$0 = PortfolioCommons.sortByShares$lambda$0((PortfolioCompositionEntity.Asset.Instrument) obj, (PortfolioCompositionEntity.Asset.Instrument) obj2);
                return Integer.valueOf(sortByShares$lambda$0);
            }
        };
        return CollectionsKt.toList(CollectionsKt.sortedWith(mutableList, new Comparator() { // from class: com.moneyfarm.domain.entities.portfolio.PortfolioCommons$$ExternalSyntheticLambda5
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int sortByShares$lambda$1;
                sortByShares$lambda$1 = PortfolioCommons.sortByShares$lambda$1(Function2.this, obj, obj2);
                return sortByShares$lambda$1;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sortByShares$lambda$0(PortfolioCompositionEntity.Asset.Instrument instrument, PortfolioCompositionEntity.Asset.Instrument instrument2) {
        if (instrument == null && instrument2 == null) {
            return 0;
        }
        if (instrument == null) {
            return 1;
        }
        if (instrument2 == null) {
            return -1;
        }
        return Double.compare(instrument.getQuantity().doubleValue(), instrument2.getQuantity().doubleValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sortById$lambda$3(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public final List<PortfolioCompositionEntity.Asset> sortById(List<PortfolioCompositionEntity.Asset> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        final Function2 function2 = new Function2() { // from class: com.moneyfarm.domain.entities.portfolio.PortfolioCommons$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int sortById$lambda$2;
                sortById$lambda$2 = PortfolioCommons.sortById$lambda$2((PortfolioCompositionEntity.Asset) obj, (PortfolioCompositionEntity.Asset) obj2);
                return Integer.valueOf(sortById$lambda$2);
            }
        };
        return CollectionsKt.toList(CollectionsKt.sortedWith(mutableList, new Comparator() { // from class: com.moneyfarm.domain.entities.portfolio.PortfolioCommons$$ExternalSyntheticLambda3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int sortById$lambda$3;
                sortById$lambda$3 = PortfolioCommons.sortById$lambda$3(Function2.this, obj, obj2);
                return sortById$lambda$3;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sortById$lambda$2(PortfolioCompositionEntity.Asset asset, PortfolioCompositionEntity.Asset asset2) {
        PortfolioCommons portfolioCommons = INSTANCE;
        if (portfolioCommons.asset(asset.getId()) == portfolioCommons.asset(asset2.getId())) {
            return 0;
        }
        return portfolioCommons.asset(asset.getId()).ordinal() < portfolioCommons.asset(asset2.getId()).ordinal() ? -1 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sortById$lambda$5(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public final List<PortfolioAssetClassEntity> sortByIdPortfolioAssetClassEntity(List<PortfolioAssetClassEntity> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        final Function2 function2 = new Function2() { // from class: com.moneyfarm.domain.entities.portfolio.PortfolioCommons$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int sortById$lambda$4;
                sortById$lambda$4 = PortfolioCommons.sortById$lambda$4((PortfolioAssetClassEntity) obj, (PortfolioAssetClassEntity) obj2);
                return Integer.valueOf(sortById$lambda$4);
            }
        };
        return CollectionsKt.toList(CollectionsKt.sortedWith(mutableList, new Comparator() { // from class: com.moneyfarm.domain.entities.portfolio.PortfolioCommons$$ExternalSyntheticLambda1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int sortById$lambda$5;
                sortById$lambda$5 = PortfolioCommons.sortById$lambda$5(Function2.this, obj, obj2);
                return sortById$lambda$5;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sortById$lambda$4(PortfolioAssetClassEntity portfolioAssetClassEntity, PortfolioAssetClassEntity portfolioAssetClassEntity2) {
        PortfolioCommons portfolioCommons = INSTANCE;
        if (portfolioCommons.asset(portfolioAssetClassEntity.getId()) == portfolioCommons.asset(portfolioAssetClassEntity2.getId())) {
            return 0;
        }
        return portfolioCommons.asset(portfolioAssetClassEntity.getId()).ordinal() < portfolioCommons.asset(portfolioAssetClassEntity2.getId()).ordinal() ? -1 : 1;
    }

    private final Asset asset(String assetId) {
        Object obj;
        Iterator<E> it = Asset.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((Asset) obj).getId(), assetId)) {
                break;
            }
        }
        Asset asset = (Asset) obj;
        return asset == null ? Asset.Other : asset;
    }

    public final String getAssetCategory(String assetId) {
        return asset(assetId).getCategory().getId();
    }
}
