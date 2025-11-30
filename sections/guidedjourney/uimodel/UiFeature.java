package com.moneyfarm.sections.guidedjourney.uimodel;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.IconInterface;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UiFeature.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/uimodel/UiFeature;", "", "label", "", "icon", "Lcom/moneyfarm/ds/IconInterface;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;)V", "getLabel", "()Ljava/lang/String;", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class UiFeature {
    public static final int $stable = 8;
    private final IconInterface icon;
    private final String label;

    public static /* synthetic */ UiFeature copy$default(UiFeature uiFeature, String str, IconInterface iconInterface, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uiFeature.label;
        }
        if ((i & 2) != 0) {
            iconInterface = uiFeature.icon;
        }
        return uiFeature.copy(str, iconInterface);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final IconInterface getIcon() {
        return this.icon;
    }

    public final UiFeature copy(String label, IconInterface icon) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new UiFeature(label, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiFeature)) {
            return false;
        }
        UiFeature uiFeature = (UiFeature) other;
        return Intrinsics.areEqual(this.label, uiFeature.label) && Intrinsics.areEqual(this.icon, uiFeature.icon);
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + this.icon.hashCode();
    }

    public String toString() {
        return "UiFeature(label=" + this.label + ", icon=" + this.icon + ")";
    }

    public UiFeature(String label, IconInterface icon) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.label = label;
        this.icon = icon;
    }

    public final IconInterface getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }
}
