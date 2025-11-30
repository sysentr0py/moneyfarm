package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.DoubleArraySerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: IbbotsonInfo.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0013\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 I2\u00020\u0001:\u0003IJKBm\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fBu\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\u0010\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003Jt\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020\u000eHÖ\u0001J\t\u0010?\u001a\u00020@HÖ\u0001J%\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u00002\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020GH\u0001¢\u0006\u0002\bHR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0016\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0019R$\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0019R$\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0019R$\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\u0019R!\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b$\u0010\u0019R!\u0010'\u001a\b\u0012\u0004\u0012\u00020#0\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b(\u0010\u0019R!\u0010*\u001a\b\u0012\u0004\u0012\u00020#0\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b+\u0010\u0019R!\u0010-\u001a\b\u0012\u0004\u0012\u00020#0\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u0010&\u001a\u0004\b.\u0010\u0019R!\u00100\u001a\b\u0012\u0004\u0012\u00020#0\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b1\u0010\u0019¨\u0006L"}, d2 = {"Lcom/moneyfarm/data/legacy/IbbotsonInfo;", "", "presentValue", "", "mMean", "", "", "mPerc0975", "mPerc0725", "mPerc0275", "mPerc0025", "<init>", "(Ljava/lang/Double;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Double;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPresentValue$annotations", "()V", "getPresentValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMMean$annotations", "getMMean", "()Ljava/util/List;", "getMPerc0975$annotations", "getMPerc0975", "getMPerc0725$annotations", "getMPerc0725", "getMPerc0275$annotations", "getMPerc0275", "getMPerc0025$annotations", "getMPerc0025", "mean", "Lcom/moneyfarm/data/legacy/IbbotsonInfo$ProjectedValue;", "getMean", "mean$delegate", "Lkotlin/Lazy;", "perc0975", "getPerc0975", "perc0975$delegate", "perc0725", "getPerc0725", "perc0725$delegate", "perc0275", "getPerc0275", "perc0275$delegate", "perc0025", "getPerc0025", "perc0025$delegate", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Double;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/moneyfarm/data/legacy/IbbotsonInfo;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Companion", "ProjectedValue", "$serializer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class IbbotsonInfo {

    @SerializedName("mean")
    private final List<double[]> mMean;

    @SerializedName("perc0025")
    private final List<double[]> mPerc0025;

    @SerializedName("perc0275")
    private final List<double[]> mPerc0275;

    @SerializedName("perc0725")
    private final List<double[]> mPerc0725;

    @SerializedName("perc0975")
    private final List<double[]> mPerc0975;

    /* renamed from: mean$delegate, reason: from kotlin metadata */
    private final Lazy mean;

    /* renamed from: perc0025$delegate, reason: from kotlin metadata */
    private final Lazy perc0025;

    /* renamed from: perc0275$delegate, reason: from kotlin metadata */
    private final Lazy perc0275;

    /* renamed from: perc0725$delegate, reason: from kotlin metadata */
    private final Lazy perc0725;

    /* renamed from: perc0975$delegate, reason: from kotlin metadata */
    private final Lazy perc0975;

    @SerializedName("presentValue")
    private final Double presentValue;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.IbbotsonInfo$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = IbbotsonInfo._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.IbbotsonInfo$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$20;
            _childSerializers$_anonymous_$20 = IbbotsonInfo._childSerializers$_anonymous_$20();
            return _childSerializers$_anonymous_$20;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.IbbotsonInfo$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$21;
            _childSerializers$_anonymous_$21 = IbbotsonInfo._childSerializers$_anonymous_$21();
            return _childSerializers$_anonymous_$21;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.IbbotsonInfo$$ExternalSyntheticLambda13
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$22;
            _childSerializers$_anonymous_$22 = IbbotsonInfo._childSerializers$_anonymous_$22();
            return _childSerializers$_anonymous_$22;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.IbbotsonInfo$$ExternalSyntheticLambda14
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$23;
            _childSerializers$_anonymous_$23 = IbbotsonInfo._childSerializers$_anonymous_$23();
            return _childSerializers$_anonymous_$23;
        }
    })};

    public IbbotsonInfo() {
        this((Double) null, (List) null, (List) null, (List) null, (List) null, (List) null, 63, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(DoubleArraySerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$20() {
        return new ArrayListSerializer(DoubleArraySerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$21() {
        return new ArrayListSerializer(DoubleArraySerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$22() {
        return new ArrayListSerializer(DoubleArraySerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$23() {
        return new ArrayListSerializer(DoubleArraySerializer.INSTANCE);
    }

    public static /* synthetic */ IbbotsonInfo copy$default(IbbotsonInfo ibbotsonInfo, Double d, List list, List list2, List list3, List list4, List list5, int i, Object obj) {
        if ((i & 1) != 0) {
            d = ibbotsonInfo.presentValue;
        }
        if ((i & 2) != 0) {
            list = ibbotsonInfo.mMean;
        }
        if ((i & 4) != 0) {
            list2 = ibbotsonInfo.mPerc0975;
        }
        if ((i & 8) != 0) {
            list3 = ibbotsonInfo.mPerc0725;
        }
        if ((i & 16) != 0) {
            list4 = ibbotsonInfo.mPerc0275;
        }
        if ((i & 32) != 0) {
            list5 = ibbotsonInfo.mPerc0025;
        }
        List list6 = list4;
        List list7 = list5;
        return ibbotsonInfo.copy(d, list, list2, list3, list6, list7);
    }

    @SerialName("mean")
    public static /* synthetic */ void getMMean$annotations() {
    }

    @SerialName("perc0025")
    public static /* synthetic */ void getMPerc0025$annotations() {
    }

    @SerialName("perc0275")
    public static /* synthetic */ void getMPerc0275$annotations() {
    }

    @SerialName("perc0725")
    public static /* synthetic */ void getMPerc0725$annotations() {
    }

    @SerialName("perc0975")
    public static /* synthetic */ void getMPerc0975$annotations() {
    }

    @SerialName("presentValue")
    public static /* synthetic */ void getPresentValue$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Double getPresentValue() {
        return this.presentValue;
    }

    public final List<double[]> component2() {
        return this.mMean;
    }

    public final List<double[]> component3() {
        return this.mPerc0975;
    }

    public final List<double[]> component4() {
        return this.mPerc0725;
    }

    public final List<double[]> component5() {
        return this.mPerc0275;
    }

    public final List<double[]> component6() {
        return this.mPerc0025;
    }

    public final IbbotsonInfo copy(Double presentValue, List<double[]> mMean, List<double[]> mPerc0975, List<double[]> mPerc0725, List<double[]> mPerc0275, List<double[]> mPerc0025) {
        return new IbbotsonInfo(presentValue, mMean, mPerc0975, mPerc0725, mPerc0275, mPerc0025);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IbbotsonInfo)) {
            return false;
        }
        IbbotsonInfo ibbotsonInfo = (IbbotsonInfo) other;
        return Intrinsics.areEqual((Object) this.presentValue, (Object) ibbotsonInfo.presentValue) && Intrinsics.areEqual(this.mMean, ibbotsonInfo.mMean) && Intrinsics.areEqual(this.mPerc0975, ibbotsonInfo.mPerc0975) && Intrinsics.areEqual(this.mPerc0725, ibbotsonInfo.mPerc0725) && Intrinsics.areEqual(this.mPerc0275, ibbotsonInfo.mPerc0275) && Intrinsics.areEqual(this.mPerc0025, ibbotsonInfo.mPerc0025);
    }

    public int hashCode() {
        Double d = this.presentValue;
        int hashCode = (d == null ? 0 : d.hashCode()) * 31;
        List<double[]> list = this.mMean;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<double[]> list2 = this.mPerc0975;
        int hashCode3 = (hashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<double[]> list3 = this.mPerc0725;
        int hashCode4 = (hashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<double[]> list4 = this.mPerc0275;
        int hashCode5 = (hashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<double[]> list5 = this.mPerc0025;
        return hashCode5 + (list5 != null ? list5.hashCode() : 0);
    }

    public String toString() {
        return "IbbotsonInfo(presentValue=" + this.presentValue + ", mMean=" + this.mMean + ", mPerc0975=" + this.mPerc0975 + ", mPerc0725=" + this.mPerc0725 + ", mPerc0275=" + this.mPerc0275 + ", mPerc0025=" + this.mPerc0025 + ")";
    }

    public /* synthetic */ IbbotsonInfo(int i, Double d, List list, List list2, List list3, List list4, List list5, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.presentValue = null;
        } else {
            this.presentValue = d;
        }
        if ((i & 2) == 0) {
            this.mMean = null;
        } else {
            this.mMean = list;
        }
        if ((i & 4) == 0) {
            this.mPerc0975 = null;
        } else {
            this.mPerc0975 = list2;
        }
        if ((i & 8) == 0) {
            this.mPerc0725 = null;
        } else {
            this.mPerc0725 = list3;
        }
        if ((i & 16) == 0) {
            this.mPerc0275 = null;
        } else {
            this.mPerc0275 = list4;
        }
        if ((i & 32) == 0) {
            this.mPerc0025 = null;
        } else {
            this.mPerc0025 = list5;
        }
        this.mean = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.data.legacy.IbbotsonInfo$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List _init_$lambda$11;
                _init_$lambda$11 = IbbotsonInfo._init_$lambda$11(IbbotsonInfo.this);
                return _init_$lambda$11;
            }
        });
        this.perc0975 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.data.legacy.IbbotsonInfo$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List _init_$lambda$13;
                _init_$lambda$13 = IbbotsonInfo._init_$lambda$13(IbbotsonInfo.this);
                return _init_$lambda$13;
            }
        });
        this.perc0725 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.data.legacy.IbbotsonInfo$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List _init_$lambda$15;
                _init_$lambda$15 = IbbotsonInfo._init_$lambda$15(IbbotsonInfo.this);
                return _init_$lambda$15;
            }
        });
        this.perc0275 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.data.legacy.IbbotsonInfo$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List _init_$lambda$17;
                _init_$lambda$17 = IbbotsonInfo._init_$lambda$17(IbbotsonInfo.this);
                return _init_$lambda$17;
            }
        });
        this.perc0025 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.data.legacy.IbbotsonInfo$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List _init_$lambda$19;
                _init_$lambda$19 = IbbotsonInfo._init_$lambda$19(IbbotsonInfo.this);
                return _init_$lambda$19;
            }
        });
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(IbbotsonInfo self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.presentValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, DoubleSerializer.INSTANCE, self.presentValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.mMean != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.mMean);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.mPerc0975 != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.mPerc0975);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.mPerc0725 != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.mPerc0725);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.mPerc0275 != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.mPerc0275);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.mPerc0025 == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.mPerc0025);
    }

    public IbbotsonInfo(Double d, List<double[]> list, List<double[]> list2, List<double[]> list3, List<double[]> list4, List<double[]> list5) {
        this.presentValue = d;
        this.mMean = list;
        this.mPerc0975 = list2;
        this.mPerc0725 = list3;
        this.mPerc0275 = list4;
        this.mPerc0025 = list5;
        this.mean = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.data.legacy.IbbotsonInfo$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List mean_delegate$lambda$1;
                mean_delegate$lambda$1 = IbbotsonInfo.mean_delegate$lambda$1(IbbotsonInfo.this);
                return mean_delegate$lambda$1;
            }
        });
        this.perc0975 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.data.legacy.IbbotsonInfo$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List perc0975_delegate$lambda$3;
                perc0975_delegate$lambda$3 = IbbotsonInfo.perc0975_delegate$lambda$3(IbbotsonInfo.this);
                return perc0975_delegate$lambda$3;
            }
        });
        this.perc0725 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.data.legacy.IbbotsonInfo$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List perc0725_delegate$lambda$5;
                perc0725_delegate$lambda$5 = IbbotsonInfo.perc0725_delegate$lambda$5(IbbotsonInfo.this);
                return perc0725_delegate$lambda$5;
            }
        });
        this.perc0275 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.data.legacy.IbbotsonInfo$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List perc0275_delegate$lambda$7;
                perc0275_delegate$lambda$7 = IbbotsonInfo.perc0275_delegate$lambda$7(IbbotsonInfo.this);
                return perc0275_delegate$lambda$7;
            }
        });
        this.perc0025 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.data.legacy.IbbotsonInfo$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List perc0025_delegate$lambda$9;
                perc0025_delegate$lambda$9 = IbbotsonInfo.perc0025_delegate$lambda$9(IbbotsonInfo.this);
                return perc0025_delegate$lambda$9;
            }
        });
    }

    public /* synthetic */ IbbotsonInfo(Double d, List list, List list2, List list3, List list4, List list5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : d, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2, (i & 8) != 0 ? null : list3, (i & 16) != 0 ? null : list4, (i & 32) != 0 ? null : list5);
    }

    public final Double getPresentValue() {
        return this.presentValue;
    }

    public final List<double[]> getMMean() {
        return this.mMean;
    }

    public final List<double[]> getMPerc0975() {
        return this.mPerc0975;
    }

    public final List<double[]> getMPerc0725() {
        return this.mPerc0725;
    }

    public final List<double[]> getMPerc0275() {
        return this.mPerc0275;
    }

    public final List<double[]> getMPerc0025() {
        return this.mPerc0025;
    }

    /* compiled from: IbbotsonInfo.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJV\u0010\u000f\u001a\u00020\u00072\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\t2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\t2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\t2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\t2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\tJ\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/data/legacy/IbbotsonInfo$Companion;", "", "<init>", "()V", "isValid", "", "item", "Lcom/moneyfarm/data/legacy/IbbotsonInfo;", "scaleSerie", "", "Lcom/moneyfarm/data/legacy/IbbotsonInfo$ProjectedValue;", "serie", "oneTimeContribution", "", "monthlyContribution", "get", "mean", "", "perc0975", "perc0725", "perc0275", "perc0025", "serializer", "Lkotlinx/serialization/KSerializer;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<IbbotsonInfo> serializer() {
            return IbbotsonInfo$$serializer.INSTANCE;
        }

        public final boolean isValid(IbbotsonInfo item) {
            List<ProjectedValue> mean;
            return item != null && (mean = item.getMean()) != null && (mean.isEmpty() ^ true) && item.getMean().size() == item.getPerc0975().size() && item.getMean().size() == item.getPerc0725().size() && item.getMean().size() == item.getPerc0275().size() && item.getMean().size() == item.getPerc0025().size();
        }

        public final List<ProjectedValue> scaleSerie(List<ProjectedValue> serie, double oneTimeContribution, double monthlyContribution) {
            if (serie == null || serie.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            double d = 0.0d;
            arrayList.add(new ProjectedValue(0.0d, oneTimeContribution));
            int size = serie.size();
            int i = 1;
            while (i < size) {
                double marketValue = serie.get(i).getMarketValue() / serie.get(i - 1).getMarketValue();
                Iterator<Integer> it = new IntRange(1, 12).iterator();
                double d2 = d;
                while (it.hasNext()) {
                    d2 += Math.pow(marketValue, ((IntIterator) it).nextInt() / 12);
                }
                arrayList.add(new ProjectedValue((serie.get(i).getMarketValue() / ((ProjectedValue) CollectionsKt.first((List) serie)).getMarketValue()) - 1.0d, (((ProjectedValue) CollectionsKt.last((List) arrayList)).getMarketValue() * marketValue) + (d2 * monthlyContribution)));
                i++;
                d = 0.0d;
            }
            return arrayList;
        }

        public final IbbotsonInfo get(List<double[]> mean, List<double[]> perc0975, List<double[]> perc0725, List<double[]> perc0275, List<double[]> perc0025) {
            return new IbbotsonInfo((Double) null, mean, perc0975, perc0725, perc0275, perc0025, 1, (DefaultConstructorMarker) null);
        }
    }

    public final List<ProjectedValue> getMean() {
        return (List) this.mean.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _init_$lambda$11(IbbotsonInfo ibbotsonInfo) {
        List<double[]> list = ibbotsonInfo.mMean;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List<double[]> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (double[] dArr : list2) {
            arrayList.add(new ProjectedValue(dArr[0], dArr[1]));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List mean_delegate$lambda$1(IbbotsonInfo ibbotsonInfo) {
        List<double[]> list = ibbotsonInfo.mMean;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List<double[]> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (double[] dArr : list2) {
            arrayList.add(new ProjectedValue(dArr[0], dArr[1]));
        }
        return arrayList;
    }

    public final List<ProjectedValue> getPerc0975() {
        return (List) this.perc0975.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _init_$lambda$13(IbbotsonInfo ibbotsonInfo) {
        List<double[]> list = ibbotsonInfo.mPerc0975;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List<double[]> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (double[] dArr : list2) {
            arrayList.add(new ProjectedValue(dArr[0], dArr[1]));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List perc0975_delegate$lambda$3(IbbotsonInfo ibbotsonInfo) {
        List<double[]> list = ibbotsonInfo.mPerc0975;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List<double[]> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (double[] dArr : list2) {
            arrayList.add(new ProjectedValue(dArr[0], dArr[1]));
        }
        return arrayList;
    }

    public final List<ProjectedValue> getPerc0725() {
        return (List) this.perc0725.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _init_$lambda$15(IbbotsonInfo ibbotsonInfo) {
        List<double[]> list = ibbotsonInfo.mPerc0725;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List<double[]> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (double[] dArr : list2) {
            arrayList.add(new ProjectedValue(dArr[0], dArr[1]));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List perc0725_delegate$lambda$5(IbbotsonInfo ibbotsonInfo) {
        List<double[]> list = ibbotsonInfo.mPerc0725;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List<double[]> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (double[] dArr : list2) {
            arrayList.add(new ProjectedValue(dArr[0], dArr[1]));
        }
        return arrayList;
    }

    public final List<ProjectedValue> getPerc0275() {
        return (List) this.perc0275.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _init_$lambda$17(IbbotsonInfo ibbotsonInfo) {
        List<double[]> list = ibbotsonInfo.mPerc0275;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List<double[]> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (double[] dArr : list2) {
            arrayList.add(new ProjectedValue(dArr[0], dArr[1]));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List perc0275_delegate$lambda$7(IbbotsonInfo ibbotsonInfo) {
        List<double[]> list = ibbotsonInfo.mPerc0275;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List<double[]> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (double[] dArr : list2) {
            arrayList.add(new ProjectedValue(dArr[0], dArr[1]));
        }
        return arrayList;
    }

    public final List<ProjectedValue> getPerc0025() {
        return (List) this.perc0025.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _init_$lambda$19(IbbotsonInfo ibbotsonInfo) {
        List<double[]> list = ibbotsonInfo.mPerc0025;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List<double[]> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (double[] dArr : list2) {
            arrayList.add(new ProjectedValue(dArr[0], dArr[1]));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List perc0025_delegate$lambda$9(IbbotsonInfo ibbotsonInfo) {
        List<double[]> list = ibbotsonInfo.mPerc0025;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List<double[]> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (double[] dArr : list2) {
            arrayList.add(new ProjectedValue(dArr[0], dArr[1]));
        }
        return arrayList;
    }

    /* compiled from: IbbotsonInfo.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/data/legacy/IbbotsonInfo$ProjectedValue;", "", "performance", "", "marketValue", "<init>", "(DD)V", "getPerformance", "()D", "getMarketValue", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ProjectedValue {
        private final double marketValue;
        private final double performance;

        public ProjectedValue(double d, double d2) {
            this.performance = d;
            this.marketValue = d2;
        }

        public final double getMarketValue() {
            return this.marketValue;
        }

        public final double getPerformance() {
            return this.performance;
        }

        public boolean equals(Object other) {
            double d = this.performance;
            ProjectedValue projectedValue = other instanceof ProjectedValue ? (ProjectedValue) other : null;
            return Intrinsics.areEqual(d, projectedValue != null ? Double.valueOf(projectedValue.performance) : null) && this.marketValue == ((ProjectedValue) other).marketValue;
        }

        public int hashCode() {
            return Double.hashCode(this.marketValue) + Double.hashCode(this.performance);
        }

        public String toString() {
            return "ProjectedValue(performance: " + this.performance + ", marketValue: " + this.marketValue + ")";
        }
    }
}
