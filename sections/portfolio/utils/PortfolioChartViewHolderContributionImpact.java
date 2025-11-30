package com.moneyfarm.sections.portfolio.utils;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IFillFormatter;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.data.p002enum.PerformanceType;
import com.moneyfarm.data.publicApi.HistorySeries;
import com.moneyfarm.databinding.EntryPortfolioDetailLinearChartContributionImpactBinding;
import com.moneyfarm.databinding.EntryPortfolioDetailLinearChartTimeFramesBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.portfolio.common.PerformanceContributionImpactData;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioCustomClickAction;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.moneyfarm.ui.models.TimeFrame;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Device;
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

/* compiled from: PortfolioChartViewHolderContributionImpact.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J¼\u0001\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0016\u0010\u000f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00120\u0011j\u0002`\u00130\u00102 \u0010\u0014\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00050\u00152\"\u0010\u0018\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00120\u0011j\u0002`\u00130\u0010\u0012\u0004\u0012\u00020\u00050\u001926\u0010\u001a\u001a2\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00050\u0015J\"\u0010 \u001a\u00020\u0005*\u00020!2\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0010H\u0002¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/portfolio/utils/PortfolioChartViewHolderContributionImpact;", "", "<init>", "()V", Session.JsonKeys.INIT, "", "binding", "Lcom/moneyfarm/databinding/EntryPortfolioDetailLinearChartContributionImpactBinding;", "setup", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "performanceContributionImpactData", "Lcom/moneyfarm/sections/portfolio/common/PerformanceContributionImpactData;", "blurTexts", "", "quickActions", "", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioQuickActionUIModel;", "onQuickActionClick", "Lkotlin/Function2;", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "onShowCollapsedActions", "Lkotlin/Function1;", "showInfoBottomSheet", "", "Lkotlin/ParameterName;", "name", "title", "markdown", "setupData", "Lcom/github/mikephil/charting/charts/LineChart;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "Lcom/moneyfarm/data/publicApi/HistorySeries;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioChartViewHolderContributionImpact {
    public static final int $stable = 0;
    public static final PortfolioChartViewHolderContributionImpact INSTANCE = new PortfolioChartViewHolderContributionImpact();

    /* compiled from: PortfolioChartViewHolderContributionImpact.kt */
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

    private PortfolioChartViewHolderContributionImpact() {
    }

    public final void init(EntryPortfolioDetailLinearChartContributionImpactBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        binding.netContributionsLegendLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13931getHeadlineFiguresNetContributionsJxLJQgU(), new MfSParam[0]));
        TextView textView = binding.performanceTwLegendLabel;
        textView.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13941getHeadlineFiguresPerformanceTimeWeightedJxLJQgU(), new MfSParam[0]));
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons = PortfolioChartViewHolderCommons.INSTANCE;
        Intrinsics.checkNotNull(textView);
        portfolioChartViewHolderCommons.setupInfoMode(textView);
        TextView textView2 = binding.performanceMwLegendLabel;
        textView2.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13938getHeadlineFiguresPerformanceMoneyWeightedJxLJQgU(), new MfSParam[0]));
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons2 = PortfolioChartViewHolderCommons.INSTANCE;
        Intrinsics.checkNotNull(textView2);
        portfolioChartViewHolderCommons2.setupInfoMode(textView2);
        binding.netContributions.setBlurSupport(true);
        LineChart lineChart = binding.chart;
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons3 = PortfolioChartViewHolderCommons.INSTANCE;
        Intrinsics.checkNotNull(lineChart);
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        portfolioChartViewHolderCommons3.init(lineChart, context, R.drawable.chart_handler_primary_main);
        ImageView imageView = binding.infoCta;
        Intrinsics.checkNotNull(imageView);
        isNotAttached.setUniconsIconWithRoundBGAndHideIfEmpty(imageView, HugeIcons.INSTANCE.getIcon("information-circle"), 14, 32, com.moneyfarm.designSystem.R.color.InterfaceNeutralStrong, com.moneyfarm.designSystem.R.color.InterfaceNeutralLightest);
        PortfolioChartViewHolderCommons.INSTANCE.setupInfoMode(imageView);
    }

    public final void setup(final EntryPortfolioDetailLinearChartContributionImpactBinding binding, AbsPortfolioViewHolderModel model, final PerformanceContributionImpactData performanceContributionImpactData, final boolean blurTexts, List<QuickActionUIModel<PortfolioCustomClickAction>> quickActions, Function2<? super QuickActionUIModel.ClickAction<? extends PortfolioCustomClickAction>, ? super ITrackableEvent, Unit> onQuickActionClick, Function1<? super List<QuickActionUIModel<PortfolioCustomClickAction>>, Unit> onShowCollapsedActions, final Function2<? super String, ? super String, Unit> showInfoBottomSheet) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(performanceContributionImpactData, "performanceContributionImpactData");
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
        binding.infoCta.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderContributionImpact$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioChartViewHolderContributionImpact.setup$lambda$12$lambda$5(Function2.this, view);
            }
        });
        binding.performanceTwLegendLabel.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderContributionImpact$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioChartViewHolderContributionImpact.setup$lambda$12$lambda$6(Function2.this, view);
            }
        });
        binding.performanceMwLegendLabel.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderContributionImpact$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioChartViewHolderContributionImpact.setup$lambda$12$lambda$7(Function2.this, view);
            }
        });
        final List<HistorySeries> series = performanceContributionImpactData.getSeries();
        setup$lambda$12$setup$default(binding, blurTexts, performanceContributionImpactData, (HistorySeries) CollectionsKt.lastOrNull((List) series), false, 16, null);
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons = PortfolioChartViewHolderCommons.INSTANCE;
        EntryPortfolioDetailLinearChartTimeFramesBinding timeFrames = binding.timeFrames;
        Intrinsics.checkNotNullExpressionValue(timeFrames, "timeFrames");
        portfolioChartViewHolderCommons.setup(timeFrames, performanceContributionImpactData.getTimeFrames(), performanceContributionImpactData.getSelectedTimeFrame(), performanceContributionImpactData.getInceptionDateMillis(), performanceContributionImpactData.getLastPerformanceDateMillis(), new Function1() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderContributionImpact$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = PortfolioChartViewHolderContributionImpact.setup$lambda$12$lambda$8(PerformanceContributionImpactData.this, (TimeFrame) obj);
                return unit;
            }
        });
        LineChart lineChart = binding.chart;
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons2 = PortfolioChartViewHolderCommons.INSTANCE;
        Intrinsics.checkNotNull(lineChart);
        portfolioChartViewHolderCommons2.setupXAxisValueFormatter(lineChart, series);
        INSTANCE.setupData(lineChart, binding, series);
        PortfolioChartViewHolderCommons.INSTANCE.setupTouchBehaviour(lineChart, new Function1() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderContributionImpact$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = PortfolioChartViewHolderContributionImpact.setup$lambda$12$lambda$11$lambda$9(EntryPortfolioDetailLinearChartContributionImpactBinding.this, blurTexts, performanceContributionImpactData, (HistorySeries) obj);
                return unit;
            }
        }, new Function0() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderContributionImpact$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = PortfolioChartViewHolderContributionImpact.setup$lambda$12$lambda$11$lambda$10(series, binding, blurTexts, performanceContributionImpactData);
                return unit;
            }
        });
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons3 = PortfolioChartViewHolderCommons.INSTANCE;
        ComposeView quickActionsContainer = binding.quickActionsContainer;
        Intrinsics.checkNotNullExpressionValue(quickActionsContainer, "quickActionsContainer");
        portfolioChartViewHolderCommons3.setupQuickActions(quickActionsContainer, quickActions, onQuickActionClick, onShowCollapsedActions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$12$lambda$5(Function2 function2, View view) {
        function2.invoke(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15771xaa90da53(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15770x4b332437(), new MfSParam[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$12$lambda$6(Function2 function2, View view) {
        function2.invoke(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13943getHeadlineFiguresPerformanceTimeWeightedInfoTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13942getHeadlineFiguresPerformanceTimeWeightedInfoDescriptionJxLJQgU(), new MfSParam[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$12$lambda$7(Function2 function2, View view) {
        function2.invoke(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13940getHeadlineFiguresPerformanceMoneyWeightedInfoTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13939x2bbe2fc8(), new MfSParam[0]));
    }

    static /* synthetic */ void setup$lambda$12$setup$default(EntryPortfolioDetailLinearChartContributionImpactBinding entryPortfolioDetailLinearChartContributionImpactBinding, boolean z, PerformanceContributionImpactData performanceContributionImpactData, HistorySeries historySeries, boolean z2, int i, Object obj) {
        if ((i & 16) != 0) {
            z2 = false;
        }
        setup$lambda$12$setup(entryPortfolioDetailLinearChartContributionImpactBinding, z, performanceContributionImpactData, historySeries, z2);
    }

    private static final void setup$lambda$12$setup(EntryPortfolioDetailLinearChartContributionImpactBinding entryPortfolioDetailLinearChartContributionImpactBinding, boolean z, PerformanceContributionImpactData performanceContributionImpactData, HistorySeries historySeries, boolean z2) {
        String selectedTimeFrameDates;
        Double performance;
        Double performance2;
        double d = 0.0d;
        entryPortfolioDetailLinearChartContributionImpactBinding.netContributions.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, historySeries != null ? historySeries.getNetContribution() : 0.0d, false, false, (String) null, false, 30, (Object) null), Boolean.valueOf(z));
        entryPortfolioDetailLinearChartContributionImpactBinding.performanceTw.setText(MfStringUtils.INSTANCE.formatPerformance((historySeries == null || (performance2 = historySeries.getPerformance(PerformanceType.TimeWeighted)) == null) ? 0.0d : performance2.doubleValue()));
        TextView textView = entryPortfolioDetailLinearChartContributionImpactBinding.performanceMw;
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        if (historySeries != null && (performance = historySeries.getPerformance(PerformanceType.MoneyWeighted)) != null) {
            d = performance.doubleValue();
        }
        textView.setText(mfStringUtils.formatPerformance(d));
        if (historySeries == null) {
            TextView date = entryPortfolioDetailLinearChartContributionImpactBinding.date;
            Intrinsics.checkNotNullExpressionValue(date, "date");
            date.setVisibility(8);
            LineChart chart = entryPortfolioDetailLinearChartContributionImpactBinding.chart;
            Intrinsics.checkNotNullExpressionValue(chart, "chart");
            chart.setVisibility(8);
            return;
        }
        LineChart chart2 = entryPortfolioDetailLinearChartContributionImpactBinding.chart;
        Intrinsics.checkNotNullExpressionValue(chart2, "chart");
        chart2.setVisibility(0);
        LineChart chart3 = entryPortfolioDetailLinearChartContributionImpactBinding.chart;
        Intrinsics.checkNotNullExpressionValue(chart3, "chart");
        isNotAttached.performHapticFeedback(chart3);
        TextView date2 = entryPortfolioDetailLinearChartContributionImpactBinding.date;
        Intrinsics.checkNotNullExpressionValue(date2, "date");
        if (z2) {
            selectedTimeFrameDates = MfStringUtils.INSTANCE.formatDateMedium(historySeries.getDate());
        } else {
            selectedTimeFrameDates = performanceContributionImpactData.getSelectedTimeFrameDates();
        }
        DSExtensionsKt.setTextAndHideIfEmpty(date2, selectedTimeFrameDates);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$12$lambda$8(PerformanceContributionImpactData performanceContributionImpactData, TimeFrame item) {
        Intrinsics.checkNotNullParameter(item, "item");
        performanceContributionImpactData.getOnTimeFrameSelected().invoke(item);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$12$lambda$11$lambda$9(EntryPortfolioDetailLinearChartContributionImpactBinding entryPortfolioDetailLinearChartContributionImpactBinding, boolean z, PerformanceContributionImpactData performanceContributionImpactData, HistorySeries historySeries) {
        setup$lambda$12$setup(entryPortfolioDetailLinearChartContributionImpactBinding, z, performanceContributionImpactData, historySeries, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$12$lambda$11$lambda$10(List list, EntryPortfolioDetailLinearChartContributionImpactBinding entryPortfolioDetailLinearChartContributionImpactBinding, boolean z, PerformanceContributionImpactData performanceContributionImpactData) {
        setup$lambda$12$setup$default(entryPortfolioDetailLinearChartContributionImpactBinding, z, performanceContributionImpactData, (HistorySeries) CollectionsKt.lastOrNull(list), false, 16, null);
        return Unit.INSTANCE;
    }

    private final void setupData(LineChart lineChart, final EntryPortfolioDetailLinearChartContributionImpactBinding entryPortfolioDetailLinearChartContributionImpactBinding, List<HistorySeries> list) {
        Object next;
        Object next2;
        float f;
        YAxis.AxisDependency axisDependency = YAxis.AxisDependency.RIGHT;
        IFillFormatter iFillFormatter = new IFillFormatter() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderContributionImpact$$ExternalSyntheticLambda0
            @Override // com.github.mikephil.charting.formatter.IFillFormatter
            public final float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
                float f2;
                f2 = PortfolioChartViewHolderContributionImpact.setupData$lambda$13(EntryPortfolioDetailLinearChartContributionImpactBinding.this, iLineDataSet, lineDataProvider);
                return f2;
            }
        };
        YAxis.AxisDependency axisDependency2 = YAxis.AxisDependency.LEFT;
        IFillFormatter iFillFormatter2 = new IFillFormatter() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderContributionImpact$$ExternalSyntheticLambda1
            @Override // com.github.mikephil.charting.formatter.IFillFormatter
            public final float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
                float f2;
                f2 = PortfolioChartViewHolderContributionImpact.setupData$lambda$14(EntryPortfolioDetailLinearChartContributionImpactBinding.this, iLineDataSet, lineDataProvider);
                return f2;
            }
        };
        YAxis axisLeft = entryPortfolioDetailLinearChartContributionImpactBinding.chart.getAxisLeft();
        List<HistorySeries> list2 = list;
        Iterator<T> it = list2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                double netContribution = ((HistorySeries) next).getNetContribution();
                do {
                    Object next3 = it.next();
                    double netContribution2 = ((HistorySeries) next3).getNetContribution();
                    if (Double.compare(netContribution, netContribution2) < 0) {
                        netContribution = netContribution2;
                        next = next3;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        HistorySeries historySeries = (HistorySeries) next;
        if (historySeries != null) {
            float netContribution3 = (float) historySeries.getNetContribution();
            Iterator it2 = list2.iterator();
            if (it2.hasNext()) {
                next2 = it2.next();
                if (it2.hasNext()) {
                    double netContribution4 = ((HistorySeries) next2).getNetContribution();
                    while (true) {
                        Object next4 = it2.next();
                        f = netContribution3;
                        Iterator it3 = it2;
                        double netContribution5 = ((HistorySeries) next4).getNetContribution();
                        if (Double.compare(netContribution4, netContribution5) > 0) {
                            netContribution4 = netContribution5;
                            next2 = next4;
                        }
                        if (!it3.hasNext()) {
                            break;
                        }
                        netContribution3 = f;
                        it2 = it3;
                    }
                } else {
                    f = netContribution3;
                }
            } else {
                f = netContribution3;
                next2 = null;
            }
            HistorySeries historySeries2 = (HistorySeries) next2;
            if (historySeries2 != null) {
                float netContribution6 = (float) historySeries2.getNetContribution();
                if (f != netContribution6) {
                    axisLeft.setAxisMaximum((f - netContribution6) + f);
                }
            }
        }
        LineData lineData = new LineData();
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons = PortfolioChartViewHolderCommons.INSTANCE;
        Context context = entryPortfolioDetailLinearChartContributionImpactBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (HistorySeries historySeries3 : list2) {
            Date parseServerDate = MfStringUtils.INSTANCE.parseServerDate(historySeries3.getDate());
            PortfolioChartViewHolderCommons portfolioChartViewHolderCommons2 = portfolioChartViewHolderCommons;
            LineData lineData2 = lineData;
            float time = parseServerDate != null ? (float) parseServerDate.getTime() : 0.0f;
            Double performance = historySeries3.getPerformance(PerformanceType.TimeWeighted);
            Context context2 = context;
            arrayList.add(new Entry(time, performance != null ? (float) performance.doubleValue() : 0.0f, historySeries3));
            context = context2;
            lineData = lineData2;
            portfolioChartViewHolderCommons = portfolioChartViewHolderCommons2;
        }
        portfolioChartViewHolderCommons.addDataSet(lineData, context, arrayList, entryPortfolioDetailLinearChartContributionImpactBinding.performanceTwLegendLabel.getText().toString(), axisDependency, iFillFormatter, LineDataSet.Mode.HORIZONTAL_BEZIER, com.moneyfarm.designSystem.R.color.ChartStackedSeventh, false);
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons3 = PortfolioChartViewHolderCommons.INSTANCE;
        Context context3 = entryPortfolioDetailLinearChartContributionImpactBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (HistorySeries historySeries4 : list2) {
            Date parseServerDate2 = MfStringUtils.INSTANCE.parseServerDate(historySeries4.getDate());
            PortfolioChartViewHolderCommons portfolioChartViewHolderCommons4 = portfolioChartViewHolderCommons3;
            LineData lineData3 = lineData;
            float time2 = parseServerDate2 != null ? (float) parseServerDate2.getTime() : 0.0f;
            Double performance2 = historySeries4.getPerformance(PerformanceType.MoneyWeighted);
            Context context4 = context3;
            arrayList2.add(new Entry(time2, performance2 != null ? (float) performance2.doubleValue() : 0.0f, historySeries4));
            context3 = context4;
            lineData = lineData3;
            portfolioChartViewHolderCommons3 = portfolioChartViewHolderCommons4;
        }
        portfolioChartViewHolderCommons3.addDataSet(lineData, context3, arrayList2, entryPortfolioDetailLinearChartContributionImpactBinding.performanceMwLegendLabel.getText().toString(), axisDependency, iFillFormatter, LineDataSet.Mode.HORIZONTAL_BEZIER, com.moneyfarm.designSystem.R.color.ChartStackedPrimary, false);
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons5 = PortfolioChartViewHolderCommons.INSTANCE;
        Context context5 = entryPortfolioDetailLinearChartContributionImpactBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (HistorySeries historySeries5 : list2) {
            Date parseServerDate3 = MfStringUtils.INSTANCE.parseServerDate(historySeries5.getDate());
            arrayList3.add(new Entry(parseServerDate3 != null ? (float) parseServerDate3.getTime() : 0.0f, (float) historySeries5.getNetContribution(), historySeries5));
        }
        portfolioChartViewHolderCommons5.addDataSet(lineData, context5, arrayList3, entryPortfolioDetailLinearChartContributionImpactBinding.netContributionsLegendLabel.getText().toString(), axisDependency2, iFillFormatter2, LineDataSet.Mode.STEPPED, com.moneyfarm.designSystem.R.color.ChartPrimaryMain, true);
        lineChart.setData(lineData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float setupData$lambda$13(EntryPortfolioDetailLinearChartContributionImpactBinding entryPortfolioDetailLinearChartContributionImpactBinding, ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
        return entryPortfolioDetailLinearChartContributionImpactBinding.chart.getAxisRight().getAxisMinimum();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float setupData$lambda$14(EntryPortfolioDetailLinearChartContributionImpactBinding entryPortfolioDetailLinearChartContributionImpactBinding, ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
        return entryPortfolioDetailLinearChartContributionImpactBinding.chart.getAxisLeft().getAxisMinimum();
    }
}
