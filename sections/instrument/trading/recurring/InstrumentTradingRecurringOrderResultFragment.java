package com.moneyfarm.sections.instrument.trading.recurring;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavArgsLazy;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRootArgs;
import com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment;
import com.moneyfarm.sections.instrument.trading.TradingRouting;
import com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI;
import com.moneyfarm.sections.instrument.trading.model.RecurringOrderResultUIModel;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: InstrumentTradingRecurringOrderResultFragment.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringOrderResultFragment;", "Lcom/moneyfarm/sections/instrument/trading/TradingAbsNavigationFlowFragment;", "<init>", "()V", "navArgs", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringOrderResultFragmentArgs;", "getNavArgs", "()Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringOrderResultFragmentArgs;", "navArgs$delegate", "Landroidx/navigation/NavArgsLazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "view", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentTradingRecurringOrderResultFragment extends TradingAbsNavigationFlowFragment {
    public static final int $stable = 8;

    /* renamed from: navArgs$delegate, reason: from kotlin metadata */
    private final NavArgsLazy navArgs;

    public InstrumentTradingRecurringOrderResultFragment() {
        final InstrumentTradingRecurringOrderResultFragment instrumentTradingRecurringOrderResultFragment = this;
        this.navArgs = new NavArgsLazy(Reflection.getOrCreateKotlinClass(InstrumentTradingRecurringOrderResultFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment$special$$inlined$navArgs$1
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
    private final InstrumentTradingRecurringOrderResultFragmentArgs getNavArgs() {
        return (InstrumentTradingRecurringOrderResultFragmentArgs) this.navArgs.getValue();
    }

    @Override // com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment, com.moneyfarm.navigation.views.AbsNavigationFlowFragment, com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
        OnBackPressedDispatcherKt.addCallback$default(((ComponentActivity) context).getOnBackPressedDispatcher(), this, false, new Function1() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreate$lambda$0;
                onCreate$lambda$0 = InstrumentTradingRecurringOrderResultFragment.onCreate$lambda$0((OnBackPressedCallback) obj);
                return onCreate$lambda$0;
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(OnBackPressedCallback addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        return Unit.INSTANCE;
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
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(1436529179, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$13;
                onViewCreated$lambda$13 = InstrumentTradingRecurringOrderResultFragment.onViewCreated$lambda$13(InstrumentTradingRecurringOrderResultFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$13;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$13(final InstrumentTradingRecurringOrderResultFragment instrumentTradingRecurringOrderResultFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C63@3024L4229,63@3009L4244:InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1436529179, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment.onViewCreated.<anonymous> (InstrumentTradingRecurringOrderResultFragment.kt:63)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-171915369, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$13$lambda$12;
                    onViewCreated$lambda$13$lambda$12 = InstrumentTradingRecurringOrderResultFragment.onViewCreated$lambda$13$lambda$12(InstrumentTradingRecurringOrderResultFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$13$lambda$12;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$13$lambda$12(final InstrumentTradingRecurringOrderResultFragment instrumentTradingRecurringOrderResultFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C64@3058L4181,64@3042L4197:InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-171915369, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment.onViewCreated.<anonymous>.<anonymous> (InstrumentTradingRecurringOrderResultFragment.kt:64)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-1816189321, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$13$lambda$12$lambda$11;
                    onViewCreated$lambda$13$lambda$12$lambda$11 = InstrumentTradingRecurringOrderResultFragment.onViewCreated$lambda$13$lambda$12$lambda$11(InstrumentTradingRecurringOrderResultFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$13$lambda$12$lambda$11;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$13$lambda$12$lambda$11(final InstrumentTradingRecurringOrderResultFragment instrumentTradingRecurringOrderResultFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C65@3103L7,68@3221L11,69@3268L235,74@3526L3695,67@3132L4089:InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1816189321, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (InstrumentTradingRecurringOrderResultFragment.kt:65)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume;
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, WindowInsetsPaddingKt.consumeWindowInsets(Modifier.INSTANCE, WindowInsets_androidKt.getSafeDrawing(WindowInsets.INSTANCE, composer, 6)), null, ComposableLambdaKt.rememberComposableLambda(-1485696010, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$3;
                    onViewCreated$lambda$13$lambda$12$lambda$11$lambda$3 = InstrumentTradingRecurringOrderResultFragment.onViewCreated$lambda$13$lambda$12$lambda$11$lambda$3(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$13$lambda$12$lambda$11$lambda$3;
                }
            }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-2066841169, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10;
                    onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10 = InstrumentTradingRecurringOrderResultFragment.onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10(InstrumentTradingRecurringOrderResultFragment.this, view, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10;
                }
            }, composer, 54), composer, 3072, 100663296, 262133);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$3(final SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@3349L98,70@3298L179:InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1485696010, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentTradingRecurringOrderResultFragment.kt:70)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(724414765, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$3$lambda$2;
                    onViewCreated$lambda$13$lambda$12$lambda$11$lambda$3$lambda$2 = InstrumentTradingRecurringOrderResultFragment.onViewCreated$lambda$13$lambda$12$lambda$11$lambda$3$lambda$2(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$13$lambda$12$lambda$11$lambda$3$lambda$2;
                }
            }, composer, 54), null, null, false, null, null, null, composer, 6, WebSocketProtocol.PAYLOAD_SHORT);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$3$lambda$2(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@3351L94:InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(724414765, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentTradingRecurringOrderResultFragment.kt:71)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15389x37fd906a(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10(final InstrumentTradingRecurringOrderResultFragment instrumentTradingRecurringOrderResultFragment, final View view, PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding):InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
        if ((i & 6) == 0) {
            i2 = (composer.changed(padding) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2066841169, i2, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentTradingRecurringOrderResultFragment.kt:75)");
            }
            final RecurringOrderResultUIModel uiModel = instrumentTradingRecurringOrderResultFragment.getNavArgs().getUiModel();
            Intrinsics.checkNotNullExpressionValue(uiModel, "getUiModel(...)");
            if (Intrinsics.areEqual(uiModel, RecurringOrderResultUIModel.Error.INSTANCE)) {
                composer.startReplaceGroup(-1959468059);
                ComposerKt.sourceInformation(composer, "77@3745L75,76@3662L246");
                ComposerKt.sourceInformationMarkerStart(composer, -1959465574, "CC(remember):InstrumentTradingRecurringOrderResultFragment.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(instrumentTradingRecurringOrderResultFragment);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$5$lambda$4;
                            onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$5$lambda$4 = InstrumentTradingRecurringOrderResultFragment.onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$5$lambda$4(InstrumentTradingRecurringOrderResultFragment.this);
                            return onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$5$lambda$4;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                InstrumentTradingRecurringOrderResultFragmentKt.InstrumentTradingRecurringOrderResultErrorContent((Function0) rememberedValue, null, padding, composer, (i2 << 6) & 896, 2);
                composer.endReplaceGroup();
            } else {
                if (!(uiModel instanceof RecurringOrderResultUIModel.Success)) {
                    composer.startReplaceGroup(-1959467837);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(-1959454936);
                ComposerKt.sourceInformation(composer, "83@4129L657,94@4835L2250,81@3980L3193");
                RecurringOrderResultUIModel.Success success = (RecurringOrderResultUIModel.Success) uiModel;
                ComposerKt.sourceInformationMarkerStart(composer, -1959452704, "CC(remember):InstrumentTradingRecurringOrderResultFragment.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(instrumentTradingRecurringOrderResultFragment) | composer.changedInstance(view);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6;
                            onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6 = InstrumentTradingRecurringOrderResultFragment.onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6(InstrumentTradingRecurringOrderResultFragment.this, view);
                            return onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                Function0 function0 = (Function0) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, -1959428519, "CC(remember):InstrumentTradingRecurringOrderResultFragment.kt#9igjgp");
                boolean changed = composer.changed(uiModel) | composer.changedInstance(instrumentTradingRecurringOrderResultFragment) | composer.changedInstance(view);
                Object rememberedValue3 = composer.rememberedValue();
                if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragment$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                            onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8 = InstrumentTradingRecurringOrderResultFragment.onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(RecurringOrderResultUIModel.this, instrumentTradingRecurringOrderResultFragment, view);
                            return onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                InstrumentTradingRecurringOrderResultFragmentKt.InstrumentTradingRecurringOrderResultSuccessContent(success, function0, (Function0) rememberedValue3, null, padding, composer, (i2 << 12) & 57344, 8);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$5$lambda$4(InstrumentTradingRecurringOrderResultFragment instrumentTradingRecurringOrderResultFragment) {
        instrumentTradingRecurringOrderResultFragment.goToRoute(TradingRouting.Start.INSTANCE, TradingPageCommonUI.INSTANCE.getPopEntireBackStack());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6(InstrumentTradingRecurringOrderResultFragment instrumentTradingRecurringOrderResultFragment, View view) {
        AppRouter.navigateTo$default(instrumentTradingRecurringOrderResultFragment.getAppRouter(), ((ComposeView) view).getContext(), new AppRoute.RouteToDiscoverXOPortfolio(instrumentTradingRecurringOrderResultFragment.getParentViewModel().getPortfolioProductId(), instrumentTradingRecurringOrderResultFragment.getParentViewModel().getPortfolioId(), XODiscoveryRootArgs.LaunchMode.RecurringPlanInstrumentSelection.INSTANCE), false, 4, null);
        instrumentTradingRecurringOrderResultFragment.finishActivity();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(RecurringOrderResultUIModel recurringOrderResultUIModel, InstrumentTradingRecurringOrderResultFragment instrumentTradingRecurringOrderResultFragment, View view) {
        RecurringOrderResultUIModel.Success success = (RecurringOrderResultUIModel.Success) recurringOrderResultUIModel;
        RecurringOrderResultUIModel.Success.MainAction mainCtaAction = success.getMainCtaAction();
        if (mainCtaAction instanceof RecurringOrderResultUIModel.Success.MainAction.InsufficientRecurringPaymentAmount) {
            NavigationFlow.goToRoute$default(instrumentTradingRecurringOrderResultFragment, new TradingRouting.UpdateRecurringPayment(((RecurringOrderResultUIModel.Success.MainAction.InsufficientRecurringPaymentAmount) success.getMainCtaAction()).getInvestmentOrders(), ((RecurringOrderResultUIModel.Success.MainAction.InsufficientRecurringPaymentAmount) success.getMainCtaAction()).getPaymentOrdersWithBankInfo(), success.getRecurringPlanTotalCost()), null, 2, null);
        } else if (Intrinsics.areEqual(mainCtaAction, RecurringOrderResultUIModel.Success.MainAction.GoToPortfolio.INSTANCE)) {
            AppRouter.navigateTo$default(instrumentTradingRecurringOrderResultFragment.getAppRouter(), ((ComposeView) view).getContext(), new AppRoute.RouteToPortfolioDetail(instrumentTradingRecurringOrderResultFragment.getParentViewModel().getPortfolioId(), instrumentTradingRecurringOrderResultFragment.getParentViewModel().getPortfolioName(), null), false, 4, null);
            instrumentTradingRecurringOrderResultFragment.finishActivity();
        } else {
            if (!(mainCtaAction instanceof RecurringOrderResultUIModel.Success.MainAction.SetupRecurringPayment)) {
                throw new NoWhenBranchMatchedException();
            }
            AppRouter.navigateTo$default(instrumentTradingRecurringOrderResultFragment.getAppRouter(), ((ComposeView) view).getContext(), new AppRoute.RouteToSetupRecurringPayment(instrumentTradingRecurringOrderResultFragment.getParentViewModel().getPortfolioId(), ((RecurringOrderResultUIModel.Success.MainAction.SetupRecurringPayment) success.getMainCtaAction()).getRecurringPlanDay(), success.getRecurringPlanTotalCost()), false, 4, null);
            instrumentTradingRecurringOrderResultFragment.finishActivity();
        }
        return Unit.INSTANCE;
    }
}
