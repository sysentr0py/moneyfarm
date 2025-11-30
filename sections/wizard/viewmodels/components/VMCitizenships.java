package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.data.legacy.Nationality;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: VMCitizenships.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0002\u0010\u0013\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J$\u0010\u001a\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001b\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003J\u001c\u0010\u001e\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0 \u0018\u00010\u001fJ$\u0010!\u001a\u00020\u00192\u001c\u0010\"\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0 \u0018\u00010\u001fJ\u000e\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u000eJ\u0006\u0010%\u001a\u00020\u0019J\u001c\u0010&\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010(0'\u0018\u00010\rJ$\u0010)\u001a\u00020\u00192\u001c\u0010*\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010(0'\u0018\u00010\rR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014¨\u0006+"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMCitizenships;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "mCurrCountries", "", "Lcom/moneyfarm/data/legacy/Nationality;", "mIdentifiersParamResolver", "com/moneyfarm/sections/wizard/viewmodels/components/VMCitizenships$mIdentifiersParamResolver$1", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMCitizenships$mIdentifiersParamResolver$1;", "mCitizenshipsWithIdentifiersParamResolver", "com/moneyfarm/sections/wizard/viewmodels/components/VMCitizenships$mCitizenshipsWithIdentifiersParamResolver$1", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMCitizenships$mCitizenshipsWithIdentifiersParamResolver$1;", "initValidator", "Lkotlin/Function0;", "", "onClearStorage", "", "getIdentifier", "temp", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "identifierType", "getCountries", "Lkotlin/Pair;", "", "setCountries", "countries", "addCountry", MediaCallbackResultReceiver.KEY_COUNTRY, "clearCountries", "getCitizenships", "", "", "setCitizenships", "citizenships", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMCitizenships extends VMComponent {
    public static final int $stable = 8;
    private final VMCitizenships$mCitizenshipsWithIdentifiersParamResolver$1 mCitizenshipsWithIdentifiersParamResolver;
    private final List<Nationality> mCurrCountries;
    private final VMCitizenships$mIdentifiersParamResolver$1 mIdentifiersParamResolver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, com.moneyfarm.sections.wizard.viewmodels.components.VMCitizenships$mIdentifiersParamResolver$1] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.moneyfarm.sections.wizard.viewmodels.components.VMCitizenships$mCitizenshipsWithIdentifiersParamResolver$1, java.lang.Object] */
    public VMCitizenships(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, final WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.mCurrCountries = new ArrayList();
        ?? r2 = new Wizard.ParamResolver() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMCitizenships$mIdentifiersParamResolver$1
            @Override // com.moneyfarm.data.legacy.Wizard.ParamResolver
            public Object resolve() {
                List<Nationality> list;
                Nationality.Identifier identifier;
                ArrayList arrayList = new ArrayList();
                list = VMCitizenships.this.mCurrCountries;
                WizardManager wizardManager = manager;
                for (Nationality nationality : list) {
                    Nationality.Identifier[] identifiers = nationality.getIdentifiers();
                    if (identifiers != null && (identifier = (Nationality.Identifier) ArraysKt.firstOrNull(identifiers)) != null) {
                        identifier.setValue(wizardManager.getIdentifier(false, nationality.getIso(), identifier.getType()));
                        arrayList.add(identifier.getPutBody());
                    }
                }
                return arrayList;
            }
        };
        this.mIdentifiersParamResolver = r2;
        ?? r3 = new Wizard.ParamResolver() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMCitizenships$mCitizenshipsWithIdentifiersParamResolver$1
            @Override // com.moneyfarm.data.legacy.Wizard.ParamResolver
            public Object resolve() {
                List<Nationality> list;
                ArrayList arrayList = new ArrayList();
                list = VMCitizenships.this.mCurrCountries;
                WizardManager wizardManager = manager;
                for (Nationality nationality : list) {
                    Nationality.Identifier[] identifiers = nationality.getIdentifiers();
                    Nationality.Identifier identifier = identifiers != null ? (Nationality.Identifier) ArraysKt.firstOrNull(identifiers) : null;
                    if (identifier != null) {
                        identifier.setValue(wizardManager.getIdentifier(false, nationality.getIso(), identifier.getType()));
                    }
                    arrayList.add(Nationality.getPutBody$default(nationality, false, 1, null));
                }
                return arrayList;
            }
        };
        this.mCitizenshipsWithIdentifiersParamResolver = r3;
        setValidator(initValidator());
        setOnContinue(new Function1() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMCitizenships$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit _init_$lambda$0;
                _init_$lambda$0 = VMCitizenships._init_$lambda$0(WizardManager.this, this, (Function0) obj);
                return _init_$lambda$0;
            }
        });
        manager.setValue(getKey("identifiers"), r2);
        manager.setValue(getKey("citizenshipsWithIdentifiers"), r3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(WizardManager wizardManager, VMCitizenships vMCitizenships, Function0 onComplete) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        wizardManager.confirmTempIdentifiers(vMCitizenships.mCurrCountries);
        onComplete.invoke();
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMCitizenships$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$2;
                initValidator$lambda$2 = VMCitizenships.initValidator$lambda$2(VMCitizenships.this);
                return Boolean.valueOf(initValidator$lambda$2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$2(VMCitizenships vMCitizenships) {
        if (vMCitizenships.mCurrCountries.isEmpty()) {
            return false;
        }
        List<Nationality> list = vMCitizenships.mCurrCountries;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((Nationality) it.next()).isValid()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public void onClearStorage() {
        getManager().setValue(getKey("citizenships"), null);
        getManager().setValue(getKey("identifiers"), null);
        getManager().setValue(getKey("citizenshipsWithIdentifiers"), null);
    }

    public final String getIdentifier(boolean temp, String countryCode, String identifierType) {
        return getManager().getIdentifier(temp, countryCode, identifierType);
    }

    public final Pair<Nationality, List<Nationality>> getCountries() {
        return getManager().getCountries();
    }

    public final void setCountries(Pair<Nationality, ? extends List<Nationality>> countries) {
        getManager().setCountries(countries);
    }

    public final void addCountry(Nationality country) {
        Intrinsics.checkNotNullParameter(country, "country");
        this.mCurrCountries.add(country);
    }

    public final void clearCountries() {
        this.mCurrCountries.clear();
    }

    public final List<Map<String, Object>> getCitizenships() {
        Object value = getManager().getValue(getKey("citizenships"));
        if (TypeIntrinsics.isMutableList(value)) {
            return (List) value;
        }
        return null;
    }

    public final void setCitizenships(List<Map<String, Object>> citizenships) {
        getManager().setValue(getKey("citizenships"), citizenships);
    }
}
