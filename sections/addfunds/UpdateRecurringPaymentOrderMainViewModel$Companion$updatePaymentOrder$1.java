package com.moneyfarm.sections.addfunds;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainViewModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UpdateRecurringPaymentOrderMainViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainViewModel$Companion", f = "UpdateRecurringPaymentOrderMainViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {93, 95}, m = "updatePaymentOrder", n = {"datamanager", "paymentRepository", "portfolioId", "newAmount", "config", "dayOfMonth", "datamanager", "paymentRepository", "portfolioId", "newAmount", "config", "dayOfMonth"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
/* loaded from: classes10.dex */
public final class UpdateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UpdateRecurringPaymentOrderMainViewModel.Companion this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1(UpdateRecurringPaymentOrderMainViewModel.Companion companion, Continuation<? super UpdateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.updatePaymentOrder(null, null, null, null, 0, null, this);
    }
}
