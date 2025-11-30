package com.moneyfarm.i18n;

import android.icu.util.Currency;
import android.text.format.DateUtils;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.sentry.Session;
import io.sentry.protocol.Request;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: I18n.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0013\u001a\u00020\u0014*\u00020\u000eJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\bJ\n\u0010\u0018\u001a\u00020\u0019*\u00020\u001aJ\n\u0010\u001b\u001a\u00020\u0019*\u00020\u001aJ\n\u0010\u001c\u001a\u00020\u0019*\u00020\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/i18n/I18n;", "", "<init>", "()V", "platformUK", "Lcom/moneyfarm/i18n/Platform;", "platformIT", "localeUK", "Ljava/util/Locale;", "localeIT", "timeZoneUK", "Ljava/util/TimeZone;", "timeZoneIT", "platformData", "Lcom/moneyfarm/i18n/I18n$PlatformData;", "getPlatformData", "()Lcom/moneyfarm/i18n/I18n$PlatformData;", "setPlatformData", "(Lcom/moneyfarm/i18n/I18n$PlatformData;)V", "getCurrencyCode", "", Session.JsonKeys.INIT, "", "loc", "isToday", "", "Ljava/util/Date;", "isYesterday", "isCurrentYear", "PlatformData", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class I18n {
    private static final Locale localeIT;
    private static final Locale localeUK;
    private static PlatformData platformData;
    private static final TimeZone timeZoneIT;
    private static final TimeZone timeZoneUK;
    public static final I18n INSTANCE = new I18n();
    private static final Platform platformUK = Platform.UK;
    private static final Platform platformIT = Platform.IT;

    /* compiled from: I18n.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/i18n/I18n$PlatformData;", "", "platform", "Lcom/moneyfarm/i18n/Platform;", "locale", "Ljava/util/Locale;", RemoteConfigConstants.RequestFieldKey.TIME_ZONE, "Ljava/util/TimeZone;", "<init>", "(Lcom/moneyfarm/i18n/Platform;Ljava/util/Locale;Ljava/util/TimeZone;)V", "getPlatform", "()Lcom/moneyfarm/i18n/Platform;", "getLocale", "()Ljava/util/Locale;", "getTimeZone", "()Ljava/util/TimeZone;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class PlatformData {
        private final Locale locale;
        private final Platform platform;
        private final TimeZone timeZone;

        public static /* synthetic */ PlatformData copy$default(PlatformData platformData, Platform platform, Locale locale, TimeZone timeZone, int i, Object obj) {
            if ((i & 1) != 0) {
                platform = platformData.platform;
            }
            if ((i & 2) != 0) {
                locale = platformData.locale;
            }
            if ((i & 4) != 0) {
                timeZone = platformData.timeZone;
            }
            return platformData.copy(platform, locale, timeZone);
        }

        /* renamed from: component1, reason: from getter */
        public final Platform getPlatform() {
            return this.platform;
        }

        /* renamed from: component2, reason: from getter */
        public final Locale getLocale() {
            return this.locale;
        }

        /* renamed from: component3, reason: from getter */
        public final TimeZone getTimeZone() {
            return this.timeZone;
        }

        public final PlatformData copy(Platform platform, Locale locale, TimeZone timeZone) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(timeZone, "timeZone");
            return new PlatformData(platform, locale, timeZone);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlatformData)) {
                return false;
            }
            PlatformData platformData = (PlatformData) other;
            return this.platform == platformData.platform && Intrinsics.areEqual(this.locale, platformData.locale) && Intrinsics.areEqual(this.timeZone, platformData.timeZone);
        }

        public int hashCode() {
            return (((this.platform.hashCode() * 31) + this.locale.hashCode()) * 31) + this.timeZone.hashCode();
        }

        public String toString() {
            return "PlatformData(platform=" + this.platform + ", locale=" + this.locale + ", timeZone=" + this.timeZone + ")";
        }

        public PlatformData(Platform platform, Locale locale, TimeZone timeZone) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(timeZone, "timeZone");
            this.platform = platform;
            this.locale = locale;
            this.timeZone = timeZone;
        }

        public final Locale getLocale() {
            return this.locale;
        }

        public final Platform getPlatform() {
            return this.platform;
        }

        public final TimeZone getTimeZone() {
            return this.timeZone;
        }
    }

    private I18n() {
    }

    static {
        Locale UK = Locale.UK;
        Intrinsics.checkNotNullExpressionValue(UK, "UK");
        localeUK = UK;
        Locale ITALY = Locale.ITALY;
        Intrinsics.checkNotNullExpressionValue(ITALY, "ITALY");
        localeIT = ITALY;
        TimeZone timeZone = TimeZone.getTimeZone("Europe/London");
        Intrinsics.checkNotNullExpressionValue(timeZone, "getTimeZone(...)");
        timeZoneUK = timeZone;
        TimeZone timeZone2 = TimeZone.getTimeZone("Europe/Rome");
        Intrinsics.checkNotNullExpressionValue(timeZone2, "getTimeZone(...)");
        timeZoneIT = timeZone2;
        Platform platform = Platform.UK;
        Locale UK2 = Locale.UK;
        Intrinsics.checkNotNullExpressionValue(UK2, "UK");
        TimeZone timeZone3 = TimeZone.getTimeZone("Europe/London");
        Intrinsics.checkNotNullExpressionValue(timeZone3, "getTimeZone(...)");
        platformData = new PlatformData(platform, UK2, timeZone3);
    }

    public final PlatformData getPlatformData() {
        return platformData;
    }

    public final void setPlatformData(PlatformData platformData2) {
        Intrinsics.checkNotNullParameter(platformData2, "<set-?>");
        platformData = platformData2;
    }

    public final String getCurrencyCode(PlatformData platformData2) {
        Intrinsics.checkNotNullParameter(platformData2, "<this>");
        String currencyCode = Currency.getInstance(platformData2.getLocale()).getCurrencyCode();
        Intrinsics.checkNotNullExpressionValue(currencyCode, "getCurrencyCode(...)");
        return currencyCode;
    }

    public final void init(Locale loc) {
        PlatformData platformData2;
        Intrinsics.checkNotNullParameter(loc, "loc");
        if (Intrinsics.areEqual(loc, Locale.ITALY)) {
            platformData2 = new PlatformData(platformIT, localeIT, timeZoneIT);
        } else {
            platformData2 = new PlatformData(platformUK, localeUK, timeZoneUK);
        }
        platformData = platformData2;
        Formatters.INSTANCE.init(platformData.getLocale(), platformData.getTimeZone());
    }

    public final boolean isToday(Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        return DateUtils.isToday(date.getTime());
    }

    public final boolean isYesterday(Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        return DateUtils.isToday(date.getTime() + 86400000);
    }

    public final boolean isCurrentYear(Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        calendar.setTime(date);
        return i == calendar.get(1);
    }
}
