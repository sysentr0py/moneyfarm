package com.moneyfarm.sections.portfolio;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.domain.entities.payment.PaymentEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.navigation.views.AbsNavigationFlowFragment;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.portfolio.common.IsaCashBreakdownData;
import com.moneyfarm.sections.portfolio.common.ValueBreakdownData;
import com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel;
import com.moneyfarm.ui.common.BottomSheetObserver;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: PortfolioDetailValueBreakdownFragment.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioDetailValueBreakdownFragment;", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowFragment;", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailRoute;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "viewModel", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "mBottomSheetObserver", "Lcom/moneyfarm/ui/common/BottomSheetObserver;", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioDetailValueBreakdownFragment extends AbsNavigationFlowFragment<PortfolioDetailRoute> {
    public static final int $stable = 8;
    private final BottomSheetObserver mBottomSheetObserver;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public PortfolioDetailValueBreakdownFragment() {
        final PortfolioDetailValueBreakdownFragment portfolioDetailValueBreakdownFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailValueBreakdownFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = PortfolioDetailValueBreakdownFragment.viewModel_delegate$lambda$0(PortfolioDetailValueBreakdownFragment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<FragmentActivity> function02 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailValueBreakdownFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PortfolioDetailViewModel>() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailValueBreakdownFragment$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.portfolio.PortfolioDetailViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final PortfolioDetailViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function02;
                Function0 function05 = function03;
                Function0 function06 = function0;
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(PortfolioDetailViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.mBottomSheetObserver = new BottomSheetObserver(portfolioDetailValueBreakdownFragment);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PortfolioDetailViewModel getViewModel() {
        return (PortfolioDetailViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(PortfolioDetailValueBreakdownFragment portfolioDetailValueBreakdownFragment) {
        Bundle arguments = portfolioDetailValueBreakdownFragment.getArguments();
        AppRoute.RouteToPortfolioDetail args = arguments != null ? PortfolioDetailActivity.INSTANCE.toArgs(arguments) : null;
        if (args == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        String portfolioId = args.getPortfolioId();
        PaymentEntity.Status paymentStatus = args.getPaymentStatus();
        Intrinsics.checkNotNull(portfolioDetailValueBreakdownFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.portfolio.PortfolioDetailRoute>");
        return ParametersHolderKt.parametersOf(portfolioId, paymentStatus, portfolioDetailValueBreakdownFragment);
    }

    @Override // androidx.fragment.app.Fragment
    public ComposeView onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new PortfolioDetailValueBreakdownFragment$onViewCreated$1(this, null), 3, null);
        getViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new PortfolioDetailValueBreakdownFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailValueBreakdownFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$2;
                onViewCreated$lambda$2 = PortfolioDetailValueBreakdownFragment.onViewCreated$lambda$2(PortfolioDetailValueBreakdownFragment.this, (AppRoute.RouteTo) obj);
                return onViewCreated$lambda$2;
            }
        }));
        getViewModel().getShowBottomSheetLiveEvent().observe(getViewLifecycleOwner(), this.mBottomSheetObserver);
        getViewModel().getPortfolioChartLiveData().observe(getViewLifecycleOwner(), new PortfolioDetailValueBreakdownFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailValueBreakdownFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$9;
                onViewCreated$lambda$9 = PortfolioDetailValueBreakdownFragment.onViewCreated$lambda$9(PortfolioDetailValueBreakdownFragment.this, view, (AbsPortfolioViewHolderModel) obj);
                return onViewCreated$lambda$9;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(PortfolioDetailValueBreakdownFragment portfolioDetailValueBreakdownFragment, AppRoute.RouteTo routeTo) {
        AppRouter appRouter = portfolioDetailValueBreakdownFragment.getAppRouter();
        FragmentActivity activity = portfolioDetailValueBreakdownFragment.getActivity();
        Intrinsics.checkNotNull(routeTo);
        AppRouter.navigateTo$default(appRouter, activity, routeTo, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (r0 == null) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit onViewCreated$lambda$9(final PortfolioDetailValueBreakdownFragment portfolioDetailValueBreakdownFragment, View view, AbsPortfolioViewHolderModel absPortfolioViewHolderModel) {
        Intrinsics.checkNotNull(absPortfolioViewHolderModel, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel");
        PortfolioChartViewHolderModel portfolioChartViewHolderModel = (PortfolioChartViewHolderModel) absPortfolioViewHolderModel;
        final ValueBreakdownData valueBreakdown = portfolioChartViewHolderModel.getPerformanceOverviewData().getValueBreakdown();
        if (valueBreakdown == null) {
            IsaCashBreakdownData isaCashBreakdown = portfolioChartViewHolderModel.getPerformanceOverviewData().getIsaCashBreakdown();
            IsaCashBreakdownData.Success success = isaCashBreakdown instanceof IsaCashBreakdownData.Success ? (IsaCashBreakdownData.Success) isaCashBreakdown : null;
            valueBreakdown = success != null ? success.getData() : null;
        }
        Toolbar navigationFlowToolbar = portfolioDetailValueBreakdownFragment.getNavigationFlowToolbar();
        if (navigationFlowToolbar != null) {
            navigationFlowToolbar.setTitle(valueBreakdown.getTitle());
            navigationFlowToolbar.getMenu().clear();
        }
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(942691558, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailValueBreakdownFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$9$lambda$8$lambda$7;
                onViewCreated$lambda$9$lambda$8$lambda$7 = PortfolioDetailValueBreakdownFragment.onViewCreated$lambda$9$lambda$8$lambda$7(ValueBreakdownData.this, portfolioDetailValueBreakdownFragment, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$9$lambda$8$lambda$7;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$9$lambda$8$lambda$7(final ValueBreakdownData valueBreakdownData, final PortfolioDetailValueBreakdownFragment portfolioDetailValueBreakdownFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C64@3089L312,64@3074L327:PortfolioDetailValueBreakdownFragment.kt#6p8zil");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(942691558, i, -1, "com.moneyfarm.sections.portfolio.PortfolioDetailValueBreakdownFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (PortfolioDetailValueBreakdownFragment.kt:64)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(390733034, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailValueBreakdownFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$9$lambda$8$lambda$7$lambda$6;
                    onViewCreated$lambda$9$lambda$8$lambda$7$lambda$6 = PortfolioDetailValueBreakdownFragment.onViewCreated$lambda$9$lambda$8$lambda$7$lambda$6(ValueBreakdownData.this, portfolioDetailValueBreakdownFragment, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$9$lambda$8$lambda$7$lambda$6;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$9$lambda$8$lambda$7$lambda$6(ValueBreakdownData valueBreakdownData, PortfolioDetailValueBreakdownFragment portfolioDetailValueBreakdownFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C67@3231L30,68@3317L36,65@3115L264:PortfolioDetailValueBreakdownFragment.kt#6p8zil");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(390733034, i, -1, "com.moneyfarm.sections.portfolio.PortfolioDetailValueBreakdownFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioDetailValueBreakdownFragment.kt:65)");
            }
            PortfolioDetailViewModel viewModel = portfolioDetailValueBreakdownFragment.getViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, 1832295496, "CC(remember):PortfolioDetailValueBreakdownFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(viewModel);
            PortfolioDetailValueBreakdownFragment$onViewCreated$3$1$2$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new PortfolioDetailValueBreakdownFragment$onViewCreated$3$1$2$1$1$1(viewModel);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function2 function2 = (Function2) ((KFunction) rememberedValue);
            PortfolioDetailViewModel viewModel2 = portfolioDetailValueBreakdownFragment.getViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, 1832298254, "CC(remember):PortfolioDetailValueBreakdownFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(viewModel2);
            PortfolioDetailValueBreakdownFragment$onViewCreated$3$1$2$1$2$1 rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new PortfolioDetailValueBreakdownFragment$onViewCreated$3$1$2$1$2$1(viewModel2);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ValueBreakdownContentKt.ValueBreakdownContent(valueBreakdownData, function2, (Function1) ((KFunction) rememberedValue2), null, composer, 0, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
