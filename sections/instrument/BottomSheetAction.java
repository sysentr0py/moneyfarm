package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/BottomSheetAction;", "", "OnDataSource", "OnInfoAlert", "Hide", "Lcom/moneyfarm/sections/instrument/BottomSheetAction$Hide;", "Lcom/moneyfarm/sections/instrument/BottomSheetAction$OnDataSource;", "Lcom/moneyfarm/sections/instrument/BottomSheetAction$OnInfoAlert;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface BottomSheetAction {

    /* compiled from: InstrumentDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/BottomSheetAction$OnDataSource;", "Lcom/moneyfarm/sections/instrument/BottomSheetAction;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OnDataSource implements BottomSheetAction {
        public static final int $stable = 0;
        public static final OnDataSource INSTANCE = new OnDataSource();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnDataSource)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 643010164;
        }

        public String toString() {
            return "OnDataSource";
        }

        private OnDataSource() {
        }
    }

    /* compiled from: InstrumentDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/BottomSheetAction$OnInfoAlert;", "Lcom/moneyfarm/sections/instrument/BottomSheetAction;", "alert", "Lcom/moneyfarm/sections/instrument/InfoAlert;", "<init>", "(Lcom/moneyfarm/sections/instrument/InfoAlert;)V", "getAlert", "()Lcom/moneyfarm/sections/instrument/InfoAlert;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OnInfoAlert implements BottomSheetAction {
        public static final int $stable = 0;
        private final InfoAlert alert;

        public static /* synthetic */ OnInfoAlert copy$default(OnInfoAlert onInfoAlert, InfoAlert infoAlert, int i, Object obj) {
            if ((i & 1) != 0) {
                infoAlert = onInfoAlert.alert;
            }
            return onInfoAlert.copy(infoAlert);
        }

        /* renamed from: component1, reason: from getter */
        public final InfoAlert getAlert() {
            return this.alert;
        }

        public final OnInfoAlert copy(InfoAlert alert) {
            Intrinsics.checkNotNullParameter(alert, "alert");
            return new OnInfoAlert(alert);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnInfoAlert) && Intrinsics.areEqual(this.alert, ((OnInfoAlert) other).alert);
        }

        public int hashCode() {
            return this.alert.hashCode();
        }

        public String toString() {
            return "OnInfoAlert(alert=" + this.alert + ")";
        }

        public OnInfoAlert(InfoAlert alert) {
            Intrinsics.checkNotNullParameter(alert, "alert");
            this.alert = alert;
        }

        public final InfoAlert getAlert() {
            return this.alert;
        }
    }

    /* compiled from: InstrumentDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/BottomSheetAction$Hide;", "Lcom/moneyfarm/sections/instrument/BottomSheetAction;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Hide implements BottomSheetAction {
        public static final int $stable = 0;
        public static final Hide INSTANCE = new Hide();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hide)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1565097966;
        }

        public String toString() {
            return "Hide";
        }

        private Hide() {
        }
    }
}
