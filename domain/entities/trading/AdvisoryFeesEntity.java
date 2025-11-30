package com.moneyfarm.domain.entities.trading;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdvisoryFeesEntity.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/AdvisoryFeesEntity;", "Landroid/os/Parcelable;", "feeAmount", "Ljava/math/BigDecimal;", "feeRate", "vatRate", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getFeeAmount", "()Ljava/math/BigDecimal;", "getFeeRate", "getVatRate", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class AdvisoryFeesEntity implements Parcelable {
    public static final Parcelable.Creator<AdvisoryFeesEntity> CREATOR = new Creator();
    private final BigDecimal feeAmount;
    private final BigDecimal feeRate;
    private final BigDecimal vatRate;

    /* compiled from: AdvisoryFeesEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Creator implements Parcelable.Creator<AdvisoryFeesEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AdvisoryFeesEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AdvisoryFeesEntity((BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AdvisoryFeesEntity[] newArray(int i) {
            return new AdvisoryFeesEntity[i];
        }
    }

    public static /* synthetic */ AdvisoryFeesEntity copy$default(AdvisoryFeesEntity advisoryFeesEntity, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, int i, Object obj) {
        if ((i & 1) != 0) {
            bigDecimal = advisoryFeesEntity.feeAmount;
        }
        if ((i & 2) != 0) {
            bigDecimal2 = advisoryFeesEntity.feeRate;
        }
        if ((i & 4) != 0) {
            bigDecimal3 = advisoryFeesEntity.vatRate;
        }
        return advisoryFeesEntity.copy(bigDecimal, bigDecimal2, bigDecimal3);
    }

    /* renamed from: component1, reason: from getter */
    public final BigDecimal getFeeAmount() {
        return this.feeAmount;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getFeeRate() {
        return this.feeRate;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getVatRate() {
        return this.vatRate;
    }

    public final AdvisoryFeesEntity copy(BigDecimal feeAmount, BigDecimal feeRate, BigDecimal vatRate) {
        Intrinsics.checkNotNullParameter(feeRate, "feeRate");
        Intrinsics.checkNotNullParameter(vatRate, "vatRate");
        return new AdvisoryFeesEntity(feeAmount, feeRate, vatRate);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvisoryFeesEntity)) {
            return false;
        }
        AdvisoryFeesEntity advisoryFeesEntity = (AdvisoryFeesEntity) other;
        return Intrinsics.areEqual(this.feeAmount, advisoryFeesEntity.feeAmount) && Intrinsics.areEqual(this.feeRate, advisoryFeesEntity.feeRate) && Intrinsics.areEqual(this.vatRate, advisoryFeesEntity.vatRate);
    }

    public int hashCode() {
        BigDecimal bigDecimal = this.feeAmount;
        return ((((bigDecimal == null ? 0 : bigDecimal.hashCode()) * 31) + this.feeRate.hashCode()) * 31) + this.vatRate.hashCode();
    }

    public String toString() {
        return "AdvisoryFeesEntity(feeAmount=" + this.feeAmount + ", feeRate=" + this.feeRate + ", vatRate=" + this.vatRate + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.feeAmount);
        dest.writeSerializable(this.feeRate);
        dest.writeSerializable(this.vatRate);
    }

    public AdvisoryFeesEntity(BigDecimal bigDecimal, BigDecimal feeRate, BigDecimal vatRate) {
        Intrinsics.checkNotNullParameter(feeRate, "feeRate");
        Intrinsics.checkNotNullParameter(vatRate, "vatRate");
        this.feeAmount = bigDecimal;
        this.feeRate = feeRate;
        this.vatRate = vatRate;
    }

    public /* synthetic */ AdvisoryFeesEntity(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bigDecimal, bigDecimal2, bigDecimal3);
    }

    public final BigDecimal getFeeAmount() {
        return this.feeAmount;
    }

    public final BigDecimal getFeeRate() {
        return this.feeRate;
    }

    public final BigDecimal getVatRate() {
        return this.vatRate;
    }
}
