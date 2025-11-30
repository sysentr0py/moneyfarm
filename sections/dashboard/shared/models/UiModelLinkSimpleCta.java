package com.moneyfarm.sections.dashboard.shared.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.models.LinkStyle;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UiModelLinkSimpleCta.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/UiModelLinkSimpleCta;", "", "style", "Lcom/moneyfarm/ds/components/models/LinkStyle;", "label", "", "icon", "Lcom/moneyfarm/ds/IconInterface;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "<init>", "(Lcom/moneyfarm/ds/components/models/LinkStyle;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Landroid/view/View$OnClickListener;)V", "getStyle", "()Lcom/moneyfarm/ds/components/models/LinkStyle;", "getLabel", "()Ljava/lang/String;", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getListener", "()Landroid/view/View$OnClickListener;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class UiModelLinkSimpleCta {
    public static final int $stable = 8;
    private final IconInterface icon;
    private final String label;
    private final View.OnClickListener listener;
    private final LinkStyle style;

    public static /* synthetic */ UiModelLinkSimpleCta copy$default(UiModelLinkSimpleCta uiModelLinkSimpleCta, LinkStyle linkStyle, String str, IconInterface iconInterface, View.OnClickListener onClickListener, int i, Object obj) {
        if ((i & 1) != 0) {
            linkStyle = uiModelLinkSimpleCta.style;
        }
        if ((i & 2) != 0) {
            str = uiModelLinkSimpleCta.label;
        }
        if ((i & 4) != 0) {
            iconInterface = uiModelLinkSimpleCta.icon;
        }
        if ((i & 8) != 0) {
            onClickListener = uiModelLinkSimpleCta.listener;
        }
        return uiModelLinkSimpleCta.copy(linkStyle, str, iconInterface, onClickListener);
    }

    /* renamed from: component1, reason: from getter */
    public final LinkStyle getStyle() {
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

    /* renamed from: component4, reason: from getter */
    public final View.OnClickListener getListener() {
        return this.listener;
    }

    public final UiModelLinkSimpleCta copy(LinkStyle style, String label, IconInterface icon, View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new UiModelLinkSimpleCta(style, label, icon, listener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiModelLinkSimpleCta)) {
            return false;
        }
        UiModelLinkSimpleCta uiModelLinkSimpleCta = (UiModelLinkSimpleCta) other;
        return this.style == uiModelLinkSimpleCta.style && Intrinsics.areEqual(this.label, uiModelLinkSimpleCta.label) && Intrinsics.areEqual(this.icon, uiModelLinkSimpleCta.icon) && Intrinsics.areEqual(this.listener, uiModelLinkSimpleCta.listener);
    }

    public int hashCode() {
        int hashCode = ((this.style.hashCode() * 31) + this.label.hashCode()) * 31;
        IconInterface iconInterface = this.icon;
        return ((hashCode + (iconInterface == null ? 0 : iconInterface.hashCode())) * 31) + this.listener.hashCode();
    }

    public String toString() {
        return "UiModelLinkSimpleCta(style=" + this.style + ", label=" + this.label + ", icon=" + this.icon + ", listener=" + this.listener + ")";
    }

    public UiModelLinkSimpleCta(LinkStyle style, String label, IconInterface iconInterface, View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.style = style;
        this.label = label;
        this.icon = iconInterface;
        this.listener = listener;
    }

    public /* synthetic */ UiModelLinkSimpleCta(LinkStyle linkStyle, String str, IconInterface iconInterface, View.OnClickListener onClickListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(linkStyle, str, (i & 4) != 0 ? null : iconInterface, onClickListener);
    }

    public final IconInterface getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final View.OnClickListener getListener() {
        return this.listener;
    }

    public final LinkStyle getStyle() {
        return this.style;
    }
}
