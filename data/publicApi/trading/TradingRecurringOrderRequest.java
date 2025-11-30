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
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: TradingRecurringOrderRequest.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000278B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rBU\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003JE\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u000bHÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001J%\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0001¢\u0006\u0002\b6R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\"¨\u00069"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderRequest;", "", "portfolioId", "", "instrumentId", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Lcom/moneyfarm/data/publicApi/trading/TradingAmount;", "side", "Lcom/moneyfarm/data/publicApi/trading/TradingSide;", "timeInForce", "dayOfMonth", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Ljava/lang/String;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingAmount;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Ljava/lang/String;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPortfolioId$annotations", "()V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentId$annotations", "getInstrumentId", "getAmount$annotations", "getAmount", "()Lcom/moneyfarm/data/publicApi/trading/TradingAmount;", "getSide$annotations", "getSide", "()Lcom/moneyfarm/data/publicApi/trading/TradingSide;", "getTimeInForce$annotations", "getTimeInForce", "getDayOfMonth$annotations", "getDayOfMonth", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class TradingRecurringOrderRequest {

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    private final TradingAmount amount;

    @SerializedName("dayOfMonth")
    private final int dayOfMonth;

    @SerializedName("instrumentId")
    private final String instrumentId;

    @SerializedName("portfolioId")
    private final String portfolioId;

    @SerializedName("side")
    private final TradingSide side;

    @SerializedName("timeInForce")
    private final String timeInForce;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.TradingRecurringOrderRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = TradingRecurringOrderRequest._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.TradingSide", TradingSide.values(), new String[]{"buy", "sell"}, new Annotation[][]{null, null}, null);
    }

    public static /* synthetic */ TradingRecurringOrderRequest copy$default(TradingRecurringOrderRequest tradingRecurringOrderRequest, String str, String str2, TradingAmount tradingAmount, TradingSide tradingSide, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = tradingRecurringOrderRequest.portfolioId;
        }
        if ((i2 & 2) != 0) {
            str2 = tradingRecurringOrderRequest.instrumentId;
        }
        if ((i2 & 4) != 0) {
            tradingAmount = tradingRecurringOrderRequest.amount;
        }
        if ((i2 & 8) != 0) {
            tradingSide = tradingRecurringOrderRequest.side;
        }
        if ((i2 & 16) != 0) {
            str3 = tradingRecurringOrderRequest.timeInForce;
        }
        if ((i2 & 32) != 0) {
            i = tradingRecurringOrderRequest.dayOfMonth;
        }
        String str4 = str3;
        int i3 = i;
        return tradingRecurringOrderRequest.copy(str, str2, tradingAmount, tradingSide, str4, i3);
    }

    @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    public static /* synthetic */ void getAmount$annotations() {
    }

    @SerialName("dayOfMonth")
    public static /* synthetic */ void getDayOfMonth$annotations() {
    }

    @SerialName("instrumentId")
    public static /* synthetic */ void getInstrumentId$annotations() {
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

    /* renamed from: component1, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInstrumentId() {
        return this.instrumentId;
    }

    /* renamed from: component3, reason: from getter */
    public final TradingAmount getAmount() {
        return this.amount;
    }

    /* renamed from: component4, reason: from getter */
    public final TradingSide getSide() {
        return this.side;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTimeInForce() {
        return this.timeInForce;
    }

    /* renamed from: component6, reason: from getter */
    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }

    public final TradingRecurringOrderRequest copy(String portfolioId, String instrumentId, TradingAmount amount, TradingSide side, String timeInForce, int dayOfMonth) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(timeInForce, "timeInForce");
        return new TradingRecurringOrderRequest(portfolioId, instrumentId, amount, side, timeInForce, dayOfMonth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingRecurringOrderRequest)) {
            return false;
        }
        TradingRecurringOrderRequest tradingRecurringOrderRequest = (TradingRecurringOrderRequest) other;
        return Intrinsics.areEqual(this.portfolioId, tradingRecurringOrderRequest.portfolioId) && Intrinsics.areEqual(this.instrumentId, tradingRecurringOrderRequest.instrumentId) && Intrinsics.areEqual(this.amount, tradingRecurringOrderRequest.amount) && this.side == tradingRecurringOrderRequest.side && Intrinsics.areEqual(this.timeInForce, tradingRecurringOrderRequest.timeInForce) && this.dayOfMonth == tradingRecurringOrderRequest.dayOfMonth;
    }

    public int hashCode() {
        return (((((((((this.portfolioId.hashCode() * 31) + this.instrumentId.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.side.hashCode()) * 31) + this.timeInForce.hashCode()) * 31) + Integer.hashCode(this.dayOfMonth);
    }

    public String toString() {
        return "TradingRecurringOrderRequest(portfolioId=" + this.portfolioId + ", instrumentId=" + this.instrumentId + ", amount=" + this.amount + ", side=" + this.side + ", timeInForce=" + this.timeInForce + ", dayOfMonth=" + this.dayOfMonth + ")";
    }

    /* compiled from: TradingRecurringOrderRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TradingRecurringOrderRequest> serializer() {
            return TradingRecurringOrderRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TradingRecurringOrderRequest(int i, String str, String str2, TradingAmount tradingAmount, TradingSide tradingSide, String str3, int i2, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, TradingRecurringOrderRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.portfolioId = str;
        this.instrumentId = str2;
        this.amount = tradingAmount;
        this.side = tradingSide;
        this.timeInForce = str3;
        this.dayOfMonth = i2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(TradingRecurringOrderRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.portfolioId);
        output.encodeStringElement(serialDesc, 1, self.instrumentId);
        output.encodeSerializableElement(serialDesc, 2, TradingAmount$$serializer.INSTANCE, self.amount);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.side);
        output.encodeStringElement(serialDesc, 4, self.timeInForce);
        output.encodeIntElement(serialDesc, 5, self.dayOfMonth);
    }

    public TradingRecurringOrderRequest(String portfolioId, String instrumentId, TradingAmount amount, TradingSide side, String timeInForce, int i) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(timeInForce, "timeInForce");
        this.portfolioId = portfolioId;
        this.instrumentId = instrumentId;
        this.amount = amount;
        this.side = side;
        this.timeInForce = timeInForce;
        this.dayOfMonth = i;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final TradingAmount getAmount() {
        return this.amount;
    }

    public final TradingSide getSide() {
        return this.side;
    }

    public final String getTimeInForce() {
        return this.timeInForce;
    }

    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }
}
