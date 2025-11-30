package com.moneyfarm.core.utils;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.i18n.Formatters;
import com.moneyfarm.i18n.MfStringUtils;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import com.salesforce.android.smi.remote.internal.api.sse.ServerSentEventsService;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;

/* compiled from: MoneyTextWatcher.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0017\u0018\u0000 *2\u00020\u0001:\u0001*B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0005J*\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016J*\u0010\u001b\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000eH\u0016J\u0010\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0006\u0010 \u001a\u00020!J\u0010\u0010\"\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010!J\u000e\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020$J\u001d\u0010%\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010'J\u000e\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010¨\u0006+"}, d2 = {"Lcom/moneyfarm/core/utils/MoneyTextWatcher;", "Landroid/text/TextWatcher;", "mTextView", "Landroid/widget/TextView;", "mWithDecimals", "", "afterTextChangedCallback", "Lkotlin/Function1;", "", "<init>", "(Landroid/widget/TextView;ZLkotlin/jvm/functions/Function1;)V", "mShowSymbol", "mClearInputEnabled", "mDecimalDigits", "", "mFractional", "Ljava/lang/Integer;", "showSymbol", "show", "enableClearInput", "enable", "beforeTextChanged", "s", "", "start", MediaCallbackResultReceiver.KEY_COUNT, "after", "onTextChanged", "before", "afterTextChanged", "editable", "Landroid/text/Editable;", "getValue", "Ljava/math/BigDecimal;", "setValue", "value", "", "withDecimals", "fractional", "(ZLjava/lang/Integer;)V", "setDecimalDigits", "decimalDigits", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public class MoneyTextWatcher implements TextWatcher {
    private final Function1<MoneyTextWatcher, Unit> afterTextChangedCallback;
    private boolean mClearInputEnabled;
    private int mDecimalDigits;
    private Integer mFractional;
    private boolean mShowSymbol;
    private final TextView mTextView;
    private boolean mWithDecimals;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s, int start, int before, int count) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MoneyTextWatcher(TextView mTextView, boolean z, Function1<? super MoneyTextWatcher, Unit> function1) {
        Intrinsics.checkNotNullParameter(mTextView, "mTextView");
        this.mTextView = mTextView;
        this.mWithDecimals = z;
        this.afterTextChangedCallback = function1;
        this.mShowSymbol = true;
        this.mDecimalDigits = -1;
        mTextView.setCursorVisible(false);
        mTextView.addTextChangedListener(this);
        afterTextChanged(mTextView.getEditableText());
    }

    public /* synthetic */ MoneyTextWatcher(TextView textView, boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textView, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : function1);
    }

    /* compiled from: MoneyTextWatcher.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007J@\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u0005¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/core/utils/MoneyTextWatcher$Companion;", "", "<init>", "()V", "isValid", "", "currentValue", "", "minValidValue", "maxValidValue", "setupAmount", "amountLabel", "Landroid/widget/TextView;", "amountValue", "zeroAsError", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ boolean isValid$default(Companion companion, double d, double d2, double d3, int i, Object obj) {
            if ((i & 2) != 0) {
                d2 = Double.MIN_VALUE;
            }
            double d4 = d2;
            if ((i & 4) != 0) {
                d3 = Double.MAX_VALUE;
            }
            return companion.isValid(d, d4, d3);
        }

        public final boolean isValid(double currentValue, double minValidValue, double maxValidValue) {
            return RangesKt.rangeTo(minValidValue, maxValidValue).contains(Double.valueOf(currentValue));
        }

        public final boolean setupAmount(TextView amountLabel, TextView amountValue, double currentValue, double minValidValue, double maxValidValue, boolean zeroAsError) {
            int i;
            boolean z = false;
            if (amountLabel == null || amountValue == null) {
                return false;
            }
            if (currentValue == 0.0d && currentValue < minValidValue && !zeroAsError) {
                i = R.color.TextLabelLighter;
            } else if (currentValue < minValidValue || currentValue > maxValidValue) {
                i = R.color.TextLabelNegative;
            } else {
                i = R.color.TextLabelRegular;
                z = true;
            }
            DSExtensionsKt.setTextColorRes(amountLabel, i);
            DSExtensionsKt.setTextColorRes(amountValue, i);
            return z;
        }
    }

    public final MoneyTextWatcher showSymbol(boolean show) {
        this.mShowSymbol = show;
        return this;
    }

    public final void enableClearInput(boolean enable) {
        this.mClearInputEnabled = enable;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (this.mClearInputEnabled) {
            CharSequence text = this.mTextView.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() == 0) {
                return;
            }
        }
        MoneyTextWatcher moneyTextWatcher = this;
        this.mTextView.removeTextChangedListener(moneyTextWatcher);
        setValue(getValue());
        if (this.mTextView.length() > 0) {
            TextView textView = this.mTextView;
            if (textView instanceof EditText) {
                int length = ((EditText) textView).getText().length();
                while (true) {
                    if (length <= 0) {
                        break;
                    }
                    if (Character.isDigit(((EditText) this.mTextView).getText().charAt(length - 1))) {
                        ((EditText) this.mTextView).setSelection(length);
                        break;
                    }
                    length--;
                }
            }
        }
        this.mTextView.addTextChangedListener(moneyTextWatcher);
        Function1<MoneyTextWatcher, Unit> function1 = this.afterTextChangedCallback;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    public final BigDecimal getValue() {
        String str;
        int i = this.mDecimalDigits;
        if (i < 0) {
            if (this.mWithDecimals) {
                Integer num = this.mFractional;
                i = num != null ? num.intValue() : Formatters.CURRENCY.WithDecimals.getMaximumFractionDigits();
            } else {
                i = Formatters.CURRENCY.Simple.getMaximumFractionDigits();
            }
        }
        String replace = new Regex("[^0-9]").replace(this.mTextView.getText().toString(), "");
        if (replace.length() - i > 9) {
            replace = replace.substring(0, i + 9);
            Intrinsics.checkNotNullExpressionValue(replace, "substring(...)");
        }
        while (true) {
            str = replace;
            if (str.length() <= 0 || replace.charAt(0) != '0') {
                break;
            }
            replace = replace.substring(1, replace.length());
            Intrinsics.checkNotNullExpressionValue(replace, "substring(...)");
        }
        if (str.length() == 0) {
            replace = ServerSentEventsService.DEFAULT_LAST_EVENT_ID;
        }
        BigDecimal divide = new BigDecimal(replace).divide(BigDecimal.valueOf(10.0d).pow(i), i, RoundingMode.UNNECESSARY);
        Intrinsics.checkNotNullExpressionValue(divide, "divide(...)");
        return divide;
    }

    public final void setValue(BigDecimal value) {
        setValue(value != null ? value.doubleValue() : 0.0d);
    }

    public final void setValue(double value) {
        String formatAmount$default;
        TextView textView = this.mTextView;
        if (this.mDecimalDigits >= 0) {
            formatAmount$default = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, value, this.mDecimalDigits, this.mShowSymbol, (RoundingMode) null, (String) null, 24, (Object) null);
        } else {
            if (this.mWithDecimals) {
                Integer num = this.mFractional;
                if ((num != null ? num.intValue() : 0) > 0) {
                    MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
                    Integer num2 = this.mFractional;
                    formatAmount$default = MfStringUtils.formatAmount$default(mfStringUtils, value, num2 != null ? num2.intValue() : 0, this.mShowSymbol, (RoundingMode) null, (String) null, 24, (Object) null);
                }
            }
            formatAmount$default = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, value, this.mWithDecimals, this.mShowSymbol, (String) null, false, 24, (Object) null);
        }
        textView.setText(formatAmount$default);
    }

    public final void withDecimals(boolean withDecimals, Integer fractional) {
        this.mWithDecimals = withDecimals;
        this.mFractional = fractional;
        setValue(getValue());
    }

    public final void setDecimalDigits(int decimalDigits) {
        this.mDecimalDigits = decimalDigits;
        setValue(getValue());
    }
}
