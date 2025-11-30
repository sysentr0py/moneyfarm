package com.moneyfarm.domain.interactor.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesEntity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CalculateEstimatedQuantityUseCase.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0086\u0002¨\u0006\r"}, d2 = {"Lcom/moneyfarm/domain/interactor/trading/CalculateEstimatedQuantityUseCase;", "", "<init>", "()V", "invoke", "Ljava/math/BigDecimal;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "price", "decimals", "", "volatilityReserve", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule$VolatilityReserve;", "fxRate", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CalculateEstimatedQuantityUseCase {
    public final BigDecimal invoke(BigDecimal amount, BigDecimal price, int decimals, InstrumentTradingRulesEntity.AmountRule.VolatilityReserve volatilityReserve, BigDecimal fxRate) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(price, "price");
        if (price.signum() == 0) {
            BigDecimal bigDecimal = BigDecimal.ZERO;
            Intrinsics.checkNotNull(bigDecimal);
            return bigDecimal;
        }
        if (fxRate == null) {
            fxRate = BigDecimal.ONE;
        }
        Intrinsics.checkNotNull(fxRate);
        BigDecimal multiply = price.multiply(fxRate);
        Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
        if (volatilityReserve != null) {
            BigDecimal ONE = BigDecimal.ONE;
            Intrinsics.checkNotNullExpressionValue(ONE, "ONE");
            BigDecimal add = ONE.add(volatilityReserve.getAdjustmentPercentage());
            Intrinsics.checkNotNullExpressionValue(add, "add(...)");
            BigDecimal multiply2 = multiply.multiply(add);
            Intrinsics.checkNotNullExpressionValue(multiply2, "multiply(...)");
            if (multiply2 != null) {
                multiply = multiply2;
            }
        }
        BigDecimal divide = amount.divide(multiply, decimals, RoundingMode.FLOOR);
        Intrinsics.checkNotNull(divide);
        return divide;
    }
}
