package com.moneyfarm.sections.account.fundingdetails;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.data.p002enum.PortfolioType;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsIntent;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState;
import defpackage.isNotAttached;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FundingDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel$getPensionTransfers$1", f = "FundingDetailsViewModel.kt", i = {0, 1, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4}, l = {272, 282, 292, 293, 321}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", "fctTransfersCall", "sippTransfersCall", "$this$launch", "fctTransfersCall", "sippTransfersCall", "fctTransfersResponse", "$this$launch", "fctTransfersCall", "sippTransfersCall", "fctTransfersResponse", "sippTransfersResponse", "sippPortfolioApplicationId", "newState"}, s = {"L$0", "L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
/* loaded from: classes10.dex */
public final class FundingDetailsViewModel$getPensionTransfers$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ FundingDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FundingDetailsViewModel$getPensionTransfers$1(FundingDetailsViewModel fundingDetailsViewModel, Continuation<? super FundingDetailsViewModel$getPensionTransfers$1> continuation) {
        super(2, continuation);
        this.this$0 = fundingDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FundingDetailsViewModel$getPensionTransfers$1 fundingDetailsViewModel$getPensionTransfers$1 = new FundingDetailsViewModel$getPensionTransfers$1(this.this$0, continuation);
        fundingDetailsViewModel$getPensionTransfers$1.L$0 = obj;
        return fundingDetailsViewModel$getPensionTransfers$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FundingDetailsViewModel$getPensionTransfers$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00bc, code lost:
    
        if (r3 == r1) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x009f, code lost:
    
        if (r3.emit(new com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState.PensionTransfers(r13, r14, null, true, r17), r24) == r1) goto L69;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0136  */
    /* JADX WARN: Type inference failed for: r12v4, types: [com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState] */
    /* JADX WARN: Type inference failed for: r16v4, types: [com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        List list;
        List list2;
        AppRoute appRoute;
        AppRoute appRoute2;
        UserDataSource userDataSource;
        Object accounts;
        Deferred async$default;
        Deferred async$default2;
        Object await;
        Deferred deferred;
        AppRoute.RouteToNewProductIntroPage routeToNewProductIntroPage;
        Object await2;
        Deferred deferred2;
        Either either;
        UserDataSource userDataSource2;
        List<PortfolioApplicationEntity> cachedPortfolioApplications;
        FundingDetailsState.Error error;
        MutableStateFlow mutableStateFlow2;
        FundingDetailsState fundingDetailsState;
        List emptyList;
        List emptyList2;
        List list3;
        List list4;
        List list5;
        AppRoute appRoute3;
        List list6;
        AppRoute appRoute4;
        PortfolioApplicationEntity portfolioApplicationEntity;
        Trackers trackers;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String str = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._state;
            list = this.this$0.fctTransfers;
            list2 = this.this$0.sippTransfers;
            appRoute = this.this$0.pensionTransfersCtaRoute;
            this.L$0 = coroutineScope;
            this.label = 1;
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    accounts = obj;
                    List list7 = (List) ((Either) accounts).getOrNull();
                    int countFor = list7 != null ? isNotAttached.countFor((List<AccountEntity>) list7, PortfolioTypeEntity.SIPP) : 0;
                    FundingDetailsViewModel fundingDetailsViewModel = this.this$0;
                    if (countFor > 0) {
                        routeToNewProductIntroPage = new AppRoute.RouteToAddMoneyTransfer(ProductEntity.SIPPDiscretionary, null, 2, null);
                    } else {
                        routeToNewProductIntroPage = new AppRoute.RouteToNewProductIntroPage(isNotAttached.toProductIntroType(PortfolioType.SIPP), null, null, null, 14, null);
                    }
                    fundingDetailsViewModel.pensionTransfersCtaRoute = routeToNewProductIntroPage;
                    async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new FundingDetailsViewModel$getPensionTransfers$1$fctTransfersCall$1(this.this$0, null), 3, null);
                    async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new FundingDetailsViewModel$getPensionTransfers$1$sippTransfersCall$1(this.this$0, null), 3, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(async$default);
                    this.L$2 = async$default2;
                    this.label = 3;
                    await = async$default.await(this);
                    if (await != coroutine_suspended) {
                        deferred = async$default;
                        Either either2 = (Either) await;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(async$default2);
                        this.L$3 = either2;
                        this.label = 4;
                        await2 = async$default2.await(this);
                        if (await2 != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    async$default2 = (Deferred) this.L$2;
                    Deferred deferred3 = (Deferred) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    deferred = deferred3;
                    await = obj;
                    Either either22 = (Either) await;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(async$default2);
                    this.L$3 = either22;
                    this.label = 4;
                    await2 = async$default2.await(this);
                    if (await2 != coroutine_suspended) {
                        deferred2 = async$default2;
                        either = either22;
                        Either either3 = (Either) await2;
                        userDataSource2 = this.this$0.userDataSource;
                        cachedPortfolioApplications = userDataSource2.cachedPortfolioApplications(CollectionsKt.listOf(ProductEntity.SIPPDiscretionary));
                        if (cachedPortfolioApplications != null) {
                            str = portfolioApplicationEntity.getApplicationId();
                        }
                        String str2 = str;
                        if (!either.isRight()) {
                        }
                        error = new FundingDetailsState.Error(FundingDetailsIntent.GetPensionTransfers.INSTANCE);
                        mutableStateFlow2 = this.this$0._state;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(either);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(either3);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(str2);
                        this.L$6 = error;
                        this.label = 5;
                        if (mutableStateFlow2.emit(error, this) != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i != 4) {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fundingDetailsState = (FundingDetailsState) this.L$6;
                    ResultKt.throwOnFailure(obj);
                    if (fundingDetailsState instanceof FundingDetailsState.PensionTransfers) {
                        trackers = this.this$0.trackers;
                        Trackers.trackScreen$default(trackers, TrackableScreen.FundingDetailsTransfers, null, null, null, 8, null);
                    }
                    return Unit.INSTANCE;
                }
                either = (Either) this.L$3;
                deferred2 = (Deferred) this.L$2;
                deferred = (Deferred) this.L$1;
                ResultKt.throwOnFailure(obj);
                await2 = obj;
                Either either32 = (Either) await2;
                userDataSource2 = this.this$0.userDataSource;
                cachedPortfolioApplications = userDataSource2.cachedPortfolioApplications(CollectionsKt.listOf(ProductEntity.SIPPDiscretionary));
                if (cachedPortfolioApplications != null && (portfolioApplicationEntity = (PortfolioApplicationEntity) CollectionsKt.lastOrNull((List) cachedPortfolioApplications)) != null) {
                    str = portfolioApplicationEntity.getApplicationId();
                }
                String str22 = str;
                if (!either.isRight() && either32.isRight()) {
                    FundingDetailsViewModel fundingDetailsViewModel2 = this.this$0;
                    PaginateEntity paginateEntity = (PaginateEntity) either.getOrNull();
                    if (paginateEntity == null || (emptyList = paginateEntity.getItems()) == null) {
                        emptyList = CollectionsKt.emptyList();
                    }
                    fundingDetailsViewModel2.fctTransfers = emptyList;
                    FundingDetailsViewModel fundingDetailsViewModel3 = this.this$0;
                    List list8 = (List) either32.getOrNull();
                    if (list8 == null || (emptyList2 = CollectionsKt.sortedWith(list8, new Comparator() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel$getPensionTransfers$1$invokeSuspend$$inlined$sortedByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Long.valueOf(((TransferEntity) t2).getRequestDate()), Long.valueOf(((TransferEntity) t).getRequestDate()));
                        }
                    })) == null) {
                        emptyList2 = CollectionsKt.emptyList();
                    }
                    fundingDetailsViewModel3.sippTransfers = emptyList2;
                    list3 = this.this$0.fctTransfers;
                    if (list3.isEmpty()) {
                        list6 = this.this$0.sippTransfers;
                        if (list6.isEmpty()) {
                            HugeIcons icon = HugeIcons.INSTANCE.getIcon("reverse-withdrawal-01");
                            String m17583getTransfersPlaceholderEmptyTitleJxLJQgU = MfSSmithersKey.INSTANCE.m17583getTransfersPlaceholderEmptyTitleJxLJQgU();
                            String m17582getTransfersPlaceholderEmptyMarkdownJxLJQgU = MfSSmithersKey.INSTANCE.m17582getTransfersPlaceholderEmptyMarkdownJxLJQgU();
                            String m17581getTransfersPlaceholderEmptyCtaJxLJQgU = MfSSmithersKey.INSTANCE.m17581getTransfersPlaceholderEmptyCtaJxLJQgU();
                            appRoute4 = this.this$0.pensionTransfersCtaRoute;
                            error = new FundingDetailsState.Empty(icon, m17583getTransfersPlaceholderEmptyTitleJxLJQgU, m17582getTransfersPlaceholderEmptyMarkdownJxLJQgU, m17581getTransfersPlaceholderEmptyCtaJxLJQgU, appRoute4, null);
                        }
                    }
                    list4 = this.this$0.fctTransfers;
                    list5 = this.this$0.sippTransfers;
                    appRoute3 = this.this$0.pensionTransfersCtaRoute;
                    error = new FundingDetailsState.PensionTransfers(list4, list5, str22, false, appRoute3);
                } else {
                    error = new FundingDetailsState.Error(FundingDetailsIntent.GetPensionTransfers.INSTANCE);
                }
                mutableStateFlow2 = this.this$0._state;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
                this.L$3 = SpillingKt.nullOutSpilledVariable(either);
                this.L$4 = SpillingKt.nullOutSpilledVariable(either32);
                this.L$5 = SpillingKt.nullOutSpilledVariable(str22);
                this.L$6 = error;
                this.label = 5;
                if (mutableStateFlow2.emit(error, this) != coroutine_suspended) {
                    fundingDetailsState = error;
                    if (fundingDetailsState instanceof FundingDetailsState.PensionTransfers) {
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            ResultKt.throwOnFailure(obj);
        }
        appRoute2 = this.this$0.pensionTransfersCtaRoute;
        if (appRoute2 == null) {
            userDataSource = this.this$0.userDataSource;
            this.L$0 = coroutineScope;
            this.label = 2;
            accounts = userDataSource.getAccounts(this);
        }
        async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new FundingDetailsViewModel$getPensionTransfers$1$fctTransfersCall$1(this.this$0, null), 3, null);
        async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new FundingDetailsViewModel$getPensionTransfers$1$sippTransfersCall$1(this.this$0, null), 3, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(async$default);
        this.L$2 = async$default2;
        this.label = 3;
        await = async$default.await(this);
        if (await != coroutine_suspended) {
        }
        return coroutine_suspended;
    }
}
