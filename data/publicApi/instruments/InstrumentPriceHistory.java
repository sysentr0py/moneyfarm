package com.moneyfarm.data.publicApi.instruments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: InstrumentPriceHistory.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 02\u00020\u0001:\u0002/0B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u000bHÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001J%\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\b.R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012¨\u00061"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/InstrumentPriceHistory;", "", "dayHigh", "", "dayLow", "yearChange", "yearHigh", "yearLow", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDayHigh$annotations", "()V", "getDayHigh", "()Ljava/lang/Number;", "getDayLow$annotations", "getDayLow", "getYearChange$annotations", "getYearChange", "getYearHigh$annotations", "getYearHigh", "getYearLow$annotations", "getYearLow", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class InstrumentPriceHistory {

    @SerializedName("dayHigh")
    private final Number dayHigh;

    @SerializedName("dayLow")
    private final Number dayLow;

    @SerializedName("yearChange")
    private final Number yearChange;

    @SerializedName("yearHigh")
    private final Number yearHigh;

    @SerializedName("yearLow")
    private final Number yearLow;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.InstrumentPriceHistory$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = InstrumentPriceHistory._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.InstrumentPriceHistory$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = InstrumentPriceHistory._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.InstrumentPriceHistory$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = InstrumentPriceHistory._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.InstrumentPriceHistory$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = InstrumentPriceHistory._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.InstrumentPriceHistory$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$3;
            _childSerializers$_anonymous_$3 = InstrumentPriceHistory._childSerializers$_anonymous_$3();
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
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ InstrumentPriceHistory copy$default(InstrumentPriceHistory instrumentPriceHistory, Number number, Number number2, Number number3, Number number4, Number number5, int i, Object obj) {
        if ((i & 1) != 0) {
            number = instrumentPriceHistory.dayHigh;
        }
        if ((i & 2) != 0) {
            number2 = instrumentPriceHistory.dayLow;
        }
        if ((i & 4) != 0) {
            number3 = instrumentPriceHistory.yearChange;
        }
        if ((i & 8) != 0) {
            number4 = instrumentPriceHistory.yearHigh;
        }
        if ((i & 16) != 0) {
            number5 = instrumentPriceHistory.yearLow;
        }
        Number number6 = number5;
        Number number7 = number3;
        return instrumentPriceHistory.copy(number, number2, number7, number4, number6);
    }

    @SerialName("dayHigh")
    public static /* synthetic */ void getDayHigh$annotations() {
    }

    @SerialName("dayLow")
    public static /* synthetic */ void getDayLow$annotations() {
    }

    @SerialName("yearChange")
    public static /* synthetic */ void getYearChange$annotations() {
    }

    @SerialName("yearHigh")
    public static /* synthetic */ void getYearHigh$annotations() {
    }

    @SerialName("yearLow")
    public static /* synthetic */ void getYearLow$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Number getDayHigh() {
        return this.dayHigh;
    }

    /* renamed from: component2, reason: from getter */
    public final Number getDayLow() {
        return this.dayLow;
    }

    /* renamed from: component3, reason: from getter */
    public final Number getYearChange() {
        return this.yearChange;
    }

    /* renamed from: component4, reason: from getter */
    public final Number getYearHigh() {
        return this.yearHigh;
    }

    /* renamed from: component5, reason: from getter */
    public final Number getYearLow() {
        return this.yearLow;
    }

    public final InstrumentPriceHistory copy(Number dayHigh, Number dayLow, Number yearChange, Number yearHigh, Number yearLow) {
        return new InstrumentPriceHistory(dayHigh, dayLow, yearChange, yearHigh, yearLow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentPriceHistory)) {
            return false;
        }
        InstrumentPriceHistory instrumentPriceHistory = (InstrumentPriceHistory) other;
        return Intrinsics.areEqual(this.dayHigh, instrumentPriceHistory.dayHigh) && Intrinsics.areEqual(this.dayLow, instrumentPriceHistory.dayLow) && Intrinsics.areEqual(this.yearChange, instrumentPriceHistory.yearChange) && Intrinsics.areEqual(this.yearHigh, instrumentPriceHistory.yearHigh) && Intrinsics.areEqual(this.yearLow, instrumentPriceHistory.yearLow);
    }

    public int hashCode() {
        Number number = this.dayHigh;
        int hashCode = (number == null ? 0 : number.hashCode()) * 31;
        Number number2 = this.dayLow;
        int hashCode2 = (hashCode + (number2 == null ? 0 : number2.hashCode())) * 31;
        Number number3 = this.yearChange;
        int hashCode3 = (hashCode2 + (number3 == null ? 0 : number3.hashCode())) * 31;
        Number number4 = this.yearHigh;
        int hashCode4 = (hashCode3 + (number4 == null ? 0 : number4.hashCode())) * 31;
        Number number5 = this.yearLow;
        return hashCode4 + (number5 != null ? number5.hashCode() : 0);
    }

    public String toString() {
        return "InstrumentPriceHistory(dayHigh=" + this.dayHigh + ", dayLow=" + this.dayLow + ", yearChange=" + this.yearChange + ", yearHigh=" + this.yearHigh + ", yearLow=" + this.yearLow + ")";
    }

    /* compiled from: InstrumentPriceHistory.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/InstrumentPriceHistory$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/InstrumentPriceHistory;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<InstrumentPriceHistory> serializer() {
            return InstrumentPriceHistory$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InstrumentPriceHistory(int i, Number number, Number number2, Number number3, Number number4, Number number5, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, InstrumentPriceHistory$$serializer.INSTANCE.getDescriptor());
        }
        this.dayHigh = number;
        this.dayLow = number2;
        this.yearChange = number3;
        this.yearHigh = number4;
        this.yearLow = number5;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(InstrumentPriceHistory self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.dayHigh);
        output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.dayLow);
        output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.yearChange);
        output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.yearHigh);
        output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.yearLow);
    }

    public InstrumentPriceHistory(Number number, Number number2, Number number3, Number number4, Number number5) {
        this.dayHigh = number;
        this.dayLow = number2;
        this.yearChange = number3;
        this.yearHigh = number4;
        this.yearLow = number5;
    }

    public final Number getDayHigh() {
        return this.dayHigh;
    }

    public final Number getDayLow() {
        return this.dayLow;
    }

    public final Number getYearChange() {
        return this.yearChange;
    }

    public final Number getYearHigh() {
        return this.yearHigh;
    }

    public final Number getYearLow() {
        return this.yearLow;
    }
}
