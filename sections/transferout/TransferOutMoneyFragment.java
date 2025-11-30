package com.moneyfarm.sections.transferout;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenTransferOutMoneyBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.navigation.NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$1;
import com.moneyfarm.navigation.NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2;
import com.moneyfarm.navigation.NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3;
import com.moneyfarm.navigation.NavGraphViewModelKt$navGraphViewModel$2;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.navigation.views.AbsNavigationFlowFragment;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.sections.transferout.TransferOutRoute;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputAmount;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.InputNumericField;
import io.sentry.rrweb.RRWebVideoEvent;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: TransferOutMoneyFragment.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J$\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0006\u0010#\u001a\u00020\u0018J\u0006\u0010$\u001a\u00020\u0018J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010(\u001a\u00020\u00182\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020+H\u0002J\u0006\u0010,\u001a\u00020\u0018J\u000e\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020+J\b\u0010/\u001a\u000200H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u00061"}, d2 = {"Lcom/moneyfarm/sections/transferout/TransferOutMoneyFragment;", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowFragment;", "Lcom/moneyfarm/sections/transferout/TransferOutRoute;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/ScreenTransferOutMoneyBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenTransferOutMoneyBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenTransferOutMoneyBinding;)V", "viewModel", "Lcom/moneyfarm/sections/transferout/TransferOutMoneyViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/transferout/TransferOutMoneyViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "args", "Lcom/moneyfarm/sections/transferout/TransferOutMoneyFragmentArgs;", "getArgs", "()Lcom/moneyfarm/sections/transferout/TransferOutMoneyFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "view", "setUI", "setObserver", "setAvailableCashColor", "canBeCashSelected", "", "enableButton", "showUnsettledAvailableCashAlert", "unsettledCashAvailable", "", "setAction", "setAvailableAmount", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TransferOutMoneyFragment extends AbsNavigationFlowFragment<TransferOutRoute> {
    public static final int $stable = 8;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    private final NavArgsLazy args;
    public ScreenTransferOutMoneyBinding binding;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public TransferOutMoneyFragment() {
        final TransferOutMoneyFragment transferOutMoneyFragment = this;
        int i = R.id.transfer_out_nav;
        if (!(transferOutMoneyFragment instanceof NavigationFlow)) {
            throw new IllegalStateException("The Fragment must implement NavigationFlow<R>".toString());
        }
        final NavGraphViewModelKt$navGraphViewModel$2 navGraphViewModelKt$navGraphViewModel$2 = new NavGraphViewModelKt$navGraphViewModel$2(transferOutMoneyFragment, null);
        Lazy lazy = LazyKt.lazy(new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$1(transferOutMoneyFragment, i));
        final NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2 navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2 = new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2(lazy);
        final NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3 navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3 = new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3(lazy);
        final Qualifier qualifier = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<TransferOutMoneyViewModel>() { // from class: com.moneyfarm.sections.transferout.TransferOutMoneyFragment$special$$inlined$navGraphViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.transferout.TransferOutMoneyViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final TransferOutMoneyViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function0 = navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2;
                Function0 function02 = navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3;
                Function0 function03 = navGraphViewModelKt$navGraphViewModel$2;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function0.invoke()).getViewModelStore();
                if (function02 == null || (defaultViewModelCreationExtras = (CreationExtras) function02.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(TransferOutMoneyViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function03, 4, null);
            }
        });
        this.args = new NavArgsLazy(Reflection.getOrCreateKotlinClass(TransferOutMoneyFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.transferout.TransferOutMoneyFragment$special$$inlined$navArgs$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Bundle invoke() {
                Bundle arguments = Fragment.this.getArguments();
                if (arguments != null) {
                    return arguments;
                }
                throw new IllegalStateException("Fragment " + Fragment.this + " has null arguments");
            }
        });
    }

    public final ScreenTransferOutMoneyBinding getBinding() {
        ScreenTransferOutMoneyBinding screenTransferOutMoneyBinding = this.binding;
        if (screenTransferOutMoneyBinding != null) {
            return screenTransferOutMoneyBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(ScreenTransferOutMoneyBinding screenTransferOutMoneyBinding) {
        Intrinsics.checkNotNullParameter(screenTransferOutMoneyBinding, "<set-?>");
        this.binding = screenTransferOutMoneyBinding;
    }

    private final TransferOutMoneyViewModel getViewModel() {
        return (TransferOutMoneyViewModel) this.viewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TransferOutMoneyFragmentArgs getArgs() {
        return (TransferOutMoneyFragmentArgs) this.args.getValue();
    }

    @Override // com.moneyfarm.navigation.views.AbsNavigationFlowFragment, com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TransferOutMoneyViewModel viewModel = getViewModel();
        String portfolioId = getArgs().getPortfolioId();
        Intrinsics.checkNotNullExpressionValue(portfolioId, "getPortfolioId(...)");
        viewModel.setPortfolioId(portfolioId);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenTransferOutMoneyBinding inflate = ScreenTransferOutMoneyBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setBinding(inflate);
        LinearLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return onInflateView(root);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setToolbarTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17563getTransferToWithdrawTitleJxLJQgU(), new MfSParam[0]));
        getViewModel().availableCash();
        setUI();
        setObserver();
        setAction();
    }

    public final void setUI() {
        ScreenTransferOutMoneyBinding binding = getBinding();
        HeaderSimple.setCaption$default(binding.header, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17556getTransferToWithdrawDescriptionJxLJQgU(), new MfSParam[0]), 0, 2, null);
        HeaderSimple headerSimple = binding.header;
        int i = R.dimen.CommonMargin16;
        int i2 = R.dimen.CommonMargin16;
        headerSimple.setPaddingRes(Integer.valueOf(i), Integer.valueOf(R.dimen.CommonMargin24), Integer.valueOf(i2), Integer.valueOf(R.dimen.CommonMargin24));
        CellFormItemInputAmount cellFormItemInputAmount = binding.amountInputValue;
        cellFormItemInputAmount.setInput(InputNumericField.InputFieldSpec.Amount.INSTANCE);
        cellFormItemInputAmount.setEditorActionNext(null);
        cellFormItemInputAmount.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17554getTransferToWithdrawAmountHintJxLJQgU(), new MfSParam[0]));
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputAmount, true, false, false, 6, null);
        ButtonSimple.setText$default(binding.transferButton, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17555getTransferToWithdrawButtonTitleJxLJQgU(), new MfSParam[0]), false, 2, null);
        enableButton(false);
        NotificationView notificationView = binding.availableAlert;
        NotificationView.setStyle$default(notificationView, NotificationType.Info.INSTANCE, false, false, 2, null);
        notificationView.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17552getTransferToWithdrawAlertNoAvailableTransferJxLJQgU(), new MfSParam[0]));
        Intrinsics.checkNotNull(notificationView);
        notificationView.setVisibility(8);
    }

    public final void setObserver() {
        final TransferOutMoneyViewModel viewModel = getViewModel();
        viewModel.getDisinvestmentResultLiveData().observe(getViewLifecycleOwner(), new TransferOutMoneyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.transferout.TransferOutMoneyFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit observer$lambda$7$lambda$3;
                observer$lambda$7$lambda$3 = TransferOutMoneyFragment.setObserver$lambda$7$lambda$3(TransferOutMoneyFragment.this, viewModel, (LiveDataResult) obj);
                return observer$lambda$7$lambda$3;
            }
        }));
        viewModel.getAvailableAmountLiveData().observe(getViewLifecycleOwner(), new TransferOutMoneyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.transferout.TransferOutMoneyFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit observer$lambda$7$lambda$4;
                observer$lambda$7$lambda$4 = TransferOutMoneyFragment.setObserver$lambda$7$lambda$4(TransferOutMoneyFragment.this, (Double) obj);
                return observer$lambda$7$lambda$4;
            }
        }));
        viewModel.getUnsettledCashLiveData().observe(getViewLifecycleOwner(), new TransferOutMoneyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.transferout.TransferOutMoneyFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit observer$lambda$7$lambda$5;
                observer$lambda$7$lambda$5 = TransferOutMoneyFragment.setObserver$lambda$7$lambda$5(TransferOutMoneyFragment.this, (Double) obj);
                return observer$lambda$7$lambda$5;
            }
        }));
        viewModel.getCashLiveData().observe(getViewLifecycleOwner(), new TransferOutMoneyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.transferout.TransferOutMoneyFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit observer$lambda$7$lambda$6;
                observer$lambda$7$lambda$6 = TransferOutMoneyFragment.setObserver$lambda$7$lambda$6(TransferOutMoneyFragment.this, (Double) obj);
                return observer$lambda$7$lambda$6;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setObserver$lambda$7$lambda$3(TransferOutMoneyFragment transferOutMoneyFragment, TransferOutMoneyViewModel transferOutMoneyViewModel, LiveDataResult liveDataResult) {
        if (liveDataResult instanceof LiveDataResult.Loading) {
            transferOutMoneyFragment.setLoading(true);
        } else if (liveDataResult instanceof LiveDataResult.Success) {
            NavigationFlow.goToRoute$default(transferOutMoneyViewModel, TransferOutRoute.TranferResult.INSTANCE, null, 2, null);
        } else {
            if (!(liveDataResult instanceof LiveDataResult.ErrorException) && !(liveDataResult instanceof LiveDataResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            transferOutMoneyFragment.setLoading(false);
            NavigationFlow.goToRoute$default(transferOutMoneyViewModel, TransferOutRoute.TranferResult.INSTANCE, null, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setObserver$lambda$7$lambda$4(TransferOutMoneyFragment transferOutMoneyFragment, Double d) {
        Intrinsics.checkNotNull(d);
        transferOutMoneyFragment.setAvailableAmount(d.doubleValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setObserver$lambda$7$lambda$5(TransferOutMoneyFragment transferOutMoneyFragment, Double d) {
        Intrinsics.checkNotNull(d);
        transferOutMoneyFragment.showUnsettledAvailableCashAlert(d.doubleValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setObserver$lambda$7$lambda$6(TransferOutMoneyFragment transferOutMoneyFragment, Double d) {
        TransferOutMoneyViewModel viewModel = transferOutMoneyFragment.getViewModel();
        Intrinsics.checkNotNull(d);
        boolean canBeCashSelected = viewModel.canBeCashSelected(d.doubleValue());
        boolean hasCashAvailable = transferOutMoneyFragment.getViewModel().hasCashAvailable();
        transferOutMoneyFragment.setAvailableCashColor(canBeCashSelected);
        transferOutMoneyFragment.enableButton(hasCashAvailable && d.doubleValue() > 0.0d && canBeCashSelected);
        return Unit.INSTANCE;
    }

    private final void setAvailableCashColor(boolean canBeCashSelected) {
        int i;
        if (canBeCashSelected) {
            i = com.moneyfarm.designSystem.R.color.TextParagraphLight;
        } else {
            i = com.moneyfarm.designSystem.R.color.TextLabelNegative;
        }
        TextView availableAmount = getBinding().availableAmount;
        Intrinsics.checkNotNullExpressionValue(availableAmount, "availableAmount");
        DSExtensionsKt.setTextColorRes(availableAmount, i);
    }

    private final void enableButton(boolean canBeCashSelected) {
        getBinding().transferButton.setEnabled(canBeCashSelected);
    }

    private final void showUnsettledAvailableCashAlert(double unsettledCashAvailable) {
        NotificationView availableAlert = getBinding().availableAlert;
        Intrinsics.checkNotNullExpressionValue(availableAlert, "availableAlert");
        availableAlert.setVisibility((unsettledCashAvailable > 0.0d ? 1 : (unsettledCashAvailable == 0.0d ? 0 : -1)) > 0 ? 0 : 8);
        getBinding().availableAlert.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17552getTransferToWithdrawAlertNoAvailableTransferJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, unsettledCashAvailable, false, false, (String) null, false, 30, (Object) null))));
    }

    public final void setAction() {
        getBinding().amountInputValue.onTextChanged(new Function4() { // from class: com.moneyfarm.sections.transferout.TransferOutMoneyFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit action$lambda$8;
                action$lambda$8 = TransferOutMoneyFragment.setAction$lambda$8(TransferOutMoneyFragment.this, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                return action$lambda$8;
            }
        });
        getBinding().transferButton.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.transferout.TransferOutMoneyFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TransferOutMoneyFragment.setAction$lambda$9(TransferOutMoneyFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setAction$lambda$8(TransferOutMoneyFragment transferOutMoneyFragment, CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "<unused var>");
        BigDecimal valueOrNull = transferOutMoneyFragment.getBinding().amountInputValue.getValueOrNull();
        transferOutMoneyFragment.getViewModel().setCash(valueOrNull != null ? valueOrNull.doubleValue() : 0.0d);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAction$lambda$9(TransferOutMoneyFragment transferOutMoneyFragment, View view) {
        transferOutMoneyFragment.getViewModel().transferCash();
    }

    public final void setAvailableAmount(double amount) {
        getBinding().availableAmount.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17553getTransferToWithdrawAmountAvailableJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, amount, false, false, (String) null, false, 30, (Object) null))));
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.PortfolioInstrument;
    }
}
