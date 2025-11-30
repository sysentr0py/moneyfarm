package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.moneyfarm.databinding.UiComponentHeaderCommonTextBinding;
import com.moneyfarm.databinding.UiComponentHeaderIconBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.LottieAnimationParam;
import defpackage.isNotAttached;
import io.sentry.Session;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeaderIcon.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\rH\u0014J\u001a\u0010\u000f\u001a\u00020\r2\b\b\u0001\u0010\u0010\u001a\u00020\u00072\b\b\u0001\u0010\u0011\u001a\u00020\u0007J!\u0010\u0012\u001a\u00020\r2\b\b\u0001\u0010\u0013\u001a\u00020\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0015JG\u0010\u0016\u001a\u00020\r2\b\b\u0001\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c\"\u00020\u001d¢\u0006\u0002\u0010\u001eJ\u001a\u0010\u001f\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\u0007H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/moneyfarm/ui/HeaderIcon;", "Lcom/moneyfarm/ui/HeaderSimple;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bindingHeaderIcon", "Lcom/moneyfarm/databinding/UiComponentHeaderIconBinding;", "inflateView", "", "checkDividersVisibility", "setIconSize", "resourceHeight", "resourceWidth", "setIcon", "resId", "iconGravity", "(ILjava/lang/Integer;)V", "setAnimation", "loop", "", "startDelayMillis", "", "customizationParams", "", "Lcom/moneyfarm/ds/LottieAnimationParam;", "(IZLjava/lang/Integer;J[Lcom/moneyfarm/ds/LottieAnimationParam;)V", "setSubtitle", "txt", "", "textGravity", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class HeaderIcon extends HeaderSimple {
    public static final int $stable = 8;
    private UiComponentHeaderIconBinding bindingHeaderIcon;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderIcon(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderIcon(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderIcon(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ HeaderIcon(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.moneyfarm.ui.HeaderSimple
    protected void inflateView() {
        UiComponentHeaderIconBinding inflate = UiComponentHeaderIconBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        UiComponentHeaderCommonTextBinding bind = UiComponentHeaderCommonTextBinding.bind(inflate.getRoot());
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        setBindingHeaderSimple(bind);
        this.bindingHeaderIcon = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            inflate = null;
        }
        inflate.icon.setAdjustViewBounds(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.ui.HeaderSimple
    public void checkDividersVisibility() {
        super.checkDividersVisibility();
        UiComponentHeaderIconBinding uiComponentHeaderIconBinding = this.bindingHeaderIcon;
        UiComponentHeaderIconBinding uiComponentHeaderIconBinding2 = null;
        if (uiComponentHeaderIconBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            uiComponentHeaderIconBinding = null;
        }
        View view = uiComponentHeaderIconBinding.dividerIconTitle;
        UiComponentHeaderIconBinding uiComponentHeaderIconBinding3 = this.bindingHeaderIcon;
        if (uiComponentHeaderIconBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
        } else {
            uiComponentHeaderIconBinding2 = uiComponentHeaderIconBinding3;
        }
        view.setVisibility((uiComponentHeaderIconBinding2.icon.getVisibility() == 0 && (getBindingHeaderSimple().title.getVisibility() == 0 || getBindingHeaderSimple().subtitle.getVisibility() == 0)) ? 0 : 8);
    }

    public final void setIconSize(int resourceHeight, int resourceWidth) {
        UiComponentHeaderIconBinding uiComponentHeaderIconBinding = this.bindingHeaderIcon;
        if (uiComponentHeaderIconBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            uiComponentHeaderIconBinding = null;
        }
        LottieAnimationView icon = uiComponentHeaderIconBinding.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        isNotAttached.setImageResourceSize(icon, resourceHeight, resourceWidth);
    }

    public static /* synthetic */ void setIcon$default(HeaderIcon headerIcon, int i, Integer num, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        headerIcon.setIcon(i, num);
    }

    public final void setIcon(int resId, Integer iconGravity) {
        UiComponentHeaderIconBinding uiComponentHeaderIconBinding = this.bindingHeaderIcon;
        UiComponentHeaderIconBinding uiComponentHeaderIconBinding2 = null;
        if (uiComponentHeaderIconBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            uiComponentHeaderIconBinding = null;
        }
        LottieAnimationView icon = uiComponentHeaderIconBinding.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        DSExtensionsKt.setImageResourceAndHideIfEmpty(icon, resId);
        if (iconGravity != null) {
            iconGravity.intValue();
            UiComponentHeaderIconBinding uiComponentHeaderIconBinding3 = this.bindingHeaderIcon;
            if (uiComponentHeaderIconBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            } else {
                uiComponentHeaderIconBinding2 = uiComponentHeaderIconBinding3;
            }
            uiComponentHeaderIconBinding2.getRoot().setGravity(iconGravity.intValue());
        }
        checkDividersVisibility();
    }

    public static /* synthetic */ void setAnimation$default(HeaderIcon headerIcon, int i, boolean z, Integer num, long j, LottieAnimationParam[] lottieAnimationParamArr, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        Integer num2 = num;
        if ((i2 & 8) != 0) {
            j = 0;
        }
        headerIcon.setAnimation(i, z, num2, j, lottieAnimationParamArr);
    }

    public final void setAnimation(int resId, boolean loop, Integer iconGravity, long startDelayMillis, LottieAnimationParam... customizationParams) {
        Intrinsics.checkNotNullParameter(customizationParams, "customizationParams");
        UiComponentHeaderIconBinding uiComponentHeaderIconBinding = this.bindingHeaderIcon;
        UiComponentHeaderIconBinding uiComponentHeaderIconBinding2 = null;
        if (uiComponentHeaderIconBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            uiComponentHeaderIconBinding = null;
        }
        uiComponentHeaderIconBinding.icon.setRepeatCount(loop ? -1 : 0);
        UiComponentHeaderIconBinding uiComponentHeaderIconBinding3 = this.bindingHeaderIcon;
        if (uiComponentHeaderIconBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            uiComponentHeaderIconBinding3 = null;
        }
        LottieAnimationView icon = uiComponentHeaderIconBinding3.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        DSExtensionsKt.setAnimationResourceAndHideIfEmpty(icon, resId);
        if (!(customizationParams.length == 0)) {
            UiComponentHeaderIconBinding uiComponentHeaderIconBinding4 = this.bindingHeaderIcon;
            if (uiComponentHeaderIconBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
                uiComponentHeaderIconBinding4 = null;
            }
            LottieAnimationView icon2 = uiComponentHeaderIconBinding4.icon;
            Intrinsics.checkNotNullExpressionValue(icon2, "icon");
            DSExtensionsKt.setAnimationCustomization(icon2, (LottieAnimationParam[]) Arrays.copyOf(customizationParams, customizationParams.length));
        }
        if (iconGravity != null) {
            iconGravity.intValue();
            UiComponentHeaderIconBinding uiComponentHeaderIconBinding5 = this.bindingHeaderIcon;
            if (uiComponentHeaderIconBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
                uiComponentHeaderIconBinding5 = null;
            }
            uiComponentHeaderIconBinding5.getRoot().setGravity(iconGravity.intValue());
        }
        checkDividersVisibility();
        if (startDelayMillis > 0) {
            postDelayed(new Runnable() { // from class: com.moneyfarm.ui.HeaderIcon$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    HeaderIcon.setAnimation$lambda$3(HeaderIcon.this);
                }
            }, startDelayMillis);
            return;
        }
        UiComponentHeaderIconBinding uiComponentHeaderIconBinding6 = this.bindingHeaderIcon;
        if (uiComponentHeaderIconBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
        } else {
            uiComponentHeaderIconBinding2 = uiComponentHeaderIconBinding6;
        }
        uiComponentHeaderIconBinding2.icon.playAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAnimation$lambda$3(HeaderIcon headerIcon) {
        UiComponentHeaderIconBinding uiComponentHeaderIconBinding = headerIcon.bindingHeaderIcon;
        if (uiComponentHeaderIconBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            uiComponentHeaderIconBinding = null;
        }
        uiComponentHeaderIconBinding.icon.playAnimation();
    }

    @Override // com.moneyfarm.ui.HeaderSimple
    public void setSubtitle(CharSequence txt, int textGravity) {
        super.setSubtitle(txt, textGravity);
        TextView subtitle = getBindingHeaderSimple().subtitle;
        Intrinsics.checkNotNullExpressionValue(subtitle, "subtitle");
        DSExtensionsKt.setTextStyle(subtitle, Integer.valueOf(R.style.Body1));
    }
}
