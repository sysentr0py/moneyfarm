package com.moneyfarm.domain.entities.payment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentOrderEntity.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010$\u001a\u00020%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020%HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u00061"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/PaymentOrderEntity;", "Landroid/os/Parcelable;", "id", "", "paymentMethod", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodEntity;", "frequency", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderFrequencyEntity;", "status", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderStatusEntity;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "createdAt", "confirmedAt", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodEntity;Lcom/moneyfarm/domain/entities/payment/PaymentOrderFrequencyEntity;Lcom/moneyfarm/domain/entities/payment/PaymentOrderStatusEntity;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getPaymentMethod", "()Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodEntity;", "getFrequency", "()Lcom/moneyfarm/domain/entities/payment/PaymentOrderFrequencyEntity;", "getStatus", "()Lcom/moneyfarm/domain/entities/payment/PaymentOrderStatusEntity;", "getAmount", "()Ljava/math/BigDecimal;", "getCreatedAt", "getConfirmedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PaymentOrderEntity implements Parcelable {
    public static final Parcelable.Creator<PaymentOrderEntity> CREATOR = new Creator();
    private final BigDecimal amount;
    private final String confirmedAt;
    private final String createdAt;
    private final PaymentOrderFrequencyEntity frequency;
    private final String id;
    private final PaymentOrderPaymentMethodEntity paymentMethod;
    private final PaymentOrderStatusEntity status;

    /* compiled from: PaymentOrderEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Creator implements Parcelable.Creator<PaymentOrderEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentOrderEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PaymentOrderEntity(parcel.readString(), PaymentOrderPaymentMethodEntity.CREATOR.createFromParcel(parcel), PaymentOrderFrequencyEntity.CREATOR.createFromParcel(parcel), PaymentOrderStatusEntity.valueOf(parcel.readString()), (BigDecimal) parcel.readSerializable(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentOrderEntity[] newArray(int i) {
            return new PaymentOrderEntity[i];
        }
    }

    public static /* synthetic */ PaymentOrderEntity copy$default(PaymentOrderEntity paymentOrderEntity, String str, PaymentOrderPaymentMethodEntity paymentOrderPaymentMethodEntity, PaymentOrderFrequencyEntity paymentOrderFrequencyEntity, PaymentOrderStatusEntity paymentOrderStatusEntity, BigDecimal bigDecimal, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentOrderEntity.id;
        }
        if ((i & 2) != 0) {
            paymentOrderPaymentMethodEntity = paymentOrderEntity.paymentMethod;
        }
        if ((i & 4) != 0) {
            paymentOrderFrequencyEntity = paymentOrderEntity.frequency;
        }
        if ((i & 8) != 0) {
            paymentOrderStatusEntity = paymentOrderEntity.status;
        }
        if ((i & 16) != 0) {
            bigDecimal = paymentOrderEntity.amount;
        }
        if ((i & 32) != 0) {
            str2 = paymentOrderEntity.createdAt;
        }
        if ((i & 64) != 0) {
            str3 = paymentOrderEntity.confirmedAt;
        }
        String str4 = str2;
        String str5 = str3;
        BigDecimal bigDecimal2 = bigDecimal;
        PaymentOrderFrequencyEntity paymentOrderFrequencyEntity2 = paymentOrderFrequencyEntity;
        return paymentOrderEntity.copy(str, paymentOrderPaymentMethodEntity, paymentOrderFrequencyEntity2, paymentOrderStatusEntity, bigDecimal2, str4, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final PaymentOrderPaymentMethodEntity getPaymentMethod() {
        return this.paymentMethod;
    }

    /* renamed from: component3, reason: from getter */
    public final PaymentOrderFrequencyEntity getFrequency() {
        return this.frequency;
    }

    /* renamed from: component4, reason: from getter */
    public final PaymentOrderStatusEntity getStatus() {
        return this.status;
    }

    /* renamed from: component5, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* renamed from: component7, reason: from getter */
    public final String getConfirmedAt() {
        return this.confirmedAt;
    }

    public final PaymentOrderEntity copy(String id, PaymentOrderPaymentMethodEntity paymentMethod, PaymentOrderFrequencyEntity frequency, PaymentOrderStatusEntity status, BigDecimal amount, String createdAt, String confirmedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        return new PaymentOrderEntity(id, paymentMethod, frequency, status, amount, createdAt, confirmedAt);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentOrderEntity)) {
            return false;
        }
        PaymentOrderEntity paymentOrderEntity = (PaymentOrderEntity) other;
        return Intrinsics.areEqual(this.id, paymentOrderEntity.id) && Intrinsics.areEqual(this.paymentMethod, paymentOrderEntity.paymentMethod) && Intrinsics.areEqual(this.frequency, paymentOrderEntity.frequency) && this.status == paymentOrderEntity.status && Intrinsics.areEqual(this.amount, paymentOrderEntity.amount) && Intrinsics.areEqual(this.createdAt, paymentOrderEntity.createdAt) && Intrinsics.areEqual(this.confirmedAt, paymentOrderEntity.confirmedAt);
    }

    public int hashCode() {
        int hashCode = ((((((((((this.id.hashCode() * 31) + this.paymentMethod.hashCode()) * 31) + this.frequency.hashCode()) * 31) + this.status.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.createdAt.hashCode()) * 31;
        String str = this.confirmedAt;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PaymentOrderEntity(id=" + this.id + ", paymentMethod=" + this.paymentMethod + ", frequency=" + this.frequency + ", status=" + this.status + ", amount=" + this.amount + ", createdAt=" + this.createdAt + ", confirmedAt=" + this.confirmedAt + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        this.paymentMethod.writeToParcel(dest, flags);
        this.frequency.writeToParcel(dest, flags);
        dest.writeString(this.status.name());
        dest.writeSerializable(this.amount);
        dest.writeString(this.createdAt);
        dest.writeString(this.confirmedAt);
    }

    public PaymentOrderEntity(String id, PaymentOrderPaymentMethodEntity paymentMethod, PaymentOrderFrequencyEntity frequency, PaymentOrderStatusEntity status, BigDecimal amount, String createdAt, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        this.id = id;
        this.paymentMethod = paymentMethod;
        this.frequency = frequency;
        this.status = status;
        this.amount = amount;
        this.createdAt = createdAt;
        this.confirmedAt = str;
    }

    public final String getId() {
        return this.id;
    }

    public final PaymentOrderPaymentMethodEntity getPaymentMethod() {
        return this.paymentMethod;
    }

    public final PaymentOrderFrequencyEntity getFrequency() {
        return this.frequency;
    }

    public final PaymentOrderStatusEntity getStatus() {
        return this.status;
    }

    public final BigDecimal getAmount() {
        return this.amount;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getConfirmedAt() {
        return this.confirmedAt;
    }
}
