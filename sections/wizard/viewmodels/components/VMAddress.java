package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import defpackage.getReadableAddress;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VMAddress.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0003J\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0003J\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0003J\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0003J\b\u0010 \u001a\u0004\u0018\u00010\u0003J\u000e\u0010!\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0003J\b\u0010\"\u001a\u0004\u0018\u00010\u0003J\u000e\u0010#\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0003J\b\u0010$\u001a\u0004\u0018\u00010\u0003J\u000e\u0010%\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0003R\u0014\u0010\u0011\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMAddress;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "initValidator", "Lkotlin/Function0;", "", "onClearStorage", "", "buildingNumberMaxLength", "", "getBuildingNumberMaxLength", "()I", "postCodeMaxLengthIT", "getPostCodeMaxLengthIT", "getPostCode", "setPostCode", "value", "getFlat", "setFlat", "getBuilding", "setBuilding", "getBuildingNumber", "setBuildingNumber", "getStreetName", "setStreetName", "getTown", "setTown", "getProvince", "setProvince", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMAddress extends VMComponent {
    public static final int $stable = 8;
    private final int buildingNumberMaxLength;
    private final int postCodeMaxLengthIT;

    /* compiled from: VMAddress.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Platform.values().length];
            try {
                iArr[Platform.UK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Platform.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMAddress(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        setValidator(initValidator());
        this.buildingNumberMaxLength = 30;
        this.postCodeMaxLengthIT = 5;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMAddress$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$0;
                initValidator$lambda$0 = VMAddress.initValidator$lambda$0(VMAddress.this);
                return Boolean.valueOf(initValidator$lambda$0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$0(VMAddress vMAddress) {
        String town;
        String streetName;
        String buildingNumber;
        String postCode;
        String town2;
        Platform.Companion companion = Platform.INSTANCE;
        Object param = vMAddress.getParam(MediaCallbackResultReceiver.KEY_COUNTRY);
        Platform fromKeyOrNull = getReadableAddress.fromKeyOrNull(companion, param instanceof String ? (String) param : null);
        int i = fromKeyOrNull == null ? -1 : WhenMappings.$EnumSwitchMapping$0[fromKeyOrNull.ordinal()];
        if (i != 1) {
            return i == 2 && (streetName = vMAddress.getStreetName()) != null && streetName.length() > 0 && (buildingNumber = vMAddress.getBuildingNumber()) != null && buildingNumber.length() > 0 && (postCode = vMAddress.getPostCode()) != null && postCode.length() == 5 && (town2 = vMAddress.getTown()) != null && town2.length() > 0;
        }
        String streetName2 = vMAddress.getStreetName();
        return streetName2 != null && streetName2.length() > 0 && MfStringUtils.INSTANCE.isValidGBPostcode(vMAddress.getPostCode()) && (town = vMAddress.getTown()) != null && town.length() > 0;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public void onClearStorage() {
        getManager().setValue(getKey("postcode"), null);
        getManager().setValue(getKey("flat"), null);
        getManager().setValue(getKey("building"), null);
        getManager().setValue(getKey("buildingNumber"), null);
        getManager().setValue(getKey("streetName"), null);
        getManager().setValue(getKey("town"), null);
        getManager().setValue(getKey("UI_town"), null);
        getManager().setValue(getKey("province"), null);
    }

    public final int getBuildingNumberMaxLength() {
        return this.buildingNumberMaxLength;
    }

    public final int getPostCodeMaxLengthIT() {
        return this.postCodeMaxLengthIT;
    }

    public final String getPostCode() {
        Object value = getManager().getValue(getKey("postcode"));
        String str = value instanceof String ? (String) value : null;
        if (str != null) {
            return str;
        }
        Object param = getParam("postcode");
        String str2 = param instanceof String ? (String) param : null;
        if (str2 == null) {
            return null;
        }
        setPostCode(str2);
        return str2;
    }

    public final void setPostCode(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getManager().setValue(getKey("postcode"), value);
    }

    public final String getFlat() {
        Object value = getManager().getValue(getKey("flat"));
        String str = value instanceof String ? (String) value : null;
        if (str != null) {
            return str;
        }
        Object param = getParam("flat");
        String str2 = param instanceof String ? (String) param : null;
        if (str2 == null) {
            return null;
        }
        setFlat(str2);
        return str2;
    }

    public final void setFlat(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getManager().setValue(getKey("flat"), value);
    }

    public final String getBuilding() {
        Object value = getManager().getValue(getKey("building"));
        String str = value instanceof String ? (String) value : null;
        if (str != null) {
            return str;
        }
        Object param = getParam("building");
        String str2 = param instanceof String ? (String) param : null;
        if (str2 == null) {
            return null;
        }
        setBuilding(str2);
        return str2;
    }

    public final void setBuilding(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getManager().setValue(getKey("building"), value);
    }

    public final String getBuildingNumber() {
        Object value = getManager().getValue(getKey("buildingNumber"));
        String str = value instanceof String ? (String) value : null;
        if (str != null) {
            return str;
        }
        Object param = getParam("buildingNumber");
        String str2 = param instanceof String ? (String) param : null;
        if (str2 == null) {
            return null;
        }
        setBuildingNumber(str2);
        return str2;
    }

    public final void setBuildingNumber(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getManager().setValue(getKey("buildingNumber"), value);
    }

    public final String getStreetName() {
        Object value = getManager().getValue(getKey("streetName"));
        String str = value instanceof String ? (String) value : null;
        if (str != null) {
            return str;
        }
        Object param = getParam("streetName");
        String str2 = param instanceof String ? (String) param : null;
        if (str2 == null) {
            return null;
        }
        setStreetName(str2);
        return str2;
    }

    public final void setStreetName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getManager().setValue(getKey("streetName"), value);
    }

    public final String getTown() {
        Object value = getManager().getValue(getKey("town"));
        String str = value instanceof String ? (String) value : null;
        if (str != null) {
            return str;
        }
        Object param = getParam("town");
        String str2 = param instanceof String ? (String) param : null;
        if (str2 == null) {
            return null;
        }
        setTown(str2);
        return str2;
    }

    public final void setTown(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getManager().setValue(getKey("town"), value);
    }

    public final String getProvince() {
        Object value = getManager().getValue(getKey("province"));
        String str = value instanceof String ? (String) value : null;
        if (str != null) {
            return str;
        }
        Object param = getParam("province");
        String str2 = param instanceof String ? (String) param : null;
        if (str2 == null) {
            return null;
        }
        setProvince(str2);
        return str2;
    }

    public final void setProvince(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getManager().setValue(getKey("province"), value);
    }
}
