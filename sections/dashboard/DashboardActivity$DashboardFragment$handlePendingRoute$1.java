package com.moneyfarm.sections.dashboard;

import android.app.Application;
import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.MfApplication;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.legacy.PortfolioIdToGoalId;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.user.RequiredActionEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.DashboardActivity;
import com.moneyfarm.sections.dashboard.explore.ExploreFragment;
import com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtilsKt;
import com.moneyfarm.sections.pension.PensionActivity;
import com.moneyfarm.sections.productlist.ProductListActivity;
import com.moneyfarm.sections.productlist.ProductListViewModel;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DashboardActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$handlePendingRoute$1", f = "DashboardActivity.kt", i = {1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 4, 4, 4, 5, 5, 5, 5}, l = {233, 245, 249, 308, 309, 310}, m = "invokeSuspend", n = {SentryBaseEvent.JsonKeys.USER, "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u243", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-DashboardActivity$DashboardFragment$handlePendingRoute$1$1", SentryBaseEvent.JsonKeys.USER, "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u243", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-DashboardActivity$DashboardFragment$handlePendingRoute$1$1", "isInvestorProfileMandatory", SentryBaseEvent.JsonKeys.USER, SentryBaseEvent.JsonKeys.USER, "portfolio", "$i$a$-let-DashboardActivity$DashboardFragment$handlePendingRoute$1$8", SentryBaseEvent.JsonKeys.USER, "portfolio", "payments", "$i$a$-let-DashboardActivity$DashboardFragment$handlePendingRoute$1$8"}, s = {"L$0", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$0", "L$3", "I$0", "L$0", "L$3", "L$4", "I$0"})
/* loaded from: classes10.dex */
public final class DashboardActivity$DashboardFragment$handlePendingRoute$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppRoute.RouteTo $pendingRoute;
    final /* synthetic */ View $view;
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
    int label;
    final /* synthetic */ DashboardActivity.DashboardFragment this$0;

    /* compiled from: DashboardActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppRoute.RouteToProductList.Variant.values().length];
            try {
                iArr[AppRoute.RouteToProductList.Variant.ShareInvesting.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashboardActivity$DashboardFragment$handlePendingRoute$1(DashboardActivity.DashboardFragment dashboardFragment, AppRoute.RouteTo routeTo, View view, Continuation<? super DashboardActivity$DashboardFragment$handlePendingRoute$1> continuation) {
        super(2, continuation);
        this.this$0 = dashboardFragment;
        this.$pendingRoute = routeTo;
        this.$view = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DashboardActivity$DashboardFragment$handlePendingRoute$1(this.this$0, this.$pendingRoute, this.$view, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DashboardActivity$DashboardFragment$handlePendingRoute$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:157:0x00c1, code lost:
    
        if (r2 == r0) goto L132;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000b. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:10:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0156 A[Catch: all -> 0x00a1, RaiseCancellationException -> 0x00a5, TryCatch #4 {RaiseCancellationException -> 0x00a5, all -> 0x00a1, blocks: (B:53:0x01d2, B:56:0x01e3, B:67:0x0093, B:69:0x0150, B:71:0x0156, B:72:0x016f, B:74:0x0175, B:77:0x01a8, B:81:0x017f, B:82:0x0183, B:84:0x0189, B:86:0x019b, B:95:0x015f, B:97:0x0163, B:98:0x01fa, B:99:0x01ff), top: B:66:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0189 A[Catch: all -> 0x00a1, RaiseCancellationException -> 0x00a5, TryCatch #4 {RaiseCancellationException -> 0x00a5, all -> 0x00a1, blocks: (B:53:0x01d2, B:56:0x01e3, B:67:0x0093, B:69:0x0150, B:71:0x0156, B:72:0x016f, B:74:0x0175, B:77:0x01a8, B:81:0x017f, B:82:0x0183, B:84:0x0189, B:86:0x019b, B:95:0x015f, B:97:0x0163, B:98:0x01fa, B:99:0x01ff), top: B:66:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x015f A[Catch: all -> 0x00a1, RaiseCancellationException -> 0x00a5, TryCatch #4 {RaiseCancellationException -> 0x00a5, all -> 0x00a1, blocks: (B:53:0x01d2, B:56:0x01e3, B:67:0x0093, B:69:0x0150, B:71:0x0156, B:72:0x016f, B:74:0x0175, B:77:0x01a8, B:81:0x017f, B:82:0x0183, B:84:0x0189, B:86:0x019b, B:95:0x015f, B:97:0x0163, B:98:0x01fa, B:99:0x01ff), top: B:66:0x0093 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Either.Left left;
        AppRouter mAppRouter;
        AppRouter mAppRouter2;
        UserDataSource mUserDataSource;
        Object user;
        UserDataSource mUserDataSource2;
        Object portfolioDetail;
        UserEntity userEntity;
        List list;
        List list2;
        DashboardViewModel mDashboardViewModel;
        DefaultRaise defaultRaise;
        UserDataSource mUserDataSource3;
        Object requiredActions;
        int i;
        int i2;
        DefaultRaise defaultRaise2;
        UserEntity userEntity2;
        int i3;
        DashboardActivity.DashboardFragment dashboardFragment;
        int i4;
        DashboardViewModel mDashboardViewModel2;
        Either either;
        List emptyList;
        List list3;
        Iterator it;
        UserDataSource mUserDataSource4;
        Object user2;
        int i5;
        PortfolioDefinition portfolioDefinition;
        boolean z;
        AppRoute.RouteTo routeTo;
        PaymentRepository mPaymentRepository;
        Object payments;
        DashboardActivity.DashboardFragment dashboardFragment2;
        int i6;
        Either either2;
        Object value;
        Datamanager mDataManager;
        Object portfolioIdToGoalId;
        List list4;
        DashboardActivity.DashboardFragment dashboardFragment3;
        ApiResult apiResult;
        AppRouter mAppRouter3;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str = null;
        int i7 = 0;
        try {
        } catch (RaiseCancellationException e) {
            e = e;
        } catch (Throwable th) {
            th = th;
        }
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                mUserDataSource = this.this$0.getMUserDataSource();
                this.label = 1;
                user = mUserDataSource.getUser(this);
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                user = obj;
                UserEntity userEntity3 = (UserEntity) ((Either) user).getOrNull();
                if (!this.$pendingRoute.canNavigate(userEntity3)) {
                    return Unit.INSTANCE;
                }
                AppRoute.RouteTo routeTo2 = this.$pendingRoute;
                if (routeTo2 instanceof AppRoute.RouteToAdvisoryCart) {
                    mDashboardViewModel2 = this.this$0.getMDashboardViewModel();
                    mDashboardViewModel2.showAdvisoryCartModal();
                } else if (routeTo2 instanceof AppRoute.RouteToBlog) {
                    DashboardActivity.DashboardFragment.handlePendingRoute$selectItem(this.this$0, R.id.action_blog);
                } else if (routeTo2 instanceof AppRoute.RouteToAccount) {
                    DashboardActivity.DashboardFragment.handlePendingRoute$selectItem(this.this$0, R.id.action_account);
                } else {
                    if (!(routeTo2 instanceof AppRoute.RouteToConsultant)) {
                        if (routeTo2 instanceof AppRoute.RouteToCreatePipSkipIntro) {
                            DashboardActivity.DashboardFragment.handlePendingRoute$selectItem(this.this$0, R.id.action_dashboard);
                            DashboardActivity.DashboardFragment dashboardFragment4 = this.this$0;
                            DefaultRaise defaultRaise3 = new DefaultRaise(false);
                            defaultRaise = defaultRaise3;
                            mUserDataSource3 = dashboardFragment4.getMUserDataSource();
                            this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity3);
                            this.L$1 = dashboardFragment4;
                            this.L$2 = defaultRaise3;
                            this.L$3 = defaultRaise;
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.I$2 = 0;
                            this.I$3 = 0;
                            this.label = 2;
                            requiredActions = mUserDataSource3.getRequiredActions(this);
                            if (requiredActions != coroutine_suspended) {
                                i = 0;
                                i2 = 0;
                                defaultRaise2 = defaultRaise3;
                                userEntity2 = userEntity3;
                                i3 = 0;
                                dashboardFragment = dashboardFragment4;
                                i4 = 0;
                                either = (Either) requiredActions;
                                if (!(either instanceof Either.Right)) {
                                    emptyList = (List) ((Either.Right) either).getValue();
                                } else {
                                    if (!(either instanceof Either.Left)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    emptyList = CollectionsKt.emptyList();
                                }
                                list3 = emptyList;
                                if ((list3 instanceof Collection) || !list3.isEmpty()) {
                                    it = list3.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            i7 = 0;
                                        } else {
                                            RequiredActionEntity requiredActionEntity = (RequiredActionEntity) it.next();
                                            if (Intrinsics.areEqual(requiredActionEntity.getResourceId(), RequiredActionEntity.ResourceId.InvestorProfileQuestionnaire.INSTANCE) && requiredActionEntity.getClaimType() == RequiredActionEntity.ClaimType.Required) {
                                                i7 = 1;
                                            }
                                        }
                                    }
                                }
                                mUserDataSource4 = dashboardFragment.getMUserDataSource();
                                this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity2);
                                this.L$1 = defaultRaise2;
                                this.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise);
                                this.L$3 = defaultRaise;
                                this.I$0 = i4;
                                this.I$1 = i2;
                                this.I$2 = i;
                                this.I$3 = i3;
                                this.I$4 = i7;
                                this.label = 3;
                                user2 = mUserDataSource4.getUser(this);
                                if (user2 == coroutine_suspended) {
                                    i5 = i7;
                                    Pair pair = TuplesKt.to(Boxing.boxBoolean(i5 == 0), Boxing.boxBoolean(isNotAttached.hasAccounts((UserEntity) defaultRaise.bind((Either) user2))));
                                    defaultRaise2.complete();
                                    left = new Either.Right(pair);
                                    DashboardActivity.DashboardFragment dashboardFragment5 = this.this$0;
                                    AppRoute.RouteTo routeTo3 = this.$pendingRoute;
                                    if (left.isRight()) {
                                        Pair pair2 = (Pair) ((Either.Right) left).getValue();
                                        boolean booleanValue = ((Boolean) pair2.component1()).booleanValue();
                                        boolean booleanValue2 = ((Boolean) pair2.component2()).booleanValue();
                                        if (booleanValue && booleanValue2) {
                                            mAppRouter2 = dashboardFragment5.getMAppRouter();
                                            AppRouter.navigateTo$default(mAppRouter2, dashboardFragment5.getActivity(), new AppRoute.RouteToPersonalDetailsUpdate(null, 1, null), false, 4, null);
                                        } else {
                                            mAppRouter = dashboardFragment5.getMAppRouter();
                                            AppRouter.navigateTo$default(mAppRouter, dashboardFragment5.getActivity(), ((AppRoute.RouteToCreatePipSkipIntro) routeTo3).force(), false, 4, null);
                                        }
                                    }
                                }
                            }
                        } else if (routeTo2 instanceof AppRoute.RouteToDashboard) {
                            DashboardActivity.DashboardFragment.handlePendingRoute$selectItem(this.this$0, R.id.action_dashboard);
                            AppRoute.RouteToDashboard.VariantType variant = ((AppRoute.RouteToDashboard) this.$pendingRoute).getVariant();
                            if (variant != null) {
                                mDashboardViewModel = this.this$0.getMDashboardViewModel();
                                mDashboardViewModel.onDashboardVariantReceived(variant);
                            }
                        } else if (routeTo2 instanceof AppRoute.RouteToExplore) {
                            list2 = this.this$0.fragments;
                            Object obj3 = list2.get(DashboardActivity.DashboardFragment.Companion.FragmentsOrder.Explore.ordinal());
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.explore.ExploreFragment");
                            ExploreFragment exploreFragment = (ExploreFragment) obj3;
                            if (((AppRoute.RouteToExplore) this.$pendingRoute).getClearCustomHeader()) {
                                exploreFragment.setCustomHeader(null);
                            }
                            DashboardActivity.DashboardFragment.handlePendingRoute$selectItem(this.this$0, R.id.action_explore);
                        } else if (routeTo2 instanceof AppRoute.RouteToExploreCustomHeader) {
                            list = this.this$0.fragments;
                            Object obj4 = list.get(DashboardActivity.DashboardFragment.Companion.FragmentsOrder.Explore.ordinal());
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.explore.ExploreFragment");
                            ((ExploreFragment) obj4).setCustomHeader(((AppRoute.RouteToExploreCustomHeader) this.$pendingRoute).getCustomHeader());
                            DashboardActivity.DashboardFragment.handlePendingRoute$selectItem(this.this$0, R.id.action_explore);
                        } else if (routeTo2 instanceof AppRoute.RouteToPension) {
                            DashboardActivity.DashboardFragment.handlePendingRoute$selectItem(this.this$0, R.id.action_explore);
                            final View view = this.$view;
                            final AppRoute.RouteTo routeTo4 = this.$pendingRoute;
                            Boxing.boxBoolean(view.post(new Runnable() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$handlePendingRoute$1$$ExternalSyntheticLambda0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    DashboardActivity$DashboardFragment$handlePendingRoute$1.invokeSuspend$lambda$8(view, routeTo4);
                                }
                            }));
                        } else if (routeTo2 instanceof AppRoute.RouteToProductList) {
                            DashboardActivity.DashboardFragment.handlePendingRoute$selectItem(this.this$0, R.id.action_explore);
                            final View view2 = this.$view;
                            final AppRoute.RouteTo routeTo5 = this.$pendingRoute;
                            Boxing.boxBoolean(view2.post(new Runnable() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$handlePendingRoute$1$$ExternalSyntheticLambda1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    DashboardActivity$DashboardFragment$handlePendingRoute$1.invokeSuspend$lambda$9(view2, routeTo5);
                                }
                            }));
                        } else if (routeTo2 instanceof AppRoute.RouteToPortfolioDetailAsync) {
                            DashboardActivity.DashboardFragment.handlePendingRoute$selectItem(this.this$0, R.id.action_dashboard);
                            this.this$0.setLoading(true);
                            mUserDataSource2 = this.this$0.getMUserDataSource();
                            this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity3);
                            this.label = 4;
                            portfolioDetail = mUserDataSource2.getPortfolioDetail(((AppRoute.RouteToPortfolioDetailAsync) this.$pendingRoute).getPortfolioId(), this);
                            if (portfolioDetail != coroutine_suspended) {
                                userEntity = userEntity3;
                                portfolioDefinition = (PortfolioDefinition) ((Either) portfolioDetail).getOrNull();
                                if (portfolioDefinition == null) {
                                    DashboardActivity.DashboardFragment dashboardFragment6 = this.this$0;
                                    routeTo = this.$pendingRoute;
                                    mPaymentRepository = dashboardFragment6.getMPaymentRepository();
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                                    this.L$1 = dashboardFragment6;
                                    this.L$2 = routeTo;
                                    this.L$3 = portfolioDefinition;
                                    this.I$0 = 0;
                                    this.label = 5;
                                    payments = mPaymentRepository.getPayments(this);
                                    if (payments != coroutine_suspended) {
                                        dashboardFragment2 = dashboardFragment6;
                                        i6 = 0;
                                        either2 = (Either) payments;
                                        if (!(either2 instanceof Either.Left)) {
                                            value = CollectionsKt.emptyList();
                                        } else {
                                            if (!(either2 instanceof Either.Right)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            value = ((Either.Right) either2).getValue();
                                        }
                                        List list5 = (List) value;
                                        mDataManager = dashboardFragment2.getMDataManager();
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                                        this.L$1 = dashboardFragment2;
                                        this.L$2 = routeTo;
                                        this.L$3 = portfolioDefinition;
                                        this.L$4 = list5;
                                        this.I$0 = i6;
                                        this.label = 6;
                                        portfolioIdToGoalId = mDataManager.portfolioIdToGoalId(this);
                                        if (portfolioIdToGoalId != coroutine_suspended) {
                                            list4 = list5;
                                            dashboardFragment3 = dashboardFragment2;
                                            apiResult = (ApiResult) portfolioIdToGoalId;
                                            if (!(apiResult instanceof ApiResult.Success)) {
                                                Iterator it2 = ((Iterable) ((ApiResult.Success) apiResult).getValue()).iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        obj2 = it2.next();
                                                        if (Intrinsics.areEqual(((PortfolioIdToGoalId) obj2).getExternalId(), ((AppRoute.RouteToPortfolioDetailAsync) routeTo).getPortfolioId())) {
                                                        }
                                                    } else {
                                                        obj2 = null;
                                                    }
                                                }
                                                PortfolioIdToGoalId portfolioIdToGoalId2 = (PortfolioIdToGoalId) obj2;
                                                if (portfolioIdToGoalId2 != null) {
                                                    str = portfolioIdToGoalId2.getGoalId();
                                                }
                                            } else if (!(apiResult instanceof ApiResult.Error)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            mAppRouter3 = dashboardFragment3.getMAppRouter();
                                            z = false;
                                            mAppRouter3.navigateTo(dashboardFragment3.getContext(), new AppRoute.RouteToPortfolioDetail(portfolioDefinition.getId(), portfolioDefinition.getName(), PortfolioApplicationUtilsKt.getPortfolioPaymentStatus(list4, str)), false);
                                            this.this$0.setLoading(z);
                                        }
                                    }
                                } else {
                                    z = false;
                                    this.this$0.setLoading(z);
                                }
                            }
                        } else {
                            this.this$0.setLoading(true);
                            View view3 = this.$view;
                            final DashboardActivity.DashboardFragment dashboardFragment7 = this.this$0;
                            final AppRoute.RouteTo routeTo6 = this.$pendingRoute;
                            Boxing.boxBoolean(view3.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$handlePendingRoute$1$$ExternalSyntheticLambda2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    DashboardActivity$DashboardFragment$handlePendingRoute$1.invokeSuspend$lambda$13(DashboardActivity.DashboardFragment.this, routeTo6);
                                }
                            }, 500L));
                        }
                        return coroutine_suspended;
                    }
                    DashboardActivity.DashboardFragment.handlePendingRoute$selectItem(this.this$0, R.id.action_consultant);
                }
                return Unit.INSTANCE;
            case 2:
                int i8 = this.I$3;
                int i9 = this.I$2;
                int i10 = this.I$1;
                int i11 = this.I$0;
                Raise raise = (Raise) this.L$3;
                defaultRaise2 = (DefaultRaise) this.L$2;
                DashboardActivity.DashboardFragment dashboardFragment8 = (DashboardActivity.DashboardFragment) this.L$1;
                UserEntity userEntity4 = (UserEntity) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    userEntity2 = userEntity4;
                    dashboardFragment = dashboardFragment8;
                    i4 = i11;
                    i = i9;
                    i3 = i8;
                    defaultRaise = raise;
                    i2 = i10;
                    requiredActions = obj;
                    either = (Either) requiredActions;
                    if (!(either instanceof Either.Right)) {
                    }
                    list3 = emptyList;
                    if (list3 instanceof Collection) {
                        break;
                    }
                    it = list3.iterator();
                    while (true) {
                        if (it.hasNext()) {
                        }
                    }
                    mUserDataSource4 = dashboardFragment.getMUserDataSource();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity2);
                    this.L$1 = defaultRaise2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise);
                    this.L$3 = defaultRaise;
                    this.I$0 = i4;
                    this.I$1 = i2;
                    this.I$2 = i;
                    this.I$3 = i3;
                    this.I$4 = i7;
                    this.label = 3;
                    user2 = mUserDataSource4.getUser(this);
                    if (user2 == coroutine_suspended) {
                    }
                } catch (RaiseCancellationException e2) {
                    e = e2;
                    defaultRaise2.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                    DashboardActivity.DashboardFragment dashboardFragment52 = this.this$0;
                    AppRoute.RouteTo routeTo32 = this.$pendingRoute;
                    if (left.isRight()) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    defaultRaise2.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                break;
            case 3:
                i5 = this.I$4;
                defaultRaise = (Raise) this.L$3;
                DefaultRaise defaultRaise4 = (DefaultRaise) this.L$1;
                ResultKt.throwOnFailure(obj);
                defaultRaise2 = defaultRaise4;
                user2 = obj;
                Pair pair3 = TuplesKt.to(Boxing.boxBoolean(i5 == 0), Boxing.boxBoolean(isNotAttached.hasAccounts((UserEntity) defaultRaise.bind((Either) user2))));
                defaultRaise2.complete();
                left = new Either.Right(pair3);
                DashboardActivity.DashboardFragment dashboardFragment522 = this.this$0;
                AppRoute.RouteTo routeTo322 = this.$pendingRoute;
                if (left.isRight()) {
                }
                return Unit.INSTANCE;
            case 4:
                UserEntity userEntity5 = (UserEntity) this.L$0;
                ResultKt.throwOnFailure(obj);
                userEntity = userEntity5;
                portfolioDetail = obj;
                portfolioDefinition = (PortfolioDefinition) ((Either) portfolioDetail).getOrNull();
                if (portfolioDefinition == null) {
                }
                break;
            case 5:
                int i12 = this.I$0;
                PortfolioDefinition portfolioDefinition2 = (PortfolioDefinition) this.L$3;
                AppRoute.RouteTo routeTo7 = (AppRoute.RouteTo) this.L$2;
                dashboardFragment2 = (DashboardActivity.DashboardFragment) this.L$1;
                userEntity = (UserEntity) this.L$0;
                ResultKt.throwOnFailure(obj);
                i6 = i12;
                portfolioDefinition = portfolioDefinition2;
                routeTo = routeTo7;
                payments = obj;
                either2 = (Either) payments;
                if (!(either2 instanceof Either.Left)) {
                }
                List list52 = (List) value;
                mDataManager = dashboardFragment2.getMDataManager();
                this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                this.L$1 = dashboardFragment2;
                this.L$2 = routeTo;
                this.L$3 = portfolioDefinition;
                this.L$4 = list52;
                this.I$0 = i6;
                this.label = 6;
                portfolioIdToGoalId = mDataManager.portfolioIdToGoalId(this);
                if (portfolioIdToGoalId != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 6:
                list4 = (List) this.L$4;
                portfolioDefinition = (PortfolioDefinition) this.L$3;
                AppRoute.RouteTo routeTo8 = (AppRoute.RouteTo) this.L$2;
                dashboardFragment3 = (DashboardActivity.DashboardFragment) this.L$1;
                ResultKt.throwOnFailure(obj);
                routeTo = routeTo8;
                portfolioIdToGoalId = obj;
                apiResult = (ApiResult) portfolioIdToGoalId;
                if (!(apiResult instanceof ApiResult.Success)) {
                }
                mAppRouter3 = dashboardFragment3.getMAppRouter();
                z = false;
                mAppRouter3.navigateTo(dashboardFragment3.getContext(), new AppRoute.RouteToPortfolioDetail(portfolioDefinition.getId(), portfolioDefinition.getName(), PortfolioApplicationUtilsKt.getPortfolioPaymentStatus(list4, str)), false);
                this.this$0.setLoading(z);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$8(View view, AppRoute.RouteTo routeTo) {
        PensionActivity.INSTANCE.launch(view.getContext(), (AppRoute.RouteToPension) routeTo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$9(View view, AppRoute.RouteTo routeTo) {
        ProductListViewModel.UIState.DataSet dataSet;
        ProductListActivity.Companion companion = ProductListActivity.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AppRoute.RouteToProductList.Variant variant = ((AppRoute.RouteToProductList) routeTo).getVariant();
        if ((variant == null ? -1 : WhenMappings.$EnumSwitchMapping$0[variant.ordinal()]) == 1) {
            dataSet = ProductListViewModel.UIState.DataSet.Xo;
        } else {
            dataSet = ProductListViewModel.UIState.DataSet.Discretionary;
        }
        companion.launch(context, dataSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$13(DashboardActivity.DashboardFragment dashboardFragment, AppRoute.RouteTo routeTo) {
        FragmentActivity activity = dashboardFragment.getActivity();
        Application application = activity != null ? activity.getApplication() : null;
        MfApplication mfApplication = application instanceof MfApplication ? (MfApplication) application : null;
        if (mfApplication != null) {
            mfApplication.setPendingRoute(routeTo);
        }
        super/*com.moneyfarm.MfAbsFragment*/.handlePendingRoute();
        dashboardFragment.setLoading(false);
    }
}
