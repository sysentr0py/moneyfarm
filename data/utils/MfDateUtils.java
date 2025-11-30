package com.moneyfarm.data.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.time.TimeZones;

/* compiled from: MfDateUtils.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u0017\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u0013H\u0002J\u0016\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/data/utils/MfDateUtils;", "", "<init>", "()V", "DATE_FORMAT_SERVER", "Ljava/text/SimpleDateFormat;", "DATE_FORMAT_SERVER_TIMESTAMP", "parseServerDateToLong", "", "Lcom/moneyfarm/domain/entities/DateTime;", "serverDate", "", "(Ljava/lang/String;)Ljava/lang/Long;", "parseServerTimestampToLong", "parseServerDateWithTime", "calendar", "Ljava/util/Calendar;", "parseServerDate", "getTimeZone", "Ljava/util/TimeZone;", "kotlin.jvm.PlatformType", "parseStringDateToIso", "inputDate", "originalFormat", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfDateUtils {
    public static final MfDateUtils INSTANCE = new MfDateUtils();
    private static final SimpleDateFormat DATE_FORMAT_SERVER = new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.US);
    private static final SimpleDateFormat DATE_FORMAT_SERVER_TIMESTAMP = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);

    private MfDateUtils() {
    }

    public final Long parseServerDateToLong(String serverDate) {
        if (serverDate == null) {
            return null;
        }
        try {
            SimpleDateFormat simpleDateFormat = DATE_FORMAT_SERVER;
            simpleDateFormat.setTimeZone(INSTANCE.getTimeZone());
            Date parse = simpleDateFormat.parse(serverDate);
            if (parse != null) {
                return Long.valueOf(parse.getTime());
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final Long parseServerTimestampToLong(String serverDate) {
        if (serverDate == null) {
            return null;
        }
        try {
            SimpleDateFormat simpleDateFormat = DATE_FORMAT_SERVER_TIMESTAMP;
            simpleDateFormat.setTimeZone(INSTANCE.getTimeZone());
            Date parse = simpleDateFormat.parse(serverDate);
            if (parse != null) {
                return Long.valueOf(parse.getTime());
            }
            return null;
        } catch (ParseException unused) {
            return null;
        }
    }

    public final String parseServerDateWithTime(Calendar calendar) {
        if (calendar == null) {
            return null;
        }
        return DATE_FORMAT_SERVER_TIMESTAMP.format(calendar.getTime());
    }

    public final String parseServerDate(Calendar calendar) {
        if (calendar == null) {
            return null;
        }
        return DATE_FORMAT_SERVER.format(calendar.getTime());
    }

    private final TimeZone getTimeZone() {
        return TimeZone.getTimeZone(TimeZones.GMT_ID);
    }

    public final String parseStringDateToIso(String inputDate, String originalFormat) {
        Intrinsics.checkNotNullParameter(inputDate, "inputDate");
        Intrinsics.checkNotNullParameter(originalFormat, "originalFormat");
        try {
            String format = LocalDate.parse(inputDate, DateTimeFormatter.ofPattern(originalFormat)).format(DateTimeFormatter.ofPattern(Input.DatePickerInput.DEFAULT_DATE_FORMAT));
            Intrinsics.checkNotNull(format);
            return format;
        } catch (DateTimeParseException unused) {
            throw new IllegalArgumentException("Invalid date format. Expected dd/MM/yyyy, got: " + inputDate);
        }
    }
}
