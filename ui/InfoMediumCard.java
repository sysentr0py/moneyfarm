package com.moneyfarm.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.google.android.material.chip.ChipGroup;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.databinding.UiComponentMediumSmallCardBinding;
import com.moneyfarm.databinding.UiComponentMediumSmallCardItemBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.dashboard.shared.viewholders.DashboardViewHolderExtensionsKt;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.InfoMediumCard;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Request;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InfoMediumCard.kt */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003*+,B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J\u0014\u0010\u0015\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013J\u0010\u0010\u0017\u001a\u00020\u000b2\b\b\u0001\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010$J)\u0010%\u001a\u00020$2\u0006\u0010\u0002\u001a\u00020\u00032\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u000b0'¢\u0006\u0002\b)H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/moneyfarm/ui/InfoMediumCard;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/moneyfarm/databinding/UiComponentMediumSmallCardBinding;", "setTitle", "", "title", "", "setStyle", "style", "Lcom/moneyfarm/ui/InfoMediumCard$Style;", "setItems", "items", "", "Lcom/moneyfarm/ui/InfoMediumCard$Item;", "setTags", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "setIllustration", "illustrationRes", "", "setSubtitle", "subtitle", "setCta", "callToAction", "Lcom/moneyfarm/ui/InfoMediumCard$CallToAction;", "setFullWidthCta", "fullWidth", "", "setFooterView", "customView", "Landroid/view/View;", "createItem", "block", "Lkotlin/Function1;", "Lcom/moneyfarm/databinding/UiComponentMediumSmallCardItemBinding;", "Lkotlin/ExtensionFunctionType;", "Style", "Item", "CallToAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class InfoMediumCard extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentMediumSmallCardBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfoMediumCard(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoMediumCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentMediumSmallCardBinding inflate = UiComponentMediumSmallCardBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        setStyle(Style.DEFAULT.INSTANCE);
    }

    public /* synthetic */ InfoMediumCard(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* compiled from: InfoMediumCard.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0013\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/InfoMediumCard$Style;", "", "backgroundColorRes", "", "<init>", "(I)V", "getBackgroundColorRes", "()I", "DEFAULT", "TERTIARY", "Lcom/moneyfarm/ui/InfoMediumCard$Style$DEFAULT;", "Lcom/moneyfarm/ui/InfoMediumCard$Style$TERTIARY;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static abstract class Style {
        public static final int $stable = 0;
        private final int backgroundColorRes;

        public /* synthetic */ Style(int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(i);
        }

        /* compiled from: InfoMediumCard.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/InfoMediumCard$Style$DEFAULT;", "Lcom/moneyfarm/ui/InfoMediumCard$Style;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class DEFAULT extends Style {
            public static final int $stable = 0;
            public static final DEFAULT INSTANCE = new DEFAULT();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DEFAULT)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1840976798;
            }

            public String toString() {
                return "DEFAULT";
            }

            private DEFAULT() {
                super(R.color.SpaceSurfaceRegular, null);
            }
        }

        private Style(int i) {
            this.backgroundColorRes = i;
        }

        public final int getBackgroundColorRes() {
            return this.backgroundColorRes;
        }

        /* compiled from: InfoMediumCard.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/InfoMediumCard$Style$TERTIARY;", "Lcom/moneyfarm/ui/InfoMediumCard$Style;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class TERTIARY extends Style {
            public static final int $stable = 0;
            public static final TERTIARY INSTANCE = new TERTIARY();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TERTIARY)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -583371147;
            }

            public String toString() {
                return "TERTIARY";
            }

            private TERTIARY() {
                super(R.color.SpaceTertiaryRegular, null);
            }
        }
    }

    public final void setTitle(CharSequence title) {
        TextView infoMediumTitle = this.binding.infoMediumTitle;
        Intrinsics.checkNotNullExpressionValue(infoMediumTitle, "infoMediumTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(infoMediumTitle, title);
    }

    public final void setStyle(Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.binding.infoMediumCard.setCardBackgroundColor(ContextCompat.getColor(getContext(), style.getBackgroundColorRes()));
    }

    public final void setItems(List<Item> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        LinearLayout infoMediumContent = this.binding.infoMediumContent;
        Intrinsics.checkNotNullExpressionValue(infoMediumContent, "infoMediumContent");
        infoMediumContent.setVisibility(!items.isEmpty() ? 0 : 8);
        final LinearLayout linearLayout = this.binding.infoMediumContent;
        linearLayout.removeAllViews();
        for (final Item item : items) {
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            linearLayout.addView(createItem(context, new Function1() { // from class: com.moneyfarm.ui.InfoMediumCard$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit items$lambda$3$lambda$2$lambda$0;
                    items$lambda$3$lambda$2$lambda$0 = InfoMediumCard.setItems$lambda$3$lambda$2$lambda$0(InfoMediumCard.Item.this, linearLayout, (UiComponentMediumSmallCardItemBinding) obj);
                    return items$lambda$3$lambda$2$lambda$0;
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItems$lambda$3$lambda$2$lambda$0(Item item, LinearLayout linearLayout, UiComponentMediumSmallCardItemBinding createItem) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(createItem, "$this$createItem");
        createItem.infoMediumCardItemText.setText(item.getTitle());
        Illustration icon = item.getIcon();
        if (icon instanceof Illustration.Drawable) {
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            drawable = DSExtensionsKt.vectorDrawable(context, ((Illustration.Drawable) icon).m11297unboximpl(), linearLayout.getContext().getResources().getDimensionPixelSize(com.moneyfarm.R.dimen.medium_card_info_item_icon_size), item.getIconPaddingDp(), item.getIconColorRes());
        } else if (icon instanceof Illustration.Icon) {
            IconInterface m11304unboximpl = ((Illustration.Icon) icon).m11304unboximpl();
            Context context2 = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            drawable = m11304unboximpl.drawable(context2, linearLayout.getContext().getResources().getDimensionPixelSize(com.moneyfarm.R.dimen.medium_card_info_item_icon_size), item.getIconPaddingDp(), item.getIconColorRes());
        } else {
            if (!(icon instanceof Illustration.Url) && icon != null) {
                throw new NoWhenBranchMatchedException();
            }
            drawable = null;
        }
        ImageView infoMediumCardItemIcon = createItem.infoMediumCardItemIcon;
        Intrinsics.checkNotNullExpressionValue(infoMediumCardItemIcon, "infoMediumCardItemIcon");
        infoMediumCardItemIcon.setVisibility(drawable != null ? 0 : 8);
        createItem.infoMediumCardItemIcon.setImageDrawable(drawable);
        if (item.getOnClickListener() != null) {
            ImageView imageView = createItem.infoMediumCardItemLink;
            HugeIcons icon2 = HugeIcons.INSTANCE.getIcon("information-circle");
            Context context3 = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            imageView.setImageDrawable(icon2.drawable(context3, linearLayout.getContext().getResources().getDimensionPixelSize(com.moneyfarm.R.dimen.medium_card_info_item_icon_size), 0, R.color.InterfaceNeutralRegular));
            createItem.infoMediumCardItem.setOnClickListener(item.getOnClickListener());
            CustomizationUtils.INSTANCE.setAlphaSelector(createItem.infoMediumCardItem);
        }
        return Unit.INSTANCE;
    }

    public final void setTags(List<UiModelTag> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ChipGroup chipGroup = this.binding.tagsContainer;
        Intrinsics.checkNotNull(chipGroup);
        chipGroup.setVisibility(!items.isEmpty() ? 0 : 8);
        chipGroup.removeAllViews();
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            DashboardViewHolderExtensionsKt.addTag(chipGroup, (UiModelTag) it.next());
        }
    }

    public final void setIllustration(int illustrationRes) {
        ImageView infoMediumIllustration = this.binding.infoMediumIllustration;
        Intrinsics.checkNotNullExpressionValue(infoMediumIllustration, "infoMediumIllustration");
        isNotAttached.setImageResourceAndHideIfEmpty(infoMediumIllustration, illustrationRes);
    }

    public final void setSubtitle(CharSequence subtitle) {
        TextView infoMediumSubtitle = this.binding.infoMediumSubtitle;
        Intrinsics.checkNotNullExpressionValue(infoMediumSubtitle, "infoMediumSubtitle");
        DSExtensionsKt.setTextAndHideIfEmpty(infoMediumSubtitle, subtitle);
    }

    public final void setCta(CallToAction callToAction) {
        LinkSimple linkSimple;
        LinearLayout linearLayout = this.binding.infoMediumCtaContainer;
        linearLayout.removeAllViews();
        if (callToAction instanceof CallToAction.Primary) {
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ButtonSimple buttonSimple = new ButtonSimple(context, null, 0, 6, null);
            setFullWidthCta(true);
            CallToAction.Primary primary = (CallToAction.Primary) callToAction;
            ButtonSimple.setText$default(buttonSimple, primary.getLabel(), false, 2, null);
            buttonSimple.setStyle(ButtonSimple.Style.PrimarySmall.INSTANCE);
            linearLayout.setOnClickListener(primary.getOnClickListener());
            linkSimple = buttonSimple;
        } else if (callToAction instanceof CallToAction.Secondary) {
            Context context2 = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ButtonSimple buttonSimple2 = new ButtonSimple(context2, null, 0, 6, null);
            setFullWidthCta(true);
            CallToAction.Secondary secondary = (CallToAction.Secondary) callToAction;
            ButtonSimple.setText$default(buttonSimple2, secondary.getLabel(), false, 2, null);
            buttonSimple2.setStyle(ButtonSimple.Style.SecondarySmall.INSTANCE);
            linearLayout.setOnClickListener(secondary.getOnClickListener());
            linkSimple = buttonSimple2;
        } else if (callToAction instanceof CallToAction.Link) {
            Context context3 = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            LinkSimple linkSimple2 = new LinkSimple(context3);
            setFullWidthCta(true);
            CallToAction.Link link = (CallToAction.Link) callToAction;
            linkSimple2.setText(link.getLabel());
            linkSimple2.setStyle(LinkStyle.Normal);
            linearLayout.setOnClickListener(link.getOnClickListener());
            linkSimple = linkSimple2;
        } else {
            linkSimple = null;
        }
        if (linkSimple != null) {
            setFullWidthCta(callToAction != null && callToAction.getFullWidth());
            linearLayout.addView(linkSimple);
            CustomizationUtils.INSTANCE.setEnabled(linkSimple, (callToAction != null ? callToAction.getOnClickListener() : null) != null, !(linkSimple instanceof ButtonSimple));
        }
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setVisibility(linearLayout.getChildCount() != 0 ? 0 : 8);
    }

    private final void setFullWidthCta(boolean fullWidth) {
        LinearLayout infoMediumCtaContainer = this.binding.infoMediumCtaContainer;
        Intrinsics.checkNotNullExpressionValue(infoMediumCtaContainer, "infoMediumCtaContainer");
        LinearLayout linearLayout = infoMediumCtaContainer;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = fullWidth ? -1 : -2;
            linearLayout.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public final void setFooterView(View customView) {
        LinearLayout linearLayout = this.binding.infoMediumCustomViewContainer;
        linearLayout.removeAllViews();
        if (customView != null) {
            linearLayout.addView(customView);
        }
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setVisibility(linearLayout.getChildCount() != 0 ? 0 : 8);
    }

    private final View createItem(Context context, Function1<? super UiComponentMediumSmallCardItemBinding, Unit> block) {
        UiComponentMediumSmallCardItemBinding inflate = UiComponentMediumSmallCardItemBinding.inflate(LayoutInflater.from(context), null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        block.invoke(inflate);
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* compiled from: InfoMediumCard.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/ui/InfoMediumCard$Item;", "", "icon", "Lcom/moneyfarm/ds/components/models/Illustration;", "iconColorRes", "", "iconPaddingDp", "title", "", "onClickListener", "Landroid/view/View$OnClickListener;", "<init>", "(Lcom/moneyfarm/ds/components/models/Illustration;IILjava/lang/String;Landroid/view/View$OnClickListener;)V", "getIcon", "()Lcom/moneyfarm/ds/components/models/Illustration;", "getIconColorRes", "()I", "getIconPaddingDp", "getTitle", "()Ljava/lang/String;", "getOnClickListener", "()Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Item {
        public static final int $stable = 8;
        private final Illustration icon;
        private final int iconColorRes;
        private final int iconPaddingDp;
        private final View.OnClickListener onClickListener;
        private final String title;

        public Item(Illustration illustration, int i, int i2, String title, View.OnClickListener onClickListener) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.icon = illustration;
            this.iconColorRes = i;
            this.iconPaddingDp = i2;
            this.title = title;
            this.onClickListener = onClickListener;
        }

        public /* synthetic */ Item(Illustration illustration, int i, int i2, String str, View.OnClickListener onClickListener, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(illustration, (i3 & 2) != 0 ? R.color.TextParagraphRegular : i, (i3 & 4) != 0 ? 0 : i2, str, (i3 & 16) != 0 ? null : onClickListener);
        }

        public final Illustration getIcon() {
            return this.icon;
        }

        public final int getIconColorRes() {
            return this.iconColorRes;
        }

        public final int getIconPaddingDp() {
            return this.iconPaddingDp;
        }

        public final View.OnClickListener getOnClickListener() {
            return this.onClickListener;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: InfoMediumCard.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012B#\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0003\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/ui/InfoMediumCard$CallToAction;", "", "label", "", "fullWidth", "", "onClickListener", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V", "getLabel", "()Ljava/lang/String;", "getFullWidth", "()Z", "getOnClickListener", "()Landroid/view/View$OnClickListener;", "Primary", "Secondary", HttpHeaders.LINK, "Lcom/moneyfarm/ui/InfoMediumCard$CallToAction$Link;", "Lcom/moneyfarm/ui/InfoMediumCard$CallToAction$Primary;", "Lcom/moneyfarm/ui/InfoMediumCard$CallToAction$Secondary;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static abstract class CallToAction {
        public static final int $stable = 8;
        private final boolean fullWidth;
        private final String label;
        private final View.OnClickListener onClickListener;

        public /* synthetic */ CallToAction(String str, boolean z, View.OnClickListener onClickListener, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, onClickListener);
        }

        /* compiled from: InfoMediumCard.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/ui/InfoMediumCard$CallToAction$Primary;", "Lcom/moneyfarm/ui/InfoMediumCard$CallToAction;", "label", "", "fullWidth", "", "onClickListener", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Primary extends CallToAction {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Primary(String label, boolean z, View.OnClickListener onClickListener) {
                super(label, z, onClickListener, null);
                Intrinsics.checkNotNullParameter(label, "label");
            }

            public /* synthetic */ Primary(String str, boolean z, View.OnClickListener onClickListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? true : z, onClickListener);
            }
        }

        private CallToAction(String str, boolean z, View.OnClickListener onClickListener) {
            this.label = str;
            this.fullWidth = z;
            this.onClickListener = onClickListener;
        }

        public final boolean getFullWidth() {
            return this.fullWidth;
        }

        public final String getLabel() {
            return this.label;
        }

        public final View.OnClickListener getOnClickListener() {
            return this.onClickListener;
        }

        /* compiled from: InfoMediumCard.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/ui/InfoMediumCard$CallToAction$Secondary;", "Lcom/moneyfarm/ui/InfoMediumCard$CallToAction;", "label", "", "fullWidth", "", "onClickListener", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Secondary extends CallToAction {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Secondary(String label, boolean z, View.OnClickListener onClickListener) {
                super(label, z, onClickListener, null);
                Intrinsics.checkNotNullParameter(label, "label");
            }

            public /* synthetic */ Secondary(String str, boolean z, View.OnClickListener onClickListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? true : z, onClickListener);
            }
        }

        /* compiled from: InfoMediumCard.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/ui/InfoMediumCard$CallToAction$Link;", "Lcom/moneyfarm/ui/InfoMediumCard$CallToAction;", "label", "", "fullWidth", "", "onClickListener", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Link extends CallToAction {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Link(String label, boolean z, View.OnClickListener onClickListener) {
                super(label, z, onClickListener, null);
                Intrinsics.checkNotNullParameter(label, "label");
            }

            public /* synthetic */ Link(String str, boolean z, View.OnClickListener onClickListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? true : z, onClickListener);
            }
        }
    }
}
