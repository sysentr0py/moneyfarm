package com.moneyfarm.sections.portfolio.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioCustomClickAction.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction;", "Landroid/os/Parcelable;", "LaunchGenericContactUs", "LaunchLifeInsuranceContactUs", "DeletePortfolio", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction$DeletePortfolio;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction$LaunchGenericContactUs;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction$LaunchLifeInsuranceContactUs;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface PortfolioCustomClickAction extends Parcelable {

    /* compiled from: PortfolioCustomClickAction.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\u000b\u001a\u00020\u0007HÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction$LaunchGenericContactUs;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction;", "<init>", "()V", "readResolve", "", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class LaunchGenericContactUs implements PortfolioCustomClickAction {
        public static final int $stable = 0;
        public static final LaunchGenericContactUs INSTANCE = new LaunchGenericContactUs();
        public static final Parcelable.Creator<LaunchGenericContactUs> CREATOR = new Creator();

        /* compiled from: PortfolioCustomClickAction.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<LaunchGenericContactUs> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final LaunchGenericContactUs createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return LaunchGenericContactUs.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final LaunchGenericContactUs[] newArray(int i) {
                return new LaunchGenericContactUs[i];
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
            if (!(other instanceof LaunchGenericContactUs)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1455275808;
        }

        public String toString() {
            return "LaunchGenericContactUs";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private LaunchGenericContactUs() {
        }

        private final Object readResolve() {
            return INSTANCE;
        }
    }

    /* compiled from: PortfolioCustomClickAction.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\u000b\u001a\u00020\u0007HÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction$LaunchLifeInsuranceContactUs;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction;", "<init>", "()V", "readResolve", "", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class LaunchLifeInsuranceContactUs implements PortfolioCustomClickAction {
        public static final int $stable = 0;
        public static final LaunchLifeInsuranceContactUs INSTANCE = new LaunchLifeInsuranceContactUs();
        public static final Parcelable.Creator<LaunchLifeInsuranceContactUs> CREATOR = new Creator();

        /* compiled from: PortfolioCustomClickAction.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<LaunchLifeInsuranceContactUs> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final LaunchLifeInsuranceContactUs createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return LaunchLifeInsuranceContactUs.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final LaunchLifeInsuranceContactUs[] newArray(int i) {
                return new LaunchLifeInsuranceContactUs[i];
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
            if (!(other instanceof LaunchLifeInsuranceContactUs)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1211693927;
        }

        public String toString() {
            return "LaunchLifeInsuranceContactUs";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private LaunchLifeInsuranceContactUs() {
        }

        private final Object readResolve() {
            return INSTANCE;
        }
    }

    /* compiled from: PortfolioCustomClickAction.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0005J\u001d\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction$DeletePortfolio;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction;", "portfolioName", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getPortfolioName", "()Ljava/lang/String;", "describeContents", "", "describeContents-impl", "(Ljava/lang/String;)I", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "toString-impl", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "writeToParcel-impl", "(Ljava/lang/String;Landroid/os/Parcel;I)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes10.dex */
    public static final class DeletePortfolio implements PortfolioCustomClickAction {
        public static final Parcelable.Creator<DeletePortfolio> CREATOR = new Creator();
        private final String portfolioName;

        /* compiled from: PortfolioCustomClickAction.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<DeletePortfolio> {
            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ DeletePortfolio createFromParcel(Parcel parcel) {
                return DeletePortfolio.m20329boximpl(m20338createFromParcelq0US43s(parcel));
            }

            /* renamed from: createFromParcel-q0US43s, reason: not valid java name */
            public final String m20338createFromParcelq0US43s(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return DeletePortfolio.m20330constructorimpl(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DeletePortfolio[] newArray(int i) {
                return new DeletePortfolio[i];
            }
        }

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ DeletePortfolio m20329boximpl(String str) {
            return new DeletePortfolio(str);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static String m20330constructorimpl(String portfolioName) {
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            return portfolioName;
        }

        /* renamed from: describeContents-impl, reason: not valid java name */
        public static final int m20331describeContentsimpl(String str) {
            return 0;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m20332equalsimpl(String str, Object obj) {
            return (obj instanceof DeletePortfolio) && Intrinsics.areEqual(str, ((DeletePortfolio) obj).m20337unboximpl());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m20333equalsimpl0(String str, String str2) {
            return Intrinsics.areEqual(str, str2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m20334hashCodeimpl(String str) {
            return str.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m20335toStringimpl(String str) {
            return "DeletePortfolio(portfolioName=" + str + ")";
        }

        /* renamed from: writeToParcel-impl, reason: not valid java name */
        public static final void m20336writeToParcelimpl(String str, Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(str);
        }

        public boolean equals(Object obj) {
            return m20332equalsimpl(this.portfolioName, obj);
        }

        public int hashCode() {
            return m20334hashCodeimpl(this.portfolioName);
        }

        public String toString() {
            return m20335toStringimpl(this.portfolioName);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ String m20337unboximpl() {
            return this.portfolioName;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return m20331describeContentsimpl(this.portfolioName);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            m20336writeToParcelimpl(this.portfolioName, dest, i);
        }

        private /* synthetic */ DeletePortfolio(String str) {
            this.portfolioName = str;
        }

        public final String getPortfolioName() {
            return this.portfolioName;
        }
    }
}
