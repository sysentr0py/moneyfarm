package com.moneyfarm.sections.transferin;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.UiComponentScreenFormPageRecyclerActivityBinding;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.transferin.TransferPortfolioActivity;
import com.moneyfarm.ui.ScreenFormPageRecycler;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: TransferPortfolioActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/transferin/TransferPortfolioActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "TransferPortfolioFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TransferPortfolioActivity extends MfAbsPinActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TransferPortfolioActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/transferin/TransferPortfolioActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "app_playStoreRelease", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new TransferPortfolioActivity$Companion$launch$1(context, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, TransferPortfolioFragment.INSTANCE.newInstance()).commitAllowingStateLoss();
    }

    /* compiled from: TransferPortfolioActivity.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0015\u001a\u00020\u0016H\u0016J$\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/transferin/TransferPortfolioActivity$TransferPortfolioFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/UiComponentScreenFormPageRecyclerActivityBinding;", "getBinding", "()Lcom/moneyfarm/databinding/UiComponentScreenFormPageRecyclerActivityBinding;", "setBinding", "(Lcom/moneyfarm/databinding/UiComponentScreenFormPageRecyclerActivityBinding;)V", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "Lkotlin/Lazy;", "transferPortfolioViewModel", "Lcom/moneyfarm/sections/transferin/TransferPortfolioViewModel;", "getTransferPortfolioViewModel", "()Lcom/moneyfarm/sections/transferin/TransferPortfolioViewModel;", "transferPortfolioViewModel$delegate", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class TransferPortfolioFragment extends MfAbsFragment {
        public UiComponentScreenFormPageRecyclerActivityBinding binding;

        /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
        private final Lazy mAppRouter;

        /* renamed from: transferPortfolioViewModel$delegate, reason: from kotlin metadata */
        private final Lazy transferPortfolioViewModel;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public TransferPortfolioFragment() {
            final TransferPortfolioFragment transferPortfolioFragment = this;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            final Qualifier qualifier = null;
            final Object[] objArr = 0 == true ? 1 : 0;
            this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.transferin.TransferPortfolioActivity$TransferPortfolioFragment$special$$inlined$inject$default$1
                /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
                @Override // kotlin.jvm.functions.Function0
                public final AppRouter invoke() {
                    ComponentCallbacks componentCallbacks = transferPortfolioFragment;
                    return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier, objArr);
                }
            });
            final TransferPortfolioFragment transferPortfolioFragment2 = this;
            final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.transferin.TransferPortfolioActivity$TransferPortfolioFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.NONE;
            final Function0 function02 = null;
            final Function0 function03 = null;
            final Object[] objArr2 = 0 == true ? 1 : 0;
            this.transferPortfolioViewModel = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<TransferPortfolioViewModel>() { // from class: com.moneyfarm.sections.transferin.TransferPortfolioActivity$TransferPortfolioFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.transferin.TransferPortfolioViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final TransferPortfolioViewModel invoke() {
                    CreationExtras defaultViewModelCreationExtras;
                    Fragment fragment = Fragment.this;
                    Qualifier qualifier2 = objArr2;
                    Function0 function04 = function0;
                    Function0 function05 = function02;
                    Function0 function06 = function03;
                    ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                    if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(TransferPortfolioViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
        }

        /* compiled from: TransferPortfolioActivity.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/transferin/TransferPortfolioActivity$TransferPortfolioFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/transferin/TransferPortfolioActivity$TransferPortfolioFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final TransferPortfolioFragment newInstance() {
                Bundle bundle = new Bundle();
                TransferPortfolioFragment transferPortfolioFragment = new TransferPortfolioFragment();
                transferPortfolioFragment.setArguments(bundle);
                return transferPortfolioFragment;
            }
        }

        public final UiComponentScreenFormPageRecyclerActivityBinding getBinding() {
            UiComponentScreenFormPageRecyclerActivityBinding uiComponentScreenFormPageRecyclerActivityBinding = this.binding;
            if (uiComponentScreenFormPageRecyclerActivityBinding != null) {
                return uiComponentScreenFormPageRecyclerActivityBinding;
            }
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            return null;
        }

        public final void setBinding(UiComponentScreenFormPageRecyclerActivityBinding uiComponentScreenFormPageRecyclerActivityBinding) {
            Intrinsics.checkNotNullParameter(uiComponentScreenFormPageRecyclerActivityBinding, "<set-?>");
            this.binding = uiComponentScreenFormPageRecyclerActivityBinding;
        }

        private final AppRouter getMAppRouter() {
            return (AppRouter) this.mAppRouter.getValue();
        }

        private final TransferPortfolioViewModel getTransferPortfolioViewModel() {
            return (TransferPortfolioViewModel) this.transferPortfolioViewModel.getValue();
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.PortfolioTransfer;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            UiComponentScreenFormPageRecyclerActivityBinding inflate = UiComponentScreenFormPageRecyclerActivityBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            setBinding(inflate);
            LinearLayout root = getBinding().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16027getPortfolioTransferTitleJxLJQgU(), new MfSParam[0]), false, 2, null);
            return onInflateView;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            final ScreenFormPageRecycler screenFormPageRecycler = getBinding().recyclerPage;
            screenFormPageRecycler.setHeaderSubtitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16018getPortfolioTransferHeaderTitleJxLJQgU(), new MfSParam[0]));
            getTransferPortfolioViewModel().getLiveData().observe(getViewLifecycleOwner(), new TransferPortfolioActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.transferin.TransferPortfolioActivity$TransferPortfolioFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onViewCreated$lambda$1$lambda$0;
                    onViewCreated$lambda$1$lambda$0 = TransferPortfolioActivity.TransferPortfolioFragment.onViewCreated$lambda$1$lambda$0(ScreenFormPageRecycler.this, (List) obj);
                    return onViewCreated$lambda$1$lambda$0;
                }
            }));
            getTransferPortfolioViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new TransferPortfolioActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.transferin.TransferPortfolioActivity$TransferPortfolioFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onViewCreated$lambda$3;
                    onViewCreated$lambda$3 = TransferPortfolioActivity.TransferPortfolioFragment.onViewCreated$lambda$3(TransferPortfolioActivity.TransferPortfolioFragment.this, (AppRoute.RouteTo) obj);
                    return onViewCreated$lambda$3;
                }
            }));
            getTransferPortfolioViewModel().getCells();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$1$lambda$0(ScreenFormPageRecycler screenFormPageRecycler, List list) {
            screenFormPageRecycler.setItems(list);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$3(final TransferPortfolioFragment transferPortfolioFragment, AppRoute.RouteTo routeTo) {
            AppRouter mAppRouter = transferPortfolioFragment.getMAppRouter();
            FragmentActivity activity = transferPortfolioFragment.getActivity();
            Intrinsics.checkNotNull(routeTo);
            AppRouter.navigateTo$default(mAppRouter, activity, routeTo, false, 4, null);
            transferPortfolioFragment.getBinding().getRoot().postDelayed(new Runnable() { // from class: com.moneyfarm.sections.transferin.TransferPortfolioActivity$TransferPortfolioFragment$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    TransferPortfolioActivity.TransferPortfolioFragment.onViewCreated$lambda$3$lambda$2(TransferPortfolioActivity.TransferPortfolioFragment.this);
                }
            }, 500L);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onViewCreated$lambda$3$lambda$2(TransferPortfolioFragment transferPortfolioFragment) {
            FragmentActivity activity = transferPortfolioFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }
}
