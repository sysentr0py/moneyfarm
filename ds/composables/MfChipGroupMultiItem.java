package com.moneyfarm.ds.composables;

import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.rudderstack.android.sdk.core.ReportManager;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfChipGroup.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/ds/composables/MfChipGroupMultiItem;", "", "label", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "selected", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;ZZ)V", "getLabel", "()Ljava/lang/String;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getEnabled", "()Z", "getSelected", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class MfChipGroupMultiItem {
    private final boolean enabled;
    private final ImageVector icon;
    private final String label;
    private final boolean selected;

    public static /* synthetic */ MfChipGroupMultiItem copy$default(MfChipGroupMultiItem mfChipGroupMultiItem, String str, ImageVector imageVector, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mfChipGroupMultiItem.label;
        }
        if ((i & 2) != 0) {
            imageVector = mfChipGroupMultiItem.icon;
        }
        if ((i & 4) != 0) {
            z = mfChipGroupMultiItem.enabled;
        }
        if ((i & 8) != 0) {
            z2 = mfChipGroupMultiItem.selected;
        }
        return mfChipGroupMultiItem.copy(str, imageVector, z, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final ImageVector getIcon() {
        return this.icon;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    public final MfChipGroupMultiItem copy(String label, ImageVector icon, boolean enabled, boolean selected) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new MfChipGroupMultiItem(label, icon, enabled, selected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MfChipGroupMultiItem)) {
            return false;
        }
        MfChipGroupMultiItem mfChipGroupMultiItem = (MfChipGroupMultiItem) other;
        return Intrinsics.areEqual(this.label, mfChipGroupMultiItem.label) && Intrinsics.areEqual(this.icon, mfChipGroupMultiItem.icon) && this.enabled == mfChipGroupMultiItem.enabled && this.selected == mfChipGroupMultiItem.selected;
    }

    public int hashCode() {
        return (((((this.label.hashCode() * 31) + this.icon.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.selected);
    }

    public String toString() {
        return "MfChipGroupMultiItem(label=" + this.label + ", icon=" + this.icon + ", enabled=" + this.enabled + ", selected=" + this.selected + ")";
    }

    public MfChipGroupMultiItem(String label, ImageVector icon, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.label = label;
        this.icon = icon;
        this.enabled = z;
        this.selected = z2;
    }

    public /* synthetic */ MfChipGroupMultiItem(String str, ImageVector imageVector, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, imageVector, (i & 4) != 0 ? true : z, (i & 8) != 0 ? false : z2);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getSelected() {
        return this.selected;
    }
}
