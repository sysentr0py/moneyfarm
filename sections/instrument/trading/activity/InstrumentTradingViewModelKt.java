package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.BigDecimalExtKt;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentTickSize;
import com.moneyfarm.domain.entities.trading.RecurringOrderStatusEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingTypeEntity;
import com.moneyfarm.domain.interactor.recurringOrder.AssetTypeRecurringPlanSupportUseCase;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.MarketStatus;
import com.moneyfarm.sections.instrument.trading.model.TradingInstrumentBaseConfig;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import com.moneyfarm.sections.instrument.trading.model.UIMarketStatus;
import com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesUIModelMapper;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\"\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\u001a\n\u0010\b\u001a\u00020\t*\u00020\n\u001a(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u0012\u001a\u0014\u0010\u0013\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002\u001a\u001e\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0001H\u0002\u001a(\u0010\u001c\u001a\u00020\n2\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001e\u001a\u00020\u0003H\u0002¨\u0006\u001f"}, d2 = {"availableOrderTypes", "", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingInstrumentBaseConfig;", "recurringPlanEnabled", "", "assetTypeRecurringPlanSupportUseCase", "Lcom/moneyfarm/domain/interactor/recurringOrder/AssetTypeRecurringPlanSupportUseCase;", "buildTradingRulesUIModelMapperOptions", "Lcom/moneyfarm/sections/instrument/trading/tradingRulesInfo/TradingRulesUIModelMapper$Options;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState;", "getActiveRecurringPlanDayOfMonth", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "Lcom/moneyfarm/domain/repository/TradingRepository;", "portfolioId", "", "(Lcom/moneyfarm/domain/repository/TradingRepository;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInitialLimitPrice", "Ljava/math/BigDecimal;", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "type", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "getApplicableTickSize", "limitPrice", "tickSizeList", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentTickSize;", "buildOrderTypeConfigForNewDetails", "currentSelectedType", "newDetails", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentTradingViewModelKt {

    /* compiled from: InstrumentTradingViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TradingTypeEntity.values().length];
            try {
                iArr[TradingTypeEntity.Market.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TradingTypeEntity.Limit.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InstrumentTradingFlowTypeUI.values().length];
            try {
                iArr2[InstrumentTradingFlowTypeUI.Buy.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[InstrumentTradingFlowTypeUI.Sell.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final /* synthetic */ Object access$getActiveRecurringPlanDayOfMonth(TradingRepository tradingRepository, String str, Continuation continuation) {
        return getActiveRecurringPlanDayOfMonth(tradingRepository, str, continuation);
    }

    public static final /* synthetic */ BigDecimal access$getInitialLimitPrice(StockDetailUIModel stockDetailUIModel, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
        return getInitialLimitPrice(stockDetailUIModel, instrumentTradingFlowTypeUI);
    }

    public static final List<TradingOrderTypeConfigUIState.Type> availableOrderTypes(TradingInstrumentBaseConfig tradingInstrumentBaseConfig, boolean z, AssetTypeRecurringPlanSupportUseCase assetTypeRecurringPlanSupportUseCase) {
        List<TradingTypeEntity> supportedOrderTypes;
        Intrinsics.checkNotNullParameter(tradingInstrumentBaseConfig, "<this>");
        Intrinsics.checkNotNullParameter(assetTypeRecurringPlanSupportUseCase, "assetTypeRecurringPlanSupportUseCase");
        List createListBuilder = CollectionsKt.createListBuilder();
        DetailedInstrumentEntity detailedInstrumentEntity = tradingInstrumentBaseConfig.getDetailedInstrumentEntity();
        if (detailedInstrumentEntity != null && (supportedOrderTypes = detailedInstrumentEntity.getSupportedOrderTypes()) != null) {
            EnumEntries<TradingTypeEntity> enumEntries = supportedOrderTypes;
            if (enumEntries.isEmpty()) {
                enumEntries = TradingTypeEntity.getEntries();
            }
            List<TradingTypeEntity> list = enumEntries;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    int i = WhenMappings.$EnumSwitchMapping$0[((TradingTypeEntity) it.next()).ordinal()];
                    if (i == 1) {
                        createListBuilder.add(TradingOrderTypeConfigUIState.Type.InstantOrder.INSTANCE);
                    } else {
                        if (i != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        createListBuilder.add(TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE);
                    }
                }
            }
        }
        DetailedInstrumentEntity detailedInstrumentEntity2 = tradingInstrumentBaseConfig.getDetailedInstrumentEntity();
        AssetTypeEntity assetType = detailedInstrumentEntity2 != null ? detailedInstrumentEntity2.getAssetType() : null;
        if (z && assetType != null && assetTypeRecurringPlanSupportUseCase.invoke(assetType)) {
            createListBuilder.add(new TradingOrderTypeConfigUIState.Type.RecurringOrder(false, 1, null));
        }
        return CollectionsKt.build(createListBuilder);
    }

    public static final TradingRulesUIModelMapper.Options buildTradingRulesUIModelMapperOptions(TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState) {
        Intrinsics.checkNotNullParameter(tradingOrderTypeConfigUIState, "<this>");
        return new TradingRulesUIModelMapper.Options(false, tradingOrderTypeConfigUIState.getSelectedType() instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object getActiveRecurringPlanDayOfMonth(TradingRepository tradingRepository, String str, Continuation<? super Either<? extends MfErrorEntity, Integer>> continuation) {
        InstrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$1 instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$1;
        int i;
        Either either;
        if (continuation instanceof InstrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$1) {
            instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$1 = (InstrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$1) continuation;
            if ((instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$1.label & Integer.MIN_VALUE) != 0) {
                instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$1.label -= Integer.MIN_VALUE;
                InstrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$1 instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$12 = instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$1;
                Object obj = instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    RecurringOrderStatusEntity recurringOrderStatusEntity = RecurringOrderStatusEntity.Active;
                    Integer boxInt = Boxing.boxInt(0);
                    Integer boxInt2 = Boxing.boxInt(1);
                    instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$12.L$0 = SpillingKt.nullOutSpilledVariable(tradingRepository);
                    instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$12.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$12.label = 1;
                    obj = tradingRepository.getRecurringTradingOrders(str, recurringOrderStatusEntity, null, boxInt, boxInt2, instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$12);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    TradingRecurringOrderEntity tradingRecurringOrderEntity = (TradingRecurringOrderEntity) CollectionsKt.firstOrNull(((PaginateEntity) ((Either.Right) either).getValue()).getItems());
                    return new Either.Right(tradingRecurringOrderEntity != null ? Boxing.boxInt(tradingRecurringOrderEntity.getDayOfMonth()) : null);
                }
                if (either instanceof Either.Left) {
                    return either;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$1 = new InstrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$1(continuation);
        InstrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$1 instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$122 = instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$1;
        Object obj2 = instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = instrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$122.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
    }

    public static final BigDecimal getInitialLimitPrice(StockDetailUIModel stockDetailUIModel, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
        RoundingMode roundingMode;
        BigDecimal applicableTickSize = getApplicableTickSize(InstrumentTradingViewModel.INSTANCE.getLatestPriceRounded(stockDetailUIModel), stockDetailUIModel.getTickSize());
        if (applicableTickSize.signum() != 0) {
            int i = WhenMappings.$EnumSwitchMapping$1[instrumentTradingFlowTypeUI.ordinal()];
            if (i == 1) {
                roundingMode = RoundingMode.FLOOR;
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                roundingMode = RoundingMode.CEILING;
            }
            return BigDecimalExtKt.roundToMultiple(InstrumentTradingViewModel.INSTANCE.getLatestPriceRounded(stockDetailUIModel), applicableTickSize, roundingMode);
        }
        return InstrumentTradingViewModel.INSTANCE.getLatestPriceRounded(stockDetailUIModel);
    }

    private static final BigDecimal getApplicableTickSize(BigDecimal bigDecimal, List<InstrumentTickSize> list) {
        Object obj;
        BigDecimal tickSize;
        if (list.isEmpty()) {
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            return ZERO;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            InstrumentTickSize instrumentTickSize = (InstrumentTickSize) obj;
            if (bigDecimal.compareTo(instrumentTickSize.getMinPrice()) >= 0 && (instrumentTickSize.getMaxPrice() == null || bigDecimal.compareTo(instrumentTickSize.getMaxPrice()) <= 0)) {
                break;
            }
        }
        InstrumentTickSize instrumentTickSize2 = (InstrumentTickSize) obj;
        if (instrumentTickSize2 != null && (tickSize = instrumentTickSize2.getTickSize()) != null) {
            return tickSize;
        }
        BigDecimal ZERO2 = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO2, "ZERO");
        return ZERO2;
    }

    public static final TradingOrderTypeConfigUIState buildOrderTypeConfigForNewDetails(List<? extends TradingOrderTypeConfigUIState.Type> list, TradingOrderTypeConfigUIState.Type type, TradingInstrumentBaseConfig tradingInstrumentBaseConfig) {
        MarketStatus status;
        if (type == null && (type = (TradingOrderTypeConfigUIState.Type) CollectionsKt.firstOrNull((List) list)) == null) {
            type = TradingOrderTypeConfigUIState.Type.InstantOrder.INSTANCE;
        }
        UIMarketStatus marketStatus = tradingInstrumentBaseConfig.getMarketStatus();
        if (marketStatus != null && (status = marketStatus.getStatus()) != null && InstrumentTradingViewModel.INSTANCE.isClosedOrHalted(status) && Intrinsics.areEqual(type, TradingOrderTypeConfigUIState.Type.InstantOrder.INSTANCE) && list.contains(TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE)) {
            type = TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE;
        }
        return new TradingOrderTypeConfigUIState(list, type);
    }
}
