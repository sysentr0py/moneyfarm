package com.moneyfarm.domain.interactor.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.trading.EstimateFeesEntity;
import com.moneyfarm.domain.entities.trading.EstimateFeesRequestEntity;
import com.moneyfarm.domain.interactor.UseCase;
import com.moneyfarm.domain.repository.TradingRepository;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: GetInstrumentFeesUseCase.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/domain/interactor/trading/GetInstrumentFeesUseCase;", "Lcom/moneyfarm/domain/interactor/UseCase;", "Lcom/moneyfarm/domain/entities/trading/EstimateFeesRequestEntity;", "Lcom/moneyfarm/domain/entities/trading/EstimateFeesEntity;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/TradingRepository;)V", "execute", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "input", "(Lcom/moneyfarm/domain/entities/trading/EstimateFeesRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GetInstrumentFeesUseCase implements UseCase<EstimateFeesRequestEntity, EstimateFeesEntity> {
    private final TradingRepository tradingRepository;

    public GetInstrumentFeesUseCase(TradingRepository tradingRepository) {
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        this.tradingRepository = tradingRepository;
    }

    @Override // com.moneyfarm.domain.interactor.UseCase
    public /* bridge */ /* synthetic */ Object execute(EstimateFeesRequestEntity estimateFeesRequestEntity, Continuation<? super Either<? extends MfErrorEntity, ? extends EstimateFeesEntity>> continuation) {
        return execute2(estimateFeesRequestEntity, (Continuation<? super Either<? extends MfErrorEntity, EstimateFeesEntity>>) continuation);
    }

    /* renamed from: execute, reason: avoid collision after fix types in other method */
    public Object execute2(EstimateFeesRequestEntity estimateFeesRequestEntity, Continuation<? super Either<? extends MfErrorEntity, EstimateFeesEntity>> continuation) {
        return CoroutineScopeKt.coroutineScope(new GetInstrumentFeesUseCase$execute$2(this, estimateFeesRequestEntity, null), continuation);
    }
}
