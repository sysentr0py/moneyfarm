package com.moneyfarm.sections.wizard.viewmodels.components;

import android.os.Handler;
import android.os.Looper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.kaleyra.socket_io.engineio.client.transports.Polling;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: VMContractSignature.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\b\u0010#\u001a\u00020\u001eH\u0007J\b\u0010$\u001a\u00020\u001eH\u0007J\u0006\u0010%\u001a\u00020\u001eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u0018R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001c¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMContractSignature;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;Lcom/moneyfarm/core/Datamanager;)V", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "initValidator", "Lkotlin/Function0;", "", "mUrlLiveData", "Landroidx/lifecycle/MutableLiveData;", "getMUrlLiveData$annotations", "()V", "getMUrlLiveData", "()Landroidx/lifecycle/MutableLiveData;", "urlLiveData", "Landroidx/lifecycle/LiveData;", "getUrlLiveData", "()Landroidx/lifecycle/LiveData;", "mDocumentStateLiveData", "", "getMDocumentStateLiveData$annotations", "getMDocumentStateLiveData", "documentStateLiveData", "getDocumentStateLiveData", "getUrl", "continuePolling", Polling.EVENT_POLL, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMContractSignature extends VMComponent {
    public static final int $stable = 8;
    private final Datamanager datamanager;
    private final MutableLiveData<Unit> mDocumentStateLiveData;
    private final MutableLiveData<String> mUrlLiveData;

    public static /* synthetic */ void getMDocumentStateLiveData$annotations() {
    }

    public static /* synthetic */ void getMUrlLiveData$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$0() {
        return true;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMContractSignature$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$0;
                initValidator$lambda$0 = VMContractSignature.initValidator$lambda$0();
                return Boolean.valueOf(initValidator$lambda$0);
            }
        };
    }

    public final Datamanager getDatamanager() {
        return this.datamanager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMContractSignature(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager, Datamanager datamanager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        this.datamanager = datamanager;
        setValidator(initValidator());
        this.mUrlLiveData = new MutableLiveData<>();
        this.mDocumentStateLiveData = new MutableLiveData<>();
    }

    public final MutableLiveData<String> getMUrlLiveData() {
        return this.mUrlLiveData;
    }

    public final LiveData<String> getUrlLiveData() {
        return this.mUrlLiveData;
    }

    public final MutableLiveData<Unit> getMDocumentStateLiveData() {
        return this.mDocumentStateLiveData;
    }

    public final LiveData<Unit> getDocumentStateLiveData() {
        return this.mDocumentStateLiveData;
    }

    public final void getUrl() {
        if (this.mUrlLiveData.getValue() != null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMContractSignature$getUrl$1(this, null), 3, null);
    }

    public final void continuePolling() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMContractSignature$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                VMContractSignature.continuePolling$lambda$1(VMContractSignature.this);
            }
        }, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void continuePolling$lambda$1(VMContractSignature vMContractSignature) {
        if (vMContractSignature.mUrlLiveData.hasObservers() || vMContractSignature.mDocumentStateLiveData.hasObservers()) {
            vMContractSignature.poll();
        }
    }

    public final void poll() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMContractSignature$poll$1(this, null), 3, null);
    }
}
