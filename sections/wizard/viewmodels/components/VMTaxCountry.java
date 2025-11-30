package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.data.legacy.TaxCountry;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VMTaxCountry.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005*\u0002\u0012\u0015\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\rJ$\u0010\u001e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001f\u001a\u00020\u00192\b\u0010 \u001a\u0004\u0018\u00010\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0003J\u001c\u0010\"\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100$\u0018\u00010#J$\u0010%\u001a\u00020\u001b2\u001c\u0010&\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100$\u0018\u00010#J\u0016\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(J\u000e\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0010J\u000e\u0010,\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0010J\u0006\u0010-\u001a\u00020\u001bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016¨\u0006."}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMTaxCountry;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "mIdentifier", "Lcom/moneyfarm/data/legacy/TaxCountry$Identifier;", "mCurrCountries", "", "Lcom/moneyfarm/data/legacy/TaxCountry;", "mIdentifierParamResolver", "com/moneyfarm/sections/wizard/viewmodels/components/VMTaxCountry$mIdentifierParamResolver$1", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMTaxCountry$mIdentifierParamResolver$1;", "mTaxCountryWithIdentifierParamResolver", "com/moneyfarm/sections/wizard/viewmodels/components/VMTaxCountry$mTaxCountryWithIdentifierParamResolver$1", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMTaxCountry$mTaxCountryWithIdentifierParamResolver$1;", "initValidator", "Lkotlin/Function0;", "", "onClearStorage", "", "setIdentifier", ViewHierarchyNode.JsonKeys.IDENTIFIER, "getIdentifier", "temp", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "identifierType", "getTaxCountries", "Lkotlin/Pair;", "", "setTaxCountries", "taxCountries", "getTaxCountry", "", "", "setTaxCountry", MediaCallbackResultReceiver.KEY_COUNTRY, "addCountry", "clearCountries", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMTaxCountry extends VMComponent {
    public static final int $stable = 8;
    private final List<TaxCountry> mCurrCountries;
    private TaxCountry.Identifier mIdentifier;
    private final VMTaxCountry$mIdentifierParamResolver$1 mIdentifierParamResolver;
    private final VMTaxCountry$mTaxCountryWithIdentifierParamResolver$1 mTaxCountryWithIdentifierParamResolver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.moneyfarm.sections.wizard.viewmodels.components.VMTaxCountry$mIdentifierParamResolver$1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, com.moneyfarm.sections.wizard.viewmodels.components.VMTaxCountry$mTaxCountryWithIdentifierParamResolver$1] */
    public VMTaxCountry(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, final WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.mCurrCountries = new ArrayList();
        ?? r2 = new Wizard.ParamResolver() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMTaxCountry$mIdentifierParamResolver$1
            /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
            
                r2 = r5.this$0.mIdentifier;
             */
            @Override // com.moneyfarm.data.legacy.Wizard.ParamResolver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Object resolve() {
                List list;
                TaxCountry.Identifier identifier;
                list = VMTaxCountry.this.mCurrCountries;
                TaxCountry taxCountry = (TaxCountry) CollectionsKt.firstOrNull(list);
                if (taxCountry == null || identifier == null) {
                    return null;
                }
                identifier.setValue(manager.getIdentifier(false, taxCountry.getCode(), identifier.getType()));
                return identifier.getPutBody();
            }
        };
        this.mIdentifierParamResolver = r2;
        ?? r3 = new Wizard.ParamResolver() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMTaxCountry$mTaxCountryWithIdentifierParamResolver$1
            @Override // com.moneyfarm.data.legacy.Wizard.ParamResolver
            public Object resolve() {
                List list;
                TaxCountry.Identifier identifier;
                list = VMTaxCountry.this.mCurrCountries;
                TaxCountry taxCountry = (TaxCountry) CollectionsKt.firstOrNull(list);
                if (taxCountry == null) {
                    return null;
                }
                identifier = VMTaxCountry.this.mIdentifier;
                if (identifier != null) {
                    identifier.setValue(manager.getIdentifier(false, taxCountry.getCode(), identifier.getType()));
                }
                return TaxCountry.getPutBody$default(taxCountry, false, 1, null);
            }
        };
        this.mTaxCountryWithIdentifierParamResolver = r3;
        setValidator(initValidator());
        setOnContinue(new Function1() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMTaxCountry$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit _init_$lambda$0;
                _init_$lambda$0 = VMTaxCountry._init_$lambda$0(WizardManager.this, this, (Function0) obj);
                return _init_$lambda$0;
            }
        });
        manager.setValue(getKey(ViewHierarchyNode.JsonKeys.IDENTIFIER), r2);
        manager.setValue(getKey("taxCountryWithIdentifier"), r3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(WizardManager wizardManager, VMTaxCountry vMTaxCountry, Function0 onComplete) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        wizardManager.confirmTempIdentifiers(vMTaxCountry.mCurrCountries);
        onComplete.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$1(VMTaxCountry vMTaxCountry) {
        TaxCountry.Identifier identifier = vMTaxCountry.mIdentifier;
        return identifier != null && identifier.isValid();
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMTaxCountry$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$1;
                initValidator$lambda$1 = VMTaxCountry.initValidator$lambda$1(VMTaxCountry.this);
                return Boolean.valueOf(initValidator$lambda$1);
            }
        };
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public void onClearStorage() {
        getManager().setValue(getKey(ViewHierarchyNode.JsonKeys.IDENTIFIER), null);
        getManager().setValue(getKey("taxCountryWithIdentifier"), null);
        getManager().setValue(getKey("taxCountry"), null);
    }

    public final void setIdentifier(TaxCountry.Identifier identifier) {
        this.mIdentifier = identifier;
    }

    public final String getIdentifier(boolean temp, String countryCode, String identifierType) {
        return getManager().getIdentifier(temp, countryCode, identifierType);
    }

    public final Pair<TaxCountry, List<TaxCountry>> getTaxCountries() {
        return getManager().getTaxCountries();
    }

    public final void setTaxCountries(Pair<TaxCountry, ? extends List<TaxCountry>> taxCountries) {
        getManager().setTaxCountries(taxCountries);
    }

    public final Map<String, Object> getTaxCountry() {
        Object value = getManager().getValue(getKey("taxCountry"));
        if (value instanceof Map) {
            return (Map) value;
        }
        return null;
    }

    public final void setTaxCountry(TaxCountry country) {
        Intrinsics.checkNotNullParameter(country, "country");
        getManager().setValue(getKey("taxCountry"), country.getPutBody(false));
    }

    public final void addCountry(TaxCountry country) {
        Intrinsics.checkNotNullParameter(country, "country");
        this.mCurrCountries.add(country);
    }

    public final void clearCountries() {
        this.mCurrCountries.clear();
    }
}
