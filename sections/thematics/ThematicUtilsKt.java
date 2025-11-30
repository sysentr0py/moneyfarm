package com.moneyfarm.sections.thematics;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicUtils.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"portfolioValue", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;", "getPortfolioValue", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;)D", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicUtilsKt {
    public static final double getPortfolioValue(PortfolioEntity portfolioEntity) {
        Intrinsics.checkNotNullParameter(portfolioEntity, "<this>");
        return Math.max(portfolioEntity.getMarketValue().doubleValue(), portfolioEntity.getNetContribution().doubleValue());
    }
}
