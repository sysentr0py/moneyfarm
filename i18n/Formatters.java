package com.moneyfarm.i18n;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.pension.transferonly.screens.TOValueViewModel;
import io.sentry.Session;
import io.sentry.protocol.Message;
import io.sentry.protocol.SentryStackFrame;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.Currency;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: Formatters.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u0000 \b2\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t"}, d2 = {"Lcom/moneyfarm/i18n/Formatters;", "", "<init>", "()V", "CURRENCY", "PERCENTAGE", "DATE", "TIME", "Companion", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class Formatters {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: Formatters.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012J\"\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0018\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0006\u0010\u001e\u001a\u00020\u001fJ=\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0018¢\u0006\u0002\u0010\"J\b\u0010#\u001a\u0004\u0018\u00010\u000bJ\b\u0010$\u001a\u0004\u0018\u00010\u000bR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006%"}, d2 = {"Lcom/moneyfarm/i18n/Formatters$CURRENCY;", "", "<init>", "(Ljava/lang/String;I)V", "Simple", "WithDecimals", "NoSymbol", "NoSymbolWithDecimals", "formatter", "Ljava/text/NumberFormat;", SentryStackFrame.JsonKeys.SYMBOL, "", "currencyCode", "setFormat", "", "format", "locale", "Ljava/util/Locale;", "setFormat$i18n_playStoreRelease", "adjustSymbol", "platform", "Lcom/moneyfarm/i18n/Platform;", Message.JsonKeys.FORMATTED, "overrideSymbolWith", "Landroid/icu/util/Currency;", "formatValue", "number", "", "shortenThousands", "", "getMaximumFractionDigits", "", "withFractionDigits", "overrideCurrency", "(Lcom/moneyfarm/i18n/Platform;DZLjava/lang/Integer;Landroid/icu/util/Currency;)Ljava/lang/String;", "getSymbol", "getCurrencyCode", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CURRENCY extends Enum<CURRENCY> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CURRENCY[] $VALUES;
        private String currencyCode;
        private NumberFormat formatter;
        private String symbol;
        public static final CURRENCY Simple = new CURRENCY("Simple", 0);
        public static final CURRENCY WithDecimals = new CURRENCY("WithDecimals", 1);
        public static final CURRENCY NoSymbol = new CURRENCY("NoSymbol", 2);
        public static final CURRENCY NoSymbolWithDecimals = new CURRENCY("NoSymbolWithDecimals", 3);

        /* compiled from: Formatters.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[Platform.values().length];
                try {
                    iArr[Platform.UK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Platform.IT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[CURRENCY.values().length];
                try {
                    iArr2[CURRENCY.NoSymbol.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[CURRENCY.NoSymbolWithDecimals.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        private static final /* synthetic */ CURRENCY[] $values() {
            return new CURRENCY[]{Simple, WithDecimals, NoSymbol, NoSymbolWithDecimals};
        }

        public static EnumEntries<CURRENCY> getEntries() {
            return $ENTRIES;
        }

        public static CURRENCY valueOf(String str) {
            return (CURRENCY) Enum.valueOf(CURRENCY.class, str);
        }

        public static CURRENCY[] values() {
            return (CURRENCY[]) $VALUES.clone();
        }

        private CURRENCY(String str, int i) {
            super(str, i);
        }

        static {
            CURRENCY[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        public final void setFormat$i18n_playStoreRelease(NumberFormat format, Locale locale) {
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(locale, "locale");
            this.formatter = format;
            Currency currency = format.getCurrency();
            this.symbol = currency != null ? currency.getSymbol(locale) : null;
            Currency currency2 = format.getCurrency();
            this.currencyCode = currency2 != null ? currency2.getCurrencyCode() : null;
        }

        private final String adjustSymbol(Platform platform, String r9, android.icu.util.Currency overrideSymbolWith) {
            String str;
            if (overrideSymbolWith == null || (str = MfStringUtils.INSTANCE.getCurrencySymbol(overrideSymbolWith)) == null) {
                str = this.symbol;
            }
            int i = WhenMappings.$EnumSwitchMapping$1[ordinal()];
            if (i == 1 || i == 2) {
                return r9;
            }
            int i2 = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                return r9 + StringUtils.SPACE + str;
            }
            if (StringsKt.contains$default((CharSequence) r9, (CharSequence) InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, false, 2, (Object) null)) {
                return InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + str + StringsKt.replace$default(r9, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, "", false, 4, (Object) null);
            }
            return str + r9;
        }

        private final String formatValue(double number, boolean shortenThousands) {
            return MfStringUtils.INSTANCE.formatValue(number, (NumberFormat) Formatters.INSTANCE.checkFormatter(this.formatter), shortenThousands);
        }

        public final int getMaximumFractionDigits() {
            return ((NumberFormat) Formatters.INSTANCE.checkFormatter(this.formatter)).getMaximumFractionDigits();
        }

        public static /* synthetic */ String format$default(CURRENCY currency, Platform platform, double d, boolean z, Integer num, android.icu.util.Currency currency2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: format");
            }
            if ((i & 4) != 0) {
                z = false;
            }
            return currency.format(platform, d, z, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : currency2);
        }

        public final String format(Platform platform, double number, boolean shortenThousands, Integer withFractionDigits, android.icu.util.Currency overrideCurrency) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            int maximumFractionDigits = ((NumberFormat) Formatters.INSTANCE.checkFormatter(this.formatter)).getMaximumFractionDigits();
            if (withFractionDigits != null) {
                ((NumberFormat) Formatters.INSTANCE.checkFormatter(this.formatter)).setMaximumFractionDigits(withFractionDigits.intValue());
            }
            String adjustSymbol = adjustSymbol(platform, formatValue(number, shortenThousands), overrideCurrency);
            ((NumberFormat) Formatters.INSTANCE.checkFormatter(this.formatter)).setMaximumFractionDigits(maximumFractionDigits);
            return adjustSymbol;
        }

        public final String getSymbol() {
            return this.symbol;
        }

        public final String getCurrencyCode() {
            return this.currencyCode;
        }
    }

    /* compiled from: Formatters.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000eJ\u000e\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0012J\u000e\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/i18n/Formatters$PERCENTAGE;", "", "<init>", "(Ljava/lang/String;I)V", "Simple", "RoundFormatterHalfEven", "RoundFormatterCeiling", "PerformanceFormatter", "PerformanceFormatterTwoDigits", "formatter", "Ljava/text/NumberFormat;", "setFormat", "", "format", "setFormat$i18n_playStoreRelease", "", "number", "", "", "obj", "", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PERCENTAGE extends Enum<PERCENTAGE> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PERCENTAGE[] $VALUES;
        private NumberFormat formatter;
        public static final PERCENTAGE Simple = new PERCENTAGE("Simple", 0);
        public static final PERCENTAGE RoundFormatterHalfEven = new PERCENTAGE("RoundFormatterHalfEven", 1);
        public static final PERCENTAGE RoundFormatterCeiling = new PERCENTAGE("RoundFormatterCeiling", 2);
        public static final PERCENTAGE PerformanceFormatter = new PERCENTAGE("PerformanceFormatter", 3);
        public static final PERCENTAGE PerformanceFormatterTwoDigits = new PERCENTAGE("PerformanceFormatterTwoDigits", 4);

        private static final /* synthetic */ PERCENTAGE[] $values() {
            return new PERCENTAGE[]{Simple, RoundFormatterHalfEven, RoundFormatterCeiling, PerformanceFormatter, PerformanceFormatterTwoDigits};
        }

        public static EnumEntries<PERCENTAGE> getEntries() {
            return $ENTRIES;
        }

        public static PERCENTAGE valueOf(String str) {
            return (PERCENTAGE) Enum.valueOf(PERCENTAGE.class, str);
        }

        public static PERCENTAGE[] values() {
            return (PERCENTAGE[]) $VALUES.clone();
        }

        private PERCENTAGE(String str, int i) {
            super(str, i);
        }

        static {
            PERCENTAGE[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        public final void setFormat$i18n_playStoreRelease(NumberFormat format) {
            Intrinsics.checkNotNullParameter(format, "format");
            this.formatter = format;
        }

        public final String format(double number) {
            String format = ((NumberFormat) Formatters.INSTANCE.checkFormatter(this.formatter)).format(number);
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        public final String format(long number) {
            String format = ((NumberFormat) Formatters.INSTANCE.checkFormatter(this.formatter)).format(number);
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        public final String format(Object obj) {
            Intrinsics.checkNotNullParameter(obj, "obj");
            String format = ((NumberFormat) Formatters.INSTANCE.checkFormatter(this.formatter)).format(obj);
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }
    }

    /* compiled from: Formatters.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001eH\u0000¢\u0006\u0002\b\"J\u0018\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001eH\u0002J\u000e\u0010!\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u000e\u0010!\u001a\u00020$2\u0006\u0010(\u001a\u00020)R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006*"}, d2 = {"Lcom/moneyfarm/i18n/Formatters$DATE;", "", "<init>", "(Ljava/lang/String;I)V", "Short", "Medium", "Long", "Full", "Simple", "ShortDayMonth", "ShortMonthDay", "ShortMonth", "LongDayMonthYear", "ShortMonthYear", "LongMonthYear", "LongMonth", "LongYear", "ShortWeekdayDay", "WeekdayDayMonth", "WeekdayDayMonthYear", "PrettyCurrentYear", "PrettyPastYears", "ShortMonthly", "ShortYearly", ExifInterface.TAG_DATETIME, "DateTimeMonthShort12Hours", "DateTimeMonthShort24Hours", "DateTimeShortMonth", "DateTimeShortMonthNoSeconds", "formatter", "Ljava/text/DateFormat;", "setFormat", "", "format", "setFormat$i18n_playStoreRelease", "formatNth", "", StringLookupFactory.KEY_DATE, "Ljava/util/Date;", "dateFormat", "obj", "", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DATE extends Enum<DATE> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DATE[] $VALUES;
        private DateFormat formatter;
        public static final DATE Short = new DATE("Short", 0);
        public static final DATE Medium = new DATE("Medium", 1);
        public static final DATE Long = new DATE("Long", 2);
        public static final DATE Full = new DATE("Full", 3);
        public static final DATE Simple = new DATE("Simple", 4);
        public static final DATE ShortDayMonth = new DATE("ShortDayMonth", 5);
        public static final DATE ShortMonthDay = new DATE("ShortMonthDay", 6);
        public static final DATE ShortMonth = new DATE("ShortMonth", 7);
        public static final DATE LongDayMonthYear = new DATE("LongDayMonthYear", 8);
        public static final DATE ShortMonthYear = new DATE("ShortMonthYear", 9);
        public static final DATE LongMonthYear = new DATE("LongMonthYear", 10);
        public static final DATE LongMonth = new DATE("LongMonth", 11);
        public static final DATE LongYear = new DATE("LongYear", 12);
        public static final DATE ShortWeekdayDay = new DATE("ShortWeekdayDay", 13);
        public static final DATE WeekdayDayMonth = new DATE("WeekdayDayMonth", 14);
        public static final DATE WeekdayDayMonthYear = new DATE("WeekdayDayMonthYear", 15);
        public static final DATE PrettyCurrentYear = new DATE("PrettyCurrentYear", 16);
        public static final DATE PrettyPastYears = new DATE("PrettyPastYears", 17);
        public static final DATE ShortMonthly = new DATE("ShortMonthly", 18);
        public static final DATE ShortYearly = new DATE("ShortYearly", 19);
        public static final DATE DateTime = new DATE(ExifInterface.TAG_DATETIME, 20);
        public static final DATE DateTimeMonthShort12Hours = new DATE("DateTimeMonthShort12Hours", 21);
        public static final DATE DateTimeMonthShort24Hours = new DATE("DateTimeMonthShort24Hours", 22);
        public static final DATE DateTimeShortMonth = new DATE("DateTimeShortMonth", 23);
        public static final DATE DateTimeShortMonthNoSeconds = new DATE("DateTimeShortMonthNoSeconds", 24);

        /* compiled from: Formatters.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DATE.values().length];
                try {
                    iArr[DATE.PrettyCurrentYear.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DATE.PrettyPastYears.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ DATE[] $values() {
            return new DATE[]{Short, Medium, Long, Full, Simple, ShortDayMonth, ShortMonthDay, ShortMonth, LongDayMonthYear, ShortMonthYear, LongMonthYear, LongMonth, LongYear, ShortWeekdayDay, WeekdayDayMonth, WeekdayDayMonthYear, PrettyCurrentYear, PrettyPastYears, ShortMonthly, ShortYearly, DateTime, DateTimeMonthShort12Hours, DateTimeMonthShort24Hours, DateTimeShortMonth, DateTimeShortMonthNoSeconds};
        }

        public static EnumEntries<DATE> getEntries() {
            return $ENTRIES;
        }

        public static DATE valueOf(String str) {
            return (DATE) Enum.valueOf(DATE.class, str);
        }

        public static DATE[] values() {
            return (DATE[]) $VALUES.clone();
        }

        private DATE(String str, int i) {
            super(str, i);
        }

        static {
            DATE[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        public final void setFormat$i18n_playStoreRelease(DateFormat format) {
            Intrinsics.checkNotNullParameter(format, "format");
            this.formatter = format;
        }

        private final String formatNth(Date r2, DateFormat dateFormat) {
            int dayOfMonth = r2.toInstant().atZone(ZoneId.systemDefault()).toLocalDate().getDayOfMonth();
            if (Intrinsics.areEqual(dateFormat.getTimeZone(), TimeZone.getTimeZone("Europe/London"))) {
                int i = dayOfMonth % 10;
                if (i == 1 && dayOfMonth != 11) {
                    return dayOfMonth + "st";
                }
                if (i == 2 && dayOfMonth != 12) {
                    return dayOfMonth + "nd";
                }
                if (i == 3 && dayOfMonth != 13) {
                    return dayOfMonth + "rd";
                }
                return dayOfMonth + "th";
            }
            return String.valueOf(dayOfMonth);
        }

        public final String format(Date r4) {
            String str;
            Intrinsics.checkNotNullParameter(r4, "date");
            DateFormat dateFormat = (DateFormat) Formatters.INSTANCE.checkFormatter(this.formatter);
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1 || i == 2) {
                str = formatNth(r4, dateFormat) + StringUtils.SPACE + dateFormat.format(r4);
            } else {
                str = dateFormat.format(r4);
            }
            Intrinsics.checkNotNullExpressionValue(str, "let(...)");
            return str;
        }

        public final String format(Object obj) {
            Intrinsics.checkNotNullParameter(obj, "obj");
            String format = ((DateFormat) Formatters.INSTANCE.checkFormatter(this.formatter)).format(obj);
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }
    }

    /* compiled from: Formatters.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000eJ\u000e\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/i18n/Formatters$TIME;", "", "<init>", "(Ljava/lang/String;I)V", "Short", "Short12Hours", "Medium", "Long", "Full", "formatter", "Ljava/text/DateFormat;", "setFormat", "", "format", "setFormat$i18n_playStoreRelease", "", StringLookupFactory.KEY_DATE, "Ljava/util/Date;", "formatWithLocalTime", RemoteConfigConstants.RequestFieldKey.TIME_ZONE, "Ljava/util/TimeZone;", "obj", "", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class TIME extends Enum<TIME> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TIME[] $VALUES;
        private DateFormat formatter;
        public static final TIME Short = new TIME("Short", 0);
        public static final TIME Short12Hours = new TIME("Short12Hours", 1);
        public static final TIME Medium = new TIME("Medium", 2);
        public static final TIME Long = new TIME("Long", 3);
        public static final TIME Full = new TIME("Full", 4);

        private static final /* synthetic */ TIME[] $values() {
            return new TIME[]{Short, Short12Hours, Medium, Long, Full};
        }

        public static EnumEntries<TIME> getEntries() {
            return $ENTRIES;
        }

        public static TIME valueOf(String str) {
            return (TIME) Enum.valueOf(TIME.class, str);
        }

        public static TIME[] values() {
            return (TIME[]) $VALUES.clone();
        }

        private TIME(String str, int i) {
            super(str, i);
        }

        static {
            TIME[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        public final void setFormat$i18n_playStoreRelease(DateFormat format) {
            Intrinsics.checkNotNullParameter(format, "format");
            this.formatter = format;
        }

        public final String format(Date r3) {
            Intrinsics.checkNotNullParameter(r3, "date");
            String format = ((DateFormat) Formatters.INSTANCE.checkFormatter(this.formatter)).format(r3);
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        public static /* synthetic */ String formatWithLocalTime$default(TIME time, Date date, TimeZone timeZone, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatWithLocalTime");
            }
            if ((i & 2) != 0) {
                timeZone = TimeZone.getDefault();
                Intrinsics.checkNotNullExpressionValue(timeZone, "getDefault(...)");
            }
            return time.formatWithLocalTime(date, timeZone);
        }

        public final String formatWithLocalTime(Date r3, TimeZone r4) {
            Intrinsics.checkNotNullParameter(r3, "date");
            Intrinsics.checkNotNullParameter(r4, "timeZone");
            DateFormat dateFormat = (DateFormat) Formatters.INSTANCE.checkFormatter(this.formatter);
            dateFormat.setTimeZone(r4);
            String format = dateFormat.format(r3);
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        public final String format(Object obj) {
            Intrinsics.checkNotNullParameter(obj, "obj");
            String format = ((DateFormat) Formatters.INSTANCE.checkFormatter(this.formatter)).format(obj);
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }
    }

    /* compiled from: Formatters.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u00052\b\u0010\u0006\u001a\u0004\u0018\u0001H\u0005H\u0002¢\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/i18n/Formatters$Companion;", "", "<init>", "()V", "checkFormatter", ExifInterface.GPS_DIRECTION_TRUE, "formatter", "(Ljava/lang/Object;)Ljava/lang/Object;", Session.JsonKeys.INIT, "", "locale", "Ljava/util/Locale;", RemoteConfigConstants.RequestFieldKey.TIME_ZONE, "Ljava/util/TimeZone;", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final <T> T checkFormatter(T formatter) {
            if (formatter != null) {
                return formatter;
            }
            throw new IllegalStateException("Formatters must be initialized calling the static method \"Formatters.init(Locale locale)\" before usage. Check your code!");
        }

        public final void init(Locale locale, TimeZone timeZone) {
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(timeZone, "timeZone");
            NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
            Intrinsics.checkNotNullExpressionValue(currencyInstance, "getCurrencyInstance(...)");
            currencyInstance.setMaximumFractionDigits(0);
            CURRENCY.Simple.setFormat$i18n_playStoreRelease(currencyInstance, locale);
            NumberFormat currencyInstance2 = NumberFormat.getCurrencyInstance(locale);
            Intrinsics.checkNotNullExpressionValue(currencyInstance2, "getCurrencyInstance(...)");
            CURRENCY.WithDecimals.setFormat$i18n_playStoreRelease(currencyInstance2, locale);
            NumberFormat currencyInstance3 = NumberFormat.getCurrencyInstance(locale);
            Intrinsics.checkNotNullExpressionValue(currencyInstance3, "getCurrencyInstance(...)");
            currencyInstance3.setMaximumFractionDigits(0);
            CURRENCY.NoSymbol.setFormat$i18n_playStoreRelease(currencyInstance3, locale);
            NumberFormat currencyInstance4 = NumberFormat.getCurrencyInstance(locale);
            Intrinsics.checkNotNullExpressionValue(currencyInstance4, "getCurrencyInstance(...)");
            CURRENCY.NoSymbolWithDecimals.setFormat$i18n_playStoreRelease(currencyInstance4, locale);
            NumberFormat percentInstance = NumberFormat.getPercentInstance(locale);
            Intrinsics.checkNotNullExpressionValue(percentInstance, "getPercentInstance(...)");
            percentInstance.setMaximumFractionDigits(2);
            PERCENTAGE.Simple.setFormat$i18n_playStoreRelease(percentInstance);
            NumberFormat percentInstance2 = NumberFormat.getPercentInstance(locale);
            Intrinsics.checkNotNullExpressionValue(percentInstance2, "getPercentInstance(...)");
            percentInstance2.setMaximumFractionDigits(0);
            percentInstance2.setRoundingMode(RoundingMode.HALF_EVEN);
            PERCENTAGE.RoundFormatterHalfEven.setFormat$i18n_playStoreRelease(percentInstance2);
            NumberFormat percentInstance3 = NumberFormat.getPercentInstance(locale);
            Intrinsics.checkNotNullExpressionValue(percentInstance3, "getPercentInstance(...)");
            percentInstance3.setMaximumFractionDigits(0);
            percentInstance3.setRoundingMode(RoundingMode.CEILING);
            PERCENTAGE.RoundFormatterCeiling.setFormat$i18n_playStoreRelease(percentInstance3);
            NumberFormat percentInstance4 = NumberFormat.getPercentInstance(locale);
            Intrinsics.checkNotNullExpressionValue(percentInstance4, "getPercentInstance(...)");
            percentInstance4.setMaximumFractionDigits(2);
            percentInstance4.setMinimumFractionDigits(0);
            PERCENTAGE.PerformanceFormatter.setFormat$i18n_playStoreRelease(percentInstance4);
            NumberFormat percentInstance5 = NumberFormat.getPercentInstance(locale);
            Intrinsics.checkNotNullExpressionValue(percentInstance5, "getPercentInstance(...)");
            percentInstance5.setMaximumFractionDigits(2);
            percentInstance5.setMinimumFractionDigits(2);
            PERCENTAGE.PerformanceFormatterTwoDigits.setFormat$i18n_playStoreRelease(percentInstance5);
            DateFormat dateInstance = DateFormat.getDateInstance(3, locale);
            Intrinsics.checkNotNullExpressionValue(dateInstance, "getDateInstance(...)");
            dateInstance.setTimeZone(timeZone);
            DATE.Short.setFormat$i18n_playStoreRelease(dateInstance);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("d MMM yyyy", locale);
            simpleDateFormat.setTimeZone(timeZone);
            DATE.Medium.setFormat$i18n_playStoreRelease(simpleDateFormat);
            DateFormat dateInstance2 = DateFormat.getDateInstance(1, locale);
            Intrinsics.checkNotNullExpressionValue(dateInstance2, "getDateInstance(...)");
            dateInstance2.setTimeZone(timeZone);
            DATE.Long.setFormat$i18n_playStoreRelease(dateInstance2);
            DateFormat dateInstance3 = DateFormat.getDateInstance(0, locale);
            Intrinsics.checkNotNullExpressionValue(dateInstance3, "getDateInstance(...)");
            dateInstance3.setTimeZone(timeZone);
            DATE.Full.setFormat$i18n_playStoreRelease(dateInstance3);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyyMMdd", locale);
            simpleDateFormat2.setTimeZone(timeZone);
            DATE.Simple.setFormat$i18n_playStoreRelease(simpleDateFormat2);
            SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("dd MMM", locale);
            simpleDateFormat3.setTimeZone(timeZone);
            DATE.ShortDayMonth.setFormat$i18n_playStoreRelease(simpleDateFormat3);
            SimpleDateFormat simpleDateFormat4 = new SimpleDateFormat("MMM dd", locale);
            simpleDateFormat4.setTimeZone(timeZone);
            DATE.ShortMonthDay.setFormat$i18n_playStoreRelease(simpleDateFormat4);
            SimpleDateFormat simpleDateFormat5 = new SimpleDateFormat("MMM", locale);
            simpleDateFormat5.setTimeZone(timeZone);
            DATE.ShortMonth.setFormat$i18n_playStoreRelease(simpleDateFormat5);
            SimpleDateFormat simpleDateFormat6 = new SimpleDateFormat(TOValueViewModel.DATE_FORMAT, locale);
            simpleDateFormat6.setTimeZone(timeZone);
            DATE.LongDayMonthYear.setFormat$i18n_playStoreRelease(simpleDateFormat6);
            SimpleDateFormat simpleDateFormat7 = new SimpleDateFormat("MMM yyy", locale);
            simpleDateFormat7.setTimeZone(timeZone);
            DATE.ShortMonthYear.setFormat$i18n_playStoreRelease(simpleDateFormat7);
            SimpleDateFormat simpleDateFormat8 = new SimpleDateFormat("MMMM yyy", locale);
            simpleDateFormat8.setTimeZone(timeZone);
            DATE.LongMonthYear.setFormat$i18n_playStoreRelease(simpleDateFormat8);
            SimpleDateFormat simpleDateFormat9 = new SimpleDateFormat("MMMM", locale);
            simpleDateFormat9.setTimeZone(timeZone);
            DATE.LongMonth.setFormat$i18n_playStoreRelease(simpleDateFormat9);
            SimpleDateFormat simpleDateFormat10 = new SimpleDateFormat("yyyy", locale);
            simpleDateFormat10.setTimeZone(timeZone);
            DATE.LongYear.setFormat$i18n_playStoreRelease(simpleDateFormat10);
            SimpleDateFormat simpleDateFormat11 = new SimpleDateFormat("EEE dd", locale);
            simpleDateFormat11.setTimeZone(timeZone);
            DATE.ShortWeekdayDay.setFormat$i18n_playStoreRelease(simpleDateFormat11);
            SimpleDateFormat simpleDateFormat12 = new SimpleDateFormat("EEEE dd MMMM", locale);
            simpleDateFormat12.setTimeZone(timeZone);
            DATE.WeekdayDayMonth.setFormat$i18n_playStoreRelease(simpleDateFormat12);
            SimpleDateFormat simpleDateFormat13 = new SimpleDateFormat("EEEE dd MMMM yyyy", locale);
            simpleDateFormat13.setTimeZone(timeZone);
            DATE.WeekdayDayMonthYear.setFormat$i18n_playStoreRelease(simpleDateFormat13);
            SimpleDateFormat simpleDateFormat14 = new SimpleDateFormat("MMMM", locale);
            simpleDateFormat14.setTimeZone(timeZone);
            DATE.PrettyCurrentYear.setFormat$i18n_playStoreRelease(simpleDateFormat14);
            SimpleDateFormat simpleDateFormat15 = new SimpleDateFormat("MMMM yyyy", locale);
            simpleDateFormat15.setTimeZone(timeZone);
            DATE.PrettyPastYears.setFormat$i18n_playStoreRelease(simpleDateFormat15);
            SimpleDateFormat simpleDateFormat16 = new SimpleDateFormat("dd/MM", locale);
            simpleDateFormat16.setTimeZone(timeZone);
            DATE.ShortMonthly.setFormat$i18n_playStoreRelease(simpleDateFormat16);
            SimpleDateFormat simpleDateFormat17 = new SimpleDateFormat("MM/yyyy", locale);
            simpleDateFormat17.setTimeZone(timeZone);
            DATE.ShortYearly.setFormat$i18n_playStoreRelease(simpleDateFormat17);
            SimpleDateFormat simpleDateFormat18 = new SimpleDateFormat("dd/MM/yyyy HH:mm", locale);
            simpleDateFormat18.setTimeZone(timeZone);
            DATE.DateTime.setFormat$i18n_playStoreRelease(simpleDateFormat18);
            SimpleDateFormat simpleDateFormat19 = new SimpleDateFormat("dd MMM, hh:mm:ss a", locale);
            simpleDateFormat19.setTimeZone(timeZone);
            DATE.DateTimeShortMonth.setFormat$i18n_playStoreRelease(simpleDateFormat19);
            SimpleDateFormat simpleDateFormat20 = new SimpleDateFormat("dd MMM, hh:mm a", locale);
            simpleDateFormat20.setTimeZone(timeZone);
            DATE.DateTimeShortMonthNoSeconds.setFormat$i18n_playStoreRelease(simpleDateFormat20);
            SimpleDateFormat simpleDateFormat21 = new SimpleDateFormat("MMM dd, hh:mm a", locale);
            simpleDateFormat21.setTimeZone(timeZone);
            DATE.DateTimeMonthShort12Hours.setFormat$i18n_playStoreRelease(simpleDateFormat21);
            SimpleDateFormat simpleDateFormat22 = new SimpleDateFormat("MMM dd, HH:mm", locale);
            simpleDateFormat22.setTimeZone(timeZone);
            DATE.DateTimeMonthShort24Hours.setFormat$i18n_playStoreRelease(simpleDateFormat22);
            DateFormat timeInstance = DateFormat.getTimeInstance(3, locale);
            Intrinsics.checkNotNullExpressionValue(timeInstance, "getTimeInstance(...)");
            timeInstance.setTimeZone(timeZone);
            TIME.Short.setFormat$i18n_playStoreRelease(timeInstance);
            SimpleDateFormat simpleDateFormat23 = new SimpleDateFormat("hh:mm a", locale);
            simpleDateFormat23.setTimeZone(timeZone);
            TIME.Short12Hours.setFormat$i18n_playStoreRelease(simpleDateFormat23);
            DateFormat timeInstance2 = DateFormat.getTimeInstance(2, locale);
            Intrinsics.checkNotNullExpressionValue(timeInstance2, "getTimeInstance(...)");
            timeInstance2.setTimeZone(timeZone);
            TIME.Medium.setFormat$i18n_playStoreRelease(timeInstance2);
            DateFormat timeInstance3 = DateFormat.getTimeInstance(1, locale);
            Intrinsics.checkNotNullExpressionValue(timeInstance3, "getTimeInstance(...)");
            timeInstance3.setTimeZone(timeZone);
            TIME.Long.setFormat$i18n_playStoreRelease(timeInstance3);
            DateFormat timeInstance4 = DateFormat.getTimeInstance(0, locale);
            Intrinsics.checkNotNullExpressionValue(timeInstance4, "getTimeInstance(...)");
            timeInstance4.setTimeZone(timeZone);
            TIME.Full.setFormat$i18n_playStoreRelease(timeInstance4);
        }
    }
}
