package com.moneyfarm.sections.instrument.trading.tradingRulesInfo;

import android.app.Dialog;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavArgsLazy;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowBottomSheet;
import com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: TradingRulesInfoSheetFragment.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/tradingRulesInfo/TradingRulesInfoSheetFragment;", "Lcom/moneyfarm/sections/instrument/trading/TradingAbsNavigationFlowBottomSheet;", "<init>", "()V", "args", "Lcom/moneyfarm/sections/instrument/trading/tradingRulesInfo/TradingRulesInfoSheetFragmentArgs;", "getArgs", "()Lcom/moneyfarm/sections/instrument/trading/tradingRulesInfo/TradingRulesInfoSheetFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "appRouter$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "onCreateDialog", "Landroid/app/Dialog;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TradingRulesInfoSheetFragment extends TradingAbsNavigationFlowBottomSheet {
    public static final int $stable = 8;

    /* renamed from: appRouter$delegate, reason: from kotlin metadata */
    private final Lazy appRouter;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    private final NavArgsLazy args;

    /* JADX WARN: Multi-variable type inference failed */
    public TradingRulesInfoSheetFragment() {
        final TradingRulesInfoSheetFragment tradingRulesInfoSheetFragment = this;
        this.args = new NavArgsLazy(Reflection.getOrCreateKotlinClass(TradingRulesInfoSheetFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetFragment$special$$inlined$navArgs$1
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
        final TradingRulesInfoSheetFragment tradingRulesInfoSheetFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.appRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = tradingRulesInfoSheetFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier, objArr);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TradingRulesInfoSheetFragmentArgs getArgs() {
        return (TradingRulesInfoSheetFragmentArgs) this.args.getValue();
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
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-1944485470, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$6;
                onViewCreated$lambda$6 = TradingRulesInfoSheetFragment.onViewCreated$lambda$6(TradingRulesInfoSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$6;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6(final TradingRulesInfoSheetFragment tradingRulesInfoSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C30@1382L617,30@1367L632:TradingRulesInfoSheetFragment.kt#2zv6bh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1944485470, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetFragment.onViewCreated.<anonymous> (TradingRulesInfoSheetFragment.kt:30)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(357931174, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$6$lambda$5;
                    onViewCreated$lambda$6$lambda$5 = TradingRulesInfoSheetFragment.onViewCreated$lambda$6$lambda$5(TradingRulesInfoSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$6$lambda$5;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6$lambda$5(final TradingRulesInfoSheetFragment tradingRulesInfoSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C31@1416L569,31@1400L585:TradingRulesInfoSheetFragment.kt#2zv6bh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(357931174, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetFragment.onViewCreated.<anonymous>.<anonymous> (TradingRulesInfoSheetFragment.kt:31)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1710570950, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$6$lambda$5$lambda$4;
                    onViewCreated$lambda$6$lambda$5$lambda$4 = TradingRulesInfoSheetFragment.onViewCreated$lambda$6$lambda$5$lambda$4(TradingRulesInfoSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$6$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6$lambda$5$lambda$4(final TradingRulesInfoSheetFragment tradingRulesInfoSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C36@1666L244,42@1936L9,32@1438L529:TradingRulesInfoSheetFragment.kt#2zv6bh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1710570950, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetFragment.kt:32)");
            }
            TradingRulesUIModel.Detailed tradingRulesModel = tradingRulesInfoSheetFragment.getArgs().getTradingRulesModel();
            Intrinsics.checkNotNullExpressionValue(tradingRulesModel, "getTradingRulesModel(...)");
            String nameStock = tradingRulesInfoSheetFragment.getParentViewModel().getStockDetailUIModel().getNameStock();
            PlatformEntity userPlatform = tradingRulesInfoSheetFragment.getParentViewModel().userPlatform();
            ComposerKt.sourceInformationMarkerStart(composer, -1113783174, "CC(remember):TradingRulesInfoSheetFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(tradingRulesInfoSheetFragment) | composer.changedInstance(view);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetFragment$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$6$lambda$5$lambda$4$lambda$2$lambda$1;
                        onViewCreated$lambda$6$lambda$5$lambda$4$lambda$2$lambda$1 = TradingRulesInfoSheetFragment.onViewCreated$lambda$6$lambda$5$lambda$4$lambda$2$lambda$1(TradingRulesInfoSheetFragment.this, view);
                        return onViewCreated$lambda$6$lambda$5$lambda$4$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1113774769, "CC(remember):TradingRulesInfoSheetFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(tradingRulesInfoSheetFragment);
            TradingRulesInfoSheetFragment$onViewCreated$1$1$1$2$1 rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new TradingRulesInfoSheetFragment$onViewCreated$1$1$1$2$1(tradingRulesInfoSheetFragment);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent(tradingRulesModel, nameStock, userPlatform, function0, (Function0) ((KFunction) rememberedValue2), null, composer, 0, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6$lambda$5$lambda$4$lambda$2$lambda$1(TradingRulesInfoSheetFragment tradingRulesInfoSheetFragment, View view) {
        AppRouter.navigateTo$default(tradingRulesInfoSheetFragment.getAppRouter(), ((ComposeView) view).getContext(), new AppRoute.RouteToAddMoneyTopUp(tradingRulesInfoSheetFragment.getParentViewModel().getPortfolioId(), null, null, null, null, null, 62, null), false, 4, null);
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
}
