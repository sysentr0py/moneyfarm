package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J%\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0001¢\u0006\u0002\b\u001dR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006 "}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest;", "", "modelPortfolioId", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getModelPortfolioId$annotations", "()V", "getModelPortfolioId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("modelPortfolioId")
    private final String modelPortfolioId;

    public static /* synthetic */ PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest copy$default(PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest portfolioRecommendationsExAnteSuitabilityReportGenerateRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = portfolioRecommendationsExAnteSuitabilityReportGenerateRequest.modelPortfolioId;
        }
        return portfolioRecommendationsExAnteSuitabilityReportGenerateRequest.copy(str);
    }

    @SerialName("modelPortfolioId")
    public static /* synthetic */ void getModelPortfolioId$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getModelPortfolioId() {
        return this.modelPortfolioId;
    }

    public final PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest copy(String modelPortfolioId) {
        Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
        return new PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest(modelPortfolioId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest) && Intrinsics.areEqual(this.modelPortfolioId, ((PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest) other).modelPortfolioId);
    }

    public int hashCode() {
        return this.modelPortfolioId.hashCode();
    }

    public String toString() {
        return "PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest(modelPortfolioId=" + this.modelPortfolioId + ")";
    }

    /* compiled from: PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest> serializer() {
            return PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest(int i, String str, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.modelPortfolioId = str;
    }

    public PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest(String modelPortfolioId) {
        Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
        this.modelPortfolioId = modelPortfolioId;
    }

    public final String getModelPortfolioId() {
        return this.modelPortfolioId;
    }
}
