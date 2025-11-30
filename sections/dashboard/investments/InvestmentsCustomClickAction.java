package com.moneyfarm.sections.dashboard.investments;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvestmentsCustomClickAction.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/dashboard/investments/InvestmentsCustomClickAction;", "Landroid/os/Parcelable;", "<init>", "()V", "ShareInvestingDiscoveryPicker", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsCustomClickAction$ShareInvestingDiscoveryPicker;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class InvestmentsCustomClickAction implements Parcelable {
    public static final int $stable = 0;

    public /* synthetic */ InvestmentsCustomClickAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private InvestmentsCustomClickAction() {
    }

    /* compiled from: InvestmentsCustomClickAction.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\u000b\u001a\u00020\u0007HÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/dashboard/investments/InvestmentsCustomClickAction$ShareInvestingDiscoveryPicker;", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsCustomClickAction;", "<init>", "()V", "readResolve", "", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ShareInvestingDiscoveryPicker extends InvestmentsCustomClickAction {
        public static final int $stable = 0;
        public static final ShareInvestingDiscoveryPicker INSTANCE = new ShareInvestingDiscoveryPicker();
        public static final Parcelable.Creator<ShareInvestingDiscoveryPicker> CREATOR = new Creator();

        /* compiled from: InvestmentsCustomClickAction.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<ShareInvestingDiscoveryPicker> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ShareInvestingDiscoveryPicker createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return ShareInvestingDiscoveryPicker.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ShareInvestingDiscoveryPicker[] newArray(int i) {
                return new ShareInvestingDiscoveryPicker[i];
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
            if (!(other instanceof ShareInvestingDiscoveryPicker)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -404989102;
        }

        public String toString() {
            return "ShareInvestingDiscoveryPicker";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private ShareInvestingDiscoveryPicker() {
            super(null);
        }

        private final Object readResolve() {
            return INSTANCE;
        }
    }
}
