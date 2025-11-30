package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moneyfarm.databinding.UiComponentFeatureItemBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.models.LinkStyle;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeatureList.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012H\u0002R\u000e\u0010\n\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/ui/FeatureList;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bgSizeDp", "iconSizeDp", "bgColorRes", "iconColorRes", "setItems", "", "items", "", "Lcom/moneyfarm/ui/FeatureList$Item;", "inflateItem", "Lcom/moneyfarm/databinding/UiComponentFeatureItemBinding;", "inflater", "Landroid/view/LayoutInflater;", "item", "Item", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class FeatureList extends LinearLayout {
    public static final int $stable = 8;
    private final int bgColorRes;
    private final int bgSizeDp;
    private final int iconColorRes;
    private final int iconSizeDp;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeatureList(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeatureList(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureList(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.bgSizeDp = 32;
        this.iconSizeDp = 18;
        this.bgColorRes = R.color.InterfaceFeedbackTipLightest;
        this.iconColorRes = R.color.InterfaceFeedbackTipStrong;
        setOrientation(1);
        setClipToOutline(true);
        setDividerDrawable(AppCompatResources.getDrawable(context, R.drawable.divider_transparent_8dp));
        setShowDividers(2);
        setBackground(AppCompatResources.getDrawable(context, com.moneyfarm.R.drawable.card_slice_single));
        setForeground(AppCompatResources.getDrawable(context, com.moneyfarm.R.drawable.card_foreground_border));
    }

    public /* synthetic */ FeatureList(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setItems(List<Item> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        removeAllViews();
        LayoutInflater from = LayoutInflater.from(getContext());
        for (Item item : items) {
            Intrinsics.checkNotNull(from);
            addView(inflateItem(from, item).getRoot());
        }
    }

    private final UiComponentFeatureItemBinding inflateItem(LayoutInflater inflater, Item item) {
        boolean z;
        UiComponentFeatureItemBinding inflate = UiComponentFeatureItemBinding.inflate(inflater, this, false);
        inflate.title.setText(item.getTitle());
        inflate.description.setText(item.getDescription());
        LinkSimple linkSimple = inflate.link;
        Intrinsics.checkNotNull(linkSimple);
        LinkSimple linkSimple2 = linkSimple;
        Item.LinkModel link = item.getLink();
        if (link != null) {
            linkSimple.setStyle(LinkStyle.Small);
            linkSimple.setText(link.getLabel());
            linkSimple.setOnClickListener(link.getListener());
            z = true;
        } else {
            z = false;
        }
        linkSimple2.setVisibility(z ? 0 : 8);
        ImageView imageView = inflate.icon;
        if (item.getIcon() != null) {
            Intrinsics.checkNotNull(imageView);
            isNotAttached.setUniconsIconWithRoundBGAndHideIfEmpty(imageView, item.getIcon(), this.iconSizeDp, this.bgSizeDp, this.iconColorRes, this.bgColorRes);
        } else if (item.getIconRes() != null) {
            Intrinsics.checkNotNull(imageView);
            Integer iconRes = item.getIconRes();
            isNotAttached.setImageResourceWithRoundBGAndHideIfEmpty(imageView, iconRes.intValue(), this.iconSizeDp, this.bgSizeDp, this.iconColorRes, this.bgColorRes);
        } else {
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(8);
        }
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    /* compiled from: FeatureList.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001#B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015JF\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\nHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/moneyfarm/ui/FeatureList$Item;", "", "title", "", "description", "link", "Lcom/moneyfarm/ui/FeatureList$Item$LinkModel;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "iconRes", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ui/FeatureList$Item$LinkModel;Lcom/moneyfarm/ds/IconInterface;Ljava/lang/Integer;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getLink", "()Lcom/moneyfarm/ui/FeatureList$Item$LinkModel;", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getIconRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ui/FeatureList$Item$LinkModel;Lcom/moneyfarm/ds/IconInterface;Ljava/lang/Integer;)Lcom/moneyfarm/ui/FeatureList$Item;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "LinkModel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Item {
        public static final int $stable = 8;
        private final String description;
        private final IconInterface icon;
        private final Integer iconRes;
        private final LinkModel link;
        private final String title;

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, LinkModel linkModel, IconInterface iconInterface, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                str = item.title;
            }
            if ((i & 2) != 0) {
                str2 = item.description;
            }
            if ((i & 4) != 0) {
                linkModel = item.link;
            }
            if ((i & 8) != 0) {
                iconInterface = item.icon;
            }
            if ((i & 16) != 0) {
                num = item.iconRes;
            }
            Integer num2 = num;
            LinkModel linkModel2 = linkModel;
            return item.copy(str, str2, linkModel2, iconInterface, num2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: component3, reason: from getter */
        public final LinkModel getLink() {
            return this.link;
        }

        /* renamed from: component4, reason: from getter */
        public final IconInterface getIcon() {
            return this.icon;
        }

        /* renamed from: component5, reason: from getter */
        public final Integer getIconRes() {
            return this.iconRes;
        }

        public final Item copy(String title, String description, LinkModel link, IconInterface icon, Integer iconRes) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            return new Item(title, description, link, icon, iconRes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.title, item.title) && Intrinsics.areEqual(this.description, item.description) && Intrinsics.areEqual(this.link, item.link) && Intrinsics.areEqual(this.icon, item.icon) && Intrinsics.areEqual(this.iconRes, item.iconRes);
        }

        public int hashCode() {
            int hashCode = ((this.title.hashCode() * 31) + this.description.hashCode()) * 31;
            LinkModel linkModel = this.link;
            int hashCode2 = (hashCode + (linkModel == null ? 0 : linkModel.hashCode())) * 31;
            IconInterface iconInterface = this.icon;
            int hashCode3 = (hashCode2 + (iconInterface == null ? 0 : iconInterface.hashCode())) * 31;
            Integer num = this.iconRes;
            return hashCode3 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "Item(title=" + this.title + ", description=" + this.description + ", link=" + this.link + ", icon=" + this.icon + ", iconRes=" + this.iconRes + ")";
        }

        /* compiled from: FeatureList.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ui/FeatureList$Item$LinkModel;", "", "label", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "getLabel", "()Ljava/lang/String;", "getListener", "()Landroid/view/View$OnClickListener;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class LinkModel {
            public static final int $stable = 8;
            private final String label;
            private final View.OnClickListener listener;

            public static /* synthetic */ LinkModel copy$default(LinkModel linkModel, String str, View.OnClickListener onClickListener, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = linkModel.label;
                }
                if ((i & 2) != 0) {
                    onClickListener = linkModel.listener;
                }
                return linkModel.copy(str, onClickListener);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* renamed from: component2, reason: from getter */
            public final View.OnClickListener getListener() {
                return this.listener;
            }

            public final LinkModel copy(String label, View.OnClickListener listener) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(listener, "listener");
                return new LinkModel(label, listener);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LinkModel)) {
                    return false;
                }
                LinkModel linkModel = (LinkModel) other;
                return Intrinsics.areEqual(this.label, linkModel.label) && Intrinsics.areEqual(this.listener, linkModel.listener);
            }

            public int hashCode() {
                return (this.label.hashCode() * 31) + this.listener.hashCode();
            }

            public String toString() {
                return "LinkModel(label=" + this.label + ", listener=" + this.listener + ")";
            }

            public LinkModel(String label, View.OnClickListener listener) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.label = label;
                this.listener = listener;
            }

            public final String getLabel() {
                return this.label;
            }

            public final View.OnClickListener getListener() {
                return this.listener;
            }
        }

        public Item(String title, String description, LinkModel linkModel, IconInterface iconInterface, Integer num) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            this.title = title;
            this.description = description;
            this.link = linkModel;
            this.icon = iconInterface;
            this.iconRes = num;
        }

        public /* synthetic */ Item(String str, String str2, LinkModel linkModel, IconInterface iconInterface, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : linkModel, (i & 8) != 0 ? null : iconInterface, (i & 16) != 0 ? null : num);
        }

        public final String getDescription() {
            return this.description;
        }

        public final IconInterface getIcon() {
            return this.icon;
        }

        public final Integer getIconRes() {
            return this.iconRes;
        }

        public final LinkModel getLink() {
            return this.link;
        }

        public final String getTitle() {
            return this.title;
        }
    }
}
