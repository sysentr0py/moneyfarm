package com.moneyfarm.sections.portfolio.viewholder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import coil3.SingletonImageLoader;
import com.moneyfarm.R;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.instrument.trading.InstrumentUtilsKt;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioRecurringOrdersViewHolderModel;
import com.moneyfarm.ui.common.ViewHolderCellSelectionDetailedCardSliceWithLogo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioRecurringOrdersViewHolder.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0007H\u0016R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioRecurringOrdersViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "parent", "Landroid/view/ViewGroup;", "onOrderClick", "Lkotlin/Function1;", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "", "onCreateFirstOrderClick", "Lkotlin/Function0;", "<init>", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "getOnOrderClick", "()Lkotlin/jvm/functions/Function1;", "getOnCreateFirstOrderClick", "()Lkotlin/jvm/functions/Function0;", "setItem", "item", "Lcom/moneyfarm/sections/portfolio/models/PortfolioRecurringOrdersViewHolderModel;", "onErrorState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioRecurringOrdersViewHolder extends AbsPortfolioViewHolder {
    public static final int $stable = 8;
    private final Function0<Unit> onCreateFirstOrderClick;
    private final Function1<TradingRecurringOrderEntity, Unit> onOrderClick;

    public final Function0<Unit> getOnCreateFirstOrderClick() {
        return this.onCreateFirstOrderClick;
    }

    public final Function1<TradingRecurringOrderEntity, Unit> getOnOrderClick() {
        return this.onOrderClick;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PortfolioRecurringOrdersViewHolder(ViewGroup parent, Function1<? super TradingRecurringOrderEntity, Unit> onOrderClick, Function0<Unit> onCreateFirstOrderClick) {
        super(r0, parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(onOrderClick, "onOrderClick");
        Intrinsics.checkNotNullParameter(onCreateFirstOrderClick, "onCreateFirstOrderClick");
        LinearLayout linearLayout = new LinearLayout(parent.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        this.onOrderClick = onOrderClick;
        this.onCreateFirstOrderClick = onCreateFirstOrderClick;
    }

    public final void setItem(PortfolioRecurringOrdersViewHolderModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        View content = getContent();
        Intrinsics.checkNotNull(content, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) content;
        super.setItem((AbsPortfolioViewHolderModel) item);
        linearLayout.removeAllViews();
        boolean z = false;
        if (item.getOrders().isEmpty()) {
            linearLayout.addView(PortfolioViewHolderUtils.INSTANCE.createPlaceholderView(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15972getPortfolioRecurringPlanItemEmptyTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15971getPortfolioRecurringPlanItemEmptySubtitleJxLJQgU(), new MfSParam[0]), linearLayout, new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringOrdersViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioRecurringOrdersViewHolder.setItem$lambda$1(PortfolioRecurringOrdersViewHolder.this, view);
                }
            }));
            return;
        }
        int i = 0;
        for (Object obj : item.getOrders()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final TradingRecurringOrderEntity tradingRecurringOrderEntity = (TradingRecurringOrderEntity) obj;
            ViewHolderCellSelectionDetailedCardSliceWithLogo viewHolderCellSelectionDetailedCardSliceWithLogo = new ViewHolderCellSelectionDetailedCardSliceWithLogo(linearLayout);
            String name = tradingRecurringOrderEntity.getInstrument().getName();
            MfS.Companion companion = MfS.INSTANCE;
            String m15973getPortfolioRecurringPlanItemSubtitleJxLJQgU = MfSSmithersKey.INSTANCE.m15973getPortfolioRecurringPlanItemSubtitleJxLJQgU();
            MfSParam[] mfSParamArr = new MfSParam[1];
            boolean z2 = z;
            mfSParamArr[z2 ? 1 : 0] = new MfSParam(MfSParam.Key.Value.INSTANCE, InstrumentUtils.formatInstrumentPrice$default(InstrumentUtils.INSTANCE, Double.valueOf(tradingRecurringOrderEntity.getInstrument().getPrice().getCurrent()), tradingRecurringOrderEntity.getInstrument().getAssetType(), null, 4, null));
            ViewHolderCellSelectionDetailedCardSliceWithLogo.EntryWithValueAndFooterValue entryWithValueAndFooterValue = new ViewHolderCellSelectionDetailedCardSliceWithLogo.EntryWithValueAndFooterValue(name, companion.m12700smithersCeaDx_A(m15973getPortfolioRecurringPlanItemSubtitleJxLJQgU, mfSParamArr), 0, null, tradingRecurringOrderEntity.getInstrument().getLogo(), InstrumentUtilsKt.getInstrumentLogoPlaceholderRes(tradingRecurringOrderEntity.getInstrument().getAssetType()), false, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, tradingRecurringOrderEntity.getTotalCost(), false, false, (String) null, false, 30, (Object) null), null, null, null, null, null, null, null, null, i == 0 ? Integer.valueOf(R.dimen.CommonMargin16) : null, i == CollectionsKt.getLastIndex(item.getOrders()) ? Integer.valueOf(R.dimen.CommonMargin16) : null, 1, null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringOrdersViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioRecurringOrdersViewHolder.setItem$lambda$4$lambda$3$lambda$2(PortfolioRecurringOrdersViewHolder.this, tradingRecurringOrderEntity, view);
                }
            }, 1638216, null);
            boolean z3 = i == 0 ? true : z2 ? 1 : 0;
            boolean z4 = i == CollectionsKt.getLastIndex(item.getOrders()) ? true : z2 ? 1 : 0;
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ViewHolderCellSelectionDetailedCardSliceWithLogo.setItemWithLogo$default(viewHolderCellSelectionDetailedCardSliceWithLogo, entryWithValueAndFooterValue, z3, z4, false, false, true, true, SingletonImageLoader.get(context), 16, null);
            linearLayout.addView(viewHolderCellSelectionDetailedCardSliceWithLogo.itemView);
            i = i2;
            z = z2 ? 1 : 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$1(PortfolioRecurringOrdersViewHolder portfolioRecurringOrdersViewHolder, View view) {
        portfolioRecurringOrdersViewHolder.onCreateFirstOrderClick.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$4$lambda$3$lambda$2(PortfolioRecurringOrdersViewHolder portfolioRecurringOrdersViewHolder, TradingRecurringOrderEntity tradingRecurringOrderEntity, View view) {
        portfolioRecurringOrdersViewHolder.onOrderClick.invoke(tradingRecurringOrderEntity);
    }

    @Override // com.moneyfarm.sections.portfolio.viewholder.AbsPortfolioViewHolder
    public void onErrorState() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        itemView.setVisibility(8);
    }
}
