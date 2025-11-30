package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.portfolio.HoldingCurrencyStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.repository.PortfolioRepository;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HoldingsForInstrumentUseCase.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH\u0086B¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/HoldingsForInstrumentUseCase;", "", "portfolioRepository", "Lcom/moneyfarm/domain/repository/PortfolioRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/PortfolioRepository;)V", "invoke", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;", "instrumentId", "", "portfolioId", "strategy", "Lcom/moneyfarm/domain/entities/portfolio/HoldingCurrencyStrategyEntity;", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/HoldingCurrencyStrategyEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class HoldingsForInstrumentUseCase {
    public static final int $stable = 8;
    private final PortfolioRepository portfolioRepository;

    public HoldingsForInstrumentUseCase(PortfolioRepository portfolioRepository) {
        Intrinsics.checkNotNullParameter(portfolioRepository, "portfolioRepository");
        this.portfolioRepository = portfolioRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(String str, String str2, HoldingCurrencyStrategyEntity holdingCurrencyStrategyEntity, Continuation<? super PortfolioDefinition.Holding> continuation) {
        HoldingsForInstrumentUseCase$invoke$1 holdingsForInstrumentUseCase$invoke$1;
        int i;
        List list;
        if (continuation instanceof HoldingsForInstrumentUseCase$invoke$1) {
            holdingsForInstrumentUseCase$invoke$1 = (HoldingsForInstrumentUseCase$invoke$1) continuation;
            if ((holdingsForInstrumentUseCase$invoke$1.label & Integer.MIN_VALUE) != 0) {
                holdingsForInstrumentUseCase$invoke$1.label -= Integer.MIN_VALUE;
                Object obj = holdingsForInstrumentUseCase$invoke$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = holdingsForInstrumentUseCase$invoke$1.label;
                Object obj2 = null;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (str2 == null) {
                        return null;
                    }
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    holdingsForInstrumentUseCase$invoke$1.L$0 = str;
                    holdingsForInstrumentUseCase$invoke$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    holdingsForInstrumentUseCase$invoke$1.L$2 = SpillingKt.nullOutSpilledVariable(holdingCurrencyStrategyEntity);
                    holdingsForInstrumentUseCase$invoke$1.label = 1;
                    obj = portfolioRepository.getPortfolioHoldings(str2, holdingCurrencyStrategyEntity, str, holdingsForInstrumentUseCase$invoke$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) holdingsForInstrumentUseCase$invoke$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                list = (List) ((Either) obj).getOrNull();
                if (list != null) {
                    return null;
                }
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((PortfolioDefinition.Holding) next).getInstrument().getId(), str)) {
                        obj2 = next;
                        break;
                    }
                }
                return (PortfolioDefinition.Holding) obj2;
            }
        }
        holdingsForInstrumentUseCase$invoke$1 = new HoldingsForInstrumentUseCase$invoke$1(this, continuation);
        Object obj3 = holdingsForInstrumentUseCase$invoke$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = holdingsForInstrumentUseCase$invoke$1.label;
        Object obj22 = null;
        if (i != 0) {
        }
        list = (List) ((Either) obj3).getOrNull();
        if (list != null) {
        }
    }
}
