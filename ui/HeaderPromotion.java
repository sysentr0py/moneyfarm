package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.moneyfarm.databinding.UiComponentHeaderPromotionalBinding;
import com.moneyfarm.ds.components.MarkdownView;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeaderPromotion.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010&\u001a\u00020\u000bH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/moneyfarm/ui/HeaderPromotion;", "Lcom/moneyfarm/ui/HeaderBaseIconMarkdown;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bindingHeaderPromotion", "Lcom/moneyfarm/databinding/UiComponentHeaderPromotionalBinding;", "inflateView", "", "titleView", "Landroid/widget/TextView;", "getTitleView", "()Landroid/widget/TextView;", "subtitleView", "getSubtitleView", "markdownView", "Lcom/moneyfarm/ds/components/MarkdownView;", "getMarkdownView", "()Lcom/moneyfarm/ds/components/MarkdownView;", "animatedIconView", "Lcom/airbnb/lottie/LottieAnimationView;", "getAnimatedIconView", "()Lcom/airbnb/lottie/LottieAnimationView;", "iconView", "Landroid/widget/ImageView;", "getIconView", "()Landroid/widget/ImageView;", "dividerView", "Landroid/view/View;", "getDividerView", "()Landroid/view/View;", "rootLayout", "Landroid/widget/LinearLayout;", "getRootLayout", "()Landroid/widget/LinearLayout;", "checkDividersVisibility", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class HeaderPromotion extends HeaderBaseIconMarkdown {
    public static final int $stable = 8;
    private UiComponentHeaderPromotionalBinding bindingHeaderPromotion;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HeaderPromotion(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderPromotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        inflateView();
        getAnimatedIconView().setAdjustViewBounds(true);
    }

    public /* synthetic */ HeaderPromotion(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final void inflateView() {
        UiComponentHeaderPromotionalBinding inflate = UiComponentHeaderPromotionalBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.bindingHeaderPromotion = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderPromotion");
            inflate = null;
        }
        inflate.animatedIcon.setAdjustViewBounds(true);
    }

    @Override // com.moneyfarm.ui.HeaderBaseMarkdown
    public TextView getTitleView() {
        UiComponentHeaderPromotionalBinding uiComponentHeaderPromotionalBinding = this.bindingHeaderPromotion;
        if (uiComponentHeaderPromotionalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderPromotion");
            uiComponentHeaderPromotionalBinding = null;
        }
        TextView title = uiComponentHeaderPromotionalBinding.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        return title;
    }

    @Override // com.moneyfarm.ui.HeaderBaseMarkdown
    public TextView getSubtitleView() {
        throw new IllegalStateException("The HeaderPromotion doesn't support the subtitle ");
    }

    @Override // com.moneyfarm.ui.HeaderBaseMarkdown
    public MarkdownView getMarkdownView() {
        UiComponentHeaderPromotionalBinding uiComponentHeaderPromotionalBinding = this.bindingHeaderPromotion;
        if (uiComponentHeaderPromotionalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderPromotion");
            uiComponentHeaderPromotionalBinding = null;
        }
        MarkdownView markdown = uiComponentHeaderPromotionalBinding.markdown;
        Intrinsics.checkNotNullExpressionValue(markdown, "markdown");
        return markdown;
    }

    @Override // com.moneyfarm.ui.HeaderBaseIconMarkdown
    public LottieAnimationView getAnimatedIconView() {
        UiComponentHeaderPromotionalBinding uiComponentHeaderPromotionalBinding = this.bindingHeaderPromotion;
        if (uiComponentHeaderPromotionalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderPromotion");
            uiComponentHeaderPromotionalBinding = null;
        }
        LottieAnimationView animatedIcon = uiComponentHeaderPromotionalBinding.animatedIcon;
        Intrinsics.checkNotNullExpressionValue(animatedIcon, "animatedIcon");
        return animatedIcon;
    }

    @Override // com.moneyfarm.ui.HeaderBaseIconMarkdown
    public ImageView getIconView() {
        UiComponentHeaderPromotionalBinding uiComponentHeaderPromotionalBinding = this.bindingHeaderPromotion;
        if (uiComponentHeaderPromotionalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderPromotion");
            uiComponentHeaderPromotionalBinding = null;
        }
        ImageView icon = uiComponentHeaderPromotionalBinding.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        return icon;
    }

    @Override // com.moneyfarm.ui.HeaderBaseIconMarkdown
    public View getDividerView() {
        UiComponentHeaderPromotionalBinding uiComponentHeaderPromotionalBinding = this.bindingHeaderPromotion;
        if (uiComponentHeaderPromotionalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderPromotion");
            uiComponentHeaderPromotionalBinding = null;
        }
        View dividerIconTitle = uiComponentHeaderPromotionalBinding.dividerIconTitle;
        Intrinsics.checkNotNullExpressionValue(dividerIconTitle, "dividerIconTitle");
        return dividerIconTitle;
    }

    @Override // com.moneyfarm.ui.HeaderBaseIconMarkdown
    public LinearLayout getRootLayout() {
        UiComponentHeaderPromotionalBinding uiComponentHeaderPromotionalBinding = this.bindingHeaderPromotion;
        if (uiComponentHeaderPromotionalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderPromotion");
            uiComponentHeaderPromotionalBinding = null;
        }
        LinearLayout uiComponentHeaderPromotional = uiComponentHeaderPromotionalBinding.uiComponentHeaderPromotional;
        Intrinsics.checkNotNullExpressionValue(uiComponentHeaderPromotional, "uiComponentHeaderPromotional");
        return uiComponentHeaderPromotional;
    }

    @Override // com.moneyfarm.ui.HeaderBaseIconMarkdown, com.moneyfarm.ui.HeaderBaseMarkdown
    public void checkDividersVisibility() {
        UiComponentHeaderPromotionalBinding uiComponentHeaderPromotionalBinding = this.bindingHeaderPromotion;
        UiComponentHeaderPromotionalBinding uiComponentHeaderPromotionalBinding2 = null;
        if (uiComponentHeaderPromotionalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderPromotion");
            uiComponentHeaderPromotionalBinding = null;
        }
        View titleDivider = uiComponentHeaderPromotionalBinding.titleDivider;
        Intrinsics.checkNotNullExpressionValue(titleDivider, "titleDivider");
        titleDivider.setVisibility(getTitleView().getVisibility() == 0 && getMarkdownView().getVisibility() == 0 ? 0 : 8);
        UiComponentHeaderPromotionalBinding uiComponentHeaderPromotionalBinding3 = this.bindingHeaderPromotion;
        if (uiComponentHeaderPromotionalBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderPromotion");
        } else {
            uiComponentHeaderPromotionalBinding2 = uiComponentHeaderPromotionalBinding3;
        }
        View dividerIconTitle = uiComponentHeaderPromotionalBinding2.dividerIconTitle;
        Intrinsics.checkNotNullExpressionValue(dividerIconTitle, "dividerIconTitle");
        dividerIconTitle.setVisibility((getAnimatedIconView().getVisibility() == 0 || getIconView().getVisibility() == 0) && getTitleView().getVisibility() == 0 ? 0 : 8);
    }
}
