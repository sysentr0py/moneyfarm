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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/ds/composables/MfChipGroupItem;", "", "label", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Z)V", "getLabel", "()Ljava/lang/String;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getEnabled", "()Z", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class MfChipGroupItem {
    private final boolean enabled;
    private final ImageVector icon;
    private final String label;

    public static /* synthetic */ MfChipGroupItem copy$default(MfChipGroupItem mfChipGroupItem, String str, ImageVector imageVector, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mfChipGroupItem.label;
        }
        if ((i & 2) != 0) {
            imageVector = mfChipGroupItem.icon;
        }
        if ((i & 4) != 0) {
            z = mfChipGroupItem.enabled;
        }
        return mfChipGroupItem.copy(str, imageVector, z);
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

    public final MfChipGroupItem copy(String label, ImageVector icon, boolean enabled) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new MfChipGroupItem(label, icon, enabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MfChipGroupItem)) {
            return false;
        }
        MfChipGroupItem mfChipGroupItem = (MfChipGroupItem) other;
        return Intrinsics.areEqual(this.label, mfChipGroupItem.label) && Intrinsics.areEqual(this.icon, mfChipGroupItem.icon) && this.enabled == mfChipGroupItem.enabled;
    }

    public int hashCode() {
        return (((this.label.hashCode() * 31) + this.icon.hashCode()) * 31) + Boolean.hashCode(this.enabled);
    }

    public String toString() {
        return "MfChipGroupItem(label=" + this.label + ", icon=" + this.icon + ", enabled=" + this.enabled + ")";
    }

    public MfChipGroupItem(String label, ImageVector icon, boolean z) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.label = label;
        this.icon = icon;
        this.enabled = z;
    }

    public /* synthetic */ MfChipGroupItem(String str, ImageVector imageVector, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, imageVector, (i & 4) != 0 ? true : z);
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
}
