package com.moneyfarm.data.publicApi.trading;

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

/* compiled from: FxRateResponse.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000201B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nBK\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J;\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\fHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013¨\u00062"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/FxRateResponse;", "", "id", "", "baseCurrency", "quoteCurrency", "fxRate", "", "rateTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getBaseCurrency$annotations", "getBaseCurrency", "getQuoteCurrency$annotations", "getQuoteCurrency", "getFxRate$annotations", "getFxRate", "()D", "getRateTimestamp$annotations", "getRateTimestamp", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class FxRateResponse {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("baseCurrency")
    private final String baseCurrency;

    @SerializedName("fxRate")
    private final double fxRate;

    @SerializedName("id")
    private final String id;

    @SerializedName("quoteCurrency")
    private final String quoteCurrency;

    @SerializedName("rateTimestamp")
    private final String rateTimestamp;

    public static /* synthetic */ FxRateResponse copy$default(FxRateResponse fxRateResponse, String str, String str2, String str3, double d, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fxRateResponse.id;
        }
        if ((i & 2) != 0) {
            str2 = fxRateResponse.baseCurrency;
        }
        if ((i & 4) != 0) {
            str3 = fxRateResponse.quoteCurrency;
        }
        if ((i & 8) != 0) {
            d = fxRateResponse.fxRate;
        }
        if ((i & 16) != 0) {
            str4 = fxRateResponse.rateTimestamp;
        }
        String str5 = str4;
        String str6 = str3;
        return fxRateResponse.copy(str, str2, str6, d, str5);
    }

    @SerialName("baseCurrency")
    public static /* synthetic */ void getBaseCurrency$annotations() {
    }

    @SerialName("fxRate")
    public static /* synthetic */ void getFxRate$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("quoteCurrency")
    public static /* synthetic */ void getQuoteCurrency$annotations() {
    }

    @SerialName("rateTimestamp")
    public static /* synthetic */ void getRateTimestamp$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getBaseCurrency() {
        return this.baseCurrency;
    }

    /* renamed from: component3, reason: from getter */
    public final String getQuoteCurrency() {
        return this.quoteCurrency;
    }

    /* renamed from: component4, reason: from getter */
    public final double getFxRate() {
        return this.fxRate;
    }

    /* renamed from: component5, reason: from getter */
    public final String getRateTimestamp() {
        return this.rateTimestamp;
    }

    public final FxRateResponse copy(String id, String baseCurrency, String quoteCurrency, double fxRate, String rateTimestamp) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(baseCurrency, "baseCurrency");
        Intrinsics.checkNotNullParameter(quoteCurrency, "quoteCurrency");
        Intrinsics.checkNotNullParameter(rateTimestamp, "rateTimestamp");
        return new FxRateResponse(id, baseCurrency, quoteCurrency, fxRate, rateTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FxRateResponse)) {
            return false;
        }
        FxRateResponse fxRateResponse = (FxRateResponse) other;
        return Intrinsics.areEqual(this.id, fxRateResponse.id) && Intrinsics.areEqual(this.baseCurrency, fxRateResponse.baseCurrency) && Intrinsics.areEqual(this.quoteCurrency, fxRateResponse.quoteCurrency) && Double.compare(this.fxRate, fxRateResponse.fxRate) == 0 && Intrinsics.areEqual(this.rateTimestamp, fxRateResponse.rateTimestamp);
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.baseCurrency.hashCode()) * 31) + this.quoteCurrency.hashCode()) * 31) + Double.hashCode(this.fxRate)) * 31) + this.rateTimestamp.hashCode();
    }

    public String toString() {
        return "FxRateResponse(id=" + this.id + ", baseCurrency=" + this.baseCurrency + ", quoteCurrency=" + this.quoteCurrency + ", fxRate=" + this.fxRate + ", rateTimestamp=" + this.rateTimestamp + ")";
    }

    /* compiled from: FxRateResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/FxRateResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/FxRateResponse;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<FxRateResponse> serializer() {
            return FxRateResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FxRateResponse(int i, String str, String str2, String str3, double d, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, FxRateResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.baseCurrency = str2;
        this.quoteCurrency = str3;
        this.fxRate = d;
        this.rateTimestamp = str4;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(FxRateResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.baseCurrency);
        output.encodeStringElement(serialDesc, 2, self.quoteCurrency);
        output.encodeDoubleElement(serialDesc, 3, self.fxRate);
        output.encodeStringElement(serialDesc, 4, self.rateTimestamp);
    }

    public FxRateResponse(String id, String baseCurrency, String quoteCurrency, double d, String rateTimestamp) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(baseCurrency, "baseCurrency");
        Intrinsics.checkNotNullParameter(quoteCurrency, "quoteCurrency");
        Intrinsics.checkNotNullParameter(rateTimestamp, "rateTimestamp");
        this.id = id;
        this.baseCurrency = baseCurrency;
        this.quoteCurrency = quoteCurrency;
        this.fxRate = d;
        this.rateTimestamp = rateTimestamp;
    }

    public final String getId() {
        return this.id;
    }

    public final String getBaseCurrency() {
        return this.baseCurrency;
    }

    public final String getQuoteCurrency() {
        return this.quoteCurrency;
    }

    public final double getFxRate() {
        return this.fxRate;
    }

    public final String getRateTimestamp() {
        return this.rateTimestamp;
    }
}
