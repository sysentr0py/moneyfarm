package com.moneyfarm.sections.splash;

import android.animation.Animator;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.model.KeyPath;
import com.moneyfarm.MfAbsActivity;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsUnsignedActivity;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.databinding.ScreenSplashBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.utils.WindowInsetsCompatExt;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.i18n.Platform;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.security.PassCodeActivity;
import com.moneyfarm.sections.login.LoginActivity;
import com.moneyfarm.sections.splash.AnimatedSplashActivity;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: AnimatedSplashActivity.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\r\u0010\u000e\u001a\u00020\u000bH\u0010¢\u0006\u0002\b\u000fJ\b\u0010\u0010\u001a\u00020\u000bH\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/splash/AnimatedSplashActivity;", "Lcom/moneyfarm/MfAbsUnsignedActivity;", "<init>", "()V", "edgeToEdgeContent", "", "getEdgeToEdgeContent", "()Z", "ensureNavBarContrast", "getEnsureNavBarContrast", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "create", "create$app_playStoreRelease", "onUpdateCopies", "onResume", "Companion", "SplashFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class AnimatedSplashActivity extends MfAbsUnsignedActivity {
    private static final String ACTIVITY_RESULT_CODE = "activityResultCode";
    private final boolean edgeToEdgeContent = true;
    private final boolean ensureNavBarContrast;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // com.moneyfarm.MfAbsUnsignedActivity
    public void onUpdateCopies() {
    }

    /* compiled from: AnimatedSplashActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/splash/AnimatedSplashActivity$Companion;", "", "<init>", "()V", "ACTIVITY_RESULT_CODE", "", "launch", "", "context", "Landroid/content/Context;", "noAnim", "", AnimatedSplashActivity.ACTIVITY_RESULT_CODE, "", "(Landroid/content/Context;ZLjava/lang/Integer;)V", "customizeSplash", "view", "Lcom/airbnb/lottie/LottieAnimationView;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void launch$default(Companion companion, Context context, boolean z, Integer num, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                num = null;
            }
            companion.launch(context, z, num);
        }

        public final void launch(Context context, boolean noAnim, Integer activityResultCode) {
            Intent addFlags = new Intent(context, (Class<?>) AnimatedSplashActivity.class).putExtra(AnimatedSplashActivity.ACTIVITY_RESULT_CODE, activityResultCode).addFlags(SQLiteDatabase.CREATE_IF_NECESSARY).addFlags(32768);
            Intrinsics.checkNotNullExpressionValue(addFlags, "addFlags(...)");
            if (context != null) {
                context.startActivity(addFlags);
            }
            if (noAnim && (context instanceof Activity)) {
                isNotAttached.overrideTransitionCompat$default((Activity) context, 0, 0, false, 4, null);
            }
        }

        public final void customizeSplash(LottieAnimationView view) {
            Intrinsics.checkNotNullParameter(view, "view");
            DSExtensionsKt.setAnimationCustomization(view, new LottieAnimationParam(new KeyPath("**", "Fill 1"), R.color.AccentBasePrimaryRegular));
        }
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getEdgeToEdgeContent() {
        return this.edgeToEdgeContent;
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getEnsureNavBarContrast() {
        return this.ensureNavBarContrast;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Trackers.INSTANCE.trackEvent(new TrackableEvent.OpenFromService(null, null, 3, null));
        create$app_playStoreRelease();
    }

    @Override // com.moneyfarm.MfAbsUnsignedActivity
    public void create$app_playStoreRelease() {
        Object obj;
        Object serializable;
        View wait = getWait();
        if (wait != null) {
            wait.setBackgroundColor(0);
        }
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i = com.moneyfarm.R.id.mainContent;
        SplashFragment.Companion companion = SplashFragment.INSTANCE;
        Bundle extras = getIntent().getExtras();
        Integer num = null;
        if (extras != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                serializable = extras.getSerializable(ACTIVITY_RESULT_CODE, Integer.class);
                obj = serializable;
            } else {
                Object serializable2 = extras.getSerializable(ACTIVITY_RESULT_CODE);
                obj = (Serializable) ((Integer) (serializable2 instanceof Integer ? serializable2 : null));
            }
            num = (Integer) obj;
        }
        beginTransaction.replace(i, companion.newInstance(num)).commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (isLoading()) {
            return;
        }
        onUpdateCopies();
    }

    /* compiled from: AnimatedSplashActivity.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u001bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/splash/AnimatedSplashActivity$SplashFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/ScreenSplashBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenSplashBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenSplashBinding;)V", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "Lkotlin/Lazy;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class SplashFragment extends MfAbsFragment {
        public ScreenSplashBinding binding;

        /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
        private final Lazy mAppRouter;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: AnimatedSplashActivity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Platform.values().length];
                try {
                    iArr[Platform.IT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Platform.UK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SplashFragment() {
            final SplashFragment splashFragment = this;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            final Qualifier qualifier = null;
            final Object[] objArr = 0 == true ? 1 : 0;
            this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.splash.AnimatedSplashActivity$SplashFragment$special$$inlined$inject$default$1
                /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
                @Override // kotlin.jvm.functions.Function0
                public final AppRouter invoke() {
                    ComponentCallbacks componentCallbacks = splashFragment;
                    return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier, objArr);
                }
            });
        }

        /* compiled from: AnimatedSplashActivity.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/splash/AnimatedSplashActivity$SplashFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/splash/AnimatedSplashActivity$SplashFragment;", AnimatedSplashActivity.ACTIVITY_RESULT_CODE, "", "(Ljava/lang/Integer;)Lcom/moneyfarm/sections/splash/AnimatedSplashActivity$SplashFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public static /* synthetic */ SplashFragment newInstance$default(Companion companion, Integer num, int i, Object obj) {
                if ((i & 1) != 0) {
                    num = null;
                }
                return companion.newInstance(num);
            }

            public final SplashFragment newInstance(Integer activityResultCode) {
                SplashFragment splashFragment = new SplashFragment();
                Bundle bundle = new Bundle();
                if (activityResultCode != null) {
                    bundle.putInt(AnimatedSplashActivity.ACTIVITY_RESULT_CODE, activityResultCode.intValue());
                }
                splashFragment.setArguments(bundle);
                return splashFragment;
            }
        }

        public final ScreenSplashBinding getBinding() {
            ScreenSplashBinding screenSplashBinding = this.binding;
            if (screenSplashBinding != null) {
                return screenSplashBinding;
            }
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            return null;
        }

        public final void setBinding(ScreenSplashBinding screenSplashBinding) {
            Intrinsics.checkNotNullParameter(screenSplashBinding, "<set-?>");
            this.binding = screenSplashBinding;
        }

        private final AppRouter getMAppRouter() {
            return (AppRouter) this.mAppRouter.getValue();
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenSplashBinding inflate = ScreenSplashBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            setBinding(inflate);
            FrameLayout root = getBinding().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            return onInflateView(root);
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            ViewCompat.setOnApplyWindowInsetsListener(getBinding().splashLogo, new OnApplyWindowInsetsListener() { // from class: com.moneyfarm.sections.splash.AnimatedSplashActivity$SplashFragment$$ExternalSyntheticLambda2
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                    WindowInsetsCompat onViewCreated$lambda$0;
                    onViewCreated$lambda$0 = AnimatedSplashActivity.SplashFragment.onViewCreated$lambda$0(view2, windowInsetsCompat);
                    return onViewCreated$lambda$0;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WindowInsetsCompat onViewCreated$lambda$0(View v, WindowInsetsCompat windowInsets) {
            Intrinsics.checkNotNullParameter(v, "v");
            Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
            Insets insets = windowInsets.getInsets(WindowInsetsCompatExt.INSTANCE.safeDrawingInsetsType());
            Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
            v.setPadding(insets.left, insets.top, insets.right, insets.bottom);
            return WindowInsetsCompat.CONSUMED;
        }

        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onResume() {
            int i;
            super.onResume();
            final View view = getView();
            if (view == null) {
                return;
            }
            FragmentActivity activity = getActivity();
            MfAbsActivity mfAbsActivity = activity instanceof MfAbsActivity ? (MfAbsActivity) activity : null;
            if (mfAbsActivity == null) {
                return;
            }
            Trackers.INSTANCE.trackEvent(new TrackableEvent.OpenFromService(null, null, 3, null));
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final MfAbsActivity mfAbsActivity2 = mfAbsActivity;
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            LottieAnimationView lottieAnimationView = getBinding().splashLogo;
            int i2 = WhenMappings.$EnumSwitchMapping$0[I18n.INSTANCE.getPlatformData().getPlatform().ordinal()];
            if (i2 == 1) {
                i = com.moneyfarm.R.raw.mf_animated_logo_it;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i = com.moneyfarm.R.raw.mf_animated_logo_uk;
            }
            lottieAnimationView.setAnimation(i);
            Companion companion = AnimatedSplashActivity.INSTANCE;
            Intrinsics.checkNotNull(lottieAnimationView);
            companion.customizeSplash(lottieAnimationView);
            lottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: com.moneyfarm.sections.splash.AnimatedSplashActivity$SplashFragment$onResume$1$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    boolean onResume$tryContinue;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Ref.BooleanRef.this.element = true;
                    onResume$tryContinue = AnimatedSplashActivity.SplashFragment.onResume$tryContinue(Ref.BooleanRef.this, booleanRef2, view, mfAbsActivity2, this);
                    if (onResume$tryContinue) {
                        return;
                    }
                    this.setLoading(true);
                }
            });
            mfAbsActivity2.updateCopies(new Function1() { // from class: com.moneyfarm.sections.splash.AnimatedSplashActivity$SplashFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onResume$lambda$4;
                    onResume$lambda$4 = AnimatedSplashActivity.SplashFragment.onResume$lambda$4(Ref.BooleanRef.this, booleanRef, view, mfAbsActivity2, this, ((Boolean) obj).booleanValue());
                    return onResume$lambda$4;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final synchronized boolean onResume$tryContinue(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, final View view, final MfAbsActivity mfAbsActivity, final SplashFragment splashFragment) {
            synchronized (SplashFragment.class) {
                if (booleanRef.element && booleanRef2.element) {
                    view.post(new Runnable() { // from class: com.moneyfarm.sections.splash.AnimatedSplashActivity$SplashFragment$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            AnimatedSplashActivity.SplashFragment.onResume$tryContinue$lambda$2(MfAbsActivity.this, splashFragment, view);
                        }
                    });
                    return true;
                }
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onResume$tryContinue$lambda$2(final MfAbsActivity mfAbsActivity, SplashFragment splashFragment, View view) {
            PassCodeActivity.Mode mode;
            if (isNotAttached.isNotAttached(mfAbsActivity)) {
                return;
            }
            int i = 1;
            if (Datamanager.INSTANCE.usePin()) {
                PassCodeActivity.Companion companion = PassCodeActivity.INSTANCE;
                MfAbsActivity mfAbsActivity2 = mfAbsActivity;
                Bundle arguments = splashFragment.getArguments();
                if (arguments != null && arguments.containsKey(AnimatedSplashActivity.ACTIVITY_RESULT_CODE)) {
                    mode = PassCodeActivity.Mode.AppLockForcePin;
                } else {
                    mode = PassCodeActivity.Mode.AppLock;
                }
                PassCodeActivity.Companion.launch$default(companion, mfAbsActivity2, mode, false, 4, null);
            } else {
                String loggedInEmail = Datamanager.INSTANCE.getLoggedInEmail();
                if (loggedInEmail != null && loggedInEmail.length() > 0) {
                    LoginActivity.INSTANCE.launch(mfAbsActivity, Datamanager.INSTANCE.getLoggedInEmail());
                } else if (Datamanager.INSTANCE.getReferralCode() != null) {
                    AppRouter.navigateTo$default(splashFragment.getMAppRouter(), mfAbsActivity, new AppRoute.RouteToSignUp(true, null, null, false, 14, null), false, 4, null);
                } else {
                    AppRouter.navigateTo$default(splashFragment.getMAppRouter(), mfAbsActivity, new AppRoute.RouteToIntro(false, i, null), false, 4, null);
                }
            }
            view.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.splash.AnimatedSplashActivity$SplashFragment$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MfAbsActivity.this.finish();
                }
            }, 500L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onResume$lambda$4(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, View view, MfAbsActivity mfAbsActivity, SplashFragment splashFragment, boolean z) {
            booleanRef.element = true;
            onResume$tryContinue(booleanRef2, booleanRef, view, mfAbsActivity, splashFragment);
            return Unit.INSTANCE;
        }
    }
}
