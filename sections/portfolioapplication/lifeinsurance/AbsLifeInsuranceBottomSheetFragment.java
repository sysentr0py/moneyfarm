package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.navigation.views.AbsNavigationFlowBottomSheetFragment;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.Flow;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: AbsLifeInsuranceBottomSheetFragment.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u0000*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0014R\u001b\u0010\u0007\u001a\u00020\b8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0012\u0010\r\u001a\u00028\u0000X¤\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceBottomSheetFragment;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowBottomSheetFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute;", "<init>", "()V", "parentViewModel", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel;", "getParentViewModel", "()Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel;", "parentViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "getViewModel", "()Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "onViewCreated", "", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "handleSideEffect", "sideEffect", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsLifeInsuranceBottomSheetFragment<T extends AbsLifeInsuranceStepViewModel> extends AbsNavigationFlowBottomSheetFragment<LifeInsurancePortfolioApplicationRoute> {
    public static final int $stable = 8;

    /* renamed from: parentViewModel$delegate, reason: from kotlin metadata */
    private final Lazy parentViewModel;

    protected abstract T getViewModel();

    public AbsLifeInsuranceBottomSheetFragment() {
        final AbsLifeInsuranceBottomSheetFragment<T> absLifeInsuranceBottomSheetFragment = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceBottomSheetFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.parentViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<LifeInsurancePortfolioApplicationViewModel>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceBottomSheetFragment$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final LifeInsurancePortfolioApplicationViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(LifeInsurancePortfolioApplicationViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    protected final LifeInsurancePortfolioApplicationViewModel getParentViewModel() {
        return (LifeInsurancePortfolioApplicationViewModel) this.parentViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Flow<AbsLifeInsuranceStepViewModel.SideEffect> commonSideEffectFlow;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        T viewModel = getViewModel();
        if (viewModel == null || (commonSideEffectFlow = viewModel.getCommonSideEffectFlow()) == null) {
            return;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new AbsLifeInsuranceBottomSheetFragment$onViewCreated$1$1(this, commonSideEffectFlow, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void handleSideEffect(AbsLifeInsuranceStepViewModel.SideEffect sideEffect) {
        Intrinsics.checkNotNullParameter(sideEffect, "sideEffect");
        if (Intrinsics.areEqual(sideEffect, AbsLifeInsuranceStepViewModel.SideEffect.ReloadParentFlow.INSTANCE)) {
            getParentViewModel().reloadLifeInsurance();
            return;
        }
        if (sideEffect instanceof AbsLifeInsuranceStepViewModel.SideEffect.LifeInsuranceEntityChange) {
            getParentViewModel().receiveUpdatedLifeInsuranceEntity(((AbsLifeInsuranceStepViewModel.SideEffect.LifeInsuranceEntityChange) sideEffect).getEntity());
            return;
        }
        if (sideEffect instanceof AbsLifeInsuranceStepViewModel.SideEffect.GoToRoute) {
            AbsLifeInsuranceStepViewModel.SideEffect.GoToRoute goToRoute = (AbsLifeInsuranceStepViewModel.SideEffect.GoToRoute) sideEffect;
            goToRoute(goToRoute.getRoute(), goToRoute.getRoute().getPopBackStack() ? new AbsLifeInsuranceBottomSheetFragment$handleSideEffect$1(LifeInsuranceNavUtils.INSTANCE) : null);
        } else if (sideEffect instanceof AbsLifeInsuranceStepViewModel.SideEffect.PortfolioApplicationEntityChange) {
            getParentViewModel().receiveUpdatedPortfolioApplication(((AbsLifeInsuranceStepViewModel.SideEffect.PortfolioApplicationEntityChange) sideEffect).getEntity());
        } else {
            if (!(sideEffect instanceof AbsLifeInsuranceStepViewModel.SideEffect.GoToError)) {
                throw new NoWhenBranchMatchedException();
            }
            getParentViewModel().goToError(((AbsLifeInsuranceStepViewModel.SideEffect.GoToError) sideEffect).getError());
        }
    }
}
