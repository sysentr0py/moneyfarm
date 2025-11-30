package com.moneyfarm.domain.datasource;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.BenchmarkEntity;
import com.moneyfarm.domain.entities.portfolio.BenchmarkPerformanceHistoryEntity;
import com.moneyfarm.domain.entities.portfolio.Currency;
import com.moneyfarm.domain.entities.portfolio.HistoricalAnnualizedPerformanceEntity;
import com.moneyfarm.domain.entities.portfolio.PerformanceTypeEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioMarketValueBreakdownEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioPerformanceEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioPromotionInterestsEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.products.ProductsEntity;
import com.moneyfarm.domain.entities.series.PerformanceSeriesPerformanceType;
import com.moneyfarm.domain.entities.series.PerformanceSeriesType;
import com.moneyfarm.domain.entities.series.SeriesEntity;
import com.moneyfarm.domain.entities.series.TimeFramedSeriesEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.AccountRepository;
import com.moneyfarm.domain.repository.PortfolioRepository;
import com.moneyfarm.domain.repository.UserRepository;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: UserDataSource.kt */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0005H&J \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\nH¦@¢\u0006\u0002\u0010\u000eJ,\u0010\u000f\u001a \u0012\u0004\u0012\u00020\u000b\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\n0\f0\nH¦@¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H¦@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0005H&J\b\u0010\u0016\u001a\u00020\u0005H&J\b\u0010\u0017\u001a\u00020\u0005H&J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0014H&J4\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\f2\u0006\u0010\u001a\u001a\u00020\u00142\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\fH&J\u0012\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001a\u001a\u00020\u0014H&J\u0012\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001a\u001a\u00020\u0014H&J$\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0014H&J<\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&2\u0006\u0010*\u001a\u00020+2\b\u0010'\u001a\u0004\u0018\u00010\u00142\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010\fH&J,\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\f2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002000\fH&J&\u00101\u001a\u0004\u0018\u0001022\u0006\u0010\u001a\u001a\u00020\u00142\b\u0010'\u001a\u0004\u0018\u00010\u00142\b\u00103\u001a\u0004\u0018\u00010\u0014H&J\u0012\u00104\u001a\u0004\u0018\u0001052\u0006\u0010\u001a\u001a\u00020\u0014H&J\u001e\u00106\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\f2\f\u00108\u001a\b\u0012\u0004\u0012\u0002090\fH&J&\u0010:\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010\f2\f\u00108\u001a\b\u0012\u0004\u0012\u0002090\f2\u0006\u0010<\u001a\u00020=H&J\u001a\u0010>\u001a\u0004\u0018\u00010?2\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020BH&J<\u0010C\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\f0\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010D\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140E\"\u00020\u0014H¦@¢\u0006\u0002\u0010FJ<\u0010C\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\f0\n2\u0006\u0010G\u001a\u00020H2\u0012\u0010I\u001a\n\u0012\u0006\b\u0001\u0012\u00020H0E\"\u00020HH¦@¢\u0006\u0002\u0010JJ \u0010C\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\f0\nH¦@¢\u0006\u0002\u0010\u000eJ\u0010\u0010K\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0014H&J\b\u0010L\u001a\u00020\u0005H&J\u0018\u0010M\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010N\u001a\u00020\u0014H&J\b\u0010O\u001a\u00020\u0005H&J\u0010\u0010P\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0014H&J\b\u0010P\u001a\u00020\u0005H&J\u0010\u0010Q\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0014H&J\b\u0010Q\u001a\u00020\u0005H&J\u0010\u0010R\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0014H&J\b\u0010R\u001a\u00020\u0005H&J\u0010\u0010S\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0014H&J\b\u0010S\u001a\u00020\u0005H&J\u0010\u0010T\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0014H&J\b\u0010T\u001a\u00020\u0005H&J\b\u0010U\u001a\u00020\u0005H&J\b\u0010V\u001a\u00020\u0005H&J\b\u0010W\u001a\u00020\u0005H&J(\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020Y0\n2\f\u0010Z\u001a\b\u0012\u0004\u0012\u0002090\fH¦@¢\u0006\u0002\u0010[J\b\u0010\\\u001a\u00020\u0005H&¨\u0006]À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/datasource/UserDataSource;", "Lcom/moneyfarm/domain/repository/UserRepository;", "Lcom/moneyfarm/domain/repository/AccountRepository;", "Lcom/moneyfarm/domain/repository/PortfolioRepository;", "clearAll", "", "cachedUser", "Lcom/moneyfarm/domain/entities/user/UserEntity;", "clearUser", "getAccounts", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAccountsNotBlocking", "cachedAccounts", "", "clearAccount", "accountId", "", "clearAccounts", "clearHistoricalMarketValueSeries", "clearHistoricalNetContributionSeries", "cachedPortfolioDetail", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "portfolioId", "cachedPortfolioPerformances", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity;", "performanceTypes", "Lcom/moneyfarm/domain/entities/portfolio/PerformanceTypeEntity;", "periods", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period;", "cachedPortfolioHistoricalMarketValueSeries", "Lcom/moneyfarm/domain/entities/series/SeriesEntity;", "cachedPortfolioHistoricalNetContributionSeries", "cachedPortfolioHistoricalPerformanceSeries", "type", "Lcom/moneyfarm/domain/entities/series/PerformanceSeriesType;", "from", "cachedPortfolioHistoricalPerformanceTimeFramedSeries", "Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity;", "performanceType", "Lcom/moneyfarm/domain/entities/series/PerformanceSeriesPerformanceType;", "exclusions", "Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity$Exclusion;", "cachedHistoricalAnnualizedPerformances", "Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity;", "Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity$Period;", "cachedPortfolioMarketValueBreakdown", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioMarketValueBreakdownEntity;", TypedValues.TransitionType.S_TO, "cachedPortfolioPromotionInterests", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPromotionInterestsEntity;", "cachedPortfolioApplications", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", ECommerceParamNames.PRODUCTS, "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "cachedBenchmarks", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkEntity;", "currency", "Lcom/moneyfarm/domain/entities/portfolio/Currency;", "cachedBenchmarkHistoricalPerformance", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity;", "code", "timeFrameSize", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity$TimeFrameSize;", "getPortfolios", "accountIds", "", "(Ljava/lang/String;[Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "investmentType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "investmentTypes", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;[Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearPortfolio", "clearPortfolios", "clearDisinvestmentRequest", "disinvestmentId", "clearDisinvestmentRequests", "clearPortfolioPerformances", "clearHistoricalSeries", "clearHistoricalAnnualizedPerformances", "clearPortfolioMarketValueBreakdown", "clearPortfolioPromotionInterests", "clearPortfolioApplications", "clearBenchmarks", "clearBenchmarkHistoricalPerformances", "getAvailableProducts", "Lcom/moneyfarm/domain/entities/products/ProductsEntity;", "portfolioApplicationsEnabledProducts", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearProducts", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface UserDataSource extends UserRepository, AccountRepository, PortfolioRepository {
    Object cachedAccounts(Continuation<? super Collection<AccountEntity>> continuation);

    BenchmarkPerformanceHistoryEntity cachedBenchmarkHistoricalPerformance(String code, BenchmarkPerformanceHistoryEntity.TimeFrameSize timeFrameSize);

    List<BenchmarkEntity> cachedBenchmarks(List<? extends ProductEntity> products, Currency currency);

    List<HistoricalAnnualizedPerformanceEntity> cachedHistoricalAnnualizedPerformances(String portfolioId, PerformanceTypeEntity type, List<? extends HistoricalAnnualizedPerformanceEntity.Period> periods);

    List<PortfolioApplicationEntity> cachedPortfolioApplications(List<? extends ProductEntity> products);

    PortfolioDefinition cachedPortfolioDetail(String portfolioId);

    SeriesEntity cachedPortfolioHistoricalMarketValueSeries(String portfolioId);

    SeriesEntity cachedPortfolioHistoricalNetContributionSeries(String portfolioId);

    SeriesEntity cachedPortfolioHistoricalPerformanceSeries(String portfolioId, PerformanceSeriesType type, String from);

    TimeFramedSeriesEntity cachedPortfolioHistoricalPerformanceTimeFramedSeries(String portfolioId, PerformanceSeriesType type, PerformanceSeriesPerformanceType performanceType, String from, List<? extends TimeFramedSeriesEntity.Exclusion> exclusions);

    PortfolioMarketValueBreakdownEntity cachedPortfolioMarketValueBreakdown(String portfolioId, String from, String to);

    List<PortfolioPerformanceEntity> cachedPortfolioPerformances(String portfolioId, List<? extends PerformanceTypeEntity> performanceTypes, List<? extends PortfolioPerformanceEntity.Period> periods);

    PortfolioPromotionInterestsEntity cachedPortfolioPromotionInterests(String portfolioId);

    UserEntity cachedUser();

    void clearAccount(String accountId);

    void clearAccounts();

    void clearAll();

    void clearBenchmarkHistoricalPerformances();

    void clearBenchmarks();

    void clearDisinvestmentRequest(String portfolioId, String disinvestmentId);

    void clearDisinvestmentRequests();

    void clearHistoricalAnnualizedPerformances();

    void clearHistoricalAnnualizedPerformances(String portfolioId);

    void clearHistoricalMarketValueSeries();

    void clearHistoricalNetContributionSeries();

    void clearHistoricalSeries();

    void clearHistoricalSeries(String portfolioId);

    void clearPortfolio(String portfolioId);

    void clearPortfolioApplications();

    void clearPortfolioMarketValueBreakdown();

    void clearPortfolioMarketValueBreakdown(String portfolioId);

    void clearPortfolioPerformances();

    void clearPortfolioPerformances(String portfolioId);

    void clearPortfolioPromotionInterests();

    void clearPortfolioPromotionInterests(String portfolioId);

    void clearPortfolios();

    void clearProducts();

    void clearUser();

    Object getAccounts(Continuation<? super Either<? extends MfErrorEntity, ? extends List<AccountEntity>>> continuation);

    Object getAccountsNotBlocking(Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends Either<? extends MfErrorEntity, AccountEntity>>>> continuation);

    Object getAvailableProducts(List<? extends ProductEntity> list, Continuation<? super Either<? extends MfErrorEntity, ProductsEntity>> continuation);

    Object getPortfolios(PortfolioTypeEntity portfolioTypeEntity, PortfolioTypeEntity[] portfolioTypeEntityArr, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PortfolioDefinition>>> continuation);

    Object getPortfolios(String str, String[] strArr, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PortfolioDefinition>>> continuation);

    Object getPortfolios(Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PortfolioDefinition>>> continuation);
}
