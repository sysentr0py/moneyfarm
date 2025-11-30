package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.foundation.pager.PageSize;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: CustomPageSize.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\b\u001a\u00020\t*\u00020\n2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/CustomPageSize;", "Landroidx/compose/foundation/pager/PageSize;", "<init>", "()V", "PageWidth", "Landroidx/compose/ui/unit/Dp;", "getPageWidth-D9Ej5fM", "()F", "calculateMainAxisPageSize", "", "Landroidx/compose/ui/unit/Density;", "availableSpace", "pageSpacing", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CustomPageSize implements PageSize {
    public static final int $stable = 0;
    public static final CustomPageSize INSTANCE = new CustomPageSize();

    private CustomPageSize() {
    }

    @Override // androidx.compose.foundation.pager.PageSize
    public int calculateMainAxisPageSize(Density density, int i, int i2) {
        Intrinsics.checkNotNullParameter(density, "<this>");
        int mo802roundToPx0680j_4 = density.mo802roundToPx0680j_4(m19187getPageWidthD9Ej5fM());
        if (i <= mo802roundToPx0680j_4) {
            return i;
        }
        if (i >= (mo802roundToPx0680j_4 * 2) + i2) {
            return MathKt.roundToInt((i - i2) / 2.0f);
        }
        return RangesKt.coerceAtLeast(MathKt.roundToInt(i * 0.75d), mo802roundToPx0680j_4);
    }

    /* renamed from: getPageWidth-D9Ej5fM, reason: not valid java name */
    private final float m19187getPageWidthD9Ej5fM() {
        return Dp.m8848constructorimpl(315);
    }
}
