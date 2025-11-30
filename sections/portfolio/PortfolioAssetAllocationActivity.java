package com.moneyfarm.sections.portfolio;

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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenPortfolioActivitiesBinding;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.PortfolioAssetAllocationActivity;
import com.moneyfarm.sections.portfolio.common.ViewHolderAsset;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioAssetAllocationViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: PortfolioAssetAllocationActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioAssetAllocationActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "PortfolioAssetAllocationFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioAssetAllocationActivity extends MfAbsPinActivity {
    public static final String ARG_PORTFOLIO_ID = "ARG_PORTFOLIO_ID";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PortfolioAssetAllocationActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioAssetAllocationActivity$Companion;", "", "<init>", "()V", PortfolioAssetAllocationActivity.ARG_PORTFOLIO_ID, "", "launch", "", "context", "Landroid/content/Context;", "portfolioId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, String portfolioId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) PortfolioAssetAllocationActivity.class);
            intent.putExtra(PortfolioAssetAllocationActivity.ARG_PORTFOLIO_ID, portfolioId);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, PortfolioAssetAllocationFragment.INSTANCE.newInstance(getIntent().getStringExtra(ARG_PORTFOLIO_ID))).commitAllowingStateLoss();
    }

    /* compiled from: PortfolioAssetAllocationActivity.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002#$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\"H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioAssetAllocationActivity$PortfolioAssetAllocationFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "mPortfolioViewModel", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel;", "getMPortfolioViewModel", "()Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel;", "mPortfolioViewModel$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenPortfolioActivitiesBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenPortfolioActivitiesBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenPortfolioActivitiesBinding;)V", "mAdapter", "Lcom/moneyfarm/sections/portfolio/PortfolioAssetAllocationActivity$PortfolioAssetAllocationFragment$CompositionAdapter;", "assetAllocationObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initUI", "", "getTitle", "", "Companion", "CompositionAdapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class PortfolioAssetAllocationFragment extends MfAbsFragment {
        private final Observer<AbsPortfolioViewHolderModel> assetAllocationObserver;
        public ScreenPortfolioActivitiesBinding binding;
        private final CompositionAdapter mAdapter;

        /* renamed from: mPortfolioViewModel$delegate, reason: from kotlin metadata */
        private final Lazy mPortfolioViewModel;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: PortfolioAssetAllocationActivity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ViewHolderState.values().length];
                try {
                    iArr[ViewHolderState.LOADING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ViewHolderState.NOT_READY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ViewHolderState.ERROR.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ViewHolderState.READY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public PortfolioAssetAllocationFragment() {
            final PortfolioAssetAllocationFragment portfolioAssetAllocationFragment = this;
            final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioAssetAllocationActivity$PortfolioAssetAllocationFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ParametersHolder mPortfolioViewModel_delegate$lambda$0;
                    mPortfolioViewModel_delegate$lambda$0 = PortfolioAssetAllocationActivity.PortfolioAssetAllocationFragment.mPortfolioViewModel_delegate$lambda$0(PortfolioAssetAllocationActivity.PortfolioAssetAllocationFragment.this);
                    return mPortfolioViewModel_delegate$lambda$0;
                }
            };
            final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.portfolio.PortfolioAssetAllocationActivity$PortfolioAssetAllocationFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function03 = null;
            this.mPortfolioViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PortfolioDetailViewModel>() { // from class: com.moneyfarm.sections.portfolio.PortfolioAssetAllocationActivity$PortfolioAssetAllocationFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.portfolio.PortfolioDetailViewModel, androidx.lifecycle.ViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final PortfolioDetailViewModel invoke() {
                    CreationExtras defaultViewModelCreationExtras;
                    Fragment fragment = Fragment.this;
                    Qualifier qualifier2 = qualifier;
                    Function0 function04 = function02;
                    Function0 function05 = function03;
                    Function0 function06 = function0;
                    ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                    if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(PortfolioDetailViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
            this.mAdapter = new CompositionAdapter();
            this.assetAllocationObserver = new Observer() { // from class: com.moneyfarm.sections.portfolio.PortfolioAssetAllocationActivity$PortfolioAssetAllocationFragment$$ExternalSyntheticLambda1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    PortfolioAssetAllocationActivity.PortfolioAssetAllocationFragment.assetAllocationObserver$lambda$1(PortfolioAssetAllocationActivity.PortfolioAssetAllocationFragment.this, (AbsPortfolioViewHolderModel) obj);
                }
            };
        }

        /* compiled from: PortfolioAssetAllocationActivity.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioAssetAllocationActivity$PortfolioAssetAllocationFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/portfolio/PortfolioAssetAllocationActivity$PortfolioAssetAllocationFragment;", "portfolioId", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final PortfolioAssetAllocationFragment newInstance(String portfolioId) {
                PortfolioAssetAllocationFragment portfolioAssetAllocationFragment = new PortfolioAssetAllocationFragment();
                Bundle bundle = new Bundle();
                bundle.putString(PortfolioAssetAllocationActivity.ARG_PORTFOLIO_ID, portfolioId);
                portfolioAssetAllocationFragment.setArguments(bundle);
                return portfolioAssetAllocationFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.PortfolioComposition;
        }

        private final PortfolioDetailViewModel getMPortfolioViewModel() {
            return (PortfolioDetailViewModel) this.mPortfolioViewModel.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ParametersHolder mPortfolioViewModel_delegate$lambda$0(PortfolioAssetAllocationFragment portfolioAssetAllocationFragment) {
            Bundle arguments = portfolioAssetAllocationFragment.getArguments();
            return ParametersHolderKt.parametersOf(arguments != null ? arguments.getString(PortfolioAssetAllocationActivity.ARG_PORTFOLIO_ID) : null, null, null);
        }

        public final ScreenPortfolioActivitiesBinding getBinding() {
            ScreenPortfolioActivitiesBinding screenPortfolioActivitiesBinding = this.binding;
            if (screenPortfolioActivitiesBinding != null) {
                return screenPortfolioActivitiesBinding;
            }
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            return null;
        }

        public final void setBinding(ScreenPortfolioActivitiesBinding screenPortfolioActivitiesBinding) {
            Intrinsics.checkNotNullParameter(screenPortfolioActivitiesBinding, "<set-?>");
            this.binding = screenPortfolioActivitiesBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void assetAllocationObserver$lambda$1(PortfolioAssetAllocationFragment portfolioAssetAllocationFragment, AbsPortfolioViewHolderModel it) {
            Intrinsics.checkNotNullParameter(it, "it");
            PortfolioAssetAllocationViewHolderModel portfolioAssetAllocationViewHolderModel = (PortfolioAssetAllocationViewHolderModel) it;
            int i = WhenMappings.$EnumSwitchMapping$0[it.getState().ordinal()];
            if (i == 1 || i == 2) {
                portfolioAssetAllocationFragment.setLoading(true);
                return;
            }
            if (i == 3) {
                portfolioAssetAllocationFragment.finishActivity();
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                portfolioAssetAllocationFragment.setLoading(false);
                portfolioAssetAllocationFragment.mAdapter.setItem(portfolioAssetAllocationViewHolderModel.getPortfolioComposition(), portfolioAssetAllocationViewHolderModel.getIsPrivateModeEnabled(), portfolioAssetAllocationFragment.getMPortfolioViewModel().getPortfolioId());
            }
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            String str;
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenPortfolioActivitiesBinding inflate = ScreenPortfolioActivitiesBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            setBinding(inflate);
            LinearLayout root = getBinding().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14961getPortfolioAssetAllocationTitleJxLJQgU(), new MfSParam[0]), false, 2, null);
            initUI();
            getMPortfolioViewModel().getPortfolioAssetAllocationLiveData().observe(getViewLifecycleOwner(), this.assetAllocationObserver);
            PortfolioDetailViewModel mPortfolioViewModel = getMPortfolioViewModel();
            Bundle arguments = getArguments();
            if (arguments == null || (str = arguments.getString(PortfolioAssetAllocationActivity.ARG_PORTFOLIO_ID)) == null) {
                str = "";
            }
            PortfolioDetailDelegate.reloadAssetAllocation$default(mPortfolioViewModel, str, null, null, null, 12, null);
            return onInflateView;
        }

        private final void initUI() {
            RecyclerView recyclerView = getBinding().recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            recyclerView.setPadding(getBinding().recyclerView.getPaddingLeft(), recyclerView.getResources().getDimensionPixelSize(R.dimen.CommonMargin16), getBinding().recyclerView.getPaddingRight(), recyclerView.getResources().getDimensionPixelSize(R.dimen.CommonMargin16));
            recyclerView.setAdapter(this.mAdapter);
        }

        @Override // com.moneyfarm.MfAbsFragment
        public CharSequence getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14940getPortfolioActivityTitleJxLJQgU(), new MfSParam[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: PortfolioAssetAllocationActivity.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\f\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0015H\u0016J\b\u0010\u001a\u001a\u00020\u0015H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioAssetAllocationActivity$PortfolioAssetAllocationFragment$CompositionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "mItems", "", "", "mBlurText", "", "mPortfolioId", "", "setItem", "portfolioComposition", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;", "blurText", "portfolioId", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "getItemCount", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class CompositionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
            private boolean mBlurText;
            private final List<Object> mItems = new ArrayList();
            private String mPortfolioId = "";

            public final CompositionAdapter setItem(PortfolioCompositionEntity portfolioComposition, boolean blurText, String portfolioId) {
                List list;
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                if (portfolioComposition == null) {
                    return this;
                }
                this.mBlurText = blurText;
                this.mPortfolioId = portfolioId;
                this.mItems.clear();
                String str = null;
                for (PortfolioCompositionEntity.Asset asset : portfolioComposition.getAssets()) {
                    if (str == null || !Intrinsics.areEqual(str, asset.getId())) {
                        str = asset.getId();
                        this.mItems.add(TuplesKt.to(asset, new ArrayList()));
                    }
                    List<PortfolioCompositionEntity.Asset.Instrument> instruments = asset.getInstruments();
                    Object last = CollectionsKt.last((List<? extends Object>) this.mItems);
                    Pair pair = last instanceof Pair ? (Pair) last : null;
                    if (pair != null && (list = (List) pair.getSecond()) != null) {
                        list.addAll(instruments);
                    }
                }
                notifyDataSetChanged();
                return this;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return ViewHolderAsset.INSTANCE.get(parent);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (holder instanceof ViewHolderAsset) {
                    Object obj = this.mItems.get(position);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Pair<com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity.Asset, kotlin.collections.MutableList<com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity.Asset.Instrument>>");
                    ((ViewHolderAsset) holder).setItem((Pair) obj, this.mBlurText, this.mPortfolioId);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: getItemCount */
            public int getGlobalSize() {
                return this.mItems.size();
            }
        }
    }
}
