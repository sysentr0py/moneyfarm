package com.moneyfarm.domain.repository;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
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
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* compiled from: PortfolioRecommendationRepository.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J`\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H¦@¢\u0006\u0002\u0010\u0013J2\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00150\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0018J*\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001a0\u00032\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001cH¦@¢\u0006\u0002\u0010\u001dJD\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001f0\u00032\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001b\u001a\u00020\u001cH¦@¢\u0006\u0002\u0010#J*\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020%0\u00032\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010&J*\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020%0\u00032\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010&J>\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020*0\u00032\u0006\u0010\u0016\u001a\u00020\u00072\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH¦@¢\u0006\u0002\u0010-J(\u0010.\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u000f0\u00032\u0006\u0010\u0016\u001a\u00020\u0007H¦@¢\u0006\u0002\u00100J.\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002020\u00032\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001b\u001a\u00020\u001cH¦@¢\u0006\u0002\u0010\u001d¨\u00064À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;", "", "askPortfolioRecommendations", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity;", "portfolioId", "", "timeHorizonYears", "", "investmentStyleEntity", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "investmentAllocationEntity", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID, "", "contributionOneOffAmount", "", "contributionMonthlyAmount", "(Ljava/lang/String;ILcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;Ljava/util/List;Ljava/lang/Number;Ljava/lang/Number;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changePortfolioModel", "Lcom/moneyfarm/domain/entities/Success;", "recommendationId", "modelPortfolioId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getModelPortfolio", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/PlatformEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProjectedValues", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;", "years", "initialPortfolioValue", "monthlyContribution", "(Ljava/lang/String;ILjava/lang/Number;Ljava/lang/Number;Lcom/moneyfarm/domain/entities/PlatformEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRecommendationExAnteSuitabilityReportGenerate", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsExAnteSuitabilityReportEntity;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRecommendationExAnteSuitabilityReportAccept", "documentId", "postRecommendationExAnteCostsAndCharges", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity;", "periodYears", "modelPortfolioIds", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyRecommendationSustainability", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsSustainabilityEntity;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getModelPortfolioSatellites", "Lcom/moneyfarm/domain/entities/recommendations/ModelPortfolioComponentsEntity;", "productId", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface PortfolioRecommendationRepository {
    Object askPortfolioRecommendations(String str, int i, InvestmentStyleEntity investmentStyleEntity, InvestmentAllocationEntity investmentAllocationEntity, List<String> list, Number number, Number number2, Continuation<? super Either<? extends MfErrorEntity, PortfolioRecommendationsEntity>> continuation);

    Object changePortfolioModel(String str, String str2, String str3, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation);

    Object getModelPortfolio(String str, PlatformEntity platformEntity, Continuation<? super Either<? extends MfErrorEntity, ModelPortfolioEntity>> continuation);

    Object getModelPortfolioSatellites(String str, PlatformEntity platformEntity, Continuation<? super Either<? extends MfErrorEntity, ModelPortfolioComponentsEntity>> continuation);

    Object getProjectedValues(String str, int i, Number number, Number number2, PlatformEntity platformEntity, Continuation<? super Either<? extends MfErrorEntity, ModelPortfolioEntity.ExpectedPerformances>> continuation);

    Object postRecommendationExAnteCostsAndCharges(String str, List<Integer> list, List<String> list2, Continuation<? super Either<? extends MfErrorEntity, PortfolioRecommendationsCostsAndChargesEntity>> continuation);

    Object postRecommendationExAnteSuitabilityReportAccept(String str, String str2, Continuation<? super Either<? extends MfErrorEntity, PortfolioRecommendationsExAnteSuitabilityReportEntity>> continuation);

    Object postRecommendationExAnteSuitabilityReportGenerate(String str, String str2, Continuation<? super Either<? extends MfErrorEntity, PortfolioRecommendationsExAnteSuitabilityReportEntity>> continuation);

    Object verifyRecommendationSustainability(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioRecommendationsSustainabilityEntity>>> continuation);

    /* compiled from: PortfolioRecommendationRepository.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object askPortfolioRecommendations$default(PortfolioRecommendationRepository portfolioRecommendationRepository, String str, int i, InvestmentStyleEntity investmentStyleEntity, InvestmentAllocationEntity investmentAllocationEntity, List list, Number number, Number number2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: askPortfolioRecommendations");
        }
        if ((i2 & 16) != 0) {
            list = CollectionsKt.emptyList();
        }
        return portfolioRecommendationRepository.askPortfolioRecommendations(str, i, investmentStyleEntity, investmentAllocationEntity, list, (i2 & 32) != 0 ? (Number) 0 : number, (i2 & 64) != 0 ? null : number2, continuation);
    }

    static /* synthetic */ Object getModelPortfolioSatellites$default(PortfolioRecommendationRepository portfolioRecommendationRepository, String str, PlatformEntity platformEntity, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getModelPortfolioSatellites");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return portfolioRecommendationRepository.getModelPortfolioSatellites(str, platformEntity, continuation);
    }
}
