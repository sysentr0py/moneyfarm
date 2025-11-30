package com.moneyfarm.sections.portfolio.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioRecurringOrdersViewHolderModel.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioRecurringOrdersViewHolderModel;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "orders", "", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "onFooterAction", "Lkotlin/Function0;", "", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "getOrders", "()Ljava/util/List;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioRecurringOrdersViewHolderModel extends AbsPortfolioViewHolderModel {
    public static final int $stable = 8;
    private final List<TradingRecurringOrderEntity> orders;

    public /* synthetic */ PortfolioRecurringOrdersViewHolderModel(ViewHolderState viewHolderState, List list, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? new Function0() { // from class: com.moneyfarm.sections.portfolio.models.PortfolioRecurringOrdersViewHolderModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function0);
    }

    public final List<TradingRecurringOrderEntity> getOrders() {
        return this.orders;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioRecurringOrdersViewHolderModel(ViewHolderState state, List<TradingRecurringOrderEntity> orders, final Function0<Unit> onFooterAction) {
        super(state, AbsPortfolioViewHolderModel.Weight.RecurringOrders, "portfolio-recurring-orders", PortfolioDetailCardType.RecurringOrders, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15975getPortfolioRecurringPlanTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15974getPortfolioRecurringPlanLinkJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.models.PortfolioRecurringOrdersViewHolderModel$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0.this.invoke();
            }
        });
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(orders, "orders");
        Intrinsics.checkNotNullParameter(onFooterAction, "onFooterAction");
        this.orders = orders;
    }
}
