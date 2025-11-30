package com.moneyfarm.core.di;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.sections.wizard.components.ActionChoiceComponent;
import com.moneyfarm.sections.wizard.components.AddressComponent;
import com.moneyfarm.sections.wizard.components.AlertComponent;
import com.moneyfarm.sections.wizard.components.BirthPlaceComponent;
import com.moneyfarm.sections.wizard.components.BooleanComponent;
import com.moneyfarm.sections.wizard.components.CitizenshipsComponent;
import com.moneyfarm.sections.wizard.components.ContactLinksComponent;
import com.moneyfarm.sections.wizard.components.ContractSignatureComponent;
import com.moneyfarm.sections.wizard.components.DateComponent;
import com.moneyfarm.sections.wizard.components.DateTimeDisplayComponent;
import com.moneyfarm.sections.wizard.components.DirectDebitTransferConfirmComponent;
import com.moneyfarm.sections.wizard.components.DisplayValueComponent;
import com.moneyfarm.sections.wizard.components.DocumentReaderComponent;
import com.moneyfarm.sections.wizard.components.DownloadLinkComponent;
import com.moneyfarm.sections.wizard.components.FeesComponent;
import com.moneyfarm.sections.wizard.components.GroupHeaderComponent;
import com.moneyfarm.sections.wizard.components.IbanComponent;
import com.moneyfarm.sections.wizard.components.InformationBoxComponent;
import com.moneyfarm.sections.wizard.components.LevelComponent;
import com.moneyfarm.sections.wizard.components.MultiDocumentReaderComponent;
import com.moneyfarm.sections.wizard.components.MultiSelectComponent;
import com.moneyfarm.sections.wizard.components.NameComponent;
import com.moneyfarm.sections.wizard.components.NotificationComponent;
import com.moneyfarm.sections.wizard.components.NumericComponent;
import com.moneyfarm.sections.wizard.components.OTPComponent;
import com.moneyfarm.sections.wizard.components.OnfidoKycComponent;
import com.moneyfarm.sections.wizard.components.ParagraphComponent;
import com.moneyfarm.sections.wizard.components.PendingActivationPollerComponent;
import com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent;
import com.moneyfarm.sections.wizard.components.PhoneNumberComponent;
import com.moneyfarm.sections.wizard.components.PipBeneficiariesComponent;
import com.moneyfarm.sections.wizard.components.PipCreationFeedbackComponent;
import com.moneyfarm.sections.wizard.components.PortfolioAmountComponent;
import com.moneyfarm.sections.wizard.components.PortfolioOverviewComponent;
import com.moneyfarm.sections.wizard.components.PortfolioPreviewComponent;
import com.moneyfarm.sections.wizard.components.ProductIntroductoryComponent;
import com.moneyfarm.sections.wizard.components.QuestionnaireResultsComponent;
import com.moneyfarm.sections.wizard.components.SingleSelectComponent;
import com.moneyfarm.sections.wizard.components.StepChoiceComponent;
import com.moneyfarm.sections.wizard.components.SummaryMediaComponent;
import com.moneyfarm.sections.wizard.components.SummaryTimelineComponent;
import com.moneyfarm.sections.wizard.components.TaxCountryComponent;
import com.moneyfarm.sections.wizard.components.TestComponent;
import com.moneyfarm.sections.wizard.components.TextComponent;
import com.moneyfarm.sections.wizard.components.ThemesSelectComponent;
import com.moneyfarm.sections.wizard.components.UploadComponent;
import com.moneyfarm.sections.wizard.pages.MultiComponentPage;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.error.DefinitionParameterException;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;
import org.koin.ext.KClassExtKt;

/* compiled from: WizardComponentsModule.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"wizardComponentsModule", "Lorg/koin/core/module/Module;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class WizardComponentsModuleKt {
    public static final Module wizardComponentsModule() {
        return ModuleDSLKt.module$default(false, new Function1() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit wizardComponentsModule$lambda$47;
                wizardComponentsModule$lambda$47 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47((Module) obj);
                return wizardComponentsModule$lambda$47;
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wizardComponentsModule$lambda$47(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ActionChoiceComponent wizardComponentsModule$lambda$47$lambda$0;
                wizardComponentsModule$lambda$47$lambda$0 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$0((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$0;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ActionChoiceComponent.class), null, function2, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        Function2 function22 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AddressComponent wizardComponentsModule$lambda$47$lambda$1;
                wizardComponentsModule$lambda$47$lambda$1 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$1((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$1;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AddressComponent.class), null, function22, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory2);
        new KoinDefinition(module, factoryInstanceFactory2);
        Function2 function23 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AlertComponent wizardComponentsModule$lambda$47$lambda$2;
                wizardComponentsModule$lambda$47$lambda$2 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$2((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$2;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AlertComponent.class), null, function23, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory3);
        new KoinDefinition(module, factoryInstanceFactory3);
        Function2 function24 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                BirthPlaceComponent wizardComponentsModule$lambda$47$lambda$3;
                wizardComponentsModule$lambda$47$lambda$3 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$3((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$3;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(BirthPlaceComponent.class), null, function24, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory4);
        new KoinDefinition(module, factoryInstanceFactory4);
        Function2 function25 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda36
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                BooleanComponent wizardComponentsModule$lambda$47$lambda$4;
                wizardComponentsModule$lambda$47$lambda$4 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$4((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$4;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory5 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(BooleanComponent.class), null, function25, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory5);
        new KoinDefinition(module, factoryInstanceFactory5);
        Function2 function26 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CitizenshipsComponent wizardComponentsModule$lambda$47$lambda$5;
                wizardComponentsModule$lambda$47$lambda$5 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$5((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$5;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory6 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CitizenshipsComponent.class), null, function26, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory6);
        new KoinDefinition(module, factoryInstanceFactory6);
        Function2 function27 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda38
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ContactLinksComponent wizardComponentsModule$lambda$47$lambda$6;
                wizardComponentsModule$lambda$47$lambda$6 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$6((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$6;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory7 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ContactLinksComponent.class), null, function27, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory7);
        new KoinDefinition(module, factoryInstanceFactory7);
        Function2 function28 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda39
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ContractSignatureComponent wizardComponentsModule$lambda$47$lambda$7;
                wizardComponentsModule$lambda$47$lambda$7 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$7((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$7;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory8 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ContractSignatureComponent.class), null, function28, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory8);
        new KoinDefinition(module, factoryInstanceFactory8);
        Function2 function29 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda40
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DateComponent wizardComponentsModule$lambda$47$lambda$8;
                wizardComponentsModule$lambda$47$lambda$8 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$8((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$8;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory9 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DateComponent.class), null, function29, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory9);
        new KoinDefinition(module, factoryInstanceFactory9);
        Function2 function210 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda41
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DateTimeDisplayComponent wizardComponentsModule$lambda$47$lambda$9;
                wizardComponentsModule$lambda$47$lambda$9 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$9((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$9;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory10 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DateTimeDisplayComponent.class), null, function210, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory10);
        new KoinDefinition(module, factoryInstanceFactory10);
        Function2 function211 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DirectDebitTransferConfirmComponent wizardComponentsModule$lambda$47$lambda$10;
                wizardComponentsModule$lambda$47$lambda$10 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$10((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$10;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory11 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DirectDebitTransferConfirmComponent.class), null, function211, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory11);
        new KoinDefinition(module, factoryInstanceFactory11);
        Function2 function212 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DisplayValueComponent wizardComponentsModule$lambda$47$lambda$11;
                wizardComponentsModule$lambda$47$lambda$11 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$11((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$11;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory12 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DisplayValueComponent.class), null, function212, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory12);
        new KoinDefinition(module, factoryInstanceFactory12);
        Function2 function213 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda42
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DocumentReaderComponent wizardComponentsModule$lambda$47$lambda$12;
                wizardComponentsModule$lambda$47$lambda$12 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$12((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$12;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory13 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DocumentReaderComponent.class), null, function213, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory13);
        new KoinDefinition(module, factoryInstanceFactory13);
        Function2 function214 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda43
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DownloadLinkComponent wizardComponentsModule$lambda$47$lambda$13;
                wizardComponentsModule$lambda$47$lambda$13 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$13((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$13;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory14 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DownloadLinkComponent.class), null, function214, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory14);
        new KoinDefinition(module, factoryInstanceFactory14);
        Function2 function215 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda44
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                FeesComponent wizardComponentsModule$lambda$47$lambda$14;
                wizardComponentsModule$lambda$47$lambda$14 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$14((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$14;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory15 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(FeesComponent.class), null, function215, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory15);
        new KoinDefinition(module, factoryInstanceFactory15);
        Function2 function216 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda45
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GroupHeaderComponent wizardComponentsModule$lambda$47$lambda$15;
                wizardComponentsModule$lambda$47$lambda$15 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$15((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$15;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory16 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GroupHeaderComponent.class), null, function216, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory16);
        new KoinDefinition(module, factoryInstanceFactory16);
        Function2 function217 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda46
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                IbanComponent wizardComponentsModule$lambda$47$lambda$16;
                wizardComponentsModule$lambda$47$lambda$16 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$16((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$16;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory17 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IbanComponent.class), null, function217, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory17);
        new KoinDefinition(module, factoryInstanceFactory17);
        Function2 function218 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda47
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                InformationBoxComponent wizardComponentsModule$lambda$47$lambda$17;
                wizardComponentsModule$lambda$47$lambda$17 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$17((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$17;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory18 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InformationBoxComponent.class), null, function218, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory18);
        new KoinDefinition(module, factoryInstanceFactory18);
        Function2 function219 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                LevelComponent wizardComponentsModule$lambda$47$lambda$18;
                wizardComponentsModule$lambda$47$lambda$18 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$18((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$18;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory19 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LevelComponent.class), null, function219, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory19);
        new KoinDefinition(module, factoryInstanceFactory19);
        Function2 function220 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MultiComponentPage.ViewHolderAction wizardComponentsModule$lambda$47$lambda$19;
                wizardComponentsModule$lambda$47$lambda$19 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$19((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$19;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory20 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MultiComponentPage.ViewHolderAction.class), null, function220, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory20);
        new KoinDefinition(module, factoryInstanceFactory20);
        Function2 function221 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MultiDocumentReaderComponent wizardComponentsModule$lambda$47$lambda$20;
                wizardComponentsModule$lambda$47$lambda$20 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$20((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$20;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory21 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MultiDocumentReaderComponent.class), null, function221, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory21);
        new KoinDefinition(module, factoryInstanceFactory21);
        Function2 function222 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MultiSelectComponent wizardComponentsModule$lambda$47$lambda$21;
                wizardComponentsModule$lambda$47$lambda$21 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$21((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$21;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory22 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MultiSelectComponent.class), null, function222, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory22);
        new KoinDefinition(module, factoryInstanceFactory22);
        Function2 function223 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                NameComponent wizardComponentsModule$lambda$47$lambda$22;
                wizardComponentsModule$lambda$47$lambda$22 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$22((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$22;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory23 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(NameComponent.class), null, function223, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory23);
        new KoinDefinition(module, factoryInstanceFactory23);
        Function2 function224 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                NotificationComponent wizardComponentsModule$lambda$47$lambda$23;
                wizardComponentsModule$lambda$47$lambda$23 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$23((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$23;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory24 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(NotificationComponent.class), null, function224, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory24);
        new KoinDefinition(module, factoryInstanceFactory24);
        Function2 function225 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                NumericComponent wizardComponentsModule$lambda$47$lambda$24;
                wizardComponentsModule$lambda$47$lambda$24 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$24((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$24;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory25 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(NumericComponent.class), null, function225, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory25);
        new KoinDefinition(module, factoryInstanceFactory25);
        Function2 function226 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                OnfidoKycComponent wizardComponentsModule$lambda$47$lambda$25;
                wizardComponentsModule$lambda$47$lambda$25 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$25((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$25;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory26 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(OnfidoKycComponent.class), null, function226, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory26);
        new KoinDefinition(module, factoryInstanceFactory26);
        Function2 function227 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                OTPComponent wizardComponentsModule$lambda$47$lambda$26;
                wizardComponentsModule$lambda$47$lambda$26 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$26((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$26;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory27 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(OTPComponent.class), null, function227, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory27);
        new KoinDefinition(module, factoryInstanceFactory27);
        Function2 function228 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ParagraphComponent wizardComponentsModule$lambda$47$lambda$27;
                wizardComponentsModule$lambda$47$lambda$27 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$27((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$27;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory28 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ParagraphComponent.class), null, function228, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory28);
        new KoinDefinition(module, factoryInstanceFactory28);
        Function2 function229 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PendingActivationPollerComponent wizardComponentsModule$lambda$47$lambda$28;
                wizardComponentsModule$lambda$47$lambda$28 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$28((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$28;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory29 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PendingActivationPollerComponent.class), null, function229, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory29);
        new KoinDefinition(module, factoryInstanceFactory29);
        Function2 function230 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PhoneAppointmentComponent wizardComponentsModule$lambda$47$lambda$29;
                wizardComponentsModule$lambda$47$lambda$29 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$29((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$29;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory30 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PhoneAppointmentComponent.class), null, function230, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory30);
        new KoinDefinition(module, factoryInstanceFactory30);
        Function2 function231 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PhoneNumberComponent wizardComponentsModule$lambda$47$lambda$30;
                wizardComponentsModule$lambda$47$lambda$30 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$30((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$30;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory31 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PhoneNumberComponent.class), null, function231, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory31);
        new KoinDefinition(module, factoryInstanceFactory31);
        Function2 function232 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PipBeneficiariesComponent wizardComponentsModule$lambda$47$lambda$31;
                wizardComponentsModule$lambda$47$lambda$31 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$31((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$31;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory32 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PipBeneficiariesComponent.class), null, function232, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory32);
        new KoinDefinition(module, factoryInstanceFactory32);
        Function2 function233 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PipCreationFeedbackComponent wizardComponentsModule$lambda$47$lambda$32;
                wizardComponentsModule$lambda$47$lambda$32 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$32((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$32;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory33 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PipCreationFeedbackComponent.class), null, function233, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory33);
        new KoinDefinition(module, factoryInstanceFactory33);
        Function2 function234 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioAmountComponent wizardComponentsModule$lambda$47$lambda$33;
                wizardComponentsModule$lambda$47$lambda$33 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$33((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$33;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory34 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioAmountComponent.class), null, function234, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory34);
        new KoinDefinition(module, factoryInstanceFactory34);
        Function2 function235 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioOverviewComponent wizardComponentsModule$lambda$47$lambda$34;
                wizardComponentsModule$lambda$47$lambda$34 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$34((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$34;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory35 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioOverviewComponent.class), null, function235, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory35);
        new KoinDefinition(module, factoryInstanceFactory35);
        Function2 function236 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioPreviewComponent wizardComponentsModule$lambda$47$lambda$35;
                wizardComponentsModule$lambda$47$lambda$35 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$35((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$35;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory36 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioPreviewComponent.class), null, function236, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory36);
        new KoinDefinition(module, factoryInstanceFactory36);
        Function2 function237 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ProductIntroductoryComponent wizardComponentsModule$lambda$47$lambda$36;
                wizardComponentsModule$lambda$47$lambda$36 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$36((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$36;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory37 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductIntroductoryComponent.class), null, function237, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory37);
        new KoinDefinition(module, factoryInstanceFactory37);
        Function2 function238 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                QuestionnaireResultsComponent wizardComponentsModule$lambda$47$lambda$37;
                wizardComponentsModule$lambda$47$lambda$37 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$37((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$37;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory38 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(QuestionnaireResultsComponent.class), null, function238, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory38);
        new KoinDefinition(module, factoryInstanceFactory38);
        Function2 function239 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SingleSelectComponent wizardComponentsModule$lambda$47$lambda$38;
                wizardComponentsModule$lambda$47$lambda$38 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$38((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$38;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory39 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SingleSelectComponent.class), null, function239, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory39);
        new KoinDefinition(module, factoryInstanceFactory39);
        Function2 function240 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                StepChoiceComponent wizardComponentsModule$lambda$47$lambda$39;
                wizardComponentsModule$lambda$47$lambda$39 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$39((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$39;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory40 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(StepChoiceComponent.class), null, function240, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory40);
        new KoinDefinition(module, factoryInstanceFactory40);
        Function2 function241 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SummaryMediaComponent wizardComponentsModule$lambda$47$lambda$40;
                wizardComponentsModule$lambda$47$lambda$40 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$40((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$40;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory41 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SummaryMediaComponent.class), null, function241, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory41);
        new KoinDefinition(module, factoryInstanceFactory41);
        Function2 function242 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SummaryTimelineComponent wizardComponentsModule$lambda$47$lambda$41;
                wizardComponentsModule$lambda$47$lambda$41 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$41((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$41;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory42 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SummaryTimelineComponent.class), null, function242, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory42);
        new KoinDefinition(module, factoryInstanceFactory42);
        Function2 function243 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                TaxCountryComponent wizardComponentsModule$lambda$47$lambda$42;
                wizardComponentsModule$lambda$47$lambda$42 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$42((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$42;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory43 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TaxCountryComponent.class), null, function243, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory43);
        new KoinDefinition(module, factoryInstanceFactory43);
        Function2 function244 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                TestComponent wizardComponentsModule$lambda$47$lambda$43;
                wizardComponentsModule$lambda$47$lambda$43 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$43((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$43;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory44 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TestComponent.class), null, function244, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory44);
        new KoinDefinition(module, factoryInstanceFactory44);
        Function2 function245 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                TextComponent wizardComponentsModule$lambda$47$lambda$44;
                wizardComponentsModule$lambda$47$lambda$44 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$44((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$44;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory45 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TextComponent.class), null, function245, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory45);
        new KoinDefinition(module, factoryInstanceFactory45);
        Function2 function246 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda34
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ThemesSelectComponent wizardComponentsModule$lambda$47$lambda$45;
                wizardComponentsModule$lambda$47$lambda$45 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$45((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$45;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory46 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ThemesSelectComponent.class), null, function246, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory46);
        new KoinDefinition(module, factoryInstanceFactory46);
        Function2 function247 = new Function2() { // from class: com.moneyfarm.core.di.WizardComponentsModuleKt$$ExternalSyntheticLambda35
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                UploadComponent wizardComponentsModule$lambda$47$lambda$46;
                wizardComponentsModule$lambda$47$lambda$46 = WizardComponentsModuleKt.wizardComponentsModule$lambda$47$lambda$46((Scope) obj, (ParametersHolder) obj2);
                return wizardComponentsModule$lambda$47$lambda$46;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory47 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UploadComponent.class), null, function247, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory47);
        new KoinDefinition(module, factoryInstanceFactory47);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActionChoiceComponent wizardComponentsModule$lambda$47$lambda$0(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new ActionChoiceComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AddressComponent wizardComponentsModule$lambda$47$lambda$1(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new AddressComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AlertComponent wizardComponentsModule$lambda$47$lambda$2(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new AlertComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BirthPlaceComponent wizardComponentsModule$lambda$47$lambda$3(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new BirthPlaceComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BooleanComponent wizardComponentsModule$lambda$47$lambda$4(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new BooleanComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CitizenshipsComponent wizardComponentsModule$lambda$47$lambda$5(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new CitizenshipsComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContactLinksComponent wizardComponentsModule$lambda$47$lambda$6(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new ContactLinksComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContractSignatureComponent wizardComponentsModule$lambda$47$lambda$7(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new ContractSignatureComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DateComponent wizardComponentsModule$lambda$47$lambda$8(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new DateComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DateTimeDisplayComponent wizardComponentsModule$lambda$47$lambda$9(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new DateTimeDisplayComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DirectDebitTransferConfirmComponent wizardComponentsModule$lambda$47$lambda$10(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new DirectDebitTransferConfirmComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisplayValueComponent wizardComponentsModule$lambda$47$lambda$11(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new DisplayValueComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DownloadLinkComponent wizardComponentsModule$lambda$47$lambda$13(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new DownloadLinkComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FeesComponent wizardComponentsModule$lambda$47$lambda$14(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new FeesComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GroupHeaderComponent wizardComponentsModule$lambda$47$lambda$15(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new GroupHeaderComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IbanComponent wizardComponentsModule$lambda$47$lambda$16(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new IbanComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InformationBoxComponent wizardComponentsModule$lambda$47$lambda$17(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new InformationBoxComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LevelComponent wizardComponentsModule$lambda$47$lambda$18(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new LevelComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MultiComponentPage.ViewHolderAction wizardComponentsModule$lambda$47$lambda$19(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull != null) {
            return new MultiComponentPage.ViewHolderAction((ViewGroup) orNull, null, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MultiDocumentReaderComponent wizardComponentsModule$lambda$47$lambda$20(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new MultiDocumentReaderComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MultiSelectComponent wizardComponentsModule$lambda$47$lambda$21(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new MultiSelectComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NameComponent wizardComponentsModule$lambda$47$lambda$22(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new NameComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NotificationComponent wizardComponentsModule$lambda$47$lambda$23(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new NotificationComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NumericComponent wizardComponentsModule$lambda$47$lambda$24(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new NumericComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnfidoKycComponent wizardComponentsModule$lambda$47$lambda$25(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new OnfidoKycComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OTPComponent wizardComponentsModule$lambda$47$lambda$26(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new OTPComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParagraphComponent wizardComponentsModule$lambda$47$lambda$27(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new ParagraphComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingActivationPollerComponent wizardComponentsModule$lambda$47$lambda$28(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new PendingActivationPollerComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhoneAppointmentComponent wizardComponentsModule$lambda$47$lambda$29(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new PhoneAppointmentComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhoneNumberComponent wizardComponentsModule$lambda$47$lambda$30(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new PhoneNumberComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PipBeneficiariesComponent wizardComponentsModule$lambda$47$lambda$31(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new PipBeneficiariesComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PipCreationFeedbackComponent wizardComponentsModule$lambda$47$lambda$32(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new PipCreationFeedbackComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, (AppRouter) factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null), 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioOverviewComponent wizardComponentsModule$lambda$47$lambda$34(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new PortfolioOverviewComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioPreviewComponent wizardComponentsModule$lambda$47$lambda$35(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new PortfolioPreviewComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, (AppRouter) factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null), 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductIntroductoryComponent wizardComponentsModule$lambda$47$lambda$36(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new ProductIntroductoryComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final QuestionnaireResultsComponent wizardComponentsModule$lambda$47$lambda$37(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new QuestionnaireResultsComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SingleSelectComponent wizardComponentsModule$lambda$47$lambda$38(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new SingleSelectComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StepChoiceComponent wizardComponentsModule$lambda$47$lambda$39(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new StepChoiceComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SummaryMediaComponent wizardComponentsModule$lambda$47$lambda$40(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new SummaryMediaComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SummaryTimelineComponent wizardComponentsModule$lambda$47$lambda$41(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new SummaryTimelineComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TaxCountryComponent wizardComponentsModule$lambda$47$lambda$42(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new TaxCountryComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TestComponent wizardComponentsModule$lambda$47$lambda$43(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new TestComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextComponent wizardComponentsModule$lambda$47$lambda$44(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new TextComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThemesSelectComponent wizardComponentsModule$lambda$47$lambda$45(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new ThemesSelectComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UploadComponent wizardComponentsModule$lambda$47$lambda$46(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new UploadComponent(viewGroup, null, (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DocumentReaderComponent wizardComponentsModule$lambda$47$lambda$12(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new DocumentReaderComponent(viewGroup, null, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioAmountComponent wizardComponentsModule$lambda$47$lambda$33(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(ViewGroup.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(ViewGroup.class)) + '\'');
        }
        ViewGroup viewGroup = (ViewGroup) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class));
        if (orNull2 != null) {
            return new PortfolioAmountComponent(viewGroup, null, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (MultiComponentPageDelegate) orNull2, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(MultiComponentPageDelegate.class)) + '\'');
    }
}
