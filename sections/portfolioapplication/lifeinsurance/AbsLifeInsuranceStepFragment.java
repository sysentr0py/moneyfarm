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
import com.moneyfarm.databinding.ScreenLifeInsuranceContactUsSectionBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.views.AbsNavigationFlowFragment;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import defpackage.isNotAttached;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.Flow;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: AbsLifeInsuranceStepFragment.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u001f*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u001fB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\f\u0010\u001d\u001a\u00020\u0015*\u00020\u001eH\u0004R\u001b\u0010\u0007\u001a\u00020\b8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0012\u0010\r\u001a\u00028\u0000X¤\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0011X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepFragment;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute;", "<init>", "()V", "parentViewModel", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel;", "getParentViewModel", "()Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel;", "parentViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "getViewModel", "()Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "onViewCreated", "", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "handleSideEffect", "sideEffect", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect;", "setup", "Lcom/moneyfarm/databinding/ScreenLifeInsuranceContactUsSectionBinding;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsLifeInsuranceStepFragment<T extends AbsLifeInsuranceStepViewModel> extends AbsNavigationFlowFragment<LifeInsurancePortfolioApplicationRoute> {

    /* renamed from: parentViewModel$delegate, reason: from kotlin metadata */
    private final Lazy parentViewModel;
    protected static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    protected abstract String getToolbarTitle();

    protected abstract T getViewModel();

    public AbsLifeInsuranceStepFragment() {
        final AbsLifeInsuranceStepFragment<T> absLifeInsuranceStepFragment = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.parentViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<LifeInsurancePortfolioApplicationViewModel>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment$special$$inlined$activityViewModel$default$2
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

    /* JADX INFO: Access modifiers changed from: protected */
    public final LifeInsurancePortfolioApplicationViewModel getParentViewModel() {
        return (LifeInsurancePortfolioApplicationViewModel) this.parentViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Flow<AbsLifeInsuranceStepViewModel.SideEffect> commonSideEffectFlow;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setToolbarTitle(getToolbarTitle());
        T viewModel = getViewModel();
        if (viewModel == null || (commonSideEffectFlow = viewModel.getCommonSideEffectFlow()) == null) {
            return;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new AbsLifeInsuranceStepFragment$onViewCreated$1$1(this, commonSideEffectFlow, null), 3, null);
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
            goToRoute(goToRoute.getRoute(), goToRoute.getRoute().getPopBackStack() ? new AbsLifeInsuranceStepFragment$handleSideEffect$1(LifeInsuranceNavUtils.INSTANCE) : null);
        } else if (sideEffect instanceof AbsLifeInsuranceStepViewModel.SideEffect.PortfolioApplicationEntityChange) {
            getParentViewModel().receiveUpdatedPortfolioApplication(((AbsLifeInsuranceStepViewModel.SideEffect.PortfolioApplicationEntityChange) sideEffect).getEntity());
        } else {
            if (!(sideEffect instanceof AbsLifeInsuranceStepViewModel.SideEffect.GoToError)) {
                throw new NoWhenBranchMatchedException();
            }
            getParentViewModel().goToError(((AbsLifeInsuranceStepViewModel.SideEffect.GoToError) sideEffect).getError());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setup(ScreenLifeInsuranceContactUsSectionBinding screenLifeInsuranceContactUsSectionBinding) {
        Intrinsics.checkNotNullParameter(screenLifeInsuranceContactUsSectionBinding, "<this>");
        screenLifeInsuranceContactUsSectionBinding.caption.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14156getLifeInsuranceOnboardingContactUsLabelJxLJQgU(), new MfSParam[0]));
        LinkSimple linkSimple = screenLifeInsuranceContactUsSectionBinding.supportCta;
        linkSimple.setStyle(LinkStyle.Small);
        linkSimple.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14155getLifeInsuranceOnboardingContactUsCtaJxLJQgU(), new MfSParam[0]));
        linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbsLifeInsuranceStepFragment.setup$lambda$2$lambda$1(AbsLifeInsuranceStepFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$2$lambda$1(AbsLifeInsuranceStepFragment absLifeInsuranceStepFragment, View view) {
        AppRouter.navigateTo$default(absLifeInsuranceStepFragment.getAppRouter(), view.getContext(), new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.LifeInsurance, null, null, false, 14, null), false, 4, null);
    }

    /* compiled from: AbsLifeInsuranceStepFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0084\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepFragment$Companion;", "", "<init>", "()V", "setupCheckbox", "", "Lcom/moneyfarm/ui/CellFormItemSelectionDetailed;", "label", "", "onClickListener", "Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    protected static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void setupCheckbox(CellFormItemSelectionDetailed cellFormItemSelectionDetailed, String label, View.OnClickListener onClickListener) {
            Intrinsics.checkNotNullParameter(cellFormItemSelectionDetailed, "<this>");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
            cellFormItemSelectionDetailed.setText(label);
            CellFormItem.collapseBottomIfEmpty$default(cellFormItemSelectionDetailed, true, false, false, 6, null);
            cellFormItemSelectionDetailed.collapseTopIfEmpty(true);
            DSExtensionsKt.setTextStyle(cellFormItemSelectionDetailed.getTextView(), Integer.valueOf(R.style.Body1));
            cellFormItemSelectionDetailed.setOnClickListener(onClickListener);
        }
    }
}
