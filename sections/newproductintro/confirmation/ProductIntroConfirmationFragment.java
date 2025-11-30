package com.moneyfarm.sections.newproductintro.confirmation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.ViewUtilsKt;
import com.moneyfarm.databinding.ScreenProductIntroConfirmationBinding;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow;
import com.moneyfarm.sections.newproductintro.AbsProductIntroFragment;
import com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderIconMarkdown;
import com.moneyfarm.ui.OnBoardingContent;
import com.moneyfarm.ui.OnBoardingContentItem;
import com.moneyfarm.ui.common.BottomSheetObserver;
import com.moneyfarm.ui.models.UiModelCta;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import io.supercharge.shimmerlayout.ShimmerLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ProductIntroConfirmationFragment.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0012\u0010\u001e\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\f\u0010!\u001a\u00020\"*\u00020#H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/confirmation/ProductIntroConfirmationFragment;", "Lcom/moneyfarm/sections/newproductintro/AbsProductIntroFragment;", "<init>", "()V", "viewModel", "Lcom/moneyfarm/sections/newproductintro/confirmation/ProductIntroConfirmationViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/newproductintro/confirmation/ProductIntroConfirmationViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bottomSheetObserver", "Lcom/moneyfarm/ui/common/BottomSheetObserver;", "binding", "Lcom/moneyfarm/databinding/ScreenProductIntroConfirmationBinding;", "contactUsBottomSheet", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "setupData", "data", "Lcom/moneyfarm/sections/newproductintro/confirmation/ProductIntroConfirmationViewModel$ProductConfirmationData;", "setupToolbar", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "getStyle", "Lcom/moneyfarm/ui/OnBoardingContentItem$Style;", "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow$Breadcrumb;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroConfirmationFragment extends AbsProductIntroFragment {
    public static final int $stable = 8;
    private ScreenProductIntroConfirmationBinding binding;
    private final BottomSheetObserver bottomSheetObserver;
    private final ContactUsBottomSheet contactUsBottomSheet;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* compiled from: ProductIntroConfirmationFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ViewHolderState.values().length];
            try {
                iArr[ViewHolderState.NOT_READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ViewHolderState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ViewHolderState.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ViewHolderState.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PortfolioApplicationRow.Breadcrumb.State.values().length];
            try {
                iArr2[PortfolioApplicationRow.Breadcrumb.State.Todo.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PortfolioApplicationRow.Breadcrumb.State.Progress.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PortfolioApplicationRow.Breadcrumb.State.Done.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public ProductIntroConfirmationFragment() {
        final ProductIntroConfirmationFragment productIntroConfirmationFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = ProductIntroConfirmationFragment.viewModel_delegate$lambda$0(ProductIntroConfirmationFragment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ProductIntroConfirmationViewModel>() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ProductIntroConfirmationViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ProductIntroConfirmationViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.bottomSheetObserver = new BottomSheetObserver(productIntroConfirmationFragment);
        this.contactUsBottomSheet = new ContactUsBottomSheet(ContactUsBottomSheet.Holder.ApplicationCreation);
    }

    @Override // com.moneyfarm.sections.newproductintro.AbsProductIntroFragment
    public ProductIntroConfirmationViewModel getViewModel() {
        return (ProductIntroConfirmationViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(ProductIntroConfirmationFragment productIntroConfirmationFragment) {
        Bundle arguments = productIntroConfirmationFragment.getArguments();
        Intrinsics.checkNotNull(productIntroConfirmationFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.newproductintro.ProductIntroRoute>");
        return ParametersHolderKt.parametersOf(arguments, productIntroConfirmationFragment);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenProductIntroConfirmationBinding inflate = ScreenProductIntroConfirmationBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNull(inflate);
        this.binding = inflate;
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.moneyfarm.sections.newproductintro.AbsProductIntroFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding = this.binding;
        if (screenProductIntroConfirmationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroConfirmationBinding = null;
        }
        HeaderIconMarkdown headerIconMarkdown = screenProductIntroConfirmationBinding.productIntroConfirmationHeader;
        headerIconMarkdown.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin32), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin20));
        headerIconMarkdown.setIcon(R.drawable.illustration_create_application_confirm, Integer.valueOf(GravityCompat.START));
        headerIconMarkdown.setTitle(getViewModel().getHeadingTitle(), GravityCompat.START);
        HeaderBaseMarkdown.setMarkdown$default(headerIconMarkdown, getViewModel().getHeadingMarkdown(), GravityCompat.START, null, 4, null);
        ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding2 = this.binding;
        if (screenProductIntroConfirmationBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroConfirmationBinding2 = null;
        }
        ShimmerLayout productIntroConfirmationApplicationSkeleton = screenProductIntroConfirmationBinding2.productIntroConfirmationApplicationSkeleton;
        Intrinsics.checkNotNullExpressionValue(productIntroConfirmationApplicationSkeleton, "productIntroConfirmationApplicationSkeleton");
        ViewUtilsKt.applyShimmerEffect(productIntroConfirmationApplicationSkeleton);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ProductIntroConfirmationFragment$onViewCreated$2(this, null), 3, null);
        getViewModel().getShowBottomSheetLiveEvent().observe(getViewLifecycleOwner(), this.bottomSheetObserver);
        ProductIntroConfirmationViewModel viewModel = getViewModel();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        viewModel.setupBreadcrumbs(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupData(ProductIntroConfirmationViewModel.ProductConfirmationData data) {
        int i = WhenMappings.$EnumSwitchMapping$0[data.getApplication().getViewHolderState().ordinal()];
        if (i == 1) {
            ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding = this.binding;
            if (screenProductIntroConfirmationBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenProductIntroConfirmationBinding = null;
            }
            OnBoardingContent productIntroConfirmationApplication = screenProductIntroConfirmationBinding.productIntroConfirmationApplication;
            Intrinsics.checkNotNullExpressionValue(productIntroConfirmationApplication, "productIntroConfirmationApplication");
            productIntroConfirmationApplication.setVisibility(8);
            ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding2 = this.binding;
            if (screenProductIntroConfirmationBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenProductIntroConfirmationBinding2 = null;
            }
            ShimmerLayout shimmerLayout = screenProductIntroConfirmationBinding2.productIntroConfirmationApplicationSkeleton;
            shimmerLayout.stopShimmerAnimation();
            Intrinsics.checkNotNull(shimmerLayout);
            shimmerLayout.setVisibility(8);
            ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding3 = this.binding;
            if (screenProductIntroConfirmationBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenProductIntroConfirmationBinding3 = null;
            }
            LinearLayout productIntroConfirmationApplicationError = screenProductIntroConfirmationBinding3.productIntroConfirmationApplicationError;
            Intrinsics.checkNotNullExpressionValue(productIntroConfirmationApplicationError, "productIntroConfirmationApplicationError");
            productIntroConfirmationApplicationError.setVisibility(8);
        } else if (i == 2) {
            ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding4 = this.binding;
            if (screenProductIntroConfirmationBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenProductIntroConfirmationBinding4 = null;
            }
            OnBoardingContent productIntroConfirmationApplication2 = screenProductIntroConfirmationBinding4.productIntroConfirmationApplication;
            Intrinsics.checkNotNullExpressionValue(productIntroConfirmationApplication2, "productIntroConfirmationApplication");
            productIntroConfirmationApplication2.setVisibility(8);
            ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding5 = this.binding;
            if (screenProductIntroConfirmationBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenProductIntroConfirmationBinding5 = null;
            }
            ShimmerLayout shimmerLayout2 = screenProductIntroConfirmationBinding5.productIntroConfirmationApplicationSkeleton;
            Intrinsics.checkNotNull(shimmerLayout2);
            shimmerLayout2.setVisibility(0);
            shimmerLayout2.startShimmerAnimation();
            ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding6 = this.binding;
            if (screenProductIntroConfirmationBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenProductIntroConfirmationBinding6 = null;
            }
            LinearLayout productIntroConfirmationApplicationError2 = screenProductIntroConfirmationBinding6.productIntroConfirmationApplicationError;
            Intrinsics.checkNotNullExpressionValue(productIntroConfirmationApplicationError2, "productIntroConfirmationApplicationError");
            productIntroConfirmationApplicationError2.setVisibility(8);
        } else if (i == 3) {
            ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding7 = this.binding;
            if (screenProductIntroConfirmationBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenProductIntroConfirmationBinding7 = null;
            }
            OnBoardingContent onBoardingContent = screenProductIntroConfirmationBinding7.productIntroConfirmationApplication;
            Intrinsics.checkNotNull(onBoardingContent);
            onBoardingContent.setVisibility(0);
            List<PortfolioApplicationRow.Breadcrumb> breadcrumbs = data.getApplication().getBreadcrumbs();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(breadcrumbs, 10));
            int i2 = 0;
            for (Object obj : breadcrumbs) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PortfolioApplicationRow.Breadcrumb breadcrumb = (PortfolioApplicationRow.Breadcrumb) obj;
                arrayList.add(new OnBoardingContent.ContentWrapper(getStyle(breadcrumb), String.valueOf(i3), MfS.INSTANCE.smithers(breadcrumb.getTitleKey(), new MfSParam[0]), null, null, 24, null));
                i2 = i3;
            }
            OnBoardingContent.setContent$default(onBoardingContent, null, null, arrayList, 0, 8, null);
            ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding8 = this.binding;
            if (screenProductIntroConfirmationBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenProductIntroConfirmationBinding8 = null;
            }
            ShimmerLayout shimmerLayout3 = screenProductIntroConfirmationBinding8.productIntroConfirmationApplicationSkeleton;
            shimmerLayout3.stopShimmerAnimation();
            Intrinsics.checkNotNull(shimmerLayout3);
            shimmerLayout3.setVisibility(8);
            ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding9 = this.binding;
            if (screenProductIntroConfirmationBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenProductIntroConfirmationBinding9 = null;
            }
            LinearLayout productIntroConfirmationApplicationError3 = screenProductIntroConfirmationBinding9.productIntroConfirmationApplicationError;
            Intrinsics.checkNotNullExpressionValue(productIntroConfirmationApplicationError3, "productIntroConfirmationApplicationError");
            productIntroConfirmationApplicationError3.setVisibility(8);
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding10 = this.binding;
            if (screenProductIntroConfirmationBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenProductIntroConfirmationBinding10 = null;
            }
            OnBoardingContent productIntroConfirmationApplication3 = screenProductIntroConfirmationBinding10.productIntroConfirmationApplication;
            Intrinsics.checkNotNullExpressionValue(productIntroConfirmationApplication3, "productIntroConfirmationApplication");
            productIntroConfirmationApplication3.setVisibility(8);
            ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding11 = this.binding;
            if (screenProductIntroConfirmationBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenProductIntroConfirmationBinding11 = null;
            }
            ShimmerLayout shimmerLayout4 = screenProductIntroConfirmationBinding11.productIntroConfirmationApplicationSkeleton;
            shimmerLayout4.stopShimmerAnimation();
            Intrinsics.checkNotNull(shimmerLayout4);
            shimmerLayout4.setVisibility(8);
            ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding12 = this.binding;
            if (screenProductIntroConfirmationBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenProductIntroConfirmationBinding12 = null;
            }
            LinearLayout linearLayout = screenProductIntroConfirmationBinding12.productIntroConfirmationApplicationError;
            Intrinsics.checkNotNull(linearLayout);
            linearLayout.setVisibility(0);
            ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding13 = this.binding;
            if (screenProductIntroConfirmationBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenProductIntroConfirmationBinding13 = null;
            }
            ImageView imageView = screenProductIntroConfirmationBinding13.productIntroConfirmationApplicationErrorIcon;
            Intrinsics.checkNotNull(imageView);
            isNotAttached.setUniconsIconWithRoundBGAndHideIfEmpty(imageView, HugeIcons.INSTANCE.getIcon("alert-02"), 18, 32, com.moneyfarm.designSystem.R.color.InterfaceNeutralStrong, com.moneyfarm.designSystem.R.color.InterfaceNeutralLightest);
            ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding14 = this.binding;
            if (screenProductIntroConfirmationBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenProductIntroConfirmationBinding14 = null;
            }
            screenProductIntroConfirmationBinding14.productIntroConfirmationApplicationErrorTitle.setText(data.getErrorTitle());
            ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding15 = this.binding;
            if (screenProductIntroConfirmationBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenProductIntroConfirmationBinding15 = null;
            }
            screenProductIntroConfirmationBinding15.productIntroConfirmationApplicationErrorText.setText(data.getErrorText());
            ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding16 = this.binding;
            if (screenProductIntroConfirmationBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenProductIntroConfirmationBinding16 = null;
            }
            LinkSimple linkSimple = screenProductIntroConfirmationBinding16.productIntroConfirmationApplicationErrorCta;
            linkSimple.setStyle(data.getErrorCta().getStyle());
            linkSimple.setText(data.getErrorCta().getLabel());
            linkSimple.setOnClickListener(data.getErrorCta().getListener());
            Intrinsics.checkNotNull(linearLayout);
        }
        ScreenProductIntroConfirmationBinding screenProductIntroConfirmationBinding17 = this.binding;
        if (screenProductIntroConfirmationBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroConfirmationBinding17 = null;
        }
        ButtonSimple buttonSimple = screenProductIntroConfirmationBinding17.productIntroConfirmationCta;
        final UiModelCta cta = data.getCta();
        if (cta != null) {
            buttonSimple.setStyle(cta.getStyle());
            ButtonSimple.setText$default(buttonSimple, cta.getLabel(), false, 2, null);
            buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProductIntroConfirmationFragment.setupData$lambda$14$lambda$13$lambda$12(ProductIntroConfirmationFragment.this, cta, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupData$lambda$14$lambda$13$lambda$12(ProductIntroConfirmationFragment productIntroConfirmationFragment, UiModelCta uiModelCta, View view) {
        ProductIntroConfirmationViewModel viewModel = productIntroConfirmationFragment.getViewModel();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        viewModel.onAction(context, uiModelCta.getAction());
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
            toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationFragment$$ExternalSyntheticLambda2
                @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean z;
                    z = ProductIntroConfirmationFragment.setupToolbar$lambda$17$lambda$16(ProductIntroConfirmationFragment.this, toolbar, menuItem);
                    return z;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupToolbar$lambda$17$lambda$16(ProductIntroConfirmationFragment productIntroConfirmationFragment, Toolbar toolbar, MenuItem menuItem) {
        ContactUsBottomSheet contactUsBottomSheet = productIntroConfirmationFragment.contactUsBottomSheet;
        Context context = toolbar.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return contactUsBottomSheet.handleMenuItem(context, menuItem.getItemId());
    }

    private final OnBoardingContentItem.Style getStyle(PortfolioApplicationRow.Breadcrumb breadcrumb) {
        int i = WhenMappings.$EnumSwitchMapping$1[breadcrumb.getState().ordinal()];
        if (i == 1) {
            return OnBoardingContentItem.Style.Inactive;
        }
        if (i == 2) {
            return OnBoardingContentItem.Style.Active;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return OnBoardingContentItem.Style.Done;
    }
}
