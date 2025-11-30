package com.moneyfarm.data.mappers.payment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.payment.InvestmentOrders;
import com.moneyfarm.domain.entities.payment.InvestmentOrdersEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvestmentOrdersMapper.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/data/mappers/payment/InvestmentOrdersMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/payment/InvestmentOrders;", "Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity;", "investmentOrderFrequencyMapper", "Lcom/moneyfarm/data/mappers/payment/InvestmentOrderFrequencyMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/payment/InvestmentOrderFrequencyMapper;)V", "mapFrom", "from", "mapTo", "", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InvestmentOrdersMapper implements Mapper<InvestmentOrders, InvestmentOrdersEntity> {
    private final InvestmentOrderFrequencyMapper investmentOrderFrequencyMapper;

    public InvestmentOrdersMapper(InvestmentOrderFrequencyMapper investmentOrderFrequencyMapper) {
        Intrinsics.checkNotNullParameter(investmentOrderFrequencyMapper, "investmentOrderFrequencyMapper");
        this.investmentOrderFrequencyMapper = investmentOrderFrequencyMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public InvestmentOrdersEntity mapFrom(InvestmentOrders from) {
        Intrinsics.checkNotNullParameter(from, "from");
        List<InvestmentOrders.InvestmentOrder> investmentOrders = from.getInvestmentOrders();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(investmentOrders, 10));
        for (InvestmentOrders.InvestmentOrder investmentOrder : investmentOrders) {
            arrayList.add(new InvestmentOrdersEntity.InvestmentOrder(investmentOrder.getId(), investmentOrder.getAmount(), this.investmentOrderFrequencyMapper.mapFrom(investmentOrder.getFrequency())));
        }
        return new InvestmentOrdersEntity(arrayList);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapTo(InvestmentOrdersEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("Not used");
    }
}
