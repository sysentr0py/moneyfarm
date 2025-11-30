package com.moneyfarm.ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.moneyfarm.databinding.UiComponentHeaderCommonTextMarkdownBinding;
import com.moneyfarm.databinding.UiComponentHeaderIconMarkdownBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.LottieAnimationParam;
import defpackage.isNotAttached;
import io.sentry.Session;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeaderIconMarkdown.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u001a\u0010\u0011\u001a\u00020\u000f2\b\b\u0001\u0010\u0012\u001a\u00020\n2\b\b\u0001\u0010\u0013\u001a\u00020\nJ!\u0010\u0014\u001a\u00020\u000f2\b\b\u0001\u0010\u0015\u001a\u00020\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0017JI\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\n2\b\b\u0002\u0010\u001c\u001a\u00020\n2\b\b\u0003\u0010\u001d\u001a\u00020\n2\b\b\u0003\u0010\u001e\u001a\u00020\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u001fJG\u0010 \u001a\u00020\u000f2\b\b\u0001\u0010\u0015\u001a\u00020\n2\u0006\u0010!\u001a\u00020\"2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010#\u001a\u00020$2\u0012\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020'0&\"\u00020'¢\u0006\u0002\u0010(J\u0010\u0010)\u001a\u00020\u000f2\b\b\u0001\u0010*\u001a\u00020\nJ\u0010\u0010+\u001a\u00020\u000f2\b\b\u0001\u0010\u0012\u001a\u00020\nR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/moneyfarm/ui/HeaderIconMarkdown;", "Lcom/moneyfarm/ui/HeaderSimpleMarkdown;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bindingHeaderIcon", "Lcom/moneyfarm/databinding/UiComponentHeaderIconMarkdownBinding;", "inflateView", "", "checkDividersVisibility", "setIconSize", "resourceHeight", "resourceWidth", "setIcon", "resId", "iconGravity", "(ILjava/lang/Integer;)V", "setUniconsIconWithRoundBG", "icon", "Lcom/moneyfarm/ds/IconInterface;", "iconSizeDp", "bgSizeDp", "iconColorRes", "bgColorRes", "(Lcom/moneyfarm/ds/IconInterface;IIIILjava/lang/Integer;)V", "setAnimation", "loop", "", "startDelayMillis", "", "customizationParams", "", "Lcom/moneyfarm/ds/LottieAnimationParam;", "(IZLjava/lang/Integer;J[Lcom/moneyfarm/ds/LottieAnimationParam;)V", "setIconTintColorRes", "colorRes", "setIconDividerHeight", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class HeaderIconMarkdown extends HeaderSimpleMarkdown {
    public static final int $stable = 8;
    private UiComponentHeaderIconMarkdownBinding bindingHeaderIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderIconMarkdown(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderIconMarkdown(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderIconMarkdown(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.HeaderSimpleMarkdown
    protected void inflateView() {
        UiComponentHeaderIconMarkdownBinding inflate = UiComponentHeaderIconMarkdownBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        UiComponentHeaderCommonTextMarkdownBinding bind = UiComponentHeaderCommonTextMarkdownBinding.bind(inflate.getRoot());
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        setBindingHeaderSimple(bind);
        this.bindingHeaderIcon = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            inflate = null;
        }
        inflate.icon.setAdjustViewBounds(true);
    }

    @Override // com.moneyfarm.ui.HeaderSimpleMarkdown, com.moneyfarm.ui.HeaderBaseMarkdown
    public void checkDividersVisibility() {
        super.checkDividersVisibility();
        UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding = this.bindingHeaderIcon;
        UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding2 = null;
        if (uiComponentHeaderIconMarkdownBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            uiComponentHeaderIconMarkdownBinding = null;
        }
        View view = uiComponentHeaderIconMarkdownBinding.dividerIconTitle;
        UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding3 = this.bindingHeaderIcon;
        if (uiComponentHeaderIconMarkdownBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
        } else {
            uiComponentHeaderIconMarkdownBinding2 = uiComponentHeaderIconMarkdownBinding3;
        }
        view.setVisibility((uiComponentHeaderIconMarkdownBinding2.icon.getVisibility() == 0 && getBindingHeaderSimple().title.getVisibility() == 0) ? 0 : 8);
    }

    public final void setIconSize(int resourceHeight, int resourceWidth) {
        UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding = this.bindingHeaderIcon;
        if (uiComponentHeaderIconMarkdownBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            uiComponentHeaderIconMarkdownBinding = null;
        }
        LottieAnimationView icon = uiComponentHeaderIconMarkdownBinding.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        isNotAttached.setImageResourceSize(icon, resourceHeight, resourceWidth);
    }

    public static /* synthetic */ void setIcon$default(HeaderIconMarkdown headerIconMarkdown, int i, Integer num, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        headerIconMarkdown.setIcon(i, num);
    }

    public final void setIcon(int resId, Integer iconGravity) {
        UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding = this.bindingHeaderIcon;
        UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding2 = null;
        if (uiComponentHeaderIconMarkdownBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            uiComponentHeaderIconMarkdownBinding = null;
        }
        LottieAnimationView icon = uiComponentHeaderIconMarkdownBinding.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        DSExtensionsKt.setImageResourceAndHideIfEmpty(icon, resId);
        if (iconGravity != null) {
            iconGravity.intValue();
            UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding3 = this.bindingHeaderIcon;
            if (uiComponentHeaderIconMarkdownBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            } else {
                uiComponentHeaderIconMarkdownBinding2 = uiComponentHeaderIconMarkdownBinding3;
            }
            uiComponentHeaderIconMarkdownBinding2.getRoot().setGravity(iconGravity.intValue());
        }
        checkDividersVisibility();
    }

    public static /* synthetic */ void setUniconsIconWithRoundBG$default(HeaderIconMarkdown headerIconMarkdown, IconInterface iconInterface, int i, int i2, int i3, int i4, Integer num, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i = 22;
        }
        int i6 = i;
        if ((i5 & 4) != 0) {
            i2 = 40;
        }
        int i7 = i2;
        if ((i5 & 8) != 0) {
            i3 = R.color.InterfaceFeedbackInfoStrong;
        }
        int i8 = i3;
        if ((i5 & 16) != 0) {
            i4 = R.color.InterfaceFeedbackInfoLightest;
        }
        int i9 = i4;
        if ((i5 & 32) != 0) {
            num = null;
        }
        headerIconMarkdown.setUniconsIconWithRoundBG(iconInterface, i6, i7, i8, i9, num);
    }

    public final void setUniconsIconWithRoundBG(IconInterface icon, int iconSizeDp, int bgSizeDp, int iconColorRes, int bgColorRes, Integer iconGravity) {
        UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding = this.bindingHeaderIcon;
        UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding2 = null;
        if (uiComponentHeaderIconMarkdownBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            uiComponentHeaderIconMarkdownBinding = null;
        }
        LottieAnimationView icon2 = uiComponentHeaderIconMarkdownBinding.icon;
        Intrinsics.checkNotNullExpressionValue(icon2, "icon");
        isNotAttached.setUniconsIconWithRoundBGAndHideIfEmpty(icon2, icon, iconSizeDp, bgSizeDp, iconColorRes, bgColorRes);
        if (iconGravity != null) {
            iconGravity.intValue();
            UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding3 = this.bindingHeaderIcon;
            if (uiComponentHeaderIconMarkdownBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            } else {
                uiComponentHeaderIconMarkdownBinding2 = uiComponentHeaderIconMarkdownBinding3;
            }
            uiComponentHeaderIconMarkdownBinding2.getRoot().setGravity(iconGravity.intValue());
        }
        checkDividersVisibility();
    }

    public static /* synthetic */ void setAnimation$default(HeaderIconMarkdown headerIconMarkdown, int i, boolean z, Integer num, long j, LottieAnimationParam[] lottieAnimationParamArr, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        Integer num2 = num;
        if ((i2 & 8) != 0) {
            j = 0;
        }
        headerIconMarkdown.setAnimation(i, z, num2, j, lottieAnimationParamArr);
    }

    public final void setAnimation(int resId, boolean loop, Integer iconGravity, long startDelayMillis, LottieAnimationParam... customizationParams) {
        Intrinsics.checkNotNullParameter(customizationParams, "customizationParams");
        UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding = this.bindingHeaderIcon;
        UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding2 = null;
        if (uiComponentHeaderIconMarkdownBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            uiComponentHeaderIconMarkdownBinding = null;
        }
        uiComponentHeaderIconMarkdownBinding.icon.setRepeatCount(loop ? -1 : 0);
        UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding3 = this.bindingHeaderIcon;
        if (uiComponentHeaderIconMarkdownBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            uiComponentHeaderIconMarkdownBinding3 = null;
        }
        LottieAnimationView icon = uiComponentHeaderIconMarkdownBinding3.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        DSExtensionsKt.setAnimationResourceAndHideIfEmpty(icon, resId);
        if (!(customizationParams.length == 0)) {
            UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding4 = this.bindingHeaderIcon;
            if (uiComponentHeaderIconMarkdownBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
                uiComponentHeaderIconMarkdownBinding4 = null;
            }
            LottieAnimationView icon2 = uiComponentHeaderIconMarkdownBinding4.icon;
            Intrinsics.checkNotNullExpressionValue(icon2, "icon");
            DSExtensionsKt.setAnimationCustomization(icon2, (LottieAnimationParam[]) Arrays.copyOf(customizationParams, customizationParams.length));
        }
        if (iconGravity != null) {
            iconGravity.intValue();
            UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding5 = this.bindingHeaderIcon;
            if (uiComponentHeaderIconMarkdownBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
                uiComponentHeaderIconMarkdownBinding5 = null;
            }
            uiComponentHeaderIconMarkdownBinding5.getRoot().setGravity(iconGravity.intValue());
        }
        checkDividersVisibility();
        if (startDelayMillis > 0) {
            postDelayed(new Runnable() { // from class: com.moneyfarm.ui.HeaderIconMarkdown$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    HeaderIconMarkdown.setAnimation$lambda$4(HeaderIconMarkdown.this);
                }
            }, startDelayMillis);
            return;
        }
        UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding6 = this.bindingHeaderIcon;
        if (uiComponentHeaderIconMarkdownBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
        } else {
            uiComponentHeaderIconMarkdownBinding2 = uiComponentHeaderIconMarkdownBinding6;
        }
        uiComponentHeaderIconMarkdownBinding2.icon.playAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAnimation$lambda$4(HeaderIconMarkdown headerIconMarkdown) {
        UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding = headerIconMarkdown.bindingHeaderIcon;
        if (uiComponentHeaderIconMarkdownBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            uiComponentHeaderIconMarkdownBinding = null;
        }
        uiComponentHeaderIconMarkdownBinding.icon.playAnimation();
    }

    public final void setIconTintColorRes(int colorRes) {
        UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding = this.bindingHeaderIcon;
        if (uiComponentHeaderIconMarkdownBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            uiComponentHeaderIconMarkdownBinding = null;
        }
        LottieAnimationView lottieAnimationView = uiComponentHeaderIconMarkdownBinding.icon;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        lottieAnimationView.setColorFilter(DSExtensionsKt.tokenToColor(context, colorRes), PorterDuff.Mode.SRC_IN);
    }

    public final void setIconDividerHeight(int resourceHeight) {
        UiComponentHeaderIconMarkdownBinding uiComponentHeaderIconMarkdownBinding = this.bindingHeaderIcon;
        if (uiComponentHeaderIconMarkdownBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderIcon");
            uiComponentHeaderIconMarkdownBinding = null;
        }
        uiComponentHeaderIconMarkdownBinding.dividerIconTitle.getLayoutParams().height = getResources().getDimensionPixelSize(resourceHeight);
    }
}
