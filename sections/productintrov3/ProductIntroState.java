package com.moneyfarm.sections.productintrov3;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.productintrov3.model.ProductIntro;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroState.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\nHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015¨\u00061"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/ProductIntroState;", "", "toolbarTitle", "", "toolbarContactUsClick", "Lkotlin/Function0;", "", "infoBarText", "headerTitle", "headerIllustration", "", "sections", "", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$Section;", "primaryCta", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$CtaModel;", "secondaryCta", "ctaHint", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$CtaModel;Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$CtaModel;Ljava/lang/String;)V", "getToolbarTitle", "()Ljava/lang/String;", "getToolbarContactUsClick", "()Lkotlin/jvm/functions/Function0;", "getInfoBarText", "getHeaderTitle", "getHeaderIllustration", "()I", "getSections", "()Ljava/util/List;", "getPrimaryCta", "()Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$CtaModel;", "getSecondaryCta", "getCtaHint", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ProductIntroState {
    public static final int $stable = 8;
    private final String ctaHint;
    private final int headerIllustration;
    private final String headerTitle;
    private final String infoBarText;
    private final ProductIntro.CtaModel primaryCta;
    private final ProductIntro.CtaModel secondaryCta;
    private final List<ProductIntro.Section> sections;
    private final Function0<Unit> toolbarContactUsClick;
    private final String toolbarTitle;

    public static /* synthetic */ ProductIntroState copy$default(ProductIntroState productIntroState, String str, Function0 function0, String str2, String str3, int i, List list, ProductIntro.CtaModel ctaModel, ProductIntro.CtaModel ctaModel2, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = productIntroState.toolbarTitle;
        }
        if ((i2 & 2) != 0) {
            function0 = productIntroState.toolbarContactUsClick;
        }
        if ((i2 & 4) != 0) {
            str2 = productIntroState.infoBarText;
        }
        if ((i2 & 8) != 0) {
            str3 = productIntroState.headerTitle;
        }
        if ((i2 & 16) != 0) {
            i = productIntroState.headerIllustration;
        }
        if ((i2 & 32) != 0) {
            list = productIntroState.sections;
        }
        if ((i2 & 64) != 0) {
            ctaModel = productIntroState.primaryCta;
        }
        if ((i2 & 128) != 0) {
            ctaModel2 = productIntroState.secondaryCta;
        }
        if ((i2 & 256) != 0) {
            str4 = productIntroState.ctaHint;
        }
        ProductIntro.CtaModel ctaModel3 = ctaModel2;
        String str5 = str4;
        List list2 = list;
        ProductIntro.CtaModel ctaModel4 = ctaModel;
        int i3 = i;
        String str6 = str2;
        return productIntroState.copy(str, function0, str6, str3, i3, list2, ctaModel4, ctaModel3, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    public final Function0<Unit> component2() {
        return this.toolbarContactUsClick;
    }

    /* renamed from: component3, reason: from getter */
    public final String getInfoBarText() {
        return this.infoBarText;
    }

    /* renamed from: component4, reason: from getter */
    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    /* renamed from: component5, reason: from getter */
    public final int getHeaderIllustration() {
        return this.headerIllustration;
    }

    public final List<ProductIntro.Section> component6() {
        return this.sections;
    }

    /* renamed from: component7, reason: from getter */
    public final ProductIntro.CtaModel getPrimaryCta() {
        return this.primaryCta;
    }

    /* renamed from: component8, reason: from getter */
    public final ProductIntro.CtaModel getSecondaryCta() {
        return this.secondaryCta;
    }

    /* renamed from: component9, reason: from getter */
    public final String getCtaHint() {
        return this.ctaHint;
    }

    public final ProductIntroState copy(String toolbarTitle, Function0<Unit> toolbarContactUsClick, String infoBarText, String headerTitle, int headerIllustration, List<? extends ProductIntro.Section> sections, ProductIntro.CtaModel primaryCta, ProductIntro.CtaModel secondaryCta, String ctaHint) {
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(toolbarContactUsClick, "toolbarContactUsClick");
        Intrinsics.checkNotNullParameter(infoBarText, "infoBarText");
        Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
        Intrinsics.checkNotNullParameter(sections, "sections");
        return new ProductIntroState(toolbarTitle, toolbarContactUsClick, infoBarText, headerTitle, headerIllustration, sections, primaryCta, secondaryCta, ctaHint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductIntroState)) {
            return false;
        }
        ProductIntroState productIntroState = (ProductIntroState) other;
        return Intrinsics.areEqual(this.toolbarTitle, productIntroState.toolbarTitle) && Intrinsics.areEqual(this.toolbarContactUsClick, productIntroState.toolbarContactUsClick) && Intrinsics.areEqual(this.infoBarText, productIntroState.infoBarText) && Intrinsics.areEqual(this.headerTitle, productIntroState.headerTitle) && this.headerIllustration == productIntroState.headerIllustration && Intrinsics.areEqual(this.sections, productIntroState.sections) && Intrinsics.areEqual(this.primaryCta, productIntroState.primaryCta) && Intrinsics.areEqual(this.secondaryCta, productIntroState.secondaryCta) && Intrinsics.areEqual(this.ctaHint, productIntroState.ctaHint);
    }

    public int hashCode() {
        int hashCode = ((((((((((this.toolbarTitle.hashCode() * 31) + this.toolbarContactUsClick.hashCode()) * 31) + this.infoBarText.hashCode()) * 31) + this.headerTitle.hashCode()) * 31) + Integer.hashCode(this.headerIllustration)) * 31) + this.sections.hashCode()) * 31;
        ProductIntro.CtaModel ctaModel = this.primaryCta;
        int hashCode2 = (hashCode + (ctaModel == null ? 0 : ctaModel.hashCode())) * 31;
        ProductIntro.CtaModel ctaModel2 = this.secondaryCta;
        int hashCode3 = (hashCode2 + (ctaModel2 == null ? 0 : ctaModel2.hashCode())) * 31;
        String str = this.ctaHint;
        return hashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ProductIntroState(toolbarTitle=" + this.toolbarTitle + ", toolbarContactUsClick=" + this.toolbarContactUsClick + ", infoBarText=" + this.infoBarText + ", headerTitle=" + this.headerTitle + ", headerIllustration=" + this.headerIllustration + ", sections=" + this.sections + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", ctaHint=" + this.ctaHint + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProductIntroState(String toolbarTitle, Function0<Unit> toolbarContactUsClick, String infoBarText, String headerTitle, int i, List<? extends ProductIntro.Section> sections, ProductIntro.CtaModel ctaModel, ProductIntro.CtaModel ctaModel2, String str) {
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(toolbarContactUsClick, "toolbarContactUsClick");
        Intrinsics.checkNotNullParameter(infoBarText, "infoBarText");
        Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
        Intrinsics.checkNotNullParameter(sections, "sections");
        this.toolbarTitle = toolbarTitle;
        this.toolbarContactUsClick = toolbarContactUsClick;
        this.infoBarText = infoBarText;
        this.headerTitle = headerTitle;
        this.headerIllustration = i;
        this.sections = sections;
        this.primaryCta = ctaModel;
        this.secondaryCta = ctaModel2;
        this.ctaHint = str;
    }

    public /* synthetic */ ProductIntroState(String str, Function0 function0, String str2, String str3, int i, List list, ProductIntro.CtaModel ctaModel, ProductIntro.CtaModel ctaModel2, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function0, str2, str3, i, list, (i2 & 64) != 0 ? null : ctaModel, (i2 & 128) != 0 ? null : ctaModel2, (i2 & 256) != 0 ? null : str4);
    }

    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    public final Function0<Unit> getToolbarContactUsClick() {
        return this.toolbarContactUsClick;
    }

    public final String getInfoBarText() {
        return this.infoBarText;
    }

    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    public final int getHeaderIllustration() {
        return this.headerIllustration;
    }

    public final List<ProductIntro.Section> getSections() {
        return this.sections;
    }

    public final ProductIntro.CtaModel getPrimaryCta() {
        return this.primaryCta;
    }

    public final ProductIntro.CtaModel getSecondaryCta() {
        return this.secondaryCta;
    }

    public final String getCtaHint() {
        return this.ctaHint;
    }
}
