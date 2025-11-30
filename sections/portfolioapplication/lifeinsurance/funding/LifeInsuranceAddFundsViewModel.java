package com.moneyfarm.sections.portfolioapplication.lifeinsurance.funding;

import android.os.Build;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import java.io.Serializable;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceAddFundsViewModel.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/funding/LifeInsuranceAddFundsViewModel;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "arguments", "Landroid/os/Bundle;", "lifeInsuranceRepository", "Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "", "getLifeInsuranceId", "()Ljava/lang/String;", "bankTransferAmount", "Ljava/math/BigDecimal;", "getBankTransferAmount", "()Ljava/math/BigDecimal;", "markPaymentCreated", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceAddFundsViewModel extends AbsLifeInsuranceStepViewModel {
    public static final int $stable = 8;
    private final BigDecimal bankTransferAmount;
    private final String lifeInsuranceId;
    private final LifeInsuranceRepository lifeInsuranceRepository;
    private final Trackers trackers;

    public LifeInsuranceAddFundsViewModel(Bundle bundle, LifeInsuranceRepository lifeInsuranceRepository, Trackers trackers) {
        String string;
        Object obj;
        Intrinsics.checkNotNullParameter(lifeInsuranceRepository, "lifeInsuranceRepository");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.lifeInsuranceRepository = lifeInsuranceRepository;
        this.trackers = trackers;
        if (bundle == null || (string = bundle.getString(LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID)) == null) {
            throw new IllegalArgumentException();
        }
        this.lifeInsuranceId = string;
        if (Build.VERSION.SDK_INT >= 33) {
            obj = bundle.getSerializable(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, BigDecimal.class);
        } else {
            Object serializable = bundle.getSerializable(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT);
            obj = (Serializable) ((BigDecimal) (serializable instanceof BigDecimal ? serializable : null));
        }
        BigDecimal bigDecimal = (BigDecimal) obj;
        if (bigDecimal == null) {
            throw new IllegalArgumentException();
        }
        this.bankTransferAmount = bigDecimal;
    }

    public final String getLifeInsuranceId() {
        return this.lifeInsuranceId;
    }

    public final BigDecimal getBankTransferAmount() {
        return this.bankTransferAmount;
    }

    public final void markPaymentCreated() {
        updateLifeInsuranceWith(new LifeInsuranceAddFundsViewModel$markPaymentCreated$1(this, null));
    }
}
