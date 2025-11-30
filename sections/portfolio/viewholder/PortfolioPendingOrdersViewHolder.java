package com.moneyfarm.sections.portfolio.viewholder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import coil3.SingletonImageLoader;
import com.moneyfarm.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.order.InstrumentOrderActivity;
import com.moneyfarm.sections.instrument.order.model.OrderUIModel;
import com.moneyfarm.sections.instrument.order.model.OrderUIModelKt;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioPendingOrdersViewHolderModel;
import com.moneyfarm.ui.common.ViewHolderCellSelectionDetailedCardSliceWithLogo;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPendingOrdersViewHolder.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioPendingOrdersViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "pendingOrdersContainer", "Landroid/widget/LinearLayout;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/widget/LinearLayout;Landroid/view/ViewGroup;)V", "getParent", "()Landroid/view/ViewGroup;", "setItem", "", "item", "Lcom/moneyfarm/sections/portfolio/models/PortfolioPendingOrdersViewHolderModel;", "onErrorState", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioPendingOrdersViewHolder extends AbsPortfolioViewHolder {
    private final ViewGroup parent;
    private final LinearLayout pendingOrdersContainer;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ PortfolioPendingOrdersViewHolder(LinearLayout linearLayout, ViewGroup viewGroup, DefaultConstructorMarker defaultConstructorMarker) {
        this(linearLayout, viewGroup);
    }

    private PortfolioPendingOrdersViewHolder(LinearLayout linearLayout, ViewGroup viewGroup) {
        super(linearLayout, viewGroup);
        this.pendingOrdersContainer = linearLayout;
        this.parent = viewGroup;
    }

    public final ViewGroup getParent() {
        return this.parent;
    }

    /* compiled from: PortfolioPendingOrdersViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioPendingOrdersViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioPendingOrdersViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioPendingOrdersViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            LinearLayout linearLayout = new LinearLayout(parent.getContext());
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            return new PortfolioPendingOrdersViewHolder(linearLayout, parent, null);
        }
    }

    public final void setItem(PortfolioPendingOrdersViewHolderModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.setItem((AbsPortfolioViewHolderModel) item);
        this.pendingOrdersContainer.removeAllViews();
        if (item.getPendingOrders().isEmpty()) {
            CardView cardView = new CardView(this.pendingOrdersContainer.getContext());
            cardView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            cardView.setCardElevation(0.0f);
            CardView cardView2 = cardView;
            this.pendingOrdersContainer.addView(cardView2);
            TextView textView = new TextView(cardView.getContext());
            textView.setId(R.id.pending_orders_placeholder);
            textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            textView.setGravity(17);
            textView.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15749getPortfolioPendingOrdersPlaceholderJxLJQgU(), new MfSParam[0]));
            DSExtensionsKt.setTextStyle(textView, Integer.valueOf(com.moneyfarm.designSystem.R.style.Body2));
            TextView textView2 = textView;
            isNotAttached.setupPadding$default(textView2, null, Integer.valueOf(R.dimen.CommonMargin24), null, Integer.valueOf(R.dimen.CommonMargin24), 5, null);
            cardView.addView(textView2);
            isNotAttached.setupMargins$default(cardView2, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), null, 10, null);
            DSExtensionsKt.setCardBackgroundColorRes(cardView, com.moneyfarm.designSystem.R.color.SpaceSurfaceRegular);
            cardView.setBackgroundResource(R.drawable.card_slice_single);
            cardView.setForeground(ContextCompat.getDrawable(cardView.getContext(), R.drawable.card_slice_single_foreground));
            return;
        }
        int i = 0;
        for (Object obj : item.getPendingOrders()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final OrderUIModel orderUIModel = (OrderUIModel) obj;
            LinearLayout linearLayout = this.pendingOrdersContainer;
            ViewHolderCellSelectionDetailedCardSliceWithLogo viewHolderCellSelectionDetailedCardSliceWithLogo = new ViewHolderCellSelectionDetailedCardSliceWithLogo(this.parent);
            ViewHolderCellSelectionDetailedCardSliceWithLogo.EntryWithValueAndFooterValue entryWithValueAndFooterValue = new ViewHolderCellSelectionDetailedCardSliceWithLogo.EntryWithValueAndFooterValue(orderUIModel.getNameStock(), OrderUIModelKt.orderSubTitle(orderUIModel), 0, null, orderUIModel.getIconUrl(), orderUIModel.getIconPlaceholderRes(), false, orderUIModel.orderCostAmountFormatted(true), null, Integer.valueOf(OrderUIModelKt.pendingOrderValueLabelColor(orderUIModel.getSide())), null, null, null, null, null, null, i == 0 ? Integer.valueOf(R.dimen.CommonMargin16) : null, i == CollectionsKt.getLastIndex(item.getPendingOrders()) ? Integer.valueOf(R.dimen.CommonMargin16) : null, 1, null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioPendingOrdersViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioPendingOrdersViewHolder.setItem$lambda$2$lambda$1$lambda$0(PortfolioPendingOrdersViewHolder.this, orderUIModel, view);
                }
            }, 556360, null);
            boolean z = i == 0;
            boolean z2 = i == CollectionsKt.getLastIndex(item.getPendingOrders());
            Context context = this.parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ViewHolderCellSelectionDetailedCardSliceWithLogo.setItemWithLogo$default(viewHolderCellSelectionDetailedCardSliceWithLogo, entryWithValueAndFooterValue, z, z2, false, false, true, true, SingletonImageLoader.get(context), 16, null);
            linearLayout.addView(viewHolderCellSelectionDetailedCardSliceWithLogo.itemView);
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$2$lambda$1$lambda$0(PortfolioPendingOrdersViewHolder portfolioPendingOrdersViewHolder, OrderUIModel orderUIModel, View view) {
        InstrumentOrderActivity.INSTANCE.launch(portfolioPendingOrdersViewHolder.parent.getContext(), orderUIModel.getId());
    }

    @Override // com.moneyfarm.sections.portfolio.viewholder.AbsPortfolioViewHolder
    public void onErrorState() {
        this.itemView.setVisibility(8);
        this.itemView.setLayoutParams(new RecyclerView.LayoutParams(0, 0));
    }
}
