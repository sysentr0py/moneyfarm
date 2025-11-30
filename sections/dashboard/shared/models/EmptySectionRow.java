package com.moneyfarm.sections.dashboard.shared.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EmptySectionRow.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001fB!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\fJ0\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/EmptySectionRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "icon", "Lcom/moneyfarm/sections/dashboard/shared/models/EmptySectionRow$RoundedIcon;", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "textKey", "<init>", "(Lcom/moneyfarm/sections/dashboard/shared/models/EmptySectionRow$RoundedIcon;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getIcon", "()Lcom/moneyfarm/sections/dashboard/shared/models/EmptySectionRow$RoundedIcon;", "getTitleKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getTextKey-JxLJQgU", "component1", "component2", "component2-JxLJQgU", "component3", "component3-JxLJQgU", "copy", "copy-4p-KVLw", "(Lcom/moneyfarm/sections/dashboard/shared/models/EmptySectionRow$RoundedIcon;Ljava/lang/String;Ljava/lang/String;)Lcom/moneyfarm/sections/dashboard/shared/models/EmptySectionRow;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "RoundedIcon", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class EmptySectionRow extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final RoundedIcon icon;
    private final String textKey;
    private final String titleKey;

    public /* synthetic */ EmptySectionRow(RoundedIcon roundedIcon, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(roundedIcon, str, str2);
    }

    /* renamed from: copy-4p-KVLw$default, reason: not valid java name */
    public static /* synthetic */ EmptySectionRow m18588copy4pKVLw$default(EmptySectionRow emptySectionRow, RoundedIcon roundedIcon, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            roundedIcon = emptySectionRow.icon;
        }
        if ((i & 2) != 0) {
            str = emptySectionRow.titleKey;
        }
        if ((i & 4) != 0) {
            str2 = emptySectionRow.textKey;
        }
        return emptySectionRow.m18591copy4pKVLw(roundedIcon, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final RoundedIcon getIcon() {
        return this.icon;
    }

    /* renamed from: component2-JxLJQgU, reason: not valid java name and from getter */
    public final String getTitleKey() {
        return this.titleKey;
    }

    /* renamed from: component3-JxLJQgU, reason: not valid java name and from getter */
    public final String getTextKey() {
        return this.textKey;
    }

    /* renamed from: copy-4p-KVLw, reason: not valid java name */
    public final EmptySectionRow m18591copy4pKVLw(RoundedIcon icon, String titleKey, String textKey) {
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(textKey, "textKey");
        return new EmptySectionRow(icon, titleKey, textKey, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmptySectionRow)) {
            return false;
        }
        EmptySectionRow emptySectionRow = (EmptySectionRow) other;
        return Intrinsics.areEqual(this.icon, emptySectionRow.icon) && MfSSmithersKey.m12706equalsimpl0(this.titleKey, emptySectionRow.titleKey) && MfSSmithersKey.m12706equalsimpl0(this.textKey, emptySectionRow.textKey);
    }

    public int hashCode() {
        RoundedIcon roundedIcon = this.icon;
        return ((((roundedIcon == null ? 0 : roundedIcon.hashCode()) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.titleKey)) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.textKey);
    }

    public String toString() {
        return "EmptySectionRow(icon=" + this.icon + ", titleKey=" + MfSSmithersKey.m12708toStringimpl(this.titleKey) + ", textKey=" + MfSSmithersKey.m12708toStringimpl(this.textKey) + ")";
    }

    public final RoundedIcon getIcon() {
        return this.icon;
    }

    /* renamed from: getTextKey-JxLJQgU, reason: not valid java name */
    public final String m18592getTextKeyJxLJQgU() {
        return this.textKey;
    }

    /* renamed from: getTitleKey-JxLJQgU, reason: not valid java name */
    public final String m18593getTitleKeyJxLJQgU() {
        return this.titleKey;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private EmptySectionRow(RoundedIcon roundedIcon, String titleKey, String textKey) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(textKey, "textKey");
        this.icon = roundedIcon;
        this.titleKey = titleKey;
        this.textKey = textKey;
    }

    /* compiled from: EmptySectionRow.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/EmptySectionRow$RoundedIcon;", "", "icon", "Lcom/moneyfarm/ds/IconInterface;", "iconColorRes", "", "bgColorRes", "<init>", "(Lcom/moneyfarm/ds/IconInterface;II)V", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getIconColorRes", "()I", "getBgColorRes", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class RoundedIcon {
        public static final int $stable = 8;
        private final int bgColorRes;
        private final IconInterface icon;
        private final int iconColorRes;

        public static /* synthetic */ RoundedIcon copy$default(RoundedIcon roundedIcon, IconInterface iconInterface, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                iconInterface = roundedIcon.icon;
            }
            if ((i3 & 2) != 0) {
                i = roundedIcon.iconColorRes;
            }
            if ((i3 & 4) != 0) {
                i2 = roundedIcon.bgColorRes;
            }
            return roundedIcon.copy(iconInterface, i, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final IconInterface getIcon() {
            return this.icon;
        }

        /* renamed from: component2, reason: from getter */
        public final int getIconColorRes() {
            return this.iconColorRes;
        }

        /* renamed from: component3, reason: from getter */
        public final int getBgColorRes() {
            return this.bgColorRes;
        }

        public final RoundedIcon copy(IconInterface icon, int iconColorRes, int bgColorRes) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            return new RoundedIcon(icon, iconColorRes, bgColorRes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RoundedIcon)) {
                return false;
            }
            RoundedIcon roundedIcon = (RoundedIcon) other;
            return Intrinsics.areEqual(this.icon, roundedIcon.icon) && this.iconColorRes == roundedIcon.iconColorRes && this.bgColorRes == roundedIcon.bgColorRes;
        }

        public int hashCode() {
            return (((this.icon.hashCode() * 31) + Integer.hashCode(this.iconColorRes)) * 31) + Integer.hashCode(this.bgColorRes);
        }

        public String toString() {
            return "RoundedIcon(icon=" + this.icon + ", iconColorRes=" + this.iconColorRes + ", bgColorRes=" + this.bgColorRes + ")";
        }

        public RoundedIcon(IconInterface icon, int i, int i2) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.icon = icon;
            this.iconColorRes = i;
            this.bgColorRes = i2;
        }

        public final int getBgColorRes() {
            return this.bgColorRes;
        }

        public final IconInterface getIcon() {
            return this.icon;
        }

        public final int getIconColorRes() {
            return this.iconColorRes;
        }
    }
}
