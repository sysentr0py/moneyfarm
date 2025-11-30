package com.moneyfarm.sections.pension.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.mikepenz.iconics.typeface.IIcon;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PensionComponents.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/pension/screens/HowItWorksItem;", "", "icon", "Lcom/mikepenz/iconics/typeface/IIcon;", "title", "", "description", "<init>", "(Lcom/mikepenz/iconics/typeface/IIcon;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Lcom/mikepenz/iconics/typeface/IIcon;", "getTitle", "()Ljava/lang/String;", "getDescription", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class HowItWorksItem {
    public static final int $stable = 8;
    private final String description;
    private final IIcon icon;
    private final String title;

    public static /* synthetic */ HowItWorksItem copy$default(HowItWorksItem howItWorksItem, IIcon iIcon, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            iIcon = howItWorksItem.icon;
        }
        if ((i & 2) != 0) {
            str = howItWorksItem.title;
        }
        if ((i & 4) != 0) {
            str2 = howItWorksItem.description;
        }
        return howItWorksItem.copy(iIcon, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final IIcon getIcon() {
        return this.icon;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final HowItWorksItem copy(IIcon icon, String title, String description) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        return new HowItWorksItem(icon, title, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HowItWorksItem)) {
            return false;
        }
        HowItWorksItem howItWorksItem = (HowItWorksItem) other;
        return Intrinsics.areEqual(this.icon, howItWorksItem.icon) && Intrinsics.areEqual(this.title, howItWorksItem.title) && Intrinsics.areEqual(this.description, howItWorksItem.description);
    }

    public int hashCode() {
        return (((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode();
    }

    public String toString() {
        return "HowItWorksItem(icon=" + this.icon + ", title=" + this.title + ", description=" + this.description + ")";
    }

    public HowItWorksItem(IIcon icon, String title, String description) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        this.icon = icon;
        this.title = title;
        this.description = description;
    }

    public final String getDescription() {
        return this.description;
    }

    public final IIcon getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }
}
