package com.moneyfarm.sections.instrument.order;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.material.ModalBottomSheetKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.navigation.NavArgsLazy;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.composable.BottomSheetEffect;
import com.moneyfarm.sections.instrument.model.InstrumentDetailsPageArgs;
import com.moneyfarm.sections.instrument.order.OrderViewModel;
import com.moneyfarm.sections.instrument.order.model.OrderResultUIModel;
import com.moneyfarm.sections.instrument.order.model.OrderSideEffect;
import com.moneyfarm.sections.instrument.order.navigation.OrderRoute;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InstrumentOrderDetailFragment.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u008a\u0084\u0002²\u0006\u0012\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/InstrumentOrderDetailFragment;", "Lcom/moneyfarm/sections/instrument/order/InstrumentOrderAbsNavigationFlowFragment;", "<init>", "()V", "args", "Lcom/moneyfarm/sections/instrument/order/InstrumentOrderDetailFragmentArgs;", "getArgs", "()Lcom/moneyfarm/sections/instrument/order/InstrumentOrderDetailFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "app_playStoreRelease", "navigationData", "Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute;", "orderResultState", "Lkotlin/Result;", "Lcom/moneyfarm/sections/instrument/order/model/OrderResultUIModel;", "sideEffectState", "Lcom/moneyfarm/sections/instrument/order/model/OrderSideEffect;", "bottomSheetEffect", "Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect;", "state", "Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OrderDetailState;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentOrderDetailFragment extends InstrumentOrderAbsNavigationFlowFragment {
    public static final int $stable = 8;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    private final NavArgsLazy args;

    /* compiled from: InstrumentOrderDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ModalBottomSheetValue.values().length];
            try {
                iArr[ModalBottomSheetValue.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModalBottomSheetValue.Expanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ModalBottomSheetValue.HalfExpanded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public InstrumentOrderDetailFragment() {
        final InstrumentOrderDetailFragment instrumentOrderDetailFragment = this;
        this.args = new NavArgsLazy(Reflection.getOrCreateKotlinClass(InstrumentOrderDetailFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragment$special$$inlined$navArgs$1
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final InstrumentOrderDetailFragmentArgs getArgs() {
        return (InstrumentOrderDetailFragmentArgs) this.args.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1640256890, true, new Function2() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreateView$lambda$23$lambda$22;
                onCreateView$lambda$23$lambda$22 = InstrumentOrderDetailFragment.onCreateView$lambda$23$lambda$22(InstrumentOrderDetailFragment.this, composeView, (Composer) obj, ((Integer) obj2).intValue());
                return onCreateView$lambda$23$lambda$22;
            }
        }));
        return composeView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$23$lambda$22(final InstrumentOrderDetailFragment instrumentOrderDetailFragment, final ComposeView composeView, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C82@4371L4882,82@4356L4897:InstrumentOrderDetailFragment.kt#8og4gu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1640256890, i, -1, "com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragment.onCreateView.<anonymous>.<anonymous> (InstrumentOrderDetailFragment.kt:82)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1807136778, true, new Function2() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragment$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$23$lambda$22$lambda$21;
                    onCreateView$lambda$23$lambda$22$lambda$21 = InstrumentOrderDetailFragment.onCreateView$lambda$23$lambda$22$lambda$21(InstrumentOrderDetailFragment.this, composeView, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$23$lambda$22$lambda$21;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$23$lambda$22$lambda$21(final InstrumentOrderDetailFragment instrumentOrderDetailFragment, final ComposeView composeView, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C83@4405L4834,83@4389L4850:InstrumentOrderDetailFragment.kt#8og4gu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1807136778, i, -1, "com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (InstrumentOrderDetailFragment.kt:83)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(2078068438, true, new Function2() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragment$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$23$lambda$22$lambda$21$lambda$20;
                    onCreateView$lambda$23$lambda$22$lambda$21$lambda$20 = InstrumentOrderDetailFragment.onCreateView$lambda$23$lambda$22$lambda$21$lambda$20(InstrumentOrderDetailFragment.this, composeView, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$23$lambda$22$lambda$21$lambda$20;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$23$lambda$22$lambda$21$lambda$20(final InstrumentOrderDetailFragment instrumentOrderDetailFragment, ComposeView composeView, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C84@4451L79,84@4427L103,88@4601L29,89@4682L155,89@4651L186,95@4910L29,96@4993L500,96@4960L533,108@5620L3,108@5536L87,109@5692L29,144@7705L29,148@7951L416,145@7772L617,159@8444L29,165@8755L29,166@8830L87,172@9104L95,169@8959L94,160@8494L727:InstrumentOrderDetailFragment.kt#8og4gu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2078068438, i, -1, "com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentOrderDetailFragment.kt:84)");
            }
            String id = instrumentOrderDetailFragment.getArgs().getId();
            ComposerKt.sourceInformationMarkerStart(composer, -136022171, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(instrumentOrderDetailFragment);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = (Function2) new InstrumentOrderDetailFragment$onCreateView$1$1$1$1$1$1(instrumentOrderDetailFragment, null);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(id, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer, 0);
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(instrumentOrderDetailFragment.getViewModel().getNavigateLiveData(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            OrderRoute onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$1 = onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$1(collectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(composer, -136014703, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
            boolean changed = composer.changed(collectAsStateWithLifecycle) | composer.changedInstance(instrumentOrderDetailFragment);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = (Function2) new InstrumentOrderDetailFragment$onCreateView$1$1$1$1$2$1(collectAsStateWithLifecycle, instrumentOrderDetailFragment, null);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, composer, 0);
            State collectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(instrumentOrderDetailFragment.getViewModel().getOrderResultState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            Result<OrderResultUIModel> onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$3 = onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$3(collectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(composer, -136004406, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
            boolean changed2 = composer.changed(collectAsStateWithLifecycle2) | composer.changedInstance(instrumentOrderDetailFragment);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = (Function2) new InstrumentOrderDetailFragment$onCreateView$1$1$1$1$3$1(collectAsStateWithLifecycle2, instrumentOrderDetailFragment, null);
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, composer, 0);
            ActivityResultContracts.StartActivityForResult startActivityForResult = new ActivityResultContracts.StartActivityForResult();
            ComposerKt.sourceInformationMarkerStart(composer, -135984839, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragment$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$6$lambda$5;
                        onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$6$lambda$5 = InstrumentOrderDetailFragment.onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$6$lambda$5((ActivityResult) obj);
                        return onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ManagedActivityResultLauncher rememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(startActivityForResult, (Function1) rememberedValue4, composer, 48);
            State collectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(instrumentOrderDetailFragment.getViewModel().getSideEffectFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            OrderSideEffect onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$7 = onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$7(collectAsStateWithLifecycle3);
            if (Intrinsics.areEqual(onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$7, OrderSideEffect.ContactUs.INSTANCE)) {
                AppRouter.navigateTo$default(instrumentOrderDetailFragment.getAppRouter(), composeView.getContext(), new AppRoute.ModalRouteContactUs(null, null, null, false, 15, null), false, 4, null);
            } else if (onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$7 instanceof OrderSideEffect.InstrumentDetails) {
                OrderSideEffect onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$72 = onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$7(collectAsStateWithLifecycle3);
                Intrinsics.checkNotNull(onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$72, "null cannot be cast to non-null type com.moneyfarm.sections.instrument.order.model.OrderSideEffect.InstrumentDetails");
                OrderSideEffect.InstrumentDetails instrumentDetails = (OrderSideEffect.InstrumentDetails) onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$72;
                AppRouter.navigateTo$default(instrumentOrderDetailFragment.getAppRouter(), composeView.getContext(), new AppRoute.RouteToInstrumentDetails(new InstrumentDetailsPageArgs.WithPortfolio(instrumentDetails.getInstrumentId(), instrumentDetails.getPortfolioId(), false, 4, null)), false, 4, null);
            } else if (onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$7 instanceof OrderSideEffect.BuyInstrumentAgain) {
                OrderSideEffect onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$73 = onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$7(collectAsStateWithLifecycle3);
                Intrinsics.checkNotNull(onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$73, "null cannot be cast to non-null type com.moneyfarm.sections.instrument.order.model.OrderSideEffect.BuyInstrumentAgain");
                OrderSideEffect.BuyInstrumentAgain buyInstrumentAgain = (OrderSideEffect.BuyInstrumentAgain) onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$73;
                InstrumentTradingActivity.Companion companion = InstrumentTradingActivity.INSTANCE;
                Context context = composeView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String portfolioId = buyInstrumentAgain.getPortfolioId();
                String str = portfolioId;
                rememberLauncherForActivityResult.launch(companion.getIntent(context, buyInstrumentAgain.getPortfolioProductId(), str, buyInstrumentAgain.getPortfolioName(), buyInstrumentAgain.getStockDetailUIModel(), buyInstrumentAgain.getType(), buyInstrumentAgain.getInitialOrderType(), buyInstrumentAgain.getInitialAmount(), buyInstrumentAgain.getInitialQuantity(), buyInstrumentAgain.getInitialLimitPrice(), buyInstrumentAgain.getInitialTimeInForce()));
            } else if (!Intrinsics.areEqual(onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$7, OrderSideEffect.Idle.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            State collectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(instrumentOrderDetailFragment.getViewModel().getBottomSheetEffect(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            ModalBottomSheetValue modalBottomSheetValue = ModalBottomSheetValue.Hidden;
            ComposerKt.sourceInformationMarkerStart(composer, -135909834, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(instrumentOrderDetailFragment);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragment$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        boolean onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$10$lambda$9;
                        onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$10$lambda$9 = InstrumentOrderDetailFragment.onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$10$lambda$9(InstrumentOrderDetailFragment.this, (ModalBottomSheetValue) obj);
                        return Boolean.valueOf(onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$10$lambda$9);
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(modalBottomSheetValue, null, (Function1) rememberedValue5, true, composer, 3078, 2);
            OrderViewModel.OrderDetailState onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$11 = onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$11(FlowExtKt.collectAsStateWithLifecycle(instrumentOrderDetailFragment.getViewModel().getStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7));
            BottomSheetEffect onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$8 = onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$8(collectAsStateWithLifecycle4);
            String id2 = instrumentOrderDetailFragment.getArgs().getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            ComposerKt.sourceInformationMarkerStart(composer, -135884493, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(instrumentOrderDetailFragment);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragment$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$13$lambda$12;
                        onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$13$lambda$12 = InstrumentOrderDetailFragment.onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$13$lambda$12(InstrumentOrderDetailFragment.this, (String) obj);
                        return onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$13$lambda$12;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            Function1 function1 = (Function1) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -135882035, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
            boolean changedInstance4 = composer.changedInstance(instrumentOrderDetailFragment);
            Object rememberedValue7 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function1() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragment$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$15$lambda$14;
                        onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$15$lambda$14 = InstrumentOrderDetailFragment.onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$15$lambda$14(InstrumentOrderDetailFragment.this, (BottomSheetEffect) obj);
                        return onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$15$lambda$14;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            Function1 function12 = (Function1) rememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -135873259, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
            boolean changedInstance5 = composer.changedInstance(instrumentOrderDetailFragment);
            Object rememberedValue8 = composer.rememberedValue();
            if (changedInstance5 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function0() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragment$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$17$lambda$16;
                        onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$17$lambda$16 = InstrumentOrderDetailFragment.onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$17$lambda$16(InstrumentOrderDetailFragment.this);
                        return onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$17$lambda$16;
                    }
                };
                composer.updateRememberedValue(rememberedValue8);
            }
            Function0 function0 = (Function0) rememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -135877900, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
            boolean changedInstance6 = composer.changedInstance(instrumentOrderDetailFragment);
            Object rememberedValue9 = composer.rememberedValue();
            if (changedInstance6 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function0() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragment$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18;
                        onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18 = InstrumentOrderDetailFragment.onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(InstrumentOrderDetailFragment.this);
                        return onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18;
                    }
                };
                composer.updateRememberedValue(rememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentOrderDetailFragmentKt.InstrumentOrderDetailLayout(onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$11, onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$8, rememberModalBottomSheetState, id2, null, function1, function12, function0, (Function0) rememberedValue9, composer, ModalBottomSheetState.$stable << 6, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$6$lambda$5(ActivityResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$10$lambda$9(InstrumentOrderDetailFragment instrumentOrderDetailFragment, ModalBottomSheetValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i = WhenMappings.$EnumSwitchMapping$0[it.ordinal()];
        if (i == 1) {
            instrumentOrderDetailFragment.getViewModel().updateBottomSheet(BottomSheetEffect.Hide.INSTANCE);
        } else if (i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$13$lambda$12(InstrumentOrderDetailFragment instrumentOrderDetailFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        instrumentOrderDetailFragment.getViewModel().cancelOrder(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$15$lambda$14(InstrumentOrderDetailFragment instrumentOrderDetailFragment, BottomSheetEffect it) {
        Intrinsics.checkNotNullParameter(it, "it");
        instrumentOrderDetailFragment.getViewModel().updateBottomSheet(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(InstrumentOrderDetailFragment instrumentOrderDetailFragment) {
        instrumentOrderDetailFragment.getViewModel().navigateToInstrumentDetail();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$17$lambda$16(InstrumentOrderDetailFragment instrumentOrderDetailFragment) {
        instrumentOrderDetailFragment.getViewModel().navigateToInstrumentTrading();
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.instrument.order.InstrumentOrderAbsNavigationFlowFragment, com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.PortfolioInstrument;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrderRoute onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$1(State<? extends OrderRoute> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result<OrderResultUIModel> onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$3(State<Result<OrderResultUIModel>> state) {
        return state.getValue();
    }

    private static final OrderSideEffect onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$7(State<? extends OrderSideEffect> state) {
        return state.getValue();
    }

    private static final BottomSheetEffect onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$8(State<? extends BottomSheetEffect> state) {
        return state.getValue();
    }

    private static final OrderViewModel.OrderDetailState onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$11(State<? extends OrderViewModel.OrderDetailState> state) {
        return state.getValue();
    }
}
