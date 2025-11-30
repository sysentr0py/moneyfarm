package com.moneyfarm.sections.applypromo;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.model.KeyPath;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.LottieAnimationParam;
import kotlin.Metadata;

/* compiled from: ApplyPromo.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/applypromo/ApplyPromo;", "", "<init>", "()V", "CODE", "", "customizeAnimation", "", "Lcom/moneyfarm/ds/LottieAnimationParam;", "resId", "", "(I)[Lcom/moneyfarm/ds/LottieAnimationParam;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ApplyPromo {
    public static final int $stable = 0;
    public static final String CODE = "code";
    public static final ApplyPromo INSTANCE = new ApplyPromo();

    private ApplyPromo() {
    }

    public final LottieAnimationParam[] customizeAnimation(int resId) {
        if (resId == R.raw.ic_animated_confirmation) {
            return new LottieAnimationParam[]{new LottieAnimationParam(new KeyPath("Symbol", "Shape 1", "Stroke 1"), R.color.InterfaceFeedbackPositiveStrong), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Fill 1"), R.color.InterfaceFeedbackPositiveLightest), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Stroke 1"), R.color.InterfaceFeedbackPositiveLightest)};
        }
        if (resId == R.raw.ic_animated_error) {
            return new LottieAnimationParam[]{new LottieAnimationParam(new KeyPath("Symbol", "Shape 1", "Stroke 1"), R.color.InterfaceFeedbackNegativeStrong), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Fill 1"), R.color.InterfaceFeedbackNegativeLightest), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Stroke 1"), R.color.InterfaceFeedbackNegativeLightest)};
        }
        throw new IllegalArgumentException("The customization is not available for the requested resource. Check your code!");
    }
}
