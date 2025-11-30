package com.moneyfarm.data.mappers.payment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.RecurringPayment;
import com.moneyfarm.data.p002enum.LegacyPaymentMethod;
import com.moneyfarm.domain.entities.payment.LegacyPaymentMethodEntity;
import com.moneyfarm.domain.entities.payment.RecurringPaymentEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringContributionMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/payment/RecurringContributionMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/legacy/RecurringPayment;", "Lcom/moneyfarm/domain/entities/payment/RecurringPaymentEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class RecurringContributionMapper implements Mapper<RecurringPayment, RecurringPaymentEntity> {

    /* compiled from: RecurringContributionMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LegacyPaymentMethod.values().length];
            try {
                iArr[LegacyPaymentMethod.CASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LegacyPaymentMethod.DIRECT_DEBIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LegacyPaymentMethod.ISA_TRANSFER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LegacyPaymentMethod.WIRE_TRANSFER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LegacyPaymentMethod.PSD2.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public RecurringPaymentEntity mapFrom(RecurringPayment from) {
        String from2;
        String to;
        LegacyPaymentMethodEntity legacyPaymentMethodEntity;
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        if (id == null || (from2 = from.getFrom()) == null || (to = from.getTo()) == null) {
            return null;
        }
        LegacyPaymentMethod paymentMethod = from.getPaymentMethod();
        int i = paymentMethod == null ? -1 : WhenMappings.$EnumSwitchMapping$0[paymentMethod.ordinal()];
        if (i == 1) {
            legacyPaymentMethodEntity = LegacyPaymentMethodEntity.Cash;
        } else if (i == 2) {
            legacyPaymentMethodEntity = LegacyPaymentMethodEntity.DirectDebit;
        } else if (i == 3) {
            legacyPaymentMethodEntity = LegacyPaymentMethodEntity.IsaTransfer;
        } else if (i == 4) {
            legacyPaymentMethodEntity = LegacyPaymentMethodEntity.WireTransfer;
        } else if (i == 5) {
            legacyPaymentMethodEntity = LegacyPaymentMethodEntity.PSD2;
        } else {
            throw new IllegalStateException("Payment method not supported");
        }
        return new RecurringPaymentEntity(id, legacyPaymentMethodEntity, from.getPaymentDay(), from.getAmount(), from2, to, from.getPortfolioId());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public RecurringPayment mapTo(RecurringPaymentEntity to) {
        throw new IllegalStateException("Not supported yet");
    }
}
