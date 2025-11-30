package com.moneyfarm.ui;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FormItemInputSecureView.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJj\u0010\u001c\u001a\u00020\u000f2b\u0010\u001d\u001a^\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001eJj\u0010%\u001a\u00020\u000f2b\u0010\u001d\u001a^\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001eJ+\u0010&\u001a\u00020\u000f2#\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u000f\u0018\u00010'J\u0012\u0010)\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/moneyfarm/ui/FormItemInputSecureView;", "Lcom/moneyfarm/ui/FormItemView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/InputSecureField;", "onViewInflated", "", "setContent", "view", "Landroid/view/View;", "getContent", "getInput", "Landroid/widget/EditText;", "getText", "Landroid/text/Editable;", "setText", "text", "", "setHintText", "beforeTextChanged", "callback", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "charSequence", "i", "i1", "i2", "onTextChanged", "afterTextChanged", "Lkotlin/Function1;", "editable", "setOnFocusChangeListener", "l", "Landroid/view/View$OnFocusChangeListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class FormItemInputSecureView extends FormItemView {
    public static final int $stable = 8;
    private InputSecureField mContent;

    @Override // com.moneyfarm.ui.FormItemView
    public void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormItemInputSecureView(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormItemInputSecureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormItemInputSecureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.FormItemView
    protected void onViewInflated() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InputSecureField inputSecureField = new InputSecureField(context);
        this.mContent = inputSecureField;
        inputSecureField.setId(R.id.input_secure_field);
        InputSecureField inputSecureField2 = this.mContent;
        if (inputSecureField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputSecureField2 = null;
        }
        super.setContent(inputSecureField2);
    }

    @Override // com.moneyfarm.ui.FormItemView
    public InputSecureField getContent() {
        InputSecureField inputSecureField = this.mContent;
        if (inputSecureField != null) {
            return inputSecureField;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public final EditText getInput() {
        InputSecureField inputSecureField = this.mContent;
        if (inputSecureField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputSecureField = null;
        }
        return inputSecureField.getInput();
    }

    public final Editable getText() {
        InputSecureField inputSecureField = this.mContent;
        if (inputSecureField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputSecureField = null;
        }
        return inputSecureField.getText();
    }

    public final void setText(CharSequence text) {
        InputSecureField inputSecureField = this.mContent;
        if (inputSecureField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputSecureField = null;
        }
        inputSecureField.setText(text);
    }

    public final void setHintText(CharSequence text) {
        InputSecureField inputSecureField = this.mContent;
        if (inputSecureField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputSecureField = null;
        }
        inputSecureField.setHintText(text);
    }

    public final void beforeTextChanged(Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> callback) {
        InputSecureField inputSecureField = this.mContent;
        if (inputSecureField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputSecureField = null;
        }
        inputSecureField.setBeforeTextChanged(callback);
    }

    public final void onTextChanged(Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> callback) {
        InputSecureField inputSecureField = this.mContent;
        if (inputSecureField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputSecureField = null;
        }
        inputSecureField.setOnTextChanged(callback);
    }

    public final void afterTextChanged(Function1<? super Editable, Unit> callback) {
        InputSecureField inputSecureField = this.mContent;
        if (inputSecureField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputSecureField = null;
        }
        inputSecureField.setAfterTextChanged(callback);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener l) {
        InputSecureField inputSecureField = this.mContent;
        if (inputSecureField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputSecureField = null;
        }
        inputSecureField.setOnFocusChangeListener(l);
    }
}
