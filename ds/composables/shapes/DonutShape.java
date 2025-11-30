package com.moneyfarm.ds.composables.shapes;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.PreviewUtilsKt;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DonutShape.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/ds/composables/shapes/DonutShape;", "Landroidx/compose/ui/graphics/Shape;", "barWidth", "Landroidx/compose/ui/unit/Dp;", "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBarWidth-D9Ej5fM", "()F", "F", "createOutline", "Landroidx/compose/ui/graphics/Outline$Generic;", RRWebVideoEvent.JsonKeys.SIZE, "Landroidx/compose/ui/geometry/Size;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "density", "Landroidx/compose/ui/unit/Density;", "createOutline-Pq9zytI", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/graphics/Outline$Generic;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class DonutShape implements Shape {
    public static final int $stable = 0;
    private final float barWidth;

    public /* synthetic */ DonutShape(float f, DefaultConstructorMarker defaultConstructorMarker) {
        this(f);
    }

    private DonutShape(float f) {
        this.barWidth = f;
    }

    /* renamed from: getBarWidth-D9Ej5fM, reason: not valid java name and from getter */
    public final float getBarWidth() {
        return this.barWidth;
    }

    @Override // androidx.compose.ui.graphics.Shape
    /* renamed from: createOutline-Pq9zytI */
    public Outline.Generic mo710createOutlinePq9zytI(long size, LayoutDirection layoutDirection, Density density) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Intrinsics.checkNotNullParameter(density, "density");
        Path Path = AndroidPath_androidKt.Path();
        Path.mo5969setFillTypeoQ8Xj4U(PathFillType.INSTANCE.m6398getEvenOddRgk1Os());
        Path.addOval$default(Path, SizeKt.m5924toRectuvyYCjk(size), null, 2, null);
        float mo808toPx0680j_4 = density.mo808toPx0680j_4(this.barWidth);
        Path.addOval$default(Path, new Rect(mo808toPx0680j_4, mo808toPx0680j_4, Float.intBitsToFloat((int) (size >> 32)) - mo808toPx0680j_4, Float.intBitsToFloat((int) (size & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)) - mo808toPx0680j_4), null, 2, null);
        return new Outline.Generic(Path);
    }

    public /* synthetic */ DonutShape(float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Dp.m8848constructorimpl(40) : f, null);
    }
}
