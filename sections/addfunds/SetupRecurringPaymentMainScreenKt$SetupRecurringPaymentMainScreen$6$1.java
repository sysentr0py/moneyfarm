package com.moneyfarm.sections.addfunds;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.addfunds.SetupRecurringPaymentScreenState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SetupRecurringPaymentMainScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
final /* synthetic */ class SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$6$1 extends FunctionReferenceImpl implements Function1<SetupRecurringPaymentScreenState.Source, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$6$1(Object obj) {
        super(1, obj, SetupRecurringPaymentViewModel.class, "selectSource", "selectSource(Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Source;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SetupRecurringPaymentScreenState.Source source) {
        invoke2(source);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SetupRecurringPaymentScreenState.Source p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((SetupRecurringPaymentViewModel) this.receiver).selectSource(p0);
    }
}
