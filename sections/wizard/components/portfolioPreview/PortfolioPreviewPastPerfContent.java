package com.moneyfarm.sections.wizard.components.portfolioPreview;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.widget.TextView;
import androidx.compose.animation.graphics.vector.compat.XmlAnimatorParser_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.MarkerImage;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.core.utils.ChartDataSetAnimator;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.data.legacy.PerformanceHistory;
import com.moneyfarm.data.p002enum.PortfolioRisk;
import com.moneyfarm.databinding.ScreenPortfolioPreviewPastPerfContentBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.SentryThread;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPreviewPastPerfContent.kt */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J\u0018\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b*\b\u0012\u0004\u0012\u00020\u001d0\u001bH\u0002J\u001e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"J{\u0010#\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2[\b\u0002\u0010$\u001aU\u0012\u0013\u0012\u00110&¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b()\u0012\u0013\u0012\u00110*¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(+\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020*0,¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\u0010\u0018\u00010%R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewPastPerfContent;", "", "<init>", "()V", "mAnimator", "Lcom/moneyfarm/core/utils/ChartDataSetAnimator;", "mData", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewPastPerfContent$PastPerformanceData;", "mXValuesFormat", "Ljava/text/SimpleDateFormat;", "mLastSelectedX", "", "Ljava/lang/Float;", "mDisclaimerTextKey", "", Session.JsonKeys.INIT, "", "binding", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewPastPerfContentBinding;", "pastPerformanceDisclaimer", "Landroid/widget/TextView;", "pastPerformanceDisclaimerCTA", "Lcom/moneyfarm/ds/components/LinkSimple;", "getPageFragment", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "toListOfEntries", "", "Lcom/github/mikephil/charting/data/Entry;", "Lcom/moneyfarm/data/legacy/PerformanceHistory;", "setup", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview;", "portfolioPreviewState", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "select", "callback", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "visible", "", "annualisedPerformance", "Lkotlin/Pair;", "", "worstPerformance", "PastPerformanceData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPreviewPastPerfContent {
    public static final int $stable = 8;
    private ChartDataSetAnimator mAnimator;
    private PastPerformanceData mData;
    private String mDisclaimerTextKey;
    private Float mLastSelectedX;
    private final SimpleDateFormat mXValuesFormat = new SimpleDateFormat("yyyy", Locale.US);

    /* compiled from: PortfolioPreviewPastPerfContent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PortfolioRisk.values().length];
            try {
                iArr[PortfolioRisk.Low.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioRisk.Medium.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PortfolioRisk.High.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: PortfolioPreviewPastPerfContent.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J:\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0014H\u0002J\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002J>\u0010\u001f\u001a\u00020\u001b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\t¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewPastPerfContent$PastPerformanceData;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "riskHigh", "Lcom/github/mikephil/charting/data/LineDataSet;", "getRiskHigh", "()Lcom/github/mikephil/charting/data/LineDataSet;", "riskMedium", "getRiskMedium", "riskLow", "getRiskLow", SentryThread.JsonKeys.CURRENT, "getCurrent", "dataSet", "label", "", "fill", "", "lineColor", "", "lineWidth", "", "highlightEnabled", XmlAnimatorParser_androidKt.TagSet, "", "data", "", "Lcom/github/mikephil/charting/data/Entry;", "setEntries", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class PastPerformanceData {
        public static final int $stable = 8;
        private final LineDataSet current;
        private final LineDataSet riskHigh;
        private final LineDataSet riskLow;
        private final LineDataSet riskMedium;

        public PastPerformanceData(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.riskHigh = dataSet$default(this, context, "riskHigh", false, DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryChild01), context.getResources().getDimension(com.moneyfarm.R.dimen.ChartLineWidthDisabled), false, 32, null);
            this.riskMedium = dataSet$default(this, context, "riskMedium", false, DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryChild01), context.getResources().getDimension(com.moneyfarm.R.dimen.ChartLineWidthDisabled), false, 32, null);
            this.riskLow = dataSet$default(this, context, "riskLow", false, DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryChild01), context.getResources().getDimension(com.moneyfarm.R.dimen.ChartLineWidthDisabled), false, 32, null);
            this.current = dataSet(context, SentryThread.JsonKeys.CURRENT, false, DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryMain), context.getResources().getDimension(com.moneyfarm.R.dimen.ChartLineWidth), true);
        }

        public final LineDataSet getRiskHigh() {
            return this.riskHigh;
        }

        public final LineDataSet getRiskMedium() {
            return this.riskMedium;
        }

        public final LineDataSet getRiskLow() {
            return this.riskLow;
        }

        public final LineDataSet getCurrent() {
            return this.current;
        }

        private final LineDataSet dataSet(Context context, String label, boolean fill, int lineColor, float lineWidth, boolean highlightEnabled) {
            ColorDrawable colorDrawable;
            LineDataSet lineDataSet = new LineDataSet(new ArrayList(), label);
            lineDataSet.setDrawHorizontalHighlightIndicator(false);
            lineDataSet.setDrawVerticalHighlightIndicator(true);
            lineDataSet.enableDashedHighlightLine(context.getResources().getDimension(com.moneyfarm.R.dimen.ChartHighlightLineDashSize), context.getResources().getDimension(com.moneyfarm.R.dimen.ChartHighlightLineDashGap), 0.0f);
            lineDataSet.setHighlightLineWidth(context.getResources().getDimension(com.moneyfarm.R.dimen.ChartHighlightLineWidth));
            lineDataSet.setHighLightColor(DSExtensionsKt.tokenToColor(context, R.color.InterfaceNeutralStrong));
            lineDataSet.setMode(LineDataSet.Mode.HORIZONTAL_BEZIER);
            lineDataSet.setLineWidth(lineWidth);
            lineDataSet.setDrawCircles(false);
            lineDataSet.setCircleColor(lineColor);
            lineDataSet.setDrawCircleHole(false);
            lineDataSet.setCircleRadius(context.getResources().getDimension(com.moneyfarm.R.dimen.ChartLineCircleSize));
            lineDataSet.setColor(lineColor);
            lineDataSet.setDrawFilled(true);
            if (fill) {
                colorDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryChild01), DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryChild02)});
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

        public final void setEntries(List<? extends Entry> riskHigh, List<? extends Entry> riskMedium, List<? extends Entry> riskLow, List<? extends Entry> current) {
            Intrinsics.checkNotNullParameter(riskHigh, "riskHigh");
            Intrinsics.checkNotNullParameter(riskMedium, "riskMedium");
            Intrinsics.checkNotNullParameter(riskLow, "riskLow");
            Intrinsics.checkNotNullParameter(current, "current");
            set(this.riskHigh, riskHigh);
            set(this.riskMedium, riskMedium);
            set(this.riskLow, riskLow);
            set(this.current, current);
        }
    }

    public final void init(ScreenPortfolioPreviewPastPerfContentBinding binding, TextView pastPerformanceDisclaimer, final LinkSimple pastPerformanceDisclaimerCTA, final Function0<? extends Fragment> getPageFragment) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(pastPerformanceDisclaimer, "pastPerformanceDisclaimer");
        Intrinsics.checkNotNullParameter(pastPerformanceDisclaimerCTA, "pastPerformanceDisclaimerCTA");
        Intrinsics.checkNotNullParameter(getPageFragment, "getPageFragment");
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.mData = new PastPerformanceData(context);
        binding.pastPerformanceAvgAnnual.headerEntryLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17871x2198060b(), new MfSParam[0]));
        LineChart lineChart = binding.pastPerformanceChart;
        Intrinsics.checkNotNull(lineChart);
        PortfolioPreviewCommonsKt.initChart(lineChart, new ValueFormatter() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPastPerfContent$init$1$1
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getFormattedValue(float value) {
                SimpleDateFormat simpleDateFormat;
                simpleDateFormat = PortfolioPreviewPastPerfContent.this.mXValuesFormat;
                return simpleDateFormat.format(new Date(value));
            }
        }, new ValueFormatter() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPastPerfContent$init$1$2
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getFormattedValue(float value) {
                return MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(value), false, 2, null);
            }
        });
        MarkerImage markerImage = new MarkerImage(binding.getRoot().getContext(), com.moneyfarm.R.drawable.chart_handler_primary_main);
        if (ContextCompat.getDrawable(binding.getRoot().getContext(), com.moneyfarm.R.drawable.chart_handler_primary_main) != null) {
            markerImage.setOffset((-r7.getIntrinsicWidth()) / 2.0f, (-r7.getIntrinsicHeight()) / 2.0f);
        }
        lineChart.setMarker(markerImage);
        this.mAnimator = new ChartDataSetAnimator(lineChart, 500L, new BounceInterpolator());
        pastPerformanceDisclaimer.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17869getWizardComponentPortfolioPreviewGraphPastDescriptionJxLJQgU(), new MfSParam[0]));
        pastPerformanceDisclaimerCTA.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17870x43d1edd9(), new MfSParam[0]));
        pastPerformanceDisclaimerCTA.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPastPerfContent$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioPreviewPastPerfContent.init$lambda$5$lambda$4(LinkSimple.this, this, getPageFragment, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$5$lambda$4(LinkSimple linkSimple, PortfolioPreviewPastPerfContent portfolioPreviewPastPerfContent, Function0 function0, View view) {
        Context context = linkSimple.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null).setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17875getWizardComponentPortfolioPreviewGraphPastTitleJxLJQgU(), new MfSParam[0])).setText(MfS.INSTANCE.smithers(portfolioPreviewPastPerfContent.mDisclaimerTextKey, new MfSParam[0]));
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty((Fragment) function0.invoke()), text, null, 2, null);
        BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPastPerfContent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    private final List<Entry> toListOfEntries(List<PerformanceHistory> list) {
        List<PerformanceHistory> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PerformanceHistory performanceHistory = (PerformanceHistory) obj;
            Date parseServerDate = MfStringUtils.INSTANCE.parseServerDate(performanceHistory.getDate());
            arrayList.add(new Entry(parseServerDate != null ? (float) parseServerDate.getTime() : i, (float) performanceHistory.getPerformance(), performanceHistory));
            i = i2;
        }
        return arrayList;
    }

    public final void setup(ScreenPortfolioPreviewPastPerfContentBinding binding, VMPortfolioPreview component, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState) {
        List<Entry> list;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(portfolioPreviewState, "portfolioPreviewState");
        List<Entry> listOfEntries = toListOfEntries(component.getValidatedPerformanceHistory(PortfolioRisk.High));
        List<Entry> listOfEntries2 = toListOfEntries(component.getValidatedPerformanceHistory(PortfolioRisk.Medium));
        List<Entry> listOfEntries3 = toListOfEntries(component.getValidatedPerformanceHistory(PortfolioRisk.Low));
        PastPerformanceData pastPerformanceData = this.mData;
        PastPerformanceData pastPerformanceData2 = null;
        if (pastPerformanceData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
            pastPerformanceData = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[portfolioPreviewState.getPortfolioRisk().ordinal()];
        if (i == 1) {
            list = listOfEntries3;
        } else if (i == 2) {
            list = listOfEntries2;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            list = listOfEntries;
        }
        pastPerformanceData.setEntries(listOfEntries, listOfEntries2, listOfEntries3, list);
        LineChart lineChart = binding.pastPerformanceChart;
        LineData lineData = new LineData();
        PastPerformanceData pastPerformanceData3 = this.mData;
        if (pastPerformanceData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
        } else {
            pastPerformanceData2 = pastPerformanceData3;
        }
        lineData.addDataSet(pastPerformanceData2.getRiskHigh());
        lineData.addDataSet(pastPerformanceData2.getRiskMedium());
        lineData.addDataSet(pastPerformanceData2.getRiskLow());
        lineData.addDataSet(pastPerformanceData2.getCurrent());
        lineChart.setData(lineData);
        lineChart.getXAxis().setLabelCount(Math.min(6, listOfEntries2.size()), true);
        lineChart.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void select$default(PortfolioPreviewPastPerfContent portfolioPreviewPastPerfContent, ScreenPortfolioPreviewPastPerfContentBinding screenPortfolioPreviewPastPerfContentBinding, VMPortfolioPreview vMPortfolioPreview, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState, Function3 function3, int i, Object obj) {
        if ((i & 8) != 0) {
            function3 = null;
        }
        portfolioPreviewPastPerfContent.select(screenPortfolioPreviewPastPerfContentBinding, vMPortfolioPreview, portfolioPreviewState, function3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void select(final ScreenPortfolioPreviewPastPerfContentBinding binding, final VMPortfolioPreview component, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState, Function3<? super Boolean, ? super Double, ? super Pair<Integer, Double>, Unit> callback) {
        Boolean valueOf;
        String str;
        PastPerformanceData pastPerformanceData;
        String formatPercentage$default;
        Boolean bool;
        List values;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(portfolioPreviewState, "portfolioPreviewState");
        this.mDisclaimerTextKey = "wizard.component.portfolioPreview.graph.past.disclaimer.P" + portfolioPreviewState.getRisk() + FileUtils.HIDDEN_PREFIX + portfolioPreviewState.getInvestmentStyle().getKey();
        final PerformanceHistory[] performanceHistoryArr = (PerformanceHistory[]) component.getValidatedPerformanceHistory(portfolioPreviewState.getPortfolioRisk()).toArray(new PerformanceHistory[0]);
        int length = performanceHistoryArr.length;
        Double valueOf2 = Double.valueOf(0.0d);
        if (length == 0) {
            binding.getRoot().setVisibility(8);
            if (callback != null) {
                callback.invoke(false, valueOf2, new Pair(0, valueOf2));
                return;
            }
            return;
        }
        binding.getRoot().setVisibility(0);
        int length2 = performanceHistoryArr.length;
        final String str2 = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
        String str3 = length2 == 0 ? InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER : null;
        Pair<Integer, Double> performance = component.getPerformance(performanceHistoryArr, true);
        TextView textView = binding.pastPerformanceBestYear.headerEntryLabel;
        MfS.Companion companion = MfS.INSTANCE;
        String m17872xa4836b53 = MfSSmithersKey.INSTANCE.m17872xa4836b53();
        MfSParam[] mfSParamArr = new MfSParam[1];
        mfSParamArr[0] = new MfSParam(MfSParam.Key.Year.INSTANCE, str3 == null ? String.valueOf(performance.getFirst().intValue()) : str3);
        textView.setText(companion.m12700smithersCeaDx_A(m17872xa4836b53, mfSParamArr));
        binding.pastPerformanceBestYear.headerEntryValue.setText(str3 != null ? str3 : MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, performance.getSecond(), false, 2, null));
        ViewUtils.Companion companion2 = ViewUtils.INSTANCE;
        TextView headerEntryValue = binding.pastPerformanceBestYear.headerEntryValue;
        Intrinsics.checkNotNullExpressionValue(headerEntryValue, "headerEntryValue");
        if (performance.getSecond().doubleValue() == 0.0d) {
            valueOf = null;
        } else {
            valueOf = Boolean.valueOf(performance.getSecond().doubleValue() > 0.0d);
        }
        companion2.setTextColor(headerEntryValue, valueOf);
        Pair<Integer, Double> performance2 = component.getPerformance(performanceHistoryArr, false);
        TextView textView2 = binding.pastPerformanceWorstYear.headerEntryLabel;
        MfS.Companion companion3 = MfS.INSTANCE;
        String m17873xffc1ff12 = MfSSmithersKey.INSTANCE.m17873xffc1ff12();
        MfSParam[] mfSParamArr2 = new MfSParam[1];
        MfSParam.Key.Year year = MfSParam.Key.Year.INSTANCE;
        if (str3 == null) {
            str = str3;
            str3 = String.valueOf(performance2.getFirst().intValue());
        } else {
            str = str3;
        }
        mfSParamArr2[0] = new MfSParam(year, str3);
        textView2.setText(companion3.m12700smithersCeaDx_A(m17873xffc1ff12, mfSParamArr2));
        TextView textView3 = binding.pastPerformanceWorstYear.headerEntryValue;
        if (str != null) {
            formatPercentage$default = str;
            pastPerformanceData = null;
        } else {
            pastPerformanceData = null;
            formatPercentage$default = MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, performance2.getSecond(), false, 2, null);
        }
        textView3.setText(formatPercentage$default);
        ViewUtils.Companion companion4 = ViewUtils.INSTANCE;
        TextView headerEntryValue2 = binding.pastPerformanceWorstYear.headerEntryValue;
        Intrinsics.checkNotNullExpressionValue(headerEntryValue2, "headerEntryValue");
        if (performance2.getSecond().doubleValue() == 0.0d) {
            bool = pastPerformanceData;
        } else {
            bool = Boolean.valueOf(performance2.getSecond().doubleValue() > 0.0d);
        }
        companion4.setTextColor(headerEntryValue2, bool);
        final LineChart lineChart = binding.pastPerformanceChart;
        lineChart.setOnChartValueSelectedListener(new OnChartValueSelectedListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPastPerfContent$select$1$1
            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onNothingSelected() {
                PortfolioPreviewPastPerfContent.select$lambda$12$highlightValue(PortfolioPreviewPastPerfContent.this, str2, lineChart, binding);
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
                PortfolioPreviewPastPerfContent.this.mLastSelectedX = Float.valueOf(x);
                Object data = e != null ? e.getData() : null;
                PerformanceHistory performanceHistory = data instanceof PerformanceHistory ? (PerformanceHistory) data : null;
                if (performanceHistory == null) {
                    return;
                }
                ScreenPortfolioPreviewPastPerfContentBinding screenPortfolioPreviewPastPerfContentBinding = binding;
                LineChart lineChart2 = lineChart;
                String formatDateLong = MfStringUtils.INSTANCE.formatDateLong(performanceHistory.getDate());
                if (formatDateLong == null) {
                    formatDateLong = str2;
                }
                PortfolioPreviewPastPerfContent.select$lambda$12$setLabels(screenPortfolioPreviewPastPerfContentBinding, lineChart2, formatDateLong, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(performanceHistory.getPerformance()), false, 2, null), MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(component.getAnnualisedPerformance(performanceHistoryArr, performanceHistory)), false, 2, null));
            }
        });
        ChartDataSetAnimator chartDataSetAnimator = this.mAnimator;
        ChartDataSetAnimator chartDataSetAnimator2 = chartDataSetAnimator;
        if (chartDataSetAnimator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAnimator");
            chartDataSetAnimator2 = pastPerformanceData;
        }
        ChartDataSetAnimator.Bundle[] bundleArr = new ChartDataSetAnimator.Bundle[1];
        LineData lineData = (LineData) lineChart.getData();
        PastPerformanceData pastPerformanceData2 = this.mData;
        if (pastPerformanceData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
            pastPerformanceData2 = pastPerformanceData;
        }
        int indexOfDataSet = lineData.getIndexOfDataSet(pastPerformanceData2.getCurrent());
        int i = WhenMappings.$EnumSwitchMapping$0[portfolioPreviewState.getPortfolioRisk().ordinal()];
        if (i == 1) {
            PastPerformanceData pastPerformanceData3 = this.mData;
            if (pastPerformanceData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mData");
            } else {
                pastPerformanceData = pastPerformanceData3;
            }
            values = pastPerformanceData.getRiskLow().getValues();
        } else if (i == 2) {
            PastPerformanceData pastPerformanceData4 = this.mData;
            if (pastPerformanceData4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mData");
            } else {
                pastPerformanceData = pastPerformanceData4;
            }
            values = pastPerformanceData.getRiskMedium().getValues();
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            PastPerformanceData pastPerformanceData5 = this.mData;
            if (pastPerformanceData5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mData");
            } else {
                pastPerformanceData = pastPerformanceData5;
            }
            values = pastPerformanceData.getRiskHigh().getValues();
        }
        Intrinsics.checkNotNull(values);
        bundleArr[0] = new ChartDataSetAnimator.Bundle(indexOfDataSet, values);
        chartDataSetAnimator2.animate(bundleArr);
        select$lambda$12$highlightValue(this, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, lineChart, binding);
        PerformanceHistory performanceHistory = (PerformanceHistory) ArraysKt.lastOrNull(performanceHistoryArr);
        double annualisedPerformance = performanceHistory != null ? component.getAnnualisedPerformance(performanceHistoryArr, performanceHistory) : 0.0d;
        if (callback != null) {
            callback.invoke(true, Double.valueOf(annualisedPerformance), performance2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void select$lambda$12$setLabels(ScreenPortfolioPreviewPastPerfContentBinding screenPortfolioPreviewPastPerfContentBinding, LineChart lineChart, String str, String str2, String str3) {
        screenPortfolioPreviewPastPerfContentBinding.pastPerformanceYear.setText(str);
        screenPortfolioPreviewPastPerfContentBinding.pastPerformanceAllTime.headerEntryLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17874getWizardComponentPortfolioPreviewGraphPastTableAllTimeJxLJQgU(), new MfSParam[0]));
        screenPortfolioPreviewPastPerfContentBinding.pastPerformanceAllTime.headerEntryValue.setText(str2);
        screenPortfolioPreviewPastPerfContentBinding.pastPerformanceAvgAnnual.headerEntryValue.setText(str3);
        Intrinsics.checkNotNull(lineChart);
        isNotAttached.performHapticFeedback(lineChart);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void select$lambda$12$highlightValue(PortfolioPreviewPastPerfContent portfolioPreviewPastPerfContent, String str, LineChart lineChart, ScreenPortfolioPreviewPastPerfContentBinding screenPortfolioPreviewPastPerfContentBinding) {
        Float f = portfolioPreviewPastPerfContent.mLastSelectedX;
        PastPerformanceData pastPerformanceData = null;
        if (f == null) {
            PastPerformanceData pastPerformanceData2 = portfolioPreviewPastPerfContent.mData;
            if (pastPerformanceData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mData");
                pastPerformanceData2 = null;
            }
            List<T> values = pastPerformanceData2.getCurrent().getValues();
            Intrinsics.checkNotNullExpressionValue(values, "getValues(...)");
            Entry entry = (Entry) CollectionsKt.lastOrNull((List) values);
            f = entry != null ? Float.valueOf(entry.getX()) : null;
        }
        if (f != null) {
            float floatValue = f.floatValue();
            PastPerformanceData pastPerformanceData3 = portfolioPreviewPastPerfContent.mData;
            if (pastPerformanceData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mData");
                pastPerformanceData3 = null;
            }
            if (pastPerformanceData3.getCurrent().getEntryForXValue(floatValue, 0.0f) != 0) {
                LineData lineData = (LineData) lineChart.getData();
                PastPerformanceData pastPerformanceData4 = portfolioPreviewPastPerfContent.mData;
                if (pastPerformanceData4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mData");
                } else {
                    pastPerformanceData = pastPerformanceData4;
                }
                lineChart.highlightValue(floatValue, lineData.getIndexOfDataSet(pastPerformanceData.getCurrent()), true);
                return;
            }
            select$lambda$12$setLabels(screenPortfolioPreviewPastPerfContentBinding, lineChart, str, str, str);
        }
    }
}
