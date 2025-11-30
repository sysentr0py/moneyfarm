package com.moneyfarm.ui.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.LineData;
import com.moneyfarm.core.utils.ChartUtils;
import com.moneyfarm.databinding.UiSmallLinearChartBinding;
import io.sentry.Session;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SmallLinearChart.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0011R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/ui/common/SmallLinearChart;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mBinding", "Lcom/moneyfarm/databinding/UiSmallLinearChartBinding;", "setItems", "", "dataSets", "", "Lcom/moneyfarm/ui/common/LineChartDataSet;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SmallLinearChart extends FrameLayout {
    public static final int $stable = 8;
    private final UiSmallLinearChartBinding mBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallLinearChart(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        UiSmallLinearChartBinding inflate = UiSmallLinearChartBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.mBinding = inflate;
        ChartUtils chartUtils = ChartUtils.INSTANCE;
        LineChart chart = inflate.chart;
        Intrinsics.checkNotNullExpressionValue(chart, "chart");
        chartUtils.lineChartInitialization(chart);
        inflate.chart.setTouchEnabled(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallLinearChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UiSmallLinearChartBinding inflate = UiSmallLinearChartBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.mBinding = inflate;
        ChartUtils chartUtils = ChartUtils.INSTANCE;
        LineChart chart = inflate.chart;
        Intrinsics.checkNotNullExpressionValue(chart, "chart");
        chartUtils.lineChartInitialization(chart);
        inflate.chart.setTouchEnabled(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallLinearChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiSmallLinearChartBinding inflate = UiSmallLinearChartBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.mBinding = inflate;
        ChartUtils chartUtils = ChartUtils.INSTANCE;
        LineChart chart = inflate.chart;
        Intrinsics.checkNotNullExpressionValue(chart, "chart");
        chartUtils.lineChartInitialization(chart);
        inflate.chart.setTouchEnabled(false);
    }

    public final void setItems(List<LineChartDataSet> dataSets) {
        if (dataSets != null && (!dataSets.isEmpty())) {
            this.mBinding.chart.setVisibility(0);
            LineChart lineChart = this.mBinding.chart;
            LineData lineData = new LineData();
            Iterator<T> it = dataSets.iterator();
            while (it.hasNext()) {
                lineData.addDataSet((LineChartDataSet) it.next());
            }
            lineChart.setData(lineData);
            this.mBinding.chart.notifyDataSetChanged();
            this.mBinding.chart.refreshDrawableState();
            this.mBinding.chart.invalidate();
            return;
        }
        this.mBinding.chart.setVisibility(8);
    }
}
