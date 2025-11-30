package com.moneyfarm.sections.splash;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultLauncher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsUnsignedActivity;
import com.moneyfarm.MfApplication;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenSplashBinding;
import com.moneyfarm.ds.utils.WindowInsetsCompatExt;
import com.moneyfarm.sections.dashboard.DashboardActivity;
import com.moneyfarm.sections.splash.AnimatedSplashActivity;
import com.moneyfarm.sections.splash.SplashUpdateActivity;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SplashUpdateActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0002\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\r\u0010\b\u001a\u00020\u0005H\u0010¢\u0006\u0002\b\tJ\b\u0010\n\u001a\u00020\u0005H\u0016¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/splash/SplashUpdateActivity;", "Lcom/moneyfarm/MfAbsUnsignedActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "create", "create$app_playStoreRelease", "onUpdateCopies", "Companion", "SplashUpdateFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SplashUpdateActivity extends MfAbsUnsignedActivity {
    private static final String PARAM_REQUEST_CODE = "PARAM_REQUEST_CODE";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: SplashUpdateActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u001c\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/splash/SplashUpdateActivity$Companion;", "", "<init>", "()V", SplashUpdateActivity.PARAM_REQUEST_CODE, "", "launch", "", "context", "Landroid/content/Context;", "launchForResult", "activity", "Landroid/app/Activity;", "resultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) SplashUpdateActivity.class).putExtra(SplashUpdateActivity.PARAM_REQUEST_CODE, 0));
            }
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                isNotAttached.overrideTransitionCompat$default(activity, 0, 0, false, 4, null);
            }
        }

        public final void launchForResult(Activity activity, ActivityResultLauncher<Intent> resultLauncher) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(resultLauncher, "resultLauncher");
            Intent putExtra = new Intent(activity, (Class<?>) SplashUpdateActivity.class).putExtra(SplashUpdateActivity.PARAM_REQUEST_CODE, 1);
            Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
            resultLauncher.launch(putExtra);
            isNotAttached.overrideTransitionCompat$default(activity, 0, 0, false, 4, null);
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
        View wait = getWait();
        if (wait != null) {
            wait.setBackgroundColor(0);
        }
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, SplashUpdateFragment.INSTANCE.newInstance()).commitAllowingStateLoss();
    }

    @Override // com.moneyfarm.MfAbsUnsignedActivity
    public void onUpdateCopies() {
        final Handler handler = new Handler(Looper.getMainLooper());
        setLoading(true);
        updateCopies(new Function1() { // from class: com.moneyfarm.sections.splash.SplashUpdateActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onUpdateCopies$lambda$1;
                onUpdateCopies$lambda$1 = SplashUpdateActivity.onUpdateCopies$lambda$1(SplashUpdateActivity.this, handler, ((Boolean) obj).booleanValue());
                return onUpdateCopies$lambda$1;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onUpdateCopies$lambda$1(final SplashUpdateActivity splashUpdateActivity, Handler handler, boolean z) {
        Context applicationContext = splashUpdateActivity.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.moneyfarm.MfApplication");
        if (((MfApplication) applicationContext).reloadApp(z)) {
            if (splashUpdateActivity.getIntent().getIntExtra(PARAM_REQUEST_CODE, 0) == 0) {
                DashboardActivity.INSTANCE.launch(splashUpdateActivity);
            } else {
                splashUpdateActivity.setResult(-1);
            }
        }
        handler.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.splash.SplashUpdateActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SplashUpdateActivity.this.finish();
            }
        }, 500L);
        return Unit.INSTANCE;
    }

    /* compiled from: SplashUpdateActivity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J$\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/splash/SplashUpdateActivity$SplashUpdateFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/ScreenSplashBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenSplashBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenSplashBinding;)V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class SplashUpdateFragment extends MfAbsFragment {
        public ScreenSplashBinding binding;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: SplashUpdateActivity.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/splash/SplashUpdateActivity$SplashUpdateFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/splash/SplashUpdateActivity$SplashUpdateFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final SplashUpdateFragment newInstance() {
                Bundle bundle = new Bundle();
                SplashUpdateFragment splashUpdateFragment = new SplashUpdateFragment();
                splashUpdateFragment.setArguments(bundle);
                return splashUpdateFragment;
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
            AnimatedSplashActivity.Companion companion = AnimatedSplashActivity.INSTANCE;
            LottieAnimationView splashLogo = getBinding().splashLogo;
            Intrinsics.checkNotNullExpressionValue(splashLogo, "splashLogo");
            companion.customizeSplash(splashLogo);
            FrameLayout root = getBinding().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            return onInflateView(root);
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            ViewCompat.setOnApplyWindowInsetsListener(getBinding().splashLogo, new OnApplyWindowInsetsListener() { // from class: com.moneyfarm.sections.splash.SplashUpdateActivity$SplashUpdateFragment$$ExternalSyntheticLambda0
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                    WindowInsetsCompat onViewCreated$lambda$0;
                    onViewCreated$lambda$0 = SplashUpdateActivity.SplashUpdateFragment.onViewCreated$lambda$0(view2, windowInsetsCompat);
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
    }
}
