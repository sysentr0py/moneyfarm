package com.moneyfarm.domain.entities.portfolioInstrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryThread;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentEntity.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\"BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentEntity;", "", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "isin", "", "name", "logo", "id", "currency", "assetClassName", "price", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentEntity$InstrumentPrice;", "sectors", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentComponentWeightEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentEntity$InstrumentPrice;Ljava/util/List;)V", "getAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getIsin", "()Ljava/lang/String;", "getName", "getLogo", "getId", "getCurrency", "getAssetClassName", "getPrice", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentEntity$InstrumentPrice;", "getSectors", "()Ljava/util/List;", "calculatePerformance", "Lkotlin/Pair;", "", "InstrumentPrice", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InstrumentEntity {
    private final String assetClassName;
    private final AssetTypeEntity assetType;
    private final String currency;
    private final String id;
    private final String isin;
    private final String logo;
    private final String name;
    private final InstrumentPrice price;
    private final List<InstrumentComponentWeightEntity> sectors;

    public InstrumentEntity(AssetTypeEntity assetType, String isin, String name, String str, String id, String currency, String assetClassName, InstrumentPrice instrumentPrice, List<InstrumentComponentWeightEntity> sectors) {
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(isin, "isin");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(assetClassName, "assetClassName");
        Intrinsics.checkNotNullParameter(sectors, "sectors");
        this.assetType = assetType;
        this.isin = isin;
        this.name = name;
        this.logo = str;
        this.id = id;
        this.currency = currency;
        this.assetClassName = assetClassName;
        this.price = instrumentPrice;
        this.sectors = sectors;
    }

    public final AssetTypeEntity getAssetType() {
        return this.assetType;
    }

    public final String getIsin() {
        return this.isin;
    }

    public final String getName() {
        return this.name;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getId() {
        return this.id;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getAssetClassName() {
        return this.assetClassName;
    }

    public final InstrumentPrice getPrice() {
        return this.price;
    }

    public final List<InstrumentComponentWeightEntity> getSectors() {
        return this.sectors;
    }

    /* compiled from: InstrumentEntity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0018\u001a\u00020\bHÆ\u0003JF\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentEntity$InstrumentPrice;", "", SentryThread.JsonKeys.CURRENT, "", "endOfDay", "previousEndOfDay", "opening", "updatedAt", "", "<init>", "(DLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "getCurrent", "()D", "getEndOfDay", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPreviousEndOfDay", "getOpening", "getUpdatedAt", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "(DLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentEntity$InstrumentPrice;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class InstrumentPrice {
        private final double current;
        private final Double endOfDay;
        private final Double opening;
        private final Double previousEndOfDay;
        private final String updatedAt;

        public static /* synthetic */ InstrumentPrice copy$default(InstrumentPrice instrumentPrice, double d, Double d2, Double d3, Double d4, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                d = instrumentPrice.current;
            }
            double d5 = d;
            if ((i & 2) != 0) {
                d2 = instrumentPrice.endOfDay;
            }
            Double d6 = d2;
            if ((i & 4) != 0) {
                d3 = instrumentPrice.previousEndOfDay;
            }
            Double d7 = d3;
            if ((i & 8) != 0) {
                d4 = instrumentPrice.opening;
            }
            Double d8 = d4;
            if ((i & 16) != 0) {
                str = instrumentPrice.updatedAt;
            }
            return instrumentPrice.copy(d5, d6, d7, d8, str);
        }

        /* renamed from: component1, reason: from getter */
        public final double getCurrent() {
            return this.current;
        }

        /* renamed from: component2, reason: from getter */
        public final Double getEndOfDay() {
            return this.endOfDay;
        }

        /* renamed from: component3, reason: from getter */
        public final Double getPreviousEndOfDay() {
            return this.previousEndOfDay;
        }

        /* renamed from: component4, reason: from getter */
        public final Double getOpening() {
            return this.opening;
        }

        /* renamed from: component5, reason: from getter */
        public final String getUpdatedAt() {
            return this.updatedAt;
        }

        public final InstrumentPrice copy(double current, Double endOfDay, Double previousEndOfDay, Double opening, String updatedAt) {
            Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
            return new InstrumentPrice(current, endOfDay, previousEndOfDay, opening, updatedAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstrumentPrice)) {
                return false;
            }
            InstrumentPrice instrumentPrice = (InstrumentPrice) other;
            return Double.compare(this.current, instrumentPrice.current) == 0 && Intrinsics.areEqual((Object) this.endOfDay, (Object) instrumentPrice.endOfDay) && Intrinsics.areEqual((Object) this.previousEndOfDay, (Object) instrumentPrice.previousEndOfDay) && Intrinsics.areEqual((Object) this.opening, (Object) instrumentPrice.opening) && Intrinsics.areEqual(this.updatedAt, instrumentPrice.updatedAt);
        }

        public int hashCode() {
            int hashCode = Double.hashCode(this.current) * 31;
            Double d = this.endOfDay;
            int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
            Double d2 = this.previousEndOfDay;
            int hashCode3 = (hashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
            Double d3 = this.opening;
            return ((hashCode3 + (d3 != null ? d3.hashCode() : 0)) * 31) + this.updatedAt.hashCode();
        }

        public String toString() {
            return "InstrumentPrice(current=" + this.current + ", endOfDay=" + this.endOfDay + ", previousEndOfDay=" + this.previousEndOfDay + ", opening=" + this.opening + ", updatedAt=" + this.updatedAt + ")";
        }

        public InstrumentPrice(double d, Double d2, Double d3, Double d4, String updatedAt) {
            Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
            this.current = d;
            this.endOfDay = d2;
            this.previousEndOfDay = d3;
            this.opening = d4;
            this.updatedAt = updatedAt;
        }

        public final double getCurrent() {
            return this.current;
        }

        public final Double getEndOfDay() {
            return this.endOfDay;
        }

        public final Double getOpening() {
            return this.opening;
        }

        public final Double getPreviousEndOfDay() {
            return this.previousEndOfDay;
        }

        public final String getUpdatedAt() {
            return this.updatedAt;
        }
    }

    public final Pair<Double, Double> calculatePerformance() {
        Double previousEndOfDay;
        InstrumentPrice instrumentPrice = this.price;
        double current = instrumentPrice != null ? instrumentPrice.getCurrent() : 0.0d;
        InstrumentPrice instrumentPrice2 = this.price;
        double doubleValue = (instrumentPrice2 == null || (previousEndOfDay = instrumentPrice2.getPreviousEndOfDay()) == null) ? 0.0d : previousEndOfDay.doubleValue();
        double d = current - doubleValue;
        return TuplesKt.to(Double.valueOf(Math.abs(doubleValue) != 0.0d ? d / Math.abs(doubleValue) : 0.0d), Double.valueOf(Math.abs(d)));
    }
}
