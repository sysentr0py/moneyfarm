package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: TradingRecurringOrder.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 W2\u00020\u0001:\u0002VWBq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017B\u0097\u0001\b\u0010\u0012\u0006\u0010\u0018\u001a\u00020\u0014\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0016\u0010\u001bJ\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0006HÆ\u0003J\t\u0010?\u001a\u00020\bHÆ\u0003J\t\u0010@\u001a\u00020\nHÆ\u0003J\t\u0010A\u001a\u00020\fHÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\t\u0010F\u001a\u00020\u0014HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0089\u0001\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010I\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010L\u001a\u00020\u0014HÖ\u0001J\t\u0010M\u001a\u00020\u0003HÖ\u0001J%\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u00002\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020TH\u0001¢\u0006\u0002\bUR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010'R\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u001d\u001a\u0004\b)\u0010*R\u001c\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u001d\u001a\u0004\b,\u0010-R\u001c\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b.\u0010\u001d\u001a\u0004\b/\u0010\u001fR\u001c\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b0\u0010\u001d\u001a\u0004\b1\u0010\u001fR\u001c\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b2\u0010\u001d\u001a\u0004\b3\u0010\u001fR\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b4\u0010\u001d\u001a\u0004\b5\u00106R\u001c\u0010\u0013\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b7\u0010\u001d\u001a\u0004\b8\u00109R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b:\u0010\u001d\u001a\u0004\b;\u0010\u001f¨\u0006X"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrder;", "", "id", "", "portfolioId", "instrument", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderInstrument;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Lcom/moneyfarm/data/publicApi/trading/TradingAmount;", "side", "Lcom/moneyfarm/data/publicApi/trading/TradingSide;", "status", "Lcom/moneyfarm/data/publicApi/trading/RecurringOrderStatus;", "timeInForce", "createdAt", "updatedAt", "estimatedCosts", "", "Lcom/moneyfarm/data/publicApi/trading/TradingCost;", "dayOfMonth", "", "nextExecutionDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingOrderInstrument;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Lcom/moneyfarm/data/publicApi/trading/RecurringOrderStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingOrderInstrument;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Lcom/moneyfarm/data/publicApi/trading/RecurringOrderStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getPortfolioId$annotations", "getPortfolioId", "getInstrument$annotations", "getInstrument", "()Lcom/moneyfarm/data/publicApi/trading/TradingOrderInstrument;", "getAmount$annotations", "getAmount", "()Lcom/moneyfarm/data/publicApi/trading/TradingAmount;", "getSide$annotations", "getSide", "()Lcom/moneyfarm/data/publicApi/trading/TradingSide;", "getStatus$annotations", "getStatus", "()Lcom/moneyfarm/data/publicApi/trading/RecurringOrderStatus;", "getTimeInForce$annotations", "getTimeInForce", "getCreatedAt$annotations", "getCreatedAt", "getUpdatedAt$annotations", "getUpdatedAt", "getEstimatedCosts$annotations", "getEstimatedCosts", "()Ljava/util/List;", "getDayOfMonth$annotations", "getDayOfMonth", "()I", "getNextExecutionDate$annotations", "getNextExecutionDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class TradingRecurringOrder {

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    private final TradingAmount amount;

    @SerializedName("createdAt")
    private final String createdAt;

    @SerializedName("dayOfMonth")
    private final int dayOfMonth;

    @SerializedName("estimatedCosts")
    private final List<TradingCost> estimatedCosts;

    @SerializedName("id")
    private final String id;

    @SerializedName("instrument")
    private final TradingOrderInstrument instrument;

    @SerializedName("nextExecutionDate")
    private final String nextExecutionDate;

    @SerializedName("portfolioId")
    private final String portfolioId;

    @SerializedName("side")
    private final TradingSide side;

    @SerializedName("status")
    private final RecurringOrderStatus status;

    @SerializedName("timeInForce")
    private final String timeInForce;

    @SerializedName("updatedAt")
    private final String updatedAt;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.TradingRecurringOrder$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = TradingRecurringOrder._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.TradingRecurringOrder$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = TradingRecurringOrder._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.TradingRecurringOrder$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = TradingRecurringOrder._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.TradingSide", TradingSide.values(), new String[]{"buy", "sell"}, new Annotation[][]{null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.RecurringOrderStatus", RecurringOrderStatus.values(), new String[]{AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "cancelled"}, new Annotation[][]{null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(TradingCost$$serializer.INSTANCE);
    }

    public static /* synthetic */ TradingRecurringOrder copy$default(TradingRecurringOrder tradingRecurringOrder, String str, String str2, TradingOrderInstrument tradingOrderInstrument, TradingAmount tradingAmount, TradingSide tradingSide, RecurringOrderStatus recurringOrderStatus, String str3, String str4, String str5, List list, int i, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = tradingRecurringOrder.id;
        }
        if ((i2 & 2) != 0) {
            str2 = tradingRecurringOrder.portfolioId;
        }
        if ((i2 & 4) != 0) {
            tradingOrderInstrument = tradingRecurringOrder.instrument;
        }
        if ((i2 & 8) != 0) {
            tradingAmount = tradingRecurringOrder.amount;
        }
        if ((i2 & 16) != 0) {
            tradingSide = tradingRecurringOrder.side;
        }
        if ((i2 & 32) != 0) {
            recurringOrderStatus = tradingRecurringOrder.status;
        }
        if ((i2 & 64) != 0) {
            str3 = tradingRecurringOrder.timeInForce;
        }
        if ((i2 & 128) != 0) {
            str4 = tradingRecurringOrder.createdAt;
        }
        if ((i2 & 256) != 0) {
            str5 = tradingRecurringOrder.updatedAt;
        }
        if ((i2 & 512) != 0) {
            list = tradingRecurringOrder.estimatedCosts;
        }
        if ((i2 & 1024) != 0) {
            i = tradingRecurringOrder.dayOfMonth;
        }
        if ((i2 & 2048) != 0) {
            str6 = tradingRecurringOrder.nextExecutionDate;
        }
        int i3 = i;
        String str7 = str6;
        String str8 = str5;
        List list2 = list;
        String str9 = str3;
        String str10 = str4;
        TradingSide tradingSide2 = tradingSide;
        RecurringOrderStatus recurringOrderStatus2 = recurringOrderStatus;
        return tradingRecurringOrder.copy(str, str2, tradingOrderInstrument, tradingAmount, tradingSide2, recurringOrderStatus2, str9, str10, str8, list2, i3, str7);
    }

    @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    public static /* synthetic */ void getAmount$annotations() {
    }

    @SerialName("createdAt")
    public static /* synthetic */ void getCreatedAt$annotations() {
    }

    @SerialName("dayOfMonth")
    public static /* synthetic */ void getDayOfMonth$annotations() {
    }

    @SerialName("estimatedCosts")
    public static /* synthetic */ void getEstimatedCosts$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("instrument")
    public static /* synthetic */ void getInstrument$annotations() {
    }

    @SerialName("nextExecutionDate")
    public static /* synthetic */ void getNextExecutionDate$annotations() {
    }

    @SerialName("portfolioId")
    public static /* synthetic */ void getPortfolioId$annotations() {
    }

    @SerialName("side")
    public static /* synthetic */ void getSide$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    @SerialName("timeInForce")
    public static /* synthetic */ void getTimeInForce$annotations() {
    }

    @SerialName("updatedAt")
    public static /* synthetic */ void getUpdatedAt$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<TradingCost> component10() {
        return this.estimatedCosts;
    }

    /* renamed from: component11, reason: from getter */
    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }

    /* renamed from: component12, reason: from getter */
    public final String getNextExecutionDate() {
        return this.nextExecutionDate;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component3, reason: from getter */
    public final TradingOrderInstrument getInstrument() {
        return this.instrument;
    }

    /* renamed from: component4, reason: from getter */
    public final TradingAmount getAmount() {
        return this.amount;
    }

    /* renamed from: component5, reason: from getter */
    public final TradingSide getSide() {
        return this.side;
    }

    /* renamed from: component6, reason: from getter */
    public final RecurringOrderStatus getStatus() {
        return this.status;
    }

    /* renamed from: component7, reason: from getter */
    public final String getTimeInForce() {
        return this.timeInForce;
    }

    /* renamed from: component8, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* renamed from: component9, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final TradingRecurringOrder copy(String id, String portfolioId, TradingOrderInstrument instrument, TradingAmount amount, TradingSide side, RecurringOrderStatus status, String timeInForce, String createdAt, String updatedAt, List<TradingCost> estimatedCosts, int dayOfMonth, String nextExecutionDate) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(timeInForce, "timeInForce");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        Intrinsics.checkNotNullParameter(estimatedCosts, "estimatedCosts");
        return new TradingRecurringOrder(id, portfolioId, instrument, amount, side, status, timeInForce, createdAt, updatedAt, estimatedCosts, dayOfMonth, nextExecutionDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingRecurringOrder)) {
            return false;
        }
        TradingRecurringOrder tradingRecurringOrder = (TradingRecurringOrder) other;
        return Intrinsics.areEqual(this.id, tradingRecurringOrder.id) && Intrinsics.areEqual(this.portfolioId, tradingRecurringOrder.portfolioId) && Intrinsics.areEqual(this.instrument, tradingRecurringOrder.instrument) && Intrinsics.areEqual(this.amount, tradingRecurringOrder.amount) && this.side == tradingRecurringOrder.side && this.status == tradingRecurringOrder.status && Intrinsics.areEqual(this.timeInForce, tradingRecurringOrder.timeInForce) && Intrinsics.areEqual(this.createdAt, tradingRecurringOrder.createdAt) && Intrinsics.areEqual(this.updatedAt, tradingRecurringOrder.updatedAt) && Intrinsics.areEqual(this.estimatedCosts, tradingRecurringOrder.estimatedCosts) && this.dayOfMonth == tradingRecurringOrder.dayOfMonth && Intrinsics.areEqual(this.nextExecutionDate, tradingRecurringOrder.nextExecutionDate);
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((this.id.hashCode() * 31) + this.portfolioId.hashCode()) * 31) + this.instrument.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.side.hashCode()) * 31) + this.status.hashCode()) * 31) + this.timeInForce.hashCode()) * 31) + this.createdAt.hashCode()) * 31) + this.updatedAt.hashCode()) * 31) + this.estimatedCosts.hashCode()) * 31) + Integer.hashCode(this.dayOfMonth)) * 31;
        String str = this.nextExecutionDate;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "TradingRecurringOrder(id=" + this.id + ", portfolioId=" + this.portfolioId + ", instrument=" + this.instrument + ", amount=" + this.amount + ", side=" + this.side + ", status=" + this.status + ", timeInForce=" + this.timeInForce + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", estimatedCosts=" + this.estimatedCosts + ", dayOfMonth=" + this.dayOfMonth + ", nextExecutionDate=" + this.nextExecutionDate + ")";
    }

    /* compiled from: TradingRecurringOrder.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrder$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrder;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TradingRecurringOrder> serializer() {
            return TradingRecurringOrder$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TradingRecurringOrder(int i, String str, String str2, TradingOrderInstrument tradingOrderInstrument, TradingAmount tradingAmount, TradingSide tradingSide, RecurringOrderStatus recurringOrderStatus, String str3, String str4, String str5, List list, int i2, String str6, SerializationConstructorMarker serializationConstructorMarker) {
        if (2047 != (i & 2047)) {
            PluginExceptionsKt.throwMissingFieldException(i, 2047, TradingRecurringOrder$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.portfolioId = str2;
        this.instrument = tradingOrderInstrument;
        this.amount = tradingAmount;
        this.side = tradingSide;
        this.status = recurringOrderStatus;
        this.timeInForce = str3;
        this.createdAt = str4;
        this.updatedAt = str5;
        this.estimatedCosts = list;
        this.dayOfMonth = i2;
        if ((i & 2048) == 0) {
            this.nextExecutionDate = null;
        } else {
            this.nextExecutionDate = str6;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(TradingRecurringOrder self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.portfolioId);
        output.encodeSerializableElement(serialDesc, 2, TradingOrderInstrument$$serializer.INSTANCE, self.instrument);
        output.encodeSerializableElement(serialDesc, 3, TradingAmount$$serializer.INSTANCE, self.amount);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.side);
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.status);
        output.encodeStringElement(serialDesc, 6, self.timeInForce);
        output.encodeStringElement(serialDesc, 7, self.createdAt);
        output.encodeStringElement(serialDesc, 8, self.updatedAt);
        output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.estimatedCosts);
        output.encodeIntElement(serialDesc, 10, self.dayOfMonth);
        if (!output.shouldEncodeElementDefault(serialDesc, 11) && self.nextExecutionDate == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.nextExecutionDate);
    }

    public TradingRecurringOrder(String id, String portfolioId, TradingOrderInstrument instrument, TradingAmount amount, TradingSide side, RecurringOrderStatus status, String timeInForce, String createdAt, String updatedAt, List<TradingCost> estimatedCosts, int i, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(timeInForce, "timeInForce");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        Intrinsics.checkNotNullParameter(estimatedCosts, "estimatedCosts");
        this.id = id;
        this.portfolioId = portfolioId;
        this.instrument = instrument;
        this.amount = amount;
        this.side = side;
        this.status = status;
        this.timeInForce = timeInForce;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.estimatedCosts = estimatedCosts;
        this.dayOfMonth = i;
        this.nextExecutionDate = str;
    }

    public /* synthetic */ TradingRecurringOrder(String str, String str2, TradingOrderInstrument tradingOrderInstrument, TradingAmount tradingAmount, TradingSide tradingSide, RecurringOrderStatus recurringOrderStatus, String str3, String str4, String str5, List list, int i, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, tradingOrderInstrument, tradingAmount, tradingSide, recurringOrderStatus, str3, str4, str5, list, i, (i2 & 2048) != 0 ? null : str6);
    }

    public final String getId() {
        return this.id;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final TradingOrderInstrument getInstrument() {
        return this.instrument;
    }

    public final TradingAmount getAmount() {
        return this.amount;
    }

    public final TradingSide getSide() {
        return this.side;
    }

    public final RecurringOrderStatus getStatus() {
        return this.status;
    }

    public final String getTimeInForce() {
        return this.timeInForce;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final List<TradingCost> getEstimatedCosts() {
        return this.estimatedCosts;
    }

    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }

    public final String getNextExecutionDate() {
        return this.nextExecutionDate;
    }
}
