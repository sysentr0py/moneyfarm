package com.moneyfarm.data.publicApi.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: CreatePaymentOrderRequest.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000212B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J1\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\rHÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001J%\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0001¢\u0006\u0002\b0R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u001d¨\u00063"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/CreatePaymentOrderRequest;", "", "paymentMethod", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrderPaymentMethod;", "frequency", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrderFrequency;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", FirebaseAnalytics.Param.DESTINATION, "Lcom/moneyfarm/data/publicApi/payment/PaymentOrderDestination;", "<init>", "(Lcom/moneyfarm/data/publicApi/payment/PaymentOrderPaymentMethod;Lcom/moneyfarm/data/publicApi/payment/PaymentOrderFrequency;Ljava/math/BigDecimal;Lcom/moneyfarm/data/publicApi/payment/PaymentOrderDestination;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/payment/PaymentOrderPaymentMethod;Lcom/moneyfarm/data/publicApi/payment/PaymentOrderFrequency;Ljava/math/BigDecimal;Lcom/moneyfarm/data/publicApi/payment/PaymentOrderDestination;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPaymentMethod$annotations", "()V", "getPaymentMethod", "()Lcom/moneyfarm/data/publicApi/payment/PaymentOrderPaymentMethod;", "getFrequency$annotations", "getFrequency", "()Lcom/moneyfarm/data/publicApi/payment/PaymentOrderFrequency;", "getAmount$annotations", "getAmount", "()Ljava/math/BigDecimal;", "getDestination$annotations", "getDestination", "()Lcom/moneyfarm/data/publicApi/payment/PaymentOrderDestination;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class CreatePaymentOrderRequest {

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    private final BigDecimal amount;

    @SerializedName(FirebaseAnalytics.Param.DESTINATION)
    private final PaymentOrderDestination destination;

    @SerializedName("frequency")
    private final PaymentOrderFrequency frequency;

    @SerializedName("paymentMethod")
    private final PaymentOrderPaymentMethod paymentMethod;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.payment.CreatePaymentOrderRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = CreatePaymentOrderRequest._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ CreatePaymentOrderRequest copy$default(CreatePaymentOrderRequest createPaymentOrderRequest, PaymentOrderPaymentMethod paymentOrderPaymentMethod, PaymentOrderFrequency paymentOrderFrequency, BigDecimal bigDecimal, PaymentOrderDestination paymentOrderDestination, int i, Object obj) {
        if ((i & 1) != 0) {
            paymentOrderPaymentMethod = createPaymentOrderRequest.paymentMethod;
        }
        if ((i & 2) != 0) {
            paymentOrderFrequency = createPaymentOrderRequest.frequency;
        }
        if ((i & 4) != 0) {
            bigDecimal = createPaymentOrderRequest.amount;
        }
        if ((i & 8) != 0) {
            paymentOrderDestination = createPaymentOrderRequest.destination;
        }
        return createPaymentOrderRequest.copy(paymentOrderPaymentMethod, paymentOrderFrequency, bigDecimal, paymentOrderDestination);
    }

    @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    public static /* synthetic */ void getAmount$annotations() {
    }

    @SerialName(FirebaseAnalytics.Param.DESTINATION)
    public static /* synthetic */ void getDestination$annotations() {
    }

    @SerialName("frequency")
    public static /* synthetic */ void getFrequency$annotations() {
    }

    @SerialName("paymentMethod")
    public static /* synthetic */ void getPaymentMethod$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final PaymentOrderPaymentMethod getPaymentMethod() {
        return this.paymentMethod;
    }

    /* renamed from: component2, reason: from getter */
    public final PaymentOrderFrequency getFrequency() {
        return this.frequency;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    /* renamed from: component4, reason: from getter */
    public final PaymentOrderDestination getDestination() {
        return this.destination;
    }

    public final CreatePaymentOrderRequest copy(PaymentOrderPaymentMethod paymentMethod, PaymentOrderFrequency frequency, BigDecimal amount, PaymentOrderDestination destination) {
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(destination, "destination");
        return new CreatePaymentOrderRequest(paymentMethod, frequency, amount, destination);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreatePaymentOrderRequest)) {
            return false;
        }
        CreatePaymentOrderRequest createPaymentOrderRequest = (CreatePaymentOrderRequest) other;
        return Intrinsics.areEqual(this.paymentMethod, createPaymentOrderRequest.paymentMethod) && Intrinsics.areEqual(this.frequency, createPaymentOrderRequest.frequency) && Intrinsics.areEqual(this.amount, createPaymentOrderRequest.amount) && Intrinsics.areEqual(this.destination, createPaymentOrderRequest.destination);
    }

    public int hashCode() {
        return (((((this.paymentMethod.hashCode() * 31) + this.frequency.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.destination.hashCode();
    }

    public String toString() {
        return "CreatePaymentOrderRequest(paymentMethod=" + this.paymentMethod + ", frequency=" + this.frequency + ", amount=" + this.amount + ", destination=" + this.destination + ")";
    }

    /* compiled from: CreatePaymentOrderRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/CreatePaymentOrderRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/payment/CreatePaymentOrderRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CreatePaymentOrderRequest> serializer() {
            return CreatePaymentOrderRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CreatePaymentOrderRequest(int i, PaymentOrderPaymentMethod paymentOrderPaymentMethod, PaymentOrderFrequency paymentOrderFrequency, BigDecimal bigDecimal, PaymentOrderDestination paymentOrderDestination, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, CreatePaymentOrderRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.paymentMethod = paymentOrderPaymentMethod;
        this.frequency = paymentOrderFrequency;
        this.amount = bigDecimal;
        this.destination = paymentOrderDestination;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(CreatePaymentOrderRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, PaymentOrderPaymentMethod$$serializer.INSTANCE, self.paymentMethod);
        output.encodeSerializableElement(serialDesc, 1, PaymentOrderFrequency$$serializer.INSTANCE, self.frequency);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.amount);
        output.encodeSerializableElement(serialDesc, 3, PaymentOrderDestination$$serializer.INSTANCE, self.destination);
    }

    public CreatePaymentOrderRequest(PaymentOrderPaymentMethod paymentMethod, PaymentOrderFrequency frequency, BigDecimal amount, PaymentOrderDestination destination) {
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.paymentMethod = paymentMethod;
        this.frequency = frequency;
        this.amount = amount;
        this.destination = destination;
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

    public final PaymentOrderDestination getDestination() {
        return this.destination;
    }
}
