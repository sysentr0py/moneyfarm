package com.moneyfarm.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.formatter.IFillFormatter;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.moneyfarm.databinding.UiComponentLineChartMiniBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ui.LineChartMini;
import com.moneyfarm.ui.common.LineChartDataSet;
import io.sentry.Session;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LineChartMini.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016J\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0016*\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/ui/PastPerformanceChart;", "Lcom/moneyfarm/ui/LineChartMini;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "yearFormatter", "Ljava/text/SimpleDateFormat;", "binding", "Lcom/moneyfarm/databinding/UiComponentLineChartMiniBinding;", "getBinding", "()Lcom/moneyfarm/databinding/UiComponentLineChartMiniBinding;", "setup", "", "minValue", "", "maxValue", "performanceHistory", "", "Lcom/moneyfarm/ui/LineChartMini$PerformanceHistory;", "toListOfEntries", "Lcom/github/mikephil/charting/data/Entry;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PastPerformanceChart extends LineChartMini {
    public static final int $stable = 8;
    private final UiComponentLineChartMiniBinding binding;
    private final SimpleDateFormat yearFormatter;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PastPerformanceChart(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PastPerformanceChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float setup$lambda$4$lambda$3(float f, ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
        return f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PastPerformanceChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.yearFormatter = new SimpleDateFormat("yyyy", Locale.US);
        UiComponentLineChartMiniBinding inflate = UiComponentLineChartMiniBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        LineChart lineChart = inflate.chart;
        lineChart.setScaleEnabled(false);
        lineChart.setBorderWidth(1.0f);
        lineChart.getXAxis().setEnabled(false);
        YAxis axisLeft = lineChart.getAxisLeft();
        axisLeft.setEnabled(true);
        axisLeft.setDrawGridLines(false);
        axisLeft.setDrawAxisLine(false);
        lineChart.getAxisRight().setEnabled(false);
        lineChart.getDescription().setEnabled(false);
        lineChart.getLegend().setEnabled(false);
        lineChart.setPinchZoom(false);
        lineChart.setTouchEnabled(false);
        lineChart.setViewPortOffsets(0.0f, lineChart.getContentRect().top, 0.0f, lineChart.getContentRect().bottom);
    }

    public /* synthetic */ PastPerformanceChart(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final UiComponentLineChartMiniBinding getBinding() {
        return this.binding;
    }

    public final void setup(final float minValue, float maxValue, List<LineChartMini.PerformanceHistory> performanceHistory) {
        Date date;
        Date date2;
        Intrinsics.checkNotNullParameter(performanceHistory, "performanceHistory");
        List<Entry> listOfEntries = toListOfEntries(performanceHistory);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LineChartDataSet lineChartDataSet = new LineChartDataSet(context, listOfEntries, null, new Function1() { // from class: com.moneyfarm.ui.PastPerformanceChart$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = PastPerformanceChart.setup$lambda$2((LineChartDataSet.LineChartDataSetConfig) obj);
                return unit;
            }
        });
        lineChartDataSet.setDrawFilled(true);
        lineChartDataSet.setFillFormatter(new IFillFormatter() { // from class: com.moneyfarm.ui.PastPerformanceChart$$ExternalSyntheticLambda1
            @Override // com.github.mikephil.charting.formatter.IFillFormatter
            public final float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
                float f;
                f = PastPerformanceChart.setup$lambda$4$lambda$3(minValue, iLineDataSet, lineDataProvider);
                return f;
            }
        });
        lineChartDataSet.setLineWidth(1.0f);
        Resources resources = getResources();
        int i = R.color.ChartPrimaryMain;
        Context context2 = getContext();
        lineChartDataSet.setColor(resources.getColor(i, context2 != null ? context2.getTheme() : null));
        Resources resources2 = getResources();
        int i2 = R.color.ChartPrimaryChild02;
        Context context3 = getContext();
        lineChartDataSet.setFillColor(resources2.getColor(i2, context3 != null ? context3.getTheme() : null));
        lineChartDataSet.setFillAlpha(255);
        LineChart lineChart = this.binding.chart;
        Intrinsics.checkNotNull(lineChart);
        lineChart.setVisibility(0);
        LineData lineData = new LineData();
        lineData.addDataSet(lineChartDataSet);
        lineChart.setData(lineData);
        YAxis axisLeft = lineChart.getAxisLeft();
        axisLeft.setAxisMinimum(minValue);
        axisLeft.setAxisMaximum(maxValue);
        lineChart.refreshDrawableState();
        lineChart.invalidate();
        TextView textView = this.binding.dateStart;
        SimpleDateFormat simpleDateFormat = this.yearFormatter;
        LineChartMini.PerformanceHistory performanceHistory2 = (LineChartMini.PerformanceHistory) CollectionsKt.firstOrNull((List) performanceHistory);
        textView.setText(simpleDateFormat.format((performanceHistory2 == null || (date2 = performanceHistory2.getDate()) == null) ? Calendar.getInstance().getTime() : Long.valueOf(date2.getTime())));
        TextView textView2 = this.binding.dateEnd;
        SimpleDateFormat simpleDateFormat2 = this.yearFormatter;
        LineChartMini.PerformanceHistory performanceHistory3 = (LineChartMini.PerformanceHistory) CollectionsKt.lastOrNull((List) performanceHistory);
        textView2.setText(simpleDateFormat2.format((performanceHistory3 == null || (date = performanceHistory3.getDate()) == null) ? Calendar.getInstance().getTime() : Long.valueOf(date.getTime())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$2(LineChartDataSet.LineChartDataSetConfig LineChartDataSet) {
        Intrinsics.checkNotNullParameter(LineChartDataSet, "$this$LineChartDataSet");
        return Unit.INSTANCE;
    }

    private final List<Entry> toListOfEntries(List<LineChartMini.PerformanceHistory> list) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            LineChartMini.PerformanceHistory performanceHistory = (LineChartMini.PerformanceHistory) obj;
            Date date = performanceHistory.getDate();
            Entry entry = date != null ? new Entry((float) date.getTime(), performanceHistory.getValue().floatValue(), performanceHistory) : null;
            if (entry != null) {
                arrayList.add(entry);
            }
            i = i2;
        }
        return arrayList;
    }
}
