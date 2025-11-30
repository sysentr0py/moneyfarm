package com.moneyfarm.sections.recommendationReview;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.dialogs.BottomSheetWrapContentDialog;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.recommendations.TimeHorizonEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.views.AbsNavigationFlowFragment;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.recommendationReview.composables.CallToActionKt;
import com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt;
import com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt;
import com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt;
import com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt;
import com.moneyfarm.sections.recommendationReview.composables.ThemesKt;
import com.moneyfarm.sections.recommendationReview.composables.TimeHorizonKt;
import com.moneyfarm.sections.recommendationReview.composables.UnsuitableRecommendationsKt;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState;
import com.moneyfarm.sections.thematics.ThematicsFlowActivity;
import com.moneyfarm.sections.thematics.ThemeDetailsActivity;
import com.moneyfarm.sections.thematics.models.ClickedTheme;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.BottomSheetWrapContentContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.common.BottomSheetObserver;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ReviewRecommendationEditFragment.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u001d\u001a\u00020\u001eH\u0016J$\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u001a\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010*\u001a\u00020(H\u0002J!\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020-2\n\u0010.\u001a\u0006\u0012\u0002\b\u00030/H\u0003¢\u0006\u0002\u00100R\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u000f\u001a\u0004\b\u001a\u0010\u001b¨\u00061²\u0006\u0010\u00102\u001a\b\u0012\u0004\u0012\u00020403X\u008a\u0084\u0002²\u0006\u0010\u00105\u001a\b\u0012\u0004\u0012\u00020(0/X\u008a\u0084\u0002²\u0006\n\u00106\u001a\u000207X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationEditFragment;", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowFragment;", "Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationRoute;", "<init>", "()V", "themeSelectionResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "thematicFlowResultLauncher", "viewModel", "Lcom/moneyfarm/sections/recommendationReview/RecommendationReviewViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/recommendationReview/RecommendationReviewViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "navArgs", "Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationEditFragmentArgs;", "getNavArgs", "()Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationEditFragmentArgs;", "navArgs$delegate", "Landroidx/navigation/NavArgsLazy;", "mBottomSheetObserver", "Lcom/moneyfarm/ui/common/BottomSheetObserver;", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "navigateNext", "LoadingStateHandler", Request.JsonKeys.FRAGMENT, "Lcom/moneyfarm/MfAbsFragment;", OnfidoLauncher.KEY_RESULT, "Lcom/moneyfarm/domain/entities/LiveDataResult;", "(Lcom/moneyfarm/MfAbsFragment;Lcom/moneyfarm/domain/entities/LiveDataResult;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "state", "", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState;", "loadingState", "isFailure", ""}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ReviewRecommendationEditFragment extends AbsNavigationFlowFragment<ReviewRecommendationRoute> {
    public static final int $stable = 8;

    /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
    private final Lazy mAppRouter;
    private final BottomSheetObserver mBottomSheetObserver;

    /* renamed from: navArgs$delegate, reason: from kotlin metadata */
    private final NavArgsLazy navArgs;
    private final ActivityResultLauncher<Intent> thematicFlowResultLauncher;
    private final ActivityResultLauncher<Intent> themeSelectionResultLauncher;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadingStateHandler$lambda$26(ReviewRecommendationEditFragment reviewRecommendationEditFragment, MfAbsFragment mfAbsFragment, LiveDataResult liveDataResult, int i, Composer composer, int i2) {
        reviewRecommendationEditFragment.LoadingStateHandler(mfAbsFragment, liveDataResult, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadingStateHandler$lambda$28(ReviewRecommendationEditFragment reviewRecommendationEditFragment, MfAbsFragment mfAbsFragment, LiveDataResult liveDataResult, int i, Composer composer, int i2) {
        reviewRecommendationEditFragment.LoadingStateHandler(mfAbsFragment, liveDataResult, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReviewRecommendationEditFragment() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$$ExternalSyntheticLambda9
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ReviewRecommendationEditFragment.themeSelectionResultLauncher$lambda$0(ReviewRecommendationEditFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.themeSelectionResultLauncher = registerForActivityResult;
        ActivityResultLauncher<Intent> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$$ExternalSyntheticLambda10
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ReviewRecommendationEditFragment.thematicFlowResultLauncher$lambda$1(ReviewRecommendationEditFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.thematicFlowResultLauncher = registerForActivityResult2;
        final ReviewRecommendationEditFragment reviewRecommendationEditFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$2;
                viewModel_delegate$lambda$2 = ReviewRecommendationEditFragment.viewModel_delegate$lambda$2(ReviewRecommendationEditFragment.this);
                return viewModel_delegate$lambda$2;
            }
        };
        final Function0<FragmentActivity> function02 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<RecommendationReviewViewModel>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final RecommendationReviewViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(RecommendationReviewViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.navArgs = new NavArgsLazy(Reflection.getOrCreateKotlinClass(ReviewRecommendationEditFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$special$$inlined$navArgs$1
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
        this.mBottomSheetObserver = new BottomSheetObserver(reviewRecommendationEditFragment);
        final ReviewRecommendationEditFragment reviewRecommendationEditFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier2 = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = reviewRecommendationEditFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier2, objArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void themeSelectionResultLauncher$lambda$0(ReviewRecommendationEditFragment reviewRecommendationEditFragment, ActivityResult result) {
        ArrayList<String> stringArrayListExtra;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getResultCode() == -1) {
            Intent data = result.getData();
            reviewRecommendationEditFragment.getViewModel().selectThemes((data == null || (stringArrayListExtra = data.getStringArrayListExtra(ThemeDetailsActivity.SELECTED_THEMES)) == null) ? CollectionsKt.emptyList() : stringArrayListExtra, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void thematicFlowResultLauncher$lambda$1(ReviewRecommendationEditFragment reviewRecommendationEditFragment, ActivityResult result) {
        Intent data;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getResultCode() == -1 && (data = result.getData()) != null && data.getBooleanExtra(ThematicsFlowActivity.FLOW_COMPLETED_KEY, false)) {
            reviewRecommendationEditFragment.navigateNext();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RecommendationReviewViewModel getViewModel() {
        return (RecommendationReviewViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$2(ReviewRecommendationEditFragment reviewRecommendationEditFragment) {
        Intrinsics.checkNotNull(reviewRecommendationEditFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.recommendationReview.ReviewRecommendationRoute>");
        return ParametersHolderKt.parametersOf(reviewRecommendationEditFragment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ReviewRecommendationEditFragmentArgs getNavArgs() {
        return (ReviewRecommendationEditFragmentArgs) this.navArgs.getValue();
    }

    private final AppRouter getMAppRouter() {
        return (AppRouter) this.mAppRouter.getValue();
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.AccountPortfolioRecommendation;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(requireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setToolbarTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15960getPortfolioRecommendationsTitleJxLJQgU(), new MfSParam[0]));
        getViewModel().getClickedThemeLiveData().observe(getViewLifecycleOwner(), new ReviewRecommendationEditFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$4;
                onViewCreated$lambda$4 = ReviewRecommendationEditFragment.onViewCreated$lambda$4(ReviewRecommendationEditFragment.this, (ClickedTheme) obj);
                return onViewCreated$lambda$4;
            }
        }));
        getViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new ReviewRecommendationEditFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$5;
                onViewCreated$lambda$5 = ReviewRecommendationEditFragment.onViewCreated$lambda$5(ReviewRecommendationEditFragment.this, (AppRoute.RouteTo) obj);
                return onViewCreated$lambda$5;
            }
        }));
        getViewModel().getShowBottomSheetLiveEvent().observe(getViewLifecycleOwner(), this.mBottomSheetObserver);
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(1457096113, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$25;
                onViewCreated$lambda$25 = ReviewRecommendationEditFragment.onViewCreated$lambda$25(ReviewRecommendationEditFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$25;
            }
        }));
        RecommendationReviewViewModel viewModel = getViewModel();
        String portfolioId = getNavArgs().getPortfolioId();
        Intrinsics.checkNotNullExpressionValue(portfolioId, "getPortfolioId(...)");
        viewModel.getPortfolioReviewRecommendations(portfolioId, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4(ReviewRecommendationEditFragment reviewRecommendationEditFragment, ClickedTheme clickedTheme) {
        ThemeDetailsActivity.INSTANCE.launchForResult(reviewRecommendationEditFragment.getContext(), reviewRecommendationEditFragment.themeSelectionResultLauncher, clickedTheme.getAvailableThemes(), clickedTheme.getSelectedThemes(), clickedTheme.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$5(ReviewRecommendationEditFragment reviewRecommendationEditFragment, AppRoute.RouteTo routeTo) {
        if (routeTo instanceof AppRoute.RouteToThematicFlow) {
            routeTo = new AppRoute.RouteToThematicFlow(reviewRecommendationEditFragment.thematicFlowResultLauncher, ((AppRoute.RouteToThematicFlow) routeTo).getPortfolioId());
        }
        AppRouter mAppRouter = reviewRecommendationEditFragment.getMAppRouter();
        Context context = reviewRecommendationEditFragment.getContext();
        Intrinsics.checkNotNull(routeTo);
        AppRouter.navigateTo$default(mAppRouter, context, routeTo, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$25(final ReviewRecommendationEditFragment reviewRecommendationEditFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C111@5618L29,112@5709L29,113@5768L98,117@5895L6697,117@5880L6712:ReviewRecommendationEditFragment.kt#87iuk4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1457096113, i, -1, "com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment.onViewCreated.<anonymous> (ReviewRecommendationEditFragment.kt:111)");
            }
            final State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(reviewRecommendationEditFragment.getViewModel().getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            final State collectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(reviewRecommendationEditFragment.getViewModel().getUiStateLoadingFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            ComposerKt.sourceInformationMarkerStart(composer, 110032563, "CC(remember):ReviewRecommendationEditFragment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean onViewCreated$lambda$25$lambda$9$lambda$8;
                        onViewCreated$lambda$25$lambda$9$lambda$8 = ReviewRecommendationEditFragment.onViewCreated$lambda$25$lambda$9$lambda$8(State.this);
                        return Boolean.valueOf(onViewCreated$lambda$25$lambda$9$lambda$8);
                    }
                });
                composer.updateRememberedValue(rememberedValue);
            }
            final State state = (State) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(2068494893, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$25$lambda$24;
                    onViewCreated$lambda$25$lambda$24 = ReviewRecommendationEditFragment.onViewCreated$lambda$25$lambda$24(ReviewRecommendationEditFragment.this, collectAsStateWithLifecycle, view, collectAsStateWithLifecycle2, state, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$25$lambda$24;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$25$lambda$9$lambda$8(State state) {
        return onViewCreated$lambda$25$lambda$7(state) instanceof LiveDataResult.Failure;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$25$lambda$24(final ReviewRecommendationEditFragment reviewRecommendationEditFragment, final State state, final View view, State state2, State state3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C118@5913L39:ReviewRecommendationEditFragment.kt#87iuk4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2068494893, i, -1, "com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment.onViewCreated.<anonymous>.<anonymous> (ReviewRecommendationEditFragment.kt:118)");
            }
            reviewRecommendationEditFragment.LoadingStateHandler(reviewRecommendationEditFragment, onViewCreated$lambda$25$lambda$7(state2), composer, 0);
            if (onViewCreated$lambda$25$lambda$10(state3)) {
                composer.startReplaceGroup(-1659293919);
                ComposerKt.sourceInformation(composer, "129@6560L83,121@6007L684");
                Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
                String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
                String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(composer, -746244512, "CC(remember):ReviewRecommendationEditFragment.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(reviewRecommendationEditFragment);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit onViewCreated$lambda$25$lambda$24$lambda$12$lambda$11;
                            onViewCreated$lambda$25$lambda$24$lambda$12$lambda$11 = ReviewRecommendationEditFragment.onViewCreated$lambda$25$lambda$24$lambda$12$lambda$11(ReviewRecommendationEditFragment.this);
                            return onViewCreated$lambda$25$lambda$24$lambda$12$lambda$11;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, m12700smithersCeaDx_A, m12700smithersCeaDx_A2, m12700smithersCeaDx_A3, (Function0) rememberedValue, 1, null), m1221padding3ABfNKs, 0, composer, EmptyStateData.Error.$stable, 4);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1658410450);
                ComposerKt.sourceInformation(composer, "137@6989L5571,133@6737L5823");
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                PaddingValues m1214PaddingValues0680j_4 = PaddingKt.m1214PaddingValues0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                Arrangement.HorizontalOrVertical horizontalOrVertical = m1080spacedBy0680j_4;
                ComposerKt.sourceInformationMarkerStart(composer, -746225296, "CC(remember):ReviewRecommendationEditFragment.kt#9igjgp");
                boolean changed = composer.changed(state) | composer.changedInstance(reviewRecommendationEditFragment) | composer.changedInstance(view);
                Object rememberedValue2 = composer.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit onViewCreated$lambda$25$lambda$24$lambda$23$lambda$22;
                            onViewCreated$lambda$25$lambda$24$lambda$23$lambda$22 = ReviewRecommendationEditFragment.onViewCreated$lambda$25$lambda$24$lambda$23$lambda$22(State.this, reviewRecommendationEditFragment, view, (LazyListScope) obj);
                            return onViewCreated$lambda$25$lambda$24$lambda$23$lambda$22;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LazyDslKt.LazyColumn(fillMaxSize$default, null, m1214PaddingValues0680j_4, false, horizontalOrVertical, null, null, false, null, (Function1) rememberedValue2, composer, 6, 490);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$25$lambda$24$lambda$12$lambda$11(ReviewRecommendationEditFragment reviewRecommendationEditFragment) {
        RecommendationReviewViewModel viewModel = reviewRecommendationEditFragment.getViewModel();
        String portfolioId = reviewRecommendationEditFragment.getNavArgs().getPortfolioId();
        Intrinsics.checkNotNullExpressionValue(portfolioId, "getPortfolioId(...)");
        viewModel.getPortfolioReviewRecommendations(portfolioId, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$25$lambda$24$lambda$23$lambda$22(State state, final ReviewRecommendationEditFragment reviewRecommendationEditFragment, final View view, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<RecommendationReviewUiState> onViewCreated$lambda$25$lambda$6 = onViewCreated$lambda$25$lambda$6(state);
        final ReviewRecommendationEditFragment$onViewCreated$lambda$25$lambda$24$lambda$23$lambda$22$$inlined$items$default$1 reviewRecommendationEditFragment$onViewCreated$lambda$25$lambda$24$lambda$23$lambda$22$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$onViewCreated$lambda$25$lambda$24$lambda$23$lambda$22$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(RecommendationReviewUiState recommendationReviewUiState) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((RecommendationReviewUiState) obj);
            }
        };
        LazyColumn.items(onViewCreated$lambda$25$lambda$6.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$onViewCreated$lambda$25$lambda$24$lambda$23$lambda$22$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(onViewCreated$lambda$25$lambda$6.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$onViewCreated$lambda$25$lambda$24$lambda$23$lambda$22$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                Composer composer2;
                Composer composer3 = composer;
                ComposerKt.sourceInformation(composer3, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer3.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer3.changed(i) ? 32 : 16;
                }
                if (!composer3.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer3.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final RecommendationReviewUiState recommendationReviewUiState = (RecommendationReviewUiState) onViewCreated$lambda$25$lambda$6.get(i);
                composer3.startReplaceGroup(36435887);
                ComposerKt.sourceInformation(composer3, "CN(data):ReviewRecommendationEditFragment.kt#87iuk4");
                if (recommendationReviewUiState instanceof RecommendationReviewUiState.CallToAction) {
                    composer3.startReplaceGroup(971004536);
                    ComposerKt.sourceInformation(composer3, "145@7453L36,140@7159L330");
                    Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
                    boolean enabled = ((RecommendationReviewUiState.CallToAction) recommendationReviewUiState).getEnabled();
                    ComposerKt.sourceInformationMarkerStart(composer3, 971013650, "CC(remember):ReviewRecommendationEditFragment.kt#9igjgp");
                    boolean changedInstance = composer3.changedInstance(reviewRecommendationEditFragment);
                    Object rememberedValue = composer3.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        final ReviewRecommendationEditFragment reviewRecommendationEditFragment2 = reviewRecommendationEditFragment;
                        rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$onViewCreated$3$1$2$1$1$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                RecommendationReviewViewModel viewModel;
                                viewModel = ReviewRecommendationEditFragment.this.getViewModel();
                                viewModel.onShowChangesSummary();
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    CallToActionKt.CallToAction(m1225paddingqDBjuR0$default, enabled, (Function0) rememberedValue, composer3, 0, 0);
                    composer3.endReplaceGroup();
                    composer2 = composer3;
                } else if (recommendationReviewUiState instanceof RecommendationReviewUiState.CurrentPortfolioSettings) {
                    composer3.startReplaceGroup(971017921);
                    ComposerKt.sourceInformation(composer3, "147@7582L179");
                    CurrentPortfolioSettingsKt.CurrentPortfolioSettings(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), (RecommendationReviewUiState.CurrentPortfolioSettings) recommendationReviewUiState, composer3, 6, 0);
                    composer3.endReplaceGroup();
                    composer2 = composer3;
                } else if (recommendationReviewUiState instanceof RecommendationReviewUiState.InvestmentAllocation) {
                    composer3.startReplaceGroup(971028025);
                    ComposerKt.sourceInformation(composer3, "155@8069L1263,170@9388L67,171@9490L67,152@7850L1707");
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    boolean activelyManagedChecked = ((RecommendationReviewUiState.InvestmentAllocation) recommendationReviewUiState).getActivelyManagedChecked();
                    ComposerKt.sourceInformationMarkerStart(composer3, 971034589, "CC(remember):ReviewRecommendationEditFragment.kt#9igjgp");
                    boolean changedInstance2 = composer3.changedInstance(view);
                    Object rememberedValue2 = composer3.rememberedValue();
                    if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        final View view2 = view;
                        rememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$onViewCreated$3$1$2$1$1$2$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                FragmentManager supportFragmentManager;
                                Context context = ((ComposeView) view2).getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
                                if (parentFragmentActivity == null || (supportFragmentManager = parentFragmentActivity.getSupportFragmentManager()) == null) {
                                    return;
                                }
                                Context context2 = ((ComposeView) view2).getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context2), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null).setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15921x2ccdc0f7(), new MfSParam[0])).setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15920xed297fdb(), new MfSParam[0]));
                                final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(supportFragmentManager), text, null, 2, null);
                                BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$onViewCreated$3$1$2$1$1$2$1$1$1$1$1
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view3) {
                                        BottomSheetDialog.this.dismiss();
                                    }
                                }, 4, null);
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue2);
                    }
                    Function0 function0 = (Function0) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerStart(composer3, 971075601, "CC(remember):ReviewRecommendationEditFragment.kt#9igjgp");
                    boolean changedInstance3 = composer3.changedInstance(reviewRecommendationEditFragment) | composer3.changed(recommendationReviewUiState);
                    Object rememberedValue3 = composer3.rememberedValue();
                    if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        final ReviewRecommendationEditFragment reviewRecommendationEditFragment3 = reviewRecommendationEditFragment;
                        rememberedValue3 = (Function1) new Function1<Boolean, Unit>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$onViewCreated$3$1$2$1$1$3$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                invoke(bool.booleanValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(boolean z) {
                                RecommendationReviewViewModel viewModel;
                                viewModel = ReviewRecommendationEditFragment.this.getViewModel();
                                viewModel.onChangeActivityManaged(!((RecommendationReviewUiState.InvestmentAllocation) recommendationReviewUiState).getActivelyManagedChecked());
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue3);
                    }
                    Function1 function1 = (Function1) rememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerStart(composer3, 971078865, "CC(remember):ReviewRecommendationEditFragment.kt#9igjgp");
                    boolean changedInstance4 = composer3.changedInstance(reviewRecommendationEditFragment) | composer3.changed(recommendationReviewUiState);
                    Object rememberedValue4 = composer3.rememberedValue();
                    if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        final ReviewRecommendationEditFragment reviewRecommendationEditFragment4 = reviewRecommendationEditFragment;
                        rememberedValue4 = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$onViewCreated$3$1$2$1$1$4$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                RecommendationReviewViewModel viewModel;
                                viewModel = ReviewRecommendationEditFragment.this.getViewModel();
                                viewModel.onChangeActivityManaged(!((RecommendationReviewUiState.InvestmentAllocation) recommendationReviewUiState).getActivelyManagedChecked());
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    InvestmentAllocationKt.InvestmentAllocation(fillMaxWidth$default, activelyManagedChecked, function0, function1, (Function0) rememberedValue4, composer, 6, 0);
                    Composer composer4 = composer;
                    composer4.endReplaceGroup();
                    composer2 = composer4;
                } else if (recommendationReviewUiState instanceof RecommendationReviewUiState.InvestmentStyle) {
                    composer3.startReplaceGroup(971083840);
                    ComposerKt.sourceInformation(composer3, "176@9812L39,173@9641L210");
                    Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    RecommendationReviewUiState.InvestmentStyle investmentStyle = (RecommendationReviewUiState.InvestmentStyle) recommendationReviewUiState;
                    ComposerKt.sourceInformationMarkerStart(composer3, 971089141, "CC(remember):ReviewRecommendationEditFragment.kt#9igjgp");
                    boolean changedInstance5 = composer3.changedInstance(reviewRecommendationEditFragment);
                    Object rememberedValue5 = composer3.rememberedValue();
                    if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        final ReviewRecommendationEditFragment reviewRecommendationEditFragment5 = reviewRecommendationEditFragment;
                        rememberedValue5 = (Function1) new Function1<InvestmentStyleEntity, Unit>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$onViewCreated$3$1$2$1$1$5$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(InvestmentStyleEntity investmentStyleEntity) {
                                invoke2(investmentStyleEntity);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(InvestmentStyleEntity it) {
                                RecommendationReviewViewModel viewModel;
                                Intrinsics.checkNotNullParameter(it, "it");
                                viewModel = ReviewRecommendationEditFragment.this.getViewModel();
                                viewModel.selectInvestmentStyle(it);
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    InvestmentStyleKt.InvestmentStyle(fillMaxWidth$default2, investmentStyle, (Function1) rememberedValue5, composer3, 6, 0);
                    composer3.endReplaceGroup();
                    composer2 = composer3;
                } else if (recommendationReviewUiState instanceof RecommendationReviewUiState.RiskLevel) {
                    composer3.startReplaceGroup(971094532);
                    ComposerKt.sourceInformation(composer3, "181@10111L1375,201@11543L38,178@9929L1686");
                    Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    RecommendationReviewUiState.RiskLevel riskLevel = (RecommendationReviewUiState.RiskLevel) recommendationReviewUiState;
                    ComposerKt.sourceInformationMarkerStart(composer3, 971100045, "CC(remember):ReviewRecommendationEditFragment.kt#9igjgp");
                    boolean changedInstance6 = composer3.changedInstance(view);
                    Object rememberedValue6 = composer3.rememberedValue();
                    if (changedInstance6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        final View view3 = view;
                        rememberedValue6 = (Function2) new Function2<String, String, Unit>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$onViewCreated$3$1$2$1$1$6$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                                invoke2(str, str2);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(String title, String description) {
                                FragmentManager supportFragmentManager;
                                Intrinsics.checkNotNullParameter(title, "title");
                                Intrinsics.checkNotNullParameter(description, "description");
                                Context context = ((ComposeView) view3).getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
                                if (parentFragmentActivity == null || (supportFragmentManager = parentFragmentActivity.getSupportFragmentManager()) == null) {
                                    return;
                                }
                                View view4 = view3;
                                final BottomSheetWrapContentDialog bottomSheetWrapContentDialog = new BottomSheetWrapContentDialog();
                                Context context2 = ((ComposeView) view4).getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                BottomSheetWrapContentContent bottomSheetWrapContentContent = new BottomSheetWrapContentContent(context2, null, 0, 6, null);
                                BottomSheetWrapContentContent.setUniconsIconWithRoundBG$default(bottomSheetWrapContentContent, HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null);
                                bottomSheetWrapContentContent.setHeader(title);
                                bottomSheetWrapContentContent.setText(description);
                                bottomSheetWrapContentContent.setButton(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, new View.OnClickListener() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$onViewCreated$3$1$2$1$1$6$1$1$1$1$1
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view5) {
                                        BottomSheetWrapContentDialog.this.dismiss();
                                    }
                                });
                                Unit unit = Unit.INSTANCE;
                                bottomSheetWrapContentDialog.show(supportFragmentManager, bottomSheetWrapContentContent);
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue6);
                    }
                    Function2 function2 = (Function2) rememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerStart(composer3, 971144532, "CC(remember):ReviewRecommendationEditFragment.kt#9igjgp");
                    boolean changedInstance7 = composer3.changedInstance(reviewRecommendationEditFragment);
                    Object rememberedValue7 = composer3.rememberedValue();
                    if (changedInstance7 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        final ReviewRecommendationEditFragment reviewRecommendationEditFragment6 = reviewRecommendationEditFragment;
                        rememberedValue7 = (Function1) new Function1<Integer, Unit>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$onViewCreated$3$1$2$1$1$7$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                                invoke(num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(int i4) {
                                RecommendationReviewViewModel viewModel;
                                viewModel = ReviewRecommendationEditFragment.this.getViewModel();
                                viewModel.selectPortfolioLevel(i4);
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    RiskLevelKt.RiskLevel(fillMaxWidth$default3, riskLevel, function2, (Function1) rememberedValue7, composer3, 6, 0);
                    Composer composer5 = composer3;
                    composer5.endReplaceGroup();
                    composer2 = composer5;
                } else if (recommendationReviewUiState instanceof RecommendationReviewUiState.Themes) {
                    composer3.startReplaceGroup(971149359);
                    ComposerKt.sourceInformation(composer3, "204@11690L161");
                    ThemesKt.Themes(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), (RecommendationReviewUiState.Themes) recommendationReviewUiState, composer3, 6, 0);
                    composer3.endReplaceGroup();
                    composer2 = composer3;
                } else if (recommendationReviewUiState instanceof RecommendationReviewUiState.TimeHorizon) {
                    composer3.startReplaceGroup(971157121);
                    ComposerKt.sourceInformation(composer3, "212@12098L44,209@11931L211");
                    Modifier fillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    RecommendationReviewUiState.TimeHorizon timeHorizon = (RecommendationReviewUiState.TimeHorizon) recommendationReviewUiState;
                    ComposerKt.sourceInformationMarkerStart(composer3, 971162298, "CC(remember):ReviewRecommendationEditFragment.kt#9igjgp");
                    boolean changedInstance8 = composer3.changedInstance(reviewRecommendationEditFragment);
                    Object rememberedValue8 = composer3.rememberedValue();
                    if (changedInstance8 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        final ReviewRecommendationEditFragment reviewRecommendationEditFragment7 = reviewRecommendationEditFragment;
                        rememberedValue8 = (Function1) new Function1<TimeHorizonEntity, Unit>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$onViewCreated$3$1$2$1$1$8$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TimeHorizonEntity timeHorizonEntity) {
                                invoke2(timeHorizonEntity);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TimeHorizonEntity it) {
                                RecommendationReviewViewModel viewModel;
                                Intrinsics.checkNotNullParameter(it, "it");
                                viewModel = ReviewRecommendationEditFragment.this.getViewModel();
                                viewModel.selectPortfolioTimeHorizon(it);
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    TimeHorizonKt.TimeHorizon(fillMaxWidth$default4, timeHorizon, (Function1) rememberedValue8, composer3, 6, 0);
                    composer3.endReplaceGroup();
                    composer2 = composer3;
                } else {
                    if (!(recommendationReviewUiState instanceof RecommendationReviewUiState.UnsuitableRecommendations)) {
                        composer3.startReplaceGroup(971006676);
                        composer3.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer3.startReplaceGroup(971166916);
                    ComposerKt.sourceInformation(composer3, "214@12236L246");
                    UnsuitableRecommendationsKt.UnsuitableRecommendations(PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null), composer3, 0, 0);
                    composer3.endReplaceGroup();
                    composer2 = composer3;
                }
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    private final void navigateNext() {
        RecommendationReviewViewModel viewModel = getViewModel();
        String portfolioId = getNavArgs().getPortfolioId();
        Intrinsics.checkNotNullExpressionValue(portfolioId, "getPortfolioId(...)");
        viewModel.onSuccess(portfolioId);
    }

    private final void LoadingStateHandler(final MfAbsFragment mfAbsFragment, final LiveDataResult<?> liveDataResult, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScope;
        Function2<? super Composer, ? super Integer, Unit> function2;
        boolean z;
        Composer startRestartGroup = composer.startRestartGroup(1039257493);
        ComposerKt.sourceInformation(startRestartGroup, "C(LoadingStateHandler)N(fragment,result)241@13110L54,241@13084L80:ReviewRecommendationEditFragment.kt#87iuk4");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(mfAbsFragment) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(liveDataResult) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1039257493, i2, -1, "com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment.LoadingStateHandler (ReviewRecommendationEditFragment.kt:234)");
            }
            if (liveDataResult instanceof LiveDataResult.Loading) {
                z = ((LiveDataResult.Loading) liveDataResult).getLoading();
            } else {
                if (!(liveDataResult instanceof LiveDataResult.Failure)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScope = startRestartGroup.endRestartGroup();
                    if (scopeUpdateScope != null) {
                        function2 = new Function2() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit LoadingStateHandler$lambda$26;
                                LoadingStateHandler$lambda$26 = ReviewRecommendationEditFragment.LoadingStateHandler$lambda$26(ReviewRecommendationEditFragment.this, mfAbsFragment, liveDataResult, i, (Composer) obj, ((Integer) obj2).intValue());
                                return LoadingStateHandler$lambda$26;
                            }
                        };
                        scopeUpdateScope.updateScope(function2);
                    }
                    return;
                }
                z = false;
            }
            Boolean valueOf = Boolean.valueOf(z);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2000918997, "CC(remember):ReviewRecommendationEditFragment.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(mfAbsFragment) | startRestartGroup.changed(z);
            ReviewRecommendationEditFragment$LoadingStateHandler$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new ReviewRecommendationEditFragment$LoadingStateHandler$1$1(mfAbsFragment, z, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScope = startRestartGroup.endRestartGroup();
        if (scopeUpdateScope != null) {
            function2 = new Function2() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationEditFragment$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit LoadingStateHandler$lambda$28;
                    LoadingStateHandler$lambda$28 = ReviewRecommendationEditFragment.LoadingStateHandler$lambda$28(ReviewRecommendationEditFragment.this, mfAbsFragment, liveDataResult, i, (Composer) obj, ((Integer) obj2).intValue());
                    return LoadingStateHandler$lambda$28;
                }
            };
            scopeUpdateScope.updateScope(function2);
        }
    }

    private static final List<RecommendationReviewUiState> onViewCreated$lambda$25$lambda$6(State<? extends List<? extends RecommendationReviewUiState>> state) {
        return (List) state.getValue();
    }

    private static final LiveDataResult<Unit> onViewCreated$lambda$25$lambda$7(State<? extends LiveDataResult<Unit>> state) {
        return state.getValue();
    }

    private static final boolean onViewCreated$lambda$25$lambda$10(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
