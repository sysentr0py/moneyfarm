package com.moneyfarm.sections.mfa.fragments.registerDevice;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import arrow.core.Either;
import com.auth0.android.guardian.sdk.Enrollment;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.SettingsViewModel;
import com.moneyfarm.sections.dashboard.DashboardActivity;
import com.moneyfarm.sections.mfa.fragments.abs.AbsPromptFragment;
import com.moneyfarm.sections.permissionsPrompt.NotificationsPermissionPromptViewModel;
import com.moneyfarm.ui.ButtonSimple;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u001a\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020\u0015H\u0002J\b\u0010,\u001a\u00020\u0015H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\r\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u0016\u0010\u0011\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0012\u0010\u000bR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u001c\u0010\u001a\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u001c0\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\"\u0010#¨\u0006-"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment;", "Lcom/moneyfarm/sections/mfa/fragments/abs/AbsPromptFragment;", "<init>", "()V", "infoImage", "", "getInfoImage", "()I", "infoTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInfoTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "infoCaption", "getInfoCaption-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "ctaSecondaryLabel", "getCtaSecondaryLabel-JxLJQgU", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "ctaSecondaryCallback", "getCtaSecondaryCallback", "activityResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "mViewModel", "Lcom/moneyfarm/sections/permissionsPrompt/NotificationsPermissionPromptViewModel;", "getMViewModel", "()Lcom/moneyfarm/sections/permissionsPrompt/NotificationsPermissionPromptViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "continueFlow", "enrollDeviceForPushNotifications", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment extends AbsPromptFragment {
    public static final int $stable = 8;
    private final ActivityResultLauncher<String> activityResultLauncher;

    /* renamed from: mViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mViewModel;
    private final int infoImage = R.drawable.illustration_mfa_push_notifications;
    private final String infoTitle = MfSSmithersKey.INSTANCE.m16990getSetupPromptNotificationsHeaderTitleJxLJQgU();
    private final String infoCaption = MfSSmithersKey.INSTANCE.m16989getSetupPromptNotificationsHeaderMarkdownJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m16987getSetupPromptNotificationsCtaContinueJxLJQgU();
    private final String ctaSecondaryLabel = MfSSmithersKey.INSTANCE.m16988getSetupPromptNotificationsCtaSkipJxLJQgU();
    private final Function0<Unit> ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaContinueCallback$lambda$0;
            ctaContinueCallback$lambda$0 = RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment.ctaContinueCallback$lambda$0(RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment.this);
            return ctaContinueCallback$lambda$0;
        }
    };
    private final Function0<Unit> ctaSecondaryCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaSecondaryCallback$lambda$1;
            ctaSecondaryCallback$lambda$1 = RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment.ctaSecondaryCallback$lambda$1(RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment.this);
            return ctaSecondaryCallback$lambda$1;
        }
    };

    public RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment() {
        ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment$$ExternalSyntheticLambda5
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment.activityResultLauncher$lambda$2(RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment.this, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.activityResultLauncher = registerForActivityResult;
        final RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment registerDeviceRequireNotificationsPermissionAfterSignUpFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<NotificationsPermissionPromptViewModel>() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.permissionsPrompt.NotificationsPermissionPromptViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final NotificationsPermissionPromptViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(NotificationsPermissionPromptViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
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
    /* renamed from: getCtaSecondaryLabel-JxLJQgU, reason: from getter */
    public String getCtaSecondaryLabel() {
        return this.ctaSecondaryLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaContinueCallback() {
        return this.ctaContinueCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaContinueCallback$lambda$0(RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment registerDeviceRequireNotificationsPermissionAfterSignUpFragment) {
        registerDeviceRequireNotificationsPermissionAfterSignUpFragment.getMViewModel().onNotificationsPermissionConfirmed();
        if (Build.VERSION.SDK_INT >= 33) {
            PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
            Context requireContext = registerDeviceRequireNotificationsPermissionAfterSignUpFragment.getParent().requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            if (companion.canPostNotifications(requireContext)) {
                ctaContinueCallback$lambda$0$proceed(registerDeviceRequireNotificationsPermissionAfterSignUpFragment);
            } else {
                PermissionUtils.INSTANCE.requestPermissionPostNotifications(registerDeviceRequireNotificationsPermissionAfterSignUpFragment.getActivity(), registerDeviceRequireNotificationsPermissionAfterSignUpFragment.activityResultLauncher);
            }
        } else {
            ctaContinueCallback$lambda$0$proceed(registerDeviceRequireNotificationsPermissionAfterSignUpFragment);
        }
        return Unit.INSTANCE;
    }

    private static final void ctaContinueCallback$lambda$0$proceed(RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment registerDeviceRequireNotificationsPermissionAfterSignUpFragment) {
        if (Datamanager.INSTANCE.usePin()) {
            registerDeviceRequireNotificationsPermissionAfterSignUpFragment.enrollDeviceForPushNotifications();
        } else {
            registerDeviceRequireNotificationsPermissionAfterSignUpFragment.getMVM().persistPhoneNumber();
        }
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaSecondaryCallback() {
        return this.ctaSecondaryCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaSecondaryCallback$lambda$1(RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment registerDeviceRequireNotificationsPermissionAfterSignUpFragment) {
        registerDeviceRequireNotificationsPermissionAfterSignUpFragment.getMViewModel().onNotificationsPermissionSkipped();
        registerDeviceRequireNotificationsPermissionAfterSignUpFragment.getMVM().persistPhoneNumber();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void activityResultLauncher$lambda$2(RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment registerDeviceRequireNotificationsPermissionAfterSignUpFragment, Boolean isGranted) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        if (isGranted.booleanValue()) {
            registerDeviceRequireNotificationsPermissionAfterSignUpFragment.getMViewModel().onNotificationsPermissionGranted();
        } else {
            registerDeviceRequireNotificationsPermissionAfterSignUpFragment.getMViewModel().onNotificationsPermissionDenied();
        }
        if (isGranted.booleanValue() && Datamanager.INSTANCE.usePin()) {
            registerDeviceRequireNotificationsPermissionAfterSignUpFragment.enrollDeviceForPushNotifications();
        } else {
            registerDeviceRequireNotificationsPermissionAfterSignUpFragment.getMVM().persistPhoneNumber();
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.MfaEnrollmentNotificationsPermission;
    }

    private final NotificationsPermissionPromptViewModel getMViewModel() {
        return (NotificationsPermissionPromptViewModel) this.mViewModel.getValue();
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPromptFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getBinding().mfaPromptCTASkip.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        getMVM().getPersistPhoneNumberLiveData().observe(getViewLifecycleOwner(), new RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$3;
                onViewCreated$lambda$3 = RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment.onViewCreated$lambda$3(RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment.this, (Either) obj);
                return onViewCreated$lambda$3;
            }
        }));
        LiveEvent<String> recoveryLiveEvent = getMSettingsViewModel().getRecoveryLiveEvent();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        recoveryLiveEvent.observe(viewLifecycleOwner, new RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$4;
                onViewCreated$lambda$4 = RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment.onViewCreated$lambda$4(RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment.this, (String) obj);
                return onViewCreated$lambda$4;
            }
        }));
        LiveEvent<LiveDataResult<Enrollment>> guardianEnrollmentLiveEvent = getMSettingsViewModel().getGuardianEnrollmentLiveEvent();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        guardianEnrollmentLiveEvent.observe(viewLifecycleOwner2, new RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$5;
                onViewCreated$lambda$5 = RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment.onViewCreated$lambda$5(RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment.this, (LiveDataResult) obj);
                return onViewCreated$lambda$5;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment registerDeviceRequireNotificationsPermissionAfterSignUpFragment, Either either) {
        registerDeviceRequireNotificationsPermissionAfterSignUpFragment.getParent().setLoading(false);
        registerDeviceRequireNotificationsPermissionAfterSignUpFragment.continueFlow();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4(RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment registerDeviceRequireNotificationsPermissionAfterSignUpFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SettingsViewModel mSettingsViewModel = registerDeviceRequireNotificationsPermissionAfterSignUpFragment.getMSettingsViewModel();
        Context requireContext = registerDeviceRequireNotificationsPermissionAfterSignUpFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        mSettingsViewModel.continueDeviceEnrolling(requireContext);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$5(RegisterDeviceRequireNotificationsPermissionAfterSignUpFragment registerDeviceRequireNotificationsPermissionAfterSignUpFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof LiveDataResult.Loading) {
            registerDeviceRequireNotificationsPermissionAfterSignUpFragment.getParent().setLoading(true);
        } else {
            if (!(it instanceof LiveDataResult.Success) && !(it instanceof LiveDataResult.ErrorException) && !(it instanceof LiveDataResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            registerDeviceRequireNotificationsPermissionAfterSignUpFragment.getMVM().onEnd();
            registerDeviceRequireNotificationsPermissionAfterSignUpFragment.getParent().setLoading(false);
            registerDeviceRequireNotificationsPermissionAfterSignUpFragment.getMVM().persistPhoneNumber();
        }
        return Unit.INSTANCE;
    }

    private final void continueFlow() {
        DashboardActivity.INSTANCE.launch(getActivity());
    }

    private final void enrollDeviceForPushNotifications() {
        getParent().setLoading(true);
        SettingsViewModel mSettingsViewModel = getMSettingsViewModel();
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        String password = getMVM().getPassword();
        if (password == null) {
            password = "";
        }
        mSettingsViewModel.enrollDevice(requireContext, password);
    }
}
