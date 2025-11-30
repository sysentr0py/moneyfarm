package com.moneyfarm.sections.instrument.order.history;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.paging.Pager;
import androidx.paging.PagingConfig;
import androidx.paging.PagingData;
import androidx.paging.PagingDataTransforms__PagingDataTransformsKt;
import androidx.paging.PagingSource;
import androidx.paging.PagingState;
import arrow.core.Either;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.R;
import com.moneyfarm.core.interactors.trading.OrderFilter;
import com.moneyfarm.core.interactors.trading.PageOrderList;
import com.moneyfarm.core.interactors.trading.TradingOrdersListUseCase;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.AbsNavigationFlowViewModel;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter;
import com.moneyfarm.sections.instrument.order.model.OrderHistoryStatus;
import com.moneyfarm.sections.instrument.order.model.OrderHistoryUIModel;
import com.moneyfarm.sections.instrument.order.model.OrderResultStatusKt;
import com.moneyfarm.sections.instrument.order.model.OrderStatus;
import com.moneyfarm.sections.instrument.order.model.OrderUIModel;
import com.moneyfarm.sections.instrument.order.model.OrderUIModelKt;
import com.moneyfarm.sections.instrument.order.navigation.OrderRoute;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import io.sentry.protocol.Message;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: OrderHistoryViewModel.kt */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002>?B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0(2\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010+\u001a\u00020\u000bJ$\u0010,\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013`\u0014H\u0002J\u0006\u0010-\u001a\u00020.J\u0006\u0010/\u001a\u00020.J\u0006\u00100\u001a\u00020.J\u0006\u00101\u001a\u000202J\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001b04J\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00120504J\u0016\u00106\u001a\u00020.2\u0006\u00107\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u0013J\u000e\u00109\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u0012J\n\u0010:\u001a\u0004\u0018\u00010\u0012H\u0002J\u000e\u0010;\u001a\b\u0012\u0004\u0012\u00020\"04H\u0002J\u0016\u0010<\u001a\u00020.2\u0006\u0010=\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR6\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013`\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006@"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryViewModel;", "Lcom/moneyfarm/navigation/AbsNavigationFlowViewModel;", "Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute;", "getTradingOrderUseCase", "Lcom/moneyfarm/core/interactors/trading/TradingOrdersListUseCase;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "<init>", "(Lcom/moneyfarm/core/interactors/trading/TradingOrdersListUseCase;Lcom/moneyfarm/navigation/routing/NavigationFlow;)V", "mOrderFilter", "Lcom/hadilq/liveevent/LiveEvent;", "Lcom/moneyfarm/core/interactors/trading/OrderFilter;", "orderFilter", "Landroidx/lifecycle/LiveData;", "getOrderFilter", "()Landroidx/lifecycle/LiveData;", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "Ljava/util/HashMap;", "Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "", "Lkotlin/collections/HashMap;", "getOrderType", "()Ljava/util/HashMap;", "setOrderType", "(Ljava/util/HashMap;)V", "orderStatus", "Ljava/util/HashSet;", "Lcom/moneyfarm/sections/instrument/order/model/OrderHistoryStatus;", "Lkotlin/collections/HashSet;", "getOrderStatus", "()Ljava/util/HashSet;", "setOrderStatus", "(Ljava/util/HashSet;)V", "portfolioId", "", "getPortfolioId", "()Ljava/lang/String;", "setPortfolioId", "(Ljava/lang/String;)V", "orderHistoryStock", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/paging/PagingData;", "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch;", "getDefaultOrderFilter", "defaultTradingSide", "resetFilters", "", "resetTempFilters", "applyFilter", "filtersCount", "", "completeStatusList", "", "Lkotlin/Pair;", "setFilterOrderType", "value", "checked", "hasFilterOrderTypeChecked", "mapOrderTypeSide", "mapOrderStatus", "setFilterCompleteStatus", "status", "OrderPagingSource", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OrderHistoryViewModel extends AbsNavigationFlowViewModel<OrderRoute> {
    private static final int PAGE_SIZE = 20;
    private final TradingOrdersListUseCase getTradingOrderUseCase;
    private final LiveEvent<OrderFilter> mOrderFilter;
    private HashSet<OrderHistoryStatus> orderStatus;
    private HashMap<TradingSideEntity, Boolean> orderType;
    private String portfolioId;
    public static final int $stable = 8;

    /* compiled from: OrderHistoryViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TradingSideEntity.values().length];
            try {
                iArr[TradingSideEntity.Buy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TradingSideEntity.Sell.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderHistoryViewModel(TradingOrdersListUseCase getTradingOrderUseCase, NavigationFlow<OrderRoute> navigationFlow) {
        super(navigationFlow);
        Intrinsics.checkNotNullParameter(getTradingOrderUseCase, "getTradingOrderUseCase");
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        this.getTradingOrderUseCase = getTradingOrderUseCase;
        this.mOrderFilter = new LiveEvent<>();
        this.orderType = defaultTradingSide();
        this.orderStatus = new HashSet<>();
    }

    public final LiveData<OrderFilter> getOrderFilter() {
        return this.mOrderFilter;
    }

    public final HashMap<TradingSideEntity, Boolean> getOrderType() {
        return this.orderType;
    }

    public final void setOrderType(HashMap<TradingSideEntity, Boolean> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.orderType = hashMap;
    }

    public final HashSet<OrderHistoryStatus> getOrderStatus() {
        return this.orderStatus;
    }

    public final void setOrderStatus(HashSet<OrderHistoryStatus> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
        this.orderStatus = hashSet;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final void setPortfolioId(String str) {
        this.portfolioId = str;
    }

    public final Flow<PagingData<OrderHistoryAdapter.BaseSearch>> orderHistoryStock(final OrderFilter orderFilter) {
        Intrinsics.checkNotNullParameter(orderFilter, "orderFilter");
        final Flow flow = new Pager(new PagingConfig(20, 0, false, 0, 0, 0, 58, null), null, new Function0() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PagingSource orderHistoryStock$lambda$0;
                orderHistoryStock$lambda$0 = OrderHistoryViewModel.orderHistoryStock$lambda$0(OrderHistoryViewModel.this, orderFilter);
                return orderHistoryStock$lambda$0;
            }
        }, 2, null).getFlow();
        return new Flow<PagingData<OrderHistoryAdapter.BaseSearch>>() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryViewModel$orderHistoryStock$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* renamed from: com.moneyfarm.sections.instrument.order.history.OrderHistoryViewModel$orderHistoryStock$$inlined$map$1$2, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.instrument.order.history.OrderHistoryViewModel$orderHistoryStock$$inlined$map$1$2", f = "OrderHistoryViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.moneyfarm.sections.instrument.order.history.OrderHistoryViewModel$orderHistoryStock$$inlined$map$1$2$1, reason: invalid class name */
                /* loaded from: classes10.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    int i;
                    PagingData insertSeparators$default;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            i = anonymousClass1.label;
                            if (i != 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                insertSeparators$default = PagingDataTransforms__PagingDataTransformsKt.insertSeparators$default((PagingData) obj, null, new OrderHistoryViewModel$orderHistoryStock$2$1(null), 1, null);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(insertSeparators$default, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i2 = anonymousClass1.I$0;
                                Object obj3 = anonymousClass1.L$2;
                                Object obj4 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    anonymousClass1 = new AnonymousClass1(continuation);
                    Object obj22 = anonymousClass1.result;
                    Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = anonymousClass1.label;
                    if (i != 0) {
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super PagingData<OrderHistoryAdapter.BaseSearch>> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PagingSource orderHistoryStock$lambda$0(OrderHistoryViewModel orderHistoryViewModel, OrderFilter orderFilter) {
        return new OrderPagingSource(orderHistoryViewModel.getTradingOrderUseCase, orderFilter);
    }

    public final OrderFilter getDefaultOrderFilter() {
        String str = this.portfolioId;
        if (str == null) {
            str = "";
        }
        List listOf = CollectionsKt.listOf(str);
        List<OrderHistoryStatus> completeStatusList = completeStatusList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(completeStatusList, 10));
        Iterator<T> it = completeStatusList.iterator();
        while (it.hasNext()) {
            arrayList.add(OrderResultStatusKt.toTradingStatus((OrderHistoryStatus) it.next()).getKey());
        }
        return new OrderFilter(listOf, arrayList, null, null, 1, 20, 12, null);
    }

    private final HashMap<TradingSideEntity, Boolean> defaultTradingSide() {
        return MapsKt.hashMapOf(TuplesKt.to(TradingSideEntity.Buy, false), TuplesKt.to(TradingSideEntity.Sell, false));
    }

    public final void resetFilters() {
        this.orderType = defaultTradingSide();
        this.orderStatus = new HashSet<>();
        this.mOrderFilter.postValue(getDefaultOrderFilter());
    }

    public final void resetTempFilters() {
        this.orderType = defaultTradingSide();
        this.orderStatus = new HashSet<>();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x002a, code lost:
    
        if (r0 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void applyFilter() {
        OrderFilter orderFilter;
        if (this.mOrderFilter.getValue() != null) {
            OrderFilter value = this.mOrderFilter.getValue();
            if (value != null) {
                orderFilter = OrderFilter.copy$default(value, null, mapOrderStatus(), null, mapOrderTypeSide(), null, null, 53, null);
            } else {
                orderFilter = null;
            }
        }
        String str = this.portfolioId;
        if (str == null) {
            str = "";
        }
        orderFilter = new OrderFilter(CollectionsKt.listOf(str), mapOrderStatus(), null, mapOrderTypeSide(), null, null, 52, null);
        this.mOrderFilter.postValue(orderFilter);
    }

    public final int filtersCount() {
        Set<Map.Entry<TradingSideEntity, Boolean>> entrySet = this.orderType.entrySet();
        Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
        Set<Map.Entry<TradingSideEntity, Boolean>> set = entrySet;
        int i = 0;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                if (((Boolean) value).booleanValue() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i + this.orderStatus.size();
    }

    public final List<OrderHistoryStatus> completeStatusList() {
        return CollectionsKt.listOf((Object[]) new OrderHistoryStatus[]{OrderHistoryStatus.Filled, OrderHistoryStatus.PartiallyFilled, OrderHistoryStatus.Rejected, OrderHistoryStatus.Pending, OrderHistoryStatus.Accepted, OrderHistoryStatus.Cancelled, OrderHistoryStatus.Expired, OrderHistoryStatus.PartiallyFilledExpired, OrderHistoryStatus.PartiallyFilledCancelled});
    }

    public final List<Pair<String, TradingSideEntity>> orderType() {
        String m14479getOrdersFilterOrderTypeLabelBuyJxLJQgU;
        EnumEntries<TradingSideEntity> entries = TradingSideEntity.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (TradingSideEntity tradingSideEntity : entries) {
            MfS.Companion companion = MfS.INSTANCE;
            int i = WhenMappings.$EnumSwitchMapping$0[tradingSideEntity.ordinal()];
            if (i == 1) {
                m14479getOrdersFilterOrderTypeLabelBuyJxLJQgU = MfSSmithersKey.INSTANCE.m14479getOrdersFilterOrderTypeLabelBuyJxLJQgU();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                m14479getOrdersFilterOrderTypeLabelBuyJxLJQgU = MfSSmithersKey.INSTANCE.m14480getOrdersFilterOrderTypeLabelSellJxLJQgU();
            }
            arrayList.add(new Pair(companion.m12700smithersCeaDx_A(m14479getOrdersFilterOrderTypeLabelBuyJxLJQgU, new MfSParam[0]), tradingSideEntity));
        }
        return arrayList;
    }

    public final void setFilterOrderType(TradingSideEntity value, boolean checked) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.orderType.put(value, Boolean.valueOf(checked));
    }

    public final boolean hasFilterOrderTypeChecked(TradingSideEntity value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Boolean bool = this.orderType.get(value);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final TradingSideEntity mapOrderTypeSide() {
        Object obj;
        HashMap<TradingSideEntity, Boolean> hashMap = this.orderType;
        if (!hashMap.isEmpty()) {
            Iterator<Map.Entry<TradingSideEntity, Boolean>> it = hashMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!it.next().getValue().booleanValue()) {
                    Set<Map.Entry<TradingSideEntity, Boolean>> entrySet = this.orderType.entrySet();
                    Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
                    Iterator<T> it2 = entrySet.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        Object value = ((Map.Entry) obj).getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                        if (((Boolean) value).booleanValue()) {
                            break;
                        }
                    }
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry != null) {
                        return (TradingSideEntity) entry.getKey();
                    }
                }
            }
        }
        return null;
    }

    private final List<String> mapOrderStatus() {
        if (this.orderStatus.isEmpty()) {
            HashMap<TradingSideEntity, Boolean> hashMap = this.orderType;
            if (!hashMap.isEmpty()) {
                Iterator<Map.Entry<TradingSideEntity, Boolean>> it = hashMap.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().booleanValue()) {
                        List<OrderHistoryStatus> completeStatusList = completeStatusList();
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(completeStatusList, 10));
                        Iterator<T> it2 = completeStatusList.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(OrderResultStatusKt.toTradingStatus((OrderHistoryStatus) it2.next()).getKey());
                        }
                        return arrayList;
                    }
                }
            }
        }
        HashSet<OrderHistoryStatus> hashSet = this.orderStatus;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(hashSet, 10));
        Iterator<T> it3 = hashSet.iterator();
        while (it3.hasNext()) {
            arrayList2.add(OrderResultStatusKt.toTradingStatus((OrderHistoryStatus) it3.next()).getKey());
        }
        return arrayList2;
    }

    public final void setFilterCompleteStatus(OrderHistoryStatus status, boolean checked) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (!checked) {
            this.orderStatus.remove(status);
        } else {
            this.orderStatus.add(status);
        }
    }

    /* compiled from: OrderHistoryViewModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ(\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ#\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0011H\u0016¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryViewModel$OrderPagingSource;", "Landroidx/paging/PagingSource;", "", "Lcom/moneyfarm/sections/instrument/order/model/OrderHistoryUIModel;", "tradingOrderUseCase", "Lcom/moneyfarm/core/interactors/trading/TradingOrdersListUseCase;", "orderFilter", "Lcom/moneyfarm/core/interactors/trading/OrderFilter;", "<init>", "(Lcom/moneyfarm/core/interactors/trading/TradingOrdersListUseCase;Lcom/moneyfarm/core/interactors/trading/OrderFilter;)V", "load", "Landroidx/paging/PagingSource$LoadResult;", Message.JsonKeys.PARAMS, "Landroidx/paging/PagingSource$LoadParams;", "(Landroidx/paging/PagingSource$LoadParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRefreshKey", "state", "Landroidx/paging/PagingState;", "(Landroidx/paging/PagingState;)Ljava/lang/Integer;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class OrderPagingSource extends PagingSource<Integer, OrderHistoryUIModel> {
        public static final int $stable = 8;
        private final OrderFilter orderFilter;
        private final TradingOrdersListUseCase tradingOrderUseCase;

        public OrderPagingSource(TradingOrdersListUseCase tradingOrderUseCase, OrderFilter orderFilter) {
            Intrinsics.checkNotNullParameter(tradingOrderUseCase, "tradingOrderUseCase");
            Intrinsics.checkNotNullParameter(orderFilter, "orderFilter");
            this.tradingOrderUseCase = tradingOrderUseCase;
            this.orderFilter = orderFilter;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0086 A[Catch: Exception -> 0x0167, TryCatch #0 {Exception -> 0x0167, blocks: (B:11:0x0032, B:12:0x007f, B:14:0x0086, B:15:0x00ac, B:17:0x00b2, B:19:0x00dc, B:21:0x00e4, B:23:0x00ec, B:25:0x00f5, B:29:0x0137, B:30:0x014a, B:32:0x0155, B:33:0x015d, B:37:0x013a, B:39:0x013e, B:40:0x0161, B:41:0x0166, B:45:0x0041, B:47:0x004e, B:48:0x0054), top: B:7:0x0026 }] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0155 A[Catch: Exception -> 0x0167, TryCatch #0 {Exception -> 0x0167, blocks: (B:11:0x0032, B:12:0x007f, B:14:0x0086, B:15:0x00ac, B:17:0x00b2, B:19:0x00dc, B:21:0x00e4, B:23:0x00ec, B:25:0x00f5, B:29:0x0137, B:30:0x014a, B:32:0x0155, B:33:0x015d, B:37:0x013a, B:39:0x013e, B:40:0x0161, B:41:0x0166, B:45:0x0041, B:47:0x004e, B:48:0x0054), top: B:7:0x0026 }] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x015c  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x013a A[Catch: Exception -> 0x0167, TryCatch #0 {Exception -> 0x0167, blocks: (B:11:0x0032, B:12:0x007f, B:14:0x0086, B:15:0x00ac, B:17:0x00b2, B:19:0x00dc, B:21:0x00e4, B:23:0x00ec, B:25:0x00f5, B:29:0x0137, B:30:0x014a, B:32:0x0155, B:33:0x015d, B:37:0x013a, B:39:0x013e, B:40:0x0161, B:41:0x0166, B:45:0x0041, B:47:0x004e, B:48:0x0054), top: B:7:0x0026 }] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x003e  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
        @Override // androidx.paging.PagingSource
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object load(PagingSource.LoadParams<Integer> loadParams, Continuation<? super PagingSource.LoadResult<Integer, OrderHistoryUIModel>> continuation) {
            OrderHistoryViewModel$OrderPagingSource$load$1 orderHistoryViewModel$OrderPagingSource$load$1;
            int i;
            Ref.IntRef intRef;
            Either either;
            ArrayList emptyList;
            try {
                if (continuation instanceof OrderHistoryViewModel$OrderPagingSource$load$1) {
                    orderHistoryViewModel$OrderPagingSource$load$1 = (OrderHistoryViewModel$OrderPagingSource$load$1) continuation;
                    if ((orderHistoryViewModel$OrderPagingSource$load$1.label & Integer.MIN_VALUE) != 0) {
                        orderHistoryViewModel$OrderPagingSource$load$1.label -= Integer.MIN_VALUE;
                        Object obj = orderHistoryViewModel$OrderPagingSource$load$1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        i = orderHistoryViewModel$OrderPagingSource$load$1.label;
                        if (i != 0) {
                            ResultKt.throwOnFailure(obj);
                            Ref.IntRef intRef2 = new Ref.IntRef();
                            Integer key = loadParams.getKey();
                            intRef2.element = key != null ? key.intValue() : 0;
                            TradingOrdersListUseCase tradingOrdersListUseCase = this.tradingOrderUseCase;
                            OrderFilter copy$default = OrderFilter.copy$default(this.orderFilter, null, null, null, null, Boxing.boxInt(intRef2.element), null, 47, null);
                            orderHistoryViewModel$OrderPagingSource$load$1.L$0 = SpillingKt.nullOutSpilledVariable(loadParams);
                            orderHistoryViewModel$OrderPagingSource$load$1.L$1 = intRef2;
                            orderHistoryViewModel$OrderPagingSource$load$1.label = 1;
                            Object execute2 = tradingOrdersListUseCase.execute2(copy$default, (Continuation<? super Either<? extends MfErrorEntity, PageOrderList>>) orderHistoryViewModel$OrderPagingSource$load$1);
                            if (execute2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            intRef = intRef2;
                            obj = execute2;
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            intRef = (Ref.IntRef) orderHistoryViewModel$OrderPagingSource$load$1.L$1;
                            ResultKt.throwOnFailure(obj);
                        }
                        either = (Either) obj;
                        if (!(either instanceof Either.Right)) {
                            PageOrderList pageOrderList = (PageOrderList) ((Either.Right) either).getValue();
                            intRef.element = pageOrderList.getPage() + 1;
                            List<OrderUIModel> orderList = pageOrderList.getOrderList();
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(orderList, 10));
                            for (OrderUIModel orderUIModel : orderList) {
                                String id = orderUIModel.getId();
                                String instrumentId = orderUIModel.getInstrumentId();
                                Date creationDate = orderUIModel.getCreationDate();
                                String iconUrl = orderUIModel.getIconUrl();
                                int iconPlaceholderRes = orderUIModel.getIconPlaceholderRes();
                                String nameStock = orderUIModel.getNameStock();
                                String orderSubTitle = OrderUIModelKt.orderSubTitle(orderUIModel);
                                String orderCostAmountFormatted = (orderUIModel.getStatus() == OrderStatus.Rejected || orderUIModel.getStatus() == OrderStatus.Expired || orderUIModel.getStatus() == OrderStatus.Cancelled) ? null : orderUIModel.orderCostAmountFormatted(true);
                                int i2 = R.dimen.IconSize32;
                                LinkStyle linkStyle = LinkStyle.Normal;
                                String lowerCase = OrderResultStatusKt.toOrderHistoryStatus(orderUIModel.getStatus()).getLabel().toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                arrayList.add(new OrderHistoryUIModel(id, instrumentId, creationDate, null, iconUrl, iconPlaceholderRes, null, nameStock, orderSubTitle, orderCostAmountFormatted, lowerCase, null, Boxing.boxInt(i2), null, Boxing.boxInt(OrderResultStatusKt.toOrderHistoryStatus(orderUIModel.getStatus()).getColor()), linkStyle));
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
            orderHistoryViewModel$OrderPagingSource$load$1 = new OrderHistoryViewModel$OrderPagingSource$load$1(this, continuation);
            Object obj2 = orderHistoryViewModel$OrderPagingSource$load$1.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = orderHistoryViewModel$OrderPagingSource$load$1.label;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.paging.PagingSource
        public Integer getRefreshKey(PagingState<Integer, OrderHistoryUIModel> state) {
            Integer nextKey;
            int intValue;
            Integer prevKey;
            Intrinsics.checkNotNullParameter(state, "state");
            Integer anchorPosition = state.getAnchorPosition();
            if (anchorPosition != null) {
                PagingSource.LoadResult.Page<Integer, OrderHistoryUIModel> closestPageToPosition = state.closestPageToPosition(anchorPosition.intValue());
                if (closestPageToPosition != null && (prevKey = closestPageToPosition.getPrevKey()) != null) {
                    intValue = prevKey.intValue() + 1;
                } else if (closestPageToPosition != null && (nextKey = closestPageToPosition.getNextKey()) != null) {
                    intValue = nextKey.intValue() - 1;
                }
                return Integer.valueOf(intValue);
            }
            return null;
        }
    }
}
