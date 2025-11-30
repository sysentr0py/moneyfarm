package com.moneyfarm.sections.instrument.composable;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.moneyfarm.core.utils.ChartUtils;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.SegmentedControlKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.Variant;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.instrument.extensions.TimeFrameExtKt;
import com.moneyfarm.ui.charts.performanceChart.ChartEntry;
import com.moneyfarm.ui.charts.performanceChart.PerformanceChartKt;
import com.moneyfarm.ui.common.PerformanceLinearChartView;
import com.moneyfarm.ui.compose.SimpleCardWithHeaderKt;
import com.moneyfarm.ui.models.TimeFrame;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.rrweb.RRWebVideoEvent;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Marker;

/* compiled from: PerformanceLinearChart.kt */
@Metadata(d1 = {"\u0000x\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a¾\u0001\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00010\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001dH\u0007¢\u0006\u0002\u0010\u001e\u001a/\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010%\u001a%\u0010&\u001a\u00020\u00012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00110\u000f2\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010(\u001a\u0017\u0010)\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010*\u001a\u0017\u0010+\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010*\u001a\r\u0010,\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010-\u001a\r\u0010.\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010-\u001a\r\u0010/\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010-¨\u00060²\u0006\f\u00101\u001a\u0004\u0018\u00010\rX\u008a\u0084\u0002²\u0006\f\u0010$\u001a\u0004\u0018\u00010\u000bX\u008a\u0084\u0002²\u0006\n\u00102\u001a\u000203X\u008a\u0084\u0002²\u0006\n\u00104\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u00105\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u00106\u001a\u00020!X\u008a\u0084\u0002²\u0006\u0016\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r080\u000fX\u008a\u0084\u0002²\u0006\n\u00109\u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010:\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010;\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010<\u001a\u00020\u0011X\u008a\u0084\u0002"}, d2 = {"PerformanceLinearChartView", "", "modifier", "Landroidx/compose/ui/Modifier;", "onPerformanceLinearChartListener", "Lcom/moneyfarm/ui/common/PerformanceLinearChartView$OnPerformanceLinearChartListener;", "limitChartPrice", "", "timeFrameSelected", "Lcom/moneyfarm/ui/models/TimeFrame;", "previousPrice", "Ljava/math/BigDecimal;", "marketPrice", "Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;", "points", "", "legendPoints", "", "timeFrameOptions", "infoIconIsVisible", "", "animateLine", "marketIsOpen", "onTimeFrameChange", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "timeFrame", "onInfoIconClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ui/common/PerformanceLinearChartView$OnPerformanceLinearChartListener;Ljava/lang/Float;Lcom/moneyfarm/ui/models/TimeFrame;Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "setPerformanceAndPrice", "Lkotlin/Triple;", "Landroidx/compose/ui/graphics/Color;", "performance", "", "priceFormatted", "(DLjava/lang/String;Landroidx/compose/runtime/Composer;I)Lkotlin/Triple;", "ChartXAxisLegend", "list", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ChartEmptyState", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "SkeletonPerformanceChartView", "PreviewSkeletonPerformanceChartView", "(Landroidx/compose/runtime/Composer;I)V", "PreviewPerformanceLinearChartView", "PreviewChartEmptyState", "app_playStoreRelease", "startValue", "percentageIncrease", "", "priceHeadingFormatted", "alphaRow", "descriptionColor", "mappedValues", "Lcom/moneyfarm/ui/charts/performanceChart/ChartEntry;", "lineColor", RRWebVideoEvent.JsonKeys.LEFT, "right", "center"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PerformanceLinearChartKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChartEmptyState$lambda$41(Modifier modifier, int i, int i2, Composer composer, int i3) {
        ChartEmptyState(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChartXAxisLegend$lambda$32(List list, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ChartXAxisLegend(list, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChartXAxisLegend$lambda$40(List list, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ChartXAxisLegend(list, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PerformanceLinearChartView$lambda$31(Modifier modifier, PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener, Float f, TimeFrame timeFrame, BigDecimal bigDecimal, HistoryMarketPriceEntity historyMarketPriceEntity, List list, List list2, List list3, boolean z, boolean z2, boolean z3, Function1 function1, Function0 function0, int i, int i2, int i3, Composer composer, int i4) {
        PerformanceLinearChartView(modifier, onPerformanceLinearChartListener, f, timeFrame, bigDecimal, historyMarketPriceEntity, list, list2, list3, z, z2, z3, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewChartEmptyState$lambda$45(int i, Composer composer, int i2) {
        PreviewChartEmptyState(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewPerformanceLinearChartView$lambda$44(int i, Composer composer, int i2) {
        PreviewPerformanceLinearChartView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewSkeletonPerformanceChartView$lambda$43(int i, Composer composer, int i2) {
        PreviewSkeletonPerformanceChartView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkeletonPerformanceChartView$lambda$42(Modifier modifier, int i, int i2, Composer composer, int i3) {
        SkeletonPerformanceChartView(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0193  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PerformanceLinearChartView(Modifier modifier, PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener, Float f, final TimeFrame timeFrameSelected, final BigDecimal bigDecimal, final HistoryMarketPriceEntity historyMarketPriceEntity, final List<HistoryMarketPriceEntity> points, final List<String> legendPoints, final List<? extends TimeFrame> timeFrameOptions, final boolean z, final boolean z2, final boolean z3, final Function1<? super TimeFrame, Unit> onTimeFrameChange, final Function0<Unit> onInfoIconClick, Composer composer, final int i, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        final PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener2;
        int i5;
        int i6;
        final Float f2;
        final PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener3;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(timeFrameSelected, "timeFrameSelected");
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(legendPoints, "legendPoints");
        Intrinsics.checkNotNullParameter(timeFrameOptions, "timeFrameOptions");
        Intrinsics.checkNotNullParameter(onTimeFrameChange, "onTimeFrameChange");
        Intrinsics.checkNotNullParameter(onInfoIconClick, "onInfoIconClick");
        Composer startRestartGroup = composer.startRestartGroup(1203780717);
        ComposerKt.sourceInformation(startRestartGroup, "C(PerformanceLinearChartView)N(modifier,onPerformanceLinearChartListener,limitChartPrice,timeFrameSelected,previousPrice,marketPrice,points,legendPoints,timeFrameOptions,infoIconIsVisible,animateLine,marketIsOpen,onTimeFrameChange,onInfoIconClick)76@3313L60,78@3401L641,95@4074L800,119@4909L163,128@5159L6037,125@5078L6118:PerformanceLinearChart.kt#rko8ef");
        int i7 = i3 & 1;
        if (i7 != 0) {
            i4 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i4 = i | (startRestartGroup.changed(modifier2) ? 4 : 2);
        } else {
            modifier2 = modifier;
            i4 = i;
        }
        int i8 = i3 & 2;
        if (i8 != 0) {
            i4 |= 48;
            onPerformanceLinearChartListener2 = onPerformanceLinearChartListener;
        } else {
            onPerformanceLinearChartListener2 = onPerformanceLinearChartListener;
            if ((i & 48) == 0) {
                i4 |= startRestartGroup.changed(onPerformanceLinearChartListener2) ? 32 : 16;
            }
        }
        int i9 = i4;
        int i10 = i3 & 4;
        if (i10 != 0) {
            i9 |= 384;
        } else if ((i & 384) == 0) {
            i9 |= startRestartGroup.changed(f) ? 256 : 128;
            if ((i & 3072) == 0) {
                i9 |= (i & 4096) == 0 ? startRestartGroup.changed(timeFrameSelected) : startRestartGroup.changedInstance(timeFrameSelected) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i9 |= startRestartGroup.changedInstance(bigDecimal) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i9 |= startRestartGroup.changedInstance(historyMarketPriceEntity) ? 131072 : 65536;
            }
            if ((1572864 & i) == 0) {
                i9 |= startRestartGroup.changedInstance(points) ? 1048576 : 524288;
            }
            if ((12582912 & i) == 0) {
                i9 |= startRestartGroup.changedInstance(legendPoints) ? 8388608 : 4194304;
            }
            if ((100663296 & i) == 0) {
                i9 |= startRestartGroup.changedInstance(timeFrameOptions) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            }
            if ((805306368 & i) == 0) {
                i9 |= startRestartGroup.changed(z) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
            }
            if ((i2 & 6) != 0) {
                i5 = i2 | (startRestartGroup.changed(z2) ? 4 : 2);
            } else {
                i5 = i2;
            }
            if ((i2 & 48) == 0) {
                i5 |= startRestartGroup.changed(z3) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                i5 |= startRestartGroup.changedInstance(onTimeFrameChange) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                i5 |= startRestartGroup.changedInstance(onInfoIconClick) ? 2048 : 1024;
            }
            i6 = i5;
            boolean z4 = false;
            if (startRestartGroup.shouldExecute((i9 & 306783379) == 306783378 || (i6 & 1171) != 1170, i9 & 1)) {
                startRestartGroup.skipToGroupEnd();
                f2 = f;
                onPerformanceLinearChartListener3 = onPerformanceLinearChartListener2;
                modifier3 = modifier2;
            } else {
                Modifier modifier4 = i7 != 0 ? Modifier.INSTANCE : modifier2;
                if (i8 != 0) {
                    onPerformanceLinearChartListener2 = null;
                }
                final Float f3 = i10 != 0 ? null : f;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1203780717, i9, i6, "com.moneyfarm.sections.instrument.composable.PerformanceLinearChartView (PerformanceLinearChart.kt:75)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1487087113, "CC(remember):PerformanceLinearChart.kt#9igjgp");
                boolean changed = startRestartGroup.changed(points);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            HistoryMarketPriceEntity PerformanceLinearChartView$lambda$1$lambda$0;
                            PerformanceLinearChartView$lambda$1$lambda$0 = PerformanceLinearChartKt.PerformanceLinearChartView$lambda$1$lambda$0(points);
                            return PerformanceLinearChartView$lambda$1$lambda$0;
                        }
                    });
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                final State state = (State) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1487090510, "CC(remember):PerformanceLinearChart.kt#9igjgp");
                int i11 = i9 & 7168;
                boolean changed2 = (i11 == 2048 || ((i9 & 4096) != 0 && startRestartGroup.changed(timeFrameSelected))) | startRestartGroup.changed(historyMarketPriceEntity);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            BigDecimal PerformanceLinearChartView$lambda$5$lambda$4;
                            PerformanceLinearChartView$lambda$5$lambda$4 = PerformanceLinearChartKt.PerformanceLinearChartView$lambda$5$lambda$4(TimeFrame.this, bigDecimal, state, historyMarketPriceEntity);
                            return PerformanceLinearChartView$lambda$5$lambda$4;
                        }
                    });
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                final State state2 = (State) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1487112205, "CC(remember):PerformanceLinearChart.kt#9igjgp");
                if (i11 == 2048 || ((i9 & 4096) != 0 && startRestartGroup.changed(timeFrameSelected))) {
                    z4 = true;
                }
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (z4 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Object PerformanceLinearChartView$lambda$9$lambda$8;
                            PerformanceLinearChartView$lambda$9$lambda$8 = PerformanceLinearChartKt.PerformanceLinearChartView$lambda$9$lambda$8(TimeFrame.this, bigDecimal, state, state2);
                            return PerformanceLinearChartView$lambda$9$lambda$8;
                        }
                    });
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                final State state3 = (State) rememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                BigDecimal PerformanceLinearChartView$lambda$6 = PerformanceLinearChartView$lambda$6(state2);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1487138288, "CC(remember):PerformanceLinearChart.kt#9igjgp");
                boolean changed3 = startRestartGroup.changed(PerformanceLinearChartView$lambda$6);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changed3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            String PerformanceLinearChartView$lambda$12$lambda$11;
                            PerformanceLinearChartView$lambda$12$lambda$11 = PerformanceLinearChartKt.PerformanceLinearChartView$lambda$12$lambda$11(PerformanceLinearChartView.OnPerformanceLinearChartListener.this, state2);
                            return PerformanceLinearChartView$lambda$12$lambda$11;
                        }
                    });
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                final State state4 = (State) rememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener4 = onPerformanceLinearChartListener2;
                startRestartGroup = startRestartGroup;
                Modifier modifier5 = modifier4;
                SimpleCardWithHeaderKt.SimpleCardSection(modifier5, null, ComposableLambdaKt.rememberComposableLambda(-1790723593, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PerformanceLinearChartView$lambda$30;
                        PerformanceLinearChartView$lambda$30 = PerformanceLinearChartKt.PerformanceLinearChartView$lambda$30(z3, points, timeFrameSelected, z2, f3, onPerformanceLinearChartListener4, legendPoints, timeFrameOptions, historyMarketPriceEntity, z, onInfoIconClick, state3, state4, state2, onTimeFrameChange, (Composer) obj, ((Integer) obj2).intValue());
                        return PerformanceLinearChartView$lambda$30;
                    }
                }, startRestartGroup, 54), startRestartGroup, (i9 & 14) | 432, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                onPerformanceLinearChartListener3 = onPerformanceLinearChartListener4;
                f2 = f3;
                modifier3 = modifier5;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PerformanceLinearChartView$lambda$31;
                        PerformanceLinearChartView$lambda$31 = PerformanceLinearChartKt.PerformanceLinearChartView$lambda$31(Modifier.this, onPerformanceLinearChartListener3, f2, timeFrameSelected, bigDecimal, historyMarketPriceEntity, points, legendPoints, timeFrameOptions, z, z2, z3, onTimeFrameChange, onInfoIconClick, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return PerformanceLinearChartView$lambda$31;
                    }
                });
                return;
            }
            return;
        }
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if ((12582912 & i) == 0) {
        }
        if ((100663296 & i) == 0) {
        }
        if ((805306368 & i) == 0) {
        }
        if ((i2 & 6) != 0) {
        }
        if ((i2 & 48) == 0) {
        }
        if ((i2 & 384) == 0) {
        }
        if ((i2 & 3072) == 0) {
        }
        i6 = i5;
        boolean z42 = false;
        if (startRestartGroup.shouldExecute((i9 & 306783379) == 306783378 || (i6 & 1171) != 1170, i9 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HistoryMarketPriceEntity PerformanceLinearChartView$lambda$1$lambda$0(List list) {
        return (HistoryMarketPriceEntity) CollectionsKt.firstOrNull(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BigDecimal PerformanceLinearChartView$lambda$5$lambda$4(TimeFrame timeFrame, BigDecimal bigDecimal, State state, HistoryMarketPriceEntity historyMarketPriceEntity) {
        BigDecimal price;
        if (timeFrame != TimeFrame.Preset.ONE_DAY) {
            if (timeFrame != TimeFrame.Preset.ONE_WEEK && timeFrame != TimeFrame.Preset.ONE_MONTH && timeFrame != TimeFrame.Preset.THREE_MONTHS && timeFrame != TimeFrame.Preset.SIX_MONTHS && timeFrame != TimeFrame.Preset.ONE_YEAR && timeFrame != TimeFrame.Preset.ALL && timeFrame != TimeFrame.Preset.YTD && !(timeFrame instanceof TimeFrame.Custom)) {
                throw new NoWhenBranchMatchedException();
            }
            HistoryMarketPriceEntity PerformanceLinearChartView$lambda$2 = PerformanceLinearChartView$lambda$2(state);
            bigDecimal = PerformanceLinearChartView$lambda$2 != null ? PerformanceLinearChartView$lambda$2.getPrice() : null;
        }
        if (bigDecimal == null || historyMarketPriceEntity == null || (price = historyMarketPriceEntity.getPrice()) == null) {
            return null;
        }
        return price.subtract(bigDecimal);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object PerformanceLinearChartView$lambda$9$lambda$8(TimeFrame timeFrame, BigDecimal bigDecimal, State state, State state2) {
        BigDecimal abs;
        Object obj = null;
        if (timeFrame != TimeFrame.Preset.ONE_DAY) {
            if (timeFrame != TimeFrame.Preset.ONE_WEEK && timeFrame != TimeFrame.Preset.ONE_MONTH && timeFrame != TimeFrame.Preset.THREE_MONTHS && timeFrame != TimeFrame.Preset.SIX_MONTHS && timeFrame != TimeFrame.Preset.ONE_YEAR && timeFrame != TimeFrame.Preset.ALL && timeFrame != TimeFrame.Preset.YTD && !(timeFrame instanceof TimeFrame.Custom)) {
                throw new NoWhenBranchMatchedException();
            }
            HistoryMarketPriceEntity PerformanceLinearChartView$lambda$2 = PerformanceLinearChartView$lambda$2(state);
            bigDecimal = PerformanceLinearChartView$lambda$2 != null ? PerformanceLinearChartView$lambda$2.getPrice() : null;
        }
        if (bigDecimal != null && (abs = bigDecimal.abs()) != null) {
            if (abs.doubleValue() == 0.0d) {
                obj = 0;
            } else {
                BigDecimal PerformanceLinearChartView$lambda$6 = PerformanceLinearChartView$lambda$6(state2);
                if (PerformanceLinearChartView$lambda$6 != null) {
                    obj = PerformanceLinearChartView$lambda$6.divide(abs, MathContext.DECIMAL128);
                }
            }
            if (obj != null) {
                return obj;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PerformanceLinearChartView$lambda$12$lambda$11(PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener, State state) {
        String formatHeadingPriceValue = onPerformanceLinearChartListener != null ? onPerformanceLinearChartListener.formatHeadingPriceValue(PerformanceLinearChartView$lambda$6(state)) : null;
        return formatHeadingPriceValue == null ? "" : formatHeadingPriceValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PerformanceLinearChartView$lambda$30(boolean z, final List list, final TimeFrame timeFrame, boolean z2, Float f, PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener, List list2, final List list3, HistoryMarketPriceEntity historyMarketPriceEntity, boolean z3, Function0 function0, State state, State state2, final State state3, final Function1 function1, Composer composer, int i) {
        String str;
        boolean z4;
        boolean z5;
        float f2;
        Object obj;
        int i2;
        List<ChartEntry<HistoryMarketPriceEntity>> list4;
        boolean z6;
        ComposerKt.sourceInformation(composer, "C129@5169L6021:PerformanceLinearChart.kt#rko8ef");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1790723593, i, -1, "com.moneyfarm.sections.instrument.composable.PerformanceLinearChartView.<anonymous> (PerformanceLinearChart.kt:129)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 460462729, "C130@5215L1270,163@6544L76,164@6649L172,170@6835L1185,255@10566L79,257@10709L471,257@10659L521:PerformanceLinearChart.kt#rko8ef");
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null), 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1532345060, "C145@5837L10,146@5895L6,140@5585L353:PerformanceLinearChart.kt#rko8ef");
            Modifier.Companion companion = Modifier.INSTANCE;
            if (onPerformanceLinearChartListener != null) {
                str = onPerformanceLinearChartListener.formatHeadingPriceValue(historyMarketPriceEntity != null ? historyMarketPriceEntity.getPrice() : null);
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) companion, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH3(), composer, 48, 0, 65528);
            Composer composer2 = composer;
            if (z3) {
                composer2.startReplaceGroup(-1531966427);
                ComposerKt.sourceInformation(composer2, "157@6408L6,150@6001L452");
                UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("information-circle"), "", ClickableKt.m687clickableoSLSa3U$default(SizeKt.m1273size3ABfNKs(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null), Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), false, null, null, null, function0, 15, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), false, 0, composer2, HugeIcons.$stable | 48, 48);
                composer2 = composer2;
            } else {
                composer2.startReplaceGroup(-1537913839);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Triple<String, Color, Color> performanceAndPrice = setPerformanceAndPrice(((Number) state.getValue()).doubleValue(), PerformanceLinearChartView$lambda$13(state2), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, 1816009049, "CC(remember):PerformanceLinearChart.kt#9igjgp");
            Object rememberedValue = composer2.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float PerformanceLinearChartView$lambda$30$lambda$29$lambda$16$lambda$15;
                        PerformanceLinearChartView$lambda$30$lambda$29$lambda$16$lambda$15 = PerformanceLinearChartKt.PerformanceLinearChartView$lambda$30$lambda$29$lambda$16$lambda$15(State.this);
                        return Float.valueOf(PerformanceLinearChartView$lambda$30$lambda$29$lambda$16$lambda$15);
                    }
                });
                composer2.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier alpha = AlphaKt.alpha(SizeKt.fillMaxWidth$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 10, null), 0.0f, 1, null), PerformanceLinearChartView$lambda$30$lambda$29$lambda$17((State) rememberedValue));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically2, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, alpha);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor3);
            } else {
                composer2.useNode();
            }
            Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer2);
            Updater.m5404setimpl(m5397constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1541349979, "C178@7230L50,181@7403L10,179@7297L236,188@7632L10,189@7693L6,186@7551L183,193@7904L10,194@7965L6,191@7751L255:PerformanceLinearChart.kt#rko8ef");
            Composer composer3 = composer2;
            TextKt.m2626Text4IGK_g(performanceAndPrice.getFirst(), (Modifier) null, PerformanceLinearChartView$lambda$30$lambda$29$lambda$19$lambda$18(SingleValueAnimationKt.m505animateColorAsStateeuL9pac(performanceAndPrice.getSecond().m6114unboximpl(), null, null, null, composer3, 0, 14)), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8709getStarte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer3, MoneyfarmTheme.$stable).getLabel2(), composer3, 0, 0, 65018);
            TextKt.m2626Text4IGK_g("•", (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer3, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer3, MoneyfarmTheme.$stable).getBody2(), composer, 6, 0, 65530);
            String lowerCase = MfS.INSTANCE.m12700smithersCeaDx_A(TimeFrameExtKt.performanceLabel(timeFrame, !z), new MfSParam[0]).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            TextKt.m2626Text4IGK_g(lowerCase, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65530);
            Composer composer4 = composer;
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            if (!z) {
                composer4.startReplaceGroup(463127953);
                ComposerKt.sourceInformation(composer4, "199@8071L1092");
                Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null), 0.0f, 1, null);
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(m1080spacedBy0680j_42, centerVertically3, composer4, 48);
                ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer4.getCurrentCompositionLocalMap();
                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer4, fillMaxWidth$default3);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    composer4.createNode(constructor4);
                } else {
                    composer4.useNode();
                }
                Composer m5397constructorimpl4 = Updater.m5397constructorimpl(composer4);
                Updater.m5404setimpl(m5397constructorimpl4, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl4.getInserting() || !Intrinsics.areEqual(m5397constructorimpl4.rememberedValue(), Integer.valueOf(hashCode4))) {
                    m5397constructorimpl4.updateRememberedValue(Integer.valueOf(hashCode4));
                    m5397constructorimpl4.apply(Integer.valueOf(hashCode4), setCompositeKeyHash4);
                }
                Updater.m5404setimpl(m5397constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, 1537214293, "C214@8803L6,210@8567L291,218@9035L10,219@9100L6,216@8879L266:PerformanceLinearChart.kt#rko8ef");
                UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("moon-02"), "", SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer4, MoneyfarmTheme.$stable).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, composer4, HugeIcons.$stable | 48, 48);
                z4 = false;
                TextKt.m2626Text4IGK_g(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14978getPortfolioAssetsInstrumentAlertMarketCloseJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer4, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer4, MoneyfarmTheme.$stable).getBody2(), composer4, 0, 0, 65530);
                composer4 = composer4;
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
            } else {
                z4 = false;
                composer4.startReplaceGroup(455103541);
            }
            composer4.endReplaceGroup();
            if (list.size() > 2) {
                composer4.startReplaceGroup(464276844);
                ComposerKt.sourceInformation(composer4, "225@9250L178,230@9462L49,238@9864L6,231@9528L767");
                ComposerKt.sourceInformationMarkerStart(composer4, 1816092287, "CC(remember):PerformanceLinearChart.kt#9igjgp");
                boolean changed = composer4.changed(list);
                Object rememberedValue2 = composer4.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            List PerformanceLinearChartView$lambda$30$lambda$29$lambda$22$lambda$21;
                            PerformanceLinearChartView$lambda$30$lambda$29$lambda$22$lambda$21 = PerformanceLinearChartKt.PerformanceLinearChartView$lambda$30$lambda$29$lambda$22$lambda$21(list);
                            return PerformanceLinearChartView$lambda$30$lambda$29$lambda$22$lambda$21;
                        }
                    });
                    composer4.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                Composer composer5 = composer4;
                State<Color> m505animateColorAsStateeuL9pac = SingleValueAnimationKt.m505animateColorAsStateeuL9pac(performanceAndPrice.getThird().m6114unboximpl(), null, null, null, composer5, 0, 14);
                composer4 = composer5;
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.m1259height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8848constructorimpl(216)), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null);
                List<ChartEntry<HistoryMarketPriceEntity>> PerformanceLinearChartView$lambda$30$lambda$29$lambda$23 = PerformanceLinearChartView$lambda$30$lambda$29$lambda$23((State) rememberedValue2);
                long PerformanceLinearChartView$lambda$30$lambda$29$lambda$24 = PerformanceLinearChartView$lambda$30$lambda$29$lambda$24(m505animateColorAsStateeuL9pac);
                long m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer4, MoneyfarmTheme.$stable).getSpace().getSurface().m12638getRegular0d7_KjU();
                if (z || timeFrame != TimeFrame.Preset.ONE_DAY) {
                    list4 = PerformanceLinearChartView$lambda$30$lambda$29$lambda$23;
                    z6 = true;
                } else {
                    list4 = PerformanceLinearChartView$lambda$30$lambda$29$lambda$23;
                    z6 = z4;
                }
                PerformanceChartKt.m21260PerformanceChartx_PqTlM(m1225paddingqDBjuR0$default, z2, z, z6, f, null, list4, timeFrame, PerformanceLinearChartView$lambda$30$lambda$29$lambda$24, m12638getRegular0d7_KjU, onPerformanceLinearChartListener, composer4, 0, 0, 32);
                composer4.endReplaceGroup();
                z5 = true;
                f2 = 0.0f;
                obj = null;
                i2 = 0;
            } else {
                composer4.startReplaceGroup(465344360);
                ComposerKt.sourceInformation(composer4, "247@10333L205");
                z5 = true;
                f2 = 0.0f;
                obj = null;
                i2 = 0;
                ChartEmptyState(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.m1259height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8848constructorimpl(244)), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null), composer4, 0, 0);
                composer4.endReplaceGroup();
            }
            ChartXAxisLegend(list2, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), f2, 2, obj), composer4, i2, i2);
            AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, list3.isEmpty() ^ z5, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1705940539, z5, new Function3() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    Unit PerformanceLinearChartView$lambda$30$lambda$29$lambda$28;
                    PerformanceLinearChartView$lambda$30$lambda$29$lambda$28 = PerformanceLinearChartKt.PerformanceLinearChartView$lambda$30$lambda$29$lambda$28(list3, timeFrame, function1, (AnimatedVisibilityScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return PerformanceLinearChartView$lambda$30$lambda$29$lambda$28;
                }
            }, composer4, 54), composer4, 1572870, 30);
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
    public static final float PerformanceLinearChartView$lambda$30$lambda$29$lambda$16$lambda$15(State state) {
        return (PerformanceLinearChartView$lambda$6(state) == null || Intrinsics.areEqual(PerformanceLinearChartView$lambda$6(state), BigDecimal.ZERO)) ? 0.5f : 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List PerformanceLinearChartView$lambda$30$lambda$29$lambda$22$lambda$21(List list) {
        return ChartUtils.INSTANCE.mapHistoryMarketPriceSeriesToChartEntry(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PerformanceLinearChartView$lambda$30$lambda$29$lambda$28(final List list, TimeFrame timeFrame, final Function1 function1, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C263@11061L87,258@10727L439:PerformanceLinearChart.kt#rko8ef");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1705940539, i, -1, "com.moneyfarm.sections.instrument.composable.PerformanceLinearChartView.<anonymous>.<anonymous>.<anonymous> (PerformanceLinearChart.kt:258)");
        }
        Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
        Variant.Secondary secondary = Variant.Secondary.INSTANCE;
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((TimeFrame) it.next()).getLabel());
        }
        ArrayList arrayList2 = arrayList;
        Iterator it2 = list.iterator();
        int i3 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i2 = -1;
                break;
            }
            if (timeFrame.equals(it2.next())) {
                i2 = i3;
                break;
            }
            i3++;
        }
        Variant.Secondary secondary2 = secondary;
        ComposerKt.sourceInformationMarkerStart(composer, 1268660444, "CC(remember):PerformanceLinearChart.kt#9igjgp");
        boolean changed = composer.changed(function1) | composer.changedInstance(list);
        Object rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit PerformanceLinearChartView$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26;
                    PerformanceLinearChartView$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26 = PerformanceLinearChartKt.PerformanceLinearChartView$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26(Function1.this, list, ((Integer) obj).intValue());
                    return PerformanceLinearChartView$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        SegmentedControlKt.SegmentedControl(secondary2, arrayList2, m1221padding3ABfNKs, i2, (Function1) rememberedValue, composer, Variant.Secondary.$stable, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PerformanceLinearChartView$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26(Function1 function1, List list, int i) {
        function1.invoke(list.get(i));
        return Unit.INSTANCE;
    }

    public static final Triple<String, Color, Color> setPerformanceAndPrice(double d, String priceFormatted, Composer composer, int i) {
        Triple triple;
        String str;
        long m12664getPositive0d7_KjU;
        Intrinsics.checkNotNullParameter(priceFormatted, "priceFormatted");
        ComposerKt.sourceInformationMarkerStart(composer, 1893460056, "C(setPerformanceAndPrice)N(performance,priceFormatted)277@11473L6:PerformanceLinearChart.kt#rko8ef");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1893460056, i, -1, "com.moneyfarm.sections.instrument.composable.setPerformanceAndPrice (PerformanceLinearChart.kt:276)");
        }
        Pair pair = new Pair(MfStringUtils.INSTANCE.formatPerformance(d), Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU()));
        if (d == 0.0d) {
            composer.startReplaceGroup(-2031609696);
            ComposerKt.sourceInformation(composer, "280@11630L6");
            triple = new Triple("", StringsKt.replace$default((String) pair.getFirst(), Marker.ANY_NON_NULL_MARKER, "", false, 4, (Object) null), Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12664getPositive0d7_KjU()));
            composer.endReplaceGroup();
        } else if (d > 0.0d) {
            composer.startReplaceGroup(-2031475745);
            ComposerKt.sourceInformation(composer, "284@11766L6");
            triple = new Triple("↑", StringsKt.replace$default((String) pair.getFirst(), Marker.ANY_NON_NULL_MARKER, "", false, 4, (Object) null), Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12664getPositive0d7_KjU()));
            composer.endReplaceGroup();
        } else if (d < 0.0d) {
            composer.startReplaceGroup(-2031340833);
            ComposerKt.sourceInformation(composer, "288@11902L6");
            triple = new Triple("↓", StringsKt.replace$default((String) pair.getFirst(), InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, "", false, 4, (Object) null), Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12663getNegative0d7_KjU()));
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-2031216833);
            ComposerKt.sourceInformation(composer, "292@12027L6");
            triple = new Triple("↑", StringsKt.replace$default((String) pair.getFirst(), Marker.ANY_NON_NULL_MARKER, "", false, 4, (Object) null), Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12664getPositive0d7_KjU()));
            composer.endReplaceGroup();
        }
        Triple triple2 = triple;
        if (StringsKt.isBlank((CharSequence) triple2.getFirst())) {
            str = StringsKt.replace$default(priceFormatted, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, "", false, 4, (Object) null) + " (" + triple2.getSecond() + ")";
        } else {
            str = triple2.getFirst() + StringUtils.SPACE + StringsKt.replace$default(priceFormatted, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, "", false, 4, (Object) null) + " (" + triple2.getSecond() + ")";
        }
        if (d == 0.0d) {
            composer.startReplaceGroup(-1450981859);
            ComposerKt.sourceInformation(composer, "302@12398L6");
            m12664getPositive0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU();
            composer.endReplaceGroup();
        } else if (d > 0.0d) {
            composer.startReplaceGroup(-1450979744);
            ComposerKt.sourceInformation(composer, "303@12464L6");
            m12664getPositive0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12664getPositive0d7_KjU();
            composer.endReplaceGroup();
        } else if (d < 0.0d) {
            composer.startReplaceGroup(-1450977536);
            ComposerKt.sourceInformation(composer, "304@12533L6");
            m12664getPositive0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12663getNegative0d7_KjU();
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-1450975680);
            ComposerKt.sourceInformation(composer, "305@12591L6");
            m12664getPositive0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12664getPositive0d7_KjU();
            composer.endReplaceGroup();
        }
        Triple<String, Color, Color> triple3 = new Triple<>(str, Color.m6094boximpl(m12664getPositive0d7_KjU), triple2.getThird());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return triple3;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void ChartXAxisLegend(final List<String> list, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Composer composer2;
        ScopeUpdateScope endRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer startRestartGroup = composer.startRestartGroup(-45706563);
        ComposerKt.sourceInformation(startRestartGroup, "C(ChartXAxisLegend)N(list,modifier)314@12842L64,315@12924L63,316@13006L54,317@13065L868:PerformanceLinearChart.kt#rko8ef");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
            } else {
                final Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-45706563, i3, -1, "com.moneyfarm.sections.instrument.composable.ChartXAxisLegend (PerformanceLinearChart.kt:312)");
                }
                if (list.size() >= 3) {
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -974329539, "CC(remember):PerformanceLinearChart.kt#9igjgp");
                    boolean changed = startRestartGroup.changed(list);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(CollectionsKt.firstOrNull((List) list)), null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    MutableState mutableState = (MutableState) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -974326916, "CC(remember):PerformanceLinearChart.kt#9igjgp");
                    boolean changed2 = startRestartGroup.changed(list);
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(CollectionsKt.lastOrNull((List) list)), null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    MutableState mutableState2 = (MutableState) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -974324301, "CC(remember):PerformanceLinearChart.kt#9igjgp");
                    boolean changed3 = startRestartGroup.changed(list);
                    Object rememberedValue3 = startRestartGroup.rememberedValue();
                    if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(list.get(list.size() / 2), null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    MutableState mutableState3 = (MutableState) rememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m8848constructorimpl(4), 0.0f, Dp.m8848constructorimpl(8), 5, null);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1225paddingqDBjuR0$default);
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
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 706620481, "C326@13341L10,327@13394L6,322@13190L239,333@13592L10,334@13645L6,329@13438L242,340@13839L10,341@13892L6,336@13689L238:PerformanceLinearChart.kt#rko8ef");
                    String ChartXAxisLegend$lambda$34 = ChartXAxisLegend$lambda$34(mutableState);
                    Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    int m8709getStarte0LSkKk = TextAlign.INSTANCE.m8709getStarte0LSkKk();
                    TextStyle body2 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody2();
                    long m12662getLighter0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12662getLighter0d7_KjU();
                    TextAlign m8697boximpl = TextAlign.m8697boximpl(m8709getStarte0LSkKk);
                    Modifier modifier3 = companion;
                    composer2 = startRestartGroup;
                    TextKt.m2626Text4IGK_g(ChartXAxisLegend$lambda$34, weight$default, m12662getLighter0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, m8697boximpl, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body2, composer2, 0, 0, 65016);
                    TextKt.m2626Text4IGK_g(ChartXAxisLegend$lambda$38(mutableState3), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getLabel().m12662getLighter0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody2(), composer2, 0, 0, 65016);
                    TextKt.m2626Text4IGK_g(ChartXAxisLegend$lambda$36(mutableState2), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getLabel().m12662getLighter0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8705getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody2(), composer2, 0, 0, 65016);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier3;
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup != null) {
                        function2 = new Function2() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit ChartXAxisLegend$lambda$32;
                                ChartXAxisLegend$lambda$32 = PerformanceLinearChartKt.ChartXAxisLegend$lambda$32(list, companion, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                return ChartXAxisLegend$lambda$32;
                            }
                        };
                        endRestartGroup.updateScope(function2);
                        return;
                    }
                    return;
                }
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                function2 = new Function2() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ChartXAxisLegend$lambda$40;
                        ChartXAxisLegend$lambda$40 = PerformanceLinearChartKt.ChartXAxisLegend$lambda$40(list, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return ChartXAxisLegend$lambda$40;
                    }
                };
                endRestartGroup.updateScope(function2);
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final String ChartXAxisLegend$lambda$34(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String ChartXAxisLegend$lambda$36(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String ChartXAxisLegend$lambda$38(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChartEmptyState(Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier modifier3;
        Composer startRestartGroup = composer.startRestartGroup(717148549);
        ComposerKt.sourceInformation(startRestartGroup, "C(ChartEmptyState)N(modifier)348@14014L372:PerformanceLinearChart.kt#rko8ef");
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
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(717148549, i3, -1, "com.moneyfarm.sections.instrument.composable.ChartEmptyState (PerformanceLinearChart.kt:347)");
            }
            EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Generic(EmptyStateData.Style.Small, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15092getPortfolioAssetsInstrumentChartEmptyTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15091getPortfolioAssetsInstrumentChartEmptySubtitleJxLJQgU(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("chart-evaluation"), null, 16, null), modifier3, 0, startRestartGroup, EmptyStateData.Generic.$stable | ((i3 << 3) & b.p), 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ChartEmptyState$lambda$41;
                    ChartEmptyState$lambda$41 = PerformanceLinearChartKt.ChartEmptyState$lambda$41(Modifier.this, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ChartEmptyState$lambda$41;
                }
            });
        }
    }

    public static final void SkeletonPerformanceChartView(final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(73755039);
        ComposerKt.sourceInformation(startRestartGroup, "C(SkeletonPerformanceChartView)N(modifier)361@14472L2514:PerformanceLinearChart.kt#rko8ef");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(73755039, i3, -1, "com.moneyfarm.sections.instrument.composable.SkeletonPerformanceChartView (PerformanceLinearChart.kt:360)");
            }
            SimpleCardWithHeaderKt.SimpleCardSection(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), null, ComposableSingletons$PerformanceLinearChartKt.INSTANCE.getLambda$1701159081$app_playStoreRelease(), startRestartGroup, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SkeletonPerformanceChartView$lambda$42;
                    SkeletonPerformanceChartView$lambda$42 = PerformanceLinearChartKt.SkeletonPerformanceChartView$lambda$42(Modifier.this, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return SkeletonPerformanceChartView$lambda$42;
                }
            });
        }
    }

    private static final void PreviewSkeletonPerformanceChartView(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2003443202);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewSkeletonPerformanceChartView)440@17076L101:PerformanceLinearChart.kt#rko8ef");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2003443202, i, -1, "com.moneyfarm.sections.instrument.composable.PreviewSkeletonPerformanceChartView (PerformanceLinearChart.kt:439)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$PerformanceLinearChartKt.INSTANCE.m18978getLambda$2111499770$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewSkeletonPerformanceChartView$lambda$43;
                    PreviewSkeletonPerformanceChartView$lambda$43 = PerformanceLinearChartKt.PreviewSkeletonPerformanceChartView$lambda$43(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewSkeletonPerformanceChartView$lambda$43;
                }
            });
        }
    }

    private static final void PreviewPerformanceLinearChartView(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-981974928);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewPerformanceLinearChartView)450@17265L3143:PerformanceLinearChart.kt#rko8ef");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-981974928, i, -1, "com.moneyfarm.sections.instrument.composable.PreviewPerformanceLinearChartView (PerformanceLinearChart.kt:449)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$PerformanceLinearChartKt.INSTANCE.m18976getLambda$1683462796$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewPerformanceLinearChartView$lambda$44;
                    PreviewPerformanceLinearChartView$lambda$44 = PerformanceLinearChartKt.PreviewPerformanceLinearChartView$lambda$44(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewPerformanceLinearChartView$lambda$44;
                }
            });
        }
    }

    private static final void PreviewChartEmptyState(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1936609072);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewChartEmptyState)522@20485L96:PerformanceLinearChart.kt#rko8ef");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1936609072, i, -1, "com.moneyfarm.sections.instrument.composable.PreviewChartEmptyState (PerformanceLinearChart.kt:521)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$PerformanceLinearChartKt.INSTANCE.getLambda$1049003596$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.PerformanceLinearChartKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewChartEmptyState$lambda$45;
                    PreviewChartEmptyState$lambda$45 = PerformanceLinearChartKt.PreviewChartEmptyState$lambda$45(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewChartEmptyState$lambda$45;
                }
            });
        }
    }

    private static final HistoryMarketPriceEntity PerformanceLinearChartView$lambda$2(State<HistoryMarketPriceEntity> state) {
        return state.getValue();
    }

    private static final BigDecimal PerformanceLinearChartView$lambda$6(State<? extends BigDecimal> state) {
        return state.getValue();
    }

    private static final String PerformanceLinearChartView$lambda$13(State<String> state) {
        return state.getValue();
    }

    private static final float PerformanceLinearChartView$lambda$30$lambda$29$lambda$17(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final long PerformanceLinearChartView$lambda$30$lambda$29$lambda$19$lambda$18(State<Color> state) {
        return state.getValue().m6114unboximpl();
    }

    private static final List<ChartEntry<HistoryMarketPriceEntity>> PerformanceLinearChartView$lambda$30$lambda$29$lambda$23(State<? extends List<ChartEntry<HistoryMarketPriceEntity>>> state) {
        return state.getValue();
    }

    private static final long PerformanceLinearChartView$lambda$30$lambda$29$lambda$24(State<Color> state) {
        return state.getValue().m6114unboximpl();
    }
}
