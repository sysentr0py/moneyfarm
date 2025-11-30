package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VMBirthPlace.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003J\"\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMBirthPlace;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "initValidator", "Lkotlin/Function0;", "", "onClearStorage", "", "getBirthCountry", "getBirthTown", "getBirthProvince", "setBirthPlace", "town", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "province", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMBirthPlace extends VMComponent {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMBirthPlace(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        setValidator(initValidator());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$0(VMBirthPlace vMBirthPlace) {
        String birthTown;
        return (vMBirthPlace.getBirthCountry() == null || (birthTown = vMBirthPlace.getBirthTown()) == null || birthTown.length() <= 0) ? false : true;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMBirthPlace$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$0;
                initValidator$lambda$0 = VMBirthPlace.initValidator$lambda$0(VMBirthPlace.this);
                return Boolean.valueOf(initValidator$lambda$0);
            }
        };
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public void onClearStorage() {
        getManager().setValue(getKey(MediaCallbackResultReceiver.KEY_COUNTRY), null);
        getManager().setValue(getKey("town"), null);
        getManager().setValue(getKey("UI_town"), null);
        getManager().setValue(getKey("UI_province"), null);
    }

    public final String getBirthCountry() {
        Object value = getManager().getValue(getKey(MediaCallbackResultReceiver.KEY_COUNTRY));
        if (value instanceof String) {
            return (String) value;
        }
        return null;
    }

    public final String getBirthTown() {
        Object value = getManager().getValue(getKey("UI_town"));
        if (value instanceof String) {
            return (String) value;
        }
        return null;
    }

    public final String getBirthProvince() {
        Object value = getManager().getValue(getKey("UI_province"));
        if (value instanceof String) {
            return (String) value;
        }
        return null;
    }

    public final void setBirthPlace(String town, String countryCode, String province) {
        Intrinsics.checkNotNullParameter(town, "town");
        getManager().setValue(getKey(MediaCallbackResultReceiver.KEY_COUNTRY), countryCode);
        WizardManager manager = getManager();
        String key = getKey("town");
        String upperCase = town.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        manager.setValue(key, upperCase);
        getManager().setValue(getKey("UI_town"), town);
        WizardManager manager2 = getManager();
        String key2 = getKey("UI_province");
        if (province == null) {
            province = "";
        }
        manager2.setValue(key2, province);
    }
}
