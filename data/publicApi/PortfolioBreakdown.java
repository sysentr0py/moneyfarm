package com.moneyfarm.data.publicApi;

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
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: PortfolioBreakdown.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000223B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fBY\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003JG\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u000eHÖ\u0001J\t\u0010)\u001a\u00020\bHÖ\u0001J%\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0001¢\u0006\u0002\b1R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0018R\u001c\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015R\u001c\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u0015¨\u00064"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioBreakdown;", "", "availableToInvest", "", "breakdowns", "", "Lcom/moneyfarm/data/publicApi/Breakdown;", "portfolios", "", "profitOrLoss", "totalMarketValue", "<init>", "(Ljava/lang/Number;Ljava/util/List;Ljava/util/List;Ljava/lang/Number;Ljava/lang/Number;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Number;Ljava/util/List;Ljava/util/List;Ljava/lang/Number;Ljava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAvailableToInvest$annotations", "()V", "getAvailableToInvest", "()Ljava/lang/Number;", "getBreakdowns$annotations", "getBreakdowns", "()Ljava/util/List;", "getPortfolios$annotations", "getPortfolios", "getProfitOrLoss$annotations", "getProfitOrLoss", "getTotalMarketValue$annotations", "getTotalMarketValue", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class PortfolioBreakdown {

    @SerializedName("availableToInvest")
    private final Number availableToInvest;

    @SerializedName("breakdowns")
    private final List<Breakdown> breakdowns;

    @SerializedName("portfolios")
    private final List<String> portfolios;

    @SerializedName("profitOrLoss")
    private final Number profitOrLoss;

    @SerializedName("totalMarketValue")
    private final Number totalMarketValue;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioBreakdown$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = PortfolioBreakdown._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioBreakdown$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = PortfolioBreakdown._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioBreakdown$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = PortfolioBreakdown._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioBreakdown$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = PortfolioBreakdown._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioBreakdown$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$3;
            _childSerializers$_anonymous_$3 = PortfolioBreakdown._childSerializers$_anonymous_$3();
            return _childSerializers$_anonymous_$3;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(Breakdown$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ PortfolioBreakdown copy$default(PortfolioBreakdown portfolioBreakdown, Number number, List list, List list2, Number number2, Number number3, int i, Object obj) {
        if ((i & 1) != 0) {
            number = portfolioBreakdown.availableToInvest;
        }
        if ((i & 2) != 0) {
            list = portfolioBreakdown.breakdowns;
        }
        if ((i & 4) != 0) {
            list2 = portfolioBreakdown.portfolios;
        }
        if ((i & 8) != 0) {
            number2 = portfolioBreakdown.profitOrLoss;
        }
        if ((i & 16) != 0) {
            number3 = portfolioBreakdown.totalMarketValue;
        }
        Number number4 = number3;
        List list3 = list2;
        return portfolioBreakdown.copy(number, list, list3, number2, number4);
    }

    @SerialName("availableToInvest")
    public static /* synthetic */ void getAvailableToInvest$annotations() {
    }

    @SerialName("breakdowns")
    public static /* synthetic */ void getBreakdowns$annotations() {
    }

    @SerialName("portfolios")
    public static /* synthetic */ void getPortfolios$annotations() {
    }

    @SerialName("profitOrLoss")
    public static /* synthetic */ void getProfitOrLoss$annotations() {
    }

    @SerialName("totalMarketValue")
    public static /* synthetic */ void getTotalMarketValue$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Number getAvailableToInvest() {
        return this.availableToInvest;
    }

    public final List<Breakdown> component2() {
        return this.breakdowns;
    }

    public final List<String> component3() {
        return this.portfolios;
    }

    /* renamed from: component4, reason: from getter */
    public final Number getProfitOrLoss() {
        return this.profitOrLoss;
    }

    /* renamed from: component5, reason: from getter */
    public final Number getTotalMarketValue() {
        return this.totalMarketValue;
    }

    public final PortfolioBreakdown copy(Number availableToInvest, List<Breakdown> breakdowns, List<String> portfolios, Number profitOrLoss, Number totalMarketValue) {
        Intrinsics.checkNotNullParameter(availableToInvest, "availableToInvest");
        Intrinsics.checkNotNullParameter(breakdowns, "breakdowns");
        Intrinsics.checkNotNullParameter(portfolios, "portfolios");
        Intrinsics.checkNotNullParameter(profitOrLoss, "profitOrLoss");
        Intrinsics.checkNotNullParameter(totalMarketValue, "totalMarketValue");
        return new PortfolioBreakdown(availableToInvest, breakdowns, portfolios, profitOrLoss, totalMarketValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioBreakdown)) {
            return false;
        }
        PortfolioBreakdown portfolioBreakdown = (PortfolioBreakdown) other;
        return Intrinsics.areEqual(this.availableToInvest, portfolioBreakdown.availableToInvest) && Intrinsics.areEqual(this.breakdowns, portfolioBreakdown.breakdowns) && Intrinsics.areEqual(this.portfolios, portfolioBreakdown.portfolios) && Intrinsics.areEqual(this.profitOrLoss, portfolioBreakdown.profitOrLoss) && Intrinsics.areEqual(this.totalMarketValue, portfolioBreakdown.totalMarketValue);
    }

    public int hashCode() {
        return (((((((this.availableToInvest.hashCode() * 31) + this.breakdowns.hashCode()) * 31) + this.portfolios.hashCode()) * 31) + this.profitOrLoss.hashCode()) * 31) + this.totalMarketValue.hashCode();
    }

    public String toString() {
        return "PortfolioBreakdown(availableToInvest=" + this.availableToInvest + ", breakdowns=" + this.breakdowns + ", portfolios=" + this.portfolios + ", profitOrLoss=" + this.profitOrLoss + ", totalMarketValue=" + this.totalMarketValue + ")";
    }

    /* compiled from: PortfolioBreakdown.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioBreakdown$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioBreakdown;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PortfolioBreakdown> serializer() {
            return PortfolioBreakdown$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PortfolioBreakdown(int i, Number number, List list, List list2, Number number2, Number number3, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, PortfolioBreakdown$$serializer.INSTANCE.getDescriptor());
        }
        this.availableToInvest = number;
        this.breakdowns = list;
        this.portfolios = list2;
        this.profitOrLoss = number2;
        this.totalMarketValue = number3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(PortfolioBreakdown self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.availableToInvest);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.breakdowns);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.portfolios);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.profitOrLoss);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.totalMarketValue);
    }

    public PortfolioBreakdown(Number availableToInvest, List<Breakdown> breakdowns, List<String> portfolios, Number profitOrLoss, Number totalMarketValue) {
        Intrinsics.checkNotNullParameter(availableToInvest, "availableToInvest");
        Intrinsics.checkNotNullParameter(breakdowns, "breakdowns");
        Intrinsics.checkNotNullParameter(portfolios, "portfolios");
        Intrinsics.checkNotNullParameter(profitOrLoss, "profitOrLoss");
        Intrinsics.checkNotNullParameter(totalMarketValue, "totalMarketValue");
        this.availableToInvest = availableToInvest;
        this.breakdowns = breakdowns;
        this.portfolios = portfolios;
        this.profitOrLoss = profitOrLoss;
        this.totalMarketValue = totalMarketValue;
    }

    public final Number getAvailableToInvest() {
        return this.availableToInvest;
    }

    public final List<Breakdown> getBreakdowns() {
        return this.breakdowns;
    }

    public final List<String> getPortfolios() {
        return this.portfolios;
    }

    public final Number getProfitOrLoss() {
        return this.profitOrLoss;
    }

    public final Number getTotalMarketValue() {
        return this.totalMarketValue;
    }
}
