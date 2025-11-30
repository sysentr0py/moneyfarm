package com.moneyfarm.ui.common;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.MarkerImage;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.ChartUtils;
import com.moneyfarm.databinding.UiComponentLinearChartBinding;
import com.moneyfarm.ui.common.AbsLinearChart;
import com.moneyfarm.ui.common.ChartDateFormatType;
import com.moneyfarm.ui.common.LineChartDataSet;
import com.moneyfarm.ui.models.TimeFrame;
import com.moneyfarm.ui.tab.TabItemUi;
import com.moneyfarm.ui.tab.TabView;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsLinearChart.kt */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b'\u0018\u0000 P*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0002OPB3\b\u0007\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001c0 2\u0006\u0010!\u001a\u00020\u0018J\b\u0010\"\u001a\u00020\u001cH\u0002J\b\u0010#\u001a\u00020\u001cH\u0016J$\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010(\u001a\u00020\u0005H\u0002J#\u0010)\u001a\b\u0012\u0004\u0012\u00020*0%2\u0006\u0010+\u001a\u00028\u00002\u0006\u0010,\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010-J\u0015\u0010.\u001a\u00028\u00002\u0006\u0010+\u001a\u00028\u0000H&¢\u0006\u0002\u0010/J-\u00100\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u00018\u00002\u0006\u00103\u001a\u00020\u00052\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u001aH&¢\u0006\u0002\u00105J&\u00106\u001a\u00020\u001c2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u00107\u001a\u00020\u00182\u0006\u00104\u001a\u00020\u001aH\u0004J]\u00108\u001a\u00020\u001c2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u00107\u001a\u00020\u00182\b\b\u0002\u00109\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u001a2\b\u0010:\u001a\u0004\u0018\u00010;2\b\u0010<\u001a\u0004\u0018\u00010=2\b\u0010>\u001a\u0004\u0018\u00010=2\b\u0010?\u001a\u0004\u0018\u00010=H\u0004¢\u0006\u0002\u0010@J\u001f\u0010A\u001a\u00020\u001c2\b\u0010:\u001a\u0004\u0018\u00010;2\u0006\u0010B\u001a\u00020;H\u0002¢\u0006\u0002\u0010CJ%\u0010D\u001a\u00020\u001c2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0002\u0010EJ\u0012\u0010F\u001a\u00020\u001c2\b\u0010G\u001a\u0004\u0018\u00010HH\u0005J\u0016\u0010I\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020KJ\u000e\u0010M\u001a\u00020\u001c2\u0006\u0010N\u001a\u00020\u0011R\u0014\u0010\r\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@DX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lcom/moneyfarm/ui/common/AbsLinearChart;", "DataEntityType", "Lcom/moneyfarm/ui/common/AbsViewFrameViewSkeleton;", "Lcom/moneyfarm/databinding/UiComponentLinearChartBinding;", "skeletonLayoutRes", "", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "<init>", "(Ljava/lang/Integer;Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mBinding", "getMBinding", "()Lcom/moneyfarm/databinding/UiComponentLinearChartBinding;", "value", "", "mBlurEnabled", "getMBlurEnabled", "()Z", "setMBlurEnabled", "(Z)V", "mLastTimeFrame", "Lcom/moneyfarm/ui/models/TimeFrame;", "mChartDateFormatType", "Lcom/moneyfarm/ui/common/ChartDateFormatType;", "setupTimeFrames", "", "supportedTimeFrame", "", "onTimeFrameSelection", "Lkotlin/Function1;", "selectedTimeFrame", "initChart", "lineChartInitialization", "filterByDays", "", "Lcom/moneyfarm/ui/common/ChartDataSet;", "dataSets", "days", "getDummyDataEntities", "Lcom/github/mikephil/charting/data/Entry;", "lastItem", RRWebVideoEvent.JsonKeys.SIZE, "(Ljava/lang/Object;I)Ljava/util/List;", "getDummyDataEntity", "(Ljava/lang/Object;)Ljava/lang/Object;", "formatDate", "", "entity", "seriesSize", "chartDateFormatType", "(Ljava/lang/Object;ILcom/moneyfarm/ui/common/ChartDateFormatType;)Ljava/lang/CharSequence;", "filterByTimeFrame", "timeFrame", "updateDataSets", "visibilityWithEmptyData", "limitPrice", "", "timeStart", "", "timeEnd", "timeToClose", "(Ljava/util/List;Lcom/moneyfarm/ui/models/TimeFrame;ZLcom/moneyfarm/ui/common/ChartDateFormatType;Ljava/lang/Float;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "addLimitLine", "yMin", "(Ljava/lang/Float;F)V", "updateXAxis", "(Ljava/lang/Long;Ljava/lang/Long;)V", "setOnLinearChartValueSelectedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/moneyfarm/ui/common/AbsLinearChart$OnLinearChartValueSelectedListener;", "setNoDataText", "title", "", "subtitle", "showNoDataUI", "noData", "OnLinearChartValueSelectedListener", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class AbsLinearChart<DataEntityType> extends AbsViewFrameViewSkeleton<UiComponentLinearChartBinding> {
    public static final double LABEL_LATERAL_DISTANCE_PERCENTAGE = 0.1d;
    private final UiComponentLinearChartBinding mBinding;
    private boolean mBlurEnabled;
    private ChartDateFormatType mChartDateFormatType;
    private TimeFrame mLastTimeFrame;
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: AbsLinearChart.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bd\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ui/common/AbsLinearChart$OnLinearChartValueSelectedListener;", "", "onTapSelection", "", "entity", "onRelease", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public interface OnLinearChartValueSelectedListener {
        void onRelease();

        void onTapSelection(Object entity);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbsLinearChart(Context context) {
        this(null, context, null, 0, 13, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbsLinearChart(Integer num, Context context) {
        this(num, context, null, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbsLinearChart(Integer num, Context context, AttributeSet attributeSet) {
        this(num, context, attributeSet, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public abstract CharSequence formatDate(DataEntityType entity, int seriesSize, ChartDateFormatType chartDateFormatType);

    /* renamed from: getDummyDataEntity */
    public abstract DataEntityType getDummyDataEntity2(DataEntityType lastItem);

    public /* synthetic */ AbsLinearChart(Integer num, Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, context, (i2 & 4) != 0 ? null : attributeSet, (i2 & 8) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbsLinearChart(Integer num, Context context, AttributeSet attributeSet, int i) {
        super(num, context, attributeSet, i, r0);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentLinearChartBinding inflate = UiComponentLinearChartBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        UiComponentLinearChartBinding baseContentView = getBaseContentView();
        this.mBinding = baseContentView;
        this.mChartDateFormatType = ChartDateFormatType.MonthShortFormat.INSTANCE;
        initChart();
        LineChart lineChart = baseContentView.chart;
        MarkerImage markerImage = new MarkerImage(context, R.drawable.chart_handler_primary_main);
        if (ContextCompat.getDrawable(context, R.drawable.chart_handler_primary_main) != null) {
            markerImage.setOffset((-r11.getIntrinsicWidth()) / 2.0f, (-r11.getIntrinsicHeight()) / 2.0f);
        }
        lineChart.setMarker(markerImage);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final UiComponentLinearChartBinding getMBinding() {
        return this.mBinding;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean getMBlurEnabled() {
        return this.mBlurEnabled;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setMBlurEnabled(boolean z) {
        this.mBlurEnabled = z;
        this.mBinding.marketValue.setBlurSupport(this.mBlurEnabled);
        this.mBinding.netContribution.setBlurSupport(this.mBlurEnabled);
        this.mBinding.performanceValue.setBlurSupport(this.mBlurEnabled);
    }

    public final void setupTimeFrames(Set<? extends TimeFrame> supportedTimeFrame, final Function1<? super TimeFrame, Unit> onTimeFrameSelection, TimeFrame selectedTimeFrame) {
        Intrinsics.checkNotNullParameter(supportedTimeFrame, "supportedTimeFrame");
        Intrinsics.checkNotNullParameter(onTimeFrameSelection, "onTimeFrameSelection");
        Intrinsics.checkNotNullParameter(selectedTimeFrame, "selectedTimeFrame");
        this.mBinding.timeFilter.setVisibility(!supportedTimeFrame.isEmpty() ? 0 : 8);
        final List<? extends TabItemUi> list = CollectionsKt.toList(supportedTimeFrame);
        TabView tabView = this.mBinding.timeFrame;
        tabView.setSegmentItems(list);
        tabView.setSelectedTabItem(selectedTimeFrame);
        tabView.setActionOnClick(new Function1() { // from class: com.moneyfarm.ui.common.AbsLinearChart$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = AbsLinearChart.setupTimeFrames$lambda$1$lambda$0(Function1.this, list, ((Integer) obj).intValue());
                return unit;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupTimeFrames$lambda$1$lambda$0(Function1 function1, List list, int i) {
        function1.invoke(list.get(i));
        return Unit.INSTANCE;
    }

    private final void initChart() {
        showSkeleton();
        lineChartInitialization();
    }

    public void lineChartInitialization() {
        ChartUtils chartUtils = ChartUtils.INSTANCE;
        LineChart chart = this.mBinding.chart;
        Intrinsics.checkNotNullExpressionValue(chart, "chart");
        chartUtils.lineChartInitialization(chart);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<ChartDataSet> filterByDays(List<ChartDataSet> dataSets, int days) {
        ArrayList arrayList = new ArrayList();
        for (ChartDataSet chartDataSet : dataSets) {
            List<Entry> fullData = chartDataSet.getFullData();
            int i = 0;
            if (fullData.size() != days) {
                fullData = CollectionsKt.plus((Collection) getDummyDataEntities(fullData.get(0).getData(), days - fullData.size()), (Iterable) fullData);
            }
            List<Entry> list = fullData;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Entry entry = (Entry) obj;
                arrayList2.add(new Entry(i, entry.getY(), entry.getData()));
                i = i2;
            }
            arrayList.add(new ChartDataSet(arrayList2, chartDataSet.getLineColorRes(), chartDataSet.getHighlighted(), chartDataSet.getFillColorRes(), chartDataSet.getFillDrawable()));
        }
        return arrayList;
    }

    private final List<Entry> getDummyDataEntities(DataEntityType lastItem, int size) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < size; i++) {
            lastItem = getDummyDataEntity2(lastItem);
            arrayList.add(new Entry(i, 0.0f, lastItem));
        }
        CollectionsKt.reverse(arrayList);
        return arrayList;
    }

    public static /* synthetic */ CharSequence formatDate$default(AbsLinearChart absLinearChart, Object obj, int i, ChartDateFormatType chartDateFormatType, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatDate");
        }
        if ((i2 & 4) != 0) {
            chartDateFormatType = ChartDateFormatType.MonthShortFormat.INSTANCE;
        }
        return absLinearChart.formatDate(obj, i, chartDateFormatType);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void filterByTimeFrame(final List<ChartDataSet> dataSets, TimeFrame timeFrame, ChartDateFormatType chartDateFormatType) {
        Intrinsics.checkNotNullParameter(dataSets, "dataSets");
        Intrinsics.checkNotNullParameter(timeFrame, "timeFrame");
        Intrinsics.checkNotNullParameter(chartDateFormatType, "chartDateFormatType");
        List<ChartDataSet> list = dataSets;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((ChartDataSet) it.next()).getFullData().isEmpty()) {
                    this.mBinding.chart.setVisibility(0);
                    this.mBinding.timeFilter.setVisibility(0);
                    this.mBinding.date1.setVisibility(0);
                    this.mBinding.date2.setVisibility(0);
                    this.mBinding.date3.setVisibility(0);
                    if (Intrinsics.areEqual(this.mLastTimeFrame, timeFrame)) {
                        return;
                    }
                    this.mLastTimeFrame = timeFrame;
                    this.mChartDateFormatType = chartDateFormatType;
                    if (timeFrame == TimeFrame.Preset.ONE_DAY || timeFrame == TimeFrame.Preset.ONE_WEEK || timeFrame == TimeFrame.Preset.ONE_MONTH || timeFrame == TimeFrame.Preset.THREE_MONTHS || timeFrame == TimeFrame.Preset.SIX_MONTHS || timeFrame == TimeFrame.Preset.ONE_YEAR || timeFrame == TimeFrame.Preset.YTD) {
                        dataSets = filterByDays(dataSets, timeFrame.getDays());
                    } else if (timeFrame != TimeFrame.Preset.ALL && !(timeFrame instanceof TimeFrame.Custom)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.setDuration(500L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.moneyfarm.ui.common.AbsLinearChart$$ExternalSyntheticLambda5
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            AbsLinearChart.filterByTimeFrame$lambda$13$lambda$12(dataSets, this, valueAnimator);
                        }
                    });
                    ofFloat.start();
                    return;
                }
            }
        }
        this.mBinding.chart.setVisibility(8);
        this.mBinding.timeFilter.setVisibility(8);
        this.mBinding.date1.setVisibility(8);
        this.mBinding.date2.setVisibility(8);
        this.mBinding.date3.setVisibility(8);
        hideSkeleton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void filterByTimeFrame$lambda$13$lambda$12(List list, final AbsLinearChart absLinearChart, ValueAnimator it) {
        List emptyList;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        LineData lineData = new LineData();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final ChartDataSet chartDataSet = (ChartDataSet) obj;
            LineData lineData2 = (LineData) absLinearChart.mBinding.chart.getData();
            ILineDataSet iLineDataSet = lineData2 != null ? (ILineDataSet) lineData2.getDataSetByIndex(i) : null;
            LineDataSet lineDataSet = iLineDataSet instanceof LineDataSet ? (LineDataSet) iLineDataSet : null;
            if (lineDataSet == null || (emptyList = lineDataSet.getValues()) == null) {
                emptyList = CollectionsKt.emptyList();
            }
            List<Entry> fullData = chartDataSet.getFullData();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(fullData, 10));
            for (Entry entry : fullData) {
                Entry entry2 = (Entry) CollectionsKt.getOrNull(emptyList, i);
                float y = entry2 != null ? entry2.getY() : entry.getY();
                Entry entry3 = (Entry) CollectionsKt.getOrNull(emptyList, i);
                float x = entry3 != null ? entry3.getX() : entry.getX();
                arrayList.add(new Entry(x + ((entry.getX() - x) * floatValue), y + ((entry.getY() - y) * floatValue), entry.getData()));
            }
            Context context = absLinearChart.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            lineData.addDataSet(new LineChartDataSet(context, arrayList, null, new Function1() { // from class: com.moneyfarm.ui.common.AbsLinearChart$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Unit filterByTimeFrame$lambda$13$lambda$12$lambda$10$lambda$9;
                    filterByTimeFrame$lambda$13$lambda$12$lambda$10$lambda$9 = AbsLinearChart.filterByTimeFrame$lambda$13$lambda$12$lambda$10$lambda$9(ChartDataSet.this, (LineChartDataSet.LineChartDataSetConfig) obj2);
                    return filterByTimeFrame$lambda$13$lambda$12$lambda$10$lambda$9;
                }
            }));
            i = i2;
        }
        absLinearChart.mBinding.chart.setData(lineData);
        absLinearChart.mBinding.chart.notifyDataSetChanged();
        absLinearChart.mBinding.chart.refreshDrawableState();
        absLinearChart.mBinding.chart.invalidate();
        absLinearChart.post(new Runnable() { // from class: com.moneyfarm.ui.common.AbsLinearChart$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                AbsLinearChart.filterByTimeFrame$lambda$13$lambda$12$lambda$11(AbsLinearChart.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit filterByTimeFrame$lambda$13$lambda$12$lambda$10$lambda$9(ChartDataSet chartDataSet, LineChartDataSet.LineChartDataSetConfig LineChartDataSet) {
        Intrinsics.checkNotNullParameter(LineChartDataSet, "$this$LineChartDataSet");
        LineChartDataSet.setLineColorRes(chartDataSet.getLineColorRes());
        LineChartDataSet.setLineWidth(R.dimen.ChartLineWidth);
        LineChartDataSet.setHighlight(chartDataSet.getHighlighted());
        LineChartDataSet.setFillColorRes(chartDataSet.getFillColorRes());
        LineChartDataSet.setFillDrawable(chartDataSet.getFillDrawable());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void filterByTimeFrame$lambda$13$lambda$12$lambda$11(AbsLinearChart absLinearChart) {
        updateXAxis$default(absLinearChart, null, null, 3, null);
        absLinearChart.hideSkeleton();
    }

    public static /* synthetic */ void updateDataSets$default(AbsLinearChart absLinearChart, List list, TimeFrame timeFrame, boolean z, ChartDateFormatType chartDateFormatType, Float f, Long l, Long l2, Long l3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateDataSets");
        }
        if ((i & 4) != 0) {
            z = false;
        }
        absLinearChart.updateDataSets(list, timeFrame, z, chartDateFormatType, f, l, l2, l3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void updateDataSets(final List<ChartDataSet> dataSets, final TimeFrame timeFrame, boolean visibilityWithEmptyData, ChartDateFormatType chartDateFormatType, final Float limitPrice, final Long timeStart, final Long timeEnd, final Long timeToClose) {
        Intrinsics.checkNotNullParameter(dataSets, "dataSets");
        Intrinsics.checkNotNullParameter(timeFrame, "timeFrame");
        Intrinsics.checkNotNullParameter(chartDateFormatType, "chartDateFormatType");
        List<ChartDataSet> list = dataSets;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((ChartDataSet) it.next()).getFullData().isEmpty()) {
                    break;
                }
            }
        }
        if (!visibilityWithEmptyData) {
            this.mBinding.chart.setVisibility(8);
            this.mBinding.timeFilter.setVisibility(8);
            this.mBinding.date1.setVisibility(8);
            this.mBinding.date2.setVisibility(8);
            this.mBinding.date3.setVisibility(8);
            hideSkeleton();
            return;
        }
        this.mBinding.chart.setVisibility(0);
        this.mBinding.timeFilter.setVisibility(0);
        this.mBinding.date1.setVisibility(0);
        this.mBinding.date2.setVisibility(0);
        this.mBinding.date3.setVisibility(0);
        if (Intrinsics.areEqual(this.mLastTimeFrame, timeFrame)) {
            return;
        }
        this.mLastTimeFrame = timeFrame;
        this.mChartDateFormatType = chartDateFormatType;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(500L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.moneyfarm.ui.common.AbsLinearChart$$ExternalSyntheticLambda7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AbsLinearChart.updateDataSets$lambda$23$lambda$22(dataSets, this, limitPrice, timeToClose, timeFrame, timeStart, timeEnd, valueAnimator);
            }
        });
        ofFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateDataSets$lambda$23$lambda$22(List list, final AbsLinearChart absLinearChart, Float f, Long l, TimeFrame timeFrame, final Long l2, final Long l3, ValueAnimator it) {
        Float valueOf;
        List emptyList;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        LineData lineData = new LineData();
        List list2 = list;
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final ChartDataSet chartDataSet = (ChartDataSet) obj;
            LineData lineData2 = (LineData) absLinearChart.mBinding.chart.getData();
            ILineDataSet iLineDataSet = lineData2 != null ? (ILineDataSet) lineData2.getDataSetByIndex(i) : null;
            LineDataSet lineDataSet = iLineDataSet instanceof LineDataSet ? (LineDataSet) iLineDataSet : null;
            if (lineDataSet == null || (emptyList = lineDataSet.getValues()) == null) {
                emptyList = CollectionsKt.emptyList();
            }
            List<Entry> fullData = chartDataSet.getFullData();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(fullData, 10));
            for (Entry entry : fullData) {
                Entry entry2 = (Entry) CollectionsKt.getOrNull(emptyList, i);
                float y = entry2 != null ? entry2.getY() : entry.getY();
                Entry entry3 = (Entry) CollectionsKt.getOrNull(emptyList, i);
                float x = entry3 != null ? entry3.getX() : entry.getX();
                arrayList.add(new Entry(x + ((entry.getX() - x) * floatValue), y + ((entry.getY() - y) * floatValue), entry.getData()));
            }
            Context context = absLinearChart.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            lineData.addDataSet(new LineChartDataSet(context, arrayList, null, new Function1() { // from class: com.moneyfarm.ui.common.AbsLinearChart$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Unit updateDataSets$lambda$23$lambda$22$lambda$17$lambda$16;
                    updateDataSets$lambda$23$lambda$22$lambda$17$lambda$16 = AbsLinearChart.updateDataSets$lambda$23$lambda$22$lambda$17$lambda$16(ChartDataSet.this, (LineChartDataSet.LineChartDataSetConfig) obj2);
                    return updateDataSets$lambda$23$lambda$22$lambda$17$lambda$16;
                }
            }));
            i = i2;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList2, ((ChartDataSet) it2.next()).getFullData());
        }
        Iterator it3 = arrayList2.iterator();
        if (it3.hasNext()) {
            float y2 = ((Entry) it3.next()).getY();
            while (it3.hasNext()) {
                y2 = Math.min(y2, ((Entry) it3.next()).getY());
            }
            valueOf = Float.valueOf(y2);
        } else {
            valueOf = null;
        }
        absLinearChart.addLimitLine(f, valueOf != null ? valueOf.floatValue() : 0.0f);
        absLinearChart.mBinding.chart.setData(lineData);
        if (l != null) {
            long longValue = l.longValue();
            if (timeFrame == TimeFrame.Preset.ONE_DAY) {
                absLinearChart.mBinding.chart.getXAxis().setAxisMaximum(lineData.getXMax() + ((float) (longValue / 600000)));
            } else {
                absLinearChart.mBinding.chart.getXAxis().setAxisMaximum(lineData.getXMax());
            }
        }
        absLinearChart.mBinding.chart.notifyDataSetChanged();
        absLinearChart.mBinding.chart.refreshDrawableState();
        absLinearChart.mBinding.chart.invalidate();
        absLinearChart.post(new Runnable() { // from class: com.moneyfarm.ui.common.AbsLinearChart$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AbsLinearChart.updateDataSets$lambda$23$lambda$22$lambda$21(AbsLinearChart.this, l2, l3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateDataSets$lambda$23$lambda$22$lambda$17$lambda$16(ChartDataSet chartDataSet, LineChartDataSet.LineChartDataSetConfig LineChartDataSet) {
        Intrinsics.checkNotNullParameter(LineChartDataSet, "$this$LineChartDataSet");
        LineChartDataSet.setLineColorRes(chartDataSet.getLineColorRes());
        LineChartDataSet.setLineWidth(R.dimen.ChartLineWidth);
        LineChartDataSet.setHighlight(chartDataSet.getHighlighted());
        LineChartDataSet.setFillColorRes(chartDataSet.getFillColorRes());
        LineChartDataSet.setFillDrawable(chartDataSet.getFillDrawable());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateDataSets$lambda$23$lambda$22$lambda$21(AbsLinearChart absLinearChart, Long l, Long l2) {
        absLinearChart.updateXAxis(l, l2);
        absLinearChart.hideSkeleton();
    }

    private final void addLimitLine(Float limitPrice, float yMin) {
        if (limitPrice == null) {
            this.mBinding.chart.getAxisRight().removeAllLimitLines();
            this.mBinding.chart.getAxisRight().setAxisMinimum(yMin);
            return;
        }
        if (limitPrice.floatValue() < yMin) {
            yMin = limitPrice.floatValue();
        }
        LimitLine limitLine = new LimitLine(limitPrice.floatValue());
        limitLine.enableDashedLine(10.0f, 15.0f, 0.0f);
        limitLine.setLineWidth(2.0f);
        limitLine.setLineColor(ContextCompat.getColor(getContext(), com.moneyfarm.designSystem.R.color.InterfaceNeutralRegular));
        this.mBinding.chart.getAxisRight().removeAllLimitLines();
        this.mBinding.chart.getAxisRight().addLimitLine(limitLine);
        this.mBinding.chart.getAxisRight().setAxisMinimum(yMin);
    }

    static /* synthetic */ void updateXAxis$default(AbsLinearChart absLinearChart, Long l, Long l2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateXAxis");
        }
        if ((i & 1) != 0) {
            l = null;
        }
        if ((i & 2) != 0) {
            l2 = null;
        }
        absLinearChart.updateXAxis(l, l2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.github.mikephil.charting.data.Entry] */
    private final void updateXAxis(Long timeStart, Long timeEnd) {
        CharSequence formatDate;
        String str;
        CharSequence formatDate2;
        UiComponentLinearChartBinding uiComponentLinearChartBinding = this.mBinding;
        if (((LineData) uiComponentLinearChartBinding.chart.getData()) == null) {
            return;
        }
        int measuredWidth = (int) ((uiComponentLinearChartBinding.chart.getMeasuredWidth() * 0.1d) / 2);
        int entryCount = ((ILineDataSet) ((LineData) uiComponentLinearChartBinding.chart.getData()).getDataSetByIndex(0)).getEntryCount();
        double d = (entryCount - 1) * 0.1d;
        int i = entryCount / 2;
        double max = Math.max(r8, 0) * 0.9d;
        uiComponentLinearChartBinding.date1.setPadding(measuredWidth, 0, 0, 0);
        ILineDataSet iLineDataSet = (ILineDataSet) ((LineData) uiComponentLinearChartBinding.chart.getData()).getDataSetByIndex(0);
        if (iLineDataSet != null) {
            if (iLineDataSet.getEntryCount() > 0) {
                Object data = iLineDataSet.getEntryForIndex((int) d).getData();
                if (data == null) {
                    data = null;
                }
                CharSequence formatDate3 = formatDate(data, entryCount, this.mChartDateFormatType);
                if (timeEnd == null || (formatDate = formatDate(Long.valueOf(timeEnd.longValue()), entryCount, this.mChartDateFormatType)) == null) {
                    Object data2 = iLineDataSet.getEntryForIndex((int) max).getData();
                    if (data2 == null) {
                        data2 = null;
                    }
                    formatDate = formatDate(data2, entryCount, this.mChartDateFormatType);
                }
                if (timeStart != null && timeEnd != null) {
                    str = "date3";
                    formatDate2 = formatDate(Long.valueOf(timeStart.longValue() + ((timeEnd.longValue() - timeStart.longValue()) / 2)), entryCount, this.mChartDateFormatType);
                } else {
                    str = "date3";
                    Object data3 = iLineDataSet.getEntryForIndex(i).getData();
                    if (data3 == null) {
                        data3 = null;
                    }
                    formatDate2 = formatDate(data3, entryCount, this.mChartDateFormatType);
                }
                TextView date1 = uiComponentLinearChartBinding.date1;
                Intrinsics.checkNotNullExpressionValue(date1, "date1");
                updateXAxis$lambda$29$setDate(date1, formatDate3);
                TextView date2 = uiComponentLinearChartBinding.date2;
                Intrinsics.checkNotNullExpressionValue(date2, "date2");
                updateXAxis$lambda$29$setDate(date2, formatDate2);
                TextView textView = uiComponentLinearChartBinding.date3;
                Intrinsics.checkNotNullExpressionValue(textView, str);
                updateXAxis$lambda$29$setDate(textView, formatDate);
            }
        } else {
            TextView date12 = uiComponentLinearChartBinding.date1;
            Intrinsics.checkNotNullExpressionValue(date12, "date1");
            date12.setVisibility(8);
            TextView date22 = uiComponentLinearChartBinding.date2;
            Intrinsics.checkNotNullExpressionValue(date22, "date2");
            date22.setVisibility(8);
            TextView date3 = uiComponentLinearChartBinding.date3;
            Intrinsics.checkNotNullExpressionValue(date3, "date3");
            date3.setVisibility(8);
        }
        uiComponentLinearChartBinding.date3.setPadding(0, 0, measuredWidth, 0);
    }

    private static final void updateXAxis$lambda$29$setDate(TextView textView, CharSequence charSequence) {
        if (charSequence == null) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setOnLinearChartValueSelectedListener(final OnLinearChartValueSelectedListener listener) {
        this.mBinding.chart.setHighlightPerDragEnabled(listener != null);
        this.mBinding.chart.setHighlightPerTapEnabled(listener != null);
        this.mBinding.chart.setOnTouchListener(new View.OnTouchListener() { // from class: com.moneyfarm.ui.common.AbsLinearChart$$ExternalSyntheticLambda6
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean onLinearChartValueSelectedListener$lambda$30;
                onLinearChartValueSelectedListener$lambda$30 = AbsLinearChart.setOnLinearChartValueSelectedListener$lambda$30(AbsLinearChart.this, listener, view, motionEvent);
                return onLinearChartValueSelectedListener$lambda$30;
            }
        });
        this.mBinding.chart.setOnChartValueSelectedListener(new OnChartValueSelectedListener() { // from class: com.moneyfarm.ui.common.AbsLinearChart$setOnLinearChartValueSelectedListener$2
            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onNothingSelected() {
            }

            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onValueSelected(Entry e, Highlight h) {
                Object data = e != null ? e.getData() : null;
                Object obj = data != null ? data : null;
                if (obj == null) {
                    return;
                }
                AbsLinearChart.OnLinearChartValueSelectedListener onLinearChartValueSelectedListener = AbsLinearChart.OnLinearChartValueSelectedListener.this;
                if (onLinearChartValueSelectedListener != null) {
                    onLinearChartValueSelectedListener.onTapSelection(obj);
                }
                LineChart chart = this.getMBinding().chart;
                Intrinsics.checkNotNullExpressionValue(chart, "chart");
                isNotAttached.performHapticFeedback(chart);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setOnLinearChartValueSelectedListener$lambda$30(AbsLinearChart absLinearChart, OnLinearChartValueSelectedListener onLinearChartValueSelectedListener, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            Intrinsics.checkNotNull(view);
            isNotAttached.performHapticFeedback(view);
        } else if (action == 1 || action == 3) {
            view.getParent().requestDisallowInterceptTouchEvent(false);
            absLinearChart.mBinding.chart.highlightValue((Highlight) null, false);
            Intrinsics.checkNotNull(view);
            isNotAttached.performHapticFeedback(view);
            if (onLinearChartValueSelectedListener != null) {
                onLinearChartValueSelectedListener.onRelease();
            }
        }
        return false;
    }

    public final void setNoDataText(String title, String subtitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.mBinding.titleNoData.setText(title);
        this.mBinding.subtitleNoData.setText(subtitle);
    }

    public final void showNoDataUI(boolean noData) {
        LinearLayout noDataLayout = this.mBinding.noDataLayout;
        Intrinsics.checkNotNullExpressionValue(noDataLayout, "noDataLayout");
        noDataLayout.setVisibility(noData ? 0 : 8);
        ConstraintLayout chartLayout = this.mBinding.chartLayout;
        Intrinsics.checkNotNullExpressionValue(chartLayout, "chartLayout");
        chartLayout.setVisibility(noData ? 4 : 0);
    }
}
