package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.paging.PagingSource;
import androidx.paging.PagingState;
import arrow.core.Either;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.trading.RecurringOrderStatusEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.trading.InstrumentUtilsKt;
import io.sentry.protocol.Message;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecurringMoreDetailViewModel.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u001d2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001dB:\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\t¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0012H\u0016¢\u0006\u0002\u0010\u0013J(\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u0003*\u00020\u001a2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\u001bH\u0000¢\u0006\u0002\b\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/TradingOrderPagingSource;", "Landroidx/paging/PagingSource;", "", "Lcom/moneyfarm/sections/addfunds/recurringPlan/BasicInvestmentListItem;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "portfolioId", "", "onClick", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "instrumentId", "", "<init>", "(Lcom/moneyfarm/domain/repository/TradingRepository;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getRefreshKey", "state", "Landroidx/paging/PagingState;", "(Landroidx/paging/PagingState;)Ljava/lang/Integer;", "load", "Landroidx/paging/PagingSource$LoadResult;", Message.JsonKeys.PARAMS, "Landroidx/paging/PagingSource$LoadParams;", "(Landroidx/paging/PagingSource$LoadParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toBasicInvestmentListItem", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "Lkotlin/Function0;", "toBasicInvestmentListItem$app_playStoreRelease", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TradingOrderPagingSource extends PagingSource<Integer, BasicInvestmentListItem> {
    public static final int PAGE_SIZE = 50;
    private final Function1<String, Unit> onClick;
    private final String portfolioId;
    private final TradingRepository tradingRepository;

    /* JADX WARN: Multi-variable type inference failed */
    public TradingOrderPagingSource(TradingRepository tradingRepository, String portfolioId, Function1<? super String, Unit> onClick) {
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.tradingRepository = tradingRepository;
        this.portfolioId = portfolioId;
        this.onClick = onClick;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.paging.PagingSource
    public Integer getRefreshKey(PagingState<Integer, BasicInvestmentListItem> state) {
        Integer nextKey;
        int intValue;
        Integer prevKey;
        Intrinsics.checkNotNullParameter(state, "state");
        Integer anchorPosition = state.getAnchorPosition();
        if (anchorPosition != null) {
            PagingSource.LoadResult.Page<Integer, BasicInvestmentListItem> closestPageToPosition = state.closestPageToPosition(anchorPosition.intValue());
            if (closestPageToPosition != null && (prevKey = closestPageToPosition.getPrevKey()) != null) {
                intValue = prevKey.intValue() + 1;
            } else if (closestPageToPosition != null && (nextKey = closestPageToPosition.getNextKey()) != null) {
                intValue = nextKey.intValue() - 1;
            }
            return Integer.valueOf(intValue);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0082 A[Catch: Exception -> 0x00f2, TryCatch #0 {Exception -> 0x00f2, blocks: (B:11:0x002f, B:12:0x007c, B:14:0x0082, B:15:0x00a8, B:17:0x00ae, B:19:0x00c1, B:20:0x00d4, B:22:0x00e0, B:23:0x00e8, B:27:0x00c4, B:29:0x00c8, B:30:0x00ec, B:31:0x00f1, B:35:0x003e, B:37:0x004b, B:38:0x0051), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e0 A[Catch: Exception -> 0x00f2, TryCatch #0 {Exception -> 0x00f2, blocks: (B:11:0x002f, B:12:0x007c, B:14:0x0082, B:15:0x00a8, B:17:0x00ae, B:19:0x00c1, B:20:0x00d4, B:22:0x00e0, B:23:0x00e8, B:27:0x00c4, B:29:0x00c8, B:30:0x00ec, B:31:0x00f1, B:35:0x003e, B:37:0x004b, B:38:0x0051), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4 A[Catch: Exception -> 0x00f2, TryCatch #0 {Exception -> 0x00f2, blocks: (B:11:0x002f, B:12:0x007c, B:14:0x0082, B:15:0x00a8, B:17:0x00ae, B:19:0x00c1, B:20:0x00d4, B:22:0x00e0, B:23:0x00e8, B:27:0x00c4, B:29:0x00c8, B:30:0x00ec, B:31:0x00f1, B:35:0x003e, B:37:0x004b, B:38:0x0051), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // androidx.paging.PagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object load(PagingSource.LoadParams<Integer> loadParams, Continuation<? super PagingSource.LoadResult<Integer, BasicInvestmentListItem>> continuation) {
        TradingOrderPagingSource$load$1 tradingOrderPagingSource$load$1;
        int i;
        Ref.IntRef intRef;
        Either either;
        ArrayList emptyList;
        try {
            if (continuation instanceof TradingOrderPagingSource$load$1) {
                tradingOrderPagingSource$load$1 = (TradingOrderPagingSource$load$1) continuation;
                if ((tradingOrderPagingSource$load$1.label & Integer.MIN_VALUE) != 0) {
                    tradingOrderPagingSource$load$1.label -= Integer.MIN_VALUE;
                    TradingOrderPagingSource$load$1 tradingOrderPagingSource$load$12 = tradingOrderPagingSource$load$1;
                    Object obj = tradingOrderPagingSource$load$12.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = tradingOrderPagingSource$load$12.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        Ref.IntRef intRef2 = new Ref.IntRef();
                        Integer key = loadParams.getKey();
                        intRef2.element = key != null ? key.intValue() : 0;
                        TradingRepository tradingRepository = this.tradingRepository;
                        String str = this.portfolioId;
                        RecurringOrderStatusEntity recurringOrderStatusEntity = RecurringOrderStatusEntity.Active;
                        Integer boxInt = Boxing.boxInt(intRef2.element);
                        Integer boxInt2 = Boxing.boxInt(50);
                        tradingOrderPagingSource$load$12.L$0 = SpillingKt.nullOutSpilledVariable(loadParams);
                        tradingOrderPagingSource$load$12.L$1 = intRef2;
                        tradingOrderPagingSource$load$12.label = 1;
                        Object recurringTradingOrders$default = TradingRepository.getRecurringTradingOrders$default(tradingRepository, str, recurringOrderStatusEntity, null, boxInt, boxInt2, tradingOrderPagingSource$load$12, 4, null);
                        if (recurringTradingOrders$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = recurringTradingOrders$default;
                        intRef = intRef2;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        intRef = (Ref.IntRef) tradingOrderPagingSource$load$12.L$1;
                        ResultKt.throwOnFailure(obj);
                    }
                    either = (Either) obj;
                    if (!(either instanceof Either.Right)) {
                        PaginateEntity paginateEntity = (PaginateEntity) ((Either.Right) either).getValue();
                        intRef.element = paginateEntity.getPage() + 1;
                        List<TradingRecurringOrderEntity> items = paginateEntity.getItems();
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
                        for (final TradingRecurringOrderEntity tradingRecurringOrderEntity : items) {
                            arrayList.add(toBasicInvestmentListItem$app_playStoreRelease(tradingRecurringOrderEntity, new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.TradingOrderPagingSource$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit load$lambda$4$lambda$3$lambda$2;
                                    load$lambda$4$lambda$3$lambda$2 = TradingOrderPagingSource.load$lambda$4$lambda$3$lambda$2(TradingOrderPagingSource.this, tradingRecurringOrderEntity);
                                    return load$lambda$4$lambda$3$lambda$2;
                                }
                            }));
                        }
                        emptyList = arrayList;
                    } else if (either instanceof Either.Left) {
                        emptyList = CollectionsKt.emptyList();
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    return new PagingSource.LoadResult.Page(emptyList, null, emptyList.isEmpty() ? Boxing.boxInt(intRef.element) : null);
                }
            }
            if (i != 0) {
            }
            either = (Either) obj;
            if (!(either instanceof Either.Right)) {
            }
            return new PagingSource.LoadResult.Page(emptyList, null, emptyList.isEmpty() ? Boxing.boxInt(intRef.element) : null);
        } catch (Exception e) {
            return new PagingSource.LoadResult.Error(e);
        }
        tradingOrderPagingSource$load$1 = new TradingOrderPagingSource$load$1(this, continuation);
        TradingOrderPagingSource$load$1 tradingOrderPagingSource$load$122 = tradingOrderPagingSource$load$1;
        Object obj2 = tradingOrderPagingSource$load$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = tradingOrderPagingSource$load$122.label;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit load$lambda$4$lambda$3$lambda$2(TradingOrderPagingSource tradingOrderPagingSource, TradingRecurringOrderEntity tradingRecurringOrderEntity) {
        tradingOrderPagingSource.onClick.invoke(tradingRecurringOrderEntity.getInstrument().getId());
        return Unit.INSTANCE;
    }

    public final BasicInvestmentListItem toBasicInvestmentListItem$app_playStoreRelease(TradingRecurringOrderEntity tradingRecurringOrderEntity, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(tradingRecurringOrderEntity, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new BasicInvestmentListItem(tradingRecurringOrderEntity.getInstrument().getName(), tradingRecurringOrderEntity.getInstrument().getLogo(), InstrumentUtilsKt.getInstrumentLogoPlaceholderRes(tradingRecurringOrderEntity.getInstrument().getAssetType()), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, tradingRecurringOrderEntity.getTotalCost(), false, false, (String) null, false, 30, (Object) null), onClick);
    }
}
