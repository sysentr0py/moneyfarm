package com.moneyfarm.sections.addfunds;

import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainViewModel;
import com.onfido.api.client.codec.binary.BaseNCodec;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UpdateRecurringPaymentOrderMainViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainViewModel$Companion", f = "UpdateRecurringPaymentOrderMainViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {MenuKt.OutTransitionDuration, BaseNCodec.MIME_CHUNK_SIZE}, m = "updateInvestmentOrder-jX019a0", n = {"$this$updateInvestmentOrder_u2djX019a0", "portfolioId", "newAmount", "config", "raise$iv$iv$iv", "$this$updateInvestmentOrder_jX019a0_u24lambda_u240", "dayOfMonth", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-UpdateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$2", "$this$updateInvestmentOrder_u2djX019a0", "portfolioId", "newAmount", "config", "raise$iv$iv$iv", "$this$updateInvestmentOrder_jX019a0_u24lambda_u240", "dayOfMonth", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-UpdateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4"})
/* loaded from: classes10.dex */
public final class UpdateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UpdateRecurringPaymentOrderMainViewModel.Companion this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1(UpdateRecurringPaymentOrderMainViewModel.Companion companion, Continuation<? super UpdateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m18281updateInvestmentOrderjX019a0(null, null, null, 0, null, this);
    }
}
