package com.moneyfarm.sections.investiblecash;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestibleCashViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.investiblecash.InvestibleCashViewModel", f = "InvestibleCashViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {273}, m = "addSubsectionShareInvesting", n = {"$this$addSubsectionShareInvesting", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, SentryBaseEvent.JsonKeys.USER, "accounts", "failures", "tempList", "totalTradableCash", "$this$forEach$iv", "element$iv", "account", "$this$forEach$iv", "element$iv", "portfolioPreview", "$i$f$forEach", "$i$a$-forEach-InvestibleCashViewModel$addSubsectionShareInvesting$3", "$i$f$forEach", "$i$a$-forEach-InvestibleCashViewModel$addSubsectionShareInvesting$3$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$13", "L$14", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class InvestibleCashViewModel$addSubsectionShareInvesting$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InvestibleCashViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestibleCashViewModel$addSubsectionShareInvesting$1(InvestibleCashViewModel investibleCashViewModel, Continuation<? super InvestibleCashViewModel$addSubsectionShareInvesting$1> continuation) {
        super(continuation);
        this.this$0 = investibleCashViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object addSubsectionShareInvesting;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        addSubsectionShareInvesting = this.this$0.addSubsectionShareInvesting(null, null, null, null, this);
        return addSubsectionShareInvesting;
    }
}
