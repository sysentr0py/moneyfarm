package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.repository.InstrumentTradingRulesRepository;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class InstrumentTradingViewModel$tradingEstimateUIFlow$3 extends AdaptedFunctionReference implements Function3<BigDecimal, LiveDataResult<InstrumentTradingRulesRepository.Rules>, Continuation<? super Pair<? extends BigDecimal, ? extends LiveDataResult<InstrumentTradingRulesRepository.Rules>>>, Object>, SuspendFunction {
    public static final InstrumentTradingViewModel$tradingEstimateUIFlow$3 INSTANCE = new InstrumentTradingViewModel$tradingEstimateUIFlow$3();

    InstrumentTradingViewModel$tradingEstimateUIFlow$3() {
        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(BigDecimal bigDecimal, LiveDataResult<InstrumentTradingRulesRepository.Rules> liveDataResult, Continuation<? super Pair<? extends BigDecimal, ? extends LiveDataResult<InstrumentTradingRulesRepository.Rules>>> continuation) {
        Object tradingEstimateUIFlow$lambda$3;
        tradingEstimateUIFlow$lambda$3 = InstrumentTradingViewModel.tradingEstimateUIFlow$lambda$3(bigDecimal, liveDataResult, continuation);
        return tradingEstimateUIFlow$lambda$3;
    }
}
