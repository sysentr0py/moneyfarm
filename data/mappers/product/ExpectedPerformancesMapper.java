package com.moneyfarm.data.mappers.product;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.ModelPortfolio;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExpectedPerformancesMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/product/ExpectedPerformancesMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/ModelPortfolio$ExpectedPerformances;", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ExpectedPerformancesMapper implements Mapper<ModelPortfolio.ExpectedPerformances, ModelPortfolioEntity.ExpectedPerformances> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public ModelPortfolioEntity.ExpectedPerformances mapFrom(ModelPortfolio.ExpectedPerformances from) {
        Intrinsics.checkNotNullParameter(from, "from");
        List<ModelPortfolio.ExpectedPerformances.ExpectedPerformance> mean = from.getMean();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(mean, 10));
        for (ModelPortfolio.ExpectedPerformances.ExpectedPerformance expectedPerformance : mean) {
            arrayList.add(new ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance(expectedPerformance.getYear(), expectedPerformance.getExpectedValue()));
        }
        ArrayList arrayList2 = arrayList;
        List<ModelPortfolio.ExpectedPerformances.ExpectedPerformance> percentage0025 = from.getPercentage0025();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(percentage0025, 10));
        for (ModelPortfolio.ExpectedPerformances.ExpectedPerformance expectedPerformance2 : percentage0025) {
            arrayList3.add(new ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance(expectedPerformance2.getYear(), expectedPerformance2.getExpectedValue()));
        }
        ArrayList arrayList4 = arrayList3;
        List<ModelPortfolio.ExpectedPerformances.ExpectedPerformance> percentage0275 = from.getPercentage0275();
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(percentage0275, 10));
        for (ModelPortfolio.ExpectedPerformances.ExpectedPerformance expectedPerformance3 : percentage0275) {
            arrayList5.add(new ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance(expectedPerformance3.getYear(), expectedPerformance3.getExpectedValue()));
        }
        ArrayList arrayList6 = arrayList5;
        List<ModelPortfolio.ExpectedPerformances.ExpectedPerformance> percentage0725 = from.getPercentage0725();
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(percentage0725, 10));
        for (ModelPortfolio.ExpectedPerformances.ExpectedPerformance expectedPerformance4 : percentage0725) {
            arrayList7.add(new ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance(expectedPerformance4.getYear(), expectedPerformance4.getExpectedValue()));
        }
        ArrayList arrayList8 = arrayList7;
        List<ModelPortfolio.ExpectedPerformances.ExpectedPerformance> percentage0975 = from.getPercentage0975();
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(percentage0975, 10));
        for (ModelPortfolio.ExpectedPerformances.ExpectedPerformance expectedPerformance5 : percentage0975) {
            arrayList9.add(new ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance(expectedPerformance5.getYear(), expectedPerformance5.getExpectedValue()));
        }
        return new ModelPortfolioEntity.ExpectedPerformances(arrayList2, arrayList4, arrayList6, arrayList8, arrayList9);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public ModelPortfolio.ExpectedPerformances mapTo(ModelPortfolioEntity.ExpectedPerformances to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("Not used");
    }
}
