package com.moneyfarm.sections.account.fundingdetails.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.LinkSimpleStyle;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FundingDetailsItem.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/screens/LinkData;", "", "cta", "", "style", "Lcom/moneyfarm/ds/composables/LinkSimpleStyle;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/composables/LinkSimpleStyle;Lkotlin/jvm/functions/Function0;)V", "getCta", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/ds/composables/LinkSimpleStyle;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class LinkData {
    public static final int $stable = 8;
    private final String cta;
    private final Function0<Unit> onClick;
    private final LinkSimpleStyle style;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LinkData copy$default(LinkData linkData, String str, LinkSimpleStyle linkSimpleStyle, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = linkData.cta;
        }
        if ((i & 2) != 0) {
            linkSimpleStyle = linkData.style;
        }
        if ((i & 4) != 0) {
            function0 = linkData.onClick;
        }
        return linkData.copy(str, linkSimpleStyle, function0);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCta() {
        return this.cta;
    }

    /* renamed from: component2, reason: from getter */
    public final LinkSimpleStyle getStyle() {
        return this.style;
    }

    public final Function0<Unit> component3() {
        return this.onClick;
    }

    public final LinkData copy(String cta, LinkSimpleStyle style, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new LinkData(cta, style, onClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkData)) {
            return false;
        }
        LinkData linkData = (LinkData) other;
        return Intrinsics.areEqual(this.cta, linkData.cta) && Intrinsics.areEqual(this.style, linkData.style) && Intrinsics.areEqual(this.onClick, linkData.onClick);
    }

    public int hashCode() {
        return (((this.cta.hashCode() * 31) + this.style.hashCode()) * 31) + this.onClick.hashCode();
    }

    public String toString() {
        return "LinkData(cta=" + this.cta + ", style=" + this.style + ", onClick=" + this.onClick + ")";
    }

    public LinkData(String cta, LinkSimpleStyle style, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.cta = cta;
        this.style = style;
        this.onClick = onClick;
    }

    public /* synthetic */ LinkData(String str, LinkSimpleStyle.NormalNegative normalNegative, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? LinkSimpleStyle.NormalNegative.INSTANCE : normalNegative, function0);
    }

    public final String getCta() {
        return this.cta;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    public final LinkSimpleStyle getStyle() {
        return this.style;
    }
}
