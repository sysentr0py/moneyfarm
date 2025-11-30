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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J'\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\nHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0014¨\u0006*"}, d2 = {"Lcom/moneyfarm/data/network/model/ReportDetails;", "", "detailsMarkdown", "Lcom/moneyfarm/data/network/model/DetailsMarkdown;", "createdAt", "", "externalId", "<init>", "(Lcom/moneyfarm/data/network/model/DetailsMarkdown;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/network/model/DetailsMarkdown;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDetailsMarkdown$annotations", "()V", "getDetailsMarkdown", "()Lcom/moneyfarm/data/network/model/DetailsMarkdown;", "getCreatedAt$annotations", "getCreatedAt", "()Ljava/lang/String;", "getExternalId$annotations", "getExternalId", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class ReportDetails {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("createdAt")
    private final String createdAt;

    @SerializedName("detailsMarkdown")
    private final DetailsMarkdown detailsMarkdown;

    @SerializedName("externalId")
    private final String externalId;

    public static /* synthetic */ ReportDetails copy$default(ReportDetails reportDetails, DetailsMarkdown detailsMarkdown, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            detailsMarkdown = reportDetails.detailsMarkdown;
        }
        if ((i & 2) != 0) {
            str = reportDetails.createdAt;
        }
        if ((i & 4) != 0) {
            str2 = reportDetails.externalId;
        }
        return reportDetails.copy(detailsMarkdown, str, str2);
    }

    @SerialName("createdAt")
    public static /* synthetic */ void getCreatedAt$annotations() {
    }

    @SerialName("detailsMarkdown")
    public static /* synthetic */ void getDetailsMarkdown$annotations() {
    }

    @SerialName("externalId")
    public static /* synthetic */ void getExternalId$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final DetailsMarkdown getDetailsMarkdown() {
        return this.detailsMarkdown;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* renamed from: component3, reason: from getter */
    public final String getExternalId() {
        return this.externalId;
    }

    public final ReportDetails copy(DetailsMarkdown detailsMarkdown, String createdAt, String externalId) {
        Intrinsics.checkNotNullParameter(detailsMarkdown, "detailsMarkdown");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(externalId, "externalId");
        return new ReportDetails(detailsMarkdown, createdAt, externalId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportDetails)) {
            return false;
        }
        ReportDetails reportDetails = (ReportDetails) other;
        return Intrinsics.areEqual(this.detailsMarkdown, reportDetails.detailsMarkdown) && Intrinsics.areEqual(this.createdAt, reportDetails.createdAt) && Intrinsics.areEqual(this.externalId, reportDetails.externalId);
    }

    public int hashCode() {
        return (((this.detailsMarkdown.hashCode() * 31) + this.createdAt.hashCode()) * 31) + this.externalId.hashCode();
    }

    public String toString() {
        return "ReportDetails(detailsMarkdown=" + this.detailsMarkdown + ", createdAt=" + this.createdAt + ", externalId=" + this.externalId + ")";
    }

    /* compiled from: PortfolioReportModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/network/model/ReportDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/network/model/ReportDetails;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ReportDetails> serializer() {
            return ReportDetails$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ReportDetails(int i, DetailsMarkdown detailsMarkdown, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, ReportDetails$$serializer.INSTANCE.getDescriptor());
        }
        this.detailsMarkdown = detailsMarkdown;
        this.createdAt = str;
        this.externalId = str2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(ReportDetails self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, DetailsMarkdown$$serializer.INSTANCE, self.detailsMarkdown);
        output.encodeStringElement(serialDesc, 1, self.createdAt);
        output.encodeStringElement(serialDesc, 2, self.externalId);
    }

    public ReportDetails(DetailsMarkdown detailsMarkdown, String createdAt, String externalId) {
        Intrinsics.checkNotNullParameter(detailsMarkdown, "detailsMarkdown");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(externalId, "externalId");
        this.detailsMarkdown = detailsMarkdown;
        this.createdAt = createdAt;
        this.externalId = externalId;
    }

    public final DetailsMarkdown getDetailsMarkdown() {
        return this.detailsMarkdown;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getExternalId() {
        return this.externalId;
    }
}
