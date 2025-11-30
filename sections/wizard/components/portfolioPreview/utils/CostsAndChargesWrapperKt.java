package com.moneyfarm.sections.wizard.components.portfolioPreview.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsCostsAndChargesEntity;
import com.moneyfarm.i18n.MfStringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CostsAndChargesWrapper.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0004\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0004¨\u0006\u0005"}, d2 = {"yearlyPercentage", "", "", "monthlyAmount", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsCostsAndChargesEntity$Item;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class CostsAndChargesWrapperKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String yearlyPercentage(double d) {
        return MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(d), false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String monthlyAmount(double d) {
        return MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d / 12, false, false, (String) null, false, 30, (Object) null);
    }

    public static final String yearlyPercentage(PortfolioRecommendationsCostsAndChargesEntity.Item item) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        return yearlyPercentage(item.getPercentage().doubleValue());
    }

    public static final String monthlyAmount(PortfolioRecommendationsCostsAndChargesEntity.Item item) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        return monthlyAmount(item.getAmount().doubleValue());
    }
}
