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

/* compiled from: TradingOrder.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 [2\u00020\u0001:\u0002Z[Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0015\u0010\u0016B\u009d\u0001\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0015\u0010\u001bJ\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0007HÆ\u0003J\t\u0010B\u001a\u00020\tHÆ\u0003J\t\u0010C\u001a\u00020\u000bHÆ\u0003J\t\u0010D\u001a\u00020\rHÆ\u0003J\u0010\u0010E\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u00102J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u00102J\u0096\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010LJ\u0013\u0010M\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010P\u001a\u00020\u0018HÖ\u0001J\t\u0010Q\u001a\u00020\u0003HÖ\u0001J%\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020\u00002\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020XH\u0001¢\u0006\u0002\bYR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010&R\u001c\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u001d\u001a\u0004\b(\u0010)R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u001d\u001a\u0004\b+\u0010,R\u001c\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b-\u0010\u001d\u001a\u0004\b.\u0010/R \u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u00103\u0012\u0004\b0\u0010\u001d\u001a\u0004\b1\u00102R\u001c\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b4\u0010\u001d\u001a\u0004\b5\u0010\u001fR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b6\u0010\u001d\u001a\u0004\b7\u0010\u001fR\u001c\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b8\u0010\u001d\u001a\u0004\b9\u0010\u001fR\u001c\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b:\u0010\u001d\u001a\u0004\b;\u0010\u001fR \u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u00103\u0012\u0004\b<\u0010\u001d\u001a\u0004\b=\u00102¨\u0006\\"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingOrder;", "", "id", "", "instrumentId", "portfolioId", "orderStatus", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderStatus;", "side", "Lcom/moneyfarm/data/publicApi/trading/TradingSide;", "type", "Lcom/moneyfarm/data/publicApi/trading/TradingType;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Lcom/moneyfarm/data/publicApi/trading/TradingAmount;", "limitPrice", "", "timeInForce", "expiresOn", "createdAt", "updatedAt", "fxRate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingOrderStatus;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Lcom/moneyfarm/data/publicApi/trading/TradingType;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingOrderStatus;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Lcom/moneyfarm/data/publicApi/trading/TradingType;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getInstrumentId$annotations", "getInstrumentId", "getPortfolioId$annotations", "getPortfolioId", "getOrderStatus$annotations", "getOrderStatus", "()Lcom/moneyfarm/data/publicApi/trading/TradingOrderStatus;", "getSide$annotations", "getSide", "()Lcom/moneyfarm/data/publicApi/trading/TradingSide;", "getType$annotations", "getType", "()Lcom/moneyfarm/data/publicApi/trading/TradingType;", "getAmount$annotations", "getAmount", "()Lcom/moneyfarm/data/publicApi/trading/TradingAmount;", "getLimitPrice$annotations", "getLimitPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getTimeInForce$annotations", "getTimeInForce", "getExpiresOn$annotations", "getExpiresOn", "getCreatedAt$annotations", "getCreatedAt", "getUpdatedAt$annotations", "getUpdatedAt", "getFxRate$annotations", "getFxRate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingOrderStatus;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Lcom/moneyfarm/data/publicApi/trading/TradingType;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/moneyfarm/data/publicApi/trading/TradingOrder;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class TradingOrder {

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    private final TradingAmount amount;

    @SerializedName("createdAt")
    private final String createdAt;

    @SerializedName("expiresOn")
    private final String expiresOn;

    @SerializedName("fxRate")
    private final Double fxRate;

    @SerializedName("id")
    private final String id;

    @SerializedName("instrumentId")
    private final String instrumentId;

    @SerializedName("limitPrice")
    private final Double limitPrice;

    @SerializedName("orderStatus")
    private final TradingOrderStatus orderStatus;

    @SerializedName("portfolioId")
    private final String portfolioId;

    @SerializedName("side")
    private final TradingSide side;

    @SerializedName("timeInForce")
    private final String timeInForce;

    @SerializedName("type")
    private final TradingType type;

    @SerializedName("updatedAt")
    private final String updatedAt;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.TradingOrder$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = TradingOrder._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.TradingOrder$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = TradingOrder._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null, null, null, null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.TradingSide", TradingSide.values(), new String[]{"buy", "sell"}, new Annotation[][]{null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.TradingType", TradingType.values(), new String[]{"market", "limit"}, new Annotation[][]{null, null}, null);
    }

    public static /* synthetic */ TradingOrder copy$default(TradingOrder tradingOrder, String str, String str2, String str3, TradingOrderStatus tradingOrderStatus, TradingSide tradingSide, TradingType tradingType, TradingAmount tradingAmount, Double d, String str4, String str5, String str6, String str7, Double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tradingOrder.id;
        }
        return tradingOrder.copy(str, (i & 2) != 0 ? tradingOrder.instrumentId : str2, (i & 4) != 0 ? tradingOrder.portfolioId : str3, (i & 8) != 0 ? tradingOrder.orderStatus : tradingOrderStatus, (i & 16) != 0 ? tradingOrder.side : tradingSide, (i & 32) != 0 ? tradingOrder.type : tradingType, (i & 64) != 0 ? tradingOrder.amount : tradingAmount, (i & 128) != 0 ? tradingOrder.limitPrice : d, (i & 256) != 0 ? tradingOrder.timeInForce : str4, (i & 512) != 0 ? tradingOrder.expiresOn : str5, (i & 1024) != 0 ? tradingOrder.createdAt : str6, (i & 2048) != 0 ? tradingOrder.updatedAt : str7, (i & 4096) != 0 ? tradingOrder.fxRate : d2);
    }

    @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    public static /* synthetic */ void getAmount$annotations() {
    }

    @SerialName("createdAt")
    public static /* synthetic */ void getCreatedAt$annotations() {
    }

    @SerialName("expiresOn")
    public static /* synthetic */ void getExpiresOn$annotations() {
    }

    @SerialName("fxRate")
    public static /* synthetic */ void getFxRate$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("instrumentId")
    public static /* synthetic */ void getInstrumentId$annotations() {
    }

    @SerialName("limitPrice")
    public static /* synthetic */ void getLimitPrice$annotations() {
    }

    @SerialName("orderStatus")
    public static /* synthetic */ void getOrderStatus$annotations() {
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

    @SerialName("updatedAt")
    public static /* synthetic */ void getUpdatedAt$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getExpiresOn() {
        return this.expiresOn;
    }

    /* renamed from: component11, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* renamed from: component12, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    /* renamed from: component13, reason: from getter */
    public final Double getFxRate() {
        return this.fxRate;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInstrumentId() {
        return this.instrumentId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component4, reason: from getter */
    public final TradingOrderStatus getOrderStatus() {
        return this.orderStatus;
    }

    /* renamed from: component5, reason: from getter */
    public final TradingSide getSide() {
        return this.side;
    }

    /* renamed from: component6, reason: from getter */
    public final TradingType getType() {
        return this.type;
    }

    /* renamed from: component7, reason: from getter */
    public final TradingAmount getAmount() {
        return this.amount;
    }

    /* renamed from: component8, reason: from getter */
    public final Double getLimitPrice() {
        return this.limitPrice;
    }

    /* renamed from: component9, reason: from getter */
    public final String getTimeInForce() {
        return this.timeInForce;
    }

    public final TradingOrder copy(String id, String instrumentId, String portfolioId, TradingOrderStatus orderStatus, TradingSide side, TradingType type, TradingAmount amount, Double limitPrice, String timeInForce, String expiresOn, String createdAt, String updatedAt, Double fxRate) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(orderStatus, "orderStatus");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(timeInForce, "timeInForce");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new TradingOrder(id, instrumentId, portfolioId, orderStatus, side, type, amount, limitPrice, timeInForce, expiresOn, createdAt, updatedAt, fxRate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingOrder)) {
            return false;
        }
        TradingOrder tradingOrder = (TradingOrder) other;
        return Intrinsics.areEqual(this.id, tradingOrder.id) && Intrinsics.areEqual(this.instrumentId, tradingOrder.instrumentId) && Intrinsics.areEqual(this.portfolioId, tradingOrder.portfolioId) && Intrinsics.areEqual(this.orderStatus, tradingOrder.orderStatus) && this.side == tradingOrder.side && this.type == tradingOrder.type && Intrinsics.areEqual(this.amount, tradingOrder.amount) && Intrinsics.areEqual((Object) this.limitPrice, (Object) tradingOrder.limitPrice) && Intrinsics.areEqual(this.timeInForce, tradingOrder.timeInForce) && Intrinsics.areEqual(this.expiresOn, tradingOrder.expiresOn) && Intrinsics.areEqual(this.createdAt, tradingOrder.createdAt) && Intrinsics.areEqual(this.updatedAt, tradingOrder.updatedAt) && Intrinsics.areEqual((Object) this.fxRate, (Object) tradingOrder.fxRate);
    }

    public int hashCode() {
        int hashCode = ((((((((((((this.id.hashCode() * 31) + this.instrumentId.hashCode()) * 31) + this.portfolioId.hashCode()) * 31) + this.orderStatus.hashCode()) * 31) + this.side.hashCode()) * 31) + this.type.hashCode()) * 31) + this.amount.hashCode()) * 31;
        Double d = this.limitPrice;
        int hashCode2 = (((hashCode + (d == null ? 0 : d.hashCode())) * 31) + this.timeInForce.hashCode()) * 31;
        String str = this.expiresOn;
        int hashCode3 = (((((hashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.createdAt.hashCode()) * 31) + this.updatedAt.hashCode()) * 31;
        Double d2 = this.fxRate;
        return hashCode3 + (d2 != null ? d2.hashCode() : 0);
    }

    public String toString() {
        return "TradingOrder(id=" + this.id + ", instrumentId=" + this.instrumentId + ", portfolioId=" + this.portfolioId + ", orderStatus=" + this.orderStatus + ", side=" + this.side + ", type=" + this.type + ", amount=" + this.amount + ", limitPrice=" + this.limitPrice + ", timeInForce=" + this.timeInForce + ", expiresOn=" + this.expiresOn + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", fxRate=" + this.fxRate + ")";
    }

    /* compiled from: TradingOrder.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingOrder$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/TradingOrder;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TradingOrder> serializer() {
            return TradingOrder$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TradingOrder(int i, String str, String str2, String str3, TradingOrderStatus tradingOrderStatus, TradingSide tradingSide, TradingType tradingType, TradingAmount tradingAmount, Double d, String str4, String str5, String str6, String str7, Double d2, SerializationConstructorMarker serializationConstructorMarker) {
        if (8191 != (i & 8191)) {
            PluginExceptionsKt.throwMissingFieldException(i, 8191, TradingOrder$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.instrumentId = str2;
        this.portfolioId = str3;
        this.orderStatus = tradingOrderStatus;
        this.side = tradingSide;
        this.type = tradingType;
        this.amount = tradingAmount;
        this.limitPrice = d;
        this.timeInForce = str4;
        this.expiresOn = str5;
        this.createdAt = str6;
        this.updatedAt = str7;
        this.fxRate = d2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(TradingOrder self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.instrumentId);
        output.encodeStringElement(serialDesc, 2, self.portfolioId);
        output.encodeSerializableElement(serialDesc, 3, TradingOrderStatus$$serializer.INSTANCE, self.orderStatus);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.side);
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.type);
        output.encodeSerializableElement(serialDesc, 6, TradingAmount$$serializer.INSTANCE, self.amount);
        output.encodeNullableSerializableElement(serialDesc, 7, DoubleSerializer.INSTANCE, self.limitPrice);
        output.encodeStringElement(serialDesc, 8, self.timeInForce);
        output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.expiresOn);
        output.encodeStringElement(serialDesc, 10, self.createdAt);
        output.encodeStringElement(serialDesc, 11, self.updatedAt);
        output.encodeNullableSerializableElement(serialDesc, 12, DoubleSerializer.INSTANCE, self.fxRate);
    }

    public TradingOrder(String id, String instrumentId, String portfolioId, TradingOrderStatus orderStatus, TradingSide side, TradingType type, TradingAmount amount, Double d, String timeInForce, String str, String createdAt, String updatedAt, Double d2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(orderStatus, "orderStatus");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(timeInForce, "timeInForce");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.id = id;
        this.instrumentId = instrumentId;
        this.portfolioId = portfolioId;
        this.orderStatus = orderStatus;
        this.side = side;
        this.type = type;
        this.amount = amount;
        this.limitPrice = d;
        this.timeInForce = timeInForce;
        this.expiresOn = str;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.fxRate = d2;
    }

    public final String getId() {
        return this.id;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final TradingOrderStatus getOrderStatus() {
        return this.orderStatus;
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

    public final String getTimeInForce() {
        return this.timeInForce;
    }

    public final String getExpiresOn() {
        return this.expiresOn;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final Double getFxRate() {
        return this.fxRate;
    }
}
