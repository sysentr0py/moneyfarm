package com.moneyfarm.data.publicApi.payment;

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

/* compiled from: PaymentOrderPaymentMethodDetails.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\nHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011¨\u0006,"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/PaymentOrderPaymentMethodDetails;", "", "bankAccountId", "", "paymentReference", "authorisationUrl", "directDebitMandateId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBankAccountId$annotations", "()V", "getBankAccountId", "()Ljava/lang/String;", "getPaymentReference$annotations", "getPaymentReference", "getAuthorisationUrl$annotations", "getAuthorisationUrl", "getDirectDebitMandateId$annotations", "getDirectDebitMandateId", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class PaymentOrderPaymentMethodDetails {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("authorisationUrl")
    private final String authorisationUrl;

    @SerializedName("bankAccountId")
    private final String bankAccountId;

    @SerializedName("directDebitMandateId")
    private final String directDebitMandateId;

    @SerializedName("paymentReference")
    private final String paymentReference;

    public static /* synthetic */ PaymentOrderPaymentMethodDetails copy$default(PaymentOrderPaymentMethodDetails paymentOrderPaymentMethodDetails, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentOrderPaymentMethodDetails.bankAccountId;
        }
        if ((i & 2) != 0) {
            str2 = paymentOrderPaymentMethodDetails.paymentReference;
        }
        if ((i & 4) != 0) {
            str3 = paymentOrderPaymentMethodDetails.authorisationUrl;
        }
        if ((i & 8) != 0) {
            str4 = paymentOrderPaymentMethodDetails.directDebitMandateId;
        }
        return paymentOrderPaymentMethodDetails.copy(str, str2, str3, str4);
    }

    @SerialName("authorisationUrl")
    public static /* synthetic */ void getAuthorisationUrl$annotations() {
    }

    @SerialName("bankAccountId")
    public static /* synthetic */ void getBankAccountId$annotations() {
    }

    @SerialName("directDebitMandateId")
    public static /* synthetic */ void getDirectDebitMandateId$annotations() {
    }

    @SerialName("paymentReference")
    public static /* synthetic */ void getPaymentReference$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getBankAccountId() {
        return this.bankAccountId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPaymentReference() {
        return this.paymentReference;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAuthorisationUrl() {
        return this.authorisationUrl;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDirectDebitMandateId() {
        return this.directDebitMandateId;
    }

    public final PaymentOrderPaymentMethodDetails copy(String bankAccountId, String paymentReference, String authorisationUrl, String directDebitMandateId) {
        Intrinsics.checkNotNullParameter(bankAccountId, "bankAccountId");
        return new PaymentOrderPaymentMethodDetails(bankAccountId, paymentReference, authorisationUrl, directDebitMandateId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentOrderPaymentMethodDetails)) {
            return false;
        }
        PaymentOrderPaymentMethodDetails paymentOrderPaymentMethodDetails = (PaymentOrderPaymentMethodDetails) other;
        return Intrinsics.areEqual(this.bankAccountId, paymentOrderPaymentMethodDetails.bankAccountId) && Intrinsics.areEqual(this.paymentReference, paymentOrderPaymentMethodDetails.paymentReference) && Intrinsics.areEqual(this.authorisationUrl, paymentOrderPaymentMethodDetails.authorisationUrl) && Intrinsics.areEqual(this.directDebitMandateId, paymentOrderPaymentMethodDetails.directDebitMandateId);
    }

    public int hashCode() {
        int hashCode = this.bankAccountId.hashCode() * 31;
        String str = this.paymentReference;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.authorisationUrl;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.directDebitMandateId;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "PaymentOrderPaymentMethodDetails(bankAccountId=" + this.bankAccountId + ", paymentReference=" + this.paymentReference + ", authorisationUrl=" + this.authorisationUrl + ", directDebitMandateId=" + this.directDebitMandateId + ")";
    }

    /* compiled from: PaymentOrderPaymentMethodDetails.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/PaymentOrderPaymentMethodDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrderPaymentMethodDetails;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PaymentOrderPaymentMethodDetails> serializer() {
            return PaymentOrderPaymentMethodDetails$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PaymentOrderPaymentMethodDetails(int i, String str, String str2, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, PaymentOrderPaymentMethodDetails$$serializer.INSTANCE.getDescriptor());
        }
        this.bankAccountId = str;
        if ((i & 2) == 0) {
            this.paymentReference = null;
        } else {
            this.paymentReference = str2;
        }
        if ((i & 4) == 0) {
            this.authorisationUrl = null;
        } else {
            this.authorisationUrl = str3;
        }
        if ((i & 8) == 0) {
            this.directDebitMandateId = null;
        } else {
            this.directDebitMandateId = str4;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(PaymentOrderPaymentMethodDetails self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.bankAccountId);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.paymentReference != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.paymentReference);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.authorisationUrl != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.authorisationUrl);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.directDebitMandateId == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.directDebitMandateId);
    }

    public PaymentOrderPaymentMethodDetails(String bankAccountId, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(bankAccountId, "bankAccountId");
        this.bankAccountId = bankAccountId;
        this.paymentReference = str;
        this.authorisationUrl = str2;
        this.directDebitMandateId = str3;
    }

    public /* synthetic */ PaymentOrderPaymentMethodDetails(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public final String getBankAccountId() {
        return this.bankAccountId;
    }

    public final String getPaymentReference() {
        return this.paymentReference;
    }

    public final String getAuthorisationUrl() {
        return this.authorisationUrl;
    }

    public final String getDirectDebitMandateId() {
        return this.directDebitMandateId;
    }
}
