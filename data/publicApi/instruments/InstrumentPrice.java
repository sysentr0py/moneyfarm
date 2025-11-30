package com.moneyfarm.data.publicApi.instruments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryThread;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: InstrumentPrice.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000234B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nBK\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010#\u001a\u00020\bHÆ\u0003JF\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\fHÖ\u0001J\t\u0010*\u001a\u00020\bHÖ\u0001J%\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001¢\u0006\u0002\b2R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0017\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0017\u0012\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0016R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0017\u0012\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0016R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001d\u0010\u001e¨\u00065"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/InstrumentPrice;", "", SentryThread.JsonKeys.CURRENT, "", "endOfDay", "previousEndOfDay", "opening", "updatedAt", "", "<init>", "(DLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCurrent$annotations", "()V", "getCurrent", "()D", "getEndOfDay$annotations", "getEndOfDay", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPreviousEndOfDay$annotations", "getPreviousEndOfDay", "getOpening$annotations", "getOpening", "getUpdatedAt$annotations", "getUpdatedAt", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "(DLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lcom/moneyfarm/data/publicApi/instruments/InstrumentPrice;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class InstrumentPrice {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(SentryThread.JsonKeys.CURRENT)
    private final double current;

    @SerializedName("endOfDay")
    private final Double endOfDay;

    @SerializedName("opening")
    private final Double opening;

    @SerializedName("previousEndOfDay")
    private final Double previousEndOfDay;

    @SerializedName("updatedAt")
    private final String updatedAt;

    public static /* synthetic */ InstrumentPrice copy$default(InstrumentPrice instrumentPrice, double d, Double d2, Double d3, Double d4, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            d = instrumentPrice.current;
        }
        double d5 = d;
        if ((i & 2) != 0) {
            d2 = instrumentPrice.endOfDay;
        }
        Double d6 = d2;
        if ((i & 4) != 0) {
            d3 = instrumentPrice.previousEndOfDay;
        }
        Double d7 = d3;
        if ((i & 8) != 0) {
            d4 = instrumentPrice.opening;
        }
        Double d8 = d4;
        if ((i & 16) != 0) {
            str = instrumentPrice.updatedAt;
        }
        return instrumentPrice.copy(d5, d6, d7, d8, str);
    }

    @SerialName(SentryThread.JsonKeys.CURRENT)
    public static /* synthetic */ void getCurrent$annotations() {
    }

    @SerialName("endOfDay")
    public static /* synthetic */ void getEndOfDay$annotations() {
    }

    @SerialName("opening")
    public static /* synthetic */ void getOpening$annotations() {
    }

    @SerialName("previousEndOfDay")
    public static /* synthetic */ void getPreviousEndOfDay$annotations() {
    }

    @SerialName("updatedAt")
    public static /* synthetic */ void getUpdatedAt$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final double getCurrent() {
        return this.current;
    }

    /* renamed from: component2, reason: from getter */
    public final Double getEndOfDay() {
        return this.endOfDay;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getPreviousEndOfDay() {
        return this.previousEndOfDay;
    }

    /* renamed from: component4, reason: from getter */
    public final Double getOpening() {
        return this.opening;
    }

    /* renamed from: component5, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final InstrumentPrice copy(double current, Double endOfDay, Double previousEndOfDay, Double opening, String updatedAt) {
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new InstrumentPrice(current, endOfDay, previousEndOfDay, opening, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentPrice)) {
            return false;
        }
        InstrumentPrice instrumentPrice = (InstrumentPrice) other;
        return Double.compare(this.current, instrumentPrice.current) == 0 && Intrinsics.areEqual((Object) this.endOfDay, (Object) instrumentPrice.endOfDay) && Intrinsics.areEqual((Object) this.previousEndOfDay, (Object) instrumentPrice.previousEndOfDay) && Intrinsics.areEqual((Object) this.opening, (Object) instrumentPrice.opening) && Intrinsics.areEqual(this.updatedAt, instrumentPrice.updatedAt);
    }

    public int hashCode() {
        int hashCode = Double.hashCode(this.current) * 31;
        Double d = this.endOfDay;
        int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.previousEndOfDay;
        int hashCode3 = (hashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.opening;
        return ((hashCode3 + (d3 != null ? d3.hashCode() : 0)) * 31) + this.updatedAt.hashCode();
    }

    public String toString() {
        return "InstrumentPrice(current=" + this.current + ", endOfDay=" + this.endOfDay + ", previousEndOfDay=" + this.previousEndOfDay + ", opening=" + this.opening + ", updatedAt=" + this.updatedAt + ")";
    }

    /* compiled from: InstrumentPrice.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/InstrumentPrice$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/InstrumentPrice;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<InstrumentPrice> serializer() {
            return InstrumentPrice$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InstrumentPrice(int i, double d, Double d2, Double d3, Double d4, String str, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, InstrumentPrice$$serializer.INSTANCE.getDescriptor());
        }
        this.current = d;
        this.endOfDay = d2;
        this.previousEndOfDay = d3;
        this.opening = d4;
        this.updatedAt = str;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(InstrumentPrice self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeDoubleElement(serialDesc, 0, self.current);
        output.encodeNullableSerializableElement(serialDesc, 1, DoubleSerializer.INSTANCE, self.endOfDay);
        output.encodeNullableSerializableElement(serialDesc, 2, DoubleSerializer.INSTANCE, self.previousEndOfDay);
        output.encodeNullableSerializableElement(serialDesc, 3, DoubleSerializer.INSTANCE, self.opening);
        output.encodeStringElement(serialDesc, 4, self.updatedAt);
    }

    public InstrumentPrice(double d, Double d2, Double d3, Double d4, String updatedAt) {
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.current = d;
        this.endOfDay = d2;
        this.previousEndOfDay = d3;
        this.opening = d4;
        this.updatedAt = updatedAt;
    }

    public final double getCurrent() {
        return this.current;
    }

    public final Double getEndOfDay() {
        return this.endOfDay;
    }

    public final Double getPreviousEndOfDay() {
        return this.previousEndOfDay;
    }

    public final Double getOpening() {
        return this.opening;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }
}
