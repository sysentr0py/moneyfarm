package com.moneyfarm.data.mappers.payment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.publicApi.payment.PaymentOrder;
import com.moneyfarm.domain.entities.payment.PaymentOrderEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentOrderMapper.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/data/mappers/payment/PaymentOrderMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderEntity;", "paymentOrderPaymentMethodMapper", "Lcom/moneyfarm/data/mappers/payment/PaymentOrderPaymentMethodMapper;", "paymentOrderFrequencyMapper", "Lcom/moneyfarm/data/mappers/payment/PaymentOrderFrequencyMapper;", "paymentOrderStatusMapper", "Lcom/moneyfarm/data/mappers/payment/PaymentOrderStatusMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/payment/PaymentOrderPaymentMethodMapper;Lcom/moneyfarm/data/mappers/payment/PaymentOrderFrequencyMapper;Lcom/moneyfarm/data/mappers/payment/PaymentOrderStatusMapper;)V", "mapFrom", "from", "mapTo", "", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PaymentOrderMapper implements Mapper<PaymentOrder, PaymentOrderEntity> {
    private final PaymentOrderFrequencyMapper paymentOrderFrequencyMapper;
    private final PaymentOrderPaymentMethodMapper paymentOrderPaymentMethodMapper;
    private final PaymentOrderStatusMapper paymentOrderStatusMapper;

    public PaymentOrderMapper(PaymentOrderPaymentMethodMapper paymentOrderPaymentMethodMapper, PaymentOrderFrequencyMapper paymentOrderFrequencyMapper, PaymentOrderStatusMapper paymentOrderStatusMapper) {
        Intrinsics.checkNotNullParameter(paymentOrderPaymentMethodMapper, "paymentOrderPaymentMethodMapper");
        Intrinsics.checkNotNullParameter(paymentOrderFrequencyMapper, "paymentOrderFrequencyMapper");
        Intrinsics.checkNotNullParameter(paymentOrderStatusMapper, "paymentOrderStatusMapper");
        this.paymentOrderPaymentMethodMapper = paymentOrderPaymentMethodMapper;
        this.paymentOrderFrequencyMapper = paymentOrderFrequencyMapper;
        this.paymentOrderStatusMapper = paymentOrderStatusMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PaymentOrderEntity mapFrom(PaymentOrder from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return new PaymentOrderEntity(from.getId(), this.paymentOrderPaymentMethodMapper.mapFrom(from.getPaymentMethod()), this.paymentOrderFrequencyMapper.mapFrom(from.getFrequency()), this.paymentOrderStatusMapper.mapFrom(from.getStatus()), from.getAmount(), from.getCreatedAt(), from.getConfirmedAt());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapTo(PaymentOrderEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedMapperSideException();
    }
}
