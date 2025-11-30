package com.moneyfarm.sections.transferin.sipp.fragments;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.databinding.EntrySippTransferAddBinding;
import com.moneyfarm.databinding.EntrySippTransferCardBinding;
import com.moneyfarm.databinding.ScreenSippTransfersListBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.SelectionDetailedViewContent;
import com.moneyfarm.ui.common.ComposeBottomSheetCollector;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: SippTransferInListFragment.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 82\u00020\u00012\u00020\u0002:\u000589:;<B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020(H\u0016J$\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u001a\u00101\u001a\u00020$2\u0006\u00102\u001a\u00020*2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u00103\u001a\u00020$H\u0002J\b\u00104\u001a\u00020$H\u0002J\b\u00105\u001a\u00020$H\u0002J\b\u00106\u001a\u00020$H\u0016J\b\u00107\u001a\u00020$H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInListFragment;", "Lcom/moneyfarm/sections/transferin/sipp/fragments/AbsSippTransferInStepFragment;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$OnRefreshListener;", "<init>", "()V", "mSippTransferInViewModel", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel;", "getMSippTransferInViewModel", "()Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel;", "mSippTransferInViewModel$delegate", "Lkotlin/Lazy;", "mBinding", "Lcom/moneyfarm/databinding/ScreenSippTransfersListBinding;", "getMBinding", "()Lcom/moneyfarm/databinding/ScreenSippTransfersListBinding;", "setMBinding", "(Lcom/moneyfarm/databinding/ScreenSippTransfersListBinding;)V", "mAdapter", "Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInListFragment$SippTransferAdapter;", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "mPlaceholderObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/ds/composables/EmptyStateData;", "showBottomSheetCollector", "Lcom/moneyfarm/ui/common/ComposeBottomSheetCollector;", "mTransfersObserver", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$AbsSippTransferUI;", "mRouterObserver", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "showEmptyState", "", "show", "", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "attachObserver", "collectFlows", "initUI", "onResume", "onRefresh", "Companion", "HeaderTextViewHolder", "TransferItemViewHolder", "AddTransferViewHolder", "SippTransferAdapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SippTransferInListFragment extends AbsSippTransferInStepFragment implements SwipeRefreshLayout.OnRefreshListener {
    private final SippTransferAdapter mAdapter;

    /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
    private final Lazy mAppRouter;
    public ScreenSippTransfersListBinding mBinding;
    private final Observer<EmptyStateData> mPlaceholderObserver;
    private final Observer<AppRoute.RouteTo> mRouterObserver;

    /* renamed from: mSippTransferInViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mSippTransferInViewModel;
    private final Observer<LiveDataResult<List<SippTransferInViewModel.AbsSippTransferUI>>> mTransfersObserver;
    private final ComposeBottomSheetCollector showBottomSheetCollector;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public SippTransferInListFragment() {
        final SippTransferInListFragment sippTransferInListFragment = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInListFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mSippTransferInViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<SippTransferInViewModel>() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInListFragment$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final SippTransferInViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(SippTransferInViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.mAdapter = new SippTransferAdapter();
        final SippTransferInListFragment sippTransferInListFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr = 0 == true ? 1 : 0;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInListFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = sippTransferInListFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), objArr, objArr2);
            }
        });
        this.mPlaceholderObserver = new Observer() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInListFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SippTransferInListFragment.mPlaceholderObserver$lambda$4(SippTransferInListFragment.this, (EmptyStateData) obj);
            }
        };
        this.showBottomSheetCollector = new ComposeBottomSheetCollector(sippTransferInListFragment);
        this.mTransfersObserver = new Observer() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInListFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SippTransferInListFragment.mTransfersObserver$lambda$5(SippTransferInListFragment.this, (LiveDataResult) obj);
            }
        };
        this.mRouterObserver = new Observer() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInListFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SippTransferInListFragment.mRouterObserver$lambda$6(SippTransferInListFragment.this, (AppRoute.RouteTo) obj);
            }
        };
    }

    /* compiled from: SippTransferInListFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInListFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInListFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SippTransferInListFragment newInstance() {
            return new SippTransferInListFragment();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SippTransferInViewModel getMSippTransferInViewModel() {
        return (SippTransferInViewModel) this.mSippTransferInViewModel.getValue();
    }

    public final ScreenSippTransfersListBinding getMBinding() {
        ScreenSippTransfersListBinding screenSippTransfersListBinding = this.mBinding;
        if (screenSippTransfersListBinding != null) {
            return screenSippTransfersListBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        return null;
    }

    public final void setMBinding(ScreenSippTransfersListBinding screenSippTransfersListBinding) {
        Intrinsics.checkNotNullParameter(screenSippTransfersListBinding, "<set-?>");
        this.mBinding = screenSippTransfersListBinding;
    }

    private final AppRouter getMAppRouter() {
        return (AppRouter) this.mAppRouter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mPlaceholderObserver$lambda$4(SippTransferInListFragment sippTransferInListFragment, final EmptyStateData emptyStateData) {
        if (emptyStateData != null) {
            sippTransferInListFragment.getMBinding().sippTransfersListPlaceholder.setContent(ComposableLambdaKt.composableLambdaInstance(-690897674, true, new Function2() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInListFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit mPlaceholderObserver$lambda$4$lambda$2$lambda$1;
                    mPlaceholderObserver$lambda$4$lambda$2$lambda$1 = SippTransferInListFragment.mPlaceholderObserver$lambda$4$lambda$2$lambda$1(EmptyStateData.this, (Composer) obj, ((Integer) obj2).intValue());
                    return mPlaceholderObserver$lambda$4$lambda$2$lambda$1;
                }
            }));
            sippTransferInListFragment.showEmptyState(true);
        } else {
            sippTransferInListFragment.showEmptyState(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mPlaceholderObserver$lambda$4$lambda$2$lambda$1(final EmptyStateData emptyStateData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C69@2791L250,69@2776L265:SippTransferInListFragment.kt#vgtkpe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-690897674, i, -1, "com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInListFragment.mPlaceholderObserver.<anonymous>.<anonymous>.<anonymous> (SippTransferInListFragment.kt:69)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(402732794, true, new Function2() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInListFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit mPlaceholderObserver$lambda$4$lambda$2$lambda$1$lambda$0;
                    mPlaceholderObserver$lambda$4$lambda$2$lambda$1$lambda$0 = SippTransferInListFragment.mPlaceholderObserver$lambda$4$lambda$2$lambda$1$lambda$0(EmptyStateData.this, (Composer) obj, ((Integer) obj2).intValue());
                    return mPlaceholderObserver$lambda$4$lambda$2$lambda$1$lambda$0;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mPlaceholderObserver$lambda$4$lambda$2$lambda$1$lambda$0(EmptyStateData emptyStateData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C70@2813L210:SippTransferInListFragment.kt#vgtkpe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(402732794, i, -1, "com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInListFragment.mPlaceholderObserver.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SippTransferInListFragment.kt:70)");
            }
            EmptyStateKt.m12026EmptyState8iNrtrE(emptyStateData, PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0, composer, EmptyStateData.$stable, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mTransfersObserver$lambda$5(SippTransferInListFragment sippTransferInListFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof LiveDataResult.Loading) {
            sippTransferInListFragment.getParent().setLoading(((LiveDataResult.Loading) it).getLoading());
            return;
        }
        if (it instanceof LiveDataResult.Success) {
            sippTransferInListFragment.getParent().setLoading(false);
            sippTransferInListFragment.mAdapter.submitList((List) ((LiveDataResult.Success) it).getData());
        } else {
            if (!(it instanceof LiveDataResult.ErrorException) && !(it instanceof LiveDataResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            sippTransferInListFragment.getParent().setLoading(false);
            MfAlertUtils.INSTANCE.showError(sippTransferInListFragment.requireContext(), MfErrorEntity.EmptyError.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mRouterObserver$lambda$6(SippTransferInListFragment sippTransferInListFragment, AppRoute.RouteTo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppRouter.navigateTo$default(sippTransferInListFragment.getMAppRouter(), sippTransferInListFragment.requireContext(), it, false, 4, null);
    }

    private final void showEmptyState(boolean show) {
        getMBinding().sippTransfersListPlaceholder.setVisibility(show ? 0 : 8);
        getMBinding().sippTransfersList.setVisibility(show ? 8 : 0);
        ButtonSimple btnContinue = getParent().getBtnContinue(getParent().getView());
        if (btnContinue != null) {
            btnContinue.setVisibility(show ? 8 : 0);
        }
        ButtonSimple btnContinue2 = getParent().getBtnContinue(getParent().getView());
        if (btnContinue2 != null) {
            btnContinue2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInListFragment$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SippTransferInListFragment.showEmptyState$lambda$7(SippTransferInListFragment.this, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEmptyState$lambda$7(SippTransferInListFragment sippTransferInListFragment, View view) {
        sippTransferInListFragment.getParent().goNext();
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.PortfolioSIPPTransferSummary;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenSippTransfersListBinding inflate = ScreenSippTransfersListBinding.inflate(getLayoutInflater(), container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setMBinding(inflate);
        ConstraintLayout root = getMBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initUI();
        attachObserver();
        collectFlows();
    }

    private final void attachObserver() {
        getMSippTransferInViewModel().getPlaceHolderLiveData().observe(getViewLifecycleOwner(), this.mPlaceholderObserver);
        getMSippTransferInViewModel().getSippTransfersLiveData().observe(getViewLifecycleOwner(), this.mTransfersObserver);
        getMSippTransferInViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), this.mRouterObserver);
    }

    private final void collectFlows() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new SippTransferInListFragment$collectFlows$1(this, null), 3, null);
    }

    private final void initUI() {
        getMBinding().sippTransfersList.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        getMBinding().sippTransfersList.setAdapter(this.mAdapter);
        getMBinding().refresh.setOnRefreshListener(this);
        SwipeRefreshLayout refresh = getMBinding().refresh;
        Intrinsics.checkNotNullExpressionValue(refresh, "refresh");
        isNotAttached.customize(refresh);
        ButtonSimple btnContinue = getParent().getBtnContinue(getParent().getView());
        if (btnContinue != null) {
            btnContinue.setEnabled(true);
            ButtonSimple.setText$default(btnContinue, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17535getTransferSippSessionSummaryCtaConfirmJxLJQgU(), new MfSParam[0]), false, 2, null);
        }
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        onRefresh();
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        getMBinding().refresh.setRefreshing(false);
        getMSippTransferInViewModel().getSippTransfersDraft();
    }

    /* compiled from: SippTransferInListFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInListFragment$HeaderTextViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "headerSimple", "Lcom/moneyfarm/ui/HeaderSimpleMarkdown;", "<init>", "(Lcom/moneyfarm/ui/HeaderSimpleMarkdown;)V", "bind", "", "item", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$SippTransferTextUI;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class HeaderTextViewHolder extends RecyclerView.ViewHolder {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderTextViewHolder(HeaderSimpleMarkdown headerSimple) {
            super(headerSimple);
            Intrinsics.checkNotNullParameter(headerSimple, "headerSimple");
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.HeaderSimpleMarkdown");
            ((HeaderSimpleMarkdown) view).setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin12));
        }

        public final void bind(SippTransferInViewModel.SippTransferTextUI item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.HeaderSimpleMarkdown");
            HeaderSimpleMarkdown headerSimpleMarkdown = (HeaderSimpleMarkdown) view;
            HeaderBaseMarkdown.setTitle$default(headerSimpleMarkdown, item.getTitle(), 0, 2, null);
            HeaderBaseMarkdown.setMarkdown$default(headerSimpleMarkdown, item.getMarkdown(), 0, null, 6, null);
        }
    }

    /* compiled from: SippTransferInListFragment.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\f\u0010\n\u001a\u00020\u0007*\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInListFragment$TransferItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntrySippTransferCardBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntrySippTransferCardBinding;)V", "bind", "", "item", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$SippTransferItemUI;", "initStyle", "Lcom/moneyfarm/ui/SelectionDetailedViewContent;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class TransferItemViewHolder extends RecyclerView.ViewHolder {
        private final EntrySippTransferCardBinding binding;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TransferItemViewHolder(EntrySippTransferCardBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
            SelectionDetailedViewContent sippTransferAddress = binding.sippTransferAddress;
            Intrinsics.checkNotNullExpressionValue(sippTransferAddress, "sippTransferAddress");
            initStyle(sippTransferAddress);
            SelectionDetailedViewContent sippTransferReference = binding.sippTransferReference;
            Intrinsics.checkNotNullExpressionValue(sippTransferReference, "sippTransferReference");
            initStyle(sippTransferReference);
            SelectionDetailedViewContent sippTransferTransferValue = binding.sippTransferTransferValue;
            Intrinsics.checkNotNullExpressionValue(sippTransferTransferValue, "sippTransferTransferValue");
            initStyle(sippTransferTransferValue);
            NotificationView.setStyle$default(binding.sippTransferWarning, NotificationType.Info.INSTANCE, false, false, 2, null);
            binding.sippTransferWarning.setRadius(0.0f);
        }

        /* compiled from: SippTransferInListFragment.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInListFragment$TransferItemViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInListFragment$TransferItemViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final TransferItemViewHolder get(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                EntrySippTransferCardBinding inflate = EntrySippTransferCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                return new TransferItemViewHolder(inflate);
            }
        }

        public final void bind(SippTransferInViewModel.SippTransferItemUI item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.binding.sippTransferProviderName.setText(item.getProviderName());
            SelectionDetailedViewContent.setHeader$default(this.binding.sippTransferAddress, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17536getTransferSippSessionSummaryItemAddressJxLJQgU(), new MfSParam[0]), false, 2, null);
            this.binding.sippTransferAddress.setText(item.getAddress());
            SelectionDetailedViewContent.setHeader$default(this.binding.sippTransferReference, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17538getTransferSippSessionSummaryItemReferenceJxLJQgU(), new MfSParam[0]), false, 2, null);
            this.binding.sippTransferReference.setText(item.getReference());
            SelectionDetailedViewContent.setHeader$default(this.binding.sippTransferTransferValue, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17539getTransferSippSessionSummaryItemTransferValueJxLJQgU(), new MfSParam[0]), false, 2, null);
            this.binding.sippTransferTransferValue.setText(item.getTransferredValue());
            ImageView imageView = this.binding.sippTransferDelete;
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("delete-02");
            Context context = this.binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageDrawable(IconInterface.drawable$default(icon, context, 20, 0, com.moneyfarm.designSystem.R.color.AccentBasePrimaryRegular, 4, null));
            this.binding.sippTransferDelete.setOnClickListener(item.getCta().getCallback());
            String warningText = item.getWarningText();
            if (warningText != null) {
                this.binding.sippTransferWarning.setVisibility(0);
                this.binding.sippTransferWarning.setText(warningText);
            } else {
                this.binding.sippTransferWarning.setVisibility(8);
            }
        }

        private final void initStyle(SelectionDetailedViewContent selectionDetailedViewContent) {
            selectionDetailedViewContent.setForceTextDividerHidden(true);
            TextView headerView = selectionDetailedViewContent.getHeaderView();
            DSExtensionsKt.setTextStyle(headerView, Integer.valueOf(com.moneyfarm.designSystem.R.style.Body1));
            DSExtensionsKt.setTextColorRes(headerView, com.moneyfarm.designSystem.R.color.TextLabelLight);
            TextView textView = selectionDetailedViewContent.getTextView();
            DSExtensionsKt.setTextStyle(textView, Integer.valueOf(com.moneyfarm.designSystem.R.style.Label1));
            DSExtensionsKt.setTextColorRes(textView, com.moneyfarm.designSystem.R.color.TextLabelRegular);
        }
    }

    /* compiled from: SippTransferInListFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInListFragment$AddTransferViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntrySippTransferAddBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntrySippTransferAddBinding;)V", "bind", "", "item", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$SippTransferAddNewUI;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class AddTransferViewHolder extends RecyclerView.ViewHolder {
        private final EntrySippTransferAddBinding binding;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddTransferViewHolder(EntrySippTransferAddBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        /* compiled from: SippTransferInListFragment.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInListFragment$AddTransferViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInListFragment$AddTransferViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final AddTransferViewHolder get(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                EntrySippTransferAddBinding inflate = EntrySippTransferAddBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                return new AddTransferViewHolder(inflate);
            }
        }

        public final void bind(SippTransferInViewModel.SippTransferAddNewUI item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.binding.sippTransferAdd.setOnClickListener(item.getCallback());
            this.binding.sippTransferAddText.setText(item.getLabel());
            ImageView sippTransferAddIcon = this.binding.sippTransferAddIcon;
            Intrinsics.checkNotNullExpressionValue(sippTransferAddIcon, "sippTransferAddIcon");
            isNotAttached.setUniconsIconWithRoundBGAndHideIfEmpty(sippTransferAddIcon, HugeIcons.INSTANCE.getIcon("plus-sign"), 16, 40, com.moneyfarm.designSystem.R.color.InterfaceFeedbackTipStrong, com.moneyfarm.designSystem.R.color.InterfaceFeedbackTipLightest);
        }
    }

    /* compiled from: SippTransferInListFragment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00102\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInListFragment$SippTransferAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$AbsSippTransferUI;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class SippTransferAdapter extends ListAdapter<SippTransferInViewModel.AbsSippTransferUI, RecyclerView.ViewHolder> {
        private static final int ADD_TRANSFER_VIEW_TYPE = 2;
        private static final int HEADER_VIEW_TYPE = 0;
        private static final int SIPP_TRANSFER_VIEW_TYPE = 1;
        public static final int $stable = 8;

        public SippTransferAdapter() {
            super(new DiffUtil.ItemCallback<SippTransferInViewModel.AbsSippTransferUI>() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInListFragment.SippTransferAdapter.1
                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                public boolean areItemsTheSame(SippTransferInViewModel.AbsSippTransferUI oldItem, SippTransferInViewModel.AbsSippTransferUI newItem) {
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    return Intrinsics.areEqual(oldItem.getId(), newItem.getId());
                }

                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                public boolean areContentsTheSame(SippTransferInViewModel.AbsSippTransferUI oldItem, SippTransferInViewModel.AbsSippTransferUI newItem) {
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    return oldItem.equals(newItem);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            SippTransferInViewModel.AbsSippTransferUI item = getItem(position);
            if (item instanceof SippTransferInViewModel.SippTransferTextUI) {
                return 0;
            }
            if (item instanceof SippTransferInViewModel.SippTransferItemUI) {
                return 1;
            }
            if (item instanceof SippTransferInViewModel.SippTransferAddNewUI) {
                return 2;
            }
            throw new IllegalStateException("Item not supported");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (viewType == 0) {
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new HeaderTextViewHolder(new HeaderSimpleMarkdown(context, null, 0, 6, null));
            }
            if (viewType == 1) {
                return TransferItemViewHolder.INSTANCE.get(parent);
            }
            if (viewType == 2) {
                return AddTransferViewHolder.INSTANCE.get(parent);
            }
            throw new IllegalStateException("ViewType " + viewType + " not supported");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (holder instanceof HeaderTextViewHolder) {
                SippTransferInViewModel.AbsSippTransferUI item = getItem(position);
                Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel.SippTransferTextUI");
                ((HeaderTextViewHolder) holder).bind((SippTransferInViewModel.SippTransferTextUI) item);
            } else if (holder instanceof TransferItemViewHolder) {
                SippTransferInViewModel.AbsSippTransferUI item2 = getItem(position);
                Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel.SippTransferItemUI");
                ((TransferItemViewHolder) holder).bind((SippTransferInViewModel.SippTransferItemUI) item2);
            } else if (holder instanceof AddTransferViewHolder) {
                SippTransferInViewModel.AbsSippTransferUI item3 = getItem(position);
                Intrinsics.checkNotNull(item3, "null cannot be cast to non-null type com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel.SippTransferAddNewUI");
                ((AddTransferViewHolder) holder).bind((SippTransferInViewModel.SippTransferAddNewUI) item3);
            }
        }
    }
}
