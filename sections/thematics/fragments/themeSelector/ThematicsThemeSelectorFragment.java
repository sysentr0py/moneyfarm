package com.moneyfarm.sections.thematics.fragments.themeSelector;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.core.utils.ViewUtilsKt;
import com.moneyfarm.databinding.ScreenThematicsThemesStepBinding;
import com.moneyfarm.databinding.ThemeSelectorSkeletonBinding;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.thematics.ThemeDetailsActivity;
import com.moneyfarm.sections.thematics.flow.ThematicsAction;
import com.moneyfarm.sections.thematics.flow.ThematicsFlowViewModel;
import com.moneyfarm.sections.thematics.fragments.AbsThematicsFragment;
import com.moneyfarm.sections.thematics.models.ClickedTheme;
import com.moneyfarm.sections.thematics.models.Theme;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.StickyCTAs;
import io.sentry.rrweb.RRWebVideoEvent;
import io.supercharge.shimmerlayout.ShimmerLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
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

/* compiled from: ThematicsThemeSelectorFragment.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0016J$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010#\u001a\u00020!H\u0002J\u0010\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/themeSelector/ThematicsThemeSelectorFragment;", "Lcom/moneyfarm/sections/thematics/fragments/AbsThematicsFragment;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/ScreenThematicsThemesStepBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenThematicsThemesStepBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenThematicsThemesStepBinding;)V", "mViewModel", "Lcom/moneyfarm/sections/thematics/fragments/themeSelector/ThemeSelectorViewModel;", "getMViewModel", "()Lcom/moneyfarm/sections/thematics/fragments/themeSelector/ThemeSelectorViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "themeSelectorAdapter", "Lcom/moneyfarm/sections/thematics/fragments/themeSelector/ThemeSelectorAdapter;", "themeSelectionResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initSkeleton", "showLoading", "show", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsThemeSelectorFragment extends AbsThematicsFragment {
    public static final int $stable = 8;
    public ScreenThematicsThemesStepBinding binding;

    /* renamed from: mViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mViewModel;
    private final ActivityResultLauncher<Intent> themeSelectionResultLauncher;
    private final ThemeSelectorAdapter themeSelectorAdapter;

    public ThematicsThemeSelectorFragment() {
        final ThematicsThemeSelectorFragment thematicsThemeSelectorFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.thematics.fragments.themeSelector.ThematicsThemeSelectorFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ThemeSelectorViewModel>() { // from class: com.moneyfarm.sections.thematics.fragments.themeSelector.ThematicsThemeSelectorFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.thematics.fragments.themeSelector.ThemeSelectorViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ThemeSelectorViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function0;
                Function0 function05 = function02;
                Function0 function06 = function03;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ThemeSelectorViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.themeSelectorAdapter = new ThemeSelectorAdapter();
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.thematics.fragments.themeSelector.ThematicsThemeSelectorFragment$$ExternalSyntheticLambda0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ThematicsThemeSelectorFragment.themeSelectionResultLauncher$lambda$0(ThematicsThemeSelectorFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.themeSelectionResultLauncher = registerForActivityResult;
    }

    public final ScreenThematicsThemesStepBinding getBinding() {
        ScreenThematicsThemesStepBinding screenThematicsThemesStepBinding = this.binding;
        if (screenThematicsThemesStepBinding != null) {
            return screenThematicsThemesStepBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(ScreenThematicsThemesStepBinding screenThematicsThemesStepBinding) {
        Intrinsics.checkNotNullParameter(screenThematicsThemesStepBinding, "<set-?>");
        this.binding = screenThematicsThemesStepBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ThemeSelectorViewModel getMViewModel() {
        return (ThemeSelectorViewModel) this.mViewModel.getValue();
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void themeSelectionResultLauncher$lambda$0(ThematicsThemeSelectorFragment thematicsThemeSelectorFragment, ActivityResult result) {
        ArrayList<String> stringArrayListExtra;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getResultCode() == -1) {
            Intent data = result.getData();
            thematicsThemeSelectorFragment.getMViewModel().selectThemes((data == null || (stringArrayListExtra = data.getStringArrayListExtra(ThemeDetailsActivity.SELECTED_THEMES)) == null) ? CollectionsKt.emptyList() : stringArrayListExtra);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenThematicsThemesStepBinding inflate = ScreenThematicsThemesStepBinding.inflate(inflater, container, false);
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
        initSkeleton();
        getMViewModel().fetchThemes();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new ThematicsThemeSelectorFragment$onViewCreated$1(this, null), 3, null);
        getMViewModel().getClickedThemeLiveData().observe(getViewLifecycleOwner(), new ThematicsThemeSelectorFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.thematics.fragments.themeSelector.ThematicsThemeSelectorFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$2;
                onViewCreated$lambda$2 = ThematicsThemeSelectorFragment.onViewCreated$lambda$2(ThematicsThemeSelectorFragment.this, (ClickedTheme) obj);
                return onViewCreated$lambda$2;
            }
        }));
        ScreenThematicsThemesStepBinding binding = getBinding();
        StickyCTAs.setupComponent$default(binding.stickyCTAs, new StickyCTAs.StickyCtaModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17432getThematicsPageSelectThemesCtaNextJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.themeSelector.ThematicsThemeSelectorFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ThematicsThemeSelectorFragment.onViewCreated$lambda$8$lambda$4(ThematicsThemeSelectorFragment.this, view2);
            }
        }), null, StickyCTAs.BackgroundStyle.TRANSPARENT, 2, null);
        HeaderSimpleMarkdown headerSimpleMarkdown = binding.header;
        HeaderSimpleMarkdown headerSimpleMarkdown2 = headerSimpleMarkdown;
        HeaderBaseMarkdown.setTitle$default(headerSimpleMarkdown2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17434getThematicsPageSelectThemesHeaderTitleJxLJQgU(), new MfSParam[0]), 0, 2, null);
        HeaderBaseMarkdown.setMarkdown$default(headerSimpleMarkdown2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17433getThematicsPageSelectThemesHeaderSubtitleJxLJQgU(), new MfSParam[0]), 0, null, 6, null);
        Intrinsics.checkNotNull(headerSimpleMarkdown);
        setupMargins(headerSimpleMarkdown);
        RecyclerView recyclerView = binding.rvThemes;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(this.themeSelectorAdapter);
        recyclerView.addItemDecoration(new ViewUtils.SpaceItemDecoration(12, 1));
        binding.errorState.onRetry(new Function0() { // from class: com.moneyfarm.sections.thematics.fragments.themeSelector.ThematicsThemeSelectorFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onViewCreated$lambda$8$lambda$7;
                onViewCreated$lambda$8$lambda$7 = ThematicsThemeSelectorFragment.onViewCreated$lambda$8$lambda$7(ThematicsThemeSelectorFragment.this);
                return onViewCreated$lambda$8$lambda$7;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(ThematicsThemeSelectorFragment thematicsThemeSelectorFragment, ClickedTheme clickedTheme) {
        if (clickedTheme != null) {
            ThemeDetailsActivity.INSTANCE.launchForResult(thematicsThemeSelectorFragment.getContext(), thematicsThemeSelectorFragment.themeSelectionResultLauncher, clickedTheme.getAvailableThemes(), clickedTheme.getSelectedThemes(), clickedTheme.getId());
            thematicsThemeSelectorFragment.getMViewModel().getClickedThemeLiveData().setValue(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$8$lambda$4(ThematicsThemeSelectorFragment thematicsThemeSelectorFragment, View view) {
        PortfolioConstraintAmountRange thematicThreshold = thematicsThemeSelectorFragment.getMViewModel().getThematicThreshold();
        if (thematicThreshold != null) {
            thematicsThemeSelectorFragment.getMViewModel().trackThemesSelectionEvent();
            ThematicsFlowViewModel thematicFlowViewModel = thematicsThemeSelectorFragment.getThematicFlowViewModel();
            List<Theme> m20948getSelectedThemes = thematicsThemeSelectorFragment.getMViewModel().m20948getSelectedThemes();
            Bundle arguments = thematicsThemeSelectorFragment.getArguments();
            thematicFlowViewModel.dispatch(new ThematicsAction.ConfirmThemes(m20948getSelectedThemes, arguments != null ? arguments.getString("portfolio_id") : null, thematicThreshold));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$8$lambda$7(ThematicsThemeSelectorFragment thematicsThemeSelectorFragment) {
        thematicsThemeSelectorFragment.getMViewModel().fetchThemes();
        return Unit.INSTANCE;
    }

    private final void initSkeleton() {
        ThemeSelectorSkeletonBinding themeSelectorSkeletonBinding = getBinding().skeleton;
        ShimmerLayout skeletonContainerView = themeSelectorSkeletonBinding.card1.skeletonContainerView;
        Intrinsics.checkNotNullExpressionValue(skeletonContainerView, "skeletonContainerView");
        ViewUtilsKt.applyShimmerEffect(skeletonContainerView);
        ShimmerLayout skeletonContainerView2 = themeSelectorSkeletonBinding.card2.skeletonContainerView;
        Intrinsics.checkNotNullExpressionValue(skeletonContainerView2, "skeletonContainerView");
        ViewUtilsKt.applyShimmerEffect(skeletonContainerView2);
        ShimmerLayout skeletonContainerView3 = themeSelectorSkeletonBinding.card3.skeletonContainerView;
        Intrinsics.checkNotNullExpressionValue(skeletonContainerView3, "skeletonContainerView");
        ViewUtilsKt.applyShimmerEffect(skeletonContainerView3);
        ShimmerLayout skeletonContainerView4 = themeSelectorSkeletonBinding.card4.skeletonContainerView;
        Intrinsics.checkNotNullExpressionValue(skeletonContainerView4, "skeletonContainerView");
        ViewUtilsKt.applyShimmerEffect(skeletonContainerView4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoading(boolean show) {
        if (show) {
            ThemeSelectorSkeletonBinding themeSelectorSkeletonBinding = getBinding().skeleton;
            themeSelectorSkeletonBinding.card1.skeletonContainerView.startShimmerAnimation();
            themeSelectorSkeletonBinding.card2.skeletonContainerView.startShimmerAnimation();
            themeSelectorSkeletonBinding.card3.skeletonContainerView.startShimmerAnimation();
            themeSelectorSkeletonBinding.card4.skeletonContainerView.startShimmerAnimation();
        } else {
            ThemeSelectorSkeletonBinding themeSelectorSkeletonBinding2 = getBinding().skeleton;
            themeSelectorSkeletonBinding2.card1.skeletonContainerView.stopShimmerAnimation();
            themeSelectorSkeletonBinding2.card2.skeletonContainerView.stopShimmerAnimation();
            themeSelectorSkeletonBinding2.card3.skeletonContainerView.stopShimmerAnimation();
            themeSelectorSkeletonBinding2.card4.skeletonContainerView.stopShimmerAnimation();
        }
        ConstraintLayout root = getBinding().skeleton.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(show ? 0 : 8);
    }
}
