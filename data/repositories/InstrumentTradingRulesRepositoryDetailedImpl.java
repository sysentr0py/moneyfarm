package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.repository.InstrumentTradingRulesRepository;
import com.moneyfarm.domain.repository.TradingRepository;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: InstrumentTradingRulesRepositoryDetailedImpl.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\nH\u0016J\u0010\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010\u001c\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00120\u00118VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/data/repositories/InstrumentTradingRulesRepositoryDetailedImpl;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "baseDataFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$BaseTradingData;", "tradingConfigFlow", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$TradingConfig;", "retryFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "rulesFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$Rules;", "getRulesFlow$annotations", "()V", "getRulesFlow", "()Lkotlinx/coroutines/flow/Flow;", "setBaseData", "data", "setTradingConfig", "config", "retry", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InstrumentTradingRulesRepositoryDetailedImpl implements InstrumentTradingRulesRepository {
    private final MutableStateFlow<InstrumentTradingRulesRepository.BaseTradingData> baseDataFlow;
    private final MutableSharedFlow<Unit> retryFlow;
    private final MutableStateFlow<InstrumentTradingRulesRepository.TradingConfig> tradingConfigFlow;
    private final TradingRepository tradingRepository;
    private final UserDataSource userDataSource;

    public static /* synthetic */ void getRulesFlow$annotations() {
    }

    public InstrumentTradingRulesRepositoryDetailedImpl(TradingRepository tradingRepository, UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.tradingRepository = tradingRepository;
        this.userDataSource = userDataSource;
        this.baseDataFlow = StateFlowKt.MutableStateFlow(null);
        this.tradingConfigFlow = StateFlowKt.MutableStateFlow(null);
        MutableSharedFlow<Unit> MutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2, null);
        MutableSharedFlow$default.tryEmit(Unit.INSTANCE);
        this.retryFlow = MutableSharedFlow$default;
    }

    @Override // com.moneyfarm.domain.repository.InstrumentTradingRulesRepository
    public Flow<LiveDataResult<InstrumentTradingRulesRepository.Rules>> getRulesFlow() {
        return FlowKt.transformLatest(FlowKt.combine(this.baseDataFlow, this.tradingConfigFlow, this.retryFlow, InstrumentTradingRulesRepositoryDetailedImpl$rulesFlow$3.INSTANCE), new InstrumentTradingRulesRepositoryDetailedImpl$rulesFlow$4(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object _get_rulesFlow_$lambda$1(InstrumentTradingRulesRepository.BaseTradingData baseTradingData, InstrumentTradingRulesRepository.TradingConfig tradingConfig, Unit unit, Continuation continuation) {
        return new Triple(baseTradingData, tradingConfig, unit);
    }

    @Override // com.moneyfarm.domain.repository.InstrumentTradingRulesRepository
    public void setBaseData(InstrumentTradingRulesRepository.BaseTradingData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.baseDataFlow.setValue(data);
    }

    @Override // com.moneyfarm.domain.repository.InstrumentTradingRulesRepository
    public void setTradingConfig(InstrumentTradingRulesRepository.TradingConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.tradingConfigFlow.setValue(config);
    }

    @Override // com.moneyfarm.domain.repository.InstrumentTradingRulesRepository
    public void retry() {
        this.retryFlow.tryEmit(Unit.INSTANCE);
    }
}
