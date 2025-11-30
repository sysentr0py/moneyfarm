package com.moneyfarm.sections.instrument.trading.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MarketStatusUIModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J[\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010 \u001a\u00020!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020!HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006-"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/UIMarketStatus;", "Landroid/os/Parcelable;", "status", "Lcom/moneyfarm/sections/instrument/trading/model/MarketStatus;", "openAt", "", "closeAt", "openSince", "closedSince", "haltedFrom", "haltedTo", "<init>", "(Lcom/moneyfarm/sections/instrument/trading/model/MarketStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStatus", "()Lcom/moneyfarm/sections/instrument/trading/model/MarketStatus;", "getOpenAt", "()Ljava/lang/String;", "getCloseAt", "getOpenSince", "getClosedSince", "getHaltedFrom", "getHaltedTo", "getMarketOpenTime", "getMarketCloseTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class UIMarketStatus implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<UIMarketStatus> CREATOR = new Creator();
    private final String closeAt;
    private final String closedSince;
    private final String haltedFrom;
    private final String haltedTo;
    private final String openAt;
    private final String openSince;
    private final MarketStatus status;

    /* compiled from: MarketStatusUIModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Creator implements Parcelable.Creator<UIMarketStatus> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UIMarketStatus createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UIMarketStatus(MarketStatus.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UIMarketStatus[] newArray(int i) {
            return new UIMarketStatus[i];
        }
    }

    /* compiled from: MarketStatusUIModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MarketStatus.values().length];
            try {
                iArr[MarketStatus.Open.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MarketStatus.Closed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MarketStatus.Halted.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ UIMarketStatus copy$default(UIMarketStatus uIMarketStatus, MarketStatus marketStatus, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            marketStatus = uIMarketStatus.status;
        }
        if ((i & 2) != 0) {
            str = uIMarketStatus.openAt;
        }
        if ((i & 4) != 0) {
            str2 = uIMarketStatus.closeAt;
        }
        if ((i & 8) != 0) {
            str3 = uIMarketStatus.openSince;
        }
        if ((i & 16) != 0) {
            str4 = uIMarketStatus.closedSince;
        }
        if ((i & 32) != 0) {
            str5 = uIMarketStatus.haltedFrom;
        }
        if ((i & 64) != 0) {
            str6 = uIMarketStatus.haltedTo;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return uIMarketStatus.copy(marketStatus, str, str10, str3, str9, str7, str8);
    }

    /* renamed from: component1, reason: from getter */
    public final MarketStatus getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOpenAt() {
        return this.openAt;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCloseAt() {
        return this.closeAt;
    }

    /* renamed from: component4, reason: from getter */
    public final String getOpenSince() {
        return this.openSince;
    }

    /* renamed from: component5, reason: from getter */
    public final String getClosedSince() {
        return this.closedSince;
    }

    /* renamed from: component6, reason: from getter */
    public final String getHaltedFrom() {
        return this.haltedFrom;
    }

    /* renamed from: component7, reason: from getter */
    public final String getHaltedTo() {
        return this.haltedTo;
    }

    public final UIMarketStatus copy(MarketStatus status, String openAt, String closeAt, String openSince, String closedSince, String haltedFrom, String haltedTo) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new UIMarketStatus(status, openAt, closeAt, openSince, closedSince, haltedFrom, haltedTo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UIMarketStatus)) {
            return false;
        }
        UIMarketStatus uIMarketStatus = (UIMarketStatus) other;
        return this.status == uIMarketStatus.status && Intrinsics.areEqual(this.openAt, uIMarketStatus.openAt) && Intrinsics.areEqual(this.closeAt, uIMarketStatus.closeAt) && Intrinsics.areEqual(this.openSince, uIMarketStatus.openSince) && Intrinsics.areEqual(this.closedSince, uIMarketStatus.closedSince) && Intrinsics.areEqual(this.haltedFrom, uIMarketStatus.haltedFrom) && Intrinsics.areEqual(this.haltedTo, uIMarketStatus.haltedTo);
    }

    public int hashCode() {
        int hashCode = this.status.hashCode() * 31;
        String str = this.openAt;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.closeAt;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.openSince;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.closedSince;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.haltedFrom;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.haltedTo;
        return hashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "UIMarketStatus(status=" + this.status + ", openAt=" + this.openAt + ", closeAt=" + this.closeAt + ", openSince=" + this.openSince + ", closedSince=" + this.closedSince + ", haltedFrom=" + this.haltedFrom + ", haltedTo=" + this.haltedTo + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.status.name());
        dest.writeString(this.openAt);
        dest.writeString(this.closeAt);
        dest.writeString(this.openSince);
        dest.writeString(this.closedSince);
        dest.writeString(this.haltedFrom);
        dest.writeString(this.haltedTo);
    }

    public UIMarketStatus(MarketStatus status, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.openAt = str;
        this.closeAt = str2;
        this.openSince = str3;
        this.closedSince = str4;
        this.haltedFrom = str5;
        this.haltedTo = str6;
    }

    public final String getCloseAt() {
        return this.closeAt;
    }

    public final String getClosedSince() {
        return this.closedSince;
    }

    public final String getHaltedFrom() {
        return this.haltedFrom;
    }

    public final String getHaltedTo() {
        return this.haltedTo;
    }

    public final String getOpenAt() {
        return this.openAt;
    }

    public final String getOpenSince() {
        return this.openSince;
    }

    public final MarketStatus getStatus() {
        return this.status;
    }

    public final String getMarketOpenTime() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.status.ordinal()];
        if (i == 1) {
            return this.openSince;
        }
        if (i == 2) {
            return this.openAt;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return this.haltedFrom;
    }

    public final String getMarketCloseTime() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.status.ordinal()];
        if (i == 1) {
            return this.closeAt;
        }
        if (i == 2) {
            return this.closedSince;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return this.haltedTo;
    }
}
