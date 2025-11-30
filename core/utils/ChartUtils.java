package com.moneyfarm.core.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.moneyfarm.data.p002enum.PerformanceType;
import com.moneyfarm.data.publicApi.HistorySeries;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.trading.model.UIMarketStatus;
import com.moneyfarm.ui.charts.EdgeAlignedYAxisRenderer;
import com.moneyfarm.ui.charts.performanceChart.ChartEntry;
import com.moneyfarm.ui.charts.performanceChart.PerformanceChartKt;
import com.moneyfarm.ui.models.TimeFrame;
import com.moneyfarm.utils.MfTimeUtil;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChartUtils.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005J\"\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\n0\u00052\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005J,\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J3\u0010\u0012\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00132\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015¢\u0006\u0002\u0010\u0017J!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015¢\u0006\u0002\u0010\u0019J)\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00152\u0006\u0010\u001b\u001a\u00020\u001c¢\u0006\u0002\u0010\u001dJ\n\u0010\u001e\u001a\u00020\u001f*\u00020 J\n\u0010!\u001a\u00020\u001f*\u00020 ¨\u0006\""}, d2 = {"Lcom/moneyfarm/core/utils/ChartUtils;", "", "<init>", "()V", "mapHistoryMarketPriceSeriesToEntry", "", "Lcom/github/mikephil/charting/data/Entry;", "historyMarketPriceSeries", "Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;", "mapHistoryMarketPriceSeriesToChartEntry", "Lcom/moneyfarm/ui/charts/performanceChart/ChartEntry;", "getLegendMappedPoints", "", "points", "timeFrameSelected", "Lcom/moneyfarm/ui/models/TimeFrame;", "marketStatus", "Lcom/moneyfarm/sections/instrument/trading/model/UIMarketStatus;", "mapHistorySeriesToEntry", "Lkotlin/Pair;", "historySeries", "", "Lcom/moneyfarm/data/publicApi/HistorySeries;", "([Lcom/moneyfarm/data/publicApi/HistorySeries;)Lkotlin/Pair;", "mapHistoryMarketValueSeriesToEntry", "([Lcom/moneyfarm/data/publicApi/HistorySeries;)Ljava/util/List;", "mapHistoryPerformanceValueSeriesToEntry", "performanceType", "Lcom/moneyfarm/data/enum/PerformanceType;", "([Lcom/moneyfarm/data/publicApi/HistorySeries;Lcom/moneyfarm/data/enum/PerformanceType;)Ljava/util/List;", "lineChartInitialization", "", "Lcom/github/mikephil/charting/charts/LineChart;", "xoLineChartInitialization", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ChartUtils {
    public static final int $stable = 0;
    public static final ChartUtils INSTANCE = new ChartUtils();

    private ChartUtils() {
    }

    public final List<Entry> mapHistoryMarketPriceSeriesToEntry(List<HistoryMarketPriceEntity> historyMarketPriceSeries) {
        Intrinsics.checkNotNullParameter(historyMarketPriceSeries, "historyMarketPriceSeries");
        List filterNotNull = CollectionsKt.filterNotNull(historyMarketPriceSeries);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(filterNotNull, 10));
        int i = 0;
        for (Object obj : filterNotNull) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HistoryMarketPriceEntity historyMarketPriceEntity = (HistoryMarketPriceEntity) obj;
            arrayList.add(new Entry(i, historyMarketPriceEntity.getPrice().floatValue(), historyMarketPriceEntity));
            i = i2;
        }
        return arrayList;
    }

    public final List<ChartEntry<HistoryMarketPriceEntity>> mapHistoryMarketPriceSeriesToChartEntry(List<HistoryMarketPriceEntity> historyMarketPriceSeries) {
        Intrinsics.checkNotNullParameter(historyMarketPriceSeries, "historyMarketPriceSeries");
        List filterNotNull = CollectionsKt.filterNotNull(historyMarketPriceSeries);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(filterNotNull, 10));
        int i = 0;
        for (Object obj : filterNotNull) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HistoryMarketPriceEntity historyMarketPriceEntity = (HistoryMarketPriceEntity) obj;
            arrayList.add(new ChartEntry(i, historyMarketPriceEntity.isDummy() ? Float.NaN : historyMarketPriceEntity.getPrice().floatValue(), historyMarketPriceEntity));
            i = i2;
        }
        return arrayList;
    }

    public final List<String> getLegendMappedPoints(List<HistoryMarketPriceEntity> points, TimeFrame timeFrameSelected, UIMarketStatus marketStatus) {
        Date date;
        Long date2;
        Date date3;
        Long date4;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(timeFrameSelected, "timeFrameSelected");
        if (timeFrameSelected == TimeFrame.Preset.ONE_DAY && marketStatus != null) {
            date = MfTimeUtil.INSTANCE.getDateWithServerTimeStamp(marketStatus.getMarketOpenTime());
        } else {
            HistoryMarketPriceEntity historyMarketPriceEntity = (HistoryMarketPriceEntity) CollectionsKt.firstOrNull((List) points);
            date = (historyMarketPriceEntity == null || (date2 = historyMarketPriceEntity.getDate()) == null) ? null : new Date(date2.longValue());
        }
        if (timeFrameSelected == TimeFrame.Preset.ONE_DAY && marketStatus != null) {
            date3 = MfTimeUtil.INSTANCE.getDateWithServerTimeStamp(marketStatus.getMarketCloseTime());
        } else {
            HistoryMarketPriceEntity historyMarketPriceEntity2 = (HistoryMarketPriceEntity) CollectionsKt.lastOrNull((List) points);
            date3 = (historyMarketPriceEntity2 == null || (date4 = historyMarketPriceEntity2.getDate()) == null) ? null : new Date(date4.longValue());
        }
        long time = (date == null || date3 == null) ? 0L : date3.getTime() - date.getTime();
        if (timeFrameSelected == TimeFrame.Preset.ONE_DAY) {
            List createListBuilder = CollectionsKt.createListBuilder();
            if (date != null) {
                String formatTimeLocalShort = MfStringUtils.INSTANCE.formatTimeLocalShort(date);
                if (formatTimeLocalShort == null) {
                    formatTimeLocalShort = "";
                }
                createListBuilder.add(formatTimeLocalShort);
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = points.iterator();
            while (it.hasNext()) {
                Long date5 = ((HistoryMarketPriceEntity) it.next()).getDate();
                if (date5 != null) {
                    str5 = MfStringUtils.INSTANCE.formatTimeLocalShort(new Date(date5.longValue()));
                    if (str5 == null) {
                        str5 = "";
                    }
                } else {
                    str5 = null;
                }
                if (str5 != null) {
                    arrayList.add(str5);
                }
            }
            createListBuilder.addAll(arrayList);
            if (date3 != null) {
                String formatTimeLocalShort2 = MfStringUtils.INSTANCE.formatTimeLocalShort(date3);
                createListBuilder.add(formatTimeLocalShort2 != null ? formatTimeLocalShort2 : "");
            }
            return CollectionsKt.build(createListBuilder);
        }
        if (timeFrameSelected != TimeFrame.Preset.ONE_WEEK) {
            if (timeFrameSelected != TimeFrame.Preset.ONE_MONTH && timeFrameSelected != TimeFrame.Preset.THREE_MONTHS && timeFrameSelected != TimeFrame.Preset.SIX_MONTHS) {
                if (timeFrameSelected != TimeFrame.Preset.ONE_YEAR && timeFrameSelected != TimeFrame.Preset.YTD) {
                    if (!(timeFrameSelected instanceof TimeFrame.Custom) && timeFrameSelected != TimeFrame.Preset.ALL) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it2 = points.iterator();
                    while (it2.hasNext()) {
                        Long date6 = ((HistoryMarketPriceEntity) it2.next()).getDate();
                        if (date6 != null) {
                            Date date7 = new Date(date6.longValue());
                            if (time <= 94608000000L ? !(time <= PerformanceChartKt.YEAR_IN_MILLIS ? (str3 = MfStringUtils.INSTANCE.formatDateShortDayMonth(date7)) != null : (str3 = MfStringUtils.INSTANCE.formatDateShortMonthYear(date7)) != null) : (str3 = MfStringUtils.INSTANCE.formatDateLongYear(date7)) == null) {
                                str3 = "";
                            }
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            arrayList2.add(str3);
                        }
                    }
                    return arrayList2;
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator<T> it3 = points.iterator();
                while (it3.hasNext()) {
                    Long date8 = ((HistoryMarketPriceEntity) it3.next()).getDate();
                    if (date8 != null) {
                        str2 = MfStringUtils.INSTANCE.formatDateShortDayMonth(new Date(date8.longValue()));
                        if (str2 == null) {
                            str2 = "";
                        }
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        arrayList3.add(str2);
                    }
                }
                return arrayList3;
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator<T> it4 = points.iterator();
            while (it4.hasNext()) {
                Long date9 = ((HistoryMarketPriceEntity) it4.next()).getDate();
                if (date9 != null) {
                    str = MfStringUtils.INSTANCE.formatDateShortDayMonth(new Date(date9.longValue()));
                    if (str == null) {
                        str = "";
                    }
                } else {
                    str = null;
                }
                if (str != null) {
                    arrayList4.add(str);
                }
            }
            return arrayList4;
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator<T> it5 = points.iterator();
        while (it5.hasNext()) {
            Long date10 = ((HistoryMarketPriceEntity) it5.next()).getDate();
            if (date10 != null) {
                str4 = MfStringUtils.INSTANCE.formatDateShortDayMonth(new Date(date10.longValue()));
                if (str4 == null) {
                    str4 = "";
                }
            } else {
                str4 = null;
            }
            if (str4 != null) {
                arrayList5.add(str4);
            }
        }
        return arrayList5;
    }

    public final Pair<List<Entry>, List<Entry>> mapHistorySeriesToEntry(HistorySeries[] historySeries) {
        Intrinsics.checkNotNullParameter(historySeries, "historySeries");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj : ArraysKt.filterNotNull(historySeries)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HistorySeries historySeries2 = (HistorySeries) obj;
            float f = i;
            arrayList.add(new Entry(f, (float) historySeries2.getMarketValue(), historySeries2));
            arrayList2.add(new Entry(f, (float) historySeries2.getNetContribution(), historySeries2));
            i = i2;
        }
        return new Pair<>(arrayList, arrayList2);
    }

    public final List<Entry> mapHistoryMarketValueSeriesToEntry(HistorySeries[] historySeries) {
        Intrinsics.checkNotNullParameter(historySeries, "historySeries");
        List filterNotNull = ArraysKt.filterNotNull(historySeries);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(filterNotNull, 10));
        int i = 0;
        for (Object obj : filterNotNull) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HistorySeries historySeries2 = (HistorySeries) obj;
            arrayList.add(new Entry(i, (float) historySeries2.getMarketValue(), historySeries2));
            i = i2;
        }
        return arrayList;
    }

    public final List<Entry> mapHistoryPerformanceValueSeriesToEntry(HistorySeries[] historySeries, PerformanceType performanceType) {
        Intrinsics.checkNotNullParameter(historySeries, "historySeries");
        Intrinsics.checkNotNullParameter(performanceType, "performanceType");
        List filterNotNull = ArraysKt.filterNotNull(historySeries);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(filterNotNull, 10));
        int i = 0;
        for (Object obj : filterNotNull) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HistorySeries historySeries2 = (HistorySeries) obj;
            float f = i;
            Double performance = historySeries2.getPerformance(performanceType);
            arrayList.add(new Entry(f, performance != null ? (float) performance.doubleValue() : 0.0f, historySeries2));
            i = i2;
        }
        return arrayList;
    }

    public final void lineChartInitialization(LineChart lineChart) {
        Intrinsics.checkNotNullParameter(lineChart, "<this>");
        lineChart.setScaleEnabled(false);
        lineChart.getXAxis().setEnabled(false);
        lineChart.getAxisLeft().setEnabled(false);
        lineChart.getAxisRight().setEnabled(false);
        lineChart.getDescription().setEnabled(false);
        lineChart.getLegend().setEnabled(false);
        lineChart.setPinchZoom(false);
        lineChart.setViewPortOffsets(0.0f, lineChart.getContentRect().top, 0.0f, lineChart.getContentRect().bottom);
    }

    public final void xoLineChartInitialization(LineChart lineChart) {
        Intrinsics.checkNotNullParameter(lineChart, "<this>");
        lineChart.setScaleEnabled(false);
        lineChart.getXAxis().setEnabled(false);
        lineChart.getAxisLeft().setEnabled(true);
        lineChart.getAxisLeft().setDrawAxisLine(false);
        lineChart.getAxisLeft().setDrawGridLines(false);
        lineChart.getAxisLeft().setDrawLabels(false);
        lineChart.getAxisLeft().setSpaceMin(0.0f);
        lineChart.getAxisLeft().setSpaceMax(0.0f);
        lineChart.setExtraRightOffset(lineChart.getMinOffset());
        ViewPortHandler viewPortHandler = lineChart.getViewPortHandler();
        Intrinsics.checkNotNullExpressionValue(viewPortHandler, "getViewPortHandler(...)");
        YAxis axisRight = lineChart.getAxisRight();
        Intrinsics.checkNotNullExpressionValue(axisRight, "getAxisRight(...)");
        Transformer transformer = lineChart.getTransformer(YAxis.AxisDependency.RIGHT);
        Intrinsics.checkNotNullExpressionValue(transformer, "getTransformer(...)");
        lineChart.setRendererRightYAxis(new EdgeAlignedYAxisRenderer(viewPortHandler, axisRight, transformer, lineChart.getExtraRightOffset()));
        lineChart.getAxisRight().setEnabled(true);
        lineChart.getAxisRight().setDrawAxisLine(false);
        lineChart.getAxisRight().setDrawGridLines(false);
        lineChart.getAxisRight().setDrawLabels(true);
        lineChart.getAxisRight().setLabelCount(5, true);
        lineChart.getAxisRight().setTextColor(ContextCompat.getColor(lineChart.getContext(), R.color.TextLabelRegular));
        lineChart.getDescription().setEnabled(false);
        lineChart.getLegend().setEnabled(false);
        lineChart.setPinchZoom(false);
    }
}
