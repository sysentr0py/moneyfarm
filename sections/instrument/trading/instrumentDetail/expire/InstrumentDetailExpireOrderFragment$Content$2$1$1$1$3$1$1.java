package com.moneyfarm.sections.instrument.trading.instrumentDetail.expire;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentDetailExpireOrderFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class InstrumentDetailExpireOrderFragment$Content$2$1$1$1$3$1$1 extends FunctionReferenceImpl implements Function1<Date, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public InstrumentDetailExpireOrderFragment$Content$2$1$1$1$3$1$1(Object obj) {
        super(1, obj, InstrumentDetailExpireOrderViewModel.class, "setExpirationForGoodTillDate", "setExpirationForGoodTillDate(Ljava/util/Date;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Date date) {
        invoke2(date);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Date p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InstrumentDetailExpireOrderViewModel) this.receiver).setExpirationForGoodTillDate(p0);
    }
}
