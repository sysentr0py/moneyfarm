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
import com.moneyfarm.databinding.UiComponentHeaderBreadcrumbIntroBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.MarkdownView;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeaderBreadcrumbIntro.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010&\u001a\u00020\u000bH\u0016J\u001a\u0010'\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010)2\b\b\u0002\u0010*\u001a\u00020+R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006,"}, d2 = {"Lcom/moneyfarm/ui/HeaderBreadcrumbIntro;", "Lcom/moneyfarm/ui/HeaderBaseIconMarkdown;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bindingHeaderBreadcrumb", "Lcom/moneyfarm/databinding/UiComponentHeaderBreadcrumbIntroBinding;", "inflateView", "", "titleView", "Landroid/widget/TextView;", "getTitleView", "()Landroid/widget/TextView;", "subtitleView", "getSubtitleView", "markdownView", "Lcom/moneyfarm/ds/components/MarkdownView;", "getMarkdownView", "()Lcom/moneyfarm/ds/components/MarkdownView;", "animatedIconView", "Lcom/airbnb/lottie/LottieAnimationView;", "getAnimatedIconView", "()Lcom/airbnb/lottie/LottieAnimationView;", "iconView", "Landroid/widget/ImageView;", "getIconView", "()Landroid/widget/ImageView;", "dividerView", "Landroid/view/View;", "getDividerView", "()Landroid/view/View;", "rootLayout", "Landroid/widget/LinearLayout;", "getRootLayout", "()Landroid/widget/LinearLayout;", "checkDividersVisibility", "setStepCounter", "txt", "", "textGravity", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class HeaderBreadcrumbIntro extends HeaderBaseIconMarkdown {
    public static final int $stable = 8;
    private UiComponentHeaderBreadcrumbIntroBinding bindingHeaderBreadcrumb;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HeaderBreadcrumbIntro(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderBreadcrumbIntro(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        inflateView();
    }

    public /* synthetic */ HeaderBreadcrumbIntro(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final void inflateView() {
        UiComponentHeaderBreadcrumbIntroBinding inflate = UiComponentHeaderBreadcrumbIntroBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.bindingHeaderBreadcrumb = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
            inflate = null;
        }
        inflate.icon.setAdjustViewBounds(true);
    }

    @Override // com.moneyfarm.ui.HeaderBaseMarkdown
    public TextView getTitleView() {
        UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding = this.bindingHeaderBreadcrumb;
        if (uiComponentHeaderBreadcrumbIntroBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
            uiComponentHeaderBreadcrumbIntroBinding = null;
        }
        TextView title = uiComponentHeaderBreadcrumbIntroBinding.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        return title;
    }

    @Override // com.moneyfarm.ui.HeaderBaseMarkdown
    public TextView getSubtitleView() {
        UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding = this.bindingHeaderBreadcrumb;
        if (uiComponentHeaderBreadcrumbIntroBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
            uiComponentHeaderBreadcrumbIntroBinding = null;
        }
        TextView subtitle = uiComponentHeaderBreadcrumbIntroBinding.subtitle;
        Intrinsics.checkNotNullExpressionValue(subtitle, "subtitle");
        return subtitle;
    }

    @Override // com.moneyfarm.ui.HeaderBaseMarkdown
    public MarkdownView getMarkdownView() {
        UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding = this.bindingHeaderBreadcrumb;
        if (uiComponentHeaderBreadcrumbIntroBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
            uiComponentHeaderBreadcrumbIntroBinding = null;
        }
        MarkdownView markdown = uiComponentHeaderBreadcrumbIntroBinding.markdown;
        Intrinsics.checkNotNullExpressionValue(markdown, "markdown");
        return markdown;
    }

    @Override // com.moneyfarm.ui.HeaderBaseIconMarkdown
    public LottieAnimationView getAnimatedIconView() {
        UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding = this.bindingHeaderBreadcrumb;
        if (uiComponentHeaderBreadcrumbIntroBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
            uiComponentHeaderBreadcrumbIntroBinding = null;
        }
        LottieAnimationView icon = uiComponentHeaderBreadcrumbIntroBinding.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        return icon;
    }

    @Override // com.moneyfarm.ui.HeaderBaseIconMarkdown
    public ImageView getIconView() {
        UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding = this.bindingHeaderBreadcrumb;
        if (uiComponentHeaderBreadcrumbIntroBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
            uiComponentHeaderBreadcrumbIntroBinding = null;
        }
        LottieAnimationView icon = uiComponentHeaderBreadcrumbIntroBinding.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        return icon;
    }

    @Override // com.moneyfarm.ui.HeaderBaseIconMarkdown
    public View getDividerView() {
        UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding = this.bindingHeaderBreadcrumb;
        if (uiComponentHeaderBreadcrumbIntroBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
            uiComponentHeaderBreadcrumbIntroBinding = null;
        }
        View dividerIconTitle = uiComponentHeaderBreadcrumbIntroBinding.dividerIconTitle;
        Intrinsics.checkNotNullExpressionValue(dividerIconTitle, "dividerIconTitle");
        return dividerIconTitle;
    }

    @Override // com.moneyfarm.ui.HeaderBaseIconMarkdown
    public LinearLayout getRootLayout() {
        UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding = this.bindingHeaderBreadcrumb;
        if (uiComponentHeaderBreadcrumbIntroBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
            uiComponentHeaderBreadcrumbIntroBinding = null;
        }
        LinearLayout uiHeaderBreadcrumbIntro = uiComponentHeaderBreadcrumbIntroBinding.uiHeaderBreadcrumbIntro;
        Intrinsics.checkNotNullExpressionValue(uiHeaderBreadcrumbIntro, "uiHeaderBreadcrumbIntro");
        return uiHeaderBreadcrumbIntro;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        if (r3.getVisibility() == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008f, code lost:
    
        if (r1.markdown.getVisibility() == 0) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0062  */
    @Override // com.moneyfarm.ui.HeaderBaseIconMarkdown, com.moneyfarm.ui.HeaderBaseMarkdown
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void checkDividersVisibility() {
        boolean z;
        UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding;
        UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding2;
        UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding3 = this.bindingHeaderBreadcrumb;
        UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding4 = null;
        if (uiComponentHeaderBreadcrumbIntroBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
            uiComponentHeaderBreadcrumbIntroBinding3 = null;
        }
        View titleDivider = uiComponentHeaderBreadcrumbIntroBinding3.titleDivider;
        Intrinsics.checkNotNullExpressionValue(titleDivider, "titleDivider");
        UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding5 = this.bindingHeaderBreadcrumb;
        if (uiComponentHeaderBreadcrumbIntroBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
            uiComponentHeaderBreadcrumbIntroBinding5 = null;
        }
        TextView title = uiComponentHeaderBreadcrumbIntroBinding5.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        int i = 0;
        if (title.getVisibility() == 0) {
            UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding6 = this.bindingHeaderBreadcrumb;
            if (uiComponentHeaderBreadcrumbIntroBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
                uiComponentHeaderBreadcrumbIntroBinding6 = null;
            }
            TextView subtitle = uiComponentHeaderBreadcrumbIntroBinding6.subtitle;
            Intrinsics.checkNotNullExpressionValue(subtitle, "subtitle");
            if (subtitle.getVisibility() != 0) {
                UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding7 = this.bindingHeaderBreadcrumb;
                if (uiComponentHeaderBreadcrumbIntroBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
                    uiComponentHeaderBreadcrumbIntroBinding7 = null;
                }
                MarkdownView markdown = uiComponentHeaderBreadcrumbIntroBinding7.markdown;
                Intrinsics.checkNotNullExpressionValue(markdown, "markdown");
            }
            z = true;
            titleDivider.setVisibility(!z ? 0 : 8);
            uiComponentHeaderBreadcrumbIntroBinding = this.bindingHeaderBreadcrumb;
            if (uiComponentHeaderBreadcrumbIntroBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
                uiComponentHeaderBreadcrumbIntroBinding = null;
            }
            View view = uiComponentHeaderBreadcrumbIntroBinding.captionDivider;
            uiComponentHeaderBreadcrumbIntroBinding2 = this.bindingHeaderBreadcrumb;
            if (uiComponentHeaderBreadcrumbIntroBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
                uiComponentHeaderBreadcrumbIntroBinding2 = null;
            }
            if (uiComponentHeaderBreadcrumbIntroBinding2.subtitle.getVisibility() == 0) {
                UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding8 = this.bindingHeaderBreadcrumb;
                if (uiComponentHeaderBreadcrumbIntroBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
                } else {
                    uiComponentHeaderBreadcrumbIntroBinding4 = uiComponentHeaderBreadcrumbIntroBinding8;
                }
            }
            i = 8;
            view.setVisibility(i);
        }
        z = false;
        titleDivider.setVisibility(!z ? 0 : 8);
        uiComponentHeaderBreadcrumbIntroBinding = this.bindingHeaderBreadcrumb;
        if (uiComponentHeaderBreadcrumbIntroBinding == null) {
        }
        View view2 = uiComponentHeaderBreadcrumbIntroBinding.captionDivider;
        uiComponentHeaderBreadcrumbIntroBinding2 = this.bindingHeaderBreadcrumb;
        if (uiComponentHeaderBreadcrumbIntroBinding2 == null) {
        }
        if (uiComponentHeaderBreadcrumbIntroBinding2.subtitle.getVisibility() == 0) {
        }
        i = 8;
        view2.setVisibility(i);
    }

    public static /* synthetic */ void setStepCounter$default(HeaderBreadcrumbIntro headerBreadcrumbIntro, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 3;
        }
        headerBreadcrumbIntro.setStepCounter(charSequence, i);
    }

    public final void setStepCounter(CharSequence txt, int textGravity) {
        UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding = this.bindingHeaderBreadcrumb;
        UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding2 = null;
        if (uiComponentHeaderBreadcrumbIntroBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
            uiComponentHeaderBreadcrumbIntroBinding = null;
        }
        uiComponentHeaderBreadcrumbIntroBinding.stepCounter.setGravity(textGravity);
        UiComponentHeaderBreadcrumbIntroBinding uiComponentHeaderBreadcrumbIntroBinding3 = this.bindingHeaderBreadcrumb;
        if (uiComponentHeaderBreadcrumbIntroBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderBreadcrumb");
        } else {
            uiComponentHeaderBreadcrumbIntroBinding2 = uiComponentHeaderBreadcrumbIntroBinding3;
        }
        TextView stepCounter = uiComponentHeaderBreadcrumbIntroBinding2.stepCounter;
        Intrinsics.checkNotNullExpressionValue(stepCounter, "stepCounter");
        DSExtensionsKt.setTextAndHideIfEmpty(stepCounter, txt);
    }
}
