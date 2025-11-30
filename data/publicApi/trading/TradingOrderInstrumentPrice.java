package com.moneyfarm.data.publicApi.trading;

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

/* compiled from: TradingOrderInstrumentPrice.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J.\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\nHÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0018\u0012\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0017¨\u0006-"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingOrderInstrumentPrice;", "", SentryThread.JsonKeys.CURRENT, "", "updatedAt", "", "endOfDay", "<init>", "(DLjava/lang/String;Ljava/lang/Double;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IDLjava/lang/String;Ljava/lang/Double;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCurrent$annotations", "()V", "getCurrent", "()D", "getUpdatedAt$annotations", "getUpdatedAt", "()Ljava/lang/String;", "getEndOfDay$annotations", "getEndOfDay", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(DLjava/lang/String;Ljava/lang/Double;)Lcom/moneyfarm/data/publicApi/trading/TradingOrderInstrumentPrice;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class TradingOrderInstrumentPrice {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(SentryThread.JsonKeys.CURRENT)
    private final double current;

    @SerializedName("endOfDay")
    private final Double endOfDay;

    @SerializedName("updatedAt")
    private final String updatedAt;

    public static /* synthetic */ TradingOrderInstrumentPrice copy$default(TradingOrderInstrumentPrice tradingOrderInstrumentPrice, double d, String str, Double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = tradingOrderInstrumentPrice.current;
        }
        if ((i & 2) != 0) {
            str = tradingOrderInstrumentPrice.updatedAt;
        }
        if ((i & 4) != 0) {
            d2 = tradingOrderInstrumentPrice.endOfDay;
        }
        return tradingOrderInstrumentPrice.copy(d, str, d2);
    }

    @SerialName(SentryThread.JsonKeys.CURRENT)
    public static /* synthetic */ void getCurrent$annotations() {
    }

    @SerialName("endOfDay")
    public static /* synthetic */ void getEndOfDay$annotations() {
    }

    @SerialName("updatedAt")
    public static /* synthetic */ void getUpdatedAt$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final double getCurrent() {
        return this.current;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getEndOfDay() {
        return this.endOfDay;
    }

    public final TradingOrderInstrumentPrice copy(double current, String updatedAt, Double endOfDay) {
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new TradingOrderInstrumentPrice(current, updatedAt, endOfDay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingOrderInstrumentPrice)) {
            return false;
        }
        TradingOrderInstrumentPrice tradingOrderInstrumentPrice = (TradingOrderInstrumentPrice) other;
        return Double.compare(this.current, tradingOrderInstrumentPrice.current) == 0 && Intrinsics.areEqual(this.updatedAt, tradingOrderInstrumentPrice.updatedAt) && Intrinsics.areEqual((Object) this.endOfDay, (Object) tradingOrderInstrumentPrice.endOfDay);
    }

    public int hashCode() {
        int hashCode = ((Double.hashCode(this.current) * 31) + this.updatedAt.hashCode()) * 31;
        Double d = this.endOfDay;
        return hashCode + (d == null ? 0 : d.hashCode());
    }

    public String toString() {
        return "TradingOrderInstrumentPrice(current=" + this.current + ", updatedAt=" + this.updatedAt + ", endOfDay=" + this.endOfDay + ")";
    }

    /* compiled from: TradingOrderInstrumentPrice.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingOrderInstrumentPrice$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderInstrumentPrice;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TradingOrderInstrumentPrice> serializer() {
            return TradingOrderInstrumentPrice$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TradingOrderInstrumentPrice(int i, double d, String str, Double d2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, TradingOrderInstrumentPrice$$serializer.INSTANCE.getDescriptor());
        }
        this.current = d;
        this.updatedAt = str;
        if ((i & 4) == 0) {
            this.endOfDay = null;
        } else {
            this.endOfDay = d2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(TradingOrderInstrumentPrice self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeDoubleElement(serialDesc, 0, self.current);
        output.encodeStringElement(serialDesc, 1, self.updatedAt);
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.endOfDay == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, DoubleSerializer.INSTANCE, self.endOfDay);
    }

    public TradingOrderInstrumentPrice(double d, String updatedAt, Double d2) {
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.current = d;
        this.updatedAt = updatedAt;
        this.endOfDay = d2;
    }

    public /* synthetic */ TradingOrderInstrumentPrice(double d, String str, Double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, str, (i & 4) != 0 ? null : d2);
    }

    public final double getCurrent() {
        return this.current;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final Double getEndOfDay() {
        return this.endOfDay;
    }
}
