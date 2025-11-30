package com.moneyfarm.data.publicApi;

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

/* compiled from: ChangePortfolioModelRequest.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006$"}, d2 = {"Lcom/moneyfarm/data/publicApi/ChangePortfolioModelRequest;", "", "recommendationId", "", "modelPortfolioId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRecommendationId$annotations", "()V", "getRecommendationId", "()Ljava/lang/String;", "getModelPortfolioId$annotations", "getModelPortfolioId", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class ChangePortfolioModelRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("modelPortfolioId")
    private final String modelPortfolioId;

    @SerializedName("recommendationId")
    private final String recommendationId;

    public static /* synthetic */ ChangePortfolioModelRequest copy$default(ChangePortfolioModelRequest changePortfolioModelRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = changePortfolioModelRequest.recommendationId;
        }
        if ((i & 2) != 0) {
            str2 = changePortfolioModelRequest.modelPortfolioId;
        }
        return changePortfolioModelRequest.copy(str, str2);
    }

    @SerialName("modelPortfolioId")
    public static /* synthetic */ void getModelPortfolioId$annotations() {
    }

    @SerialName("recommendationId")
    public static /* synthetic */ void getRecommendationId$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getRecommendationId() {
        return this.recommendationId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getModelPortfolioId() {
        return this.modelPortfolioId;
    }

    public final ChangePortfolioModelRequest copy(String recommendationId, String modelPortfolioId) {
        Intrinsics.checkNotNullParameter(recommendationId, "recommendationId");
        Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
        return new ChangePortfolioModelRequest(recommendationId, modelPortfolioId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChangePortfolioModelRequest)) {
            return false;
        }
        ChangePortfolioModelRequest changePortfolioModelRequest = (ChangePortfolioModelRequest) other;
        return Intrinsics.areEqual(this.recommendationId, changePortfolioModelRequest.recommendationId) && Intrinsics.areEqual(this.modelPortfolioId, changePortfolioModelRequest.modelPortfolioId);
    }

    public int hashCode() {
        return (this.recommendationId.hashCode() * 31) + this.modelPortfolioId.hashCode();
    }

    public String toString() {
        return "ChangePortfolioModelRequest(recommendationId=" + this.recommendationId + ", modelPortfolioId=" + this.modelPortfolioId + ")";
    }

    /* compiled from: ChangePortfolioModelRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/ChangePortfolioModelRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/ChangePortfolioModelRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ChangePortfolioModelRequest> serializer() {
            return ChangePortfolioModelRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ChangePortfolioModelRequest(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, ChangePortfolioModelRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.recommendationId = str;
        this.modelPortfolioId = str2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(ChangePortfolioModelRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.recommendationId);
        output.encodeStringElement(serialDesc, 1, self.modelPortfolioId);
    }

    public ChangePortfolioModelRequest(String recommendationId, String modelPortfolioId) {
        Intrinsics.checkNotNullParameter(recommendationId, "recommendationId");
        Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
        this.recommendationId = recommendationId;
        this.modelPortfolioId = modelPortfolioId;
    }

    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final String getModelPortfolioId() {
        return this.modelPortfolioId;
    }
}
