package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.order.model.OrderUIModel;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingOrdersListUseCase.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/PageOrderList;", "", "orderList", "", "Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel;", MessageType.PAGE, "", "<init>", "(Ljava/util/List;I)V", "getOrderList", "()Ljava/util/List;", "getPage", "()I", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PageOrderList {
    public static final int $stable = 8;
    private final List<OrderUIModel> orderList;
    private final int page;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PageOrderList copy$default(PageOrderList pageOrderList, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = pageOrderList.orderList;
        }
        if ((i2 & 2) != 0) {
            i = pageOrderList.page;
        }
        return pageOrderList.copy(list, i);
    }

    public final List<OrderUIModel> component1() {
        return this.orderList;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPage() {
        return this.page;
    }

    public final PageOrderList copy(List<OrderUIModel> orderList, int page) {
        Intrinsics.checkNotNullParameter(orderList, "orderList");
        return new PageOrderList(orderList, page);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageOrderList)) {
            return false;
        }
        PageOrderList pageOrderList = (PageOrderList) other;
        return Intrinsics.areEqual(this.orderList, pageOrderList.orderList) && this.page == pageOrderList.page;
    }

    public int hashCode() {
        return (this.orderList.hashCode() * 31) + Integer.hashCode(this.page);
    }

    public String toString() {
        return "PageOrderList(orderList=" + this.orderList + ", page=" + this.page + ")";
    }

    public PageOrderList(List<OrderUIModel> orderList, int i) {
        Intrinsics.checkNotNullParameter(orderList, "orderList");
        this.orderList = orderList;
        this.page = i;
    }

    public final List<OrderUIModel> getOrderList() {
        return this.orderList;
    }

    public final int getPage() {
        return this.page;
    }
}
