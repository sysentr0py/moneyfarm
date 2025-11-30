package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.PortfolioApplicationRequest;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationRequestEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PortfolioApplicationRequestMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/PortfolioApplicationRequestMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationRequestEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioApplicationRequestMapper implements Mapper<PortfolioApplicationRequest, PortfolioApplicationRequestEntity> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioApplicationRequestEntity mapFrom(PortfolioApplicationRequest from) {
        PortfolioApplicationEntity.OrderType orderType;
        PortfolioApplicationEntity.TargetType targetType;
        PortfolioApplicationRequest.InitialOrder initialOrder;
        PortfolioApplicationRequest.Target target;
        PortfolioApplicationRequest.InitialOrder initialOrder2;
        PortfolioApplicationRequest.Target target2;
        String type;
        PortfolioApplicationEntity.TargetType targetType2;
        PortfolioApplicationRequest.InitialOrder initialOrder3;
        String cadence;
        PortfolioApplicationEntity.OrderType orderType2;
        Intrinsics.checkNotNullParameter(from, "from");
        String portfolioName = from.getPortfolioName();
        String id = from.getProduct().getId();
        PortfolioApplicationRequest.DetailsRequest details = from.getProduct().getDetails();
        String str = null;
        Boolean isTransfer = details != null ? details.isTransfer() : null;
        PortfolioApplicationRequest.DetailsRequest details2 = from.getProduct().getDetails();
        Boolean isFindCheckTransfer = details2 != null ? details2.isFindCheckTransfer() : null;
        PortfolioApplicationRequest.DetailsRequest details3 = from.getProduct().getDetails();
        int i = 0;
        if (details3 == null || (initialOrder3 = details3.getInitialOrder()) == null || (cadence = initialOrder3.getCadence()) == null) {
            orderType = null;
        } else {
            PortfolioApplicationEntity.OrderType[] values = PortfolioApplicationEntity.OrderType.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    orderType2 = null;
                    break;
                }
                orderType2 = values[i2];
                PortfolioApplicationEntity.OrderType orderType3 = orderType2;
                if (cadence != null && StringsKt.equals(cadence, orderType3.getKey(), true)) {
                    break;
                }
                i2++;
            }
            orderType = orderType2;
        }
        PortfolioApplicationRequest.DetailsRequest details4 = from.getProduct().getDetails();
        if (details4 == null || (initialOrder2 = details4.getInitialOrder()) == null || (target2 = initialOrder2.getTarget()) == null || (type = target2.getType()) == null) {
            targetType = null;
        } else {
            PortfolioApplicationEntity.TargetType[] values2 = PortfolioApplicationEntity.TargetType.values();
            int length2 = values2.length;
            while (true) {
                if (i >= length2) {
                    targetType2 = null;
                    break;
                }
                targetType2 = values2[i];
                PortfolioApplicationEntity.TargetType targetType3 = targetType2;
                if (type != null && StringsKt.equals(type, targetType3.getKey(), true)) {
                    break;
                }
                i++;
            }
            targetType = targetType2;
        }
        PortfolioApplicationRequest.DetailsRequest details5 = from.getProduct().getDetails();
        if (details5 != null && (initialOrder = details5.getInitialOrder()) != null && (target = initialOrder.getTarget()) != null) {
            str = target.getValue();
        }
        return new PortfolioApplicationRequestEntity(portfolioName, id, isTransfer, isFindCheckTransfer, str, targetType, orderType);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioApplicationRequest mapTo(PortfolioApplicationRequestEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        String portfolioName = to.getPortfolioName();
        String product = to.getProduct();
        Boolean isTransfer = to.isTransfer();
        Boolean isFindCheckTransfer = to.isFindCheckTransfer();
        PortfolioApplicationEntity.OrderType initialOrderType = to.getInitialOrderType();
        PortfolioApplicationRequest.InitialOrder initialOrder = null;
        if (initialOrderType != null) {
            String key = initialOrderType.getKey();
            String initialOrderTarget = to.getInitialOrderTarget();
            initialOrder = new PortfolioApplicationRequest.InitialOrder(key, initialOrderTarget != null ? new PortfolioApplicationRequest.Target(initialOrderType.getKey(), initialOrderTarget) : null);
        }
        return new PortfolioApplicationRequest(portfolioName, new PortfolioApplicationRequest.ProductRequest(product, new PortfolioApplicationRequest.DetailsRequest(isTransfer, isFindCheckTransfer, initialOrder)));
    }
}
