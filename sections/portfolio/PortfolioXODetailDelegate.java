package com.moneyfarm.sections.portfolio;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* compiled from: PortfolioXODetailDelegate.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioXODetailDelegate;", "", "reloadCash", "", "onClickCashDetails", "onClickPortfolioInsights", "reloadHoldings", "registerPendingOrderLiveData", "ordersHistoryClickListener", "Landroid/view/View$OnClickListener;", "showInfoBottomSheet", "title", "", "markdown", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface PortfolioXODetailDelegate {
    void onClickCashDetails();

    void onClickPortfolioInsights();

    void registerPendingOrderLiveData(View.OnClickListener ordersHistoryClickListener);

    void reloadCash();

    void reloadHoldings();

    void showInfoBottomSheet(String title, String markdown);
}
