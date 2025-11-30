package com.moneyfarm.domain.entities.payment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentOrderPaymentMethodEntity.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodEntity;", "Landroid/os/Parcelable;", "type", "Lcom/moneyfarm/domain/entities/payment/PaymentMethodTypeEntity;", "details", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodDetailsEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/payment/PaymentMethodTypeEntity;Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodDetailsEntity;)V", "getType", "()Lcom/moneyfarm/domain/entities/payment/PaymentMethodTypeEntity;", "getDetails", "()Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodDetailsEntity;", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PaymentOrderPaymentMethodEntity implements Parcelable {
    public static final Parcelable.Creator<PaymentOrderPaymentMethodEntity> CREATOR = new Creator();
    private final PaymentOrderPaymentMethodDetailsEntity details;
    private final PaymentMethodTypeEntity type;

    /* compiled from: PaymentOrderPaymentMethodEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Creator implements Parcelable.Creator<PaymentOrderPaymentMethodEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentOrderPaymentMethodEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PaymentOrderPaymentMethodEntity(PaymentMethodTypeEntity.valueOf(parcel.readString()), (PaymentOrderPaymentMethodDetailsEntity) parcel.readParcelable(PaymentOrderPaymentMethodEntity.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentOrderPaymentMethodEntity[] newArray(int i) {
            return new PaymentOrderPaymentMethodEntity[i];
        }
    }

    public static /* synthetic */ PaymentOrderPaymentMethodEntity copy$default(PaymentOrderPaymentMethodEntity paymentOrderPaymentMethodEntity, PaymentMethodTypeEntity paymentMethodTypeEntity, PaymentOrderPaymentMethodDetailsEntity paymentOrderPaymentMethodDetailsEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            paymentMethodTypeEntity = paymentOrderPaymentMethodEntity.type;
        }
        if ((i & 2) != 0) {
            paymentOrderPaymentMethodDetailsEntity = paymentOrderPaymentMethodEntity.details;
        }
        return paymentOrderPaymentMethodEntity.copy(paymentMethodTypeEntity, paymentOrderPaymentMethodDetailsEntity);
    }

    /* renamed from: component1, reason: from getter */
    public final PaymentMethodTypeEntity getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final PaymentOrderPaymentMethodDetailsEntity getDetails() {
        return this.details;
    }

    public final PaymentOrderPaymentMethodEntity copy(PaymentMethodTypeEntity type, PaymentOrderPaymentMethodDetailsEntity details) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(details, "details");
        return new PaymentOrderPaymentMethodEntity(type, details);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentOrderPaymentMethodEntity)) {
            return false;
        }
        PaymentOrderPaymentMethodEntity paymentOrderPaymentMethodEntity = (PaymentOrderPaymentMethodEntity) other;
        return this.type == paymentOrderPaymentMethodEntity.type && Intrinsics.areEqual(this.details, paymentOrderPaymentMethodEntity.details);
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.details.hashCode();
    }

    public String toString() {
        return "PaymentOrderPaymentMethodEntity(type=" + this.type + ", details=" + this.details + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type.name());
        dest.writeParcelable(this.details, flags);
    }

    public PaymentOrderPaymentMethodEntity(PaymentMethodTypeEntity type, PaymentOrderPaymentMethodDetailsEntity details) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(details, "details");
        this.type = type;
        this.details = details;
    }

    public final PaymentOrderPaymentMethodDetailsEntity getDetails() {
        return this.details;
    }

    public final PaymentMethodTypeEntity getType() {
        return this.type;
    }
}
