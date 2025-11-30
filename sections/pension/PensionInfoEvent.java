package com.moneyfarm.sections.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PensionInfoEvent.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/PensionInfoEvent;", "", "<init>", "()V", "GoToSiPPIntro", "GoToTransferOnly", "GoToFCTWeb", "GoToFCTJourney", "Lcom/moneyfarm/sections/pension/PensionInfoEvent$GoToFCTJourney;", "Lcom/moneyfarm/sections/pension/PensionInfoEvent$GoToFCTWeb;", "Lcom/moneyfarm/sections/pension/PensionInfoEvent$GoToSiPPIntro;", "Lcom/moneyfarm/sections/pension/PensionInfoEvent$GoToTransferOnly;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class PensionInfoEvent {
    public static final int $stable = 0;

    public /* synthetic */ PensionInfoEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: PensionInfoEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/PensionInfoEvent$GoToSiPPIntro;", "Lcom/moneyfarm/sections/pension/PensionInfoEvent;", "applicationId", "", "<init>", "(Ljava/lang/String;)V", "getApplicationId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GoToSiPPIntro extends PensionInfoEvent {
        public static final int $stable = 0;
        private final String applicationId;

        public static /* synthetic */ GoToSiPPIntro copy$default(GoToSiPPIntro goToSiPPIntro, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = goToSiPPIntro.applicationId;
            }
            return goToSiPPIntro.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getApplicationId() {
            return this.applicationId;
        }

        public final GoToSiPPIntro copy(String applicationId) {
            return new GoToSiPPIntro(applicationId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GoToSiPPIntro) && Intrinsics.areEqual(this.applicationId, ((GoToSiPPIntro) other).applicationId);
        }

        public int hashCode() {
            String str = this.applicationId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "GoToSiPPIntro(applicationId=" + this.applicationId + ")";
        }

        public GoToSiPPIntro(String str) {
            super(null);
            this.applicationId = str;
        }

        public final String getApplicationId() {
            return this.applicationId;
        }
    }

    private PensionInfoEvent() {
    }

    /* compiled from: PensionInfoEvent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/PensionInfoEvent$GoToTransferOnly;", "Lcom/moneyfarm/sections/pension/PensionInfoEvent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GoToTransferOnly extends PensionInfoEvent {
        public static final int $stable = 0;
        public static final GoToTransferOnly INSTANCE = new GoToTransferOnly();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GoToTransferOnly)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1049890993;
        }

        public String toString() {
            return "GoToTransferOnly";
        }

        private GoToTransferOnly() {
            super(null);
        }
    }

    /* compiled from: PensionInfoEvent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/PensionInfoEvent$GoToFCTWeb;", "Lcom/moneyfarm/sections/pension/PensionInfoEvent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GoToFCTWeb extends PensionInfoEvent {
        public static final int $stable = 0;
        public static final GoToFCTWeb INSTANCE = new GoToFCTWeb();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GoToFCTWeb)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -679461995;
        }

        public String toString() {
            return "GoToFCTWeb";
        }

        private GoToFCTWeb() {
            super(null);
        }
    }

    /* compiled from: PensionInfoEvent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/PensionInfoEvent$GoToFCTJourney;", "Lcom/moneyfarm/sections/pension/PensionInfoEvent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GoToFCTJourney extends PensionInfoEvent {
        public static final int $stable = 0;
        public static final GoToFCTJourney INSTANCE = new GoToFCTJourney();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GoToFCTJourney)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1044441215;
        }

        public String toString() {
            return "GoToFCTJourney";
        }

        private GoToFCTJourney() {
            super(null);
        }
    }
}
