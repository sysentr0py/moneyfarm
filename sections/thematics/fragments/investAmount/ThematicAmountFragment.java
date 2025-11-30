package com.moneyfarm.sections.thematics.fragments.investAmount;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenThematicsAmountStepBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.sections.thematics.flow.ThematicsAction;
import com.moneyfarm.sections.thematics.fragments.AbsThematicsFragment;
import com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountViewModel;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.InputNumericField;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ThematicAmountFragment.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001fH\u0002J\u0019\u0010\"\u001a\u00020\u001b2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0002\u0010%J\u0018\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020$H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010#\u001a\u00020$H\u0002R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountFragment;", "Lcom/moneyfarm/sections/thematics/fragments/AbsThematicsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "binding", "Lcom/moneyfarm/databinding/ScreenThematicsAmountStepBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenThematicsAmountStepBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenThematicsAmountStepBinding;)V", "mViewModel", "Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel;", "getMViewModel", "()Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "setButtonEnabled", "enable", "", "setInputError", "error", "setAmountHint", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "(Ljava/lang/Double;)V", "setAlertText", "state", "Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState;", "amountToNotDilute", "formatAmount", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicAmountFragment extends AbsThematicsFragment {
    public static final int $stable = 8;
    public ScreenThematicsAmountStepBinding binding;

    /* renamed from: mViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mViewModel;

    public ThematicAmountFragment() {
        final ThematicAmountFragment thematicAmountFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.mViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ThematicAmountViewModel>() { // from class: com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ThematicAmountViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ThematicAmountViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    public final ScreenThematicsAmountStepBinding getBinding() {
        ScreenThematicsAmountStepBinding screenThematicsAmountStepBinding = this.binding;
        if (screenThematicsAmountStepBinding != null) {
            return screenThematicsAmountStepBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(ScreenThematicsAmountStepBinding screenThematicsAmountStepBinding) {
        Intrinsics.checkNotNullParameter(screenThematicsAmountStepBinding, "<set-?>");
        this.binding = screenThematicsAmountStepBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ThematicAmountViewModel getMViewModel() {
        return (ThematicAmountViewModel) this.mViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenThematicsAmountStepBinding inflate = ScreenThematicsAmountStepBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setBinding(inflate);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setToolbarTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17376getThematicsPageAddFundsTitleJxLJQgU(), new MfSParam[0]));
        setButtonEnabled(false);
        ScreenThematicsAmountStepBinding binding = getBinding();
        HeaderSimpleMarkdown headerSimpleMarkdown = binding.header;
        HeaderBaseMarkdown.setTitle$default(headerSimpleMarkdown, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17369getThematicsPageAddFundsHeaderTitleJxLJQgU(), new MfSParam[0]), 0, 2, null);
        Intrinsics.checkNotNull(headerSimpleMarkdown);
        setupMargins(headerSimpleMarkdown);
        binding.amountLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17370getThematicsPageAddFundsLabelContributionJxLJQgU(), new MfSParam[0]));
        InputNumericField.withDecimals$default(binding.inputAmount, false, null, 2, null);
        NotificationView.setStyle$default(binding.alert, NotificationType.Info.INSTANCE, false, false, 6, null);
        ButtonSimple buttonSimple = binding.navigate;
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17367getThematicsPageAddFundsCtaNextJxLJQgU(), new MfSParam[0]), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ThematicAmountFragment.onViewCreated$lambda$3$lambda$2$lambda$1(ThematicAmountFragment.this, view2);
            }
        });
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ThematicAmountFragment$onViewCreated$2(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new ThematicAmountFragment$onViewCreated$3(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3$lambda$2$lambda$1(ThematicAmountFragment thematicAmountFragment, View view) {
        thematicAmountFragment.getMViewModel().trackPromisedAmountEvent();
        thematicAmountFragment.getThematicFlowViewModel().dispatch(new ThematicsAction.ConfirmAmount(thematicAmountFragment.getMViewModel().getAmount()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setButtonEnabled(boolean enable) {
        getBinding().navigate.setEnabled(enable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInputError(boolean error) {
        int i;
        if (error) {
            i = R.color.InterfaceFeedbackNegativeStrong;
        } else {
            i = R.color.TextParagraphLight;
        }
        getBinding().inputAmount.setError(error);
        TextView textView = getBinding().amountHint;
        Resources resources = getResources();
        Context context = getContext();
        textView.setTextColor(resources.getColor(i, context != null ? context.getTheme() : null));
    }

    static /* synthetic */ void setAmountHint$default(ThematicAmountFragment thematicAmountFragment, Double d, int i, Object obj) {
        if ((i & 1) != 0) {
            d = null;
        }
        thematicAmountFragment.setAmountHint(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAmountHint(Double amount) {
        if (amount != null) {
            amount.doubleValue();
            TextView amountHint = getBinding().amountHint;
            Intrinsics.checkNotNullExpressionValue(amountHint, "amountHint");
            amountHint.setVisibility(0);
            getBinding().amountHint.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17371getThematicsPageAddFundsLabelRequiredAmountJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, formatAmount(amount.doubleValue()))));
            return;
        }
        TextView amountHint2 = getBinding().amountHint;
        Intrinsics.checkNotNullExpressionValue(amountHint2, "amountHint");
        amountHint2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAlertText(final ThematicAmountViewModel.UIState state, double amountToNotDilute) {
        String m12700smithersCeaDx_A;
        if (state instanceof ThematicAmountViewModel.UIState.MarketValueOverThreshold) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17365getThematicsPageAddFundsAlertAboveThresholdJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, amountToNotDilute, false, false, (String) null, false, 28, (Object) null)));
        } else {
            if (!(state instanceof ThematicAmountViewModel.UIState.MarketValueUnderThreshold)) {
                throw new NoWhenBranchMatchedException();
            }
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17366getThematicsPageAddFundsAlertBelowThresholdJxLJQgU(), new MfSParam[0]);
        }
        NotificationView notificationView = getBinding().alert;
        notificationView.setText(m12700smithersCeaDx_A);
        notificationView.setCTA(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17357getThematicsActionsLearnMoreJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThematicAmountFragment.setAlertText$lambda$9$lambda$8(ThematicAmountViewModel.UIState.this, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAlertText$lambda$9$lambda$8(ThematicAmountViewModel.UIState uIState, ThematicAmountFragment thematicAmountFragment, View view) {
        BottomSheetContent style;
        if (uIState instanceof ThematicAmountViewModel.UIState.MarketValueOverThreshold) {
            Context context = thematicAmountFragment.getBinding().alert.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            style = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("information-circle"), null, 2, null).setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17373getThematicsPageAddFundsModalAboveThresholdTitleJxLJQgU(), new MfSParam[0])).setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17372getThematicsPageAddFundsModalAboveThresholdMarkdownJxLJQgU(), new MfSParam[0])).setStyle(BottomSheetContent.Style.Info);
        } else {
            if (!(uIState instanceof ThematicAmountViewModel.UIState.MarketValueUnderThreshold)) {
                throw new NoWhenBranchMatchedException();
            }
            Context context2 = thematicAmountFragment.getBinding().alert.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            style = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context2), HugeIcons.INSTANCE.getIcon("information-circle"), null, 2, null).setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17375getThematicsPageAddFundsModalBelowThresholdTitleJxLJQgU(), new MfSParam[0])).setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17374getThematicsPageAddFundsModalBelowThresholdMarkdownJxLJQgU(), new MfSParam[0])).setStyle(BottomSheetContent.Style.Info);
        }
        BottomSheetContent bottomSheetContent = style;
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(thematicAmountFragment), bottomSheetContent, null, 2, null);
        BottomSheetContent.setButton$default(bottomSheetContent, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    private final String formatAmount(double amount) {
        double d = 1000;
        return MfStringUtils.formatAmountBig$default(MfStringUtils.INSTANCE, d * Math.ceil(amount / d), false, null, null, 14, null);
    }
}
