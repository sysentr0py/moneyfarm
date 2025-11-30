package com.moneyfarm.sections.instrument.trading.recurring;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.protocol.Request;
import java.time.Instant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTradingRecurringScheduleScreenState.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleScreenState;", "", "dateOptions", "", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleScreenState$DateOption;", "selectedDate", "Ljava/time/Instant;", "<init>", "(Ljava/util/List;Ljava/time/Instant;)V", "getDateOptions", "()Ljava/util/List;", "getSelectedDate", "()Ljava/time/Instant;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "DateOption", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class InstrumentTradingRecurringScheduleScreenState {
    public static final int $stable = 8;
    private final List<DateOption> dateOptions;
    private final Instant selectedDate;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InstrumentTradingRecurringScheduleScreenState copy$default(InstrumentTradingRecurringScheduleScreenState instrumentTradingRecurringScheduleScreenState, List list, Instant instant, int i, Object obj) {
        if ((i & 1) != 0) {
            list = instrumentTradingRecurringScheduleScreenState.dateOptions;
        }
        if ((i & 2) != 0) {
            instant = instrumentTradingRecurringScheduleScreenState.selectedDate;
        }
        return instrumentTradingRecurringScheduleScreenState.copy(list, instant);
    }

    public final List<DateOption> component1() {
        return this.dateOptions;
    }

    /* renamed from: component2, reason: from getter */
    public final Instant getSelectedDate() {
        return this.selectedDate;
    }

    public final InstrumentTradingRecurringScheduleScreenState copy(List<DateOption> dateOptions, Instant selectedDate) {
        Intrinsics.checkNotNullParameter(dateOptions, "dateOptions");
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        return new InstrumentTradingRecurringScheduleScreenState(dateOptions, selectedDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentTradingRecurringScheduleScreenState)) {
            return false;
        }
        InstrumentTradingRecurringScheduleScreenState instrumentTradingRecurringScheduleScreenState = (InstrumentTradingRecurringScheduleScreenState) other;
        return Intrinsics.areEqual(this.dateOptions, instrumentTradingRecurringScheduleScreenState.dateOptions) && Intrinsics.areEqual(this.selectedDate, instrumentTradingRecurringScheduleScreenState.selectedDate);
    }

    public int hashCode() {
        return (this.dateOptions.hashCode() * 31) + this.selectedDate.hashCode();
    }

    public String toString() {
        return "InstrumentTradingRecurringScheduleScreenState(dateOptions=" + this.dateOptions + ", selectedDate=" + this.selectedDate + ")";
    }

    public InstrumentTradingRecurringScheduleScreenState(List<DateOption> dateOptions, Instant selectedDate) {
        Intrinsics.checkNotNullParameter(dateOptions, "dateOptions");
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        this.dateOptions = dateOptions;
        this.selectedDate = selectedDate;
    }

    public final List<DateOption> getDateOptions() {
        return this.dateOptions;
    }

    public final Instant getSelectedDate() {
        return this.selectedDate;
    }

    /* compiled from: InstrumentTradingRecurringScheduleScreenState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleScreenState$DateOption;", "", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "descriptionKey", "nextOrderDate", "Ljava/time/Instant;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/Instant;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTitleKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getDescriptionKey-JxLJQgU", "getNextOrderDate", "()Ljava/time/Instant;", "component1", "component1-JxLJQgU", "component2", "component2-JxLJQgU", "component3", "copy", "copy-wzxnaSQ", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/Instant;)Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleScreenState$DateOption;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class DateOption {
        public static final int $stable = 8;
        private final String descriptionKey;
        private final Instant nextOrderDate;
        private final String titleKey;

        public /* synthetic */ DateOption(String str, String str2, Instant instant, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, instant);
        }

        /* renamed from: copy-wzxnaSQ$default, reason: not valid java name */
        public static /* synthetic */ DateOption m19787copywzxnaSQ$default(DateOption dateOption, String str, String str2, Instant instant, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dateOption.titleKey;
            }
            if ((i & 2) != 0) {
                str2 = dateOption.descriptionKey;
            }
            if ((i & 4) != 0) {
                instant = dateOption.nextOrderDate;
            }
            return dateOption.m19790copywzxnaSQ(str, str2, instant);
        }

        /* renamed from: component1-JxLJQgU, reason: not valid java name and from getter */
        public final String getTitleKey() {
            return this.titleKey;
        }

        /* renamed from: component2-JxLJQgU, reason: not valid java name and from getter */
        public final String getDescriptionKey() {
            return this.descriptionKey;
        }

        /* renamed from: component3, reason: from getter */
        public final Instant getNextOrderDate() {
            return this.nextOrderDate;
        }

        /* renamed from: copy-wzxnaSQ, reason: not valid java name */
        public final DateOption m19790copywzxnaSQ(String titleKey, String descriptionKey, Instant nextOrderDate) {
            Intrinsics.checkNotNullParameter(titleKey, "titleKey");
            Intrinsics.checkNotNullParameter(descriptionKey, "descriptionKey");
            Intrinsics.checkNotNullParameter(nextOrderDate, "nextOrderDate");
            return new DateOption(titleKey, descriptionKey, nextOrderDate, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DateOption)) {
                return false;
            }
            DateOption dateOption = (DateOption) other;
            return MfSSmithersKey.m12706equalsimpl0(this.titleKey, dateOption.titleKey) && MfSSmithersKey.m12706equalsimpl0(this.descriptionKey, dateOption.descriptionKey) && Intrinsics.areEqual(this.nextOrderDate, dateOption.nextOrderDate);
        }

        public int hashCode() {
            return (((MfSSmithersKey.m12707hashCodeimpl(this.titleKey) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.descriptionKey)) * 31) + this.nextOrderDate.hashCode();
        }

        public String toString() {
            return "DateOption(titleKey=" + MfSSmithersKey.m12708toStringimpl(this.titleKey) + ", descriptionKey=" + MfSSmithersKey.m12708toStringimpl(this.descriptionKey) + ", nextOrderDate=" + this.nextOrderDate + ")";
        }

        private DateOption(String titleKey, String descriptionKey, Instant nextOrderDate) {
            Intrinsics.checkNotNullParameter(titleKey, "titleKey");
            Intrinsics.checkNotNullParameter(descriptionKey, "descriptionKey");
            Intrinsics.checkNotNullParameter(nextOrderDate, "nextOrderDate");
            this.titleKey = titleKey;
            this.descriptionKey = descriptionKey;
            this.nextOrderDate = nextOrderDate;
        }

        /* renamed from: getDescriptionKey-JxLJQgU, reason: not valid java name */
        public final String m19791getDescriptionKeyJxLJQgU() {
            return this.descriptionKey;
        }

        public final Instant getNextOrderDate() {
            return this.nextOrderDate;
        }

        /* renamed from: getTitleKey-JxLJQgU, reason: not valid java name */
        public final String m19792getTitleKeyJxLJQgU() {
            return this.titleKey;
        }
    }
}
