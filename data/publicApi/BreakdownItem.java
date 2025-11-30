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

/* compiled from: PortfolioBreakdown.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000278B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rB]\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JM\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u000fHÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001J%\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0001¢\u0006\u0002\b6R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0019R\u001c\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0019R\u001c\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0019R$\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0014\u001a\u0004\b!\u0010\"¨\u00069"}, d2 = {"Lcom/moneyfarm/data/publicApi/BreakdownItem;", "", "id", "", "marketValue", "", "marketValuePercentage", "profitOrLoss", "profitOrLossPerformance", "details", "", "Lcom/moneyfarm/data/publicApi/Detail;", "<init>", "(Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getMarketValue$annotations", "getMarketValue", "()Ljava/lang/Number;", "getMarketValuePercentage$annotations", "getMarketValuePercentage", "getProfitOrLoss$annotations", "getProfitOrLoss", "getProfitOrLossPerformance$annotations", "getProfitOrLossPerformance", "getDetails$annotations", "getDetails", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class BreakdownItem {

    @SerializedName("details")
    private final List<Detail> details;

    @SerializedName("id")
    private final String id;

    @SerializedName("marketValue")
    private final Number marketValue;

    @SerializedName("marketValuePercentage")
    private final Number marketValuePercentage;

    @SerializedName("profitOrLoss")
    private final Number profitOrLoss;

    @SerializedName("profitOrLossPerformance")
    private final Number profitOrLossPerformance;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.BreakdownItem$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = BreakdownItem._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.BreakdownItem$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = BreakdownItem._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.BreakdownItem$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = BreakdownItem._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.BreakdownItem$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = BreakdownItem._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.BreakdownItem$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$3;
            _childSerializers$_anonymous_$3 = BreakdownItem._childSerializers$_anonymous_$3();
            return _childSerializers$_anonymous_$3;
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
        return new ArrayListSerializer(Detail$$serializer.INSTANCE);
    }

    public static /* synthetic */ BreakdownItem copy$default(BreakdownItem breakdownItem, String str, Number number, Number number2, Number number3, Number number4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = breakdownItem.id;
        }
        if ((i & 2) != 0) {
            number = breakdownItem.marketValue;
        }
        if ((i & 4) != 0) {
            number2 = breakdownItem.marketValuePercentage;
        }
        if ((i & 8) != 0) {
            number3 = breakdownItem.profitOrLoss;
        }
        if ((i & 16) != 0) {
            number4 = breakdownItem.profitOrLossPerformance;
        }
        if ((i & 32) != 0) {
            list = breakdownItem.details;
        }
        Number number5 = number4;
        List list2 = list;
        return breakdownItem.copy(str, number, number2, number3, number5, list2);
    }

    @SerialName("details")
    public static /* synthetic */ void getDetails$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("marketValue")
    public static /* synthetic */ void getMarketValue$annotations() {
    }

    @SerialName("marketValuePercentage")
    public static /* synthetic */ void getMarketValuePercentage$annotations() {
    }

    @SerialName("profitOrLoss")
    public static /* synthetic */ void getProfitOrLoss$annotations() {
    }

    @SerialName("profitOrLossPerformance")
    public static /* synthetic */ void getProfitOrLossPerformance$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final Number getMarketValue() {
        return this.marketValue;
    }

    /* renamed from: component3, reason: from getter */
    public final Number getMarketValuePercentage() {
        return this.marketValuePercentage;
    }

    /* renamed from: component4, reason: from getter */
    public final Number getProfitOrLoss() {
        return this.profitOrLoss;
    }

    /* renamed from: component5, reason: from getter */
    public final Number getProfitOrLossPerformance() {
        return this.profitOrLossPerformance;
    }

    public final List<Detail> component6() {
        return this.details;
    }

    public final BreakdownItem copy(String id, Number marketValue, Number marketValuePercentage, Number profitOrLoss, Number profitOrLossPerformance, List<Detail> details) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(marketValue, "marketValue");
        Intrinsics.checkNotNullParameter(marketValuePercentage, "marketValuePercentage");
        Intrinsics.checkNotNullParameter(profitOrLoss, "profitOrLoss");
        Intrinsics.checkNotNullParameter(profitOrLossPerformance, "profitOrLossPerformance");
        return new BreakdownItem(id, marketValue, marketValuePercentage, profitOrLoss, profitOrLossPerformance, details);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BreakdownItem)) {
            return false;
        }
        BreakdownItem breakdownItem = (BreakdownItem) other;
        return Intrinsics.areEqual(this.id, breakdownItem.id) && Intrinsics.areEqual(this.marketValue, breakdownItem.marketValue) && Intrinsics.areEqual(this.marketValuePercentage, breakdownItem.marketValuePercentage) && Intrinsics.areEqual(this.profitOrLoss, breakdownItem.profitOrLoss) && Intrinsics.areEqual(this.profitOrLossPerformance, breakdownItem.profitOrLossPerformance) && Intrinsics.areEqual(this.details, breakdownItem.details);
    }

    public int hashCode() {
        int hashCode = ((((((((this.id.hashCode() * 31) + this.marketValue.hashCode()) * 31) + this.marketValuePercentage.hashCode()) * 31) + this.profitOrLoss.hashCode()) * 31) + this.profitOrLossPerformance.hashCode()) * 31;
        List<Detail> list = this.details;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "BreakdownItem(id=" + this.id + ", marketValue=" + this.marketValue + ", marketValuePercentage=" + this.marketValuePercentage + ", profitOrLoss=" + this.profitOrLoss + ", profitOrLossPerformance=" + this.profitOrLossPerformance + ", details=" + this.details + ")";
    }

    /* compiled from: PortfolioBreakdown.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/BreakdownItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/BreakdownItem;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<BreakdownItem> serializer() {
            return BreakdownItem$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ BreakdownItem(int i, String str, Number number, Number number2, Number number3, Number number4, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, BreakdownItem$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.marketValue = number;
        this.marketValuePercentage = number2;
        this.profitOrLoss = number3;
        this.profitOrLossPerformance = number4;
        this.details = list;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(BreakdownItem self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.marketValue);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.marketValuePercentage);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.profitOrLoss);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.profitOrLossPerformance);
        output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.details);
    }

    public BreakdownItem(String id, Number marketValue, Number marketValuePercentage, Number profitOrLoss, Number profitOrLossPerformance, List<Detail> list) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(marketValue, "marketValue");
        Intrinsics.checkNotNullParameter(marketValuePercentage, "marketValuePercentage");
        Intrinsics.checkNotNullParameter(profitOrLoss, "profitOrLoss");
        Intrinsics.checkNotNullParameter(profitOrLossPerformance, "profitOrLossPerformance");
        this.id = id;
        this.marketValue = marketValue;
        this.marketValuePercentage = marketValuePercentage;
        this.profitOrLoss = profitOrLoss;
        this.profitOrLossPerformance = profitOrLossPerformance;
        this.details = list;
    }

    public final String getId() {
        return this.id;
    }

    public final Number getMarketValue() {
        return this.marketValue;
    }

    public final Number getMarketValuePercentage() {
        return this.marketValuePercentage;
    }

    public final Number getProfitOrLoss() {
        return this.profitOrLoss;
    }

    public final Number getProfitOrLossPerformance() {
        return this.profitOrLossPerformance;
    }

    public final List<Detail> getDetails() {
        return this.details;
    }
}
