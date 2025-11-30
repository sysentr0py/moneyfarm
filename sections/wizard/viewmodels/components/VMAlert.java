package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VMAlert.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMAlert;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "initValidator", "Lkotlin/Function0;", "", "style", "Lcom/moneyfarm/ds/components/models/NotificationType;", "subtitleKey", "getSubtitleKey$annotations", "()V", "getSubtitleKey", "()Ljava/lang/String;", "title", "subtitle", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMAlert extends VMComponent {
    public static final int $stable = 8;

    public static /* synthetic */ void getSubtitleKey$annotations() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMAlert(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        setValidator(initValidator());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$0(VMAlert vMAlert) {
        return !vMAlert.getComponent().isMandatory();
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMAlert$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$0;
                initValidator$lambda$0 = VMAlert.initValidator$lambda$0(VMAlert.this);
                return Boolean.valueOf(initValidator$lambda$0);
            }
        };
    }

    public final NotificationType style() {
        Object param = getParam("type");
        String str = param instanceof String ? (String) param : null;
        if (str != null) {
            switch (str.hashCode()) {
                case -1867169789:
                    if (str.equals("success")) {
                        return NotificationType.Success.INSTANCE;
                    }
                    break;
                case 114843:
                    if (str.equals("tip")) {
                        return NotificationType.Tip.INSTANCE;
                    }
                    break;
                case 3237038:
                    if (str.equals("info")) {
                        return NotificationType.Info.INSTANCE;
                    }
                    break;
                case 96784904:
                    if (str.equals("error")) {
                        return NotificationType.Error.INSTANCE;
                    }
                    break;
                case 336650556:
                    if (str.equals("loading")) {
                        return NotificationType.Loader.INSTANCE;
                    }
                    break;
                case 1124446108:
                    if (str.equals("warning")) {
                        return NotificationType.Warning.INSTANCE;
                    }
                    break;
            }
        }
        return NotificationType.Info.INSTANCE;
    }

    public final String getSubtitleKey() {
        Object param = getParam("subtitle");
        if (param instanceof String) {
            return (String) param;
        }
        return null;
    }

    public final String title() {
        if (getTitleKey() == null || Intrinsics.areEqual(getTitle(), getTitleKey())) {
            return null;
        }
        return getTitle();
    }

    public final String subtitle() {
        if (getSubtitleKey() == null || Intrinsics.areEqual(MfS.INSTANCE.smithers(getSubtitleKey(), new MfSParam[0]), getSubtitleKey())) {
            return null;
        }
        return MfS.INSTANCE.smithers(getSubtitleKey(), new MfSParam[0]);
    }
}
