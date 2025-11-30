package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.trading.TradingOrderCancelStatus;
import com.moneyfarm.domain.entities.trading.CancellationRequestUser;
import com.moneyfarm.domain.entities.trading.TradingCancellationStatus;
import com.moneyfarm.domain.entities.trading.TradingOrderStatusCancelEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TradingOrderMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/TradingOrderCancelStatusMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderCancelStatus;", "Lcom/moneyfarm/domain/entities/trading/TradingOrderStatusCancelEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingOrderCancelStatusMapper implements Mapper<TradingOrderCancelStatus, TradingOrderStatusCancelEntity> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public TradingOrderStatusCancelEntity mapFrom(TradingOrderCancelStatus from) {
        CancellationRequestUser cancellationRequestUser;
        TradingCancellationStatus tradingCancellationStatus;
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        String status = from.getStatus();
        TradingCancellationStatus[] values = TradingCancellationStatus.values();
        int length = values.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            cancellationRequestUser = null;
            if (i2 >= length) {
                tradingCancellationStatus = null;
                break;
            }
            tradingCancellationStatus = values[i2];
            TradingCancellationStatus tradingCancellationStatus2 = tradingCancellationStatus;
            if (status != null && StringsKt.equals(status, tradingCancellationStatus2.getKey(), true)) {
                break;
            }
            i2++;
        }
        TradingCancellationStatus tradingCancellationStatus3 = tradingCancellationStatus;
        if (tradingCancellationStatus3 == null) {
            tradingCancellationStatus3 = TradingCancellationStatus.Unknown;
        }
        String requestedBy = from.getRequestedBy();
        CancellationRequestUser[] values2 = CancellationRequestUser.values();
        int length2 = values2.length;
        while (true) {
            if (i >= length2) {
                break;
            }
            CancellationRequestUser cancellationRequestUser2 = values2[i];
            CancellationRequestUser cancellationRequestUser3 = cancellationRequestUser2;
            if (requestedBy != null && StringsKt.equals(requestedBy, cancellationRequestUser3.getKey(), true)) {
                cancellationRequestUser = cancellationRequestUser2;
                break;
            }
            i++;
        }
        CancellationRequestUser cancellationRequestUser4 = cancellationRequestUser;
        if (cancellationRequestUser4 == null) {
            cancellationRequestUser4 = CancellationRequestUser.Unknown;
        }
        return new TradingOrderStatusCancelEntity(id, tradingCancellationStatus3, cancellationRequestUser4);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public TradingOrderCancelStatus mapTo(TradingOrderStatusCancelEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalArgumentException("This mapping is not supported");
    }
}
