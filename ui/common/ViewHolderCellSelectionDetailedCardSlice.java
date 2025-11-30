package com.moneyfarm.ui.common;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.CellSelectionDetailedCardSlice;
import com.rudderstack.android.sdk.core.ReportManager;
import defpackage.TYPE_HEADER;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderCellSelectionDetailedCardSlice.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0017\u0018\u00002\u00020\u0001:\u0006\u0011\u0012\u0013\u0014\u0015\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JD\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "setItem", "", "item", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$Entry;", "first", "", "last", "showChevron", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "sensitiveValue", "sensitiveFooter", "CellEntry", "UniconsIconParams", "UniconsIconRounded", "Entry", "EntryWithValue", "EntryWithValueAndFooterValue", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class ViewHolderCellSelectionDetailedCardSlice extends RecyclerView.ViewHolder {
    public static final int $stable = 8;

    /* compiled from: ViewHolderCellSelectionDetailedCardSlice.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$CellEntry;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public interface CellEntry {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewHolderCellSelectionDetailedCardSlice(ViewGroup parent) {
        super(new CellSelectionDetailedCardSlice(r2, null, 0, 6, null));
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        TYPE_HEADER.setRecyclerViewLayoutParams(itemView);
    }

    /* compiled from: ViewHolderCellSelectionDetailedCardSlice.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016JL\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0005HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006&"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconParams;", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$CellEntry;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "iconSizeDp", "", "iconPaddingDp", "iconColorRes", "showBadge", "", "badgeCount", "<init>", "(Lcom/moneyfarm/ds/IconInterface;IIIZLjava/lang/Integer;)V", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getIconSizeDp", "()I", "getIconPaddingDp", "getIconColorRes", "getShowBadge", "()Z", "getBadgeCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/moneyfarm/ds/IconInterface;IIIZLjava/lang/Integer;)Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconParams;", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class UniconsIconParams implements CellEntry {
        public static final int $stable = 8;
        private final Integer badgeCount;
        private final IconInterface icon;
        private final int iconColorRes;
        private final int iconPaddingDp;
        private final int iconSizeDp;
        private final boolean showBadge;

        public static /* synthetic */ UniconsIconParams copy$default(UniconsIconParams uniconsIconParams, IconInterface iconInterface, int i, int i2, int i3, boolean z, Integer num, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                iconInterface = uniconsIconParams.icon;
            }
            if ((i4 & 2) != 0) {
                i = uniconsIconParams.iconSizeDp;
            }
            if ((i4 & 4) != 0) {
                i2 = uniconsIconParams.iconPaddingDp;
            }
            if ((i4 & 8) != 0) {
                i3 = uniconsIconParams.iconColorRes;
            }
            if ((i4 & 16) != 0) {
                z = uniconsIconParams.showBadge;
            }
            if ((i4 & 32) != 0) {
                num = uniconsIconParams.badgeCount;
            }
            boolean z2 = z;
            Integer num2 = num;
            return uniconsIconParams.copy(iconInterface, i, i2, i3, z2, num2);
        }

        /* renamed from: component1, reason: from getter */
        public final IconInterface getIcon() {
            return this.icon;
        }

        /* renamed from: component2, reason: from getter */
        public final int getIconSizeDp() {
            return this.iconSizeDp;
        }

        /* renamed from: component3, reason: from getter */
        public final int getIconPaddingDp() {
            return this.iconPaddingDp;
        }

        /* renamed from: component4, reason: from getter */
        public final int getIconColorRes() {
            return this.iconColorRes;
        }

        /* renamed from: component5, reason: from getter */
        public final boolean getShowBadge() {
            return this.showBadge;
        }

        /* renamed from: component6, reason: from getter */
        public final Integer getBadgeCount() {
            return this.badgeCount;
        }

        public final UniconsIconParams copy(IconInterface icon, int iconSizeDp, int iconPaddingDp, int iconColorRes, boolean showBadge, Integer badgeCount) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            return new UniconsIconParams(icon, iconSizeDp, iconPaddingDp, iconColorRes, showBadge, badgeCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UniconsIconParams)) {
                return false;
            }
            UniconsIconParams uniconsIconParams = (UniconsIconParams) other;
            return Intrinsics.areEqual(this.icon, uniconsIconParams.icon) && this.iconSizeDp == uniconsIconParams.iconSizeDp && this.iconPaddingDp == uniconsIconParams.iconPaddingDp && this.iconColorRes == uniconsIconParams.iconColorRes && this.showBadge == uniconsIconParams.showBadge && Intrinsics.areEqual(this.badgeCount, uniconsIconParams.badgeCount);
        }

        public int hashCode() {
            int hashCode = ((((((((this.icon.hashCode() * 31) + Integer.hashCode(this.iconSizeDp)) * 31) + Integer.hashCode(this.iconPaddingDp)) * 31) + Integer.hashCode(this.iconColorRes)) * 31) + Boolean.hashCode(this.showBadge)) * 31;
            Integer num = this.badgeCount;
            return hashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "UniconsIconParams(icon=" + this.icon + ", iconSizeDp=" + this.iconSizeDp + ", iconPaddingDp=" + this.iconPaddingDp + ", iconColorRes=" + this.iconColorRes + ", showBadge=" + this.showBadge + ", badgeCount=" + this.badgeCount + ")";
        }

        public UniconsIconParams(IconInterface icon, int i, int i2, int i3, boolean z, Integer num) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.icon = icon;
            this.iconSizeDp = i;
            this.iconPaddingDp = i2;
            this.iconColorRes = i3;
            this.showBadge = z;
            this.badgeCount = num;
        }

        public /* synthetic */ UniconsIconParams(IconInterface iconInterface, int i, int i2, int i3, boolean z, Integer num, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(iconInterface, i, (i4 & 4) != 0 ? 0 : i2, i3, (i4 & 16) != 0 ? false : z, (i4 & 32) != 0 ? null : num);
        }

        public final IconInterface getIcon() {
            return this.icon;
        }

        public final int getIconSizeDp() {
            return this.iconSizeDp;
        }

        public final int getIconPaddingDp() {
            return this.iconPaddingDp;
        }

        public final int getIconColorRes() {
            return this.iconColorRes;
        }

        public final boolean getShowBadge() {
            return this.showBadge;
        }

        public final Integer getBadgeCount() {
            return this.badgeCount;
        }
    }

    /* compiled from: ViewHolderCellSelectionDetailedCardSlice.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconRounded;", "", "icon", "Lcom/moneyfarm/ds/IconInterface;", "layoutGravity", "", "<init>", "(Lcom/moneyfarm/ds/IconInterface;Ljava/lang/Integer;)V", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getLayoutGravity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Lcom/moneyfarm/ds/IconInterface;Ljava/lang/Integer;)Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconRounded;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class UniconsIconRounded {
        public static final int $stable = 8;
        private final IconInterface icon;
        private final Integer layoutGravity;

        public static /* synthetic */ UniconsIconRounded copy$default(UniconsIconRounded uniconsIconRounded, IconInterface iconInterface, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                iconInterface = uniconsIconRounded.icon;
            }
            if ((i & 2) != 0) {
                num = uniconsIconRounded.layoutGravity;
            }
            return uniconsIconRounded.copy(iconInterface, num);
        }

        /* renamed from: component1, reason: from getter */
        public final IconInterface getIcon() {
            return this.icon;
        }

        /* renamed from: component2, reason: from getter */
        public final Integer getLayoutGravity() {
            return this.layoutGravity;
        }

        public final UniconsIconRounded copy(IconInterface icon, Integer layoutGravity) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            return new UniconsIconRounded(icon, layoutGravity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UniconsIconRounded)) {
                return false;
            }
            UniconsIconRounded uniconsIconRounded = (UniconsIconRounded) other;
            return Intrinsics.areEqual(this.icon, uniconsIconRounded.icon) && Intrinsics.areEqual(this.layoutGravity, uniconsIconRounded.layoutGravity);
        }

        public int hashCode() {
            int hashCode = this.icon.hashCode() * 31;
            Integer num = this.layoutGravity;
            return hashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "UniconsIconRounded(icon=" + this.icon + ", layoutGravity=" + this.layoutGravity + ")";
        }

        public UniconsIconRounded(IconInterface icon, Integer num) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.icon = icon;
            this.layoutGravity = num;
        }

        public /* synthetic */ UniconsIconRounded(IconInterface iconInterface, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(iconInterface, (i & 2) != 0 ? null : num);
        }

        public final IconInterface getIcon() {
            return this.icon;
        }

        public final Integer getLayoutGravity() {
            return this.layoutGravity;
        }
    }

    /* compiled from: ViewHolderCellSelectionDetailedCardSlice.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0017\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$Entry;", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$CellEntry;", "title", "", "subtitle", "iconRes", "", "iconColorFilter", "hasDetails", "", "uniconsIcon", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconParams;", "uniconsIconRounded", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconRounded;", "callback", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/Integer;ZLcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconParams;Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconRounded;Landroid/view/View$OnClickListener;)V", "getTitle", "()Ljava/lang/CharSequence;", "getSubtitle", "getIconRes", "()I", "getIconColorFilter", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHasDetails", "()Z", "getUniconsIcon", "()Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconParams;", "getUniconsIconRounded", "()Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconRounded;", "getCallback", "()Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static class Entry implements CellEntry {
        public static final int $stable = 8;
        private final View.OnClickListener callback;
        private final boolean hasDetails;
        private final Integer iconColorFilter;
        private final int iconRes;
        private final CharSequence subtitle;
        private final CharSequence title;
        private final UniconsIconParams uniconsIcon;
        private final UniconsIconRounded uniconsIconRounded;

        public Entry(CharSequence charSequence, CharSequence charSequence2, int i, Integer num, boolean z, UniconsIconParams uniconsIconParams, UniconsIconRounded uniconsIconRounded, View.OnClickListener onClickListener) {
            this.title = charSequence;
            this.subtitle = charSequence2;
            this.iconRes = i;
            this.iconColorFilter = num;
            this.hasDetails = z;
            this.uniconsIcon = uniconsIconParams;
            this.uniconsIconRounded = uniconsIconRounded;
            this.callback = onClickListener;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ Entry(CharSequence charSequence, CharSequence charSequence2, int i, Integer num, boolean z, UniconsIconParams uniconsIconParams, UniconsIconRounded uniconsIconRounded, View.OnClickListener onClickListener, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(charSequence, charSequence2, i, num, z, uniconsIconParams, r9, r10);
            View.OnClickListener onClickListener2;
            UniconsIconRounded uniconsIconRounded2;
            charSequence = (i2 & 1) != 0 ? null : charSequence;
            charSequence2 = (i2 & 2) != 0 ? null : charSequence2;
            num = (i2 & 8) != 0 ? null : num;
            z = (i2 & 16) != 0 ? true : z;
            uniconsIconParams = (i2 & 32) != 0 ? null : uniconsIconParams;
            if ((i2 & 64) != 0) {
                onClickListener2 = onClickListener;
                uniconsIconRounded2 = null;
            } else {
                onClickListener2 = onClickListener;
                uniconsIconRounded2 = uniconsIconRounded;
            }
        }

        public final CharSequence getTitle() {
            return this.title;
        }

        public final CharSequence getSubtitle() {
            return this.subtitle;
        }

        public final int getIconRes() {
            return this.iconRes;
        }

        public final Integer getIconColorFilter() {
            return this.iconColorFilter;
        }

        public final boolean getHasDetails() {
            return this.hasDetails;
        }

        public final UniconsIconParams getUniconsIcon() {
            return this.uniconsIcon;
        }

        public final UniconsIconRounded getUniconsIconRounded() {
            return this.uniconsIconRounded;
        }

        public final View.OnClickListener getCallback() {
            return this.callback;
        }
    }

    /* compiled from: ViewHolderCellSelectionDetailedCardSlice.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001e\u0010\u001cR\u001a\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001f\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0018\"\u0004\b!\u0010\u001a¨\u0006\""}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$EntryWithValue;", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$Entry;", "title", "", "subtitle", "iconRes", "", "iconColorFilter", "hasDetails", "", "valueText", "textStyleRes", "valueTextColorRes", "valueTextBgRes", "ctaLabel", "uniconsIcon", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconParams;", "uniconsIconRounded", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconRounded;", "callback", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/Integer;ZLjava/lang/CharSequence;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconParams;Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconRounded;Landroid/view/View$OnClickListener;)V", "getValueText", "()Ljava/lang/CharSequence;", "setValueText", "(Ljava/lang/CharSequence;)V", "getTextStyleRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getValueTextColorRes", "getValueTextBgRes", "getCtaLabel", "setCtaLabel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class EntryWithValue extends Entry {
        public static final int $stable = 8;
        private CharSequence ctaLabel;
        private final Integer textStyleRes;
        private CharSequence valueText;
        private final Integer valueTextBgRes;
        private final Integer valueTextColorRes;

        public /* synthetic */ EntryWithValue(CharSequence charSequence, CharSequence charSequence2, int i, Integer num, boolean z, CharSequence charSequence3, Integer num2, Integer num3, Integer num4, CharSequence charSequence4, UniconsIconParams uniconsIconParams, UniconsIconRounded uniconsIconRounded, View.OnClickListener onClickListener, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : charSequence, (i2 & 2) != 0 ? null : charSequence2, i, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? true : z, (i2 & 32) != 0 ? null : charSequence3, (i2 & 64) != 0 ? null : num2, (i2 & 128) != 0 ? null : num3, (i2 & 256) != 0 ? null : num4, (i2 & 512) != 0 ? null : charSequence4, (i2 & 1024) != 0 ? null : uniconsIconParams, (i2 & 2048) != 0 ? null : uniconsIconRounded, onClickListener);
        }

        public final CharSequence getValueText() {
            return this.valueText;
        }

        public final void setValueText(CharSequence charSequence) {
            this.valueText = charSequence;
        }

        public final Integer getTextStyleRes() {
            return this.textStyleRes;
        }

        public final Integer getValueTextColorRes() {
            return this.valueTextColorRes;
        }

        public final Integer getValueTextBgRes() {
            return this.valueTextBgRes;
        }

        public final CharSequence getCtaLabel() {
            return this.ctaLabel;
        }

        public final void setCtaLabel(CharSequence charSequence) {
            this.ctaLabel = charSequence;
        }

        public EntryWithValue(CharSequence charSequence, CharSequence charSequence2, int i, Integer num, boolean z, CharSequence charSequence3, Integer num2, Integer num3, Integer num4, CharSequence charSequence4, UniconsIconParams uniconsIconParams, UniconsIconRounded uniconsIconRounded, View.OnClickListener onClickListener) {
            super(charSequence, charSequence2, i, num, z, uniconsIconParams, uniconsIconRounded, onClickListener);
            this.valueText = charSequence3;
            this.textStyleRes = num2;
            this.valueTextColorRes = num3;
            this.valueTextBgRes = num4;
            this.ctaLabel = charSequence4;
        }
    }

    /* compiled from: ViewHolderCellSelectionDetailedCardSlice.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001Bñ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u001a\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b%\u0010#R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b&\u0010#R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b)\u0010#R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b*\u0010#R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b+\u0010#R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b.\u0010#\"\u0004\b/\u00100R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b1\u0010#\"\u0004\b2\u00100R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b3\u0010#\"\u0004\b4\u00100¨\u00065"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$EntryWithValueAndFooterValue;", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$Entry;", "title", "", "subtitle", "iconRes", "", "iconColorFilter", "hasDetails", "", "valueText", "textStyleRes", "valueTextColorRes", "valueTextBgRes", "footerValueText", "footerTextStyleRes", "footerValueTextColorRes", "footerValueTextBgRes", "ctaLabel", "innerTopMargin", "innerBottomMargin", "maxLineTitleLabel", "uniconsIcon", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconParams;", "uniconsIconRounded", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconRounded;", "callback", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/Integer;ZLjava/lang/CharSequence;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconParams;Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconRounded;Landroid/view/View$OnClickListener;)V", "getValueText", "()Ljava/lang/CharSequence;", "setValueText", "(Ljava/lang/CharSequence;)V", "getTextStyleRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getValueTextColorRes", "getValueTextBgRes", "getFooterValueText", "setFooterValueText", "getFooterTextStyleRes", "getFooterValueTextColorRes", "getFooterValueTextBgRes", "getCtaLabel", "setCtaLabel", "getInnerTopMargin", "setInnerTopMargin", "(Ljava/lang/Integer;)V", "getInnerBottomMargin", "setInnerBottomMargin", "getMaxLineTitleLabel", "setMaxLineTitleLabel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class EntryWithValueAndFooterValue extends Entry {
        public static final int $stable = 8;
        private CharSequence ctaLabel;
        private final Integer footerTextStyleRes;
        private CharSequence footerValueText;
        private final Integer footerValueTextBgRes;
        private final Integer footerValueTextColorRes;
        private Integer innerBottomMargin;
        private Integer innerTopMargin;
        private Integer maxLineTitleLabel;
        private final Integer textStyleRes;
        private CharSequence valueText;
        private final Integer valueTextBgRes;
        private final Integer valueTextColorRes;

        public /* synthetic */ EntryWithValueAndFooterValue(CharSequence charSequence, CharSequence charSequence2, int i, Integer num, boolean z, CharSequence charSequence3, Integer num2, Integer num3, Integer num4, CharSequence charSequence4, Integer num5, Integer num6, Integer num7, CharSequence charSequence5, Integer num8, Integer num9, Integer num10, UniconsIconParams uniconsIconParams, UniconsIconRounded uniconsIconRounded, View.OnClickListener onClickListener, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : charSequence, (i2 & 2) != 0 ? null : charSequence2, i, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? true : z, (i2 & 32) != 0 ? null : charSequence3, (i2 & 64) != 0 ? null : num2, (i2 & 128) != 0 ? null : num3, (i2 & 256) != 0 ? null : num4, (i2 & 512) != 0 ? null : charSequence4, (i2 & 1024) != 0 ? null : num5, (i2 & 2048) != 0 ? null : num6, (i2 & 4096) != 0 ? null : num7, (i2 & 8192) != 0 ? null : charSequence5, (i2 & 16384) != 0 ? null : num8, (32768 & i2) != 0 ? null : num9, (65536 & i2) != 0 ? null : num10, (131072 & i2) != 0 ? null : uniconsIconParams, (i2 & 262144) != 0 ? null : uniconsIconRounded, onClickListener);
        }

        public final CharSequence getValueText() {
            return this.valueText;
        }

        public final void setValueText(CharSequence charSequence) {
            this.valueText = charSequence;
        }

        public final Integer getTextStyleRes() {
            return this.textStyleRes;
        }

        public final Integer getValueTextColorRes() {
            return this.valueTextColorRes;
        }

        public final Integer getValueTextBgRes() {
            return this.valueTextBgRes;
        }

        public final CharSequence getFooterValueText() {
            return this.footerValueText;
        }

        public final void setFooterValueText(CharSequence charSequence) {
            this.footerValueText = charSequence;
        }

        public final Integer getFooterTextStyleRes() {
            return this.footerTextStyleRes;
        }

        public final Integer getFooterValueTextColorRes() {
            return this.footerValueTextColorRes;
        }

        public final Integer getFooterValueTextBgRes() {
            return this.footerValueTextBgRes;
        }

        public final CharSequence getCtaLabel() {
            return this.ctaLabel;
        }

        public final void setCtaLabel(CharSequence charSequence) {
            this.ctaLabel = charSequence;
        }

        public final Integer getInnerTopMargin() {
            return this.innerTopMargin;
        }

        public final void setInnerTopMargin(Integer num) {
            this.innerTopMargin = num;
        }

        public final Integer getInnerBottomMargin() {
            return this.innerBottomMargin;
        }

        public final void setInnerBottomMargin(Integer num) {
            this.innerBottomMargin = num;
        }

        public final Integer getMaxLineTitleLabel() {
            return this.maxLineTitleLabel;
        }

        public final void setMaxLineTitleLabel(Integer num) {
            this.maxLineTitleLabel = num;
        }

        public EntryWithValueAndFooterValue(CharSequence charSequence, CharSequence charSequence2, int i, Integer num, boolean z, CharSequence charSequence3, Integer num2, Integer num3, Integer num4, CharSequence charSequence4, Integer num5, Integer num6, Integer num7, CharSequence charSequence5, Integer num8, Integer num9, Integer num10, UniconsIconParams uniconsIconParams, UniconsIconRounded uniconsIconRounded, View.OnClickListener onClickListener) {
            super(charSequence, charSequence2, i, num, z, uniconsIconParams, uniconsIconRounded, onClickListener);
            this.valueText = charSequence3;
            this.textStyleRes = num2;
            this.valueTextColorRes = num3;
            this.valueTextBgRes = num4;
            this.footerValueText = charSequence4;
            this.footerTextStyleRes = num5;
            this.footerValueTextColorRes = num6;
            this.footerValueTextBgRes = num7;
            this.ctaLabel = charSequence5;
            this.innerTopMargin = num8;
            this.innerBottomMargin = num9;
            this.maxLineTitleLabel = num10;
        }
    }

    public static /* synthetic */ void setItem$default(ViewHolderCellSelectionDetailedCardSlice viewHolderCellSelectionDetailedCardSlice, Entry entry, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, Object obj) {
        boolean z7;
        ViewHolderCellSelectionDetailedCardSlice viewHolderCellSelectionDetailedCardSlice2;
        Entry entry2;
        boolean z8;
        boolean z9;
        boolean z10;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setItem");
        }
        if ((i & 16) != 0) {
            z4 = true;
        }
        boolean z11 = z4;
        boolean z12 = (i & 32) != 0 ? false : z5;
        if ((i & 64) != 0) {
            z7 = false;
            entry2 = entry;
            z8 = z;
            z9 = z2;
            z10 = z3;
            viewHolderCellSelectionDetailedCardSlice2 = viewHolderCellSelectionDetailedCardSlice;
        } else {
            z7 = z6;
            viewHolderCellSelectionDetailedCardSlice2 = viewHolderCellSelectionDetailedCardSlice;
            entry2 = entry;
            z8 = z;
            z9 = z2;
            z10 = z3;
        }
        viewHolderCellSelectionDetailedCardSlice2.setItem(entry2, z8, z9, z10, z11, z12, z7);
    }

    public final void setItem(Entry item, boolean first, boolean last, boolean showChevron, boolean enabled, boolean sensitiveValue, boolean sensitiveFooter) {
        CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.CellSelectionDetailedCardSlice");
        CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice2 = (CellSelectionDetailedCardSlice) view;
        cellSelectionDetailedCardSlice2.setText(item.getTitle());
        cellSelectionDetailedCardSlice2.setFooter(item.getSubtitle(), sensitiveFooter);
        CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice3 = cellSelectionDetailedCardSlice2;
        CellSelectionDetailed.setIcon$default(cellSelectionDetailedCardSlice3, item.getIconRes(), null, 2, null);
        UniconsIconParams uniconsIcon = item.getUniconsIcon();
        if (uniconsIcon != null) {
            if (uniconsIcon.getShowBadge()) {
                cellSelectionDetailedCardSlice2.setUniconsIconWithBadge(uniconsIcon.getIcon(), uniconsIcon.getIconSizeDp(), uniconsIcon.getIconPaddingDp(), uniconsIcon.getIconColorRes(), true, uniconsIcon.getBadgeCount());
            } else {
                cellSelectionDetailedCardSlice2.setUniconsIcon(uniconsIcon.getIcon(), uniconsIcon.getIconSizeDp(), uniconsIcon.getIconPaddingDp(), uniconsIcon.getIconColorRes());
            }
        }
        UniconsIconRounded uniconsIconRounded = item.getUniconsIconRounded();
        if (uniconsIconRounded != null) {
            CellSelectionDetailed.setUniconsIconWithRoundBG$default(cellSelectionDetailedCardSlice3, uniconsIconRounded.getIcon(), 0, 0, 0, 0, uniconsIconRounded.getLayoutGravity(), 30, null);
        }
        this.itemView.setOnClickListener(item.getCallback());
        if (item instanceof EntryWithValue) {
            EntryWithValue entryWithValue = (EntryWithValue) item;
            cellSelectionDetailedCardSlice2.setValueLabel(entryWithValue.getValueText(), entryWithValue.getTextStyleRes(), entryWithValue.getValueTextColorRes(), entryWithValue.getValueTextBgRes(), sensitiveValue);
            CellSelectionDetailedCardSlice.setCta$default(cellSelectionDetailedCardSlice2, entryWithValue.getCtaLabel(), null, 2, null);
        } else if (item instanceof EntryWithValueAndFooterValue) {
            EntryWithValueAndFooterValue entryWithValueAndFooterValue = (EntryWithValueAndFooterValue) item;
            cellSelectionDetailedCardSlice2.setValueLabel(entryWithValueAndFooterValue.getValueText(), entryWithValueAndFooterValue.getTextStyleRes(), entryWithValueAndFooterValue.getValueTextColorRes(), entryWithValueAndFooterValue.getValueTextBgRes(), sensitiveValue);
            CellSelectionDetailedCardSlice.setCta$default(cellSelectionDetailedCardSlice2, entryWithValueAndFooterValue.getCtaLabel(), null, 2, null);
            cellSelectionDetailedCardSlice2.setFooterLabel(entryWithValueAndFooterValue.getFooterValueText(), entryWithValueAndFooterValue.getFooterTextStyleRes(), entryWithValueAndFooterValue.getFooterValueTextColorRes(), entryWithValueAndFooterValue.getFooterValueTextBgRes());
            Integer innerTopMargin = entryWithValueAndFooterValue.getInnerTopMargin();
            if (innerTopMargin != null) {
                Integer valueOf = Integer.valueOf(innerTopMargin.intValue());
                cellSelectionDetailedCardSlice = cellSelectionDetailedCardSlice3;
                CellSelectionDetailed.setupInnerMargins$default(cellSelectionDetailedCardSlice, null, valueOf, null, null, 13, null);
            } else {
                cellSelectionDetailedCardSlice = cellSelectionDetailedCardSlice3;
            }
            Integer innerBottomMargin = entryWithValueAndFooterValue.getInnerBottomMargin();
            if (innerBottomMargin != null) {
                CellSelectionDetailed.setupInnerMargins$default(cellSelectionDetailedCardSlice, null, null, null, Integer.valueOf(innerBottomMargin.intValue()), 7, null);
            }
            Integer maxLineTitleLabel = entryWithValueAndFooterValue.getMaxLineTitleLabel();
            if (maxLineTitleLabel != null) {
                cellSelectionDetailedCardSlice2.setTextMaxLines(maxLineTitleLabel.intValue());
            }
        } else {
            CellSelectionDetailedCardSlice.setValueLabel$default(cellSelectionDetailedCardSlice2, null, null, null, null, false, 30, null);
            CellSelectionDetailedCardSlice.setCta$default(cellSelectionDetailedCardSlice2, null, null, 2, null);
        }
        cellSelectionDetailedCardSlice2.enabled(enabled);
        Integer iconColorFilter = item.getIconColorFilter();
        if (iconColorFilter != null) {
            int intValue = iconColorFilter.intValue();
            ImageView iconView = cellSelectionDetailedCardSlice2.getIconView();
            Context context = cellSelectionDetailedCardSlice2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iconView.setColorFilter(DSExtensionsKt.tokenToColor(context, intValue));
        }
        if (showChevron) {
            cellSelectionDetailedCardSlice2.showChevron();
        }
        cellSelectionDetailedCardSlice2.setupSlice(first, last, false);
        cellSelectionDetailedCardSlice2.setClickable(item.getCallback() != null);
    }
}
