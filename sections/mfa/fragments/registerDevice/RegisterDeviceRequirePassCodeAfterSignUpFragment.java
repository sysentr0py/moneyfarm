package com.moneyfarm.sections.mfa.fragments.registerDevice;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.PassCodeActivity;
import com.moneyfarm.sections.mfa.fragments.abs.AbsPromptFragment;
import com.moneyfarm.sections.pinPrompt.PinPromptViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderIconMarkdown;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: RegisterDeviceRequirePassCodeAfterSignUpFragment.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u0017H\u0016J$\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u001a\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020#2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\b\u0010,\u001a\u00020\u0013H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\r\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00198DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001e\u001a\u0010\u0012\f\u0012\n !*\u0004\u0018\u00010 0 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceRequirePassCodeAfterSignUpFragment;", "Lcom/moneyfarm/sections/mfa/fragments/abs/AbsPromptFragment;", "<init>", "()V", "infoImage", "", "getInfoImage", "()I", "infoTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInfoTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "infoCaption", "getInfoCaption-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "mPinPromptViewModel", "Lcom/moneyfarm/sections/pinPrompt/PinPromptViewModel;", "getMPinPromptViewModel", "()Lcom/moneyfarm/sections/pinPrompt/PinPromptViewModel;", "mPinPromptViewModel$delegate", "Lkotlin/Lazy;", "resultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "continueFlow", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public class RegisterDeviceRequirePassCodeAfterSignUpFragment extends AbsPromptFragment {
    public static final int $stable = 8;

    /* renamed from: mPinPromptViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mPinPromptViewModel;
    private final ActivityResultLauncher<Intent> resultLauncher;
    private final int infoImage = R.drawable.illustration_mfa_biometric;
    private final String infoTitle = MfSSmithersKey.INSTANCE.m14370getMfaConnectDevicePinRequiredTitleJxLJQgU();
    private final String infoCaption = MfSSmithersKey.INSTANCE.m14368getMfaConnectDevicePinRequiredCaptionJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU();
    private final Function0<Unit> ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequirePassCodeAfterSignUpFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaContinueCallback$lambda$0;
            ctaContinueCallback$lambda$0 = RegisterDeviceRequirePassCodeAfterSignUpFragment.ctaContinueCallback$lambda$0(RegisterDeviceRequirePassCodeAfterSignUpFragment.this);
            return ctaContinueCallback$lambda$0;
        }
    };

    public RegisterDeviceRequirePassCodeAfterSignUpFragment() {
        final RegisterDeviceRequirePassCodeAfterSignUpFragment registerDeviceRequirePassCodeAfterSignUpFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequirePassCodeAfterSignUpFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mPinPromptViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PinPromptViewModel>() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequirePassCodeAfterSignUpFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.pinPrompt.PinPromptViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final PinPromptViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function0;
                Function0 function05 = function02;
                Function0 function06 = function03;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(PinPromptViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequirePassCodeAfterSignUpFragment$$ExternalSyntheticLambda2
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                RegisterDeviceRequirePassCodeAfterSignUpFragment.resultLauncher$lambda$1(RegisterDeviceRequirePassCodeAfterSignUpFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.resultLauncher = registerForActivityResult;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPromptFragment
    public int getInfoImage() {
        return this.infoImage;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPromptFragment
    /* renamed from: getInfoTitle-JxLJQgU, reason: from getter */
    public String getInfoTitle() {
        return this.infoTitle;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPromptFragment
    /* renamed from: getInfoCaption-JxLJQgU, reason: from getter */
    public String getInfoCaption() {
        return this.infoCaption;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaContinueLabel-JxLJQgU, reason: from getter */
    public String getCtaContinueLabel() {
        return this.ctaContinueLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaContinueCallback() {
        return this.ctaContinueCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaContinueCallback$lambda$0(RegisterDeviceRequirePassCodeAfterSignUpFragment registerDeviceRequirePassCodeAfterSignUpFragment) {
        registerDeviceRequirePassCodeAfterSignUpFragment.getMPinPromptViewModel().onPinCreation();
        PassCodeActivity.INSTANCE.launchForResult(registerDeviceRequirePassCodeAfterSignUpFragment, registerDeviceRequirePassCodeAfterSignUpFragment.resultLauncher, PassCodeActivity.Mode.SetPin);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.MfaEnrollmentPasscode;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final PinPromptViewModel getMPinPromptViewModel() {
        return (PinPromptViewModel) this.mPinPromptViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resultLauncher$lambda$1(RegisterDeviceRequirePassCodeAfterSignUpFragment registerDeviceRequirePassCodeAfterSignUpFragment, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getResultCode() == -1) {
            registerDeviceRequirePassCodeAfterSignUpFragment.continueFlow();
        }
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPromptFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View onCreateView = super.onCreateView(inflater, container, savedInstanceState);
        PinPromptViewModel mPinPromptViewModel = getMPinPromptViewModel();
        Context context = onCreateView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        mPinPromptViewModel.checkForBiometrics(context);
        return onCreateView;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPromptFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getMPinPromptViewModel().disablePromptForPasscodeSetup();
        HeaderIconMarkdown headerIconMarkdown = getBinding().mfaPromptHeader;
        HeaderIconMarkdown.setIcon$default(headerIconMarkdown, getMPinPromptViewModel().getPinPromptIllustration(), null, 2, null);
        HeaderIconMarkdown headerIconMarkdown2 = headerIconMarkdown;
        HeaderBaseMarkdown.setTitle$default(headerIconMarkdown2, getMPinPromptViewModel().getPinPromptHeaderTitle(), 0, 2, null);
        HeaderBaseMarkdown.setMarkdown$default(headerIconMarkdown2, getMPinPromptViewModel().getPinPromptHeaderMarkdown(), 0, Integer.valueOf(com.moneyfarm.designSystem.R.color.TextParagraphRegular), 2, null);
        ButtonSimple buttonSimple = getBinding().mfaPromptCTASkip;
        buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        ButtonSimple.setText$default(buttonSimple, getMPinPromptViewModel().getPinPromptCtaSkip(), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequirePassCodeAfterSignUpFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegisterDeviceRequirePassCodeAfterSignUpFragment.onViewCreated$lambda$5$lambda$4(RegisterDeviceRequirePassCodeAfterSignUpFragment.this, view2);
            }
        });
        ButtonSimple btnContinue = getParent().getBtnContinue();
        if (btnContinue != null) {
            ButtonSimple.setText$default(btnContinue, getMPinPromptViewModel().getPinPromptCtaCreate(), false, 2, null);
            btnContinue.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$5$lambda$4(RegisterDeviceRequirePassCodeAfterSignUpFragment registerDeviceRequirePassCodeAfterSignUpFragment, View view) {
        registerDeviceRequirePassCodeAfterSignUpFragment.getMPinPromptViewModel().onPinCreationSkipped();
        registerDeviceRequirePassCodeAfterSignUpFragment.continueFlow();
    }

    private final void continueFlow() {
        getParent().goNext();
    }
}
