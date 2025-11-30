package com.moneyfarm.ui.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.i18n.MfStringUtils;
import io.sentry.protocol.Request;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: AbsLinearChart.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0006\u0007\b\t\nJ\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016\u0082\u0001\u0005\u000b\f\r\u000e\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ui/common/ChartDateFormatType;", "", "formatDate", "", StringLookupFactory.KEY_DATE, "Ljava/util/Date;", "HourShortFormat", "DayShortFormat", "MonthShortFormat", "YearShortFormat", "CustomDateFormat", "Lcom/moneyfarm/ui/common/ChartDateFormatType$CustomDateFormat;", "Lcom/moneyfarm/ui/common/ChartDateFormatType$DayShortFormat;", "Lcom/moneyfarm/ui/common/ChartDateFormatType$HourShortFormat;", "Lcom/moneyfarm/ui/common/ChartDateFormatType$MonthShortFormat;", "Lcom/moneyfarm/ui/common/ChartDateFormatType$YearShortFormat;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public interface ChartDateFormatType {

    /* compiled from: AbsLinearChart.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/common/ChartDateFormatType$HourShortFormat;", "Lcom/moneyfarm/ui/common/ChartDateFormatType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class HourShortFormat implements ChartDateFormatType {
        public static final int $stable = 0;
        public static final HourShortFormat INSTANCE = new HourShortFormat();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HourShortFormat)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1664899792;
        }

        public String toString() {
            return "HourShortFormat";
        }

        private HourShortFormat() {
        }

        @Override // com.moneyfarm.ui.common.ChartDateFormatType
        public String formatDate(Date date) {
            return super.formatDate(date);
        }
    }

    /* compiled from: AbsLinearChart.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/common/ChartDateFormatType$DayShortFormat;", "Lcom/moneyfarm/ui/common/ChartDateFormatType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class DayShortFormat implements ChartDateFormatType {
        public static final int $stable = 0;
        public static final DayShortFormat INSTANCE = new DayShortFormat();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DayShortFormat)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 396603414;
        }

        public String toString() {
            return "DayShortFormat";
        }

        private DayShortFormat() {
        }

        @Override // com.moneyfarm.ui.common.ChartDateFormatType
        public String formatDate(Date date) {
            return super.formatDate(date);
        }
    }

    /* compiled from: AbsLinearChart.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/common/ChartDateFormatType$MonthShortFormat;", "Lcom/moneyfarm/ui/common/ChartDateFormatType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class MonthShortFormat implements ChartDateFormatType {
        public static final int $stable = 0;
        public static final MonthShortFormat INSTANCE = new MonthShortFormat();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MonthShortFormat)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2130585330;
        }

        public String toString() {
            return "MonthShortFormat";
        }

        private MonthShortFormat() {
        }

        @Override // com.moneyfarm.ui.common.ChartDateFormatType
        public String formatDate(Date date) {
            return super.formatDate(date);
        }
    }

    /* compiled from: AbsLinearChart.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/common/ChartDateFormatType$YearShortFormat;", "Lcom/moneyfarm/ui/common/ChartDateFormatType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class YearShortFormat implements ChartDateFormatType {
        public static final int $stable = 0;
        public static final YearShortFormat INSTANCE = new YearShortFormat();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof YearShortFormat)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 527388983;
        }

        public String toString() {
            return "YearShortFormat";
        }

        private YearShortFormat() {
        }

        @Override // com.moneyfarm.ui.common.ChartDateFormatType
        public String formatDate(Date date) {
            return super.formatDate(date);
        }
    }

    /* compiled from: AbsLinearChart.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/ui/common/ChartDateFormatType$CustomDateFormat;", "Lcom/moneyfarm/ui/common/ChartDateFormatType;", "customDateFormat", "", "locale", "Ljava/util/Locale;", RemoteConfigConstants.RequestFieldKey.TIME_ZONE, "Ljava/util/TimeZone;", "<init>", "(Ljava/lang/String;Ljava/util/Locale;Ljava/util/TimeZone;)V", "getCustomDateFormat", "()Ljava/lang/String;", "getLocale", "()Ljava/util/Locale;", "getTimeZone", "()Ljava/util/TimeZone;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class CustomDateFormat implements ChartDateFormatType {
        public static final int $stable = 8;
        private final String customDateFormat;
        private final Locale locale;
        private final TimeZone timeZone;

        public static /* synthetic */ CustomDateFormat copy$default(CustomDateFormat customDateFormat, String str, Locale locale, TimeZone timeZone, int i, Object obj) {
            if ((i & 1) != 0) {
                str = customDateFormat.customDateFormat;
            }
            if ((i & 2) != 0) {
                locale = customDateFormat.locale;
            }
            if ((i & 4) != 0) {
                timeZone = customDateFormat.timeZone;
            }
            return customDateFormat.copy(str, locale, timeZone);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCustomDateFormat() {
            return this.customDateFormat;
        }

        /* renamed from: component2, reason: from getter */
        public final Locale getLocale() {
            return this.locale;
        }

        /* renamed from: component3, reason: from getter */
        public final TimeZone getTimeZone() {
            return this.timeZone;
        }

        public final CustomDateFormat copy(String customDateFormat, Locale locale, TimeZone timeZone) {
            Intrinsics.checkNotNullParameter(customDateFormat, "customDateFormat");
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(timeZone, "timeZone");
            return new CustomDateFormat(customDateFormat, locale, timeZone);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomDateFormat)) {
                return false;
            }
            CustomDateFormat customDateFormat = (CustomDateFormat) other;
            return Intrinsics.areEqual(this.customDateFormat, customDateFormat.customDateFormat) && Intrinsics.areEqual(this.locale, customDateFormat.locale) && Intrinsics.areEqual(this.timeZone, customDateFormat.timeZone);
        }

        public int hashCode() {
            return (((this.customDateFormat.hashCode() * 31) + this.locale.hashCode()) * 31) + this.timeZone.hashCode();
        }

        public String toString() {
            return "CustomDateFormat(customDateFormat=" + this.customDateFormat + ", locale=" + this.locale + ", timeZone=" + this.timeZone + ")";
        }

        public CustomDateFormat(String customDateFormat, Locale locale, TimeZone timeZone) {
            Intrinsics.checkNotNullParameter(customDateFormat, "customDateFormat");
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(timeZone, "timeZone");
            this.customDateFormat = customDateFormat;
            this.locale = locale;
            this.timeZone = timeZone;
        }

        @Override // com.moneyfarm.ui.common.ChartDateFormatType
        public String formatDate(Date date) {
            return super.formatDate(date);
        }

        public final String getCustomDateFormat() {
            return this.customDateFormat;
        }

        public final Locale getLocale() {
            return this.locale;
        }

        public final TimeZone getTimeZone() {
            return this.timeZone;
        }
    }

    /* compiled from: AbsLinearChart.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class DefaultImpls {
        @Deprecated
        public static String formatDate(ChartDateFormatType chartDateFormatType, Date date) {
            Intrinsics.checkNotNullParameter(date, "date");
            return ChartDateFormatType.super.formatDate(date);
        }
    }

    default String formatDate(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        if (this instanceof HourShortFormat) {
            return MfStringUtils.INSTANCE.formatPerformanceChartTimeShortHours(date);
        }
        if ((this instanceof DayShortFormat) || (this instanceof MonthShortFormat)) {
            return MfStringUtils.INSTANCE.formatDateShortMonthDay(date);
        }
        if (this instanceof YearShortFormat) {
            return MfStringUtils.INSTANCE.formatShortYearlyDate(date);
        }
        if (!(this instanceof CustomDateFormat)) {
            throw new NoWhenBranchMatchedException();
        }
        CustomDateFormat customDateFormat = (CustomDateFormat) this;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(customDateFormat.getCustomDateFormat(), customDateFormat.getLocale());
        simpleDateFormat.setTimeZone(customDateFormat.getTimeZone());
        return simpleDateFormat.format(date);
    }
}
