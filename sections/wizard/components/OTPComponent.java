package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.databinding.UiComponentsHorizontalInputSecureAndButtonBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMOTP;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.FormItemView;
import com.moneyfarm.ui.InputSecureField;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: OTPComponent.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/OTPComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;Lcom/moneyfarm/core/Datamanager;)V", "mPassword", "Lcom/moneyfarm/ui/FormItemView;", "mPasswordInput", "Lcom/moneyfarm/ui/InputSecureField;", "mPasswordButton", "Lcom/moneyfarm/ui/ButtonSimple;", "mOTP", "Lcom/moneyfarm/ui/CellFormItemInputText;", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class OTPComponent extends AbsComponent {
    public static final int $stable = 8;
    private final UiComponentSimpleContainerBinding binding;
    private final Datamanager datamanager;
    private final CellFormItemInputText mOTP;
    private final FormItemView mPassword;
    private final ButtonSimple mPasswordButton;
    private final InputSecureField mPasswordInput;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ OTPComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, Datamanager datamanager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, uiComponentSimpleContainerBinding, multiComponentPageDelegate, datamanager);
        if ((i & 2) != 0) {
            uiComponentSimpleContainerBinding = UiComponentSimpleContainerBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(uiComponentSimpleContainerBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OTPComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent, Datamanager datamanager) {
        super(r11, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        this.datamanager = datamanager;
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FormItemView formItemView = new FormItemView(context, null, 0, 6, null);
        this.mPassword = formItemView;
        this.itemView.setId(R.id.wizard_otp_component);
        formItemView.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17714getWizardComponentOtpPasswordJxLJQgU(), new MfSParam[0]));
        UiComponentsHorizontalInputSecureAndButtonBinding inflate = UiComponentsHorizontalInputSecureAndButtonBinding.inflate(LayoutInflater.from(binding.contentWrapper.getContext()), formItemView.getContentWrapper(), false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        LinearLayout root2 = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        formItemView.setContent(root2);
        InputSecureField inputSecureField = inflate.inputSecureField;
        Intrinsics.checkNotNullExpressionValue(inputSecureField, "inputSecureField");
        this.mPasswordInput = inputSecureField;
        inputSecureField.setId(R.id.wizard_otp_component_password);
        inputSecureField.setOnEditorEnter(new Function0() { // from class: com.moneyfarm.sections.wizard.components.OTPComponent$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit _init_$lambda$0;
                _init_$lambda$0 = OTPComponent._init_$lambda$0(OTPComponent.this);
                return _init_$lambda$0;
            }
        });
        ButtonSimple buttonSimple = inflate.buttonSimple;
        Intrinsics.checkNotNullExpressionValue(buttonSimple, "buttonSimple");
        this.mPasswordButton = buttonSimple;
        buttonSimple.setId(R.id.wizard_otp_component_btn);
        buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17716getWizardComponentOtpSendCodeJxLJQgU(), new MfSParam[0]), false, 2, null);
        formItemView.collapseBottomIfEmpty(true);
        binding.contentWrapper.addView(formItemView);
        Context context2 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        CellFormItemInputText cellFormItemInputText = new CellFormItemInputText(context2);
        this.mOTP = cellFormItemInputText;
        cellFormItemInputText.setId(R.id.wizard_otp_component_otp);
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText, true, false, false, 6, null);
        cellFormItemInputText.setEditorActionNext(null);
        binding.contentWrapper.addView(cellFormItemInputText);
        int dimensionPixelSize = binding.getRoot().getResources().getDimensionPixelSize(R.dimen.CommonMargin16);
        FormItemView.setTopContentWrapperMargin$default(formItemView, Integer.valueOf(dimensionPixelSize), null, Integer.valueOf(dimensionPixelSize), null, 10, null);
        FormItemView.setAssistiveTextMargin$default(formItemView, Integer.valueOf(dimensionPixelSize), null, Integer.valueOf(dimensionPixelSize), null, 10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(OTPComponent oTPComponent) {
        CommonUtils.INSTANCE.closeKeyboard(oTPComponent.mPasswordInput.getInput());
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMOTP) {
            final OTPComponent$setupComponent$btnRequestOtpTimer$1 oTPComponent$setupComponent$btnRequestOtpTimer$1 = new OTPComponent$setupComponent$btnRequestOtpTimer$1(this);
            this.mOTP.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17713getWizardComponentOtpOtpJxLJQgU(), new MfSParam[0]));
            this.mOTP.enable(false);
            setup(this.mOTP, (String) null, new Function1() { // from class: com.moneyfarm.sections.wizard.components.OTPComponent$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = OTPComponent.setupComponent$lambda$1(VMComponent.this, (CharSequence) obj);
                    return unit;
                }
            });
            this.mPasswordInput.setOnTextChanged(new Function4() { // from class: com.moneyfarm.sections.wizard.components.OTPComponent$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit unit;
                    unit = OTPComponent.setupComponent$lambda$2(VMComponent.this, this, oTPComponent$setupComponent$btnRequestOtpTimer$1, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                    return unit;
                }
            });
            this.mPasswordInput.setText(null);
            this.mPasswordButton.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.OTPComponent$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OTPComponent.setupComponent$lambda$3(OTPComponent.this, component, oTPComponent$setupComponent$btnRequestOtpTimer$1, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$1(VMComponent vMComponent, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((VMOTP) vMComponent).setOTP(it.toString());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$2(VMComponent vMComponent, OTPComponent oTPComponent, OTPComponent$setupComponent$btnRequestOtpTimer$1 oTPComponent$setupComponent$btnRequestOtpTimer$1, CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        ((VMOTP) vMComponent).setPassword(charSequence.toString());
        oTPComponent.mPassword.setAssistiveText(null);
        boolean z = false;
        oTPComponent.mPassword.setError(false);
        oTPComponent.mPasswordInput.setError(false);
        ButtonSimple buttonSimple = oTPComponent.mPasswordButton;
        if (!oTPComponent$setupComponent$btnRequestOtpTimer$1.isRunning() && !StringsKt.isBlank(charSequence)) {
            z = true;
        }
        buttonSimple.setEnabled(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$3(OTPComponent oTPComponent, VMComponent vMComponent, OTPComponent$setupComponent$btnRequestOtpTimer$1 oTPComponent$setupComponent$btnRequestOtpTimer$1, View view) {
        oTPComponent.mPassword.setError(false);
        oTPComponent.mPasswordInput.setError(false);
        oTPComponent.getParent().setLoading(true);
        LifecycleCoroutineScope componentScope = oTPComponent.getComponentScope();
        if (componentScope != null) {
            BuildersKt__Builders_commonKt.launch$default(componentScope, null, null, new OTPComponent$setupComponent$3$1(oTPComponent, vMComponent, oTPComponent$setupComponent$btnRequestOtpTimer$1, null), 3, null);
        }
    }
}
