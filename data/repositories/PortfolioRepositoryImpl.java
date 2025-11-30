package com.moneyfarm.data.repositories;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.portfolio.BenchmarkMapper;
import com.moneyfarm.data.mappers.portfolio.BenchmarkPerformanceHistoryMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioApplicationMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioApplicationRequestMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioApplicationStatusMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioDisinvestmentRequestMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioDisinvestmentRequestStatusMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioHistoricalAnnualizedPerformanceMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioMarketValueBreakdownMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioPerformanceMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioPromotionInterestsMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioReportMapper;
import com.moneyfarm.data.mappers.product.ProductMapper;
import com.moneyfarm.data.mappers.series.SeriesMapper;
import com.moneyfarm.data.mappers.series.TimeFramedSeriesMapper;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.BenchmarkEntity;
import com.moneyfarm.domain.entities.portfolio.BenchmarkPerformanceHistoryEntity;
import com.moneyfarm.domain.entities.portfolio.Criteria;
import com.moneyfarm.domain.entities.portfolio.Currency;
import com.moneyfarm.domain.entities.portfolio.HistoricalAnnualizedPerformanceEntity;
import com.moneyfarm.domain.entities.portfolio.HoldingCurrencyStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PerformanceTypeEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioBreakdownEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioMarketValueBreakdownEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioPerformanceEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioPromotionInterestsEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioReportEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.series.PerformanceSeriesPerformanceType;
import com.moneyfarm.domain.entities.series.PerformanceSeriesType;
import com.moneyfarm.domain.entities.series.SeriesEntity;
import com.moneyfarm.domain.entities.series.TimeFramedSeriesEntity;
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.BaseRepository;
import com.moneyfarm.domain.repository.PortfolioRepository;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u009c\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 ¢\u00012\u00020\u00012\u00020\u0002:\u0002¢\u0001B\u009f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020 \u0012\u0006\u0010!\u001a\u00020\"\u0012\u0006\u0010#\u001a\u00020$\u0012\u0006\u0010%\u001a\u00020&\u0012\u0006\u0010'\u001a\u00020(¢\u0006\u0004\b)\u0010*J\"\u0010+\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0,2\u0006\u0010/\u001a\u000200H\u0096@¢\u0006\u0002\u00101J*\u00102\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002030,2\u0006\u0010/\u001a\u0002002\u0006\u00104\u001a\u000200H\u0096@¢\u0006\u0002\u00105J\"\u00106\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002030,2\u0006\u0010/\u001a\u000200H\u0096@¢\u0006\u0002\u00101J8\u00107\u001a\u0014\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u000209080,2\u0006\u0010/\u001a\u0002002\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0096@¢\u0006\u0002\u0010>J*\u0010?\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002090,2\u0006\u0010/\u001a\u0002002\u0006\u0010@\u001a\u00020AH\u0096@¢\u0006\u0002\u0010BJ*\u0010C\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002090,2\u0006\u0010/\u001a\u0002002\u0006\u0010D\u001a\u000200H\u0096@¢\u0006\u0002\u00105JD\u0010E\u001a\u0014\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u00020F080,2\u0006\u0010/\u001a\u0002002\f\u0010G\u001a\b\u0012\u0004\u0012\u00020H082\f\u0010I\u001a\b\u0012\u0004\u0012\u00020J08H\u0096@¢\u0006\u0002\u0010KJ\"\u0010L\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020M0,2\u0006\u0010/\u001a\u000200H\u0096@¢\u0006\u0002\u00101J\"\u0010N\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020M0,2\u0006\u0010/\u001a\u000200H\u0096@¢\u0006\u0002\u00101J>\u0010O\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020M0,2\u0006\u0010/\u001a\u0002002\u0006\u0010P\u001a\u00020Q2\b\u0010R\u001a\u0004\u0018\u0001002\b\u0010S\u001a\u0004\u0018\u000100H\u0096@¢\u0006\u0002\u0010TJL\u0010U\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020V0,2\u0006\u0010/\u001a\u0002002\u0006\u0010P\u001a\u00020Q2\u0006\u0010W\u001a\u00020X2\b\u0010R\u001a\u0004\u0018\u0001002\u000e\u0010Y\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u000108H\u0096@¢\u0006\u0002\u0010[J>\u0010\\\u001a\u0014\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u00020]080,2\u0006\u0010/\u001a\u0002002\u0006\u0010P\u001a\u00020H2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020^08H\u0096@¢\u0006\u0002\u0010_J6\u0010`\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020a0,2\u0006\u0010/\u001a\u0002002\b\u0010R\u001a\u0004\u0018\u0001002\b\u0010S\u001a\u0004\u0018\u000100H\u0096@¢\u0006\u0002\u0010bJ:\u0010c\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020d0,2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010e2\u000e\u0010f\u001a\n\u0012\u0004\u0012\u00020g\u0018\u000108H\u0096@¢\u0006\u0002\u0010hJ\"\u0010i\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020j0,2\u0006\u0010/\u001a\u000200H\u0096@¢\u0006\u0002\u00101J.\u0010k\u001a\u0014\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u00020l080,2\f\u0010m\u001a\b\u0012\u0004\u0012\u00020n08H\u0096@¢\u0006\u0002\u0010oJ\"\u0010p\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020l0,2\u0006\u0010q\u001a\u000200H\u0096@¢\u0006\u0002\u00101J\\\u0010r\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020l0,2\u0006\u0010s\u001a\u0002002\u0006\u0010t\u001a\u00020n2\b\u0010u\u001a\u0004\u0018\u00010v2\b\u0010w\u001a\u0004\u0018\u00010v2\b\u0010x\u001a\u0004\u0018\u0001002\b\u0010y\u001a\u0004\u0018\u00010z2\b\u0010{\u001a\u0004\u0018\u00010|H\u0096@¢\u0006\u0002\u0010}JJ\u0010~\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020l0,2\u0006\u0010q\u001a\u0002002\b\u0010t\u001a\u0004\u0018\u00010n2\b\u0010s\u001a\u0004\u0018\u0001002\b\u0010u\u001a\u0004\u0018\u00010v2\b\u0010w\u001a\u0004\u0018\u00010vH\u0096@¢\u0006\u0002\u0010\u007fJ#\u0010\u0080\u0001\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002030,2\u0006\u0010q\u001a\u000200H\u0096@¢\u0006\u0002\u00101J;\u0010\u0081\u0001\u001a\u0015\u0012\u0004\u0012\u00020-\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0082\u0001080,2\f\u0010m\u001a\b\u0012\u0004\u0012\u00020n082\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0096@¢\u0006\u0003\u0010\u0085\u0001J0\u0010\u0086\u0001\u001a\u000f\u0012\u0004\u0012\u00020-\u0012\u0005\u0012\u00030\u0087\u00010,2\u0007\u0010\u0088\u0001\u001a\u0002002\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001H\u0096@¢\u0006\u0003\u0010\u008b\u0001J?\u0010\u008c\u0001\u001a\u0015\u0012\u0004\u0012\u00020-\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008d\u0001080,2\u0006\u0010/\u001a\u0002002\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\b\u0010x\u001a\u0004\u0018\u000100H\u0096@¢\u0006\u0003\u0010\u0090\u0001J#\u0010\u0091\u0001\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002030,2\u0006\u0010/\u001a\u000200H\u0096@¢\u0006\u0002\u00101J$\u0010\u0092\u0001\u001a\u000f\u0012\u0004\u0012\u00020-\u0012\u0005\u0012\u00030\u0093\u00010,2\u0006\u0010/\u001a\u000200H\u0096@¢\u0006\u0002\u00101JV\u0010\u0094\u0001\u001a\u000f\u0012\u0004\u0012\u00020-\u0012\u0005\u0012\u0003H\u0095\u00010,\"\n\b\u0000\u0010\u0095\u0001*\u00030\u0096\u00012\b\u0010\u0097\u0001\u001a\u00030\u0098\u00012!\u0010\u0099\u0001\u001a\u001c\b\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u0003H\u0095\u00010\u009b\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0096\u00010\u009a\u0001H\u0096A¢\u0006\u0003\u0010\u009c\u0001Jx\u0010\u009d\u0001\u001a\u000f\u0012\u0004\u0012\u00020-\u0012\u0005\u0012\u0003H\u0095\u00010,\"\n\b\u0000\u0010\u0095\u0001*\u00030\u0096\u00012\u0006\u0010<\u001a\u00020=2\b\u0010\u0097\u0001\u001a\u00030\u0098\u00012\u0007\u0010\u009e\u0001\u001a\u0002002\u000f\u0010\u009f\u0001\u001a\n\u0012\u0005\u0012\u0003H\u0095\u00010 \u00012!\u0010\u0099\u0001\u001a\u001c\b\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u0003H\u0095\u00010\u009b\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0096\u00010\u009a\u0001H\u0096A¢\u0006\u0003\u0010¡\u0001R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006£\u0001"}, d2 = {"Lcom/moneyfarm/data/repositories/PortfolioRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "Lcom/moneyfarm/domain/repository/PortfolioRepository;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "mfClientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "portfolioMapper", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioMapper;", "portfolioPerformanceMapper", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioPerformanceMapper;", "portfolioApplicationMapper", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioApplicationMapper;", "portfolioApplicationStatusMapper", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioApplicationStatusMapper;", "seriesMapper", "Lcom/moneyfarm/data/mappers/series/SeriesMapper;", "timeFramedSeriesMapper", "Lcom/moneyfarm/data/mappers/series/TimeFramedSeriesMapper;", "historicalAnnualizedPerformanceMapper", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioHistoricalAnnualizedPerformanceMapper;", "marketValueBreakdownMapper", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioMarketValueBreakdownMapper;", "disinvestmentRequestMapper", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioDisinvestmentRequestMapper;", "disinvestmentRequestStatusMapper", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioDisinvestmentRequestStatusMapper;", "productMapper", "Lcom/moneyfarm/data/mappers/product/ProductMapper;", "benchmarkMapper", "Lcom/moneyfarm/data/mappers/portfolio/BenchmarkMapper;", "benchmarkPerformanceHistoryMapper", "Lcom/moneyfarm/data/mappers/portfolio/BenchmarkPerformanceHistoryMapper;", "portfolioPromotionInterestsMapper", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioPromotionInterestsMapper;", "portfolioApplicationRequestMapper", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioApplicationRequestMapper;", "portfolioReportMapper", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioReportMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;Lcom/moneyfarm/data/http/MfClientManagerDelegate;Lcom/moneyfarm/data/mappers/portfolio/PortfolioMapper;Lcom/moneyfarm/data/mappers/portfolio/PortfolioPerformanceMapper;Lcom/moneyfarm/data/mappers/portfolio/PortfolioApplicationMapper;Lcom/moneyfarm/data/mappers/portfolio/PortfolioApplicationStatusMapper;Lcom/moneyfarm/data/mappers/series/SeriesMapper;Lcom/moneyfarm/data/mappers/series/TimeFramedSeriesMapper;Lcom/moneyfarm/data/mappers/portfolio/PortfolioHistoricalAnnualizedPerformanceMapper;Lcom/moneyfarm/data/mappers/portfolio/PortfolioMarketValueBreakdownMapper;Lcom/moneyfarm/data/mappers/portfolio/PortfolioDisinvestmentRequestMapper;Lcom/moneyfarm/data/mappers/portfolio/PortfolioDisinvestmentRequestStatusMapper;Lcom/moneyfarm/data/mappers/product/ProductMapper;Lcom/moneyfarm/data/mappers/portfolio/BenchmarkMapper;Lcom/moneyfarm/data/mappers/portfolio/BenchmarkPerformanceHistoryMapper;Lcom/moneyfarm/data/mappers/portfolio/PortfolioPromotionInterestsMapper;Lcom/moneyfarm/data/mappers/portfolio/PortfolioApplicationRequestMapper;Lcom/moneyfarm/data/mappers/portfolio/PortfolioReportMapper;)V", "getPortfolioDetail", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "portfolioId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renamePortfolio", "Lcom/moneyfarm/domain/entities/Success;", "newName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closePortfolio", "getDisinvestmentRequests", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;", "status", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Status;", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Status;Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createDisinvestmentRequests", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "(Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelDisinvestmentRequest", "disinvestmentId", "getPortfolioPerformances", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity;", "performanceTypes", "Lcom/moneyfarm/domain/entities/portfolio/PerformanceTypeEntity;", "periods", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalMarketValueSeries", "Lcom/moneyfarm/domain/entities/series/SeriesEntity;", "getPortfolioHistoricalNetContributionSeries", "getPortfolioHistoricalPerformanceSeries", "type", "Lcom/moneyfarm/domain/entities/series/PerformanceSeriesType;", "from", TypedValues.TransitionType.S_TO, "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/series/PerformanceSeriesType;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalPerformanceTimeFramedSeries", "Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity;", "performanceType", "Lcom/moneyfarm/domain/entities/series/PerformanceSeriesPerformanceType;", "exclusions", "Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity$Exclusion;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/series/PerformanceSeriesType;Lcom/moneyfarm/domain/entities/series/PerformanceSeriesPerformanceType;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalAnnualizedPerformances", "Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity;", "Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity$Period;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PerformanceTypeEntity;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioMarketValueBreakdown", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioMarketValueBreakdownEntity;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioBreakdown", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioBreakdownEntity;", "", "criteria", "Lcom/moneyfarm/domain/entities/portfolio/Criteria;", "(Ljava/util/Collection;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioPromotionInterests", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPromotionInterestsEntity;", "getActivePortfolioApplications", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", ECommerceParamNames.PRODUCTS, "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioApplication", "applicationId", "postPortfolioApplications", "portfolioName", "product", ProductIntroRoute.ProductIntroName.IS_TRANSFER, "", ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER, "instrumentId", "initialOrderType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$OrderType;", "initialTargetType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$TargetType;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/ProductEntity;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$OrderType;Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$TargetType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "patchPortfolioApplications", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/ProductEntity;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closePortfolioApplications", "getBenchmarks", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkEntity;", "currency", "Lcom/moneyfarm/domain/entities/portfolio/Currency;", "(Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolio/Currency;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBenchmarkHistoricalPerformance", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity;", "code", "timeFrameSize", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity$TimeFrameSize;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity$TimeFrameSize;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHoldings", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;", "strategy", "Lcom/moneyfarm/domain/entities/portfolio/HoldingCurrencyStrategyEntity;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/HoldingCurrencyStrategyEntity;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPortfolioReport", "getPortfolioReport", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioReportEntity;", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cacheKey", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioRepositoryImpl implements BaseRepository, PortfolioRepository {
    public static final String PORTFOLIO_NAME = "name";
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final BenchmarkMapper benchmarkMapper;
    private final BenchmarkPerformanceHistoryMapper benchmarkPerformanceHistoryMapper;
    private final PortfolioDisinvestmentRequestMapper disinvestmentRequestMapper;
    private final PortfolioDisinvestmentRequestStatusMapper disinvestmentRequestStatusMapper;
    private final PortfolioHistoricalAnnualizedPerformanceMapper historicalAnnualizedPerformanceMapper;
    private final PortfolioMarketValueBreakdownMapper marketValueBreakdownMapper;
    private final MfClientManagerDelegate mfClientManager;
    private final PortfolioApplicationMapper portfolioApplicationMapper;
    private final PortfolioApplicationRequestMapper portfolioApplicationRequestMapper;
    private final PortfolioApplicationStatusMapper portfolioApplicationStatusMapper;
    private final PortfolioMapper portfolioMapper;
    private final PortfolioPerformanceMapper portfolioPerformanceMapper;
    private final PortfolioPromotionInterestsMapper portfolioPromotionInterestsMapper;
    private final PortfolioReportMapper portfolioReportMapper;
    private final ProductMapper productMapper;
    private final SeriesMapper seriesMapper;
    private final TimeFramedSeriesMapper timeFramedSeriesMapper;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final PortfolioApplicationEntity.Status[] ActivePortfolioApplicationStatues = {PortfolioApplicationEntity.Status.Draft, PortfolioApplicationEntity.Status.Confirmed};

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public PortfolioRepositoryImpl(ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker, MfClientManagerDelegate mfClientManager, PortfolioMapper portfolioMapper, PortfolioPerformanceMapper portfolioPerformanceMapper, PortfolioApplicationMapper portfolioApplicationMapper, PortfolioApplicationStatusMapper portfolioApplicationStatusMapper, SeriesMapper seriesMapper, TimeFramedSeriesMapper timeFramedSeriesMapper, PortfolioHistoricalAnnualizedPerformanceMapper historicalAnnualizedPerformanceMapper, PortfolioMarketValueBreakdownMapper marketValueBreakdownMapper, PortfolioDisinvestmentRequestMapper disinvestmentRequestMapper, PortfolioDisinvestmentRequestStatusMapper disinvestmentRequestStatusMapper, ProductMapper productMapper, BenchmarkMapper benchmarkMapper, BenchmarkPerformanceHistoryMapper benchmarkPerformanceHistoryMapper, PortfolioPromotionInterestsMapper portfolioPromotionInterestsMapper, PortfolioApplicationRequestMapper portfolioApplicationRequestMapper, PortfolioReportMapper portfolioReportMapper) {
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        Intrinsics.checkNotNullParameter(mfClientManager, "mfClientManager");
        Intrinsics.checkNotNullParameter(portfolioMapper, "portfolioMapper");
        Intrinsics.checkNotNullParameter(portfolioPerformanceMapper, "portfolioPerformanceMapper");
        Intrinsics.checkNotNullParameter(portfolioApplicationMapper, "portfolioApplicationMapper");
        Intrinsics.checkNotNullParameter(portfolioApplicationStatusMapper, "portfolioApplicationStatusMapper");
        Intrinsics.checkNotNullParameter(seriesMapper, "seriesMapper");
        Intrinsics.checkNotNullParameter(timeFramedSeriesMapper, "timeFramedSeriesMapper");
        Intrinsics.checkNotNullParameter(historicalAnnualizedPerformanceMapper, "historicalAnnualizedPerformanceMapper");
        Intrinsics.checkNotNullParameter(marketValueBreakdownMapper, "marketValueBreakdownMapper");
        Intrinsics.checkNotNullParameter(disinvestmentRequestMapper, "disinvestmentRequestMapper");
        Intrinsics.checkNotNullParameter(disinvestmentRequestStatusMapper, "disinvestmentRequestStatusMapper");
        Intrinsics.checkNotNullParameter(productMapper, "productMapper");
        Intrinsics.checkNotNullParameter(benchmarkMapper, "benchmarkMapper");
        Intrinsics.checkNotNullParameter(benchmarkPerformanceHistoryMapper, "benchmarkPerformanceHistoryMapper");
        Intrinsics.checkNotNullParameter(portfolioPromotionInterestsMapper, "portfolioPromotionInterestsMapper");
        Intrinsics.checkNotNullParameter(portfolioApplicationRequestMapper, "portfolioApplicationRequestMapper");
        Intrinsics.checkNotNullParameter(portfolioReportMapper, "portfolioReportMapper");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.mfClientManager = mfClientManager;
        this.portfolioMapper = portfolioMapper;
        this.portfolioPerformanceMapper = portfolioPerformanceMapper;
        this.portfolioApplicationMapper = portfolioApplicationMapper;
        this.portfolioApplicationStatusMapper = portfolioApplicationStatusMapper;
        this.seriesMapper = seriesMapper;
        this.timeFramedSeriesMapper = timeFramedSeriesMapper;
        this.historicalAnnualizedPerformanceMapper = historicalAnnualizedPerformanceMapper;
        this.marketValueBreakdownMapper = marketValueBreakdownMapper;
        this.disinvestmentRequestMapper = disinvestmentRequestMapper;
        this.disinvestmentRequestStatusMapper = disinvestmentRequestStatusMapper;
        this.productMapper = productMapper;
        this.benchmarkMapper = benchmarkMapper;
        this.benchmarkPerformanceHistoryMapper = benchmarkPerformanceHistoryMapper;
        this.portfolioPromotionInterestsMapper = portfolioPromotionInterestsMapper;
        this.portfolioApplicationRequestMapper = portfolioApplicationRequestMapper;
        this.portfolioReportMapper = portfolioReportMapper;
    }

    /* compiled from: PortfolioRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/repositories/PortfolioRepositoryImpl$Companion;", "", "<init>", "()V", "PORTFOLIO_NAME", "", "getPORTFOLIO_NAME$annotations", "ActivePortfolioApplicationStatues", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$Status;", "[Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$Status;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getPORTFOLIO_NAME$annotations() {
        }

        private Companion() {
        }
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getPortfolioDetail(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends PortfolioDefinition>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$getPortfolioDetail$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object renamePortfolio(String str, String str2, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$renamePortfolio$2(this, str, str2, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object closePortfolio(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$closePortfolio$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getDisinvestmentRequests(String str, PortfolioDisinvestmentRequestEntity.Status status, CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PortfolioDisinvestmentRequestEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$getDisinvestmentRequests$2(this, str, status, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object createDisinvestmentRequests(String str, double d, Continuation<? super Either<? extends MfErrorEntity, ? extends PortfolioDisinvestmentRequestEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$createDisinvestmentRequests$2(this, str, d, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object cancelDisinvestmentRequest(String str, String str2, Continuation<? super Either<? extends MfErrorEntity, ? extends PortfolioDisinvestmentRequestEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$cancelDisinvestmentRequest$2(this, str, str2, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getPortfolioPerformances(String str, List<? extends PerformanceTypeEntity> list, List<? extends PortfolioPerformanceEntity.Period> list2, Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioPerformanceEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$getPortfolioPerformances$2(this, str, list, list2, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getPortfolioHistoricalMarketValueSeries(String str, Continuation<? super Either<? extends MfErrorEntity, SeriesEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$getPortfolioHistoricalMarketValueSeries$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getPortfolioHistoricalNetContributionSeries(String str, Continuation<? super Either<? extends MfErrorEntity, SeriesEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$getPortfolioHistoricalNetContributionSeries$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getPortfolioHistoricalPerformanceSeries(String str, PerformanceSeriesType performanceSeriesType, String str2, String str3, Continuation<? super Either<? extends MfErrorEntity, SeriesEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$getPortfolioHistoricalPerformanceSeries$2(this, str, performanceSeriesType, str2, str3, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getPortfolioHistoricalPerformanceTimeFramedSeries(String str, PerformanceSeriesType performanceSeriesType, PerformanceSeriesPerformanceType performanceSeriesPerformanceType, String str2, List<? extends TimeFramedSeriesEntity.Exclusion> list, Continuation<? super Either<? extends MfErrorEntity, TimeFramedSeriesEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$2(this, str, performanceSeriesType, performanceSeriesPerformanceType, str2, list, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getPortfolioHistoricalAnnualizedPerformances(String str, PerformanceTypeEntity performanceTypeEntity, List<? extends HistoricalAnnualizedPerformanceEntity.Period> list, Continuation<? super Either<? extends MfErrorEntity, ? extends List<HistoricalAnnualizedPerformanceEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$getPortfolioHistoricalAnnualizedPerformances$2(this, str, performanceTypeEntity, list, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getPortfolioMarketValueBreakdown(String str, String str2, String str3, Continuation<? super Either<? extends MfErrorEntity, PortfolioMarketValueBreakdownEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$getPortfolioMarketValueBreakdown$2(this, str, str2, str3, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getPortfolioBreakdown(Collection<String> collection, List<? extends Criteria> list, Continuation<? super Either<? extends MfErrorEntity, PortfolioBreakdownEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$getPortfolioBreakdown$2(this, collection, list, null), continuation, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getPortfolioPromotionInterests(String str, Continuation<? super Either<? extends MfErrorEntity, PortfolioPromotionInterestsEntity>> continuation) {
        PortfolioRepositoryImpl$getPortfolioPromotionInterests$1 portfolioRepositoryImpl$getPortfolioPromotionInterests$1;
        int i;
        if (continuation instanceof PortfolioRepositoryImpl$getPortfolioPromotionInterests$1) {
            portfolioRepositoryImpl$getPortfolioPromotionInterests$1 = (PortfolioRepositoryImpl$getPortfolioPromotionInterests$1) continuation;
            if ((portfolioRepositoryImpl$getPortfolioPromotionInterests$1.label & Integer.MIN_VALUE) != 0) {
                portfolioRepositoryImpl$getPortfolioPromotionInterests$1.label -= Integer.MIN_VALUE;
                PortfolioRepositoryImpl$getPortfolioPromotionInterests$1 portfolioRepositoryImpl$getPortfolioPromotionInterests$12 = portfolioRepositoryImpl$getPortfolioPromotionInterests$1;
                Object obj = portfolioRepositoryImpl$getPortfolioPromotionInterests$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = portfolioRepositoryImpl$getPortfolioPromotionInterests$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PortfolioRepositoryImpl$getPortfolioPromotionInterests$2 portfolioRepositoryImpl$getPortfolioPromotionInterests$2 = new PortfolioRepositoryImpl$getPortfolioPromotionInterests$2(this, str, null);
                    portfolioRepositoryImpl$getPortfolioPromotionInterests$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    portfolioRepositoryImpl$getPortfolioPromotionInterests$12.label = 1;
                    obj = BaseRepository.handleApiCall$default(this, null, portfolioRepositoryImpl$getPortfolioPromotionInterests$2, portfolioRepositoryImpl$getPortfolioPromotionInterests$12, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Either either = (Either) obj;
                return !(either.leftOrNull() instanceof MfErrorEntity.NotFound) ? new Either.Right(new PortfolioPromotionInterestsEntity(CollectionsKt.emptyList())) : either;
            }
        }
        portfolioRepositoryImpl$getPortfolioPromotionInterests$1 = new PortfolioRepositoryImpl$getPortfolioPromotionInterests$1(this, continuation);
        PortfolioRepositoryImpl$getPortfolioPromotionInterests$1 portfolioRepositoryImpl$getPortfolioPromotionInterests$122 = portfolioRepositoryImpl$getPortfolioPromotionInterests$1;
        Object obj2 = portfolioRepositoryImpl$getPortfolioPromotionInterests$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = portfolioRepositoryImpl$getPortfolioPromotionInterests$122.label;
        if (i != 0) {
        }
        Either either2 = (Either) obj2;
        if (!(either2.leftOrNull() instanceof MfErrorEntity.NotFound)) {
        }
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getActivePortfolioApplications(List<? extends ProductEntity> list, Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioApplicationEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$getActivePortfolioApplications$2(this, list, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getPortfolioApplication(String str, Continuation<? super Either<? extends MfErrorEntity, PortfolioApplicationEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$getPortfolioApplication$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object postPortfolioApplications(String str, ProductEntity productEntity, Boolean bool, Boolean bool2, String str2, PortfolioApplicationEntity.OrderType orderType, PortfolioApplicationEntity.TargetType targetType, Continuation<? super Either<? extends MfErrorEntity, PortfolioApplicationEntity>> continuation) {
        Product mapTo = this.productMapper.mapTo(productEntity);
        return mapTo == null ? new Either.Left(MfErrorEntity.EmptyError.INSTANCE) : BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$postPortfolioApplications$2(this, mapTo, str, bool, bool2, str2, targetType, orderType, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object patchPortfolioApplications(String str, ProductEntity productEntity, String str2, Boolean bool, Boolean bool2, Continuation<? super Either<? extends MfErrorEntity, PortfolioApplicationEntity>> continuation) {
        Product product;
        if (productEntity != null) {
            product = this.productMapper.mapTo(productEntity);
            if (product == null) {
                return new Either.Left(MfErrorEntity.EmptyError.INSTANCE);
            }
        } else {
            product = null;
        }
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$patchPortfolioApplications$2(this, str, product, str2, bool, bool2, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object closePortfolioApplications(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$closePortfolioApplications$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getBenchmarks(List<? extends ProductEntity> list, Currency currency, Continuation<? super Either<? extends MfErrorEntity, ? extends List<BenchmarkEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$getBenchmarks$2(this, list, currency, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getBenchmarkHistoricalPerformance(String str, BenchmarkPerformanceHistoryEntity.TimeFrameSize timeFrameSize, Continuation<? super Either<? extends MfErrorEntity, BenchmarkPerformanceHistoryEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$getBenchmarkHistoricalPerformance$2(this, str, timeFrameSize, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getPortfolioHoldings(String str, HoldingCurrencyStrategyEntity holdingCurrencyStrategyEntity, String str2, Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioDefinition.Holding>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$getPortfolioHoldings$2(holdingCurrencyStrategyEntity, this, str, str2, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object createPortfolioReport(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$createPortfolioReport$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getPortfolioReport(String str, Continuation<? super Either<? extends MfErrorEntity, PortfolioReportEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRepositoryImpl$getPortfolioReport$2(this, str, null), continuation, 1, null);
    }
}
