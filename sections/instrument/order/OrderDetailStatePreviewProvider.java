package com.moneyfarm.sections.instrument.order;

import android.R;
import androidx.compose.material.MenuKt;
import androidx.compose.ui.tooling.preview.PreviewParameterProvider;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.sections.instrument.composable.OrderItemUIModel;
import com.moneyfarm.sections.instrument.model.OrderItemStyle;
import com.moneyfarm.sections.instrument.order.OrderViewModel;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.ui.models.NotificationUiModel;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* compiled from: InstrumentOrderDetailFragment.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/OrderDetailStatePreviewProvider;", "Landroidx/compose/ui/tooling/preview/PreviewParameterProvider;", "Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OrderDetailState;", "<init>", "()V", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
final class OrderDetailStatePreviewProvider implements PreviewParameterProvider<OrderViewModel.OrderDetailState> {
    private final Sequence<OrderViewModel.OrderDetailState> values = SequencesKt.sequenceOf((Object[]) new OrderViewModel.OrderDetailState[]{new OrderViewModel.OrderDetailState.Success(CollectionsKt.listOf((Object[]) new OrderItemUIModel[]{new OrderItemUIModel.TicketInfo("Tesla", "26 Mag 2025, 16:43", "", R.drawable.star_on), new OrderItemUIModel.ItemInfo("State", null, "Filled", null, null, new OrderItemStyle.Normal(false, 1, null), 8, null), new OrderItemUIModel.ItemInfo("Fee", new OrderItemUIModel.InfoContent.Action("Cancel order", "", null, 4, null), "$0,34", null, null, new OrderItemStyle.Normal(false, 1, null), 8, null)}), AssetTypeEntity.BOND, InstrumentTradingFlowTypeUI.Buy, null, new NotificationUiModel(NotificationType.Info.INSTANCE, null, "Notification message", null, null, null, null, MenuKt.InTransitionDuration, null)), new OrderViewModel.OrderDetailState.Error(MfErrorEntity.EmptyError.INSTANCE), OrderViewModel.OrderDetailState.Loading.INSTANCE});

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public int getCount() {
        return super.getCount();
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public Sequence<OrderViewModel.OrderDetailState> getValues() {
        return this.values;
    }
}
