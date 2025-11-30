package com.moneyfarm.core.interactors.thematics;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.PortfolioConstraintCreation;
import com.moneyfarm.domain.entities.PortfolioConstraintThresholdsAmountRange;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioConstraintCreationExt.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\" \u0010\u0002\u001a\u0004\u0018\u00010\u0003*\b\u0012\u0004\u0012\u00020\u00050\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"THEMATIC_THRESHOLD_TYPE", "", "thematicThreshold", "Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;", "getThematicThreshold", "([Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;)Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioConstraintCreationExtKt {
    private static final String THEMATIC_THRESHOLD_TYPE = "thematic";

    public static final PortfolioConstraintAmountRange getThematicThreshold(PortfolioConstraintCreation[] portfolioConstraintCreationArr) {
        PortfolioConstraintAmountRange portfolioConstraintAmountRange;
        PortfolioConstraintThresholdsAmountRange portfolioConstraintThresholdsAmountRange;
        Intrinsics.checkNotNullParameter(portfolioConstraintCreationArr, "<this>");
        int length = portfolioConstraintCreationArr.length;
        int i = 0;
        while (true) {
            portfolioConstraintAmountRange = null;
            if (i < length) {
                PortfolioConstraintThresholdsAmountRange[] thresholds = portfolioConstraintCreationArr[i].getThresholds();
                if (thresholds != null) {
                    int length2 = thresholds.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            portfolioConstraintThresholdsAmountRange = null;
                            break;
                        }
                        portfolioConstraintThresholdsAmountRange = thresholds[i2];
                        if (Intrinsics.areEqual(portfolioConstraintThresholdsAmountRange.getType(), "thematic")) {
                            break;
                        }
                        i2++;
                    }
                    if (portfolioConstraintThresholdsAmountRange != null) {
                        portfolioConstraintAmountRange = portfolioConstraintThresholdsAmountRange.getRange();
                    }
                }
                if (portfolioConstraintAmountRange != null) {
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return portfolioConstraintAmountRange;
    }
}
