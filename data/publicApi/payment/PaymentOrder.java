package com.moneyfarm.data.publicApi.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: PaymentOrder.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 E2\u00020\u0001:\u0002DEBK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011Bk\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J\t\u00103\u001a\u00020\rHÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J[\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0013HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001J%\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0001¢\u0006\u0002\bCR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010 R\u001c\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010#R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0018\u001a\u0004\b%\u0010&R\u001c\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010)R\u001c\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u0018\u001a\u0004\b+\u0010\u001aR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010\u0018\u001a\u0004\b-\u0010\u001a¨\u0006F"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;", "", "id", "", "paymentMethod", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrderPaymentMethod;", "frequency", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrderFrequency;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "status", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrderStatus;", FirebaseAnalytics.Param.DESTINATION, "Lcom/moneyfarm/data/publicApi/payment/PaymentOrderDestination;", "createdAt", "confirmedAt", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/payment/PaymentOrderPaymentMethod;Lcom/moneyfarm/data/publicApi/payment/PaymentOrderFrequency;Ljava/math/BigDecimal;Lcom/moneyfarm/data/publicApi/payment/PaymentOrderStatus;Lcom/moneyfarm/data/publicApi/payment/PaymentOrderDestination;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/moneyfarm/data/publicApi/payment/PaymentOrderPaymentMethod;Lcom/moneyfarm/data/publicApi/payment/PaymentOrderFrequency;Ljava/math/BigDecimal;Lcom/moneyfarm/data/publicApi/payment/PaymentOrderStatus;Lcom/moneyfarm/data/publicApi/payment/PaymentOrderDestination;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getPaymentMethod$annotations", "getPaymentMethod", "()Lcom/moneyfarm/data/publicApi/payment/PaymentOrderPaymentMethod;", "getFrequency$annotations", "getFrequency", "()Lcom/moneyfarm/data/publicApi/payment/PaymentOrderFrequency;", "getAmount$annotations", "getAmount", "()Ljava/math/BigDecimal;", "getStatus$annotations", "getStatus", "()Lcom/moneyfarm/data/publicApi/payment/PaymentOrderStatus;", "getDestination$annotations", "getDestination", "()Lcom/moneyfarm/data/publicApi/payment/PaymentOrderDestination;", "getCreatedAt$annotations", "getCreatedAt", "getConfirmedAt$annotations", "getConfirmedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class PaymentOrder {

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    private final BigDecimal amount;

    @SerializedName("confirmedAt")
    private final String confirmedAt;

    @SerializedName("createdAt")
    private final String createdAt;

    @SerializedName(FirebaseAnalytics.Param.DESTINATION)
    private final PaymentOrderDestination destination;

    @SerializedName("frequency")
    private final PaymentOrderFrequency frequency;

    @SerializedName("id")
    private final String id;

    @SerializedName("paymentMethod")
    private final PaymentOrderPaymentMethod paymentMethod;

    @SerializedName("status")
    private final PaymentOrderStatus status;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.payment.PaymentOrder$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = PaymentOrder._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.payment.PaymentOrder$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = PaymentOrder._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.payment.PaymentOrderStatus", PaymentOrderStatus.values(), new String[]{"draft", "authorised", "confirmed", "accepted", "completed", "cancelled"}, new Annotation[][]{null, null, null, null, null, null}, null);
    }

    public static /* synthetic */ PaymentOrder copy$default(PaymentOrder paymentOrder, String str, PaymentOrderPaymentMethod paymentOrderPaymentMethod, PaymentOrderFrequency paymentOrderFrequency, BigDecimal bigDecimal, PaymentOrderStatus paymentOrderStatus, PaymentOrderDestination paymentOrderDestination, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentOrder.id;
        }
        if ((i & 2) != 0) {
            paymentOrderPaymentMethod = paymentOrder.paymentMethod;
        }
        if ((i & 4) != 0) {
            paymentOrderFrequency = paymentOrder.frequency;
        }
        if ((i & 8) != 0) {
            bigDecimal = paymentOrder.amount;
        }
        if ((i & 16) != 0) {
            paymentOrderStatus = paymentOrder.status;
        }
        if ((i & 32) != 0) {
            paymentOrderDestination = paymentOrder.destination;
        }
        if ((i & 64) != 0) {
            str2 = paymentOrder.createdAt;
        }
        if ((i & 128) != 0) {
            str3 = paymentOrder.confirmedAt;
        }
        String str4 = str2;
        String str5 = str3;
        PaymentOrderStatus paymentOrderStatus2 = paymentOrderStatus;
        PaymentOrderDestination paymentOrderDestination2 = paymentOrderDestination;
        return paymentOrder.copy(str, paymentOrderPaymentMethod, paymentOrderFrequency, bigDecimal, paymentOrderStatus2, paymentOrderDestination2, str4, str5);
    }

    @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    public static /* synthetic */ void getAmount$annotations() {
    }

    @SerialName("confirmedAt")
    public static /* synthetic */ void getConfirmedAt$annotations() {
    }

    @SerialName("createdAt")
    public static /* synthetic */ void getCreatedAt$annotations() {
    }

    @SerialName(FirebaseAnalytics.Param.DESTINATION)
    public static /* synthetic */ void getDestination$annotations() {
    }

    @SerialName("frequency")
    public static /* synthetic */ void getFrequency$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("paymentMethod")
    public static /* synthetic */ void getPaymentMethod$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final PaymentOrderPaymentMethod getPaymentMethod() {
        return this.paymentMethod;
    }

    /* renamed from: component3, reason: from getter */
    public final PaymentOrderFrequency getFrequency() {
        return this.frequency;
    }

    /* renamed from: component4, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    /* renamed from: component5, reason: from getter */
    public final PaymentOrderStatus getStatus() {
        return this.status;
    }

    /* renamed from: component6, reason: from getter */
    public final PaymentOrderDestination getDestination() {
        return this.destination;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* renamed from: component8, reason: from getter */
    public final String getConfirmedAt() {
        return this.confirmedAt;
    }

    public final PaymentOrder copy(String id, PaymentOrderPaymentMethod paymentMethod, PaymentOrderFrequency frequency, BigDecimal amount, PaymentOrderStatus status, PaymentOrderDestination destination, String createdAt, String confirmedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        return new PaymentOrder(id, paymentMethod, frequency, amount, status, destination, createdAt, confirmedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentOrder)) {
            return false;
        }
        PaymentOrder paymentOrder = (PaymentOrder) other;
        return Intrinsics.areEqual(this.id, paymentOrder.id) && Intrinsics.areEqual(this.paymentMethod, paymentOrder.paymentMethod) && Intrinsics.areEqual(this.frequency, paymentOrder.frequency) && Intrinsics.areEqual(this.amount, paymentOrder.amount) && this.status == paymentOrder.status && Intrinsics.areEqual(this.destination, paymentOrder.destination) && Intrinsics.areEqual(this.createdAt, paymentOrder.createdAt) && Intrinsics.areEqual(this.confirmedAt, paymentOrder.confirmedAt);
    }

    public int hashCode() {
        int hashCode = ((((((((((((this.id.hashCode() * 31) + this.paymentMethod.hashCode()) * 31) + this.frequency.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.status.hashCode()) * 31) + this.destination.hashCode()) * 31) + this.createdAt.hashCode()) * 31;
        String str = this.confirmedAt;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PaymentOrder(id=" + this.id + ", paymentMethod=" + this.paymentMethod + ", frequency=" + this.frequency + ", amount=" + this.amount + ", status=" + this.status + ", destination=" + this.destination + ", createdAt=" + this.createdAt + ", confirmedAt=" + this.confirmedAt + ")";
    }

    /* compiled from: PaymentOrder.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/PaymentOrder$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PaymentOrder> serializer() {
            return PaymentOrder$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PaymentOrder(int i, String str, PaymentOrderPaymentMethod paymentOrderPaymentMethod, PaymentOrderFrequency paymentOrderFrequency, BigDecimal bigDecimal, PaymentOrderStatus paymentOrderStatus, PaymentOrderDestination paymentOrderDestination, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (127 != (i & 127)) {
            PluginExceptionsKt.throwMissingFieldException(i, 127, PaymentOrder$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.paymentMethod = paymentOrderPaymentMethod;
        this.frequency = paymentOrderFrequency;
        this.amount = bigDecimal;
        this.status = paymentOrderStatus;
        this.destination = paymentOrderDestination;
        this.createdAt = str2;
        if ((i & 128) == 0) {
            this.confirmedAt = null;
        } else {
            this.confirmedAt = str3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(PaymentOrder self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeSerializableElement(serialDesc, 1, PaymentOrderPaymentMethod$$serializer.INSTANCE, self.paymentMethod);
        output.encodeSerializableElement(serialDesc, 2, PaymentOrderFrequency$$serializer.INSTANCE, self.frequency);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.amount);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.status);
        output.encodeSerializableElement(serialDesc, 5, PaymentOrderDestination$$serializer.INSTANCE, self.destination);
        output.encodeStringElement(serialDesc, 6, self.createdAt);
        if (!output.shouldEncodeElementDefault(serialDesc, 7) && self.confirmedAt == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.confirmedAt);
    }

    public PaymentOrder(String id, PaymentOrderPaymentMethod paymentMethod, PaymentOrderFrequency frequency, BigDecimal amount, PaymentOrderStatus status, PaymentOrderDestination destination, String createdAt, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        this.id = id;
        this.paymentMethod = paymentMethod;
        this.frequency = frequency;
        this.amount = amount;
        this.status = status;
        this.destination = destination;
        this.createdAt = createdAt;
        this.confirmedAt = str;
    }

    public /* synthetic */ PaymentOrder(String str, PaymentOrderPaymentMethod paymentOrderPaymentMethod, PaymentOrderFrequency paymentOrderFrequency, BigDecimal bigDecimal, PaymentOrderStatus paymentOrderStatus, PaymentOrderDestination paymentOrderDestination, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, paymentOrderPaymentMethod, paymentOrderFrequency, bigDecimal, paymentOrderStatus, paymentOrderDestination, str2, (i & 128) != 0 ? null : str3);
    }

    public final String getId() {
        return this.id;
    }

    public final PaymentOrderPaymentMethod getPaymentMethod() {
        return this.paymentMethod;
    }

    public final PaymentOrderFrequency getFrequency() {
        return this.frequency;
    }

    public final BigDecimal getAmount() {
        return this.amount;
    }

    public final PaymentOrderStatus getStatus() {
        return this.status;
    }

    public final PaymentOrderDestination getDestination() {
        return this.destination;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getConfirmedAt() {
        return this.confirmedAt;
    }
}
