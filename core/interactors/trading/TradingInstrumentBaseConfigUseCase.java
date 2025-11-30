package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.interactor.instrument.GetFxRateUseCase;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.trading.model.TradingInstrumentBaseConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: TradingInstrumentBaseConfigUseCase.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J2\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0086B¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/TradingInstrumentBaseConfigUseCase;", "", "instrumentRepository", "Lcom/moneyfarm/domain/repository/InstrumentRepository;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "stockDetailUIModelUseCase", "Lcom/moneyfarm/core/interactors/trading/StockDetailUIModelUseCase;", "uiMarketStatusUseCase", "Lcom/moneyfarm/core/interactors/trading/UIMarketStatusUseCase;", "getFxRateUseCase", "Lcom/moneyfarm/domain/interactor/instrument/GetFxRateUseCase;", "holdingsForInstrumentUseCase", "Lcom/moneyfarm/core/interactors/trading/HoldingsForInstrumentUseCase;", "canTradeFxInstrumentUseCase", "Lcom/moneyfarm/core/interactors/trading/CanTradeFxInstrumentUseCase;", "<init>", "(Lcom/moneyfarm/domain/repository/InstrumentRepository;Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/interactors/trading/StockDetailUIModelUseCase;Lcom/moneyfarm/core/interactors/trading/UIMarketStatusUseCase;Lcom/moneyfarm/domain/interactor/instrument/GetFxRateUseCase;Lcom/moneyfarm/core/interactors/trading/HoldingsForInstrumentUseCase;Lcom/moneyfarm/core/interactors/trading/CanTradeFxInstrumentUseCase;)V", "invoke", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingInstrumentBaseConfig;", "portfolioId", "", "instrumentId", "recurringPlanEnabled", "", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingInstrumentBaseConfigUseCase {
    public static final int $stable = 8;
    private final CanTradeFxInstrumentUseCase canTradeFxInstrumentUseCase;
    private final GetFxRateUseCase getFxRateUseCase;
    private final HoldingsForInstrumentUseCase holdingsForInstrumentUseCase;
    private final InstrumentRepository instrumentRepository;
    private final StockDetailUIModelUseCase stockDetailUIModelUseCase;
    private final TradingRepository tradingRepository;
    private final UIMarketStatusUseCase uiMarketStatusUseCase;
    private final UserDataSource userDataSource;

    public TradingInstrumentBaseConfigUseCase(InstrumentRepository instrumentRepository, TradingRepository tradingRepository, UserDataSource userDataSource, StockDetailUIModelUseCase stockDetailUIModelUseCase, UIMarketStatusUseCase uiMarketStatusUseCase, GetFxRateUseCase getFxRateUseCase, HoldingsForInstrumentUseCase holdingsForInstrumentUseCase, CanTradeFxInstrumentUseCase canTradeFxInstrumentUseCase) {
        Intrinsics.checkNotNullParameter(instrumentRepository, "instrumentRepository");
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(stockDetailUIModelUseCase, "stockDetailUIModelUseCase");
        Intrinsics.checkNotNullParameter(uiMarketStatusUseCase, "uiMarketStatusUseCase");
        Intrinsics.checkNotNullParameter(getFxRateUseCase, "getFxRateUseCase");
        Intrinsics.checkNotNullParameter(holdingsForInstrumentUseCase, "holdingsForInstrumentUseCase");
        Intrinsics.checkNotNullParameter(canTradeFxInstrumentUseCase, "canTradeFxInstrumentUseCase");
        this.instrumentRepository = instrumentRepository;
        this.tradingRepository = tradingRepository;
        this.userDataSource = userDataSource;
        this.stockDetailUIModelUseCase = stockDetailUIModelUseCase;
        this.uiMarketStatusUseCase = uiMarketStatusUseCase;
        this.getFxRateUseCase = getFxRateUseCase;
        this.holdingsForInstrumentUseCase = holdingsForInstrumentUseCase;
        this.canTradeFxInstrumentUseCase = canTradeFxInstrumentUseCase;
    }

    public final Object invoke(String str, String str2, boolean z, Continuation<? super Either<? extends MfErrorEntity, TradingInstrumentBaseConfig>> continuation) {
        return CoroutineScopeKt.coroutineScope(new TradingInstrumentBaseConfigUseCase$invoke$2(this, str2, z, str, null), continuation);
    }
}
