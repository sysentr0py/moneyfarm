package com.moneyfarm.sections.suitability.assessment;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentIntent;
import com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: SuitabilityAssessmentViewModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentViewModel;", "Landroidx/lifecycle/ViewModel;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "onIntent", "", "intent", "Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentIntent;", "loadAccessData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SuitabilityAssessmentViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<SuitabilityAssessmentState> _state;
    private final Datamanager dataManager;
    private final StateFlow<SuitabilityAssessmentState> state;
    private final UserDataSource userDataSource;

    public SuitabilityAssessmentViewModel(Datamanager dataManager, UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.dataManager = dataManager;
        this.userDataSource = userDataSource;
        MutableStateFlow<SuitabilityAssessmentState> MutableStateFlow = StateFlowKt.MutableStateFlow(SuitabilityAssessmentState.Loading.INSTANCE);
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
        loadAccessData();
    }

    public final StateFlow<SuitabilityAssessmentState> getState() {
        return this.state;
    }

    public final void onIntent(SuitabilityAssessmentIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent, SuitabilityAssessmentIntent.TryAgain.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SuitabilityAssessmentViewModel$onIntent$1(this, null), 3, null);
            loadAccessData();
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void loadAccessData() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SuitabilityAssessmentViewModel$loadAccessData$1(this, null), 3, null);
    }
}
