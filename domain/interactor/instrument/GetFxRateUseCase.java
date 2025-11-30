package com.moneyfarm.domain.interactor.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.Currency;
import com.moneyfarm.domain.entities.trading.CurrencyExchangeRate;
import com.moneyfarm.domain.interactor.UseCase;
import com.moneyfarm.domain.repository.TradingRepository;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetFxRateUseCase.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/domain/interactor/instrument/GetFxRateUseCase;", "Lcom/moneyfarm/domain/interactor/UseCase;", "Lcom/moneyfarm/domain/interactor/instrument/GetFxRateUseCaseRequest;", "", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/TradingRepository;)V", "execute", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "input", "(Lcom/moneyfarm/domain/interactor/instrument/GetFxRateUseCaseRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GetFxRateUseCase implements UseCase<GetFxRateUseCaseRequest, Double> {
    private final TradingRepository tradingRepository;

    public GetFxRateUseCase(TradingRepository tradingRepository) {
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        this.tradingRepository = tradingRepository;
    }

    @Override // com.moneyfarm.domain.interactor.UseCase
    public /* bridge */ /* synthetic */ Object execute(GetFxRateUseCaseRequest getFxRateUseCaseRequest, Continuation<? super Either<? extends MfErrorEntity, ? extends Double>> continuation) {
        return execute2(getFxRateUseCaseRequest, (Continuation<? super Either<? extends MfErrorEntity, Double>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: execute, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute2(GetFxRateUseCaseRequest getFxRateUseCaseRequest, Continuation<? super Either<? extends MfErrorEntity, Double>> continuation) {
        GetFxRateUseCase$execute$1 getFxRateUseCase$execute$1;
        int i;
        Either either;
        if (continuation instanceof GetFxRateUseCase$execute$1) {
            getFxRateUseCase$execute$1 = (GetFxRateUseCase$execute$1) continuation;
            if ((getFxRateUseCase$execute$1.label & Integer.MIN_VALUE) != 0) {
                getFxRateUseCase$execute$1.label -= Integer.MIN_VALUE;
                Object obj = getFxRateUseCase$execute$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = getFxRateUseCase$execute$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (getFxRateUseCaseRequest.getSource() == Currency.Undefined || getFxRateUseCaseRequest.getDestination() == Currency.Undefined) {
                        return new Either.Right(null);
                    }
                    if (getFxRateUseCaseRequest.getSource() != getFxRateUseCaseRequest.getDestination()) {
                        TradingRepository tradingRepository = this.tradingRepository;
                        Currency source = getFxRateUseCaseRequest.getSource();
                        Currency destination = getFxRateUseCaseRequest.getDestination();
                        getFxRateUseCase$execute$1.L$0 = SpillingKt.nullOutSpilledVariable(getFxRateUseCaseRequest);
                        getFxRateUseCase$execute$1.label = 1;
                        obj = tradingRepository.getFxRate(source, destination, getFxRateUseCase$execute$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        return new Either.Right(null);
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    return new Either.Right(Boxing.boxDouble(((CurrencyExchangeRate) ((Either.Right) either).getValue()).getFxRate()));
                }
                if (either instanceof Either.Left) {
                    return either;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        getFxRateUseCase$execute$1 = new GetFxRateUseCase$execute$1(this, continuation);
        Object obj2 = getFxRateUseCase$execute$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = getFxRateUseCase$execute$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
    }
}
