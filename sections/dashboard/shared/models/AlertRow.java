package com.moneyfarm.sections.dashboard.shared.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlertRow.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/AlertRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "title", "", "message", "style", "Lcom/moneyfarm/ds/composables/AlertStyle;", "cta", "Lcom/moneyfarm/ds/composables/AlertCta;", "showBorder", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/composables/AlertStyle;Lcom/moneyfarm/ds/composables/AlertCta;Z)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getStyle", "()Lcom/moneyfarm/ds/composables/AlertStyle;", "getCta", "()Lcom/moneyfarm/ds/composables/AlertCta;", "getShowBorder", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class AlertRow extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final AlertCta cta;
    private final String message;
    private final boolean showBorder;
    private final AlertStyle style;
    private final String title;

    public AlertRow() {
        this(null, null, null, null, false, 31, null);
    }

    public static /* synthetic */ AlertRow copy$default(AlertRow alertRow, String str, String str2, AlertStyle alertStyle, AlertCta alertCta, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = alertRow.title;
        }
        if ((i & 2) != 0) {
            str2 = alertRow.message;
        }
        if ((i & 4) != 0) {
            alertStyle = alertRow.style;
        }
        if ((i & 8) != 0) {
            alertCta = alertRow.cta;
        }
        if ((i & 16) != 0) {
            z = alertRow.showBorder;
        }
        boolean z2 = z;
        AlertStyle alertStyle2 = alertStyle;
        return alertRow.copy(str, str2, alertStyle2, alertCta, z2);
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
    public final AlertStyle getStyle() {
        return this.style;
    }

    /* renamed from: component4, reason: from getter */
    public final AlertCta getCta() {
        return this.cta;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getShowBorder() {
        return this.showBorder;
    }

    public final AlertRow copy(String title, String message, AlertStyle style, AlertCta cta, boolean showBorder) {
        Intrinsics.checkNotNullParameter(style, "style");
        return new AlertRow(title, message, style, cta, showBorder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlertRow)) {
            return false;
        }
        AlertRow alertRow = (AlertRow) other;
        return Intrinsics.areEqual(this.title, alertRow.title) && Intrinsics.areEqual(this.message, alertRow.message) && Intrinsics.areEqual(this.style, alertRow.style) && Intrinsics.areEqual(this.cta, alertRow.cta) && this.showBorder == alertRow.showBorder;
    }

    public int hashCode() {
        String str = this.title;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.style.hashCode()) * 31;
        AlertCta alertCta = this.cta;
        return ((hashCode2 + (alertCta != null ? alertCta.hashCode() : 0)) * 31) + Boolean.hashCode(this.showBorder);
    }

    public String toString() {
        return "AlertRow(title=" + this.title + ", message=" + this.message + ", style=" + this.style + ", cta=" + this.cta + ", showBorder=" + this.showBorder + ")";
    }

    public /* synthetic */ AlertRow(String str, String str2, AlertStyle.Tip tip, AlertCta alertCta, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? new AlertStyle.Tip(null, 1, null) : tip, (i & 8) != 0 ? null : alertCta, (i & 16) != 0 ? true : z);
    }

    public final AlertCta getCta() {
        return this.cta;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getShowBorder() {
        return this.showBorder;
    }

    public final AlertStyle getStyle() {
        return this.style;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlertRow(String str, String str2, AlertStyle style, AlertCta alertCta, boolean z) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(style, "style");
        this.title = str;
        this.message = str2;
        this.style = style;
        this.cta = alertCta;
        this.showBorder = z;
    }
}
