package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.Portfolio;
import com.moneyfarm.data.publicApi.PortfolioRecommendations;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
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
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: PortfolioRecommendations.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0003%&'B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\nHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendations;", "", "recommendationId", "", "availablePortfolios", "", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendations$AvailablePortfolio;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRecommendationId$annotations", "()V", "getRecommendationId", "()Ljava/lang/String;", "getAvailablePortfolios$annotations", "getAvailablePortfolios", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "AvailablePortfolio", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class PortfolioRecommendations {

    @SerializedName("availablePortfolios")
    private final List<AvailablePortfolio> availablePortfolios;

    @SerializedName("recommendationId")
    private final String recommendationId;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioRecommendations$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = PortfolioRecommendations._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(PortfolioRecommendations$AvailablePortfolio$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PortfolioRecommendations copy$default(PortfolioRecommendations portfolioRecommendations, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = portfolioRecommendations.recommendationId;
        }
        if ((i & 2) != 0) {
            list = portfolioRecommendations.availablePortfolios;
        }
        return portfolioRecommendations.copy(str, list);
    }

    @SerialName("availablePortfolios")
    public static /* synthetic */ void getAvailablePortfolios$annotations() {
    }

    @SerialName("recommendationId")
    public static /* synthetic */ void getRecommendationId$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final List<AvailablePortfolio> component2() {
        return this.availablePortfolios;
    }

    public final PortfolioRecommendations copy(String recommendationId, List<AvailablePortfolio> availablePortfolios) {
        Intrinsics.checkNotNullParameter(recommendationId, "recommendationId");
        Intrinsics.checkNotNullParameter(availablePortfolios, "availablePortfolios");
        return new PortfolioRecommendations(recommendationId, availablePortfolios);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioRecommendations)) {
            return false;
        }
        PortfolioRecommendations portfolioRecommendations = (PortfolioRecommendations) other;
        return Intrinsics.areEqual(this.recommendationId, portfolioRecommendations.recommendationId) && Intrinsics.areEqual(this.availablePortfolios, portfolioRecommendations.availablePortfolios);
    }

    public int hashCode() {
        return (this.recommendationId.hashCode() * 31) + this.availablePortfolios.hashCode();
    }

    public String toString() {
        return "PortfolioRecommendations(recommendationId=" + this.recommendationId + ", availablePortfolios=" + this.availablePortfolios + ")";
    }

    /* compiled from: PortfolioRecommendations.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendations$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendations;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PortfolioRecommendations> serializer() {
            return PortfolioRecommendations$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PortfolioRecommendations(int i, String str, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, PortfolioRecommendations$$serializer.INSTANCE.getDescriptor());
        }
        this.recommendationId = str;
        this.availablePortfolios = list;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(PortfolioRecommendations self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.recommendationId);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.availablePortfolios);
    }

    public PortfolioRecommendations(String recommendationId, List<AvailablePortfolio> availablePortfolios) {
        Intrinsics.checkNotNullParameter(recommendationId, "recommendationId");
        Intrinsics.checkNotNullParameter(availablePortfolios, "availablePortfolios");
        this.recommendationId = recommendationId;
        this.availablePortfolios = availablePortfolios;
    }

    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final List<AvailablePortfolio> getAvailablePortfolios() {
        return this.availablePortfolios;
    }

    /* compiled from: PortfolioRecommendations.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB7\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J'\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0007HÖ\u0001J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0017¨\u0006+"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendations$AvailablePortfolio;", "", "riskLevel", "", "status", "Lcom/moneyfarm/data/publicApi/Portfolio$Suitability;", "modelPortfolioId", "", "<init>", "(ILcom/moneyfarm/data/publicApi/Portfolio$Suitability;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILcom/moneyfarm/data/publicApi/Portfolio$Suitability;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRiskLevel$annotations", "()V", "getRiskLevel", "()I", "getStatus$annotations", "getStatus", "()Lcom/moneyfarm/data/publicApi/Portfolio$Suitability;", "getModelPortfolioId$annotations", "getModelPortfolioId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class AvailablePortfolio {

        @SerializedName("modelPortfolioId")
        private final String modelPortfolioId;

        @SerializedName("riskLevel")
        private final int riskLevel;

        @SerializedName("status")
        private final Portfolio.Suitability status;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioRecommendations$AvailablePortfolio$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = PortfolioRecommendations.AvailablePortfolio._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), null};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.Portfolio.Suitability", Portfolio.Suitability.values(), new String[]{"unsuitable-conservative", "suitable-conservative", "suitable-lower-risk", "suitable-recommended-risk", "suitable-higher-risk", "suitable-aggressive", "unsuitable-aggressive"}, new Annotation[][]{null, null, null, null, null, null, null}, null);
        }

        public static /* synthetic */ AvailablePortfolio copy$default(AvailablePortfolio availablePortfolio, int i, Portfolio.Suitability suitability, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = availablePortfolio.riskLevel;
            }
            if ((i2 & 2) != 0) {
                suitability = availablePortfolio.status;
            }
            if ((i2 & 4) != 0) {
                str = availablePortfolio.modelPortfolioId;
            }
            return availablePortfolio.copy(i, suitability, str);
        }

        @SerialName("modelPortfolioId")
        public static /* synthetic */ void getModelPortfolioId$annotations() {
        }

        @SerialName("riskLevel")
        public static /* synthetic */ void getRiskLevel$annotations() {
        }

        @SerialName("status")
        public static /* synthetic */ void getStatus$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final int getRiskLevel() {
            return this.riskLevel;
        }

        /* renamed from: component2, reason: from getter */
        public final Portfolio.Suitability getStatus() {
            return this.status;
        }

        /* renamed from: component3, reason: from getter */
        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        public final AvailablePortfolio copy(int riskLevel, Portfolio.Suitability status, String modelPortfolioId) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            return new AvailablePortfolio(riskLevel, status, modelPortfolioId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AvailablePortfolio)) {
                return false;
            }
            AvailablePortfolio availablePortfolio = (AvailablePortfolio) other;
            return this.riskLevel == availablePortfolio.riskLevel && this.status == availablePortfolio.status && Intrinsics.areEqual(this.modelPortfolioId, availablePortfolio.modelPortfolioId);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.riskLevel) * 31) + this.status.hashCode()) * 31) + this.modelPortfolioId.hashCode();
        }

        public String toString() {
            return "AvailablePortfolio(riskLevel=" + this.riskLevel + ", status=" + this.status + ", modelPortfolioId=" + this.modelPortfolioId + ")";
        }

        /* compiled from: PortfolioRecommendations.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendations$AvailablePortfolio$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendations$AvailablePortfolio;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<AvailablePortfolio> serializer() {
                return PortfolioRecommendations$AvailablePortfolio$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ AvailablePortfolio(int i, int i2, Portfolio.Suitability suitability, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, PortfolioRecommendations$AvailablePortfolio$$serializer.INSTANCE.getDescriptor());
            }
            this.riskLevel = i2;
            this.status = suitability;
            this.modelPortfolioId = str;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(AvailablePortfolio self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeIntElement(serialDesc, 0, self.riskLevel);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.status);
            output.encodeStringElement(serialDesc, 2, self.modelPortfolioId);
        }

        public AvailablePortfolio(int i, Portfolio.Suitability status, String modelPortfolioId) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            this.riskLevel = i;
            this.status = status;
            this.modelPortfolioId = modelPortfolioId;
        }

        public final int getRiskLevel() {
            return this.riskLevel;
        }

        public final Portfolio.Suitability getStatus() {
            return this.status;
        }

        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }
    }
}
