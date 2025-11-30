package com.moneyfarm.sections.portfolio.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.databinding.EntryPortfolioDetailLinearChartPastAndFutureReturnsAnnualizedEntryBinding;
import com.moneyfarm.databinding.EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.series.TimeFramedSeriesEntity;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.portfolio.common.PerformancePastAndFutureReturnsData;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioCustomClickAction;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Device;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioChartViewHolderPastAndFutureReturns.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J´\u0001\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0016\u0010\r\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00100\u000fj\u0002`\u00110\u000e2 \u0010\u0012\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u00050\u00132\"\u0010\u0016\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00100\u000fj\u0002`\u00110\u000e\u0012\u0004\u0012\u00020\u00050\u001726\u0010\u0018\u001a2\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00050\u0013J\"\u0010\u001e\u001a\u00020\u0005*\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u000eH\u0002J$\u0010\"\u001a\u00020\u0005*\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0002¨\u0006*"}, d2 = {"Lcom/moneyfarm/sections/portfolio/utils/PortfolioChartViewHolderPastAndFutureReturns;", "", "<init>", "()V", Session.JsonKeys.INIT, "", "binding", "Lcom/moneyfarm/databinding/EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding;", "setup", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "performancePastAndFutureReturnsData", "Lcom/moneyfarm/sections/portfolio/common/PerformancePastAndFutureReturnsData;", "quickActions", "", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioQuickActionUIModel;", "onQuickActionClick", "Lkotlin/Function2;", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "onShowCollapsedActions", "Lkotlin/Function1;", "showInfoBottomSheet", "", "Lkotlin/ParameterName;", "name", "title", "markdown", "setupData", "Lcom/github/mikephil/charting/charts/BarChart;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity$TimeFramedSeriesItemEntity;", "addLimitLine", "Lcom/github/mikephil/charting/components/YAxis;", "context", "Landroid/content/Context;", "value", "", "lineLabelPosition", "Lcom/github/mikephil/charting/components/LimitLine$LimitLabelPosition;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioChartViewHolderPastAndFutureReturns {
    public static final int $stable = 0;
    public static final PortfolioChartViewHolderPastAndFutureReturns INSTANCE = new PortfolioChartViewHolderPastAndFutureReturns();

    /* compiled from: PortfolioChartViewHolderPastAndFutureReturns.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ViewHolderState.values().length];
            try {
                iArr[ViewHolderState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ViewHolderState.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private PortfolioChartViewHolderPastAndFutureReturns() {
    }

    public final void init(EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        ImageView imageView = binding.infoCta;
        Intrinsics.checkNotNull(imageView);
        isNotAttached.setUniconsIconWithRoundBGAndHideIfEmpty(imageView, HugeIcons.INSTANCE.getIcon("information-circle"), 14, 32, R.color.InterfaceNeutralStrong, R.color.InterfaceNeutralLightest);
        PortfolioChartViewHolderCommons.INSTANCE.setupInfoMode(imageView);
        BarChart barChart = binding.chart;
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons = PortfolioChartViewHolderCommons.INSTANCE;
        Intrinsics.checkNotNull(barChart);
        Context context = barChart.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        portfolioChartViewHolderCommons.init(barChart, context);
        ChartAnimator animator = barChart.getAnimator();
        Intrinsics.checkNotNullExpressionValue(animator, "getAnimator(...)");
        ViewPortHandler viewPortHandler = barChart.getViewPortHandler();
        Intrinsics.checkNotNullExpressionValue(viewPortHandler, "getViewPortHandler(...)");
        PastAndFutureReturnsRenderer pastAndFutureReturnsRenderer = new PastAndFutureReturnsRenderer(barChart, animator, viewPortHandler);
        pastAndFutureReturnsRenderer.setBarCornerRadiusDp(3.0f);
        Context context2 = barChart.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        pastAndFutureReturnsRenderer.setHighlightBgColor(DSExtensionsKt.tokenToColor(context2, R.color.SpaceOverlayRegular));
        Context context3 = barChart.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        pastAndFutureReturnsRenderer.setHighlightTextColor(DSExtensionsKt.tokenToColor(context3, R.color.SpaceOnOverlayRegular));
        pastAndFutureReturnsRenderer.setHighlightTextSize(13.0f);
        pastAndFutureReturnsRenderer.setHighlightTypeface(ResourcesCompat.getFont(barChart.getContext(), R.font.font_family_inter_regular));
        barChart.setRenderer(pastAndFutureReturnsRenderer);
    }

    public final void setup(final EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding binding, AbsPortfolioViewHolderModel model, final PerformancePastAndFutureReturnsData performancePastAndFutureReturnsData, List<QuickActionUIModel<PortfolioCustomClickAction>> quickActions, Function2<? super QuickActionUIModel.ClickAction<? extends PortfolioCustomClickAction>, ? super ITrackableEvent, Unit> onQuickActionClick, Function1<? super List<QuickActionUIModel<PortfolioCustomClickAction>>, Unit> onShowCollapsedActions, final Function2<? super String, ? super String, Unit> showInfoBottomSheet) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(performancePastAndFutureReturnsData, "performancePastAndFutureReturnsData");
        Intrinsics.checkNotNullParameter(quickActions, "quickActions");
        Intrinsics.checkNotNullParameter(onQuickActionClick, "onQuickActionClick");
        Intrinsics.checkNotNullParameter(onShowCollapsedActions, "onShowCollapsedActions");
        Intrinsics.checkNotNullParameter(showInfoBottomSheet, "showInfoBottomSheet");
        CardView root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        int i = WhenMappings.$EnumSwitchMapping$0[model.getState().ordinal()];
        if (i == 1) {
            binding.mainContent.setAlpha(0.25f);
            return;
        }
        if (i != 2) {
            return;
        }
        binding.mainContent.setAlpha(1.0f);
        binding.infoCta.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderPastAndFutureReturns$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioChartViewHolderPastAndFutureReturns.setup$lambda$11$lambda$4(Function2.this, view);
            }
        });
        if (!performancePastAndFutureReturnsData.getAnnualizedPastPerformanceEntries().isEmpty()) {
            TextView textView = binding.annualizedTitle;
            textView.setText(performancePastAndFutureReturnsData.getAnnualizedPastPerformanceLabel());
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(0);
            LinearLayout linearLayout = binding.annualizedEntries;
            linearLayout.removeAllViews();
            LayoutInflater from = LayoutInflater.from(linearLayout.getContext());
            for (PerformancePastAndFutureReturnsData.AnnualizedPastPerformanceData annualizedPastPerformanceData : performancePastAndFutureReturnsData.getAnnualizedPastPerformanceEntries()) {
                EntryPortfolioDetailLinearChartPastAndFutureReturnsAnnualizedEntryBinding inflate = EntryPortfolioDetailLinearChartPastAndFutureReturnsAnnualizedEntryBinding.inflate(from, linearLayout, false);
                inflate.label.setText(annualizedPastPerformanceData.getLabel());
                inflate.value.setText(MfStringUtils.INSTANCE.formatPerformance(annualizedPastPerformanceData.getValue()));
                linearLayout.addView(inflate.getRoot());
            }
            Intrinsics.checkNotNull(linearLayout);
            linearLayout.setVisibility(0);
            Intrinsics.checkNotNull(linearLayout);
        } else {
            TextView annualizedTitle = binding.annualizedTitle;
            Intrinsics.checkNotNullExpressionValue(annualizedTitle, "annualizedTitle");
            annualizedTitle.setVisibility(8);
            LinearLayout annualizedEntries = binding.annualizedEntries;
            Intrinsics.checkNotNullExpressionValue(annualizedEntries, "annualizedEntries");
            annualizedEntries.setVisibility(8);
        }
        binding.quarterlyTitle.setText(performancePastAndFutureReturnsData.getQuarterlyPerformanceLabel());
        binding.date.setText(performancePastAndFutureReturnsData.getSelectedTimeFrameDates());
        binding.positiveQuartersLegendLabel.setText(performancePastAndFutureReturnsData.getPositiveQuartersLabel());
        binding.negativeQuartersLegendLabel.setText(performancePastAndFutureReturnsData.getNegativeQuartersLabel());
        BarChart barChart = binding.chart;
        PortfolioChartViewHolderPastAndFutureReturns portfolioChartViewHolderPastAndFutureReturns = INSTANCE;
        Intrinsics.checkNotNull(barChart);
        portfolioChartViewHolderPastAndFutureReturns.setupData(barChart, binding, performancePastAndFutureReturnsData.getQuarterlyPerformanceSeries());
        barChart.setOnChartValueSelectedListener(new OnChartValueSelectedListener() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderPastAndFutureReturns$setup$1$4$1
            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onValueSelected(Entry e, Highlight h) {
                Object data = e != null ? e.getData() : null;
                TimeFramedSeriesEntity.TimeFramedSeriesItemEntity timeFramedSeriesItemEntity = data instanceof TimeFramedSeriesEntity.TimeFramedSeriesItemEntity ? (TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) data : null;
                TextView textView2 = EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding.this.date;
                String formatDateMedium = MfStringUtils.INSTANCE.formatDateMedium(timeFramedSeriesItemEntity != null ? timeFramedSeriesItemEntity.getFrom() : null);
                textView2.setText(formatDateMedium + " - " + MfStringUtils.INSTANCE.formatDateMedium(timeFramedSeriesItemEntity != null ? timeFramedSeriesItemEntity.getTo() : null));
            }

            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onNothingSelected() {
                EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding.this.date.setText(performancePastAndFutureReturnsData.getSelectedTimeFrameDates());
            }
        });
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons = PortfolioChartViewHolderCommons.INSTANCE;
        ComposeView quickActionsContainer = binding.quickActionsContainer;
        Intrinsics.checkNotNullExpressionValue(quickActionsContainer, "quickActionsContainer");
        portfolioChartViewHolderCommons.setupQuickActions(quickActionsContainer, quickActions, onQuickActionClick, onShowCollapsedActions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$11$lambda$4(Function2 function2, View view) {
        function2.invoke(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15778x5fbe0e8e(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15777x9fb90032(), new MfSParam[0]));
    }

    private final void setupData(final BarChart barChart, EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding entryPortfolioDetailLinearChartPastAndFutureReturnsBinding, final List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> list) {
        Double valueOf;
        Context context = barChart.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int i = DSExtensionsKt.tokenToColor(context, R.color.ChartStackedPrimary);
        Context context2 = barChart.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int i2 = DSExtensionsKt.tokenToColor(context2, R.color.ChartStackedFourth);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> list2 = list;
        int i3 = 0;
        for (Object obj : list2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TimeFramedSeriesEntity.TimeFramedSeriesItemEntity timeFramedSeriesItemEntity = (TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) obj;
            arrayList.add(new BarEntry(i3, (float) timeFramedSeriesItemEntity.getValue(), timeFramedSeriesItemEntity));
            arrayList2.add(Integer.valueOf(timeFramedSeriesItemEntity.getValue() >= 0.0d ? i : i2));
            i3 = i4;
        }
        BarData barData = new BarData();
        BarDataSet barDataSet = new BarDataSet(arrayList, entryPortfolioDetailLinearChartPastAndFutureReturnsBinding.quarterlyTitle.getText().toString());
        barData.setBarWidth(0.7f);
        barDataSet.setColors(arrayList2);
        barDataSet.setDrawValues(false);
        barDataSet.setHighLightColor(ContextCompat.getColor(barChart.getContext(), R.color.InterfaceShadowStrong));
        barData.addDataSet(barDataSet);
        barChart.setData(barData);
        barChart.getXAxis().setValueFormatter(new ValueFormatter() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderPastAndFutureReturns$setupData$3$1
            /* JADX WARN: Code restructure failed: missing block: B:6:0x0063, code lost:
            
                if (r9 == null) goto L8;
             */
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public String getFormattedValue(float value) {
                String str;
                TimeFramedSeriesEntity.TimeFramedSeriesItemEntity timeFramedSeriesItemEntity2 = (TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) CollectionsKt.getOrNull(list, (int) value);
                if (timeFramedSeriesItemEntity2 != null) {
                    Date parseServerDate = MfStringUtils.INSTANCE.parseServerDate(timeFramedSeriesItemEntity2.getFrom());
                    if (parseServerDate != null) {
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(parseServerDate);
                        str = "   " + MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15779x1e83bdd8(), new MfSParam((MfSParam.Key) MfSParam.Key.Quarter.INSTANCE, (calendar.get(2) / 3) + 1), new MfSParam((MfSParam.Key) MfSParam.Key.Year.INSTANCE, calendar.get(1))) + "   ";
                    }
                    str = "";
                    if (str != null) {
                        return str;
                    }
                }
                return "";
            }
        });
        YAxis axisLeft = barChart.getAxisLeft();
        axisLeft.removeAllLimitLines();
        Iterator<T> it = list2.iterator();
        Double d = null;
        if (it.hasNext()) {
            double d2 = 100;
            double value = ((TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) it.next()).getValue() * d2;
            while (it.hasNext()) {
                value = Math.min(value, ((TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) it.next()).getValue() * d2);
            }
            valueOf = Double.valueOf(value);
        } else {
            valueOf = null;
        }
        if (valueOf != null) {
            float floatValue = BigDecimal.valueOf(valueOf.doubleValue()).setScale(0, RoundingMode.FLOOR).floatValue() / 100.0f;
            Iterator<T> it2 = list2.iterator();
            if (it2.hasNext()) {
                double d3 = 100;
                double value2 = ((TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) it2.next()).getValue() * d3;
                while (it2.hasNext()) {
                    value2 = Math.max(value2, ((TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) it2.next()).getValue() * d3);
                }
                d = Double.valueOf(value2);
            }
            if (d != null) {
                float floatValue2 = BigDecimal.valueOf(d.doubleValue()).setScale(0, RoundingMode.CEILING).floatValue() / 100.0f;
                float f = (floatValue2 - floatValue) * 0.25f;
                axisLeft.setAxisMinimum(floatValue - f);
                axisLeft.setAxisMaximum(f + floatValue2);
                PortfolioChartViewHolderPastAndFutureReturns portfolioChartViewHolderPastAndFutureReturns = INSTANCE;
                Intrinsics.checkNotNull(axisLeft);
                Context context3 = barChart.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                portfolioChartViewHolderPastAndFutureReturns.addLimitLine(axisLeft, context3, floatValue, LimitLine.LimitLabelPosition.LEFT_BOTTOM);
                Context context4 = barChart.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                portfolioChartViewHolderPastAndFutureReturns.addLimitLine(axisLeft, context4, floatValue2, LimitLine.LimitLabelPosition.LEFT_TOP);
            }
        }
        barChart.setVisibleXRangeMaximum(list.size() == 12 ? 12.0f : Math.min(list.size(), 11.5f));
        barChart.moveViewToX(list.size());
        DataRenderer renderer = barChart.getRenderer();
        Intrinsics.checkNotNull(renderer, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.utils.PastAndFutureReturnsRenderer");
        ((PastAndFutureReturnsRenderer) renderer).setHighlightFormatter(new ValueFormatter() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderPastAndFutureReturns$setupData$5$1
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getFormattedValue(float value3) {
                String formatPerformance;
                if (value3 == Float.NEGATIVE_INFINITY) {
                    BarChart.this.highlightValue((Highlight) null, true);
                    return null;
                }
                TimeFramedSeriesEntity.TimeFramedSeriesItemEntity timeFramedSeriesItemEntity2 = (TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) CollectionsKt.getOrNull(list, (int) value3);
                return (timeFramedSeriesItemEntity2 == null || (formatPerformance = MfStringUtils.INSTANCE.formatPerformance(timeFramedSeriesItemEntity2.getValue())) == null) ? "" : formatPerformance;
            }
        });
    }

    private final void addLimitLine(YAxis yAxis, Context context, float f, LimitLine.LimitLabelPosition limitLabelPosition) {
        float dimension = context.getResources().getDimension(R.dimen.dp1);
        LimitLine limitLine = new LimitLine(f);
        limitLine.enableDashedLine(6 * dimension, 3 * dimension, 0 * dimension);
        limitLine.setLineWidth(1.0f);
        limitLine.setLineColor(ContextCompat.getColor(context, R.color.InterfaceNeutralLightest));
        limitLine.setLabel(MfStringUtils.INSTANCE.formatPerformance(f));
        limitLine.setTextColor(ContextCompat.getColor(context, R.color.TextLabelLighter));
        limitLine.setLabelPosition(limitLabelPosition);
        yAxis.setDrawLimitLinesBehindData(true);
        yAxis.addLimitLine(limitLine);
    }
}
