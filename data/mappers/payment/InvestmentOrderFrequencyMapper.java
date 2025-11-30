package com.moneyfarm.data.mappers.payment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.payment.InvestmentOrderFrequency;
import com.moneyfarm.domain.entities.payment.InvestmentOrderFrequencyEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvestmentOrderFrequencyMapper.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/mappers/payment/InvestmentOrderFrequencyMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/payment/InvestmentOrderFrequency;", "Lcom/moneyfarm/domain/entities/payment/InvestmentOrderFrequencyEntity;", "paymentOrderFrequencyTypeMapper", "Lcom/moneyfarm/data/mappers/payment/PaymentOrderFrequencyTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/payment/PaymentOrderFrequencyTypeMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InvestmentOrderFrequencyMapper implements Mapper<InvestmentOrderFrequency, InvestmentOrderFrequencyEntity> {
    private final PaymentOrderFrequencyTypeMapper paymentOrderFrequencyTypeMapper;

    public InvestmentOrderFrequencyMapper(PaymentOrderFrequencyTypeMapper paymentOrderFrequencyTypeMapper) {
        Intrinsics.checkNotNullParameter(paymentOrderFrequencyTypeMapper, "paymentOrderFrequencyTypeMapper");
        this.paymentOrderFrequencyTypeMapper = paymentOrderFrequencyTypeMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public InvestmentOrderFrequencyEntity mapFrom(InvestmentOrderFrequency from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return new InvestmentOrderFrequencyEntity(this.paymentOrderFrequencyTypeMapper.mapFrom(from.getType()), from.getDay());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public InvestmentOrderFrequency mapTo(InvestmentOrderFrequencyEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        return new InvestmentOrderFrequency(this.paymentOrderFrequencyTypeMapper.mapTo(to.getType()), to.getDay());
    }
}
