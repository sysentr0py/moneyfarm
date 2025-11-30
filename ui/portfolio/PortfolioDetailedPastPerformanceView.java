package com.moneyfarm.ui.portfolio;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.compose.animation.graphics.vector.compat.XmlAnimatorParser_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.MarkerImage;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.databinding.EntryPortfolioPreviewCardHeaderBinding;
import com.moneyfarm.databinding.UiComponentPastPerfDetailBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCommonsKt;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.portfolio.uimodels.PerformanceHistory;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.SentryThread;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: PortfolioDetailedPastPerformanceView.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u00013B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0012Jl\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*J\u0016\u0010+\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001cH\u0002J\f\u0010,\u001a\u00020\u001a*\u00020\u000bH\u0002J$\u0010-\u001a\u00020\u001a*\u00020\u000b2\u0006\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u001eH\u0002J(\u00101\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0017H\u0002J(\u00102\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015¨\u00064"}, d2 = {"Lcom/moneyfarm/ui/portfolio/PortfolioDetailedPastPerformanceView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/moneyfarm/databinding/UiComponentPastPerfDetailBinding;", "pastPerformanceChart", "Lcom/github/mikephil/charting/charts/LineChart;", "mXValuesFormat", "Ljava/text/SimpleDateFormat;", "mData", "Lcom/moneyfarm/ui/portfolio/PortfolioDetailedPastPerformanceView$PastPerformanceData;", "mPerformanceHistory", "", "Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceHistory;", "mLastSelectedX", "", "Ljava/lang/Float;", "getAnnualisedPerformance", "", "selectedItem", "setup", "", "pastPerformances", "", "bestYearLabel", "", "bestYearValue", "", "worstYearLabel", "worstYearValue", "performanceSinceInceptionLabel", "averageAnnualLabel", "footerText", "learnMoreTitle", "learnMoreCta", "learnMoreBody", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "setupChart", "highlightValue", "setLabels", StringLookupFactory.KEY_DATE, "allTimePerformance", "avgAnnualPerformance", "setupRecap", "setupLearnMore", "PastPerformanceData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioDetailedPastPerformanceView extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentPastPerfDetailBinding binding;
    private final PastPerformanceData mData;
    private Float mLastSelectedX;
    private final List<PerformanceHistory> mPerformanceHistory;
    private final SimpleDateFormat mXValuesFormat;
    private final LineChart pastPerformanceChart;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioDetailedPastPerformanceView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailedPastPerformanceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentPastPerfDetailBinding inflate = UiComponentPastPerfDetailBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        final LineChart pastPerformanceChart = inflate.screenPortfolioPreviewPastPerfContent.pastPerformanceChart;
        Intrinsics.checkNotNullExpressionValue(pastPerformanceChart, "pastPerformanceChart");
        this.pastPerformanceChart = pastPerformanceChart;
        this.mXValuesFormat = new SimpleDateFormat("yyyy", Locale.US);
        this.mData = new PastPerformanceData(context);
        this.mPerformanceHistory = new ArrayList();
        PortfolioPreviewCommonsKt.initChart(pastPerformanceChart, new ValueFormatter() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedPastPerformanceView$1$1
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getFormattedValue(float value) {
                SimpleDateFormat simpleDateFormat;
                simpleDateFormat = PortfolioDetailedPastPerformanceView.this.mXValuesFormat;
                return simpleDateFormat.format(new Date(value));
            }
        }, new ValueFormatter() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedPastPerformanceView$1$2
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getFormattedValue(float value) {
                return MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(value), false, 2, null);
            }
        });
        MarkerImage markerImage = new MarkerImage(context, R.drawable.chart_handler_primary_main);
        if (ContextCompat.getDrawable(context, R.drawable.chart_handler_primary_main) != null) {
            markerImage.setOffset((-r4.getIntrinsicWidth()) / 2.0f, (-r4.getIntrinsicHeight()) / 2.0f);
        }
        pastPerformanceChart.setMarker(markerImage);
        pastPerformanceChart.setOnChartValueSelectedListener(new OnChartValueSelectedListener() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedPastPerformanceView$1$4
            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onNothingSelected() {
                PortfolioDetailedPastPerformanceView.this.highlightValue(pastPerformanceChart);
            }

            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onValueSelected(Entry e, Highlight h) {
                float x;
                if (e != null) {
                    x = e.getX();
                } else if (h == null) {
                    return;
                } else {
                    x = h.getX();
                }
                PortfolioDetailedPastPerformanceView.this.mLastSelectedX = Float.valueOf(x);
                Object data = e != null ? e.getData() : null;
                PerformanceHistory performanceHistory = data instanceof PerformanceHistory ? (PerformanceHistory) data : null;
                if (performanceHistory == null) {
                    return;
                }
                PortfolioDetailedPastPerformanceView portfolioDetailedPastPerformanceView = PortfolioDetailedPastPerformanceView.this;
                LineChart lineChart = pastPerformanceChart;
                String formatDateLong = MfStringUtils.INSTANCE.formatDateLong(performanceHistory.getDate());
                if (formatDateLong == null) {
                    formatDateLong = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
                }
                portfolioDetailedPastPerformanceView.setLabels(lineChart, formatDateLong, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(performanceHistory.getValue().doubleValue()), false, 2, null), MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(PortfolioDetailedPastPerformanceView.this.getAnnualisedPerformance(performanceHistory)), false, 2, null));
            }
        });
        highlightValue(pastPerformanceChart);
    }

    public /* synthetic */ PortfolioDetailedPastPerformanceView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final double getAnnualisedPerformance(PerformanceHistory selectedItem) {
        Date date;
        Intrinsics.checkNotNullParameter(selectedItem, "selectedItem");
        PerformanceHistory performanceHistory = (PerformanceHistory) CollectionsKt.getOrNull(this.mPerformanceHistory, 0);
        long time = (performanceHistory == null || (date = performanceHistory.getDate()) == null) ? 0L : date.getTime();
        Date date2 = selectedItem.getDate();
        long convert = TimeUnit.DAYS.convert((date2 != null ? date2.getTime() : 0L) - time, TimeUnit.MILLISECONDS);
        if (convert < 365) {
            return selectedItem.getValue().doubleValue();
        }
        double d = 1;
        return Math.pow(selectedItem.getValue().doubleValue() + d, 365.0d / convert) - d;
    }

    public final void setup(List<PerformanceHistory> pastPerformances, String bestYearLabel, Number bestYearValue, String worstYearLabel, Number worstYearValue, String performanceSinceInceptionLabel, String averageAnnualLabel, String footerText, String learnMoreTitle, String learnMoreCta, String learnMoreBody, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(pastPerformances, "pastPerformances");
        Intrinsics.checkNotNullParameter(bestYearLabel, "bestYearLabel");
        Intrinsics.checkNotNullParameter(bestYearValue, "bestYearValue");
        Intrinsics.checkNotNullParameter(worstYearLabel, "worstYearLabel");
        Intrinsics.checkNotNullParameter(worstYearValue, "worstYearValue");
        Intrinsics.checkNotNullParameter(performanceSinceInceptionLabel, "performanceSinceInceptionLabel");
        Intrinsics.checkNotNullParameter(averageAnnualLabel, "averageAnnualLabel");
        Intrinsics.checkNotNullParameter(footerText, "footerText");
        Intrinsics.checkNotNullParameter(learnMoreTitle, "learnMoreTitle");
        Intrinsics.checkNotNullParameter(learnMoreCta, "learnMoreCta");
        Intrinsics.checkNotNullParameter(learnMoreBody, "learnMoreBody");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        TextView performanceDetailDisclaimer = this.binding.performanceDetailDisclaimer;
        Intrinsics.checkNotNullExpressionValue(performanceDetailDisclaimer, "performanceDetailDisclaimer");
        DSExtensionsKt.setTextAndHideIfEmpty(performanceDetailDisclaimer, footerText);
        TextView headerEntryLabel = this.binding.screenPortfolioPreviewPastPerfContent.pastPerformanceAvgAnnual.headerEntryLabel;
        Intrinsics.checkNotNullExpressionValue(headerEntryLabel, "headerEntryLabel");
        DSExtensionsKt.setTextAndHideIfEmpty(headerEntryLabel, averageAnnualLabel);
        TextView headerEntryLabel2 = this.binding.screenPortfolioPreviewPastPerfContent.pastPerformanceAllTime.headerEntryLabel;
        Intrinsics.checkNotNullExpressionValue(headerEntryLabel2, "headerEntryLabel");
        DSExtensionsKt.setTextAndHideIfEmpty(headerEntryLabel2, performanceSinceInceptionLabel);
        setupChart(pastPerformances);
        setupRecap(bestYearLabel, bestYearValue.doubleValue(), worstYearLabel, worstYearValue.doubleValue());
        setupLearnMore(learnMoreCta, learnMoreTitle, learnMoreBody, fragmentManager);
    }

    private final void setupChart(List<PerformanceHistory> pastPerformances) {
        List<PerformanceHistory> list = this.mPerformanceHistory;
        list.clear();
        list.addAll(pastPerformances);
        PastPerformanceData pastPerformanceData = this.mData;
        List<PerformanceHistory> list2 = pastPerformances;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PerformanceHistory performanceHistory = (PerformanceHistory) obj;
            Date date = performanceHistory.getDate();
            arrayList.add(new Entry((date != null ? Long.valueOf(date.getTime()) : Integer.valueOf(i)).floatValue(), performanceHistory.getValue().floatValue(), performanceHistory));
            i = i2;
        }
        pastPerformanceData.setEntries(arrayList);
        LineChart lineChart = this.pastPerformanceChart;
        LineData lineData = new LineData();
        lineData.addDataSet(this.mData.getCurrent());
        lineChart.setData(lineData);
        lineChart.getXAxis().setLabelCount(Math.min(6, pastPerformances.size()), true);
        lineChart.invalidate();
        highlightValue(lineChart);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void highlightValue(LineChart lineChart) {
        Float f = this.mLastSelectedX;
        if (f == null) {
            List<T> values = this.mData.getCurrent().getValues();
            Intrinsics.checkNotNullExpressionValue(values, "getValues(...)");
            Entry entry = (Entry) CollectionsKt.lastOrNull((List) values);
            f = entry != null ? Float.valueOf(entry.getX()) : null;
        }
        if (f != null) {
            float floatValue = f.floatValue();
            if (this.mData.getCurrent().getEntryForXValue(floatValue, 0.0f) != 0) {
                lineChart.highlightValue(floatValue, ((LineData) lineChart.getData()).getIndexOfDataSet(this.mData.getCurrent()), true);
            } else {
                setLabels(lineChart, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLabels(LineChart lineChart, String str, String str2, String str3) {
        this.binding.screenPortfolioPreviewPastPerfContent.pastPerformanceYear.setText(str);
        this.binding.screenPortfolioPreviewPastPerfContent.pastPerformanceAllTime.headerEntryValue.setText(str2);
        this.binding.screenPortfolioPreviewPastPerfContent.pastPerformanceAvgAnnual.headerEntryValue.setText(str3);
        isNotAttached.performHapticFeedback(lineChart);
    }

    private final void setupRecap(String bestYearLabel, double bestYearValue, String worstYearLabel, double worstYearValue) {
        Boolean valueOf;
        EntryPortfolioPreviewCardHeaderBinding entryPortfolioPreviewCardHeaderBinding = this.binding.screenPortfolioPreviewPastPerfContent.pastPerformanceBestYear;
        TextView headerEntryLabel = entryPortfolioPreviewCardHeaderBinding.headerEntryLabel;
        Intrinsics.checkNotNullExpressionValue(headerEntryLabel, "headerEntryLabel");
        DSExtensionsKt.setTextAndHideIfEmpty(headerEntryLabel, bestYearLabel);
        TextView headerEntryValue = entryPortfolioPreviewCardHeaderBinding.headerEntryValue;
        Intrinsics.checkNotNullExpressionValue(headerEntryValue, "headerEntryValue");
        DSExtensionsKt.setTextAndHideIfEmpty(headerEntryValue, MfStringUtils.INSTANCE.formatPerformance(bestYearValue));
        ViewUtils.Companion companion = ViewUtils.INSTANCE;
        TextView headerEntryValue2 = entryPortfolioPreviewCardHeaderBinding.headerEntryValue;
        Intrinsics.checkNotNullExpressionValue(headerEntryValue2, "headerEntryValue");
        Boolean bool = null;
        if (bestYearValue == 0.0d) {
            valueOf = null;
        } else {
            valueOf = Boolean.valueOf(bestYearValue > 0.0d);
        }
        companion.setTextColor(headerEntryValue2, valueOf);
        EntryPortfolioPreviewCardHeaderBinding entryPortfolioPreviewCardHeaderBinding2 = this.binding.screenPortfolioPreviewPastPerfContent.pastPerformanceWorstYear;
        TextView headerEntryLabel2 = entryPortfolioPreviewCardHeaderBinding2.headerEntryLabel;
        Intrinsics.checkNotNullExpressionValue(headerEntryLabel2, "headerEntryLabel");
        DSExtensionsKt.setTextAndHideIfEmpty(headerEntryLabel2, worstYearLabel);
        TextView headerEntryValue3 = entryPortfolioPreviewCardHeaderBinding2.headerEntryValue;
        Intrinsics.checkNotNullExpressionValue(headerEntryValue3, "headerEntryValue");
        DSExtensionsKt.setTextAndHideIfEmpty(headerEntryValue3, MfStringUtils.INSTANCE.formatPerformance(worstYearValue));
        ViewUtils.Companion companion2 = ViewUtils.INSTANCE;
        TextView headerEntryValue4 = entryPortfolioPreviewCardHeaderBinding2.headerEntryValue;
        Intrinsics.checkNotNullExpressionValue(headerEntryValue4, "headerEntryValue");
        if (worstYearValue != 0.0d) {
            bool = Boolean.valueOf(worstYearValue > 0.0d);
        }
        companion2.setTextColor(headerEntryValue4, bool);
    }

    private final void setupLearnMore(String learnMoreCta, final String learnMoreTitle, final String learnMoreBody, final FragmentManager fragmentManager) {
        final LinkSimple linkSimple = this.binding.performanceDetailDisclaimerCTA;
        linkSimple.setText(learnMoreCta);
        linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedPastPerformanceView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioDetailedPastPerformanceView.setupLearnMore$lambda$13$lambda$12(LinkSimple.this, learnMoreTitle, learnMoreBody, fragmentManager, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLearnMore$lambda$13$lambda$12(LinkSimple linkSimple, String str, String str2, FragmentManager fragmentManager, View view) {
        Context context = linkSimple.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null).setHeader(str).setText(str2);
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(fragmentManager), text, null, 2, null);
        BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedPastPerformanceView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    /* compiled from: PortfolioDetailedPastPerformanceView.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J:\u0010\n\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0002J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002J\u0014\u0010\u0019\u001a\u00020\u00152\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/ui/portfolio/PortfolioDetailedPastPerformanceView$PastPerformanceData;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", SentryThread.JsonKeys.CURRENT, "Lcom/github/mikephil/charting/data/LineDataSet;", "getCurrent", "()Lcom/github/mikephil/charting/data/LineDataSet;", "dataSet", "label", "", "fill", "", "lineColor", "", "lineWidth", "", "highlightEnabled", XmlAnimatorParser_androidKt.TagSet, "", "data", "", "Lcom/github/mikephil/charting/data/Entry;", "setEntries", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class PastPerformanceData {
        public static final int $stable = 8;
        private final LineDataSet current;

        public PastPerformanceData(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.current = dataSet(context, SentryThread.JsonKeys.CURRENT, false, DSExtensionsKt.tokenToColor(context, com.moneyfarm.designSystem.R.color.ChartPrimaryMain), context.getResources().getDimension(R.dimen.ChartLineWidth), true);
        }

        public final LineDataSet getCurrent() {
            return this.current;
        }

        private final LineDataSet dataSet(Context context, String label, boolean fill, int lineColor, float lineWidth, boolean highlightEnabled) {
            ColorDrawable colorDrawable;
            LineDataSet lineDataSet = new LineDataSet(new ArrayList(), label);
            lineDataSet.setDrawHorizontalHighlightIndicator(false);
            lineDataSet.setDrawVerticalHighlightIndicator(true);
            lineDataSet.enableDashedHighlightLine(context.getResources().getDimension(R.dimen.ChartHighlightLineDashSize), context.getResources().getDimension(R.dimen.ChartHighlightLineDashGap), 0.0f);
            lineDataSet.setHighlightLineWidth(context.getResources().getDimension(R.dimen.ChartHighlightLineWidth));
            lineDataSet.setHighLightColor(DSExtensionsKt.tokenToColor(context, com.moneyfarm.designSystem.R.color.InterfaceNeutralStrong));
            lineDataSet.setMode(LineDataSet.Mode.HORIZONTAL_BEZIER);
            lineDataSet.setLineWidth(lineWidth);
            lineDataSet.setDrawCircles(false);
            lineDataSet.setCircleColor(lineColor);
            lineDataSet.setDrawCircleHole(false);
            lineDataSet.setCircleRadius(context.getResources().getDimension(R.dimen.ChartLineCircleSize));
            lineDataSet.setColor(lineColor);
            lineDataSet.setDrawFilled(true);
            if (fill) {
                colorDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{DSExtensionsKt.tokenToColor(context, com.moneyfarm.designSystem.R.color.ChartPrimaryChild01), DSExtensionsKt.tokenToColor(context, com.moneyfarm.designSystem.R.color.ChartPrimaryChild02)});
            } else {
                colorDrawable = new ColorDrawable(0);
            }
            lineDataSet.setFillDrawable(colorDrawable);
            lineDataSet.setHighlightEnabled(highlightEnabled);
            lineDataSet.setDrawValues(false);
            return lineDataSet;
        }

        static /* synthetic */ LineDataSet dataSet$default(PastPerformanceData pastPerformanceData, Context context, String str, boolean z, int i, float f, boolean z2, int i2, Object obj) {
            if ((i2 & 32) != 0) {
                z2 = false;
            }
            return pastPerformanceData.dataSet(context, str, z, i, f, z2);
        }

        private final void set(LineDataSet dataSet, List<? extends Entry> data) {
            dataSet.clear();
            dataSet.getValues().addAll(data);
            dataSet.notifyDataSetChanged();
        }

        public final void setEntries(List<? extends Entry> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            set(this.current, entries);
        }
    }
}
