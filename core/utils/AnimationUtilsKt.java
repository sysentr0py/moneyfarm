package com.moneyfarm.core.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.model.KeyPath;
import com.moneyfarm.ds.LottieAnimationParam;
import kotlin.Metadata;

/* compiled from: AnimationUtils.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a%\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\b\u0001\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"customAnimation", "", "Lcom/moneyfarm/ds/LottieAnimationParam;", "strongColorRes", "", "lightestColorRes", "(II)[Lcom/moneyfarm/ds/LottieAnimationParam;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AnimationUtilsKt {
    public static final LottieAnimationParam[] customAnimation(int i, int i2) {
        return new LottieAnimationParam[]{new LottieAnimationParam(new KeyPath("Symbol", "Shape 1", "Stroke 1"), i), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Fill 1"), i2), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Stroke 1"), i)};
    }
}
