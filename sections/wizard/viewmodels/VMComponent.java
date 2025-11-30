package com.moneyfarm.sections.wizard.viewmodels;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.data.legacy.WizardDependency;
import com.moneyfarm.data.legacy.WizardEvent;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.pension.add.AddPensionActivity;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.WizardResourceImage;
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
import com.moneyfarm.sections.wizard.viewmodels.components.VMTest;
import com.moneyfarm.sections.wizard.viewmodels.components.VMText;
import com.moneyfarm.sections.wizard.viewmodels.components.VMThemesSelect;
import com.moneyfarm.sections.wizard.viewmodels.components.VMUpload;
import com.salesforce.marketingcloud.config.a;
import io.sentry.protocol.Message;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.apache.commons.text.StringSubstitutor;
import org.koin.core.Koin;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.mp.KoinPlatformTools;

/* compiled from: VMComponent.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\b\u0004\b\u0017\u0018\u0000 P2\u00020\u00012\u00020\u0002:\u0003PQRB'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0004J\b\u00102\u001a\u00020$H\u0016J\u0010\u00103\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0004H\u0016J\u0012\u00105\u001a\u0004\u0018\u0001062\u0006\u00104\u001a\u00020\u0004H\u0016J\u0018\u00107\u001a\u0002082\u0006\u00104\u001a\u00020\u00042\b\u00109\u001a\u0004\u0018\u000106J\u000e\u0010H\u001a\b\u0012\u0004\u0012\u00020$0<H\u0016J\u0006\u0010I\u001a\u00020$J\b\u0010J\u001a\u000208H\u0016J\u0006\u0010K\u001a\u00020$J&\u0010L\u001a\u0002082\u0006\u0010M\u001a\u00020\u00042\u0016\b\u0002\u0010N\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u000206\u0018\u00010OR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000eR\u0011\u0010\u001d\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000eR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b \u0010\u000eR\u0014\u0010!\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u000eR\u0011\u0010#\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0019\u0010'\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(8F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b,\u0010&R\u0013\u0010-\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b.\u0010\u000eR=\u0010:\u001a%\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002080<¢\u0006\f\b=\u0012\b\b1\u0012\u0004\b\b(>\u0012\u0004\u0012\u000208\u0018\u00010;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR \u0010C\u001a\b\u0012\u0004\u0012\u00020$0<X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006S"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "Landroidx/lifecycle/ViewModel;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponentDelegate;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "getKeyPrefix", "()Ljava/lang/String;", "getWizardFlowInfo", "()Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "getComponent", "()Lcom/moneyfarm/data/legacy/WizardComponent;", "getManager", "()Lcom/moneyfarm/sections/wizard/WizardManager;", "id", "getId", "type", "Lcom/moneyfarm/data/legacy/WizardComponent$Type;", "getType", "()Lcom/moneyfarm/data/legacy/WizardComponent$Type;", "titleKey", "getTitleKey", "title", "getTitle", "markdownKey", "getMarkdownKey", "markdown", "getMarkdown", "hasMarkdown", "", "getHasMarkdown", "()Z", "dependsOn", "", "Lcom/moneyfarm/data/legacy/WizardDependency;", "getDependsOn", "()Ljava/util/List;", "isMandatory", "debugType", "getDebugType", "getResourceImage", "Lcom/moneyfarm/sections/wizard/WizardResourceImage;", "name", "supportsProgress", "getKey", "key", "getParam", "", "setParam", "", "value", "onContinue", "Lkotlin/Function1;", "Lkotlin/Function0;", "Lkotlin/ParameterName;", "onComplete", "getOnContinue", "()Lkotlin/jvm/functions/Function1;", "setOnContinue", "(Lkotlin/jvm/functions/Function1;)V", "validator", "getValidator", "()Lkotlin/jvm/functions/Function0;", "setValidator", "(Lkotlin/jvm/functions/Function0;)V", "initValidator", "hasValidatorAndIsValid", "onClearStorage", "isHidden", "trackComponentEvent", a.h, Message.JsonKeys.PARAMS, "", "Companion", "VMDefinition", "WizardFlowInfo", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class VMComponent extends ViewModel implements VMComponentDelegate {
    private final WizardComponent component;
    private final String keyPrefix;
    private final WizardManager manager;
    private Function1<? super Function0<Unit>, Unit> onContinue;
    private Function0<Boolean> validator;
    private final WizardFlowInfo wizardFlowInfo;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$2() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean validator$lambda$1() {
        return true;
    }

    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.VMComponent$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$2;
                initValidator$lambda$2 = VMComponent.initValidator$lambda$2();
                return Boolean.valueOf(initValidator$lambda$2);
            }
        };
    }

    public void onClearStorage() {
    }

    public boolean supportsProgress() {
        return true;
    }

    public final WizardComponent getComponent() {
        return this.component;
    }

    public final String getKeyPrefix() {
        return this.keyPrefix;
    }

    public final WizardManager getManager() {
        return this.manager;
    }

    public final WizardFlowInfo getWizardFlowInfo() {
        return this.wizardFlowInfo;
    }

    public VMComponent(String keyPrefix, WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.keyPrefix = keyPrefix;
        this.wizardFlowInfo = wizardFlowInfo;
        this.component = component;
        this.manager = manager;
        this.validator = new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.VMComponent$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean validator$lambda$1;
                validator$lambda$1 = VMComponent.validator$lambda$1();
                return Boolean.valueOf(validator$lambda$1);
            }
        };
    }

    /* compiled from: VMComponent.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000eJ&\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$Companion;", "", "<init>", "()V", "wrap", "", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "components", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "get", "component", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {

        /* compiled from: VMComponent.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[WizardComponent.Type.values().length];
                try {
                    iArr[WizardComponent.Type.ActionChoice.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WizardComponent.Type.Address.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WizardComponent.Type.Alert.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[WizardComponent.Type.BirthPlace.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[WizardComponent.Type.Boolean.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[WizardComponent.Type.Citizenships.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[WizardComponent.Type.ContactLinks.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[WizardComponent.Type.ContractSignature.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[WizardComponent.Type.Date.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[WizardComponent.Type.DateTimeDisplay.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[WizardComponent.Type.DirectDebitTransferConfirm.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[WizardComponent.Type.DisplayValue.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[WizardComponent.Type.DocumentReader.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[WizardComponent.Type.DownloadLink.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[WizardComponent.Type.Fees.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[WizardComponent.Type.GroupHeader.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[WizardComponent.Type.Iban.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[WizardComponent.Type.InformationBox.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[WizardComponent.Type.Level.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[WizardComponent.Type.MultiDocumentReader.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                try {
                    iArr[WizardComponent.Type.MultiSelect.ordinal()] = 21;
                } catch (NoSuchFieldError unused21) {
                }
                try {
                    iArr[WizardComponent.Type.Name.ordinal()] = 22;
                } catch (NoSuchFieldError unused22) {
                }
                try {
                    iArr[WizardComponent.Type.Numeric.ordinal()] = 23;
                } catch (NoSuchFieldError unused23) {
                }
                try {
                    iArr[WizardComponent.Type.OnfidoKyc.ordinal()] = 24;
                } catch (NoSuchFieldError unused24) {
                }
                try {
                    iArr[WizardComponent.Type.OTP.ordinal()] = 25;
                } catch (NoSuchFieldError unused25) {
                }
                try {
                    iArr[WizardComponent.Type.Paragraph.ordinal()] = 26;
                } catch (NoSuchFieldError unused26) {
                }
                try {
                    iArr[WizardComponent.Type.PendingActivationPoller.ordinal()] = 27;
                } catch (NoSuchFieldError unused27) {
                }
                try {
                    iArr[WizardComponent.Type.PhoneAppointment.ordinal()] = 28;
                } catch (NoSuchFieldError unused28) {
                }
                try {
                    iArr[WizardComponent.Type.PhoneNumber.ordinal()] = 29;
                } catch (NoSuchFieldError unused29) {
                }
                try {
                    iArr[WizardComponent.Type.PipBeneficiaries.ordinal()] = 30;
                } catch (NoSuchFieldError unused30) {
                }
                try {
                    iArr[WizardComponent.Type.PipCreationFeedback.ordinal()] = 31;
                } catch (NoSuchFieldError unused31) {
                }
                try {
                    iArr[WizardComponent.Type.PortfolioAmount.ordinal()] = 32;
                } catch (NoSuchFieldError unused32) {
                }
                try {
                    iArr[WizardComponent.Type.PortfolioOverview.ordinal()] = 33;
                } catch (NoSuchFieldError unused33) {
                }
                try {
                    iArr[WizardComponent.Type.PortfolioRecommendationPreview.ordinal()] = 34;
                } catch (NoSuchFieldError unused34) {
                }
                try {
                    iArr[WizardComponent.Type.ProductIntroductory.ordinal()] = 35;
                } catch (NoSuchFieldError unused35) {
                }
                try {
                    iArr[WizardComponent.Type.QuestionnaireResults.ordinal()] = 36;
                } catch (NoSuchFieldError unused36) {
                }
                try {
                    iArr[WizardComponent.Type.SingleSelect.ordinal()] = 37;
                } catch (NoSuchFieldError unused37) {
                }
                try {
                    iArr[WizardComponent.Type.StepChoice.ordinal()] = 38;
                } catch (NoSuchFieldError unused38) {
                }
                try {
                    iArr[WizardComponent.Type.SummaryMedia.ordinal()] = 39;
                } catch (NoSuchFieldError unused39) {
                }
                try {
                    iArr[WizardComponent.Type.SummaryTimeline.ordinal()] = 40;
                } catch (NoSuchFieldError unused40) {
                }
                try {
                    iArr[WizardComponent.Type.TaxCountry.ordinal()] = 41;
                } catch (NoSuchFieldError unused41) {
                }
                try {
                    iArr[WizardComponent.Type.ThemesSelect.ordinal()] = 42;
                } catch (NoSuchFieldError unused42) {
                }
                try {
                    iArr[WizardComponent.Type.Text.ordinal()] = 43;
                } catch (NoSuchFieldError unused43) {
                }
                try {
                    iArr[WizardComponent.Type.Upload.ordinal()] = 44;
                } catch (NoSuchFieldError unused44) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<VMComponent> wrap(String keyPrefix, WizardFlowInfo wizardFlowInfo, List<WizardComponent> components, WizardManager manager) {
            List filterNotNull;
            Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
            Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
            Intrinsics.checkNotNullParameter(manager, "manager");
            ArrayList arrayList = new ArrayList();
            if (components != null && (filterNotNull = CollectionsKt.filterNotNull(components)) != null) {
                List list = filterNotNull;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Boolean.valueOf(arrayList.add(VMComponent.INSTANCE.get(keyPrefix, wizardFlowInfo, (WizardComponent) it.next(), manager))));
                }
            }
            return arrayList;
        }

        public final VMComponent get(String keyPrefix, WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
            VMDefinition vMDefinition;
            VMComponent vMComponent;
            Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
            Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
            Intrinsics.checkNotNullParameter(component, "component");
            Intrinsics.checkNotNullParameter(manager, "manager");
            WizardComponent.Type type = component.getType();
            switch (type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                case 1:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMActionChoice.class));
                    break;
                case 2:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMAddress.class));
                    break;
                case 3:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMAlert.class));
                    break;
                case 4:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMBirthPlace.class));
                    break;
                case 5:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMBoolean.class));
                    break;
                case 6:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMCitizenships.class));
                    break;
                case 7:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMContactLinks.class));
                    break;
                case 8:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMContractSignature.class));
                    break;
                case 9:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMDate.class));
                    break;
                case 10:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMDateTimeDisplay.class));
                    break;
                case 11:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMDirectDebitTransferConfirm.class));
                    break;
                case 12:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMDisplayValue.class));
                    break;
                case 13:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMDocumentReader.class));
                    break;
                case 14:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMDownloadLink.class));
                    break;
                case 15:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMFees.class));
                    break;
                case 16:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMGroupHeader.class));
                    break;
                case 17:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMIban.class));
                    break;
                case 18:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMInformationBox.class));
                    break;
                case 19:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMLevel.class));
                    break;
                case 20:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMMultiDocumentReader.class));
                    break;
                case 21:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMMultiSelect.class));
                    break;
                case 22:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMName.class));
                    break;
                case 23:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMNumeric.class));
                    break;
                case 24:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMOnfidoKyc.class));
                    break;
                case 25:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMOTP.class));
                    break;
                case 26:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMParagraph.class));
                    break;
                case 27:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMPendingActivationPoller.class));
                    break;
                case 28:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMPhoneAppointment.class));
                    break;
                case 29:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMPhoneNumber.class));
                    break;
                case 30:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMPipBeneficiaries.class));
                    break;
                case 31:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMPipCreationFeedback.class));
                    break;
                case 32:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMPortfolioAmount.class));
                    break;
                case 33:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMPortfolioOverview.class));
                    break;
                case 34:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMPortfolioRecommendationPreview.class));
                    break;
                case 35:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMProductIntroductory.class));
                    break;
                case 36:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMQuestionnaireResults.class));
                    break;
                case 37:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMSingleSelect.class));
                    break;
                case 38:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMStepChoice.class));
                    break;
                case 39:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMSummaryMedia.class));
                    break;
                case 40:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMSummaryTimeline.class));
                    break;
                case 41:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMTaxCountry.class));
                    break;
                case 42:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMThemesSelect.class));
                    break;
                case 43:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMText.class));
                    break;
                case 44:
                    vMDefinition = new VMDefinition(Reflection.getOrCreateKotlinClass(VMUpload.class));
                    break;
                default:
                    vMDefinition = null;
                    break;
            }
            return (vMDefinition == null || (vMComponent = vMDefinition.get(keyPrefix, wizardFlowInfo, component, manager)) == null) ? new VMTest(keyPrefix, wizardFlowInfo, component, manager).collapsed(true) : vMComponent;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VMComponent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$VMDefinition;", "VM", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "", "kClass", "Lkotlin/reflect/KClass;", "<init>", "(Lkotlin/reflect/KClass;)V", "get", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class VMDefinition<VM extends VMComponent> {
        private final KClass<VM> kClass;

        public VMDefinition(KClass<VM> kClass) {
            Intrinsics.checkNotNullParameter(kClass, "kClass");
            this.kClass = kClass;
        }

        public final VM get(final String keyPrefix, final WizardFlowInfo wizardFlowInfo, final WizardComponent component, final WizardManager manager) {
            Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
            Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
            Intrinsics.checkNotNullParameter(component, "component");
            Intrinsics.checkNotNullParameter(manager, "manager");
            return (VM) Koin.get$default(KoinPlatformTools.INSTANCE.defaultContext().get(), this.kClass, null, new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.VMComponent$VMDefinition$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ParametersHolder parametersHolder;
                    parametersHolder = VMComponent.VMDefinition.get$lambda$0(keyPrefix, wizardFlowInfo, component, manager);
                    return parametersHolder;
                }
            }, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ParametersHolder get$lambda$0(String str, WizardFlowInfo wizardFlowInfo, WizardComponent wizardComponent, WizardManager wizardManager) {
            return ParametersHolderKt.parametersOf(str, wizardFlowInfo, wizardComponent, wizardManager);
        }
    }

    public final String getId() {
        return this.component.getId();
    }

    public final WizardComponent.Type getType() {
        return this.component.getType();
    }

    public final String getTitleKey() {
        return this.component.getTitle();
    }

    public final String getTitle() {
        return MfS.INSTANCE.smithers(getTitleKey(), new MfSParam[0]);
    }

    public final String getMarkdownKey() {
        Object param = getParam("markdown");
        if (param instanceof String) {
            return (String) param;
        }
        return null;
    }

    public String getMarkdown() {
        return MfS.INSTANCE.smithers(getMarkdownKey(), new MfSParam[0]);
    }

    public final boolean getHasMarkdown() {
        String markdownKey = getMarkdownKey();
        return (markdownKey == null || markdownKey.length() <= 0 || Intrinsics.areEqual(MfS.INSTANCE.smithers(markdownKey, new MfSParam[0]), markdownKey)) ? false : true;
    }

    public final List<WizardDependency> getDependsOn() {
        return this.component.getDependsOn();
    }

    public final boolean isMandatory() {
        return this.component.isMandatory();
    }

    public final String getDebugType() {
        return this.component.debugType();
    }

    public String getKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return StringSubstitutor.DEFAULT_VAR_START + this.keyPrefix + FileUtils.HIDDEN_PREFIX + getId() + FileUtils.HIDDEN_PREFIX + key + StringSubstitutor.DEFAULT_VAR_END;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponentDelegate
    public Object getParam(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, Object> params = this.component.getParams();
        Object obj = params != null ? params.get(key) : null;
        if (!(obj instanceof String)) {
            return obj;
        }
        String str = (String) obj;
        return (StringsKt.startsWith$default(str, StringSubstitutor.DEFAULT_VAR_START, false, 2, (Object) null) && StringsKt.endsWith$default(str, StringSubstitutor.DEFAULT_VAR_END, false, 2, (Object) null)) ? this.manager.getValue(str) : obj;
    }

    public final void setParam(String key, Object value) {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, Object> params = this.component.getParams();
        if (params == null || (linkedHashMap = MapsKt.toMutableMap(params)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        linkedHashMap.put(key, value);
        this.component.setParams(linkedHashMap);
    }

    public final Function1<Function0<Unit>, Unit> getOnContinue() {
        return this.onContinue;
    }

    public final void setOnContinue(Function1<? super Function0<Unit>, Unit> function1) {
        this.onContinue = function1;
    }

    public final Function0<Boolean> getValidator() {
        return this.validator;
    }

    public final void setValidator(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.validator = function0;
    }

    public final boolean hasValidatorAndIsValid() {
        return getType() == WizardComponent.Type.GroupHeader || this.validator.invoke().booleanValue();
    }

    public final boolean isHidden() {
        List<WizardDependency> dependsOn = this.component.getDependsOn();
        if (dependsOn == null) {
            return false;
        }
        for (WizardDependency wizardDependency : dependsOn) {
            String field = wizardDependency.getField();
            if (!wizardDependency.validate(field != null ? this.manager.getValue(field) : null)) {
                onClearStorage();
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackComponentEvent$default(VMComponent vMComponent, String str, Map map, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackComponentEvent");
        }
        if ((i & 2) != 0) {
            map = null;
        }
        vMComponent.trackComponentEvent(str, map);
    }

    public final void trackComponentEvent(String eventName, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String str = this.wizardFlowInfo.getTrackingPrefix() + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + this.component.getId() + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + eventName;
        this.manager.track(new TrackableEvent.WizardEventAction(new WizardEvent(str, "wizard-" + this.wizardFlowInfo.getWizardId(), str, params)));
    }

    /* compiled from: VMComponent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "", "wizardId", "", "flowId", AddPensionActivity.STEP_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getWizardId", "()Ljava/lang/String;", "getFlowId", "getStepId", "trackingPrefix", "getTrackingPrefix", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class WizardFlowInfo {
        public static final int $stable = 0;
        private final String flowId;
        private final String stepId;
        private final String trackingPrefix;
        private final String wizardId;

        public WizardFlowInfo(String wizardId, String str, String str2) {
            Intrinsics.checkNotNullParameter(wizardId, "wizardId");
            this.wizardId = wizardId;
            this.flowId = str;
            this.stepId = str2;
            this.trackingPrefix = wizardId + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + str + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + str2;
        }

        public final String getFlowId() {
            return this.flowId;
        }

        public final String getStepId() {
            return this.stepId;
        }

        public final String getWizardId() {
            return this.wizardId;
        }

        public final String getTrackingPrefix() {
            return this.trackingPrefix;
        }
    }

    public final WizardResourceImage getResourceImage(String name) {
        WizardResourceImage wizardResourceImage;
        WizardResourceImage[] values = WizardResourceImage.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                wizardResourceImage = null;
                break;
            }
            wizardResourceImage = values[i];
            WizardResourceImage wizardResourceImage2 = wizardResourceImage;
            if (name != null && StringsKt.equals(name, wizardResourceImage2.getKey(), true)) {
                break;
            }
            i++;
        }
        WizardResourceImage wizardResourceImage3 = wizardResourceImage;
        return wizardResourceImage3 == null ? WizardResourceImage.Undefined : wizardResourceImage3;
    }
}
