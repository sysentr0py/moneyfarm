package com.moneyfarm.core.di;

import android.app.Application;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.fees.GetCustomManagementFeesUseCase;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.data.mappers.product.InvestmentAllocationMapper;
import com.moneyfarm.data.mappers.product.InvestmentStyleMapper;
import com.moneyfarm.data.mappers.product.ProductMapper;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.repository.AppointmentRepository;
import com.moneyfarm.domain.repository.PackagesRepository;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.domain.repository.PromotionsRepository;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.sections.contacts.ContactUsViewModel;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMActionChoice;
import com.moneyfarm.sections.wizard.viewmodels.components.VMAddress;
import com.moneyfarm.sections.wizard.viewmodels.components.VMAlert;
import com.moneyfarm.sections.wizard.viewmodels.components.VMBirthPlace;
import com.moneyfarm.sections.wizard.viewmodels.components.VMBoolean;
import com.moneyfarm.sections.wizard.viewmodels.components.VMCitizenships;
import com.moneyfarm.sections.wizard.viewmodels.components.VMContactLinks;
import com.moneyfarm.sections.wizard.viewmodels.components.VMContractSignature;
import com.moneyfarm.sections.wizard.viewmodels.components.VMDate;
import com.moneyfarm.sections.wizard.viewmodels.components.VMDateTimeDisplay;
import com.moneyfarm.sections.wizard.viewmodels.components.VMDirectDebitTransferConfirm;
import com.moneyfarm.sections.wizard.viewmodels.components.VMDisplayValue;
import com.moneyfarm.sections.wizard.viewmodels.components.VMDocumentReader;
import com.moneyfarm.sections.wizard.viewmodels.components.VMDownloadLink;
import com.moneyfarm.sections.wizard.viewmodels.components.VMFees;
import com.moneyfarm.sections.wizard.viewmodels.components.VMGroupHeader;
import com.moneyfarm.sections.wizard.viewmodels.components.VMIban;
import com.moneyfarm.sections.wizard.viewmodels.components.VMInformationBox;
import com.moneyfarm.sections.wizard.viewmodels.components.VMLevel;
import com.moneyfarm.sections.wizard.viewmodels.components.VMMultiDocumentReader;
import com.moneyfarm.sections.wizard.viewmodels.components.VMMultiSelect;
import com.moneyfarm.sections.wizard.viewmodels.components.VMName;
import com.moneyfarm.sections.wizard.viewmodels.components.VMNumeric;
import com.moneyfarm.sections.wizard.viewmodels.components.VMOTP;
import com.moneyfarm.sections.wizard.viewmodels.components.VMOnfidoKyc;
import com.moneyfarm.sections.wizard.viewmodels.components.VMParagraph;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPendingActivationPoller;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPhoneAppointment;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPhoneNumber;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPipBeneficiaries;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPipCreationFeedback;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioAmount;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioOverview;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview;
import com.moneyfarm.sections.wizard.viewmodels.components.VMProductIntroductory;
import com.moneyfarm.sections.wizard.viewmodels.components.VMQuestionnaireResults;
import com.moneyfarm.sections.wizard.viewmodels.components.VMSingleSelect;
import com.moneyfarm.sections.wizard.viewmodels.components.VMStepChoice;
import com.moneyfarm.sections.wizard.viewmodels.components.VMSummaryMedia;
import com.moneyfarm.sections.wizard.viewmodels.components.VMSummaryTimeline;
import com.moneyfarm.sections.wizard.viewmodels.components.VMTaxCountry;
import com.moneyfarm.sections.wizard.viewmodels.components.VMText;
import com.moneyfarm.sections.wizard.viewmodels.components.VMThemesSelect;
import com.moneyfarm.sections.wizard.viewmodels.components.VMUpload;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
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
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;
import org.koin.ext.KClassExtKt;

/* compiled from: WizardVMComponentsModule.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"wizardVMComponentsModule", "Lorg/koin/core/module/Module;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class WizardVMComponentsModuleKt {
    public static final Module wizardVMComponentsModule() {
        return ModuleDSLKt.module$default(false, new Function1() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda38
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit wizardVMComponentsModule$lambda$45;
                wizardVMComponentsModule$lambda$45 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45((Module) obj);
                return wizardVMComponentsModule$lambda$45;
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wizardVMComponentsModule$lambda$45(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMActionChoice wizardVMComponentsModule$lambda$45$lambda$0;
                wizardVMComponentsModule$lambda$45$lambda$0 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$0((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$0;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMActionChoice.class), null, function2, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        Function2 function22 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMAddress wizardVMComponentsModule$lambda$45$lambda$1;
                wizardVMComponentsModule$lambda$45$lambda$1 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$1((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$1;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMAddress.class), null, function22, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory2);
        new KoinDefinition(module, factoryInstanceFactory2);
        Function2 function23 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMAlert wizardVMComponentsModule$lambda$45$lambda$2;
                wizardVMComponentsModule$lambda$45$lambda$2 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$2((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$2;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMAlert.class), null, function23, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory3);
        new KoinDefinition(module, factoryInstanceFactory3);
        Function2 function24 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMBirthPlace wizardVMComponentsModule$lambda$45$lambda$3;
                wizardVMComponentsModule$lambda$45$lambda$3 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$3((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$3;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMBirthPlace.class), null, function24, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory4);
        new KoinDefinition(module, factoryInstanceFactory4);
        Function2 function25 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMBoolean wizardVMComponentsModule$lambda$45$lambda$4;
                wizardVMComponentsModule$lambda$45$lambda$4 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$4((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$4;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory5 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMBoolean.class), null, function25, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory5);
        new KoinDefinition(module, factoryInstanceFactory5);
        Function2 function26 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMCitizenships wizardVMComponentsModule$lambda$45$lambda$5;
                wizardVMComponentsModule$lambda$45$lambda$5 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$5((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$5;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory6 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMCitizenships.class), null, function26, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory6);
        new KoinDefinition(module, factoryInstanceFactory6);
        Function2 function27 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda34
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMContactLinks wizardVMComponentsModule$lambda$45$lambda$6;
                wizardVMComponentsModule$lambda$45$lambda$6 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$6((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$6;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory7 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMContactLinks.class), null, function27, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory7);
        new KoinDefinition(module, factoryInstanceFactory7);
        Function2 function28 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda35
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMContractSignature wizardVMComponentsModule$lambda$45$lambda$7;
                wizardVMComponentsModule$lambda$45$lambda$7 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$7((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$7;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory8 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMContractSignature.class), null, function28, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory8);
        new KoinDefinition(module, factoryInstanceFactory8);
        Function2 function29 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda36
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMDate wizardVMComponentsModule$lambda$45$lambda$8;
                wizardVMComponentsModule$lambda$45$lambda$8 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$8((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$8;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory9 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMDate.class), null, function29, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory9);
        new KoinDefinition(module, factoryInstanceFactory9);
        Function2 function210 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMDateTimeDisplay wizardVMComponentsModule$lambda$45$lambda$9;
                wizardVMComponentsModule$lambda$45$lambda$9 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$9((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$9;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory10 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMDateTimeDisplay.class), null, function210, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory10);
        new KoinDefinition(module, factoryInstanceFactory10);
        Function2 function211 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMDirectDebitTransferConfirm wizardVMComponentsModule$lambda$45$lambda$10;
                wizardVMComponentsModule$lambda$45$lambda$10 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$10((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$10;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory11 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMDirectDebitTransferConfirm.class), null, function211, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory11);
        new KoinDefinition(module, factoryInstanceFactory11);
        Function2 function212 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMDisplayValue wizardVMComponentsModule$lambda$45$lambda$11;
                wizardVMComponentsModule$lambda$45$lambda$11 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$11((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$11;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory12 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMDisplayValue.class), null, function212, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory12);
        new KoinDefinition(module, factoryInstanceFactory12);
        Function2 function213 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMDocumentReader wizardVMComponentsModule$lambda$45$lambda$12;
                wizardVMComponentsModule$lambda$45$lambda$12 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$12((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$12;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory13 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMDocumentReader.class), null, function213, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory13);
        new KoinDefinition(module, factoryInstanceFactory13);
        Function2 function214 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda40
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMDownloadLink wizardVMComponentsModule$lambda$45$lambda$13;
                wizardVMComponentsModule$lambda$45$lambda$13 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$13((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$13;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory14 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMDownloadLink.class), null, function214, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory14);
        new KoinDefinition(module, factoryInstanceFactory14);
        Function2 function215 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda41
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMFees wizardVMComponentsModule$lambda$45$lambda$14;
                wizardVMComponentsModule$lambda$45$lambda$14 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$14((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$14;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory15 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMFees.class), null, function215, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory15);
        new KoinDefinition(module, factoryInstanceFactory15);
        Function2 function216 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda42
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMGroupHeader wizardVMComponentsModule$lambda$45$lambda$15;
                wizardVMComponentsModule$lambda$45$lambda$15 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$15((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$15;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory16 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMGroupHeader.class), null, function216, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory16);
        new KoinDefinition(module, factoryInstanceFactory16);
        Function2 function217 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda43
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMIban wizardVMComponentsModule$lambda$45$lambda$16;
                wizardVMComponentsModule$lambda$45$lambda$16 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$16((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$16;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory17 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMIban.class), null, function217, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory17);
        new KoinDefinition(module, factoryInstanceFactory17);
        Function2 function218 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda44
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMInformationBox wizardVMComponentsModule$lambda$45$lambda$17;
                wizardVMComponentsModule$lambda$45$lambda$17 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$17((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$17;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory18 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMInformationBox.class), null, function218, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory18);
        new KoinDefinition(module, factoryInstanceFactory18);
        Function2 function219 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda45
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMLevel wizardVMComponentsModule$lambda$45$lambda$18;
                wizardVMComponentsModule$lambda$45$lambda$18 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$18((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$18;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory19 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMLevel.class), null, function219, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory19);
        new KoinDefinition(module, factoryInstanceFactory19);
        Function2 function220 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMMultiDocumentReader wizardVMComponentsModule$lambda$45$lambda$19;
                wizardVMComponentsModule$lambda$45$lambda$19 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$19((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$19;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory20 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMMultiDocumentReader.class), null, function220, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory20);
        new KoinDefinition(module, factoryInstanceFactory20);
        Function2 function221 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMMultiSelect wizardVMComponentsModule$lambda$45$lambda$20;
                wizardVMComponentsModule$lambda$45$lambda$20 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$20((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$20;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory21 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMMultiSelect.class), null, function221, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory21);
        new KoinDefinition(module, factoryInstanceFactory21);
        Function2 function222 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMName wizardVMComponentsModule$lambda$45$lambda$21;
                wizardVMComponentsModule$lambda$45$lambda$21 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$21((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$21;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory22 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMName.class), null, function222, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory22);
        new KoinDefinition(module, factoryInstanceFactory22);
        Function2 function223 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMNumeric wizardVMComponentsModule$lambda$45$lambda$22;
                wizardVMComponentsModule$lambda$45$lambda$22 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$22((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$22;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory23 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMNumeric.class), null, function223, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory23);
        new KoinDefinition(module, factoryInstanceFactory23);
        Function2 function224 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMOnfidoKyc wizardVMComponentsModule$lambda$45$lambda$23;
                wizardVMComponentsModule$lambda$45$lambda$23 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$23((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$23;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory24 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMOnfidoKyc.class), null, function224, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory24);
        new KoinDefinition(module, factoryInstanceFactory24);
        Function2 function225 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMOTP wizardVMComponentsModule$lambda$45$lambda$24;
                wizardVMComponentsModule$lambda$45$lambda$24 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$24((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$24;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory25 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMOTP.class), null, function225, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory25);
        new KoinDefinition(module, factoryInstanceFactory25);
        Function2 function226 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMParagraph wizardVMComponentsModule$lambda$45$lambda$25;
                wizardVMComponentsModule$lambda$45$lambda$25 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$25((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$25;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory26 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMParagraph.class), null, function226, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory26);
        new KoinDefinition(module, factoryInstanceFactory26);
        Function2 function227 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMPendingActivationPoller wizardVMComponentsModule$lambda$45$lambda$26;
                wizardVMComponentsModule$lambda$45$lambda$26 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$26((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$26;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory27 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMPendingActivationPoller.class), null, function227, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory27);
        new KoinDefinition(module, factoryInstanceFactory27);
        Function2 function228 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMPhoneAppointment wizardVMComponentsModule$lambda$45$lambda$28;
                wizardVMComponentsModule$lambda$45$lambda$28 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$28((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$28;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory28 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMPhoneAppointment.class), null, function228, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory28);
        new KoinDefinition(module, factoryInstanceFactory28);
        Function2 function229 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMPhoneNumber wizardVMComponentsModule$lambda$45$lambda$29;
                wizardVMComponentsModule$lambda$45$lambda$29 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$29((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$29;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory29 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMPhoneNumber.class), null, function229, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory29);
        new KoinDefinition(module, factoryInstanceFactory29);
        Function2 function230 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMPipBeneficiaries wizardVMComponentsModule$lambda$45$lambda$30;
                wizardVMComponentsModule$lambda$45$lambda$30 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$30((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$30;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory30 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMPipBeneficiaries.class), null, function230, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory30);
        new KoinDefinition(module, factoryInstanceFactory30);
        Function2 function231 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMPipCreationFeedback wizardVMComponentsModule$lambda$45$lambda$31;
                wizardVMComponentsModule$lambda$45$lambda$31 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$31((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$31;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory31 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMPipCreationFeedback.class), null, function231, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory31);
        new KoinDefinition(module, factoryInstanceFactory31);
        Function2 function232 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMPortfolioAmount wizardVMComponentsModule$lambda$45$lambda$32;
                wizardVMComponentsModule$lambda$45$lambda$32 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$32((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$32;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory32 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMPortfolioAmount.class), null, function232, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory32);
        new KoinDefinition(module, factoryInstanceFactory32);
        Function2 function233 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMPortfolioOverview wizardVMComponentsModule$lambda$45$lambda$33;
                wizardVMComponentsModule$lambda$45$lambda$33 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$33((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$33;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory33 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMPortfolioOverview.class), null, function233, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory33);
        new KoinDefinition(module, factoryInstanceFactory33);
        Function2 function234 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMPortfolioRecommendationPreview wizardVMComponentsModule$lambda$45$lambda$34;
                wizardVMComponentsModule$lambda$45$lambda$34 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$34((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$34;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory34 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMPortfolioRecommendationPreview.class), null, function234, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory34);
        new KoinDefinition(module, factoryInstanceFactory34);
        Function2 function235 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMProductIntroductory wizardVMComponentsModule$lambda$45$lambda$35;
                wizardVMComponentsModule$lambda$45$lambda$35 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$35((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$35;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory35 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMProductIntroductory.class), null, function235, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory35);
        new KoinDefinition(module, factoryInstanceFactory35);
        Function2 function236 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMQuestionnaireResults wizardVMComponentsModule$lambda$45$lambda$36;
                wizardVMComponentsModule$lambda$45$lambda$36 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$36((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$36;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory36 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMQuestionnaireResults.class), null, function236, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory36);
        new KoinDefinition(module, factoryInstanceFactory36);
        Function2 function237 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMSingleSelect wizardVMComponentsModule$lambda$45$lambda$37;
                wizardVMComponentsModule$lambda$45$lambda$37 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$37((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$37;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory37 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMSingleSelect.class), null, function237, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory37);
        new KoinDefinition(module, factoryInstanceFactory37);
        Function2 function238 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMStepChoice wizardVMComponentsModule$lambda$45$lambda$38;
                wizardVMComponentsModule$lambda$45$lambda$38 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$38((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$38;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory38 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMStepChoice.class), null, function238, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory38);
        new KoinDefinition(module, factoryInstanceFactory38);
        Function2 function239 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMSummaryMedia wizardVMComponentsModule$lambda$45$lambda$39;
                wizardVMComponentsModule$lambda$45$lambda$39 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$39((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$39;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory39 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMSummaryMedia.class), null, function239, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory39);
        new KoinDefinition(module, factoryInstanceFactory39);
        Function2 function240 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMSummaryTimeline wizardVMComponentsModule$lambda$45$lambda$40;
                wizardVMComponentsModule$lambda$45$lambda$40 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$40((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$40;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory40 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMSummaryTimeline.class), null, function240, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory40);
        new KoinDefinition(module, factoryInstanceFactory40);
        Function2 function241 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMTaxCountry wizardVMComponentsModule$lambda$45$lambda$41;
                wizardVMComponentsModule$lambda$45$lambda$41 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$41((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$41;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory41 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMTaxCountry.class), null, function241, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory41);
        new KoinDefinition(module, factoryInstanceFactory41);
        Function2 function242 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMText wizardVMComponentsModule$lambda$45$lambda$42;
                wizardVMComponentsModule$lambda$45$lambda$42 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$42((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$42;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory42 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMText.class), null, function242, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory42);
        new KoinDefinition(module, factoryInstanceFactory42);
        Function2 function243 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMUpload wizardVMComponentsModule$lambda$45$lambda$43;
                wizardVMComponentsModule$lambda$45$lambda$43 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$43((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$43;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory43 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMUpload.class), null, function243, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory43);
        new KoinDefinition(module, factoryInstanceFactory43);
        Function2 function244 = new Function2() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMThemesSelect wizardVMComponentsModule$lambda$45$lambda$44;
                wizardVMComponentsModule$lambda$45$lambda$44 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$44((Scope) obj, (ParametersHolder) obj2);
                return wizardVMComponentsModule$lambda$45$lambda$44;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory44 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMThemesSelect.class), null, function244, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory44);
        new KoinDefinition(module, factoryInstanceFactory44);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMActionChoice wizardVMComponentsModule$lambda$45$lambda$0(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMActionChoice(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMAddress wizardVMComponentsModule$lambda$45$lambda$1(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMAddress(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMAlert wizardVMComponentsModule$lambda$45$lambda$2(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMAlert(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMBirthPlace wizardVMComponentsModule$lambda$45$lambda$3(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMBirthPlace(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMBoolean wizardVMComponentsModule$lambda$45$lambda$4(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMBoolean(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMCitizenships wizardVMComponentsModule$lambda$45$lambda$5(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMCitizenships(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMContactLinks wizardVMComponentsModule$lambda$45$lambda$6(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMContactLinks(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4, (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (AppRouter) factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMContractSignature wizardVMComponentsModule$lambda$45$lambda$7(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMContractSignature(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMDate wizardVMComponentsModule$lambda$45$lambda$8(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMDate(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMDateTimeDisplay wizardVMComponentsModule$lambda$45$lambda$9(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMDateTimeDisplay(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMDirectDebitTransferConfirm wizardVMComponentsModule$lambda$45$lambda$10(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMDirectDebitTransferConfirm(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMDisplayValue wizardVMComponentsModule$lambda$45$lambda$11(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMDisplayValue(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMDocumentReader wizardVMComponentsModule$lambda$45$lambda$12(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMDocumentReader(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMDownloadLink wizardVMComponentsModule$lambda$45$lambda$13(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMDownloadLink(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMFees wizardVMComponentsModule$lambda$45$lambda$14(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMFees(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (PromotionsRepository) factory.get(Reflection.getOrCreateKotlinClass(PromotionsRepository.class), null, null), (GetCustomManagementFeesUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetCustomManagementFeesUseCase.class), null, null), (GetStaticFeesUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetStaticFeesUseCase.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMGroupHeader wizardVMComponentsModule$lambda$45$lambda$15(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMGroupHeader(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMIban wizardVMComponentsModule$lambda$45$lambda$16(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMIban(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMInformationBox wizardVMComponentsModule$lambda$45$lambda$17(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMInformationBox(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMLevel wizardVMComponentsModule$lambda$45$lambda$18(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMLevel(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMMultiDocumentReader wizardVMComponentsModule$lambda$45$lambda$19(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMMultiDocumentReader(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMMultiSelect wizardVMComponentsModule$lambda$45$lambda$20(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMMultiSelect(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMName wizardVMComponentsModule$lambda$45$lambda$21(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMName(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMNumeric wizardVMComponentsModule$lambda$45$lambda$22(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMNumeric(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMOnfidoKyc wizardVMComponentsModule$lambda$45$lambda$23(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMOnfidoKyc(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMOTP wizardVMComponentsModule$lambda$45$lambda$24(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMOTP(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4, (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMParagraph wizardVMComponentsModule$lambda$45$lambda$25(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMParagraph(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMPendingActivationPoller wizardVMComponentsModule$lambda$45$lambda$26(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMPendingActivationPoller(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMPhoneAppointment wizardVMComponentsModule$lambda$45$lambda$28(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
        }
        return new VMPhoneAppointment(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (AppointmentRepository) factory.get(Reflection.getOrCreateKotlinClass(AppointmentRepository.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (ContactUsViewModel) factory.get(Reflection.getOrCreateKotlinClass(ContactUsViewModel.class), null, new Function0() { // from class: com.moneyfarm.core.di.WizardVMComponentsModuleKt$$ExternalSyntheticLambda39
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder wizardVMComponentsModule$lambda$45$lambda$28$lambda$27;
                wizardVMComponentsModule$lambda$45$lambda$28$lambda$27 = WizardVMComponentsModuleKt.wizardVMComponentsModule$lambda$45$lambda$28$lambda$27();
                return wizardVMComponentsModule$lambda$45$lambda$28$lambda$27;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder wizardVMComponentsModule$lambda$45$lambda$28$lambda$27() {
        return ParametersHolderKt.parametersOf(false, ContactUsViewModel.Holder.Generic);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMPhoneNumber wizardVMComponentsModule$lambda$45$lambda$29(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMPhoneNumber(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMPipBeneficiaries wizardVMComponentsModule$lambda$45$lambda$30(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMPipBeneficiaries(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMPipCreationFeedback wizardVMComponentsModule$lambda$45$lambda$31(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMPipCreationFeedback(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMPortfolioAmount wizardVMComponentsModule$lambda$45$lambda$32(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMPortfolioAmount(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMPortfolioOverview wizardVMComponentsModule$lambda$45$lambda$33(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMPortfolioOverview(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMProductIntroductory wizardVMComponentsModule$lambda$45$lambda$35(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMProductIntroductory(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMQuestionnaireResults wizardVMComponentsModule$lambda$45$lambda$36(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMQuestionnaireResults(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMSingleSelect wizardVMComponentsModule$lambda$45$lambda$37(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMSingleSelect(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMStepChoice wizardVMComponentsModule$lambda$45$lambda$38(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMStepChoice(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMSummaryMedia wizardVMComponentsModule$lambda$45$lambda$39(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMSummaryMedia(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMSummaryTimeline wizardVMComponentsModule$lambda$45$lambda$40(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMSummaryTimeline(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMTaxCountry wizardVMComponentsModule$lambda$45$lambda$41(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMTaxCountry(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMText wizardVMComponentsModule$lambda$45$lambda$42(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMText(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMUpload wizardVMComponentsModule$lambda$45$lambda$43(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Application application = (Application) factory.get(Reflection.getOrCreateKotlinClass(Application.class), null, null);
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMUpload(application, str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMThemesSelect wizardVMComponentsModule$lambda$45$lambda$44(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
        if (orNull2 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
        Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
        if (orNull3 == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
        }
        WizardComponent wizardComponent = (WizardComponent) orNull3;
        Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
        if (orNull4 != null) {
            return new VMThemesSelect(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4, (InvestmentStyleMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentStyleMapper.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMPortfolioRecommendationPreview wizardVMComponentsModule$lambda$45$lambda$34(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull != null) {
            String str = (String) orNull;
            Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class));
            if (orNull2 != null) {
                VMComponent.WizardFlowInfo wizardFlowInfo = (VMComponent.WizardFlowInfo) orNull2;
                Object orNull3 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardComponent.class));
                if (orNull3 != null) {
                    WizardComponent wizardComponent = (WizardComponent) orNull3;
                    Object orNull4 = params.getOrNull(Reflection.getOrCreateKotlinClass(WizardManager.class));
                    if (orNull4 != null) {
                        return new VMPortfolioRecommendationPreview(str, wizardFlowInfo, wizardComponent, (WizardManager) orNull4, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (InvestmentAllocationMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentAllocationMapper.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (PortfolioRecommendationRepository) factory.get(Reflection.getOrCreateKotlinClass(PortfolioRecommendationRepository.class), null, null), (PackagesRepository) factory.get(Reflection.getOrCreateKotlinClass(PackagesRepository.class), null, null), (GetStaticFeesUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetStaticFeesUseCase.class), null, null), (AppRouter) factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null), (ProductMapper) factory.get(Reflection.getOrCreateKotlinClass(ProductMapper.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
                    }
                    throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardManager.class)) + '\'');
                }
                throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(WizardComponent.class)) + '\'');
            }
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VMComponent.WizardFlowInfo.class)) + '\'');
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
    }
}
