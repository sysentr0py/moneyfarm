package com.moneyfarm.sections.portfolio.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.core.utils.ViewUtilsKt;
import com.moneyfarm.databinding.EntryPortfolioDetailBenchmarkSelectionBottomsheetContentBinding;
import com.moneyfarm.databinding.EntryPortfolioDetailLinearChartBenchmarkComparisonBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetWrapContentDialog;
import com.moneyfarm.domain.entities.portfolio.BenchmarkEntity;
import com.moneyfarm.domain.entities.portfolio.BenchmarkPerformanceHistoryEntity;
import com.moneyfarm.domain.entities.series.TimeFramedSeriesEntity;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.portfolio.common.PerformanceBenchmarkComparisonData;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioCustomClickAction;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.SelectionDetailedView;
import com.moneyfarm.ui.TagView;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Device;
import io.supercharge.shimmerlayout.ShimmerLayout;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: PortfolioChartViewHolderBenchmarkComparison.kt */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J´\u0001\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0016\u0010\r\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00100\u000fj\u0002`\u00110\u000e2 \u0010\u0012\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u00050\u00132\"\u0010\u0016\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00100\u000fj\u0002`\u00110\u000e\u0012\u0004\u0012\u00020\u00050\u001726\u0010\u0018\u001a2\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00050\u0013J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J0\u0010\u001f\u001a\u00020\u0005*\u00020 2\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u000e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u000eH\u0002J\f\u0010\u0004\u001a\u00020\u0005*\u00020%H\u0002J\u0014\u0010&\u001a\u00020\u0005*\u00020%2\u0006\u0010&\u001a\u00020'H\u0002J\u0014\u0010(\u001a\u00020\u0005*\u00020)2\u0006\u0010*\u001a\u00020+H\u0002JQ\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u000e2\u0006\u00101\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u00192!\u00103\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u00050\u0017H\u0002¨\u00065"}, d2 = {"Lcom/moneyfarm/sections/portfolio/utils/PortfolioChartViewHolderBenchmarkComparison;", "", "<init>", "()V", Session.JsonKeys.INIT, "", "binding", "Lcom/moneyfarm/databinding/EntryPortfolioDetailLinearChartBenchmarkComparisonBinding;", "setup", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "data", "Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData;", "quickActions", "", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioQuickActionUIModel;", "onQuickActionClick", "Lkotlin/Function2;", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "onShowCollapsedActions", "Lkotlin/Function1;", "showInfoBottomSheet", "", "Lkotlin/ParameterName;", "name", "title", "markdown", "setNoData", "setupData", "Lcom/github/mikephil/charting/charts/BarChart;", "performance", "Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity$TimeFramedSeriesItemEntity;", "benchmark", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity$Item;", "Lio/supercharge/shimmerlayout/ShimmerLayout;", "show", "", "setIcon", "Landroid/widget/ImageView;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "showBenchmarkSelection", "context", "Landroid/content/Context;", "benchmarks", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkEntity;", "defaultBenchmarkCode", "selectedBenchmarkCode", "onSelectBenchmark", "code", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioChartViewHolderBenchmarkComparison {
    public static final int $stable = 0;
    public static final PortfolioChartViewHolderBenchmarkComparison INSTANCE = new PortfolioChartViewHolderBenchmarkComparison();

    /* compiled from: PortfolioChartViewHolderBenchmarkComparison.kt */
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

    private static final float setupData$lambda$43$getRangeX(float f, float f2, float f3, float f4) {
        return f4 * (((f + f2) * 2.0f) + f3);
    }

    private PortfolioChartViewHolderBenchmarkComparison() {
    }

    public final void init(EntryPortfolioDetailLinearChartBenchmarkComparisonBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        PortfolioChartViewHolderBenchmarkComparison portfolioChartViewHolderBenchmarkComparison = INSTANCE;
        ShimmerLayout dateSkeleton = binding.dateSkeleton;
        Intrinsics.checkNotNullExpressionValue(dateSkeleton, "dateSkeleton");
        portfolioChartViewHolderBenchmarkComparison.init(dateSkeleton);
        ShimmerLayout performanceGrossValueSkeleton = binding.performanceGrossValueSkeleton;
        Intrinsics.checkNotNullExpressionValue(performanceGrossValueSkeleton, "performanceGrossValueSkeleton");
        portfolioChartViewHolderBenchmarkComparison.init(performanceGrossValueSkeleton);
        ShimmerLayout benchmarkValueLegendSkeleton = binding.benchmarkValueLegendSkeleton;
        Intrinsics.checkNotNullExpressionValue(benchmarkValueLegendSkeleton, "benchmarkValueLegendSkeleton");
        portfolioChartViewHolderBenchmarkComparison.init(benchmarkValueLegendSkeleton);
        ShimmerLayout benchmarkValueSkeleton = binding.benchmarkValueSkeleton;
        Intrinsics.checkNotNullExpressionValue(benchmarkValueSkeleton, "benchmarkValueSkeleton");
        portfolioChartViewHolderBenchmarkComparison.init(benchmarkValueSkeleton);
        ShimmerLayout chartSkeleton = binding.chartSkeleton;
        Intrinsics.checkNotNullExpressionValue(chartSkeleton, "chartSkeleton");
        portfolioChartViewHolderBenchmarkComparison.init(chartSkeleton);
        binding.performanceGrossValueLegendLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15762xd1f13dc4(), new MfSParam[0]));
        ImageView imageView = binding.infoCta;
        Intrinsics.checkNotNull(imageView);
        isNotAttached.setUniconsIconWithRoundBGAndHideIfEmpty(imageView, HugeIcons.INSTANCE.getIcon("information-circle"), 14, 32, R.color.InterfaceNeutralStrong, R.color.InterfaceNeutralLightest);
        PortfolioChartViewHolderCommons.INSTANCE.setupInfoMode(imageView);
        BarChart barChart = binding.chart;
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons = PortfolioChartViewHolderCommons.INSTANCE;
        Intrinsics.checkNotNull(barChart);
        Context context = binding.getRoot().getContext();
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
        pastAndFutureReturnsRenderer.setHighlightBgColor(DSExtensionsKt.tokenToColor(context2, R.color.AccentTokenSecondaryStrong));
        Context context3 = barChart.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        pastAndFutureReturnsRenderer.setHighlightTextColor(DSExtensionsKt.tokenToColor(context3, R.color.TextTitleReversed));
        pastAndFutureReturnsRenderer.setHighlightTextSize(13.0f);
        pastAndFutureReturnsRenderer.setHighlightTypeface(ResourcesCompat.getFont(barChart.getContext(), R.font.font_family_inter_regular));
        barChart.setRenderer(pastAndFutureReturnsRenderer);
    }

    public final void setup(final EntryPortfolioDetailLinearChartBenchmarkComparisonBinding binding, AbsPortfolioViewHolderModel model, final PerformanceBenchmarkComparisonData data, List<QuickActionUIModel<PortfolioCustomClickAction>> quickActions, Function2<? super QuickActionUIModel.ClickAction<? extends PortfolioCustomClickAction>, ? super ITrackableEvent, Unit> onQuickActionClick, Function1<? super List<QuickActionUIModel<PortfolioCustomClickAction>>, Unit> onShowCollapsedActions, final Function2<? super String, ? super String, Unit> showInfoBottomSheet) {
        Object obj;
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(data, "data");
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
        binding.infoCta.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderBenchmarkComparison$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioChartViewHolderBenchmarkComparison.setup$lambda$27$lambda$4(Function2.this, view);
            }
        });
        binding.date.setText(data.getSelectedTimeFrameDates());
        PerformanceBenchmarkComparisonData.InitialData initialData = data.getInitialData();
        if (initialData == null) {
            binding.getRoot().post(new Runnable() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderBenchmarkComparison$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    PortfolioChartViewHolderBenchmarkComparison.setup$lambda$27$lambda$5(PerformanceBenchmarkComparisonData.this);
                }
            });
        } else if (Intrinsics.areEqual(initialData, PerformanceBenchmarkComparisonData.InitialData.Loading.INSTANCE)) {
            PortfolioChartViewHolderBenchmarkComparison portfolioChartViewHolderBenchmarkComparison = INSTANCE;
            ShimmerLayout chartSkeleton = binding.chartSkeleton;
            Intrinsics.checkNotNullExpressionValue(chartSkeleton, "chartSkeleton");
            portfolioChartViewHolderBenchmarkComparison.show(chartSkeleton, true);
            ShimmerLayout dateSkeleton = binding.dateSkeleton;
            Intrinsics.checkNotNullExpressionValue(dateSkeleton, "dateSkeleton");
            portfolioChartViewHolderBenchmarkComparison.show(dateSkeleton, true);
            ShimmerLayout performanceGrossValueSkeleton = binding.performanceGrossValueSkeleton;
            Intrinsics.checkNotNullExpressionValue(performanceGrossValueSkeleton, "performanceGrossValueSkeleton");
            portfolioChartViewHolderBenchmarkComparison.show(performanceGrossValueSkeleton, true);
            ShimmerLayout benchmarkValueLegendSkeleton = binding.benchmarkValueLegendSkeleton;
            Intrinsics.checkNotNullExpressionValue(benchmarkValueLegendSkeleton, "benchmarkValueLegendSkeleton");
            portfolioChartViewHolderBenchmarkComparison.show(benchmarkValueLegendSkeleton, true);
            ShimmerLayout benchmarkValueSkeleton = binding.benchmarkValueSkeleton;
            Intrinsics.checkNotNullExpressionValue(benchmarkValueSkeleton, "benchmarkValueSkeleton");
            portfolioChartViewHolderBenchmarkComparison.show(benchmarkValueSkeleton, true);
            binding.getRoot().post(new Runnable() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderBenchmarkComparison$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    PortfolioChartViewHolderBenchmarkComparison.setup$lambda$27$lambda$6(EntryPortfolioDetailLinearChartBenchmarkComparisonBinding.this);
                }
            });
        } else if (Intrinsics.areEqual(initialData, PerformanceBenchmarkComparisonData.InitialData.Error.INSTANCE)) {
            LinearLayout linearLayout = binding.placeholder;
            ConstraintSet constraintSet = new ConstraintSet();
            Intrinsics.checkNotNull(linearLayout);
            LinearLayout linearLayout2 = linearLayout;
            ViewGroup.LayoutParams layoutParams = linearLayout2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = binding.getRoot().getContext().getResources().getDimensionPixelSize(R.dimen.CommonMargin16);
            linearLayout2.setLayoutParams(marginLayoutParams);
            constraintSet.clone(binding.mainContent);
            constraintSet.connect(linearLayout.getId(), 3, binding.mainContent.getId(), 3);
            constraintSet.applyTo(binding.mainContent);
            PortfolioChartViewHolderBenchmarkComparison portfolioChartViewHolderBenchmarkComparison2 = INSTANCE;
            ImageView placeholderIcon = binding.placeholderIcon;
            Intrinsics.checkNotNullExpressionValue(placeholderIcon, "placeholderIcon");
            portfolioChartViewHolderBenchmarkComparison2.setIcon(placeholderIcon, HugeIcons.INSTANCE.getIcon("alert-02"));
            binding.placeholderTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15764x4fe4b55(), new MfSParam[0]));
            binding.placeholderText.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15763x69d44bb9(), new MfSParam[0]));
            LinkSimple linkSimple = binding.placeholderCta;
            linkSimple.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13911getGenericCtaRetryJxLJQgU(), new MfSParam[0]));
            Intrinsics.checkNotNull(linkSimple);
            linkSimple.setVisibility(0);
            linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderBenchmarkComparison$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioChartViewHolderBenchmarkComparison.setup$lambda$27$lambda$11$lambda$10$lambda$9(PerformanceBenchmarkComparisonData.this, view);
                }
            });
            linearLayout2.setVisibility(0);
            BarChart chart = binding.chart;
            Intrinsics.checkNotNullExpressionValue(chart, "chart");
            chart.setVisibility(8);
            ShimmerLayout chartSkeleton2 = binding.chartSkeleton;
            Intrinsics.checkNotNullExpressionValue(chartSkeleton2, "chartSkeleton");
            portfolioChartViewHolderBenchmarkComparison2.show(chartSkeleton2, false);
            ShimmerLayout dateSkeleton2 = binding.dateSkeleton;
            Intrinsics.checkNotNullExpressionValue(dateSkeleton2, "dateSkeleton");
            portfolioChartViewHolderBenchmarkComparison2.show(dateSkeleton2, false);
            ShimmerLayout performanceGrossValueSkeleton2 = binding.performanceGrossValueSkeleton;
            Intrinsics.checkNotNullExpressionValue(performanceGrossValueSkeleton2, "performanceGrossValueSkeleton");
            portfolioChartViewHolderBenchmarkComparison2.show(performanceGrossValueSkeleton2, false);
            ShimmerLayout benchmarkValueLegendSkeleton2 = binding.benchmarkValueLegendSkeleton;
            Intrinsics.checkNotNullExpressionValue(benchmarkValueLegendSkeleton2, "benchmarkValueLegendSkeleton");
            portfolioChartViewHolderBenchmarkComparison2.show(benchmarkValueLegendSkeleton2, false);
            ShimmerLayout benchmarkValueSkeleton2 = binding.benchmarkValueSkeleton;
            Intrinsics.checkNotNullExpressionValue(benchmarkValueSkeleton2, "benchmarkValueSkeleton");
            portfolioChartViewHolderBenchmarkComparison2.show(benchmarkValueSkeleton2, false);
        } else {
            if (!(initialData instanceof PerformanceBenchmarkComparisonData.InitialData.Data)) {
                throw new NoWhenBranchMatchedException();
            }
            TextView textView = binding.benchmarkValueLegendLabel;
            Iterator<T> it = ((PerformanceBenchmarkComparisonData.InitialData.Data) data.getInitialData()).getBenchmarks().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (Intrinsics.areEqual(((BenchmarkEntity) obj).getCode(), data.getSelectedBenchmarkCode())) {
                        break;
                    }
                }
            }
            BenchmarkEntity benchmarkEntity = (BenchmarkEntity) obj;
            textView.setText(benchmarkEntity != null ? benchmarkEntity.getName() : null);
            if (((PerformanceBenchmarkComparisonData.InitialData.Data) data.getInitialData()).getBenchmarks().size() > 1) {
                HugeIcons icon = HugeIcons.INSTANCE.getIcon("arrow-down-01");
                Context context = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                str = "benchmarkValueLegendSkeleton";
                textView.setCompoundDrawables(null, null, icon.drawable(context, 16, 4, R.color.InterfaceNeutralStrong), null);
                CustomizationUtils.INSTANCE.setAlphaSelector(textView);
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderBenchmarkComparison$$ExternalSyntheticLambda5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PortfolioChartViewHolderBenchmarkComparison.setup$lambda$27$lambda$14$lambda$13(PerformanceBenchmarkComparisonData.this, view);
                    }
                });
            } else {
                str = "benchmarkValueLegendSkeleton";
            }
            PerformanceBenchmarkComparisonData.BenchmarkData benchmarkData = data.getBenchmarkPerformanceHistory().get(data.getSelectedBenchmarkCode());
            if (benchmarkData == null) {
                binding.getRoot().post(new Runnable() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderBenchmarkComparison$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        PortfolioChartViewHolderBenchmarkComparison.setup$lambda$27$lambda$26$lambda$15(PerformanceBenchmarkComparisonData.this);
                    }
                });
            } else if (Intrinsics.areEqual(benchmarkData, PerformanceBenchmarkComparisonData.BenchmarkData.Loading.INSTANCE)) {
                PortfolioChartViewHolderBenchmarkComparison portfolioChartViewHolderBenchmarkComparison3 = INSTANCE;
                portfolioChartViewHolderBenchmarkComparison3.setNoData(binding);
                ShimmerLayout chartSkeleton3 = binding.chartSkeleton;
                Intrinsics.checkNotNullExpressionValue(chartSkeleton3, "chartSkeleton");
                portfolioChartViewHolderBenchmarkComparison3.show(chartSkeleton3, true);
                ShimmerLayout dateSkeleton3 = binding.dateSkeleton;
                Intrinsics.checkNotNullExpressionValue(dateSkeleton3, "dateSkeleton");
                portfolioChartViewHolderBenchmarkComparison3.show(dateSkeleton3, true);
                ShimmerLayout performanceGrossValueSkeleton3 = binding.performanceGrossValueSkeleton;
                Intrinsics.checkNotNullExpressionValue(performanceGrossValueSkeleton3, "performanceGrossValueSkeleton");
                portfolioChartViewHolderBenchmarkComparison3.show(performanceGrossValueSkeleton3, true);
                ShimmerLayout benchmarkValueSkeleton3 = binding.benchmarkValueSkeleton;
                Intrinsics.checkNotNullExpressionValue(benchmarkValueSkeleton3, "benchmarkValueSkeleton");
                portfolioChartViewHolderBenchmarkComparison3.show(benchmarkValueSkeleton3, true);
                binding.getRoot().post(new Runnable() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderBenchmarkComparison$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        PortfolioChartViewHolderBenchmarkComparison.setup$lambda$27$lambda$26$lambda$16(EntryPortfolioDetailLinearChartBenchmarkComparisonBinding.this);
                    }
                });
            } else {
                if (Intrinsics.areEqual(benchmarkData, PerformanceBenchmarkComparisonData.BenchmarkData.Error.INSTANCE)) {
                    PortfolioChartViewHolderBenchmarkComparison portfolioChartViewHolderBenchmarkComparison4 = INSTANCE;
                    portfolioChartViewHolderBenchmarkComparison4.setNoData(binding);
                    LinearLayout linearLayout3 = binding.placeholder;
                    ConstraintSet constraintSet2 = new ConstraintSet();
                    Intrinsics.checkNotNull(linearLayout3);
                    LinearLayout linearLayout4 = linearLayout3;
                    ViewGroup.LayoutParams layoutParams2 = linearLayout4.getLayoutParams();
                    if (layoutParams2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams2.topMargin = binding.getRoot().getContext().getResources().getDimensionPixelSize(R.dimen.CommonMargin20);
                    linearLayout4.setLayoutParams(marginLayoutParams2);
                    constraintSet2.clone(binding.mainContent);
                    constraintSet2.connect(linearLayout3.getId(), 3, binding.benchmarkValue.getId(), 4);
                    constraintSet2.applyTo(binding.mainContent);
                    ImageView placeholderIcon2 = binding.placeholderIcon;
                    Intrinsics.checkNotNullExpressionValue(placeholderIcon2, "placeholderIcon");
                    portfolioChartViewHolderBenchmarkComparison4.setIcon(placeholderIcon2, HugeIcons.INSTANCE.getIcon("alert-02"));
                    z = false;
                    binding.placeholderTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15764x4fe4b55(), new MfSParam[0]));
                    binding.placeholderText.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15763x69d44bb9(), new MfSParam[0]));
                    LinkSimple linkSimple2 = binding.placeholderCta;
                    linkSimple2.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13911getGenericCtaRetryJxLJQgU(), new MfSParam[0]));
                    Intrinsics.checkNotNull(linkSimple2);
                    linkSimple2.setVisibility(0);
                    linkSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderBenchmarkComparison$$ExternalSyntheticLambda8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            PortfolioChartViewHolderBenchmarkComparison.setup$lambda$27$lambda$26$lambda$21$lambda$20$lambda$19(PerformanceBenchmarkComparisonData.this, view);
                        }
                    });
                    linearLayout4.setVisibility(0);
                    BarChart chart2 = binding.chart;
                    Intrinsics.checkNotNullExpressionValue(chart2, "chart");
                    chart2.setVisibility(8);
                    ShimmerLayout chartSkeleton4 = binding.chartSkeleton;
                    Intrinsics.checkNotNullExpressionValue(chartSkeleton4, "chartSkeleton");
                    portfolioChartViewHolderBenchmarkComparison4.show(chartSkeleton4, false);
                    ShimmerLayout performanceGrossValueSkeleton4 = binding.performanceGrossValueSkeleton;
                    Intrinsics.checkNotNullExpressionValue(performanceGrossValueSkeleton4, "performanceGrossValueSkeleton");
                    portfolioChartViewHolderBenchmarkComparison4.show(performanceGrossValueSkeleton4, false);
                    ShimmerLayout benchmarkValueSkeleton4 = binding.benchmarkValueSkeleton;
                    Intrinsics.checkNotNullExpressionValue(benchmarkValueSkeleton4, "benchmarkValueSkeleton");
                    portfolioChartViewHolderBenchmarkComparison4.show(benchmarkValueSkeleton4, false);
                } else {
                    if (!(benchmarkData instanceof PerformanceBenchmarkComparisonData.BenchmarkData.Data)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    PerformanceBenchmarkComparisonData.BenchmarkData.Data data2 = (PerformanceBenchmarkComparisonData.BenchmarkData.Data) benchmarkData;
                    if (data2.getItems().isEmpty()) {
                        PortfolioChartViewHolderBenchmarkComparison portfolioChartViewHolderBenchmarkComparison5 = INSTANCE;
                        portfolioChartViewHolderBenchmarkComparison5.setNoData(binding);
                        LinearLayout linearLayout5 = binding.placeholder;
                        ConstraintSet constraintSet3 = new ConstraintSet();
                        Intrinsics.checkNotNull(linearLayout5);
                        LinearLayout linearLayout6 = linearLayout5;
                        ViewGroup.LayoutParams layoutParams3 = linearLayout6.getLayoutParams();
                        if (layoutParams3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                        marginLayoutParams3.topMargin = binding.getRoot().getContext().getResources().getDimensionPixelSize(R.dimen.CommonMargin20);
                        linearLayout6.setLayoutParams(marginLayoutParams3);
                        constraintSet3.clone(binding.mainContent);
                        constraintSet3.connect(linearLayout5.getId(), 3, binding.benchmarkValue.getId(), 4);
                        constraintSet3.applyTo(binding.mainContent);
                        ImageView placeholderIcon3 = binding.placeholderIcon;
                        Intrinsics.checkNotNullExpressionValue(placeholderIcon3, "placeholderIcon");
                        portfolioChartViewHolderBenchmarkComparison5.setIcon(placeholderIcon3, HugeIcons.INSTANCE.getIcon("chart-evaluation"));
                        binding.placeholderTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15768xc3987714(), new MfSParam[0]));
                        binding.placeholderText.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15767x70a86c38(), new MfSParam[0]));
                        LinkSimple placeholderCta = binding.placeholderCta;
                        Intrinsics.checkNotNullExpressionValue(placeholderCta, "placeholderCta");
                        placeholderCta.setVisibility(8);
                        linearLayout6.setVisibility(0);
                        BarChart chart3 = binding.chart;
                        Intrinsics.checkNotNullExpressionValue(chart3, "chart");
                        chart3.setVisibility(8);
                    } else {
                        BarChart barChart = binding.chart;
                        Intrinsics.checkNotNull(barChart);
                        barChart.setVisibility(0);
                        INSTANCE.setupData(barChart, binding, ((PerformanceBenchmarkComparisonData.InitialData.Data) data.getInitialData()).getPerformanceGrossValueSeries(), data2.getItems());
                        LinearLayout placeholder = binding.placeholder;
                        Intrinsics.checkNotNullExpressionValue(placeholder, "placeholder");
                        placeholder.setVisibility(8);
                    }
                    PortfolioChartViewHolderBenchmarkComparison portfolioChartViewHolderBenchmarkComparison6 = INSTANCE;
                    ShimmerLayout chartSkeleton5 = binding.chartSkeleton;
                    Intrinsics.checkNotNullExpressionValue(chartSkeleton5, "chartSkeleton");
                    z = false;
                    portfolioChartViewHolderBenchmarkComparison6.show(chartSkeleton5, false);
                }
                PortfolioChartViewHolderBenchmarkComparison portfolioChartViewHolderBenchmarkComparison7 = INSTANCE;
                ShimmerLayout dateSkeleton4 = binding.dateSkeleton;
                Intrinsics.checkNotNullExpressionValue(dateSkeleton4, "dateSkeleton");
                portfolioChartViewHolderBenchmarkComparison7.show(dateSkeleton4, z);
                ShimmerLayout performanceGrossValueSkeleton5 = binding.performanceGrossValueSkeleton;
                Intrinsics.checkNotNullExpressionValue(performanceGrossValueSkeleton5, "performanceGrossValueSkeleton");
                portfolioChartViewHolderBenchmarkComparison7.show(performanceGrossValueSkeleton5, z);
                ShimmerLayout shimmerLayout = binding.benchmarkValueLegendSkeleton;
                Intrinsics.checkNotNullExpressionValue(shimmerLayout, str);
                portfolioChartViewHolderBenchmarkComparison7.show(shimmerLayout, z);
                ShimmerLayout benchmarkValueSkeleton5 = binding.benchmarkValueSkeleton;
                Intrinsics.checkNotNullExpressionValue(benchmarkValueSkeleton5, "benchmarkValueSkeleton");
                portfolioChartViewHolderBenchmarkComparison7.show(benchmarkValueSkeleton5, z);
            }
            z = false;
            PortfolioChartViewHolderBenchmarkComparison portfolioChartViewHolderBenchmarkComparison72 = INSTANCE;
            ShimmerLayout dateSkeleton42 = binding.dateSkeleton;
            Intrinsics.checkNotNullExpressionValue(dateSkeleton42, "dateSkeleton");
            portfolioChartViewHolderBenchmarkComparison72.show(dateSkeleton42, z);
            ShimmerLayout performanceGrossValueSkeleton52 = binding.performanceGrossValueSkeleton;
            Intrinsics.checkNotNullExpressionValue(performanceGrossValueSkeleton52, "performanceGrossValueSkeleton");
            portfolioChartViewHolderBenchmarkComparison72.show(performanceGrossValueSkeleton52, z);
            ShimmerLayout shimmerLayout2 = binding.benchmarkValueLegendSkeleton;
            Intrinsics.checkNotNullExpressionValue(shimmerLayout2, str);
            portfolioChartViewHolderBenchmarkComparison72.show(shimmerLayout2, z);
            ShimmerLayout benchmarkValueSkeleton52 = binding.benchmarkValueSkeleton;
            Intrinsics.checkNotNullExpressionValue(benchmarkValueSkeleton52, "benchmarkValueSkeleton");
            portfolioChartViewHolderBenchmarkComparison72.show(benchmarkValueSkeleton52, z);
        }
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons = PortfolioChartViewHolderCommons.INSTANCE;
        ComposeView quickActionsContainer = binding.quickActionsContainer;
        Intrinsics.checkNotNullExpressionValue(quickActionsContainer, "quickActionsContainer");
        portfolioChartViewHolderCommons.setupQuickActions(quickActionsContainer, quickActions, onQuickActionClick, onShowCollapsedActions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$27$lambda$4(Function2 function2, View view) {
        function2.invoke(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15766x7694091(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15765x316963f5(), new MfSParam[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$27$lambda$5(PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData) {
        performanceBenchmarkComparisonData.getOnFetchInitialData().invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$27$lambda$6(EntryPortfolioDetailLinearChartBenchmarkComparisonBinding entryPortfolioDetailLinearChartBenchmarkComparisonBinding) {
        BarChart chart = entryPortfolioDetailLinearChartBenchmarkComparisonBinding.chart;
        Intrinsics.checkNotNullExpressionValue(chart, "chart");
        chart.setVisibility(8);
        LinearLayout placeholder = entryPortfolioDetailLinearChartBenchmarkComparisonBinding.placeholder;
        Intrinsics.checkNotNullExpressionValue(placeholder, "placeholder");
        placeholder.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$27$lambda$11$lambda$10$lambda$9(PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData, View view) {
        performanceBenchmarkComparisonData.getOnFetchInitialData().invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$27$lambda$14$lambda$13(PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData, View view) {
        PortfolioChartViewHolderBenchmarkComparison portfolioChartViewHolderBenchmarkComparison = INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        portfolioChartViewHolderBenchmarkComparison.showBenchmarkSelection(context, ((PerformanceBenchmarkComparisonData.InitialData.Data) performanceBenchmarkComparisonData.getInitialData()).getBenchmarks(), performanceBenchmarkComparisonData.getDefaultBenchmarkCode(), performanceBenchmarkComparisonData.getSelectedBenchmarkCode(), performanceBenchmarkComparisonData.getOnSelectBenchmark());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$27$lambda$26$lambda$15(PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData) {
        performanceBenchmarkComparisonData.getOnFetchBenchmark().invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$27$lambda$26$lambda$16(EntryPortfolioDetailLinearChartBenchmarkComparisonBinding entryPortfolioDetailLinearChartBenchmarkComparisonBinding) {
        BarChart chart = entryPortfolioDetailLinearChartBenchmarkComparisonBinding.chart;
        Intrinsics.checkNotNullExpressionValue(chart, "chart");
        chart.setVisibility(8);
        LinearLayout placeholder = entryPortfolioDetailLinearChartBenchmarkComparisonBinding.placeholder;
        Intrinsics.checkNotNullExpressionValue(placeholder, "placeholder");
        placeholder.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$27$lambda$26$lambda$21$lambda$20$lambda$19(PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData, View view) {
        performanceBenchmarkComparisonData.getOnFetchBenchmark().invoke();
    }

    private final void setNoData(EntryPortfolioDetailLinearChartBenchmarkComparisonBinding binding) {
        binding.date.setText(InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER);
        binding.performanceGrossValue.setText(InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER);
        binding.benchmarkValue.setText(InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER);
    }

    private final void setupData(final BarChart barChart, EntryPortfolioDetailLinearChartBenchmarkComparisonBinding entryPortfolioDetailLinearChartBenchmarkComparisonBinding, List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> list, List<BenchmarkPerformanceHistoryEntity.Item> list2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Double valueOf;
        Double valueOf2;
        float f;
        Double valueOf3;
        float f2;
        Double valueOf4;
        barChart.highlightValue((Highlight) null, false);
        Context context = barChart.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int i = DSExtensionsKt.tokenToColor(context, R.color.ChartStackedPrimary);
        Context context2 = barChart.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int i2 = DSExtensionsKt.tokenToColor(context2, R.color.ChartStackedFourth);
        List<BenchmarkPerformanceHistoryEntity.Item> list3 = list2;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
        for (Object obj : list3) {
            BenchmarkPerformanceHistoryEntity.Item item = (BenchmarkPerformanceHistoryEntity.Item) obj;
            linkedHashMap.put(item.getFrom() + item.getTo(), obj);
        }
        ArrayList arrayList3 = new ArrayList();
        for (TimeFramedSeriesEntity.TimeFramedSeriesItemEntity timeFramedSeriesItemEntity : list) {
            BenchmarkPerformanceHistoryEntity.Item item2 = (BenchmarkPerformanceHistoryEntity.Item) linkedHashMap.get(timeFramedSeriesItemEntity.getFrom() + timeFramedSeriesItemEntity.getTo());
            Pair pair = item2 != null ? TuplesKt.to(timeFramedSeriesItemEntity, item2) : null;
            if (pair != null) {
                arrayList3.add(pair);
            }
        }
        final ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = arrayList4;
        int i3 = 0;
        for (Object obj2 : arrayList9) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair2 = (Pair) obj2;
            float f3 = i3;
            arrayList5.add(new BarEntry(f3, (float) ((TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) pair2.getFirst()).getValue(), pair2));
            arrayList6.add(Integer.valueOf(i));
            arrayList7.add(new BarEntry(f3, ((BenchmarkPerformanceHistoryEntity.Item) pair2.getSecond()).getValue().floatValue(), pair2));
            arrayList8.add(Integer.valueOf(i2));
            i3 = i4;
        }
        BarData barData = new BarData();
        BarDataSet barDataSet = new BarDataSet(arrayList5, entryPortfolioDetailLinearChartBenchmarkComparisonBinding.performanceGrossValueLegendLabel.getText().toString());
        barDataSet.setColors(arrayList6);
        barDataSet.setDrawValues(false);
        barDataSet.setHighLightColor(ContextCompat.getColor(barChart.getContext(), R.color.InterfaceShadowStrong));
        barData.addDataSet(barDataSet);
        BarDataSet barDataSet2 = new BarDataSet(arrayList7, entryPortfolioDetailLinearChartBenchmarkComparisonBinding.benchmarkValueLegendLabel.getText().toString());
        barDataSet2.setColors(arrayList8);
        barDataSet2.setDrawValues(false);
        barDataSet2.setHighLightColor(ContextCompat.getColor(barChart.getContext(), R.color.InterfaceShadowStrong));
        barData.addDataSet(barDataSet2);
        barData.setBarWidth(0.4f);
        barData.groupBars(0.0f, 0.3f, 0.1f);
        barData.setDrawValues(false);
        barChart.setData(barData);
        XAxis xAxis = barChart.getXAxis();
        xAxis.setAxisMinimum(0.0f);
        xAxis.setAxisMaximum(setupData$lambda$43$getRangeX(0.4f, 0.1f, 0.3f, arrayList4.size()));
        xAxis.setValueFormatter(new ValueFormatter() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderBenchmarkComparison$setupData$1$3$1
            /* JADX WARN: Code restructure failed: missing block: B:6:0x0043, code lost:
            
                if (r4 == null) goto L8;
             */
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public String getFormattedValue(float value) {
                int i5;
                String str;
                i5 = PortfolioChartViewHolderBenchmarkComparison.setupData$lambda$43$getIndexFromX(arrayList4, barChart, value);
                Pair pair3 = (Pair) CollectionsKt.getOrNull(arrayList4, i5);
                if (pair3 != null) {
                    Date parseServerDate = MfStringUtils.INSTANCE.parseServerDate(((TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) pair3.getFirst()).getFrom());
                    if (parseServerDate != null) {
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(parseServerDate);
                        str = "   " + calendar.get(1) + "   ";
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
        Iterator it = arrayList9.iterator();
        if (it.hasNext()) {
            arrayList = arrayList7;
            double d = 100;
            double value = ((TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) ((Pair) it.next()).getFirst()).getValue() * d;
            while (it.hasNext()) {
                value = Math.min(value, ((TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) ((Pair) it.next()).getFirst()).getValue() * d);
                arrayList9 = arrayList9;
            }
            arrayList2 = arrayList9;
            valueOf = Double.valueOf(value);
        } else {
            arrayList = arrayList7;
            arrayList2 = arrayList9;
            valueOf = null;
        }
        if (valueOf != null) {
            double doubleValue = valueOf.doubleValue();
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                double d2 = 100;
                double doubleValue2 = ((BenchmarkPerformanceHistoryEntity.Item) ((Pair) it2.next()).getSecond()).getValue().doubleValue() * d2;
                while (it2.hasNext()) {
                    double d3 = d2;
                    doubleValue2 = Math.min(doubleValue2, ((BenchmarkPerformanceHistoryEntity.Item) ((Pair) it2.next()).getSecond()).getValue().doubleValue() * d3);
                    d2 = d3;
                }
                valueOf2 = Double.valueOf(doubleValue2);
            } else {
                valueOf2 = null;
            }
            if (valueOf2 != null) {
                float floatValue = BigDecimal.valueOf(Math.min(doubleValue, valueOf2.doubleValue())).setScale(0, RoundingMode.FLOOR).floatValue();
                float f4 = 100.0f;
                float f5 = floatValue / 100.0f;
                Iterator it3 = arrayList2.iterator();
                if (it3.hasNext()) {
                    double d4 = 100;
                    double value2 = ((TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) ((Pair) it3.next()).getFirst()).getValue() * d4;
                    while (it3.hasNext()) {
                        value2 = Math.max(value2, ((TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) ((Pair) it3.next()).getFirst()).getValue() * d4);
                        f4 = f4;
                        it3 = it3;
                    }
                    f = f4;
                    valueOf3 = Double.valueOf(value2);
                } else {
                    f = 100.0f;
                    valueOf3 = null;
                }
                if (valueOf3 != null) {
                    double doubleValue3 = valueOf3.doubleValue();
                    Iterator it4 = arrayList2.iterator();
                    if (it4.hasNext()) {
                        double d5 = 100;
                        double doubleValue4 = ((BenchmarkPerformanceHistoryEntity.Item) ((Pair) it4.next()).getSecond()).getValue().doubleValue() * d5;
                        while (it4.hasNext()) {
                            doubleValue4 = Math.max(doubleValue4, ((BenchmarkPerformanceHistoryEntity.Item) ((Pair) it4.next()).getSecond()).getValue().doubleValue() * d5);
                            f = f;
                        }
                        f2 = f;
                        valueOf4 = Double.valueOf(doubleValue4);
                    } else {
                        f2 = f;
                        valueOf4 = null;
                    }
                    if (valueOf4 != null) {
                        float floatValue2 = BigDecimal.valueOf(Math.max(doubleValue3, valueOf4.doubleValue())).setScale(0, RoundingMode.CEILING).floatValue() / f2;
                        float f6 = (floatValue2 - f5) * 0.25f;
                        axisLeft.setAxisMinimum(f5 - f6);
                        axisLeft.setAxisMaximum(floatValue2 + f6);
                    }
                }
            }
        }
        barChart.setOnChartValueSelectedListener(new PortfolioChartViewHolderBenchmarkComparison$setupData$1$5(arrayList5, arrayList, barChart, arrayList4, entryPortfolioDetailLinearChartBenchmarkComparisonBinding));
        setupData$lambda$43$setup$default(arrayList4, entryPortfolioDetailLinearChartBenchmarkComparisonBinding, null, null, 12, null);
        barChart.setVisibleXRangeMaximum(setupData$lambda$43$getRangeX(0.4f, 0.1f, 0.3f, arrayList4.size() == 6 ? 6.0f : Math.min(arrayList4.size(), 5.35f)));
        barChart.moveViewToX(barChart.getXAxis().mAxisMaximum);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int setupData$lambda$43$getIndexFromX(List<Pair<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity, BenchmarkPerformanceHistoryEntity.Item>> list, BarChart barChart, float f) {
        return MathKt.roundToInt((f * CollectionsKt.getLastIndex(list)) / barChart.getXAxis().mAxisMaximum);
    }

    private static final String setupData$lambda$43$format(Double d) {
        if (d == null) {
            return InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
        }
        String formatPerformance = MfStringUtils.INSTANCE.formatPerformance(d.doubleValue());
        return formatPerformance == null ? InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER : formatPerformance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void setupData$lambda$43$setup$default(List list, EntryPortfolioDetailLinearChartBenchmarkComparisonBinding entryPortfolioDetailLinearChartBenchmarkComparisonBinding, TimeFramedSeriesEntity.TimeFramedSeriesItemEntity timeFramedSeriesItemEntity, BenchmarkPerformanceHistoryEntity.Item item, int i, Object obj) {
        if ((i & 4) != 0) {
            timeFramedSeriesItemEntity = null;
        }
        if ((i & 8) != 0) {
            item = null;
        }
        setupData$lambda$43$setup(list, entryPortfolioDetailLinearChartBenchmarkComparisonBinding, timeFramedSeriesItemEntity, item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupData$lambda$43$setup(List<Pair<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity, BenchmarkPerformanceHistoryEntity.Item>> list, EntryPortfolioDetailLinearChartBenchmarkComparisonBinding entryPortfolioDetailLinearChartBenchmarkComparisonBinding, TimeFramedSeriesEntity.TimeFramedSeriesItemEntity timeFramedSeriesItemEntity, BenchmarkPerformanceHistoryEntity.Item item) {
        Number value;
        Double d = null;
        if (timeFramedSeriesItemEntity == null) {
            Pair pair = (Pair) CollectionsKt.lastOrNull((List) list);
            timeFramedSeriesItemEntity = pair != null ? (TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) pair.getFirst() : null;
        }
        if (item == null) {
            Pair pair2 = (Pair) CollectionsKt.lastOrNull((List) list);
            item = pair2 != null ? (BenchmarkPerformanceHistoryEntity.Item) pair2.getSecond() : null;
        }
        TextView textView = entryPortfolioDetailLinearChartBenchmarkComparisonBinding.date;
        String formatDateMedium = MfStringUtils.INSTANCE.formatDateMedium(timeFramedSeriesItemEntity != null ? timeFramedSeriesItemEntity.getFrom() : null);
        textView.setText(formatDateMedium + " - " + MfStringUtils.INSTANCE.formatDateMedium(timeFramedSeriesItemEntity != null ? timeFramedSeriesItemEntity.getTo() : null));
        entryPortfolioDetailLinearChartBenchmarkComparisonBinding.performanceGrossValue.setText(setupData$lambda$43$format(timeFramedSeriesItemEntity != null ? Double.valueOf(timeFramedSeriesItemEntity.getValue()) : null));
        TextView textView2 = entryPortfolioDetailLinearChartBenchmarkComparisonBinding.benchmarkValue;
        if (item != null && (value = item.getValue()) != null) {
            d = Double.valueOf(value.doubleValue());
        }
        textView2.setText(setupData$lambda$43$format(d));
    }

    private final void init(ShimmerLayout shimmerLayout) {
        ViewUtilsKt.applyShimmerEffect(shimmerLayout);
        shimmerLayout.setVisibility(8);
    }

    private final void show(final ShimmerLayout shimmerLayout, boolean z) {
        if (z) {
            shimmerLayout.post(new Runnable() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderBenchmarkComparison$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    PortfolioChartViewHolderBenchmarkComparison.show$lambda$44(ShimmerLayout.this);
                }
            });
        } else {
            shimmerLayout.stopShimmerAnimation();
            shimmerLayout.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$44(ShimmerLayout shimmerLayout) {
        shimmerLayout.setVisibility(0);
        shimmerLayout.startShimmerAnimation();
    }

    private final void setIcon(ImageView imageView, IconInterface iconInterface) {
        isNotAttached.setUniconsIconWithRoundBGAndHideIfEmpty(imageView, iconInterface, 16, 32, R.color.InterfaceNeutralStrong, R.color.InterfaceNeutralLightest);
    }

    private final void showBenchmarkSelection(Context context, List<BenchmarkEntity> benchmarks, String defaultBenchmarkCode, String selectedBenchmarkCode, final Function1<? super String, Unit> onSelectBenchmark) {
        FragmentManager supportFragmentManager;
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity == null || (supportFragmentManager = parentFragmentActivity.getSupportFragmentManager()) == null) {
            return;
        }
        LayoutInflater from = LayoutInflater.from(context);
        final BottomSheetWrapContentDialog bottomSheetWrapContentDialog = new BottomSheetWrapContentDialog();
        EntryPortfolioDetailBenchmarkSelectionBottomsheetContentBinding inflate = EntryPortfolioDetailBenchmarkSelectionBottomsheetContentBinding.inflate(from);
        inflate.title.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15761xd9ee1269(), new MfSParam[0]));
        MarkdownView markdownView = inflate.markdown;
        markdownView.setLinkColorRes(Integer.valueOf(R.color.TextTitleLight));
        MarkdownView.setText$default(markdownView, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15759xa98f73cd(), new MfSParam[0]), new MarkdownView.MarkdownEntryProvider() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderBenchmarkComparison$showBenchmarkSelection$1$1$1$1
            @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
            public int providesHighlightedTextColorRes() {
                return super.providesHighlightedTextColorRes();
            }

            @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
            public MarkdownView.MarkdownEntry providesMarkdownAlert(String str, int i) {
                return super.providesMarkdownAlert(str, i);
            }

            @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
            public MarkdownView.MarkdownText providesMarkdownFooterNote(String str, Integer num) {
                return super.providesMarkdownFooterNote(str, num);
            }

            @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
            public MarkdownView.MarkdownText providesMarkdownH2(String str, Integer num) {
                return super.providesMarkdownH2(str, num);
            }

            @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
            public MarkdownView.MarkdownText providesMarkdownH3(String str, Integer num) {
                return super.providesMarkdownH3(str, num);
            }

            @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
            public MarkdownView.MarkdownText providesMarkdownH4(String str, Integer num) {
                return super.providesMarkdownH4(str, num);
            }

            @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
            public MarkdownView.MarkdownEntry providesMarkdownImage(Context context2, String str) {
                return super.providesMarkdownImage(context2, str);
            }

            @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
            public MarkdownView.MarkdownText providesMarkdownLink(AppRouter appRouter, String str, Integer num) {
                return super.providesMarkdownLink(appRouter, str, num);
            }

            @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
            public MarkdownView.MarkdownText providesMarkdownList(String str, int i, Integer num) {
                return super.providesMarkdownList(str, i, num);
            }

            @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
            public MarkdownView.MarkdownEntry providesMarkdownSeparator() {
                return super.providesMarkdownSeparator();
            }

            @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
            public MarkdownView.MarkdownText providesMarkdownParagraph(String line, int textStyle, Integer textColorRes) {
                Intrinsics.checkNotNullParameter(line, "line");
                return super.providesMarkdownParagraph(line, R.style.Body2, Integer.valueOf(R.color.TextTitleLight));
            }
        }, null, 4, null);
        LinearLayout linearLayout = inflate.valuesContainer;
        for (final BenchmarkEntity benchmarkEntity : benchmarks) {
            SelectionDetailedView selectionDetailedView = new SelectionDetailedView(context, null, 0, 6, null);
            List createListBuilder = CollectionsKt.createListBuilder();
            if (Intrinsics.areEqual(benchmarkEntity.getCode(), defaultBenchmarkCode)) {
                createListBuilder.add(new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15760xc2f82b03(), new MfSParam[0]), TagView.Style.Info.INSTANCE, null, null, 12, null));
            }
            selectionDetailedView.setBadges(CollectionsKt.build(createListBuilder));
            SelectionDetailedView.setHeader$default(selectionDetailedView, benchmarkEntity.getName(), null, false, 6, null);
            SelectionDetailedView.setText$default(selectionDetailedView, MfS.INSTANCE.smithers("portfolio.performance.section.benchmark-comparison.benchmarks.item.subtitle." + benchmarkEntity.getCode(), new MfSParam[0]), null, null, 6, null);
            SelectionBaseView.showRadioButton$default(selectionDetailedView, Intrinsics.areEqual(benchmarkEntity.getCode(), selectedBenchmarkCode), false, 2, null);
            selectionDetailedView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderBenchmarkComparison$$ExternalSyntheticLambda9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioChartViewHolderBenchmarkComparison.showBenchmarkSelection$lambda$54$lambda$53$lambda$50$lambda$49$lambda$48$lambda$47(Function1.this, benchmarkEntity, bottomSheetWrapContentDialog, view);
                }
            });
            linearLayout.addView(selectionDetailedView);
        }
        ButtonSimple buttonSimple = inflate.ctaClose;
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), false, 2, null);
        buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderBenchmarkComparison$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetWrapContentDialog.this.dismiss();
            }
        });
        Unit unit = Unit.INSTANCE;
        ScrollView root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        bottomSheetWrapContentDialog.show(supportFragmentManager, root);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBenchmarkSelection$lambda$54$lambda$53$lambda$50$lambda$49$lambda$48$lambda$47(Function1 function1, BenchmarkEntity benchmarkEntity, BottomSheetWrapContentDialog bottomSheetWrapContentDialog, View view) {
        function1.invoke(benchmarkEntity.getCode());
        bottomSheetWrapContentDialog.dismiss();
    }
}
