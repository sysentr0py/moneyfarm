package com.moneyfarm.data.publicApi.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.lifeinsurance.PatchLifeInsuranceRequest;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: PatchLifeInsuranceRequest.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0003\u001f !B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J%\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\b\u001eR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\""}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest;", "", "payment", "Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest$Payment;", "<init>", "(Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest$Payment;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest$Payment;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPayment$annotations", "()V", "getPayment", "()Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest$Payment;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Payment", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class PatchLifeInsuranceRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("payment")
    private final Payment payment;

    public static /* synthetic */ PatchLifeInsuranceRequest copy$default(PatchLifeInsuranceRequest patchLifeInsuranceRequest, Payment payment, int i, Object obj) {
        if ((i & 1) != 0) {
            payment = patchLifeInsuranceRequest.payment;
        }
        return patchLifeInsuranceRequest.copy(payment);
    }

    @SerialName("payment")
    public static /* synthetic */ void getPayment$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Payment getPayment() {
        return this.payment;
    }

    public final PatchLifeInsuranceRequest copy(Payment payment) {
        Intrinsics.checkNotNullParameter(payment, "payment");
        return new PatchLifeInsuranceRequest(payment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PatchLifeInsuranceRequest) && Intrinsics.areEqual(this.payment, ((PatchLifeInsuranceRequest) other).payment);
    }

    public int hashCode() {
        return this.payment.hashCode();
    }

    public String toString() {
        return "PatchLifeInsuranceRequest(payment=" + this.payment + ")";
    }

    /* compiled from: PatchLifeInsuranceRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PatchLifeInsuranceRequest> serializer() {
            return PatchLifeInsuranceRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PatchLifeInsuranceRequest(int i, Payment payment, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, PatchLifeInsuranceRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.payment = payment;
    }

    public PatchLifeInsuranceRequest(Payment payment) {
        Intrinsics.checkNotNullParameter(payment, "payment");
        this.payment = payment;
    }

    public final Payment getPayment() {
        return this.payment;
    }

    /* compiled from: PatchLifeInsuranceRequest.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0002\u001f B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J%\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\b\u001eR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006!"}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest$Payment;", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "<init>", "(Ljava/math/BigDecimal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/math/BigDecimal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAmount$annotations", "()V", "getAmount", "()Ljava/math/BigDecimal;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Payment {

        @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
        private final BigDecimal amount;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.lifeinsurance.PatchLifeInsuranceRequest$Payment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = PatchLifeInsuranceRequest.Payment._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
        }

        public static /* synthetic */ Payment copy$default(Payment payment, BigDecimal bigDecimal, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = payment.amount;
            }
            return payment.copy(bigDecimal);
        }

        @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
        public static /* synthetic */ void getAmount$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final Payment copy(BigDecimal amount) {
            return new Payment(amount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Payment) && Intrinsics.areEqual(this.amount, ((Payment) other).amount);
        }

        public int hashCode() {
            BigDecimal bigDecimal = this.amount;
            if (bigDecimal == null) {
                return 0;
            }
            return bigDecimal.hashCode();
        }

        public String toString() {
            return "Payment(amount=" + this.amount + ")";
        }

        /* compiled from: PatchLifeInsuranceRequest.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest$Payment$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest$Payment;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Payment> serializer() {
                return PatchLifeInsuranceRequest$Payment$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Payment(int i, BigDecimal bigDecimal, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, PatchLifeInsuranceRequest$Payment$$serializer.INSTANCE.getDescriptor());
            }
            this.amount = bigDecimal;
        }

        public Payment(BigDecimal bigDecimal) {
            this.amount = bigDecimal;
        }

        public final BigDecimal getAmount() {
            return this.amount;
        }
    }
}
