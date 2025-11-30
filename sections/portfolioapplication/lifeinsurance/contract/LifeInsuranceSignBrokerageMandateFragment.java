package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenLifeInsuranceSignBrokerageMandateBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.OTPInputGroup;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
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

/* compiled from: LifeInsuranceSignBrokerageMandateFragment.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u001b\u0010\u0005\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceSignBrokerageMandateFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceSignBrokerageMandateViewModel;", "<init>", "()V", "viewModel", "getViewModel", "()Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceSignBrokerageMandateViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "binding", "Lcom/moneyfarm/databinding/ScreenLifeInsuranceSignBrokerageMandateBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceSignBrokerageMandateFragment extends AbsLifeInsuranceStepFragment<LifeInsuranceSignBrokerageMandateViewModel> {
    public static final int $stable = 8;
    private ScreenLifeInsuranceSignBrokerageMandateBinding binding;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public LifeInsuranceSignBrokerageMandateFragment() {
        final LifeInsuranceSignBrokerageMandateFragment lifeInsuranceSignBrokerageMandateFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<LifeInsuranceSignBrokerageMandateViewModel>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final LifeInsuranceSignBrokerageMandateViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(LifeInsuranceSignBrokerageMandateViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    public LifeInsuranceSignBrokerageMandateViewModel getViewModel() {
        return (LifeInsuranceSignBrokerageMandateViewModel) this.viewModel.getValue();
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    protected String getToolbarTitle() {
        return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14151getLifeInsuranceBreadcrumbsContractTitleJxLJQgU(), new MfSParam[0]);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenLifeInsuranceSignBrokerageMandateBinding inflate = ScreenLifeInsuranceSignBrokerageMandateBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        NestedScrollView root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ScreenLifeInsuranceSignBrokerageMandateBinding screenLifeInsuranceSignBrokerageMandateBinding = this.binding;
        if (screenLifeInsuranceSignBrokerageMandateBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceSignBrokerageMandateBinding = null;
        }
        screenLifeInsuranceSignBrokerageMandateBinding.title.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14281getLifeInsuranceOnboardingPageSignBrokerageMandateTitleJxLJQgU(), new MfSParam[0]));
        ScreenLifeInsuranceSignBrokerageMandateBinding screenLifeInsuranceSignBrokerageMandateBinding2 = this.binding;
        if (screenLifeInsuranceSignBrokerageMandateBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceSignBrokerageMandateBinding2 = null;
        }
        MarkdownView markdownView = screenLifeInsuranceSignBrokerageMandateBinding2.markdown;
        String m14280x148e33c6 = MfSSmithersKey.INSTANCE.m14280x148e33c6();
        MfSParam[] mfSParamArr = new MfSParam[1];
        MfSParam.Key.PhoneNumber phoneNumber = MfSParam.Key.PhoneNumber.INSTANCE;
        String userPhoneNumber = getViewModel().getUserPhoneNumber();
        if (userPhoneNumber == null) {
            userPhoneNumber = "";
        }
        mfSParamArr[0] = new MfSParam(phoneNumber, userPhoneNumber);
        MarkdownView.setText$default(markdownView, isNotAttached.m4toTextrcJrKQc(m14280x148e33c6, mfSParamArr), null, null, 6, null);
        MarkdownView.setTextColorRes$default(markdownView, Integer.valueOf(R.color.TextParagraphRegular), null, 2, null);
        ScreenLifeInsuranceSignBrokerageMandateBinding screenLifeInsuranceSignBrokerageMandateBinding3 = this.binding;
        if (screenLifeInsuranceSignBrokerageMandateBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceSignBrokerageMandateBinding3 = null;
        }
        ButtonSimple buttonSimple = screenLifeInsuranceSignBrokerageMandateBinding3.cta;
        buttonSimple.setStyle(ButtonSimple.Style.Primary.INSTANCE);
        ButtonSimple.setText$default(buttonSimple, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LifeInsuranceSignBrokerageMandateFragment.onViewCreated$lambda$2$lambda$1(LifeInsuranceSignBrokerageMandateFragment.this, view2);
            }
        });
        ScreenLifeInsuranceSignBrokerageMandateBinding screenLifeInsuranceSignBrokerageMandateBinding4 = this.binding;
        if (screenLifeInsuranceSignBrokerageMandateBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceSignBrokerageMandateBinding4 = null;
        }
        OTPInputGroup oTPInputGroup = screenLifeInsuranceSignBrokerageMandateBinding4.otpGroup;
        LifeInsuranceSignBrokerageMandateViewModel.OTPGroupState value = getViewModel().getOtpGroupState().getValue();
        oTPInputGroup.setPassword(value.getPassword());
        oTPInputGroup.setOtp(value.getOtp());
        oTPInputGroup.setOnPasswordChanged(new Function1() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$6$lambda$3;
                onViewCreated$lambda$6$lambda$3 = LifeInsuranceSignBrokerageMandateFragment.onViewCreated$lambda$6$lambda$3(LifeInsuranceSignBrokerageMandateFragment.this, (String) obj);
                return onViewCreated$lambda$6$lambda$3;
            }
        });
        oTPInputGroup.setOnOtpChanged(new Function1() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$6$lambda$4;
                onViewCreated$lambda$6$lambda$4 = LifeInsuranceSignBrokerageMandateFragment.onViewCreated$lambda$6$lambda$4(LifeInsuranceSignBrokerageMandateFragment.this, (String) obj);
                return onViewCreated$lambda$6$lambda$4;
            }
        });
        oTPInputGroup.setOnRequestOtpClick(new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onViewCreated$lambda$6$lambda$5;
                onViewCreated$lambda$6$lambda$5 = LifeInsuranceSignBrokerageMandateFragment.onViewCreated$lambda$6$lambda$5(LifeInsuranceSignBrokerageMandateFragment.this);
                return onViewCreated$lambda$6$lambda$5;
            }
        });
        ScreenLifeInsuranceSignBrokerageMandateBinding screenLifeInsuranceSignBrokerageMandateBinding5 = this.binding;
        if (screenLifeInsuranceSignBrokerageMandateBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceSignBrokerageMandateBinding5 = null;
        }
        NotificationView notificationView = screenLifeInsuranceSignBrokerageMandateBinding5.notification;
        NotificationView.setStyle$default(notificationView, NotificationType.Error.INSTANCE, false, false, 6, null);
        notificationView.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13921getGenericPlaceholderApiFailureSaveAlertErrorMessageJxLJQgU(), new MfSParam[0]));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new LifeInsuranceSignBrokerageMandateFragment$onViewCreated$5(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new LifeInsuranceSignBrokerageMandateFragment$onViewCreated$6(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), null, null, new LifeInsuranceSignBrokerageMandateFragment$onViewCreated$7(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2$lambda$1(LifeInsuranceSignBrokerageMandateFragment lifeInsuranceSignBrokerageMandateFragment, View view) {
        String id;
        LifeInsuranceEntity currentLifeInsuranceEntity = lifeInsuranceSignBrokerageMandateFragment.getParentViewModel().getCurrentLifeInsuranceEntity();
        if (currentLifeInsuranceEntity == null || (id = currentLifeInsuranceEntity.getId()) == null) {
            return;
        }
        lifeInsuranceSignBrokerageMandateFragment.getViewModel().signMandate(id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6$lambda$3(LifeInsuranceSignBrokerageMandateFragment lifeInsuranceSignBrokerageMandateFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        lifeInsuranceSignBrokerageMandateFragment.getViewModel().setPassword(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6$lambda$4(LifeInsuranceSignBrokerageMandateFragment lifeInsuranceSignBrokerageMandateFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        lifeInsuranceSignBrokerageMandateFragment.getViewModel().setOtp(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6$lambda$5(LifeInsuranceSignBrokerageMandateFragment lifeInsuranceSignBrokerageMandateFragment) {
        lifeInsuranceSignBrokerageMandateFragment.getViewModel().requestOtp();
        return Unit.INSTANCE;
    }
}
