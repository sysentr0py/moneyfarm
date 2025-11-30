package com.moneyfarm.ds.composables.charts;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.CardKt;
import androidx.compose.material.DividerKt;
import androidx.compose.material.MenuKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.composables.PreviewUtilsKt;
import com.moneyfarm.ds.composables.models.ContributionLine;
import com.moneyfarm.ds.composables.models.ExpectedChartPoint;
import com.moneyfarm.ds.composables.models.HistoricalChartPoint;
import com.moneyfarm.ds.composables.models.IbbotsonChartData;
import com.moneyfarm.ds.composables.models.ProjectionLine;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: IbbotsonChart.kt */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\u001a\u0085\u0001\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\rH\u0007¢\u0006\u0002\u0010\u0010\u001aA\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001f\u0010 \u001ae\u0010!\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\rH\u0001¢\u0006\u0002\u0010#\u001a\u0089\u0001\u0010$\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\n2\b\u0010(\u001a\u0004\u0018\u00010\n2\b\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020-2\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\rH\u0003¢\u0006\u0002\u0010.\u001a)\u0010/\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u001aH\u0003¢\u0006\u0004\b2\u00103\u001a;\u00104\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\tH\u0003¢\u0006\u0002\u00105\u001a5\u00106\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\rH\u0003¢\u0006\u0002\u00107\u001a\r\u00108\u001a\u00020\u0001H\u0003¢\u0006\u0002\u00109\u001a\r\u0010:\u001a\u00020\u0001H\u0003¢\u0006\u0002\u00109\u001a\r\u0010;\u001a\u00020\u0001H\u0003¢\u0006\u0002\u00109\"\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014\"\u0011\u0010<\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>¨\u0006?²\u0006\n\u0010@\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u0010A\u001a\u00020BX\u008a\u008e\u0002²\u0006\f\u0010%\u001a\u0004\u0018\u00010&X\u008a\u008e\u0002²\u0006\n\u0010C\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u0010D\u001a\u00020EX\u008a\u008e\u0002"}, d2 = {"IbbotsonChart", "", "modifier", "Landroidx/compose/ui/Modifier;", "data", "Lcom/moneyfarm/ds/composables/models/IbbotsonChartData;", "tooltipYearPrefix", "", "amountFormatter", "Lkotlin/Function2;", "", "yAxisAmountFormatter", "dateFormatter", "Lkotlin/Function1;", "Ljava/util/Date;", "xAxisDateFormatter", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/composables/models/IbbotsonChartData;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "dashPathEffect", "Landroidx/compose/ui/graphics/PathEffect;", "getDashPathEffect", "()Landroidx/compose/ui/graphics/PathEffect;", "dashPathEffect$delegate", "Lkotlin/Lazy;", "LinearChartWithAreaDefaults", "Lcom/moneyfarm/ds/composables/charts/LinearChartWithAreaStyle;", "firstLineColor", "Landroidx/compose/ui/graphics/Color;", "secondLineColor", "areaHighColor", "areaLowColor", "axisColor", "LinearChartWithAreaDefaults-zjMxDiM", "(JJJJJLandroidx/compose/runtime/Composer;II)Lcom/moneyfarm/ds/composables/charts/LinearChartWithAreaStyle;", "LinearChartWithArea", "style", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/composables/charts/LinearChartWithAreaStyle;Lcom/moneyfarm/ds/composables/models/IbbotsonChartData;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ChartTooltip", "tooltipData", "Lcom/moneyfarm/ds/composables/charts/TooltipData;", "projectionValue", "contributionValue", StringLookupFactory.KEY_DATE, "Ljava/time/LocalDate;", "currencyCode", "containerWidth", "", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/composables/charts/TooltipData;Ljava/lang/Double;Ljava/lang/Double;Ljava/time/LocalDate;Ljava/lang/String;FLjava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "TooltipValue", "value", TypedValues.Custom.S_COLOR, "TooltipValue-FNF3uiM", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;JLandroidx/compose/runtime/Composer;II)V", "YAxisLabels", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/composables/models/IbbotsonChartData;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "XAxisLabels", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/composables/models/IbbotsonChartData;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PreviewTooltipValue", "(Landroidx/compose/runtime/Composer;I)V", "PreviewChartTooltip", "PreviewExpectedPerformanceChart", "mockedExpectedPerformanceData", "getMockedExpectedPerformanceData", "()Lcom/moneyfarm/ds/composables/models/IbbotsonChartData;", "designSystem_playStoreRelease", "dragPosition", "isDragging", "", "chartWidth", "tooltipWidthPx", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class IbbotsonChartKt {
    private static final Lazy dashPathEffect$delegate = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            PathEffect dashPathEffect_delegate$lambda$3;
            dashPathEffect_delegate$lambda$3 = IbbotsonChartKt.dashPathEffect_delegate$lambda$3();
            return dashPathEffect_delegate$lambda$3;
        }
    });
    private static final IbbotsonChartData mockedExpectedPerformanceData;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChartTooltip$lambda$57(Modifier modifier, TooltipData tooltipData, Double d, Double d2, LocalDate localDate, String str, float f, String str2, Function2 function2, Function1 function1, int i, int i2, Composer composer, int i3) {
        ChartTooltip(modifier, tooltipData, d, d2, localDate, str, f, str2, function2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IbbotsonChart$lambda$2(Modifier modifier, IbbotsonChartData ibbotsonChartData, String str, Function2 function2, Function2 function22, Function1 function1, Function1 function12, int i, int i2, Composer composer, int i3) {
        IbbotsonChart(modifier, ibbotsonChartData, str, function2, function22, function1, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final float LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY(float f, double d, float f2, double d2) {
        return f - (((float) (d2 - d)) * f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinearChartWithArea$lambda$40(Modifier modifier, LinearChartWithAreaStyle linearChartWithAreaStyle, IbbotsonChartData ibbotsonChartData, String str, Function2 function2, Function1 function1, int i, int i2, Composer composer, int i3) {
        LinearChartWithArea(modifier, linearChartWithAreaStyle, ibbotsonChartData, str, function2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewChartTooltip$lambda$73(int i, Composer composer, int i2) {
        PreviewChartTooltip(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewExpectedPerformanceChart$lambda$74(int i, Composer composer, int i2) {
        PreviewExpectedPerformanceChart(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewTooltipValue$lambda$72(int i, Composer composer, int i2) {
        PreviewTooltipValue(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TooltipValue_FNF3uiM$lambda$60(Modifier modifier, String str, long j, int i, int i2, Composer composer, int i3) {
        m12276TooltipValueFNF3uiM(modifier, str, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XAxisLabels$lambda$71(Modifier modifier, IbbotsonChartData ibbotsonChartData, Function1 function1, int i, int i2, Composer composer, int i3) {
        XAxisLabels(modifier, ibbotsonChartData, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit YAxisLabels$lambda$65(Modifier modifier, IbbotsonChartData ibbotsonChartData, Function2 function2, int i, int i2, Composer composer, int i3) {
        YAxisLabels(modifier, ibbotsonChartData, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void IbbotsonChart(Modifier modifier, final IbbotsonChartData data, String str, final Function2<? super Double, ? super String, String> amountFormatter, final Function2<? super Double, ? super String, String> yAxisAmountFormatter, final Function1<? super Date, String> dateFormatter, final Function1<? super Date, String> xAxisDateFormatter, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        String str2;
        int i4;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(amountFormatter, "amountFormatter");
        Intrinsics.checkNotNullParameter(yAxisAmountFormatter, "yAxisAmountFormatter");
        Intrinsics.checkNotNullParameter(dateFormatter, "dateFormatter");
        Intrinsics.checkNotNullParameter(xAxisDateFormatter, "xAxisDateFormatter");
        Composer startRestartGroup = composer.startRestartGroup(-1964872053);
        ComposerKt.sourceInformation(startRestartGroup, "C(IbbotsonChart)N(modifier,data,tooltipYearPrefix,amountFormatter,yAxisAmountFormatter,dateFormatter,xAxisDateFormatter)66@2770L1003:IbbotsonChart.kt#9vfvqh");
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(data) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            str2 = str;
            i3 |= startRestartGroup.changed(str2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(amountFormatter) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(yAxisAmountFormatter) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(dateFormatter) ? 131072 : 65536;
            }
            if ((1572864 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(xAxisDateFormatter) ? 1048576 : 524288;
            }
            i4 = i3;
            if (startRestartGroup.shouldExecute((599187 & i4) == 599186, i4 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier modifier4 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if (i6 != 0) {
                    str2 = "";
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1964872053, i4, -1, "com.moneyfarm.ds.composables.charts.IbbotsonChart (IbbotsonChart.kt:65)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, modifier4);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1680318788, "C67@2797L766,93@3573L194:IbbotsonChart.kt#9vfvqh");
                Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor2);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1332943668, "C73@2979L408,86@3401L152:IbbotsonChart.kt#9vfvqh");
                LinearChartWithArea(RowScope.weight$default(rowScopeInstance, PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 11, null), 1.0f, false, 2, null), null, data, str2, amountFormatter, dateFormatter, startRestartGroup, ((i4 << 3) & 65408) | (458752 & i4), 2);
                startRestartGroup = startRestartGroup;
                Modifier.Companion companion = Modifier.INSTANCE;
                int i7 = i4 & b.p;
                YAxisLabels(companion, data, yAxisAmountFormatter, startRestartGroup, i7 | 6 | ((i4 >> 6) & 896), 0);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                XAxisLabels(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12347getXxlD9Ej5fM(), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 3, null), data, xAxisDateFormatter, startRestartGroup, i7 | ((i4 >> 12) & 896), 0);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            Composer composer2 = startRestartGroup;
            final String str3 = str2;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit IbbotsonChart$lambda$2;
                        IbbotsonChart$lambda$2 = IbbotsonChartKt.IbbotsonChart$lambda$2(Modifier.this, data, str3, amountFormatter, yAxisAmountFormatter, dateFormatter, xAxisDateFormatter, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return IbbotsonChart$lambda$2;
                    }
                });
                return;
            }
            return;
        }
        str2 = str;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        i4 = i3;
        if (startRestartGroup.shouldExecute((599187 & i4) == 599186, i4 & 1)) {
        }
        Composer composer22 = startRestartGroup;
        final String str32 = str2;
        endRestartGroup = composer22.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    static {
        LocalDate of = LocalDate.of(2024, 1, 1);
        Intrinsics.checkNotNullExpressionValue(of, "of(...)");
        LocalDate of2 = LocalDate.of(2025, 1, 1);
        Intrinsics.checkNotNullExpressionValue(of2, "of(...)");
        LocalDate of3 = LocalDate.of(2026, 1, 1);
        Intrinsics.checkNotNullExpressionValue(of3, "of(...)");
        ProjectionLine projectionLine = new ProjectionLine(CollectionsKt.listOf((Object[]) new ExpectedChartPoint.ProjectionPoint[]{new ExpectedChartPoint.ProjectionPoint(of, 10000.0d, 9000.0d, 9500.0d, 10500.0d, 11000.0d), new ExpectedChartPoint.ProjectionPoint(of2, 15000.0d, 13500.0d, 14250.0d, 15750.0d, 16500.0d), new ExpectedChartPoint.ProjectionPoint(of3, 22000.0d, 19800.0d, 20900.0d, 23100.0d, 24200.0d)}));
        LocalDate of4 = LocalDate.of(2024, 1, 1);
        Intrinsics.checkNotNullExpressionValue(of4, "of(...)");
        LocalDate of5 = LocalDate.of(2025, 1, 1);
        Intrinsics.checkNotNullExpressionValue(of5, "of(...)");
        LocalDate of6 = LocalDate.of(2026, 1, 1);
        Intrinsics.checkNotNullExpressionValue(of6, "of(...)");
        ContributionLine contributionLine = new ContributionLine(CollectionsKt.listOf((Object[]) new ExpectedChartPoint.ContributionPoint[]{new ExpectedChartPoint.ContributionPoint(of4, 5000.0d), new ExpectedChartPoint.ContributionPoint(of5, 10000.0d), new ExpectedChartPoint.ContributionPoint(of6, 15000.0d)}));
        LocalDate of7 = LocalDate.of(2025, 1, 1);
        Intrinsics.checkNotNullExpressionValue(of7, "of(...)");
        Double valueOf = Double.valueOf(100.0d);
        HistoricalChartPoint historicalChartPoint = new HistoricalChartPoint(of7, new BigDecimal(String.valueOf(100.0d)));
        LocalDate of8 = LocalDate.of(2025, 1, 1);
        Intrinsics.checkNotNullExpressionValue(of8, "of(...)");
        HistoricalChartPoint historicalChartPoint2 = new HistoricalChartPoint(of8, new BigDecimal(String.valueOf(100.0d)));
        IntRange intRange = new IntRange(2023, 2025);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            arrayList.add(LocalDate.of(((IntIterator) it).nextInt(), 1, 1));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Date.from(((LocalDate) it2.next()).atStartOfDay(ZoneId.systemDefault()).toInstant()));
        }
        mockedExpectedPerformanceData = new IbbotsonChartData(projectionLine, contributionLine, historicalChartPoint, historicalChartPoint2, arrayList3, CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(300.0d), Double.valueOf(200.0d), valueOf}), valueOf, valueOf, "£");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PathEffect dashPathEffect_delegate$lambda$3() {
        return PathEffect.Companion.dashPathEffect$default(PathEffect.INSTANCE, new float[]{10.0f, 10.0f}, 0.0f, 2, null);
    }

    private static final PathEffect getDashPathEffect() {
        return (PathEffect) dashPathEffect$delegate.getValue();
    }

    /* renamed from: LinearChartWithAreaDefaults-zjMxDiM, reason: not valid java name */
    public static final LinearChartWithAreaStyle m12275LinearChartWithAreaDefaultszjMxDiM(long j, long j2, long j3, long j4, long j5, Composer composer, int i, int i2) {
        ComposerKt.sourceInformationMarkerStart(composer, -1291794163, "C(LinearChartWithAreaDefaults)N(firstLineColor:c#ui.graphics.Color,secondLineColor:c#ui.graphics.Color,areaHighColor:c#ui.graphics.Color,areaLowColor:c#ui.graphics.Color,axisColor:c#ui.graphics.Color)117@4430L6,118@4501L6,119@4572L6,120@4643L6,121@4711L6:IbbotsonChart.kt#9vfvqh");
        long m12438getMain0d7_KjU = (i2 & 1) != 0 ? MoneyfarmTheme.INSTANCE.getColors(composer, 6).getChart().getPrimary().m12438getMain0d7_KjU() : j;
        long m12446getMain0d7_KjU = (i2 & 2) != 0 ? MoneyfarmTheme.INSTANCE.getColors(composer, 6).getChart().getSecondary().m12446getMain0d7_KjU() : j2;
        long m12436getChild010d7_KjU = (i2 & 4) != 0 ? MoneyfarmTheme.INSTANCE.getColors(composer, 6).getChart().getPrimary().m12436getChild010d7_KjU() : j3;
        long m12437getChild020d7_KjU = (i2 & 8) != 0 ? MoneyfarmTheme.INSTANCE.getColors(composer, 6).getChart().getPrimary().m12437getChild020d7_KjU() : j4;
        long m12587getRegular0d7_KjU = (i2 & 16) != 0 ? MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12587getRegular0d7_KjU() : j5;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1291794163, i, -1, "com.moneyfarm.ds.composables.charts.LinearChartWithAreaDefaults (IbbotsonChart.kt:122)");
        }
        LinearChartWithAreaStyle linearChartWithAreaStyle = new LinearChartWithAreaStyle(m12438getMain0d7_KjU, m12446getMain0d7_KjU, m12436getChild010d7_KjU, m12437getChild020d7_KjU, m12587getRegular0d7_KjU, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return linearChartWithAreaStyle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String LinearChartWithArea$lambda$5$lambda$4(double d, String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        String format = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return currency + format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String LinearChartWithArea$lambda$7$lambda$6(Date it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new SimpleDateFormat("MMMM yyyy", Locale.getDefault()).format(it);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LinearChartWithArea(Modifier modifier, LinearChartWithAreaStyle linearChartWithAreaStyle, final IbbotsonChartData data, String str, Function2<? super Double, ? super String, String> function2, Function1<? super Date, String> function1, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        LinearChartWithAreaStyle linearChartWithAreaStyle2;
        String str2;
        int i4;
        Function2<? super Double, ? super String, String> function22;
        int i5;
        Function1<? super Date, String> function12;
        Composer composer2;
        final String str3;
        final Function1<? super Date, String> function13;
        final Modifier modifier3;
        final LinearChartWithAreaStyle linearChartWithAreaStyle3;
        final Function2<? super Double, ? super String, String> function23;
        ScopeUpdateScope endRestartGroup;
        Composer composer3;
        String str4;
        boolean z;
        Function2<? super Double, ? super String, String> function24;
        Modifier modifier4;
        LinearChartWithAreaStyle linearChartWithAreaStyle4;
        Function1<? super Date, String> function14;
        String str5;
        Function2<? super Double, ? super String, String> function25;
        ?? r2;
        final MutableState mutableState;
        final MutableFloatState mutableFloatState;
        int i6;
        Modifier modifier5;
        int i7;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(-445520029);
        ComposerKt.sourceInformation(startRestartGroup, "C(LinearChartWithArea)N(modifier,style,data,tooltipYearPrefix,amountFormatter,dateFormatter)139@5405L36,140@5464L34,141@5522L47,142@5592L36,144@5634L8458:IbbotsonChart.kt#9vfvqh");
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                linearChartWithAreaStyle2 = linearChartWithAreaStyle;
                if (startRestartGroup.changed(linearChartWithAreaStyle2)) {
                    i7 = 32;
                    i3 |= i7;
                }
            } else {
                linearChartWithAreaStyle2 = linearChartWithAreaStyle;
            }
            i7 = 16;
            i3 |= i7;
        } else {
            linearChartWithAreaStyle2 = linearChartWithAreaStyle;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(data) ? 256 : 128;
        }
        int i9 = i2 & 8;
        if (i9 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            str2 = str;
            i3 |= startRestartGroup.changed(str2) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                function22 = function2;
                i3 |= startRestartGroup.changedInstance(function22) ? 16384 : 8192;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((196608 & i) == 0) {
                    function12 = function1;
                    i3 |= startRestartGroup.changedInstance(function12) ? 131072 : 65536;
                    if (!startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
                        startRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(startRestartGroup, "133@5068L29,136@5214L57,137@5311L65");
                        if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                            startRestartGroup.skipToGroupEnd();
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                            }
                            composer3 = startRestartGroup;
                            linearChartWithAreaStyle4 = linearChartWithAreaStyle2;
                            function25 = function22;
                            function14 = function12;
                            r2 = 0;
                            modifier4 = modifier2;
                            str5 = str2;
                            str4 = "CC(remember):IbbotsonChart.kt#9igjgp";
                        } else {
                            Modifier.Companion companion = i8 != 0 ? Modifier.INSTANCE : modifier2;
                            if ((i2 & 2) != 0) {
                                z = false;
                                str4 = "CC(remember):IbbotsonChart.kt#9igjgp";
                                linearChartWithAreaStyle2 = m12275LinearChartWithAreaDefaultszjMxDiM(0L, 0L, 0L, 0L, 0L, startRestartGroup, 0, 31);
                                composer3 = startRestartGroup;
                                i3 &= -113;
                            } else {
                                composer3 = startRestartGroup;
                                str4 = "CC(remember):IbbotsonChart.kt#9igjgp";
                                z = false;
                            }
                            String str6 = i9 != 0 ? "" : str;
                            if (i4 != 0) {
                                ComposerKt.sourceInformationMarkerStart(composer3, 1351990268, str4);
                                Object rememberedValue = composer3.rememberedValue();
                                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue = new Function2() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda19
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            String LinearChartWithArea$lambda$5$lambda$4;
                                            LinearChartWithArea$lambda$5$lambda$4 = IbbotsonChartKt.LinearChartWithArea$lambda$5$lambda$4(((Double) obj).doubleValue(), (String) obj2);
                                            return LinearChartWithArea$lambda$5$lambda$4;
                                        }
                                    };
                                    composer3.updateRememberedValue(rememberedValue);
                                }
                                function24 = (Function2) rememberedValue;
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                            } else {
                                function24 = function2;
                            }
                            if (i5 != 0) {
                                ComposerKt.sourceInformationMarkerStart(composer3, 1351993380, str4);
                                Object rememberedValue2 = composer3.rememberedValue();
                                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda20
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            String LinearChartWithArea$lambda$7$lambda$6;
                                            LinearChartWithArea$lambda$7$lambda$6 = IbbotsonChartKt.LinearChartWithArea$lambda$7$lambda$6((Date) obj);
                                            return LinearChartWithArea$lambda$7$lambda$6;
                                        }
                                    };
                                    composer3.updateRememberedValue(rememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                LinearChartWithAreaStyle linearChartWithAreaStyle5 = linearChartWithAreaStyle2;
                                modifier4 = companion;
                                linearChartWithAreaStyle4 = linearChartWithAreaStyle5;
                                str5 = str6;
                                function25 = function24;
                                function14 = (Function1) rememberedValue2;
                                r2 = z;
                            } else {
                                LinearChartWithAreaStyle linearChartWithAreaStyle6 = linearChartWithAreaStyle2;
                                modifier4 = companion;
                                linearChartWithAreaStyle4 = linearChartWithAreaStyle6;
                                function14 = function1;
                                str5 = str6;
                                function25 = function24;
                                r2 = z;
                            }
                        }
                        int i10 = i3;
                        composer3.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-445520029, i10, -1, "com.moneyfarm.ds.composables.charts.LinearChartWithArea (IbbotsonChart.kt:138)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composer3, 1351996359, str4);
                        Object rememberedValue3 = composer3.rememberedValue();
                        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue3 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                            composer3.updateRememberedValue(rememberedValue3);
                        }
                        final MutableFloatState mutableFloatState2 = (MutableFloatState) rememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerStart(composer3, 1351998245, str4);
                        Object rememberedValue4 = composer3.rememberedValue();
                        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf((boolean) r2), null, 2, null);
                            composer3.updateRememberedValue(rememberedValue4);
                        }
                        final MutableState mutableState2 = (MutableState) rememberedValue4;
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerStart(composer3, 1352000114, str4);
                        Object rememberedValue5 = composer3.rememberedValue();
                        if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            composer3.updateRememberedValue(rememberedValue5);
                        }
                        MutableState mutableState3 = (MutableState) rememberedValue5;
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerStart(composer3, 1352002343, str4);
                        Object rememberedValue6 = composer3.rememberedValue();
                        if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue6 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                            composer3.updateRememberedValue(rememberedValue6);
                        }
                        MutableFloatState mutableFloatState3 = (MutableFloatState) rememberedValue6;
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r2);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, r2));
                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                        Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer3, modifier4);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        Modifier modifier6 = modifier4;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor);
                        } else {
                            composer3.useNode();
                        }
                        Composer m5397constructorimpl = Updater.m5397constructorimpl(composer3);
                        Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                            m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                            m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                        }
                        Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -1206618887, "C148@5776L625,164@6412L7079,145@5669L7822:IbbotsonChart.kt#9vfvqh");
                        boolean z2 = true;
                        Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Unit unit = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -38927558, str4);
                        IbbotsonChartKt$LinearChartWithArea$3$1$1 rememberedValue7 = composer3.rememberedValue();
                        if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue7 = new IbbotsonChartKt$LinearChartWithArea$3$1$1(mutableState2, mutableFloatState2, mutableState3);
                            composer3.updateRememberedValue(rememberedValue7);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(fillMaxSize$default, unit, (PointerInputEventHandler) rememberedValue7);
                        ComposerKt.sourceInformationMarkerStart(composer3, -38900752, str4);
                        boolean changedInstance = composer3.changedInstance(data);
                        if ((((i10 & b.p) ^ 48) <= 32 || !composer3.changed(linearChartWithAreaStyle4)) && (i10 & 48) != 32) {
                            z2 = false;
                        }
                        boolean z3 = changedInstance | z2;
                        Object rememberedValue8 = composer3.rememberedValue();
                        if (z3 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            linearChartWithAreaStyle3 = linearChartWithAreaStyle4;
                            mutableState = mutableState3;
                            mutableFloatState = mutableFloatState3;
                            i6 = 0;
                            Function1 function15 = new Function1() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda21
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit LinearChartWithArea$lambda$39$lambda$37$lambda$36;
                                    LinearChartWithArea$lambda$39$lambda$37$lambda$36 = IbbotsonChartKt.LinearChartWithArea$lambda$39$lambda$37$lambda$36(IbbotsonChartData.this, linearChartWithAreaStyle3, mutableFloatState, mutableState2, mutableFloatState2, mutableState, (DrawScope) obj);
                                    return LinearChartWithArea$lambda$39$lambda$37$lambda$36;
                                }
                            };
                            composer3.updateRememberedValue(function15);
                            rememberedValue8 = function15;
                        } else {
                            linearChartWithAreaStyle3 = linearChartWithAreaStyle4;
                            mutableState = mutableState3;
                            mutableFloatState = mutableFloatState3;
                            i6 = 0;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        CanvasKt.Canvas(pointerInput, (Function1) rememberedValue8, composer3, i6);
                        TooltipData LinearChartWithArea$lambda$15 = LinearChartWithArea$lambda$15(mutableState);
                        if (LinearChartWithArea$lambda$15 == null) {
                            composer3.startReplaceGroup(-1199056780);
                            composer3.endReplaceGroup();
                            composer2 = composer3;
                            modifier5 = modifier6;
                        } else {
                            composer3.startReplaceGroup(-1199056779);
                            ComposerKt.sourceInformation(composer3, "*350@13567L509");
                            int i11 = i10 << 12;
                            composer2 = composer3;
                            modifier5 = modifier6;
                            ChartTooltip(Modifier.INSTANCE, LinearChartWithArea$lambda$15, LinearChartWithArea$lambda$15.getProjectionValue(), LinearChartWithArea$lambda$15.getContributionValue(), LinearChartWithArea$lambda$15.getDate(), data.getCurrencyCode(), LinearChartWithArea$lambda$18(mutableFloatState), str5, function25, function14, composer2, (i11 & 1879048192) | (29360128 & i11) | 6 | (234881024 & i11), 0);
                            Unit unit2 = Unit.INSTANCE;
                            composer2.endReplaceGroup();
                            Unit unit3 = Unit.INSTANCE;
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
                        modifier3 = modifier5;
                        str3 = str5;
                        function23 = function25;
                        function13 = function14;
                    } else {
                        composer2 = startRestartGroup;
                        composer2.skipToGroupEnd();
                        str3 = str;
                        function13 = function1;
                        modifier3 = modifier2;
                        linearChartWithAreaStyle3 = linearChartWithAreaStyle2;
                        function23 = function2;
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda22
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit LinearChartWithArea$lambda$40;
                                LinearChartWithArea$lambda$40 = IbbotsonChartKt.LinearChartWithArea$lambda$40(Modifier.this, linearChartWithAreaStyle3, data, str3, function23, function13, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                return LinearChartWithArea$lambda$40;
                            }
                        });
                        return;
                    }
                    return;
                }
                function12 = function1;
                if (!startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            function22 = function2;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            function12 = function1;
            if (!startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        str2 = str;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        function22 = function2;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        function12 = function1;
        if (!startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float LinearChartWithArea$lambda$9(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    private static final boolean LinearChartWithArea$lambda$12(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LinearChartWithArea$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final TooltipData LinearChartWithArea$lambda$15(MutableState<TooltipData> mutableState) {
        return mutableState.getValue();
    }

    private static final float LinearChartWithArea$lambda$18(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinearChartWithArea$lambda$39$lambda$37$lambda$36(IbbotsonChartData ibbotsonChartData, LinearChartWithAreaStyle linearChartWithAreaStyle, MutableFloatState mutableFloatState, MutableState mutableState, MutableFloatState mutableFloatState2, MutableState mutableState2, DrawScope Canvas) {
        float f;
        LocalDate localDate;
        float f2;
        float f3;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        mutableFloatState.setFloatValue(Float.intBitsToFloat((int) (Canvas.mo6683getSizeNHjbRc() >> 32)));
        float intBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo6683getSizeNHjbRc() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR));
        float f4 = Canvas.mo808toPx0680j_4(ExpectedPerformanceChartDefaults.INSTANCE.m12264getLINE_STROKE_WIDTHD9Ej5fM());
        List<ExpectedChartPoint.ProjectionPoint> data = ibbotsonChartData.getProjectionLine().getData();
        List<ExpectedChartPoint.ContributionPoint> data2 = ibbotsonChartData.getContributionLine().getData();
        if (data.isEmpty() && data2.isEmpty()) {
            return Unit.INSTANCE;
        }
        List<ExpectedChartPoint.ProjectionPoint> list = data;
        ArrayList arrayList = new ArrayList();
        for (ExpectedChartPoint.ProjectionPoint projectionPoint : list) {
            CollectionsKt.addAll(arrayList, CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(projectionPoint.getY()), Double.valueOf(projectionPoint.getOuterLowerBound()), Double.valueOf(projectionPoint.getOuterUpperBound()), Double.valueOf(projectionPoint.getInnerLowerBound()), Double.valueOf(projectionPoint.getInnerUpperBound())}));
        }
        ArrayList arrayList2 = arrayList;
        List<ExpectedChartPoint.ContributionPoint> list2 = data2;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Double.valueOf(((ExpectedChartPoint.ContributionPoint) it.next()).getY()));
        }
        List plus = CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList3);
        if (plus.isEmpty()) {
            return Unit.INSTANCE;
        }
        List list3 = plus;
        Double minOrNull = CollectionsKt.minOrNull((Iterable<? extends Double>) list3);
        double doubleValue = minOrNull != null ? minOrNull.doubleValue() : 0.0d;
        Double maxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Double>) list3);
        double doubleValue2 = (maxOrNull != null ? maxOrNull.doubleValue() : 1.0d) - doubleValue;
        float f5 = doubleValue2 == 0.0d ? 0.0f : intBitsToFloat / ((float) doubleValue2);
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((ExpectedChartPoint.ProjectionPoint) it2.next()).getX());
        }
        ArrayList arrayList5 = arrayList4;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList6.add(((ExpectedChartPoint.ContributionPoint) it3.next()).getX());
        }
        List sorted = CollectionsKt.sorted(CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayList5, (Iterable) arrayList6)));
        if (sorted.isEmpty()) {
            return Unit.INSTANCE;
        }
        LocalDate localDate2 = (LocalDate) CollectionsKt.first(sorted);
        float between = (float) ChronoUnit.DAYS.between(localDate2, (LocalDate) CollectionsKt.last(sorted));
        float LinearChartWithArea$lambda$18 = between > 0.0f ? LinearChartWithArea$lambda$18(mutableFloatState) / between : 0.0f;
        float f6 = f5;
        double d = doubleValue;
        LinearChartWithArea$lambda$39$lambda$37$lambda$36$drawConfidenceArea(Canvas, localDate2, LinearChartWithArea$lambda$18, intBitsToFloat, d, f6, data, new Function1() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                double LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$29;
                LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$29 = IbbotsonChartKt.LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$29((ExpectedChartPoint.ProjectionPoint) obj);
                return Double.valueOf(LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$29);
            }
        }, new Function1() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                double LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$30;
                LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$30 = IbbotsonChartKt.LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$30((ExpectedChartPoint.ProjectionPoint) obj);
                return Double.valueOf(LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$30);
            }
        }, linearChartWithAreaStyle.m12287getAreaLowColor0d7_KjU());
        float f7 = LinearChartWithArea$lambda$18;
        LinearChartWithArea$lambda$39$lambda$37$lambda$36$drawConfidenceArea(Canvas, localDate2, f7, intBitsToFloat, d, f6, data, new Function1() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                double LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$31;
                LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$31 = IbbotsonChartKt.LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$31((ExpectedChartPoint.ProjectionPoint) obj);
                return Double.valueOf(LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$31);
            }
        }, new Function1() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                double LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$32;
                LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$32 = IbbotsonChartKt.LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$32((ExpectedChartPoint.ProjectionPoint) obj);
                return Double.valueOf(LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$32);
            }
        }, linearChartWithAreaStyle.m12286getAreaHighColor0d7_KjU());
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ExpectedChartPoint.ProjectionPoint projectionPoint2 : list) {
            arrayList7.add(TuplesKt.to(projectionPoint2.getX(), Double.valueOf(projectionPoint2.getY())));
        }
        LinearChartWithArea$lambda$39$lambda$37$lambda$36$drawChartLine(Canvas, f4, localDate2, f7, intBitsToFloat, d, f6, arrayList7, linearChartWithAreaStyle.m12289getFirstLineColor0d7_KjU());
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (ExpectedChartPoint.ContributionPoint contributionPoint : list2) {
            arrayList8.add(TuplesKt.to(contributionPoint.getX(), Double.valueOf(contributionPoint.getY())));
        }
        LinearChartWithArea$lambda$39$lambda$37$lambda$36$drawChartLine(Canvas, f4, localDate2, f7, intBitsToFloat, d, f6, arrayList8, linearChartWithAreaStyle.m12290getSecondLineColor0d7_KjU());
        if (LinearChartWithArea$lambda$12(mutableState)) {
            Pair<Double, LocalDate> LinearChartWithArea$lambda$39$lambda$37$lambda$36$findNearestDataValue = LinearChartWithArea$lambda$39$lambda$37$lambda$36$findNearestDataValue(f7, localDate2, data, LinearChartWithArea$lambda$9(mutableFloatState2));
            Double component1 = LinearChartWithArea$lambda$39$lambda$37$lambda$36$findNearestDataValue.component1();
            LocalDate component2 = LinearChartWithArea$lambda$39$lambda$37$lambda$36$findNearestDataValue.component2();
            Pair<Double, LocalDate> LinearChartWithArea$lambda$39$lambda$37$lambda$36$findNearestDataValue2 = LinearChartWithArea$lambda$39$lambda$37$lambda$36$findNearestDataValue(f7, localDate2, data2, LinearChartWithArea$lambda$9(mutableFloatState2));
            Double component12 = LinearChartWithArea$lambda$39$lambda$37$lambda$36$findNearestDataValue2.component1();
            LocalDate component22 = LinearChartWithArea$lambda$39$lambda$37$lambda$36$findNearestDataValue2.component2();
            LocalDate localDate3 = component2 == null ? component22 : component2;
            mutableState2.setValue(new TooltipData(localDate3 != null ? LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX(localDate2, f7, localDate3) : LinearChartWithArea$lambda$9(mutableFloatState2), component1, component12, localDate3));
            DrawScope.m6669drawLineNGM6Ib0$default(Canvas, linearChartWithAreaStyle.m12288getAxisColor0d7_KjU(), Offset.m5826constructorimpl((Float.floatToRawIntBits(r8) << 32) | (Float.floatToRawIntBits(0.0f) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), Offset.m5826constructorimpl((Float.floatToRawIntBits(intBitsToFloat) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR) | (Float.floatToRawIntBits(r8) << 32)), Canvas.mo808toPx0680j_4(ExpectedPerformanceChartDefaults.INSTANCE.m12263getDRAG_INDICATOR_STROKE_WIDTHD9Ej5fM()), 0, getDashPathEffect(), 0.0f, null, 0, 464, null);
            if (component1 == null || component2 == null) {
                f = f6;
                localDate = localDate2;
                f2 = f7;
                f3 = intBitsToFloat;
            } else {
                localDate = localDate2;
                f2 = f7;
                float LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX = LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX(localDate, f2, component2);
                float LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY = LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY(intBitsToFloat, d, f6, component1.doubleValue());
                f3 = intBitsToFloat;
                f = f6;
                DrawScope.m6664drawCircleVaOC9Bg$default(Canvas, Color.m6103copywmQWz5c$default(linearChartWithAreaStyle.m12289getFirstLineColor0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), Canvas.mo808toPx0680j_4(ExpectedPerformanceChartDefaults.INSTANCE.m12261getDOT_BORDER_RADIUSD9Ej5fM()), Offset.m5826constructorimpl((Float.floatToRawIntBits(LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX) << 32) | (Float.floatToRawIntBits(LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                DrawScope.m6664drawCircleVaOC9Bg$default(Canvas, linearChartWithAreaStyle.m12289getFirstLineColor0d7_KjU(), Canvas.mo808toPx0680j_4(ExpectedPerformanceChartDefaults.INSTANCE.m12262getDOT_RADIUSD9Ej5fM()), Offset.m5826constructorimpl((Float.floatToRawIntBits(LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX) << 32) | (Float.floatToRawIntBits(LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            }
            if (component12 != null && component22 != null) {
                float LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX2 = LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX(localDate, f2, component22);
                float LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY2 = LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY(f3, d, f, component12.doubleValue());
                DrawScope.m6664drawCircleVaOC9Bg$default(Canvas, Color.m6103copywmQWz5c$default(linearChartWithAreaStyle.m12290getSecondLineColor0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), Canvas.mo808toPx0680j_4(ExpectedPerformanceChartDefaults.INSTANCE.m12261getDOT_BORDER_RADIUSD9Ej5fM()), Offset.m5826constructorimpl((Float.floatToRawIntBits(LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX2) << 32) | (Float.floatToRawIntBits(LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY2) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                DrawScope.m6664drawCircleVaOC9Bg$default(Canvas, linearChartWithAreaStyle.m12290getSecondLineColor0d7_KjU(), Canvas.mo808toPx0680j_4(ExpectedPerformanceChartDefaults.INSTANCE.m12262getDOT_RADIUSD9Ej5fM()), Offset.m5826constructorimpl((Float.floatToRawIntBits(LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX2) << 32) | (Float.floatToRawIntBits(LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY2) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            }
        }
        return Unit.INSTANCE;
    }

    private static final float LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX(LocalDate localDate, float f, LocalDate localDate2) {
        return ((float) ChronoUnit.DAYS.between(localDate, localDate2)) * f;
    }

    private static final <T extends ExpectedChartPoint> Pair<Double, LocalDate> LinearChartWithArea$lambda$39$lambda$37$lambda$36$findNearestDataValue(float f, LocalDate localDate, List<? extends T> list, float f2) {
        Object next;
        if (list.isEmpty()) {
            return TuplesKt.to(null, null);
        }
        LocalDate plusDays = localDate.plusDays(f2 / f);
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                LocalDate localDate2 = plusDays;
                long abs = Math.abs(ChronoUnit.DAYS.between(((ExpectedChartPoint) next).getX(), localDate2));
                do {
                    Object next2 = it.next();
                    long abs2 = Math.abs(ChronoUnit.DAYS.between(((ExpectedChartPoint) next2).getX(), localDate2));
                    if (abs > abs2) {
                        next = next2;
                        abs = abs2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        ExpectedChartPoint expectedChartPoint = (ExpectedChartPoint) next;
        return TuplesKt.to(expectedChartPoint != null ? Double.valueOf(expectedChartPoint.getY()) : null, expectedChartPoint != null ? expectedChartPoint.getX() : null);
    }

    private static final void LinearChartWithArea$lambda$39$lambda$37$lambda$36$drawChartLine(DrawScope drawScope, float f, LocalDate localDate, float f2, float f3, double d, float f4, List<Pair<LocalDate, Double>> list, long j) {
        if (list.isEmpty()) {
            return;
        }
        Iterator<T> it = list.iterator();
        if (!it.hasNext()) {
            CollectionsKt.emptyList();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            Pair pair = (Pair) next2;
            Pair pair2 = (Pair) next;
            float LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX = LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX(localDate, f2, (LocalDate) pair2.getFirst());
            float LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY = LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY(f3, d, f4, ((Number) pair2.getSecond()).doubleValue());
            long m5826constructorimpl = Offset.m5826constructorimpl((Float.floatToRawIntBits(LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX) << 32) | (Float.floatToRawIntBits(LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR));
            float LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX2 = LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX(localDate, f2, (LocalDate) pair.getFirst());
            float LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY2 = LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY(f3, d, f4, ((Number) pair.getSecond()).doubleValue());
            DrawScope.m6669drawLineNGM6Ib0$default(drawScope, j, m5826constructorimpl, Offset.m5826constructorimpl((Float.floatToRawIntBits(LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX2) << 32) | (Float.floatToRawIntBits(LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY2) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), f, 0, null, 0.0f, null, 0, 496, null);
            arrayList.add(Unit.INSTANCE);
            next = next2;
        }
    }

    private static final void LinearChartWithArea$lambda$39$lambda$37$lambda$36$drawConfidenceArea(DrawScope drawScope, LocalDate localDate, float f, float f2, double d, float f3, List<ExpectedChartPoint.ProjectionPoint> list, Function1<? super ExpectedChartPoint.ProjectionPoint, Double> function1, Function1<? super ExpectedChartPoint.ProjectionPoint, Double> function12, long j) {
        if (list.isEmpty()) {
            return;
        }
        Path Path = AndroidPath_androidKt.Path();
        List<ExpectedChartPoint.ProjectionPoint> list2 = list;
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ExpectedChartPoint.ProjectionPoint projectionPoint = (ExpectedChartPoint.ProjectionPoint) obj;
            float LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX = LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX(localDate, f, projectionPoint.getX());
            float LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY = LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY(f2, d, f3, function12.invoke(projectionPoint).doubleValue());
            if (i == 0) {
                Path.moveTo(LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX, LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY);
            } else {
                Path.lineTo(LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX, LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY);
            }
            i = i2;
        }
        for (ExpectedChartPoint.ProjectionPoint projectionPoint2 : CollectionsKt.reversed(list2)) {
            Path.lineTo(LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapX(localDate, f, projectionPoint2.getX()), LinearChartWithArea$lambda$39$lambda$37$lambda$36$mapY(f2, d, f3, function1.invoke(projectionPoint2).doubleValue()));
        }
        Path.close();
        DrawScope.m6673drawPathLG529CI$default(drawScope, Path, j, 0.0f, null, null, 0, 60, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$29(ExpectedChartPoint.ProjectionPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getOuterLowerBound();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$30(ExpectedChartPoint.ProjectionPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getOuterUpperBound();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$31(ExpectedChartPoint.ProjectionPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getInnerLowerBound();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double LinearChartWithArea$lambda$39$lambda$37$lambda$36$lambda$32(ExpectedChartPoint.ProjectionPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getInnerUpperBound();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChartTooltip$lambda$42$lambda$41(double d, String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        String format = String.format("%0.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return currency + format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChartTooltip$lambda$44$lambda$43(Date it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new SimpleDateFormat("MMMM yyyy", Locale.getDefault()).format(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ChartTooltip(Modifier modifier, TooltipData tooltipData, final Double d, final Double d2, final LocalDate localDate, final String str, final float f, String str2, Function2<? super Double, ? super String, String> function2, Function1<? super Date, String> function1, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        TooltipData tooltipData2;
        Double d3;
        String str3;
        String str4;
        int i4;
        int i5;
        int i6;
        Composer composer2;
        final Function2<? super Double, ? super String, String> function22;
        final Function1<? super Date, String> function12;
        final String str5;
        ScopeUpdateScope endRestartGroup;
        int i7;
        final Function2<? super Double, ? super String, String> function23;
        final Function1<? super Date, String> function13;
        int i8;
        int ChartTooltip$lambda$47;
        float ChartTooltip$lambda$472;
        Object rememberedValue;
        Composer startRestartGroup = composer.startRestartGroup(160543118);
        ComposerKt.sourceInformation(startRestartGroup, "C(ChartTooltip)N(modifier,tooltipData,projectionValue,contributionValue,date,currencyCode,containerWidth,tooltipYearPrefix,amountFormatter,dateFormatter)376@14422L58,377@14520L65,379@14621L7,381@14702L33,414@15623L67,417@15733L6,419@15798L1143,411@15529L1412:IbbotsonChart.kt#9vfvqh");
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            tooltipData2 = tooltipData;
            i3 |= startRestartGroup.changedInstance(tooltipData2) ? 32 : 16;
        } else {
            tooltipData2 = tooltipData;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(d) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            d3 = d2;
            i3 |= startRestartGroup.changed(d3) ? 2048 : 1024;
        } else {
            d3 = d2;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(localDate) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            str3 = str;
            i3 |= startRestartGroup.changed(str3) ? 131072 : 65536;
        } else {
            str3 = str;
        }
        if ((1572864 & i) == 0) {
            i3 |= startRestartGroup.changed(f) ? 1048576 : 524288;
        }
        int i10 = i2 & 128;
        if (i10 != 0) {
            i3 |= 12582912;
        } else if ((12582912 & i) == 0) {
            str4 = str2;
            i3 |= startRestartGroup.changed(str4) ? 8388608 : 4194304;
            i4 = i2 & 256;
            if (i4 == 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                i3 |= startRestartGroup.changedInstance(function2) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            }
            i5 = i2 & 512;
            if (i5 == 0) {
                i3 |= 805306368;
            } else if ((i & 805306368) == 0) {
                i6 = i5;
                i3 |= startRestartGroup.changedInstance(function1) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
                if (!startRestartGroup.shouldExecute((i3 & 306783379) != 306783378, i3 & 1)) {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    function22 = function2;
                    function12 = function1;
                    str5 = str4;
                } else {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    final String str6 = i10 != 0 ? "" : str4;
                    if (i4 != 0) {
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -336875768, "CC(remember):IbbotsonChart.kt#9igjgp");
                        Object rememberedValue2 = startRestartGroup.rememberedValue();
                        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = new Function2() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    String ChartTooltip$lambda$42$lambda$41;
                                    ChartTooltip$lambda$42$lambda$41 = IbbotsonChartKt.ChartTooltip$lambda$42$lambda$41(((Double) obj).doubleValue(), (String) obj2);
                                    return ChartTooltip$lambda$42$lambda$41;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        function23 = (Function2) rememberedValue2;
                        i7 = 0;
                    } else {
                        i7 = 0;
                        function23 = function2;
                    }
                    if (i6 != 0) {
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -336872625, "CC(remember):IbbotsonChart.kt#9igjgp");
                        Object rememberedValue3 = startRestartGroup.rememberedValue();
                        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue3 = new Function1() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    String ChartTooltip$lambda$44$lambda$43;
                                    ChartTooltip$lambda$44$lambda$43 = IbbotsonChartKt.ChartTooltip$lambda$44$lambda$43((Date) obj);
                                    return ChartTooltip$lambda$44$lambda$43;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        function13 = (Function1) rememberedValue3;
                    } else {
                        function13 = function1;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        i8 = i7;
                        ComposerKt.traceEventStart(160543118, i3, -1, "com.moneyfarm.ds.composables.charts.ChartTooltip (IbbotsonChart.kt:378)");
                    } else {
                        i8 = i7;
                    }
                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localDensity);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Density density = (Density) consume;
                    float mo808toPx0680j_4 = density.mo808toPx0680j_4(Dp.m8848constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -336866833, "CC(remember):IbbotsonChart.kt#9igjgp");
                    Object rememberedValue4 = startRestartGroup.rememberedValue();
                    if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = SnapshotIntStateKt.mutableIntStateOf(i8);
                        startRestartGroup.updateRememberedValue(rememberedValue4);
                    }
                    final MutableIntState mutableIntState = (MutableIntState) rememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    float x = tooltipData2.getX();
                    float f2 = f - mo808toPx0680j_4;
                    int i11 = (x - ((float) (ChartTooltip$lambda$47(mutableIntState) / 2)) < mo808toPx0680j_4 || ((float) (ChartTooltip$lambda$47(mutableIntState) / 2)) + x > f2) ? i8 : 1;
                    int i12 = x - ((float) (ChartTooltip$lambda$47(mutableIntState) / 2)) < mo808toPx0680j_4 ? 1 : i8;
                    int i13 = ((float) (ChartTooltip$lambda$47(mutableIntState) / 2)) + x > f2 ? 1 : i8;
                    if (i11 != 0) {
                        ChartTooltip$lambda$47 = ChartTooltip$lambda$47(mutableIntState) / 2;
                    } else {
                        if (i12 != 0) {
                            ChartTooltip$lambda$472 = x + mo808toPx0680j_4;
                        } else if (i13 != 0) {
                            ChartTooltip$lambda$472 = f2 - ChartTooltip$lambda$47(mutableIntState);
                        } else {
                            ChartTooltip$lambda$47 = ChartTooltip$lambda$47(mutableIntState) / 2;
                        }
                        Modifier m1176offsetVpY3zN4$default = OffsetKt.m1176offsetVpY3zN4$default(modifier2, density.mo804toDpu2uoSUM(ChartTooltip$lambda$472), 0.0f, 2, null);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -336837327, "CC(remember):IbbotsonChart.kt#9igjgp");
                        rememberedValue = startRestartGroup.rememberedValue();
                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit ChartTooltip$lambda$51$lambda$50;
                                    ChartTooltip$lambda$51$lambda$50 = IbbotsonChartKt.ChartTooltip$lambda$51$lambda$50(MutableIntState.this, (IntSize) obj);
                                    return ChartTooltip$lambda$51$lambda$50;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        final Double d4 = d3;
                        final String str7 = str3;
                        function12 = function13;
                        str5 = str6;
                        function22 = function23;
                        composer2 = startRestartGroup;
                        CardKt.m2313CardFjzlyU(OnRemeasuredModifierKt.onSizeChanged(m1176offsetVpY3zN4$default, (Function1) rememberedValue), null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12585getLight0d7_KjU(), 0L, null, Dp.m8848constructorimpl(2), ComposableLambdaKt.rememberComposableLambda(-1967722549, true, new Function2() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit ChartTooltip$lambda$56;
                                ChartTooltip$lambda$56 = IbbotsonChartKt.ChartTooltip$lambda$56(localDate, d, d4, function13, str6, function23, str7, (Composer) obj, ((Integer) obj2).intValue());
                                return ChartTooltip$lambda$56;
                            }
                        }, startRestartGroup, 54), composer2, 1769472, 26);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    ChartTooltip$lambda$472 = x - ChartTooltip$lambda$47;
                    Modifier m1176offsetVpY3zN4$default2 = OffsetKt.m1176offsetVpY3zN4$default(modifier2, density.mo804toDpu2uoSUM(ChartTooltip$lambda$472), 0.0f, 2, null);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -336837327, "CC(remember):IbbotsonChart.kt#9igjgp");
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    final Double d42 = d3;
                    final String str72 = str3;
                    function12 = function13;
                    str5 = str6;
                    function22 = function23;
                    composer2 = startRestartGroup;
                    CardKt.m2313CardFjzlyU(OnRemeasuredModifierKt.onSizeChanged(m1176offsetVpY3zN4$default2, (Function1) rememberedValue), null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12585getLight0d7_KjU(), 0L, null, Dp.m8848constructorimpl(2), ComposableLambdaKt.rememberComposableLambda(-1967722549, true, new Function2() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit ChartTooltip$lambda$56;
                            ChartTooltip$lambda$56 = IbbotsonChartKt.ChartTooltip$lambda$56(localDate, d, d42, function13, str6, function23, str72, (Composer) obj, ((Integer) obj2).intValue());
                            return ChartTooltip$lambda$56;
                        }
                    }, startRestartGroup, 54), composer2, 1769472, 26);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                final Modifier modifier3 = modifier2;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    final TooltipData tooltipData3 = tooltipData2;
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit ChartTooltip$lambda$57;
                            ChartTooltip$lambda$57 = IbbotsonChartKt.ChartTooltip$lambda$57(Modifier.this, tooltipData3, d, d2, localDate, str, f, str5, function22, function12, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return ChartTooltip$lambda$57;
                        }
                    });
                    return;
                }
                return;
            }
            i6 = i5;
            if (!startRestartGroup.shouldExecute((i3 & 306783379) != 306783378, i3 & 1)) {
            }
            final Modifier modifier32 = modifier2;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        str4 = str2;
        i4 = i2 & 256;
        if (i4 == 0) {
        }
        i5 = i2 & 512;
        if (i5 == 0) {
        }
        i6 = i5;
        if (!startRestartGroup.shouldExecute((i3 & 306783379) != 306783378, i3 & 1)) {
        }
        final Modifier modifier322 = modifier2;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final int ChartTooltip$lambda$47(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChartTooltip$lambda$51$lambda$50(MutableIntState mutableIntState, IntSize intSize) {
        mutableIntState.setIntValue((int) (intSize.m9023unboximpl() >> 32));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChartTooltip$lambda$56(LocalDate localDate, Double d, Double d2, Function1 function1, String str, Function2 function2, String str2, Composer composer, int i) {
        int i2;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C420@15808L1127:IbbotsonChart.kt#9vfvqh");
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1967722549, i, -1, "com.moneyfarm.ds.composables.charts.ChartTooltip.<anonymous> (IbbotsonChart.kt:420)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer2);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1859101014, "C:IbbotsonChart.kt#9vfvqh");
            if (localDate == null) {
                composer2.startReplaceGroup(1859091650);
                composer2.endReplaceGroup();
                i2 = 6;
            } else {
                composer2.startReplaceGroup(1859091651);
                ComposerKt.sourceInformation(composer2, "*429@16321L10,430@16382L6,427@16153L270");
                Date from = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
                Intrinsics.checkNotNull(from);
                String str3 = (String) function1.invoke(from);
                if (str.length() > 0) {
                    str3 = str + StringUtils.SPACE + str3;
                }
                i2 = 6;
                TextKt.m2626Text4IGK_g(str3, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, 6).getBody2(), composer, 0, 0, 65530);
                composer2 = composer;
                composer2.endReplaceGroup();
            }
            if (d == null) {
                composer2.startReplaceGroup(1859569081);
            } else {
                composer2.startReplaceGroup(1859569082);
                ComposerKt.sourceInformation(composer2, "*437@16622L6,435@16499L166");
                m12276TooltipValueFNF3uiM(null, (String) function2.invoke(Double.valueOf(d.doubleValue()), str2), MoneyfarmTheme.INSTANCE.getColors(composer2, i2).getChart().getPrimary().m12438getMain0d7_KjU(), composer2, 0, 1);
            }
            composer2.endReplaceGroup();
            if (d2 == null) {
                composer2.startReplaceGroup(1859811191);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1859811192);
                ComposerKt.sourceInformation(composer2, "*444@16866L6,442@16743L168");
                m12276TooltipValueFNF3uiM(null, (String) function2.invoke(Double.valueOf(d2.doubleValue()), str2), MoneyfarmTheme.INSTANCE.getColors(composer2, i2).getChart().getSecondary().m12446getMain0d7_KjU(), composer2, 0, 1);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: TooltipValue-FNF3uiM, reason: not valid java name */
    public static final void m12276TooltipValueFNF3uiM(Modifier modifier, final String str, final long j, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        String str2;
        Composer composer2;
        final Modifier modifier3;
        Composer startRestartGroup = composer.startRestartGroup(2044846658);
        ComposerKt.sourceInformation(startRestartGroup, "C(TooltipValue)N(modifier,value,color:c#ui.graphics.Color)453@17048L578:IbbotsonChart.kt#9vfvqh");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i3 |= startRestartGroup.changed(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(j) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2044846658, i3, -1, "com.moneyfarm.ds.composables.charts.TooltipValue (IbbotsonChart.kt:452)");
            }
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, startRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1649808877, "C458@17226L144,464@17379L241:IbbotsonChart.kt#9vfvqh");
            BoxKt.Box(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(8)), RoundedCornerShapeKt.getCircleShape()), j, null, 2, null), startRestartGroup, 0);
            Alignment.Horizontal start = Alignment.INSTANCE.getStart();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), start, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, companion2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2115908572, "C467@17514L10,468@17571L6,465@17439L171:IbbotsonChart.kt#9vfvqh");
            composer2 = startRestartGroup;
            TextKt.m2626Text4IGK_g(str2, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getBody2(), composer2, (i3 >> 3) & 14, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = companion;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TooltipValue_FNF3uiM$lambda$60;
                    TooltipValue_FNF3uiM$lambda$60 = IbbotsonChartKt.TooltipValue_FNF3uiM$lambda$60(Modifier.this, str, j, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return TooltipValue_FNF3uiM$lambda$60;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void YAxisLabels(Modifier modifier, final IbbotsonChartData ibbotsonChartData, Function2<? super Double, ? super String, String> function2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        IbbotsonChartData ibbotsonChartData2;
        Function2<? super Double, ? super String, String> function22;
        Modifier.Companion companion;
        final Function2<? super Double, ? super String, String> function23;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-1593240487);
        ComposerKt.sourceInformation(startRestartGroup, "C(YAxisLabels)N(modifier,data,yAxisAmountFormatter)475@17773L58:IbbotsonChart.kt#9vfvqh");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            ibbotsonChartData2 = ibbotsonChartData;
            i3 |= startRestartGroup.changedInstance(ibbotsonChartData2) ? 32 : 16;
        } else {
            ibbotsonChartData2 = ibbotsonChartData;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            function22 = function2;
            i3 |= startRestartGroup.changedInstance(function22) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                companion = modifier2;
                function23 = function22;
            } else {
                companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (i5 != 0) {
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2095745997, "CC(remember):IbbotsonChart.kt#9igjgp");
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function2() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                String YAxisLabels$lambda$62$lambda$61;
                                YAxisLabels$lambda$62$lambda$61 = IbbotsonChartKt.YAxisLabels$lambda$62$lambda$61(((Double) obj).doubleValue(), (String) obj2);
                                return YAxisLabels$lambda$62$lambda$61;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    function23 = (Function2) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                } else {
                    function23 = function22;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1593240487, i3, -1, "com.moneyfarm.ds.composables.charts.YAxisLabels (IbbotsonChart.kt:475)");
                }
                if (ibbotsonChartData2.getYLabels().isEmpty()) {
                    startRestartGroup.startReplaceGroup(-561250071);
                } else {
                    startRestartGroup.startReplaceGroup(-543506446);
                    ComposerKt.sourceInformation(startRestartGroup, "477@17880L487");
                    Modifier fillMaxHeight$default = SizeKt.fillMaxHeight$default(companion, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Horizontal end = Alignment.INSTANCE.getEnd();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(spaceBetween, end, startRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxHeight$default);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor);
                    } else {
                        startRestartGroup.useNode();
                    }
                    Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                    Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                    }
                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1226244985, "C:IbbotsonChart.kt#9vfvqh");
                    startRestartGroup.startReplaceGroup(316651357);
                    ComposerKt.sourceInformation(startRestartGroup, "*485@18241L10,486@18302L6,483@18117L226");
                    Iterator<T> it = ibbotsonChartData2.getYLabels().iterator();
                    while (it.hasNext()) {
                        TextKt.m2626Text4IGK_g(function23.invoke(Double.valueOf(((Number) it.next()).doubleValue()), ibbotsonChartData2.getCurrencyCode()), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getBody2(), startRestartGroup, 0, 0, 65530);
                        ibbotsonChartData2 = ibbotsonChartData;
                    }
                    startRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                }
                startRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                final Modifier modifier3 = companion;
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit YAxisLabels$lambda$65;
                        YAxisLabels$lambda$65 = IbbotsonChartKt.YAxisLabels$lambda$65(Modifier.this, ibbotsonChartData, function23, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return YAxisLabels$lambda$65;
                    }
                });
                return;
            }
            return;
        }
        function22 = function2;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String YAxisLabels$lambda$62$lambda$61(double d, String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        String format = String.format("%0.0f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return currency + format;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void XAxisLabels(Modifier modifier, final IbbotsonChartData ibbotsonChartData, Function1<? super Date, String> function1, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function1<? super Date, String> function12;
        final Modifier.Companion companion;
        final Function1<? super Date, String> function13;
        ScopeUpdateScope endRestartGroup;
        Function1<? super Date, String> function14;
        Composer startRestartGroup = composer.startRestartGroup(1260290617);
        ComposerKt.sourceInformation(startRestartGroup, "C(XAxisLabels)N(modifier,data,xAxisDateFormatter)494@18508L60:IbbotsonChart.kt#9vfvqh");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(ibbotsonChartData) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            function12 = function1;
            i3 |= startRestartGroup.changedInstance(function12) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                companion = modifier2;
                function13 = function12;
            } else {
                companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (i5 != 0) {
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -41490283, "CC(remember):IbbotsonChart.kt#9igjgp");
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                String XAxisLabels$lambda$67$lambda$66;
                                XAxisLabels$lambda$67$lambda$66 = IbbotsonChartKt.XAxisLabels$lambda$67$lambda$66((Date) obj);
                                return XAxisLabels$lambda$67$lambda$66;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    function14 = (Function1) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                } else {
                    function14 = function12;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1260290617, i3, -1, "com.moneyfarm.ds.composables.charts.XAxisLabels (IbbotsonChart.kt:494)");
                }
                if (ibbotsonChartData.getXLabels().isEmpty()) {
                    startRestartGroup.startReplaceGroup(-1304561559);
                } else {
                    startRestartGroup.startReplaceGroup(-1286079762);
                    ComposerKt.sourceInformation(startRestartGroup, "496@18617L715");
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor);
                    } else {
                        startRestartGroup.useNode();
                    }
                    Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                    Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                    }
                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 483686487, "C498@18696L6,497@18648L128,501@18789L533:IbbotsonChart.kt#9vfvqh");
                    int i6 = 6;
                    DividerKt.m2371DivideroMI9zvI(null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12585getLight0d7_KjU(), Dp.m8848constructorimpl(1), 0.0f, startRestartGroup, 384, 9);
                    Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 0.0f, 13, null);
                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), startRestartGroup, 6);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m1225paddingqDBjuR0$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor2);
                    } else {
                        startRestartGroup.useNode();
                    }
                    Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
                    Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                        m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                        m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                    }
                    Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1020566444, "C:IbbotsonChart.kt#9vfvqh");
                    startRestartGroup.startReplaceGroup(1352552226);
                    ComposerKt.sourceInformation(startRestartGroup, "*510@19180L10,511@19245L6,508@19070L220");
                    Iterator<T> it = ibbotsonChartData.getXLabels().iterator();
                    while (it.hasNext()) {
                        Composer composer2 = startRestartGroup;
                        TextKt.m2626Text4IGK_g(function14.invoke((Date) it.next()), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, i6).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, i6).getBody2(), composer2, 0, 0, 65530);
                        i6 = i6;
                        startRestartGroup = composer2;
                    }
                    startRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                }
                startRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function13 = function14;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit XAxisLabels$lambda$71;
                        XAxisLabels$lambda$71 = IbbotsonChartKt.XAxisLabels$lambda$71(Modifier.this, ibbotsonChartData, function13, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return XAxisLabels$lambda$71;
                    }
                });
                return;
            }
            return;
        }
        function12 = function1;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String XAxisLabels$lambda$67$lambda$66(Date it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new SimpleDateFormat("yyyy", Locale.getDefault()).format(it);
    }

    private static final void PreviewTooltipValue(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1417388109);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewTooltipValue)522@19412L146:IbbotsonChart.kt#9vfvqh");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1417388109, i, -1, "com.moneyfarm.ds.composables.charts.PreviewTooltipValue (IbbotsonChart.kt:521)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$IbbotsonChartKt.INSTANCE.m12251getLambda$1268149065$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewTooltipValue$lambda$72;
                    PreviewTooltipValue$lambda$72 = IbbotsonChartKt.PreviewTooltipValue$lambda$72(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewTooltipValue$lambda$72;
                }
            });
        }
    }

    private static final void PreviewChartTooltip(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-503315638);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewChartTooltip)534@19663L726:IbbotsonChart.kt#9vfvqh");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-503315638, i, -1, "com.moneyfarm.ds.composables.charts.PreviewChartTooltip (IbbotsonChart.kt:533)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$IbbotsonChartKt.INSTANCE.m12252getLambda$354076594$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewChartTooltip$lambda$73;
                    PreviewChartTooltip$lambda$73 = IbbotsonChartKt.PreviewChartTooltip$lambda$73(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewChartTooltip$lambda$73;
                }
            });
        }
    }

    private static final void PreviewExpectedPerformanceChart(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(594547179);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewExpectedPerformanceChart)558@20475L574:IbbotsonChart.kt#9vfvqh");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(594547179, i, -1, "com.moneyfarm.ds.composables.charts.PreviewExpectedPerformanceChart (IbbotsonChart.kt:557)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$IbbotsonChartKt.INSTANCE.m12253getLambda$684072721$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewExpectedPerformanceChart$lambda$74;
                    PreviewExpectedPerformanceChart$lambda$74 = IbbotsonChartKt.PreviewExpectedPerformanceChart$lambda$74(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewExpectedPerformanceChart$lambda$74;
                }
            });
        }
    }

    public static final IbbotsonChartData getMockedExpectedPerformanceData() {
        return mockedExpectedPerformanceData;
    }
}
