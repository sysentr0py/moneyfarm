package com.moneyfarm.sections.instrument.trading.recurring;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentTradingRecurringScheduleFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class InstrumentTradingRecurringScheduleFragment$onViewCreated$1$1$1$1$1 extends FunctionReferenceImpl implements Function1<Instant, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public InstrumentTradingRecurringScheduleFragment$onViewCreated$1$1$1$1$1(Object obj) {
        super(1, obj, InstrumentTradingRecurringScheduleViewModel.class, "setSelectedDate", "setSelectedDate(Ljava/time/Instant;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Instant instant) {
        invoke2(instant);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Instant p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InstrumentTradingRecurringScheduleViewModel) this.receiver).setSelectedDate(p0);
    }
}
