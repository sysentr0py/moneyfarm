package com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ForeignTaxFormUserViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxNavigationEvent;", "", "MoveOn", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxNavigationEvent$MoveOn;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface ForeignTaxNavigationEvent {

    /* compiled from: ForeignTaxFormUserViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxNavigationEvent$MoveOn;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxNavigationEvent;", "requestId", "", "documentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getRequestId", "()Ljava/lang/String;", "getDocumentId", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class MoveOn implements ForeignTaxNavigationEvent {
        public static final int $stable = 0;
        private final String documentId;
        private final String requestId;

        public static /* synthetic */ MoveOn copy$default(MoveOn moveOn, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = moveOn.requestId;
            }
            if ((i & 2) != 0) {
                str2 = moveOn.documentId;
            }
            return moveOn.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getRequestId() {
            return this.requestId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDocumentId() {
            return this.documentId;
        }

        public final MoveOn copy(String requestId, String documentId) {
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(documentId, "documentId");
            return new MoveOn(requestId, documentId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MoveOn)) {
                return false;
            }
            MoveOn moveOn = (MoveOn) other;
            return Intrinsics.areEqual(this.requestId, moveOn.requestId) && Intrinsics.areEqual(this.documentId, moveOn.documentId);
        }

        public int hashCode() {
            return (this.requestId.hashCode() * 31) + this.documentId.hashCode();
        }

        public String toString() {
            return "MoveOn(requestId=" + this.requestId + ", documentId=" + this.documentId + ")";
        }

        public MoveOn(String requestId, String documentId) {
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(documentId, "documentId");
            this.requestId = requestId;
            this.documentId = documentId;
        }

        public final String getDocumentId() {
            return this.documentId;
        }

        public final String getRequestId() {
            return this.requestId;
        }
    }
}
