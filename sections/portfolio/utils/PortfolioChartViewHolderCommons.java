package com.moneyfarm.sections.portfolio.utils;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.MarkerImage;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IFillFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import com.google.android.material.datepicker.RangeDateSelector;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.core.utils.DatePickerUtils;
import com.moneyfarm.data.publicApi.HistorySeries;
import com.moneyfarm.databinding.EntryPortfolioDetailLinearChartTimeFramesBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.portfolio.models.PortfolioCustomClickAction;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.moneyfarm.sections.quickactions.QuickActionsSectionKt;
import com.moneyfarm.ui.common.DateValueFormatter;
import com.moneyfarm.ui.common.GradientFillDrawable;
import com.moneyfarm.ui.models.TimeFrame;
import com.moneyfarm.ui.tab.TabView;
import com.moneyfarm.utils.MfTimeUtil;
import defpackage.isNotAttached;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioChartViewHolderCommons.kt */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006J\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0007J\u001c\u0010\b\u001a\u00020\u0005*\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rJ\u0014\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0018\u0010\u0013\u001a\u00020\u0005*\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J?\u0010\u0014\u001a\u00020\u0005*\u00020\t2#\u0010\u0015\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00050\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001bH\u0007J\u0018\u0010\u001c\u001a\u00020\u0005*\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011JR\u0010\u001d\u001a\u00020\u0005*\u00020\u001e2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00112\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\b\u0001\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020*J\u0012\u0010\b\u001a\u00020\u0005*\u00020+2\u0006\u0010\n\u001a\u00020\u000bJD\u0010,\u001a\u00020\u0005*\u00020-2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u00112\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00050\u0016Jl\u00105\u001a\u00020\u00052\u0006\u00106\u001a\u0002072\u0016\u00108\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020:09j\u0002`;0\u00112 \u0010<\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0>\u0012\u0006\u0012\u0004\u0018\u00010?\u0012\u0004\u0012\u00020\u00050=2\"\u0010@\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020:09j\u0002`;0\u0011\u0012\u0004\u0012\u00020\u00050\u0016J\f\u0010A\u001a\u00020\u0005*\u00020-H\u0002JD\u0010B\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\b\u0010C\u001a\u0004\u0018\u00010D2\u0018\u0010E\u001a\u0014\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u00050=H\u0003¨\u0006F"}, d2 = {"Lcom/moneyfarm/sections/portfolio/utils/PortfolioChartViewHolderCommons;", "", "<init>", "()V", "setupInfoMode", "", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", Session.JsonKeys.INIT, "Lcom/github/mikephil/charting/charts/LineChart;", "context", "Landroid/content/Context;", "markerRes", "", "getXAxisValueFormatter", "Lcom/moneyfarm/ui/common/DateValueFormatter;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/data/publicApi/HistorySeries;", "setupXAxisValueFormatter", "setupTouchBehaviour", "onSelect", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "entry", "onCancel", "Lkotlin/Function0;", "setupData", "addDataSet", "Lcom/github/mikephil/charting/data/LineData;", "Lcom/github/mikephil/charting/data/Entry;", "label", "", "yAxisDependency", "Lcom/github/mikephil/charting/components/YAxis$AxisDependency;", "yAxisFillFormatter", "Lcom/github/mikephil/charting/formatter/IFillFormatter;", "lineMode", "Lcom/github/mikephil/charting/data/LineDataSet$Mode;", "colorRes", "highlightEnabled", "", "Lcom/github/mikephil/charting/charts/BarChart;", "setup", "Lcom/moneyfarm/databinding/EntryPortfolioDetailLinearChartTimeFramesBinding;", "items", "Lcom/moneyfarm/ui/models/TimeFrame;", GsRoute.SELECTED_TAB_KEY, "minDateMillis", "", "maxDateMillis", "onItemClick", "setupQuickActions", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "quickActions", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioQuickActionUIModel;", "onQuickActionClick", "Lkotlin/Function2;", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "onShowCollapsedActions", "onCustomDateConfirmed", "showDateRangePicker", "currentSelection", "Lcom/moneyfarm/ui/models/TimeFrame$Custom;", "onConfirm", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioChartViewHolderCommons {
    public static final int $stable = 0;
    public static final PortfolioChartViewHolderCommons INSTANCE = new PortfolioChartViewHolderCommons();

    private PortfolioChartViewHolderCommons() {
    }

    public final void setupInfoMode(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        CustomizationUtils.INSTANCE.setAlphaSelector(imageView);
    }

    public final void setupInfoMode(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("information-circle");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setCompoundDrawables(null, null, icon.drawable(context, 16, 2, R.color.InterfaceNeutralStrong), null);
        CustomizationUtils.INSTANCE.setAlphaSelector(textView);
    }

    public final void init(LineChart lineChart, Context context, int i) {
        Intrinsics.checkNotNullParameter(lineChart, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        lineChart.setHighlightPerDragEnabled(true);
        lineChart.setHighlightPerTapEnabled(true);
        lineChart.setDoubleTapToZoomEnabled(false);
        lineChart.setScaleEnabled(false);
        lineChart.setPinchZoom(false);
        lineChart.setViewPortOffsets(0.0f, 0.0f, 0.0f, context.getResources().getDimension(com.moneyfarm.R.dimen.CommonMargin20));
        lineChart.getDescription().setEnabled(false);
        lineChart.getLegend().setEnabled(false);
        YAxis axisLeft = lineChart.getAxisLeft();
        axisLeft.setEnabled(false);
        axisLeft.setDrawGridLines(false);
        axisLeft.setDrawLabels(false);
        YAxis axisRight = lineChart.getAxisRight();
        axisRight.setEnabled(false);
        axisRight.setDrawGridLines(false);
        axisRight.setDrawLabels(false);
        XAxis xAxis = lineChart.getXAxis();
        xAxis.setDrawAxisLine(false);
        xAxis.setDrawGridLines(false);
        xAxis.setDrawLabels(true);
        xAxis.setLabelCount(3, true);
        xAxis.setTextColor(ContextCompat.getColor(context, R.color.TextLabelLighter));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setValueFormatter(new DateValueFormatter(0, 1, null));
        xAxis.setAvoidFirstLastClipping(true);
        MarkerImage markerImage = new MarkerImage(context, i);
        if (ContextCompat.getDrawable(context, i) != null) {
            markerImage.setOffset((-r7.getIntrinsicWidth()) / 2.0f, (-r7.getIntrinsicHeight()) / 2.0f);
        }
        lineChart.setMarker(markerImage);
    }

    public final DateValueFormatter getXAxisValueFormatter(List<HistorySeries> entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        MfTimeUtil mfTimeUtil = MfTimeUtil.INSTANCE;
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        HistorySeries historySeries = (HistorySeries) CollectionsKt.firstOrNull((List) entries);
        Date parseServerDate = mfStringUtils.parseServerDate(historySeries != null ? historySeries.getDate() : null);
        MfStringUtils mfStringUtils2 = MfStringUtils.INSTANCE;
        HistorySeries historySeries2 = (HistorySeries) CollectionsKt.lastOrNull((List) entries);
        final int monthsBetween = mfTimeUtil.getMonthsBetween(parseServerDate, mfStringUtils2.parseServerDate(historySeries2 != null ? historySeries2.getDate() : null));
        return new DateValueFormatter(monthsBetween) { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons$getXAxisValueFormatter$1
            @Override // com.moneyfarm.ui.common.DateValueFormatter, com.github.mikephil.charting.formatter.ValueFormatter
            public String getFormattedValue(float value) {
                return "   " + super.getFormattedValue(value) + "   ";
            }
        };
    }

    public final void setupXAxisValueFormatter(LineChart lineChart, List<HistorySeries> entries) {
        Intrinsics.checkNotNullParameter(lineChart, "<this>");
        Intrinsics.checkNotNullParameter(entries, "entries");
        lineChart.getXAxis().setValueFormatter(getXAxisValueFormatter(entries));
    }

    public final void setupTouchBehaviour(final LineChart lineChart, final Function1<? super HistorySeries, Unit> onSelect, final Function0<Unit> onCancel) {
        Intrinsics.checkNotNullParameter(lineChart, "<this>");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        lineChart.setOnTouchListener(new View.OnTouchListener() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons$$ExternalSyntheticLambda5
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean z;
                z = PortfolioChartViewHolderCommons.setupTouchBehaviour$lambda$5(LineChart.this, onCancel, view, motionEvent);
                return z;
            }
        });
        lineChart.setOnChartValueSelectedListener(new OnChartValueSelectedListener() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons$setupTouchBehaviour$2
            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onNothingSelected() {
            }

            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onValueSelected(Entry e, Highlight h) {
                Object data = e != null ? e.getData() : null;
                onSelect.invoke(data instanceof HistorySeries ? (HistorySeries) data : null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupTouchBehaviour$lambda$5(LineChart lineChart, Function0 function0, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 1 || action == 3) {
            view.getParent().requestDisallowInterceptTouchEvent(false);
            lineChart.highlightValue((Highlight) null, false);
            function0.invoke();
        }
        return false;
    }

    public final void setupData(final LineChart lineChart, List<HistorySeries> entries) {
        Intrinsics.checkNotNullParameter(lineChart, "<this>");
        Intrinsics.checkNotNullParameter(entries, "entries");
        YAxis.AxisDependency axisDependency = YAxis.AxisDependency.LEFT;
        IFillFormatter iFillFormatter = new IFillFormatter() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons$$ExternalSyntheticLambda0
            @Override // com.github.mikephil.charting.formatter.IFillFormatter
            public final float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
                float f;
                f = PortfolioChartViewHolderCommons.setupData$lambda$6(LineChart.this, iLineDataSet, lineDataProvider);
                return f;
            }
        };
        LineData lineData = new LineData();
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons = INSTANCE;
        Context context = lineChart.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        List<HistorySeries> list = entries;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            float f = 0.0f;
            if (!it.hasNext()) {
                break;
            }
            HistorySeries historySeries = (HistorySeries) it.next();
            Date parseServerDate = MfStringUtils.INSTANCE.parseServerDate(historySeries.getDate());
            if (parseServerDate != null) {
                f = (float) parseServerDate.getTime();
            }
            arrayList.add(new Entry(f, (float) historySeries.getMarketValue(), historySeries));
            lineData = lineData;
            portfolioChartViewHolderCommons = portfolioChartViewHolderCommons;
        }
        portfolioChartViewHolderCommons.addDataSet(lineData, context, arrayList, "MarketValue", axisDependency, iFillFormatter, LineDataSet.Mode.HORIZONTAL_BEZIER, R.color.ChartSecondaryMain, true);
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons2 = INSTANCE;
        Context context2 = lineChart.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (HistorySeries historySeries2 : list) {
            Date parseServerDate2 = MfStringUtils.INSTANCE.parseServerDate(historySeries2.getDate());
            arrayList2.add(new Entry(parseServerDate2 != null ? (float) parseServerDate2.getTime() : 0.0f, (float) historySeries2.getNetContribution(), historySeries2));
        }
        portfolioChartViewHolderCommons2.addDataSet(lineData, context2, arrayList2, "NetContributions", axisDependency, iFillFormatter, LineDataSet.Mode.STEPPED, R.color.ChartPrimaryMain, false);
        lineChart.setData(lineData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float setupData$lambda$6(LineChart lineChart, ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
        return lineChart.getAxisLeft().getAxisMinimum();
    }

    public final void addDataSet(LineData lineData, Context context, List<? extends Entry> entries, String label, YAxis.AxisDependency yAxisDependency, IFillFormatter yAxisFillFormatter, LineDataSet.Mode lineMode, int i, boolean z) {
        Intrinsics.checkNotNullParameter(lineData, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(yAxisDependency, "yAxisDependency");
        Intrinsics.checkNotNullParameter(yAxisFillFormatter, "yAxisFillFormatter");
        Intrinsics.checkNotNullParameter(lineMode, "lineMode");
        LineDataSet lineDataSet = new LineDataSet(entries, label);
        lineDataSet.setAxisDependency(yAxisDependency);
        lineDataSet.setMode(lineMode);
        lineDataSet.setDrawCircles(false);
        lineDataSet.setColor(ContextCompat.getColor(context, i));
        lineDataSet.setDrawFilled(true);
        lineDataSet.setFillFormatter(yAxisFillFormatter);
        lineDataSet.setFillDrawable(new GradientFillDrawable(context, i));
        lineDataSet.setLineWidth(context.getResources().getDimension(com.moneyfarm.R.dimen.ChartLineWidth));
        lineDataSet.setDrawValues(false);
        lineDataSet.setDrawHorizontalHighlightIndicator(false);
        if (z) {
            lineDataSet.setDrawVerticalHighlightIndicator(true);
            lineDataSet.enableDashedHighlightLine(context.getResources().getDimension(com.moneyfarm.R.dimen.ChartHighlightLineDashSize), context.getResources().getDimension(com.moneyfarm.R.dimen.ChartHighlightLineDashGap), 0.0f);
            lineDataSet.setHighlightLineWidth(context.getResources().getDimension(com.moneyfarm.R.dimen.ChartHighlightLineWidth));
            lineDataSet.setHighLightColor(DSExtensionsKt.tokenToColor(context, R.color.AccentBasePrimaryRegular));
            lineDataSet.setHighlightEnabled(true);
        } else {
            lineDataSet.setDrawVerticalHighlightIndicator(false);
            lineDataSet.setHighlightEnabled(false);
        }
        lineData.addDataSet(lineDataSet);
    }

    public final void init(BarChart barChart, Context context) {
        Intrinsics.checkNotNullParameter(barChart, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        barChart.setHighlightPerDragEnabled(true);
        barChart.setHighlightPerTapEnabled(true);
        barChart.setDoubleTapToZoomEnabled(false);
        barChart.setScaleEnabled(false);
        barChart.setPinchZoom(false);
        barChart.setViewPortOffsets(0.0f, 0.0f, 0.0f, context.getResources().getDimension(com.moneyfarm.R.dimen.CommonMargin20));
        barChart.setDrawBarShadow(false);
        barChart.setDrawValueAboveBar(true);
        barChart.getDescription().setEnabled(false);
        barChart.getLegend().setEnabled(false);
        YAxis axisLeft = barChart.getAxisLeft();
        axisLeft.setEnabled(true);
        axisLeft.setDrawGridLines(false);
        axisLeft.setDrawLabels(false);
        YAxis axisRight = barChart.getAxisRight();
        axisRight.setEnabled(false);
        axisRight.setDrawGridLines(false);
        axisRight.setDrawLabels(false);
        XAxis xAxis = barChart.getXAxis();
        xAxis.setDrawAxisLine(false);
        xAxis.setDrawGridLines(false);
        xAxis.setDrawLabels(true);
        xAxis.setLabelCount(3, true);
        xAxis.setTextColor(ContextCompat.getColor(context, R.color.TextLabelLighter));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setAvoidFirstLastClipping(true);
    }

    public final void setup(final EntryPortfolioDetailLinearChartTimeFramesBinding entryPortfolioDetailLinearChartTimeFramesBinding, final List<? extends TimeFrame> items, final TimeFrame selectedTab, final long j, final long j2, final Function1<? super TimeFrame, Unit> onItemClick) {
        Intrinsics.checkNotNullParameter(entryPortfolioDetailLinearChartTimeFramesBinding, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(selectedTab, "selectedTab");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        TabView tabView = entryPortfolioDetailLinearChartTimeFramesBinding.timeFramesTabs;
        tabView.setSegmentItems(items);
        tabView.setSelectedTabItem(selectedTab);
        tabView.setActionOnClick(new Function1() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = PortfolioChartViewHolderCommons.setup$lambda$15$lambda$14(Function1.this, items, ((Integer) obj).intValue());
                return unit;
            }
        });
        ImageButton imageButton = entryPortfolioDetailLinearChartTimeFramesBinding.timeFramesCustomDates;
        Intrinsics.checkNotNull(imageButton);
        DSExtensionsKt.setUniconsIconAndHideIfEmpty(imageButton, HugeIcons.INSTANCE.getIcon("calendar-03"), 32, 10, R.color.InterfaceNeutralStrong);
        imageButton.setSelected(selectedTab instanceof TimeFrame.Custom);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioChartViewHolderCommons.setup$lambda$18$lambda$17(j, j2, selectedTab, onItemClick, entryPortfolioDetailLinearChartTimeFramesBinding, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$15$lambda$14(Function1 function1, List list, int i) {
        function1.invoke(list.get(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$18$lambda$17(long j, long j2, TimeFrame timeFrame, final Function1 function1, final EntryPortfolioDetailLinearChartTimeFramesBinding entryPortfolioDetailLinearChartTimeFramesBinding, View view) {
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons = INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        portfolioChartViewHolderCommons.showDateRangePicker(context, j, j2, timeFrame instanceof TimeFrame.Custom ? (TimeFrame.Custom) timeFrame : null, new Function2() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit;
                unit = PortfolioChartViewHolderCommons.setup$lambda$18$lambda$17$lambda$16(Function1.this, entryPortfolioDetailLinearChartTimeFramesBinding, ((Long) obj).longValue(), ((Long) obj2).longValue());
                return unit;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$18$lambda$17$lambda$16(Function1 function1, EntryPortfolioDetailLinearChartTimeFramesBinding entryPortfolioDetailLinearChartTimeFramesBinding, long j, long j2) {
        function1.invoke(new TimeFrame.Custom(j, j2));
        INSTANCE.onCustomDateConfirmed(entryPortfolioDetailLinearChartTimeFramesBinding);
        return Unit.INSTANCE;
    }

    public final void setupQuickActions(ComposeView composeView, final List<QuickActionUIModel<PortfolioCustomClickAction>> quickActions, final Function2<? super QuickActionUIModel.ClickAction<? extends PortfolioCustomClickAction>, ? super ITrackableEvent, Unit> onQuickActionClick, final Function1<? super List<QuickActionUIModel<PortfolioCustomClickAction>>, Unit> onShowCollapsedActions) {
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        Intrinsics.checkNotNullParameter(quickActions, "quickActions");
        Intrinsics.checkNotNullParameter(onQuickActionClick, "onQuickActionClick");
        Intrinsics.checkNotNullParameter(onShowCollapsedActions, "onShowCollapsedActions");
        if (!quickActions.isEmpty()) {
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-506415296, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = PortfolioChartViewHolderCommons.setupQuickActions$lambda$22$lambda$21(quickActions, onQuickActionClick, onShowCollapsedActions, (Composer) obj, ((Integer) obj2).intValue());
                    return unit;
                }
            }));
            composeView.setVisibility(0);
        } else {
            composeView.setVisibility(8);
            composeView.disposeComposition();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupQuickActions$lambda$22$lambda$21(final List list, final Function2 function2, final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C326@12365L181,326@12350L196:PortfolioChartViewHolderCommons.kt#cqgxww");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-506415296, i, -1, "com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons.setupQuickActions.<anonymous>.<anonymous> (PortfolioChartViewHolderCommons.kt:326)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1551864764, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = PortfolioChartViewHolderCommons.setupQuickActions$lambda$22$lambda$21$lambda$20(list, function2, function1, (Composer) obj, ((Integer) obj2).intValue());
                    return unit;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupQuickActions$lambda$22$lambda$21$lambda$20(final List list, final Function2 function2, final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C327@12403L125,327@12387L141:PortfolioChartViewHolderCommons.kt#cqgxww");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1551864764, i, -1, "com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons.setupQuickActions.<anonymous>.<anonymous>.<anonymous> (PortfolioChartViewHolderCommons.kt:327)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-756356452, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = PortfolioChartViewHolderCommons.setupQuickActions$lambda$22$lambda$21$lambda$20$lambda$19(list, function2, function1, (Composer) obj, ((Integer) obj2).intValue());
                    return unit;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupQuickActions$lambda$22$lambda$21$lambda$20$lambda$19(List list, Function2 function2, Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C328@12429L77:PortfolioChartViewHolderCommons.kt#cqgxww");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-756356452, i, -1, "com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons.setupQuickActions.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioChartViewHolderCommons.kt:328)");
            }
            QuickActionsSectionKt.QuickActionsSection(list, function2, function1, null, composer, 0, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private final void onCustomDateConfirmed(EntryPortfolioDetailLinearChartTimeFramesBinding entryPortfolioDetailLinearChartTimeFramesBinding) {
        entryPortfolioDetailLinearChartTimeFramesBinding.timeFramesTabs.setSelectedTabItem(null);
        entryPortfolioDetailLinearChartTimeFramesBinding.timeFramesCustomDates.setSelected(true);
    }

    private final void showDateRangePicker(Context context, long minDateMillis, long maxDateMillis, TimeFrame.Custom currentSelection, final Function2<? super Long, ? super Long, Unit> onConfirm) {
        FragmentManager supportFragmentManager;
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity == null || (supportFragmentManager = parentFragmentActivity.getSupportFragmentManager()) == null) {
            return;
        }
        MaterialDatePicker.Builder calendarConstraints = MaterialDatePicker.Builder.customDatePicker(new RangeDateSelector() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons$showDateRangePicker$1
            @Override // com.google.android.material.datepicker.RangeDateSelector, com.google.android.material.datepicker.DateSelector
            public void select(long selection) {
                Long l = getSelection().first;
                if (l != null && selection == l.longValue()) {
                    return;
                }
                super.select(selection);
            }
        }).setTheme(com.moneyfarm.R.style.MaterialDatePicker).setCalendarConstraints(new CalendarConstraints.Builder().setStart(minDateMillis).setEnd(maxDateMillis).setValidator(new DatePickerUtils.DateRangeValidator(minDateMillis, maxDateMillis)).build());
        if (currentSelection != null) {
            calendarConstraints.setSelection(new Pair(Long.valueOf(currentSelection.getStartDateMillis()), Long.valueOf(currentSelection.getEndDateMillis())));
        }
        MaterialDatePicker build = calendarConstraints.build();
        final Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit showDateRangePicker$lambda$27$lambda$25;
                showDateRangePicker$lambda$27$lambda$25 = PortfolioChartViewHolderCommons.showDateRangePicker$lambda$27$lambda$25(Function2.this, (Pair) obj);
                return showDateRangePicker$lambda$27$lambda$25;
            }
        };
        build.addOnPositiveButtonClickListener(new MaterialPickerOnPositiveButtonClickListener() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons$$ExternalSyntheticLambda2
            @Override // com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener
            public final void onPositiveButtonClick(Object obj) {
                Function1.this.invoke(obj);
            }
        });
        build.show(supportFragmentManager, "CustomDateRangePicker");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDateRangePicker$lambda$27$lambda$25(Function2 function2, Pair pair) {
        F first = pair.first;
        Intrinsics.checkNotNullExpressionValue(first, "first");
        S second = pair.second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        function2.invoke(first, second);
        return Unit.INSTANCE;
    }
}
