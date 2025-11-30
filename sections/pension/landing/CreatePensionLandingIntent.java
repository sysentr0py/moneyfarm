package com.moneyfarm.sections.pension.landing;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: CreatePensionLandingIntent.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent;", "", "<init>", "()V", "OpenFindCheckAndTransfer", "OpenTransferOnly", "OpenPensionServices", "OpenCreateSipp", HttpHeaders.REFRESH, "Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent$OpenCreateSipp;", "Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent$OpenFindCheckAndTransfer;", "Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent$OpenPensionServices;", "Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent$OpenTransferOnly;", "Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent$Refresh;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class CreatePensionLandingIntent {
    public static final int $stable = 0;

    public /* synthetic */ CreatePensionLandingIntent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: CreatePensionLandingIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent$OpenFindCheckAndTransfer;", "Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OpenFindCheckAndTransfer extends CreatePensionLandingIntent {
        public static final int $stable = 0;
        public static final OpenFindCheckAndTransfer INSTANCE = new OpenFindCheckAndTransfer();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenFindCheckAndTransfer)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 270590360;
        }

        public String toString() {
            return "OpenFindCheckAndTransfer";
        }

        private OpenFindCheckAndTransfer() {
            super(null);
        }
    }

    private CreatePensionLandingIntent() {
    }

    /* compiled from: CreatePensionLandingIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent$OpenTransferOnly;", "Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OpenTransferOnly extends CreatePensionLandingIntent {
        public static final int $stable = 0;
        public static final OpenTransferOnly INSTANCE = new OpenTransferOnly();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenTransferOnly)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1041969092;
        }

        public String toString() {
            return "OpenTransferOnly";
        }

        private OpenTransferOnly() {
            super(null);
        }
    }

    /* compiled from: CreatePensionLandingIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent$OpenPensionServices;", "Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OpenPensionServices extends CreatePensionLandingIntent {
        public static final int $stable = 0;
        public static final OpenPensionServices INSTANCE = new OpenPensionServices();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenPensionServices)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 10499495;
        }

        public String toString() {
            return "OpenPensionServices";
        }

        private OpenPensionServices() {
            super(null);
        }
    }

    /* compiled from: CreatePensionLandingIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent$OpenCreateSipp;", "Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OpenCreateSipp extends CreatePensionLandingIntent {
        public static final int $stable = 0;
        public static final OpenCreateSipp INSTANCE = new OpenCreateSipp();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenCreateSipp)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2094351671;
        }

        public String toString() {
            return "OpenCreateSipp";
        }

        private OpenCreateSipp() {
            super(null);
        }
    }

    /* compiled from: CreatePensionLandingIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent$Refresh;", "Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Refresh extends CreatePensionLandingIntent {
        public static final int $stable = 0;
        public static final Refresh INSTANCE = new Refresh();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Refresh)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1394381280;
        }

        public String toString() {
            return HttpHeaders.REFRESH;
        }

        private Refresh() {
            super(null);
        }
    }
}
