package com.moneyfarm.sections.certificates.selection;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenGsProductSelectionBinding;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.certificates.AbsGsProductFragment;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.selection.models.GSProductCategoryTab;
import com.moneyfarm.ui.common.BottomSheetObserver;
import com.moneyfarm.ui.segment.SegmentView;
import com.moneyfarm.ui.segment.uimodels.UISegmentItem;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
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

/* compiled from: ProductSelectionFragment.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u001a\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010&\u001a\u00020$H\u0002J\b\u0010'\u001a\u00020$H\u0002R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/ProductSelectionFragment;", "Lcom/moneyfarm/sections/certificates/AbsGsProductFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "showContactUsIcon", "", "getShowContactUsIcon", "()Z", "viewModel", "Lcom/moneyfarm/sections/certificates/selection/ProductSelectionViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/certificates/selection/ProductSelectionViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "initialTab", "Lcom/moneyfarm/sections/certificates/selection/models/GSProductCategoryTab;", "getInitialTab", "()Lcom/moneyfarm/sections/certificates/selection/models/GSProductCategoryTab;", "initialTab$delegate", "productSelectionAdapter", "Lcom/moneyfarm/sections/certificates/selection/ProductSelectionAdapter;", "mBottomSheetObserver", "Lcom/moneyfarm/ui/common/BottomSheetObserver;", "binding", "Lcom/moneyfarm/databinding/ScreenGsProductSelectionBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initUI", "observeData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSelectionFragment extends AbsGsProductFragment {
    public static final int $stable = 8;
    private ScreenGsProductSelectionBinding binding;

    /* renamed from: initialTab$delegate, reason: from kotlin metadata */
    private final Lazy initialTab;
    private final BottomSheetObserver mBottomSheetObserver;
    private final ProductSelectionAdapter productSelectionAdapter;
    private final boolean showContactUsIcon = true;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public ProductSelectionFragment() {
        final ProductSelectionFragment productSelectionFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.certificates.selection.ProductSelectionFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = ProductSelectionFragment.viewModel_delegate$lambda$0(ProductSelectionFragment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.certificates.selection.ProductSelectionFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ProductSelectionViewModel>() { // from class: com.moneyfarm.sections.certificates.selection.ProductSelectionFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ProductSelectionViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ProductSelectionViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.initialTab = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.certificates.selection.ProductSelectionFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                GSProductCategoryTab initialTab_delegate$lambda$1;
                initialTab_delegate$lambda$1 = ProductSelectionFragment.initialTab_delegate$lambda$1(ProductSelectionFragment.this);
                return initialTab_delegate$lambda$1;
            }
        });
        this.productSelectionAdapter = new ProductSelectionAdapter();
        this.mBottomSheetObserver = new BottomSheetObserver(productSelectionFragment);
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
    public final ProductSelectionViewModel getViewModel() {
        return (ProductSelectionViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(ProductSelectionFragment productSelectionFragment) {
        Bundle arguments = productSelectionFragment.getArguments();
        Intrinsics.checkNotNull(productSelectionFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.certificates.GsRoute>");
        return ParametersHolderKt.parametersOf(arguments, productSelectionFragment);
    }

    private final GSProductCategoryTab getInitialTab() {
        return (GSProductCategoryTab) this.initialTab.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GSProductCategoryTab initialTab_delegate$lambda$1(ProductSelectionFragment productSelectionFragment) {
        Object obj;
        Bundle arguments = productSelectionFragment.getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                obj = arguments.getSerializable(GsRoute.SELECTED_TAB_KEY, GSProductCategoryTab.class);
            } else {
                Object serializable = arguments.getSerializable(GsRoute.SELECTED_TAB_KEY);
                if (!(serializable instanceof GSProductCategoryTab)) {
                    serializable = null;
                }
                obj = (Serializable) ((GSProductCategoryTab) serializable);
            }
            GSProductCategoryTab gSProductCategoryTab = (GSProductCategoryTab) obj;
            if (gSProductCategoryTab != null) {
                return gSProductCategoryTab;
            }
        }
        return GSProductCategoryTab.INCOME;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenGsProductSelectionBinding inflate = ScreenGsProductSelectionBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.moneyfarm.sections.certificates.AbsGsProductFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initUI();
        observeData();
    }

    private final void initUI() {
        setToolbarTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16815getProductSelectionGsTitleJxLJQgU(), new MfSParam[0]));
        ScreenGsProductSelectionBinding screenGsProductSelectionBinding = this.binding;
        if (screenGsProductSelectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenGsProductSelectionBinding = null;
        }
        SegmentView segmentView = screenGsProductSelectionBinding.productSelectionSwitcher;
        EnumEntries<GSProductCategoryTab> entries = GSProductCategoryTab.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        int i = 0;
        for (Object obj : entries) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new UISegmentItem(isNotAttached.m4toTextrcJrKQc(((GSProductCategoryTab) obj).getLabelKey(), new MfSParam[0]), null, i, 0, 0, 24, null));
            i = i2;
        }
        segmentView.setSegmentItems(arrayList);
        segmentView.setActionOnClick(new Function2() { // from class: com.moneyfarm.sections.certificates.selection.ProductSelectionFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                Unit initUI$lambda$4$lambda$3;
                initUI$lambda$4$lambda$3 = ProductSelectionFragment.initUI$lambda$4$lambda$3(ProductSelectionFragment.this, ((Integer) obj2).intValue(), (UISegmentItem) obj3);
                return initUI$lambda$4$lambda$3;
            }
        });
        segmentView.setSelectedIndexValue(getInitialTab().ordinal());
        getViewModel().setGSProductType(getInitialTab());
        ScreenGsProductSelectionBinding screenGsProductSelectionBinding2 = this.binding;
        if (screenGsProductSelectionBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenGsProductSelectionBinding2 = null;
        }
        RecyclerView recyclerView = screenGsProductSelectionBinding2.productSelectionContent;
        recyclerView.setAdapter(this.productSelectionAdapter);
        recyclerView.setItemAnimator(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initUI$lambda$4$lambda$3(ProductSelectionFragment productSelectionFragment, int i, UISegmentItem uISegmentItem) {
        Intrinsics.checkNotNullParameter(uISegmentItem, "<unused var>");
        productSelectionFragment.getViewModel().setGSProductType((GSProductCategoryTab) GSProductCategoryTab.getEntries().get(i));
        return Unit.INSTANCE;
    }

    private final void observeData() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new ProductSelectionFragment$observeData$1(this, null), 3, null);
        getViewModel().getShowBottomSheetLiveEvent().observe(getViewLifecycleOwner(), this.mBottomSheetObserver);
        getViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new ProductSelectionFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.certificates.selection.ProductSelectionFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit observeData$lambda$6;
                observeData$lambda$6 = ProductSelectionFragment.observeData$lambda$6(ProductSelectionFragment.this, (AppRoute.RouteTo) obj);
                return observeData$lambda$6;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeData$lambda$6(ProductSelectionFragment productSelectionFragment, AppRoute.RouteTo routeTo) {
        AppRouter appRouter = productSelectionFragment.getAppRouter();
        Context requireContext = productSelectionFragment.requireContext();
        Intrinsics.checkNotNull(routeTo);
        AppRouter.navigateTo$default(appRouter, requireContext, routeTo, false, 4, null);
        return Unit.INSTANCE;
    }
}
