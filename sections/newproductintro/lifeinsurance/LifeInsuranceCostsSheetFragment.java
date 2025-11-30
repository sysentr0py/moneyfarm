package com.moneyfarm.sections.newproductintro.lifeinsurance;

import android.content.ComponentCallbacks;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.databinding.FragmentLifeInsuranceCostsSheetBinding;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.views.AbsNavigationFlowBottomSheetFragment;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranch;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail;
import com.moneyfarm.ui.StickyCTAs;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: LifeInsuranceCostsSheetFragment.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0019\u001a\u00020\u001aH\u0016J$\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u001a\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0016\u0010&\u001a\u00020$2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceCostsSheetFragment;", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowBottomSheetFragment;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute$LifeInsuranceCostsSheet;", "<init>", "()V", "initialLifeInsuranceBranch", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranch;", "getInitialLifeInsuranceBranch", "()Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranch;", "initialLifeInsuranceBranch$delegate", "Lkotlin/Lazy;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "appRouter$delegate", "viewModel", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceCostsViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceCostsViewModel;", "viewModel$delegate", "detailAdapter", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceBranchDetailAdapter;", "binding", "Lcom/moneyfarm/databinding/FragmentLifeInsuranceCostsSheetBinding;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "renderUIModel", "uiModel", "", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceCostsSheetFragment extends AbsNavigationFlowBottomSheetFragment<ProductIntroRoute.LifeInsuranceCostsSheet> {
    public static final int $stable = 8;

    /* renamed from: appRouter$delegate, reason: from kotlin metadata */
    private final Lazy appRouter;
    private FragmentLifeInsuranceCostsSheetBinding binding;
    private final LifeInsuranceBranchDetailAdapter detailAdapter;

    /* renamed from: initialLifeInsuranceBranch$delegate, reason: from kotlin metadata */
    private final Lazy initialLifeInsuranceBranch = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceCostsSheetFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            LifeInsuranceBranch initialLifeInsuranceBranch_delegate$lambda$0;
            initialLifeInsuranceBranch_delegate$lambda$0 = LifeInsuranceCostsSheetFragment.initialLifeInsuranceBranch_delegate$lambda$0(LifeInsuranceCostsSheetFragment.this);
            return initialLifeInsuranceBranch_delegate$lambda$0;
        }
    });

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    public LifeInsuranceCostsSheetFragment() {
        final LifeInsuranceCostsSheetFragment lifeInsuranceCostsSheetFragment = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.appRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceCostsSheetFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = lifeInsuranceCostsSheetFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier, objArr);
            }
        });
        final LifeInsuranceCostsSheetFragment lifeInsuranceCostsSheetFragment2 = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceCostsSheetFragment$special$$inlined$viewModel$default$1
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
        this.viewModel = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<LifeInsuranceCostsViewModel>() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceCostsSheetFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceCostsViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final LifeInsuranceCostsViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(LifeInsuranceCostsViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.detailAdapter = new LifeInsuranceBranchDetailAdapter(getAppRouter(), new Function1() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceCostsSheetFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit detailAdapter$lambda$1;
                detailAdapter$lambda$1 = LifeInsuranceCostsSheetFragment.detailAdapter$lambda$1(LifeInsuranceCostsSheetFragment.this, (LifeInsuranceLine.MultiBranch) obj);
                return detailAdapter$lambda$1;
            }
        }, new Function1() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceCostsSheetFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit detailAdapter$lambda$2;
                detailAdapter$lambda$2 = LifeInsuranceCostsSheetFragment.detailAdapter$lambda$2(LifeInsuranceCostsSheetFragment.this, (LifeInsuranceBranch) obj);
                return detailAdapter$lambda$2;
            }
        });
    }

    private final LifeInsuranceBranch getInitialLifeInsuranceBranch() {
        return (LifeInsuranceBranch) this.initialLifeInsuranceBranch.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifeInsuranceBranch initialLifeInsuranceBranch_delegate$lambda$0(LifeInsuranceCostsSheetFragment lifeInsuranceCostsSheetFragment) {
        Object obj;
        Bundle arguments = lifeInsuranceCostsSheetFragment.getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                obj = arguments.getSerializable(ProductIntroRoute.LIFE_INSURANCE_BRANCH, LifeInsuranceBranch.class);
            } else {
                Object serializable = arguments.getSerializable(ProductIntroRoute.LIFE_INSURANCE_BRANCH);
                if (!(serializable instanceof LifeInsuranceBranch)) {
                    serializable = null;
                }
                obj = (Serializable) ((LifeInsuranceBranch) serializable);
            }
            LifeInsuranceBranch lifeInsuranceBranch = (LifeInsuranceBranch) obj;
            if (lifeInsuranceBranch != null) {
                return lifeInsuranceBranch;
            }
        }
        throw new IllegalStateException("Extra not found");
    }

    private final AppRouter getAppRouter() {
        return (AppRouter) this.appRouter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LifeInsuranceCostsViewModel getViewModel() {
        return (LifeInsuranceCostsViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit detailAdapter$lambda$1(LifeInsuranceCostsSheetFragment lifeInsuranceCostsSheetFragment, LifeInsuranceLine.MultiBranch it) {
        Intrinsics.checkNotNullParameter(it, "it");
        lifeInsuranceCostsSheetFragment.getViewModel().selectMultiBranchLine(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit detailAdapter$lambda$2(LifeInsuranceCostsSheetFragment lifeInsuranceCostsSheetFragment, LifeInsuranceBranch it) {
        Intrinsics.checkNotNullParameter(it, "it");
        lifeInsuranceCostsSheetFragment.getViewModel().selectBranch(it);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentLifeInsuranceCostsSheetBinding inflate = FragmentLifeInsuranceCostsSheetBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (getViewModel().getUiModelFlow().getValue() == null) {
            getViewModel().selectBranch(getInitialLifeInsuranceBranch());
        }
        FragmentLifeInsuranceCostsSheetBinding fragmentLifeInsuranceCostsSheetBinding = this.binding;
        if (fragmentLifeInsuranceCostsSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentLifeInsuranceCostsSheetBinding = null;
        }
        RecyclerView recyclerView = fragmentLifeInsuranceCostsSheetBinding.recyclerView;
        recyclerView.setAdapter(this.detailAdapter);
        recyclerView.addItemDecoration(new ViewUtils.SpaceItemDecoration(16, 1));
        recyclerView.setItemAnimator(null);
        FragmentLifeInsuranceCostsSheetBinding fragmentLifeInsuranceCostsSheetBinding2 = this.binding;
        if (fragmentLifeInsuranceCostsSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentLifeInsuranceCostsSheetBinding2 = null;
        }
        StickyCTAs.setupComponent$default(fragmentLifeInsuranceCostsSheetBinding2.stickyCTAs, null, new StickyCTAs.StickyCtaModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13771getFeesTableCtaManagedPortfoliosJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceCostsSheetFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LifeInsuranceCostsSheetFragment.this.dismiss();
            }
        }), null, 5, null);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new LifeInsuranceCostsSheetFragment$onViewCreated$3(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderUIModel(List<? extends LifeInsuranceBranchDetail.Section> uiModel) {
        this.detailAdapter.submitList(uiModel);
    }
}
