package com.moneyfarm.data.mappers.recommendations;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.portfolio.PortfolioSuitabilityMapper;
import com.moneyfarm.data.publicApi.PortfolioRecommendations;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioRecommendationsMapper.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/mappers/recommendations/PortfolioRecommendationsMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendations;", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity;", "suitabilityMapper", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioSuitabilityMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/portfolio/PortfolioSuitabilityMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioRecommendationsMapper implements Mapper<PortfolioRecommendations, PortfolioRecommendationsEntity> {
    private final PortfolioSuitabilityMapper suitabilityMapper;

    public PortfolioRecommendationsMapper(PortfolioSuitabilityMapper suitabilityMapper) {
        Intrinsics.checkNotNullParameter(suitabilityMapper, "suitabilityMapper");
        this.suitabilityMapper = suitabilityMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioRecommendationsEntity mapFrom(PortfolioRecommendations from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String recommendationId = from.getRecommendationId();
        List<PortfolioRecommendations.AvailablePortfolio> availablePortfolios = from.getAvailablePortfolios();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(availablePortfolios, 10));
        for (PortfolioRecommendations.AvailablePortfolio availablePortfolio : availablePortfolios) {
            arrayList.add(new PortfolioRecommendationsEntity.AvailablePortfolio(availablePortfolio.getRiskLevel(), this.suitabilityMapper.mapFrom(availablePortfolio.getStatus()), availablePortfolio.getModelPortfolioId()));
        }
        return new PortfolioRecommendationsEntity(recommendationId, arrayList);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioRecommendations mapTo(PortfolioRecommendationsEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("Not supported");
    }
}
