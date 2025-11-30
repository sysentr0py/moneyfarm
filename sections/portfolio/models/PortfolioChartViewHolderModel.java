package com.moneyfarm.sections.portfolio.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.HistorySeries;
import com.moneyfarm.sections.portfolio.common.PerformanceBenchmarkComparisonData;
import com.moneyfarm.sections.portfolio.common.PerformanceContributionImpactData;
import com.moneyfarm.sections.portfolio.common.PerformanceOverviewData;
import com.moneyfarm.sections.portfolio.common.PerformancePastAndFutureReturnsData;
import com.moneyfarm.sections.portfolio.common.PerformanceSectionData;
import com.moneyfarm.sections.portfolio.common.TimeFramesData;
import com.moneyfarm.sections.portfolio.common.ValueBreakdownData;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.moneyfarm.ui.models.TimeFrame;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioChartViewHolderModel.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B¿\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\u0016\u0010\u0011\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00130\u0012j\u0002`\u00140\u0003\u00128\b\u0002\u0010\u0015\u001a2\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\b0\u0016\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J^\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u00109\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010;\u001a\u00020\u001dR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R!\u0010\u0011\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00130\u0012j\u0002`\u00140\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010#RA\u0010\u0015\u001a2\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\b0\u0016¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b3\u00104¨\u0006<"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioChartViewHolderModel;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "performanceSections", "", "Lcom/moneyfarm/sections/portfolio/common/PerformanceSectionData;", "selectedPerformanceSection", "onPerformanceSectionSelected", "Lkotlin/Function1;", "", "performanceOverviewData", "Lcom/moneyfarm/sections/portfolio/common/PerformanceOverviewData;", "performanceContributionImpactData", "Lcom/moneyfarm/sections/portfolio/common/PerformanceContributionImpactData;", "performancePastAndFutureReturnsData", "Lcom/moneyfarm/sections/portfolio/common/PerformancePastAndFutureReturnsData;", "performanceBenchmarkComparisonData", "Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData;", "quickActions", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioQuickActionUIModel;", "showInfoBottomSheet", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "title", "markdown", "blurTexts", "", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "<init>", "(Ljava/util/List;Lcom/moneyfarm/sections/portfolio/common/PerformanceSectionData;Lkotlin/jvm/functions/Function1;Lcom/moneyfarm/sections/portfolio/common/PerformanceOverviewData;Lcom/moneyfarm/sections/portfolio/common/PerformanceContributionImpactData;Lcom/moneyfarm/sections/portfolio/common/PerformancePastAndFutureReturnsData;Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData;Ljava/util/List;Lkotlin/jvm/functions/Function2;ZLcom/moneyfarm/ui/viewholder/ViewHolderState;)V", "getPerformanceSections", "()Ljava/util/List;", "getSelectedPerformanceSection", "()Lcom/moneyfarm/sections/portfolio/common/PerformanceSectionData;", "getOnPerformanceSectionSelected", "()Lkotlin/jvm/functions/Function1;", "getPerformanceOverviewData", "()Lcom/moneyfarm/sections/portfolio/common/PerformanceOverviewData;", "getPerformanceContributionImpactData", "()Lcom/moneyfarm/sections/portfolio/common/PerformanceContributionImpactData;", "getPerformancePastAndFutureReturnsData", "()Lcom/moneyfarm/sections/portfolio/common/PerformancePastAndFutureReturnsData;", "getPerformanceBenchmarkComparisonData", "()Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData;", "getQuickActions", "getShowInfoBottomSheet", "()Lkotlin/jvm/functions/Function2;", "getBlurTexts", "()Z", "cloneWithParams", "selectedTimeFrame", "Lcom/moneyfarm/ui/models/TimeFrame;", "selectedTimeFrameDates", "series", "Lcom/moneyfarm/data/publicApi/HistorySeries;", "loading", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioChartViewHolderModel extends AbsPortfolioViewHolderModel {
    public static final int $stable = 8;
    private final boolean blurTexts;
    private final Function1<PerformanceSectionData, Unit> onPerformanceSectionSelected;
    private final PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData;
    private final PerformanceContributionImpactData performanceContributionImpactData;
    private final PerformanceOverviewData performanceOverviewData;
    private final PerformancePastAndFutureReturnsData performancePastAndFutureReturnsData;
    private final List<PerformanceSectionData> performanceSections;
    private final List<QuickActionUIModel<PortfolioCustomClickAction>> quickActions;
    private final PerformanceSectionData selectedPerformanceSection;
    private final Function2<String, String, Unit> showInfoBottomSheet;

    public final List<PerformanceSectionData> getPerformanceSections() {
        return this.performanceSections;
    }

    public final PerformanceSectionData getSelectedPerformanceSection() {
        return this.selectedPerformanceSection;
    }

    public /* synthetic */ PortfolioChartViewHolderModel(List list, PerformanceSectionData performanceSectionData, Function1 function1, PerformanceOverviewData performanceOverviewData, PerformanceContributionImpactData performanceContributionImpactData, PerformancePastAndFutureReturnsData performancePastAndFutureReturnsData, PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData, List list2, Function2 function2, boolean z, ViewHolderState viewHolderState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, performanceSectionData, (i & 4) != 0 ? new Function1() { // from class: com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit _init_$lambda$0;
                _init_$lambda$0 = PortfolioChartViewHolderModel._init_$lambda$0((PerformanceSectionData) obj);
                return _init_$lambda$0;
            }
        } : function1, (i & 8) != 0 ? new PerformanceOverviewData(null, null, null, null, null, false, null, null, null, 511, null) : performanceOverviewData, (i & 16) != 0 ? new PerformanceContributionImpactData(null, null, null, null, null, 0L, 0L, 127, null) : performanceContributionImpactData, (i & 32) != 0 ? new PerformancePastAndFutureReturnsData(null, null, null, null, null, null, null, 127, null) : performancePastAndFutureReturnsData, (i & 64) != 0 ? new PerformanceBenchmarkComparisonData(null, null, null, null, null, null, null, null, 255, null) : performanceBenchmarkComparisonData, list2, (i & 256) != 0 ? new Function2() { // from class: com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit _init_$lambda$1;
                _init_$lambda$1 = PortfolioChartViewHolderModel._init_$lambda$1((String) obj, (String) obj2);
                return _init_$lambda$1;
            }
        } : function2, (i & 512) != 0 ? false : z, viewHolderState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(PerformanceSectionData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<PerformanceSectionData, Unit> getOnPerformanceSectionSelected() {
        return this.onPerformanceSectionSelected;
    }

    public final PerformanceOverviewData getPerformanceOverviewData() {
        return this.performanceOverviewData;
    }

    public final PerformanceContributionImpactData getPerformanceContributionImpactData() {
        return this.performanceContributionImpactData;
    }

    public final PerformancePastAndFutureReturnsData getPerformancePastAndFutureReturnsData() {
        return this.performancePastAndFutureReturnsData;
    }

    public final PerformanceBenchmarkComparisonData getPerformanceBenchmarkComparisonData() {
        return this.performanceBenchmarkComparisonData;
    }

    public final List<QuickActionUIModel<PortfolioCustomClickAction>> getQuickActions() {
        return this.quickActions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<String, String, Unit> getShowInfoBottomSheet() {
        return this.showInfoBottomSheet;
    }

    public final boolean getBlurTexts() {
        return this.blurTexts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioChartViewHolderModel(List<PerformanceSectionData> performanceSections, PerformanceSectionData selectedPerformanceSection, Function1<? super PerformanceSectionData, Unit> onPerformanceSectionSelected, PerformanceOverviewData performanceOverviewData, PerformanceContributionImpactData performanceContributionImpactData, PerformancePastAndFutureReturnsData performancePastAndFutureReturnsData, PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData, List<QuickActionUIModel<PortfolioCustomClickAction>> quickActions, Function2<? super String, ? super String, Unit> showInfoBottomSheet, boolean z, ViewHolderState state) {
        super(state, AbsPortfolioViewHolderModel.Weight.Chart, "portfolio-chart", PortfolioDetailCardType.PerformanceChart, null, null, null);
        Intrinsics.checkNotNullParameter(performanceSections, "performanceSections");
        Intrinsics.checkNotNullParameter(selectedPerformanceSection, "selectedPerformanceSection");
        Intrinsics.checkNotNullParameter(onPerformanceSectionSelected, "onPerformanceSectionSelected");
        Intrinsics.checkNotNullParameter(performanceOverviewData, "performanceOverviewData");
        Intrinsics.checkNotNullParameter(performanceContributionImpactData, "performanceContributionImpactData");
        Intrinsics.checkNotNullParameter(performancePastAndFutureReturnsData, "performancePastAndFutureReturnsData");
        Intrinsics.checkNotNullParameter(performanceBenchmarkComparisonData, "performanceBenchmarkComparisonData");
        Intrinsics.checkNotNullParameter(quickActions, "quickActions");
        Intrinsics.checkNotNullParameter(showInfoBottomSheet, "showInfoBottomSheet");
        Intrinsics.checkNotNullParameter(state, "state");
        this.performanceSections = performanceSections;
        this.selectedPerformanceSection = selectedPerformanceSection;
        this.onPerformanceSectionSelected = onPerformanceSectionSelected;
        this.performanceOverviewData = performanceOverviewData;
        this.performanceContributionImpactData = performanceContributionImpactData;
        this.performancePastAndFutureReturnsData = performancePastAndFutureReturnsData;
        this.performanceBenchmarkComparisonData = performanceBenchmarkComparisonData;
        this.quickActions = quickActions;
        this.showInfoBottomSheet = showInfoBottomSheet;
        this.blurTexts = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PortfolioChartViewHolderModel cloneWithParams$default(PortfolioChartViewHolderModel portfolioChartViewHolderModel, PerformanceSectionData performanceSectionData, TimeFrame timeFrame, String str, List list, PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData, ViewHolderState viewHolderState, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            performanceSectionData = null;
        }
        if ((i & 2) != 0) {
            timeFrame = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            list = null;
        }
        if ((i & 16) != 0) {
            performanceBenchmarkComparisonData = null;
        }
        if ((i & 32) != 0) {
            viewHolderState = null;
        }
        if ((i & 64) != 0) {
            z = false;
        }
        return portfolioChartViewHolderModel.cloneWithParams(performanceSectionData, timeFrame, str, list, performanceBenchmarkComparisonData, viewHolderState, z);
    }

    public final PortfolioChartViewHolderModel cloneWithParams(PerformanceSectionData selectedPerformanceSection, TimeFrame selectedTimeFrame, String selectedTimeFrameDates, List<HistorySeries> series, PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData, ViewHolderState state, boolean loading) {
        List<PerformanceSectionData> list = this.performanceSections;
        PerformanceSectionData performanceSectionData = selectedPerformanceSection == null ? this.selectedPerformanceSection : selectedPerformanceSection;
        Function1<PerformanceSectionData, Unit> function1 = this.onPerformanceSectionSelected;
        PerformanceOverviewData performanceOverviewData = this.performanceOverviewData;
        TimeFramesData copy$default = TimeFramesData.copy$default(performanceOverviewData.getTimeFramesData(), null, selectedTimeFrame == null ? performanceOverviewData.getTimeFramesData().getSelectedTimeFrame() : selectedTimeFrame, selectedTimeFrameDates == null ? performanceOverviewData.getTimeFramesData().getSelectedTimeFrameDates() : selectedTimeFrameDates, 0L, 0L, null, 57, null);
        List<HistorySeries> series2 = series == null ? performanceOverviewData.getSeries() : series;
        ValueBreakdownData valueBreakdown = performanceOverviewData.getValueBreakdown();
        PerformanceOverviewData copy$default2 = PerformanceOverviewData.copy$default(performanceOverviewData, copy$default, series2, null, null, null, false, null, valueBreakdown != null ? ValueBreakdownData.copy$default(valueBreakdown, null, null, null, null, copy$default, loading, 15, null) : null, null, 380, null);
        PerformanceContributionImpactData performanceContributionImpactData = this.performanceContributionImpactData;
        return new PortfolioChartViewHolderModel(list, performanceSectionData, function1, copy$default2, PerformanceContributionImpactData.copy$default(performanceContributionImpactData, null, selectedTimeFrame == null ? performanceContributionImpactData.getSelectedTimeFrame() : selectedTimeFrame, selectedTimeFrameDates == null ? performanceContributionImpactData.getSelectedTimeFrameDates() : selectedTimeFrameDates, null, series == null ? performanceContributionImpactData.getSeries() : series, 0L, 0L, b.k, null), this.performancePastAndFutureReturnsData, performanceBenchmarkComparisonData == null ? this.performanceBenchmarkComparisonData : performanceBenchmarkComparisonData, this.quickActions, this.showInfoBottomSheet, this.blurTexts, state == null ? getState() : state);
    }
}
