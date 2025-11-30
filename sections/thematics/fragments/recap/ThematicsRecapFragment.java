package com.moneyfarm.sections.thematics.fragments.recap;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.databinding.ScreenThematicsRecapStepBinding;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsExAnteSuitabilityReportEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.thematics.flow.ThematicsAction;
import com.moneyfarm.sections.thematics.fragments.AbsThematicsFragment;
import com.moneyfarm.sections.thematics.fragments.recap.models.AbsThematicsRecapViewHolderModel;
import com.moneyfarm.ui.ButtonSimple;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ThematicsRecapFragment.kt */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010,\u001a\u00020-H\u0016J\u001a\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020%2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u00101\u001a\u00020/H\u0002J\f\u00102\u001a\u00020/*\u000203H\u0002J \u00104\u001a\u00020/*\u0002032\u0012\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0706H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u001e*\u0004\u0018\u00010\u001d0\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0012\u001a\u0004\b!\u0010\"R\u0014\u00108\u001a\u0002098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020=X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0014\u0010@\u001a\u00020=X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010?R\u0014\u0010B\u001a\u00020=X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010?R\u0014\u0010D\u001a\u00020=X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010?¨\u0006F"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapFragment;", "Lcom/moneyfarm/sections/thematics/fragments/AbsThematicsFragment;", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapDelegate;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/ScreenThematicsRecapStepBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenThematicsRecapStepBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenThematicsRecapStepBinding;)V", "mAdapter", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapAdapter;", "mViewModel", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel;", "getMViewModel", "()Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "mViewHolderCollector", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/AbsThematicsRecapViewHolderModel;", "requestPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "suitabilityReportAdapter", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicRecapSuitabilityReportAdapter;", "getSuitabilityReportAdapter", "()Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicRecapSuitabilityReportAdapter;", "suitabilityReportAdapter$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onViewCreated", "", "view", "initUI", "attachUICollectors", "Landroidx/lifecycle/LifecycleCoroutineScope;", "attachViewHoldersCollectors", "flows", "", "Lkotlinx/coroutines/flow/StateFlow;", "viewFragmentManager", "Landroidx/fragment/app/FragmentManager;", "getViewFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "onClickBreakdownDetail", "Landroid/view/View$OnClickListener;", "getOnClickBreakdownDetail", "()Landroid/view/View$OnClickListener;", "onClickExpectationReturnsDetail", "getOnClickExpectationReturnsDetail", "onClickPastPerformanceDetail", "getOnClickPastPerformanceDetail", "onClickSupport", "getOnClickSupport", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsRecapFragment extends AbsThematicsFragment implements ThematicsRecapDelegate {
    public static final int $stable = 8;
    public ScreenThematicsRecapStepBinding binding;
    private final ThematicsRecapAdapter mAdapter = new ThematicsRecapAdapter(this);

    /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
    private final Lazy mAppRouter;
    private final FlowCollector<AbsThematicsRecapViewHolderModel> mViewHolderCollector;

    /* renamed from: mViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mViewModel;
    private final View.OnClickListener onClickBreakdownDetail;
    private final View.OnClickListener onClickExpectationReturnsDetail;
    private final View.OnClickListener onClickPastPerformanceDetail;
    private final View.OnClickListener onClickSupport;
    private final ActivityResultLauncher<String> requestPermissionLauncher;

    /* renamed from: suitabilityReportAdapter$delegate, reason: from kotlin metadata */
    private final Lazy suitabilityReportAdapter;

    /* JADX WARN: Multi-variable type inference failed */
    public ThematicsRecapFragment() {
        final ThematicsRecapFragment thematicsRecapFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ThematicsRecapViewModel>() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ThematicsRecapViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ThematicsRecapViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        final ThematicsRecapFragment thematicsRecapFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier2 = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = thematicsRecapFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier2, objArr);
            }
        });
        this.mViewHolderCollector = new FlowCollector() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapFragment$mViewHolderCollector$1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((AbsThematicsRecapViewHolderModel) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(AbsThematicsRecapViewHolderModel absThematicsRecapViewHolderModel, Continuation<? super Unit> continuation) {
                ThematicsRecapAdapter thematicsRecapAdapter;
                thematicsRecapAdapter = ThematicsRecapFragment.this.mAdapter;
                thematicsRecapAdapter.pushViewHolderModel(absThematicsRecapViewHolderModel);
                return Unit.INSTANCE;
            }
        };
        ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapFragment$$ExternalSyntheticLambda1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ThematicsRecapFragment.requestPermissionLauncher$lambda$0(ThematicsRecapFragment.this, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionLauncher = registerForActivityResult;
        this.suitabilityReportAdapter = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ThematicRecapSuitabilityReportAdapter suitabilityReportAdapter_delegate$lambda$3;
                suitabilityReportAdapter_delegate$lambda$3 = ThematicsRecapFragment.suitabilityReportAdapter_delegate$lambda$3(ThematicsRecapFragment.this);
                return suitabilityReportAdapter_delegate$lambda$3;
            }
        });
        this.onClickBreakdownDetail = new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThematicsRecapFragment.onClickBreakdownDetail$lambda$7(ThematicsRecapFragment.this, view);
            }
        };
        this.onClickExpectationReturnsDetail = new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThematicsRecapFragment.onClickExpectationReturnsDetail$lambda$8(ThematicsRecapFragment.this, view);
            }
        };
        this.onClickPastPerformanceDetail = new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThematicsRecapFragment.onClickPastPerformanceDetail$lambda$9(ThematicsRecapFragment.this, view);
            }
        };
        this.onClickSupport = new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThematicsRecapFragment.onClickSupport$lambda$10(ThematicsRecapFragment.this, view);
            }
        };
    }

    public final ScreenThematicsRecapStepBinding getBinding() {
        ScreenThematicsRecapStepBinding screenThematicsRecapStepBinding = this.binding;
        if (screenThematicsRecapStepBinding != null) {
            return screenThematicsRecapStepBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(ScreenThematicsRecapStepBinding screenThematicsRecapStepBinding) {
        Intrinsics.checkNotNullParameter(screenThematicsRecapStepBinding, "<set-?>");
        this.binding = screenThematicsRecapStepBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ThematicsRecapViewModel getMViewModel() {
        return (ThematicsRecapViewModel) this.mViewModel.getValue();
    }

    private final AppRouter getMAppRouter() {
        return (AppRouter) this.mAppRouter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissionLauncher$lambda$0(ThematicsRecapFragment thematicsRecapFragment, Boolean isGranted) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        if (isGranted.booleanValue()) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(thematicsRecapFragment), null, null, new ThematicsRecapFragment$requestPermissionLauncher$1$1(thematicsRecapFragment, null), 3, null);
            return;
        }
        PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
        Context requireContext = thematicsRecapFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        companion.showRationaleForWriteExternalStorage(requireContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ThematicRecapSuitabilityReportAdapter getSuitabilityReportAdapter() {
        return (ThematicRecapSuitabilityReportAdapter) this.suitabilityReportAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThematicRecapSuitabilityReportAdapter suitabilityReportAdapter_delegate$lambda$3(final ThematicsRecapFragment thematicsRecapFragment) {
        return new ThematicRecapSuitabilityReportAdapter(new ThematicsRecapFragment$suitabilityReportAdapter$2$1(thematicsRecapFragment.getMViewModel()), new Function1() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit suitabilityReportAdapter_delegate$lambda$3$lambda$2;
                suitabilityReportAdapter_delegate$lambda$3$lambda$2 = ThematicsRecapFragment.suitabilityReportAdapter_delegate$lambda$3$lambda$2(ThematicsRecapFragment.this, (PortfolioRecommendationsExAnteSuitabilityReportEntity) obj);
                return suitabilityReportAdapter_delegate$lambda$3$lambda$2;
            }
        }, new ThematicsRecapFragment$suitabilityReportAdapter$2$3(thematicsRecapFragment.getMViewModel()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit suitabilityReportAdapter_delegate$lambda$3$lambda$2(ThematicsRecapFragment thematicsRecapFragment, PortfolioRecommendationsExAnteSuitabilityReportEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FragmentActivity activity = thematicsRecapFragment.getActivity();
        if (activity != null) {
            if (!PermissionUtils.INSTANCE.canWriteExternalStorage(activity)) {
                PermissionUtils.INSTANCE.requestPermissionWriteExternalStorage(activity, thematicsRecapFragment.requestPermissionLauncher);
            } else {
                thematicsRecapFragment.getMViewModel().getSuitabilityReportPdf(it.getDocumentId());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenThematicsRecapStepBinding inflate = ScreenThematicsRecapStepBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setBinding(inflate);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initUI();
        ThematicsRecapFragment thematicsRecapFragment = this;
        attachViewHoldersCollectors(LifecycleOwnerKt.getLifecycleScope(thematicsRecapFragment), CollectionsKt.listOf((Object[]) new StateFlow[]{getMViewModel().getHeaderModelStateFlow(), getMViewModel().getSuitabilityErrorModelStateFlow(), getMViewModel().getAssetBreakdownModelStateFlow(), getMViewModel().getComponentsBreakdownModelStateFlow(), getMViewModel().getPerformanceModelStateFlow(), getMViewModel().getSupportModelStateFlow()}));
        attachUICollectors(LifecycleOwnerKt.getLifecycleScope(thematicsRecapFragment));
        getViewLifecycleOwner();
    }

    private final void initUI() {
        getBinding().recyclerView.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[]{this.mAdapter, getSuitabilityReportAdapter()}));
        ButtonSimple buttonSimple = getBinding().confirm;
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17383getThematicsPagePortfolioRecapCtaConfirmJxLJQgU(), new MfSParam[0]), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThematicsRecapFragment.initUI$lambda$5$lambda$4(ThematicsRecapFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$5$lambda$4(ThematicsRecapFragment thematicsRecapFragment, View view) {
        if (thematicsRecapFragment.getMViewModel().getSuitabilityCheckboxFlow().getValue().booleanValue()) {
            thematicsRecapFragment.getMViewModel().confirmModel();
            return;
        }
        RecyclerView recyclerView = thematicsRecapFragment.getBinding().recyclerView;
        Intrinsics.checkNotNull(thematicsRecapFragment.getBinding().recyclerView.getAdapter(), "null cannot be cast to non-null type androidx.recyclerview.widget.ConcatAdapter");
        recyclerView.smoothScrollToPosition(((ConcatAdapter) r1).getGlobalSize() - 1);
    }

    private final void attachUICollectors(LifecycleCoroutineScope lifecycleCoroutineScope) {
        LifecycleCoroutineScope lifecycleCoroutineScope2 = lifecycleCoroutineScope;
        BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope2, null, null, new ThematicsRecapFragment$attachUICollectors$1(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope2, null, null, new ThematicsRecapFragment$attachUICollectors$2(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope2, null, null, new ThematicsRecapFragment$attachUICollectors$3(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope2, null, null, new ThematicsRecapFragment$attachUICollectors$4(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope2, null, null, new ThematicsRecapFragment$attachUICollectors$5(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope2, null, null, new ThematicsRecapFragment$attachUICollectors$6(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope2, null, null, new ThematicsRecapFragment$attachUICollectors$7(this, null), 3, null);
    }

    private final void attachViewHoldersCollectors(LifecycleCoroutineScope lifecycleCoroutineScope, List<? extends StateFlow<? extends AbsThematicsRecapViewHolderModel>> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, null, null, new ThematicsRecapFragment$attachViewHoldersCollectors$1$1(this, (StateFlow) it.next(), null), 3, null);
        }
    }

    @Override // com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapDelegate
    public FragmentManager getViewFragmentManager() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        return childFragmentManager;
    }

    @Override // com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapDelegate
    public View.OnClickListener getOnClickBreakdownDetail() {
        return this.onClickBreakdownDetail;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClickBreakdownDetail$lambda$7(ThematicsRecapFragment thematicsRecapFragment, View view) {
        thematicsRecapFragment.getThematicFlowViewModel().dispatch(ThematicsAction.ShowBreakdownDetails.INSTANCE);
    }

    @Override // com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapDelegate
    public View.OnClickListener getOnClickExpectationReturnsDetail() {
        return this.onClickExpectationReturnsDetail;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClickExpectationReturnsDetail$lambda$8(ThematicsRecapFragment thematicsRecapFragment, View view) {
        thematicsRecapFragment.getThematicFlowViewModel().dispatch(ThematicsAction.ShowExpectedDetails.INSTANCE);
    }

    @Override // com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapDelegate
    public View.OnClickListener getOnClickPastPerformanceDetail() {
        return this.onClickPastPerformanceDetail;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClickPastPerformanceDetail$lambda$9(ThematicsRecapFragment thematicsRecapFragment, View view) {
        thematicsRecapFragment.getThematicFlowViewModel().dispatch(ThematicsAction.ShowPastPerfDetails.INSTANCE);
    }

    @Override // com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapDelegate
    public View.OnClickListener getOnClickSupport() {
        return this.onClickSupport;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClickSupport$lambda$10(ThematicsRecapFragment thematicsRecapFragment, View view) {
        AppRouter.navigateTo$default(thematicsRecapFragment.getMAppRouter(), thematicsRecapFragment.getContext(), new AppRoute.ModalRouteContactUs(null, null, null, false, 15, null), false, 4, null);
    }
}
