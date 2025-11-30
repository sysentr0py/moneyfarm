package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.legacy.Asset;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: VMPortfolioOverview.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\n\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u0007J\r\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0002\u0010\"J\r\u0010#\u001a\u0004\u0018\u00010!¢\u0006\u0002\u0010\"J\u0006\u0010$\u001a\u00020%R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR,\u0010\u0013\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00150\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR!\u0010\u001b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00150\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioOverview;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;Lcom/moneyfarm/core/Datamanager;)V", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "initValidator", "Lkotlin/Function0;", "", "mAssetAllocationLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/moneyfarm/data/legacy/Asset;", "getMAssetAllocationLiveData$annotations", "()V", "getMAssetAllocationLiveData", "()Landroidx/lifecycle/MutableLiveData;", "assetAllocationLiveData", "Landroidx/lifecycle/LiveData;", "getAssetAllocationLiveData", "()Landroidx/lifecycle/LiveData;", "getAssetAllocationUrl", "getOneTimePersonal", "", "()Ljava/lang/Double;", "getMonthlyPersonal", "fetchAssetAllocation", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMPortfolioOverview extends VMComponent {
    public static final int $stable = 8;
    private final Datamanager datamanager;
    private final MutableLiveData<Asset[]> mAssetAllocationLiveData;

    public static /* synthetic */ void getMAssetAllocationLiveData$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$0() {
        return true;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioOverview$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$0;
                initValidator$lambda$0 = VMPortfolioOverview.initValidator$lambda$0();
                return Boolean.valueOf(initValidator$lambda$0);
            }
        };
    }

    public final Datamanager getDatamanager() {
        return this.datamanager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPortfolioOverview(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager, Datamanager datamanager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        this.datamanager = datamanager;
        setValidator(initValidator());
        this.mAssetAllocationLiveData = new MutableLiveData<>();
    }

    public final MutableLiveData<Asset[]> getMAssetAllocationLiveData() {
        return this.mAssetAllocationLiveData;
    }

    public final LiveData<Asset[]> getAssetAllocationLiveData() {
        return this.mAssetAllocationLiveData;
    }

    public final String getAssetAllocationUrl() {
        Object param = getParam("assetAllocationUrl");
        if (param instanceof String) {
            return (String) param;
        }
        return null;
    }

    public final Double getOneTimePersonal() {
        Object param = getParam("oneTimePersonal");
        Number number = param instanceof Number ? (Number) param : null;
        if (number != null) {
            return Double.valueOf(number.doubleValue());
        }
        return null;
    }

    public final Double getMonthlyPersonal() {
        Object param = getParam("monthlyPersonal");
        Number number = param instanceof Number ? (Number) param : null;
        if (number != null) {
            return Double.valueOf(number.doubleValue());
        }
        return null;
    }

    public final void fetchAssetAllocation() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPortfolioOverview$fetchAssetAllocation$1(this, null), 3, null);
    }
}
