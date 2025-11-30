package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.data.repositories.ForeignTaxFormRepositoryImpl;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.models.LinkStyle;
import io.sentry.Session;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AttachmentsList.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJL\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r26\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u000b0\u0010¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/ui/AttachmentsList;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "setItems", "", "items", "", "Lcom/moneyfarm/ui/AttachmentsList$Item;", "onDownloadItem", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "url", "fileName", "Item", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class AttachmentsList extends LinearLayout {
    public static final int $stable = 8;

    /* compiled from: AttachmentsList.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Item.Type.values().length];
            try {
                iArr[Item.Type.DownloadPdf.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Item.Type.BrowserLink.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AttachmentsList(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AttachmentsList(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AttachmentsList(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        setDividerDrawable(ContextCompat.getDrawable(context, R.drawable.divider_transparent_16dp));
        setShowDividers(2);
    }

    public /* synthetic */ AttachmentsList(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setItems(List<Item> items, final Function2<? super String, ? super String, Unit> onDownloadItem) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onDownloadItem, "onDownloadItem");
        for (final Item item : items) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final LinkSimple linkSimple = new LinkSimple(context);
            linkSimple.setStyle(LinkStyle.Small);
            linkSimple.setText(item.getLabel());
            LinkSimple linkSimple2 = linkSimple;
            addView(linkSimple2);
            ViewGroup.LayoutParams layoutParams = linkSimple2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -2;
                linkSimple2.setLayoutParams(layoutParams);
                int i = WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()];
                if (i == 1) {
                    LinkSimple.setIcon$default(linkSimple, null, HugeIcons.INSTANCE.getIcon("download-square-02"), 16, 0, 9, null);
                    linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.AttachmentsList$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            AttachmentsList.setItems$lambda$4$lambda$3$lambda$1(Function2.this, item, view);
                        }
                    });
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    LinkSimple.setIcon$default(linkSimple, null, HugeIcons.INSTANCE.getIcon("link-square-02"), 16, 0, 9, null);
                    linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.AttachmentsList$$ExternalSyntheticLambda1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            AttachmentsList.setItems$lambda$4$lambda$3$lambda$2(LinkSimple.this, item, view);
                        }
                    });
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItems$lambda$4$lambda$3$lambda$1(Function2 function2, Item item, View view) {
        function2.invoke(item.getLink(), item.getLabel() + ForeignTaxFormRepositoryImpl.W8_BEN_FILE_EXTENSION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItems$lambda$4$lambda$3$lambda$2(LinkSimple linkSimple, Item item, View view) {
        CommonUtils.Companion companion = CommonUtils.INSTANCE;
        Context context = linkSimple.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CommonUtils.Companion.startUrlCustomTab$default(companion, context, item.getLink(), false, false, false, 0L, 60, null);
    }

    /* compiled from: AttachmentsList.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/ui/AttachmentsList$Item;", "", "label", "", "link", "type", "Lcom/moneyfarm/ui/AttachmentsList$Item$Type;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ui/AttachmentsList$Item$Type;)V", "getLabel", "()Ljava/lang/String;", "getLink", "getType", "()Lcom/moneyfarm/ui/AttachmentsList$Item$Type;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Type", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Item {
        public static final int $stable = 0;
        private final String label;
        private final String link;
        private final Type type;

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, Type type, int i, Object obj) {
            if ((i & 1) != 0) {
                str = item.label;
            }
            if ((i & 2) != 0) {
                str2 = item.link;
            }
            if ((i & 4) != 0) {
                type = item.type;
            }
            return item.copy(str, str2, type);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLink() {
            return this.link;
        }

        /* renamed from: component3, reason: from getter */
        public final Type getType() {
            return this.type;
        }

        public final Item copy(String label, String link, Type type) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(link, "link");
            Intrinsics.checkNotNullParameter(type, "type");
            return new Item(label, link, type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.label, item.label) && Intrinsics.areEqual(this.link, item.link) && this.type == item.type;
        }

        public int hashCode() {
            return (((this.label.hashCode() * 31) + this.link.hashCode()) * 31) + this.type.hashCode();
        }

        public String toString() {
            return "Item(label=" + this.label + ", link=" + this.link + ", type=" + this.type + ")";
        }

        public Item(String label, String link, Type type) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(link, "link");
            Intrinsics.checkNotNullParameter(type, "type");
            this.label = label;
            this.link = link;
            this.type = type;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getLink() {
            return this.link;
        }

        public final Type getType() {
            return this.type;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: AttachmentsList.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/ui/AttachmentsList$Item$Type;", "", "<init>", "(Ljava/lang/String;I)V", "DownloadPdf", "BrowserLink", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Type {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Type[] $VALUES;
            public static final Type DownloadPdf = new Type("DownloadPdf", 0);
            public static final Type BrowserLink = new Type("BrowserLink", 1);

            private static final /* synthetic */ Type[] $values() {
                return new Type[]{DownloadPdf, BrowserLink};
            }

            public static EnumEntries<Type> getEntries() {
                return $ENTRIES;
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }

            static {
                Type[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private Type(String str, int i) {
            }
        }
    }
}
