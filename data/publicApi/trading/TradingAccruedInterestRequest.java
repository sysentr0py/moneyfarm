package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: TradingAccruedInterestRequest.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000245B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001eJB\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\rHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001J%\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0001¢\u0006\u0002\b3R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u001bR \u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u001f\u0012\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u001e¨\u00066"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingAccruedInterestRequest;", "", "instrumentId", "", "side", "type", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Lcom/moneyfarm/data/publicApi/trading/TradingAmount;", "limitPrice", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Ljava/lang/Double;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Ljava/lang/Double;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInstrumentId$annotations", "()V", "getInstrumentId", "()Ljava/lang/String;", "getSide$annotations", "getSide", "getType$annotations", "getType", "getAmount$annotations", "getAmount", "()Lcom/moneyfarm/data/publicApi/trading/TradingAmount;", "getLimitPrice$annotations", "getLimitPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Ljava/lang/Double;)Lcom/moneyfarm/data/publicApi/trading/TradingAccruedInterestRequest;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class TradingAccruedInterestRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    private final TradingAmount amount;

    @SerializedName("instrumentId")
    private final String instrumentId;

    @SerializedName("limitPrice")
    private final Double limitPrice;

    @SerializedName("side")
    private final String side;

    @SerializedName("type")
    private final String type;

    public static /* synthetic */ TradingAccruedInterestRequest copy$default(TradingAccruedInterestRequest tradingAccruedInterestRequest, String str, String str2, String str3, TradingAmount tradingAmount, Double d, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tradingAccruedInterestRequest.instrumentId;
        }
        if ((i & 2) != 0) {
            str2 = tradingAccruedInterestRequest.side;
        }
        if ((i & 4) != 0) {
            str3 = tradingAccruedInterestRequest.type;
        }
        if ((i & 8) != 0) {
            tradingAmount = tradingAccruedInterestRequest.amount;
        }
        if ((i & 16) != 0) {
            d = tradingAccruedInterestRequest.limitPrice;
        }
        Double d2 = d;
        String str4 = str3;
        return tradingAccruedInterestRequest.copy(str, str2, str4, tradingAmount, d2);
    }

    @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    public static /* synthetic */ void getAmount$annotations() {
    }

    @SerialName("instrumentId")
    public static /* synthetic */ void getInstrumentId$annotations() {
    }

    @SerialName("limitPrice")
    public static /* synthetic */ void getLimitPrice$annotations() {
    }

    @SerialName("side")
    public static /* synthetic */ void getSide$annotations() {
    }

    @SerialName("type")
    public static /* synthetic */ void getType$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getInstrumentId() {
        return this.instrumentId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSide() {
        return this.side;
    }

    /* renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component4, reason: from getter */
    public final TradingAmount getAmount() {
        return this.amount;
    }

    /* renamed from: component5, reason: from getter */
    public final Double getLimitPrice() {
        return this.limitPrice;
    }

    public final TradingAccruedInterestRequest copy(String instrumentId, String side, String type, TradingAmount amount, Double limitPrice) {
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new TradingAccruedInterestRequest(instrumentId, side, type, amount, limitPrice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingAccruedInterestRequest)) {
            return false;
        }
        TradingAccruedInterestRequest tradingAccruedInterestRequest = (TradingAccruedInterestRequest) other;
        return Intrinsics.areEqual(this.instrumentId, tradingAccruedInterestRequest.instrumentId) && Intrinsics.areEqual(this.side, tradingAccruedInterestRequest.side) && Intrinsics.areEqual(this.type, tradingAccruedInterestRequest.type) && Intrinsics.areEqual(this.amount, tradingAccruedInterestRequest.amount) && Intrinsics.areEqual((Object) this.limitPrice, (Object) tradingAccruedInterestRequest.limitPrice);
    }

    public int hashCode() {
        int hashCode = ((((((this.instrumentId.hashCode() * 31) + this.side.hashCode()) * 31) + this.type.hashCode()) * 31) + this.amount.hashCode()) * 31;
        Double d = this.limitPrice;
        return hashCode + (d == null ? 0 : d.hashCode());
    }

    public String toString() {
        return "TradingAccruedInterestRequest(instrumentId=" + this.instrumentId + ", side=" + this.side + ", type=" + this.type + ", amount=" + this.amount + ", limitPrice=" + this.limitPrice + ")";
    }

    /* compiled from: TradingAccruedInterestRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingAccruedInterestRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/TradingAccruedInterestRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TradingAccruedInterestRequest> serializer() {
            return TradingAccruedInterestRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TradingAccruedInterestRequest(int i, String str, String str2, String str3, TradingAmount tradingAmount, Double d, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, TradingAccruedInterestRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.instrumentId = str;
        this.side = str2;
        this.type = str3;
        this.amount = tradingAmount;
        this.limitPrice = d;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(TradingAccruedInterestRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.instrumentId);
        output.encodeStringElement(serialDesc, 1, self.side);
        output.encodeStringElement(serialDesc, 2, self.type);
        output.encodeSerializableElement(serialDesc, 3, TradingAmount$$serializer.INSTANCE, self.amount);
        output.encodeNullableSerializableElement(serialDesc, 4, DoubleSerializer.INSTANCE, self.limitPrice);
    }

    public TradingAccruedInterestRequest(String instrumentId, String side, String type, TradingAmount amount, Double d) {
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.instrumentId = instrumentId;
        this.side = side;
        this.type = type;
        this.amount = amount;
        this.limitPrice = d;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final String getSide() {
        return this.side;
    }

    public final String getType() {
        return this.type;
    }

    public final TradingAmount getAmount() {
        return this.amount;
    }

    public final Double getLimitPrice() {
        return this.limitPrice;
    }
}
