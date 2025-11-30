package com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.databinding.ScreenLifeInsurancePortfolioPreviewBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: LifeInsurancePortfolioPreviewFragment.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020$H\u0016R\u001b\u0010\u0005\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u000b0\u000b0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel;", "<init>", "()V", "viewModel", "getViewModel", "()Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "binding", "Lcom/moneyfarm/databinding/ScreenLifeInsurancePortfolioPreviewBinding;", "requestPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "adapter", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewAdapter;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "updateUi", "uiModel", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsurancePortfolioPreviewFragment extends AbsLifeInsuranceStepFragment<LifeInsurancePortfolioPreviewViewModel> {
    public static final int $stable = 8;
    private final LifeInsurancePortfolioPreviewAdapter adapter;
    private ScreenLifeInsurancePortfolioPreviewBinding binding;
    private final ActivityResultLauncher<String> requestPermissionLauncher;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public LifeInsurancePortfolioPreviewFragment() {
        final LifeInsurancePortfolioPreviewFragment lifeInsurancePortfolioPreviewFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = LifeInsurancePortfolioPreviewFragment.viewModel_delegate$lambda$0(LifeInsurancePortfolioPreviewFragment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<LifeInsurancePortfolioPreviewViewModel>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final LifeInsurancePortfolioPreviewViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(LifeInsurancePortfolioPreviewViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewFragment$$ExternalSyntheticLambda4
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                LifeInsurancePortfolioPreviewFragment.requestPermissionLauncher$lambda$1(LifeInsurancePortfolioPreviewFragment.this, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionLauncher = registerForActivityResult;
        this.adapter = new LifeInsurancePortfolioPreviewAdapter(new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit adapter$lambda$2;
                adapter$lambda$2 = LifeInsurancePortfolioPreviewFragment.adapter$lambda$2(LifeInsurancePortfolioPreviewFragment.this);
                return adapter$lambda$2;
            }
        }, new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit adapter$lambda$3;
                adapter$lambda$3 = LifeInsurancePortfolioPreviewFragment.adapter$lambda$3(LifeInsurancePortfolioPreviewFragment.this);
                return adapter$lambda$3;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    public LifeInsurancePortfolioPreviewViewModel getViewModel() {
        return (LifeInsurancePortfolioPreviewViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(LifeInsurancePortfolioPreviewFragment lifeInsurancePortfolioPreviewFragment) {
        return ParametersHolderKt.parametersOf(lifeInsurancePortfolioPreviewFragment.getArguments());
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    protected String getToolbarTitle() {
        return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14247getLifeInsuranceOnboardingPagePortfolioPreviewTitleJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissionLauncher$lambda$1(LifeInsurancePortfolioPreviewFragment lifeInsurancePortfolioPreviewFragment, Boolean isGranted) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        if (isGranted.booleanValue()) {
            lifeInsurancePortfolioPreviewFragment.getViewModel().downloadProposal();
            return;
        }
        FragmentActivity activity = lifeInsurancePortfolioPreviewFragment.getActivity();
        if (activity != null) {
            PermissionUtils.INSTANCE.showRationaleForWriteExternalStorage(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit adapter$lambda$2(LifeInsurancePortfolioPreviewFragment lifeInsurancePortfolioPreviewFragment) {
        FragmentActivity activity = lifeInsurancePortfolioPreviewFragment.getActivity();
        if (activity == null) {
            return Unit.INSTANCE;
        }
        if (PermissionUtils.INSTANCE.canWriteExternalStorage(activity)) {
            lifeInsurancePortfolioPreviewFragment.getViewModel().downloadProposal();
        } else {
            PermissionUtils.INSTANCE.requestPermissionWriteExternalStorage(activity, lifeInsurancePortfolioPreviewFragment.requestPermissionLauncher);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit adapter$lambda$3(LifeInsurancePortfolioPreviewFragment lifeInsurancePortfolioPreviewFragment) {
        AppRouter.navigateTo$default(lifeInsurancePortfolioPreviewFragment.getAppRouter(), lifeInsurancePortfolioPreviewFragment.getContext(), new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.LifeInsurance, null, null, false, 14, null), false, 4, null);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenLifeInsurancePortfolioPreviewBinding inflate = ScreenLifeInsurancePortfolioPreviewBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ScreenLifeInsurancePortfolioPreviewBinding screenLifeInsurancePortfolioPreviewBinding = null;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new LifeInsurancePortfolioPreviewFragment$onCreateView$1(this, null), 3, null);
        ScreenLifeInsurancePortfolioPreviewBinding screenLifeInsurancePortfolioPreviewBinding2 = this.binding;
        if (screenLifeInsurancePortfolioPreviewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenLifeInsurancePortfolioPreviewBinding = screenLifeInsurancePortfolioPreviewBinding2;
        }
        LinearLayout root = screenLifeInsurancePortfolioPreviewBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ScreenLifeInsurancePortfolioPreviewBinding screenLifeInsurancePortfolioPreviewBinding = this.binding;
        if (screenLifeInsurancePortfolioPreviewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsurancePortfolioPreviewBinding = null;
        }
        final InfoBar infoBar = screenLifeInsurancePortfolioPreviewBinding.infoBar;
        infoBar.setMode(new InfoBar.Mode.Clickable(HugeIcons.INSTANCE.getIcon("information-circle"), new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LifeInsurancePortfolioPreviewFragment.onViewCreated$lambda$8$lambda$7(InfoBar.this, this, view2);
            }
        }));
        infoBar.setStyle(InfoBar.Style.FEATURE_SECONDARY);
        ScreenLifeInsurancePortfolioPreviewBinding screenLifeInsurancePortfolioPreviewBinding2 = this.binding;
        if (screenLifeInsurancePortfolioPreviewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsurancePortfolioPreviewBinding2 = null;
        }
        NotificationView notificationView = screenLifeInsurancePortfolioPreviewBinding2.errorNotification;
        NotificationView.setStyle$default(notificationView, NotificationType.Error.INSTANCE, false, false, 6, null);
        notificationView.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13921getGenericPlaceholderApiFailureSaveAlertErrorMessageJxLJQgU(), new MfSParam[0]));
        ScreenLifeInsurancePortfolioPreviewBinding screenLifeInsurancePortfolioPreviewBinding3 = this.binding;
        if (screenLifeInsurancePortfolioPreviewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsurancePortfolioPreviewBinding3 = null;
        }
        ButtonSimple buttonSimple = screenLifeInsurancePortfolioPreviewBinding3.cta;
        ButtonSimple.setText$default(buttonSimple, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14231getLifeInsuranceOnboardingPagePortfolioPreviewCtaJxLJQgU(), new MfSParam[0]), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LifeInsurancePortfolioPreviewFragment.onViewCreated$lambda$11$lambda$10(LifeInsurancePortfolioPreviewFragment.this, view2);
            }
        });
        ScreenLifeInsurancePortfolioPreviewBinding screenLifeInsurancePortfolioPreviewBinding4 = this.binding;
        if (screenLifeInsurancePortfolioPreviewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsurancePortfolioPreviewBinding4 = null;
        }
        RecyclerView recyclerView = screenLifeInsurancePortfolioPreviewBinding4.recyclerView;
        ViewUtils.Companion companion = ViewUtils.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.addItemDecoration(companion.getDividerItemDecoration(context, R.drawable.divider_transparent_8dp, true));
        ScreenLifeInsurancePortfolioPreviewBinding screenLifeInsurancePortfolioPreviewBinding5 = this.binding;
        if (screenLifeInsurancePortfolioPreviewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsurancePortfolioPreviewBinding5 = null;
        }
        screenLifeInsurancePortfolioPreviewBinding5.recyclerView.setAdapter(this.adapter);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new LifeInsurancePortfolioPreviewFragment$onViewCreated$4(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new LifeInsurancePortfolioPreviewFragment$onViewCreated$5(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new LifeInsurancePortfolioPreviewFragment$onViewCreated$6(this, view, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$8$lambda$7(InfoBar infoBar, LifeInsurancePortfolioPreviewFragment lifeInsurancePortfolioPreviewFragment, View view) {
        Context context = infoBar.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("information-circle"), null, 2, null).setHeader(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14234x2765bf81(), new MfSParam[0])).setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14233x3bbad832(), new MfSParam[0]));
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog();
        FragmentManager childFragmentManager = lifeInsurancePortfolioPreviewFragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(bottomSheetDialog.showEmpty(childFragmentManager), text, null, 2, null);
        BottomSheetContent.setButton$default(text, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$11$lambda$10(LifeInsurancePortfolioPreviewFragment lifeInsurancePortfolioPreviewFragment, View view) {
        lifeInsurancePortfolioPreviewFragment.getViewModel().acceptProposal();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateUi(LifeInsurancePortfolioPreviewViewModel.UiModel uiModel) {
        boolean z;
        Integer daysLeft = uiModel.getDaysLeft();
        ScreenLifeInsurancePortfolioPreviewBinding screenLifeInsurancePortfolioPreviewBinding = this.binding;
        if (screenLifeInsurancePortfolioPreviewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsurancePortfolioPreviewBinding = null;
        }
        InfoBar infoBar = screenLifeInsurancePortfolioPreviewBinding.infoBar;
        Intrinsics.checkNotNull(infoBar);
        InfoBar infoBar2 = infoBar;
        if (daysLeft != null) {
            z = true;
            if (daysLeft.intValue() >= 1) {
                infoBar.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14232getLifeInsuranceOnboardingPagePortfolioPreviewDaysLeftJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Days.INSTANCE, daysLeft.intValue())));
                infoBar2.setVisibility(z ? 0 : 8);
                this.adapter.submitList(uiModel.getEntries());
            }
        }
        z = false;
        infoBar2.setVisibility(z ? 0 : 8);
        this.adapter.submitList(uiModel.getEntries());
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }
}
