package com.moneyfarm.sections.dashboard.explore;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenExploreBinding;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.explore.ExploreFragment;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.dashboard.shared.models.AlertRow;
import com.moneyfarm.sections.dashboard.shared.models.ExploreCustomHeaderRow;
import com.moneyfarm.sections.dashboard.shared.models.FaqsRow;
import com.moneyfarm.sections.dashboard.shared.models.InfoSmallCardRow;
import com.moneyfarm.sections.dashboard.shared.models.MediumCardRow;
import com.moneyfarm.sections.dashboard.shared.models.PageHeaderRow;
import com.moneyfarm.sections.dashboard.shared.models.ProductInterestsRow;
import com.moneyfarm.sections.dashboard.shared.models.SectionTitleRow;
import com.moneyfarm.sections.dashboard.shared.models.SelectionDetailedRow;
import com.moneyfarm.sections.dashboard.shared.utils.DashboardViewHolderDiffUtil;
import com.moneyfarm.sections.dashboard.shared.utils.DashboardViewHoldersDecoration;
import com.moneyfarm.sections.dashboard.shared.utils.ToolbarUtils;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderActionCard;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderAlert;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderExploreCustomHeader;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderFaqs;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderInfoSmallCard;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderMediumCard;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPageHeader;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderProductInterests;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderSectionTitle;
import com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderSelectionDetailed;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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

/* compiled from: ExploreFragment.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 12\u00020\u0001:\u000212B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J$\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u001a\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0012\u0010)\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0006\u0010,\u001a\u00020'J\u0006\u0010-\u001a\u00020'J\u0010\u0010.\u001a\u00020'2\b\u0010/\u001a\u0004\u0018\u00010\u001dJ\u0014\u00100\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R'\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/moneyfarm/sections/dashboard/explore/ExploreFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "getTitle", "", "mBinding", "Lcom/moneyfarm/databinding/ScreenExploreBinding;", "mAdapter", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getMAdapter", "()Landroidx/recyclerview/widget/ListAdapter;", "mAdapter$delegate", "Lkotlin/Lazy;", "mExploreViewModel", "Lcom/moneyfarm/sections/dashboard/explore/ExploreViewModel;", "getMExploreViewModel", "()Lcom/moneyfarm/sections/dashboard/explore/ExploreViewModel;", "mExploreViewModel$delegate", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "mCustomHeaderRow", "Lcom/moneyfarm/sections/dashboard/shared/models/ExploreCustomHeaderRow;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "customizeToolbar", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "scrollToTop", "update", "setCustomHeader", "row", "initAdapter", "Companion", "ViewHolderType", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ExploreFragment extends MfAbsFragment {

    /* renamed from: mAdapter$delegate, reason: from kotlin metadata */
    private final Lazy mAdapter = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ListAdapter initAdapter;
            initAdapter = ExploreFragment.this.initAdapter();
            return initAdapter;
        }
    });

    /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
    private final Lazy mAppRouter;
    private ScreenExploreBinding mBinding;
    private ExploreCustomHeaderRow mCustomHeaderRow;

    /* renamed from: mExploreViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mExploreViewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public ExploreFragment() {
        final ExploreFragment exploreFragment = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mExploreViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ExploreViewModel>() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreFragment$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.dashboard.explore.ExploreViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ExploreViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        final ExploreFragment exploreFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr = 0 == true ? 1 : 0;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = exploreFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), objArr, objArr2);
            }
        });
    }

    /* compiled from: ExploreFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/explore/ExploreFragment$Companion;", "", "<init>", "()V", "getViewHolderType", "Lcom/moneyfarm/sections/dashboard/explore/ExploreFragment$ViewHolderType;", "item", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ViewHolderType getViewHolderType(AbsDashboardViewHolderModel item) {
            if (item instanceof ActionCardRow) {
                return ViewHolderType.ActionCard;
            }
            if (item instanceof FaqsRow) {
                return ViewHolderType.Faqs;
            }
            if (item instanceof ExploreCustomHeaderRow) {
                return ViewHolderType.ExploreCustomHeader;
            }
            if (item instanceof PageHeaderRow) {
                return ViewHolderType.ExploreHeader;
            }
            if (item instanceof InfoSmallCardRow) {
                return ViewHolderType.InfoSmallCard;
            }
            if (item instanceof MediumCardRow) {
                return ViewHolderType.MediumCard;
            }
            if (item instanceof ProductInterestsRow) {
                return ViewHolderType.ProductInterests;
            }
            if (item instanceof SectionTitleRow) {
                return ViewHolderType.SectionTitle;
            }
            if (item instanceof SelectionDetailedRow) {
                return ViewHolderType.SelectionDetailed;
            }
            if (item instanceof AlertRow) {
                return ViewHolderType.Alert;
            }
            throw new IllegalArgumentException("View type not supported for item class: " + Reflection.getOrCreateKotlinClass(item.getClass()).getSimpleName());
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.Explore;
    }

    @Override // com.moneyfarm.MfAbsFragment
    public CharSequence getTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13952getHomeTabExploreJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ExploreFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/dashboard/explore/ExploreFragment$ViewHolderType;", "", "<init>", "(Ljava/lang/String;I)V", "ActionCard", "Faqs", "ExploreCustomHeader", "ExploreHeader", "InfoSmallCard", "MediumCard", "ProductInterests", "SectionTitle", "SelectionDetailed", "Alert", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ViewHolderType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ViewHolderType[] $VALUES;
        public static final ViewHolderType ActionCard = new ViewHolderType("ActionCard", 0);
        public static final ViewHolderType Faqs = new ViewHolderType("Faqs", 1);
        public static final ViewHolderType ExploreCustomHeader = new ViewHolderType("ExploreCustomHeader", 2);
        public static final ViewHolderType ExploreHeader = new ViewHolderType("ExploreHeader", 3);
        public static final ViewHolderType InfoSmallCard = new ViewHolderType("InfoSmallCard", 4);
        public static final ViewHolderType MediumCard = new ViewHolderType("MediumCard", 5);
        public static final ViewHolderType ProductInterests = new ViewHolderType("ProductInterests", 6);
        public static final ViewHolderType SectionTitle = new ViewHolderType("SectionTitle", 7);
        public static final ViewHolderType SelectionDetailed = new ViewHolderType("SelectionDetailed", 8);
        public static final ViewHolderType Alert = new ViewHolderType("Alert", 9);

        private static final /* synthetic */ ViewHolderType[] $values() {
            return new ViewHolderType[]{ActionCard, Faqs, ExploreCustomHeader, ExploreHeader, InfoSmallCard, MediumCard, ProductInterests, SectionTitle, SelectionDetailed, Alert};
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
    public final ExploreViewModel getMExploreViewModel() {
        return (ExploreViewModel) this.mExploreViewModel.getValue();
    }

    private final AppRouter getMAppRouter() {
        return (AppRouter) this.mAppRouter.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenExploreBinding inflate = ScreenExploreBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.mBinding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            inflate = null;
        }
        FrameLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ScreenExploreBinding screenExploreBinding = this.mBinding;
        if (screenExploreBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            screenExploreBinding = null;
        }
        RecyclerView recyclerView = screenExploreBinding.exploreRecyclerView;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.addItemDecoration(new DashboardViewHoldersDecoration(context, new Function1() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ExploreFragment.ViewHolderType onViewCreated$lambda$3$lambda$1;
                onViewCreated$lambda$3$lambda$1 = ExploreFragment.onViewCreated$lambda$3$lambda$1(((Integer) obj).intValue());
                return onViewCreated$lambda$3$lambda$1;
            }
        }, new Function2() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DashboardViewHoldersDecoration.Spacing onViewCreated$lambda$3$lambda$2;
                onViewCreated$lambda$3$lambda$2 = ExploreFragment.onViewCreated$lambda$3$lambda$2((ExploreFragment.ViewHolderType) obj, (ExploreFragment.ViewHolderType) obj2);
                return onViewCreated$lambda$3$lambda$2;
            }
        }));
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 1, false));
        recyclerView.setAdapter(getMAdapter());
        getMExploreViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new ExploreFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.dashboard.explore.ExploreFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$4;
                onViewCreated$lambda$4 = ExploreFragment.onViewCreated$lambda$4(ExploreFragment.this, (AppRoute.RouteTo) obj);
                return onViewCreated$lambda$4;
            }
        }));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ExploreFragment$onViewCreated$3(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new ExploreFragment$onViewCreated$4(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ViewHolderType onViewCreated$lambda$3$lambda$1(int i) {
        return (ViewHolderType) ViewHolderType.getEntries().get(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DashboardViewHoldersDecoration.Spacing onViewCreated$lambda$3$lambda$2(ViewHolderType currentItemType, ViewHolderType viewHolderType) {
        Intrinsics.checkNotNullParameter(currentItemType, "currentItemType");
        return currentItemType == ViewHolderType.ExploreHeader ? DashboardViewHoldersDecoration.Spacing.None.INSTANCE : currentItemType == ViewHolderType.SectionTitle ? DashboardViewHoldersDecoration.Spacing.S.INSTANCE : viewHolderType == ViewHolderType.SectionTitle ? DashboardViewHoldersDecoration.Spacing.XL.INSTANCE : ((currentItemType == ViewHolderType.SelectionDetailed && viewHolderType == ViewHolderType.SelectionDetailed) || viewHolderType == ViewHolderType.Alert) ? DashboardViewHoldersDecoration.Spacing.XXS.INSTANCE : currentItemType == ViewHolderType.InfoSmallCard ? DashboardViewHoldersDecoration.Spacing.XS.INSTANCE : DashboardViewHoldersDecoration.Spacing.XL.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4(ExploreFragment exploreFragment, AppRoute.RouteTo routeTo) {
        AppRouter mAppRouter = exploreFragment.getMAppRouter();
        Context requireContext = exploreFragment.requireContext();
        Intrinsics.checkNotNull(routeTo);
        AppRouter.navigateTo$default(mAppRouter, requireContext, routeTo, false, 4, null);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.MfAbsFragment
    public void customizeToolbar(Toolbar toolbar) {
        ToolbarUtils.setupForTitle$default(ToolbarUtils.INSTANCE, toolbar, 0, 1, null);
    }

    public final void scrollToTop() {
        ScreenExploreBinding screenExploreBinding = this.mBinding;
        if (screenExploreBinding != null) {
            if (screenExploreBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                screenExploreBinding = null;
            }
            screenExploreBinding.exploreRecyclerView.smoothScrollToPosition(0);
        }
    }

    public final void update() {
        ExploreViewModel mExploreViewModel = getMExploreViewModel();
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        mExploreViewModel.fetchContents(requireContext, this.mCustomHeaderRow);
    }

    public final void setCustomHeader(ExploreCustomHeaderRow row) {
        this.mCustomHeaderRow = row;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ListAdapter<AbsDashboardViewHolderModel, RecyclerView.ViewHolder> initAdapter() {
        final DashboardViewHolderDiffUtil dashboardViewHolderDiffUtil = DashboardViewHolderDiffUtil.INSTANCE;
        return new ListAdapter<AbsDashboardViewHolderModel, RecyclerView.ViewHolder>(dashboardViewHolderDiffUtil) { // from class: com.moneyfarm.sections.dashboard.explore.ExploreFragment$initAdapter$1

            /* compiled from: ExploreFragment.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[ExploreFragment.ViewHolderType.values().length];
                    try {
                        iArr[ExploreFragment.ViewHolderType.ActionCard.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[ExploreFragment.ViewHolderType.Faqs.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[ExploreFragment.ViewHolderType.ExploreCustomHeader.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[ExploreFragment.ViewHolderType.ExploreHeader.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[ExploreFragment.ViewHolderType.InfoSmallCard.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[ExploreFragment.ViewHolderType.MediumCard.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    try {
                        iArr[ExploreFragment.ViewHolderType.ProductInterests.ordinal()] = 7;
                    } catch (NoSuchFieldError unused7) {
                    }
                    try {
                        iArr[ExploreFragment.ViewHolderType.SectionTitle.ordinal()] = 8;
                    } catch (NoSuchFieldError unused8) {
                    }
                    try {
                        iArr[ExploreFragment.ViewHolderType.SelectionDetailed.ordinal()] = 9;
                    } catch (NoSuchFieldError unused9) {
                    }
                    try {
                        iArr[ExploreFragment.ViewHolderType.Alert.ordinal()] = 10;
                    } catch (NoSuchFieldError unused10) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(dashboardViewHolderDiffUtil);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemViewType(int position) {
                ExploreFragment.ViewHolderType viewHolderType;
                ExploreFragment.Companion companion = ExploreFragment.INSTANCE;
                AbsDashboardViewHolderModel item = getItem(position);
                Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
                viewHolderType = companion.getViewHolderType(item);
                return viewHolderType.ordinal();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                switch (WhenMappings.$EnumSwitchMapping$0[((ExploreFragment.ViewHolderType) ExploreFragment.ViewHolderType.getEntries().get(viewType)).ordinal()]) {
                    case 1:
                        return ViewHolderActionCard.INSTANCE.get(parent);
                    case 2:
                        return ViewHolderFaqs.Companion.get(parent);
                    case 3:
                        return ViewHolderExploreCustomHeader.INSTANCE.get(parent);
                    case 4:
                        return ViewHolderPageHeader.INSTANCE.get(parent);
                    case 5:
                        return ViewHolderInfoSmallCard.Companion.get(parent);
                    case 6:
                        return ViewHolderMediumCard.Companion.get(parent);
                    case 7:
                        return ViewHolderProductInterests.Companion.get(parent);
                    case 8:
                        return ViewHolderSectionTitle.INSTANCE.get(parent);
                    case 9:
                        return ViewHolderSelectionDetailed.INSTANCE.get(parent);
                    case 10:
                        return ViewHolderAlert.INSTANCE.get(parent);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                ExploreViewModel mExploreViewModel;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (holder instanceof ViewHolderActionCard) {
                    AbsDashboardViewHolderModel item = getItem(position);
                    Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ActionCardRow");
                    ((ViewHolderActionCard) holder).bind((ActionCardRow) item);
                    return;
                }
                if (holder instanceof ViewHolderFaqs) {
                    AbsDashboardViewHolderModel item2 = getItem(position);
                    Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.FaqsRow");
                    ((ViewHolderFaqs) holder).setItem((FaqsRow) item2);
                    return;
                }
                if (holder instanceof ViewHolderExploreCustomHeader) {
                    AbsDashboardViewHolderModel item3 = getItem(position);
                    Intrinsics.checkNotNull(item3, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ExploreCustomHeaderRow");
                    mExploreViewModel = ExploreFragment.this.getMExploreViewModel();
                    ((ViewHolderExploreCustomHeader) holder).setItem((ExploreCustomHeaderRow) item3, new ExploreFragment$initAdapter$1$onBindViewHolder$1(mExploreViewModel));
                    return;
                }
                if (holder instanceof ViewHolderPageHeader) {
                    AbsDashboardViewHolderModel item4 = getItem(position);
                    Intrinsics.checkNotNull(item4, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.PageHeaderRow");
                    ((ViewHolderPageHeader) holder).setItem((PageHeaderRow) item4);
                    return;
                }
                if (holder instanceof ViewHolderSelectionDetailed) {
                    AbsDashboardViewHolderModel item5 = getItem(position);
                    Intrinsics.checkNotNull(item5, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.SelectionDetailedRow");
                    ((ViewHolderSelectionDetailed) holder).setItem((SelectionDetailedRow) item5);
                    return;
                }
                if (holder instanceof ViewHolderInfoSmallCard) {
                    AbsDashboardViewHolderModel item6 = getItem(position);
                    Intrinsics.checkNotNull(item6, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.InfoSmallCardRow");
                    ((ViewHolderInfoSmallCard) holder).bind((InfoSmallCardRow) item6);
                    return;
                }
                if (holder instanceof ViewHolderMediumCard) {
                    AbsDashboardViewHolderModel item7 = getItem(position);
                    Intrinsics.checkNotNull(item7, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.MediumCardRow");
                    ((ViewHolderMediumCard) holder).bind((MediumCardRow) item7);
                    return;
                }
                if (holder instanceof ViewHolderProductInterests) {
                    AbsDashboardViewHolderModel item8 = getItem(position);
                    Intrinsics.checkNotNull(item8, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.ProductInterestsRow");
                    ((ViewHolderProductInterests) holder).setProducts((ProductInterestsRow) item8);
                } else if (holder instanceof ViewHolderSectionTitle) {
                    AbsDashboardViewHolderModel item9 = getItem(position);
                    Intrinsics.checkNotNull(item9, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.SectionTitleRow");
                    ((ViewHolderSectionTitle) holder).setItem((SectionTitleRow) item9);
                } else if (holder instanceof ViewHolderAlert) {
                    AbsDashboardViewHolderModel item10 = getItem(position);
                    Intrinsics.checkNotNull(item10, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.shared.models.AlertRow");
                    ((ViewHolderAlert) holder).setItem((AlertRow) item10);
                }
            }
        };
    }
}
