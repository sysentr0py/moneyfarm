package com.moneyfarm.sections.certificates.common;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenGsProductExecutionBinding;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.sections.certificates.AbsGsProductFragment;
import com.moneyfarm.sections.certificates.common.models.ProductReviewExecutionState;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderIcon;
import com.moneyfarm.ui.common.ActivityEventObserver;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ProductOrderExecutionFragment.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010 \u001a\u00020!H\u0002J\u001a\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0010\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&H\u0002R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/certificates/common/ProductOrderExecutionFragment;", "Lcom/moneyfarm/sections/certificates/AbsGsProductFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "showContactUsIcon", "", "getShowContactUsIcon", "()Z", "showNavigationIcon", "getShowNavigationIcon", "binding", "Lcom/moneyfarm/databinding/ScreenGsProductExecutionBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenGsProductExecutionBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenGsProductExecutionBinding;)V", "productExecutionViewModel", "Lcom/moneyfarm/sections/certificates/common/ProductOrderExecutionViewModel;", "getProductExecutionViewModel", "()Lcom/moneyfarm/sections/certificates/common/ProductOrderExecutionViewModel;", "productExecutionViewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initUI", "", "onViewCreated", "view", "updateLoadingState", "orderStatus", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductOrderExecutionFragment extends AbsGsProductFragment {
    public static final int $stable = 8;
    public ScreenGsProductExecutionBinding binding;

    /* renamed from: productExecutionViewModel$delegate, reason: from kotlin metadata */
    private final Lazy productExecutionViewModel;
    private final boolean showContactUsIcon;
    private final boolean showNavigationIcon;

    public ProductOrderExecutionFragment() {
        final ProductOrderExecutionFragment productOrderExecutionFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.certificates.common.ProductOrderExecutionFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder productExecutionViewModel_delegate$lambda$0;
                productExecutionViewModel_delegate$lambda$0 = ProductOrderExecutionFragment.productExecutionViewModel_delegate$lambda$0(ProductOrderExecutionFragment.this);
                return productExecutionViewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.certificates.common.ProductOrderExecutionFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.productExecutionViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ProductOrderExecutionViewModel>() { // from class: com.moneyfarm.sections.certificates.common.ProductOrderExecutionFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.certificates.common.ProductOrderExecutionViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ProductOrderExecutionViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ProductOrderExecutionViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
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

    @Override // com.moneyfarm.sections.certificates.AbsGsProductFragment
    public boolean getShowNavigationIcon() {
        return this.showNavigationIcon;
    }

    public final ScreenGsProductExecutionBinding getBinding() {
        ScreenGsProductExecutionBinding screenGsProductExecutionBinding = this.binding;
        if (screenGsProductExecutionBinding != null) {
            return screenGsProductExecutionBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(ScreenGsProductExecutionBinding screenGsProductExecutionBinding) {
        Intrinsics.checkNotNullParameter(screenGsProductExecutionBinding, "<set-?>");
        this.binding = screenGsProductExecutionBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductOrderExecutionViewModel getProductExecutionViewModel() {
        return (ProductOrderExecutionViewModel) this.productExecutionViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder productExecutionViewModel_delegate$lambda$0(ProductOrderExecutionFragment productOrderExecutionFragment) {
        Bundle arguments = productOrderExecutionFragment.getArguments();
        Intrinsics.checkNotNull(productOrderExecutionFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.certificates.GsRoute>");
        return ParametersHolderKt.parametersOf(arguments, productOrderExecutionFragment);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenGsProductExecutionBinding inflate = ScreenGsProductExecutionBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNull(inflate);
        setBinding(inflate);
        initUI();
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    private final void initUI() {
        setToolbarTitle(getProductExecutionViewModel().getSectionTitle());
        HeaderIcon headerIcon = getBinding().productExecutionHeader;
        headerIcon.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin24), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16));
        headerIcon.setIconSize(R.dimen.HeaderIconMediumHeight, -2);
    }

    @Override // com.moneyfarm.sections.certificates.AbsGsProductFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ProductOrderExecutionFragment$onViewCreated$1(this, null), 3, null);
        getProductExecutionViewModel().getActivityEventLiveEvent().observe(getViewLifecycleOwner(), new ActivityEventObserver(this));
        getProductExecutionViewModel().startPolling();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateLoadingState(ProductReviewExecutionState.OrderExecutionStatus orderStatus) {
        HeaderIcon headerIcon = getBinding().productExecutionHeader;
        headerIcon.setSubtitle(orderStatus.getTitle(), 1);
        headerIcon.setCaption(orderStatus.getMessage(), 1);
        if (orderStatus instanceof ProductReviewExecutionState.OrderExecutionStatus.Loading) {
            setLoading(true);
            Intrinsics.checkNotNull(headerIcon);
            isNotAttached.setupMargins$default(headerIcon, null, Integer.valueOf(R.dimen.CommonMargin82), null, null, 13, null);
        } else {
            setLoading(false);
            Intrinsics.checkNotNull(headerIcon);
            isNotAttached.setupMargins$default(headerIcon, null, Integer.valueOf(R.dimen.CommonMargin16), null, null, 13, null);
            ProductReviewExecutionState.OrderExecutionStatus.Animation animation = orderStatus.getAnimation();
            if (animation != null) {
                int resourceId = animation.getResourceId();
                LottieAnimationParam[] customAnimationParam = animation.getCustomAnimationParam();
                HeaderIcon.setAnimation$default(headerIcon, resourceId, false, 1, 0L, (LottieAnimationParam[]) Arrays.copyOf(customAnimationParam, customAnimationParam.length), 8, null);
            }
        }
        ButtonSimple buttonSimple = getBinding().productExecutionCta;
        ProductReviewExecutionState.OrderExecutionStatus.Cta cta = orderStatus.getCta();
        ButtonSimple.setText$default(buttonSimple, cta != null ? cta.getLabel() : null, false, 2, null);
        ProductReviewExecutionState.OrderExecutionStatus.Cta cta2 = orderStatus.getCta();
        buttonSimple.setOnClickListener(cta2 != null ? cta2.getClickEvent() : null);
        Intrinsics.checkNotNull(buttonSimple);
        buttonSimple.setVisibility(orderStatus.getCta() != null ? 0 : 8);
    }
}
