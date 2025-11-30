package com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentDetailLimitOrderFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class InstrumentDetailLimitOrderFragment$onCreateView$1$1$1$1$1$1 extends FunctionReferenceImpl implements Function1<BigDecimal, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public InstrumentDetailLimitOrderFragment$onCreateView$1$1$1$1$1$1(Object obj) {
        super(1, obj, InstrumentDetailLimitOrderViewModel.class, "setLimitPrice", "setLimitPrice(Ljava/math/BigDecimal;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BigDecimal bigDecimal) {
        invoke2(bigDecimal);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(BigDecimal p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InstrumentDetailLimitOrderViewModel) this.receiver).setLimitPrice(p0);
    }
}
