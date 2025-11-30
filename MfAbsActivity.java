package com.moneyfarm;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.activity.SystemBarStyle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.multidex.MultiDex;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.moneyfarm.MfAbsActivity;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.data.legacy.Config;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.utils.ContextUIExtKt;
import com.moneyfarm.ds.utils.WindowInsetsCompatExt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.sections.lockingupdate.LockingUpdateActivity;
import com.moneyfarm.sections.splash.SplashUpdateActivity;
import defpackage.isNotAttached;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: MfAbsActivity.kt */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 Q2\u00020\u0001:\u0001QB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0014J\u0010\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020.H\u0014J\b\u0010/\u001a\u000200H\u0004J\u000e\u00101\u001a\u00020)2\u0006\u00102\u001a\u00020\u0005J\u0006\u00103\u001a\u00020\u0005J\r\u00104\u001a\u00020)H\u0000¢\u0006\u0002\b5J-\u00106\u001a\u00020)2%\b\u0002\u00107\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(;\u0012\u0004\u0012\u00020)\u0018\u000108J\b\u0010<\u001a\u00020)H\u0002J\b\u0010=\u001a\u00020)H\u0014J\u0010\u0010>\u001a\u00020)2\u0006\u0010?\u001a\u00020@H\u0014J\u0012\u0010A\u001a\u00020\u00052\b\u0010?\u001a\u0004\u0018\u00010@H\u0002J\b\u0010B\u001a\u00020)H\u0016J4\u0010C\u001a\u00020)2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020F0E2\u0016\u0010G\u001a\u0012\u0012\u0004\u0012\u00020F\u0012\u0006\u0012\u0004\u0018\u00010F\u0018\u00010HH\u0002J&\u0010I\u001a\u00020)2\u0006\u0010J\u001a\u00020.2\u0006\u0010K\u001a\u00020L2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020)0NH\u0002J$\u0010O\u001a\u00020)2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020F0H2\u0006\u0010D\u001a\u00020PH\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u001d\u0010\f\u001a\u0004\u0018\u00010\r8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00138DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001e\u001a\u00020\u001f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0011\u001a\u0004\b \u0010!R\u001b\u0010#\u001a\u00020$8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0011\u001a\u0004\b%\u0010&¨\u0006R"}, d2 = {"Lcom/moneyfarm/MfAbsActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "restoreSavedInstanceState", "", "getRestoreSavedInstanceState", "()Z", "edgeToEdgeContent", "getEdgeToEdgeContent", "ensureNavBarContrast", "getEnsureNavBarContrast", "wait", "Landroid/view/View;", "getWait", "()Landroid/view/View;", "wait$delegate", "Lkotlin/Lazy;", "progress", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "getProgress", "()Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "progress$delegate", "isActivityLoading", "Lkotlinx/coroutines/flow/MutableStateFlow;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "getPreferencesManager", "()Lcom/moneyfarm/core/utils/PreferencesManager;", "preferencesManager$delegate", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "datamanager$delegate", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "appRouter$delegate", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "attachBaseContext", "newBase", "Landroid/content/Context;", "getActivity", "Landroid/app/Activity;", "setLoading", "loading", "isLoading", "loadConfig", "loadConfig$app_playStoreRelease", "updateCopies", "onFinish", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "hasDiff", "loadCopies", "onResume", "onNewIntent", "intent", "Landroid/content/Intent;", "handleIntentData", "handlePendingUri", "put", "dest", "", "", "source", "", "getCopies", "context", "platform", "Lcom/moneyfarm/data/enum/Platform;", "onResponse", "Lkotlin/Function0;", "persist", "Ljava/io/File;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes7.dex */
public abstract class MfAbsActivity extends AppCompatActivity {

    /* renamed from: appRouter$delegate, reason: from kotlin metadata */
    private final Lazy appRouter;

    /* renamed from: datamanager$delegate, reason: from kotlin metadata */
    private final Lazy datamanager;
    private final boolean edgeToEdgeContent;

    /* renamed from: preferencesManager$delegate, reason: from kotlin metadata */
    private final Lazy preferencesManager;
    private final boolean restoreSavedInstanceState;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* renamed from: wait$delegate, reason: from kotlin metadata */
    private final Lazy wait = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.MfAbsActivity$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View wait_delegate$lambda$0;
            wait_delegate$lambda$0 = MfAbsActivity.wait_delegate$lambda$0(MfAbsActivity.this);
            return wait_delegate$lambda$0;
        }
    });

    /* renamed from: progress$delegate, reason: from kotlin metadata */
    private final Lazy progress = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.MfAbsActivity$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SwipeRefreshLayout progress_delegate$lambda$3;
            progress_delegate$lambda$3 = MfAbsActivity.progress_delegate$lambda$3(MfAbsActivity.this);
            return progress_delegate$lambda$3;
        }
    });
    private final MutableStateFlow<Boolean> isActivityLoading = StateFlowKt.MutableStateFlow(false);

    /* compiled from: MfAbsActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes7.dex */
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void progress_delegate$lambda$3$lambda$2$lambda$1() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MfAbsActivity() {
        final MfAbsActivity mfAbsActivity = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = null == true ? 1 : 0;
        this.preferencesManager = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<PreferencesManager>() { // from class: com.moneyfarm.MfAbsActivity$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.utils.PreferencesManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final PreferencesManager invoke() {
                ComponentCallbacks componentCallbacks = mfAbsActivity;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), qualifier, objArr);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr2 = null == true ? 1 : 0;
        final Object[] objArr3 = null == true ? 1 : 0;
        this.datamanager = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<Datamanager>() { // from class: com.moneyfarm.MfAbsActivity$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.Datamanager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final Datamanager invoke() {
                ComponentCallbacks componentCallbacks = mfAbsActivity;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(Datamanager.class), objArr2, objArr3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode3 = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr4 = null == true ? 1 : 0;
        final Object[] objArr5 = null == true ? 1 : 0;
        this.appRouter = LazyKt.lazy(lazyThreadSafetyMode3, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.MfAbsActivity$special$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = mfAbsActivity;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), objArr4, objArr5);
            }
        });
    }

    protected boolean getRestoreSavedInstanceState() {
        return this.restoreSavedInstanceState;
    }

    protected boolean getEdgeToEdgeContent() {
        return this.edgeToEdgeContent;
    }

    protected boolean getEnsureNavBarContrast() {
        return getEdgeToEdgeContent();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final View getWait() {
        return (View) this.wait.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View wait_delegate$lambda$0(MfAbsActivity mfAbsActivity) {
        return mfAbsActivity.findViewById(R.id.wait);
    }

    protected final SwipeRefreshLayout getProgress() {
        return (SwipeRefreshLayout) this.progress.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SwipeRefreshLayout progress_delegate$lambda$3(MfAbsActivity mfAbsActivity) {
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) mfAbsActivity.findViewById(R.id.progressLayer);
        if (swipeRefreshLayout == null) {
            return null;
        }
        isNotAttached.customize(swipeRefreshLayout);
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.moneyfarm.MfAbsActivity$$ExternalSyntheticLambda3
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                MfAbsActivity.progress_delegate$lambda$3$lambda$2$lambda$1();
            }
        });
        return swipeRefreshLayout;
    }

    public final PreferencesManager getPreferencesManager() {
        return (PreferencesManager) this.preferencesManager.getValue();
    }

    public final Datamanager getDatamanager() {
        return (Datamanager) this.datamanager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final AppRouter getAppRouter() {
        return (AppRouter) this.appRouter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(getPreferencesManager().getAppCompatDelegateNightMode());
        Companion companion = INSTANCE;
        MfAbsActivity mfAbsActivity = this;
        companion.setupEdgeToEdge(mfAbsActivity, getEnsureNavBarContrast());
        if (!getRestoreSavedInstanceState()) {
            savedInstanceState = null;
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity);
        companion.setupContentViewInsetsAndBg(mfAbsActivity, getEdgeToEdgeContent());
        OnBackPressedDispatcherKt.addCallback(getOnBackPressedDispatcher(), this, true, new Function1() { // from class: com.moneyfarm.MfAbsActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreate$lambda$4;
                onCreate$lambda$4 = MfAbsActivity.onCreate$lambda$4(MfAbsActivity.this, (OnBackPressedCallback) obj);
                return onCreate$lambda$4;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4(MfAbsActivity mfAbsActivity, OnBackPressedCallback addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        if (isNotAttached.isNotAttached(mfAbsActivity.getActivity()) || mfAbsActivity.isLoading()) {
            return Unit.INSTANCE;
        }
        Trackers.INSTANCE.trackEvent(new TrackableEvent.Back());
        addCallback.setEnabled(false);
        mfAbsActivity.getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(newBase);
        MultiDex.install(newBase);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Activity getActivity() {
        return this;
    }

    public final void setLoading(boolean loading) {
        SwipeRefreshLayout progress = getProgress();
        if (progress != null) {
            progress.setEnabled(loading);
        }
        SwipeRefreshLayout progress2 = getProgress();
        if (progress2 != null) {
            progress2.setRefreshing(loading);
        }
        View wait = getWait();
        if (wait != null) {
            wait.setVisibility(loading ? 0 : 8);
        }
    }

    public final boolean isLoading() {
        View wait = getWait();
        return wait != null && wait.getVisibility() == 0;
    }

    public final void loadConfig$app_playStoreRelease() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new MfAbsActivity$loadConfig$1(null), 3, null);
        getDatamanager().getConfig(new MfClientManager.MFCallback<Config>() { // from class: com.moneyfarm.MfAbsActivity$loadConfig$2
            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onFailure(MfError error) {
            }

            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onResponse(Config response) {
                if (response == null || response.minAppVersion() <= 554) {
                    return;
                }
                LockingUpdateActivity.INSTANCE.launch(MfAbsActivity.this.getActivity(), response.minOSVersion() <= Build.VERSION.SDK_INT);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateCopies$default(MfAbsActivity mfAbsActivity, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateCopies");
        }
        if ((i & 1) != 0) {
            function1 = null;
        }
        mfAbsActivity.updateCopies(function1);
    }

    public final void updateCopies(final Function1<? super Boolean, Unit> onFinish) {
        getCopies(this, Platform.IT, new Function0() { // from class: com.moneyfarm.MfAbsActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit updateCopies$lambda$6;
                updateCopies$lambda$6 = MfAbsActivity.updateCopies$lambda$6(MfAbsActivity.this, onFinish);
                return updateCopies$lambda$6;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateCopies$lambda$6(final MfAbsActivity mfAbsActivity, final Function1 function1) {
        mfAbsActivity.getCopies(mfAbsActivity, Platform.UK, new Function0() { // from class: com.moneyfarm.MfAbsActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit updateCopies$lambda$6$lambda$5;
                updateCopies$lambda$6$lambda$5 = MfAbsActivity.updateCopies$lambda$6$lambda$5(MfAbsActivity.this, function1);
                return updateCopies$lambda$6$lambda$5;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateCopies$lambda$6$lambda$5(MfAbsActivity mfAbsActivity, Function1 function1) {
        boolean hasDiffIT;
        MfS.DiffWrapper initSmithers = MfS.INSTANCE.initSmithers(mfAbsActivity);
        Context applicationContext = mfAbsActivity.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.moneyfarm.MfApplication");
        ((MfApplication) applicationContext).copiesUpdated();
        if (function1 != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[mfAbsActivity.getDatamanager().getPlatform().ordinal()];
            if (i == 1) {
                hasDiffIT = initSmithers.getHasDiffIT();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                hasDiffIT = initSmithers.getHasDiffUK();
            }
            function1.invoke(Boolean.valueOf(hasDiffIT));
        }
        return Unit.INSTANCE;
    }

    private final void loadCopies() {
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.moneyfarm.MfApplication");
        final MfApplication mfApplication = (MfApplication) applicationContext;
        if (!mfApplication.updateCopies() || (this instanceof MfActivity)) {
            return;
        }
        if (this instanceof MfAbsPinActivity) {
            ((MfAbsPinActivity) this).setPinActivityCallback(new MfAbsPinActivity.PinActivityCallback() { // from class: com.moneyfarm.MfAbsActivity$loadCopies$1
                @Override // com.moneyfarm.MfAbsPinActivity.PinActivityCallback
                public void onPinActivityLaunch() {
                }

                @Override // com.moneyfarm.MfAbsPinActivity.PinActivityCallback
                public void onPinActivitySkipped() {
                    MfAbsActivity.loadCopies$update(MfApplication.this, this);
                }
            });
        } else if (this instanceof MfAbsUnsignedActivity) {
            ((MfAbsUnsignedActivity) this).onUpdateCopies();
        } else {
            loadCopies$update(mfApplication, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadCopies$update(MfApplication mfApplication, MfAbsActivity mfAbsActivity) {
        if (mfApplication.reloadAppTimeExpired()) {
            SplashUpdateActivity.INSTANCE.launch(mfAbsActivity);
        } else {
            updateCopies$default(mfAbsActivity, null, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (handleIntentData(getIntent())) {
            return;
        }
        loadCopies();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        handleIntentData(intent);
    }

    private final boolean handleIntentData(Intent intent) {
        Uri data;
        Application application;
        Bundle extras;
        Bundle extras2;
        synchronized (this) {
            if (intent != null) {
                try {
                    data = intent.getData();
                    if (data == null) {
                    }
                    application = getApplication();
                    if ((application instanceof MfApplication) || data == null) {
                        return false;
                    }
                    Trackers.INSTANCE.trackDeeplink(data);
                    ((MfApplication) application).setPendingUri(data);
                    if (intent != null) {
                        intent.setData(null);
                    }
                    if (intent != null && (extras = intent.getExtras()) != null) {
                        extras.remove("conversation_id");
                    }
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (intent == null || (extras2 = intent.getExtras()) == null || extras2.getString("conversation_id") == null) {
                data = null;
            } else {
                data = Uri.parse(getString(R.string.schema_moneyfarm) + "://chat");
            }
            application = getApplication();
            if (application instanceof MfApplication) {
            }
            return false;
        }
    }

    public void handlePendingUri() {
        synchronized (this) {
            Application application = getApplication();
            MfApplication mfApplication = application instanceof MfApplication ? (MfApplication) application : null;
            if (mfApplication != null) {
                Uri pendingUri = mfApplication.getPendingUri();
                if (pendingUri == null) {
                    return;
                }
                mfApplication.setPendingUri(null);
                Boolean.valueOf(getAppRouter().handleUri(this, pendingUri, true, true));
            }
        }
    }

    private final void getCopies(final Context context, Platform platform, final Function0<Unit> onResponse) {
        String str;
        String str2;
        int i = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
        if (i == 1) {
            str = "it-IT";
            str2 = com.moneyfarm.i18n.BuildConfig.SmithersFilenameIT;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "en-GB";
            str2 = com.moneyfarm.i18n.BuildConfig.SmithersFilenameUK;
        }
        final String str3 = str;
        final String str4 = str2;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final String str5 = "mf_mobile";
        getDatamanager().getSmithersStrings(null, "mf_web", str3, new MfClientManager.MFCallback<Map<String, ? extends String>>() { // from class: com.moneyfarm.MfAbsActivity$getCopies$1
            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public /* bridge */ /* synthetic */ void onResponse(Map<String, ? extends String> map) {
                onResponse2((Map<String, String>) map);
            }

            /* renamed from: onResponse, reason: avoid collision after fix types in other method */
            public void onResponse2(Map<String, String> response) {
                if (response != null) {
                    MfAbsActivity.this.put(linkedHashMap, response);
                }
                Datamanager datamanager = MfAbsActivity.this.getDatamanager();
                String str6 = str5;
                String str7 = str3;
                final MfAbsActivity mfAbsActivity = MfAbsActivity.this;
                final Map<String, String> map = linkedHashMap;
                final Context context2 = context;
                final String str8 = str4;
                final Function0<Unit> function0 = onResponse;
                datamanager.getSmithersStrings(null, str6, str7, new MfClientManager.MFCallback<Map<String, ? extends String>>() { // from class: com.moneyfarm.MfAbsActivity$getCopies$1$onResponse$1
                    @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                    public /* bridge */ /* synthetic */ void onResponse(Map<String, ? extends String> map2) {
                        onResponse2((Map<String, String>) map2);
                    }

                    /* renamed from: onResponse, reason: avoid collision after fix types in other method */
                    public void onResponse2(Map<String, String> response2) {
                        if (response2 != null) {
                            MfAbsActivity.this.put(map, response2);
                        }
                        MfAbsActivity.this.persist(map, new File(context2.getCacheDir(), str8));
                        function0.invoke();
                    }

                    @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                    public void onFailure(MfError error) {
                        function0.invoke();
                    }
                });
            }

            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onFailure(MfError error) {
                onResponse.invoke();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void persist(Map<String, String> source, File dest) {
        String str;
        String str2;
        Object m22924constructorimpl;
        if (source.isEmpty()) {
            return;
        }
        try {
            SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
            if (source == null || (str2 = Reflection.getOrCreateKotlinClass(source.getClass()).getSimpleName()) == null) {
                str2 = AbstractJsonLexerKt.NULL;
            }
            String str3 = str2;
            try {
                Result.Companion companion = Result.INSTANCE;
                Json kotlinxJson = serializationUtils.getKotlinxJson();
                kotlinxJson.getSerializersModule();
                m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.encodeToString(BuiltinSerializersKt.getNullable(new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE)), source));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
            }
            Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
            if (m22927exceptionOrNullimpl != null) {
                String json = SerializationUtils.INSTANCE.getGson().toJson(source);
                SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Serialization, str3, m22927exceptionOrNullimpl, null, json, null, 40, null);
                Intrinsics.checkNotNullExpressionValue(json, "also(...)");
                m22924constructorimpl = json;
            }
            str = (String) m22924constructorimpl;
        } catch (Exception unused) {
            str = null;
        }
        if (str != null) {
            FilesKt.writeText$default(dest, str, null, 2, null);
        }
    }

    /* compiled from: MfAbsActivity.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0014\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0014\u0010\u0013\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0012H\u0002R\u0015\u0010\u0004\u001a\u00020\u00058Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/MfAbsActivity$Companion;", "", "<init>", "()V", "WindowBackgroundColourRes", "", "getWindowBackgroundColourRes", "()I", "bgWithCompatSystemBarsBg", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "insets", "Landroidx/core/graphics/Insets;", "setupContentViewInsetsAndBg", "", "Landroidx/appcompat/app/AppCompatActivity;", "edgeToEdge", "", "setupEdgeToEdge", "ensureNavBarContrast", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final int getWindowBackgroundColourRes() {
            return com.moneyfarm.designSystem.R.color.SpacePrimaryRegular;
        }

        private final Drawable bgWithCompatSystemBarsBg(Context context, Insets insets) {
            return new LayerDrawable(new Drawable[]{new ColorDrawable(ContextCompat.getColor(context, com.moneyfarm.designSystem.R.color.SpaceSecondaryRegular)), new InsetDrawable((Drawable) new ColorDrawable(ContextCompat.getColor(context, com.moneyfarm.designSystem.R.color.SpacePrimaryRegular)), insets.left, insets.top, insets.right, insets.bottom)});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setupContentViewInsetsAndBg(final AppCompatActivity appCompatActivity, boolean z) {
            View findViewById = appCompatActivity.findViewById(android.R.id.content);
            if (z) {
                findViewById.setBackgroundResource(com.moneyfarm.designSystem.R.color.SpacePrimaryRegular);
            } else {
                ViewCompat.setOnApplyWindowInsetsListener(findViewById, new OnApplyWindowInsetsListener() { // from class: com.moneyfarm.MfAbsActivity$Companion$$ExternalSyntheticLambda0
                    @Override // androidx.core.view.OnApplyWindowInsetsListener
                    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                        WindowInsetsCompat windowInsetsCompat2;
                        windowInsetsCompat2 = MfAbsActivity.Companion.setupContentViewInsetsAndBg$lambda$0(AppCompatActivity.this, view, windowInsetsCompat);
                        return windowInsetsCompat2;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WindowInsetsCompat setupContentViewInsetsAndBg$lambda$0(AppCompatActivity appCompatActivity, View view, WindowInsetsCompat windowInsets) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
            Insets insets = windowInsets.getInsets(WindowInsetsCompatExt.INSTANCE.safeDrawingInsetsType());
            Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
            view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
            view.setBackground(MfAbsActivity.INSTANCE.bgWithCompatSystemBarsBg(appCompatActivity, insets));
            return WindowInsetsCompat.CONSUMED;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setupEdgeToEdge(AppCompatActivity appCompatActivity, boolean z) {
            SystemBarStyle light;
            if (z) {
                EdgeToEdge.enable$default(appCompatActivity, null, null, 3, null);
                return;
            }
            if (ContextUIExtKt.isDarkMode(appCompatActivity)) {
                light = SystemBarStyle.INSTANCE.dark(0);
            } else {
                light = SystemBarStyle.INSTANCE.light(0, 0);
            }
            EdgeToEdge.enable(appCompatActivity, light, light);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void put(Map<String, String> dest, Map<String, String> source) {
        if (source != null) {
            for (Map.Entry<String, String> entry : source.entrySet()) {
                String value = entry.getValue();
                if (value != null) {
                    String lowerCase = StringsKt.replace$default(StringsKt.trim((CharSequence) entry.getKey()).toString(), StringUtils.SPACE, "_", false, 4, (Object) null).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    dest.put(lowerCase, StringsKt.trim((CharSequence) value).toString());
                }
            }
        }
    }
}
