package com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import arrow.core.Either;
import arrow.core.EitherKt;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentTickSize;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel;
import defpackage.isNotAttached;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: InstrumentDetailLimitOrderViewModel.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007J\u001c\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J#\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0000¢\u0006\u0002\b J\b\u0010!\u001a\u00020\"H\u0002J\f\u0010#\u001a\u00020\u0007*\u00020\u0007H\u0002J#\u0010$\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u00072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0000¢\u0006\u0002\b%J\u001d\u0010&\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u0007H\u0000¢\u0006\u0002\b(J\u0012\u0010)\u001a\u0004\u0018\u00010\u001a2\u0006\u0010*\u001a\u00020+H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/limitOrder/InstrumentDetailLimitOrderViewModel;", "Landroidx/lifecycle/ViewModel;", "args", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/limitOrder/InstrumentDetailLimitOrderFragmentArgs;", "<init>", "(Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/limitOrder/InstrumentDetailLimitOrderFragmentArgs;)V", InstrumentTradingActivity.INITIAL_LIMIT_PRICE, "Ljava/math/BigDecimal;", "getInitialLimitPrice", "()Ljava/math/BigDecimal;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/limitOrder/InstrumentDetailLimitOrderUi;", "get_state", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "_state$delegate", "Lkotlin/Lazy;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "setLimitPrice", "", "price", "validate", "Larrow/core/Either;", "", "getApplicableTickSize", "limitPrice", "tickSizeList", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentTickSize;", "getApplicableTickSize$app_playStoreRelease", "isBond", "", "adjustFromUIScale", "isLimitPriceValid", "isLimitPriceValid$app_playStoreRelease", "getLimitPriceDifferenceLabel", "latestPrice", "getLimitPriceDifferenceLabel$app_playStoreRelease", "getCurrencySymbol", InstrumentTradingActivity.PARAM_STOCK_DETAIL, "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailLimitOrderViewModel extends ViewModel {
    public static final int $stable = 8;

    /* renamed from: _state$delegate, reason: from kotlin metadata */
    private final Lazy _state;
    private final InstrumentDetailLimitOrderFragmentArgs args;
    private final StateFlow<InstrumentDetailLimitOrderUi> state;

    public InstrumentDetailLimitOrderViewModel(InstrumentDetailLimitOrderFragmentArgs args) {
        Intrinsics.checkNotNullParameter(args, "args");
        this.args = args;
        this._state = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                MutableStateFlow _state_delegate$lambda$0;
                _state_delegate$lambda$0 = InstrumentDetailLimitOrderViewModel._state_delegate$lambda$0(InstrumentDetailLimitOrderViewModel.this);
                return _state_delegate$lambda$0;
            }
        });
        this.state = FlowKt.asStateFlow(get_state());
    }

    private final BigDecimal getInitialLimitPrice() {
        BigDecimal initialLimitPrice = this.args.getInitialLimitPrice();
        if (initialLimitPrice != null) {
            return initialLimitPrice;
        }
        BigDecimal ZERO = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        return ZERO;
    }

    private final MutableStateFlow<InstrumentDetailLimitOrderUi> get_state() {
        return (MutableStateFlow) this._state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableStateFlow _state_delegate$lambda$0(InstrumentDetailLimitOrderViewModel instrumentDetailLimitOrderViewModel) {
        boolean isBond = instrumentDetailLimitOrderViewModel.isBond();
        BigDecimal initialLimitPrice = instrumentDetailLimitOrderViewModel.getInitialLimitPrice();
        String limitOrderLabel = instrumentDetailLimitOrderViewModel.args.getType().getLimitOrderLabel();
        String latestPriceFormatted = instrumentDetailLimitOrderViewModel.args.getStockDetail().getLatestPriceFormatted();
        String orNull = instrumentDetailLimitOrderViewModel.validate(instrumentDetailLimitOrderViewModel.getInitialLimitPrice()).getOrNull();
        String leftOrNull = instrumentDetailLimitOrderViewModel.validate(instrumentDetailLimitOrderViewModel.getInitialLimitPrice()).leftOrNull();
        BigDecimal initialLimitPrice2 = instrumentDetailLimitOrderViewModel.getInitialLimitPrice();
        StockDetailUIModel stockDetail = instrumentDetailLimitOrderViewModel.args.getStockDetail();
        Intrinsics.checkNotNullExpressionValue(stockDetail, "getStockDetail(...)");
        return StateFlowKt.MutableStateFlow(new InstrumentDetailLimitOrderUi(isBond, initialLimitPrice, limitOrderLabel, latestPriceFormatted, orNull, initialLimitPrice2, leftOrNull, instrumentDetailLimitOrderViewModel.getCurrencySymbol(stockDetail)));
    }

    public final StateFlow<InstrumentDetailLimitOrderUi> getState() {
        return this.state;
    }

    public final void setLimitPrice(BigDecimal price) {
        InstrumentDetailLimitOrderUi value;
        Intrinsics.checkNotNullParameter(price, "price");
        BigDecimal adjustFromUIScale = adjustFromUIScale(price);
        Either<String, String> validate = validate(adjustFromUIScale);
        MutableStateFlow<InstrumentDetailLimitOrderUi> mutableStateFlow = get_state();
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, InstrumentDetailLimitOrderUi.copy$default(value, isBond(), getInitialLimitPrice(), this.args.getType().getLimitOrderLabel(), this.args.getStockDetail().getLatestPriceFormatted(), validate.getOrNull(), adjustFromUIScale, validate.leftOrNull(), null, 128, null)));
    }

    private final Either<String, String> validate(BigDecimal price) {
        List<InstrumentTickSize> tickSize = this.args.getStockDetail().getTickSize();
        InstrumentTradingViewModel.Companion companion = InstrumentTradingViewModel.INSTANCE;
        StockDetailUIModel stockDetail = this.args.getStockDetail();
        Intrinsics.checkNotNullExpressionValue(stockDetail, "getStockDetail(...)");
        BigDecimal latestPriceRounded = companion.getLatestPriceRounded(stockDetail);
        if (isLimitPriceValid$app_playStoreRelease(price, tickSize)) {
            return EitherKt.right(getLimitPriceDifferenceLabel$app_playStoreRelease(price, latestPriceRounded));
        }
        return EitherKt.left(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15322x9bd32685(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, getApplicableTickSize$app_playStoreRelease(price, tickSize), 0, 0, 6, null))));
    }

    public final BigDecimal getApplicableTickSize$app_playStoreRelease(BigDecimal limitPrice, List<InstrumentTickSize> tickSizeList) {
        Object obj;
        BigDecimal tickSize;
        Intrinsics.checkNotNullParameter(limitPrice, "limitPrice");
        Intrinsics.checkNotNullParameter(tickSizeList, "tickSizeList");
        if (tickSizeList.isEmpty()) {
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            return ZERO;
        }
        Iterator<T> it = tickSizeList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            InstrumentTickSize instrumentTickSize = (InstrumentTickSize) obj;
            if (limitPrice.compareTo(instrumentTickSize.getMinPrice()) >= 0) {
                BigDecimal maxPrice = instrumentTickSize.getMaxPrice();
                if (maxPrice == null) {
                    maxPrice = BigDecimal.valueOf(Double.MAX_VALUE);
                }
                if (limitPrice.compareTo(maxPrice) < 0) {
                    break;
                }
            }
        }
        InstrumentTickSize instrumentTickSize2 = (InstrumentTickSize) obj;
        if (instrumentTickSize2 != null && (tickSize = instrumentTickSize2.getTickSize()) != null) {
            return tickSize;
        }
        BigDecimal ZERO2 = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO2, "ZERO");
        return ZERO2;
    }

    private final boolean isBond() {
        return this.args.getStockDetail().getAssetType() == AssetTypeEntity.BOND;
    }

    private final BigDecimal adjustFromUIScale(BigDecimal bigDecimal) {
        if (this.args.getStockDetail().getAssetType() != AssetTypeEntity.BOND) {
            return bigDecimal;
        }
        BigDecimal movePointLeft = bigDecimal.movePointLeft(2);
        Intrinsics.checkNotNull(movePointLeft);
        return movePointLeft;
    }

    public final boolean isLimitPriceValid$app_playStoreRelease(BigDecimal limitPrice, List<InstrumentTickSize> tickSizeList) {
        Intrinsics.checkNotNullParameter(limitPrice, "limitPrice");
        Intrinsics.checkNotNullParameter(tickSizeList, "tickSizeList");
        BigDecimal applicableTickSize$app_playStoreRelease = getApplicableTickSize$app_playStoreRelease(limitPrice, tickSizeList);
        return applicableTickSize$app_playStoreRelease.signum() == 0 || limitPrice.remainder(applicableTickSize$app_playStoreRelease).signum() == 0;
    }

    public final String getLimitPriceDifferenceLabel$app_playStoreRelease(BigDecimal limitPrice, BigDecimal latestPrice) {
        BigDecimal divide;
        String m15316getPortfolioAssetsInstrumentTradingLimitOrderAlertHigherJxLJQgU;
        Intrinsics.checkNotNullParameter(limitPrice, "limitPrice");
        Intrinsics.checkNotNullParameter(latestPrice, "latestPrice");
        if (latestPrice.signum() == 0) {
            divide = BigDecimal.ZERO;
        } else {
            BigDecimal subtract = limitPrice.subtract(latestPrice);
            Intrinsics.checkNotNullExpressionValue(subtract, "subtract(...)");
            divide = subtract.divide(latestPrice, 4, RoundingMode.HALF_UP);
        }
        if (divide.compareTo(BigDecimal.ZERO) < 0) {
            m15316getPortfolioAssetsInstrumentTradingLimitOrderAlertHigherJxLJQgU = MfSSmithersKey.INSTANCE.m15319getPortfolioAssetsInstrumentTradingLimitOrderAlertLowerJxLJQgU();
        } else {
            m15316getPortfolioAssetsInstrumentTradingLimitOrderAlertHigherJxLJQgU = MfSSmithersKey.INSTANCE.m15316getPortfolioAssetsInstrumentTradingLimitOrderAlertHigherJxLJQgU();
        }
        MfSParam.Key.Percentage percentage = MfSParam.Key.Percentage.INSTANCE;
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        BigDecimal abs = divide.abs();
        Intrinsics.checkNotNullExpressionValue(abs, "abs(...)");
        return isNotAttached.m4toTextrcJrKQc(m15316getPortfolioAssetsInstrumentTradingLimitOrderAlertHigherJxLJQgU, new MfSParam(percentage, mfStringUtils.formatPercentage(abs, true)));
    }

    private final String getCurrencySymbol(StockDetailUIModel stock) {
        String currency = stock.getCurrency();
        if (currency != null) {
            return MfStringUtils.INSTANCE.getCurrencySymbol(currency);
        }
        return null;
    }
}
