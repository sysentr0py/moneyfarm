package com.moneyfarm.data.mappers.payment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.publicApi.payment.CreatePaymentOrderRequest;
import com.moneyfarm.data.publicApi.payment.PaymentOrderDestination;
import com.moneyfarm.data.publicApi.payment.PaymentOrderFrequency;
import com.moneyfarm.data.publicApi.payment.PaymentOrderPaymentMethod;
import com.moneyfarm.domain.entities.payment.CreatePaymentOrderRequestEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderDestinationEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreatePaymentOrderRequestMapper.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/data/mappers/payment/CreatePaymentOrderRequestMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/payment/CreatePaymentOrderRequest;", "Lcom/moneyfarm/domain/entities/payment/CreatePaymentOrderRequestEntity;", "paymentOrderPaymentMethodMapper", "Lcom/moneyfarm/data/mappers/payment/PaymentOrderPaymentMethodMapper;", "paymentOrderFrequencyMapper", "Lcom/moneyfarm/data/mappers/payment/PaymentOrderFrequencyMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/payment/PaymentOrderPaymentMethodMapper;Lcom/moneyfarm/data/mappers/payment/PaymentOrderFrequencyMapper;)V", "mapFrom", "", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CreatePaymentOrderRequestMapper implements Mapper<CreatePaymentOrderRequest, CreatePaymentOrderRequestEntity> {
    private final PaymentOrderFrequencyMapper paymentOrderFrequencyMapper;
    private final PaymentOrderPaymentMethodMapper paymentOrderPaymentMethodMapper;

    public CreatePaymentOrderRequestMapper(PaymentOrderPaymentMethodMapper paymentOrderPaymentMethodMapper, PaymentOrderFrequencyMapper paymentOrderFrequencyMapper) {
        Intrinsics.checkNotNullParameter(paymentOrderPaymentMethodMapper, "paymentOrderPaymentMethodMapper");
        Intrinsics.checkNotNullParameter(paymentOrderFrequencyMapper, "paymentOrderFrequencyMapper");
        this.paymentOrderPaymentMethodMapper = paymentOrderPaymentMethodMapper;
        this.paymentOrderFrequencyMapper = paymentOrderFrequencyMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapFrom(CreatePaymentOrderRequest from) {
        Intrinsics.checkNotNullParameter(from, "from");
        throw new UnsupportedMapperSideException();
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public CreatePaymentOrderRequest mapTo(CreatePaymentOrderRequestEntity to) {
        PaymentOrderDestination paymentOrderDestination;
        Intrinsics.checkNotNullParameter(to, "to");
        PaymentOrderPaymentMethod mapTo = this.paymentOrderPaymentMethodMapper.mapTo(to.getPaymentMethod());
        PaymentOrderFrequency mapTo2 = this.paymentOrderFrequencyMapper.mapTo(to.getFrequency());
        BigDecimal amount = to.getAmount();
        PaymentOrderDestinationEntity destination = to.getDestination();
        if (destination instanceof PaymentOrderDestinationEntity.Portfolio) {
            paymentOrderDestination = new PaymentOrderDestination(((PaymentOrderDestinationEntity.Portfolio) destination).m11237unboximpl(), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
        } else {
            if (!(destination instanceof PaymentOrderDestinationEntity.Account)) {
                throw new NoWhenBranchMatchedException();
            }
            paymentOrderDestination = new PaymentOrderDestination((String) null, ((PaymentOrderDestinationEntity.Account) destination).m11230unboximpl(), (Boolean) null, 5, (DefaultConstructorMarker) null);
        }
        return new CreatePaymentOrderRequest(mapTo, mapTo2, amount, paymentOrderDestination);
    }
}
