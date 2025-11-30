package com.moneyfarm.domain.repository;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.Currency;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.ExchangeStatusEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import com.moneyfarm.domain.entities.trading.CurrencyExchangeRate;
import com.moneyfarm.domain.entities.trading.EstimateFeesEntity;
import com.moneyfarm.domain.entities.trading.EstimateFeesRequestEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.domain.entities.trading.InstrumentTaxEntity;
import com.moneyfarm.domain.entities.trading.InstrumentTaxesRequestEntity;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesEntity;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesRequestEntity;
import com.moneyfarm.domain.entities.trading.MarketFeesEntity;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import com.moneyfarm.domain.entities.trading.RecurringOrderStatusEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
import com.moneyfarm.domain.entities.trading.TradingCancellation;
import com.moneyfarm.domain.entities.trading.TradingOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderRequestEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderStatusCancelEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderRequestEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrdersSummaryEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.moneyfarm.domain.entities.trading.TradingStatus;
import com.rudderstack.android.sdk.core.MessageType;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: TradingRepository.kt */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJx\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\u00032\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0016H¦@¢\u0006\u0002\u0010\u0017J,\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0019\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u0016H¦@¢\u0006\u0002\u0010\u001aJ\"\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001c0\u00032\u0006\u0010\u0019\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u001dJ4\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001f0\u00032\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\rH¦@¢\u0006\u0002\u0010#Jn\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\n0\u00032\u0006\u0010&\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\f2\b\b\u0002\u0010\u0015\u001a\u00020\u0016H¦@¢\u0006\u0002\u0010-J\\\u0010.\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\n0\u00032\u0006\u0010/\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\f2\b\b\u0002\u0010\u0015\u001a\u00020\u0016H¦@¢\u0006\u0002\u00100J6\u00101\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002020\f0\u00032\u0006\u0010&\u001a\u00020\r2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\fH¦@¢\u0006\u0002\u00103J\"\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002050\u00032\u0006\u00106\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u001dJ\"\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002080\u00032\u0006\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\bJ\"\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020:0\u00032\u0006\u0010\u0006\u001a\u00020;H¦@¢\u0006\u0002\u0010<J(\u0010=\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0\f0\u00032\u0006\u0010?\u001a\u00020@H¦@¢\u0006\u0002\u0010AJ\"\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020C0\u00032\u0006\u0010?\u001a\u00020DH¦@¢\u0006\u0002\u0010EJ\\\u0010F\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0\n0\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010H2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H¦@¢\u0006\u0002\u0010IJ\"\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020G0\u00032\u0006\u0010?\u001a\u00020KH¦@¢\u0006\u0002\u0010LJ*\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020G0\u00032\u0006\u0010N\u001a\u00020\r2\u0006\u0010O\u001a\u00020PH¦@¢\u0006\u0002\u0010QJ\"\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020S0\u00032\u0006\u0010N\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u001dJ(\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020U0\u00032\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\r0\fH¦@¢\u0006\u0002\u0010WJ*\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020S0\u00032\u0006\u0010\u000b\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\u0013H¦@¢\u0006\u0002\u0010ZJ\"\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\\0\u00032\u0006\u0010]\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u001dJ*\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020_0\u00032\u0006\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020aH¦@¢\u0006\u0002\u0010c¨\u0006dÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/TradingRepository;", "", "createTradingOrder", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;", "order", "Lcom/moneyfarm/domain/entities/trading/TradingOrderRequestEntity;", "(Lcom/moneyfarm/domain/entities/trading/TradingOrderRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrder", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "portfolioId", "", "", "status", "instrumentId", "side", "Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", MessageType.PAGE, "", "pageSize", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrderById", "orderId", "(Ljava/lang/String;Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelTradingOrder", "Lcom/moneyfarm/domain/entities/trading/TradingOrderStatusCancelEntity;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingCancellationRequest", "Lcom/moneyfarm/domain/entities/trading/TradingCancellation;", "orderStatus", "Lcom/moneyfarm/domain/entities/trading/TradingStatus;", "rejectionStatus", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingStatus;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrderInstrument", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentEntity;", "productId", "collectionId", "sort", "Lcom/moneyfarm/domain/entities/SortTypeEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentsSortFieldEntity;", "assetTypes", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/moneyfarm/domain/entities/SortTypeEntity;Ljava/util/List;Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrderInstrumentDiscover", "queryString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingCollections", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentExchangeStatus", "Lcom/moneyfarm/domain/entities/portfolioInstrument/ExchangeStatusEntity;", "exchangeId", "calculateMarketFees", "Lcom/moneyfarm/domain/entities/trading/MarketFeesEntity;", "getEstimateFees", "Lcom/moneyfarm/domain/entities/trading/EstimateFeesEntity;", "Lcom/moneyfarm/domain/entities/trading/EstimateFeesRequestEntity;", "(Lcom/moneyfarm/domain/entities/trading/EstimateFeesRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateInstrumentTaxes", "Lcom/moneyfarm/domain/entities/trading/InstrumentTaxEntity;", "request", "Lcom/moneyfarm/domain/entities/trading/InstrumentTaxesRequestEntity;", "(Lcom/moneyfarm/domain/entities/trading/InstrumentTaxesRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateInstrumentTradingRules", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity;", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesRequestEntity;", "(Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecurringTradingOrders", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "Lcom/moneyfarm/domain/entities/trading/RecurringOrderStatusEntity;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/RecurringOrderStatusEntity;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createRecurringTradingOrder", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderRequestEntity;", "(Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRecurringTradingOrder", "id", "tradingAmount", "Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelRecurringTradingOrder", "", "getRecurringTradingOrdersSummary", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrdersSummaryEntity;", "portfolioIds", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRecurringTradingOrderDayOfMonth", "dayOfMonth", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPromoFreeFees", "Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;", "url", "getFxRate", "Lcom/moneyfarm/domain/entities/trading/CurrencyExchangeRate;", "source", "Lcom/moneyfarm/domain/entities/portfolio/Currency;", FirebaseAnalytics.Param.DESTINATION, "(Lcom/moneyfarm/domain/entities/portfolio/Currency;Lcom/moneyfarm/domain/entities/portfolio/Currency;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface TradingRepository {
    Object calculateInstrumentTaxes(InstrumentTaxesRequestEntity instrumentTaxesRequestEntity, Continuation<? super Either<? extends MfErrorEntity, ? extends List<InstrumentTaxEntity>>> continuation);

    Object calculateInstrumentTradingRules(InstrumentTradingRulesRequestEntity instrumentTradingRulesRequestEntity, Continuation<? super Either<? extends MfErrorEntity, InstrumentTradingRulesEntity>> continuation);

    @Deprecated(message = "We have to use this api for recurring orders until the backend will be ready", replaceWith = @ReplaceWith(expression = "calculateTradingFees()", imports = {}))
    Object calculateMarketFees(TradingOrderRequestEntity tradingOrderRequestEntity, Continuation<? super Either<? extends MfErrorEntity, MarketFeesEntity>> continuation);

    Object cancelRecurringTradingOrder(String str, Continuation<? super Either<? extends MfErrorEntity, Unit>> continuation);

    Object cancelTradingOrder(String str, Continuation<? super Either<? extends MfErrorEntity, TradingOrderStatusCancelEntity>> continuation);

    Object createRecurringTradingOrder(TradingRecurringOrderRequestEntity tradingRecurringOrderRequestEntity, Continuation<? super Either<? extends MfErrorEntity, TradingRecurringOrderEntity>> continuation);

    Object createTradingOrder(TradingOrderRequestEntity tradingOrderRequestEntity, Continuation<? super Either<? extends MfErrorEntity, TradingOrderEntity>> continuation);

    Object getCurrentExchangeStatus(String str, Continuation<? super Either<? extends MfErrorEntity, ExchangeStatusEntity>> continuation);

    Object getEstimateFees(EstimateFeesRequestEntity estimateFeesRequestEntity, Continuation<? super Either<? extends MfErrorEntity, EstimateFeesEntity>> continuation);

    Object getFxRate(Currency currency, Currency currency2, Continuation<? super Either<? extends MfErrorEntity, CurrencyExchangeRate>> continuation);

    Object getPromoFreeFees(String str, Continuation<? super Either<? extends MfErrorEntity, PromoFreeFeesEntity>> continuation);

    Object getRecurringTradingOrders(String str, RecurringOrderStatusEntity recurringOrderStatusEntity, String str2, Integer num, Integer num2, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<TradingRecurringOrderEntity>>> continuation);

    Object getRecurringTradingOrdersSummary(List<String> list, Continuation<? super Either<? extends MfErrorEntity, TradingRecurringOrdersSummaryEntity>> continuation);

    Object getTradingCancellationRequest(String str, TradingStatus tradingStatus, String str2, Continuation<? super Either<? extends MfErrorEntity, TradingCancellation>> continuation);

    Object getTradingCollections(String str, List<? extends AssetTypeEntity> list, Continuation<? super Either<? extends MfErrorEntity, ? extends List<InstrumentCollectionEntity>>> continuation);

    Object getTradingOrder(List<String> list, List<String> list2, List<String> list3, TradingSideEntity tradingSideEntity, Integer num, Integer num2, CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<TradingOrderEntity>>> continuation);

    Object getTradingOrderById(String str, CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, TradingOrderEntity>> continuation);

    Object getTradingOrderInstrument(String str, String str2, Integer num, Integer num2, SortTypeEntity<InstrumentsSortFieldEntity> sortTypeEntity, List<? extends AssetTypeEntity> list, CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<InstrumentEntity>>> continuation);

    Object getTradingOrderInstrumentDiscover(String str, String str2, Integer num, Integer num2, List<? extends AssetTypeEntity> list, CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<InstrumentEntity>>> continuation);

    Object updateRecurringTradingOrder(String str, TradingAmountEntity tradingAmountEntity, Continuation<? super Either<? extends MfErrorEntity, TradingRecurringOrderEntity>> continuation);

    Object updateRecurringTradingOrderDayOfMonth(String str, int i, Continuation<? super Either<? extends MfErrorEntity, Unit>> continuation);

    /* compiled from: TradingRepository.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getTradingOrder$default(TradingRepository tradingRepository, List list, List list2, List list3, TradingSideEntity tradingSideEntity, Integer num, Integer num2, CachePolicy cachePolicy, Continuation continuation, int i, Object obj) {
        if (obj == null) {
            return tradingRepository.getTradingOrder(list, list2, list3, tradingSideEntity, num, num2, (i & 64) != 0 ? CachePolicy.Never.INSTANCE : cachePolicy, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTradingOrder");
    }

    static /* synthetic */ Object getTradingOrderById$default(TradingRepository tradingRepository, String str, CachePolicy cachePolicy, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTradingOrderById");
        }
        if ((i & 2) != 0) {
            cachePolicy = CachePolicy.Never.INSTANCE;
        }
        return tradingRepository.getTradingOrderById(str, cachePolicy, continuation);
    }

    static /* synthetic */ Object getTradingOrderInstrument$default(TradingRepository tradingRepository, String str, String str2, Integer num, Integer num2, SortTypeEntity sortTypeEntity, List list, CachePolicy cachePolicy, Continuation continuation, int i, Object obj) {
        if (obj == null) {
            return tradingRepository.getTradingOrderInstrument(str, str2, num, num2, sortTypeEntity, list, (i & 64) != 0 ? CachePolicy.Never.INSTANCE : cachePolicy, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTradingOrderInstrument");
    }

    static /* synthetic */ Object getTradingOrderInstrumentDiscover$default(TradingRepository tradingRepository, String str, String str2, Integer num, Integer num2, List list, CachePolicy cachePolicy, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTradingOrderInstrumentDiscover");
        }
        if ((i & 32) != 0) {
            cachePolicy = CachePolicy.Never.INSTANCE;
        }
        return tradingRepository.getTradingOrderInstrumentDiscover(str, str2, num, num2, list, cachePolicy, continuation);
    }

    static /* synthetic */ Object getRecurringTradingOrders$default(TradingRepository tradingRepository, String str, RecurringOrderStatusEntity recurringOrderStatusEntity, String str2, Integer num, Integer num2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRecurringTradingOrders");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            recurringOrderStatusEntity = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            num2 = null;
        }
        return tradingRepository.getRecurringTradingOrders(str, recurringOrderStatusEntity, str2, num, num2, continuation);
    }
}
