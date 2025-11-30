package com.moneyfarm.sections.activities;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.databinding.ScreenActivitiesBinding;
import com.moneyfarm.databinding.ScreenActivitiesWithToolbarBinding;
import com.moneyfarm.dialogs.BottomSheetFullscreenDialog;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.StickyButtonKt;
import com.moneyfarm.ds.composables.models.ActionCardImage;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardStyle;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.activities.ActivitiesActivity;
import com.moneyfarm.sections.activities.ActivitiesViewModel;
import com.moneyfarm.sections.activities.models.CTA;
import com.moneyfarm.sections.activities.models.CTAStyle;
import com.moneyfarm.sections.activities.models.CTAType;
import com.moneyfarm.sections.activities.models.Entry;
import com.moneyfarm.sections.activities.models.FilterCategory;
import com.moneyfarm.sections.activities.viewholders.ViewHolderActivity;
import com.moneyfarm.ui.HeaderSection;
import com.moneyfarm.ui.common.ComposeViewHolder;
import com.moneyfarm.ui.common.ViewHolderHeaderSection;
import com.moneyfarm.ui.common.ViewHolderLoadMore;
import com.moneyfarm.ui.models.ImageModel;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ActivitiesActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/activities/ActivitiesActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "ActivitiesFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ActivitiesActivity extends MfAbsPinActivity {
    private static final String PARAM_PORTFOLIO_ID = "PARAM_PORTFOLIO_ID";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ActivitiesActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/activities/ActivitiesActivity$Companion;", "", "<init>", "()V", "PARAM_PORTFOLIO_ID", "", "launch", "", "context", "Landroid/content/Context;", "portfolioId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, String portfolioId) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) ActivitiesActivity.class).putExtra("PARAM_PORTFOLIO_ID", portfolioId));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, ActivitiesFragment.INSTANCE.newInstance(getIntent().getStringExtra("PARAM_PORTFOLIO_ID"))).commitAllowingStateLoss();
    }

    /* compiled from: ActivitiesActivity.kt */
    @Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0007\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0002DEB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010#\u001a\u00020$H\u0016J\u0012\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J$\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u001a\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020*2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u0012\u00101\u001a\u00020&2\b\u00102\u001a\u0004\u0018\u000103H\u0016J\b\u00104\u001a\u00020&H\u0016J\b\u00105\u001a\u00020&H\u0016J\b\u00106\u001a\u00020&H\u0002J\u0018\u00107\u001a\u00020&2\u000e\u00108\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002J\u0010\u00109\u001a\u00020&2\u0006\u0010:\u001a\u00020\u001eH\u0002J&\u0010;\u001a\u00020&2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020&0AH\u0002J\u0016\u0010B\u001a\u00020&2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020&0AH\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000¨\u0006F²\u0006\n\u0010G\u001a\u00020HX\u008a\u0084\u0002²\u0006\u0010\u0010I\u001a\b\u0012\u0004\u0012\u00020\b0JX\u008a\u008e\u0002²\u0006\u0010\u0010K\u001a\b\u0012\u0004\u0012\u00020L0JX\u008a\u008e\u0002²\u0006\n\u0010M\u001a\u00020NX\u008a\u008e\u0002"}, d2 = {"Lcom/moneyfarm/sections/activities/ActivitiesActivity$ActivitiesFragment;", "Lcom/moneyfarm/MfAbsFragment;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$OnRefreshListener;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "mPortfolioId", "", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "Lkotlin/Lazy;", "mAdapter", "Lcom/moneyfarm/sections/activities/ActivitiesActivity$ActivitiesFragment$ActivitiesAdapter;", "mActivitiesViewModel", "Lcom/moneyfarm/sections/activities/ActivitiesViewModel;", "getMActivitiesViewModel", "()Lcom/moneyfarm/sections/activities/ActivitiesViewModel;", "mActivitiesViewModel$delegate", "mFiltersMenuItem", "Landroid/view/MenuItem;", "mLiveDataObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/activities/models/Entry;", "mEmptyStateConfigObserver", "Lcom/moneyfarm/sections/activities/ActivitiesViewModel$EmptyState;", "mFiltersDialog", "Lcom/moneyfarm/dialogs/BottomSheetFullscreenDialog;", "binding", "Lcom/moneyfarm/databinding/ScreenActivitiesBinding;", "getTitle", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "view", "customizeToolbar", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "onResume", "onRefresh", "updateBadge", "updateEntries", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "updateEmptyState", "config", "onEmptyStateCTA", "context", "Landroid/content/Context;", "type", "Lcom/moneyfarm/sections/activities/models/CTAType;", "onUpdateBadge", "Lkotlin/Function0;", "showFilters", "onDismiss", "Companion", "ActivitiesAdapter", "app_playStoreRelease", "filtersHaveChanged", "", "tempDestinationFilters", "", "tempCategoryFilters", "Lcom/moneyfarm/sections/activities/models/FilterCategory;", "tempDateFilter", "Lcom/moneyfarm/sections/activities/ActivitiesViewModel$Date;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ActivitiesFragment extends MfAbsFragment implements SwipeRefreshLayout.OnRefreshListener {
        private static final int VIEW_TYPE_CARD = 1;
        private static final int VIEW_TYPE_HEADER = 0;
        private static final int VIEW_TYPE_LOAD_MORE = 2;
        private static final int VIEW_TYPE_MGM_CARD = 3;
        private ScreenActivitiesBinding binding;

        /* renamed from: mActivitiesViewModel$delegate, reason: from kotlin metadata */
        private final Lazy mActivitiesViewModel;
        private final ActivitiesAdapter mAdapter;

        /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
        private final Lazy mAppRouter;
        private final Observer<ActivitiesViewModel.EmptyState> mEmptyStateConfigObserver;
        private BottomSheetFullscreenDialog mFiltersDialog;
        private MenuItem mFiltersMenuItem;
        private final Observer<LiveDataResult<List<Entry>>> mLiveDataObserver;
        private String mPortfolioId;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: ActivitiesActivity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[CTAStyle.values().length];
                try {
                    iArr[CTAStyle.Button.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CTAStyle.Link.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[CTAType.values().length];
                try {
                    iArr2[CTAType.AddFunds.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[CTAType.CreatePortfolio.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[CTAType.OpenFilters.ordinal()] = 3;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[CTAType.ReloadOnError.ordinal()] = 4;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ActivitiesFragment() {
            final ActivitiesFragment activitiesFragment = this;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            final Qualifier qualifier = null;
            final Object[] objArr = 0 == true ? 1 : 0;
            this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$special$$inlined$inject$default$1
                /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
                @Override // kotlin.jvm.functions.Function0
                public final AppRouter invoke() {
                    ComponentCallbacks componentCallbacks = activitiesFragment;
                    return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier, objArr);
                }
            });
            this.mAdapter = new ActivitiesAdapter(getMAppRouter());
            final ActivitiesFragment activitiesFragment2 = this;
            final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$special$$inlined$activityViewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final FragmentActivity invoke() {
                    return Fragment.this.requireActivity();
                }
            };
            final Qualifier qualifier2 = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mActivitiesViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ActivitiesViewModel>() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$special$$inlined$activityViewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.activities.ActivitiesViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final ActivitiesViewModel invoke() {
                    CreationExtras defaultViewModelCreationExtras;
                    Fragment fragment = Fragment.this;
                    Qualifier qualifier3 = qualifier2;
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
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ActivitiesViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier3, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
            this.mLiveDataObserver = new Observer() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda16
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ActivitiesActivity.ActivitiesFragment.mLiveDataObserver$lambda$0(ActivitiesActivity.ActivitiesFragment.this, (LiveDataResult) obj);
                }
            };
            this.mEmptyStateConfigObserver = new Observer() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda17
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ActivitiesActivity.ActivitiesFragment.mEmptyStateConfigObserver$lambda$1(ActivitiesActivity.ActivitiesFragment.this, (ActivitiesViewModel.EmptyState) obj);
                }
            };
        }

        /* compiled from: ActivitiesActivity.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/activities/ActivitiesActivity$ActivitiesFragment$Companion;", "", "<init>", "()V", "VIEW_TYPE_HEADER", "", "VIEW_TYPE_CARD", "VIEW_TYPE_LOAD_MORE", "VIEW_TYPE_MGM_CARD", "newInstance", "Lcom/moneyfarm/sections/activities/ActivitiesActivity$ActivitiesFragment;", "portfolioId", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public static /* synthetic */ ActivitiesFragment newInstance$default(Companion companion, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = null;
                }
                return companion.newInstance(str);
            }

            public final ActivitiesFragment newInstance(String portfolioId) {
                Bundle bundle = new Bundle();
                bundle.putString("PARAM_PORTFOLIO_ID", portfolioId);
                ActivitiesFragment activitiesFragment = new ActivitiesFragment();
                activitiesFragment.setArguments(bundle);
                return activitiesFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.ActivityList;
        }

        private final AppRouter getMAppRouter() {
            return (AppRouter) this.mAppRouter.getValue();
        }

        private final ActivitiesViewModel getMActivitiesViewModel() {
            return (ActivitiesViewModel) this.mActivitiesViewModel.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mLiveDataObserver$lambda$0(ActivitiesFragment activitiesFragment, LiveDataResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof LiveDataResult.Success) {
                activitiesFragment.updateEntries((List) ((LiveDataResult.Success) it).getData());
                activitiesFragment.setLoading(false);
            } else if ((it instanceof LiveDataResult.ErrorException) || (it instanceof LiveDataResult.Failure)) {
                activitiesFragment.setLoading(false);
            } else {
                if (!(it instanceof LiveDataResult.Loading)) {
                    throw new NoWhenBranchMatchedException();
                }
                activitiesFragment.setLoading(((LiveDataResult.Loading) it).getLoading());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mEmptyStateConfigObserver$lambda$1(ActivitiesFragment activitiesFragment, ActivitiesViewModel.EmptyState it) {
            Intrinsics.checkNotNullParameter(it, "it");
            activitiesFragment.updateEmptyState(it);
        }

        @Override // com.moneyfarm.MfAbsFragment
        public CharSequence getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13947getHomeTabActivitiesJxLJQgU(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            Bundle arguments = getArguments();
            this.mPortfolioId = arguments != null ? arguments.getString("PARAM_PORTFOLIO_ID") : null;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenActivitiesWithToolbarBinding inflate = ScreenActivitiesWithToolbarBinding.inflate(inflater, container, false);
            ScreenActivitiesBinding activities = inflate.activities;
            Intrinsics.checkNotNullExpressionValue(activities, "activities");
            this.binding = activities;
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            ScreenActivitiesBinding screenActivitiesBinding = null;
            MfAbsFragment.setupToolbar$default(this, getTitle(), false, 2, null);
            customizeToolbar(getToolbar());
            String str = this.mPortfolioId;
            if (str != null) {
                getMActivitiesViewModel().setForcedDestinationFilter(str);
            }
            ScreenActivitiesBinding screenActivitiesBinding2 = this.binding;
            if (screenActivitiesBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenActivitiesBinding2 = null;
            }
            RecyclerView recyclerView = screenActivitiesBinding2.recyclerView;
            ScreenActivitiesBinding screenActivitiesBinding3 = this.binding;
            if (screenActivitiesBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenActivitiesBinding3 = null;
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(screenActivitiesBinding3.recyclerView.getContext(), 1, false));
            ScreenActivitiesBinding screenActivitiesBinding4 = this.binding;
            if (screenActivitiesBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenActivitiesBinding4 = null;
            }
            screenActivitiesBinding4.recyclerView.setAdapter(this.mAdapter);
            ScreenActivitiesBinding screenActivitiesBinding5 = this.binding;
            if (screenActivitiesBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenActivitiesBinding5 = null;
            }
            screenActivitiesBinding5.refresh.setOnRefreshListener(this);
            ScreenActivitiesBinding screenActivitiesBinding6 = this.binding;
            if (screenActivitiesBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenActivitiesBinding = screenActivitiesBinding6;
            }
            SwipeRefreshLayout refresh = screenActivitiesBinding.refresh;
            Intrinsics.checkNotNullExpressionValue(refresh, "refresh");
            isNotAttached.customize(refresh);
            getMActivitiesViewModel().getEntriesLiveData().observe(getViewLifecycleOwner(), this.mLiveDataObserver);
            getMActivitiesViewModel().getEmptyStateLiveData().observe(getViewLifecycleOwner(), this.mEmptyStateConfigObserver);
            return onInflateView;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            if (this.mAdapter.getGlobalSize() > 0) {
                return;
            }
            onRefresh();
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
            toolbar.inflateMenu(R.menu.dashboard_menu_top_activities);
            MenuItem findItem = toolbar.getMenu().findItem(R.id.action_filter);
            findItem.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12958getActivityListFilterTitleJxLJQgU(), new MfSParam[0]));
            this.mFiltersMenuItem = findItem;
            if (findItem != null) {
                findItem.setVisible(false);
            }
            toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda10
                @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean customizeToolbar$lambda$8;
                    customizeToolbar$lambda$8 = ActivitiesActivity.ActivitiesFragment.customizeToolbar$lambda$8(ActivitiesActivity.ActivitiesFragment.this, menuItem);
                    return customizeToolbar$lambda$8;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean customizeToolbar$lambda$8(final ActivitiesFragment activitiesFragment, MenuItem menuItem) {
            if (menuItem.getItemId() != R.id.action_filter) {
                return false;
            }
            activitiesFragment.showFilters(new Function0() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit customizeToolbar$lambda$8$lambda$7;
                    customizeToolbar$lambda$8$lambda$7 = ActivitiesActivity.ActivitiesFragment.customizeToolbar$lambda$8$lambda$7(ActivitiesActivity.ActivitiesFragment.this);
                    return customizeToolbar$lambda$8$lambda$7;
                }
            });
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit customizeToolbar$lambda$8$lambda$7(ActivitiesFragment activitiesFragment) {
            activitiesFragment.updateBadge();
            return Unit.INSTANCE;
        }

        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            setLoading(false);
            updateBadge();
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
        public void onRefresh() {
            if (getView() == null) {
                return;
            }
            ScreenActivitiesBinding screenActivitiesBinding = this.binding;
            if (screenActivitiesBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenActivitiesBinding = null;
            }
            screenActivitiesBinding.refresh.setRefreshing(false);
            getMActivitiesViewModel().loadActivities();
        }

        private final void updateBadge() {
            Context context;
            MenuItem menuItem;
            View view = getView();
            if (view == null || (context = view.getContext()) == null || (menuItem = this.mFiltersMenuItem) == null) {
                return;
            }
            menuItem.setIcon(isNotAttached.toolbarIcon$default((IconInterface) HugeIcons.INSTANCE.getIcon("filter-vertical"), context, 0, 0, getMActivitiesViewModel().filtersCount() > 0, Integer.valueOf(getMActivitiesViewModel().filtersCount()), false, 38, (Object) null));
        }

        private final void updateEntries(List<? extends Entry> entries) {
            if (getView() == null) {
                return;
            }
            ScreenActivitiesBinding screenActivitiesBinding = null;
            if (entries == null || !(!entries.isEmpty())) {
                ScreenActivitiesBinding screenActivitiesBinding2 = this.binding;
                if (screenActivitiesBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenActivitiesBinding = screenActivitiesBinding2;
                }
                screenActivitiesBinding.recyclerView.setVisibility(4);
                return;
            }
            this.mAdapter.setEntries(entries);
            ScreenActivitiesBinding screenActivitiesBinding3 = this.binding;
            if (screenActivitiesBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenActivitiesBinding = screenActivitiesBinding3;
            }
            screenActivitiesBinding.recyclerView.setVisibility(0);
            MenuItem menuItem = this.mFiltersMenuItem;
            if (menuItem != null) {
                menuItem.setVisible(true);
            }
        }

        private final void updateEmptyState(final ActivitiesViewModel.EmptyState config) {
            EmptyStateData.Cta cta;
            final EmptyStateData.Generic generic;
            EmptyStateData.Cta.Style style;
            if (getView() == null) {
                return;
            }
            ScreenActivitiesBinding screenActivitiesBinding = null;
            if (config instanceof ActivitiesViewModel.EmptyState.Hidden) {
                ScreenActivitiesBinding screenActivitiesBinding2 = this.binding;
                if (screenActivitiesBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenActivitiesBinding = screenActivitiesBinding2;
                }
                screenActivitiesBinding.activitiesEmptyState.setVisibility(4);
                return;
            }
            if (config instanceof ActivitiesViewModel.EmptyState.Error) {
                generic = new EmptyStateData.Error(null, config.getTitle(), config.getText(), ((ActivitiesViewModel.EmptyState.Error) config).getCta().getLabel(), new Function0() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit updateEmptyState$lambda$10;
                        updateEmptyState$lambda$10 = ActivitiesActivity.ActivitiesFragment.updateEmptyState$lambda$10(ActivitiesActivity.ActivitiesFragment.this, config);
                        return updateEmptyState$lambda$10;
                    }
                }, 1, null);
            } else {
                if (!(config instanceof ActivitiesViewModel.EmptyState.Generic)) {
                    throw new NoWhenBranchMatchedException();
                }
                String title = config.getTitle();
                String text = config.getText();
                ActivitiesViewModel.EmptyState.Generic generic2 = (ActivitiesViewModel.EmptyState.Generic) config;
                IconInterface icon = generic2.getIcon();
                final CTA cta2 = generic2.getCta();
                if (cta2 != null) {
                    String label = cta2.getLabel();
                    int i = WhenMappings.$EnumSwitchMapping$0[cta2.getStyle().ordinal()];
                    if (i == 1) {
                        style = EmptyStateData.Cta.Style.ButtonPrimary;
                    } else {
                        if (i != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        style = EmptyStateData.Cta.Style.Link;
                    }
                    cta = new EmptyStateData.Cta(label, style, new Function0() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit updateEmptyState$lambda$13$lambda$12;
                            updateEmptyState$lambda$13$lambda$12 = ActivitiesActivity.ActivitiesFragment.updateEmptyState$lambda$13$lambda$12(ActivitiesActivity.ActivitiesFragment.this, cta2);
                            return updateEmptyState$lambda$13$lambda$12;
                        }
                    });
                } else {
                    cta = null;
                }
                generic = new EmptyStateData.Generic(null, title, text, icon, cta, 1, null);
            }
            MenuItem menuItem = this.mFiltersMenuItem;
            if (menuItem != null) {
                menuItem.setVisible(config.getShowFiltersMenuItem());
            }
            ScreenActivitiesBinding screenActivitiesBinding3 = this.binding;
            if (screenActivitiesBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenActivitiesBinding3 = null;
            }
            screenActivitiesBinding3.activitiesEmptyState.setContent(ComposableLambdaKt.composableLambdaInstance(1825523882, true, new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit updateEmptyState$lambda$15;
                    updateEmptyState$lambda$15 = ActivitiesActivity.ActivitiesFragment.updateEmptyState$lambda$15(EmptyStateData.this, (Composer) obj, ((Integer) obj2).intValue());
                    return updateEmptyState$lambda$15;
                }
            }));
            ScreenActivitiesBinding screenActivitiesBinding4 = this.binding;
            if (screenActivitiesBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenActivitiesBinding = screenActivitiesBinding4;
            }
            screenActivitiesBinding.activitiesEmptyState.setVisibility(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit updateEmptyState$lambda$10(final ActivitiesFragment activitiesFragment, ActivitiesViewModel.EmptyState emptyState) {
            ScreenActivitiesBinding screenActivitiesBinding = activitiesFragment.binding;
            if (screenActivitiesBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenActivitiesBinding = null;
            }
            Context context = screenActivitiesBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            activitiesFragment.onEmptyStateCTA(context, ((ActivitiesViewModel.EmptyState.Error) emptyState).getCta().getCtaType(), new Function0() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit updateEmptyState$lambda$10$lambda$9;
                    updateEmptyState$lambda$10$lambda$9 = ActivitiesActivity.ActivitiesFragment.updateEmptyState$lambda$10$lambda$9(ActivitiesActivity.ActivitiesFragment.this);
                    return updateEmptyState$lambda$10$lambda$9;
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit updateEmptyState$lambda$10$lambda$9(ActivitiesFragment activitiesFragment) {
            activitiesFragment.updateBadge();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit updateEmptyState$lambda$13$lambda$12(final ActivitiesFragment activitiesFragment, CTA cta) {
            ScreenActivitiesBinding screenActivitiesBinding = activitiesFragment.binding;
            if (screenActivitiesBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenActivitiesBinding = null;
            }
            Context context = screenActivitiesBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            activitiesFragment.onEmptyStateCTA(context, cta.getCtaType(), new Function0() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit updateEmptyState$lambda$13$lambda$12$lambda$11;
                    updateEmptyState$lambda$13$lambda$12$lambda$11 = ActivitiesActivity.ActivitiesFragment.updateEmptyState$lambda$13$lambda$12$lambda$11(ActivitiesActivity.ActivitiesFragment.this);
                    return updateEmptyState$lambda$13$lambda$12$lambda$11;
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit updateEmptyState$lambda$13$lambda$12$lambda$11(ActivitiesFragment activitiesFragment) {
            activitiesFragment.updateBadge();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit updateEmptyState$lambda$15(final EmptyStateData emptyStateData, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C310@12127L252,310@12112L267:ActivitiesActivity.kt#lnq2o8");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1825523882, i, -1, "com.moneyfarm.sections.activities.ActivitiesActivity.ActivitiesFragment.updateEmptyState.<anonymous> (ActivitiesActivity.kt:310)");
                }
                MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1737623982, true, new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit updateEmptyState$lambda$15$lambda$14;
                        updateEmptyState$lambda$15$lambda$14 = ActivitiesActivity.ActivitiesFragment.updateEmptyState$lambda$15$lambda$14(EmptyStateData.this, (Composer) obj, ((Integer) obj2).intValue());
                        return updateEmptyState$lambda$15$lambda$14;
                    }
                }, composer, 54), composer, 24576, 15);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit updateEmptyState$lambda$15$lambda$14(EmptyStateData emptyStateData, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C311@12149L212:ActivitiesActivity.kt#lnq2o8");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1737623982, i, -1, "com.moneyfarm.sections.activities.ActivitiesActivity.ActivitiesFragment.updateEmptyState.<anonymous>.<anonymous> (ActivitiesActivity.kt:311)");
                }
                EmptyStateKt.m12026EmptyState8iNrtrE(emptyStateData, PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0, composer, EmptyStateData.$stable, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        private final void onEmptyStateCTA(Context context, CTAType type, final Function0<Unit> onUpdateBadge) {
            int i = WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
            if (i == 1) {
                AppRouter.navigateTo$default(getMAppRouter(), context, new AppRoute.RouteToAddMoney(), false, 4, null);
                return;
            }
            if (i == 2) {
                AppRouter.navigateTo$default(getMAppRouter(), context, new AppRoute.RouteToExplore(false, 1, null), false, 4, null);
            } else if (i == 3) {
                showFilters(new Function0() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onEmptyStateCTA$lambda$16;
                        onEmptyStateCTA$lambda$16 = ActivitiesActivity.ActivitiesFragment.onEmptyStateCTA$lambda$16(Function0.this);
                        return onEmptyStateCTA$lambda$16;
                    }
                });
            } else {
                if (i != 4) {
                    return;
                }
                getMActivitiesViewModel().loadActivities();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onEmptyStateCTA$lambda$16(Function0 function0) {
            function0.invoke();
            return Unit.INSTANCE;
        }

        private final synchronized void showFilters(final Function0<Unit> onDismiss) {
            if (this.mFiltersDialog != null) {
                return;
            }
            final View view = getView();
            if (view == null) {
                return;
            }
            setLoading(true);
            getMActivitiesViewModel().getFiltersLiveData().observe(getViewLifecycleOwner(), new ActivitiesActivityKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit showFilters$lambda$58;
                    showFilters$lambda$58 = ActivitiesActivity.ActivitiesFragment.showFilters$lambda$58(ActivitiesActivity.ActivitiesFragment.this, onDismiss, view, (List) obj);
                    return showFilters$lambda$58;
                }
            }));
            getMActivitiesViewModel().getDestinationFilters();
        }

        private static final void showFilters$showFilters(View view, final ActivitiesFragment activitiesFragment, final List<ActivitiesViewModel.FilterData> list, final Function0<Unit> function0) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ComposeView composeView = new ComposeView(context, null, 0, 6, null);
            composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-36652349, true, new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit showFilters$showFilters$lambda$55$lambda$54;
                    showFilters$showFilters$lambda$55$lambda$54 = ActivitiesActivity.ActivitiesFragment.showFilters$showFilters$lambda$55$lambda$54(ActivitiesActivity.ActivitiesFragment.this, list, (Composer) obj, ((Integer) obj2).intValue());
                    return showFilters$showFilters$lambda$55$lambda$54;
                }
            }));
            activitiesFragment.setLoading(false);
            BottomSheetFullscreenDialog bottomSheetFullscreenDialog = new BottomSheetFullscreenDialog();
            FragmentManager childFragmentManager = activitiesFragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            BottomSheetFullscreenDialog customView = bottomSheetFullscreenDialog.show(childFragmentManager, view).setCustomView(composeView, true);
            customView.setSkipCollapsed(true);
            customView.setIsDraggable(false);
            customView.setOnDismissListener(new Function1() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit showFilters$showFilters$lambda$57$lambda$56;
                    showFilters$showFilters$lambda$57$lambda$56 = ActivitiesActivity.ActivitiesFragment.showFilters$showFilters$lambda$57$lambda$56(ActivitiesActivity.ActivitiesFragment.this, function0, (BottomSheetDialogFragment) obj);
                    return showFilters$showFilters$lambda$57$lambda$56;
                }
            });
            activitiesFragment.mFiltersDialog = customView;
            Trackers.INSTANCE.trackScreen(TrackableScreen.ActivityFilters, null, null, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showFilters$showFilters$lambda$55$lambda$54(final ActivitiesFragment activitiesFragment, final List list, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C346@13650L29,361@14524L9091,361@14509L9106:ActivitiesActivity.kt#lnq2o8");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-36652349, i, -1, "com.moneyfarm.sections.activities.ActivitiesActivity.ActivitiesFragment.showFilters.showFilters.<anonymous>.<anonymous> (ActivitiesActivity.kt:346)");
                }
                final State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(activitiesFragment.getMActivitiesViewModel().getFilterChangedFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
                MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1200666049, true, new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53;
                        showFilters$showFilters$lambda$55$lambda$54$lambda$53 = ActivitiesActivity.ActivitiesFragment.showFilters$showFilters$lambda$55$lambda$54$lambda$53(ActivitiesActivity.ActivitiesFragment.this, collectAsStateWithLifecycle, list, (Composer) obj, ((Integer) obj2).intValue());
                        return showFilters$showFilters$lambda$55$lambda$54$lambda$53;
                    }
                }, composer, 54), composer, 24576, 15);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        private static final void showFilters$showFilters$lambda$55$lambda$54$addSection(String str, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i) {
            ComposerKt.sourceInformationMarkerStart(composer, 98104604, "C(addSection)N(titleKey:com.moneyfarm.i18n.MfSSmithersKey,content)350@13845L612:ActivitiesActivity.kt#lnq2o8");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(98104604, i, -1, "com.moneyfarm.sections.activities.ActivitiesActivity.ActivitiesFragment.showFilters.showFilters.<anonymous>.<anonymous>.addSection (ActivitiesActivity.kt:349)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
            Alignment.Horizontal start = Alignment.INSTANCE.getStart();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), start, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1223paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -411889929, "C353@14165L7,354@14252L10,355@14326L6,351@13985L400,357@14418L9:ActivitiesActivity.kt#lnq2o8");
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier.Companion companion2 = companion;
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(companion2, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 5, null);
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(((SmithersContext) consume).mo10998smithersCeaDx_A(str, new MfSParam[0]), m1225paddingqDBjuR0$default, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            function2.invoke(composer, Integer.valueOf((i >> 3) & 14));
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53(final ActivitiesFragment activitiesFragment, final State state, final List list, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C362@14570L9019,362@14554L9035:ActivitiesActivity.kt#lnq2o8");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1200666049, i, -1, "com.moneyfarm.sections.activities.ActivitiesActivity.ActivitiesFragment.showFilters.showFilters.<anonymous>.<anonymous>.<anonymous> (ActivitiesActivity.kt:362)");
                }
                SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(334887199, true, new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52;
                        showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52 = ActivitiesActivity.ActivitiesFragment.showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52(ActivitiesActivity.ActivitiesFragment.this, state, list, (Composer) obj, ((Integer) obj2).intValue());
                        return showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52;
                    }
                }, composer, 54), composer, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52(final ActivitiesFragment activitiesFragment, State state, final List list, Composer composer, int i) {
            MutableState mutableStateOf$default;
            int i2;
            MutableState mutableStateOf$default2;
            ComposerKt.sourceInformation(composer, "C363@14604L8955:ActivitiesActivity.kt#lnq2o8");
            if (composer.shouldExecute((i & 3) != 2, i & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(334887199, i, -1, "com.moneyfarm.sections.activities.ActivitiesActivity.ActivitiesFragment.showFilters.showFilters.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ActivitiesActivity.kt:363)");
                }
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1784964070, "C370@15057L498,367@14801L792,385@15873L21,382@15689L5786,462@21691L131,468@22121L1249,460@21564L1961:ActivitiesActivity.kt#lnq2o8");
                MfToolbarKt.MfToolbar(ComposableSingletons$ActivitiesActivityKt.INSTANCE.getLambda$1099465292$app_playStoreRelease(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(704718536, true, new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$21;
                        showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$21 = ActivitiesActivity.ActivitiesFragment.showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$21(ActivitiesActivity.ActivitiesFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                        return showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$21;
                    }
                }, composer, 54), null, null, composer, 24630, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR);
                Modifier verticalScroll$default = ScrollKt.verticalScroll$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, verticalScroll$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
                Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1435267768, "C389@16171L97,414@18227L94,415@18429L1376,415@18362L1443,437@20021L89,438@20214L1172,438@20151L1235,456@21428L9:ActivitiesActivity.kt#lnq2o8");
                boolean showFilters$showFilters$lambda$55$lambda$54$lambda$17 = showFilters$showFilters$lambda$55$lambda$54$lambda$17(state);
                ComposerKt.sourceInformationMarkerStart(composer, -739039860, "CC(remember):ActivitiesActivity.kt#9igjgp");
                boolean changed = composer.changed(showFilters$showFilters$lambda$55$lambda$54$lambda$17);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(activitiesFragment.getMActivitiesViewModel().getTempDestinationFilters(), null, 2, null);
                    composer.updateRememberedValue(mutableStateOf$default);
                    rememberedValue = mutableStateOf$default;
                }
                final MutableState mutableState = (MutableState) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (activitiesFragment.getMActivitiesViewModel().hasForcedDestinationFilter()) {
                    i2 = 54;
                    composer.startReplaceGroup(-1451444809);
                } else {
                    composer.startReplaceGroup(-1435159300);
                    ComposerKt.sourceInformation(composer, "391@16481L1469,391@16411L1539");
                    i2 = 54;
                    showFilters$showFilters$lambda$55$lambda$54$addSection(MfSSmithersKey.INSTANCE.m12956getActivityListFilterFilterByDestinationTitleJxLJQgU(), ComposableLambdaKt.rememberComposableLambda(-223169064, true, new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$28;
                            showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$28 = ActivitiesActivity.ActivitiesFragment.showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$28(list, activitiesFragment, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                            return showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$28;
                        }
                    }, composer, 54), composer, 48);
                }
                composer.endReplaceGroup();
                final List<FilterCategory> categoryFilters = activitiesFragment.getMActivitiesViewModel().getCategoryFilters();
                boolean showFilters$showFilters$lambda$55$lambda$54$lambda$172 = showFilters$showFilters$lambda$55$lambda$54$lambda$17(state);
                ComposerKt.sourceInformationMarkerStart(composer, -738974071, "CC(remember):ActivitiesActivity.kt#9igjgp");
                boolean changed2 = composer.changed(showFilters$showFilters$lambda$55$lambda$54$lambda$172);
                Object rememberedValue2 = composer.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(activitiesFragment.getMActivitiesViewModel().getTempCategoryFilters(), null, 2, null);
                    composer.updateRememberedValue(mutableStateOf$default2);
                    rememberedValue2 = mutableStateOf$default2;
                }
                final MutableState mutableState2 = (MutableState) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer);
                showFilters$showFilters$lambda$55$lambda$54$addSection(MfSSmithersKey.INSTANCE.m12950getActivityListFilterFilterByCategoryTitleJxLJQgU(), ComposableLambdaKt.rememberComposableLambda(-1041374979, true, new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$35;
                        showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$35 = ActivitiesActivity.ActivitiesFragment.showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$35(categoryFilters, activitiesFragment, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                        return showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$35;
                    }
                }, composer, i2), composer, 48);
                final EnumEntries<ActivitiesViewModel.Date> dateFilters = activitiesFragment.getMActivitiesViewModel().getDateFilters();
                boolean showFilters$showFilters$lambda$55$lambda$54$lambda$173 = showFilters$showFilters$lambda$55$lambda$54$lambda$17(state);
                ComposerKt.sourceInformationMarkerStart(composer, -738916668, "CC(remember):ActivitiesActivity.kt#9igjgp");
                boolean changed3 = composer.changed(showFilters$showFilters$lambda$55$lambda$54$lambda$173);
                Object rememberedValue3 = composer.rememberedValue();
                if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(activitiesFragment.getMActivitiesViewModel().getMTempDateFilter(), null, 2, null);
                    composer.updateRememberedValue(rememberedValue3);
                }
                final MutableState mutableState3 = (MutableState) rememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composer);
                showFilters$showFilters$lambda$55$lambda$54$addSection(MfSSmithersKey.INSTANCE.m12951getActivityListFilterFilterByDateTitleJxLJQgU(), ComposableLambdaKt.rememberComposableLambda(-1905464396, true, new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$42;
                        showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$42 = ActivitiesActivity.ActivitiesFragment.showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$42(EnumEntries.this, activitiesFragment, mutableState3, (Composer) obj, ((Integer) obj2).intValue());
                        return showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$42;
                    }
                }, composer, i2), composer, 48);
                SpacersKt.Spacer8(composer, 0);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonSimpleModel[] buttonSimpleModelArr = new ButtonSimpleModel[2];
                String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12957getActivityListFilterResetJxLJQgU(), new MfSParam[0]);
                ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -888651592, "CC(remember):ActivitiesActivity.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(activitiesFragment);
                Object rememberedValue4 = composer.rememberedValue();
                if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$45$lambda$44;
                            showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$45$lambda$44 = ActivitiesActivity.ActivitiesFragment.showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$45$lambda$44(ActivitiesActivity.ActivitiesFragment.this);
                            return showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$45$lambda$44;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                buttonSimpleModelArr[0] = new ButtonSimpleModel(m12700smithersCeaDx_A, false, false, null, null, secondary, (Function0) rememberedValue4, 30, null);
                String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(showFilters$showFilters$lambda$55$lambda$54$lambda$17(state) ? MfSSmithersKey.INSTANCE.m13895getGenericCtaApplyJxLJQgU() : MfSSmithersKey.INSTANCE.m13902getGenericCtaDismissJxLJQgU(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(composer, -888636714, "CC(remember):ActivitiesActivity.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(activitiesFragment);
                Object rememberedValue5 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50$lambda$49;
                            showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50$lambda$49 = ActivitiesActivity.ActivitiesFragment.showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50$lambda$49(ActivitiesActivity.ActivitiesFragment.this);
                            return showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50$lambda$49;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                buttonSimpleModelArr[1] = new ButtonSimpleModel(m12700smithersCeaDx_A2, false, false, null, null, null, (Function0) rememberedValue5, 62, null);
                StickyButtonKt.StickyButton(buttonSimpleModelArr, null, null, null, composer, 0, 14);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$21(final ActivitiesFragment activitiesFragment, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C372@15173L203,371@15103L410:ActivitiesActivity.kt#lnq2o8");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(704718536, i, -1, "com.moneyfarm.sections.activities.ActivitiesActivity.ActivitiesFragment.showFilters.showFilters.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ActivitiesActivity.kt:371)");
                }
                ComposerKt.sourceInformationMarkerStart(composer, -1370315757, "CC(remember):ActivitiesActivity.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(activitiesFragment);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$21$lambda$20$lambda$19;
                            showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$21$lambda$20$lambda$19 = ActivitiesActivity.ActivitiesFragment.showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$21$lambda$20$lambda$19(ActivitiesActivity.ActivitiesFragment.this);
                            return showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$21$lambda$20$lambda$19;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                IconButtonKt.IconButton((Function0) rememberedValue, null, false, null, ComposableSingletons$ActivitiesActivityKt.INSTANCE.m18164getLambda$1699804500$app_playStoreRelease(), composer, 24576, 14);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$21$lambda$20$lambda$19(ActivitiesFragment activitiesFragment) {
            BottomSheetFullscreenDialog bottomSheetFullscreenDialog = activitiesFragment.mFiltersDialog;
            if (bottomSheetFullscreenDialog != null) {
                bottomSheetFullscreenDialog.dismiss();
            }
            activitiesFragment.mFiltersDialog = null;
            return Unit.INSTANCE;
        }

        private static final Set<String> showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$23(MutableState<Set<String>> mutableState) {
            return mutableState.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$28(List list, final ActivitiesFragment activitiesFragment, final MutableState mutableState, Composer composer, int i) {
            String str;
            boolean z;
            Composer composer2 = composer;
            ComposerKt.sourceInformation(composer2, "C*400@17262L592,393@16641L1213:ActivitiesActivity.kt#lnq2o8");
            if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-223169064, i, -1, "com.moneyfarm.sections.activities.ActivitiesActivity.ActivitiesFragment.showFilters.showFilters.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ActivitiesActivity.kt:392)");
                }
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final ActivitiesViewModel.FilterData filterData = (ActivitiesViewModel.FilterData) obj;
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    String name = filterData.getName();
                    if (name == null) {
                        name = "";
                    }
                    boolean z2 = i2 == 0;
                    if (i2 == CollectionsKt.getLastIndex(list)) {
                        str = name;
                        z = true;
                    } else {
                        str = name;
                        z = false;
                    }
                    boolean contains = showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$23(mutableState).contains(filterData.getId());
                    ComposerKt.sourceInformationMarkerStart(composer2, -1672220387, "CC(remember):ActivitiesActivity.kt#9igjgp");
                    boolean changedInstance = composer2.changedInstance(activitiesFragment) | composer2.changed(filterData) | composer2.changed(mutableState);
                    Object rememberedValue = composer2.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$28$lambda$27$lambda$26$lambda$25;
                                showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$28$lambda$27$lambda$26$lambda$25 = ActivitiesActivity.ActivitiesFragment.showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$28$lambda$27$lambda$26$lambda$25(ActivitiesActivity.ActivitiesFragment.this, filterData, mutableState, ((Boolean) obj2).booleanValue());
                                return showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$28$lambda$27$lambda$26$lambda$25;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ActivitiesActivityKt.access$FilterItem(fillMaxWidth$default, str, z2, z, true, contains, (Function1) rememberedValue, composer2, 24582);
                    composer2 = composer;
                    i2 = i3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$28$lambda$27$lambda$26$lambda$25(ActivitiesFragment activitiesFragment, ActivitiesViewModel.FilterData filterData, MutableState mutableState, boolean z) {
            activitiesFragment.getMActivitiesViewModel().setTempDestinationFilter(filterData.getId(), z);
            if (z) {
                mutableState.setValue(SetsKt.plus(showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$23(mutableState), filterData.getId()));
            } else {
                mutableState.setValue(SetsKt.minus(showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$23(mutableState), filterData.getId()));
            }
            return Unit.INSTANCE;
        }

        private static final Set<FilterCategory> showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$30(MutableState<Set<FilterCategory>> mutableState) {
            return mutableState.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$35(List list, final ActivitiesFragment activitiesFragment, final MutableState mutableState, Composer composer, int i) {
            String str;
            boolean z;
            Composer composer2 = composer;
            ComposerKt.sourceInformation(composer2, "C*419@18749L7,424@19180L537,417@18575L1142:ActivitiesActivity.kt#lnq2o8");
            if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1041374979, i, -1, "com.moneyfarm.sections.activities.ActivitiesActivity.ActivitiesFragment.showFilters.showFilters.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ActivitiesActivity.kt:416)");
                }
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final FilterCategory filterCategory = (FilterCategory) obj;
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = composer2.consume(localSmithers);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    String mo10998smithersCeaDx_A = ((SmithersContext) consume).mo10998smithersCeaDx_A(filterCategory.getTitle(), new MfSParam[0]);
                    boolean z2 = i2 == 0;
                    if (i2 == CollectionsKt.getLastIndex(list)) {
                        str = mo10998smithersCeaDx_A;
                        z = true;
                    } else {
                        str = mo10998smithersCeaDx_A;
                        z = false;
                    }
                    boolean contains = showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$30(mutableState).contains(filterCategory);
                    ComposerKt.sourceInformationMarkerStart(composer2, 261787735, "CC(remember):ActivitiesActivity.kt#9igjgp");
                    boolean changedInstance = composer2.changedInstance(activitiesFragment) | composer2.changed(filterCategory.ordinal()) | composer2.changed(mutableState);
                    Object rememberedValue = composer2.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$35$lambda$34$lambda$33$lambda$32;
                                showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$35$lambda$34$lambda$33$lambda$32 = ActivitiesActivity.ActivitiesFragment.showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$35$lambda$34$lambda$33$lambda$32(ActivitiesActivity.ActivitiesFragment.this, filterCategory, mutableState, ((Boolean) obj2).booleanValue());
                                return showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$35$lambda$34$lambda$33$lambda$32;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ActivitiesActivityKt.access$FilterItem(fillMaxWidth$default, str, z2, z, true, contains, (Function1) rememberedValue, composer2, 24582);
                    composer2 = composer;
                    i2 = i3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$35$lambda$34$lambda$33$lambda$32(ActivitiesFragment activitiesFragment, FilterCategory filterCategory, MutableState mutableState, boolean z) {
            activitiesFragment.getMActivitiesViewModel().setTempCategoryFilter(filterCategory, z);
            if (z) {
                mutableState.setValue(SetsKt.plus(showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$30(mutableState), filterCategory));
            } else {
                mutableState.setValue(SetsKt.minus(showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$30(mutableState), filterCategory));
            }
            return Unit.INSTANCE;
        }

        private static final ActivitiesViewModel.Date showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$37(MutableState<ActivitiesViewModel.Date> mutableState) {
            return mutableState.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$42(EnumEntries enumEntries, final ActivitiesFragment activitiesFragment, final MutableState mutableState, Composer composer, int i) {
            String str;
            boolean z;
            Composer composer2 = composer;
            ComposerKt.sourceInformation(composer2, "C*442@20526L7,447@20934L364,440@20352L946:ActivitiesActivity.kt#lnq2o8");
            if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1905464396, i, -1, "com.moneyfarm.sections.activities.ActivitiesActivity.ActivitiesFragment.showFilters.showFilters.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ActivitiesActivity.kt:439)");
                }
                int i2 = 0;
                for (Object obj : enumEntries) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final ActivitiesViewModel.Date date = (ActivitiesViewModel.Date) obj;
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = composer2.consume(localSmithers);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    String mo10998smithersCeaDx_A = ((SmithersContext) consume).mo10998smithersCeaDx_A(date.getTitle(), new MfSParam[0]);
                    boolean z2 = i2 == 0;
                    if (i2 == CollectionsKt.getLastIndex(enumEntries)) {
                        str = mo10998smithersCeaDx_A;
                        z = true;
                    } else {
                        str = mo10998smithersCeaDx_A;
                        z = false;
                    }
                    boolean z3 = showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$37(mutableState) == date;
                    ComposerKt.sourceInformationMarkerStart(composer2, -450928919, "CC(remember):ActivitiesActivity.kt#9igjgp");
                    boolean changedInstance = composer2.changedInstance(activitiesFragment) | composer2.changed(date.ordinal()) | composer2.changed(mutableState);
                    Object rememberedValue = composer2.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39;
                                showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39 = ActivitiesActivity.ActivitiesFragment.showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39(ActivitiesActivity.ActivitiesFragment.this, date, mutableState, ((Boolean) obj2).booleanValue());
                                return showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ActivitiesActivityKt.access$FilterItem(fillMaxWidth$default, str, z2, z, false, z3, (Function1) rememberedValue, composer2, 24582);
                    composer2 = composer;
                    i2 = i3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39(ActivitiesFragment activitiesFragment, ActivitiesViewModel.Date date, MutableState mutableState, boolean z) {
            if (z) {
                activitiesFragment.getMActivitiesViewModel().setTempDateFilter(date);
                mutableState.setValue(date);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$45$lambda$44(ActivitiesFragment activitiesFragment) {
            activitiesFragment.getMActivitiesViewModel().resetFilters();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showFilters$showFilters$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50$lambda$49(ActivitiesFragment activitiesFragment) {
            BottomSheetFullscreenDialog bottomSheetFullscreenDialog = activitiesFragment.mFiltersDialog;
            if (bottomSheetFullscreenDialog != null) {
                bottomSheetFullscreenDialog.dismiss();
            }
            activitiesFragment.mFiltersDialog = null;
            activitiesFragment.getMActivitiesViewModel().applyFilters();
            if (!activitiesFragment.getMActivitiesViewModel().getAppliedDestinationFilters().isEmpty()) {
                Trackers.INSTANCE.trackEvent(new TrackableEvent.ActivityFilterApplied(TrackableEvent.ActivityFilterApplied.Type.Destination));
            }
            if (!activitiesFragment.getMActivitiesViewModel().getAppliedCategoryFilters().isEmpty()) {
                Trackers.INSTANCE.trackEvent(new TrackableEvent.ActivityFilterApplied(TrackableEvent.ActivityFilterApplied.Type.Category));
            }
            if (activitiesFragment.getMActivitiesViewModel().getMAppliedDateFilter() != ActivitiesViewModel.Date.All) {
                Trackers.INSTANCE.trackEvent(new TrackableEvent.ActivityFilterApplied(TrackableEvent.ActivityFilterApplied.Type.Date));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showFilters$showFilters$lambda$57$lambda$56(ActivitiesFragment activitiesFragment, Function0 function0, BottomSheetDialogFragment it) {
            Intrinsics.checkNotNullParameter(it, "it");
            activitiesFragment.mFiltersDialog = null;
            function0.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showFilters$lambda$58(ActivitiesFragment activitiesFragment, Function0 function0, View view, List list) {
            activitiesFragment.getMActivitiesViewModel().getFiltersLiveData().removeObservers(activitiesFragment.getViewLifecycleOwner());
            activitiesFragment.getMActivitiesViewModel().onShowFilters();
            Intrinsics.checkNotNull(list);
            showFilters$showFilters(view, activitiesFragment, list, function0);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ActivitiesActivity.kt */
        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010H\u0016J\u0018\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/activities/ActivitiesActivity$ActivitiesFragment$ActivitiesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "<init>", "(Lcom/moneyfarm/ds/delegators/AppRouter;)V", "mEntries", "", "Lcom/moneyfarm/sections/activities/models/Entry;", "setEntries", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "hasPrev", "", "position", "", "hasNext", "getItemCount", "getItemViewType", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "onViewAttachedToWindow", "onViewDetachedFromWindow", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class ActivitiesAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
            private final AppRouter appRouter;
            private List<? extends Entry> mEntries;

            public ActivitiesAdapter(AppRouter appRouter) {
                Intrinsics.checkNotNullParameter(appRouter, "appRouter");
                this.appRouter = appRouter;
                this.mEntries = CollectionsKt.emptyList();
            }

            public final void setEntries(List<? extends Entry> entries) {
                Intrinsics.checkNotNullParameter(entries, "entries");
                this.mEntries = entries;
                notifyDataSetChanged();
            }

            private final boolean hasPrev(int position) {
                return CollectionsKt.getOrNull(this.mEntries, position - 1) instanceof Entry.EntriesGroup;
            }

            private final boolean hasNext(int position) {
                return CollectionsKt.getOrNull(this.mEntries, position + 1) instanceof Entry.EntriesGroup;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: getItemCount */
            public int getGlobalSize() {
                return this.mEntries.size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemViewType(int position) {
                Entry entry = this.mEntries.get(position);
                if (entry instanceof Entry.Header) {
                    return 0;
                }
                if (entry instanceof Entry.EntriesGroup) {
                    return 1;
                }
                if (entry instanceof Entry.LoadMore) {
                    return 2;
                }
                if (entry instanceof Entry.InviteAFriendDiscount) {
                    return 3;
                }
                throw new NoWhenBranchMatchedException();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (viewType == 0) {
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    HeaderSection headerSection = new HeaderSection(context);
                    headerSection.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin24), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin8));
                    return new ViewHolderHeaderSection(headerSection);
                }
                if (viewType == 1) {
                    return ViewHolderActivity.INSTANCE.get(parent, this.appRouter);
                }
                if (viewType == 2) {
                    return new ViewHolderLoadMore(parent);
                }
                if (viewType == 3) {
                    return ComposeViewHolder.INSTANCE.create(parent);
                }
                throw new IllegalArgumentException("ViewHolder type \"" + viewType + "\" is not defined for this adapter. Check your code!");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (holder instanceof ViewHolderHeaderSection) {
                    Entry entry = this.mEntries.get(position);
                    Intrinsics.checkNotNull(entry, "null cannot be cast to non-null type com.moneyfarm.sections.activities.models.Entry.Header");
                    ((ViewHolderHeaderSection) holder).setItem(((Entry.Header) entry).getText(), null, false);
                } else {
                    if (holder instanceof ViewHolderActivity) {
                        Entry entry2 = this.mEntries.get(position);
                        Intrinsics.checkNotNull(entry2, "null cannot be cast to non-null type com.moneyfarm.sections.activities.models.Entry.EntriesGroup");
                        ViewHolderActivity.setItem$default((ViewHolderActivity) holder, (Entry.EntriesGroup) entry2, !hasPrev(position), !hasNext(position), false, 8, null);
                        return;
                    }
                    if (holder instanceof ComposeViewHolder) {
                        Entry entry3 = this.mEntries.get(position);
                        Intrinsics.checkNotNull(entry3, "null cannot be cast to non-null type com.moneyfarm.sections.activities.models.Entry.InviteAFriendDiscount");
                        ((ComposeViewHolder) holder).bind((Entry.InviteAFriendDiscount) entry3, ComposableLambdaKt.composableLambdaInstance(1995002995, true, new Function3() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$ActivitiesAdapter$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit onBindViewHolder$lambda$8$lambda$7;
                                onBindViewHolder$lambda$8$lambda$7 = ActivitiesActivity.ActivitiesFragment.ActivitiesAdapter.onBindViewHolder$lambda$8$lambda$7(ActivitiesActivity.ActivitiesFragment.ActivitiesAdapter.this, (Entry.InviteAFriendDiscount) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                return onBindViewHolder$lambda$8$lambda$7;
                            }
                        }));
                        return;
                    }
                    boolean z = holder instanceof ViewHolderLoadMore;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit onBindViewHolder$lambda$8$lambda$7(final ActivitiesAdapter activitiesAdapter, Entry.InviteAFriendDiscount state, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(state, "state");
                ComposerKt.sourceInformation(composer, "CN(state)569@27579L1650,569@27564L1665:ActivitiesActivity.kt#lnq2o8");
                if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1995002995, i, -1, "com.moneyfarm.sections.activities.ActivitiesActivity.ActivitiesFragment.ActivitiesAdapter.onBindViewHolder.<anonymous>.<anonymous> (ActivitiesActivity.kt:569)");
                    }
                    MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-785810193, true, new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$ActivitiesAdapter$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit onBindViewHolder$lambda$8$lambda$7$lambda$6;
                            onBindViewHolder$lambda$8$lambda$7$lambda$6 = ActivitiesActivity.ActivitiesFragment.ActivitiesAdapter.onBindViewHolder$lambda$8$lambda$7$lambda$6(ActivitiesActivity.ActivitiesFragment.ActivitiesAdapter.this, (Composer) obj, ((Integer) obj2).intValue());
                            return onBindViewHolder$lambda$8$lambda$7$lambda$6;
                        }
                    }, composer, 54), composer, 24576, 15);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit onBindViewHolder$lambda$8$lambda$7$lambda$6(final ActivitiesAdapter activitiesAdapter, Composer composer, int i) {
                ComposerKt.sourceInformation(composer, "C570@27629L1570,570@27613L1586:ActivitiesActivity.kt#lnq2o8");
                if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-785810193, i, -1, "com.moneyfarm.sections.activities.ActivitiesActivity.ActivitiesFragment.ActivitiesAdapter.onBindViewHolder.<anonymous>.<anonymous>.<anonymous> (ActivitiesActivity.kt:570)");
                    }
                    SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1521890255, true, new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$ActivitiesAdapter$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit onBindViewHolder$lambda$8$lambda$7$lambda$6$lambda$5;
                            onBindViewHolder$lambda$8$lambda$7$lambda$6$lambda$5 = ActivitiesActivity.ActivitiesFragment.ActivitiesAdapter.onBindViewHolder$lambda$8$lambda$7$lambda$6$lambda$5(ActivitiesActivity.ActivitiesFragment.ActivitiesAdapter.this, (Composer) obj, ((Integer) obj2).intValue());
                            return onBindViewHolder$lambda$8$lambda$7$lambda$6$lambda$5;
                        }
                    }, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit onBindViewHolder$lambda$8$lambda$7$lambda$6$lambda$5(final ActivitiesAdapter activitiesAdapter, Composer composer, int i) {
                ComposerKt.sourceInformation(composer, "C571@27690L7,572@27761L7,583@28663L143,578@28277L888:ActivitiesActivity.kt#lnq2o8");
                if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1521890255, i, -1, "com.moneyfarm.sections.activities.ActivitiesActivity.ActivitiesFragment.ActivitiesAdapter.onBindViewHolder.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ActivitiesActivity.kt:571)");
                    }
                    ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = composer.consume(localSmithers);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    SmithersContext smithersContext = (SmithersContext) consume;
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume2 = composer.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    final Context context = (Context) consume2;
                    String m11306constructorimpl = Illustration.Url.m11306constructorimpl(ImageModel.INSTANCE.m21346cdnImageFfBw0HY(context, smithersContext, MfSSmithersKey.INSTANCE.m12838getActivityCardInviteFriendImagePathJxLJQgU()));
                    String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12840getActivityCardInviteFriendTitleJxLJQgU(), new MfSParam[0]);
                    String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12837getActivityCardInviteFriendBodyJxLJQgU(), new MfSParam[0]);
                    String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12839getActivityCardInviteFriendLinkJxLJQgU(), new MfSParam[0]);
                    Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
                    ComposerKt.sourceInformationMarkerStart(composer, -2047279650, "CC(remember):ActivitiesActivity.kt#9igjgp");
                    boolean changedInstance = composer.changedInstance(activitiesAdapter) | composer.changedInstance(context);
                    Object rememberedValue = composer.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.activities.ActivitiesActivity$ActivitiesFragment$ActivitiesAdapter$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit onBindViewHolder$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                                onBindViewHolder$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3 = ActivitiesActivity.ActivitiesFragment.ActivitiesAdapter.onBindViewHolder$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(ActivitiesActivity.ActivitiesFragment.ActivitiesAdapter.this, context);
                                return onBindViewHolder$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ActionCardKt.ActionCard(m1225paddingqDBjuR0$default, new ActionCardInteraction.Link(mo10998smithersCeaDx_A3, (Function0) rememberedValue), new ActionCardImage.Right(Illustration.Url.m11305boximpl(m11306constructorimpl), false), new ActionCardTitle.Medium(mo10998smithersCeaDx_A, false, 2, null), mo10998smithersCeaDx_A2, null, null, null, ActionCardStyle.Secondary.INSTANCE, composer, 100663296, 224);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit onBindViewHolder$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(ActivitiesAdapter activitiesAdapter, Context context) {
                AppRouter.navigateTo$default(activitiesAdapter.appRouter, context, new AppRoute.RouteToInvite(), false, 4, null);
                return Unit.INSTANCE;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewAttachedToWindow(holder);
                if (holder instanceof ViewHolderLoadMore) {
                    ((ViewHolderLoadMore) holder).setLoading(true);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewDetachedFromWindow(holder);
                if (holder instanceof ViewHolderLoadMore) {
                    ((ViewHolderLoadMore) holder).setLoading(false);
                }
            }
        }

        private static final boolean showFilters$showFilters$lambda$55$lambda$54$lambda$17(State<Boolean> state) {
            return state.getValue().booleanValue();
        }
    }
}
