package com.moneyfarm.sections.contacts.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.rudderstack.android.sdk.core.ReportManager;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CtaData.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/contacts/models/CtaData;", "", "label", "", "style", "Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;Z)V", "getLabel", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;", "getEnabled", "()Z", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class CtaData {
    public static final int $stable = 8;
    private final boolean enabled;
    private final String label;
    private final ButtonSimpleStyle style;

    public static /* synthetic */ CtaData copy$default(CtaData ctaData, String str, ButtonSimpleStyle buttonSimpleStyle, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ctaData.label;
        }
        if ((i & 2) != 0) {
            buttonSimpleStyle = ctaData.style;
        }
        if ((i & 4) != 0) {
            z = ctaData.enabled;
        }
        return ctaData.copy(str, buttonSimpleStyle, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final ButtonSimpleStyle getStyle() {
        return this.style;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    public final CtaData copy(String label, ButtonSimpleStyle style, boolean enabled) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(style, "style");
        return new CtaData(label, style, enabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtaData)) {
            return false;
        }
        CtaData ctaData = (CtaData) other;
        return Intrinsics.areEqual(this.label, ctaData.label) && Intrinsics.areEqual(this.style, ctaData.style) && this.enabled == ctaData.enabled;
    }

    public int hashCode() {
        return (((this.label.hashCode() * 31) + this.style.hashCode()) * 31) + Boolean.hashCode(this.enabled);
    }

    public String toString() {
        return "CtaData(label=" + this.label + ", style=" + this.style + ", enabled=" + this.enabled + ")";
    }

    public CtaData(String label, ButtonSimpleStyle style, boolean z) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(style, "style");
        this.label = label;
        this.style = style;
        this.enabled = z;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getLabel() {
        return this.label;
    }

    public final ButtonSimpleStyle getStyle() {
        return this.style;
    }
}
