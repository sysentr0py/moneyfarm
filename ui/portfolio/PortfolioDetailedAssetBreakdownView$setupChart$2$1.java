package com.moneyfarm.ui.portfolio;

import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.moneyfarm.ui.portfolio.PortfolioDetailedAssetBreakdownView;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: PortfolioDetailedAssetBreakdownView.kt */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016¨\u0006\t"}, d2 = {"com/moneyfarm/ui/portfolio/PortfolioDetailedAssetBreakdownView$setupChart$2$1", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "onValueSelected", "", "e", "Lcom/github/mikephil/charting/data/Entry;", "h", "Lcom/github/mikephil/charting/highlight/Highlight;", "onNothingSelected", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioDetailedAssetBreakdownView$setupChart$2$1 implements OnChartValueSelectedListener {
    final /* synthetic */ PieChart $chartView;
    final /* synthetic */ FragmentManager $fragmentManager;
    final /* synthetic */ PieChart $this_apply;
    final /* synthetic */ PortfolioDetailedAssetBreakdownView this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PortfolioDetailedAssetBreakdownView$setupChart$2$1(PortfolioDetailedAssetBreakdownView portfolioDetailedAssetBreakdownView, FragmentManager fragmentManager, PieChart pieChart, PieChart pieChart2) {
        this.this$0 = portfolioDetailedAssetBreakdownView;
        this.$fragmentManager = fragmentManager;
        this.$this_apply = pieChart;
        this.$chartView = pieChart2;
    }

    @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
    public void onValueSelected(Entry e, Highlight h) {
        LinearLayout assetsContainer;
        Object data = e != null ? e.getData() : null;
        PortfolioDetailedAssetBreakdownView.ItemUI.SubItem subItem = data instanceof PortfolioDetailedAssetBreakdownView.ItemUI.SubItem ? (PortfolioDetailedAssetBreakdownView.ItemUI.SubItem) data : null;
        if (subItem == null) {
            return;
        }
        PortfolioDetailedAssetBreakdownView portfolioDetailedAssetBreakdownView = this.this$0;
        FragmentManager fragmentManager = this.$fragmentManager;
        assetsContainer = portfolioDetailedAssetBreakdownView.getAssetsContainer();
        View findViewWithTag = assetsContainer.findViewWithTag(subItem.getId());
        final PieChart pieChart = this.$chartView;
        portfolioDetailedAssetBreakdownView.animateAsset(fragmentManager, findViewWithTag, subItem, new Function0() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedAssetBreakdownView$setupChart$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onValueSelected$lambda$0;
                onValueSelected$lambda$0 = PortfolioDetailedAssetBreakdownView$setupChart$2$1.onValueSelected$lambda$0(PieChart.this);
                return onValueSelected$lambda$0;
            }
        });
        isNotAttached.performHapticFeedback(this.$this_apply);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onValueSelected$lambda$0(PieChart pieChart) {
        pieChart.highlightValues(null);
        return Unit.INSTANCE;
    }

    @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
    public void onNothingSelected() {
        this.$chartView.highlightValues(null);
    }
}
