package com.moneyfarm.sections.portfolio.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.moneyfarm.databinding.EntryPortfolioDetailLinearChartBenchmarkComparisonBinding;
import com.moneyfarm.domain.entities.portfolio.BenchmarkPerformanceHistoryEntity;
import com.moneyfarm.domain.entities.series.TimeFramedSeriesEntity;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioChartViewHolderBenchmarkComparison.kt */
@Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0005\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00040\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0002J\u001c\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u000e\u001a\u00020\nH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"com/moneyfarm/sections/portfolio/utils/PortfolioChartViewHolderBenchmarkComparison$setupData$1$5", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "lastHighlighted", "", "Lcom/github/mikephil/charting/highlight/Highlight;", "isEqualTo", "", "", Request.JsonKeys.OTHER, "onValueSelected", "", "e", "Lcom/github/mikephil/charting/data/Entry;", "h", "onNothingSelected", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioChartViewHolderBenchmarkComparison$setupData$1$5 implements OnChartValueSelectedListener {
    final /* synthetic */ List<BarEntry> $barBenchmarkEntries;
    final /* synthetic */ List<BarEntry> $barPerformanceEntries;
    final /* synthetic */ List<Pair<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity, BenchmarkPerformanceHistoryEntity.Item>> $pairs;
    final /* synthetic */ BarChart $this_setupData;
    final /* synthetic */ EntryPortfolioDetailLinearChartBenchmarkComparisonBinding $this_with;
    private final List<Highlight> lastHighlighted = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public PortfolioChartViewHolderBenchmarkComparison$setupData$1$5(List<BarEntry> list, List<BarEntry> list2, BarChart barChart, List<Pair<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity, BenchmarkPerformanceHistoryEntity.Item>> list3, EntryPortfolioDetailLinearChartBenchmarkComparisonBinding entryPortfolioDetailLinearChartBenchmarkComparisonBinding) {
        this.$barPerformanceEntries = list;
        this.$barBenchmarkEntries = list2;
        this.$this_setupData = barChart;
        this.$pairs = list3;
        this.$this_with = entryPortfolioDetailLinearChartBenchmarkComparisonBinding;
    }

    private final boolean isEqualTo(List<? extends Highlight> list, List<? extends Highlight> list2) {
        if (list.size() == list2.size()) {
            List<? extends Highlight> list3 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it = list3.iterator();
            while (true) {
                boolean z = true;
                if (!it.hasNext()) {
                    break;
                }
                Highlight highlight = (Highlight) it.next();
                List<? extends Highlight> list4 = list2;
                if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                    for (Highlight highlight2 : list4) {
                        if (highlight.getX() != highlight2.getX() || highlight.getY() != highlight2.getY() || highlight.getDataSetIndex() != highlight2.getDataSetIndex()) {
                        }
                    }
                }
                z = false;
                arrayList.add(Boolean.valueOf(z));
            }
            ArrayList arrayList2 = arrayList;
            if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    if (!((Boolean) it2.next()).booleanValue()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
    public void onValueSelected(Entry e, Highlight h) {
        Object obj;
        Object obj2;
        Object data = e != null ? e.getData() : null;
        Pair pair = data instanceof Pair ? (Pair) data : null;
        List<BarEntry> list = this.$barPerformanceEntries;
        List<BarEntry> list2 = this.$barBenchmarkEntries;
        final BarChart barChart = this.$this_setupData;
        Highlight[] highlightArr = new Highlight[2];
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (Intrinsics.areEqual(((BarEntry) obj).getData(), pair)) {
                    break;
                }
            }
        }
        BarEntry barEntry = (BarEntry) obj;
        highlightArr[0] = barEntry != null ? new Highlight(barEntry.getX(), barEntry.getY(), 0) : null;
        Iterator<T> it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            } else {
                obj2 = it2.next();
                if (Intrinsics.areEqual(((BarEntry) obj2).getData(), pair)) {
                    break;
                }
            }
        }
        BarEntry barEntry2 = (BarEntry) obj2;
        highlightArr[1] = barEntry2 != null ? new Highlight(barEntry2.getX(), barEntry2.getY(), 1) : null;
        List<? extends Highlight> listOfNotNull = CollectionsKt.listOfNotNull((Object[]) highlightArr);
        if (isEqualTo(this.lastHighlighted, listOfNotNull)) {
            barChart.post(new Runnable() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderBenchmarkComparison$setupData$1$5$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PortfolioChartViewHolderBenchmarkComparison$setupData$1$5.onValueSelected$lambda$9$lambda$8$lambda$7(BarChart.this, this);
                }
            });
            return;
        }
        List<? extends Highlight> list3 = listOfNotNull;
        this.lastHighlighted.addAll(list3);
        barChart.highlightValues((Highlight[]) list3.toArray(new Highlight[0]));
        Object first = pair != null ? pair.getFirst() : null;
        TimeFramedSeriesEntity.TimeFramedSeriesItemEntity timeFramedSeriesItemEntity = first instanceof TimeFramedSeriesEntity.TimeFramedSeriesItemEntity ? (TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) first : null;
        Object second = pair != null ? pair.getSecond() : null;
        Pair pair2 = TuplesKt.to(timeFramedSeriesItemEntity, second instanceof BenchmarkPerformanceHistoryEntity.Item ? (BenchmarkPerformanceHistoryEntity.Item) second : null);
        PortfolioChartViewHolderBenchmarkComparison.setupData$lambda$43$setup(this.$pairs, this.$this_with, (TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) pair2.component1(), (BenchmarkPerformanceHistoryEntity.Item) pair2.component2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onValueSelected$lambda$9$lambda$8$lambda$7(BarChart barChart, PortfolioChartViewHolderBenchmarkComparison$setupData$1$5 portfolioChartViewHolderBenchmarkComparison$setupData$1$5) {
        barChart.highlightValues(new Highlight[0]);
        portfolioChartViewHolderBenchmarkComparison$setupData$1$5.onNothingSelected();
    }

    @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
    public void onNothingSelected() {
        this.lastHighlighted.clear();
        PortfolioChartViewHolderBenchmarkComparison.setupData$lambda$43$setup$default(this.$pairs, this.$this_with, null, null, 12, null);
    }
}
