package com.moneyfarm.sections.instrument.trading.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VolatilityReserveUIModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/VolatilityReserveUIModel;", "Landroid/os/Parcelable;", "adjustmentPercentage", "Ljava/math/BigDecimal;", "estimatedAmount", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getAdjustmentPercentage", "()Ljava/math/BigDecimal;", "getEstimatedAmount", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class VolatilityReserveUIModel implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<VolatilityReserveUIModel> CREATOR = new Creator();
    private final BigDecimal adjustmentPercentage;
    private final BigDecimal estimatedAmount;

    /* compiled from: VolatilityReserveUIModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Creator implements Parcelable.Creator<VolatilityReserveUIModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VolatilityReserveUIModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VolatilityReserveUIModel((BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VolatilityReserveUIModel[] newArray(int i) {
            return new VolatilityReserveUIModel[i];
        }
    }

    public static /* synthetic */ VolatilityReserveUIModel copy$default(VolatilityReserveUIModel volatilityReserveUIModel, BigDecimal bigDecimal, BigDecimal bigDecimal2, int i, Object obj) {
        if ((i & 1) != 0) {
            bigDecimal = volatilityReserveUIModel.adjustmentPercentage;
        }
        if ((i & 2) != 0) {
            bigDecimal2 = volatilityReserveUIModel.estimatedAmount;
        }
        return volatilityReserveUIModel.copy(bigDecimal, bigDecimal2);
    }

    /* renamed from: component1, reason: from getter */
    public final BigDecimal getAdjustmentPercentage() {
        return this.adjustmentPercentage;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getEstimatedAmount() {
        return this.estimatedAmount;
    }

    public final VolatilityReserveUIModel copy(BigDecimal adjustmentPercentage, BigDecimal estimatedAmount) {
        Intrinsics.checkNotNullParameter(adjustmentPercentage, "adjustmentPercentage");
        Intrinsics.checkNotNullParameter(estimatedAmount, "estimatedAmount");
        return new VolatilityReserveUIModel(adjustmentPercentage, estimatedAmount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VolatilityReserveUIModel)) {
            return false;
        }
        VolatilityReserveUIModel volatilityReserveUIModel = (VolatilityReserveUIModel) other;
        return Intrinsics.areEqual(this.adjustmentPercentage, volatilityReserveUIModel.adjustmentPercentage) && Intrinsics.areEqual(this.estimatedAmount, volatilityReserveUIModel.estimatedAmount);
    }

    public int hashCode() {
        return (this.adjustmentPercentage.hashCode() * 31) + this.estimatedAmount.hashCode();
    }

    public String toString() {
        return "VolatilityReserveUIModel(adjustmentPercentage=" + this.adjustmentPercentage + ", estimatedAmount=" + this.estimatedAmount + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.adjustmentPercentage);
        dest.writeSerializable(this.estimatedAmount);
    }

    public VolatilityReserveUIModel(BigDecimal adjustmentPercentage, BigDecimal estimatedAmount) {
        Intrinsics.checkNotNullParameter(adjustmentPercentage, "adjustmentPercentage");
        Intrinsics.checkNotNullParameter(estimatedAmount, "estimatedAmount");
        this.adjustmentPercentage = adjustmentPercentage;
        this.estimatedAmount = estimatedAmount;
    }

    public final BigDecimal getAdjustmentPercentage() {
        return this.adjustmentPercentage;
    }

    public final BigDecimal getEstimatedAmount() {
        return this.estimatedAmount;
    }
}
