package com.moneyfarm.data.mappers.recommendations;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.product.InvestmentAllocationMapper;
import com.moneyfarm.data.mappers.product.InvestmentStyleMapper;
import com.moneyfarm.data.publicApi.ModelPortfolioComponents;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.recommendations.ModelPortfolioComponentsEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelPortfolioComponentsMapper.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/mappers/recommendations/ModelPortfolioComponentsMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/ModelPortfolioComponents;", "Lcom/moneyfarm/domain/entities/recommendations/ModelPortfolioComponentsEntity;", "investmentStyleMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;", "investmentAllocationMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ModelPortfolioComponentsMapper implements Mapper<ModelPortfolioComponents, ModelPortfolioComponentsEntity> {
    private final InvestmentAllocationMapper investmentAllocationMapper;
    private final InvestmentStyleMapper investmentStyleMapper;

    public ModelPortfolioComponentsMapper(InvestmentStyleMapper investmentStyleMapper, InvestmentAllocationMapper investmentAllocationMapper) {
        Intrinsics.checkNotNullParameter(investmentStyleMapper, "investmentStyleMapper");
        Intrinsics.checkNotNullParameter(investmentAllocationMapper, "investmentAllocationMapper");
        this.investmentStyleMapper = investmentStyleMapper;
        this.investmentAllocationMapper = investmentAllocationMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public ModelPortfolioComponentsEntity mapFrom(ModelPortfolioComponents from) {
        Intrinsics.checkNotNullParameter(from, "from");
        List<ModelPortfolioComponents.Component> items = from.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        for (ModelPortfolioComponents.Component component : items) {
            String id = component.getId();
            String category = component.getCategory();
            InvestmentStyleEntity mapFrom = this.investmentStyleMapper.mapFrom(component.getInvestmentStyle());
            InvestmentAllocationEntity mapFrom2 = this.investmentAllocationMapper.mapFrom(component.getInvestmentAllocation());
            List<ModelPortfolioComponents.Component.ProductDistributionChannel> productDistributionChannels = component.getProductDistributionChannels();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(productDistributionChannels, 10));
            for (ModelPortfolioComponents.Component.ProductDistributionChannel productDistributionChannel : productDistributionChannels) {
                arrayList2.add(new ModelPortfolioComponentsEntity.Component.ProductDistributionChannel(productDistributionChannel.getProductId(), productDistributionChannel.getDistributionId(), productDistributionChannel.getDistributionChannel()));
            }
            arrayList.add(new ModelPortfolioComponentsEntity.Component(id, category, mapFrom, mapFrom2, arrayList2));
        }
        return new ModelPortfolioComponentsEntity(arrayList);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public ModelPortfolioComponents mapTo(ModelPortfolioComponentsEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("Not supported");
    }
}
