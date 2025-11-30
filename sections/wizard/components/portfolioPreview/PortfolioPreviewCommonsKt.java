package com.moneyfarm.sections.wizard.components.portfolioPreview;

import android.content.Context;
import android.graphics.Color;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.moneyfarm.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.utils.TypefaceUtils;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPreviewCommons.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"MAX_EXPECTED_YEARS", "", "MAX_LABELS_X", "initChart", "", "lineChart", "Lcom/github/mikephil/charting/charts/LineChart;", "xAxisValueFormatter", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "yAxisValueFormatter", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPreviewCommonsKt {
    public static final int MAX_EXPECTED_YEARS = 10;
    public static final int MAX_LABELS_X = 6;

    public static final void initChart(final LineChart lineChart, ValueFormatter xAxisValueFormatter, ValueFormatter yAxisValueFormatter) {
        Intrinsics.checkNotNullParameter(lineChart, "lineChart");
        Intrinsics.checkNotNullParameter(xAxisValueFormatter, "xAxisValueFormatter");
        Intrinsics.checkNotNullParameter(yAxisValueFormatter, "yAxisValueFormatter");
        lineChart.setOnTouchListener(new View.OnTouchListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCommonsKt$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean initChart$lambda$0;
                initChart$lambda$0 = PortfolioPreviewCommonsKt.initChart$lambda$0(LineChart.this, view, motionEvent);
                return initChart$lambda$0;
            }
        });
        lineChart.getDescription().setEnabled(false);
        lineChart.setScaleEnabled(false);
        lineChart.getLegend().setEnabled(false);
        XAxis xAxis = lineChart.getXAxis();
        xAxis.setDrawAxisLine(true);
        xAxis.setDrawGridLines(false);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setAxisLineWidth(lineChart.getResources().getDimension(R.dimen.ChartAxisLineWidth));
        Context context = lineChart.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        xAxis.setAxisLineColor(DSExtensionsKt.tokenToColor(context, com.moneyfarm.designSystem.R.color.InterfaceNeutralRegular));
        xAxis.setTypeface(TypefaceUtils.INSTANCE.getTypeface(lineChart.getContext(), com.moneyfarm.designSystem.R.font.font_family_inter_regular));
        xAxis.setTextSize(lineChart.getResources().getDimension(R.dimen.ChartXAxisTextSize));
        Context context2 = lineChart.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        xAxis.setTextColor(DSExtensionsKt.tokenToColor(context2, com.moneyfarm.designSystem.R.color.TextParagraphRegular));
        xAxis.setYOffset(lineChart.getResources().getDimension(R.dimen.ChartXAxisValueYOffset));
        xAxis.setValueFormatter(xAxisValueFormatter);
        lineChart.getAxisLeft().setEnabled(false);
        YAxis axisRight = lineChart.getAxisRight();
        axisRight.setDrawAxisLine(false);
        axisRight.setDrawGridLines(true);
        axisRight.setDrawGridLinesBehindData(false);
        Context context3 = lineChart.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int i = DSExtensionsKt.tokenToColor(context3, com.moneyfarm.designSystem.R.color.InterfaceNeutralRegular);
        axisRight.setGridColor(Integer.valueOf(Color.argb(127, Color.red(i), Color.green(i), Color.blue(i))).intValue());
        axisRight.setGridLineWidth(lineChart.getResources().getDimension(R.dimen.ChartGridLineWidth));
        axisRight.setTypeface(TypefaceUtils.INSTANCE.getTypeface(lineChart.getContext(), com.moneyfarm.designSystem.R.font.font_family_inter_regular));
        axisRight.setTextSize(lineChart.getResources().getDimension(R.dimen.ChartXAxisTextSize));
        Context context4 = lineChart.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        axisRight.setTextColor(DSExtensionsKt.tokenToColor(context4, com.moneyfarm.designSystem.R.color.TextParagraphRegular));
        axisRight.setXOffset(lineChart.getResources().getDimension(R.dimen.ChartYAxisValueXOffset));
        axisRight.setValueFormatter(yAxisValueFormatter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initChart$lambda$0(LineChart lineChart, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            isNotAttached.performHapticFeedback(lineChart);
        } else if (action == 1 || action == 3) {
            view.getParent().requestDisallowInterceptTouchEvent(false);
            isNotAttached.performHapticFeedback(lineChart);
        }
        return false;
    }
}
