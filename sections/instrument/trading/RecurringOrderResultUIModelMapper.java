package com.moneyfarm.sections.instrument.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.InvestmentOrdersEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrdersSummaryEntity;
import com.moneyfarm.domain.interactor.payment.CombinePaymentOrdersWithBankAccountsUseCase;
import com.moneyfarm.domain.interactor.recurringOrder.GetActiveRecurringTopUpUseCase;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.model.RecurringOrderResultUIModel;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringOrderResultUIModelMapper.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ<\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0086B¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J4\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0082@¢\u0006\u0002\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/RecurringOrderResultUIModelMapper;", "", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "combinePaymentOrdersWithBankAccountsUseCase", "Lcom/moneyfarm/domain/interactor/payment/CombinePaymentOrdersWithBankAccountsUseCase;", "getActiveRecurringTopUpUseCase", "Lcom/moneyfarm/domain/interactor/recurringOrder/GetActiveRecurringTopUpUseCase;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/domain/interactor/payment/CombinePaymentOrdersWithBankAccountsUseCase;Lcom/moneyfarm/domain/interactor/recurringOrder/GetActiveRecurringTopUpUseCase;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "invoke", "Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel;", "portfolioId", "", "stockDetailUIModel", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "orderResult", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "isUpdate", "", "(Ljava/lang/String;Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;Larrow/core/Either;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackSuccess", "", "trackFailure", "findRecurringPaymentMainAction", "Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success$MainAction;", "recurringPlanDay", "", "recurringOrdersSummary", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrdersSummaryEntity;", "(Ljava/lang/String;ILcom/moneyfarm/domain/entities/trading/TradingRecurringOrdersSummaryEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringOrderResultUIModelMapper {
    public static final int $stable = 8;
    private final CombinePaymentOrdersWithBankAccountsUseCase combinePaymentOrdersWithBankAccountsUseCase;
    private final GetActiveRecurringTopUpUseCase getActiveRecurringTopUpUseCase;
    private final Trackers trackers;
    private final TradingRepository tradingRepository;

    public RecurringOrderResultUIModelMapper(TradingRepository tradingRepository, CombinePaymentOrdersWithBankAccountsUseCase combinePaymentOrdersWithBankAccountsUseCase, GetActiveRecurringTopUpUseCase getActiveRecurringTopUpUseCase, Trackers trackers) {
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        Intrinsics.checkNotNullParameter(combinePaymentOrdersWithBankAccountsUseCase, "combinePaymentOrdersWithBankAccountsUseCase");
        Intrinsics.checkNotNullParameter(getActiveRecurringTopUpUseCase, "getActiveRecurringTopUpUseCase");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.tradingRepository = tradingRepository;
        this.combinePaymentOrdersWithBankAccountsUseCase = combinePaymentOrdersWithBankAccountsUseCase;
        this.getActiveRecurringTopUpUseCase = getActiveRecurringTopUpUseCase;
        this.trackers = trackers;
    }

    public static /* synthetic */ Object invoke$default(RecurringOrderResultUIModelMapper recurringOrderResultUIModelMapper, String str, StockDetailUIModel stockDetailUIModel, Either either, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return recurringOrderResultUIModelMapper.invoke(str, stockDetailUIModel, either, z, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0175 A[Catch: RaiseCancellationException -> 0x01c5, all -> 0x01c7, TryCatch #4 {all -> 0x01c7, blocks: (B:13:0x0055, B:15:0x016b, B:17:0x0175, B:21:0x018a, B:24:0x01ac, B:26:0x01b3, B:50:0x0114, B:52:0x0131, B:56:0x0181, B:67:0x00c0, B:70:0x00f2), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0131 A[Catch: RaiseCancellationException -> 0x01c5, all -> 0x01c7, TryCatch #4 {all -> 0x01c7, blocks: (B:13:0x0055, B:15:0x016b, B:17:0x0175, B:21:0x018a, B:24:0x01ac, B:26:0x01b3, B:50:0x0114, B:52:0x0131, B:56:0x0181, B:67:0x00c0, B:70:0x00f2), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0181 A[Catch: RaiseCancellationException -> 0x01c5, all -> 0x01c7, TRY_LEAVE, TryCatch #4 {all -> 0x01c7, blocks: (B:13:0x0055, B:15:0x016b, B:17:0x0175, B:21:0x018a, B:24:0x01ac, B:26:0x01b3, B:50:0x0114, B:52:0x0131, B:56:0x0181, B:67:0x00c0, B:70:0x00f2), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r14v10, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r26v0, types: [com.moneyfarm.sections.instrument.trading.RecurringOrderResultUIModelMapper] */
    /* JADX WARN: Type inference failed for: r5v2, types: [arrow.core.raise.Raise] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(String str, StockDetailUIModel stockDetailUIModel, Either<? extends MfErrorEntity, TradingRecurringOrderEntity> either, boolean z, Continuation<? super RecurringOrderResultUIModel> continuation) {
        RecurringOrderResultUIModelMapper$invoke$1 recurringOrderResultUIModelMapper$invoke$1;
        int i;
        DefaultRaise defaultRaise;
        boolean z2;
        DefaultRaise defaultRaise2;
        double totalCost;
        StockDetailUIModel stockDetailUIModel2;
        int i2;
        Either<? extends MfErrorEntity, TradingRecurringOrderEntity> either2;
        Object obj;
        String str2;
        int i3;
        int i4;
        DefaultRaise defaultRaise3;
        TradingRecurringOrderEntity tradingRecurringOrderEntity;
        int i5;
        TradingRecurringOrdersSummaryEntity tradingRecurringOrdersSummaryEntity;
        RecurringOrderResultUIModel.Success.MainAction mainAction;
        double d;
        double d2;
        TradingRecurringOrdersSummaryEntity tradingRecurringOrdersSummaryEntity2;
        Either.Left left;
        RecurringOrderResultUIModel.Success success;
        boolean z3;
        RecurringOrderResultUIModel.Success.MainAction mainAction2;
        try {
            if (continuation instanceof RecurringOrderResultUIModelMapper$invoke$1) {
                recurringOrderResultUIModelMapper$invoke$1 = (RecurringOrderResultUIModelMapper$invoke$1) continuation;
                if ((recurringOrderResultUIModelMapper$invoke$1.label & Integer.MIN_VALUE) != 0) {
                    recurringOrderResultUIModelMapper$invoke$1.label -= Integer.MIN_VALUE;
                    Object obj2 = recurringOrderResultUIModelMapper$invoke$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = recurringOrderResultUIModelMapper$invoke$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        defaultRaise = new DefaultRaise(false);
                        try {
                            defaultRaise2 = defaultRaise;
                            TradingRecurringOrderEntity tradingRecurringOrderEntity2 = (TradingRecurringOrderEntity) defaultRaise2.bind(either);
                            totalCost = tradingRecurringOrderEntity2.getTotalCost();
                            TradingRepository tradingRepository = this.tradingRepository;
                            List<String> listOf = CollectionsKt.listOf(str);
                            recurringOrderResultUIModelMapper$invoke$1.L$0 = str;
                            stockDetailUIModel2 = stockDetailUIModel;
                            recurringOrderResultUIModelMapper$invoke$1.L$1 = stockDetailUIModel2;
                            recurringOrderResultUIModelMapper$invoke$1.L$2 = SpillingKt.nullOutSpilledVariable(either);
                            recurringOrderResultUIModelMapper$invoke$1.L$3 = defaultRaise;
                            recurringOrderResultUIModelMapper$invoke$1.L$4 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
                            recurringOrderResultUIModelMapper$invoke$1.L$5 = tradingRecurringOrderEntity2;
                            recurringOrderResultUIModelMapper$invoke$1.L$6 = defaultRaise2;
                            z2 = z;
                            try {
                                recurringOrderResultUIModelMapper$invoke$1.Z$0 = z2;
                                i2 = 0;
                                recurringOrderResultUIModelMapper$invoke$1.I$0 = 0;
                                recurringOrderResultUIModelMapper$invoke$1.I$1 = 0;
                                recurringOrderResultUIModelMapper$invoke$1.I$2 = 0;
                                recurringOrderResultUIModelMapper$invoke$1.I$3 = 0;
                                recurringOrderResultUIModelMapper$invoke$1.D$0 = totalCost;
                                recurringOrderResultUIModelMapper$invoke$1.label = 1;
                                Object recurringTradingOrdersSummary = tradingRepository.getRecurringTradingOrdersSummary(listOf, recurringOrderResultUIModelMapper$invoke$1);
                                if (recurringTradingOrdersSummary == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                either2 = either;
                                obj = recurringTradingOrdersSummary;
                                str2 = str;
                                i3 = 0;
                                i4 = 0;
                                defaultRaise3 = defaultRaise2;
                                tradingRecurringOrderEntity = tradingRecurringOrderEntity2;
                                i5 = 0;
                            } catch (RaiseCancellationException e) {
                                e = e;
                            }
                        } catch (RaiseCancellationException e2) {
                            e = e2;
                            z2 = z;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            d2 = recurringOrderResultUIModelMapper$invoke$1.D$0;
                            int i6 = recurringOrderResultUIModelMapper$invoke$1.I$3;
                            int i7 = recurringOrderResultUIModelMapper$invoke$1.I$2;
                            int i8 = recurringOrderResultUIModelMapper$invoke$1.I$1;
                            int i9 = recurringOrderResultUIModelMapper$invoke$1.I$0;
                            boolean z4 = recurringOrderResultUIModelMapper$invoke$1.Z$0;
                            tradingRecurringOrdersSummaryEntity2 = (TradingRecurringOrdersSummaryEntity) recurringOrderResultUIModelMapper$invoke$1.L$6;
                            defaultRaise = (DefaultRaise) recurringOrderResultUIModelMapper$invoke$1.L$3;
                            stockDetailUIModel2 = (StockDetailUIModel) recurringOrderResultUIModelMapper$invoke$1.L$1;
                            try {
                                ResultKt.throwOnFailure(obj2);
                                z2 = z4;
                                mainAction2 = (RecurringOrderResultUIModel.Success.MainAction) ((Either) obj2).getOrNull();
                                if (mainAction2 == null) {
                                    mainAction2 = RecurringOrderResultUIModel.Success.MainAction.GoToPortfolio.INSTANCE;
                                }
                                mainAction = mainAction2;
                                d = d2;
                                tradingRecurringOrdersSummaryEntity = tradingRecurringOrdersSummaryEntity2;
                                z3 = z2;
                                try {
                                    RecurringOrderResultUIModel.Success success2 = new RecurringOrderResultUIModel.Success(stockDetailUIModel2.getNameStock(), d, tradingRecurringOrdersSummaryEntity.getEstimatedTotalMonthlyExpense(), new BigDecimal(String.valueOf(d)).compareTo(tradingRecurringOrdersSummaryEntity.getEstimatedTotalMonthlyExpense()) == 0, mainAction, z3);
                                    z2 = z3;
                                    trackSuccess(z2);
                                    defaultRaise.complete();
                                    left = new Either.Right(success2);
                                } catch (RaiseCancellationException e3) {
                                    e = e3;
                                    z2 = z3;
                                }
                            } catch (RaiseCancellationException e4) {
                                e = e4;
                                z2 = z4;
                            }
                            success = (RecurringOrderResultUIModel.Success) left.getOrNull();
                            if (success == null) {
                                return success;
                            }
                            RecurringOrderResultUIModel.Error error = RecurringOrderResultUIModel.Error.INSTANCE;
                            trackFailure(z2);
                            return error;
                        }
                        double d3 = recurringOrderResultUIModelMapper$invoke$1.D$0;
                        int i10 = recurringOrderResultUIModelMapper$invoke$1.I$3;
                        int i11 = recurringOrderResultUIModelMapper$invoke$1.I$2;
                        int i12 = recurringOrderResultUIModelMapper$invoke$1.I$1;
                        i2 = recurringOrderResultUIModelMapper$invoke$1.I$0;
                        boolean z5 = recurringOrderResultUIModelMapper$invoke$1.Z$0;
                        ?? r14 = (Raise) recurringOrderResultUIModelMapper$invoke$1.L$6;
                        TradingRecurringOrderEntity tradingRecurringOrderEntity3 = (TradingRecurringOrderEntity) recurringOrderResultUIModelMapper$invoke$1.L$5;
                        ?? r5 = (Raise) recurringOrderResultUIModelMapper$invoke$1.L$4;
                        DefaultRaise defaultRaise4 = (DefaultRaise) recurringOrderResultUIModelMapper$invoke$1.L$3;
                        Either<? extends MfErrorEntity, TradingRecurringOrderEntity> either3 = (Either) recurringOrderResultUIModelMapper$invoke$1.L$2;
                        obj = obj2;
                        StockDetailUIModel stockDetailUIModel3 = (StockDetailUIModel) recurringOrderResultUIModelMapper$invoke$1.L$1;
                        str2 = (String) recurringOrderResultUIModelMapper$invoke$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            tradingRecurringOrderEntity = tradingRecurringOrderEntity3;
                            i5 = i12;
                            z2 = z5;
                            defaultRaise3 = r14;
                            defaultRaise2 = r5;
                            stockDetailUIModel2 = stockDetailUIModel3;
                            either2 = either3;
                            i3 = i10;
                            totalCost = d3;
                            i4 = i11;
                            defaultRaise = defaultRaise4;
                        } catch (RaiseCancellationException e5) {
                            e = e5;
                            defaultRaise = defaultRaise4;
                            z2 = z5;
                        } catch (Throwable th) {
                            th = th;
                            defaultRaise = defaultRaise4;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                        defaultRaise.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        success = (RecurringOrderResultUIModel.Success) left.getOrNull();
                        if (success == null) {
                        }
                    }
                    tradingRecurringOrdersSummaryEntity = (TradingRecurringOrdersSummaryEntity) defaultRaise3.bind((Either) obj);
                    DefaultRaise defaultRaise5 = defaultRaise2;
                    if (!FeatureProviders.INSTANCE.isEnabled(new Feature.RegularInvestementsPayment())) {
                        int dayOfMonth = tradingRecurringOrderEntity.getDayOfMonth();
                        recurringOrderResultUIModelMapper$invoke$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                        recurringOrderResultUIModelMapper$invoke$1.L$1 = stockDetailUIModel2;
                        recurringOrderResultUIModelMapper$invoke$1.L$2 = SpillingKt.nullOutSpilledVariable(either2);
                        recurringOrderResultUIModelMapper$invoke$1.L$3 = defaultRaise;
                        recurringOrderResultUIModelMapper$invoke$1.L$4 = SpillingKt.nullOutSpilledVariable(defaultRaise5);
                        recurringOrderResultUIModelMapper$invoke$1.L$5 = SpillingKt.nullOutSpilledVariable(tradingRecurringOrderEntity);
                        recurringOrderResultUIModelMapper$invoke$1.L$6 = tradingRecurringOrdersSummaryEntity;
                        recurringOrderResultUIModelMapper$invoke$1.Z$0 = z2;
                        recurringOrderResultUIModelMapper$invoke$1.I$0 = i2;
                        recurringOrderResultUIModelMapper$invoke$1.I$1 = i5;
                        recurringOrderResultUIModelMapper$invoke$1.I$2 = i4;
                        recurringOrderResultUIModelMapper$invoke$1.I$3 = i3;
                        recurringOrderResultUIModelMapper$invoke$1.D$0 = totalCost;
                        recurringOrderResultUIModelMapper$invoke$1.label = 2;
                        obj2 = findRecurringPaymentMainAction(str2, dayOfMonth, tradingRecurringOrdersSummaryEntity, recurringOrderResultUIModelMapper$invoke$1);
                        if (obj2 != coroutine_suspended) {
                            d2 = totalCost;
                            tradingRecurringOrdersSummaryEntity2 = tradingRecurringOrdersSummaryEntity;
                            mainAction2 = (RecurringOrderResultUIModel.Success.MainAction) ((Either) obj2).getOrNull();
                            if (mainAction2 == null) {
                            }
                            mainAction = mainAction2;
                            d = d2;
                            tradingRecurringOrdersSummaryEntity = tradingRecurringOrdersSummaryEntity2;
                            z3 = z2;
                            RecurringOrderResultUIModel.Success success22 = new RecurringOrderResultUIModel.Success(stockDetailUIModel2.getNameStock(), d, tradingRecurringOrdersSummaryEntity.getEstimatedTotalMonthlyExpense(), new BigDecimal(String.valueOf(d)).compareTo(tradingRecurringOrdersSummaryEntity.getEstimatedTotalMonthlyExpense()) == 0, mainAction, z3);
                            z2 = z3;
                            trackSuccess(z2);
                            defaultRaise.complete();
                            left = new Either.Right(success22);
                            success = (RecurringOrderResultUIModel.Success) left.getOrNull();
                            if (success == null) {
                            }
                        }
                        return coroutine_suspended;
                    }
                    mainAction = RecurringOrderResultUIModel.Success.MainAction.GoToPortfolio.INSTANCE;
                    d = totalCost;
                    z3 = z2;
                    RecurringOrderResultUIModel.Success success222 = new RecurringOrderResultUIModel.Success(stockDetailUIModel2.getNameStock(), d, tradingRecurringOrdersSummaryEntity.getEstimatedTotalMonthlyExpense(), new BigDecimal(String.valueOf(d)).compareTo(tradingRecurringOrdersSummaryEntity.getEstimatedTotalMonthlyExpense()) == 0, mainAction, z3);
                    z2 = z3;
                    trackSuccess(z2);
                    defaultRaise.complete();
                    left = new Either.Right(success222);
                    success = (RecurringOrderResultUIModel.Success) left.getOrNull();
                    if (success == null) {
                    }
                }
            }
            if (i != 0) {
            }
            tradingRecurringOrdersSummaryEntity = (TradingRecurringOrdersSummaryEntity) defaultRaise3.bind((Either) obj);
            DefaultRaise defaultRaise52 = defaultRaise2;
            if (!FeatureProviders.INSTANCE.isEnabled(new Feature.RegularInvestementsPayment())) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        recurringOrderResultUIModelMapper$invoke$1 = new RecurringOrderResultUIModelMapper$invoke$1(this, continuation);
        Object obj22 = recurringOrderResultUIModelMapper$invoke$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = recurringOrderResultUIModelMapper$invoke$1.label;
    }

    private final void trackSuccess(boolean isUpdate) {
        if (isUpdate) {
            this.trackers.trackEvent(new TrackableEvent.ShareInvestingUpdateOrderSuccessful());
        } else {
            this.trackers.trackEvent(new TrackableEvent.ShareInvestingRecurringOrderSuccessful());
        }
    }

    private final void trackFailure(boolean isUpdate) {
        if (isUpdate) {
            this.trackers.trackEvent(new TrackableEvent.ShareInvestingUpdateOrderRejected());
        } else {
            this.trackers.trackEvent(new TrackableEvent.ShareInvestingRecurringOrderRejected());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0100 A[Catch: all -> 0x01e0, RaiseCancellationException -> 0x01e9, TryCatch #4 {RaiseCancellationException -> 0x01e9, all -> 0x01e0, blocks: (B:12:0x005c, B:13:0x01bb, B:14:0x01ca, B:15:0x01d5, B:25:0x00d8, B:29:0x0100, B:30:0x0115, B:33:0x011f, B:35:0x0137, B:36:0x014c, B:38:0x0152, B:40:0x0168, B:42:0x0179, B:47:0x01cd, B:59:0x00a3), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01cd A[Catch: all -> 0x01e0, RaiseCancellationException -> 0x01e9, TryCatch #4 {RaiseCancellationException -> 0x01e9, all -> 0x01e0, blocks: (B:12:0x005c, B:13:0x01bb, B:14:0x01ca, B:15:0x01d5, B:25:0x00d8, B:29:0x0100, B:30:0x0115, B:33:0x011f, B:35:0x0137, B:36:0x014c, B:38:0x0152, B:40:0x0168, B:42:0x0179, B:47:0x01cd, B:59:0x00a3), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* JADX WARN: Type inference failed for: r13v4, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r14v3, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v3, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r5v4, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r5v7, types: [arrow.core.raise.DefaultRaise] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object findRecurringPaymentMainAction(String str, int i, TradingRecurringOrdersSummaryEntity tradingRecurringOrdersSummaryEntity, Continuation<? super Either<? extends MfErrorEntity, ? extends RecurringOrderResultUIModel.Success.MainAction>> continuation) {
        RecurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1 recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1;
        ?? r5;
        DefaultRaise defaultRaise;
        TradingRecurringOrdersSummaryEntity tradingRecurringOrdersSummaryEntity2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String str2;
        int i7;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        InvestmentOrdersEntity investmentOrdersEntity;
        PaginateEntity paginateEntity;
        RecurringOrderResultUIModel.Success.MainAction.SetupRecurringPayment setupRecurringPayment;
        TradingRecurringOrdersSummaryEntity tradingRecurringOrdersSummaryEntity3;
        RecurringOrderResultUIModel.Success.MainAction.InsufficientRecurringPaymentAmount insufficientRecurringPaymentAmount;
        InvestmentOrdersEntity investmentOrdersEntity2;
        Raise raise;
        DefaultRaise defaultRaise4;
        DefaultRaise defaultRaise5;
        try {
            if (continuation instanceof RecurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1) {
                recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1 = (RecurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1) continuation;
                if ((recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.label & Integer.MIN_VALUE) != 0) {
                    recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.label -= Integer.MIN_VALUE;
                    Object obj = recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    r5 = recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.label;
                    if (r5 != 0) {
                        ResultKt.throwOnFailure(obj);
                        DefaultRaise defaultRaise6 = new DefaultRaise(false);
                        defaultRaise = defaultRaise6;
                        GetActiveRecurringTopUpUseCase getActiveRecurringTopUpUseCase = this.getActiveRecurringTopUpUseCase;
                        recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        tradingRecurringOrdersSummaryEntity2 = tradingRecurringOrdersSummaryEntity;
                        recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$1 = tradingRecurringOrdersSummaryEntity2;
                        recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$2 = defaultRaise6;
                        recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$3 = defaultRaise;
                        recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$4 = defaultRaise;
                        recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$0 = i;
                        recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$1 = 0;
                        recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$2 = 0;
                        recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$3 = 0;
                        recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$4 = 0;
                        i2 = 1;
                        recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.label = 1;
                        obj = getActiveRecurringTopUpUseCase.invoke(str, recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i3 = i;
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        str2 = str;
                        i7 = 0;
                        defaultRaise2 = defaultRaise;
                        defaultRaise3 = defaultRaise6;
                    } else {
                        if (r5 != 1) {
                            if (r5 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i8 = recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$5;
                            int i9 = recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$4;
                            int i10 = recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$3;
                            int i11 = recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$2;
                            int i12 = recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$1;
                            int i13 = recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$0;
                            investmentOrdersEntity2 = (InvestmentOrdersEntity) recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$5;
                            raise = (Raise) recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$4;
                            DefaultRaise defaultRaise7 = (DefaultRaise) recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$2;
                            ResultKt.throwOnFailure(obj);
                            defaultRaise5 = defaultRaise7;
                            insufficientRecurringPaymentAmount = new RecurringOrderResultUIModel.Success.MainAction.InsufficientRecurringPaymentAmount(investmentOrdersEntity2, (List) raise.bind((Either) obj));
                            defaultRaise4 = defaultRaise5;
                            setupRecurringPayment = insufficientRecurringPaymentAmount;
                            r5 = defaultRaise4;
                            r5.complete();
                            return new Either.Right(setupRecurringPayment);
                        }
                        int i14 = recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$4;
                        int i15 = recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$3;
                        int i16 = recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$2;
                        int i17 = recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$1;
                        i3 = recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$0;
                        ?? r13 = (Raise) recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$4;
                        ?? r14 = (Raise) recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$3;
                        DefaultRaise defaultRaise8 = (DefaultRaise) recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$2;
                        tradingRecurringOrdersSummaryEntity2 = (TradingRecurringOrdersSummaryEntity) recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$1;
                        str2 = (String) recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            defaultRaise2 = r13;
                            defaultRaise = r14;
                            i5 = i16;
                            i7 = i14;
                            defaultRaise3 = defaultRaise8;
                            i6 = i17;
                            i4 = i15;
                            i2 = 1;
                        } catch (RaiseCancellationException e) {
                            e = e;
                            r5 = defaultRaise8;
                            r5.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, r5));
                        } catch (Throwable th) {
                            th = th;
                            r5 = defaultRaise8;
                            r5.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    Pair pair = (Pair) defaultRaise2.bind((Either) obj);
                    investmentOrdersEntity = (InvestmentOrdersEntity) pair.component1();
                    paginateEntity = (PaginateEntity) pair.component2();
                    if (investmentOrdersEntity.getItems().size() + paginateEntity.getTotalItems() > 0) {
                        i2 = 0;
                    }
                    if (i2 == 0) {
                        List<InvestmentOrdersEntity.InvestmentOrder> items = investmentOrdersEntity.getItems();
                        BigDecimal valueOf = BigDecimal.valueOf(0L);
                        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                        Iterator it = items.iterator();
                        while (true) {
                            tradingRecurringOrdersSummaryEntity3 = tradingRecurringOrdersSummaryEntity2;
                            if (!it.hasNext()) {
                                break;
                            }
                            valueOf = valueOf.add(((InvestmentOrdersEntity.InvestmentOrder) it.next()).getAmount());
                            Intrinsics.checkNotNullExpressionValue(valueOf, "add(...)");
                            tradingRecurringOrdersSummaryEntity2 = tradingRecurringOrdersSummaryEntity3;
                            str2 = str2;
                        }
                        String str3 = str2;
                        List items2 = paginateEntity.getItems();
                        BigDecimal valueOf2 = BigDecimal.valueOf(0L);
                        Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
                        for (Iterator it2 = items2.iterator(); it2.hasNext(); it2 = it2) {
                            valueOf2 = valueOf2.add(((PaymentOrderEntity) it2.next()).getAmount());
                            Intrinsics.checkNotNullExpressionValue(valueOf2, "add(...)");
                        }
                        BigDecimal add = valueOf.add(valueOf2);
                        Intrinsics.checkNotNullExpressionValue(add, "add(...)");
                        if (tradingRecurringOrdersSummaryEntity3.getEstimatedTotalMonthlyExpense().compareTo(add) > 0) {
                            CombinePaymentOrdersWithBankAccountsUseCase combinePaymentOrdersWithBankAccountsUseCase = this.combinePaymentOrdersWithBankAccountsUseCase;
                            List<PaymentOrderEntity> items3 = paginateEntity.getItems();
                            recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                            recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$1 = SpillingKt.nullOutSpilledVariable(tradingRecurringOrdersSummaryEntity3);
                            recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$2 = defaultRaise3;
                            recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$3 = SpillingKt.nullOutSpilledVariable(defaultRaise);
                            recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$4 = defaultRaise;
                            recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$5 = investmentOrdersEntity;
                            recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$6 = SpillingKt.nullOutSpilledVariable(paginateEntity);
                            recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.L$7 = SpillingKt.nullOutSpilledVariable(add);
                            recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$0 = i3;
                            recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$1 = i6;
                            recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$2 = i5;
                            recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$3 = i4;
                            recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$4 = i7;
                            recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.I$5 = i2;
                            recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.label = 2;
                            obj = combinePaymentOrdersWithBankAccountsUseCase.invoke(items3, recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1);
                            if (obj != coroutine_suspended) {
                                investmentOrdersEntity2 = investmentOrdersEntity;
                                raise = defaultRaise;
                                defaultRaise5 = defaultRaise3;
                                insufficientRecurringPaymentAmount = new RecurringOrderResultUIModel.Success.MainAction.InsufficientRecurringPaymentAmount(investmentOrdersEntity2, (List) raise.bind((Either) obj));
                                defaultRaise4 = defaultRaise5;
                                setupRecurringPayment = insufficientRecurringPaymentAmount;
                                r5 = defaultRaise4;
                                r5.complete();
                                return new Either.Right(setupRecurringPayment);
                            }
                            return coroutine_suspended;
                        }
                        insufficientRecurringPaymentAmount = null;
                        defaultRaise4 = defaultRaise3;
                        setupRecurringPayment = insufficientRecurringPaymentAmount;
                        r5 = defaultRaise4;
                        r5.complete();
                        return new Either.Right(setupRecurringPayment);
                    }
                    setupRecurringPayment = new RecurringOrderResultUIModel.Success.MainAction.SetupRecurringPayment(i3);
                    r5 = defaultRaise3;
                    r5.complete();
                    return new Either.Right(setupRecurringPayment);
                }
            }
            if (r5 != 0) {
            }
            Pair pair2 = (Pair) defaultRaise2.bind((Either) obj);
            investmentOrdersEntity = (InvestmentOrdersEntity) pair2.component1();
            paginateEntity = (PaginateEntity) pair2.component2();
            if (investmentOrdersEntity.getItems().size() + paginateEntity.getTotalItems() > 0) {
            }
            if (i2 == 0) {
            }
        } catch (RaiseCancellationException e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
        }
        recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1 = new RecurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1(this, continuation);
        Object obj2 = recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r5 = recurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1.label;
    }
}
