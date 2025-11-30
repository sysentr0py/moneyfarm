package com.moneyfarm.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.time.TimeZones;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: MfTimeUtil.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\n\u001a\u00020\u0007*\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000eJ\u001a\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0017J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/utils/MfTimeUtil;", "", "<init>", "()V", "DATE_FORMAT_SERVER_TIMESTAMP", "Ljava/text/SimpleDateFormat;", "currentCalendarUTC", "Ljava/util/Calendar;", "getCurrentCalendarUTC", "()Ljava/util/Calendar;", "setTimeToMidnight", "getDaysFromExpiration", "", "expirationDate", "Ljava/util/Date;", "getCountDownValues", "Lcom/moneyfarm/utils/MfTimeUtil$CountDown;", "expireDate", "startDate", "getMonthsBetween", "endDate", "getDateWithServerTimeStamp", StringLookupFactory.KEY_DATE, "", "parseISOInstant", "Ljava/time/Instant;", "timestamp", "getStringTimeStampWithDate", "CountDown", "utils_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class MfTimeUtil {
    public static final MfTimeUtil INSTANCE = new MfTimeUtil();
    private static final SimpleDateFormat DATE_FORMAT_SERVER_TIMESTAMP = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);

    private MfTimeUtil() {
    }

    public final Calendar getCurrentCalendarUTC() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(TimeZones.GMT_ID));
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        return calendar;
    }

    public final Calendar setTimeToMidnight(Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "<this>");
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    public final int getDaysFromExpiration(Date expirationDate) {
        Intrinsics.checkNotNullParameter(expirationDate, "expirationDate");
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(TimeZones.GMT_ID));
        calendar.setTime(expirationDate);
        MfTimeUtil mfTimeUtil = INSTANCE;
        Intrinsics.checkNotNull(calendar);
        mfTimeUtil.setTimeToMidnight(calendar);
        Calendar timeToMidnight = setTimeToMidnight(getCurrentCalendarUTC());
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        Date time2 = timeToMidnight.getTime();
        Intrinsics.checkNotNullExpressionValue(time2, "getTime(...)");
        return getCountDownValues(time, time2).getDays();
    }

    public static /* synthetic */ CountDown getCountDownValues$default(MfTimeUtil mfTimeUtil, Date date, Date date2, int i, Object obj) {
        if ((i & 2) != 0) {
            date2 = new Date();
        }
        return mfTimeUtil.getCountDownValues(date, date2);
    }

    public final CountDown getCountDownValues(Date expireDate, Date startDate) {
        Intrinsics.checkNotNullParameter(expireDate, "expireDate");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Duration between = Duration.between(startDate.toInstant(), expireDate.toInstant());
        return new CountDown(Math.max(0, (int) between.toDays()), Math.max(0, (int) (between.toHours() - (r6 * 24))));
    }

    /* compiled from: MfTimeUtil.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/utils/MfTimeUtil$CountDown;", "", "days", "", "hour", "<init>", "(II)V", "getDays", "()I", "getHour", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "utils_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class CountDown {
        private final int days;
        private final int hour;

        public static /* synthetic */ CountDown copy$default(CountDown countDown, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = countDown.days;
            }
            if ((i3 & 2) != 0) {
                i2 = countDown.hour;
            }
            return countDown.copy(i, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getDays() {
            return this.days;
        }

        /* renamed from: component2, reason: from getter */
        public final int getHour() {
            return this.hour;
        }

        public final CountDown copy(int days, int hour) {
            return new CountDown(days, hour);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CountDown)) {
                return false;
            }
            CountDown countDown = (CountDown) other;
            return this.days == countDown.days && this.hour == countDown.hour;
        }

        public int hashCode() {
            return (Integer.hashCode(this.days) * 31) + Integer.hashCode(this.hour);
        }

        public String toString() {
            return "CountDown(days=" + this.days + ", hour=" + this.hour + ")";
        }

        public CountDown(int i, int i2) {
            this.days = i;
            this.hour = i2;
        }

        public final int getDays() {
            return this.days;
        }

        public final int getHour() {
            return this.hour;
        }
    }

    private static final LocalDate getMonthsBetween$getLocalDate(Date date) {
        Instant instant;
        ZonedDateTime atZone;
        if (date == null || (instant = date.toInstant()) == null || (atZone = instant.atZone(ZoneId.of(TimeZones.GMT_ID))) == null) {
            return null;
        }
        return atZone.toLocalDate();
    }

    public final int getMonthsBetween(Date startDate, Date endDate) {
        LocalDate monthsBetween$getLocalDate;
        LocalDate monthsBetween$getLocalDate2 = getMonthsBetween$getLocalDate(startDate);
        if (monthsBetween$getLocalDate2 == null || (monthsBetween$getLocalDate = getMonthsBetween$getLocalDate(endDate)) == null) {
            return -1;
        }
        Period between = Period.between(monthsBetween$getLocalDate2, monthsBetween$getLocalDate);
        return (between.getYears() * 12) + between.getMonths();
    }

    public final Date getDateWithServerTimeStamp(String date) {
        if (date == null) {
            return null;
        }
        try {
            SimpleDateFormat simpleDateFormat = DATE_FORMAT_SERVER_TIMESTAMP;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(TimeZones.GMT_ID));
            return simpleDateFormat.parse(date);
        } catch (ParseException unused) {
            return null;
        }
    }

    public final Instant parseISOInstant(String timestamp) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        try {
            return Instant.parse(timestamp);
        } catch (DateTimeParseException unused) {
            return null;
        }
    }

    public final String getStringTimeStampWithDate(Date date) {
        if (date == null) {
            return null;
        }
        try {
            SimpleDateFormat simpleDateFormat = DATE_FORMAT_SERVER_TIMESTAMP;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(TimeZones.GMT_ID));
            return simpleDateFormat.format(date);
        } catch (ParseException unused) {
            return null;
        }
    }
}
