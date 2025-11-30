package com.moneyfarm.sections.instrument.trading.recurring;

import android.app.Dialog;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.NestedScrollInteropConnectionKt;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowBottomSheet;
import com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetState;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: InstrumentTradingUpdateRecurringPaymentSheetFragment.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetFragment;", "Lcom/moneyfarm/sections/instrument/trading/TradingAbsNavigationFlowBottomSheet;", "<init>", "()V", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "appRouter$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "onCreateDialog", "Landroid/app/Dialog;", "app_playStoreRelease", "uiState", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentTradingUpdateRecurringPaymentSheetFragment extends TradingAbsNavigationFlowBottomSheet {
    public static final int $stable = 8;

    /* renamed from: appRouter$delegate, reason: from kotlin metadata */
    private final Lazy appRouter;

    /* JADX WARN: Multi-variable type inference failed */
    public InstrumentTradingUpdateRecurringPaymentSheetFragment() {
        final InstrumentTradingUpdateRecurringPaymentSheetFragment instrumentTradingUpdateRecurringPaymentSheetFragment = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.appRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = instrumentTradingUpdateRecurringPaymentSheetFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier, objArr);
            }
        });
    }

    private final AppRouter getAppRouter() {
        return (AppRouter) this.appRouter.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public ComposeView onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-1750556631, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$9;
                onViewCreated$lambda$9 = InstrumentTradingUpdateRecurringPaymentSheetFragment.onViewCreated$lambda$9(InstrumentTradingUpdateRecurringPaymentSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$9;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$9(final InstrumentTradingUpdateRecurringPaymentSheetFragment instrumentTradingUpdateRecurringPaymentSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C63@2933L2796,63@2918L2811:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1750556631, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragment.onViewCreated.<anonymous> (InstrumentTradingUpdateRecurringPaymentSheetFragment.kt:63)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1879600293, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$9$lambda$8;
                    onViewCreated$lambda$9$lambda$8 = InstrumentTradingUpdateRecurringPaymentSheetFragment.onViewCreated$lambda$9$lambda$8(InstrumentTradingUpdateRecurringPaymentSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$9$lambda$8;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$9$lambda$8(final InstrumentTradingUpdateRecurringPaymentSheetFragment instrumentTradingUpdateRecurringPaymentSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C64@2967L2748,64@2951L2764:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1879600293, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragment.onViewCreated.<anonymous>.<anonymous> (InstrumentTradingUpdateRecurringPaymentSheetFragment.kt:64)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-360234107, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$9$lambda$8$lambda$7;
                    onViewCreated$lambda$9$lambda$8$lambda$7 = InstrumentTradingUpdateRecurringPaymentSheetFragment.onViewCreated$lambda$9$lambda$8$lambda$7(InstrumentTradingUpdateRecurringPaymentSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$9$lambda$8$lambda$7;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$9$lambda$8$lambda$7(final InstrumentTradingUpdateRecurringPaymentSheetFragment instrumentTradingUpdateRecurringPaymentSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C65@3009L39,66@3140L15,67@3213L29,71@3404L24,72@3472L1628,99@5142L460,69@3264L2433:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-360234107, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (InstrumentTradingUpdateRecurringPaymentSheetFragment.kt:65)");
            }
            NestedScrollConnection rememberNestedScrollInteropConnection = NestedScrollInteropConnectionKt.rememberNestedScrollInteropConnection(null, composer, 0, 1);
            composer.startReplaceableGroup(-1614864554);
            ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composer, LocalViewModelStoreOwner.$stable);
            if (current == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
            Scope currentKoinScope = KoinApplicationKt.currentKoinScope(composer, 0);
            composer.startReplaceableGroup(-924953623);
            ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(InstrumentTradingUpdateRecurringPaymentSheetViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            InstrumentTradingUpdateRecurringPaymentSheetViewModel instrumentTradingUpdateRecurringPaymentSheetViewModel = (InstrumentTradingUpdateRecurringPaymentSheetViewModel) resolveViewModel;
            InstrumentTradingUpdateRecurringPaymentSheetState onViewCreated$lambda$9$lambda$8$lambda$7$lambda$1 = onViewCreated$lambda$9$lambda$8$lambda$7$lambda$1(FlowExtKt.collectAsStateWithLifecycle(instrumentTradingUpdateRecurringPaymentSheetViewModel.getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7));
            ComposerKt.sourceInformationMarkerStart(composer, 1707388157, "CC(remember):InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(instrumentTradingUpdateRecurringPaymentSheetViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = (KFunction) new InstrumentTradingUpdateRecurringPaymentSheetFragment$onViewCreated$1$1$1$1$1(instrumentTradingUpdateRecurringPaymentSheetViewModel);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function1 function1 = (Function1) ((KFunction) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, 1707391937, "CC(remember):InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(instrumentTradingUpdateRecurringPaymentSheetFragment) | composer.changedInstance(view);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragment$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onViewCreated$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3;
                        onViewCreated$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3 = InstrumentTradingUpdateRecurringPaymentSheetFragment.onViewCreated$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(InstrumentTradingUpdateRecurringPaymentSheetFragment.this, view, (InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs) obj);
                        return onViewCreated$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1707444209, "CC(remember):InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(instrumentTradingUpdateRecurringPaymentSheetFragment) | composer.changedInstance(view);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragment$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                        onViewCreated$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5 = InstrumentTradingUpdateRecurringPaymentSheetFragment.onViewCreated$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(InstrumentTradingUpdateRecurringPaymentSheetFragment.this, view);
                        return onViewCreated$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.InstrumentTradingUpdateRecurringPaymentSheetContent(onViewCreated$lambda$9$lambda$8$lambda$7$lambda$1, function1, function12, (Function0) rememberedValue3, NestedScrollModifierKt.nestedScroll$default(Modifier.INSTANCE, rememberNestedScrollInteropConnection, null, 2, null), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(InstrumentTradingUpdateRecurringPaymentSheetFragment instrumentTradingUpdateRecurringPaymentSheetFragment, View view, InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs it) {
        AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.DirectDebit directDebit;
        Intrinsics.checkNotNullParameter(it, "it");
        InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment paymentToUpdate = it.getPaymentToUpdate();
        if (paymentToUpdate instanceof InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.Cash) {
            directDebit = AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.Investment.m17980boximpl(AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.Investment.m17981constructorimpl(((InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.Cash) it.getPaymentToUpdate()).getId()));
        } else {
            if (!(paymentToUpdate instanceof InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.DirectDebit)) {
                throw new NoWhenBranchMatchedException();
            }
            directDebit = new AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.DirectDebit(((InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.DirectDebit) it.getPaymentToUpdate()).getId(), ((InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.DirectDebit) it.getPaymentToUpdate()).getMandateId(), ((InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.DirectDebit) it.getPaymentToUpdate()).getBankAccount());
        }
        AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig orderConfig = directDebit;
        AppRouter appRouter = instrumentTradingUpdateRecurringPaymentSheetFragment.getAppRouter();
        Context context = ((ComposeView) view).getContext();
        String portfolioId = instrumentTradingUpdateRecurringPaymentSheetFragment.getParentViewModel().getPortfolioId();
        String portfolioName = instrumentTradingUpdateRecurringPaymentSheetFragment.getParentViewModel().getPortfolioName();
        BigDecimal newAmount = it.getNewAmount();
        Integer dayOfMonth = it.getPaymentToUpdate().getDayOfMonth();
        AppRouter.navigateTo$default(appRouter, context, new AppRoute.RouteToUpdateRecurringPaymentOrder(portfolioId, portfolioName, newAmount, dayOfMonth != null ? dayOfMonth.intValue() : 1, orderConfig, null, 32, null), false, 4, null);
        FragmentActivity activity = instrumentTradingUpdateRecurringPaymentSheetFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(InstrumentTradingUpdateRecurringPaymentSheetFragment instrumentTradingUpdateRecurringPaymentSheetFragment, View view) {
        AppRouter.navigateTo$default(instrumentTradingUpdateRecurringPaymentSheetFragment.getAppRouter(), ((ComposeView) view).getContext(), new AppRoute.RouteToPortfolioDetail(instrumentTradingUpdateRecurringPaymentSheetFragment.getParentViewModel().getPortfolioId(), instrumentTradingUpdateRecurringPaymentSheetFragment.getParentViewModel().getPortfolioName(), null, 4, null), false, 4, null);
        FragmentActivity activity = instrumentTradingUpdateRecurringPaymentSheetFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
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

    private static final InstrumentTradingUpdateRecurringPaymentSheetState onViewCreated$lambda$9$lambda$8$lambda$7$lambda$1(State<InstrumentTradingUpdateRecurringPaymentSheetState> state) {
        return state.getValue();
    }
}
