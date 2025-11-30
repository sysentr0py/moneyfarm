package com.moneyfarm.sections.instrument.trading.foreignTaxForm;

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
import androidx.navigation.NavController;
import androidx.navigation.NavDirections;
import androidx.navigation.fragment.FragmentKt;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: InstrumentForeignTaxFragment.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/InstrumentForeignTaxFragment;", "Lcom/moneyfarm/sections/instrument/trading/TradingAbsNavigationFlowFragment;", "<init>", "()V", "args", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/InstrumentForeignTaxFragmentArgs;", "getArgs", "()Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/InstrumentForeignTaxFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentForeignTaxFragment extends TradingAbsNavigationFlowFragment {
    public static final int $stable = 8;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    private final NavArgsLazy args;

    public InstrumentForeignTaxFragment() {
        final InstrumentForeignTaxFragment instrumentForeignTaxFragment = this;
        this.args = new NavArgsLazy(Reflection.getOrCreateKotlinClass(InstrumentForeignTaxFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.InstrumentForeignTaxFragment$special$$inlined$navArgs$1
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
    private final InstrumentForeignTaxFragmentArgs getArgs() {
        return (InstrumentForeignTaxFragmentArgs) this.args.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(141754402, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.InstrumentForeignTaxFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreateView$lambda$7$lambda$6;
                onCreateView$lambda$7$lambda$6 = InstrumentForeignTaxFragment.onCreateView$lambda$7$lambda$6(InstrumentForeignTaxFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreateView$lambda$7$lambda$6;
            }
        }));
        return composeView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$7$lambda$6(final InstrumentForeignTaxFragment instrumentForeignTaxFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C21@1030L673,21@1015L688:InstrumentForeignTaxFragment.kt#ptyk5o");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(141754402, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.InstrumentForeignTaxFragment.onCreateView.<anonymous>.<anonymous> (InstrumentForeignTaxFragment.kt:21)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(601048614, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.InstrumentForeignTaxFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$7$lambda$6$lambda$5;
                    onCreateView$lambda$7$lambda$6$lambda$5 = InstrumentForeignTaxFragment.onCreateView$lambda$7$lambda$6$lambda$5(InstrumentForeignTaxFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$7$lambda$6$lambda$5;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$7$lambda$6$lambda$5(final InstrumentForeignTaxFragment instrumentForeignTaxFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C22@1064L625,22@1048L641:InstrumentForeignTaxFragment.kt#ptyk5o");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(601048614, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.InstrumentForeignTaxFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (InstrumentForeignTaxFragment.kt:22)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(2107974470, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.InstrumentForeignTaxFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$7$lambda$6$lambda$5$lambda$4;
                    onCreateView$lambda$7$lambda$6$lambda$5$lambda$4 = InstrumentForeignTaxFragment.onCreateView$lambda$7$lambda$6$lambda$5$lambda$4(InstrumentForeignTaxFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$7$lambda$6$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$7$lambda$6$lambda$5$lambda$4(final InstrumentForeignTaxFragment instrumentForeignTaxFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C25@1185L72,28@1293L356,23@1086L585:InstrumentForeignTaxFragment.kt#ptyk5o");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2107974470, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.InstrumentForeignTaxFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentForeignTaxFragment.kt:23)");
            }
            ForeignTaxFormActivity.ForeignTaxSource source = instrumentForeignTaxFragment.getArgs().getSource();
            Intrinsics.checkNotNullExpressionValue(source, "getSource(...)");
            ComposerKt.sourceInformationMarkerStart(composer, -1461094098, "CC(remember):InstrumentForeignTaxFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(instrumentForeignTaxFragment);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.InstrumentForeignTaxFragment$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0;
                        onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0 = InstrumentForeignTaxFragment.onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0(InstrumentForeignTaxFragment.this);
                        return onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1461090358, "CC(remember):InstrumentForeignTaxFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(instrumentForeignTaxFragment);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.InstrumentForeignTaxFragment$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2;
                        onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2 = InstrumentForeignTaxFragment.onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(InstrumentForeignTaxFragment.this, ((Boolean) obj).booleanValue());
                        return onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ForeignTaxScreenKt.ForeignTaxScreen(source, function0, (Function1) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0(InstrumentForeignTaxFragment instrumentForeignTaxFragment) {
        instrumentForeignTaxFragment.finishActivity();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(InstrumentForeignTaxFragment instrumentForeignTaxFragment, boolean z) {
        if (z) {
            NavController findNavController = FragmentKt.findNavController(instrumentForeignTaxFragment);
            NavDirections actionForeignTaxFragmentToInstrumentDetailTradingFragment = InstrumentForeignTaxFragmentDirections.actionForeignTaxFragmentToInstrumentDetailTradingFragment();
            Intrinsics.checkNotNullExpressionValue(actionForeignTaxFragmentToInstrumentDetailTradingFragment, "actionForeignTaxFragment…etailTradingFragment(...)");
            findNavController.navigate(actionForeignTaxFragmentToInstrumentDetailTradingFragment);
        } else {
            instrumentForeignTaxFragment.finishActivity();
        }
        return Unit.INSTANCE;
    }
}
