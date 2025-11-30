package com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowBottomSheet;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: InstrumentDetailLimitOrderFragment.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0019²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/limitOrder/InstrumentDetailLimitOrderFragment;", "Lcom/moneyfarm/sections/instrument/trading/TradingAbsNavigationFlowBottomSheet;", "<init>", "()V", "viewModel", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/limitOrder/InstrumentDetailLimitOrderViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/limitOrder/InstrumentDetailLimitOrderViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onCreateDialog", "Landroid/app/Dialog;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "app_playStoreRelease", "state", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/limitOrder/InstrumentDetailLimitOrderUi;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailLimitOrderFragment extends TradingAbsNavigationFlowBottomSheet {
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public InstrumentDetailLimitOrderFragment() {
        final InstrumentDetailLimitOrderFragment instrumentDetailLimitOrderFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = InstrumentDetailLimitOrderFragment.viewModel_delegate$lambda$0(InstrumentDetailLimitOrderFragment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InstrumentDetailLimitOrderViewModel>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final InstrumentDetailLimitOrderViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(InstrumentDetailLimitOrderViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    private final InstrumentDetailLimitOrderViewModel getViewModel() {
        return (InstrumentDetailLimitOrderViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(InstrumentDetailLimitOrderFragment instrumentDetailLimitOrderFragment) {
        final InstrumentDetailLimitOrderFragment instrumentDetailLimitOrderFragment2 = instrumentDetailLimitOrderFragment;
        return ParametersHolderKt.parametersOf(new NavArgsLazy(Reflection.getOrCreateKotlinClass(InstrumentDetailLimitOrderFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragment$viewModel_delegate$lambda$0$$inlined$navArgs$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Bundle invoke() {
                Bundle arguments = Fragment.this.getArguments();
                if (arguments != null) {
                    return arguments;
                }
                throw new IllegalStateException("Fragment " + Fragment.this + " has null arguments");
            }
        }).getValue());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1306462030, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreateView$lambda$10$lambda$9;
                onCreateView$lambda$10$lambda$9 = InstrumentDetailLimitOrderFragment.onCreateView$lambda$10$lambda$9(InstrumentDetailLimitOrderFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreateView$lambda$10$lambda$9;
            }
        }));
        return composeView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$10$lambda$9(final InstrumentDetailLimitOrderFragment instrumentDetailLimitOrderFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C69@3131L582,69@3116L597:InstrumentDetailLimitOrderFragment.kt#5y7qo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1306462030, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragment.onCreateView.<anonymous>.<anonymous> (InstrumentDetailLimitOrderFragment.kt:69)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(849268170, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$10$lambda$9$lambda$8;
                    onCreateView$lambda$10$lambda$9$lambda$8 = InstrumentDetailLimitOrderFragment.onCreateView$lambda$10$lambda$9$lambda$8(InstrumentDetailLimitOrderFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$10$lambda$9$lambda$8;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$10$lambda$9$lambda$8(final InstrumentDetailLimitOrderFragment instrumentDetailLimitOrderFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C70@3165L534,70@3149L550:InstrumentDetailLimitOrderFragment.kt#5y7qo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(849268170, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailLimitOrderFragment.kt:70)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-1378224982, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$10$lambda$9$lambda$8$lambda$7;
                    onCreateView$lambda$10$lambda$9$lambda$8$lambda$7 = InstrumentDetailLimitOrderFragment.onCreateView$lambda$10$lambda$9$lambda$8$lambda$7(InstrumentDetailLimitOrderFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$10$lambda$9$lambda$8$lambda$7;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$10$lambda$9$lambda$8$lambda$7(final InstrumentDetailLimitOrderFragment instrumentDetailLimitOrderFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@3216L16,74@3365L24,75@3424L132,79@3594L65,72@3253L428:InstrumentDetailLimitOrderFragment.kt#5y7qo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1378224982, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailLimitOrderFragment.kt:71)");
            }
            InstrumentDetailLimitOrderUi onCreateView$lambda$10$lambda$9$lambda$8$lambda$7$lambda$1 = onCreateView$lambda$10$lambda$9$lambda$8$lambda$7$lambda$1(SnapshotStateKt.collectAsState(instrumentDetailLimitOrderFragment.getViewModel().getState(), null, composer, 0, 1));
            InstrumentDetailLimitOrderViewModel viewModel = instrumentDetailLimitOrderFragment.getViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, -1624274110, "CC(remember):InstrumentDetailLimitOrderFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(viewModel);
            InstrumentDetailLimitOrderFragment$onCreateView$1$1$1$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new InstrumentDetailLimitOrderFragment$onCreateView$1$1$1$1$1$1(viewModel);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function1 function1 = (Function1) ((KFunction) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, -1624272114, "CC(remember):InstrumentDetailLimitOrderFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(instrumentDetailLimitOrderFragment);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragment$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onCreateView$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3;
                        onCreateView$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3 = InstrumentDetailLimitOrderFragment.onCreateView$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(InstrumentDetailLimitOrderFragment.this, (BigDecimal) obj);
                        return onCreateView$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1624266741, "CC(remember):InstrumentDetailLimitOrderFragment.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(instrumentDetailLimitOrderFragment);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragment$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreateView$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                        onCreateView$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5 = InstrumentDetailLimitOrderFragment.onCreateView$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(InstrumentDetailLimitOrderFragment.this);
                        return onCreateView$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrder(onCreateView$lambda$10$lambda$9$lambda$8$lambda$7$lambda$1, function1, function12, (Function0) rememberedValue3, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(InstrumentDetailLimitOrderFragment instrumentDetailLimitOrderFragment, BigDecimal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        instrumentDetailLimitOrderFragment.getParentViewModel().saveLimitOrderPrice(it);
        instrumentDetailLimitOrderFragment.goBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(InstrumentDetailLimitOrderFragment instrumentDetailLimitOrderFragment) {
        instrumentDetailLimitOrderFragment.dismiss();
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ViewParent parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -1;
            viewGroup.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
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

    @Override // com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowBottomSheet, com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.PortfolioInstrument;
    }

    private static final InstrumentDetailLimitOrderUi onCreateView$lambda$10$lambda$9$lambda$8$lambda$7$lambda$1(State<InstrumentDetailLimitOrderUi> state) {
        return state.getValue();
    }
}
