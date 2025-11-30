package com.moneyfarm.sections.account.security;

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
import androidx.compose.material.MenuKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.data.publicApi.AuthEnrollment;
import com.moneyfarm.databinding.ScreenSecurityMfaBinding;
import com.moneyfarm.dialogs.BottomSheetWrapContentDialog;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.SecurityMFAActivity;
import com.moneyfarm.sections.account.security.SettingsViewModel;
import com.moneyfarm.sections.mfa.MFAActivity;
import com.moneyfarm.sections.mfa.MFAMethodsViewModel;
import com.moneyfarm.sections.mfa.MFAMode;
import com.moneyfarm.ui.BottomSheetWrapContentContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.CellSelectionDetailedCardSlice;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: SecurityMFAActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/account/security/SecurityMFAActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "SecurityMFAFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class SecurityMFAActivity extends MfAbsPinActivity {
    private static final String PARAM_ENROLLMENTS = "PARAM_ENROLLMENTS";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: SecurityMFAActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/account/security/SecurityMFAActivity$Companion;", "", "<init>", "()V", SecurityMFAActivity.PARAM_ENROLLMENTS, "", "launch", "", "context", "Landroid/content/Context;", "enrollments", "", "Lcom/moneyfarm/data/publicApi/AuthEnrollment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void launch(Context context, List<AuthEnrollment> enrollments) {
            Intrinsics.checkNotNullParameter(enrollments, "enrollments");
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) SecurityMFAActivity.class).putExtra(SecurityMFAActivity.PARAM_ENROLLMENTS, (Serializable) enrollments.toArray(new AuthEnrollment[0])));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Object obj;
        List<AuthEnrollment> emptyList;
        super.onCreate(savedInstanceState);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.id.mainContent;
        SecurityMFAFragment.Companion companion = SecurityMFAFragment.INSTANCE;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            obj = intent.getSerializableExtra(PARAM_ENROLLMENTS, AuthEnrollment[].class);
        } else {
            Object serializableExtra = intent.getSerializableExtra(PARAM_ENROLLMENTS);
            if (!(serializableExtra instanceof AuthEnrollment[])) {
                serializableExtra = null;
            }
            obj = (Serializable) ((AuthEnrollment[]) serializableExtra);
        }
        AuthEnrollment[] authEnrollmentArr = obj instanceof AuthEnrollment[] ? (AuthEnrollment[]) obj : null;
        if (authEnrollmentArr == null || (emptyList = ArraysKt.toList(authEnrollmentArr)) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        beginTransaction.replace(i, companion.newInstance(emptyList)).commitAllowingStateLoss();
    }

    /* compiled from: SecurityMFAActivity.kt */
    @Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0014\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J$\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u001a\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0016\u0010/\u001a\u00020\u00072\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001d01H\u0002J\u0018\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0002J \u00107\u001a\u00020\u00072\u0006\u00103\u001a\u0002042\u0006\u00108\u001a\u00020\u001d2\u0006\u00109\u001a\u00020:H\u0002R\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u00020 X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006<"}, d2 = {"Lcom/moneyfarm/sections/account/security/SecurityMFAActivity$SecurityMFAFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "setUniconsIcon", "", "Lcom/moneyfarm/ui/CellSelectionDetailed;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "notificationsResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "mResultLauncherRefreshContent", "Landroid/content/Intent;", "mResultLauncherFinishActivity", "mMfaEnrolledObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/account/security/SettingsViewModel$MfaStatus;", "mSettingsViewModel", "Lcom/moneyfarm/sections/account/security/SettingsViewModel;", "getMSettingsViewModel", "()Lcom/moneyfarm/sections/account/security/SettingsViewModel;", "mSettingsViewModel$delegate", "Lkotlin/Lazy;", "mAddPushEnrollment", "Lcom/moneyfarm/data/publicApi/AuthEnrollment;", "mAddSMSEnrollment", "binding", "Lcom/moneyfarm/databinding/ScreenSecurityMfaBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenSecurityMfaBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenSecurityMfaBinding;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "setupEnrollments", "enrollments", "", "add", "context", "Landroid/content/Context;", "enrollmentType", "Lcom/moneyfarm/data/publicApi/AuthEnrollment$Type;", "remove", "enrollment", "isLast", "", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class SecurityMFAFragment extends MfAbsFragment {
        public ScreenSecurityMfaBinding binding;
        private final AuthEnrollment mAddPushEnrollment;
        private final AuthEnrollment mAddSMSEnrollment;
        private final Observer<LiveDataResult<SettingsViewModel.MfaStatus>> mMfaEnrolledObserver;
        private ActivityResultLauncher<Intent> mResultLauncherFinishActivity;
        private ActivityResultLauncher<Intent> mResultLauncherRefreshContent;

        /* renamed from: mSettingsViewModel$delegate, reason: from kotlin metadata */
        private final Lazy mSettingsViewModel;
        private final ActivityResultLauncher<String> notificationsResultLauncher;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: SecurityMFAActivity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AuthEnrollment.Type.values().length];
                try {
                    iArr[AuthEnrollment.Type.PUSH.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AuthEnrollment.Type.SMS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public SecurityMFAFragment() {
            ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.account.security.SecurityMFAActivity$SecurityMFAFragment$$ExternalSyntheticLambda5
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    SecurityMFAActivity.SecurityMFAFragment.notificationsResultLauncher$lambda$0(SecurityMFAActivity.SecurityMFAFragment.this, (Boolean) obj);
                }
            });
            Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
            this.notificationsResultLauncher = registerForActivityResult;
            ActivityResultLauncher<Intent> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.account.security.SecurityMFAActivity$SecurityMFAFragment$$ExternalSyntheticLambda6
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    SecurityMFAActivity.SecurityMFAFragment.mResultLauncherRefreshContent$lambda$1(SecurityMFAActivity.SecurityMFAFragment.this, (ActivityResult) obj);
                }
            });
            Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
            this.mResultLauncherRefreshContent = registerForActivityResult2;
            ActivityResultLauncher<Intent> registerForActivityResult3 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.account.security.SecurityMFAActivity$SecurityMFAFragment$$ExternalSyntheticLambda7
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    SecurityMFAActivity.SecurityMFAFragment.mResultLauncherFinishActivity$lambda$2(SecurityMFAActivity.SecurityMFAFragment.this, (ActivityResult) obj);
                }
            });
            Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)");
            this.mResultLauncherFinishActivity = registerForActivityResult3;
            this.mMfaEnrolledObserver = new Observer() { // from class: com.moneyfarm.sections.account.security.SecurityMFAActivity$SecurityMFAFragment$$ExternalSyntheticLambda8
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    SecurityMFAActivity.SecurityMFAFragment.mMfaEnrolledObserver$lambda$3(SecurityMFAActivity.SecurityMFAFragment.this, (LiveDataResult) obj);
                }
            };
            final SecurityMFAFragment securityMFAFragment = this;
            final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.account.security.SecurityMFAActivity$SecurityMFAFragment$special$$inlined$activityViewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final FragmentActivity invoke() {
                    return Fragment.this.requireActivity();
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mSettingsViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<SettingsViewModel>() { // from class: com.moneyfarm.sections.account.security.SecurityMFAActivity$SecurityMFAFragment$special$$inlined$activityViewModel$default$2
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
            this.mAddPushEnrollment = new AuthEnrollment("addPush", AuthEnrollment.Type.PUSH.getKey(), null, null, null);
            this.mAddSMSEnrollment = new AuthEnrollment("addSMS", AuthEnrollment.Type.SMS.getKey(), null, null, null);
        }

        /* compiled from: SecurityMFAActivity.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/account/security/SecurityMFAActivity$SecurityMFAFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/account/security/SecurityMFAActivity$SecurityMFAFragment;", "enrollments", "", "Lcom/moneyfarm/data/publicApi/AuthEnrollment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final SecurityMFAFragment newInstance(List<AuthEnrollment> enrollments) {
                Intrinsics.checkNotNullParameter(enrollments, "enrollments");
                SecurityMFAFragment securityMFAFragment = new SecurityMFAFragment();
                Bundle bundle = new Bundle();
                bundle.putSerializable(SecurityMFAActivity.PARAM_ENROLLMENTS, (Serializable) enrollments.toArray(new AuthEnrollment[0]));
                securityMFAFragment.setArguments(bundle);
                return securityMFAFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.AccountSecurityMFA;
        }

        private final void setUniconsIcon(CellSelectionDetailed cellSelectionDetailed, IconInterface iconInterface) {
            cellSelectionDetailed.setUniconsIcon(iconInterface, 24, 0, com.moneyfarm.designSystem.R.color.AccentBasePrimaryRegular);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void notificationsResultLauncher$lambda$0(SecurityMFAFragment securityMFAFragment, Boolean isGranted) {
            Intrinsics.checkNotNullParameter(isGranted, "isGranted");
            if (isGranted.booleanValue()) {
                Context requireContext = securityMFAFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                securityMFAFragment.add(requireContext, AuthEnrollment.Type.PUSH);
            } else {
                PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
                Context requireContext2 = securityMFAFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
                PermissionUtils.Companion.showRationaleForPostNotifications$default(companion, requireContext2, null, 2, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mResultLauncherRefreshContent$lambda$1(SecurityMFAFragment securityMFAFragment, ActivityResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.getResultCode() == -1) {
                SettingsViewModel.checkDeviceEnrollment$default(securityMFAFragment.getMSettingsViewModel(), false, 1, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mResultLauncherFinishActivity$lambda$2(SecurityMFAFragment securityMFAFragment, ActivityResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.getResultCode() == -1) {
                securityMFAFragment.finishActivity();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mMfaEnrolledObserver$lambda$3(SecurityMFAFragment securityMFAFragment, LiveDataResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result instanceof LiveDataResult.Loading) {
                securityMFAFragment.setLoading(((LiveDataResult.Loading) result).getLoading());
                return;
            }
            if (result instanceof LiveDataResult.Success) {
                securityMFAFragment.setLoading(false);
                SettingsViewModel.MfaStatus mfaStatus = (SettingsViewModel.MfaStatus) ((LiveDataResult.Success) result).getData();
                if (mfaStatus instanceof SettingsViewModel.MfaStatus.UserAndDeviceEnrolled) {
                    securityMFAFragment.setupEnrollments(((SettingsViewModel.MfaStatus.UserAndDeviceEnrolled) mfaStatus).getEnrollments());
                    return;
                } else if (mfaStatus instanceof SettingsViewModel.MfaStatus.UserEnrolled) {
                    securityMFAFragment.setupEnrollments(((SettingsViewModel.MfaStatus.UserEnrolled) mfaStatus).getEnrollments());
                    return;
                } else {
                    securityMFAFragment.finishActivity();
                    return;
                }
            }
            securityMFAFragment.setLoading(false);
            MfAlertUtils.INSTANCE.showError(securityMFAFragment.requireContext(), MfErrorEntity.EmptyError.INSTANCE);
        }

        private final SettingsViewModel getMSettingsViewModel() {
            return (SettingsViewModel) this.mSettingsViewModel.getValue();
        }

        public final ScreenSecurityMfaBinding getBinding() {
            ScreenSecurityMfaBinding screenSecurityMfaBinding = this.binding;
            if (screenSecurityMfaBinding != null) {
                return screenSecurityMfaBinding;
            }
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            return null;
        }

        public final void setBinding(ScreenSecurityMfaBinding screenSecurityMfaBinding) {
            Intrinsics.checkNotNullParameter(screenSecurityMfaBinding, "<set-?>");
            this.binding = screenSecurityMfaBinding;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            AuthEnrollment[] authEnrollmentArr;
            Object obj;
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenSecurityMfaBinding inflate = ScreenSecurityMfaBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            setBinding(inflate);
            LinearLayout root = getBinding().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16971getSettingsMfaSectionTitleJxLJQgU(), new MfSParam[0]), false, 2, null);
            NotificationView notificationView = getBinding().mfaState;
            NotificationView.setStyle$default(notificationView, NotificationType.Success.INSTANCE, false, false, 6, null);
            notificationView.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16944getSettingsMfaFactorMainEnabledTitleJxLJQgU(), new MfSParam[0]));
            notificationView.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16943getSettingsMfaFactorMainEnabledDescriptionJxLJQgU(), new MfSParam[0]));
            Bundle arguments = getArguments();
            if (arguments != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    obj = arguments.getSerializable(SecurityMFAActivity.PARAM_ENROLLMENTS, AuthEnrollment[].class);
                } else {
                    Object serializable = arguments.getSerializable(SecurityMFAActivity.PARAM_ENROLLMENTS);
                    if (!(serializable instanceof AuthEnrollment[])) {
                        serializable = null;
                    }
                    obj = (Serializable) ((AuthEnrollment[]) serializable);
                }
                authEnrollmentArr = (AuthEnrollment[]) obj;
            } else {
                authEnrollmentArr = null;
            }
            AuthEnrollment[] authEnrollmentArr2 = authEnrollmentArr instanceof AuthEnrollment[] ? authEnrollmentArr : null;
            if (authEnrollmentArr2 != null) {
                setupEnrollments(ArraysKt.toList(authEnrollmentArr2));
            }
            return onInflateView;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            getMSettingsViewModel().getMfaEnrolledLiveData().observe(getViewLifecycleOwner(), this.mMfaEnrolledObserver);
        }

        private static final boolean setupEnrollments$isLast(List<AuthEnrollment> list) {
            int i;
            List<AuthEnrollment> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i = 0;
            } else {
                Iterator<T> it = list2.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (CollectionsKt.listOf((Object[]) new AuthEnrollment.Type[]{AuthEnrollment.Type.PUSH, AuthEnrollment.Type.SMS}).contains(((AuthEnrollment) it.next()).getType()) && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            return i == 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final void setupEnrollments(final List<AuthEnrollment> enrollments) {
            int i;
            int i2;
            getBinding().mfaEnrollments.removeAllViews();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(enrollments);
            for (MFAMethodsViewModel.MFAMethod mFAMethod : MFAMethodsViewModel.MFAMethod.INSTANCE.values()) {
                int i3 = 2;
                int i4 = 1;
                if (CollectionsKt.listOf((Object[]) new MFAMethodsViewModel.MFAMethod[]{MFAMethodsViewModel.MFAMethod.Push.INSTANCE, MFAMethodsViewModel.MFAMethod.SMS.INSTANCE}).contains(mFAMethod)) {
                    Pair<AuthEnrollment.Type, AuthEnrollment> pair = setupEnrollments$lambda$12$map(mFAMethod, this);
                    List<MFAMethodsViewModel.MFAMethod> values = MFAMethodsViewModel.MFAMethod.INSTANCE.values();
                    ListIterator<MFAMethodsViewModel.MFAMethod> listIterator = values.listIterator(values.size());
                    while (listIterator.hasPrevious()) {
                        MFAMethodsViewModel.MFAMethod previous = listIterator.previous();
                        if (CollectionsKt.listOf((Object[]) new MFAMethodsViewModel.MFAMethod[]{MFAMethodsViewModel.MFAMethod.Push.INSTANCE, MFAMethodsViewModel.MFAMethod.SMS.INSTANCE}).contains(previous)) {
                            Pair<AuthEnrollment.Type, AuthEnrollment> pair2 = setupEnrollments$lambda$12$map(previous, this);
                            ArrayList<AuthEnrollment> arrayList2 = arrayList;
                            boolean z = arrayList2 instanceof Collection;
                            if (!z || !arrayList2.isEmpty()) {
                                Iterator it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    if (((AuthEnrollment) it.next()).getType() == pair.getFirst()) {
                                        break;
                                    }
                                }
                            }
                            arrayList.add(0, pair.getSecond());
                            if (!z || !arrayList2.isEmpty()) {
                                Iterator it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                    if (((AuthEnrollment) it2.next()).getType() == pair2.getFirst()) {
                                        break;
                                    }
                                }
                            }
                            ListIterator listIterator2 = arrayList.listIterator(arrayList.size());
                            while (true) {
                                if (listIterator2.hasPrevious()) {
                                    if (((AuthEnrollment) listIterator2.previous()).getType() == pair.getFirst()) {
                                        i2 = listIterator2.nextIndex();
                                        break;
                                    }
                                } else {
                                    i2 = -1;
                                    break;
                                }
                            }
                            arrayList.add(i2 + 1, pair2.getSecond());
                            for (final AuthEnrollment authEnrollment : arrayList2) {
                                LinearLayout linearLayout = getBinding().mfaEnrollments;
                                Context context = getBinding().mfaEnrollments.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice = new CellSelectionDetailedCardSlice(context, null, 0, 6, null);
                                int indexOf = arrayList.indexOf(authEnrollment);
                                CellSelectionDetailedCardSlice.setupSlice$default(cellSelectionDetailedCardSlice, indexOf == 0 ? i4 : 0, indexOf == CollectionsKt.getLastIndex(arrayList) ? i4 : 0, false, 4, null);
                                int i5 = WhenMappings.$EnumSwitchMapping$0[authEnrollment.getType().ordinal()];
                                if (i5 != i4) {
                                    if (i5 == i3) {
                                        CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice2 = cellSelectionDetailedCardSlice;
                                        setUniconsIcon(cellSelectionDetailedCardSlice2, MFAMethodsViewModel.MFAMethod.SMS.INSTANCE.getIcon());
                                        cellSelectionDetailedCardSlice.showChevron();
                                        if (Intrinsics.areEqual(authEnrollment, this.mAddSMSEnrollment)) {
                                            cellSelectionDetailedCardSlice.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16956getSettingsMfaFactorSmsDisabledTitleJxLJQgU(), new MfSParam[0]));
                                            CellSelectionDetailed.setFooter$default(cellSelectionDetailedCardSlice2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16955getSettingsMfaFactorSmsDisabledDescriptionJxLJQgU(), new MfSParam[0]), false, i3, null);
                                            cellSelectionDetailedCardSlice.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.SecurityMFAActivity$SecurityMFAFragment$$ExternalSyntheticLambda3
                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    SecurityMFAActivity.SecurityMFAFragment.setupEnrollments$lambda$19$lambda$18$lambda$16(SecurityMFAActivity.SecurityMFAFragment.this, authEnrollment, view);
                                                }
                                            });
                                        } else {
                                            MfS.Companion companion = MfS.INSTANCE;
                                            String m16958getSettingsMfaFactorSmsEnabledTitleJxLJQgU = MfSSmithersKey.INSTANCE.m16958getSettingsMfaFactorSmsEnabledTitleJxLJQgU();
                                            MfSParam[] mfSParamArr = new MfSParam[i4];
                                            mfSParamArr[0] = new MfSParam(MfSParam.Key.Value.INSTANCE, authEnrollment.getName());
                                            cellSelectionDetailedCardSlice.setText(companion.m12700smithersCeaDx_A(m16958getSettingsMfaFactorSmsEnabledTitleJxLJQgU, mfSParamArr));
                                            CellSelectionDetailed.setFooter$default(cellSelectionDetailedCardSlice2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16957getSettingsMfaFactorSmsEnabledDescriptionJxLJQgU(), new MfSParam[0]), false, 2, null);
                                            cellSelectionDetailedCardSlice.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.SecurityMFAActivity$SecurityMFAFragment$$ExternalSyntheticLambda4
                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    SecurityMFAActivity.SecurityMFAFragment.setupEnrollments$lambda$19$lambda$18$lambda$17(SecurityMFAActivity.SecurityMFAFragment.this, authEnrollment, enrollments, view);
                                                }
                                            });
                                            i = 2;
                                        }
                                    }
                                    i = i3;
                                } else {
                                    CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice3 = cellSelectionDetailedCardSlice;
                                    setUniconsIcon(cellSelectionDetailedCardSlice3, MFAMethodsViewModel.MFAMethod.Push.INSTANCE.getIcon());
                                    cellSelectionDetailedCardSlice.showChevron();
                                    if (Intrinsics.areEqual(authEnrollment, this.mAddPushEnrollment)) {
                                        cellSelectionDetailedCardSlice.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16946getSettingsMfaFactorPushDisabledTitleJxLJQgU(), new MfSParam[0]));
                                        CellSelectionDetailed.setFooter$default(cellSelectionDetailedCardSlice3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16945getSettingsMfaFactorPushDisabledDescriptionJxLJQgU(), new MfSParam[0]), false, 2, null);
                                        cellSelectionDetailedCardSlice.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.SecurityMFAActivity$SecurityMFAFragment$$ExternalSyntheticLambda1
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                SecurityMFAActivity.SecurityMFAFragment.setupEnrollments$lambda$19$lambda$18$lambda$14(SecurityMFAActivity.SecurityMFAFragment.this, authEnrollment, view);
                                            }
                                        });
                                        i = 2;
                                    } else {
                                        cellSelectionDetailedCardSlice.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16948getSettingsMfaFactorPushEnabledTitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, authEnrollment.getName())));
                                        i = 2;
                                        CellSelectionDetailed.setFooter$default(cellSelectionDetailedCardSlice3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16947getSettingsMfaFactorPushEnabledDescriptionJxLJQgU(), new MfSParam[0]), false, 2, null);
                                        cellSelectionDetailedCardSlice.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.SecurityMFAActivity$SecurityMFAFragment$$ExternalSyntheticLambda2
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                SecurityMFAActivity.SecurityMFAFragment.setupEnrollments$lambda$19$lambda$18$lambda$15(SecurityMFAActivity.SecurityMFAFragment.this, authEnrollment, enrollments, view);
                                            }
                                        });
                                    }
                                }
                                linearLayout.addView(cellSelectionDetailedCardSlice);
                                i3 = i;
                                i4 = 1;
                            }
                            return;
                        }
                    }
                    throw new NoSuchElementException("List contains no element matching the predicate.");
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        private static final Pair<AuthEnrollment.Type, AuthEnrollment> setupEnrollments$lambda$12$map(MFAMethodsViewModel.MFAMethod mFAMethod, SecurityMFAFragment securityMFAFragment) {
            if (Intrinsics.areEqual(mFAMethod, MFAMethodsViewModel.MFAMethod.Push.INSTANCE)) {
                return TuplesKt.to(AuthEnrollment.Type.PUSH, securityMFAFragment.mAddPushEnrollment);
            }
            return TuplesKt.to(AuthEnrollment.Type.SMS, securityMFAFragment.mAddSMSEnrollment);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setupEnrollments$lambda$19$lambda$18$lambda$14(SecurityMFAFragment securityMFAFragment, AuthEnrollment authEnrollment, View view) {
            if (Build.VERSION.SDK_INT >= 33) {
                PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (companion.canPostNotifications(context)) {
                    Context context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    securityMFAFragment.add(context2, authEnrollment.getType());
                    return;
                }
                PermissionUtils.INSTANCE.requestPermissionPostNotifications(securityMFAFragment.requireActivity(), securityMFAFragment.notificationsResultLauncher);
                return;
            }
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            securityMFAFragment.add(context3, authEnrollment.getType());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setupEnrollments$lambda$19$lambda$18$lambda$15(SecurityMFAFragment securityMFAFragment, AuthEnrollment authEnrollment, List list, View view) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            securityMFAFragment.remove(context, authEnrollment, setupEnrollments$isLast(list));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setupEnrollments$lambda$19$lambda$18$lambda$16(SecurityMFAFragment securityMFAFragment, AuthEnrollment authEnrollment, View view) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            securityMFAFragment.add(context, authEnrollment.getType());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setupEnrollments$lambda$19$lambda$18$lambda$17(SecurityMFAFragment securityMFAFragment, AuthEnrollment authEnrollment, List list, View view) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            securityMFAFragment.remove(context, authEnrollment, setupEnrollments$isLast(list));
        }

        private final void add(Context context, AuthEnrollment.Type enrollmentType) {
            MFAMode mFAMode;
            MFAActivity.Companion companion = MFAActivity.INSTANCE;
            ActivityResultLauncher<Intent> activityResultLauncher = this.mResultLauncherRefreshContent;
            int i = WhenMappings.$EnumSwitchMapping$0[enrollmentType.ordinal()];
            if (i == 1) {
                mFAMode = MFAMode.RegisterDevicePushOnly;
            } else if (i == 2) {
                mFAMode = MFAMode.RegisterDeviceSmsOnly;
            } else {
                throw new IllegalArgumentException("Enrollment type: '" + enrollmentType + "' is not supported. Check your code!");
            }
            MFAActivity.Companion.launchForResult$default(companion, context, activityResultLauncher, mFAMode, null, null, null, null, null, null, TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
        }

        private final void remove(final Context context, final AuthEnrollment enrollment, final boolean isLast) {
            final BottomSheetWrapContentDialog bottomSheetWrapContentDialog = new BottomSheetWrapContentDialog();
            BottomSheetWrapContentContent bottomSheetWrapContentContent = new BottomSheetWrapContentContent(context, null, 0, 6, null);
            BottomSheetWrapContentContent.setUniconsIconWithRoundBG$default(bottomSheetWrapContentContent, HugeIcons.INSTANCE.getIcon("information-circle"), null, 2, null);
            bottomSheetWrapContentContent.setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16938getSettingsMfaFactorGeneralRemovePromptTitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, enrollment.getName())));
            bottomSheetWrapContentContent.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16937getSettingsMfaFactorGeneralRemovePromptDescriptionJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, enrollment.getName())));
            bottomSheetWrapContentContent.setButton(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16936getSettingsMfaFactorGeneralRemovePromptCtaConfirmJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.SecurityMFAActivity$SecurityMFAFragment$$ExternalSyntheticLambda9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecurityMFAActivity.SecurityMFAFragment.remove$lambda$23$lambda$22$lambda$20(BottomSheetWrapContentDialog.this, context, isLast, this, enrollment, view);
                }
            });
            bottomSheetWrapContentContent.setButton(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16935getSettingsMfaFactorGeneralRemovePromptCtaCancelJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.SecurityMFAActivity$SecurityMFAFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BottomSheetWrapContentDialog.this.dismiss();
                }
            });
            Unit unit = Unit.INSTANCE;
            bottomSheetWrapContentDialog.show(this, bottomSheetWrapContentContent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void remove$lambda$23$lambda$22$lambda$20(BottomSheetWrapContentDialog bottomSheetWrapContentDialog, Context context, boolean z, SecurityMFAFragment securityMFAFragment, AuthEnrollment authEnrollment, View view) {
            bottomSheetWrapContentDialog.dismiss();
            MFAActivity.Companion.launchForResult$default(MFAActivity.INSTANCE, context, z ? securityMFAFragment.mResultLauncherFinishActivity : securityMFAFragment.mResultLauncherRefreshContent, MFAMode.RemoveDevice, null, null, null, null, authEnrollment, Boolean.valueOf(z), MenuKt.InTransitionDuration, null);
        }
    }
}
