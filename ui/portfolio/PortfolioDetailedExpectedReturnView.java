package com.moneyfarm.ui.portfolio;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.animation.graphics.vector.compat.XmlAnimatorParser_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.databinding.EntryPortfolioPreviewExpectedChanceRowCardBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewExpectedPerfContentBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCommonsKt;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.portfolio.PortfolioDetailedExpectedReturnView;
import com.moneyfarm.ui.portfolio.uimodels.PerformanceHistory;
import com.moneyfarm.ui.portfolio.uimodels.PerformanceInfo;
import defpackage.isNotAttached;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* compiled from: PortfolioDetailedExpectedReturnView.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001'B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\\\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00172\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J(\u0010 \u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001e\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00172\u0006\u0010%\u001a\u00020\rH\u0002J&\u0010&\u001a\u00020\u00102\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00172\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006("}, d2 = {"Lcom/moneyfarm/ui/portfolio/PortfolioDetailedExpectedReturnView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewExpectedPerfContentBinding;", "mData", "Lcom/moneyfarm/ui/portfolio/PortfolioDetailedExpectedReturnView$IbbotsonData;", "mLastSelectedX", "", "Ljava/lang/Float;", "setup", "", "performances", "Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceInfo;", "expectedValueLabel", "", "totalContributedLabel", "legendTitleList", "", "legendSubtitle", "footerText", "learnMoreTitle", "learnMoreCta", "learnMoreBody", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "setupChart", "setupLearnMore", "getValue", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "Lcom/github/mikephil/charting/data/Entry;", "x", "setupLegends", "IbbotsonData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioDetailedExpectedReturnView extends FrameLayout {
    public static final int $stable = 8;
    private final ScreenPortfolioPreviewExpectedPerfContentBinding binding;
    private final IbbotsonData mData;
    private Float mLastSelectedX;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioDetailedExpectedReturnView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailedExpectedReturnView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ScreenPortfolioPreviewExpectedPerfContentBinding inflate = ScreenPortfolioPreviewExpectedPerfContentBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        inflate.expectedPerformanceExpectedValue.headerEntryLine.setVisibility(0);
        inflate.expectedPerformanceExpectedValue.headerEntryLine.setBackgroundResource(R.color.ChartPrimaryMain);
        inflate.expectedPerformanceInvestmentValue.headerEntryLine.setVisibility(0);
        inflate.expectedPerformanceInvestmentValue.headerEntryLine.setBackgroundResource(R.color.ChartSecondaryMain);
        LineChart expectedPerformanceChart = inflate.expectedPerformanceChart;
        Intrinsics.checkNotNullExpressionValue(expectedPerformanceChart, "expectedPerformanceChart");
        PortfolioPreviewCommonsKt.initChart(expectedPerformanceChart, new ValueFormatter() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedExpectedReturnView.1
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getFormattedValue(float value) {
                return String.valueOf((int) value);
            }
        }, new ValueFormatter() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedExpectedReturnView.2
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getFormattedValue(float value) {
                return MfStringUtils.formatAmountBig$default(MfStringUtils.INSTANCE, value, true, null, null, 12, null);
            }
        });
        ImageView imageView = inflate.expectedPerformanceChartChance0025.chanceCardContent.chanceIcon;
        Context context2 = inflate.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        imageView.setColorFilter(DSExtensionsKt.tokenToColor(context2, R.color.ChartPrimaryChild02));
        ImageView imageView2 = inflate.expectedPerformanceChartChance0275.chanceCardContent.chanceIcon;
        Context context3 = inflate.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        imageView2.setColorFilter(DSExtensionsKt.tokenToColor(context3, R.color.ChartPrimaryChild01));
        ImageView imageView3 = inflate.expectedPerformanceChartChance0725.chanceCardContent.chanceIcon;
        Context context4 = inflate.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        imageView3.setColorFilter(DSExtensionsKt.tokenToColor(context4, R.color.ChartPrimaryChild01));
        ImageView imageView4 = inflate.expectedPerformanceChartChance0975.chanceCardContent.chanceIcon;
        Context context5 = inflate.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        imageView4.setColorFilter(DSExtensionsKt.tokenToColor(context5, R.color.ChartPrimaryChild02));
        this.mData = new IbbotsonData(context);
    }

    public /* synthetic */ PortfolioDetailedExpectedReturnView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void setup(PerformanceInfo performances, String expectedValueLabel, String totalContributedLabel, List<String> legendTitleList, String legendSubtitle, String footerText, String learnMoreTitle, String learnMoreCta, String learnMoreBody, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(performances, "performances");
        Intrinsics.checkNotNullParameter(expectedValueLabel, "expectedValueLabel");
        Intrinsics.checkNotNullParameter(totalContributedLabel, "totalContributedLabel");
        Intrinsics.checkNotNullParameter(legendTitleList, "legendTitleList");
        Intrinsics.checkNotNullParameter(legendSubtitle, "legendSubtitle");
        Intrinsics.checkNotNullParameter(footerText, "footerText");
        Intrinsics.checkNotNullParameter(learnMoreTitle, "learnMoreTitle");
        Intrinsics.checkNotNullParameter(learnMoreCta, "learnMoreCta");
        Intrinsics.checkNotNullParameter(learnMoreBody, "learnMoreBody");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.binding.expectedPerformanceExpectedValue.headerEntryLabel.setText(expectedValueLabel);
        this.binding.expectedPerformanceInvestmentValue.headerEntryLabel.setText(totalContributedLabel);
        this.binding.expectedPerformanceDisclaimer.setText(footerText);
        setupChart(performances);
        setupLegends(legendTitleList, legendSubtitle, performances);
        setupLearnMore(learnMoreCta, learnMoreTitle, learnMoreBody, fragmentManager);
    }

    private final void setupChart(PerformanceInfo performances) {
        Float f;
        Date date;
        int min = Math.min(performances.getMean().size(), 10);
        this.mData.setEntries(performances);
        PerformanceHistory performanceHistory = (PerformanceHistory) CollectionsKt.lastOrNull((List) performances.getInvestedAmount());
        if (performanceHistory == null || (date = performanceHistory.getDate()) == null) {
            f = null;
        } else {
            Calendar.getInstance().setTime(date);
            f = Float.valueOf(r2.get(1));
        }
        this.mLastSelectedX = f;
        LineChart lineChart = this.binding.expectedPerformanceChart;
        LineData lineData = new LineData();
        lineData.addDataSet(this.mData.getPerc0975());
        lineData.addDataSet(this.mData.getPerc0725());
        lineData.addDataSet(this.mData.getPerc0275());
        lineData.addDataSet(this.mData.getPerc0025());
        lineData.addDataSet(this.mData.getMean());
        lineData.addDataSet(this.mData.getInvestedAmount());
        lineChart.setData(lineData);
        lineChart.getXAxis().setLabelCount(Math.min(6, min), true);
        lineChart.invalidate();
        final int i = Calendar.getInstance().get(1);
        final LineChart lineChart2 = this.binding.expectedPerformanceChart;
        lineChart2.setOnChartValueSelectedListener(new OnChartValueSelectedListener() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedExpectedReturnView$setupChart$3$1
            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onNothingSelected() {
                PortfolioDetailedExpectedReturnView.setupChart$lambda$4$highlightValue(i, this, lineChart2);
            }

            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onValueSelected(Entry e, Highlight h) {
                float x;
                ScreenPortfolioPreviewExpectedPerfContentBinding screenPortfolioPreviewExpectedPerfContentBinding;
                PortfolioDetailedExpectedReturnView.IbbotsonData ibbotsonData;
                double value;
                ScreenPortfolioPreviewExpectedPerfContentBinding screenPortfolioPreviewExpectedPerfContentBinding2;
                PortfolioDetailedExpectedReturnView.IbbotsonData ibbotsonData2;
                double value2;
                ScreenPortfolioPreviewExpectedPerfContentBinding screenPortfolioPreviewExpectedPerfContentBinding3;
                ScreenPortfolioPreviewExpectedPerfContentBinding screenPortfolioPreviewExpectedPerfContentBinding4;
                PortfolioDetailedExpectedReturnView.IbbotsonData ibbotsonData3;
                double value3;
                ScreenPortfolioPreviewExpectedPerfContentBinding screenPortfolioPreviewExpectedPerfContentBinding5;
                PortfolioDetailedExpectedReturnView.IbbotsonData ibbotsonData4;
                double value4;
                ScreenPortfolioPreviewExpectedPerfContentBinding screenPortfolioPreviewExpectedPerfContentBinding6;
                PortfolioDetailedExpectedReturnView.IbbotsonData ibbotsonData5;
                double value5;
                ScreenPortfolioPreviewExpectedPerfContentBinding screenPortfolioPreviewExpectedPerfContentBinding7;
                PortfolioDetailedExpectedReturnView.IbbotsonData ibbotsonData6;
                double value6;
                if (e != null) {
                    x = e.getX();
                } else if (h == null) {
                    return;
                } else {
                    x = h.getX();
                }
                this.mLastSelectedX = Float.valueOf(x);
                screenPortfolioPreviewExpectedPerfContentBinding = this.binding;
                TextView textView = screenPortfolioPreviewExpectedPerfContentBinding.expectedPerformanceExpectedValue.headerEntryValue;
                MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
                PortfolioDetailedExpectedReturnView portfolioDetailedExpectedReturnView = this;
                ibbotsonData = portfolioDetailedExpectedReturnView.mData;
                List<T> values = ibbotsonData.getMean().getValues();
                Intrinsics.checkNotNullExpressionValue(values, "getValues(...)");
                value = portfolioDetailedExpectedReturnView.getValue(values, x);
                textView.setText(MfStringUtils.formatAmount$default(mfStringUtils, value, false, false, (String) null, false, 28, (Object) null));
                screenPortfolioPreviewExpectedPerfContentBinding2 = this.binding;
                TextView textView2 = screenPortfolioPreviewExpectedPerfContentBinding2.expectedPerformanceInvestmentValue.headerEntryValue;
                MfStringUtils mfStringUtils2 = MfStringUtils.INSTANCE;
                PortfolioDetailedExpectedReturnView portfolioDetailedExpectedReturnView2 = this;
                ibbotsonData2 = portfolioDetailedExpectedReturnView2.mData;
                List<T> values2 = ibbotsonData2.getInvestedAmount().getValues();
                Intrinsics.checkNotNullExpressionValue(values2, "getValues(...)");
                value2 = portfolioDetailedExpectedReturnView2.getValue(values2, x);
                textView2.setText(MfStringUtils.formatAmount$default(mfStringUtils2, value2, false, false, (String) null, false, 28, (Object) null));
                String str = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17867xbf85f3c5(), new MfSParam[0]) + StringUtils.SPACE + ((int) x);
                screenPortfolioPreviewExpectedPerfContentBinding3 = this.binding;
                screenPortfolioPreviewExpectedPerfContentBinding3.expectedPerformanceYear.setText(str);
                screenPortfolioPreviewExpectedPerfContentBinding4 = this.binding;
                TextView textView3 = screenPortfolioPreviewExpectedPerfContentBinding4.expectedPerformanceChartChance0025.chanceCardContent.chanceValue;
                MfStringUtils mfStringUtils3 = MfStringUtils.INSTANCE;
                PortfolioDetailedExpectedReturnView portfolioDetailedExpectedReturnView3 = this;
                ibbotsonData3 = portfolioDetailedExpectedReturnView3.mData;
                List<T> values3 = ibbotsonData3.getPerc0025().getValues();
                Intrinsics.checkNotNullExpressionValue(values3, "getValues(...)");
                value3 = portfolioDetailedExpectedReturnView3.getValue(values3, x);
                textView3.setText(MfStringUtils.formatAmount$default(mfStringUtils3, value3, false, false, (String) null, false, 28, (Object) null));
                screenPortfolioPreviewExpectedPerfContentBinding5 = this.binding;
                TextView textView4 = screenPortfolioPreviewExpectedPerfContentBinding5.expectedPerformanceChartChance0275.chanceCardContent.chanceValue;
                MfStringUtils mfStringUtils4 = MfStringUtils.INSTANCE;
                PortfolioDetailedExpectedReturnView portfolioDetailedExpectedReturnView4 = this;
                ibbotsonData4 = portfolioDetailedExpectedReturnView4.mData;
                List<T> values4 = ibbotsonData4.getPerc0275().getValues();
                Intrinsics.checkNotNullExpressionValue(values4, "getValues(...)");
                value4 = portfolioDetailedExpectedReturnView4.getValue(values4, x);
                textView4.setText(MfStringUtils.formatAmount$default(mfStringUtils4, value4, false, false, (String) null, false, 28, (Object) null));
                screenPortfolioPreviewExpectedPerfContentBinding6 = this.binding;
                TextView textView5 = screenPortfolioPreviewExpectedPerfContentBinding6.expectedPerformanceChartChance0725.chanceCardContent.chanceValue;
                MfStringUtils mfStringUtils5 = MfStringUtils.INSTANCE;
                PortfolioDetailedExpectedReturnView portfolioDetailedExpectedReturnView5 = this;
                ibbotsonData5 = portfolioDetailedExpectedReturnView5.mData;
                List<T> values5 = ibbotsonData5.getPerc0725().getValues();
                Intrinsics.checkNotNullExpressionValue(values5, "getValues(...)");
                value5 = portfolioDetailedExpectedReturnView5.getValue(values5, x);
                textView5.setText(MfStringUtils.formatAmount$default(mfStringUtils5, value5, false, false, (String) null, false, 28, (Object) null));
                screenPortfolioPreviewExpectedPerfContentBinding7 = this.binding;
                TextView textView6 = screenPortfolioPreviewExpectedPerfContentBinding7.expectedPerformanceChartChance0975.chanceCardContent.chanceValue;
                MfStringUtils mfStringUtils6 = MfStringUtils.INSTANCE;
                PortfolioDetailedExpectedReturnView portfolioDetailedExpectedReturnView6 = this;
                ibbotsonData6 = portfolioDetailedExpectedReturnView6.mData;
                List<T> values6 = ibbotsonData6.getPerc0975().getValues();
                Intrinsics.checkNotNullExpressionValue(values6, "getValues(...)");
                value6 = portfolioDetailedExpectedReturnView6.getValue(values6, x);
                textView6.setText(MfStringUtils.formatAmount$default(mfStringUtils6, value6, false, false, (String) null, false, 28, (Object) null));
                LineChart lineChart3 = lineChart2;
                Intrinsics.checkNotNull(lineChart3);
                isNotAttached.performHapticFeedback(lineChart3);
            }
        });
        setupChart$lambda$4$highlightValue(i, this, lineChart2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupChart$lambda$4$highlightValue(int i, PortfolioDetailedExpectedReturnView portfolioDetailedExpectedReturnView, LineChart lineChart) {
        float size = i + portfolioDetailedExpectedReturnView.mData.getMean().getValues().size();
        Float f = portfolioDetailedExpectedReturnView.mLastSelectedX;
        if (f != null) {
            size = f.floatValue();
        }
        lineChart.highlightValue(size, ((LineData) lineChart.getData()).getIndexOfDataSet(portfolioDetailedExpectedReturnView.mData.getInvestedAmount()), true);
    }

    private final void setupLearnMore(String learnMoreCta, final String learnMoreTitle, final String learnMoreBody, final FragmentManager fragmentManager) {
        final LinkSimple linkSimple = this.binding.expectedPerformanceDisclaimerCTA;
        linkSimple.setText(learnMoreCta);
        linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedExpectedReturnView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioDetailedExpectedReturnView.setupLearnMore$lambda$7$lambda$6(LinkSimple.this, learnMoreTitle, learnMoreBody, fragmentManager, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLearnMore$lambda$7$lambda$6(LinkSimple linkSimple, String str, String str2, FragmentManager fragmentManager, View view) {
        Context context = linkSimple.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null).setHeader(str).setText(str2);
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(fragmentManager), text, null, 2, null);
        BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedExpectedReturnView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double getValue(List<? extends Entry> entries, float x) {
        Object obj;
        Number value;
        Iterator<T> it = entries.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((Entry) obj).getX() == x) {
                break;
            }
        }
        Entry entry = (Entry) obj;
        Object data = entry != null ? entry.getData() : null;
        PerformanceHistory performanceHistory = data instanceof PerformanceHistory ? (PerformanceHistory) data : null;
        if (performanceHistory == null || (value = performanceHistory.getValue()) == null) {
            return 0.0d;
        }
        return value.doubleValue();
    }

    private final void setupLegends(List<String> legendTitleList, String legendSubtitle, PerformanceInfo performances) {
        List listOf = CollectionsKt.listOf((Object[]) new Number[]{((PerformanceHistory) CollectionsKt.last((List) performances.getPerc0025())).getValue(), ((PerformanceHistory) CollectionsKt.last((List) performances.getPerc0275())).getValue(), ((PerformanceHistory) CollectionsKt.last((List) performances.getPerc0725())).getValue(), ((PerformanceHistory) CollectionsKt.last((List) performances.getPerc0975())).getValue()});
        List<String> list = legendTitleList;
        Iterator it = listOf.iterator();
        Iterator<T> it2 = list.iterator();
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(listOf, 10), CollectionsKt.collectionSizeOrDefault(list, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(TuplesKt.to((String) it2.next(), (Number) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        List listOf2 = CollectionsKt.listOf((Object[]) new EntryPortfolioPreviewExpectedChanceRowCardBinding[]{this.binding.expectedPerformanceChartChance0025, this.binding.expectedPerformanceChartChance0275, this.binding.expectedPerformanceChartChance0725, this.binding.expectedPerformanceChartChance0975});
        Iterator it3 = arrayList2.iterator();
        Iterator it4 = listOf2.iterator();
        ArrayList arrayList3 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(arrayList2, 10), CollectionsKt.collectionSizeOrDefault(listOf2, 10)));
        while (it3.hasNext() && it4.hasNext()) {
            Object next = it3.next();
            EntryPortfolioPreviewExpectedChanceRowCardBinding entryPortfolioPreviewExpectedChanceRowCardBinding = (EntryPortfolioPreviewExpectedChanceRowCardBinding) it4.next();
            Pair pair = (Pair) next;
            String str = (String) pair.component1();
            Number number = (Number) pair.component2();
            entryPortfolioPreviewExpectedChanceRowCardBinding.chanceCardContent.chanceTitle.setText(str);
            entryPortfolioPreviewExpectedChanceRowCardBinding.chanceCardContent.chanceSubtitle.setText(legendSubtitle);
            entryPortfolioPreviewExpectedChanceRowCardBinding.chanceCardContent.chanceValue.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, number.doubleValue(), false, false, (String) null, false, 28, (Object) null));
            arrayList3.add(entryPortfolioPreviewExpectedChanceRowCardBinding);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PortfolioDetailedExpectedReturnView.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J<\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0002J\u001e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u00072\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\u0018\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 *\b\u0012\u0004\u0012\u00020#0 H\u0002J\u000e\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\t¨\u0006'"}, d2 = {"Lcom/moneyfarm/ui/portfolio/PortfolioDetailedExpectedReturnView$IbbotsonData;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "perc0975", "Lcom/github/mikephil/charting/data/LineDataSet;", "getPerc0975", "()Lcom/github/mikephil/charting/data/LineDataSet;", "perc0725", "getPerc0725", "perc0275", "getPerc0275", "perc0025", "getPerc0025", "mean", "getMean", "investedAmount", "getInvestedAmount", "dataSet", "label", "", "fillColor", "", "lineColor", "drawCircles", "", "highlightEnabled", XmlAnimatorParser_androidKt.TagSet, "", "data", "", "Lcom/github/mikephil/charting/data/Entry;", "toEntries", "Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceHistory;", "setEntries", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceInfo;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class IbbotsonData {
        private final LineDataSet investedAmount;
        private final LineDataSet mean;
        private final LineDataSet perc0025;
        private final LineDataSet perc0275;
        private final LineDataSet perc0725;
        private final LineDataSet perc0975;

        public IbbotsonData(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.perc0975 = dataSet$default(this, context, "perc0975", DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryChild02), 0, false, false, 48, null);
            this.perc0725 = dataSet$default(this, context, "perc0725", DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryChild01), 0, false, false, 48, null);
            this.perc0275 = dataSet$default(this, context, "perc0275", DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryChild02), 0, false, false, 48, null);
            this.perc0025 = dataSet$default(this, context, "perc0025", DSExtensionsKt.tokenToColor(context, R.color.SpaceSurfaceRegular), 0, false, false, 48, null);
            this.mean = dataSet$default(this, context, "mean", 0, DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryMain), true, false, 32, null);
            this.investedAmount = dataSet(context, "investedAmount", 0, DSExtensionsKt.tokenToColor(context, R.color.ChartSecondaryMain), true, true);
        }

        public final LineDataSet getPerc0975() {
            return this.perc0975;
        }

        public final LineDataSet getPerc0725() {
            return this.perc0725;
        }

        public final LineDataSet getPerc0275() {
            return this.perc0275;
        }

        public final LineDataSet getPerc0025() {
            return this.perc0025;
        }

        public final LineDataSet getMean() {
            return this.mean;
        }

        public final LineDataSet getInvestedAmount() {
            return this.investedAmount;
        }

        private final LineDataSet dataSet(Context context, String label, int fillColor, int lineColor, boolean drawCircles, boolean highlightEnabled) {
            LineDataSet lineDataSet = new LineDataSet(new ArrayList(), label);
            lineDataSet.setDrawHorizontalHighlightIndicator(false);
            lineDataSet.setDrawVerticalHighlightIndicator(true);
            lineDataSet.enableDashedHighlightLine(context.getResources().getDimension(com.moneyfarm.R.dimen.ChartHighlightLineDashSize), context.getResources().getDimension(com.moneyfarm.R.dimen.ChartHighlightLineDashGap), 0.0f);
            lineDataSet.setHighlightLineWidth(context.getResources().getDimension(com.moneyfarm.R.dimen.ChartHighlightLineWidth));
            lineDataSet.setHighLightColor(DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryMain));
            lineDataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
            lineDataSet.setLineWidth(context.getResources().getDimension(com.moneyfarm.R.dimen.ChartLineWidth));
            lineDataSet.setDrawCircles(drawCircles);
            lineDataSet.setCircleColor(lineColor);
            lineDataSet.setDrawCircleHole(false);
            lineDataSet.setCircleRadius(context.getResources().getDimension(com.moneyfarm.R.dimen.ChartLineCircleSize));
            lineDataSet.setColor(lineColor);
            lineDataSet.setDrawFilled(true);
            lineDataSet.setFillDrawable(new ColorDrawable(fillColor));
            lineDataSet.setHighlightEnabled(highlightEnabled);
            lineDataSet.setDrawValues(false);
            return lineDataSet;
        }

        static /* synthetic */ LineDataSet dataSet$default(IbbotsonData ibbotsonData, Context context, String str, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
            if ((i3 & 16) != 0) {
                z = false;
            }
            if ((i3 & 32) != 0) {
                z2 = false;
            }
            return ibbotsonData.dataSet(context, str, i, i2, z, z2);
        }

        private final void set(LineDataSet dataSet, List<? extends Entry> data) {
            dataSet.clear();
            dataSet.getValues().addAll(data);
            dataSet.notifyDataSetChanged();
            dataSet.setVisible(true);
        }

        private final List<Entry> toEntries(List<PerformanceHistory> list) {
            List<PerformanceHistory> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (PerformanceHistory performanceHistory : list2) {
                Calendar calendar = Calendar.getInstance();
                Date date = performanceHistory.getDate();
                if (date == null) {
                    date = new Date();
                }
                calendar.setTime(date);
                arrayList.add(new Entry(calendar.get(1), performanceHistory.getValue().floatValue(), performanceHistory));
            }
            return arrayList;
        }

        public final void setEntries(PerformanceInfo entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            set(this.perc0975, toEntries(entries.getPerc0975()));
            set(this.perc0725, toEntries(entries.getPerc0725()));
            set(this.perc0275, toEntries(entries.getPerc0275()));
            set(this.perc0025, toEntries(entries.getPerc0025()));
            set(this.mean, toEntries(entries.getMean()));
            set(this.investedAmount, toEntries(entries.getInvestedAmount()));
        }
    }
}
