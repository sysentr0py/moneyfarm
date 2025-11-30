package com.moneyfarm.sections.portfolio.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.order.model.OrderUIModel;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPendingOrdersViewHolderModel.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioPendingOrdersViewHolderModel;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "pendingOrders", "", "Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel;", "platform", "Lcom/moneyfarm/data/enum/Platform;", "blurModeEnabled", "", "ordersHistoryClickListener", "Landroid/view/View$OnClickListener;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "<init>", "(Ljava/util/List;Lcom/moneyfarm/data/enum/Platform;ZLandroid/view/View$OnClickListener;Lcom/moneyfarm/ui/viewholder/ViewHolderState;)V", "getPendingOrders", "()Ljava/util/List;", "getPlatform", "()Lcom/moneyfarm/data/enum/Platform;", "getBlurModeEnabled", "()Z", "getOrdersHistoryClickListener", "()Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioPendingOrdersViewHolderModel extends AbsPortfolioViewHolderModel {
    public static final int $stable = 8;
    private final boolean blurModeEnabled;
    private final View.OnClickListener ordersHistoryClickListener;
    private final List<OrderUIModel> pendingOrders;
    private final Platform platform;

    public /* synthetic */ PortfolioPendingOrdersViewHolderModel(List list, Platform platform, boolean z, View.OnClickListener onClickListener, ViewHolderState viewHolderState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, platform, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : onClickListener, viewHolderState);
    }

    public final List<OrderUIModel> getPendingOrders() {
        return this.pendingOrders;
    }

    public final Platform getPlatform() {
        return this.platform;
    }

    public final boolean getBlurModeEnabled() {
        return this.blurModeEnabled;
    }

    public final View.OnClickListener getOrdersHistoryClickListener() {
        return this.ordersHistoryClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioPendingOrdersViewHolderModel(List<OrderUIModel> pendingOrders, Platform platform, boolean z, View.OnClickListener onClickListener, ViewHolderState state) {
        super(state, AbsPortfolioViewHolderModel.Weight.PendingOrders, "portfolio-pending-orders", PortfolioDetailCardType.PendingOrder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15752getPortfolioPendingOrdersTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15747getPortfolioPendingOrdersCtaJxLJQgU(), new MfSParam[0]), onClickListener);
        Intrinsics.checkNotNullParameter(pendingOrders, "pendingOrders");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(state, "state");
        this.pendingOrders = pendingOrders;
        this.platform = platform;
        this.blurModeEnabled = z;
        this.ordersHistoryClickListener = onClickListener;
    }
}
