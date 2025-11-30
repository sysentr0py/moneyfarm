package com.moneyfarm.sections.productintro.detail;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.R;
import com.moneyfarm.databinding.ScreenProductIntroBinding;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.sections.productintro.AbsProductIntroFragment;
import com.moneyfarm.sections.productintro.ProductIntroType;
import com.moneyfarm.sections.productintro.detail.ProductIntroDetailViewModel;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderIconMarkdown;
import com.moneyfarm.ui.StickyCTAs;
import com.moneyfarm.ui.common.ActivityEventObserver;
import com.moneyfarm.ui.models.NotificationUiModel;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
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

/* compiled from: ProductIntroDetailFragment.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailFragment;", "Lcom/moneyfarm/sections/productintro/AbsProductIntroFragment;", "<init>", "()V", "viewModel", "Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "productIntroType", "Lcom/moneyfarm/sections/productintro/ProductIntroType;", "getProductIntroType", "()Lcom/moneyfarm/sections/productintro/ProductIntroType;", "productIntroType$delegate", "binding", "Lcom/moneyfarm/databinding/ScreenProductIntroBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "renderProductIntro", "productIntro", "Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel$ProductIntro;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroDetailFragment extends AbsProductIntroFragment {
    public static final int $stable = 8;
    private ScreenProductIntroBinding binding;

    /* renamed from: productIntroType$delegate, reason: from kotlin metadata */
    private final Lazy productIntroType;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public ProductIntroDetailFragment() {
        final ProductIntroDetailFragment productIntroDetailFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.productintro.detail.ProductIntroDetailFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = ProductIntroDetailFragment.viewModel_delegate$lambda$0(ProductIntroDetailFragment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.productintro.detail.ProductIntroDetailFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ProductIntroDetailViewModel>() { // from class: com.moneyfarm.sections.productintro.detail.ProductIntroDetailFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.productintro.detail.ProductIntroDetailViewModel] */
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
        this.productIntroType = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.productintro.detail.ProductIntroDetailFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ProductIntroType productIntroType_delegate$lambda$1;
                productIntroType_delegate$lambda$1 = ProductIntroDetailFragment.productIntroType_delegate$lambda$1(ProductIntroDetailFragment.this);
                return productIntroType_delegate$lambda$1;
            }
        });
    }

    @Override // com.moneyfarm.sections.productintro.AbsProductIntroFragment
    public ProductIntroDetailViewModel getViewModel() {
        return (ProductIntroDetailViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(ProductIntroDetailFragment productIntroDetailFragment) {
        Intrinsics.checkNotNull(productIntroDetailFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.productintro.ProductIntroRoute>");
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenProductIntroBinding inflate = ScreenProductIntroBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNull(inflate);
        this.binding = inflate;
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.moneyfarm.sections.productintro.AbsProductIntroFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ScreenProductIntroBinding screenProductIntroBinding = this.binding;
        if (screenProductIntroBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroBinding = null;
        }
        InfoBar productIntroInfoBar = screenProductIntroBinding.productIntroInfoBar;
        Intrinsics.checkNotNullExpressionValue(productIntroInfoBar, "productIntroInfoBar");
        productIntroInfoBar.setVisibility(8);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ProductIntroDetailFragment$onViewCreated$1(this, null), 3, null);
        getViewModel().getActivityEventLiveEvent().observe(this, new ActivityEventObserver(this));
        getViewModel().renderInfo(getProductIntroType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderProductIntro(ProductIntroDetailViewModel.ProductIntro productIntro) {
        boolean z;
        boolean z2;
        if (getView() == null) {
            return;
        }
        setToolbarTitle(productIntro.getToolbarTitle());
        ScreenProductIntroBinding screenProductIntroBinding = this.binding;
        if (screenProductIntroBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroBinding = null;
        }
        InfoBar infoBar = screenProductIntroBinding.productIntroInfoBar;
        Intrinsics.checkNotNull(infoBar);
        InfoBar infoBar2 = infoBar;
        ProductIntroDetailViewModel.ProductIntro.InfoBarData infoBar3 = productIntro.getInfoBar();
        if (infoBar3 != null) {
            infoBar.setMode(InfoBar.Mode.Default.INSTANCE);
            infoBar.setStyle(infoBar3.getStyle());
            infoBar.setText(infoBar3.getText());
            z = true;
        } else {
            z = false;
        }
        infoBar2.setVisibility(z ? 0 : 8);
        ScreenProductIntroBinding screenProductIntroBinding2 = this.binding;
        if (screenProductIntroBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroBinding2 = null;
        }
        ImageView headingPicture = screenProductIntroBinding2.headingPicture;
        Intrinsics.checkNotNullExpressionValue(headingPicture, "headingPicture");
        isNotAttached.setImageResourceAndHideIfEmpty(headingPicture, productIntro.getHeadingIcon());
        ScreenProductIntroBinding screenProductIntroBinding3 = this.binding;
        if (screenProductIntroBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroBinding3 = null;
        }
        screenProductIntroBinding3.headingTitle.setText(productIntro.getHeadingTitle());
        ScreenProductIntroBinding screenProductIntroBinding4 = this.binding;
        if (screenProductIntroBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroBinding4 = null;
        }
        MarkdownView.setText$default(screenProductIntroBinding4.headingText, productIntro.getHeadingMarkdown(), null, null, 6, null);
        ScreenProductIntroBinding screenProductIntroBinding5 = this.binding;
        if (screenProductIntroBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroBinding5 = null;
        }
        screenProductIntroBinding5.headingEsgTitle.setText(productIntro.getHeadingEsgText());
        ScreenProductIntroBinding screenProductIntroBinding6 = this.binding;
        if (screenProductIntroBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroBinding6 = null;
        }
        LinearLayout linearLayout = screenProductIntroBinding6.headingEsgWrapper;
        String headingEsgText = productIntro.getHeadingEsgText();
        linearLayout.setVisibility((headingEsgText == null || headingEsgText.length() == 0) ? 8 : 0);
        ScreenProductIntroBinding screenProductIntroBinding7 = this.binding;
        if (screenProductIntroBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroBinding7 = null;
        }
        NotificationView notificationView = screenProductIntroBinding7.productIntroNotification;
        Intrinsics.checkNotNull(notificationView);
        NotificationView notificationView2 = notificationView;
        NotificationUiModel headingNotification = productIntro.getHeadingNotification();
        if (headingNotification != null) {
            NotificationUiModel.INSTANCE.applyUiModel(notificationView, headingNotification);
            z2 = true;
        } else {
            z2 = false;
        }
        notificationView2.setVisibility(z2 ? 0 : 8);
        ScreenProductIntroBinding screenProductIntroBinding8 = this.binding;
        if (screenProductIntroBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroBinding8 = null;
        }
        StickyCTAs stickyCTAs = screenProductIntroBinding8.stickyCTAs;
        ProductIntroDetailViewModel.ProductIntro.Action actionPrimary = productIntro.getActionPrimary();
        StickyCTAs.StickyCtaModel stickyCtaModel = actionPrimary != null ? new StickyCTAs.StickyCtaModel(actionPrimary.getTitle(), actionPrimary.getOnClickListener()) : null;
        ProductIntroDetailViewModel.ProductIntro.Action actionSecondary = productIntro.getActionSecondary();
        StickyCTAs.setupComponent$default(stickyCTAs, stickyCtaModel, actionSecondary != null ? new StickyCTAs.StickyCtaModel(actionSecondary.getTitle(), actionSecondary.getOnClickListener()) : null, null, 4, null);
        ScreenProductIntroBinding screenProductIntroBinding9 = this.binding;
        if (screenProductIntroBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroBinding9 = null;
        }
        LinearLayout linearLayout2 = screenProductIntroBinding9.productInfoContainer;
        linearLayout2.removeAllViews();
        for (ProductIntroDetailViewModel.ProductIntro.InfoItem infoItem : productIntro.getInfoItems()) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            HeaderIconMarkdown headerIconMarkdown = new HeaderIconMarkdown(requireContext);
            HeaderIconMarkdown headerIconMarkdown2 = headerIconMarkdown;
            HeaderBaseMarkdown.setPaddingRes$default(headerIconMarkdown2, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), null, 10, null);
            HeaderBaseMarkdown.setTitle$default(headerIconMarkdown2, infoItem.getTitle(), 0, 2, null);
            HeaderBaseMarkdown.setMarkdown$default(headerIconMarkdown2, infoItem.getMarkdown(), 0, Integer.valueOf(com.moneyfarm.designSystem.R.color.TextLabelLight), 2, null);
            linearLayout2.addView(headerIconMarkdown);
            Integer illustrationRes = infoItem.getIllustrationRes();
            if (illustrationRes != null) {
                int intValue = illustrationRes.intValue();
                ImageView imageView = new ImageView(requireContext());
                isNotAttached.setImageResourceAndHideIfEmpty(imageView, intValue);
                linearLayout2.setGravity(1);
                linearLayout2.addView(imageView);
            }
        }
    }
}
