package com.moneyfarm.sections.portfolio.viewholder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.chip.ChipGroup;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.databinding.EntryPortfolioDetailLinearChartBenchmarkComparisonBinding;
import com.moneyfarm.databinding.EntryPortfolioDetailLinearChartBinding;
import com.moneyfarm.databinding.EntryPortfolioDetailLinearChartContributionImpactBinding;
import com.moneyfarm.databinding.EntryPortfolioDetailLinearChartOverviewBinding;
import com.moneyfarm.databinding.EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt;
import com.moneyfarm.sections.portfolio.common.PerformanceSectionData;
import com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioCustomClickAction;
import com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderBenchmarkComparison;
import com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderContributionImpact;
import com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderOverview;
import com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderPastAndFutureReturns;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.moneyfarm.ui.MfChipGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioChartViewHolder.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aBg\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012 \u0010\u0006\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\u0007\u0012\"\u0010\f\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\t0\u000fj\u0002`\u00100\u000e\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0006\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\f\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\t0\u000fj\u0002`\u00100\u000e\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioChartViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryPortfolioDetailLinearChartBinding;", "portfolioId", "", "onQuickActionClick", "Lkotlin/Function2;", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "", "onShowCollapsedActions", "Lkotlin/Function1;", "", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioQuickActionUIModel;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/moneyfarm/databinding/EntryPortfolioDetailLinearChartBinding;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroid/view/ViewGroup;)V", "setItem", "item", "Lcom/moneyfarm/sections/portfolio/models/PortfolioChartViewHolderModel;", "onShowValueBreakdown", "Lkotlin/Function0;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioChartViewHolder extends AbsPortfolioViewHolder {
    private final EntryPortfolioDetailLinearChartBinding binding;
    private final Function2<QuickActionUIModel.ClickAction<? extends PortfolioCustomClickAction>, ITrackableEvent, Unit> onQuickActionClick;
    private final Function1<List<QuickActionUIModel<PortfolioCustomClickAction>>, Unit> onShowCollapsedActions;
    private final String portfolioId;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PortfolioChartViewHolder.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PerformanceSectionData.Type.values().length];
            try {
                iArr[PerformanceSectionData.Type.BenchmarkComparison.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PerformanceSectionData.Type.ContributionImpact.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PerformanceSectionData.Type.Overview.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PerformanceSectionData.Type.PastAndFutureReturns.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PerformanceSectionData.Type.AiAnalysis.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ PortfolioChartViewHolder(EntryPortfolioDetailLinearChartBinding entryPortfolioDetailLinearChartBinding, String str, Function2 function2, Function1 function1, ViewGroup viewGroup, DefaultConstructorMarker defaultConstructorMarker) {
        this(entryPortfolioDetailLinearChartBinding, str, function2, function1, viewGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private PortfolioChartViewHolder(EntryPortfolioDetailLinearChartBinding entryPortfolioDetailLinearChartBinding, String str, Function2<? super QuickActionUIModel.ClickAction<? extends PortfolioCustomClickAction>, ? super ITrackableEvent, Unit> function2, Function1<? super List<QuickActionUIModel<PortfolioCustomClickAction>>, Unit> function1, ViewGroup viewGroup) {
        super(entryPortfolioDetailLinearChartBinding.getRoot(), viewGroup);
        this.binding = entryPortfolioDetailLinearChartBinding;
        this.portfolioId = str;
        this.onQuickActionClick = function2;
        this.onShowCollapsedActions = function1;
        CustomizationUtils.INSTANCE.setAlphaSelector(entryPortfolioDetailLinearChartBinding.title);
        PortfolioChartViewHolderOverview portfolioChartViewHolderOverview = PortfolioChartViewHolderOverview.INSTANCE;
        EntryPortfolioDetailLinearChartOverviewBinding overview = entryPortfolioDetailLinearChartBinding.overview;
        Intrinsics.checkNotNullExpressionValue(overview, "overview");
        portfolioChartViewHolderOverview.init(overview);
        PortfolioChartViewHolderContributionImpact portfolioChartViewHolderContributionImpact = PortfolioChartViewHolderContributionImpact.INSTANCE;
        EntryPortfolioDetailLinearChartContributionImpactBinding contributionImpact = entryPortfolioDetailLinearChartBinding.contributionImpact;
        Intrinsics.checkNotNullExpressionValue(contributionImpact, "contributionImpact");
        portfolioChartViewHolderContributionImpact.init(contributionImpact);
        PortfolioChartViewHolderPastAndFutureReturns portfolioChartViewHolderPastAndFutureReturns = PortfolioChartViewHolderPastAndFutureReturns.INSTANCE;
        EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding pastAndFutureReturns = entryPortfolioDetailLinearChartBinding.pastAndFutureReturns;
        Intrinsics.checkNotNullExpressionValue(pastAndFutureReturns, "pastAndFutureReturns");
        portfolioChartViewHolderPastAndFutureReturns.init(pastAndFutureReturns);
        PortfolioChartViewHolderBenchmarkComparison portfolioChartViewHolderBenchmarkComparison = PortfolioChartViewHolderBenchmarkComparison.INSTANCE;
        EntryPortfolioDetailLinearChartBenchmarkComparisonBinding benchmarkComparison = entryPortfolioDetailLinearChartBinding.benchmarkComparison;
        Intrinsics.checkNotNullExpressionValue(benchmarkComparison, "benchmarkComparison");
        portfolioChartViewHolderBenchmarkComparison.init(benchmarkComparison);
        entryPortfolioDetailLinearChartBinding.aiAnalysis.aiAnalysisComposeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
    }

    /* compiled from: PortfolioChartViewHolder.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\\\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2 \u0010\n\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f0\u000b2\"\u0010\u0010\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\r0\u0013j\u0002`\u00140\u0012\u0012\u0004\u0012\u00020\u000f0\u0011¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioChartViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioChartViewHolder;", "parent", "Landroid/view/ViewGroup;", "portfolioId", "", "onQuickActionClick", "Lkotlin/Function2;", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "", "onShowCollapsedActions", "Lkotlin/Function1;", "", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioQuickActionUIModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioChartViewHolder get(ViewGroup parent, String portfolioId, Function2<? super QuickActionUIModel.ClickAction<? extends PortfolioCustomClickAction>, ? super ITrackableEvent, Unit> onQuickActionClick, Function1<? super List<QuickActionUIModel<PortfolioCustomClickAction>>, Unit> onShowCollapsedActions) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(onQuickActionClick, "onQuickActionClick");
            Intrinsics.checkNotNullParameter(onShowCollapsedActions, "onShowCollapsedActions");
            EntryPortfolioDetailLinearChartBinding inflate = EntryPortfolioDetailLinearChartBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new PortfolioChartViewHolder(inflate, portfolioId, onQuickActionClick, onShowCollapsedActions, parent, null);
        }
    }

    public final void setItem(final PortfolioChartViewHolderModel item, Function0<Unit> onShowValueBreakdown) {
        boolean z;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onShowValueBreakdown, "onShowValueBreakdown");
        EntryPortfolioDetailLinearChartBinding entryPortfolioDetailLinearChartBinding = this.binding;
        PortfolioChartViewHolderModel portfolioChartViewHolderModel = item;
        super.setItem(portfolioChartViewHolderModel);
        entryPortfolioDetailLinearChartBinding.title.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15785getPortfolioPerformanceTitleJxLJQgU(), new MfSParam[0]));
        final MfChipGroup mfChipGroup = entryPortfolioDetailLinearChartBinding.chips;
        Intrinsics.checkNotNull(mfChipGroup);
        MfChipGroup mfChipGroup2 = mfChipGroup;
        final List<PerformanceSectionData> performanceSections = item.getPerformanceSections();
        if (performanceSections.size() <= 1) {
            performanceSections = null;
        }
        if (performanceSections != null) {
            List<PerformanceSectionData> list = performanceSections;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PerformanceSectionData performanceSectionData = (PerformanceSectionData) obj;
                arrayList.add(new MfChipGroup.Item(i, performanceSectionData.getTitle(), null, performanceSectionData.getType() == PerformanceSectionData.Type.AiAnalysis, 4, null));
                i = i2;
            }
            MfChipGroup.setItems$default(mfChipGroup, arrayList, false, 2, null);
            mfChipGroup.setOnCheckedStateChangeListener(new ChipGroup.OnCheckedStateChangeListener() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioChartViewHolder$$ExternalSyntheticLambda0
                @Override // com.google.android.material.chip.ChipGroup.OnCheckedStateChangeListener
                public final void onCheckedChanged(ChipGroup chipGroup, List list2) {
                    PortfolioChartViewHolder.setItem$lambda$12$lambda$8$lambda$5$lambda$4(performanceSections, item, chipGroup, list2);
                }
            });
            z = true;
        } else {
            z = false;
        }
        mfChipGroup2.setVisibility(z ? 0 : 8);
        mfChipGroup.post(new Runnable() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioChartViewHolder$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                PortfolioChartViewHolder.setItem$lambda$12$lambda$8$lambda$7(PortfolioChartViewHolderModel.this, mfChipGroup);
            }
        });
        int i3 = WhenMappings.$EnumSwitchMapping$0[item.getSelectedPerformanceSection().getType().ordinal()];
        if (i3 == 1) {
            CardView root = this.binding.contributionImpact.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(8);
            LinearLayout root2 = this.binding.overview.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            root2.setVisibility(8);
            CardView root3 = this.binding.pastAndFutureReturns.getRoot();
            Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
            root3.setVisibility(8);
            LinearLayout root4 = this.binding.aiAnalysis.getRoot();
            Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)");
            root4.setVisibility(8);
            PortfolioChartViewHolderBenchmarkComparison portfolioChartViewHolderBenchmarkComparison = PortfolioChartViewHolderBenchmarkComparison.INSTANCE;
            EntryPortfolioDetailLinearChartBenchmarkComparisonBinding benchmarkComparison = this.binding.benchmarkComparison;
            Intrinsics.checkNotNullExpressionValue(benchmarkComparison, "benchmarkComparison");
            portfolioChartViewHolderBenchmarkComparison.setup(benchmarkComparison, portfolioChartViewHolderModel, item.getPerformanceBenchmarkComparisonData(), item.getQuickActions(), this.onQuickActionClick, this.onShowCollapsedActions, item.getShowInfoBottomSheet());
            return;
        }
        if (i3 == 2) {
            LinearLayout root5 = this.binding.overview.getRoot();
            Intrinsics.checkNotNullExpressionValue(root5, "getRoot(...)");
            root5.setVisibility(8);
            CardView root6 = this.binding.pastAndFutureReturns.getRoot();
            Intrinsics.checkNotNullExpressionValue(root6, "getRoot(...)");
            root6.setVisibility(8);
            CardView root7 = this.binding.benchmarkComparison.getRoot();
            Intrinsics.checkNotNullExpressionValue(root7, "getRoot(...)");
            root7.setVisibility(8);
            LinearLayout root8 = this.binding.aiAnalysis.getRoot();
            Intrinsics.checkNotNullExpressionValue(root8, "getRoot(...)");
            root8.setVisibility(8);
            PortfolioChartViewHolderContributionImpact portfolioChartViewHolderContributionImpact = PortfolioChartViewHolderContributionImpact.INSTANCE;
            EntryPortfolioDetailLinearChartContributionImpactBinding contributionImpact = this.binding.contributionImpact;
            Intrinsics.checkNotNullExpressionValue(contributionImpact, "contributionImpact");
            portfolioChartViewHolderContributionImpact.setup(contributionImpact, portfolioChartViewHolderModel, item.getPerformanceContributionImpactData(), item.getBlurTexts(), item.getQuickActions(), this.onQuickActionClick, this.onShowCollapsedActions, item.getShowInfoBottomSheet());
            return;
        }
        if (i3 == 3) {
            CardView root9 = this.binding.contributionImpact.getRoot();
            Intrinsics.checkNotNullExpressionValue(root9, "getRoot(...)");
            root9.setVisibility(8);
            CardView root10 = this.binding.pastAndFutureReturns.getRoot();
            Intrinsics.checkNotNullExpressionValue(root10, "getRoot(...)");
            root10.setVisibility(8);
            CardView root11 = this.binding.benchmarkComparison.getRoot();
            Intrinsics.checkNotNullExpressionValue(root11, "getRoot(...)");
            root11.setVisibility(8);
            LinearLayout root12 = this.binding.aiAnalysis.getRoot();
            Intrinsics.checkNotNullExpressionValue(root12, "getRoot(...)");
            root12.setVisibility(8);
            PortfolioChartViewHolderOverview portfolioChartViewHolderOverview = PortfolioChartViewHolderOverview.INSTANCE;
            EntryPortfolioDetailLinearChartOverviewBinding overview = this.binding.overview;
            Intrinsics.checkNotNullExpressionValue(overview, "overview");
            portfolioChartViewHolderOverview.setup(overview, portfolioChartViewHolderModel, item.getPerformanceOverviewData(), item.getBlurTexts(), item.getQuickActions(), this.onQuickActionClick, this.onShowCollapsedActions, onShowValueBreakdown, item.getShowInfoBottomSheet());
            return;
        }
        if (i3 == 4) {
            CardView root13 = this.binding.contributionImpact.getRoot();
            Intrinsics.checkNotNullExpressionValue(root13, "getRoot(...)");
            root13.setVisibility(8);
            LinearLayout root14 = this.binding.overview.getRoot();
            Intrinsics.checkNotNullExpressionValue(root14, "getRoot(...)");
            root14.setVisibility(8);
            CardView root15 = this.binding.benchmarkComparison.getRoot();
            Intrinsics.checkNotNullExpressionValue(root15, "getRoot(...)");
            root15.setVisibility(8);
            LinearLayout root16 = this.binding.aiAnalysis.getRoot();
            Intrinsics.checkNotNullExpressionValue(root16, "getRoot(...)");
            root16.setVisibility(8);
            PortfolioChartViewHolderPastAndFutureReturns portfolioChartViewHolderPastAndFutureReturns = PortfolioChartViewHolderPastAndFutureReturns.INSTANCE;
            EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding pastAndFutureReturns = this.binding.pastAndFutureReturns;
            Intrinsics.checkNotNullExpressionValue(pastAndFutureReturns, "pastAndFutureReturns");
            portfolioChartViewHolderPastAndFutureReturns.setup(pastAndFutureReturns, portfolioChartViewHolderModel, item.getPerformancePastAndFutureReturnsData(), item.getQuickActions(), this.onQuickActionClick, this.onShowCollapsedActions, item.getShowInfoBottomSheet());
            return;
        }
        if (i3 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        CardView root17 = this.binding.contributionImpact.getRoot();
        Intrinsics.checkNotNullExpressionValue(root17, "getRoot(...)");
        root17.setVisibility(8);
        LinearLayout root18 = this.binding.overview.getRoot();
        Intrinsics.checkNotNullExpressionValue(root18, "getRoot(...)");
        root18.setVisibility(8);
        CardView root19 = this.binding.pastAndFutureReturns.getRoot();
        Intrinsics.checkNotNullExpressionValue(root19, "getRoot(...)");
        root19.setVisibility(8);
        CardView root20 = this.binding.benchmarkComparison.getRoot();
        Intrinsics.checkNotNullExpressionValue(root20, "getRoot(...)");
        root20.setVisibility(8);
        LinearLayout root21 = this.binding.aiAnalysis.getRoot();
        Intrinsics.checkNotNullExpressionValue(root21, "getRoot(...)");
        root21.setVisibility(0);
        this.binding.aiAnalysis.aiAnalysisComposeView.setContent(ComposableLambdaKt.composableLambdaInstance(944345966, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioChartViewHolder$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                Unit item$lambda$12$lambda$11;
                item$lambda$12$lambda$11 = PortfolioChartViewHolder.setItem$lambda$12$lambda$11(PortfolioChartViewHolder.this, item, (Composer) obj2, ((Integer) obj3).intValue());
                return item$lambda$12$lambda$11;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$12$lambda$8$lambda$5$lambda$4(List list, PortfolioChartViewHolderModel portfolioChartViewHolderModel, ChipGroup chipGroup, List selectedIds) {
        Intrinsics.checkNotNullParameter(chipGroup, "<unused var>");
        Intrinsics.checkNotNullParameter(selectedIds, "selectedIds");
        Integer num = (Integer) CollectionsKt.firstOrNull(selectedIds);
        if (num != null) {
            PerformanceSectionData performanceSectionData = (PerformanceSectionData) list.get(num.intValue());
            if (Intrinsics.areEqual(performanceSectionData, portfolioChartViewHolderModel.getSelectedPerformanceSection())) {
                return;
            }
            portfolioChartViewHolderModel.getOnPerformanceSectionSelected().invoke(performanceSectionData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$12$lambda$8$lambda$7(PortfolioChartViewHolderModel portfolioChartViewHolderModel, MfChipGroup mfChipGroup) {
        int indexOf = portfolioChartViewHolderModel.getPerformanceSections().indexOf(portfolioChartViewHolderModel.getSelectedPerformanceSection());
        mfChipGroup.setSelectedIds(CollectionsKt.listOf(Integer.valueOf(indexOf)));
        mfChipGroup.smoothScrollToPosition(indexOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$12$lambda$11(final PortfolioChartViewHolder portfolioChartViewHolder, final PortfolioChartViewHolderModel portfolioChartViewHolderModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C175@8434L445,175@8419L460:PortfolioChartViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(944345966, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioChartViewHolder.setItem.<anonymous>.<anonymous> (PortfolioChartViewHolder.kt:175)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1146601074, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioChartViewHolder$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$12$lambda$11$lambda$10;
                    item$lambda$12$lambda$11$lambda$10 = PortfolioChartViewHolder.setItem$lambda$12$lambda$11$lambda$10(PortfolioChartViewHolder.this, portfolioChartViewHolderModel, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$12$lambda$11$lambda$10;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$12$lambda$11$lambda$10(final PortfolioChartViewHolder portfolioChartViewHolder, final PortfolioChartViewHolderModel portfolioChartViewHolderModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C176@8476L381,176@8460L397:PortfolioChartViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1146601074, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioChartViewHolder.setItem.<anonymous>.<anonymous>.<anonymous> (PortfolioChartViewHolder.kt:176)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(317260690, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioChartViewHolder$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$12$lambda$11$lambda$10$lambda$9;
                    item$lambda$12$lambda$11$lambda$10$lambda$9 = PortfolioChartViewHolder.setItem$lambda$12$lambda$11$lambda$10$lambda$9(PortfolioChartViewHolder.this, portfolioChartViewHolderModel, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$12$lambda$11$lambda$10$lambda$9;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$12$lambda$11$lambda$10$lambda$9(PortfolioChartViewHolder portfolioChartViewHolder, PortfolioChartViewHolderModel portfolioChartViewHolderModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C177@8506L325:PortfolioChartViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(317260690, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioChartViewHolder.setItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioChartViewHolder.kt:177)");
            }
            AiAnalysisScreenKt.AiAnalysisScreen(portfolioChartViewHolder.portfolioId, null, portfolioChartViewHolderModel.getQuickActions(), portfolioChartViewHolder.onQuickActionClick, portfolioChartViewHolder.onShowCollapsedActions, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
