package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.chip.ChipGroup;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.databinding.UiComponentDetailedCardBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.dashboard.shared.viewholders.DashboardViewHolderExtensionsKt;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DetailedCard.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r\"\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0016\u001a\u00020\u000b2\b\b\u0001\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ui/DetailedCard;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/moneyfarm/databinding/UiComponentDetailedCardBinding;", "setTags", "", "tags", "", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "([Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;)V", "setTitle", "title", "", "setText", "text", "setFooter", "setIllustration", "illustrationRes", "", "setCta", "cta", "Lcom/moneyfarm/ui/DetailedCard$Cta;", "Cta", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class DetailedCard extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentDetailedCardBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DetailedCard(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailedCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentDetailedCardBinding inflate = UiComponentDetailedCardBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        setTags(new UiModelTag[0]);
        setTitle(null);
        setText(null);
        setFooter(null);
        setIllustration(0);
        setCta(null);
    }

    public /* synthetic */ DetailedCard(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void setTags(UiModelTag... tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        ChipGroup chipGroup = this.binding.detailedCardTags;
        chipGroup.removeAllViews();
        Intrinsics.checkNotNull(chipGroup);
        for (UiModelTag uiModelTag : tags) {
            DashboardViewHolderExtensionsKt.addTag(chipGroup, uiModelTag);
        }
        chipGroup.setVisibility(chipGroup.getChildCount() != 0 ? 0 : 8);
    }

    public final void setTitle(CharSequence title) {
        TextView detailedCardTitle = this.binding.detailedCardTitle;
        Intrinsics.checkNotNullExpressionValue(detailedCardTitle, "detailedCardTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(detailedCardTitle, title);
    }

    public final void setText(CharSequence text) {
        TextView detailedCardText = this.binding.detailedCardText;
        Intrinsics.checkNotNullExpressionValue(detailedCardText, "detailedCardText");
        DSExtensionsKt.setTextAndHideIfEmpty(detailedCardText, text);
    }

    public final void setFooter(CharSequence text) {
        TextView detailedCardFooter = this.binding.detailedCardFooter;
        Intrinsics.checkNotNullExpressionValue(detailedCardFooter, "detailedCardFooter");
        DSExtensionsKt.setTextAndHideIfEmpty(detailedCardFooter, text);
    }

    public final void setIllustration(int illustrationRes) {
        ImageView detailedCardIllustration = this.binding.detailedCardIllustration;
        Intrinsics.checkNotNullExpressionValue(detailedCardIllustration, "detailedCardIllustration");
        isNotAttached.setImageResourceAndHideIfEmpty(detailedCardIllustration, illustrationRes);
    }

    public final void setCta(Cta cta) {
        FrameLayout frameLayout = this.binding.detailedCardCtaContainer;
        frameLayout.removeAllViews();
        LinkSimple linkSimple = null;
        if (cta instanceof Cta.Primary) {
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ButtonSimple buttonSimple = new ButtonSimple(context, null, 0, 6, null);
            Cta.Primary primary = (Cta.Primary) cta;
            ButtonSimple.setText$default(buttonSimple, primary.getLabel(), false, 2, null);
            buttonSimple.setStyle(ButtonSimple.Style.PrimarySmall.INSTANCE);
            final Function1<View, Unit> onClick = primary.getOnClick();
            buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.DetailedCard$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function1.this.invoke(view);
                }
            });
            buttonSimple.setLayoutParams(new ViewGroup.LayoutParams(primary.getFullWidth() ? -1 : -2, -2));
            linkSimple = buttonSimple;
        } else if (cta instanceof Cta.Link) {
            Context context2 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            LinkSimple linkSimple2 = new LinkSimple(context2);
            Cta.Link link = (Cta.Link) cta;
            linkSimple2.setText(link.getLabel());
            linkSimple2.setStyle(LinkStyle.Normal);
            final Function1<View, Unit> onClick2 = link.getOnClick();
            linkSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.DetailedCard$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function1.this.invoke(view);
                }
            });
            linkSimple = linkSimple2;
        }
        if (linkSimple != null) {
            frameLayout.addView(linkSimple);
        }
        Intrinsics.checkNotNull(frameLayout);
        frameLayout.setVisibility(frameLayout.getChildCount() != 0 ? 0 : 8);
    }

    /* compiled from: DetailedCard.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB%\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/ui/DetailedCard$Cta;", "", "label", "", "onClick", "Lkotlin/Function1;", "Landroid/view/View;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getLabel", "()Ljava/lang/String;", "getOnClick", "()Lkotlin/jvm/functions/Function1;", "Primary", HttpHeaders.LINK, "Lcom/moneyfarm/ui/DetailedCard$Cta$Link;", "Lcom/moneyfarm/ui/DetailedCard$Cta$Primary;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static abstract class Cta {
        public static final int $stable = 0;
        private final String label;
        private final Function1<View, Unit> onClick;

        public /* synthetic */ Cta(String str, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, function1);
        }

        /* compiled from: DetailedCard.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/ui/DetailedCard$Cta$Primary;", "Lcom/moneyfarm/ui/DetailedCard$Cta;", "label", "", "fullWidth", "", "onClick", "Lkotlin/Function1;", "Landroid/view/View;", "", "<init>", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "getFullWidth", "()Z", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Primary extends Cta {
            public static final int $stable = 0;
            private final boolean fullWidth;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Primary(String label, boolean z, Function1<? super View, Unit> onClick) {
                super(label, onClick, null);
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                this.fullWidth = z;
            }

            public /* synthetic */ Primary(String str, boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? false : z, function1);
            }

            public final boolean getFullWidth() {
                return this.fullWidth;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Cta(String str, Function1<? super View, Unit> function1) {
            this.label = str;
            this.onClick = function1;
        }

        public final String getLabel() {
            return this.label;
        }

        public final Function1<View, Unit> getOnClick() {
            return this.onClick;
        }

        /* compiled from: DetailedCard.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/ui/DetailedCard$Cta$Link;", "Lcom/moneyfarm/ui/DetailedCard$Cta;", "label", "", "onClick", "Lkotlin/Function1;", "Landroid/view/View;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Link extends Cta {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Link(String label, Function1<? super View, Unit> onClick) {
                super(label, onClick, null);
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
            }
        }
    }
}
