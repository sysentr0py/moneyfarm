package com.moneyfarm.sections.instrument.order.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OrderHistoryUIModel.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderHistoryUIModelComparator;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OrderHistoryUIModelComparator extends DiffUtil.ItemCallback<OrderHistoryAdapter.BaseSearch> {
    public static final OrderHistoryUIModelComparator INSTANCE = new OrderHistoryUIModelComparator();
    public static final int $stable = 8;

    private OrderHistoryUIModelComparator() {
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public boolean areItemsTheSame(OrderHistoryAdapter.BaseSearch oldItem, OrderHistoryAdapter.BaseSearch newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof OrderHistoryUIModel) && (newItem instanceof OrderHistoryUIModel)) {
            return Intrinsics.areEqual(((OrderHistoryUIModel) oldItem).getId(), ((OrderHistoryUIModel) newItem).getId());
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public boolean areContentsTheSame(OrderHistoryAdapter.BaseSearch oldItem, OrderHistoryAdapter.BaseSearch newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem, newItem);
    }
}
