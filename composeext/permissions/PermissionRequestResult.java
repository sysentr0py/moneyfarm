package com.moneyfarm.composeext.permissions;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* compiled from: PermissionRequestResult.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/composeext/permissions/PermissionRequestResult;", "", "Granted", "Denied", "Lcom/moneyfarm/composeext/permissions/PermissionRequestResult$Denied;", "Lcom/moneyfarm/composeext/permissions/PermissionRequestResult$Granted;", "compose-ext_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes8.dex */
public interface PermissionRequestResult {

    /* compiled from: PermissionRequestResult.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/composeext/permissions/PermissionRequestResult$Granted;", "Lcom/moneyfarm/composeext/permissions/PermissionRequestResult;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "compose-ext_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes8.dex */
    public static final /* data */ class Granted implements PermissionRequestResult {
        public static final int $stable = 0;
        public static final Granted INSTANCE = new Granted();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Granted)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -644552506;
        }

        public String toString() {
            return "Granted";
        }

        private Granted() {
        }
    }

    /* compiled from: PermissionRequestResult.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/composeext/permissions/PermissionRequestResult$Denied;", "Lcom/moneyfarm/composeext/permissions/PermissionRequestResult;", "showRationale", "", "constructor-impl", "(Z)Z", "getShowRationale", "()Z", "equals", Request.JsonKeys.OTHER, "", "equals-impl", "(ZLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Z)I", "toString", "", "toString-impl", "(Z)Ljava/lang/String;", "compose-ext_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes8.dex */
    public static final class Denied implements PermissionRequestResult {
        private final boolean showRationale;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Denied m10887boximpl(boolean z) {
            return new Denied(z);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static boolean m10888constructorimpl(boolean z) {
            return z;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m10889equalsimpl(boolean z, Object obj) {
            return (obj instanceof Denied) && z == ((Denied) obj).m10893unboximpl();
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m10890equalsimpl0(boolean z, boolean z2) {
            return z == z2;
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m10891hashCodeimpl(boolean z) {
            return Boolean.hashCode(z);
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m10892toStringimpl(boolean z) {
            return "Denied(showRationale=" + z + ")";
        }

        public boolean equals(Object obj) {
            return m10889equalsimpl(this.showRationale, obj);
        }

        public int hashCode() {
            return m10891hashCodeimpl(this.showRationale);
        }

        public String toString() {
            return m10892toStringimpl(this.showRationale);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ boolean m10893unboximpl() {
            return this.showRationale;
        }

        private /* synthetic */ Denied(boolean z) {
            this.showRationale = z;
        }

        public final boolean getShowRationale() {
            return this.showRationale;
        }
    }
}
