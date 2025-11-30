package com.moneyfarm.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.databinding.UiComponentInputFieldBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.ChevronView;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import defpackage.isNotAttached;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InputBaseField.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010<\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\rJ\u0010\u0010=\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\rH\u0016J\b\u0010?\u001a\u00020\u0011H\u0002J\b\u0010@\u001a\u00020\u0011H\u0002J\b\u0010A\u001a\u00020\u0011H\u0014J\b\u0010B\u001a\u00020\u0011H\u0014J\u0006\u0010C\u001a\u00020)J\u0010\u0010D\u001a\u00020\u00112\b\u0010E\u001a\u0004\u0018\u00010\u0018J\u0010\u0010F\u001a\u00020\u00112\b\u0010G\u001a\u0004\u0018\u00010\u0018J\u0006\u0010H\u001a\u00020\u0018J\u0010\u0010I\u001a\u00020\u00112\b\u0010J\u001a\u0004\u0018\u00010KJ\u0010\u0010L\u001a\u00020\u00112\b\u0010M\u001a\u0004\u0018\u00010\u0018J\u001c\u0010N\u001a\u00020\u00112\b\u0010J\u001a\u0004\u0018\u00010K2\b\b\u0002\u0010O\u001a\u00020\u0007H\u0004J\u0012\u0010P\u001a\u00020\u00112\b\u0010Q\u001a\u0004\u0018\u00010RH\u0004J\b\u0010S\u001a\u00020\u0011H\u0002J\u0010\u0010S\u001a\u00020\u00112\u0006\u0010T\u001a\u00020\rH\u0002J\b\u0010U\u001a\u00020\u0011H\u0016J\u000e\u0010V\u001a\u00020\u00112\u0006\u0010W\u001a\u00020\rJ\u0017\u0010X\u001a\u00020\u00112\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010Z¢\u0006\u0002\u0010[J\u000e\u0010>\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\rJ/\u0010\\\u001a\u00020\u00112\n\b\u0003\u0010]\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010^\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010_\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010`J\u0012\u0010a\u001a\u00020\u00112\b\u0010b\u001a\u0004\u0018\u000107H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015Rv\u0010\u0016\u001a^\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"Rv\u0010#\u001a^\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R7\u0010'\u001a\u001f\u0012\u0013\u0012\u00110)¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u0011\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0012\u00103\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u00104\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u00105\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00108\u001a\u0002098F¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006c"}, d2 = {"Lcom/moneyfarm/ui/InputBaseField;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentInputFieldBinding;", "mError", "", "mClearInputEnabled", "onEditorEnter", "Lkotlin/Function0;", "", "getOnEditorEnter", "()Lkotlin/jvm/functions/Function0;", "setOnEditorEnter", "(Lkotlin/jvm/functions/Function0;)V", "beforeTextChanged", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", "name", "s", "start", MediaCallbackResultReceiver.KEY_COUNT, "after", "getBeforeTextChanged", "()Lkotlin/jvm/functions/Function4;", "setBeforeTextChanged", "(Lkotlin/jvm/functions/Function4;)V", "onTextChanged", "before", "getOnTextChanged", "setOnTextChanged", "afterTextChanged", "Lkotlin/Function1;", "Landroid/text/Editable;", "getAfterTextChanged", "()Lkotlin/jvm/functions/Function1;", "setAfterTextChanged", "(Lkotlin/jvm/functions/Function1;)V", "invokeTextChangedCallbacks", "getInvokeTextChangedCallbacks", "()Z", "setInvokeTextChangedCallbacks", "(Z)V", "mErrorBackgroundResource", "mFocusBackgroundResource", "mNormalBackgroundResource", "mExternalOnFocusChangeListener", "Landroid/view/View$OnFocusChangeListener;", "input", "Landroid/widget/EditText;", "getInput", "()Landroid/widget/EditText;", "elevate", "enableClearInput", "enable", "checkStateVisibility", "inflateView", "onViewInflated", "onClick", "getText", "setText", "text", "setHintText", "hint", "getHintText", "setIcon", "icon", "Lcom/moneyfarm/ds/IconInterface;", "setSymbolLeft", "txt", "setStateIcon", "iconPaddingDp", "onStateIconClick", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "checkBG", "focused", "clearFocus", "setError", "error", "showKeyboard", "delay", "", "(Ljava/lang/Long;)V", "setBackgroundResources", "errorBackgroundResource", "normalBackgroundResource", "focusBackgroundResource", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setOnFocusChangeListener", "l", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class InputBaseField extends CardView {
    public static final int $stable = 8;
    private Function1<? super Editable, Unit> afterTextChanged;
    private Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> beforeTextChanged;
    private UiComponentInputFieldBinding binding;
    private boolean invokeTextChangedCallbacks;
    private boolean mClearInputEnabled;
    private boolean mError;
    private int mErrorBackgroundResource;
    private View.OnFocusChangeListener mExternalOnFocusChangeListener;
    private int mFocusBackgroundResource;
    private int mNormalBackgroundResource;
    private Function0<Unit> onEditorEnter;
    private Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> onTextChanged;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InputBaseField(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InputBaseField(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    protected void onViewInflated() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputBaseField(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.invokeTextChangedCallbacks = true;
        this.mErrorBackgroundResource = R.drawable.simple_input_error;
        this.mFocusBackgroundResource = R.drawable.simple_input_focused;
        this.mNormalBackgroundResource = R.drawable.simple_input;
        inflateView();
        setRadius(getResources().getDimension(R.dimen.CardCornerRadius));
        elevate(false);
        checkBG();
        UiComponentInputFieldBinding uiComponentInputFieldBinding = this.binding;
        UiComponentInputFieldBinding uiComponentInputFieldBinding2 = null;
        if (uiComponentInputFieldBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding = null;
        }
        uiComponentInputFieldBinding.input.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.moneyfarm.ui.InputBaseField$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                InputBaseField._init_$lambda$0(InputBaseField.this, view, z);
            }
        });
        UiComponentInputFieldBinding uiComponentInputFieldBinding3 = this.binding;
        if (uiComponentInputFieldBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding3 = null;
        }
        uiComponentInputFieldBinding3.input.addTextChangedListener(new TextWatcher() { // from class: com.moneyfarm.ui.InputBaseField.2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i1, int i22) {
                Function4<CharSequence, Integer, Integer, Integer, Unit> beforeTextChanged;
                Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                if (!InputBaseField.this.getInvokeTextChangedCallbacks() || (beforeTextChanged = InputBaseField.this.getBeforeTextChanged()) == null) {
                    return;
                }
                beforeTextChanged.invoke(charSequence, Integer.valueOf(i2), Integer.valueOf(i1), Integer.valueOf(i22));
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i1, int i22) {
                Function4<CharSequence, Integer, Integer, Integer, Unit> onTextChanged;
                Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                if (InputBaseField.this.getInvokeTextChangedCallbacks() && (onTextChanged = InputBaseField.this.getOnTextChanged()) != null) {
                    onTextChanged.invoke(charSequence, Integer.valueOf(i2), Integer.valueOf(i1), Integer.valueOf(i22));
                }
                InputBaseField.this.checkStateVisibility();
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                Function1<Editable, Unit> afterTextChanged;
                Intrinsics.checkNotNullParameter(editable, "editable");
                if (InputBaseField.this.getInvokeTextChangedCallbacks() && (afterTextChanged = InputBaseField.this.getAfterTextChanged()) != null) {
                    afterTextChanged.invoke(editable);
                }
                if (!InputBaseField.this.mError) {
                    InputBaseField.this.checkBG();
                } else {
                    InputBaseField.this.setError(true);
                }
            }
        });
        ViewUtils.Companion companion = ViewUtils.INSTANCE;
        UiComponentInputFieldBinding uiComponentInputFieldBinding4 = this.binding;
        if (uiComponentInputFieldBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentInputFieldBinding2 = uiComponentInputFieldBinding4;
        }
        companion.setOnEditorEnterListener(uiComponentInputFieldBinding2.input, new ViewUtils.SimpleCallback() { // from class: com.moneyfarm.ui.InputBaseField.3
            @Override // com.moneyfarm.core.utils.ViewUtils.SimpleCallback
            public void onCallback() {
                Function0<Unit> onEditorEnter = InputBaseField.this.getOnEditorEnter();
                if (onEditorEnter != null) {
                    onEditorEnter.invoke();
                }
            }
        });
        setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.InputBaseField$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InputBaseField.this.onClick();
            }
        });
    }

    public /* synthetic */ InputBaseField(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final Function0<Unit> getOnEditorEnter() {
        return this.onEditorEnter;
    }

    public final void setOnEditorEnter(Function0<Unit> function0) {
        this.onEditorEnter = function0;
    }

    public final Function4<CharSequence, Integer, Integer, Integer, Unit> getBeforeTextChanged() {
        return this.beforeTextChanged;
    }

    public final void setBeforeTextChanged(Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> function4) {
        this.beforeTextChanged = function4;
    }

    public final Function4<CharSequence, Integer, Integer, Integer, Unit> getOnTextChanged() {
        return this.onTextChanged;
    }

    public final void setOnTextChanged(Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> function4) {
        this.onTextChanged = function4;
    }

    public final Function1<Editable, Unit> getAfterTextChanged() {
        return this.afterTextChanged;
    }

    public final void setAfterTextChanged(Function1<? super Editable, Unit> function1) {
        this.afterTextChanged = function1;
    }

    public final boolean getInvokeTextChangedCallbacks() {
        return this.invokeTextChangedCallbacks;
    }

    public final void setInvokeTextChangedCallbacks(boolean z) {
        this.invokeTextChangedCallbacks = z;
    }

    public final EditText getInput() {
        UiComponentInputFieldBinding uiComponentInputFieldBinding = this.binding;
        if (uiComponentInputFieldBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding = null;
        }
        EditText input = uiComponentInputFieldBinding.input;
        Intrinsics.checkNotNullExpressionValue(input, "input");
        return input;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(InputBaseField inputBaseField, View view, boolean z) {
        if (!z) {
            CommonUtils.Companion companion = CommonUtils.INSTANCE;
            UiComponentInputFieldBinding uiComponentInputFieldBinding = inputBaseField.binding;
            if (uiComponentInputFieldBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentInputFieldBinding = null;
            }
            companion.closeKeyboard(uiComponentInputFieldBinding.input);
        }
        if (inputBaseField.mError) {
            inputBaseField.setError(true);
        } else {
            inputBaseField.checkBG(z);
        }
        View.OnFocusChangeListener onFocusChangeListener = inputBaseField.mExternalOnFocusChangeListener;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z);
        }
    }

    public final InputBaseField elevate(boolean elevate) {
        DSExtensionsKt.elevate(this, elevate);
        return this;
    }

    public void enableClearInput(boolean enable) {
        this.mClearInputEnabled = enable;
        UiComponentInputFieldBinding uiComponentInputFieldBinding = null;
        if (enable) {
            setStateIcon(HugeIcons.INSTANCE.getIcon("cancel-01"), 4);
            UiComponentInputFieldBinding uiComponentInputFieldBinding2 = this.binding;
            if (uiComponentInputFieldBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                uiComponentInputFieldBinding = uiComponentInputFieldBinding2;
            }
            uiComponentInputFieldBinding.state.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.InputBaseField$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InputBaseField.enableClearInput$lambda$2(InputBaseField.this, view);
                }
            });
            checkStateVisibility();
            return;
        }
        setStateIcon$default(this, null, 0, 2, null);
        UiComponentInputFieldBinding uiComponentInputFieldBinding3 = this.binding;
        if (uiComponentInputFieldBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding3 = null;
        }
        uiComponentInputFieldBinding3.state.setOnClickListener(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enableClearInput$lambda$2(InputBaseField inputBaseField, View view) {
        UiComponentInputFieldBinding uiComponentInputFieldBinding = inputBaseField.binding;
        if (uiComponentInputFieldBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding = null;
        }
        uiComponentInputFieldBinding.input.setText((CharSequence) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkStateVisibility() {
        if (this.mClearInputEnabled) {
            UiComponentInputFieldBinding uiComponentInputFieldBinding = this.binding;
            UiComponentInputFieldBinding uiComponentInputFieldBinding2 = null;
            if (uiComponentInputFieldBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentInputFieldBinding = null;
            }
            if (uiComponentInputFieldBinding.state.getVisibility() != 8) {
                UiComponentInputFieldBinding uiComponentInputFieldBinding3 = this.binding;
                if (uiComponentInputFieldBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    uiComponentInputFieldBinding2 = uiComponentInputFieldBinding3;
                }
                uiComponentInputFieldBinding2.state.setVisibility(getText().length() == 0 ? 4 : 0);
            }
        }
    }

    private final void inflateView() {
        UiComponentInputFieldBinding inflate = UiComponentInputFieldBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        onViewInflated();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onClick() {
        UiComponentInputFieldBinding uiComponentInputFieldBinding = this.binding;
        UiComponentInputFieldBinding uiComponentInputFieldBinding2 = null;
        if (uiComponentInputFieldBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding = null;
        }
        if (uiComponentInputFieldBinding.input.isEnabled()) {
            CommonUtils.Companion companion = CommonUtils.INSTANCE;
            UiComponentInputFieldBinding uiComponentInputFieldBinding3 = this.binding;
            if (uiComponentInputFieldBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                uiComponentInputFieldBinding2 = uiComponentInputFieldBinding3;
            }
            companion.showKeyboard(uiComponentInputFieldBinding2.input, 0L);
        }
    }

    public final Editable getText() {
        UiComponentInputFieldBinding uiComponentInputFieldBinding = this.binding;
        if (uiComponentInputFieldBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding = null;
        }
        Editable text = uiComponentInputFieldBinding.input.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final void setText(CharSequence text) {
        UiComponentInputFieldBinding uiComponentInputFieldBinding = this.binding;
        UiComponentInputFieldBinding uiComponentInputFieldBinding2 = null;
        if (uiComponentInputFieldBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding = null;
        }
        uiComponentInputFieldBinding.input.setText(text);
        UiComponentInputFieldBinding uiComponentInputFieldBinding3 = this.binding;
        if (uiComponentInputFieldBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding3 = null;
        }
        EditText editText = uiComponentInputFieldBinding3.input;
        UiComponentInputFieldBinding uiComponentInputFieldBinding4 = this.binding;
        if (uiComponentInputFieldBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentInputFieldBinding2 = uiComponentInputFieldBinding4;
        }
        editText.setSelection(uiComponentInputFieldBinding2.input.length());
        postDelayed(new Runnable() { // from class: com.moneyfarm.ui.InputBaseField$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                InputBaseField.this.checkBG();
            }
        }, 100L);
    }

    public final void setHintText(CharSequence hint) {
        UiComponentInputFieldBinding uiComponentInputFieldBinding = this.binding;
        if (uiComponentInputFieldBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding = null;
        }
        uiComponentInputFieldBinding.input.setHint(hint);
    }

    public final CharSequence getHintText() {
        UiComponentInputFieldBinding uiComponentInputFieldBinding = this.binding;
        if (uiComponentInputFieldBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding = null;
        }
        CharSequence hint = uiComponentInputFieldBinding.input.getHint();
        Intrinsics.checkNotNullExpressionValue(hint, "getHint(...)");
        return hint;
    }

    public final void setIcon(IconInterface icon) {
        IconInterface iconInterface;
        Drawable drawable;
        UiComponentInputFieldBinding uiComponentInputFieldBinding = this.binding;
        if (uiComponentInputFieldBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding = null;
        }
        ImageView imageView = uiComponentInputFieldBinding.icon;
        if (icon != null) {
            UiComponentInputFieldBinding uiComponentInputFieldBinding2 = this.binding;
            if (uiComponentInputFieldBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentInputFieldBinding2 = null;
            }
            Context context = uiComponentInputFieldBinding2.state.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iconInterface = icon;
            drawable = IconInterface.drawable$default(iconInterface, context, 20, 0, com.moneyfarm.designSystem.R.color.InterfaceNeutralRegular, 4, null);
        } else {
            iconInterface = icon;
            drawable = null;
        }
        imageView.setImageDrawable(drawable);
        UiComponentInputFieldBinding uiComponentInputFieldBinding3 = this.binding;
        if (uiComponentInputFieldBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding3 = null;
        }
        uiComponentInputFieldBinding3.icon.setVisibility(iconInterface != null ? 0 : 8);
        UiComponentInputFieldBinding uiComponentInputFieldBinding4 = this.binding;
        if (uiComponentInputFieldBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding4 = null;
        }
        TextView symbolLeft = uiComponentInputFieldBinding4.symbolLeft;
        Intrinsics.checkNotNullExpressionValue(symbolLeft, "symbolLeft");
        DSExtensionsKt.setTextAndHideIfEmpty(symbolLeft, (CharSequence) null);
    }

    public final void setSymbolLeft(CharSequence txt) {
        UiComponentInputFieldBinding uiComponentInputFieldBinding = this.binding;
        UiComponentInputFieldBinding uiComponentInputFieldBinding2 = null;
        if (uiComponentInputFieldBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding = null;
        }
        TextView symbolLeft = uiComponentInputFieldBinding.symbolLeft;
        Intrinsics.checkNotNullExpressionValue(symbolLeft, "symbolLeft");
        DSExtensionsKt.setTextAndHideIfEmpty(symbolLeft, txt);
        UiComponentInputFieldBinding uiComponentInputFieldBinding3 = this.binding;
        if (uiComponentInputFieldBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentInputFieldBinding2 = uiComponentInputFieldBinding3;
        }
        ImageView icon = uiComponentInputFieldBinding2.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        isNotAttached.setImageResourceAndHideIfEmpty(icon, 0);
    }

    public static /* synthetic */ void setStateIcon$default(InputBaseField inputBaseField, IconInterface iconInterface, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setStateIcon");
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        inputBaseField.setStateIcon(iconInterface, i);
    }

    protected final void setStateIcon(IconInterface icon, int iconPaddingDp) {
        Drawable drawable;
        UiComponentInputFieldBinding uiComponentInputFieldBinding = this.binding;
        UiComponentInputFieldBinding uiComponentInputFieldBinding2 = null;
        if (uiComponentInputFieldBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding = null;
        }
        ChevronView chevronView = uiComponentInputFieldBinding.state;
        if (icon != null) {
            UiComponentInputFieldBinding uiComponentInputFieldBinding3 = this.binding;
            if (uiComponentInputFieldBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentInputFieldBinding3 = null;
            }
            Context context = uiComponentInputFieldBinding3.state.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            drawable = icon.drawable(context, 20, iconPaddingDp, com.moneyfarm.designSystem.R.color.InterfaceNeutralRegular);
        } else {
            drawable = null;
        }
        chevronView.setImageDrawable(drawable);
        UiComponentInputFieldBinding uiComponentInputFieldBinding4 = this.binding;
        if (uiComponentInputFieldBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentInputFieldBinding2 = uiComponentInputFieldBinding4;
        }
        uiComponentInputFieldBinding2.state.setVisibility(icon != null ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void onStateIconClick(View.OnClickListener listener) {
        CustomizationUtils.Companion companion = CustomizationUtils.INSTANCE;
        UiComponentInputFieldBinding uiComponentInputFieldBinding = this.binding;
        UiComponentInputFieldBinding uiComponentInputFieldBinding2 = null;
        if (uiComponentInputFieldBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding = null;
        }
        companion.setAlphaSelector(uiComponentInputFieldBinding.state);
        UiComponentInputFieldBinding uiComponentInputFieldBinding3 = this.binding;
        if (uiComponentInputFieldBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentInputFieldBinding2 = uiComponentInputFieldBinding3;
        }
        uiComponentInputFieldBinding2.state.setOnClickListener(listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkBG() {
        checkBG(hasFocus());
    }

    private final void checkBG(boolean focused) {
        int i;
        if (this.mError) {
            i = this.mErrorBackgroundResource;
        } else if (focused) {
            i = this.mFocusBackgroundResource;
        } else {
            i = this.mNormalBackgroundResource;
        }
        setBackgroundResource(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        super.clearFocus();
        checkBG(false);
    }

    public final void setError(boolean error) {
        this.mError = error;
        checkBG(!error && hasFocus());
    }

    public static /* synthetic */ void showKeyboard$default(InputBaseField inputBaseField, Long l, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showKeyboard");
        }
        if ((i & 1) != 0) {
            l = null;
        }
        inputBaseField.showKeyboard(l);
    }

    public final void showKeyboard(Long delay) {
        postDelayed(new Runnable() { // from class: com.moneyfarm.ui.InputBaseField$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                InputBaseField.showKeyboard$lambda$4(InputBaseField.this);
            }
        }, delay != null ? delay.longValue() : 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showKeyboard$lambda$4(InputBaseField inputBaseField) {
        UiComponentInputFieldBinding uiComponentInputFieldBinding = inputBaseField.binding;
        UiComponentInputFieldBinding uiComponentInputFieldBinding2 = null;
        if (uiComponentInputFieldBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding = null;
        }
        uiComponentInputFieldBinding.input.requestFocus();
        CommonUtils.Companion companion = CommonUtils.INSTANCE;
        UiComponentInputFieldBinding uiComponentInputFieldBinding3 = inputBaseField.binding;
        if (uiComponentInputFieldBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentInputFieldBinding2 = uiComponentInputFieldBinding3;
        }
        companion.showKeyboard(uiComponentInputFieldBinding2.input);
    }

    public final void enable(boolean enable) {
        CustomizationUtils.Companion companion = CustomizationUtils.INSTANCE;
        UiComponentInputFieldBinding uiComponentInputFieldBinding = this.binding;
        UiComponentInputFieldBinding uiComponentInputFieldBinding2 = null;
        if (uiComponentInputFieldBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding = null;
        }
        CustomizationUtils.Companion.setEnabled$default(companion, (View) uiComponentInputFieldBinding.input, enable, false, 4, (Object) null);
        UiComponentInputFieldBinding uiComponentInputFieldBinding3 = this.binding;
        if (uiComponentInputFieldBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding3 = null;
        }
        uiComponentInputFieldBinding3.input.setFocusable(enable);
        UiComponentInputFieldBinding uiComponentInputFieldBinding4 = this.binding;
        if (uiComponentInputFieldBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentInputFieldBinding4 = null;
        }
        uiComponentInputFieldBinding4.input.setFocusableInTouchMode(enable);
        if (!enable) {
            setError(false);
            return;
        }
        UiComponentInputFieldBinding uiComponentInputFieldBinding5 = this.binding;
        if (uiComponentInputFieldBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentInputFieldBinding2 = uiComponentInputFieldBinding5;
        }
        uiComponentInputFieldBinding2.input.requestFocus();
    }

    public static /* synthetic */ void setBackgroundResources$default(InputBaseField inputBaseField, Integer num, Integer num2, Integer num3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setBackgroundResources");
        }
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) != 0) {
            num3 = null;
        }
        inputBaseField.setBackgroundResources(num, num2, num3);
    }

    public final void setBackgroundResources(Integer errorBackgroundResource, Integer normalBackgroundResource, Integer focusBackgroundResource) {
        this.mErrorBackgroundResource = errorBackgroundResource != null ? errorBackgroundResource.intValue() : this.mErrorBackgroundResource;
        this.mNormalBackgroundResource = normalBackgroundResource != null ? normalBackgroundResource.intValue() : this.mNormalBackgroundResource;
        this.mFocusBackgroundResource = focusBackgroundResource != null ? focusBackgroundResource.intValue() : this.mFocusBackgroundResource;
        checkBG();
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener l) {
        this.mExternalOnFocusChangeListener = l;
    }
}
