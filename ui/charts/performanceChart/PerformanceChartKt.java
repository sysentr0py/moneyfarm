package com.moneyfarm.ui.charts.performanceChart;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.icu.util.Calendar;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.MenuKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.profileinstaller.ProfileVerifier;
import com.google.logging.type.LogSeverity;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import com.moneyfarm.ds.composables.PreviewUtilsKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.ui.common.PerformanceLinearChartView;
import com.moneyfarm.ui.models.TimeFrame;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: PerformanceChart.kt */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a_\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u008b\u0001\u0010\u0018\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010#\u001a\u00020\u000b2\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001a0&0%2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,H\u0007¢\u0006\u0004\b-\u0010.\u001a;\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\"2\u0006\u00102\u001a\u00020\"2\u0006\u00103\u001a\u00020\"2\u0006\u00104\u001a\u00020\"2\u0006\u00105\u001a\u00020\"2\u0006\u00106\u001a\u00020\"¢\u0006\u0002\u00107\u001a#\u00108\u001a\u00020\u0019*\u0002092\u0006\u0010:\u001a\u00020\"2\u0006\u0010;\u001a\u00020\rH\u0002¢\u0006\u0004\b<\u0010=\u001a;\u0010>\u001a\u00020\u0019*\u0002092\f\u0010?\u001a\b\u0012\u0004\u0012\u0002000%2\u0006\u0010;\u001a\u00020\r2\u0006\u0010@\u001a\u00020\"2\b\b\u0002\u0010A\u001a\u00020\"H\u0002¢\u0006\u0004\bB\u0010C\u001aq\u0010D\u001a\u00020\u0019*\u0002092\u0006\u0010E\u001a\u00020\u001e2\u0006\u0010F\u001a\u00020\r2\u0006\u0010G\u001a\u00020\r2\u0006\u0010H\u001a\u00020\r2\u0006\u0010I\u001a\u00020\t2\f\u0010?\u001a\b\u0012\u0004\u0012\u0002000%2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020K2\u0006\u0010M\u001a\u00020\u00152\u0006\u0010N\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\rH\u0002¢\u0006\u0004\bO\u0010P\u001ad\u0010Q\u001a\u00020R*\u0002092\u0006\u0010S\u001a\u00020\"2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020K2\u0006\u0010M\u001a\u00020\u00152\u0006\u0010N\u001a\u00020\u00152\u0006\u0010T\u001a\u00020\"2\b\b\u0002\u0010U\u001a\u00020\"2\b\b\u0002\u0010V\u001a\u00020\"2\b\b\u0002\u0010W\u001a\u00020\"2\b\b\u0002\u0010X\u001a\u00020\"H\u0002\u001aC\u0010Y\u001a\u00020\u0019*\u0002092\u0006\u0010Z\u001a\u00020R2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020K2\u0006\u0010M\u001a\u00020\u00152\u0006\u0010N\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\rH\u0002¢\u0006\u0004\b[\u0010\\\u001aM\u0010]\u001a\u00020\u0019*\u0002092\u0006\u0010^\u001a\u0002002\u0006\u0010_\u001a\u00020K2\u0006\u0010*\u001a\u00020\r2\u0006\u0010`\u001a\u00020\u00152\u0006\u0010a\u001a\u00020\"2\u0006\u0010b\u001a\u00020\"2\b\b\u0002\u0010c\u001a\u00020dH\u0002¢\u0006\u0004\be\u0010f\u001a.\u0010g\u001a\u00020K2\b\u0010h\u001a\u0004\u0018\u00010i2\u0006\u0010'\u001a\u00020(2\b\u0010j\u001a\u0004\u0018\u00010i2\b\u0010k\u001a\u0004\u0018\u00010iH\u0002\u001a\r\u0010l\u001a\u00020\u0019H\u0003¢\u0006\u0002\u0010m\"\u001b\u0010\u0000\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006n²\u0006\n\u0010E\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010I\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010o\u001a\u00020\"X\u008a\u0084\u0002"}, d2 = {"dashPathEffect", "Landroidx/compose/ui/graphics/PathEffect;", "getDashPathEffect", "()Landroidx/compose/ui/graphics/PathEffect;", "dashPathEffect$delegate", "Lkotlin/Lazy;", "YEAR_IN_MILLIS", "", "MIN_DECIMALS_FORMATTER", "", "ChartDefaults", "Lcom/moneyfarm/ui/charts/performanceChart/PerformanceChartStyle;", "axisLineColor", "Landroidx/compose/ui/graphics/Color;", "infoBarColor", "tooltipDotBorderColor", "tooltipBackgroundColor", "tooltipTextColor", "tooltipTitleColor", "tooltipDescriptionColor", "textLabel3", "Landroidx/compose/ui/text/TextStyle;", "ChartDefaults-0noe2pg", "(JJJJJJJLandroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;II)Lcom/moneyfarm/ui/charts/performanceChart/PerformanceChartStyle;", "PerformanceChart", "", ExifInterface.GPS_DIRECTION_TRUE, "modifier", "Landroidx/compose/ui/Modifier;", "animateLine", "", "pulseLastPoint", "showTrendLine", "trendLineValue", "", "colors", "list", "", "Lcom/moneyfarm/ui/charts/performanceChart/ChartEntry;", "timeFrame", "Lcom/moneyfarm/ui/models/TimeFrame;", "colorLine", "backgroundColor", "onPerformanceChartListener", "Lcom/moneyfarm/ui/common/PerformanceLinearChartView$OnPerformanceLinearChartListener;", "PerformanceChart-x_PqTlM", "(Landroidx/compose/ui/Modifier;ZZZLjava/lang/Float;Lcom/moneyfarm/ui/charts/performanceChart/PerformanceChartStyle;Ljava/util/List;Lcom/moneyfarm/ui/models/TimeFrame;JJLcom/moneyfarm/ui/common/PerformanceLinearChartView$OnPerformanceLinearChartListener;Landroidx/compose/runtime/Composer;III)V", "normalizeYPoint", "Landroidx/compose/ui/geometry/Offset;", "value", "xValue", "maxY", "minY", "chartTop", "chartHeight", "(FFFFFF)J", "drawHorizontalLine", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "zeroY", TypedValues.Custom.S_COLOR, "drawHorizontalLine-mxwnekA", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJ)V", "drawChartLines", "points", "strokeWidth", "progress", "drawChartLines-XO-JAsU", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Ljava/util/List;JFF)V", "drawVerticalBar", "showBar", "lineColor", "dotBorderColor", "dotBackgroundColor", "barIndex", "title", "", "description", "titleStyle", "descriptionStyle", "drawVerticalBar-rLiIaPs", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;ZJJJILjava/util/List;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;J)V", "calculateTooltipLayout", "Lcom/moneyfarm/ui/charts/performanceChart/TooltipLayoutInfo;", "barX", "chartWidth", "paddingX", "paddingY", "spacing", "margin", "drawBarLabel", "tooltipLayoutInfo", "drawBarLabel-PE3pjmc", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Lcom/moneyfarm/ui/charts/performanceChart/TooltipLayoutInfo;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;J)V", "drawFirstValueLabel", "point", "label", "labelStyle", "labelPaddingX", "labelPaddingY", "position", "Lcom/moneyfarm/ui/charts/performanceChart/LabelPosition;", "drawFirstValueLabel-Lhz8_m8", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JLjava/lang/String;JLandroidx/compose/ui/text/TextStyle;FFLcom/moneyfarm/ui/charts/performanceChart/LabelPosition;)V", "formatTooltipDescription", StringLookupFactory.KEY_DATE, "Ljava/util/Date;", "firstRangeDate", "lastRangeDate", "PreviewPerformanceChart", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "pulseAnim"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PerformanceChartKt {
    public static final int MIN_DECIMALS_FORMATTER = 4;
    public static final long YEAR_IN_MILLIS = 31536000000L;
    private static final Lazy dashPathEffect$delegate = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.ui.charts.performanceChart.PerformanceChartKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            PathEffect dashPathEffect_delegate$lambda$0;
            dashPathEffect_delegate$lambda$0 = PerformanceChartKt.dashPathEffect_delegate$lambda$0();
            return dashPathEffect_delegate$lambda$0;
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PerformanceChart_x_PqTlM$lambda$1(Modifier modifier, boolean z, boolean z2, boolean z3, Float f, PerformanceChartStyle performanceChartStyle, List list, TimeFrame timeFrame, long j, long j2, PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener, int i, int i2, int i3, Composer composer, int i4) {
        m21260PerformanceChartx_PqTlM(modifier, z, z2, z3, f, performanceChartStyle, list, timeFrame, j, j2, onPerformanceLinearChartListener, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PerformanceChart_x_PqTlM$lambda$30(Modifier modifier, boolean z, boolean z2, boolean z3, Float f, PerformanceChartStyle performanceChartStyle, List list, TimeFrame timeFrame, long j, long j2, PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener, int i, int i2, int i3, Composer composer, int i4) {
        m21260PerformanceChartx_PqTlM(modifier, z, z2, z3, f, performanceChartStyle, list, timeFrame, j, j2, onPerformanceLinearChartListener, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewPerformanceChart$lambda$41(int i, Composer composer, int i2) {
        PreviewPerformanceChart(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PathEffect dashPathEffect_delegate$lambda$0() {
        return PathEffect.Companion.dashPathEffect$default(PathEffect.INSTANCE, new float[]{10.0f, 10.0f}, 0.0f, 2, null);
    }

    private static final PathEffect getDashPathEffect() {
        return (PathEffect) dashPathEffect$delegate.getValue();
    }

    /* renamed from: ChartDefaults-0noe2pg, reason: not valid java name */
    public static final PerformanceChartStyle m21259ChartDefaults0noe2pg(long j, long j2, long j3, long j4, long j5, long j6, long j7, TextStyle textStyle, Composer composer, int i, int i2) {
        ComposerKt.sourceInformationMarkerStart(composer, -1577399778, "C(ChartDefaults)N(axisLineColor:c#ui.graphics.Color,infoBarColor:c#ui.graphics.Color,tooltipDotBorderColor:c#ui.graphics.Color,tooltipBackgroundColor:c#ui.graphics.Color,tooltipTextColor:c#ui.graphics.Color,tooltipTitleColor:c#ui.graphics.Color,tooltipDescriptionColor:c#ui.graphics.Color,textLabel3)102@3764L6,103@3841L6,104@3926L6,105@4015L6,106@4090L6,107@4161L6,108@4240L6,109@4312L10:PerformanceChart.kt#2a9ma6");
        long m12587getRegular0d7_KjU = (i2 & 1) != 0 ? MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getNeutral().m12587getRegular0d7_KjU() : j;
        long m12588getStrong0d7_KjU = (i2 & 2) != 0 ? MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getNeutral().m12588getStrong0d7_KjU() : j2;
        long m12376getStrong0d7_KjU = (i2 & 4) != 0 ? MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAccent().getOnToken().getPrimary().m12376getStrong0d7_KjU() : j3;
        long m12618getRegular0d7_KjU = (i2 & 8) != 0 ? MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getSpace().getPrimary().m12618getRegular0d7_KjU() : j4;
        long m12661getLight0d7_KjU = (i2 & 16) != 0 ? MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU() : j5;
        long m12666getRegular0d7_KjU = (i2 & 32) != 0 ? MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU() : j6;
        long m12677getLight0d7_KjU = (i2 & 64) != 0 ? MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU() : j7;
        TextStyle label3 = (i2 & 128) != 0 ? MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel3() : textStyle;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1577399778, i, -1, "com.moneyfarm.ui.charts.performanceChart.ChartDefaults (PerformanceChart.kt:110)");
        }
        PerformanceChartStyle performanceChartStyle = new PerformanceChartStyle(m12587getRegular0d7_KjU, m12588getStrong0d7_KjU, m12376getStrong0d7_KjU, m12618getRegular0d7_KjU, m12661getLight0d7_KjU, m12666getRegular0d7_KjU, m12677getLight0d7_KjU, label3, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return performanceChartStyle;
    }

    /* JADX WARN: Code restructure failed: missing block: B:182:0x0748, code lost:
    
        if (r3.changedInstance(r5) != false) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0778, code lost:
    
        if (r3.changed(r6) == false) goto L303;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x07a4  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0806  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x08c7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0890  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0767  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x075b  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0167  */
    /* renamed from: PerformanceChart-x_PqTlM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> void m21260PerformanceChartx_PqTlM(Modifier modifier, boolean z, boolean z2, boolean z3, Float f, PerformanceChartStyle performanceChartStyle, final List<ChartEntry<T>> list, final TimeFrame timeFrame, final long j, final long j2, PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener2;
        int i9;
        int i10;
        Composer composer2;
        final Modifier modifier2;
        final boolean z4;
        final boolean z5;
        final boolean z6;
        final Float f2;
        final PerformanceChartStyle performanceChartStyle2;
        final PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener3;
        ScopeUpdateScope endRestartGroup;
        Modifier.Companion companion;
        Composer composer3;
        char c;
        PerformanceChartStyle performanceChartStyle3;
        final boolean z7;
        int i11;
        boolean z8;
        boolean z9;
        final Float f3;
        final PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener4;
        int i12;
        Float valueOf;
        Float valueOf2;
        boolean z10;
        ColumnScopeInstance columnScopeInstance;
        MutableState mutableState;
        PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener5;
        int i13;
        int i14;
        Animatable animatable;
        float f4;
        String str;
        Composer composer4;
        float f5;
        PerformanceChartStyle performanceChartStyle4;
        int i15;
        Modifier modifier3;
        int i16;
        Composer composer5;
        MutableFloatState mutableFloatState;
        MutableState mutableState2;
        PerformanceChartKt$PerformanceChart$3$1$1 performanceChartKt$PerformanceChart$3$1$1;
        TimeFrame timeFrame2;
        boolean z11;
        PerformanceChartStyle performanceChartStyle5;
        boolean z12;
        boolean changed;
        Object rememberedValue;
        Modifier modifier4;
        final MutableState mutableState3;
        PerformanceChartStyle performanceChartStyle6;
        PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener6;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(timeFrame, "timeFrame");
        Composer startRestartGroup = composer.startRestartGroup(1929597688);
        ComposerKt.sourceInformation(startRestartGroup, "C(PerformanceChart)N(modifier,animateLine,pulseLastPoint,showTrendLine,trendLineValue,colors,list,timeFrame,colorLine:c#ui.graphics.Color,backgroundColor:c#ui.graphics.Color,onPerformanceChartListener)141@5370L246,150@5637L40,151@5729L336,151@5682L383,165@6330L8243:PerformanceChart.kt#2a9ma6");
        int i17 = i3 & 1;
        if (i17 != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i18 = i3 & 2;
        if (i18 != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= startRestartGroup.changed(z) ? 32 : 16;
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else if ((i & 384) == 0) {
                i4 |= startRestartGroup.changed(z2) ? 256 : 128;
                i6 = i3 & 8;
                if (i6 != 0) {
                    i4 |= 3072;
                } else if ((i & 3072) == 0) {
                    i4 |= startRestartGroup.changed(z3) ? 2048 : 1024;
                    i7 = i3 & 16;
                    if (i7 == 0) {
                        i4 |= 24576;
                    } else if ((i & 24576) == 0) {
                        i4 |= startRestartGroup.changed(f) ? 16384 : 8192;
                        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i4 |= ((i3 & 32) == 0 && startRestartGroup.changed(performanceChartStyle)) ? 131072 : 65536;
                        }
                        if ((i & 1572864) == 0) {
                            i4 |= startRestartGroup.changedInstance(list) ? 1048576 : 524288;
                        }
                        if ((i & 12582912) == 0) {
                            i4 |= (i & 16777216) == 0 ? startRestartGroup.changed(timeFrame) : startRestartGroup.changedInstance(timeFrame) ? 8388608 : 4194304;
                        }
                        if ((i & 100663296) == 0) {
                            i4 |= startRestartGroup.changed(j) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                        }
                        if ((i & 805306368) == 0) {
                            i4 |= startRestartGroup.changed(j2) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
                        }
                        i8 = i3 & 1024;
                        if (i8 != 0) {
                            i10 = i2 | 6;
                            onPerformanceLinearChartListener2 = onPerformanceLinearChartListener;
                        } else {
                            onPerformanceLinearChartListener2 = onPerformanceLinearChartListener;
                            if ((i2 & 6) != 0) {
                                i9 = i2;
                                if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i9 & 3) != 2, i4 & 1)) {
                                    composer2 = startRestartGroup;
                                    composer2.skipToGroupEnd();
                                    modifier2 = modifier;
                                    z4 = z;
                                    z5 = z2;
                                    z6 = z3;
                                    f2 = f;
                                    performanceChartStyle2 = performanceChartStyle;
                                    onPerformanceLinearChartListener3 = onPerformanceLinearChartListener;
                                } else {
                                    startRestartGroup.startDefaults();
                                    ComposerKt.sourceInformation(startRestartGroup, "128@4976L15");
                                    if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                                        companion = i17 != 0 ? Modifier.INSTANCE : modifier;
                                        boolean z13 = i18 != 0 ? true : z;
                                        boolean z14 = i5 != 0 ? true : z2;
                                        boolean z15 = i6 != 0 ? true : z3;
                                        Float f6 = i7 != 0 ? null : f;
                                        if ((i3 & 32) != 0) {
                                            c = 256;
                                            performanceChartStyle3 = m21259ChartDefaults0noe2pg(0L, 0L, 0L, 0L, 0L, 0L, 0L, null, startRestartGroup, 0, 255);
                                            composer3 = startRestartGroup;
                                            i4 &= -458753;
                                        } else {
                                            composer3 = startRestartGroup;
                                            c = 256;
                                            performanceChartStyle3 = performanceChartStyle;
                                        }
                                        z7 = z13;
                                        i11 = i4;
                                        z8 = z14;
                                        z9 = z15;
                                        f3 = f6;
                                        onPerformanceLinearChartListener4 = i8 != 0 ? null : onPerformanceLinearChartListener;
                                    } else {
                                        startRestartGroup.skipToGroupEnd();
                                        if ((i3 & 32) != 0) {
                                            i4 &= -458753;
                                        }
                                        companion = modifier;
                                        z8 = z2;
                                        z9 = z3;
                                        f3 = f;
                                        composer3 = startRestartGroup;
                                        i11 = i4;
                                        onPerformanceLinearChartListener4 = onPerformanceLinearChartListener2;
                                        z7 = z;
                                        performanceChartStyle3 = performanceChartStyle;
                                    }
                                    composer3.endDefaults();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1929597688, i11, i9, "com.moneyfarm.ui.charts.performanceChart.PerformanceChart (PerformanceChart.kt:134)");
                                    }
                                    if (list.isEmpty()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                        ScopeUpdateScope endRestartGroup2 = composer3.endRestartGroup();
                                        if (endRestartGroup2 != null) {
                                            final Modifier modifier5 = companion;
                                            final boolean z16 = z9;
                                            final PerformanceChartStyle performanceChartStyle7 = performanceChartStyle3;
                                            final boolean z17 = z8;
                                            endRestartGroup2.updateScope(new Function2() { // from class: com.moneyfarm.ui.charts.performanceChart.PerformanceChartKt$$ExternalSyntheticLambda1
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj, Object obj2) {
                                                    Unit PerformanceChart_x_PqTlM$lambda$1;
                                                    PerformanceChart_x_PqTlM$lambda$1 = PerformanceChartKt.PerformanceChart_x_PqTlM$lambda$1(Modifier.this, z7, z17, z16, f3, performanceChartStyle7, list, timeFrame, j, j2, onPerformanceLinearChartListener4, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                                    return PerformanceChart_x_PqTlM$lambda$1;
                                                }
                                            });
                                            return;
                                        }
                                        return;
                                    }
                                    boolean z18 = z7;
                                    final Float f7 = f3;
                                    final boolean z19 = z9;
                                    PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener7 = onPerformanceLinearChartListener4;
                                    PerformanceChartStyle performanceChartStyle8 = performanceChartStyle3;
                                    final boolean z20 = z8;
                                    Modifier modifier6 = companion;
                                    Composer composer6 = composer3;
                                    ComposerKt.sourceInformationMarkerStart(composer6, -1082472914, "CC(remember):PerformanceChart.kt#9igjgp");
                                    boolean changed2 = composer6.changed(list);
                                    Object rememberedValue2 = composer6.rememberedValue();
                                    if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        ListIterator<ChartEntry<T>> listIterator = list.listIterator(list.size());
                                        while (true) {
                                            if (listIterator.hasPrevious()) {
                                                if (!Float.isNaN(listIterator.previous().getY())) {
                                                    i12 = listIterator.nextIndex();
                                                    break;
                                                }
                                            } else {
                                                i12 = -1;
                                                break;
                                            }
                                        }
                                        rememberedValue2 = Float.valueOf(i12 == -1 ? 0.0f : i12 / RangesKt.coerceAtLeast(list.size() - 1, 1));
                                        composer6.updateRememberedValue(rememberedValue2);
                                    }
                                    float floatValue = ((Number) rememberedValue2).floatValue();
                                    ComposerKt.sourceInformationMarkerEnd(composer6);
                                    ComposerKt.sourceInformationMarkerStart(composer6, -1082464576, "CC(remember):PerformanceChart.kt#9igjgp");
                                    int i19 = i11 & b.p;
                                    boolean z21 = i19 == 32;
                                    Object rememberedValue3 = composer6.rememberedValue();
                                    if (z21 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                        Animatable Animatable$default = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                                        composer6.updateRememberedValue(Animatable$default);
                                        rememberedValue3 = Animatable$default;
                                    }
                                    Animatable animatable2 = (Animatable) rememberedValue3;
                                    ComposerKt.sourceInformationMarkerEnd(composer6);
                                    Boolean valueOf3 = Boolean.valueOf(z18);
                                    Float valueOf4 = Float.valueOf(floatValue);
                                    ComposerKt.sourceInformationMarkerStart(composer6, -1082461336, "CC(remember):PerformanceChart.kt#9igjgp");
                                    boolean changedInstance = (i19 == 32) | composer6.changedInstance(animatable2) | composer6.changed(floatValue);
                                    PerformanceChartKt$PerformanceChart$2$1 rememberedValue4 = composer6.rememberedValue();
                                    if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue4 = new PerformanceChartKt$PerformanceChart$2$1(z18, animatable2, floatValue, null);
                                        composer6.updateRememberedValue(rememberedValue4);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composer6);
                                    EffectsKt.LaunchedEffect(valueOf3, valueOf4, (Function2) rememberedValue4, composer6, (i11 >> 3) & 14);
                                    List<ChartEntry<T>> list2 = list;
                                    ArrayList arrayList = new ArrayList();
                                    for (T t : list2) {
                                        if (!Float.isNaN(((ChartEntry) t).getY())) {
                                            arrayList.add(t);
                                        }
                                    }
                                    Iterator<T> it = arrayList.iterator();
                                    if (it.hasNext()) {
                                        float y = ((ChartEntry) it.next()).getY();
                                        while (it.hasNext()) {
                                            y = Math.max(y, ((ChartEntry) it.next()).getY());
                                        }
                                        valueOf = Float.valueOf(y);
                                    } else {
                                        valueOf = null;
                                    }
                                    float floatValue2 = valueOf != null ? valueOf.floatValue() : 0.0f;
                                    ArrayList arrayList2 = new ArrayList();
                                    for (T t2 : list2) {
                                        if (!Float.isNaN(((ChartEntry) t2).getY())) {
                                            arrayList2.add(t2);
                                        }
                                    }
                                    Iterator<T> it2 = arrayList2.iterator();
                                    if (it2.hasNext()) {
                                        float y2 = ((ChartEntry) it2.next()).getY();
                                        while (it2.hasNext()) {
                                            y2 = Math.min(y2, ((ChartEntry) it2.next()).getY());
                                        }
                                        valueOf2 = Float.valueOf(y2);
                                    } else {
                                        valueOf2 = null;
                                    }
                                    float floatValue3 = valueOf2 != null ? valueOf2.floatValue() : 0.0f;
                                    int min = Math.min(Math.max(new BigDecimal(String.valueOf(floatValue2)).scale(), new BigDecimal(String.valueOf(floatValue3)).scale()), 4);
                                    ComposerKt.sourceInformationMarkerStart(composer6, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer6, 0);
                                    int i20 = i11;
                                    ComposerKt.sourceInformationMarkerStart(composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer6, 0));
                                    CompositionLocalMap currentCompositionLocalMap = composer6.getCurrentCompositionLocalMap();
                                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer6, modifier6);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    ComposerKt.sourceInformationMarkerStart(composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!(composer6.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer6.startReusableNode();
                                    if (composer6.getInserting()) {
                                        composer6.createNode(constructor);
                                    } else {
                                        composer6.useNode();
                                    }
                                    Composer m5397constructorimpl = Updater.m5397constructorimpl(composer6);
                                    Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                                    }
                                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer6, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(composer6, 2010371823, "C166@6372L34,186@7101L7,187@7153L33,189@7221L43,210@7987L898,230@8896L5022,204@7762L6156:PerformanceChart.kt#2a9ma6");
                                    ComposerKt.sourceInformationMarkerStart(composer6, 203390340, "CC(remember):PerformanceChart.kt#9igjgp");
                                    Object rememberedValue5 = composer6.rememberedValue();
                                    if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                        composer6.updateRememberedValue(rememberedValue5);
                                    }
                                    MutableState mutableState4 = (MutableState) rememberedValue5;
                                    ComposerKt.sourceInformationMarkerEnd(composer6);
                                    if (PerformanceChart_x_PqTlM$lambda$29$lambda$11(mutableState4)) {
                                        z10 = z18;
                                        columnScopeInstance = columnScopeInstance2;
                                        mutableState = mutableState4;
                                        onPerformanceLinearChartListener5 = onPerformanceLinearChartListener7;
                                        i13 = i9;
                                        i14 = min;
                                        animatable = animatable2;
                                        f4 = floatValue2;
                                        str = "CC(remember):PerformanceChart.kt#9igjgp";
                                        composer4 = composer6;
                                        f5 = floatValue3;
                                        performanceChartStyle4 = performanceChartStyle8;
                                        i15 = i20;
                                        modifier3 = modifier6;
                                        i16 = 0;
                                        composer4.startReplaceGroup(2010749185);
                                        ComposerKt.sourceInformation(composer4, "183@7006L39");
                                        SpacerKt.Spacer(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), composer4, 0);
                                        composer4.endReplaceGroup();
                                    } else {
                                        composer6.startReplaceGroup(2010206964);
                                        ComposerKt.sourceInformation(composer6, "179@6882L10,180@6939L6,169@6444L532");
                                        Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 11, null);
                                        String formatHeadingPriceValue = onPerformanceLinearChartListener7 != null ? onPerformanceLinearChartListener7.formatHeadingPriceValue(floatValue2, min, false) : null;
                                        if (formatHeadingPriceValue == null) {
                                            formatHeadingPriceValue = "";
                                        }
                                        onPerformanceLinearChartListener5 = onPerformanceLinearChartListener7;
                                        i13 = i9;
                                        modifier3 = modifier6;
                                        columnScopeInstance = columnScopeInstance2;
                                        mutableState = mutableState4;
                                        f4 = floatValue2;
                                        str = "CC(remember):PerformanceChart.kt#9igjgp";
                                        performanceChartStyle4 = performanceChartStyle8;
                                        i14 = min;
                                        i15 = i20;
                                        i16 = 0;
                                        animatable = animatable2;
                                        f5 = floatValue3;
                                        z10 = z18;
                                        TextKt.m2626Text4IGK_g(formatHeadingPriceValue, m1225paddingqDBjuR0$default, MoneyfarmTheme.INSTANCE.getColors(composer6, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8705getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer6, MoneyfarmTheme.$stable).getBody2(), composer6, 0, 0, 65016);
                                        composer4 = composer6;
                                        composer4.endReplaceGroup();
                                    }
                                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart(composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object consume = composer4.consume(localContext);
                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                    final float dpToPx = isNotAttached.dpToPx(2, (Context) consume);
                                    String str2 = str;
                                    ComposerKt.sourceInformationMarkerStart(composer4, 203415331, str2);
                                    Object rememberedValue6 = composer4.rememberedValue();
                                    if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue6 = SnapshotIntStateKt.mutableIntStateOf(i16);
                                        composer4.updateRememberedValue(rememberedValue6);
                                    }
                                    final MutableIntState mutableIntState = (MutableIntState) rememberedValue6;
                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                    InfiniteTransition rememberInfiniteTransition = InfiniteTransitionKt.rememberInfiniteTransition("pulse", composer4, 6, i16);
                                    if (z20) {
                                        composer4.startReplaceGroup(2011074344);
                                        ComposerKt.sourceInformation(composer4, "191@7343L333");
                                        mutableFloatState = InfiniteTransitionKt.animateFloat(rememberInfiniteTransition, 1.0f, 1.5f, AnimationSpecKt.m536infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(LogSeverity.EMERGENCY_VALUE, i16, EasingKt.getLinearOutSlowInEasing(), 2, null), RepeatMode.Reverse, 0L, 4, null), "pulseAnim", composer4, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
                                        composer5 = composer4;
                                        composer5.endReplaceGroup();
                                    } else {
                                        composer5 = composer4;
                                        composer5.startReplaceGroup(2011443492);
                                        ComposerKt.sourceInformation(composer5, "201@7706L36");
                                        ComposerKt.sourceInformationMarkerStart(composer5, 203433030, str2);
                                        Object rememberedValue7 = composer5.rememberedValue();
                                        if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                            rememberedValue7 = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);
                                            composer5.updateRememberedValue(rememberedValue7);
                                        }
                                        ComposerKt.sourceInformationMarkerEnd(composer5);
                                        composer5.endReplaceGroup();
                                        mutableFloatState = (MutableFloatState) rememberedValue7;
                                    }
                                    Modifier m1259height3ABfNKs = SizeKt.m1259height3ABfNKs(ColumnScope.weight$default(columnScopeInstance, PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM(), 1, null), 1.0f, false, 2, null), Dp.m8848constructorimpl(304));
                                    ComposerKt.sourceInformationMarkerStart(composer5, 203442884, str2);
                                    boolean changedInstance2 = composer5.changedInstance(list);
                                    Object rememberedValue8 = composer5.rememberedValue();
                                    if (changedInstance2 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                        mutableState2 = mutableState;
                                        performanceChartKt$PerformanceChart$3$1$1 = new PerformanceChartKt$PerformanceChart$3$1$1(list, mutableIntState, mutableState2);
                                        composer5.updateRememberedValue(performanceChartKt$PerformanceChart$3$1$1);
                                    } else {
                                        performanceChartKt$PerformanceChart$3$1$1 = rememberedValue8;
                                        mutableState2 = mutableState;
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(m1259height3ABfNKs, list, (PointerInputEventHandler) performanceChartKt$PerformanceChart$3$1$1);
                                    ComposerKt.sourceInformationMarkerStart(composer5, 203476096, str2);
                                    final float f8 = f4;
                                    final float f9 = f5;
                                    int i21 = i15;
                                    final Animatable animatable3 = animatable;
                                    boolean changedInstance3 = ((234881024 & i21) == 67108864) | composer5.changedInstance(list) | composer5.changed(f8) | composer5.changed(f9) | composer5.changed(dpToPx) | composer5.changedInstance(animatable3);
                                    if ((29360128 & i21) != 8388608) {
                                        if ((i21 & 16777216) != 0) {
                                            timeFrame2 = timeFrame;
                                        } else {
                                            timeFrame2 = timeFrame;
                                        }
                                        z11 = false;
                                        boolean z22 = changedInstance3 | z11 | ((i21 & 7168) != 2048) | ((57344 & i21) != 16384);
                                        if (((458752 & i21) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
                                            performanceChartStyle5 = performanceChartStyle4;
                                        } else {
                                            performanceChartStyle5 = performanceChartStyle4;
                                        }
                                        if ((i21 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 131072) {
                                            z12 = false;
                                            changed = z22 | z12 | ((i13 & 14) == 4) | ((i21 & 896) == 256) | composer5.changed(mutableFloatState) | ((1879048192 & i21) == 536870912);
                                            rememberedValue = composer5.rememberedValue();
                                            if (!changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                                final float f10 = 0.25f;
                                                final State state = mutableFloatState;
                                                final float f11 = 0.75f;
                                                Composer composer7 = composer5;
                                                final float f12 = 12.0f;
                                                modifier4 = pointerInput;
                                                final PerformanceChartStyle performanceChartStyle9 = performanceChartStyle5;
                                                mutableState3 = mutableState2;
                                                final PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener8 = onPerformanceLinearChartListener5;
                                                final TimeFrame timeFrame3 = timeFrame2;
                                                Function1 function1 = new Function1() { // from class: com.moneyfarm.ui.charts.performanceChart.PerformanceChartKt$$ExternalSyntheticLambda2
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        Unit PerformanceChart_x_PqTlM$lambda$29$lambda$28$lambda$27;
                                                        PerformanceChart_x_PqTlM$lambda$29$lambda$28$lambda$27 = PerformanceChartKt.PerformanceChart_x_PqTlM$lambda$29$lambda$28$lambda$27(f10, f11, f12, list, j, dpToPx, animatable3, timeFrame3, z19, f7, f9, f8, performanceChartStyle9, onPerformanceLinearChartListener8, z20, j2, mutableState3, state, mutableIntState, (DrawScope) obj);
                                                        return PerformanceChart_x_PqTlM$lambda$29$lambda$28$lambda$27;
                                                    }
                                                };
                                                f9 = f9;
                                                performanceChartStyle6 = performanceChartStyle9;
                                                onPerformanceLinearChartListener6 = onPerformanceLinearChartListener8;
                                                composer2 = composer7;
                                                composer2.updateRememberedValue(function1);
                                                rememberedValue = function1;
                                            } else {
                                                composer2 = composer5;
                                                modifier4 = pointerInput;
                                                performanceChartStyle6 = performanceChartStyle5;
                                                mutableState3 = mutableState2;
                                                onPerformanceLinearChartListener6 = onPerformanceLinearChartListener5;
                                            }
                                            ComposerKt.sourceInformationMarkerEnd(composer2);
                                            CanvasKt.Canvas(modifier4, (Function1) rememberedValue, composer2, 0);
                                            if (PerformanceChart_x_PqTlM$lambda$29$lambda$11(mutableState3)) {
                                                composer2.startReplaceGroup(2018201089);
                                                ComposerKt.sourceInformation(composer2, "359@14518L39");
                                                SpacerKt.Spacer(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), composer2, 0);
                                                composer2.endReplaceGroup();
                                            } else {
                                                composer2.startReplaceGroup(2017658868);
                                                ComposerKt.sourceInformation(composer2, "355@14394L10,356@14451L6,345@13956L532");
                                                Modifier m1225paddingqDBjuR0$default2 = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 11, null);
                                                String formatHeadingPriceValue2 = onPerformanceLinearChartListener6 != null ? onPerformanceLinearChartListener6.formatHeadingPriceValue(f9, i14, false) : null;
                                                if (formatHeadingPriceValue2 == null) {
                                                    formatHeadingPriceValue2 = "";
                                                }
                                                Composer composer8 = composer2;
                                                TextKt.m2626Text4IGK_g(formatHeadingPriceValue2, m1225paddingqDBjuR0$default2, MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8705getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody2(), composer8, 0, 0, 65016);
                                                composer2 = composer8;
                                                composer2.endReplaceGroup();
                                            }
                                            ComposerKt.sourceInformationMarkerEnd(composer2);
                                            ComposerKt.sourceInformationMarkerEnd(composer2);
                                            composer2.endNode();
                                            ComposerKt.sourceInformationMarkerEnd(composer2);
                                            ComposerKt.sourceInformationMarkerEnd(composer2);
                                            ComposerKt.sourceInformationMarkerEnd(composer2);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                            onPerformanceLinearChartListener3 = onPerformanceLinearChartListener6;
                                            z5 = z20;
                                            z6 = z19;
                                            z4 = z10;
                                            f2 = f7;
                                            modifier2 = modifier3;
                                            performanceChartStyle2 = performanceChartStyle6;
                                        }
                                        z12 = true;
                                        changed = z22 | z12 | ((i13 & 14) == 4) | ((i21 & 896) == 256) | composer5.changed(mutableFloatState) | ((1879048192 & i21) == 536870912);
                                        rememberedValue = composer5.rememberedValue();
                                        if (changed) {
                                        }
                                        final float f102 = 0.25f;
                                        final State state2 = mutableFloatState;
                                        final float f112 = 0.75f;
                                        Composer composer72 = composer5;
                                        final float f122 = 12.0f;
                                        modifier4 = pointerInput;
                                        final PerformanceChartStyle performanceChartStyle92 = performanceChartStyle5;
                                        mutableState3 = mutableState2;
                                        final PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener82 = onPerformanceLinearChartListener5;
                                        final TimeFrame timeFrame32 = timeFrame2;
                                        Function1 function12 = new Function1() { // from class: com.moneyfarm.ui.charts.performanceChart.PerformanceChartKt$$ExternalSyntheticLambda2
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                Unit PerformanceChart_x_PqTlM$lambda$29$lambda$28$lambda$27;
                                                PerformanceChart_x_PqTlM$lambda$29$lambda$28$lambda$27 = PerformanceChartKt.PerformanceChart_x_PqTlM$lambda$29$lambda$28$lambda$27(f102, f112, f122, list, j, dpToPx, animatable3, timeFrame32, z19, f7, f9, f8, performanceChartStyle92, onPerformanceLinearChartListener82, z20, j2, mutableState3, state2, mutableIntState, (DrawScope) obj);
                                                return PerformanceChart_x_PqTlM$lambda$29$lambda$28$lambda$27;
                                            }
                                        };
                                        f9 = f9;
                                        performanceChartStyle6 = performanceChartStyle92;
                                        onPerformanceLinearChartListener6 = onPerformanceLinearChartListener82;
                                        composer2 = composer72;
                                        composer2.updateRememberedValue(function12);
                                        rememberedValue = function12;
                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                        CanvasKt.Canvas(modifier4, (Function1) rememberedValue, composer2, 0);
                                        if (PerformanceChart_x_PqTlM$lambda$29$lambda$11(mutableState3)) {
                                        }
                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                        composer2.endNode();
                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        onPerformanceLinearChartListener3 = onPerformanceLinearChartListener6;
                                        z5 = z20;
                                        z6 = z19;
                                        z4 = z10;
                                        f2 = f7;
                                        modifier2 = modifier3;
                                        performanceChartStyle2 = performanceChartStyle6;
                                    } else {
                                        timeFrame2 = timeFrame;
                                    }
                                    z11 = true;
                                    boolean z222 = changedInstance3 | z11 | ((i21 & 7168) != 2048) | ((57344 & i21) != 16384);
                                    if (((458752 & i21) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072) {
                                    }
                                    if ((i21 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 131072) {
                                    }
                                    z12 = true;
                                    changed = z222 | z12 | ((i13 & 14) == 4) | ((i21 & 896) == 256) | composer5.changed(mutableFloatState) | ((1879048192 & i21) == 536870912);
                                    rememberedValue = composer5.rememberedValue();
                                    if (changed) {
                                    }
                                    final float f1022 = 0.25f;
                                    final State state22 = mutableFloatState;
                                    final float f1122 = 0.75f;
                                    Composer composer722 = composer5;
                                    final float f1222 = 12.0f;
                                    modifier4 = pointerInput;
                                    final PerformanceChartStyle performanceChartStyle922 = performanceChartStyle5;
                                    mutableState3 = mutableState2;
                                    final PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener822 = onPerformanceLinearChartListener5;
                                    final TimeFrame timeFrame322 = timeFrame2;
                                    Function1 function122 = new Function1() { // from class: com.moneyfarm.ui.charts.performanceChart.PerformanceChartKt$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            Unit PerformanceChart_x_PqTlM$lambda$29$lambda$28$lambda$27;
                                            PerformanceChart_x_PqTlM$lambda$29$lambda$28$lambda$27 = PerformanceChartKt.PerformanceChart_x_PqTlM$lambda$29$lambda$28$lambda$27(f1022, f1122, f1222, list, j, dpToPx, animatable3, timeFrame322, z19, f7, f9, f8, performanceChartStyle922, onPerformanceLinearChartListener822, z20, j2, mutableState3, state22, mutableIntState, (DrawScope) obj);
                                            return PerformanceChart_x_PqTlM$lambda$29$lambda$28$lambda$27;
                                        }
                                    };
                                    f9 = f9;
                                    performanceChartStyle6 = performanceChartStyle922;
                                    onPerformanceLinearChartListener6 = onPerformanceLinearChartListener822;
                                    composer2 = composer722;
                                    composer2.updateRememberedValue(function122);
                                    rememberedValue = function122;
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    CanvasKt.Canvas(modifier4, (Function1) rememberedValue, composer2, 0);
                                    if (PerformanceChart_x_PqTlM$lambda$29$lambda$11(mutableState3)) {
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    onPerformanceLinearChartListener3 = onPerformanceLinearChartListener6;
                                    z5 = z20;
                                    z6 = z19;
                                    z4 = z10;
                                    f2 = f7;
                                    modifier2 = modifier3;
                                    performanceChartStyle2 = performanceChartStyle6;
                                }
                                endRestartGroup = composer2.endRestartGroup();
                                if (endRestartGroup == null) {
                                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.charts.performanceChart.PerformanceChartKt$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit PerformanceChart_x_PqTlM$lambda$30;
                                            PerformanceChart_x_PqTlM$lambda$30 = PerformanceChartKt.PerformanceChart_x_PqTlM$lambda$30(Modifier.this, z4, z5, z6, f2, performanceChartStyle2, list, timeFrame, j, j2, onPerformanceLinearChartListener3, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                            return PerformanceChart_x_PqTlM$lambda$30;
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i10 = i2 | (startRestartGroup.changed(onPerformanceLinearChartListener2) ? 4 : 2);
                        }
                        i9 = i10;
                        if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i9 & 3) != 2, i4 & 1)) {
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    }
                    if ((i & 1572864) == 0) {
                    }
                    if ((i & 12582912) == 0) {
                    }
                    if ((i & 100663296) == 0) {
                    }
                    if ((i & 805306368) == 0) {
                    }
                    i8 = i3 & 1024;
                    if (i8 != 0) {
                    }
                    i9 = i10;
                    if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i9 & 3) != 2, i4 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                i7 = i3 & 16;
                if (i7 == 0) {
                }
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                }
                if ((i & 1572864) == 0) {
                }
                if ((i & 12582912) == 0) {
                }
                if ((i & 100663296) == 0) {
                }
                if ((i & 805306368) == 0) {
                }
                i8 = i3 & 1024;
                if (i8 != 0) {
                }
                i9 = i10;
                if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i9 & 3) != 2, i4 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            i6 = i3 & 8;
            if (i6 != 0) {
            }
            i7 = i3 & 16;
            if (i7 == 0) {
            }
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            }
            if ((i & 1572864) == 0) {
            }
            if ((i & 12582912) == 0) {
            }
            if ((i & 100663296) == 0) {
            }
            if ((i & 805306368) == 0) {
            }
            i8 = i3 & 1024;
            if (i8 != 0) {
            }
            i9 = i10;
            if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i9 & 3) != 2, i4 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        i6 = i3 & 8;
        if (i6 != 0) {
        }
        i7 = i3 & 16;
        if (i7 == 0) {
        }
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        if ((i & 1572864) == 0) {
        }
        if ((i & 12582912) == 0) {
        }
        if ((i & 100663296) == 0) {
        }
        if ((i & 805306368) == 0) {
        }
        i8 = i3 & 1024;
        if (i8 != 0) {
        }
        i9 = i10;
        if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i9 & 3) != 2, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final boolean PerformanceChart_x_PqTlM$lambda$29$lambda$11(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PerformanceChart_x_PqTlM$lambda$29$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final int PerformanceChart_x_PqTlM$lambda$29$lambda$15(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(22:1|(4:4|(2:6|7)(1:9)|8|2)|10|11|(1:99)(2:(1:98)(7:19|(1:21)(1:97)|(1:23)|24|(1:26)(2:93|(1:95)(1:96))|27|28)|(1:92)(5:32|(3:35|(2:37|38)(1:88)|33)|89|90|91))|39|(3:41|(1:43)|84)(3:85|(1:87)|84)|44|(14:46|(2:48|(1:50))(2:80|(1:82))|51|(10:53|(2:55|(1:57))(2:76|(1:78))|58|59|60|(1:73)(1:64)|(1:66)|(1:69)|70|71)|79|58|59|60|(1:62)|73|(0)|(0)|70|71)|83|51|(0)|79|58|59|60|(0)|73|(0)|(0)|70|71) */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x029d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x029e, code lost:
    
        android.util.Log.e("PerformanceChart", "Fail while parsing value " + r1, r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x027f A[Catch: all -> 0x029d, TryCatch #0 {all -> 0x029d, blocks: (B:60:0x0279, B:62:0x027f, B:64:0x0285, B:66:0x0293), top: B:59:0x0279 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0293 A[Catch: all -> 0x029d, TRY_LEAVE, TryCatch #0 {all -> 0x029d, blocks: (B:60:0x0279, B:62:0x027f, B:64:0x0285, B:66:0x0293), top: B:59:0x0279 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x029a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit PerformanceChart_x_PqTlM$lambda$29$lambda$28$lambda$27(float f, float f2, float f3, List list, long j, float f4, Animatable animatable, TimeFrame timeFrame, boolean z, Float f5, float f6, float f7, PerformanceChartStyle performanceChartStyle, PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener, boolean z2, long j2, MutableState mutableState, State state, MutableIntState mutableIntState, DrawScope Canvas) {
        ArrayList arrayList;
        Date date;
        Date date2;
        ChartEntry chartEntry;
        Date date3;
        String formatHeadingPriceValue;
        ArrayList arrayList2;
        LabelPosition labelPosition;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float intBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo6683getSizeNHjbRc() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR));
        float f8 = (intBitsToFloat * f2) - f3;
        float f9 = (intBitsToFloat * f) + f3;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo6683getSizeNHjbRc() >> 32)) / (list.size() - 1);
        List list2 = list;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList3.add(Offset.m5823boximpl(normalizeYPoint(((ChartEntry) obj).getY(), i * intBitsToFloat2, f7, f6, f9, f8)));
            i = i2;
        }
        ArrayList arrayList4 = arrayList3;
        m21262drawChartLinesXOJAsU(Canvas, arrayList4, j, f4, ((Number) animatable.getValue()).floatValue());
        String str = "";
        if (arrayList4.isEmpty() || PerformanceChart_x_PqTlM$lambda$29$lambda$11(mutableState) || timeFrame != TimeFrame.Preset.ONE_DAY) {
            arrayList = arrayList4;
        } else {
            if (!z || f5 == null) {
                arrayList2 = arrayList4;
            } else {
                long normalizeYPoint = normalizeYPoint(RangesKt.coerceIn(f5.floatValue(), f6, f7), 0.0f, f7, f6, f9, f8);
                int i3 = (int) (normalizeYPoint & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR);
                m21266drawHorizontalLinemxwnekA(Canvas, Float.intBitsToFloat(i3), performanceChartStyle.m21278getAxisLineColor0d7_KjU());
                String formatHeadingPriceValue2 = onPerformanceLinearChartListener != null ? onPerformanceLinearChartListener.formatHeadingPriceValue(new BigDecimal(String.valueOf(f5.floatValue()))) : null;
                if (formatHeadingPriceValue2 == null) {
                    formatHeadingPriceValue2 = "";
                }
                if (Float.intBitsToFloat(i3) >= f9 + f8) {
                    labelPosition = LabelPosition.BELOW;
                } else if (Float.intBitsToFloat(i3) <= f9) {
                    labelPosition = LabelPosition.ABOVE;
                } else {
                    labelPosition = LabelPosition.ABOVE;
                }
                arrayList2 = arrayList4;
                m21264drawFirstValueLabelLhz8_m8(Canvas, normalizeYPoint, formatHeadingPriceValue2, performanceChartStyle.m21280getTooltipBackgroundColor0d7_KjU(), TextStyle.m8295copyp1EtxEg$default(performanceChartStyle.getTooltipTextStyle(), performanceChartStyle.m21283getTooltipTextColor0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), 16.0f, 10.0f, labelPosition);
            }
            if (z2 && !animatable.isRunning()) {
                ArrayList arrayList5 = arrayList2;
                ListIterator listIterator = arrayList5.listIterator(arrayList2.size());
                while (listIterator.hasPrevious()) {
                    Offset offset = (Offset) listIterator.previous();
                    if (!Float.isNaN(Float.intBitsToFloat((int) (offset.m5844unboximpl() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)))) {
                        long m5844unboximpl = offset.m5844unboximpl();
                        arrayList = arrayList5;
                        DrawScope.m6664drawCircleVaOC9Bg$default(Canvas, j, 8.0f, m5844unboximpl, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                        DrawScope.m6664drawCircleVaOC9Bg$default(Canvas, Color.m6103copywmQWz5c$default(j, 0.2f, 0.0f, 0.0f, 0.0f, 14, null), PerformanceChart_x_PqTlM$lambda$29$lambda$18(state) * 16.0f, m5844unboximpl, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    }
                }
                throw new NoSuchElementException("List contains no element matching the predicate.");
            }
            arrayList = arrayList2;
        }
        Object item = ((ChartEntry) list.get(RangesKt.coerceIn(PerformanceChart_x_PqTlM$lambda$29$lambda$15(mutableIntState), 0, list.size() - 1))).getItem();
        if (item instanceof HistoryMarketPriceEntity) {
            Long date4 = ((HistoryMarketPriceEntity) item).getDate();
            if (date4 != null) {
                date = new Date(date4.longValue());
            }
            date = null;
        } else {
            if (item instanceof Date) {
                date = (Date) item;
            }
            date = null;
        }
        ChartEntry chartEntry2 = (ChartEntry) CollectionsKt.firstOrNull(list);
        if (chartEntry2 != null) {
            Object item2 = chartEntry2.getItem();
            if (item2 instanceof HistoryMarketPriceEntity) {
                Long date5 = ((HistoryMarketPriceEntity) item2).getDate();
                if (date5 != null) {
                    date2 = new Date(date5.longValue());
                }
            } else if (item2 instanceof Date) {
                date2 = (Date) item2;
            }
            chartEntry = (ChartEntry) CollectionsKt.lastOrNull(list);
            if (chartEntry != null) {
                Object item3 = chartEntry.getItem();
                if (item3 instanceof HistoryMarketPriceEntity) {
                    Long date6 = ((HistoryMarketPriceEntity) item3).getDate();
                    if (date6 != null) {
                        date3 = new Date(date6.longValue());
                    }
                } else if (item3 instanceof Date) {
                    date3 = (Date) item3;
                }
                String formatTooltipDescription = formatTooltipDescription(date, timeFrame, date2, date3);
                float y = ((ChartEntry) list.get(RangesKt.coerceIn(PerformanceChart_x_PqTlM$lambda$29$lambda$15(mutableIntState), 0, list.size() - 1))).getY();
                formatHeadingPriceValue = onPerformanceLinearChartListener != null ? onPerformanceLinearChartListener.formatHeadingPriceValue((!Float.isNaN(y) || Float.isInfinite(y)) ? null : new BigDecimal(String.valueOf(y))) : null;
                if (formatHeadingPriceValue != null) {
                    str = formatHeadingPriceValue;
                }
                m21267drawVerticalBarrLiIaPs(Canvas, PerformanceChart_x_PqTlM$lambda$29$lambda$11(mutableState), performanceChartStyle.m21279getInfoBarColor0d7_KjU(), performanceChartStyle.m21282getTooltipDotBorderColor0d7_KjU(), j, PerformanceChart_x_PqTlM$lambda$29$lambda$15(mutableIntState), arrayList, str, formatTooltipDescription, TextStyle.m8295copyp1EtxEg$default(performanceChartStyle.getTooltipTextStyle(), performanceChartStyle.m21284getTooltipTitleColor0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), TextStyle.m8295copyp1EtxEg$default(performanceChartStyle.getTooltipTextStyle(), performanceChartStyle.m21281getTooltipDescriptionColor0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), j2);
                return Unit.INSTANCE;
            }
            date3 = null;
            String formatTooltipDescription2 = formatTooltipDescription(date, timeFrame, date2, date3);
            float y2 = ((ChartEntry) list.get(RangesKt.coerceIn(PerformanceChart_x_PqTlM$lambda$29$lambda$15(mutableIntState), 0, list.size() - 1))).getY();
            if (onPerformanceLinearChartListener != null) {
            }
            if (formatHeadingPriceValue != null) {
            }
            m21267drawVerticalBarrLiIaPs(Canvas, PerformanceChart_x_PqTlM$lambda$29$lambda$11(mutableState), performanceChartStyle.m21279getInfoBarColor0d7_KjU(), performanceChartStyle.m21282getTooltipDotBorderColor0d7_KjU(), j, PerformanceChart_x_PqTlM$lambda$29$lambda$15(mutableIntState), arrayList, str, formatTooltipDescription2, TextStyle.m8295copyp1EtxEg$default(performanceChartStyle.getTooltipTextStyle(), performanceChartStyle.m21284getTooltipTitleColor0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), TextStyle.m8295copyp1EtxEg$default(performanceChartStyle.getTooltipTextStyle(), performanceChartStyle.m21281getTooltipDescriptionColor0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), j2);
            return Unit.INSTANCE;
        }
        date2 = null;
        chartEntry = (ChartEntry) CollectionsKt.lastOrNull(list);
        if (chartEntry != null) {
        }
        date3 = null;
        String formatTooltipDescription22 = formatTooltipDescription(date, timeFrame, date2, date3);
        float y22 = ((ChartEntry) list.get(RangesKt.coerceIn(PerformanceChart_x_PqTlM$lambda$29$lambda$15(mutableIntState), 0, list.size() - 1))).getY();
        if (onPerformanceLinearChartListener != null) {
        }
        if (formatHeadingPriceValue != null) {
        }
        m21267drawVerticalBarrLiIaPs(Canvas, PerformanceChart_x_PqTlM$lambda$29$lambda$11(mutableState), performanceChartStyle.m21279getInfoBarColor0d7_KjU(), performanceChartStyle.m21282getTooltipDotBorderColor0d7_KjU(), j, PerformanceChart_x_PqTlM$lambda$29$lambda$15(mutableIntState), arrayList, str, formatTooltipDescription22, TextStyle.m8295copyp1EtxEg$default(performanceChartStyle.getTooltipTextStyle(), performanceChartStyle.m21284getTooltipTitleColor0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), TextStyle.m8295copyp1EtxEg$default(performanceChartStyle.getTooltipTextStyle(), performanceChartStyle.m21281getTooltipDescriptionColor0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), j2);
        return Unit.INSTANCE;
    }

    /* renamed from: drawChartLines-XO-JAsU$default, reason: not valid java name */
    static /* synthetic */ void m21263drawChartLinesXOJAsU$default(DrawScope drawScope, List list, long j, float f, float f2, int i, Object obj) {
        if ((i & 8) != 0) {
            f2 = 1.0f;
        }
        m21262drawChartLinesXOJAsU(drawScope, list, j, f, f2);
    }

    /* renamed from: drawChartLines-XO-JAsU, reason: not valid java name */
    private static final void m21262drawChartLinesXOJAsU(DrawScope drawScope, List<Offset> list, long j, float f, float f2) {
        if (list.size() < 2) {
            return;
        }
        List take = CollectionsKt.take(list, ((int) RangesKt.coerceAtLeast((list.size() - 1) * f2, 1.0f)) + 1);
        if (take.size() < 2) {
            return;
        }
        int size = take.size();
        Path path = null;
        for (int i = 0; i < size; i++) {
            long m5844unboximpl = ((Offset) take.get(i)).m5844unboximpl();
            int i2 = (int) (PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR & m5844unboximpl);
            if (Float.isNaN(Float.intBitsToFloat(i2))) {
                if (path != null) {
                    DrawScope.m6673drawPathLG529CI$default(drawScope, path, j, 0.0f, new Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
                    path = null;
                }
            } else if (path == null) {
                path = AndroidPath_androidKt.Path();
                path.moveTo(Float.intBitsToFloat((int) (m5844unboximpl >> 32)), Float.intBitsToFloat(i2));
            } else {
                path.lineTo(Float.intBitsToFloat((int) (m5844unboximpl >> 32)), Float.intBitsToFloat(i2));
            }
        }
        if (path != null) {
            DrawScope.m6673drawPathLG529CI$default(drawScope, path, j, 0.0f, new Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
        }
    }

    /* renamed from: drawVerticalBar-rLiIaPs, reason: not valid java name */
    private static final void m21267drawVerticalBarrLiIaPs(DrawScope drawScope, boolean z, long j, long j2, long j3, int i, List<Offset> list, String str, String str2, TextStyle textStyle, TextStyle textStyle2, long j4) {
        if (!z || i < 0 || i >= list.size()) {
            return;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (list.get(i).m5844unboximpl() >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (list.get(i).m5844unboximpl() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR));
        TooltipLayoutInfo calculateTooltipLayout$default = calculateTooltipLayout$default(drawScope, intBitsToFloat, str, str2, textStyle, textStyle2, Float.intBitsToFloat((int) (drawScope.mo6683getSizeNHjbRc() >> 32)), 0.0f, 0.0f, 0.0f, 0.0f, IConstantsKt.PREVIEW_IMAGE_MAX_SIZE, null);
        float f = new RectF(calculateTooltipLayout$default.getRectLeft(), calculateTooltipLayout$default.getRectTop(), calculateTooltipLayout$default.getRectRight(), calculateTooltipLayout$default.getRectBottom()).bottom + 8.0f;
        long m5826constructorimpl = Offset.m5826constructorimpl((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(f) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (drawScope.mo6683getSizeNHjbRc() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR));
        DrawScope.m6669drawLineNGM6Ib0$default(drawScope, j, m5826constructorimpl, Offset.m5826constructorimpl((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat3) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), 4.0f, 0, getDashPathEffect(), 0.0f, null, 0, 464, null);
        DrawScope.m6664drawCircleVaOC9Bg$default(drawScope, Color.m6103copywmQWz5c$default(j3, 0.25f, 0.0f, 0.0f, 0.0f, 14, null), 15.0f, Offset.m5826constructorimpl((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        DrawScope.m6664drawCircleVaOC9Bg$default(drawScope, j2, 12.0f, Offset.m5826constructorimpl((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        DrawScope.m6664drawCircleVaOC9Bg$default(drawScope, j3, 10.0f, Offset.m5826constructorimpl((PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR & Float.floatToRawIntBits(intBitsToFloat2)) | (Float.floatToRawIntBits(intBitsToFloat) << 32)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        m21261drawBarLabelPE3pjmc(drawScope, calculateTooltipLayout$default, str, str2, textStyle, textStyle2, j4);
    }

    static /* synthetic */ TooltipLayoutInfo calculateTooltipLayout$default(DrawScope drawScope, float f, String str, String str2, TextStyle textStyle, TextStyle textStyle2, float f2, float f3, float f4, float f5, float f6, int i, Object obj) {
        float f7;
        DrawScope drawScope2;
        float f8;
        String str3;
        String str4;
        TextStyle textStyle3;
        TextStyle textStyle4;
        float f9;
        float f10 = (i & 64) != 0 ? drawScope.mo808toPx0680j_4(ChartTooltipDefaults.INSTANCE.m21253getPADDING_XD9Ej5fM()) : f3;
        float f11 = (i & 128) != 0 ? drawScope.mo808toPx0680j_4(ChartTooltipDefaults.INSTANCE.m21254getPADDING_YD9Ej5fM()) : f4;
        float f12 = (i & 256) != 0 ? drawScope.mo808toPx0680j_4(ChartTooltipDefaults.INSTANCE.m21255getSPACINGD9Ej5fM()) : f5;
        if ((i & 512) != 0) {
            f7 = drawScope.mo808toPx0680j_4(ChartTooltipDefaults.INSTANCE.m21252getMARGIND9Ej5fM());
            drawScope2 = drawScope;
            str3 = str;
            str4 = str2;
            textStyle3 = textStyle;
            textStyle4 = textStyle2;
            f9 = f2;
            f8 = f;
        } else {
            f7 = f6;
            drawScope2 = drawScope;
            f8 = f;
            str3 = str;
            str4 = str2;
            textStyle3 = textStyle;
            textStyle4 = textStyle2;
            f9 = f2;
        }
        return calculateTooltipLayout(drawScope2, f8, str3, str4, textStyle3, textStyle4, f9, f10, f11, f12, f7);
    }

    private static final TooltipLayoutInfo calculateTooltipLayout(DrawScope drawScope, float f, String str, String str2, TextStyle textStyle, TextStyle textStyle2, float f2, float f3, float f4, float f5, float f6) {
        Paint paint = new Paint();
        paint.setColor(ColorKt.m6158toArgb8_81llA(textStyle.m8312getColor0d7_KjU()));
        paint.setTextSize(drawScope.mo807toPxR2X_6o(textStyle.m8313getFontSizeXSAIIZE()));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setAntiAlias(true);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        Paint paint2 = new Paint();
        paint2.setColor(ColorKt.m6158toArgb8_81llA(textStyle2.m8312getColor0d7_KjU()));
        paint2.setTextSize(drawScope.mo807toPxR2X_6o(textStyle2.m8313getFontSizeXSAIIZE()));
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setAntiAlias(true);
        paint2.setTypeface(Typeface.DEFAULT);
        float max = Math.max(paint.measureText(str), paint2.measureText(str2));
        float f7 = 2;
        float f8 = max + (f7 * f3);
        float textSize = paint.getTextSize();
        float textSize2 = paint2.getTextSize();
        float f9 = textSize + f5 + textSize2 + (f7 * f4);
        float f10 = f2 - f6;
        float f11 = f8 / f7;
        float f12 = f - f11;
        boolean z = f12 >= f6 && f + f11 <= f10;
        boolean z2 = f12 < f6;
        boolean z3 = f11 + f > f10;
        if (!z) {
            if (z2) {
                f12 = f + f6;
            } else if (z3) {
                f12 = (f - f8) - f6;
            }
        }
        float f13 = f12;
        float f14 = f4 + 0.0f + textSize;
        return new TooltipLayoutInfo(f13, 0.0f, f13 + f8, f9 + 0.0f, f14, f14 + f5 + textSize2, f8, f9);
    }

    /* renamed from: drawBarLabel-PE3pjmc, reason: not valid java name */
    private static final void m21261drawBarLabelPE3pjmc(DrawScope drawScope, TooltipLayoutInfo tooltipLayoutInfo, String str, String str2, TextStyle textStyle, TextStyle textStyle2, long j) {
        float rectLeft = tooltipLayoutInfo.getRectLeft();
        float rectTop = tooltipLayoutInfo.getRectTop();
        long m5826constructorimpl = Offset.m5826constructorimpl((Float.floatToRawIntBits(rectTop) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR) | (Float.floatToRawIntBits(rectLeft) << 32));
        float rectWidth = tooltipLayoutInfo.getRectWidth();
        float rectHeight = tooltipLayoutInfo.getRectHeight();
        long m5894constructorimpl = Size.m5894constructorimpl((Float.floatToRawIntBits(rectHeight) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR) | (Float.floatToRawIntBits(rectWidth) << 32));
        float f = drawScope.mo808toPx0680j_4(ChartTooltipDefaults.INSTANCE.m21251getCORNER_RADIUSD9Ej5fM());
        float f2 = drawScope.mo808toPx0680j_4(ChartTooltipDefaults.INSTANCE.m21251getCORNER_RADIUSD9Ej5fM());
        DrawScope.m6679drawRoundRectuAw5IA$default(drawScope, j, m5826constructorimpl, m5894constructorimpl, CornerRadius.m5788constructorimpl((Float.floatToRawIntBits(f2) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR) | (Float.floatToRawIntBits(f) << 32)), null, 0.0f, null, 0, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null);
        Paint paint = new Paint();
        paint.setColor(ColorKt.m6158toArgb8_81llA(textStyle.m8312getColor0d7_KjU()));
        paint.setTextSize(drawScope.mo807toPxR2X_6o(textStyle.m8313getFontSizeXSAIIZE()));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setAntiAlias(true);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        Paint paint2 = new Paint();
        paint2.setColor(ColorKt.m6158toArgb8_81llA(textStyle2.m8312getColor0d7_KjU()));
        paint2.setTextSize(drawScope.mo807toPxR2X_6o(textStyle2.m8313getFontSizeXSAIIZE()));
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setAntiAlias(true);
        paint2.setTypeface(Typeface.DEFAULT);
        Canvas canvas = drawScope.getDrawContext().getCanvas();
        float f3 = 2;
        AndroidCanvas_androidKt.getNativeCanvas(canvas).drawText(str, tooltipLayoutInfo.getRectLeft() + (tooltipLayoutInfo.getRectWidth() / f3), tooltipLayoutInfo.getTitleY(), paint);
        AndroidCanvas_androidKt.getNativeCanvas(canvas).drawText(str2, tooltipLayoutInfo.getRectLeft() + (tooltipLayoutInfo.getRectWidth() / f3), tooltipLayoutInfo.getDescY(), paint2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: drawFirstValueLabel-Lhz8_m8, reason: not valid java name */
    public static final void m21264drawFirstValueLabelLhz8_m8(DrawScope drawScope, long j, String str, long j2, TextStyle textStyle, float f, float f2, LabelPosition labelPosition) {
        Paint paint = new Paint();
        paint.setColor(ColorKt.m6158toArgb8_81llA(textStyle.m8312getColor0d7_KjU()));
        paint.setTextSize(drawScope.mo807toPxR2X_6o(textStyle.m8313getFontSizeXSAIIZE()));
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setAntiAlias(true);
        paint.setTypeface(Typeface.DEFAULT);
        float measureText = paint.measureText(str);
        float textSize = paint.getTextSize();
        int i = (int) (j >> 32);
        float intBitsToFloat = (Float.intBitsToFloat(i) + 24.0f) - f;
        float intBitsToFloat2 = Float.intBitsToFloat(i) + 24.0f + measureText + f;
        int i2 = (int) (j & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR);
        float intBitsToFloat3 = ((Float.intBitsToFloat(i2) - f2) - textSize) - f2;
        float f3 = intBitsToFloat3 + textSize;
        float f4 = f3 + f2;
        if (labelPosition == LabelPosition.BELOW) {
            intBitsToFloat3 = Float.intBitsToFloat(i2) + f2;
            f3 = intBitsToFloat3 + textSize;
            f4 = f3 + f2;
        }
        DrawScope.m6679drawRoundRectuAw5IA$default(drawScope, j2, Offset.m5826constructorimpl((Float.floatToRawIntBits(intBitsToFloat3) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR) | (Float.floatToRawIntBits(intBitsToFloat) << 32)), Size.m5894constructorimpl((Float.floatToRawIntBits(intBitsToFloat2 - intBitsToFloat) << 32) | (Float.floatToRawIntBits(f4 - intBitsToFloat3) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), CornerRadius.m5788constructorimpl((Float.floatToRawIntBits(12.0f) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR) | (Float.floatToRawIntBits(12.0f) << 32)), null, 0.0f, null, 0, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null);
        AndroidCanvas_androidKt.getNativeCanvas(drawScope.getDrawContext().getCanvas()).drawText(str, Float.intBitsToFloat(i) + 24.0f, f3, paint);
    }

    private static final String formatTooltipDescription(Date date, TimeFrame timeFrame, Date date2, Date date3) {
        String formatDateShortDayMonth;
        StringBuilder sb;
        if (date == null) {
            return "";
        }
        long time = (date2 == null || date3 == null) ? 0L : date3.getTime() - date2.getTime();
        if (timeFrame == TimeFrame.Preset.ONE_DAY) {
            formatDateShortDayMonth = MfStringUtils.INSTANCE.formatTimeLocalShort(date);
        } else if (timeFrame == TimeFrame.Preset.ONE_WEEK) {
            String formatDateShortDayMonth2 = MfStringUtils.INSTANCE.formatDateShortDayMonth(date);
            if (formatDateShortDayMonth2 == null) {
                formatDateShortDayMonth2 = "";
            }
            String formatTimeLocalShort = MfStringUtils.INSTANCE.formatTimeLocalShort(date);
            if (formatTimeLocalShort == null) {
                formatTimeLocalShort = "";
            }
            if (formatDateShortDayMonth2.length() <= 0 || formatTimeLocalShort.length() <= 0) {
                sb = new StringBuilder();
            } else {
                sb = new StringBuilder();
                sb.append(formatDateShortDayMonth2);
                formatDateShortDayMonth2 = StringUtils.SPACE;
            }
            sb.append(formatDateShortDayMonth2);
            sb.append(formatTimeLocalShort);
            formatDateShortDayMonth = sb.toString();
        } else if (timeFrame == TimeFrame.Preset.ONE_MONTH || timeFrame == TimeFrame.Preset.THREE_MONTHS) {
            formatDateShortDayMonth = MfStringUtils.INSTANCE.formatDateShortDayMonth(date);
        } else if (timeFrame == TimeFrame.Preset.SIX_MONTHS) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date2);
            int i = calendar.get(1);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(date3);
            if (i != calendar2.get(1)) {
                formatDateShortDayMonth = MfStringUtils.INSTANCE.formatDateMedium(date);
            } else {
                formatDateShortDayMonth = MfStringUtils.INSTANCE.formatDateShortDayMonth(date);
            }
        } else if (timeFrame == TimeFrame.Preset.ONE_YEAR || timeFrame == TimeFrame.Preset.YTD) {
            formatDateShortDayMonth = MfStringUtils.INSTANCE.formatDateShortDayMonth(date);
        } else if (timeFrame == TimeFrame.Preset.ALL) {
            if (time > 94608000000L) {
                formatDateShortDayMonth = MfStringUtils.INSTANCE.formatDateShortMonthYear(date);
            } else {
                formatDateShortDayMonth = MfStringUtils.INSTANCE.formatDateMedium(date);
            }
        } else {
            if (!(timeFrame instanceof TimeFrame.Custom)) {
                throw new NoWhenBranchMatchedException();
            }
            formatDateShortDayMonth = MfStringUtils.INSTANCE.formatDateMedium(date);
        }
        return formatDateShortDayMonth == null ? "" : formatDateShortDayMonth;
    }

    private static final void PreviewPerformanceChart(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-91394766);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewPerformanceChart)684@25016L1407:PerformanceChart.kt#2a9ma6");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-91394766, i, -1, "com.moneyfarm.ui.charts.performanceChart.PreviewPerformanceChart (PerformanceChart.kt:683)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$PerformanceChartKt.INSTANCE.m21256getLambda$1370014666$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.charts.performanceChart.PerformanceChartKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewPerformanceChart$lambda$41;
                    PreviewPerformanceChart$lambda$41 = PerformanceChartKt.PreviewPerformanceChart$lambda$41(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewPerformanceChart$lambda$41;
                }
            });
        }
    }

    public static final long normalizeYPoint(float f, float f2, float f3, float f4, float f5, float f6) {
        return Offset.m5826constructorimpl((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f5 + (f6 * (1 - (f3 == f4 ? 0.5f : (f - f4) / (f3 - f4))))) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR));
    }

    /* renamed from: drawHorizontalLine-mxwnekA, reason: not valid java name */
    private static final void m21266drawHorizontalLinemxwnekA(DrawScope drawScope, float f, long j) {
        DrawScope.m6669drawLineNGM6Ib0$default(drawScope, j, Offset.m5826constructorimpl((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), Offset.m5826constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo6683getSizeNHjbRc() >> 32))) << 32) | (Float.floatToRawIntBits(f) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), 2.0f, 0, getDashPathEffect(), 0.0f, null, 0, 464, null);
    }

    private static final float PerformanceChart_x_PqTlM$lambda$29$lambda$18(State<Float> state) {
        return state.getValue().floatValue();
    }
}
