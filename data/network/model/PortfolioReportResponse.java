package com.moneyfarm.data.network.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: PortfolioReportModels.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/moneyfarm/data/network/model/PortfolioReportResponse;", "", "reportDetails", "Lcom/moneyfarm/data/network/model/ReportDetails;", "status", "", "<init>", "(Lcom/moneyfarm/data/network/model/ReportDetails;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/network/model/ReportDetails;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getReportDetails$annotations", "()V", "getReportDetails", "()Lcom/moneyfarm/data/network/model/ReportDetails;", "getStatus$annotations", "getStatus", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class PortfolioReportResponse {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("reportDetails")
    private final ReportDetails reportDetails;

    @SerializedName("status")
    private final String status;

    public static /* synthetic */ PortfolioReportResponse copy$default(PortfolioReportResponse portfolioReportResponse, ReportDetails reportDetails, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            reportDetails = portfolioReportResponse.reportDetails;
        }
        if ((i & 2) != 0) {
            str = portfolioReportResponse.status;
        }
        return portfolioReportResponse.copy(reportDetails, str);
    }

    @SerialName("reportDetails")
    public static /* synthetic */ void getReportDetails$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final ReportDetails getReportDetails() {
        return this.reportDetails;
    }

    /* renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final PortfolioReportResponse copy(ReportDetails reportDetails, String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new PortfolioReportResponse(reportDetails, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioReportResponse)) {
            return false;
        }
        PortfolioReportResponse portfolioReportResponse = (PortfolioReportResponse) other;
        return Intrinsics.areEqual(this.reportDetails, portfolioReportResponse.reportDetails) && Intrinsics.areEqual(this.status, portfolioReportResponse.status);
    }

    public int hashCode() {
        ReportDetails reportDetails = this.reportDetails;
        return ((reportDetails == null ? 0 : reportDetails.hashCode()) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "PortfolioReportResponse(reportDetails=" + this.reportDetails + ", status=" + this.status + ")";
    }

    /* compiled from: PortfolioReportModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/network/model/PortfolioReportResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/network/model/PortfolioReportResponse;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PortfolioReportResponse> serializer() {
            return PortfolioReportResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PortfolioReportResponse(int i, ReportDetails reportDetails, String str, SerializationConstructorMarker serializationConstructorMarker) {
        if (2 != (i & 2)) {
            PluginExceptionsKt.throwMissingFieldException(i, 2, PortfolioReportResponse$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.reportDetails = null;
        } else {
            this.reportDetails = reportDetails;
        }
        this.status = str;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(PortfolioReportResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.reportDetails != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, ReportDetails$$serializer.INSTANCE, self.reportDetails);
        }
        output.encodeStringElement(serialDesc, 1, self.status);
    }

    public PortfolioReportResponse(ReportDetails reportDetails, String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.reportDetails = reportDetails;
        this.status = status;
    }

    public /* synthetic */ PortfolioReportResponse(ReportDetails reportDetails, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : reportDetails, str);
    }

    public final ReportDetails getReportDetails() {
        return this.reportDetails;
    }

    public final String getStatus() {
        return this.status;
    }
}
