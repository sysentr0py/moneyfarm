package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: TradingOrderRequest.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 E2\u00020\u0001:\u0002DEBK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010Bk\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u000f\u0010\u0015J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\nHÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010'J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003Jb\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0012HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001J%\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0001¢\u0006\u0002\bCR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010!R\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010$R \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010(\u0012\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010'R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b)\u0010\u0017\u001a\u0004\b*\u0010\u0019R\u001c\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u0017\u001a\u0004\b,\u0010\u0019¨\u0006F"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingOrderRequest;", "", "instrumentId", "", "portfolioId", "side", "Lcom/moneyfarm/data/publicApi/trading/TradingSide;", "type", "Lcom/moneyfarm/data/publicApi/trading/TradingType;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Lcom/moneyfarm/data/publicApi/trading/TradingAmount;", "limitPrice", "", "expiresOn", "timeInForce", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Lcom/moneyfarm/data/publicApi/trading/TradingType;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Lcom/moneyfarm/data/publicApi/trading/TradingType;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInstrumentId$annotations", "()V", "getInstrumentId", "()Ljava/lang/String;", "getPortfolioId$annotations", "getPortfolioId", "getSide$annotations", "getSide", "()Lcom/moneyfarm/data/publicApi/trading/TradingSide;", "getType$annotations", "getType", "()Lcom/moneyfarm/data/publicApi/trading/TradingType;", "getAmount$annotations", "getAmount", "()Lcom/moneyfarm/data/publicApi/trading/TradingAmount;", "getLimitPrice$annotations", "getLimitPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getExpiresOn$annotations", "getExpiresOn", "getTimeInForce$annotations", "getTimeInForce", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Lcom/moneyfarm/data/publicApi/trading/TradingType;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)Lcom/moneyfarm/data/publicApi/trading/TradingOrderRequest;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class TradingOrderRequest {

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    private final TradingAmount amount;

    @SerializedName("expiresOn")
    private final String expiresOn;

    @SerializedName("instrumentId")
    private final String instrumentId;

    @SerializedName("limitPrice")
    private final Double limitPrice;

    @SerializedName("portfolioId")
    private final String portfolioId;

    @SerializedName("side")
    private final TradingSide side;

    @SerializedName("timeInForce")
    private final String timeInForce;

    @SerializedName("type")
    private final TradingType type;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.TradingOrderRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = TradingOrderRequest._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.TradingOrderRequest$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = TradingOrderRequest._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.TradingSide", TradingSide.values(), new String[]{"buy", "sell"}, new Annotation[][]{null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.TradingType", TradingType.values(), new String[]{"market", "limit"}, new Annotation[][]{null, null}, null);
    }

    public static /* synthetic */ TradingOrderRequest copy$default(TradingOrderRequest tradingOrderRequest, String str, String str2, TradingSide tradingSide, TradingType tradingType, TradingAmount tradingAmount, Double d, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tradingOrderRequest.instrumentId;
        }
        if ((i & 2) != 0) {
            str2 = tradingOrderRequest.portfolioId;
        }
        if ((i & 4) != 0) {
            tradingSide = tradingOrderRequest.side;
        }
        if ((i & 8) != 0) {
            tradingType = tradingOrderRequest.type;
        }
        if ((i & 16) != 0) {
            tradingAmount = tradingOrderRequest.amount;
        }
        if ((i & 32) != 0) {
            d = tradingOrderRequest.limitPrice;
        }
        if ((i & 64) != 0) {
            str3 = tradingOrderRequest.expiresOn;
        }
        if ((i & 128) != 0) {
            str4 = tradingOrderRequest.timeInForce;
        }
        String str5 = str3;
        String str6 = str4;
        TradingAmount tradingAmount2 = tradingAmount;
        Double d2 = d;
        return tradingOrderRequest.copy(str, str2, tradingSide, tradingType, tradingAmount2, d2, str5, str6);
    }

    @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    public static /* synthetic */ void getAmount$annotations() {
    }

    @SerialName("expiresOn")
    public static /* synthetic */ void getExpiresOn$annotations() {
    }

    @SerialName("instrumentId")
    public static /* synthetic */ void getInstrumentId$annotations() {
    }

    @SerialName("limitPrice")
    public static /* synthetic */ void getLimitPrice$annotations() {
    }

    @SerialName("portfolioId")
    public static /* synthetic */ void getPortfolioId$annotations() {
    }

    @SerialName("side")
    public static /* synthetic */ void getSide$annotations() {
    }

    @SerialName("timeInForce")
    public static /* synthetic */ void getTimeInForce$annotations() {
    }

    @SerialName("type")
    public static /* synthetic */ void getType$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getInstrumentId() {
        return this.instrumentId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component3, reason: from getter */
    public final TradingSide getSide() {
        return this.side;
    }

    /* renamed from: component4, reason: from getter */
    public final TradingType getType() {
        return this.type;
    }

    /* renamed from: component5, reason: from getter */
    public final TradingAmount getAmount() {
        return this.amount;
    }

    /* renamed from: component6, reason: from getter */
    public final Double getLimitPrice() {
        return this.limitPrice;
    }

    /* renamed from: component7, reason: from getter */
    public final String getExpiresOn() {
        return this.expiresOn;
    }

    /* renamed from: component8, reason: from getter */
    public final String getTimeInForce() {
        return this.timeInForce;
    }

    public final TradingOrderRequest copy(String instrumentId, String portfolioId, TradingSide side, TradingType type, TradingAmount amount, Double limitPrice, String expiresOn, String timeInForce) {
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(timeInForce, "timeInForce");
        return new TradingOrderRequest(instrumentId, portfolioId, side, type, amount, limitPrice, expiresOn, timeInForce);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingOrderRequest)) {
            return false;
        }
        TradingOrderRequest tradingOrderRequest = (TradingOrderRequest) other;
        return Intrinsics.areEqual(this.instrumentId, tradingOrderRequest.instrumentId) && Intrinsics.areEqual(this.portfolioId, tradingOrderRequest.portfolioId) && this.side == tradingOrderRequest.side && this.type == tradingOrderRequest.type && Intrinsics.areEqual(this.amount, tradingOrderRequest.amount) && Intrinsics.areEqual((Object) this.limitPrice, (Object) tradingOrderRequest.limitPrice) && Intrinsics.areEqual(this.expiresOn, tradingOrderRequest.expiresOn) && Intrinsics.areEqual(this.timeInForce, tradingOrderRequest.timeInForce);
    }

    public int hashCode() {
        int hashCode = ((((((((this.instrumentId.hashCode() * 31) + this.portfolioId.hashCode()) * 31) + this.side.hashCode()) * 31) + this.type.hashCode()) * 31) + this.amount.hashCode()) * 31;
        Double d = this.limitPrice;
        int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.expiresOn;
        return ((hashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.timeInForce.hashCode();
    }

    public String toString() {
        return "TradingOrderRequest(instrumentId=" + this.instrumentId + ", portfolioId=" + this.portfolioId + ", side=" + this.side + ", type=" + this.type + ", amount=" + this.amount + ", limitPrice=" + this.limitPrice + ", expiresOn=" + this.expiresOn + ", timeInForce=" + this.timeInForce + ")";
    }

    /* compiled from: TradingOrderRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingOrderRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TradingOrderRequest> serializer() {
            return TradingOrderRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TradingOrderRequest(int i, String str, String str2, TradingSide tradingSide, TradingType tradingType, TradingAmount tradingAmount, Double d, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (255 != (i & 255)) {
            PluginExceptionsKt.throwMissingFieldException(i, 255, TradingOrderRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.instrumentId = str;
        this.portfolioId = str2;
        this.side = tradingSide;
        this.type = tradingType;
        this.amount = tradingAmount;
        this.limitPrice = d;
        this.expiresOn = str3;
        this.timeInForce = str4;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(TradingOrderRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.instrumentId);
        output.encodeStringElement(serialDesc, 1, self.portfolioId);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.side);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.type);
        output.encodeSerializableElement(serialDesc, 4, TradingAmount$$serializer.INSTANCE, self.amount);
        output.encodeNullableSerializableElement(serialDesc, 5, DoubleSerializer.INSTANCE, self.limitPrice);
        output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.expiresOn);
        output.encodeStringElement(serialDesc, 7, self.timeInForce);
    }

    public TradingOrderRequest(String instrumentId, String portfolioId, TradingSide side, TradingType type, TradingAmount amount, Double d, String str, String timeInForce) {
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(timeInForce, "timeInForce");
        this.instrumentId = instrumentId;
        this.portfolioId = portfolioId;
        this.side = side;
        this.type = type;
        this.amount = amount;
        this.limitPrice = d;
        this.expiresOn = str;
        this.timeInForce = timeInForce;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final TradingSide getSide() {
        return this.side;
    }

    public final TradingType getType() {
        return this.type;
    }

    public final TradingAmount getAmount() {
        return this.amount;
    }

    public final Double getLimitPrice() {
        return this.limitPrice;
    }

    public final String getExpiresOn() {
        return this.expiresOn;
    }

    public final String getTimeInForce() {
        return this.timeInForce;
    }
}
