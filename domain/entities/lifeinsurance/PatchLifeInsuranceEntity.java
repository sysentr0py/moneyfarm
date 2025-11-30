package com.moneyfarm.domain.entities.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PatchLifeInsuranceEntity.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/PatchLifeInsuranceEntity;", "", "payment", "Lcom/moneyfarm/domain/entities/lifeinsurance/PatchLifeInsuranceEntity$Payment;", "<init>", "(Lcom/moneyfarm/domain/entities/lifeinsurance/PatchLifeInsuranceEntity$Payment;)V", "getPayment", "()Lcom/moneyfarm/domain/entities/lifeinsurance/PatchLifeInsuranceEntity$Payment;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Payment", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PatchLifeInsuranceEntity {
    private final Payment payment;

    public static /* synthetic */ PatchLifeInsuranceEntity copy$default(PatchLifeInsuranceEntity patchLifeInsuranceEntity, Payment payment, int i, Object obj) {
        if ((i & 1) != 0) {
            payment = patchLifeInsuranceEntity.payment;
        }
        return patchLifeInsuranceEntity.copy(payment);
    }

    /* renamed from: component1, reason: from getter */
    public final Payment getPayment() {
        return this.payment;
    }

    public final PatchLifeInsuranceEntity copy(Payment payment) {
        Intrinsics.checkNotNullParameter(payment, "payment");
        return new PatchLifeInsuranceEntity(payment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PatchLifeInsuranceEntity) && Intrinsics.areEqual(this.payment, ((PatchLifeInsuranceEntity) other).payment);
    }

    public int hashCode() {
        return this.payment.hashCode();
    }

    public String toString() {
        return "PatchLifeInsuranceEntity(payment=" + this.payment + ")";
    }

    public PatchLifeInsuranceEntity(Payment payment) {
        Intrinsics.checkNotNullParameter(payment, "payment");
        this.payment = payment;
    }

    public final Payment getPayment() {
        return this.payment;
    }

    /* compiled from: PatchLifeInsuranceEntity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/PatchLifeInsuranceEntity$Payment;", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "<init>", "(Ljava/math/BigDecimal;)V", "getAmount", "()Ljava/math/BigDecimal;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Payment {
        private final BigDecimal amount;

        public static /* synthetic */ Payment copy$default(Payment payment, BigDecimal bigDecimal, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = payment.amount;
            }
            return payment.copy(bigDecimal);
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

        public Payment(BigDecimal bigDecimal) {
            this.amount = bigDecimal;
        }

        public final BigDecimal getAmount() {
            return this.amount;
        }
    }
}
