package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.RequiredActionEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel;
import com.salesforce.marketingcloud.push.g;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$fetchDashboardCards$1", f = "InvestmentsViewModel.kt", i = {0, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19}, l = {256, 258, 264, 260, 298, 299, 300, 301, 302, 303, 305, 310, 311, 359, 360, 364, 378, 379, 383, 385}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", "this_$iv", g.h, "$i$f$fold", "$i$a$-fold-InvestmentsViewModel$fetchDashboardCards$1$user$2", "$this$launch", "this_$iv", g.h, "$i$f$fold", "$i$a$-fold-InvestmentsViewModel$fetchDashboardCards$1$user$1", "$this$launch", SentryBaseEvent.JsonKeys.USER, "blockingRequiredActionsDeferred", "paymentsDeferred", "investmentOrdersDeferred", "suggestionRulesDeferred", "portfolioIdToGoalIdDeferred", "accountsDeferred", "applicationsDeferred", "requiredActionsDeferred", "$this$launch", SentryBaseEvent.JsonKeys.USER, "blockingRequiredActionsDeferred", "paymentsDeferred", "investmentOrdersDeferred", "suggestionRulesDeferred", "portfolioIdToGoalIdDeferred", "accountsDeferred", "applicationsDeferred", "requiredActionsDeferred", "blockingRequiredActions", "$this$launch", SentryBaseEvent.JsonKeys.USER, "blockingRequiredActionsDeferred", "paymentsDeferred", "investmentOrdersDeferred", "suggestionRulesDeferred", "portfolioIdToGoalIdDeferred", "accountsDeferred", "applicationsDeferred", "requiredActionsDeferred", "blockingRequiredActions", "payments", "$this$launch", SentryBaseEvent.JsonKeys.USER, "blockingRequiredActionsDeferred", "paymentsDeferred", "investmentOrdersDeferred", "suggestionRulesDeferred", "portfolioIdToGoalIdDeferred", "accountsDeferred", "applicationsDeferred", "requiredActionsDeferred", "blockingRequiredActions", "payments", "investmentOrders", "$this$launch", SentryBaseEvent.JsonKeys.USER, "blockingRequiredActionsDeferred", "paymentsDeferred", "investmentOrdersDeferred", "suggestionRulesDeferred", "portfolioIdToGoalIdDeferred", "accountsDeferred", "applicationsDeferred", "requiredActionsDeferred", "blockingRequiredActions", "payments", "investmentOrders", "suggestionRules", "$this$launch", SentryBaseEvent.JsonKeys.USER, "blockingRequiredActionsDeferred", "paymentsDeferred", "investmentOrdersDeferred", "suggestionRulesDeferred", "portfolioIdToGoalIdDeferred", "accountsDeferred", "applicationsDeferred", "requiredActionsDeferred", "blockingRequiredActions", "payments", "investmentOrders", "suggestionRules", "portfolioIdToGoalId", "$this$launch", SentryBaseEvent.JsonKeys.USER, "blockingRequiredActionsDeferred", "paymentsDeferred", "investmentOrdersDeferred", "suggestionRulesDeferred", "portfolioIdToGoalIdDeferred", "accountsDeferred", "applicationsDeferred", "requiredActionsDeferred", "blockingRequiredActions", "payments", "investmentOrders", "suggestionRules", "portfolioIdToGoalId", "this_$iv", g.h, "$i$f$fold", "$i$a$-fold-InvestmentsViewModel$fetchDashboardCards$1$accountResponses$1", "$this$launch", SentryBaseEvent.JsonKeys.USER, "blockingRequiredActionsDeferred", "paymentsDeferred", "investmentOrdersDeferred", "suggestionRulesDeferred", "portfolioIdToGoalIdDeferred", "accountsDeferred", "applicationsDeferred", "requiredActionsDeferred", "blockingRequiredActions", "payments", "investmentOrders", "suggestionRules", "portfolioIdToGoalId", "accountResponses", "$this$launch", SentryBaseEvent.JsonKeys.USER, "blockingRequiredActionsDeferred", "paymentsDeferred", "investmentOrdersDeferred", "suggestionRulesDeferred", "portfolioIdToGoalIdDeferred", "accountsDeferred", "applicationsDeferred", "requiredActionsDeferred", "blockingRequiredActions", "payments", "investmentOrders", "suggestionRules", "portfolioIdToGoalId", "accountResponses", "applications", "$this$launch", SentryBaseEvent.JsonKeys.USER, "blockingRequiredActionsDeferred", "paymentsDeferred", "investmentOrdersDeferred", "suggestionRulesDeferred", "portfolioIdToGoalIdDeferred", "accountsDeferred", "applicationsDeferred", "requiredActionsDeferred", "blockingRequiredActions", "payments", "investmentOrders", "suggestionRules", "portfolioIdToGoalId", "accountResponses", "applications", "requiredActions", "accounts", "asyncApiCallAfterLoading", "viewHoldersList", "investmentsDeferred", "activitiesDeferred", "hasAvailableCash", "hasPortfolios", "hasApplications", "emptyDashboard", "$this$launch", SentryBaseEvent.JsonKeys.USER, "blockingRequiredActionsDeferred", "paymentsDeferred", "investmentOrdersDeferred", "suggestionRulesDeferred", "portfolioIdToGoalIdDeferred", "accountsDeferred", "applicationsDeferred", "requiredActionsDeferred", "blockingRequiredActions", "payments", "investmentOrders", "suggestionRules", "portfolioIdToGoalId", "accountResponses", "applications", "requiredActions", "accounts", "asyncApiCallAfterLoading", "viewHoldersList", "investmentsDeferred", "activitiesDeferred", "hasAvailableCash", "hasPortfolios", "hasApplications", "emptyDashboard", "$this$launch", SentryBaseEvent.JsonKeys.USER, "blockingRequiredActionsDeferred", "paymentsDeferred", "investmentOrdersDeferred", "suggestionRulesDeferred", "portfolioIdToGoalIdDeferred", "accountsDeferred", "applicationsDeferred", "requiredActionsDeferred", "blockingRequiredActions", "payments", "investmentOrders", "suggestionRules", "portfolioIdToGoalId", "accountResponses", "applications", "requiredActions", "accounts", "asyncApiCallAfterLoading", "viewHoldersList", "hasAvailableCash", "hasPortfolios", "hasApplications", "emptyDashboard", "$this$launch", SentryBaseEvent.JsonKeys.USER, "blockingRequiredActionsDeferred", "paymentsDeferred", "investmentOrdersDeferred", "suggestionRulesDeferred", "portfolioIdToGoalIdDeferred", "accountsDeferred", "applicationsDeferred", "requiredActionsDeferred", "blockingRequiredActions", "payments", "investmentOrders", "suggestionRules", "portfolioIdToGoalId", "accountResponses", "applications", "requiredActions", "accounts", "asyncApiCallAfterLoading", "viewHoldersList", "investmentsDeferred", "activitiesDeferred", "hasAvailableCash", "hasPortfolios", "hasApplications", "emptyDashboard", "$this$launch", SentryBaseEvent.JsonKeys.USER, "blockingRequiredActionsDeferred", "paymentsDeferred", "investmentOrdersDeferred", "suggestionRulesDeferred", "portfolioIdToGoalIdDeferred", "accountsDeferred", "applicationsDeferred", "requiredActionsDeferred", "blockingRequiredActions", "payments", "investmentOrders", "suggestionRules", "portfolioIdToGoalId", "accountResponses", "applications", "requiredActions", "accounts", "asyncApiCallAfterLoading", "viewHoldersList", "investmentsDeferred", "activitiesDeferred", "hasAvailableCash", "hasPortfolios", "hasApplications", "emptyDashboard", "$this$launch", SentryBaseEvent.JsonKeys.USER, "blockingRequiredActionsDeferred", "paymentsDeferred", "investmentOrdersDeferred", "suggestionRulesDeferred", "portfolioIdToGoalIdDeferred", "accountsDeferred", "applicationsDeferred", "requiredActionsDeferred", "blockingRequiredActions", "payments", "investmentOrders", "suggestionRules", "portfolioIdToGoalId", "accountResponses", "applications", "requiredActions", "accounts", "asyncApiCallAfterLoading", "viewHoldersList", "hasAvailableCash", "hasPortfolios", "hasApplications", "emptyDashboard", "$this$launch", SentryBaseEvent.JsonKeys.USER, "blockingRequiredActionsDeferred", "paymentsDeferred", "investmentOrdersDeferred", "suggestionRulesDeferred", "portfolioIdToGoalIdDeferred", "accountsDeferred", "applicationsDeferred", "requiredActionsDeferred", "blockingRequiredActions", "payments", "investmentOrders", "suggestionRules", "portfolioIdToGoalId", "accountResponses", "applications", "requiredActions", "accounts", "asyncApiCallAfterLoading", "viewHoldersList", "hasAvailableCash", "hasPortfolios", "hasApplications", "emptyDashboard"}, s = {"L$0", "L$0", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "I$0", "Z$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "I$0", "Z$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "I$0", "Z$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "I$0", "Z$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "I$0", "Z$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "I$0", "Z$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "I$0", "Z$0", "I$1", "I$2"})
/* loaded from: classes10.dex */
public final class InvestmentsViewModel$fetchDashboardCards$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    private /* synthetic */ Object L$0;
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
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* compiled from: InvestmentsViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InvestmentsViewModel.DashboardStatus.values().length];
            try {
                iArr[InvestmentsViewModel.DashboardStatus.HardLockDuePersonalDetailsUpdates.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InvestmentsViewModel.DashboardStatus.SuitabilityAssessmentReview.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InvestmentsViewModel.DashboardStatus.Empty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InvestmentsViewModel.DashboardStatus.Default.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$fetchDashboardCards$1(InvestmentsViewModel investmentsViewModel, Continuation<? super InvestmentsViewModel$fetchDashboardCards$1> continuation) {
        super(2, continuation);
        this.this$0 = investmentsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InvestmentsViewModel$fetchDashboardCards$1 investmentsViewModel$fetchDashboardCards$1 = new InvestmentsViewModel$fetchDashboardCards$1(this.this$0, continuation);
        investmentsViewModel$fetchDashboardCards$1.L$0 = obj;
        return investmentsViewModel$fetchDashboardCards$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvestmentsViewModel$fetchDashboardCards$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x11a2, code lost:
    
        if (r8.emit(new com.moneyfarm.domain.entities.LiveDataResult.Success(r7), r53) != r15) goto L159;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0a55  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0a28  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x096e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x11d2  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0955  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x08b3  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x082b  */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x07fa  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0724  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x126d  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x10fe  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0ddd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0c0e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0d22  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0c11  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0fdd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0a53  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0a89  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0b44  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x1018  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0a93  */
    /* JADX WARN: Type inference failed for: r10v65, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v72, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v58, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        UserDataSource userDataSource;
        Object user;
        Either either;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        UserEntity userEntity;
        Deferred async$default;
        Deferred async$default2;
        Deferred async$default3;
        Deferred async$default4;
        Deferred async$default5;
        Deferred async$default6;
        Deferred async$default7;
        Deferred deferred;
        Deferred async$default8;
        Object await;
        Deferred deferred2;
        Deferred deferred3;
        Deferred deferred4;
        List list;
        Object await2;
        Deferred deferred5;
        UserEntity userEntity2;
        Deferred deferred6;
        Deferred deferred7;
        Deferred deferred8;
        Deferred deferred9;
        Deferred deferred10;
        Deferred deferred11;
        Deferred deferred12;
        Object await3;
        UserEntity userEntity3;
        List list2;
        Object await4;
        UserEntity userEntity4;
        Deferred deferred13;
        Deferred deferred14;
        Deferred deferred15;
        Deferred deferred16;
        List list3;
        Deferred deferred17;
        Deferred deferred18;
        List list4;
        List list5;
        Deferred deferred19;
        Deferred deferred20;
        Deferred deferred21;
        Object await5;
        Deferred deferred22;
        Map map;
        Deferred deferred23;
        Deferred deferred24;
        Object await6;
        List list6;
        Map map2;
        Deferred deferred25;
        List list7;
        Deferred deferred26;
        Deferred deferred27;
        List list8;
        Map map3;
        UserEntity userEntity5;
        Deferred deferred28;
        Deferred deferred29;
        Either either2;
        MutableStateFlow mutableStateFlow4;
        List list9;
        Object await7;
        Deferred deferred30;
        Deferred deferred31;
        Deferred deferred32;
        Deferred deferred33;
        Deferred deferred34;
        List list10;
        List list11;
        List list12;
        Map map4;
        Map map5;
        UserEntity userEntity6;
        Object await8;
        Deferred deferred35;
        Deferred deferred36;
        Deferred deferred37;
        UserEntity userEntity7;
        Deferred deferred38;
        List list13;
        List list14;
        List list15;
        List<AccountEntity> accounts;
        Deferred deferred39;
        int i;
        Deferred deferred40;
        Deferred deferred41;
        Deferred deferred42;
        int i2;
        Deferred deferred43;
        Object obj2;
        int i3;
        InvestmentsViewModel.DashboardStatus dashboardStatus;
        ArrayList arrayList;
        InvestmentsViewModel.DashboardStatus dashboardStatus2;
        int i4;
        List list16;
        List list17;
        Map map6;
        Map map7;
        List list18;
        List<AccountEntity> list19;
        List list20;
        UserEntity userEntity8;
        Object obj3;
        int i5;
        int i6;
        List addHeader;
        boolean addGeneralPersonalDetailsUpdate;
        List list21;
        UserEntity userEntity9;
        int i7;
        boolean z;
        int i8;
        List list22;
        List list23;
        List list24;
        List<AccountEntity> list25;
        List list26;
        Map map8;
        List list27;
        boolean addSustainabilityAssessment;
        List addHeader2;
        Map map9;
        List list28;
        Deferred async$default9;
        Deferred async$default10;
        UserEntity userEntity10;
        List<AccountEntity> list29;
        List list30;
        Deferred deferred44;
        List list31;
        List list32;
        List list33;
        Deferred deferred45;
        List list34;
        CoroutineScope coroutineScope;
        UserEntity userEntity11;
        Object fetchInAppCuratedContents;
        Object obj4;
        UserEntity userEntity12;
        Map map10;
        Map map11;
        List list35;
        List<AccountEntity> list36;
        int i9;
        boolean z2;
        int i10;
        ArrayList arrayList2;
        InvestmentsViewModel investmentsViewModel;
        List list37;
        List list38;
        Deferred deferred46;
        Deferred deferred47;
        Deferred deferred48;
        Deferred deferred49;
        Deferred deferred50;
        int i11;
        List list39;
        List list40;
        List list41;
        ArrayList arrayList3;
        Deferred deferred51;
        Deferred deferred52;
        List list42;
        Deferred deferred53;
        List<AccountEntity> list43;
        Object await9;
        InvestmentsViewModel investmentsViewModel2;
        List list44;
        UserEntity userEntity13;
        List list45;
        List addHeader3;
        List list46;
        ArrayList arrayList4;
        List list47;
        Object obj5;
        int i12;
        Deferred async$default11;
        Deferred async$default12;
        CoroutineScope coroutineScope2;
        Object await10;
        List list48;
        List list49;
        List list50;
        List<AccountEntity> list51;
        List list52;
        Map map12;
        Deferred deferred54;
        Deferred deferred55;
        Deferred deferred56;
        Deferred deferred57;
        UserEntity userEntity14;
        Deferred deferred58;
        List list53;
        Object await11;
        List list54;
        InvestmentsViewModel investmentsViewModel3;
        List<AccountEntity> list55;
        List list56;
        Map map13;
        Deferred deferred59;
        Deferred deferred60;
        UserEntity userEntity15;
        List list57;
        List list58;
        UserEntity userEntity16;
        List<AccountEntity> list59;
        List list60;
        List list61;
        Deferred deferred61;
        MutableStateFlow mutableStateFlow5;
        CoroutineScope coroutineScope3;
        Deferred async$default13;
        CoroutineScope coroutineScope4 = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                mutableStateFlow = this.this$0.mDashboardCardsFlow;
                this.L$0 = coroutineScope4;
                this.label = 1;
                if (mutableStateFlow.emit(new LiveDataResult.Loading(true, null, 2, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                userDataSource = this.this$0.userDataSource;
                this.L$0 = coroutineScope4;
                this.label = 2;
                user = userDataSource.getUser(this);
                if (user == coroutine_suspended) {
                    return coroutine_suspended;
                }
                either = (Either) user;
                InvestmentsViewModel investmentsViewModel4 = this.this$0;
                if (!(either instanceof Either.Right)) {
                    if (!(either instanceof Either.Left)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either).getValue();
                    mutableStateFlow2 = investmentsViewModel4.mDashboardCardsFlow;
                    LiveDataResult.Failure failure = new LiveDataResult.Failure(mfErrorEntity);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope4);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(either);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 4;
                    if (mutableStateFlow2.emit(failure, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                UserEntity userEntity17 = (UserEntity) ((Either.Right) either).getValue();
                mutableStateFlow3 = investmentsViewModel4._userPackageFlow;
                UserEntity.CustomerPackage customerPackage = userEntity17.getCustomerPackage();
                this.L$0 = coroutineScope4;
                this.L$1 = SpillingKt.nullOutSpilledVariable(either);
                this.L$2 = userEntity17;
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 3;
                if (mutableStateFlow3.emit(customerPackage, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                userEntity = userEntity17;
                async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$blockingRequiredActionsDeferred$1(this.this$0, null), 3, null);
                async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$paymentsDeferred$1(this.this$0, null), 3, null);
                async$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$investmentOrdersDeferred$1(this.this$0, null), 3, null);
                async$default4 = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$suggestionRulesDeferred$1(this.this$0, userEntity, null), 3, null);
                async$default5 = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$portfolioIdToGoalIdDeferred$1(this.this$0, null), 3, null);
                async$default6 = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$accountsDeferred$1(this.this$0, null), 3, null);
                async$default7 = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$applicationsDeferred$1(this.this$0, null), 3, null);
                deferred = async$default7;
                async$default8 = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$requiredActionsDeferred$1(this.this$0, null), 3, null);
                this.L$0 = coroutineScope4;
                this.L$1 = userEntity;
                this.L$2 = SpillingKt.nullOutSpilledVariable(async$default);
                this.L$3 = async$default2;
                this.L$4 = async$default3;
                this.L$5 = async$default4;
                this.L$6 = async$default5;
                this.L$7 = async$default6;
                this.L$8 = deferred;
                this.L$9 = async$default8;
                this.label = 5;
                await = async$default.await(this);
                if (await != coroutine_suspended) {
                    return coroutine_suspended;
                }
                deferred2 = async$default4;
                deferred3 = async$default5;
                deferred4 = async$default6;
                list = (List) await;
                this.L$0 = coroutineScope4;
                this.L$1 = userEntity;
                this.L$2 = SpillingKt.nullOutSpilledVariable(async$default);
                this.L$3 = SpillingKt.nullOutSpilledVariable(async$default2);
                this.L$4 = async$default3;
                this.L$5 = deferred2;
                this.L$6 = deferred3;
                this.L$7 = deferred4;
                this.L$8 = deferred;
                this.L$9 = async$default8;
                this.L$10 = list;
                this.label = 6;
                await2 = async$default2.await(this);
                if (await2 != coroutine_suspended) {
                    return coroutine_suspended;
                }
                Deferred deferred62 = deferred4;
                deferred5 = async$default8;
                userEntity2 = userEntity;
                deferred6 = async$default2;
                deferred7 = deferred2;
                deferred8 = deferred62;
                Deferred deferred63 = deferred;
                deferred9 = deferred3;
                deferred10 = deferred63;
                Deferred deferred64 = async$default3;
                deferred11 = async$default;
                deferred12 = deferred64;
                List list62 = (List) await2;
                this.L$0 = coroutineScope4;
                this.L$1 = userEntity2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred11);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred6);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred12);
                this.L$5 = deferred7;
                this.L$6 = deferred9;
                this.L$7 = deferred8;
                this.L$8 = deferred10;
                this.L$9 = deferred5;
                this.L$10 = list;
                this.L$11 = list62;
                this.label = 7;
                await3 = deferred12.await(this);
                if (await3 != coroutine_suspended) {
                    return coroutine_suspended;
                }
                userEntity3 = userEntity2;
                list2 = list62;
                List list63 = (List) await3;
                this.L$0 = coroutineScope4;
                this.L$1 = userEntity3;
                Deferred deferred65 = deferred12;
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred11);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred6);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred65);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred7);
                this.L$6 = deferred9;
                this.L$7 = deferred8;
                this.L$8 = deferred10;
                this.L$9 = deferred5;
                this.L$10 = list;
                this.L$11 = list2;
                this.L$12 = list63;
                this.label = 8;
                await4 = deferred7.await(this);
                if (await4 != coroutine_suspended) {
                    return coroutine_suspended;
                }
                userEntity4 = userEntity3;
                deferred13 = deferred6;
                deferred14 = deferred7;
                deferred15 = deferred8;
                deferred16 = deferred5;
                list3 = list2;
                deferred17 = deferred9;
                deferred18 = deferred10;
                list4 = list;
                list5 = list63;
                deferred19 = deferred11;
                deferred20 = deferred65;
                Map map14 = (Map) await4;
                Deferred deferred66 = deferred14;
                this.L$0 = coroutineScope4;
                this.L$1 = userEntity4;
                deferred21 = deferred20;
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred19);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred13);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred66);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred17);
                this.L$7 = deferred15;
                this.L$8 = deferred18;
                this.L$9 = deferred16;
                this.L$10 = list4;
                this.L$11 = list3;
                this.L$12 = list5;
                this.L$13 = map14;
                this.label = 9;
                await5 = deferred17.await(this);
                if (await5 != coroutine_suspended) {
                    return coroutine_suspended;
                }
                deferred22 = deferred17;
                map = map14;
                deferred23 = deferred66;
                Map map15 = (Map) await5;
                Deferred deferred67 = deferred22;
                this.L$0 = coroutineScope4;
                this.L$1 = userEntity4;
                deferred24 = deferred23;
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred19);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred13);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred67);
                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred15);
                this.L$8 = deferred18;
                this.L$9 = deferred16;
                this.L$10 = list4;
                this.L$11 = list3;
                this.L$12 = list5;
                this.L$13 = map;
                this.L$14 = map15;
                this.label = 10;
                await6 = deferred15.await(this);
                if (await6 != coroutine_suspended) {
                    return coroutine_suspended;
                }
                List list64 = list4;
                list6 = list5;
                map2 = map15;
                deferred25 = deferred18;
                list7 = list64;
                deferred26 = deferred15;
                deferred27 = deferred16;
                list8 = list3;
                map3 = map;
                userEntity5 = userEntity4;
                deferred28 = deferred13;
                deferred29 = deferred67;
                either2 = (Either) await6;
                Deferred deferred68 = deferred26;
                InvestmentsViewModel investmentsViewModel5 = this.this$0;
                if (either2 instanceof Either.Right) {
                    UserEntity userEntity18 = userEntity5;
                    if (!(either2 instanceof Either.Left)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    MfErrorEntity mfErrorEntity2 = (MfErrorEntity) ((Either.Left) either2).getValue();
                    mutableStateFlow4 = investmentsViewModel5.mDashboardCardsFlow;
                    LiveDataResult.Failure failure2 = new LiveDataResult.Failure(mfErrorEntity2);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope4);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity18);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred19);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(deferred28);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(deferred29);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(deferred68);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(deferred25);
                    this.L$9 = SpillingKt.nullOutSpilledVariable(deferred27);
                    this.L$10 = SpillingKt.nullOutSpilledVariable(list7);
                    this.L$11 = SpillingKt.nullOutSpilledVariable(list8);
                    this.L$12 = SpillingKt.nullOutSpilledVariable(list6);
                    this.L$13 = SpillingKt.nullOutSpilledVariable(map3);
                    this.L$14 = SpillingKt.nullOutSpilledVariable(map2);
                    this.L$15 = SpillingKt.nullOutSpilledVariable(either2);
                    this.L$16 = SpillingKt.nullOutSpilledVariable(mfErrorEntity2);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 11;
                    if (mutableStateFlow4.emit(failure2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                list9 = (List) ((Either.Right) either2).getValue();
                this.L$0 = coroutineScope4;
                this.L$1 = userEntity5;
                UserEntity userEntity19 = userEntity5;
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred19);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred28);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred29);
                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred68);
                this.L$8 = SpillingKt.nullOutSpilledVariable(deferred25);
                this.L$9 = deferred27;
                this.L$10 = list7;
                this.L$11 = list8;
                this.L$12 = list6;
                this.L$13 = map3;
                this.L$14 = map2;
                this.L$15 = list9;
                this.label = 12;
                await7 = deferred25.await(this);
                if (await7 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                deferred30 = deferred25;
                deferred31 = deferred28;
                deferred32 = deferred27;
                deferred33 = deferred29;
                deferred34 = deferred68;
                list10 = list7;
                list11 = list8;
                list12 = list6;
                map4 = map3;
                map5 = map2;
                userEntity6 = userEntity19;
                List list65 = (List) await7;
                Deferred deferred69 = deferred30;
                this.L$0 = coroutineScope4;
                this.L$1 = userEntity6;
                UserEntity userEntity20 = userEntity6;
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred19);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred31);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred33);
                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred34);
                this.L$8 = SpillingKt.nullOutSpilledVariable(deferred69);
                this.L$9 = SpillingKt.nullOutSpilledVariable(deferred32);
                this.L$10 = list10;
                this.L$11 = list11;
                this.L$12 = list12;
                this.L$13 = map4;
                this.L$14 = map5;
                this.L$15 = list9;
                this.L$16 = list65;
                this.label = 13;
                await8 = deferred32.await(this);
                if (await8 != coroutine_suspended) {
                    return coroutine_suspended;
                }
                deferred35 = deferred32;
                deferred36 = deferred24;
                deferred37 = deferred31;
                userEntity7 = userEntity20;
                deferred38 = deferred69;
                obj = await8;
                list13 = list65;
                list14 = list11;
                list15 = (List) obj;
                List list66 = list10;
                accounts = isNotAttached.getAccounts(list9);
                deferred39 = deferred38;
                i = userEntity7.getFinancialInfo().getAvailableCash().doubleValue() <= 0.0d ? 1 : 0;
                deferred40 = deferred35;
                boolean hasPortfolios = isNotAttached.hasPortfolios(accounts);
                boolean isEmpty = list13.isEmpty();
                deferred41 = deferred34;
                int i13 = !isEmpty ? 1 : 0;
                if (userEntity7.getFinancialInfo().getNetContribution().doubleValue() <= 0.0d || hasPortfolios || !isEmpty) {
                    deferred42 = deferred19;
                    i2 = 0;
                } else {
                    deferred42 = deferred19;
                    i2 = 1;
                }
                deferred43 = deferred33;
                InvestmentsViewModel investmentsViewModel6 = this.this$0;
                if (i2 == 0) {
                    dashboardStatus = InvestmentsViewModel.DashboardStatus.Empty;
                    obj2 = coroutine_suspended;
                    i3 = i2;
                } else {
                    obj2 = coroutine_suspended;
                    List<RequiredActionEntity> list67 = list66;
                    i3 = i2;
                    boolean z3 = list67 instanceof Collection;
                    if (!z3 || !list67.isEmpty()) {
                        for (RequiredActionEntity requiredActionEntity : list67) {
                            List list68 = list67;
                            boolean z4 = z3;
                            if (requiredActionEntity.getClaimType() != RequiredActionEntity.ClaimType.Required || Intrinsics.areEqual(requiredActionEntity.getResourceId(), RequiredActionEntity.ResourceId.SuitabilityAssessmentReview.INSTANCE) || Intrinsics.areEqual(requiredActionEntity.getResourceId(), RequiredActionEntity.ResourceId.W8BenForm.INSTANCE)) {
                                list67 = list68;
                                z3 = z4;
                            } else {
                                dashboardStatus = InvestmentsViewModel.DashboardStatus.HardLockDuePersonalDetailsUpdates;
                            }
                        }
                    }
                    List list69 = list67;
                    if (!z3 || !list69.isEmpty()) {
                        Iterator it = list69.iterator();
                        while (it.hasNext()) {
                            Iterator it2 = it;
                            if (Intrinsics.areEqual(((RequiredActionEntity) it.next()).getResourceId(), RequiredActionEntity.ResourceId.SuitabilityAssessmentReview.INSTANCE)) {
                                dashboardStatus = InvestmentsViewModel.DashboardStatus.SuitabilityAssessmentReview;
                            } else {
                                it = it2;
                            }
                        }
                    }
                    dashboardStatus = InvestmentsViewModel.DashboardStatus.Default;
                }
                investmentsViewModel6.mDashboardStatus = dashboardStatus;
                arrayList = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                dashboardStatus2 = this.this$0.mDashboardStatus;
                i4 = WhenMappings.$EnumSwitchMapping$0[dashboardStatus2.ordinal()];
                if (i4 != 1) {
                    list16 = list14;
                    list17 = list13;
                    map6 = map5;
                    map7 = map4;
                    list18 = list12;
                    list19 = accounts;
                    list20 = list9;
                    userEntity8 = userEntity7;
                    obj3 = obj2;
                    i5 = i3;
                    i6 = i13;
                    this.this$0.addRequiredActions(arrayList5, list15);
                    addHeader = this.this$0.addHeader(arrayList5, userEntity8, null, null);
                    arrayList.addAll(addHeader);
                    this.this$0.addInvestibleCash(arrayList5, userEntity8);
                    this.this$0.addNotifications(arrayList5, userEntity8);
                    addGeneralPersonalDetailsUpdate = this.this$0.addGeneralPersonalDetailsUpdate(arrayList5);
                    Boxing.boxBoolean(addGeneralPersonalDetailsUpdate);
                } else {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            List list70 = list14;
                            List list71 = list13;
                            obj3 = obj2;
                            UserEntity userEntity21 = userEntity7;
                            this.this$0.addRequiredActions(arrayList5, list15);
                            addHeader2 = this.this$0.addHeader(arrayList5, userEntity21, accounts, list71);
                            arrayList.addAll(addHeader2);
                            this.this$0.addInvestibleCash(arrayList5, userEntity21);
                            this.this$0.addAccountsWarning(arrayList5, isNotAttached.hasErrors(list9));
                            this.this$0.addNotifications(arrayList5, userEntity21);
                            map9 = map5;
                            map7 = map4;
                            InvestmentsViewModel$fetchDashboardCards$1$investmentsDeferred$1 investmentsViewModel$fetchDashboardCards$1$investmentsDeferred$1 = new InvestmentsViewModel$fetchDashboardCards$1$investmentsDeferred$1(this.this$0, arrayList5, userEntity7, accounts, list70, map7, map9, list71, null);
                            UserEntity userEntity22 = userEntity7;
                            list28 = list12;
                            List list72 = list9;
                            coroutineScope4 = coroutineScope4;
                            i5 = i3;
                            async$default9 = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, investmentsViewModel$fetchDashboardCards$1$investmentsDeferred$1, 3, null);
                            async$default10 = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$activitiesDeferred$1(this.this$0, null), 3, null);
                            this.L$0 = coroutineScope4;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity22);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred42);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred37);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(deferred36);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(deferred43);
                            this.L$7 = SpillingKt.nullOutSpilledVariable(deferred41);
                            this.L$8 = SpillingKt.nullOutSpilledVariable(deferred39);
                            this.L$9 = SpillingKt.nullOutSpilledVariable(deferred40);
                            this.L$10 = SpillingKt.nullOutSpilledVariable(list66);
                            this.L$11 = SpillingKt.nullOutSpilledVariable(list70);
                            this.L$12 = SpillingKt.nullOutSpilledVariable(list28);
                            this.L$13 = SpillingKt.nullOutSpilledVariable(map7);
                            this.L$14 = SpillingKt.nullOutSpilledVariable(map9);
                            this.L$15 = SpillingKt.nullOutSpilledVariable(list72);
                            this.L$16 = SpillingKt.nullOutSpilledVariable(list71);
                            this.L$17 = SpillingKt.nullOutSpilledVariable(list15);
                            this.L$18 = SpillingKt.nullOutSpilledVariable(accounts);
                            this.L$19 = arrayList;
                            this.L$20 = arrayList5;
                            this.L$21 = SpillingKt.nullOutSpilledVariable(async$default9);
                            this.L$22 = async$default10;
                            this.I$0 = i;
                            this.Z$0 = hasPortfolios;
                            this.I$1 = i13;
                            this.I$2 = i5;
                            this.label = 14;
                            if (async$default9.await(this) != obj3) {
                                list21 = list66;
                                userEntity10 = userEntity22;
                                i7 = i;
                                z = hasPortfolios;
                                list29 = accounts;
                                list26 = list70;
                                list30 = arrayList;
                                deferred44 = async$default10;
                                list31 = list15;
                                list32 = arrayList5;
                                list33 = list72;
                                deferred45 = async$default9;
                                i8 = i13;
                                list34 = list71;
                                InvestmentsViewModel investmentsViewModel7 = this.this$0;
                                this.L$0 = coroutineScope4;
                                list43 = list29;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity10);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred42);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred37);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred36);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred43);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred41);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(deferred39);
                                this.L$9 = SpillingKt.nullOutSpilledVariable(deferred40);
                                this.L$10 = SpillingKt.nullOutSpilledVariable(list21);
                                this.L$11 = SpillingKt.nullOutSpilledVariable(list26);
                                this.L$12 = SpillingKt.nullOutSpilledVariable(list28);
                                this.L$13 = SpillingKt.nullOutSpilledVariable(map7);
                                this.L$14 = SpillingKt.nullOutSpilledVariable(map9);
                                this.L$15 = SpillingKt.nullOutSpilledVariable(list33);
                                this.L$16 = SpillingKt.nullOutSpilledVariable(list34);
                                this.L$17 = SpillingKt.nullOutSpilledVariable(list31);
                                this.L$18 = SpillingKt.nullOutSpilledVariable(list43);
                                this.L$19 = list30;
                                this.L$20 = list32;
                                this.L$21 = SpillingKt.nullOutSpilledVariable(deferred45);
                                this.L$22 = SpillingKt.nullOutSpilledVariable(deferred44);
                                this.L$23 = investmentsViewModel7;
                                this.L$24 = list32;
                                this.I$0 = i7;
                                this.Z$0 = z;
                                this.I$1 = i8;
                                this.I$2 = i5;
                                this.label = 15;
                                await9 = deferred44.await(this);
                                if (await9 != obj3) {
                                    investmentsViewModel2 = investmentsViewModel7;
                                    list44 = list30;
                                    userEntity13 = userEntity10;
                                    list45 = list32;
                                    investmentsViewModel2.addActivities(list32, (List) await9);
                                    Unit unit = Unit.INSTANCE;
                                    userEntity9 = userEntity13;
                                    list22 = list45;
                                    arrayList = list44;
                                    list15 = list31;
                                    list27 = list34;
                                    list24 = list33;
                                    list23 = list28;
                                    list25 = list43;
                                    map8 = map9;
                                    list58 = list15;
                                    this.L$0 = coroutineScope4;
                                    List<AccountEntity> list73 = list25;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity9);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred42);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(deferred37);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(deferred36);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(deferred43);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(deferred41);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(deferred39);
                                    this.L$9 = SpillingKt.nullOutSpilledVariable(deferred40);
                                    this.L$10 = SpillingKt.nullOutSpilledVariable(list21);
                                    this.L$11 = SpillingKt.nullOutSpilledVariable(list26);
                                    this.L$12 = SpillingKt.nullOutSpilledVariable(list23);
                                    this.L$13 = SpillingKt.nullOutSpilledVariable(map7);
                                    this.L$14 = SpillingKt.nullOutSpilledVariable(map8);
                                    this.L$15 = SpillingKt.nullOutSpilledVariable(list24);
                                    this.L$16 = SpillingKt.nullOutSpilledVariable(list27);
                                    this.L$17 = SpillingKt.nullOutSpilledVariable(list58);
                                    this.L$18 = SpillingKt.nullOutSpilledVariable(list73);
                                    this.L$19 = arrayList;
                                    this.L$20 = list22;
                                    this.L$21 = null;
                                    this.L$22 = null;
                                    this.L$23 = null;
                                    this.L$24 = null;
                                    this.I$0 = i7;
                                    this.Z$0 = z;
                                    this.I$1 = i8;
                                    this.I$2 = i5;
                                    this.label = 19;
                                    if (this.this$0.fetchThematicInvestmentThreshold(this) != obj3) {
                                    }
                                }
                            }
                            return obj3;
                        }
                        if (i4 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        InvestmentsViewModel investmentsViewModel8 = this.this$0;
                        this.L$0 = coroutineScope4;
                        coroutineScope = coroutineScope4;
                        userEntity11 = userEntity7;
                        this.L$1 = userEntity11;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred42);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred37);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred36);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred43);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(deferred41);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(deferred39);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(deferred40);
                        this.L$10 = SpillingKt.nullOutSpilledVariable(list66);
                        this.L$11 = list14;
                        this.L$12 = SpillingKt.nullOutSpilledVariable(list12);
                        this.L$13 = map4;
                        this.L$14 = map5;
                        this.L$15 = list9;
                        this.L$16 = list13;
                        this.L$17 = list15;
                        this.L$18 = accounts;
                        this.L$19 = arrayList;
                        this.L$20 = arrayList5;
                        this.L$21 = investmentsViewModel8;
                        this.L$22 = arrayList5;
                        this.L$23 = userEntity11;
                        this.L$24 = list13;
                        this.L$25 = accounts;
                        this.L$26 = list12;
                        this.I$0 = i;
                        this.Z$0 = hasPortfolios;
                        this.I$1 = i13;
                        List list74 = list14;
                        this.I$2 = i3;
                        this.I$3 = i;
                        this.label = 16;
                        fetchInAppCuratedContents = investmentsViewModel8.fetchInAppCuratedContents(this);
                        List list75 = list13;
                        obj4 = obj2;
                        if (fetchInAppCuratedContents == obj4) {
                            return obj4;
                        }
                        userEntity12 = userEntity11;
                        map10 = map5;
                        map11 = map4;
                        list35 = list12;
                        list36 = accounts;
                        i9 = i;
                        z2 = hasPortfolios;
                        i10 = i13;
                        arrayList2 = arrayList5;
                        investmentsViewModel = investmentsViewModel8;
                        list37 = list74;
                        list38 = list75;
                        deferred46 = deferred36;
                        deferred47 = deferred39;
                        deferred48 = deferred40;
                        deferred49 = deferred41;
                        deferred50 = deferred42;
                        i11 = i3;
                        list39 = list66;
                        list40 = arrayList;
                        obj = fetchInAppCuratedContents;
                        list41 = list35;
                        arrayList3 = arrayList2;
                        deferred51 = deferred21;
                        deferred52 = deferred37;
                        list42 = list38;
                        deferred53 = deferred43;
                        investmentsViewModel.addScrollableComponentBanner(arrayList2, i == 0, userEntity12, list38, list36, list35, (List) obj);
                        this.this$0.addRequiredActions(arrayList3, list15);
                        addHeader3 = this.this$0.addHeader(arrayList3, userEntity11, accounts, list42);
                        list40.addAll(addHeader3);
                        this.this$0.addInvestibleCash(arrayList3, userEntity11);
                        list46 = list42;
                        this.this$0.addAccountsWarning(arrayList3, isNotAttached.hasErrors(list9));
                        this.this$0.addNotifications(arrayList3, userEntity11);
                        UserEntity userEntity23 = userEntity11;
                        ArrayList arrayList6 = arrayList3;
                        List<AccountEntity> list76 = accounts;
                        arrayList4 = arrayList6;
                        boolean z5 = z2;
                        List list77 = list40;
                        list47 = list15;
                        List list78 = list9;
                        obj5 = obj4;
                        i12 = i10;
                        CoroutineScope coroutineScope5 = coroutineScope;
                        async$default11 = BuildersKt__Builders_commonKt.async$default(coroutineScope5, null, null, new InvestmentsViewModel$fetchDashboardCards$1$investmentsDeferred$2(this.this$0, arrayList6, userEntity23, list76, list37, map11, map10, list46, null), 3, null);
                        async$default12 = BuildersKt__Builders_commonKt.async$default(coroutineScope5, null, null, new InvestmentsViewModel$fetchDashboardCards$1$activitiesDeferred$2(this.this$0, null), 3, null);
                        coroutineScope2 = coroutineScope5;
                        this.L$0 = coroutineScope2;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity23);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred50);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred52);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred51);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred46);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred53);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(deferred49);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(deferred47);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(deferred48);
                        this.L$10 = SpillingKt.nullOutSpilledVariable(list39);
                        this.L$11 = SpillingKt.nullOutSpilledVariable(list37);
                        this.L$12 = SpillingKt.nullOutSpilledVariable(list41);
                        this.L$13 = SpillingKt.nullOutSpilledVariable(map11);
                        this.L$14 = SpillingKt.nullOutSpilledVariable(map10);
                        this.L$15 = SpillingKt.nullOutSpilledVariable(list78);
                        this.L$16 = SpillingKt.nullOutSpilledVariable(list46);
                        this.L$17 = SpillingKt.nullOutSpilledVariable(list47);
                        this.L$18 = SpillingKt.nullOutSpilledVariable(list76);
                        this.L$19 = list77;
                        this.L$20 = arrayList4;
                        this.L$21 = SpillingKt.nullOutSpilledVariable(async$default11);
                        this.L$22 = async$default12;
                        this.L$23 = list77;
                        this.L$24 = null;
                        this.L$25 = null;
                        this.L$26 = null;
                        int i14 = i9;
                        this.I$0 = i14;
                        this.Z$0 = z5;
                        this.I$1 = i12;
                        this.I$2 = i11;
                        this.label = 17;
                        await10 = async$default11.await(this);
                        if (await10 != obj5) {
                            list48 = list78;
                            i7 = i14;
                            list49 = list77;
                            list50 = list39;
                            list51 = list76;
                            list52 = list37;
                            map12 = map11;
                            deferred54 = deferred47;
                            deferred55 = deferred50;
                            deferred56 = async$default11;
                            z = z5;
                            deferred57 = async$default12;
                            userEntity14 = userEntity23;
                            deferred58 = deferred48;
                            list53 = list49;
                            list49.addAll((Collection) await10);
                            InvestmentsViewModel investmentsViewModel9 = this.this$0;
                            this.L$0 = coroutineScope2;
                            UserEntity userEntity24 = userEntity14;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity24);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred55);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred52);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(deferred51);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(deferred46);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(deferred53);
                            this.L$7 = SpillingKt.nullOutSpilledVariable(deferred49);
                            this.L$8 = SpillingKt.nullOutSpilledVariable(deferred54);
                            this.L$9 = SpillingKt.nullOutSpilledVariable(deferred58);
                            this.L$10 = SpillingKt.nullOutSpilledVariable(list50);
                            this.L$11 = SpillingKt.nullOutSpilledVariable(list52);
                            this.L$12 = SpillingKt.nullOutSpilledVariable(list41);
                            this.L$13 = SpillingKt.nullOutSpilledVariable(map12);
                            this.L$14 = SpillingKt.nullOutSpilledVariable(map10);
                            this.L$15 = SpillingKt.nullOutSpilledVariable(list48);
                            this.L$16 = SpillingKt.nullOutSpilledVariable(list46);
                            this.L$17 = SpillingKt.nullOutSpilledVariable(list47);
                            this.L$18 = SpillingKt.nullOutSpilledVariable(list51);
                            this.L$19 = list53;
                            this.L$20 = arrayList4;
                            this.L$21 = SpillingKt.nullOutSpilledVariable(deferred56);
                            this.L$22 = SpillingKt.nullOutSpilledVariable(deferred57);
                            this.L$23 = investmentsViewModel9;
                            this.L$24 = arrayList4;
                            this.I$0 = i7;
                            this.Z$0 = z;
                            this.I$1 = i12;
                            this.I$2 = i11;
                            this.label = 18;
                            await11 = deferred57.await(this);
                            if (await11 != obj5) {
                                list54 = arrayList4;
                                investmentsViewModel3 = investmentsViewModel9;
                                list55 = list51;
                                list56 = list47;
                                map13 = map12;
                                list26 = list52;
                                list21 = list50;
                                deferred59 = deferred58;
                                deferred60 = deferred54;
                                userEntity15 = userEntity24;
                                list57 = list54;
                                investmentsViewModel3.addActivities(list54, (List) await11);
                                Unit unit2 = Unit.INSTANCE;
                                Deferred deferred70 = deferred52;
                                deferred39 = deferred60;
                                deferred37 = deferred70;
                                userEntity9 = userEntity15;
                                list22 = list57;
                                coroutineScope4 = coroutineScope2;
                                i8 = i12;
                                arrayList = list53;
                                list15 = list56;
                                list23 = list41;
                                i5 = i11;
                                list24 = list48;
                                deferred40 = deferred59;
                                map8 = map10;
                                deferred42 = deferred55;
                                deferred41 = deferred49;
                                deferred43 = deferred53;
                                deferred21 = deferred51;
                                obj3 = obj5;
                                list25 = list55;
                                map7 = map13;
                                list27 = list46;
                                deferred36 = deferred46;
                                list58 = list15;
                                this.L$0 = coroutineScope4;
                                List<AccountEntity> list732 = list25;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity9);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred42);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred37);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred36);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred43);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred41);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(deferred39);
                                this.L$9 = SpillingKt.nullOutSpilledVariable(deferred40);
                                this.L$10 = SpillingKt.nullOutSpilledVariable(list21);
                                this.L$11 = SpillingKt.nullOutSpilledVariable(list26);
                                this.L$12 = SpillingKt.nullOutSpilledVariable(list23);
                                this.L$13 = SpillingKt.nullOutSpilledVariable(map7);
                                this.L$14 = SpillingKt.nullOutSpilledVariable(map8);
                                this.L$15 = SpillingKt.nullOutSpilledVariable(list24);
                                this.L$16 = SpillingKt.nullOutSpilledVariable(list27);
                                this.L$17 = SpillingKt.nullOutSpilledVariable(list58);
                                this.L$18 = SpillingKt.nullOutSpilledVariable(list732);
                                this.L$19 = arrayList;
                                this.L$20 = list22;
                                this.L$21 = null;
                                this.L$22 = null;
                                this.L$23 = null;
                                this.L$24 = null;
                                this.I$0 = i7;
                                this.Z$0 = z;
                                this.I$1 = i8;
                                this.I$2 = i5;
                                this.label = 19;
                                if (this.this$0.fetchThematicInvestmentThreshold(this) != obj3) {
                                    userEntity16 = userEntity9;
                                    list59 = list732;
                                    list60 = list26;
                                    list61 = list21;
                                    deferred61 = deferred40;
                                    mutableStateFlow5 = this.this$0.mDashboardCardsFlow;
                                    this.L$0 = coroutineScope4;
                                    coroutineScope3 = coroutineScope4;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity16);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred42);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(deferred37);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(deferred36);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(deferred43);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(deferred41);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(deferred39);
                                    this.L$9 = SpillingKt.nullOutSpilledVariable(deferred61);
                                    this.L$10 = SpillingKt.nullOutSpilledVariable(list61);
                                    this.L$11 = SpillingKt.nullOutSpilledVariable(list60);
                                    this.L$12 = SpillingKt.nullOutSpilledVariable(list23);
                                    this.L$13 = SpillingKt.nullOutSpilledVariable(map7);
                                    this.L$14 = SpillingKt.nullOutSpilledVariable(map8);
                                    this.L$15 = SpillingKt.nullOutSpilledVariable(list24);
                                    this.L$16 = SpillingKt.nullOutSpilledVariable(list27);
                                    this.L$17 = SpillingKt.nullOutSpilledVariable(list58);
                                    this.L$18 = SpillingKt.nullOutSpilledVariable(list59);
                                    this.L$19 = arrayList;
                                    this.L$20 = SpillingKt.nullOutSpilledVariable(list22);
                                    this.I$0 = i7;
                                    this.Z$0 = z;
                                    this.I$1 = i8;
                                    this.I$2 = i5;
                                    this.label = 20;
                                    break;
                                }
                                return obj3;
                            }
                        }
                        return obj5;
                    }
                    list16 = list14;
                    list17 = list13;
                    map6 = map5;
                    map7 = map4;
                    list18 = list12;
                    list19 = accounts;
                    list20 = list9;
                    userEntity8 = userEntity7;
                    obj3 = obj2;
                    i5 = i3;
                    i6 = i13;
                    addSustainabilityAssessment = this.this$0.addSustainabilityAssessment(arrayList5);
                    Boxing.boxBoolean(addSustainabilityAssessment);
                }
                list21 = list66;
                userEntity9 = userEntity8;
                i7 = i;
                z = hasPortfolios;
                i8 = i6;
                list22 = arrayList5;
                list23 = list18;
                list24 = list20;
                list25 = list19;
                list26 = list16;
                map8 = map6;
                list27 = list17;
                list58 = list15;
                this.L$0 = coroutineScope4;
                List<AccountEntity> list7322 = list25;
                this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity9);
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred42);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred37);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred36);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred43);
                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred41);
                this.L$8 = SpillingKt.nullOutSpilledVariable(deferred39);
                this.L$9 = SpillingKt.nullOutSpilledVariable(deferred40);
                this.L$10 = SpillingKt.nullOutSpilledVariable(list21);
                this.L$11 = SpillingKt.nullOutSpilledVariable(list26);
                this.L$12 = SpillingKt.nullOutSpilledVariable(list23);
                this.L$13 = SpillingKt.nullOutSpilledVariable(map7);
                this.L$14 = SpillingKt.nullOutSpilledVariable(map8);
                this.L$15 = SpillingKt.nullOutSpilledVariable(list24);
                this.L$16 = SpillingKt.nullOutSpilledVariable(list27);
                this.L$17 = SpillingKt.nullOutSpilledVariable(list58);
                this.L$18 = SpillingKt.nullOutSpilledVariable(list7322);
                this.L$19 = arrayList;
                this.L$20 = list22;
                this.L$21 = null;
                this.L$22 = null;
                this.L$23 = null;
                this.L$24 = null;
                this.I$0 = i7;
                this.Z$0 = z;
                this.I$1 = i8;
                this.I$2 = i5;
                this.label = 19;
                if (this.this$0.fetchThematicInvestmentThreshold(this) != obj3) {
                }
                return obj3;
            case 1:
                ResultKt.throwOnFailure(obj);
                userDataSource = this.this$0.userDataSource;
                this.L$0 = coroutineScope4;
                this.label = 2;
                user = userDataSource.getUser(this);
                if (user == coroutine_suspended) {
                }
                either = (Either) user;
                InvestmentsViewModel investmentsViewModel42 = this.this$0;
                if (!(either instanceof Either.Right)) {
                }
                break;
            case 2:
                ResultKt.throwOnFailure(obj);
                user = obj;
                either = (Either) user;
                InvestmentsViewModel investmentsViewModel422 = this.this$0;
                if (!(either instanceof Either.Right)) {
                }
                break;
            case 3:
                UserEntity userEntity25 = (UserEntity) this.L$2;
                ResultKt.throwOnFailure(obj);
                userEntity = userEntity25;
                async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$blockingRequiredActionsDeferred$1(this.this$0, null), 3, null);
                async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$paymentsDeferred$1(this.this$0, null), 3, null);
                async$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$investmentOrdersDeferred$1(this.this$0, null), 3, null);
                async$default4 = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$suggestionRulesDeferred$1(this.this$0, userEntity, null), 3, null);
                async$default5 = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$portfolioIdToGoalIdDeferred$1(this.this$0, null), 3, null);
                async$default6 = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$accountsDeferred$1(this.this$0, null), 3, null);
                async$default7 = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$applicationsDeferred$1(this.this$0, null), 3, null);
                deferred = async$default7;
                async$default8 = BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new InvestmentsViewModel$fetchDashboardCards$1$requiredActionsDeferred$1(this.this$0, null), 3, null);
                this.L$0 = coroutineScope4;
                this.L$1 = userEntity;
                this.L$2 = SpillingKt.nullOutSpilledVariable(async$default);
                this.L$3 = async$default2;
                this.L$4 = async$default3;
                this.L$5 = async$default4;
                this.L$6 = async$default5;
                this.L$7 = async$default6;
                this.L$8 = deferred;
                this.L$9 = async$default8;
                this.label = 5;
                await = async$default.await(this);
                if (await != coroutine_suspended) {
                }
                break;
            case 4:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 5:
                async$default8 = (Deferred) this.L$9;
                Deferred deferred71 = (Deferred) this.L$8;
                deferred4 = (Deferred) this.L$7;
                deferred3 = (Deferred) this.L$6;
                deferred2 = (Deferred) this.L$5;
                Deferred deferred72 = (Deferred) this.L$4;
                async$default2 = (Deferred) this.L$3;
                async$default = (Deferred) this.L$2;
                userEntity = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                async$default3 = deferred72;
                deferred = deferred71;
                await = obj;
                list = (List) await;
                this.L$0 = coroutineScope4;
                this.L$1 = userEntity;
                this.L$2 = SpillingKt.nullOutSpilledVariable(async$default);
                this.L$3 = SpillingKt.nullOutSpilledVariable(async$default2);
                this.L$4 = async$default3;
                this.L$5 = deferred2;
                this.L$6 = deferred3;
                this.L$7 = deferred4;
                this.L$8 = deferred;
                this.L$9 = async$default8;
                this.L$10 = list;
                this.label = 6;
                await2 = async$default2.await(this);
                if (await2 != coroutine_suspended) {
                }
                break;
            case 6:
                List list79 = (List) this.L$10;
                Deferred deferred73 = (Deferred) this.L$9;
                Deferred deferred74 = (Deferred) this.L$8;
                Deferred deferred75 = (Deferred) this.L$7;
                Deferred deferred76 = (Deferred) this.L$6;
                Deferred deferred77 = (Deferred) this.L$5;
                Deferred deferred78 = (Deferred) this.L$4;
                Deferred deferred79 = (Deferred) this.L$3;
                Deferred deferred80 = (Deferred) this.L$2;
                UserEntity userEntity26 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                list = list79;
                userEntity2 = userEntity26;
                deferred11 = deferred80;
                deferred6 = deferred79;
                deferred12 = deferred78;
                deferred7 = deferred77;
                deferred9 = deferred76;
                deferred8 = deferred75;
                deferred10 = deferred74;
                deferred5 = deferred73;
                await2 = obj;
                List list622 = (List) await2;
                this.L$0 = coroutineScope4;
                this.L$1 = userEntity2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred11);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred6);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred12);
                this.L$5 = deferred7;
                this.L$6 = deferred9;
                this.L$7 = deferred8;
                this.L$8 = deferred10;
                this.L$9 = deferred5;
                this.L$10 = list;
                this.L$11 = list622;
                this.label = 7;
                await3 = deferred12.await(this);
                if (await3 != coroutine_suspended) {
                }
                break;
            case 7:
                list2 = (List) this.L$11;
                list = (List) this.L$10;
                deferred5 = (Deferred) this.L$9;
                deferred10 = (Deferred) this.L$8;
                deferred8 = (Deferred) this.L$7;
                deferred9 = (Deferred) this.L$6;
                deferred7 = (Deferred) this.L$5;
                deferred12 = (Deferred) this.L$4;
                deferred6 = (Deferred) this.L$3;
                deferred11 = (Deferred) this.L$2;
                userEntity3 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                await3 = obj;
                List list632 = (List) await3;
                this.L$0 = coroutineScope4;
                this.L$1 = userEntity3;
                Deferred deferred652 = deferred12;
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred11);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred6);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred652);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred7);
                this.L$6 = deferred9;
                this.L$7 = deferred8;
                this.L$8 = deferred10;
                this.L$9 = deferred5;
                this.L$10 = list;
                this.L$11 = list2;
                this.L$12 = list632;
                this.label = 8;
                await4 = deferred7.await(this);
                if (await4 != coroutine_suspended) {
                }
                break;
            case 8:
                List list80 = (List) this.L$12;
                List list81 = (List) this.L$11;
                List list82 = (List) this.L$10;
                Deferred deferred81 = (Deferred) this.L$9;
                Deferred deferred82 = (Deferred) this.L$8;
                Deferred deferred83 = (Deferred) this.L$7;
                Deferred deferred84 = (Deferred) this.L$6;
                Deferred deferred85 = (Deferred) this.L$5;
                Deferred deferred86 = (Deferred) this.L$4;
                Deferred deferred87 = (Deferred) this.L$3;
                Deferred deferred88 = (Deferred) this.L$2;
                UserEntity userEntity27 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                list5 = list80;
                deferred17 = deferred84;
                deferred15 = deferred83;
                deferred18 = deferred82;
                deferred16 = deferred81;
                list4 = list82;
                list3 = list81;
                userEntity4 = userEntity27;
                deferred19 = deferred88;
                deferred13 = deferred87;
                deferred20 = deferred86;
                deferred14 = deferred85;
                await4 = obj;
                Map map142 = (Map) await4;
                Deferred deferred662 = deferred14;
                this.L$0 = coroutineScope4;
                this.L$1 = userEntity4;
                deferred21 = deferred20;
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred19);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred13);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred662);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred17);
                this.L$7 = deferred15;
                this.L$8 = deferred18;
                this.L$9 = deferred16;
                this.L$10 = list4;
                this.L$11 = list3;
                this.L$12 = list5;
                this.L$13 = map142;
                this.label = 9;
                await5 = deferred17.await(this);
                if (await5 != coroutine_suspended) {
                }
                break;
            case 9:
                map = (Map) this.L$13;
                list5 = (List) this.L$12;
                list3 = (List) this.L$11;
                list4 = (List) this.L$10;
                deferred16 = (Deferred) this.L$9;
                deferred18 = (Deferred) this.L$8;
                deferred15 = (Deferred) this.L$7;
                deferred22 = (Deferred) this.L$6;
                Deferred deferred89 = (Deferred) this.L$5;
                Deferred deferred90 = (Deferred) this.L$4;
                deferred13 = (Deferred) this.L$3;
                deferred19 = (Deferred) this.L$2;
                userEntity4 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                deferred21 = deferred90;
                deferred23 = deferred89;
                await5 = obj;
                Map map152 = (Map) await5;
                Deferred deferred672 = deferred22;
                this.L$0 = coroutineScope4;
                this.L$1 = userEntity4;
                deferred24 = deferred23;
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred19);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred13);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred672);
                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred15);
                this.L$8 = deferred18;
                this.L$9 = deferred16;
                this.L$10 = list4;
                this.L$11 = list3;
                this.L$12 = list5;
                this.L$13 = map;
                this.L$14 = map152;
                this.label = 10;
                await6 = deferred15.await(this);
                if (await6 != coroutine_suspended) {
                }
                break;
            case 10:
                Map map16 = (Map) this.L$14;
                Map map17 = (Map) this.L$13;
                List list83 = (List) this.L$12;
                List list84 = (List) this.L$11;
                List list85 = (List) this.L$10;
                Deferred deferred91 = (Deferred) this.L$9;
                Deferred deferred92 = (Deferred) this.L$8;
                Deferred deferred93 = (Deferred) this.L$7;
                Deferred deferred94 = (Deferred) this.L$6;
                Deferred deferred95 = (Deferred) this.L$5;
                Deferred deferred96 = (Deferred) this.L$4;
                Deferred deferred97 = (Deferred) this.L$3;
                Deferred deferred98 = (Deferred) this.L$2;
                userEntity5 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                map3 = map17;
                map2 = map16;
                deferred21 = deferred96;
                deferred29 = deferred94;
                deferred25 = deferred92;
                deferred27 = deferred91;
                list7 = list85;
                list8 = list84;
                list6 = list83;
                deferred28 = deferred97;
                deferred19 = deferred98;
                deferred24 = deferred95;
                deferred26 = deferred93;
                await6 = obj;
                either2 = (Either) await6;
                Deferred deferred682 = deferred26;
                InvestmentsViewModel investmentsViewModel52 = this.this$0;
                if (either2 instanceof Either.Right) {
                }
                break;
            case 11:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 12:
                List list86 = (List) this.L$15;
                Map map18 = (Map) this.L$14;
                Map map19 = (Map) this.L$13;
                List list87 = (List) this.L$12;
                List list88 = (List) this.L$11;
                List list89 = (List) this.L$10;
                Deferred deferred99 = (Deferred) this.L$9;
                Deferred deferred100 = (Deferred) this.L$8;
                Deferred deferred101 = (Deferred) this.L$7;
                Deferred deferred102 = (Deferred) this.L$6;
                Deferred deferred103 = (Deferred) this.L$5;
                Deferred deferred104 = (Deferred) this.L$4;
                Deferred deferred105 = (Deferred) this.L$3;
                Deferred deferred106 = (Deferred) this.L$2;
                UserEntity userEntity28 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                deferred31 = deferred105;
                deferred33 = deferred102;
                deferred30 = deferred100;
                list9 = list86;
                deferred21 = deferred104;
                deferred19 = deferred106;
                deferred24 = deferred103;
                deferred34 = deferred101;
                deferred32 = deferred99;
                list10 = list89;
                list11 = list88;
                list12 = list87;
                map4 = map19;
                map5 = map18;
                userEntity6 = userEntity28;
                await7 = obj;
                List list652 = (List) await7;
                Deferred deferred692 = deferred30;
                this.L$0 = coroutineScope4;
                this.L$1 = userEntity6;
                UserEntity userEntity202 = userEntity6;
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred19);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred31);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred24);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred33);
                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred34);
                this.L$8 = SpillingKt.nullOutSpilledVariable(deferred692);
                this.L$9 = SpillingKt.nullOutSpilledVariable(deferred32);
                this.L$10 = list10;
                this.L$11 = list11;
                this.L$12 = list12;
                this.L$13 = map4;
                this.L$14 = map5;
                this.L$15 = list9;
                this.L$16 = list652;
                this.label = 13;
                await8 = deferred32.await(this);
                if (await8 != coroutine_suspended) {
                }
                break;
            case 13:
                List list90 = (List) this.L$16;
                List list91 = (List) this.L$15;
                map5 = (Map) this.L$14;
                map4 = (Map) this.L$13;
                list12 = (List) this.L$12;
                List list92 = (List) this.L$11;
                List list93 = (List) this.L$10;
                Deferred deferred107 = (Deferred) this.L$9;
                Deferred deferred108 = (Deferred) this.L$8;
                Deferred deferred109 = (Deferred) this.L$7;
                Deferred deferred110 = (Deferred) this.L$6;
                Deferred deferred111 = (Deferred) this.L$5;
                Deferred deferred112 = (Deferred) this.L$4;
                deferred37 = (Deferred) this.L$3;
                Deferred deferred113 = (Deferred) this.L$2;
                UserEntity userEntity29 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                list9 = list91;
                list13 = list90;
                deferred21 = deferred112;
                userEntity7 = userEntity29;
                deferred36 = deferred111;
                list14 = list92;
                list10 = list93;
                deferred35 = deferred107;
                deferred38 = deferred108;
                deferred34 = deferred109;
                deferred19 = deferred113;
                deferred33 = deferred110;
                list15 = (List) obj;
                List list662 = list10;
                accounts = isNotAttached.getAccounts(list9);
                deferred39 = deferred38;
                if (userEntity7.getFinancialInfo().getAvailableCash().doubleValue() <= 0.0d) {
                }
                deferred40 = deferred35;
                boolean hasPortfolios2 = isNotAttached.hasPortfolios(accounts);
                boolean isEmpty2 = list13.isEmpty();
                deferred41 = deferred34;
                int i132 = !isEmpty2 ? 1 : 0;
                if (userEntity7.getFinancialInfo().getNetContribution().doubleValue() <= 0.0d) {
                }
                deferred42 = deferred19;
                i2 = 0;
                deferred43 = deferred33;
                InvestmentsViewModel investmentsViewModel62 = this.this$0;
                if (i2 == 0) {
                }
                investmentsViewModel62.mDashboardStatus = dashboardStatus;
                arrayList = new ArrayList();
                ArrayList arrayList52 = new ArrayList();
                dashboardStatus2 = this.this$0.mDashboardStatus;
                i4 = WhenMappings.$EnumSwitchMapping$0[dashboardStatus2.ordinal()];
                if (i4 != 1) {
                }
                list21 = list662;
                userEntity9 = userEntity8;
                i7 = i;
                z = hasPortfolios2;
                i8 = i6;
                list22 = arrayList52;
                list23 = list18;
                list24 = list20;
                list25 = list19;
                list26 = list16;
                map8 = map6;
                list27 = list17;
                list58 = list15;
                this.L$0 = coroutineScope4;
                List<AccountEntity> list73222 = list25;
                this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity9);
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred42);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred37);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred36);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred43);
                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred41);
                this.L$8 = SpillingKt.nullOutSpilledVariable(deferred39);
                this.L$9 = SpillingKt.nullOutSpilledVariable(deferred40);
                this.L$10 = SpillingKt.nullOutSpilledVariable(list21);
                this.L$11 = SpillingKt.nullOutSpilledVariable(list26);
                this.L$12 = SpillingKt.nullOutSpilledVariable(list23);
                this.L$13 = SpillingKt.nullOutSpilledVariable(map7);
                this.L$14 = SpillingKt.nullOutSpilledVariable(map8);
                this.L$15 = SpillingKt.nullOutSpilledVariable(list24);
                this.L$16 = SpillingKt.nullOutSpilledVariable(list27);
                this.L$17 = SpillingKt.nullOutSpilledVariable(list58);
                this.L$18 = SpillingKt.nullOutSpilledVariable(list73222);
                this.L$19 = arrayList;
                this.L$20 = list22;
                this.L$21 = null;
                this.L$22 = null;
                this.L$23 = null;
                this.L$24 = null;
                this.I$0 = i7;
                this.Z$0 = z;
                this.I$1 = i8;
                this.I$2 = i5;
                this.label = 19;
                if (this.this$0.fetchThematicInvestmentThreshold(this) != obj3) {
                }
                return obj3;
            case 14:
                int i15 = this.I$2;
                i8 = this.I$1;
                z = this.Z$0;
                i7 = this.I$0;
                Deferred deferred114 = (Deferred) this.L$22;
                deferred45 = (Deferred) this.L$21;
                List list94 = (List) this.L$20;
                List list95 = (List) this.L$19;
                list29 = (List) this.L$18;
                list31 = (List) this.L$17;
                list34 = (List) this.L$16;
                list33 = (List) this.L$15;
                Map map20 = (Map) this.L$14;
                Map map21 = (Map) this.L$13;
                List list96 = (List) this.L$12;
                list26 = (List) this.L$11;
                list21 = (List) this.L$10;
                Deferred deferred115 = (Deferred) this.L$9;
                Deferred deferred116 = (Deferred) this.L$8;
                Deferred deferred117 = (Deferred) this.L$7;
                Deferred deferred118 = (Deferred) this.L$6;
                Deferred deferred119 = (Deferred) this.L$5;
                Deferred deferred120 = (Deferred) this.L$4;
                Deferred deferred121 = (Deferred) this.L$3;
                Deferred deferred122 = (Deferred) this.L$2;
                UserEntity userEntity30 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                userEntity10 = userEntity30;
                map9 = map20;
                map7 = map21;
                deferred40 = deferred115;
                deferred39 = deferred116;
                deferred41 = deferred117;
                deferred43 = deferred118;
                deferred36 = deferred119;
                deferred21 = deferred120;
                deferred37 = deferred121;
                deferred42 = deferred122;
                obj3 = coroutine_suspended;
                deferred44 = deferred114;
                list32 = list94;
                list30 = list95;
                i5 = i15;
                list28 = list96;
                InvestmentsViewModel investmentsViewModel72 = this.this$0;
                this.L$0 = coroutineScope4;
                list43 = list29;
                this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity10);
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred42);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred37);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred36);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred43);
                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred41);
                this.L$8 = SpillingKt.nullOutSpilledVariable(deferred39);
                this.L$9 = SpillingKt.nullOutSpilledVariable(deferred40);
                this.L$10 = SpillingKt.nullOutSpilledVariable(list21);
                this.L$11 = SpillingKt.nullOutSpilledVariable(list26);
                this.L$12 = SpillingKt.nullOutSpilledVariable(list28);
                this.L$13 = SpillingKt.nullOutSpilledVariable(map7);
                this.L$14 = SpillingKt.nullOutSpilledVariable(map9);
                this.L$15 = SpillingKt.nullOutSpilledVariable(list33);
                this.L$16 = SpillingKt.nullOutSpilledVariable(list34);
                this.L$17 = SpillingKt.nullOutSpilledVariable(list31);
                this.L$18 = SpillingKt.nullOutSpilledVariable(list43);
                this.L$19 = list30;
                this.L$20 = list32;
                this.L$21 = SpillingKt.nullOutSpilledVariable(deferred45);
                this.L$22 = SpillingKt.nullOutSpilledVariable(deferred44);
                this.L$23 = investmentsViewModel72;
                this.L$24 = list32;
                this.I$0 = i7;
                this.Z$0 = z;
                this.I$1 = i8;
                this.I$2 = i5;
                this.label = 15;
                await9 = deferred44.await(this);
                if (await9 != obj3) {
                }
                return obj3;
            case 15:
                int i16 = this.I$2;
                i8 = this.I$1;
                z = this.Z$0;
                i7 = this.I$0;
                list32 = (List) this.L$24;
                investmentsViewModel2 = (InvestmentsViewModel) this.L$23;
                list45 = (List) this.L$20;
                List list97 = (List) this.L$19;
                List<AccountEntity> list98 = (List) this.L$18;
                list31 = (List) this.L$17;
                list34 = (List) this.L$16;
                list33 = (List) this.L$15;
                Map map22 = (Map) this.L$14;
                Map map23 = (Map) this.L$13;
                List list99 = (List) this.L$12;
                list26 = (List) this.L$11;
                list21 = (List) this.L$10;
                Deferred deferred123 = (Deferred) this.L$9;
                Deferred deferred124 = (Deferred) this.L$8;
                Deferred deferred125 = (Deferred) this.L$7;
                Deferred deferred126 = (Deferred) this.L$6;
                Deferred deferred127 = (Deferred) this.L$5;
                Deferred deferred128 = (Deferred) this.L$4;
                Deferred deferred129 = (Deferred) this.L$3;
                Deferred deferred130 = (Deferred) this.L$2;
                userEntity13 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                list44 = list97;
                i5 = i16;
                list28 = list99;
                list43 = list98;
                map9 = map22;
                map7 = map23;
                deferred40 = deferred123;
                deferred39 = deferred124;
                deferred41 = deferred125;
                deferred43 = deferred126;
                deferred36 = deferred127;
                deferred21 = deferred128;
                deferred37 = deferred129;
                deferred42 = deferred130;
                obj3 = coroutine_suspended;
                await9 = obj;
                investmentsViewModel2.addActivities(list32, (List) await9);
                Unit unit3 = Unit.INSTANCE;
                userEntity9 = userEntity13;
                list22 = list45;
                arrayList = list44;
                list15 = list31;
                list27 = list34;
                list24 = list33;
                list23 = list28;
                list25 = list43;
                map8 = map9;
                list58 = list15;
                this.L$0 = coroutineScope4;
                List<AccountEntity> list732222 = list25;
                this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity9);
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred42);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred37);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred36);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred43);
                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred41);
                this.L$8 = SpillingKt.nullOutSpilledVariable(deferred39);
                this.L$9 = SpillingKt.nullOutSpilledVariable(deferred40);
                this.L$10 = SpillingKt.nullOutSpilledVariable(list21);
                this.L$11 = SpillingKt.nullOutSpilledVariable(list26);
                this.L$12 = SpillingKt.nullOutSpilledVariable(list23);
                this.L$13 = SpillingKt.nullOutSpilledVariable(map7);
                this.L$14 = SpillingKt.nullOutSpilledVariable(map8);
                this.L$15 = SpillingKt.nullOutSpilledVariable(list24);
                this.L$16 = SpillingKt.nullOutSpilledVariable(list27);
                this.L$17 = SpillingKt.nullOutSpilledVariable(list58);
                this.L$18 = SpillingKt.nullOutSpilledVariable(list732222);
                this.L$19 = arrayList;
                this.L$20 = list22;
                this.L$21 = null;
                this.L$22 = null;
                this.L$23 = null;
                this.L$24 = null;
                this.I$0 = i7;
                this.Z$0 = z;
                this.I$1 = i8;
                this.I$2 = i5;
                this.label = 19;
                if (this.this$0.fetchThematicInvestmentThreshold(this) != obj3) {
                }
                return obj3;
            case 16:
                int i17 = this.I$3;
                int i18 = this.I$2;
                i10 = this.I$1;
                z2 = this.Z$0;
                int i19 = this.I$0;
                List list100 = (List) this.L$26;
                List<AccountEntity> list101 = (List) this.L$25;
                List list102 = (List) this.L$24;
                UserEntity userEntity31 = (UserEntity) this.L$23;
                ?? r14 = (List) this.L$22;
                InvestmentsViewModel investmentsViewModel10 = (InvestmentsViewModel) this.L$21;
                ?? r12 = (List) this.L$20;
                List list103 = (List) this.L$19;
                List<AccountEntity> list104 = (List) this.L$18;
                List list105 = (List) this.L$17;
                List list106 = (List) this.L$16;
                List list107 = (List) this.L$15;
                Map map24 = (Map) this.L$14;
                Map map25 = (Map) this.L$13;
                List list108 = (List) this.L$12;
                List list109 = (List) this.L$11;
                List list110 = (List) this.L$10;
                Deferred deferred131 = (Deferred) this.L$9;
                deferred47 = (Deferred) this.L$8;
                deferred49 = (Deferred) this.L$7;
                deferred53 = (Deferred) this.L$6;
                deferred46 = (Deferred) this.L$5;
                deferred51 = (Deferred) this.L$4;
                deferred52 = (Deferred) this.L$3;
                deferred50 = (Deferred) this.L$2;
                UserEntity userEntity32 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                i9 = i19;
                list35 = list100;
                list36 = list101;
                list38 = list102;
                list40 = list103;
                userEntity12 = userEntity31;
                arrayList2 = r14;
                investmentsViewModel = investmentsViewModel10;
                i = i17;
                accounts = list104;
                list15 = list105;
                list9 = list107;
                list41 = list108;
                list39 = list110;
                coroutineScope = coroutineScope4;
                userEntity11 = userEntity32;
                i11 = i18;
                arrayList3 = r12;
                map11 = map25;
                list37 = list109;
                deferred48 = deferred131;
                obj4 = coroutine_suspended;
                list42 = list106;
                map10 = map24;
                investmentsViewModel.addScrollableComponentBanner(arrayList2, i == 0, userEntity12, list38, list36, list35, (List) obj);
                this.this$0.addRequiredActions(arrayList3, list15);
                addHeader3 = this.this$0.addHeader(arrayList3, userEntity11, accounts, list42);
                list40.addAll(addHeader3);
                this.this$0.addInvestibleCash(arrayList3, userEntity11);
                list46 = list42;
                this.this$0.addAccountsWarning(arrayList3, isNotAttached.hasErrors(list9));
                this.this$0.addNotifications(arrayList3, userEntity11);
                UserEntity userEntity232 = userEntity11;
                ArrayList arrayList62 = arrayList3;
                List<AccountEntity> list762 = accounts;
                arrayList4 = arrayList62;
                boolean z52 = z2;
                List list772 = list40;
                list47 = list15;
                List list782 = list9;
                obj5 = obj4;
                i12 = i10;
                CoroutineScope coroutineScope52 = coroutineScope;
                async$default11 = BuildersKt__Builders_commonKt.async$default(coroutineScope52, null, null, new InvestmentsViewModel$fetchDashboardCards$1$investmentsDeferred$2(this.this$0, arrayList62, userEntity232, list762, list37, map11, map10, list46, null), 3, null);
                async$default12 = BuildersKt__Builders_commonKt.async$default(coroutineScope52, null, null, new InvestmentsViewModel$fetchDashboardCards$1$activitiesDeferred$2(this.this$0, null), 3, null);
                coroutineScope2 = coroutineScope52;
                this.L$0 = coroutineScope2;
                this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity232);
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred50);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred52);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred51);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred46);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred53);
                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred49);
                this.L$8 = SpillingKt.nullOutSpilledVariable(deferred47);
                this.L$9 = SpillingKt.nullOutSpilledVariable(deferred48);
                this.L$10 = SpillingKt.nullOutSpilledVariable(list39);
                this.L$11 = SpillingKt.nullOutSpilledVariable(list37);
                this.L$12 = SpillingKt.nullOutSpilledVariable(list41);
                this.L$13 = SpillingKt.nullOutSpilledVariable(map11);
                this.L$14 = SpillingKt.nullOutSpilledVariable(map10);
                this.L$15 = SpillingKt.nullOutSpilledVariable(list782);
                this.L$16 = SpillingKt.nullOutSpilledVariable(list46);
                this.L$17 = SpillingKt.nullOutSpilledVariable(list47);
                this.L$18 = SpillingKt.nullOutSpilledVariable(list762);
                this.L$19 = list772;
                this.L$20 = arrayList4;
                this.L$21 = SpillingKt.nullOutSpilledVariable(async$default11);
                this.L$22 = async$default12;
                this.L$23 = list772;
                this.L$24 = null;
                this.L$25 = null;
                this.L$26 = null;
                int i142 = i9;
                this.I$0 = i142;
                this.Z$0 = z52;
                this.I$1 = i12;
                this.I$2 = i11;
                this.label = 17;
                await10 = async$default11.await(this);
                if (await10 != obj5) {
                }
                return obj5;
            case 17:
                int i20 = this.I$2;
                int i21 = this.I$1;
                z = this.Z$0;
                i7 = this.I$0;
                list49 = (List) this.L$23;
                deferred57 = (Deferred) this.L$22;
                Deferred deferred132 = (Deferred) this.L$21;
                ?? r10 = (List) this.L$20;
                List list111 = (List) this.L$19;
                List<AccountEntity> list112 = (List) this.L$18;
                List list113 = (List) this.L$17;
                List list114 = (List) this.L$16;
                List list115 = (List) this.L$15;
                Map map26 = (Map) this.L$14;
                map12 = (Map) this.L$13;
                List list116 = (List) this.L$12;
                list52 = (List) this.L$11;
                list50 = (List) this.L$10;
                deferred58 = (Deferred) this.L$9;
                deferred54 = (Deferred) this.L$8;
                Deferred deferred133 = (Deferred) this.L$7;
                Deferred deferred134 = (Deferred) this.L$6;
                Deferred deferred135 = (Deferred) this.L$5;
                Deferred deferred136 = (Deferred) this.L$4;
                Deferred deferred137 = (Deferred) this.L$3;
                deferred55 = (Deferred) this.L$2;
                userEntity14 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                list48 = list115;
                i11 = i20;
                deferred49 = deferred133;
                deferred53 = deferred134;
                deferred46 = deferred135;
                deferred51 = deferred136;
                deferred52 = deferred137;
                list46 = list114;
                map10 = map26;
                list41 = list116;
                list47 = list113;
                list51 = list112;
                list53 = list111;
                deferred56 = deferred132;
                obj5 = coroutine_suspended;
                arrayList4 = r10;
                i12 = i21;
                coroutineScope2 = coroutineScope4;
                await10 = obj;
                list49.addAll((Collection) await10);
                InvestmentsViewModel investmentsViewModel92 = this.this$0;
                this.L$0 = coroutineScope2;
                UserEntity userEntity242 = userEntity14;
                this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity242);
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred55);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred52);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred51);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred46);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred53);
                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred49);
                this.L$8 = SpillingKt.nullOutSpilledVariable(deferred54);
                this.L$9 = SpillingKt.nullOutSpilledVariable(deferred58);
                this.L$10 = SpillingKt.nullOutSpilledVariable(list50);
                this.L$11 = SpillingKt.nullOutSpilledVariable(list52);
                this.L$12 = SpillingKt.nullOutSpilledVariable(list41);
                this.L$13 = SpillingKt.nullOutSpilledVariable(map12);
                this.L$14 = SpillingKt.nullOutSpilledVariable(map10);
                this.L$15 = SpillingKt.nullOutSpilledVariable(list48);
                this.L$16 = SpillingKt.nullOutSpilledVariable(list46);
                this.L$17 = SpillingKt.nullOutSpilledVariable(list47);
                this.L$18 = SpillingKt.nullOutSpilledVariable(list51);
                this.L$19 = list53;
                this.L$20 = arrayList4;
                this.L$21 = SpillingKt.nullOutSpilledVariable(deferred56);
                this.L$22 = SpillingKt.nullOutSpilledVariable(deferred57);
                this.L$23 = investmentsViewModel92;
                this.L$24 = arrayList4;
                this.I$0 = i7;
                this.Z$0 = z;
                this.I$1 = i12;
                this.I$2 = i11;
                this.label = 18;
                await11 = deferred57.await(this);
                if (await11 != obj5) {
                }
                return obj5;
            case 18:
                int i22 = this.I$2;
                int i23 = this.I$1;
                z = this.Z$0;
                i7 = this.I$0;
                list54 = (List) this.L$24;
                investmentsViewModel3 = (InvestmentsViewModel) this.L$23;
                List list117 = (List) this.L$20;
                List list118 = (List) this.L$19;
                list55 = (List) this.L$18;
                List list119 = (List) this.L$17;
                List list120 = (List) this.L$16;
                List list121 = (List) this.L$15;
                Map map27 = (Map) this.L$14;
                map13 = (Map) this.L$13;
                List list122 = (List) this.L$12;
                list26 = (List) this.L$11;
                list21 = (List) this.L$10;
                deferred59 = (Deferred) this.L$9;
                deferred60 = (Deferred) this.L$8;
                Deferred deferred138 = (Deferred) this.L$7;
                Deferred deferred139 = (Deferred) this.L$6;
                Deferred deferred140 = (Deferred) this.L$5;
                Deferred deferred141 = (Deferred) this.L$4;
                Deferred deferred142 = (Deferred) this.L$3;
                Deferred deferred143 = (Deferred) this.L$2;
                UserEntity userEntity33 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                deferred49 = deferred138;
                deferred53 = deferred139;
                deferred46 = deferred140;
                deferred51 = deferred141;
                deferred52 = deferred142;
                deferred55 = deferred143;
                list46 = list120;
                map10 = map27;
                i11 = i22;
                list56 = list119;
                list48 = list121;
                list41 = list122;
                list53 = list118;
                i12 = i23;
                coroutineScope2 = coroutineScope4;
                list57 = list117;
                obj5 = coroutine_suspended;
                userEntity15 = userEntity33;
                await11 = obj;
                investmentsViewModel3.addActivities(list54, (List) await11);
                Unit unit22 = Unit.INSTANCE;
                Deferred deferred702 = deferred52;
                deferred39 = deferred60;
                deferred37 = deferred702;
                userEntity9 = userEntity15;
                list22 = list57;
                coroutineScope4 = coroutineScope2;
                i8 = i12;
                arrayList = list53;
                list15 = list56;
                list23 = list41;
                i5 = i11;
                list24 = list48;
                deferred40 = deferred59;
                map8 = map10;
                deferred42 = deferred55;
                deferred41 = deferred49;
                deferred43 = deferred53;
                deferred21 = deferred51;
                obj3 = obj5;
                list25 = list55;
                map7 = map13;
                list27 = list46;
                deferred36 = deferred46;
                list58 = list15;
                this.L$0 = coroutineScope4;
                List<AccountEntity> list7322222 = list25;
                this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity9);
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred42);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred37);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred36);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred43);
                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred41);
                this.L$8 = SpillingKt.nullOutSpilledVariable(deferred39);
                this.L$9 = SpillingKt.nullOutSpilledVariable(deferred40);
                this.L$10 = SpillingKt.nullOutSpilledVariable(list21);
                this.L$11 = SpillingKt.nullOutSpilledVariable(list26);
                this.L$12 = SpillingKt.nullOutSpilledVariable(list23);
                this.L$13 = SpillingKt.nullOutSpilledVariable(map7);
                this.L$14 = SpillingKt.nullOutSpilledVariable(map8);
                this.L$15 = SpillingKt.nullOutSpilledVariable(list24);
                this.L$16 = SpillingKt.nullOutSpilledVariable(list27);
                this.L$17 = SpillingKt.nullOutSpilledVariable(list58);
                this.L$18 = SpillingKt.nullOutSpilledVariable(list7322222);
                this.L$19 = arrayList;
                this.L$20 = list22;
                this.L$21 = null;
                this.L$22 = null;
                this.L$23 = null;
                this.L$24 = null;
                this.I$0 = i7;
                this.Z$0 = z;
                this.I$1 = i8;
                this.I$2 = i5;
                this.label = 19;
                if (this.this$0.fetchThematicInvestmentThreshold(this) != obj3) {
                }
                return obj3;
            case 19:
                int i24 = this.I$2;
                i8 = this.I$1;
                z = this.Z$0;
                i7 = this.I$0;
                list22 = (List) this.L$20;
                List list123 = (List) this.L$19;
                list59 = (List) this.L$18;
                List list124 = (List) this.L$17;
                list27 = (List) this.L$16;
                list24 = (List) this.L$15;
                map8 = (Map) this.L$14;
                Map map28 = (Map) this.L$13;
                list23 = (List) this.L$12;
                list60 = (List) this.L$11;
                list61 = (List) this.L$10;
                deferred61 = (Deferred) this.L$9;
                Deferred deferred144 = (Deferred) this.L$8;
                Deferred deferred145 = (Deferred) this.L$7;
                Deferred deferred146 = (Deferred) this.L$6;
                Deferred deferred147 = (Deferred) this.L$5;
                Deferred deferred148 = (Deferred) this.L$4;
                Deferred deferred149 = (Deferred) this.L$3;
                Deferred deferred150 = (Deferred) this.L$2;
                userEntity16 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                list58 = list124;
                i5 = i24;
                map7 = map28;
                deferred39 = deferred144;
                deferred41 = deferred145;
                deferred43 = deferred146;
                deferred36 = deferred147;
                deferred21 = deferred148;
                deferred37 = deferred149;
                deferred42 = deferred150;
                obj3 = coroutine_suspended;
                arrayList = list123;
                mutableStateFlow5 = this.this$0.mDashboardCardsFlow;
                this.L$0 = coroutineScope4;
                coroutineScope3 = coroutineScope4;
                this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity16);
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred42);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred37);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred21);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred36);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred43);
                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred41);
                this.L$8 = SpillingKt.nullOutSpilledVariable(deferred39);
                this.L$9 = SpillingKt.nullOutSpilledVariable(deferred61);
                this.L$10 = SpillingKt.nullOutSpilledVariable(list61);
                this.L$11 = SpillingKt.nullOutSpilledVariable(list60);
                this.L$12 = SpillingKt.nullOutSpilledVariable(list23);
                this.L$13 = SpillingKt.nullOutSpilledVariable(map7);
                this.L$14 = SpillingKt.nullOutSpilledVariable(map8);
                this.L$15 = SpillingKt.nullOutSpilledVariable(list24);
                this.L$16 = SpillingKt.nullOutSpilledVariable(list27);
                this.L$17 = SpillingKt.nullOutSpilledVariable(list58);
                this.L$18 = SpillingKt.nullOutSpilledVariable(list59);
                this.L$19 = arrayList;
                this.L$20 = SpillingKt.nullOutSpilledVariable(list22);
                this.I$0 = i7;
                this.Z$0 = z;
                this.I$1 = i8;
                this.I$2 = i5;
                this.label = 20;
                break;
            case 20:
                arrayList = (List) this.L$19;
                ResultKt.throwOnFailure(obj);
                coroutineScope3 = coroutineScope4;
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    async$default13 = BuildersKt__Builders_commonKt.async$default(coroutineScope3, null, null, new InvestmentsViewModel$fetchDashboardCards$1$3$1((Function0) it3.next(), null), 3, null);
                    async$default13.start();
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
