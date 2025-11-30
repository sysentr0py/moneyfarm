package com.moneyfarm.sections.instrument.order.history;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import androidx.recyclerview.widget.RecyclerView;
import coil3.SingletonImageLoader;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.interactors.trading.OrderFilter;
import com.moneyfarm.databinding.ScreenOrderHistoryBinding;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$1;
import com.moneyfarm.navigation.NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2;
import com.moneyfarm.navigation.NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3;
import com.moneyfarm.navigation.NavGraphViewModelKt$navGraphViewModel$2;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.navigation.views.AbsNavigationFlowFragment;
import com.moneyfarm.sections.instrument.order.InstrumentOrderActivity;
import com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter;
import com.moneyfarm.sections.instrument.order.model.OrderHistoryUIModel;
import com.moneyfarm.sections.instrument.order.model.OrderHistoryUIModelComparator;
import com.moneyfarm.sections.instrument.order.navigation.OrderRoute;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: OrderHistoryFragment.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u001a\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010%\u001a\u00020&H\u0016J\u0006\u0010'\u001a\u00020#J\u0010\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020*H\u0002J\u0012\u0010+\u001a\u00020#2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u0010.\u001a\u00020#H\u0002J\u0010\u0010/\u001a\u00020#2\u0006\u00100\u001a\u000201H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u00062"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryFragment;", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowFragment;", "Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/ScreenOrderHistoryBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenOrderHistoryBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenOrderHistoryBinding;)V", "viewModel", "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "searchAdapter", "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter;", "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch;", "args", "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryFragmentArgs;", "getArgs", "()Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "setUI", "searchOrder", "orderFilter", "Lcom/moneyfarm/core/interactors/trading/OrderFilter;", "customizeToolbar", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "updateBadge", "emptyState", "isInvisible", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OrderHistoryFragment extends AbsNavigationFlowFragment<OrderRoute> {
    public static final int $stable = 8;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    private final NavArgsLazy args;
    public ScreenOrderHistoryBinding binding;
    private OrderHistoryAdapter<OrderHistoryAdapter.BaseSearch> searchAdapter;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public OrderHistoryFragment() {
        final OrderHistoryFragment orderHistoryFragment = this;
        int i = R.id.orders_nav;
        if (!(orderHistoryFragment instanceof NavigationFlow)) {
            throw new IllegalStateException("The Fragment must implement NavigationFlow<R>".toString());
        }
        final NavGraphViewModelKt$navGraphViewModel$2 navGraphViewModelKt$navGraphViewModel$2 = new NavGraphViewModelKt$navGraphViewModel$2(orderHistoryFragment, null);
        Lazy lazy = LazyKt.lazy(new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$1(orderHistoryFragment, i));
        final NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2 navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2 = new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2(lazy);
        final NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3 navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3 = new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3(lazy);
        final Qualifier qualifier = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<OrderHistoryViewModel>() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryFragment$special$$inlined$navGraphViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.instrument.order.history.OrderHistoryViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final OrderHistoryViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function0 = navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2;
                Function0 function02 = navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3;
                Function0 function03 = navGraphViewModelKt$navGraphViewModel$2;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function0.invoke()).getViewModelStore();
                if (function02 == null || (defaultViewModelCreationExtras = (CreationExtras) function02.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(OrderHistoryViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function03, 4, null);
            }
        });
        this.args = new NavArgsLazy(Reflection.getOrCreateKotlinClass(OrderHistoryFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryFragment$special$$inlined$navArgs$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Bundle invoke() {
                Bundle arguments = Fragment.this.getArguments();
                if (arguments != null) {
                    return arguments;
                }
                throw new IllegalStateException("Fragment " + Fragment.this + " has null arguments");
            }
        });
    }

    public final ScreenOrderHistoryBinding getBinding() {
        ScreenOrderHistoryBinding screenOrderHistoryBinding = this.binding;
        if (screenOrderHistoryBinding != null) {
            return screenOrderHistoryBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(ScreenOrderHistoryBinding screenOrderHistoryBinding) {
        Intrinsics.checkNotNullParameter(screenOrderHistoryBinding, "<set-?>");
        this.binding = screenOrderHistoryBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrderHistoryViewModel getViewModel() {
        return (OrderHistoryViewModel) this.viewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final OrderHistoryFragmentArgs getArgs() {
        return (OrderHistoryFragmentArgs) this.args.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenOrderHistoryBinding inflate = ScreenOrderHistoryBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setBinding(inflate);
        FrameLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return onInflateView(root);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getViewModel().setPortfolioId(getArgs().getId());
        setToolbarTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14494getOrdersTitleJxLJQgU(), new MfSParam[0]));
        customizeToolbar(getNavigationFlowToolbar());
        setUI();
        searchOrder(getViewModel().getDefaultOrderFilter());
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.PortfolioInstrument;
    }

    public final void setUI() {
        OrderHistoryUIModelComparator orderHistoryUIModelComparator = OrderHistoryUIModelComparator.INSTANCE;
        Context context = getBinding().getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.searchAdapter = new OrderHistoryAdapter<>(orderHistoryUIModelComparator, SingletonImageLoader.get(context), new Function1() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit uI$lambda$1;
                uI$lambda$1 = OrderHistoryFragment.setUI$lambda$1(OrderHistoryFragment.this, (OrderHistoryAdapter.BaseSearch) obj);
                return uI$lambda$1;
            }
        });
        RecyclerView recyclerView = getBinding().recyclerViewData;
        OrderHistoryAdapter<OrderHistoryAdapter.BaseSearch> orderHistoryAdapter = this.searchAdapter;
        if (orderHistoryAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchAdapter");
            orderHistoryAdapter = null;
        }
        recyclerView.setAdapter(orderHistoryAdapter);
        getViewModel().getOrderFilter().observe(getViewLifecycleOwner(), new OrderHistoryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit uI$lambda$2;
                uI$lambda$2 = OrderHistoryFragment.setUI$lambda$2(OrderHistoryFragment.this, (OrderFilter) obj);
                return uI$lambda$2;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUI$lambda$1(OrderHistoryFragment orderHistoryFragment, OrderHistoryAdapter.BaseSearch item) {
        Intrinsics.checkNotNullParameter(item, "item");
        OrderHistoryUIModel orderHistoryUIModel = item instanceof OrderHistoryUIModel ? (OrderHistoryUIModel) item : null;
        if (orderHistoryUIModel != null) {
            InstrumentOrderActivity.INSTANCE.launch(orderHistoryFragment.getContext(), orderHistoryUIModel.getId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUI$lambda$2(OrderHistoryFragment orderHistoryFragment, OrderFilter orderFilter) {
        Intrinsics.checkNotNull(orderFilter);
        orderHistoryFragment.searchOrder(orderFilter);
        orderHistoryFragment.updateBadge();
        return Unit.INSTANCE;
    }

    private final void searchOrder(OrderFilter orderFilter) {
        OrderHistoryFragment orderHistoryFragment = this;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(orderHistoryFragment), null, null, new OrderHistoryFragment$searchOrder$1(this, orderFilter, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(orderHistoryFragment), null, null, new OrderHistoryFragment$searchOrder$2(this, null), 3, null);
    }

    @Override // com.moneyfarm.MfAbsFragment
    public void customizeToolbar(Toolbar toolbar) {
        if (toolbar == null) {
            return;
        }
        View findViewById = toolbar.findViewById(R.id.toolbarIconWrapper);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        int dimensionPixelSize = toolbar.getResources().getDimensionPixelSize(R.dimen.CommonMargin24);
        toolbar.setContentInsetsAbsolute(dimensionPixelSize, dimensionPixelSize);
        toolbar.getMenu().clear();
        toolbar.inflateMenu(R.menu.orders_history_menu);
        toolbar.getMenu().findItem(R.id.action_filter).setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14484getOrdersFilterTitleJxLJQgU(), new MfSParam[0]));
        updateBadge();
        toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryFragment$$ExternalSyntheticLambda0
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                boolean customizeToolbar$lambda$5;
                customizeToolbar$lambda$5 = OrderHistoryFragment.customizeToolbar$lambda$5(OrderHistoryFragment.this, menuItem);
                return customizeToolbar$lambda$5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean customizeToolbar$lambda$5(OrderHistoryFragment orderHistoryFragment, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_filter) {
            return false;
        }
        NavigationFlow.goToRoute$default(orderHistoryFragment, OrderRoute.OrderFilter.INSTANCE, null, 2, null);
        return true;
    }

    private final void updateBadge() {
        Context context;
        Toolbar navigationFlowToolbar;
        Menu menu;
        MenuItem findItem;
        View view = getView();
        if (view == null || (context = view.getContext()) == null || (navigationFlowToolbar = getNavigationFlowToolbar()) == null || (menu = navigationFlowToolbar.getMenu()) == null || (findItem = menu.findItem(R.id.action_filter)) == null) {
            return;
        }
        findItem.setIcon(isNotAttached.toolbarIcon$default((IconInterface) HugeIcons.INSTANCE.getIcon("filter-vertical"), context, 0, 0, getViewModel().filtersCount() > 0, Integer.valueOf(getViewModel().filtersCount()), false, 38, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emptyState(boolean isInvisible) {
        if (isInvisible) {
            getBinding().ordersEmptyState.setVisibility(4);
        } else {
            getBinding().ordersEmptyState.setContent(ComposableLambdaKt.composableLambdaInstance(-1203309076, true, new Function2() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit emptyState$lambda$9;
                    emptyState$lambda$9 = OrderHistoryFragment.emptyState$lambda$9(OrderHistoryFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return emptyState$lambda$9;
                }
            }));
            getBinding().ordersEmptyState.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit emptyState$lambda$9(final OrderHistoryFragment orderHistoryFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C147@5678L801,147@5663L816:OrderHistoryFragment.kt#8bijug");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1203309076, i, -1, "com.moneyfarm.sections.instrument.order.history.OrderHistoryFragment.emptyState.<anonymous> (OrderHistoryFragment.kt:147)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(974405360, true, new Function2() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit emptyState$lambda$9$lambda$8;
                    emptyState$lambda$9$lambda$8 = OrderHistoryFragment.emptyState$lambda$9$lambda$8(OrderHistoryFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return emptyState$lambda$9$lambda$8;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit emptyState$lambda$9$lambda$8(final OrderHistoryFragment orderHistoryFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C159@6388L37,148@5696L769:OrderHistoryFragment.kt#8bijug");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(974405360, i, -1, "com.moneyfarm.sections.instrument.order.history.OrderHistoryFragment.emptyState.<anonymous>.<anonymous> (OrderHistoryFragment.kt:148)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14478getOrdersFilterEmptyNoFilterTitleJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14477getOrdersFilterEmptyNoFilterSubtitleJxLJQgU(), new MfSParam[0]);
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("filter-horizontal");
            String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14476getOrdersFilterEmptyNoFilterCtaTitleJxLJQgU(), new MfSParam[0]);
            EmptyStateData.Cta.Style style = EmptyStateData.Cta.Style.ButtonPrimary;
            ComposerKt.sourceInformationMarkerStart(composer, 100703189, "CC(remember):OrderHistoryFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(orderHistoryFragment);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryFragment$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit emptyState$lambda$9$lambda$8$lambda$7$lambda$6;
                        emptyState$lambda$9$lambda$8$lambda$7$lambda$6 = OrderHistoryFragment.emptyState$lambda$9$lambda$8$lambda$7$lambda$6(OrderHistoryFragment.this);
                        return emptyState$lambda$9$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Generic(null, m12700smithersCeaDx_A, m12700smithersCeaDx_A2, icon, new EmptyStateData.Cta(m12700smithersCeaDx_A3, style, (Function0) rememberedValue), 1, null), m1221padding3ABfNKs, 0, composer, EmptyStateData.Generic.$stable, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit emptyState$lambda$9$lambda$8$lambda$7$lambda$6(OrderHistoryFragment orderHistoryFragment) {
        NavigationFlow.goToRoute$default(orderHistoryFragment, OrderRoute.OrderFilter.INSTANCE, null, 2, null);
        return Unit.INSTANCE;
    }
}
