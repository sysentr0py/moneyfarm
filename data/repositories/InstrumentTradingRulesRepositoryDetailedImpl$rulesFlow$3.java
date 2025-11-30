package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.repository.InstrumentTradingRulesRepository;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: InstrumentTradingRulesRepositoryDetailedImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
final /* synthetic */ class InstrumentTradingRulesRepositoryDetailedImpl$rulesFlow$3 extends AdaptedFunctionReference implements Function4<InstrumentTradingRulesRepository.BaseTradingData, InstrumentTradingRulesRepository.TradingConfig, Unit, Continuation<? super Triple<? extends InstrumentTradingRulesRepository.BaseTradingData, ? extends InstrumentTradingRulesRepository.TradingConfig, ? extends Unit>>, Object>, SuspendFunction {
    public static final InstrumentTradingRulesRepositoryDetailedImpl$rulesFlow$3 INSTANCE = new InstrumentTradingRulesRepositoryDetailedImpl$rulesFlow$3();

    InstrumentTradingRulesRepositoryDetailedImpl$rulesFlow$3() {
        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(InstrumentTradingRulesRepository.BaseTradingData baseTradingData, InstrumentTradingRulesRepository.TradingConfig tradingConfig, Unit unit, Continuation<? super Triple<InstrumentTradingRulesRepository.BaseTradingData, ? extends InstrumentTradingRulesRepository.TradingConfig, Unit>> continuation) {
        Object _get_rulesFlow_$lambda$1;
        _get_rulesFlow_$lambda$1 = InstrumentTradingRulesRepositoryDetailedImpl._get_rulesFlow_$lambda$1(baseTradingData, tradingConfig, unit, continuation);
        return _get_rulesFlow_$lambda$1;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(InstrumentTradingRulesRepository.BaseTradingData baseTradingData, InstrumentTradingRulesRepository.TradingConfig tradingConfig, Unit unit, Continuation<? super Triple<? extends InstrumentTradingRulesRepository.BaseTradingData, ? extends InstrumentTradingRulesRepository.TradingConfig, ? extends Unit>> continuation) {
        return invoke2(baseTradingData, tradingConfig, unit, (Continuation<? super Triple<InstrumentTradingRulesRepository.BaseTradingData, ? extends InstrumentTradingRulesRepository.TradingConfig, Unit>>) continuation);
    }
}
