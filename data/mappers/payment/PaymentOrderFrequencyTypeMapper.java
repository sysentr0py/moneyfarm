package com.moneyfarm.data.mappers.payment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.payment.PaymentOrderFrequencyType;
import com.moneyfarm.domain.entities.payment.PaymentOrderFrequencyTypeEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentOrderFrequencyTypeMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/payment/PaymentOrderFrequencyTypeMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrderFrequencyType;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderFrequencyTypeEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PaymentOrderFrequencyTypeMapper implements Mapper<PaymentOrderFrequencyType, PaymentOrderFrequencyTypeEntity> {

    /* compiled from: PaymentOrderFrequencyTypeMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PaymentOrderFrequencyType.values().length];
            try {
                iArr[PaymentOrderFrequencyType.Monthly.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentOrderFrequencyType.OneOff.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PaymentOrderFrequencyTypeEntity.values().length];
            try {
                iArr2[PaymentOrderFrequencyTypeEntity.Monthly.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PaymentOrderFrequencyTypeEntity.OneOff.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PaymentOrderFrequencyTypeEntity mapFrom(PaymentOrderFrequencyType from) {
        Intrinsics.checkNotNullParameter(from, "from");
        int i = WhenMappings.$EnumSwitchMapping$0[from.ordinal()];
        if (i == 1) {
            return PaymentOrderFrequencyTypeEntity.Monthly;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return PaymentOrderFrequencyTypeEntity.OneOff;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PaymentOrderFrequencyType mapTo(PaymentOrderFrequencyTypeEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        int i = WhenMappings.$EnumSwitchMapping$1[to.ordinal()];
        if (i == 1) {
            return PaymentOrderFrequencyType.Monthly;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return PaymentOrderFrequencyType.OneOff;
    }
}
