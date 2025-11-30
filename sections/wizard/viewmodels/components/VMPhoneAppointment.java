package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.appointment.AppointmentEntity;
import com.moneyfarm.domain.repository.AppointmentRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.contacts.ContactUsViewModel;
import com.moneyfarm.sections.contacts.UiState;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.ui.viewmodels.VMCellPhoneAppointment;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: VMPhoneAppointment.kt */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0006\u008e\u0001\u008f\u0001\u0090\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016J\b\u0010#\u001a\u00020$H\u0016J\u0012\u0010B\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010C\u001a\u00020\"J\b\u0010D\u001a\u00020\"H\u0007J\b\u0010E\u001a\u0004\u0018\u00010\u0003J\b\u0010F\u001a\u0004\u0018\u00010\u0003J\b\u0010G\u001a\u0004\u0018\u00010\u0003J\n\u0010H\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010I\u001a\u00020\u0003H\u0007J\u0006\u0010J\u001a\u00020KJ\u0010\u0010L\u001a\u00020$2\b\u0010M\u001a\u0004\u0018\u00010\u0003J\u0010\u0010N\u001a\u00020$2\b\u0010M\u001a\u0004\u0018\u00010\u0003J\u0010\u0010O\u001a\u00020$2\b\u0010M\u001a\u0004\u0018\u00010\u0003J\u0010\u0010P\u001a\u00020$2\b\u0010M\u001a\u0004\u0018\u00010KJ\b\u0010Q\u001a\u0004\u0018\u00010\u0003J\u0010\u0010R\u001a\u00020$2\b\u0010S\u001a\u0004\u0018\u00010\u0003J\b\u0010T\u001a\u0004\u0018\u00010UJ\u000e\u0010V\u001a\u00020$2\u0006\u0010W\u001a\u00020UJ\b\u0010X\u001a\u00020$H\u0007J\u0007\u0010\u0088\u0001\u001a\u00020$J\u0007\u0010\u0089\u0001\u001a\u00020$J\u0007\u0010\u008a\u0001\u001a\u00020$J\u0007\u0010\u008b\u0001\u001a\u00020$J\u0016\u0010\u008c\u0001\u001a\u00020$2\r\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020\"0!R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010%\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b)\u0010'R\u0011\u0010*\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b+\u0010'R\u0011\u0010,\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b-\u0010'R\u0011\u0010.\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b/\u0010'R\u0011\u00100\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b1\u0010'R\u0011\u00102\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b3\u0010'R\u0011\u00104\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b5\u0010'R\u0011\u00106\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b7\u0010'R\u0011\u00108\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b9\u0010'R\u0011\u0010:\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b;\u0010'R\u0011\u0010<\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b=\u0010'R\u0011\u0010>\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b?\u0010'R\u0011\u0010@\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bA\u0010'R\"\u0010Y\u001a\b\u0012\u0004\u0012\u00020\"0Z8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010_\u001a\b\u0012\u0004\u0012\u00020\"0`8F¢\u0006\u0006\u001a\u0004\ba\u0010bR(\u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020e0d0Z8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bf\u0010\\\u001a\u0004\bg\u0010^R\u001d\u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020e0d0`8F¢\u0006\u0006\u001a\u0004\bi\u0010bR(\u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0d0Z8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bk\u0010\\\u001a\u0004\bl\u0010^R\u001d\u0010m\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0d0`8F¢\u0006\u0006\u001a\u0004\bn\u0010bR(\u0010o\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0d0Z8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bp\u0010\\\u001a\u0004\bq\u0010^R\u001d\u0010r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0d0`8F¢\u0006\u0006\u001a\u0004\bs\u0010bR\u0014\u0010t\u001a\b\u0012\u0004\u0012\u00020$0uX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010v\u001a\b\u0012\u0004\u0012\u00020$0w¢\u0006\b\n\u0000\u001a\u0004\bx\u0010yR\u0017\u0010z\u001a\b\u0012\u0004\u0012\u00020|0{8F¢\u0006\u0006\u001a\u0004\b}\u0010~R\u0019\u0010\u007f\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010w8F¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010yR \u0010\u0082\u0001\u001a\u0013\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010\u0084\u00010\u0083\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0086\u0001\u001a\u0012\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010\u0084\u00010{¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010~¨\u0006\u0091\u0001"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPhoneAppointment;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "appointmentRepository", "Lcom/moneyfarm/domain/repository/AppointmentRepository;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "contactUsViewModel", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/repository/AppointmentRepository;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/sections/contacts/ContactUsViewModel;)V", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "getAppointmentRepository", "()Lcom/moneyfarm/domain/repository/AppointmentRepository;", "getUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "getContactUsViewModel", "()Lcom/moneyfarm/sections/contacts/ContactUsViewModel;", "cellVM", "Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment;", "getCellVM", "()Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment;", "initValidator", "Lkotlin/Function0;", "", "onClearStorage", "", "modeHeader", "getModeHeader", "()Ljava/lang/String;", "modeBook", "getModeBook", "modeImmediate", "getModeImmediate", "phoneNumberHeader", "getPhoneNumberHeader", "descriptionBook", "getDescriptionBook", "descriptionImmediate", "getDescriptionImmediate", "ctaLabelBook", "getCtaLabelBook", "ctaLabelImmediate", "getCtaLabelImmediate", "immediateRequestedTitle", "getImmediateRequestedTitle", "immediateRequestedText", "getImmediateRequestedText", "typeHeader", "getTypeHeader", "typePhone", "getTypePhone", "typeVideo", "getTypeVideo", "typeVideoBookDescription", "getTypeVideoBookDescription", "getCategory", "convertCase", "callMeNowEnabled", "getNextStep", "getCountryPrefix", "getPhoneNumber", "getReason", "getFullPhoneNumber", "getType", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPhoneAppointment$AppointmentType;", "setCountryPrefix", "value", "setPhoneNumber", "setFullPhoneNumber", "setType", "getSlot", "setSlot", "slot", "getMode", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPhoneAppointment$Mode;", "setMode", "mode", "validate", "mValidationLiveData", "Landroidx/lifecycle/MutableLiveData;", "getMValidationLiveData$annotations", "()V", "getMValidationLiveData", "()Landroidx/lifecycle/MutableLiveData;", "validationLiveData", "Landroidx/lifecycle/LiveData;", "getValidationLiveData", "()Landroidx/lifecycle/LiveData;", "mAppointmentTypesLiveData", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPhoneAppointment$AppointmentTypes;", "getMAppointmentTypesLiveData$annotations", "getMAppointmentTypesLiveData", "appointmentTypesLiveData", "getAppointmentTypesLiveData", "mBookAppointmentLiveData", "getMBookAppointmentLiveData$annotations", "getMBookAppointmentLiveData", "bookAppointmentLiveData", "getBookAppointmentLiveData", "mBookImmediateCallbackLiveData", "getMBookImmediateCallbackLiveData$annotations", "getMBookImmediateCallbackLiveData", "bookImmediateCallbackLiveData", "getBookImmediateCallbackLiveData", "dedicatedConsultantChannel", "Lkotlinx/coroutines/channels/Channel;", "dedicatedConsultantFlow", "Lkotlinx/coroutines/flow/Flow;", "getDedicatedConsultantFlow", "()Lkotlinx/coroutines/flow/Flow;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/sections/contacts/UiState;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "entryClickFlow", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry;", "getEntryClickFlow", "_appointmentsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity;", "appointmentsFlow", "getAppointmentsFlow", "fetchAvailableTypes", "bookAppointment", "bookImmediateCallback", "setup", "pollForAppointments", "stopPolling", "Mode", "AppointmentType", "AppointmentTypes", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMPhoneAppointment extends VMComponent {
    public static final int $stable = 8;
    private final MutableStateFlow<List<AppointmentEntity>> _appointmentsFlow;
    private final AppointmentRepository appointmentRepository;
    private final StateFlow<List<AppointmentEntity>> appointmentsFlow;
    private final VMCellPhoneAppointment cellVM;
    private final ContactUsViewModel contactUsViewModel;
    private final Datamanager datamanager;
    private final Channel<Unit> dedicatedConsultantChannel;
    private final Flow<Unit> dedicatedConsultantFlow;
    private final MutableLiveData<LiveDataResult<AppointmentTypes>> mAppointmentTypesLiveData;
    private final MutableLiveData<LiveDataResult<Unit>> mBookAppointmentLiveData;
    private final MutableLiveData<LiveDataResult<Unit>> mBookImmediateCallbackLiveData;
    private final MutableLiveData<Boolean> mValidationLiveData;
    private final UserDataSource userDataSource;

    /* compiled from: VMPhoneAppointment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Mode.values().length];
            try {
                iArr[Mode.Immediate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Mode.Book.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void getMAppointmentTypesLiveData$annotations() {
    }

    public static /* synthetic */ void getMBookAppointmentLiveData$annotations() {
    }

    public static /* synthetic */ void getMBookImmediateCallbackLiveData$annotations() {
    }

    public static /* synthetic */ void getMValidationLiveData$annotations() {
    }

    public final Datamanager getDatamanager() {
        return this.datamanager;
    }

    public final AppointmentRepository getAppointmentRepository() {
        return this.appointmentRepository;
    }

    public final UserDataSource getUserDataSource() {
        return this.userDataSource;
    }

    public final ContactUsViewModel getContactUsViewModel() {
        return this.contactUsViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPhoneAppointment(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager, Datamanager datamanager, AppointmentRepository appointmentRepository, UserDataSource userDataSource, ContactUsViewModel contactUsViewModel) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(appointmentRepository, "appointmentRepository");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(contactUsViewModel, "contactUsViewModel");
        this.datamanager = datamanager;
        this.appointmentRepository = appointmentRepository;
        this.userDataSource = userDataSource;
        this.contactUsViewModel = contactUsViewModel;
        setValidator(initValidator());
        contactUsViewModel.setVariant(ContactUsViewModel.Variant.Wizard);
        contactUsViewModel.setBookACallReason(getReason());
        contactUsViewModel.forceBookACallCategory(getCategory(true));
        VMCellPhoneAppointment vMCellPhoneAppointment = new VMCellPhoneAppointment(appointmentRepository, ViewModelKt.getViewModelScope(this));
        String category = getCategory(true);
        if (category != null) {
            vMCellPhoneAppointment.onCategorySelected(category);
        }
        vMCellPhoneAppointment.setDaysTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17720getWizardComponentPhoneAppointmentPickDateJxLJQgU(), new MfSParam[0]));
        vMCellPhoneAppointment.setTimeSlotsTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17721getWizardComponentPhoneAppointmentPickTimeJxLJQgU(), new MfSParam[0]));
        vMCellPhoneAppointment.setDaysCtaPrev(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17722getWizardComponentPhoneAppointmentPrevWeekJxLJQgU(), new MfSParam[0]));
        vMCellPhoneAppointment.setDaysCtaNext(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17719getWizardComponentPhoneAppointmentNextWeekJxLJQgU(), new MfSParam[0]));
        vMCellPhoneAppointment.setDaysItemSlotsSuffix(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17723getWizardComponentPhoneAppointmentSlotsSuffixJxLJQgU(), new MfSParam[0]));
        vMCellPhoneAppointment.setTimeSlotsEmpty(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17724getWizardComponentPhoneAppointmentTimeSlotsEmptyJxLJQgU(), new MfSParam[0]));
        vMCellPhoneAppointment.setTimeSlotsPickerTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17721getWizardComponentPhoneAppointmentPickTimeJxLJQgU(), new MfSParam[0]));
        vMCellPhoneAppointment.setTimeSlotsPickerConfirm(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17626getWizardCommonConfirmJxLJQgU(), new MfSParam[0]));
        this.cellVM = vMCellPhoneAppointment;
        this.mValidationLiveData = new MutableLiveData<>();
        this.mAppointmentTypesLiveData = new MutableLiveData<>();
        this.mBookAppointmentLiveData = new MutableLiveData<>();
        this.mBookImmediateCallbackLiveData = new MutableLiveData<>();
        Channel<Unit> Channel$default = ChannelKt.Channel$default(0, null, null, 6, null);
        this.dedicatedConsultantChannel = Channel$default;
        this.dedicatedConsultantFlow = FlowKt.receiveAsFlow(Channel$default);
        MutableStateFlow<List<AppointmentEntity>> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._appointmentsFlow = MutableStateFlow;
        this.appointmentsFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: VMPhoneAppointment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPhoneAppointment$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "Book", "Immediate", "ImmediateInProgress", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Mode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Mode[] $VALUES;
        public static final Mode Book = new Mode("Book", 0);
        public static final Mode Immediate = new Mode("Immediate", 1);
        public static final Mode ImmediateInProgress = new Mode("ImmediateInProgress", 2);

        private static final /* synthetic */ Mode[] $values() {
            return new Mode[]{Book, Immediate, ImmediateInProgress};
        }

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        static {
            Mode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Mode(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: VMPhoneAppointment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPhoneAppointment$AppointmentType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Phone", "Video", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class AppointmentType implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AppointmentType[] $VALUES;
        public static final AppointmentType Phone = new AppointmentType("Phone", 0, HintConstants.AUTOFILL_HINT_PHONE);
        public static final AppointmentType Video = new AppointmentType("Video", 1, "video");
        private final String key;

        private static final /* synthetic */ AppointmentType[] $values() {
            return new AppointmentType[]{Phone, Video};
        }

        public static EnumEntries<AppointmentType> getEntries() {
            return $ENTRIES;
        }

        public static AppointmentType valueOf(String str) {
            return (AppointmentType) Enum.valueOf(AppointmentType.class, str);
        }

        public static AppointmentType[] values() {
            return (AppointmentType[]) $VALUES.clone();
        }

        private AppointmentType(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            AppointmentType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: VMPhoneAppointment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPhoneAppointment$AppointmentTypes;", "", "types", "", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPhoneAppointment$AppointmentType;", "immediateCallbackAvailable", "", "<init>", "(Ljava/util/List;Z)V", "getTypes", "()Ljava/util/List;", "getImmediateCallbackAvailable", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class AppointmentTypes {
        public static final int $stable = 8;
        private final boolean immediateCallbackAvailable;
        private final List<AppointmentType> types;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AppointmentTypes copy$default(AppointmentTypes appointmentTypes, List list, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = appointmentTypes.types;
            }
            if ((i & 2) != 0) {
                z = appointmentTypes.immediateCallbackAvailable;
            }
            return appointmentTypes.copy(list, z);
        }

        public final List<AppointmentType> component1() {
            return this.types;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getImmediateCallbackAvailable() {
            return this.immediateCallbackAvailable;
        }

        public final AppointmentTypes copy(List<? extends AppointmentType> types, boolean immediateCallbackAvailable) {
            Intrinsics.checkNotNullParameter(types, "types");
            return new AppointmentTypes(types, immediateCallbackAvailable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppointmentTypes)) {
                return false;
            }
            AppointmentTypes appointmentTypes = (AppointmentTypes) other;
            return Intrinsics.areEqual(this.types, appointmentTypes.types) && this.immediateCallbackAvailable == appointmentTypes.immediateCallbackAvailable;
        }

        public int hashCode() {
            return (this.types.hashCode() * 31) + Boolean.hashCode(this.immediateCallbackAvailable);
        }

        public String toString() {
            return "AppointmentTypes(types=" + this.types + ", immediateCallbackAvailable=" + this.immediateCallbackAvailable + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public AppointmentTypes(List<? extends AppointmentType> types, boolean z) {
            Intrinsics.checkNotNullParameter(types, "types");
            this.types = types;
            this.immediateCallbackAvailable = z;
        }

        public final boolean getImmediateCallbackAvailable() {
            return this.immediateCallbackAvailable;
        }

        public final List<AppointmentType> getTypes() {
            return this.types;
        }
    }

    public final VMCellPhoneAppointment getCellVM() {
        return this.cellVM;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPhoneAppointment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$3;
                initValidator$lambda$3 = VMPhoneAppointment.initValidator$lambda$3(VMPhoneAppointment.this);
                return Boolean.valueOf(initValidator$lambda$3);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$3(VMPhoneAppointment vMPhoneAppointment) {
        String phoneNumber = vMPhoneAppointment.getPhoneNumber();
        if (phoneNumber == null || phoneNumber.length() <= 0 || !MfStringUtils.INSTANCE.isValidPhoneNumber(vMPhoneAppointment.getPhoneNumber())) {
            return false;
        }
        Mode mode = vMPhoneAppointment.getMode();
        int i = mode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        return i == 1 || (i == 2 && vMPhoneAppointment.getSlot() != null);
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public void onClearStorage() {
        getManager().setValue(getKey("countryPrefix"), null);
        getManager().setValue(getKey(HintConstants.AUTOFILL_HINT_PHONE_NUMBER), null);
        getManager().setValue(getKey("fullPhoneNumber"), null);
        getManager().setValue(getKey("slot"), null);
        getManager().setValue(getKey("type"), null);
        getManager().setValue(getKey("internal_use_mode"), null);
        validate();
    }

    public final String getModeHeader() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17734getWizardComponentPhoneAppointmentWithImmediateModeTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getModeBook() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17732getWizardComponentPhoneAppointmentWithImmediateModeBookJxLJQgU(), new MfSParam[0]);
    }

    public final String getModeImmediate() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17733x4d1d8b96(), new MfSParam[0]);
    }

    public final String getPhoneNumberHeader() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17727xf2c13329(), new MfSParam[0]);
    }

    public final String getDescriptionBook() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17725xbd4ee61b(), new MfSParam[0]);
    }

    public final String getDescriptionImmediate() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17728x1329244f(), new MfSParam[0]);
    }

    public final String getCtaLabelBook() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17726getWizardComponentPhoneAppointmentWithImmediateBookNextJxLJQgU(), new MfSParam[0]);
    }

    public final String getCtaLabelImmediate() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17729x7b4de68c(), new MfSParam[0]);
    }

    public final String getImmediateRequestedTitle() {
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17731xe1a9f063(), new MfSParam[0]);
        return Intrinsics.areEqual(m12700smithersCeaDx_A, MfSSmithersKey.INSTANCE.m17731xe1a9f063()) ? "" : m12700smithersCeaDx_A;
    }

    public final String getImmediateRequestedText() {
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17730x5d0c43ce(), new MfSParam[0]);
        return Intrinsics.areEqual(m12700smithersCeaDx_A, MfSSmithersKey.INSTANCE.m17730x5d0c43ce()) ? "" : m12700smithersCeaDx_A;
    }

    public final String getTypeHeader() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17736getWizardComponentPhoneAppointmentWithImmediateTypeTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getTypePhone() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17735getWizardComponentPhoneAppointmentWithImmediateTypePhoneJxLJQgU(), new MfSParam[0]);
    }

    public final String getTypeVideo() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17737getWizardComponentPhoneAppointmentWithImmediateTypeVideoJxLJQgU(), new MfSParam[0]);
    }

    public final String getTypeVideoBookDescription() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17738x687f8f1c(), new MfSParam[0]);
    }

    public static /* synthetic */ String getCategory$default(VMPhoneAppointment vMPhoneAppointment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return vMPhoneAppointment.getCategory(z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final String getCategory(boolean convertCase) {
        String obj;
        Object param = getParam("category");
        if (param == null || (obj = param.toString()) == null) {
            return null;
        }
        if (convertCase) {
            switch (obj.hashCode()) {
                case -522353993:
                    if (obj.equals("advisoryCall")) {
                        return "advisory-call";
                    }
                    break;
                case 132507950:
                    if (obj.equals("firstCall")) {
                        return "first-call";
                    }
                    break;
                case 900020652:
                    if (obj.equals("customerInfo")) {
                        return "customer-info";
                    }
                    break;
                case 1099243301:
                    if (obj.equals("genericInfo")) {
                        return "generic-info";
                    }
                    break;
            }
        }
        return obj;
    }

    public final boolean callMeNowEnabled() {
        return Intrinsics.areEqual(getParam("enableCallMeNow"), (Object) true);
    }

    public final String getNextStep() {
        Object param = getParam("nextStep");
        if (param != null) {
            return param.toString();
        }
        return null;
    }

    public final String getCountryPrefix() {
        Object value = getManager().getValue(getKey("countryPrefix"));
        String str = value instanceof String ? (String) value : null;
        if (str != null) {
            return str;
        }
        Object param = getParam("countryPrefix");
        if (param != null) {
            return param.toString();
        }
        return null;
    }

    public final String getPhoneNumber() {
        Object value = getManager().getValue(getKey(HintConstants.AUTOFILL_HINT_PHONE_NUMBER));
        String str = value instanceof String ? (String) value : null;
        if (str != null) {
            return str;
        }
        Object param = getParam(HintConstants.AUTOFILL_HINT_PHONE_NUMBER);
        if (param != null) {
            return param.toString();
        }
        return null;
    }

    private final String getReason() {
        Object param = getParam("reason");
        if (param != null) {
            return param.toString();
        }
        return null;
    }

    public final String getFullPhoneNumber() {
        Object value = getManager().getValue(getKey("fullPhoneNumber"));
        String str = value instanceof String ? (String) value : null;
        if (str != null) {
            return str;
        }
        return getCountryPrefix() + getPhoneNumber();
    }

    public final AppointmentType getType() {
        Object value = getManager().getValue(getKey("type"));
        AppointmentType appointmentType = null;
        String str = value instanceof String ? (String) value : null;
        AppointmentType[] values = AppointmentType.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            AppointmentType appointmentType2 = values[i];
            AppointmentType appointmentType3 = appointmentType2;
            if (str != null && StringsKt.equals(str, appointmentType3.getKey(), true)) {
                appointmentType = appointmentType2;
                break;
            }
            i++;
        }
        AppointmentType appointmentType4 = appointmentType;
        return appointmentType4 == null ? AppointmentType.Phone : appointmentType4;
    }

    public final void setCountryPrefix(String value) {
        getManager().setValue(getKey("countryPrefix"), value);
        validate();
    }

    public final void setPhoneNumber(String value) {
        getManager().setValue(getKey(HintConstants.AUTOFILL_HINT_PHONE_NUMBER), value);
        validate();
    }

    public final void setFullPhoneNumber(String value) {
        getManager().setValue(getKey("fullPhoneNumber"), value);
        validate();
    }

    public final void setType(AppointmentType value) {
        getManager().setValue(getKey("type"), value != null ? value.getKey() : null);
        validate();
    }

    public final String getSlot() {
        Object value = getManager().getValue(getKey("slot"));
        if (value instanceof String) {
            return (String) value;
        }
        return null;
    }

    public final void setSlot(String slot) {
        getManager().setValue(getKey("slot"), slot);
        validate();
    }

    public final Mode getMode() {
        Object value = getManager().getValue(getKey("internal_use_mode"));
        if (value instanceof Mode) {
            return (Mode) value;
        }
        return null;
    }

    public final void setMode(Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        getManager().setValue(getKey("internal_use_mode"), mode);
        validate();
    }

    public final void validate() {
        this.mValidationLiveData.setValue(Boolean.valueOf(hasValidatorAndIsValid()));
    }

    public final MutableLiveData<Boolean> getMValidationLiveData() {
        return this.mValidationLiveData;
    }

    public final LiveData<Boolean> getValidationLiveData() {
        return this.mValidationLiveData;
    }

    public final MutableLiveData<LiveDataResult<AppointmentTypes>> getMAppointmentTypesLiveData() {
        return this.mAppointmentTypesLiveData;
    }

    public final LiveData<LiveDataResult<AppointmentTypes>> getAppointmentTypesLiveData() {
        return this.mAppointmentTypesLiveData;
    }

    public final MutableLiveData<LiveDataResult<Unit>> getMBookAppointmentLiveData() {
        return this.mBookAppointmentLiveData;
    }

    public final LiveData<LiveDataResult<Unit>> getBookAppointmentLiveData() {
        return this.mBookAppointmentLiveData;
    }

    public final MutableLiveData<LiveDataResult<Unit>> getMBookImmediateCallbackLiveData() {
        return this.mBookImmediateCallbackLiveData;
    }

    public final LiveData<LiveDataResult<Unit>> getBookImmediateCallbackLiveData() {
        return this.mBookImmediateCallbackLiveData;
    }

    public final Flow<Unit> getDedicatedConsultantFlow() {
        return this.dedicatedConsultantFlow;
    }

    public final StateFlow<UiState> getUiStateFlow() {
        return this.contactUsViewModel.getUiStateFlow();
    }

    public final Flow<ContactUsViewModel.Entry> getEntryClickFlow() {
        return this.contactUsViewModel.getEntryClickFlow();
    }

    public final StateFlow<List<AppointmentEntity>> getAppointmentsFlow() {
        return this.appointmentsFlow;
    }

    public final void fetchAvailableTypes() {
        this.mAppointmentTypesLiveData.setValue(new LiveDataResult.Loading(false, null, 3, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPhoneAppointment$fetchAvailableTypes$1(this, null), 3, null);
    }

    public final void bookAppointment() {
        String category = getCategory(true);
        if (category == null) {
            return;
        }
        AppointmentType type = getType();
        String fullPhoneNumber = getFullPhoneNumber();
        String slot = getSlot();
        if (slot == null) {
            return;
        }
        String reason = getReason();
        if (reason == null) {
            reason = "";
        }
        this.mBookAppointmentLiveData.setValue(new LiveDataResult.Loading(false, null, 3, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPhoneAppointment$bookAppointment$1(this, category, type, fullPhoneNumber, slot, reason, null), 3, null);
    }

    public final void bookImmediateCallback() {
        this.mBookImmediateCallbackLiveData.setValue(new LiveDataResult.Loading(false, null, 3, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPhoneAppointment$bookImmediateCallback$1(this, null), 3, null);
    }

    public final void setup() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPhoneAppointment$setup$1(this, null), 3, null);
    }

    public final void pollForAppointments(Function0<Boolean> stopPolling) {
        Intrinsics.checkNotNullParameter(stopPolling, "stopPolling");
        if (stopPolling.invoke().booleanValue()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMPhoneAppointment$pollForAppointments$1(this, stopPolling, null), 3, null);
    }
}
