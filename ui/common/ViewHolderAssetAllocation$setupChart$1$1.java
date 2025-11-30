package com.moneyfarm.ui.common;

import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: ViewHolderAssetAllocation.kt */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016¨\u0006\t"}, d2 = {"com/moneyfarm/ui/common/ViewHolderAssetAllocation$setupChart$1$1", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "onValueSelected", "", "e", "Lcom/github/mikephil/charting/data/Entry;", "h", "Lcom/github/mikephil/charting/highlight/Highlight;", "onNothingSelected", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ViewHolderAssetAllocation$setupChart$1$1 implements OnChartValueSelectedListener {
    final /* synthetic */ Fragment $fragment;
    final /* synthetic */ PieChart $this_apply;
    final /* synthetic */ ViewHolderAssetAllocation this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewHolderAssetAllocation$setupChart$1$1(ViewHolderAssetAllocation viewHolderAssetAllocation, Fragment fragment, PieChart pieChart) {
        this.this$0 = viewHolderAssetAllocation;
        this.$fragment = fragment;
        this.$this_apply = pieChart;
    }

    @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
    public void onValueSelected(Entry e, Highlight h) {
        LinearLayout assetsContainer;
        Object data = e != null ? e.getData() : null;
        PortfolioCompositionEntity.Asset asset = data instanceof PortfolioCompositionEntity.Asset ? (PortfolioCompositionEntity.Asset) data : null;
        if (asset == null) {
            return;
        }
        ViewHolderAssetAllocation viewHolderAssetAllocation = this.this$0;
        Fragment fragment = this.$fragment;
        assetsContainer = viewHolderAssetAllocation.getAssetsContainer();
        View findViewWithTag = assetsContainer.findViewWithTag(asset.getId());
        String legacyId = asset.getLegacyId();
        String smithers = MfS.INSTANCE.smithers(asset.getNameKey(), new MfSParam[0]);
        final ViewHolderAssetAllocation viewHolderAssetAllocation2 = this.this$0;
        viewHolderAssetAllocation.animateAsset(fragment, findViewWithTag, legacyId, smithers, new Function0() { // from class: com.moneyfarm.ui.common.ViewHolderAssetAllocation$setupChart$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onValueSelected$lambda$0;
                onValueSelected$lambda$0 = ViewHolderAssetAllocation$setupChart$1$1.onValueSelected$lambda$0(ViewHolderAssetAllocation.this);
                return onValueSelected$lambda$0;
            }
        });
        isNotAttached.performHapticFeedback(this.$this_apply);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onValueSelected$lambda$0(ViewHolderAssetAllocation viewHolderAssetAllocation) {
        PieChart chartView;
        chartView = viewHolderAssetAllocation.getChartView();
        chartView.highlightValues(null);
        return Unit.INSTANCE;
    }

    @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
    public void onNothingSelected() {
        PieChart chartView;
        chartView = this.this$0.getChartView();
        chartView.highlightValues(null);
    }
}
