package com.moneyfarm.ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.LottieAnimationParam;
import defpackage.isNotAttached;
import io.sentry.Session;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeaderBaseIconMarkdown.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\b\u0001\u0010\u001b\u001a\u00020\u001c2\b\b\u0001\u0010\u001d\u001a\u00020\u001cJ!\u0010\u001e\u001a\u00020\u00192\b\b\u0001\u0010\u001f\u001a\u00020\u001c2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001c¢\u0006\u0002\u0010!JG\u0010\"\u001a\u00020\u00192\b\b\u0001\u0010\u001f\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010%\u001a\u00020&2\u0012\u0010'\u001a\n\u0012\u0006\b\u0001\u0012\u00020)0(\"\u00020)¢\u0006\u0002\u0010*J\u0010\u0010+\u001a\u00020\u00192\b\b\u0001\u0010,\u001a\u00020\u001cJ\u0010\u0010-\u001a\u00020\u00192\b\b\u0001\u0010\u001b\u001a\u00020\u001cR\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006."}, d2 = {"Lcom/moneyfarm/ui/HeaderBaseIconMarkdown;", "Lcom/moneyfarm/ui/HeaderBaseMarkdown;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "animatedIconView", "Lcom/airbnb/lottie/LottieAnimationView;", "getAnimatedIconView", "()Lcom/airbnb/lottie/LottieAnimationView;", "iconView", "Landroid/widget/ImageView;", "getIconView", "()Landroid/widget/ImageView;", "dividerView", "Landroid/view/View;", "getDividerView", "()Landroid/view/View;", "rootLayout", "Landroid/widget/LinearLayout;", "getRootLayout", "()Landroid/widget/LinearLayout;", "checkDividersVisibility", "", "setIconSize", "resourceHeight", "", "resourceWidth", "setIcon", "resId", "iconGravity", "(ILjava/lang/Integer;)V", "setAnimation", "loop", "", "startDelayMillis", "", "customizationParams", "", "Lcom/moneyfarm/ds/LottieAnimationParam;", "(IZLjava/lang/Integer;J[Lcom/moneyfarm/ds/LottieAnimationParam;)V", "setIconTintColorRes", "colorRes", "setIconDividerHeight", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class HeaderBaseIconMarkdown extends HeaderBaseMarkdown {
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HeaderBaseIconMarkdown(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public abstract LottieAnimationView getAnimatedIconView();

    public abstract View getDividerView();

    public abstract ImageView getIconView();

    public abstract LinearLayout getRootLayout();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderBaseIconMarkdown(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ HeaderBaseIconMarkdown(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // com.moneyfarm.ui.HeaderBaseMarkdown
    public void checkDividersVisibility() {
        super.checkDividersVisibility();
        getDividerView().setVisibility((getAnimatedIconView().getVisibility() == 0 && getTitleVisibility() == 0) ? 0 : 8);
    }

    public final void setIconSize(int resourceHeight, int resourceWidth) {
        isNotAttached.setImageResourceSize(getAnimatedIconView(), resourceHeight, resourceWidth);
    }

    public static /* synthetic */ void setIcon$default(HeaderBaseIconMarkdown headerBaseIconMarkdown, int i, Integer num, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setIcon");
        }
        if ((i2 & 2) != 0) {
            num = null;
        }
        headerBaseIconMarkdown.setIcon(i, num);
    }

    public final void setIcon(int resId, Integer iconGravity) {
        DSExtensionsKt.setImageResourceAndHideIfEmpty(getAnimatedIconView(), 0);
        isNotAttached.setImageResourceAndHideIfEmpty(getIconView(), resId);
        if (iconGravity != null) {
            iconGravity.intValue();
            getRootLayout().setGravity(iconGravity.intValue());
        }
        checkDividersVisibility();
    }

    public static /* synthetic */ void setAnimation$default(HeaderBaseIconMarkdown headerBaseIconMarkdown, int i, boolean z, Integer num, long j, LottieAnimationParam[] lottieAnimationParamArr, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setAnimation");
        }
        if ((i2 & 4) != 0) {
            num = null;
        }
        Integer num2 = num;
        if ((i2 & 8) != 0) {
            j = 0;
        }
        headerBaseIconMarkdown.setAnimation(i, z, num2, j, lottieAnimationParamArr);
    }

    public final void setAnimation(int resId, boolean loop, Integer iconGravity, long startDelayMillis, LottieAnimationParam... customizationParams) {
        Intrinsics.checkNotNullParameter(customizationParams, "customizationParams");
        getAnimatedIconView().setRepeatCount(loop ? -1 : 0);
        isNotAttached.setImageResourceAndHideIfEmpty(getIconView(), 0);
        DSExtensionsKt.setAnimationResourceAndHideIfEmpty(getAnimatedIconView(), resId);
        if (!(customizationParams.length == 0)) {
            DSExtensionsKt.setAnimationCustomization(getAnimatedIconView(), (LottieAnimationParam[]) Arrays.copyOf(customizationParams, customizationParams.length));
        }
        if (iconGravity != null) {
            iconGravity.intValue();
            getRootLayout().setGravity(iconGravity.intValue());
        }
        checkDividersVisibility();
        if (startDelayMillis <= 0) {
            getAnimatedIconView().playAnimation();
        } else {
            postDelayed(new Runnable() { // from class: com.moneyfarm.ui.HeaderBaseIconMarkdown$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    HeaderBaseIconMarkdown.setAnimation$lambda$2(HeaderBaseIconMarkdown.this);
                }
            }, startDelayMillis);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAnimation$lambda$2(HeaderBaseIconMarkdown headerBaseIconMarkdown) {
        headerBaseIconMarkdown.getAnimatedIconView().playAnimation();
    }

    public final void setIconTintColorRes(int colorRes) {
        LottieAnimationView animatedIconView = getAnimatedIconView();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        animatedIconView.setColorFilter(DSExtensionsKt.tokenToColor(context, colorRes), PorterDuff.Mode.SRC_IN);
    }

    public final void setIconDividerHeight(int resourceHeight) {
        getDividerView().getLayoutParams().height = getResources().getDimensionPixelSize(resourceHeight);
    }
}
