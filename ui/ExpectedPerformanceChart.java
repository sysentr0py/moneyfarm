package com.moneyfarm.ui;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.compose.animation.graphics.vector.compat.XmlAnimatorParser_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.databinding.UiComponentLineChartMiniBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ui.LineChartMini;
import io.sentry.Session;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LineChartMini.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0003\u001d\u001e\u001fB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ8\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0001\u0010\u0019\u001a\u00020\u0007J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u000fH\u0002R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/moneyfarm/ui/ExpectedPerformanceChart;", "Lcom/moneyfarm/ui/LineChartMini;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentLineChartMiniBinding;", "getBinding", "()Lcom/moneyfarm/databinding/UiComponentLineChartMiniBinding;", "mCacheLow", "Lcom/moneyfarm/ui/ExpectedPerformanceChart$IbbotsonCache;", "setup", "", "startYear", "endYear", "minYValue", "", "maxYValue", "performances", "Lcom/moneyfarm/ui/ExpectedPerformanceChart$PerformanceInfo;", "chartBackgroundColor", "mapEntries", "info", "chartEntries", "IbbotsonData", "IbbotsonCache", "PerformanceInfo", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ExpectedPerformanceChart extends LineChartMini {
    public static final int $stable = 8;
    private final UiComponentLineChartMiniBinding binding;
    private final IbbotsonCache mCacheLow;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpectedPerformanceChart(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpectedPerformanceChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpectedPerformanceChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, null);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentLineChartMiniBinding inflate = UiComponentLineChartMiniBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.mCacheLow = new IbbotsonCache(null, null, null, null, null, null, 63, null);
        LineChart lineChart = inflate.chart;
        lineChart.setScaleEnabled(false);
        lineChart.setBorderWidth(1.0f);
        lineChart.getXAxis().setEnabled(false);
        YAxis axisLeft = lineChart.getAxisLeft();
        axisLeft.setEnabled(true);
        axisLeft.setDrawGridLines(false);
        axisLeft.setDrawAxisLine(false);
        lineChart.getAxisRight().setEnabled(false);
        lineChart.getDescription().setEnabled(false);
        lineChart.getLegend().setEnabled(false);
        lineChart.setPinchZoom(false);
        lineChart.setTouchEnabled(false);
        lineChart.setViewPortOffsets(0.0f, lineChart.getContentRect().top, 0.0f, lineChart.getContentRect().bottom);
    }

    public /* synthetic */ ExpectedPerformanceChart(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: LineChartMini.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\t2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020#R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000b¨\u0006$"}, d2 = {"Lcom/moneyfarm/ui/ExpectedPerformanceChart$IbbotsonData;", "", "context", "Landroid/content/Context;", "backgroundColor", "", "<init>", "(Landroid/content/Context;I)V", "perc0975", "Lcom/github/mikephil/charting/data/LineDataSet;", "getPerc0975", "()Lcom/github/mikephil/charting/data/LineDataSet;", "perc0725", "getPerc0725", "mean", "getMean", "perc0275", "getPerc0275", "perc0025", "getPerc0025", "investedAmount", "getInvestedAmount", "createDataSet", "label", "", "fillColor", "lineColor", XmlAnimatorParser_androidKt.TagSet, "", "dataSet", "data", "", "Lcom/github/mikephil/charting/data/Entry;", "setEntries", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "Lcom/moneyfarm/ui/ExpectedPerformanceChart$IbbotsonCache;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class IbbotsonData {
        public static final int $stable = 8;
        private final LineDataSet investedAmount;
        private final LineDataSet mean;
        private final LineDataSet perc0025;
        private final LineDataSet perc0275;
        private final LineDataSet perc0725;
        private final LineDataSet perc0975;

        public IbbotsonData(Context context, int i) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.perc0975 = createDataSet(context, "perc0975", DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryChild02), 0);
            this.perc0725 = createDataSet(context, "perc0725", DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryChild01), 0);
            this.mean = createDataSet(context, "mean", 0, DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryMain));
            this.perc0275 = createDataSet(context, "perc0275", DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryChild02), 0);
            this.perc0025 = createDataSet(context, "perc0025", DSExtensionsKt.tokenToColor(context, i), 0);
            this.investedAmount = createDataSet(context, "investedAmount", 0, DSExtensionsKt.tokenToColor(context, R.color.ChartSecondaryMain));
        }

        public final LineDataSet getPerc0975() {
            return this.perc0975;
        }

        public final LineDataSet getPerc0725() {
            return this.perc0725;
        }

        public final LineDataSet getMean() {
            return this.mean;
        }

        public final LineDataSet getPerc0275() {
            return this.perc0275;
        }

        public final LineDataSet getPerc0025() {
            return this.perc0025;
        }

        public final LineDataSet getInvestedAmount() {
            return this.investedAmount;
        }

        private final LineDataSet createDataSet(Context context, String label, int fillColor, int lineColor) {
            LineDataSet lineDataSet = new LineDataSet(new ArrayList(), label);
            lineDataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
            lineDataSet.setLineWidth(context.getResources().getDimension(com.moneyfarm.R.dimen.ChartLineWidth));
            lineDataSet.setFillAlpha(255);
            lineDataSet.setDrawCircles(false);
            lineDataSet.setDrawCircleHole(false);
            lineDataSet.setColor(lineColor);
            lineDataSet.setDrawFilled(true);
            lineDataSet.setDrawValues(false);
            lineDataSet.setFillDrawable(new ColorDrawable(fillColor));
            return lineDataSet;
        }

        private final void set(LineDataSet dataSet, List<? extends Entry> data) {
            dataSet.clear();
            dataSet.getValues().addAll(data);
            dataSet.notifyDataSetChanged();
        }

        public final void setEntries(IbbotsonCache entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            set(this.perc0975, entries.getPerc0975());
            set(this.perc0725, entries.getPerc0725());
            set(this.perc0275, entries.getPerc0275());
            set(this.perc0025, entries.getPerc0025());
            set(this.mean, entries.getMean());
            set(this.investedAmount, entries.getInvestedAmount());
        }
    }

    /* compiled from: LineChartMini.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003Ji\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006!"}, d2 = {"Lcom/moneyfarm/ui/ExpectedPerformanceChart$IbbotsonCache;", "", "perc0975", "", "Lcom/github/mikephil/charting/data/Entry;", "perc0725", "perc0275", "perc0025", "mean", "investedAmount", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getPerc0975", "()Ljava/util/List;", "getPerc0725", "getPerc0275", "getPerc0025", "getMean", "getInvestedAmount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class IbbotsonCache {
        public static final int $stable = 8;
        private final List<Entry> investedAmount;
        private final List<Entry> mean;
        private final List<Entry> perc0025;
        private final List<Entry> perc0275;
        private final List<Entry> perc0725;
        private final List<Entry> perc0975;

        public IbbotsonCache() {
            this(null, null, null, null, null, null, 63, null);
        }

        public static /* synthetic */ IbbotsonCache copy$default(IbbotsonCache ibbotsonCache, List list, List list2, List list3, List list4, List list5, List list6, int i, Object obj) {
            if ((i & 1) != 0) {
                list = ibbotsonCache.perc0975;
            }
            if ((i & 2) != 0) {
                list2 = ibbotsonCache.perc0725;
            }
            if ((i & 4) != 0) {
                list3 = ibbotsonCache.perc0275;
            }
            if ((i & 8) != 0) {
                list4 = ibbotsonCache.perc0025;
            }
            if ((i & 16) != 0) {
                list5 = ibbotsonCache.mean;
            }
            if ((i & 32) != 0) {
                list6 = ibbotsonCache.investedAmount;
            }
            List list7 = list5;
            List list8 = list6;
            return ibbotsonCache.copy(list, list2, list3, list4, list7, list8);
        }

        public final List<Entry> component1() {
            return this.perc0975;
        }

        public final List<Entry> component2() {
            return this.perc0725;
        }

        public final List<Entry> component3() {
            return this.perc0275;
        }

        public final List<Entry> component4() {
            return this.perc0025;
        }

        public final List<Entry> component5() {
            return this.mean;
        }

        public final List<Entry> component6() {
            return this.investedAmount;
        }

        public final IbbotsonCache copy(List<Entry> perc0975, List<Entry> perc0725, List<Entry> perc0275, List<Entry> perc0025, List<Entry> mean, List<Entry> investedAmount) {
            Intrinsics.checkNotNullParameter(perc0975, "perc0975");
            Intrinsics.checkNotNullParameter(perc0725, "perc0725");
            Intrinsics.checkNotNullParameter(perc0275, "perc0275");
            Intrinsics.checkNotNullParameter(perc0025, "perc0025");
            Intrinsics.checkNotNullParameter(mean, "mean");
            Intrinsics.checkNotNullParameter(investedAmount, "investedAmount");
            return new IbbotsonCache(perc0975, perc0725, perc0275, perc0025, mean, investedAmount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IbbotsonCache)) {
                return false;
            }
            IbbotsonCache ibbotsonCache = (IbbotsonCache) other;
            return Intrinsics.areEqual(this.perc0975, ibbotsonCache.perc0975) && Intrinsics.areEqual(this.perc0725, ibbotsonCache.perc0725) && Intrinsics.areEqual(this.perc0275, ibbotsonCache.perc0275) && Intrinsics.areEqual(this.perc0025, ibbotsonCache.perc0025) && Intrinsics.areEqual(this.mean, ibbotsonCache.mean) && Intrinsics.areEqual(this.investedAmount, ibbotsonCache.investedAmount);
        }

        public int hashCode() {
            return (((((((((this.perc0975.hashCode() * 31) + this.perc0725.hashCode()) * 31) + this.perc0275.hashCode()) * 31) + this.perc0025.hashCode()) * 31) + this.mean.hashCode()) * 31) + this.investedAmount.hashCode();
        }

        public String toString() {
            return "IbbotsonCache(perc0975=" + this.perc0975 + ", perc0725=" + this.perc0725 + ", perc0275=" + this.perc0275 + ", perc0025=" + this.perc0025 + ", mean=" + this.mean + ", investedAmount=" + this.investedAmount + ")";
        }

        public IbbotsonCache(List<Entry> perc0975, List<Entry> perc0725, List<Entry> perc0275, List<Entry> perc0025, List<Entry> mean, List<Entry> investedAmount) {
            Intrinsics.checkNotNullParameter(perc0975, "perc0975");
            Intrinsics.checkNotNullParameter(perc0725, "perc0725");
            Intrinsics.checkNotNullParameter(perc0275, "perc0275");
            Intrinsics.checkNotNullParameter(perc0025, "perc0025");
            Intrinsics.checkNotNullParameter(mean, "mean");
            Intrinsics.checkNotNullParameter(investedAmount, "investedAmount");
            this.perc0975 = perc0975;
            this.perc0725 = perc0725;
            this.perc0275 = perc0275;
            this.perc0025 = perc0025;
            this.mean = mean;
            this.investedAmount = investedAmount;
        }

        public /* synthetic */ IbbotsonCache(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new ArrayList() : arrayList, (i & 2) != 0 ? new ArrayList() : arrayList2, (i & 4) != 0 ? new ArrayList() : arrayList3, (i & 8) != 0 ? new ArrayList() : arrayList4, (i & 16) != 0 ? new ArrayList() : arrayList5, (i & 32) != 0 ? new ArrayList() : arrayList6);
        }

        public final List<Entry> getPerc0975() {
            return this.perc0975;
        }

        public final List<Entry> getPerc0725() {
            return this.perc0725;
        }

        public final List<Entry> getPerc0275() {
            return this.perc0275;
        }

        public final List<Entry> getPerc0025() {
            return this.perc0025;
        }

        public final List<Entry> getMean() {
            return this.mean;
        }

        public final List<Entry> getInvestedAmount() {
            return this.investedAmount;
        }
    }

    /* compiled from: LineChartMini.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003Ji\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006!"}, d2 = {"Lcom/moneyfarm/ui/ExpectedPerformanceChart$PerformanceInfo;", "", "mean", "", "Lcom/moneyfarm/ui/LineChartMini$PerformanceHistory;", "perc0975", "perc0725", "perc0275", "perc0025", "investedAmount", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getMean", "()Ljava/util/List;", "getPerc0975", "getPerc0725", "getPerc0275", "getPerc0025", "getInvestedAmount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class PerformanceInfo {
        public static final int $stable = 8;
        private final List<LineChartMini.PerformanceHistory> investedAmount;
        private final List<LineChartMini.PerformanceHistory> mean;
        private final List<LineChartMini.PerformanceHistory> perc0025;
        private final List<LineChartMini.PerformanceHistory> perc0275;
        private final List<LineChartMini.PerformanceHistory> perc0725;
        private final List<LineChartMini.PerformanceHistory> perc0975;

        public static /* synthetic */ PerformanceInfo copy$default(PerformanceInfo performanceInfo, List list, List list2, List list3, List list4, List list5, List list6, int i, Object obj) {
            if ((i & 1) != 0) {
                list = performanceInfo.mean;
            }
            if ((i & 2) != 0) {
                list2 = performanceInfo.perc0975;
            }
            if ((i & 4) != 0) {
                list3 = performanceInfo.perc0725;
            }
            if ((i & 8) != 0) {
                list4 = performanceInfo.perc0275;
            }
            if ((i & 16) != 0) {
                list5 = performanceInfo.perc0025;
            }
            if ((i & 32) != 0) {
                list6 = performanceInfo.investedAmount;
            }
            List list7 = list5;
            List list8 = list6;
            return performanceInfo.copy(list, list2, list3, list4, list7, list8);
        }

        public final List<LineChartMini.PerformanceHistory> component1() {
            return this.mean;
        }

        public final List<LineChartMini.PerformanceHistory> component2() {
            return this.perc0975;
        }

        public final List<LineChartMini.PerformanceHistory> component3() {
            return this.perc0725;
        }

        public final List<LineChartMini.PerformanceHistory> component4() {
            return this.perc0275;
        }

        public final List<LineChartMini.PerformanceHistory> component5() {
            return this.perc0025;
        }

        public final List<LineChartMini.PerformanceHistory> component6() {
            return this.investedAmount;
        }

        public final PerformanceInfo copy(List<LineChartMini.PerformanceHistory> mean, List<LineChartMini.PerformanceHistory> perc0975, List<LineChartMini.PerformanceHistory> perc0725, List<LineChartMini.PerformanceHistory> perc0275, List<LineChartMini.PerformanceHistory> perc0025, List<LineChartMini.PerformanceHistory> investedAmount) {
            Intrinsics.checkNotNullParameter(mean, "mean");
            Intrinsics.checkNotNullParameter(perc0975, "perc0975");
            Intrinsics.checkNotNullParameter(perc0725, "perc0725");
            Intrinsics.checkNotNullParameter(perc0275, "perc0275");
            Intrinsics.checkNotNullParameter(perc0025, "perc0025");
            Intrinsics.checkNotNullParameter(investedAmount, "investedAmount");
            return new PerformanceInfo(mean, perc0975, perc0725, perc0275, perc0025, investedAmount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PerformanceInfo)) {
                return false;
            }
            PerformanceInfo performanceInfo = (PerformanceInfo) other;
            return Intrinsics.areEqual(this.mean, performanceInfo.mean) && Intrinsics.areEqual(this.perc0975, performanceInfo.perc0975) && Intrinsics.areEqual(this.perc0725, performanceInfo.perc0725) && Intrinsics.areEqual(this.perc0275, performanceInfo.perc0275) && Intrinsics.areEqual(this.perc0025, performanceInfo.perc0025) && Intrinsics.areEqual(this.investedAmount, performanceInfo.investedAmount);
        }

        public int hashCode() {
            return (((((((((this.mean.hashCode() * 31) + this.perc0975.hashCode()) * 31) + this.perc0725.hashCode()) * 31) + this.perc0275.hashCode()) * 31) + this.perc0025.hashCode()) * 31) + this.investedAmount.hashCode();
        }

        public String toString() {
            return "PerformanceInfo(mean=" + this.mean + ", perc0975=" + this.perc0975 + ", perc0725=" + this.perc0725 + ", perc0275=" + this.perc0275 + ", perc0025=" + this.perc0025 + ", investedAmount=" + this.investedAmount + ")";
        }

        public PerformanceInfo(List<LineChartMini.PerformanceHistory> mean, List<LineChartMini.PerformanceHistory> perc0975, List<LineChartMini.PerformanceHistory> perc0725, List<LineChartMini.PerformanceHistory> perc0275, List<LineChartMini.PerformanceHistory> perc0025, List<LineChartMini.PerformanceHistory> investedAmount) {
            Intrinsics.checkNotNullParameter(mean, "mean");
            Intrinsics.checkNotNullParameter(perc0975, "perc0975");
            Intrinsics.checkNotNullParameter(perc0725, "perc0725");
            Intrinsics.checkNotNullParameter(perc0275, "perc0275");
            Intrinsics.checkNotNullParameter(perc0025, "perc0025");
            Intrinsics.checkNotNullParameter(investedAmount, "investedAmount");
            this.mean = mean;
            this.perc0975 = perc0975;
            this.perc0725 = perc0725;
            this.perc0275 = perc0275;
            this.perc0025 = perc0025;
            this.investedAmount = investedAmount;
        }

        public final List<LineChartMini.PerformanceHistory> getMean() {
            return this.mean;
        }

        public final List<LineChartMini.PerformanceHistory> getPerc0975() {
            return this.perc0975;
        }

        public final List<LineChartMini.PerformanceHistory> getPerc0725() {
            return this.perc0725;
        }

        public final List<LineChartMini.PerformanceHistory> getPerc0275() {
            return this.perc0275;
        }

        public final List<LineChartMini.PerformanceHistory> getPerc0025() {
            return this.perc0025;
        }

        public final List<LineChartMini.PerformanceHistory> getInvestedAmount() {
            return this.investedAmount;
        }
    }

    public final UiComponentLineChartMiniBinding getBinding() {
        return this.binding;
    }

    public final void setup(int startYear, int endYear, float minYValue, float maxYValue, PerformanceInfo performances, int chartBackgroundColor) {
        Intrinsics.checkNotNullParameter(performances, "performances");
        Context context = this.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        IbbotsonData ibbotsonData = new IbbotsonData(context, chartBackgroundColor);
        mapEntries(performances, this.mCacheLow);
        ibbotsonData.setEntries(this.mCacheLow);
        this.binding.dateStart.setText(String.valueOf(startYear));
        this.binding.dateEnd.setText(String.valueOf(endYear));
        LineChart lineChart = this.binding.chart;
        Intrinsics.checkNotNull(lineChart);
        lineChart.setVisibility(0);
        LineData lineData = new LineData();
        lineData.addDataSet(ibbotsonData.getPerc0975());
        lineData.addDataSet(ibbotsonData.getPerc0725());
        lineData.addDataSet(ibbotsonData.getPerc0275());
        lineData.addDataSet(ibbotsonData.getPerc0025());
        lineData.addDataSet(ibbotsonData.getMean());
        lineData.addDataSet(ibbotsonData.getInvestedAmount());
        lineChart.setData(lineData);
        YAxis axisLeft = lineChart.getAxisLeft();
        axisLeft.setAxisMinimum(minYValue);
        axisLeft.setAxisMaximum(maxYValue);
        lineChart.refreshDrawableState();
        lineChart.invalidate();
    }

    private static final void mapEntries$map(List<LineChartMini.PerformanceHistory> list, List<Entry> list2) {
        list2.clear();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            LineChartMini.PerformanceHistory performanceHistory = (LineChartMini.PerformanceHistory) obj;
            Date date = performanceHistory.getDate();
            Entry entry = date != null ? new Entry(((float) date.getTime()) + i, performanceHistory.getValue().floatValue()) : null;
            if (entry != null) {
                arrayList.add(entry);
            }
            i = i2;
        }
        list2.addAll(arrayList);
    }

    private final void mapEntries(PerformanceInfo info, IbbotsonCache chartEntries) {
        mapEntries$map(info.getPerc0975(), chartEntries.getPerc0975());
        mapEntries$map(info.getPerc0725(), chartEntries.getPerc0725());
        mapEntries$map(info.getPerc0275(), chartEntries.getPerc0275());
        mapEntries$map(info.getPerc0025(), chartEntries.getPerc0025());
        mapEntries$map(info.getMean(), chartEntries.getMean());
        mapEntries$map(info.getInvestedAmount(), chartEntries.getInvestedAmount());
    }
}
