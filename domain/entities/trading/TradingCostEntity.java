package com.moneyfarm.domain.entities.trading;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingCostEntity.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingCostEntity;", "Landroid/os/Parcelable;", "type", "Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity;", "value", "", "<init>", "(Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity;D)V", "getType", "()Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity;", "getValue", "()D", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TradingCostEntity implements Parcelable {
    public static final Parcelable.Creator<TradingCostEntity> CREATOR = new Creator();
    private final MarketFeeTypeEntity type;
    private final double value;

    /* compiled from: TradingCostEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Creator implements Parcelable.Creator<TradingCostEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TradingCostEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TradingCostEntity(MarketFeeTypeEntity.valueOf(parcel.readString()), parcel.readDouble());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TradingCostEntity[] newArray(int i) {
            return new TradingCostEntity[i];
        }
    }

    public static /* synthetic */ TradingCostEntity copy$default(TradingCostEntity tradingCostEntity, MarketFeeTypeEntity marketFeeTypeEntity, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            marketFeeTypeEntity = tradingCostEntity.type;
        }
        if ((i & 2) != 0) {
            d = tradingCostEntity.value;
        }
        return tradingCostEntity.copy(marketFeeTypeEntity, d);
    }

    /* renamed from: component1, reason: from getter */
    public final MarketFeeTypeEntity getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final double getValue() {
        return this.value;
    }

    public final TradingCostEntity copy(MarketFeeTypeEntity type, double value) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new TradingCostEntity(type, value);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingCostEntity)) {
            return false;
        }
        TradingCostEntity tradingCostEntity = (TradingCostEntity) other;
        return this.type == tradingCostEntity.type && Double.compare(this.value, tradingCostEntity.value) == 0;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + Double.hashCode(this.value);
    }

    public String toString() {
        return "TradingCostEntity(type=" + this.type + ", value=" + this.value + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type.name());
        dest.writeDouble(this.value);
    }

    public TradingCostEntity(MarketFeeTypeEntity type, double d) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.value = d;
    }

    public final MarketFeeTypeEntity getType() {
        return this.type;
    }

    public final double getValue() {
        return this.value;
    }
}
