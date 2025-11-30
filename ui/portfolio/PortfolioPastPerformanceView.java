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
import io.sentry.Session;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPastPerformanceView.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J`\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0019R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/ui/portfolio/PortfolioPastPerformanceView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/moneyfarm/databinding/UiComponentPortfolioPerformanceViewBinding;", "setup", "", "pastPerformances", "", "Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceHistory;", "header", "", "descriptionTest", "footer", "hasChevron", "", "onCardClickListener", "Landroid/view/View$OnClickListener;", "performanceText", "minYValue", "", "maxYValue", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPastPerformanceView extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentPortfolioPerformanceViewBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioPastPerformanceView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioPastPerformanceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentPortfolioPerformanceViewBinding inflate = UiComponentPortfolioPerformanceViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ExpectedPerformanceChart expectedPerformanceChart = inflate.portfolioPerformanceContent.expectedPerformanceChart;
        Intrinsics.checkNotNullExpressionValue(expectedPerformanceChart, "expectedPerformanceChart");
        expectedPerformanceChart.setVisibility(8);
        ImageView imageViewChevron = inflate.portfolioPerformanceContent.imageViewChevron;
        Intrinsics.checkNotNullExpressionValue(imageViewChevron, "imageViewChevron");
        DSExtensionsKt.setUniconsIconAndHideIfEmpty(imageViewChevron, HugeIcons.INSTANCE.getIcon("arrow-right-01"), Unicons.Common.AngleRight.getSize(), 0, R.color.InterfaceNeutralStrong);
    }

    public /* synthetic */ PortfolioPastPerformanceView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public static /* synthetic */ void setup$default(PortfolioPastPerformanceView portfolioPastPerformanceView, List list, String str, String str2, String str3, boolean z, View.OnClickListener onClickListener, String str4, Number number, Number number2, int i, Object obj) {
        String str5;
        Number number3;
        Number number4;
        Double valueOf;
        Object next;
        Double valueOf2;
        double pow;
        Number value;
        Number value2;
        Date date;
        Date date2;
        boolean z2 = (i & 16) != 0 ? false : z;
        Object obj2 = null;
        View.OnClickListener onClickListener2 = (i & 32) != 0 ? null : onClickListener;
        if ((i & 64) != 0) {
            PerformanceHistory performanceHistory = (PerformanceHistory) CollectionsKt.lastOrNull(list);
            PerformanceHistory performanceHistory2 = (PerformanceHistory) CollectionsKt.firstOrNull(list);
            long j = 0;
            long time = (performanceHistory2 == null || (date2 = performanceHistory2.getDate()) == null) ? 0L : date2.getTime();
            if (performanceHistory != null && (date = performanceHistory.getDate()) != null) {
                j = date.getTime();
            }
            long convert = TimeUnit.DAYS.convert(j - time, TimeUnit.MILLISECONDS);
            if (convert < 365) {
                pow = (performanceHistory == null || (value2 = performanceHistory.getValue()) == null) ? 0.0d : value2.doubleValue();
            } else {
                double d = 1;
                pow = Math.pow(((performanceHistory == null || (value = performanceHistory.getValue()) == null) ? 0.0d : value.doubleValue()) + d, 365.0d / convert) - d;
            }
            str5 = MfStringUtils.INSTANCE.formatPerformance(pow);
        } else {
            str5 = str4;
        }
        if ((i & 128) != 0) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    double doubleValue = ((PerformanceHistory) next).getValue().doubleValue();
                    do {
                        Object next2 = it.next();
                        double doubleValue2 = ((PerformanceHistory) next2).getValue().doubleValue();
                        if (Double.compare(doubleValue, doubleValue2) > 0) {
                            next = next2;
                            doubleValue = doubleValue2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            PerformanceHistory performanceHistory3 = (PerformanceHistory) next;
            if (performanceHistory3 == null || (valueOf2 = performanceHistory3.getValue()) == null) {
                valueOf2 = Double.valueOf(0.0d);
            }
            number3 = valueOf2;
        } else {
            number3 = number;
        }
        if ((i & 256) != 0) {
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                obj2 = it2.next();
                if (it2.hasNext()) {
                    double doubleValue3 = ((PerformanceHistory) obj2).getValue().doubleValue();
                    do {
                        Object next3 = it2.next();
                        double doubleValue4 = ((PerformanceHistory) next3).getValue().doubleValue();
                        if (Double.compare(doubleValue3, doubleValue4) < 0) {
                            obj2 = next3;
                            doubleValue3 = doubleValue4;
                        }
                    } while (it2.hasNext());
                }
            }
            PerformanceHistory performanceHistory4 = (PerformanceHistory) obj2;
            if (performanceHistory4 == null || (valueOf = performanceHistory4.getValue()) == null) {
                valueOf = Double.valueOf(0.0d);
            }
            number4 = valueOf;
        } else {
            number4 = number2;
        }
        portfolioPastPerformanceView.setup(list, str, str2, str3, z2, onClickListener2, str5, number3, number4);
    }

    public final void setup(List<PerformanceHistory> pastPerformances, String header, String descriptionTest, String footer, boolean hasChevron, View.OnClickListener onCardClickListener, String performanceText, Number minYValue, Number maxYValue) {
        Intrinsics.checkNotNullParameter(pastPerformances, "pastPerformances");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(descriptionTest, "descriptionTest");
        Intrinsics.checkNotNullParameter(footer, "footer");
        Intrinsics.checkNotNullParameter(performanceText, "performanceText");
        Intrinsics.checkNotNullParameter(minYValue, "minYValue");
        Intrinsics.checkNotNullParameter(maxYValue, "maxYValue");
        ImageView imageViewChevron = this.binding.portfolioPerformanceContent.imageViewChevron;
        Intrinsics.checkNotNullExpressionValue(imageViewChevron, "imageViewChevron");
        imageViewChevron.setVisibility(hasChevron ? 0 : 8);
        TextView textViewTitle = this.binding.portfolioPerformanceContent.textViewTitle;
        Intrinsics.checkNotNullExpressionValue(textViewTitle, "textViewTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(textViewTitle, header);
        TextView textViewLabel = this.binding.portfolioPerformanceContent.textViewLabel;
        Intrinsics.checkNotNullExpressionValue(textViewLabel, "textViewLabel");
        DSExtensionsKt.setTextAndHideIfEmpty(textViewLabel, descriptionTest);
        TextView textViewFooter = this.binding.portfolioPerformanceContent.textViewFooter;
        Intrinsics.checkNotNullExpressionValue(textViewFooter, "textViewFooter");
        DSExtensionsKt.setTextAndHideIfEmpty(textViewFooter, footer);
        TextView textViewValue = this.binding.portfolioPerformanceContent.textViewValue;
        Intrinsics.checkNotNullExpressionValue(textViewValue, "textViewValue");
        DSExtensionsKt.setTextAndHideIfEmpty(textViewValue, performanceText);
        PastPerformanceChart pastPerformanceChart = this.binding.portfolioPerformanceContent.pastPerformanceChart;
        float floatValue = minYValue.floatValue();
        float floatValue2 = maxYValue.floatValue();
        List<PerformanceHistory> list = pastPerformances;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PerformanceHistory performanceHistory : list) {
            arrayList.add(new LineChartMini.PerformanceHistory(performanceHistory.getDate(), performanceHistory.getValue()));
        }
        pastPerformanceChart.setup(floatValue, floatValue2, arrayList);
        this.binding.portfolioPerformanceContent.getRoot().setOnClickListener(onCardClickListener);
    }
}
