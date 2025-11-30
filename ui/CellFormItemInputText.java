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

/* compiled from: CellFormItemInputText.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0014J\b\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0010\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u000e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bJj\u0010\u001c\u001a\u00020\u000f2b\u0010\u001d\u001a^\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001eJj\u0010%\u001a\u00020\u000f2b\u0010\u001d\u001a^\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001eJ+\u0010&\u001a\u00020\u000f2#\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u000f\u0018\u00010'J\u000e\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u001bJ\u0012\u0010+\u001a\u00020\u000f2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/moneyfarm/ui/CellFormItemInputText;", "Lcom/moneyfarm/ui/CellFormItem;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/FormItemInputTextView;", "onViewInflated", "", "getContent", "getInput", "Landroid/widget/EditText;", "getText", "Landroid/text/Editable;", "setText", "text", "", "setHintText", "enableClearInput", "enable", "", "beforeTextChanged", "callback", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "charSequence", "i", "i1", "i2", "onTextChanged", "afterTextChanged", "Lkotlin/Function1;", "editable", "invokeTextChangedCallbacks", "invoke", "setOnFocusChangeListener", "l", "Landroid/view/View$OnFocusChangeListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class CellFormItemInputText extends CellFormItem {
    public static final int $stable = 8;
    private FormItemInputTextView mContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItemInputText(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItemInputText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItemInputText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.CellFormItem
    protected void onViewInflated(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FormItemInputTextView formItemInputTextView = new FormItemInputTextView(context);
        this.mContent = formItemInputTextView;
        formItemInputTextView.setId(R.id.form_item_input_text_view);
        FormItemInputTextView formItemInputTextView2 = this.mContent;
        if (formItemInputTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputTextView2 = null;
        }
        setContent(formItemInputTextView2);
    }

    @Override // com.moneyfarm.ui.CellFormItem
    public FormItemInputTextView getContent() {
        FormItemInputTextView formItemInputTextView = this.mContent;
        if (formItemInputTextView != null) {
            return formItemInputTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    @Override // com.moneyfarm.ui.CellFormItem
    public EditText getInput() {
        FormItemInputTextView formItemInputTextView = this.mContent;
        if (formItemInputTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputTextView = null;
        }
        return formItemInputTextView.getInput();
    }

    public final Editable getText() {
        FormItemInputTextView formItemInputTextView = this.mContent;
        if (formItemInputTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputTextView = null;
        }
        return formItemInputTextView.getText();
    }

    public final void setText(CharSequence text) {
        FormItemInputTextView formItemInputTextView = this.mContent;
        if (formItemInputTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputTextView = null;
        }
        formItemInputTextView.setText(text);
    }

    public final void setHintText(CharSequence text) {
        FormItemInputTextView formItemInputTextView = this.mContent;
        if (formItemInputTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputTextView = null;
        }
        formItemInputTextView.setHintText(text);
    }

    public final void enableClearInput(boolean enable) {
        FormItemInputTextView formItemInputTextView = this.mContent;
        if (formItemInputTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputTextView = null;
        }
        formItemInputTextView.enableClearInput(enable);
    }

    public final void beforeTextChanged(Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> callback) {
        FormItemInputTextView formItemInputTextView = this.mContent;
        if (formItemInputTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputTextView = null;
        }
        formItemInputTextView.beforeTextChanged(callback);
    }

    public final void onTextChanged(Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> callback) {
        FormItemInputTextView formItemInputTextView = this.mContent;
        if (formItemInputTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputTextView = null;
        }
        formItemInputTextView.onTextChanged(callback);
    }

    public final void afterTextChanged(Function1<? super Editable, Unit> callback) {
        FormItemInputTextView formItemInputTextView = this.mContent;
        if (formItemInputTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputTextView = null;
        }
        formItemInputTextView.afterTextChanged(callback);
    }

    public final void invokeTextChangedCallbacks(boolean invoke) {
        FormItemInputTextView formItemInputTextView = this.mContent;
        if (formItemInputTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputTextView = null;
        }
        formItemInputTextView.invokeTextChangedCallbacks(invoke);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener l) {
        FormItemInputTextView formItemInputTextView = this.mContent;
        if (formItemInputTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputTextView = null;
        }
        formItemInputTextView.setOnFocusChangeListener(l);
    }
}
