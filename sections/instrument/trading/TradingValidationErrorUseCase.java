package com.moneyfarm.sections.instrument.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.repository.InstrumentTradingRulesRepository;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel;
import com.moneyfarm.sections.instrument.trading.model.InstrumentAlertErrorTypeUI;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel;
import com.moneyfarm.sections.instrument.trading.model.TradingInstrumentBaseConfig;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingValidationErrorUseCase.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J\u0018\u0010\u0014\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0015H\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/TradingValidationErrorUseCase;", "", "<init>", "()V", "invoke", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "type", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "details", "Lcom/moneyfarm/sections/instrument/trading/model/TradingInstrumentBaseConfig;", "tradingRules", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$Rules;", "valueOrder", "Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel;", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "isBelowMinimumPurchasableQuantityOrBond", "", "estimate", "isBelowMinimumPurchasableAmount", "Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel$ByAmount;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TradingValidationErrorUseCase {
    public static final int $stable = 0;

    /* compiled from: TradingValidationErrorUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AssetTypeEntity.values().length];
            try {
                iArr[AssetTypeEntity.BOND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InstrumentTradingFlowTypeUI.values().length];
            try {
                iArr2[InstrumentTradingFlowTypeUI.Buy.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[InstrumentTradingFlowTypeUI.Sell.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public final InstrumentAlertErrorTypeUI invoke(InstrumentTradingFlowTypeUI type, TradingInstrumentBaseConfig details, LiveDataResult<InstrumentTradingRulesRepository.Rules> tradingRules, TradingEstimateUIModel valueOrder, TradingOrderTypeConfigUIState.Type orderType) {
        BigDecimal bigDecimal;
        InstrumentAlertErrorTypeUI.QuantityLessThanMinimum quantityLessThanMinimum;
        DetailedInstrumentEntity.Detail details2;
        Double d;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        if (valueOrder == null) {
            return null;
        }
        LiveDataResult.Success success = tradingRules instanceof LiveDataResult.Success ? (LiveDataResult.Success) tradingRules : null;
        InstrumentTradingRulesRepository.Rules rules = success != null ? (InstrumentTradingRulesRepository.Rules) success.getData() : null;
        if (rules instanceof InstrumentTradingRulesRepository.Rules.Detailed) {
            InstrumentTradingRulesRepository.Rules.Detailed detailed = (InstrumentTradingRulesRepository.Rules.Detailed) rules;
            bigDecimal = detailed.m11253unboximpl().getAmountRule().getAvailableCashToInvest();
            if (bigDecimal == null) {
                bigDecimal = detailed.m11253unboximpl().getTradableCash();
            }
        } else if (rules instanceof InstrumentTradingRulesRepository.Rules.Simple) {
            bigDecimal = ((InstrumentTradingRulesRepository.Rules.Simple) rules).m11260unboximpl();
        } else {
            if (rules != null) {
                throw new NoWhenBranchMatchedException();
            }
            bigDecimal = BigDecimal.ZERO;
        }
        int i = WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            BigDecimal subtract = new BigDecimal(details.getInstrument().getTradableQuantity().toString()).subtract(valueOrder.getQuantity());
            Intrinsics.checkNotNullExpressionValue(subtract, "subtract(...)");
            quantityLessThanMinimum = subtract.compareTo(BigDecimal.ZERO) < 0 ? InstrumentAlertErrorTypeUI.NoAvailable.INSTANCE : null;
        } else if ((valueOrder instanceof TradingEstimateUIModel.Bond) || (valueOrder instanceof TradingEstimateUIModel.ByQuantity)) {
            if (!InstrumentTradingViewModel.INSTANCE.getSkipCashAvailability(orderType)) {
                BigDecimal estimatePortfolioTotal = valueOrder.estimatePortfolioTotal();
                if (estimatePortfolioTotal == null) {
                    estimatePortfolioTotal = valueOrder.getEstimatedTotal();
                }
                if (estimatePortfolioTotal.compareTo(bigDecimal) > 0) {
                    quantityLessThanMinimum = InstrumentAlertErrorTypeUI.NoFunds.INSTANCE;
                }
            }
            if (isBelowMinimumPurchasableQuantityOrBond(details, valueOrder)) {
                if (WhenMappings.$EnumSwitchMapping$0[details.getInstrument().getAssetType().ordinal()] == 1) {
                    quantityLessThanMinimum = InstrumentAlertErrorTypeUI.BondBelowMinimumAmount.INSTANCE;
                } else {
                    quantityLessThanMinimum = InstrumentAlertErrorTypeUI.QuantityLessThanMinimum.INSTANCE;
                }
            }
            quantityLessThanMinimum = null;
        } else {
            if (!(valueOrder instanceof TradingEstimateUIModel.ByAmount)) {
                throw new NoWhenBranchMatchedException();
            }
            if (details.getInstrument().getFractionalQuantityPrecision() == 0) {
                TradingEstimateUIModel.ByAmount byAmount = (TradingEstimateUIModel.ByAmount) valueOrder;
                if (byAmount.getMaxAmount().compareTo(BigDecimal.ZERO) > 0 && byAmount.getQuantity().compareTo(BigDecimal.ONE) < 0) {
                    quantityLessThanMinimum = orderType instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder ? InstrumentAlertErrorTypeUI.RecurringAmountInsufficient.INSTANCE : InstrumentAlertErrorTypeUI.AmountUnderValue.INSTANCE;
                }
            }
            if (InstrumentTradingViewModel.INSTANCE.getSkipCashAvailability(orderType) || ((TradingEstimateUIModel.ByAmount) valueOrder).getMaxAmount().compareTo(bigDecimal) <= 0) {
                if (isBelowMinimumPurchasableAmount(details, (TradingEstimateUIModel.ByAmount) valueOrder)) {
                    quantityLessThanMinimum = InstrumentAlertErrorTypeUI.QuantityLessThanMinimum.INSTANCE;
                }
                quantityLessThanMinimum = null;
            } else {
                quantityLessThanMinimum = InstrumentAlertErrorTypeUI.NoFunds.INSTANCE;
            }
        }
        if (quantityLessThanMinimum != null) {
            return quantityLessThanMinimum;
        }
        if (details.getInstrument().getAssetType() == AssetTypeEntity.BOND && valueOrder.getQuantity().compareTo(BigDecimal.ZERO) > 0) {
            DetailedInstrumentEntity detailedInstrumentEntity = details.getDetailedInstrumentEntity();
            BigDecimal bigDecimal2 = (detailedInstrumentEntity == null || (details2 = detailedInstrumentEntity.getDetails()) == null || (d = (Double) details2.asBondDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.trading.TradingValidationErrorUseCase$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    double invoke$lambda$0;
                    invoke$lambda$0 = TradingValidationErrorUseCase.invoke$lambda$0((DetailedInstrumentEntity.Detail.Bond) obj);
                    return Double.valueOf(invoke$lambda$0);
                }
            })) == null) ? BigDecimal.ZERO : new BigDecimal(String.valueOf(d.doubleValue()));
            BigDecimal quantity = valueOrder.getQuantity();
            Intrinsics.checkNotNull(bigDecimal2);
            BigDecimal remainder = quantity.remainder(bigDecimal2);
            Intrinsics.checkNotNullExpressionValue(remainder, "remainder(...)");
            InstrumentAlertErrorTypeUI.NoMultiplesAmount noMultiplesAmount = remainder.signum() != 0 ? new InstrumentAlertErrorTypeUI.NoMultiplesAmount(bigDecimal2) : null;
            if (noMultiplesAmount != null) {
                return noMultiplesAmount;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double invoke$lambda$0(DetailedInstrumentEntity.Detail.Bond it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getNominalAmount();
    }

    private final boolean isBelowMinimumPurchasableQuantityOrBond(TradingInstrumentBaseConfig details, TradingEstimateUIModel estimate) {
        if (estimate.getQuantity().signum() == 0) {
            return false;
        }
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(details.getInstrument().getMinimumInvestment()));
        if (bigDecimal.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        if (WhenMappings.$EnumSwitchMapping$0[details.getInstrument().getAssetType().ordinal()] != 2) {
            return estimate.getQuantity().compareTo(bigDecimal) < 0;
        }
        BigDecimal estimatePortfolioTotal = estimate.estimatePortfolioTotal();
        if (estimatePortfolioTotal == null) {
            estimatePortfolioTotal = estimate.getEstimatedTotal();
        }
        return estimatePortfolioTotal.compareTo(bigDecimal) < 0;
    }

    private final boolean isBelowMinimumPurchasableAmount(TradingInstrumentBaseConfig details, TradingEstimateUIModel.ByAmount estimate) {
        if (estimate.getMaxAmount().signum() == 0) {
            return false;
        }
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(details.getInstrument().getMinimumInvestment()));
        if (bigDecimal.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        return WhenMappings.$EnumSwitchMapping$0[details.getInstrument().getAssetType().ordinal()] == 2 ? estimate.getMaxAmount().compareTo(bigDecimal) < 0 : estimate.getQuantity().compareTo(bigDecimal) < 0;
    }
}
