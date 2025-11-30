package com.moneyfarm.sections.instrument.trading.instrumentDetail;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavArgsLazy;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment;
import com.moneyfarm.sections.instrument.trading.TradingRouting;
import com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingResultUI;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: InstrumentDetailTradingResultFragment.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/InstrumentDetailTradingResultFragment;", "Lcom/moneyfarm/sections/instrument/trading/TradingAbsNavigationFlowFragment;", "<init>", "()V", "args", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/InstrumentDetailTradingResultFragmentArgs;", "getArgs", "()Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/InstrumentDetailTradingResultFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailTradingResultFragment extends TradingAbsNavigationFlowFragment {
    public static final int $stable = 8;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    private final NavArgsLazy args;

    /* compiled from: InstrumentDetailTradingResultFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InstrumentTradingResultUI.values().length];
            try {
                iArr[InstrumentTradingResultUI.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InstrumentTradingResultUI.Rejected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public InstrumentDetailTradingResultFragment() {
        final InstrumentDetailTradingResultFragment instrumentDetailTradingResultFragment = this;
        this.args = new NavArgsLazy(Reflection.getOrCreateKotlinClass(InstrumentDetailTradingResultFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingResultFragment$special$$inlined$navArgs$1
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
    private final InstrumentDetailTradingResultFragmentArgs getArgs() {
        return (InstrumentDetailTradingResultFragmentArgs) this.args.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-930833793, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingResultFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreateView$lambda$5$lambda$4;
                onCreateView$lambda$5$lambda$4 = InstrumentDetailTradingResultFragment.onCreateView$lambda$5$lambda$4(InstrumentDetailTradingResultFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreateView$lambda$5$lambda$4;
            }
        }));
        return composeView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$5$lambda$4(final InstrumentDetailTradingResultFragment instrumentDetailTradingResultFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C63@2972L2137,63@2957L2152:InstrumentDetailTradingResultFragment.kt#s30l2p");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-930833793, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingResultFragment.onCreateView.<anonymous>.<anonymous> (InstrumentDetailTradingResultFragment.kt:63)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(2036971139, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingResultFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$5$lambda$4$lambda$3;
                    onCreateView$lambda$5$lambda$4$lambda$3 = InstrumentDetailTradingResultFragment.onCreateView$lambda$5$lambda$4$lambda$3(InstrumentDetailTradingResultFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$5$lambda$4$lambda$3;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$5$lambda$4$lambda$3(final InstrumentDetailTradingResultFragment instrumentDetailTradingResultFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C64@3006L2089,64@2990L2105:InstrumentDetailTradingResultFragment.kt#s30l2p");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2036971139, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingResultFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailTradingResultFragment.kt:64)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1607058339, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingResultFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$5$lambda$4$lambda$3$lambda$2;
                    onCreateView$lambda$5$lambda$4$lambda$3$lambda$2 = InstrumentDetailTradingResultFragment.onCreateView$lambda$5$lambda$4$lambda$3$lambda$2(InstrumentDetailTradingResultFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$5$lambda$4$lambda$3$lambda$2;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$5$lambda$4$lambda$3$lambda$2(final InstrumentDetailTradingResultFragment instrumentDetailTradingResultFragment, Composer composer, int i) {
        Pair pair;
        ComposerKt.sourceInformation(composer, "C65@3051L7,82@4218L837,73@3645L1432:InstrumentDetailTradingResultFragment.kt#s30l2p");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1607058339, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingResultFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailTradingResultFragment.kt:65)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final Context context = (Context) consume;
            int i2 = WhenMappings.$EnumSwitchMapping$0[instrumentDetailTradingResultFragment.getArgs().getResult().getStatus().ordinal()];
            if (i2 == 1) {
                pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15398x9ba14e37()), ButtonSimpleStyle.Primary.INSTANCE);
            } else if (i2 == 2) {
                pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15399getPortfolioAssetsInstrumentTradingResultButtonTryAgainJxLJQgU()), ButtonSimpleStyle.Primary.INSTANCE);
            } else {
                pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15398x9ba14e37()), ButtonSimpleStyle.Secondary.INSTANCE);
            }
            String m12710unboximpl = ((MfSSmithersKey) pair.component1()).m12710unboximpl();
            ButtonSimpleStyle buttonSimpleStyle = (ButtonSimpleStyle) pair.component2();
            String m19713getPageTitleKeyJxLJQgU = instrumentDetailTradingResultFragment.getArgs().getType().m19713getPageTitleKeyJxLJQgU();
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(m12710unboximpl, new MfSParam[0]);
            String title = instrumentDetailTradingResultFragment.getArgs().getResult().getTitle();
            String description = instrumentDetailTradingResultFragment.getArgs().getResult().getDescription();
            String info = instrumentDetailTradingResultFragment.getArgs().getResult().getInfo();
            int animation = instrumentDetailTradingResultFragment.getArgs().getResult().getStatus().getAnimation();
            LottieAnimationParam[] customAnimationParam = instrumentDetailTradingResultFragment.getArgs().getResult().getStatus().getCustomAnimationParam();
            ComposerKt.sourceInformationMarkerStart(composer, -1805123160, "CC(remember):InstrumentDetailTradingResultFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(instrumentDetailTradingResultFragment) | composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingResultFragment$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreateView$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0;
                        onCreateView$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0 = InstrumentDetailTradingResultFragment.onCreateView$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(InstrumentDetailTradingResultFragment.this, context);
                        return onCreateView$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentDetailTradingResultFragmentKt.m19588InstrumentDetailTradingContentYLxRjrI(m19713getPageTitleKeyJxLJQgU, animation, customAnimationParam, title, description, info, m12700smithersCeaDx_A, buttonSimpleStyle, (Function0) rememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(InstrumentDetailTradingResultFragment instrumentDetailTradingResultFragment, Context context) {
        if (WhenMappings.$EnumSwitchMapping$0[instrumentDetailTradingResultFragment.getArgs().getResult().getStatus().ordinal()] == 2) {
            instrumentDetailTradingResultFragment.goToRoute(TradingRouting.Start.INSTANCE, TradingPageCommonUI.INSTANCE.getPopEntireBackStack());
        } else {
            AppRouter.navigateTo$default(instrumentDetailTradingResultFragment.getAppRouter(), context, new AppRoute.RouteToPortfolioDetail(instrumentDetailTradingResultFragment.getParentViewModel().getPortfolioId(), instrumentDetailTradingResultFragment.getParentViewModel().getPortfolioName(), null), false, 4, null);
            instrumentDetailTradingResultFragment.finishActivity();
        }
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment, com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.PortfolioInstrument;
    }
}
