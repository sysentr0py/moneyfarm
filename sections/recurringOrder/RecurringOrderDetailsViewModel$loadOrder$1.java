package com.moneyfarm.sections.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import arrow.core.Either;
import arrow.core.EitherKt;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.interactors.fees.PromoFreeCashbackMapper;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.TradingFeesEntity;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesEntity;
import com.moneyfarm.domain.entities.trading.MarketFeesEntity;
import com.moneyfarm.domain.entities.trading.NextRecurringPurchaseEstimateEntity;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.interactor.trading.RecurringOrderNextPurchaseEstimateUseCase;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.trading.model.TradingInstrumentBaseConfig;
import com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsScreenState;
import com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecurringOrderDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsViewModel$loadOrder$1", f = "RecurringOrderDetailsViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {91, 91, 91, 93}, m = "invokeSuspend", n = {"$this$launch", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "portfolio", "order", NotificationCompat.CATEGORY_PROMO, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-RecurringOrderDetailsViewModel$loadOrder$1$1", "$this$launch", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "portfolio", "order", NotificationCompat.CATEGORY_PROMO, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-RecurringOrderDetailsViewModel$loadOrder$1$1", "$this$launch", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "portfolio", "order", NotificationCompat.CATEGORY_PROMO, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-RecurringOrderDetailsViewModel$loadOrder$1$1", "$this$launch", "this_$iv", "it$iv", "recurringOrder", "portfolio", NotificationCompat.CATEGORY_PROMO, "$i$f$onRight", "$i$a$-also-Either$onRight$1$iv", "$i$a$-onRight-RecurringOrderDetailsViewModel$loadOrder$1$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2"})
/* loaded from: classes10.dex */
public final class RecurringOrderDetailsViewModel$loadOrder$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ RecurringOrderDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringOrderDetailsViewModel$loadOrder$1(RecurringOrderDetailsViewModel recurringOrderDetailsViewModel, Continuation<? super RecurringOrderDetailsViewModel$loadOrder$1> continuation) {
        super(2, continuation);
        this.this$0 = recurringOrderDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecurringOrderDetailsViewModel$loadOrder$1 recurringOrderDetailsViewModel$loadOrder$1 = new RecurringOrderDetailsViewModel$loadOrder$1(this.this$0, continuation);
        recurringOrderDetailsViewModel$loadOrder$1.L$0 = obj;
        return recurringOrderDetailsViewModel$loadOrder$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecurringOrderDetailsViewModel$loadOrder$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0262, code lost:
    
        if (r7 == r8) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        DefaultRaise defaultRaise;
        Deferred async$default;
        Deferred async$default2;
        Deferred async$default3;
        Object await;
        Deferred deferred;
        int i;
        int i2;
        int i3;
        Deferred deferred2;
        DefaultRaise defaultRaise2;
        Raise raise;
        Deferred deferred3;
        int i4;
        Object await2;
        int i5;
        Object obj2;
        Deferred deferred4;
        Deferred deferred5;
        Object await3;
        Either left;
        RecurringOrderDetailsViewModel recurringOrderDetailsViewModel;
        TradingRecurringOrderEntity tradingRecurringOrderEntity;
        final TradingInstrumentBaseConfig tradingInstrumentBaseConfig;
        PromoFreeFeesEntity promoFreeFeesEntity;
        TradingRepository tradingRepository;
        boolean z;
        Object feesAndTradingRules;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        PromoFreeCashbackMapper promoFreeCashbackMapper;
        MutableStateFlow mutableStateFlow5;
        List buildListEntries;
        MutableStateFlow mutableStateFlow6;
        NextRecurringPurchaseEstimateEntity.Problem problem;
        RecurringOrderNextPurchaseEstimateUseCase recurringOrderNextPurchaseEstimateUseCase;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = this.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._uiStateFlow;
            if (mutableStateFlow.getValue() instanceof LiveDataResult.Loading) {
                return Unit.INSTANCE;
            }
            mutableStateFlow2 = this.this$0._uiStateFlow;
            mutableStateFlow2.setValue(new LiveDataResult.Loading(false, null, 3, null));
            RecurringOrderDetailsViewModel recurringOrderDetailsViewModel2 = this.this$0;
            DefaultRaise defaultRaise3 = new DefaultRaise(false);
            try {
                DefaultRaise defaultRaise4 = defaultRaise3;
                async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new RecurringOrderDetailsViewModel$loadOrder$1$1$portfolio$1(recurringOrderDetailsViewModel2, null), 3, null);
                async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new RecurringOrderDetailsViewModel$loadOrder$1$1$order$1(defaultRaise4, recurringOrderDetailsViewModel2, null), 3, null);
                async$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new RecurringOrderDetailsViewModel$loadOrder$1$1$promo$1(recurringOrderDetailsViewModel2, null), 3, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = defaultRaise3;
                this.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise4);
                this.L$3 = async$default;
                this.L$4 = SpillingKt.nullOutSpilledVariable(async$default2);
                this.L$5 = async$default3;
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.label = 1;
                await = async$default2.await(this);
                if (await != coroutine_suspended) {
                    deferred = async$default3;
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    deferred2 = async$default;
                    defaultRaise2 = defaultRaise3;
                    raise = defaultRaise4;
                    deferred3 = async$default2;
                    i4 = 0;
                }
            } catch (RaiseCancellationException e) {
                e = e;
                defaultRaise = defaultRaise3;
                defaultRaise.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                recurringOrderDetailsViewModel = this.this$0;
                if (left.isRight()) {
                }
                RecurringOrderDetailsViewModel recurringOrderDetailsViewModel3 = this.this$0;
                if (left.isLeft()) {
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                defaultRaise = defaultRaise3;
                defaultRaise.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
            return coroutine_suspended;
        }
        if (i6 != 1) {
            if (i6 == 2) {
                i4 = this.I$3;
                int i7 = this.I$2;
                int i8 = this.I$1;
                int i9 = this.I$0;
                Object obj3 = this.L$6;
                deferred = (Deferred) this.L$5;
                deferred5 = (Deferred) this.L$4;
                Deferred deferred6 = (Deferred) this.L$3;
                raise = (Raise) this.L$2;
                DefaultRaise defaultRaise5 = (DefaultRaise) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    i5 = i7;
                    obj2 = obj3;
                    i3 = i9;
                    i2 = i8;
                    defaultRaise2 = defaultRaise5;
                    deferred4 = deferred6;
                    await2 = obj;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = defaultRaise2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(deferred4);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(deferred5);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(deferred);
                    this.L$6 = obj2;
                    this.L$7 = await2;
                    this.I$0 = i3;
                    this.I$1 = i2;
                    this.I$2 = i5;
                    this.I$3 = i4;
                    this.label = 3;
                    await3 = deferred.await(this);
                } catch (RaiseCancellationException e2) {
                    e = e2;
                    defaultRaise = defaultRaise5;
                    defaultRaise.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    recurringOrderDetailsViewModel = this.this$0;
                    if (left.isRight()) {
                    }
                    RecurringOrderDetailsViewModel recurringOrderDetailsViewModel32 = this.this$0;
                    if (left.isLeft()) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    defaultRaise = defaultRaise5;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                if (await3 != coroutine_suspended) {
                    defaultRaise = defaultRaise2;
                    Triple triple = new Triple(obj2, await2, await3);
                    defaultRaise.complete();
                    left = new Either.Right(triple);
                    recurringOrderDetailsViewModel = this.this$0;
                    if (left.isRight()) {
                    }
                    RecurringOrderDetailsViewModel recurringOrderDetailsViewModel322 = this.this$0;
                    if (left.isLeft()) {
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            if (i6 != 3) {
                if (i6 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                promoFreeFeesEntity = (PromoFreeFeesEntity) this.L$7;
                TradingInstrumentBaseConfig tradingInstrumentBaseConfig2 = (TradingInstrumentBaseConfig) this.L$6;
                tradingRecurringOrderEntity = (TradingRecurringOrderEntity) this.L$5;
                left = (Either) this.L$3;
                recurringOrderDetailsViewModel = (RecurringOrderDetailsViewModel) this.L$2;
                ResultKt.throwOnFailure(obj);
                feesAndTradingRules = obj;
                tradingInstrumentBaseConfig = tradingInstrumentBaseConfig2;
                z = false;
                TradingRecurringOrderEntity tradingRecurringOrderEntity2 = tradingRecurringOrderEntity;
                final RecurringOrderDetailsViewModel recurringOrderDetailsViewModel4 = recurringOrderDetailsViewModel;
                Triple triple2 = (Triple) feesAndTradingRules;
                Either<? extends MfErrorEntity, MarketFeesEntity> either = (Either) triple2.component1();
                Either<? extends MfErrorEntity, TradingFeesEntity> either2 = (Either) triple2.component2();
                Either.Right right = (Either) triple2.component3();
                if (right instanceof Either.Right) {
                    InstrumentTradingRulesEntity instrumentTradingRulesEntity = (InstrumentTradingRulesEntity) ((Either.Right) right).getValue();
                    recurringOrderNextPurchaseEstimateUseCase = recurringOrderDetailsViewModel4.recurringOrderNextPurchaseEstimateUseCase;
                    right = new Either.Right(recurringOrderNextPurchaseEstimateUseCase.invoke(tradingRecurringOrderEntity2, either, either2, instrumentTradingRulesEntity.getAmountRule()));
                } else if (!(right instanceof Either.Left)) {
                    throw new NoWhenBranchMatchedException();
                }
                Either either3 = right;
                promoFreeCashbackMapper = recurringOrderDetailsViewModel4.promoFreeCashbackMapper;
                String markdown = promoFreeCashbackMapper.getMarkdown(promoFreeFeesEntity, tradingRecurringOrderEntity2.getInstrument().getId(), true);
                mutableStateFlow5 = recurringOrderDetailsViewModel4._uiStateFlow;
                String id = tradingRecurringOrderEntity2.getId();
                NextRecurringPurchaseEstimateEntity nextRecurringPurchaseEstimateEntity = (NextRecurringPurchaseEstimateEntity) either3.getOrNull();
                RecurringOrderDetailsScreenState.ProblemAlert mapToAlert = (nextRecurringPurchaseEstimateEntity == null || (problem = nextRecurringPurchaseEstimateEntity.getProblem()) == null) ? null : RecurringOrderDetailsViewModel.INSTANCE.mapToAlert(problem);
                RecurringOrderDetailsScreenState.Header mapToHeader = RecurringOrderDetailsViewModel.INSTANCE.mapToHeader(tradingRecurringOrderEntity2);
                buildListEntries = recurringOrderDetailsViewModel4.buildListEntries(tradingRecurringOrderEntity2, either, either2, either3, markdown != null ? true : z);
                mutableStateFlow5.setValue(new LiveDataResult.Success(new RecurringOrderDetailsScreenState(id, mapToAlert, mapToHeader, buildListEntries, markdown, tradingInstrumentBaseConfig != null ? new Function0() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsViewModel$loadOrder$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invokeSuspend$lambda$4$lambda$3$lambda$2;
                        invokeSuspend$lambda$4$lambda$3$lambda$2 = RecurringOrderDetailsViewModel$loadOrder$1.invokeSuspend$lambda$4$lambda$3$lambda$2(RecurringOrderDetailsViewModel.this, tradingInstrumentBaseConfig);
                        return invokeSuspend$lambda$4$lambda$3$lambda$2;
                    }
                } : null)));
                mutableStateFlow6 = recurringOrderDetailsViewModel4._nextPurchaseEstimateFlow;
                mutableStateFlow6.setValue(either3);
                RecurringOrderDetailsViewModel recurringOrderDetailsViewModel3222 = this.this$0;
                if (left.isLeft()) {
                    MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) left).getValue();
                    mutableStateFlow3 = recurringOrderDetailsViewModel3222._uiStateFlow;
                    mutableStateFlow3.setValue(new LiveDataResult.Failure(mfErrorEntity));
                    mutableStateFlow4 = recurringOrderDetailsViewModel3222._nextPurchaseEstimateFlow;
                    mutableStateFlow4.setValue(EitherKt.left(mfErrorEntity));
                }
                return Unit.INSTANCE;
            }
            Object obj4 = this.L$7;
            obj2 = this.L$6;
            defaultRaise = (DefaultRaise) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                await2 = obj4;
                await3 = obj;
                Triple triple3 = new Triple(obj2, await2, await3);
                defaultRaise.complete();
                left = new Either.Right(triple3);
            } catch (RaiseCancellationException e3) {
                e = e3;
                defaultRaise.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                recurringOrderDetailsViewModel = this.this$0;
                if (left.isRight()) {
                }
                RecurringOrderDetailsViewModel recurringOrderDetailsViewModel32222 = this.this$0;
                if (left.isLeft()) {
                }
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
                defaultRaise.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
            recurringOrderDetailsViewModel = this.this$0;
            if (left.isRight()) {
                Triple triple4 = (Triple) ((Either.Right) left).getValue();
                tradingRecurringOrderEntity = (TradingRecurringOrderEntity) triple4.component1();
                tradingInstrumentBaseConfig = (TradingInstrumentBaseConfig) triple4.component2();
                promoFreeFeesEntity = (PromoFreeFeesEntity) triple4.component3();
                RecurringOrderDetailsViewModel.Companion companion = RecurringOrderDetailsViewModel.INSTANCE;
                tradingRepository = recurringOrderDetailsViewModel.tradingRepository;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(left);
                this.L$2 = recurringOrderDetailsViewModel;
                this.L$3 = left;
                this.L$4 = SpillingKt.nullOutSpilledVariable(left);
                this.L$5 = tradingRecurringOrderEntity;
                this.L$6 = tradingInstrumentBaseConfig;
                this.L$7 = promoFreeFeesEntity;
                z = false;
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.label = 4;
                feesAndTradingRules = companion.getFeesAndTradingRules(tradingRepository, tradingRecurringOrderEntity, this);
            }
            RecurringOrderDetailsViewModel recurringOrderDetailsViewModel322222 = this.this$0;
            if (left.isLeft()) {
            }
            return Unit.INSTANCE;
        }
        i4 = this.I$3;
        i = this.I$2;
        int i10 = this.I$1;
        int i11 = this.I$0;
        Deferred deferred7 = (Deferred) this.L$5;
        Deferred deferred8 = (Deferred) this.L$4;
        Deferred deferred9 = (Deferred) this.L$3;
        Raise raise2 = (Raise) this.L$2;
        defaultRaise2 = (DefaultRaise) this.L$1;
        try {
            ResultKt.throwOnFailure(obj);
            await = obj;
            deferred2 = deferred9;
            raise = raise2;
            deferred3 = deferred8;
            deferred = deferred7;
            i3 = i11;
            i2 = i10;
        } catch (RaiseCancellationException e4) {
            e = e4;
            defaultRaise = defaultRaise2;
            defaultRaise.complete();
            left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
            recurringOrderDetailsViewModel = this.this$0;
            if (left.isRight()) {
            }
            RecurringOrderDetailsViewModel recurringOrderDetailsViewModel3222222 = this.this$0;
            if (left.isLeft()) {
            }
            return Unit.INSTANCE;
        } catch (Throwable th4) {
            th = th4;
            defaultRaise = defaultRaise2;
            defaultRaise.complete();
            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
        }
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = defaultRaise2;
        this.L$2 = SpillingKt.nullOutSpilledVariable(raise);
        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred2);
        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred3);
        this.L$5 = deferred;
        this.L$6 = await;
        this.I$0 = i3;
        this.I$1 = i2;
        this.I$2 = i;
        this.I$3 = i4;
        this.label = 2;
        Deferred deferred10 = deferred2;
        await2 = deferred10.await(this);
        if (await2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        Object obj5 = await;
        i5 = i;
        obj2 = obj5;
        Deferred deferred11 = deferred3;
        deferred4 = deferred10;
        deferred5 = deferred11;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = defaultRaise2;
        this.L$2 = SpillingKt.nullOutSpilledVariable(raise);
        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred4);
        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred5);
        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred);
        this.L$6 = obj2;
        this.L$7 = await2;
        this.I$0 = i3;
        this.I$1 = i2;
        this.I$2 = i5;
        this.I$3 = i4;
        this.label = 3;
        await3 = deferred.await(this);
        if (await3 != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4$lambda$3$lambda$2(RecurringOrderDetailsViewModel recurringOrderDetailsViewModel, TradingInstrumentBaseConfig tradingInstrumentBaseConfig) {
        recurringOrderDetailsViewModel.onEditOrder$app_playStoreRelease(tradingInstrumentBaseConfig);
        return Unit.INSTANCE;
    }
}
