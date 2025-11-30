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
import com.auth0.android.guardian.sdk.Enrollment;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.SettingsViewModel;
import com.moneyfarm.sections.mfa.fragments.abs.AbsPromptFragment;
import com.moneyfarm.sections.permissionsPrompt.NotificationsPermissionPromptViewModel;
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

/* compiled from: RegisterDeviceRequireNotificationsPermissionAfterSignInFragment.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u001a\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010'\u001a\u00020\u0013H\u0002J\b\u0010(\u001a\u00020\u0013H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\r\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00180\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001f¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceRequireNotificationsPermissionAfterSignInFragment;", "Lcom/moneyfarm/sections/mfa/fragments/abs/AbsPromptFragment;", "<init>", "()V", "infoImage", "", "getInfoImage", "()I", "infoTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInfoTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "infoCaption", "getInfoCaption-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "activityResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "mViewModel", "Lcom/moneyfarm/sections/permissionsPrompt/NotificationsPermissionPromptViewModel;", "getMViewModel", "()Lcom/moneyfarm/sections/permissionsPrompt/NotificationsPermissionPromptViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "enrollDeviceForPushNotifications", "showNotificationsRationale", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RegisterDeviceRequireNotificationsPermissionAfterSignInFragment extends AbsPromptFragment {
    public static final int $stable = 8;
    private final ActivityResultLauncher<String> activityResultLauncher;

    /* renamed from: mViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mViewModel;
    private final int infoImage = R.drawable.illustration_mfa_push_notifications;
    private final String infoTitle = MfSSmithersKey.INSTANCE.m14373getMfaConnectDevicePushAuthorizationTitleJxLJQgU();
    private final String infoCaption = MfSSmithersKey.INSTANCE.m14371getMfaConnectDevicePushAuthorizationCaptionJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m14372getMfaConnectDevicePushAuthorizationConfirmJxLJQgU();
    private final Function0<Unit> ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignInFragment$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaContinueCallback$lambda$0;
            ctaContinueCallback$lambda$0 = RegisterDeviceRequireNotificationsPermissionAfterSignInFragment.ctaContinueCallback$lambda$0(RegisterDeviceRequireNotificationsPermissionAfterSignInFragment.this);
            return ctaContinueCallback$lambda$0;
        }
    };

    public RegisterDeviceRequireNotificationsPermissionAfterSignInFragment() {
        ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignInFragment$$ExternalSyntheticLambda3
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                RegisterDeviceRequireNotificationsPermissionAfterSignInFragment.activityResultLauncher$lambda$1(RegisterDeviceRequireNotificationsPermissionAfterSignInFragment.this, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.activityResultLauncher = registerForActivityResult;
        final RegisterDeviceRequireNotificationsPermissionAfterSignInFragment registerDeviceRequireNotificationsPermissionAfterSignInFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignInFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<NotificationsPermissionPromptViewModel>() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignInFragment$special$$inlined$viewModel$default$2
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
    public Function0<Unit> getCtaContinueCallback() {
        return this.ctaContinueCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaContinueCallback$lambda$0(RegisterDeviceRequireNotificationsPermissionAfterSignInFragment registerDeviceRequireNotificationsPermissionAfterSignInFragment) {
        registerDeviceRequireNotificationsPermissionAfterSignInFragment.getMViewModel().onNotificationsPermissionConfirmed();
        if (Build.VERSION.SDK_INT < 33) {
            registerDeviceRequireNotificationsPermissionAfterSignInFragment.enrollDeviceForPushNotifications();
        } else {
            PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
            Context requireContext = registerDeviceRequireNotificationsPermissionAfterSignInFragment.getParent().requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            if (companion.canPostNotifications(requireContext)) {
                registerDeviceRequireNotificationsPermissionAfterSignInFragment.enrollDeviceForPushNotifications();
            } else {
                PermissionUtils.INSTANCE.requestPermissionPostNotifications(registerDeviceRequireNotificationsPermissionAfterSignInFragment.getActivity(), registerDeviceRequireNotificationsPermissionAfterSignInFragment.activityResultLauncher);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void activityResultLauncher$lambda$1(RegisterDeviceRequireNotificationsPermissionAfterSignInFragment registerDeviceRequireNotificationsPermissionAfterSignInFragment, Boolean isGranted) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        if (isGranted.booleanValue()) {
            registerDeviceRequireNotificationsPermissionAfterSignInFragment.getMViewModel().onNotificationsPermissionGranted();
            registerDeviceRequireNotificationsPermissionAfterSignInFragment.enrollDeviceForPushNotifications();
        } else {
            registerDeviceRequireNotificationsPermissionAfterSignInFragment.showNotificationsRationale();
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
        LiveEvent<String> recoveryLiveEvent = getMSettingsViewModel().getRecoveryLiveEvent();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        recoveryLiveEvent.observe(viewLifecycleOwner, new RegisterDeviceRequireNotificationsPermissionAfterSignInFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignInFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$2;
                onViewCreated$lambda$2 = RegisterDeviceRequireNotificationsPermissionAfterSignInFragment.onViewCreated$lambda$2(RegisterDeviceRequireNotificationsPermissionAfterSignInFragment.this, (String) obj);
                return onViewCreated$lambda$2;
            }
        }));
        LiveEvent<LiveDataResult<Enrollment>> guardianEnrollmentLiveEvent = getMSettingsViewModel().getGuardianEnrollmentLiveEvent();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        guardianEnrollmentLiveEvent.observe(viewLifecycleOwner2, new RegisterDeviceRequireNotificationsPermissionAfterSignInFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignInFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$3;
                onViewCreated$lambda$3 = RegisterDeviceRequireNotificationsPermissionAfterSignInFragment.onViewCreated$lambda$3(RegisterDeviceRequireNotificationsPermissionAfterSignInFragment.this, (LiveDataResult) obj);
                return onViewCreated$lambda$3;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(RegisterDeviceRequireNotificationsPermissionAfterSignInFragment registerDeviceRequireNotificationsPermissionAfterSignInFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SettingsViewModel mSettingsViewModel = registerDeviceRequireNotificationsPermissionAfterSignInFragment.getMSettingsViewModel();
        Context requireContext = registerDeviceRequireNotificationsPermissionAfterSignInFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        mSettingsViewModel.continueDeviceEnrolling(requireContext);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(RegisterDeviceRequireNotificationsPermissionAfterSignInFragment registerDeviceRequireNotificationsPermissionAfterSignInFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof LiveDataResult.Loading) {
            registerDeviceRequireNotificationsPermissionAfterSignInFragment.getParent().setLoading(true);
        } else {
            if (!(it instanceof LiveDataResult.Success) && !(it instanceof LiveDataResult.ErrorException) && !(it instanceof LiveDataResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            registerDeviceRequireNotificationsPermissionAfterSignInFragment.getParent().setLoading(false);
            registerDeviceRequireNotificationsPermissionAfterSignInFragment.getParent().goNext();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enrollDeviceForPushNotifications() {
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

    private final void showNotificationsRationale() {
        showNotificationsRationaleBottomsheet(new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequireNotificationsPermissionAfterSignInFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit showNotificationsRationale$lambda$4;
                showNotificationsRationale$lambda$4 = RegisterDeviceRequireNotificationsPermissionAfterSignInFragment.showNotificationsRationale$lambda$4(RegisterDeviceRequireNotificationsPermissionAfterSignInFragment.this);
                return showNotificationsRationale$lambda$4;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showNotificationsRationale$lambda$4(RegisterDeviceRequireNotificationsPermissionAfterSignInFragment registerDeviceRequireNotificationsPermissionAfterSignInFragment) {
        registerDeviceRequireNotificationsPermissionAfterSignInFragment.getMViewModel().onNotificationsPermissionDenied();
        registerDeviceRequireNotificationsPermissionAfterSignInFragment.getMVM().setSkippedPushSetup(true);
        registerDeviceRequireNotificationsPermissionAfterSignInFragment.getParent().goNext();
        return Unit.INSTANCE;
    }
}
