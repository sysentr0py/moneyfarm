package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.PerformanceHistory;
import com.moneyfarm.data.p002enum.PortfolioRisk;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.ui.LineChartMini;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PerformanceCard.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ0\u0010\u000f\u001a\u00020\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ*\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00150\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/ui/PastPerformanceCard;", "Lcom/moneyfarm/ui/PerformanceCard;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "performanceHistoryLow", "", "Lcom/moneyfarm/data/legacy/PerformanceHistory;", "performanceHistoryMedium", "performanceHistoryHigh", "setupPastPerformanceCard", "", "selectPerformance", "riskLevel", "Lcom/moneyfarm/data/enum/PortfolioRisk;", "annualisedPerformance", "", "worstPerformance", "Lkotlin/Pair;", "pastPerformanceNotAvailable", "", "performanceToShow", "getMinChartYValue", "", "getMaxChartYValue", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PastPerformanceCard extends PerformanceCard {
    public static final int $stable = 8;
    private List<PerformanceHistory> performanceHistoryHigh;
    private List<PerformanceHistory> performanceHistoryLow;
    private List<PerformanceHistory> performanceHistoryMedium;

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
    public PastPerformanceCard(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PastPerformanceCard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PastPerformanceCard(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PastPerformanceCard(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setupPastPerformanceCard(List<PerformanceHistory> performanceHistoryLow, List<PerformanceHistory> performanceHistoryMedium, List<PerformanceHistory> performanceHistoryHigh) {
        Intrinsics.checkNotNullParameter(performanceHistoryLow, "performanceHistoryLow");
        Intrinsics.checkNotNullParameter(performanceHistoryMedium, "performanceHistoryMedium");
        Intrinsics.checkNotNullParameter(performanceHistoryHigh, "performanceHistoryHigh");
        ExpectedPerformanceChart expectedPerformanceChart = getBinding().expectedPerformanceChart;
        Intrinsics.checkNotNullExpressionValue(expectedPerformanceChart, "expectedPerformanceChart");
        expectedPerformanceChart.setVisibility(8);
        this.performanceHistoryLow = performanceHistoryLow;
        this.performanceHistoryMedium = performanceHistoryMedium;
        this.performanceHistoryHigh = performanceHistoryHigh;
        getBinding().textViewTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17918x3ba4be6f(), new MfSParam[0]));
        getBinding().textViewLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17916xbad28209(), new MfSParam[0]));
        PastPerformanceChart pastPerformanceChart = getBinding().pastPerformanceChart;
        float minChartYValue = getMinChartYValue();
        float maxChartYValue = getMaxChartYValue();
        List<PerformanceHistory> list = performanceHistoryMedium;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PerformanceHistory performanceHistory : list) {
            arrayList.add(new LineChartMini.PerformanceHistory(MfStringUtils.INSTANCE.parseServerDate(performanceHistory.getDate()), Float.valueOf((float) performanceHistory.getPerformance())));
        }
        pastPerformanceChart.setup(minChartYValue, maxChartYValue, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void selectPerformance(PortfolioRisk riskLevel, double annualisedPerformance, Pair<Integer, Double> worstPerformance) {
        List<PerformanceHistory> list;
        Intrinsics.checkNotNullParameter(riskLevel, "riskLevel");
        Intrinsics.checkNotNullParameter(worstPerformance, "worstPerformance");
        int i = WhenMappings.$EnumSwitchMapping$0[riskLevel.ordinal()];
        if (i == 1) {
            list = this.performanceHistoryLow;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("performanceHistoryLow");
                list = null;
            }
            if (pastPerformanceNotAvailable(list)) {
            }
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                list = this.performanceHistoryHigh;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("performanceHistoryHigh");
                    list = null;
                }
                if (pastPerformanceNotAvailable(list)) {
                    TextView textViewLabel = getBinding().textViewLabel;
                    Intrinsics.checkNotNullExpressionValue(textViewLabel, "textViewLabel");
                    textViewLabel.setVisibility(8);
                    TextView textViewValue = getBinding().textViewValue;
                    Intrinsics.checkNotNullExpressionValue(textViewValue, "textViewValue");
                    textViewValue.setVisibility(8);
                    PastPerformanceChart pastPerformanceChart = getBinding().pastPerformanceChart;
                    Intrinsics.checkNotNullExpressionValue(pastPerformanceChart, "pastPerformanceChart");
                    pastPerformanceChart.setVisibility(8);
                    TextView textViewFooter = getBinding().textViewFooter;
                    Intrinsics.checkNotNullExpressionValue(textViewFooter, "textViewFooter");
                    textViewFooter.setVisibility(8);
                    TextView textView = getBinding().textViewEmpty;
                    textView.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17868getWizardComponentPortfolioPreviewGraphNoDataJxLJQgU(), new MfSParam[0]));
                    Intrinsics.checkNotNull(textView);
                    textView.setVisibility(0);
                    Intrinsics.checkNotNull(textView);
                    return;
                }
                TextView textViewEmpty = getBinding().textViewEmpty;
                Intrinsics.checkNotNullExpressionValue(textViewEmpty, "textViewEmpty");
                textViewEmpty.setVisibility(8);
                TextView textViewLabel2 = getBinding().textViewLabel;
                Intrinsics.checkNotNullExpressionValue(textViewLabel2, "textViewLabel");
                textViewLabel2.setVisibility(0);
                TextView textView2 = getBinding().textViewValue;
                textView2.setText(MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(annualisedPerformance), false, 2, null));
                Intrinsics.checkNotNull(textView2);
                textView2.setVisibility(0);
                TextView textView3 = getBinding().textViewFooter;
                textView3.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17917xc2c1510b(), new MfSParam((MfSParam.Key) MfSParam.Key.Year.INSTANCE, worstPerformance.getFirst().intValue()), new MfSParam(MfSParam.Key.Performance.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, worstPerformance.getSecond(), false, 2, null))));
                Intrinsics.checkNotNull(textView3);
                textView3.setVisibility(0);
                PastPerformanceChart pastPerformanceChart2 = getBinding().pastPerformanceChart;
                float minChartYValue = getMinChartYValue();
                float maxChartYValue = getMaxChartYValue();
                List<PerformanceHistory> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (PerformanceHistory performanceHistory : list2) {
                    arrayList.add(new LineChartMini.PerformanceHistory(MfStringUtils.INSTANCE.parseServerDate(performanceHistory.getDate()), Float.valueOf((float) performanceHistory.getPerformance())));
                }
                pastPerformanceChart2.setup(minChartYValue, maxChartYValue, arrayList);
                Intrinsics.checkNotNull(pastPerformanceChart2);
                pastPerformanceChart2.setVisibility(0);
                Intrinsics.checkNotNull(pastPerformanceChart2);
                return;
            }
            list = this.performanceHistoryMedium;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("performanceHistoryMedium");
                list = null;
            }
            if (pastPerformanceNotAvailable(list)) {
            }
        }
    }

    private final boolean pastPerformanceNotAvailable(List<PerformanceHistory> performanceToShow) {
        Integer num;
        PerformanceHistory performanceHistory = (PerformanceHistory) CollectionsKt.firstOrNull((List) performanceToShow);
        Integer num2 = null;
        if (performanceHistory != null) {
            MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
            String date = performanceHistory.getDate();
            if (date == null) {
                return true;
            }
            num = Integer.valueOf(getYear(mfStringUtils.parseServerDate(date)));
        } else {
            num = null;
        }
        PerformanceHistory performanceHistory2 = (PerformanceHistory) CollectionsKt.lastOrNull((List) performanceToShow);
        if (performanceHistory2 != null) {
            MfStringUtils mfStringUtils2 = MfStringUtils.INSTANCE;
            String date2 = performanceHistory2.getDate();
            if (date2 == null) {
                return true;
            }
            num2 = Integer.valueOf(getYear(mfStringUtils2.parseServerDate(date2)));
        }
        return performanceToShow.isEmpty() || Intrinsics.areEqual(num, num2);
    }

    @Override // com.moneyfarm.ui.PerformanceCard
    public float getMinChartYValue() {
        List<PerformanceHistory> list = this.performanceHistoryLow;
        List<PerformanceHistory> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("performanceHistoryLow");
            list = null;
        }
        PerformanceHistory performanceHistory = (PerformanceHistory) CollectionsKt.firstOrNull(CollectionsKt.sortedWith(list, new Comparator() { // from class: com.moneyfarm.ui.PastPerformanceCard$getMinChartYValue$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Double.valueOf(((PerformanceHistory) t).getPerformance()), Double.valueOf(((PerformanceHistory) t2).getPerformance()));
            }
        }));
        double performance = performanceHistory != null ? performanceHistory.getPerformance() : 0.0d;
        List<PerformanceHistory> list3 = this.performanceHistoryMedium;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("performanceHistoryMedium");
            list3 = null;
        }
        PerformanceHistory performanceHistory2 = (PerformanceHistory) CollectionsKt.firstOrNull(CollectionsKt.sortedWith(list3, new Comparator() { // from class: com.moneyfarm.ui.PastPerformanceCard$getMinChartYValue$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Double.valueOf(((PerformanceHistory) t).getPerformance()), Double.valueOf(((PerformanceHistory) t2).getPerformance()));
            }
        }));
        double performance2 = performanceHistory2 != null ? performanceHistory2.getPerformance() : 0.0d;
        List<PerformanceHistory> list4 = this.performanceHistoryHigh;
        if (list4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("performanceHistoryHigh");
        } else {
            list2 = list4;
        }
        PerformanceHistory performanceHistory3 = (PerformanceHistory) CollectionsKt.firstOrNull(CollectionsKt.sortedWith(list2, new Comparator() { // from class: com.moneyfarm.ui.PastPerformanceCard$getMinChartYValue$$inlined$sortedBy$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Double.valueOf(((PerformanceHistory) t).getPerformance()), Double.valueOf(((PerformanceHistory) t2).getPerformance()));
            }
        }));
        return (float) Math.min(performance, Math.min(performance2, performanceHistory3 != null ? performanceHistory3.getPerformance() : 0.0d));
    }

    @Override // com.moneyfarm.ui.PerformanceCard
    public float getMaxChartYValue() {
        List<PerformanceHistory> list = this.performanceHistoryLow;
        List<PerformanceHistory> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("performanceHistoryLow");
            list = null;
        }
        PerformanceHistory performanceHistory = (PerformanceHistory) CollectionsKt.lastOrNull(CollectionsKt.sortedWith(list, new Comparator() { // from class: com.moneyfarm.ui.PastPerformanceCard$getMaxChartYValue$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Double.valueOf(((PerformanceHistory) t).getPerformance()), Double.valueOf(((PerformanceHistory) t2).getPerformance()));
            }
        }));
        double performance = performanceHistory != null ? performanceHistory.getPerformance() : 0.0d;
        List<PerformanceHistory> list3 = this.performanceHistoryMedium;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("performanceHistoryMedium");
            list3 = null;
        }
        PerformanceHistory performanceHistory2 = (PerformanceHistory) CollectionsKt.lastOrNull(CollectionsKt.sortedWith(list3, new Comparator() { // from class: com.moneyfarm.ui.PastPerformanceCard$getMaxChartYValue$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Double.valueOf(((PerformanceHistory) t).getPerformance()), Double.valueOf(((PerformanceHistory) t2).getPerformance()));
            }
        }));
        double performance2 = performanceHistory2 != null ? performanceHistory2.getPerformance() : 0.0d;
        List<PerformanceHistory> list4 = this.performanceHistoryHigh;
        if (list4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("performanceHistoryHigh");
        } else {
            list2 = list4;
        }
        PerformanceHistory performanceHistory3 = (PerformanceHistory) CollectionsKt.lastOrNull(CollectionsKt.sortedWith(list2, new Comparator() { // from class: com.moneyfarm.ui.PastPerformanceCard$getMaxChartYValue$$inlined$sortedBy$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Double.valueOf(((PerformanceHistory) t).getPerformance()), Double.valueOf(((PerformanceHistory) t2).getPerformance()));
            }
        }));
        return (float) Math.max(performance, Math.max(performance2, performanceHistory3 != null ? performanceHistory3.getPerformance() : 0.0d));
    }
}
