package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.trading.CancellationOperation;
import com.moneyfarm.domain.entities.trading.TradingCancellation;
import com.moneyfarm.domain.entities.trading.TradingOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.moneyfarm.domain.entities.trading.TradingStatus;
import com.moneyfarm.domain.entities.trading.TradingStatusKt;
import com.moneyfarm.domain.interactor.UseCase;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.order.model.OrderMapperKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingOrdersListUseCase.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u00112\u0006\u0010\u0013\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/TradingOrdersListUseCase;", "Lcom/moneyfarm/domain/interactor/UseCase;", "Lcom/moneyfarm/core/interactors/trading/OrderFilter;", "Lcom/moneyfarm/core/interactors/trading/PageOrderList;", "instrumentRepository", "Lcom/moneyfarm/domain/repository/InstrumentRepository;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/InstrumentRepository;Lcom/moneyfarm/domain/repository/TradingRepository;)V", "defaultTradingCancellation", "Lcom/moneyfarm/domain/entities/trading/TradingCancellation;", "getDefaultTradingCancellation", "()Lcom/moneyfarm/domain/entities/trading/TradingCancellation;", "defaultTradingCancellation$delegate", "Lkotlin/Lazy;", "execute", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "input", "(Lcom/moneyfarm/core/interactors/trading/OrderFilter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingOrdersListUseCase implements UseCase<OrderFilter, PageOrderList> {
    public static final int $stable = 8;

    /* renamed from: defaultTradingCancellation$delegate, reason: from kotlin metadata */
    private final Lazy defaultTradingCancellation;
    private final InstrumentRepository instrumentRepository;
    private final TradingRepository tradingRepository;

    public TradingOrdersListUseCase(InstrumentRepository instrumentRepository, TradingRepository tradingRepository) {
        Intrinsics.checkNotNullParameter(instrumentRepository, "instrumentRepository");
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        this.instrumentRepository = instrumentRepository;
        this.tradingRepository = tradingRepository;
        this.defaultTradingCancellation = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.core.interactors.trading.TradingOrdersListUseCase$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TradingCancellation defaultTradingCancellation_delegate$lambda$0;
                defaultTradingCancellation_delegate$lambda$0 = TradingOrdersListUseCase.defaultTradingCancellation_delegate$lambda$0();
                return defaultTradingCancellation_delegate$lambda$0;
            }
        });
    }

    @Override // com.moneyfarm.domain.interactor.UseCase
    public /* bridge */ /* synthetic */ Object execute(OrderFilter orderFilter, Continuation<? super Either<? extends MfErrorEntity, ? extends PageOrderList>> continuation) {
        return execute2(orderFilter, (Continuation<? super Either<? extends MfErrorEntity, PageOrderList>>) continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TradingCancellation defaultTradingCancellation_delegate$lambda$0() {
        return new TradingCancellation(null, null, CancellationOperation.None);
    }

    private final TradingCancellation getDefaultTradingCancellation() {
        return (TradingCancellation) this.defaultTradingCancellation.getValue();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(4:(2:3|(10:5|6|7|(1:(1:(1:(13:12|13|14|15|(2:57|(1:59)(2:60|61))(1:17)|18|19|20|21|22|23|24|(3:26|(4:28|29|30|(4:32|33|34|(11:36|15|(0)(0)|18|19|20|21|22|23|24|(3:50|51|52)(0)))(8:37|19|20|21|22|23|24|(0)(0)))|49)(0))(2:63|64))(7:65|66|67|68|29|30|(0)(0)))(3:74|75|76))(5:79|80|81|(1:83)|49)|77|78|22|23|24|(0)(0)))|23|24|(0)(0))|91|6|7|(0)(0)|77|78|22|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x012c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0129, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x02d9 A[Catch: all -> 0x0129, RaiseCancellationException -> 0x012c, TryCatch #8 {RaiseCancellationException -> 0x012c, all -> 0x0129, blocks: (B:13:0x0077, B:15:0x02d1, B:17:0x02d9, B:20:0x0326, B:34:0x02b4, B:37:0x030d, B:57:0x02f6, B:59:0x02fa, B:60:0x0307, B:61:0x030c, B:75:0x011e, B:77:0x0191), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01c3 A[Catch: all -> 0x035e, RaiseCancellationException -> 0x0362, TRY_LEAVE, TryCatch #6 {RaiseCancellationException -> 0x0362, all -> 0x035e, blocks: (B:24:0x01bd, B:26:0x01c3, B:51:0x0348), top: B:23:0x01bd }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0258 A[Catch: all -> 0x033d, RaiseCancellationException -> 0x0341, TRY_LEAVE, TryCatch #9 {RaiseCancellationException -> 0x0341, all -> 0x033d, blocks: (B:30:0x0240, B:32:0x0258), top: B:29:0x0240 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x030d A[Catch: all -> 0x0129, RaiseCancellationException -> 0x012c, TryCatch #8 {RaiseCancellationException -> 0x012c, all -> 0x0129, blocks: (B:13:0x0077, B:15:0x02d1, B:17:0x02d9, B:20:0x0326, B:34:0x02b4, B:37:0x030d, B:57:0x02f6, B:59:0x02fa, B:60:0x0307, B:61:0x030c, B:75:0x011e, B:77:0x0191), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02f6 A[Catch: all -> 0x0129, RaiseCancellationException -> 0x012c, TryCatch #8 {RaiseCancellationException -> 0x012c, all -> 0x0129, blocks: (B:13:0x0077, B:15:0x02d1, B:17:0x02d9, B:20:0x0326, B:34:0x02b4, B:37:0x030d, B:57:0x02f6, B:59:0x02fa, B:60:0x0307, B:61:0x030c, B:75:0x011e, B:77:0x0191), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r0v59, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r0v72, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r10v19, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r15v16, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r15v20, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v16, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r7v14, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r9v17, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x02bd -> B:15:0x02d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x030d -> B:19:0x02f3). Please report as a decompilation issue!!! */
    /* renamed from: execute, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute2(OrderFilter orderFilter, Continuation<? super Either<? extends MfErrorEntity, PageOrderList>> continuation) {
        TradingOrdersListUseCase$execute$1 tradingOrdersListUseCase$execute$1;
        int i;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        int i2;
        OrderFilter orderFilter2;
        DefaultRaise defaultRaise3;
        DefaultRaise defaultRaise4;
        Object obj;
        int i3;
        int i4;
        int i5;
        int i6;
        PaginateEntity paginateEntity;
        ArrayList arrayList;
        TradingOrdersListUseCase$execute$1 tradingOrdersListUseCase$execute$12;
        Iterator it;
        Object obj2;
        OrderFilter orderFilter3;
        DefaultRaise defaultRaise5;
        int i7;
        Object obj3;
        int i8;
        int i9;
        Object obj4;
        Object obj5;
        Object obj6;
        int i10;
        Object obj7;
        Object obj8;
        OrderFilter orderFilter4;
        TradingOrderEntity tradingOrderEntity;
        int i11;
        ArrayList arrayList2;
        DefaultRaise defaultRaise6;
        Iterator it2;
        int i12;
        int i13;
        ArrayList arrayList3;
        int i14;
        PaginateEntity paginateEntity2;
        DefaultRaise defaultRaise7;
        TradingOrdersListUseCase$execute$1 tradingOrdersListUseCase$execute$13;
        DetailedInstrumentEntity detailedInstrumentEntity;
        TradingCancellation defaultTradingCancellation;
        TradingOrdersListUseCase tradingOrdersListUseCase = this;
        try {
            if (continuation instanceof TradingOrdersListUseCase$execute$1) {
                tradingOrdersListUseCase$execute$1 = (TradingOrdersListUseCase$execute$1) continuation;
                if ((tradingOrdersListUseCase$execute$1.label & Integer.MIN_VALUE) != 0) {
                    tradingOrdersListUseCase$execute$1.label -= Integer.MIN_VALUE;
                    TradingOrdersListUseCase$execute$1 tradingOrdersListUseCase$execute$14 = tradingOrdersListUseCase$execute$1;
                    Object obj9 = tradingOrdersListUseCase$execute$14.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = tradingOrdersListUseCase$execute$14.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj9);
                        DefaultRaise defaultRaise8 = new DefaultRaise(false);
                        try {
                            DefaultRaise defaultRaise9 = defaultRaise8;
                            TradingRepository tradingRepository = tradingOrdersListUseCase.tradingRepository;
                            List<String> portfolioId = orderFilter.getPortfolioId();
                            List<String> status = orderFilter.getStatus();
                            List<String> instrumentId = orderFilter.getInstrumentId();
                            TradingSideEntity side = orderFilter.getSide();
                            Integer page = orderFilter.getPage();
                            Integer pageSize = orderFilter.getPageSize();
                            tradingOrdersListUseCase$execute$14.L$0 = SpillingKt.nullOutSpilledVariable(orderFilter);
                            tradingOrdersListUseCase$execute$14.L$1 = defaultRaise8;
                            tradingOrdersListUseCase$execute$14.L$2 = defaultRaise9;
                            tradingOrdersListUseCase$execute$14.L$3 = defaultRaise9;
                            tradingOrdersListUseCase$execute$14.I$0 = 0;
                            tradingOrdersListUseCase$execute$14.I$1 = 0;
                            tradingOrdersListUseCase$execute$14.I$2 = 0;
                            tradingOrdersListUseCase$execute$14.I$3 = 0;
                            tradingOrdersListUseCase$execute$14.label = 1;
                            i2 = 0;
                            Object tradingOrder$default = TradingRepository.getTradingOrder$default(tradingRepository, portfolioId, status, instrumentId, side, page, pageSize, null, tradingOrdersListUseCase$execute$14, 64, null);
                            if (tradingOrder$default != coroutine_suspended) {
                                orderFilter2 = orderFilter;
                                defaultRaise3 = defaultRaise9;
                                defaultRaise4 = defaultRaise3;
                                obj = tradingOrder$default;
                                defaultRaise = defaultRaise8;
                                i3 = 0;
                                i4 = 0;
                                i5 = 0;
                                i6 = 0;
                            }
                            return coroutine_suspended;
                        } catch (RaiseCancellationException e) {
                            e = e;
                            defaultRaise2 = defaultRaise8;
                            defaultRaise2.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        } catch (Throwable th) {
                            th = th;
                            defaultRaise = defaultRaise8;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    if (i == 1) {
                        int i15 = tradingOrdersListUseCase$execute$14.I$3;
                        i3 = tradingOrdersListUseCase$execute$14.I$2;
                        i4 = tradingOrdersListUseCase$execute$14.I$1;
                        i5 = tradingOrdersListUseCase$execute$14.I$0;
                        ?? r6 = (Raise) tradingOrdersListUseCase$execute$14.L$3;
                        ?? r7 = (Raise) tradingOrdersListUseCase$execute$14.L$2;
                        defaultRaise = (DefaultRaise) tradingOrdersListUseCase$execute$14.L$1;
                        orderFilter2 = (OrderFilter) tradingOrdersListUseCase$execute$14.L$0;
                        ResultKt.throwOnFailure(obj9);
                        defaultRaise4 = r7;
                        i2 = 0;
                        defaultRaise3 = r6;
                        i6 = i15;
                        obj = obj9;
                    } else if (i == 2) {
                        int i16 = tradingOrdersListUseCase$execute$14.I$6;
                        int i17 = tradingOrdersListUseCase$execute$14.I$5;
                        i14 = tradingOrdersListUseCase$execute$14.I$4;
                        int i18 = tradingOrdersListUseCase$execute$14.I$3;
                        int i19 = tradingOrdersListUseCase$execute$14.I$2;
                        int i20 = tradingOrdersListUseCase$execute$14.I$1;
                        int i21 = tradingOrdersListUseCase$execute$14.I$0;
                        ?? r9 = (Raise) tradingOrdersListUseCase$execute$14.L$11;
                        ?? r10 = (Collection) tradingOrdersListUseCase$execute$14.L$10;
                        TradingOrderEntity tradingOrderEntity2 = (TradingOrderEntity) tradingOrdersListUseCase$execute$14.L$9;
                        Object obj10 = tradingOrdersListUseCase$execute$14.L$8;
                        Iterator it3 = (Iterator) tradingOrdersListUseCase$execute$14.L$7;
                        ?? r15 = (Collection) tradingOrdersListUseCase$execute$14.L$6;
                        obj4 = (Iterable) tradingOrdersListUseCase$execute$14.L$5;
                        obj7 = (Iterable) tradingOrdersListUseCase$execute$14.L$4;
                        PaginateEntity paginateEntity3 = (PaginateEntity) tradingOrdersListUseCase$execute$14.L$3;
                        ?? r0 = (Raise) tradingOrdersListUseCase$execute$14.L$2;
                        DefaultRaise defaultRaise10 = (DefaultRaise) tradingOrdersListUseCase$execute$14.L$1;
                        OrderFilter orderFilter5 = (OrderFilter) tradingOrdersListUseCase$execute$14.L$0;
                        try {
                            ResultKt.throwOnFailure(obj9);
                            orderFilter4 = orderFilter5;
                            tradingOrdersListUseCase$execute$13 = tradingOrdersListUseCase$execute$14;
                            it2 = it3;
                            arrayList2 = r15;
                            i11 = i21;
                            i7 = i18;
                            arrayList3 = r10;
                            i12 = i20;
                            i9 = i17;
                            paginateEntity2 = paginateEntity3;
                            i10 = i16;
                            obj8 = obj9;
                            tradingOrderEntity = tradingOrderEntity2;
                            obj5 = obj10;
                            defaultRaise5 = r0;
                            obj6 = coroutine_suspended;
                            defaultRaise6 = r9;
                            defaultRaise7 = defaultRaise10;
                            i13 = i19;
                            detailedInstrumentEntity = (DetailedInstrumentEntity) defaultRaise6.bind((Either) obj8);
                            if (TradingStatusKt.isOrderCancelable(tradingOrderEntity.getOrderStatus().getStatus())) {
                            }
                        } catch (RaiseCancellationException e2) {
                            e = e2;
                            defaultRaise2 = defaultRaise10;
                            defaultRaise2.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        } catch (Throwable th2) {
                            th = th2;
                            defaultRaise = defaultRaise10;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i22 = tradingOrdersListUseCase$execute$14.I$6;
                        int i23 = tradingOrdersListUseCase$execute$14.I$5;
                        i14 = tradingOrdersListUseCase$execute$14.I$4;
                        int i24 = tradingOrdersListUseCase$execute$14.I$3;
                        int i25 = tradingOrdersListUseCase$execute$14.I$2;
                        int i26 = tradingOrdersListUseCase$execute$14.I$1;
                        int i27 = tradingOrdersListUseCase$execute$14.I$0;
                        DetailedInstrumentEntity detailedInstrumentEntity2 = (DetailedInstrumentEntity) tradingOrdersListUseCase$execute$14.L$11;
                        ?? r12 = (Collection) tradingOrdersListUseCase$execute$14.L$10;
                        TradingOrderEntity tradingOrderEntity3 = (TradingOrderEntity) tradingOrdersListUseCase$execute$14.L$9;
                        Object obj11 = tradingOrdersListUseCase$execute$14.L$8;
                        Iterator it4 = (Iterator) tradingOrdersListUseCase$execute$14.L$7;
                        ?? r152 = (Collection) tradingOrdersListUseCase$execute$14.L$6;
                        Object obj12 = (Iterable) tradingOrdersListUseCase$execute$14.L$5;
                        Object obj13 = (Iterable) tradingOrdersListUseCase$execute$14.L$4;
                        PaginateEntity paginateEntity4 = (PaginateEntity) tradingOrdersListUseCase$execute$14.L$3;
                        DefaultRaise defaultRaise11 = (Raise) tradingOrdersListUseCase$execute$14.L$2;
                        defaultRaise = (DefaultRaise) tradingOrdersListUseCase$execute$14.L$1;
                        OrderFilter orderFilter6 = (OrderFilter) tradingOrdersListUseCase$execute$14.L$0;
                        ResultKt.throwOnFailure(obj9);
                        orderFilter4 = orderFilter6;
                        Object obj14 = obj9;
                        Object obj15 = obj13;
                        ArrayList arrayList4 = r12;
                        ArrayList arrayList5 = r152;
                        Either either = (Either) obj14;
                        Object obj16 = obj15;
                        if (either instanceof Either.Right) {
                            defaultTradingCancellation = (TradingCancellation) ((Either.Right) either).getValue();
                        } else {
                            if (!(either instanceof Either.Left)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            defaultTradingCancellation = getDefaultTradingCancellation();
                        }
                        DefaultRaise defaultRaise12 = defaultRaise11;
                        obj7 = obj16;
                        int i28 = i14;
                        i4 = i26;
                        i7 = i24;
                        detailedInstrumentEntity = detailedInstrumentEntity2;
                        obj2 = obj12;
                        arrayList3 = arrayList4;
                        defaultRaise5 = defaultRaise12;
                        int i29 = i25;
                        i9 = i23;
                        i3 = i29;
                        TradingOrderEntity tradingOrderEntity4 = tradingOrderEntity3;
                        arrayList = arrayList5;
                        TradingOrdersListUseCase$execute$1 tradingOrdersListUseCase$execute$15 = tradingOrdersListUseCase$execute$14;
                        orderFilter3 = orderFilter4;
                        arrayList3.add(OrderMapperKt.toOrderUIModel(tradingOrderEntity4, detailedInstrumentEntity, defaultTradingCancellation));
                        tradingOrdersListUseCase = this;
                        i8 = i28;
                        i5 = i27;
                        it = it4;
                        tradingOrdersListUseCase$execute$12 = tradingOrdersListUseCase$execute$15;
                        paginateEntity = paginateEntity4;
                        obj3 = obj7;
                        defaultRaise2 = defaultRaise;
                        if (it.hasNext()) {
                            obj5 = it.next();
                            Object obj17 = obj3;
                            TradingOrderEntity tradingOrderEntity5 = (TradingOrderEntity) obj5;
                            Object obj18 = obj2;
                            InstrumentRepository instrumentRepository = tradingOrdersListUseCase.instrumentRepository;
                            String instrumentId2 = tradingOrderEntity5.getInstrumentId();
                            tradingOrdersListUseCase$execute$12.L$0 = SpillingKt.nullOutSpilledVariable(orderFilter3);
                            tradingOrdersListUseCase$execute$12.L$1 = defaultRaise2;
                            tradingOrdersListUseCase$execute$12.L$2 = defaultRaise5;
                            tradingOrdersListUseCase$execute$12.L$3 = paginateEntity;
                            tradingOrdersListUseCase$execute$12.L$4 = SpillingKt.nullOutSpilledVariable(obj17);
                            tradingOrdersListUseCase$execute$12.L$5 = SpillingKt.nullOutSpilledVariable(obj18);
                            tradingOrdersListUseCase$execute$12.L$6 = arrayList;
                            Iterator it5 = it;
                            tradingOrdersListUseCase$execute$12.L$7 = it5;
                            PaginateEntity paginateEntity5 = paginateEntity;
                            tradingOrdersListUseCase$execute$12.L$8 = SpillingKt.nullOutSpilledVariable(obj5);
                            tradingOrdersListUseCase$execute$12.L$9 = tradingOrderEntity5;
                            tradingOrdersListUseCase$execute$12.L$10 = arrayList;
                            tradingOrdersListUseCase$execute$12.L$11 = defaultRaise5;
                            tradingOrdersListUseCase$execute$12.I$0 = i5;
                            tradingOrdersListUseCase$execute$12.I$1 = i4;
                            tradingOrdersListUseCase$execute$12.I$2 = i3;
                            tradingOrdersListUseCase$execute$12.I$3 = i7;
                            tradingOrdersListUseCase$execute$12.I$4 = i8;
                            tradingOrdersListUseCase$execute$12.I$5 = i9;
                            tradingOrdersListUseCase$execute$12.I$6 = 0;
                            tradingOrdersListUseCase$execute$12.label = 2;
                            TradingOrdersListUseCase$execute$1 tradingOrdersListUseCase$execute$16 = tradingOrdersListUseCase$execute$12;
                            Object instrumentDetails$default = InstrumentRepository.getInstrumentDetails$default(instrumentRepository, instrumentId2, null, tradingOrdersListUseCase$execute$16, 2, null);
                            if (instrumentDetails$default != coroutine_suspended) {
                                obj6 = coroutine_suspended;
                                tradingOrderEntity = tradingOrderEntity5;
                                orderFilter4 = orderFilter3;
                                obj8 = instrumentDetails$default;
                                defaultRaise7 = defaultRaise2;
                                tradingOrdersListUseCase$execute$13 = tradingOrdersListUseCase$execute$16;
                                obj7 = obj17;
                                i10 = 0;
                                i13 = i3;
                                i11 = i5;
                                it2 = it5;
                                arrayList3 = arrayList;
                                arrayList2 = arrayList3;
                                paginateEntity2 = paginateEntity5;
                                i12 = i4;
                                i14 = i8;
                                defaultRaise6 = defaultRaise5;
                                obj4 = obj18;
                                try {
                                    detailedInstrumentEntity = (DetailedInstrumentEntity) defaultRaise6.bind((Either) obj8);
                                    if (TradingStatusKt.isOrderCancelable(tradingOrderEntity.getOrderStatus().getStatus())) {
                                        defaultRaise = defaultRaise7;
                                        paginateEntity4 = paginateEntity2;
                                        coroutine_suspended = obj6;
                                        int i30 = i12;
                                        obj2 = obj4;
                                        i28 = i14;
                                        i4 = i30;
                                        i3 = i13;
                                        arrayList = arrayList2;
                                        i27 = i11;
                                        tradingOrdersListUseCase$execute$15 = tradingOrdersListUseCase$execute$13;
                                        defaultTradingCancellation = getDefaultTradingCancellation();
                                        it4 = it2;
                                        tradingOrderEntity4 = tradingOrderEntity;
                                        orderFilter3 = orderFilter4;
                                        arrayList3.add(OrderMapperKt.toOrderUIModel(tradingOrderEntity4, detailedInstrumentEntity, defaultTradingCancellation));
                                        tradingOrdersListUseCase = this;
                                        i8 = i28;
                                        i5 = i27;
                                        it = it4;
                                        tradingOrdersListUseCase$execute$12 = tradingOrdersListUseCase$execute$15;
                                        paginateEntity = paginateEntity4;
                                        obj3 = obj7;
                                        defaultRaise2 = defaultRaise;
                                        if (it.hasNext()) {
                                        }
                                    } else {
                                        TradingRepository tradingRepository2 = tradingOrdersListUseCase.tradingRepository;
                                        String id = tradingOrderEntity.getId();
                                        TradingStatus status2 = tradingOrderEntity.getOrderStatus().getStatus();
                                        tradingOrdersListUseCase$execute$13.L$0 = SpillingKt.nullOutSpilledVariable(orderFilter4);
                                        tradingOrdersListUseCase$execute$13.L$1 = defaultRaise7;
                                        tradingOrdersListUseCase$execute$13.L$2 = defaultRaise5;
                                        tradingOrdersListUseCase$execute$13.L$3 = paginateEntity2;
                                        tradingOrdersListUseCase$execute$13.L$4 = SpillingKt.nullOutSpilledVariable(obj7);
                                        tradingOrdersListUseCase$execute$13.L$5 = SpillingKt.nullOutSpilledVariable(obj4);
                                        tradingOrdersListUseCase$execute$13.L$6 = arrayList2;
                                        tradingOrdersListUseCase$execute$13.L$7 = it2;
                                        tradingOrdersListUseCase$execute$13.L$8 = SpillingKt.nullOutSpilledVariable(obj5);
                                        TradingOrderEntity tradingOrderEntity6 = tradingOrderEntity;
                                        tradingOrdersListUseCase$execute$13.L$9 = tradingOrderEntity6;
                                        tradingOrdersListUseCase$execute$13.L$10 = arrayList3;
                                        tradingOrdersListUseCase$execute$13.L$11 = detailedInstrumentEntity;
                                        tradingOrdersListUseCase$execute$13.I$0 = i11;
                                        tradingOrdersListUseCase$execute$13.I$1 = i12;
                                        tradingOrdersListUseCase$execute$13.I$2 = i13;
                                        tradingOrdersListUseCase$execute$13.I$3 = i7;
                                        tradingOrdersListUseCase$execute$13.I$4 = i14;
                                        tradingOrdersListUseCase$execute$13.I$5 = i9;
                                        tradingOrdersListUseCase$execute$13.I$6 = i10;
                                        tradingOrdersListUseCase$execute$13.label = 3;
                                        paginateEntity4 = paginateEntity2;
                                        defaultRaise = defaultRaise7;
                                        Object tradingCancellationRequest = tradingRepository2.getTradingCancellationRequest(id, status2, null, tradingOrdersListUseCase$execute$13);
                                        coroutine_suspended = obj6;
                                        if (tradingCancellationRequest != coroutine_suspended) {
                                            int i31 = i12;
                                            detailedInstrumentEntity2 = detailedInstrumentEntity;
                                            i24 = i7;
                                            i26 = i31;
                                            i23 = i9;
                                            i25 = i13;
                                            i27 = i11;
                                            tradingOrderEntity3 = tradingOrderEntity6;
                                            arrayList5 = arrayList2;
                                            it4 = it2;
                                            tradingOrdersListUseCase$execute$14 = tradingOrdersListUseCase$execute$13;
                                            obj14 = tradingCancellationRequest;
                                            obj15 = obj7;
                                            defaultRaise11 = defaultRaise5;
                                            arrayList4 = arrayList3;
                                            obj12 = obj4;
                                            Either either2 = (Either) obj14;
                                            Object obj162 = obj15;
                                            if (either2 instanceof Either.Right) {
                                            }
                                            DefaultRaise defaultRaise122 = defaultRaise11;
                                            obj7 = obj162;
                                            int i282 = i14;
                                            i4 = i26;
                                            i7 = i24;
                                            detailedInstrumentEntity = detailedInstrumentEntity2;
                                            obj2 = obj12;
                                            arrayList3 = arrayList4;
                                            defaultRaise5 = defaultRaise122;
                                            int i292 = i25;
                                            i9 = i23;
                                            i3 = i292;
                                            TradingOrderEntity tradingOrderEntity42 = tradingOrderEntity3;
                                            arrayList = arrayList5;
                                            TradingOrdersListUseCase$execute$1 tradingOrdersListUseCase$execute$152 = tradingOrdersListUseCase$execute$14;
                                            orderFilter3 = orderFilter4;
                                            arrayList3.add(OrderMapperKt.toOrderUIModel(tradingOrderEntity42, detailedInstrumentEntity, defaultTradingCancellation));
                                            tradingOrdersListUseCase = this;
                                            i8 = i282;
                                            i5 = i27;
                                            it = it4;
                                            tradingOrdersListUseCase$execute$12 = tradingOrdersListUseCase$execute$152;
                                            paginateEntity = paginateEntity4;
                                            obj3 = obj7;
                                            defaultRaise2 = defaultRaise;
                                            if (it.hasNext()) {
                                                PageOrderList pageOrderList = new PageOrderList(arrayList, paginateEntity.getPage());
                                                defaultRaise2.complete();
                                                return new Either.Right(pageOrderList);
                                            }
                                        }
                                    }
                                } catch (RaiseCancellationException e3) {
                                    e = e3;
                                    defaultRaise = defaultRaise7;
                                    defaultRaise2 = defaultRaise;
                                    defaultRaise2.complete();
                                    return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                                } catch (Throwable th3) {
                                    th = th3;
                                    defaultRaise = defaultRaise7;
                                    defaultRaise.complete();
                                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                }
                            }
                            return coroutine_suspended;
                        }
                    }
                    paginateEntity = (PaginateEntity) defaultRaise3.bind((Either) obj);
                    List items = paginateEntity.getItems();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
                    tradingOrdersListUseCase$execute$12 = tradingOrdersListUseCase$execute$14;
                    it = items.iterator();
                    obj2 = items;
                    orderFilter3 = orderFilter2;
                    defaultRaise5 = defaultRaise4;
                    i7 = i6;
                    obj3 = obj2;
                    i8 = i2;
                    i9 = i8;
                    defaultRaise2 = defaultRaise;
                    if (it.hasNext()) {
                    }
                }
            }
            if (it.hasNext()) {
            }
        } catch (RaiseCancellationException e4) {
            e = e4;
            defaultRaise2.complete();
            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
        } catch (Throwable th4) {
            th = th4;
            defaultRaise = defaultRaise2;
            defaultRaise.complete();
            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
        }
        tradingOrdersListUseCase$execute$1 = new TradingOrdersListUseCase$execute$1(tradingOrdersListUseCase, continuation);
        TradingOrdersListUseCase$execute$1 tradingOrdersListUseCase$execute$142 = tradingOrdersListUseCase$execute$1;
        Object obj92 = tradingOrdersListUseCase$execute$142.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = tradingOrdersListUseCase$execute$142.label;
        if (i != 0) {
        }
        paginateEntity = (PaginateEntity) defaultRaise3.bind((Either) obj);
        List items2 = paginateEntity.getItems();
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items2, 10));
        tradingOrdersListUseCase$execute$12 = tradingOrdersListUseCase$execute$142;
        it = items2.iterator();
        obj2 = items2;
        orderFilter3 = orderFilter2;
        defaultRaise5 = defaultRaise4;
        i7 = i6;
        obj3 = obj2;
        i8 = i2;
        i9 = i8;
        defaultRaise2 = defaultRaise;
    }
}
