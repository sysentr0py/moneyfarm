package com.moneyfarm.ui.portfolio;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentPortfolioPerformanceViewBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.ui.ExpectedPerformanceChart;
import com.moneyfarm.ui.LineChartMini;
import com.moneyfarm.ui.PastPerformanceChart;
import com.moneyfarm.ui.portfolio.uimodels.PerformanceHistory;
import com.moneyfarm.ui.portfolio.uimodels.PerformanceInfo;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioExpectedReturnView.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007Jn\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001bR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/ui/portfolio/PortfolioExpectedReturnView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/moneyfarm/databinding/UiComponentPortfolioPerformanceViewBinding;", "setup", "", "performances", "Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceInfo;", "header", "", "expectationText", "footer", "hasChevron", "", "onCardClickListener", "Landroid/view/View$OnClickListener;", "amountText", "startYear", "", "endYear", "minYValue", "", "maxYValue", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioExpectedReturnView extends FrameLayout {
    public static final int MIN_YEARS_TO_VISUALISE = 10;
    private final UiComponentPortfolioPerformanceViewBinding binding;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioExpectedReturnView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioExpectedReturnView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentPortfolioPerformanceViewBinding inflate = UiComponentPortfolioPerformanceViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        PastPerformanceChart pastPerformanceChart = inflate.portfolioPerformanceContent.pastPerformanceChart;
        Intrinsics.checkNotNullExpressionValue(pastPerformanceChart, "pastPerformanceChart");
        pastPerformanceChart.setVisibility(8);
        ImageView imageViewChevron = inflate.portfolioPerformanceContent.imageViewChevron;
        Intrinsics.checkNotNullExpressionValue(imageViewChevron, "imageViewChevron");
        DSExtensionsKt.setUniconsIconAndHideIfEmpty(imageViewChevron, HugeIcons.INSTANCE.getIcon("arrow-right-01"), Unicons.Common.AngleRight.getSize(), 0, R.color.InterfaceNeutralStrong);
    }

    public /* synthetic */ PortfolioExpectedReturnView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public static /* synthetic */ void setup$default(PortfolioExpectedReturnView portfolioExpectedReturnView, PerformanceInfo performanceInfo, String str, String str2, String str3, boolean z, View.OnClickListener onClickListener, String str4, int i, int i2, float f, float f2, int i3, Object obj) {
        String str5;
        float f3;
        float f4;
        PortfolioExpectedReturnView portfolioExpectedReturnView2;
        PerformanceInfo performanceInfo2;
        String str6;
        String str7;
        String str8;
        Number value;
        Number value2;
        Number value3;
        boolean z2 = (i3 & 16) != 0 ? false : z;
        View.OnClickListener onClickListener2 = (i3 & 32) != 0 ? null : onClickListener;
        if ((i3 & 64) != 0) {
            MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
            PerformanceHistory performanceHistory = (PerformanceHistory) CollectionsKt.lastOrNull((List) performanceInfo.getMean());
            str5 = MfStringUtils.formatAmount$default(mfStringUtils, (performanceHistory == null || (value3 = performanceHistory.getValue()) == null) ? 0.0d : value3.doubleValue(), false, false, (String) null, false, 28, (Object) null);
        } else {
            str5 = str4;
        }
        int i4 = (i3 & 128) != 0 ? Calendar.getInstance().get(1) : i;
        int min = (i3 & 256) != 0 ? Math.min(10, performanceInfo.getMean().size()) + i4 : i2;
        float f5 = 0.0f;
        if ((i3 & 512) != 0) {
            PerformanceHistory performanceHistory2 = (PerformanceHistory) CollectionsKt.firstOrNull((List) performanceInfo.getInvestedAmount());
            f3 = (performanceHistory2 == null || (value2 = performanceHistory2.getValue()) == null) ? 0.0f : value2.floatValue();
        } else {
            f3 = f;
        }
        if ((i3 & 1024) != 0) {
            PerformanceHistory performanceHistory3 = (PerformanceHistory) CollectionsKt.lastOrNull((List) performanceInfo.getPerc0975());
            if (performanceHistory3 != null && (value = performanceHistory3.getValue()) != null) {
                f5 = value.floatValue();
            }
            f4 = f5;
            performanceInfo2 = performanceInfo;
            str6 = str;
            str7 = str2;
            str8 = str3;
            portfolioExpectedReturnView2 = portfolioExpectedReturnView;
        } else {
            f4 = f2;
            portfolioExpectedReturnView2 = portfolioExpectedReturnView;
            performanceInfo2 = performanceInfo;
            str6 = str;
            str7 = str2;
            str8 = str3;
        }
        portfolioExpectedReturnView2.setup(performanceInfo2, str6, str7, str8, z2, onClickListener2, str5, i4, min, f3, f4);
    }

    public final void setup(PerformanceInfo performances, String header, String expectationText, String footer, boolean hasChevron, View.OnClickListener onCardClickListener, String amountText, int startYear, int endYear, float minYValue, float maxYValue) {
        Intrinsics.checkNotNullParameter(performances, "performances");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(expectationText, "expectationText");
        Intrinsics.checkNotNullParameter(footer, "footer");
        Intrinsics.checkNotNullParameter(amountText, "amountText");
        ImageView imageViewChevron = this.binding.portfolioPerformanceContent.imageViewChevron;
        Intrinsics.checkNotNullExpressionValue(imageViewChevron, "imageViewChevron");
        imageViewChevron.setVisibility(hasChevron ? 0 : 8);
        TextView textViewTitle = this.binding.portfolioPerformanceContent.textViewTitle;
        Intrinsics.checkNotNullExpressionValue(textViewTitle, "textViewTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(textViewTitle, header);
        TextView textViewLabel = this.binding.portfolioPerformanceContent.textViewLabel;
        Intrinsics.checkNotNullExpressionValue(textViewLabel, "textViewLabel");
        DSExtensionsKt.setTextAndHideIfEmpty(textViewLabel, expectationText);
        TextView textViewFooter = this.binding.portfolioPerformanceContent.textViewFooter;
        Intrinsics.checkNotNullExpressionValue(textViewFooter, "textViewFooter");
        DSExtensionsKt.setTextAndHideIfEmpty(textViewFooter, footer);
        TextView textViewValue = this.binding.portfolioPerformanceContent.textViewValue;
        Intrinsics.checkNotNullExpressionValue(textViewValue, "textViewValue");
        DSExtensionsKt.setTextAndHideIfEmpty(textViewValue, amountText);
        ExpectedPerformanceChart expectedPerformanceChart = this.binding.portfolioPerformanceContent.expectedPerformanceChart;
        List<PerformanceHistory> mean = performances.getMean();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(mean, 10));
        for (PerformanceHistory performanceHistory : mean) {
            arrayList.add(new LineChartMini.PerformanceHistory(performanceHistory.getDate(), performanceHistory.getValue()));
        }
        ArrayList arrayList2 = arrayList;
        List<PerformanceHistory> perc0975 = performances.getPerc0975();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(perc0975, 10));
        for (PerformanceHistory performanceHistory2 : perc0975) {
            arrayList3.add(new LineChartMini.PerformanceHistory(performanceHistory2.getDate(), performanceHistory2.getValue()));
        }
        ArrayList arrayList4 = arrayList3;
        List<PerformanceHistory> perc0725 = performances.getPerc0725();
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(perc0725, 10));
        for (PerformanceHistory performanceHistory3 : perc0725) {
            arrayList5.add(new LineChartMini.PerformanceHistory(performanceHistory3.getDate(), performanceHistory3.getValue()));
        }
        ArrayList arrayList6 = arrayList5;
        List<PerformanceHistory> perc0275 = performances.getPerc0275();
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(perc0275, 10));
        for (PerformanceHistory performanceHistory4 : perc0275) {
            arrayList7.add(new LineChartMini.PerformanceHistory(performanceHistory4.getDate(), performanceHistory4.getValue()));
        }
        ArrayList arrayList8 = arrayList7;
        List<PerformanceHistory> perc0025 = performances.getPerc0025();
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(perc0025, 10));
        for (PerformanceHistory performanceHistory5 : perc0025) {
            arrayList9.add(new LineChartMini.PerformanceHistory(performanceHistory5.getDate(), performanceHistory5.getValue()));
        }
        ArrayList arrayList10 = arrayList9;
        List<PerformanceHistory> investedAmount = performances.getInvestedAmount();
        ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(investedAmount, 10));
        for (PerformanceHistory performanceHistory6 : investedAmount) {
            arrayList11.add(new LineChartMini.PerformanceHistory(performanceHistory6.getDate(), performanceHistory6.getValue()));
        }
        expectedPerformanceChart.setup(startYear, endYear, minYValue, maxYValue, new ExpectedPerformanceChart.PerformanceInfo(arrayList2, arrayList4, arrayList6, arrayList8, arrayList10, arrayList11), R.color.SpaceSurfaceRegular);
        this.binding.portfolioPerformanceContent.getRoot().setOnClickListener(onCardClickListener);
    }
}
