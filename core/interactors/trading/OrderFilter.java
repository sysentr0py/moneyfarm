package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingOrdersListUseCase.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015Jh\u0010\u001e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\nHÖ\u0001J\t\u0010$\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015¨\u0006%"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/OrderFilter;", "", "portfolioId", "", "", "status", "instrumentId", "side", "Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", MessageType.PAGE, "", "pageSize", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getPortfolioId", "()Ljava/util/List;", "getStatus", "getInstrumentId", "getSide", "()Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "getPage", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPageSize", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/moneyfarm/core/interactors/trading/OrderFilter;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class OrderFilter {
    public static final int $stable = 8;
    private final List<String> instrumentId;
    private final Integer page;
    private final Integer pageSize;
    private final List<String> portfolioId;
    private final TradingSideEntity side;
    private final List<String> status;

    public OrderFilter() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ OrderFilter copy$default(OrderFilter orderFilter, List list, List list2, List list3, TradingSideEntity tradingSideEntity, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = orderFilter.portfolioId;
        }
        if ((i & 2) != 0) {
            list2 = orderFilter.status;
        }
        if ((i & 4) != 0) {
            list3 = orderFilter.instrumentId;
        }
        if ((i & 8) != 0) {
            tradingSideEntity = orderFilter.side;
        }
        if ((i & 16) != 0) {
            num = orderFilter.page;
        }
        if ((i & 32) != 0) {
            num2 = orderFilter.pageSize;
        }
        Integer num3 = num;
        Integer num4 = num2;
        return orderFilter.copy(list, list2, list3, tradingSideEntity, num3, num4);
    }

    public final List<String> component1() {
        return this.portfolioId;
    }

    public final List<String> component2() {
        return this.status;
    }

    public final List<String> component3() {
        return this.instrumentId;
    }

    /* renamed from: component4, reason: from getter */
    public final TradingSideEntity getSide() {
        return this.side;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getPage() {
        return this.page;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getPageSize() {
        return this.pageSize;
    }

    public final OrderFilter copy(List<String> portfolioId, List<String> status, List<String> instrumentId, TradingSideEntity side, Integer page, Integer pageSize) {
        return new OrderFilter(portfolioId, status, instrumentId, side, page, pageSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderFilter)) {
            return false;
        }
        OrderFilter orderFilter = (OrderFilter) other;
        return Intrinsics.areEqual(this.portfolioId, orderFilter.portfolioId) && Intrinsics.areEqual(this.status, orderFilter.status) && Intrinsics.areEqual(this.instrumentId, orderFilter.instrumentId) && this.side == orderFilter.side && Intrinsics.areEqual(this.page, orderFilter.page) && Intrinsics.areEqual(this.pageSize, orderFilter.pageSize);
    }

    public int hashCode() {
        List<String> list = this.portfolioId;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.status;
        int hashCode2 = (hashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.instrumentId;
        int hashCode3 = (hashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        TradingSideEntity tradingSideEntity = this.side;
        int hashCode4 = (hashCode3 + (tradingSideEntity == null ? 0 : tradingSideEntity.hashCode())) * 31;
        Integer num = this.page;
        int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.pageSize;
        return hashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "OrderFilter(portfolioId=" + this.portfolioId + ", status=" + this.status + ", instrumentId=" + this.instrumentId + ", side=" + this.side + ", page=" + this.page + ", pageSize=" + this.pageSize + ")";
    }

    public OrderFilter(List<String> list, List<String> list2, List<String> list3, TradingSideEntity tradingSideEntity, Integer num, Integer num2) {
        this.portfolioId = list;
        this.status = list2;
        this.instrumentId = list3;
        this.side = tradingSideEntity;
        this.page = num;
        this.pageSize = num2;
    }

    public /* synthetic */ OrderFilter(List list, List list2, List list3, TradingSideEntity tradingSideEntity, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2, (i & 4) != 0 ? null : list3, (i & 8) != 0 ? null : tradingSideEntity, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : num2);
    }

    public final List<String> getPortfolioId() {
        return this.portfolioId;
    }

    public final List<String> getStatus() {
        return this.status;
    }

    public final List<String> getInstrumentId() {
        return this.instrumentId;
    }

    public final TradingSideEntity getSide() {
        return this.side;
    }

    public final Integer getPage() {
        return this.page;
    }

    public final Integer getPageSize() {
        return this.pageSize;
    }
}
