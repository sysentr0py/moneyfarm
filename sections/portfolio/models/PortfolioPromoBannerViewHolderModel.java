package com.moneyfarm.sections.portfolio.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.ui.models.ImageModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPromoBannerViewHolderModel.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioPromoBannerViewHolderModel;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "content", "Lcom/moneyfarm/sections/portfolio/models/PortfolioPromoBannerViewHolderModel$Content;", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Lcom/moneyfarm/sections/portfolio/models/PortfolioPromoBannerViewHolderModel$Content;)V", "getContent", "()Lcom/moneyfarm/sections/portfolio/models/PortfolioPromoBannerViewHolderModel$Content;", "Content", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioPromoBannerViewHolderModel extends AbsPortfolioViewHolderModel {
    public static final int $stable = 8;
    private final Content content;

    public /* synthetic */ PortfolioPromoBannerViewHolderModel(ViewHolderState viewHolderState, Content content, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i & 2) != 0 ? null : content);
    }

    public final Content getContent() {
        return this.content;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioPromoBannerViewHolderModel(ViewHolderState state, Content content) {
        super(state, AbsPortfolioViewHolderModel.Weight.PromoBanner, "promo-banner", PortfolioDetailCardType.PromoBanner, null, null, null);
        Intrinsics.checkNotNullParameter(state, "state");
        this.content = content;
    }

    /* compiled from: PortfolioPromoBannerViewHolderModel.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u000fJ\u0010\u0010\u001a\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u001d\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u000fJ\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JX\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006+"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioPromoBannerViewHolderModel$Content;", "", "title", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "description", "image", "Lcom/moneyfarm/ui/models/ImageModel;", "ctaLabel", "onCtaClick", "Lkotlin/Function0;", "", "onDismissBanner", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ui/models/ImageModel;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getDescription-JxLJQgU", "getImage", "()Lcom/moneyfarm/ui/models/ImageModel;", "getCtaLabel-JxLJQgU", "getOnCtaClick", "()Lkotlin/jvm/functions/Function0;", "getOnDismissBanner", "component1", "component1-JxLJQgU", "component2", "component2-JxLJQgU", "component3", "component4", "component4-JxLJQgU", "component5", "component6", "copy", "copy-fsnfZN8", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ui/models/ImageModel;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lcom/moneyfarm/sections/portfolio/models/PortfolioPromoBannerViewHolderModel$Content;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Content {
        public static final int $stable = 8;
        private final String ctaLabel;
        private final String description;
        private final ImageModel image;
        private final Function0<Unit> onCtaClick;
        private final Function0<Unit> onDismissBanner;
        private final String title;

        public /* synthetic */ Content(String str, String str2, ImageModel imageModel, String str3, Function0 function0, Function0 function02, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, imageModel, str3, function0, function02);
        }

        /* renamed from: copy-fsnfZN8$default, reason: not valid java name */
        public static /* synthetic */ Content m20345copyfsnfZN8$default(Content content, String str, String str2, ImageModel imageModel, String str3, Function0 function0, Function0 function02, int i, Object obj) {
            if ((i & 1) != 0) {
                str = content.title;
            }
            if ((i & 2) != 0) {
                str2 = content.description;
            }
            if ((i & 4) != 0) {
                imageModel = content.image;
            }
            if ((i & 8) != 0) {
                str3 = content.ctaLabel;
            }
            if ((i & 16) != 0) {
                function0 = content.onCtaClick;
            }
            if ((i & 32) != 0) {
                function02 = content.onDismissBanner;
            }
            Function0 function03 = function0;
            Function0 function04 = function02;
            return content.m20349copyfsnfZN8(str, str2, imageModel, str3, function03, function04);
        }

        /* renamed from: component1-JxLJQgU, reason: not valid java name and from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2-JxLJQgU, reason: not valid java name and from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: component3, reason: from getter */
        public final ImageModel getImage() {
            return this.image;
        }

        /* renamed from: component4-JxLJQgU, reason: not valid java name and from getter */
        public final String getCtaLabel() {
            return this.ctaLabel;
        }

        public final Function0<Unit> component5() {
            return this.onCtaClick;
        }

        public final Function0<Unit> component6() {
            return this.onDismissBanner;
        }

        /* renamed from: copy-fsnfZN8, reason: not valid java name */
        public final Content m20349copyfsnfZN8(String title, String description, ImageModel image, String ctaLabel, Function0<Unit> onCtaClick, Function0<Unit> onDismissBanner) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(image, "image");
            Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
            Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
            Intrinsics.checkNotNullParameter(onDismissBanner, "onDismissBanner");
            return new Content(title, description, image, ctaLabel, onCtaClick, onDismissBanner, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return MfSSmithersKey.m12706equalsimpl0(this.title, content.title) && MfSSmithersKey.m12706equalsimpl0(this.description, content.description) && Intrinsics.areEqual(this.image, content.image) && MfSSmithersKey.m12706equalsimpl0(this.ctaLabel, content.ctaLabel) && Intrinsics.areEqual(this.onCtaClick, content.onCtaClick) && Intrinsics.areEqual(this.onDismissBanner, content.onDismissBanner);
        }

        public int hashCode() {
            return (((((((((MfSSmithersKey.m12707hashCodeimpl(this.title) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.description)) * 31) + this.image.hashCode()) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.ctaLabel)) * 31) + this.onCtaClick.hashCode()) * 31) + this.onDismissBanner.hashCode();
        }

        public String toString() {
            return "Content(title=" + MfSSmithersKey.m12708toStringimpl(this.title) + ", description=" + MfSSmithersKey.m12708toStringimpl(this.description) + ", image=" + this.image + ", ctaLabel=" + MfSSmithersKey.m12708toStringimpl(this.ctaLabel) + ", onCtaClick=" + this.onCtaClick + ", onDismissBanner=" + this.onDismissBanner + ")";
        }

        private Content(String title, String description, ImageModel image, String ctaLabel, Function0<Unit> onCtaClick, Function0<Unit> onDismissBanner) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(image, "image");
            Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
            Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
            Intrinsics.checkNotNullParameter(onDismissBanner, "onDismissBanner");
            this.title = title;
            this.description = description;
            this.image = image;
            this.ctaLabel = ctaLabel;
            this.onCtaClick = onCtaClick;
            this.onDismissBanner = onDismissBanner;
        }

        /* renamed from: getCtaLabel-JxLJQgU, reason: not valid java name */
        public final String m20350getCtaLabelJxLJQgU() {
            return this.ctaLabel;
        }

        /* renamed from: getDescription-JxLJQgU, reason: not valid java name */
        public final String m20351getDescriptionJxLJQgU() {
            return this.description;
        }

        public final ImageModel getImage() {
            return this.image;
        }

        public final Function0<Unit> getOnCtaClick() {
            return this.onCtaClick;
        }

        public final Function0<Unit> getOnDismissBanner() {
            return this.onDismissBanner;
        }

        /* renamed from: getTitle-JxLJQgU, reason: not valid java name */
        public final String m20352getTitleJxLJQgU() {
            return this.title;
        }
    }
}
