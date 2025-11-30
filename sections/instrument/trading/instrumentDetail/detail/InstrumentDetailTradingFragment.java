package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.moneyfarm.composeext.effect.EffectHandlerKt;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment;
import com.moneyfarm.sections.instrument.trading.TradingRouting;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel;
import com.moneyfarm.sections.instrument.trading.model.EtpAlert;
import com.moneyfarm.sections.instrument.trading.model.InstrumentAlertErrorTypeUI;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingInputTypeUI;
import com.moneyfarm.sections.instrument.trading.model.MarketAlertModel;
import com.moneyfarm.sections.instrument.trading.model.OrderExpiryConfigModel;
import com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel;
import com.moneyfarm.sections.instrument.trading.model.TradingInstrumentBaseConfig;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel;
import com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragment;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.salesforce.android.smi.remote.internal.adapters.PolymorphicAdapterFactory;
import io.sentry.rrweb.RRWebVideoEvent;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: InstrumentDetailTradingFragment.kt */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0002J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0013H\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0002J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0012\u0010 \u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\b\u0010#\u001a\u00020\u0013H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006$²\u0006\n\u0010%\u001a\u00020&X\u008a\u0084\u0002²\u0006\n\u0010'\u001a\u00020(X\u008a\u0084\u0002²\u0006\u0012\u0010)\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*X\u008a\u0084\u0002²\u0006\n\u0010,\u001a\u00020-X\u008a\u0084\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010/X\u008a\u0084\u0002²\u0006\u0018\u00100\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020-\u0018\u000101X\u008a\u0084\u0002²\u0006\f\u00103\u001a\u0004\u0018\u000104X\u008a\u0084\u0002²\u0006\n\u00105\u001a\u000206X\u008a\u0084\u0002²\u0006\f\u00107\u001a\u0004\u0018\u00010\u001aX\u008a\u0084\u0002²\u0006\n\u00108\u001a\u00020-X\u008a\u0084\u0002²\u0006\n\u00109\u001a\u00020:X\u008a\u0084\u0002²\u0006\n\u0010;\u001a\u00020<X\u008a\u0084\u0002²\u0006\n\u0010=\u001a\u00020:X\u008a\u0084\u0002²\u0006\n\u0010>\u001a\u00020:X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentDetailTradingFragment;", "Lcom/moneyfarm/sections/instrument/trading/TradingAbsNavigationFlowFragment;", "<init>", "()V", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "bondEstimationAmountInfo", "routeError", "errorType", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "showTradingRulesInfo", "addFundsAlert", "addGenericError", "context", "Landroid/content/Context;", "addFxRateAlert", "fxRate", "", "showOrderType", "app_playStoreRelease", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState;", PolymorphicAdapterFactory.NETWORK_INPUT_LABEL, "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "tradingRules", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel;", "isDetailed", "", "tradingEstimate", "Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel;", "marketAlert", "Lkotlin/Pair;", "Lcom/moneyfarm/sections/instrument/trading/model/MarketAlertModel;", "etpAlert", "Lcom/moneyfarm/sections/instrument/trading/model/EtpAlert;", "stockDetail", "Lcom/moneyfarm/sections/instrument/trading/model/TradingInstrumentBaseConfig;", "validationError", "sendOrderEnabled", "limitPrice", "Ljava/math/BigDecimal;", "orderExpiryConfig", "Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "quantity"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailTradingFragment extends TradingAbsNavigationFlowFragment {
    public static final int $stable = 8;

    /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
    private final Lazy mAppRouter;

    /* JADX WARN: Multi-variable type inference failed */
    public InstrumentDetailTradingFragment() {
        final InstrumentDetailTradingFragment instrumentDetailTradingFragment = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = instrumentDetailTradingFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier, objArr);
            }
        });
    }

    private final AppRouter getMAppRouter() {
        return (AppRouter) this.mAppRouter.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1748476250, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreateView$lambda$34$lambda$33;
                onCreateView$lambda$34$lambda$33 = InstrumentDetailTradingFragment.onCreateView$lambda$34$lambda$33(InstrumentDetailTradingFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreateView$lambda$34$lambda$33;
            }
        }));
        return composeView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$34$lambda$33(final InstrumentDetailTradingFragment instrumentDetailTradingFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C39@1978L4775,39@1963L4790:InstrumentDetailTradingFragment.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1748476250, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingFragment.onCreateView.<anonymous>.<anonymous> (InstrumentDetailTradingFragment.kt:39)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1185230814, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingFragment$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$34$lambda$33$lambda$32;
                    onCreateView$lambda$34$lambda$33$lambda$32 = InstrumentDetailTradingFragment.onCreateView$lambda$34$lambda$33$lambda$32(InstrumentDetailTradingFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$34$lambda$33$lambda$32;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$34$lambda$33$lambda$32(final InstrumentDetailTradingFragment instrumentDetailTradingFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C40@2012L4727,40@1996L4743:InstrumentDetailTradingFragment.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1185230814, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailTradingFragment.kt:40)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-2110845182, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$34$lambda$33$lambda$32$lambda$31;
                    onCreateView$lambda$34$lambda$33$lambda$32$lambda$31 = InstrumentDetailTradingFragment.onCreateView$lambda$34$lambda$33$lambda$32$lambda$31(InstrumentDetailTradingFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$34$lambda$33$lambda$32$lambda$31;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$34$lambda$33$lambda$32$lambda$31(final InstrumentDetailTradingFragment instrumentDetailTradingFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C41@2061L7,42@2151L302,42@2089L364,49@2521L29,50@2618L29,51@2723L29,54@2956L49,55@3087L29,56@3188L29,57@3283L29,58@3391L29,59@3505L29,60@3616L29,61@3715L29,62@3828L29,63@3919L29,64@4014L29,65@4102L809,84@5044L15,85@5105L16,86@5165L34,87@5251L22,88@5327L26,108@6393L12,109@6445L27,110@6517L34,111@6594L34,112@6669L30,89@5402L511,100@5963L383,82@4932L1789:InstrumentDetailTradingFragment.kt#ktw3la");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2110845182, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailTradingFragment.kt:41)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Context context = (Context) consume;
            Flow<InstrumentAlertErrorTypeUI> navigateAlertErrorLiveData = instrumentDetailTradingFragment.getParentViewModel().getNavigateAlertErrorLiveData();
            ComposerKt.sourceInformationMarkerStart(composer, -1297651440, "CC(remember):InstrumentDetailTradingFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(instrumentDetailTradingFragment) | composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = (Function2) new InstrumentDetailTradingFragment$onCreateView$1$1$1$1$1$1(instrumentDetailTradingFragment, context, null);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectHandlerKt.handleFlowEffects(navigateAlertErrorLiveData, (Function2) rememberedValue, composer, 0);
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(instrumentDetailTradingFragment.getParentViewModel().getOrderTypeFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            State collectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(instrumentDetailTradingFragment.getParentViewModel().getInputTypeFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            State collectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(instrumentDetailTradingFragment.getParentViewModel().getTradingRulesUIFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            final StateFlow<LiveDataResult<TradingRulesUIModel>> tradingRulesUIFlow = instrumentDetailTradingFragment.getParentViewModel().getTradingRulesUIFlow();
            State collectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(new Flow<Boolean>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingFragment$onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$$inlined$map$1

                /* compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* renamed from: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingFragment$onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$$inlined$map$1$2, reason: invalid class name */
                /* loaded from: classes10.dex */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                    @DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingFragment$onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$$inlined$map$1$2", f = "InstrumentDetailTradingFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                    /* renamed from: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingFragment$onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$$inlined$map$1$2$1, reason: invalid class name */
                    /* loaded from: classes10.dex */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int I$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.$this_unsafeFlow = flowCollector;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        int i;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label -= Integer.MIN_VALUE;
                                Object obj2 = anonymousClass1.result;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                i = anonymousClass1.label;
                                if (i != 0) {
                                    ResultKt.throwOnFailure(obj2);
                                    FlowCollector flowCollector = this.$this_unsafeFlow;
                                    LiveDataResult liveDataResult = (LiveDataResult) obj;
                                    Boolean boxBoolean = Boxing.boxBoolean((liveDataResult instanceof LiveDataResult.Success) && (((LiveDataResult.Success) liveDataResult).getData() instanceof TradingRulesUIModel.Detailed));
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                    anonymousClass1.I$0 = 0;
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(boxBoolean, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } else {
                                    if (i != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    int i2 = anonymousClass1.I$0;
                                    Object obj3 = anonymousClass1.L$2;
                                    Object obj4 = anonymousClass1.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        anonymousClass1 = new AnonymousClass1(continuation);
                        Object obj22 = anonymousClass1.result;
                        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        i = anonymousClass1.label;
                        if (i != 0) {
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                    Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation);
                    return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                }
            }, false, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 48, 14);
            State collectAsStateWithLifecycle5 = FlowExtKt.collectAsStateWithLifecycle(instrumentDetailTradingFragment.getParentViewModel().getTradingEstimateUIFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            State collectAsStateWithLifecycle6 = FlowExtKt.collectAsStateWithLifecycle(instrumentDetailTradingFragment.getParentViewModel().getMarketAlertFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            State collectAsStateWithLifecycle7 = FlowExtKt.collectAsStateWithLifecycle(instrumentDetailTradingFragment.getParentViewModel().getEtpAlertFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            State collectAsStateWithLifecycle8 = FlowExtKt.collectAsStateWithLifecycle(instrumentDetailTradingFragment.getParentViewModel().getStockDetailUIModelFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            State collectAsStateWithLifecycle9 = FlowExtKt.collectAsStateWithLifecycle(instrumentDetailTradingFragment.getParentViewModel().getValidationErrorAlertFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            State collectAsStateWithLifecycle10 = FlowExtKt.collectAsStateWithLifecycle(instrumentDetailTradingFragment.getParentViewModel().getSendOrderEnabledFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            State collectAsStateWithLifecycle11 = FlowExtKt.collectAsStateWithLifecycle(instrumentDetailTradingFragment.getParentViewModel().getLimitPriceFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            State collectAsStateWithLifecycle12 = FlowExtKt.collectAsStateWithLifecycle(instrumentDetailTradingFragment.getParentViewModel().getOrderExpiryConfigFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            InstrumentTradingUiState rememberUiState = InstrumentDetailTradingStateKt.rememberUiState(onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$14(FlowExtKt.collectAsStateWithLifecycle(instrumentDetailTradingFragment.getParentViewModel().getAmountFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7)), onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$15(FlowExtKt.collectAsStateWithLifecycle(instrumentDetailTradingFragment.getParentViewModel().getQuantityFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7)), instrumentDetailTradingFragment.getParentViewModel().getType(), onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$1(collectAsStateWithLifecycle), onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$2(collectAsStateWithLifecycle2), onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$3(collectAsStateWithLifecycle3), onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$5(collectAsStateWithLifecycle4), onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$6(collectAsStateWithLifecycle5), onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$7(collectAsStateWithLifecycle6), onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$8(collectAsStateWithLifecycle7), onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$9(collectAsStateWithLifecycle8), onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$10(collectAsStateWithLifecycle9), onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$11(collectAsStateWithLifecycle10), onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$12(collectAsStateWithLifecycle11), onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$13(collectAsStateWithLifecycle12), composer, 0, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1297559151, "CC(remember):InstrumentDetailTradingFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(instrumentDetailTradingFragment);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = (KFunction) new InstrumentDetailTradingFragment$onCreateView$1$1$1$1$2$1(instrumentDetailTradingFragment);
                composer.updateRememberedValue(rememberedValue2);
            }
            KFunction kFunction = (KFunction) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1297557198, "CC(remember):InstrumentDetailTradingFragment.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(instrumentDetailTradingFragment);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = (KFunction) new InstrumentDetailTradingFragment$onCreateView$1$1$1$1$3$1(instrumentDetailTradingFragment);
                composer.updateRememberedValue(rememberedValue3);
            }
            KFunction kFunction2 = (KFunction) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Object parentViewModel = instrumentDetailTradingFragment.getParentViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, -1297555260, "CC(remember):InstrumentDetailTradingFragment.kt#9igjgp");
            boolean changedInstance4 = composer.changedInstance(parentViewModel);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = (KFunction) new InstrumentDetailTradingFragment$onCreateView$1$1$1$1$4$1(parentViewModel);
                composer.updateRememberedValue(rememberedValue4);
            }
            KFunction kFunction3 = (KFunction) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1297552520, "CC(remember):InstrumentDetailTradingFragment.kt#9igjgp");
            boolean changedInstance5 = composer.changedInstance(instrumentDetailTradingFragment);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = (KFunction) new InstrumentDetailTradingFragment$onCreateView$1$1$1$1$5$1(instrumentDetailTradingFragment);
                composer.updateRememberedValue(rememberedValue5);
            }
            KFunction kFunction4 = (KFunction) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1297550084, "CC(remember):InstrumentDetailTradingFragment.kt#9igjgp");
            boolean changedInstance6 = composer.changedInstance(instrumentDetailTradingFragment);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = (KFunction) new InstrumentDetailTradingFragment$onCreateView$1$1$1$1$6$1(instrumentDetailTradingFragment);
                composer.updateRememberedValue(rememberedValue6);
            }
            KFunction kFunction5 = (KFunction) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1297515986, "CC(remember):InstrumentDetailTradingFragment.kt#9igjgp");
            boolean changedInstance7 = composer.changedInstance(instrumentDetailTradingFragment);
            Object rememberedValue7 = composer.rememberedValue();
            if (changedInstance7 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = (KFunction) new InstrumentDetailTradingFragment$onCreateView$1$1$1$1$7$1(instrumentDetailTradingFragment);
                composer.updateRememberedValue(rememberedValue7);
            }
            KFunction kFunction6 = (KFunction) rememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Object parentViewModel2 = instrumentDetailTradingFragment.getParentViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, -1297514307, "CC(remember):InstrumentDetailTradingFragment.kt#9igjgp");
            boolean changedInstance8 = composer.changedInstance(parentViewModel2);
            Object rememberedValue8 = composer.rememberedValue();
            if (changedInstance8 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = (Function0) new InstrumentDetailTradingFragment$onCreateView$1$1$1$1$8$1(parentViewModel2);
                composer.updateRememberedValue(rememberedValue8);
            }
            Function0 function0 = (Function0) rememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Object parentViewModel3 = instrumentDetailTradingFragment.getParentViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, -1297511996, "CC(remember):InstrumentDetailTradingFragment.kt#9igjgp");
            boolean changedInstance9 = composer.changedInstance(parentViewModel3);
            Object rememberedValue9 = composer.rememberedValue();
            if (changedInstance9 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = (KFunction) new InstrumentDetailTradingFragment$onCreateView$1$1$1$1$9$1(parentViewModel3);
                composer.updateRememberedValue(rememberedValue9);
            }
            KFunction kFunction7 = (KFunction) rememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Object parentViewModel4 = instrumentDetailTradingFragment.getParentViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, -1297509532, "CC(remember):InstrumentDetailTradingFragment.kt#9igjgp");
            boolean changedInstance10 = composer.changedInstance(parentViewModel4);
            Object rememberedValue10 = composer.rememberedValue();
            if (changedInstance10 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = (KFunction) new InstrumentDetailTradingFragment$onCreateView$1$1$1$1$10$1(parentViewModel4);
                composer.updateRememberedValue(rememberedValue10);
            }
            KFunction kFunction8 = (KFunction) rememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Object parentViewModel5 = instrumentDetailTradingFragment.getParentViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, -1297507136, "CC(remember):InstrumentDetailTradingFragment.kt#9igjgp");
            boolean changedInstance11 = composer.changedInstance(parentViewModel5);
            Object rememberedValue11 = composer.rememberedValue();
            if (changedInstance11 || rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = (KFunction) new InstrumentDetailTradingFragment$onCreateView$1$1$1$1$11$1(parentViewModel5);
                composer.updateRememberedValue(rememberedValue11);
            }
            KFunction kFunction9 = (KFunction) rememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0 function02 = (Function0) kFunction;
            Function1 function1 = (Function1) kFunction3;
            Function1 function12 = (Function1) kFunction7;
            Function1 function13 = (Function1) kFunction8;
            Function1 function14 = (Function1) kFunction2;
            Function0 function03 = (Function0) kFunction4;
            Function0 function04 = (Function0) kFunction5;
            ComposerKt.sourceInformationMarkerStart(composer, -1297547199, "CC(remember):InstrumentDetailTradingFragment.kt#9igjgp");
            boolean changedInstance12 = composer.changedInstance(instrumentDetailTradingFragment);
            Object rememberedValue12 = composer.rememberedValue();
            if (changedInstance12 || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingFragment$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$28$lambda$27;
                        onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$28$lambda$27 = InstrumentDetailTradingFragment.onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$28$lambda$27(InstrumentDetailTradingFragment.this);
                        return onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$28$lambda$27;
                    }
                };
                composer.updateRememberedValue(rememberedValue12);
            }
            Function0 function05 = (Function0) rememberedValue12;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1297529375, "CC(remember):InstrumentDetailTradingFragment.kt#9igjgp");
            boolean changedInstance13 = composer.changedInstance(instrumentDetailTradingFragment);
            Object rememberedValue13 = composer.rememberedValue();
            if (changedInstance13 || rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                rememberedValue13 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingFragment$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29;
                        onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29 = InstrumentDetailTradingFragment.onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29(InstrumentDetailTradingFragment.this);
                        return onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29;
                    }
                };
                composer.updateRememberedValue(rememberedValue13);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentDetailTradingScreenKt.InstrumentDetailTradingScreen(rememberUiState, function02, function1, function12, function13, function14, function03, function04, function05, (Function0) rememberedValue13, (Function1) kFunction6, (Function0) kFunction9, function0, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$28$lambda$27(InstrumentDetailTradingFragment instrumentDetailTradingFragment) {
        InstrumentTradingViewModel parentViewModel = instrumentDetailTradingFragment.getParentViewModel();
        NavigationFlow.goToRoute$default(parentViewModel, new TradingRouting.LimitOrder(instrumentDetailTradingFragment.getParentViewModel().getLimitPriceFlow().getValue(), parentViewModel.getStockDetailUIModel(), parentViewModel.getType()), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29(InstrumentDetailTradingFragment instrumentDetailTradingFragment) {
        NavigationFlow.goToRoute$default(instrumentDetailTradingFragment, new TradingRouting.ExpireOrder(instrumentDetailTradingFragment.getParentViewModel().getOrderExpiryConfigFlow().getValue(), instrumentDetailTradingFragment.getParentViewModel().getStockDetailUIModel().getAssetType()), null, 2, null);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        InstrumentTradingOrderTypePickerSheetFragment.Companion companion = InstrumentTradingOrderTypePickerSheetFragment.INSTANCE;
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        companion.collectSelectedOrderType(parentFragmentManager, viewLifecycleOwner, new InstrumentDetailTradingFragment$onViewCreated$1(getParentViewModel()));
    }

    @Override // com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment, com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.PortfolioInstrument;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bondEstimationAmountInfo() {
        TradingEstimateUIModel value = getParentViewModel().getTradingEstimateUIFlow().getValue();
        if (value == null || !(value instanceof TradingEstimateUIModel.Bond)) {
            return;
        }
        NavigationFlow.goToRoute$default(this, new TradingRouting.BondEstimatedAmount((TradingEstimateUIModel.Bond) value), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void routeError(InstrumentAlertErrorTypeUI errorType) {
        AppRoute.RouteToAddMoneyTopUp routeToAddMoneyTopUp;
        if (Intrinsics.areEqual(errorType, InstrumentAlertErrorTypeUI.NoAvailable.INSTANCE) || Intrinsics.areEqual(errorType, InstrumentAlertErrorTypeUI.AmountUnderValue.INSTANCE) || Intrinsics.areEqual(errorType, InstrumentAlertErrorTypeUI.BondBelowMinimumAmount.INSTANCE) || Intrinsics.areEqual(errorType, InstrumentAlertErrorTypeUI.RecurringAmountInsufficient.INSTANCE) || Intrinsics.areEqual(errorType, InstrumentAlertErrorTypeUI.QuantityLessThanMinimum.INSTANCE) || Intrinsics.areEqual(errorType, InstrumentAlertErrorTypeUI.GenericError.INSTANCE) || (errorType instanceof InstrumentAlertErrorTypeUI.NoMultiplesAmount)) {
            routeToAddMoneyTopUp = null;
        } else {
            if (!Intrinsics.areEqual(errorType, InstrumentAlertErrorTypeUI.NoFunds.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            routeToAddMoneyTopUp = new AppRoute.RouteToAddMoneyTopUp(getParentViewModel().getPortfolioId(), null, null, null, null, null, 62, null);
        }
        if (routeToAddMoneyTopUp != null) {
            AppRouter.navigateTo$default(getMAppRouter(), requireContext(), routeToAddMoneyTopUp, false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showTradingRulesInfo() {
        TradingRulesUIModel tradingRulesUIModel;
        LiveDataResult<TradingRulesUIModel> value = getParentViewModel().getTradingRulesUIFlow().getValue();
        LiveDataResult.Success success = value instanceof LiveDataResult.Success ? (LiveDataResult.Success) value : null;
        if (success == null || (tradingRulesUIModel = (TradingRulesUIModel) success.getData()) == null || !(tradingRulesUIModel instanceof TradingRulesUIModel.Detailed)) {
            return;
        }
        NavigationFlow.goToRoute$default(this, new TradingRouting.TradingRulesInfo((TradingRulesUIModel.Detailed) tradingRulesUIModel), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addFundsAlert() {
        TradingAbsNavigationFlowFragment.openBottomInfoView$default(this, null, null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15344getPortfolioAssetsInstrumentTradingModalAddFundsSubtitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15345getPortfolioAssetsInstrumentTradingModalAddFundsTextJxLJQgU(), new MfSParam(MfSParam.Key.Fee.INSTANCE, getParentViewModel().getFeeLabel())), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15343getPortfolioAssetsInstrumentTradingModalAddFundsSubmitJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit addFundsAlert$lambda$38;
                addFundsAlert$lambda$38 = InstrumentDetailTradingFragment.addFundsAlert$lambda$38(InstrumentDetailTradingFragment.this);
                return addFundsAlert$lambda$38;
            }
        }, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addFundsAlert$lambda$38(InstrumentDetailTradingFragment instrumentDetailTradingFragment) {
        AppRouter.navigateTo$default(instrumentDetailTradingFragment.getMAppRouter(), instrumentDetailTradingFragment.requireContext(), new AppRoute.RouteToAddMoneyTopUp(instrumentDetailTradingFragment.getParentViewModel().getPortfolioId(), null, null, null, null, null, 62, null), false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addGenericError(Context context) {
        MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingFragment$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                InstrumentDetailTradingFragment.this.finishActivity();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addFxRateAlert(String fxRate) {
        TradingAbsNavigationFlowFragment.openBottomInfoView$default(this, null, null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15214getPortfolioAssetsInstrumentFxRateComparisonModalTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15213getPortfolioAssetsInstrumentFxRateComparisonModalContentJxLJQgU(), new MfSParam(MfSParam.Key.Conversion.INSTANCE, fxRate)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), null, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showOrderType() {
        NavigationFlow.goToRoute$default(this, new TradingRouting.OrderTypePicker(getParentViewModel().getType(), getParentViewModel().getOrderTypeFlow().getValue()), null, 2, null);
    }

    private static final TradingOrderTypeConfigUIState onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$1(State<TradingOrderTypeConfigUIState> state) {
        return state.getValue();
    }

    private static final InstrumentTradingInputTypeUI onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$2(State<? extends InstrumentTradingInputTypeUI> state) {
        return state.getValue();
    }

    private static final LiveDataResult<TradingRulesUIModel> onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$3(State<? extends LiveDataResult<TradingRulesUIModel>> state) {
        return state.getValue();
    }

    private static final boolean onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$5(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final TradingEstimateUIModel onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$6(State<? extends TradingEstimateUIModel> state) {
        return state.getValue();
    }

    private static final Pair<MarketAlertModel, Boolean> onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$7(State<Pair<MarketAlertModel, Boolean>> state) {
        return state.getValue();
    }

    private static final EtpAlert onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$8(State<EtpAlert> state) {
        return state.getValue();
    }

    private static final TradingInstrumentBaseConfig onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$9(State<TradingInstrumentBaseConfig> state) {
        return state.getValue();
    }

    private static final InstrumentAlertErrorTypeUI onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$10(State<? extends InstrumentAlertErrorTypeUI> state) {
        return state.getValue();
    }

    private static final boolean onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$11(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final BigDecimal onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$12(State<? extends BigDecimal> state) {
        return state.getValue();
    }

    private static final OrderExpiryConfigModel onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$13(State<? extends OrderExpiryConfigModel> state) {
        return state.getValue();
    }

    private static final BigDecimal onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$14(State<? extends BigDecimal> state) {
        return state.getValue();
    }

    private static final BigDecimal onCreateView$lambda$34$lambda$33$lambda$32$lambda$31$lambda$15(State<? extends BigDecimal> state) {
        return state.getValue();
    }
}
