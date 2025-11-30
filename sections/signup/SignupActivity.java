package com.moneyfarm.sections.signup;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.ActivityKt;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import androidx.navigation.fragment.NavHostFragment;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsUnsignedActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenSignupBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.login.LoginActivity;
import com.moneyfarm.sections.platformpicker.PlatformPickerActivity;
import com.moneyfarm.sections.signup.SignupActivity;
import com.moneyfarm.sections.signup.SignupViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.SelectionIconView;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: SignupActivity.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\r\u0010\u0010\u001a\u00020\rH\u0010¢\u0006\u0002\b\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupActivity;", "Lcom/moneyfarm/MfAbsUnsignedActivity;", "<init>", "()V", "signupFragment", "Lcom/moneyfarm/sections/signup/SignupActivity$SignupFragment;", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "create", "create$app_playStoreRelease", "Companion", "SignupFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SignupActivity extends MfAbsUnsignedActivity {
    public static final String PARAM_FROM_DEEP_LINK = "PARAM_FROM_DEEPLINK";
    public static final String PARAM_INTENT = "PARAM_INTENT";
    public static final String PARAM_JOURNEY = "PARAM_JOURNEY";

    /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
    private final Lazy mAppRouter;
    private SignupFragment signupFragment;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public SignupActivity() {
        final SignupActivity signupActivity = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.signup.SignupActivity$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = signupActivity;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier, objArr);
            }
        });
    }

    /* compiled from: SignupActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ.\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupActivity$Companion;", "", "<init>", "()V", SignupActivity.PARAM_INTENT, "", SignupActivity.PARAM_JOURNEY, "PARAM_FROM_DEEP_LINK", "launch", "", "context", "Landroid/content/Context;", "intent", "journey", "fromDeepLink", "", "launchInNewTask", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void launch$default(Companion companion, Context context, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                z = false;
            }
            companion.launch(context, str, str2, z);
        }

        public final void launch(Context context, String intent, String journey, boolean fromDeepLink) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) SignupActivity.class).putExtra(SignupActivity.PARAM_INTENT, intent).putExtra(SignupActivity.PARAM_JOURNEY, journey).putExtra(SignupActivity.PARAM_FROM_DEEP_LINK, fromDeepLink));
            }
        }

        public static /* synthetic */ void launchInNewTask$default(Companion companion, Context context, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = false;
            }
            companion.launchInNewTask(context, str, str2, z);
        }

        public final void launchInNewTask(Context context, String intent, String journey, boolean fromDeepLink) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) SignupActivity.class).addFlags(SQLiteDatabase.CREATE_IF_NECESSARY).addFlags(32768).putExtra(SignupActivity.PARAM_INTENT, intent).putExtra(SignupActivity.PARAM_JOURNEY, journey).putExtra(SignupActivity.PARAM_FROM_DEEP_LINK, fromDeepLink));
            }
        }
    }

    private final AppRouter getMAppRouter() {
        return (AppRouter) this.mAppRouter.getValue();
    }

    @Override // com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        create$app_playStoreRelease();
    }

    @Override // com.moneyfarm.MfAbsUnsignedActivity
    public void create$app_playStoreRelease() {
        OnBackPressedDispatcherKt.addCallback(getOnBackPressedDispatcher(), this, true, new Function1() { // from class: com.moneyfarm.sections.signup.SignupActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit create$lambda$0;
                create$lambda$0 = SignupActivity.create$lambda$0(SignupActivity.this, (OnBackPressedCallback) obj);
                return create$lambda$0;
            }
        });
        this.signupFragment = new SignupFragment();
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.id.mainContent;
        SignupFragment signupFragment = this.signupFragment;
        if (signupFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signupFragment");
            signupFragment = null;
        }
        beginTransaction.replace(i, signupFragment).commitAllowingStateLoss();
    }

    public static final Unit create$lambda$0(SignupActivity signupActivity, OnBackPressedCallback addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        if (ActivityKt.findNavController(signupActivity, R.id.signupNavHostFragment).navigateUp()) {
            return Unit.INSTANCE;
        }
        if (signupActivity.isTaskRoot()) {
            SignupFragment signupFragment = null;
            AppRouter.navigateTo$default(signupActivity.getMAppRouter(), signupActivity.getActivity(), new AppRoute.RouteToIntro(false, 1, null), false, 4, null);
            SignupFragment signupFragment2 = signupActivity.signupFragment;
            if (signupFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("signupFragment");
            } else {
                signupFragment = signupFragment2;
            }
            signupFragment.clearReferralCode$app_playStoreRelease();
        }
        addCallback.setEnabled(false);
        signupActivity.getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* compiled from: SignupActivity.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0006\u0010\u0019\u001a\u00020\u0017J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\r\u0010\u001c\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u001dJ\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 H\u0002R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupActivity$SignupFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "viewModel", "Lcom/moneyfarm/sections/signup/SignupViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/signup/SignupViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenSignupBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "setupNavigation", "setupObservers", "setupLocalizedContent", "clearReferralCode", "clearReferralCode$app_playStoreRelease", "onLinkClick", "data", "Lcom/moneyfarm/sections/signup/SignupViewModel$LinkClickData;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class SignupFragment extends MfAbsFragment {
        public static final int $stable = 8;
        private ScreenSignupBinding binding;

        /* renamed from: viewModel$delegate, reason: from kotlin metadata */
        private final Lazy viewModel;

        public SignupFragment() {
            final SignupFragment signupFragment = this;
            final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.signup.SignupActivity$SignupFragment$special$$inlined$activityViewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final FragmentActivity invoke() {
                    return Fragment.this.requireActivity();
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<SignupViewModel>() { // from class: com.moneyfarm.sections.signup.SignupActivity$SignupFragment$special$$inlined$activityViewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.signup.SignupViewModel, androidx.lifecycle.ViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final SignupViewModel invoke() {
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
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(SignupViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        public final SignupViewModel getViewModel() {
            return (SignupViewModel) this.viewModel.getValue();
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup r2, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenSignupBinding inflate = ScreenSignupBinding.inflate(inflater, r2, false);
            Intrinsics.checkNotNull(inflate);
            this.binding = inflate;
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            return root;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            ScreenSignupBinding screenSignupBinding = this.binding;
            if (screenSignupBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenSignupBinding = null;
            }
            LinearLayout root = screenSignupBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            onInflateView(root);
            ScreenSignupBinding screenSignupBinding2 = this.binding;
            if (screenSignupBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenSignupBinding2 = null;
            }
            final SelectionIconView selectionIconView = screenSignupBinding2.signupToolbarPlatform;
            selectionIconView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.signup.SignupActivity$SignupFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SignupActivity.SignupFragment.onViewCreated$lambda$2$lambda$1(SelectionIconView.this, view2);
                }
            });
            selectionIconView.setStyle(SelectionBaseView.Style.Transparent);
            selectionIconView.showChevron(true);
            setupNavigation();
            setupObservers();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new SignupActivity$SignupFragment$onViewCreated$2(this, null), 3, null);
            LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new SignupActivity$SignupFragment$onViewCreated$3(this, null), 3, null);
        }

        public static final void onViewCreated$lambda$2$lambda$1(SelectionIconView selectionIconView, View view) {
            PlatformPickerActivity.INSTANCE.launch(selectionIconView.getContext());
        }

        public final void setupNavigation() {
            Intent intent;
            FragmentActivity activity = getActivity();
            boolean z = false;
            if (activity != null && (intent = activity.getIntent()) != null) {
                z = intent.getBooleanExtra(SignupActivity.PARAM_FROM_DEEP_LINK, false);
            }
            Fragment findFragmentById = getChildFragmentManager().findFragmentById(R.id.signupNavHostFragment);
            Intrinsics.checkNotNull(findFragmentById, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
            NavController navController = ((NavHostFragment) findFragmentById).getNavController();
            NavGraph inflate = navController.getNavInflater().inflate(R.navigation.signup_nav);
            if (z) {
                inflate.setStartDestination(R.id.signupStep1Fragment);
            } else {
                inflate.setStartDestination(R.id.preSignupStartFragment);
            }
            navController.setGraph(inflate);
        }

        private final void setupObservers() {
            getViewModel().getLoginClickLiveData().observe(getViewLifecycleOwner(), new SignupActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.signup.SignupActivity$SignupFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = SignupActivity.SignupFragment.setupObservers$lambda$4(SignupActivity.SignupFragment.this, (Boolean) obj);
                    return unit;
                }
            }));
            getViewModel().getLinkClickLiveData().observe(getViewLifecycleOwner(), new SignupActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.signup.SignupActivity$SignupFragment$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = SignupActivity.SignupFragment.setupObservers$lambda$5(SignupActivity.SignupFragment.this, (SignupViewModel.LinkClickData) obj);
                    return unit;
                }
            }));
        }

        public static final Unit setupObservers$lambda$4(SignupFragment signupFragment, Boolean bool) {
            if (bool.booleanValue()) {
                signupFragment.getViewModel().consumeLoginClick();
                LoginActivity.INSTANCE.launch(signupFragment.getContext());
                ScreenSignupBinding screenSignupBinding = signupFragment.binding;
                if (screenSignupBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenSignupBinding = null;
                }
                screenSignupBinding.getRoot().postDelayed(new Runnable() { // from class: com.moneyfarm.sections.signup.SignupActivity$SignupFragment$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SignupActivity.SignupFragment.setupObservers$lambda$4$lambda$3(SignupActivity.SignupFragment.this);
                    }
                }, 500L);
            }
            return Unit.INSTANCE;
        }

        public static final void setupObservers$lambda$4$lambda$3(SignupFragment signupFragment) {
            signupFragment.clearReferralCode$app_playStoreRelease();
            FragmentActivity activity = signupFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }

        public static final Unit setupObservers$lambda$5(SignupFragment signupFragment, SignupViewModel.LinkClickData linkClickData) {
            if (linkClickData.getLink().length() > 0) {
                signupFragment.getViewModel().consumeLinkClick();
                Intrinsics.checkNotNull(linkClickData);
                signupFragment.onLinkClick(linkClickData);
            }
            return Unit.INSTANCE;
        }

        public final void setupLocalizedContent() {
            MfAbsFragment.setupToolbar$default(this, getViewModel().getToolbarTitle(), false, 2, null);
            ScreenSignupBinding screenSignupBinding = this.binding;
            if (screenSignupBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenSignupBinding = null;
            }
            SelectionBaseView.setIcon$default(screenSignupBinding.signupToolbarPlatform, getViewModel().getToolbarPlatformIcon(), null, 2, null);
        }

        public final void clearReferralCode$app_playStoreRelease() {
            getViewModel().clearReferralCode();
        }

        private final void onLinkClick(final SignupViewModel.LinkClickData data) {
            String link = data.getLink();
            if (Intrinsics.areEqual(link, SignupViewModel.MultiMarketing.INSTANCE.getLinkPHTerms$app_playStoreRelease())) {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14288getLinksTermsAndConditionsJxLJQgU(), new MfSParam[0]))));
            } else if (Intrinsics.areEqual(link, SignupViewModel.MultiMarketing.INSTANCE.getLinkPHPrivacy$app_playStoreRelease())) {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14287getLinksPrivacyPolicyLinkJxLJQgU(), new MfSParam[0]))));
            } else if (Intrinsics.areEqual(link, SignupViewModel.MultiMarketing.INSTANCE.getLinkPHChevron$app_playStoreRelease())) {
                BottomSheetDialog.show$default(new BottomSheetDialog(), (Fragment) this, (List) data.getMultiMarketing(), new BottomSheetDialog.OnItemSelectedListener() { // from class: com.moneyfarm.sections.signup.SignupActivity$SignupFragment$onLinkClick$1
                    @Override // com.moneyfarm.dialogs.BottomSheetDialog.OnItemSelectedListener
                    public void onItemClick(BottomSheetDialog dialog, FormCellSelectionDetailed item) {
                        SignupViewModel viewModel;
                        Intrinsics.checkNotNullParameter(dialog, "dialog");
                        Intrinsics.checkNotNullParameter(item, "item");
                        if (item instanceof SignupViewModel.MultiMarketing) {
                            ((SignupViewModel.MultiMarketing) item).setAccepted(!r3.getAccepted());
                            dialog.notifyDataSetChanged();
                            viewModel = SignupActivity.SignupFragment.this.getViewModel();
                            viewModel.updateTermsAndConditions();
                        }
                    }
                }, (String) null, false, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), (ButtonSimple.Style) null, (View.OnClickListener) null, 200, (Object) null).setTextViewHTMLHandler(new Function2() { // from class: com.moneyfarm.sections.signup.SignupActivity$SignupFragment$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit onLinkClick$lambda$7;
                        onLinkClick$lambda$7 = SignupActivity.SignupFragment.onLinkClick$lambda$7(SignupActivity.SignupFragment.this, data, (FormCellSelectionDetailed) obj, (TextView) obj2);
                        return onLinkClick$lambda$7;
                    }
                });
            }
        }

        public static final Unit onLinkClick$lambda$7(SignupFragment signupFragment, final SignupViewModel.LinkClickData linkClickData, FormCellSelectionDetailed item, TextView view) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(view, "view");
            LinkSimple.Companion companion = LinkSimple.INSTANCE;
            LinkStyle linkStyle = LinkStyle.Small;
            CharSequence charSequence = item.get$text();
            companion.setupLinks(view, linkStyle, charSequence != null ? charSequence.toString() : null, new Function1() { // from class: com.moneyfarm.sections.signup.SignupActivity$SignupFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onLinkClick$lambda$7$lambda$6;
                    onLinkClick$lambda$7$lambda$6 = SignupActivity.SignupFragment.onLinkClick$lambda$7$lambda$6(SignupActivity.SignupFragment.this, linkClickData, (String) obj);
                    return onLinkClick$lambda$7$lambda$6;
                }
            });
            return Unit.INSTANCE;
        }

        public static final Unit onLinkClick$lambda$7$lambda$6(SignupFragment signupFragment, SignupViewModel.LinkClickData linkClickData, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            signupFragment.onLinkClick(new SignupViewModel.LinkClickData(it, linkClickData.getMultiMarketing()));
            return Unit.INSTANCE;
        }
    }
}
