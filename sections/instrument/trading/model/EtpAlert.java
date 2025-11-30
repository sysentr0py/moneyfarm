package com.moneyfarm.sections.instrument.trading.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.AlertStyle;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EtpAlert.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/EtpAlert;", "", "style", "Lcom/moneyfarm/ds/composables/AlertStyle;", "message", "", "<init>", "(Lcom/moneyfarm/ds/composables/AlertStyle;Ljava/lang/String;)V", "getStyle", "()Lcom/moneyfarm/ds/composables/AlertStyle;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class EtpAlert {
    public static final int $stable = 8;
    private final String message;
    private final AlertStyle style;

    public static /* synthetic */ EtpAlert copy$default(EtpAlert etpAlert, AlertStyle alertStyle, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            alertStyle = etpAlert.style;
        }
        if ((i & 2) != 0) {
            str = etpAlert.message;
        }
        return etpAlert.copy(alertStyle, str);
    }

    /* renamed from: component1, reason: from getter */
    public final AlertStyle getStyle() {
        return this.style;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final EtpAlert copy(AlertStyle style, String message) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(message, "message");
        return new EtpAlert(style, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EtpAlert)) {
            return false;
        }
        EtpAlert etpAlert = (EtpAlert) other;
        return Intrinsics.areEqual(this.style, etpAlert.style) && Intrinsics.areEqual(this.message, etpAlert.message);
    }

    public int hashCode() {
        return (this.style.hashCode() * 31) + this.message.hashCode();
    }

    public String toString() {
        return "EtpAlert(style=" + this.style + ", message=" + this.message + ")";
    }

    public EtpAlert(AlertStyle style, String message) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(message, "message");
        this.style = style;
        this.message = message;
    }

    public final String getMessage() {
        return this.message;
    }

    public final AlertStyle getStyle() {
        return this.style;
    }
}
