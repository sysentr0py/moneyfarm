package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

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
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowBottomSheet;
import com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: InstrumentDetailTradingBondAmountFragment.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentDetailTradingBondAmountFragment;", "Lcom/moneyfarm/sections/instrument/trading/TradingAbsNavigationFlowBottomSheet;", "<init>", "()V", "args", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentDetailTradingBondAmountFragmentArgs;", "getArgs", "()Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentDetailTradingBondAmountFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailTradingBondAmountFragment extends TradingAbsNavigationFlowBottomSheet {
    public static final int $stable = 8;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    private final NavArgsLazy args;

    public InstrumentDetailTradingBondAmountFragment() {
        final InstrumentDetailTradingBondAmountFragment instrumentDetailTradingBondAmountFragment = this;
        this.args = new NavArgsLazy(Reflection.getOrCreateKotlinClass(InstrumentDetailTradingBondAmountFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingBondAmountFragment$special$$inlined$navArgs$1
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

    /* JADX WARN: Multi-variable type inference failed */
    private final InstrumentDetailTradingBondAmountFragmentArgs getArgs() {
        return (InstrumentDetailTradingBondAmountFragmentArgs) this.args.getValue();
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
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-1563891355, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingBondAmountFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$4;
                onViewCreated$lambda$4 = InstrumentDetailTradingBondAmountFragment.onViewCreated$lambda$4(InstrumentDetailTradingBondAmountFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$4;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4(final InstrumentDetailTradingBondAmountFragment instrumentDetailTradingBondAmountFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C43@2039L143,43@2024L158:InstrumentDetailTradingBondAmountFragment.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1563891355, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingBondAmountFragment.onViewCreated.<anonymous> (InstrumentDetailTradingBondAmountFragment.kt:43)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1753936353, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingBondAmountFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$4$lambda$3;
                    onViewCreated$lambda$4$lambda$3 = InstrumentDetailTradingBondAmountFragment.onViewCreated$lambda$4$lambda$3(InstrumentDetailTradingBondAmountFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$4$lambda$3;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4$lambda$3(final InstrumentDetailTradingBondAmountFragment instrumentDetailTradingBondAmountFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C44@2102L66,44@2057L111:InstrumentDetailTradingBondAmountFragment.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1753936353, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingBondAmountFragment.onViewCreated.<anonymous>.<anonymous> (InstrumentDetailTradingBondAmountFragment.kt:44)");
            }
            TradingEstimateUIModel.Bond bondEstimatedAmount = instrumentDetailTradingBondAmountFragment.getArgs().getBondEstimatedAmount();
            Intrinsics.checkNotNullExpressionValue(bondEstimatedAmount, "getBondEstimatedAmount(...)");
            ComposerKt.sourceInformationMarkerStart(composer, 1905657283, "CC(remember):InstrumentDetailTradingBondAmountFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(instrumentDetailTradingBondAmountFragment);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingBondAmountFragment$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$4$lambda$3$lambda$2$lambda$1;
                        onViewCreated$lambda$4$lambda$3$lambda$2$lambda$1 = InstrumentDetailTradingBondAmountFragment.onViewCreated$lambda$4$lambda$3$lambda$2$lambda$1(InstrumentDetailTradingBondAmountFragment.this);
                        return onViewCreated$lambda$4$lambda$3$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentDetailTradingBondAmountFragmentKt.Content(bondEstimatedAmount, null, (Function0) rememberedValue, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4$lambda$3$lambda$2$lambda$1(InstrumentDetailTradingBondAmountFragment instrumentDetailTradingBondAmountFragment) {
        instrumentDetailTradingBondAmountFragment.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }
}
