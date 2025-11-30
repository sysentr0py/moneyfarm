package com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: LifeInsuranceQuestionnaireConfirmViewModel.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/questionnaire/LifeInsuranceQuestionnaireConfirmViewModel;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "arguments", "Landroid/os/Bundle;", "lifeInsuranceRepository", "Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "", "getLifeInsuranceId", "()Ljava/lang/String;", "_checkedFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "checkedFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getCheckedFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "toggleCheckbox", "", "markAsFilled", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceQuestionnaireConfirmViewModel extends AbsLifeInsuranceStepViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<Boolean> _checkedFlow;
    private final String lifeInsuranceId;
    private final LifeInsuranceRepository lifeInsuranceRepository;
    private final Trackers trackers;

    public LifeInsuranceQuestionnaireConfirmViewModel(Bundle bundle, LifeInsuranceRepository lifeInsuranceRepository, Trackers trackers) {
        String string;
        Intrinsics.checkNotNullParameter(lifeInsuranceRepository, "lifeInsuranceRepository");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.lifeInsuranceRepository = lifeInsuranceRepository;
        this.trackers = trackers;
        if (bundle == null || (string = bundle.getString(LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID)) == null) {
            throw new IllegalArgumentException();
        }
        this.lifeInsuranceId = string;
        this._checkedFlow = StateFlowKt.MutableStateFlow(false);
    }

    public final String getLifeInsuranceId() {
        return this.lifeInsuranceId;
    }

    public final StateFlow<Boolean> getCheckedFlow() {
        return FlowKt.asStateFlow(this._checkedFlow);
    }

    public final void toggleCheckbox() {
        MutableStateFlow<Boolean> mutableStateFlow = this._checkedFlow;
        do {
        } while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), Boolean.valueOf(!r1.booleanValue())));
    }

    public final void markAsFilled() {
        updateLifeInsuranceWith(new LifeInsuranceQuestionnaireConfirmViewModel$markAsFilled$1(this, null));
    }
}
