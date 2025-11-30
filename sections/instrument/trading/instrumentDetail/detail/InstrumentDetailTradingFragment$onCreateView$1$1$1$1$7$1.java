package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.trading.model.InstrumentAlertErrorTypeUI;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentDetailTradingFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class InstrumentDetailTradingFragment$onCreateView$1$1$1$1$7$1 extends FunctionReferenceImpl implements Function1<InstrumentAlertErrorTypeUI, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public InstrumentDetailTradingFragment$onCreateView$1$1$1$1$7$1(Object obj) {
        super(1, obj, InstrumentDetailTradingFragment.class, "routeError", "routeError(Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InstrumentAlertErrorTypeUI instrumentAlertErrorTypeUI) {
        invoke2(instrumentAlertErrorTypeUI);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InstrumentAlertErrorTypeUI p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InstrumentDetailTradingFragment) this.receiver).routeError(p0);
    }
}
