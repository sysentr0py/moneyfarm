package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.PortfolioDisinvestmentRequest;
import com.moneyfarm.data.utils.MfDateUtils;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioDisinvestmentRequestMapper.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/PortfolioDisinvestmentRequestMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;", "statusMapper", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioDisinvestmentRequestStatusMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/portfolio/PortfolioDisinvestmentRequestStatusMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioDisinvestmentRequestMapper implements Mapper<PortfolioDisinvestmentRequest, PortfolioDisinvestmentRequestEntity> {
    private final PortfolioDisinvestmentRequestStatusMapper statusMapper;

    public PortfolioDisinvestmentRequestMapper(PortfolioDisinvestmentRequestStatusMapper statusMapper) {
        Intrinsics.checkNotNullParameter(statusMapper, "statusMapper");
        this.statusMapper = statusMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioDisinvestmentRequestEntity mapFrom(PortfolioDisinvestmentRequest from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        Long parseServerTimestampToLong = MfDateUtils.INSTANCE.parseServerTimestampToLong(from.getCreatedAt());
        if (parseServerTimestampToLong == null) {
            throw new IllegalStateException("Is not possible to parse the date");
        }
        long longValue = parseServerTimestampToLong.longValue();
        Long parseServerTimestampToLong2 = MfDateUtils.INSTANCE.parseServerTimestampToLong(from.getCreatedAt());
        if (parseServerTimestampToLong2 == null) {
            throw new IllegalStateException("Is not possible to parse the date");
        }
        long longValue2 = parseServerTimestampToLong2.longValue();
        String reason = from.getReason();
        PortfolioDisinvestmentRequestEntity.Status mapFrom = this.statusMapper.mapFrom(from.getStatus());
        if (from.isLiquidation()) {
            return new PortfolioDisinvestmentRequestEntity.Liquidation(id, longValue, longValue2, mapFrom, reason);
        }
        Number amount = from.getAmount();
        Intrinsics.checkNotNull(amount);
        return new PortfolioDisinvestmentRequestEntity.Partial(id, longValue, longValue2, mapFrom, reason, amount);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioDisinvestmentRequest mapTo(PortfolioDisinvestmentRequestEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("Not supported");
    }
}
