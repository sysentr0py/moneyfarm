package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.trading.MissingResource;
import com.moneyfarm.data.publicApi.trading.TradingOrderDetail;
import com.moneyfarm.domain.entities.trading.TradingOrderDetailEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingOrderMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/TradingOrderDetailMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail;", "Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
final class TradingOrderDetailMapper implements Mapper<TradingOrderDetail, TradingOrderDetailEntity> {

    /* compiled from: TradingOrderMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[MissingResource.values().length];
            try {
                iArr[MissingResource.EX_ANTE_REPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TradingOrderDetail.AccruedInterest.Type.values().length];
            try {
                iArr2[TradingOrderDetail.AccruedInterest.Type.Loss.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[TradingOrderDetail.AccruedInterest.Type.Gain.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public TradingOrderDetailEntity mapFrom(TradingOrderDetail from) {
        ArrayList emptyList;
        TradingOrderDetailEntity.AccruedInterest.Type type;
        TradingOrderDetailEntity.MissingResource missingResource;
        Intrinsics.checkNotNullParameter(from, "from");
        double filledAmount = from.getFilledAmount();
        double filledQuantity = from.getFilledQuantity();
        Double filledPrice = from.getFilledPrice();
        String filledDate = from.getFilledDate();
        String settlementDate = from.getSettlementDate();
        String rejectionReason = from.getRejectionReason();
        List<MissingResource> missingResources = from.getMissingResources();
        TradingOrderDetailEntity.AccruedInterest accruedInterest = null;
        if (missingResources == null) {
            emptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (MissingResource missingResource2 : missingResources) {
                int i = missingResource2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[missingResource2.ordinal()];
                if (i == -1) {
                    missingResource = null;
                } else {
                    if (i != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    missingResource = TradingOrderDetailEntity.MissingResource.EX_ANTE_REPORT;
                }
                if (missingResource != null) {
                    arrayList.add(missingResource);
                }
            }
            emptyList = arrayList;
        }
        TradingOrderDetail.AccruedInterest accruedInterest2 = from.getAccruedInterest();
        if (accruedInterest2 != null) {
            BigDecimal amount = accruedInterest2.getAmount();
            int i2 = WhenMappings.$EnumSwitchMapping$1[accruedInterest2.getType().ordinal()];
            if (i2 == 1) {
                type = TradingOrderDetailEntity.AccruedInterest.Type.Loss;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                type = TradingOrderDetailEntity.AccruedInterest.Type.Gain;
            }
            accruedInterest = new TradingOrderDetailEntity.AccruedInterest(amount, type);
        }
        return new TradingOrderDetailEntity(filledAmount, filledQuantity, filledPrice, filledDate, settlementDate, rejectionReason, emptyList, accruedInterest);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public TradingOrderDetail mapTo(TradingOrderDetailEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalArgumentException("This mapping is not supported");
    }
}
