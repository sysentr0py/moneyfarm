package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.sections.certificates.GsRoute;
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

/* compiled from: ExAnteAcceptReportResponse.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006$"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/ExAnteAcceptReportResponse;", "", "documentId", "", GsRoute.TRADING_ORDER_ID_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDocumentId$annotations", "()V", "getDocumentId", "()Ljava/lang/String;", "getTradingOrderId$annotations", "getTradingOrderId", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class ExAnteAcceptReportResponse {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("documentId")
    private final String documentId;

    @SerializedName(GsRoute.TRADING_ORDER_ID_KEY)
    private final String tradingOrderId;

    public static /* synthetic */ ExAnteAcceptReportResponse copy$default(ExAnteAcceptReportResponse exAnteAcceptReportResponse, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = exAnteAcceptReportResponse.documentId;
        }
        if ((i & 2) != 0) {
            str2 = exAnteAcceptReportResponse.tradingOrderId;
        }
        return exAnteAcceptReportResponse.copy(str, str2);
    }

    @SerialName("documentId")
    public static /* synthetic */ void getDocumentId$annotations() {
    }

    @SerialName(GsRoute.TRADING_ORDER_ID_KEY)
    public static /* synthetic */ void getTradingOrderId$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getDocumentId() {
        return this.documentId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTradingOrderId() {
        return this.tradingOrderId;
    }

    public final ExAnteAcceptReportResponse copy(String documentId, String tradingOrderId) {
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        Intrinsics.checkNotNullParameter(tradingOrderId, "tradingOrderId");
        return new ExAnteAcceptReportResponse(documentId, tradingOrderId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExAnteAcceptReportResponse)) {
            return false;
        }
        ExAnteAcceptReportResponse exAnteAcceptReportResponse = (ExAnteAcceptReportResponse) other;
        return Intrinsics.areEqual(this.documentId, exAnteAcceptReportResponse.documentId) && Intrinsics.areEqual(this.tradingOrderId, exAnteAcceptReportResponse.tradingOrderId);
    }

    public int hashCode() {
        return (this.documentId.hashCode() * 31) + this.tradingOrderId.hashCode();
    }

    public String toString() {
        return "ExAnteAcceptReportResponse(documentId=" + this.documentId + ", tradingOrderId=" + this.tradingOrderId + ")";
    }

    /* compiled from: ExAnteAcceptReportResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/ExAnteAcceptReportResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/ExAnteAcceptReportResponse;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ExAnteAcceptReportResponse> serializer() {
            return ExAnteAcceptReportResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ExAnteAcceptReportResponse(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, ExAnteAcceptReportResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.documentId = str;
        this.tradingOrderId = str2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(ExAnteAcceptReportResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.documentId);
        output.encodeStringElement(serialDesc, 1, self.tradingOrderId);
    }

    public ExAnteAcceptReportResponse(String documentId, String tradingOrderId) {
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        Intrinsics.checkNotNullParameter(tradingOrderId, "tradingOrderId");
        this.documentId = documentId;
        this.tradingOrderId = tradingOrderId;
    }

    public final String getDocumentId() {
        return this.documentId;
    }

    public final String getTradingOrderId() {
        return this.tradingOrderId;
    }
}
