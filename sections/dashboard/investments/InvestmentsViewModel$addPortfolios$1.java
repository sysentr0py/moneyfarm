package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.InvestmentAllocationKt;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel", f = "InvestmentsViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {1402, 1403, 1404}, m = "addPortfolios", n = {"viewHoldersList", SentryBaseEvent.JsonKeys.USER, "accounts", "payments", "suggestionRules", "portfolioIdToGoalId", "scope", "asyncCallsAfterLoading", InvestmentAllocationKt.MANAGED_KEY, "shareInvesting", "savings", "hasSubsections", "viewHoldersList", SentryBaseEvent.JsonKeys.USER, "accounts", "payments", "suggestionRules", "portfolioIdToGoalId", "scope", "asyncCallsAfterLoading", InvestmentAllocationKt.MANAGED_KEY, "shareInvesting", "savings", "hasSubsections", "viewHoldersList", SentryBaseEvent.JsonKeys.USER, "accounts", "payments", "suggestionRules", "portfolioIdToGoalId", "scope", "asyncCallsAfterLoading", InvestmentAllocationKt.MANAGED_KEY, "shareInvesting", "savings", "hasSubsections"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0"})
/* loaded from: classes10.dex */
public final class InvestmentsViewModel$addPortfolios$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$10;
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
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$addPortfolios$1(InvestmentsViewModel investmentsViewModel, Continuation<? super InvestmentsViewModel$addPortfolios$1> continuation) {
        super(continuation);
        this.this$0 = investmentsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object addPortfolios;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        addPortfolios = this.this$0.addPortfolios(null, null, null, null, null, null, null, this);
        return addPortfolios;
    }
}
