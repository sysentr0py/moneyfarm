package com.moneyfarm.sections.instrument.trading.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.AlertStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MarketAlertModel.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/MarketAlertModel;", "", "style", "Lcom/moneyfarm/ds/composables/AlertStyle;", "text", "", "message", "<init>", "(Lcom/moneyfarm/ds/composables/AlertStyle;Ljava/lang/String;Ljava/lang/String;)V", "getStyle", "()Lcom/moneyfarm/ds/composables/AlertStyle;", "getText", "()Ljava/lang/String;", "getMessage", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class MarketAlertModel {
    public static final int $stable = 8;
    private final String message;
    private final AlertStyle style;
    private final String text;

    public MarketAlertModel(AlertStyle style, String text, String str) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(text, "text");
        this.style = style;
        this.text = text;
        this.message = str;
    }

    public /* synthetic */ MarketAlertModel(AlertStyle alertStyle, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(alertStyle, str, (i & 4) != 0 ? null : str2);
    }

    public final String getMessage() {
        return this.message;
    }

    public final AlertStyle getStyle() {
        return this.style;
    }

    public final String getText() {
        return this.text;
    }
}
