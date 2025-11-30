package com.moneyfarm.sections.account.fundingdetails;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FundingDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel$getBankAccounts$1", f = "FundingDetailsViewModel.kt", i = {0, 1, 2, 2, 3, 3, 4, 4, 4, 4, 4}, l = {220, 228, 230, 234, 261}, m = "invokeSuspend", n = {"ctaRoute", "ctaRoute", "ctaRoute", OnfidoLauncher.KEY_RESULT, "ctaRoute", OnfidoLauncher.KEY_RESULT, "ctaRoute", OnfidoLauncher.KEY_RESULT, "accounts", FirebaseAnalytics.Param.DESTINATION, "newState"}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes10.dex */
public final class FundingDetailsViewModel$getBankAccounts$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ FundingDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FundingDetailsViewModel$getBankAccounts$1(FundingDetailsViewModel fundingDetailsViewModel, Continuation<? super FundingDetailsViewModel$getBankAccounts$1> continuation) {
        super(2, continuation);
        this.this$0 = fundingDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FundingDetailsViewModel$getBankAccounts$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FundingDetailsViewModel$getBankAccounts$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d2, code lost:
    
        if (r3.emit(new com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState.Error(com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsIntent.GetBankAccounts.INSTANCE), r16) == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00a4, code lost:
    
        if (r7 == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x008f, code lost:
    
        if (r9.emit(new com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState.BankAccounts(kotlin.collections.CollectionsKt.emptyList(), null, true, r2), r16) == r1) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01a2  */
    /* JADX WARN: Type inference failed for: r9v12, types: [com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        AppRoute.RouteToAddBankAccount routeToAddBankAccount;
        MutableStateFlow mutableStateFlow;
        PaymentRepository paymentRepository;
        Object bankAccounts;
        UserDataSource userDataSource;
        Object accounts;
        AppRoute.RouteToAddBankAccount routeToAddBankAccount2;
        Either either;
        MutableStateFlow mutableStateFlow2;
        List list;
        Either.Right right;
        FundingDetailsState.BankAccounts bankAccounts2;
        MutableStateFlow mutableStateFlow3;
        FundingDetailsState fundingDetailsState;
        Trackers trackers;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String str = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            routeToAddBankAccount = new AppRoute.RouteToAddBankAccount();
            mutableStateFlow = this.this$0._state;
            this.L$0 = routeToAddBankAccount;
            this.label = 1;
        } else {
            if (i != 1) {
                if (i == 2) {
                    routeToAddBankAccount = (AppRoute.RouteToAddBankAccount) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    bankAccounts = obj;
                    Either either2 = (Either) bankAccounts;
                    if (either2 instanceof Either.Left) {
                        mutableStateFlow2 = this.this$0._state;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(routeToAddBankAccount);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(either2);
                        this.label = 3;
                    } else if (either2 instanceof Either.Right) {
                        userDataSource = this.this$0.userDataSource;
                        this.L$0 = routeToAddBankAccount;
                        this.L$1 = either2;
                        this.label = 4;
                        accounts = userDataSource.getAccounts(this);
                        if (accounts != coroutine_suspended) {
                            routeToAddBankAccount2 = routeToAddBankAccount;
                            either = either2;
                            List list2 = (List) ((Either) accounts).getOrNull();
                            list = list2;
                            if (list != null) {
                            }
                            str = AppRoute.RouteToAddMoneyTopUp.AVAILABLE_CASH_SOURCE;
                            right = (Either.Right) either;
                            if (!((PaginateEntity) right.getValue()).getItems().isEmpty()) {
                            }
                            mutableStateFlow3 = this.this$0._state;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(routeToAddBankAccount2);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(either);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(list2);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(str);
                            this.L$4 = bankAccounts2;
                            this.label = 5;
                            if (mutableStateFlow3.emit(bankAccounts2, this) != coroutine_suspended) {
                            }
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i != 4) {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fundingDetailsState = (FundingDetailsState) this.L$4;
                    ResultKt.throwOnFailure(obj);
                    if (fundingDetailsState instanceof FundingDetailsState.BankAccounts) {
                        trackers = this.this$0.trackers;
                        Trackers.trackScreen$default(trackers, TrackableScreen.FundingDetailsBankAccounts, null, null, null, 8, null);
                    }
                    return Unit.INSTANCE;
                }
                either = (Either) this.L$1;
                AppRoute.RouteToAddBankAccount routeToAddBankAccount3 = (AppRoute.RouteToAddBankAccount) this.L$0;
                ResultKt.throwOnFailure(obj);
                routeToAddBankAccount2 = routeToAddBankAccount3;
                accounts = obj;
                List list22 = (List) ((Either) accounts).getOrNull();
                list = list22;
                if (list != null || list.isEmpty()) {
                    str = AppRoute.RouteToAddMoneyTopUp.AVAILABLE_CASH_SOURCE;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list22.iterator();
                    while (it.hasNext()) {
                        List<AccountEntity.PortfolioPreview> portfolioPreviews = ((AccountEntity) it.next()).getPortfolioPreviews();
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(portfolioPreviews, 10));
                        Iterator it2 = portfolioPreviews.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((AccountEntity.PortfolioPreview) it2.next()).getId());
                        }
                        CollectionsKt.addAll(arrayList, arrayList2);
                    }
                    ArrayList arrayList3 = arrayList;
                    if (arrayList3.size() == 1) {
                        str = (String) CollectionsKt.first((List) arrayList3);
                    }
                }
                right = (Either.Right) either;
                if (!((PaginateEntity) right.getValue()).getItems().isEmpty()) {
                    bankAccounts2 = new FundingDetailsState.Empty(HugeIcons.INSTANCE.getIcon("bank"), MfSSmithersKey.INSTANCE.m13086getBankAccountsPlaceholderEmptyTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13085getBankAccountsPlaceholderEmptyMarkdownJxLJQgU(), MfSSmithersKey.INSTANCE.m13084getBankAccountsPlaceholderEmptyCtaJxLJQgU(), routeToAddBankAccount2, null);
                } else {
                    bankAccounts2 = new FundingDetailsState.BankAccounts(((PaginateEntity) right.getValue()).getItems(), str, false, routeToAddBankAccount2);
                }
                mutableStateFlow3 = this.this$0._state;
                this.L$0 = SpillingKt.nullOutSpilledVariable(routeToAddBankAccount2);
                this.L$1 = SpillingKt.nullOutSpilledVariable(either);
                this.L$2 = SpillingKt.nullOutSpilledVariable(list22);
                this.L$3 = SpillingKt.nullOutSpilledVariable(str);
                this.L$4 = bankAccounts2;
                this.label = 5;
                if (mutableStateFlow3.emit(bankAccounts2, this) != coroutine_suspended) {
                    fundingDetailsState = bankAccounts2;
                    if (fundingDetailsState instanceof FundingDetailsState.BankAccounts) {
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            routeToAddBankAccount = (AppRoute.RouteToAddBankAccount) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        paymentRepository = this.this$0.paymentRepository;
        this.L$0 = routeToAddBankAccount;
        this.label = 2;
        bankAccounts = paymentRepository.getBankAccounts(this);
    }
}
