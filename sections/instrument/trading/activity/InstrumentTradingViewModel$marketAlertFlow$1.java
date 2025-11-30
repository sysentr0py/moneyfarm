package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.model.MarketAlertModel;
import com.moneyfarm.sections.instrument.trading.model.MarketStatus;
import com.moneyfarm.sections.instrument.trading.model.TradingInstrumentBaseConfig;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import com.moneyfarm.sections.instrument.trading.model.UIMarketStatus;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/moneyfarm/sections/instrument/trading/model/MarketAlertModel;", "", "details", "Lcom/moneyfarm/sections/instrument/trading/model/TradingInstrumentBaseConfig;", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$marketAlertFlow$1", f = "InstrumentTradingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InstrumentTradingViewModel$marketAlertFlow$1 extends SuspendLambda implements Function3<TradingInstrumentBaseConfig, TradingOrderTypeConfigUIState, Continuation<? super Pair<? extends MarketAlertModel, ? extends Boolean>>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public InstrumentTradingViewModel$marketAlertFlow$1(Continuation<? super InstrumentTradingViewModel$marketAlertFlow$1> continuation) {
        super(3, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(TradingInstrumentBaseConfig tradingInstrumentBaseConfig, TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState, Continuation<? super Pair<MarketAlertModel, Boolean>> continuation) {
        InstrumentTradingViewModel$marketAlertFlow$1 instrumentTradingViewModel$marketAlertFlow$1 = new InstrumentTradingViewModel$marketAlertFlow$1(continuation);
        instrumentTradingViewModel$marketAlertFlow$1.L$0 = tradingInstrumentBaseConfig;
        instrumentTradingViewModel$marketAlertFlow$1.L$1 = tradingOrderTypeConfigUIState;
        return instrumentTradingViewModel$marketAlertFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(TradingInstrumentBaseConfig tradingInstrumentBaseConfig, TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState, Continuation<? super Pair<? extends MarketAlertModel, ? extends Boolean>> continuation) {
        return invoke2(tradingInstrumentBaseConfig, tradingOrderTypeConfigUIState, (Continuation<? super Pair<MarketAlertModel, Boolean>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UIMarketStatus marketStatus;
        MarketStatus status;
        String m15338x8a20dd4;
        TradingInstrumentBaseConfig tradingInstrumentBaseConfig = (TradingInstrumentBaseConfig) this.L$0;
        TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState = (TradingOrderTypeConfigUIState) this.L$1;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if ((tradingOrderTypeConfigUIState.getSelectedType() instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder) && tradingInstrumentBaseConfig.getActiveRecurringOrder() != null && !((TradingOrderTypeConfigUIState.Type.RecurringOrder) tradingOrderTypeConfigUIState.getSelectedType()).getUpdate()) {
            return TuplesKt.to(new MarketAlertModel(AlertStyle.Warning.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15393getPortfolioAssetsInstrumentTradingRecurringOrderAlertJxLJQgU(), new MfSParam[0]), null, 4, null), Boxing.boxBoolean(true));
        }
        if ((tradingOrderTypeConfigUIState.getSelectedType() instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder) || (marketStatus = tradingInstrumentBaseConfig.getMarketStatus()) == null || (status = marketStatus.getStatus()) == null || !InstrumentTradingViewModel.INSTANCE.isClosedOrHalted(status)) {
            return null;
        }
        List<TradingOrderTypeConfigUIState.Type> supportedTypes = tradingOrderTypeConfigUIState.getSupportedTypes();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : supportedTypes) {
            if (!(((TradingOrderTypeConfigUIState.Type) obj2) instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder)) {
                arrayList.add(obj2);
            }
        }
        if (Intrinsics.areEqual(arrayList, CollectionsKt.listOf(TradingOrderTypeConfigUIState.Type.InstantOrder.INSTANCE))) {
            m15338x8a20dd4 = MfSSmithersKey.INSTANCE.m15339x987571f9();
        } else {
            m15338x8a20dd4 = MfSSmithersKey.INSTANCE.m15338x8a20dd4();
        }
        return TuplesKt.to(new MarketAlertModel(AlertStyle.Info.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(m15338x8a20dd4, new MfSParam[0]), null, 4, null), Boxing.boxBoolean(Intrinsics.areEqual(tradingOrderTypeConfigUIState.getSelectedType(), TradingOrderTypeConfigUIState.Type.InstantOrder.INSTANCE)));
    }
}
