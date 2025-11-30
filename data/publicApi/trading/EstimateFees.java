package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: EstimateFees.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000223B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBI\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J?\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u000eHÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001J%\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0001¢\u0006\u0002\b1R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u001bR$\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u001e¨\u00064"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/EstimateFees;", "", "advisoryFee", "Lcom/moneyfarm/data/publicApi/trading/AdvisoryFee;", "tradingFee", "Lcom/moneyfarm/data/publicApi/trading/TradingFee;", "currencyConversionFee", "Lcom/moneyfarm/data/publicApi/trading/CurrencyConversionFeeDetails;", "marketFees", "", "Lcom/moneyfarm/data/publicApi/trading/MarketFeeDetail;", "<init>", "(Lcom/moneyfarm/data/publicApi/trading/AdvisoryFee;Lcom/moneyfarm/data/publicApi/trading/TradingFee;Lcom/moneyfarm/data/publicApi/trading/CurrencyConversionFeeDetails;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/trading/AdvisoryFee;Lcom/moneyfarm/data/publicApi/trading/TradingFee;Lcom/moneyfarm/data/publicApi/trading/CurrencyConversionFeeDetails;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAdvisoryFee$annotations", "()V", "getAdvisoryFee", "()Lcom/moneyfarm/data/publicApi/trading/AdvisoryFee;", "getTradingFee$annotations", "getTradingFee", "()Lcom/moneyfarm/data/publicApi/trading/TradingFee;", "getCurrencyConversionFee$annotations", "getCurrencyConversionFee", "()Lcom/moneyfarm/data/publicApi/trading/CurrencyConversionFeeDetails;", "getMarketFees$annotations", "getMarketFees", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class EstimateFees {

    @SerializedName("advisoryFee")
    private final AdvisoryFee advisoryFee;

    @SerializedName("currencyConversionFee")
    private final CurrencyConversionFeeDetails currencyConversionFee;

    @SerializedName("marketFees")
    private final List<MarketFeeDetail> marketFees;

    @SerializedName("tradingFee")
    private final TradingFee tradingFee;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.EstimateFees$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = EstimateFees._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(MarketFeeDetail$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EstimateFees copy$default(EstimateFees estimateFees, AdvisoryFee advisoryFee, TradingFee tradingFee, CurrencyConversionFeeDetails currencyConversionFeeDetails, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            advisoryFee = estimateFees.advisoryFee;
        }
        if ((i & 2) != 0) {
            tradingFee = estimateFees.tradingFee;
        }
        if ((i & 4) != 0) {
            currencyConversionFeeDetails = estimateFees.currencyConversionFee;
        }
        if ((i & 8) != 0) {
            list = estimateFees.marketFees;
        }
        return estimateFees.copy(advisoryFee, tradingFee, currencyConversionFeeDetails, list);
    }

    @SerialName("advisoryFee")
    public static /* synthetic */ void getAdvisoryFee$annotations() {
    }

    @SerialName("currencyConversionFee")
    public static /* synthetic */ void getCurrencyConversionFee$annotations() {
    }

    @SerialName("marketFees")
    public static /* synthetic */ void getMarketFees$annotations() {
    }

    @SerialName("tradingFee")
    public static /* synthetic */ void getTradingFee$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final AdvisoryFee getAdvisoryFee() {
        return this.advisoryFee;
    }

    /* renamed from: component2, reason: from getter */
    public final TradingFee getTradingFee() {
        return this.tradingFee;
    }

    /* renamed from: component3, reason: from getter */
    public final CurrencyConversionFeeDetails getCurrencyConversionFee() {
        return this.currencyConversionFee;
    }

    public final List<MarketFeeDetail> component4() {
        return this.marketFees;
    }

    public final EstimateFees copy(AdvisoryFee advisoryFee, TradingFee tradingFee, CurrencyConversionFeeDetails currencyConversionFee, List<MarketFeeDetail> marketFees) {
        return new EstimateFees(advisoryFee, tradingFee, currencyConversionFee, marketFees);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EstimateFees)) {
            return false;
        }
        EstimateFees estimateFees = (EstimateFees) other;
        return Intrinsics.areEqual(this.advisoryFee, estimateFees.advisoryFee) && Intrinsics.areEqual(this.tradingFee, estimateFees.tradingFee) && Intrinsics.areEqual(this.currencyConversionFee, estimateFees.currencyConversionFee) && Intrinsics.areEqual(this.marketFees, estimateFees.marketFees);
    }

    public int hashCode() {
        AdvisoryFee advisoryFee = this.advisoryFee;
        int hashCode = (advisoryFee == null ? 0 : advisoryFee.hashCode()) * 31;
        TradingFee tradingFee = this.tradingFee;
        int hashCode2 = (hashCode + (tradingFee == null ? 0 : tradingFee.hashCode())) * 31;
        CurrencyConversionFeeDetails currencyConversionFeeDetails = this.currencyConversionFee;
        int hashCode3 = (hashCode2 + (currencyConversionFeeDetails == null ? 0 : currencyConversionFeeDetails.hashCode())) * 31;
        List<MarketFeeDetail> list = this.marketFees;
        return hashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "EstimateFees(advisoryFee=" + this.advisoryFee + ", tradingFee=" + this.tradingFee + ", currencyConversionFee=" + this.currencyConversionFee + ", marketFees=" + this.marketFees + ")";
    }

    /* compiled from: EstimateFees.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/EstimateFees$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/EstimateFees;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<EstimateFees> serializer() {
            return EstimateFees$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ EstimateFees(int i, AdvisoryFee advisoryFee, TradingFee tradingFee, CurrencyConversionFeeDetails currencyConversionFeeDetails, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, EstimateFees$$serializer.INSTANCE.getDescriptor());
        }
        this.advisoryFee = advisoryFee;
        this.tradingFee = tradingFee;
        this.currencyConversionFee = currencyConversionFeeDetails;
        this.marketFees = list;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(EstimateFees self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeNullableSerializableElement(serialDesc, 0, AdvisoryFee$$serializer.INSTANCE, self.advisoryFee);
        output.encodeNullableSerializableElement(serialDesc, 1, TradingFee$$serializer.INSTANCE, self.tradingFee);
        output.encodeNullableSerializableElement(serialDesc, 2, CurrencyConversionFeeDetails$$serializer.INSTANCE, self.currencyConversionFee);
        output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.marketFees);
    }

    public EstimateFees(AdvisoryFee advisoryFee, TradingFee tradingFee, CurrencyConversionFeeDetails currencyConversionFeeDetails, List<MarketFeeDetail> list) {
        this.advisoryFee = advisoryFee;
        this.tradingFee = tradingFee;
        this.currencyConversionFee = currencyConversionFeeDetails;
        this.marketFees = list;
    }

    public final AdvisoryFee getAdvisoryFee() {
        return this.advisoryFee;
    }

    public final TradingFee getTradingFee() {
        return this.tradingFee;
    }

    public final CurrencyConversionFeeDetails getCurrencyConversionFee() {
        return this.currencyConversionFee;
    }

    public final List<MarketFeeDetail> getMarketFees() {
        return this.marketFees;
    }
}
