package com.moneyfarm.sections.transferout;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenTransferOutMoneyResultBinding;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$1;
import com.moneyfarm.navigation.NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2;
import com.moneyfarm.navigation.NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3;
import com.moneyfarm.navigation.NavGraphViewModelKt$navGraphViewModel$2;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.navigation.views.AbsNavigationFlowFragment;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.transferout.model.TransferOutResultStatus;
import com.moneyfarm.sections.transferout.model.TransferOutResultUIModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderIcon;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: TransferOutMoneyResultFragment.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001a\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u001fH\u0002J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020&H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/transferout/TransferOutMoneyResultFragment;", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowFragment;", "Lcom/moneyfarm/sections/transferout/TransferOutRoute;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/ScreenTransferOutMoneyResultBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenTransferOutMoneyResultBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenTransferOutMoneyResultBinding;)V", "viewModel", "Lcom/moneyfarm/sections/transferout/TransferOutMoneyViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/transferout/TransferOutMoneyViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "setObserver", "setUI", "transferOutResultUIModel", "Lcom/moneyfarm/sections/transferout/model/TransferOutResultUIModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TransferOutMoneyResultFragment extends AbsNavigationFlowFragment<TransferOutRoute> {
    public static final int $stable = 8;
    public ScreenTransferOutMoneyResultBinding binding;

    /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
    private final Lazy mAppRouter;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* compiled from: TransferOutMoneyResultFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TransferOutResultStatus.values().length];
            try {
                iArr[TransferOutResultStatus.Executed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransferOutResultStatus.Rejected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TransferOutMoneyResultFragment() {
        final TransferOutMoneyResultFragment transferOutMoneyResultFragment = this;
        int i = R.id.transfer_out_nav;
        if (!(transferOutMoneyResultFragment instanceof NavigationFlow)) {
            throw new IllegalStateException("The Fragment must implement NavigationFlow<R>".toString());
        }
        final Qualifier qualifier = null;
        final NavGraphViewModelKt$navGraphViewModel$2 navGraphViewModelKt$navGraphViewModel$2 = new NavGraphViewModelKt$navGraphViewModel$2(transferOutMoneyResultFragment, null);
        Lazy lazy = LazyKt.lazy(new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$1(transferOutMoneyResultFragment, i));
        final NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2 navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2 = new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2(lazy);
        final NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3 navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3 = new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3(lazy);
        final Qualifier qualifier2 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<TransferOutMoneyViewModel>() { // from class: com.moneyfarm.sections.transferout.TransferOutMoneyResultFragment$special$$inlined$navGraphViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.transferout.TransferOutMoneyViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final TransferOutMoneyViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier3 = qualifier2;
                Function0 function0 = navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2;
                Function0 function02 = navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3;
                Function0 function03 = navGraphViewModelKt$navGraphViewModel$2;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function0.invoke()).getViewModelStore();
                if (function02 == null || (defaultViewModelCreationExtras = (CreationExtras) function02.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(TransferOutMoneyViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier3, AndroidKoinScopeExtKt.getKoinScope(fragment), function03, 4, null);
            }
        });
        final TransferOutMoneyResultFragment transferOutMoneyResultFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.transferout.TransferOutMoneyResultFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = transferOutMoneyResultFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier, objArr);
            }
        });
    }

    public final ScreenTransferOutMoneyResultBinding getBinding() {
        ScreenTransferOutMoneyResultBinding screenTransferOutMoneyResultBinding = this.binding;
        if (screenTransferOutMoneyResultBinding != null) {
            return screenTransferOutMoneyResultBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(ScreenTransferOutMoneyResultBinding screenTransferOutMoneyResultBinding) {
        Intrinsics.checkNotNullParameter(screenTransferOutMoneyResultBinding, "<set-?>");
        this.binding = screenTransferOutMoneyResultBinding;
    }

    private final TransferOutMoneyViewModel getViewModel() {
        return (TransferOutMoneyViewModel) this.viewModel.getValue();
    }

    private final AppRouter getMAppRouter() {
        return (AppRouter) this.mAppRouter.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenTransferOutMoneyResultBinding inflate = ScreenTransferOutMoneyResultBinding.inflate(inflater, container, false);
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
        setupToolbar(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17563getTransferToWithdrawTitleJxLJQgU(), new MfSParam[0]), true);
        setObserver();
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.PortfolioInstrument;
    }

    private final void setObserver() {
        getViewModel().getResultLiveData().observe(getViewLifecycleOwner(), new TransferOutMoneyResultFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.transferout.TransferOutMoneyResultFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit observer$lambda$1$lambda$0;
                observer$lambda$1$lambda$0 = TransferOutMoneyResultFragment.setObserver$lambda$1$lambda$0(TransferOutMoneyResultFragment.this, (TransferOutResultUIModel) obj);
                return observer$lambda$1$lambda$0;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setObserver$lambda$1$lambda$0(TransferOutMoneyResultFragment transferOutMoneyResultFragment, TransferOutResultUIModel transferOutResultUIModel) {
        Intrinsics.checkNotNull(transferOutResultUIModel);
        transferOutMoneyResultFragment.setUI(transferOutResultUIModel);
        return Unit.INSTANCE;
    }

    private final void setUI(final TransferOutResultUIModel transferOutResultUIModel) {
        String m17557getTransferToWithdrawResultButtonTitleJxLJQgU;
        ScreenTransferOutMoneyResultBinding binding = getBinding();
        HeaderIcon headerIcon = binding.header;
        int animation = transferOutResultUIModel.getStatus().getAnimation();
        LottieAnimationParam[] customAnimationParam = transferOutResultUIModel.getStatus().getCustomAnimationParam();
        headerIcon.setAnimation(animation, false, 1, 200L, (LottieAnimationParam[]) Arrays.copyOf(customAnimationParam, customAnimationParam.length));
        headerIcon.setIconSize(R.dimen.HeaderIconMediumHeight, -2);
        headerIcon.setSubtitle(transferOutResultUIModel.getStatus().getLabel(), 1);
        headerIcon.setCaption(transferOutResultUIModel.getStatus().subtitle(transferOutResultUIModel.getAmount()), 1);
        headerIcon.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin24), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16));
        int i = WhenMappings.$EnumSwitchMapping$0[transferOutResultUIModel.getStatus().ordinal()];
        if (i == 1) {
            m17557getTransferToWithdrawResultButtonTitleJxLJQgU = MfSSmithersKey.INSTANCE.m17557getTransferToWithdrawResultButtonTitleJxLJQgU();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m17557getTransferToWithdrawResultButtonTitleJxLJQgU = MfSSmithersKey.INSTANCE.m17562getTransferToWithdrawResultTryAgainButtonTitleJxLJQgU();
        }
        ButtonSimple.setText$default(binding.doneButton, MfS.INSTANCE.m12700smithersCeaDx_A(m17557getTransferToWithdrawResultButtonTitleJxLJQgU, new MfSParam[0]), false, 2, null);
        int i2 = WhenMappings.$EnumSwitchMapping$0[transferOutResultUIModel.getStatus().ordinal()];
        if (i2 == 1) {
            MfSSmithersKey.INSTANCE.m17557getTransferToWithdrawResultButtonTitleJxLJQgU();
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            MfSSmithersKey.INSTANCE.m17562getTransferToWithdrawResultTryAgainButtonTitleJxLJQgU();
        }
        binding.doneButton.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.transferout.TransferOutMoneyResultFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TransferOutMoneyResultFragment.setUI$lambda$4$lambda$3(TransferOutResultUIModel.this, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUI$lambda$4$lambda$3(TransferOutResultUIModel transferOutResultUIModel, TransferOutMoneyResultFragment transferOutMoneyResultFragment, View view) {
        int i = WhenMappings.$EnumSwitchMapping$0[transferOutResultUIModel.getStatus().ordinal()];
        if (i == 1) {
            AppRouter.navigateTo$default(transferOutMoneyResultFragment.getMAppRouter(), transferOutMoneyResultFragment.getContext(), new AppRoute.RouteToDashboard(null, 1, null), false, 4, null);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            transferOutMoneyResultFragment.goBack();
        }
    }
}
