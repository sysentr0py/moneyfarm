package com.moneyfarm.sections.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: PensionInfoIntent.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/pension/PensionInfoIntent;", "", "<init>", "()V", "OpenFindCheckAndTransfer", "OpenTransferOnly", "Lcom/moneyfarm/sections/pension/PensionInfoIntent$OpenFindCheckAndTransfer;", "Lcom/moneyfarm/sections/pension/PensionInfoIntent$OpenTransferOnly;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class PensionInfoIntent {
    public static final int $stable = 0;

    public /* synthetic */ PensionInfoIntent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: PensionInfoIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/PensionInfoIntent$OpenFindCheckAndTransfer;", "Lcom/moneyfarm/sections/pension/PensionInfoIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OpenFindCheckAndTransfer extends PensionInfoIntent {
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
            return -1483267250;
        }

        public String toString() {
            return "OpenFindCheckAndTransfer";
        }

        private OpenFindCheckAndTransfer() {
            super(null);
        }
    }

    private PensionInfoIntent() {
    }

    /* compiled from: PensionInfoIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/PensionInfoIntent$OpenTransferOnly;", "Lcom/moneyfarm/sections/pension/PensionInfoIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OpenTransferOnly extends PensionInfoIntent {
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
            return 620439538;
        }

        public String toString() {
            return "OpenTransferOnly";
        }

        private OpenTransferOnly() {
            super(null);
        }
    }
}
