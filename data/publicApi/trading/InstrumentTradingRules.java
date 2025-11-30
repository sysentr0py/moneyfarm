package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.trading.InstrumentTradingRules;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.math.BigDecimal;
import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: InstrumentTradingRules.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 02\u00020\u0001:\u0003./0B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J1\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\fHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u001b¨\u00061"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules;", "", "currency", "", "tradableCash", "Ljava/math/BigDecimal;", "unsettledCash", "amountRule", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule;", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCurrency$annotations", "()V", "getCurrency", "()Ljava/lang/String;", "getTradableCash$annotations", "getTradableCash", "()Ljava/math/BigDecimal;", "getUnsettledCash$annotations", "getUnsettledCash", "getAmountRule$annotations", "getAmountRule", "()Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "AmountRule", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class InstrumentTradingRules {

    @SerializedName("amountRule")
    private final AmountRule amountRule;

    @SerializedName("currency")
    private final String currency;

    @SerializedName("tradableCash")
    private final BigDecimal tradableCash;

    @SerializedName("unsettledCash")
    private final BigDecimal unsettledCash;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTradingRules$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = InstrumentTradingRules._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTradingRules$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = InstrumentTradingRules._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ InstrumentTradingRules copy$default(InstrumentTradingRules instrumentTradingRules, String str, BigDecimal bigDecimal, BigDecimal bigDecimal2, AmountRule amountRule, int i, Object obj) {
        if ((i & 1) != 0) {
            str = instrumentTradingRules.currency;
        }
        if ((i & 2) != 0) {
            bigDecimal = instrumentTradingRules.tradableCash;
        }
        if ((i & 4) != 0) {
            bigDecimal2 = instrumentTradingRules.unsettledCash;
        }
        if ((i & 8) != 0) {
            amountRule = instrumentTradingRules.amountRule;
        }
        return instrumentTradingRules.copy(str, bigDecimal, bigDecimal2, amountRule);
    }

    @SerialName("amountRule")
    public static /* synthetic */ void getAmountRule$annotations() {
    }

    @SerialName("currency")
    public static /* synthetic */ void getCurrency$annotations() {
    }

    @SerialName("tradableCash")
    public static /* synthetic */ void getTradableCash$annotations() {
    }

    @SerialName("unsettledCash")
    public static /* synthetic */ void getUnsettledCash$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getTradableCash() {
        return this.tradableCash;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getUnsettledCash() {
        return this.unsettledCash;
    }

    /* renamed from: component4, reason: from getter */
    public final AmountRule getAmountRule() {
        return this.amountRule;
    }

    public final InstrumentTradingRules copy(String currency, BigDecimal tradableCash, BigDecimal unsettledCash, AmountRule amountRule) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(tradableCash, "tradableCash");
        Intrinsics.checkNotNullParameter(unsettledCash, "unsettledCash");
        Intrinsics.checkNotNullParameter(amountRule, "amountRule");
        return new InstrumentTradingRules(currency, tradableCash, unsettledCash, amountRule);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentTradingRules)) {
            return false;
        }
        InstrumentTradingRules instrumentTradingRules = (InstrumentTradingRules) other;
        return Intrinsics.areEqual(this.currency, instrumentTradingRules.currency) && Intrinsics.areEqual(this.tradableCash, instrumentTradingRules.tradableCash) && Intrinsics.areEqual(this.unsettledCash, instrumentTradingRules.unsettledCash) && Intrinsics.areEqual(this.amountRule, instrumentTradingRules.amountRule);
    }

    public int hashCode() {
        return (((((this.currency.hashCode() * 31) + this.tradableCash.hashCode()) * 31) + this.unsettledCash.hashCode()) * 31) + this.amountRule.hashCode();
    }

    public String toString() {
        return "InstrumentTradingRules(currency=" + this.currency + ", tradableCash=" + this.tradableCash + ", unsettledCash=" + this.unsettledCash + ", amountRule=" + this.amountRule + ")";
    }

    /* compiled from: InstrumentTradingRules.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<InstrumentTradingRules> serializer() {
            return InstrumentTradingRules$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InstrumentTradingRules(int i, String str, BigDecimal bigDecimal, BigDecimal bigDecimal2, AmountRule amountRule, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, InstrumentTradingRules$$serializer.INSTANCE.getDescriptor());
        }
        this.currency = str;
        this.tradableCash = bigDecimal;
        this.unsettledCash = bigDecimal2;
        this.amountRule = amountRule;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(InstrumentTradingRules self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.currency);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.tradableCash);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.unsettledCash);
        output.encodeSerializableElement(serialDesc, 3, InstrumentTradingRules$AmountRule$$serializer.INSTANCE, self.amountRule);
    }

    public InstrumentTradingRules(String currency, BigDecimal tradableCash, BigDecimal unsettledCash, AmountRule amountRule) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(tradableCash, "tradableCash");
        Intrinsics.checkNotNullParameter(unsettledCash, "unsettledCash");
        Intrinsics.checkNotNullParameter(amountRule, "amountRule");
        this.currency = currency;
        this.tradableCash = tradableCash;
        this.unsettledCash = unsettledCash;
        this.amountRule = amountRule;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final BigDecimal getTradableCash() {
        return this.tradableCash;
    }

    public final BigDecimal getUnsettledCash() {
        return this.unsettledCash;
    }

    public final AmountRule getAmountRule() {
        return this.amountRule;
    }

    /* compiled from: InstrumentTradingRules.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 F2\u00020\u0001:\u0004CDEFBe\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010Bq\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0014J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jp\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u0006HÖ\u0001J\t\u00109\u001a\u00020:HÖ\u0001J%\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0001¢\u0006\u0002\bBR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u001e\u0012\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010!R$\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010$R\u001e\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0016\u001a\u0004\b&\u0010\u0018R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0016\u001a\u0004\b(\u0010\u0018R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b)\u0010\u0016\u001a\u0004\b*\u0010\u0018¨\u0006G"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule;", "", "minimum", "Ljava/math/BigDecimal;", "maximum", "fractionalPrecision", "", "volatilityReserve", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule$VolatilityReserve;", "costsBreakdown", "", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule$CostsBreakdownList;", "availableCashToInvest", "maximumAllowedInvestment", "maximumSuitableInvestment", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Integer;Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule$VolatilityReserve;Ljava/util/List;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Integer;Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule$VolatilityReserve;Ljava/util/List;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMinimum$annotations", "()V", "getMinimum", "()Ljava/math/BigDecimal;", "getMaximum$annotations", "getMaximum", "getFractionalPrecision$annotations", "getFractionalPrecision", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVolatilityReserve$annotations", "getVolatilityReserve", "()Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule$VolatilityReserve;", "getCostsBreakdown$annotations", "getCostsBreakdown", "()Ljava/util/List;", "getAvailableCashToInvest$annotations", "getAvailableCashToInvest", "getMaximumAllowedInvestment$annotations", "getMaximumAllowedInvestment", "getMaximumSuitableInvestment$annotations", "getMaximumSuitableInvestment", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Integer;Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule$VolatilityReserve;Ljava/util/List;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "CostsBreakdownList", "VolatilityReserve", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class AmountRule {

        @SerializedName("availableCashToInvest")
        private final BigDecimal availableCashToInvest;

        @SerializedName("costsBreakdown")
        private final List<CostsBreakdownList> costsBreakdown;

        @SerializedName("fractionalPrecision")
        private final Integer fractionalPrecision;

        @SerializedName("maximum")
        private final BigDecimal maximum;

        @SerializedName("maximumAllowedInvestment")
        private final BigDecimal maximumAllowedInvestment;

        @SerializedName("maximumSuitableInvestment")
        private final BigDecimal maximumSuitableInvestment;

        @SerializedName("minimum")
        private final BigDecimal minimum;

        @SerializedName("volatilityReserve")
        private final VolatilityReserve volatilityReserve;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTradingRules$AmountRule$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = InstrumentTradingRules.AmountRule._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTradingRules$AmountRule$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = InstrumentTradingRules.AmountRule._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            }
        }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTradingRules$AmountRule$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$1;
                _childSerializers$_anonymous_$1 = InstrumentTradingRules.AmountRule._childSerializers$_anonymous_$1();
                return _childSerializers$_anonymous_$1;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTradingRules$AmountRule$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$2;
                _childSerializers$_anonymous_$2 = InstrumentTradingRules.AmountRule._childSerializers$_anonymous_$2();
                return _childSerializers$_anonymous_$2;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTradingRules$AmountRule$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$3;
                _childSerializers$_anonymous_$3 = InstrumentTradingRules.AmountRule._childSerializers$_anonymous_$3();
                return _childSerializers$_anonymous_$3;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTradingRules$AmountRule$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$4;
                _childSerializers$_anonymous_$4 = InstrumentTradingRules.AmountRule._childSerializers$_anonymous_$4();
                return _childSerializers$_anonymous_$4;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
            return new ArrayListSerializer(InstrumentTradingRules$AmountRule$CostsBreakdownList$$serializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
        }

        public static /* synthetic */ AmountRule copy$default(AmountRule amountRule, BigDecimal bigDecimal, BigDecimal bigDecimal2, Integer num, VolatilityReserve volatilityReserve, List list, BigDecimal bigDecimal3, BigDecimal bigDecimal4, BigDecimal bigDecimal5, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = amountRule.minimum;
            }
            if ((i & 2) != 0) {
                bigDecimal2 = amountRule.maximum;
            }
            if ((i & 4) != 0) {
                num = amountRule.fractionalPrecision;
            }
            if ((i & 8) != 0) {
                volatilityReserve = amountRule.volatilityReserve;
            }
            if ((i & 16) != 0) {
                list = amountRule.costsBreakdown;
            }
            if ((i & 32) != 0) {
                bigDecimal3 = amountRule.availableCashToInvest;
            }
            if ((i & 64) != 0) {
                bigDecimal4 = amountRule.maximumAllowedInvestment;
            }
            if ((i & 128) != 0) {
                bigDecimal5 = amountRule.maximumSuitableInvestment;
            }
            BigDecimal bigDecimal6 = bigDecimal4;
            BigDecimal bigDecimal7 = bigDecimal5;
            List list2 = list;
            BigDecimal bigDecimal8 = bigDecimal3;
            return amountRule.copy(bigDecimal, bigDecimal2, num, volatilityReserve, list2, bigDecimal8, bigDecimal6, bigDecimal7);
        }

        @SerialName("availableCashToInvest")
        public static /* synthetic */ void getAvailableCashToInvest$annotations() {
        }

        @SerialName("costsBreakdown")
        public static /* synthetic */ void getCostsBreakdown$annotations() {
        }

        @SerialName("fractionalPrecision")
        public static /* synthetic */ void getFractionalPrecision$annotations() {
        }

        @SerialName("maximum")
        public static /* synthetic */ void getMaximum$annotations() {
        }

        @SerialName("maximumAllowedInvestment")
        public static /* synthetic */ void getMaximumAllowedInvestment$annotations() {
        }

        @SerialName("maximumSuitableInvestment")
        public static /* synthetic */ void getMaximumSuitableInvestment$annotations() {
        }

        @SerialName("minimum")
        public static /* synthetic */ void getMinimum$annotations() {
        }

        @SerialName("volatilityReserve")
        public static /* synthetic */ void getVolatilityReserve$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getMinimum() {
            return this.minimum;
        }

        /* renamed from: component2, reason: from getter */
        public final BigDecimal getMaximum() {
            return this.maximum;
        }

        /* renamed from: component3, reason: from getter */
        public final Integer getFractionalPrecision() {
            return this.fractionalPrecision;
        }

        /* renamed from: component4, reason: from getter */
        public final VolatilityReserve getVolatilityReserve() {
            return this.volatilityReserve;
        }

        public final List<CostsBreakdownList> component5() {
            return this.costsBreakdown;
        }

        /* renamed from: component6, reason: from getter */
        public final BigDecimal getAvailableCashToInvest() {
            return this.availableCashToInvest;
        }

        /* renamed from: component7, reason: from getter */
        public final BigDecimal getMaximumAllowedInvestment() {
            return this.maximumAllowedInvestment;
        }

        /* renamed from: component8, reason: from getter */
        public final BigDecimal getMaximumSuitableInvestment() {
            return this.maximumSuitableInvestment;
        }

        public final AmountRule copy(BigDecimal minimum, BigDecimal maximum, Integer fractionalPrecision, VolatilityReserve volatilityReserve, List<CostsBreakdownList> costsBreakdown, BigDecimal availableCashToInvest, BigDecimal maximumAllowedInvestment, BigDecimal maximumSuitableInvestment) {
            Intrinsics.checkNotNullParameter(minimum, "minimum");
            Intrinsics.checkNotNullParameter(maximum, "maximum");
            return new AmountRule(minimum, maximum, fractionalPrecision, volatilityReserve, costsBreakdown, availableCashToInvest, maximumAllowedInvestment, maximumSuitableInvestment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AmountRule)) {
                return false;
            }
            AmountRule amountRule = (AmountRule) other;
            return Intrinsics.areEqual(this.minimum, amountRule.minimum) && Intrinsics.areEqual(this.maximum, amountRule.maximum) && Intrinsics.areEqual(this.fractionalPrecision, amountRule.fractionalPrecision) && Intrinsics.areEqual(this.volatilityReserve, amountRule.volatilityReserve) && Intrinsics.areEqual(this.costsBreakdown, amountRule.costsBreakdown) && Intrinsics.areEqual(this.availableCashToInvest, amountRule.availableCashToInvest) && Intrinsics.areEqual(this.maximumAllowedInvestment, amountRule.maximumAllowedInvestment) && Intrinsics.areEqual(this.maximumSuitableInvestment, amountRule.maximumSuitableInvestment);
        }

        public int hashCode() {
            int hashCode = ((this.minimum.hashCode() * 31) + this.maximum.hashCode()) * 31;
            Integer num = this.fractionalPrecision;
            int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
            VolatilityReserve volatilityReserve = this.volatilityReserve;
            int hashCode3 = (hashCode2 + (volatilityReserve == null ? 0 : volatilityReserve.hashCode())) * 31;
            List<CostsBreakdownList> list = this.costsBreakdown;
            int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            BigDecimal bigDecimal = this.availableCashToInvest;
            int hashCode5 = (hashCode4 + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31;
            BigDecimal bigDecimal2 = this.maximumAllowedInvestment;
            int hashCode6 = (hashCode5 + (bigDecimal2 == null ? 0 : bigDecimal2.hashCode())) * 31;
            BigDecimal bigDecimal3 = this.maximumSuitableInvestment;
            return hashCode6 + (bigDecimal3 != null ? bigDecimal3.hashCode() : 0);
        }

        public String toString() {
            return "AmountRule(minimum=" + this.minimum + ", maximum=" + this.maximum + ", fractionalPrecision=" + this.fractionalPrecision + ", volatilityReserve=" + this.volatilityReserve + ", costsBreakdown=" + this.costsBreakdown + ", availableCashToInvest=" + this.availableCashToInvest + ", maximumAllowedInvestment=" + this.maximumAllowedInvestment + ", maximumSuitableInvestment=" + this.maximumSuitableInvestment + ")";
        }

        /* compiled from: InstrumentTradingRules.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<AmountRule> serializer() {
                return InstrumentTradingRules$AmountRule$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ AmountRule(int i, BigDecimal bigDecimal, BigDecimal bigDecimal2, Integer num, VolatilityReserve volatilityReserve, List list, BigDecimal bigDecimal3, BigDecimal bigDecimal4, BigDecimal bigDecimal5, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, InstrumentTradingRules$AmountRule$$serializer.INSTANCE.getDescriptor());
            }
            this.minimum = bigDecimal;
            this.maximum = bigDecimal2;
            if ((i & 4) == 0) {
                this.fractionalPrecision = null;
            } else {
                this.fractionalPrecision = num;
            }
            if ((i & 8) == 0) {
                this.volatilityReserve = null;
            } else {
                this.volatilityReserve = volatilityReserve;
            }
            if ((i & 16) == 0) {
                this.costsBreakdown = null;
            } else {
                this.costsBreakdown = list;
            }
            if ((i & 32) == 0) {
                this.availableCashToInvest = null;
            } else {
                this.availableCashToInvest = bigDecimal3;
            }
            if ((i & 64) == 0) {
                this.maximumAllowedInvestment = null;
            } else {
                this.maximumAllowedInvestment = bigDecimal4;
            }
            if ((i & 128) == 0) {
                this.maximumSuitableInvestment = null;
            } else {
                this.maximumSuitableInvestment = bigDecimal5;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(AmountRule self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.minimum);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.maximum);
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.fractionalPrecision != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.fractionalPrecision);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.volatilityReserve != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, InstrumentTradingRules$AmountRule$VolatilityReserve$$serializer.INSTANCE, self.volatilityReserve);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.costsBreakdown != null) {
                output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.costsBreakdown);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 5) || self.availableCashToInvest != null) {
                output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.availableCashToInvest);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 6) || self.maximumAllowedInvestment != null) {
                output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.maximumAllowedInvestment);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 7) && self.maximumSuitableInvestment == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.maximumSuitableInvestment);
        }

        public AmountRule(BigDecimal minimum, BigDecimal maximum, Integer num, VolatilityReserve volatilityReserve, List<CostsBreakdownList> list, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3) {
            Intrinsics.checkNotNullParameter(minimum, "minimum");
            Intrinsics.checkNotNullParameter(maximum, "maximum");
            this.minimum = minimum;
            this.maximum = maximum;
            this.fractionalPrecision = num;
            this.volatilityReserve = volatilityReserve;
            this.costsBreakdown = list;
            this.availableCashToInvest = bigDecimal;
            this.maximumAllowedInvestment = bigDecimal2;
            this.maximumSuitableInvestment = bigDecimal3;
        }

        public /* synthetic */ AmountRule(BigDecimal bigDecimal, BigDecimal bigDecimal2, Integer num, VolatilityReserve volatilityReserve, List list, BigDecimal bigDecimal3, BigDecimal bigDecimal4, BigDecimal bigDecimal5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bigDecimal, bigDecimal2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : volatilityReserve, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : bigDecimal3, (i & 64) != 0 ? null : bigDecimal4, (i & 128) != 0 ? null : bigDecimal5);
        }

        public final BigDecimal getMinimum() {
            return this.minimum;
        }

        public final BigDecimal getMaximum() {
            return this.maximum;
        }

        public final Integer getFractionalPrecision() {
            return this.fractionalPrecision;
        }

        public final VolatilityReserve getVolatilityReserve() {
            return this.volatilityReserve;
        }

        public final List<CostsBreakdownList> getCostsBreakdown() {
            return this.costsBreakdown;
        }

        public final BigDecimal getAvailableCashToInvest() {
            return this.availableCashToInvest;
        }

        public final BigDecimal getMaximumAllowedInvestment() {
            return this.maximumAllowedInvestment;
        }

        public final BigDecimal getMaximumSuitableInvestment() {
            return this.maximumSuitableInvestment;
        }

        /* compiled from: InstrumentTradingRules.kt */
        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006'"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule$CostsBreakdownList;", "", "type", "Lcom/moneyfarm/data/publicApi/trading/MarketFeeType;", "maximumAmount", "Ljava/math/BigDecimal;", "<init>", "(Lcom/moneyfarm/data/publicApi/trading/MarketFeeType;Ljava/math/BigDecimal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/trading/MarketFeeType;Ljava/math/BigDecimal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType$annotations", "()V", "getType", "()Lcom/moneyfarm/data/publicApi/trading/MarketFeeType;", "getMaximumAmount$annotations", "getMaximumAmount", "()Ljava/math/BigDecimal;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final /* data */ class CostsBreakdownList {

            @SerializedName("maximumAmount")
            private final BigDecimal maximumAmount;

            @SerializedName("type")
            private final MarketFeeType type;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTradingRules$AmountRule$CostsBreakdownList$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_;
                    _childSerializers$_anonymous_ = InstrumentTradingRules.AmountRule.CostsBreakdownList._childSerializers$_anonymous_();
                    return _childSerializers$_anonymous_;
                }
            }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTradingRules$AmountRule$CostsBreakdownList$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_$0;
                    _childSerializers$_anonymous_$0 = InstrumentTradingRules.AmountRule.CostsBreakdownList._childSerializers$_anonymous_$0();
                    return _childSerializers$_anonymous_$0;
                }
            })};

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
                return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.MarketFeeType", MarketFeeType.values(), new String[]{"stamp-duty", "my-stamp-duty", "gb-stamp-duty", "ie-stamp-duty", "hk-stamp-duty", "gb-panel-of-takeovers-and-mergers-levy", "ie-irish-takeover-panel-levy", "it-financial-transaction-tax", "es-financial-transaction-tax", "fr-financial-transaction-tax", "be-stock-exchange-tax-012", "be-stock-exchange-tax-035", "be-stock-exchange-tax-132", "za-securities-transfer-tax", "accrued-interest-withholding-tax", "issue-discount-withholding-tax", "trading-fee", "currency-conversion-fee", "advisory-fee", "accrued-interest"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null}, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
                return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
            }

            public static /* synthetic */ CostsBreakdownList copy$default(CostsBreakdownList costsBreakdownList, MarketFeeType marketFeeType, BigDecimal bigDecimal, int i, Object obj) {
                if ((i & 1) != 0) {
                    marketFeeType = costsBreakdownList.type;
                }
                if ((i & 2) != 0) {
                    bigDecimal = costsBreakdownList.maximumAmount;
                }
                return costsBreakdownList.copy(marketFeeType, bigDecimal);
            }

            @SerialName("maximumAmount")
            public static /* synthetic */ void getMaximumAmount$annotations() {
            }

            @SerialName("type")
            public static /* synthetic */ void getType$annotations() {
            }

            /* renamed from: component1, reason: from getter */
            public final MarketFeeType getType() {
                return this.type;
            }

            /* renamed from: component2, reason: from getter */
            public final BigDecimal getMaximumAmount() {
                return this.maximumAmount;
            }

            public final CostsBreakdownList copy(MarketFeeType type, BigDecimal maximumAmount) {
                Intrinsics.checkNotNullParameter(maximumAmount, "maximumAmount");
                return new CostsBreakdownList(type, maximumAmount);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CostsBreakdownList)) {
                    return false;
                }
                CostsBreakdownList costsBreakdownList = (CostsBreakdownList) other;
                return this.type == costsBreakdownList.type && Intrinsics.areEqual(this.maximumAmount, costsBreakdownList.maximumAmount);
            }

            public int hashCode() {
                MarketFeeType marketFeeType = this.type;
                return ((marketFeeType == null ? 0 : marketFeeType.hashCode()) * 31) + this.maximumAmount.hashCode();
            }

            public String toString() {
                return "CostsBreakdownList(type=" + this.type + ", maximumAmount=" + this.maximumAmount + ")";
            }

            /* compiled from: InstrumentTradingRules.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule$CostsBreakdownList$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule$CostsBreakdownList;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<CostsBreakdownList> serializer() {
                    return InstrumentTradingRules$AmountRule$CostsBreakdownList$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ CostsBreakdownList(int i, MarketFeeType marketFeeType, BigDecimal bigDecimal, SerializationConstructorMarker serializationConstructorMarker) {
                if (3 != (i & 3)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 3, InstrumentTradingRules$AmountRule$CostsBreakdownList$$serializer.INSTANCE.getDescriptor());
                }
                this.type = marketFeeType;
                this.maximumAmount = bigDecimal;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$data_playStoreRelease(CostsBreakdownList self, CompositeEncoder output, SerialDescriptor serialDesc) {
                Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
                output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.type);
                output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.maximumAmount);
            }

            public CostsBreakdownList(MarketFeeType marketFeeType, BigDecimal maximumAmount) {
                Intrinsics.checkNotNullParameter(maximumAmount, "maximumAmount");
                this.type = marketFeeType;
                this.maximumAmount = maximumAmount;
            }

            public final MarketFeeType getType() {
                return this.type;
            }

            public final BigDecimal getMaximumAmount() {
                return this.maximumAmount;
            }
        }

        /* compiled from: InstrumentTradingRules.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006%"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule$VolatilityReserve;", "", "adjustmentPercentage", "Ljava/math/BigDecimal;", "maximumAmount", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/math/BigDecimal;Ljava/math/BigDecimal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAdjustmentPercentage$annotations", "()V", "getAdjustmentPercentage", "()Ljava/math/BigDecimal;", "getMaximumAmount$annotations", "getMaximumAmount", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final /* data */ class VolatilityReserve {

            @SerializedName("adjustmentPercentage")
            private final BigDecimal adjustmentPercentage;

            @SerializedName("maximumAmount")
            private final BigDecimal maximumAmount;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTradingRules$AmountRule$VolatilityReserve$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_;
                    _childSerializers$_anonymous_ = InstrumentTradingRules.AmountRule.VolatilityReserve._childSerializers$_anonymous_();
                    return _childSerializers$_anonymous_;
                }
            }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentTradingRules$AmountRule$VolatilityReserve$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_$0;
                    _childSerializers$_anonymous_$0 = InstrumentTradingRules.AmountRule.VolatilityReserve._childSerializers$_anonymous_$0();
                    return _childSerializers$_anonymous_$0;
                }
            })};

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
                return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
                return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
            }

            public static /* synthetic */ VolatilityReserve copy$default(VolatilityReserve volatilityReserve, BigDecimal bigDecimal, BigDecimal bigDecimal2, int i, Object obj) {
                if ((i & 1) != 0) {
                    bigDecimal = volatilityReserve.adjustmentPercentage;
                }
                if ((i & 2) != 0) {
                    bigDecimal2 = volatilityReserve.maximumAmount;
                }
                return volatilityReserve.copy(bigDecimal, bigDecimal2);
            }

            @SerialName("adjustmentPercentage")
            public static /* synthetic */ void getAdjustmentPercentage$annotations() {
            }

            @SerialName("maximumAmount")
            public static /* synthetic */ void getMaximumAmount$annotations() {
            }

            /* renamed from: component1, reason: from getter */
            public final BigDecimal getAdjustmentPercentage() {
                return this.adjustmentPercentage;
            }

            /* renamed from: component2, reason: from getter */
            public final BigDecimal getMaximumAmount() {
                return this.maximumAmount;
            }

            public final VolatilityReserve copy(BigDecimal adjustmentPercentage, BigDecimal maximumAmount) {
                Intrinsics.checkNotNullParameter(adjustmentPercentage, "adjustmentPercentage");
                return new VolatilityReserve(adjustmentPercentage, maximumAmount);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof VolatilityReserve)) {
                    return false;
                }
                VolatilityReserve volatilityReserve = (VolatilityReserve) other;
                return Intrinsics.areEqual(this.adjustmentPercentage, volatilityReserve.adjustmentPercentage) && Intrinsics.areEqual(this.maximumAmount, volatilityReserve.maximumAmount);
            }

            public int hashCode() {
                int hashCode = this.adjustmentPercentage.hashCode() * 31;
                BigDecimal bigDecimal = this.maximumAmount;
                return hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode());
            }

            public String toString() {
                return "VolatilityReserve(adjustmentPercentage=" + this.adjustmentPercentage + ", maximumAmount=" + this.maximumAmount + ")";
            }

            /* compiled from: InstrumentTradingRules.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule$VolatilityReserve$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule$VolatilityReserve;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<VolatilityReserve> serializer() {
                    return InstrumentTradingRules$AmountRule$VolatilityReserve$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ VolatilityReserve(int i, BigDecimal bigDecimal, BigDecimal bigDecimal2, SerializationConstructorMarker serializationConstructorMarker) {
                if (1 != (i & 1)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 1, InstrumentTradingRules$AmountRule$VolatilityReserve$$serializer.INSTANCE.getDescriptor());
                }
                this.adjustmentPercentage = bigDecimal;
                if ((i & 2) == 0) {
                    this.maximumAmount = null;
                } else {
                    this.maximumAmount = bigDecimal2;
                }
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$data_playStoreRelease(VolatilityReserve self, CompositeEncoder output, SerialDescriptor serialDesc) {
                Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
                output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.adjustmentPercentage);
                if (!output.shouldEncodeElementDefault(serialDesc, 1) && self.maximumAmount == null) {
                    return;
                }
                output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.maximumAmount);
            }

            public VolatilityReserve(BigDecimal adjustmentPercentage, BigDecimal bigDecimal) {
                Intrinsics.checkNotNullParameter(adjustmentPercentage, "adjustmentPercentage");
                this.adjustmentPercentage = adjustmentPercentage;
                this.maximumAmount = bigDecimal;
            }

            public /* synthetic */ VolatilityReserve(BigDecimal bigDecimal, BigDecimal bigDecimal2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(bigDecimal, (i & 2) != 0 ? null : bigDecimal2);
            }

            public final BigDecimal getAdjustmentPercentage() {
                return this.adjustmentPercentage;
            }

            public final BigDecimal getMaximumAmount() {
                return this.maximumAmount;
            }
        }
    }
}
