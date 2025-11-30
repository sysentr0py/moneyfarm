package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel", f = "InvestmentsViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {1146, 1147, 1149, 1162, 1302}, m = "addPortfolios$handleAccounts", n = {"$scope", "this$0", "asyncCallsAfterLoading", "$portfolioIdToGoalId", "$user", "$payments", "$suggestionRules", "$viewHoldersList", "accounts", "$this$forEach$iv", "element$iv", "account", "$this$forEach$iv", "element$iv", "portfolioPreview", "product", "disinvestmentRequestsDeferred", "portfolioDetailDeferred", "performanceType", "$i$f$forEach", "$i$a$-forEach-InvestmentsViewModel$addPortfolios$handleAccounts$2", "$i$f$forEach", "$i$a$-forEach-InvestmentsViewModel$addPortfolios$handleAccounts$2$2", "$scope", "this$0", "asyncCallsAfterLoading", "$portfolioIdToGoalId", "$user", "$payments", "$suggestionRules", "$viewHoldersList", "accounts", "$this$forEach$iv", "element$iv", "account", "$this$forEach$iv", "element$iv", "portfolioPreview", "product", "disinvestmentRequestsDeferred", "portfolioDetailDeferred", "disinvestmentRequests", "performanceType", "$i$f$forEach", "$i$a$-forEach-InvestmentsViewModel$addPortfolios$handleAccounts$2", "$i$f$forEach", "$i$a$-forEach-InvestmentsViewModel$addPortfolios$handleAccounts$2$2", "$scope", "this$0", "asyncCallsAfterLoading", "$portfolioIdToGoalId", "$user", "$payments", "$suggestionRules", "$viewHoldersList", "accounts", "$this$forEach$iv", "element$iv", "account", "$this$forEach$iv", "element$iv", "portfolioPreview", "product", "disinvestmentRequestsDeferred", "portfolioDetailDeferred", "disinvestmentRequests", "portfolioDetail", "performanceType", "$i$f$forEach", "$i$a$-forEach-InvestmentsViewModel$addPortfolios$handleAccounts$2", "$i$f$forEach", "$i$a$-forEach-InvestmentsViewModel$addPortfolios$handleAccounts$2$2", "$scope", "this$0", "asyncCallsAfterLoading", "$portfolioIdToGoalId", "$user", "$payments", "$suggestionRules", "$viewHoldersList", "accounts", "$this$forEach$iv", "element$iv", "account", "$this$forEach$iv", "element$iv", "portfolioPreview", "product", "disinvestmentRequestsDeferred", "portfolioDetailDeferred", "disinvestmentRequests", "portfolioDetail", "performances", "performanceType", "$i$f$forEach", "$i$a$-forEach-InvestmentsViewModel$addPortfolios$handleAccounts$2", "$i$f$forEach", "$i$a$-forEach-InvestmentsViewModel$addPortfolios$handleAccounts$2$2", "$scope", "this$0", "asyncCallsAfterLoading", "$portfolioIdToGoalId", "$user", "$payments", "$suggestionRules", "$viewHoldersList", "accounts", "$this$forEach$iv", "element$iv", "account", "$this$forEach$iv", "element$iv", "portfolioPreview", "product", "disinvestmentRequestsDeferred", "portfolioDetailDeferred", "disinvestmentRequests", "portfolioDetail", "performances", "promotionInterests", "performanceType", "performanceSinceInceptionTW", "performanceSinceInceptionMW", "performanceYtdMW", "performanceSinceInception", "performanceYTD", "viewHolderState", "firstTopUpNotificationCallback", "performanceYtdTW", "$i$f$forEach", "$i$a$-forEach-InvestmentsViewModel$addPortfolios$handleAccounts$2", "$i$f$forEach", "$i$a$-forEach-InvestmentsViewModel$addPortfolios$handleAccounts$2$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "L$12", "L$13", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "L$12", "L$13", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "L$12", "L$13", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "L$12", "L$13", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "L$12", "L$13", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "L$27", "L$28", "L$29", "L$30", "L$31", "L$32", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class InvestmentsViewModel$addPortfolios$handleAccounts$1 extends ContinuationImpl {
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
    Object L$15;
    Object L$16;
    Object L$17;
    Object L$18;
    Object L$19;
    Object L$2;
    Object L$20;
    Object L$21;
    Object L$22;
    Object L$23;
    Object L$24;
    Object L$25;
    Object L$26;
    Object L$27;
    Object L$28;
    Object L$29;
    Object L$3;
    Object L$30;
    Object L$31;
    Object L$32;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;

    /* JADX INFO: Access modifiers changed from: package-private */
    public InvestmentsViewModel$addPortfolios$handleAccounts$1(Continuation<? super InvestmentsViewModel$addPortfolios$handleAccounts$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object addPortfolios$handleAccounts;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        addPortfolios$handleAccounts = InvestmentsViewModel.addPortfolios$handleAccounts(null, null, null, null, null, null, null, null, null, this);
        return addPortfolios$handleAccounts;
    }
}
