package com.moneyfarm.sections.mfa.fragments.registerDevice;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.auth0.android.guardian.sdk.Enrollment;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.fragments.AbsPage;
import com.moneyfarm.fragments.AbsPagerWrapperFragment;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.SettingsViewModel;
import com.moneyfarm.sections.mfa.MFAMode;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import retrofit2.HttpException;

/* compiled from: RegisterDeviceVerifySMSFragment.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u001a\u0010,\u001a\u00020\u00192\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u00101\u001a\u00020\u0019H\u0014J\b\u00102\u001a\u00020\u0019H\u0002J\u0016\u00103\u001a\u00020\u00192\f\u00104\u001a\b\u0012\u0004\u0012\u00020)0&H\u0002R\u0016\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\tR\u0016\u0010\r\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000e\u0010\tR\u0016\u0010\u000f\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0010\u0010\tR\u0016\u0010\u0011\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0012\u0010\tR\u0016\u0010\u0013\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0014\u0010\tR\u0016\u0010\u0015\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u001d\u0010\tR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0016\u0010 \u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b!\u0010\tR\u0016\u0010\"\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b#\u0010\tR\u001c\u0010$\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010'0&0%X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0&0%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020+0%X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceVerifySMSFragment;", "Lcom/moneyfarm/sections/mfa/fragments/abs/AbsLoginWithSMSFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "headerTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getHeaderTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "headerDescription", "getHeaderDescription-JxLJQgU", "helpMarkdown", "getHelpMarkdown-JxLJQgU", "fieldLabel", "getFieldLabel-JxLJQgU", "fieldHint", "getFieldHint-JxLJQgU", "fieldError", "getFieldError-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "ctaSecondaryLabel", "getCtaSecondaryLabel-JxLJQgU", "ctaSecondaryCallback", "getCtaSecondaryCallback", "sendNewCode", "getSendNewCode-JxLJQgU", "newCodeSent", "getNewCodeSent-JxLJQgU", "mGuardianEnrollmentObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/auth0/android/guardian/sdk/Enrollment;", "mAssociateSMSObserver", "", "mRecoveryStepObserver", "", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onSendNewCode", "associate", "onSMSAssociated", OnfidoLauncher.KEY_RESULT, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public class RegisterDeviceVerifySMSFragment extends AbsLoginWithSMSFragment {
    public static final int $stable = 8;
    private final String headerTitle = MfSSmithersKey.INSTANCE.m14396getMfaConnectDeviceSmsTitleJxLJQgU();
    private final String headerDescription = MfSSmithersKey.INSTANCE.m14387getMfaConnectDeviceSmsCaptionJxLJQgU();
    private final String helpMarkdown = MfSSmithersKey.INSTANCE.m14390getMfaConnectDeviceSmsOtpCodeNotReceivedJxLJQgU();
    private final String fieldLabel = MfSSmithersKey.INSTANCE.m14393getMfaConnectDeviceSmsOtpFieldLabelJxLJQgU();
    private final String fieldHint = MfSSmithersKey.INSTANCE.m14392getMfaConnectDeviceSmsOtpFieldHintJxLJQgU();
    private final String fieldError = MfSSmithersKey.INSTANCE.m14391getMfaConnectDeviceSmsOtpFieldErrorWrongOtpJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m14389getMfaConnectDeviceSmsConfirmJxLJQgU();
    private final Function0<Unit> ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaContinueCallback$lambda$0;
            ctaContinueCallback$lambda$0 = RegisterDeviceVerifySMSFragment.ctaContinueCallback$lambda$0(RegisterDeviceVerifySMSFragment.this);
            return ctaContinueCallback$lambda$0;
        }
    };
    private final String ctaSecondaryLabel = MfSSmithersKey.INSTANCE.m14388getMfaConnectDeviceSmsChangePhoneNumberJxLJQgU();
    private final Function0<Unit> ctaSecondaryCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaSecondaryCallback$lambda$2;
            ctaSecondaryCallback$lambda$2 = RegisterDeviceVerifySMSFragment.ctaSecondaryCallback$lambda$2(RegisterDeviceVerifySMSFragment.this);
            return ctaSecondaryCallback$lambda$2;
        }
    };
    private final String sendNewCode = MfSSmithersKey.INSTANCE.m14395getMfaConnectDeviceSmsOtpSendNewCodeJxLJQgU();
    private final String newCodeSent = MfSSmithersKey.INSTANCE.m14394getMfaConnectDeviceSmsOtpNewCodeSentJxLJQgU();
    private final Observer<LiveDataResult<Enrollment>> mGuardianEnrollmentObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment$$ExternalSyntheticLambda2
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            RegisterDeviceVerifySMSFragment.mGuardianEnrollmentObserver$lambda$3(RegisterDeviceVerifySMSFragment.this, (LiveDataResult) obj);
        }
    };
    private final Observer<LiveDataResult<Boolean>> mAssociateSMSObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment$$ExternalSyntheticLambda3
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            RegisterDeviceVerifySMSFragment.mAssociateSMSObserver$lambda$4(RegisterDeviceVerifySMSFragment.this, (LiveDataResult) obj);
        }
    };
    private final Observer<String> mRecoveryStepObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment$$ExternalSyntheticLambda4
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            RegisterDeviceVerifySMSFragment.mRecoveryStepObserver$lambda$5(RegisterDeviceVerifySMSFragment.this, (String) obj);
        }
    };

    /* compiled from: RegisterDeviceVerifySMSFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MFAMode.values().length];
            try {
                iArr[MFAMode.RegisterDeviceSmsOnly.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MFAMode.RegisterDeviceAfterSignIn.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MFAMode.RegisterDeviceAfterSignUp.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.MfaEnrollmentVerifySMS;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getHeaderTitle-JxLJQgU, reason: from getter */
    public String getHeaderTitle() {
        return this.headerTitle;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getHeaderDescription-JxLJQgU, reason: from getter */
    public String getHeaderDescription() {
        return this.headerDescription;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getHelpMarkdown-JxLJQgU, reason: from getter */
    public String getHelpMarkdown() {
        return this.helpMarkdown;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getFieldLabel-JxLJQgU, reason: from getter */
    public String getFieldLabel() {
        return this.fieldLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getFieldHint-JxLJQgU, reason: from getter */
    public String getFieldHint() {
        return this.fieldHint;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getFieldError-JxLJQgU, reason: from getter */
    public String getFieldError() {
        return this.fieldError;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaContinueLabel-JxLJQgU, reason: from getter */
    public String getCtaContinueLabel() {
        return this.ctaContinueLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaContinueCallback() {
        return this.ctaContinueCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaContinueCallback$lambda$0(RegisterDeviceVerifySMSFragment registerDeviceVerifySMSFragment) {
        registerDeviceVerifySMSFragment.getMSettingsViewModel().confirmSMSEnrollment(registerDeviceVerifySMSFragment.getBinding().mfaField.getText().toString());
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaSecondaryLabel-JxLJQgU, reason: from getter */
    public String getCtaSecondaryLabel() {
        return this.ctaSecondaryLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaSecondaryCallback() {
        return this.ctaSecondaryCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaSecondaryCallback$lambda$2(RegisterDeviceVerifySMSFragment registerDeviceVerifySMSFragment) {
        AbsMFAFragment.Page page;
        int indexOf = CollectionsKt.indexOf((List<? extends AbsPage>) registerDeviceVerifySMSFragment.getParent().getPages(), registerDeviceVerifySMSFragment.getParent().getCurrentPage());
        AbsPagerWrapperFragment parent = registerDeviceVerifySMSFragment.getParent();
        int i = WhenMappings.$EnumSwitchMapping$0[registerDeviceVerifySMSFragment.getMVM().getMode().ordinal()];
        if (i == 1) {
            page = AbsMFAFragment.Page.RegisterDevicePhoneNumberSmsOnly;
        } else if (i == 2) {
            page = AbsMFAFragment.Page.RegisterDevicePhoneNumberAfterSignIn;
        } else if (i == 3) {
            page = AbsMFAFragment.Page.RegisterDevicePhoneNumberAfterSignUp;
        } else {
            page = AbsMFAFragment.Page.RegisterDevicePhoneNumber;
        }
        parent.addPageAt(page, indexOf);
        registerDeviceVerifySMSFragment.getParent().goTo(indexOf);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment
    /* renamed from: getSendNewCode-JxLJQgU, reason: from getter */
    public String getSendNewCode() {
        return this.sendNewCode;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment
    /* renamed from: getNewCodeSent-JxLJQgU, reason: from getter */
    public String getNewCodeSent() {
        return this.newCodeSent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mGuardianEnrollmentObserver$lambda$3(RegisterDeviceVerifySMSFragment registerDeviceVerifySMSFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof LiveDataResult.Loading) {
            registerDeviceVerifySMSFragment.getParent().setLoading(true);
            return;
        }
        if (it instanceof LiveDataResult.Success) {
            registerDeviceVerifySMSFragment.getParent().setLoading(false);
            FragmentActivity activity = registerDeviceVerifySMSFragment.getActivity();
            if (activity != null) {
                activity.setResult(-1);
            }
            registerDeviceVerifySMSFragment.getParent().goTo(registerDeviceVerifySMSFragment.getParent().getPages().indexOf(AbsMFAFragment.Page.RegisterDeviceConfirm));
            return;
        }
        if (!(it instanceof LiveDataResult.ErrorException) && !(it instanceof LiveDataResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        registerDeviceVerifySMSFragment.getParent().setLoading(false);
        MfAlertUtils.INSTANCE.showError(registerDeviceVerifySMSFragment.getActivity(), MfErrorEntity.EmptyError.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mAssociateSMSObserver$lambda$4(RegisterDeviceVerifySMSFragment registerDeviceVerifySMSFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        registerDeviceVerifySMSFragment.getParent().setLoading(false);
        registerDeviceVerifySMSFragment.onSMSAssociated(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mRecoveryStepObserver$lambda$5(RegisterDeviceVerifySMSFragment registerDeviceVerifySMSFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        registerDeviceVerifySMSFragment.getParent().setLoading(false);
        registerDeviceVerifySMSFragment.getParent().goTo(registerDeviceVerifySMSFragment.getParent().getPages().indexOf(AbsMFAFragment.Page.RegisterDeviceRecoveryCodeSummary));
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        HeaderSimpleMarkdown headerSimpleMarkdown = getBinding().mfaHeader;
        MfS.Companion companion = MfS.INSTANCE;
        String headerTitle = getHeaderTitle();
        MfSParam[] mfSParamArr = new MfSParam[1];
        MfSParam.Key.Value value = MfSParam.Key.Value.INSTANCE;
        String phoneNumber = getMVM().getPhoneNumber();
        mfSParamArr[0] = new MfSParam(value, phoneNumber != null ? StringsKt.replace$default(phoneNumber, StringUtils.SPACE, "", false, 4, (Object) null) : null);
        HeaderBaseMarkdown.setTitle$default(headerSimpleMarkdown, companion.m12700smithersCeaDx_A(headerTitle, mfSParamArr), 0, 2, null);
        LiveEvent<LiveDataResult<Enrollment>> guardianEnrollmentLiveEvent = getMSettingsViewModel().getGuardianEnrollmentLiveEvent();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        guardianEnrollmentLiveEvent.observe(viewLifecycleOwner, this.mGuardianEnrollmentObserver);
        LiveEvent<String> recoveryLiveEvent = getMSettingsViewModel().getRecoveryLiveEvent();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        recoveryLiveEvent.observe(viewLifecycleOwner2, this.mRecoveryStepObserver);
        LiveEvent<LiveDataResult<Boolean>> associateSMSLiveEvent = getMSettingsViewModel().getAssociateSMSLiveEvent();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        associateSMSLiveEvent.observe(viewLifecycleOwner3, this.mAssociateSMSObserver);
        if (getMVM().getTimerRunning() || getMVM().isTimerFinished()) {
            return;
        }
        associate();
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment
    protected void onSendNewCode() {
        associate();
    }

    private final void associate() {
        SettingsViewModel mSettingsViewModel = getMSettingsViewModel();
        String password = getMVM().getPassword();
        if (password == null) {
            password = "";
        }
        String phoneNumber = getMVM().getPhoneNumber();
        mSettingsViewModel.enrollSMS(password, phoneNumber != null ? phoneNumber : "");
    }

    private final void onSMSAssociated(LiveDataResult<Boolean> result) {
        if (result instanceof LiveDataResult.Loading) {
            getParent().setLoading(((LiveDataResult.Loading) result).getLoading());
        } else {
            if (result instanceof LiveDataResult.Success) {
                if (((Boolean) ((LiveDataResult.Success) result).getData()).booleanValue()) {
                    int i = WhenMappings.$EnumSwitchMapping$0[getMVM().getMode().ordinal()];
                    if (i == 1) {
                        getParent().setLoading(false);
                        FragmentActivity activity = getActivity();
                        if (activity != null) {
                            activity.setResult(-1);
                        }
                        getParent().goTo(getParent().getPages().indexOf(AbsMFAFragment.Page.RegisterDeviceConfirmSmsOnly));
                    } else if (i == 2 || i == 3) {
                        getParent().setLoading(false);
                        FragmentActivity activity2 = getActivity();
                        if (activity2 != null) {
                            activity2.setResult(-1);
                        }
                        getParent().goNext();
                    } else {
                        SettingsViewModel mSettingsViewModel = getMSettingsViewModel();
                        Context requireContext = requireContext();
                        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                        String password = getMVM().getPassword();
                        if (password == null) {
                            password = "";
                        }
                        mSettingsViewModel.enrollDevice(requireContext, password);
                    }
                } else {
                    TextView mfaFeedback = getBinding().mfaFeedback;
                    Intrinsics.checkNotNullExpressionValue(mfaFeedback, "mfaFeedback");
                    mfaFeedback.setVisibility(getMVM().getNotifyCodeSent() ? 0 : 8);
                    getMVM().startTimer();
                }
            } else {
                boolean z = result instanceof LiveDataResult.ErrorException;
                if (!z && !(result instanceof LiveDataResult.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                LiveDataResult.ErrorException errorException = z ? (LiveDataResult.ErrorException) result : null;
                Object err = errorException != null ? errorException.getErr() : null;
                HttpException httpException = err instanceof HttpException ? (HttpException) err : null;
                if (httpException != null && httpException.code() == 429) {
                    onCountdownFinished();
                    MfAlertUtils.INSTANCE.showError(getActivity(), MfErrorEntity.EmptyError.INSTANCE);
                } else {
                    CellFormItemInputText cellFormItemInputText = getBinding().mfaField;
                    cellFormItemInputText.setError(true);
                    cellFormItemInputText.setAssistiveText(MfS.INSTANCE.m12700smithersCeaDx_A(getFieldError(), new MfSParam[0]));
                }
            }
        }
        getMVM().setRecoveryCode(getMSettingsViewModel().getMRecoveryCode());
    }
}
