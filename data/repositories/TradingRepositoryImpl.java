package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.PaginateMapper;
import com.moneyfarm.data.mappers.portfolioInstrument.InstrumentAssetTypeMapper;
import com.moneyfarm.data.mappers.trading.EstimateFeesMapper;
import com.moneyfarm.data.mappers.trading.EstimateFeesRequestMapper;
import com.moneyfarm.data.mappers.trading.InstrumentCollectionMapper;
import com.moneyfarm.data.mappers.trading.InstrumentTaxMapper;
import com.moneyfarm.data.mappers.trading.InstrumentTaxesRequestMapper;
import com.moneyfarm.data.mappers.trading.InstrumentTradingRulesMapper;
import com.moneyfarm.data.mappers.trading.InstrumentTradingRulesRequestMapper;
import com.moneyfarm.data.mappers.trading.MarketFeeTypeMapper;
import com.moneyfarm.data.mappers.trading.PromoFreeFeesMapper;
import com.moneyfarm.data.mappers.trading.RecurringOrderStatusMapper;
import com.moneyfarm.data.mappers.trading.TradingAmountMapper;
import com.moneyfarm.data.mappers.trading.TradingAmountTypeMapper;
import com.moneyfarm.data.mappers.trading.TradingFxRateMapper;
import com.moneyfarm.data.mappers.trading.TradingOrderCancelStatusMapper;
import com.moneyfarm.data.mappers.trading.TradingOrderMapper;
import com.moneyfarm.data.mappers.trading.TradingOrderRequestMapper;
import com.moneyfarm.data.mappers.trading.TradingRecurringOrderMapper;
import com.moneyfarm.data.mappers.trading.TradingRecurringOrderRequestMapper;
import com.moneyfarm.data.mappers.trading.TradingRecurringOrdersSummaryMapper;
import com.moneyfarm.data.mappers.trading.TradingSideMapper;
import com.moneyfarm.data.mappers.trading.TradingTypeMapper;
import com.moneyfarm.data.publicApi.instruments.Instrument;
import com.moneyfarm.data.publicApi.trading.InstrumentTax;
import com.moneyfarm.data.publicApi.trading.InstrumentTaxesResponse;
import com.moneyfarm.data.publicApi.trading.TradingOrder;
import com.moneyfarm.data.publicApi.trading.TradingRecurringOrder;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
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
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.BaseRepository;
import com.moneyfarm.domain.repository.TradingRepository;
import com.rudderstack.android.sdk.core.MessageType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingRepositoryImpl.kt */
@Metadata(d1 = {"\u0000Â\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B»\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001c\u0012\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001c\u0012\b\b\u0002\u0010\"\u001a\u00020#\u0012\b\b\u0002\u0010$\u001a\u00020%\u0012\b\b\u0002\u0010&\u001a\u00020'\u0012\b\b\u0002\u0010(\u001a\u00020)\u0012\b\b\u0002\u0010*\u001a\u00020+\u0012\b\b\u0002\u0010,\u001a\u00020-\u0012\u0014\b\u0002\u0010.\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000\u001c\u0012\b\b\u0002\u00101\u001a\u000202\u0012\b\b\u0002\u00103\u001a\u000204\u0012\b\b\u0002\u00105\u001a\u000206\u0012\b\b\u0002\u00107\u001a\u000208\u0012\b\b\u0002\u00109\u001a\u00020:\u0012\u0006\u0010;\u001a\u00020<\u0012\u0006\u0010=\u001a\u00020>¢\u0006\u0004\b?\u0010@J\"\u0010A\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u001e0B2\u0006\u0010D\u001a\u00020EH\u0096@¢\u0006\u0002\u0010FJv\u0010G\u001a\u0014\u0012\u0004\u0012\u00020C\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0H0B2\u000e\u0010I\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010J2\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010J2\u000e\u0010M\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010J2\b\u0010N\u001a\u0004\u0018\u00010O2\b\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010S\u001a\u00020TH\u0096@¢\u0006\u0002\u0010UJ*\u0010V\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u001e0B2\u0006\u0010W\u001a\u00020K2\u0006\u0010S\u001a\u00020TH\u0096@¢\u0006\u0002\u0010XJ\"\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020Z0B2\u0006\u0010W\u001a\u00020KH\u0096@¢\u0006\u0002\u0010[J4\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020]0B2\u0006\u0010W\u001a\u00020K2\u0006\u0010^\u001a\u00020_2\b\u0010`\u001a\u0004\u0018\u00010KH\u0096@¢\u0006\u0002\u0010aJl\u0010b\u001a\u0014\u0012\u0004\u0012\u00020C\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0H0B2\u0006\u0010c\u001a\u00020K2\b\u0010d\u001a\u0004\u0018\u00010K2\b\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010Q2\u000e\u0010e\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010f2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020i0J2\u0006\u0010S\u001a\u00020TH\u0096@¢\u0006\u0002\u0010jJZ\u0010k\u001a\u0014\u0012\u0004\u0012\u00020C\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0H0B2\u0006\u0010l\u001a\u00020K2\u0006\u0010c\u001a\u00020K2\b\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010Q2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020i0J2\u0006\u0010S\u001a\u00020TH\u0096@¢\u0006\u0002\u0010mJ6\u0010n\u001a\u0014\u0012\u0004\u0012\u00020C\u0012\n\u0012\b\u0012\u0004\u0012\u00020o0J0B2\u0006\u0010c\u001a\u00020K2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020i0JH\u0096@¢\u0006\u0002\u0010pJ\"\u0010q\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020r0B2\u0006\u0010s\u001a\u00020KH\u0096@¢\u0006\u0002\u0010[J\"\u0010t\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020u0B2\u0006\u0010D\u001a\u00020EH\u0097@¢\u0006\u0002\u0010FJ\"\u0010v\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020w0B2\u0006\u0010D\u001a\u00020xH\u0096@¢\u0006\u0002\u0010yJ(\u0010z\u001a\u0014\u0012\u0004\u0012\u00020C\u0012\n\u0012\b\u0012\u0004\u0012\u00020{0J0B2\u0006\u0010|\u001a\u00020}H\u0096@¢\u0006\u0002\u0010~J%\u0010\u007f\u001a\u000f\u0012\u0004\u0012\u00020C\u0012\u0005\u0012\u00030\u0080\u00010B2\u0007\u0010|\u001a\u00030\u0081\u0001H\u0096@¢\u0006\u0003\u0010\u0082\u0001JU\u0010\u0083\u0001\u001a\u0014\u0012\u0004\u0012\u00020C\u0012\n\u0012\b\u0012\u0004\u0012\u0002000H0B2\b\u0010I\u001a\u0004\u0018\u00010K2\t\u0010L\u001a\u0005\u0018\u00010\u0084\u00012\b\u0010M\u001a\u0004\u0018\u00010K2\b\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010QH\u0096@¢\u0006\u0003\u0010\u0085\u0001J%\u0010\u0086\u0001\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u0002000B2\u0007\u0010|\u001a\u00030\u0087\u0001H\u0096@¢\u0006\u0003\u0010\u0088\u0001J/\u0010\u0089\u0001\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u0002000B2\u0007\u0010\u008a\u0001\u001a\u00020K2\b\u0010\u008b\u0001\u001a\u00030\u008c\u0001H\u0096@¢\u0006\u0003\u0010\u008d\u0001J%\u0010\u008e\u0001\u001a\u000f\u0012\u0004\u0012\u00020C\u0012\u0005\u0012\u00030\u008f\u00010B2\u0007\u0010\u008a\u0001\u001a\u00020KH\u0096@¢\u0006\u0002\u0010[J,\u0010\u0090\u0001\u001a\u000f\u0012\u0004\u0012\u00020C\u0012\u0005\u0012\u00030\u0091\u00010B2\r\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020K0JH\u0096@¢\u0006\u0003\u0010\u0093\u0001J.\u0010\u0094\u0001\u001a\u000f\u0012\u0004\u0012\u00020C\u0012\u0005\u0012\u00030\u008f\u00010B2\u0006\u0010I\u001a\u00020K2\u0007\u0010\u0095\u0001\u001a\u00020QH\u0096@¢\u0006\u0003\u0010\u0096\u0001J%\u0010\u0097\u0001\u001a\u000f\u0012\u0004\u0012\u00020C\u0012\u0005\u0012\u00030\u0098\u00010B2\u0007\u0010\u0099\u0001\u001a\u00020KH\u0096@¢\u0006\u0002\u0010[J1\u0010\u009a\u0001\u001a\u000f\u0012\u0004\u0012\u00020C\u0012\u0005\u0012\u00030\u009b\u00010B2\b\u0010\u009c\u0001\u001a\u00030\u009d\u00012\b\u0010\u009e\u0001\u001a\u00030\u009d\u0001H\u0096@¢\u0006\u0003\u0010\u009f\u0001JV\u0010 \u0001\u001a\u000f\u0012\u0004\u0012\u00020C\u0012\u0005\u0012\u0003H¡\u00010B\"\n\b\u0000\u0010¡\u0001*\u00030¢\u00012\b\u0010£\u0001\u001a\u00030¤\u00012!\u0010¥\u0001\u001a\u001c\b\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u0003H¡\u00010§\u0001\u0012\u0007\u0012\u0005\u0018\u00010¢\u00010¦\u0001H\u0096A¢\u0006\u0003\u0010¨\u0001Jx\u0010©\u0001\u001a\u000f\u0012\u0004\u0012\u00020C\u0012\u0005\u0012\u0003H¡\u00010B\"\n\b\u0000\u0010¡\u0001*\u00030¢\u00012\u0006\u0010S\u001a\u00020T2\b\u0010£\u0001\u001a\u00030¤\u00012\u0007\u0010ª\u0001\u001a\u00020K2\u000f\u0010«\u0001\u001a\n\u0012\u0005\u0012\u0003H¡\u00010¬\u00012!\u0010¥\u0001\u001a\u001c\b\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u0003H¡\u00010§\u0001\u0012\u0007\u0012\u0005\u0018\u00010¢\u00010¦\u0001H\u0096A¢\u0006\u0003\u0010\u00ad\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010.\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006®\u0001"}, d2 = {"Lcom/moneyfarm/data/repositories/TradingRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "Lcom/moneyfarm/domain/repository/TradingRepository;", "mfClientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "instrumentAssetTypeMapper", "Lcom/moneyfarm/data/mappers/portfolioInstrument/InstrumentAssetTypeMapper;", "marketFeeTypeMapper", "Lcom/moneyfarm/data/mappers/trading/MarketFeeTypeMapper;", "tradingAmountTypeMapper", "Lcom/moneyfarm/data/mappers/trading/TradingAmountTypeMapper;", "tradingAmountMapper", "Lcom/moneyfarm/data/mappers/trading/TradingAmountMapper;", "tradingOrderMapper", "Lcom/moneyfarm/data/mappers/trading/TradingOrderMapper;", "tradingCancelOrderStatusMapper", "Lcom/moneyfarm/data/mappers/trading/TradingOrderCancelStatusMapper;", "tradingSideMapper", "Lcom/moneyfarm/data/mappers/trading/TradingSideMapper;", "tradingTypeMapper", "Lcom/moneyfarm/data/mappers/trading/TradingTypeMapper;", "tradingOrderRequestMapper", "Lcom/moneyfarm/data/mappers/trading/TradingOrderRequestMapper;", "instrumentTradingRulesMapper", "Lcom/moneyfarm/data/mappers/trading/InstrumentTradingRulesMapper;", "instrumentTradingRulesRequestMapper", "Lcom/moneyfarm/data/mappers/trading/InstrumentTradingRulesRequestMapper;", "paginateTradingOrderMapper", "Lcom/moneyfarm/data/mappers/PaginateMapper;", "Lcom/moneyfarm/data/publicApi/trading/TradingOrder;", "Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;", "paginateInstrumentMapper", "Lcom/moneyfarm/data/publicApi/instruments/Instrument;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentEntity;", "instrumentCollectionMapper", "Lcom/moneyfarm/data/mappers/trading/InstrumentCollectionMapper;", "instrumentTaxesRequestMapper", "Lcom/moneyfarm/data/mappers/trading/InstrumentTaxesRequestMapper;", "instrumentTaxMapper", "Lcom/moneyfarm/data/mappers/trading/InstrumentTaxMapper;", "recurringOrderStatusMapper", "Lcom/moneyfarm/data/mappers/trading/RecurringOrderStatusMapper;", "tradingRecurringOrderRequestMapper", "Lcom/moneyfarm/data/mappers/trading/TradingRecurringOrderRequestMapper;", "tradingRecurringOrderMapper", "Lcom/moneyfarm/data/mappers/trading/TradingRecurringOrderMapper;", "paginateTradingRecurringOrderMapper", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrder;", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "tradingRecurringOrdersSummaryMapper", "Lcom/moneyfarm/data/mappers/trading/TradingRecurringOrdersSummaryMapper;", "promoFreeFeesMapper", "Lcom/moneyfarm/data/mappers/trading/PromoFreeFeesMapper;", "tradingFxRateMapper", "Lcom/moneyfarm/data/mappers/trading/TradingFxRateMapper;", "estimateFeesMapper", "Lcom/moneyfarm/data/mappers/trading/EstimateFeesMapper;", "estimateFeesRequestMapper", "Lcom/moneyfarm/data/mappers/trading/EstimateFeesRequestMapper;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "<init>", "(Lcom/moneyfarm/data/http/MfClientManagerDelegate;Lcom/moneyfarm/data/mappers/portfolioInstrument/InstrumentAssetTypeMapper;Lcom/moneyfarm/data/mappers/trading/MarketFeeTypeMapper;Lcom/moneyfarm/data/mappers/trading/TradingAmountTypeMapper;Lcom/moneyfarm/data/mappers/trading/TradingAmountMapper;Lcom/moneyfarm/data/mappers/trading/TradingOrderMapper;Lcom/moneyfarm/data/mappers/trading/TradingOrderCancelStatusMapper;Lcom/moneyfarm/data/mappers/trading/TradingSideMapper;Lcom/moneyfarm/data/mappers/trading/TradingTypeMapper;Lcom/moneyfarm/data/mappers/trading/TradingOrderRequestMapper;Lcom/moneyfarm/data/mappers/trading/InstrumentTradingRulesMapper;Lcom/moneyfarm/data/mappers/trading/InstrumentTradingRulesRequestMapper;Lcom/moneyfarm/data/mappers/PaginateMapper;Lcom/moneyfarm/data/mappers/PaginateMapper;Lcom/moneyfarm/data/mappers/trading/InstrumentCollectionMapper;Lcom/moneyfarm/data/mappers/trading/InstrumentTaxesRequestMapper;Lcom/moneyfarm/data/mappers/trading/InstrumentTaxMapper;Lcom/moneyfarm/data/mappers/trading/RecurringOrderStatusMapper;Lcom/moneyfarm/data/mappers/trading/TradingRecurringOrderRequestMapper;Lcom/moneyfarm/data/mappers/trading/TradingRecurringOrderMapper;Lcom/moneyfarm/data/mappers/PaginateMapper;Lcom/moneyfarm/data/mappers/trading/TradingRecurringOrdersSummaryMapper;Lcom/moneyfarm/data/mappers/trading/PromoFreeFeesMapper;Lcom/moneyfarm/data/mappers/trading/TradingFxRateMapper;Lcom/moneyfarm/data/mappers/trading/EstimateFeesMapper;Lcom/moneyfarm/data/mappers/trading/EstimateFeesRequestMapper;Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;)V", "createTradingOrder", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "order", "Lcom/moneyfarm/domain/entities/trading/TradingOrderRequestEntity;", "(Lcom/moneyfarm/domain/entities/trading/TradingOrderRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrder", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "portfolioId", "", "", "status", "instrumentId", "side", "Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", MessageType.PAGE, "", "pageSize", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrderById", "orderId", "(Ljava/lang/String;Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelTradingOrder", "Lcom/moneyfarm/domain/entities/trading/TradingOrderStatusCancelEntity;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingCancellationRequest", "Lcom/moneyfarm/domain/entities/trading/TradingCancellation;", "orderStatus", "Lcom/moneyfarm/domain/entities/trading/TradingStatus;", "rejectionStatus", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingStatus;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrderInstrument", "productId", "collectionId", "sort", "Lcom/moneyfarm/domain/entities/SortTypeEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentsSortFieldEntity;", "assetTypes", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/moneyfarm/domain/entities/SortTypeEntity;Ljava/util/List;Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrderInstrumentDiscover", "queryString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingCollections", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentExchangeStatus", "Lcom/moneyfarm/domain/entities/portfolioInstrument/ExchangeStatusEntity;", "exchangeId", "calculateMarketFees", "Lcom/moneyfarm/domain/entities/trading/MarketFeesEntity;", "getEstimateFees", "Lcom/moneyfarm/domain/entities/trading/EstimateFeesEntity;", "Lcom/moneyfarm/domain/entities/trading/EstimateFeesRequestEntity;", "(Lcom/moneyfarm/domain/entities/trading/EstimateFeesRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateInstrumentTaxes", "Lcom/moneyfarm/domain/entities/trading/InstrumentTaxEntity;", "request", "Lcom/moneyfarm/domain/entities/trading/InstrumentTaxesRequestEntity;", "(Lcom/moneyfarm/domain/entities/trading/InstrumentTaxesRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateInstrumentTradingRules", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity;", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesRequestEntity;", "(Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecurringTradingOrders", "Lcom/moneyfarm/domain/entities/trading/RecurringOrderStatusEntity;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/RecurringOrderStatusEntity;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createRecurringTradingOrder", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderRequestEntity;", "(Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRecurringTradingOrder", "id", "tradingAmount", "Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelRecurringTradingOrder", "", "getRecurringTradingOrdersSummary", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrdersSummaryEntity;", "portfolioIds", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRecurringTradingOrderDayOfMonth", "dayOfMonth", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPromoFreeFees", "Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;", "url", "getFxRate", "Lcom/moneyfarm/domain/entities/trading/CurrencyExchangeRate;", "source", "Lcom/moneyfarm/domain/entities/portfolio/Currency;", FirebaseAnalytics.Param.DESTINATION, "(Lcom/moneyfarm/domain/entities/portfolio/Currency;Lcom/moneyfarm/domain/entities/portfolio/Currency;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cacheKey", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingRepositoryImpl implements BaseRepository, TradingRepository {
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final EstimateFeesMapper estimateFeesMapper;
    private final EstimateFeesRequestMapper estimateFeesRequestMapper;
    private final InstrumentAssetTypeMapper instrumentAssetTypeMapper;
    private final InstrumentCollectionMapper instrumentCollectionMapper;
    private final InstrumentTaxMapper instrumentTaxMapper;
    private final InstrumentTaxesRequestMapper instrumentTaxesRequestMapper;
    private final InstrumentTradingRulesMapper instrumentTradingRulesMapper;
    private final InstrumentTradingRulesRequestMapper instrumentTradingRulesRequestMapper;
    private final MarketFeeTypeMapper marketFeeTypeMapper;
    private final MfClientManagerDelegate mfClientManager;
    private final PaginateMapper<Instrument, InstrumentEntity> paginateInstrumentMapper;
    private final PaginateMapper<TradingOrder, TradingOrderEntity> paginateTradingOrderMapper;
    private final PaginateMapper<TradingRecurringOrder, TradingRecurringOrderEntity> paginateTradingRecurringOrderMapper;
    private final PromoFreeFeesMapper promoFreeFeesMapper;
    private final RecurringOrderStatusMapper recurringOrderStatusMapper;
    private final TradingAmountMapper tradingAmountMapper;
    private final TradingAmountTypeMapper tradingAmountTypeMapper;
    private final TradingOrderCancelStatusMapper tradingCancelOrderStatusMapper;
    private final TradingFxRateMapper tradingFxRateMapper;
    private final TradingOrderMapper tradingOrderMapper;
    private final TradingOrderRequestMapper tradingOrderRequestMapper;
    private final TradingRecurringOrderMapper tradingRecurringOrderMapper;
    private final TradingRecurringOrderRequestMapper tradingRecurringOrderRequestMapper;
    private final TradingRecurringOrdersSummaryMapper tradingRecurringOrdersSummaryMapper;
    private final TradingSideMapper tradingSideMapper;
    private final TradingTypeMapper tradingTypeMapper;

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public TradingRepositoryImpl(MfClientManagerDelegate mfClientManager, InstrumentAssetTypeMapper instrumentAssetTypeMapper, MarketFeeTypeMapper marketFeeTypeMapper, TradingAmountTypeMapper tradingAmountTypeMapper, TradingAmountMapper tradingAmountMapper, TradingOrderMapper tradingOrderMapper, TradingOrderCancelStatusMapper tradingCancelOrderStatusMapper, TradingSideMapper tradingSideMapper, TradingTypeMapper tradingTypeMapper, TradingOrderRequestMapper tradingOrderRequestMapper, InstrumentTradingRulesMapper instrumentTradingRulesMapper, InstrumentTradingRulesRequestMapper instrumentTradingRulesRequestMapper, PaginateMapper<TradingOrder, TradingOrderEntity> paginateTradingOrderMapper, PaginateMapper<Instrument, InstrumentEntity> paginateInstrumentMapper, InstrumentCollectionMapper instrumentCollectionMapper, InstrumentTaxesRequestMapper instrumentTaxesRequestMapper, InstrumentTaxMapper instrumentTaxMapper, RecurringOrderStatusMapper recurringOrderStatusMapper, TradingRecurringOrderRequestMapper tradingRecurringOrderRequestMapper, TradingRecurringOrderMapper tradingRecurringOrderMapper, PaginateMapper<TradingRecurringOrder, TradingRecurringOrderEntity> paginateTradingRecurringOrderMapper, TradingRecurringOrdersSummaryMapper tradingRecurringOrdersSummaryMapper, PromoFreeFeesMapper promoFreeFeesMapper, TradingFxRateMapper tradingFxRateMapper, EstimateFeesMapper estimateFeesMapper, EstimateFeesRequestMapper estimateFeesRequestMapper, ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker) {
        Intrinsics.checkNotNullParameter(mfClientManager, "mfClientManager");
        Intrinsics.checkNotNullParameter(instrumentAssetTypeMapper, "instrumentAssetTypeMapper");
        Intrinsics.checkNotNullParameter(marketFeeTypeMapper, "marketFeeTypeMapper");
        Intrinsics.checkNotNullParameter(tradingAmountTypeMapper, "tradingAmountTypeMapper");
        Intrinsics.checkNotNullParameter(tradingAmountMapper, "tradingAmountMapper");
        Intrinsics.checkNotNullParameter(tradingOrderMapper, "tradingOrderMapper");
        Intrinsics.checkNotNullParameter(tradingCancelOrderStatusMapper, "tradingCancelOrderStatusMapper");
        Intrinsics.checkNotNullParameter(tradingSideMapper, "tradingSideMapper");
        Intrinsics.checkNotNullParameter(tradingTypeMapper, "tradingTypeMapper");
        Intrinsics.checkNotNullParameter(tradingOrderRequestMapper, "tradingOrderRequestMapper");
        Intrinsics.checkNotNullParameter(instrumentTradingRulesMapper, "instrumentTradingRulesMapper");
        Intrinsics.checkNotNullParameter(instrumentTradingRulesRequestMapper, "instrumentTradingRulesRequestMapper");
        Intrinsics.checkNotNullParameter(paginateTradingOrderMapper, "paginateTradingOrderMapper");
        Intrinsics.checkNotNullParameter(paginateInstrumentMapper, "paginateInstrumentMapper");
        Intrinsics.checkNotNullParameter(instrumentCollectionMapper, "instrumentCollectionMapper");
        Intrinsics.checkNotNullParameter(instrumentTaxesRequestMapper, "instrumentTaxesRequestMapper");
        Intrinsics.checkNotNullParameter(instrumentTaxMapper, "instrumentTaxMapper");
        Intrinsics.checkNotNullParameter(recurringOrderStatusMapper, "recurringOrderStatusMapper");
        Intrinsics.checkNotNullParameter(tradingRecurringOrderRequestMapper, "tradingRecurringOrderRequestMapper");
        Intrinsics.checkNotNullParameter(tradingRecurringOrderMapper, "tradingRecurringOrderMapper");
        Intrinsics.checkNotNullParameter(paginateTradingRecurringOrderMapper, "paginateTradingRecurringOrderMapper");
        Intrinsics.checkNotNullParameter(tradingRecurringOrdersSummaryMapper, "tradingRecurringOrdersSummaryMapper");
        Intrinsics.checkNotNullParameter(promoFreeFeesMapper, "promoFreeFeesMapper");
        Intrinsics.checkNotNullParameter(tradingFxRateMapper, "tradingFxRateMapper");
        Intrinsics.checkNotNullParameter(estimateFeesMapper, "estimateFeesMapper");
        Intrinsics.checkNotNullParameter(estimateFeesRequestMapper, "estimateFeesRequestMapper");
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.mfClientManager = mfClientManager;
        this.instrumentAssetTypeMapper = instrumentAssetTypeMapper;
        this.marketFeeTypeMapper = marketFeeTypeMapper;
        this.tradingAmountTypeMapper = tradingAmountTypeMapper;
        this.tradingAmountMapper = tradingAmountMapper;
        this.tradingOrderMapper = tradingOrderMapper;
        this.tradingCancelOrderStatusMapper = tradingCancelOrderStatusMapper;
        this.tradingSideMapper = tradingSideMapper;
        this.tradingTypeMapper = tradingTypeMapper;
        this.tradingOrderRequestMapper = tradingOrderRequestMapper;
        this.instrumentTradingRulesMapper = instrumentTradingRulesMapper;
        this.instrumentTradingRulesRequestMapper = instrumentTradingRulesRequestMapper;
        this.paginateTradingOrderMapper = paginateTradingOrderMapper;
        this.paginateInstrumentMapper = paginateInstrumentMapper;
        this.instrumentCollectionMapper = instrumentCollectionMapper;
        this.instrumentTaxesRequestMapper = instrumentTaxesRequestMapper;
        this.instrumentTaxMapper = instrumentTaxMapper;
        this.recurringOrderStatusMapper = recurringOrderStatusMapper;
        this.tradingRecurringOrderRequestMapper = tradingRecurringOrderRequestMapper;
        this.tradingRecurringOrderMapper = tradingRecurringOrderMapper;
        this.paginateTradingRecurringOrderMapper = paginateTradingRecurringOrderMapper;
        this.tradingRecurringOrdersSummaryMapper = tradingRecurringOrdersSummaryMapper;
        this.promoFreeFeesMapper = promoFreeFeesMapper;
        this.tradingFxRateMapper = tradingFxRateMapper;
        this.estimateFeesMapper = estimateFeesMapper;
        this.estimateFeesRequestMapper = estimateFeesRequestMapper;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ TradingRepositoryImpl(com.moneyfarm.data.http.MfClientManagerDelegate r30, com.moneyfarm.data.mappers.portfolioInstrument.InstrumentAssetTypeMapper r31, com.moneyfarm.data.mappers.trading.MarketFeeTypeMapper r32, com.moneyfarm.data.mappers.trading.TradingAmountTypeMapper r33, com.moneyfarm.data.mappers.trading.TradingAmountMapper r34, com.moneyfarm.data.mappers.trading.TradingOrderMapper r35, com.moneyfarm.data.mappers.trading.TradingOrderCancelStatusMapper r36, com.moneyfarm.data.mappers.trading.TradingSideMapper r37, com.moneyfarm.data.mappers.trading.TradingTypeMapper r38, com.moneyfarm.data.mappers.trading.TradingOrderRequestMapper r39, com.moneyfarm.data.mappers.trading.InstrumentTradingRulesMapper r40, com.moneyfarm.data.mappers.trading.InstrumentTradingRulesRequestMapper r41, com.moneyfarm.data.mappers.PaginateMapper r42, com.moneyfarm.data.mappers.PaginateMapper r43, com.moneyfarm.data.mappers.trading.InstrumentCollectionMapper r44, com.moneyfarm.data.mappers.trading.InstrumentTaxesRequestMapper r45, com.moneyfarm.data.mappers.trading.InstrumentTaxMapper r46, com.moneyfarm.data.mappers.trading.RecurringOrderStatusMapper r47, com.moneyfarm.data.mappers.trading.TradingRecurringOrderRequestMapper r48, com.moneyfarm.data.mappers.trading.TradingRecurringOrderMapper r49, com.moneyfarm.data.mappers.PaginateMapper r50, com.moneyfarm.data.mappers.trading.TradingRecurringOrdersSummaryMapper r51, com.moneyfarm.data.mappers.trading.PromoFreeFeesMapper r52, com.moneyfarm.data.mappers.trading.TradingFxRateMapper r53, com.moneyfarm.data.mappers.trading.EstimateFeesMapper r54, com.moneyfarm.data.mappers.trading.EstimateFeesRequestMapper r55, com.moneyfarm.data.mappers.ApiExceptionMapper r56, com.moneyfarm.domain.reporting.ErrorTracker r57, int r58, kotlin.jvm.internal.DefaultConstructorMarker r59) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moneyfarm.data.repositories.TradingRepositoryImpl.<init>(com.moneyfarm.data.http.MfClientManagerDelegate, com.moneyfarm.data.mappers.portfolioInstrument.InstrumentAssetTypeMapper, com.moneyfarm.data.mappers.trading.MarketFeeTypeMapper, com.moneyfarm.data.mappers.trading.TradingAmountTypeMapper, com.moneyfarm.data.mappers.trading.TradingAmountMapper, com.moneyfarm.data.mappers.trading.TradingOrderMapper, com.moneyfarm.data.mappers.trading.TradingOrderCancelStatusMapper, com.moneyfarm.data.mappers.trading.TradingSideMapper, com.moneyfarm.data.mappers.trading.TradingTypeMapper, com.moneyfarm.data.mappers.trading.TradingOrderRequestMapper, com.moneyfarm.data.mappers.trading.InstrumentTradingRulesMapper, com.moneyfarm.data.mappers.trading.InstrumentTradingRulesRequestMapper, com.moneyfarm.data.mappers.PaginateMapper, com.moneyfarm.data.mappers.PaginateMapper, com.moneyfarm.data.mappers.trading.InstrumentCollectionMapper, com.moneyfarm.data.mappers.trading.InstrumentTaxesRequestMapper, com.moneyfarm.data.mappers.trading.InstrumentTaxMapper, com.moneyfarm.data.mappers.trading.RecurringOrderStatusMapper, com.moneyfarm.data.mappers.trading.TradingRecurringOrderRequestMapper, com.moneyfarm.data.mappers.trading.TradingRecurringOrderMapper, com.moneyfarm.data.mappers.PaginateMapper, com.moneyfarm.data.mappers.trading.TradingRecurringOrdersSummaryMapper, com.moneyfarm.data.mappers.trading.PromoFreeFeesMapper, com.moneyfarm.data.mappers.trading.TradingFxRateMapper, com.moneyfarm.data.mappers.trading.EstimateFeesMapper, com.moneyfarm.data.mappers.trading.EstimateFeesRequestMapper, com.moneyfarm.data.mappers.ApiExceptionMapper, com.moneyfarm.domain.reporting.ErrorTracker, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object createTradingOrder(TradingOrderRequestEntity tradingOrderRequestEntity, Continuation<? super Either<? extends MfErrorEntity, TradingOrderEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$createTradingOrder$2(this, tradingOrderRequestEntity, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object getTradingOrder(List<String> list, List<String> list2, List<String> list3, TradingSideEntity tradingSideEntity, Integer num, Integer num2, CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<TradingOrderEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$getTradingOrder$2(this, list, list2, list3, tradingSideEntity, num, num2, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object getTradingOrderById(String str, CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, TradingOrderEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$getTradingOrderById$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object cancelTradingOrder(String str, Continuation<? super Either<? extends MfErrorEntity, TradingOrderStatusCancelEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$cancelTradingOrder$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object getTradingCancellationRequest(String str, TradingStatus tradingStatus, String str2, Continuation<? super Either<? extends MfErrorEntity, TradingCancellation>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$getTradingCancellationRequest$2(this, str, str2, tradingStatus, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object getTradingOrderInstrument(String str, String str2, Integer num, Integer num2, SortTypeEntity<InstrumentsSortFieldEntity> sortTypeEntity, List<? extends AssetTypeEntity> list, CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<InstrumentEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$getTradingOrderInstrument$2(this, list, sortTypeEntity, str, str2, num, num2, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object getTradingOrderInstrumentDiscover(String str, String str2, Integer num, Integer num2, List<? extends AssetTypeEntity> list, CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<InstrumentEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$getTradingOrderInstrumentDiscover$2(this, list, str, str2, num, num2, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object getTradingCollections(String str, List<? extends AssetTypeEntity> list, Continuation<? super Either<? extends MfErrorEntity, ? extends List<InstrumentCollectionEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$getTradingCollections$2(this, str, list, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object getCurrentExchangeStatus(String str, Continuation<? super Either<? extends MfErrorEntity, ExchangeStatusEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$getCurrentExchangeStatus$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    @Deprecated(message = "We have to use this api for recurring orders until be will be ready", replaceWith = @ReplaceWith(expression = "calculateTradingFees()", imports = {}))
    public Object calculateMarketFees(TradingOrderRequestEntity tradingOrderRequestEntity, Continuation<? super Either<? extends MfErrorEntity, MarketFeesEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$calculateMarketFees$2(this, tradingOrderRequestEntity, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object getEstimateFees(EstimateFeesRequestEntity estimateFeesRequestEntity, Continuation<? super Either<? extends MfErrorEntity, EstimateFeesEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$getEstimateFees$2(this, estimateFeesRequestEntity, null), continuation, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.moneyfarm.domain.repository.TradingRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object calculateInstrumentTaxes(InstrumentTaxesRequestEntity instrumentTaxesRequestEntity, Continuation<? super Either<? extends MfErrorEntity, ? extends List<InstrumentTaxEntity>>> continuation) {
        TradingRepositoryImpl$calculateInstrumentTaxes$1 tradingRepositoryImpl$calculateInstrumentTaxes$1;
        int i;
        Either either;
        ArrayList emptyList;
        if (continuation instanceof TradingRepositoryImpl$calculateInstrumentTaxes$1) {
            tradingRepositoryImpl$calculateInstrumentTaxes$1 = (TradingRepositoryImpl$calculateInstrumentTaxes$1) continuation;
            if ((tradingRepositoryImpl$calculateInstrumentTaxes$1.label & Integer.MIN_VALUE) != 0) {
                tradingRepositoryImpl$calculateInstrumentTaxes$1.label -= Integer.MIN_VALUE;
                TradingRepositoryImpl$calculateInstrumentTaxes$1 tradingRepositoryImpl$calculateInstrumentTaxes$12 = tradingRepositoryImpl$calculateInstrumentTaxes$1;
                Object obj = tradingRepositoryImpl$calculateInstrumentTaxes$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = tradingRepositoryImpl$calculateInstrumentTaxes$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    TradingRepositoryImpl$calculateInstrumentTaxes$2 tradingRepositoryImpl$calculateInstrumentTaxes$2 = new TradingRepositoryImpl$calculateInstrumentTaxes$2(this, instrumentTaxesRequestEntity, null);
                    tradingRepositoryImpl$calculateInstrumentTaxes$12.L$0 = SpillingKt.nullOutSpilledVariable(instrumentTaxesRequestEntity);
                    tradingRepositoryImpl$calculateInstrumentTaxes$12.label = 1;
                    obj = BaseRepository.handleApiCall$default(this, null, tradingRepositoryImpl$calculateInstrumentTaxes$2, tradingRepositoryImpl$calculateInstrumentTaxes$12, 1, null);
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
                    List<InstrumentTax> taxes = ((InstrumentTaxesResponse) ((Either.Right) either).getValue()).getTaxes();
                    if (taxes == null) {
                        emptyList = CollectionsKt.emptyList();
                    } else {
                        List<InstrumentTax> list = taxes;
                        InstrumentTaxMapper instrumentTaxMapper = this.instrumentTaxMapper;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(instrumentTaxMapper.mapFrom((InstrumentTax) it.next()));
                        }
                        emptyList = arrayList;
                    }
                    return new Either.Right(emptyList);
                }
                if (either instanceof Either.Left) {
                    return either;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        tradingRepositoryImpl$calculateInstrumentTaxes$1 = new TradingRepositoryImpl$calculateInstrumentTaxes$1(this, continuation);
        TradingRepositoryImpl$calculateInstrumentTaxes$1 tradingRepositoryImpl$calculateInstrumentTaxes$122 = tradingRepositoryImpl$calculateInstrumentTaxes$1;
        Object obj2 = tradingRepositoryImpl$calculateInstrumentTaxes$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = tradingRepositoryImpl$calculateInstrumentTaxes$122.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object calculateInstrumentTradingRules(InstrumentTradingRulesRequestEntity instrumentTradingRulesRequestEntity, Continuation<? super Either<? extends MfErrorEntity, InstrumentTradingRulesEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$calculateInstrumentTradingRules$2(this, instrumentTradingRulesRequestEntity, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object getRecurringTradingOrders(String str, RecurringOrderStatusEntity recurringOrderStatusEntity, String str2, Integer num, Integer num2, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<TradingRecurringOrderEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$getRecurringTradingOrders$2(this, str, recurringOrderStatusEntity, str2, num, num2, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object createRecurringTradingOrder(TradingRecurringOrderRequestEntity tradingRecurringOrderRequestEntity, Continuation<? super Either<? extends MfErrorEntity, TradingRecurringOrderEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$createRecurringTradingOrder$2(this, tradingRecurringOrderRequestEntity, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object updateRecurringTradingOrder(String str, TradingAmountEntity tradingAmountEntity, Continuation<? super Either<? extends MfErrorEntity, TradingRecurringOrderEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$updateRecurringTradingOrder$2(this, str, tradingAmountEntity, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object cancelRecurringTradingOrder(String str, Continuation<? super Either<? extends MfErrorEntity, Unit>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$cancelRecurringTradingOrder$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object getRecurringTradingOrdersSummary(List<String> list, Continuation<? super Either<? extends MfErrorEntity, TradingRecurringOrdersSummaryEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$getRecurringTradingOrdersSummary$2(this, list, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object updateRecurringTradingOrderDayOfMonth(String str, int i, Continuation<? super Either<? extends MfErrorEntity, Unit>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$updateRecurringTradingOrderDayOfMonth$2(this, str, i, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object getPromoFreeFees(String str, Continuation<? super Either<? extends MfErrorEntity, PromoFreeFeesEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$getPromoFreeFees$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TradingRepository
    public Object getFxRate(Currency currency, Currency currency2, Continuation<? super Either<? extends MfErrorEntity, CurrencyExchangeRate>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TradingRepositoryImpl$getFxRate$2(this, currency, currency2, null), continuation, 1, null);
    }
}
