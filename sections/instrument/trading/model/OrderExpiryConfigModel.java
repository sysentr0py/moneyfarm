package com.moneyfarm.sections.instrument.trading.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: OrderExpiryConfigModel.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;", "Landroid/os/Parcelable;", "<init>", "()V", "label", "", "getLabel", "()Ljava/lang/String;", "GoodTillCancelled", "Day", "GoodTillDate", "Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel$Day;", "Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel$GoodTillCancelled;", "Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel$GoodTillDate;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class OrderExpiryConfigModel implements Parcelable {
    public static final int $stable = 0;

    public /* synthetic */ OrderExpiryConfigModel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getLabel();

    private OrderExpiryConfigModel() {
    }

    /* compiled from: OrderExpiryConfigModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\tHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel$GoodTillCancelled;", "Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;", "<init>", "()V", "label", "", "getLabel", "()Ljava/lang/String;", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GoodTillCancelled extends OrderExpiryConfigModel {
        public static final int $stable = 0;
        public static final GoodTillCancelled INSTANCE = new GoodTillCancelled();
        public static final Parcelable.Creator<GoodTillCancelled> CREATOR = new Creator();

        /* compiled from: OrderExpiryConfigModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<GoodTillCancelled> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GoodTillCancelled createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return GoodTillCancelled.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GoodTillCancelled[] newArray(int i) {
                return new GoodTillCancelled[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GoodTillCancelled)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1041846635;
        }

        public String toString() {
            return "GoodTillCancelled";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private GoodTillCancelled() {
            super(null);
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.OrderExpiryConfigModel
        public String getLabel() {
            return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15289getPortfolioAssetsInstrumentTradingCanceledJxLJQgU(), new MfSParam[0]);
        }
    }

    /* compiled from: OrderExpiryConfigModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\tHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel$Day;", "Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;", "<init>", "()V", "label", "", "getLabel", "()Ljava/lang/String;", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Day extends OrderExpiryConfigModel {
        public static final int $stable = 0;
        public static final Day INSTANCE = new Day();
        public static final Parcelable.Creator<Day> CREATOR = new Creator();

        /* compiled from: OrderExpiryConfigModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<Day> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Day createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return Day.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Day[] newArray(int i) {
                return new Day[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Day)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -67703726;
        }

        public String toString() {
            return "Day";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private Day() {
            super(null);
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.OrderExpiryConfigModel
        public String getLabel() {
            return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15291getPortfolioAssetsInstrumentTradingDayJxLJQgU(), new MfSParam[0]);
        }
    }

    /* compiled from: OrderExpiryConfigModel.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\tHÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel$GoodTillDate;", "Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;", StringLookupFactory.KEY_DATE, "Ljava/util/Date;", "<init>", "(Ljava/util/Date;)V", "getDate", "()Ljava/util/Date;", "label", "", "getLabel", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GoodTillDate extends OrderExpiryConfigModel {
        public static final int $stable = 8;
        public static final Parcelable.Creator<GoodTillDate> CREATOR = new Creator();
        private final Date date;

        /* compiled from: OrderExpiryConfigModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<GoodTillDate> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GoodTillDate createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new GoodTillDate((Date) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GoodTillDate[] newArray(int i) {
                return new GoodTillDate[i];
            }
        }

        public static /* synthetic */ GoodTillDate copy$default(GoodTillDate goodTillDate, Date date, int i, Object obj) {
            if ((i & 1) != 0) {
                date = goodTillDate.date;
            }
            return goodTillDate.copy(date);
        }

        /* renamed from: component1, reason: from getter */
        public final Date getDate() {
            return this.date;
        }

        public final GoodTillDate copy(Date date) {
            Intrinsics.checkNotNullParameter(date, "date");
            return new GoodTillDate(date);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GoodTillDate) && Intrinsics.areEqual(this.date, ((GoodTillDate) other).date);
        }

        public int hashCode() {
            return this.date.hashCode();
        }

        public String toString() {
            return "GoodTillDate(date=" + this.date + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeSerializable(this.date);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GoodTillDate(Date date) {
            super(null);
            Intrinsics.checkNotNullParameter(date, "date");
            this.date = date;
        }

        public final Date getDate() {
            return this.date;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.OrderExpiryConfigModel
        public String getLabel() {
            return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15309getPortfolioAssetsInstrumentTradingGoodUntilDateJxLJQgU(), new MfSParam(MfSParam.Key.Date.INSTANCE, MfStringUtils.INSTANCE.formatDateShortDayMonth(this.date)));
        }
    }
}
