package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrdersSummaryEntity;
import com.moneyfarm.domain.interactor.recurringOrder.GetRecurringPlanPaymentsUseCase;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel;
import java.util.List;
import kotlin.Metadata;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecurringPlanViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$fetchInitialData$1", f = "RecurringPlanViewModel.kt", i = {1, 2, 2, 3, 3, 3, 3}, l = {MenuKt.OutTransitionDuration, 77, 81, 83}, m = "invokeSuspend", n = {"portfolio", "portfolio", "payments", "portfolio", "payments", "investments", "tradingSummaryPortfolioId"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes10.dex */
public final class RecurringPlanViewModel$fetchInitialData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ RecurringPlanViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringPlanViewModel$fetchInitialData$1(RecurringPlanViewModel recurringPlanViewModel, Continuation<? super RecurringPlanViewModel$fetchInitialData$1> continuation) {
        super(2, continuation);
        this.this$0 = recurringPlanViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecurringPlanViewModel$fetchInitialData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecurringPlanViewModel$fetchInitialData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x008a, code lost:
    
        if (r5 == r0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0065, code lost:
    
        if (r2 == r0) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0125 A[Catch: all -> 0x0177, RaiseCancellationException -> 0x0180, TryCatch #2 {RaiseCancellationException -> 0x0180, all -> 0x0177, blocks: (B:11:0x010b, B:13:0x0125, B:15:0x0130, B:17:0x013c, B:19:0x0152, B:21:0x015b, B:22:0x015f, B:34:0x0138), top: B:10:0x010b }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0130 A[Catch: all -> 0x0177, RaiseCancellationException -> 0x0180, TryCatch #2 {RaiseCancellationException -> 0x0180, all -> 0x0177, blocks: (B:11:0x010b, B:13:0x0125, B:15:0x0130, B:17:0x013c, B:19:0x0152, B:21:0x015b, B:22:0x015f, B:34:0x0138), top: B:10:0x010b }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0152 A[Catch: all -> 0x0177, RaiseCancellationException -> 0x0180, TryCatch #2 {RaiseCancellationException -> 0x0180, all -> 0x0177, blocks: (B:11:0x010b, B:13:0x0125, B:15:0x0130, B:17:0x013c, B:19:0x0152, B:21:0x015b, B:22:0x015f, B:34:0x0138), top: B:10:0x010b }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x015b A[Catch: all -> 0x0177, RaiseCancellationException -> 0x0180, TryCatch #2 {RaiseCancellationException -> 0x0180, all -> 0x0177, blocks: (B:11:0x010b, B:13:0x0125, B:15:0x0130, B:17:0x013c, B:19:0x0152, B:21:0x015b, B:22:0x015f, B:34:0x0138), top: B:10:0x010b }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x009b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object portfolioOrNull$app_playStoreRelease;
        AccountEntity.PortfolioPreview portfolioPreview;
        Either either;
        GetRecurringPlanPaymentsUseCase getRecurringPlanPaymentsUseCase;
        Object invoke;
        Object fetchRecurringOrders;
        AccountEntity.PortfolioPreview portfolioPreview2;
        Either either2;
        Either either3;
        String portfolioId;
        List items;
        TradingRecurringOrderEntity tradingRecurringOrderEntity;
        Either either4;
        TradingRepository tradingRepository;
        Object recurringTradingOrdersSummary;
        Either either5;
        DefaultRaise defaultRaise;
        Either.Left left;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            portfolioOrNull$app_playStoreRelease = this.this$0.portfolioOrNull$app_playStoreRelease(this);
        } else {
            if (i != 1) {
                if (i == 2) {
                    portfolioPreview = (AccountEntity.PortfolioPreview) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    invoke = obj;
                    either = (Either) invoke;
                    RecurringPlanViewModel recurringPlanViewModel = this.this$0;
                    String id = portfolioPreview == null ? portfolioPreview.getId() : null;
                    this.L$0 = portfolioPreview;
                    this.L$1 = either;
                    this.label = 3;
                    fetchRecurringOrders = recurringPlanViewModel.fetchRecurringOrders(id, 50, this);
                    if (fetchRecurringOrders != coroutine_suspended) {
                        Either either6 = either;
                        portfolioPreview2 = portfolioPreview;
                        either2 = either6;
                        either3 = (Either) fetchRecurringOrders;
                        if (portfolioPreview2 != null) {
                        }
                        PaginateEntity paginateEntity = (PaginateEntity) either3.getOrNull();
                        if (paginateEntity != null) {
                        }
                        if (portfolioId == null) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    either5 = (Either) this.L$2;
                    either2 = (Either) this.L$1;
                    AccountEntity.PortfolioPreview portfolioPreview3 = (AccountEntity.PortfolioPreview) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    portfolioPreview2 = portfolioPreview3;
                    recurringTradingOrdersSummary = obj;
                    either4 = (Either) recurringTradingOrdersSummary;
                    either3 = either5;
                    RecurringPlanViewModel recurringPlanViewModel2 = this.this$0;
                    defaultRaise = new DefaultRaise(false);
                    try {
                        DefaultRaise defaultRaise2 = defaultRaise;
                        RecurringPlanViewModel.Internal value = recurringPlanViewModel2.getInternalState$app_playStoreRelease().getValue();
                        List items2 = ((PaginateEntity) defaultRaise2.bind(either3)).getItems();
                        TradingRecurringOrdersSummaryEntity tradingRecurringOrdersSummaryEntity = either4 != null ? (TradingRecurringOrdersSummaryEntity) defaultRaise2.bind(either4) : null;
                        if (either2 != null || (r0 = (List) defaultRaise2.bind(either2)) == null) {
                            List emptyList = CollectionsKt.emptyList();
                        }
                        RecurringPlanViewModel.Internal copy$default = RecurringPlanViewModel.Internal.copy$default(value, portfolioPreview2 != null ? portfolioPreview2.getId() : null, portfolioPreview2 != null ? portfolioPreview2.getName() : null, false, null, items2, tradingRecurringOrdersSummaryEntity, emptyList, (TradingRecurringOrderEntity) CollectionsKt.firstOrNull(((PaginateEntity) defaultRaise2.bind(either3)).getItems()), null, 256, null);
                        defaultRaise.complete();
                        left = new Either.Right(copy$default);
                    } catch (RaiseCancellationException e) {
                        defaultRaise.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    } catch (Throwable th) {
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                    RecurringPlanViewModel recurringPlanViewModel3 = this.this$0;
                    if (left.isRight()) {
                        recurringPlanViewModel3.getInternalState$app_playStoreRelease().setValue((RecurringPlanViewModel.Internal) ((Either.Right) left).getValue());
                    }
                    RecurringPlanViewModel recurringPlanViewModel4 = this.this$0;
                    if (left.isLeft()) {
                        recurringPlanViewModel4.getInternalState$app_playStoreRelease().setValue(RecurringPlanViewModel.Internal.copy$default(recurringPlanViewModel4.getInternalState$app_playStoreRelease().getValue(), null, null, false, (MfErrorEntity) ((Either.Left) left).getValue(), null, null, null, null, null, 499, null));
                    }
                    return Unit.INSTANCE;
                }
                either2 = (Either) this.L$1;
                AccountEntity.PortfolioPreview portfolioPreview4 = (AccountEntity.PortfolioPreview) this.L$0;
                ResultKt.throwOnFailure(obj);
                portfolioPreview2 = portfolioPreview4;
                fetchRecurringOrders = obj;
                either3 = (Either) fetchRecurringOrders;
                if (portfolioPreview2 != null || (portfolioId = portfolioPreview2.getId()) == null) {
                    PaginateEntity paginateEntity2 = (PaginateEntity) either3.getOrNull();
                    portfolioId = (paginateEntity2 != null || (items = paginateEntity2.getItems()) == null || (tradingRecurringOrderEntity = (TradingRecurringOrderEntity) CollectionsKt.firstOrNull(items)) == null) ? null : tradingRecurringOrderEntity.getPortfolioId();
                }
                if (portfolioId == null) {
                    tradingRepository = this.this$0.tradingRepository;
                    this.L$0 = portfolioPreview2;
                    this.L$1 = either2;
                    this.L$2 = either3;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(portfolioId);
                    this.label = 4;
                    recurringTradingOrdersSummary = tradingRepository.getRecurringTradingOrdersSummary(CollectionsKt.listOf(portfolioId), this);
                    if (recurringTradingOrdersSummary != coroutine_suspended) {
                        either5 = either3;
                        either4 = (Either) recurringTradingOrdersSummary;
                        either3 = either5;
                        RecurringPlanViewModel recurringPlanViewModel22 = this.this$0;
                        defaultRaise = new DefaultRaise(false);
                        DefaultRaise defaultRaise22 = defaultRaise;
                        RecurringPlanViewModel.Internal value2 = recurringPlanViewModel22.getInternalState$app_playStoreRelease().getValue();
                        List items22 = ((PaginateEntity) defaultRaise22.bind(either3)).getItems();
                        if (either4 != null) {
                        }
                        if (either2 != null) {
                        }
                        List emptyList2 = CollectionsKt.emptyList();
                        RecurringPlanViewModel.Internal copy$default2 = RecurringPlanViewModel.Internal.copy$default(value2, portfolioPreview2 != null ? portfolioPreview2.getId() : null, portfolioPreview2 != null ? portfolioPreview2.getName() : null, false, null, items22, tradingRecurringOrdersSummaryEntity, emptyList2, (TradingRecurringOrderEntity) CollectionsKt.firstOrNull(((PaginateEntity) defaultRaise22.bind(either3)).getItems()), null, 256, null);
                        defaultRaise.complete();
                        left = new Either.Right(copy$default2);
                        RecurringPlanViewModel recurringPlanViewModel32 = this.this$0;
                        if (left.isRight()) {
                        }
                        RecurringPlanViewModel recurringPlanViewModel42 = this.this$0;
                        if (left.isLeft()) {
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                }
                either4 = null;
                RecurringPlanViewModel recurringPlanViewModel222 = this.this$0;
                defaultRaise = new DefaultRaise(false);
                DefaultRaise defaultRaise222 = defaultRaise;
                RecurringPlanViewModel.Internal value22 = recurringPlanViewModel222.getInternalState$app_playStoreRelease().getValue();
                List items222 = ((PaginateEntity) defaultRaise222.bind(either3)).getItems();
                if (either4 != null) {
                }
                if (either2 != null) {
                }
                List emptyList22 = CollectionsKt.emptyList();
                RecurringPlanViewModel.Internal copy$default22 = RecurringPlanViewModel.Internal.copy$default(value22, portfolioPreview2 != null ? portfolioPreview2.getId() : null, portfolioPreview2 != null ? portfolioPreview2.getName() : null, false, null, items222, tradingRecurringOrdersSummaryEntity, emptyList22, (TradingRecurringOrderEntity) CollectionsKt.firstOrNull(((PaginateEntity) defaultRaise222.bind(either3)).getItems()), null, 256, null);
                defaultRaise.complete();
                left = new Either.Right(copy$default22);
                RecurringPlanViewModel recurringPlanViewModel322 = this.this$0;
                if (left.isRight()) {
                }
                RecurringPlanViewModel recurringPlanViewModel422 = this.this$0;
                if (left.isLeft()) {
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            portfolioOrNull$app_playStoreRelease = obj;
        }
        portfolioPreview = (AccountEntity.PortfolioPreview) portfolioOrNull$app_playStoreRelease;
        if ((portfolioPreview != null ? portfolioPreview.getId() : null) != null) {
            getRecurringPlanPaymentsUseCase = this.this$0.getRecurringPlanPaymentsUseCase;
            this.L$0 = portfolioPreview;
            this.label = 2;
            invoke = getRecurringPlanPaymentsUseCase.invoke(portfolioPreview.getId(), this);
        } else {
            either = null;
            RecurringPlanViewModel recurringPlanViewModel5 = this.this$0;
            if (portfolioPreview == null) {
            }
            this.L$0 = portfolioPreview;
            this.L$1 = either;
            this.label = 3;
            fetchRecurringOrders = recurringPlanViewModel5.fetchRecurringOrders(id, 50, this);
            if (fetchRecurringOrders != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
    }
}
