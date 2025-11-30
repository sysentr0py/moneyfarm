package com.moneyfarm.sections.activities;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActivitiesActivity.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/activities/ListContentItemPreviewConfig;", "", "isTop", "", "isBottom", "multiSelect", "isSelected", "label", "", "<init>", "(ZZZZLjava/lang/String;)V", "()Z", "getMultiSelect", "getLabel", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ListContentItemPreviewConfig {
    public static final int $stable = 0;
    private final boolean isBottom;
    private final boolean isSelected;
    private final boolean isTop;
    private final String label;
    private final boolean multiSelect;

    public static /* synthetic */ ListContentItemPreviewConfig copy$default(ListContentItemPreviewConfig listContentItemPreviewConfig, boolean z, boolean z2, boolean z3, boolean z4, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = listContentItemPreviewConfig.isTop;
        }
        if ((i & 2) != 0) {
            z2 = listContentItemPreviewConfig.isBottom;
        }
        if ((i & 4) != 0) {
            z3 = listContentItemPreviewConfig.multiSelect;
        }
        if ((i & 8) != 0) {
            z4 = listContentItemPreviewConfig.isSelected;
        }
        if ((i & 16) != 0) {
            str = listContentItemPreviewConfig.label;
        }
        String str2 = str;
        boolean z5 = z3;
        return listContentItemPreviewConfig.copy(z, z2, z5, z4, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsTop() {
        return this.isTop;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsBottom() {
        return this.isBottom;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getMultiSelect() {
        return this.multiSelect;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final ListContentItemPreviewConfig copy(boolean isTop, boolean isBottom, boolean multiSelect, boolean isSelected, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new ListContentItemPreviewConfig(isTop, isBottom, multiSelect, isSelected, label);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListContentItemPreviewConfig)) {
            return false;
        }
        ListContentItemPreviewConfig listContentItemPreviewConfig = (ListContentItemPreviewConfig) other;
        return this.isTop == listContentItemPreviewConfig.isTop && this.isBottom == listContentItemPreviewConfig.isBottom && this.multiSelect == listContentItemPreviewConfig.multiSelect && this.isSelected == listContentItemPreviewConfig.isSelected && Intrinsics.areEqual(this.label, listContentItemPreviewConfig.label);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.isTop) * 31) + Boolean.hashCode(this.isBottom)) * 31) + Boolean.hashCode(this.multiSelect)) * 31) + Boolean.hashCode(this.isSelected)) * 31) + this.label.hashCode();
    }

    public String toString() {
        return "ListContentItemPreviewConfig(isTop=" + this.isTop + ", isBottom=" + this.isBottom + ", multiSelect=" + this.multiSelect + ", isSelected=" + this.isSelected + ", label=" + this.label + ")";
    }

    public ListContentItemPreviewConfig(boolean z, boolean z2, boolean z3, boolean z4, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.isTop = z;
        this.isBottom = z2;
        this.multiSelect = z3;
        this.isSelected = z4;
        this.label = label;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getMultiSelect() {
        return this.multiSelect;
    }

    public final boolean isBottom() {
        return this.isBottom;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final boolean isTop() {
        return this.isTop;
    }
}
