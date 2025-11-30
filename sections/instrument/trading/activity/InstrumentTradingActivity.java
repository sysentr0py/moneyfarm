package com.moneyfarm.sections.instrument.trading.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedCallback;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.R;
import com.moneyfarm.domain.entities.trading.TradingTimeInForce;
import com.moneyfarm.navigation.AbsNavigationFlowActivity;
import com.moneyfarm.navigation.routing.Route;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.TradingRouting;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.TradingInstrumentBaseConfig;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import com.moneyfarm.sections.transferisa.TransferIsaViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: InstrumentTradingActivity.kt */
@Metadata(d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0010\b\u0007\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\"\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0015H\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\bR\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/activity/InstrumentTradingActivity;", "Lcom/moneyfarm/navigation/AbsNavigationFlowActivity;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", "<init>", "()V", "isBusyFlow", "Lkotlinx/coroutines/flow/Flow;", "", "()Lkotlinx/coroutines/flow/Flow;", "viewModel", "Lcom/moneyfarm/sections/instrument/trading/activity/InstrumentTradingViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/instrument/trading/activity/InstrumentTradingViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "preventBackCallback", "com/moneyfarm/sections/instrument/trading/activity/InstrumentTradingActivity$preventBackCallback$1", "Lcom/moneyfarm/sections/instrument/trading/activity/InstrumentTradingActivity$preventBackCallback$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestinationChanged", "controller", "Landroidx/navigation/NavController;", FirebaseAnalytics.Param.DESTINATION, "Landroidx/navigation/NavDestination;", "arguments", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentTradingActivity extends AbsNavigationFlowActivity<TradingRouting> {
    public static final String INITIAL_AMOUNT = "initialAmount";
    public static final String INITIAL_LIMIT_PRICE = "initialLimitPrice";
    public static final String INITIAL_QUANTITY = "initialQuantity";
    public static final String INITIAL_TIME_IN_FORCE = "initialTimeInForce";
    public static final String PARAM_INITIAL_ORDER_TYPE = "orderType";
    public static final String PARAM_PORTFOLIO_ID = "portfolioId";
    public static final String PARAM_PORTFOLIO_NAME = "portfolioName";
    public static final String PARAM_PORTFOLIO_PRODUCT_ID = "portfolioProductId";
    public static final String PARAM_STOCK_DETAIL = "stock";
    public static final String PARAM_TYPE = "type";
    private final InstrumentTradingActivity$preventBackCallback$1 preventBackCallback;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity$preventBackCallback$1] */
    public InstrumentTradingActivity() {
        final InstrumentTradingActivity instrumentTradingActivity = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$1;
                viewModel_delegate$lambda$1 = InstrumentTradingActivity.viewModel_delegate$lambda$1(InstrumentTradingActivity.this);
                return viewModel_delegate$lambda$1;
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<InstrumentTradingViewModel>() { // from class: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final InstrumentTradingViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ComponentActivity componentActivity = ComponentActivity.this;
                Qualifier qualifier2 = qualifier;
                Function0 function02 = objArr;
                Function0 function03 = function0;
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                if (function02 == null || (defaultViewModelCreationExtras = (CreationExtras) function02.invoke()) == null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(InstrumentTradingViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(componentActivity), function03, 4, null);
            }
        });
        this.preventBackCallback = new OnBackPressedCallback() { // from class: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity$preventBackCallback$1
            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
            }
        };
    }

    /* compiled from: InstrumentTradingActivity.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jw\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\u0002\u0010#Jw\u0010$\u001a\u00020%2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\u0002\u0010&R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/activity/InstrumentTradingActivity$Companion;", "", "<init>", "()V", "PARAM_PORTFOLIO_PRODUCT_ID", "", "PARAM_PORTFOLIO_ID", TransferIsaViewModel.PARAM_PORTFOLIO_NAME, "PARAM_STOCK_DETAIL", "PARAM_TYPE", "PARAM_INITIAL_ORDER_TYPE", "INITIAL_AMOUNT", "INITIAL_QUANTITY", "INITIAL_LIMIT_PRICE", "INITIAL_TIME_IN_FORCE", "launch", "", "context", "Landroid/content/Context;", InstrumentTradingActivity.PARAM_PORTFOLIO_PRODUCT_ID, "portfolioId", "", "portfolioName", "stockDetailUIModel", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "type", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "initialOrderType", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", InstrumentTradingActivity.INITIAL_AMOUNT, "", InstrumentTradingActivity.INITIAL_QUANTITY, InstrumentTradingActivity.INITIAL_LIMIT_PRICE, InstrumentTradingActivity.INITIAL_TIME_IN_FORCE, "Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;)V", "getIntent", "Landroid/content/Intent;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;)Landroid/content/Intent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void launch$default(Companion companion, Context context, String str, CharSequence charSequence, String str2, StockDetailUIModel stockDetailUIModel, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, TradingOrderTypeConfigUIState.Type type, Double d, Double d2, Double d3, TradingTimeInForce tradingTimeInForce, int i, Object obj) {
            if ((i & 64) != 0) {
                type = null;
            }
            if ((i & 128) != 0) {
                d = null;
            }
            if ((i & 256) != 0) {
                d2 = null;
            }
            if ((i & 512) != 0) {
                d3 = null;
            }
            if ((i & 1024) != 0) {
                tradingTimeInForce = null;
            }
            companion.launch(context, str, charSequence, str2, stockDetailUIModel, instrumentTradingFlowTypeUI, type, d, d2, d3, tradingTimeInForce);
        }

        public final void launch(Context context, String portfolioProductId, CharSequence portfolioId, String portfolioName, StockDetailUIModel stockDetailUIModel, InstrumentTradingFlowTypeUI type, TradingOrderTypeConfigUIState.Type initialOrderType, Double initialAmount, Double initialQuantity, Double initialLimitPrice, TradingTimeInForce initialTimeInForce) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "stockDetailUIModel");
            Intrinsics.checkNotNullParameter(type, "type");
            context.startActivity(getIntent(context, portfolioProductId, portfolioId, portfolioName, stockDetailUIModel, type, initialOrderType, initialAmount, initialQuantity, initialLimitPrice, initialTimeInForce));
        }

        public static /* synthetic */ Intent getIntent$default(Companion companion, Context context, String str, CharSequence charSequence, String str2, StockDetailUIModel stockDetailUIModel, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, TradingOrderTypeConfigUIState.Type type, Double d, Double d2, Double d3, TradingTimeInForce tradingTimeInForce, int i, Object obj) {
            if ((i & 64) != 0) {
                type = null;
            }
            if ((i & 128) != 0) {
                d = null;
            }
            if ((i & 256) != 0) {
                d2 = null;
            }
            if ((i & 512) != 0) {
                d3 = null;
            }
            if ((i & 1024) != 0) {
                tradingTimeInForce = null;
            }
            return companion.getIntent(context, str, charSequence, str2, stockDetailUIModel, instrumentTradingFlowTypeUI, type, d, d2, d3, tradingTimeInForce);
        }

        public final Intent getIntent(Context context, String portfolioProductId, CharSequence portfolioId, String portfolioName, StockDetailUIModel stockDetailUIModel, InstrumentTradingFlowTypeUI type, TradingOrderTypeConfigUIState.Type initialOrderType, Double initialAmount, Double initialQuantity, Double initialLimitPrice, TradingTimeInForce initialTimeInForce) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "stockDetailUIModel");
            Intrinsics.checkNotNullParameter(type, "type");
            Intent putExtra = new Intent(context, (Class<?>) InstrumentTradingActivity.class).putExtra(InstrumentTradingActivity.PARAM_PORTFOLIO_PRODUCT_ID, portfolioProductId).putExtra("portfolioId", portfolioId).putExtra("portfolioName", portfolioName).putExtra(InstrumentTradingActivity.PARAM_STOCK_DETAIL, stockDetailUIModel).putExtra("type", type).putExtra(InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, initialOrderType);
            Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
            if (initialAmount != null) {
                initialAmount.doubleValue();
                putExtra.putExtra(InstrumentTradingActivity.INITIAL_AMOUNT, initialAmount.doubleValue());
            }
            if (initialLimitPrice != null) {
                initialLimitPrice.doubleValue();
                putExtra.putExtra(InstrumentTradingActivity.INITIAL_LIMIT_PRICE, initialLimitPrice.doubleValue());
            }
            if (initialQuantity != null) {
                initialQuantity.doubleValue();
                putExtra.putExtra(InstrumentTradingActivity.INITIAL_QUANTITY, initialQuantity.doubleValue());
            }
            if (initialTimeInForce != null) {
                putExtra.putExtra(InstrumentTradingActivity.INITIAL_TIME_IN_FORCE, initialTimeInForce.getKey());
            }
            return putExtra;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<Boolean> isBusyFlow() {
        final StateFlow<TradingInstrumentBaseConfig> stockDetailUIModelFlow = getViewModel().getStockDetailUIModelFlow();
        return FlowKt.distinctUntilChanged(new Flow<Boolean>() { // from class: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* renamed from: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity$special$$inlined$map$1$2, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity$special$$inlined$map$1$2", f = "InstrumentTradingActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity$special$$inlined$map$1$2$1, reason: invalid class name */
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
                                Boolean boxBoolean = Boxing.boxBoolean(((TradingInstrumentBaseConfig) obj).isBusy());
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
        });
    }

    private final InstrumentTradingViewModel getViewModel() {
        return (InstrumentTradingViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$1(InstrumentTradingActivity instrumentTradingActivity) {
        Bundle extras = instrumentTradingActivity.getIntent().getExtras();
        Intrinsics.checkNotNull(instrumentTradingActivity, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.instrument.trading.TradingRouting>");
        return ParametersHolderKt.parametersOf(extras, instrumentTradingActivity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.navigation.AbsNavigationFlowActivity, com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        InstrumentTradingActivity instrumentTradingActivity = this;
        getOnBackPressedDispatcher().addCallback(instrumentTradingActivity, this.preventBackCallback);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(instrumentTradingActivity), null, null, new InstrumentTradingActivity$onCreate$1(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(instrumentTradingActivity), null, null, new InstrumentTradingActivity$onCreate$2(this, null), 3, null);
        getViewModel().getNavigateLiveData().observe(instrumentTradingActivity, new InstrumentTradingActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreate$lambda$2;
                onCreate$lambda$2 = InstrumentTradingActivity.onCreate$lambda$2(InstrumentTradingActivity.this, (Pair) obj);
                return onCreate$lambda$2;
            }
        }));
        setGraphById(R.navigation.trading_nav, TradingRouting.Start.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$2(InstrumentTradingActivity instrumentTradingActivity, Pair pair) {
        instrumentTradingActivity.goToRoute((Route) pair.getFirst(), (Function1) pair.getSecond());
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.navigation.AbsNavigationFlowActivity, androidx.navigation.NavController.OnDestinationChangedListener
    public void onDestinationChanged(NavController controller, NavDestination destination, Bundle arguments) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(destination, "destination");
        getToolbar().setNavigationIcon(R.drawable.ic_navigation_back);
    }
}
