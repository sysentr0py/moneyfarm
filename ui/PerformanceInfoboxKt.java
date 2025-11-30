package com.moneyfarm.ui;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.moneyfarm.designSystem.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.RangesKt;

/* compiled from: PerformanceInfobox.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\u0005"}, d2 = {"setupThemePercentage", "", "Lcom/github/mikephil/charting/charts/PieChart;", "fraction", "", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PerformanceInfoboxKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupThemePercentage(PieChart pieChart, double d) {
        List listOf;
        float coerceAtLeast = (float) RangesKt.coerceAtLeast(d, 0.0d);
        if (coerceAtLeast > 0.0f) {
            listOf = CollectionsKt.listOf((Object[]) new PieEntry[]{new PieEntry(1.0f - coerceAtLeast), new PieEntry(coerceAtLeast)});
        } else {
            listOf = CollectionsKt.listOf(new PieEntry(1.0f));
        }
        pieChart.getDescription().setEnabled(false);
        pieChart.getLegend().setEnabled(false);
        pieChart.setRotationEnabled(false);
        pieChart.setHoleRadius(65.0f);
        pieChart.setHoleColor(0);
        PieDataSet pieDataSet = new PieDataSet(listOf, null);
        pieDataSet.setDrawIcons(false);
        pieDataSet.setSliceSpace(0.0f);
        pieDataSet.setSelectionShift(0.0f);
        pieDataSet.setColors(new int[]{R.color.ChartStackedPrimary, R.color.ChartStackedSecondary}, pieChart.getContext());
        PieData pieData = new PieData(pieDataSet);
        pieData.setDrawValues(false);
        pieChart.setData(pieData);
    }
}
