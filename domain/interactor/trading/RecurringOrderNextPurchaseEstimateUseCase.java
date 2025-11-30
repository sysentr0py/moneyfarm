package com.moneyfarm.domain.interactor.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.TradingFeesEntity;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesEntity;
import com.moneyfarm.domain.entities.trading.MarketFeesEntity;
import com.moneyfarm.domain.entities.trading.NextRecurringPurchaseEstimateEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringOrderNextPurchaseEstimateUseCase.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JE\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/domain/interactor/trading/RecurringOrderNextPurchaseEstimateUseCase;", "", "calculateEstimatedQuantityUseCase", "Lcom/moneyfarm/domain/interactor/trading/CalculateEstimatedQuantityUseCase;", "<init>", "(Lcom/moneyfarm/domain/interactor/trading/CalculateEstimatedQuantityUseCase;)V", "invoke", "Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity;", "order", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "marketFees", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/trading/MarketFeesEntity;", "tradingFees", "Lcom/moneyfarm/domain/entities/portfolioInstrument/TradingFeesEntity;", "amountRule", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule;", "Companion", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class RecurringOrderNextPurchaseEstimateUseCase {
    public static final String AMOUNT_VALUE_NOT_POSITIVE_ERROR_KEY = "https://api.moneyfarm.com/errors/amount-value-not-positive";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final CalculateEstimatedQuantityUseCase calculateEstimatedQuantityUseCase;

    public RecurringOrderNextPurchaseEstimateUseCase(CalculateEstimatedQuantityUseCase calculateEstimatedQuantityUseCase) {
        Intrinsics.checkNotNullParameter(calculateEstimatedQuantityUseCase, "calculateEstimatedQuantityUseCase");
        this.calculateEstimatedQuantityUseCase = calculateEstimatedQuantityUseCase;
    }

    public final NextRecurringPurchaseEstimateEntity invoke(TradingRecurringOrderEntity order, Either<? extends MfErrorEntity, MarketFeesEntity> marketFees, Either<? extends MfErrorEntity, TradingFeesEntity> tradingFees, InstrumentTradingRulesEntity.AmountRule amountRule) {
        boolean hasInsufficientRecurringAmountError;
        BigDecimal invoke;
        Integer fractionalPrecision;
        InstrumentTradingRulesEntity.AmountRule.VolatilityReserve volatilityReserve;
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(marketFees, "marketFees");
        Intrinsics.checkNotNullParameter(tradingFees, "tradingFees");
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(order.getInstrument().getPrice().getCurrent()));
        if (marketFees instanceof Either.Right) {
            hasInsufficientRecurringAmountError = false;
        } else if (marketFees instanceof Either.Left) {
            hasInsufficientRecurringAmountError = INSTANCE.getHasInsufficientRecurringAmountError((MfErrorEntity) ((Either.Left) marketFees).getValue());
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (hasInsufficientRecurringAmountError) {
            invoke = BigDecimal.ZERO;
        } else {
            CalculateEstimatedQuantityUseCase calculateEstimatedQuantityUseCase = this.calculateEstimatedQuantityUseCase;
            int i = 0;
            BigDecimal bigDecimal2 = new BigDecimal(String.valueOf(order.getAmount().getValue()));
            if (amountRule != null && (fractionalPrecision = amountRule.getFractionalPrecision()) != null) {
                i = fractionalPrecision.intValue();
            }
            invoke = calculateEstimatedQuantityUseCase.invoke(bigDecimal2, bigDecimal, i, amountRule != null ? amountRule.getVolatilityReserve() : null, null);
        }
        BigDecimal bigDecimal3 = invoke;
        AssetTypeEntity assetType = order.getInstrument().getAssetType();
        Intrinsics.checkNotNull(bigDecimal3);
        return new NextRecurringPurchaseEstimateEntity(assetType, bigDecimal, bigDecimal3, marketFees.getOrNull(), tradingFees.getOrNull(), (amountRule == null || (volatilityReserve = amountRule.getVolatilityReserve()) == null) ? null : volatilityReserve.getAdjustmentPercentage(), hasInsufficientRecurringAmountError ? NextRecurringPurchaseEstimateEntity.Problem.InsufficientAmount : null);
    }

    /* compiled from: RecurringOrderNextPurchaseEstimateUseCase.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0015\u0010\u0006\u001a\u00020\u0007*\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/interactor/trading/RecurringOrderNextPurchaseEstimateUseCase$Companion;", "", "<init>", "()V", "AMOUNT_VALUE_NOT_POSITIVE_ERROR_KEY", "", "hasInsufficientRecurringAmountError", "", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "getHasInsufficientRecurringAmountError", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;)Z", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean getHasInsufficientRecurringAmountError(MfErrorEntity mfErrorEntity) {
            Intrinsics.checkNotNullParameter(mfErrorEntity, "<this>");
            return (mfErrorEntity instanceof MfErrorEntity.BadRequest) && Intrinsics.areEqual(((MfErrorEntity.BadRequest) mfErrorEntity).getErrorKey(), RecurringOrderNextPurchaseEstimateUseCase.AMOUNT_VALUE_NOT_POSITIVE_ERROR_KEY);
        }
    }
}
