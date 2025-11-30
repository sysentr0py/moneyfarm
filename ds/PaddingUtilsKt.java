package com.moneyfarm.ds;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaddingUtils.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\u0002¨\u0006\u0003"}, d2 = {"plus", "Landroidx/compose/foundation/layout/PaddingValues;", Request.JsonKeys.OTHER, "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PaddingUtilsKt {
    public static final PaddingValues plus(PaddingValues paddingValues, PaddingValues other) {
        Intrinsics.checkNotNullParameter(paddingValues, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return PaddingKt.m1217PaddingValuesa9UjIt4(Dp.m8848constructorimpl(PaddingKt.calculateStartPadding(paddingValues, LayoutDirection.Ltr) + PaddingKt.calculateStartPadding(other, LayoutDirection.Ltr)), Dp.m8848constructorimpl(paddingValues.getTop() + other.getTop()), Dp.m8848constructorimpl(PaddingKt.calculateEndPadding(paddingValues, LayoutDirection.Ltr) + PaddingKt.calculateEndPadding(other, LayoutDirection.Ltr)), Dp.m8848constructorimpl(paddingValues.getBottom() + other.getBottom()));
    }
}
