package com.moneyfarm.data.mappers.payment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.publicApi.payment.CreateInvestmentOrderRequest;
import com.moneyfarm.domain.entities.payment.CreateInvestmentOrderRequestEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreateInvestmentOrderRequestMapper.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/data/mappers/payment/CreateInvestmentOrderRequestMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/payment/CreateInvestmentOrderRequest;", "Lcom/moneyfarm/domain/entities/payment/CreateInvestmentOrderRequestEntity;", "investmentOrderFrequencyMapper", "Lcom/moneyfarm/data/mappers/payment/InvestmentOrderFrequencyMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/payment/InvestmentOrderFrequencyMapper;)V", "mapFrom", "", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CreateInvestmentOrderRequestMapper implements Mapper<CreateInvestmentOrderRequest, CreateInvestmentOrderRequestEntity> {
    private final InvestmentOrderFrequencyMapper investmentOrderFrequencyMapper;

    public CreateInvestmentOrderRequestMapper(InvestmentOrderFrequencyMapper investmentOrderFrequencyMapper) {
        Intrinsics.checkNotNullParameter(investmentOrderFrequencyMapper, "investmentOrderFrequencyMapper");
        this.investmentOrderFrequencyMapper = investmentOrderFrequencyMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapFrom(CreateInvestmentOrderRequest from) {
        Intrinsics.checkNotNullParameter(from, "from");
        throw new UnsupportedMapperSideException();
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public CreateInvestmentOrderRequest mapTo(CreateInvestmentOrderRequestEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        return new CreateInvestmentOrderRequest(to.getDestination(), to.getAmount(), this.investmentOrderFrequencyMapper.mapTo(to.getFrequency()));
    }
}
