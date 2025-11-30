package com.moneyfarm.data.mappers.payment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.payment.PaymentMethodType;
import com.moneyfarm.data.publicApi.payment.PaymentOrderPaymentMethod;
import com.moneyfarm.data.publicApi.payment.PaymentOrderPaymentMethodDetails;
import com.moneyfarm.domain.entities.payment.PaymentMethodTypeEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderPaymentMethodDetailsEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderPaymentMethodEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentOrderPaymentMethodMapper.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/mappers/payment/PaymentOrderPaymentMethodMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrderPaymentMethod;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodEntity;", "paymentMethodTypeMapper", "Lcom/moneyfarm/data/mappers/payment/PaymentMethodTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/payment/PaymentMethodTypeMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PaymentOrderPaymentMethodMapper implements Mapper<PaymentOrderPaymentMethod, PaymentOrderPaymentMethodEntity> {
    private final PaymentMethodTypeMapper paymentMethodTypeMapper;

    /* compiled from: PaymentOrderPaymentMethodMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PaymentMethodType.values().length];
            try {
                iArr[PaymentMethodType.DirectDebit.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentMethodType.Psd2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaymentMethodType.BankTransfer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaymentMethodType.ThirdPartyDirectDebit.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PaymentOrderPaymentMethodMapper(PaymentMethodTypeMapper paymentMethodTypeMapper) {
        Intrinsics.checkNotNullParameter(paymentMethodTypeMapper, "paymentMethodTypeMapper");
        this.paymentMethodTypeMapper = paymentMethodTypeMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PaymentOrderPaymentMethodEntity mapFrom(PaymentOrderPaymentMethod from) {
        PaymentOrderPaymentMethodDetailsEntity.DirectDebit directDebit;
        Intrinsics.checkNotNullParameter(from, "from");
        PaymentMethodTypeEntity mapFrom = this.paymentMethodTypeMapper.mapFrom(from.getType());
        int i = WhenMappings.$EnumSwitchMapping$0[from.getType().ordinal()];
        if (i == 1) {
            String bankAccountId = from.getDetails().getBankAccountId();
            String directDebitMandateId = from.getDetails().getDirectDebitMandateId();
            if (directDebitMandateId != null) {
                directDebit = new PaymentOrderPaymentMethodDetailsEntity.DirectDebit(bankAccountId, directDebitMandateId);
            } else {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        } else if (i == 2) {
            String bankAccountId2 = from.getDetails().getBankAccountId();
            String authorisationUrl = from.getDetails().getAuthorisationUrl();
            if (authorisationUrl != null) {
                directDebit = new PaymentOrderPaymentMethodDetailsEntity.Psd2(bankAccountId2, authorisationUrl);
            } else {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        } else if (i == 3) {
            String bankAccountId3 = from.getDetails().getBankAccountId();
            String paymentReference = from.getDetails().getPaymentReference();
            if (paymentReference != null) {
                directDebit = new PaymentOrderPaymentMethodDetailsEntity.BankTransfer(bankAccountId3, paymentReference);
            } else {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            directDebit = new PaymentOrderPaymentMethodDetailsEntity.ThirdPartyDirectDebit(from.getDetails().getBankAccountId());
        }
        return new PaymentOrderPaymentMethodEntity(mapFrom, directDebit);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PaymentOrderPaymentMethod mapTo(PaymentOrderPaymentMethodEntity to) {
        PaymentOrderPaymentMethodDetails paymentOrderPaymentMethodDetails;
        Intrinsics.checkNotNullParameter(to, "to");
        PaymentMethodType mapTo = this.paymentMethodTypeMapper.mapTo(to.getType());
        PaymentOrderPaymentMethodDetailsEntity details = to.getDetails();
        if (details instanceof PaymentOrderPaymentMethodDetailsEntity.BankTransfer) {
            PaymentOrderPaymentMethodDetailsEntity.BankTransfer bankTransfer = (PaymentOrderPaymentMethodDetailsEntity.BankTransfer) details;
            paymentOrderPaymentMethodDetails = new PaymentOrderPaymentMethodDetails(bankTransfer.getBankAccountId(), bankTransfer.getPaymentReference(), (String) null, (String) null, 12, (DefaultConstructorMarker) null);
        } else if (details instanceof PaymentOrderPaymentMethodDetailsEntity.DirectDebit) {
            PaymentOrderPaymentMethodDetailsEntity.DirectDebit directDebit = (PaymentOrderPaymentMethodDetailsEntity.DirectDebit) details;
            paymentOrderPaymentMethodDetails = new PaymentOrderPaymentMethodDetails(directDebit.getBankAccountId(), (String) null, (String) null, directDebit.getDirectDebitMandateId(), 6, (DefaultConstructorMarker) null);
        } else if (details instanceof PaymentOrderPaymentMethodDetailsEntity.Psd2) {
            PaymentOrderPaymentMethodDetailsEntity.Psd2 psd2 = (PaymentOrderPaymentMethodDetailsEntity.Psd2) details;
            paymentOrderPaymentMethodDetails = new PaymentOrderPaymentMethodDetails(psd2.getBankAccountId(), (String) null, psd2.getAuthorisationUrl(), (String) null, 10, (DefaultConstructorMarker) null);
        } else {
            if (!(details instanceof PaymentOrderPaymentMethodDetailsEntity.ThirdPartyDirectDebit)) {
                throw new NoWhenBranchMatchedException();
            }
            paymentOrderPaymentMethodDetails = new PaymentOrderPaymentMethodDetails(((PaymentOrderPaymentMethodDetailsEntity.ThirdPartyDirectDebit) details).getBankAccountId(), (String) null, (String) null, (String) null, 14, (DefaultConstructorMarker) null);
        }
        return new PaymentOrderPaymentMethod(mapTo, paymentOrderPaymentMethodDetails);
    }
}
