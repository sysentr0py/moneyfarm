package com.moneyfarm.sections.wizard.viewmodels.components;

import android.os.Handler;
import android.os.Looper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.google.common.net.HttpHeaders;
import com.kaleyra.socket_io.engineio.client.transports.Polling;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.utils.MfTimeUtil;
import java.util.Date;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: VMPendingActivationPoller.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001-B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\b\u0010%\u001a\u00020&H\u0016J\n\u0010'\u001a\u0004\u0018\u00010(H\u0007J\u0010\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020(H\u0007J\b\u0010+\u001a\u00020&H\u0007J\u0006\u0010,\u001a\u00020&R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u00148FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u00148FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u00148FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R\u001a\u0010\u001f\u001a\u00020\u00148FX\u0087\u0004¢\u0006\f\u0012\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018R\u001a\u0010\"\u001a\u00020\u00148FX\u0087\u0004¢\u0006\f\u0012\u0004\b#\u0010\u0016\u001a\u0004\b$\u0010\u0018¨\u0006."}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPendingActivationPoller;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;Lcom/moneyfarm/core/Datamanager;)V", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "initValidator", "Lkotlin/Function0;", "", "startTime", "", "getStartTime$annotations", "()V", "getStartTime", "()J", "duration", "getDuration$annotations", "getDuration", "interval", "getInterval$annotations", "getInterval", "endTimeMillis", "getEndTimeMillis$annotations", "getEndTimeMillis", "intervalMillis", "getIntervalMillis$annotations", "getIntervalMillis", "onClearStorage", "", "getStatus", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPendingActivationPoller$Status;", "setStatus", "status", "continuePolling", Polling.EVENT_POLL, "Status", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMPendingActivationPoller extends VMComponent {
    public static final int $stable = 8;
    private final Datamanager datamanager;

    public static /* synthetic */ void getDuration$annotations() {
    }

    public static /* synthetic */ void getEndTimeMillis$annotations() {
    }

    public static /* synthetic */ void getInterval$annotations() {
    }

    public static /* synthetic */ void getIntervalMillis$annotations() {
    }

    public static /* synthetic */ void getStartTime$annotations() {
    }

    public final Datamanager getDatamanager() {
        return this.datamanager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPendingActivationPoller(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager, Datamanager datamanager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        this.datamanager = datamanager;
        setValidator(initValidator());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$0(VMPendingActivationPoller vMPendingActivationPoller) {
        return !vMPendingActivationPoller.getComponent().isMandatory();
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPendingActivationPoller$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$0;
                initValidator$lambda$0 = VMPendingActivationPoller.initValidator$lambda$0(VMPendingActivationPoller.this);
                return Boolean.valueOf(initValidator$lambda$0);
            }
        };
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: VMPendingActivationPoller.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPendingActivationPoller$Status;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Loading", "Success", HttpHeaders.WARNING, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Status implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status Loading = new Status("Loading", 0, "loading");
        public static final Status Success = new Status("Success", 1, "success");
        public static final Status Warning = new Status(HttpHeaders.WARNING, 2, "warning");
        private final String key;

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Loading, Success, Warning};
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        private Status(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final long getStartTime() {
        MfTimeUtil mfTimeUtil = MfTimeUtil.INSTANCE;
        Object param = getParam("startTime");
        Date dateWithServerTimeStamp = mfTimeUtil.getDateWithServerTimeStamp(param instanceof String ? (String) param : null);
        if (dateWithServerTimeStamp != null) {
            return dateWithServerTimeStamp.getTime();
        }
        return 0L;
    }

    public final long getDuration() {
        Object param = getParam("duration");
        Number number = param instanceof Number ? (Number) param : null;
        if (number != null) {
            return number.longValue();
        }
        return 0L;
    }

    public final long getInterval() {
        Object param = getParam("interval");
        Number number = param instanceof Number ? (Number) param : null;
        if (number != null) {
            return number.longValue();
        }
        return 0L;
    }

    public final long getEndTimeMillis() {
        return getStartTime() + (getDuration() * 1000);
    }

    public final long getIntervalMillis() {
        return getInterval() * 1000;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public void onClearStorage() {
        getManager().setValue(getKey("status"), null);
    }

    public final Status getStatus() {
        Object value = getManager().getValue(getKey("status"));
        Status status = null;
        String str = value instanceof String ? (String) value : null;
        Status[] values = Status.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Status status2 = values[i];
            Status status3 = status2;
            if (str != null && StringsKt.equals(str, status3.getKey(), true)) {
                status = status2;
                break;
            }
            i++;
        }
        return status;
    }

    public final void setStatus(Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        getManager().setValue(getKey("status"), status.getKey());
    }

    public final void continuePolling() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPendingActivationPoller$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                VMPendingActivationPoller.this.poll();
            }
        }, getIntervalMillis());
    }

    public final void poll() {
        if (System.currentTimeMillis() < getEndTimeMillis()) {
            setStatus(Status.Loading);
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPendingActivationPoller$poll$1(this, null), 3, null);
        } else {
            setStatus(Status.Warning);
        }
    }
}
