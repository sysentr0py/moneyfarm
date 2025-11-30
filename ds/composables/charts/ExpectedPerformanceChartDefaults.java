package com.moneyfarm.ds.composables.charts;

import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IbbotsonChart.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/ds/composables/charts/ExpectedPerformanceChartDefaults;", "", "<init>", "()V", "LINE_STROKE_WIDTH", "Landroidx/compose/ui/unit/Dp;", "getLINE_STROKE_WIDTH-D9Ej5fM", "()F", "F", "DRAG_INDICATOR_STROKE_WIDTH", "getDRAG_INDICATOR_STROKE_WIDTH-D9Ej5fM", "DOT_RADIUS", "getDOT_RADIUS-D9Ej5fM", "DOT_BORDER_RADIUS", "getDOT_BORDER_RADIUS-D9Ej5fM", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ExpectedPerformanceChartDefaults {
    public static final ExpectedPerformanceChartDefaults INSTANCE = new ExpectedPerformanceChartDefaults();
    private static final float LINE_STROKE_WIDTH = Dp.m8848constructorimpl(3);
    private static final float DRAG_INDICATOR_STROKE_WIDTH = Dp.m8848constructorimpl(1);
    private static final float DOT_RADIUS = Dp.m8848constructorimpl(4);
    private static final float DOT_BORDER_RADIUS = Dp.m8848constructorimpl(6);

    private ExpectedPerformanceChartDefaults() {
    }

    /* renamed from: getLINE_STROKE_WIDTH-D9Ej5fM, reason: not valid java name */
    public final float m12264getLINE_STROKE_WIDTHD9Ej5fM() {
        return LINE_STROKE_WIDTH;
    }

    /* renamed from: getDRAG_INDICATOR_STROKE_WIDTH-D9Ej5fM, reason: not valid java name */
    public final float m12263getDRAG_INDICATOR_STROKE_WIDTHD9Ej5fM() {
        return DRAG_INDICATOR_STROKE_WIDTH;
    }

    /* renamed from: getDOT_RADIUS-D9Ej5fM, reason: not valid java name */
    public final float m12262getDOT_RADIUSD9Ej5fM() {
        return DOT_RADIUS;
    }

    /* renamed from: getDOT_BORDER_RADIUS-D9Ej5fM, reason: not valid java name */
    public final float m12261getDOT_BORDER_RADIUSD9Ej5fM() {
        return DOT_BORDER_RADIUS;
    }
}
