package com.moneyfarm.sections.account.security;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.BiometricUtils;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.data.publicApi.AuthEnrollment;
import com.moneyfarm.databinding.ScreenSecurityBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.PassCodeActivity;
import com.moneyfarm.sections.account.security.SecurityActivity;
import com.moneyfarm.sections.account.security.SettingsViewModel;
import com.moneyfarm.sections.mfa.BottomSheetOTPDialog;
import com.moneyfarm.sections.mfa.MFAActivity;
import com.moneyfarm.sections.mfa.MFAMode;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.CellSelectionDetailedCardSlice;
import com.moneyfarm.ui.SelectionBaseView;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowCollector;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: SecurityActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/account/security/SecurityActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "SecurityFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class SecurityActivity extends MfAbsPinActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: SecurityActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/account/security/SecurityActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) SecurityActivity.class));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, SecurityFragment.INSTANCE.newInstance()).commitAllowingStateLoss();
    }

    /* compiled from: SecurityActivity.kt */
    @Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020-H\u0016J$\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u0001032\b\u00104\u001a\u0004\u0018\u000105H\u0016J\u001a\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u00020/2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u00108\u001a\u00020\u0005H\u0016J\b\u00109\u001a\u00020\u0005H\u0002J\u0010\u0010:\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\"H\u0002J\u0010\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\"H\u0002J\u0010\u0010>\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\"H\u0002R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00170\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00170\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010#\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010$0$0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010%\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u000e\u001a\u0004\b'\u0010(¨\u0006@"}, d2 = {"Lcom/moneyfarm/sections/account/security/SecurityActivity$SecurityFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "setUniconsIcon", "", "Lcom/moneyfarm/ui/CellSelectionDetailed;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "mSettingsViewModel", "Lcom/moneyfarm/sections/account/security/SettingsViewModel;", "getMSettingsViewModel", "()Lcom/moneyfarm/sections/account/security/SettingsViewModel;", "mSettingsViewModel$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenSecurityBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenSecurityBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenSecurityBinding;)V", "notificationsRegisterResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "notificationsBindResultLauncher", "mResetPasswordObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "mMfaEnrolledObserver", "Lcom/moneyfarm/sections/account/security/SettingsViewModel$MfaStatus;", "mPrivateModelObserver", "Lkotlinx/coroutines/flow/FlowCollector;", "", "mPinRemoveResultLauncher", "Landroid/content/Intent;", "mBiometricUtils", "Lcom/moneyfarm/core/utils/BiometricUtils;", "getMBiometricUtils", "()Lcom/moneyfarm/core/utils/BiometricUtils;", "mBiometricUtils$delegate", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "getTitle", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "onResume", "update", "removePin", "confirmed", "onPasscodeChecked", "isChecked", "onFingerprintChecked", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class SecurityFragment extends MfAbsFragment {
        public ScreenSecurityBinding binding;

        /* renamed from: mBiometricUtils$delegate, reason: from kotlin metadata */
        private final Lazy mBiometricUtils;
        private final Observer<LiveDataResult<SettingsViewModel.MfaStatus>> mMfaEnrolledObserver;
        private final ActivityResultLauncher<Intent> mPinRemoveResultLauncher;
        private final FlowCollector<Boolean> mPrivateModelObserver;
        private final Observer<LiveDataResult<Object>> mResetPasswordObserver;

        /* renamed from: mSettingsViewModel$delegate, reason: from kotlin metadata */
        private final Lazy mSettingsViewModel;
        private final ActivityResultLauncher<String> notificationsBindResultLauncher;
        private final ActivityResultLauncher<String> notificationsRegisterResultLauncher;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public SecurityFragment() {
            final SecurityFragment securityFragment = this;
            final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$special$$inlined$activityViewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final FragmentActivity invoke() {
                    return Fragment.this.requireActivity();
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mSettingsViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<SettingsViewModel>() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$special$$inlined$activityViewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.account.security.SettingsViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final SettingsViewModel invoke() {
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
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(SettingsViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
            ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$$ExternalSyntheticLambda13
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    SecurityActivity.SecurityFragment.notificationsRegisterResultLauncher$lambda$0(SecurityActivity.SecurityFragment.this, (Boolean) obj);
                }
            });
            Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
            this.notificationsRegisterResultLauncher = registerForActivityResult;
            ActivityResultLauncher<String> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$$ExternalSyntheticLambda14
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    SecurityActivity.SecurityFragment.notificationsBindResultLauncher$lambda$1(SecurityActivity.SecurityFragment.this, (Boolean) obj);
                }
            });
            Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
            this.notificationsBindResultLauncher = registerForActivityResult2;
            this.mResetPasswordObserver = new Observer() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$$ExternalSyntheticLambda1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    SecurityActivity.SecurityFragment.mResetPasswordObserver$lambda$2(SecurityActivity.SecurityFragment.this, (LiveDataResult) obj);
                }
            };
            this.mMfaEnrolledObserver = new Observer() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$$ExternalSyntheticLambda2
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    SecurityActivity.SecurityFragment.mMfaEnrolledObserver$lambda$11(SecurityActivity.SecurityFragment.this, (LiveDataResult) obj);
                }
            };
            this.mPrivateModelObserver = new FlowCollector() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$mPrivateModelObserver$1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return emit(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) continuation);
                }

                public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                    SecurityActivity.SecurityFragment.this.getBinding().privateMode.setSwitcherChecked(z);
                    return Unit.INSTANCE;
                }
            };
            ActivityResultLauncher<Intent> registerForActivityResult3 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$$ExternalSyntheticLambda3
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    SecurityActivity.SecurityFragment.mPinRemoveResultLauncher$lambda$12(SecurityActivity.SecurityFragment.this, (ActivityResult) obj);
                }
            });
            Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)");
            this.mPinRemoveResultLauncher = registerForActivityResult3;
            final SecurityFragment securityFragment2 = this;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            final Qualifier qualifier2 = null;
            final Object[] objArr = 0 == true ? 1 : 0;
            this.mBiometricUtils = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<BiometricUtils>() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$special$$inlined$inject$default$1
                /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.utils.BiometricUtils, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                public final BiometricUtils invoke() {
                    ComponentCallbacks componentCallbacks = securityFragment2;
                    return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(BiometricUtils.class), qualifier2, objArr);
                }
            });
        }

        /* compiled from: SecurityActivity.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/account/security/SecurityActivity$SecurityFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/account/security/SecurityActivity$SecurityFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final SecurityFragment newInstance() {
                Bundle bundle = new Bundle();
                SecurityFragment securityFragment = new SecurityFragment();
                securityFragment.setArguments(bundle);
                return securityFragment;
            }
        }

        private final void setUniconsIcon(CellSelectionDetailed cellSelectionDetailed, IconInterface iconInterface) {
            cellSelectionDetailed.setUniconsIcon(iconInterface, 20, 0, com.moneyfarm.designSystem.R.color.AccentBasePrimaryRegular);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final SettingsViewModel getMSettingsViewModel() {
            return (SettingsViewModel) this.mSettingsViewModel.getValue();
        }

        public final ScreenSecurityBinding getBinding() {
            ScreenSecurityBinding screenSecurityBinding = this.binding;
            if (screenSecurityBinding != null) {
                return screenSecurityBinding;
            }
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            return null;
        }

        public final void setBinding(ScreenSecurityBinding screenSecurityBinding) {
            Intrinsics.checkNotNullParameter(screenSecurityBinding, "<set-?>");
            this.binding = screenSecurityBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void notificationsRegisterResultLauncher$lambda$0(SecurityFragment securityFragment, Boolean isGranted) {
            Intrinsics.checkNotNullParameter(isGranted, "isGranted");
            if (isGranted.booleanValue()) {
                MFAActivity.Companion.launch$default(MFAActivity.INSTANCE, securityFragment.getActivity(), MFAMode.RegisterDevice, null, null, null, null, null, null, 252, null);
            } else {
                MFAActivity.Companion.launch$default(MFAActivity.INSTANCE, securityFragment.getActivity(), MFAMode.RegisterDeviceSmsOnly, null, null, null, null, null, null, 252, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void notificationsBindResultLauncher$lambda$1(SecurityFragment securityFragment, Boolean isGranted) {
            Intrinsics.checkNotNullParameter(isGranted, "isGranted");
            if (isGranted.booleanValue()) {
                MFAActivity.Companion.launch$default(MFAActivity.INSTANCE, securityFragment.getActivity(), MFAMode.BindDevice, null, null, null, null, null, null, 252, null);
                return;
            }
            PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
            Context requireContext = securityFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            PermissionUtils.Companion.showRationaleForPostNotifications$default(companion, requireContext, null, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mResetPasswordObserver$lambda$2(SecurityFragment securityFragment, LiveDataResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof LiveDataResult.Success) {
                securityFragment.setLoading(false);
                CommonUtils.INSTANCE.handleResetPassword(securityFragment.requireContext());
                return;
            }
            if (it instanceof LiveDataResult.ErrorException) {
                securityFragment.setLoading(false);
                MfAlertUtils.INSTANCE.showError(securityFragment.requireContext(), MfErrorEntity.EmptyError.INSTANCE);
            } else if (it instanceof LiveDataResult.Failure) {
                securityFragment.setLoading(false);
                MfAlertUtils.INSTANCE.showError(securityFragment.requireContext(), ((LiveDataResult.Failure) it).getErr());
            } else {
                if (!(it instanceof LiveDataResult.Loading)) {
                    throw new NoWhenBranchMatchedException();
                }
                securityFragment.setLoading(((LiveDataResult.Loading) it).getLoading());
                Unit unit = Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mMfaEnrolledObserver$lambda$11(SecurityFragment securityFragment, LiveDataResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result instanceof LiveDataResult.Loading) {
                securityFragment.setLoading(((LiveDataResult.Loading) result).getLoading());
                return;
            }
            if (result instanceof LiveDataResult.Success) {
                securityFragment.setLoading(false);
                SettingsViewModel.MfaStatus mfaStatus = (SettingsViewModel.MfaStatus) ((LiveDataResult.Success) result).getData();
                if (mfaStatus == null) {
                    LinearLayout mfaOptions = securityFragment.getBinding().mfaOptions;
                    Intrinsics.checkNotNullExpressionValue(mfaOptions, "mfaOptions");
                    mfaOptions.setVisibility(8);
                    return;
                }
                if (mfaStatus instanceof SettingsViewModel.MfaStatus.UserAndDeviceEnrolled) {
                    LinearLayout mfaOptions2 = securityFragment.getBinding().mfaOptions;
                    Intrinsics.checkNotNullExpressionValue(mfaOptions2, "mfaOptions");
                    mfaOptions2.setVisibility(0);
                    mMfaEnrolledObserver$lambda$11$setupOption1MfaEnabled(securityFragment, ((SettingsViewModel.MfaStatus.UserAndDeviceEnrolled) mfaStatus).getEnrollments());
                    mMfaEnrolledObserver$lambda$11$setupOption2OTP(securityFragment);
                    return;
                }
                if (mfaStatus instanceof SettingsViewModel.MfaStatus.UserEnrolled) {
                    LinearLayout mfaOptions3 = securityFragment.getBinding().mfaOptions;
                    Intrinsics.checkNotNullExpressionValue(mfaOptions3, "mfaOptions");
                    mfaOptions3.setVisibility(0);
                    mMfaEnrolledObserver$lambda$11$setupOption1MfaEnabled(securityFragment, ((SettingsViewModel.MfaStatus.UserEnrolled) mfaStatus).getEnrollments());
                    mMfaEnrolledObserver$lambda$11$setupOption2ScanQR(securityFragment);
                    return;
                }
                if (!(mfaStatus instanceof SettingsViewModel.MfaStatus.UserNotEnrolled)) {
                    throw new NoWhenBranchMatchedException();
                }
                LinearLayout mfaOptions4 = securityFragment.getBinding().mfaOptions;
                Intrinsics.checkNotNullExpressionValue(mfaOptions4, "mfaOptions");
                mfaOptions4.setVisibility(0);
                mMfaEnrolledObserver$lambda$11$setupOption1MfaDisabled(securityFragment);
                mMfaEnrolledObserver$lambda$11$setupOption2ScanQR(securityFragment);
                return;
            }
            securityFragment.setLoading(false);
            MfAlertUtils.INSTANCE.showError(securityFragment.requireContext(), MfErrorEntity.EmptyError.INSTANCE);
        }

        private static final void mMfaEnrolledObserver$lambda$11$setupOption1MfaEnabled(SecurityFragment securityFragment, final List<AuthEnrollment> list) {
            final CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice = securityFragment.getBinding().mfaOption1;
            CellSelectionDetailedCardSlice.setupSlice$default(cellSelectionDetailedCardSlice, true, false, false, 4, null);
            cellSelectionDetailedCardSlice.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16971getSettingsMfaSectionTitleJxLJQgU(), new MfSParam[0]));
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice2 = cellSelectionDetailedCardSlice;
            CellSelectionDetailed.setFooter$default(cellSelectionDetailedCardSlice2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16970getSettingsMfaSectionSubtitleEnabledJxLJQgU(), new MfSParam[0]), false, 2, null);
            Intrinsics.checkNotNull(cellSelectionDetailedCardSlice);
            securityFragment.setUniconsIcon(cellSelectionDetailedCardSlice2, HugeIcons.INSTANCE.getIcon("shield-01"));
            cellSelectionDetailedCardSlice.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecurityActivity.SecurityFragment.mMfaEnrolledObserver$lambda$11$setupOption1MfaEnabled$lambda$4$lambda$3(CellSelectionDetailedCardSlice.this, list, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mMfaEnrolledObserver$lambda$11$setupOption1MfaEnabled$lambda$4$lambda$3(CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice, List list, View view) {
            SecurityMFAActivity.INSTANCE.launch(cellSelectionDetailedCardSlice.getContext(), list);
        }

        private static final void mMfaEnrolledObserver$lambda$11$setupOption1MfaDisabled(final SecurityFragment securityFragment) {
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice = securityFragment.getBinding().mfaOption1;
            CellSelectionDetailedCardSlice.setupSlice$default(cellSelectionDetailedCardSlice, true, false, false, 4, null);
            cellSelectionDetailedCardSlice.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16934getSettingsMfaConnectDeviceTitleJxLJQgU(), new MfSParam[0]));
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice2 = cellSelectionDetailedCardSlice;
            CellSelectionDetailed.setFooter$default(cellSelectionDetailedCardSlice2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16933getSettingsMfaConnectDeviceDescriptionJxLJQgU(), new MfSParam[0]), false, 2, null);
            Intrinsics.checkNotNull(cellSelectionDetailedCardSlice);
            securityFragment.setUniconsIcon(cellSelectionDetailedCardSlice2, HugeIcons.INSTANCE.getIcon("square-lock-add-02"));
            cellSelectionDetailedCardSlice.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$$ExternalSyntheticLambda12
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecurityActivity.SecurityFragment.mMfaEnrolledObserver$lambda$11$setupOption1MfaDisabled$lambda$6$lambda$5(SecurityActivity.SecurityFragment.this, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mMfaEnrolledObserver$lambda$11$setupOption1MfaDisabled$lambda$6$lambda$5(SecurityFragment securityFragment, View view) {
            if (Build.VERSION.SDK_INT >= 33) {
                PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (companion.canPostNotifications(context)) {
                    MFAActivity.Companion.launch$default(MFAActivity.INSTANCE, securityFragment.getActivity(), MFAMode.RegisterDevice, null, null, null, null, null, null, 252, null);
                    return;
                } else {
                    PermissionUtils.INSTANCE.requestPermissionPostNotifications(securityFragment.requireActivity(), securityFragment.notificationsRegisterResultLauncher);
                    return;
                }
            }
            MFAActivity.Companion.launch$default(MFAActivity.INSTANCE, securityFragment.getActivity(), MFAMode.RegisterDevice, null, null, null, null, null, null, 252, null);
        }

        private static final void mMfaEnrolledObserver$lambda$11$setupOption2ScanQR(final SecurityFragment securityFragment) {
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice = securityFragment.getBinding().mfaOption2;
            CellSelectionDetailedCardSlice.setupSlice$default(cellSelectionDetailedCardSlice, false, true, false, 4, null);
            cellSelectionDetailedCardSlice.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16969getSettingsMfaScanQRTitleJxLJQgU(), new MfSParam[0]));
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice2 = cellSelectionDetailedCardSlice;
            CellSelectionDetailed.setFooter$default(cellSelectionDetailedCardSlice2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16968getSettingsMfaScanQRDescriptionJxLJQgU(), new MfSParam[0]), false, 2, null);
            Intrinsics.checkNotNull(cellSelectionDetailedCardSlice);
            securityFragment.setUniconsIcon(cellSelectionDetailedCardSlice2, HugeIcons.INSTANCE.getIcon("qr-code"));
            cellSelectionDetailedCardSlice.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecurityActivity.SecurityFragment.mMfaEnrolledObserver$lambda$11$setupOption2ScanQR$lambda$8$lambda$7(SecurityActivity.SecurityFragment.this, view);
                }
            });
            cellSelectionDetailedCardSlice.setVisibility(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mMfaEnrolledObserver$lambda$11$setupOption2ScanQR$lambda$8$lambda$7(SecurityFragment securityFragment, View view) {
            if (Build.VERSION.SDK_INT >= 33) {
                PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (companion.canPostNotifications(context)) {
                    MFAActivity.Companion.launch$default(MFAActivity.INSTANCE, securityFragment.getActivity(), MFAMode.BindDevice, null, null, null, null, null, null, 252, null);
                    return;
                } else {
                    PermissionUtils.INSTANCE.requestPermissionPostNotifications(securityFragment.requireActivity(), securityFragment.notificationsBindResultLauncher);
                    return;
                }
            }
            MFAActivity.Companion.launch$default(MFAActivity.INSTANCE, securityFragment.getActivity(), MFAMode.BindDevice, null, null, null, null, null, null, 252, null);
        }

        private static final void mMfaEnrolledObserver$lambda$11$setupOption2OTP(final SecurityFragment securityFragment) {
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice = securityFragment.getBinding().mfaOption2;
            CellSelectionDetailedCardSlice.setupSlice$default(cellSelectionDetailedCardSlice, false, true, false, 4, null);
            cellSelectionDetailedCardSlice.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16967getSettingsMfaGenerateOTPTitleJxLJQgU(), new MfSParam[0]));
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice2 = cellSelectionDetailedCardSlice;
            CellSelectionDetailed.setFooter$default(cellSelectionDetailedCardSlice2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16966getSettingsMfaGenerateOTPDescriptionJxLJQgU(), new MfSParam[0]), false, 2, null);
            Intrinsics.checkNotNull(cellSelectionDetailedCardSlice);
            securityFragment.setUniconsIcon(cellSelectionDetailedCardSlice2, HugeIcons.INSTANCE.getIcon("sms-code"));
            cellSelectionDetailedCardSlice.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecurityActivity.SecurityFragment.mMfaEnrolledObserver$lambda$11$setupOption2OTP$lambda$10$lambda$9(SecurityActivity.SecurityFragment.this, view);
                }
            });
            cellSelectionDetailedCardSlice.setVisibility(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mMfaEnrolledObserver$lambda$11$setupOption2OTP$lambda$10$lambda$9(SecurityFragment securityFragment, View view) {
            BottomSheetOTPDialog bottomSheetOTPDialog = new BottomSheetOTPDialog();
            bottomSheetOTPDialog.setSkipCollapsed(true);
            FragmentManager childFragmentManager = securityFragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            bottomSheetOTPDialog.show(childFragmentManager);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mPinRemoveResultLauncher$lambda$12(SecurityFragment securityFragment, ActivityResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.getResultCode() == -1) {
                securityFragment.removePin(true);
            }
        }

        private final BiometricUtils getMBiometricUtils() {
            return (BiometricUtils) this.mBiometricUtils.getValue();
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.AccountSecurity;
        }

        @Override // com.moneyfarm.MfAbsFragment
        public CharSequence getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12791getAccountSecurityTitleJxLJQgU(), new MfSParam[0]);
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenSecurityBinding inflate = ScreenSecurityBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            setBinding(inflate);
            LinearLayout root = getBinding().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, getTitle(), false, 2, null);
            final CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice = getBinding().passcode;
            cellSelectionDetailedCardSlice.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16986getSettingsUsePasscodeJxLJQgU(), new MfSParam[0]));
            Intrinsics.checkNotNull(cellSelectionDetailedCardSlice);
            setUniconsIcon(cellSelectionDetailedCardSlice, HugeIcons.INSTANCE.getIcon("square-lock-02"));
            cellSelectionDetailedCardSlice.setOnCheckedChangeListener(new SelectionBaseView.OnCheckedChangeListener() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$onCreateView$1$1
                @Override // com.moneyfarm.ui.SelectionBaseView.OnCheckedChangeListener
                public void onCheckedChanged(boolean checked) {
                    SecurityActivity.SecurityFragment.this.onPasscodeChecked(checked);
                }
            });
            cellSelectionDetailedCardSlice.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecurityActivity.SecurityFragment.onCreateView$lambda$14$lambda$13(CellSelectionDetailedCardSlice.this, view);
                }
            });
            final CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice2 = getBinding().fingerprint;
            cellSelectionDetailedCardSlice2.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16985getSettingsUseGenericBiometricAuthJxLJQgU(), new MfSParam[0]));
            Intrinsics.checkNotNull(cellSelectionDetailedCardSlice2);
            setUniconsIcon(cellSelectionDetailedCardSlice2, HugeIcons.INSTANCE.getIcon("finger-access"));
            cellSelectionDetailedCardSlice2.setOnCheckedChangeListener(new SelectionBaseView.OnCheckedChangeListener() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$onCreateView$2$1
                @Override // com.moneyfarm.ui.SelectionBaseView.OnCheckedChangeListener
                public void onCheckedChanged(boolean checked) {
                    SecurityActivity.SecurityFragment.this.onFingerprintChecked(checked);
                }
            });
            cellSelectionDetailedCardSlice2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecurityActivity.SecurityFragment.onCreateView$lambda$16$lambda$15(CellSelectionDetailedCardSlice.this, view);
                }
            });
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice3 = getBinding().passcodeRequire;
            cellSelectionDetailedCardSlice3.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16974getSettingsPasscodeFrequencyJxLJQgU(), new MfSParam[0]));
            Intrinsics.checkNotNull(cellSelectionDetailedCardSlice3);
            setUniconsIcon(cellSelectionDetailedCardSlice3, HugeIcons.INSTANCE.getIcon("clock-01"));
            CellSelectionDetailedCardSlice.setupSlice$default(cellSelectionDetailedCardSlice3, false, false, false, 4, null);
            cellSelectionDetailedCardSlice3.showChevron();
            cellSelectionDetailedCardSlice3.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$$ExternalSyntheticLambda8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecurityActivity.SecurityFragment.onCreateView$lambda$18$lambda$17(SecurityActivity.SecurityFragment.this, view);
                }
            });
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice4 = getBinding().passcodeChange;
            cellSelectionDetailedCardSlice4.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16932getSettingsChangePasscodeJxLJQgU(), new MfSParam[0]));
            Intrinsics.checkNotNull(cellSelectionDetailedCardSlice4);
            setUniconsIcon(cellSelectionDetailedCardSlice4, HugeIcons.INSTANCE.getIcon("refresh"));
            CellSelectionDetailedCardSlice.setupSlice$default(cellSelectionDetailedCardSlice4, false, true, false, 4, null);
            cellSelectionDetailedCardSlice4.showChevron();
            cellSelectionDetailedCardSlice4.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$$ExternalSyntheticLambda9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecurityActivity.SecurityFragment.onCreateView$lambda$20$lambda$19(SecurityActivity.SecurityFragment.this, view);
                }
            });
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice5 = getBinding().resetPassword;
            cellSelectionDetailedCardSlice5.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16983getSettingsResetPasswordJxLJQgU(), new MfSParam[0]));
            Intrinsics.checkNotNull(cellSelectionDetailedCardSlice5);
            setUniconsIcon(cellSelectionDetailedCardSlice5, HugeIcons.INSTANCE.getIcon("key-01"));
            CellSelectionDetailedCardSlice.setupSlice$default(cellSelectionDetailedCardSlice5, true, true, false, 4, null);
            cellSelectionDetailedCardSlice5.showChevron();
            cellSelectionDetailedCardSlice5.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$$ExternalSyntheticLambda10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecurityActivity.SecurityFragment.onCreateView$lambda$22$lambda$21(SecurityActivity.SecurityFragment.this, view);
                }
            });
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice6 = getBinding().privateMode;
            cellSelectionDetailedCardSlice6.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16982getSettingsPrivateModeTitleJxLJQgU(), new MfSParam[0]));
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice7 = cellSelectionDetailedCardSlice6;
            CellSelectionDetailed.setFooter$default(cellSelectionDetailedCardSlice7, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16981getSettingsPrivateModeDescriptionJxLJQgU(), new MfSParam[0]), false, 2, null);
            Intrinsics.checkNotNull(cellSelectionDetailedCardSlice6);
            setUniconsIcon(cellSelectionDetailedCardSlice7, HugeIcons.INSTANCE.getIcon("view-off-slash"));
            CellSelectionDetailedCardSlice.setupSlice$default(cellSelectionDetailedCardSlice6, true, true, false, 4, null);
            cellSelectionDetailedCardSlice6.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.SecurityActivity$SecurityFragment$$ExternalSyntheticLambda11
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecurityActivity.SecurityFragment.onCreateView$lambda$24$lambda$23(SecurityActivity.SecurityFragment.this, view);
                }
            });
            getBinding().mfaOption1.showChevron();
            getBinding().mfaOption2.showChevron();
            return onInflateView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$14$lambda$13(CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice, View view) {
            cellSelectionDetailedCardSlice.setSwitcherChecked(!cellSelectionDetailedCardSlice.getMSwitcherChecked());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$16$lambda$15(CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice, View view) {
            cellSelectionDetailedCardSlice.setSwitcherChecked(!cellSelectionDetailedCardSlice.getMSwitcherChecked());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$18$lambda$17(SecurityFragment securityFragment, View view) {
            PassCodeRequireActivity.INSTANCE.launch(securityFragment.getActivity());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$20$lambda$19(SecurityFragment securityFragment, View view) {
            PassCodeActivity.Companion.launch$default(PassCodeActivity.INSTANCE, securityFragment.getActivity(), PassCodeActivity.Mode.ChangePin, false, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$22$lambda$21(SecurityFragment securityFragment, View view) {
            SettingsViewModel.resetPassword$default(securityFragment.getMSettingsViewModel(), null, 1, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$24$lambda$23(SecurityFragment securityFragment, View view) {
            securityFragment.getMSettingsViewModel().changePrivateModeStatus();
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            getMSettingsViewModel().getResetPasswordLiveData().observe(getViewLifecycleOwner(), this.mResetPasswordObserver);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SecurityActivity$SecurityFragment$onViewCreated$1(this, null), 3, null);
            getMSettingsViewModel().getMfaEnrolledLiveData().observe(getViewLifecycleOwner(), this.mMfaEnrolledObserver);
        }

        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            update();
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x0108  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0112  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void update() {
            boolean z;
            boolean z2;
            View view = getView();
            if (view == null) {
                return;
            }
            boolean usePin = Datamanager.INSTANCE.usePin();
            CellSelectionDetailedCardSlice passcodeChange = getBinding().passcodeChange;
            Intrinsics.checkNotNullExpressionValue(passcodeChange, "passcodeChange");
            passcodeChange.setVisibility(usePin ? 0 : 8);
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice = getBinding().passcodeRequire;
            Intrinsics.checkNotNull(cellSelectionDetailedCardSlice);
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice2 = cellSelectionDetailedCardSlice;
            cellSelectionDetailedCardSlice2.setVisibility(usePin ? 0 : 8);
            if (cellSelectionDetailedCardSlice2.getVisibility() == 0) {
                CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice3 = cellSelectionDetailedCardSlice;
                long pinDelay = Datamanager.INSTANCE.getPinDelay();
                CellSelectionDetailed.setFooter$default(cellSelectionDetailedCardSlice3, pinDelay == 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16979getSettingsPasscodeFrequencyImmediatelyJxLJQgU(), new MfSParam[0]) : pinDelay == 30000 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16975getSettingsPasscodeFrequencyAfter30secondsJxLJQgU(), new MfSParam[0]) : pinDelay == 60000 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16976getSettingsPasscodeFrequencyAfter60secondsJxLJQgU(), new MfSParam[0]) : pinDelay == -1 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16980getSettingsPasscodeFrequencyNeverJxLJQgU(), new MfSParam[0]) : null, false, 2, null);
            }
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice4 = getBinding().fingerprint;
            Intrinsics.checkNotNull(cellSelectionDetailedCardSlice4);
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice5 = cellSelectionDetailedCardSlice4;
            BiometricUtils mBiometricUtils = getMBiometricUtils();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            cellSelectionDetailedCardSlice5.setVisibility(mBiometricUtils.isHardwareAvailable(context) ? 0 : 8);
            if (cellSelectionDetailedCardSlice5.getVisibility() == 0) {
                cellSelectionDetailedCardSlice4.setSwitcherChecked(Datamanager.INSTANCE.useFingerprint());
                CellSelectionDetailedCardSlice passcodeRequire = getBinding().passcodeRequire;
                Intrinsics.checkNotNullExpressionValue(passcodeRequire, "passcodeRequire");
                if (passcodeRequire.getVisibility() != 0) {
                    CellSelectionDetailedCardSlice passcodeChange2 = getBinding().passcodeChange;
                    Intrinsics.checkNotNullExpressionValue(passcodeChange2, "passcodeChange");
                    if (passcodeChange2.getVisibility() != 0) {
                        z2 = true;
                        CellSelectionDetailedCardSlice.setupSlice$default(cellSelectionDetailedCardSlice4, false, z2, false, 4, null);
                        if (usePin) {
                            CellSelectionDetailed.setFooter$default(cellSelectionDetailedCardSlice4, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16930getSettingsBiometricNeedsPasscodeJxLJQgU(), new MfSParam[0]), false, 2, null);
                            cellSelectionDetailedCardSlice4.enabled(false);
                        } else {
                            CellSelectionDetailed.setFooter$default(cellSelectionDetailedCardSlice4, null, false, 2, null);
                            cellSelectionDetailedCardSlice4.enabled(true);
                        }
                    }
                }
                z2 = false;
                CellSelectionDetailedCardSlice.setupSlice$default(cellSelectionDetailedCardSlice4, false, z2, false, 4, null);
                if (usePin) {
                }
            }
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice6 = getBinding().passcode;
            cellSelectionDetailedCardSlice6.setSwitcherChecked(usePin);
            CellSelectionDetailedCardSlice fingerprint = getBinding().fingerprint;
            Intrinsics.checkNotNullExpressionValue(fingerprint, "fingerprint");
            if (fingerprint.getVisibility() != 0) {
                CellSelectionDetailedCardSlice passcodeRequire2 = getBinding().passcodeRequire;
                Intrinsics.checkNotNullExpressionValue(passcodeRequire2, "passcodeRequire");
                if (passcodeRequire2.getVisibility() != 0) {
                    CellSelectionDetailedCardSlice passcodeChange3 = getBinding().passcodeChange;
                    Intrinsics.checkNotNullExpressionValue(passcodeChange3, "passcodeChange");
                    if (passcodeChange3.getVisibility() != 0) {
                        z = true;
                        CellSelectionDetailedCardSlice.setupSlice$default(cellSelectionDetailedCardSlice6, true, z, false, 4, null);
                        SettingsViewModel.checkDeviceEnrollment$default(getMSettingsViewModel(), false, 1, null);
                    }
                }
            }
            z = false;
            CellSelectionDetailedCardSlice.setupSlice$default(cellSelectionDetailedCardSlice6, true, z, false, 4, null);
            SettingsViewModel.checkDeviceEnrollment$default(getMSettingsViewModel(), false, 1, null);
        }

        private final void removePin(boolean confirmed) {
            if (!confirmed) {
                PassCodeActivity.INSTANCE.launchForResult(this, this.mPinRemoveResultLauncher, PassCodeActivity.Mode.RequestPin);
                return;
            }
            Datamanager.INSTANCE.removePin();
            Datamanager.INSTANCE.removeUseFingerprint();
            Trackers.INSTANCE.trackEvent(new TrackableEvent.EnabledPasscode(false));
            update();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onPasscodeChecked(boolean isChecked) {
            if (isChecked && Datamanager.INSTANCE.usePin()) {
                return;
            }
            if (isChecked || Datamanager.INSTANCE.usePin()) {
                if (!isChecked && Datamanager.INSTANCE.usePin()) {
                    removePin(false);
                } else {
                    PassCodeActivity.Companion.launch$default(PassCodeActivity.INSTANCE, getActivity(), PassCodeActivity.Mode.SetPin, false, 4, null);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onFingerprintChecked(boolean isChecked) {
            View view = getView();
            if (view == null) {
                return;
            }
            if (isChecked) {
                BiometricUtils mBiometricUtils = getMBiometricUtils();
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (!mBiometricUtils.hasEnrolledBiometricData(context)) {
                    getBinding().fingerprint.setSwitcherChecked(false);
                    Datamanager.INSTANCE.removeUseFingerprint();
                    BiometricUtils mBiometricUtils2 = getMBiometricUtils();
                    Context context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    mBiometricUtils2.showNotEnrolledBiometricDataAlert(context2);
                    return;
                }
            }
            Datamanager.INSTANCE.storeUseFingerprint(isChecked);
            Trackers.INSTANCE.trackEvent(new TrackableEvent.EnabledTouchId(isChecked));
        }
    }
}
