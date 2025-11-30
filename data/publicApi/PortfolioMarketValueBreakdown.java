package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.PortfolioMarketValueBreakdown;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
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
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: PortfolioMarketValueBreakdown.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u0000 J2\u00020\u0001:\u0005FGHIJBU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011B{\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003Ji\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0007HÆ\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020\u0013HÖ\u0001J\t\u0010<\u001a\u00020=HÖ\u0001J%\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0001¢\u0006\u0002\bER\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010 R\u001c\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010 R\u001c\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010 R\u001c\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010 R\u001c\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010 R\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b)\u0010\u0018\u001a\u0004\b*\u0010+R\u001c\u0010\u000f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010\u0018\u001a\u0004\b-\u0010 ¨\u0006K"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown;", "", TypedValues.CycleType.S_WAVE_PERIOD, "Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$Period;", "marketValue", "Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$MarketValue;", "marketImpact", "", "investments", "disinvestments", "dividends", "coupons", "fees", "", "Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$Fee;", "taxes", "<init>", "(Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$Period;Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$MarketValue;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/util/List;Ljava/lang/Number;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$Period;Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$MarketValue;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/util/List;Ljava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPeriod$annotations", "()V", "getPeriod", "()Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$Period;", "getMarketValue$annotations", "getMarketValue", "()Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$MarketValue;", "getMarketImpact$annotations", "getMarketImpact", "()Ljava/lang/Number;", "getInvestments$annotations", "getInvestments", "getDisinvestments$annotations", "getDisinvestments", "getDividends$annotations", "getDividends", "getCoupons$annotations", "getCoupons", "getFees$annotations", "getFees", "()Ljava/util/List;", "getTaxes$annotations", "getTaxes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Period", "MarketValue", "Fee", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class PortfolioMarketValueBreakdown {

    @SerializedName("coupons")
    private final Number coupons;

    @SerializedName("disinvestments")
    private final Number disinvestments;

    @SerializedName("dividends")
    private final Number dividends;

    @SerializedName("fees")
    private final List<Fee> fees;

    @SerializedName("investments")
    private final Number investments;

    @SerializedName("marketImpact")
    private final Number marketImpact;

    @SerializedName("marketValue")
    private final MarketValue marketValue;

    @SerializedName(TypedValues.CycleType.S_WAVE_PERIOD)
    private final Period period;

    @SerializedName("taxes")
    private final Number taxes;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioMarketValueBreakdown$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = PortfolioMarketValueBreakdown._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioMarketValueBreakdown$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = PortfolioMarketValueBreakdown._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioMarketValueBreakdown$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = PortfolioMarketValueBreakdown._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioMarketValueBreakdown$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = PortfolioMarketValueBreakdown._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioMarketValueBreakdown$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$3;
            _childSerializers$_anonymous_$3 = PortfolioMarketValueBreakdown._childSerializers$_anonymous_$3();
            return _childSerializers$_anonymous_$3;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioMarketValueBreakdown$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$4;
            _childSerializers$_anonymous_$4 = PortfolioMarketValueBreakdown._childSerializers$_anonymous_$4();
            return _childSerializers$_anonymous_$4;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioMarketValueBreakdown$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$5;
            _childSerializers$_anonymous_$5 = PortfolioMarketValueBreakdown._childSerializers$_anonymous_$5();
            return _childSerializers$_anonymous_$5;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ArrayListSerializer(PortfolioMarketValueBreakdown$Fee$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ PortfolioMarketValueBreakdown copy$default(PortfolioMarketValueBreakdown portfolioMarketValueBreakdown, Period period, MarketValue marketValue, Number number, Number number2, Number number3, Number number4, Number number5, List list, Number number6, int i, Object obj) {
        if ((i & 1) != 0) {
            period = portfolioMarketValueBreakdown.period;
        }
        if ((i & 2) != 0) {
            marketValue = portfolioMarketValueBreakdown.marketValue;
        }
        if ((i & 4) != 0) {
            number = portfolioMarketValueBreakdown.marketImpact;
        }
        if ((i & 8) != 0) {
            number2 = portfolioMarketValueBreakdown.investments;
        }
        if ((i & 16) != 0) {
            number3 = portfolioMarketValueBreakdown.disinvestments;
        }
        if ((i & 32) != 0) {
            number4 = portfolioMarketValueBreakdown.dividends;
        }
        if ((i & 64) != 0) {
            number5 = portfolioMarketValueBreakdown.coupons;
        }
        if ((i & 128) != 0) {
            list = portfolioMarketValueBreakdown.fees;
        }
        if ((i & 256) != 0) {
            number6 = portfolioMarketValueBreakdown.taxes;
        }
        List list2 = list;
        Number number7 = number6;
        Number number8 = number4;
        Number number9 = number5;
        Number number10 = number3;
        Number number11 = number;
        return portfolioMarketValueBreakdown.copy(period, marketValue, number11, number2, number10, number8, number9, list2, number7);
    }

    @SerialName("coupons")
    public static /* synthetic */ void getCoupons$annotations() {
    }

    @SerialName("disinvestments")
    public static /* synthetic */ void getDisinvestments$annotations() {
    }

    @SerialName("dividends")
    public static /* synthetic */ void getDividends$annotations() {
    }

    @SerialName("fees")
    public static /* synthetic */ void getFees$annotations() {
    }

    @SerialName("investments")
    public static /* synthetic */ void getInvestments$annotations() {
    }

    @SerialName("marketImpact")
    public static /* synthetic */ void getMarketImpact$annotations() {
    }

    @SerialName("marketValue")
    public static /* synthetic */ void getMarketValue$annotations() {
    }

    @SerialName(TypedValues.CycleType.S_WAVE_PERIOD)
    public static /* synthetic */ void getPeriod$annotations() {
    }

    @SerialName("taxes")
    public static /* synthetic */ void getTaxes$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Period getPeriod() {
        return this.period;
    }

    /* renamed from: component2, reason: from getter */
    public final MarketValue getMarketValue() {
        return this.marketValue;
    }

    /* renamed from: component3, reason: from getter */
    public final Number getMarketImpact() {
        return this.marketImpact;
    }

    /* renamed from: component4, reason: from getter */
    public final Number getInvestments() {
        return this.investments;
    }

    /* renamed from: component5, reason: from getter */
    public final Number getDisinvestments() {
        return this.disinvestments;
    }

    /* renamed from: component6, reason: from getter */
    public final Number getDividends() {
        return this.dividends;
    }

    /* renamed from: component7, reason: from getter */
    public final Number getCoupons() {
        return this.coupons;
    }

    public final List<Fee> component8() {
        return this.fees;
    }

    /* renamed from: component9, reason: from getter */
    public final Number getTaxes() {
        return this.taxes;
    }

    public final PortfolioMarketValueBreakdown copy(Period period, MarketValue marketValue, Number marketImpact, Number investments, Number disinvestments, Number dividends, Number coupons, List<Fee> fees, Number taxes) {
        Intrinsics.checkNotNullParameter(period, "period");
        Intrinsics.checkNotNullParameter(marketValue, "marketValue");
        Intrinsics.checkNotNullParameter(marketImpact, "marketImpact");
        Intrinsics.checkNotNullParameter(investments, "investments");
        Intrinsics.checkNotNullParameter(disinvestments, "disinvestments");
        Intrinsics.checkNotNullParameter(dividends, "dividends");
        Intrinsics.checkNotNullParameter(coupons, "coupons");
        Intrinsics.checkNotNullParameter(fees, "fees");
        Intrinsics.checkNotNullParameter(taxes, "taxes");
        return new PortfolioMarketValueBreakdown(period, marketValue, marketImpact, investments, disinvestments, dividends, coupons, fees, taxes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioMarketValueBreakdown)) {
            return false;
        }
        PortfolioMarketValueBreakdown portfolioMarketValueBreakdown = (PortfolioMarketValueBreakdown) other;
        return Intrinsics.areEqual(this.period, portfolioMarketValueBreakdown.period) && Intrinsics.areEqual(this.marketValue, portfolioMarketValueBreakdown.marketValue) && Intrinsics.areEqual(this.marketImpact, portfolioMarketValueBreakdown.marketImpact) && Intrinsics.areEqual(this.investments, portfolioMarketValueBreakdown.investments) && Intrinsics.areEqual(this.disinvestments, portfolioMarketValueBreakdown.disinvestments) && Intrinsics.areEqual(this.dividends, portfolioMarketValueBreakdown.dividends) && Intrinsics.areEqual(this.coupons, portfolioMarketValueBreakdown.coupons) && Intrinsics.areEqual(this.fees, portfolioMarketValueBreakdown.fees) && Intrinsics.areEqual(this.taxes, portfolioMarketValueBreakdown.taxes);
    }

    public int hashCode() {
        return (((((((((((((((this.period.hashCode() * 31) + this.marketValue.hashCode()) * 31) + this.marketImpact.hashCode()) * 31) + this.investments.hashCode()) * 31) + this.disinvestments.hashCode()) * 31) + this.dividends.hashCode()) * 31) + this.coupons.hashCode()) * 31) + this.fees.hashCode()) * 31) + this.taxes.hashCode();
    }

    public String toString() {
        return "PortfolioMarketValueBreakdown(period=" + this.period + ", marketValue=" + this.marketValue + ", marketImpact=" + this.marketImpact + ", investments=" + this.investments + ", disinvestments=" + this.disinvestments + ", dividends=" + this.dividends + ", coupons=" + this.coupons + ", fees=" + this.fees + ", taxes=" + this.taxes + ")";
    }

    /* compiled from: PortfolioMarketValueBreakdown.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PortfolioMarketValueBreakdown> serializer() {
            return PortfolioMarketValueBreakdown$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PortfolioMarketValueBreakdown(int i, Period period, MarketValue marketValue, Number number, Number number2, Number number3, Number number4, Number number5, List list, Number number6, SerializationConstructorMarker serializationConstructorMarker) {
        if (511 != (i & 511)) {
            PluginExceptionsKt.throwMissingFieldException(i, 511, PortfolioMarketValueBreakdown$$serializer.INSTANCE.getDescriptor());
        }
        this.period = period;
        this.marketValue = marketValue;
        this.marketImpact = number;
        this.investments = number2;
        this.disinvestments = number3;
        this.dividends = number4;
        this.coupons = number5;
        this.fees = list;
        this.taxes = number6;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(PortfolioMarketValueBreakdown self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, PortfolioMarketValueBreakdown$Period$$serializer.INSTANCE, self.period);
        output.encodeSerializableElement(serialDesc, 1, PortfolioMarketValueBreakdown$MarketValue$$serializer.INSTANCE, self.marketValue);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.marketImpact);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.investments);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.disinvestments);
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.dividends);
        output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.coupons);
        output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.fees);
        output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.taxes);
    }

    public PortfolioMarketValueBreakdown(Period period, MarketValue marketValue, Number marketImpact, Number investments, Number disinvestments, Number dividends, Number coupons, List<Fee> fees, Number taxes) {
        Intrinsics.checkNotNullParameter(period, "period");
        Intrinsics.checkNotNullParameter(marketValue, "marketValue");
        Intrinsics.checkNotNullParameter(marketImpact, "marketImpact");
        Intrinsics.checkNotNullParameter(investments, "investments");
        Intrinsics.checkNotNullParameter(disinvestments, "disinvestments");
        Intrinsics.checkNotNullParameter(dividends, "dividends");
        Intrinsics.checkNotNullParameter(coupons, "coupons");
        Intrinsics.checkNotNullParameter(fees, "fees");
        Intrinsics.checkNotNullParameter(taxes, "taxes");
        this.period = period;
        this.marketValue = marketValue;
        this.marketImpact = marketImpact;
        this.investments = investments;
        this.disinvestments = disinvestments;
        this.dividends = dividends;
        this.coupons = coupons;
        this.fees = fees;
        this.taxes = taxes;
    }

    public final Period getPeriod() {
        return this.period;
    }

    public final MarketValue getMarketValue() {
        return this.marketValue;
    }

    public final Number getMarketImpact() {
        return this.marketImpact;
    }

    public final Number getInvestments() {
        return this.investments;
    }

    public final Number getDisinvestments() {
        return this.disinvestments;
    }

    public final Number getDividends() {
        return this.dividends;
    }

    public final Number getCoupons() {
        return this.coupons;
    }

    public final List<Fee> getFees() {
        return this.fees;
    }

    public final Number getTaxes() {
        return this.taxes;
    }

    /* compiled from: PortfolioMarketValueBreakdown.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006$"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$Period;", "", "startDate", "", "endDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStartDate$annotations", "()V", "getStartDate", "()Ljava/lang/String;", "getEndDate$annotations", "getEndDate", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Period {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("endDate")
        private final String endDate;

        @SerializedName("startDate")
        private final String startDate;

        public static /* synthetic */ Period copy$default(Period period, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = period.startDate;
            }
            if ((i & 2) != 0) {
                str2 = period.endDate;
            }
            return period.copy(str, str2);
        }

        @SerialName("endDate")
        public static /* synthetic */ void getEndDate$annotations() {
        }

        @SerialName("startDate")
        public static /* synthetic */ void getStartDate$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getStartDate() {
            return this.startDate;
        }

        /* renamed from: component2, reason: from getter */
        public final String getEndDate() {
            return this.endDate;
        }

        public final Period copy(String startDate, String endDate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            return new Period(startDate, endDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Period)) {
                return false;
            }
            Period period = (Period) other;
            return Intrinsics.areEqual(this.startDate, period.startDate) && Intrinsics.areEqual(this.endDate, period.endDate);
        }

        public int hashCode() {
            return (this.startDate.hashCode() * 31) + this.endDate.hashCode();
        }

        public String toString() {
            return "Period(startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
        }

        /* compiled from: PortfolioMarketValueBreakdown.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$Period$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$Period;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Period> serializer() {
                return PortfolioMarketValueBreakdown$Period$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Period(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, PortfolioMarketValueBreakdown$Period$$serializer.INSTANCE.getDescriptor());
            }
            this.startDate = str;
            this.endDate = str2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Period self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.startDate);
            output.encodeStringElement(serialDesc, 1, self.endDate);
        }

        public Period(String startDate, String endDate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            this.startDate = startDate;
            this.endDate = endDate;
        }

        public final String getStartDate() {
            return this.startDate;
        }

        public final String getEndDate() {
            return this.endDate;
        }
    }

    /* compiled from: PortfolioMarketValueBreakdown.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006%"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$MarketValue;", "", "startValue", "", "endValue", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Number;Ljava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStartValue$annotations", "()V", "getStartValue", "()Ljava/lang/Number;", "getEndValue$annotations", "getEndValue", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class MarketValue {

        @SerializedName("endValue")
        private final Number endValue;

        @SerializedName("startValue")
        private final Number startValue;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioMarketValueBreakdown$MarketValue$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = PortfolioMarketValueBreakdown.MarketValue._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioMarketValueBreakdown$MarketValue$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = PortfolioMarketValueBreakdown.MarketValue._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        public static /* synthetic */ MarketValue copy$default(MarketValue marketValue, Number number, Number number2, int i, Object obj) {
            if ((i & 1) != 0) {
                number = marketValue.startValue;
            }
            if ((i & 2) != 0) {
                number2 = marketValue.endValue;
            }
            return marketValue.copy(number, number2);
        }

        @SerialName("endValue")
        public static /* synthetic */ void getEndValue$annotations() {
        }

        @SerialName("startValue")
        public static /* synthetic */ void getStartValue$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final Number getStartValue() {
            return this.startValue;
        }

        /* renamed from: component2, reason: from getter */
        public final Number getEndValue() {
            return this.endValue;
        }

        public final MarketValue copy(Number startValue, Number endValue) {
            Intrinsics.checkNotNullParameter(startValue, "startValue");
            Intrinsics.checkNotNullParameter(endValue, "endValue");
            return new MarketValue(startValue, endValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MarketValue)) {
                return false;
            }
            MarketValue marketValue = (MarketValue) other;
            return Intrinsics.areEqual(this.startValue, marketValue.startValue) && Intrinsics.areEqual(this.endValue, marketValue.endValue);
        }

        public int hashCode() {
            return (this.startValue.hashCode() * 31) + this.endValue.hashCode();
        }

        public String toString() {
            return "MarketValue(startValue=" + this.startValue + ", endValue=" + this.endValue + ")";
        }

        /* compiled from: PortfolioMarketValueBreakdown.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$MarketValue$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$MarketValue;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<MarketValue> serializer() {
                return PortfolioMarketValueBreakdown$MarketValue$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ MarketValue(int i, Number number, Number number2, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, PortfolioMarketValueBreakdown$MarketValue$$serializer.INSTANCE.getDescriptor());
            }
            this.startValue = number;
            this.endValue = number2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(MarketValue self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.startValue);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.endValue);
        }

        public MarketValue(Number startValue, Number endValue) {
            Intrinsics.checkNotNullParameter(startValue, "startValue");
            Intrinsics.checkNotNullParameter(endValue, "endValue");
            this.startValue = startValue;
            this.endValue = endValue;
        }

        public final Number getStartValue() {
            return this.startValue;
        }

        public final Number getEndValue() {
            return this.endValue;
        }
    }

    /* compiled from: PortfolioMarketValueBreakdown.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$Fee;", "", "type", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "<init>", "(Ljava/lang/String;Ljava/lang/Number;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType$annotations", "()V", "getType", "()Ljava/lang/String;", "getAmount$annotations", "getAmount", "()Ljava/lang/Number;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Fee {

        @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
        private final Number amount;

        @SerializedName("type")
        private final String type;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioMarketValueBreakdown$Fee$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = PortfolioMarketValueBreakdown.Fee._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        public static /* synthetic */ Fee copy$default(Fee fee, String str, Number number, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fee.type;
            }
            if ((i & 2) != 0) {
                number = fee.amount;
            }
            return fee.copy(str, number);
        }

        @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
        public static /* synthetic */ void getAmount$annotations() {
        }

        @SerialName("type")
        public static /* synthetic */ void getType$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* renamed from: component2, reason: from getter */
        public final Number getAmount() {
            return this.amount;
        }

        public final Fee copy(String type, Number amount) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(amount, "amount");
            return new Fee(type, amount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Fee)) {
                return false;
            }
            Fee fee = (Fee) other;
            return Intrinsics.areEqual(this.type, fee.type) && Intrinsics.areEqual(this.amount, fee.amount);
        }

        public int hashCode() {
            return (this.type.hashCode() * 31) + this.amount.hashCode();
        }

        public String toString() {
            return "Fee(type=" + this.type + ", amount=" + this.amount + ")";
        }

        /* compiled from: PortfolioMarketValueBreakdown.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$Fee$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown$Fee;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Fee> serializer() {
                return PortfolioMarketValueBreakdown$Fee$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Fee(int i, String str, Number number, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, PortfolioMarketValueBreakdown$Fee$$serializer.INSTANCE.getDescriptor());
            }
            this.type = str;
            this.amount = number;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Fee self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.type);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.amount);
        }

        public Fee(String type, Number amount) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(amount, "amount");
            this.type = type;
            this.amount = amount;
        }

        public final String getType() {
            return this.type;
        }

        public final Number getAmount() {
            return this.amount;
        }
    }
}
