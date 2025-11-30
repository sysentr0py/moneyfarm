package com.moneyfarm.sections.dashboard.shared.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ui.TagView;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UiModelTag.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "", "label", "", "style", "Lcom/moneyfarm/ui/TagView$Style;", "iconLeft", "Lcom/moneyfarm/ds/IconInterface;", "iconRight", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ui/TagView$Style;Lcom/moneyfarm/ds/IconInterface;Lcom/moneyfarm/ds/IconInterface;)V", "getLabel", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/ui/TagView$Style;", "getIconLeft", "()Lcom/moneyfarm/ds/IconInterface;", "getIconRight", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class UiModelTag {
    public static final int $stable = 8;
    private final IconInterface iconLeft;
    private final IconInterface iconRight;
    private final String label;
    private final TagView.Style style;

    public static /* synthetic */ UiModelTag copy$default(UiModelTag uiModelTag, String str, TagView.Style style, IconInterface iconInterface, IconInterface iconInterface2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uiModelTag.label;
        }
        if ((i & 2) != 0) {
            style = uiModelTag.style;
        }
        if ((i & 4) != 0) {
            iconInterface = uiModelTag.iconLeft;
        }
        if ((i & 8) != 0) {
            iconInterface2 = uiModelTag.iconRight;
        }
        return uiModelTag.copy(str, style, iconInterface, iconInterface2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final TagView.Style getStyle() {
        return this.style;
    }

    /* renamed from: component3, reason: from getter */
    public final IconInterface getIconLeft() {
        return this.iconLeft;
    }

    /* renamed from: component4, reason: from getter */
    public final IconInterface getIconRight() {
        return this.iconRight;
    }

    public final UiModelTag copy(String label, TagView.Style style, IconInterface iconLeft, IconInterface iconRight) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(style, "style");
        return new UiModelTag(label, style, iconLeft, iconRight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiModelTag)) {
            return false;
        }
        UiModelTag uiModelTag = (UiModelTag) other;
        return Intrinsics.areEqual(this.label, uiModelTag.label) && Intrinsics.areEqual(this.style, uiModelTag.style) && Intrinsics.areEqual(this.iconLeft, uiModelTag.iconLeft) && Intrinsics.areEqual(this.iconRight, uiModelTag.iconRight);
    }

    public int hashCode() {
        int hashCode = ((this.label.hashCode() * 31) + this.style.hashCode()) * 31;
        IconInterface iconInterface = this.iconLeft;
        int hashCode2 = (hashCode + (iconInterface == null ? 0 : iconInterface.hashCode())) * 31;
        IconInterface iconInterface2 = this.iconRight;
        return hashCode2 + (iconInterface2 != null ? iconInterface2.hashCode() : 0);
    }

    public String toString() {
        return "UiModelTag(label=" + this.label + ", style=" + this.style + ", iconLeft=" + this.iconLeft + ", iconRight=" + this.iconRight + ")";
    }

    public UiModelTag(String label, TagView.Style style, IconInterface iconInterface, IconInterface iconInterface2) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(style, "style");
        this.label = label;
        this.style = style;
        this.iconLeft = iconInterface;
        this.iconRight = iconInterface2;
    }

    public /* synthetic */ UiModelTag(String str, TagView.Style style, IconInterface iconInterface, IconInterface iconInterface2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, style, (i & 4) != 0 ? null : iconInterface, (i & 8) != 0 ? null : iconInterface2);
    }

    public final IconInterface getIconLeft() {
        return this.iconLeft;
    }

    public final IconInterface getIconRight() {
        return this.iconRight;
    }

    public final String getLabel() {
        return this.label;
    }

    public final TagView.Style getStyle() {
        return this.style;
    }
}
