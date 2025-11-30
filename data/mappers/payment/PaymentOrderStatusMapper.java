package com.moneyfarm.data.mappers.payment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.payment.PaymentOrderStatus;
import com.moneyfarm.domain.entities.payment.PaymentOrderStatusEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentOrderStatusMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/payment/PaymentOrderStatusMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrderStatus;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderStatusEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PaymentOrderStatusMapper implements Mapper<PaymentOrderStatus, PaymentOrderStatusEntity> {

    /* compiled from: PaymentOrderStatusMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PaymentOrderStatus.values().length];
            try {
                iArr[PaymentOrderStatus.Draft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentOrderStatus.Authorised.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaymentOrderStatus.Confirmed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaymentOrderStatus.Accepted.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PaymentOrderStatus.Completed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PaymentOrderStatus.Cancelled.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PaymentOrderStatusEntity.values().length];
            try {
                iArr2[PaymentOrderStatusEntity.Draft.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PaymentOrderStatusEntity.Authorised.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PaymentOrderStatusEntity.Confirmed.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[PaymentOrderStatusEntity.Accepted.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[PaymentOrderStatusEntity.Completed.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[PaymentOrderStatusEntity.Cancelled.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PaymentOrderStatusEntity mapFrom(PaymentOrderStatus from) {
        Intrinsics.checkNotNullParameter(from, "from");
        switch (WhenMappings.$EnumSwitchMapping$0[from.ordinal()]) {
            case 1:
                return PaymentOrderStatusEntity.Draft;
            case 2:
                return PaymentOrderStatusEntity.Authorised;
            case 3:
                return PaymentOrderStatusEntity.Confirmed;
            case 4:
                return PaymentOrderStatusEntity.Accepted;
            case 5:
                return PaymentOrderStatusEntity.Completed;
            case 6:
                return PaymentOrderStatusEntity.Cancelled;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PaymentOrderStatus mapTo(PaymentOrderStatusEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        switch (WhenMappings.$EnumSwitchMapping$1[to.ordinal()]) {
            case 1:
                return PaymentOrderStatus.Draft;
            case 2:
                return PaymentOrderStatus.Authorised;
            case 3:
                return PaymentOrderStatus.Confirmed;
            case 4:
                return PaymentOrderStatus.Accepted;
            case 5:
                return PaymentOrderStatus.Completed;
            case 6:
                return PaymentOrderStatus.Cancelled;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
