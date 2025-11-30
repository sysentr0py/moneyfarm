package com.moneyfarm.sections.intro;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieResult;
import com.airbnb.lottie.model.KeyPath;
import com.google.android.material.tabs.TabLayout;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsUnsignedActivity;
import com.moneyfarm.MfApplication;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenIntroBinding;
import com.moneyfarm.databinding.ScreenIntroPage0Binding;
import com.moneyfarm.databinding.ScreenIntroPage1Binding;
import com.moneyfarm.databinding.ScreenIntroPageBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.sections.intro.IntroActivity;
import com.moneyfarm.sections.intro.IntroViewModel;
import com.moneyfarm.sections.login.LoginActivity;
import com.moneyfarm.sections.platformpicker.PlatformPickerActivity;
import com.moneyfarm.sections.signup.SignupActivity;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.SelectionIconView;
import com.moneyfarm.ui.TrustPilotView;
import com.rudderstack.android.sdk.core.MessageType;
import defpackage.getReadableAddress;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: IntroActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0003\n\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\r\u0010\b\u001a\u00020\u0005H\u0010¢\u0006\u0002\b\t¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/intro/IntroActivity;", "Lcom/moneyfarm/MfAbsUnsignedActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "create", "create$app_playStoreRelease", "Companion", "IntroFragment", "IntroPageFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class IntroActivity extends MfAbsUnsignedActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: IntroActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0014\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/intro/IntroActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "launchInNewTask", "innerPager", "Landroidx/viewpager2/widget/ViewPager2;", "view", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            if (context instanceof MfApplication) {
                launchInNewTask(context);
            } else if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) IntroActivity.class));
            }
        }

        public final void launchInNewTask(Context context) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) IntroActivity.class).addFlags(SQLiteDatabase.CREATE_IF_NECESSARY).addFlags(32768));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ViewPager2 innerPager(View view) {
            if (view != null) {
                return (ViewPager2) view.findViewById(R.id.innerPager);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        create$app_playStoreRelease();
    }

    @Override // com.moneyfarm.MfAbsUnsignedActivity
    public void create$app_playStoreRelease() {
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, IntroFragment.INSTANCE.newInstance()).commitAllowingStateLoss();
    }

    /* compiled from: IntroActivity.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\u0013H\u0002J$\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u001a\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0010\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0010H\u0002J\u0010\u0010%\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0010H\u0002J\b\u0010&\u001a\u00020\u0013H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/intro/IntroActivity$IntroFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "binding", "Lcom/moneyfarm/databinding/ScreenIntroBinding;", "mIntroVM", "Lcom/moneyfarm/sections/intro/IntroViewModel;", "getMIntroVM", "()Lcom/moneyfarm/sections/intro/IntroViewModel;", "mIntroVM$delegate", "Lkotlin/Lazy;", "mShowNextObserver", "Landroidx/lifecycle/Observer;", "", "mShowSignUpObserver", "mSignUpObserver", "", "mSignInObserver", "mNextObserver", "mPageSelectedObserver", "", "setupLocalizedContent", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "showNext", "show", "showSignUp", "onResume", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class IntroFragment extends MfAbsFragment {
        private ScreenIntroBinding binding;

        /* renamed from: mIntroVM$delegate, reason: from kotlin metadata */
        private final Lazy mIntroVM;
        private final Observer<Unit> mNextObserver;
        private final Observer<Integer> mPageSelectedObserver;
        private final Observer<Boolean> mShowNextObserver;
        private final Observer<Boolean> mShowSignUpObserver;
        private final Observer<Unit> mSignInObserver;
        private final Observer<Unit> mSignUpObserver;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public IntroFragment() {
            final IntroFragment introFragment = this;
            final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$special$$inlined$activityViewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final FragmentActivity invoke() {
                    return Fragment.this.requireActivity();
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mIntroVM = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<IntroViewModel>() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$special$$inlined$activityViewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.intro.IntroViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final IntroViewModel invoke() {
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
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(IntroViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
            this.mShowNextObserver = new Observer() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$$ExternalSyntheticLambda4
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    IntroActivity.IntroFragment.this.showNext(((Boolean) obj).booleanValue());
                }
            };
            this.mShowSignUpObserver = new Observer() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$$ExternalSyntheticLambda5
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    IntroActivity.IntroFragment.this.showSignUp(((Boolean) obj).booleanValue());
                }
            };
            this.mSignUpObserver = new Observer() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$$ExternalSyntheticLambda6
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    IntroActivity.IntroFragment.mSignUpObserver$lambda$2(IntroActivity.IntroFragment.this, (Unit) obj);
                }
            };
            this.mSignInObserver = new Observer() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$$ExternalSyntheticLambda7
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    IntroActivity.IntroFragment.mSignInObserver$lambda$3(IntroActivity.IntroFragment.this, (Unit) obj);
                }
            };
            this.mNextObserver = new Observer() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$$ExternalSyntheticLambda8
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    IntroActivity.IntroFragment.mNextObserver$lambda$6(IntroActivity.IntroFragment.this, (Unit) obj);
                }
            };
            this.mPageSelectedObserver = new Observer() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$$ExternalSyntheticLambda9
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    IntroActivity.IntroFragment.mPageSelectedObserver$lambda$8(IntroActivity.IntroFragment.this, ((Integer) obj).intValue());
                }
            };
        }

        /* compiled from: IntroActivity.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/intro/IntroActivity$IntroFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/intro/IntroActivity$IntroFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final IntroFragment newInstance() {
                IntroFragment introFragment = new IntroFragment();
                introFragment.setArguments(new Bundle());
                return introFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final IntroViewModel getMIntroVM() {
            return (IntroViewModel) this.mIntroVM.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mSignUpObserver$lambda$2(IntroFragment introFragment, Unit it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SignupActivity.Companion.launch$default(SignupActivity.INSTANCE, introFragment.requireContext(), null, null, false, 14, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mSignInObserver$lambda$3(IntroFragment introFragment, Unit it) {
            Intrinsics.checkNotNullParameter(it, "it");
            LoginActivity.INSTANCE.launch(introFragment.requireContext());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mNextObserver$lambda$6(IntroFragment introFragment, Unit it) {
            ViewPager2 viewPager2;
            Intrinsics.checkNotNullParameter(it, "it");
            ScreenIntroBinding screenIntroBinding = introFragment.binding;
            if (screenIntroBinding == null || (viewPager2 = screenIntroBinding.pager) == null) {
                return;
            }
            if (viewPager2.getCurrentItem() < introFragment.getMIntroVM().pages() - 1) {
                viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
                viewPager2.getCurrentItem();
                return;
            }
            Companion companion = IntroActivity.INSTANCE;
            ScreenIntroBinding screenIntroBinding2 = introFragment.binding;
            ViewPager2 innerPager = companion.innerPager(screenIntroBinding2 != null ? screenIntroBinding2.pager : null);
            if (innerPager != null) {
                innerPager.setCurrentItem(innerPager.getCurrentItem() + 1);
                innerPager.getCurrentItem();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mPageSelectedObserver$lambda$8(IntroFragment introFragment, int i) {
            TabLayout tabLayout;
            ScreenIntroBinding screenIntroBinding = introFragment.binding;
            if (screenIntroBinding == null || (tabLayout = screenIntroBinding.pagerIndicator) == null) {
                return;
            }
            tabLayout.selectTab(tabLayout.getTabAt(i));
        }

        private final void setupLocalizedContent() {
            ViewPager2 viewPager2;
            ViewPager2 viewPager22;
            ButtonSimple buttonSimple;
            SelectionIconView selectionIconView;
            getMIntroVM().setupLocalizedContent();
            ScreenIntroBinding screenIntroBinding = this.binding;
            RecyclerView.Adapter adapter = null;
            if (screenIntroBinding != null && (selectionIconView = screenIntroBinding.btnPlatform) != null) {
                SelectionBaseView.setIcon$default(selectionIconView, getReadableAddress.getFlag(Datamanager.INSTANCE.getPlatform()), null, 2, null);
            }
            ScreenIntroBinding screenIntroBinding2 = this.binding;
            if (screenIntroBinding2 != null && (buttonSimple = screenIntroBinding2.btnInvest) != null) {
                ButtonSimple.setText$default(buttonSimple, getMIntroVM().signUpCtaLabelLastPage(), false, 2, null);
            }
            ScreenIntroBinding screenIntroBinding3 = this.binding;
            if (screenIntroBinding3 != null && (viewPager22 = screenIntroBinding3.pager) != null) {
                adapter = viewPager22.getAdapter();
            }
            if (adapter != null) {
                getMIntroVM().reset();
            }
            ScreenIntroBinding screenIntroBinding4 = this.binding;
            if (screenIntroBinding4 == null || (viewPager2 = screenIntroBinding4.pager) == null) {
                return;
            }
            final FragmentManager childFragmentManager = getChildFragmentManager();
            final Lifecycle lifecycle = getLifecycle();
            viewPager2.setAdapter(new FragmentStateAdapter(childFragmentManager, lifecycle) { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$setupLocalizedContent$1
                @Override // androidx.viewpager2.adapter.FragmentStateAdapter
                public Fragment createFragment(int position) {
                    return IntroActivity.IntroPageFragment.INSTANCE.newInstance(position);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                /* renamed from: getItemCount */
                public int getGlobalSize() {
                    IntroViewModel mIntroVM;
                    mIntroVM = IntroActivity.IntroFragment.this.getMIntroVM();
                    return mIntroVM.pages();
                }
            });
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenIntroBinding inflate = ScreenIntroBinding.inflate(inflater, container, false);
            this.binding = inflate;
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            onInflateView(root);
            final SelectionIconView selectionIconView = inflate.btnPlatform;
            selectionIconView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$$ExternalSyntheticLambda11
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    IntroActivity.IntroFragment.onCreateView$lambda$18$lambda$10$lambda$9(SelectionIconView.this, view);
                }
            });
            selectionIconView.setStyle(SelectionBaseView.Style.Transparent);
            selectionIconView.showChevron(true);
            ViewPager2 viewPager2 = inflate.pager;
            viewPager2.setOffscreenPageLimit(getMIntroVM().pages());
            viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$onCreateView$1$2$1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageSelected(int position) {
                    IntroViewModel mIntroVM;
                    mIntroVM = IntroActivity.IntroFragment.this.getMIntroVM();
                    mIntroVM.onPageSelected(position);
                }
            });
            TabLayout tabLayout = inflate.pagerIndicator;
            tabLayout.removeAllTabs();
            Iterator<Integer> it = RangesKt.until(0, getMIntroVM().overallPages()).iterator();
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                TabLayout.Tab newTab = tabLayout.newTab();
                newTab.view.setEnabled(false);
                tabLayout.addTab(newTab, nextInt);
            }
            inflate.btnInvest.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$$ExternalSyntheticLambda12
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    IntroActivity.IntroFragment.onCreateView$lambda$18$lambda$16$lambda$15(IntroActivity.IntroFragment.this, view);
                }
            });
            inflate.btnNext.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    IntroActivity.IntroFragment.onCreateView$lambda$18$lambda$17(IntroActivity.IntroFragment.this, view);
                }
            });
            setupLocalizedContent();
            LinearLayout root2 = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "let(...)");
            return root2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$18$lambda$10$lambda$9(SelectionIconView selectionIconView, View view) {
            PlatformPickerActivity.INSTANCE.launch(selectionIconView.getContext());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$18$lambda$16$lambda$15(IntroFragment introFragment, View view) {
            introFragment.getMIntroVM().onSignUp();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$18$lambda$17(IntroFragment introFragment, View view) {
            introFragment.getMIntroVM().onNext();
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            getMIntroVM().getShowNextLiveData().observe(getViewLifecycleOwner(), this.mShowNextObserver);
            getMIntroVM().getShowSignUpLiveData().observe(getViewLifecycleOwner(), this.mShowSignUpObserver);
            getMIntroVM().getSignUpLiveData().observe(getViewLifecycleOwner(), this.mSignUpObserver);
            getMIntroVM().getSignInLiveData().observe(getViewLifecycleOwner(), this.mSignInObserver);
            getMIntroVM().getNextLiveData().observe(getViewLifecycleOwner(), this.mNextObserver);
            getMIntroVM().getPageSelectedLiveData().observe(getViewLifecycleOwner(), this.mPageSelectedObserver);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showNext(boolean show) {
            final ScreenIntroBinding screenIntroBinding;
            if (!show || (screenIntroBinding = this.binding) == null) {
                return;
            }
            screenIntroBinding.btnInvest.animate().alpha(0.0f).setDuration(50L).withEndAction(new Runnable() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    IntroActivity.IntroFragment.showNext$lambda$21$lambda$20(ScreenIntroBinding.this);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showNext$lambda$21$lambda$20(final ScreenIntroBinding screenIntroBinding) {
            screenIntroBinding.btnInvest.setVisibility(4);
            screenIntroBinding.btnNext.animate().alpha(1.0f).setDuration(50L).withStartAction(new Runnable() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    IntroActivity.IntroFragment.showNext$lambda$21$lambda$20$lambda$19(ScreenIntroBinding.this);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showNext$lambda$21$lambda$20$lambda$19(ScreenIntroBinding screenIntroBinding) {
            screenIntroBinding.btnNext.setVisibility(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showSignUp(boolean show) {
            final ScreenIntroBinding screenIntroBinding;
            if (!show || (screenIntroBinding = this.binding) == null) {
                return;
            }
            screenIntroBinding.btnNext.animate().alpha(0.0f).setDuration(50L).withEndAction(new Runnable() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    IntroActivity.IntroFragment.showSignUp$lambda$24$lambda$23(ScreenIntroBinding.this);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showSignUp$lambda$24$lambda$23(final ScreenIntroBinding screenIntroBinding) {
            screenIntroBinding.btnNext.setVisibility(4);
            screenIntroBinding.btnInvest.animate().alpha(1.0f).setDuration(50L).withStartAction(new Runnable() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroFragment$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    IntroActivity.IntroFragment.showSignUp$lambda$24$lambda$23$lambda$22(ScreenIntroBinding.this);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showSignUp$lambda$24$lambda$23$lambda$22(ScreenIntroBinding screenIntroBinding) {
            screenIntroBinding.btnInvest.setVisibility(0);
        }

        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onResume() {
            ViewPager2 viewPager2;
            super.onResume();
            if (getMIntroVM().updateLocalizedContent()) {
                setupLocalizedContent();
            }
            ScreenIntroBinding screenIntroBinding = this.binding;
            if (screenIntroBinding == null || (viewPager2 = screenIntroBinding.pager) == null) {
                return;
            }
            if (viewPager2.getCurrentItem() < getMIntroVM().pages() - 1) {
                getMIntroVM().onPageSelected(viewPager2.getCurrentItem());
                return;
            }
            int currentItem = viewPager2.getCurrentItem();
            Companion companion = IntroActivity.INSTANCE;
            ScreenIntroBinding screenIntroBinding2 = this.binding;
            ViewPager2 innerPager = companion.innerPager(screenIntroBinding2 != null ? screenIntroBinding2.pager : null);
            if (innerPager != null) {
                getMIntroVM().onPageSelected(currentItem + innerPager.getCurrentItem());
            }
        }
    }

    /* compiled from: IntroActivity.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002&'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\"\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J%\u0010\u001d\u001a\u00020\u000f2\u0016\u0010\u001e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010 0\u001f\"\u0004\u0018\u00010 H\u0002¢\u0006\u0002\u0010!J\u0012\u0010\u001d\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010 H\u0002J\u001a\u0010\"\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010 2\u0006\u0010\r\u001a\u00020\u0006H\u0002J\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u0006H\u0002J\b\u0010%\u001a\u00020\u000fH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/intro/IntroActivity$IntroPageFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "mPageSelectedObserver", "Landroidx/lifecycle/Observer;", "", "mIntroVM", "Lcom/moneyfarm/sections/intro/IntroViewModel;", "getMIntroVM", "()Lcom/moneyfarm/sections/intro/IntroViewModel;", "mIntroVM$delegate", "Lkotlin/Lazy;", "position", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "view", "page0", "page1", Request.JsonKeys.FRAGMENT, "clearAnimation", "views", "", "Lcom/airbnb/lottie/LottieAnimationView;", "([Lcom/airbnb/lottie/LottieAnimationView;)V", "setAnimation", "innerOnPageSelected", MessageType.PAGE, "onResume", "Companion", "InnerPageFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class IntroPageFragment extends Fragment {
        private static final String ITEM_POSITION = "ITEM_POSITION";

        /* renamed from: mIntroVM$delegate, reason: from kotlin metadata */
        private final Lazy mIntroVM;
        private final Observer<Integer> mPageSelectedObserver = new Observer() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroPageFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IntroActivity.IntroPageFragment.this.innerOnPageSelected(((Integer) obj).intValue());
            }
        };
        private int position;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public IntroPageFragment() {
            final IntroPageFragment introPageFragment = this;
            final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroPageFragment$special$$inlined$activityViewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final FragmentActivity invoke() {
                    return Fragment.this.requireActivity();
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mIntroVM = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<IntroViewModel>() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroPageFragment$special$$inlined$activityViewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.intro.IntroViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final IntroViewModel invoke() {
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
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(IntroViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
        }

        /* compiled from: IntroActivity.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/intro/IntroActivity$IntroPageFragment$Companion;", "", "<init>", "()V", IntroPageFragment.ITEM_POSITION, "", "newInstance", "Lcom/moneyfarm/sections/intro/IntroActivity$IntroPageFragment;", "position", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final IntroPageFragment newInstance(int position) {
                IntroPageFragment introPageFragment = new IntroPageFragment();
                Bundle bundle = new Bundle();
                bundle.putInt(IntroPageFragment.ITEM_POSITION, position);
                introPageFragment.setArguments(bundle);
                return introPageFragment;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final IntroViewModel getMIntroVM() {
            return (IntroViewModel) this.mIntroVM.getValue();
        }

        @Override // androidx.fragment.app.Fragment
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            Bundle arguments = getArguments();
            this.position = arguments != null ? arguments.getInt(ITEM_POSITION) : 0;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            return this.position == 0 ? page0(inflater, container) : page1(this, inflater, container);
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            getMIntroVM().getPageSelectedLiveData().observe(getViewLifecycleOwner(), this.mPageSelectedObserver);
        }

        private final View page0(LayoutInflater inflater, ViewGroup container) {
            ScreenIntroPage0Binding inflate = ScreenIntroPage0Binding.inflate(inflater, container, false);
            DeveloperOptionsActivity.INSTANCE.setup(inflate.introLogo);
            LottieAnimationView lottieAnimationView = inflate.iconTop;
            Intrinsics.checkNotNull(lottieAnimationView);
            isNotAttached.setAnimationRawResource(lottieAnimationView, getMIntroVM().donutResourceName(this.position, IntroViewModel.DonutVariant.Top));
            DSExtensionsKt.setAnimationCustomization(lottieAnimationView, new LottieAnimationParam(new KeyPath("Donut top", "Ellipse 8", "Fill 1"), com.moneyfarm.designSystem.R.color.AccentTokenPrimaryRegular), new LottieAnimationParam(new KeyPath("Donut top", "Ellipse 8", "Stroke 1"), com.moneyfarm.designSystem.R.color.AccentTokenPrimaryRegular), new LottieAnimationParam(new KeyPath("Donut top mask", "Ellipse 1", "Stroke 1"), com.moneyfarm.designSystem.R.color.SpacePrimaryRegular));
            LottieAnimationView lottieAnimationView2 = inflate.iconBottom;
            Intrinsics.checkNotNull(lottieAnimationView2);
            isNotAttached.setAnimationRawResource(lottieAnimationView2, getMIntroVM().donutResourceName(this.position, IntroViewModel.DonutVariant.Bottom));
            DSExtensionsKt.setAnimationCustomization(lottieAnimationView2, new LottieAnimationParam(new KeyPath("Donut bottom", "Ellipse 8", "Fill 1"), com.moneyfarm.designSystem.R.color.AccentTokenSecondaryRegular), new LottieAnimationParam(new KeyPath("Donut bottom", "Ellipse 8", "Stroke 1"), com.moneyfarm.designSystem.R.color.AccentTokenSecondaryRegular), new LottieAnimationParam(new KeyPath("Donut bottom mask", "Ellipse 1", "Stroke 1"), com.moneyfarm.designSystem.R.color.SpacePrimaryRegular));
            inflate.introLogoClaim.setImageResource(getMIntroVM().claimResource());
            ButtonSimple buttonSimple = inflate.btnSignUp;
            buttonSimple.setStyle(ButtonSimple.Style.Primary.INSTANCE);
            ButtonSimple.setText$default(buttonSimple, getMIntroVM().signUpCtaLabelFirstPage(), false, 2, null);
            buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroPageFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    IntroActivity.IntroPageFragment.page0$lambda$7$lambda$4$lambda$3(IntroActivity.IntroPageFragment.this, view);
                }
            });
            ButtonSimple buttonSimple2 = inflate.btnSignIn;
            buttonSimple2.setStyle(ButtonSimple.Style.Link.INSTANCE);
            ButtonSimple.setText$default(buttonSimple2, getMIntroVM().signInCtaLabelVerbose(), false, 2, null);
            buttonSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroPageFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    IntroActivity.IntroPageFragment.page0$lambda$7$lambda$6$lambda$5(IntroActivity.IntroPageFragment.this, view);
                }
            });
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            return root;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void page0$lambda$7$lambda$4$lambda$3(IntroPageFragment introPageFragment, View view) {
            introPageFragment.getMIntroVM().onSignUp();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void page0$lambda$7$lambda$6$lambda$5(IntroPageFragment introPageFragment, View view) {
            introPageFragment.getMIntroVM().onSignIn();
        }

        private final View page1(Fragment fragment, LayoutInflater inflater, ViewGroup container) {
            ScreenIntroPage1Binding inflate = ScreenIntroPage1Binding.inflate(inflater, container, false);
            LottieAnimationView lottieAnimationView = inflate.icon;
            Intrinsics.checkNotNull(lottieAnimationView);
            final int i = 1;
            isNotAttached.setAnimationRawResource(lottieAnimationView, IntroViewModel.donutResourceName$default(getMIntroVM(), 1, null, 2, null));
            DSExtensionsKt.setAnimationCustomization(lottieAnimationView, new LottieAnimationParam(new KeyPath("Background", "Ellipse 1", "Stroke 1"), com.moneyfarm.designSystem.R.color.SpacePrimaryRegular), new LottieAnimationParam(new KeyPath("Doughnut", "Doughnut 3", "Exclude", "Exclude", "Slice 1"), com.moneyfarm.designSystem.R.color.AllocationBondMain), new LottieAnimationParam(new KeyPath("Doughnut", "Doughnut 3", "Exclude", "Exclude", "Slice 2"), com.moneyfarm.designSystem.R.color.AllocationBondChild05), new LottieAnimationParam(new KeyPath("Doughnut", "Doughnut 3", "Exclude", "Exclude", "Slice 3"), com.moneyfarm.designSystem.R.color.AllocationEquityMain), new LottieAnimationParam(new KeyPath("Doughnut", "Doughnut 3", "Exclude", "Exclude", "Slice 4"), com.moneyfarm.designSystem.R.color.AllocationEquityChild02), new LottieAnimationParam(new KeyPath("Doughnut", "Doughnut 3", "Exclude", "Exclude", "Slice 5"), com.moneyfarm.designSystem.R.color.AllocationOtherMain));
            DeveloperOptionsActivity.INSTANCE.setup(inflate.icon);
            ViewPager2 viewPager2 = inflate.innerPager;
            final FragmentManager childFragmentManager = getChildFragmentManager();
            final Lifecycle lifecycle = fragment.getLifecycle();
            viewPager2.setAdapter(new FragmentStateAdapter(childFragmentManager, lifecycle) { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroPageFragment$page1$1$2$1
                @Override // androidx.viewpager2.adapter.FragmentStateAdapter
                public Fragment createFragment(int position) {
                    return IntroActivity.IntroPageFragment.InnerPageFragment.INSTANCE.newInstance(i + position);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                /* renamed from: getItemCount */
                public int getGlobalSize() {
                    IntroViewModel mIntroVM;
                    mIntroVM = this.getMIntroVM();
                    return mIntroVM.page1InnerPages();
                }
            });
            viewPager2.setOffscreenPageLimit(getMIntroVM().page1InnerPages());
            viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroPageFragment$page1$1$2$2
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageSelected(int position) {
                    IntroViewModel mIntroVM;
                    mIntroVM = IntroActivity.IntroPageFragment.this.getMIntroVM();
                    mIntroVM.onPageSelected(i + position);
                }
            });
            RelativeLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            return root;
        }

        private final void clearAnimation(LottieAnimationView view) {
            if (view == null) {
                return;
            }
            view.cancelAnimation();
            view.setProgress(0.0f);
            view.clearAnimation();
            view.postInvalidate();
        }

        private final void setAnimation(LottieAnimationView view, int position) {
            LottieComposition value;
            if (view == null) {
                return;
            }
            String donutResourceName$default = IntroViewModel.donutResourceName$default(getMIntroVM(), position, null, 2, null);
            Context context = view.getContext();
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            LottieResult<LottieComposition> fromRawResSync = LottieCompositionFactory.fromRawResSync(context, isNotAttached.rawResId(context2, donutResourceName$default), donutResourceName$default);
            if (fromRawResSync == null || (value = fromRawResSync.getValue()) == null) {
                return;
            }
            view.setComposition(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final synchronized void innerOnPageSelected(int page) {
            LottieAnimationView lottieAnimationView;
            LottieAnimationView lottieAnimationView2;
            LottieAnimationView lottieAnimationView3;
            LottieAnimationView lottieAnimationView4;
            ViewPager2 viewPager2;
            int i = this.position;
            View view = getView();
            int currentItem = i + ((view == null || (viewPager2 = (ViewPager2) view.findViewById(R.id.innerPager)) == null) ? 0 : viewPager2.getCurrentItem());
            if (currentItem == page) {
                Boolean mIncrease = getMIntroVM().getMIncrease();
                if (mIncrease != null) {
                    boolean booleanValue = mIncrease.booleanValue();
                    View view2 = getView();
                    if (view2 != null && (lottieAnimationView4 = (LottieAnimationView) view2.findViewById(R.id.iconTop)) != null) {
                        lottieAnimationView4.playAnimation();
                    }
                    View view3 = getView();
                    if (view3 != null && (lottieAnimationView3 = (LottieAnimationView) view3.findViewById(R.id.iconBottom)) != null) {
                        lottieAnimationView3.playAnimation();
                    }
                    View view4 = getView();
                    if (view4 != null && (lottieAnimationView2 = (LottieAnimationView) view4.findViewById(R.id.icon)) != null) {
                        if (booleanValue) {
                            setAnimation(lottieAnimationView2, currentItem);
                            if (lottieAnimationView2.getSpeed() < 0.0f) {
                                lottieAnimationView2.reverseAnimationSpeed();
                            }
                        } else {
                            setAnimation(lottieAnimationView2, currentItem + 1);
                            if (lottieAnimationView2.getSpeed() > 0.0f) {
                                lottieAnimationView2.reverseAnimationSpeed();
                            }
                        }
                        lottieAnimationView2.playAnimation();
                    }
                }
            } else if (page == 0 && Intrinsics.areEqual((Object) getMIntroVM().getMIncrease(), (Object) false)) {
                View view5 = getView();
                if (view5 != null && (lottieAnimationView = (LottieAnimationView) view5.findViewById(R.id.icon)) != null) {
                    setAnimation(lottieAnimationView, 1);
                    if (lottieAnimationView.getSpeed() > 0.0f) {
                        lottieAnimationView.reverseAnimationSpeed();
                    }
                    lottieAnimationView.playAnimation();
                }
            } else {
                LottieAnimationView[] lottieAnimationViewArr = new LottieAnimationView[3];
                View view6 = getView();
                lottieAnimationViewArr[0] = view6 != null ? (LottieAnimationView) view6.findViewById(R.id.iconTop) : null;
                View view7 = getView();
                lottieAnimationViewArr[1] = view7 != null ? (LottieAnimationView) view7.findViewById(R.id.iconBottom) : null;
                View view8 = getView();
                lottieAnimationViewArr[2] = view8 != null ? (LottieAnimationView) view8.findViewById(R.id.icon) : null;
                clearAnimation(lottieAnimationViewArr);
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            ViewPager2 innerPager = IntroActivity.INSTANCE.innerPager(getView());
            if (innerPager != null) {
                getMIntroVM().onPageSelected(this.position + innerPager.getCurrentItem());
            }
        }

        /* compiled from: IntroActivity.kt */
        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/intro/IntroActivity$IntroPageFragment$InnerPageFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "mIntroVM", "Lcom/moneyfarm/sections/intro/IntroViewModel;", "getMIntroVM", "()Lcom/moneyfarm/sections/intro/IntroViewModel;", "mIntroVM$delegate", "Lkotlin/Lazy;", "position", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "page1InnerPage", "showMoreContent", "content", "", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class InnerPageFragment extends Fragment {

            /* renamed from: mIntroVM$delegate, reason: from kotlin metadata */
            private final Lazy mIntroVM;
            private int position;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            public static final int $stable = 8;

            public InnerPageFragment() {
                final InnerPageFragment innerPageFragment = this;
                final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroPageFragment$InnerPageFragment$special$$inlined$activityViewModel$default$1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final FragmentActivity invoke() {
                        return Fragment.this.requireActivity();
                    }
                };
                final Qualifier qualifier = null;
                final Function0 function02 = null;
                final Function0 function03 = null;
                this.mIntroVM = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<IntroViewModel>() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroPageFragment$InnerPageFragment$special$$inlined$activityViewModel$default$2
                    /* JADX WARN: Can't rename method to resolve collision */
                    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.intro.IntroViewModel] */
                    @Override // kotlin.jvm.functions.Function0
                    public final IntroViewModel invoke() {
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
                        return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(IntroViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                    }
                });
            }

            /* compiled from: IntroActivity.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/intro/IntroActivity$IntroPageFragment$InnerPageFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/intro/IntroActivity$IntroPageFragment$InnerPageFragment;", "position", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                public final InnerPageFragment newInstance(int position) {
                    InnerPageFragment innerPageFragment = new InnerPageFragment();
                    Bundle bundle = new Bundle();
                    bundle.putInt(IntroPageFragment.ITEM_POSITION, position);
                    innerPageFragment.setArguments(bundle);
                    return innerPageFragment;
                }
            }

            private final IntroViewModel getMIntroVM() {
                return (IntroViewModel) this.mIntroVM.getValue();
            }

            @Override // androidx.fragment.app.Fragment
            public void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                Bundle arguments = getArguments();
                this.position = arguments != null ? arguments.getInt(IntroPageFragment.ITEM_POSITION) : 0;
            }

            @Override // androidx.fragment.app.Fragment
            public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                return page1InnerPage(inflater, container);
            }

            private final View page1InnerPage(LayoutInflater inflater, ViewGroup container) {
                boolean z;
                ScreenIntroPageBinding inflate = ScreenIntroPageBinding.inflate(inflater, container, false);
                inflate.title.setText(getMIntroVM().title(this.position));
                inflate.description.setText(getMIntroVM().text(this.position));
                LinkSimple linkSimple = inflate.moreContentCta;
                if (getMIntroVM().hasMoreContent(this.position)) {
                    linkSimple.setText(getMIntroVM().moreContentCta());
                    linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.intro.IntroActivity$IntroPageFragment$InnerPageFragment$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            IntroActivity.IntroPageFragment.InnerPageFragment.page1InnerPage$lambda$3$lambda$1$lambda$0(IntroActivity.IntroPageFragment.InnerPageFragment.this, view);
                        }
                    });
                    linkSimple.setVisibility(0);
                } else {
                    linkSimple.setVisibility(8);
                }
                TrustPilotView trustPilotView = inflate.trustPilot;
                Intrinsics.checkNotNull(trustPilotView);
                TrustPilotView trustPilotView2 = trustPilotView;
                if (getMIntroVM().trustPilotVisible(this.position)) {
                    trustPilotView.setup(getMIntroVM().getPlatformEntity());
                    z = true;
                } else {
                    z = false;
                }
                trustPilotView2.setVisibility(z ? 0 : 8);
                LinearLayout root = inflate.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                return root;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void page1InnerPage$lambda$3$lambda$1$lambda$0(InnerPageFragment innerPageFragment, View view) {
                innerPageFragment.showMoreContent(innerPageFragment.getMIntroVM().moreContent(innerPageFragment.position));
            }

            private final void showMoreContent(String content) {
                BottomSheetDialog showEmpty = new BottomSheetDialog().showEmpty(this);
                Context requireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                BottomSheetContent bottomSheetContent = new BottomSheetContent(requireContext);
                bottomSheetContent.setHeader(null);
                bottomSheetContent.setText(content);
                BottomSheetDialog.setCustomView$default(showEmpty, bottomSheetContent, null, 2, null);
            }
        }

        private final void clearAnimation(LottieAnimationView... views) {
            for (LottieAnimationView lottieAnimationView : views) {
                clearAnimation(lottieAnimationView);
            }
        }
    }
}
