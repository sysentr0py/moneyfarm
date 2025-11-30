package com.moneyfarm.sections.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.TradingFeesEntity;
import com.moneyfarm.domain.entities.trading.MarketFeeEntity;
import com.moneyfarm.domain.entities.trading.MarketFeesEntity;
import com.moneyfarm.domain.entities.trading.NextRecurringPurchaseEstimateEntity;
import com.moneyfarm.ds.composables.models.TradingBreakdownSliceTextStyle;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.instrument.extensions.MarketFeesUtilsKt;
import com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetState;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringOrderNextPurchaseEstimateViewModel.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0007\u001a\u0012\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007*\u00020\bH\u0007\u001a\f\u0010\t\u001a\u00020\u0004*\u00020\u0002H\u0007\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\nH\u0007¨\u0006\u000b"}, d2 = {"mapToUIState", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderNextPurchaseEstimateSheetState;", "Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity;", "toListEntry", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderNextPurchaseEstimateSheetState$BreakdownItem;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/TradingFeesEntity;", "toListEntries", "", "Lcom/moneyfarm/domain/entities/trading/MarketFeesEntity;", "toNextPurchaseTotalEntry", "Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity$VolatilityReserve;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringOrderNextPurchaseEstimateViewModelKt {
    public static final RecurringOrderNextPurchaseEstimateSheetState mapToUIState(NextRecurringPurchaseEstimateEntity nextRecurringPurchaseEstimateEntity) {
        RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem listEntry;
        RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem listEntry2;
        List<RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem> listEntries;
        Intrinsics.checkNotNullParameter(nextRecurringPurchaseEstimateEntity, "<this>");
        String formatInstrumentPrice$default = InstrumentUtils.formatInstrumentPrice$default(InstrumentUtils.INSTANCE, nextRecurringPurchaseEstimateEntity.getCurrentPrice(), nextRecurringPurchaseEstimateEntity.getAssetType(), null, 4, null);
        String formatNumber$default = MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, nextRecurringPurchaseEstimateEntity.getEstimatedQuantity(), 0, 0, 6, null);
        NextRecurringPurchaseEstimateEntity.VolatilityReserve estimatedVolatilityReserve = nextRecurringPurchaseEstimateEntity.getEstimatedVolatilityReserve();
        if (estimatedVolatilityReserve == null || estimatedVolatilityReserve.getAmount().signum() == 0) {
            estimatedVolatilityReserve = null;
        }
        List createListBuilder = CollectionsKt.createListBuilder();
        createListBuilder.add(new RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14035x7e147b9b(), new MfSParam[0]), formatInstrumentPrice$default, false, null, null, 28, null));
        createListBuilder.add(new RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14036x3ff9791e(), new MfSParam[0]), formatNumber$default, false, null, null, 28, null));
        createListBuilder.add(new RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14033xec8dff2b(), new MfSParam(MfSParam.Key.Quantity.INSTANCE, formatNumber$default), new MfSParam(MfSParam.Key.Price.INSTANCE, formatInstrumentPrice$default)), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, nextRecurringPurchaseEstimateEntity.getEstimatedAmount(), false, null, 6, null), false, null, null, 28, null));
        MarketFeesEntity marketFees = nextRecurringPurchaseEstimateEntity.getMarketFees();
        if (marketFees != null && (listEntries = toListEntries(marketFees)) != null) {
            createListBuilder.addAll(listEntries);
        }
        TradingFeesEntity tradingFees = nextRecurringPurchaseEstimateEntity.getTradingFees();
        if (tradingFees != null && (listEntry2 = toListEntry(tradingFees)) != null) {
            createListBuilder.add(listEntry2);
        }
        createListBuilder.add(toNextPurchaseTotalEntry(nextRecurringPurchaseEstimateEntity));
        if (estimatedVolatilityReserve != null && (listEntry = toListEntry(estimatedVolatilityReserve)) != null) {
            createListBuilder.add(listEntry);
        }
        return new RecurringOrderNextPurchaseEstimateSheetState(CollectionsKt.build(createListBuilder), estimatedVolatilityReserve);
    }

    public static final RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem toListEntry(TradingFeesEntity tradingFeesEntity) {
        Intrinsics.checkNotNullParameter(tradingFeesEntity, "<this>");
        return new RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15456getPortfolioAssetsInstrumentTradingReviewFeeJxLJQgU(), new MfSParam[0]), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, tradingFeesEntity.getAmount(), false, null, 6, null), false, null, null, 28, null);
    }

    public static final List<RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem> toListEntries(MarketFeesEntity marketFeesEntity) {
        Intrinsics.checkNotNullParameter(marketFeesEntity, "<this>");
        List createListBuilder = CollectionsKt.createListBuilder();
        for (MarketFeeEntity marketFeeEntity : CollectionsKt.sortedWith(marketFeesEntity.getItems(), new Comparator() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateViewModelKt$toListEntries$lambda$6$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(MarketFeesUtilsKt.order(((MarketFeeEntity) t).getType())), Integer.valueOf(MarketFeesUtilsKt.order(((MarketFeeEntity) t2).getType())));
            }
        })) {
            if (marketFeeEntity.getAmount() > 0.0d) {
                createListBuilder.add(new RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem(MfS.INSTANCE.m12700smithersCeaDx_A(MarketFeesUtilsKt.toTitle$default(marketFeeEntity.getType(), null, 1, null), new MfSParam(MfSParam.Key.Percentage.INSTANCE, MfStringUtils.INSTANCE.formatPercentage(Double.valueOf(marketFeeEntity.getAmount()), true))), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, marketFeeEntity.getAmount(), false, false, (String) null, false, 30, (Object) null), false, null, null, 28, null));
            }
        }
        return CollectionsKt.build(createListBuilder);
    }

    public static final RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem toNextPurchaseTotalEntry(NextRecurringPurchaseEstimateEntity nextRecurringPurchaseEstimateEntity) {
        TradingBreakdownSliceTextStyle.Color color;
        Intrinsics.checkNotNullParameter(nextRecurringPurchaseEstimateEntity, "<this>");
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14039getInstrumentOrderRecurringOrderNextEstimationModalTotalJxLJQgU(), new MfSParam[0]);
        String formatAmount$default = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, nextRecurringPurchaseEstimateEntity.getEstimatedTotal(), false, null, 6, null);
        TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle = new TradingBreakdownSliceTextStyle(true, null, 2, null);
        if (nextRecurringPurchaseEstimateEntity.getProblem() == null) {
            color = TradingBreakdownSliceTextStyle.Color.Regular;
        } else {
            color = TradingBreakdownSliceTextStyle.Color.Negative;
        }
        return new RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem(m12700smithersCeaDx_A, formatAmount$default, true, tradingBreakdownSliceTextStyle, new TradingBreakdownSliceTextStyle(true, color));
    }

    public static final RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem toListEntry(NextRecurringPurchaseEstimateEntity.VolatilityReserve volatilityReserve) {
        Intrinsics.checkNotNullParameter(volatilityReserve, "<this>");
        if (volatilityReserve.getAmount().signum() == 0) {
            volatilityReserve = null;
        }
        if (volatilityReserve != null) {
            return new RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14040x1dfb1778(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, volatilityReserve.getPercentage(), false, 2, null))), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, volatilityReserve.getAmount(), false, null, 6, null), true, null, null, 24, null);
        }
        return null;
    }
}
