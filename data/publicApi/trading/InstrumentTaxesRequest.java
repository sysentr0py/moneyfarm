package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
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

/* compiled from: InstrumentTaxesRequest.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002:;B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eBW\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\fHÆ\u0003JG\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0010HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001J%\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\b9R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\"R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0015\u001a\u0004\b$\u0010%¨\u0006<"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesRequest;", "", "portfolioId", "", "instrumentId", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "Lcom/moneyfarm/data/publicApi/trading/TradingType;", "orderSide", "Lcom/moneyfarm/data/publicApi/trading/TradingSide;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Lcom/moneyfarm/data/publicApi/trading/TradingAmount;", "limitPrice", "Ljava/math/BigDecimal;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingType;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Ljava/math/BigDecimal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingType;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Ljava/math/BigDecimal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPortfolioId$annotations", "()V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentId$annotations", "getInstrumentId", "getOrderType$annotations", "getOrderType", "()Lcom/moneyfarm/data/publicApi/trading/TradingType;", "getOrderSide$annotations", "getOrderSide", "()Lcom/moneyfarm/data/publicApi/trading/TradingSide;", "getAmount$annotations", "getAmount", "()Lcom/moneyfarm/data/publicApi/trading/TradingAmount;", "getLimitPrice$annotations", "getLimitPrice", "()Ljava/math/BigDecimal;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class InstrumentTaxesRequest {

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    private final TradingAmount amount;

    @SerializedName("instrumentId")
    private final String instrumentId;

    @SerializedName("limitPrice")
    private final BigDecimal limitPrice;

    @SerializedName("orderSide")
    private final TradingSide orderSide;

    @SerializedName(InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE)
    private final TradingType orderType;

    @SerializedName("portfolioId")
    private final String portfolioId;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTaxesRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = InstrumentTaxesRequest._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTaxesRequest$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = InstrumentTaxesRequest._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTaxesRequest$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = InstrumentTaxesRequest._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.TradingType", TradingType.values(), new String[]{"market", "limit"}, new Annotation[][]{null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.TradingSide", TradingSide.values(), new String[]{"buy", "sell"}, new Annotation[][]{null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ InstrumentTaxesRequest copy$default(InstrumentTaxesRequest instrumentTaxesRequest, String str, String str2, TradingType tradingType, TradingSide tradingSide, TradingAmount tradingAmount, BigDecimal bigDecimal, int i, Object obj) {
        if ((i & 1) != 0) {
            str = instrumentTaxesRequest.portfolioId;
        }
        if ((i & 2) != 0) {
            str2 = instrumentTaxesRequest.instrumentId;
        }
        if ((i & 4) != 0) {
            tradingType = instrumentTaxesRequest.orderType;
        }
        if ((i & 8) != 0) {
            tradingSide = instrumentTaxesRequest.orderSide;
        }
        if ((i & 16) != 0) {
            tradingAmount = instrumentTaxesRequest.amount;
        }
        if ((i & 32) != 0) {
            bigDecimal = instrumentTaxesRequest.limitPrice;
        }
        TradingAmount tradingAmount2 = tradingAmount;
        BigDecimal bigDecimal2 = bigDecimal;
        return instrumentTaxesRequest.copy(str, str2, tradingType, tradingSide, tradingAmount2, bigDecimal2);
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

    @SerialName("orderSide")
    public static /* synthetic */ void getOrderSide$annotations() {
    }

    @SerialName(InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE)
    public static /* synthetic */ void getOrderType$annotations() {
    }

    @SerialName("portfolioId")
    public static /* synthetic */ void getPortfolioId$annotations() {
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
    public final TradingSide getOrderSide() {
        return this.orderSide;
    }

    /* renamed from: component5, reason: from getter */
    public final TradingAmount getAmount() {
        return this.amount;
    }

    /* renamed from: component6, reason: from getter */
    public final BigDecimal getLimitPrice() {
        return this.limitPrice;
    }

    public final InstrumentTaxesRequest copy(String portfolioId, String instrumentId, TradingType orderType, TradingSide orderSide, TradingAmount amount, BigDecimal limitPrice) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        Intrinsics.checkNotNullParameter(orderSide, "orderSide");
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new InstrumentTaxesRequest(portfolioId, instrumentId, orderType, orderSide, amount, limitPrice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentTaxesRequest)) {
            return false;
        }
        InstrumentTaxesRequest instrumentTaxesRequest = (InstrumentTaxesRequest) other;
        return Intrinsics.areEqual(this.portfolioId, instrumentTaxesRequest.portfolioId) && Intrinsics.areEqual(this.instrumentId, instrumentTaxesRequest.instrumentId) && this.orderType == instrumentTaxesRequest.orderType && this.orderSide == instrumentTaxesRequest.orderSide && Intrinsics.areEqual(this.amount, instrumentTaxesRequest.amount) && Intrinsics.areEqual(this.limitPrice, instrumentTaxesRequest.limitPrice);
    }

    public int hashCode() {
        int hashCode = ((((((((this.portfolioId.hashCode() * 31) + this.instrumentId.hashCode()) * 31) + this.orderType.hashCode()) * 31) + this.orderSide.hashCode()) * 31) + this.amount.hashCode()) * 31;
        BigDecimal bigDecimal = this.limitPrice;
        return hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode());
    }

    public String toString() {
        return "InstrumentTaxesRequest(portfolioId=" + this.portfolioId + ", instrumentId=" + this.instrumentId + ", orderType=" + this.orderType + ", orderSide=" + this.orderSide + ", amount=" + this.amount + ", limitPrice=" + this.limitPrice + ")";
    }

    /* compiled from: InstrumentTaxesRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<InstrumentTaxesRequest> serializer() {
            return InstrumentTaxesRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InstrumentTaxesRequest(int i, String str, String str2, TradingType tradingType, TradingSide tradingSide, TradingAmount tradingAmount, BigDecimal bigDecimal, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, InstrumentTaxesRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.portfolioId = str;
        this.instrumentId = str2;
        this.orderType = tradingType;
        this.orderSide = tradingSide;
        this.amount = tradingAmount;
        this.limitPrice = bigDecimal;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(InstrumentTaxesRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.portfolioId);
        output.encodeStringElement(serialDesc, 1, self.instrumentId);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.orderType);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.orderSide);
        output.encodeSerializableElement(serialDesc, 4, TradingAmount$$serializer.INSTANCE, self.amount);
        output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.limitPrice);
    }

    public InstrumentTaxesRequest(String portfolioId, String instrumentId, TradingType orderType, TradingSide orderSide, TradingAmount amount, BigDecimal bigDecimal) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        Intrinsics.checkNotNullParameter(orderSide, "orderSide");
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.portfolioId = portfolioId;
        this.instrumentId = instrumentId;
        this.orderType = orderType;
        this.orderSide = orderSide;
        this.amount = amount;
        this.limitPrice = bigDecimal;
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

    public final TradingSide getOrderSide() {
        return this.orderSide;
    }

    public final TradingAmount getAmount() {
        return this.amount;
    }

    public final BigDecimal getLimitPrice() {
        return this.limitPrice;
    }
}
