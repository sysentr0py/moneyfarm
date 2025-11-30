package com.moneyfarm.ds.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.model.KeyPath;
import com.google.android.material.card.MaterialCardView;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.designSystem.databinding.UiComponentNotificationBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.ds.components.models.NotificationType;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationView.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rJ\u0010\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0010\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0017\u0010\u0019\u001a\u00020\u000f2\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000f2\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u001bJ\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020 J\u001e\u0010!\u001a\u00020\u000f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$J\u001e\u0010%\u001a\u00020\u000f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$J\u0010\u0010&\u001a\u00020\u000f2\b\u0010'\u001a\u0004\u0018\u00010(J\u0012\u0010)\u001a\u00020\u000f2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010$J\u0006\u0010+\u001a\u00020\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/moneyfarm/ds/components/NotificationView;", "Lcom/google/android/material/card/MaterialCardView;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/designSystem/databinding/UiComponentNotificationBinding;", "mStyle", "Lcom/moneyfarm/ds/components/models/NotificationType;", "setStyle", "", "style", "showIcon", "", "showBorder", "changeStyle", "setTitle", "txt", "", "setText", "setTitleStyle", "textStyle", "(Ljava/lang/Integer;)V", "setTextStyle", "getTextView", "Lcom/moneyfarm/ds/components/MarkdownView;", "getIconView", "Lcom/airbnb/lottie/LottieAnimationView;", "setCTA", "cta", "ctaListener", "Landroid/view/View$OnClickListener;", "setCTABottom", "setCustomIcon", "icon", "Lcom/moneyfarm/ds/IconInterface;", "setFullCardClick", "clickListener", "dropClicks", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class NotificationView extends MaterialCardView {
    public static final int $stable = 8;
    private final UiComponentNotificationBinding binding;
    private NotificationType mStyle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NotificationView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NotificationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentNotificationBinding inflate = UiComponentNotificationBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        DSExtensionsKt.elevate(this, false);
        setRadius(getResources().getDimension(R.dimen.CardCornerRadius));
        setStyle$default(this, NotificationType.Info.INSTANCE, false, false, 6, null);
    }

    public /* synthetic */ NotificationView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static /* synthetic */ void setStyle$default(NotificationView notificationView, NotificationType notificationType, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        notificationView.setStyle(notificationType, z, z2);
    }

    public final void setStyle(NotificationType style, boolean showIcon, boolean showBorder) {
        int i;
        Intrinsics.checkNotNullParameter(style, "style");
        this.mStyle = style;
        TextView title = this.binding.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        DSExtensionsKt.setTextColorRes(title, style.getTextColorRes());
        this.binding.text.setTextStyle(Integer.valueOf(R.style.Body2));
        MarkdownView.setTextColorRes$default(this.binding.text, Integer.valueOf(style.getTextColorRes()), null, 2, null);
        this.binding.callToAction.setStyle(style.getLinkStyle());
        DSExtensionsKt.setCardBackgroundColorRes(this, style.getBgColorRes());
        if (showBorder) {
            setStrokeColor(ContextCompat.getColor(getContext(), style.getBorderColorRes()));
            i = getResources().getDimensionPixelSize(R.dimen.dp1);
        } else {
            i = 0;
        }
        setStrokeWidth(i);
        LottieAnimationView lottieAnimationView = this.binding.icon;
        if (showIcon) {
            NotificationType.Icon icon = style.getIcon();
            if (icon instanceof NotificationType.Icon.Animated) {
                Intrinsics.checkNotNull(lottieAnimationView);
                DSExtensionsKt.setAnimationResourceAndHideIfEmpty(lottieAnimationView, ((NotificationType.Icon.Animated) style.getIcon()).m11318unboximpl());
                DSExtensionsKt.setAnimationCustomization(lottieAnimationView, new LottieAnimationParam(new KeyPath("**"), style.getIconColorRes()));
                lottieAnimationView.playAnimation();
                return;
            }
            if (!(icon instanceof NotificationType.Icon.Static)) {
                throw new NoWhenBranchMatchedException();
            }
            setCustomIcon(((NotificationType.Icon.Static) style.getIcon()).m11325unboximpl());
        }
    }

    public final void changeStyle(NotificationType style) {
        Intrinsics.checkNotNullParameter(style, "style");
        NotificationType notificationType = this.mStyle;
        if (notificationType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyle");
            notificationType = null;
        }
        if (Intrinsics.areEqual(notificationType, style)) {
            return;
        }
        setStyle$default(this, style, false, false, 6, null);
    }

    public final void setTitle(CharSequence txt) {
        TextView title = this.binding.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        DSExtensionsKt.setTextAndHideIfEmpty(title, txt);
    }

    public final void setText(CharSequence txt) {
        MarkdownView text = this.binding.text;
        Intrinsics.checkNotNullExpressionValue(text, "text");
        DSExtensionsKt.setTextAndHideIfEmpty(text, txt);
    }

    public static /* synthetic */ void setTitleStyle$default(NotificationView notificationView, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        notificationView.setTitleStyle(num);
    }

    public final void setTitleStyle(Integer textStyle) {
        TextView title = this.binding.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        DSExtensionsKt.setTextStyle(title, textStyle);
    }

    public static /* synthetic */ void setTextStyle$default(NotificationView notificationView, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        notificationView.setTextStyle(num);
    }

    public final void setTextStyle(Integer textStyle) {
        this.binding.text.setAlertTextStyle(textStyle);
    }

    public final MarkdownView getTextView() {
        MarkdownView text = this.binding.text;
        Intrinsics.checkNotNullExpressionValue(text, "text");
        return text;
    }

    public final LottieAnimationView getIconView() {
        LottieAnimationView icon = this.binding.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        return icon;
    }

    public static /* synthetic */ void setCTA$default(NotificationView notificationView, CharSequence charSequence, View.OnClickListener onClickListener, int i, Object obj) {
        if ((i & 1) != 0) {
            charSequence = null;
        }
        if ((i & 2) != 0) {
            onClickListener = null;
        }
        notificationView.setCTA(charSequence, onClickListener);
    }

    public final void setCTA(CharSequence cta, View.OnClickListener ctaListener) {
        this.binding.callToAction.setText(cta);
        this.binding.callToAction.setOnClickListener(ctaListener);
        this.binding.callToAction.setVisibility((cta == null || ctaListener == null) ? 8 : 0);
    }

    public static /* synthetic */ void setCTABottom$default(NotificationView notificationView, CharSequence charSequence, View.OnClickListener onClickListener, int i, Object obj) {
        if ((i & 1) != 0) {
            charSequence = null;
        }
        if ((i & 2) != 0) {
            onClickListener = null;
        }
        notificationView.setCTABottom(charSequence, onClickListener);
    }

    public final void setCTABottom(CharSequence cta, View.OnClickListener ctaListener) {
        this.binding.callToActionBottom.setText(cta);
        this.binding.callToActionBottom.setOnClickListener(ctaListener);
        this.binding.callToActionBottom.setVisibility((cta == null || ctaListener == null) ? 8 : 0);
    }

    public final void setCustomIcon(IconInterface icon) {
        LottieAnimationView icon2 = this.binding.icon;
        Intrinsics.checkNotNullExpressionValue(icon2, "icon");
        LottieAnimationView lottieAnimationView = icon2;
        NotificationType notificationType = this.mStyle;
        if (notificationType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyle");
            notificationType = null;
        }
        DSExtensionsKt.setUniconsIconAndHideIfEmpty$default(lottieAnimationView, icon, 20, 0, notificationType.getIconColorRes(), 4, null);
    }

    public static /* synthetic */ void setFullCardClick$default(NotificationView notificationView, View.OnClickListener onClickListener, int i, Object obj) {
        if ((i & 1) != 0) {
            onClickListener = null;
        }
        notificationView.setFullCardClick(onClickListener);
    }

    public final void setFullCardClick(View.OnClickListener clickListener) {
        ImageView imageView = this.binding.stateIcon;
        if (clickListener == null) {
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(8);
        } else {
            Intrinsics.checkNotNull(imageView);
            DSExtensionsKt.setUniconsIconAndHideIfEmpty(imageView, HugeIcons.INSTANCE.getIcon("arrow-right-01"), Unicons.Common.AngleRight.getSize(), 0, R.color.AccentBasePrimaryRegular);
        }
        this.binding.getRoot().setOnClickListener(clickListener);
    }

    public final void dropClicks() {
        this.binding.uiComponentNotificationContainer.setBackgroundResource(0);
        this.binding.uiComponentNotificationContainer.setClickable(true);
    }
}
