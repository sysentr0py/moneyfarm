package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.IbbotsonInfo;
import com.moneyfarm.data.p002enum.PortfolioRisk;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.ui.ExpectedPerformanceChart;
import com.moneyfarm.ui.LineChartMini;
import io.sentry.Session;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PerformanceCard.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ<\u0010\u0012\u001a\u00020\u00132\b\u0010\n\u001a\u0004\u0018\u00010\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bJ\u001a\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010\u001e\u001a\u00020\u00072\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u001fH\u0002J\b\u0010 \u001a\u00020\u0007H\u0002J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\"H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/moneyfarm/ui/ExpectedPerformanceCard;", "Lcom/moneyfarm/ui/PerformanceCard;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "expectedPerformanceLow", "Lcom/moneyfarm/ui/ExpectedPerformanceChart$PerformanceInfo;", "expectedPerformanceMedium", "expectedPerformanceHigh", InstrumentTradingActivity.INITIAL_AMOUNT, "", "monthlyContributions", "maxExpectedYears", "setupExpectedPerformanceCard", "", "Lcom/moneyfarm/data/legacy/IbbotsonInfo;", "Ljava/math/BigDecimal;", "monthlyContribution", "scaleSeries", "", "selectExpectedPerformance", "riskLevel", "Lcom/moneyfarm/data/enum/PortfolioRisk;", "ibbotsonToPerformanceInfo", "ibbotson", "maxYearsExpectedPerformances", "", "getExpectedYearsLabelValue", "getMinChartYValue", "", "getMaxChartYValue", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ExpectedPerformanceCard extends PerformanceCard {
    public static final int MIN_YEARS_TO_VISUALISE = 11;
    private ExpectedPerformanceChart.PerformanceInfo expectedPerformanceHigh;
    private ExpectedPerformanceChart.PerformanceInfo expectedPerformanceLow;
    private ExpectedPerformanceChart.PerformanceInfo expectedPerformanceMedium;
    private double initialAmount;
    private int maxExpectedYears;
    private double monthlyContributions;
    public static final int $stable = 8;

    /* compiled from: PerformanceCard.kt */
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpectedPerformanceCard(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpectedPerformanceCard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpectedPerformanceCard(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ExpectedPerformanceCard(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setupExpectedPerformanceCard(IbbotsonInfo expectedPerformanceLow, IbbotsonInfo expectedPerformanceMedium, IbbotsonInfo expectedPerformanceHigh, BigDecimal initialAmount, BigDecimal monthlyContribution, boolean scaleSeries) {
        Intrinsics.checkNotNullParameter(initialAmount, "initialAmount");
        Intrinsics.checkNotNullParameter(monthlyContribution, "monthlyContribution");
        PastPerformanceChart pastPerformanceChart = getBinding().pastPerformanceChart;
        Intrinsics.checkNotNullExpressionValue(pastPerformanceChart, "pastPerformanceChart");
        pastPerformanceChart.setVisibility(8);
        this.maxExpectedYears = maxYearsExpectedPerformances(CollectionsKt.listOf((Object[]) new IbbotsonInfo[]{expectedPerformanceLow, expectedPerformanceMedium, expectedPerformanceHigh}));
        getBinding().textViewTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17913x6983009(), new MfSParam[0]));
        getBinding().textViewLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17914x7baf30d7(), new MfSParam((MfSParam.Key) MfSParam.Key.Years.INSTANCE, getExpectedYearsLabelValue())));
        this.initialAmount = initialAmount.doubleValue();
        this.monthlyContributions = monthlyContribution.doubleValue();
        this.expectedPerformanceLow = ibbotsonToPerformanceInfo(expectedPerformanceLow, scaleSeries);
        this.expectedPerformanceMedium = ibbotsonToPerformanceInfo(expectedPerformanceMedium, scaleSeries);
        this.expectedPerformanceHigh = ibbotsonToPerformanceInfo(expectedPerformanceHigh, scaleSeries);
        ExpectedPerformanceChart expectedPerformanceChart = getBinding().expectedPerformanceChart;
        ExpectedPerformanceCard expectedPerformanceCard = this;
        ExpectedPerformanceChart.PerformanceInfo performanceInfo = null;
        int year$default = PerformanceCard.getYear$default(expectedPerformanceCard, null, 1, null);
        int year$default2 = PerformanceCard.getYear$default(expectedPerformanceCard, null, 1, null) + getExpectedYearsLabelValue();
        float minChartYValue = getMinChartYValue();
        float maxChartYValue = getMaxChartYValue();
        ExpectedPerformanceChart.PerformanceInfo performanceInfo2 = this.expectedPerformanceMedium;
        if (performanceInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expectedPerformanceMedium");
            performanceInfo2 = null;
        }
        List<LineChartMini.PerformanceHistory> mean = performanceInfo2.getMean();
        ExpectedPerformanceChart.PerformanceInfo performanceInfo3 = this.expectedPerformanceMedium;
        if (performanceInfo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expectedPerformanceMedium");
            performanceInfo3 = null;
        }
        List<LineChartMini.PerformanceHistory> perc0025 = performanceInfo3.getPerc0025();
        ExpectedPerformanceChart.PerformanceInfo performanceInfo4 = this.expectedPerformanceMedium;
        if (performanceInfo4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expectedPerformanceMedium");
            performanceInfo4 = null;
        }
        List<LineChartMini.PerformanceHistory> perc0275 = performanceInfo4.getPerc0275();
        ExpectedPerformanceChart.PerformanceInfo performanceInfo5 = this.expectedPerformanceMedium;
        if (performanceInfo5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expectedPerformanceMedium");
            performanceInfo5 = null;
        }
        List<LineChartMini.PerformanceHistory> perc0725 = performanceInfo5.getPerc0725();
        ExpectedPerformanceChart.PerformanceInfo performanceInfo6 = this.expectedPerformanceMedium;
        if (performanceInfo6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expectedPerformanceMedium");
            performanceInfo6 = null;
        }
        List<LineChartMini.PerformanceHistory> perc0975 = performanceInfo6.getPerc0975();
        ExpectedPerformanceChart.PerformanceInfo performanceInfo7 = this.expectedPerformanceMedium;
        if (performanceInfo7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expectedPerformanceMedium");
        } else {
            performanceInfo = performanceInfo7;
        }
        expectedPerformanceChart.setup(year$default, year$default2, minChartYValue, maxChartYValue, new ExpectedPerformanceChart.PerformanceInfo(mean, perc0975, perc0725, perc0275, perc0025, performanceInfo.getInvestedAmount()), R.color.SpaceSurfaceRegular);
    }

    public final void selectExpectedPerformance(PortfolioRisk riskLevel) {
        ExpectedPerformanceChart.PerformanceInfo performanceInfo;
        ExpectedPerformanceChart.PerformanceInfo performanceInfo2;
        Number value;
        Number value2;
        Intrinsics.checkNotNullParameter(riskLevel, "riskLevel");
        if (this.expectedPerformanceLow == null && this.expectedPerformanceMedium == null && this.expectedPerformanceHigh == null) {
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[riskLevel.ordinal()];
        if (i == 1) {
            performanceInfo = this.expectedPerformanceLow;
            if (performanceInfo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("expectedPerformanceLow");
                performanceInfo2 = null;
            }
            performanceInfo2 = performanceInfo;
        } else if (i == 2) {
            performanceInfo = this.expectedPerformanceMedium;
            if (performanceInfo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("expectedPerformanceMedium");
                performanceInfo2 = null;
            }
            performanceInfo2 = performanceInfo;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            performanceInfo = this.expectedPerformanceHigh;
            if (performanceInfo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("expectedPerformanceHigh");
                performanceInfo2 = null;
            }
            performanceInfo2 = performanceInfo;
        }
        TextView textView = getBinding().textViewValue;
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        LineChartMini.PerformanceHistory performanceHistory = (LineChartMini.PerformanceHistory) CollectionsKt.lastOrNull((List) performanceInfo2.getMean());
        double d = 0.0d;
        textView.setText(MfStringUtils.formatAmount$default(mfStringUtils, (performanceHistory == null || (value2 = performanceHistory.getValue()) == null) ? 0.0d : value2.doubleValue(), false, false, (String) null, false, 28, (Object) null));
        TextView textView2 = getBinding().textViewFooter;
        MfS.Companion companion = MfS.INSTANCE;
        String m17912x1d0e65a5 = MfSSmithersKey.INSTANCE.m17912x1d0e65a5();
        MfSParam[] mfSParamArr = new MfSParam[2];
        MfSParam.Key.Value value3 = MfSParam.Key.Value.INSTANCE;
        MfStringUtils mfStringUtils2 = MfStringUtils.INSTANCE;
        LineChartMini.PerformanceHistory performanceHistory2 = (LineChartMini.PerformanceHistory) CollectionsKt.lastOrNull((List) performanceInfo2.getInvestedAmount());
        if (performanceHistory2 != null && (value = performanceHistory2.getValue()) != null) {
            d = value.doubleValue();
        }
        mfSParamArr[0] = new MfSParam(value3, MfStringUtils.formatAmount$default(mfStringUtils2, d, false, false, (String) null, false, 28, (Object) null));
        mfSParamArr[1] = new MfSParam((MfSParam.Key) MfSParam.Key.Years.INSTANCE, getExpectedYearsLabelValue());
        textView2.setText(companion.m12700smithersCeaDx_A(m17912x1d0e65a5, mfSParamArr));
        ExpectedPerformanceCard expectedPerformanceCard = this;
        getBinding().expectedPerformanceChart.setup(PerformanceCard.getYear$default(expectedPerformanceCard, null, 1, null), PerformanceCard.getYear$default(expectedPerformanceCard, null, 1, null) + getExpectedYearsLabelValue(), getMinChartYValue(), getMaxChartYValue(), performanceInfo2, R.color.SpaceSurfaceRegular);
    }

    private final ExpectedPerformanceChart.PerformanceInfo ibbotsonToPerformanceInfo(IbbotsonInfo ibbotson, boolean scaleSeries) {
        int i;
        if (ibbotson == null) {
            List emptyList = CollectionsKt.emptyList();
            List emptyList2 = CollectionsKt.emptyList();
            return new ExpectedPerformanceChart.PerformanceInfo(emptyList, CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), emptyList2, CollectionsKt.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        int i2 = this.maxExpectedYears;
        int i3 = 0;
        while (true) {
            i = 1;
            if (i3 >= i2) {
                break;
            }
            IbbotsonInfo.ProjectedValue projectedValue = new IbbotsonInfo.ProjectedValue(0.0d, this.initialAmount + (i3 * 12 * this.monthlyContributions));
            arrayList.add(new LineChartMini.PerformanceHistory(MfStringUtils.INSTANCE.parseServerDate((PerformanceCard.getYear$default(this, null, 1, null) + i3) + "-01-01"), Float.valueOf((float) projectedValue.getMarketValue())));
            i3++;
        }
        List<IbbotsonInfo.ProjectedValue> ibbotsonToPerformanceInfo$getSerie = ibbotsonToPerformanceInfo$getSerie(this, scaleSeries, ibbotson.getMean());
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(ibbotsonToPerformanceInfo$getSerie, 10));
        int i4 = 0;
        for (Object obj : ibbotsonToPerformanceInfo$getSerie) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList2.add(new LineChartMini.PerformanceHistory(MfStringUtils.INSTANCE.parseServerDate((PerformanceCard.getYear$default(this, null, 1, null) + i4) + "-01-01"), Float.valueOf((float) ((IbbotsonInfo.ProjectedValue) obj).getMarketValue())));
            i4 = i5;
        }
        ArrayList arrayList3 = arrayList2;
        List<IbbotsonInfo.ProjectedValue> ibbotsonToPerformanceInfo$getSerie2 = ibbotsonToPerformanceInfo$getSerie(this, scaleSeries, ibbotson.getPerc0025());
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(ibbotsonToPerformanceInfo$getSerie2, 10));
        int i6 = 0;
        for (Object obj2 : ibbotsonToPerformanceInfo$getSerie2) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList4.add(new LineChartMini.PerformanceHistory(MfStringUtils.INSTANCE.parseServerDate((PerformanceCard.getYear$default(this, null, 1, null) + i6) + "-01-01"), Float.valueOf((float) ((IbbotsonInfo.ProjectedValue) obj2).getMarketValue())));
            i6 = i7;
        }
        ArrayList arrayList5 = arrayList4;
        List<IbbotsonInfo.ProjectedValue> ibbotsonToPerformanceInfo$getSerie3 = ibbotsonToPerformanceInfo$getSerie(this, scaleSeries, ibbotson.getPerc0275());
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(ibbotsonToPerformanceInfo$getSerie3, 10));
        int i8 = 0;
        for (Object obj3 : ibbotsonToPerformanceInfo$getSerie3) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList6.add(new LineChartMini.PerformanceHistory(MfStringUtils.INSTANCE.parseServerDate((PerformanceCard.getYear$default(this, null, 1, null) + i8) + "-01-01"), Float.valueOf((float) ((IbbotsonInfo.ProjectedValue) obj3).getMarketValue())));
            i8 = i9;
        }
        ArrayList arrayList7 = arrayList6;
        List<IbbotsonInfo.ProjectedValue> ibbotsonToPerformanceInfo$getSerie4 = ibbotsonToPerformanceInfo$getSerie(this, scaleSeries, ibbotson.getPerc0725());
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(ibbotsonToPerformanceInfo$getSerie4, 10));
        Iterator it = ibbotsonToPerformanceInfo$getSerie4.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Iterator it2 = it;
            arrayList8.add(new LineChartMini.PerformanceHistory(MfStringUtils.INSTANCE.parseServerDate((PerformanceCard.getYear$default(this, null, 1, null) + i10) + "-01-01"), Float.valueOf((float) ((IbbotsonInfo.ProjectedValue) next).getMarketValue())));
            i10 = i11;
            it = it2;
        }
        ArrayList arrayList9 = arrayList8;
        List<IbbotsonInfo.ProjectedValue> ibbotsonToPerformanceInfo$getSerie5 = ibbotsonToPerformanceInfo$getSerie(this, scaleSeries, ibbotson.getPerc0975());
        ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(ibbotsonToPerformanceInfo$getSerie5, 10));
        int i12 = 0;
        for (Object obj4 : ibbotsonToPerformanceInfo$getSerie5) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList10.add(new LineChartMini.PerformanceHistory(MfStringUtils.INSTANCE.parseServerDate((PerformanceCard.getYear$default(this, null, i, null) + i12) + "-01-01"), Float.valueOf((float) ((IbbotsonInfo.ProjectedValue) obj4).getMarketValue())));
            i12 = i13;
            i = 1;
        }
        return new ExpectedPerformanceChart.PerformanceInfo(arrayList3, arrayList10, arrayList9, arrayList7, arrayList5, arrayList);
    }

    private static final List<IbbotsonInfo.ProjectedValue> ibbotsonToPerformanceInfo$getSerie(ExpectedPerformanceCard expectedPerformanceCard, boolean z, List<IbbotsonInfo.ProjectedValue> list) {
        List<IbbotsonInfo.ProjectedValue> subList = list.subList(0, expectedPerformanceCard.maxExpectedYears);
        return z ? IbbotsonInfo.INSTANCE.scaleSerie(subList, expectedPerformanceCard.initialAmount, expectedPerformanceCard.monthlyContributions) : subList;
    }

    private final int maxYearsExpectedPerformances(List<IbbotsonInfo> ibbotson) {
        List filterNotNull = CollectionsKt.filterNotNull(ibbotson);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(filterNotNull, 10));
        Iterator it = filterNotNull.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((IbbotsonInfo) it.next()).getMean().size()));
        }
        return Math.min(11, ((Number) CollectionsKt.minOrThrow((Iterable<Double>) arrayList)).intValue());
    }

    private final int getExpectedYearsLabelValue() {
        return this.maxExpectedYears - 1;
    }

    @Override // com.moneyfarm.ui.PerformanceCard
    public float getMinChartYValue() {
        Number value;
        Number value2;
        Number value3;
        ExpectedPerformanceChart.PerformanceInfo performanceInfo = this.expectedPerformanceLow;
        Float f = null;
        if (performanceInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expectedPerformanceLow");
            performanceInfo = null;
        }
        LineChartMini.PerformanceHistory performanceHistory = (LineChartMini.PerformanceHistory) CollectionsKt.firstOrNull((List) performanceInfo.getInvestedAmount());
        if (performanceHistory != null && (value3 = performanceHistory.getValue()) != null) {
            return value3.floatValue();
        }
        ExpectedPerformanceChart.PerformanceInfo performanceInfo2 = this.expectedPerformanceMedium;
        if (performanceInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expectedPerformanceMedium");
            performanceInfo2 = null;
        }
        LineChartMini.PerformanceHistory performanceHistory2 = (LineChartMini.PerformanceHistory) CollectionsKt.firstOrNull((List) performanceInfo2.getInvestedAmount());
        if (performanceHistory2 != null && (value2 = performanceHistory2.getValue()) != null) {
            return value2.floatValue();
        }
        ExpectedPerformanceChart.PerformanceInfo performanceInfo3 = this.expectedPerformanceHigh;
        if (performanceInfo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expectedPerformanceHigh");
            performanceInfo3 = null;
        }
        LineChartMini.PerformanceHistory performanceHistory3 = (LineChartMini.PerformanceHistory) CollectionsKt.firstOrNull((List) performanceInfo3.getInvestedAmount());
        if (performanceHistory3 != null && (value = performanceHistory3.getValue()) != null) {
            f = Float.valueOf(value.floatValue());
        }
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    @Override // com.moneyfarm.ui.PerformanceCard
    public float getMaxChartYValue() {
        Number value;
        Number value2;
        Number value3;
        ExpectedPerformanceChart.PerformanceInfo performanceInfo = this.expectedPerformanceHigh;
        Float f = null;
        if (performanceInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expectedPerformanceHigh");
            performanceInfo = null;
        }
        LineChartMini.PerformanceHistory performanceHistory = (LineChartMini.PerformanceHistory) CollectionsKt.lastOrNull((List) performanceInfo.getPerc0975());
        if (performanceHistory != null && (value3 = performanceHistory.getValue()) != null) {
            return value3.floatValue();
        }
        ExpectedPerformanceChart.PerformanceInfo performanceInfo2 = this.expectedPerformanceMedium;
        if (performanceInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expectedPerformanceMedium");
            performanceInfo2 = null;
        }
        LineChartMini.PerformanceHistory performanceHistory2 = (LineChartMini.PerformanceHistory) CollectionsKt.lastOrNull((List) performanceInfo2.getPerc0975());
        if (performanceHistory2 != null && (value2 = performanceHistory2.getValue()) != null) {
            return value2.floatValue();
        }
        ExpectedPerformanceChart.PerformanceInfo performanceInfo3 = this.expectedPerformanceLow;
        if (performanceInfo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expectedPerformanceLow");
            performanceInfo3 = null;
        }
        LineChartMini.PerformanceHistory performanceHistory3 = (LineChartMini.PerformanceHistory) CollectionsKt.lastOrNull((List) performanceInfo3.getPerc0975());
        if (performanceHistory3 != null && (value = performanceHistory3.getValue()) != null) {
            f = Float.valueOf(value.floatValue());
        }
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }
}
