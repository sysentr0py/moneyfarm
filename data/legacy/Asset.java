package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.legacy.Asset;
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
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.ReferenceArraySerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: Asset.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 92\u00020\u0001:\u0003789B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BK\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0002\u0010\u0011J%\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0001¢\u0006\u0002\b6R&\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R&\u0010\b\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\u001e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0014R(\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\u0016\n\u0002\u0010%\u0012\u0004\b \u0010\u0003\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0011\u0010&\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b'\u0010(R0\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010.\u0012\u0004\b)\u0010\u0003\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006:"}, d2 = {"Lcom/moneyfarm/data/legacy/Asset;", "", "<init>", "()V", "seen0", "", "id", "", "mMarketValue", "Ljava/math/BigDecimal;", "mWeight", "", "instruments", "", "Lcom/moneyfarm/data/legacy/Asset$Instrument;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/math/BigDecimal;Ljava/lang/Float;[Lcom/moneyfarm/data/legacy/Asset$Instrument;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getMMarketValue$data_playStoreRelease$annotations", "getMMarketValue$data_playStoreRelease", "()Ljava/math/BigDecimal;", "setMMarketValue$data_playStoreRelease", "(Ljava/math/BigDecimal;)V", "marketValue", "getMarketValue", "name", "getName", "getMWeight$data_playStoreRelease$annotations", "getMWeight$data_playStoreRelease", "()Ljava/lang/Float;", "setMWeight$data_playStoreRelease", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "weight", "getWeight", "()F", "getInstruments$annotations", "getInstruments", "()[Lcom/moneyfarm/data/legacy/Asset$Instrument;", "setInstruments", "([Lcom/moneyfarm/data/legacy/Asset$Instrument;)V", "[Lcom/moneyfarm/data/legacy/Asset$Instrument;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Instrument", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final class Asset {

    @SerializedName("id")
    private String id;

    @SerializedName("instruments")
    private Instrument[] instruments;

    @SerializedName("marketValue")
    private BigDecimal mMarketValue;

    @SerializedName("weight")
    private Float mWeight;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.Asset$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = Asset._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.Asset$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = Asset._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ReferenceArraySerializer(Reflection.getOrCreateKotlinClass(Instrument.class), BuiltinSerializersKt.getNullable(Asset$Instrument$$serializer.INSTANCE));
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("instruments")
    public static /* synthetic */ void getInstruments$annotations() {
    }

    @SerialName("marketValue")
    public static /* synthetic */ void getMMarketValue$data_playStoreRelease$annotations() {
    }

    @SerialName("weight")
    public static /* synthetic */ void getMWeight$data_playStoreRelease$annotations() {
    }

    /* compiled from: Asset.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/Asset$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/Asset;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Asset> serializer() {
            return Asset$$serializer.INSTANCE;
        }
    }

    public Asset() {
    }

    public /* synthetic */ Asset(int i, String str, BigDecimal bigDecimal, Float f, Instrument[] instrumentArr, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i & 2) == 0) {
            this.mMarketValue = null;
        } else {
            this.mMarketValue = bigDecimal;
        }
        if ((i & 4) == 0) {
            this.mWeight = null;
        } else {
            this.mWeight = f;
        }
        if ((i & 8) == 0) {
            this.instruments = null;
        } else {
            this.instruments = instrumentArr;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(Asset self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.mMarketValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.mMarketValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.mWeight != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, FloatSerializer.INSTANCE, self.mWeight);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.instruments == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.instruments);
    }

    /* compiled from: Asset.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0002:;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BW\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0002\u0010\u0011J%\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\b9R&\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R&\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R(\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010\u001f\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR&\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b \u0010\u0003\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b&\u0010\"R&\u0010\r\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b'\u0010\u0003\u001a\u0004\b(\u0010\"\"\u0004\b)\u0010$R\u0011\u0010*\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b+\u0010\"R(\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0081\u000e¢\u0006\u0016\n\u0002\u0010\u001f\u0012\u0004\b,\u0010\u0003\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR\u0011\u0010/\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u0006<"}, d2 = {"Lcom/moneyfarm/data/legacy/Asset$Instrument;", "", "<init>", "()V", "seen0", "", "isin", "", "name", "performance", "", "mAveragePrice", "Ljava/math/BigDecimal;", "mMarketPrice", "mQuantity", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Double;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIsin$annotations", "getIsin", "()Ljava/lang/String;", "setIsin", "(Ljava/lang/String;)V", "getName$annotations", "getName", "setName", "getPerformance$annotations", "getPerformance", "()Ljava/lang/Double;", "setPerformance", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getMAveragePrice$data_playStoreRelease$annotations", "getMAveragePrice$data_playStoreRelease", "()Ljava/math/BigDecimal;", "setMAveragePrice$data_playStoreRelease", "(Ljava/math/BigDecimal;)V", "averagePrice", "getAveragePrice", "getMMarketPrice$data_playStoreRelease$annotations", "getMMarketPrice$data_playStoreRelease", "setMMarketPrice$data_playStoreRelease", "marketPrice", "getMarketPrice", "getMQuantity$data_playStoreRelease$annotations", "getMQuantity$data_playStoreRelease", "setMQuantity$data_playStoreRelease", "quantity", "getQuantity", "()D", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final class Instrument {

        @SerializedName("isin")
        private String isin;

        @SerializedName("averagePrice")
        private BigDecimal mAveragePrice;

        @SerializedName("marketPrice")
        private BigDecimal mMarketPrice;

        @SerializedName("quantity")
        private Double mQuantity;

        @SerializedName("name")
        private String name;

        @SerializedName("performance")
        private Double performance;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.Asset$Instrument$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = Asset.Instrument._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.Asset$Instrument$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = Asset.Instrument._childSerializers$_anonymous_$0();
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

        @SerialName("isin")
        public static /* synthetic */ void getIsin$annotations() {
        }

        @SerialName("averagePrice")
        public static /* synthetic */ void getMAveragePrice$data_playStoreRelease$annotations() {
        }

        @SerialName("marketPrice")
        public static /* synthetic */ void getMMarketPrice$data_playStoreRelease$annotations() {
        }

        @SerialName("quantity")
        public static /* synthetic */ void getMQuantity$data_playStoreRelease$annotations() {
        }

        @SerialName("name")
        public static /* synthetic */ void getName$annotations() {
        }

        @SerialName("performance")
        public static /* synthetic */ void getPerformance$annotations() {
        }

        /* compiled from: Asset.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/Asset$Instrument$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/Asset$Instrument;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Instrument> serializer() {
                return Asset$Instrument$$serializer.INSTANCE;
            }
        }

        public Instrument() {
        }

        public /* synthetic */ Instrument(int i, String str, String str2, Double d, BigDecimal bigDecimal, BigDecimal bigDecimal2, Double d2, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.isin = null;
            } else {
                this.isin = str;
            }
            if ((i & 2) == 0) {
                this.name = null;
            } else {
                this.name = str2;
            }
            if ((i & 4) == 0) {
                this.performance = null;
            } else {
                this.performance = d;
            }
            if ((i & 8) == 0) {
                this.mAveragePrice = null;
            } else {
                this.mAveragePrice = bigDecimal;
            }
            if ((i & 16) == 0) {
                this.mMarketPrice = null;
            } else {
                this.mMarketPrice = bigDecimal2;
            }
            if ((i & 32) == 0) {
                this.mQuantity = null;
            } else {
                this.mQuantity = d2;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Instrument self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.isin != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.isin);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.name != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.name);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.performance != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, DoubleSerializer.INSTANCE, self.performance);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.mAveragePrice != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.mAveragePrice);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.mMarketPrice != null) {
                output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.mMarketPrice);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.mQuantity == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 5, DoubleSerializer.INSTANCE, self.mQuantity);
        }

        public final String getIsin() {
            return this.isin;
        }

        public final void setIsin(String str) {
            this.isin = str;
        }

        public final String getName() {
            return this.name;
        }

        public final void setName(String str) {
            this.name = str;
        }

        public final Double getPerformance() {
            return this.performance;
        }

        public final void setPerformance(Double d) {
            this.performance = d;
        }

        /* renamed from: getMAveragePrice$data_playStoreRelease, reason: from getter */
        public final BigDecimal getMAveragePrice() {
            return this.mAveragePrice;
        }

        public final void setMAveragePrice$data_playStoreRelease(BigDecimal bigDecimal) {
            this.mAveragePrice = bigDecimal;
        }

        public final BigDecimal getAveragePrice() {
            BigDecimal bigDecimal = this.mAveragePrice;
            if (bigDecimal != null) {
                return bigDecimal;
            }
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            return ZERO;
        }

        /* renamed from: getMMarketPrice$data_playStoreRelease, reason: from getter */
        public final BigDecimal getMMarketPrice() {
            return this.mMarketPrice;
        }

        public final void setMMarketPrice$data_playStoreRelease(BigDecimal bigDecimal) {
            this.mMarketPrice = bigDecimal;
        }

        public final BigDecimal getMarketPrice() {
            BigDecimal bigDecimal = this.mMarketPrice;
            if (bigDecimal != null) {
                return bigDecimal;
            }
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            return ZERO;
        }

        /* renamed from: getMQuantity$data_playStoreRelease, reason: from getter */
        public final Double getMQuantity() {
            return this.mQuantity;
        }

        public final void setMQuantity$data_playStoreRelease(Double d) {
            this.mQuantity = d;
        }

        public final double getQuantity() {
            Double d = this.mQuantity;
            if (d != null) {
                return d.doubleValue();
            }
            return 0.0d;
        }
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        this.id = str;
    }

    /* renamed from: getMMarketValue$data_playStoreRelease, reason: from getter */
    public final BigDecimal getMMarketValue() {
        return this.mMarketValue;
    }

    public final void setMMarketValue$data_playStoreRelease(BigDecimal bigDecimal) {
        this.mMarketValue = bigDecimal;
    }

    public final BigDecimal getMarketValue() {
        BigDecimal bigDecimal = this.mMarketValue;
        if (bigDecimal != null) {
            return bigDecimal;
        }
        BigDecimal ZERO = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        return ZERO;
    }

    public final String getName() {
        return "assetclass." + this.id + ".title";
    }

    /* renamed from: getMWeight$data_playStoreRelease, reason: from getter */
    public final Float getMWeight() {
        return this.mWeight;
    }

    public final void setMWeight$data_playStoreRelease(Float f) {
        this.mWeight = f;
    }

    public final float getWeight() {
        Float f = this.mWeight;
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public final Instrument[] getInstruments() {
        return this.instruments;
    }

    public final void setInstruments(Instrument[] instrumentArr) {
        this.instruments = instrumentArr;
    }
}
