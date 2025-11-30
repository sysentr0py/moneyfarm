package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.fees.FeesUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMFees.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "managementFees", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "pipFees"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMFees$fetchFees$2", f = "VMFees.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class VMFees$fetchFees$2 extends SuspendLambda implements Function3<FeesUtils.FeesUI, FeesUtils.FeesUI, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ VMFees this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMFees$fetchFees$2(VMFees vMFees, Continuation<? super VMFees$fetchFees$2> continuation) {
        super(3, continuation);
        this.this$0 = vMFees;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FeesUtils.FeesUI feesUI, FeesUtils.FeesUI feesUI2, Continuation<? super Unit> continuation) {
        VMFees$fetchFees$2 vMFees$fetchFees$2 = new VMFees$fetchFees$2(this.this$0, continuation);
        vMFees$fetchFees$2.L$0 = feesUI;
        vMFees$fetchFees$2.L$1 = feesUI2;
        return vMFees$fetchFees$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FeesUtils.FeesUI feesUI = (FeesUtils.FeesUI) this.L$0;
        FeesUtils.FeesUI feesUI2 = (FeesUtils.FeesUI) this.L$1;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            VMFees.fetchFees$handleNewFees(this.this$0, feesUI, feesUI2);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
