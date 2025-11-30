package com.moneyfarm.sections.activities.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.io.Serializable;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: ActivityData.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0004DEFGB§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\u000fHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u00ad\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010@HÖ\u0003J\t\u0010A\u001a\u00020BHÖ\u0001J\t\u0010C\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-¨\u0006H"}, d2 = {"Lcom/moneyfarm/sections/activities/models/ActivityData;", "Ljava/io/Serializable;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "side", "Lcom/moneyfarm/sections/activities/models/ActivityData$Side;", "instrumentName", "", "instrumentId", "isin", "currency", "fxRate", "", "price", "priceUnit", "Lcom/moneyfarm/sections/activities/models/ActivityData$PriceUnit;", "quantity", StringLookupFactory.KEY_DATE, "portfolioId", "reason", "Lcom/moneyfarm/sections/activities/models/ActivityData$Reason;", "subReason", "Lcom/moneyfarm/sections/activities/models/ActivityData$SubReason;", "<init>", "(Ljava/math/BigDecimal;Lcom/moneyfarm/sections/activities/models/ActivityData$Side;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/math/BigDecimal;Lcom/moneyfarm/sections/activities/models/ActivityData$PriceUnit;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/activities/models/ActivityData$Reason;Lcom/moneyfarm/sections/activities/models/ActivityData$SubReason;)V", "getAmount", "()Ljava/math/BigDecimal;", "getSide", "()Lcom/moneyfarm/sections/activities/models/ActivityData$Side;", "getInstrumentName", "()Ljava/lang/String;", "getInstrumentId", "getIsin", "getCurrency", "getFxRate", "()Ljava/lang/Number;", "getPrice", "getPriceUnit", "()Lcom/moneyfarm/sections/activities/models/ActivityData$PriceUnit;", "getQuantity", "getDate", "getPortfolioId", "getReason", "()Lcom/moneyfarm/sections/activities/models/ActivityData$Reason;", "getSubReason", "()Lcom/moneyfarm/sections/activities/models/ActivityData$SubReason;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "Side", "PriceUnit", "Reason", "SubReason", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ActivityData implements Serializable {
    public static final int $stable = 8;
    private final BigDecimal amount;
    private final String currency;
    private final String date;
    private final Number fxRate;
    private final String instrumentId;
    private final String instrumentName;
    private final String isin;
    private final String portfolioId;
    private final BigDecimal price;
    private final PriceUnit priceUnit;
    private final BigDecimal quantity;
    private final Reason reason;
    private final Side side;
    private final SubReason subReason;

    /* renamed from: component1, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    /* renamed from: component10, reason: from getter */
    public final BigDecimal getQuantity() {
        return this.quantity;
    }

    /* renamed from: component11, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* renamed from: component12, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component13, reason: from getter */
    public final Reason getReason() {
        return this.reason;
    }

    /* renamed from: component14, reason: from getter */
    public final SubReason getSubReason() {
        return this.subReason;
    }

    /* renamed from: component2, reason: from getter */
    public final Side getSide() {
        return this.side;
    }

    /* renamed from: component3, reason: from getter */
    public final String getInstrumentName() {
        return this.instrumentName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getInstrumentId() {
        return this.instrumentId;
    }

    /* renamed from: component5, reason: from getter */
    public final String getIsin() {
        return this.isin;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* renamed from: component7, reason: from getter */
    public final Number getFxRate() {
        return this.fxRate;
    }

    /* renamed from: component8, reason: from getter */
    public final BigDecimal getPrice() {
        return this.price;
    }

    /* renamed from: component9, reason: from getter */
    public final PriceUnit getPriceUnit() {
        return this.priceUnit;
    }

    public final ActivityData copy(BigDecimal amount, Side side, String instrumentName, String instrumentId, String isin, String currency, Number fxRate, BigDecimal price, PriceUnit priceUnit, BigDecimal quantity, String date, String portfolioId, Reason reason, SubReason subReason) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(priceUnit, "priceUnit");
        return new ActivityData(amount, side, instrumentName, instrumentId, isin, currency, fxRate, price, priceUnit, quantity, date, portfolioId, reason, subReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityData)) {
            return false;
        }
        ActivityData activityData = (ActivityData) other;
        return Intrinsics.areEqual(this.amount, activityData.amount) && this.side == activityData.side && Intrinsics.areEqual(this.instrumentName, activityData.instrumentName) && Intrinsics.areEqual(this.instrumentId, activityData.instrumentId) && Intrinsics.areEqual(this.isin, activityData.isin) && Intrinsics.areEqual(this.currency, activityData.currency) && Intrinsics.areEqual(this.fxRate, activityData.fxRate) && Intrinsics.areEqual(this.price, activityData.price) && this.priceUnit == activityData.priceUnit && Intrinsics.areEqual(this.quantity, activityData.quantity) && Intrinsics.areEqual(this.date, activityData.date) && Intrinsics.areEqual(this.portfolioId, activityData.portfolioId) && this.reason == activityData.reason && this.subReason == activityData.subReason;
    }

    public int hashCode() {
        int hashCode = this.amount.hashCode() * 31;
        Side side = this.side;
        int hashCode2 = (hashCode + (side == null ? 0 : side.hashCode())) * 31;
        String str = this.instrumentName;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.instrumentId;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.isin;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.currency;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Number number = this.fxRate;
        int hashCode7 = (hashCode6 + (number == null ? 0 : number.hashCode())) * 31;
        BigDecimal bigDecimal = this.price;
        int hashCode8 = (((hashCode7 + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31) + this.priceUnit.hashCode()) * 31;
        BigDecimal bigDecimal2 = this.quantity;
        int hashCode9 = (hashCode8 + (bigDecimal2 == null ? 0 : bigDecimal2.hashCode())) * 31;
        String str5 = this.date;
        int hashCode10 = (hashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.portfolioId;
        int hashCode11 = (hashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Reason reason = this.reason;
        int hashCode12 = (hashCode11 + (reason == null ? 0 : reason.hashCode())) * 31;
        SubReason subReason = this.subReason;
        return hashCode12 + (subReason != null ? subReason.hashCode() : 0);
    }

    public String toString() {
        return "ActivityData(amount=" + this.amount + ", side=" + this.side + ", instrumentName=" + this.instrumentName + ", instrumentId=" + this.instrumentId + ", isin=" + this.isin + ", currency=" + this.currency + ", fxRate=" + this.fxRate + ", price=" + this.price + ", priceUnit=" + this.priceUnit + ", quantity=" + this.quantity + ", date=" + this.date + ", portfolioId=" + this.portfolioId + ", reason=" + this.reason + ", subReason=" + this.subReason + ")";
    }

    public ActivityData(BigDecimal amount, Side side, String str, String str2, String str3, String str4, Number number, BigDecimal bigDecimal, PriceUnit priceUnit, BigDecimal bigDecimal2, String str5, String str6, Reason reason, SubReason subReason) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(priceUnit, "priceUnit");
        this.amount = amount;
        this.side = side;
        this.instrumentName = str;
        this.instrumentId = str2;
        this.isin = str3;
        this.currency = str4;
        this.fxRate = number;
        this.price = bigDecimal;
        this.priceUnit = priceUnit;
        this.quantity = bigDecimal2;
        this.date = str5;
        this.portfolioId = str6;
        this.reason = reason;
        this.subReason = subReason;
    }

    public /* synthetic */ ActivityData(BigDecimal bigDecimal, Side side, String str, String str2, String str3, String str4, Number number, BigDecimal bigDecimal2, PriceUnit priceUnit, BigDecimal bigDecimal3, String str5, String str6, Reason reason, SubReason subReason, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bigDecimal, (i & 2) != 0 ? null : side, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : number, (i & 128) != 0 ? null : bigDecimal2, priceUnit, (i & 512) != 0 ? null : bigDecimal3, (i & 1024) != 0 ? null : str5, (i & 2048) != 0 ? null : str6, (i & 4096) != 0 ? null : reason, (i & 8192) != 0 ? null : subReason);
    }

    public final BigDecimal getAmount() {
        return this.amount;
    }

    public final Side getSide() {
        return this.side;
    }

    public final String getInstrumentName() {
        return this.instrumentName;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final String getIsin() {
        return this.isin;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final Number getFxRate() {
        return this.fxRate;
    }

    public final BigDecimal getPrice() {
        return this.price;
    }

    public final PriceUnit getPriceUnit() {
        return this.priceUnit;
    }

    public final BigDecimal getQuantity() {
        return this.quantity;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final Reason getReason() {
        return this.reason;
    }

    public final SubReason getSubReason() {
        return this.subReason;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ActivityData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/activities/models/ActivityData$Side;", "", "<init>", "(Ljava/lang/String;I)V", "Buy", "Sell", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Side {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Side[] $VALUES;
        public static final Side Buy = new Side("Buy", 0);
        public static final Side Sell = new Side("Sell", 1);

        private static final /* synthetic */ Side[] $values() {
            return new Side[]{Buy, Sell};
        }

        public static EnumEntries<Side> getEntries() {
            return $ENTRIES;
        }

        public static Side valueOf(String str) {
            return (Side) Enum.valueOf(Side.class, str);
        }

        public static Side[] values() {
            return (Side[]) $VALUES.clone();
        }

        static {
            Side[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Side(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ActivityData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/activities/models/ActivityData$PriceUnit;", "", "<init>", "(Ljava/lang/String;I)V", "Amount", "Percentage", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class PriceUnit {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PriceUnit[] $VALUES;
        public static final PriceUnit Amount = new PriceUnit("Amount", 0);
        public static final PriceUnit Percentage = new PriceUnit("Percentage", 1);

        private static final /* synthetic */ PriceUnit[] $values() {
            return new PriceUnit[]{Amount, Percentage};
        }

        public static EnumEntries<PriceUnit> getEntries() {
            return $ENTRIES;
        }

        public static PriceUnit valueOf(String str) {
            return (PriceUnit) Enum.valueOf(PriceUnit.class, str);
        }

        public static PriceUnit[] values() {
            return (PriceUnit[]) $VALUES.clone();
        }

        static {
            PriceUnit[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PriceUnit(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ActivityData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/activities/models/ActivityData$Reason;", "", "<init>", "(Ljava/lang/String;I)V", "MarketOrder", "CorporateAction", "AssetTransfer", "Other", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Reason {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Reason[] $VALUES;
        public static final Reason MarketOrder = new Reason("MarketOrder", 0);
        public static final Reason CorporateAction = new Reason("CorporateAction", 1);
        public static final Reason AssetTransfer = new Reason("AssetTransfer", 2);
        public static final Reason Other = new Reason("Other", 3);

        private static final /* synthetic */ Reason[] $values() {
            return new Reason[]{MarketOrder, CorporateAction, AssetTransfer, Other};
        }

        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }

        public static Reason valueOf(String str) {
            return (Reason) Enum.valueOf(Reason.class, str);
        }

        public static Reason[] values() {
            return (Reason[]) $VALUES.clone();
        }

        static {
            Reason[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Reason(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ActivityData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/activities/models/ActivityData$SubReason;", "", "<init>", "(Ljava/lang/String;I)V", "Maturity", "PartialMaturity", "EarlyMaturity", "StockSplit", "ReverseStockSplit", "Merger", "CapitalIncrease", "Delisting", "RepurchaseOffer", "TenderOffer", "BonusIssue", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class SubReason {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SubReason[] $VALUES;
        public static final SubReason Maturity = new SubReason("Maturity", 0);
        public static final SubReason PartialMaturity = new SubReason("PartialMaturity", 1);
        public static final SubReason EarlyMaturity = new SubReason("EarlyMaturity", 2);
        public static final SubReason StockSplit = new SubReason("StockSplit", 3);
        public static final SubReason ReverseStockSplit = new SubReason("ReverseStockSplit", 4);
        public static final SubReason Merger = new SubReason("Merger", 5);
        public static final SubReason CapitalIncrease = new SubReason("CapitalIncrease", 6);
        public static final SubReason Delisting = new SubReason("Delisting", 7);
        public static final SubReason RepurchaseOffer = new SubReason("RepurchaseOffer", 8);
        public static final SubReason TenderOffer = new SubReason("TenderOffer", 9);
        public static final SubReason BonusIssue = new SubReason("BonusIssue", 10);

        private static final /* synthetic */ SubReason[] $values() {
            return new SubReason[]{Maturity, PartialMaturity, EarlyMaturity, StockSplit, ReverseStockSplit, Merger, CapitalIncrease, Delisting, RepurchaseOffer, TenderOffer, BonusIssue};
        }

        public static EnumEntries<SubReason> getEntries() {
            return $ENTRIES;
        }

        public static SubReason valueOf(String str) {
            return (SubReason) Enum.valueOf(SubReason.class, str);
        }

        public static SubReason[] values() {
            return (SubReason[]) $VALUES.clone();
        }

        private SubReason(String str, int i) {
        }

        static {
            SubReason[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
