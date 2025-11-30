package com.moneyfarm.sections.wizard.viewmodels.components;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.kaleyra.socket_io.engineio.client.transports.Polling;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: VMPipCreationFeedback.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001.B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\n\u0010)\u001a\u0004\u0018\u00010\u0003H\u0007J\b\u0010*\u001a\u00020+H\u0007J\b\u0010,\u001a\u00020+H\u0007J\u0006\u0010-\u001a\u00020+R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u0019R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001dR$\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\u0019R\u0019\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001b8F¢\u0006\u0006\u001a\u0004\b(\u0010\u001d¨\u0006/"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipCreationFeedback;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;Lcom/moneyfarm/core/Datamanager;)V", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "initValidator", "Lkotlin/Function0;", "", "mUIStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipCreationFeedback$PipCreationFeedbackUI;", "getMUIStateLiveData$annotations", "()V", "getMUIStateLiveData", "()Landroidx/lifecycle/MutableLiveData;", "uiLiveData", "Landroidx/lifecycle/LiveData;", "getUiLiveData", "()Landroidx/lifecycle/LiveData;", "mNavigationLiveData", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "getMNavigationLiveData$annotations", "getMNavigationLiveData", "navigationLiveData", "getNavigationLiveData", "mInvokeActionLiveData", "getMInvokeActionLiveData$annotations", "getMInvokeActionLiveData", "invokeActionLiveData", "getInvokeActionLiveData", "getOnCompleteActionId", "postFeedback", "", "continuePolling", Polling.EVENT_POLL, "PipCreationFeedbackUI", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMPipCreationFeedback extends VMComponent {
    public static final int $stable = 8;
    private final Datamanager datamanager;
    private final MutableLiveData<String> mInvokeActionLiveData;
    private final MutableLiveData<AppRoute.RouteTo> mNavigationLiveData;
    private final MutableLiveData<PipCreationFeedbackUI> mUIStateLiveData;

    public static /* synthetic */ void getMInvokeActionLiveData$annotations() {
    }

    public static /* synthetic */ void getMNavigationLiveData$annotations() {
    }

    public static /* synthetic */ void getMUIStateLiveData$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$0() {
        return true;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPipCreationFeedback$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$0;
                initValidator$lambda$0 = VMPipCreationFeedback.initValidator$lambda$0();
                return Boolean.valueOf(initValidator$lambda$0);
            }
        };
    }

    public final Datamanager getDatamanager() {
        return this.datamanager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPipCreationFeedback(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager, Datamanager datamanager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        this.datamanager = datamanager;
        setValidator(initValidator());
        this.mUIStateLiveData = new MutableLiveData<>();
        this.mNavigationLiveData = new MutableLiveData<>();
        this.mInvokeActionLiveData = new MutableLiveData<>();
    }

    /* compiled from: VMPipCreationFeedback.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0012\u0013\u0014B-\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0003\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipCreationFeedback$PipCreationFeedbackUI;", "", "notificationType", "Lcom/moneyfarm/ds/components/models/NotificationType;", "notificationLabel", "", "buttonLabel", "buttonListener", "Landroid/view/View$OnClickListener;", "<init>", "(Lcom/moneyfarm/ds/components/models/NotificationType;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "getNotificationType", "()Lcom/moneyfarm/ds/components/models/NotificationType;", "getNotificationLabel", "()Ljava/lang/String;", "getButtonLabel", "getButtonListener", "()Landroid/view/View$OnClickListener;", "Loading", "ProcessingAml", "Error", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipCreationFeedback$PipCreationFeedbackUI$Error;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipCreationFeedback$PipCreationFeedbackUI$Loading;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipCreationFeedback$PipCreationFeedbackUI$ProcessingAml;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static abstract class PipCreationFeedbackUI {
        public static final int $stable = 8;
        private final String buttonLabel;
        private final View.OnClickListener buttonListener;
        private final String notificationLabel;
        private final NotificationType notificationType;

        public /* synthetic */ PipCreationFeedbackUI(NotificationType notificationType, String str, String str2, View.OnClickListener onClickListener, DefaultConstructorMarker defaultConstructorMarker) {
            this(notificationType, str, str2, onClickListener);
        }

        private PipCreationFeedbackUI(NotificationType notificationType, String str, String str2, View.OnClickListener onClickListener) {
            this.notificationType = notificationType;
            this.notificationLabel = str;
            this.buttonLabel = str2;
            this.buttonListener = onClickListener;
        }

        public final String getButtonLabel() {
            return this.buttonLabel;
        }

        public final View.OnClickListener getButtonListener() {
            return this.buttonListener;
        }

        public final String getNotificationLabel() {
            return this.notificationLabel;
        }

        public final NotificationType getNotificationType() {
            return this.notificationType;
        }

        /* compiled from: VMPipCreationFeedback.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipCreationFeedback$PipCreationFeedbackUI$Loading;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipCreationFeedback$PipCreationFeedbackUI;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Loading extends PipCreationFeedbackUI {
            public static final int $stable = 8;

            public Loading() {
                super(NotificationType.Loader.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14914getPipResultsPensionCreatedLoadingMessageJxLJQgU(), new MfSParam[0]), null, null, null);
            }
        }

        /* compiled from: VMPipCreationFeedback.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipCreationFeedback$PipCreationFeedbackUI$ProcessingAml;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipCreationFeedback$PipCreationFeedbackUI;", "buttonListener", "Landroid/view/View$OnClickListener;", "<init>", "(Landroid/view/View$OnClickListener;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class ProcessingAml extends PipCreationFeedbackUI {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ProcessingAml(View.OnClickListener buttonListener) {
                super(NotificationType.Info.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14911getPipResultsPensionCreatedAmlProcessingDescriptionJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14912getPipResultsPensionCreatedBackToDashboardJxLJQgU(), new MfSParam[0]), buttonListener, null);
                Intrinsics.checkNotNullParameter(buttonListener, "buttonListener");
            }
        }

        /* compiled from: VMPipCreationFeedback.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipCreationFeedback$PipCreationFeedbackUI$Error;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipCreationFeedback$PipCreationFeedbackUI;", "buttonListener", "Landroid/view/View$OnClickListener;", "<init>", "(Landroid/view/View$OnClickListener;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Error extends PipCreationFeedbackUI {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(View.OnClickListener buttonListener) {
                super(NotificationType.Error.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14913getPipResultsPensionCreatedErrorMessageJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14912getPipResultsPensionCreatedBackToDashboardJxLJQgU(), new MfSParam[0]), buttonListener, null);
                Intrinsics.checkNotNullParameter(buttonListener, "buttonListener");
            }
        }
    }

    public final MutableLiveData<PipCreationFeedbackUI> getMUIStateLiveData() {
        return this.mUIStateLiveData;
    }

    public final LiveData<PipCreationFeedbackUI> getUiLiveData() {
        return this.mUIStateLiveData;
    }

    public final MutableLiveData<AppRoute.RouteTo> getMNavigationLiveData() {
        return this.mNavigationLiveData;
    }

    public final LiveData<AppRoute.RouteTo> getNavigationLiveData() {
        return this.mNavigationLiveData;
    }

    public final MutableLiveData<String> getMInvokeActionLiveData() {
        return this.mInvokeActionLiveData;
    }

    public final LiveData<String> getInvokeActionLiveData() {
        return this.mInvokeActionLiveData;
    }

    public final String getOnCompleteActionId() {
        Object param = getParam("onCompleteActionId");
        if (param instanceof String) {
            return (String) param;
        }
        return null;
    }

    public final void postFeedback() {
        this.mInvokeActionLiveData.postValue(getOnCompleteActionId());
    }

    public final void continuePolling() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPipCreationFeedback$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                VMPipCreationFeedback.continuePolling$lambda$1(VMPipCreationFeedback.this);
            }
        }, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void continuePolling$lambda$1(VMPipCreationFeedback vMPipCreationFeedback) {
        if (vMPipCreationFeedback.mUIStateLiveData.hasObservers()) {
            vMPipCreationFeedback.poll();
        }
    }

    public final void poll() {
        if (this.mUIStateLiveData.getValue() == null) {
            this.mUIStateLiveData.setValue(new PipCreationFeedbackUI.Loading());
            Unit unit = Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPipCreationFeedback$poll$2(this, null), 3, null);
    }
}
