package com.moneyfarm.ui.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moneyfarm.core.utils.ChartUtils;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.data.p002enum.PerformanceType;
import com.moneyfarm.data.publicApi.HistorySeries;
import com.moneyfarm.databinding.UiComponentLinearChartBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.extensions.TimeFrameExtKt;
import com.moneyfarm.ui.BlurTextView;
import com.moneyfarm.ui.common.AbsLinearChart;
import com.moneyfarm.ui.common.ChartDateFormatType;
import com.moneyfarm.ui.common.PerformanceLinearChartView;
import com.moneyfarm.ui.models.TimeFrame;
import defpackage.isNotAttached;
import io.sentry.Session;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PerformanceLinearChartView.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002<=B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJH\u0010\u0015\u001a\u00020\u00162\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u001eJ_\u0010!\u001a\u00020\u00162\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u00182\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\u0010'\u001a\u0004\u0018\u00010(2\b\b\u0002\u0010)\u001a\u00020\u001e¢\u0006\u0002\u0010*J\u0010\u0010+\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u0002H\u0016J\u0010\u0010-\u001a\u00020\u00162\b\u0010.\u001a\u0004\u0018\u00010/J\u001a\u00100\u001a\u00020\u00162\b\u00101\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J8\u00102\u001a\u00020\u00162\b\u00103\u001a\u0004\u0018\u00010\"2\b\u00104\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010)\u001a\u00020\u001eH\u0002J&\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u00010\u00022\u0006\u00108\u001a\u00020\b2\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0014\u0010;\u001a\u00020:*\u00020\u001b2\u0006\u00108\u001a\u00020\bH\u0002R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006>"}, d2 = {"Lcom/moneyfarm/ui/common/PerformanceLinearChartView;", "Lcom/moneyfarm/ui/common/AbsLinearChart;", "", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "skeletonLayoutRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;ILjava/lang/Integer;)V", "mPerformanceType", "Lcom/moneyfarm/data/enum/PerformanceType;", "value", "Lcom/moneyfarm/ui/common/PerformanceLinearChartView$OnPerformanceLinearChartListener;", "onPerformanceLinearChartListener", "getOnPerformanceLinearChartListener", "()Lcom/moneyfarm/ui/common/PerformanceLinearChartView$OnPerformanceLinearChartListener;", "setOnPerformanceLinearChartListener", "(Lcom/moneyfarm/ui/common/PerformanceLinearChartView$OnPerformanceLinearChartListener;)V", "setParams", "", "items", "", "Lcom/moneyfarm/data/publicApi/HistorySeries;", "timeFrame", "Lcom/moneyfarm/ui/models/TimeFrame;", "performanceType", "blurTexts", "", "showPerformance", "fillWithGradients", "setParamsHistoryMarketPrice", "Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;", "limitPrice", "", "previousPrice", "Ljava/math/BigDecimal;", "closedAt", "Ljava/util/Date;", "isMarkerClose", "(Ljava/util/List;Ljava/lang/Float;Ljava/math/BigDecimal;Lcom/moneyfarm/ui/models/TimeFrame;Lcom/moneyfarm/data/enum/PerformanceType;ZLjava/util/Date;Z)V", "getDummyDataEntity", "lastItem", "setOnClickPerformanceTypeChange", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "formatHistorySeries", "historySeries", "formatHistoryMarketPrice", "historyMarketPrice", "startValue", "formatDate", "", "entity", "seriesSize", "chartDateFormatType", "Lcom/moneyfarm/ui/common/ChartDateFormatType;", "toChartDateFormat", "Companion", "OnPerformanceLinearChartListener", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class PerformanceLinearChartView extends AbsLinearChart<Object> {
    private PerformanceType mPerformanceType;
    private OnPerformanceLinearChartListener onPerformanceLinearChartListener;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PerformanceLinearChartView.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PerformanceType.values().length];
            try {
                iArr[PerformanceType.MoneyWeighted.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PerformanceType.TimeWeighted.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerformanceLinearChartView(Context context) {
        this(context, null, 0, null, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerformanceLinearChartView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerformanceLinearChartView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PerformanceLinearChartView(Context context, AttributeSet attributeSet, int i, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : num);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerformanceLinearChartView(Context context, AttributeSet attributeSet, int i, Integer num) {
        super(num, context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.onPerformanceLinearChartListener = new OnPerformanceLinearChartListener() { // from class: com.moneyfarm.ui.common.PerformanceLinearChartView$onPerformanceLinearChartListener$1
        };
        UiComponentLinearChartBinding mBinding = getMBinding();
        mBinding.chart.getAxisRight().setValueFormatter(Companion.toRightAxisValueFormatter(this.onPerformanceLinearChartListener));
        mBinding.netContributionLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13931getHeadlineFiguresNetContributionsJxLJQgU(), new MfSParam[0]));
    }

    public final OnPerformanceLinearChartListener getOnPerformanceLinearChartListener() {
        return this.onPerformanceLinearChartListener;
    }

    public final void setOnPerformanceLinearChartListener(OnPerformanceLinearChartListener value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.onPerformanceLinearChartListener = value;
        getMBinding().chart.getAxisRight().setValueFormatter(Companion.toRightAxisValueFormatter(value));
    }

    public static /* synthetic */ void setParams$default(PerformanceLinearChartView performanceLinearChartView, List list, TimeFrame timeFrame, PerformanceType performanceType, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setParams");
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            z2 = true;
        }
        if ((i & 32) != 0) {
            z3 = false;
        }
        performanceLinearChartView.setParams(list, timeFrame, performanceType, z, z2, z3);
    }

    public final void setParams(final List<HistorySeries> items, TimeFrame timeFrame, PerformanceType performanceType, boolean blurTexts, final boolean showPerformance, boolean fillWithGradients) {
        List<Entry> emptyList;
        List<Entry> emptyList2;
        GradientFillDrawable gradientFillDrawable;
        GradientFillDrawable gradientFillDrawable2;
        HistorySeries[] historySeriesArr;
        Intrinsics.checkNotNullParameter(timeFrame, "timeFrame");
        getMBinding().marketValueLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13944getHeadlineFiguresTotalMarketValueJxLJQgU(), new MfSParam[0]));
        setMBlurEnabled(blurTexts);
        this.mPerformanceType = performanceType;
        if (showPerformance) {
            ChartUtils chartUtils = ChartUtils.INSTANCE;
            if (items == null || (historySeriesArr = (HistorySeries[]) items.toArray(new HistorySeries[0])) == null) {
                historySeriesArr = new HistorySeries[0];
            }
            Pair<List<Entry>, List<Entry>> mapHistorySeriesToEntry = chartUtils.mapHistorySeriesToEntry(historySeriesArr);
            emptyList = mapHistorySeriesToEntry.getFirst();
            emptyList2 = mapHistorySeriesToEntry.getSecond();
        } else {
            emptyList = CollectionsKt.emptyList();
            emptyList2 = CollectionsKt.emptyList();
        }
        List<Entry> list = emptyList2;
        ChartDataSet[] chartDataSetArr = new ChartDataSet[2];
        int i = R.color.ChartSecondaryMain;
        if (fillWithGradients) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            gradientFillDrawable = new GradientFillDrawable(context, R.color.ChartSecondaryChild01);
        } else {
            gradientFillDrawable = null;
        }
        chartDataSetArr[0] = new ChartDataSet(list, i, false, null, gradientFillDrawable, 8, null);
        int i2 = R.color.ChartPrimaryMain;
        if (fillWithGradients) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            gradientFillDrawable2 = new GradientFillDrawable(context2, R.color.ChartPrimaryChild01);
        } else {
            gradientFillDrawable2 = null;
        }
        chartDataSetArr[1] = new ChartDataSet(emptyList, i2, true, null, gradientFillDrawable2, 8, null);
        super.filterByTimeFrame(CollectionsKt.listOf((Object[]) chartDataSetArr), timeFrame, toChartDateFormat(timeFrame, items != null ? items.size() : 0));
        formatHistorySeries(items != null ? (HistorySeries) CollectionsKt.lastOrNull((List) items) : null, showPerformance);
        setOnLinearChartValueSelectedListener(new AbsLinearChart.OnLinearChartValueSelectedListener() { // from class: com.moneyfarm.ui.common.PerformanceLinearChartView$setParams$1
            @Override // com.moneyfarm.ui.common.AbsLinearChart.OnLinearChartValueSelectedListener
            public void onTapSelection(Object entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                PerformanceLinearChartView.this.formatHistorySeries(entity instanceof HistorySeries ? (HistorySeries) entity : null, showPerformance);
            }

            @Override // com.moneyfarm.ui.common.AbsLinearChart.OnLinearChartValueSelectedListener
            public void onRelease() {
                PerformanceLinearChartView performanceLinearChartView = PerformanceLinearChartView.this;
                List<HistorySeries> list2 = items;
                performanceLinearChartView.formatHistorySeries(list2 != null ? (HistorySeries) CollectionsKt.lastOrNull((List) list2) : null, showPerformance);
            }
        });
    }

    public static /* synthetic */ void setParamsHistoryMarketPrice$default(PerformanceLinearChartView performanceLinearChartView, List list, Float f, BigDecimal bigDecimal, TimeFrame timeFrame, PerformanceType performanceType, boolean z, Date date, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setParamsHistoryMarketPrice");
        }
        if ((i & 32) != 0) {
            z = false;
        }
        if ((i & 128) != 0) {
            z2 = false;
        }
        performanceLinearChartView.setParamsHistoryMarketPrice(list, f, bigDecimal, timeFrame, performanceType, z, date, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setParamsHistoryMarketPrice(final List<HistoryMarketPriceEntity> items, Float limitPrice, final BigDecimal previousPrice, final TimeFrame timeFrame, PerformanceType performanceType, boolean blurTexts, Date closedAt, boolean isMarkerClose) {
        Long l;
        HistoryMarketPriceEntity historyMarketPriceEntity;
        Long date;
        HistoryMarketPriceEntity historyMarketPriceEntity2;
        Long date2;
        HistoryMarketPriceEntity historyMarketPriceEntity3;
        HistoryMarketPriceEntity historyMarketPriceEntity4;
        Intrinsics.checkNotNullParameter(timeFrame, "timeFrame");
        getMBinding().marketValueLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15247getPortfolioAssetsInstrumentPriceJxLJQgU(), new MfSParam[0]));
        setMBlurEnabled(blurTexts);
        this.mPerformanceType = performanceType;
        List<Entry> mapHistoryMarketPriceSeriesToEntry = ChartUtils.INSTANCE.mapHistoryMarketPriceSeriesToEntry(items == null ? CollectionsKt.emptyList() : items);
        Long date3 = (items == null || (historyMarketPriceEntity4 = (HistoryMarketPriceEntity) CollectionsKt.firstOrNull((List) items)) == null) ? null : historyMarketPriceEntity4.getDate();
        Long date4 = (items == null || (historyMarketPriceEntity3 = (HistoryMarketPriceEntity) CollectionsKt.lastOrNull((List) items)) == null) ? null : historyMarketPriceEntity3.getDate();
        if (closedAt != null) {
            date = Long.valueOf(closedAt.getTime());
        } else {
            if (items == null || (historyMarketPriceEntity = (HistoryMarketPriceEntity) CollectionsKt.lastOrNull((List) items)) == null) {
                l = null;
                if (closedAt != null) {
                    date4 = Long.valueOf(closedAt.getTime() - ((items == null || (historyMarketPriceEntity2 = (HistoryMarketPriceEntity) CollectionsKt.lastOrNull((List) items)) == null || (date2 = historyMarketPriceEntity2.getDate()) == null) ? closedAt.getTime() : date2.longValue()));
                }
                Long l2 = date4;
                int i = R.color.ChartPrimaryMain;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                super.updateDataSets(CollectionsKt.listOf(new ChartDataSet(mapHistoryMarketPriceSeriesToEntry, i, true, null, new GradientFillDrawable(context, R.color.ChartPrimaryChild01), 8, null)), timeFrame, true, toChartDateFormat(timeFrame, items != null ? items.size() : 0), limitPrice, date3, l, l2);
                formatHistoryMarketPrice(items == null ? (HistoryMarketPriceEntity) CollectionsKt.lastOrNull((List) items) : null, items != null ? (HistoryMarketPriceEntity) CollectionsKt.firstOrNull((List) items) : null, previousPrice, timeFrame, isMarkerClose);
                setOnLinearChartValueSelectedListener(new AbsLinearChart.OnLinearChartValueSelectedListener() { // from class: com.moneyfarm.ui.common.PerformanceLinearChartView$setParamsHistoryMarketPrice$1
                    @Override // com.moneyfarm.ui.common.AbsLinearChart.OnLinearChartValueSelectedListener
                    public void onTapSelection(Object entity) {
                        Intrinsics.checkNotNullParameter(entity, "entity");
                        PerformanceLinearChartView performanceLinearChartView = PerformanceLinearChartView.this;
                        HistoryMarketPriceEntity historyMarketPriceEntity5 = entity instanceof HistoryMarketPriceEntity ? (HistoryMarketPriceEntity) entity : null;
                        List<HistoryMarketPriceEntity> list = items;
                        PerformanceLinearChartView.formatHistoryMarketPrice$default(performanceLinearChartView, historyMarketPriceEntity5, list != null ? (HistoryMarketPriceEntity) CollectionsKt.firstOrNull((List) list) : null, previousPrice, timeFrame, false, 16, null);
                    }

                    @Override // com.moneyfarm.ui.common.AbsLinearChart.OnLinearChartValueSelectedListener
                    public void onRelease() {
                        PerformanceLinearChartView performanceLinearChartView = PerformanceLinearChartView.this;
                        List<HistoryMarketPriceEntity> list = items;
                        HistoryMarketPriceEntity historyMarketPriceEntity5 = list != null ? (HistoryMarketPriceEntity) CollectionsKt.lastOrNull((List) list) : null;
                        List<HistoryMarketPriceEntity> list2 = items;
                        PerformanceLinearChartView.formatHistoryMarketPrice$default(performanceLinearChartView, historyMarketPriceEntity5, list2 != null ? (HistoryMarketPriceEntity) CollectionsKt.firstOrNull((List) list2) : null, previousPrice, timeFrame, false, 16, null);
                    }
                });
            }
            date = historyMarketPriceEntity.getDate();
        }
        l = date;
        if (closedAt != null) {
        }
        Long l22 = date4;
        int i2 = R.color.ChartPrimaryMain;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        super.updateDataSets(CollectionsKt.listOf(new ChartDataSet(mapHistoryMarketPriceSeriesToEntry, i2, true, null, new GradientFillDrawable(context2, R.color.ChartPrimaryChild01), 8, null)), timeFrame, true, toChartDateFormat(timeFrame, items != null ? items.size() : 0), limitPrice, date3, l, l22);
        formatHistoryMarketPrice(items == null ? (HistoryMarketPriceEntity) CollectionsKt.lastOrNull((List) items) : null, items != null ? (HistoryMarketPriceEntity) CollectionsKt.firstOrNull((List) items) : null, previousPrice, timeFrame, isMarkerClose);
        setOnLinearChartValueSelectedListener(new AbsLinearChart.OnLinearChartValueSelectedListener() { // from class: com.moneyfarm.ui.common.PerformanceLinearChartView$setParamsHistoryMarketPrice$1
            @Override // com.moneyfarm.ui.common.AbsLinearChart.OnLinearChartValueSelectedListener
            public void onTapSelection(Object entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                PerformanceLinearChartView performanceLinearChartView = PerformanceLinearChartView.this;
                HistoryMarketPriceEntity historyMarketPriceEntity5 = entity instanceof HistoryMarketPriceEntity ? (HistoryMarketPriceEntity) entity : null;
                List<HistoryMarketPriceEntity> list = items;
                PerformanceLinearChartView.formatHistoryMarketPrice$default(performanceLinearChartView, historyMarketPriceEntity5, list != null ? (HistoryMarketPriceEntity) CollectionsKt.firstOrNull((List) list) : null, previousPrice, timeFrame, false, 16, null);
            }

            @Override // com.moneyfarm.ui.common.AbsLinearChart.OnLinearChartValueSelectedListener
            public void onRelease() {
                PerformanceLinearChartView performanceLinearChartView = PerformanceLinearChartView.this;
                List<HistoryMarketPriceEntity> list = items;
                HistoryMarketPriceEntity historyMarketPriceEntity5 = list != null ? (HistoryMarketPriceEntity) CollectionsKt.lastOrNull((List) list) : null;
                List<HistoryMarketPriceEntity> list2 = items;
                PerformanceLinearChartView.formatHistoryMarketPrice$default(performanceLinearChartView, historyMarketPriceEntity5, list2 != null ? (HistoryMarketPriceEntity) CollectionsKt.firstOrNull((List) list2) : null, previousPrice, timeFrame, false, 16, null);
            }
        });
    }

    @Override // com.moneyfarm.ui.common.AbsLinearChart
    /* renamed from: getDummyDataEntity, reason: merged with bridge method [inline-methods] */
    public Object getDummyDataEntity2(Object lastItem) {
        Intrinsics.checkNotNullParameter(lastItem, "lastItem");
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        HistorySeries historySeries = lastItem instanceof HistorySeries ? (HistorySeries) lastItem : null;
        Date parseServerDate = mfStringUtils.parseServerDate(historySeries != null ? historySeries.getDate() : null);
        return new HistorySeries(MfStringUtils.INSTANCE.formatServerDate(parseServerDate != null ? isNotAttached.previousDate(parseServerDate) : null), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d));
    }

    public final void setOnClickPerformanceTypeChange(View.OnClickListener listener) {
        if (listener == null) {
            getMBinding().performanceTypeDashedLine.setVisibility(8);
        } else {
            getMBinding().performanceTypeDashedLine.setVisibility(0);
            CustomizationUtils.INSTANCE.setAlphaSelector(getMBinding().performanceType);
        }
        getMBinding().performanceType.setOnClickListener(listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void formatHistorySeries(HistorySeries historySeries, boolean showPerformance) {
        String m13936getHeadlineFiguresPerformanceKindMoneyJxLJQgU;
        if (historySeries == null) {
            historySeries = new HistorySeries("", Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d));
        }
        if (showPerformance) {
            TextView textView = getMBinding().performanceType;
            MfS.Companion companion = MfS.INSTANCE;
            PerformanceType performanceType = this.mPerformanceType;
            int i = performanceType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[performanceType.ordinal()];
            if (i == 1) {
                m13936getHeadlineFiguresPerformanceKindMoneyJxLJQgU = MfSSmithersKey.INSTANCE.m13936getHeadlineFiguresPerformanceKindMoneyJxLJQgU();
            } else if (i == 2) {
                m13936getHeadlineFiguresPerformanceKindMoneyJxLJQgU = MfSSmithersKey.INSTANCE.m13937getHeadlineFiguresPerformanceKindTimeJxLJQgU();
            } else {
                m13936getHeadlineFiguresPerformanceKindMoneyJxLJQgU = MfSSmithersKey.INSTANCE.m13935getHeadlineFiguresPerformanceJxLJQgU();
            }
            textView.setText(companion.m12700smithersCeaDx_A(m13936getHeadlineFiguresPerformanceKindMoneyJxLJQgU, new MfSParam[0]));
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(0);
            BlurTextView blurTextView = getMBinding().performanceValue;
            ViewUtils.Companion companion2 = ViewUtils.INSTANCE;
            Double performance = historySeries.getPerformance(this.mPerformanceType);
            Intrinsics.checkNotNull(blurTextView);
            companion2.setPerformance(performance, blurTextView, true);
            blurTextView.setVisibility(0);
        } else {
            TextView performanceType2 = getMBinding().performanceType;
            Intrinsics.checkNotNullExpressionValue(performanceType2, "performanceType");
            performanceType2.setVisibility(8);
            BlurTextView performanceValue = getMBinding().performanceValue;
            Intrinsics.checkNotNullExpressionValue(performanceValue, "performanceValue");
            performanceValue.setVisibility(8);
        }
        getMBinding().performancePriceValue.setVisibility(8);
        getMBinding().marketValue.setText(this.onPerformanceLinearChartListener.formatHeadingPriceValue(new BigDecimal(historySeries.getMarketValue())), Boolean.valueOf(getMBlurEnabled()));
        getMBinding().netContribution.setText(this.onPerformanceLinearChartListener.formatHeadingPriceValue(new BigDecimal(historySeries.getNetContribution())), Boolean.valueOf(getMBlurEnabled()));
        TextView textView2 = getMBinding().selectedDate;
        String performanceChartDate = MfStringUtils.INSTANCE.getPerformanceChartDate(historySeries.getDate());
        if (performanceChartDate.length() == 0) {
            performanceChartDate = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13239getCommonDateYesterdayJxLJQgU(), new MfSParam[0]).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(performanceChartDate, "toUpperCase(...)");
        }
        textView2.setText(performanceChartDate);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void formatHistoryMarketPrice$default(PerformanceLinearChartView performanceLinearChartView, HistoryMarketPriceEntity historyMarketPriceEntity, HistoryMarketPriceEntity historyMarketPriceEntity2, BigDecimal bigDecimal, TimeFrame timeFrame, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatHistoryMarketPrice");
        }
        if ((i & 16) != 0) {
            z = false;
        }
        performanceLinearChartView.formatHistoryMarketPrice(historyMarketPriceEntity, historyMarketPriceEntity2, bigDecimal, timeFrame, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a8, code lost:
    
        if (r3 == null) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void formatHistoryMarketPrice(HistoryMarketPriceEntity historyMarketPrice, HistoryMarketPriceEntity startValue, BigDecimal previousPrice, TimeFrame timeFrame, boolean isMarkerClose) {
        String m13936getHeadlineFiguresPerformanceKindMoneyJxLJQgU;
        BigDecimal price;
        Number number;
        String str;
        Long date;
        Long date2;
        BigDecimal abs;
        BigDecimal price2;
        UiComponentLinearChartBinding mBinding = getMBinding();
        TextView textView = mBinding.performanceType;
        MfS.Companion companion = MfS.INSTANCE;
        PerformanceType performanceType = this.mPerformanceType;
        int i = performanceType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[performanceType.ordinal()];
        if (i == 1) {
            m13936getHeadlineFiguresPerformanceKindMoneyJxLJQgU = MfSSmithersKey.INSTANCE.m13936getHeadlineFiguresPerformanceKindMoneyJxLJQgU();
        } else if (i == 2) {
            m13936getHeadlineFiguresPerformanceKindMoneyJxLJQgU = MfSSmithersKey.INSTANCE.m13937getHeadlineFiguresPerformanceKindTimeJxLJQgU();
        } else {
            m13936getHeadlineFiguresPerformanceKindMoneyJxLJQgU = MfSSmithersKey.INSTANCE.m13935getHeadlineFiguresPerformanceJxLJQgU();
        }
        textView.setText(companion.m12700smithersCeaDx_A(m13936getHeadlineFiguresPerformanceKindMoneyJxLJQgU, new MfSParam[0]));
        Date date3 = null;
        if (timeFrame == TimeFrame.Preset.ONE_DAY) {
            price = previousPrice;
        } else {
            if (timeFrame != TimeFrame.Preset.ONE_WEEK && timeFrame != TimeFrame.Preset.ONE_MONTH && timeFrame != TimeFrame.Preset.THREE_MONTHS && timeFrame != TimeFrame.Preset.SIX_MONTHS && timeFrame != TimeFrame.Preset.ONE_YEAR && timeFrame != TimeFrame.Preset.ALL && timeFrame != TimeFrame.Preset.YTD && !(timeFrame instanceof TimeFrame.Custom)) {
                throw new NoWhenBranchMatchedException();
            }
            price = startValue != null ? startValue.getPrice() : null;
        }
        BigDecimal subtract = (price == null || historyMarketPrice == null || (price2 = historyMarketPrice.getPrice()) == null) ? null : price2.subtract(price);
        if (price != null && (abs = price.abs()) != null) {
            if (abs.doubleValue() == 0.0d) {
                number = 0;
            } else {
                number = subtract != null ? subtract.divide(abs, MathContext.DECIMAL128) : null;
            }
        }
        number = 0;
        String formatHeadingPriceValue = this.onPerformanceLinearChartListener.formatHeadingPriceValue(subtract);
        mBinding.marketValue.setText(this.onPerformanceLinearChartListener.formatHeadingPriceValue(historyMarketPrice != null ? historyMarketPrice.getPrice() : null), Boolean.valueOf(getMBlurEnabled()));
        TextView netContributionLabel = mBinding.netContributionLabel;
        Intrinsics.checkNotNullExpressionValue(netContributionLabel, "netContributionLabel");
        netContributionLabel.setVisibility(4);
        ImageView netContributionLegend = mBinding.netContributionLegend;
        Intrinsics.checkNotNullExpressionValue(netContributionLegend, "netContributionLegend");
        netContributionLegend.setVisibility(4);
        BlurTextView netContribution = mBinding.netContribution;
        Intrinsics.checkNotNullExpressionValue(netContribution, "netContribution");
        netContribution.setVisibility(4);
        TextView performanceType2 = mBinding.performanceType;
        Intrinsics.checkNotNullExpressionValue(performanceType2, "performanceType");
        performanceType2.setVisibility(0);
        ImageView performanceTypeDashedLine = mBinding.performanceTypeDashedLine;
        Intrinsics.checkNotNullExpressionValue(performanceTypeDashedLine, "performanceTypeDashedLine");
        performanceTypeDashedLine.setVisibility(0);
        BlurTextView performanceValue = mBinding.performanceValue;
        Intrinsics.checkNotNullExpressionValue(performanceValue, "performanceValue");
        performanceValue.setVisibility(0);
        BlurTextView performancePriceValue = mBinding.performancePriceValue;
        Intrinsics.checkNotNullExpressionValue(performancePriceValue, "performancePriceValue");
        performancePriceValue.setVisibility(0);
        TextView textView2 = mBinding.selectedDate;
        if (timeFrame == TimeFrame.Preset.ONE_DAY || timeFrame == TimeFrame.Preset.ONE_WEEK) {
            MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
            if (historyMarketPrice != null && (date = historyMarketPrice.getDate()) != null) {
                date3 = new Date(date.longValue());
            }
            String performanceChartDateIntraday = mfStringUtils.getPerformanceChartDateIntraday(date3);
            if (performanceChartDateIntraday.length() == 0) {
                performanceChartDateIntraday = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13239getCommonDateYesterdayJxLJQgU(), new MfSParam[0]).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(performanceChartDateIntraday, "toUpperCase(...)");
            }
            str = performanceChartDateIntraday;
        } else {
            if (timeFrame != TimeFrame.Preset.ONE_MONTH && timeFrame != TimeFrame.Preset.THREE_MONTHS && timeFrame != TimeFrame.Preset.SIX_MONTHS && timeFrame != TimeFrame.Preset.ONE_YEAR && timeFrame != TimeFrame.Preset.ALL && timeFrame != TimeFrame.Preset.YTD && !(timeFrame instanceof TimeFrame.Custom)) {
                throw new NoWhenBranchMatchedException();
            }
            MfStringUtils mfStringUtils2 = MfStringUtils.INSTANCE;
            if (historyMarketPrice != null && (date2 = historyMarketPrice.getDate()) != null) {
                date3 = new Date(date2.longValue());
            }
            String performanceChartDate = mfStringUtils2.getPerformanceChartDate(date3);
            if (performanceChartDate.length() == 0) {
                performanceChartDate = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13239getCommonDateYesterdayJxLJQgU(), new MfSParam[0]).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(performanceChartDate, "toUpperCase(...)");
            }
            str = performanceChartDate;
        }
        textView2.setText(str);
        ConstraintLayout dataLayout = mBinding.dataLayout;
        Intrinsics.checkNotNullExpressionValue(dataLayout, "dataLayout");
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(dataLayout);
        constraintSet.connect(com.moneyfarm.R.id.performanceType, 3, com.moneyfarm.R.id.selectedDate, 3, 0);
        constraintSet.applyTo(dataLayout);
        TextView marketValueLabel = mBinding.marketValueLabel;
        Intrinsics.checkNotNullExpressionValue(marketValueLabel, "marketValueLabel");
        marketValueLabel.setVisibility(8);
        ImageView marketValueLegend = mBinding.marketValueLegend;
        Intrinsics.checkNotNullExpressionValue(marketValueLegend, "marketValueLegend");
        marketValueLegend.setVisibility(8);
        ViewUtils.Companion companion2 = ViewUtils.INSTANCE;
        double doubleValue = number.doubleValue();
        BlurTextView performanceValue2 = getMBinding().performanceValue;
        Intrinsics.checkNotNullExpressionValue(performanceValue2, "performanceValue");
        BlurTextView blurTextView = performanceValue2;
        BlurTextView performancePriceValue2 = getMBinding().performancePriceValue;
        Intrinsics.checkNotNullExpressionValue(performancePriceValue2, "performancePriceValue");
        companion2.setPerformanceAndPrice(doubleValue, formatHeadingPriceValue, blurTextView, performancePriceValue2, true);
        mBinding.performanceType.setText(MfS.INSTANCE.m12700smithersCeaDx_A(TimeFrameExtKt.performanceLabel(timeFrame, isMarkerClose), new MfSParam[0]));
    }

    @Override // com.moneyfarm.ui.common.AbsLinearChart
    public CharSequence formatDate(Object entity, int seriesSize, ChartDateFormatType chartDateFormatType) {
        Date date;
        String str = null;
        if (entity == null) {
            return null;
        }
        if (entity instanceof HistorySeries) {
            date = MfStringUtils.INSTANCE.parseServerDate(((HistorySeries) entity).getDate());
        } else if (entity instanceof HistoryMarketPriceEntity) {
            Long date2 = ((HistoryMarketPriceEntity) entity).getDate();
            if (date2 != null) {
                date = new Date(date2.longValue());
            }
            date = null;
        } else {
            if (entity instanceof Long) {
                date = new Date(((Number) entity).longValue());
            }
            date = null;
        }
        if (date != null) {
            if (chartDateFormatType == null) {
                chartDateFormatType = ChartDateFormatType.MonthShortFormat.INSTANCE;
            }
            str = chartDateFormatType.formatDate(date);
        }
        return str;
    }

    private final ChartDateFormatType toChartDateFormat(TimeFrame timeFrame, int i) {
        if (timeFrame == TimeFrame.Preset.ONE_MONTH || timeFrame == TimeFrame.Preset.THREE_MONTHS || timeFrame == TimeFrame.Preset.SIX_MONTHS || timeFrame == TimeFrame.Preset.ONE_YEAR || timeFrame == TimeFrame.Preset.YTD) {
            return ChartDateFormatType.MonthShortFormat.INSTANCE;
        }
        if (timeFrame == TimeFrame.Preset.ALL || (timeFrame instanceof TimeFrame.Custom)) {
            return i <= 365 ? ChartDateFormatType.MonthShortFormat.INSTANCE : ChartDateFormatType.YearShortFormat.INSTANCE;
        }
        if (timeFrame == TimeFrame.Preset.ONE_DAY) {
            return ChartDateFormatType.HourShortFormat.INSTANCE;
        }
        if (timeFrame == TimeFrame.Preset.ONE_WEEK) {
            return i <= 1 ? ChartDateFormatType.HourShortFormat.INSTANCE : ChartDateFormatType.MonthShortFormat.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* compiled from: PerformanceLinearChartView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/ui/common/PerformanceLinearChartView$Companion;", "", "<init>", "()V", "toRightAxisValueFormatter", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "Lcom/moneyfarm/ui/common/PerformanceLinearChartView$OnPerformanceLinearChartListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ValueFormatter toRightAxisValueFormatter(final OnPerformanceLinearChartListener onPerformanceLinearChartListener) {
            Intrinsics.checkNotNullParameter(onPerformanceLinearChartListener, "<this>");
            return new ValueFormatter() { // from class: com.moneyfarm.ui.common.PerformanceLinearChartView$Companion$toRightAxisValueFormatter$1
                @Override // com.github.mikephil.charting.formatter.ValueFormatter
                public String getFormattedValue(float value) {
                    return PerformanceLinearChartView.OnPerformanceLinearChartListener.this.formatPriceAxisValue(value);
                }
            };
        }
    }

    /* compiled from: PerformanceLinearChartView.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/ui/common/PerformanceLinearChartView$OnPerformanceLinearChartListener;", "", "<init>", "()V", "formatHeadingPriceValue", "", "value", "Ljava/math/BigDecimal;", "", "decimals", "", "showSymbol", "", "formatPriceAxisValue", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static abstract class OnPerformanceLinearChartListener {
        public static final int $stable = 0;

        public String formatHeadingPriceValue(BigDecimal value) {
            return MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, value, false, null, 6, null);
        }

        public static /* synthetic */ String formatHeadingPriceValue$default(OnPerformanceLinearChartListener onPerformanceLinearChartListener, double d, int i, boolean z, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatHeadingPriceValue");
            }
            if ((i2 & 4) != 0) {
                z = true;
            }
            return onPerformanceLinearChartListener.formatHeadingPriceValue(d, i, z);
        }

        public String formatHeadingPriceValue(double value, int decimals, boolean showSymbol) {
            return MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, value, decimals, showSymbol, (RoundingMode) null, (String) null, 24, (Object) null);
        }

        public String formatPriceAxisValue(float value) {
            return formatHeadingPriceValue(new BigDecimal(String.valueOf(value)));
        }
    }
}
