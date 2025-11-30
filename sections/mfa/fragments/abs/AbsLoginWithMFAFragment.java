package com.moneyfarm.sections.mfa.fragments.abs;

import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.auth0.android.guardian.sdk.Enrollment;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.databinding.ScreenMfaLoginWithCodeBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.mfa.MFAMethodsBottomSheet;
import com.moneyfarm.sections.mfa.MFAMode;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import com.moneyfarm.sections.mfa.fragments.login.LoginWithOTPFragment;
import com.moneyfarm.sections.mfa.fragments.login.LoginWithSMSFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsLoginWithMFAFragment.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001e\u001a\u00020\u0017H&J$\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u001a\u0010-\u001a\u00020\u00172\u0006\u0010.\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\b\u0010/\u001a\u00020\u0017H\u0002J\b\u00100\u001a\u000201H\u0014R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\t\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007R\u0012\u0010\u000b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0007R\u0012\u0010\r\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0007R\u0012\u0010\u000f\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0007R\u0012\u0010\u0011\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0007R\u0012\u0010\u0013\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0007R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u001a\u0010\u001f\u001a\u00020 X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00062"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/abs/AbsLoginWithMFAFragment;", "Lcom/moneyfarm/sections/mfa/fragments/AbsMFAFragment;", "<init>", "()V", "infoBarLabel", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInfoBarLabel-2ABpdfo", "()Ljava/lang/String;", "Ljava/lang/String;", "headerTitle", "getHeaderTitle-JxLJQgU", "headerDescription", "getHeaderDescription-JxLJQgU", "helpMarkdown", "getHelpMarkdown-JxLJQgU", "fieldLabel", "getFieldLabel-JxLJQgU", "fieldHint", "getFieldHint-JxLJQgU", "fieldError", "getFieldError-JxLJQgU", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "ctaSecondaryLabel", "getCtaSecondaryLabel-JxLJQgU", "ctaSecondaryCallback", "getCtaSecondaryCallback", FirebaseAnalytics.Event.LOGIN, "binding", "Lcom/moneyfarm/databinding/ScreenMfaLoginWithCodeBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenMfaLoginWithCodeBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenMfaLoginWithCodeBinding;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "requestLogin", "isContinueEnabled", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsLoginWithMFAFragment extends AbsMFAFragment {
    public static final int $stable = 8;
    protected ScreenMfaLoginWithCodeBinding binding;
    private final String infoBarLabel;
    private final Function0<Unit> ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaContinueCallback$lambda$0;
            ctaContinueCallback$lambda$0 = AbsLoginWithMFAFragment.ctaContinueCallback$lambda$0(AbsLoginWithMFAFragment.this);
            return ctaContinueCallback$lambda$0;
        }
    };
    private final String ctaSecondaryLabel = MfSSmithersKey.INSTANCE.m14336getLoginMfaTryAnotherMethodJxLJQgU();
    private final Function0<Unit> ctaSecondaryCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaSecondaryCallback$lambda$2;
            ctaSecondaryCallback$lambda$2 = AbsLoginWithMFAFragment.ctaSecondaryCallback$lambda$2(AbsLoginWithMFAFragment.this);
            return ctaSecondaryCallback$lambda$2;
        }
    };

    /* compiled from: AbsLoginWithMFAFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MFAMode.values().length];
            try {
                iArr[MFAMode.RegisterDevice.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MFAMode.RegisterDevicePushOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MFAMode.RegisterDeviceSmsOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MFAMode.RegisterDeviceAfterSignIn.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MFAMode.RegisterDeviceAfterSignUp.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MFAMode.RemoveDevice.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* renamed from: getFieldError-JxLJQgU, reason: not valid java name */
    public abstract String getFieldError();

    /* renamed from: getFieldHint-JxLJQgU, reason: not valid java name */
    public abstract String getFieldHint();

    /* renamed from: getFieldLabel-JxLJQgU, reason: not valid java name */
    public abstract String getFieldLabel();

    /* renamed from: getHeaderDescription-JxLJQgU, reason: not valid java name */
    public abstract String getHeaderDescription();

    /* renamed from: getHeaderTitle-JxLJQgU, reason: not valid java name */
    public abstract String getHeaderTitle();

    /* renamed from: getHelpMarkdown-JxLJQgU, reason: not valid java name */
    public abstract String getHelpMarkdown();

    public abstract void login();

    /* renamed from: getInfoBarLabel-2ABpdfo, reason: not valid java name and from getter */
    public String getInfoBarLabel() {
        return this.infoBarLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaContinueCallback() {
        return this.ctaContinueCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaContinueCallback$lambda$0(AbsLoginWithMFAFragment absLoginWithMFAFragment) {
        absLoginWithMFAFragment.requestLogin();
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaSecondaryLabel-JxLJQgU, reason: from getter */
    public String getCtaSecondaryLabel() {
        return this.ctaSecondaryLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaSecondaryCallback() {
        return this.ctaSecondaryCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaSecondaryCallback$lambda$2(final AbsLoginWithMFAFragment absLoginWithMFAFragment) {
        new MFAMethodsBottomSheet(new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                AbsMFAFragment ctaSecondaryCallback$lambda$2$lambda$1;
                ctaSecondaryCallback$lambda$2$lambda$1 = AbsLoginWithMFAFragment.ctaSecondaryCallback$lambda$2$lambda$1(AbsLoginWithMFAFragment.this);
                return ctaSecondaryCallback$lambda$2$lambda$1;
            }
        }, absLoginWithMFAFragment.getMVM().getAuthenticators()).show(absLoginWithMFAFragment.getMVM().getCurrentAuthenticator());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbsMFAFragment ctaSecondaryCallback$lambda$2$lambda$1(AbsLoginWithMFAFragment absLoginWithMFAFragment) {
        return absLoginWithMFAFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final ScreenMfaLoginWithCodeBinding getBinding() {
        ScreenMfaLoginWithCodeBinding screenMfaLoginWithCodeBinding = this.binding;
        if (screenMfaLoginWithCodeBinding != null) {
            return screenMfaLoginWithCodeBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    protected final void setBinding(ScreenMfaLoginWithCodeBinding screenMfaLoginWithCodeBinding) {
        Intrinsics.checkNotNullParameter(screenMfaLoginWithCodeBinding, "<set-?>");
        this.binding = screenMfaLoginWithCodeBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        boolean z;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenMfaLoginWithCodeBinding inflate = ScreenMfaLoginWithCodeBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setBinding(inflate);
        InfoBar infoBar = getBinding().mfaInfoBar;
        Intrinsics.checkNotNull(infoBar);
        InfoBar infoBar2 = infoBar;
        String infoBarLabel = getInfoBarLabel();
        if (infoBarLabel != null) {
            (infoBarLabel != null ? MfSSmithersKey.m12702boximpl(infoBarLabel) : null).m12710unboximpl();
            infoBar.setText(MfS.INSTANCE.m12700smithersCeaDx_A(getInfoBarLabel(), new MfSParam[0]));
            infoBar.setStyle(InfoBar.Style.DEFAULT);
            z = true;
        } else {
            z = false;
        }
        infoBar2.setVisibility(z ? 0 : 8);
        ButtonSimple buttonSimple = getBinding().mfaLoginWithOtherMethod;
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(getCtaSecondaryLabel(), new MfSParam[0]), false, 2, null);
        buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbsLoginWithMFAFragment.onCreateView$lambda$6$lambda$5(AbsLoginWithMFAFragment.this, view);
            }
        });
        HeaderSimpleMarkdown headerSimpleMarkdown = getBinding().mfaHeader;
        HeaderBaseMarkdown.setTitle$default(headerSimpleMarkdown, MfS.INSTANCE.m12700smithersCeaDx_A(getHeaderTitle(), new MfSParam[0]), 0, 2, null);
        HeaderBaseMarkdown.setMarkdown$default(headerSimpleMarkdown, MfS.INSTANCE.m12700smithersCeaDx_A(getHeaderDescription(), new MfSParam[0]), 0, Integer.valueOf(R.color.TextParagraphLight), 2, null);
        HeaderBaseMarkdown.setPaddingRes$default(headerSimpleMarkdown, Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin16), null, Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin16), null, 10, null);
        MarkdownView.setText$default(getBinding().mfaHelp, MfS.INSTANCE.m12700smithersCeaDx_A(getHelpMarkdown(), new MfSParam[0]), null, null, 6, null);
        CellFormItemInputText cellFormItemInputText = getBinding().mfaField;
        cellFormItemInputText.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(getFieldLabel(), new MfSParam[0]));
        cellFormItemInputText.setHintText(MfS.INSTANCE.m12700smithersCeaDx_A(getFieldHint(), new MfSParam[0]));
        EditText input = cellFormItemInputText.getInput();
        input.setId(com.moneyfarm.R.id.otp);
        if ((this instanceof LoginWithSMSFragment) || (this instanceof LoginWithOTPFragment) || (this instanceof RegisterDeviceVerifySMSFragment)) {
            input.setInputType(2);
        }
        cellFormItemInputText.afterTextChanged(new Function1() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreateView$lambda$11$lambda$10;
                onCreateView$lambda$11$lambda$10 = AbsLoginWithMFAFragment.onCreateView$lambda$11$lambda$10(AbsLoginWithMFAFragment.this, (Editable) obj);
                return onCreateView$lambda$11$lambda$10;
            }
        });
        checkContinue();
        LinearLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$6$lambda$5(AbsLoginWithMFAFragment absLoginWithMFAFragment, View view) {
        absLoginWithMFAFragment.getCtaSecondaryCallback().invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$11$lambda$10(AbsLoginWithMFAFragment absLoginWithMFAFragment, Editable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CellFormItemInputText cellFormItemInputText = absLoginWithMFAFragment.getBinding().mfaField;
        cellFormItemInputText.setError(false);
        cellFormItemInputText.setAssistiveText(null);
        absLoginWithMFAFragment.checkContinue();
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        switch (WhenMappings.$EnumSwitchMapping$0[getMVM().getMode().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                LiveEvent<LiveDataResult<Enrollment>> guardianEnrollmentLiveEvent = getMSettingsViewModel().getGuardianEnrollmentLiveEvent();
                LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                guardianEnrollmentLiveEvent.observe(viewLifecycleOwner, getMEnrollmentObserver());
                break;
            case 6:
                LiveEvent<LiveDataResult<Enrollment>> guardianEnrollmentLiveEvent2 = getMSettingsViewModel().getGuardianEnrollmentLiveEvent();
                LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                guardianEnrollmentLiveEvent2.observe(viewLifecycleOwner2, getMDeleteEnrollmentObserver());
                break;
        }
        super.onViewCreated(view, savedInstanceState);
    }

    private final void requestLogin() {
        getParent().setLoading(true);
        CellFormItemInputText cellFormItemInputText = getBinding().mfaField;
        CommonUtils.INSTANCE.closeKeyboard(cellFormItemInputText);
        cellFormItemInputText.setError(false);
        cellFormItemInputText.setAssistiveText(null);
        login();
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    protected boolean isContinueEnabled() {
        return getBinding().mfaField.getText().length() > 0;
    }
}
