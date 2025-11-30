package com.moneyfarm.ui;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.databinding.UiComponentOtpInputGroupBinding;
import com.moneyfarm.databinding.UiComponentsHorizontalInputSecureAndButtonBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.ButtonSimple;
import com.rudderstack.android.sdk.core.ReportManager;
import defpackage.isNotAttached;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OTPInputGroup.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00010B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020&J\u000e\u0010-\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020/R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010#\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R$\u0010'\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020&@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u00061"}, d2 = {"Lcom/moneyfarm/ui/OTPInputGroup;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/moneyfarm/databinding/UiComponentOtpInputGroupBinding;", "passwordInputBinding", "Lcom/moneyfarm/databinding/UiComponentsHorizontalInputSecureAndButtonBinding;", "onPasswordChanged", "Lkotlin/Function1;", "", "", "getOnPasswordChanged", "()Lkotlin/jvm/functions/Function1;", "setOnPasswordChanged", "(Lkotlin/jvm/functions/Function1;)V", "onOtpChanged", "getOnOtpChanged", "setOnOtpChanged", "onRequestOtpClick", "Lkotlin/Function0;", "getOnRequestOtpClick", "()Lkotlin/jvm/functions/Function0;", "setOnRequestOtpClick", "(Lkotlin/jvm/functions/Function0;)V", "value", "password", "getPassword", "()Ljava/lang/String;", "setPassword", "(Ljava/lang/String;)V", "otp", "getOtp", "setOtp", "", "isOtpIncorrect", "()Z", "setOtpIncorrect", "(Z)V", "setSendOtpEnabled", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "setSendOtpState", "state", "Lcom/moneyfarm/ui/OTPInputGroup$SendOtpState;", "SendOtpState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class OTPInputGroup extends LinearLayout {
    public static final int $stable = 8;
    private final UiComponentOtpInputGroupBinding binding;
    private boolean isOtpIncorrect;
    private Function1<? super String, Unit> onOtpChanged;
    private Function1<? super String, Unit> onPasswordChanged;
    private Function0<Unit> onRequestOtpClick;
    private final UiComponentsHorizontalInputSecureAndButtonBinding passwordInputBinding;

    /* compiled from: OTPInputGroup.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SendOtpState.values().length];
            try {
                iArr[SendOtpState.Success.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SendOtpState.WrongPassword.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SendOtpState.ServerError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OTPInputGroup(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPInputGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentOtpInputGroupBinding inflate = UiComponentOtpInputGroupBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        UiComponentsHorizontalInputSecureAndButtonBinding inflate2 = UiComponentsHorizontalInputSecureAndButtonBinding.inflate(LayoutInflater.from(context), inflate.passwordFieldWrapper.getContentWrapper(), false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        this.passwordInputBinding = inflate2;
        setOrientation(1);
        FormItemView formItemView = inflate.passwordFieldWrapper;
        formItemView.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17714getWizardComponentOtpPasswordJxLJQgU(), new MfSParam[0]));
        LinearLayout root = inflate2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        formItemView.setContent(root);
        formItemView.collapseBottomIfEmpty(true);
        int dimensionPixelSize = inflate.getRoot().getResources().getDimensionPixelSize(R.dimen.CommonMargin16);
        FormItemView.setTopContentWrapperMargin$default(formItemView, Integer.valueOf(dimensionPixelSize), null, Integer.valueOf(dimensionPixelSize), null, 10, null);
        FormItemView.setAssistiveTextMargin$default(formItemView, Integer.valueOf(dimensionPixelSize), null, Integer.valueOf(dimensionPixelSize), null, 10, null);
        final InputSecureField inputSecureField = inflate2.inputSecureField;
        inputSecureField.getInput().setSaveEnabled(false);
        inputSecureField.setOnEditorEnter(new Function0() { // from class: com.moneyfarm.ui.OTPInputGroup$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OTPInputGroup.lambda$5$lambda$2(InputSecureField.this);
            }
        });
        inputSecureField.setOnTextChanged(new Function4() { // from class: com.moneyfarm.ui.OTPInputGroup$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return OTPInputGroup.lambda$5$lambda$4(OTPInputGroup.this, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
            }
        });
        inputSecureField.setText(null);
        ButtonSimple buttonSimple = inflate2.buttonSimple;
        buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17716getWizardComponentOtpSendCodeJxLJQgU(), new MfSParam[0]), false, 2, null);
        inflate.passwordFieldWrapper.setError(false);
        inflate2.inputSecureField.setError(false);
        setSendOtpEnabled(false);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.OTPInputGroup$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTPInputGroup.lambda$7$lambda$6(OTPInputGroup.this, view);
            }
        });
        CellFormItemInputText cellFormItemInputText = inflate.otpInput;
        cellFormItemInputText.getInput().setSaveEnabled(false);
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText, true, false, false, 6, null);
        cellFormItemInputText.setEditorActionNext(null);
        cellFormItemInputText.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17713getWizardComponentOtpOtpJxLJQgU(), new MfSParam[0]));
        cellFormItemInputText.enable(false);
        cellFormItemInputText.onTextChanged(new Function4() { // from class: com.moneyfarm.ui.OTPInputGroup$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return OTPInputGroup.lambda$9$lambda$8(OTPInputGroup.this, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
            }
        });
    }

    public /* synthetic */ OTPInputGroup(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final Function1<String, Unit> getOnPasswordChanged() {
        return this.onPasswordChanged;
    }

    public final void setOnPasswordChanged(Function1<? super String, Unit> function1) {
        this.onPasswordChanged = function1;
    }

    public final Function1<String, Unit> getOnOtpChanged() {
        return this.onOtpChanged;
    }

    public final void setOnOtpChanged(Function1<? super String, Unit> function1) {
        this.onOtpChanged = function1;
    }

    public final Function0<Unit> getOnRequestOtpClick() {
        return this.onRequestOtpClick;
    }

    public final void setOnRequestOtpClick(Function0<Unit> function0) {
        this.onRequestOtpClick = function0;
    }

    public final String getPassword() {
        Editable text = this.passwordInputBinding.inputSecureField.getInput().getText();
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public final void setPassword(String str) {
        this.passwordInputBinding.inputSecureField.setText(str);
    }

    public final String getOtp() {
        Editable text = this.binding.otpInput.getInput().getText();
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public final void setOtp(String str) {
        this.binding.otpInput.setText(str);
    }

    /* renamed from: isOtpIncorrect, reason: from getter */
    public final boolean getIsOtpIncorrect() {
        return this.isOtpIncorrect;
    }

    public final void setOtpIncorrect(boolean z) {
        if (z == this.isOtpIncorrect) {
            return;
        }
        CellFormItemInputText cellFormItemInputText = this.binding.otpInput;
        if (z) {
            cellFormItemInputText.setAssistiveText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m17717getWizardComponentOtpWrongOtpJxLJQgU(), new MfSParam[0]));
            cellFormItemInputText.setError(true);
        } else {
            cellFormItemInputText.setAssistiveText(null);
            cellFormItemInputText.setError(false);
        }
        this.isOtpIncorrect = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda$5$lambda$2(InputSecureField inputSecureField) {
        CommonUtils.INSTANCE.closeKeyboard(inputSecureField.getInput());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda$5$lambda$4(OTPInputGroup oTPInputGroup, CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        FormItemView formItemView = oTPInputGroup.binding.passwordFieldWrapper;
        formItemView.setAssistiveText(null);
        formItemView.setError(false);
        oTPInputGroup.passwordInputBinding.inputSecureField.setError(false);
        Function1<? super String, Unit> function1 = oTPInputGroup.onPasswordChanged;
        if (function1 != null) {
            function1.invoke(charSequence.toString());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void lambda$7$lambda$6(OTPInputGroup oTPInputGroup, View view) {
        Function0<Unit> function0 = oTPInputGroup.onRequestOtpClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda$9$lambda$8(OTPInputGroup oTPInputGroup, CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        Function1<? super String, Unit> function1 = oTPInputGroup.onOtpChanged;
        if (function1 != null) {
            function1.invoke(charSequence.toString());
        }
        return Unit.INSTANCE;
    }

    public final void setSendOtpEnabled(boolean enabled) {
        this.passwordInputBinding.buttonSimple.setEnabled(enabled);
    }

    public final void setSendOtpState(SendOtpState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            CellFormItemInputText cellFormItemInputText = this.binding.otpInput;
            cellFormItemInputText.enable(true);
            CellFormItem.showKeyboard$default(cellFormItemInputText, null, 1, null);
            ButtonSimple.setText$default(this.passwordInputBinding.buttonSimple, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m17715getWizardComponentOtpResendCodeJxLJQgU(), new MfSParam[0]), false, 2, null);
            this.passwordInputBinding.inputSecureField.enable(false);
            return;
        }
        if (i == 2) {
            FormItemView formItemView = this.binding.passwordFieldWrapper;
            formItemView.setAssistiveText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17718getWizardComponentOtpWrongPasswordJxLJQgU(), new MfSParam[0]));
            formItemView.setError(true);
            this.passwordInputBinding.inputSecureField.setError(true);
            return;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        FormItemView formItemView2 = this.binding.passwordFieldWrapper;
        formItemView2.setAssistiveText(null);
        formItemView2.setError(false);
        this.passwordInputBinding.inputSecureField.setError(false);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: OTPInputGroup.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/ui/OTPInputGroup$SendOtpState;", "", "<init>", "(Ljava/lang/String;I)V", "Success", "WrongPassword", "ServerError", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class SendOtpState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SendOtpState[] $VALUES;
        public static final SendOtpState Success = new SendOtpState("Success", 0);
        public static final SendOtpState WrongPassword = new SendOtpState("WrongPassword", 1);
        public static final SendOtpState ServerError = new SendOtpState("ServerError", 2);

        private static final /* synthetic */ SendOtpState[] $values() {
            return new SendOtpState[]{Success, WrongPassword, ServerError};
        }

        public static EnumEntries<SendOtpState> getEntries() {
            return $ENTRIES;
        }

        public static SendOtpState valueOf(String str) {
            return (SendOtpState) Enum.valueOf(SendOtpState.class, str);
        }

        public static SendOtpState[] values() {
            return (SendOtpState[]) $VALUES.clone();
        }

        private SendOtpState(String str, int i) {
        }

        static {
            SendOtpState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
