package com.moneyfarm.sections.productlist;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenProductListBinding;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.dashboard.shared.models.AdvantagesStoryRow;
import com.moneyfarm.sections.dashboard.shared.models.AlertRow;
import com.moneyfarm.sections.dashboard.shared.models.FaqsRow;
import com.moneyfarm.sections.dashboard.shared.models.HighlightedRow;
import com.moneyfarm.sections.dashboard.shared.models.InfoSmallCardRow;
import com.moneyfarm.sections.dashboard.shared.models.ProductListHeaderRow;
import com.moneyfarm.sections.dashboard.shared.models.SectionTitleRow;
import com.moneyfarm.sections.dashboard.shared.models.SelectionDetailedRow;
import com.moneyfarm.sections.dashboard.shared.utils.DashboardViewHolderDiffUtil;
import com.moneyfarm.sections.dashboard.shared.utils.DashboardViewHoldersDecoration;
import com.moneyfarm.sections.dashboard.shared.utils.ToolbarUtils;
import com.moneyfarm.sections.productlist.ProductListFragment;
import com.moneyfarm.sections.productlist.ProductListViewModel;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ProductListFragment.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0002,-B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u001a\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0012\u0010'\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\b\u0010*\u001a\u00020%H\u0002J\u0014\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R'\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u0019\u0010\u001a¨\u0006."}, d2 = {"Lcom/moneyfarm/sections/productlist/ProductListFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "mContactUsBottomSheet", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet;", "mBinding", "Lcom/moneyfarm/databinding/ScreenProductListBinding;", "mAdapter", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getMAdapter", "()Landroidx/recyclerview/widget/ListAdapter;", "mAdapter$delegate", "Lkotlin/Lazy;", "mProductListViewModel", "Lcom/moneyfarm/sections/productlist/ProductListViewModel;", "getMProductListViewModel", "()Lcom/moneyfarm/sections/productlist/ProductListViewModel;", "mProductListViewModel$delegate", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "customizeToolbar", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "update", "initAdapter", "Companion", "ViewHolderType", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductListFragment extends MfAbsFragment {
    private static final String EXTRA_DATA_SET = "EXTRA_DATA_SET";

    /* renamed from: mAdapter$delegate, reason: from kotlin metadata */
    private final Lazy mAdapter;

    /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
    private final Lazy mAppRouter;
    private ScreenProductListBinding mBinding;
    private final ContactUsBottomSheet mContactUsBottomSheet;

    /* renamed from: mProductListViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mProductListViewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ProductListFragment(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ProductListFragment() {
        this.mContactUsBottomSheet = new ContactUsBottomSheet(ContactUsBottomSheet.Holder.ProductList);
        this.mAdapter = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.productlist.ProductListFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ListAdapter initAdapter;
                initAdapter = ProductListFragment.this.initAdapter();
                return initAdapter;
            }
        });
        final ProductListFragment productListFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.productlist.ProductListFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mProductListViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ProductListViewModel>() { // from class: com.moneyfarm.sections.productlist.ProductListFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.productlist.ProductListViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ProductListViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ProductListViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        final ProductListFragment productListFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr = 0 == true ? 1 : 0;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.productlist.ProductListFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = productListFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), objArr, objArr2);
            }
        });
    }

    /* compiled from: ProductListFragment.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/productlist/ProductListFragment$Companion;", "", "<init>", "()V", ProductListFragment.EXTRA_DATA_SET, "", "newInstance", "Lcom/moneyfarm/sections/productlist/ProductListFragment;", "selectedDataset", "Lcom/moneyfarm/sections/productlist/ProductListViewModel$UIState$DataSet;", "getViewHolderType", "Lcom/moneyfarm/sections/productlist/ProductListFragment$ViewHolderType;", "item", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ ProductListFragment newInstance$default(Companion companion, ProductListViewModel.UIState.DataSet dataSet, int i, Object obj) {
            if ((i & 1) != 0) {
                dataSet = ProductListViewModel.UIState.DataSet.Discretionary;
            }
            return companion.newInstance(dataSet);
        }

        public final ProductListFragment newInstance(ProductListViewModel.UIState.DataSet selectedDataset) {
            Intrinsics.checkNotNullParameter(selectedDataset, "selectedDataset");
            ProductListFragment productListFragment = new ProductListFragment(null);
            productListFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(ProductListFragment.EXTRA_DATA_SET, Integer.valueOf(selectedDataset.ordinal()))));
            return productListFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ViewHolderType getViewHolderType(AbsDashboardViewHolderModel item) {
            if (item instanceof ActionCardRow) {
                return ViewHolderType.ActionCard;
            }
            if (item instanceof AdvantagesStoryRow) {
                return ViewHolderType.AdvantagesStory;
            }
            if (item instanceof AlertRow) {
                return ViewHolderType.Alert;
            }
            if (item instanceof FaqsRow) {
                return ViewHolderType.Faqs;
            }
            if (item instanceof HighlightedRow) {
                return ViewHolderType.Highlight;
            }
            if (item instanceof InfoSmallCardRow) {
                return ViewHolderType.InfoSmallCard;
            }
            if (item instanceof ProductListHeaderRow) {
                return ViewHolderType.ProductListHeader;
            }
            if (item instanceof SectionTitleRow) {
                return ViewHolderType.SectionTitle;
            }
            if (item instanceof SelectionDetailedRow) {
                return ViewHolderType.SelectionDetailed;
            }
            throw new IllegalArgumentException("View type not supported for item class: " + Reflection.getOrCreateKotlinClass(item.getClass()).getSimpleName());
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.ProductList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ProductListFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/productlist/ProductListFragment$ViewHolderType;", "", "<init>", "(Ljava/lang/String;I)V", "ActionCard", "AdvantagesStory", "Alert", "Faqs", "Highlight", "InfoSmallCard", "ProductListHeader", "SectionTitle", "SelectionDetailed", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ViewHolderType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ViewHolderType[] $VALUES;
        public static final ViewHolderType ActionCard = new ViewHolderType("ActionCard", 0);
        public static final ViewHolderType AdvantagesStory = new ViewHolderType("AdvantagesStory", 1);
        public static final ViewHolderType Alert = new ViewHolderType("Alert", 2);
        public static final ViewHolderType Faqs = new ViewHolderType("Faqs", 3);
        public static final ViewHolderType Highlight = new ViewHolderType("Highlight", 4);
        public static final ViewHolderType InfoSmallCard = new ViewHolderType("InfoSmallCard", 5);
        public static final ViewHolderType ProductListHeader = new ViewHolderType("ProductListHeader", 6);
        public static final ViewHolderType SectionTitle = new ViewHolderType("SectionTitle", 7);
        public static final ViewHolderType SelectionDetailed = new ViewHolderType("SelectionDetailed", 8);

        private static final /* synthetic */ ViewHolderType[] $values() {
            return new ViewHolderType[]{ActionCard, AdvantagesStory, Alert, Faqs, Highlight, InfoSmallCard, ProductListHeader, SectionTitle, SelectionDetailed};
        }

        public static EnumEntries<ViewHolderType> getEntries() {
            return $ENTRIES;
        }

        public static ViewHolderType valueOf(String str) {
            return (ViewHolderType) Enum.valueOf(ViewHolderType.class, str);
        }

        public static ViewHolderType[] values() {
            return (ViewHolderType[]) $VALUES.clone();
        }

        private ViewHolderType(String str, int i) {
        }

        static {
            ViewHolderType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ListAdapter<AbsDashboardViewHolderModel, RecyclerView.ViewHolder> getMAdapter() {
        return (ListAdapter) this.mAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductListViewModel getMProductListViewModel() {
        return (ProductListViewModel) this.mProductListViewModel.getValue();
    }

    private final AppRouter getMAppRouter() {
        return (AppRouter) this.mAppRouter.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenProductListBinding inflate = ScreenProductListBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.mBinding = inflate;
        ScreenProductListBinding screenProductListBinding = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            inflate = null;
        }
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        onInflateView(root);
        MfAbsFragment.setupToolbar$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13317getCreatePortfolioTopSectionTitleJxLJQgU(), new MfSParam[0]), false, 2, null);
        ScreenProductListBinding screenProductListBinding2 = this.mBinding;
        if (screenProductListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        } else {
            screenProductListBinding = screenProductListBinding2;
        }
        LinearLayout root2 = screenProductListBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        return root2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getMProductListViewModel().selectDataSet((ProductListViewModel.UIState.DataSet) ProductListViewModel.UIState.DataSet.getEntries().get(requireArguments().getInt(EXTRA_DATA_SET)));
        ScreenProductListBinding screenProductListBinding = this.mBinding;
        if (screenProductListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            screenProductListBinding = null;
        }
        RecyclerView recyclerView = screenProductListBinding.productListRecyclerView;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.addItemDecoration(new DashboardViewHoldersDecoration(context, new Function1() { // from class: com.moneyfarm.sections.productlist.ProductListFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ProductListFragment.ViewHolderType onViewCreated$lambda$3$lambda$1;
                onViewCreated$lambda$3$lambda$1 = ProductListFragment.onViewCreated$lambda$3$lambda$1(((Integer) obj).intValue());
                return onViewCreated$lambda$3$lambda$1;
            }
        }, new Function2() { // from class: com.moneyfarm.sections.productlist.ProductListFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DashboardViewHoldersDecoration.Spacing onViewCreated$lambda$3$lambda$2;
                onViewCreated$lambda$3$lambda$2 = ProductListFragment.onViewCreated$lambda$3$lambda$2((ProductListFragment.ViewHolderType) obj, (ProductListFragment.ViewHolderType) obj2);
                return onViewCreated$lambda$3$lambda$2;
            }
        }));
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 1, false));
        recyclerView.setAdapter(getMAdapter());
        getMProductListViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new ProductListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.productlist.ProductListFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$4;
                onViewCreated$lambda$4 = ProductListFragment.onViewCreated$lambda$4(ProductListFragment.this, (AppRoute.RouteTo) obj);
                return onViewCreated$lambda$4;
            }
        }));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ProductListFragment$onViewCreated$3(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new ProductListFragment$onViewCreated$4(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ViewHolderType onViewCreated$lambda$3$lambda$1(int i) {
        return (ViewHolderType) ViewHolderType.getEntries().get(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DashboardViewHoldersDecoration.Spacing onViewCreated$lambda$3$lambda$2(ViewHolderType currentItemType, ViewHolderType viewHolderType) {
        Intrinsics.checkNotNullParameter(currentItemType, "currentItemType");
        if (currentItemType == ViewHolderType.ProductListHeader) {
            return DashboardViewHoldersDecoration.Spacing.None.INSTANCE;
        }
        if (currentItemType == ViewHolderType.SectionTitle) {
            return DashboardViewHoldersDecoration.Spacing.S.INSTANCE;
        }
        if (viewHolderType == ViewHolderType.SectionTitle) {
            return DashboardViewHoldersDecoration.Spacing.XL.INSTANCE;
        }
        if (currentItemType == ViewHolderType.SelectionDetailed && viewHolderType == ViewHolderType.SelectionDetailed) {
            return DashboardViewHoldersDecoration.Spacing.XXS.INSTANCE;
        }
        if (currentItemType != ViewHolderType.InfoSmallCard && currentItemType != ViewHolderType.ActionCard) {
            return viewHolderType == ViewHolderType.Alert ? DashboardViewHoldersDecoration.Spacing.M.INSTANCE : DashboardViewHoldersDecoration.Spacing.XL.INSTANCE;
        }
        return DashboardViewHoldersDecoration.Spacing.XS.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4(ProductListFragment productListFragment, AppRoute.RouteTo routeTo) {
        AppRouter mAppRouter = productListFragment.getMAppRouter();
        Context requireContext = productListFragment.requireContext();
        Intrinsics.checkNotNull(routeTo);
        AppRouter.navigateTo$default(mAppRouter, requireContext, routeTo, false, 4, null);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.MfAbsFragment
    public void customizeToolbar(Toolbar toolbar) {
        final Toolbar toolbar2 = ToolbarUtils.setupForTitle$default(ToolbarUtils.INSTANCE, toolbar, 0, 1, null);
        if (toolbar2 != null) {
            toolbar2.inflateMenu(R.menu.product_list);
            MenuItem findItem = toolbar2.getMenu().findItem(R.id.action_talk_to_us);
            ContactUsBottomSheet contactUsBottomSheet = this.mContactUsBottomSheet;
            Context context = toolbar2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            contactUsBottomSheet.bind(context, findItem);
            toolbar2.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.productlist.ProductListFragment$$ExternalSyntheticLambda4
                @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean customizeToolbar$lambda$7$lambda$6;
                    customizeToolbar$lambda$7$lambda$6 = ProductListFragment.customizeToolbar$lambda$7$lambda$6(ProductListFragment.this, toolbar2, menuItem);
                    return customizeToolbar$lambda$7$lambda$6;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean customizeToolbar$lambda$7$lambda$6(ProductListFragment productListFragment, Toolbar toolbar, MenuItem menuItem) {
        ContactUsBottomSheet contactUsBottomSheet = productListFragment.mContactUsBottomSheet;
        Context context = toolbar.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return contactUsBottomSheet.handleMenuItem(context, menuItem.getItemId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void update() {
        getMProductListViewModel().fetchContents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ListAdapter<AbsDashboardViewHolderModel, RecyclerView.ViewHolder> initAdapter() {
        return new ProductListFragment$initAdapter$1(this, DashboardViewHolderDiffUtil.INSTANCE);
    }
}
