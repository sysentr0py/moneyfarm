package com.moneyfarm.sections.wizard.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMOTP;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.FormItemView;
import com.moneyfarm.ui.InputSecureField;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OTPComponent.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.components.OTPComponent$setupComponent$3$1", f = "OTPComponent.kt", i = {}, l = {b.p}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class OTPComponent$setupComponent$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ OTPComponent$setupComponent$btnRequestOtpTimer$1 $btnRequestOtpTimer;
    final /* synthetic */ VMComponent $component;
    int label;
    final /* synthetic */ OTPComponent this$0;

    /* compiled from: OTPComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MfError.TYPE.values().length];
            try {
                iArr[MfError.TYPE.AuthenticationFailed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPComponent$setupComponent$3$1(OTPComponent oTPComponent, VMComponent vMComponent, OTPComponent$setupComponent$btnRequestOtpTimer$1 oTPComponent$setupComponent$btnRequestOtpTimer$1, Continuation<? super OTPComponent$setupComponent$3$1> continuation) {
        super(2, continuation);
        this.this$0 = oTPComponent;
        this.$component = vMComponent;
        this.$btnRequestOtpTimer = oTPComponent$setupComponent$btnRequestOtpTimer$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OTPComponent$setupComponent$3$1(this.this$0, this.$component, this.$btnRequestOtpTimer, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OTPComponent$setupComponent$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Datamanager datamanager;
        InputSecureField inputSecureField;
        UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding;
        FormItemView formItemView;
        FormItemView formItemView2;
        InputSecureField inputSecureField2;
        FormItemView formItemView3;
        FormItemView formItemView4;
        InputSecureField inputSecureField3;
        CellFormItemInputText cellFormItemInputText;
        CellFormItemInputText cellFormItemInputText2;
        InputSecureField inputSecureField4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            datamanager = this.this$0.datamanager;
            String email = ((VMOTP) this.$component).getEmail();
            inputSecureField = this.this$0.mPasswordInput;
            this.label = 1;
            obj = datamanager.requestTokenForOTPRequest(email, inputSecureField.getText().toString(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ApiResult apiResult = (ApiResult) obj;
        if (apiResult instanceof ApiResult.Success) {
            cellFormItemInputText = this.this$0.mOTP;
            cellFormItemInputText.enable(true);
            cellFormItemInputText2 = this.this$0.mOTP;
            CellFormItem.showKeyboard$default(cellFormItemInputText2, null, 1, null);
            inputSecureField4 = this.this$0.mPasswordInput;
            inputSecureField4.enable(false);
            this.$btnRequestOtpTimer.run();
            this.this$0.getParent().setLoading(false);
        } else {
            if (!(apiResult instanceof ApiResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            ApiResult.Error error = (ApiResult.Error) apiResult;
            MfError mfError = error.getMfError();
            MfError.TYPE type = mfError != null ? mfError.getType() : null;
            if ((type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) == 1) {
                formItemView3 = this.this$0.mPassword;
                formItemView3.setAssistiveText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17718getWizardComponentOtpWrongPasswordJxLJQgU(), new MfSParam[0]));
                formItemView4 = this.this$0.mPassword;
                formItemView4.setError(true);
                inputSecureField3 = this.this$0.mPasswordInput;
                inputSecureField3.setError(true);
            } else {
                MfAlertUtils.Companion companion = MfAlertUtils.INSTANCE;
                uiComponentSimpleContainerBinding = this.this$0.binding;
                companion.showError(uiComponentSimpleContainerBinding.getRoot().getContext(), error.getMfError());
                formItemView = this.this$0.mPassword;
                formItemView.setAssistiveText(null);
                formItemView2 = this.this$0.mPassword;
                formItemView2.setError(false);
                inputSecureField2 = this.this$0.mPasswordInput;
                inputSecureField2.setError(false);
            }
            this.this$0.getParent().setLoading(false);
        }
        return Unit.INSTANCE;
    }
}
