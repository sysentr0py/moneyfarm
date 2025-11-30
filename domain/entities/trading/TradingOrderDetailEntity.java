package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingOrderDetailEntity.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002/0BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jn\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u00061"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity;", "", "filledAmount", "", "filledQuantity", "filledPrice", "filledDate", "", "settlementDate", "rejectionReason", "missingResources", "", "Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity$MissingResource;", "accruedInterest", "Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity$AccruedInterest;", "<init>", "(DDLjava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity$AccruedInterest;)V", "getFilledAmount", "()D", "getFilledQuantity", "getFilledPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getFilledDate", "()Ljava/lang/String;", "getSettlementDate", "getRejectionReason", "getMissingResources", "()Ljava/util/List;", "getAccruedInterest", "()Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity$AccruedInterest;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(DDLjava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity$AccruedInterest;)Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "MissingResource", "AccruedInterest", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TradingOrderDetailEntity {
    private final AccruedInterest accruedInterest;
    private final double filledAmount;
    private final String filledDate;
    private final Double filledPrice;
    private final double filledQuantity;
    private final List<MissingResource> missingResources;
    private final String rejectionReason;
    private final String settlementDate;

    public static /* synthetic */ TradingOrderDetailEntity copy$default(TradingOrderDetailEntity tradingOrderDetailEntity, double d, double d2, Double d3, String str, String str2, String str3, List list, AccruedInterest accruedInterest, int i, Object obj) {
        if ((i & 1) != 0) {
            d = tradingOrderDetailEntity.filledAmount;
        }
        double d4 = d;
        if ((i & 2) != 0) {
            d2 = tradingOrderDetailEntity.filledQuantity;
        }
        return tradingOrderDetailEntity.copy(d4, d2, (i & 4) != 0 ? tradingOrderDetailEntity.filledPrice : d3, (i & 8) != 0 ? tradingOrderDetailEntity.filledDate : str, (i & 16) != 0 ? tradingOrderDetailEntity.settlementDate : str2, (i & 32) != 0 ? tradingOrderDetailEntity.rejectionReason : str3, (i & 64) != 0 ? tradingOrderDetailEntity.missingResources : list, (i & 128) != 0 ? tradingOrderDetailEntity.accruedInterest : accruedInterest);
    }

    /* renamed from: component1, reason: from getter */
    public final double getFilledAmount() {
        return this.filledAmount;
    }

    /* renamed from: component2, reason: from getter */
    public final double getFilledQuantity() {
        return this.filledQuantity;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getFilledPrice() {
        return this.filledPrice;
    }

    /* renamed from: component4, reason: from getter */
    public final String getFilledDate() {
        return this.filledDate;
    }

    /* renamed from: component5, reason: from getter */
    public final String getSettlementDate() {
        return this.settlementDate;
    }

    /* renamed from: component6, reason: from getter */
    public final String getRejectionReason() {
        return this.rejectionReason;
    }

    public final List<MissingResource> component7() {
        return this.missingResources;
    }

    /* renamed from: component8, reason: from getter */
    public final AccruedInterest getAccruedInterest() {
        return this.accruedInterest;
    }

    public final TradingOrderDetailEntity copy(double filledAmount, double filledQuantity, Double filledPrice, String filledDate, String settlementDate, String rejectionReason, List<? extends MissingResource> missingResources, AccruedInterest accruedInterest) {
        Intrinsics.checkNotNullParameter(missingResources, "missingResources");
        return new TradingOrderDetailEntity(filledAmount, filledQuantity, filledPrice, filledDate, settlementDate, rejectionReason, missingResources, accruedInterest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingOrderDetailEntity)) {
            return false;
        }
        TradingOrderDetailEntity tradingOrderDetailEntity = (TradingOrderDetailEntity) other;
        return Double.compare(this.filledAmount, tradingOrderDetailEntity.filledAmount) == 0 && Double.compare(this.filledQuantity, tradingOrderDetailEntity.filledQuantity) == 0 && Intrinsics.areEqual((Object) this.filledPrice, (Object) tradingOrderDetailEntity.filledPrice) && Intrinsics.areEqual(this.filledDate, tradingOrderDetailEntity.filledDate) && Intrinsics.areEqual(this.settlementDate, tradingOrderDetailEntity.settlementDate) && Intrinsics.areEqual(this.rejectionReason, tradingOrderDetailEntity.rejectionReason) && Intrinsics.areEqual(this.missingResources, tradingOrderDetailEntity.missingResources) && Intrinsics.areEqual(this.accruedInterest, tradingOrderDetailEntity.accruedInterest);
    }

    public int hashCode() {
        int hashCode = ((Double.hashCode(this.filledAmount) * 31) + Double.hashCode(this.filledQuantity)) * 31;
        Double d = this.filledPrice;
        int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.filledDate;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.settlementDate;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rejectionReason;
        int hashCode5 = (((hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.missingResources.hashCode()) * 31;
        AccruedInterest accruedInterest = this.accruedInterest;
        return hashCode5 + (accruedInterest != null ? accruedInterest.hashCode() : 0);
    }

    public String toString() {
        return "TradingOrderDetailEntity(filledAmount=" + this.filledAmount + ", filledQuantity=" + this.filledQuantity + ", filledPrice=" + this.filledPrice + ", filledDate=" + this.filledDate + ", settlementDate=" + this.settlementDate + ", rejectionReason=" + this.rejectionReason + ", missingResources=" + this.missingResources + ", accruedInterest=" + this.accruedInterest + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TradingOrderDetailEntity(double d, double d2, Double d3, String str, String str2, String str3, List<? extends MissingResource> missingResources, AccruedInterest accruedInterest) {
        Intrinsics.checkNotNullParameter(missingResources, "missingResources");
        this.filledAmount = d;
        this.filledQuantity = d2;
        this.filledPrice = d3;
        this.filledDate = str;
        this.settlementDate = str2;
        this.rejectionReason = str3;
        this.missingResources = missingResources;
        this.accruedInterest = accruedInterest;
    }

    public final double getFilledAmount() {
        return this.filledAmount;
    }

    public final double getFilledQuantity() {
        return this.filledQuantity;
    }

    public final Double getFilledPrice() {
        return this.filledPrice;
    }

    public final String getFilledDate() {
        return this.filledDate;
    }

    public final String getSettlementDate() {
        return this.settlementDate;
    }

    public final String getRejectionReason() {
        return this.rejectionReason;
    }

    public final List<MissingResource> getMissingResources() {
        return this.missingResources;
    }

    public final AccruedInterest getAccruedInterest() {
        return this.accruedInterest;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TradingOrderDetailEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity$MissingResource;", "", "<init>", "(Ljava/lang/String;I)V", "EX_ANTE_REPORT", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MissingResource {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MissingResource[] $VALUES;
        public static final MissingResource EX_ANTE_REPORT = new MissingResource("EX_ANTE_REPORT", 0);

        private static final /* synthetic */ MissingResource[] $values() {
            return new MissingResource[]{EX_ANTE_REPORT};
        }

        public static EnumEntries<MissingResource> getEntries() {
            return $ENTRIES;
        }

        public static MissingResource valueOf(String str) {
            return (MissingResource) Enum.valueOf(MissingResource.class, str);
        }

        public static MissingResource[] values() {
            return (MissingResource[]) $VALUES.clone();
        }

        private MissingResource(String str, int i) {
        }

        static {
            MissingResource[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: TradingOrderDetailEntity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity$AccruedInterest;", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "type", "Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity$AccruedInterest$Type;", "<init>", "(Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity$AccruedInterest$Type;)V", "getAmount", "()Ljava/math/BigDecimal;", "getType", "()Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity$AccruedInterest$Type;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Type", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class AccruedInterest {
        private final BigDecimal amount;
        private final Type type;

        public static /* synthetic */ AccruedInterest copy$default(AccruedInterest accruedInterest, BigDecimal bigDecimal, Type type, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = accruedInterest.amount;
            }
            if ((i & 2) != 0) {
                type = accruedInterest.type;
            }
            return accruedInterest.copy(bigDecimal, type);
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getAmount() {
            return this.amount;
        }

        /* renamed from: component2, reason: from getter */
        public final Type getType() {
            return this.type;
        }

        public final AccruedInterest copy(BigDecimal amount, Type type) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(type, "type");
            return new AccruedInterest(amount, type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccruedInterest)) {
                return false;
            }
            AccruedInterest accruedInterest = (AccruedInterest) other;
            return Intrinsics.areEqual(this.amount, accruedInterest.amount) && this.type == accruedInterest.type;
        }

        public int hashCode() {
            return (this.amount.hashCode() * 31) + this.type.hashCode();
        }

        public String toString() {
            return "AccruedInterest(amount=" + this.amount + ", type=" + this.type + ")";
        }

        public AccruedInterest(BigDecimal amount, Type type) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(type, "type");
            this.amount = amount;
            this.type = type;
        }

        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final Type getType() {
            return this.type;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: TradingOrderDetailEntity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity$AccruedInterest$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Loss", "Gain", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Type {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Type[] $VALUES;
            public static final Type Loss = new Type("Loss", 0);
            public static final Type Gain = new Type("Gain", 1);

            private static final /* synthetic */ Type[] $values() {
                return new Type[]{Loss, Gain};
            }

            public static EnumEntries<Type> getEntries() {
                return $ENTRIES;
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }

            static {
                Type[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private Type(String str, int i) {
            }
        }
    }
}
