package com.moneyfarm.domain.entities.trading;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryThread;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingOrderInstrumentPriceEntity.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\""}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingOrderInstrumentPriceEntity;", "Landroid/os/Parcelable;", SentryThread.JsonKeys.CURRENT, "", "updatedAt", "", "endOfDay", "<init>", "(DLjava/lang/String;Ljava/lang/Double;)V", "getCurrent", "()D", "getUpdatedAt", "()Ljava/lang/String;", "getEndOfDay", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(DLjava/lang/String;Ljava/lang/Double;)Lcom/moneyfarm/domain/entities/trading/TradingOrderInstrumentPriceEntity;", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TradingOrderInstrumentPriceEntity implements Parcelable {
    public static final Parcelable.Creator<TradingOrderInstrumentPriceEntity> CREATOR = new Creator();
    private final double current;
    private final Double endOfDay;
    private final String updatedAt;

    /* compiled from: TradingOrderInstrumentPriceEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Creator implements Parcelable.Creator<TradingOrderInstrumentPriceEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TradingOrderInstrumentPriceEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TradingOrderInstrumentPriceEntity(parcel.readDouble(), parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TradingOrderInstrumentPriceEntity[] newArray(int i) {
            return new TradingOrderInstrumentPriceEntity[i];
        }
    }

    public static /* synthetic */ TradingOrderInstrumentPriceEntity copy$default(TradingOrderInstrumentPriceEntity tradingOrderInstrumentPriceEntity, double d, String str, Double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = tradingOrderInstrumentPriceEntity.current;
        }
        if ((i & 2) != 0) {
            str = tradingOrderInstrumentPriceEntity.updatedAt;
        }
        if ((i & 4) != 0) {
            d2 = tradingOrderInstrumentPriceEntity.endOfDay;
        }
        return tradingOrderInstrumentPriceEntity.copy(d, str, d2);
    }

    /* renamed from: component1, reason: from getter */
    public final double getCurrent() {
        return this.current;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getEndOfDay() {
        return this.endOfDay;
    }

    public final TradingOrderInstrumentPriceEntity copy(double current, String updatedAt, Double endOfDay) {
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new TradingOrderInstrumentPriceEntity(current, updatedAt, endOfDay);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingOrderInstrumentPriceEntity)) {
            return false;
        }
        TradingOrderInstrumentPriceEntity tradingOrderInstrumentPriceEntity = (TradingOrderInstrumentPriceEntity) other;
        return Double.compare(this.current, tradingOrderInstrumentPriceEntity.current) == 0 && Intrinsics.areEqual(this.updatedAt, tradingOrderInstrumentPriceEntity.updatedAt) && Intrinsics.areEqual((Object) this.endOfDay, (Object) tradingOrderInstrumentPriceEntity.endOfDay);
    }

    public int hashCode() {
        int hashCode = ((Double.hashCode(this.current) * 31) + this.updatedAt.hashCode()) * 31;
        Double d = this.endOfDay;
        return hashCode + (d == null ? 0 : d.hashCode());
    }

    public String toString() {
        return "TradingOrderInstrumentPriceEntity(current=" + this.current + ", updatedAt=" + this.updatedAt + ", endOfDay=" + this.endOfDay + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeDouble(this.current);
        dest.writeString(this.updatedAt);
        Double d = this.endOfDay;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
    }

    public TradingOrderInstrumentPriceEntity(double d, String updatedAt, Double d2) {
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.current = d;
        this.updatedAt = updatedAt;
        this.endOfDay = d2;
    }

    public final double getCurrent() {
        return this.current;
    }

    public final Double getEndOfDay() {
        return this.endOfDay;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }
}
