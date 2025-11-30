package com.moneyfarm.sections.cashbreakdown;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.PlatformEntity;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CashBreakdownUIModel.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u001eHÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006*"}, d2 = {"Lcom/moneyfarm/sections/cashbreakdown/CashBreakdownUIModel;", "Landroid/os/Parcelable;", "portfolioId", "", "availableToInvest", "Ljava/math/BigDecimal;", "withdrawable", "unsettled", "reserved", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/PlatformEntity;)V", "getPortfolioId", "()Ljava/lang/String;", "getAvailableToInvest", "()Ljava/math/BigDecimal;", "getWithdrawable", "getUnsettled", "getReserved", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class CashBreakdownUIModel implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<CashBreakdownUIModel> CREATOR = new Creator();
    private final BigDecimal availableToInvest;
    private final PlatformEntity platform;
    private final String portfolioId;
    private final BigDecimal reserved;
    private final BigDecimal unsettled;
    private final BigDecimal withdrawable;

    /* compiled from: CashBreakdownUIModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Creator implements Parcelable.Creator<CashBreakdownUIModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CashBreakdownUIModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CashBreakdownUIModel(parcel.readString(), (BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable(), parcel.readInt() == 0 ? null : PlatformEntity.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CashBreakdownUIModel[] newArray(int i) {
            return new CashBreakdownUIModel[i];
        }
    }

    public static /* synthetic */ CashBreakdownUIModel copy$default(CashBreakdownUIModel cashBreakdownUIModel, String str, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, BigDecimal bigDecimal4, PlatformEntity platformEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cashBreakdownUIModel.portfolioId;
        }
        if ((i & 2) != 0) {
            bigDecimal = cashBreakdownUIModel.availableToInvest;
        }
        if ((i & 4) != 0) {
            bigDecimal2 = cashBreakdownUIModel.withdrawable;
        }
        if ((i & 8) != 0) {
            bigDecimal3 = cashBreakdownUIModel.unsettled;
        }
        if ((i & 16) != 0) {
            bigDecimal4 = cashBreakdownUIModel.reserved;
        }
        if ((i & 32) != 0) {
            platformEntity = cashBreakdownUIModel.platform;
        }
        BigDecimal bigDecimal5 = bigDecimal4;
        PlatformEntity platformEntity2 = platformEntity;
        return cashBreakdownUIModel.copy(str, bigDecimal, bigDecimal2, bigDecimal3, bigDecimal5, platformEntity2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getAvailableToInvest() {
        return this.availableToInvest;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getWithdrawable() {
        return this.withdrawable;
    }

    /* renamed from: component4, reason: from getter */
    public final BigDecimal getUnsettled() {
        return this.unsettled;
    }

    /* renamed from: component5, reason: from getter */
    public final BigDecimal getReserved() {
        return this.reserved;
    }

    /* renamed from: component6, reason: from getter */
    public final PlatformEntity getPlatform() {
        return this.platform;
    }

    public final CashBreakdownUIModel copy(String portfolioId, BigDecimal availableToInvest, BigDecimal withdrawable, BigDecimal unsettled, BigDecimal reserved, PlatformEntity platform) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(availableToInvest, "availableToInvest");
        Intrinsics.checkNotNullParameter(withdrawable, "withdrawable");
        Intrinsics.checkNotNullParameter(unsettled, "unsettled");
        Intrinsics.checkNotNullParameter(reserved, "reserved");
        return new CashBreakdownUIModel(portfolioId, availableToInvest, withdrawable, unsettled, reserved, platform);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashBreakdownUIModel)) {
            return false;
        }
        CashBreakdownUIModel cashBreakdownUIModel = (CashBreakdownUIModel) other;
        return Intrinsics.areEqual(this.portfolioId, cashBreakdownUIModel.portfolioId) && Intrinsics.areEqual(this.availableToInvest, cashBreakdownUIModel.availableToInvest) && Intrinsics.areEqual(this.withdrawable, cashBreakdownUIModel.withdrawable) && Intrinsics.areEqual(this.unsettled, cashBreakdownUIModel.unsettled) && Intrinsics.areEqual(this.reserved, cashBreakdownUIModel.reserved) && this.platform == cashBreakdownUIModel.platform;
    }

    public int hashCode() {
        int hashCode = ((((((((this.portfolioId.hashCode() * 31) + this.availableToInvest.hashCode()) * 31) + this.withdrawable.hashCode()) * 31) + this.unsettled.hashCode()) * 31) + this.reserved.hashCode()) * 31;
        PlatformEntity platformEntity = this.platform;
        return hashCode + (platformEntity == null ? 0 : platformEntity.hashCode());
    }

    public String toString() {
        return "CashBreakdownUIModel(portfolioId=" + this.portfolioId + ", availableToInvest=" + this.availableToInvest + ", withdrawable=" + this.withdrawable + ", unsettled=" + this.unsettled + ", reserved=" + this.reserved + ", platform=" + this.platform + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.portfolioId);
        dest.writeSerializable(this.availableToInvest);
        dest.writeSerializable(this.withdrawable);
        dest.writeSerializable(this.unsettled);
        dest.writeSerializable(this.reserved);
        PlatformEntity platformEntity = this.platform;
        if (platformEntity == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(platformEntity.name());
        }
    }

    public CashBreakdownUIModel(String portfolioId, BigDecimal availableToInvest, BigDecimal withdrawable, BigDecimal unsettled, BigDecimal reserved, PlatformEntity platformEntity) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(availableToInvest, "availableToInvest");
        Intrinsics.checkNotNullParameter(withdrawable, "withdrawable");
        Intrinsics.checkNotNullParameter(unsettled, "unsettled");
        Intrinsics.checkNotNullParameter(reserved, "reserved");
        this.portfolioId = portfolioId;
        this.availableToInvest = availableToInvest;
        this.withdrawable = withdrawable;
        this.unsettled = unsettled;
        this.reserved = reserved;
        this.platform = platformEntity;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final BigDecimal getAvailableToInvest() {
        return this.availableToInvest;
    }

    public final BigDecimal getWithdrawable() {
        return this.withdrawable;
    }

    public final BigDecimal getUnsettled() {
        return this.unsettled;
    }

    public final BigDecimal getReserved() {
        return this.reserved;
    }

    public final PlatformEntity getPlatform() {
        return this.platform;
    }
}
