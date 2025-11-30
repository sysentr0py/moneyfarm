package com.moneyfarm.sections.account.advicecentre;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.databinding.EntryAdviceCentreContactUsBinding;
import com.moneyfarm.databinding.EntryAdviceCentreInvestorProfileBinding;
import com.moneyfarm.databinding.ScreenAdviceCentreNewBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.advicecentre.AdviceCentreActivity;
import com.moneyfarm.sections.account.advicecentre.models.AbsRow;
import com.moneyfarm.sections.account.advicecentre.models.ContactUsRow;
import com.moneyfarm.sections.account.advicecentre.models.HeadingRow;
import com.moneyfarm.sections.account.advicecentre.viewholders.ContactUsViewHolder;
import com.moneyfarm.sections.account.advicecentre.viewholders.InvestorProfileViewHolder;
import com.moneyfarm.ui.models.UiModelCta;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: AdviceCentreActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/account/advicecentre/AdviceCentreActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "AdviceCentreNewFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AdviceCentreActivity extends MfAbsPinActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: AdviceCentreActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/account/advicecentre/AdviceCentreActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) AdviceCentreActivity.class));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, AdviceCentreNewFragment.INSTANCE.newInstance()).commitAllowingStateLoss();
    }

    /* compiled from: AdviceCentreActivity.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002#$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u0017H\u0016J$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R \u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/account/advicecentre/AdviceCentreActivity$AdviceCentreNewFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "mAdviceCentreViewModel", "Lcom/moneyfarm/sections/account/advicecentre/AdviceCentreViewModel;", "getMAdviceCentreViewModel", "()Lcom/moneyfarm/sections/account/advicecentre/AdviceCentreViewModel;", "mAdviceCentreViewModel$delegate", "Lkotlin/Lazy;", "adapter", "Lcom/moneyfarm/sections/account/advicecentre/AdviceCentreActivity$AdviceCentreNewFragment$AdviceCentreAdapter;", "getAdapter", "()Lcom/moneyfarm/sections/account/advicecentre/AdviceCentreActivity$AdviceCentreNewFragment$AdviceCentreAdapter;", "adapter$delegate", "binding", "Lcom/moneyfarm/databinding/ScreenAdviceCentreNewBinding;", "mAdviceCentreObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/account/advicecentre/models/AbsRow;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Companion", "AdviceCentreAdapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class AdviceCentreNewFragment extends MfAbsFragment {

        /* renamed from: adapter$delegate, reason: from kotlin metadata */
        private final Lazy adapter;
        private ScreenAdviceCentreNewBinding binding;
        private final Observer<LiveDataResult<List<AbsRow>>> mAdviceCentreObserver;

        /* renamed from: mAdviceCentreViewModel$delegate, reason: from kotlin metadata */
        private final Lazy mAdviceCentreViewModel;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public AdviceCentreNewFragment() {
            final AdviceCentreNewFragment adviceCentreNewFragment = this;
            final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.account.advicecentre.AdviceCentreActivity$AdviceCentreNewFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mAdviceCentreViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<AdviceCentreViewModel>() { // from class: com.moneyfarm.sections.account.advicecentre.AdviceCentreActivity$AdviceCentreNewFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.account.advicecentre.AdviceCentreViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final AdviceCentreViewModel invoke() {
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
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(AdviceCentreViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
            this.adapter = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.account.advicecentre.AdviceCentreActivity$AdviceCentreNewFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    AdviceCentreActivity.AdviceCentreNewFragment.AdviceCentreAdapter adapter_delegate$lambda$0;
                    adapter_delegate$lambda$0 = AdviceCentreActivity.AdviceCentreNewFragment.adapter_delegate$lambda$0(AdviceCentreActivity.AdviceCentreNewFragment.this);
                    return adapter_delegate$lambda$0;
                }
            });
            this.mAdviceCentreObserver = new Observer() { // from class: com.moneyfarm.sections.account.advicecentre.AdviceCentreActivity$AdviceCentreNewFragment$$ExternalSyntheticLambda2
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    AdviceCentreActivity.AdviceCentreNewFragment.mAdviceCentreObserver$lambda$1(AdviceCentreActivity.AdviceCentreNewFragment.this, (LiveDataResult) obj);
                }
            };
        }

        /* compiled from: AdviceCentreActivity.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/account/advicecentre/AdviceCentreActivity$AdviceCentreNewFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/account/advicecentre/AdviceCentreActivity$AdviceCentreNewFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final AdviceCentreNewFragment newInstance() {
                return new AdviceCentreNewFragment();
            }
        }

        private final AdviceCentreViewModel getMAdviceCentreViewModel() {
            return (AdviceCentreViewModel) this.mAdviceCentreViewModel.getValue();
        }

        private final AdviceCentreAdapter getAdapter() {
            return (AdviceCentreAdapter) this.adapter.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AdviceCentreAdapter adapter_delegate$lambda$0(AdviceCentreNewFragment adviceCentreNewFragment) {
            return new AdviceCentreAdapter(new AdviceCentreActivity$AdviceCentreNewFragment$adapter$2$1(adviceCentreNewFragment.getMAdviceCentreViewModel()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mAdviceCentreObserver$lambda$1(AdviceCentreNewFragment adviceCentreNewFragment, LiveDataResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof LiveDataResult.Loading) {
                adviceCentreNewFragment.setLoading(((LiveDataResult.Loading) it).getLoading());
                return;
            }
            if (it instanceof LiveDataResult.Success) {
                adviceCentreNewFragment.setLoading(false);
                adviceCentreNewFragment.getAdapter().submitList((List) ((LiveDataResult.Success) it).getData());
            } else {
                if (!(it instanceof LiveDataResult.ErrorException) && !(it instanceof LiveDataResult.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                adviceCentreNewFragment.setLoading(false);
                MfAlertUtils.INSTANCE.showError(adviceCentreNewFragment.getActivity(), MfErrorEntity.EmptyError.INSTANCE);
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.AccountAdviceCentre;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenAdviceCentreNewBinding inflate = ScreenAdviceCentreNewBinding.inflate(getLayoutInflater(), container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            ScreenAdviceCentreNewBinding screenAdviceCentreNewBinding = null;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12986getAdviceCentreTitleJxLJQgU(), new MfSParam[0]), false, 2, null);
            ScreenAdviceCentreNewBinding screenAdviceCentreNewBinding2 = this.binding;
            if (screenAdviceCentreNewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenAdviceCentreNewBinding2 = null;
            }
            screenAdviceCentreNewBinding2.adviceCentreRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 1, false));
            ScreenAdviceCentreNewBinding screenAdviceCentreNewBinding3 = this.binding;
            if (screenAdviceCentreNewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenAdviceCentreNewBinding = screenAdviceCentreNewBinding3;
            }
            screenAdviceCentreNewBinding.adviceCentreRecyclerView.setAdapter(getAdapter());
            return onInflateView;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            getMAdviceCentreViewModel().getAdviceCentreRowsLiveData().observe(getViewLifecycleOwner(), this.mAdviceCentreObserver);
            getMAdviceCentreViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new AdviceCentreActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.account.advicecentre.AdviceCentreActivity$AdviceCentreNewFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onViewCreated$lambda$3;
                    onViewCreated$lambda$3 = AdviceCentreActivity.AdviceCentreNewFragment.onViewCreated$lambda$3(AdviceCentreActivity.AdviceCentreNewFragment.this, (AppRoute.RouteTo) obj);
                    return onViewCreated$lambda$3;
                }
            }));
            getMAdviceCentreViewModel().loadRows();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$3(AdviceCentreNewFragment adviceCentreNewFragment, AppRoute.RouteTo routeTo) {
            AppRouter appRouter = adviceCentreNewFragment.getAppRouter();
            ScreenAdviceCentreNewBinding screenAdviceCentreNewBinding = adviceCentreNewFragment.binding;
            if (screenAdviceCentreNewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenAdviceCentreNewBinding = null;
            }
            Context context = screenAdviceCentreNewBinding.getRoot().getContext();
            Intrinsics.checkNotNull(routeTo);
            AppRouter.navigateTo$default(appRouter, context, routeTo, false, 4, null);
            return Unit.INSTANCE;
        }

        /* compiled from: AdviceCentreActivity.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rH\u0016J\u0018\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/account/advicecentre/AdviceCentreActivity$AdviceCentreNewFragment$AdviceCentreAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/moneyfarm/sections/account/advicecentre/models/AbsRow;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onAction", "Lkotlin/Function1;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getOnAction", "()Lkotlin/jvm/functions/Function1;", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class AdviceCentreAdapter extends ListAdapter<AbsRow, RecyclerView.ViewHolder> {
            public static final int $stable = 8;
            private final Function1<UiModelCta.Action, Unit> onAction;

            /* compiled from: AdviceCentreActivity.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[AbsRow.Type.values().length];
                    try {
                        iArr[AbsRow.Type.InvestorProfile.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[AbsRow.Type.ContactUs.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            public final Function1<UiModelCta.Action, Unit> getOnAction() {
                return this.onAction;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AdviceCentreAdapter(Function1<? super UiModelCta.Action, Unit> onAction) {
                super(new DiffUtil.ItemCallback<AbsRow>() { // from class: com.moneyfarm.sections.account.advicecentre.AdviceCentreActivity.AdviceCentreNewFragment.AdviceCentreAdapter.1
                    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                    public boolean areItemsTheSame(AbsRow oldItem, AbsRow newItem) {
                        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                        Intrinsics.checkNotNullParameter(newItem, "newItem");
                        return Intrinsics.areEqual(oldItem, newItem);
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                    public boolean areContentsTheSame(AbsRow oldItem, AbsRow newItem) {
                        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                        Intrinsics.checkNotNullParameter(newItem, "newItem");
                        return Intrinsics.areEqual(oldItem, newItem);
                    }
                });
                Intrinsics.checkNotNullParameter(onAction, "onAction");
                this.onAction = onAction;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemViewType(int position) {
                return getItem(position).getViewHolderType().ordinal();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i = WhenMappings.$EnumSwitchMapping$0[((AbsRow.Type) AbsRow.Type.getEntries().get(viewType)).ordinal()];
                if (i == 1) {
                    EntryAdviceCentreInvestorProfileBinding inflate = EntryAdviceCentreInvestorProfileBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
                    Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                    return new InvestorProfileViewHolder(inflate);
                }
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                EntryAdviceCentreContactUsBinding inflate2 = EntryAdviceCentreContactUsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
                return new ContactUsViewHolder(inflate2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (holder instanceof InvestorProfileViewHolder) {
                    AbsRow item = getItem(position);
                    Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.moneyfarm.sections.account.advicecentre.models.HeadingRow");
                    ((InvestorProfileViewHolder) holder).bind((HeadingRow) item, this.onAction);
                } else if (holder instanceof ContactUsViewHolder) {
                    AbsRow item2 = getItem(position);
                    Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type com.moneyfarm.sections.account.advicecentre.models.ContactUsRow");
                    ((ContactUsViewHolder) holder).bind((ContactUsRow) item2);
                }
            }
        }
    }
}
