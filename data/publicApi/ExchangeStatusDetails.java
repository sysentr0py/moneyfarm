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
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: ExchangeStatus.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000223BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nBW\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\fHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001J%\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0001¢\u0006\u0002\b1R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013R\u001e\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001d\u0010\u0013¨\u00064"}, d2 = {"Lcom/moneyfarm/data/publicApi/ExchangeStatusDetails;", "", "openSince", "", "closesAt", "closedSince", "opensAt", "haltedFrom", "haltedTo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getOpenSince$annotations", "()V", "getOpenSince", "()Ljava/lang/String;", "getClosesAt$annotations", "getClosesAt", "getClosedSince$annotations", "getClosedSince", "getOpensAt$annotations", "getOpensAt", "getHaltedFrom$annotations", "getHaltedFrom", "getHaltedTo$annotations", "getHaltedTo", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class ExchangeStatusDetails {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("closedSince")
    private final String closedSince;

    @SerializedName("closesAt")
    private final String closesAt;

    @SerializedName("haltedFrom")
    private final String haltedFrom;

    @SerializedName("haltedTo")
    private final String haltedTo;

    @SerializedName("openSince")
    private final String openSince;

    @SerializedName("opensAt")
    private final String opensAt;

    public static /* synthetic */ ExchangeStatusDetails copy$default(ExchangeStatusDetails exchangeStatusDetails, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = exchangeStatusDetails.openSince;
        }
        if ((i & 2) != 0) {
            str2 = exchangeStatusDetails.closesAt;
        }
        if ((i & 4) != 0) {
            str3 = exchangeStatusDetails.closedSince;
        }
        if ((i & 8) != 0) {
            str4 = exchangeStatusDetails.opensAt;
        }
        if ((i & 16) != 0) {
            str5 = exchangeStatusDetails.haltedFrom;
        }
        if ((i & 32) != 0) {
            str6 = exchangeStatusDetails.haltedTo;
        }
        String str7 = str5;
        String str8 = str6;
        return exchangeStatusDetails.copy(str, str2, str3, str4, str7, str8);
    }

    @SerialName("closedSince")
    public static /* synthetic */ void getClosedSince$annotations() {
    }

    @SerialName("closesAt")
    public static /* synthetic */ void getClosesAt$annotations() {
    }

    @SerialName("haltedFrom")
    public static /* synthetic */ void getHaltedFrom$annotations() {
    }

    @SerialName("haltedTo")
    public static /* synthetic */ void getHaltedTo$annotations() {
    }

    @SerialName("openSince")
    public static /* synthetic */ void getOpenSince$annotations() {
    }

    @SerialName("opensAt")
    public static /* synthetic */ void getOpensAt$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getOpenSince() {
        return this.openSince;
    }

    /* renamed from: component2, reason: from getter */
    public final String getClosesAt() {
        return this.closesAt;
    }

    /* renamed from: component3, reason: from getter */
    public final String getClosedSince() {
        return this.closedSince;
    }

    /* renamed from: component4, reason: from getter */
    public final String getOpensAt() {
        return this.opensAt;
    }

    /* renamed from: component5, reason: from getter */
    public final String getHaltedFrom() {
        return this.haltedFrom;
    }

    /* renamed from: component6, reason: from getter */
    public final String getHaltedTo() {
        return this.haltedTo;
    }

    public final ExchangeStatusDetails copy(String openSince, String closesAt, String closedSince, String opensAt, String haltedFrom, String haltedTo) {
        return new ExchangeStatusDetails(openSince, closesAt, closedSince, opensAt, haltedFrom, haltedTo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeStatusDetails)) {
            return false;
        }
        ExchangeStatusDetails exchangeStatusDetails = (ExchangeStatusDetails) other;
        return Intrinsics.areEqual(this.openSince, exchangeStatusDetails.openSince) && Intrinsics.areEqual(this.closesAt, exchangeStatusDetails.closesAt) && Intrinsics.areEqual(this.closedSince, exchangeStatusDetails.closedSince) && Intrinsics.areEqual(this.opensAt, exchangeStatusDetails.opensAt) && Intrinsics.areEqual(this.haltedFrom, exchangeStatusDetails.haltedFrom) && Intrinsics.areEqual(this.haltedTo, exchangeStatusDetails.haltedTo);
    }

    public int hashCode() {
        String str = this.openSince;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.closesAt;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.closedSince;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.opensAt;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.haltedFrom;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.haltedTo;
        return hashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "ExchangeStatusDetails(openSince=" + this.openSince + ", closesAt=" + this.closesAt + ", closedSince=" + this.closedSince + ", opensAt=" + this.opensAt + ", haltedFrom=" + this.haltedFrom + ", haltedTo=" + this.haltedTo + ")";
    }

    /* compiled from: ExchangeStatus.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/ExchangeStatusDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/ExchangeStatusDetails;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ExchangeStatusDetails> serializer() {
            return ExchangeStatusDetails$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ExchangeStatusDetails(int i, String str, String str2, String str3, String str4, String str5, String str6, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, ExchangeStatusDetails$$serializer.INSTANCE.getDescriptor());
        }
        this.openSince = str;
        this.closesAt = str2;
        this.closedSince = str3;
        this.opensAt = str4;
        this.haltedFrom = str5;
        this.haltedTo = str6;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(ExchangeStatusDetails self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.openSince);
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.closesAt);
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.closedSince);
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.opensAt);
        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.haltedFrom);
        output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.haltedTo);
    }

    public ExchangeStatusDetails(String str, String str2, String str3, String str4, String str5, String str6) {
        this.openSince = str;
        this.closesAt = str2;
        this.closedSince = str3;
        this.opensAt = str4;
        this.haltedFrom = str5;
        this.haltedTo = str6;
    }

    public final String getOpenSince() {
        return this.openSince;
    }

    public final String getClosesAt() {
        return this.closesAt;
    }

    public final String getClosedSince() {
        return this.closedSince;
    }

    public final String getOpensAt() {
        return this.opensAt;
    }

    public final String getHaltedFrom() {
        return this.haltedFrom;
    }

    public final String getHaltedTo() {
        return this.haltedTo;
    }
}
