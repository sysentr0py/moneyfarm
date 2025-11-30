package com.moneyfarm.sections.instrument.trading.potentialOfPAC;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.router.AppRoute;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PotentialOfPacViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacViewModel", f = "PotentialOfPacViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {68, AppRoute.RouteToRecurringOrderDetails.REQUEST_CODE}, m = "loadPortfolio", n = {"raise$iv$iv$iv", "$this$loadPortfolio_u24lambda_u240", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PotentialOfPacViewModel$loadPortfolio$2", "raise$iv$iv$iv", "$this$loadPortfolio_u24lambda_u240", "portfolioSpecs", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PotentialOfPacViewModel$loadPortfolio$2"}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$3", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class PotentialOfPacViewModel$loadPortfolio$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PotentialOfPacViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PotentialOfPacViewModel$loadPortfolio$1(PotentialOfPacViewModel potentialOfPacViewModel, Continuation<? super PotentialOfPacViewModel$loadPortfolio$1> continuation) {
        super(continuation);
        this.this$0 = potentialOfPacViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.loadPortfolio(this);
    }
}
