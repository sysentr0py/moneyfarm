package com.moneyfarm.sections.portfolioUnlock;

import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.os.BundleKt;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.databinding.ScreenThematicsPortfolioUnlockStepBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.recommendations.TimeHorizonEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity;
import com.moneyfarm.sections.thematics.fragments.PortfolioUnlockCriteriaAdapter;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.FadingToolbar;
import com.moneyfarm.ui.StickyCTAs;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: PortfolioUnlockActivity.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000e\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/portfolioUnlock/PortfolioUnlockActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "edgeToEdgeContent", "", "getEdgeToEdgeContent", "()Z", "ensureNavBarContrast", "getEnsureNavBarContrast", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "PortfolioUnlockFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioUnlockActivity extends MfAbsPinActivity {
    private final boolean edgeToEdgeContent = true;
    private final boolean ensureNavBarContrast;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PortfolioUnlockActivity.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JR\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/portfolioUnlock/PortfolioUnlockActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/app/Activity;", "portfolioId", "", "portfolioMaxValue", "", "portfolioRiskLevel", "", "portfolioInvestmentAllocation", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "isSuitable", "", "timeHorizon", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "ctaAction", "Lcom/moneyfarm/sections/portfolioUnlock/UnlockPortfolioCtaAction;", "threshold", "Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Activity context, String portfolioId, double portfolioMaxValue, int portfolioRiskLevel, InvestmentAllocationEntity portfolioInvestmentAllocation, boolean isSuitable, TimeHorizonEntity timeHorizon, UnlockPortfolioCtaAction ctaAction, PortfolioConstraintAmountRange threshold) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioInvestmentAllocation, "portfolioInvestmentAllocation");
            Intrinsics.checkNotNullParameter(timeHorizon, "timeHorizon");
            Intrinsics.checkNotNullParameter(ctaAction, "ctaAction");
            Intent intent = new Intent(context, (Class<?>) PortfolioUnlockActivity.class);
            intent.putExtra("portfolio_id", portfolioId);
            intent.putExtra(PortfolioUnlockFragment.PORTFOLIO_MAX_VALUE, portfolioMaxValue);
            intent.putExtra(PortfolioUnlockFragment.PORTFOLIO_LEVEL_KEY, portfolioRiskLevel);
            intent.putExtra(PortfolioUnlockFragment.PORTFOLIO_INVESTMENT_ALLOCATION_KEY, portfolioInvestmentAllocation.name());
            intent.putExtra(PortfolioUnlockFragment.IS_TIME_HORIZON_SHORT_KEY, timeHorizon instanceof TimeHorizonEntity.Short);
            intent.putExtra(PortfolioUnlockFragment.CTA_GO_TO_REVIEW_KEY, ctaAction == UnlockPortfolioCtaAction.GO_TO_RECOMMENDATION_REVIEW);
            intent.putExtra(PortfolioUnlockFragment.IS_PORTFOLIO_SUITABLE_KEY, isSuitable);
            intent.putExtra(PortfolioUnlockFragment.THEMATIC_THRESHOLD_KEY, threshold);
            if (context != null) {
                context.startActivity(intent);
                isNotAttached.overrideTransitionCompat$default(context, R.anim.slide_up, R.anim.no_animation, false, 4, null);
            }
        }
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getEdgeToEdgeContent() {
        return this.edgeToEdgeContent;
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getEnsureNavBarContrast() {
        return this.ensureNavBarContrast;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Object obj;
        super.onCreate(savedInstanceState);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.id.mainContent;
        PortfolioUnlockFragment.Companion companion = PortfolioUnlockFragment.INSTANCE;
        String stringExtra = getIntent().getStringExtra("portfolio_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        double doubleExtra = getIntent().getDoubleExtra(PortfolioUnlockFragment.PORTFOLIO_MAX_VALUE, 0.0d);
        int intExtra = getIntent().getIntExtra(PortfolioUnlockFragment.PORTFOLIO_LEVEL_KEY, -1);
        String stringExtra2 = getIntent().getStringExtra(PortfolioUnlockFragment.PORTFOLIO_INVESTMENT_ALLOCATION_KEY);
        String str = stringExtra2 != null ? stringExtra2 : "";
        boolean booleanExtra = getIntent().getBooleanExtra(PortfolioUnlockFragment.IS_TIME_HORIZON_SHORT_KEY, false);
        boolean booleanExtra2 = getIntent().getBooleanExtra(PortfolioUnlockFragment.IS_PORTFOLIO_SUITABLE_KEY, false);
        boolean booleanExtra3 = getIntent().getBooleanExtra(PortfolioUnlockFragment.CTA_GO_TO_REVIEW_KEY, false);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            obj = intent.getSerializableExtra(PortfolioUnlockFragment.THEMATIC_THRESHOLD_KEY, PortfolioConstraintAmountRange.class);
        } else {
            Object serializableExtra = intent.getSerializableExtra(PortfolioUnlockFragment.THEMATIC_THRESHOLD_KEY);
            if (!(serializableExtra instanceof PortfolioConstraintAmountRange)) {
                serializableExtra = null;
            }
            obj = (Serializable) ((PortfolioConstraintAmountRange) serializableExtra);
        }
        beginTransaction.replace(i, companion.newInstance(stringExtra, doubleExtra, intExtra, str, booleanExtra, booleanExtra3, booleanExtra2, obj instanceof PortfolioConstraintAmountRange ? (PortfolioConstraintAmountRange) obj : null)).commitAllowingStateLoss();
    }

    /* compiled from: PortfolioUnlockActivity.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u0018H\u0016J$\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u001a\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010&\u001a\u00020$H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\t\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/portfolioUnlock/PortfolioUnlockActivity$PortfolioUnlockFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "vm", "Lcom/moneyfarm/sections/portfolioUnlock/PortfolioUnlockViewModel;", "getVm", "()Lcom/moneyfarm/sections/portfolioUnlock/PortfolioUnlockViewModel;", "vm$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenThematicsPortfolioUnlockStepBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenThematicsPortfolioUnlockStepBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenThematicsPortfolioUnlockStepBinding;)V", "criteriaAdapter", "Lcom/moneyfarm/sections/thematics/fragments/PortfolioUnlockCriteriaAdapter;", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "mContactUsBottomSheet", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "showCriteriaDialog", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class PortfolioUnlockFragment extends MfAbsFragment {
        public static final String CTA_GO_TO_REVIEW_KEY = "cta_go_to_review";
        public static final String IS_PORTFOLIO_SUITABLE_KEY = "portfolio_suitable";
        public static final String IS_TIME_HORIZON_SHORT_KEY = "is_time_horizon_short";
        public static final String MANAGED_STRING_KEY = "Managed";
        public static final String PORTFOLIO_ID_KEY = "portfolio_id";
        public static final String PORTFOLIO_INVESTMENT_ALLOCATION_KEY = "portfolio_investment_allocation";
        public static final String PORTFOLIO_LEVEL_KEY = "portfolio_level";
        public static final String PORTFOLIO_MAX_VALUE = "portfolio_max_value";
        public static final String THEMATIC_THRESHOLD_KEY = "thematic_threshold";
        public ScreenThematicsPortfolioUnlockStepBinding binding;
        private final PortfolioUnlockCriteriaAdapter criteriaAdapter;

        /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
        private final Lazy mAppRouter;
        private final ContactUsBottomSheet mContactUsBottomSheet;

        /* renamed from: vm$delegate, reason: from kotlin metadata */
        private final Lazy vm;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public PortfolioUnlockFragment() {
            final PortfolioUnlockFragment portfolioUnlockFragment = this;
            final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity$PortfolioUnlockFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.vm = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PortfolioUnlockViewModel>() { // from class: com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity$PortfolioUnlockFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockViewModel, androidx.lifecycle.ViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final PortfolioUnlockViewModel invoke() {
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
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(PortfolioUnlockViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
            this.criteriaAdapter = new PortfolioUnlockCriteriaAdapter();
            final PortfolioUnlockFragment portfolioUnlockFragment2 = this;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            final Qualifier qualifier2 = null;
            final Object[] objArr = 0 == true ? 1 : 0;
            this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity$PortfolioUnlockFragment$special$$inlined$inject$default$1
                /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
                @Override // kotlin.jvm.functions.Function0
                public final AppRouter invoke() {
                    ComponentCallbacks componentCallbacks = portfolioUnlockFragment2;
                    return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier2, objArr);
                }
            });
            this.mContactUsBottomSheet = new ContactUsBottomSheet(null, 1, null);
        }

        private final PortfolioUnlockViewModel getVm() {
            return (PortfolioUnlockViewModel) this.vm.getValue();
        }

        public final ScreenThematicsPortfolioUnlockStepBinding getBinding() {
            ScreenThematicsPortfolioUnlockStepBinding screenThematicsPortfolioUnlockStepBinding = this.binding;
            if (screenThematicsPortfolioUnlockStepBinding != null) {
                return screenThematicsPortfolioUnlockStepBinding;
            }
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            return null;
        }

        public final void setBinding(ScreenThematicsPortfolioUnlockStepBinding screenThematicsPortfolioUnlockStepBinding) {
            Intrinsics.checkNotNullParameter(screenThematicsPortfolioUnlockStepBinding, "<set-?>");
            this.binding = screenThematicsPortfolioUnlockStepBinding;
        }

        private final AppRouter getMAppRouter() {
            return (AppRouter) this.mAppRouter.getValue();
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenThematicsPortfolioUnlockStepBinding inflate = ScreenThematicsPortfolioUnlockStepBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            setBinding(inflate);
            final ScreenThematicsPortfolioUnlockStepBinding binding = getBinding();
            binding.toolbar.setupComponent(new FadingToolbar.ToolbarIcon(HugeIcons.INSTANCE.getIcon("cancel-01"), new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity$PortfolioUnlockFragment$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioUnlockActivity.PortfolioUnlockFragment.onCreateView$lambda$8$lambda$1(PortfolioUnlockActivity.PortfolioUnlockFragment.this, view);
                }
            }), 84);
            binding.title.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17454getThematicsPageUnlockPortfolioTitleJxLJQgU(), new MfSParam[0]));
            binding.subtitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17453getThematicsPageUnlockPortfolioSubtitleJxLJQgU(), new MfSParam[0]));
            RecyclerView recyclerView = binding.rvEligibilityCriteria;
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.criteriaAdapter);
            recyclerView.addItemDecoration(new ViewUtils.SpaceItemDecoration(16, 1));
            LinkSimple linkSimple = binding.linkWhy;
            linkSimple.setStyle(LinkStyle.Normal);
            linkSimple.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17451getThematicsPageUnlockPortfolioEligibilityCriteriaTitleJxLJQgU(), new MfSParam[0]));
            linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity$PortfolioUnlockFragment$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioUnlockActivity.PortfolioUnlockFragment.this.showCriteriaDialog();
                }
            });
            getBinding().scrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity$PortfolioUnlockFragment$$ExternalSyntheticLambda7
                @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                    PortfolioUnlockActivity.PortfolioUnlockFragment.onCreateView$lambda$8$lambda$5(PortfolioUnlockActivity.PortfolioUnlockFragment.this, nestedScrollView, i, i2, i3, i4);
                }
            });
            ViewCompat.setOnApplyWindowInsetsListener(getBinding().getRoot(), new OnApplyWindowInsetsListener() { // from class: com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity$PortfolioUnlockFragment$$ExternalSyntheticLambda8
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    WindowInsetsCompat onCreateView$lambda$8$lambda$7;
                    onCreateView$lambda$8$lambda$7 = PortfolioUnlockActivity.PortfolioUnlockFragment.onCreateView$lambda$8$lambda$7(PortfolioUnlockActivity.PortfolioUnlockFragment.this, binding, view, windowInsetsCompat);
                    return onCreateView$lambda$8$lambda$7;
                }
            });
            ConstraintLayout root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            return root;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$8$lambda$1(PortfolioUnlockFragment portfolioUnlockFragment, View view) {
            FragmentActivity activity = portfolioUnlockFragment.getActivity();
            if (activity != null) {
                portfolioUnlockFragment.finishActivity();
                isNotAttached.overrideTransitionCompat(activity, R.anim.no_animation, R.anim.slide_down, false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$8$lambda$5(PortfolioUnlockFragment portfolioUnlockFragment, NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(nestedScrollView, "<unused var>");
            portfolioUnlockFragment.getBinding().toolbar.setVerticalScroll(i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WindowInsetsCompat onCreateView$lambda$8$lambda$7(PortfolioUnlockFragment portfolioUnlockFragment, ScreenThematicsPortfolioUnlockStepBinding screenThematicsPortfolioUnlockStepBinding, View view, WindowInsetsCompat windowInsets) {
            Intrinsics.checkNotNullParameter(view, "<unused var>");
            Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
            Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
            ConstraintLayout root = portfolioUnlockFragment.getBinding().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ConstraintLayout constraintLayout = root;
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), insets.bottom);
            View findViewById = screenThematicsPortfolioUnlockStepBinding.toolbar.findViewById(R.id.ctaIcon);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            findViewById.setPadding(findViewById.getPaddingLeft(), insets.top, findViewById.getPaddingRight(), findViewById.getPaddingBottom());
            if (Build.VERSION.SDK_INT < 30) {
                ViewCompat.setOnApplyWindowInsetsListener(portfolioUnlockFragment.getBinding().getRoot(), null);
            }
            return WindowInsetsCompat.CONSUMED;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Object obj;
            Object serializable;
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            Bundle arguments = getArguments();
            PortfolioConstraintAmountRange portfolioConstraintAmountRange = null;
            final String string = arguments != null ? arguments.getString("portfolio_id") : null;
            Bundle arguments2 = getArguments();
            Double valueOf = arguments2 != null ? Double.valueOf(arguments2.getDouble(PORTFOLIO_MAX_VALUE)) : null;
            Bundle arguments3 = getArguments();
            Integer valueOf2 = arguments3 != null ? Integer.valueOf(arguments3.getInt(PORTFOLIO_LEVEL_KEY)) : null;
            Bundle arguments4 = getArguments();
            String string2 = arguments4 != null ? arguments4.getString(PORTFOLIO_INVESTMENT_ALLOCATION_KEY) : null;
            Bundle arguments5 = getArguments();
            Boolean valueOf3 = arguments5 != null ? Boolean.valueOf(arguments5.getBoolean(IS_TIME_HORIZON_SHORT_KEY)) : null;
            Bundle arguments6 = getArguments();
            final boolean z = arguments6 != null ? arguments6.getBoolean(CTA_GO_TO_REVIEW_KEY) : false;
            Bundle arguments7 = getArguments();
            boolean z2 = arguments7 != null ? arguments7.getBoolean(IS_PORTFOLIO_SUITABLE_KEY) : false;
            Bundle arguments8 = getArguments();
            if (arguments8 != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    serializable = arguments8.getSerializable(THEMATIC_THRESHOLD_KEY, PortfolioConstraintAmountRange.class);
                    obj = serializable;
                } else {
                    Object serializable2 = arguments8.getSerializable(THEMATIC_THRESHOLD_KEY);
                    obj = (Serializable) ((PortfolioConstraintAmountRange) (serializable2 instanceof PortfolioConstraintAmountRange ? serializable2 : null));
                }
                portfolioConstraintAmountRange = (PortfolioConstraintAmountRange) obj;
            }
            if (string == null) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (valueOf == null) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (valueOf2 == null) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (valueOf3 == null) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (string2 == null) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            getVm().getCriteria().observe(getViewLifecycleOwner(), new PortfolioUnlockActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity$PortfolioUnlockFragment$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Unit onViewCreated$lambda$9;
                    onViewCreated$lambda$9 = PortfolioUnlockActivity.PortfolioUnlockFragment.onViewCreated$lambda$9(PortfolioUnlockActivity.PortfolioUnlockFragment.this, (List) obj2);
                    return onViewCreated$lambda$9;
                }
            }));
            getVm().getShowContactUsButton().observe(getViewLifecycleOwner(), new PortfolioUnlockActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity$PortfolioUnlockFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Unit onViewCreated$lambda$15;
                    onViewCreated$lambda$15 = PortfolioUnlockActivity.PortfolioUnlockFragment.onViewCreated$lambda$15(PortfolioUnlockActivity.PortfolioUnlockFragment.this, z, string, (Boolean) obj2);
                    return onViewCreated$lambda$15;
                }
            }));
            NotificationView notificationView = getBinding().alertThreshold;
            if (!z2) {
                Intrinsics.checkNotNull(notificationView);
                notificationView.setVisibility(0);
                notificationView.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17455getThematicsPageUnlockPortfolioWarningUnsuitableJxLJQgU(), new MfSParam[0]));
                NotificationView.setStyle$default(notificationView, NotificationType.Warning.INSTANCE, false, false, 6, null);
            } else if (portfolioConstraintAmountRange != null && isNotAttached.bigDecimal(valueOf).compareTo(portfolioConstraintAmountRange.getMin()) < 0) {
                Intrinsics.checkNotNull(notificationView);
                notificationView.setVisibility(0);
                notificationView.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17452getThematicsPageUnlockPortfolioInfoBelowThresholdJxLJQgU(), new MfSParam[0]));
                NotificationView.setStyle$default(notificationView, NotificationType.Info.INSTANCE, false, false, 6, null);
            } else {
                Intrinsics.checkNotNull(notificationView);
                notificationView.setVisibility(8);
            }
            getVm().checkContactUs();
            getVm().getCriteria(valueOf2.intValue(), string2, valueOf3.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$9(PortfolioUnlockFragment portfolioUnlockFragment, List list) {
            PortfolioUnlockCriteriaAdapter portfolioUnlockCriteriaAdapter = portfolioUnlockFragment.criteriaAdapter;
            Intrinsics.checkNotNull(list);
            portfolioUnlockCriteriaAdapter.updateCriteria(list);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$15(final PortfolioUnlockFragment portfolioUnlockFragment, boolean z, final String str, Boolean bool) {
            portfolioUnlockFragment.getBinding().stickyCtas.setupComponent(z ? new StickyCTAs.StickyCtaModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17449getThematicsPageUnlockPortfolioCtaGoToReviewJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity$PortfolioUnlockFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioUnlockActivity.PortfolioUnlockFragment.onViewCreated$lambda$15$lambda$11(PortfolioUnlockActivity.PortfolioUnlockFragment.this, str, view);
                }
            }) : new StickyCTAs.StickyCtaModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity$PortfolioUnlockFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioUnlockActivity.PortfolioUnlockFragment.onViewCreated$lambda$15$lambda$13(PortfolioUnlockActivity.PortfolioUnlockFragment.this, view);
                }
            }), bool.booleanValue() ? new StickyCTAs.StickyCtaModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17445getThematicsPageUnlockPortfolioContactCtaJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity$PortfolioUnlockFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioUnlockActivity.PortfolioUnlockFragment.onViewCreated$lambda$15$lambda$14(PortfolioUnlockActivity.PortfolioUnlockFragment.this, view);
                }
            }) : null, StickyCTAs.BackgroundStyle.TRANSPARENT);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onViewCreated$lambda$15$lambda$11(PortfolioUnlockFragment portfolioUnlockFragment, String str, View view) {
            portfolioUnlockFragment.getVm().trackActionToRecommendationReview();
            AppRouter.navigateTo$default(portfolioUnlockFragment.getMAppRouter(), portfolioUnlockFragment.getContext(), new AppRoute.RouteToRecommendationReview(str), false, 4, null);
            FragmentActivity activity = portfolioUnlockFragment.getActivity();
            if (activity != null) {
                portfolioUnlockFragment.finishActivity();
                isNotAttached.overrideTransitionCompat(activity, R.anim.no_animation, R.anim.slide_down, false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onViewCreated$lambda$15$lambda$13(PortfolioUnlockFragment portfolioUnlockFragment, View view) {
            FragmentActivity activity = portfolioUnlockFragment.getActivity();
            if (activity != null) {
                portfolioUnlockFragment.finishActivity();
                isNotAttached.overrideTransitionCompat(activity, R.anim.no_animation, R.anim.slide_down, false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onViewCreated$lambda$15$lambda$14(PortfolioUnlockFragment portfolioUnlockFragment, View view) {
            ContactUsBottomSheet contactUsBottomSheet = portfolioUnlockFragment.mContactUsBottomSheet;
            Context requireContext = portfolioUnlockFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            FragmentManager supportFragmentManager = portfolioUnlockFragment.requireActivity().getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            ContactUsBottomSheet.show$default(contactUsBottomSheet, requireContext, supportFragmentManager, ContactUsBottomSheet.Variant.Default, null, 8, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showCriteriaDialog() {
            Context context = getBinding().getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BottomSheetContent style = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("information-circle"), null, 2, null).setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17451getThematicsPageUnlockPortfolioEligibilityCriteriaTitleJxLJQgU(), new MfSParam[0])).setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17450x47cfa080(), new MfSParam[0])).setStyle(BottomSheetContent.Style.Info);
            final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(this), style, null, 2, null);
            BottomSheetContent.setButton$default(style, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity$PortfolioUnlockFragment$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BottomSheetDialog.this.dismiss();
                }
            }, 4, null);
        }

        /* compiled from: PortfolioUnlockActivity.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JH\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/portfolioUnlock/PortfolioUnlockActivity$PortfolioUnlockFragment$Companion;", "", "<init>", "()V", "PORTFOLIO_ID_KEY", "", "PORTFOLIO_MAX_VALUE", "PORTFOLIO_LEVEL_KEY", "IS_PORTFOLIO_SUITABLE_KEY", "PORTFOLIO_INVESTMENT_ALLOCATION_KEY", "IS_TIME_HORIZON_SHORT_KEY", "CTA_GO_TO_REVIEW_KEY", "THEMATIC_THRESHOLD_KEY", "MANAGED_STRING_KEY", "newInstance", "Lcom/moneyfarm/sections/portfolioUnlock/PortfolioUnlockActivity$PortfolioUnlockFragment;", "portfolioId", "portfolioMaxValue", "", "portfolioLevel", "", "portfolioInvestmentAllocation", "isTimeHorizonShort", "", "goToReview", "isSuitable", "threshold", "Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final PortfolioUnlockFragment newInstance(String portfolioId, double portfolioMaxValue, int portfolioLevel, String portfolioInvestmentAllocation, boolean isTimeHorizonShort, boolean goToReview, boolean isSuitable, PortfolioConstraintAmountRange threshold) {
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                Intrinsics.checkNotNullParameter(portfolioInvestmentAllocation, "portfolioInvestmentAllocation");
                PortfolioUnlockFragment portfolioUnlockFragment = new PortfolioUnlockFragment();
                portfolioUnlockFragment.setArguments(BundleKt.bundleOf(TuplesKt.to("portfolio_id", portfolioId), TuplesKt.to(PortfolioUnlockFragment.PORTFOLIO_MAX_VALUE, Double.valueOf(portfolioMaxValue)), TuplesKt.to(PortfolioUnlockFragment.PORTFOLIO_LEVEL_KEY, Integer.valueOf(portfolioLevel)), TuplesKt.to(PortfolioUnlockFragment.PORTFOLIO_INVESTMENT_ALLOCATION_KEY, portfolioInvestmentAllocation), TuplesKt.to(PortfolioUnlockFragment.IS_TIME_HORIZON_SHORT_KEY, Boolean.valueOf(isTimeHorizonShort)), TuplesKt.to(PortfolioUnlockFragment.CTA_GO_TO_REVIEW_KEY, Boolean.valueOf(goToReview)), TuplesKt.to(PortfolioUnlockFragment.IS_PORTFOLIO_SUITABLE_KEY, Boolean.valueOf(isSuitable)), TuplesKt.to(PortfolioUnlockFragment.THEMATIC_THRESHOLD_KEY, threshold)));
                return portfolioUnlockFragment;
            }
        }
    }
}
