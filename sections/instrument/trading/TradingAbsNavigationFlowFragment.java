package com.moneyfarm.sections.instrument.trading;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.navigation.AbsNavigationFlowActivity;
import com.moneyfarm.navigation.views.AbsNavigationFlowFragment;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: TradingAbsNavigationFlowFragment.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016JK\u0010\u0011\u001a\u00020\u000e2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001a¢\u0006\u0002\u0010\u001bR\u001b\u0010\u0005\u001a\u00020\u00068DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/TradingAbsNavigationFlowFragment;", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowFragment;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", "<init>", "()V", "parentViewModel", "Lcom/moneyfarm/sections/instrument/trading/activity/InstrumentTradingViewModel;", "getParentViewModel", "()Lcom/moneyfarm/sections/instrument/trading/activity/InstrumentTradingViewModel;", "parentViewModel$delegate", "Lkotlin/Lazy;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "openBottomInfoView", "resId", "", "gravity", "title", "", "description", "buttonTitle", "actionButton", "Lkotlin/Function0;", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public class TradingAbsNavigationFlowFragment extends AbsNavigationFlowFragment<TradingRouting> {
    public static final int $stable = 8;

    /* renamed from: parentViewModel$delegate, reason: from kotlin metadata */
    private final Lazy parentViewModel;

    public TradingAbsNavigationFlowFragment() {
        final TradingAbsNavigationFlowFragment tradingAbsNavigationFlowFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder parentViewModel_delegate$lambda$0;
                parentViewModel_delegate$lambda$0 = TradingAbsNavigationFlowFragment.parentViewModel_delegate$lambda$0(TradingAbsNavigationFlowFragment.this);
                return parentViewModel_delegate$lambda$0;
            }
        };
        final Function0<FragmentActivity> function02 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.parentViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InstrumentTradingViewModel>() { // from class: com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final InstrumentTradingViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function02;
                Function0 function05 = function03;
                Function0 function06 = function0;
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(InstrumentTradingViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final InstrumentTradingViewModel getParentViewModel() {
        return (InstrumentTradingViewModel) this.parentViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder parentViewModel_delegate$lambda$0(TradingAbsNavigationFlowFragment tradingAbsNavigationFlowFragment) {
        Bundle extras = tradingAbsNavigationFlowFragment.requireActivity().getIntent().getExtras();
        Intrinsics.checkNotNull(tradingAbsNavigationFlowFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.instrument.trading.TradingRouting>");
        return ParametersHolderKt.parametersOf(extras, tradingAbsNavigationFlowFragment);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.PortfolioInstrument;
    }

    @Override // com.moneyfarm.navigation.views.AbsNavigationFlowFragment, com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        AbsNavigationFlowActivity absNavigationFlowActivity = activity instanceof AbsNavigationFlowActivity ? (AbsNavigationFlowActivity) activity : null;
        if (absNavigationFlowActivity != null) {
            absNavigationFlowActivity.toolbarVisibility(false);
        }
    }

    public static /* synthetic */ void openBottomInfoView$default(TradingAbsNavigationFlowFragment tradingAbsNavigationFlowFragment, Integer num, Integer num2, String str, String str2, String str3, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openBottomInfoView");
        }
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        tradingAbsNavigationFlowFragment.openBottomInfoView(num, num2, str, str2, str3, function0);
    }

    public final void openBottomInfoView(Integer resId, Integer gravity, String title, String description, String buttonTitle, final Function0<Unit> actionButton) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        BottomSheetContent text = new BottomSheetContent(requireContext).setHeader(title).setText(description);
        if (resId != null) {
            text.setIcon(resId.intValue(), gravity);
        }
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(this), text, null, 2, null);
        if (resId != null) {
            text.setIcon(resId.intValue(), gravity);
        }
        BottomSheetContent.setButton$default(text, buttonTitle, ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TradingAbsNavigationFlowFragment.openBottomInfoView$lambda$4$lambda$3(BottomSheetDialog.this, actionButton, view);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openBottomInfoView$lambda$4$lambda$3(BottomSheetDialog bottomSheetDialog, Function0 function0, View view) {
        bottomSheetDialog.dismiss();
        if (function0 != null) {
            function0.invoke();
        }
    }
}
