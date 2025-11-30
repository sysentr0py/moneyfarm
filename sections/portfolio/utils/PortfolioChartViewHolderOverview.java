package com.moneyfarm.sections.portfolio.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.mikephil.charting.charts.LineChart;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.data.p002enum.PerformanceType;
import com.moneyfarm.data.publicApi.HistorySeries;
import com.moneyfarm.databinding.EntryPortfolioDetailLinearChartOverviewBinding;
import com.moneyfarm.databinding.EntryPortfolioDetailLinearChartTimeFramesBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.portfolio.common.IsaCashBreakdownData;
import com.moneyfarm.sections.portfolio.common.PerformanceOverviewData;
import com.moneyfarm.sections.portfolio.common.TimeFramesData;
import com.moneyfarm.sections.portfolio.common.ValueBreakdownData;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioCustomClickAction;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.moneyfarm.ui.BlurTextView;
import com.moneyfarm.ui.TagView;
import com.moneyfarm.ui.models.TimeFrame;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Device;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* compiled from: PortfolioChartViewHolderOverview.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007JÊ\u0001\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0016\u0010\u000f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00120\u0011j\u0002`\u00130\u00102 \u0010\u0014\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00050\u00152\"\u0010\u0018\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00120\u0011j\u0002`\u00130\u0010\u0012\u0004\u0012\u00020\u00050\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b26\u0010\u001c\u001a2\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00050\u0015¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/portfolio/utils/PortfolioChartViewHolderOverview;", "", "<init>", "()V", Session.JsonKeys.INIT, "", "binding", "Lcom/moneyfarm/databinding/EntryPortfolioDetailLinearChartOverviewBinding;", "setup", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "performanceOverviewData", "Lcom/moneyfarm/sections/portfolio/common/PerformanceOverviewData;", "blurTexts", "", "quickActions", "", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioQuickActionUIModel;", "onQuickActionClick", "Lkotlin/Function2;", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "onShowCollapsedActions", "Lkotlin/Function1;", "onShowValueBreakdown", "Lkotlin/Function0;", "showInfoBottomSheet", "", "Lkotlin/ParameterName;", "name", "title", "markdown", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioChartViewHolderOverview {
    public static final int $stable = 0;
    public static final PortfolioChartViewHolderOverview INSTANCE = new PortfolioChartViewHolderOverview();

    /* compiled from: PortfolioChartViewHolderOverview.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
            int[] iArr2 = new int[ViewHolderState.values().length];
            try {
                iArr2[ViewHolderState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ViewHolderState.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private PortfolioChartViewHolderOverview() {
    }

    public final void init(EntryPortfolioDetailLinearChartOverviewBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        binding.marketValueLegendLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13944getHeadlineFiguresTotalMarketValueJxLJQgU(), new MfSParam[0]));
        binding.netContributionsLegendLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13931getHeadlineFiguresNetContributionsJxLJQgU(), new MfSParam[0]));
        binding.secondaryValue.setBlurSupport(true);
        binding.marketValue.setBlurSupport(true);
        binding.netContributions.setBlurSupport(true);
        LineChart lineChart = binding.chart;
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons = PortfolioChartViewHolderCommons.INSTANCE;
        Intrinsics.checkNotNull(lineChart);
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        portfolioChartViewHolderCommons.init(lineChart, context, R.drawable.chart_handler_secondary_main);
    }

    public final void setup(final EntryPortfolioDetailLinearChartOverviewBinding binding, AbsPortfolioViewHolderModel model, final PerformanceOverviewData performanceOverviewData, final boolean blurTexts, List<QuickActionUIModel<PortfolioCustomClickAction>> quickActions, Function2<? super QuickActionUIModel.ClickAction<? extends PortfolioCustomClickAction>, ? super ITrackableEvent, Unit> onQuickActionClick, Function1<? super List<QuickActionUIModel<PortfolioCustomClickAction>>, Unit> onShowCollapsedActions, final Function0<Unit> onShowValueBreakdown, final Function2<? super String, ? super String, Unit> showInfoBottomSheet) {
        List<Double> values;
        String str;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(performanceOverviewData, "performanceOverviewData");
        Intrinsics.checkNotNullParameter(quickActions, "quickActions");
        Intrinsics.checkNotNullParameter(onQuickActionClick, "onQuickActionClick");
        Intrinsics.checkNotNullParameter(onShowCollapsedActions, "onShowCollapsedActions");
        Intrinsics.checkNotNullParameter(onShowValueBreakdown, "onShowValueBreakdown");
        Intrinsics.checkNotNullParameter(showInfoBottomSheet, "showInfoBottomSheet");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        int i = WhenMappings.$EnumSwitchMapping$1[model.getState().ordinal()];
        if (i == 1) {
            binding.mainContent.setAlpha(0.25f);
            return;
        }
        if (i != 2) {
            return;
        }
        binding.mainContent.setAlpha(1.0f);
        PerformanceOverviewData.SecondaryValueData secondaryValue = performanceOverviewData.getSecondaryValue();
        if (performanceOverviewData.getShowPerformance() && secondaryValue != null && !secondaryValue.getValues().isEmpty()) {
            BlurTextView secondaryValue2 = binding.secondaryValue;
            Intrinsics.checkNotNullExpressionValue(secondaryValue2, "secondaryValue");
            secondaryValue2.setVisibility(0);
            TextView textView = binding.secondaryValueLegendLabel;
            textView.setText(secondaryValue.getLabel());
            final String infoTitle = secondaryValue.getInfoTitle();
            final String infoDescription = secondaryValue.getInfoDescription();
            String str2 = infoTitle;
            if (str2 != null && str2.length() != 0 && (str = infoDescription) != null && str.length() != 0) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderOverview$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Function2.this.invoke(infoTitle, infoDescription);
                    }
                });
                PortfolioChartViewHolderCommons portfolioChartViewHolderCommons = PortfolioChartViewHolderCommons.INSTANCE;
                Intrinsics.checkNotNull(textView);
                portfolioChartViewHolderCommons.setupInfoMode(textView);
            }
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(0);
            Intrinsics.checkNotNull(textView);
        } else {
            BlurTextView secondaryValue3 = binding.secondaryValue;
            Intrinsics.checkNotNullExpressionValue(secondaryValue3, "secondaryValue");
            secondaryValue3.setVisibility(8);
            TextView secondaryValueLegendLabel = binding.secondaryValueLegendLabel;
            Intrinsics.checkNotNullExpressionValue(secondaryValueLegendLabel, "secondaryValueLegendLabel");
            secondaryValueLegendLabel.setVisibility(8);
        }
        final List<HistorySeries> series = performanceOverviewData.getSeries();
        HistorySeries historySeries = (HistorySeries) CollectionsKt.lastOrNull((List) series);
        PerformanceOverviewData.SecondaryValueData secondaryValue4 = performanceOverviewData.getSecondaryValue();
        setup$lambda$20$setup$default(binding, blurTexts, performanceOverviewData, historySeries, (secondaryValue4 == null || (values = secondaryValue4.getValues()) == null) ? null : (Double) CollectionsKt.lastOrNull((List) values), false, 32, null);
        final TimeFramesData timeFramesData = performanceOverviewData.getTimeFramesData();
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons2 = PortfolioChartViewHolderCommons.INSTANCE;
        EntryPortfolioDetailLinearChartTimeFramesBinding timeFrames = binding.timeFrames;
        Intrinsics.checkNotNullExpressionValue(timeFrames, "timeFrames");
        portfolioChartViewHolderCommons2.setup(timeFrames, timeFramesData.getTimeFrames(), timeFramesData.getSelectedTimeFrame(), timeFramesData.getMinDateMillis(), timeFramesData.getMaxDateMillis(), new Function1() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderOverview$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = PortfolioChartViewHolderOverview.setup$lambda$20$lambda$9$lambda$8(TimeFramesData.this, (TimeFrame) obj);
                return unit;
            }
        });
        LineChart lineChart = binding.chart;
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons3 = PortfolioChartViewHolderCommons.INSTANCE;
        Intrinsics.checkNotNull(lineChart);
        portfolioChartViewHolderCommons3.setupXAxisValueFormatter(lineChart, series);
        PortfolioChartViewHolderCommons.INSTANCE.setupData(lineChart, series);
        PortfolioChartViewHolderCommons.INSTANCE.setupTouchBehaviour(lineChart, new Function1() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderOverview$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = PortfolioChartViewHolderOverview.setup$lambda$20$lambda$12$lambda$10(PerformanceOverviewData.this, series, binding, blurTexts, (HistorySeries) obj);
                return unit;
            }
        }, new Function0() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderOverview$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = PortfolioChartViewHolderOverview.setup$lambda$20$lambda$12$lambda$11(series, performanceOverviewData, binding, blurTexts);
                return unit;
            }
        });
        PortfolioChartViewHolderCommons portfolioChartViewHolderCommons4 = PortfolioChartViewHolderCommons.INSTANCE;
        ComposeView quickActionsContainer = binding.quickActionsContainer;
        Intrinsics.checkNotNullExpressionValue(quickActionsContainer, "quickActionsContainer");
        portfolioChartViewHolderCommons4.setupQuickActions(quickActionsContainer, quickActions, onQuickActionClick, onShowCollapsedActions);
        binding.valueBreakdownContainer.setContent(ComposableLambdaKt.composableLambdaInstance(582289878, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderOverview$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit;
                unit = PortfolioChartViewHolderOverview.setup$lambda$20$lambda$19(PerformanceOverviewData.this, onShowValueBreakdown, (Composer) obj, ((Integer) obj2).intValue());
                return unit;
            }
        }));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        if (r0 == null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void setup$lambda$20$setupPerformance(EntryPortfolioDetailLinearChartOverviewBinding entryPortfolioDetailLinearChartOverviewBinding, PerformanceOverviewData performanceOverviewData, HistorySeries historySeries) {
        String m12700smithersCeaDx_A;
        TagView.Style.Neutral neutral;
        Pair pair;
        Pair pair2;
        Drawable drawable;
        TagView tagView = entryPortfolioDetailLinearChartOverviewBinding.performance;
        Function0<String> staticPerformanceLabelGetter = performanceOverviewData.getStaticPerformanceLabelGetter();
        boolean z = true;
        if (staticPerformanceLabelGetter != null) {
            String invoke = staticPerformanceLabelGetter.invoke();
            String str = invoke;
            if (str == null || str.length() == 0) {
                pair2 = TuplesKt.to(null, null);
            } else {
                pair2 = TuplesKt.to(invoke, TagView.Style.Positive.INSTANCE);
            }
        }
        if (historySeries == null) {
            pair = TuplesKt.to(null, null);
        } else {
            Double performance = historySeries.getPerformance(performanceOverviewData.getPerformanceType());
            double doubleValue = performance != null ? performance.doubleValue() : 0.0d;
            String formatPerformance = MfStringUtils.INSTANCE.formatPerformance(doubleValue);
            PerformanceType performanceType = performanceOverviewData.getPerformanceType();
            int i = performanceType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[performanceType.ordinal()];
            if (i == 1) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15757xdfa0a3c6(), new MfSParam[0]);
            } else if (i == 2) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15758x311a86c3(), new MfSParam[0]);
            } else {
                m12700smithersCeaDx_A = "";
            }
            String str2 = formatPerformance + StringUtils.SPACE + m12700smithersCeaDx_A;
            if (doubleValue > 0.0d) {
                neutral = TagView.Style.Positive.INSTANCE;
            } else if (doubleValue < 0.0d) {
                neutral = TagView.Style.Negative.INSTANCE;
            } else {
                neutral = TagView.Style.Neutral.INSTANCE;
            }
            pair = TuplesKt.to(str2, neutral);
        }
        pair2 = pair;
        String str3 = (String) pair2.component1();
        TagView.Style style = (TagView.Style) pair2.component2();
        Intrinsics.checkNotNull(tagView);
        TagView tagView2 = tagView;
        if (style == null || str3 == null) {
            z = false;
        } else {
            tagView.setStyle(style);
            tagView.setText(str3);
            if (performanceOverviewData.getPerformanceTypeCta() != null) {
                HugeIcons icon = HugeIcons.INSTANCE.getIcon("arrow-down-01");
                Context context = tagView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                drawable = icon.drawable(context, 12, 3, style.getTextColor());
            } else {
                drawable = null;
            }
            tagView.setCompoundDrawables(null, null, drawable, null);
            tagView.setOnClickListener(performanceOverviewData.getPerformanceTypeCta());
        }
        tagView2.setVisibility(z ? 0 : 8);
    }

    static /* synthetic */ void setup$lambda$20$setup$default(EntryPortfolioDetailLinearChartOverviewBinding entryPortfolioDetailLinearChartOverviewBinding, boolean z, PerformanceOverviewData performanceOverviewData, HistorySeries historySeries, Double d, boolean z2, int i, Object obj) {
        if ((i & 32) != 0) {
            z2 = false;
        }
        setup$lambda$20$setup(entryPortfolioDetailLinearChartOverviewBinding, z, performanceOverviewData, historySeries, d, z2);
    }

    private static final void setup$lambda$20$setup(EntryPortfolioDetailLinearChartOverviewBinding entryPortfolioDetailLinearChartOverviewBinding, boolean z, PerformanceOverviewData performanceOverviewData, HistorySeries historySeries, Double d, boolean z2) {
        String selectedTimeFrameDates;
        BlurTextView secondaryValue = entryPortfolioDetailLinearChartOverviewBinding.secondaryValue;
        Intrinsics.checkNotNullExpressionValue(secondaryValue, "secondaryValue");
        if (secondaryValue.getVisibility() == 0) {
            entryPortfolioDetailLinearChartOverviewBinding.secondaryValue.setText(d != null ? MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d.doubleValue(), false, false, (String) null, false, 30, (Object) null) : null, Boolean.valueOf(z));
        }
        entryPortfolioDetailLinearChartOverviewBinding.marketValue.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, historySeries != null ? historySeries.getMarketValue() : 0.0d, false, false, (String) null, false, 30, (Object) null), Boolean.valueOf(z));
        entryPortfolioDetailLinearChartOverviewBinding.netContributions.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, historySeries != null ? historySeries.getNetContribution() : 0.0d, false, false, (String) null, false, 30, (Object) null), Boolean.valueOf(z));
        if (!performanceOverviewData.getShowPerformance() || historySeries == null) {
            setup$lambda$20$setupPerformance(entryPortfolioDetailLinearChartOverviewBinding, performanceOverviewData, historySeries);
            TextView date = entryPortfolioDetailLinearChartOverviewBinding.date;
            Intrinsics.checkNotNullExpressionValue(date, "date");
            DSExtensionsKt.setTextAndHideIfEmpty(date, MfStringUtils.INSTANCE.formatDateMedium(historySeries != null ? historySeries.getDate() : null));
            LineChart chart = entryPortfolioDetailLinearChartOverviewBinding.chart;
            Intrinsics.checkNotNullExpressionValue(chart, "chart");
            chart.setVisibility(8);
            ConstraintLayout root = entryPortfolioDetailLinearChartOverviewBinding.timeFrames.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(8);
            return;
        }
        LineChart chart2 = entryPortfolioDetailLinearChartOverviewBinding.chart;
        Intrinsics.checkNotNullExpressionValue(chart2, "chart");
        chart2.setVisibility(0);
        ConstraintLayout root2 = entryPortfolioDetailLinearChartOverviewBinding.timeFrames.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        root2.setVisibility(0);
        LineChart chart3 = entryPortfolioDetailLinearChartOverviewBinding.chart;
        Intrinsics.checkNotNullExpressionValue(chart3, "chart");
        isNotAttached.performHapticFeedback(chart3);
        setup$lambda$20$setupPerformance(entryPortfolioDetailLinearChartOverviewBinding, performanceOverviewData, historySeries);
        TextView date2 = entryPortfolioDetailLinearChartOverviewBinding.date;
        Intrinsics.checkNotNullExpressionValue(date2, "date");
        if (z2) {
            selectedTimeFrameDates = MfStringUtils.INSTANCE.formatDateMedium(historySeries.getDate());
        } else {
            selectedTimeFrameDates = performanceOverviewData.getTimeFramesData().getSelectedTimeFrameDates();
        }
        DSExtensionsKt.setTextAndHideIfEmpty(date2, selectedTimeFrameDates);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$20$lambda$9$lambda$8(TimeFramesData timeFramesData, TimeFrame item) {
        Intrinsics.checkNotNullParameter(item, "item");
        timeFramesData.getOnTimeFrameSelected().invoke(item);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$20$lambda$12$lambda$10(PerformanceOverviewData performanceOverviewData, List list, EntryPortfolioDetailLinearChartOverviewBinding entryPortfolioDetailLinearChartOverviewBinding, boolean z, HistorySeries historySeries) {
        List<Double> values;
        PerformanceOverviewData.SecondaryValueData secondaryValue = performanceOverviewData.getSecondaryValue();
        setup$lambda$20$setup(entryPortfolioDetailLinearChartOverviewBinding, z, performanceOverviewData, historySeries, (secondaryValue == null || (values = secondaryValue.getValues()) == null) ? null : (Double) CollectionsKt.getOrNull(values, CollectionsKt.indexOf((List<? extends HistorySeries>) list, historySeries)), true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$20$lambda$12$lambda$11(List list, PerformanceOverviewData performanceOverviewData, EntryPortfolioDetailLinearChartOverviewBinding entryPortfolioDetailLinearChartOverviewBinding, boolean z) {
        List<Double> values;
        HistorySeries historySeries = (HistorySeries) CollectionsKt.lastOrNull(list);
        PerformanceOverviewData.SecondaryValueData secondaryValue = performanceOverviewData.getSecondaryValue();
        setup$lambda$20$setup$default(entryPortfolioDetailLinearChartOverviewBinding, z, performanceOverviewData, historySeries, (secondaryValue == null || (values = secondaryValue.getValues()) == null) ? null : (Double) CollectionsKt.lastOrNull((List) values), false, 32, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$20$lambda$19(final PerformanceOverviewData performanceOverviewData, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C222@10639L1641,222@10624L1656:PortfolioChartViewHolderOverview.kt#cqgxww");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(582289878, i, -1, "com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderOverview.setup.<anonymous>.<anonymous> (PortfolioChartViewHolderOverview.kt:222)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(9994066, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderOverview$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = PortfolioChartViewHolderOverview.setup$lambda$20$lambda$19$lambda$18(PerformanceOverviewData.this, function0, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit setup$lambda$20$lambda$19$lambda$18(PerformanceOverviewData performanceOverviewData, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:PortfolioChartViewHolderOverview.kt#cqgxww");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(9994066, i, -1, "com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderOverview.setup.<anonymous>.<anonymous>.<anonymous> (PortfolioChartViewHolderOverview.kt:223)");
            }
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null);
            IsaCashBreakdownData isaCashBreakdown = performanceOverviewData.getIsaCashBreakdown();
            if (isaCashBreakdown instanceof IsaCashBreakdownData.Error) {
                composer.startReplaceGroup(1381306003);
                ComposerKt.sourceInformation(composer, "239@11467L253");
                IsaCashBreakdownData.Error error = (IsaCashBreakdownData.Error) isaCashBreakdown;
                AlertKt.Alert(error.getTitle(), error.getMessage(), m1225paddingqDBjuR0$default, error.getAlertStyle(), null, false, composer, 0, 48);
                composer.endReplaceGroup();
            } else if (isaCashBreakdown instanceof IsaCashBreakdownData.Success) {
                composer.startReplaceGroup(1014399641);
                ComposerKt.sourceInformation(composer, "246@11834L86,246@11785L135");
                String ctaShowLabel = ((IsaCashBreakdownData.Success) isaCashBreakdown).getData().getCtaShowLabel();
                ComposerKt.sourceInformationMarkerStart(composer, 1014401160, "CC(remember):PortfolioChartViewHolderOverview.kt#9igjgp");
                boolean changed = composer.changed(function0);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderOverview$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit unit;
                            unit = PortfolioChartViewHolderOverview.setup$lambda$20$lambda$19$lambda$18$lambda$14$lambda$13(Function0.this);
                            return unit;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                setup$lambda$20$lambda$19$lambda$18$valueBreakdownEntryPoint(m1225paddingqDBjuR0$default, ctaShowLabel, (Function0) rememberedValue, composer, 0);
                composer.endReplaceGroup();
            } else {
                if (isaCashBreakdown != null) {
                    composer.startReplaceGroup(1014386339);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(1381832166);
                ComposerKt.sourceInformation(composer, "");
                ValueBreakdownData valueBreakdown = performanceOverviewData.getValueBreakdown();
                if (valueBreakdown == null) {
                    composer.startReplaceGroup(1381832165);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(1381832166);
                    ComposerKt.sourceInformation(composer, "*251@12108L94,251@12054L148");
                    String ctaShowLabel2 = valueBreakdown.getCtaShowLabel();
                    ComposerKt.sourceInformationMarkerStart(composer, 2120823653, "CC(remember):PortfolioChartViewHolderOverview.kt#9igjgp");
                    boolean changed2 = composer.changed(function0);
                    Object rememberedValue2 = composer.rememberedValue();
                    if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderOverview$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit;
                                unit = PortfolioChartViewHolderOverview.setup$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(Function0.this);
                                return unit;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    setup$lambda$20$lambda$19$lambda$18$valueBreakdownEntryPoint(m1225paddingqDBjuR0$default, ctaShowLabel2, (Function0) rememberedValue2, composer, 0);
                    composer.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void setup$lambda$20$lambda$19$lambda$18$valueBreakdownEntryPoint(Modifier modifier, String str, Function0<Unit> function0, Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 1077763997, "C(valueBreakdownEntryPoint)N(title,onClick)229@10953L340:PortfolioChartViewHolderOverview.kt#cqgxww");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1077763997, i, -1, "com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderOverview.setup.<anonymous>.<anonymous>.<anonymous>.valueBreakdownEntryPoint (PortfolioChartViewHolderOverview.kt:228)");
        }
        AlertKt.Alert(str, null, modifier, new AlertStyle.Tip(HugeIcons.INSTANCE.getIcon("menu-02")), new AlertCta.FullCard(null, function0, 1, null), false, composer, (i & 14) | 48 | (AlertStyle.Tip.$stable << 9), 32);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$20$lambda$19$lambda$18$lambda$14$lambda$13(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }
}
