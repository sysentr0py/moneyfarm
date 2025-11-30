package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.trading.model.InstrumentAlertErrorTypeUI;
import com.moneyfarm.sections.instrument.trading.model.MarketAlertModel;
import com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\n"}, d2 = {"<anonymous>", "", "validationError", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "marketAlert", "Lkotlin/Pair;", "Lcom/moneyfarm/sections/instrument/trading/model/MarketAlertModel;", "valueOrder", "Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$sendOrderEnabledFlow$1", f = "InstrumentTradingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class InstrumentTradingViewModel$sendOrderEnabledFlow$1 extends SuspendLambda implements Function4<InstrumentAlertErrorTypeUI, Pair<? extends MarketAlertModel, ? extends Boolean>, TradingEstimateUIModel, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public InstrumentTradingViewModel$sendOrderEnabledFlow$1(Continuation<? super InstrumentTradingViewModel$sendOrderEnabledFlow$1> continuation) {
        super(4, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(InstrumentAlertErrorTypeUI instrumentAlertErrorTypeUI, Pair<MarketAlertModel, Boolean> pair, TradingEstimateUIModel tradingEstimateUIModel, Continuation<? super Boolean> continuation) {
        InstrumentTradingViewModel$sendOrderEnabledFlow$1 instrumentTradingViewModel$sendOrderEnabledFlow$1 = new InstrumentTradingViewModel$sendOrderEnabledFlow$1(continuation);
        instrumentTradingViewModel$sendOrderEnabledFlow$1.L$0 = instrumentAlertErrorTypeUI;
        instrumentTradingViewModel$sendOrderEnabledFlow$1.L$1 = pair;
        instrumentTradingViewModel$sendOrderEnabledFlow$1.L$2 = tradingEstimateUIModel;
        return instrumentTradingViewModel$sendOrderEnabledFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(InstrumentAlertErrorTypeUI instrumentAlertErrorTypeUI, Pair<? extends MarketAlertModel, ? extends Boolean> pair, TradingEstimateUIModel tradingEstimateUIModel, Continuation<? super Boolean> continuation) {
        return invoke2(instrumentAlertErrorTypeUI, (Pair<MarketAlertModel, Boolean>) pair, tradingEstimateUIModel, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InstrumentAlertErrorTypeUI instrumentAlertErrorTypeUI = (InstrumentAlertErrorTypeUI) this.L$0;
        Pair pair = (Pair) this.L$1;
        TradingEstimateUIModel tradingEstimateUIModel = (TradingEstimateUIModel) this.L$2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (instrumentAlertErrorTypeUI != null || ((pair != null && ((Boolean) pair.getSecond()).booleanValue()) || tradingEstimateUIModel == null || tradingEstimateUIModel.getEstimatedTotal().compareTo(BigDecimal.ZERO) <= 0)) {
            return Boxing.boxBoolean(false);
        }
        return Boxing.boxBoolean(true);
    }
}
