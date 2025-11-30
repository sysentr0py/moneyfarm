package com.moneyfarm.sections.newproductintro.name;

import android.os.Bundle;
import android.text.Editable;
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
import com.moneyfarm.databinding.ScreenProductIntroNameBinding;
import com.moneyfarm.sections.newproductintro.AbsProductIntroFragment;
import com.moneyfarm.sections.newproductintro.name.ProductIntroNameViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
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

/* compiled from: ProductIntroNameFragment.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/name/ProductIntroNameFragment;", "Lcom/moneyfarm/sections/newproductintro/AbsProductIntroFragment;", "<init>", "()V", "viewModel", "Lcom/moneyfarm/sections/newproductintro/name/ProductIntroNameViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/newproductintro/name/ProductIntroNameViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenProductIntroNameBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "setupName", "data", "Lcom/moneyfarm/sections/newproductintro/name/ProductIntroNameViewModel$ProductNameData;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroNameFragment extends AbsProductIntroFragment {
    public static final int $stable = 8;
    private ScreenProductIntroNameBinding binding;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public ProductIntroNameFragment() {
        final ProductIntroNameFragment productIntroNameFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.newproductintro.name.ProductIntroNameFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = ProductIntroNameFragment.viewModel_delegate$lambda$0(ProductIntroNameFragment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.newproductintro.name.ProductIntroNameFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ProductIntroNameViewModel>() { // from class: com.moneyfarm.sections.newproductintro.name.ProductIntroNameFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.newproductintro.name.ProductIntroNameViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ProductIntroNameViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ProductIntroNameViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    @Override // com.moneyfarm.sections.newproductintro.AbsProductIntroFragment
    public ProductIntroNameViewModel getViewModel() {
        return (ProductIntroNameViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(ProductIntroNameFragment productIntroNameFragment) {
        Bundle arguments = productIntroNameFragment.getArguments();
        Intrinsics.checkNotNull(productIntroNameFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.newproductintro.ProductIntroRoute>");
        return ParametersHolderKt.parametersOf(arguments, productIntroNameFragment);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenProductIntroNameBinding inflate = ScreenProductIntroNameBinding.inflate(inflater, container, false);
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
        ScreenProductIntroNameBinding screenProductIntroNameBinding = this.binding;
        if (screenProductIntroNameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroNameBinding = null;
        }
        HeaderSimpleMarkdown headerSimpleMarkdown = screenProductIntroNameBinding.productIntroNameHeader;
        headerSimpleMarkdown.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin24), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4));
        HeaderSimpleMarkdown headerSimpleMarkdown2 = headerSimpleMarkdown;
        HeaderBaseMarkdown.setSubtitle$default(headerSimpleMarkdown2, getViewModel().getHeadingTitle(), 0, 2, null);
        HeaderBaseMarkdown.setMarkdown$default(headerSimpleMarkdown2, getViewModel().getHeadingMarkdown(), 0, null, 6, null);
        ScreenProductIntroNameBinding screenProductIntroNameBinding2 = this.binding;
        if (screenProductIntroNameBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroNameBinding2 = null;
        }
        CellFormItemInputText cellFormItemInputText = screenProductIntroNameBinding2.productIntroNameInput;
        cellFormItemInputText.setLabelText(getViewModel().getInputLabel());
        cellFormItemInputText.setHintText(getViewModel().getInputLabel());
        cellFormItemInputText.enableClearInput(true);
        cellFormItemInputText.afterTextChanged(new Function1() { // from class: com.moneyfarm.sections.newproductintro.name.ProductIntroNameFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$4$lambda$3;
                onViewCreated$lambda$4$lambda$3 = ProductIntroNameFragment.onViewCreated$lambda$4$lambda$3(ProductIntroNameFragment.this, (Editable) obj);
                return onViewCreated$lambda$4$lambda$3;
            }
        });
        ScreenProductIntroNameBinding screenProductIntroNameBinding3 = this.binding;
        if (screenProductIntroNameBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroNameBinding3 = null;
        }
        ButtonSimple buttonSimple = screenProductIntroNameBinding3.productIntroNameCta;
        ButtonSimple.setText$default(buttonSimple, getViewModel().getCta(), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.name.ProductIntroNameFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ProductIntroNameFragment.onViewCreated$lambda$6$lambda$5(ProductIntroNameFragment.this, view2);
            }
        });
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ProductIntroNameFragment$onViewCreated$4(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4$lambda$3(ProductIntroNameFragment productIntroNameFragment, Editable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        productIntroNameFragment.getViewModel().setPortfolioName(it.toString());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$6$lambda$5(ProductIntroNameFragment productIntroNameFragment, View view) {
        productIntroNameFragment.getViewModel().createPortfolioApplication();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupName(ProductIntroNameViewModel.ProductNameData data) {
        ScreenProductIntroNameBinding screenProductIntroNameBinding = this.binding;
        ScreenProductIntroNameBinding screenProductIntroNameBinding2 = null;
        if (screenProductIntroNameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenProductIntroNameBinding = null;
        }
        CellFormItemInputText cellFormItemInputText = screenProductIntroNameBinding.productIntroNameInput;
        cellFormItemInputText.setText(data.getName());
        cellFormItemInputText.setAssistiveText(data.getError());
        String error = data.getError();
        cellFormItemInputText.setError(!(error == null || error.length() == 0));
        ScreenProductIntroNameBinding screenProductIntroNameBinding3 = this.binding;
        if (screenProductIntroNameBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenProductIntroNameBinding2 = screenProductIntroNameBinding3;
        }
        ButtonSimple buttonSimple = screenProductIntroNameBinding2.productIntroNameCta;
        String error2 = data.getError();
        buttonSimple.setEnabled(error2 == null || error2.length() == 0);
    }
}
