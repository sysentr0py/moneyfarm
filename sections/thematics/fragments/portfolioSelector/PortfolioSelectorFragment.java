package com.moneyfarm.sections.thematics.fragments.portfolioSelector;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.ViewUtilsKt;
import com.moneyfarm.databinding.ScreenThematicsPortfolioStepBinding;
import com.moneyfarm.databinding.UiComponentPortfolioSelectorCreateBinding;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.thematics.fragments.AbsThematicsFragment;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.InfoSmallCard;
import io.sentry.rrweb.RRWebVideoEvent;
import io.supercharge.shimmerlayout.ShimmerLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: PortfolioSelectorFragment.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u001a\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010$\u001a\u00020\"H\u0002J\u0010\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020'H\u0002R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorFragment;", "Lcom/moneyfarm/sections/thematics/fragments/AbsThematicsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "binding", "Lcom/moneyfarm/databinding/ScreenThematicsPortfolioStepBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenThematicsPortfolioStepBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenThematicsPortfolioStepBinding;)V", "portfolioSelectorAdapter", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorAdapter;", "mViewModel", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorViewModel;", "getMViewModel", "()Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initSkeleton", "showLoading", "show", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioSelectorFragment extends AbsThematicsFragment {
    public static final int $stable = 8;
    public ScreenThematicsPortfolioStepBinding binding;

    /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
    private final Lazy mAppRouter;

    /* renamed from: mViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mViewModel;
    private final PortfolioSelectorAdapter portfolioSelectorAdapter = new PortfolioSelectorAdapter();

    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioSelectorFragment() {
        final PortfolioSelectorFragment portfolioSelectorFragment = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PortfolioSelectorViewModel>() { // from class: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorFragment$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final PortfolioSelectorViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(PortfolioSelectorViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        final PortfolioSelectorFragment portfolioSelectorFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr = 0 == true ? 1 : 0;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = portfolioSelectorFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), objArr, objArr2);
            }
        });
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    public final ScreenThematicsPortfolioStepBinding getBinding() {
        ScreenThematicsPortfolioStepBinding screenThematicsPortfolioStepBinding = this.binding;
        if (screenThematicsPortfolioStepBinding != null) {
            return screenThematicsPortfolioStepBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(ScreenThematicsPortfolioStepBinding screenThematicsPortfolioStepBinding) {
        Intrinsics.checkNotNullParameter(screenThematicsPortfolioStepBinding, "<set-?>");
        this.binding = screenThematicsPortfolioStepBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PortfolioSelectorViewModel getMViewModel() {
        return (PortfolioSelectorViewModel) this.mViewModel.getValue();
    }

    private final AppRouter getMAppRouter() {
        return (AppRouter) this.mAppRouter.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenThematicsPortfolioStepBinding inflate = ScreenThematicsPortfolioStepBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setBinding(inflate);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setToolbarTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17421getThematicsPageSelectPortfolioHeaderTitleJxLJQgU(), new MfSParam[0]));
        ScreenThematicsPortfolioStepBinding binding = getBinding();
        HeaderSimpleMarkdown headerSimpleMarkdown = binding.header;
        HeaderSimpleMarkdown headerSimpleMarkdown2 = headerSimpleMarkdown;
        HeaderBaseMarkdown.setTitle$default(headerSimpleMarkdown2, getMViewModel().getHeaderTitle(), 0, 2, null);
        HeaderBaseMarkdown.setMarkdown$default(headerSimpleMarkdown2, getMViewModel().getHeaderMarkdown(), 0, null, 6, null);
        Intrinsics.checkNotNull(headerSimpleMarkdown);
        setupMargins(headerSimpleMarkdown);
        binding.pager.setAdapter(this.portfolioSelectorAdapter);
        new TabLayoutMediator(binding.pagerIndicator, binding.pager, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorFragment$$ExternalSyntheticLambda0
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                Intrinsics.checkNotNullParameter(tab, "<unused var>");
            }
        }).attach();
        UiComponentPortfolioSelectorCreateBinding uiComponentPortfolioSelectorCreateBinding = binding.createPortfolioCard;
        uiComponentPortfolioSelectorCreateBinding.title.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17424getThematicsPageSelectPortfolioNewPortfolioTitleJxLJQgU(), new MfSParam[0]));
        uiComponentPortfolioSelectorCreateBinding.subtitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17422getThematicsPageSelectPortfolioNewPortfolioContentJxLJQgU(), new MfSParam[0]));
        ButtonSimple.setText$default(uiComponentPortfolioSelectorCreateBinding.cta, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17423getThematicsPageSelectPortfolioNewPortfolioCtaCreateJxLJQgU(), new MfSParam[0]), false, 2, null);
        uiComponentPortfolioSelectorCreateBinding.cta.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PortfolioSelectorFragment.onViewCreated$lambda$7$lambda$3$lambda$2(PortfolioSelectorFragment.this, view2);
            }
        });
        InfoSmallCard infoSmallCard = binding.createAnotherPortfofolioCard;
        infoSmallCard.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17424getThematicsPageSelectPortfolioNewPortfolioTitleJxLJQgU(), new MfSParam[0]));
        infoSmallCard.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17422getThematicsPageSelectPortfolioNewPortfolioContentJxLJQgU(), new MfSParam[0]));
        InfoSmallCard.setLinkCTA$default(infoSmallCard, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17423getThematicsPageSelectPortfolioNewPortfolioCtaCreateJxLJQgU(), new MfSParam[0]), null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PortfolioSelectorFragment.onViewCreated$lambda$7$lambda$5$lambda$4(PortfolioSelectorFragment.this, view2);
            }
        }, 6, null);
        infoSmallCard.setIllustration(R.drawable.illustration_thematics_plant);
        infoSmallCard.setStyle(InfoSmallCard.Style.Tertiary);
        binding.errorState.onRetry(new Function0() { // from class: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onViewCreated$lambda$7$lambda$6;
                onViewCreated$lambda$7$lambda$6 = PortfolioSelectorFragment.onViewCreated$lambda$7$lambda$6(PortfolioSelectorFragment.this);
                return onViewCreated$lambda$7$lambda$6;
            }
        });
        initSkeleton();
        PortfolioSelectorFragment portfolioSelectorFragment = this;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(portfolioSelectorFragment), null, null, new PortfolioSelectorFragment$onViewCreated$2(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(portfolioSelectorFragment), null, null, new PortfolioSelectorFragment$onViewCreated$3(this, null), 3, null);
        LiveEvent<PortfolioSelectorViewModel.RoutingWrapper> routeTo = getMViewModel().getRouteTo();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        routeTo.observe(viewLifecycleOwner, new PortfolioSelectorFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$8;
                onViewCreated$lambda$8 = PortfolioSelectorFragment.onViewCreated$lambda$8(PortfolioSelectorFragment.this, (PortfolioSelectorViewModel.RoutingWrapper) obj);
                return onViewCreated$lambda$8;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$7$lambda$3$lambda$2(PortfolioSelectorFragment portfolioSelectorFragment, View view) {
        portfolioSelectorFragment.getMViewModel().navigateToExplore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$7$lambda$5$lambda$4(PortfolioSelectorFragment portfolioSelectorFragment, View view) {
        portfolioSelectorFragment.getMViewModel().navigateToExplore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7$lambda$6(PortfolioSelectorFragment portfolioSelectorFragment) {
        PortfolioSelectorViewModel mViewModel = portfolioSelectorFragment.getMViewModel();
        List<String> lastSatellites = portfolioSelectorFragment.getMViewModel().getLastSatellites();
        if (lastSatellites == null) {
            lastSatellites = CollectionsKt.emptyList();
        }
        PortfolioConstraintAmountRange thematicThreshold = portfolioSelectorFragment.getThematicFlowViewModel().getFlowState().getValue().getThematicThreshold();
        Bundle arguments = portfolioSelectorFragment.getArguments();
        mViewModel.fetchPortfolios(lastSatellites, thematicThreshold, true, arguments != null ? arguments.getString("portfolio_id") : null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$8(PortfolioSelectorFragment portfolioSelectorFragment, PortfolioSelectorViewModel.RoutingWrapper result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof PortfolioSelectorViewModel.RoutingWrapper.FlowRouting) {
            portfolioSelectorFragment.getThematicFlowViewModel().dispatch(((PortfolioSelectorViewModel.RoutingWrapper.FlowRouting) result).getRoute());
        } else {
            if (!(result instanceof PortfolioSelectorViewModel.RoutingWrapper.AppRouting)) {
                throw new NoWhenBranchMatchedException();
            }
            AppRouter.navigateTo$default(portfolioSelectorFragment.getMAppRouter(), portfolioSelectorFragment.getActivity(), ((PortfolioSelectorViewModel.RoutingWrapper.AppRouting) result).getRoute(), false, 4, null);
        }
        return Unit.INSTANCE;
    }

    private final void initSkeleton() {
        ShimmerLayout skeletonContainerView = getBinding().skeleton.card1.skeletonContainerView;
        Intrinsics.checkNotNullExpressionValue(skeletonContainerView, "skeletonContainerView");
        ViewUtilsKt.applyShimmerEffect(skeletonContainerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoading(boolean show) {
        if (show) {
            getBinding().skeleton.card1.skeletonContainerView.startShimmerAnimation();
        } else {
            getBinding().skeleton.card1.skeletonContainerView.stopShimmerAnimation();
        }
        FrameLayout root = getBinding().skeleton.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(show ? 0 : 8);
    }
}
