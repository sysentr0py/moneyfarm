package com.moneyfarm.sections.account.fundingdetails.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.mikepenz.iconics.typeface.IIcon;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FundingDetailsItem.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/screens/FooterEnd;", "", "label", "", "icon", "Lcom/mikepenz/iconics/typeface/IIcon;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lcom/mikepenz/iconics/typeface/IIcon;Lkotlin/jvm/functions/Function0;)V", "getLabel", "()Ljava/lang/String;", "getIcon", "()Lcom/mikepenz/iconics/typeface/IIcon;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class FooterEnd {
    public static final int $stable = 8;
    private final IIcon icon;
    private final String label;
    private final Function0<Unit> onClick;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FooterEnd copy$default(FooterEnd footerEnd, String str, IIcon iIcon, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = footerEnd.label;
        }
        if ((i & 2) != 0) {
            iIcon = footerEnd.icon;
        }
        if ((i & 4) != 0) {
            function0 = footerEnd.onClick;
        }
        return footerEnd.copy(str, iIcon, function0);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final IIcon getIcon() {
        return this.icon;
    }

    public final Function0<Unit> component3() {
        return this.onClick;
    }

    public final FooterEnd copy(String label, IIcon icon, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new FooterEnd(label, icon, onClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FooterEnd)) {
            return false;
        }
        FooterEnd footerEnd = (FooterEnd) other;
        return Intrinsics.areEqual(this.label, footerEnd.label) && Intrinsics.areEqual(this.icon, footerEnd.icon) && Intrinsics.areEqual(this.onClick, footerEnd.onClick);
    }

    public int hashCode() {
        int hashCode = this.label.hashCode() * 31;
        IIcon iIcon = this.icon;
        int hashCode2 = (hashCode + (iIcon == null ? 0 : iIcon.hashCode())) * 31;
        Function0<Unit> function0 = this.onClick;
        return hashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        return "FooterEnd(label=" + this.label + ", icon=" + this.icon + ", onClick=" + this.onClick + ")";
    }

    public FooterEnd(String label, IIcon iIcon, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.icon = iIcon;
        this.onClick = function0;
    }

    public /* synthetic */ FooterEnd(String str, IIcon iIcon, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : iIcon, (i & 4) != 0 ? null : function0);
    }

    public final IIcon getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }
}
