package com.moneyfarm.sections.portfolio;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.p002enum.PortfolioType;
import com.moneyfarm.databinding.ScreenPortfolioDetailBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.PaymentEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.portfolio.XoPortfolioEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.views.AbsNavigationFlowFragment;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.activities.ActivitiesViewModel;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import com.moneyfarm.sections.instrument.order.history.InstrumentOrderHistoryActivity;
import com.moneyfarm.sections.portfolio.PortfolioDetailFragment;
import com.moneyfarm.sections.portfolio.PortfolioDetailViewModel;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioActivitiesViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioAssetAllocationViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioCashViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioCompositionViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioCustomClickAction;
import com.moneyfarm.sections.portfolio.models.PortfolioDetailCardType;
import com.moneyfarm.sections.portfolio.models.PortfolioEsgScoreViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioHoldingsViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioKeyPillarsViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioNotificationViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioPendingOrdersViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioPromoBannerViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioRecurringOrdersViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioRecurringPlanBannerViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioSippTransfersViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioStatusViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioTaxAllowanceViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioThemesAddViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioXOCuratedCollectionsViewHolderModel;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioActivitiesViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioAssetAllocationViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioCashViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioChartViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioCompositionViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioEsgScoreViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioKeyPillarsViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioNotificationViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioPendingOrdersViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioPromoBannerViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringOrdersViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioRecurringPlanBannerViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioSippTransfersViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioStatusViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioTaxAllowanceViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioThemesAddViewHolder;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioXOCuratedCollectionsViewHolder;
import com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragment;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.moneyfarm.ui.common.AbsViewHolderSkeleton;
import com.moneyfarm.ui.common.BottomSheetObserver;
import com.moneyfarm.ui.common.ComposeBottomSheetCollector;
import com.salesforce.marketingcloud.UrlHandler;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: PortfolioDetailFragment.kt */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002CDB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J$\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u001a\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020'2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u00100\u001a\u00020#H\u0002J\u0010\u00101\u001a\u00020#2\u0006\u00102\u001a\u000203H\u0002J\u0014\u00104\u001a\u00020#*\u00020'2\u0006\u00105\u001a\u000206H\u0002J \u00107\u001a\u00020#2\f\u00108\u001a\b\u0012\u0004\u0012\u00020:092\b\u0010;\u001a\u0004\u0018\u00010<H\u0002J\b\u0010=\u001a\u00020#H\u0016J\b\u0010>\u001a\u00020#H\u0016J\u0010\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020AH\u0016J\b\u0010B\u001a\u00020#H\u0002R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001e0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioDetailFragment;", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowFragment;", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailRoute;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$OnRefreshListener;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "activitiesViewModel", "Lcom/moneyfarm/sections/activities/ActivitiesViewModel;", "getActivitiesViewModel", "()Lcom/moneyfarm/sections/activities/ActivitiesViewModel;", "activitiesViewModel$delegate", "Lkotlin/Lazy;", "portfolioViewModel", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel;", "getPortfolioViewModel", "()Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel;", "portfolioViewModel$delegate", "showBottomSheetCollector", "Lcom/moneyfarm/ui/common/ComposeBottomSheetCollector;", "adapter", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailFragment$PortfolioDetailAdapter;", "getAdapter", "()Lcom/moneyfarm/sections/portfolio/PortfolioDetailFragment$PortfolioDetailAdapter;", "adapter$delegate", "mViewHolderModelObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "mPortfolioObserver", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "mBottomSheetObserver", "Lcom/moneyfarm/ui/common/BottomSheetObserver;", "mPortfolioDeleteObserver", "", "binding", "Lcom/moneyfarm/databinding/ScreenPortfolioDetailBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "attachObservers", "delete", "portfolioName", "", "launchShareInvestingSearch", "xoPortfolio", "Lcom/moneyfarm/domain/entities/portfolio/XoPortfolioEntity;", "quickActionClickHandler", UrlHandler.ACTION, "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction;", "trackingEvent", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "onResume", "onRefresh", "setLoading", "loading", "", "collectFlows", "Companion", "PortfolioDetailAdapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioDetailFragment extends AbsNavigationFlowFragment<PortfolioDetailRoute> implements SwipeRefreshLayout.OnRefreshListener {
    private static final String MORE_QUICK_ACTIONS_FRAGMENT_TAG;

    /* renamed from: activitiesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy activitiesViewModel;

    /* renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;
    private ScreenPortfolioDetailBinding binding;
    private final BottomSheetObserver mBottomSheetObserver;
    private final Observer<LiveDataResult<Unit>> mPortfolioDeleteObserver;
    private final Observer<LiveDataResult<PortfolioDefinition>> mPortfolioObserver;
    private final Observer<AbsPortfolioViewHolderModel> mViewHolderModelObserver;

    /* renamed from: portfolioViewModel$delegate, reason: from kotlin metadata */
    private final Lazy portfolioViewModel;
    private final ComposeBottomSheetCollector showBottomSheetCollector;
    public static final int $stable = 8;

    public PortfolioDetailFragment() {
        final PortfolioDetailFragment portfolioDetailFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.activitiesViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ActivitiesViewModel>() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.activities.ActivitiesViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ActivitiesViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ActivitiesViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        final Function0 function04 = new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder portfolioViewModel_delegate$lambda$0;
                portfolioViewModel_delegate$lambda$0 = PortfolioDetailFragment.portfolioViewModel_delegate$lambda$0(PortfolioDetailFragment.this);
                return portfolioViewModel_delegate$lambda$0;
            }
        };
        final Function0<FragmentActivity> function05 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        this.portfolioViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PortfolioDetailViewModel>() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.portfolio.PortfolioDetailViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final PortfolioDetailViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function06 = function05;
                Function0 function07 = function02;
                Function0 function08 = function04;
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) function06.invoke();
                ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
                if (function07 == null || (defaultViewModelCreationExtras = (CreationExtras) function07.invoke()) == null) {
                    ComponentActivity componentActivity = viewModelStoreOwner instanceof ComponentActivity ? (ComponentActivity) viewModelStoreOwner : null;
                    if (componentActivity != null) {
                        defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(PortfolioDetailViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function08, 4, null);
            }
        });
        this.showBottomSheetCollector = new ComposeBottomSheetCollector(portfolioDetailFragment);
        this.adapter = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PortfolioDetailFragment.PortfolioDetailAdapter adapter_delegate$lambda$1;
                adapter_delegate$lambda$1 = PortfolioDetailFragment.adapter_delegate$lambda$1(PortfolioDetailFragment.this);
                return adapter_delegate$lambda$1;
            }
        });
        this.mViewHolderModelObserver = new Observer() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PortfolioDetailFragment.mViewHolderModelObserver$lambda$2(PortfolioDetailFragment.this, (AbsPortfolioViewHolderModel) obj);
            }
        };
        this.mPortfolioObserver = new Observer() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PortfolioDetailFragment.mPortfolioObserver$lambda$6(PortfolioDetailFragment.this, (LiveDataResult) obj);
            }
        };
        this.mBottomSheetObserver = new BottomSheetObserver(portfolioDetailFragment);
        this.mPortfolioDeleteObserver = new Observer() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PortfolioDetailFragment.mPortfolioDeleteObserver$lambda$7(PortfolioDetailFragment.this, (LiveDataResult) obj);
            }
        };
    }

    static {
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        MORE_QUICK_ACTIONS_FRAGMENT_TAG = uuid;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.PortfolioDetails;
    }

    private final ActivitiesViewModel getActivitiesViewModel() {
        return (ActivitiesViewModel) this.activitiesViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PortfolioDetailViewModel getPortfolioViewModel() {
        return (PortfolioDetailViewModel) this.portfolioViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder portfolioViewModel_delegate$lambda$0(PortfolioDetailFragment portfolioDetailFragment) {
        Bundle arguments = portfolioDetailFragment.getArguments();
        AppRoute.RouteToPortfolioDetail args = arguments != null ? PortfolioDetailActivity.INSTANCE.toArgs(arguments) : null;
        if (args == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        String portfolioId = args.getPortfolioId();
        PaymentEntity.Status paymentStatus = args.getPaymentStatus();
        Intrinsics.checkNotNull(portfolioDetailFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.portfolio.PortfolioDetailRoute>");
        return ParametersHolderKt.parametersOf(portfolioId, paymentStatus, portfolioDetailFragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioDetailAdapter adapter_delegate$lambda$1(PortfolioDetailFragment portfolioDetailFragment) {
        return new PortfolioDetailAdapter(portfolioDetailFragment, portfolioDetailFragment.getAppRouter());
    }

    private final PortfolioDetailAdapter getAdapter() {
        return (PortfolioDetailAdapter) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mViewHolderModelObserver$lambda$2(PortfolioDetailFragment portfolioDetailFragment, AbsPortfolioViewHolderModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        portfolioDetailFragment.getAdapter().pushViewHolderModel(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mPortfolioObserver$lambda$6(final PortfolioDetailFragment portfolioDetailFragment, LiveDataResult it) {
        MenuItem findItem;
        MenuItem findItem2;
        MenuItem findItem3;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof LiveDataResult.Success) {
            portfolioDetailFragment.setLoading(false);
            final PortfolioDefinition portfolioDefinition = (PortfolioDefinition) ((LiveDataResult.Success) it).getData();
            portfolioDetailFragment.getPortfolioViewModel().reloadAll();
            if (portfolioDefinition instanceof PortfolioEntity) {
                Toolbar navigationFlowToolbar = portfolioDetailFragment.getNavigationFlowToolbar();
                if (navigationFlowToolbar != null) {
                    Menu menu = navigationFlowToolbar.getMenu();
                    if (menu != null && (findItem3 = menu.findItem(R.id.action_search)) != null) {
                        findItem3.setVisible(false);
                    }
                    navigationFlowToolbar.setOnMenuItemClickListener(null);
                }
                if (portfolioDefinition.getPortfolioType() == PortfolioTypeEntity.LIFE_INSURANCE || portfolioDetailFragment.getActivitiesViewModel().setForcedDestinationFilter(portfolioDefinition.getId())) {
                    return;
                }
                portfolioDetailFragment.getActivitiesViewModel().loadActivities();
                return;
            }
            if (!(portfolioDefinition instanceof XoPortfolioEntity)) {
                throw new NoWhenBranchMatchedException();
            }
            final Toolbar navigationFlowToolbar2 = portfolioDetailFragment.getNavigationFlowToolbar();
            if (navigationFlowToolbar2 != null) {
                if (portfolioDefinition.getInvestmentStrategy() == InvestmentStrategyEntity.XO) {
                    Menu menu2 = navigationFlowToolbar2.getMenu();
                    if (menu2 != null && (findItem2 = menu2.findItem(R.id.action_search)) != null) {
                        findItem2.setVisible(true);
                    }
                    navigationFlowToolbar2.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$$ExternalSyntheticLambda1
                        @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                        public final boolean onMenuItemClick(MenuItem menuItem) {
                            boolean mPortfolioObserver$lambda$6$lambda$5$lambda$4;
                            mPortfolioObserver$lambda$6$lambda$5$lambda$4 = PortfolioDetailFragment.mPortfolioObserver$lambda$6$lambda$5$lambda$4(PortfolioDetailFragment.this, navigationFlowToolbar2, portfolioDefinition, menuItem);
                            return mPortfolioObserver$lambda$6$lambda$5$lambda$4;
                        }
                    });
                } else {
                    Menu menu3 = navigationFlowToolbar2.getMenu();
                    if (menu3 != null && (findItem = menu3.findItem(R.id.action_search)) != null) {
                        findItem.setVisible(false);
                    }
                }
            }
            portfolioDetailFragment.getPortfolioViewModel().getPendingOrderByPortfolioId(portfolioDefinition.getId());
            return;
        }
        if (it instanceof LiveDataResult.Loading) {
            portfolioDetailFragment.setLoading(((LiveDataResult.Loading) it).getLoading());
        } else {
            if (!(it instanceof LiveDataResult.ErrorException) && !(it instanceof LiveDataResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            portfolioDetailFragment.setLoading(false);
            MfAlertUtils.INSTANCE.showError(portfolioDetailFragment.requireContext(), MfErrorEntity.EmptyError.INSTANCE);
            MfAbsFragment.postGoBack$default(portfolioDetailFragment, portfolioDetailFragment.getView(), 0L, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean mPortfolioObserver$lambda$6$lambda$5$lambda$4(PortfolioDetailFragment portfolioDetailFragment, Toolbar toolbar, PortfolioDefinition portfolioDefinition, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_search) {
            return false;
        }
        portfolioDetailFragment.launchShareInvestingSearch(toolbar, (XoPortfolioEntity) portfolioDefinition);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mPortfolioDeleteObserver$lambda$7(PortfolioDetailFragment portfolioDetailFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof LiveDataResult.Loading) {
            portfolioDetailFragment.setLoading(((LiveDataResult.Loading) it).getLoading());
            return;
        }
        if ((it instanceof LiveDataResult.ErrorException) || (it instanceof LiveDataResult.Failure)) {
            portfolioDetailFragment.setLoading(false);
            MfAlertUtils.INSTANCE.showError(portfolioDetailFragment.requireContext(), MfErrorEntity.EmptyError.INSTANCE);
        } else {
            if (!(it instanceof LiveDataResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            portfolioDetailFragment.setLoading(false);
            portfolioDetailFragment.updateMeAndRelaunchDashboard();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenPortfolioDetailBinding inflate = ScreenPortfolioDetailBinding.inflate(getLayoutInflater(), container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ScreenPortfolioDetailBinding screenPortfolioDetailBinding = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        View onInflateView = onInflateView(root);
        Toolbar navigationFlowToolbar = getNavigationFlowToolbar();
        if (navigationFlowToolbar != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                AppRoute.RouteToPortfolioDetail routeToPortfolioDetail = (AppRoute.RouteToPortfolioDetail) BundleCompat.getParcelable(arguments, PortfolioDetailRoute.PARAM_ROUTE, AppRoute.RouteToPortfolioDetail.class);
                navigationFlowToolbar.setTitle(routeToPortfolioDetail != null ? routeToPortfolioDetail.getPortfolioName() : null);
            }
            navigationFlowToolbar.getMenu().clear();
            navigationFlowToolbar.inflateMenu(R.menu.portfolio_detail_menu);
            MenuItem findItem = navigationFlowToolbar.getMenu().findItem(R.id.action_search);
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("search-01");
            Context context = onInflateView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            findItem.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon, context, 22, 0, false, (Integer) null, false, 60, (Object) null));
        }
        ScreenPortfolioDetailBinding screenPortfolioDetailBinding2 = this.binding;
        if (screenPortfolioDetailBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenPortfolioDetailBinding2 = null;
        }
        screenPortfolioDetailBinding2.recyclerView.setLayoutManager(new LinearLayoutManager(onInflateView.getContext(), 1, false));
        ScreenPortfolioDetailBinding screenPortfolioDetailBinding3 = this.binding;
        if (screenPortfolioDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenPortfolioDetailBinding3 = null;
        }
        screenPortfolioDetailBinding3.recyclerView.setAdapter(getAdapter());
        ScreenPortfolioDetailBinding screenPortfolioDetailBinding4 = this.binding;
        if (screenPortfolioDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenPortfolioDetailBinding4 = null;
        }
        screenPortfolioDetailBinding4.refresh.setOnRefreshListener(this);
        ScreenPortfolioDetailBinding screenPortfolioDetailBinding5 = this.binding;
        if (screenPortfolioDetailBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenPortfolioDetailBinding = screenPortfolioDetailBinding5;
        }
        SwipeRefreshLayout refresh = screenPortfolioDetailBinding.refresh;
        Intrinsics.checkNotNullExpressionValue(refresh, "refresh");
        isNotAttached.customize(refresh);
        collectFlows();
        return onInflateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        attachObservers();
    }

    private final void attachObservers() {
        getPortfolioViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new PortfolioDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit attachObservers$lambda$11;
                attachObservers$lambda$11 = PortfolioDetailFragment.attachObservers$lambda$11(PortfolioDetailFragment.this, (AppRoute.RouteTo) obj);
                return attachObservers$lambda$11;
            }
        }));
        getPortfolioViewModel().getShowBottomSheetLiveEvent().observe(getViewLifecycleOwner(), this.mBottomSheetObserver);
        getPortfolioViewModel().registerActivitiesLiveData(getActivitiesViewModel().getEntriesLiveData());
        getPortfolioViewModel().getPortfolioLiveData().observe(getViewLifecycleOwner(), this.mPortfolioObserver);
        getPortfolioViewModel().getPortfolioPromoBannerLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getPortfolioAssetAllocationLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getPortfolioNotificationLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getPortfolioIsaAllowanceLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getPortfolioJisaAllowanceLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getPortfolioChartLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getPortfolioSippTransferLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getActivitiesLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getPortfolioStatusLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getPortfolioEsgScoreLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getPortfolioDeleteLiveData().observe(getViewLifecycleOwner(), this.mPortfolioDeleteObserver);
        getPortfolioViewModel().getPortfolioCashLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getPortfolioHoldingsLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().registerPendingOrderLiveData(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioDetailFragment.attachObservers$lambda$12(PortfolioDetailFragment.this, view);
            }
        });
        getPortfolioViewModel().getPendingOrderLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getPortfolioXOCuratedCollectionsLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getPortfolioKeyPillarsLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getPortfolioRecurringOrdersLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getPortfolioRecurringPlanBannerLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getPortfolioThemesAddLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        getPortfolioViewModel().getPortfolioCompositionLiveData().observe(getViewLifecycleOwner(), this.mViewHolderModelObserver);
        MoreQuickActionsSheetFragment.Companion companion = MoreQuickActionsSheetFragment.INSTANCE;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        companion.registerQuickActionClickListener(childFragmentManager, this, new Function2() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit attachObservers$lambda$14;
                attachObservers$lambda$14 = PortfolioDetailFragment.attachObservers$lambda$14(PortfolioDetailFragment.this, (QuickActionUIModel.ClickAction) obj, (ITrackableEvent) obj2);
                return attachObservers$lambda$14;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit attachObservers$lambda$11(PortfolioDetailFragment portfolioDetailFragment, AppRoute.RouteTo routeTo) {
        AppRouter appRouter = portfolioDetailFragment.getAppRouter();
        Context requireContext = portfolioDetailFragment.requireContext();
        Intrinsics.checkNotNull(routeTo);
        AppRouter.navigateTo$default(appRouter, requireContext, routeTo, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachObservers$lambda$12(PortfolioDetailFragment portfolioDetailFragment, View view) {
        InstrumentOrderHistoryActivity.INSTANCE.launch(portfolioDetailFragment.requireContext(), portfolioDetailFragment.getPortfolioViewModel().getPortfolioId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit attachObservers$lambda$14(PortfolioDetailFragment portfolioDetailFragment, QuickActionUIModel.ClickAction action, ITrackableEvent iTrackableEvent) {
        Intrinsics.checkNotNullParameter(action, "action");
        portfolioDetailFragment.quickActionClickHandler(action, iTrackableEvent);
        Fragment findFragmentByTag = portfolioDetailFragment.getChildFragmentManager().findFragmentByTag(MORE_QUICK_ACTIONS_FRAGMENT_TAG);
        Intrinsics.checkNotNull(findFragmentByTag, "null cannot be cast to non-null type com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragment<*>");
        ((MoreQuickActionsSheetFragment) findFragmentByTag).dismiss();
        return Unit.INSTANCE;
    }

    private final void delete(String portfolioName) {
        MfAlertUtils.INSTANCE.showMessage(getActivity(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14926getPortfolioActionsDeletePortfolioAlertTitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, portfolioName)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14925getPortfolioActionsDeletePortfolioAlertMessageJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, portfolioName)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13901getGenericCtaDeleteJxLJQgU(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PortfolioDetailFragment.delete$lambda$15(PortfolioDetailFragment.this, dialogInterface, i);
            }
        }, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13897getGenericCtaCancelJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void delete$lambda$15(PortfolioDetailFragment portfolioDetailFragment, DialogInterface dialogInterface, int i) {
        portfolioDetailFragment.getPortfolioViewModel().deletePortfolio();
    }

    private final void launchShareInvestingSearch(View view, XoPortfolioEntity xoPortfolioEntity) {
        XOProductEntity fromXoPortfolioType = XOProductEntity.INSTANCE.fromXoPortfolioType(xoPortfolioEntity.getPortfolioType());
        if (fromXoPortfolioType != null) {
            trackEvent(new TrackableEvent.ShareInvestingSelectDiscoverInstruments());
            AppRouter.navigateTo$default(getAppRouter(), view.getContext(), new AppRoute.RouteToShareInvestingSearch(fromXoPortfolioType, xoPortfolioEntity.getId()), false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void quickActionClickHandler(QuickActionUIModel.ClickAction<? extends PortfolioCustomClickAction> action, ITrackableEvent trackingEvent) {
        if (action instanceof QuickActionUIModel.ClickAction.GoToRoute) {
            AppRouter.navigateTo$default(getAppRouter(), getContext(), ((QuickActionUIModel.ClickAction.GoToRoute) action).getRoute(), false, 4, null);
        } else {
            if (!(action instanceof QuickActionUIModel.ClickAction.Custom)) {
                throw new NoWhenBranchMatchedException();
            }
            QuickActionUIModel.ClickAction.Custom custom = (QuickActionUIModel.ClickAction.Custom) action;
            PortfolioCustomClickAction portfolioCustomClickAction = (PortfolioCustomClickAction) custom.getValue();
            if (Intrinsics.areEqual(portfolioCustomClickAction, PortfolioCustomClickAction.LaunchGenericContactUs.INSTANCE)) {
                AppRouter.navigateTo$default(getAppRouter(), getContext(), new AppRoute.ModalRouteContactUs(null, null, null, false, 15, null), false, 4, null);
            } else if (Intrinsics.areEqual(portfolioCustomClickAction, PortfolioCustomClickAction.LaunchLifeInsuranceContactUs.INSTANCE)) {
                AppRouter.navigateTo$default(getAppRouter(), getContext(), new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.LifeInsurance, null, null, false, 14, null), false, 4, null);
            } else {
                if (!(portfolioCustomClickAction instanceof PortfolioCustomClickAction.DeletePortfolio)) {
                    throw new NoWhenBranchMatchedException();
                }
                delete(((PortfolioCustomClickAction.DeletePortfolio) custom.getValue()).m20337unboximpl());
            }
        }
        if (trackingEvent != null) {
            trackEvent(trackingEvent);
        }
    }

    @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        onRefresh();
    }

    /* compiled from: PortfolioDetailFragment.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0011H\u0016J\u0018\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0016J \u0010\u001a\u001a\u00020\r2\u0016\u0010\u001b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u001e0\u001dj\u0002`\u001f0\u001cH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioDetailFragment$PortfolioDetailAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/moneyfarm/ui/common/AbsViewHolderSkeleton;", Request.JsonKeys.FRAGMENT, "Lcom/moneyfarm/sections/portfolio/PortfolioDetailFragment;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "<init>", "(Lcom/moneyfarm/sections/portfolio/PortfolioDetailFragment;Lcom/moneyfarm/ds/delegators/AppRouter;)V", "viewHolderList", "", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "pushViewHolderModel", "", "viewHolderModel", "getItem", "position", "", "getItemViewType", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "getItemCount", "showCollapsedActions", "actions", "", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioQuickActionUIModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class PortfolioDetailAdapter extends RecyclerView.Adapter<AbsViewHolderSkeleton> {
        public static final int $stable = 8;
        private final AppRouter appRouter;
        private final PortfolioDetailFragment fragment;
        private final List<AbsPortfolioViewHolderModel> viewHolderList;

        /* compiled from: PortfolioDetailFragment.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PortfolioDetailCardType.values().length];
                try {
                    iArr[PortfolioDetailCardType.AssetAllocation.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PortfolioDetailCardType.Notification.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PortfolioDetailCardType.IsaAllowance.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PortfolioDetailCardType.JisaAllowance.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[PortfolioDetailCardType.SippTransfers.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[PortfolioDetailCardType.Activity.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[PortfolioDetailCardType.PerformanceChart.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[PortfolioDetailCardType.PortfolioStatus.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[PortfolioDetailCardType.EsgScore.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[PortfolioDetailCardType.Cash.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[PortfolioDetailCardType.Holdings.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[PortfolioDetailCardType.PendingOrder.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[PortfolioDetailCardType.PromoBanner.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[PortfolioDetailCardType.XOCuratedCollections.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[PortfolioDetailCardType.KeyPillars.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[PortfolioDetailCardType.RecurringOrders.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[PortfolioDetailCardType.RecurringPlanBanner.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[PortfolioDetailCardType.ThemesAdd.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[PortfolioDetailCardType.Composition.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public PortfolioDetailAdapter(PortfolioDetailFragment fragment, AppRouter appRouter) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(appRouter, "appRouter");
            this.fragment = fragment;
            this.appRouter = appRouter;
            this.viewHolderList = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean pushViewHolderModel$lambda$0(AbsPortfolioViewHolderModel absPortfolioViewHolderModel, AbsPortfolioViewHolderModel it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Intrinsics.areEqual(it.getViewHolderId(), absPortfolioViewHolderModel.getViewHolderId());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean pushViewHolderModel$lambda$1(Function1 function1, Object obj) {
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }

        public final synchronized void pushViewHolderModel(final AbsPortfolioViewHolderModel viewHolderModel) {
            Intrinsics.checkNotNullParameter(viewHolderModel, "viewHolderModel");
            List<AbsPortfolioViewHolderModel> list = this.viewHolderList;
            final Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$PortfolioDetailAdapter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean pushViewHolderModel$lambda$0;
                    pushViewHolderModel$lambda$0 = PortfolioDetailFragment.PortfolioDetailAdapter.pushViewHolderModel$lambda$0(AbsPortfolioViewHolderModel.this, (AbsPortfolioViewHolderModel) obj);
                    return Boolean.valueOf(pushViewHolderModel$lambda$0);
                }
            };
            list.removeIf(new Predicate() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$PortfolioDetailAdapter$$ExternalSyntheticLambda1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean pushViewHolderModel$lambda$1;
                    pushViewHolderModel$lambda$1 = PortfolioDetailFragment.PortfolioDetailAdapter.pushViewHolderModel$lambda$1(Function1.this, obj);
                    return pushViewHolderModel$lambda$1;
                }
            });
            this.viewHolderList.add(viewHolderModel);
            List<AbsPortfolioViewHolderModel> list2 = this.viewHolderList;
            if (list2.size() > 1) {
                CollectionsKt.sortWith(list2, new Comparator() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$PortfolioDetailAdapter$pushViewHolderModel$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(((AbsPortfolioViewHolderModel) t).getItemWeight()), Integer.valueOf(((AbsPortfolioViewHolderModel) t2).getItemWeight()));
                    }
                });
            }
            notifyDataSetChanged();
        }

        private final AbsPortfolioViewHolderModel getItem(int position) {
            return this.viewHolderList.get(position);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            return getItem(position).getPortfolioDetailCardType().ordinal();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public AbsViewHolderSkeleton onCreateViewHolder(final ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            switch (WhenMappings.$EnumSwitchMapping$0[((PortfolioDetailCardType) PortfolioDetailCardType.getEntries().get(viewType)).ordinal()]) {
                case 1:
                    return PortfolioAssetAllocationViewHolder.INSTANCE.get(parent);
                case 2:
                    return PortfolioNotificationViewHolder.INSTANCE.get(parent);
                case 3:
                    return PortfolioTaxAllowanceViewHolder.INSTANCE.get(parent, PortfolioType.ISA);
                case 4:
                    return PortfolioTaxAllowanceViewHolder.INSTANCE.get(parent, PortfolioType.JISA);
                case 5:
                    return PortfolioSippTransfersViewHolder.INSTANCE.get(parent);
                case 6:
                    return PortfolioActivitiesViewHolder.INSTANCE.get(parent, this.appRouter);
                case 7:
                    return PortfolioChartViewHolder.INSTANCE.get(parent, this.fragment.getPortfolioViewModel().getPortfolioId(), new PortfolioDetailFragment$PortfolioDetailAdapter$onCreateViewHolder$1(this.fragment), new PortfolioDetailFragment$PortfolioDetailAdapter$onCreateViewHolder$2(this));
                case 8:
                    return PortfolioStatusViewHolder.INSTANCE.get(parent);
                case 9:
                    return PortfolioEsgScoreViewHolder.INSTANCE.get(parent);
                case 10:
                    return PortfolioCashViewHolder.INSTANCE.get(parent);
                case 11:
                    return PortfolioHoldingsViewHolder.INSTANCE.get(parent);
                case 12:
                    return PortfolioPendingOrdersViewHolder.INSTANCE.get(parent);
                case 13:
                    return PortfolioPromoBannerViewHolder.INSTANCE.get(parent);
                case 14:
                    return PortfolioXOCuratedCollectionsViewHolder.INSTANCE.get(parent, new Function3() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$PortfolioDetailAdapter$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit onCreateViewHolder$lambda$3;
                            onCreateViewHolder$lambda$3 = PortfolioDetailFragment.PortfolioDetailAdapter.onCreateViewHolder$lambda$3(PortfolioDetailFragment.PortfolioDetailAdapter.this, parent, (String) obj, (XOProductEntity) obj2, (XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item) obj3);
                            return onCreateViewHolder$lambda$3;
                        }
                    });
                case 15:
                    return PortfolioKeyPillarsViewHolder.INSTANCE.get(parent, new Function2() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$PortfolioDetailAdapter$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit onCreateViewHolder$lambda$4;
                            onCreateViewHolder$lambda$4 = PortfolioDetailFragment.PortfolioDetailAdapter.onCreateViewHolder$lambda$4(PortfolioDetailFragment.PortfolioDetailAdapter.this, parent, (String) obj, (String) obj2);
                            return onCreateViewHolder$lambda$4;
                        }
                    });
                case 16:
                    return new PortfolioRecurringOrdersViewHolder(parent, new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$PortfolioDetailAdapter$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit onCreateViewHolder$lambda$5;
                            onCreateViewHolder$lambda$5 = PortfolioDetailFragment.PortfolioDetailAdapter.onCreateViewHolder$lambda$5(PortfolioDetailFragment.PortfolioDetailAdapter.this, parent, (TradingRecurringOrderEntity) obj);
                            return onCreateViewHolder$lambda$5;
                        }
                    }, new PortfolioDetailFragment$PortfolioDetailAdapter$onCreateViewHolder$6(this.fragment.getPortfolioViewModel()));
                case 17:
                    return PortfolioRecurringPlanBannerViewHolder.INSTANCE.get(parent);
                case 18:
                    return PortfolioThemesAddViewHolder.INSTANCE.get(parent);
                case 19:
                    return PortfolioCompositionViewHolder.INSTANCE.get(parent);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onCreateViewHolder$lambda$3(PortfolioDetailAdapter portfolioDetailAdapter, ViewGroup viewGroup, String portfolioId, XOProductEntity product, XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item item) {
            AppRoute.RouteToShareInvestingCollection routeToShareInvestingCollection;
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(product, "product");
            if (item == null) {
                routeToShareInvestingCollection = new AppRoute.RouteToDiscoverXOPortfolio(product.getValue().getKey(), portfolioId, null, 4, null);
            } else {
                routeToShareInvestingCollection = new AppRoute.RouteToShareInvestingCollection(product, portfolioId, item.getCollectionId(), item.getCollectionTitle());
            }
            AppRouter.navigateTo$default(portfolioDetailAdapter.appRouter, viewGroup.getContext(), routeToShareInvestingCollection, false, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onCreateViewHolder$lambda$4(PortfolioDetailAdapter portfolioDetailAdapter, ViewGroup viewGroup, String portfolioId, String productId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(productId, "productId");
            AppRouter.navigateTo$default(portfolioDetailAdapter.appRouter, viewGroup.getContext(), new AppRoute.RouteToDiscoverXOPortfolio(productId, portfolioId, null, 4, null), false, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onCreateViewHolder$lambda$5(PortfolioDetailAdapter portfolioDetailAdapter, ViewGroup viewGroup, TradingRecurringOrderEntity it) {
            Intrinsics.checkNotNullParameter(it, "it");
            AppRouter.navigateTo$default(portfolioDetailAdapter.appRouter, viewGroup.getContext(), new AppRoute.RouteToRecurringOrderDetails(it.getPortfolioId(), it.getInstrument().getId()), false, 4, null);
            return Unit.INSTANCE;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(AbsViewHolderSkeleton holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (holder instanceof PortfolioAssetAllocationViewHolder) {
                AbsPortfolioViewHolderModel item = getItem(position);
                Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioAssetAllocationViewHolderModel");
                ((PortfolioAssetAllocationViewHolder) holder).setItem((PortfolioAssetAllocationViewHolderModel) item, this.fragment);
                return;
            }
            if (holder instanceof PortfolioNotificationViewHolder) {
                AbsPortfolioViewHolderModel item2 = getItem(position);
                Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioNotificationViewHolderModel");
                ((PortfolioNotificationViewHolder) holder).setItem((PortfolioNotificationViewHolderModel) item2, new PortfolioDetailFragment$PortfolioDetailAdapter$onBindViewHolder$1(this.fragment.getPortfolioViewModel()));
                return;
            }
            if (holder instanceof PortfolioTaxAllowanceViewHolder) {
                AbsPortfolioViewHolderModel item3 = getItem(position);
                Intrinsics.checkNotNull(item3, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioTaxAllowanceViewHolderModel");
                ((PortfolioTaxAllowanceViewHolder) holder).setItem((PortfolioTaxAllowanceViewHolderModel) item3, this.fragment);
                return;
            }
            if (holder instanceof PortfolioActivitiesViewHolder) {
                AbsPortfolioViewHolderModel item4 = getItem(position);
                Intrinsics.checkNotNull(item4, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioActivitiesViewHolderModel");
                ((PortfolioActivitiesViewHolder) holder).setItem((PortfolioActivitiesViewHolderModel) item4);
                return;
            }
            if (holder instanceof PortfolioSippTransfersViewHolder) {
                AbsPortfolioViewHolderModel item5 = getItem(position);
                Intrinsics.checkNotNull(item5, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioSippTransfersViewHolderModel");
                ((PortfolioSippTransfersViewHolder) holder).setItem((PortfolioSippTransfersViewHolderModel) item5);
                return;
            }
            if (holder instanceof PortfolioChartViewHolder) {
                AbsPortfolioViewHolderModel item6 = getItem(position);
                Intrinsics.checkNotNull(item6, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel");
                ((PortfolioChartViewHolder) holder).setItem((PortfolioChartViewHolderModel) item6, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailFragment$PortfolioDetailAdapter$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onBindViewHolder$lambda$6;
                        onBindViewHolder$lambda$6 = PortfolioDetailFragment.PortfolioDetailAdapter.onBindViewHolder$lambda$6(PortfolioDetailFragment.PortfolioDetailAdapter.this);
                        return onBindViewHolder$lambda$6;
                    }
                });
                return;
            }
            if (holder instanceof PortfolioStatusViewHolder) {
                AbsPortfolioViewHolderModel item7 = getItem(position);
                Intrinsics.checkNotNull(item7, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioStatusViewHolderModel");
                ((PortfolioStatusViewHolder) holder).setItem((PortfolioStatusViewHolderModel) item7, new PortfolioDetailFragment$PortfolioDetailAdapter$onBindViewHolder$3(this.fragment.getPortfolioViewModel()));
                return;
            }
            if (holder instanceof PortfolioEsgScoreViewHolder) {
                AbsPortfolioViewHolderModel item8 = getItem(position);
                Intrinsics.checkNotNull(item8, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioEsgScoreViewHolderModel");
                ((PortfolioEsgScoreViewHolder) holder).setItem((PortfolioEsgScoreViewHolderModel) item8);
                return;
            }
            if (holder instanceof PortfolioCashViewHolder) {
                AbsPortfolioViewHolderModel item9 = getItem(position);
                Intrinsics.checkNotNull(item9, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioCashViewHolderModel");
                ((PortfolioCashViewHolder) holder).setItem((PortfolioCashViewHolderModel) item9);
                return;
            }
            if (holder instanceof PortfolioHoldingsViewHolder) {
                AbsPortfolioViewHolderModel item10 = getItem(position);
                Intrinsics.checkNotNull(item10, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioHoldingsViewHolderModel");
                ((PortfolioHoldingsViewHolder) holder).setItem((PortfolioHoldingsViewHolderModel) item10);
                return;
            }
            if (holder instanceof PortfolioPendingOrdersViewHolder) {
                AbsPortfolioViewHolderModel item11 = getItem(position);
                Intrinsics.checkNotNull(item11, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioPendingOrdersViewHolderModel");
                ((PortfolioPendingOrdersViewHolder) holder).setItem((PortfolioPendingOrdersViewHolderModel) item11);
                return;
            }
            if (holder instanceof PortfolioPromoBannerViewHolder) {
                AbsPortfolioViewHolderModel item12 = getItem(position);
                Intrinsics.checkNotNull(item12, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioPromoBannerViewHolderModel");
                ((PortfolioPromoBannerViewHolder) holder).setItem((PortfolioPromoBannerViewHolderModel) item12);
                return;
            }
            if (holder instanceof PortfolioXOCuratedCollectionsViewHolder) {
                AbsPortfolioViewHolderModel item13 = getItem(position);
                Intrinsics.checkNotNull(item13, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioXOCuratedCollectionsViewHolderModel");
                ((PortfolioXOCuratedCollectionsViewHolder) holder).setItem((PortfolioXOCuratedCollectionsViewHolderModel) item13);
                return;
            }
            if (holder instanceof PortfolioKeyPillarsViewHolder) {
                AbsPortfolioViewHolderModel item14 = getItem(position);
                Intrinsics.checkNotNull(item14, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioKeyPillarsViewHolderModel");
                ((PortfolioKeyPillarsViewHolder) holder).setItem((PortfolioKeyPillarsViewHolderModel) item14);
                return;
            }
            if (holder instanceof PortfolioRecurringOrdersViewHolder) {
                AbsPortfolioViewHolderModel item15 = getItem(position);
                Intrinsics.checkNotNull(item15, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioRecurringOrdersViewHolderModel");
                ((PortfolioRecurringOrdersViewHolder) holder).setItem((PortfolioRecurringOrdersViewHolderModel) item15);
                return;
            }
            if (holder instanceof PortfolioRecurringPlanBannerViewHolder) {
                AbsPortfolioViewHolderModel item16 = getItem(position);
                Intrinsics.checkNotNull(item16, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioRecurringPlanBannerViewHolderModel");
                ((PortfolioRecurringPlanBannerViewHolder) holder).setItem((PortfolioRecurringPlanBannerViewHolderModel) item16);
            } else if (holder instanceof PortfolioThemesAddViewHolder) {
                AbsPortfolioViewHolderModel item17 = getItem(position);
                Intrinsics.checkNotNull(item17, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioThemesAddViewHolderModel");
                ((PortfolioThemesAddViewHolder) holder).setItem((PortfolioThemesAddViewHolderModel) item17);
            } else if (holder instanceof PortfolioCompositionViewHolder) {
                AbsPortfolioViewHolderModel item18 = getItem(position);
                Intrinsics.checkNotNull(item18, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioCompositionViewHolderModel");
                ((PortfolioCompositionViewHolder) holder).setItem((PortfolioCompositionViewHolderModel) item18);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onBindViewHolder$lambda$6(PortfolioDetailAdapter portfolioDetailAdapter) {
            portfolioDetailAdapter.fragment.getPortfolioViewModel().onAction(PortfolioDetailViewModel.PortfolioDetailAction.NavigateToValueBreakdown.INSTANCE);
            return Unit.INSTANCE;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getGlobalSize() {
            return this.viewHolderList.size();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showCollapsedActions(List<QuickActionUIModel<PortfolioCustomClickAction>> actions) {
            MoreQuickActionsSheetFragment.INSTANCE.newInstance(actions).show(this.fragment.getChildFragmentManager(), PortfolioDetailFragment.MORE_QUICK_ACTIONS_FRAGMENT_TAG);
        }
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        getPortfolioViewModel().fetchPortfolio();
    }

    @Override // com.moneyfarm.MfAbsFragment
    public void setLoading(boolean loading) {
        ScreenPortfolioDetailBinding screenPortfolioDetailBinding = this.binding;
        if (screenPortfolioDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenPortfolioDetailBinding = null;
        }
        screenPortfolioDetailBinding.refresh.setRefreshing(loading);
    }

    private final void collectFlows() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new PortfolioDetailFragment$collectFlows$1(this, null), 3, null);
    }
}
