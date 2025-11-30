package com.moneyfarm;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.multidex.MultiDex;
import androidx.preference.PreferenceManager;
import coil3.ComponentRegistry;
import coil3.ImageLoader;
import coil3.SingletonImageLoader;
import coil3.svg.SvgDecoder;
import com.bandyer.android_sdk.client.BandyerSDKInstance;
import com.mikepenz.iconics.Iconics;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.FacilitiesManager;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager;
import com.moneyfarm.core.utils.FirebaseRemoteConfigUtil;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.ds.HugeIconsTypeface;
import com.moneyfarm.ds.PrivateModeDelegate;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.router.AppRoute;
import com.onfido.android.sdk.capture.Onfido;
import defpackage.getReadableAddress;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.StateFlow;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;

/* compiled from: MfApplication.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 N2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001NB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020/H\u0002J\u0006\u00101\u001a\u00020\rJ\u0006\u00102\u001a\u00020/J\u0006\u00103\u001a\u00020\rJ\u000e\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\rJ\u0012\u00106\u001a\u00020/2\b\u00107\u001a\u0004\u0018\u000108H\u0014J\u0010\u00109\u001a\u00020/2\u0006\u0010:\u001a\u00020;H\u0016J\u0018\u0010<\u001a\u00020/2\u0006\u0010:\u001a\u00020;2\u0006\u0010=\u001a\u00020>H\u0016J\u0010\u0010?\u001a\u00020/2\u0006\u0010:\u001a\u00020;H\u0016J\u001a\u0010@\u001a\u00020/2\u0006\u0010:\u001a\u00020;2\b\u0010A\u001a\u0004\u0018\u00010>H\u0016J\u0010\u0010B\u001a\u00020/2\u0006\u0010:\u001a\u00020;H\u0016J\u0010\u0010C\u001a\u00020/2\u0006\u0010:\u001a\u00020;H\u0016J\u0010\u0010D\u001a\u00020/2\u0006\u0010:\u001a\u00020;H\u0016J\u0018\u0010E\u001a\u00020/2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0016J\u0014\u0010J\u001a\u00020K2\n\u0010L\u001a\u000608j\u0002`MH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0018\"\u0004\b!\u0010\u001aR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR\u001a\u0010%\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001c\"\u0004\b'\u0010\u001eR!\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0)8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+¨\u0006O"}, d2 = {"Lcom/moneyfarm/MfApplication;", "Landroid/app/Application;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroidx/lifecycle/LifecycleEventObserver;", "Lcoil3/SingletonImageLoader$Factory;", "Lcom/moneyfarm/ds/PrivateModeDelegate;", "<init>", "()V", "appReloadTimestamp", "", "copiesLastUpdateTimestamp", "appBGTimestamp", "isFirstActivity", "", "hasPendingDiff", "pendingUri", "Landroid/net/Uri;", "getPendingUri", "()Landroid/net/Uri;", "setPendingUri", "(Landroid/net/Uri;)V", "pendingRoute", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "getPendingRoute", "()Lcom/moneyfarm/router/AppRoute$RouteTo;", "setPendingRoute", "(Lcom/moneyfarm/router/AppRoute$RouteTo;)V", "isFirstDashboardLaunch", "()Z", "setFirstDashboardLaunch", "(Z)V", "landingRoute", "getLandingRoute", "setLandingRoute", "preSignupRoute", "getPreSignupRoute", "setPreSignupRoute", "showCustomWizardAlert", "getShowCustomWizardAlert", "setShowCustomWizardAlert", "privateModeEnabledFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getPrivateModeEnabledFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "privateModeEnabledFlow$delegate", "Lkotlin/Lazy;", "onCreate", "", "trackUpdate", "updateCopies", "copiesUpdated", "reloadAppTimeExpired", "reloadApp", "hasDiff", "attachBaseContext", "base", "Landroid/content/Context;", "onActivityStarted", "activity", "Landroid/app/Activity;", "onActivitySaveInstanceState", "outState", "Landroid/os/Bundle;", "onActivityStopped", "onActivityCreated", "savedInstanceState", "onActivityPaused", "onActivityDestroyed", "onActivityResumed", "onStateChanged", "source", "Landroidx/lifecycle/LifecycleOwner;", "event", "Landroidx/lifecycle/Lifecycle$Event;", "newImageLoader", "Lcoil3/ImageLoader;", "context", "Lcoil3/PlatformContext;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes7.dex */
public class MfApplication extends Application implements Application.ActivityLifecycleCallbacks, LifecycleEventObserver, SingletonImageLoader.Factory, PrivateModeDelegate {
    private static final long COPIES_FETCH_RATIO = 300000;
    private static final long COPIES_RELOAD_RATIO = 3600000;
    private long copiesLastUpdateTimestamp;
    private boolean hasPendingDiff;
    private AppRoute.RouteTo landingRoute;
    private AppRoute.RouteTo pendingRoute;
    private Uri pendingUri;
    private AppRoute.RouteTo preSignupRoute;
    public static final int $stable = 8;
    private long appReloadTimestamp = Long.MAX_VALUE;
    private long appBGTimestamp = Long.MAX_VALUE;
    private boolean isFirstActivity = true;
    private boolean isFirstDashboardLaunch = true;
    private boolean showCustomWizardAlert = true;

    /* renamed from: privateModeEnabledFlow$delegate, reason: from kotlin metadata */
    private final Lazy privateModeEnabledFlow = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.MfApplication$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            StateFlow privateModeEnabledFlow_delegate$lambda$0;
            privateModeEnabledFlow_delegate$lambda$0 = MfApplication.privateModeEnabledFlow_delegate$lambda$0(MfApplication.this);
            return privateModeEnabledFlow_delegate$lambda$0;
        }
    });

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final Uri getPendingUri() {
        return this.pendingUri;
    }

    public final void setPendingUri(Uri uri) {
        this.pendingUri = uri;
    }

    public final AppRoute.RouteTo getPendingRoute() {
        return this.pendingRoute;
    }

    public final void setPendingRoute(AppRoute.RouteTo routeTo) {
        this.pendingRoute = routeTo;
    }

    /* renamed from: isFirstDashboardLaunch, reason: from getter */
    public final boolean getIsFirstDashboardLaunch() {
        return this.isFirstDashboardLaunch;
    }

    public final void setFirstDashboardLaunch(boolean z) {
        this.isFirstDashboardLaunch = z;
    }

    public final AppRoute.RouteTo getLandingRoute() {
        return this.landingRoute;
    }

    public final void setLandingRoute(AppRoute.RouteTo routeTo) {
        this.landingRoute = routeTo;
    }

    public final AppRoute.RouteTo getPreSignupRoute() {
        return this.preSignupRoute;
    }

    public final void setPreSignupRoute(AppRoute.RouteTo routeTo) {
        this.preSignupRoute = routeTo;
    }

    public final boolean getShowCustomWizardAlert() {
        return this.showCustomWizardAlert;
    }

    public final void setShowCustomWizardAlert(boolean z) {
        this.showCustomWizardAlert = z;
    }

    @Override // com.moneyfarm.ds.PrivateModeDelegate
    public StateFlow<Boolean> getPrivateModeEnabledFlow() {
        return (StateFlow) this.privateModeEnabledFlow.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StateFlow privateModeEnabledFlow_delegate$lambda$0(MfApplication mfApplication) {
        return ((PreferencesManager) AndroidKoinScopeExtKt.getKoinScope(mfApplication).get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null)).getPrivateModeFlow();
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        if (Onfido.INSTANCE.isOnfidoProcess(this)) {
            return;
        }
        this.appReloadTimestamp = System.currentTimeMillis();
        MfS.INSTANCE.init(this);
        MfKoinKt.initKoin(this);
        I18n.INSTANCE.init(getReadableAddress.getLocale(Datamanager.INSTANCE.getPlatform()));
        MfApplication mfApplication = this;
        FacilitiesManager.INSTANCE.init(this, (SalesForceMessagingManager) AndroidKoinScopeExtKt.getKoinScope(mfApplication).get(Reflection.getOrCreateKotlinClass(SalesForceMessagingManager.class), null, null), (Datamanager) AndroidKoinScopeExtKt.getKoinScope(mfApplication).get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (PreferencesManager) AndroidKoinScopeExtKt.getKoinScope(mfApplication).get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null), (BandyerSDKInstance) AndroidKoinScopeExtKt.getKoinScope(mfApplication).get(Reflection.getOrCreateKotlinClass(BandyerSDKInstance.class), null, null), (FirebaseRemoteConfigUtil) AndroidKoinScopeExtKt.getKoinScope(mfApplication).get(Reflection.getOrCreateKotlinClass(FirebaseRemoteConfigUtil.class), null, null));
        Iconics.registerFont(HugeIconsTypeface.INSTANCE);
        ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(this);
        registerActivityLifecycleCallbacks(this);
        trackUpdate();
    }

    private final void trackUpdate() {
        MfApplication mfApplication = this;
        int i = PreferenceManager.getDefaultSharedPreferences(mfApplication).getInt(IConstantsKt.SH_PREF_LAST_VERSION, -1);
        if (i != 554) {
            if (i == -1) {
                Trackers.INSTANCE.trackEvent(new TrackableEvent.Install(BuildConfig.VERSION_CODE));
            } else if (i < 554) {
                Trackers.INSTANCE.trackEvent(new TrackableEvent.Update(i, BuildConfig.VERSION_CODE));
            }
            PreferenceManager.getDefaultSharedPreferences(mfApplication).edit().putInt(IConstantsKt.SH_PREF_LAST_VERSION, BuildConfig.VERSION_CODE).apply();
        }
    }

    public final boolean updateCopies() {
        return System.currentTimeMillis() - this.copiesLastUpdateTimestamp >= 300000;
    }

    public final void copiesUpdated() {
        this.copiesLastUpdateTimestamp = System.currentTimeMillis();
    }

    public final boolean reloadAppTimeExpired() {
        return System.currentTimeMillis() - this.appReloadTimestamp >= 3600000;
    }

    public final boolean reloadApp(boolean hasDiff) {
        boolean reloadAppTimeExpired = reloadAppTimeExpired();
        boolean z = this.hasPendingDiff || hasDiff;
        this.hasPendingDiff = z;
        if (!reloadAppTimeExpired || !z) {
            return false;
        }
        this.appReloadTimestamp = System.currentTimeMillis();
        this.hasPendingDiff = false;
        return true;
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        MultiDex.install(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof MfActivity) {
            return;
        }
        boolean z = activity instanceof MfAbsPinActivity;
        if (z) {
            MfAbsPinActivity mfAbsPinActivity = (MfAbsPinActivity) activity;
            if (mfAbsPinActivity.skipPasscode()) {
                mfAbsPinActivity.undoSkipPasscodeOnResume();
                this.appBGTimestamp = Long.MAX_VALUE;
                return;
            }
        }
        if (this.appBGTimestamp != Long.MAX_VALUE) {
            Trackers.INSTANCE.trackEvent(new TrackableEvent.ResumeFromBackground());
            if (z) {
                ((MfAbsPinActivity) activity).onActivityReturnsInForeground(this.appBGTimestamp);
            } else if (activity instanceof MfAbsUnsignedActivity) {
                ((MfAbsUnsignedActivity) activity).handlePendingUri();
            }
            this.appBGTimestamp = Long.MAX_VALUE;
            return;
        }
        if (this.isFirstActivity && (activity instanceof MfAbsActivity)) {
            this.isFirstActivity = false;
            ((MfAbsActivity) activity).loadConfig$app_playStoreRelease();
        } else if (activity instanceof MfAbsActivity) {
            ((MfAbsActivity) activity).handlePendingUri();
            this.appBGTimestamp = Long.MAX_VALUE;
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_STOP) {
            this.appBGTimestamp = System.currentTimeMillis();
        }
    }

    @Override // coil3.SingletonImageLoader.Factory
    public ImageLoader newImageLoader(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ImageLoader.Builder builder = new ImageLoader.Builder(this);
        ComponentRegistry.Builder builder2 = new ComponentRegistry.Builder();
        builder2.add(new SvgDecoder.Factory(false, false, false, 7, null));
        return builder.components(builder2.build()).build();
    }
}
