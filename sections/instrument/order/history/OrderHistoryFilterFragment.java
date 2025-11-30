package com.moneyfarm.sections.instrument.order.history;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenOrdersHistoryFilterBinding;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.order.model.OrderHistoryStatus;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.SelectionDetailedView;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OrderHistoryFilterFragment.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0006\u0010\u0017\u001a\u00020\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryFilterFragment;", "Lcom/moneyfarm/sections/instrument/order/history/OrdersHistoryAbsNavigationFlowBottomSheet;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/ScreenOrdersHistoryFilterBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenOrdersHistoryFilterBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenOrdersHistoryFilterBinding;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "setUI", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OrderHistoryFilterFragment extends OrdersHistoryAbsNavigationFlowBottomSheet {
    public static final int $stable = 8;
    public ScreenOrdersHistoryFilterBinding binding;

    public final ScreenOrdersHistoryFilterBinding getBinding() {
        ScreenOrdersHistoryFilterBinding screenOrdersHistoryFilterBinding = this.binding;
        if (screenOrdersHistoryFilterBinding != null) {
            return screenOrdersHistoryFilterBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(ScreenOrdersHistoryFilterBinding screenOrdersHistoryFilterBinding) {
        Intrinsics.checkNotNullParameter(screenOrdersHistoryFilterBinding, "<set-?>");
        this.binding = screenOrdersHistoryFilterBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenOrdersHistoryFilterBinding inflate = ScreenOrdersHistoryFilterBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setBinding(inflate);
        return getBinding().getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setUI();
    }

    @Override // com.moneyfarm.sections.instrument.order.history.OrdersHistoryAbsNavigationFlowBottomSheet, com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.PortfolioInstrument;
    }

    public final void setUI() {
        ScreenOrdersHistoryFilterBinding binding = getBinding();
        binding.filterTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14484getOrdersFilterTitleJxLJQgU(), new MfSParam[0]));
        LinkSimple linkSimple = binding.filterReset;
        linkSimple.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14482getOrdersFilterResetFilterButtonTitleJxLJQgU(), new MfSParam[0]));
        linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryFilterFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OrderHistoryFilterFragment.setUI$lambda$11$lambda$1$lambda$0(OrderHistoryFilterFragment.this, view);
            }
        });
        ButtonSimple buttonSimple = binding.dismissButton;
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14475getOrdersFilterDismissButtonTitleJxLJQgU(), new MfSParam[0]), false, 2, null);
        buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryFilterFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OrderHistoryFilterFragment.setUI$lambda$11$lambda$3$lambda$2(OrderHistoryFilterFragment.this, view);
            }
        });
        ButtonSimple buttonSimple2 = binding.applyButton;
        ButtonSimple.setText$default(buttonSimple2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14474getOrdersFilterApplyButtonTitleJxLJQgU(), new MfSParam[0]), false, 2, null);
        buttonSimple2.setStyle(ButtonSimple.Style.Primary.INSTANCE);
        buttonSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryFilterFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OrderHistoryFilterFragment.setUI$lambda$11$lambda$5$lambda$4(OrderHistoryFilterFragment.this, view);
            }
        });
        binding.filterOrderType.filterSectionTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14481getOrdersFilterOrderTypeTitleJxLJQgU(), new MfSParam[0]));
        Iterator<T> it = getViewModel().orderType().iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) pair.component1();
            final TradingSideEntity tradingSideEntity = (TradingSideEntity) pair.component2();
            Context context = binding.filterOrderType.filterSectionItems.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final SelectionDetailedView selectionDetailedView = new SelectionDetailedView(context, null, 0, 6, null);
            SelectionDetailedView.setText$default(selectionDetailedView, str, null, null, 6, null);
            selectionDetailedView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryFilterFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OrderHistoryFilterFragment.setUI$lambda$11$lambda$8$lambda$6(SelectionDetailedView.this, view);
                }
            });
            selectionDetailedView.setOnCheckedChangeListener(new SelectionBaseView.OnCheckedChangeListener() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryFilterFragment$setUI$1$4$2
                @Override // com.moneyfarm.ui.SelectionBaseView.OnCheckedChangeListener
                public void onCheckedChanged(boolean checked) {
                    OrderHistoryFilterFragment.this.getViewModel().setFilterOrderType(tradingSideEntity, checked);
                }
            });
            getViewModel().getOrderType();
            SelectionBaseView.showCheckbox$default(selectionDetailedView, getViewModel().hasFilterOrderTypeChecked(tradingSideEntity), false, 2, null);
            binding.filterOrderType.filterSectionItems.addView(selectionDetailedView);
        }
        binding.filterStatus.filterSectionTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14481getOrdersFilterOrderTypeTitleJxLJQgU(), new MfSParam[0]));
        for (final OrderHistoryStatus orderHistoryStatus : getViewModel().completeStatusList()) {
            Context context2 = binding.filterOrderType.filterSectionItems.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            final SelectionDetailedView selectionDetailedView2 = new SelectionDetailedView(context2, null, 0, 6, null);
            SelectionDetailedView.setText$default(selectionDetailedView2, orderHistoryStatus.getLabel(), null, null, 6, null);
            selectionDetailedView2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryFilterFragment$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OrderHistoryFilterFragment.setUI$lambda$11$lambda$10$lambda$9(SelectionDetailedView.this, view);
                }
            });
            selectionDetailedView2.setOnCheckedChangeListener(new SelectionBaseView.OnCheckedChangeListener() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryFilterFragment$setUI$1$5$2
                @Override // com.moneyfarm.ui.SelectionBaseView.OnCheckedChangeListener
                public void onCheckedChanged(boolean checked) {
                    OrderHistoryFilterFragment.this.getViewModel().setFilterCompleteStatus(orderHistoryStatus, checked);
                }
            });
            SelectionBaseView.showCheckbox$default(selectionDetailedView2, getViewModel().getOrderStatus().contains(orderHistoryStatus), false, 2, null);
            binding.filterStatus.filterSectionItems.addView(selectionDetailedView2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUI$lambda$11$lambda$1$lambda$0(OrderHistoryFilterFragment orderHistoryFilterFragment, View view) {
        orderHistoryFilterFragment.getViewModel().resetFilters();
        orderHistoryFilterFragment.goBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUI$lambda$11$lambda$3$lambda$2(OrderHistoryFilterFragment orderHistoryFilterFragment, View view) {
        orderHistoryFilterFragment.getViewModel().resetTempFilters();
        orderHistoryFilterFragment.goBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUI$lambda$11$lambda$5$lambda$4(OrderHistoryFilterFragment orderHistoryFilterFragment, View view) {
        orderHistoryFilterFragment.getViewModel().applyFilter();
        orderHistoryFilterFragment.goBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUI$lambda$11$lambda$8$lambda$6(SelectionDetailedView selectionDetailedView, View view) {
        SelectionBaseView.showCheckbox$default(selectionDetailedView, !selectionDetailedView.isChecked(), false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUI$lambda$11$lambda$10$lambda$9(SelectionDetailedView selectionDetailedView, View view) {
        SelectionBaseView.showCheckbox$default(selectionDetailedView, !selectionDetailedView.isChecked(), false, 2, null);
    }
}
