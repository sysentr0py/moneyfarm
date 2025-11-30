package com.moneyfarm.core.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.i18n.Platform;
import com.salesforce.android.smi.remote.internal.api.sse.ServerSentEventsService;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: MonetaryValue.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010,\u001a\u00020-2\u0006\u0010#\u001a\u00020\"J\u0010\u0010.\u001a\u0004\u0018\u00010\t2\u0006\u0010#\u001a\u00020\tJ\u0010\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\tH\u0002J\u0018\u00101\u001a\u00020\t2\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u00102\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0016\u0010\u0017R#\u0010\u0019\u001a\n \u0015*\u0004\u0018\u00010\t0\t8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001a\u0010\u000bR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\r\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010'\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b(\u0010\u000bR\u000e\u0010)\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010*\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b+\u0010\u000b¨\u00063"}, d2 = {"Lcom/moneyfarm/core/utils/MonetaryValue;", "", "platform", "Lcom/moneyfarm/i18n/Platform;", "allowDecimals", "", "<init>", "(Lcom/moneyfarm/i18n/Platform;I)V", "currencyCode", "", "getCurrencyCode$app_playStoreRelease", "()Ljava/lang/String;", "currencyCode$delegate", "Lkotlin/Lazy;", "locale", "Ljava/util/Locale;", "getLocale", "()Ljava/util/Locale;", "locale$delegate", "currency", "Ljava/util/Currency;", "kotlin.jvm.PlatformType", "getCurrency", "()Ljava/util/Currency;", "currency$delegate", "currencySymbol", "getCurrencySymbol$app_playStoreRelease", "currencySymbol$delegate", "decimalSeparator", "", "getDecimalSeparator", "()C", "decimalSeparator$delegate", "_value", "Ljava/math/BigDecimal;", "value", "getValue", "()Ljava/math/BigDecimal;", "_formattedValueWithCurrency", "formattedValueWithCurrency", "getFormattedValueWithCurrency", "_formattedValueWithoutCurrency", "formattedValueWithoutCurrency", "getFormattedValueWithoutCurrency", "setValue", "", "parseMonetaryValue", "updateFormattedStrings", "originalValue", "formatAmount", "decimalPlaces", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MonetaryValue {
    public static final int $stable = 8;
    private String _formattedValueWithCurrency;
    private String _formattedValueWithoutCurrency;
    private BigDecimal _value;
    private final int allowDecimals;

    /* renamed from: currency$delegate, reason: from kotlin metadata */
    private final Lazy currency;

    /* renamed from: currencyCode$delegate, reason: from kotlin metadata */
    private final Lazy currencyCode;

    /* renamed from: currencySymbol$delegate, reason: from kotlin metadata */
    private final Lazy currencySymbol;

    /* renamed from: decimalSeparator$delegate, reason: from kotlin metadata */
    private final Lazy decimalSeparator;

    /* renamed from: locale$delegate, reason: from kotlin metadata */
    private final Lazy locale;
    private final Platform platform;

    /* compiled from: MonetaryValue.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Platform.values().length];
            try {
                iArr[Platform.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Platform.UK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MonetaryValue(Platform platform, int i) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.platform = platform;
        this.allowDecimals = i;
        this.currencyCode = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.core.utils.MonetaryValue$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String currencyCode_delegate$lambda$0;
                currencyCode_delegate$lambda$0 = MonetaryValue.currencyCode_delegate$lambda$0(MonetaryValue.this);
                return currencyCode_delegate$lambda$0;
            }
        });
        this.locale = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.core.utils.MonetaryValue$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Locale locale_delegate$lambda$1;
                locale_delegate$lambda$1 = MonetaryValue.locale_delegate$lambda$1(MonetaryValue.this);
                return locale_delegate$lambda$1;
            }
        });
        this.currency = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.core.utils.MonetaryValue$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Currency currency_delegate$lambda$2;
                currency_delegate$lambda$2 = MonetaryValue.currency_delegate$lambda$2(MonetaryValue.this);
                return currency_delegate$lambda$2;
            }
        });
        this.currencySymbol = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.core.utils.MonetaryValue$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String currencySymbol_delegate$lambda$3;
                currencySymbol_delegate$lambda$3 = MonetaryValue.currencySymbol_delegate$lambda$3(MonetaryValue.this);
                return currencySymbol_delegate$lambda$3;
            }
        });
        this.decimalSeparator = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.core.utils.MonetaryValue$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                char decimalSeparator_delegate$lambda$4;
                decimalSeparator_delegate$lambda$4 = MonetaryValue.decimalSeparator_delegate$lambda$4(MonetaryValue.this);
                return Character.valueOf(decimalSeparator_delegate$lambda$4);
            }
        });
        BigDecimal ZERO = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        this._value = ZERO;
        this._formattedValueWithCurrency = ServerSentEventsService.DEFAULT_LAST_EVENT_ID;
        this._formattedValueWithoutCurrency = ServerSentEventsService.DEFAULT_LAST_EVENT_ID;
    }

    public /* synthetic */ MonetaryValue(Platform platform, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(platform, (i2 & 2) != 0 ? 2 : i);
    }

    public final String getCurrencyCode$app_playStoreRelease() {
        return (String) this.currencyCode.getValue();
    }

    public static final String currencyCode_delegate$lambda$0(MonetaryValue monetaryValue) {
        int i = WhenMappings.$EnumSwitchMapping$0[monetaryValue.platform.ordinal()];
        if (i == 1) {
            return "EUR";
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "GBP";
    }

    private final Locale getLocale() {
        Object value = this.locale.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Locale) value;
    }

    public static final Locale locale_delegate$lambda$1(MonetaryValue monetaryValue) {
        int i = WhenMappings.$EnumSwitchMapping$0[monetaryValue.platform.ordinal()];
        if (i == 1) {
            return Locale.ITALY;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return Locale.UK;
    }

    public static final Currency currency_delegate$lambda$2(MonetaryValue monetaryValue) {
        return Currency.getInstance(monetaryValue.getCurrencyCode$app_playStoreRelease());
    }

    private final Currency getCurrency() {
        return (Currency) this.currency.getValue();
    }

    public static final String currencySymbol_delegate$lambda$3(MonetaryValue monetaryValue) {
        return monetaryValue.getCurrency().getSymbol();
    }

    public final String getCurrencySymbol$app_playStoreRelease() {
        return (String) this.currencySymbol.getValue();
    }

    public static final char decimalSeparator_delegate$lambda$4(MonetaryValue monetaryValue) {
        return DecimalFormatSymbols.getInstance(monetaryValue.getLocale()).getDecimalSeparator();
    }

    private final char getDecimalSeparator() {
        return ((Character) this.decimalSeparator.getValue()).charValue();
    }

    /* renamed from: getValue, reason: from getter */
    public final BigDecimal get_value() {
        return this._value;
    }

    /* renamed from: getFormattedValueWithCurrency, reason: from getter */
    public final String get_formattedValueWithCurrency() {
        return this._formattedValueWithCurrency;
    }

    /* renamed from: getFormattedValueWithoutCurrency, reason: from getter */
    public final String get_formattedValueWithoutCurrency() {
        return this._formattedValueWithoutCurrency;
    }

    public final void setValue(BigDecimal value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._value = value;
        String bigDecimal = value.toString();
        Intrinsics.checkNotNullExpressionValue(bigDecimal, "toString(...)");
        updateFormattedStrings(bigDecimal);
    }

    public final String parseMonetaryValue(String value) {
        BigDecimal bigDecimal;
        Number parse;
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            parse = NumberFormat.getNumberInstance(getLocale()).parse(value);
        } catch (Exception unused) {
        }
        if (parse != null) {
            bigDecimal = new BigDecimal(parse.toString());
            if (bigDecimal == null && bigDecimal.scale() <= this.allowDecimals) {
                this._value = bigDecimal;
                return updateFormattedStrings(value);
            }
        }
        bigDecimal = null;
        return bigDecimal == null ? null : null;
    }

    private final String updateFormattedStrings(String originalValue) {
        String str;
        String str2;
        String bigDecimal = this._value.toString();
        Intrinsics.checkNotNullExpressionValue(bigDecimal, "toString(...)");
        NumberFormat currencyInstance = DecimalFormat.getCurrencyInstance(getLocale());
        currencyInstance.setCurrency(currencyInstance.getCurrency());
        currencyInstance.setMaximumFractionDigits(this.allowDecimals);
        currencyInstance.setMinimumFractionDigits(0);
        String format = currencyInstance.format(this._value);
        NumberFormat decimalFormat = DecimalFormat.getInstance(getLocale());
        decimalFormat.setMaximumFractionDigits(this.allowDecimals);
        decimalFormat.setMinimumFractionDigits(0);
        String format2 = decimalFormat.format(this._value);
        if (this.allowDecimals > 0 && StringsKt.last(originalValue) == getDecimalSeparator() && !StringsKt.contains$default((CharSequence) bigDecimal, (CharSequence) FileUtils.HIDDEN_PREFIX, false, 2, (Object) null)) {
            str = String.valueOf(getDecimalSeparator());
        } else {
            if (this.allowDecimals > 1) {
                if (StringsKt.endsWith$default(originalValue, getDecimalSeparator() + ServerSentEventsService.DEFAULT_LAST_EVENT_ID, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) bigDecimal, (CharSequence) FileUtils.HIDDEN_PREFIX, false, 2, (Object) null)) {
                    str = getDecimalSeparator() + ServerSentEventsService.DEFAULT_LAST_EVENT_ID;
                }
            }
            str = "";
        }
        if (str.length() > 0) {
            Intrinsics.checkNotNull(format);
            String currencySymbol$app_playStoreRelease = getCurrencySymbol$app_playStoreRelease();
            Intrinsics.checkNotNullExpressionValue(currencySymbol$app_playStoreRelease, "<get-currencySymbol>(...)");
            bigDecimal = bigDecimal + str;
            if (StringsKt.startsWith$default(format, currencySymbol$app_playStoreRelease, false, 2, (Object) null)) {
                str2 = format + str;
            } else {
                Intrinsics.checkNotNull(format);
                Intrinsics.checkNotNull(format2);
                str2 = format2 + str + StringsKt.replace$default(format, format2, "", false, 4, (Object) null);
            }
            format = str2;
            format2 = format2 + str;
        }
        Intrinsics.checkNotNull(format);
        this._formattedValueWithCurrency = format;
        Intrinsics.checkNotNull(format2);
        this._formattedValueWithoutCurrency = format2;
        return StringsKt.replace$default(bigDecimal, '.', getDecimalSeparator(), false, 4, (Object) null);
    }

    public static /* synthetic */ String formatAmount$default(MonetaryValue monetaryValue, BigDecimal bigDecimal, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return monetaryValue.formatAmount(bigDecimal, i);
    }

    public final String formatAmount(BigDecimal value, int decimalPlaces) {
        Intrinsics.checkNotNullParameter(value, "value");
        NumberFormat currencyInstance = DecimalFormat.getCurrencyInstance(getLocale());
        currencyInstance.setCurrency(currencyInstance.getCurrency());
        currencyInstance.setMaximumFractionDigits(decimalPlaces);
        currencyInstance.setMinimumFractionDigits(decimalPlaces);
        String format = currencyInstance.format(value);
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
}
