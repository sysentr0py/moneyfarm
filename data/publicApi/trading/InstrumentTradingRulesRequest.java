package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: InstrumentTradingRulesRequest.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0002>?BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fBa\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0014J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003JQ\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u0011HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001J%\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00002\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0001¢\u0006\u0002\b=R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010 R\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010#R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010&R\u001c\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0016\u001a\u0004\b(\u0010\u0018¨\u0006@"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRulesRequest;", "", "portfolioId", "", "instrumentId", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "Lcom/moneyfarm/data/publicApi/trading/TradingType;", "amountType", "Lcom/moneyfarm/data/publicApi/trading/TradingAmountType;", "side", "Lcom/moneyfarm/data/publicApi/trading/TradingSide;", "limitPrice", "Ljava/math/BigDecimal;", "orderCadence", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingType;Lcom/moneyfarm/data/publicApi/trading/TradingAmountType;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Ljava/math/BigDecimal;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingType;Lcom/moneyfarm/data/publicApi/trading/TradingAmountType;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Ljava/math/BigDecimal;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPortfolioId$annotations", "()V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentId$annotations", "getInstrumentId", "getOrderType$annotations", "getOrderType", "()Lcom/moneyfarm/data/publicApi/trading/TradingType;", "getAmountType$annotations", "getAmountType", "()Lcom/moneyfarm/data/publicApi/trading/TradingAmountType;", "getSide$annotations", "getSide", "()Lcom/moneyfarm/data/publicApi/trading/TradingSide;", "getLimitPrice$annotations", "getLimitPrice", "()Ljava/math/BigDecimal;", "getOrderCadence$annotations", "getOrderCadence", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class InstrumentTradingRulesRequest {

    @SerializedName("amountType")
    private final TradingAmountType amountType;

    @SerializedName("instrumentId")
    private final String instrumentId;

    @SerializedName("limitPrice")
    private final BigDecimal limitPrice;

    @SerializedName("orderCadence")
    private final String orderCadence;

    @SerializedName(InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE)
    private final TradingType orderType;

    @SerializedName("portfolioId")
    private final String portfolioId;

    @SerializedName("side")
    private final TradingSide side;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTradingRulesRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = InstrumentTradingRulesRequest._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTradingRulesRequest$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = InstrumentTradingRulesRequest._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTradingRulesRequest$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = InstrumentTradingRulesRequest._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTradingRulesRequest$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = InstrumentTradingRulesRequest._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.TradingType", TradingType.values(), new String[]{"market", "limit"}, new Annotation[][]{null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.TradingAmountType", TradingAmountType.values(), new String[]{"quantity", "money"}, new Annotation[][]{null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.TradingSide", TradingSide.values(), new String[]{"buy", "sell"}, new Annotation[][]{null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ InstrumentTradingRulesRequest copy$default(InstrumentTradingRulesRequest instrumentTradingRulesRequest, String str, String str2, TradingType tradingType, TradingAmountType tradingAmountType, TradingSide tradingSide, BigDecimal bigDecimal, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = instrumentTradingRulesRequest.portfolioId;
        }
        if ((i & 2) != 0) {
            str2 = instrumentTradingRulesRequest.instrumentId;
        }
        if ((i & 4) != 0) {
            tradingType = instrumentTradingRulesRequest.orderType;
        }
        if ((i & 8) != 0) {
            tradingAmountType = instrumentTradingRulesRequest.amountType;
        }
        if ((i & 16) != 0) {
            tradingSide = instrumentTradingRulesRequest.side;
        }
        if ((i & 32) != 0) {
            bigDecimal = instrumentTradingRulesRequest.limitPrice;
        }
        if ((i & 64) != 0) {
            str3 = instrumentTradingRulesRequest.orderCadence;
        }
        BigDecimal bigDecimal2 = bigDecimal;
        String str4 = str3;
        TradingSide tradingSide2 = tradingSide;
        TradingType tradingType2 = tradingType;
        return instrumentTradingRulesRequest.copy(str, str2, tradingType2, tradingAmountType, tradingSide2, bigDecimal2, str4);
    }

    @SerialName("amountType")
    public static /* synthetic */ void getAmountType$annotations() {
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

    @SerialName(InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE)
    public static /* synthetic */ void getOrderType$annotations() {
    }

    @SerialName("portfolioId")
    public static /* synthetic */ void getPortfolioId$annotations() {
    }

    @SerialName("side")
    public static /* synthetic */ void getSide$annotations() {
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
    public final TradingType getOrderType() {
        return this.orderType;
    }

    /* renamed from: component4, reason: from getter */
    public final TradingAmountType getAmountType() {
        return this.amountType;
    }

    /* renamed from: component5, reason: from getter */
    public final TradingSide getSide() {
        return this.side;
    }

    /* renamed from: component6, reason: from getter */
    public final BigDecimal getLimitPrice() {
        return this.limitPrice;
    }

    /* renamed from: component7, reason: from getter */
    public final String getOrderCadence() {
        return this.orderCadence;
    }

    public final InstrumentTradingRulesRequest copy(String portfolioId, String instrumentId, TradingType orderType, TradingAmountType amountType, TradingSide side, BigDecimal limitPrice, String orderCadence) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        Intrinsics.checkNotNullParameter(amountType, "amountType");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(orderCadence, "orderCadence");
        return new InstrumentTradingRulesRequest(portfolioId, instrumentId, orderType, amountType, side, limitPrice, orderCadence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentTradingRulesRequest)) {
            return false;
        }
        InstrumentTradingRulesRequest instrumentTradingRulesRequest = (InstrumentTradingRulesRequest) other;
        return Intrinsics.areEqual(this.portfolioId, instrumentTradingRulesRequest.portfolioId) && Intrinsics.areEqual(this.instrumentId, instrumentTradingRulesRequest.instrumentId) && this.orderType == instrumentTradingRulesRequest.orderType && this.amountType == instrumentTradingRulesRequest.amountType && this.side == instrumentTradingRulesRequest.side && Intrinsics.areEqual(this.limitPrice, instrumentTradingRulesRequest.limitPrice) && Intrinsics.areEqual(this.orderCadence, instrumentTradingRulesRequest.orderCadence);
    }

    public int hashCode() {
        int hashCode = ((((((((this.portfolioId.hashCode() * 31) + this.instrumentId.hashCode()) * 31) + this.orderType.hashCode()) * 31) + this.amountType.hashCode()) * 31) + this.side.hashCode()) * 31;
        BigDecimal bigDecimal = this.limitPrice;
        return ((hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31) + this.orderCadence.hashCode();
    }

    public String toString() {
        return "InstrumentTradingRulesRequest(portfolioId=" + this.portfolioId + ", instrumentId=" + this.instrumentId + ", orderType=" + this.orderType + ", amountType=" + this.amountType + ", side=" + this.side + ", limitPrice=" + this.limitPrice + ", orderCadence=" + this.orderCadence + ")";
    }

    /* compiled from: InstrumentTradingRulesRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRulesRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRulesRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<InstrumentTradingRulesRequest> serializer() {
            return InstrumentTradingRulesRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InstrumentTradingRulesRequest(int i, String str, String str2, TradingType tradingType, TradingAmountType tradingAmountType, TradingSide tradingSide, BigDecimal bigDecimal, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (95 != (i & 95)) {
            PluginExceptionsKt.throwMissingFieldException(i, 95, InstrumentTradingRulesRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.portfolioId = str;
        this.instrumentId = str2;
        this.orderType = tradingType;
        this.amountType = tradingAmountType;
        this.side = tradingSide;
        if ((i & 32) == 0) {
            this.limitPrice = null;
        } else {
            this.limitPrice = bigDecimal;
        }
        this.orderCadence = str3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(InstrumentTradingRulesRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.portfolioId);
        output.encodeStringElement(serialDesc, 1, self.instrumentId);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.orderType);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.amountType);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.side);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.limitPrice != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.limitPrice);
        }
        output.encodeStringElement(serialDesc, 6, self.orderCadence);
    }

    public InstrumentTradingRulesRequest(String portfolioId, String instrumentId, TradingType orderType, TradingAmountType amountType, TradingSide side, BigDecimal bigDecimal, String orderCadence) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        Intrinsics.checkNotNullParameter(amountType, "amountType");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(orderCadence, "orderCadence");
        this.portfolioId = portfolioId;
        this.instrumentId = instrumentId;
        this.orderType = orderType;
        this.amountType = amountType;
        this.side = side;
        this.limitPrice = bigDecimal;
        this.orderCadence = orderCadence;
    }

    public /* synthetic */ InstrumentTradingRulesRequest(String str, String str2, TradingType tradingType, TradingAmountType tradingAmountType, TradingSide tradingSide, BigDecimal bigDecimal, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, tradingType, tradingAmountType, tradingSide, (i & 32) != 0 ? null : bigDecimal, str3);
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final TradingType getOrderType() {
        return this.orderType;
    }

    public final TradingAmountType getAmountType() {
        return this.amountType;
    }

    public final TradingSide getSide() {
        return this.side;
    }

    public final BigDecimal getLimitPrice() {
        return this.limitPrice;
    }

    public final String getOrderCadence() {
        return this.orderCadence;
    }
}
