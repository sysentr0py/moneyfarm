package com.moneyfarm.ui;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.ui.InputNumericField;
import io.sentry.Session;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FormItemInputNumericView.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u000e\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dJ\u000e\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001dJj\u0010!\u001a\u00020\r2b\u0010\"\u001a^\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b('\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\r\u0018\u00010#Jj\u0010*\u001a\u00020\r2b\u0010\"\u001a^\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b('\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\r\u0018\u00010#J+\u0010+\u001a\u00020\r2#\u0010\"\u001a\u001f\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\r\u0018\u00010,J\u000e\u0010.\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u001bJ\u000e\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\u0007J\u000e\u00101\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u00102\u001a\u00020\r2\u0006\u00103\u001a\u000204J\u000e\u00105\u001a\u00020\r2\u0006\u00106\u001a\u000207R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/moneyfarm/ui/FormItemInputNumericView;", "Lcom/moneyfarm/ui/FormItemView;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/InputNumericField;", "onViewInflated", "", "setContent", "view", "Landroid/view/View;", "getContent", "getInput", "Landroid/widget/EditText;", "getText", "Landroid/text/Editable;", "setText", "text", "", "enableClearInput", "enable", "", "getValue", "Ljava/math/BigDecimal;", "getValueNullable", "setValue", "value", "beforeTextChanged", "callback", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "charSequence", "i", "i1", "i2", "onTextChanged", "afterTextChanged", "Lkotlin/Function1;", "editable", "withDecimals", "setDecimalDigits", "decimalDigits", "showSymbol", "setHintText", "hint", "", "setInputField", "inputBaseField", "Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class FormItemInputNumericView extends FormItemView {
    public static final int $stable = 8;
    private InputNumericField mContent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormItemInputNumericView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormItemInputNumericView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.FormItemView
    public void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormItemInputNumericView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FormItemInputNumericView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.moneyfarm.ui.FormItemView
    protected void onViewInflated() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InputNumericField inputNumericField = new InputNumericField(context, null, 0, 6, null);
        this.mContent = inputNumericField;
        inputNumericField.setId(R.id.input_amount_field);
        InputNumericField inputNumericField2 = this.mContent;
        if (inputNumericField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputNumericField2 = null;
        }
        super.setContent(inputNumericField2);
    }

    @Override // com.moneyfarm.ui.FormItemView
    public InputNumericField getContent() {
        InputNumericField inputNumericField = this.mContent;
        if (inputNumericField != null) {
            return inputNumericField;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public final EditText getInput() {
        InputNumericField inputNumericField = this.mContent;
        if (inputNumericField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputNumericField = null;
        }
        return inputNumericField.getInput();
    }

    public final Editable getText() {
        InputNumericField inputNumericField = this.mContent;
        if (inputNumericField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputNumericField = null;
        }
        return inputNumericField.getText();
    }

    public final void setText(CharSequence text) {
        InputNumericField inputNumericField = this.mContent;
        if (inputNumericField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputNumericField = null;
        }
        inputNumericField.setText(text);
    }

    public final void enableClearInput(boolean enable) {
        InputNumericField inputNumericField = this.mContent;
        if (inputNumericField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputNumericField = null;
        }
        inputNumericField.enableClearInput(enable);
    }

    public final BigDecimal getValue() {
        InputNumericField inputNumericField = this.mContent;
        if (inputNumericField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputNumericField = null;
        }
        return inputNumericField.getValue();
    }

    public final BigDecimal getValueNullable() {
        InputNumericField inputNumericField = this.mContent;
        if (inputNumericField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputNumericField = null;
        }
        return inputNumericField.getValueNullable();
    }

    public final void setValue(BigDecimal value) {
        Intrinsics.checkNotNullParameter(value, "value");
        InputNumericField inputNumericField = this.mContent;
        if (inputNumericField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputNumericField = null;
        }
        inputNumericField.setValue(value);
    }

    public final void beforeTextChanged(Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> callback) {
        InputNumericField inputNumericField = this.mContent;
        if (inputNumericField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputNumericField = null;
        }
        inputNumericField.setBeforeTextChanged(callback);
    }

    public final void onTextChanged(Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> callback) {
        InputNumericField inputNumericField = this.mContent;
        if (inputNumericField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputNumericField = null;
        }
        inputNumericField.setOnTextChanged(callback);
    }

    public final void afterTextChanged(Function1<? super Editable, Unit> callback) {
        InputNumericField inputNumericField = this.mContent;
        if (inputNumericField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputNumericField = null;
        }
        inputNumericField.setAfterTextChanged(callback);
    }

    public final void withDecimals(boolean withDecimals) {
        InputNumericField inputNumericField = this.mContent;
        if (inputNumericField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputNumericField = null;
        }
        InputNumericField.withDecimals$default(inputNumericField, withDecimals, null, 2, null);
    }

    public final void setDecimalDigits(int decimalDigits) {
        InputNumericField inputNumericField = this.mContent;
        if (inputNumericField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputNumericField = null;
        }
        inputNumericField.setDecimalDigits(decimalDigits);
    }

    public final void showSymbol(boolean enable) {
        InputNumericField inputNumericField = this.mContent;
        if (inputNumericField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputNumericField = null;
        }
        inputNumericField.showSymbol(enable);
    }

    public final void setHintText(String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        InputNumericField inputNumericField = this.mContent;
        if (inputNumericField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputNumericField = null;
        }
        inputNumericField.setHintText(hint);
    }

    public final void setInputField(InputNumericField.InputFieldSpec inputBaseField) {
        Intrinsics.checkNotNullParameter(inputBaseField, "inputBaseField");
        InputNumericField inputNumericField = this.mContent;
        if (inputNumericField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputNumericField = null;
        }
        inputNumericField.setInputField(inputBaseField);
    }
}
