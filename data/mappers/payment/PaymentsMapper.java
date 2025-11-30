package com.moneyfarm.data.mappers.payment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.Payment;
import com.moneyfarm.domain.entities.payment.PaymentEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentsMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/payment/PaymentsMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/legacy/Payment;", "Lcom/moneyfarm/domain/entities/payment/PaymentEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PaymentsMapper implements Mapper<Payment, PaymentEntity> {

    /* compiled from: PaymentsMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Payment.Frequency.values().length];
            try {
                iArr[Payment.Frequency.OneTime.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Payment.Frequency.Monthly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Payment.Status.values().length];
            try {
                iArr2[Payment.Status.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Payment.Status.Paid.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Payment.Status.Rejected.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Payment.Status.Draft.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Payment.Status.Clearing.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PaymentEntity mapFrom(Payment from) {
        PaymentEntity.Frequency frequency;
        PaymentEntity.Status status;
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        String portfolioId = from.getPortfolioId();
        BigDecimal amount = from.getAmount();
        int i = WhenMappings.$EnumSwitchMapping$0[from.getFrequency().ordinal()];
        if (i == 1) {
            frequency = PaymentEntity.Frequency.OneTime;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            frequency = PaymentEntity.Frequency.Monthly;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$1[from.getStatus().ordinal()];
        if (i2 == 1) {
            status = PaymentEntity.Status.Pending;
        } else if (i2 == 2) {
            status = PaymentEntity.Status.Paid;
        } else if (i2 == 3) {
            status = PaymentEntity.Status.Rejected;
        } else if (i2 == 4) {
            status = PaymentEntity.Status.Draft;
        } else {
            if (i2 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            status = PaymentEntity.Status.Clearing;
        }
        return new PaymentEntity(id, status, frequency, portfolioId, amount);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Payment mapTo(PaymentEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("Not implemented");
    }
}
