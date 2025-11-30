package com.moneyfarm.sections.guidedjourney;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.navigation.views.AbsNavigationFlowFragment;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.guidedjourney.composables.StepKt;
import com.moneyfarm.sections.guidedjourney.uimodel.UiStep;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: GuidedJourneyFragment.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J$\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyFragment;", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowFragment;", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyRoute;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "navArgs", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyFragmentArgs;", "getNavArgs", "()Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyFragmentArgs;", "navArgs$delegate", "Landroidx/navigation/NavArgsLazy;", "viewModel", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "app_playStoreRelease", AnalyticsPropertyKeys.STEP, "Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public class GuidedJourneyFragment extends AbsNavigationFlowFragment<GuidedJourneyRoute> {
    public static final int $stable = 8;

    /* renamed from: navArgs$delegate, reason: from kotlin metadata */
    private final NavArgsLazy navArgs;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public GuidedJourneyFragment() {
        final GuidedJourneyFragment guidedJourneyFragment = this;
        this.navArgs = new NavArgsLazy(Reflection.getOrCreateKotlinClass(GuidedJourneyFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyFragment$special$$inlined$navArgs$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Bundle invoke() {
                Bundle arguments = Fragment.this.getArguments();
                if (arguments != null) {
                    return arguments;
                }
                throw new IllegalStateException("Fragment " + Fragment.this + " has null arguments");
            }
        });
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = GuidedJourneyFragment.viewModel_delegate$lambda$0(GuidedJourneyFragment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<GuidedJourneyViewModel>() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.guidedjourney.GuidedJourneyViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final GuidedJourneyViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function02;
                Function0 function05 = function03;
                Function0 function06 = function0;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(GuidedJourneyViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final GuidedJourneyFragmentArgs getNavArgs() {
        return (GuidedJourneyFragmentArgs) this.navArgs.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GuidedJourneyViewModel getViewModel() {
        return (GuidedJourneyViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(GuidedJourneyFragment guidedJourneyFragment) {
        Intrinsics.checkNotNull(guidedJourneyFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.guidedjourney.GuidedJourneyRoute>");
        return ParametersHolderKt.parametersOf(guidedJourneyFragment, guidedJourneyFragment.getNavArgs());
    }

    @Override // androidx.fragment.app.Fragment
    public ComposeView onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setToolbarTitle(null);
        getViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new GuidedJourneyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$2;
                onViewCreated$lambda$2 = GuidedJourneyFragment.onViewCreated$lambda$2(GuidedJourneyFragment.this, (AppRoute.RouteTo) obj);
                return onViewCreated$lambda$2;
            }
        }));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new GuidedJourneyFragment$onViewCreated$2(this, view, null), 3, null);
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(2104670984, true, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$6;
                onViewCreated$lambda$6 = GuidedJourneyFragment.onViewCreated$lambda$6(GuidedJourneyFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$6;
            }
        }));
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new GuidedJourneyFragment$onViewCreated$4(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(GuidedJourneyFragment guidedJourneyFragment, AppRoute.RouteTo routeTo) {
        AppRouter appRouter = guidedJourneyFragment.getAppRouter();
        Context requireContext = guidedJourneyFragment.requireContext();
        Intrinsics.checkNotNull(routeTo);
        AppRouter.navigateTo$default(appRouter, requireContext, routeTo, false, 4, null);
        guidedJourneyFragment.finishActivity();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6(final GuidedJourneyFragment guidedJourneyFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C60@2494L282,60@2479L297:GuidedJourneyFragment.kt#3bom3h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2104670984, i, -1, "com.moneyfarm.sections.guidedjourney.GuidedJourneyFragment.onViewCreated.<anonymous> (GuidedJourneyFragment.kt:60)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1522109172, true, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$6$lambda$5;
                    onViewCreated$lambda$6$lambda$5 = GuidedJourneyFragment.onViewCreated$lambda$6$lambda$5(GuidedJourneyFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$6$lambda$5;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6$lambda$5(final GuidedJourneyFragment guidedJourneyFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C61@2520L242,61@2512L250:GuidedJourneyFragment.kt#3bom3h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1522109172, i, -1, "com.moneyfarm.sections.guidedjourney.GuidedJourneyFragment.onViewCreated.<anonymous>.<anonymous> (GuidedJourneyFragment.kt:61)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(288426312, true, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.GuidedJourneyFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$6$lambda$5$lambda$4;
                    onViewCreated$lambda$6$lambda$5$lambda$4 = GuidedJourneyFragment.onViewCreated$lambda$6$lambda$5$lambda$4(GuidedJourneyFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$6$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6$lambda$5$lambda$4(GuidedJourneyFragment guidedJourneyFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C62@2571L29,64@2622L122:GuidedJourneyFragment.kt#3bom3h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(288426312, i, -1, "com.moneyfarm.sections.guidedjourney.GuidedJourneyFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (GuidedJourneyFragment.kt:62)");
            }
            StepKt.Step(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), onViewCreated$lambda$6$lambda$5$lambda$4$lambda$3(FlowExtKt.collectAsStateWithLifecycle(guidedJourneyFragment.getViewModel().getUiFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7)), composer, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final UiStep onViewCreated$lambda$6$lambda$5$lambda$4$lambda$3(State<? extends UiStep> state) {
        return state.getValue();
    }
}
