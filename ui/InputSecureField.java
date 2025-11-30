package com.moneyfarm.ui;

import android.content.Context;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InputSecureField.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u001a\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\rH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/ui/InputSecureField;", "Lcom/moneyfarm/ui/InputBaseField;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mSecure", "", "onViewInflated", "", "setSecure", "secure", "showKeyboard", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class InputSecureField extends InputBaseField {
    public static final int $stable = 8;
    private boolean mSecure;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputSecureField(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mSecure = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputSecureField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mSecure = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputSecureField(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mSecure = true;
    }

    @Override // com.moneyfarm.ui.InputBaseField
    protected void onViewInflated() {
        onStateIconClick(new View.OnClickListener() { // from class: com.moneyfarm.ui.InputSecureField$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InputSecureField.onViewInflated$lambda$0(InputSecureField.this, view);
            }
        });
        getInput().setInputType(524416);
        setSecure$default(this, true, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewInflated$lambda$0(InputSecureField inputSecureField, View view) {
        inputSecureField.setSecure(!inputSecureField.mSecure, true);
    }

    static /* synthetic */ void setSecure$default(InputSecureField inputSecureField, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        inputSecureField.setSecure(z, z2);
    }

    private final void setSecure(boolean secure, boolean showKeyboard) {
        this.mSecure = secure;
        if (secure) {
            InputBaseField.setStateIcon$default(this, HugeIcons.INSTANCE.getIcon("view"), 0, 2, null);
            getInput().setTransformationMethod(new PasswordTransformationMethod());
        } else {
            InputBaseField.setStateIcon$default(this, HugeIcons.INSTANCE.getIcon("view-off-slash"), 0, 2, null);
            getInput().setTransformationMethod(null);
        }
        getInput().setSelection(getInput().length());
        if (showKeyboard) {
            InputBaseField.showKeyboard$default(this, null, 1, null);
        }
    }
}
