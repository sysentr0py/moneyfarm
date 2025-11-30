package com.moneyfarm.sections.productintrov3.model;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.mikepenz.iconics.typeface.IIcon;
import com.moneyfarm.ds.composables.BulletPointItem;
import com.moneyfarm.ds.composables.models.ActionCardImage;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardListItem;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.composables.models.Tag;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntro.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro;", "", "<init>", "()V", "Section", "Header", "MarkdownSection", "ActionCard", "MediumCard", "SmallCardsSlider", "Faqs", "Features", "FeesTable", "CtaModel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntro {
    public static final int $stable = 0;
    public static final ProductIntro INSTANCE = new ProductIntro();

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Section;", "", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$ActionCard;", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Faqs;", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Features;", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$FeesTable;", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Header;", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$MarkdownSection;", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$MediumCard;", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$SmallCardsSlider;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface Section {
    }

    private ProductIntro() {
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Header;", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Section;", "text", "", "highlightedBackground", "", "<init>", "(Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getHighlightedBackground", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Header implements Section {
        public static final int $stable = 0;
        private final boolean highlightedBackground;
        private final String text;

        public static /* synthetic */ Header copy$default(Header header, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = header.text;
            }
            if ((i & 2) != 0) {
                z = header.highlightedBackground;
            }
            return header.copy(str, z);
        }

        /* renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getHighlightedBackground() {
            return this.highlightedBackground;
        }

        public final Header copy(String text, boolean highlightedBackground) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Header(text, highlightedBackground);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.areEqual(this.text, header.text) && this.highlightedBackground == header.highlightedBackground;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + Boolean.hashCode(this.highlightedBackground);
        }

        public String toString() {
            return "Header(text=" + this.text + ", highlightedBackground=" + this.highlightedBackground + ")";
        }

        public Header(String text, boolean z) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.highlightedBackground = z;
        }

        public final boolean getHighlightedBackground() {
            return this.highlightedBackground;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012:\b\u0002\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J;\u0010\u0016\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006HÆ\u0003J[\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032:\b\u0002\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010RC\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$MarkdownSection;", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Section;", "markdown", "", "infoFooterText", "infoFooterLinkHandler", "Lkotlin/Function2;", "Landroid/content/Context;", "Lkotlin/ParameterName;", "name", "context", "link", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "getMarkdown", "()Ljava/lang/String;", "getInfoFooterText", "getInfoFooterLinkHandler", "()Lkotlin/jvm/functions/Function2;", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class MarkdownSection implements Section {
        public static final int $stable = 0;
        private final Function2<Context, String, Boolean> infoFooterLinkHandler;
        private final String infoFooterText;
        private final String markdown;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MarkdownSection copy$default(MarkdownSection markdownSection, String str, String str2, Function2 function2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = markdownSection.markdown;
            }
            if ((i & 2) != 0) {
                str2 = markdownSection.infoFooterText;
            }
            if ((i & 4) != 0) {
                function2 = markdownSection.infoFooterLinkHandler;
            }
            return markdownSection.copy(str, str2, function2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMarkdown() {
            return this.markdown;
        }

        /* renamed from: component2, reason: from getter */
        public final String getInfoFooterText() {
            return this.infoFooterText;
        }

        public final Function2<Context, String, Boolean> component3() {
            return this.infoFooterLinkHandler;
        }

        public final MarkdownSection copy(String markdown, String infoFooterText, Function2<? super Context, ? super String, Boolean> infoFooterLinkHandler) {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            return new MarkdownSection(markdown, infoFooterText, infoFooterLinkHandler);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MarkdownSection)) {
                return false;
            }
            MarkdownSection markdownSection = (MarkdownSection) other;
            return Intrinsics.areEqual(this.markdown, markdownSection.markdown) && Intrinsics.areEqual(this.infoFooterText, markdownSection.infoFooterText) && Intrinsics.areEqual(this.infoFooterLinkHandler, markdownSection.infoFooterLinkHandler);
        }

        public int hashCode() {
            int hashCode = this.markdown.hashCode() * 31;
            String str = this.infoFooterText;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Function2<Context, String, Boolean> function2 = this.infoFooterLinkHandler;
            return hashCode2 + (function2 != null ? function2.hashCode() : 0);
        }

        public String toString() {
            return "MarkdownSection(markdown=" + this.markdown + ", infoFooterText=" + this.infoFooterText + ", infoFooterLinkHandler=" + this.infoFooterLinkHandler + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public MarkdownSection(String markdown, String str, Function2<? super Context, ? super String, Boolean> function2) {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            this.markdown = markdown;
            this.infoFooterText = str;
            this.infoFooterLinkHandler = function2;
        }

        public /* synthetic */ MarkdownSection(String str, String str2, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : function2);
        }

        public final Function2<Context, String, Boolean> getInfoFooterLinkHandler() {
            return this.infoFooterLinkHandler;
        }

        public final String getInfoFooterText() {
            return this.infoFooterText;
        }

        public final String getMarkdown() {
            return this.markdown;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010)\u001a\u00020\u0011HÆ\u0003Jo\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010+\u001a\u00020\u00112\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00061"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$ActionCard;", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Section;", "interaction", "Lcom/moneyfarm/ds/composables/models/ActionCardInteraction;", "image", "Lcom/moneyfarm/ds/composables/models/ActionCardImage;", "title", "Lcom/moneyfarm/ds/composables/models/ActionCardTitle;", SentryLogEvent.JsonKeys.BODY, "", "tags", "", "Lcom/moneyfarm/ds/composables/models/Tag;", "listItems", "Lcom/moneyfarm/ds/composables/models/ActionCardListItem;", "caption", "highlightedBackground", "", "<init>", "(Lcom/moneyfarm/ds/composables/models/ActionCardInteraction;Lcom/moneyfarm/ds/composables/models/ActionCardImage;Lcom/moneyfarm/ds/composables/models/ActionCardTitle;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "getInteraction", "()Lcom/moneyfarm/ds/composables/models/ActionCardInteraction;", "getImage", "()Lcom/moneyfarm/ds/composables/models/ActionCardImage;", "getTitle", "()Lcom/moneyfarm/ds/composables/models/ActionCardTitle;", "getBody", "()Ljava/lang/String;", "getTags", "()Ljava/util/List;", "getListItems", "getCaption", "getHighlightedBackground", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ActionCard implements Section {
        public static final int $stable = 8;
        private final String body;
        private final String caption;
        private final boolean highlightedBackground;
        private final ActionCardImage image;
        private final ActionCardInteraction interaction;
        private final List<ActionCardListItem> listItems;
        private final List<Tag> tags;
        private final ActionCardTitle title;

        public static /* synthetic */ ActionCard copy$default(ActionCard actionCard, ActionCardInteraction actionCardInteraction, ActionCardImage actionCardImage, ActionCardTitle actionCardTitle, String str, List list, List list2, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                actionCardInteraction = actionCard.interaction;
            }
            if ((i & 2) != 0) {
                actionCardImage = actionCard.image;
            }
            if ((i & 4) != 0) {
                actionCardTitle = actionCard.title;
            }
            if ((i & 8) != 0) {
                str = actionCard.body;
            }
            if ((i & 16) != 0) {
                list = actionCard.tags;
            }
            if ((i & 32) != 0) {
                list2 = actionCard.listItems;
            }
            if ((i & 64) != 0) {
                str2 = actionCard.caption;
            }
            if ((i & 128) != 0) {
                z = actionCard.highlightedBackground;
            }
            String str3 = str2;
            boolean z2 = z;
            List list3 = list;
            List list4 = list2;
            return actionCard.copy(actionCardInteraction, actionCardImage, actionCardTitle, str, list3, list4, str3, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final ActionCardInteraction getInteraction() {
            return this.interaction;
        }

        /* renamed from: component2, reason: from getter */
        public final ActionCardImage getImage() {
            return this.image;
        }

        /* renamed from: component3, reason: from getter */
        public final ActionCardTitle getTitle() {
            return this.title;
        }

        /* renamed from: component4, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final List<Tag> component5() {
            return this.tags;
        }

        public final List<ActionCardListItem> component6() {
            return this.listItems;
        }

        /* renamed from: component7, reason: from getter */
        public final String getCaption() {
            return this.caption;
        }

        /* renamed from: component8, reason: from getter */
        public final boolean getHighlightedBackground() {
            return this.highlightedBackground;
        }

        public final ActionCard copy(ActionCardInteraction interaction, ActionCardImage image, ActionCardTitle title, String body, List<Tag> tags, List<ActionCardListItem> listItems, String caption, boolean highlightedBackground) {
            Intrinsics.checkNotNullParameter(tags, "tags");
            Intrinsics.checkNotNullParameter(listItems, "listItems");
            return new ActionCard(interaction, image, title, body, tags, listItems, caption, highlightedBackground);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionCard)) {
                return false;
            }
            ActionCard actionCard = (ActionCard) other;
            return Intrinsics.areEqual(this.interaction, actionCard.interaction) && Intrinsics.areEqual(this.image, actionCard.image) && Intrinsics.areEqual(this.title, actionCard.title) && Intrinsics.areEqual(this.body, actionCard.body) && Intrinsics.areEqual(this.tags, actionCard.tags) && Intrinsics.areEqual(this.listItems, actionCard.listItems) && Intrinsics.areEqual(this.caption, actionCard.caption) && this.highlightedBackground == actionCard.highlightedBackground;
        }

        public int hashCode() {
            ActionCardInteraction actionCardInteraction = this.interaction;
            int hashCode = (actionCardInteraction == null ? 0 : actionCardInteraction.hashCode()) * 31;
            ActionCardImage actionCardImage = this.image;
            int hashCode2 = (hashCode + (actionCardImage == null ? 0 : actionCardImage.hashCode())) * 31;
            ActionCardTitle actionCardTitle = this.title;
            int hashCode3 = (hashCode2 + (actionCardTitle == null ? 0 : actionCardTitle.hashCode())) * 31;
            String str = this.body;
            int hashCode4 = (((((hashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.tags.hashCode()) * 31) + this.listItems.hashCode()) * 31;
            String str2 = this.caption;
            return ((hashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.highlightedBackground);
        }

        public String toString() {
            return "ActionCard(interaction=" + this.interaction + ", image=" + this.image + ", title=" + this.title + ", body=" + this.body + ", tags=" + this.tags + ", listItems=" + this.listItems + ", caption=" + this.caption + ", highlightedBackground=" + this.highlightedBackground + ")";
        }

        public ActionCard(ActionCardInteraction actionCardInteraction, ActionCardImage actionCardImage, ActionCardTitle actionCardTitle, String str, List<Tag> tags, List<ActionCardListItem> listItems, String str2, boolean z) {
            Intrinsics.checkNotNullParameter(tags, "tags");
            Intrinsics.checkNotNullParameter(listItems, "listItems");
            this.interaction = actionCardInteraction;
            this.image = actionCardImage;
            this.title = actionCardTitle;
            this.body = str;
            this.tags = tags;
            this.listItems = listItems;
            this.caption = str2;
            this.highlightedBackground = z;
        }

        public final ActionCardInteraction getInteraction() {
            return this.interaction;
        }

        public final ActionCardImage getImage() {
            return this.image;
        }

        public final ActionCardTitle getTitle() {
            return this.title;
        }

        public final String getBody() {
            return this.body;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ ActionCard(ActionCardInteraction actionCardInteraction, ActionCardImage actionCardImage, ActionCardTitle actionCardTitle, String str, List list, List list2, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(actionCardInteraction, actionCardImage, actionCardTitle, str, list, list2, r9, r10);
            boolean z2;
            String str3;
            actionCardInteraction = (i & 1) != 0 ? null : actionCardInteraction;
            actionCardImage = (i & 2) != 0 ? null : actionCardImage;
            actionCardTitle = (i & 4) != 0 ? null : actionCardTitle;
            str = (i & 8) != 0 ? null : str;
            list = (i & 16) != 0 ? CollectionsKt.emptyList() : list;
            list2 = (i & 32) != 0 ? CollectionsKt.emptyList() : list2;
            if ((i & 64) != 0) {
                z2 = z;
                str3 = null;
            } else {
                z2 = z;
                str3 = str2;
            }
        }

        public final List<Tag> getTags() {
            return this.tags;
        }

        public final List<ActionCardListItem> getListItems() {
            return this.listItems;
        }

        public final String getCaption() {
            return this.caption;
        }

        public final boolean getHighlightedBackground() {
            return this.highlightedBackground;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010#\u001a\u00020\fHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003J`\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020\nHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$MediumCard;", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Section;", "header", "", "title", "description", "bulletPoints", "", "Lcom/moneyfarm/ds/composables/BulletPointItem;", "illustration", "", "highlightedBackground", "", "cta", "Lcom/moneyfarm/ds/composables/models/ButtonSimpleModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;ZLcom/moneyfarm/ds/composables/models/ButtonSimpleModel;)V", "getHeader", "()Ljava/lang/String;", "getTitle", "getDescription", "getBulletPoints", "()Ljava/util/List;", "getIllustration", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHighlightedBackground", "()Z", "getCta", "()Lcom/moneyfarm/ds/composables/models/ButtonSimpleModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;ZLcom/moneyfarm/ds/composables/models/ButtonSimpleModel;)Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$MediumCard;", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class MediumCard implements Section {
        public static final int $stable = 8;
        private final List<BulletPointItem> bulletPoints;
        private final ButtonSimpleModel cta;
        private final String description;
        private final String header;
        private final boolean highlightedBackground;
        private final Integer illustration;
        private final String title;

        public static /* synthetic */ MediumCard copy$default(MediumCard mediumCard, String str, String str2, String str3, List list, Integer num, boolean z, ButtonSimpleModel buttonSimpleModel, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mediumCard.header;
            }
            if ((i & 2) != 0) {
                str2 = mediumCard.title;
            }
            if ((i & 4) != 0) {
                str3 = mediumCard.description;
            }
            if ((i & 8) != 0) {
                list = mediumCard.bulletPoints;
            }
            if ((i & 16) != 0) {
                num = mediumCard.illustration;
            }
            if ((i & 32) != 0) {
                z = mediumCard.highlightedBackground;
            }
            if ((i & 64) != 0) {
                buttonSimpleModel = mediumCard.cta;
            }
            boolean z2 = z;
            ButtonSimpleModel buttonSimpleModel2 = buttonSimpleModel;
            Integer num2 = num;
            String str4 = str3;
            return mediumCard.copy(str, str2, str4, list, num2, z2, buttonSimpleModel2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final List<BulletPointItem> component4() {
            return this.bulletPoints;
        }

        /* renamed from: component5, reason: from getter */
        public final Integer getIllustration() {
            return this.illustration;
        }

        /* renamed from: component6, reason: from getter */
        public final boolean getHighlightedBackground() {
            return this.highlightedBackground;
        }

        /* renamed from: component7, reason: from getter */
        public final ButtonSimpleModel getCta() {
            return this.cta;
        }

        public final MediumCard copy(String header, String title, String description, List<BulletPointItem> bulletPoints, Integer illustration, boolean highlightedBackground, ButtonSimpleModel cta) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(bulletPoints, "bulletPoints");
            return new MediumCard(header, title, description, bulletPoints, illustration, highlightedBackground, cta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediumCard)) {
                return false;
            }
            MediumCard mediumCard = (MediumCard) other;
            return Intrinsics.areEqual(this.header, mediumCard.header) && Intrinsics.areEqual(this.title, mediumCard.title) && Intrinsics.areEqual(this.description, mediumCard.description) && Intrinsics.areEqual(this.bulletPoints, mediumCard.bulletPoints) && Intrinsics.areEqual(this.illustration, mediumCard.illustration) && this.highlightedBackground == mediumCard.highlightedBackground && Intrinsics.areEqual(this.cta, mediumCard.cta);
        }

        public int hashCode() {
            String str = this.header;
            int hashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.bulletPoints.hashCode()) * 31;
            Integer num = this.illustration;
            int hashCode2 = (((hashCode + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.highlightedBackground)) * 31;
            ButtonSimpleModel buttonSimpleModel = this.cta;
            return hashCode2 + (buttonSimpleModel != null ? buttonSimpleModel.hashCode() : 0);
        }

        public String toString() {
            return "MediumCard(header=" + this.header + ", title=" + this.title + ", description=" + this.description + ", bulletPoints=" + this.bulletPoints + ", illustration=" + this.illustration + ", highlightedBackground=" + this.highlightedBackground + ", cta=" + this.cta + ")";
        }

        public MediumCard(String str, String title, String description, List<BulletPointItem> bulletPoints, Integer num, boolean z, ButtonSimpleModel buttonSimpleModel) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(bulletPoints, "bulletPoints");
            this.header = str;
            this.title = title;
            this.description = description;
            this.bulletPoints = bulletPoints;
            this.illustration = num;
            this.highlightedBackground = z;
            this.cta = buttonSimpleModel;
        }

        public /* synthetic */ MediumCard(String str, String str2, String str3, List list, Integer num, boolean z, ButtonSimpleModel buttonSimpleModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, list, num, z, (i & 64) != 0 ? null : buttonSimpleModel);
        }

        public final String getHeader() {
            return this.header;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getDescription() {
            return this.description;
        }

        public final List<BulletPointItem> getBulletPoints() {
            return this.bulletPoints;
        }

        public final Integer getIllustration() {
            return this.illustration;
        }

        public final boolean getHighlightedBackground() {
            return this.highlightedBackground;
        }

        public final ButtonSimpleModel getCta() {
            return this.cta;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$SmallCardsSlider;", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Section;", "header", "", "cards", "", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$SmallCardsSlider$Item;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getHeader", "()Ljava/lang/String;", "getCards", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "Item", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SmallCardsSlider implements Section {
        public static final int $stable = 8;
        private final List<Item> cards;
        private final String header;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SmallCardsSlider copy$default(SmallCardsSlider smallCardsSlider, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = smallCardsSlider.header;
            }
            if ((i & 2) != 0) {
                list = smallCardsSlider.cards;
            }
            return smallCardsSlider.copy(str, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        public final List<Item> component2() {
            return this.cards;
        }

        public final SmallCardsSlider copy(String header, List<Item> cards) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(cards, "cards");
            return new SmallCardsSlider(header, cards);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SmallCardsSlider)) {
                return false;
            }
            SmallCardsSlider smallCardsSlider = (SmallCardsSlider) other;
            return Intrinsics.areEqual(this.header, smallCardsSlider.header) && Intrinsics.areEqual(this.cards, smallCardsSlider.cards);
        }

        public int hashCode() {
            return (this.header.hashCode() * 31) + this.cards.hashCode();
        }

        public String toString() {
            return "SmallCardsSlider(header=" + this.header + ", cards=" + this.cards + ")";
        }

        /* compiled from: ProductIntro.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001cB1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$SmallCardsSlider$Item;", "", "title", "", "text", "illustration", "", "link", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$SmallCardsSlider$Item$LinkModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/moneyfarm/sections/productintrov3/model/ProductIntro$SmallCardsSlider$Item$LinkModel;)V", "getTitle", "()Ljava/lang/String;", "getText", "getIllustration", "()I", "getLink", "()Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$SmallCardsSlider$Item$LinkModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "LinkModel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Item {
            public static final int $stable = 0;
            private final int illustration;
            private final LinkModel link;
            private final String text;
            private final String title;

            public static /* synthetic */ Item copy$default(Item item, String str, String str2, int i, LinkModel linkModel, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = item.title;
                }
                if ((i2 & 2) != 0) {
                    str2 = item.text;
                }
                if ((i2 & 4) != 0) {
                    i = item.illustration;
                }
                if ((i2 & 8) != 0) {
                    linkModel = item.link;
                }
                return item.copy(str, str2, i, linkModel);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component2, reason: from getter */
            public final String getText() {
                return this.text;
            }

            /* renamed from: component3, reason: from getter */
            public final int getIllustration() {
                return this.illustration;
            }

            /* renamed from: component4, reason: from getter */
            public final LinkModel getLink() {
                return this.link;
            }

            public final Item copy(String title, String text, int illustration, LinkModel link) {
                Intrinsics.checkNotNullParameter(title, "title");
                return new Item(title, text, illustration, link);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Item)) {
                    return false;
                }
                Item item = (Item) other;
                return Intrinsics.areEqual(this.title, item.title) && Intrinsics.areEqual(this.text, item.text) && this.illustration == item.illustration && Intrinsics.areEqual(this.link, item.link);
            }

            public int hashCode() {
                int hashCode = this.title.hashCode() * 31;
                String str = this.text;
                int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.illustration)) * 31;
                LinkModel linkModel = this.link;
                return hashCode2 + (linkModel != null ? linkModel.hashCode() : 0);
            }

            public String toString() {
                return "Item(title=" + this.title + ", text=" + this.text + ", illustration=" + this.illustration + ", link=" + this.link + ")";
            }

            /* compiled from: ProductIntro.kt */
            @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$SmallCardsSlider$Item$LinkModel;", "", "label", "", "onClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getLabel", "()Ljava/lang/String;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class LinkModel {
                public static final int $stable = 0;
                private final String label;
                private final Function0<Unit> onClick;

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ LinkModel copy$default(LinkModel linkModel, String str, Function0 function0, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = linkModel.label;
                    }
                    if ((i & 2) != 0) {
                        function0 = linkModel.onClick;
                    }
                    return linkModel.copy(str, function0);
                }

                /* renamed from: component1, reason: from getter */
                public final String getLabel() {
                    return this.label;
                }

                public final Function0<Unit> component2() {
                    return this.onClick;
                }

                public final LinkModel copy(String label, Function0<Unit> onClick) {
                    Intrinsics.checkNotNullParameter(label, "label");
                    Intrinsics.checkNotNullParameter(onClick, "onClick");
                    return new LinkModel(label, onClick);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof LinkModel)) {
                        return false;
                    }
                    LinkModel linkModel = (LinkModel) other;
                    return Intrinsics.areEqual(this.label, linkModel.label) && Intrinsics.areEqual(this.onClick, linkModel.onClick);
                }

                public int hashCode() {
                    return (this.label.hashCode() * 31) + this.onClick.hashCode();
                }

                public String toString() {
                    return "LinkModel(label=" + this.label + ", onClick=" + this.onClick + ")";
                }

                public LinkModel(String label, Function0<Unit> onClick) {
                    Intrinsics.checkNotNullParameter(label, "label");
                    Intrinsics.checkNotNullParameter(onClick, "onClick");
                    this.label = label;
                    this.onClick = onClick;
                }

                public final String getLabel() {
                    return this.label;
                }

                public final Function0<Unit> getOnClick() {
                    return this.onClick;
                }
            }

            public Item(String title, String str, int i, LinkModel linkModel) {
                Intrinsics.checkNotNullParameter(title, "title");
                this.title = title;
                this.text = str;
                this.illustration = i;
                this.link = linkModel;
            }

            public /* synthetic */ Item(String str, String str2, int i, LinkModel linkModel, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i2 & 2) != 0 ? null : str2, i, (i2 & 8) != 0 ? null : linkModel);
            }

            public final int getIllustration() {
                return this.illustration;
            }

            public final LinkModel getLink() {
                return this.link;
            }

            public final String getText() {
                return this.text;
            }

            public final String getTitle() {
                return this.title;
            }
        }

        public SmallCardsSlider(String header, List<Item> cards) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(cards, "cards");
            this.header = header;
            this.cards = cards;
        }

        public final List<Item> getCards() {
            return this.cards;
        }

        public final String getHeader() {
            return this.header;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001bB'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Faqs;", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Section;", "header", "", "highlightedBackground", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Faqs$Entry;", "<init>", "(Ljava/lang/String;ZLjava/util/List;)V", "getHeader", "()Ljava/lang/String;", "getHighlightedBackground", "()Z", "getEntries", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "Entry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Faqs implements Section {
        public static final int $stable = 8;
        private final List<Entry> entries;
        private final String header;
        private final boolean highlightedBackground;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Faqs copy$default(Faqs faqs, String str, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = faqs.header;
            }
            if ((i & 2) != 0) {
                z = faqs.highlightedBackground;
            }
            if ((i & 4) != 0) {
                list = faqs.entries;
            }
            return faqs.copy(str, z, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getHighlightedBackground() {
            return this.highlightedBackground;
        }

        public final List<Entry> component3() {
            return this.entries;
        }

        public final Faqs copy(String header, boolean highlightedBackground, List<Entry> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            return new Faqs(header, highlightedBackground, entries);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Faqs)) {
                return false;
            }
            Faqs faqs = (Faqs) other;
            return Intrinsics.areEqual(this.header, faqs.header) && this.highlightedBackground == faqs.highlightedBackground && Intrinsics.areEqual(this.entries, faqs.entries);
        }

        public int hashCode() {
            String str = this.header;
            return ((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.highlightedBackground)) * 31) + this.entries.hashCode();
        }

        public String toString() {
            return "Faqs(header=" + this.header + ", highlightedBackground=" + this.highlightedBackground + ", entries=" + this.entries + ")";
        }

        /* compiled from: ProductIntro.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003JM\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Faqs$Entry;", "", "title", "", "markdown", "icon", "Lcom/mikepenz/iconics/typeface/IIcon;", "onTrack", "Lkotlin/Function0;", "", "onClick", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/mikepenz/iconics/typeface/IIcon;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getTitle", "()Ljava/lang/String;", "getMarkdown", "getIcon", "()Lcom/mikepenz/iconics/typeface/IIcon;", "getOnTrack", "()Lkotlin/jvm/functions/Function0;", "getOnClick", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Entry {
            public static final int $stable = 8;
            private final IIcon icon;
            private final String markdown;
            private final Function0<Unit> onClick;
            private final Function0<Unit> onTrack;
            private final String title;

            public static /* synthetic */ Entry copy$default(Entry entry, String str, String str2, IIcon iIcon, Function0 function0, Function0 function02, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = entry.title;
                }
                if ((i & 2) != 0) {
                    str2 = entry.markdown;
                }
                if ((i & 4) != 0) {
                    iIcon = entry.icon;
                }
                if ((i & 8) != 0) {
                    function0 = entry.onTrack;
                }
                if ((i & 16) != 0) {
                    function02 = entry.onClick;
                }
                Function0 function03 = function02;
                IIcon iIcon2 = iIcon;
                return entry.copy(str, str2, iIcon2, function0, function03);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component2, reason: from getter */
            public final String getMarkdown() {
                return this.markdown;
            }

            /* renamed from: component3, reason: from getter */
            public final IIcon getIcon() {
                return this.icon;
            }

            public final Function0<Unit> component4() {
                return this.onTrack;
            }

            public final Function0<Unit> component5() {
                return this.onClick;
            }

            public final Entry copy(String title, String markdown, IIcon icon, Function0<Unit> onTrack, Function0<Unit> onClick) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(markdown, "markdown");
                return new Entry(title, markdown, icon, onTrack, onClick);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Entry)) {
                    return false;
                }
                Entry entry = (Entry) other;
                return Intrinsics.areEqual(this.title, entry.title) && Intrinsics.areEqual(this.markdown, entry.markdown) && Intrinsics.areEqual(this.icon, entry.icon) && Intrinsics.areEqual(this.onTrack, entry.onTrack) && Intrinsics.areEqual(this.onClick, entry.onClick);
            }

            public int hashCode() {
                int hashCode = ((this.title.hashCode() * 31) + this.markdown.hashCode()) * 31;
                IIcon iIcon = this.icon;
                int hashCode2 = (hashCode + (iIcon == null ? 0 : iIcon.hashCode())) * 31;
                Function0<Unit> function0 = this.onTrack;
                int hashCode3 = (hashCode2 + (function0 == null ? 0 : function0.hashCode())) * 31;
                Function0<Unit> function02 = this.onClick;
                return hashCode3 + (function02 != null ? function02.hashCode() : 0);
            }

            public String toString() {
                return "Entry(title=" + this.title + ", markdown=" + this.markdown + ", icon=" + this.icon + ", onTrack=" + this.onTrack + ", onClick=" + this.onClick + ")";
            }

            public Entry(String title, String markdown, IIcon iIcon, Function0<Unit> function0, Function0<Unit> function02) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(markdown, "markdown");
                this.title = title;
                this.markdown = markdown;
                this.icon = iIcon;
                this.onTrack = function0;
                this.onClick = function02;
            }

            public /* synthetic */ Entry(String str, String str2, IIcon iIcon, Function0 function0, Function0 function02, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : iIcon, (i & 8) != 0 ? null : function0, (i & 16) != 0 ? null : function02);
            }

            public final IIcon getIcon() {
                return this.icon;
            }

            public final String getMarkdown() {
                return this.markdown;
            }

            public final Function0<Unit> getOnClick() {
                return this.onClick;
            }

            public final Function0<Unit> getOnTrack() {
                return this.onTrack;
            }

            public final String getTitle() {
                return this.title;
            }
        }

        public Faqs(String str, boolean z, List<Entry> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.header = str;
            this.highlightedBackground = z;
            this.entries = entries;
        }

        public final List<Entry> getEntries() {
            return this.entries;
        }

        public final String getHeader() {
            return this.header;
        }

        public final boolean getHighlightedBackground() {
            return this.highlightedBackground;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Features;", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Section;", "header", "", "items", "", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Features$Item;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getHeader", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "Item", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Features implements Section {
        public static final int $stable = 8;
        private final String header;
        private final List<Item> items;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Features copy$default(Features features, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = features.header;
            }
            if ((i & 2) != 0) {
                list = features.items;
            }
            return features.copy(str, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        public final List<Item> component2() {
            return this.items;
        }

        public final Features copy(String header, List<Item> items) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(items, "items");
            return new Features(header, items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Features)) {
                return false;
            }
            Features features = (Features) other;
            return Intrinsics.areEqual(this.header, features.header) && Intrinsics.areEqual(this.items, features.items);
        }

        public int hashCode() {
            return (this.header.hashCode() * 31) + this.items.hashCode();
        }

        public String toString() {
            return "Features(header=" + this.header + ", items=" + this.items + ")";
        }

        /* compiled from: ProductIntro.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001dB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Features$Item;", "", "title", "", "description", "icon", "Lcom/mikepenz/iconics/typeface/IIcon;", "link", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Features$Item$LinkModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/mikepenz/iconics/typeface/IIcon;Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Features$Item$LinkModel;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getIcon", "()Lcom/mikepenz/iconics/typeface/IIcon;", "getLink", "()Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Features$Item$LinkModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "LinkModel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Item {
            public static final int $stable = 8;
            private final String description;
            private final IIcon icon;
            private final LinkModel link;
            private final String title;

            public static /* synthetic */ Item copy$default(Item item, String str, String str2, IIcon iIcon, LinkModel linkModel, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = item.title;
                }
                if ((i & 2) != 0) {
                    str2 = item.description;
                }
                if ((i & 4) != 0) {
                    iIcon = item.icon;
                }
                if ((i & 8) != 0) {
                    linkModel = item.link;
                }
                return item.copy(str, str2, iIcon, linkModel);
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
            public final IIcon getIcon() {
                return this.icon;
            }

            /* renamed from: component4, reason: from getter */
            public final LinkModel getLink() {
                return this.link;
            }

            public final Item copy(String title, String description, IIcon icon, LinkModel link) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(icon, "icon");
                return new Item(title, description, icon, link);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Item)) {
                    return false;
                }
                Item item = (Item) other;
                return Intrinsics.areEqual(this.title, item.title) && Intrinsics.areEqual(this.description, item.description) && Intrinsics.areEqual(this.icon, item.icon) && Intrinsics.areEqual(this.link, item.link);
            }

            public int hashCode() {
                int hashCode = ((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.icon.hashCode()) * 31;
                LinkModel linkModel = this.link;
                return hashCode + (linkModel == null ? 0 : linkModel.hashCode());
            }

            public String toString() {
                return "Item(title=" + this.title + ", description=" + this.description + ", icon=" + this.icon + ", link=" + this.link + ")";
            }

            /* compiled from: ProductIntro.kt */
            @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Features$Item$LinkModel;", "", "label", "", "onClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getLabel", "()Ljava/lang/String;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class LinkModel {
                public static final int $stable = 0;
                private final String label;
                private final Function0<Unit> onClick;

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ LinkModel copy$default(LinkModel linkModel, String str, Function0 function0, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = linkModel.label;
                    }
                    if ((i & 2) != 0) {
                        function0 = linkModel.onClick;
                    }
                    return linkModel.copy(str, function0);
                }

                /* renamed from: component1, reason: from getter */
                public final String getLabel() {
                    return this.label;
                }

                public final Function0<Unit> component2() {
                    return this.onClick;
                }

                public final LinkModel copy(String label, Function0<Unit> onClick) {
                    Intrinsics.checkNotNullParameter(label, "label");
                    Intrinsics.checkNotNullParameter(onClick, "onClick");
                    return new LinkModel(label, onClick);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof LinkModel)) {
                        return false;
                    }
                    LinkModel linkModel = (LinkModel) other;
                    return Intrinsics.areEqual(this.label, linkModel.label) && Intrinsics.areEqual(this.onClick, linkModel.onClick);
                }

                public int hashCode() {
                    return (this.label.hashCode() * 31) + this.onClick.hashCode();
                }

                public String toString() {
                    return "LinkModel(label=" + this.label + ", onClick=" + this.onClick + ")";
                }

                public LinkModel(String label, Function0<Unit> onClick) {
                    Intrinsics.checkNotNullParameter(label, "label");
                    Intrinsics.checkNotNullParameter(onClick, "onClick");
                    this.label = label;
                    this.onClick = onClick;
                }

                public final String getLabel() {
                    return this.label;
                }

                public final Function0<Unit> getOnClick() {
                    return this.onClick;
                }
            }

            public Item(String title, String description, IIcon icon, LinkModel linkModel) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(icon, "icon");
                this.title = title;
                this.description = description;
                this.icon = icon;
                this.link = linkModel;
            }

            public /* synthetic */ Item(String str, String str2, IIcon iIcon, LinkModel linkModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, iIcon, (i & 8) != 0 ? null : linkModel);
            }

            public final String getDescription() {
                return this.description;
            }

            public final IIcon getIcon() {
                return this.icon;
            }

            public final LinkModel getLink() {
                return this.link;
            }

            public final String getTitle() {
                return this.title;
            }
        }

        public Features(String header, List<Item> items) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(items, "items");
            this.header = header;
            this.items = items;
        }

        public final String getHeader() {
            return this.header;
        }

        public final List<Item> getItems() {
            return this.items;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$FeesTable;", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Section;", "header", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$FeesTable$Entry;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getHeader", "()Ljava/lang/String;", "getEntries", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "Entry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class FeesTable implements Section {
        public static final int $stable = 8;
        private final List<Entry> entries;
        private final String header;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FeesTable copy$default(FeesTable feesTable, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = feesTable.header;
            }
            if ((i & 2) != 0) {
                list = feesTable.entries;
            }
            return feesTable.copy(str, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        public final List<Entry> component2() {
            return this.entries;
        }

        public final FeesTable copy(String header, List<Entry> entries) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(entries, "entries");
            return new FeesTable(header, entries);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FeesTable)) {
                return false;
            }
            FeesTable feesTable = (FeesTable) other;
            return Intrinsics.areEqual(this.header, feesTable.header) && Intrinsics.areEqual(this.entries, feesTable.entries);
        }

        public int hashCode() {
            return (this.header.hashCode() * 31) + this.entries.hashCode();
        }

        public String toString() {
            return "FeesTable(header=" + this.header + ", entries=" + this.entries + ")";
        }

        /* compiled from: ProductIntro.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$FeesTable$Entry;", "", "title", "", "subtitle", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getValue", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Entry {
            public static final int $stable = 0;
            private final String subtitle;
            private final String title;
            private final String value;

            public static /* synthetic */ Entry copy$default(Entry entry, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = entry.title;
                }
                if ((i & 2) != 0) {
                    str2 = entry.subtitle;
                }
                if ((i & 4) != 0) {
                    str3 = entry.value;
                }
                return entry.copy(str, str2, str3);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component2, reason: from getter */
            public final String getSubtitle() {
                return this.subtitle;
            }

            /* renamed from: component3, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            public final Entry copy(String title, String subtitle, String value) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(value, "value");
                return new Entry(title, subtitle, value);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Entry)) {
                    return false;
                }
                Entry entry = (Entry) other;
                return Intrinsics.areEqual(this.title, entry.title) && Intrinsics.areEqual(this.subtitle, entry.subtitle) && Intrinsics.areEqual(this.value, entry.value);
            }

            public int hashCode() {
                int hashCode = this.title.hashCode() * 31;
                String str = this.subtitle;
                return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.value.hashCode();
            }

            public String toString() {
                return "Entry(title=" + this.title + ", subtitle=" + this.subtitle + ", value=" + this.value + ")";
            }

            public Entry(String title, String str, String value) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(value, "value");
                this.title = title;
                this.subtitle = str;
                this.value = value;
            }

            public /* synthetic */ Entry(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, str3);
            }

            public final String getSubtitle() {
                return this.subtitle;
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getValue() {
                return this.value;
            }
        }

        public FeesTable(String header, List<Entry> entries) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.header = header;
            this.entries = entries;
        }

        public final List<Entry> getEntries() {
            return this.entries;
        }

        public final String getHeader() {
            return this.header;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$CtaModel;", "", "label", "", "onClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getLabel", "()Ljava/lang/String;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CtaModel {
        public static final int $stable = 0;
        private final String label;
        private final Function0<Unit> onClick;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CtaModel copy$default(CtaModel ctaModel, String str, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = ctaModel.label;
            }
            if ((i & 2) != 0) {
                function0 = ctaModel.onClick;
            }
            return ctaModel.copy(str, function0);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final Function0<Unit> component2() {
            return this.onClick;
        }

        public final CtaModel copy(String label, Function0<Unit> onClick) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            return new CtaModel(label, onClick);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CtaModel)) {
                return false;
            }
            CtaModel ctaModel = (CtaModel) other;
            return Intrinsics.areEqual(this.label, ctaModel.label) && Intrinsics.areEqual(this.onClick, ctaModel.onClick);
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.onClick.hashCode();
        }

        public String toString() {
            return "CtaModel(label=" + this.label + ", onClick=" + this.onClick + ")";
        }

        public CtaModel(String label, Function0<Unit> onClick) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            this.label = label;
            this.onClick = onClick;
        }

        public final String getLabel() {
            return this.label;
        }

        public final Function0<Unit> getOnClick() {
            return this.onClick;
        }
    }
}
