package com.moneyfarm.sections.addfunds;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: SetupRecurringPaymentMainScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
final /* synthetic */ class SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$7$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$7$1(Object obj) {
        super(1, obj, SetupRecurringPaymentViewModel.class, "selectPaymentDay", "selectPaymentDay(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((SetupRecurringPaymentViewModel) this.receiver).selectPaymentDay(i);
    }
}
