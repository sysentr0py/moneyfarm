package com.moneyfarm.sections.newproductintro.detail.data;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.dashboard.shared.models.AlertRow;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import com.moneyfarm.ui.FaqList;
import com.moneyfarm.ui.FeatureList;
import com.moneyfarm.ui.InfoMediumCard;
import com.moneyfarm.ui.StickyCTAs;
import com.moneyfarm.ui.adapter.PageHeaderAdapter;
import io.sentry.protocol.Request;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntro.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u000e$%&'()*+,-./01B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u00062"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro;", "", "infoBar", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InfoBarData;", "header", "Lcom/moneyfarm/ui/adapter/PageHeaderAdapter$Model;", "sections", "", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Section;", "primaryCta", "Lcom/moneyfarm/ui/StickyCTAs$StickyCtaModel;", "secondaryCta", "<init>", "(Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InfoBarData;Lcom/moneyfarm/ui/adapter/PageHeaderAdapter$Model;Ljava/util/List;Lcom/moneyfarm/ui/StickyCTAs$StickyCtaModel;Lcom/moneyfarm/ui/StickyCTAs$StickyCtaModel;)V", "getInfoBar", "()Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InfoBarData;", "getHeader", "()Lcom/moneyfarm/ui/adapter/PageHeaderAdapter$Model;", "getSections", "()Ljava/util/List;", "getPrimaryCta", "()Lcom/moneyfarm/ui/StickyCTAs$StickyCtaModel;", "getSecondaryCta", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Section", "InfoBarData", "MarkdownSection", "MediumCardItem", "MediumCards", "HighlightMediumCards", "SmallCardItem", "SmallCards", "SmallCardsSlider", "Faqs", "Notifications", "Features", "InstrumentsCollection", "FeesTable", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ProductIntro {
    public static final int $stable = 8;
    private final PageHeaderAdapter.Model header;
    private final InfoBarData infoBar;
    private final StickyCTAs.StickyCtaModel primaryCta;
    private final StickyCTAs.StickyCtaModel secondaryCta;
    private final List<Section> sections;

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\n\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Section;", "", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Faqs;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Features;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$FeesTable;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$HighlightMediumCards;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InstrumentsCollection;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MarkdownSection;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCards;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Notifications;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$SmallCards;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$SmallCardsSlider;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface Section {
    }

    public static /* synthetic */ ProductIntro copy$default(ProductIntro productIntro, InfoBarData infoBarData, PageHeaderAdapter.Model model, List list, StickyCTAs.StickyCtaModel stickyCtaModel, StickyCTAs.StickyCtaModel stickyCtaModel2, int i, Object obj) {
        if ((i & 1) != 0) {
            infoBarData = productIntro.infoBar;
        }
        if ((i & 2) != 0) {
            model = productIntro.header;
        }
        if ((i & 4) != 0) {
            list = productIntro.sections;
        }
        if ((i & 8) != 0) {
            stickyCtaModel = productIntro.primaryCta;
        }
        if ((i & 16) != 0) {
            stickyCtaModel2 = productIntro.secondaryCta;
        }
        StickyCTAs.StickyCtaModel stickyCtaModel3 = stickyCtaModel2;
        List list2 = list;
        return productIntro.copy(infoBarData, model, list2, stickyCtaModel, stickyCtaModel3);
    }

    /* renamed from: component1, reason: from getter */
    public final InfoBarData getInfoBar() {
        return this.infoBar;
    }

    /* renamed from: component2, reason: from getter */
    public final PageHeaderAdapter.Model getHeader() {
        return this.header;
    }

    public final List<Section> component3() {
        return this.sections;
    }

    /* renamed from: component4, reason: from getter */
    public final StickyCTAs.StickyCtaModel getPrimaryCta() {
        return this.primaryCta;
    }

    /* renamed from: component5, reason: from getter */
    public final StickyCTAs.StickyCtaModel getSecondaryCta() {
        return this.secondaryCta;
    }

    public final ProductIntro copy(InfoBarData infoBar, PageHeaderAdapter.Model header, List<? extends Section> sections, StickyCTAs.StickyCtaModel primaryCta, StickyCTAs.StickyCtaModel secondaryCta) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(sections, "sections");
        return new ProductIntro(infoBar, header, sections, primaryCta, secondaryCta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductIntro)) {
            return false;
        }
        ProductIntro productIntro = (ProductIntro) other;
        return Intrinsics.areEqual(this.infoBar, productIntro.infoBar) && Intrinsics.areEqual(this.header, productIntro.header) && Intrinsics.areEqual(this.sections, productIntro.sections) && Intrinsics.areEqual(this.primaryCta, productIntro.primaryCta) && Intrinsics.areEqual(this.secondaryCta, productIntro.secondaryCta);
    }

    public int hashCode() {
        InfoBarData infoBarData = this.infoBar;
        int hashCode = (((((infoBarData == null ? 0 : infoBarData.hashCode()) * 31) + this.header.hashCode()) * 31) + this.sections.hashCode()) * 31;
        StickyCTAs.StickyCtaModel stickyCtaModel = this.primaryCta;
        int hashCode2 = (hashCode + (stickyCtaModel == null ? 0 : stickyCtaModel.hashCode())) * 31;
        StickyCTAs.StickyCtaModel stickyCtaModel2 = this.secondaryCta;
        return hashCode2 + (stickyCtaModel2 != null ? stickyCtaModel2.hashCode() : 0);
    }

    public String toString() {
        return "ProductIntro(infoBar=" + this.infoBar + ", header=" + this.header + ", sections=" + this.sections + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProductIntro(InfoBarData infoBarData, PageHeaderAdapter.Model header, List<? extends Section> sections, StickyCTAs.StickyCtaModel stickyCtaModel, StickyCTAs.StickyCtaModel stickyCtaModel2) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(sections, "sections");
        this.infoBar = infoBarData;
        this.header = header;
        this.sections = sections;
        this.primaryCta = stickyCtaModel;
        this.secondaryCta = stickyCtaModel2;
    }

    public /* synthetic */ ProductIntro(InfoBarData infoBarData, PageHeaderAdapter.Model model, List list, StickyCTAs.StickyCtaModel stickyCtaModel, StickyCTAs.StickyCtaModel stickyCtaModel2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(infoBarData, model, list, (i & 8) != 0 ? null : stickyCtaModel, (i & 16) != 0 ? null : stickyCtaModel2);
    }

    public final InfoBarData getInfoBar() {
        return this.infoBar;
    }

    public final PageHeaderAdapter.Model getHeader() {
        return this.header;
    }

    public final List<Section> getSections() {
        return this.sections;
    }

    public final StickyCTAs.StickyCtaModel getPrimaryCta() {
        return this.primaryCta;
    }

    public final StickyCTAs.StickyCtaModel getSecondaryCta() {
        return this.secondaryCta;
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InfoBarData;", "", "text", "", "style", "Lcom/moneyfarm/ds/components/InfoBar$Style;", "mode", "Lcom/moneyfarm/ds/components/InfoBar$Mode;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/components/InfoBar$Style;Lcom/moneyfarm/ds/components/InfoBar$Mode;)V", "getText", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/ds/components/InfoBar$Style;", "getMode", "()Lcom/moneyfarm/ds/components/InfoBar$Mode;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class InfoBarData {
        public static final int $stable = 8;
        private final InfoBar.Mode mode;
        private final InfoBar.Style style;
        private final String text;

        public static /* synthetic */ InfoBarData copy$default(InfoBarData infoBarData, String str, InfoBar.Style style, InfoBar.Mode mode, int i, Object obj) {
            if ((i & 1) != 0) {
                str = infoBarData.text;
            }
            if ((i & 2) != 0) {
                style = infoBarData.style;
            }
            if ((i & 4) != 0) {
                mode = infoBarData.mode;
            }
            return infoBarData.copy(str, style, mode);
        }

        /* renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: component2, reason: from getter */
        public final InfoBar.Style getStyle() {
            return this.style;
        }

        /* renamed from: component3, reason: from getter */
        public final InfoBar.Mode getMode() {
            return this.mode;
        }

        public final InfoBarData copy(String text, InfoBar.Style style, InfoBar.Mode mode) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(mode, "mode");
            return new InfoBarData(text, style, mode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InfoBarData)) {
                return false;
            }
            InfoBarData infoBarData = (InfoBarData) other;
            return Intrinsics.areEqual(this.text, infoBarData.text) && this.style == infoBarData.style && Intrinsics.areEqual(this.mode, infoBarData.mode);
        }

        public int hashCode() {
            return (((this.text.hashCode() * 31) + this.style.hashCode()) * 31) + this.mode.hashCode();
        }

        public String toString() {
            return "InfoBarData(text=" + this.text + ", style=" + this.style + ", mode=" + this.mode + ")";
        }

        public InfoBarData(String text, InfoBar.Style style, InfoBar.Mode mode) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.text = text;
            this.style = style;
            this.mode = mode;
        }

        public final InfoBar.Mode getMode() {
            return this.mode;
        }

        public final InfoBar.Style getStyle() {
            return this.style;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012:\b\u0002\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J;\u0010\u0016\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006HÆ\u0003J[\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032:\b\u0002\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010RC\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MarkdownSection;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Section;", "markdown", "", "infoFooterText", "infoFooterLinkHandler", "Lkotlin/Function2;", "Landroid/content/Context;", "Lkotlin/ParameterName;", "name", "context", "link", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "getMarkdown", "()Ljava/lang/String;", "getInfoFooterText", "getInfoFooterLinkHandler", "()Lkotlin/jvm/functions/Function2;", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001)BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003JX\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0006HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCardItem;", "", "title", "", "subtitle", "illustration", "", "cta", "Lcom/moneyfarm/ui/InfoMediumCard$CallToAction;", "cardListItems", "", "Lcom/moneyfarm/ui/InfoMediumCard$Item;", "footerItem", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCardItem$FooterItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/moneyfarm/ui/InfoMediumCard$CallToAction;Ljava/util/List;Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCardItem$FooterItem;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getIllustration", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCta", "()Lcom/moneyfarm/ui/InfoMediumCard$CallToAction;", "getCardListItems", "()Ljava/util/List;", "getFooterItem", "()Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCardItem$FooterItem;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/moneyfarm/ui/InfoMediumCard$CallToAction;Ljava/util/List;Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCardItem$FooterItem;)Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCardItem;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "FooterItem", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class MediumCardItem {
        public static final int $stable = 8;
        private final List<InfoMediumCard.Item> cardListItems;
        private final InfoMediumCard.CallToAction cta;
        private final FooterItem footerItem;
        private final Integer illustration;
        private final String subtitle;
        private final String title;

        public static /* synthetic */ MediumCardItem copy$default(MediumCardItem mediumCardItem, String str, String str2, Integer num, InfoMediumCard.CallToAction callToAction, List list, FooterItem footerItem, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mediumCardItem.title;
            }
            if ((i & 2) != 0) {
                str2 = mediumCardItem.subtitle;
            }
            if ((i & 4) != 0) {
                num = mediumCardItem.illustration;
            }
            if ((i & 8) != 0) {
                callToAction = mediumCardItem.cta;
            }
            if ((i & 16) != 0) {
                list = mediumCardItem.cardListItems;
            }
            if ((i & 32) != 0) {
                footerItem = mediumCardItem.footerItem;
            }
            List list2 = list;
            FooterItem footerItem2 = footerItem;
            return mediumCardItem.copy(str, str2, num, callToAction, list2, footerItem2);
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
        public final Integer getIllustration() {
            return this.illustration;
        }

        /* renamed from: component4, reason: from getter */
        public final InfoMediumCard.CallToAction getCta() {
            return this.cta;
        }

        public final List<InfoMediumCard.Item> component5() {
            return this.cardListItems;
        }

        /* renamed from: component6, reason: from getter */
        public final FooterItem getFooterItem() {
            return this.footerItem;
        }

        public final MediumCardItem copy(String title, String subtitle, Integer illustration, InfoMediumCard.CallToAction cta, List<InfoMediumCard.Item> cardListItems, FooterItem footerItem) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(cardListItems, "cardListItems");
            return new MediumCardItem(title, subtitle, illustration, cta, cardListItems, footerItem);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediumCardItem)) {
                return false;
            }
            MediumCardItem mediumCardItem = (MediumCardItem) other;
            return Intrinsics.areEqual(this.title, mediumCardItem.title) && Intrinsics.areEqual(this.subtitle, mediumCardItem.subtitle) && Intrinsics.areEqual(this.illustration, mediumCardItem.illustration) && Intrinsics.areEqual(this.cta, mediumCardItem.cta) && Intrinsics.areEqual(this.cardListItems, mediumCardItem.cardListItems) && Intrinsics.areEqual(this.footerItem, mediumCardItem.footerItem);
        }

        public int hashCode() {
            int hashCode = this.title.hashCode() * 31;
            String str = this.subtitle;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.illustration;
            int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            InfoMediumCard.CallToAction callToAction = this.cta;
            int hashCode4 = (((hashCode3 + (callToAction == null ? 0 : callToAction.hashCode())) * 31) + this.cardListItems.hashCode()) * 31;
            FooterItem footerItem = this.footerItem;
            return hashCode4 + (footerItem != null ? footerItem.hashCode() : 0);
        }

        public String toString() {
            return "MediumCardItem(title=" + this.title + ", subtitle=" + this.subtitle + ", illustration=" + this.illustration + ", cta=" + this.cta + ", cardListItems=" + this.cardListItems + ", footerItem=" + this.footerItem + ")";
        }

        public MediumCardItem(String title, String str, Integer num, InfoMediumCard.CallToAction callToAction, List<InfoMediumCard.Item> cardListItems, FooterItem footerItem) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(cardListItems, "cardListItems");
            this.title = title;
            this.subtitle = str;
            this.illustration = num;
            this.cta = callToAction;
            this.cardListItems = cardListItems;
            this.footerItem = footerItem;
        }

        public /* synthetic */ MediumCardItem(String str, String str2, Integer num, InfoMediumCard.CallToAction callToAction, List list, FooterItem footerItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : callToAction, list, (i & 32) != 0 ? null : footerItem);
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final Integer getIllustration() {
            return this.illustration;
        }

        public final InfoMediumCard.CallToAction getCta() {
            return this.cta;
        }

        public final List<InfoMediumCard.Item> getCardListItems() {
            return this.cardListItems;
        }

        public final FooterItem getFooterItem() {
            return this.footerItem;
        }

        /* compiled from: ProductIntro.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCardItem$FooterItem;", "", "PlainText", "SmallCard", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCardItem$FooterItem$PlainText;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCardItem$FooterItem$SmallCard;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public interface FooterItem {

            /* compiled from: ProductIntro.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCardItem$FooterItem$PlainText;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCardItem$FooterItem;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class PlainText implements FooterItem {
                public static final int $stable = 0;
                private final String text;

                public static /* synthetic */ PlainText copy$default(PlainText plainText, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = plainText.text;
                    }
                    return plainText.copy(str);
                }

                /* renamed from: component1, reason: from getter */
                public final String getText() {
                    return this.text;
                }

                public final PlainText copy(String text) {
                    Intrinsics.checkNotNullParameter(text, "text");
                    return new PlainText(text);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof PlainText) && Intrinsics.areEqual(this.text, ((PlainText) other).text);
                }

                public int hashCode() {
                    return this.text.hashCode();
                }

                public String toString() {
                    return "PlainText(text=" + this.text + ")";
                }

                public PlainText(String text) {
                    Intrinsics.checkNotNullParameter(text, "text");
                    this.text = text;
                }

                public final String getText() {
                    return this.text;
                }
            }

            /* compiled from: ProductIntro.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCardItem$FooterItem$SmallCard;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCardItem$FooterItem;", "item", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$SmallCardItem;", "<init>", "(Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$SmallCardItem;)V", "getItem", "()Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$SmallCardItem;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class SmallCard implements FooterItem {
                public static final int $stable = 8;
                private final SmallCardItem item;

                public static /* synthetic */ SmallCard copy$default(SmallCard smallCard, SmallCardItem smallCardItem, int i, Object obj) {
                    if ((i & 1) != 0) {
                        smallCardItem = smallCard.item;
                    }
                    return smallCard.copy(smallCardItem);
                }

                /* renamed from: component1, reason: from getter */
                public final SmallCardItem getItem() {
                    return this.item;
                }

                public final SmallCard copy(SmallCardItem item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    return new SmallCard(item);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof SmallCard) && Intrinsics.areEqual(this.item, ((SmallCard) other).item);
                }

                public int hashCode() {
                    return this.item.hashCode();
                }

                public String toString() {
                    return "SmallCard(item=" + this.item + ")";
                }

                public SmallCard(SmallCardItem item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    this.item = item;
                }

                public final SmallCardItem getItem() {
                    return this.item;
                }
            }
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCards;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Section;", "header", "", "cards", "", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCardItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getHeader", "()Ljava/lang/String;", "getCards", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class MediumCards implements Section {
        public static final int $stable = 8;
        private final List<MediumCardItem> cards;
        private final String header;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MediumCards copy$default(MediumCards mediumCards, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mediumCards.header;
            }
            if ((i & 2) != 0) {
                list = mediumCards.cards;
            }
            return mediumCards.copy(str, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        public final List<MediumCardItem> component2() {
            return this.cards;
        }

        public final MediumCards copy(String header, List<MediumCardItem> cards) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(cards, "cards");
            return new MediumCards(header, cards);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediumCards)) {
                return false;
            }
            MediumCards mediumCards = (MediumCards) other;
            return Intrinsics.areEqual(this.header, mediumCards.header) && Intrinsics.areEqual(this.cards, mediumCards.cards);
        }

        public int hashCode() {
            return (this.header.hashCode() * 31) + this.cards.hashCode();
        }

        public String toString() {
            return "MediumCards(header=" + this.header + ", cards=" + this.cards + ")";
        }

        public MediumCards(String header, List<MediumCardItem> cards) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(cards, "cards");
            this.header = header;
            this.cards = cards;
        }

        public final List<MediumCardItem> getCards() {
            return this.cards;
        }

        public final String getHeader() {
            return this.header;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$HighlightMediumCards;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Section;", "header", "", "cards", "", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getHeader", "()Ljava/lang/String;", "getCards", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class HighlightMediumCards implements Section {
        public static final int $stable = 8;
        private final List<Object> cards;
        private final String header;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HighlightMediumCards copy$default(HighlightMediumCards highlightMediumCards, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = highlightMediumCards.header;
            }
            if ((i & 2) != 0) {
                list = highlightMediumCards.cards;
            }
            return highlightMediumCards.copy(str, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        public final List<Object> component2() {
            return this.cards;
        }

        public final HighlightMediumCards copy(String header, List<? extends Object> cards) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(cards, "cards");
            return new HighlightMediumCards(header, cards);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HighlightMediumCards)) {
                return false;
            }
            HighlightMediumCards highlightMediumCards = (HighlightMediumCards) other;
            return Intrinsics.areEqual(this.header, highlightMediumCards.header) && Intrinsics.areEqual(this.cards, highlightMediumCards.cards);
        }

        public int hashCode() {
            return (this.header.hashCode() * 31) + this.cards.hashCode();
        }

        public String toString() {
            return "HighlightMediumCards(header=" + this.header + ", cards=" + this.cards + ")";
        }

        public HighlightMediumCards(String header, List<? extends Object> cards) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(cards, "cards");
            this.header = header;
            this.cards = cards;
            List<? extends Object> list = cards;
            if ((list instanceof Collection) && list.isEmpty()) {
                return;
            }
            for (Object obj : list) {
                if (!(obj instanceof MediumCardItem) && !(obj instanceof ActionCardRow)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
        }

        public final List<Object> getCards() {
            return this.cards;
        }

        public final String getHeader() {
            return this.header;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$SmallCardItem;", "", "title", "", "text", "illustration", "", "ctaText", "ctaAction", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Landroid/view/View$OnClickListener;)V", "getTitle", "()Ljava/lang/String;", "getText", "getIllustration", "()I", "getCtaText", "getCtaAction", "()Landroid/view/View$OnClickListener;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SmallCardItem {
        public static final int $stable = 8;
        private final View.OnClickListener ctaAction;
        private final String ctaText;
        private final int illustration;
        private final String text;
        private final String title;

        public static /* synthetic */ SmallCardItem copy$default(SmallCardItem smallCardItem, String str, String str2, int i, String str3, View.OnClickListener onClickListener, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = smallCardItem.title;
            }
            if ((i2 & 2) != 0) {
                str2 = smallCardItem.text;
            }
            if ((i2 & 4) != 0) {
                i = smallCardItem.illustration;
            }
            if ((i2 & 8) != 0) {
                str3 = smallCardItem.ctaText;
            }
            if ((i2 & 16) != 0) {
                onClickListener = smallCardItem.ctaAction;
            }
            View.OnClickListener onClickListener2 = onClickListener;
            int i3 = i;
            return smallCardItem.copy(str, str2, i3, str3, onClickListener2);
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
        public final String getCtaText() {
            return this.ctaText;
        }

        /* renamed from: component5, reason: from getter */
        public final View.OnClickListener getCtaAction() {
            return this.ctaAction;
        }

        public final SmallCardItem copy(String title, String text, int illustration, String ctaText, View.OnClickListener ctaAction) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new SmallCardItem(title, text, illustration, ctaText, ctaAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SmallCardItem)) {
                return false;
            }
            SmallCardItem smallCardItem = (SmallCardItem) other;
            return Intrinsics.areEqual(this.title, smallCardItem.title) && Intrinsics.areEqual(this.text, smallCardItem.text) && this.illustration == smallCardItem.illustration && Intrinsics.areEqual(this.ctaText, smallCardItem.ctaText) && Intrinsics.areEqual(this.ctaAction, smallCardItem.ctaAction);
        }

        public int hashCode() {
            int hashCode = this.title.hashCode() * 31;
            String str = this.text;
            int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.illustration)) * 31;
            String str2 = this.ctaText;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            View.OnClickListener onClickListener = this.ctaAction;
            return hashCode3 + (onClickListener != null ? onClickListener.hashCode() : 0);
        }

        public String toString() {
            return "SmallCardItem(title=" + this.title + ", text=" + this.text + ", illustration=" + this.illustration + ", ctaText=" + this.ctaText + ", ctaAction=" + this.ctaAction + ")";
        }

        public SmallCardItem(String title, String str, int i, String str2, View.OnClickListener onClickListener) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
            this.text = str;
            this.illustration = i;
            this.ctaText = str2;
            this.ctaAction = onClickListener;
        }

        public /* synthetic */ SmallCardItem(String str, String str2, int i, String str3, View.OnClickListener onClickListener, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : str2, i, str3, onClickListener);
        }

        public final View.OnClickListener getCtaAction() {
            return this.ctaAction;
        }

        public final String getCtaText() {
            return this.ctaText;
        }

        public final int getIllustration() {
            return this.illustration;
        }

        public final String getText() {
            return this.text;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$SmallCards;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Section;", "header", "", "cards", "", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$SmallCardItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getHeader", "()Ljava/lang/String;", "getCards", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SmallCards implements Section {
        public static final int $stable = 8;
        private final List<SmallCardItem> cards;
        private final String header;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SmallCards copy$default(SmallCards smallCards, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = smallCards.header;
            }
            if ((i & 2) != 0) {
                list = smallCards.cards;
            }
            return smallCards.copy(str, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        public final List<SmallCardItem> component2() {
            return this.cards;
        }

        public final SmallCards copy(String header, List<SmallCardItem> cards) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(cards, "cards");
            return new SmallCards(header, cards);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SmallCards)) {
                return false;
            }
            SmallCards smallCards = (SmallCards) other;
            return Intrinsics.areEqual(this.header, smallCards.header) && Intrinsics.areEqual(this.cards, smallCards.cards);
        }

        public int hashCode() {
            return (this.header.hashCode() * 31) + this.cards.hashCode();
        }

        public String toString() {
            return "SmallCards(header=" + this.header + ", cards=" + this.cards + ")";
        }

        public SmallCards(String header, List<SmallCardItem> cards) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(cards, "cards");
            this.header = header;
            this.cards = cards;
        }

        public final List<SmallCardItem> getCards() {
            return this.cards;
        }

        public final String getHeader() {
            return this.header;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$SmallCardsSlider;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Section;", "header", "", "cards", "", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$SmallCardItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getHeader", "()Ljava/lang/String;", "getCards", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SmallCardsSlider implements Section {
        public static final int $stable = 8;
        private final List<SmallCardItem> cards;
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

        public final List<SmallCardItem> component2() {
            return this.cards;
        }

        public final SmallCardsSlider copy(String header, List<SmallCardItem> cards) {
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

        public SmallCardsSlider(String header, List<SmallCardItem> cards) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(cards, "cards");
            this.header = header;
            this.cards = cards;
        }

        public final List<SmallCardItem> getCards() {
            return this.cards;
        }

        public final String getHeader() {
            return this.header;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Faqs;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Section;", "header", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/ui/FaqList$Item;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getHeader", "()Ljava/lang/String;", "getEntries", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Faqs implements Section {
        public static final int $stable = 8;
        private final List<FaqList.Item> entries;
        private final String header;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Faqs copy$default(Faqs faqs, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = faqs.header;
            }
            if ((i & 2) != 0) {
                list = faqs.entries;
            }
            return faqs.copy(str, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        public final List<FaqList.Item> component2() {
            return this.entries;
        }

        public final Faqs copy(String header, List<? extends FaqList.Item> entries) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(entries, "entries");
            return new Faqs(header, entries);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Faqs)) {
                return false;
            }
            Faqs faqs = (Faqs) other;
            return Intrinsics.areEqual(this.header, faqs.header) && Intrinsics.areEqual(this.entries, faqs.entries);
        }

        public int hashCode() {
            return (this.header.hashCode() * 31) + this.entries.hashCode();
        }

        public String toString() {
            return "Faqs(header=" + this.header + ", entries=" + this.entries + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Faqs(String header, List<? extends FaqList.Item> entries) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.header = header;
            this.entries = entries;
        }

        public final List<FaqList.Item> getEntries() {
            return this.entries;
        }

        public final String getHeader() {
            return this.header;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Notifications;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Section;", "notifications", "", "Lcom/moneyfarm/sections/dashboard/shared/models/AlertRow;", "<init>", "(Ljava/util/List;)V", "getNotifications", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Notifications implements Section {
        public static final int $stable = 8;
        private final List<AlertRow> notifications;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Notifications copy$default(Notifications notifications, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = notifications.notifications;
            }
            return notifications.copy(list);
        }

        public final List<AlertRow> component1() {
            return this.notifications;
        }

        public final Notifications copy(List<AlertRow> notifications) {
            Intrinsics.checkNotNullParameter(notifications, "notifications");
            return new Notifications(notifications);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Notifications) && Intrinsics.areEqual(this.notifications, ((Notifications) other).notifications);
        }

        public int hashCode() {
            return this.notifications.hashCode();
        }

        public String toString() {
            return "Notifications(notifications=" + this.notifications + ")";
        }

        public Notifications(List<AlertRow> notifications) {
            Intrinsics.checkNotNullParameter(notifications, "notifications");
            this.notifications = notifications;
        }

        public final List<AlertRow> getNotifications() {
            return this.notifications;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Features;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Section;", "header", "", "items", "", "Lcom/moneyfarm/ui/FeatureList$Item;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getHeader", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Features implements Section {
        public static final int $stable = 8;
        private final String header;
        private final List<FeatureList.Item> items;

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

        public final List<FeatureList.Item> component2() {
            return this.items;
        }

        public final Features copy(String header, List<FeatureList.Item> items) {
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

        public Features(String header, List<FeatureList.Item> items) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(items, "items");
            this.header = header;
            this.items = items;
        }

        public final String getHeader() {
            return this.header;
        }

        public final List<FeatureList.Item> getItems() {
            return this.items;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InstrumentsCollection;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Section;", "product", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "collectionUIModel", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection;", "<init>", "(Lcom/moneyfarm/domain/entities/product/XOProductEntity;Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection;)V", "getProduct", "()Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "getCollectionUIModel", "()Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class InstrumentsCollection implements Section {
        public static final int $stable = 8;
        private final XODiscoveryHomeUIModel.SectionUIModel.SingleCollection collectionUIModel;
        private final XOProductEntity product;

        public static /* synthetic */ InstrumentsCollection copy$default(InstrumentsCollection instrumentsCollection, XOProductEntity xOProductEntity, XODiscoveryHomeUIModel.SectionUIModel.SingleCollection singleCollection, int i, Object obj) {
            if ((i & 1) != 0) {
                xOProductEntity = instrumentsCollection.product;
            }
            if ((i & 2) != 0) {
                singleCollection = instrumentsCollection.collectionUIModel;
            }
            return instrumentsCollection.copy(xOProductEntity, singleCollection);
        }

        /* renamed from: component1, reason: from getter */
        public final XOProductEntity getProduct() {
            return this.product;
        }

        /* renamed from: component2, reason: from getter */
        public final XODiscoveryHomeUIModel.SectionUIModel.SingleCollection getCollectionUIModel() {
            return this.collectionUIModel;
        }

        public final InstrumentsCollection copy(XOProductEntity product, XODiscoveryHomeUIModel.SectionUIModel.SingleCollection collectionUIModel) {
            Intrinsics.checkNotNullParameter(product, "product");
            return new InstrumentsCollection(product, collectionUIModel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstrumentsCollection)) {
                return false;
            }
            InstrumentsCollection instrumentsCollection = (InstrumentsCollection) other;
            return this.product == instrumentsCollection.product && Intrinsics.areEqual(this.collectionUIModel, instrumentsCollection.collectionUIModel);
        }

        public int hashCode() {
            int hashCode = this.product.hashCode() * 31;
            XODiscoveryHomeUIModel.SectionUIModel.SingleCollection singleCollection = this.collectionUIModel;
            return hashCode + (singleCollection == null ? 0 : singleCollection.hashCode());
        }

        public String toString() {
            return "InstrumentsCollection(product=" + this.product + ", collectionUIModel=" + this.collectionUIModel + ")";
        }

        public InstrumentsCollection(XOProductEntity product, XODiscoveryHomeUIModel.SectionUIModel.SingleCollection singleCollection) {
            Intrinsics.checkNotNullParameter(product, "product");
            this.product = product;
            this.collectionUIModel = singleCollection;
        }

        public final XODiscoveryHomeUIModel.SectionUIModel.SingleCollection getCollectionUIModel() {
            return this.collectionUIModel;
        }

        public final XOProductEntity getProduct() {
            return this.product;
        }
    }

    /* compiled from: ProductIntro.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$FeesTable;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Section;", "header", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$FeesTable$Entry;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getHeader", "()Ljava/lang/String;", "getEntries", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "Entry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$FeesTable$Entry;", "", "title", "", "subtitle", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getValue", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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
}
