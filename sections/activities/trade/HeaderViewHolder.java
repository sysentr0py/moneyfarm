package com.moneyfarm.sections.activities.trade;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.UiComponentTradeDetailsHeaderBinding;
import com.moneyfarm.sections.activities.trade.models.TradeDetailsSection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeaderViewHolder.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/HeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/UiComponentTradeDetailsHeaderBinding;", "<init>", "(Lcom/moneyfarm/databinding/UiComponentTradeDetailsHeaderBinding;)V", "bind", "", "header", "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$Header;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class HeaderViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final UiComponentTradeDetailsHeaderBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderViewHolder(UiComponentTradeDetailsHeaderBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    public final void bind(TradeDetailsSection.Header header) {
        Intrinsics.checkNotNullParameter(header, "header");
        UiComponentTradeDetailsHeaderBinding uiComponentTradeDetailsHeaderBinding = this.binding;
        uiComponentTradeDetailsHeaderBinding.textViewPortfolioName.setText(header.getPortfolioName());
        uiComponentTradeDetailsHeaderBinding.textViewDate.setText(header.getDate());
        if (header instanceof TradeDetailsSection.Header.WithAmount) {
            TradeDetailsSection.Header.WithAmount withAmount = (TradeDetailsSection.Header.WithAmount) header;
            uiComponentTradeDetailsHeaderBinding.textViewPurchasedAmount.setText(withAmount.getAmount());
            uiComponentTradeDetailsHeaderBinding.textViewSoldAmount.setText((CharSequence) null);
            uiComponentTradeDetailsHeaderBinding.textViewPurchasedLabel.setText(withAmount.getLabel());
            uiComponentTradeDetailsHeaderBinding.textViewSoldLabel.setText((CharSequence) null);
            return;
        }
        if (!(header instanceof TradeDetailsSection.Header.WithBoughtAndSold)) {
            throw new NoWhenBranchMatchedException();
        }
        TradeDetailsSection.Header.WithBoughtAndSold withBoughtAndSold = (TradeDetailsSection.Header.WithBoughtAndSold) header;
        uiComponentTradeDetailsHeaderBinding.textViewPurchasedAmount.setText(withBoughtAndSold.getBoughtAmount());
        uiComponentTradeDetailsHeaderBinding.textViewSoldAmount.setText(withBoughtAndSold.getSoldAmount());
        uiComponentTradeDetailsHeaderBinding.textViewPurchasedLabel.setText(withBoughtAndSold.getBoughtLabel());
        uiComponentTradeDetailsHeaderBinding.textViewSoldLabel.setText(withBoughtAndSold.getSoldLabel());
    }
}
