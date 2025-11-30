package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.repository.InstrumentTradingRulesRepository;
import com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel;
import com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesUIModelMapper;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class InstrumentTradingViewModel$tradingRulesUIFlow$2 extends AdaptedFunctionReference implements Function3<LiveDataResult<InstrumentTradingRulesRepository.Rules>, TradingRulesUIModelMapper.Options, Continuation<? super LiveDataResult<TradingRulesUIModel>>, Object>, SuspendFunction {
    /* JADX INFO: Access modifiers changed from: package-private */
    public InstrumentTradingViewModel$tradingRulesUIFlow$2(Object obj) {
        super(3, obj, TradingRulesUIModelMapper.class, "map", "map(Lcom/moneyfarm/domain/entities/LiveDataResult;Lcom/moneyfarm/sections/instrument/trading/tradingRulesInfo/TradingRulesUIModelMapper$Options;)Lcom/moneyfarm/domain/entities/LiveDataResult;", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(LiveDataResult<InstrumentTradingRulesRepository.Rules> liveDataResult, TradingRulesUIModelMapper.Options options, Continuation<? super LiveDataResult<TradingRulesUIModel>> continuation) {
        Object map;
        map = ((TradingRulesUIModelMapper) this.receiver).map(liveDataResult, options);
        return map;
    }
}
