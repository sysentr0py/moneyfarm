package com.moneyfarm.sections.newproductintro.detail;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.databinding.ScreenProductIntroDetailBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.instrument.model.InstrumentDetailsPageArgs;
import com.moneyfarm.sections.newproductintro.AbsProductIntroFragment;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.StickyCTAs;
import com.moneyfarm.ui.adapter.PageHeaderAdapter;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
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

/* compiled from: ProductIntroDetailFragment.kt */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u001a\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020!2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0010\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0002J\u001c\u0010.\u001a\u00020)2\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u000100H\u0002J\u0012\u00102\u001a\u00020)2\b\u00103\u001a\u0004\u0018\u000104H\u0014J\u0018\u00105\u001a\u00020)2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000207H\u0002R\u001b\u0010\u0006\u001a\u00020\u00078VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailFragment;", "Lcom/moneyfarm/sections/newproductintro/AbsProductIntroFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "viewModel", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "getProductIntroType", "()Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "productIntroType$delegate", "forceApplicationCreation", "", "getForceApplicationCreation", "()Z", "forceApplicationCreation$delegate", "contactUsBottomSheet", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet;", "headerAdapter", "Lcom/moneyfarm/ui/adapter/PageHeaderAdapter;", "productIntroAdapter", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailAdapter;", "binding", "Lcom/moneyfarm/databinding/ScreenProductIntroDetailBinding;", "alertDialog", "Landroidx/appcompat/app/AlertDialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "renderProductIntro", "productIntro", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro;", "renderCtas", "primaryCta", "Lcom/moneyfarm/ui/StickyCTAs$StickyCtaModel;", "secondaryCta", "setupToolbar", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "onShowInfo", "title", "", "text", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroDetailFragment extends AbsProductIntroFragment {
    public static final int $stable = 8;
    private AlertDialog alertDialog;
    private ScreenProductIntroDetailBinding binding;
    private final ContactUsBottomSheet contactUsBottomSheet;

    /* renamed from: forceApplicationCreation$delegate, reason: from kotlin metadata */
    private final Lazy forceApplicationCreation;
    private final PageHeaderAdapter headerAdapter;
    private final ProductIntroDetailAdapter productIntroAdapter;

    /* renamed from: productIntroType$delegate, reason: from kotlin metadata */
    private final Lazy productIntroType;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public ProductIntroDetailFragment() {
        final ProductIntroDetailFragment productIntroDetailFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = ProductIntroDetailFragment.viewModel_delegate$lambda$0(ProductIntroDetailFragment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ProductIntroDetailViewModel>() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ProductIntroDetailViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ProductIntroDetailViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.productIntroType = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ProductIntroType productIntroType_delegate$lambda$1;
                productIntroType_delegate$lambda$1 = ProductIntroDetailFragment.productIntroType_delegate$lambda$1(ProductIntroDetailFragment.this);
                return productIntroType_delegate$lambda$1;
            }
        });
        this.forceApplicationCreation = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean forceApplicationCreation_delegate$lambda$3;
                forceApplicationCreation_delegate$lambda$3 = ProductIntroDetailFragment.forceApplicationCreation_delegate$lambda$3(ProductIntroDetailFragment.this);
                return Boolean.valueOf(forceApplicationCreation_delegate$lambda$3);
            }
        });
        this.contactUsBottomSheet = new ContactUsBottomSheet(ContactUsBottomSheet.Holder.ProductDetail);
        this.headerAdapter = new PageHeaderAdapter();
        this.productIntroAdapter = new ProductIntroDetailAdapter(new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit productIntroAdapter$lambda$4;
                productIntroAdapter$lambda$4 = ProductIntroDetailFragment.productIntroAdapter$lambda$4(ProductIntroDetailFragment.this, (String) obj, (XOProductEntity) obj2);
                return productIntroAdapter$lambda$4;
            }
        }, new Function1() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit productIntroAdapter$lambda$5;
                productIntroAdapter$lambda$5 = ProductIntroDetailFragment.productIntroAdapter$lambda$5(ProductIntroDetailFragment.this, (XOProductEntity) obj);
                return productIntroAdapter$lambda$5;
            }
        });
    }

    @Override // com.moneyfarm.sections.newproductintro.AbsProductIntroFragment, com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.ProductDetails;
    }

    @Override // com.moneyfarm.sections.newproductintro.AbsProductIntroFragment
    public ProductIntroDetailViewModel getViewModel() {
        return (ProductIntroDetailViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(ProductIntroDetailFragment productIntroDetailFragment) {
        Intrinsics.checkNotNull(productIntroDetailFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.newproductintro.ProductIntroRoute>");
        return ParametersHolderKt.parametersOf(productIntroDetailFragment);
    }

    private final ProductIntroType getProductIntroType() {
        return (ProductIntroType) this.productIntroType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductIntroType productIntroType_delegate$lambda$1(ProductIntroDetailFragment productIntroDetailFragment) {
        Object obj;
        Bundle arguments = productIntroDetailFragment.getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                obj = arguments.getSerializable("productIntroType", ProductIntroType.class);
            } else {
                Object serializable = arguments.getSerializable("productIntroType");
                if (!(serializable instanceof ProductIntroType)) {
                    serializable = null;
                }
                obj = (Serializable) ((ProductIntroType) serializable);
            }
            ProductIntroType productIntroType = (ProductIntroType) obj;
            if (productIntroType != null) {
                return productIntroType;
            }
        }
        throw new IllegalStateException("Extra not found");
    }

    private final boolean getForceApplicationCreation() {
        return ((Boolean) this.forceApplicationCreation.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean forceApplicationCreation_delegate$lambda$3(ProductIntroDetailFragment productIntroDetailFragment) {
        Intent intent;
        Bundle arguments = productIntroDetailFragment.getArguments();
        boolean z = arguments != null ? arguments.getBoolean(ProductIntroRoute.LAUNCH_MODE) : false;
        Bundle arguments2 = productIntroDetailFragment.getArguments();
        if (arguments2 != null) {
            arguments2.remove(ProductIntroRoute.LAUNCH_MODE);
        }
        FragmentActivity activity = productIntroDetailFragment.getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            intent.removeExtra(ProductIntroRoute.LAUNCH_MODE);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit productIntroAdapter$lambda$4(ProductIntroDetailFragment productIntroDetailFragment, String instrumentId, XOProductEntity product) {
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(product, "product");
        AppRouter.navigateTo$default(productIntroDetailFragment.getAppRouter(), productIntroDetailFragment.requireContext(), new AppRoute.RouteToInstrumentDetails(new InstrumentDetailsPageArgs.WithXoProduct(instrumentId, product, false, 4, null)), false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit productIntroAdapter$lambda$5(ProductIntroDetailFragment productIntroDetailFragment, XOProductEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppRouter.navigateTo$default(productIntroDetailFragment.getAppRouter(), productIntroDetailFragment.requireContext(), new AppRoute.RouteToDiscoverXOProduct(it, null, null), false, 4, null);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenProductIntroDetailBinding inflate = ScreenProductIntroDetailBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ScreenProductIntroDetailBinding screenProductIntroDetailBinding = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        RecyclerView recyclerView = inflate.recyclerView;
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[]{this.headerAdapter, this.productIntroAdapter}));
        recyclerView.addItemDecoration(new ViewUtils.SpaceItemDecoration(32, 1));
        ScreenProductIntroDetailBinding screenProductIntroDetailBinding2 = this.binding;
        if (screenProductIntroDetailBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenProductIntroDetailBinding = screenProductIntroDetailBinding2;
        }
        LinearLayout root = screenProductIntroDetailBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.moneyfarm.sections.newproductintro.AbsProductIntroFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ProductIntroDetailFragment$onViewCreated$1(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new ProductIntroDetailFragment$onViewCreated$2(this, null), 3, null);
        getViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new ProductIntroDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$7;
                onViewCreated$lambda$7 = ProductIntroDetailFragment.onViewCreated$lambda$7(ProductIntroDetailFragment.this, (AppRoute.RouteTo) obj);
                return onViewCreated$lambda$7;
            }
        }));
        ProductIntroDetailViewModel viewModel = getViewModel();
        ProductIntroType productIntroType = getProductIntroType();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        viewModel.renderInfo(productIntroType, viewLifecycleOwner3, getForceApplicationCreation(), new ProductIntroDetailFragment$onViewCreated$4(this), new Observer() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailFragment$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProductIntroDetailFragment.onViewCreated$lambda$11(ProductIntroDetailFragment.this, view, (FeesUtils.FeesUI) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7(ProductIntroDetailFragment productIntroDetailFragment, AppRoute.RouteTo routeTo) {
        AppRouter appRouter = productIntroDetailFragment.getAppRouter();
        Context requireContext = productIntroDetailFragment.requireContext();
        Intrinsics.checkNotNull(routeTo);
        AppRouter.navigateTo$default(appRouter, requireContext, routeTo, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$11(final ProductIntroDetailFragment productIntroDetailFragment, View view, FeesUtils.FeesUI it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof FeesUtils.FeesUI.Loading) {
            productIntroDetailFragment.setLoading(((FeesUtils.FeesUI.Loading) it).getLoading());
            Unit unit = Unit.INSTANCE;
            return;
        }
        if (it instanceof FeesUtils.FeesUI.Error) {
            productIntroDetailFragment.setLoading(false);
            if (productIntroDetailFragment.alertDialog == null) {
                AlertDialog showError = MfAlertUtils.INSTANCE.showError(view.getContext(), ((FeesUtils.FeesUI.Error) it).getError());
                if (showError != null) {
                    showError.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailFragment$$ExternalSyntheticLambda2
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            ProductIntroDetailFragment.this.alertDialog = null;
                        }
                    });
                } else {
                    showError = null;
                }
                productIntroDetailFragment.alertDialog = showError;
                Unit unit2 = Unit.INSTANCE;
                return;
            }
            return;
        }
        if (!(it instanceof FeesUtils.FeesUI.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        productIntroDetailFragment.setLoading(false);
        FeesUtils.INSTANCE.showFeesBottomSheet(productIntroDetailFragment, ((FeesUtils.FeesUI.Success) it).getData());
        Unit unit3 = Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderProductIntro(ProductIntro productIntro) {
        ScreenProductIntroDetailBinding screenProductIntroDetailBinding = this.binding;
        if (screenProductIntroDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroDetailBinding = null;
        }
        InfoBar infoBar = screenProductIntroDetailBinding.productIntroInfoBar;
        ProductIntro.InfoBarData infoBar2 = productIntro.getInfoBar();
        if (infoBar2 != null) {
            infoBar.setStyle(infoBar2.getStyle());
            infoBar.setMode(infoBar2.getMode());
            infoBar.setText(infoBar2.getText());
            Intrinsics.checkNotNull(infoBar);
            infoBar.setVisibility(0);
        } else {
            Intrinsics.checkNotNull(infoBar);
            infoBar.setVisibility(8);
        }
        this.headerAdapter.setModel(productIntro.getHeader());
        this.productIntroAdapter.submitList(productIntro.getSections());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderCtas(StickyCTAs.StickyCtaModel primaryCta, StickyCTAs.StickyCtaModel secondaryCta) {
        ScreenProductIntroDetailBinding screenProductIntroDetailBinding = this.binding;
        if (screenProductIntroDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroDetailBinding = null;
        }
        StickyCTAs.setupComponent$default(screenProductIntroDetailBinding.stickyCTAs, primaryCta, secondaryCta, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.sections.newproductintro.AbsProductIntroFragment
    public void setupToolbar(final Toolbar toolbar) {
        super.setupToolbar(toolbar);
        if (toolbar != null) {
            toolbar.inflateMenu(R.menu.talk_to_us_menu);
            MenuItem findItem = toolbar.getMenu().findItem(R.id.action_talk_to_us);
            ContactUsBottomSheet contactUsBottomSheet = this.contactUsBottomSheet;
            Context context = toolbar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            contactUsBottomSheet.bind(context, findItem);
            toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailFragment$$ExternalSyntheticLambda1
                @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean z;
                    z = ProductIntroDetailFragment.setupToolbar$lambda$17$lambda$16(ProductIntroDetailFragment.this, toolbar, menuItem);
                    return z;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupToolbar$lambda$17$lambda$16(ProductIntroDetailFragment productIntroDetailFragment, Toolbar toolbar, MenuItem menuItem) {
        ContactUsBottomSheet contactUsBottomSheet = productIntroDetailFragment.contactUsBottomSheet;
        Context context = toolbar.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return contactUsBottomSheet.handleMenuItem(context, menuItem.getItemId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onShowInfo(String title, String text) {
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        BottomSheetContent text2 = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(requireContext), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null).setHeader(title).setText(text);
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(bottomSheetDialog.showEmpty(childFragmentManager), text2, null, 2, null);
        BottomSheetContent.setButton$default(text2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }
}
