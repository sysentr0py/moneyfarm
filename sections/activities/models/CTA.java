package com.moneyfarm.sections.activities.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CTA.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/activities/models/CTA;", "Ljava/io/Serializable;", "label", "", "style", "Lcom/moneyfarm/sections/activities/models/CTAStyle;", "ctaType", "Lcom/moneyfarm/sections/activities/models/CTAType;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/activities/models/CTAStyle;Lcom/moneyfarm/sections/activities/models/CTAType;)V", "getLabel", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/sections/activities/models/CTAStyle;", "getCtaType", "()Lcom/moneyfarm/sections/activities/models/CTAType;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class CTA implements Serializable {
    public static final int $stable = 0;
    private final CTAType ctaType;
    private final String label;
    private final CTAStyle style;

    public static /* synthetic */ CTA copy$default(CTA cta, String str, CTAStyle cTAStyle, CTAType cTAType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cta.label;
        }
        if ((i & 2) != 0) {
            cTAStyle = cta.style;
        }
        if ((i & 4) != 0) {
            cTAType = cta.ctaType;
        }
        return cta.copy(str, cTAStyle, cTAType);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final CTAStyle getStyle() {
        return this.style;
    }

    /* renamed from: component3, reason: from getter */
    public final CTAType getCtaType() {
        return this.ctaType;
    }

    public final CTA copy(String label, CTAStyle style, CTAType ctaType) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(ctaType, "ctaType");
        return new CTA(label, style, ctaType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CTA)) {
            return false;
        }
        CTA cta = (CTA) other;
        return Intrinsics.areEqual(this.label, cta.label) && this.style == cta.style && this.ctaType == cta.ctaType;
    }

    public int hashCode() {
        return (((this.label.hashCode() * 31) + this.style.hashCode()) * 31) + this.ctaType.hashCode();
    }

    public String toString() {
        return "CTA(label=" + this.label + ", style=" + this.style + ", ctaType=" + this.ctaType + ")";
    }

    public CTA(String label, CTAStyle style, CTAType ctaType) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(ctaType, "ctaType");
        this.label = label;
        this.style = style;
        this.ctaType = ctaType;
    }

    public final CTAType getCtaType() {
        return this.ctaType;
    }

    public final String getLabel() {
        return this.label;
    }

    public final CTAStyle getStyle() {
        return this.style;
    }
}
