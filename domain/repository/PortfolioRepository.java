package com.moneyfarm.domain.repository;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.cache.CachePolicy;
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
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* compiled from: PortfolioRepository.kt */
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ*\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\fJ\"\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ:\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015J*\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H¦@¢\u0006\u0002\u0010\u0019J*\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\fJD\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u000f0\u00032\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u000fH¦@¢\u0006\u0002\u0010\"J\"\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020$0\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\"\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020$0\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ>\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020$0\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u00072\b\u0010*\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010+JL\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020-0\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010'\u001a\u00020(2\u0006\u0010.\u001a\u00020/2\b\u0010)\u001a\u0004\u0018\u00010\u00072\u000e\u00100\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\u000fH¦@¢\u0006\u0002\u00102J>\u00103\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u000f0\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u0002050\u000fH¦@¢\u0006\u0002\u00106J6\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002080\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010\u00072\b\u0010*\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u00109J:\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020;0\u00032\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010<2\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010\u000fH¦@¢\u0006\u0002\u0010?J\"\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020A0\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ0\u0010B\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0\u000f0\u00032\u000e\b\u0002\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\u000fH¦@¢\u0006\u0002\u0010FJ\"\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020C0\u00032\u0006\u0010H\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJb\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020C0\u00032\u0006\u0010J\u001a\u00020\u00072\u0006\u0010K\u001a\u00020E2\b\u0010L\u001a\u0004\u0018\u00010M2\b\u0010N\u001a\u0004\u0018\u00010M2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010P\u001a\u0004\u0018\u00010Q2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010SH¦@¢\u0006\u0002\u0010TJJ\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020C0\u00032\u0006\u0010H\u001a\u00020\u00072\b\u0010K\u001a\u0004\u0018\u00010E2\b\u0010J\u001a\u0004\u0018\u00010\u00072\b\u0010L\u001a\u0004\u0018\u00010M2\b\u0010N\u001a\u0004\u0018\u00010MH¦@¢\u0006\u0002\u0010VJ\"\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00032\u0006\u0010H\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ6\u0010X\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020Y0\u000f0\u00032\f\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\u000f2\u0006\u0010Z\u001a\u00020[H¦@¢\u0006\u0002\u0010\\J*\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020^0\u00032\u0006\u0010_\u001a\u00020\u00072\u0006\u0010`\u001a\u00020aH¦@¢\u0006\u0002\u0010bJ<\u0010c\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020d0\u000f0\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010e\u001a\u00020f2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010gJ\"\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\"\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020j0\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006kÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/PortfolioRepository;", "", "getPortfolioDetail", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "portfolioId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renamePortfolio", "Lcom/moneyfarm/domain/entities/Success;", "newName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closePortfolio", "getDisinvestmentRequests", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;", "status", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Status;", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Status;Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createDisinvestmentRequests", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "(Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelDisinvestmentRequest", "disinvestmentId", "getPortfolioPerformances", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity;", "performanceTypes", "Lcom/moneyfarm/domain/entities/portfolio/PerformanceTypeEntity;", "periods", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalMarketValueSeries", "Lcom/moneyfarm/domain/entities/series/SeriesEntity;", "getPortfolioHistoricalNetContributionSeries", "getPortfolioHistoricalPerformanceSeries", "type", "Lcom/moneyfarm/domain/entities/series/PerformanceSeriesType;", "from", TypedValues.TransitionType.S_TO, "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/series/PerformanceSeriesType;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalPerformanceTimeFramedSeries", "Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity;", "performanceType", "Lcom/moneyfarm/domain/entities/series/PerformanceSeriesPerformanceType;", "exclusions", "Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity$Exclusion;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/series/PerformanceSeriesType;Lcom/moneyfarm/domain/entities/series/PerformanceSeriesPerformanceType;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalAnnualizedPerformances", "Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity;", "Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity$Period;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PerformanceTypeEntity;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioMarketValueBreakdown", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioMarketValueBreakdownEntity;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioBreakdown", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioBreakdownEntity;", "", "criteria", "Lcom/moneyfarm/domain/entities/portfolio/Criteria;", "(Ljava/util/Collection;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioPromotionInterests", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPromotionInterestsEntity;", "getActivePortfolioApplications", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", ECommerceParamNames.PRODUCTS, "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioApplication", "applicationId", "postPortfolioApplications", "portfolioName", "product", ProductIntroRoute.ProductIntroName.IS_TRANSFER, "", ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER, "instrumentId", "initialOrderType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$OrderType;", "initialTargetType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$TargetType;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/ProductEntity;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$OrderType;Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$TargetType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "patchPortfolioApplications", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/ProductEntity;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closePortfolioApplications", "getBenchmarks", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkEntity;", "currency", "Lcom/moneyfarm/domain/entities/portfolio/Currency;", "(Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolio/Currency;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBenchmarkHistoricalPerformance", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity;", "code", "timeFrameSize", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity$TimeFrameSize;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity$TimeFrameSize;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHoldings", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;", "strategy", "Lcom/moneyfarm/domain/entities/portfolio/HoldingCurrencyStrategyEntity;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/HoldingCurrencyStrategyEntity;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPortfolioReport", "getPortfolioReport", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioReportEntity;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface PortfolioRepository {
    Object cancelDisinvestmentRequest(String str, String str2, Continuation<? super Either<? extends MfErrorEntity, ? extends PortfolioDisinvestmentRequestEntity>> continuation);

    Object closePortfolio(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation);

    Object closePortfolioApplications(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation);

    Object createDisinvestmentRequests(String str, double d, Continuation<? super Either<? extends MfErrorEntity, ? extends PortfolioDisinvestmentRequestEntity>> continuation);

    Object createPortfolioReport(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation);

    Object getActivePortfolioApplications(List<? extends ProductEntity> list, Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioApplicationEntity>>> continuation);

    Object getBenchmarkHistoricalPerformance(String str, BenchmarkPerformanceHistoryEntity.TimeFrameSize timeFrameSize, Continuation<? super Either<? extends MfErrorEntity, BenchmarkPerformanceHistoryEntity>> continuation);

    Object getBenchmarks(List<? extends ProductEntity> list, Currency currency, Continuation<? super Either<? extends MfErrorEntity, ? extends List<BenchmarkEntity>>> continuation);

    Object getDisinvestmentRequests(String str, PortfolioDisinvestmentRequestEntity.Status status, CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PortfolioDisinvestmentRequestEntity>>> continuation);

    Object getPortfolioApplication(String str, Continuation<? super Either<? extends MfErrorEntity, PortfolioApplicationEntity>> continuation);

    Object getPortfolioBreakdown(Collection<String> collection, List<? extends Criteria> list, Continuation<? super Either<? extends MfErrorEntity, PortfolioBreakdownEntity>> continuation);

    Object getPortfolioDetail(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends PortfolioDefinition>> continuation);

    Object getPortfolioHistoricalAnnualizedPerformances(String str, PerformanceTypeEntity performanceTypeEntity, List<? extends HistoricalAnnualizedPerformanceEntity.Period> list, Continuation<? super Either<? extends MfErrorEntity, ? extends List<HistoricalAnnualizedPerformanceEntity>>> continuation);

    Object getPortfolioHistoricalMarketValueSeries(String str, Continuation<? super Either<? extends MfErrorEntity, SeriesEntity>> continuation);

    Object getPortfolioHistoricalNetContributionSeries(String str, Continuation<? super Either<? extends MfErrorEntity, SeriesEntity>> continuation);

    Object getPortfolioHistoricalPerformanceSeries(String str, PerformanceSeriesType performanceSeriesType, String str2, String str3, Continuation<? super Either<? extends MfErrorEntity, SeriesEntity>> continuation);

    Object getPortfolioHistoricalPerformanceTimeFramedSeries(String str, PerformanceSeriesType performanceSeriesType, PerformanceSeriesPerformanceType performanceSeriesPerformanceType, String str2, List<? extends TimeFramedSeriesEntity.Exclusion> list, Continuation<? super Either<? extends MfErrorEntity, TimeFramedSeriesEntity>> continuation);

    Object getPortfolioHoldings(String str, HoldingCurrencyStrategyEntity holdingCurrencyStrategyEntity, String str2, Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioDefinition.Holding>>> continuation);

    Object getPortfolioMarketValueBreakdown(String str, String str2, String str3, Continuation<? super Either<? extends MfErrorEntity, PortfolioMarketValueBreakdownEntity>> continuation);

    Object getPortfolioPerformances(String str, List<? extends PerformanceTypeEntity> list, List<? extends PortfolioPerformanceEntity.Period> list2, Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioPerformanceEntity>>> continuation);

    Object getPortfolioPromotionInterests(String str, Continuation<? super Either<? extends MfErrorEntity, PortfolioPromotionInterestsEntity>> continuation);

    Object getPortfolioReport(String str, Continuation<? super Either<? extends MfErrorEntity, PortfolioReportEntity>> continuation);

    Object patchPortfolioApplications(String str, ProductEntity productEntity, String str2, Boolean bool, Boolean bool2, Continuation<? super Either<? extends MfErrorEntity, PortfolioApplicationEntity>> continuation);

    Object postPortfolioApplications(String str, ProductEntity productEntity, Boolean bool, Boolean bool2, String str2, PortfolioApplicationEntity.OrderType orderType, PortfolioApplicationEntity.TargetType targetType, Continuation<? super Either<? extends MfErrorEntity, PortfolioApplicationEntity>> continuation);

    Object renamePortfolio(String str, String str2, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation);

    /* compiled from: PortfolioRepository.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getDisinvestmentRequests$default(PortfolioRepository portfolioRepository, String str, PortfolioDisinvestmentRequestEntity.Status status, CachePolicy cachePolicy, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDisinvestmentRequests");
        }
        if ((i & 4) != 0) {
            cachePolicy = CachePolicy.Never.INSTANCE;
        }
        return portfolioRepository.getDisinvestmentRequests(str, status, cachePolicy, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getActivePortfolioApplications$default(PortfolioRepository portfolioRepository, List list, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getActivePortfolioApplications");
        }
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        return portfolioRepository.getActivePortfolioApplications(list, continuation);
    }

    static /* synthetic */ Object postPortfolioApplications$default(PortfolioRepository portfolioRepository, String str, ProductEntity productEntity, Boolean bool, Boolean bool2, String str2, PortfolioApplicationEntity.OrderType orderType, PortfolioApplicationEntity.TargetType targetType, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postPortfolioApplications");
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            orderType = null;
        }
        if ((i & 64) != 0) {
            targetType = null;
        }
        return portfolioRepository.postPortfolioApplications(str, productEntity, bool, bool2, str2, orderType, targetType, continuation);
    }

    static /* synthetic */ Object getPortfolioHoldings$default(PortfolioRepository portfolioRepository, String str, HoldingCurrencyStrategyEntity holdingCurrencyStrategyEntity, String str2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPortfolioHoldings");
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return portfolioRepository.getPortfolioHoldings(str, holdingCurrencyStrategyEntity, str2, continuation);
    }
}
