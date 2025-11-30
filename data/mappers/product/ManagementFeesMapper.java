package com.moneyfarm.data.mappers.product;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.ManagementFees;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ManagementFeesEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ManagementFeesMapper.kt */
@Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0007*\u0001\u0015\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u0017\u001a\u00020\u00052\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016J\u001c\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u001a\u001a\u00020\u0005H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/data/mappers/product/ManagementFeesMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lkotlin/Pair;", "Lcom/moneyfarm/data/publicApi/ManagementFees;", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity;", "investmentStyleMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;", "investmentAllocationMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;", "productMapper", "Lcom/moneyfarm/data/mappers/product/ProductMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;Lcom/moneyfarm/data/mappers/product/ProductMapper;)V", "getInvestmentStyleMapper", "()Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;", "getInvestmentAllocationMapper", "()Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;", "getProductMapper", "()Lcom/moneyfarm/data/mappers/product/ProductMapper;", "bracketsMapper", "com/moneyfarm/data/mappers/product/ManagementFeesMapper$bracketsMapper$1", "Lcom/moneyfarm/data/mappers/product/ManagementFeesMapper$bracketsMapper$1;", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ManagementFeesMapper implements Mapper<Pair<? extends ManagementFees, ? extends PlatformEntity>, ManagementFeesEntity> {
    private final ManagementFeesMapper$bracketsMapper$1 bracketsMapper;
    private final InvestmentAllocationMapper investmentAllocationMapper;
    private final InvestmentStyleMapper investmentStyleMapper;
    private final ProductMapper productMapper;

    public ManagementFeesMapper(InvestmentStyleMapper investmentStyleMapper, InvestmentAllocationMapper investmentAllocationMapper, ProductMapper productMapper) {
        Intrinsics.checkNotNullParameter(investmentStyleMapper, "investmentStyleMapper");
        Intrinsics.checkNotNullParameter(investmentAllocationMapper, "investmentAllocationMapper");
        Intrinsics.checkNotNullParameter(productMapper, "productMapper");
        this.investmentStyleMapper = investmentStyleMapper;
        this.investmentAllocationMapper = investmentAllocationMapper;
        this.productMapper = productMapper;
        this.bracketsMapper = new ManagementFeesMapper$bracketsMapper$1();
    }

    public final InvestmentAllocationMapper getInvestmentAllocationMapper() {
        return this.investmentAllocationMapper;
    }

    public final InvestmentStyleMapper getInvestmentStyleMapper() {
        return this.investmentStyleMapper;
    }

    public final ProductMapper getProductMapper() {
        return this.productMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public /* bridge */ /* synthetic */ ManagementFeesEntity mapFrom(Pair<? extends ManagementFees, ? extends PlatformEntity> pair) {
        return mapFrom2((Pair<ManagementFees, ? extends PlatformEntity>) pair);
    }

    /* renamed from: mapFrom, reason: avoid collision after fix types in other method */
    public ManagementFeesEntity mapFrom2(Pair<ManagementFees, ? extends PlatformEntity> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        ManagementFees component1 = from.component1();
        Number vatRate = from.component2() == PlatformEntity.GB ? component1.getVatRate() : Double.valueOf(0.0d);
        ProductEntity mapFrom = this.productMapper.mapFrom(component1.getProduct());
        InvestmentStyleEntity mapFrom2 = this.investmentStyleMapper.mapFrom(component1.getInvestmentStyle());
        InvestmentAllocationEntity mapFrom3 = this.investmentAllocationMapper.mapFrom(component1.getInvestmentAllocation());
        String distributionChannel = component1.getDistributionChannel();
        Number freeAmount = component1.getFreeAmount();
        List<ManagementFees.Bracket> brackets = component1.getBrackets();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(brackets, 10));
        Iterator<T> it = brackets.iterator();
        while (it.hasNext()) {
            arrayList.add(this.bracketsMapper.mapFrom2(new Pair<>((ManagementFees.Bracket) it.next(), vatRate)));
        }
        return new ManagementFeesEntity(mapFrom, distributionChannel, mapFrom2, mapFrom3, arrayList, freeAmount, vatRate);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Pair<ManagementFees, PlatformEntity> mapTo(ManagementFeesEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("Not used");
    }
}
