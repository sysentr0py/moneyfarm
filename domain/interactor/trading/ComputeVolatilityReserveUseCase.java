package com.moneyfarm.domain.interactor.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.EitherKt;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.trading.TradingTypeEntity;
import com.moneyfarm.domain.interactor.UseCase;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ComputeVolatilityReserveUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/interactor/trading/ComputeVolatilityReserveUseCase;", "Lcom/moneyfarm/domain/interactor/UseCase;", "Lcom/moneyfarm/domain/interactor/trading/RequestVolatilityReserve;", "Ljava/math/BigDecimal;", "<init>", "()V", "execute", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "input", "(Lcom/moneyfarm/domain/interactor/trading/RequestVolatilityReserve;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComputeVolatilityReserveUseCase implements UseCase<RequestVolatilityReserve, BigDecimal> {

    /* compiled from: ComputeVolatilityReserveUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TradingTypeEntity.values().length];
            try {
                iArr[TradingTypeEntity.Market.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TradingTypeEntity.Limit.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0031, code lost:
    
        if (r0 == null) goto L9;
     */
    @Override // com.moneyfarm.domain.interactor.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute(RequestVolatilityReserve requestVolatilityReserve, Continuation<? super Either<? extends MfErrorEntity, ? extends BigDecimal>> continuation) {
        BigDecimal multiply;
        BigDecimal volatility = requestVolatilityReserve.getVolatility();
        if (volatility == null) {
            volatility = BigDecimal.ONE;
        }
        BigDecimal fxRate = requestVolatilityReserve.getFxRate();
        if (fxRate != null) {
            BigDecimal multiply2 = requestVolatilityReserve.getPrice().multiply(fxRate);
            Intrinsics.checkNotNullExpressionValue(multiply2, "multiply(...)");
            Intrinsics.checkNotNull(volatility);
            BigDecimal multiply3 = multiply2.multiply(volatility);
            Intrinsics.checkNotNullExpressionValue(multiply3, "multiply(...)");
            multiply = multiply3.multiply(requestVolatilityReserve.getQuantity());
            Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
        }
        int i = WhenMappings.$EnumSwitchMapping$0[requestVolatilityReserve.getTradingType().ordinal()];
        if (i == 1) {
            BigDecimal price = requestVolatilityReserve.getPrice();
            Intrinsics.checkNotNull(volatility);
            BigDecimal multiply4 = price.multiply(volatility);
            Intrinsics.checkNotNullExpressionValue(multiply4, "multiply(...)");
            multiply = multiply4.multiply(requestVolatilityReserve.getQuantity());
            Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            multiply = null;
        }
        return EitherKt.right(multiply);
    }
}
