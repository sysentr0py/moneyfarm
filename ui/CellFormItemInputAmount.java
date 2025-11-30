package com.moneyfarm.ui;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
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

/* compiled from: CellFormItemInputAmount.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0014J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aJ\u000e\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001aJj\u0010\u001e\u001a\u00020\r2b\u0010\u001f\u001a^\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\r\u0018\u00010 Jj\u0010'\u001a\u00020\r2b\u0010\u001f\u001a^\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\r\u0018\u00010 J+\u0010(\u001a\u00020\r2#\u0010\u001f\u001a\u001f\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(*\u0012\u0004\u0012\u00020\r\u0018\u00010)J\u000e\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u0007J\u000e\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020/J\u000e\u00100\u001a\u00020\r2\u0006\u00101\u001a\u000202R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/moneyfarm/ui/CellFormItemInputAmount;", "Lcom/moneyfarm/ui/CellFormItem;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/FormItemInputNumericView;", "onViewInflated", "", "getContent", "getInput", "Landroid/widget/EditText;", "getText", "Landroid/text/Editable;", "setText", "text", "", "enableClearInput", "enable", "", "getValue", "Ljava/math/BigDecimal;", "getValueOrNull", "setValue", "value", "beforeTextChanged", "callback", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "charSequence", "i", "i1", "i2", "onTextChanged", "afterTextChanged", "Lkotlin/Function1;", "editable", "setDecimalDigits", "decimalDigits", "setHintText", "hint", "", "setInput", "inputBaseField", "Lcom/moneyfarm/ui/InputNumericField$InputFieldSpec;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class CellFormItemInputAmount extends CellFormItem {
    public static final int $stable = 8;
    private FormItemInputNumericView mContent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CellFormItemInputAmount(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CellFormItemInputAmount(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItemInputAmount(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CellFormItemInputAmount(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.moneyfarm.ui.CellFormItem
    protected void onViewInflated(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FormItemInputNumericView formItemInputNumericView = new FormItemInputNumericView(context, null, 0, 6, null);
        this.mContent = formItemInputNumericView;
        formItemInputNumericView.setId(R.id.form_item_input_amount_view);
        FormItemInputNumericView formItemInputNumericView2 = this.mContent;
        if (formItemInputNumericView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputNumericView2 = null;
        }
        setContent(formItemInputNumericView2);
    }

    @Override // com.moneyfarm.ui.CellFormItem
    public FormItemInputNumericView getContent() {
        FormItemInputNumericView formItemInputNumericView = this.mContent;
        if (formItemInputNumericView != null) {
            return formItemInputNumericView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    @Override // com.moneyfarm.ui.CellFormItem
    public EditText getInput() {
        FormItemInputNumericView formItemInputNumericView = this.mContent;
        if (formItemInputNumericView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputNumericView = null;
        }
        return formItemInputNumericView.getInput();
    }

    public final Editable getText() {
        FormItemInputNumericView formItemInputNumericView = this.mContent;
        if (formItemInputNumericView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputNumericView = null;
        }
        return formItemInputNumericView.getText();
    }

    public final void setText(CharSequence text) {
        FormItemInputNumericView formItemInputNumericView = this.mContent;
        if (formItemInputNumericView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputNumericView = null;
        }
        formItemInputNumericView.setText(text);
    }

    public final void enableClearInput(boolean enable) {
        FormItemInputNumericView formItemInputNumericView = this.mContent;
        if (formItemInputNumericView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputNumericView = null;
        }
        formItemInputNumericView.enableClearInput(enable);
    }

    public final BigDecimal getValue() {
        FormItemInputNumericView formItemInputNumericView = this.mContent;
        if (formItemInputNumericView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputNumericView = null;
        }
        return formItemInputNumericView.getValue();
    }

    public final BigDecimal getValueOrNull() {
        FormItemInputNumericView formItemInputNumericView = this.mContent;
        if (formItemInputNumericView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputNumericView = null;
        }
        return formItemInputNumericView.getValueNullable();
    }

    public final void setValue(BigDecimal value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FormItemInputNumericView formItemInputNumericView = this.mContent;
        if (formItemInputNumericView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputNumericView = null;
        }
        formItemInputNumericView.setValue(value);
    }

    public final void beforeTextChanged(Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> callback) {
        FormItemInputNumericView formItemInputNumericView = this.mContent;
        if (formItemInputNumericView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputNumericView = null;
        }
        formItemInputNumericView.beforeTextChanged(callback);
    }

    public final void onTextChanged(Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> callback) {
        FormItemInputNumericView formItemInputNumericView = this.mContent;
        if (formItemInputNumericView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputNumericView = null;
        }
        formItemInputNumericView.onTextChanged(callback);
    }

    public final void afterTextChanged(Function1<? super Editable, Unit> callback) {
        FormItemInputNumericView formItemInputNumericView = this.mContent;
        if (formItemInputNumericView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputNumericView = null;
        }
        formItemInputNumericView.afterTextChanged(callback);
    }

    public final void setDecimalDigits(int decimalDigits) {
        FormItemInputNumericView formItemInputNumericView = this.mContent;
        if (formItemInputNumericView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputNumericView = null;
        }
        formItemInputNumericView.setDecimalDigits(decimalDigits);
    }

    public final void setHintText(String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        FormItemInputNumericView formItemInputNumericView = this.mContent;
        if (formItemInputNumericView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputNumericView = null;
        }
        formItemInputNumericView.setHintText(hint);
    }

    public final void setInput(InputNumericField.InputFieldSpec inputBaseField) {
        Intrinsics.checkNotNullParameter(inputBaseField, "inputBaseField");
        FormItemInputNumericView formItemInputNumericView = this.mContent;
        if (formItemInputNumericView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputNumericView = null;
        }
        formItemInputNumericView.setInputField(inputBaseField);
    }
}
