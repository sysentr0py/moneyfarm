package com.moneyfarm.sections.certificates.detail;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenGsProductDetailBinding;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.certificates.AbsGsProductFragment;
import com.moneyfarm.sections.certificates.detail.ProductDetailViewModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailInfoViewHolderModel;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.ui.StickyCTAs;
import com.moneyfarm.ui.common.BottomSheetObserver;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ProductDetailFragment.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020 2\u0006\u0010#\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020 H\u0002R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/ProductDetailFragment;", "Lcom/moneyfarm/sections/certificates/AbsGsProductFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "showContactUsIcon", "", "getShowContactUsIcon", "()Z", "binding", "Lcom/moneyfarm/databinding/ScreenGsProductDetailBinding;", "viewModel", "Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "mAdapter", "Lcom/moneyfarm/sections/certificates/detail/ProductDetailAdapter;", "getMAdapter", "()Lcom/moneyfarm/sections/certificates/detail/ProductDetailAdapter;", "mAdapter$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "updateCtaUI", "state", "Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState;", "updateInfoBar", "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailInfoViewHolderModel;", "initUI", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductDetailFragment extends AbsGsProductFragment {
    public static final int $stable = 8;
    private ScreenGsProductDetailBinding binding;

    /* renamed from: mAdapter$delegate, reason: from kotlin metadata */
    private final Lazy mAdapter;
    private final boolean showContactUsIcon = true;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public ProductDetailFragment() {
        final ProductDetailFragment productDetailFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.certificates.detail.ProductDetailFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = ProductDetailFragment.viewModel_delegate$lambda$0(ProductDetailFragment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.certificates.detail.ProductDetailFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ProductDetailViewModel>() { // from class: com.moneyfarm.sections.certificates.detail.ProductDetailFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.certificates.detail.ProductDetailViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ProductDetailViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ProductDetailViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.mAdapter = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.certificates.detail.ProductDetailFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ProductDetailAdapter mAdapter_delegate$lambda$1;
                mAdapter_delegate$lambda$1 = ProductDetailFragment.mAdapter_delegate$lambda$1(ProductDetailFragment.this);
                return mAdapter_delegate$lambda$1;
            }
        });
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // com.moneyfarm.sections.certificates.AbsGsProductFragment
    public boolean getShowContactUsIcon() {
        return this.showContactUsIcon;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductDetailViewModel getViewModel() {
        return (ProductDetailViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(ProductDetailFragment productDetailFragment) {
        Bundle arguments = productDetailFragment.getArguments();
        Intrinsics.checkNotNull(productDetailFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.certificates.GsRoute>");
        return ParametersHolderKt.parametersOf(arguments, productDetailFragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductDetailAdapter getMAdapter() {
        return (ProductDetailAdapter) this.mAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductDetailAdapter mAdapter_delegate$lambda$1(ProductDetailFragment productDetailFragment) {
        return new ProductDetailAdapter(productDetailFragment.getViewModel());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenGsProductDetailBinding inflate = ScreenGsProductDetailBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNull(inflate);
        this.binding = inflate;
        ConstraintLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.moneyfarm.sections.certificates.AbsGsProductFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initUI();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ProductDetailFragment$onViewCreated$1(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new ProductDetailFragment$onViewCreated$2(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), null, null, new ProductDetailFragment$onViewCreated$3(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner4), null, null, new ProductDetailFragment$onViewCreated$4(this, null), 3, null);
        getViewModel().getShowBottomSheetLiveEvent().observe(getViewLifecycleOwner(), new BottomSheetObserver(this));
        getViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new ProductDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.certificates.detail.ProductDetailFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$3;
                onViewCreated$lambda$3 = ProductDetailFragment.onViewCreated$lambda$3(ProductDetailFragment.this, (AppRoute.RouteTo) obj);
                return onViewCreated$lambda$3;
            }
        }));
        getViewModel().loadProductDetail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(ProductDetailFragment productDetailFragment, AppRoute.RouteTo routeTo) {
        AppRouter appRouter = productDetailFragment.getAppRouter();
        Context requireContext = productDetailFragment.requireContext();
        Intrinsics.checkNotNull(routeTo);
        AppRouter.navigateTo$default(appRouter, requireContext, routeTo, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCtaUI(ProductDetailViewModel.UiCommonState state) {
        String m16101getProductDetailGsCtaContinueApplicationJxLJQgU;
        View.OnClickListener onClickListener;
        String str;
        View.OnClickListener onClickListener2;
        final ProductDetailViewModel.UiCommonState.CtaAction action = state.getAction();
        ScreenGsProductDetailBinding screenGsProductDetailBinding = null;
        if (action != null) {
            setLoading(state.isLoading());
            if (Intrinsics.areEqual(action, ProductDetailViewModel.UiCommonState.CtaAction.CreatePortfolio.INSTANCE)) {
                str = MfSSmithersKey.INSTANCE.m16102getProductDetailGsCtaCreatePortfolioJxLJQgU();
                onClickListener2 = new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.detail.ProductDetailFragment$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ProductDetailFragment.updateCtaUI$lambda$8$lambda$4(ProductDetailFragment.this, view);
                    }
                };
            } else {
                if (action instanceof ProductDetailViewModel.UiCommonState.CtaAction.Purchase) {
                    m16101getProductDetailGsCtaContinueApplicationJxLJQgU = MfSSmithersKey.INSTANCE.m16100getProductDetailGsCtaBuyJxLJQgU();
                    onClickListener = new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.detail.ProductDetailFragment$$ExternalSyntheticLambda4
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ProductDetailFragment.updateCtaUI$lambda$8$lambda$5(ProductDetailFragment.this, action, view);
                        }
                    };
                } else {
                    if (!(action instanceof ProductDetailViewModel.UiCommonState.CtaAction.ResumePortfolioApplication)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m16101getProductDetailGsCtaContinueApplicationJxLJQgU = MfSSmithersKey.INSTANCE.m16101getProductDetailGsCtaContinueApplicationJxLJQgU();
                    onClickListener = new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.detail.ProductDetailFragment$$ExternalSyntheticLambda5
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ProductDetailFragment.updateCtaUI$lambda$8$lambda$6(ProductDetailFragment.this, action, view);
                        }
                    };
                }
                str = m16101getProductDetailGsCtaContinueApplicationJxLJQgU;
                onClickListener2 = onClickListener;
            }
            ScreenGsProductDetailBinding screenGsProductDetailBinding2 = this.binding;
            if (screenGsProductDetailBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenGsProductDetailBinding = screenGsProductDetailBinding2;
            }
            StickyCTAs stickyCTAs = screenGsProductDetailBinding.productDetailBuyCtaContainer;
            stickyCTAs.enableComponent(state.isPurchaseButtonEnabled());
            StickyCTAs.setupComponent$default(stickyCTAs, new StickyCTAs.StickyCtaModel(isNotAttached.m4toTextrcJrKQc(str, new MfSParam[0]), onClickListener2), null, null, 6, null);
            Intrinsics.checkNotNull(stickyCTAs);
            stickyCTAs.setVisibility(0);
            return;
        }
        ScreenGsProductDetailBinding screenGsProductDetailBinding3 = this.binding;
        if (screenGsProductDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenGsProductDetailBinding = screenGsProductDetailBinding3;
        }
        StickyCTAs productDetailBuyCtaContainer = screenGsProductDetailBinding.productDetailBuyCtaContainer;
        Intrinsics.checkNotNullExpressionValue(productDetailBuyCtaContainer, "productDetailBuyCtaContainer");
        productDetailBuyCtaContainer.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateCtaUI$lambda$8$lambda$4(ProductDetailFragment productDetailFragment, View view) {
        AppRouter.navigateTo$default(productDetailFragment.getAppRouter(), view.getContext(), new AppRoute.RouteToNewProductIntroPage(ProductIntroType.GIA_ADVICE_AND_EXECUTION, AppRoute.RouteToNewProductIntroPage.LaunchMode.SkipToName, null, null, 12, null), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateCtaUI$lambda$8$lambda$5(ProductDetailFragment productDetailFragment, ProductDetailViewModel.UiCommonState.CtaAction ctaAction, View view) {
        productDetailFragment.getViewModel().onClickBuy((ProductDetailViewModel.UiCommonState.CtaAction.Purchase) ctaAction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateCtaUI$lambda$8$lambda$6(ProductDetailFragment productDetailFragment, ProductDetailViewModel.UiCommonState.CtaAction ctaAction, View view) {
        AppRouter.navigateTo$default(productDetailFragment.getAppRouter(), view.getContext(), new AppRoute.RouteToOnBoardingCallback("?applicationId=" + ((ProductDetailViewModel.UiCommonState.CtaAction.ResumePortfolioApplication) ctaAction).m18439unboximpl()), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateInfoBar(ProductDetailInfoViewHolderModel state) {
        ScreenGsProductDetailBinding screenGsProductDetailBinding = this.binding;
        if (screenGsProductDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenGsProductDetailBinding = null;
        }
        InfoBar infoBar = screenGsProductDetailBinding.productDetailBar;
        infoBar.setMode(new InfoBar.Mode.Icon(HugeIcons.INSTANCE.getIcon("clock-01")));
        infoBar.setText(state.getText());
        infoBar.setStyle(state.getStyle());
    }

    private final void initUI() {
        setToolbarTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16203getProductDetailGsTitleJxLJQgU(), new MfSParam[0]));
        ScreenGsProductDetailBinding screenGsProductDetailBinding = this.binding;
        if (screenGsProductDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenGsProductDetailBinding = null;
        }
        RecyclerView recyclerView = screenGsProductDetailBinding.productDetailList;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        recyclerView.setAdapter(getMAdapter());
        recyclerView.setItemAnimator(null);
    }
}
