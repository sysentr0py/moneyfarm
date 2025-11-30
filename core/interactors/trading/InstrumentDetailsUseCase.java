package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.interactor.UseCase;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.model.DetailsInstrumentUIModel;
import io.sentry.protocol.Request;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: InstrumentDetailsUseCase.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B;\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010\u0014\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/InstrumentDetailsUseCase;", "Lcom/moneyfarm/domain/interactor/UseCase;", "Lcom/moneyfarm/core/interactors/trading/InstrumentDetailsUseCase$Params;", "Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentUIModel;", "instrumentRepository", "Lcom/moneyfarm/domain/repository/InstrumentRepository;", "stockDetailUIModelUseCase", "Lcom/moneyfarm/core/interactors/trading/StockDetailUIModelUseCase;", "uiMarketStatusUseCase", "Lkotlin/Lazy;", "Lcom/moneyfarm/core/interactors/trading/UIMarketStatusUseCase;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "holdingsForInstrumentUseCase", "Lcom/moneyfarm/core/interactors/trading/HoldingsForInstrumentUseCase;", "<init>", "(Lcom/moneyfarm/domain/repository/InstrumentRepository;Lcom/moneyfarm/core/interactors/trading/StockDetailUIModelUseCase;Lkotlin/Lazy;Lkotlin/Lazy;Lcom/moneyfarm/core/interactors/trading/HoldingsForInstrumentUseCase;)V", "execute", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "input", "(Lcom/moneyfarm/core/interactors/trading/InstrumentDetailsUseCase$Params;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Params", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InstrumentDetailsUseCase implements UseCase<Params, DetailsInstrumentUIModel> {
    public static final int $stable = 8;
    private final HoldingsForInstrumentUseCase holdingsForInstrumentUseCase;
    private final InstrumentRepository instrumentRepository;
    private final StockDetailUIModelUseCase stockDetailUIModelUseCase;
    private final Lazy<TradingRepository> tradingRepository;
    private final Lazy<UIMarketStatusUseCase> uiMarketStatusUseCase;

    /* JADX WARN: Multi-variable type inference failed */
    public InstrumentDetailsUseCase(InstrumentRepository instrumentRepository, StockDetailUIModelUseCase stockDetailUIModelUseCase, Lazy<UIMarketStatusUseCase> uiMarketStatusUseCase, Lazy<? extends TradingRepository> tradingRepository, HoldingsForInstrumentUseCase holdingsForInstrumentUseCase) {
        Intrinsics.checkNotNullParameter(instrumentRepository, "instrumentRepository");
        Intrinsics.checkNotNullParameter(stockDetailUIModelUseCase, "stockDetailUIModelUseCase");
        Intrinsics.checkNotNullParameter(uiMarketStatusUseCase, "uiMarketStatusUseCase");
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        Intrinsics.checkNotNullParameter(holdingsForInstrumentUseCase, "holdingsForInstrumentUseCase");
        this.instrumentRepository = instrumentRepository;
        this.stockDetailUIModelUseCase = stockDetailUIModelUseCase;
        this.uiMarketStatusUseCase = uiMarketStatusUseCase;
        this.tradingRepository = tradingRepository;
        this.holdingsForInstrumentUseCase = holdingsForInstrumentUseCase;
    }

    @Override // com.moneyfarm.domain.interactor.UseCase
    public /* bridge */ /* synthetic */ Object execute(Params params, Continuation<? super Either<? extends MfErrorEntity, ? extends DetailsInstrumentUIModel>> continuation) {
        return execute2(params, (Continuation<? super Either<? extends MfErrorEntity, DetailsInstrumentUIModel>>) continuation);
    }

    /* renamed from: execute, reason: avoid collision after fix types in other method */
    public Object execute2(Params params, Continuation<? super Either<? extends MfErrorEntity, DetailsInstrumentUIModel>> continuation) {
        return CoroutineScopeKt.coroutineScope(new InstrumentDetailsUseCase$execute$2(params, this, null), continuation);
    }

    /* compiled from: InstrumentDetailsUseCase.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/InstrumentDetailsUseCase$Params;", "", "portfolio", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "instrumentId", "", "recurringPlanEnabled", "", "<init>", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;Ljava/lang/String;Z)V", "getPortfolio", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "getInstrumentId", "()Ljava/lang/String;", "getRecurringPlanEnabled", "()Z", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Params {
        public static final int $stable = 8;
        private final String instrumentId;
        private final PortfolioDefinition portfolio;
        private final boolean recurringPlanEnabled;

        public static /* synthetic */ Params copy$default(Params params, PortfolioDefinition portfolioDefinition, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                portfolioDefinition = params.portfolio;
            }
            if ((i & 2) != 0) {
                str = params.instrumentId;
            }
            if ((i & 4) != 0) {
                z = params.recurringPlanEnabled;
            }
            return params.copy(portfolioDefinition, str, z);
        }

        /* renamed from: component1, reason: from getter */
        public final PortfolioDefinition getPortfolio() {
            return this.portfolio;
        }

        /* renamed from: component2, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getRecurringPlanEnabled() {
            return this.recurringPlanEnabled;
        }

        public final Params copy(PortfolioDefinition portfolio, String instrumentId, boolean recurringPlanEnabled) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            return new Params(portfolio, instrumentId, recurringPlanEnabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Params)) {
                return false;
            }
            Params params = (Params) other;
            return Intrinsics.areEqual(this.portfolio, params.portfolio) && Intrinsics.areEqual(this.instrumentId, params.instrumentId) && this.recurringPlanEnabled == params.recurringPlanEnabled;
        }

        public int hashCode() {
            PortfolioDefinition portfolioDefinition = this.portfolio;
            return ((((portfolioDefinition == null ? 0 : portfolioDefinition.hashCode()) * 31) + this.instrumentId.hashCode()) * 31) + Boolean.hashCode(this.recurringPlanEnabled);
        }

        public String toString() {
            return "Params(portfolio=" + this.portfolio + ", instrumentId=" + this.instrumentId + ", recurringPlanEnabled=" + this.recurringPlanEnabled + ")";
        }

        public Params(PortfolioDefinition portfolioDefinition, String instrumentId, boolean z) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            this.portfolio = portfolioDefinition;
            this.instrumentId = instrumentId;
            this.recurringPlanEnabled = z;
        }

        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final PortfolioDefinition getPortfolio() {
            return this.portfolio;
        }

        public final boolean getRecurringPlanEnabled() {
            return this.recurringPlanEnabled;
        }
    }
}
