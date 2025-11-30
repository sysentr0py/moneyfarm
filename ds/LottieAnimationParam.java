package com.moneyfarm.ds;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.model.KeyPath;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DSExtensions.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ds/LottieAnimationParam;", "", "keyPath", "Lcom/airbnb/lottie/model/KeyPath;", "colorRes", "", "<init>", "(Lcom/airbnb/lottie/model/KeyPath;I)V", "getKeyPath", "()Lcom/airbnb/lottie/model/KeyPath;", "getColorRes", "()I", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class LottieAnimationParam {
    public static final int $stable = 8;
    private final int colorRes;
    private final KeyPath keyPath;

    public static /* synthetic */ LottieAnimationParam copy$default(LottieAnimationParam lottieAnimationParam, KeyPath keyPath, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            keyPath = lottieAnimationParam.keyPath;
        }
        if ((i2 & 2) != 0) {
            i = lottieAnimationParam.colorRes;
        }
        return lottieAnimationParam.copy(keyPath, i);
    }

    /* renamed from: component1, reason: from getter */
    public final KeyPath getKeyPath() {
        return this.keyPath;
    }

    /* renamed from: component2, reason: from getter */
    public final int getColorRes() {
        return this.colorRes;
    }

    public final LottieAnimationParam copy(KeyPath keyPath, int colorRes) {
        Intrinsics.checkNotNullParameter(keyPath, "keyPath");
        return new LottieAnimationParam(keyPath, colorRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LottieAnimationParam)) {
            return false;
        }
        LottieAnimationParam lottieAnimationParam = (LottieAnimationParam) other;
        return Intrinsics.areEqual(this.keyPath, lottieAnimationParam.keyPath) && this.colorRes == lottieAnimationParam.colorRes;
    }

    public int hashCode() {
        return (this.keyPath.hashCode() * 31) + Integer.hashCode(this.colorRes);
    }

    public String toString() {
        return "LottieAnimationParam(keyPath=" + this.keyPath + ", colorRes=" + this.colorRes + ")";
    }

    public LottieAnimationParam(KeyPath keyPath, int i) {
        Intrinsics.checkNotNullParameter(keyPath, "keyPath");
        this.keyPath = keyPath;
        this.colorRes = i;
    }

    public final int getColorRes() {
        return this.colorRes;
    }

    public final KeyPath getKeyPath() {
        return this.keyPath;
    }
}
