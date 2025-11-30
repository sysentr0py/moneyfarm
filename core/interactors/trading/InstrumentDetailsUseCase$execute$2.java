package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.interactors.trading.InstrumentDetailsUseCase;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.XoPortfolioEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.trading.RecurringOrderStatusEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.model.DetailsInstrumentUIModel;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.model.UIMarketStatus;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentDetailsUseCase.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentUIModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.trading.InstrumentDetailsUseCase$execute$2", f = "InstrumentDetailsUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {28, 45, 46, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE, 50}, m = "invokeSuspend", n = {"$this$coroutineScope", "portfolio", "instrumentId", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "recurringPlanEnabled", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-InstrumentDetailsUseCase$execute$2$1", "$this$coroutineScope", "portfolio", "instrumentId", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "instrument", "market", "portfolioHoldings", "instrumentHoldings", "recurringPlanEnabled", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-InstrumentDetailsUseCase$execute$2$1", "$this$coroutineScope", "portfolio", "instrumentId", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "instrument", "market", "portfolioHoldings", "instrumentHoldings", "recurringPlanEnabled", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-InstrumentDetailsUseCase$execute$2$1", "$this$coroutineScope", "portfolio", "instrumentId", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "instrument", "market", "portfolioHoldings", "instrumentHoldings", "recurringPlanEnabled", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-InstrumentDetailsUseCase$execute$2$1", "$this$coroutineScope", "portfolio", "instrumentId", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "instrument", "market", "portfolioHoldings", "instrumentHoldings", "recurringPlanEnabled", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-InstrumentDetailsUseCase$execute$2$1"}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "Z$0", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$8", "L$9", "L$10", "L$11", "Z$0", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$8", "L$9", "L$10", "L$11", "Z$0", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "L$9", "Z$0", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes9.dex */
public final class InstrumentDetailsUseCase$execute$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends DetailsInstrumentUIModel>>, Object> {
    final /* synthetic */ InstrumentDetailsUseCase.Params $input;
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
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    final /* synthetic */ InstrumentDetailsUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentDetailsUseCase$execute$2(InstrumentDetailsUseCase.Params params, InstrumentDetailsUseCase instrumentDetailsUseCase, Continuation<? super InstrumentDetailsUseCase$execute$2> continuation) {
        super(2, continuation);
        this.$input = params;
        this.this$0 = instrumentDetailsUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InstrumentDetailsUseCase$execute$2 instrumentDetailsUseCase$execute$2 = new InstrumentDetailsUseCase$execute$2(this.$input, this.this$0, continuation);
        instrumentDetailsUseCase$execute$2.L$0 = obj;
        return instrumentDetailsUseCase$execute$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends DetailsInstrumentUIModel>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Either<? extends MfErrorEntity, DetailsInstrumentUIModel>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, DetailsInstrumentUIModel>> continuation) {
        return ((InstrumentDetailsUseCase$execute$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:1|(6:(1:(2:73|(1:(1:(1:(7:78|79|80|81|33|34|35)(2:82|83))(10:84|85|86|87|25|26|(2:28|(3:30|(4:32|33|34|35)|55))|45|34|35))(7:93|94|95|21|22|(7:24|25|26|(0)|45|34|35)|55))(6:96|97|98|16|17|(2:19|55)(5:20|21|22|(0)|55)))(4:4|5|6|7))(6:103|104|105|106|(1:108)|55)|11|12|13|(4:15|16|17|(0)(0))|55)|8|9|10|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x047f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0480, code lost:
    
        r21 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0479, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x047a, code lost:
    
        r21 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x0197: MOVE (r6 I:??[OBJECT, ARRAY]) = (r22 I:??[OBJECT, ARRAY]), block:B:102:0x0197 */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x019c: MOVE (r6 I:??[OBJECT, ARRAY]) = (r22 I:??[OBJECT, ARRAY]), block:B:100:0x019c */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x03b6 A[Catch: all -> 0x0465, RaiseCancellationException -> 0x0468, TryCatch #15 {RaiseCancellationException -> 0x0468, all -> 0x0465, blocks: (B:26:0x03b2, B:28:0x03b6, B:30:0x03bc), top: B:25:0x03b2 }] */
    /* JADX WARN: Type inference failed for: r0v70, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r10v8, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r8v19, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r9v24, types: [arrow.core.raise.Raise] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InstrumentDetailsUseCase instrumentDetailsUseCase;
        DefaultRaise defaultRaise;
        InstrumentRepository instrumentRepository;
        Object instrumentDetails$default;
        InstrumentDetailsUseCase$execute$2 instrumentDetailsUseCase$execute$2;
        PortfolioDefinition portfolioDefinition;
        boolean z;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        int i;
        int i2;
        int i3;
        String str;
        DefaultRaise defaultRaise4;
        int i4;
        DefaultRaise defaultRaise5;
        UIMarketStatus uIMarketStatus;
        TradingRecurringOrderEntity tradingRecurringOrderEntity;
        DetailedInstrumentEntity detailedInstrumentEntity;
        StockDetailUIModel stockDetailUIModel;
        StockDetailUIModel stockDetailUIModel2;
        Raise raise;
        DetailedInstrumentEntity detailedInstrumentEntity2;
        Object obj2;
        Deferred deferred;
        CoroutineScope coroutineScope;
        Deferred deferred2;
        InstrumentDetailsUseCase instrumentDetailsUseCase2;
        DefaultRaise defaultRaise6;
        DetailedInstrumentEntity detailedInstrumentEntity3;
        Raise raise2;
        Object obj3;
        StockDetailUIModel stockDetailUIModel3;
        int i5;
        StockDetailUIModel stockDetailUIModel4;
        Deferred deferred3;
        boolean z2;
        int i6;
        String str2;
        int i7;
        int i8;
        PortfolioDefinition portfolioDefinition2;
        Lazy lazy;
        int i9;
        Object obj4;
        Deferred deferred4;
        StockDetailUIModelUseCase stockDetailUIModelUseCase;
        StockDetailUIModel stockDetailUIModel5;
        PortfolioDefinition portfolioDefinition3;
        DefaultRaise defaultRaise7;
        DetailedInstrumentEntity detailedInstrumentEntity4;
        int i10;
        PortfolioDefinition portfolioDefinition4;
        DetailedInstrumentEntity detailedInstrumentEntity5;
        Deferred deferred5;
        int i11;
        Object obj5;
        Object obj6;
        DetailedInstrumentEntity detailedInstrumentEntity6;
        StockDetailUIModelUseCase stockDetailUIModelUseCase2;
        DetailedInstrumentEntity detailedInstrumentEntity7;
        boolean z3;
        PortfolioDefinition portfolioDefinition5;
        int i12;
        PortfolioDefinition portfolioDefinition6;
        Deferred deferred6;
        StockDetailUIModelUseCase stockDetailUIModelUseCase3;
        Object await;
        DetailedInstrumentEntity detailedInstrumentEntity8;
        DefaultRaise defaultRaise8;
        PortfolioDefinition portfolioDefinition7;
        int i13;
        int i14;
        Deferred async$default;
        Deferred async$default2;
        Deferred async$default3;
        StockDetailUIModelUseCase stockDetailUIModelUseCase4;
        DefaultRaise defaultRaise9;
        DefaultRaise defaultRaise10;
        CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i15 = this.label;
        try {
            if (i15 == 0) {
                ResultKt.throwOnFailure(obj);
                InstrumentDetailsUseCase.Params params = this.$input;
                PortfolioDefinition portfolio = params.getPortfolio();
                String instrumentId = params.getInstrumentId();
                boolean recurringPlanEnabled = params.getRecurringPlanEnabled();
                instrumentDetailsUseCase = this.this$0;
                DefaultRaise defaultRaise11 = new DefaultRaise(false);
                try {
                    DefaultRaise defaultRaise12 = defaultRaise11;
                    instrumentRepository = instrumentDetailsUseCase.instrumentRepository;
                    this.L$0 = coroutineScope2;
                    this.L$1 = portfolio;
                    this.L$2 = instrumentId;
                    this.L$3 = instrumentDetailsUseCase;
                    this.L$4 = defaultRaise11;
                    this.L$5 = defaultRaise12;
                    this.L$6 = defaultRaise12;
                    this.Z$0 = recurringPlanEnabled;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.I$3 = 0;
                    this.label = 1;
                    instrumentDetails$default = InstrumentRepository.getInstrumentDetails$default(instrumentRepository, instrumentId, null, this, 2, null);
                    instrumentDetailsUseCase$execute$2 = this;
                    if (instrumentDetails$default != coroutine_suspended) {
                        portfolioDefinition = portfolio;
                        z = recurringPlanEnabled;
                        defaultRaise2 = defaultRaise12;
                        defaultRaise3 = defaultRaise2;
                        i = 0;
                        i2 = 0;
                        i3 = 0;
                        str = instrumentId;
                        defaultRaise4 = defaultRaise11;
                        i4 = 0;
                    }
                    return coroutine_suspended;
                } catch (RaiseCancellationException e) {
                    e = e;
                    defaultRaise = defaultRaise11;
                    defaultRaise.complete();
                    return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                } catch (Throwable th) {
                    th = th;
                    defaultRaise = defaultRaise11;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
            }
            if (i15 != 1) {
                try {
                    if (i15 == 2) {
                        int i16 = this.I$3;
                        int i17 = this.I$2;
                        int i18 = this.I$1;
                        i6 = this.I$0;
                        boolean z4 = this.Z$0;
                        DetailedInstrumentEntity detailedInstrumentEntity9 = (DetailedInstrumentEntity) this.L$12;
                        Deferred deferred7 = (Deferred) this.L$11;
                        Deferred deferred8 = (Deferred) this.L$10;
                        Deferred deferred9 = (Deferred) this.L$9;
                        DetailedInstrumentEntity detailedInstrumentEntity10 = (DetailedInstrumentEntity) this.L$8;
                        PortfolioDefinition portfolioDefinition8 = (PortfolioDefinition) this.L$7;
                        StockDetailUIModelUseCase stockDetailUIModelUseCase5 = (StockDetailUIModelUseCase) this.L$6;
                        ?? r10 = (Raise) this.L$5;
                        DefaultRaise defaultRaise13 = (DefaultRaise) this.L$4;
                        InstrumentDetailsUseCase instrumentDetailsUseCase3 = (InstrumentDetailsUseCase) this.L$3;
                        String str3 = (String) this.L$2;
                        PortfolioDefinition portfolioDefinition9 = (PortfolioDefinition) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        portfolioDefinition5 = portfolioDefinition9;
                        deferred6 = deferred9;
                        stockDetailUIModelUseCase2 = stockDetailUIModelUseCase5;
                        detailedInstrumentEntity6 = detailedInstrumentEntity10;
                        str = str3;
                        obj5 = coroutine_suspended;
                        i10 = i17;
                        portfolioDefinition6 = portfolioDefinition8;
                        instrumentDetailsUseCase$execute$2 = this;
                        defaultRaise5 = defaultRaise13;
                        coroutineScope = coroutineScope2;
                        i11 = i16;
                        obj6 = obj;
                        deferred5 = deferred8;
                        detailedInstrumentEntity7 = detailedInstrumentEntity9;
                        defaultRaise7 = r10;
                        instrumentDetailsUseCase = instrumentDetailsUseCase3;
                        deferred = deferred7;
                        z3 = z4;
                        i12 = i18;
                        try {
                            StockDetailUIModel invoke = stockDetailUIModelUseCase2.invoke(portfolioDefinition6, detailedInstrumentEntity7, (PortfolioDefinition.Holding) obj6);
                            stockDetailUIModelUseCase3 = instrumentDetailsUseCase.stockDetailUIModelUseCase;
                            instrumentDetailsUseCase$execute$2.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            instrumentDetailsUseCase$execute$2.L$1 = portfolioDefinition5;
                            instrumentDetailsUseCase$execute$2.L$2 = str;
                            instrumentDetailsUseCase$execute$2.L$3 = instrumentDetailsUseCase;
                            instrumentDetailsUseCase$execute$2.L$4 = defaultRaise5;
                            instrumentDetailsUseCase$execute$2.L$5 = defaultRaise7;
                            instrumentDetailsUseCase$execute$2.L$6 = stockDetailUIModelUseCase3;
                            instrumentDetailsUseCase$execute$2.L$7 = portfolioDefinition5;
                            instrumentDetailsUseCase$execute$2.L$8 = detailedInstrumentEntity6;
                            instrumentDetailsUseCase$execute$2.L$9 = deferred6;
                            instrumentDetailsUseCase$execute$2.L$10 = SpillingKt.nullOutSpilledVariable(deferred5);
                            instrumentDetailsUseCase$execute$2.L$11 = SpillingKt.nullOutSpilledVariable(deferred);
                            instrumentDetailsUseCase$execute$2.L$12 = detailedInstrumentEntity6;
                            instrumentDetailsUseCase$execute$2.L$13 = invoke;
                            instrumentDetailsUseCase$execute$2.Z$0 = z3;
                            instrumentDetailsUseCase$execute$2.I$0 = i6;
                            instrumentDetailsUseCase$execute$2.I$1 = i12;
                            instrumentDetailsUseCase$execute$2.I$2 = i10;
                            int i19 = i11;
                            instrumentDetailsUseCase$execute$2.I$3 = i19;
                            instrumentDetailsUseCase$execute$2.label = 3;
                            Deferred deferred10 = deferred5;
                            deferred4 = deferred6;
                            await = deferred10.await(instrumentDetailsUseCase$execute$2);
                            PortfolioDefinition portfolioDefinition10 = portfolioDefinition5;
                            coroutine_suspended = obj5;
                            if (await != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj = await;
                            obj4 = coroutine_suspended;
                            i9 = i19;
                            detailedInstrumentEntity5 = detailedInstrumentEntity6;
                            detailedInstrumentEntity4 = detailedInstrumentEntity5;
                            stockDetailUIModelUseCase = stockDetailUIModelUseCase3;
                            i7 = i12;
                            z2 = z3;
                            portfolioDefinition3 = portfolioDefinition10;
                            deferred2 = deferred10;
                            stockDetailUIModel5 = invoke;
                            portfolioDefinition4 = portfolioDefinition3;
                            StockDetailUIModel invoke2 = stockDetailUIModelUseCase.invoke(portfolioDefinition3, detailedInstrumentEntity5, (PortfolioDefinition.Holding) obj);
                            instrumentDetailsUseCase$execute$2.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            instrumentDetailsUseCase$execute$2.L$1 = portfolioDefinition4;
                            instrumentDetailsUseCase$execute$2.L$2 = str;
                            instrumentDetailsUseCase$execute$2.L$3 = instrumentDetailsUseCase;
                            instrumentDetailsUseCase$execute$2.L$4 = defaultRaise5;
                            instrumentDetailsUseCase$execute$2.L$5 = defaultRaise7;
                            instrumentDetailsUseCase$execute$2.L$6 = detailedInstrumentEntity4;
                            instrumentDetailsUseCase$execute$2.L$7 = SpillingKt.nullOutSpilledVariable(deferred4);
                            instrumentDetailsUseCase$execute$2.L$8 = SpillingKt.nullOutSpilledVariable(deferred2);
                            instrumentDetailsUseCase$execute$2.L$9 = SpillingKt.nullOutSpilledVariable(deferred);
                            instrumentDetailsUseCase$execute$2.L$10 = stockDetailUIModel5;
                            instrumentDetailsUseCase$execute$2.L$11 = invoke2;
                            instrumentDetailsUseCase$execute$2.L$12 = null;
                            instrumentDetailsUseCase$execute$2.L$13 = null;
                            instrumentDetailsUseCase$execute$2.Z$0 = z2;
                            instrumentDetailsUseCase$execute$2.I$0 = i6;
                            instrumentDetailsUseCase$execute$2.I$1 = i7;
                            instrumentDetailsUseCase$execute$2.I$2 = i10;
                            i5 = i9;
                            instrumentDetailsUseCase$execute$2.I$3 = i5;
                            instrumentDetailsUseCase$execute$2.label = 4;
                            Deferred deferred11 = deferred4;
                            obj3 = deferred11.await(instrumentDetailsUseCase$execute$2);
                            DetailedInstrumentEntity detailedInstrumentEntity11 = detailedInstrumentEntity4;
                            coroutine_suspended = obj4;
                            if (obj3 != coroutine_suspended) {
                            }
                            return coroutine_suspended;
                        } catch (RaiseCancellationException e2) {
                            e = e2;
                            defaultRaise = defaultRaise5;
                            defaultRaise.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        } catch (Throwable th2) {
                            th = th2;
                            defaultRaise = defaultRaise5;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    if (i15 == 3) {
                        int i20 = this.I$3;
                        int i21 = this.I$2;
                        i7 = this.I$1;
                        i6 = this.I$0;
                        z2 = this.Z$0;
                        StockDetailUIModel stockDetailUIModel6 = (StockDetailUIModel) this.L$13;
                        DetailedInstrumentEntity detailedInstrumentEntity12 = (DetailedInstrumentEntity) this.L$12;
                        Deferred deferred12 = (Deferred) this.L$11;
                        Deferred deferred13 = (Deferred) this.L$10;
                        Deferred deferred14 = (Deferred) this.L$9;
                        DetailedInstrumentEntity detailedInstrumentEntity13 = (DetailedInstrumentEntity) this.L$8;
                        PortfolioDefinition portfolioDefinition11 = (PortfolioDefinition) this.L$7;
                        StockDetailUIModelUseCase stockDetailUIModelUseCase6 = (StockDetailUIModelUseCase) this.L$6;
                        ?? r0 = (Raise) this.L$5;
                        DefaultRaise defaultRaise14 = (DefaultRaise) this.L$4;
                        InstrumentDetailsUseCase instrumentDetailsUseCase4 = (InstrumentDetailsUseCase) this.L$3;
                        String str4 = (String) this.L$2;
                        PortfolioDefinition portfolioDefinition12 = (PortfolioDefinition) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        stockDetailUIModel5 = stockDetailUIModel6;
                        defaultRaise7 = r0;
                        deferred2 = deferred13;
                        stockDetailUIModelUseCase = stockDetailUIModelUseCase6;
                        portfolioDefinition3 = portfolioDefinition11;
                        i9 = i20;
                        deferred4 = deferred14;
                        str = str4;
                        obj4 = coroutine_suspended;
                        detailedInstrumentEntity4 = detailedInstrumentEntity13;
                        instrumentDetailsUseCase$execute$2 = this;
                        defaultRaise5 = defaultRaise14;
                        coroutineScope = coroutineScope2;
                        i10 = i21;
                        portfolioDefinition4 = portfolioDefinition12;
                        detailedInstrumentEntity5 = detailedInstrumentEntity12;
                        instrumentDetailsUseCase = instrumentDetailsUseCase4;
                        deferred = deferred12;
                        StockDetailUIModel invoke22 = stockDetailUIModelUseCase.invoke(portfolioDefinition3, detailedInstrumentEntity5, (PortfolioDefinition.Holding) obj);
                        instrumentDetailsUseCase$execute$2.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        instrumentDetailsUseCase$execute$2.L$1 = portfolioDefinition4;
                        instrumentDetailsUseCase$execute$2.L$2 = str;
                        instrumentDetailsUseCase$execute$2.L$3 = instrumentDetailsUseCase;
                        instrumentDetailsUseCase$execute$2.L$4 = defaultRaise5;
                        instrumentDetailsUseCase$execute$2.L$5 = defaultRaise7;
                        instrumentDetailsUseCase$execute$2.L$6 = detailedInstrumentEntity4;
                        instrumentDetailsUseCase$execute$2.L$7 = SpillingKt.nullOutSpilledVariable(deferred4);
                        instrumentDetailsUseCase$execute$2.L$8 = SpillingKt.nullOutSpilledVariable(deferred2);
                        instrumentDetailsUseCase$execute$2.L$9 = SpillingKt.nullOutSpilledVariable(deferred);
                        instrumentDetailsUseCase$execute$2.L$10 = stockDetailUIModel5;
                        instrumentDetailsUseCase$execute$2.L$11 = invoke22;
                        instrumentDetailsUseCase$execute$2.L$12 = null;
                        instrumentDetailsUseCase$execute$2.L$13 = null;
                        instrumentDetailsUseCase$execute$2.Z$0 = z2;
                        instrumentDetailsUseCase$execute$2.I$0 = i6;
                        instrumentDetailsUseCase$execute$2.I$1 = i7;
                        instrumentDetailsUseCase$execute$2.I$2 = i10;
                        i5 = i9;
                        instrumentDetailsUseCase$execute$2.I$3 = i5;
                        instrumentDetailsUseCase$execute$2.label = 4;
                        Deferred deferred112 = deferred4;
                        obj3 = deferred112.await(instrumentDetailsUseCase$execute$2);
                        DetailedInstrumentEntity detailedInstrumentEntity112 = detailedInstrumentEntity4;
                        coroutine_suspended = obj4;
                        if (obj3 != coroutine_suspended) {
                            instrumentDetailsUseCase2 = instrumentDetailsUseCase;
                            stockDetailUIModel3 = stockDetailUIModel5;
                            raise2 = defaultRaise7;
                            stockDetailUIModel4 = invoke22;
                            portfolioDefinition2 = portfolioDefinition4;
                            i8 = i10;
                            deferred3 = deferred112;
                            defaultRaise6 = defaultRaise5;
                            str2 = str;
                            detailedInstrumentEntity3 = detailedInstrumentEntity112;
                            uIMarketStatus = (UIMarketStatus) obj3;
                            if (z2) {
                            }
                            stockDetailUIModel2 = stockDetailUIModel4;
                            stockDetailUIModel = stockDetailUIModel3;
                            detailedInstrumentEntity = detailedInstrumentEntity3;
                            defaultRaise = defaultRaise6;
                            tradingRecurringOrderEntity = null;
                            DetailsInstrumentUIModel detailsInstrumentUIModel = new DetailsInstrumentUIModel(stockDetailUIModel2, stockDetailUIModel, detailedInstrumentEntity, uIMarketStatus, tradingRecurringOrderEntity);
                            defaultRaise.complete();
                            return new Either.Right(detailsInstrumentUIModel);
                        }
                        return coroutine_suspended;
                    }
                    if (i15 != 4) {
                        if (i15 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        UIMarketStatus uIMarketStatus2 = (UIMarketStatus) this.L$12;
                        stockDetailUIModel2 = (StockDetailUIModel) this.L$11;
                        stockDetailUIModel = (StockDetailUIModel) this.L$10;
                        detailedInstrumentEntity2 = (DetailedInstrumentEntity) this.L$6;
                        raise = (Raise) this.L$5;
                        defaultRaise = (DefaultRaise) this.L$3;
                        try {
                            ResultKt.throwOnFailure(obj);
                            uIMarketStatus = uIMarketStatus2;
                            obj2 = obj;
                            detailedInstrumentEntity = detailedInstrumentEntity2;
                            tradingRecurringOrderEntity = (TradingRecurringOrderEntity) CollectionsKt.firstOrNull(((PaginateEntity) raise.bind((Either) obj2)).getItems());
                            DetailsInstrumentUIModel detailsInstrumentUIModel2 = new DetailsInstrumentUIModel(stockDetailUIModel2, stockDetailUIModel, detailedInstrumentEntity, uIMarketStatus, tradingRecurringOrderEntity);
                            defaultRaise.complete();
                            return new Either.Right(detailsInstrumentUIModel2);
                        } catch (RaiseCancellationException e3) {
                            e = e3;
                            defaultRaise.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        } catch (Throwable th3) {
                            th = th3;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    int i22 = this.I$3;
                    i8 = this.I$2;
                    i7 = this.I$1;
                    i6 = this.I$0;
                    z2 = this.Z$0;
                    StockDetailUIModel stockDetailUIModel7 = (StockDetailUIModel) this.L$11;
                    stockDetailUIModel3 = (StockDetailUIModel) this.L$10;
                    Deferred deferred15 = (Deferred) this.L$9;
                    Deferred deferred16 = (Deferred) this.L$8;
                    Deferred deferred17 = (Deferred) this.L$7;
                    detailedInstrumentEntity3 = (DetailedInstrumentEntity) this.L$6;
                    raise2 = (Raise) this.L$5;
                    DefaultRaise defaultRaise15 = (DefaultRaise) this.L$4;
                    instrumentDetailsUseCase2 = (InstrumentDetailsUseCase) this.L$3;
                    String str5 = (String) this.L$2;
                    portfolioDefinition2 = (PortfolioDefinition) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        instrumentDetailsUseCase$execute$2 = this;
                        str2 = str5;
                        deferred2 = deferred16;
                        defaultRaise6 = defaultRaise15;
                        coroutineScope = coroutineScope2;
                        deferred3 = deferred17;
                        stockDetailUIModel4 = stockDetailUIModel7;
                        deferred = deferred15;
                        i5 = i22;
                        obj3 = obj;
                        try {
                            uIMarketStatus = (UIMarketStatus) obj3;
                            if (z2) {
                                String str6 = str2;
                                if (portfolioDefinition2 instanceof XoPortfolioEntity) {
                                    lazy = instrumentDetailsUseCase2.tradingRepository;
                                    TradingRepository tradingRepository = (TradingRepository) lazy.getValue();
                                    String id = ((XoPortfolioEntity) portfolioDefinition2).getId();
                                    RecurringOrderStatusEntity recurringOrderStatusEntity = RecurringOrderStatusEntity.Active;
                                    Integer boxInt = Boxing.boxInt(0);
                                    Integer boxInt2 = Boxing.boxInt(1);
                                    instrumentDetailsUseCase$execute$2.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    instrumentDetailsUseCase$execute$2.L$1 = SpillingKt.nullOutSpilledVariable(portfolioDefinition2);
                                    instrumentDetailsUseCase$execute$2.L$2 = SpillingKt.nullOutSpilledVariable(str6);
                                    instrumentDetailsUseCase$execute$2.L$3 = defaultRaise6;
                                    instrumentDetailsUseCase$execute$2.L$4 = SpillingKt.nullOutSpilledVariable(raise2);
                                    instrumentDetailsUseCase$execute$2.L$5 = raise2;
                                    instrumentDetailsUseCase$execute$2.L$6 = detailedInstrumentEntity3;
                                    instrumentDetailsUseCase$execute$2.L$7 = SpillingKt.nullOutSpilledVariable(deferred3);
                                    instrumentDetailsUseCase$execute$2.L$8 = SpillingKt.nullOutSpilledVariable(deferred2);
                                    instrumentDetailsUseCase$execute$2.L$9 = SpillingKt.nullOutSpilledVariable(deferred);
                                    instrumentDetailsUseCase$execute$2.L$10 = stockDetailUIModel3;
                                    instrumentDetailsUseCase$execute$2.L$11 = stockDetailUIModel4;
                                    instrumentDetailsUseCase$execute$2.L$12 = uIMarketStatus;
                                    instrumentDetailsUseCase$execute$2.Z$0 = z2;
                                    instrumentDetailsUseCase$execute$2.I$0 = i6;
                                    instrumentDetailsUseCase$execute$2.I$1 = i7;
                                    instrumentDetailsUseCase$execute$2.I$2 = i8;
                                    instrumentDetailsUseCase$execute$2.I$3 = i5;
                                    instrumentDetailsUseCase$execute$2.label = 5;
                                    obj2 = tradingRepository.getRecurringTradingOrders(id, recurringOrderStatusEntity, str6, boxInt, boxInt2, instrumentDetailsUseCase$execute$2);
                                    if (obj2 != coroutine_suspended) {
                                        stockDetailUIModel2 = stockDetailUIModel4;
                                        stockDetailUIModel = stockDetailUIModel3;
                                        raise = raise2;
                                        detailedInstrumentEntity2 = detailedInstrumentEntity3;
                                        defaultRaise = defaultRaise6;
                                        detailedInstrumentEntity = detailedInstrumentEntity2;
                                        tradingRecurringOrderEntity = (TradingRecurringOrderEntity) CollectionsKt.firstOrNull(((PaginateEntity) raise.bind((Either) obj2)).getItems());
                                        DetailsInstrumentUIModel detailsInstrumentUIModel22 = new DetailsInstrumentUIModel(stockDetailUIModel2, stockDetailUIModel, detailedInstrumentEntity, uIMarketStatus, tradingRecurringOrderEntity);
                                        defaultRaise.complete();
                                        return new Either.Right(detailsInstrumentUIModel22);
                                    }
                                    return coroutine_suspended;
                                }
                            }
                            stockDetailUIModel2 = stockDetailUIModel4;
                            stockDetailUIModel = stockDetailUIModel3;
                            detailedInstrumentEntity = detailedInstrumentEntity3;
                            defaultRaise = defaultRaise6;
                            tradingRecurringOrderEntity = null;
                            DetailsInstrumentUIModel detailsInstrumentUIModel222 = new DetailsInstrumentUIModel(stockDetailUIModel2, stockDetailUIModel, detailedInstrumentEntity, uIMarketStatus, tradingRecurringOrderEntity);
                            defaultRaise.complete();
                            return new Either.Right(detailsInstrumentUIModel222);
                        } catch (RaiseCancellationException e4) {
                            e = e4;
                            defaultRaise = defaultRaise6;
                            defaultRaise.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        } catch (Throwable th4) {
                            th = th4;
                            defaultRaise = defaultRaise6;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    } catch (RaiseCancellationException e5) {
                        e = e5;
                        defaultRaise = defaultRaise15;
                        defaultRaise.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    } catch (Throwable th5) {
                        th = th5;
                        defaultRaise = defaultRaise15;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                } catch (RaiseCancellationException e6) {
                    e = e6;
                    defaultRaise = defaultRaise10;
                } catch (Throwable th6) {
                    th = th6;
                    defaultRaise = defaultRaise9;
                }
            } else {
                int i23 = this.I$3;
                int i24 = this.I$2;
                int i25 = this.I$1;
                int i26 = this.I$0;
                z = this.Z$0;
                ?? r8 = (Raise) this.L$6;
                ?? r9 = (Raise) this.L$5;
                DefaultRaise defaultRaise16 = (DefaultRaise) this.L$4;
                InstrumentDetailsUseCase instrumentDetailsUseCase5 = (InstrumentDetailsUseCase) this.L$3;
                str = (String) this.L$2;
                PortfolioDefinition portfolioDefinition13 = (PortfolioDefinition) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    i3 = i26;
                    portfolioDefinition = portfolioDefinition13;
                    instrumentDetailsUseCase$execute$2 = this;
                    defaultRaise3 = r9;
                    i2 = i24;
                    defaultRaise4 = defaultRaise16;
                    instrumentDetailsUseCase = instrumentDetailsUseCase5;
                    i4 = i25;
                    defaultRaise2 = r8;
                    i = i23;
                    instrumentDetails$default = obj;
                } catch (RaiseCancellationException e7) {
                    e = e7;
                    defaultRaise = defaultRaise16;
                    defaultRaise.complete();
                    return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                } catch (Throwable th7) {
                    th = th7;
                    defaultRaise = defaultRaise16;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
            }
            async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new InstrumentDetailsUseCase$execute$2$1$market$1(instrumentDetailsUseCase, detailedInstrumentEntity8, null), 3, null);
            async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new InstrumentDetailsUseCase$execute$2$1$portfolioHoldings$1(instrumentDetailsUseCase, str, portfolioDefinition7, null), 3, null);
            async$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new InstrumentDetailsUseCase$execute$2$1$instrumentHoldings$1(instrumentDetailsUseCase, str, portfolioDefinition7, null), 3, null);
            stockDetailUIModelUseCase4 = instrumentDetailsUseCase.stockDetailUIModelUseCase;
            instrumentDetailsUseCase$execute$2.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope2);
            instrumentDetailsUseCase$execute$2.L$1 = portfolioDefinition7;
            instrumentDetailsUseCase$execute$2.L$2 = str;
            instrumentDetailsUseCase$execute$2.L$3 = instrumentDetailsUseCase;
            instrumentDetailsUseCase$execute$2.L$4 = defaultRaise8;
            instrumentDetailsUseCase$execute$2.L$5 = defaultRaise7;
            instrumentDetailsUseCase$execute$2.L$6 = stockDetailUIModelUseCase4;
            instrumentDetailsUseCase$execute$2.L$7 = portfolioDefinition7;
            instrumentDetailsUseCase$execute$2.L$8 = detailedInstrumentEntity8;
            instrumentDetailsUseCase$execute$2.L$9 = async$default;
            instrumentDetailsUseCase$execute$2.L$10 = async$default2;
            instrumentDetailsUseCase$execute$2.L$11 = SpillingKt.nullOutSpilledVariable(async$default3);
            instrumentDetailsUseCase$execute$2.L$12 = detailedInstrumentEntity8;
            instrumentDetailsUseCase$execute$2.Z$0 = z3;
            i6 = i3;
            instrumentDetailsUseCase$execute$2.I$0 = i6;
            i12 = i4;
            instrumentDetailsUseCase$execute$2.I$1 = i12;
            i10 = i14;
            instrumentDetailsUseCase$execute$2.I$2 = i10;
            instrumentDetailsUseCase$execute$2.I$3 = i13;
            instrumentDetailsUseCase$execute$2.label = 2;
            Object await2 = async$default3.await(instrumentDetailsUseCase$execute$2);
            coroutine_suspended = coroutine_suspended;
            if (await2 != coroutine_suspended) {
                obj6 = await2;
                deferred6 = async$default;
                stockDetailUIModelUseCase2 = stockDetailUIModelUseCase4;
                defaultRaise5 = defaultRaise8;
                coroutineScope = coroutineScope2;
                obj5 = coroutine_suspended;
                portfolioDefinition6 = portfolioDefinition7;
                portfolioDefinition5 = portfolioDefinition6;
                i11 = i13;
                detailedInstrumentEntity7 = detailedInstrumentEntity8;
                deferred = async$default3;
                deferred5 = async$default2;
                detailedInstrumentEntity6 = detailedInstrumentEntity7;
                StockDetailUIModel invoke3 = stockDetailUIModelUseCase2.invoke(portfolioDefinition6, detailedInstrumentEntity7, (PortfolioDefinition.Holding) obj6);
                stockDetailUIModelUseCase3 = instrumentDetailsUseCase.stockDetailUIModelUseCase;
                instrumentDetailsUseCase$execute$2.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                instrumentDetailsUseCase$execute$2.L$1 = portfolioDefinition5;
                instrumentDetailsUseCase$execute$2.L$2 = str;
                instrumentDetailsUseCase$execute$2.L$3 = instrumentDetailsUseCase;
                instrumentDetailsUseCase$execute$2.L$4 = defaultRaise5;
                instrumentDetailsUseCase$execute$2.L$5 = defaultRaise7;
                instrumentDetailsUseCase$execute$2.L$6 = stockDetailUIModelUseCase3;
                instrumentDetailsUseCase$execute$2.L$7 = portfolioDefinition5;
                instrumentDetailsUseCase$execute$2.L$8 = detailedInstrumentEntity6;
                instrumentDetailsUseCase$execute$2.L$9 = deferred6;
                instrumentDetailsUseCase$execute$2.L$10 = SpillingKt.nullOutSpilledVariable(deferred5);
                instrumentDetailsUseCase$execute$2.L$11 = SpillingKt.nullOutSpilledVariable(deferred);
                instrumentDetailsUseCase$execute$2.L$12 = detailedInstrumentEntity6;
                instrumentDetailsUseCase$execute$2.L$13 = invoke3;
                instrumentDetailsUseCase$execute$2.Z$0 = z3;
                instrumentDetailsUseCase$execute$2.I$0 = i6;
                instrumentDetailsUseCase$execute$2.I$1 = i12;
                instrumentDetailsUseCase$execute$2.I$2 = i10;
                int i192 = i11;
                instrumentDetailsUseCase$execute$2.I$3 = i192;
                instrumentDetailsUseCase$execute$2.label = 3;
                Deferred deferred102 = deferred5;
                deferred4 = deferred6;
                await = deferred102.await(instrumentDetailsUseCase$execute$2);
                PortfolioDefinition portfolioDefinition102 = portfolioDefinition5;
                coroutine_suspended = obj5;
                if (await != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        } catch (RaiseCancellationException e8) {
            e = e8;
            DefaultRaise defaultRaise17 = defaultRaise8;
            defaultRaise = defaultRaise17;
            defaultRaise.complete();
            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
        } catch (Throwable th8) {
            th = th8;
            DefaultRaise defaultRaise18 = defaultRaise8;
            defaultRaise = defaultRaise18;
            defaultRaise.complete();
            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
        }
        detailedInstrumentEntity8 = (DetailedInstrumentEntity) defaultRaise2.bind((Either) instrumentDetails$default);
        defaultRaise8 = defaultRaise4;
        portfolioDefinition7 = portfolioDefinition;
        i13 = i;
        defaultRaise7 = defaultRaise3;
        i14 = i2;
        z3 = z;
    }
}
