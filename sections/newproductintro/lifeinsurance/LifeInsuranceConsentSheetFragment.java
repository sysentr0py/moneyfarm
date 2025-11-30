package com.moneyfarm.sections.newproductintro.lifeinsurance;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.ViewUtilsKt;
import com.moneyfarm.databinding.FragmentLifeInsuranceConsentItemBinding;
import com.moneyfarm.databinding.FragmentLifeInsuranceConsentSheetBinding;
import com.moneyfarm.databinding.FragmentLifeInsuranceConsentSheetContentBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.views.AbsNavigationFlowBottomSheetFragment;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import com.moneyfarm.ui.FullScreenErrorState;
import defpackage.isNotAttached;
import io.sentry.protocol.Device;
import io.sentry.rrweb.RRWebVideoEvent;
import io.supercharge.shimmerlayout.ShimmerLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: LifeInsuranceConsentSheetFragment.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0016J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0016\u0010\u001d\u001a\u00020\u00192\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002R!\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceConsentSheetFragment;", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowBottomSheetFragment;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute$LifeInsuranceConsent;", "<init>", "()V", "viewModel", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceConsentViewModel;", "getViewModel$annotations", "getViewModel", "()Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceConsentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/FragmentLifeInsuranceConsentSheetBinding;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onCreateDialog", "Landroid/app/Dialog;", "renderUiModel", Device.JsonKeys.MODEL, "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceConsentViewModel$UIModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceConsentSheetFragment extends AbsNavigationFlowBottomSheetFragment<ProductIntroRoute.LifeInsuranceConsent> {
    private FragmentLifeInsuranceConsentSheetBinding binding;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    private static /* synthetic */ void getViewModel$annotations() {
    }

    public LifeInsuranceConsentSheetFragment() {
        final LifeInsuranceConsentSheetFragment lifeInsuranceConsentSheetFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentSheetFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = LifeInsuranceConsentSheetFragment.viewModel_delegate$lambda$0(LifeInsuranceConsentSheetFragment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentSheetFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<LifeInsuranceConsentViewModel>() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentSheetFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final LifeInsuranceConsentViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(LifeInsuranceConsentViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LifeInsuranceConsentViewModel getViewModel() {
        return (LifeInsuranceConsentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(LifeInsuranceConsentSheetFragment lifeInsuranceConsentSheetFragment) {
        Bundle arguments = lifeInsuranceConsentSheetFragment.getArguments();
        Intrinsics.checkNotNull(lifeInsuranceConsentSheetFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.newproductintro.ProductIntroRoute>");
        return ParametersHolderKt.parametersOf(arguments, lifeInsuranceConsentSheetFragment);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentLifeInsuranceConsentSheetBinding inflate = FragmentLifeInsuranceConsentSheetBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        ConstraintLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding = this.binding;
        if (fragmentLifeInsuranceConsentSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentLifeInsuranceConsentSheetBinding = null;
        }
        ShimmerLayout root = fragmentLifeInsuranceConsentSheetBinding.skeleton.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewUtilsKt.applyShimmerEffect(root);
        FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding2 = this.binding;
        if (fragmentLifeInsuranceConsentSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentLifeInsuranceConsentSheetBinding2 = null;
        }
        FragmentLifeInsuranceConsentSheetContentBinding fragmentLifeInsuranceConsentSheetContentBinding = fragmentLifeInsuranceConsentSheetBinding2.content;
        fragmentLifeInsuranceConsentSheetContentBinding.title.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16328x708cd4c4(), new MfSParam[0]));
        FragmentLifeInsuranceConsentItemBinding fragmentLifeInsuranceConsentItemBinding = fragmentLifeInsuranceConsentSheetContentBinding.digitalSellingConsent;
        fragmentLifeInsuranceConsentItemBinding.title.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16324xf0ab5e50(), new MfSParam[0]));
        fragmentLifeInsuranceConsentItemBinding.description.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16323x7de83ca9(), new MfSParam[0]));
        Companion companion = Companion;
        CellFormItemSelectionDetailed checkbox = fragmentLifeInsuranceConsentItemBinding.checkbox;
        Intrinsics.checkNotNullExpressionValue(checkbox, "checkbox");
        companion.setup(checkbox, new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentSheetFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LifeInsuranceConsentSheetFragment.onViewCreated$lambda$6$lambda$2$lambda$1(LifeInsuranceConsentSheetFragment.this, view2);
            }
        });
        FragmentLifeInsuranceConsentItemBinding fragmentLifeInsuranceConsentItemBinding2 = fragmentLifeInsuranceConsentSheetContentBinding.documentationTransmissionConsent;
        fragmentLifeInsuranceConsentItemBinding2.title.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16327x7d1b0b96(), new MfSParam[0]));
        fragmentLifeInsuranceConsentItemBinding2.description.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16326xedcacea3(), new MfSParam[0]));
        CellFormItemSelectionDetailed checkbox2 = fragmentLifeInsuranceConsentItemBinding2.checkbox;
        Intrinsics.checkNotNullExpressionValue(checkbox2, "checkbox");
        companion.setup(checkbox2, new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentSheetFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LifeInsuranceConsentSheetFragment.onViewCreated$lambda$6$lambda$4$lambda$3(LifeInsuranceConsentSheetFragment.this, view2);
            }
        });
        fragmentLifeInsuranceConsentSheetContentBinding.footerLabel.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16325xd15c7d91(), new MfSParam[0]));
        NotificationView notificationView = fragmentLifeInsuranceConsentSheetContentBinding.notification;
        NotificationView.setStyle$default(notificationView, NotificationType.Error.INSTANCE, false, false, 6, null);
        notificationView.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16321xeb4edd87(), new MfSParam[0]));
        FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding3 = this.binding;
        if (fragmentLifeInsuranceConsentSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentLifeInsuranceConsentSheetBinding3 = null;
        }
        fragmentLifeInsuranceConsentSheetBinding3.error.getRoot().onRetry(new Function0() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentSheetFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onViewCreated$lambda$7;
                onViewCreated$lambda$7 = LifeInsuranceConsentSheetFragment.onViewCreated$lambda$7(LifeInsuranceConsentSheetFragment.this);
                return onViewCreated$lambda$7;
            }
        });
        LifeInsuranceConsentSheetFragment lifeInsuranceConsentSheetFragment = this;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifeInsuranceConsentSheetFragment), null, null, new LifeInsuranceConsentSheetFragment$onViewCreated$3(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifeInsuranceConsentSheetFragment), null, null, new LifeInsuranceConsentSheetFragment$onViewCreated$4(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifeInsuranceConsentSheetFragment), null, null, new LifeInsuranceConsentSheetFragment$onViewCreated$5(this, null), 3, null);
        FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding4 = this.binding;
        if (fragmentLifeInsuranceConsentSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentLifeInsuranceConsentSheetBinding4 = null;
        }
        ButtonSimple buttonSimple = fragmentLifeInsuranceConsentSheetBinding4.secondaryCta;
        buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentSheetFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LifeInsuranceConsentSheetFragment.this.dismiss();
            }
        });
        ButtonSimple.setText$default(buttonSimple, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13897getGenericCtaCancelJxLJQgU(), new MfSParam[0]), false, 2, null);
        FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding5 = this.binding;
        if (fragmentLifeInsuranceConsentSheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentLifeInsuranceConsentSheetBinding5 = null;
        }
        ButtonSimple buttonSimple2 = fragmentLifeInsuranceConsentSheetBinding5.primaryCta;
        buttonSimple2.setStyle(ButtonSimple.Style.Primary.INSTANCE);
        buttonSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentSheetFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LifeInsuranceConsentSheetFragment.onViewCreated$lambda$11$lambda$10(LifeInsuranceConsentSheetFragment.this, view2);
            }
        });
        ButtonSimple.setText$default(buttonSimple2, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]), false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$6$lambda$2$lambda$1(LifeInsuranceConsentSheetFragment lifeInsuranceConsentSheetFragment, View view) {
        lifeInsuranceConsentSheetFragment.getViewModel().toggleDigitalSellingConsent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$6$lambda$4$lambda$3(LifeInsuranceConsentSheetFragment lifeInsuranceConsentSheetFragment, View view) {
        lifeInsuranceConsentSheetFragment.getViewModel().toggleDocumentationTransmissionConsent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7(LifeInsuranceConsentSheetFragment lifeInsuranceConsentSheetFragment) {
        lifeInsuranceConsentSheetFragment.getViewModel().reloadData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$11$lambda$10(LifeInsuranceConsentSheetFragment lifeInsuranceConsentSheetFragment, View view) {
        LifeInsuranceConsentViewModel viewModel = lifeInsuranceConsentSheetFragment.getViewModel();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        viewModel.createInsurance(context);
    }

    @Override // com.moneyfarm.ds.components.MfBottomSheetFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        BottomSheetDialog bottomSheetDialog = onCreateDialog instanceof BottomSheetDialog ? (BottomSheetDialog) onCreateDialog : null;
        if (bottomSheetDialog != null) {
            isNotAttached.disableCollapsedState(bottomSheetDialog);
        }
        return onCreateDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderUiModel(LiveDataResult<LifeInsuranceConsentViewModel.UIModel> model) {
        FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding = null;
        if ((model instanceof LiveDataResult.ErrorException) || (model instanceof LiveDataResult.Failure)) {
            FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding2 = this.binding;
            if (fragmentLifeInsuranceConsentSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentLifeInsuranceConsentSheetBinding2 = null;
            }
            ShimmerLayout root = fragmentLifeInsuranceConsentSheetBinding2.skeleton.getRoot();
            Intrinsics.checkNotNull(root);
            root.setVisibility(8);
            root.stopShimmerAnimation();
            FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding3 = this.binding;
            if (fragmentLifeInsuranceConsentSheetBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentLifeInsuranceConsentSheetBinding3 = null;
            }
            LinearLayout root2 = fragmentLifeInsuranceConsentSheetBinding3.content.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            root2.setVisibility(8);
            FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding4 = this.binding;
            if (fragmentLifeInsuranceConsentSheetBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentLifeInsuranceConsentSheetBinding4 = null;
            }
            FullScreenErrorState root3 = fragmentLifeInsuranceConsentSheetBinding4.error.getRoot();
            Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
            root3.setVisibility(0);
            FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding5 = this.binding;
            if (fragmentLifeInsuranceConsentSheetBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentLifeInsuranceConsentSheetBinding5 = null;
            }
            ButtonSimple secondaryCta = fragmentLifeInsuranceConsentSheetBinding5.secondaryCta;
            Intrinsics.checkNotNullExpressionValue(secondaryCta, "secondaryCta");
            secondaryCta.setVisibility(8);
            FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding6 = this.binding;
            if (fragmentLifeInsuranceConsentSheetBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentLifeInsuranceConsentSheetBinding = fragmentLifeInsuranceConsentSheetBinding6;
            }
            ButtonSimple primaryCta = fragmentLifeInsuranceConsentSheetBinding.primaryCta;
            Intrinsics.checkNotNullExpressionValue(primaryCta, "primaryCta");
            primaryCta.setVisibility(8);
            return;
        }
        if (model instanceof LiveDataResult.Loading) {
            FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding7 = this.binding;
            if (fragmentLifeInsuranceConsentSheetBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentLifeInsuranceConsentSheetBinding7 = null;
            }
            ShimmerLayout root4 = fragmentLifeInsuranceConsentSheetBinding7.skeleton.getRoot();
            root4.startShimmerAnimation();
            Intrinsics.checkNotNull(root4);
            root4.setVisibility(0);
            FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding8 = this.binding;
            if (fragmentLifeInsuranceConsentSheetBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentLifeInsuranceConsentSheetBinding8 = null;
            }
            FragmentLifeInsuranceConsentSheetContentBinding fragmentLifeInsuranceConsentSheetContentBinding = fragmentLifeInsuranceConsentSheetBinding8.content;
            FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding9 = this.binding;
            if (fragmentLifeInsuranceConsentSheetBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentLifeInsuranceConsentSheetBinding9 = null;
            }
            fragmentLifeInsuranceConsentSheetBinding9.primaryCta.setEnabled(false);
            LinearLayout root5 = fragmentLifeInsuranceConsentSheetContentBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root5, "getRoot(...)");
            root5.setVisibility(8);
            FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding10 = this.binding;
            if (fragmentLifeInsuranceConsentSheetBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentLifeInsuranceConsentSheetBinding10 = null;
            }
            FullScreenErrorState root6 = fragmentLifeInsuranceConsentSheetBinding10.error.getRoot();
            Intrinsics.checkNotNullExpressionValue(root6, "getRoot(...)");
            root6.setVisibility(8);
            FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding11 = this.binding;
            if (fragmentLifeInsuranceConsentSheetBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentLifeInsuranceConsentSheetBinding11 = null;
            }
            ButtonSimple secondaryCta2 = fragmentLifeInsuranceConsentSheetBinding11.secondaryCta;
            Intrinsics.checkNotNullExpressionValue(secondaryCta2, "secondaryCta");
            secondaryCta2.setVisibility(0);
            FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding12 = this.binding;
            if (fragmentLifeInsuranceConsentSheetBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentLifeInsuranceConsentSheetBinding = fragmentLifeInsuranceConsentSheetBinding12;
            }
            ButtonSimple primaryCta2 = fragmentLifeInsuranceConsentSheetBinding.primaryCta;
            Intrinsics.checkNotNullExpressionValue(primaryCta2, "primaryCta");
            primaryCta2.setVisibility(0);
            return;
        }
        if (!(model instanceof LiveDataResult.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding13 = this.binding;
        if (fragmentLifeInsuranceConsentSheetBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentLifeInsuranceConsentSheetBinding13 = null;
        }
        ShimmerLayout root7 = fragmentLifeInsuranceConsentSheetBinding13.skeleton.getRoot();
        Intrinsics.checkNotNull(root7);
        root7.setVisibility(8);
        root7.stopShimmerAnimation();
        FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding14 = this.binding;
        if (fragmentLifeInsuranceConsentSheetBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentLifeInsuranceConsentSheetBinding14 = null;
        }
        FragmentLifeInsuranceConsentSheetContentBinding fragmentLifeInsuranceConsentSheetContentBinding2 = fragmentLifeInsuranceConsentSheetBinding14.content;
        LifeInsuranceConsentViewModel.UIModel uIModel = (LifeInsuranceConsentViewModel.UIModel) ((LiveDataResult.Success) model).getData();
        CellFormItemSelectionDetailed.showCheckbox$default(fragmentLifeInsuranceConsentSheetContentBinding2.digitalSellingConsent.checkbox, uIModel.getDigitalSellingConsent(), false, 2, null);
        CellFormItemSelectionDetailed.showCheckbox$default(fragmentLifeInsuranceConsentSheetContentBinding2.documentationTransmissionConsent.checkbox, uIModel.getDocumentationTransmissionConsent(), false, 2, null);
        FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding15 = this.binding;
        if (fragmentLifeInsuranceConsentSheetBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentLifeInsuranceConsentSheetBinding15 = null;
        }
        fragmentLifeInsuranceConsentSheetBinding15.primaryCta.setEnabled(uIModel.getAllChecked());
        LinearLayout root8 = fragmentLifeInsuranceConsentSheetContentBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root8, "getRoot(...)");
        root8.setVisibility(0);
        FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding16 = this.binding;
        if (fragmentLifeInsuranceConsentSheetBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentLifeInsuranceConsentSheetBinding16 = null;
        }
        LinearLayout root9 = fragmentLifeInsuranceConsentSheetBinding16.content.getRoot();
        Intrinsics.checkNotNullExpressionValue(root9, "getRoot(...)");
        root9.setVisibility(0);
        FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding17 = this.binding;
        if (fragmentLifeInsuranceConsentSheetBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentLifeInsuranceConsentSheetBinding17 = null;
        }
        FullScreenErrorState root10 = fragmentLifeInsuranceConsentSheetBinding17.error.getRoot();
        Intrinsics.checkNotNullExpressionValue(root10, "getRoot(...)");
        root10.setVisibility(8);
        FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding18 = this.binding;
        if (fragmentLifeInsuranceConsentSheetBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentLifeInsuranceConsentSheetBinding18 = null;
        }
        ButtonSimple secondaryCta3 = fragmentLifeInsuranceConsentSheetBinding18.secondaryCta;
        Intrinsics.checkNotNullExpressionValue(secondaryCta3, "secondaryCta");
        secondaryCta3.setVisibility(0);
        FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding19 = this.binding;
        if (fragmentLifeInsuranceConsentSheetBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentLifeInsuranceConsentSheetBinding = fragmentLifeInsuranceConsentSheetBinding19;
        }
        ButtonSimple primaryCta3 = fragmentLifeInsuranceConsentSheetBinding.primaryCta;
        Intrinsics.checkNotNullExpressionValue(primaryCta3, "primaryCta");
        primaryCta3.setVisibility(0);
    }

    /* compiled from: LifeInsuranceConsentSheetFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceConsentSheetFragment$Companion;", "", "<init>", "()V", "setup", "", "Lcom/moneyfarm/ui/CellFormItemSelectionDetailed;", "onClickListener", "Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void setup(CellFormItemSelectionDetailed cellFormItemSelectionDetailed, View.OnClickListener onClickListener) {
            Intrinsics.checkNotNullParameter(cellFormItemSelectionDetailed, "<this>");
            Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
            cellFormItemSelectionDetailed.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16322x6fc78dd8(), new MfSParam[0]));
            CellFormItem.collapseBottomIfEmpty$default(cellFormItemSelectionDetailed, true, false, false, 6, null);
            cellFormItemSelectionDetailed.collapseTopIfEmpty(true);
            DSExtensionsKt.setTextStyle(cellFormItemSelectionDetailed.getTextView(), Integer.valueOf(R.style.Body1));
            cellFormItemSelectionDetailed.setOnClickListener(onClickListener);
        }
    }
}
