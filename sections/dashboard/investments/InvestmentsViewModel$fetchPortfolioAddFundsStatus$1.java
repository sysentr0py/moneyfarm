package com.moneyfarm.sections.dashboard.investments;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardBreadcrumb;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioRow;
import com.moneyfarm.sections.dashboard.shared.models.UiModelNotification;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$fetchPortfolioAddFundsStatus$1", f = "InvestmentsViewModel.kt", i = {}, l = {499}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InvestmentsViewModel$fetchPortfolioAddFundsStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PortfolioTypeEntity $investmentType;
    final /* synthetic */ String $portfolioId;
    int label;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$fetchPortfolioAddFundsStatus$1(PortfolioTypeEntity portfolioTypeEntity, String str, InvestmentsViewModel investmentsViewModel, Continuation<? super InvestmentsViewModel$fetchPortfolioAddFundsStatus$1> continuation) {
        super(2, continuation);
        this.$investmentType = portfolioTypeEntity;
        this.$portfolioId = str;
        this.this$0 = investmentsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsViewModel$fetchPortfolioAddFundsStatus$1(this.$investmentType, this.$portfolioId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvestmentsViewModel$fetchPortfolioAddFundsStatus$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ee  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Datamanager datamanager;
        Object wizardFlows;
        final AppRoute.RouteToAddMoneyTopUp routeToAddMoneyTopUp;
        MutableStateFlow mutableStateFlow;
        Object value;
        LiveDataResult.Success success;
        LiveDataResult.Success success2;
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$investmentType != PortfolioTypeEntity.SIPP || !FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2())) {
                datamanager = this.this$0.dataManager;
                this.label = 1;
                wizardFlows = datamanager.getWizardFlows(null, Wizard.Type.InitialFunding, MapsKt.mapOf(TuplesKt.to("portfolioId", this.$portfolioId)), this);
                if (wizardFlows == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                routeToAddMoneyTopUp = new AppRoute.RouteToAddMoneyTopUp(this.$portfolioId, null, null, null, null, null, 62, null);
                mutableStateFlow = this.this$0.mDashboardCardsFlow;
                String str = this.$portfolioId;
                final InvestmentsViewModel investmentsViewModel = this.this$0;
                do {
                    value = mutableStateFlow.getValue();
                    success = (LiveDataResult) value;
                    success2 = !(success instanceof LiveDataResult.Success) ? (LiveDataResult.Success) success : null;
                    if (success2 != null && (list = (List) success2.getData()) != null) {
                        for (Object obj2 : list) {
                            AbsDashboardViewHolderModel absDashboardViewHolderModel = (AbsDashboardViewHolderModel) obj2;
                            if ((absDashboardViewHolderModel instanceof PortfolioRow) && Intrinsics.areEqual(((PortfolioRow) absDashboardViewHolderModel).getPortfolio().getId(), str)) {
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.PortfolioRow");
                                Pair pair = TuplesKt.to(list, (PortfolioRow) obj2);
                                if (pair != null) {
                                    List list2 = (List) pair.component1();
                                    PortfolioRow portfolioRow = (PortfolioRow) pair.component2();
                                    int indexOf = list2.indexOf(portfolioRow);
                                    List mutableList = CollectionsKt.toMutableList((Collection) list2);
                                    ViewHolderState viewHolderState = ViewHolderState.READY;
                                    UiModelNotification addFundsNotification = portfolioRow.getAddFundsNotification();
                                    mutableList.set(indexOf, PortfolioRow.copy$default(portfolioRow, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, addFundsNotification != null ? UiModelNotification.copy$default(addFundsNotification, null, null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$fetchPortfolioAddFundsStatus$1$$ExternalSyntheticLambda0
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            InvestmentsViewModel$fetchPortfolioAddFundsStatus$1.invokeSuspend$lambda$7$lambda$5$lambda$4$lambda$3(InvestmentsViewModel.this, routeToAddMoneyTopUp, view);
                                        }
                                    }, null, 23, null) : null, null, null, viewHolderState, 7340031, null));
                                    if (mutableList != null) {
                                        success = new LiveDataResult.Success(mutableList);
                                    }
                                }
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                } while (!mutableStateFlow.compareAndSet(value, success));
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            wizardFlows = obj;
        }
        ApiResult apiResult = (ApiResult) wizardFlows;
        if (apiResult instanceof ApiResult.Error) {
            routeToAddMoneyTopUp = new AppRoute.RouteToAddMoneyTopUp(this.$portfolioId, null, null, null, null, null, 62, null);
        } else {
            if (!(apiResult instanceof ApiResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            List<WizardBreadcrumb> breadcrumb = ((Wizard) ((ApiResult.Success) apiResult).getValue()).getBreadcrumb();
            if (!(breadcrumb instanceof Collection) || !breadcrumb.isEmpty()) {
                Iterator<T> it = breadcrumb.iterator();
                while (it.hasNext()) {
                    if (((WizardBreadcrumb) it.next()).getStatus() != WizardBreadcrumb.Status.DONE) {
                        routeToAddMoneyTopUp = new AppRoute.RouteToInitialFunding(this.$portfolioId);
                        break;
                    }
                }
            }
            routeToAddMoneyTopUp = new AppRoute.RouteToAddMoneyTopUp(this.$portfolioId, null, null, null, null, null, 62, null);
        }
        mutableStateFlow = this.this$0.mDashboardCardsFlow;
        String str2 = this.$portfolioId;
        final InvestmentsViewModel investmentsViewModel2 = this.this$0;
        do {
            value = mutableStateFlow.getValue();
            success = (LiveDataResult) value;
            if (!(success instanceof LiveDataResult.Success)) {
            }
            if (success2 != null) {
                while (r9.hasNext()) {
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$7$lambda$5$lambda$4$lambda$3(InvestmentsViewModel investmentsViewModel, AppRoute.RouteTo routeTo, View view) {
        LiveEvent mAppRouterNavigationLiveEvent;
        mAppRouterNavigationLiveEvent = investmentsViewModel.getMAppRouterNavigationLiveEvent();
        mAppRouterNavigationLiveEvent.postValue(routeTo);
    }
}
