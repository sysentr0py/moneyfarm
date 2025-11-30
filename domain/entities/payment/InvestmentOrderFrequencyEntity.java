package com.moneyfarm.domain.entities.payment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvestmentOrderFrequencyEntity.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\u0005J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/InvestmentOrderFrequencyEntity;", "Landroid/os/Parcelable;", "type", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderFrequencyTypeEntity;", "day", "", "<init>", "(Lcom/moneyfarm/domain/entities/payment/PaymentOrderFrequencyTypeEntity;Ljava/lang/Integer;)V", "getType", "()Lcom/moneyfarm/domain/entities/payment/PaymentOrderFrequencyTypeEntity;", "getDay", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Lcom/moneyfarm/domain/entities/payment/PaymentOrderFrequencyTypeEntity;Ljava/lang/Integer;)Lcom/moneyfarm/domain/entities/payment/InvestmentOrderFrequencyEntity;", "describeContents", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class InvestmentOrderFrequencyEntity implements Parcelable {
    public static final Parcelable.Creator<InvestmentOrderFrequencyEntity> CREATOR = new Creator();
    private final Integer day;
    private final PaymentOrderFrequencyTypeEntity type;

    /* compiled from: InvestmentOrderFrequencyEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Creator implements Parcelable.Creator<InvestmentOrderFrequencyEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InvestmentOrderFrequencyEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InvestmentOrderFrequencyEntity(PaymentOrderFrequencyTypeEntity.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InvestmentOrderFrequencyEntity[] newArray(int i) {
            return new InvestmentOrderFrequencyEntity[i];
        }
    }

    public static /* synthetic */ InvestmentOrderFrequencyEntity copy$default(InvestmentOrderFrequencyEntity investmentOrderFrequencyEntity, PaymentOrderFrequencyTypeEntity paymentOrderFrequencyTypeEntity, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            paymentOrderFrequencyTypeEntity = investmentOrderFrequencyEntity.type;
        }
        if ((i & 2) != 0) {
            num = investmentOrderFrequencyEntity.day;
        }
        return investmentOrderFrequencyEntity.copy(paymentOrderFrequencyTypeEntity, num);
    }

    /* renamed from: component1, reason: from getter */
    public final PaymentOrderFrequencyTypeEntity getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getDay() {
        return this.day;
    }

    public final InvestmentOrderFrequencyEntity copy(PaymentOrderFrequencyTypeEntity type, Integer day) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new InvestmentOrderFrequencyEntity(type, day);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvestmentOrderFrequencyEntity)) {
            return false;
        }
        InvestmentOrderFrequencyEntity investmentOrderFrequencyEntity = (InvestmentOrderFrequencyEntity) other;
        return this.type == investmentOrderFrequencyEntity.type && Intrinsics.areEqual(this.day, investmentOrderFrequencyEntity.day);
    }

    public int hashCode() {
        int hashCode = this.type.hashCode() * 31;
        Integer num = this.day;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "InvestmentOrderFrequencyEntity(type=" + this.type + ", day=" + this.day + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int intValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type.name());
        Integer num = this.day;
        if (num == null) {
            intValue = 0;
        } else {
            dest.writeInt(1);
            intValue = num.intValue();
        }
        dest.writeInt(intValue);
    }

    public InvestmentOrderFrequencyEntity(PaymentOrderFrequencyTypeEntity type, Integer num) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.day = num;
    }

    public final Integer getDay() {
        return this.day;
    }

    public final PaymentOrderFrequencyTypeEntity getType() {
        return this.type;
    }
}
