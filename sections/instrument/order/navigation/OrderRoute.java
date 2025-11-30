package com.moneyfarm.sections.instrument.order.navigation;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import com.moneyfarm.R;
import com.moneyfarm.navigation.routing.RouteById;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OrderRoute.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0013\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute;", "Lcom/moneyfarm/navigation/routing/RouteById;", "actionId", "", "<init>", "(I)V", "OrderDetail", "OrderCancelResult", "OrderHistory", "OrderFilter", "Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute$OrderCancelResult;", "Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute$OrderDetail;", "Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute$OrderFilter;", "Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute$OrderHistory;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class OrderRoute extends RouteById {
    public static final int $stable = 0;

    public /* synthetic */ OrderRoute(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    /* compiled from: OrderRoute.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute$OrderDetail;", "Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute;", "orderId", "", "<init>", "(Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "getBundle", "Landroid/os/Bundle;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OrderDetail extends OrderRoute {
        public static final int $stable = 0;
        private final String orderId;

        public static /* synthetic */ OrderDetail copy$default(OrderDetail orderDetail, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orderDetail.orderId;
            }
            return orderDetail.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        public final OrderDetail copy(String orderId) {
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            return new OrderDetail(orderId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OrderDetail) && Intrinsics.areEqual(this.orderId, ((OrderDetail) other).orderId);
        }

        public int hashCode() {
            return this.orderId.hashCode();
        }

        public String toString() {
            return "OrderDetail(orderId=" + this.orderId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderDetail(String orderId) {
            super(R.id.instrumentOrderDetailFragment, null);
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            this.orderId = orderId;
        }

        public final String getOrderId() {
            return this.orderId;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to("id", this.orderId));
        }
    }

    private OrderRoute(int i) {
        super(i);
    }

    /* compiled from: OrderRoute.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute$OrderCancelResult;", "Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OrderCancelResult extends OrderRoute {
        public static final int $stable = 0;
        public static final OrderCancelResult INSTANCE = new OrderCancelResult();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderCancelResult)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 892317472;
        }

        public String toString() {
            return "OrderCancelResult";
        }

        private OrderCancelResult() {
            super(R.id.instrumentOrderCancelResultFragment, null);
        }
    }

    /* compiled from: OrderRoute.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute$OrderHistory;", "Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "getBundle", "Landroid/os/Bundle;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OrderHistory extends OrderRoute {
        public static final int $stable = 0;
        private final String portfolioId;

        public static /* synthetic */ OrderHistory copy$default(OrderHistory orderHistory, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orderHistory.portfolioId;
            }
            return orderHistory.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final OrderHistory copy(String portfolioId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            return new OrderHistory(portfolioId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OrderHistory) && Intrinsics.areEqual(this.portfolioId, ((OrderHistory) other).portfolioId);
        }

        public int hashCode() {
            return this.portfolioId.hashCode();
        }

        public String toString() {
            return "OrderHistory(portfolioId=" + this.portfolioId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderHistory(String portfolioId) {
            super(R.id.orderHistoryFragment, null);
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.portfolioId = portfolioId;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to("id", this.portfolioId));
        }
    }

    /* compiled from: OrderRoute.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute$OrderFilter;", "Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OrderFilter extends OrderRoute {
        public static final int $stable = 0;
        public static final OrderFilter INSTANCE = new OrderFilter();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderFilter)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -577880543;
        }

        public String toString() {
            return "OrderFilter";
        }

        private OrderFilter() {
            super(R.id.orderHistoryFilterFragment, null);
        }
    }
}
