package com.moneyfarm.i18n;

import android.icu.number.CompactNotation;
import android.icu.number.FormattedNumber;
import android.icu.number.FractionPrecision;
import android.icu.number.LocalizedNumberFormatter;
import android.icu.number.Notation;
import android.icu.number.NumberFormatter;
import android.icu.number.NumberFormatterSettings;
import android.icu.number.Precision;
import android.icu.text.CompactDecimalFormat;
import android.icu.util.Currency;
import android.icu.util.CurrencyAmount;
import android.os.Build;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.i18n.Formatters;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.utils.MfTimeUtil;
import com.moneyfarm.utils.OrdinalUtils;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import defpackage.MfExtensionsKt$$ExternalSyntheticApiModelOutline0;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.apache.commons.lang3.CharSetUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.TimeZones;
import org.apache.commons.text.WordUtils;
import org.apache.commons.text.lookup.StringLookupFactory;
import org.slf4j.Marker;

/* compiled from: MfStringUtils.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u0011\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u0012\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u0013\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u0014\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u0015\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0017\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u0018\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0012\u0010\u0019\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u001d\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u000e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0005J$\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020\u0005H\u0007J\u0017\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020\u0010H\u0000¢\u0006\u0002\b(J$\u0010)\u001a\u0004\u0018\u00010\u00102\b\u0010*\u001a\u0004\u0018\u00010\u00102\b\u0010+\u001a\u0004\u0018\u00010\u00102\u0006\u0010,\u001a\u00020\"J\u001a\u0010)\u001a\u0004\u0018\u00010\u00102\b\u0010+\u001a\u0004\u0018\u00010\u00102\u0006\u0010,\u001a\u00020\"J\u001a\u0010-\u001a\u0004\u0018\u00010\u00102\b\u0010*\u001a\u0004\u0018\u00010\u00102\u0006\u0010,\u001a\u00020\"J:\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u00020\u000e2\b\b\u0002\u00102\u001a\u00020\u000e2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u00103\u001a\u00020\u000eH\u0007J(\u0010.\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u0001042\b\b\u0002\u00101\u001a\u00020\u000e2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0010H\u0007J8\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u0002002\u0006\u00105\u001a\u00020\u00052\b\b\u0002\u00102\u001a\u00020\u000e2\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0010J*\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0010JQ\u0010.\u001a\n 8*\u0004\u0018\u00010\u00100\u00102\u0006\u0010/\u001a\u00020\"2\u0006\u00109\u001a\u00020\u00052\b\b\u0002\u0010:\u001a\u00020\u00052\b\b\u0002\u00102\u001a\u00020\u000e2\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b;J5\u0010<\u001a\u00020\u00102\u0006\u0010/\u001a\u0002002\b\b\u0002\u00102\u001a\u00020\u000e2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010>J\u0010\u0010?\u001a\u0004\u0018\u00010\u00102\u0006\u0010@\u001a\u00020&J\u0012\u0010?\u001a\u0004\u0018\u00010\u00102\b\u0010'\u001a\u0004\u0018\u00010\u0010J\u001a\u0010A\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\"2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0010J\u001a\u0010B\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\"2\b\u0010C\u001a\u0004\u0018\u00010&H\u0007J\u001a\u0010D\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\"2\b\u0010C\u001a\u0004\u0018\u00010&H\u0007J\u000e\u0010E\u001a\u00020\u00102\u0006\u0010F\u001a\u000204J\u001e\u0010G\u001a\u00020\u00102\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u000eJ'\u0010H\u001a\u00020\u0010\"\b\b\u0000\u0010I*\u00020\"2\u0006\u0010J\u001a\u0002HI2\b\b\u0002\u0010K\u001a\u00020\u000e¢\u0006\u0002\u0010LJ\u000e\u0010M\u001a\u00020\u00102\u0006\u0010J\u001a\u000200J\u000e\u0010N\u001a\u00020\u00102\u0006\u0010J\u001a\u000200J\u000e\u0010O\u001a\u00020\u00102\u0006\u0010P\u001a\u000200J\u0012\u0010Q\u001a\u0004\u0018\u00010R2\b\u0010S\u001a\u0004\u0018\u00010\u0010J\u0012\u0010T\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010Q\u001a\u0004\u0018\u00010\u00102\b\u0010U\u001a\u0004\u0018\u00010VJ\u0012\u0010W\u001a\u0004\u0018\u00010R2\b\u0010S\u001a\u0004\u0018\u00010\u0010J\u0012\u0010X\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010X\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010\u0010J\u0012\u0010Y\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010Y\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010\u0010J\u0012\u0010Z\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010Z\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010\u0010J\u0012\u0010[\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010[\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010\u0010J\u0012\u0010\\\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010]\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u001c\u0010^\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010R2\b\b\u0002\u0010_\u001a\u00020\u000eJ\u0012\u0010`\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010a\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010b\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010`\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010\u0010J\u0012\u0010c\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010c\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010\u0010J\u0012\u0010d\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010d\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010\u0010J\u0012\u0010e\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010e\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010\u0010J\u001c\u0010Z\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010R2\u0006\u0010f\u001a\u00020\u000eH\u0002J\u001c\u0010Z\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010\u00102\u0006\u0010f\u001a\u00020\u000eH\u0002J\u0012\u0010g\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010h\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010i\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010j\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010j\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010\u0010J\u0012\u0010k\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010k\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010\u0010J\u001c\u0010l\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010R2\b\b\u0002\u0010_\u001a\u00020\u000eJ\u0012\u0010m\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010n\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010o\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010p\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010q\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u001c\u0010r\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010R2\b\u0010s\u001a\u0004\u0018\u00010\u0010J\u001c\u0010l\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010_\u001a\u00020\u000eJ\u0010\u0010t\u001a\u00020\u00102\b\u0010S\u001a\u0004\u0018\u00010\u0010J\u0010\u0010t\u001a\u00020\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0010\u0010u\u001a\u00020\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0010\u0010v\u001a\u00020\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010w\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ$\u0010x\u001a\u00020\u00102\b\u0010S\u001a\u0004\u0018\u00010R2\b\u0010y\u001a\u0004\u0018\u00010R2\b\u0010z\u001a\u0004\u0018\u00010RJ$\u0010x\u001a\u00020\u00102\b\u0010S\u001a\u0004\u0018\u00010\u00102\b\u0010y\u001a\u0004\u0018\u00010\u00102\b\u0010z\u001a\u0004\u0018\u00010\u0010J\u0010\u0010{\u001a\u00020\u00102\b\u0010|\u001a\u0004\u0018\u00010\u0010J\u0010\u0010{\u001a\u00020\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0010\u0010}\u001a\u00020\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010~\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u0012\u0010\u007f\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010RJ\u000b\u0010\u0080\u0001\u001a\u00020\u0010*\u00020\u0010J\u001d\u0010\u0081\u0001\u001a\u00020\u0010*\u0002002\b\u0010\u0082\u0001\u001a\u00030\u0083\u00012\u0006\u00103\u001a\u00020\u000eJ\u000f\u0010\u0084\u0001\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0085\u0001"}, d2 = {"Lcom/moneyfarm/i18n/MfStringUtils;", "", "<init>", "()V", "CURRENCY_DEFAULT_DECIMALS", "", "EMAIL_VALIDATOR", "Ljava/util/regex/Pattern;", "DATE_FORMAT_SERVER", "Ljava/text/SimpleDateFormat;", "DATE_FORMAT_BLOG_TIMESTAMP", "THREE_MONTHS_IN_MILLIS", "", "containsSymbols", "", "text", "", "containsDigits", "containsLetters", "containsLettersLowercase", "containsLettersUppercase", "isValidEmail", "", "isValidPhoneNumber", "isValidGBPostcode", "isValidGBPostcodeEnd", "cleanPostcode", "postcode", "getCleanPostcode", "isValidITIBAN", "formatNth", "number", "formatNumber", "value", "", "minDecimals", "maxDecimals", "getCurrency", "Landroid/icu/util/Currency;", "currencyCode", "getCurrency$i18n_playStoreRelease", "formatFxRate", "baseCurrency", "targetCurrency", "rate", "formatFxRateBase", "formatAmount", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "withDecimals", "showSymbol", "shortenThousands", "Ljava/math/BigDecimal;", "decimalDigits", "roundingMode", "Ljava/math/RoundingMode;", "kotlin.jvm.PlatformType", "decimalDigitsMin", "decimalDigitsMax", "formatAmount$i18n_playStoreRelease", "formatAmountBig", "withFractionDigits", "(DZLjava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "getCurrencySymbol", "currency", "formatAmountShort", "formatAmountShortApi30Impl", "overrideCurrency", "formatAmountShortApi24Impl", "formatBigDecimalToString", "bigDecimal", "formatAmountWithArrow", "formatPercentage", ExifInterface.GPS_DIRECTION_TRUE, "percentage", "forceTwoDigit", "(Ljava/lang/Number;Z)Ljava/lang/String;", "formatRoundPercentageHalfEven", "formatRoundPercentageCeiling", "formatPerformance", "performance", "parseServerDate", "Ljava/util/Date;", StringLookupFactory.KEY_DATE, "formatServerDate", "calendar", "Ljava/util/Calendar;", "getDateWithBlogTimeStamp", "formatDateShort", "formatDateMedium", "formatDateLong", "formatDateFull", "formatDateWeekDayDayMonth", "formatDateShortWeekdayDay", "formatDateWeekDayDayMonthYear", "capitalize", "formatTimeShort", "formatTimeLocalShort", "formatTimeShort12Hours", "formatTimeMedium", "formatTimeLong", "formatTimeFull", "forceNth", "formatDateShortDayMonth", "formatDateShortMonthDay", "formatDateShortMonth", "formatDateLongDayMonthYear", "formatDateShortMonthYear", "formatDateLongMonthYear", "formatDateLongMonth", "formatDateLongYear", "formatDateTimeMonthShort12Hours", "formatDateTimeMonthShort24Hours", "formatDateTimeShortMonthNoSeconds", "formatDateWithFormatter", "formatter", "formatPrettyDate", "formatShortMonthlyDate", "formatShortYearlyDate", "formatDateTime", "getChartDate", "firstRangeDate", "lastRangeDate", "getPerformanceChartDate", "stringDate", "getPerformanceChartDateIntraday", "formatPerformanceChartTimeShortHours", "formatPerformanceChartTimeMonthShortHours", "formatDateAUppercase", "formatValue", "nfFormatters", "Ljava/text/NumberFormat;", "formatOrdinals", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfStringUtils {
    public static final int CURRENCY_DEFAULT_DECIMALS = 2;
    private static final SimpleDateFormat DATE_FORMAT_BLOG_TIMESTAMP;
    private static final SimpleDateFormat DATE_FORMAT_SERVER;
    private static final Pattern EMAIL_VALIDATOR;
    public static final MfStringUtils INSTANCE = new MfStringUtils();
    private static final long THREE_MONTHS_IN_MILLIS = 7776000000L;

    /* compiled from: MfStringUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
        }
    }

    public final String formatAmount(double d) {
        return formatAmount$default(this, d, false, false, (String) null, false, 30, (Object) null);
    }

    public final String formatAmount(double d, boolean z) {
        return formatAmount$default(this, d, z, false, (String) null, false, 28, (Object) null);
    }

    public final String formatAmount(double d, boolean z, boolean z2) {
        return formatAmount$default(this, d, z, z2, (String) null, false, 24, (Object) null);
    }

    public final String formatAmount(double d, boolean z, boolean z2, String str) {
        return formatAmount$default(this, d, z, z2, str, false, 16, (Object) null);
    }

    public final String formatAmount(BigDecimal bigDecimal) {
        return formatAmount$default(this, bigDecimal, false, null, 6, null);
    }

    public final String formatAmount(BigDecimal bigDecimal, boolean z) {
        return formatAmount$default(this, bigDecimal, z, null, 4, null);
    }

    public final String formatNumber(Number value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return formatNumber$default(this, value, 0, 0, 6, null);
    }

    public final String formatNumber(Number value, int i) {
        Intrinsics.checkNotNullParameter(value, "value");
        return formatNumber$default(this, value, i, 0, 4, null);
    }

    private MfStringUtils() {
    }

    static {
        Pattern compile = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");
        Intrinsics.checkNotNullExpressionValue(compile, "compile(...)");
        EMAIL_VALIDATOR = compile;
        DATE_FORMAT_SERVER = new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.US);
        DATE_FORMAT_BLOG_TIMESTAMP = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss Z", Locale.US);
    }

    public final boolean containsSymbols(String text) {
        if (text == null) {
            return false;
        }
        return new Regex("[ !\"#$%&'()*+,-./:;<=>?@\\[\\\\\\]^_`{|}~]").containsMatchIn(text);
    }

    public final boolean containsDigits(String text) {
        if (text == null) {
            return false;
        }
        return new Regex("[0-9]").containsMatchIn(text);
    }

    public final boolean containsLetters(String text) {
        if (text == null) {
            return false;
        }
        return new Regex(".*[a-zA-Z].*").matches(text);
    }

    public final boolean containsLettersLowercase(String text) {
        if (text == null) {
            return false;
        }
        return new Regex("[a-z]").containsMatchIn(text);
    }

    public final boolean containsLettersUppercase(String text) {
        if (text == null) {
            return false;
        }
        return new Regex("[A-Z]").containsMatchIn(text);
    }

    public final boolean isValidEmail(CharSequence text) {
        return text != null && EMAIL_VALIDATOR.matcher(text).matches();
    }

    public final boolean isValidPhoneNumber(String text) {
        if (text == null) {
            return false;
        }
        return new Regex("^[0-9]{7,}$").matches(text);
    }

    public final boolean isValidGBPostcode(String text) {
        if (text == null) {
            return false;
        }
        return new Regex("^(AI-2640|(ASCN|STHL|TDCU|BBND|BIQQ|FIQQ|PCRN|SIQQ|TKCA) 1ZZ|GIR 0AA|(?:[A-Z](?:\\d{1,2}|[A-Z]\\d{1,2}|\\d[A-Z]|[A-Z]\\d[A-Z])) \\d[A-Z]{2})$").matches(text);
    }

    private final boolean isValidGBPostcodeEnd(String text) {
        if (text == null) {
            return false;
        }
        return new Regex("\\d[A-Z]{2}").matches(text);
    }

    private final String cleanPostcode(String postcode) {
        return CharSetUtils.keep(postcode, "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ");
    }

    public final String getCleanPostcode(String postcode) {
        String str;
        if (postcode != null) {
            str = postcode.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(str, "toUpperCase(...)");
        } else {
            str = null;
        }
        String cleanPostcode = cleanPostcode(str);
        if (cleanPostcode == null) {
            return null;
        }
        if (Intrinsics.areEqual(cleanPostcode, "AI2640")) {
            return "AI-2640";
        }
        if (Intrinsics.areEqual(cleanPostcode, "AI-2640") || cleanPostcode.length() <= 3) {
            return cleanPostcode;
        }
        String substring = cleanPostcode.substring(0, cleanPostcode.length() - 3);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        String substring2 = cleanPostcode.substring(cleanPostcode.length() - 3, cleanPostcode.length());
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        if (!isValidGBPostcodeEnd(substring2)) {
            return cleanPostcode;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%s %s", Arrays.copyOf(new Object[]{substring, substring2}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final boolean isValidITIBAN(String text) {
        if (text != null && text.length() != 0) {
            if (new Regex("^IT[0-9]{2}[A-Z][0-9]{10}[a-zA-Z0-9]{12}$").matches(text) && text.length() == 27) {
                String substring = text.substring(4, 27);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                String substring2 = text.substring(0, 4);
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                String isValidITIBAN$asIntString = isValidITIBAN$asIntString(substring + substring2);
                String substring3 = isValidITIBAN$asIntString.substring(0, 2);
                Intrinsics.checkNotNullExpressionValue(substring3, "substring(...)");
                String substring4 = isValidITIBAN$asIntString.substring(2);
                Intrinsics.checkNotNullExpressionValue(substring4, "substring(...)");
                List<String> isValidITIBAN$splitString = isValidITIBAN$splitString(substring4, 7);
                Integer valueOf = Integer.valueOf(substring3);
                Iterator<String> it = isValidITIBAN$splitString.iterator();
                while (it.hasNext()) {
                    valueOf = Integer.valueOf(Integer.valueOf(valueOf + it.next()).intValue() % 97);
                }
                if (valueOf != null && valueOf.intValue() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    private static final String isValidITIBAN$asIntString(String str) {
        if (str.length() == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        char[] charArray = upperCase.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        for (char c : charArray) {
            if (Character.isDigit(c)) {
                sb.append(c);
            } else {
                sb.append(c - '7');
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    private static final List<String> isValidITIBAN$splitString(String str, int i) {
        if (str.length() == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        if (i <= 0) {
            arrayList.add(str);
            return arrayList;
        }
        StringBuilder sb = new StringBuilder();
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        char[] charArray = upperCase.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        for (char c : charArray) {
            sb.append(c);
            if (sb.length() == i) {
                String sb2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                arrayList.add(sb2);
                sb = new StringBuilder();
            }
        }
        if (sb.length() > 0) {
            String sb3 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
            arrayList.add(sb3);
        }
        return arrayList;
    }

    public final String formatNth(int number) {
        if (WhenMappings.$EnumSwitchMapping$0[I18n.INSTANCE.getPlatformData().getPlatform().ordinal()] == 1) {
            int i = number % 10;
            if (i == 1 && number != 11) {
                return number + "st";
            }
            if (i == 2 && number != 12) {
                return number + "nd";
            }
            if (i == 3 && number != 13) {
                return number + "rd";
            }
            return number + "th";
        }
        return number + "°";
    }

    public static /* synthetic */ String formatNumber$default(MfStringUtils mfStringUtils, Number number, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 100;
        }
        return mfStringUtils.formatNumber(number, i, i2);
    }

    public final String formatNumber(Number value, int minDecimals, int maxDecimals) {
        Intrinsics.checkNotNullParameter(value, "value");
        NumberFormat numberInstance = NumberFormat.getNumberInstance(I18n.INSTANCE.getPlatformData().getLocale());
        numberInstance.setMinimumFractionDigits(minDecimals);
        numberInstance.setMaximumFractionDigits(maxDecimals);
        String format = numberInstance.format(value);
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final Currency getCurrency$i18n_playStoreRelease(String currencyCode) {
        Object m22924constructorimpl;
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        try {
            Result.Companion companion = Result.INSTANCE;
            MfStringUtils mfStringUtils = this;
            m22924constructorimpl = Result.m22924constructorimpl(Currency.getInstance(currencyCode));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m22930isFailureimpl(m22924constructorimpl)) {
            m22924constructorimpl = null;
        }
        return (Currency) m22924constructorimpl;
    }

    public final String formatFxRate(String baseCurrency, String targetCurrency, Number rate) {
        Intrinsics.checkNotNullParameter(rate, "rate");
        if (Intrinsics.areEqual(baseCurrency, targetCurrency)) {
            return null;
        }
        return formatAmount((Number) 1, 0, 0, baseCurrency) + " = " + formatAmount(rate, 2, 5, targetCurrency);
    }

    public final String formatFxRate(String targetCurrency, Number rate) {
        Intrinsics.checkNotNullParameter(rate, "rate");
        return formatFxRate(Currency.getInstance(I18n.INSTANCE.getPlatformData().getLocale()).getCurrencyCode(), targetCurrency, rate);
    }

    public final String formatFxRateBase(String baseCurrency, Number rate) {
        Intrinsics.checkNotNullParameter(rate, "rate");
        return formatFxRate(baseCurrency, Currency.getInstance(I18n.INSTANCE.getPlatformData().getLocale()).getCurrencyCode(), rate);
    }

    public static /* synthetic */ String formatAmount$default(MfStringUtils mfStringUtils, double d, boolean z, boolean z2, String str, boolean z3, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            z3 = false;
        }
        return mfStringUtils.formatAmount(d, z, z2, str, z3);
    }

    public final String formatAmount(double r10, boolean withDecimals, boolean showSymbol, String currencyCode, boolean shortenThousands) {
        Formatters.CURRENCY currency;
        if (showSymbol && withDecimals) {
            currency = Formatters.CURRENCY.WithDecimals;
        } else if (showSymbol) {
            currency = Formatters.CURRENCY.Simple;
        } else if (withDecimals) {
            currency = Formatters.CURRENCY.NoSymbolWithDecimals;
        } else {
            currency = Formatters.CURRENCY.NoSymbol;
        }
        return Formatters.CURRENCY.format$default(currency, I18n.INSTANCE.getPlatformData().getPlatform(), r10, shortenThousands, null, currencyCode != null ? INSTANCE.getCurrency$i18n_playStoreRelease(currencyCode) : null, 8, null);
    }

    public static /* synthetic */ String formatAmount$default(MfStringUtils mfStringUtils, BigDecimal bigDecimal, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return mfStringUtils.formatAmount(bigDecimal, z, str);
    }

    public final String formatAmount(BigDecimal r12, boolean withDecimals, String currencyCode) {
        return formatAmount$default(this, r12 != null ? r12.doubleValue() : 0.0d, withDecimals, true, currencyCode, false, 16, (Object) null);
    }

    public static /* synthetic */ String formatAmount$default(MfStringUtils mfStringUtils, double d, int i, boolean z, RoundingMode roundingMode, String str, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            roundingMode = RoundingMode.HALF_EVEN;
        }
        RoundingMode roundingMode2 = roundingMode;
        if ((i2 & 16) != 0) {
            str = null;
        }
        return mfStringUtils.formatAmount(d, i, z2, roundingMode2, str);
    }

    public final String formatAmount(double r8, int decimalDigits, boolean showSymbol, RoundingMode roundingMode, String currencyCode) {
        String formatAmount$i18n_playStoreRelease = formatAmount$i18n_playStoreRelease(Double.valueOf(r8), decimalDigits, decimalDigits, showSymbol, roundingMode, currencyCode);
        Intrinsics.checkNotNullExpressionValue(formatAmount$i18n_playStoreRelease, "formatAmount(...)");
        return formatAmount$i18n_playStoreRelease;
    }

    public static /* synthetic */ String formatAmount$default(MfStringUtils mfStringUtils, Number number, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            str = null;
        }
        return mfStringUtils.formatAmount(number, i, i2, str);
    }

    public final String formatAmount(Number r9, int minDecimals, int maxDecimals, String currencyCode) {
        Intrinsics.checkNotNullParameter(r9, "amount");
        String formatAmount$i18n_playStoreRelease = formatAmount$i18n_playStoreRelease(r9, minDecimals, maxDecimals, true, null, currencyCode);
        Intrinsics.checkNotNullExpressionValue(formatAmount$i18n_playStoreRelease, "formatAmount(...)");
        return formatAmount$i18n_playStoreRelease;
    }

    public static /* synthetic */ String formatAmount$i18n_playStoreRelease$default(MfStringUtils mfStringUtils, Number number, int i, int i2, boolean z, RoundingMode roundingMode, String str, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = i;
        }
        if ((i3 & 8) != 0) {
            z = true;
        }
        if ((i3 & 16) != 0) {
            roundingMode = RoundingMode.HALF_EVEN;
        }
        if ((i3 & 32) != 0) {
            str = null;
        }
        return mfStringUtils.formatAmount$i18n_playStoreRelease(number, i, i2, z, roundingMode, str);
    }

    public final String formatAmount$i18n_playStoreRelease(Number r2, int decimalDigitsMin, int decimalDigitsMax, boolean showSymbol, RoundingMode roundingMode, String currencyCode) {
        String symbol;
        String obj;
        Intrinsics.checkNotNullParameter(r2, "amount");
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(I18n.INSTANCE.getPlatformData().getLocale());
        currencyInstance.setMinimumFractionDigits(decimalDigitsMin);
        currencyInstance.setMaximumFractionDigits(decimalDigitsMax);
        if (roundingMode != null) {
            currencyInstance.setRoundingMode(roundingMode);
        }
        String format = currencyInstance.format(r2);
        java.util.Currency currency = currencyInstance.getCurrency();
        if (currency != null && (symbol = currency.getSymbol()) != null) {
            String currencySymbol = INSTANCE.getCurrencySymbol(currencyCode);
            String str = currencySymbol == null ? symbol : currencySymbol;
            if (showSymbol) {
                int i = WhenMappings.$EnumSwitchMapping$0[I18n.INSTANCE.getPlatformData().getPlatform().ordinal()];
                if (i == 1) {
                    Intrinsics.checkNotNull(format);
                    obj = StringsKt.trim((CharSequence) (str + StringsKt.replace$default(format, symbol, "", false, 4, (Object) null))).toString();
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Intrinsics.checkNotNull(format);
                    obj = StringsKt.trim((CharSequence) StringsKt.replace$default(format, symbol, "", false, 4, (Object) null)).toString() + StringUtils.SPACE + str;
                }
            } else {
                Intrinsics.checkNotNull(format);
                obj = StringsKt.trim((CharSequence) StringsKt.replace$default(format, symbol, "", false, 4, (Object) null)).toString();
            }
            if (obj != null) {
                return obj;
            }
        }
        return format;
    }

    public static /* synthetic */ String formatAmountBig$default(MfStringUtils mfStringUtils, double d, boolean z, Integer num, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return mfStringUtils.formatAmountBig(d, z, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str);
    }

    public final String formatAmountBig(double r8, boolean showSymbol, Integer withFractionDigits, String currencyCode) {
        Formatters.CURRENCY currency;
        if (showSymbol) {
            currency = Formatters.CURRENCY.Simple;
        } else {
            currency = Formatters.CURRENCY.NoSymbol;
        }
        return currency.format(I18n.INSTANCE.getPlatformData().getPlatform(), r8, true, withFractionDigits, currencyCode != null ? INSTANCE.getCurrency$i18n_playStoreRelease(currencyCode) : null);
    }

    public final String getCurrencySymbol(Currency currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return getCurrencySymbol(currency.getCurrencyCode());
    }

    public final String getCurrencySymbol(String currencyCode) {
        Currency currency$i18n_playStoreRelease;
        Currency currency$i18n_playStoreRelease2;
        if (Build.VERSION.SDK_INT >= 30) {
            if (currencyCode == null || (currency$i18n_playStoreRelease2 = INSTANCE.getCurrency$i18n_playStoreRelease(currencyCode)) == null) {
                return null;
            }
            return currency$i18n_playStoreRelease2.getName(Locale.getDefault(), 3, (boolean[]) null);
        }
        if (currencyCode == null || (currency$i18n_playStoreRelease = INSTANCE.getCurrency$i18n_playStoreRelease(currencyCode)) == null) {
            return null;
        }
        return currency$i18n_playStoreRelease.getSymbol();
    }

    public static /* synthetic */ String formatAmountShort$default(MfStringUtils mfStringUtils, Number number, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return mfStringUtils.formatAmountShort(number, str);
    }

    public final String formatAmountShort(Number r3, String currencyCode) {
        Intrinsics.checkNotNullParameter(r3, "amount");
        Currency currency$i18n_playStoreRelease = currencyCode != null ? INSTANCE.getCurrency$i18n_playStoreRelease(currencyCode) : null;
        if (Build.VERSION.SDK_INT >= 30) {
            return formatAmountShortApi30Impl(r3, currency$i18n_playStoreRelease);
        }
        return formatAmountShortApi24Impl(r3, currency$i18n_playStoreRelease);
    }

    public final String formatAmountShortApi30Impl(Number r7, Currency overrideCurrency) {
        LocalizedNumberFormatter withLocale;
        CompactNotation compactShort;
        NumberFormatterSettings notation;
        NumberFormatterSettings unit;
        NumberFormatter.UnitWidth unitWidth;
        NumberFormatterSettings unitWidth2;
        FractionPrecision maxFraction;
        NumberFormatterSettings precision;
        FormattedNumber format;
        String formattedNumber;
        Intrinsics.checkNotNullParameter(r7, "amount");
        withLocale = NumberFormatter.withLocale(I18n.INSTANCE.getPlatformData().getLocale());
        compactShort = Notation.compactShort();
        notation = withLocale.notation(MfExtensionsKt$$ExternalSyntheticApiModelOutline0.m5m((Object) compactShort));
        LocalizedNumberFormatter m = MfExtensionsKt$$ExternalSyntheticApiModelOutline0.m((Object) notation);
        if (overrideCurrency == null) {
            overrideCurrency = Currency.getInstance(I18n.INSTANCE.getPlatformData().getLocale());
        }
        unit = m.unit(overrideCurrency);
        LocalizedNumberFormatter m2 = MfExtensionsKt$$ExternalSyntheticApiModelOutline0.m((Object) unit);
        unitWidth = NumberFormatter.UnitWidth.NARROW;
        unitWidth2 = m2.unitWidth(unitWidth);
        LocalizedNumberFormatter m3 = MfExtensionsKt$$ExternalSyntheticApiModelOutline0.m((Object) unitWidth2);
        maxFraction = Precision.maxFraction(1);
        precision = m3.precision(MfExtensionsKt$$ExternalSyntheticApiModelOutline0.m7m((Object) maxFraction));
        format = MfExtensionsKt$$ExternalSyntheticApiModelOutline0.m((Object) precision).format(r7);
        formattedNumber = format.toString();
        Intrinsics.checkNotNullExpressionValue(formattedNumber, "toString(...)");
        return StringsKt.replace$default(formattedNumber, Typography.nbsp, ' ', false, 4, (Object) null);
    }

    public final String formatAmountShortApi24Impl(Number r17, Currency overrideCurrency) {
        Intrinsics.checkNotNullParameter(r17, "amount");
        CompactDecimalFormat compactDecimalFormat = CompactDecimalFormat.getInstance(I18n.INSTANCE.getPlatformData().getLocale(), CompactDecimalFormat.CompactStyle.SHORT);
        compactDecimalFormat.setMaximumFractionDigits(1);
        String format = compactDecimalFormat.format(new CurrencyAmount(r17, overrideCurrency == null ? Currency.getInstance(I18n.INSTANCE.getPlatformData().getLocale()) : overrideCurrency));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(format, Typography.nbsp, ' ', false, 4, (Object) null), "USD", "$", false, 4, (Object) null), "US", "", false, 4, (Object) null);
    }

    public final String formatBigDecimalToString(BigDecimal bigDecimal) {
        Intrinsics.checkNotNullParameter(bigDecimal, "bigDecimal");
        DecimalFormat decimalFormat = new DecimalFormat("##.########", new DecimalFormatSymbols(I18n.INSTANCE.getPlatformData().getLocale()));
        decimalFormat.setMaximumFractionDigits(2);
        decimalFormat.setMinimumFractionDigits(0);
        decimalFormat.setGroupingUsed(false);
        String format = decimalFormat.format(bigDecimal);
        Intrinsics.checkNotNullExpressionValue(format, "with(...)");
        return format;
    }

    public final String formatAmountWithArrow(double r11, boolean withDecimals, boolean showSymbol) {
        String str;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        if (r11 > 0.0d) {
            str = "↑";
        } else if (r11 < 0.0d) {
            str = "↓";
        } else {
            str = "";
        }
        String format = String.format("%s %s", Arrays.copyOf(new Object[]{str, formatAmount$default(this, r11, withDecimals, showSymbol, (String) null, false, 24, (Object) null)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public static /* synthetic */ String formatPercentage$default(MfStringUtils mfStringUtils, Number number, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return mfStringUtils.formatPercentage(number, z);
    }

    public final <T extends Number> String formatPercentage(T percentage, boolean forceTwoDigit) {
        Formatters.PERCENTAGE percentage2;
        Intrinsics.checkNotNullParameter(percentage, "percentage");
        if (forceTwoDigit) {
            percentage2 = Formatters.PERCENTAGE.PerformanceFormatterTwoDigits;
        } else {
            percentage2 = Formatters.PERCENTAGE.PerformanceFormatter;
        }
        return percentage2.format(percentage);
    }

    public final String formatRoundPercentageHalfEven(double percentage) {
        return Formatters.PERCENTAGE.RoundFormatterHalfEven.format(percentage);
    }

    public final String formatRoundPercentageCeiling(double percentage) {
        return Formatters.PERCENTAGE.RoundFormatterCeiling.format(percentage);
    }

    public final String formatPerformance(double performance) {
        String formatPercentage = formatPercentage(Double.valueOf(performance), false);
        if (performance <= 0.0d) {
            return formatPercentage;
        }
        return Marker.ANY_NON_NULL_MARKER + formatPercentage;
    }

    public final Date parseServerDate(String r4) {
        if (r4 == null) {
            return null;
        }
        try {
            SimpleDateFormat simpleDateFormat = DATE_FORMAT_SERVER;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(TimeZones.GMT_ID));
            return simpleDateFormat.parse(r4);
        } catch (Exception e) {
            Log.e("MfStringUtils", e.getMessage(), e);
            return null;
        }
    }

    public final String formatServerDate(Date r4) {
        if (r4 == null) {
            return null;
        }
        try {
            SimpleDateFormat simpleDateFormat = DATE_FORMAT_SERVER;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(TimeZones.GMT_ID));
            return simpleDateFormat.format(r4);
        } catch (Exception e) {
            Log.e("MfStringUtils", e.getMessage(), e);
            return null;
        }
    }

    public final String parseServerDate(Calendar calendar) {
        if (calendar == null) {
            return null;
        }
        return DATE_FORMAT_SERVER.format(calendar.getTime());
    }

    public final Date getDateWithBlogTimeStamp(String r4) {
        if (r4 == null) {
            return null;
        }
        try {
            SimpleDateFormat simpleDateFormat = DATE_FORMAT_BLOG_TIMESTAMP;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(TimeZones.GMT_ID));
            return simpleDateFormat.parse(r4);
        } catch (ParseException unused) {
            return null;
        }
    }

    public final String formatDateShort(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.DATE.Short.format(r2);
    }

    public final String formatDateShort(String r1) {
        return formatDateShort(parseServerDate(r1));
    }

    public final String formatDateMedium(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.DATE.Medium.format(r2);
    }

    public final String formatDateMedium(String r1) {
        return formatDateMedium(parseServerDate(r1));
    }

    public final String formatDateLong(Date r2) {
        if (r2 == null) {
            return null;
        }
        return formatDateLong(r2, false);
    }

    public final String formatDateLong(String r2) {
        return formatDateLong(r2, false);
    }

    public final String formatDateFull(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.DATE.Full.format(r2);
    }

    public final String formatDateFull(String r1) {
        return formatDateFull(parseServerDate(r1));
    }

    public final String formatDateWeekDayDayMonth(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.DATE.WeekdayDayMonth.format(r2);
    }

    public final String formatDateShortWeekdayDay(Date r3) {
        if (r3 == null) {
            return null;
        }
        String format = Formatters.DATE.ShortWeekdayDay.format(r3);
        if (format.length() <= 0) {
            return format;
        }
        char upperCase = Character.toUpperCase(format.charAt(0));
        String substring = format.substring(1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return upperCase + substring;
    }

    public static /* synthetic */ String formatDateWeekDayDayMonthYear$default(MfStringUtils mfStringUtils, Date date, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return mfStringUtils.formatDateWeekDayDayMonthYear(date, z);
    }

    public final String formatDateWeekDayDayMonthYear(Date r2, boolean capitalize) {
        if (r2 == null) {
            return null;
        }
        String format = Formatters.DATE.WeekdayDayMonthYear.format(r2);
        return capitalize ? WordUtils.capitalizeFully(format) : format;
    }

    public final String formatTimeShort(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.TIME.Short.format(r2);
    }

    public final String formatTimeLocalShort(Date r4) {
        if (r4 == null) {
            return null;
        }
        return Formatters.TIME.formatWithLocalTime$default(Formatters.TIME.Short, r4, null, 2, null);
    }

    public final String formatTimeShort12Hours(Date r2) {
        if (r2 == null) {
            return null;
        }
        return formatDateAUppercase(Formatters.TIME.Short12Hours.format(r2));
    }

    public final String formatTimeShort(String r2) {
        return formatTimeShort(MfTimeUtil.INSTANCE.getDateWithServerTimeStamp(r2));
    }

    public final String formatTimeMedium(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.TIME.Medium.format(r2);
    }

    public final String formatTimeMedium(String r1) {
        return formatTimeMedium(parseServerDate(r1));
    }

    public final String formatTimeLong(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.TIME.Long.format(r2);
    }

    public final String formatTimeLong(String r1) {
        return formatTimeLong(parseServerDate(r1));
    }

    public final String formatTimeFull(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.TIME.Full.format(r2);
    }

    public final String formatTimeFull(String r1) {
        return formatTimeFull(parseServerDate(r1));
    }

    private final String formatDateLong(Date r10, boolean forceNth) {
        if (r10 == null) {
            return null;
        }
        if (forceNth && I18n.INSTANCE.getPlatformData().getPlatform() == Platform.UK) {
            String format = Formatters.DATE.Long.format(r10);
            try {
                String substring = format.substring(0, StringsKt.indexOf$default((CharSequence) format, StringUtils.SPACE, 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                Integer valueOf = Integer.valueOf(substring);
                IntRange intRange = new IntRange(1, 31);
                Intrinsics.checkNotNull(valueOf);
                if (intRange.contains(valueOf.intValue())) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String formatNth = formatNth(valueOf.intValue());
                    String substring2 = format.substring(StringsKt.indexOf$default((CharSequence) format, StringUtils.SPACE, 0, false, 6, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                    String format2 = String.format("%s %s", Arrays.copyOf(new Object[]{formatNth, substring2}, 2));
                    Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
                    return format2;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return Formatters.DATE.Long.format(r10);
    }

    private final String formatDateLong(String r1, boolean forceNth) {
        return formatDateLong(parseServerDate(r1), forceNth);
    }

    public final String formatDateShortDayMonth(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.DATE.ShortDayMonth.format(r2);
    }

    public final String formatDateShortMonthDay(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.DATE.ShortMonthDay.format(r2);
    }

    public final String formatDateShortMonth(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.DATE.ShortMonth.format(r2);
    }

    public final String formatDateLongDayMonthYear(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.DATE.LongDayMonthYear.format(r2);
    }

    public final String formatDateLongDayMonthYear(String r1) {
        return formatDateLongDayMonthYear(parseServerDate(r1));
    }

    public final String formatDateShortMonthYear(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.DATE.ShortMonthYear.format(r2);
    }

    public final String formatDateShortMonthYear(String r1) {
        return formatDateShortMonthYear(parseServerDate(r1));
    }

    public static /* synthetic */ String formatDateLongMonthYear$default(MfStringUtils mfStringUtils, Date date, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return mfStringUtils.formatDateLongMonthYear(date, z);
    }

    public final String formatDateLongMonthYear(Date r2, boolean capitalize) {
        if (r2 == null) {
            return null;
        }
        String format = Formatters.DATE.LongMonthYear.format(r2);
        return capitalize ? WordUtils.capitalizeFully(format) : format;
    }

    public final String formatDateLongMonth(Date r3) {
        if (r3 == null) {
            return null;
        }
        String format = Formatters.DATE.LongMonth.format(r3);
        if (format.length() <= 0) {
            return format;
        }
        char upperCase = Character.toUpperCase(format.charAt(0));
        String substring = format.substring(1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return upperCase + substring;
    }

    public final String formatDateLongYear(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.DATE.LongYear.format(r2);
    }

    public final String formatDateTimeMonthShort12Hours(Date r2) {
        if (r2 == null) {
            return null;
        }
        return formatDateAUppercase(Formatters.DATE.DateTimeMonthShort12Hours.format(r2));
    }

    public final String formatDateTimeMonthShort24Hours(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.DATE.DateTimeMonthShort24Hours.format(r2);
    }

    public final String formatDateTimeShortMonthNoSeconds(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.DATE.DateTimeShortMonthNoSeconds.format(r2);
    }

    public final String formatDateWithFormatter(Date r3, String formatter) {
        if (r3 != null && formatter != null) {
            try {
                return new SimpleDateFormat(formatter).format(r3);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static /* synthetic */ String formatDateLongMonthYear$default(MfStringUtils mfStringUtils, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return mfStringUtils.formatDateLongMonthYear(str, z);
    }

    public final String formatDateLongMonthYear(String r1, boolean capitalize) {
        return formatDateLongMonthYear(parseServerDate(r1), capitalize);
    }

    public final String formatPrettyDate(String r1) {
        return formatPrettyDate(parseServerDate(r1));
    }

    public final String formatPrettyDate(Date r3) {
        if (r3 == null) {
            return "";
        }
        return I18n.INSTANCE.isToday(r3) ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13238getCommonDateTodayJxLJQgU(), new MfSParam[0]) : I18n.INSTANCE.isYesterday(r3) ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13239getCommonDateYesterdayJxLJQgU(), new MfSParam[0]) : I18n.INSTANCE.isCurrentYear(r3) ? Formatters.DATE.PrettyCurrentYear.format(r3) : Formatters.DATE.PrettyPastYears.format(r3);
    }

    public final String formatShortMonthlyDate(Date r2) {
        String format;
        return (r2 == null || (format = Formatters.DATE.ShortMonthly.format(r2)) == null) ? "" : format;
    }

    public final String formatShortYearlyDate(Date r2) {
        String format;
        return (r2 == null || (format = Formatters.DATE.ShortYearly.format(r2)) == null) ? "" : format;
    }

    public final String formatDateTime(Date r2) {
        if (r2 == null) {
            return null;
        }
        return Formatters.DATE.DateTime.format(r2);
    }

    public final String getChartDate(Date r5, Date firstRangeDate, Date lastRangeDate) {
        if (r5 == null) {
            return "";
        }
        if (I18n.INSTANCE.isToday(r5)) {
            String upperCase = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13238getCommonDateTodayJxLJQgU(), new MfSParam[0]).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        if (I18n.INSTANCE.isYesterday(r5)) {
            String upperCase2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13239getCommonDateYesterdayJxLJQgU(), new MfSParam[0]).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            return upperCase2;
        }
        if (firstRangeDate != null && lastRangeDate != null && lastRangeDate.getTime() - firstRangeDate.getTime() <= THREE_MONTHS_IN_MILLIS) {
            String formatDateShortDayMonth = formatDateShortDayMonth(r5);
            if (formatDateShortDayMonth != null) {
                String upperCase3 = formatDateShortDayMonth.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                if (upperCase3 != null) {
                    return upperCase3;
                }
            }
            return "";
        }
        String formatDateShortMonthYear = formatDateShortMonthYear(r5);
        if (formatDateShortMonthYear != null) {
            String upperCase4 = formatDateShortMonthYear.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
            if (upperCase4 != null) {
                return upperCase4;
            }
        }
        return "";
    }

    public final String getChartDate(String r1, String firstRangeDate, String lastRangeDate) {
        return getChartDate(parseServerDate(r1), parseServerDate(firstRangeDate), parseServerDate(lastRangeDate));
    }

    public final String getPerformanceChartDate(String stringDate) {
        return getPerformanceChartDate(parseServerDate(stringDate));
    }

    public final String getPerformanceChartDate(Date r5) {
        if (r5 == null) {
            return "";
        }
        if (I18n.INSTANCE.isToday(r5)) {
            String upperCase = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13238getCommonDateTodayJxLJQgU(), new MfSParam[0]).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        if (!I18n.INSTANCE.isYesterday(r5)) {
            String formatPerformanceChartTimeMonthShortHours = formatPerformanceChartTimeMonthShortHours(r5);
            return formatPerformanceChartTimeMonthShortHours == null ? "" : formatPerformanceChartTimeMonthShortHours;
        }
        String upperCase2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13239getCommonDateYesterdayJxLJQgU(), new MfSParam[0]).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        return upperCase2;
    }

    public final String getPerformanceChartDateIntraday(Date r2) {
        String formatPerformanceChartTimeMonthShortHours;
        return (r2 == null || (formatPerformanceChartTimeMonthShortHours = formatPerformanceChartTimeMonthShortHours(r2)) == null) ? "" : formatPerformanceChartTimeMonthShortHours;
    }

    public final String formatPerformanceChartTimeShortHours(Date r3) {
        if (r3 == null) {
            return null;
        }
        if (I18n.INSTANCE.getPlatformData().getPlatform() == Platform.UK) {
            return formatTimeShort12Hours(r3);
        }
        return formatTimeShort(r3);
    }

    public final String formatPerformanceChartTimeMonthShortHours(Date r3) {
        if (r3 == null) {
            return null;
        }
        if (I18n.INSTANCE.getPlatformData().getPlatform() == Platform.UK) {
            return formatDateTimeMonthShort12Hours(r3);
        }
        return formatDateTimeMonthShort24Hours(r3);
    }

    public final String formatDateAUppercase(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.replace$default(StringsKt.replace$default(str, "am", "AM", false, 4, (Object) null), "pm", "PM", false, 4, (Object) null);
    }

    public final String formatValue(double d, NumberFormat nfFormatters, boolean z) {
        int i;
        String str;
        String symbol;
        Intrinsics.checkNotNullParameter(nfFormatters, "nfFormatters");
        if (z && Math.abs(d) >= 1000000.0d) {
            i = 1000000;
            str = "M";
        } else if (!z || Math.abs(d) < 1000.0d) {
            i = 1;
            str = "";
        } else {
            i = 1000;
            str = "K";
        }
        String format = nfFormatters.format(d / i);
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        java.util.Currency currency = nfFormatters.getCurrency();
        return StringsKt.trim((CharSequence) StringsKt.replace$default(format, (currency == null || (symbol = currency.getSymbol()) == null) ? "" : symbol, "", false, 4, (Object) null)).toString() + str;
    }

    public final String formatOrdinals(int number) {
        int i = WhenMappings.$EnumSwitchMapping$0[I18n.INSTANCE.getPlatformData().getPlatform().ordinal()];
        if (i == 1) {
            return OrdinalUtils.INSTANCE.uk().asOrdinal(number);
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return OrdinalUtils.INSTANCE.it().asOrdinal(number);
    }
}
