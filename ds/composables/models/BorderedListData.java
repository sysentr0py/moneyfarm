package com.moneyfarm.ds.composables.models;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.components.models.Illustration;
import com.salesforce.marketingcloud.UrlHandler;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: BorderedListData.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ds/composables/models/BorderedListData;", "", "WrapperItem", "Item", "Action", "Lcom/moneyfarm/ds/composables/models/BorderedListData$Item;", "Lcom/moneyfarm/ds/composables/models/BorderedListData$WrapperItem;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface BorderedListData {

    /* compiled from: BorderedListData.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B*\u0012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\u0013\b\u0002\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001e\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/ds/composables/models/BorderedListData$WrapperItem;", "Lcom/moneyfarm/ds/composables/models/BorderedListData;", "borderColor", "Lkotlin/Function0;", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/runtime/Composable;", "items", "", "Lcom/moneyfarm/ds/composables/models/BorderedListData$Item;", "<init>", "(Lkotlin/jvm/functions/Function2;Ljava/util/List;)V", "getBorderColor", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "(Lkotlin/jvm/functions/Function2;Ljava/util/List;)Lcom/moneyfarm/ds/composables/models/BorderedListData$WrapperItem;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class WrapperItem implements BorderedListData {
        public static final int $stable = 8;
        private final Function2<Composer, Integer, Color> borderColor;
        private final List<Item> items;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ WrapperItem copy$default(WrapperItem wrapperItem, Function2 function2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                function2 = wrapperItem.borderColor;
            }
            if ((i & 2) != 0) {
                list = wrapperItem.items;
            }
            return wrapperItem.copy(function2, list);
        }

        public final Function2<Composer, Integer, Color> component1() {
            return this.borderColor;
        }

        public final List<Item> component2() {
            return this.items;
        }

        public final WrapperItem copy(Function2<? super Composer, ? super Integer, Color> borderColor, List<Item> items) {
            Intrinsics.checkNotNullParameter(borderColor, "borderColor");
            Intrinsics.checkNotNullParameter(items, "items");
            return new WrapperItem(borderColor, items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WrapperItem)) {
                return false;
            }
            WrapperItem wrapperItem = (WrapperItem) other;
            return Intrinsics.areEqual(this.borderColor, wrapperItem.borderColor) && Intrinsics.areEqual(this.items, wrapperItem.items);
        }

        public int hashCode() {
            return (this.borderColor.hashCode() * 31) + this.items.hashCode();
        }

        public String toString() {
            return "WrapperItem(borderColor=" + this.borderColor + ", items=" + this.items + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public WrapperItem(Function2<? super Composer, ? super Integer, Color> borderColor, List<Item> items) {
            Intrinsics.checkNotNullParameter(borderColor, "borderColor");
            Intrinsics.checkNotNullParameter(items, "items");
            this.borderColor = borderColor;
            this.items = items;
        }

        public /* synthetic */ WrapperItem(Function2 function2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(function2, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
        }

        public final Function2<Composer, Integer, Color> getBorderColor() {
            return this.borderColor;
        }

        public final List<Item> getItems() {
            return this.items;
        }
    }

    /* compiled from: BorderedListData.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u00019Bh\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0015\b\u0002\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u001b\u0010(\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\nHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0012\u0010)\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b*\u0010\u0018J\u0010\u0010+\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\b,J\t\u0010-\u001a\u00020\u0010HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00000\u0012HÆ\u0003Jw\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\b\u0002\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u0012HÆ\u0001¢\u0006\u0004\b0\u00101J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R \u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006:"}, d2 = {"Lcom/moneyfarm/ds/composables/models/BorderedListData$Item;", "Lcom/moneyfarm/ds/composables/models/BorderedListData;", "style", "Lcom/moneyfarm/ds/composables/models/BorderedListData$Item$Style;", "label", "", "value", "borderColor", "Lkotlin/Function0;", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/runtime/Composable;", "picture", "Lcom/moneyfarm/ds/components/models/Illustration$Url;", "picturePlaceholder", "Lcom/moneyfarm/ds/components/models/Illustration$Drawable;", UrlHandler.ACTION, "Lcom/moneyfarm/ds/composables/models/BorderedListData$Action;", "childItems", "", "<init>", "(Lcom/moneyfarm/ds/composables/models/BorderedListData$Item$Style;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Lcom/moneyfarm/ds/components/models/Illustration$Drawable;Lcom/moneyfarm/ds/composables/models/BorderedListData$Action;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStyle", "()Lcom/moneyfarm/ds/composables/models/BorderedListData$Item$Style;", "getLabel", "()Ljava/lang/String;", "getValue", "getBorderColor", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getPicture-11t1Pe8", "Ljava/lang/String;", "getPicturePlaceholder-xm8rQZA", "()Lcom/moneyfarm/ds/components/models/Illustration$Drawable;", "getAction", "()Lcom/moneyfarm/ds/composables/models/BorderedListData$Action;", "getChildItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component5-11t1Pe8", "component6", "component6-xm8rQZA", "component7", "component8", "copy", "copy-tmvHTy4", "(Lcom/moneyfarm/ds/composables/models/BorderedListData$Item$Style;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Lcom/moneyfarm/ds/components/models/Illustration$Drawable;Lcom/moneyfarm/ds/composables/models/BorderedListData$Action;Ljava/util/List;)Lcom/moneyfarm/ds/composables/models/BorderedListData$Item;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "Style", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Item implements BorderedListData {
        public static final int $stable = 8;
        private final Action action;
        private final Function2<Composer, Integer, Color> borderColor;
        private final List<Item> childItems;
        private final String label;
        private final String picture;
        private final Illustration.Drawable picturePlaceholder;
        private final Style style;
        private final String value;

        public /* synthetic */ Item(Style style, String str, String str2, Function2 function2, String str3, Illustration.Drawable drawable, Action action, List list, DefaultConstructorMarker defaultConstructorMarker) {
            this(style, str, str2, function2, str3, drawable, action, list);
        }

        /* renamed from: copy-tmvHTy4$default, reason: not valid java name */
        public static /* synthetic */ Item m12292copytmvHTy4$default(Item item, Style style, String str, String str2, Function2 function2, String str3, Illustration.Drawable drawable, Action action, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                style = item.style;
            }
            if ((i & 2) != 0) {
                str = item.label;
            }
            if ((i & 4) != 0) {
                str2 = item.value;
            }
            if ((i & 8) != 0) {
                function2 = item.borderColor;
            }
            if ((i & 16) != 0) {
                str3 = item.picture;
            }
            if ((i & 32) != 0) {
                drawable = item.picturePlaceholder;
            }
            if ((i & 64) != 0) {
                action = item.action;
            }
            if ((i & 128) != 0) {
                list = item.childItems;
            }
            Action action2 = action;
            List list2 = list;
            String str4 = str3;
            Illustration.Drawable drawable2 = drawable;
            return item.m12295copytmvHTy4(style, str, str2, function2, str4, drawable2, action2, list2);
        }

        /* renamed from: component1, reason: from getter */
        public final Style getStyle() {
            return this.style;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component3, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final Function2<Composer, Integer, Color> component4() {
            return this.borderColor;
        }

        /* renamed from: component5-11t1Pe8, reason: not valid java name and from getter */
        public final String getPicture() {
            return this.picture;
        }

        /* renamed from: component6-xm8rQZA, reason: not valid java name and from getter */
        public final Illustration.Drawable getPicturePlaceholder() {
            return this.picturePlaceholder;
        }

        /* renamed from: component7, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        public final List<Item> component8() {
            return this.childItems;
        }

        /* renamed from: copy-tmvHTy4, reason: not valid java name */
        public final Item m12295copytmvHTy4(Style style, String label, String value, Function2<? super Composer, ? super Integer, Color> borderColor, String picture, Illustration.Drawable picturePlaceholder, Action action, List<Item> childItems) {
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(childItems, "childItems");
            return new Item(style, label, value, borderColor, picture, picturePlaceholder, action, childItems, null);
        }

        public boolean equals(Object other) {
            boolean m11308equalsimpl0;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            if (this.style != item.style || !Intrinsics.areEqual(this.label, item.label) || !Intrinsics.areEqual(this.value, item.value) || !Intrinsics.areEqual(this.borderColor, item.borderColor)) {
                return false;
            }
            String str = this.picture;
            String str2 = item.picture;
            if (str == null) {
                if (str2 == null) {
                    m11308equalsimpl0 = true;
                }
                m11308equalsimpl0 = false;
            } else {
                if (str2 != null) {
                    m11308equalsimpl0 = Illustration.Url.m11308equalsimpl0(str, str2);
                }
                m11308equalsimpl0 = false;
            }
            return m11308equalsimpl0 && Intrinsics.areEqual(this.picturePlaceholder, item.picturePlaceholder) && Intrinsics.areEqual(this.action, item.action) && Intrinsics.areEqual(this.childItems, item.childItems);
        }

        public int hashCode() {
            int hashCode = ((((this.style.hashCode() * 31) + this.label.hashCode()) * 31) + this.value.hashCode()) * 31;
            Function2<Composer, Integer, Color> function2 = this.borderColor;
            int hashCode2 = (hashCode + (function2 == null ? 0 : function2.hashCode())) * 31;
            String str = this.picture;
            int m11309hashCodeimpl = (hashCode2 + (str == null ? 0 : Illustration.Url.m11309hashCodeimpl(str))) * 31;
            Illustration.Drawable drawable = this.picturePlaceholder;
            return ((((m11309hashCodeimpl + (drawable != null ? Illustration.Drawable.m11295hashCodeimpl(drawable.m11297unboximpl()) : 0)) * 31) + this.action.hashCode()) * 31) + this.childItems.hashCode();
        }

        public String toString() {
            Style style = this.style;
            String str = this.label;
            String str2 = this.value;
            Function2<Composer, Integer, Color> function2 = this.borderColor;
            String str3 = this.picture;
            return "Item(style=" + style + ", label=" + str + ", value=" + str2 + ", borderColor=" + function2 + ", picture=" + (str3 == null ? AbstractJsonLexerKt.NULL : Illustration.Url.m11310toStringimpl(str3)) + ", picturePlaceholder=" + this.picturePlaceholder + ", action=" + this.action + ", childItems=" + this.childItems + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Item(Style style, String label, String value, Function2<? super Composer, ? super Integer, Color> function2, String str, Illustration.Drawable drawable, Action action, List<Item> childItems) {
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(childItems, "childItems");
            this.style = style;
            this.label = label;
            this.value = value;
            this.borderColor = function2;
            this.picture = str;
            this.picturePlaceholder = drawable;
            this.action = action;
            this.childItems = childItems;
        }

        public final Style getStyle() {
            return this.style;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getValue() {
            return this.value;
        }

        public final Function2<Composer, Integer, Color> getBorderColor() {
            return this.borderColor;
        }

        /* renamed from: getPicture-11t1Pe8, reason: not valid java name */
        public final String m12296getPicture11t1Pe8() {
            return this.picture;
        }

        /* renamed from: getPicturePlaceholder-xm8rQZA, reason: not valid java name */
        public final Illustration.Drawable m12297getPicturePlaceholderxm8rQZA() {
            return this.picturePlaceholder;
        }

        public /* synthetic */ Item(Style style, String str, String str2, Function2 function2, String str3, Illustration.Drawable drawable, Action action, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(style, str, str2, (i & 8) != 0 ? null : function2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : drawable, (i & 64) != 0 ? Action.None.INSTANCE : action, (i & 128) != 0 ? CollectionsKt.emptyList() : list, null);
        }

        public final Action getAction() {
            return this.action;
        }

        public final List<Item> getChildItems() {
            return this.childItems;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: BorderedListData.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/ds/composables/models/BorderedListData$Item$Style;", "", "<init>", "(Ljava/lang/String;I)V", "Primary", "Secondary", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Style {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Style[] $VALUES;
            public static final Style Primary = new Style("Primary", 0);
            public static final Style Secondary = new Style("Secondary", 1);

            private static final /* synthetic */ Style[] $values() {
                return new Style[]{Primary, Secondary};
            }

            public static EnumEntries<Style> getEntries() {
                return $ENTRIES;
            }

            public static Style valueOf(String str) {
                return (Style) Enum.valueOf(Style.class, str);
            }

            public static Style[] values() {
                return (Style[]) $VALUES.clone();
            }

            static {
                Style[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private Style(String str, int i) {
            }
        }
    }

    /* compiled from: BorderedListData.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ds/composables/models/BorderedListData$Action;", "", "None", "Expandable", "Info", "Lcom/moneyfarm/ds/composables/models/BorderedListData$Action$Expandable;", "Lcom/moneyfarm/ds/composables/models/BorderedListData$Action$Info;", "Lcom/moneyfarm/ds/composables/models/BorderedListData$Action$None;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface Action {

        /* compiled from: BorderedListData.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ds/composables/models/BorderedListData$Action$None;", "Lcom/moneyfarm/ds/composables/models/BorderedListData$Action;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class None implements Action {
            public static final int $stable = 0;
            public static final None INSTANCE = new None();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof None)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -197186313;
            }

            public String toString() {
                return "None";
            }

            private None() {
            }
        }

        /* compiled from: BorderedListData.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/ds/composables/models/BorderedListData$Action$Expandable;", "Lcom/moneyfarm/ds/composables/models/BorderedListData$Action;", "expanded", "", "<init>", "(Z)V", "getExpanded", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Expandable implements Action {
            public static final int $stable = 0;
            private final boolean expanded;

            public Expandable() {
                this(false, 1, null);
            }

            public static /* synthetic */ Expandable copy$default(Expandable expandable, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = expandable.expanded;
                }
                return expandable.copy(z);
            }

            /* renamed from: component1, reason: from getter */
            public final boolean getExpanded() {
                return this.expanded;
            }

            public final Expandable copy(boolean expanded) {
                return new Expandable(expanded);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Expandable) && this.expanded == ((Expandable) other).expanded;
            }

            public int hashCode() {
                return Boolean.hashCode(this.expanded);
            }

            public String toString() {
                return "Expandable(expanded=" + this.expanded + ")";
            }

            public Expandable(boolean z) {
                this.expanded = z;
            }

            public /* synthetic */ Expandable(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? false : z);
            }

            public final boolean getExpanded() {
                return this.expanded;
            }
        }

        /* compiled from: BorderedListData.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/ds/composables/models/BorderedListData$Action$Info;", "Lcom/moneyfarm/ds/composables/models/BorderedListData$Action;", "markdown", "", "<init>", "(Ljava/lang/String;)V", "getMarkdown", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Info implements Action {
            public static final int $stable = 0;
            private final String markdown;

            public static /* synthetic */ Info copy$default(Info info, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = info.markdown;
                }
                return info.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getMarkdown() {
                return this.markdown;
            }

            public final Info copy(String markdown) {
                Intrinsics.checkNotNullParameter(markdown, "markdown");
                return new Info(markdown);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Info) && Intrinsics.areEqual(this.markdown, ((Info) other).markdown);
            }

            public int hashCode() {
                return this.markdown.hashCode();
            }

            public String toString() {
                return "Info(markdown=" + this.markdown + ")";
            }

            public Info(String markdown) {
                Intrinsics.checkNotNullParameter(markdown, "markdown");
                this.markdown = markdown;
            }

            public final String getMarkdown() {
                return this.markdown;
            }
        }
    }
}
