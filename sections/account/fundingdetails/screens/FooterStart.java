package com.moneyfarm.sections.account.fundingdetails.screens;

import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FundingDetailsItem.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/screens/FooterStart;", "", "label", "", "blurRadius", "Landroidx/compose/ui/unit/Dp;", "<init>", "(Ljava/lang/String;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLabel", "()Ljava/lang/String;", "getBlurRadius-D9Ej5fM", "()F", "F", "component1", "component2", "component2-D9Ej5fM", "copy", "copy-3ABfNKs", "(Ljava/lang/String;F)Lcom/moneyfarm/sections/account/fundingdetails/screens/FooterStart;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class FooterStart {
    public static final int $stable = 0;
    private final float blurRadius;
    private final String label;

    public /* synthetic */ FooterStart(String str, float f, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f);
    }

    /* renamed from: copy-3ABfNKs$default, reason: not valid java name */
    public static /* synthetic */ FooterStart m18074copy3ABfNKs$default(FooterStart footerStart, String str, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = footerStart.label;
        }
        if ((i & 2) != 0) {
            f = footerStart.blurRadius;
        }
        return footerStart.m18076copy3ABfNKs(str, f);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2-D9Ej5fM, reason: not valid java name and from getter */
    public final float getBlurRadius() {
        return this.blurRadius;
    }

    /* renamed from: copy-3ABfNKs, reason: not valid java name */
    public final FooterStart m18076copy3ABfNKs(String label, float blurRadius) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new FooterStart(label, blurRadius, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FooterStart)) {
            return false;
        }
        FooterStart footerStart = (FooterStart) other;
        return Intrinsics.areEqual(this.label, footerStart.label) && Dp.m8853equalsimpl0(this.blurRadius, footerStart.blurRadius);
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + Dp.m8854hashCodeimpl(this.blurRadius);
    }

    public String toString() {
        return "FooterStart(label=" + this.label + ", blurRadius=" + Dp.m8859toStringimpl(this.blurRadius) + ")";
    }

    private FooterStart(String label, float f) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.blurRadius = f;
    }

    /* renamed from: getBlurRadius-D9Ej5fM, reason: not valid java name */
    public final float m18077getBlurRadiusD9Ej5fM() {
        return this.blurRadius;
    }

    public final String getLabel() {
        return this.label;
    }

    public /* synthetic */ FooterStart(String str, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? Dp.m8848constructorimpl(8) : f, null);
    }
}
