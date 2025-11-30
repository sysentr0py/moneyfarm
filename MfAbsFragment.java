package com.moneyfarm;

import android.animation.ValueAnimator;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.ITrackableScreen;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.facilities.tracking.ViewTracking;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.utils.TypefaceUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.DashboardActivity;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.rudderstack.android.sdk.core.MessageType;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: MfAbsFragment.kt */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 Y2\u00020\u00012\u00020\u0002:\u0001YB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dJ\n\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\n\u0010!\u001a\u0004\u0018\u00010\"H\u0014J\n\u0010#\u001a\u0004\u0018\u00010\"H\u0014J\n\u0010$\u001a\u0004\u0018\u00010\"H\u0014J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0004J\b\u0010)\u001a\u0004\u0018\u00010\u0006J\u001a\u0010*\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010,\u001a\u00020-J \u0010.\u001a\u00020&2\u0006\u0010/\u001a\u00020-2\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u00020&\u0018\u000101J\u0010\u00102\u001a\u00020&2\u0006\u00103\u001a\u00020-H\u0016J\u0012\u00104\u001a\u00020&2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u00105\u001a\u00020&2\u0006\u00106\u001a\u00020-H\u0016J\u0006\u00107\u001a\u00020-J\u0012\u00108\u001a\u00020&2\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\b\u0010;\u001a\u00020&H\u0016J\b\u0010<\u001a\u00020&H\u0016J\u0006\u0010=\u001a\u00020&J\b\u0010>\u001a\u00020&H\u0016J\u000e\u0010>\u001a\u00020&2\u0006\u0010?\u001a\u00020@J\u0018\u0010>\u001a\u00020&2\u0006\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010BJ\u001a\u0010C\u001a\u00020&2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010D\u001a\u00020EJ<\u0010F\u001a\u00020&2\u0006\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010\"2\b\u0010J\u001a\u0004\u0018\u00010\"2\u0016\b\u0002\u0010K\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020M\u0018\u00010LH\u0004J\u0010\u0010N\u001a\u00020&2\u0006\u0010O\u001a\u00020PH\u0004J2\u0010Q\u001a\u00020&2\u0016\b\u0002\u0010R\u001a\u0010\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020&\u0018\u00010S2\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020&0SJ\u0006\u0010W\u001a\u00020&J\b\u0010X\u001a\u00020&H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\f\u001a\u0004\b\u0019\u0010\u001a¨\u0006Z"}, d2 = {"Lcom/moneyfarm/MfAbsFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableScreen;", "<init>", "()V", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "datamanager$delegate", "Lkotlin/Lazy;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "getUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "userDataSource$delegate", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "appRouter$delegate", "viewTracking", "Lcom/moneyfarm/core/facilities/tracking/ViewTracking;", "getViewTracking", "()Lcom/moneyfarm/core/facilities/tracking/ViewTracking;", "viewTracking$delegate", "onInflateView", "Landroid/view/View;", "view", "getTitle", "", "getHeaderTitle", "", "getHeaderSubtitle", "getHeaderMarkdown", "setupHeader", "", "header", "Lcom/moneyfarm/ui/HeaderSimpleMarkdown;", "getToolbar", "setupToolbar", "title", "navigationEnabled", "", "showToolbar", "show", "callback", "Lkotlin/Function0;", "setupToolbarNavigationIcon", "showClose", "customizeToolbar", "setLoading", "loading", "isLoading", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onPause", "finishActivity", "onBackPressed", "resultCode", "", "data", "Landroid/content/Intent;", "postGoBack", "delay", "", "trackScreen", MessageType.SCREEN, "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "id", "description", "extras", "", "", "trackEvent", "event", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "updateMe", "onError", "Lkotlin/Function1;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "onSuccess", "Lcom/moneyfarm/domain/entities/user/UserEntity;", "updateMeAndRelaunchDashboard", "handlePendingRoute", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes7.dex */
public abstract class MfAbsFragment extends Fragment implements ITrackableScreen {

    /* renamed from: appRouter$delegate, reason: from kotlin metadata */
    private final Lazy appRouter;

    /* renamed from: datamanager$delegate, reason: from kotlin metadata */
    private final Lazy datamanager;
    private Toolbar toolbar;

    /* renamed from: userDataSource$delegate, reason: from kotlin metadata */
    private final Lazy userDataSource;

    /* renamed from: viewTracking$delegate, reason: from kotlin metadata */
    private final Lazy viewTracking;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public void customizeToolbar(Toolbar toolbar) {
    }

    protected String getHeaderMarkdown() {
        return null;
    }

    protected String getHeaderSubtitle() {
        return null;
    }

    protected String getHeaderTitle() {
        return null;
    }

    public CharSequence getTitle() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MfAbsFragment() {
        final MfAbsFragment mfAbsFragment = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.datamanager = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Datamanager>() { // from class: com.moneyfarm.MfAbsFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.Datamanager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final Datamanager invoke() {
                ComponentCallbacks componentCallbacks = mfAbsFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(Datamanager.class), qualifier, objArr);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        this.userDataSource = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<UserDataSource>() { // from class: com.moneyfarm.MfAbsFragment$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.domain.datasource.UserDataSource, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final UserDataSource invoke() {
                ComponentCallbacks componentCallbacks = mfAbsFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(UserDataSource.class), objArr2, objArr3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode3 = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr4 = 0 == true ? 1 : 0;
        final Object[] objArr5 = 0 == true ? 1 : 0;
        this.appRouter = LazyKt.lazy(lazyThreadSafetyMode3, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.MfAbsFragment$special$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = mfAbsFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), objArr4, objArr5);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode4 = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr6 = 0 == true ? 1 : 0;
        final Object[] objArr7 = 0 == true ? 1 : 0;
        this.viewTracking = LazyKt.lazy(lazyThreadSafetyMode4, (Function0) new Function0<ViewTracking>() { // from class: com.moneyfarm.MfAbsFragment$special$$inlined$inject$default$4
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.facilities.tracking.ViewTracking, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ViewTracking invoke() {
                ComponentCallbacks componentCallbacks = mfAbsFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ViewTracking.class), objArr6, objArr7);
            }
        });
    }

    /* compiled from: MfAbsFragment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/MfAbsFragment$Companion;", "", "<init>", "()V", "setupToolbar", "", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "title", "", "navigationEnabled", "", "setupToolbarNavigationClickListener", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void setupToolbar$default(Companion companion, Fragment fragment, Toolbar toolbar, CharSequence charSequence, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = true;
            }
            companion.setupToolbar(fragment, toolbar, charSequence, z);
        }

        public final void setupToolbar(Fragment fragment, Toolbar toolbar, CharSequence title, boolean navigationEnabled) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            if (toolbar == null) {
                return;
            }
            if (!navigationEnabled) {
                toolbar.setNavigationIcon((Drawable) null);
            }
            setupToolbarNavigationClickListener(fragment, toolbar);
            if (title != null) {
                toolbar.setTitle(title);
            }
            FragmentActivity activity = fragment.getActivity();
            if (activity == null || !(activity instanceof MfAbsActivity)) {
                return;
            }
            TypefaceUtils.INSTANCE.setTypeface(fragment.getActivity(), com.moneyfarm.designSystem.R.font.font_family_inter_semibold, toolbar);
        }

        public final void setupToolbarNavigationClickListener(final Fragment fragment, Toolbar toolbar) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            if (toolbar != null) {
                toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.MfAbsFragment$Companion$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MfAbsFragment.Companion.setupToolbarNavigationClickListener$lambda$0(Fragment.this, view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setupToolbarNavigationClickListener$lambda$0(Fragment fragment, View view) {
            OnBackPressedDispatcher onBackPressedDispatcher;
            FragmentActivity activity = fragment.getActivity();
            if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                onBackPressedDispatcher.onBackPressed();
            }
            CommonUtils.INSTANCE.closeKeyboard(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Datamanager getDatamanager() {
        return (Datamanager) this.datamanager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserDataSource getUserDataSource() {
        return (UserDataSource) this.userDataSource.getValue();
    }

    public final AppRouter getAppRouter() {
        return (AppRouter) this.appRouter.getValue();
    }

    private final ViewTracking getViewTracking() {
        return (ViewTracking) this.viewTracking.getValue();
    }

    public final View onInflateView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.toolbar = (Toolbar) view.findViewById(R.id.toolbar);
        return view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setupHeader(HeaderSimpleMarkdown header) {
        Intrinsics.checkNotNullParameter(header, "header");
        HeaderSimpleMarkdown headerSimpleMarkdown = header;
        HeaderBaseMarkdown.setTitle$default(headerSimpleMarkdown, getHeaderTitle(), 0, 2, null);
        HeaderBaseMarkdown.setSubtitle$default(headerSimpleMarkdown, getHeaderSubtitle(), 0, 2, null);
        HeaderBaseMarkdown.setMarkdown$default(headerSimpleMarkdown, getHeaderMarkdown(), 0, null, 6, null);
    }

    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    public static /* synthetic */ void setupToolbar$default(MfAbsFragment mfAbsFragment, CharSequence charSequence, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupToolbar");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        mfAbsFragment.setupToolbar(charSequence, z);
    }

    public final void setupToolbar(CharSequence title, boolean navigationEnabled) {
        INSTANCE.setupToolbar(this, this.toolbar, title, navigationEnabled);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showToolbar$default(MfAbsFragment mfAbsFragment, boolean z, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showToolbar");
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        mfAbsFragment.showToolbar(z, function0);
    }

    public final void showToolbar(final boolean show, final Function0<Unit> callback) {
        final int i;
        final Toolbar toolbar = this.toolbar;
        if (toolbar == null) {
            if (callback != null) {
                callback.invoke();
                return;
            }
            return;
        }
        int i2 = 0;
        if (show) {
            i = 0;
            i2 = -toolbar.getHeight();
        } else {
            i = -toolbar.getHeight();
        }
        ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams.topMargin == i) {
            if (callback != null) {
                callback.invoke();
                return;
            }
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(i2, i);
        ofInt.setDuration(100L);
        ofInt.setInterpolator(new DecelerateInterpolator());
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.moneyfarm.MfAbsFragment$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                MfAbsFragment.showToolbar$lambda$2(marginLayoutParams, toolbar, i, show, callback, valueAnimator);
            }
        });
        if (show) {
            ofInt.setStartDelay(350L);
            if (callback != null) {
                callback.invoke();
            }
        }
        ofInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showToolbar$lambda$2(ViewGroup.MarginLayoutParams marginLayoutParams, Toolbar toolbar, int i, boolean z, Function0 function0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        marginLayoutParams.topMargin = ((Integer) animatedValue).intValue();
        toolbar.setLayoutParams(marginLayoutParams);
        if (marginLayoutParams.topMargin != i || z || function0 == null) {
            return;
        }
        function0.invoke();
    }

    public void setupToolbarNavigationIcon(boolean showClose) {
        Toolbar toolbar = this.toolbar;
        if (toolbar != null) {
            toolbar.setNavigationIcon(showClose ? com.moneyfarm.designSystem.R.drawable.ic_navigation_close : R.drawable.ic_navigation_back);
        }
    }

    public void setLoading(boolean loading) {
        FragmentActivity activity = getActivity();
        if (isNotAttached.isNotAttached(activity) || !(activity instanceof MfAbsActivity)) {
            return;
        }
        ((MfAbsActivity) activity).setLoading(loading);
    }

    public final boolean isLoading() {
        FragmentActivity activity = getActivity();
        return !isNotAttached.isNotAttached(activity) && (activity instanceof MfAbsActivity) && ((MfAbsActivity) activity).isLoading();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getViewTracking().registerTracker(this, this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        CommonUtils.INSTANCE.closeKeyboard(getView());
        handlePendingRoute();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        CommonUtils.INSTANCE.closeKeyboard(getView());
        super.onPause();
    }

    public final void finishActivity() {
        FragmentActivity activity = getActivity();
        if (activity == null || isNotAttached.isNotAttached(activity)) {
            return;
        }
        activity.finish();
    }

    public void onBackPressed() {
        FragmentActivity activity = getActivity();
        if (activity == null || isNotAttached.isNotAttached(activity)) {
            return;
        }
        activity.getOnBackPressedDispatcher().onBackPressed();
    }

    public final void onBackPressed(int resultCode) {
        onBackPressed(resultCode, null);
    }

    public final void onBackPressed(int resultCode, Intent data) {
        FragmentActivity activity = getActivity();
        if (activity == null || isNotAttached.isNotAttached(activity)) {
            return;
        }
        if (data == null) {
            activity.setResult(resultCode);
        } else {
            activity.setResult(resultCode, data);
        }
        activity.getOnBackPressedDispatcher().onBackPressed();
    }

    public static /* synthetic */ void postGoBack$default(MfAbsFragment mfAbsFragment, View view, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postGoBack");
        }
        if ((i & 2) != 0) {
            j = 500;
        }
        mfAbsFragment.postGoBack(view, j);
    }

    public final void postGoBack(View view, long delay) {
        if (view == null) {
            return;
        }
        view.postDelayed(new Runnable() { // from class: com.moneyfarm.MfAbsFragment$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MfAbsFragment.postGoBack$lambda$4(MfAbsFragment.this);
            }
        }, delay);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postGoBack$lambda$4(MfAbsFragment mfAbsFragment) {
        FragmentActivity activity;
        OnBackPressedDispatcher onBackPressedDispatcher;
        try {
            if (isNotAttached.isNotAttached(mfAbsFragment.getActivity()) || (activity = mfAbsFragment.getActivity()) == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                return;
            }
            onBackPressedDispatcher.onBackPressed();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackScreen$default(MfAbsFragment mfAbsFragment, TrackableScreen trackableScreen, String str, String str2, Map map, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackScreen");
        }
        if ((i & 8) != 0) {
            map = null;
        }
        mfAbsFragment.trackScreen(trackableScreen, str, str2, map);
    }

    protected final void trackScreen(TrackableScreen screen, String id, String description, Map<String, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Trackers.INSTANCE.trackScreen(screen, id, description, extras);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void trackEvent(ITrackableEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Trackers.INSTANCE.trackEvent(event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateMe$default(MfAbsFragment mfAbsFragment, Function1 function1, Function1 function12, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateMe");
        }
        if ((i & 1) != 0) {
            function1 = null;
        }
        mfAbsFragment.updateMe(function1, function12);
    }

    public final void updateMe(Function1<? super MfErrorEntity, Unit> onError, Function1<? super UserEntity, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        setLoading(true);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new MfAbsFragment$updateMe$1(this, onError, onSuccess, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateMeAndRelaunchDashboard$lambda$5(MfAbsFragment mfAbsFragment, UserEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DashboardActivity.INSTANCE.launch(mfAbsFragment.getActivity());
        return Unit.INSTANCE;
    }

    public final void updateMeAndRelaunchDashboard() {
        updateMe$default(this, null, new Function1() { // from class: com.moneyfarm.MfAbsFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit updateMeAndRelaunchDashboard$lambda$5;
                updateMeAndRelaunchDashboard$lambda$5 = MfAbsFragment.updateMeAndRelaunchDashboard$lambda$5(MfAbsFragment.this, (UserEntity) obj);
                return updateMeAndRelaunchDashboard$lambda$5;
            }
        }, 1, null);
    }

    public void handlePendingRoute() {
        if (getActivity() instanceof MfAbsUnsignedActivity) {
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
            AppRouter.navigateTo$default(getAppRouter(), getActivity(), pendingRoute, false, 4, null);
        }
    }
}
