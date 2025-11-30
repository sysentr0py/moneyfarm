package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import io.sentry.protocol.Request;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioCompositionEntity.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;", "Ljava/io/Serializable;", InvestmentStyleKt.CASH_KEY, "", "assets", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity$Asset;", "<init>", "(Ljava/lang/Number;Ljava/util/List;)V", "getCash", "()Ljava/lang/Number;", "getAssets", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "Asset", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PortfolioCompositionEntity implements Serializable {
    private final List<Asset> assets;
    private final Number cash;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PortfolioCompositionEntity copy$default(PortfolioCompositionEntity portfolioCompositionEntity, Number number, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            number = portfolioCompositionEntity.cash;
        }
        if ((i & 2) != 0) {
            list = portfolioCompositionEntity.assets;
        }
        return portfolioCompositionEntity.copy(number, list);
    }

    /* renamed from: component1, reason: from getter */
    public final Number getCash() {
        return this.cash;
    }

    public final List<Asset> component2() {
        return this.assets;
    }

    public final PortfolioCompositionEntity copy(Number cash, List<Asset> assets) {
        Intrinsics.checkNotNullParameter(cash, "cash");
        Intrinsics.checkNotNullParameter(assets, "assets");
        return new PortfolioCompositionEntity(cash, assets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioCompositionEntity)) {
            return false;
        }
        PortfolioCompositionEntity portfolioCompositionEntity = (PortfolioCompositionEntity) other;
        return Intrinsics.areEqual(this.cash, portfolioCompositionEntity.cash) && Intrinsics.areEqual(this.assets, portfolioCompositionEntity.assets);
    }

    public int hashCode() {
        return (this.cash.hashCode() * 31) + this.assets.hashCode();
    }

    public String toString() {
        return "PortfolioCompositionEntity(cash=" + this.cash + ", assets=" + this.assets + ")";
    }

    public PortfolioCompositionEntity(Number cash, List<Asset> assets) {
        Intrinsics.checkNotNullParameter(cash, "cash");
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.cash = cash;
        this.assets = assets;
    }

    public final List<Asset> getAssets() {
        return this.assets;
    }

    public final Number getCash() {
        return this.cash;
    }

    /* compiled from: PortfolioCompositionEntity.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001(B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JA\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u0011\u0010\u0019\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000f¨\u0006)"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity$Asset;", "Ljava/io/Serializable;", "id", "", "legacyId", "weight", "", "marketValue", "", "instruments", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity$Asset$Instrument;", "<init>", "(Ljava/lang/String;Ljava/lang/String;FLjava/lang/Number;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getLegacyId", "getWeight", "()F", "getMarketValue", "()Ljava/lang/Number;", "getInstruments", "()Ljava/util/List;", "category", "getCategory", "nameKey", "getNameKey", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "Instrument", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Asset implements Serializable {
        private final String category;
        private final String id;
        private final List<Instrument> instruments;
        private final String legacyId;
        private final Number marketValue;
        private final float weight;

        public static /* synthetic */ Asset copy$default(Asset asset, String str, String str2, float f, Number number, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = asset.id;
            }
            if ((i & 2) != 0) {
                str2 = asset.legacyId;
            }
            if ((i & 4) != 0) {
                f = asset.weight;
            }
            if ((i & 8) != 0) {
                number = asset.marketValue;
            }
            if ((i & 16) != 0) {
                list = asset.instruments;
            }
            List list2 = list;
            float f2 = f;
            return asset.copy(str, str2, f2, number, list2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLegacyId() {
            return this.legacyId;
        }

        /* renamed from: component3, reason: from getter */
        public final float getWeight() {
            return this.weight;
        }

        /* renamed from: component4, reason: from getter */
        public final Number getMarketValue() {
            return this.marketValue;
        }

        public final List<Instrument> component5() {
            return this.instruments;
        }

        public final Asset copy(String id, String legacyId, float weight, Number marketValue, List<Instrument> instruments) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(legacyId, "legacyId");
            Intrinsics.checkNotNullParameter(marketValue, "marketValue");
            Intrinsics.checkNotNullParameter(instruments, "instruments");
            return new Asset(id, legacyId, weight, marketValue, instruments);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Asset)) {
                return false;
            }
            Asset asset = (Asset) other;
            return Intrinsics.areEqual(this.id, asset.id) && Intrinsics.areEqual(this.legacyId, asset.legacyId) && Float.compare(this.weight, asset.weight) == 0 && Intrinsics.areEqual(this.marketValue, asset.marketValue) && Intrinsics.areEqual(this.instruments, asset.instruments);
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.legacyId.hashCode()) * 31) + Float.hashCode(this.weight)) * 31) + this.marketValue.hashCode()) * 31) + this.instruments.hashCode();
        }

        public String toString() {
            return "Asset(id=" + this.id + ", legacyId=" + this.legacyId + ", weight=" + this.weight + ", marketValue=" + this.marketValue + ", instruments=" + this.instruments + ")";
        }

        public Asset(String id, String legacyId, float f, Number marketValue, List<Instrument> instruments) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(legacyId, "legacyId");
            Intrinsics.checkNotNullParameter(marketValue, "marketValue");
            Intrinsics.checkNotNullParameter(instruments, "instruments");
            this.id = id;
            this.legacyId = legacyId;
            this.weight = f;
            this.marketValue = marketValue;
            this.instruments = instruments;
            this.category = PortfolioCommons.INSTANCE.getAssetCategory(id);
        }

        public final String getId() {
            return this.id;
        }

        public final List<Instrument> getInstruments() {
            return this.instruments;
        }

        public final String getLegacyId() {
            return this.legacyId;
        }

        public final Number getMarketValue() {
            return this.marketValue;
        }

        public final float getWeight() {
            return this.weight;
        }

        public final String getCategory() {
            return this.category;
        }

        public final String getNameKey() {
            return "assetclass." + this.legacyId + ".title";
        }

        /* compiled from: PortfolioCompositionEntity.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u0006\n\u0002\b%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0083\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00066"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity$Asset$Instrument;", "Ljava/io/Serializable;", "id", "", "isin", "name", "displayName", "quantity", "", "performanceGross", "", "performanceNet", "averagePriceGross", "averagePriceNet", "price", "marketValue", "kidUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;DDLjava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getIsin", "getName", "getDisplayName", "getQuantity", "()Ljava/lang/Number;", "getPerformanceGross", "()D", "getPerformanceNet", "getAveragePriceGross", "getAveragePriceNet", "getPrice", "getMarketValue", "getKidUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Instrument implements Serializable {
            private final Number averagePriceGross;
            private final Number averagePriceNet;
            private final String displayName;
            private final String id;
            private final String isin;
            private final String kidUrl;
            private final Number marketValue;
            private final String name;
            private final double performanceGross;
            private final double performanceNet;
            private final Number price;
            private final Number quantity;

            /* renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* renamed from: component10, reason: from getter */
            public final Number getPrice() {
                return this.price;
            }

            /* renamed from: component11, reason: from getter */
            public final Number getMarketValue() {
                return this.marketValue;
            }

            /* renamed from: component12, reason: from getter */
            public final String getKidUrl() {
                return this.kidUrl;
            }

            /* renamed from: component2, reason: from getter */
            public final String getIsin() {
                return this.isin;
            }

            /* renamed from: component3, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* renamed from: component4, reason: from getter */
            public final String getDisplayName() {
                return this.displayName;
            }

            /* renamed from: component5, reason: from getter */
            public final Number getQuantity() {
                return this.quantity;
            }

            /* renamed from: component6, reason: from getter */
            public final double getPerformanceGross() {
                return this.performanceGross;
            }

            /* renamed from: component7, reason: from getter */
            public final double getPerformanceNet() {
                return this.performanceNet;
            }

            /* renamed from: component8, reason: from getter */
            public final Number getAveragePriceGross() {
                return this.averagePriceGross;
            }

            /* renamed from: component9, reason: from getter */
            public final Number getAveragePriceNet() {
                return this.averagePriceNet;
            }

            public final Instrument copy(String id, String isin, String name, String displayName, Number quantity, double performanceGross, double performanceNet, Number averagePriceGross, Number averagePriceNet, Number price, Number marketValue, String kidUrl) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(isin, "isin");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(displayName, "displayName");
                Intrinsics.checkNotNullParameter(quantity, "quantity");
                Intrinsics.checkNotNullParameter(averagePriceGross, "averagePriceGross");
                Intrinsics.checkNotNullParameter(averagePriceNet, "averagePriceNet");
                Intrinsics.checkNotNullParameter(price, "price");
                Intrinsics.checkNotNullParameter(marketValue, "marketValue");
                return new Instrument(id, isin, name, displayName, quantity, performanceGross, performanceNet, averagePriceGross, averagePriceNet, price, marketValue, kidUrl);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Instrument)) {
                    return false;
                }
                Instrument instrument = (Instrument) other;
                return Intrinsics.areEqual(this.id, instrument.id) && Intrinsics.areEqual(this.isin, instrument.isin) && Intrinsics.areEqual(this.name, instrument.name) && Intrinsics.areEqual(this.displayName, instrument.displayName) && Intrinsics.areEqual(this.quantity, instrument.quantity) && Double.compare(this.performanceGross, instrument.performanceGross) == 0 && Double.compare(this.performanceNet, instrument.performanceNet) == 0 && Intrinsics.areEqual(this.averagePriceGross, instrument.averagePriceGross) && Intrinsics.areEqual(this.averagePriceNet, instrument.averagePriceNet) && Intrinsics.areEqual(this.price, instrument.price) && Intrinsics.areEqual(this.marketValue, instrument.marketValue) && Intrinsics.areEqual(this.kidUrl, instrument.kidUrl);
            }

            public int hashCode() {
                int hashCode = ((((((((((((((((((((this.id.hashCode() * 31) + this.isin.hashCode()) * 31) + this.name.hashCode()) * 31) + this.displayName.hashCode()) * 31) + this.quantity.hashCode()) * 31) + Double.hashCode(this.performanceGross)) * 31) + Double.hashCode(this.performanceNet)) * 31) + this.averagePriceGross.hashCode()) * 31) + this.averagePriceNet.hashCode()) * 31) + this.price.hashCode()) * 31) + this.marketValue.hashCode()) * 31;
                String str = this.kidUrl;
                return hashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "Instrument(id=" + this.id + ", isin=" + this.isin + ", name=" + this.name + ", displayName=" + this.displayName + ", quantity=" + this.quantity + ", performanceGross=" + this.performanceGross + ", performanceNet=" + this.performanceNet + ", averagePriceGross=" + this.averagePriceGross + ", averagePriceNet=" + this.averagePriceNet + ", price=" + this.price + ", marketValue=" + this.marketValue + ", kidUrl=" + this.kidUrl + ")";
            }

            public Instrument(String id, String isin, String name, String displayName, Number quantity, double d, double d2, Number averagePriceGross, Number averagePriceNet, Number price, Number marketValue, String str) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(isin, "isin");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(displayName, "displayName");
                Intrinsics.checkNotNullParameter(quantity, "quantity");
                Intrinsics.checkNotNullParameter(averagePriceGross, "averagePriceGross");
                Intrinsics.checkNotNullParameter(averagePriceNet, "averagePriceNet");
                Intrinsics.checkNotNullParameter(price, "price");
                Intrinsics.checkNotNullParameter(marketValue, "marketValue");
                this.id = id;
                this.isin = isin;
                this.name = name;
                this.displayName = displayName;
                this.quantity = quantity;
                this.performanceGross = d;
                this.performanceNet = d2;
                this.averagePriceGross = averagePriceGross;
                this.averagePriceNet = averagePriceNet;
                this.price = price;
                this.marketValue = marketValue;
                this.kidUrl = str;
            }

            public /* synthetic */ Instrument(String str, String str2, String str3, String str4, Number number, double d, double d2, Number number2, Number number3, Number number4, Number number5, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, number, d, d2, number2, number3, number4, number5, (i & 2048) != 0 ? null : str5);
            }

            public final String getId() {
                return this.id;
            }

            public final String getIsin() {
                return this.isin;
            }

            public final String getName() {
                return this.name;
            }

            public final String getDisplayName() {
                return this.displayName;
            }

            public final Number getQuantity() {
                return this.quantity;
            }

            public final double getPerformanceGross() {
                return this.performanceGross;
            }

            public final double getPerformanceNet() {
                return this.performanceNet;
            }

            public final Number getAveragePriceGross() {
                return this.averagePriceGross;
            }

            public final Number getAveragePriceNet() {
                return this.averagePriceNet;
            }

            public final Number getPrice() {
                return this.price;
            }

            public final Number getMarketValue() {
                return this.marketValue;
            }

            public final String getKidUrl() {
                return this.kidUrl;
            }
        }
    }
}
