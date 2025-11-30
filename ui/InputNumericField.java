package com.moneyfarm.ui;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.MoneyTextWatcher;
import com.moneyfarm.i18n.Formatters;
import io.sentry.Session;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InputNumericField.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001:\u0001 B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0014J\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fJ\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00132\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0007J\u000e\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/moneyfarm/ui/InputNumericField;", "Lcom/moneyfarm/ui/InputBaseField;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mAmountTextWatcher", "Lcom/moneyfarm/core/utils/MoneyTextWatcher;", "onViewInflated", "", "getValue", "Ljava/math/BigDecimal;", "getValueNullable", "enableClearInput", "enable", "", "setValue", "value", "withDecimals", "fractional", "(ZLjava/lang/Integer;)V", "setDecimalDigits", "decimalDigits", "showSymbol", "setInputField", "input", "Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec;", "setSymbol", "InputFieldSpec", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class InputNumericField extends InputBaseField {
    public static final int $stable = 8;
    private MoneyTextWatcher mAmountTextWatcher;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InputNumericField(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InputNumericField(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputNumericField(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ InputNumericField(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.moneyfarm.ui.InputBaseField
    protected void onViewInflated() {
        setSymbolLeft(Formatters.CURRENCY.Simple.getSymbol());
        getInput().setInputType(2);
        this.mAmountTextWatcher = new MoneyTextWatcher(getInput(), false, null, 6, null).showSymbol(false);
        setValue(BigDecimal.ZERO);
    }

    public final BigDecimal getValue() {
        try {
            MoneyTextWatcher moneyTextWatcher = this.mAmountTextWatcher;
            if (moneyTextWatcher == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAmountTextWatcher");
                moneyTextWatcher = null;
            }
            return moneyTextWatcher.getValue();
        } catch (Exception unused) {
            BigDecimal bigDecimal = BigDecimal.ZERO;
            Intrinsics.checkNotNull(bigDecimal);
            return bigDecimal;
        }
    }

    public final BigDecimal getValueNullable() {
        Editable text = getInput().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() == 0) {
            return null;
        }
        return getValue();
    }

    @Override // com.moneyfarm.ui.InputBaseField
    public void enableClearInput(boolean enable) {
        super.enableClearInput(enable);
        MoneyTextWatcher moneyTextWatcher = this.mAmountTextWatcher;
        if (moneyTextWatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAmountTextWatcher");
            moneyTextWatcher = null;
        }
        moneyTextWatcher.enableClearInput(enable);
    }

    public final void setValue(BigDecimal value) {
        MoneyTextWatcher moneyTextWatcher = this.mAmountTextWatcher;
        if (moneyTextWatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAmountTextWatcher");
            moneyTextWatcher = null;
        }
        moneyTextWatcher.setValue(value);
    }

    public static /* synthetic */ void withDecimals$default(InputNumericField inputNumericField, boolean z, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: withDecimals");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        inputNumericField.withDecimals(z, num);
    }

    public final void withDecimals(boolean withDecimals, Integer fractional) {
        MoneyTextWatcher moneyTextWatcher = this.mAmountTextWatcher;
        if (moneyTextWatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAmountTextWatcher");
            moneyTextWatcher = null;
        }
        moneyTextWatcher.withDecimals(withDecimals, fractional);
    }

    public final void setDecimalDigits(int decimalDigits) {
        MoneyTextWatcher moneyTextWatcher = this.mAmountTextWatcher;
        if (moneyTextWatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAmountTextWatcher");
            moneyTextWatcher = null;
        }
        moneyTextWatcher.setDecimalDigits(decimalDigits);
    }

    public final void showSymbol(boolean enable) {
        MoneyTextWatcher moneyTextWatcher = this.mAmountTextWatcher;
        if (moneyTextWatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAmountTextWatcher");
            moneyTextWatcher = null;
        }
        this.mAmountTextWatcher = moneyTextWatcher.showSymbol(enable);
        if (enable) {
            return;
        }
        setSymbolLeft(null);
    }

    public final void setInputField(InputFieldSpec input) {
        Intrinsics.checkNotNullParameter(input, "input");
        enableClearInput(input.getEnableClearInput());
        setSymbol(input);
        withDecimals(input.getHasDecimals(), input.getFractionalValue());
    }

    private final void setSymbol(InputFieldSpec input) {
        if (input instanceof InputFieldSpec.Percentage) {
            setSymbolLeft("%");
        } else {
            if (input.getShowSymbol()) {
                return;
            }
            showSymbol(input.getShowSymbol());
        }
    }

    /* compiled from: InputNumericField.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0011\u0012\u0013\u0014B-\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0004\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec;", "", "showSymbol", "", "hasDecimals", "enableClearInput", "fractionalValue", "", "<init>", "(ZZZLjava/lang/Integer;)V", "getShowSymbol", "()Z", "getHasDecimals", "getEnableClearInput", "getFractionalValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "Numeric", "NumericFractional", "Amount", "Percentage", "Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec$Amount;", "Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec$Numeric;", "Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec$NumericFractional;", "Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec$Percentage;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static abstract class InputFieldSpec {
        public static final int $stable = 0;
        private final boolean enableClearInput;
        private final Integer fractionalValue;
        private final boolean hasDecimals;
        private final boolean showSymbol;

        public /* synthetic */ InputFieldSpec(boolean z, boolean z2, boolean z3, Integer num, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, z2, z3, num);
        }

        /* compiled from: InputNumericField.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec$Numeric;", "Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Numeric extends InputFieldSpec {
            public static final int $stable = 0;
            public static final Numeric INSTANCE = new Numeric();

            private Numeric() {
                super(false, false, true, null, 8, null);
            }
        }

        private InputFieldSpec(boolean z, boolean z2, boolean z3, Integer num) {
            this.showSymbol = z;
            this.hasDecimals = z2;
            this.enableClearInput = z3;
            this.fractionalValue = num;
        }

        public /* synthetic */ InputFieldSpec(boolean z, boolean z2, boolean z3, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, z2, z3, (i & 8) != 0 ? null : num, null);
        }

        public final boolean getEnableClearInput() {
            return this.enableClearInput;
        }

        public final Integer getFractionalValue() {
            return this.fractionalValue;
        }

        public final boolean getHasDecimals() {
            return this.hasDecimals;
        }

        public final boolean getShowSymbol() {
            return this.showSymbol;
        }

        /* compiled from: InputNumericField.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec$NumericFractional;", "Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec;", "fractional", "", "<init>", "(I)V", "getFractional", "()I", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class NumericFractional extends InputFieldSpec {
            public static final int $stable = 0;
            private final int fractional;

            public static /* synthetic */ NumericFractional copy$default(NumericFractional numericFractional, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = numericFractional.fractional;
                }
                return numericFractional.copy(i);
            }

            /* renamed from: component1, reason: from getter */
            public final int getFractional() {
                return this.fractional;
            }

            public final NumericFractional copy(int fractional) {
                return new NumericFractional(fractional);
            }

            public boolean equals(Object r4) {
                if (this == r4) {
                    return true;
                }
                return (r4 instanceof NumericFractional) && this.fractional == ((NumericFractional) r4).fractional;
            }

            public int hashCode() {
                return Integer.hashCode(this.fractional);
            }

            public String toString() {
                return "NumericFractional(fractional=" + this.fractional + ")";
            }

            public NumericFractional(int i) {
                super(false, i > 0, true, Integer.valueOf(i), null);
                this.fractional = i;
            }

            public final int getFractional() {
                return this.fractional;
            }
        }

        /* compiled from: InputNumericField.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec$Amount;", "Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Amount extends InputFieldSpec {
            public static final int $stable = 0;
            public static final Amount INSTANCE = new Amount();

            private Amount() {
                super(true, true, true, null, 8, null);
            }
        }

        /* compiled from: InputNumericField.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec$Percentage;", "Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Percentage extends InputFieldSpec {
            public static final int $stable = 0;
            public static final Percentage INSTANCE = new Percentage();

            private Percentage() {
                super(false, false, true, null, 8, null);
            }
        }
    }
}
