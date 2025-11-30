package com.moneyfarm.sections.stories.customcontent;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EsgList.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/stories/customcontent/ListItemData;", "", "iconRes", "", "label", "", "<init>", "(ILjava/lang/String;)V", "getIconRes", "()I", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class ListItemData {
    public static final int $stable = 0;
    private final int iconRes;
    private final String label;

    public static /* synthetic */ ListItemData copy$default(ListItemData listItemData, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = listItemData.iconRes;
        }
        if ((i2 & 2) != 0) {
            str = listItemData.label;
        }
        return listItemData.copy(i, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getIconRes() {
        return this.iconRes;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final ListItemData copy(int iconRes, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new ListItemData(iconRes, label);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListItemData)) {
            return false;
        }
        ListItemData listItemData = (ListItemData) other;
        return this.iconRes == listItemData.iconRes && Intrinsics.areEqual(this.label, listItemData.label);
    }

    public int hashCode() {
        return (Integer.hashCode(this.iconRes) * 31) + this.label.hashCode();
    }

    public String toString() {
        return "ListItemData(iconRes=" + this.iconRes + ", label=" + this.label + ")";
    }

    public ListItemData(int i, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.iconRes = i;
        this.label = label;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final String getLabel() {
        return this.label;
    }
}
