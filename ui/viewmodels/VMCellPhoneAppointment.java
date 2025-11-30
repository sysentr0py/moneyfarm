package com.moneyfarm.ui.viewmodels;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.repository.AppointmentRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: VMCellPhoneAppointment.kt */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0003_`aB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010K\u001a\u00020L2\b\b\u0002\u0010M\u001a\u00020LH\u0007J \u0010N\u001a\u00020O2\u0006\u0010M\u001a\u00020L2\u000e\b\u0002\u0010P\u001a\b\u0012\u0004\u0012\u00020(0QH\u0007J \u0010R\u001a\u00020O2\u0006\u0010M\u001a\u00020L2\u000e\b\u0002\u0010P\u001a\b\u0012\u0004\u0012\u00020(0QH\u0007J\u0006\u0010S\u001a\u00020OJ\u0006\u0010R\u001a\u00020OJ\u0006\u0010T\u001a\u00020OJ\u0006\u0010U\u001a\u00020OJ\u0010\u0010V\u001a\u00020O2\b\u0010'\u001a\u0004\u0018\u00010(J\u0006\u0010W\u001a\u00020OJ\u0010\u0010X\u001a\u00020O2\b\u0010+\u001a\u0004\u0018\u00010,J\u000e\u0010Y\u001a\u00020O2\u0006\u00100\u001a\u00020,J\u0006\u0010Z\u001a\u00020[J\u0010\u0010\\\u001a\u0004\u0018\u00010,2\u0006\u0010'\u001a\u00020(J\u0010\u0010]\u001a\u0004\u0018\u00010,2\u0006\u0010'\u001a\u00020(J\u000e\u0010^\u001a\u00020,2\u0006\u0010'\u001a\u00020(R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R&\u0010\u0019\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010 \u001a\u00020!8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0013\u0010'\u001a\u0004\u0018\u00010(8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0013\u0010+\u001a\u0004\u0018\u00010,8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001e\u00100\u001a\u00020,2\u0006\u0010/\u001a\u00020,@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u0010.R\u001a\u00102\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010.\"\u0004\b4\u00105R\u001a\u00106\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010.\"\u0004\b8\u00105R\u001a\u00109\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010.\"\u0004\b;\u00105R\u001a\u0010<\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010.\"\u0004\b>\u00105R\u001a\u0010?\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010.\"\u0004\bA\u00105R\u001a\u0010B\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010.\"\u0004\bD\u00105R\u001a\u0010E\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010.\"\u0004\bG\u00105R\u001a\u0010H\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010.\"\u0004\bJ\u00105¨\u0006b"}, d2 = {"Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment;", "Landroidx/lifecycle/ViewModel;", "appointmentRepository", "Lcom/moneyfarm/domain/repository/AppointmentRepository;", "viewModelScope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/moneyfarm/domain/repository/AppointmentRepository;Lkotlinx/coroutines/CoroutineScope;)V", "getViewModelScope", "()Lkotlinx/coroutines/CoroutineScope;", "mLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$WeekEntry;", "liveData", "Landroidx/lifecycle/LiveData;", "getLiveData", "()Landroidx/lifecycle/LiveData;", "_weekEntryFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$AppointmentsUiState;", "weekEntryFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getWeekEntryFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "weekEntry", "getWeekEntry$annotations", "()V", "getWeekEntry", "()Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$WeekEntry;", "setWeekEntry", "(Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$WeekEntry;)V", "weekOffset", "", "getWeekOffset$annotations", "getWeekOffset", "()I", "setWeekOffset", "(I)V", "day", "Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$DayEntry;", "getDay", "()Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$DayEntry;", "slot", "", "getSlot", "()Ljava/lang/String;", "value", "category", "getCategory", "daysTitle", "getDaysTitle", "setDaysTitle", "(Ljava/lang/String;)V", "timeSlotsTitle", "getTimeSlotsTitle", "setTimeSlotsTitle", "daysCtaPrev", "getDaysCtaPrev", "setDaysCtaPrev", "daysCtaNext", "getDaysCtaNext", "setDaysCtaNext", "daysItemSlotsSuffix", "getDaysItemSlotsSuffix", "setDaysItemSlotsSuffix", "timeSlotsEmpty", "getTimeSlotsEmpty", "setTimeSlotsEmpty", "timeSlotsPickerTitle", "getTimeSlotsPickerTitle", "setTimeSlotsPickerTitle", "timeSlotsPickerConfirm", "getTimeSlotsPickerConfirm", "setTimeSlotsPickerConfirm", "monday", "Ljava/util/Calendar;", "calendar", "stubTimeSlots", "", "timeSlots", "", "fetchTimeSlots", "stubSetup", "onNextWeek", "onPrevWeek", "onDaySelected", "resetWeeks", "onSlotSelected", "onCategorySelected", "showPrevWeek", "", "month", StringLookupFactory.KEY_DATE, "slots", "DayEntry", "WeekEntry", "AppointmentsUiState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMCellPhoneAppointment extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<AppointmentsUiState> _weekEntryFlow;
    private final AppointmentRepository appointmentRepository;
    private String category;
    private String daysCtaNext;
    private String daysCtaPrev;
    private String daysItemSlotsSuffix;
    private String daysTitle;
    private final MutableLiveData<LiveDataResult<WeekEntry>> mLiveData;
    private String timeSlotsEmpty;
    private String timeSlotsPickerConfirm;
    private String timeSlotsPickerTitle;
    private String timeSlotsTitle;
    private final CoroutineScope viewModelScope;
    private WeekEntry weekEntry;
    private final StateFlow<AppointmentsUiState> weekEntryFlow;
    private int weekOffset;

    public static /* synthetic */ void getWeekEntry$annotations() {
    }

    public static /* synthetic */ void getWeekOffset$annotations() {
    }

    public VMCellPhoneAppointment(AppointmentRepository appointmentRepository, CoroutineScope viewModelScope) {
        Intrinsics.checkNotNullParameter(appointmentRepository, "appointmentRepository");
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        this.appointmentRepository = appointmentRepository;
        this.viewModelScope = viewModelScope;
        this.mLiveData = new MutableLiveData<>();
        MutableStateFlow<AppointmentsUiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new AppointmentsUiState(null, null, null, false, true, 15, null));
        this._weekEntryFlow = MutableStateFlow;
        this.weekEntryFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.category = "customer-info";
        this.daysTitle = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14857getPhoneAppointmentDaysTitleJxLJQgU(), new MfSParam[0]);
        this.timeSlotsTitle = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14881getPhoneAppointmentTimeSlotsTitleJxLJQgU(), new MfSParam[0]);
        this.daysCtaPrev = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14855getPhoneAppointmentDaysCtaPrevJxLJQgU(), new MfSParam[0]);
        this.daysCtaNext = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14854getPhoneAppointmentDaysCtaNextJxLJQgU(), new MfSParam[0]);
        this.daysItemSlotsSuffix = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14856getPhoneAppointmentDaysItemSlotsSuffixJxLJQgU(), new MfSParam[0]);
        this.timeSlotsEmpty = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14879getPhoneAppointmentTimeSlotsEmptyJxLJQgU(), new MfSParam[0]);
        this.timeSlotsPickerTitle = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14880getPhoneAppointmentTimeSlotsPickerTitleJxLJQgU(), new MfSParam[0]);
        this.timeSlotsPickerConfirm = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13899getGenericCtaConfirmJxLJQgU(), new MfSParam[0]);
    }

    public final CoroutineScope getViewModelScope() {
        return this.viewModelScope;
    }

    /* compiled from: VMCellPhoneAppointment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$DayEntry;", "", "calendar", "Ljava/util/Calendar;", "slots", "", "", "<init>", "(Ljava/util/Calendar;Ljava/util/List;)V", "getCalendar", "()Ljava/util/Calendar;", "getSlots", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class DayEntry {
        public static final int $stable = 8;
        private final Calendar calendar;
        private final List<String> slots;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DayEntry copy$default(DayEntry dayEntry, Calendar calendar, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                calendar = dayEntry.calendar;
            }
            if ((i & 2) != 0) {
                list = dayEntry.slots;
            }
            return dayEntry.copy(calendar, list);
        }

        /* renamed from: component1, reason: from getter */
        public final Calendar getCalendar() {
            return this.calendar;
        }

        public final List<String> component2() {
            return this.slots;
        }

        public final DayEntry copy(Calendar calendar, List<String> slots) {
            Intrinsics.checkNotNullParameter(calendar, "calendar");
            Intrinsics.checkNotNullParameter(slots, "slots");
            return new DayEntry(calendar, slots);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DayEntry)) {
                return false;
            }
            DayEntry dayEntry = (DayEntry) other;
            return Intrinsics.areEqual(this.calendar, dayEntry.calendar) && Intrinsics.areEqual(this.slots, dayEntry.slots);
        }

        public int hashCode() {
            return (this.calendar.hashCode() * 31) + this.slots.hashCode();
        }

        public String toString() {
            return "DayEntry(calendar=" + this.calendar + ", slots=" + this.slots + ")";
        }

        public DayEntry(Calendar calendar, List<String> slots) {
            Intrinsics.checkNotNullParameter(calendar, "calendar");
            Intrinsics.checkNotNullParameter(slots, "slots");
            this.calendar = calendar;
            this.slots = slots;
        }

        public final Calendar getCalendar() {
            return this.calendar;
        }

        public final List<String> getSlots() {
            return this.slots;
        }
    }

    /* compiled from: VMCellPhoneAppointment.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$WeekEntry;", "", "days", "", "Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$DayEntry;", "<init>", "(Ljava/util/List;)V", "getDays", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class WeekEntry {
        public static final int $stable = 8;
        private final List<DayEntry> days;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ WeekEntry copy$default(WeekEntry weekEntry, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = weekEntry.days;
            }
            return weekEntry.copy(list);
        }

        public final List<DayEntry> component1() {
            return this.days;
        }

        public final WeekEntry copy(List<DayEntry> days) {
            Intrinsics.checkNotNullParameter(days, "days");
            return new WeekEntry(days);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WeekEntry) && Intrinsics.areEqual(this.days, ((WeekEntry) other).days);
        }

        public int hashCode() {
            return this.days.hashCode();
        }

        public String toString() {
            return "WeekEntry(days=" + this.days + ")";
        }

        public WeekEntry(List<DayEntry> days) {
            Intrinsics.checkNotNullParameter(days, "days");
            this.days = days;
        }

        public final List<DayEntry> getDays() {
            return this.days;
        }
    }

    /* compiled from: VMCellPhoneAppointment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J?\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006!"}, d2 = {"Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$AppointmentsUiState;", "", "weekEntry", "Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$WeekEntry;", "selectedDay", "Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$DayEntry;", "selectedSlot", "", "error", "", "loading", "<init>", "(Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$WeekEntry;Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$DayEntry;Ljava/lang/String;ZZ)V", "getWeekEntry", "()Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$WeekEntry;", "getSelectedDay", "()Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$DayEntry;", "getSelectedSlot", "()Ljava/lang/String;", "getError", "()Z", "getLoading", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class AppointmentsUiState {
        public static final int $stable = 8;
        private final boolean error;
        private final boolean loading;
        private final DayEntry selectedDay;
        private final String selectedSlot;
        private final WeekEntry weekEntry;

        public AppointmentsUiState() {
            this(null, null, null, false, false, 31, null);
        }

        public static /* synthetic */ AppointmentsUiState copy$default(AppointmentsUiState appointmentsUiState, WeekEntry weekEntry, DayEntry dayEntry, String str, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                weekEntry = appointmentsUiState.weekEntry;
            }
            if ((i & 2) != 0) {
                dayEntry = appointmentsUiState.selectedDay;
            }
            if ((i & 4) != 0) {
                str = appointmentsUiState.selectedSlot;
            }
            if ((i & 8) != 0) {
                z = appointmentsUiState.error;
            }
            if ((i & 16) != 0) {
                z2 = appointmentsUiState.loading;
            }
            boolean z3 = z2;
            String str2 = str;
            return appointmentsUiState.copy(weekEntry, dayEntry, str2, z, z3);
        }

        /* renamed from: component1, reason: from getter */
        public final WeekEntry getWeekEntry() {
            return this.weekEntry;
        }

        /* renamed from: component2, reason: from getter */
        public final DayEntry getSelectedDay() {
            return this.selectedDay;
        }

        /* renamed from: component3, reason: from getter */
        public final String getSelectedSlot() {
            return this.selectedSlot;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getError() {
            return this.error;
        }

        /* renamed from: component5, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        public final AppointmentsUiState copy(WeekEntry weekEntry, DayEntry selectedDay, String selectedSlot, boolean error, boolean loading) {
            Intrinsics.checkNotNullParameter(weekEntry, "weekEntry");
            return new AppointmentsUiState(weekEntry, selectedDay, selectedSlot, error, loading);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppointmentsUiState)) {
                return false;
            }
            AppointmentsUiState appointmentsUiState = (AppointmentsUiState) other;
            return Intrinsics.areEqual(this.weekEntry, appointmentsUiState.weekEntry) && Intrinsics.areEqual(this.selectedDay, appointmentsUiState.selectedDay) && Intrinsics.areEqual(this.selectedSlot, appointmentsUiState.selectedSlot) && this.error == appointmentsUiState.error && this.loading == appointmentsUiState.loading;
        }

        public int hashCode() {
            int hashCode = this.weekEntry.hashCode() * 31;
            DayEntry dayEntry = this.selectedDay;
            int hashCode2 = (hashCode + (dayEntry == null ? 0 : dayEntry.hashCode())) * 31;
            String str = this.selectedSlot;
            return ((((hashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.error)) * 31) + Boolean.hashCode(this.loading);
        }

        public String toString() {
            return "AppointmentsUiState(weekEntry=" + this.weekEntry + ", selectedDay=" + this.selectedDay + ", selectedSlot=" + this.selectedSlot + ", error=" + this.error + ", loading=" + this.loading + ")";
        }

        public AppointmentsUiState(WeekEntry weekEntry, DayEntry dayEntry, String str, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(weekEntry, "weekEntry");
            this.weekEntry = weekEntry;
            this.selectedDay = dayEntry;
            this.selectedSlot = str;
            this.error = z;
            this.loading = z2;
        }

        public /* synthetic */ AppointmentsUiState(WeekEntry weekEntry, DayEntry dayEntry, String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new WeekEntry(CollectionsKt.emptyList()) : weekEntry, (i & 2) != 0 ? null : dayEntry, (i & 4) != 0 ? null : str, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
        }

        public final WeekEntry getWeekEntry() {
            return this.weekEntry;
        }

        public final DayEntry getSelectedDay() {
            return this.selectedDay;
        }

        public final String getSelectedSlot() {
            return this.selectedSlot;
        }

        public final boolean getError() {
            return this.error;
        }

        public final boolean getLoading() {
            return this.loading;
        }
    }

    public final LiveData<LiveDataResult<WeekEntry>> getLiveData() {
        return this.mLiveData;
    }

    public final StateFlow<AppointmentsUiState> getWeekEntryFlow() {
        return this.weekEntryFlow;
    }

    public final WeekEntry getWeekEntry() {
        return this.weekEntry;
    }

    public final void setWeekEntry(WeekEntry weekEntry) {
        this.weekEntry = weekEntry;
    }

    public final int getWeekOffset() {
        return this.weekOffset;
    }

    public final void setWeekOffset(int i) {
        this.weekOffset = i;
    }

    public final DayEntry getDay() {
        return this._weekEntryFlow.getValue().getSelectedDay();
    }

    public final String getSlot() {
        return this._weekEntryFlow.getValue().getSelectedSlot();
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDaysTitle() {
        return this.daysTitle;
    }

    public final void setDaysTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.daysTitle = str;
    }

    public final String getTimeSlotsTitle() {
        return this.timeSlotsTitle;
    }

    public final void setTimeSlotsTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timeSlotsTitle = str;
    }

    public final String getDaysCtaPrev() {
        return this.daysCtaPrev;
    }

    public final void setDaysCtaPrev(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.daysCtaPrev = str;
    }

    public final String getDaysCtaNext() {
        return this.daysCtaNext;
    }

    public final void setDaysCtaNext(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.daysCtaNext = str;
    }

    public final String getDaysItemSlotsSuffix() {
        return this.daysItemSlotsSuffix;
    }

    public final void setDaysItemSlotsSuffix(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.daysItemSlotsSuffix = str;
    }

    public final String getTimeSlotsEmpty() {
        return this.timeSlotsEmpty;
    }

    public final void setTimeSlotsEmpty(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timeSlotsEmpty = str;
    }

    public final String getTimeSlotsPickerTitle() {
        return this.timeSlotsPickerTitle;
    }

    public final void setTimeSlotsPickerTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timeSlotsPickerTitle = str;
    }

    public final String getTimeSlotsPickerConfirm() {
        return this.timeSlotsPickerConfirm;
    }

    public final void setTimeSlotsPickerConfirm(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timeSlotsPickerConfirm = str;
    }

    public static /* synthetic */ Calendar monday$default(VMCellPhoneAppointment vMCellPhoneAppointment, Calendar calendar, int i, Object obj) {
        if ((i & 1) != 0) {
            calendar = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        }
        return vMCellPhoneAppointment.monday(calendar);
    }

    public final Calendar monday(Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        calendar.set(11, 12);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        int i = calendar.get(7);
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 7) {
                i2 = 2 - i;
            }
        }
        calendar.setTimeInMillis(calendar.getTimeInMillis() + (i2 * 86400000));
        calendar.setTimeInMillis(calendar.getTimeInMillis() + (this.weekOffset * IConstantsKt.ASK_FOR_REVIEW_FIRST_PROMPT_DELAY));
        return calendar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void stubTimeSlots$default(VMCellPhoneAppointment vMCellPhoneAppointment, Calendar calendar, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = new ArrayList();
        }
        vMCellPhoneAppointment.stubTimeSlots(calendar, list);
    }

    public final void stubTimeSlots(Calendar calendar, List<DayEntry> timeSlots) {
        AppointmentsUiState value;
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        Intrinsics.checkNotNullParameter(timeSlots, "timeSlots");
        timeSlots.add(new DayEntry(calendar, CollectionsKt.emptyList()));
        if (calendar.get(7) == 6) {
            WeekEntry weekEntry = new WeekEntry(timeSlots);
            this.mLiveData.postValue(new LiveDataResult.Success(weekEntry));
            MutableStateFlow<AppointmentsUiState> mutableStateFlow = this._weekEntryFlow;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, AppointmentsUiState.copy$default(value, weekEntry, null, null, false, false, 6, null)));
            return;
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        calendar2.set(6, calendar2.get(6) + 1);
        Intrinsics.checkNotNullExpressionValue(calendar2, "apply(...)");
        stubTimeSlots(calendar2, timeSlots);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void fetchTimeSlots$default(VMCellPhoneAppointment vMCellPhoneAppointment, Calendar calendar, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = new ArrayList();
        }
        vMCellPhoneAppointment.fetchTimeSlots(calendar, list);
    }

    public final void fetchTimeSlots(Calendar calendar, List<DayEntry> timeSlots) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        Intrinsics.checkNotNullParameter(timeSlots, "timeSlots");
        BuildersKt__Builders_commonKt.launch$default(this.viewModelScope, null, null, new VMCellPhoneAppointment$fetchTimeSlots$1(this, calendar, timeSlots, null), 3, null);
    }

    public final void stubSetup() {
        if (this.weekEntry == null) {
            stubTimeSlots$default(this, monday$default(this, null, 1, null), null, 2, null);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void fetchTimeSlots() {
        AppointmentsUiState value;
        AppointmentsUiState value2;
        WeekEntry weekEntry = this.weekEntry;
        if (weekEntry != null) {
            this.mLiveData.postValue(new LiveDataResult.Success(weekEntry));
            MutableStateFlow<AppointmentsUiState> mutableStateFlow = this._weekEntryFlow;
            do {
                value2 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value2, AppointmentsUiState.copy$default(value2, weekEntry, null, null, false, false, 6, null)));
            return;
        }
        this.mLiveData.postValue(new LiveDataResult.Loading(true, null, 2, null));
        MutableStateFlow<AppointmentsUiState> mutableStateFlow2 = this._weekEntryFlow;
        do {
            value = mutableStateFlow2.getValue();
        } while (!mutableStateFlow2.compareAndSet(value, AppointmentsUiState.copy$default(value, null, null, null, false, true, 7, null)));
        fetchTimeSlots$default(this, monday$default(this, null, 1, null), null, 2, null);
    }

    public final void onNextWeek() {
        this.weekOffset++;
        this.weekEntry = null;
        fetchTimeSlots();
    }

    public final void onPrevWeek() {
        this.weekOffset--;
        this.weekEntry = null;
        fetchTimeSlots();
    }

    public final void onDaySelected(DayEntry day) {
        MutableStateFlow<AppointmentsUiState> mutableStateFlow = this._weekEntryFlow;
        while (true) {
            AppointmentsUiState value = mutableStateFlow.getValue();
            DayEntry dayEntry = day;
            if (mutableStateFlow.compareAndSet(value, AppointmentsUiState.copy$default(value, null, dayEntry, null, false, false, 29, null))) {
                return;
            } else {
                day = dayEntry;
            }
        }
    }

    public final void resetWeeks() {
        this.weekOffset = 0;
        this.weekEntry = null;
        fetchTimeSlots();
    }

    public final void onSlotSelected(String slot) {
        MutableStateFlow<AppointmentsUiState> mutableStateFlow = this._weekEntryFlow;
        while (true) {
            AppointmentsUiState value = mutableStateFlow.getValue();
            String str = slot;
            if (mutableStateFlow.compareAndSet(value, AppointmentsUiState.copy$default(value, null, null, str, false, false, 27, null))) {
                return;
            } else {
                slot = str;
            }
        }
    }

    public final void onCategorySelected(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        this.category = category;
    }

    public final boolean showPrevWeek() {
        return this.weekOffset > 0;
    }

    public final String month(DayEntry day) {
        Intrinsics.checkNotNullParameter(day, "day");
        return MfStringUtils.INSTANCE.formatDateLongMonth(day.getCalendar().getTime());
    }

    public final String date(DayEntry day) {
        Intrinsics.checkNotNullParameter(day, "day");
        return MfStringUtils.INSTANCE.formatDateShortWeekdayDay(day.getCalendar().getTime());
    }

    public final String slots(DayEntry day) {
        String str;
        Intrinsics.checkNotNullParameter(day, "day");
        int size = day.getSlots().size();
        if (StringsKt.isBlank(this.daysItemSlotsSuffix)) {
            str = "";
        } else {
            str = StringUtils.SPACE + this.daysItemSlotsSuffix;
        }
        return size + str;
    }
}
