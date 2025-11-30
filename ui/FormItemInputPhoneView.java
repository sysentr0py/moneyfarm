package com.moneyfarm.ui;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FormItemInputPhoneView.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\n\u0010\f\u001a\u0004\u0018\u00010\rH&J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000fH\u0016J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019J\u0006\u0010\u001c\u001a\u00020\u0019J\u0010\u0010\u001d\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019J\u0006\u0010\u001e\u001a\u00020\u0019J\u0010\u0010\u001f\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019J+\u0010 \u001a\u00020\u00112#\u0010!\u001a\u001f\u0012\u0013\u0012\u00110#¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u0011\u0018\u00010\"R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/moneyfarm/ui/FormItemInputPhoneView;", "Lcom/moneyfarm/ui/FormItemView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "onGetFragment", "Landroidx/fragment/app/Fragment;", "mContent", "Lcom/moneyfarm/ui/InputPhone;", "onViewInflated", "", "setContent", "view", "Landroid/view/View;", "getContent", "getInput", "Landroid/widget/EditText;", "getPrefixText", "", "setPrefixText", "text", "getNumberText", "setNumberText", "getText", "setText", "afterTextChanged", "callback", "Lkotlin/Function1;", "Landroid/text/Editable;", "Lkotlin/ParameterName;", "name", "editable", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class FormItemInputPhoneView extends FormItemView {
    public static final int $stable = 8;
    private InputPhone mContent;

    public abstract Fragment onGetFragment();

    @Override // com.moneyfarm.ui.FormItemView
    public void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormItemInputPhoneView(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormItemInputPhoneView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormItemInputPhoneView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.FormItemView
    protected void onViewInflated() {
        final Context context = getContext();
        InputPhone inputPhone = new InputPhone(context) { // from class: com.moneyfarm.ui.FormItemInputPhoneView$onViewInflated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNull(context);
            }

            @Override // com.moneyfarm.ui.InputPhone
            public Fragment onGetFragment() {
                return FormItemInputPhoneView.this.onGetFragment();
            }
        };
        this.mContent = inputPhone;
        super.setContent(inputPhone);
    }

    @Override // com.moneyfarm.ui.FormItemView
    public InputPhone getContent() {
        InputPhone inputPhone = this.mContent;
        if (inputPhone != null) {
            return inputPhone;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public final EditText getInput() {
        InputPhone inputPhone = this.mContent;
        if (inputPhone == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputPhone = null;
        }
        return inputPhone.getInput();
    }

    public final CharSequence getPrefixText() {
        InputPhone inputPhone = this.mContent;
        if (inputPhone == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputPhone = null;
        }
        return inputPhone.getPrefixText();
    }

    public final void setPrefixText(CharSequence text) {
        InputPhone inputPhone = this.mContent;
        if (inputPhone == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputPhone = null;
        }
        inputPhone.setPrefixText(text);
    }

    public final CharSequence getNumberText() {
        InputPhone inputPhone = this.mContent;
        if (inputPhone == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputPhone = null;
        }
        return inputPhone.getNumberText();
    }

    public final void setNumberText(CharSequence text) {
        InputPhone inputPhone = this.mContent;
        if (inputPhone == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputPhone = null;
        }
        inputPhone.setNumberText(text);
    }

    public final CharSequence getText() {
        InputPhone inputPhone = this.mContent;
        if (inputPhone == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputPhone = null;
        }
        return inputPhone.getText();
    }

    public final void setText(CharSequence text) {
        InputPhone inputPhone = this.mContent;
        if (inputPhone == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputPhone = null;
        }
        inputPhone.setText(text);
    }

    public final void afterTextChanged(Function1<? super Editable, Unit> callback) {
        InputPhone inputPhone = this.mContent;
        if (inputPhone == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            inputPhone = null;
        }
        inputPhone.afterTextChanged(callback);
    }
}
