package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentDetailTradingFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
final /* synthetic */ class InstrumentDetailTradingFragment$onViewCreated$1 extends FunctionReferenceImpl implements Function1<TradingOrderTypeConfigUIState.Type, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public InstrumentDetailTradingFragment$onViewCreated$1(Object obj) {
        super(1, obj, InstrumentTradingViewModel.class, "setOrderType", "setOrderType(Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(TradingOrderTypeConfigUIState.Type type) {
        invoke2(type);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(TradingOrderTypeConfigUIState.Type p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InstrumentTradingViewModel) this.receiver).setOrderType(p0);
    }
}
