package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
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

/* compiled from: EstimateFeesRequest.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0002@ABA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fBa\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0014J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001dJ\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003JV\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0011HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001J%\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0001¢\u0006\u0002\b?R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u001e\u0012\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010!R\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010$R\u001c\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0016\u001a\u0004\b&\u0010'R\u001c\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u0016\u001a\u0004\b)\u0010\u0018¨\u0006B"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/EstimateFeesRequest;", "", "portfolioId", "", "instrumentId", "limitPrice", "", "side", "Lcom/moneyfarm/data/publicApi/trading/TradingSide;", "type", "Lcom/moneyfarm/data/publicApi/trading/TradingType;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Lcom/moneyfarm/data/publicApi/trading/TradingAmount;", "orderCadence", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Lcom/moneyfarm/data/publicApi/trading/TradingType;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Lcom/moneyfarm/data/publicApi/trading/TradingType;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPortfolioId$annotations", "()V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentId$annotations", "getInstrumentId", "getLimitPrice$annotations", "getLimitPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getSide$annotations", "getSide", "()Lcom/moneyfarm/data/publicApi/trading/TradingSide;", "getType$annotations", "getType", "()Lcom/moneyfarm/data/publicApi/trading/TradingType;", "getAmount$annotations", "getAmount", "()Lcom/moneyfarm/data/publicApi/trading/TradingAmount;", "getOrderCadence$annotations", "getOrderCadence", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Lcom/moneyfarm/data/publicApi/trading/TradingType;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Ljava/lang/String;)Lcom/moneyfarm/data/publicApi/trading/EstimateFeesRequest;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class EstimateFeesRequest {

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    private final TradingAmount amount;

    @SerializedName("instrumentId")
    private final String instrumentId;

    @SerializedName("limitPrice")
    private final Double limitPrice;

    @SerializedName("orderCadence")
    private final String orderCadence;

    @SerializedName("portfolioId")
    private final String portfolioId;

    @SerializedName("side")
    private final TradingSide side;

    @SerializedName(InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE)
    private final TradingType type;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.EstimateFeesRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = EstimateFeesRequest._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.EstimateFeesRequest$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = EstimateFeesRequest._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.TradingSide", TradingSide.values(), new String[]{"buy", "sell"}, new Annotation[][]{null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.TradingType", TradingType.values(), new String[]{"market", "limit"}, new Annotation[][]{null, null}, null);
    }

    public static /* synthetic */ EstimateFeesRequest copy$default(EstimateFeesRequest estimateFeesRequest, String str, String str2, Double d, TradingSide tradingSide, TradingType tradingType, TradingAmount tradingAmount, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = estimateFeesRequest.portfolioId;
        }
        if ((i & 2) != 0) {
            str2 = estimateFeesRequest.instrumentId;
        }
        if ((i & 4) != 0) {
            d = estimateFeesRequest.limitPrice;
        }
        if ((i & 8) != 0) {
            tradingSide = estimateFeesRequest.side;
        }
        if ((i & 16) != 0) {
            tradingType = estimateFeesRequest.type;
        }
        if ((i & 32) != 0) {
            tradingAmount = estimateFeesRequest.amount;
        }
        if ((i & 64) != 0) {
            str3 = estimateFeesRequest.orderCadence;
        }
        TradingAmount tradingAmount2 = tradingAmount;
        String str4 = str3;
        TradingType tradingType2 = tradingType;
        Double d2 = d;
        return estimateFeesRequest.copy(str, str2, d2, tradingSide, tradingType2, tradingAmount2, str4);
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

    @SerialName("orderCadence")
    public static /* synthetic */ void getOrderCadence$annotations() {
    }

    @SerialName("portfolioId")
    public static /* synthetic */ void getPortfolioId$annotations() {
    }

    @SerialName("side")
    public static /* synthetic */ void getSide$annotations() {
    }

    @SerialName(InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE)
    public static /* synthetic */ void getType$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInstrumentId() {
        return this.instrumentId;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getLimitPrice() {
        return this.limitPrice;
    }

    /* renamed from: component4, reason: from getter */
    public final TradingSide getSide() {
        return this.side;
    }

    /* renamed from: component5, reason: from getter */
    public final TradingType getType() {
        return this.type;
    }

    /* renamed from: component6, reason: from getter */
    public final TradingAmount getAmount() {
        return this.amount;
    }

    /* renamed from: component7, reason: from getter */
    public final String getOrderCadence() {
        return this.orderCadence;
    }

    public final EstimateFeesRequest copy(String portfolioId, String instrumentId, Double limitPrice, TradingSide side, TradingType type, TradingAmount amount, String orderCadence) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(orderCadence, "orderCadence");
        return new EstimateFeesRequest(portfolioId, instrumentId, limitPrice, side, type, amount, orderCadence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EstimateFeesRequest)) {
            return false;
        }
        EstimateFeesRequest estimateFeesRequest = (EstimateFeesRequest) other;
        return Intrinsics.areEqual(this.portfolioId, estimateFeesRequest.portfolioId) && Intrinsics.areEqual(this.instrumentId, estimateFeesRequest.instrumentId) && Intrinsics.areEqual((Object) this.limitPrice, (Object) estimateFeesRequest.limitPrice) && this.side == estimateFeesRequest.side && this.type == estimateFeesRequest.type && Intrinsics.areEqual(this.amount, estimateFeesRequest.amount) && Intrinsics.areEqual(this.orderCadence, estimateFeesRequest.orderCadence);
    }

    public int hashCode() {
        int hashCode = ((this.portfolioId.hashCode() * 31) + this.instrumentId.hashCode()) * 31;
        Double d = this.limitPrice;
        return ((((((((hashCode + (d == null ? 0 : d.hashCode())) * 31) + this.side.hashCode()) * 31) + this.type.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.orderCadence.hashCode();
    }

    public String toString() {
        return "EstimateFeesRequest(portfolioId=" + this.portfolioId + ", instrumentId=" + this.instrumentId + ", limitPrice=" + this.limitPrice + ", side=" + this.side + ", type=" + this.type + ", amount=" + this.amount + ", orderCadence=" + this.orderCadence + ")";
    }

    /* compiled from: EstimateFeesRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/EstimateFeesRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/EstimateFeesRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<EstimateFeesRequest> serializer() {
            return EstimateFeesRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ EstimateFeesRequest(int i, String str, String str2, Double d, TradingSide tradingSide, TradingType tradingType, TradingAmount tradingAmount, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (127 != (i & 127)) {
            PluginExceptionsKt.throwMissingFieldException(i, 127, EstimateFeesRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.portfolioId = str;
        this.instrumentId = str2;
        this.limitPrice = d;
        this.side = tradingSide;
        this.type = tradingType;
        this.amount = tradingAmount;
        this.orderCadence = str3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(EstimateFeesRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.portfolioId);
        output.encodeStringElement(serialDesc, 1, self.instrumentId);
        output.encodeNullableSerializableElement(serialDesc, 2, DoubleSerializer.INSTANCE, self.limitPrice);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.side);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.type);
        output.encodeSerializableElement(serialDesc, 5, TradingAmount$$serializer.INSTANCE, self.amount);
        output.encodeStringElement(serialDesc, 6, self.orderCadence);
    }

    public EstimateFeesRequest(String portfolioId, String instrumentId, Double d, TradingSide side, TradingType type, TradingAmount amount, String orderCadence) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(orderCadence, "orderCadence");
        this.portfolioId = portfolioId;
        this.instrumentId = instrumentId;
        this.limitPrice = d;
        this.side = side;
        this.type = type;
        this.amount = amount;
        this.orderCadence = orderCadence;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final Double getLimitPrice() {
        return this.limitPrice;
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

    public final String getOrderCadence() {
        return this.orderCadence;
    }
}
