package com.moneyfarm.sections.mfa.fragments;

import android.content.Context;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.auth0.android.guardian.sdk.Enrollment;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.fragments.AbsPage;
import com.moneyfarm.fragments.AbsPagerFragment;
import com.moneyfarm.fragments.AbsPagerWrapperFragment;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.SettingsViewModel;
import com.moneyfarm.sections.mfa.MFAMode;
import com.moneyfarm.sections.mfa.MFAViewModel;
import com.moneyfarm.sections.mfa.fragments.bindDevice.BindDeviceQrCodeScanFragment;
import com.moneyfarm.sections.mfa.fragments.bindDevice.BindDeviceRequirePassCodeFragment;
import com.moneyfarm.sections.mfa.fragments.login.LoginRecoveryCodeSummaryFragment;
import com.moneyfarm.sections.mfa.fragments.login.LoginWithOTPFragment;
import com.moneyfarm.sections.mfa.fragments.login.LoginWithPushNotificationFragment;
import com.moneyfarm.sections.mfa.fragments.login.LoginWithRecoveryCodeFragment;
import com.moneyfarm.sections.mfa.fragments.login.LoginWithSMSFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceConfirmAfterSignInFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceConfirmFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceConfirmPushOnlyFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceConfirmSmsOnlyFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceIntroAfterSignInFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceIntroFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceIntroPushAfterSignInFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceIntroPushOnlyFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceIntroSmsOnlyFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePasswordFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberAfterSignInFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberAfterSignUpFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberSmsOnlyFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRecoveryCodeSummaryAfterSignInFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRecoveryCodeSummaryFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignInFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequirePassCodeAfterSignInFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequirePassCodeAfterSignUpFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequirePassCodeFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSAfterSignInFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSAfterSignUpFragment;
import com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment;
import com.moneyfarm.sections.mfa.fragments.removeDevice.RemoveDeviceConfirmFragment;
import com.moneyfarm.sections.mfa.fragments.removeDevice.RemoveDevicePasswordFragment;
import com.moneyfarm.sections.signup.AuthorizationViewModel;
import com.moneyfarm.ui.ButtonSimple;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: AbsMFAFragment.kt */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001:\u0001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u001dH\u0016J\n\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u0010.\u001a\u00020%H\u0016J\b\u0010/\u001a\u000200H\u0014J\b\u00101\u001a\u00020%H\u0004J\n\u0010:\u001a\u0004\u0018\u00010-H\u0016J\u0010\u0010;\u001a\u00020%2\u0006\u0010<\u001a\u00020=H\u0016J\u0018\u0010>\u001a\u00020%2\u0006\u0010?\u001a\u00020@2\b\b\u0002\u0010A\u001a\u000200R!\u0010\u0004\u001a\u00020\u00058FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR!\u0010\u000b\u001a\u00020\f8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\n\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000e\u0010\u000fR!\u0010\u0011\u001a\u00020\u00128FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\n\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\u00020\u0018X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001fX\u0096\u0004¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020\u001fX\u0096\u0004¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b)\u0010!R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020%0$X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\"\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001050403X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\"\u00108\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001050403X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u00107¨\u0006C"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/AbsMFAFragment;", "Lcom/moneyfarm/fragments/AbsPagerFragment;", "<init>", "()V", "mVM", "Lcom/moneyfarm/sections/mfa/MFAViewModel;", "getMVM$annotations", "getMVM", "()Lcom/moneyfarm/sections/mfa/MFAViewModel;", "mVM$delegate", "Lkotlin/Lazy;", "mSettingsViewModel", "Lcom/moneyfarm/sections/account/security/SettingsViewModel;", "getMSettingsViewModel$annotations", "getMSettingsViewModel", "()Lcom/moneyfarm/sections/account/security/SettingsViewModel;", "mSettingsViewModel$delegate", "mAuthorizationViewModel", "Lcom/moneyfarm/sections/signup/AuthorizationViewModel;", "getMAuthorizationViewModel$annotations", "getMAuthorizationViewModel", "()Lcom/moneyfarm/sections/signup/AuthorizationViewModel;", "mAuthorizationViewModel$delegate", "parent", "Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "getParent", "()Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "setParent", "(Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;)V", "Lcom/moneyfarm/fragments/AbsPagerFragment$IPagerFragmentParent;", "ctaContinueLabel", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getCtaContinueLabel-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "ctaSecondaryLabel", "getCtaSecondaryLabel-JxLJQgU", "ctaSecondaryCallback", "getCtaSecondaryCallback", "getBtnContinueLabel", "", "onContinue", "isContinueEnabled", "", "checkContinue", "mEnrollmentObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/auth0/android/guardian/sdk/Enrollment;", "getMEnrollmentObserver", "()Landroidx/lifecycle/Observer;", "mDeleteEnrollmentObserver", "getMDeleteEnrollmentObserver", "getTitle", "onAttach", "context", "Landroid/content/Context;", "replaceCurrentPage", "replaceWith", "Lcom/moneyfarm/sections/mfa/fragments/AbsMFAFragment$Page;", "clearPreviousPages", "Page", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsMFAFragment extends AbsPagerFragment {
    public static final int $stable = 8;
    private final Function0<Unit> ctaContinueCallback;
    private final String ctaContinueLabel;
    private final Function0<Unit> ctaSecondaryCallback;
    private final String ctaSecondaryLabel;

    /* renamed from: mAuthorizationViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mAuthorizationViewModel;
    private final Observer<LiveDataResult<Enrollment>> mDeleteEnrollmentObserver;
    private final Observer<LiveDataResult<Enrollment>> mEnrollmentObserver;

    /* renamed from: mSettingsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mSettingsViewModel;

    /* renamed from: mVM$delegate, reason: from kotlin metadata */
    private final Lazy mVM;
    protected AbsPagerWrapperFragment parent;

    /* compiled from: AbsMFAFragment.kt */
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
                iArr[MFAMode.RegisterDeviceSmsOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MFAMode.RegisterDeviceAfterSignIn.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MFAMode.RegisterDeviceAfterSignUp.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MFAMode.RegisterDevicePushOnly.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void getMAuthorizationViewModel$annotations() {
    }

    public static /* synthetic */ void getMSettingsViewModel$annotations() {
    }

    public static /* synthetic */ void getMVM$annotations() {
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public String getTitle() {
        return null;
    }

    protected boolean isContinueEnabled() {
        return true;
    }

    public AbsMFAFragment() {
        final AbsMFAFragment absMFAFragment = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.mfa.fragments.AbsMFAFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mVM = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<MFAViewModel>() { // from class: com.moneyfarm.sections.mfa.fragments.AbsMFAFragment$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.mfa.MFAViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final MFAViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function0;
                Function0 function05 = function02;
                Function0 function06 = function03;
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) function04.invoke();
                ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
                if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                    ComponentActivity componentActivity = viewModelStoreOwner instanceof ComponentActivity ? (ComponentActivity) viewModelStoreOwner : null;
                    if (componentActivity != null) {
                        defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(MFAViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        final Function0<FragmentActivity> function04 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.mfa.fragments.AbsMFAFragment$special$$inlined$activityViewModel$default$3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        this.mSettingsViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<SettingsViewModel>() { // from class: com.moneyfarm.sections.mfa.fragments.AbsMFAFragment$special$$inlined$activityViewModel$default$4
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.account.security.SettingsViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final SettingsViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function05 = function04;
                Function0 function06 = function02;
                Function0 function07 = function03;
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) function05.invoke();
                ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
                if (function06 == null || (defaultViewModelCreationExtras = (CreationExtras) function06.invoke()) == null) {
                    ComponentActivity componentActivity = viewModelStoreOwner instanceof ComponentActivity ? (ComponentActivity) viewModelStoreOwner : null;
                    if (componentActivity != null) {
                        defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(SettingsViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function07, 4, null);
            }
        });
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.mfa.fragments.AbsMFAFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.mAuthorizationViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<AuthorizationViewModel>() { // from class: com.moneyfarm.sections.mfa.fragments.AbsMFAFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.signup.AuthorizationViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final AuthorizationViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function06 = function05;
                Function0 function07 = function02;
                Function0 function08 = function03;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function06.invoke()).getViewModelStore();
                if (function07 == null || (defaultViewModelCreationExtras = (CreationExtras) function07.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(AuthorizationViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function08, 4, null);
            }
        });
        this.ctaContinueLabel = MfSSmithersKey.INSTANCE.m17584getUndefinedJxLJQgU();
        this.ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.AbsMFAFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        };
        this.ctaSecondaryLabel = MfSSmithersKey.INSTANCE.m17584getUndefinedJxLJQgU();
        this.ctaSecondaryCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.AbsMFAFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        };
        this.mEnrollmentObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.AbsMFAFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AbsMFAFragment.mEnrollmentObserver$lambda$2(AbsMFAFragment.this, (LiveDataResult) obj);
            }
        };
        this.mDeleteEnrollmentObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.AbsMFAFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AbsMFAFragment.mDeleteEnrollmentObserver$lambda$3(AbsMFAFragment.this, (LiveDataResult) obj);
            }
        };
    }

    public final MFAViewModel getMVM() {
        return (MFAViewModel) this.mVM.getValue();
    }

    public final SettingsViewModel getMSettingsViewModel() {
        return (SettingsViewModel) this.mSettingsViewModel.getValue();
    }

    public final AuthorizationViewModel getMAuthorizationViewModel() {
        return (AuthorizationViewModel) this.mAuthorizationViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public final AbsPagerWrapperFragment getParent() {
        AbsPagerWrapperFragment absPagerWrapperFragment = this.parent;
        if (absPagerWrapperFragment != null) {
            return absPagerWrapperFragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parent");
        return null;
    }

    /* renamed from: setParent, reason: collision with other method in class */
    protected final void m19859setParent(AbsPagerWrapperFragment absPagerWrapperFragment) {
        Intrinsics.checkNotNullParameter(absPagerWrapperFragment, "<set-?>");
        this.parent = absPagerWrapperFragment;
    }

    public final AbsPagerFragment setParent(AbsPagerWrapperFragment parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        m19859setParent(parent);
        return this;
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public AbsPagerFragment.IPagerFragmentParent getParent() {
        return getParent();
    }

    /* renamed from: getCtaContinueLabel-JxLJQgU, reason: not valid java name and from getter */
    public String getCtaContinueLabel() {
        return this.ctaContinueLabel;
    }

    public Function0<Unit> getCtaContinueCallback() {
        return this.ctaContinueCallback;
    }

    /* renamed from: getCtaSecondaryLabel-JxLJQgU, reason: not valid java name and from getter */
    public String getCtaSecondaryLabel() {
        return this.ctaSecondaryLabel;
    }

    public Function0<Unit> getCtaSecondaryCallback() {
        return this.ctaSecondaryCallback;
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public String getBtnContinueLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(getCtaContinueLabel(), new MfSParam[0]);
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public void onContinue() {
        getCtaContinueCallback().invoke();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void checkContinue() {
        ButtonSimple btnContinue = getParent().getBtnContinue(getParent().getView());
        if (btnContinue != null) {
            btnContinue.setEnabled(isContinueEnabled());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Observer<LiveDataResult<Enrollment>> getMEnrollmentObserver() {
        return this.mEnrollmentObserver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mEnrollmentObserver$lambda$2(AbsMFAFragment absMFAFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof LiveDataResult.Loading) {
            absMFAFragment.getParent().setLoading(true);
            return;
        }
        if (it instanceof LiveDataResult.Success) {
            absMFAFragment.getParent().setLoading(false);
            FragmentActivity activity = absMFAFragment.getActivity();
            if (activity != null) {
                activity.setResult(-1);
            }
            int i = WhenMappings.$EnumSwitchMapping$0[absMFAFragment.getMVM().getMode().ordinal()];
            if (i == 1 || i == 2 || i == 3 || i == 4) {
                absMFAFragment.getParent().goNext();
                return;
            }
            if (i == 5) {
                absMFAFragment.getParent().goTo(absMFAFragment.getParent().getPages().indexOf(Page.RegisterDeviceConfirmPushOnly));
                return;
            }
            throw new IllegalStateException("Shouldn't be here with the mode '" + absMFAFragment.getMVM().getMode() + ". Check your code!");
        }
        absMFAFragment.getParent().setLoading(false);
        MfAlertUtils.INSTANCE.showError(absMFAFragment.getActivity(), MfErrorEntity.EmptyError.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Observer<LiveDataResult<Enrollment>> getMDeleteEnrollmentObserver() {
        return this.mDeleteEnrollmentObserver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mDeleteEnrollmentObserver$lambda$3(AbsMFAFragment absMFAFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof LiveDataResult.Loading) {
            absMFAFragment.getParent().setLoading(true);
            return;
        }
        if (it instanceof LiveDataResult.Success) {
            absMFAFragment.getParent().setLoading(false);
            FragmentActivity activity = absMFAFragment.getActivity();
            if (activity != null) {
                activity.setResult(-1);
            }
            absMFAFragment.getParent().goNext();
            return;
        }
        absMFAFragment.getParent().setLoading(false);
        MfAlertUtils.INSTANCE.showError(absMFAFragment.getActivity(), MfErrorEntity.EmptyError.INSTANCE);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        getParent().setupToolbar(getMVM().getTitle(), navigationEnabled());
    }

    public static /* synthetic */ void replaceCurrentPage$default(AbsMFAFragment absMFAFragment, Page page, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: replaceCurrentPage");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        absMFAFragment.replaceCurrentPage(page, z);
    }

    public final void replaceCurrentPage(Page replaceWith, boolean clearPreviousPages) {
        Intrinsics.checkNotNullParameter(replaceWith, "replaceWith");
        getParent().replaceCurrentPage(replaceWith, clearPreviousPages);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AbsMFAFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020+H\u0016j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006-"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/AbsMFAFragment$Page;", "Lcom/moneyfarm/fragments/AbsPage;", "", "<init>", "(Ljava/lang/String;I)V", "BindDeviceRequirePassCode", "BindDeviceQrCodeScan", "RegisterDeviceIntro", "RegisterDeviceIntroAfterSignIn", "RegisterDeviceIntroPushAfterSignIn", "RegisterDeviceIntroPushOnly", "RegisterDeviceIntroSmsOnly", "RegisterDeviceRequirePassCode", "RegisterDeviceRequirePassCodeAfterSignIn", "RegisterDeviceRequirePassCodeAfterSignUp", "RegisterDeviceRequireNotificationPermissionAfterSignIn", "RegisterDeviceRequireNotificationPermissionAfterSignUp", "RegisterDevicePassword", "RegisterDevicePhoneNumber", "RegisterDevicePhoneNumberSmsOnly", "RegisterDevicePhoneNumberAfterSignIn", "RegisterDevicePhoneNumberAfterSignUp", "RegisterDeviceVerifySMS", "RegisterDeviceVerifySMSAfterSignIn", "RegisterDeviceVerifySMSAfterSignUp", "RegisterDeviceRecoveryCodeSummary", "RegisterDeviceRecoveryCodeSummaryAfterSignIn", "RegisterDeviceConfirm", "RegisterDeviceConfirmAfterSignIn", "RegisterDeviceConfirmPushOnly", "RegisterDeviceConfirmSmsOnly", "RemoveDevicePassword", "RemoveDeviceConfirm", "LoginWithOTP", "LoginWithPushNotification", "LoginWithRecoveryCode", "LoginWithSMS", "LoginRecoveryCodeSummary", "getFragment", "Lcom/moneyfarm/fragments/AbsPagerFragment;", "parent", "Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "noHistory", "", "clearStackAfterCompletion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Page implements AbsPage {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Page[] $VALUES;
        public static final Page BindDeviceRequirePassCode = new Page("BindDeviceRequirePassCode", 0);
        public static final Page BindDeviceQrCodeScan = new Page("BindDeviceQrCodeScan", 1);
        public static final Page RegisterDeviceIntro = new Page("RegisterDeviceIntro", 2);
        public static final Page RegisterDeviceIntroAfterSignIn = new Page("RegisterDeviceIntroAfterSignIn", 3);
        public static final Page RegisterDeviceIntroPushAfterSignIn = new Page("RegisterDeviceIntroPushAfterSignIn", 4);
        public static final Page RegisterDeviceIntroPushOnly = new Page("RegisterDeviceIntroPushOnly", 5);
        public static final Page RegisterDeviceIntroSmsOnly = new Page("RegisterDeviceIntroSmsOnly", 6);
        public static final Page RegisterDeviceRequirePassCode = new Page("RegisterDeviceRequirePassCode", 7);
        public static final Page RegisterDeviceRequirePassCodeAfterSignIn = new Page("RegisterDeviceRequirePassCodeAfterSignIn", 8);
        public static final Page RegisterDeviceRequirePassCodeAfterSignUp = new Page("RegisterDeviceRequirePassCodeAfterSignUp", 9);
        public static final Page RegisterDeviceRequireNotificationPermissionAfterSignIn = new Page("RegisterDeviceRequireNotificationPermissionAfterSignIn", 10);
        public static final Page RegisterDeviceRequireNotificationPermissionAfterSignUp = new Page("RegisterDeviceRequireNotificationPermissionAfterSignUp", 11);
        public static final Page RegisterDevicePassword = new Page("RegisterDevicePassword", 12);
        public static final Page RegisterDevicePhoneNumber = new Page("RegisterDevicePhoneNumber", 13);
        public static final Page RegisterDevicePhoneNumberSmsOnly = new Page("RegisterDevicePhoneNumberSmsOnly", 14);
        public static final Page RegisterDevicePhoneNumberAfterSignIn = new Page("RegisterDevicePhoneNumberAfterSignIn", 15);
        public static final Page RegisterDevicePhoneNumberAfterSignUp = new Page("RegisterDevicePhoneNumberAfterSignUp", 16);
        public static final Page RegisterDeviceVerifySMS = new Page("RegisterDeviceVerifySMS", 17);
        public static final Page RegisterDeviceVerifySMSAfterSignIn = new Page("RegisterDeviceVerifySMSAfterSignIn", 18);
        public static final Page RegisterDeviceVerifySMSAfterSignUp = new Page("RegisterDeviceVerifySMSAfterSignUp", 19);
        public static final Page RegisterDeviceRecoveryCodeSummary = new Page("RegisterDeviceRecoveryCodeSummary", 20);
        public static final Page RegisterDeviceRecoveryCodeSummaryAfterSignIn = new Page("RegisterDeviceRecoveryCodeSummaryAfterSignIn", 21);
        public static final Page RegisterDeviceConfirm = new Page("RegisterDeviceConfirm", 22);
        public static final Page RegisterDeviceConfirmAfterSignIn = new Page("RegisterDeviceConfirmAfterSignIn", 23);
        public static final Page RegisterDeviceConfirmPushOnly = new Page("RegisterDeviceConfirmPushOnly", 24);
        public static final Page RegisterDeviceConfirmSmsOnly = new Page("RegisterDeviceConfirmSmsOnly", 25);
        public static final Page RemoveDevicePassword = new Page("RemoveDevicePassword", 26);
        public static final Page RemoveDeviceConfirm = new Page("RemoveDeviceConfirm", 27);
        public static final Page LoginWithOTP = new Page("LoginWithOTP", 28);
        public static final Page LoginWithPushNotification = new Page("LoginWithPushNotification", 29);
        public static final Page LoginWithRecoveryCode = new Page("LoginWithRecoveryCode", 30);
        public static final Page LoginWithSMS = new Page("LoginWithSMS", 31);
        public static final Page LoginRecoveryCodeSummary = new Page("LoginRecoveryCodeSummary", 32);

        /* compiled from: AbsMFAFragment.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Page.values().length];
                try {
                    iArr[Page.BindDeviceRequirePassCode.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Page.BindDeviceQrCodeScan.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Page.RegisterDeviceIntro.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Page.RegisterDeviceIntroAfterSignIn.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Page.RegisterDeviceIntroPushAfterSignIn.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Page.RegisterDeviceIntroPushOnly.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[Page.RegisterDeviceIntroSmsOnly.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[Page.RegisterDeviceRequirePassCode.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[Page.RegisterDeviceRequirePassCodeAfterSignIn.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[Page.RegisterDeviceRequirePassCodeAfterSignUp.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[Page.RegisterDeviceRequireNotificationPermissionAfterSignIn.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[Page.RegisterDeviceRequireNotificationPermissionAfterSignUp.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[Page.RegisterDevicePassword.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[Page.RegisterDevicePhoneNumber.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[Page.RegisterDevicePhoneNumberSmsOnly.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[Page.RegisterDevicePhoneNumberAfterSignIn.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[Page.RegisterDevicePhoneNumberAfterSignUp.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[Page.RegisterDeviceVerifySMS.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[Page.RegisterDeviceVerifySMSAfterSignIn.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[Page.RegisterDeviceVerifySMSAfterSignUp.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                try {
                    iArr[Page.RegisterDeviceRecoveryCodeSummary.ordinal()] = 21;
                } catch (NoSuchFieldError unused21) {
                }
                try {
                    iArr[Page.RegisterDeviceRecoveryCodeSummaryAfterSignIn.ordinal()] = 22;
                } catch (NoSuchFieldError unused22) {
                }
                try {
                    iArr[Page.RegisterDeviceConfirm.ordinal()] = 23;
                } catch (NoSuchFieldError unused23) {
                }
                try {
                    iArr[Page.RegisterDeviceConfirmAfterSignIn.ordinal()] = 24;
                } catch (NoSuchFieldError unused24) {
                }
                try {
                    iArr[Page.RegisterDeviceConfirmPushOnly.ordinal()] = 25;
                } catch (NoSuchFieldError unused25) {
                }
                try {
                    iArr[Page.RegisterDeviceConfirmSmsOnly.ordinal()] = 26;
                } catch (NoSuchFieldError unused26) {
                }
                try {
                    iArr[Page.RemoveDevicePassword.ordinal()] = 27;
                } catch (NoSuchFieldError unused27) {
                }
                try {
                    iArr[Page.RemoveDeviceConfirm.ordinal()] = 28;
                } catch (NoSuchFieldError unused28) {
                }
                try {
                    iArr[Page.LoginWithOTP.ordinal()] = 29;
                } catch (NoSuchFieldError unused29) {
                }
                try {
                    iArr[Page.LoginWithPushNotification.ordinal()] = 30;
                } catch (NoSuchFieldError unused30) {
                }
                try {
                    iArr[Page.LoginWithRecoveryCode.ordinal()] = 31;
                } catch (NoSuchFieldError unused31) {
                }
                try {
                    iArr[Page.LoginWithSMS.ordinal()] = 32;
                } catch (NoSuchFieldError unused32) {
                }
                try {
                    iArr[Page.LoginRecoveryCodeSummary.ordinal()] = 33;
                } catch (NoSuchFieldError unused33) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ Page[] $values() {
            return new Page[]{BindDeviceRequirePassCode, BindDeviceQrCodeScan, RegisterDeviceIntro, RegisterDeviceIntroAfterSignIn, RegisterDeviceIntroPushAfterSignIn, RegisterDeviceIntroPushOnly, RegisterDeviceIntroSmsOnly, RegisterDeviceRequirePassCode, RegisterDeviceRequirePassCodeAfterSignIn, RegisterDeviceRequirePassCodeAfterSignUp, RegisterDeviceRequireNotificationPermissionAfterSignIn, RegisterDeviceRequireNotificationPermissionAfterSignUp, RegisterDevicePassword, RegisterDevicePhoneNumber, RegisterDevicePhoneNumberSmsOnly, RegisterDevicePhoneNumberAfterSignIn, RegisterDevicePhoneNumberAfterSignUp, RegisterDeviceVerifySMS, RegisterDeviceVerifySMSAfterSignIn, RegisterDeviceVerifySMSAfterSignUp, RegisterDeviceRecoveryCodeSummary, RegisterDeviceRecoveryCodeSummaryAfterSignIn, RegisterDeviceConfirm, RegisterDeviceConfirmAfterSignIn, RegisterDeviceConfirmPushOnly, RegisterDeviceConfirmSmsOnly, RemoveDevicePassword, RemoveDeviceConfirm, LoginWithOTP, LoginWithPushNotification, LoginWithRecoveryCode, LoginWithSMS, LoginRecoveryCodeSummary};
        }

        public static EnumEntries<Page> getEntries() {
            return $ENTRIES;
        }

        public static Page valueOf(String str) {
            return (Page) Enum.valueOf(Page.class, str);
        }

        public static Page[] values() {
            return (Page[]) $VALUES.clone();
        }

        private Page(String str, int i) {
        }

        @Override // com.moneyfarm.fragments.AbsPage
        public boolean isFunctionNode() {
            return super.isFunctionNode();
        }

        @Override // com.moneyfarm.fragments.AbsPage
        public boolean skip(AbsPagerWrapperFragment absPagerWrapperFragment) {
            return super.skip(absPagerWrapperFragment);
        }

        static {
            Page[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        @Override // com.moneyfarm.fragments.AbsPage
        public AbsPagerFragment getFragment(AbsPagerWrapperFragment parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return new BindDeviceRequirePassCodeFragment().setParent(parent);
                case 2:
                    return new BindDeviceQrCodeScanFragment().setParent(parent);
                case 3:
                    return new RegisterDeviceIntroFragment().setParent(parent);
                case 4:
                    return new RegisterDeviceIntroAfterSignInFragment().setParent(parent);
                case 5:
                    return new RegisterDeviceIntroPushAfterSignInFragment().setParent(parent);
                case 6:
                    return new RegisterDeviceIntroPushOnlyFragment().setParent(parent);
                case 7:
                    return new RegisterDeviceIntroSmsOnlyFragment().setParent(parent);
                case 8:
                    return new RegisterDeviceRequirePassCodeFragment().setParent(parent);
                case 9:
                    return new RegisterDeviceRequirePassCodeAfterSignInFragment().setParent(parent);
                case 10:
                    return new RegisterDeviceRequirePassCodeAfterSignUpFragment().setParent(parent);
                case 11:
                    return new RegisterDeviceRequireNotificationsPermissionAfterSignInFragment().setParent(parent);
                case 12:
                    return new RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment().setParent(parent);
                case 13:
                    return new RegisterDevicePasswordFragment().setParent(parent);
                case 14:
                    return new RegisterDevicePhoneNumberFragment().setParent(parent);
                case 15:
                    return new RegisterDevicePhoneNumberSmsOnlyFragment().setParent(parent);
                case 16:
                    return new RegisterDevicePhoneNumberAfterSignInFragment().setParent(parent);
                case 17:
                    return new RegisterDevicePhoneNumberAfterSignUpFragment().setParent(parent);
                case 18:
                    return new RegisterDeviceVerifySMSFragment().setParent(parent);
                case 19:
                    return new RegisterDeviceVerifySMSAfterSignInFragment().setParent(parent);
                case 20:
                    return new RegisterDeviceVerifySMSAfterSignUpFragment().setParent(parent);
                case 21:
                    return new RegisterDeviceRecoveryCodeSummaryFragment().setParent(parent);
                case 22:
                    return new RegisterDeviceRecoveryCodeSummaryAfterSignInFragment().setParent(parent);
                case 23:
                    return new RegisterDeviceConfirmFragment().setParent(parent);
                case 24:
                    return new RegisterDeviceConfirmAfterSignInFragment().setParent(parent);
                case 25:
                    return new RegisterDeviceConfirmPushOnlyFragment().setParent(parent);
                case 26:
                    return new RegisterDeviceConfirmSmsOnlyFragment().setParent(parent);
                case 27:
                    return new RemoveDevicePasswordFragment().setParent(parent);
                case 28:
                    return new RemoveDeviceConfirmFragment().setParent(parent);
                case 29:
                    return new LoginWithOTPFragment().setParent(parent);
                case 30:
                    return new LoginWithPushNotificationFragment().setParent(parent);
                case 31:
                    return new LoginWithRecoveryCodeFragment().setParent(parent);
                case 32:
                    return new LoginWithSMSFragment().setParent(parent);
                case 33:
                    return new LoginRecoveryCodeSummaryFragment().setParent(parent);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        @Override // com.moneyfarm.fragments.AbsPage
        public boolean noHistory() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            return i == 1 || i == 2;
        }

        @Override // com.moneyfarm.fragments.AbsPage
        public boolean clearStackAfterCompletion() {
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 27:
                    return true;
                case 17:
                case 25:
                case 26:
                default:
                    return false;
            }
        }
    }
}
