package com.moneyfarm.core.utils;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import io.supercharge.shimmerlayout.ShimmerLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewUtils.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"applyShimmerEffect", "", "Lio/supercharge/shimmerlayout/ShimmerLayout;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ViewUtilsKt {
    public static final void applyShimmerEffect(ShimmerLayout shimmerLayout) {
        Intrinsics.checkNotNullParameter(shimmerLayout, "<this>");
        shimmerLayout.setShimmerAnimationDuration(1500);
        Context context = shimmerLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        shimmerLayout.setShimmerColor(DSExtensionsKt.tokenToColor(context, R.color.SpaceSecondaryRegular));
    }
}
