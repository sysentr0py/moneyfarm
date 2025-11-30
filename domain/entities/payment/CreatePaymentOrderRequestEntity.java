package com.moneyfarm.domain.entities.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreatePaymentOrderRequestEntity.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/moneyfarm/domain/entities/payment/CreatePaymentOrderRequestEntity;", "", "paymentMethod", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodEntity;", "frequency", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderFrequencyEntity;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", FirebaseAnalytics.Param.DESTINATION, "Lcom/moneyfarm/domain/entities/payment/PaymentOrderDestinationEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodEntity;Lcom/moneyfarm/domain/entities/payment/PaymentOrderFrequencyEntity;Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/payment/PaymentOrderDestinationEntity;)V", "getPaymentMethod", "()Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodEntity;", "getFrequency", "()Lcom/moneyfarm/domain/entities/payment/PaymentOrderFrequencyEntity;", "getAmount", "()Ljava/math/BigDecimal;", "getDestination", "()Lcom/moneyfarm/domain/entities/payment/PaymentOrderDestinationEntity;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class CreatePaymentOrderRequestEntity {
    private final BigDecimal amount;
    private final PaymentOrderDestinationEntity destination;
    private final PaymentOrderFrequencyEntity frequency;
    private final PaymentOrderPaymentMethodEntity paymentMethod;

    public static /* synthetic */ CreatePaymentOrderRequestEntity copy$default(CreatePaymentOrderRequestEntity createPaymentOrderRequestEntity, PaymentOrderPaymentMethodEntity paymentOrderPaymentMethodEntity, PaymentOrderFrequencyEntity paymentOrderFrequencyEntity, BigDecimal bigDecimal, PaymentOrderDestinationEntity paymentOrderDestinationEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            paymentOrderPaymentMethodEntity = createPaymentOrderRequestEntity.paymentMethod;
        }
        if ((i & 2) != 0) {
            paymentOrderFrequencyEntity = createPaymentOrderRequestEntity.frequency;
        }
        if ((i & 4) != 0) {
            bigDecimal = createPaymentOrderRequestEntity.amount;
        }
        if ((i & 8) != 0) {
            paymentOrderDestinationEntity = createPaymentOrderRequestEntity.destination;
        }
        return createPaymentOrderRequestEntity.copy(paymentOrderPaymentMethodEntity, paymentOrderFrequencyEntity, bigDecimal, paymentOrderDestinationEntity);
    }

    /* renamed from: component1, reason: from getter */
    public final PaymentOrderPaymentMethodEntity getPaymentMethod() {
        return this.paymentMethod;
    }

    /* renamed from: component2, reason: from getter */
    public final PaymentOrderFrequencyEntity getFrequency() {
        return this.frequency;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    /* renamed from: component4, reason: from getter */
    public final PaymentOrderDestinationEntity getDestination() {
        return this.destination;
    }

    public final CreatePaymentOrderRequestEntity copy(PaymentOrderPaymentMethodEntity paymentMethod, PaymentOrderFrequencyEntity frequency, BigDecimal amount, PaymentOrderDestinationEntity destination) {
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(destination, "destination");
        return new CreatePaymentOrderRequestEntity(paymentMethod, frequency, amount, destination);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreatePaymentOrderRequestEntity)) {
            return false;
        }
        CreatePaymentOrderRequestEntity createPaymentOrderRequestEntity = (CreatePaymentOrderRequestEntity) other;
        return Intrinsics.areEqual(this.paymentMethod, createPaymentOrderRequestEntity.paymentMethod) && Intrinsics.areEqual(this.frequency, createPaymentOrderRequestEntity.frequency) && Intrinsics.areEqual(this.amount, createPaymentOrderRequestEntity.amount) && Intrinsics.areEqual(this.destination, createPaymentOrderRequestEntity.destination);
    }

    public int hashCode() {
        return (((((this.paymentMethod.hashCode() * 31) + this.frequency.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.destination.hashCode();
    }

    public String toString() {
        return "CreatePaymentOrderRequestEntity(paymentMethod=" + this.paymentMethod + ", frequency=" + this.frequency + ", amount=" + this.amount + ", destination=" + this.destination + ")";
    }

    public CreatePaymentOrderRequestEntity(PaymentOrderPaymentMethodEntity paymentMethod, PaymentOrderFrequencyEntity frequency, BigDecimal amount, PaymentOrderDestinationEntity destination) {
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.paymentMethod = paymentMethod;
        this.frequency = frequency;
        this.amount = amount;
        this.destination = destination;
    }

    public final PaymentOrderPaymentMethodEntity getPaymentMethod() {
        return this.paymentMethod;
    }

    public final PaymentOrderFrequencyEntity getFrequency() {
        return this.frequency;
    }

    public final BigDecimal getAmount() {
        return this.amount;
    }

    public final PaymentOrderDestinationEntity getDestination() {
        return this.destination;
    }
}
