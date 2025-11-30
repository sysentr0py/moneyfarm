package com.moneyfarm.sections.account.account;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.databinding.ScreenAccountBinding;
import com.moneyfarm.databinding.UiComponentVersionCodeBinding;
import com.moneyfarm.dialogs.BottomSheetWrapContentDialog;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.account.AccountFragment;
import com.moneyfarm.sections.account.account.AccountViewModel;
import com.moneyfarm.sections.account.account.models.AbsAccountViewHolderModel;
import com.moneyfarm.sections.account.account.models.AccountFooterViewHolderModel;
import com.moneyfarm.sections.account.account.models.AccountItemViewHolderModel;
import com.moneyfarm.sections.account.account.models.AccountPackageViewHolderModel;
import com.moneyfarm.sections.account.account.models.AccountViewHolderType;
import com.moneyfarm.sections.account.account.viewholders.AccountFooterViewHolder;
import com.moneyfarm.sections.account.account.viewholders.AccountItemViewHolder;
import com.moneyfarm.sections.account.account.viewholders.AccountPackageCardViewHolder;
import com.moneyfarm.sections.dashboard.DashboardViewModel;
import com.moneyfarm.sections.dashboard.shared.utils.ToolbarUtils;
import com.moneyfarm.sections.signup.AuthorizationViewModel;
import com.moneyfarm.sections.splash.AnimatedSplashActivity;
import com.moneyfarm.sections.theme.ThemeVariantsSettings;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: AccountFragment.kt */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0002CDB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010-\u001a\u00020.H\u0016J$\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u001a\u00107\u001a\u0002082\u0006\u00109\u001a\u0002002\b\u00105\u001a\u0004\u0018\u000106H\u0016J\b\u0010:\u001a\u000208H\u0016J\u0006\u0010;\u001a\u000208J\u0012\u0010<\u001a\u0002082\b\u0010=\u001a\u0004\u0018\u00010>H\u0016J\b\u0010?\u001a\u000208H\u0016J\b\u0010@\u001a\u00020AH\u0002J\b\u0010B\u001a\u000208H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u000e\u001a\u0004\b \u0010!R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u000e\u001a\u0004\b%\u0010&R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/moneyfarm/sections/account/account/AccountFragment;", "Lcom/moneyfarm/MfAbsFragment;", "Lcom/moneyfarm/sections/account/account/AccountViewModel$InteroperabilityDelegate;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "adapter", "Lcom/moneyfarm/sections/account/account/AccountFragment$AccountAdapter;", "mDashboardViewModel", "Lcom/moneyfarm/sections/dashboard/DashboardViewModel;", "getMDashboardViewModel", "()Lcom/moneyfarm/sections/dashboard/DashboardViewModel;", "mDashboardViewModel$delegate", "Lkotlin/Lazy;", "mAuthorizationViewModel", "Lcom/moneyfarm/sections/signup/AuthorizationViewModel;", "getMAuthorizationViewModel", "()Lcom/moneyfarm/sections/signup/AuthorizationViewModel;", "mAuthorizationViewModel$delegate", "mDatamanager", "Lcom/moneyfarm/core/Datamanager;", "getMDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "mDatamanager$delegate", "mUserDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "getMUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "mUserDataSource$delegate", "mAccountViewModel", "Lcom/moneyfarm/sections/account/account/AccountViewModel;", "getMAccountViewModel", "()Lcom/moneyfarm/sections/account/account/AccountViewModel;", "mAccountViewModel$delegate", "mPreferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "getMPreferencesManager", "()Lcom/moneyfarm/core/utils/PreferencesManager;", "mPreferencesManager$delegate", "binding", "Lcom/moneyfarm/databinding/ScreenAccountBinding;", "mPortfolioReviewObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/sections/account/account/models/AbsAccountViewHolderModel;", "getTitle", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onStart", "scrollToTop", "customizeToolbar", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "onClickLogout", "showThemeVariantsSettings", "Lcom/moneyfarm/dialogs/BottomSheetWrapContentDialog;", "onClickThemes", "Companion", "AccountAdapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AccountFragment extends MfAbsFragment implements AccountViewModel.InteroperabilityDelegate {
    private final AccountAdapter adapter = new AccountAdapter();
    private ScreenAccountBinding binding;

    /* renamed from: mAccountViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mAccountViewModel;

    /* renamed from: mAuthorizationViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mAuthorizationViewModel;

    /* renamed from: mDashboardViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mDashboardViewModel;

    /* renamed from: mDatamanager$delegate, reason: from kotlin metadata */
    private final Lazy mDatamanager;
    private final Observer<AbsAccountViewHolderModel> mPortfolioReviewObserver;

    /* renamed from: mPreferencesManager$delegate, reason: from kotlin metadata */
    private final Lazy mPreferencesManager;

    /* renamed from: mUserDataSource$delegate, reason: from kotlin metadata */
    private final Lazy mUserDataSource;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public AccountFragment() {
        final AccountFragment accountFragment = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.account.account.AccountFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mDashboardViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<DashboardViewModel>() { // from class: com.moneyfarm.sections.account.account.AccountFragment$special$$inlined$activityViewModel$default$2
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
        final AccountFragment accountFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier2 = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.mAuthorizationViewModel = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AuthorizationViewModel>() { // from class: com.moneyfarm.sections.account.account.AccountFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.sections.signup.AuthorizationViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final AuthorizationViewModel invoke() {
                ComponentCallbacks componentCallbacks = accountFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AuthorizationViewModel.class), qualifier2, objArr);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        this.mDatamanager = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<Datamanager>() { // from class: com.moneyfarm.sections.account.account.AccountFragment$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.Datamanager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final Datamanager invoke() {
                ComponentCallbacks componentCallbacks = accountFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(Datamanager.class), objArr2, objArr3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode3 = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr4 = 0 == true ? 1 : 0;
        final Object[] objArr5 = 0 == true ? 1 : 0;
        this.mUserDataSource = LazyKt.lazy(lazyThreadSafetyMode3, (Function0) new Function0<UserDataSource>() { // from class: com.moneyfarm.sections.account.account.AccountFragment$special$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.domain.datasource.UserDataSource, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final UserDataSource invoke() {
                ComponentCallbacks componentCallbacks = accountFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(UserDataSource.class), objArr4, objArr5);
            }
        });
        final Function0 function04 = new Function0() { // from class: com.moneyfarm.sections.account.account.AccountFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder mAccountViewModel_delegate$lambda$0;
                mAccountViewModel_delegate$lambda$0 = AccountFragment.mAccountViewModel_delegate$lambda$0(AccountFragment.this);
                return mAccountViewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.account.account.AccountFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier3 = null;
        this.mAccountViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<AccountViewModel>() { // from class: com.moneyfarm.sections.account.account.AccountFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.account.account.AccountViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final AccountViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier4 = qualifier3;
                Function0 function06 = function05;
                Function0 function07 = function02;
                Function0 function08 = function04;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function06.invoke()).getViewModelStore();
                if (function07 == null || (defaultViewModelCreationExtras = (CreationExtras) function07.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(AccountViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier4, AndroidKoinScopeExtKt.getKoinScope(fragment), function08, 4, null);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode4 = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr6 = 0 == true ? 1 : 0;
        final Object[] objArr7 = 0 == true ? 1 : 0;
        this.mPreferencesManager = LazyKt.lazy(lazyThreadSafetyMode4, (Function0) new Function0<PreferencesManager>() { // from class: com.moneyfarm.sections.account.account.AccountFragment$special$$inlined$inject$default$4
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.utils.PreferencesManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final PreferencesManager invoke() {
                ComponentCallbacks componentCallbacks = accountFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), objArr6, objArr7);
            }
        });
        this.mPortfolioReviewObserver = new Observer() { // from class: com.moneyfarm.sections.account.account.AccountFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AccountFragment.mPortfolioReviewObserver$lambda$1(AccountFragment.this, (AbsAccountViewHolderModel) obj);
            }
        };
    }

    /* compiled from: AccountFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/account/account/AccountFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/account/account/AccountFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AccountFragment newInstance() {
            return new AccountFragment();
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.Account;
    }

    private final DashboardViewModel getMDashboardViewModel() {
        return (DashboardViewModel) this.mDashboardViewModel.getValue();
    }

    private final AuthorizationViewModel getMAuthorizationViewModel() {
        return (AuthorizationViewModel) this.mAuthorizationViewModel.getValue();
    }

    private final Datamanager getMDatamanager() {
        return (Datamanager) this.mDatamanager.getValue();
    }

    private final UserDataSource getMUserDataSource() {
        return (UserDataSource) this.mUserDataSource.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AccountViewModel getMAccountViewModel() {
        return (AccountViewModel) this.mAccountViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder mAccountViewModel_delegate$lambda$0(AccountFragment accountFragment) {
        return ParametersHolderKt.parametersOf(accountFragment);
    }

    private final PreferencesManager getMPreferencesManager() {
        return (PreferencesManager) this.mPreferencesManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mPortfolioReviewObserver$lambda$1(AccountFragment accountFragment, AbsAccountViewHolderModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        accountFragment.adapter.pushViewHolderModel(it);
    }

    @Override // com.moneyfarm.MfAbsFragment
    public CharSequence getTitle() {
        String str;
        UserEntity cachedUserEntity = getMUserDataSource().getCachedUserEntity();
        if (cachedUserEntity == null || (str = isNotAttached.getFullName(cachedUserEntity)) == null) {
            str = "";
        }
        String str2 = str;
        if (str2.length() == 0) {
            str2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13946getHomeTabAccountJxLJQgU(), new MfSParam[0]);
        }
        return str2;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenAccountBinding inflate = ScreenAccountBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ScreenAccountBinding screenAccountBinding = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        RecyclerView root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        View onInflateView = onInflateView(root);
        ScreenAccountBinding screenAccountBinding2 = this.binding;
        if (screenAccountBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenAccountBinding2 = null;
        }
        screenAccountBinding2.recyclerView.setLayoutManager(new LinearLayoutManager(onInflateView.getContext(), 1, false));
        ScreenAccountBinding screenAccountBinding3 = this.binding;
        if (screenAccountBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenAccountBinding = screenAccountBinding3;
        }
        screenAccountBinding.recyclerView.setAdapter(this.adapter);
        return onInflateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new AccountFragment$onViewCreated$1(this, null), 3, null);
        getMAccountViewModel().getFooterLiveData().observe(getViewLifecycleOwner(), this.mPortfolioReviewObserver);
        getMAccountViewModel().getItemsLiveData().observe(getViewLifecycleOwner(), this.mPortfolioReviewObserver);
        getMAccountViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new AccountFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.account.account.AccountFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$3;
                onViewCreated$lambda$3 = AccountFragment.onViewCreated$lambda$3(AccountFragment.this, view, (AppRoute.RouteTo) obj);
                return onViewCreated$lambda$3;
            }
        }));
        if (getMDashboardViewModel().getMThemeVariantChanged()) {
            getMDashboardViewModel().resetThemeVariantChanged();
            showThemeVariantsSettings();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(AccountFragment accountFragment, View view, AppRoute.RouteTo routeTo) {
        AppRouter appRouter = accountFragment.getAppRouter();
        Context context = view.getContext();
        Intrinsics.checkNotNull(routeTo);
        AppRouter.navigateTo$default(appRouter, context, routeTo, false, 4, null);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        getMAccountViewModel().onStart();
    }

    public final void scrollToTop() {
        ScreenAccountBinding screenAccountBinding = this.binding;
        if (screenAccountBinding != null) {
            if (screenAccountBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenAccountBinding = null;
            }
            screenAccountBinding.recyclerView.smoothScrollToPosition(0);
        }
    }

    @Override // com.moneyfarm.MfAbsFragment
    public void customizeToolbar(Toolbar toolbar) {
        ToolbarUtils.setupForTitle$default(ToolbarUtils.INSTANCE, toolbar, 0, 1, null);
    }

    @Override // com.moneyfarm.sections.account.account.AccountViewModel.InteroperabilityDelegate
    public void onClickLogout() {
        String m12700smithersCeaDx_A;
        String m12700smithersCeaDx_A2;
        if (getMAuthorizationViewModel().isDeviceEnrolled()) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13006getAlertLogoutMfaTitleJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13005getAlertLogoutMfaDescriptionJxLJQgU(), new MfSParam[0]);
        } else {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13004getAlertLogoutDefaultTitleJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13003getAlertLogoutDefaultDescriptionJxLJQgU(), new MfSParam[0]);
        }
        MfAlertUtils.INSTANCE.showMessage(requireContext(), m12700smithersCeaDx_A, m12700smithersCeaDx_A2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13899getGenericCtaConfirmJxLJQgU(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.sections.account.account.AccountFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AccountFragment.onClickLogout$lambda$6(AccountFragment.this, dialogInterface, i);
            }
        }, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13897getGenericCtaCancelJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClickLogout$lambda$6(final AccountFragment accountFragment, DialogInterface dialogInterface, int i) {
        accountFragment.getMAuthorizationViewModel().logout().observe(accountFragment.getViewLifecycleOwner(), new AccountFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.account.account.AccountFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onClickLogout$lambda$6$lambda$5$lambda$4;
                onClickLogout$lambda$6$lambda$5$lambda$4 = AccountFragment.onClickLogout$lambda$6$lambda$5$lambda$4(AccountFragment.this, (Boolean) obj);
                return onClickLogout$lambda$6$lambda$5$lambda$4;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClickLogout$lambda$6$lambda$5$lambda$4(AccountFragment accountFragment, Boolean bool) {
        FeatureProviders.Companion.setGuest$default(FeatureProviders.INSTANCE, accountFragment.getMPreferencesManager().getGuestId(), accountFragment.getMDatamanager().getPlatformEntity(), null, 4, null);
        AnimatedSplashActivity.Companion.launch$default(AnimatedSplashActivity.INSTANCE, accountFragment.requireContext(), false, null, 6, null);
        FragmentActivity activity = accountFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    private final BottomSheetWrapContentDialog showThemeVariantsSettings() {
        return ThemeVariantsSettings.INSTANCE.showThemeVariantsSettings(this, getMPreferencesManager(), new Function0() { // from class: com.moneyfarm.sections.account.account.AccountFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit showThemeVariantsSettings$lambda$7;
                showThemeVariantsSettings$lambda$7 = AccountFragment.showThemeVariantsSettings$lambda$7(AccountFragment.this);
                return showThemeVariantsSettings$lambda$7;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showThemeVariantsSettings$lambda$7(AccountFragment accountFragment) {
        accountFragment.getMDashboardViewModel().setThemeVariantChanged();
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.account.account.AccountViewModel.InteroperabilityDelegate
    public void onClickThemes() {
        showThemeVariantsSettings();
    }

    /* compiled from: AccountFragment.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/account/account/AccountFragment$AccountAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "viewHolderList", "", "Lcom/moneyfarm/sections/account/account/models/AbsAccountViewHolderModel;", "pushViewHolderModel", "", "viewHolderModel", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "getItemCount", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class AccountAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        public static final int TYPE_ACCOUNT_FOOTER = 1;
        public static final int TYPE_ACCOUNT_ITEMS = 0;
        public static final int TYPE_PACKAGE_CARD = 2;
        private final List<AbsAccountViewHolderModel> viewHolderList = new ArrayList();
        public static final int $stable = 8;

        /* compiled from: AccountFragment.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AccountViewHolderType.values().length];
                try {
                    iArr[AccountViewHolderType.Items.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AccountViewHolderType.Footer.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AccountViewHolderType.Package.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean pushViewHolderModel$lambda$0(AbsAccountViewHolderModel absAccountViewHolderModel, AbsAccountViewHolderModel it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Intrinsics.areEqual(it.getViewHolderId(), absAccountViewHolderModel.getViewHolderId());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean pushViewHolderModel$lambda$1(Function1 function1, Object obj) {
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }

        public final synchronized void pushViewHolderModel(final AbsAccountViewHolderModel viewHolderModel) {
            Intrinsics.checkNotNullParameter(viewHolderModel, "viewHolderModel");
            List<AbsAccountViewHolderModel> list = this.viewHolderList;
            final Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.account.account.AccountFragment$AccountAdapter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean pushViewHolderModel$lambda$0;
                    pushViewHolderModel$lambda$0 = AccountFragment.AccountAdapter.pushViewHolderModel$lambda$0(AbsAccountViewHolderModel.this, (AbsAccountViewHolderModel) obj);
                    return Boolean.valueOf(pushViewHolderModel$lambda$0);
                }
            };
            list.removeIf(new Predicate() { // from class: com.moneyfarm.sections.account.account.AccountFragment$AccountAdapter$$ExternalSyntheticLambda1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean pushViewHolderModel$lambda$1;
                    pushViewHolderModel$lambda$1 = AccountFragment.AccountAdapter.pushViewHolderModel$lambda$1(Function1.this, obj);
                    return pushViewHolderModel$lambda$1;
                }
            });
            this.viewHolderList.add(viewHolderModel);
            List<AbsAccountViewHolderModel> list2 = this.viewHolderList;
            if (list2.size() > 1) {
                CollectionsKt.sortWith(list2, new Comparator() { // from class: com.moneyfarm.sections.account.account.AccountFragment$AccountAdapter$pushViewHolderModel$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(((AbsAccountViewHolderModel) t).getItemWeight()), Integer.valueOf(((AbsAccountViewHolderModel) t2).getItemWeight()));
                    }
                });
            }
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            int i = WhenMappings.$EnumSwitchMapping$0[this.viewHolderList.get(position).getViewHolderType().ordinal()];
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 1;
            }
            if (i == 3) {
                return 2;
            }
            throw new NoWhenBranchMatchedException();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (viewType == 0) {
                LinearLayout linearLayout = new LinearLayout(parent.getContext());
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                linearLayout.setOrientation(1);
                return new AccountItemViewHolder(linearLayout, parent);
            }
            if (viewType == 1) {
                UiComponentVersionCodeBinding inflate = UiComponentVersionCodeBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                return new AccountFooterViewHolder(inflate, parent);
            }
            if (viewType == 2) {
                return new AccountPackageCardViewHolder(parent);
            }
            throw new IllegalStateException("ViewHolder with viewType " + viewType + " is not supported");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (holder instanceof AccountFooterViewHolder) {
                AbsAccountViewHolderModel absAccountViewHolderModel = this.viewHolderList.get(position);
                Intrinsics.checkNotNull(absAccountViewHolderModel, "null cannot be cast to non-null type com.moneyfarm.sections.account.account.models.AccountFooterViewHolderModel");
                ((AccountFooterViewHolder) holder).setItem((AccountFooterViewHolderModel) absAccountViewHolderModel);
            } else if (holder instanceof AccountItemViewHolder) {
                AbsAccountViewHolderModel absAccountViewHolderModel2 = this.viewHolderList.get(position);
                Intrinsics.checkNotNull(absAccountViewHolderModel2, "null cannot be cast to non-null type com.moneyfarm.sections.account.account.models.AccountItemViewHolderModel");
                ((AccountItemViewHolder) holder).setItem((AccountItemViewHolderModel) absAccountViewHolderModel2);
            } else if (holder instanceof AccountPackageCardViewHolder) {
                AbsAccountViewHolderModel absAccountViewHolderModel3 = this.viewHolderList.get(position);
                Intrinsics.checkNotNull(absAccountViewHolderModel3, "null cannot be cast to non-null type com.moneyfarm.sections.account.account.models.AccountPackageViewHolderModel");
                ((AccountPackageCardViewHolder) holder).setItem((AccountPackageViewHolderModel) absAccountViewHolderModel3);
            } else {
                throw new IllegalStateException("ViewHolder " + holder + " is not supported");
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getGlobalSize() {
            return this.viewHolderList.size();
        }
    }
}
