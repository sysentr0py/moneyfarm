package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.ExchangeStatusEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.trading.model.MarketStatus;
import com.moneyfarm.sections.instrument.trading.model.UIMarketStatus;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: UIMarketStatusUseCase.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0086B¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/UIMarketStatusUseCase;", "", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/TradingRepository;)V", "invoke", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/sections/instrument/trading/model/UIMarketStatus;", "exchange", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$ExchangeSource;", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$ExchangeSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class UIMarketStatusUseCase {
    public static final int $stable = 8;
    private final TradingRepository tradingRepository;

    public UIMarketStatusUseCase(TradingRepository tradingRepository) {
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        this.tradingRepository = tradingRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(DetailedInstrumentEntity.ExchangeSource exchangeSource, Continuation<? super Either<? extends MfErrorEntity, UIMarketStatus>> continuation) {
        UIMarketStatusUseCase$invoke$1 uIMarketStatusUseCase$invoke$1;
        int i;
        Either either;
        MarketStatus marketStatus;
        if (continuation instanceof UIMarketStatusUseCase$invoke$1) {
            uIMarketStatusUseCase$invoke$1 = (UIMarketStatusUseCase$invoke$1) continuation;
            if ((uIMarketStatusUseCase$invoke$1.label & Integer.MIN_VALUE) != 0) {
                uIMarketStatusUseCase$invoke$1.label -= Integer.MIN_VALUE;
                Object obj = uIMarketStatusUseCase$invoke$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = uIMarketStatusUseCase$invoke$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    TradingRepository tradingRepository = this.tradingRepository;
                    String lowerCase = exchangeSource.getKey().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    uIMarketStatusUseCase$invoke$1.L$0 = SpillingKt.nullOutSpilledVariable(exchangeSource);
                    uIMarketStatusUseCase$invoke$1.label = 1;
                    obj = tradingRepository.getCurrentExchangeStatus(lowerCase, uIMarketStatusUseCase$invoke$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    ExchangeStatusEntity exchangeStatusEntity = (ExchangeStatusEntity) ((Either.Right) either).getValue();
                    String status = exchangeStatusEntity.getStatus();
                    MarketStatus[] values = MarketStatus.values();
                    int length = values.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            marketStatus = null;
                            break;
                        }
                        marketStatus = values[i2];
                        MarketStatus marketStatus2 = marketStatus;
                        if (status != null && StringsKt.equals(status, marketStatus2.getKey(), true)) {
                            break;
                        }
                        i2++;
                    }
                    MarketStatus marketStatus3 = marketStatus;
                    if (marketStatus3 == null) {
                        marketStatus3 = MarketStatus.Open;
                    }
                    return new Either.Right(new UIMarketStatus(marketStatus3, exchangeStatusEntity.getDetails().getOpensAt(), exchangeStatusEntity.getDetails().getClosesAt(), exchangeStatusEntity.getDetails().getOpenSince(), exchangeStatusEntity.getDetails().getClosedSince(), exchangeStatusEntity.getDetails().getHaltedFrom(), exchangeStatusEntity.getDetails().getHaltedTo()));
                }
                if (either instanceof Either.Left) {
                    return either;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        uIMarketStatusUseCase$invoke$1 = new UIMarketStatusUseCase$invoke$1(this, continuation);
        Object obj2 = uIMarketStatusUseCase$invoke$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = uIMarketStatusUseCase$invoke$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
    }
}
