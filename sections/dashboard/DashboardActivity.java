package com.moneyfarm.sections.dashboard;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.appupdate.AppUpdateOptions;
import com.google.android.play.core.install.InstallState;
import com.google.android.play.core.install.InstallStateUpdatedListener;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.MfApplication;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.databinding.ScreenDashboardBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.account.AccountFragment;
import com.moneyfarm.sections.dashboard.DashboardActivity;
import com.moneyfarm.sections.dashboard.blog.BlogFragment;
import com.moneyfarm.sections.dashboard.consultant.ConsultantFragment;
import com.moneyfarm.sections.dashboard.explore.ExploreFragment;
import com.moneyfarm.sections.dashboard.investments.InvestmentsFragment;
import com.moneyfarm.tools.DevelopmentToolsKt;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: DashboardActivity.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0002\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\u0006\u0010\n\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/dashboard/DashboardActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "mFragment", "Lcom/moneyfarm/sections/dashboard/DashboardActivity$DashboardFragment;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "handlePendingRoute", "Companion", "DashboardFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DashboardActivity extends MfAbsPinActivity {
    private static final String FRAGMENT_TAG = "DashboardActivity.DashboardFragment.TAG";
    private DashboardFragment mFragment;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: DashboardActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\"\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/dashboard/DashboardActivity$Companion;", "", "<init>", "()V", "FRAGMENT_TAG", "", "launch", "", "context", "Landroid/content/Context;", "paramName", "param", "Ljava/io/Serializable;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            if (context == null) {
                return;
            }
            Intent intent = new Intent(context, (Class<?>) DashboardActivity.class);
            intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
            intent.addFlags(32768);
            context.startActivity(intent);
        }

        public final void launch(Context context, String paramName, Serializable param) {
            Intrinsics.checkNotNullParameter(paramName, "paramName");
            if (context == null) {
                return;
            }
            context.startActivity(new Intent(context, (Class<?>) DashboardActivity.class).addFlags(SQLiteDatabase.CREATE_IF_NECESSARY).addFlags(32768).putExtra(paramName, param));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OnBackPressedDispatcherKt.addCallback(getOnBackPressedDispatcher(), this, true, new Function1() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreate$lambda$0;
                onCreate$lambda$0 = DashboardActivity.onCreate$lambda$0(DashboardActivity.this, (OnBackPressedCallback) obj);
                return onCreate$lambda$0;
            }
        });
        DashboardFragment newInstance = DashboardFragment.INSTANCE.newInstance();
        this.mFragment = newInstance;
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, newInstance, FRAGMENT_TAG).commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(DashboardActivity dashboardActivity, OnBackPressedCallback addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        dashboardActivity.moveTaskToBack(true);
        return Unit.INSTANCE;
    }

    public final void handlePendingRoute() {
        DashboardFragment dashboardFragment = this.mFragment;
        if (dashboardFragment != null) {
            dashboardFragment.handlePendingRoute();
        }
    }

    /* compiled from: DashboardActivity.kt */
    @Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 P2\u00020\u0001:\u0001PB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020.H\u0002J\b\u00102\u001a\u000200H\u0016J$\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u001a\u0010;\u001a\u0002002\u0006\u0010<\u001a\u0002042\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\b\u0010=\u001a\u000200H\u0002J\b\u0010>\u001a\u000200H\u0002J\b\u0010?\u001a\u000200H\u0002J\u001a\u0010@\u001a\u00020+2\b\u0010<\u001a\u0004\u0018\u0001042\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010C\u001a\u0002002\u0006\u0010A\u001a\u00020BH\u0002J\b\u0010E\u001a\u000200H\u0016J\b\u0010F\u001a\u000200H\u0016J\u0014\u0010G\u001a\u0002002\n\b\u0002\u0010H\u001a\u0004\u0018\u00010(H\u0002J\u0012\u0010I\u001a\u0002002\b\u0010H\u001a\u0004\u0018\u00010(H\u0002J\u0014\u0010L\u001a\u0004\u0018\u00010K2\b\u0010<\u001a\u0004\u0018\u000104H\u0003J\b\u0010O\u001a\u000200H\u0002R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020+0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020.0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020NX\u0082.¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lcom/moneyfarm/sections/dashboard/DashboardActivity$DashboardFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "mDashboardViewModel", "Lcom/moneyfarm/sections/dashboard/DashboardViewModel;", "getMDashboardViewModel", "()Lcom/moneyfarm/sections/dashboard/DashboardViewModel;", "mDashboardViewModel$delegate", "Lkotlin/Lazy;", "mUserDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "getMUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "mUserDataSource$delegate", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "mDataManager", "Lcom/moneyfarm/core/Datamanager;", "getMDataManager", "()Lcom/moneyfarm/core/Datamanager;", "mDataManager$delegate", "mPaymentRepository", "Lcom/moneyfarm/domain/repository/PaymentRepository;", "getMPaymentRepository", "()Lcom/moneyfarm/domain/repository/PaymentRepository;", "mPaymentRepository$delegate", "fragments", "", "accountFragmentRef", "Lcom/moneyfarm/sections/account/account/AccountFragment;", "binding", "Lcom/moneyfarm/databinding/ScreenDashboardBinding;", "mUserObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/user/UserEntity;", "mBlogNotificationObserver", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "mCanAskForReviewObserver", "mShowAdvisoryCartObserver", "", "handleRouteToAdvisoryCart", "", "redirectUrl", "handlePendingRoute", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "runChecks", "checkForReview", "checkForCustomWizard", "selectItem", "itemId", "", "reselectItem", "isPaused", "onPause", "onResume", "setupTabBar", SentryBaseEvent.JsonKeys.USER, "setupTabBarAccount", "mInAppUpdateSnackbar", "Lcom/google/android/material/snackbar/Snackbar;", "getInAppUpdateSnackbar", "mInAppUpdateStateUpdatedListener", "Lcom/google/android/play/core/install/InstallStateUpdatedListener;", "checkInAppUpdates", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class DashboardFragment extends MfAbsFragment {
        private AccountFragment accountFragmentRef;
        private ScreenDashboardBinding binding;
        private final List<MfAbsFragment> fragments;
        private boolean isPaused;

        /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
        private final Lazy mAppRouter;
        private final Observer<LiveDataResult<Boolean>> mBlogNotificationObserver;
        private final Observer<Boolean> mCanAskForReviewObserver;

        /* renamed from: mDashboardViewModel$delegate, reason: from kotlin metadata */
        private final Lazy mDashboardViewModel;

        /* renamed from: mDataManager$delegate, reason: from kotlin metadata */
        private final Lazy mDataManager;
        private Snackbar mInAppUpdateSnackbar;
        private InstallStateUpdatedListener mInAppUpdateStateUpdatedListener;

        /* renamed from: mPaymentRepository$delegate, reason: from kotlin metadata */
        private final Lazy mPaymentRepository;
        private final Observer<String> mShowAdvisoryCartObserver;

        /* renamed from: mUserDataSource$delegate, reason: from kotlin metadata */
        private final Lazy mUserDataSource;
        private final Observer<UserEntity> mUserObserver;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: DashboardActivity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Companion.FragmentsOrder.values().length];
                try {
                    iArr[Companion.FragmentsOrder.Blog.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Companion.FragmentsOrder.Consultant.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Companion.FragmentsOrder.Explore.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Companion.FragmentsOrder.Investments.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public DashboardFragment() {
            MfAbsFragment blogFragment;
            final DashboardFragment dashboardFragment = this;
            final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$special$$inlined$activityViewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final FragmentActivity invoke() {
                    return Fragment.this.requireActivity();
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mDashboardViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<DashboardViewModel>() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$special$$inlined$activityViewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.dashboard.DashboardViewModel, androidx.lifecycle.ViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final DashboardViewModel invoke() {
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
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(DashboardViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
            final DashboardFragment dashboardFragment2 = this;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            final Qualifier qualifier2 = null;
            final Object[] objArr = 0 == true ? 1 : 0;
            this.mUserDataSource = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<UserDataSource>() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$special$$inlined$inject$default$1
                /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.domain.datasource.UserDataSource, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                public final UserDataSource invoke() {
                    ComponentCallbacks componentCallbacks = dashboardFragment2;
                    return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(UserDataSource.class), qualifier2, objArr);
                }
            });
            LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
            final Object[] objArr2 = 0 == true ? 1 : 0;
            final Object[] objArr3 = 0 == true ? 1 : 0;
            this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$special$$inlined$inject$default$2
                /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
                @Override // kotlin.jvm.functions.Function0
                public final AppRouter invoke() {
                    ComponentCallbacks componentCallbacks = dashboardFragment2;
                    return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), objArr2, objArr3);
                }
            });
            LazyThreadSafetyMode lazyThreadSafetyMode3 = LazyThreadSafetyMode.SYNCHRONIZED;
            final Object[] objArr4 = 0 == true ? 1 : 0;
            final Object[] objArr5 = 0 == true ? 1 : 0;
            this.mDataManager = LazyKt.lazy(lazyThreadSafetyMode3, (Function0) new Function0<Datamanager>() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$special$$inlined$inject$default$3
                /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.Datamanager, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                public final Datamanager invoke() {
                    ComponentCallbacks componentCallbacks = dashboardFragment2;
                    return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(Datamanager.class), objArr4, objArr5);
                }
            });
            LazyThreadSafetyMode lazyThreadSafetyMode4 = LazyThreadSafetyMode.SYNCHRONIZED;
            final Object[] objArr6 = 0 == true ? 1 : 0;
            final Object[] objArr7 = 0 == true ? 1 : 0;
            this.mPaymentRepository = LazyKt.lazy(lazyThreadSafetyMode4, (Function0) new Function0<PaymentRepository>() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$special$$inlined$inject$default$4
                /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.domain.repository.PaymentRepository, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                public final PaymentRepository invoke() {
                    ComponentCallbacks componentCallbacks = dashboardFragment2;
                    return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(PaymentRepository.class), objArr6, objArr7);
                }
            });
            List createListBuilder = CollectionsKt.createListBuilder();
            Iterator<E> it = Companion.FragmentsOrder.getEntries().iterator();
            while (it.hasNext()) {
                int i = WhenMappings.$EnumSwitchMapping$0[((Companion.FragmentsOrder) it.next()).ordinal()];
                if (i == 1) {
                    blogFragment = new BlogFragment();
                } else if (i == 2) {
                    blogFragment = new ConsultantFragment();
                } else if (i == 3) {
                    blogFragment = new ExploreFragment();
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    blogFragment = new InvestmentsFragment();
                }
                createListBuilder.add(blogFragment);
            }
            this.fragments = CollectionsKt.build(createListBuilder);
            this.mUserObserver = new Observer() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda10
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    DashboardActivity.DashboardFragment.this.setupTabBar((UserEntity) obj);
                }
            };
            this.mBlogNotificationObserver = new Observer() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda11
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    DashboardActivity.DashboardFragment.mBlogNotificationObserver$lambda$4(DashboardActivity.DashboardFragment.this, (LiveDataResult) obj);
                }
            };
            this.mCanAskForReviewObserver = new Observer() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda12
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    DashboardActivity.DashboardFragment.mCanAskForReviewObserver$lambda$7(DashboardActivity.DashboardFragment.this, ((Boolean) obj).booleanValue());
                }
            };
            this.mShowAdvisoryCartObserver = new Observer() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda13
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    DashboardActivity.DashboardFragment.mShowAdvisoryCartObserver$lambda$8(DashboardActivity.DashboardFragment.this, (String) obj);
                }
            };
            this.isPaused = true;
        }

        /* compiled from: DashboardActivity.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/dashboard/DashboardActivity$DashboardFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/dashboard/DashboardActivity$DashboardFragment;", "FragmentsOrder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final DashboardFragment newInstance() {
                Bundle bundle = new Bundle();
                DashboardFragment dashboardFragment = new DashboardFragment();
                dashboardFragment.setArguments(bundle);
                return dashboardFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: DashboardActivity.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/DashboardActivity$DashboardFragment$Companion$FragmentsOrder;", "", "<init>", "(Ljava/lang/String;I)V", "Investments", "Explore", "Blog", "Consultant", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class FragmentsOrder {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ FragmentsOrder[] $VALUES;
                public static final FragmentsOrder Investments = new FragmentsOrder("Investments", 0);
                public static final FragmentsOrder Explore = new FragmentsOrder("Explore", 1);
                public static final FragmentsOrder Blog = new FragmentsOrder("Blog", 2);
                public static final FragmentsOrder Consultant = new FragmentsOrder("Consultant", 3);

                private static final /* synthetic */ FragmentsOrder[] $values() {
                    return new FragmentsOrder[]{Investments, Explore, Blog, Consultant};
                }

                public static EnumEntries<FragmentsOrder> getEntries() {
                    return $ENTRIES;
                }

                public static FragmentsOrder valueOf(String str) {
                    return (FragmentsOrder) Enum.valueOf(FragmentsOrder.class, str);
                }

                public static FragmentsOrder[] values() {
                    return (FragmentsOrder[]) $VALUES.clone();
                }

                private FragmentsOrder(String str, int i) {
                }

                static {
                    FragmentsOrder[] $values = $values();
                    $VALUES = $values;
                    $ENTRIES = EnumEntriesKt.enumEntries($values);
                }
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final DashboardViewModel getMDashboardViewModel() {
            return (DashboardViewModel) this.mDashboardViewModel.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final UserDataSource getMUserDataSource() {
            return (UserDataSource) this.mUserDataSource.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final AppRouter getMAppRouter() {
            return (AppRouter) this.mAppRouter.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Datamanager getMDataManager() {
            return (Datamanager) this.mDataManager.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final PaymentRepository getMPaymentRepository() {
            return (PaymentRepository) this.mPaymentRepository.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mBlogNotificationObserver$lambda$4(DashboardFragment dashboardFragment, LiveDataResult res) {
            Intrinsics.checkNotNullParameter(res, "res");
            if (res instanceof LiveDataResult.Success) {
                ScreenDashboardBinding screenDashboardBinding = dashboardFragment.binding;
                ScreenDashboardBinding screenDashboardBinding2 = null;
                if (screenDashboardBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenDashboardBinding = null;
                }
                MenuItem findItem = screenDashboardBinding.navigation.getMenu().findItem(R.id.action_blog);
                findItem.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13949getHomeTabBlogJxLJQgU(), new MfSParam[0]));
                HugeIcons icon = HugeIcons.INSTANCE.getIcon("news");
                ScreenDashboardBinding screenDashboardBinding3 = dashboardFragment.binding;
                if (screenDashboardBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenDashboardBinding2 = screenDashboardBinding3;
                }
                Context context = screenDashboardBinding2.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                findItem.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon, context, 0, 0, ((Boolean) ((LiveDataResult.Success) res).getData()).booleanValue(), (Integer) null, false, 22, (Object) null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mCanAskForReviewObserver$lambda$7(final DashboardFragment dashboardFragment, boolean z) {
            final FragmentActivity activity;
            if (!z || (activity = dashboardFragment.getActivity()) == null) {
                return;
            }
            final ReviewManager create = ReviewManagerFactory.create(activity);
            create.requestReviewFlow().addOnCompleteListener(new OnCompleteListener() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda0
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    DashboardActivity.DashboardFragment.mCanAskForReviewObserver$lambda$7$lambda$6$lambda$5(FragmentActivity.this, dashboardFragment, create, task);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mCanAskForReviewObserver$lambda$7$lambda$6$lambda$5(FragmentActivity fragmentActivity, DashboardFragment dashboardFragment, ReviewManager reviewManager, Task it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.isSuccessful()) {
                MfAbsPinActivity mfAbsPinActivity = fragmentActivity instanceof MfAbsPinActivity ? (MfAbsPinActivity) fragmentActivity : null;
                if (mfAbsPinActivity != null) {
                    MfAbsPinActivity.skipPasscodeOnResume$default(mfAbsPinActivity, 0L, 1, null);
                }
                Trackers.INSTANCE.trackEvent(new TrackableEvent.RateAppPrompt());
                dashboardFragment.getMDataManager().setLastPromptReview();
                reviewManager.launchReviewFlow(fragmentActivity, (ReviewInfo) it.getResult());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mShowAdvisoryCartObserver$lambda$8(DashboardFragment dashboardFragment, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            dashboardFragment.handleRouteToAdvisoryCart(it);
        }

        private final void handleRouteToAdvisoryCart(final String redirectUrl) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                BottomSheetContent style = BottomSheetContent.setIcon$default(new BottomSheetContent(activity).setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13108getCartWebForwardingTitleJxLJQgU(), new MfSParam[0])), R.drawable.mf_cart, null, 2, null).setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13107getCartWebForwardingMarkdownJxLJQgU(), new MfSParam[0])).setStyle(BottomSheetContent.Style.Result);
                final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(this), style, null, 2, null);
                BottomSheetContent.setButton$default(style, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13106getCartWebForwardingCtaJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DashboardActivity.DashboardFragment.handleRouteToAdvisoryCart$lambda$10$lambda$9(BottomSheetDialog.this, this, redirectUrl, view);
                    }
                }, 4, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void handleRouteToAdvisoryCart$lambda$10$lambda$9(BottomSheetDialog bottomSheetDialog, DashboardFragment dashboardFragment, String str, View view) {
            bottomSheetDialog.dismiss();
            dashboardFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }

        @Override // com.moneyfarm.MfAbsFragment
        public void handlePendingRoute() {
            View view = getView();
            if (view == null) {
                return;
            }
            FragmentActivity activity = getActivity();
            Application application = activity != null ? activity.getApplication() : null;
            MfApplication mfApplication = application instanceof MfApplication ? (MfApplication) application : null;
            if (mfApplication != null) {
                AppRoute.RouteTo pendingRoute = mfApplication.getPendingRoute();
                mfApplication.setPendingRoute(null);
                if (pendingRoute == null) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new DashboardActivity$DashboardFragment$handlePendingRoute$1(this, pendingRoute, view, null), 3, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void handlePendingRoute$selectItem(DashboardFragment dashboardFragment, int i) {
            ScreenDashboardBinding screenDashboardBinding = dashboardFragment.binding;
            ScreenDashboardBinding screenDashboardBinding2 = null;
            if (screenDashboardBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenDashboardBinding = null;
            }
            View findViewById = screenDashboardBinding.navigation.findViewById(i);
            if (findViewById != null) {
                dashboardFragment.selectItem(findViewById, i);
                ScreenDashboardBinding screenDashboardBinding3 = dashboardFragment.binding;
                if (screenDashboardBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenDashboardBinding2 = screenDashboardBinding3;
                }
                screenDashboardBinding2.navigation.setSelectedItemId(i);
            }
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenDashboardBinding inflate = ScreenDashboardBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            ScreenDashboardBinding screenDashboardBinding = null;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            final View onInflateView = onInflateView(root);
            ScreenDashboardBinding screenDashboardBinding2 = this.binding;
            if (screenDashboardBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenDashboardBinding2 = null;
            }
            screenDashboardBinding2.navigation.setLabelVisibilityMode(1);
            setupTabBar$default(this, null, 1, null);
            Integer mCurrentItemId = getMDashboardViewModel().getMCurrentItemId();
            if (mCurrentItemId != null) {
                int intValue = mCurrentItemId.intValue();
                ScreenDashboardBinding screenDashboardBinding3 = this.binding;
                if (screenDashboardBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenDashboardBinding3 = null;
                }
                if (intValue != screenDashboardBinding3.navigation.getSelectedItemId()) {
                    ScreenDashboardBinding screenDashboardBinding4 = this.binding;
                    if (screenDashboardBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenDashboardBinding4 = null;
                    }
                    screenDashboardBinding4.navigation.setSelectedItemId(intValue);
                }
            }
            ScreenDashboardBinding screenDashboardBinding5 = this.binding;
            if (screenDashboardBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenDashboardBinding5 = null;
            }
            selectItem(onInflateView, screenDashboardBinding5.navigation.getSelectedItemId());
            ScreenDashboardBinding screenDashboardBinding6 = this.binding;
            if (screenDashboardBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenDashboardBinding6 = null;
            }
            screenDashboardBinding6.navigation.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda14
                @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
                public final boolean onNavigationItemSelected(MenuItem menuItem) {
                    boolean onCreateView$lambda$14;
                    onCreateView$lambda$14 = DashboardActivity.DashboardFragment.onCreateView$lambda$14(DashboardActivity.DashboardFragment.this, onInflateView, menuItem);
                    return onCreateView$lambda$14;
                }
            });
            ScreenDashboardBinding screenDashboardBinding7 = this.binding;
            if (screenDashboardBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenDashboardBinding = screenDashboardBinding7;
            }
            screenDashboardBinding.navigation.setOnItemReselectedListener(new NavigationBarView.OnItemReselectedListener() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda15
                @Override // com.google.android.material.navigation.NavigationBarView.OnItemReselectedListener
                public final void onNavigationItemReselected(MenuItem menuItem) {
                    DashboardActivity.DashboardFragment.onCreateView$lambda$15(DashboardActivity.DashboardFragment.this, menuItem);
                }
            });
            return onInflateView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean onCreateView$lambda$14(DashboardFragment dashboardFragment, View view, MenuItem it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return dashboardFragment.selectItem(view, it.getItemId());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$15(DashboardFragment dashboardFragment, MenuItem it) {
            Intrinsics.checkNotNullParameter(it, "it");
            dashboardFragment.reselectItem(it.getItemId());
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            getMDashboardViewModel().getBlogNotificationStatusLivaData().observe(getViewLifecycleOwner(), this.mBlogNotificationObserver);
            getMDashboardViewModel().getShowAdvisoryCartLiveEvent().observe(getViewLifecycleOwner(), this.mShowAdvisoryCartObserver);
            getMDashboardViewModel().getUserLiveData().observe(getViewLifecycleOwner(), this.mUserObserver);
            getMDashboardViewModel().getCanAskForReviewLiveData().observe(getViewLifecycleOwner(), this.mCanAskForReviewObserver);
            getMDashboardViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new DashboardActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onViewCreated$lambda$16;
                    onViewCreated$lambda$16 = DashboardActivity.DashboardFragment.onViewCreated$lambda$16(DashboardActivity.DashboardFragment.this, (AppRoute.RouteTo) obj);
                    return onViewCreated$lambda$16;
                }
            }));
            runChecks();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$16(DashboardFragment dashboardFragment, AppRoute.RouteTo routeTo) {
            AppRouter mAppRouter = dashboardFragment.getMAppRouter();
            FragmentActivity activity = dashboardFragment.getActivity();
            Intrinsics.checkNotNull(routeTo);
            AppRouter.navigateTo$default(mAppRouter, activity, routeTo, false, 4, null);
            return Unit.INSTANCE;
        }

        private final void runChecks() {
            DashboardViewModel mDashboardViewModel = getMDashboardViewModel();
            FragmentActivity activity = getActivity();
            Application application = activity != null ? activity.getApplication() : null;
            MfApplication mfApplication = application instanceof MfApplication ? (MfApplication) application : null;
            mDashboardViewModel.checkForJustSignedUp(mfApplication != null ? mfApplication.getLandingRoute() : null, new Function0() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit runChecks$lambda$17;
                    runChecks$lambda$17 = DashboardActivity.DashboardFragment.runChecks$lambda$17(DashboardActivity.DashboardFragment.this);
                    return runChecks$lambda$17;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit runChecks$lambda$17(DashboardFragment dashboardFragment) {
            dashboardFragment.getMDashboardViewModel().checkNewBlogArticles();
            dashboardFragment.checkForReview();
            dashboardFragment.checkForCustomWizard();
            dashboardFragment.checkInAppUpdates();
            return Unit.INSTANCE;
        }

        private final void checkForReview() {
            getMDashboardViewModel().canAskForReview();
        }

        private final void checkForCustomWizard() {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            Context applicationContext = activity.getApplicationContext();
            MfApplication mfApplication = applicationContext instanceof MfApplication ? (MfApplication) applicationContext : null;
            if (mfApplication != null && DevelopmentToolsKt.developerOptionsEnabled()) {
                FragmentActivity fragmentActivity = activity;
                if (DevelopmentToolsKt.customWizardEnabled(fragmentActivity) && mfApplication.getShowCustomWizardAlert()) {
                    MfAlertUtils.INSTANCE.showMessage(activity, "Custom Wizard reminder", "You are running Wizard API calls on custom server.\n\nIP address: " + DevelopmentToolsKt.customWizardIPAddress(fragmentActivity) + "\nPort: " + DevelopmentToolsKt.customWizardPort(fragmentActivity));
                }
                mfApplication.setShowCustomWizardAlert(false);
            }
        }

        private final boolean selectItem(View view, int itemId) {
            final AccountFragment accountFragment;
            if (view == null) {
                return false;
            }
            if (itemId == R.id.action_dashboard) {
                accountFragment = this.fragments.get(Companion.FragmentsOrder.Investments.ordinal());
            } else if (itemId == R.id.action_explore) {
                accountFragment = this.fragments.get(Companion.FragmentsOrder.Explore.ordinal());
            } else if (itemId == R.id.action_blog) {
                accountFragment = this.fragments.get(Companion.FragmentsOrder.Blog.ordinal());
            } else if (itemId == R.id.action_consultant) {
                accountFragment = this.fragments.get(Companion.FragmentsOrder.Consultant.ordinal());
            } else {
                if (itemId != R.id.action_account) {
                    return false;
                }
                AccountFragment newInstance = AccountFragment.INSTANCE.newInstance();
                this.accountFragmentRef = newInstance;
                accountFragment = newInstance;
            }
            getMDashboardViewModel().setCurrentItemId(itemId);
            getChildFragmentManager().beginTransaction().replace(R.id.child_content, accountFragment).commitAllowingStateLoss();
            view.post(new Runnable() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    DashboardActivity.DashboardFragment.selectItem$lambda$19(DashboardActivity.DashboardFragment.this, accountFragment);
                }
            });
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void selectItem$lambda$19(DashboardFragment dashboardFragment, MfAbsFragment mfAbsFragment) {
            dashboardFragment.setupToolbar(mfAbsFragment.getTitle(), false);
            mfAbsFragment.customizeToolbar(dashboardFragment.getToolbar());
        }

        private final void reselectItem(int itemId) {
            AccountFragment accountFragment;
            if (itemId == R.id.action_dashboard) {
                MfAbsFragment mfAbsFragment = this.fragments.get(Companion.FragmentsOrder.Investments.ordinal());
                Intrinsics.checkNotNull(mfAbsFragment, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.investments.InvestmentsFragment");
                ((InvestmentsFragment) mfAbsFragment).scrollToTop();
                return;
            }
            if (itemId == R.id.action_explore) {
                MfAbsFragment mfAbsFragment2 = this.fragments.get(Companion.FragmentsOrder.Explore.ordinal());
                Intrinsics.checkNotNull(mfAbsFragment2, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.explore.ExploreFragment");
                ExploreFragment exploreFragment = (ExploreFragment) mfAbsFragment2;
                exploreFragment.update();
                exploreFragment.scrollToTop();
                return;
            }
            if (itemId == R.id.action_blog) {
                MfAbsFragment mfAbsFragment3 = this.fragments.get(Companion.FragmentsOrder.Blog.ordinal());
                Intrinsics.checkNotNull(mfAbsFragment3, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.blog.BlogFragment");
                ((BlogFragment) mfAbsFragment3).scrollToTop();
            } else if (itemId == R.id.action_consultant) {
                MfAbsFragment mfAbsFragment4 = this.fragments.get(Companion.FragmentsOrder.Consultant.ordinal());
                Intrinsics.checkNotNull(mfAbsFragment4, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.consultant.ConsultantFragment");
                ((ConsultantFragment) mfAbsFragment4).scrollToTop();
            } else {
                if (itemId != R.id.action_account || (accountFragment = this.accountFragmentRef) == null) {
                    return;
                }
                accountFragment.scrollToTop();
            }
        }

        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onPause() {
            super.onPause();
            this.isPaused = true;
        }

        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            this.isPaused = false;
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    DashboardActivity.DashboardFragment.onResume$lambda$21(DashboardActivity.DashboardFragment.this);
                }
            }, 500L);
            getMDashboardViewModel().getUser();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onResume$lambda$21(DashboardFragment dashboardFragment) {
            if (dashboardFragment.isPaused) {
                return;
            }
            dashboardFragment.runChecks();
            dashboardFragment.handlePendingRoute();
        }

        static /* synthetic */ void setupTabBar$default(DashboardFragment dashboardFragment, UserEntity userEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                userEntity = null;
            }
            dashboardFragment.setupTabBar(userEntity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setupTabBar(UserEntity user) {
            ScreenDashboardBinding screenDashboardBinding = this.binding;
            ScreenDashboardBinding screenDashboardBinding2 = null;
            if (screenDashboardBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenDashboardBinding = null;
            }
            MenuItem findItem = screenDashboardBinding.navigation.getMenu().findItem(R.id.action_dashboard);
            findItem.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13951getHomeTabDashboardJxLJQgU(), new MfSParam[0]));
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("home-08");
            ScreenDashboardBinding screenDashboardBinding3 = this.binding;
            if (screenDashboardBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenDashboardBinding3 = null;
            }
            Context context = screenDashboardBinding3.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            findItem.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon, context, 0, 0, false, (Integer) null, false, 62, (Object) null));
            ScreenDashboardBinding screenDashboardBinding4 = this.binding;
            if (screenDashboardBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenDashboardBinding4 = null;
            }
            MenuItem findItem2 = screenDashboardBinding4.navigation.getMenu().findItem(R.id.action_explore);
            findItem2.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13952getHomeTabExploreJxLJQgU(), new MfSParam[0]));
            HugeIcons icon2 = HugeIcons.INSTANCE.getIcon("dashboard-square-add");
            ScreenDashboardBinding screenDashboardBinding5 = this.binding;
            if (screenDashboardBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenDashboardBinding5 = null;
            }
            Context context2 = screenDashboardBinding5.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            findItem2.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon2, context2, 0, 0, false, (Integer) null, false, 62, (Object) null));
            ScreenDashboardBinding screenDashboardBinding6 = this.binding;
            if (screenDashboardBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenDashboardBinding6 = null;
            }
            MenuItem findItem3 = screenDashboardBinding6.navigation.getMenu().findItem(R.id.action_blog);
            findItem3.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13949getHomeTabBlogJxLJQgU(), new MfSParam[0]));
            HugeIcons icon3 = HugeIcons.INSTANCE.getIcon("news");
            ScreenDashboardBinding screenDashboardBinding7 = this.binding;
            if (screenDashboardBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenDashboardBinding7 = null;
            }
            Context context3 = screenDashboardBinding7.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            LiveDataResult<Boolean> value = getMDashboardViewModel().getBlogNotificationStatusLivaData().getValue();
            LiveDataResult.Success success = value instanceof LiveDataResult.Success ? (LiveDataResult.Success) value : null;
            findItem3.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon3, context3, 0, 0, success != null ? ((Boolean) success.getData()).booleanValue() : false, (Integer) null, false, 22, (Object) null));
            ScreenDashboardBinding screenDashboardBinding8 = this.binding;
            if (screenDashboardBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenDashboardBinding8 = null;
            }
            MenuItem findItem4 = screenDashboardBinding8.navigation.getMenu().findItem(R.id.action_consultant);
            findItem4.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13950getHomeTabConsultantJxLJQgU(), new MfSParam[0]));
            HugeIcons icon4 = HugeIcons.INSTANCE.getIcon("bubble-chat-user");
            ScreenDashboardBinding screenDashboardBinding9 = this.binding;
            if (screenDashboardBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenDashboardBinding2 = screenDashboardBinding9;
            }
            Context context4 = screenDashboardBinding2.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            findItem4.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon4, context4, 0, 0, false, (Integer) null, false, 62, (Object) null));
            setupTabBarAccount(user);
        }

        private final void setupTabBarAccount(UserEntity user) {
            UserEntity.PersonalDetails personalDetails;
            String firstName;
            ScreenDashboardBinding screenDashboardBinding = this.binding;
            ScreenDashboardBinding screenDashboardBinding2 = null;
            if (screenDashboardBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenDashboardBinding = null;
            }
            MenuItem findItem = screenDashboardBinding.navigation.getMenu().findItem(R.id.action_account);
            findItem.setTitle((user == null || (personalDetails = user.getPersonalDetails()) == null || (firstName = personalDetails.getFirstName()) == null || firstName.length() <= 0) ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13946getHomeTabAccountJxLJQgU(), new MfSParam[0]) : user.getPersonalDetails().getFirstName());
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("user-square");
            ScreenDashboardBinding screenDashboardBinding3 = this.binding;
            if (screenDashboardBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenDashboardBinding2 = screenDashboardBinding3;
            }
            Context context = screenDashboardBinding2.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            findItem.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon, context, 0, 0, false, (Integer) null, false, 62, (Object) null));
        }

        private final Snackbar getInAppUpdateSnackbar(View view) {
            if (view == null) {
                return null;
            }
            Snackbar snackbar = this.mInAppUpdateSnackbar;
            if (snackbar != null) {
                return snackbar;
            }
            Snackbar make = Snackbar.make(view, "", -2);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Snackbar backgroundTint = make.setBackgroundTint(DSExtensionsKt.tokenToColor(context, com.moneyfarm.designSystem.R.color.InterfaceFeedbackInfoLightest));
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Snackbar textColor = backgroundTint.setTextColor(DSExtensionsKt.tokenToColor(context2, com.moneyfarm.designSystem.R.color.InterfaceOnFeedbackLightest));
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            Snackbar actionTextColor = textColor.setActionTextColor(DSExtensionsKt.tokenToColor(context3, com.moneyfarm.designSystem.R.color.InterfaceOnFeedbackLightest));
            Intrinsics.checkNotNullExpressionValue(actionTextColor, "setActionTextColor(...)");
            return actionTextColor;
        }

        private final void checkInAppUpdates() {
            final FragmentActivity activity = getActivity();
            if (activity != null && getMDataManager().showInAppUpdatePrompt()) {
                final AppUpdateManager create = AppUpdateManagerFactory.create(activity);
                Task<AppUpdateInfo> appUpdateInfo = create.getAppUpdateInfo();
                final Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit checkInAppUpdates$lambda$35$lambda$33;
                        checkInAppUpdates$lambda$35$lambda$33 = DashboardActivity.DashboardFragment.checkInAppUpdates$lambda$35$lambda$33(DashboardActivity.DashboardFragment.this, activity, create, (AppUpdateInfo) obj);
                        return checkInAppUpdates$lambda$35$lambda$33;
                    }
                };
                appUpdateInfo.addOnSuccessListener(new OnSuccessListener() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda9
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        Function1.this.invoke(obj);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit checkInAppUpdates$lambda$35$lambda$33(final DashboardFragment dashboardFragment, FragmentActivity fragmentActivity, final AppUpdateManager appUpdateManager, AppUpdateInfo appUpdateInfo) {
            if (appUpdateInfo.updateAvailability() == 3 || (appUpdateInfo.updateAvailability() == 2 && appUpdateInfo.isUpdateTypeAllowed(0))) {
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                dashboardFragment.mInAppUpdateStateUpdatedListener = new InstallStateUpdatedListener() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda7
                    @Override // com.google.android.play.core.listener.StateUpdatedListener
                    public final void onStateUpdate(InstallState installState) {
                        DashboardActivity.DashboardFragment.checkInAppUpdates$lambda$35$lambda$33$lambda$32(Ref.BooleanRef.this, dashboardFragment, appUpdateManager, installState);
                    }
                };
                FragmentActivity fragmentActivity2 = fragmentActivity;
                if (isNotAttached.isNotAttached(fragmentActivity2)) {
                    return Unit.INSTANCE;
                }
                dashboardFragment.getMDataManager().setInAppUpdatePrompted();
                InstallStateUpdatedListener installStateUpdatedListener = dashboardFragment.mInAppUpdateStateUpdatedListener;
                if (installStateUpdatedListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInAppUpdateStateUpdatedListener");
                    installStateUpdatedListener = null;
                }
                appUpdateManager.registerListener(installStateUpdatedListener);
                appUpdateManager.startUpdateFlow(appUpdateInfo, fragmentActivity2, AppUpdateOptions.defaultOptions(0));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void checkInAppUpdates$lambda$35$lambda$33$lambda$32(final Ref.BooleanRef booleanRef, final DashboardFragment dashboardFragment, final AppUpdateManager appUpdateManager, InstallState it) {
            final Snackbar inAppUpdateSnackbar;
            Intrinsics.checkNotNullParameter(it, "it");
            int installStatus = it.installStatus();
            if (installStatus == 2) {
                if (booleanRef.element || (inAppUpdateSnackbar = dashboardFragment.getInAppUpdateSnackbar(dashboardFragment.getView())) == null) {
                    return;
                }
                dashboardFragment.mInAppUpdateSnackbar = inAppUpdateSnackbar;
                inAppUpdateSnackbar.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13019getAppOutdatedInAppDownloadingJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, (int) ((it.bytesDownloaded() / it.totalBytesToDownload()) * 100))));
                inAppUpdateSnackbar.setAction(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13016getAppOutdatedInAppCtaHideJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DashboardActivity.DashboardFragment.checkInAppUpdates$lambda$35$lambda$33$lambda$32$lambda$29$lambda$28(Ref.BooleanRef.this, inAppUpdateSnackbar, dashboardFragment, view);
                    }
                });
                inAppUpdateSnackbar.show();
                return;
            }
            if (installStatus != 11) {
                return;
            }
            InstallStateUpdatedListener installStateUpdatedListener = dashboardFragment.mInAppUpdateStateUpdatedListener;
            if (installStateUpdatedListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInAppUpdateStateUpdatedListener");
                installStateUpdatedListener = null;
            }
            appUpdateManager.unregisterListener(installStateUpdatedListener);
            Snackbar inAppUpdateSnackbar2 = dashboardFragment.getInAppUpdateSnackbar(dashboardFragment.getView());
            if (inAppUpdateSnackbar2 != null) {
                dashboardFragment.mInAppUpdateSnackbar = inAppUpdateSnackbar2;
                inAppUpdateSnackbar2.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13018getAppOutdatedInAppDownloadedJxLJQgU(), new MfSParam[0]));
                inAppUpdateSnackbar2.setAction(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13017getAppOutdatedInAppCtaInstallJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.DashboardActivity$DashboardFragment$$ExternalSyntheticLambda6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AppUpdateManager.this.completeUpdate();
                    }
                });
                inAppUpdateSnackbar2.show();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void checkInAppUpdates$lambda$35$lambda$33$lambda$32$lambda$29$lambda$28(Ref.BooleanRef booleanRef, Snackbar snackbar, DashboardFragment dashboardFragment, View view) {
            booleanRef.element = true;
            snackbar.dismiss();
            dashboardFragment.mInAppUpdateSnackbar = null;
        }
    }
}
