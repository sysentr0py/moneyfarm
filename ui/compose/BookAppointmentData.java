package com.moneyfarm.ui.compose;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.viewmodels.VMCellPhoneAppointment;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BookAppointment.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÁ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000e\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120\u000e\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\t\u00102\u001a\u00020\nHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0017\u00104\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000eHÆ\u0003J\u0017\u00105\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000eHÆ\u0003J\u0015\u00106\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003J\u0015\u00107\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120\u000eHÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014HÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014HÆ\u0003Jß\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000e2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120\u000e2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014HÆ\u0001J\u0013\u0010<\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001f\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*¨\u0006A"}, d2 = {"Lcom/moneyfarm/ui/compose/BookAppointmentData;", "", "title", "", "prevWeekLabel", "nextWeekLabel", "slotsLabel", "slotsEnabled", "", "weekEntry", "Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$WeekEntry;", "selectedDay", "Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$DayEntry;", "getMonth", "Lkotlin/Function1;", "getDate", "getSlots", "onDaySelected", "", "onPrevWeek", "Lkotlin/Function0;", "onNextWeek", "onSlotsClick", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$WeekEntry;Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$DayEntry;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getTitle", "()Ljava/lang/String;", "getPrevWeekLabel", "getNextWeekLabel", "getSlotsLabel", "getSlotsEnabled", "()Z", "getWeekEntry", "()Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$WeekEntry;", "getSelectedDay", "()Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$DayEntry;", "getGetMonth", "()Lkotlin/jvm/functions/Function1;", "getGetDate", "getGetSlots", "getOnDaySelected", "getOnPrevWeek", "()Lkotlin/jvm/functions/Function0;", "getOnNextWeek", "getOnSlotsClick", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class BookAppointmentData {
    public static final int $stable = 8;
    private final Function1<VMCellPhoneAppointment.DayEntry, String> getDate;
    private final Function1<VMCellPhoneAppointment.DayEntry, String> getMonth;
    private final Function1<VMCellPhoneAppointment.DayEntry, String> getSlots;
    private final String nextWeekLabel;
    private final Function1<VMCellPhoneAppointment.DayEntry, Unit> onDaySelected;
    private final Function0<Unit> onNextWeek;
    private final Function0<Unit> onPrevWeek;
    private final Function0<Unit> onSlotsClick;
    private final String prevWeekLabel;
    private final VMCellPhoneAppointment.DayEntry selectedDay;
    private final boolean slotsEnabled;
    private final String slotsLabel;
    private final String title;
    private final VMCellPhoneAppointment.WeekEntry weekEntry;

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final Function1<VMCellPhoneAppointment.DayEntry, String> component10() {
        return this.getSlots;
    }

    public final Function1<VMCellPhoneAppointment.DayEntry, Unit> component11() {
        return this.onDaySelected;
    }

    public final Function0<Unit> component12() {
        return this.onPrevWeek;
    }

    public final Function0<Unit> component13() {
        return this.onNextWeek;
    }

    public final Function0<Unit> component14() {
        return this.onSlotsClick;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPrevWeekLabel() {
        return this.prevWeekLabel;
    }

    /* renamed from: component3, reason: from getter */
    public final String getNextWeekLabel() {
        return this.nextWeekLabel;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSlotsLabel() {
        return this.slotsLabel;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getSlotsEnabled() {
        return this.slotsEnabled;
    }

    /* renamed from: component6, reason: from getter */
    public final VMCellPhoneAppointment.WeekEntry getWeekEntry() {
        return this.weekEntry;
    }

    /* renamed from: component7, reason: from getter */
    public final VMCellPhoneAppointment.DayEntry getSelectedDay() {
        return this.selectedDay;
    }

    public final Function1<VMCellPhoneAppointment.DayEntry, String> component8() {
        return this.getMonth;
    }

    public final Function1<VMCellPhoneAppointment.DayEntry, String> component9() {
        return this.getDate;
    }

    public final BookAppointmentData copy(String title, String prevWeekLabel, String nextWeekLabel, String slotsLabel, boolean slotsEnabled, VMCellPhoneAppointment.WeekEntry weekEntry, VMCellPhoneAppointment.DayEntry selectedDay, Function1<? super VMCellPhoneAppointment.DayEntry, String> getMonth, Function1<? super VMCellPhoneAppointment.DayEntry, String> getDate, Function1<? super VMCellPhoneAppointment.DayEntry, String> getSlots, Function1<? super VMCellPhoneAppointment.DayEntry, Unit> onDaySelected, Function0<Unit> onPrevWeek, Function0<Unit> onNextWeek, Function0<Unit> onSlotsClick) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(nextWeekLabel, "nextWeekLabel");
        Intrinsics.checkNotNullParameter(slotsLabel, "slotsLabel");
        Intrinsics.checkNotNullParameter(weekEntry, "weekEntry");
        Intrinsics.checkNotNullParameter(getMonth, "getMonth");
        Intrinsics.checkNotNullParameter(getDate, "getDate");
        Intrinsics.checkNotNullParameter(getSlots, "getSlots");
        Intrinsics.checkNotNullParameter(onDaySelected, "onDaySelected");
        Intrinsics.checkNotNullParameter(onPrevWeek, "onPrevWeek");
        Intrinsics.checkNotNullParameter(onNextWeek, "onNextWeek");
        Intrinsics.checkNotNullParameter(onSlotsClick, "onSlotsClick");
        return new BookAppointmentData(title, prevWeekLabel, nextWeekLabel, slotsLabel, slotsEnabled, weekEntry, selectedDay, getMonth, getDate, getSlots, onDaySelected, onPrevWeek, onNextWeek, onSlotsClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookAppointmentData)) {
            return false;
        }
        BookAppointmentData bookAppointmentData = (BookAppointmentData) other;
        return Intrinsics.areEqual(this.title, bookAppointmentData.title) && Intrinsics.areEqual(this.prevWeekLabel, bookAppointmentData.prevWeekLabel) && Intrinsics.areEqual(this.nextWeekLabel, bookAppointmentData.nextWeekLabel) && Intrinsics.areEqual(this.slotsLabel, bookAppointmentData.slotsLabel) && this.slotsEnabled == bookAppointmentData.slotsEnabled && Intrinsics.areEqual(this.weekEntry, bookAppointmentData.weekEntry) && Intrinsics.areEqual(this.selectedDay, bookAppointmentData.selectedDay) && Intrinsics.areEqual(this.getMonth, bookAppointmentData.getMonth) && Intrinsics.areEqual(this.getDate, bookAppointmentData.getDate) && Intrinsics.areEqual(this.getSlots, bookAppointmentData.getSlots) && Intrinsics.areEqual(this.onDaySelected, bookAppointmentData.onDaySelected) && Intrinsics.areEqual(this.onPrevWeek, bookAppointmentData.onPrevWeek) && Intrinsics.areEqual(this.onNextWeek, bookAppointmentData.onNextWeek) && Intrinsics.areEqual(this.onSlotsClick, bookAppointmentData.onSlotsClick);
    }

    public int hashCode() {
        int hashCode = this.title.hashCode() * 31;
        String str = this.prevWeekLabel;
        int hashCode2 = (((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.nextWeekLabel.hashCode()) * 31) + this.slotsLabel.hashCode()) * 31) + Boolean.hashCode(this.slotsEnabled)) * 31) + this.weekEntry.hashCode()) * 31;
        VMCellPhoneAppointment.DayEntry dayEntry = this.selectedDay;
        return ((((((((((((((hashCode2 + (dayEntry != null ? dayEntry.hashCode() : 0)) * 31) + this.getMonth.hashCode()) * 31) + this.getDate.hashCode()) * 31) + this.getSlots.hashCode()) * 31) + this.onDaySelected.hashCode()) * 31) + this.onPrevWeek.hashCode()) * 31) + this.onNextWeek.hashCode()) * 31) + this.onSlotsClick.hashCode();
    }

    public String toString() {
        return "BookAppointmentData(title=" + this.title + ", prevWeekLabel=" + this.prevWeekLabel + ", nextWeekLabel=" + this.nextWeekLabel + ", slotsLabel=" + this.slotsLabel + ", slotsEnabled=" + this.slotsEnabled + ", weekEntry=" + this.weekEntry + ", selectedDay=" + this.selectedDay + ", getMonth=" + this.getMonth + ", getDate=" + this.getDate + ", getSlots=" + this.getSlots + ", onDaySelected=" + this.onDaySelected + ", onPrevWeek=" + this.onPrevWeek + ", onNextWeek=" + this.onNextWeek + ", onSlotsClick=" + this.onSlotsClick + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BookAppointmentData(String title, String str, String nextWeekLabel, String slotsLabel, boolean z, VMCellPhoneAppointment.WeekEntry weekEntry, VMCellPhoneAppointment.DayEntry dayEntry, Function1<? super VMCellPhoneAppointment.DayEntry, String> getMonth, Function1<? super VMCellPhoneAppointment.DayEntry, String> getDate, Function1<? super VMCellPhoneAppointment.DayEntry, String> getSlots, Function1<? super VMCellPhoneAppointment.DayEntry, Unit> onDaySelected, Function0<Unit> onPrevWeek, Function0<Unit> onNextWeek, Function0<Unit> onSlotsClick) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(nextWeekLabel, "nextWeekLabel");
        Intrinsics.checkNotNullParameter(slotsLabel, "slotsLabel");
        Intrinsics.checkNotNullParameter(weekEntry, "weekEntry");
        Intrinsics.checkNotNullParameter(getMonth, "getMonth");
        Intrinsics.checkNotNullParameter(getDate, "getDate");
        Intrinsics.checkNotNullParameter(getSlots, "getSlots");
        Intrinsics.checkNotNullParameter(onDaySelected, "onDaySelected");
        Intrinsics.checkNotNullParameter(onPrevWeek, "onPrevWeek");
        Intrinsics.checkNotNullParameter(onNextWeek, "onNextWeek");
        Intrinsics.checkNotNullParameter(onSlotsClick, "onSlotsClick");
        this.title = title;
        this.prevWeekLabel = str;
        this.nextWeekLabel = nextWeekLabel;
        this.slotsLabel = slotsLabel;
        this.slotsEnabled = z;
        this.weekEntry = weekEntry;
        this.selectedDay = dayEntry;
        this.getMonth = getMonth;
        this.getDate = getDate;
        this.getSlots = getSlots;
        this.onDaySelected = onDaySelected;
        this.onPrevWeek = onPrevWeek;
        this.onNextWeek = onNextWeek;
        this.onSlotsClick = onSlotsClick;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getPrevWeekLabel() {
        return this.prevWeekLabel;
    }

    public final String getNextWeekLabel() {
        return this.nextWeekLabel;
    }

    public final String getSlotsLabel() {
        return this.slotsLabel;
    }

    public final boolean getSlotsEnabled() {
        return this.slotsEnabled;
    }

    public final VMCellPhoneAppointment.WeekEntry getWeekEntry() {
        return this.weekEntry;
    }

    public final VMCellPhoneAppointment.DayEntry getSelectedDay() {
        return this.selectedDay;
    }

    public final Function1<VMCellPhoneAppointment.DayEntry, String> getGetMonth() {
        return this.getMonth;
    }

    public final Function1<VMCellPhoneAppointment.DayEntry, String> getGetDate() {
        return this.getDate;
    }

    public final Function1<VMCellPhoneAppointment.DayEntry, String> getGetSlots() {
        return this.getSlots;
    }

    public final Function1<VMCellPhoneAppointment.DayEntry, Unit> getOnDaySelected() {
        return this.onDaySelected;
    }

    public final Function0<Unit> getOnPrevWeek() {
        return this.onPrevWeek;
    }

    public final Function0<Unit> getOnNextWeek() {
        return this.onNextWeek;
    }

    public final Function0<Unit> getOnSlotsClick() {
        return this.onSlotsClick;
    }
}
