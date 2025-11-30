package com.moneyfarm.ui.charts.performanceChart;

import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PerformanceChart.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/ui/charts/performanceChart/ChartTooltipDefaults;", "", "<init>", "()V", "PADDING_X", "Landroidx/compose/ui/unit/Dp;", "getPADDING_X-D9Ej5fM", "()F", "F", "PADDING_Y", "getPADDING_Y-D9Ej5fM", "SPACING", "getSPACING-D9Ej5fM", "MARGIN", "getMARGIN-D9Ej5fM", "CORNER_RADIUS", "getCORNER_RADIUS-D9Ej5fM", "LINE_ANIMATION_DURATION", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ChartTooltipDefaults {
    private static final float CORNER_RADIUS;
    public static final int LINE_ANIMATION_DURATION = 1500;
    private static final float PADDING_Y;
    public static final ChartTooltipDefaults INSTANCE = new ChartTooltipDefaults();
    private static final float PADDING_X = Dp.m8848constructorimpl(8);
    private static final float SPACING = Dp.m8848constructorimpl(4);
    private static final float MARGIN = Dp.m8848constructorimpl(3);

    private ChartTooltipDefaults() {
    }

    /* renamed from: getPADDING_X-D9Ej5fM, reason: not valid java name */
    public final float m21253getPADDING_XD9Ej5fM() {
        return PADDING_X;
    }

    /* renamed from: getPADDING_Y-D9Ej5fM, reason: not valid java name */
    public final float m21254getPADDING_YD9Ej5fM() {
        return PADDING_Y;
    }

    /* renamed from: getSPACING-D9Ej5fM, reason: not valid java name */
    public final float m21255getSPACINGD9Ej5fM() {
        return SPACING;
    }

    /* renamed from: getMARGIN-D9Ej5fM, reason: not valid java name */
    public final float m21252getMARGIND9Ej5fM() {
        return MARGIN;
    }

    /* renamed from: getCORNER_RADIUS-D9Ej5fM, reason: not valid java name */
    public final float m21251getCORNER_RADIUSD9Ej5fM() {
        return CORNER_RADIUS;
    }

    static {
        float f = 6;
        PADDING_Y = Dp.m8848constructorimpl(f);
        CORNER_RADIUS = Dp.m8848constructorimpl(f);
    }
}
