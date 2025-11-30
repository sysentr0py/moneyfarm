package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.portfolio.ModelPortfolioMapper;
import com.moneyfarm.data.mappers.product.ExpectedPerformancesMapper;
import com.moneyfarm.data.mappers.product.InvestmentAllocationMapper;
import com.moneyfarm.data.mappers.product.InvestmentStyleMapper;
import com.moneyfarm.data.mappers.recommendations.ModelPortfolioComponentsMapper;
import com.moneyfarm.data.mappers.recommendations.PortfolioRecommendationsCostsAndChargesMapper;
import com.moneyfarm.data.mappers.recommendations.PortfolioRecommendationsExAnteSuitabilityReportMapper;
import com.moneyfarm.data.mappers.recommendations.PortfolioRecommendationsMapper;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.recommendations.ModelPortfolioComponentsEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsCostsAndChargesEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsExAnteSuitabilityReportEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsSustainabilityEntity;
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.BaseRepository;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioRecommendationRepositoryImpl.kt */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ]2\u00020\u00012\u00020\u0002:\u0001]B_\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJZ\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001c2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020 0(2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010*H\u0096@¢\u0006\u0002\u0010,J2\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020.0\u001c2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010/\u001a\u00020 2\u0006\u00100\u001a\u00020 H\u0096@¢\u0006\u0002\u00101J*\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u0002030\u001c2\u0006\u00100\u001a\u00020 2\u0006\u00104\u001a\u000205H\u0096@¢\u0006\u0002\u00106JD\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u0002080\u001c2\u0006\u00100\u001a\u00020 2\u0006\u00109\u001a\u00020\"2\u0006\u0010:\u001a\u00020*2\b\u0010;\u001a\u0004\u0018\u00010*2\u0006\u00104\u001a\u000205H\u0096@¢\u0006\u0002\u0010<J*\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020>0\u001c2\u0006\u0010/\u001a\u00020 2\u0006\u00100\u001a\u00020 H\u0096@¢\u0006\u0002\u0010?J*\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020>0\u001c2\u0006\u0010/\u001a\u00020 2\u0006\u0010A\u001a\u00020 H\u0096@¢\u0006\u0002\u0010?J>\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020C0\u001c2\u0006\u0010/\u001a\u00020 2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\"0(2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020 0(H\u0096@¢\u0006\u0002\u0010FJ(\u0010G\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0(0\u001c2\u0006\u0010/\u001a\u00020 H\u0096@¢\u0006\u0002\u0010IJ,\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020K0\u001c2\b\u0010L\u001a\u0004\u0018\u00010 2\u0006\u00104\u001a\u000205H\u0096@¢\u0006\u0002\u00106JJ\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u0002HN0\u001c\"\b\b\u0000\u0010N*\u00020O2\u0006\u0010P\u001a\u00020Q2\u001c\u0010R\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002HN0T\u0012\u0006\u0012\u0004\u0018\u00010O0SH\u0096A¢\u0006\u0002\u0010UJh\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u0002HN0\u001c\"\b\b\u0000\u0010N*\u00020O2\u0006\u0010W\u001a\u00020X2\u0006\u0010P\u001a\u00020Q2\u0006\u0010Y\u001a\u00020 2\f\u0010Z\u001a\b\u0012\u0004\u0012\u0002HN0[2\u001c\u0010R\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002HN0T\u0012\u0006\u0012\u0004\u0018\u00010O0SH\u0096A¢\u0006\u0002\u0010\\R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006^"}, d2 = {"Lcom/moneyfarm/data/repositories/PortfolioRecommendationRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "mfClientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "investmentStyleMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;", "investmentAllocationMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;", "portfolioRecommendationsMapper", "Lcom/moneyfarm/data/mappers/recommendations/PortfolioRecommendationsMapper;", "modelPortfolioMapper", "Lcom/moneyfarm/data/mappers/portfolio/ModelPortfolioMapper;", "expectedPerformancesMapper", "Lcom/moneyfarm/data/mappers/product/ExpectedPerformancesMapper;", "modelPortfolioComponentsMapper", "Lcom/moneyfarm/data/mappers/recommendations/ModelPortfolioComponentsMapper;", "costsAndChargesMapper", "Lcom/moneyfarm/data/mappers/recommendations/PortfolioRecommendationsCostsAndChargesMapper;", "exAnteSuitabilityReportMapper", "Lcom/moneyfarm/data/mappers/recommendations/PortfolioRecommendationsExAnteSuitabilityReportMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;Lcom/moneyfarm/data/http/MfClientManagerDelegate;Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;Lcom/moneyfarm/data/mappers/recommendations/PortfolioRecommendationsMapper;Lcom/moneyfarm/data/mappers/portfolio/ModelPortfolioMapper;Lcom/moneyfarm/data/mappers/product/ExpectedPerformancesMapper;Lcom/moneyfarm/data/mappers/recommendations/ModelPortfolioComponentsMapper;Lcom/moneyfarm/data/mappers/recommendations/PortfolioRecommendationsCostsAndChargesMapper;Lcom/moneyfarm/data/mappers/recommendations/PortfolioRecommendationsExAnteSuitabilityReportMapper;)V", "askPortfolioRecommendations", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity;", "portfolioId", "", "timeHorizonYears", "", "investmentStyleEntity", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "investmentAllocationEntity", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID, "", "contributionOneOffAmount", "", "contributionMonthlyAmount", "(Ljava/lang/String;ILcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;Ljava/util/List;Ljava/lang/Number;Ljava/lang/Number;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changePortfolioModel", "Lcom/moneyfarm/domain/entities/Success;", "recommendationId", "modelPortfolioId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getModelPortfolio", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/PlatformEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProjectedValues", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;", "years", "initialPortfolioValue", "monthlyContribution", "(Ljava/lang/String;ILjava/lang/Number;Ljava/lang/Number;Lcom/moneyfarm/domain/entities/PlatformEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRecommendationExAnteSuitabilityReportGenerate", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsExAnteSuitabilityReportEntity;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRecommendationExAnteSuitabilityReportAccept", "documentId", "postRecommendationExAnteCostsAndCharges", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity;", "periodYears", "modelPortfolioIds", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyRecommendationSustainability", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsSustainabilityEntity;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getModelPortfolioSatellites", "Lcom/moneyfarm/domain/entities/recommendations/ModelPortfolioComponentsEntity;", "productId", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "cacheKey", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioRecommendationRepositoryImpl implements BaseRepository, PortfolioRecommendationRepository {
    private static final String PLATFORM_GB_ENTITY_VALUE = "mfm-gb";
    private static final String PLATFORM_IT_ENTITY_VALUE = "mfm-it";
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final PortfolioRecommendationsCostsAndChargesMapper costsAndChargesMapper;
    private final PortfolioRecommendationsExAnteSuitabilityReportMapper exAnteSuitabilityReportMapper;
    private final ExpectedPerformancesMapper expectedPerformancesMapper;
    private final InvestmentAllocationMapper investmentAllocationMapper;
    private final InvestmentStyleMapper investmentStyleMapper;
    private final MfClientManagerDelegate mfClientManager;
    private final ModelPortfolioComponentsMapper modelPortfolioComponentsMapper;
    private final ModelPortfolioMapper modelPortfolioMapper;
    private final PortfolioRecommendationsMapper portfolioRecommendationsMapper;

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public PortfolioRecommendationRepositoryImpl(ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker, MfClientManagerDelegate mfClientManager, InvestmentStyleMapper investmentStyleMapper, InvestmentAllocationMapper investmentAllocationMapper, PortfolioRecommendationsMapper portfolioRecommendationsMapper, ModelPortfolioMapper modelPortfolioMapper, ExpectedPerformancesMapper expectedPerformancesMapper, ModelPortfolioComponentsMapper modelPortfolioComponentsMapper, PortfolioRecommendationsCostsAndChargesMapper costsAndChargesMapper, PortfolioRecommendationsExAnteSuitabilityReportMapper exAnteSuitabilityReportMapper) {
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        Intrinsics.checkNotNullParameter(mfClientManager, "mfClientManager");
        Intrinsics.checkNotNullParameter(investmentStyleMapper, "investmentStyleMapper");
        Intrinsics.checkNotNullParameter(investmentAllocationMapper, "investmentAllocationMapper");
        Intrinsics.checkNotNullParameter(portfolioRecommendationsMapper, "portfolioRecommendationsMapper");
        Intrinsics.checkNotNullParameter(modelPortfolioMapper, "modelPortfolioMapper");
        Intrinsics.checkNotNullParameter(expectedPerformancesMapper, "expectedPerformancesMapper");
        Intrinsics.checkNotNullParameter(modelPortfolioComponentsMapper, "modelPortfolioComponentsMapper");
        Intrinsics.checkNotNullParameter(costsAndChargesMapper, "costsAndChargesMapper");
        Intrinsics.checkNotNullParameter(exAnteSuitabilityReportMapper, "exAnteSuitabilityReportMapper");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.mfClientManager = mfClientManager;
        this.investmentStyleMapper = investmentStyleMapper;
        this.investmentAllocationMapper = investmentAllocationMapper;
        this.portfolioRecommendationsMapper = portfolioRecommendationsMapper;
        this.modelPortfolioMapper = modelPortfolioMapper;
        this.expectedPerformancesMapper = expectedPerformancesMapper;
        this.modelPortfolioComponentsMapper = modelPortfolioComponentsMapper;
        this.costsAndChargesMapper = costsAndChargesMapper;
        this.exAnteSuitabilityReportMapper = exAnteSuitabilityReportMapper;
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRecommendationRepository
    public Object askPortfolioRecommendations(String str, int i, InvestmentStyleEntity investmentStyleEntity, InvestmentAllocationEntity investmentAllocationEntity, List<String> list, Number number, Number number2, Continuation<? super Either<? extends MfErrorEntity, PortfolioRecommendationsEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRecommendationRepositoryImpl$askPortfolioRecommendations$2(this, investmentStyleEntity, investmentAllocationEntity, number, i, list, number2, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRecommendationRepository
    public Object changePortfolioModel(String str, String str2, String str3, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRecommendationRepositoryImpl$changePortfolioModel$2(str2, str3, this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRecommendationRepository
    public Object getModelPortfolio(String str, PlatformEntity platformEntity, Continuation<? super Either<? extends MfErrorEntity, ModelPortfolioEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRecommendationRepositoryImpl$getModelPortfolio$2(this, str, platformEntity, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRecommendationRepository
    public Object getProjectedValues(String str, int i, Number number, Number number2, PlatformEntity platformEntity, Continuation<? super Either<? extends MfErrorEntity, ModelPortfolioEntity.ExpectedPerformances>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRecommendationRepositoryImpl$getProjectedValues$2(this, str, i, number, number2, platformEntity, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRecommendationRepository
    public Object postRecommendationExAnteSuitabilityReportGenerate(String str, String str2, Continuation<? super Either<? extends MfErrorEntity, PortfolioRecommendationsExAnteSuitabilityReportEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRecommendationRepositoryImpl$postRecommendationExAnteSuitabilityReportGenerate$2(this, str, str2, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRecommendationRepository
    public Object postRecommendationExAnteSuitabilityReportAccept(String str, String str2, Continuation<? super Either<? extends MfErrorEntity, PortfolioRecommendationsExAnteSuitabilityReportEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRecommendationRepositoryImpl$postRecommendationExAnteSuitabilityReportAccept$2(this, str, str2, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRecommendationRepository
    public Object postRecommendationExAnteCostsAndCharges(String str, List<Integer> list, List<String> list2, Continuation<? super Either<? extends MfErrorEntity, PortfolioRecommendationsCostsAndChargesEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRecommendationRepositoryImpl$postRecommendationExAnteCostsAndCharges$2(this, str, list, list2, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRecommendationRepository
    public Object verifyRecommendationSustainability(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioRecommendationsSustainabilityEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRecommendationRepositoryImpl$verifyRecommendationSustainability$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRecommendationRepository
    public Object getModelPortfolioSatellites(String str, PlatformEntity platformEntity, Continuation<? super Either<? extends MfErrorEntity, ModelPortfolioComponentsEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PortfolioRecommendationRepositoryImpl$getModelPortfolioSatellites$2(this, platformEntity, str, null), continuation, 1, null);
    }
}
