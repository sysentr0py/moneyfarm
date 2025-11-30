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
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: ModelPortfolioBreakdownEntity.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0003*+,B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u000bHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017¨\u0006-"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity;", "Ljava/io/Serializable;", "fundName", "", "kidUrl", "instruments", "", "Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity$Instrument;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFundName$annotations", "()V", "getFundName", "()Ljava/lang/String;", "getKidUrl$annotations", "getKidUrl", "getInstruments$annotations", "getInstruments", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Instrument", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class ModelPortfolioBreakdownEntity implements java.io.Serializable {

    @SerializedName("fundName")
    private final String fundName;

    @SerializedName("instruments")
    private final List<Instrument> instruments;

    @SerializedName("kidUrl")
    private final String kidUrl;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolioBreakdownEntity$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = ModelPortfolioBreakdownEntity._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(ModelPortfolioBreakdownEntity$Instrument$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModelPortfolioBreakdownEntity copy$default(ModelPortfolioBreakdownEntity modelPortfolioBreakdownEntity, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = modelPortfolioBreakdownEntity.fundName;
        }
        if ((i & 2) != 0) {
            str2 = modelPortfolioBreakdownEntity.kidUrl;
        }
        if ((i & 4) != 0) {
            list = modelPortfolioBreakdownEntity.instruments;
        }
        return modelPortfolioBreakdownEntity.copy(str, str2, list);
    }

    @SerialName("fundName")
    public static /* synthetic */ void getFundName$annotations() {
    }

    @SerialName("instruments")
    public static /* synthetic */ void getInstruments$annotations() {
    }

    @SerialName("kidUrl")
    public static /* synthetic */ void getKidUrl$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getFundName() {
        return this.fundName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getKidUrl() {
        return this.kidUrl;
    }

    public final List<Instrument> component3() {
        return this.instruments;
    }

    public final ModelPortfolioBreakdownEntity copy(String fundName, String kidUrl, List<Instrument> instruments) {
        Intrinsics.checkNotNullParameter(fundName, "fundName");
        Intrinsics.checkNotNullParameter(kidUrl, "kidUrl");
        Intrinsics.checkNotNullParameter(instruments, "instruments");
        return new ModelPortfolioBreakdownEntity(fundName, kidUrl, instruments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelPortfolioBreakdownEntity)) {
            return false;
        }
        ModelPortfolioBreakdownEntity modelPortfolioBreakdownEntity = (ModelPortfolioBreakdownEntity) other;
        return Intrinsics.areEqual(this.fundName, modelPortfolioBreakdownEntity.fundName) && Intrinsics.areEqual(this.kidUrl, modelPortfolioBreakdownEntity.kidUrl) && Intrinsics.areEqual(this.instruments, modelPortfolioBreakdownEntity.instruments);
    }

    public int hashCode() {
        return (((this.fundName.hashCode() * 31) + this.kidUrl.hashCode()) * 31) + this.instruments.hashCode();
    }

    public String toString() {
        return "ModelPortfolioBreakdownEntity(fundName=" + this.fundName + ", kidUrl=" + this.kidUrl + ", instruments=" + this.instruments + ")";
    }

    /* compiled from: ModelPortfolioBreakdownEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ModelPortfolioBreakdownEntity> serializer() {
            return ModelPortfolioBreakdownEntity$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ModelPortfolioBreakdownEntity(int i, String str, String str2, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, ModelPortfolioBreakdownEntity$$serializer.INSTANCE.getDescriptor());
        }
        this.fundName = str;
        this.kidUrl = str2;
        this.instruments = list;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(ModelPortfolioBreakdownEntity self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.fundName);
        output.encodeStringElement(serialDesc, 1, self.kidUrl);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.instruments);
    }

    public ModelPortfolioBreakdownEntity(String fundName, String kidUrl, List<Instrument> instruments) {
        Intrinsics.checkNotNullParameter(fundName, "fundName");
        Intrinsics.checkNotNullParameter(kidUrl, "kidUrl");
        Intrinsics.checkNotNullParameter(instruments, "instruments");
        this.fundName = fundName;
        this.kidUrl = kidUrl;
        this.instruments = instruments;
    }

    public final String getFundName() {
        return this.fundName;
    }

    public final String getKidUrl() {
        return this.kidUrl;
    }

    public final List<Instrument> getInstruments() {
        return this.instruments;
    }

    /* compiled from: ModelPortfolioBreakdownEntity.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002-.B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tBA\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J1\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u000bHÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001J%\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\b,R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0019¨\u0006/"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity$Instrument;", "Ljava/io/Serializable;", "assetClassId", "", "displayName", "kidUrl", "weight", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;D)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;DLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAssetClassId$annotations", "()V", "getAssetClassId", "()Ljava/lang/String;", "getDisplayName$annotations", "getDisplayName", "getKidUrl$annotations", "getKidUrl", "getWeight$annotations", "getWeight", "()D", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Instrument implements java.io.Serializable {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("assetClassId")
        private final String assetClassId;

        @SerializedName("displayName")
        private final String displayName;

        @SerializedName("kidUrl")
        private final String kidUrl;

        @SerializedName("weight")
        private final double weight;

        public static /* synthetic */ Instrument copy$default(Instrument instrument, String str, String str2, String str3, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                str = instrument.assetClassId;
            }
            if ((i & 2) != 0) {
                str2 = instrument.displayName;
            }
            if ((i & 4) != 0) {
                str3 = instrument.kidUrl;
            }
            if ((i & 8) != 0) {
                d = instrument.weight;
            }
            String str4 = str3;
            return instrument.copy(str, str2, str4, d);
        }

        @SerialName("assetClassId")
        public static /* synthetic */ void getAssetClassId$annotations() {
        }

        @SerialName("displayName")
        public static /* synthetic */ void getDisplayName$annotations() {
        }

        @SerialName("kidUrl")
        public static /* synthetic */ void getKidUrl$annotations() {
        }

        @SerialName("weight")
        public static /* synthetic */ void getWeight$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getAssetClassId() {
            return this.assetClassId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        /* renamed from: component3, reason: from getter */
        public final String getKidUrl() {
            return this.kidUrl;
        }

        /* renamed from: component4, reason: from getter */
        public final double getWeight() {
            return this.weight;
        }

        public final Instrument copy(String assetClassId, String displayName, String kidUrl, double weight) {
            Intrinsics.checkNotNullParameter(assetClassId, "assetClassId");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(kidUrl, "kidUrl");
            return new Instrument(assetClassId, displayName, kidUrl, weight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Instrument)) {
                return false;
            }
            Instrument instrument = (Instrument) other;
            return Intrinsics.areEqual(this.assetClassId, instrument.assetClassId) && Intrinsics.areEqual(this.displayName, instrument.displayName) && Intrinsics.areEqual(this.kidUrl, instrument.kidUrl) && Double.compare(this.weight, instrument.weight) == 0;
        }

        public int hashCode() {
            return (((((this.assetClassId.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.kidUrl.hashCode()) * 31) + Double.hashCode(this.weight);
        }

        public String toString() {
            return "Instrument(assetClassId=" + this.assetClassId + ", displayName=" + this.displayName + ", kidUrl=" + this.kidUrl + ", weight=" + this.weight + ")";
        }

        /* compiled from: ModelPortfolioBreakdownEntity.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity$Instrument$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity$Instrument;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Instrument> serializer() {
                return ModelPortfolioBreakdownEntity$Instrument$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Instrument(int i, String str, String str2, String str3, double d, SerializationConstructorMarker serializationConstructorMarker) {
            if (15 != (i & 15)) {
                PluginExceptionsKt.throwMissingFieldException(i, 15, ModelPortfolioBreakdownEntity$Instrument$$serializer.INSTANCE.getDescriptor());
            }
            this.assetClassId = str;
            this.displayName = str2;
            this.kidUrl = str3;
            this.weight = d;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Instrument self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.assetClassId);
            output.encodeStringElement(serialDesc, 1, self.displayName);
            output.encodeStringElement(serialDesc, 2, self.kidUrl);
            output.encodeDoubleElement(serialDesc, 3, self.weight);
        }

        public Instrument(String assetClassId, String displayName, String kidUrl, double d) {
            Intrinsics.checkNotNullParameter(assetClassId, "assetClassId");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(kidUrl, "kidUrl");
            this.assetClassId = assetClassId;
            this.displayName = displayName;
            this.kidUrl = kidUrl;
            this.weight = d;
        }

        public final String getAssetClassId() {
            return this.assetClassId;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final String getKidUrl() {
            return this.kidUrl;
        }

        public final double getWeight() {
            return this.weight;
        }
    }
}
