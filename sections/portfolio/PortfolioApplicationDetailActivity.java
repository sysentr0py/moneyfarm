package com.moneyfarm.sections.portfolio;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.p002enum.PortfolioAction;
import com.moneyfarm.databinding.ScreenPortfolioApplicationDetailBinding;
import com.moneyfarm.dialogs.PortfolioApplicationOptionsDialog;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.portfolio.PortfolioApplicationDetailActivity;
import com.moneyfarm.sections.portfolio.PortfolioApplicationDetailViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.models.NotificationUiModel;
import com.moneyfarm.ui.models.UiModelCta;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: PortfolioApplicationDetailActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "PortfolioApplicationDetailFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioApplicationDetailActivity extends MfAbsPinActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PortfolioApplicationDetailActivity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "applicationId", "", "lifeInsuranceStatus", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Status;", "applicationName", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, String applicationId, LifeInsuranceEntity.Status lifeInsuranceStatus, String applicationName, ProductEntity product) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(applicationName, "applicationName");
            Intent putExtra = new Intent(context, (Class<?>) PortfolioApplicationDetailActivity.class).putExtra(PortfolioExtrasKeys.PARAM_NAME, applicationName).putExtra("PARAM_ID", applicationId).putExtra(PortfolioExtrasKeys.PARAM_LIFE_INSURANCE_STATUS, lifeInsuranceStatus);
            if (product == null) {
                product = ProductEntity.Unknown;
            }
            context.startActivity(putExtra.putExtra("PARAM_PRODUCT", product));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Object obj;
        Object obj2;
        super.onCreate(savedInstanceState);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.id.mainContent;
        PortfolioApplicationDetailFragment.Companion companion = PortfolioApplicationDetailFragment.INSTANCE;
        String stringExtra = getIntent().getStringExtra(PortfolioExtrasKeys.PARAM_NAME);
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("PARAM_ID");
        String str = stringExtra2 != null ? stringExtra2 : "";
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            obj = intent.getSerializableExtra(PortfolioExtrasKeys.PARAM_LIFE_INSURANCE_STATUS, LifeInsuranceEntity.Status.class);
        } else {
            Object serializableExtra = intent.getSerializableExtra(PortfolioExtrasKeys.PARAM_LIFE_INSURANCE_STATUS);
            if (!(serializableExtra instanceof LifeInsuranceEntity.Status)) {
                serializableExtra = null;
            }
            obj = (Serializable) ((LifeInsuranceEntity.Status) serializableExtra);
        }
        LifeInsuranceEntity.Status status = (LifeInsuranceEntity.Status) obj;
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            obj2 = intent2.getSerializableExtra("PARAM_PRODUCT", ProductEntity.class);
        } else {
            Object serializableExtra2 = intent2.getSerializableExtra("PARAM_PRODUCT");
            obj2 = (Serializable) ((ProductEntity) (serializableExtra2 instanceof ProductEntity ? serializableExtra2 : null));
        }
        beginTransaction.replace(i, companion.newInstance(stringExtra, str, status, (ProductEntity) obj2)).commitAllowingStateLoss();
    }

    /* compiled from: PortfolioApplicationDetailActivity.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J&\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0010\u0010\u0011¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailActivity$PortfolioApplicationDetailFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "viewModel", "Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenPortfolioApplicationDetailBinding;", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "setupOverflowMenu", "applicationId", "", "applicationName", "actions", "", "Lcom/moneyfarm/data/enum/PortfolioAction;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class PortfolioApplicationDetailFragment extends MfAbsFragment {
        private ScreenPortfolioApplicationDetailBinding binding;

        /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
        private final Lazy mAppRouter;

        /* renamed from: viewModel$delegate, reason: from kotlin metadata */
        private final Lazy viewModel;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public PortfolioApplicationDetailFragment() {
            final PortfolioApplicationDetailFragment portfolioApplicationDetailFragment = this;
            final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioApplicationDetailActivity$PortfolioApplicationDetailFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ParametersHolder viewModel_delegate$lambda$0;
                    viewModel_delegate$lambda$0 = PortfolioApplicationDetailActivity.PortfolioApplicationDetailFragment.viewModel_delegate$lambda$0(PortfolioApplicationDetailActivity.PortfolioApplicationDetailFragment.this);
                    return viewModel_delegate$lambda$0;
                }
            };
            final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.portfolio.PortfolioApplicationDetailActivity$PortfolioApplicationDetailFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function03 = null;
            this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PortfolioApplicationDetailViewModel>() { // from class: com.moneyfarm.sections.portfolio.PortfolioApplicationDetailActivity$PortfolioApplicationDetailFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.portfolio.PortfolioApplicationDetailViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final PortfolioApplicationDetailViewModel invoke() {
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
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(PortfolioApplicationDetailViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
            final PortfolioApplicationDetailFragment portfolioApplicationDetailFragment2 = this;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            final Qualifier qualifier2 = null;
            final Object[] objArr = 0 == true ? 1 : 0;
            this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.portfolio.PortfolioApplicationDetailActivity$PortfolioApplicationDetailFragment$special$$inlined$inject$default$1
                /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
                @Override // kotlin.jvm.functions.Function0
                public final AppRouter invoke() {
                    ComponentCallbacks componentCallbacks = portfolioApplicationDetailFragment2;
                    return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier2, objArr);
                }
            });
        }

        /* compiled from: PortfolioApplicationDetailActivity.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailActivity$PortfolioApplicationDetailFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/portfolio/PortfolioApplicationDetailActivity$PortfolioApplicationDetailFragment;", "applicationName", "", "applicationId", "lifeInsuranceStatus", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Status;", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final PortfolioApplicationDetailFragment newInstance(String applicationName, String applicationId, LifeInsuranceEntity.Status lifeInsuranceStatus, ProductEntity product) {
                Intrinsics.checkNotNullParameter(applicationName, "applicationName");
                Intrinsics.checkNotNullParameter(applicationId, "applicationId");
                PortfolioApplicationDetailFragment portfolioApplicationDetailFragment = new PortfolioApplicationDetailFragment();
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to(PortfolioExtrasKeys.PARAM_NAME, applicationName);
                pairArr[1] = TuplesKt.to("PARAM_ID", applicationId);
                pairArr[2] = TuplesKt.to(PortfolioExtrasKeys.PARAM_LIFE_INSURANCE_STATUS, lifeInsuranceStatus);
                if (product == null) {
                    product = ProductEntity.Unknown;
                }
                pairArr[3] = TuplesKt.to("PARAM_PRODUCT", product);
                portfolioApplicationDetailFragment.setArguments(BundleKt.bundleOf(pairArr));
                return portfolioApplicationDetailFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final PortfolioApplicationDetailViewModel getViewModel() {
            return (PortfolioApplicationDetailViewModel) this.viewModel.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ParametersHolder viewModel_delegate$lambda$0(PortfolioApplicationDetailFragment portfolioApplicationDetailFragment) {
            return ParametersHolderKt.parametersOf(portfolioApplicationDetailFragment.getArguments());
        }

        private final AppRouter getMAppRouter() {
            return (AppRouter) this.mAppRouter.getValue();
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenPortfolioApplicationDetailBinding inflate = ScreenPortfolioApplicationDetailBinding.inflate(getLayoutInflater(), container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            ConstraintLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            return onInflateView(root);
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            PortfolioApplicationDetailFragment portfolioApplicationDetailFragment = this;
            Bundle arguments = getArguments();
            MfAbsFragment.setupToolbar$default(portfolioApplicationDetailFragment, arguments != null ? arguments.getString(PortfolioExtrasKeys.PARAM_NAME) : null, false, 2, null);
            getViewModel().getUiStateLiveData().observe(getViewLifecycleOwner(), new PortfolioApplicationDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioApplicationDetailActivity$PortfolioApplicationDetailFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onViewCreated$lambda$7;
                    onViewCreated$lambda$7 = PortfolioApplicationDetailActivity.PortfolioApplicationDetailFragment.onViewCreated$lambda$7(PortfolioApplicationDetailActivity.PortfolioApplicationDetailFragment.this, (PortfolioApplicationDetailViewModel.UiState) obj);
                    return onViewCreated$lambda$7;
                }
            }));
            getViewModel().getActionsLiveData().observe(getViewLifecycleOwner(), new PortfolioApplicationDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioApplicationDetailActivity$PortfolioApplicationDetailFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onViewCreated$lambda$8;
                    onViewCreated$lambda$8 = PortfolioApplicationDetailActivity.PortfolioApplicationDetailFragment.onViewCreated$lambda$8(PortfolioApplicationDetailActivity.PortfolioApplicationDetailFragment.this, (PortfolioApplicationDetailViewModel.ActionsRow) obj);
                    return onViewCreated$lambda$8;
                }
            }));
            getViewModel().getDeleteLiveData().observe(getViewLifecycleOwner(), new PortfolioApplicationDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioApplicationDetailActivity$PortfolioApplicationDetailFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onViewCreated$lambda$9;
                    onViewCreated$lambda$9 = PortfolioApplicationDetailActivity.PortfolioApplicationDetailFragment.onViewCreated$lambda$9(PortfolioApplicationDetailActivity.PortfolioApplicationDetailFragment.this, (LiveDataResult) obj);
                    return onViewCreated$lambda$9;
                }
            }));
            getViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new PortfolioApplicationDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioApplicationDetailActivity$PortfolioApplicationDetailFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onViewCreated$lambda$10;
                    onViewCreated$lambda$10 = PortfolioApplicationDetailActivity.PortfolioApplicationDetailFragment.onViewCreated$lambda$10(PortfolioApplicationDetailActivity.PortfolioApplicationDetailFragment.this, (AppRoute.RouteTo) obj);
                    return onViewCreated$lambda$10;
                }
            }));
            getViewModel().setupApplication();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$7(final PortfolioApplicationDetailFragment portfolioApplicationDetailFragment, PortfolioApplicationDetailViewModel.UiState uiState) {
            boolean z;
            if (!(uiState instanceof PortfolioApplicationDetailViewModel.UiState.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            ScreenPortfolioApplicationDetailBinding screenPortfolioApplicationDetailBinding = portfolioApplicationDetailFragment.binding;
            if (screenPortfolioApplicationDetailBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPortfolioApplicationDetailBinding = null;
            }
            PortfolioApplicationDetailViewModel.UiState.Success success = (PortfolioApplicationDetailViewModel.UiState.Success) uiState;
            screenPortfolioApplicationDetailBinding.portfolioApplicationIllustration.setImageResource(success.getHeaderIcon());
            screenPortfolioApplicationDetailBinding.portfolioApplicationTitle.setText(success.getHeaderTitle());
            screenPortfolioApplicationDetailBinding.portfolioApplicationText.setText(success.getHeaderSubtitle());
            NotificationView notificationView = screenPortfolioApplicationDetailBinding.portfolioApplicationNotification;
            Intrinsics.checkNotNull(notificationView);
            NotificationView notificationView2 = notificationView;
            NotificationUiModel notification = success.getNotification();
            boolean z2 = true;
            if (notification != null) {
                NotificationUiModel.INSTANCE.applyUiModel(notificationView, notification);
                z = true;
            } else {
                z = false;
            }
            notificationView2.setVisibility(z ? 0 : 8);
            ButtonSimple buttonSimple = screenPortfolioApplicationDetailBinding.portfolioApplicationCta;
            Intrinsics.checkNotNull(buttonSimple);
            ButtonSimple buttonSimple2 = buttonSimple;
            final UiModelCta cta = success.getCta();
            if (cta != null) {
                buttonSimple.setStyle(cta.getStyle());
                ButtonSimple.setText$default(buttonSimple, cta.getLabel(), false, 2, null);
                buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.PortfolioApplicationDetailActivity$PortfolioApplicationDetailFragment$$ExternalSyntheticLambda5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PortfolioApplicationDetailActivity.PortfolioApplicationDetailFragment.onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(PortfolioApplicationDetailActivity.PortfolioApplicationDetailFragment.this, cta, view);
                    }
                });
            } else {
                z2 = false;
            }
            buttonSimple2.setVisibility(z2 ? 0 : 8);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(PortfolioApplicationDetailFragment portfolioApplicationDetailFragment, UiModelCta uiModelCta, View view) {
            portfolioApplicationDetailFragment.getViewModel().onAction(uiModelCta.getAction());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$8(PortfolioApplicationDetailFragment portfolioApplicationDetailFragment, PortfolioApplicationDetailViewModel.ActionsRow actionsRow) {
            portfolioApplicationDetailFragment.setupOverflowMenu(actionsRow.getApplicationId(), actionsRow.getApplicationName(), actionsRow.getActions());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$9(PortfolioApplicationDetailFragment portfolioApplicationDetailFragment, LiveDataResult liveDataResult) {
            if (liveDataResult instanceof LiveDataResult.Loading) {
                portfolioApplicationDetailFragment.setLoading(((LiveDataResult.Loading) liveDataResult).getLoading());
            } else if ((liveDataResult instanceof LiveDataResult.ErrorException) || (liveDataResult instanceof LiveDataResult.Failure)) {
                portfolioApplicationDetailFragment.setLoading(false);
                MfAlertUtils.INSTANCE.showError(portfolioApplicationDetailFragment.requireContext(), MfErrorEntity.EmptyError.INSTANCE);
            } else {
                if (!(liveDataResult instanceof LiveDataResult.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                portfolioApplicationDetailFragment.setLoading(false);
                portfolioApplicationDetailFragment.updateMeAndRelaunchDashboard();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$10(PortfolioApplicationDetailFragment portfolioApplicationDetailFragment, AppRoute.RouteTo routeTo) {
            AppRouter mAppRouter = portfolioApplicationDetailFragment.getMAppRouter();
            Context requireContext = portfolioApplicationDetailFragment.requireContext();
            Intrinsics.checkNotNull(routeTo);
            AppRouter.navigateTo$default(mAppRouter, requireContext, routeTo, false, 4, null);
            return Unit.INSTANCE;
        }

        private final void setupOverflowMenu(final String applicationId, final String applicationName, final List<? extends PortfolioAction> actions) {
            MenuItem findItem;
            final Toolbar toolbar = getToolbar();
            if (toolbar != null) {
                toolbar.getMenu().clear();
                toolbar.inflateMenu(R.menu.portfolio_application_detail_menu);
                MenuItem findItem2 = toolbar.getMenu().findItem(R.id.action_more);
                findItem2.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15551getPortfolioCtaEditJxLJQgU(), new MfSParam[0]));
                HugeIcons icon = HugeIcons.INSTANCE.getIcon("more-vertical");
                Context context = toolbar.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                findItem2.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon, context, 20, 0, false, (Integer) null, false, 60, (Object) null));
                Menu menu = toolbar.getMenu();
                if (menu != null && (findItem = menu.findItem(R.id.action_more)) != null) {
                    findItem.setVisible(!actions.isEmpty());
                }
                toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.portfolio.PortfolioApplicationDetailActivity$PortfolioApplicationDetailFragment$$ExternalSyntheticLambda6
                    @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        boolean z;
                        z = PortfolioApplicationDetailActivity.PortfolioApplicationDetailFragment.setupOverflowMenu$lambda$13$lambda$12(Toolbar.this, applicationId, applicationName, actions, this, menuItem);
                        return z;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean setupOverflowMenu$lambda$13$lambda$12(Toolbar toolbar, final String str, final String str2, final List list, final PortfolioApplicationDetailFragment portfolioApplicationDetailFragment, MenuItem menuItem) {
            if (menuItem.getItemId() != R.id.action_more) {
                return false;
            }
            PortfolioApplicationOptionsDialog portfolioApplicationOptionsDialog = new PortfolioApplicationOptionsDialog(str, str2, list) { // from class: com.moneyfarm.sections.portfolio.PortfolioApplicationDetailActivity$PortfolioApplicationDetailFragment$setupOverflowMenu$1$2$1
                @Override // com.moneyfarm.dialogs.PortfolioApplicationOptionsDialog
                public void onDelete() {
                    PortfolioApplicationDetailViewModel viewModel;
                    viewModel = portfolioApplicationDetailFragment.getViewModel();
                    viewModel.onAction(PortfolioApplicationDetailViewModel.ApplicationDetailAction.Delete.INSTANCE);
                }
            };
            View childAt = toolbar.getChildAt(toolbar.getChildCount() - 1);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            portfolioApplicationOptionsDialog.show(childAt, new Pair[0]);
            return true;
        }
    }
}
