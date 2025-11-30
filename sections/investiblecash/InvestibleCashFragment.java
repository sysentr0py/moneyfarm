package com.moneyfarm.sections.investiblecash;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenInvestibleCashBinding;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.dashboard.shared.utils.DashboardViewHoldersDecoration;
import com.moneyfarm.sections.investiblecash.InvestibleCashFragment;
import com.moneyfarm.sections.investiblecash.models.AbsInvestibleCashUiModel;
import com.moneyfarm.sections.investiblecash.models.CardUiModel;
import com.moneyfarm.sections.investiblecash.models.HeaderUiModel;
import com.moneyfarm.sections.investiblecash.models.NotificationUiModel;
import com.moneyfarm.sections.investiblecash.models.SectionTitleUiModel;
import com.moneyfarm.sections.investiblecash.models.SubsectionTitleUiModel;
import com.moneyfarm.sections.investiblecash.viewholders.ViewHolderCard;
import com.moneyfarm.sections.investiblecash.viewholders.ViewHolderHeader;
import com.moneyfarm.sections.investiblecash.viewholders.ViewHolderNotification;
import com.moneyfarm.sections.investiblecash.viewholders.ViewHolderSectionTitle;
import com.moneyfarm.sections.investiblecash.viewholders.ViewHolderSubsectionTitle;
import defpackage.isNotAttached;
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

/* compiled from: InvestibleCashFragment.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 *2\u00020\u0001:\u0002*+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010\"\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0014\u0010%\u001a\u00020 *\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J\u0014\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0002R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0014\u0010\u0015¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/InvestibleCashFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "vm", "Lcom/moneyfarm/sections/investiblecash/InvestibleCashViewModel;", "getVm", "()Lcom/moneyfarm/sections/investiblecash/InvestibleCashViewModel;", "vm$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenInvestibleCashBinding;", "contactUsBottomSheet", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet;", "adapter", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/moneyfarm/sections/investiblecash/models/AbsInvestibleCashUiModel;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getAdapter", "()Landroidx/recyclerview/widget/ListAdapter;", "adapter$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "customizeToolbar", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "setIsRefreshing", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "refreshing", "", "initAdapter", "Companion", "ViewHolderType", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InvestibleCashFragment extends MfAbsFragment {

    /* renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;
    private ScreenInvestibleCashBinding binding;
    private final ContactUsBottomSheet contactUsBottomSheet;

    /* renamed from: vm$delegate, reason: from kotlin metadata */
    private final Lazy vm;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public InvestibleCashFragment() {
        final InvestibleCashFragment investibleCashFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.vm = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InvestibleCashViewModel>() { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.investiblecash.InvestibleCashViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final InvestibleCashViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(InvestibleCashViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.contactUsBottomSheet = new ContactUsBottomSheet(ContactUsBottomSheet.Holder.ProductList);
        this.adapter = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ListAdapter initAdapter;
                initAdapter = InvestibleCashFragment.this.initAdapter();
                return initAdapter;
            }
        });
    }

    /* compiled from: InvestibleCashFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/InvestibleCashFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/investiblecash/InvestibleCashFragment;", "getViewHolderType", "Lcom/moneyfarm/sections/investiblecash/InvestibleCashFragment$ViewHolderType;", "item", "Lcom/moneyfarm/sections/investiblecash/models/AbsInvestibleCashUiModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InvestibleCashFragment newInstance() {
            return new InvestibleCashFragment();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ViewHolderType getViewHolderType(AbsInvestibleCashUiModel item) {
            if (item instanceof CardUiModel) {
                return ViewHolderType.Card;
            }
            if (item instanceof HeaderUiModel) {
                return ViewHolderType.Header;
            }
            if (item instanceof NotificationUiModel) {
                return ViewHolderType.Notification;
            }
            if (item instanceof SectionTitleUiModel) {
                return ViewHolderType.SectionTitle;
            }
            if (item instanceof SubsectionTitleUiModel) {
                return ViewHolderType.SubsectionTitle;
            }
            throw new IllegalArgumentException("View type not supported for item class: " + Reflection.getOrCreateKotlinClass(item.getClass()).getSimpleName());
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.InvestibleCash;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: InvestibleCashFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/InvestibleCashFragment$ViewHolderType;", "", "<init>", "(Ljava/lang/String;I)V", "Card", "Header", "Notification", "SectionTitle", "SubsectionTitle", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ViewHolderType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ViewHolderType[] $VALUES;
        public static final ViewHolderType Card = new ViewHolderType("Card", 0);
        public static final ViewHolderType Header = new ViewHolderType("Header", 1);
        public static final ViewHolderType Notification = new ViewHolderType("Notification", 2);
        public static final ViewHolderType SectionTitle = new ViewHolderType("SectionTitle", 3);
        public static final ViewHolderType SubsectionTitle = new ViewHolderType("SubsectionTitle", 4);

        private static final /* synthetic */ ViewHolderType[] $values() {
            return new ViewHolderType[]{Card, Header, Notification, SectionTitle, SubsectionTitle};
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
    public final InvestibleCashViewModel getVm() {
        return (InvestibleCashViewModel) this.vm.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ListAdapter<AbsInvestibleCashUiModel, RecyclerView.ViewHolder> getAdapter() {
        return (ListAdapter) this.adapter.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenInvestibleCashBinding inflate = ScreenInvestibleCashBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ScreenInvestibleCashBinding screenInvestibleCashBinding = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        onInflateView(root);
        MfAbsFragment.setupToolbar$default(this, getVm().getToolbarTitle(), false, 2, null);
        ScreenInvestibleCashBinding screenInvestibleCashBinding2 = this.binding;
        if (screenInvestibleCashBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenInvestibleCashBinding = screenInvestibleCashBinding2;
        }
        LinearLayout root2 = screenInvestibleCashBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        return root2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        customizeToolbar(getToolbar());
        ScreenInvestibleCashBinding screenInvestibleCashBinding = this.binding;
        ScreenInvestibleCashBinding screenInvestibleCashBinding2 = null;
        if (screenInvestibleCashBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenInvestibleCashBinding = null;
        }
        RecyclerView recyclerView = screenInvestibleCashBinding.investibleCashRecyclerView;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.addItemDecoration(new DashboardViewHoldersDecoration(context, new Function1() { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                InvestibleCashFragment.ViewHolderType onViewCreated$lambda$3$lambda$1;
                onViewCreated$lambda$3$lambda$1 = InvestibleCashFragment.onViewCreated$lambda$3$lambda$1(((Integer) obj).intValue());
                return onViewCreated$lambda$3$lambda$1;
            }
        }, new Function2() { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DashboardViewHoldersDecoration.Spacing onViewCreated$lambda$3$lambda$2;
                onViewCreated$lambda$3$lambda$2 = InvestibleCashFragment.onViewCreated$lambda$3$lambda$2((InvestibleCashFragment.ViewHolderType) obj, (InvestibleCashFragment.ViewHolderType) obj2);
                return onViewCreated$lambda$3$lambda$2;
            }
        }));
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 1, false));
        recyclerView.setAdapter(getAdapter());
        ScreenInvestibleCashBinding screenInvestibleCashBinding3 = this.binding;
        if (screenInvestibleCashBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenInvestibleCashBinding3 = null;
        }
        SwipeRefreshLayout swipeRefreshLayout = screenInvestibleCashBinding3.investibleCashRecyclerViewRefresh;
        Intrinsics.checkNotNull(swipeRefreshLayout);
        isNotAttached.customize(swipeRefreshLayout);
        setIsRefreshing(swipeRefreshLayout, false);
        getVm().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new InvestibleCashFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$5;
                onViewCreated$lambda$5 = InvestibleCashFragment.onViewCreated$lambda$5(InvestibleCashFragment.this, (AppRoute.RouteTo) obj);
                return onViewCreated$lambda$5;
            }
        }));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new InvestibleCashFragment$onViewCreated$4(this, null), 3, null);
        ScreenInvestibleCashBinding screenInvestibleCashBinding4 = this.binding;
        if (screenInvestibleCashBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenInvestibleCashBinding2 = screenInvestibleCashBinding4;
        }
        SwipeRefreshLayout investibleCashRecyclerViewRefresh = screenInvestibleCashBinding2.investibleCashRecyclerViewRefresh;
        Intrinsics.checkNotNullExpressionValue(investibleCashRecyclerViewRefresh, "investibleCashRecyclerViewRefresh");
        setIsRefreshing(investibleCashRecyclerViewRefresh, true);
        getVm().fetchContents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ViewHolderType onViewCreated$lambda$3$lambda$1(int i) {
        return (ViewHolderType) ViewHolderType.getEntries().get(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DashboardViewHoldersDecoration.Spacing onViewCreated$lambda$3$lambda$2(ViewHolderType currentItemType, ViewHolderType viewHolderType) {
        Intrinsics.checkNotNullParameter(currentItemType, "currentItemType");
        return currentItemType == ViewHolderType.SubsectionTitle ? DashboardViewHoldersDecoration.Spacing.S.INSTANCE : (currentItemType == ViewHolderType.Card && viewHolderType == ViewHolderType.Card) ? DashboardViewHoldersDecoration.Spacing.S.INSTANCE : (currentItemType == ViewHolderType.Notification && viewHolderType == ViewHolderType.Card) ? DashboardViewHoldersDecoration.Spacing.S.INSTANCE : DashboardViewHoldersDecoration.Spacing.L.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$5(InvestibleCashFragment investibleCashFragment, AppRoute.RouteTo routeTo) {
        AppRouter appRouter = investibleCashFragment.getAppRouter();
        ScreenInvestibleCashBinding screenInvestibleCashBinding = investibleCashFragment.binding;
        if (screenInvestibleCashBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenInvestibleCashBinding = null;
        }
        Context context = screenInvestibleCashBinding.getRoot().getContext();
        Intrinsics.checkNotNull(routeTo);
        AppRouter.navigateTo$default(appRouter, context, routeTo, false, 4, null);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.MfAbsFragment
    public void customizeToolbar(final Toolbar toolbar) {
        if (toolbar != null) {
            toolbar.inflateMenu(R.menu.investible_cash_menu);
            ContactUsBottomSheet contactUsBottomSheet = this.contactUsBottomSheet;
            Context context = toolbar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            contactUsBottomSheet.bind(context, toolbar.getMenu().findItem(R.id.action_talk_to_us));
            toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashFragment$$ExternalSyntheticLambda0
                @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean customizeToolbar$lambda$7$lambda$6;
                    customizeToolbar$lambda$7$lambda$6 = InvestibleCashFragment.customizeToolbar$lambda$7$lambda$6(InvestibleCashFragment.this, toolbar, menuItem);
                    return customizeToolbar$lambda$7$lambda$6;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean customizeToolbar$lambda$7$lambda$6(InvestibleCashFragment investibleCashFragment, Toolbar toolbar, MenuItem menuItem) {
        ContactUsBottomSheet contactUsBottomSheet = investibleCashFragment.contactUsBottomSheet;
        Context context = toolbar.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return contactUsBottomSheet.handleMenuItem(context, menuItem.getItemId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setIsRefreshing(SwipeRefreshLayout swipeRefreshLayout, boolean z) {
        swipeRefreshLayout.setRefreshing(z);
        swipeRefreshLayout.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.moneyfarm.sections.investiblecash.InvestibleCashFragment$initAdapter$2] */
    public final ListAdapter<AbsInvestibleCashUiModel, RecyclerView.ViewHolder> initAdapter() {
        final ?? r0 = new DiffUtil.ItemCallback<AbsInvestibleCashUiModel>() { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashFragment$initAdapter$2
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public boolean areItemsTheSame(AbsInvestibleCashUiModel oldItem, AbsInvestibleCashUiModel newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public boolean areContentsTheSame(AbsInvestibleCashUiModel oldItem, AbsInvestibleCashUiModel newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }
        };
        return new ListAdapter<AbsInvestibleCashUiModel, RecyclerView.ViewHolder>(r0) { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashFragment$initAdapter$1

            /* compiled from: InvestibleCashFragment.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[InvestibleCashFragment.ViewHolderType.values().length];
                    try {
                        iArr[InvestibleCashFragment.ViewHolderType.Card.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[InvestibleCashFragment.ViewHolderType.Header.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[InvestibleCashFragment.ViewHolderType.Notification.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[InvestibleCashFragment.ViewHolderType.SectionTitle.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[InvestibleCashFragment.ViewHolderType.SubsectionTitle.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(r0);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemViewType(int position) {
                InvestibleCashFragment.ViewHolderType viewHolderType;
                InvestibleCashFragment.Companion companion = InvestibleCashFragment.INSTANCE;
                AbsInvestibleCashUiModel item = getItem(position);
                Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
                viewHolderType = companion.getViewHolderType(item);
                return viewHolderType.ordinal();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i = WhenMappings.$EnumSwitchMapping$0[((InvestibleCashFragment.ViewHolderType) InvestibleCashFragment.ViewHolderType.getEntries().get(viewType)).ordinal()];
                if (i == 1) {
                    return ViewHolderCard.Companion.get(parent);
                }
                if (i == 2) {
                    return ViewHolderHeader.INSTANCE.get(parent);
                }
                if (i == 3) {
                    return ViewHolderNotification.INSTANCE.get(parent);
                }
                if (i == 4) {
                    return ViewHolderSectionTitle.INSTANCE.get(parent);
                }
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                return ViewHolderSubsectionTitle.INSTANCE.get(parent);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                InvestibleCashViewModel vm;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (holder instanceof ViewHolderCard) {
                    AbsInvestibleCashUiModel item = getItem(position);
                    Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.moneyfarm.sections.investiblecash.models.CardUiModel");
                    ((ViewHolderCard) holder).bind((CardUiModel) item);
                    return;
                }
                if (holder instanceof ViewHolderHeader) {
                    AbsInvestibleCashUiModel item2 = getItem(position);
                    Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type com.moneyfarm.sections.investiblecash.models.HeaderUiModel");
                    vm = InvestibleCashFragment.this.getVm();
                    ((ViewHolderHeader) holder).bind((HeaderUiModel) item2, new InvestibleCashFragment$initAdapter$1$onBindViewHolder$1(vm));
                    return;
                }
                if (holder instanceof ViewHolderNotification) {
                    AbsInvestibleCashUiModel item3 = getItem(position);
                    Intrinsics.checkNotNull(item3, "null cannot be cast to non-null type com.moneyfarm.sections.investiblecash.models.NotificationUiModel");
                    ((ViewHolderNotification) holder).bind((NotificationUiModel) item3);
                } else if (holder instanceof ViewHolderSectionTitle) {
                    AbsInvestibleCashUiModel item4 = getItem(position);
                    Intrinsics.checkNotNull(item4, "null cannot be cast to non-null type com.moneyfarm.sections.investiblecash.models.SectionTitleUiModel");
                    ((ViewHolderSectionTitle) holder).bind((SectionTitleUiModel) item4);
                } else if (holder instanceof ViewHolderSubsectionTitle) {
                    AbsInvestibleCashUiModel item5 = getItem(position);
                    Intrinsics.checkNotNull(item5, "null cannot be cast to non-null type com.moneyfarm.sections.investiblecash.models.SubsectionTitleUiModel");
                    ((ViewHolderSubsectionTitle) holder).bind((SubsectionTitleUiModel) item5);
                }
            }
        };
    }
}
