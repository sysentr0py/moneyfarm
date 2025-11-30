package com.moneyfarm.sections.newproductintro.lifeinsurance;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.databinding.FragmentLifeInsuranceBranchDetailsBinding;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.newproductintro.AbsProductIntroFragment;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranch;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail;
import com.moneyfarm.ui.adapter.PageHeaderAdapter;
import com.moneyfarm.ui.segment.SegmentView;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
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
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: LifeInsuranceBranchDetailFragment.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010 \u001a\u00020\u001eH\u0016J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceBranchDetailFragment;", "Lcom/moneyfarm/sections/newproductintro/AbsProductIntroFragment;", "<init>", "()V", "headerAdapter", "Lcom/moneyfarm/ui/adapter/PageHeaderAdapter;", "detailAdapter", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceBranchDetailAdapter;", "viewModel", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceBranchDetailViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceBranchDetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "initialLifeInsuranceBranch", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranch;", "getInitialLifeInsuranceBranch", "()Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranch;", "initialLifeInsuranceBranch$delegate", "binding", "Lcom/moneyfarm/databinding/FragmentLifeInsuranceBranchDetailsBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onDestroyView", "renderUIModel", "uiModel", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceBranchDetailFragment extends AbsProductIntroFragment {
    public static final int $stable = 8;
    private FragmentLifeInsuranceBranchDetailsBinding binding;

    /* renamed from: initialLifeInsuranceBranch$delegate, reason: from kotlin metadata */
    private final Lazy initialLifeInsuranceBranch;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;
    private final PageHeaderAdapter headerAdapter = new PageHeaderAdapter();
    private final LifeInsuranceBranchDetailAdapter detailAdapter = new LifeInsuranceBranchDetailAdapter(getAppRouter(), new Function1() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Unit detailAdapter$lambda$0;
            detailAdapter$lambda$0 = LifeInsuranceBranchDetailFragment.detailAdapter$lambda$0(LifeInsuranceBranchDetailFragment.this, (LifeInsuranceLine.MultiBranch) obj);
            return detailAdapter$lambda$0;
        }
    }, new Function1() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailFragment$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Unit detailAdapter$lambda$1;
            detailAdapter$lambda$1 = LifeInsuranceBranchDetailFragment.detailAdapter$lambda$1(LifeInsuranceBranchDetailFragment.this, (LifeInsuranceBranch) obj);
            return detailAdapter$lambda$1;
        }
    });

    public LifeInsuranceBranchDetailFragment() {
        final LifeInsuranceBranchDetailFragment lifeInsuranceBranchDetailFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$2;
                viewModel_delegate$lambda$2 = LifeInsuranceBranchDetailFragment.viewModel_delegate$lambda$2(LifeInsuranceBranchDetailFragment.this);
                return viewModel_delegate$lambda$2;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<LifeInsuranceBranchDetailViewModel>() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final LifeInsuranceBranchDetailViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(LifeInsuranceBranchDetailViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.initialLifeInsuranceBranch = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LifeInsuranceBranch initialLifeInsuranceBranch_delegate$lambda$3;
                initialLifeInsuranceBranch_delegate$lambda$3 = LifeInsuranceBranchDetailFragment.initialLifeInsuranceBranch_delegate$lambda$3(LifeInsuranceBranchDetailFragment.this);
                return initialLifeInsuranceBranch_delegate$lambda$3;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit detailAdapter$lambda$0(LifeInsuranceBranchDetailFragment lifeInsuranceBranchDetailFragment, LifeInsuranceLine.MultiBranch it) {
        Intrinsics.checkNotNullParameter(it, "it");
        lifeInsuranceBranchDetailFragment.getViewModel().selectMultiBranchLine(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit detailAdapter$lambda$1(LifeInsuranceBranchDetailFragment lifeInsuranceBranchDetailFragment, LifeInsuranceBranch it) {
        Intrinsics.checkNotNullParameter(it, "it");
        lifeInsuranceBranchDetailFragment.getViewModel().selectBranch(it);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.newproductintro.AbsProductIntroFragment
    public LifeInsuranceBranchDetailViewModel getViewModel() {
        return (LifeInsuranceBranchDetailViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$2(LifeInsuranceBranchDetailFragment lifeInsuranceBranchDetailFragment) {
        Intrinsics.checkNotNull(lifeInsuranceBranchDetailFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.newproductintro.ProductIntroRoute>");
        return ParametersHolderKt.parametersOf(lifeInsuranceBranchDetailFragment);
    }

    private final LifeInsuranceBranch getInitialLifeInsuranceBranch() {
        return (LifeInsuranceBranch) this.initialLifeInsuranceBranch.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifeInsuranceBranch initialLifeInsuranceBranch_delegate$lambda$3(LifeInsuranceBranchDetailFragment lifeInsuranceBranchDetailFragment) {
        Object obj;
        Bundle arguments = lifeInsuranceBranchDetailFragment.getArguments();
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentLifeInsuranceBranchDetailsBinding inflate = FragmentLifeInsuranceBranchDetailsBinding.inflate(inflater, container, false);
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

    @Override // com.moneyfarm.sections.newproductintro.AbsProductIntroFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setToolbarTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16256getProductDetailLifeInsuranceBranchesTitleJxLJQgU(), new MfSParam[0]));
        Toolbar navigationFlowToolbar = getNavigationFlowToolbar();
        if (navigationFlowToolbar != null) {
            navigationFlowToolbar.setBackgroundResource(R.drawable.toolbar_bg_borderless);
        }
        if (getViewModel().getUiModelFlow().getValue() == null) {
            getViewModel().selectBranch(getInitialLifeInsuranceBranch());
        }
        LifeInsuranceBranchDetail.Companion companion = LifeInsuranceBranchDetail.INSTANCE;
        FragmentLifeInsuranceBranchDetailsBinding fragmentLifeInsuranceBranchDetailsBinding = this.binding;
        if (fragmentLifeInsuranceBranchDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentLifeInsuranceBranchDetailsBinding = null;
        }
        SegmentView segmentView = fragmentLifeInsuranceBranchDetailsBinding.segmentView;
        Intrinsics.checkNotNullExpressionValue(segmentView, "segmentView");
        companion.setupSegmentView(segmentView, new Function1() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$4;
                onViewCreated$lambda$4 = LifeInsuranceBranchDetailFragment.onViewCreated$lambda$4(LifeInsuranceBranchDetailFragment.this, (LifeInsuranceBranch) obj);
                return onViewCreated$lambda$4;
            }
        });
        FragmentLifeInsuranceBranchDetailsBinding fragmentLifeInsuranceBranchDetailsBinding2 = this.binding;
        if (fragmentLifeInsuranceBranchDetailsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentLifeInsuranceBranchDetailsBinding2 = null;
        }
        RecyclerView recyclerView = fragmentLifeInsuranceBranchDetailsBinding2.recyclerView;
        recyclerView.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[]{this.headerAdapter, this.detailAdapter}));
        recyclerView.addItemDecoration(new ViewUtils.SpaceItemDecoration(16, 1));
        recyclerView.setItemAnimator(null);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new LifeInsuranceBranchDetailFragment$onViewCreated$3(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4(LifeInsuranceBranchDetailFragment lifeInsuranceBranchDetailFragment, LifeInsuranceBranch it) {
        Intrinsics.checkNotNullParameter(it, "it");
        lifeInsuranceBranchDetailFragment.getViewModel().selectBranch(it);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Toolbar navigationFlowToolbar = getNavigationFlowToolbar();
        if (navigationFlowToolbar != null) {
            navigationFlowToolbar.setBackgroundResource(R.drawable.toolbar_bg);
        }
        super.onDestroyView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderUIModel(LifeInsuranceBranchDetail uiModel) {
        FragmentLifeInsuranceBranchDetailsBinding fragmentLifeInsuranceBranchDetailsBinding = this.binding;
        if (fragmentLifeInsuranceBranchDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentLifeInsuranceBranchDetailsBinding = null;
        }
        fragmentLifeInsuranceBranchDetailsBinding.segmentView.setSelectedIndexValue(uiModel.getSegmentIndex());
        this.headerAdapter.setModel(uiModel.getHeader());
        this.detailAdapter.submitList(uiModel.getSections());
    }
}
