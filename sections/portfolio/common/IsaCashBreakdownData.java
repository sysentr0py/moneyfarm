package com.moneyfarm.sections.portfolio.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.AlertStyle;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IsaCashBreakdownData.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/IsaCashBreakdownData;", "", "Success", "Error", "Lcom/moneyfarm/sections/portfolio/common/IsaCashBreakdownData$Error;", "Lcom/moneyfarm/sections/portfolio/common/IsaCashBreakdownData$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface IsaCashBreakdownData {

    /* compiled from: IsaCashBreakdownData.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/IsaCashBreakdownData$Success;", "Lcom/moneyfarm/sections/portfolio/common/IsaCashBreakdownData;", "data", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData;", "<init>", "(Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData;)V", "getData", "()Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Success implements IsaCashBreakdownData {
        public static final int $stable = 8;
        private final ValueBreakdownData data;

        public static /* synthetic */ Success copy$default(Success success, ValueBreakdownData valueBreakdownData, int i, Object obj) {
            if ((i & 1) != 0) {
                valueBreakdownData = success.data;
            }
            return success.copy(valueBreakdownData);
        }

        /* renamed from: component1, reason: from getter */
        public final ValueBreakdownData getData() {
            return this.data;
        }

        public final Success copy(ValueBreakdownData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new Success(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.data, ((Success) other).data);
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        public String toString() {
            return "Success(data=" + this.data + ")";
        }

        public Success(ValueBreakdownData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        public final ValueBreakdownData getData() {
            return this.data;
        }
    }

    /* compiled from: IsaCashBreakdownData.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/IsaCashBreakdownData$Error;", "Lcom/moneyfarm/sections/portfolio/common/IsaCashBreakdownData;", "title", "", "message", "alertStyle", "Lcom/moneyfarm/ds/composables/AlertStyle;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/composables/AlertStyle;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getAlertStyle", "()Lcom/moneyfarm/ds/composables/AlertStyle;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Error implements IsaCashBreakdownData {
        public static final int $stable = 8;
        private final AlertStyle alertStyle;
        private final String message;
        private final String title;

        public static /* synthetic */ Error copy$default(Error error, String str, String str2, AlertStyle alertStyle, int i, Object obj) {
            if ((i & 1) != 0) {
                str = error.title;
            }
            if ((i & 2) != 0) {
                str2 = error.message;
            }
            if ((i & 4) != 0) {
                alertStyle = error.alertStyle;
            }
            return error.copy(str, str2, alertStyle);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: component3, reason: from getter */
        public final AlertStyle getAlertStyle() {
            return this.alertStyle;
        }

        public final Error copy(String title, String message, AlertStyle alertStyle) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(alertStyle, "alertStyle");
            return new Error(title, message, alertStyle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.title, error.title) && Intrinsics.areEqual(this.message, error.message) && Intrinsics.areEqual(this.alertStyle, error.alertStyle);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.alertStyle.hashCode();
        }

        public String toString() {
            return "Error(title=" + this.title + ", message=" + this.message + ", alertStyle=" + this.alertStyle + ")";
        }

        public Error(String title, String message, AlertStyle alertStyle) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(alertStyle, "alertStyle");
            this.title = title;
            this.message = message;
            this.alertStyle = alertStyle;
        }

        public final AlertStyle getAlertStyle() {
            return this.alertStyle;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getTitle() {
            return this.title;
        }
    }
}
