package com.moneyfarm.ds.composables.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.MfTag;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Tag.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/ds/composables/models/Tag;", "", "style", "Lcom/moneyfarm/ds/composables/MfTag$Style;", "label", "", "icon", "Lcom/moneyfarm/ds/IconInterface;", "<init>", "(Lcom/moneyfarm/ds/composables/MfTag$Style;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;)V", "getStyle", "()Lcom/moneyfarm/ds/composables/MfTag$Style;", "getLabel", "()Ljava/lang/String;", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class Tag {
    public static final int $stable = 8;
    private final IconInterface icon;
    private final String label;
    private final MfTag.Style style;

    public static /* synthetic */ Tag copy$default(Tag tag, MfTag.Style style, String str, IconInterface iconInterface, int i, Object obj) {
        if ((i & 1) != 0) {
            style = tag.style;
        }
        if ((i & 2) != 0) {
            str = tag.label;
        }
        if ((i & 4) != 0) {
            iconInterface = tag.icon;
        }
        return tag.copy(style, str, iconInterface);
    }

    /* renamed from: component1, reason: from getter */
    public final MfTag.Style getStyle() {
        return this.style;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component3, reason: from getter */
    public final IconInterface getIcon() {
        return this.icon;
    }

    public final Tag copy(MfTag.Style style, String label, IconInterface icon) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(label, "label");
        return new Tag(style, label, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Tag)) {
            return false;
        }
        Tag tag = (Tag) other;
        return this.style == tag.style && Intrinsics.areEqual(this.label, tag.label) && Intrinsics.areEqual(this.icon, tag.icon);
    }

    public int hashCode() {
        int hashCode = ((this.style.hashCode() * 31) + this.label.hashCode()) * 31;
        IconInterface iconInterface = this.icon;
        return hashCode + (iconInterface == null ? 0 : iconInterface.hashCode());
    }

    public String toString() {
        return "Tag(style=" + this.style + ", label=" + this.label + ", icon=" + this.icon + ")";
    }

    public Tag(MfTag.Style style, String label, IconInterface iconInterface) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(label, "label");
        this.style = style;
        this.label = label;
        this.icon = iconInterface;
    }

    public /* synthetic */ Tag(MfTag.Style style, String str, IconInterface iconInterface, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(style, str, (i & 4) != 0 ? null : iconInterface);
    }

    public final IconInterface getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final MfTag.Style getStyle() {
        return this.style;
    }
}
