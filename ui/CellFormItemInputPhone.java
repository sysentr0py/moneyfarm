package com.moneyfarm.ui;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.moneyfarm.R;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CellFormItemInputPhone.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\n\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0003H\u0014J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016J\u0006\u0010\u0019\u001a\u00020\u0016J\u0010\u0010\u001a\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016J\u0006\u0010\u001b\u001a\u00020\u0016J\u0010\u0010\u001c\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016J+\u0010\u001d\u001a\u00020\u00112#\u0010\u001e\u001a\u001f\u0012\u0013\u0012\u00110 ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001fJ\u0017\u0010$\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0002\u0010'R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/moneyfarm/ui/CellFormItemInputPhone;", "Lcom/moneyfarm/ui/CellFormItem;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "onGetFragment", "Landroidx/fragment/app/Fragment;", "mContent", "Lcom/moneyfarm/ui/FormItemInputPhoneView;", "onViewInflated", "", "getContent", "getInput", "Landroid/widget/EditText;", "getPrefixText", "", "setPrefixText", "text", "getNumberText", "setNumberText", "getText", "setText", "afterTextChanged", "callback", "Lkotlin/Function1;", "Landroid/text/Editable;", "Lkotlin/ParameterName;", "name", "editable", "showKeyboard", "delay", "", "(Ljava/lang/Long;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class CellFormItemInputPhone extends CellFormItem {
    public static final int $stable = 8;
    private FormItemInputPhoneView mContent;

    /* renamed from: onGetFragment */
    public abstract Fragment get$fragment();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItemInputPhone(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItemInputPhone(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItemInputPhone(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.CellFormItem
    protected void onViewInflated(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FormItemInputPhoneView formItemInputPhoneView = new FormItemInputPhoneView(context) { // from class: com.moneyfarm.ui.CellFormItemInputPhone$onViewInflated$1
            @Override // com.moneyfarm.ui.FormItemInputPhoneView
            public Fragment onGetFragment() {
                return this.get$fragment();
            }
        };
        this.mContent = formItemInputPhoneView;
        setContent(formItemInputPhoneView);
    }

    @Override // com.moneyfarm.ui.CellFormItem
    public FormItemInputPhoneView getContent() {
        FormItemInputPhoneView formItemInputPhoneView = this.mContent;
        if (formItemInputPhoneView != null) {
            return formItemInputPhoneView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    @Override // com.moneyfarm.ui.CellFormItem
    public EditText getInput() {
        FormItemInputPhoneView formItemInputPhoneView = this.mContent;
        if (formItemInputPhoneView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputPhoneView = null;
        }
        return formItemInputPhoneView.getInput();
    }

    public final CharSequence getPrefixText() {
        FormItemInputPhoneView formItemInputPhoneView = this.mContent;
        if (formItemInputPhoneView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputPhoneView = null;
        }
        return formItemInputPhoneView.getPrefixText();
    }

    public final void setPrefixText(CharSequence text) {
        FormItemInputPhoneView formItemInputPhoneView = this.mContent;
        if (formItemInputPhoneView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputPhoneView = null;
        }
        formItemInputPhoneView.setPrefixText(text);
    }

    public final CharSequence getNumberText() {
        FormItemInputPhoneView formItemInputPhoneView = this.mContent;
        if (formItemInputPhoneView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputPhoneView = null;
        }
        return formItemInputPhoneView.getNumberText();
    }

    public final void setNumberText(CharSequence text) {
        FormItemInputPhoneView formItemInputPhoneView = this.mContent;
        if (formItemInputPhoneView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputPhoneView = null;
        }
        formItemInputPhoneView.setNumberText(text);
    }

    public final CharSequence getText() {
        FormItemInputPhoneView formItemInputPhoneView = this.mContent;
        if (formItemInputPhoneView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputPhoneView = null;
        }
        return formItemInputPhoneView.getText();
    }

    public final void setText(CharSequence text) {
        FormItemInputPhoneView formItemInputPhoneView = this.mContent;
        if (formItemInputPhoneView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputPhoneView = null;
        }
        formItemInputPhoneView.setText(text);
    }

    public final void afterTextChanged(Function1<? super Editable, Unit> callback) {
        FormItemInputPhoneView formItemInputPhoneView = this.mContent;
        if (formItemInputPhoneView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputPhoneView = null;
        }
        formItemInputPhoneView.afterTextChanged(callback);
    }

    @Override // com.moneyfarm.ui.CellFormItem
    public void showKeyboard(Long delay) {
        FormItemInputPhoneView formItemInputPhoneView = this.mContent;
        if (formItemInputPhoneView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemInputPhoneView = null;
        }
        ((InputTextField) formItemInputPhoneView.findViewById(R.id.number)).showKeyboard(delay);
    }
}
