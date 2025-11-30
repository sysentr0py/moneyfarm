package com.moneyfarm.sections.dashboard.investments;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.databinding.ScreenInvestmentsBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.DashboardViewModel;
import com.moneyfarm.sections.dashboard.investments.InvestmentsCustomClickAction;
import com.moneyfarm.sections.dashboard.investments.InvestmentsFragment;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.dashboard.shared.models.ActivityRow;
import com.moneyfarm.sections.dashboard.shared.models.AlertRow;
import com.moneyfarm.sections.dashboard.shared.models.EmptySectionRow;
import com.moneyfarm.sections.dashboard.shared.models.HeaderRow;
import com.moneyfarm.sections.dashboard.shared.models.NotificationRow;
import com.moneyfarm.sections.dashboard.shared.models.NotificationUpdateCardRow;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioPlaceholderRow;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioRow;
import com.moneyfarm.sections.dashboard.shared.models.RequiredActionsRow;
import com.moneyfarm.sections.dashboard.shared.models.ScrollableBannerComponent;
import com.moneyfarm.sections.dashboard.shared.models.SectionCtaRow;
import com.moneyfarm.sections.dashboard.shared.models.SectionTitleRow;
import com.moneyfarm.sections.dashboard.shared.models.SubSectionTitleRow;
import com.moneyfarm.sections.dashboard.shared.utils.DashboardViewHolderDiffUtil;
import com.moneyfarm.sections.dashboard.shared.utils.DashboardViewHoldersDecoration;
import com.moneyfarm.sections.dashboard.shared.utils.ToolbarUtils;
import com.moneyfarm.sections.inbox.InboxViewModel;
import com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragment;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragment;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.common.BottomSheetObserver;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import com.salesforce.marketingcloud.UrlHandler;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowCollector;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: InvestmentsFragment.kt */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \\2\u00020\u00012\u00020\u0002:\u0002[\\B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\u000e\u00109\u001a\b\u0012\u0004\u0012\u00020807H\u0002J\b\u0010:\u001a\u00020;H\u0016J$\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010A2\b\u0010B\u001a\u0004\u0018\u00010CH\u0016J\u001a\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020=2\b\u0010B\u001a\u0004\u0018\u00010CH\u0016J\u0012\u0010G\u001a\u00020E2\b\u0010H\u001a\u0004\u0018\u00010IH\u0016J\u0006\u0010J\u001a\u00020EJ\b\u0010K\u001a\u00020EH\u0016J\b\u0010L\u001a\u00020EH\u0002J\u0016\u0010M\u001a\u00020E2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020'0OH\u0002J\b\u0010P\u001a\u00020EH\u0002J\b\u0010Q\u001a\u00020EH\u0016J \u0010R\u001a\u00020E2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020U0T2\b\u0010V\u001a\u0004\u0018\u00010WH\u0002J\u001c\u0010X\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&2\u0006\u0010Y\u001a\u00020\u0000H\u0002J\b\u0010Z\u001a\u00020EH\u0016R-\u0010\u0005\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000f\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\f\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\f\u001a\u0004\b \u0010!R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000R'\u0010%\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\f\u001a\u0004\b)\u0010*R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010/\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0016\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020807X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/moneyfarm/sections/dashboard/investments/InvestmentsFragment;", "Lcom/moneyfarm/MfAbsFragment;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$OnRefreshListener;", "<init>", "()V", "badgeConfig", "Lkotlin/Pair;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$InviteAFriendBadgeMode$Value;", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$InviteAFriendBadgeMode$Config;", "getBadgeConfig", "()Lkotlin/Pair;", "badgeConfig$delegate", "Lkotlin/Lazy;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "mInvestmentsViewModel", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel;", "getMInvestmentsViewModel", "()Lcom/moneyfarm/sections/dashboard/investments/InvestmentsViewModel;", "mInvestmentsViewModel$delegate", "mInboxViewModel", "Lcom/moneyfarm/sections/inbox/InboxViewModel;", "getMInboxViewModel", "()Lcom/moneyfarm/sections/inbox/InboxViewModel;", "mInboxViewModel$delegate", "mDashboardViewModel", "Lcom/moneyfarm/sections/dashboard/DashboardViewModel;", "getMDashboardViewModel", "()Lcom/moneyfarm/sections/dashboard/DashboardViewModel;", "mDashboardViewModel$delegate", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "getTrackers", "()Lcom/moneyfarm/core/facilities/tracking/Trackers;", "trackers$delegate", "mInvestmentsBinding", "Lcom/moneyfarm/databinding/ScreenInvestmentsBinding;", "mAdapter", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getMAdapter", "()Landroidx/recyclerview/widget/ListAdapter;", "mAdapter$delegate", "mAppRouterNavigatorObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "mPrivateModeObserver", "Lkotlinx/coroutines/flow/FlowCollector;", "", "mShowBottomSheetWithOptions", "Lcom/moneyfarm/MfViewModel$SelectionDetailedBottomSheetUI;", "mBottomSheetObserver", "Lcom/moneyfarm/ui/common/BottomSheetObserver;", "notificationsResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "getNotificationsResultLauncher", "getTitle", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "customizeToolbar", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "scrollToTop", "onResume", "update", "updateCardList", "list", "", "updateDashboardCards", "onRefresh", "quickActionClickHandler", UrlHandler.ACTION, "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsCustomClickAction;", "trackingEvent", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "initAdapter", Request.JsonKeys.FRAGMENT, "handlePendingRoute", "ViewHolderType", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InvestmentsFragment extends MfAbsFragment implements SwipeRefreshLayout.OnRefreshListener {
    private static final String MORE_QUICK_ACTIONS_FRAGMENT_TAG;

    /* renamed from: badgeConfig$delegate, reason: from kotlin metadata */
    private final Lazy badgeConfig = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Pair badgeConfig_delegate$lambda$0;
            badgeConfig_delegate$lambda$0 = InvestmentsFragment.badgeConfig_delegate$lambda$0();
            return badgeConfig_delegate$lambda$0;
        }
    });

    /* renamed from: mAdapter$delegate, reason: from kotlin metadata */
    private final Lazy mAdapter;
    private final Observer<AppRoute.RouteTo> mAppRouterNavigatorObserver;
    private final BottomSheetObserver mBottomSheetObserver;

    /* renamed from: mDashboardViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mDashboardViewModel;

    /* renamed from: mInboxViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mInboxViewModel;
    private ScreenInvestmentsBinding mInvestmentsBinding;

    /* renamed from: mInvestmentsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mInvestmentsViewModel;
    private final FlowCollector<Boolean> mPrivateModeObserver;
    private final Observer<MfViewModel.SelectionDetailedBottomSheetUI> mShowBottomSheetWithOptions;
    private final ActivityResultLauncher<String> notificationsResultLauncher;

    /* renamed from: trackers$delegate, reason: from kotlin metadata */
    private final Lazy trackers;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: InvestmentsFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Feature.InviteAFriendBadgeMode.Value.values().length];
            try {
                iArr[Feature.InviteAFriendBadgeMode.Value.WithText.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Feature.InviteAFriendBadgeMode.Value.WithoutText.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Feature.InviteAFriendBadgeMode.Value.Off.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.MfAbsFragment
    public void handlePendingRoute() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InvestmentsFragment() {
        final InvestmentsFragment investmentsFragment = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mInvestmentsViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InvestmentsViewModel>() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final InvestmentsViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(InvestmentsViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        final Function0<FragmentActivity> function04 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$special$$inlined$activityViewModel$default$3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        this.mInboxViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InboxViewModel>() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$special$$inlined$activityViewModel$default$4
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.inbox.InboxViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final InboxViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function05 = function04;
                Function0 function06 = function02;
                Function0 function07 = function03;
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) function05.invoke();
                ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
                if (function06 == null || (defaultViewModelCreationExtras = (CreationExtras) function06.invoke()) == null) {
                    ComponentActivity componentActivity = viewModelStoreOwner instanceof ComponentActivity ? (ComponentActivity) viewModelStoreOwner : null;
                    if (componentActivity != null) {
                        defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(InboxViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function07, 4, null);
            }
        });
        final Function0<FragmentActivity> function05 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$special$$inlined$activityViewModel$default$5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        this.mDashboardViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<DashboardViewModel>() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$special$$inlined$activityViewModel$default$6
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.dashboard.DashboardViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final DashboardViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function06 = function05;
                Function0 function07 = function02;
                Function0 function08 = function03;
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(DashboardViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function08, 4, null);
            }
        });
        final InvestmentsFragment investmentsFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier2 = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.trackers = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Trackers>() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.facilities.tracking.Trackers, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final Trackers invoke() {
                ComponentCallbacks componentCallbacks = investmentsFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(Trackers.class), qualifier2, objArr);
            }
        });
        this.mAdapter = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ListAdapter $r8$lambda$fHBZvW4HHIRsgZ0ovHae2C5XaNg;
                $r8$lambda$fHBZvW4HHIRsgZ0ovHae2C5XaNg = InvestmentsFragment.this.$r8$lambda$fHBZvW4HHIRsgZ0ovHae2C5XaNg(r0);
                return $r8$lambda$fHBZvW4HHIRsgZ0ovHae2C5XaNg;
            }
        });
        this.mAppRouterNavigatorObserver = new Observer() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                InvestmentsFragment.mAppRouterNavigatorObserver$lambda$2(InvestmentsFragment.this, (AppRoute.RouteTo) obj);
            }
        };
        this.mPrivateModeObserver = new FlowCollector() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$mPrivateModeObserver$1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) continuation);
            }

            public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                ListAdapter mAdapter;
                mAdapter = InvestmentsFragment.this.getMAdapter();
                mAdapter.notifyDataSetChanged();
                return Unit.INSTANCE;
            }
        };
        this.mShowBottomSheetWithOptions = new Observer() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                InvestmentsFragment.mShowBottomSheetWithOptions$lambda$4(InvestmentsFragment.this, (MfViewModel.SelectionDetailedBottomSheetUI) obj);
            }
        };
        this.mBottomSheetObserver = new BottomSheetObserver(investmentsFragment);
        ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$$ExternalSyntheticLambda10
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                InvestmentsFragment.notificationsResultLauncher$lambda$5(InvestmentsFragment.this, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.notificationsResultLauncher = registerForActivityResult;
    }

    public final Pair<Feature.InviteAFriendBadgeMode.Value, Feature.InviteAFriendBadgeMode.Config> getBadgeConfig() {
        return (Pair) this.badgeConfig.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair badgeConfig_delegate$lambda$0() {
        return FeatureProviders.INSTANCE.getBehaviourValueConfigOrNull(new Feature.InviteAFriendBadgeMode(), Reflection.getOrCreateKotlinClass(Feature.InviteAFriendBadgeMode.Value.class), Reflection.getOrCreateKotlinClass(Feature.InviteAFriendBadgeMode.Config.class));
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.Dashboard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: InvestmentsFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/dashboard/investments/InvestmentsFragment$ViewHolderType;", "", "<init>", "(Ljava/lang/String;I)V", "ActionCard", "Activity", "Alert", "EmptySection", "Header", "Notification", "PersonalDetailsUpdate", "Portfolio", "PortfolioApplication", "PortfolioPlaceholder", "RequiredActions", "ScrollableBanners", "SectionTitle", "SubSectionTitle", "SectionCta", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ViewHolderType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ViewHolderType[] $VALUES;
        public static final ViewHolderType ActionCard = new ViewHolderType("ActionCard", 0);
        public static final ViewHolderType Activity = new ViewHolderType("Activity", 1);
        public static final ViewHolderType Alert = new ViewHolderType("Alert", 2);
        public static final ViewHolderType EmptySection = new ViewHolderType("EmptySection", 3);
        public static final ViewHolderType Header = new ViewHolderType("Header", 4);
        public static final ViewHolderType Notification = new ViewHolderType("Notification", 5);
        public static final ViewHolderType PersonalDetailsUpdate = new ViewHolderType("PersonalDetailsUpdate", 6);
        public static final ViewHolderType Portfolio = new ViewHolderType("Portfolio", 7);
        public static final ViewHolderType PortfolioApplication = new ViewHolderType("PortfolioApplication", 8);
        public static final ViewHolderType PortfolioPlaceholder = new ViewHolderType("PortfolioPlaceholder", 9);
        public static final ViewHolderType RequiredActions = new ViewHolderType("RequiredActions", 10);
        public static final ViewHolderType ScrollableBanners = new ViewHolderType("ScrollableBanners", 11);
        public static final ViewHolderType SectionTitle = new ViewHolderType("SectionTitle", 12);
        public static final ViewHolderType SubSectionTitle = new ViewHolderType("SubSectionTitle", 13);
        public static final ViewHolderType SectionCta = new ViewHolderType("SectionCta", 14);

        private static final /* synthetic */ ViewHolderType[] $values() {
            return new ViewHolderType[]{ActionCard, Activity, Alert, EmptySection, Header, Notification, PersonalDetailsUpdate, Portfolio, PortfolioApplication, PortfolioPlaceholder, RequiredActions, ScrollableBanners, SectionTitle, SubSectionTitle, SectionCta};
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

    /* compiled from: InvestmentsFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/investments/InvestmentsFragment$Companion;", "", "<init>", "()V", "MORE_QUICK_ACTIONS_FRAGMENT_TAG", "", "getViewHolderType", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsFragment$ViewHolderType;", "item", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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
            if (item instanceof ActivityRow) {
                return ViewHolderType.Activity;
            }
            if (item instanceof AlertRow) {
                return ViewHolderType.Alert;
            }
            if (item instanceof EmptySectionRow) {
                return ViewHolderType.EmptySection;
            }
            if (item instanceof HeaderRow) {
                return ViewHolderType.Header;
            }
            if (item instanceof NotificationRow) {
                return ViewHolderType.Notification;
            }
            if (item instanceof NotificationUpdateCardRow) {
                return ViewHolderType.PersonalDetailsUpdate;
            }
            if (item instanceof PortfolioApplicationRow) {
                return ViewHolderType.PortfolioApplication;
            }
            if (item instanceof PortfolioRow) {
                return ViewHolderType.Portfolio;
            }
            if (item instanceof PortfolioPlaceholderRow) {
                return ViewHolderType.PortfolioPlaceholder;
            }
            if (item instanceof RequiredActionsRow) {
                return ViewHolderType.RequiredActions;
            }
            if (item instanceof ScrollableBannerComponent) {
                return ViewHolderType.ScrollableBanners;
            }
            if (item instanceof SectionTitleRow) {
                return ViewHolderType.SectionTitle;
            }
            if (item instanceof SubSectionTitleRow) {
                return ViewHolderType.SubSectionTitle;
            }
            if (item instanceof SectionCtaRow) {
                return ViewHolderType.SectionCta;
            }
            throw new IllegalArgumentException("View type not supported for item class: " + Reflection.getOrCreateKotlinClass(item.getClass()).getSimpleName());
        }
    }

    static {
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        MORE_QUICK_ACTIONS_FRAGMENT_TAG = uuid;
    }

    public final InvestmentsViewModel getMInvestmentsViewModel() {
        return (InvestmentsViewModel) this.mInvestmentsViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InboxViewModel getMInboxViewModel() {
        return (InboxViewModel) this.mInboxViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DashboardViewModel getMDashboardViewModel() {
        return (DashboardViewModel) this.mDashboardViewModel.getValue();
    }

    private final Trackers getTrackers() {
        return (Trackers) this.trackers.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ListAdapter<AbsDashboardViewHolderModel, RecyclerView.ViewHolder> getMAdapter() {
        return (ListAdapter) this.mAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mAppRouterNavigatorObserver$lambda$2(InvestmentsFragment investmentsFragment, AppRoute.RouteTo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppRouter.navigateTo$default(investmentsFragment.getAppRouter(), investmentsFragment.requireContext(), it, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mShowBottomSheetWithOptions$lambda$4(InvestmentsFragment investmentsFragment, MfViewModel.SelectionDetailedBottomSheetUI selectionDetailedBottomSheetUI) {
        if (selectionDetailedBottomSheetUI != null) {
            BottomSheetDialog.show$default(new BottomSheetDialog(), (Fragment) investmentsFragment, (List) selectionDetailedBottomSheetUI.getSelectionDetailedItems(), new BottomSheetDialog.OnItemSelectedListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$mShowBottomSheetWithOptions$1$1$1
                @Override // com.moneyfarm.dialogs.BottomSheetDialog.OnItemSelectedListener
                public void onItemClick(BottomSheetDialog dialog, FormCellSelectionDetailed item) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    Intrinsics.checkNotNullParameter(item, "item");
                    Function0<Unit> onClick = item.onClick();
                    if (onClick != null) {
                        onClick.invoke();
                    }
                }
            }, selectionDetailedBottomSheetUI.getTitle(), false, (String) null, (ButtonSimple.Style) null, (View.OnClickListener) null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notificationsResultLauncher$lambda$5(InvestmentsFragment investmentsFragment, Boolean isGranted) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        if (isGranted.booleanValue()) {
            investmentsFragment.getMInvestmentsViewModel().onMfaDeviceEnroll(investmentsFragment.getActivity(), investmentsFragment.getNotificationsResultLauncher());
            return;
        }
        PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
        Context requireContext = investmentsFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        PermissionUtils.Companion.showRationaleForPostNotifications$default(companion, requireContext, null, 2, null);
    }

    private final ActivityResultLauncher<String> getNotificationsResultLauncher() {
        return this.notificationsResultLauncher;
    }

    @Override // com.moneyfarm.MfAbsFragment
    public CharSequence getTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13951getHomeTabDashboardJxLJQgU(), new MfSParam[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenInvestmentsBinding inflate = ScreenInvestmentsBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.mInvestmentsBinding = inflate;
        ScreenInvestmentsBinding screenInvestmentsBinding = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvestmentsBinding");
            inflate = null;
        }
        SwipeRefreshLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        View onInflateView = onInflateView(root);
        ScreenInvestmentsBinding screenInvestmentsBinding2 = this.mInvestmentsBinding;
        if (screenInvestmentsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvestmentsBinding");
            screenInvestmentsBinding2 = null;
        }
        RecyclerView recyclerView = screenInvestmentsBinding2.recyclerView;
        Context context = onInflateView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.addItemDecoration(new DashboardViewHoldersDecoration(context, new Function1() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                InvestmentsFragment.ViewHolderType onCreateView$lambda$8$lambda$6;
                onCreateView$lambda$8$lambda$6 = InvestmentsFragment.onCreateView$lambda$8$lambda$6(((Integer) obj).intValue());
                return onCreateView$lambda$8$lambda$6;
            }
        }, new Function2() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DashboardViewHoldersDecoration.Spacing onCreateView$lambda$8$lambda$7;
                onCreateView$lambda$8$lambda$7 = InvestmentsFragment.onCreateView$lambda$8$lambda$7((InvestmentsFragment.ViewHolderType) obj, (InvestmentsFragment.ViewHolderType) obj2);
                return onCreateView$lambda$8$lambda$7;
            }
        }));
        recyclerView.setLayoutManager(new LinearLayoutManager(onInflateView.getContext(), 1, false));
        recyclerView.setAdapter(getMAdapter());
        recyclerView.setItemAnimator(null);
        ScreenInvestmentsBinding screenInvestmentsBinding3 = this.mInvestmentsBinding;
        if (screenInvestmentsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvestmentsBinding");
            screenInvestmentsBinding3 = null;
        }
        screenInvestmentsBinding3.refresh.setOnRefreshListener(this);
        ScreenInvestmentsBinding screenInvestmentsBinding4 = this.mInvestmentsBinding;
        if (screenInvestmentsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvestmentsBinding");
        } else {
            screenInvestmentsBinding = screenInvestmentsBinding4;
        }
        SwipeRefreshLayout refresh = screenInvestmentsBinding.refresh;
        Intrinsics.checkNotNullExpressionValue(refresh, "refresh");
        isNotAttached.customize(refresh);
        return onInflateView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ViewHolderType onCreateView$lambda$8$lambda$6(int i) {
        return (ViewHolderType) ViewHolderType.getEntries().get(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DashboardViewHoldersDecoration.Spacing onCreateView$lambda$8$lambda$7(ViewHolderType currentItemType, ViewHolderType viewHolderType) {
        Intrinsics.checkNotNullParameter(currentItemType, "currentItemType");
        if (viewHolderType != ViewHolderType.RequiredActions && viewHolderType != ViewHolderType.Header) {
            return viewHolderType == ViewHolderType.SectionTitle ? DashboardViewHoldersDecoration.Spacing.XL.INSTANCE : (currentItemType == ViewHolderType.SectionTitle && viewHolderType == ViewHolderType.SubSectionTitle) ? DashboardViewHoldersDecoration.Spacing.M.INSTANCE : viewHolderType == ViewHolderType.SubSectionTitle ? DashboardViewHoldersDecoration.Spacing.L.INSTANCE : currentItemType == ViewHolderType.SubSectionTitle ? DashboardViewHoldersDecoration.Spacing.S.INSTANCE : (CollectionsKt.listOf((Object[]) new ViewHolderType[]{ViewHolderType.Portfolio, ViewHolderType.PortfolioApplication}).contains(currentItemType) && CollectionsKt.contains(CollectionsKt.listOf((Object[]) new ViewHolderType[]{ViewHolderType.Portfolio, ViewHolderType.PortfolioApplication}), viewHolderType)) ? DashboardViewHoldersDecoration.Spacing.S.INSTANCE : (currentItemType == ViewHolderType.Activity && viewHolderType == ViewHolderType.Activity) ? DashboardViewHoldersDecoration.Spacing.None.INSTANCE : DashboardViewHoldersDecoration.Spacing.M.INSTANCE;
        }
        return DashboardViewHoldersDecoration.Spacing.S.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        InvestmentsFragment investmentsFragment = this;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(investmentsFragment), null, null, new InvestmentsFragment$onViewCreated$1(this, null), 3, null);
        getMInvestmentsViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), this.mAppRouterNavigatorObserver);
        getMInvestmentsViewModel().getShowBottomSheetWithOptionsLiveEvent().observe(getViewLifecycleOwner(), this.mShowBottomSheetWithOptions);
        getMInvestmentsViewModel().getShowBottomSheetLiveEvent().observe(getViewLifecycleOwner(), this.mBottomSheetObserver);
        getMInvestmentsViewModel().getLoadingLiveData().observe(getViewLifecycleOwner(), new InvestmentsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$9;
                onViewCreated$lambda$9 = InvestmentsFragment.onViewCreated$lambda$9(InvestmentsFragment.this, (LiveDataResult) obj);
                return onViewCreated$lambda$9;
            }
        }));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new InvestmentsFragment$onViewCreated$3(this, null), 3, null);
        MoreQuickActionsSheetFragment.Companion companion = MoreQuickActionsSheetFragment.INSTANCE;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        companion.registerQuickActionClickListener(childFragmentManager, investmentsFragment, new Function2() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$11;
                onViewCreated$lambda$11 = InvestmentsFragment.onViewCreated$lambda$11(InvestmentsFragment.this, (QuickActionUIModel.ClickAction) obj, (ITrackableEvent) obj2);
                return onViewCreated$lambda$11;
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(investmentsFragment), null, null, new InvestmentsFragment$onViewCreated$5(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$9(InvestmentsFragment investmentsFragment, LiveDataResult liveDataResult) {
        if (liveDataResult instanceof LiveDataResult.Failure) {
            investmentsFragment.setLoading(false);
            MfAlertUtils.INSTANCE.showError(investmentsFragment.requireContext(), ((LiveDataResult.Failure) liveDataResult).getErr());
        } else if (liveDataResult instanceof LiveDataResult.Loading) {
            investmentsFragment.setLoading(((LiveDataResult.Loading) liveDataResult).getLoading());
        } else if (liveDataResult instanceof LiveDataResult.Success) {
            investmentsFragment.onRefresh();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$11(InvestmentsFragment investmentsFragment, QuickActionUIModel.ClickAction action, ITrackableEvent iTrackableEvent) {
        Intrinsics.checkNotNullParameter(action, "action");
        investmentsFragment.quickActionClickHandler(action, iTrackableEvent);
        Fragment findFragmentByTag = investmentsFragment.getChildFragmentManager().findFragmentByTag(MORE_QUICK_ACTIONS_FRAGMENT_TAG);
        Intrinsics.checkNotNull(findFragmentByTag, "null cannot be cast to non-null type com.moneyfarm.sections.quickactions.MoreQuickActionsSheetFragment<*>");
        ((MoreQuickActionsSheetFragment) findFragmentByTag).dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    @Override // com.moneyfarm.MfAbsFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void customizeToolbar(Toolbar toolbar) {
        Drawable drawable;
        String str;
        Feature.InviteAFriendBadgeMode.Config second;
        String string;
        Toolbar toolbar2 = ToolbarUtils.setupForLogo$default(ToolbarUtils.INSTANCE, toolbar, getMInvestmentsViewModel().getUserPackageFlow(), 0, 2, null);
        if (toolbar2 == null) {
            return;
        }
        boolean isEnabled = FeatureProviders.INSTANCE.isEnabled(new Feature.AppInbox());
        toolbar2.inflateMenu(R.menu.dashboard_menu_top_investments);
        MenuItem findItem = toolbar2.getMenu().findItem(R.id.action_invite);
        findItem.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14125getInviteTitleJxLJQgU(), new MfSParam[0]));
        Pair<Feature.InviteAFriendBadgeMode.Value, Feature.InviteAFriendBadgeMode.Config> badgeConfig = getBadgeConfig();
        Feature.InviteAFriendBadgeMode.Value first = badgeConfig != null ? badgeConfig.getFirst() : null;
        int i = first == null ? -1 : WhenMappings.$EnumSwitchMapping$0[first.ordinal()];
        if (i != -1) {
            if (i == 1) {
                Pair<Feature.InviteAFriendBadgeMode.Value, Feature.InviteAFriendBadgeMode.Config> badgeConfig2 = getBadgeConfig();
                if (badgeConfig2 == null || (second = badgeConfig2.getSecond()) == null || (string = second.getString()) == null || (str = MfS.INSTANCE.smithers(string, new MfSParam[0])) == null) {
                    str = "";
                }
                HugeIcons icon = HugeIcons.INSTANCE.getIcon("gift");
                Context context = toolbar2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                drawable = isNotAttached.toolbarIconWithText$default(icon, context, 0, 0, true, str, false, 38, null);
            } else if (i == 2) {
                HugeIcons icon2 = HugeIcons.INSTANCE.getIcon("gift");
                Context context2 = toolbar2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                drawable = isNotAttached.toolbarIcon$default((IconInterface) icon2, context2, 0, 0, true, (Integer) null, false, 54, (Object) null);
            } else if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            findItem.setIcon(drawable);
            MenuItem findItem2 = toolbar2.getMenu().findItem(R.id.action_inbox);
            findItem2.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13955getInboxTitleJxLJQgU(), new MfSParam[0]));
            HugeIcons icon3 = HugeIcons.INSTANCE.getIcon("notification-01");
            Context context3 = toolbar2.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            findItem2.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon3, context3, 0, 0, false, (Integer) null, false, 62, (Object) null));
            findItem2.setVisible(isEnabled);
            toolbar2.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$$ExternalSyntheticLambda3
                @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean customizeToolbar$lambda$15$lambda$14;
                    customizeToolbar$lambda$15$lambda$14 = InvestmentsFragment.customizeToolbar$lambda$15$lambda$14(InvestmentsFragment.this, menuItem);
                    return customizeToolbar$lambda$15$lambda$14;
                }
            });
            if (isEnabled) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new InvestmentsFragment$customizeToolbar$1$4(this, toolbar2, null), 3, null);
            return;
        }
        HugeIcons icon4 = HugeIcons.INSTANCE.getIcon("gift");
        Context context4 = toolbar2.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        drawable = isNotAttached.toolbarIcon$default((IconInterface) icon4, context4, 0, 0, false, (Integer) null, false, 62, (Object) null);
        findItem.setIcon(drawable);
        MenuItem findItem22 = toolbar2.getMenu().findItem(R.id.action_inbox);
        findItem22.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13955getInboxTitleJxLJQgU(), new MfSParam[0]));
        HugeIcons icon32 = HugeIcons.INSTANCE.getIcon("notification-01");
        Context context32 = toolbar2.getContext();
        Intrinsics.checkNotNullExpressionValue(context32, "getContext(...)");
        findItem22.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon32, context32, 0, 0, false, (Integer) null, false, 62, (Object) null));
        findItem22.setVisible(isEnabled);
        toolbar2.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$$ExternalSyntheticLambda3
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                boolean customizeToolbar$lambda$15$lambda$14;
                customizeToolbar$lambda$15$lambda$14 = InvestmentsFragment.customizeToolbar$lambda$15$lambda$14(InvestmentsFragment.this, menuItem);
                return customizeToolbar$lambda$15$lambda$14;
            }
        });
        if (isEnabled) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean customizeToolbar$lambda$15$lambda$14(InvestmentsFragment investmentsFragment, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.action_invite) {
            AppRouter.navigateTo$default(investmentsFragment.getAppRouter(), investmentsFragment.getActivity(), new AppRoute.RouteToInvite(), false, 4, null);
            return true;
        }
        if (itemId != R.id.action_inbox) {
            return false;
        }
        AppRouter.navigateTo$default(investmentsFragment.getAppRouter(), investmentsFragment.getActivity(), new AppRoute.RouteToInbox(), false, 4, null);
        return true;
    }

    public final void scrollToTop() {
        ScreenInvestmentsBinding screenInvestmentsBinding = this.mInvestmentsBinding;
        if (screenInvestmentsBinding != null) {
            if (screenInvestmentsBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInvestmentsBinding");
                screenInvestmentsBinding = null;
            }
            screenInvestmentsBinding.recyclerView.smoothScrollToPosition(0);
        }
    }

    @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        update();
    }

    private final void update() {
        getMInboxViewModel().fetchMessages();
        getMInvestmentsViewModel().checkMfaDeviceEnroll(getActivity(), this.notificationsResultLauncher);
        ScreenInvestmentsBinding screenInvestmentsBinding = this.mInvestmentsBinding;
        if (screenInvestmentsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvestmentsBinding");
            screenInvestmentsBinding = null;
        }
        screenInvestmentsBinding.refresh.setRefreshing(false);
        setLoading(false);
        if (isAdded()) {
            Fragment parentFragment = getParentFragment();
            MfAbsFragment mfAbsFragment = parentFragment instanceof MfAbsFragment ? (MfAbsFragment) parentFragment : null;
            customizeToolbar(mfAbsFragment != null ? mfAbsFragment.getToolbar() : null);
            updateDashboardCards();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void updateCardList(List<? extends AbsDashboardViewHolderModel> list) {
        getMAdapter().submitList(list);
    }

    private final void updateDashboardCards() {
        getMInvestmentsViewModel().clearPortfolios();
        getMInvestmentsViewModel().fetchDashboardCards();
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        getMInvestmentsViewModel().onRefresh(new Function1() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onRefresh$lambda$16;
                onRefresh$lambda$16 = InvestmentsFragment.onRefresh$lambda$16(InvestmentsFragment.this, ((Boolean) obj).booleanValue());
                return onRefresh$lambda$16;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onRefresh$lambda$16(InvestmentsFragment investmentsFragment, boolean z) {
        if (z) {
            investmentsFragment.update();
        } else {
            ScreenInvestmentsBinding screenInvestmentsBinding = investmentsFragment.mInvestmentsBinding;
            if (screenInvestmentsBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInvestmentsBinding");
                screenInvestmentsBinding = null;
            }
            screenInvestmentsBinding.refresh.setRefreshing(false);
            investmentsFragment.setLoading(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void quickActionClickHandler(QuickActionUIModel.ClickAction<? extends InvestmentsCustomClickAction> action, ITrackableEvent trackingEvent) {
        if (action instanceof QuickActionUIModel.ClickAction.GoToRoute) {
            AppRouter.navigateTo$default(getAppRouter(), getContext(), ((QuickActionUIModel.ClickAction.GoToRoute) action).getRoute(), false, 4, null);
        } else {
            if (!(action instanceof QuickActionUIModel.ClickAction.Custom)) {
                throw new NoWhenBranchMatchedException();
            }
            if (!Intrinsics.areEqual((InvestmentsCustomClickAction) ((QuickActionUIModel.ClickAction.Custom) action).getValue(), InvestmentsCustomClickAction.ShareInvestingDiscoveryPicker.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            XODiscoveryPickerSheetFragment.INSTANCE.newInstance().show(getChildFragmentManager(), "xo_picker");
        }
        if (trackingEvent != null) {
            getTrackers().trackEvent(trackingEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: initAdapter, reason: merged with bridge method [inline-methods] */
    public final ListAdapter<AbsDashboardViewHolderModel, RecyclerView.ViewHolder> $r8$lambda$fHBZvW4HHIRsgZ0ovHae2C5XaNg(InvestmentsFragment fragment) {
        return new InvestmentsFragment$initAdapter$1(this, fragment, DashboardViewHolderDiffUtil.INSTANCE);
    }
}
