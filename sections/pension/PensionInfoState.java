package com.moneyfarm.sections.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: PensionInfoState.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/pension/PensionInfoState;", "", "<init>", "()V", "Loading", "SetContent", "Lcom/moneyfarm/sections/pension/PensionInfoState$Loading;", "Lcom/moneyfarm/sections/pension/PensionInfoState$SetContent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class PensionInfoState {
    public static final int $stable = 0;

    public /* synthetic */ PensionInfoState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: PensionInfoState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/PensionInfoState$Loading;", "Lcom/moneyfarm/sections/pension/PensionInfoState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Loading extends PensionInfoState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -546821986;
        }

        public String toString() {
            return "Loading";
        }

        private Loading() {
            super(null);
        }
    }

    private PensionInfoState() {
    }

    /* compiled from: PensionInfoState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/PensionInfoState$SetContent;", "Lcom/moneyfarm/sections/pension/PensionInfoState;", "hasAnActiveSipp", "", "<init>", "(Z)V", "getHasAnActiveSipp", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SetContent extends PensionInfoState {
        public static final int $stable = 0;
        private final boolean hasAnActiveSipp;

        public static /* synthetic */ SetContent copy$default(SetContent setContent, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = setContent.hasAnActiveSipp;
            }
            return setContent.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getHasAnActiveSipp() {
            return this.hasAnActiveSipp;
        }

        public final SetContent copy(boolean hasAnActiveSipp) {
            return new SetContent(hasAnActiveSipp);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetContent) && this.hasAnActiveSipp == ((SetContent) other).hasAnActiveSipp;
        }

        public int hashCode() {
            return Boolean.hashCode(this.hasAnActiveSipp);
        }

        public String toString() {
            return "SetContent(hasAnActiveSipp=" + this.hasAnActiveSipp + ")";
        }

        public SetContent(boolean z) {
            super(null);
            this.hasAnActiveSipp = z;
        }

        public final boolean getHasAnActiveSipp() {
            return this.hasAnActiveSipp;
        }
    }
}
