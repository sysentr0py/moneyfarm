package com.moneyfarm.sections.certificates.buy.quantity;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.interactors.trading.RequestInstrumentTaxDocumentParams;
import com.moneyfarm.core.interactors.trading.RequireW8BenSubmissionUseCase;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.Currency;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.trading.AdvisoryFeesEntity;
import com.moneyfarm.domain.entities.trading.EstimateFeesEntity;
import com.moneyfarm.domain.entities.trading.EstimateFeesRequestEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountTypeEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderCadenceEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.moneyfarm.domain.entities.trading.TradingTypeEntity;
import com.moneyfarm.domain.interactor.trading.GetInstrumentFeesUseCase;
import com.moneyfarm.domain.repository.InstrumentTradingRulesRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.buy.quantity.models.ProductPurchaseState;
import com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase;
import com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel;
import com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesUIModelMapper;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ProductPurchaseViewModel.kt */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001DBE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010&\u001a\u00020'J\b\u0010(\u001a\u00020'H\u0002J\u000e\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020+J\u0010\u0010,\u001a\u00020'2\b\u0010-\u001a\u0004\u0018\u00010.J\u0012\u0010/\u001a\u00020'2\b\b\u0002\u00100\u001a\u000201H\u0002J\u001c\u00102\u001a\b\u0012\u0004\u0012\u0002030\u001b2\u0006\u00104\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u00105J\u001c\u00106\u001a\u000207*\u00020\u00152\u0006\u00108\u001a\u00020.2\u0006\u00109\u001a\u00020+H\u0002J\u001c\u0010:\u001a\u00020\u00152\b\u0010;\u001a\u0004\u0018\u00010%2\b\u0010<\u001a\u0004\u0018\u00010=H\u0002J\u0006\u0010>\u001a\u00020'J\u0006\u0010?\u001a\u00020'J\u001a\u0010@\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u0002010AH\u0082@¢\u0006\u0002\u0010CR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001b0\u0017¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/ProductPurchaseViewModel;", "Lcom/moneyfarm/MfViewModel;", "arguments", "Landroid/os/Bundle;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "getComplexProductMetaDataUseCase", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;", "tradingRulesRepository", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository;", "tradingRulesUIModelMapper", "Lcom/moneyfarm/sections/instrument/trading/tradingRulesInfo/TradingRulesUIModelMapper;", "getInstrumentFeesUseCase", "Lcom/moneyfarm/domain/interactor/trading/GetInstrumentFeesUseCase;", "requireW8BenSubmissionUseCase", "Lcom/moneyfarm/core/interactors/trading/RequireW8BenSubmissionUseCase;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository;Lcom/moneyfarm/sections/instrument/trading/tradingRulesInfo/TradingRulesUIModelMapper;Lcom/moneyfarm/domain/interactor/trading/GetInstrumentFeesUseCase;Lcom/moneyfarm/core/interactors/trading/RequireW8BenSubmissionUseCase;)V", "mPurchaseStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState;", "purchaseStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getPurchaseStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "tradingRulesFlow", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$Rules;", "tradingRulesUIModelMapperOptions", "Lcom/moneyfarm/sections/instrument/trading/tradingRulesInfo/TradingRulesUIModelMapper$Options;", "tradingRulesUIFlow", "Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel;", "getTradingRulesUIFlow", "updateAdvisoryFeesJob", "Lkotlinx/coroutines/Job;", "mInstrumentEntity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "reloadLimits", "", "bindToTradingRules", "onClickSwitcher", "position", "", "onInputChanged", "value", "Ljava/math/BigDecimal;", "updateAdvisoryFees", "debounce", "", "getAdvisoryFees", "Lcom/moneyfarm/domain/entities/trading/AdvisoryFeesEntity;", "state", "(Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInputState", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState;", "newAmount", "newQuantity", "buildInitialState", "complexProduct", "portfolioId", "", "onConfirmOrder", "verifyW8BenEligibility", "internalVerifyW8BenEligibility", "Larrow/core/Either;", "Lcom/moneyfarm/data/network/model/MfError;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductPurchaseViewModel extends MfViewModel {
    public static final long ADVISORY_FEES_REQUEST_DEBOUNCE_MS = 250;
    public static final int AMOUNT_INPUT_MODE_POSITION = 1;
    public static final int QUANTITY_INPUT_MODE_POSITION = 0;
    private final Bundle arguments;
    private final GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase;
    private final GetInstrumentFeesUseCase getInstrumentFeesUseCase;
    private DetailedInstrumentEntity mInstrumentEntity;
    private final MutableStateFlow<ProductPurchaseState> mPurchaseStateFlow;
    private final NavigationFlow<GsRoute> navigationFlow;
    private final StateFlow<ProductPurchaseState> purchaseStateFlow;
    private final RequireW8BenSubmissionUseCase requireW8BenSubmissionUseCase;
    private final StateFlow<LiveDataResult<InstrumentTradingRulesRepository.Rules>> tradingRulesFlow;
    private final InstrumentTradingRulesRepository tradingRulesRepository;
    private final StateFlow<LiveDataResult<TradingRulesUIModel>> tradingRulesUIFlow;
    private final TradingRulesUIModelMapper tradingRulesUIModelMapper;
    private final TradingRulesUIModelMapper.Options tradingRulesUIModelMapperOptions;
    private Job updateAdvisoryFeesJob;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ProductPurchaseViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProductPurchaseState.InputMode.values().length];
            try {
                iArr[ProductPurchaseState.InputMode.QUANTITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductPurchaseState.InputMode.AMOUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ProductPurchaseViewModel(Bundle arguments, NavigationFlow<GsRoute> navigationFlow, GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase, InstrumentTradingRulesRepository tradingRulesRepository, TradingRulesUIModelMapper tradingRulesUIModelMapper, GetInstrumentFeesUseCase getInstrumentFeesUseCase, RequireW8BenSubmissionUseCase requireW8BenSubmissionUseCase) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(getComplexProductMetaDataUseCase, "getComplexProductMetaDataUseCase");
        Intrinsics.checkNotNullParameter(tradingRulesRepository, "tradingRulesRepository");
        Intrinsics.checkNotNullParameter(tradingRulesUIModelMapper, "tradingRulesUIModelMapper");
        Intrinsics.checkNotNullParameter(getInstrumentFeesUseCase, "getInstrumentFeesUseCase");
        Intrinsics.checkNotNullParameter(requireW8BenSubmissionUseCase, "requireW8BenSubmissionUseCase");
        this.arguments = arguments;
        this.navigationFlow = navigationFlow;
        this.getComplexProductMetaDataUseCase = getComplexProductMetaDataUseCase;
        this.tradingRulesRepository = tradingRulesRepository;
        this.tradingRulesUIModelMapper = tradingRulesUIModelMapper;
        this.getInstrumentFeesUseCase = getInstrumentFeesUseCase;
        this.requireW8BenSubmissionUseCase = requireW8BenSubmissionUseCase;
        MutableStateFlow<ProductPurchaseState> MutableStateFlow = StateFlowKt.MutableStateFlow(buildInitialState((DetailedInstrumentEntity) ((Parcelable) BundleCompat.getParcelable(arguments, GsRoute.PRODUCT_DETAIL_KEY, DetailedInstrumentEntity.class)), arguments.getString("portfolioId")));
        this.mPurchaseStateFlow = MutableStateFlow;
        StateFlow<ProductPurchaseState> asStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.purchaseStateFlow = asStateFlow;
        ProductPurchaseViewModel productPurchaseViewModel = this;
        StateFlow<LiveDataResult<InstrumentTradingRulesRepository.Rules>> stateIn = FlowKt.stateIn(tradingRulesRepository.getRulesFlow(), ViewModelKt.getViewModelScope(productPurchaseViewModel), SharingStarted.INSTANCE.getEagerly(), null);
        this.tradingRulesFlow = stateIn;
        boolean z = true;
        boolean z2 = false;
        this.tradingRulesUIModelMapperOptions = new TradingRulesUIModelMapper.Options(z, z2, 2, null);
        final StateFlow<LiveDataResult<InstrumentTradingRulesRepository.Rules>> stateFlow = stateIn;
        this.tradingRulesUIFlow = FlowKt.stateIn(new Flow<LiveDataResult<TradingRulesUIModel>>() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseViewModel$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* renamed from: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseViewModel$special$$inlined$map$1$2, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ ProductPurchaseViewModel this$0;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseViewModel$special$$inlined$map$1$2", f = "ProductPurchaseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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

                public AnonymousClass2(FlowCollector flowCollector, ProductPurchaseViewModel productPurchaseViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = productPurchaseViewModel;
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
                    TradingRulesUIModelMapper tradingRulesUIModelMapper;
                    TradingRulesUIModelMapper.Options options;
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
                                tradingRulesUIModelMapper = this.this$0.tradingRulesUIModelMapper;
                                options = this.this$0.tradingRulesUIModelMapperOptions;
                                LiveDataResult<TradingRulesUIModel> map = tradingRulesUIModelMapper.map((LiveDataResult) obj, options);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(map, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super LiveDataResult<TradingRulesUIModel>> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, this), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        }, ViewModelKt.getViewModelScope(productPurchaseViewModel), SharingStarted.INSTANCE.getEagerly(), null);
        Companion companion = INSTANCE;
        companion.setBaseData(tradingRulesRepository, arguments);
        companion.setTradingConfig(tradingRulesRepository, asStateFlow.getValue());
        bindToTradingRules();
        updateAdvisoryFees(false);
    }

    /* compiled from: ProductPurchaseViewModel.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\u00020\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0014\u0010\u000f\u001a\u00020\u000b*\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\t\u0010\u0003¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/ProductPurchaseViewModel$Companion;", "", "<init>", "()V", "QUANTITY_INPUT_MODE_POSITION", "", "AMOUNT_INPUT_MODE_POSITION", "ADVISORY_FEES_REQUEST_DEBOUNCE_MS", "", "getADVISORY_FEES_REQUEST_DEBOUNCE_MS$annotations", "setBaseData", "", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository;", "arguments", "Landroid/os/Bundle;", "setTradingConfig", "state", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {

        /* compiled from: ProductPurchaseViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ProductPurchaseState.InputMode.values().length];
                try {
                    iArr[ProductPurchaseState.InputMode.QUANTITY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ProductPurchaseState.InputMode.AMOUNT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getADVISORY_FEES_REQUEST_DEBOUNCE_MS$annotations() {
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setBaseData(InstrumentTradingRulesRepository instrumentTradingRulesRepository, Bundle bundle) {
            String string = bundle.getString("portfolioId");
            if (string == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            Parcelable parcelable = (Parcelable) BundleCompat.getParcelable(bundle, GsRoute.PRODUCT_DETAIL_KEY, DetailedInstrumentEntity.class);
            if (parcelable != null) {
                instrumentTradingRulesRepository.setBaseData(new InstrumentTradingRulesRepository.BaseTradingData(string, ((DetailedInstrumentEntity) parcelable).getId(), TradingSideEntity.Buy, TradingOrderCadenceEntity.ONE_OFF));
                return;
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setTradingConfig(InstrumentTradingRulesRepository instrumentTradingRulesRepository, ProductPurchaseState productPurchaseState) {
            TradingAmountTypeEntity tradingAmountTypeEntity;
            int i = WhenMappings.$EnumSwitchMapping$0[productPurchaseState.getInputMode().ordinal()];
            if (i == 1) {
                tradingAmountTypeEntity = TradingAmountTypeEntity.Quantity;
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                tradingAmountTypeEntity = TradingAmountTypeEntity.Money;
            }
            instrumentTradingRulesRepository.setTradingConfig(InstrumentTradingRulesRepository.TradingConfig.Market.m11261boximpl(InstrumentTradingRulesRepository.TradingConfig.Market.m11262constructorimpl(tradingAmountTypeEntity)));
        }
    }

    public final StateFlow<ProductPurchaseState> getPurchaseStateFlow() {
        return this.purchaseStateFlow;
    }

    public final StateFlow<LiveDataResult<TradingRulesUIModel>> getTradingRulesUIFlow() {
        return this.tradingRulesUIFlow;
    }

    public final void reloadLimits() {
        this.tradingRulesRepository.retry();
    }

    private final void bindToTradingRules() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductPurchaseViewModel$bindToTradingRules$1(this, null), 3, null);
    }

    public final void onClickSwitcher(int position) {
        ProductPurchaseState.InputMode inputMode;
        int i = position;
        MutableStateFlow<ProductPurchaseState> mutableStateFlow = this.mPurchaseStateFlow;
        while (true) {
            ProductPurchaseState value = mutableStateFlow.getValue();
            ProductPurchaseState productPurchaseState = value;
            BigDecimal valueOf = BigDecimal.valueOf(productPurchaseState.getQuantity());
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            BigDecimal multiply = valueOf.multiply(productPurchaseState.getPricePerUnit());
            Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
            if (i == 0) {
                inputMode = ProductPurchaseState.InputMode.QUANTITY;
            } else if (i == 1) {
                inputMode = ProductPurchaseState.InputMode.AMOUNT;
            } else {
                throw new IllegalStateException("Unsupported position " + i);
            }
            if (mutableStateFlow.compareAndSet(value, ProductPurchaseState.copy$default(productPurchaseState, null, null, null, null, null, null, 0, multiply, inputMode, getInputState(productPurchaseState, multiply, productPurchaseState.getQuantity()), false, false, null, 7295, null))) {
                INSTANCE.setTradingConfig(this.tradingRulesRepository, this.purchaseStateFlow.getValue());
                updateAdvisoryFees$default(this, false, 1, null);
                return;
            }
            i = position;
        }
    }

    public final void onInputChanged(BigDecimal value) {
        ProductPurchaseState value2;
        ProductPurchaseState productPurchaseState;
        BigDecimal bigDecimal;
        int i;
        BigDecimal ZERO;
        MutableStateFlow<ProductPurchaseState> mutableStateFlow = this.mPurchaseStateFlow;
        do {
            value2 = mutableStateFlow.getValue();
            productPurchaseState = value2;
            BigDecimal pricePerUnit = productPurchaseState.getPricePerUnit();
            int i2 = WhenMappings.$EnumSwitchMapping$0[productPurchaseState.getInputMode().ordinal()];
            if (i2 == 1) {
                int intValue = value != null ? value.intValue() : 0;
                BigDecimal valueOf = BigDecimal.valueOf(intValue);
                Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                BigDecimal multiply = pricePerUnit.multiply(valueOf);
                Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
                bigDecimal = multiply;
                i = intValue;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                if (value == null) {
                    ZERO = BigDecimal.ZERO;
                    Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
                } else {
                    ZERO = value;
                }
                i = ZERO.divide(pricePerUnit, RoundingMode.FLOOR).intValue();
                bigDecimal = ZERO;
            }
        } while (!mutableStateFlow.compareAndSet(value2, ProductPurchaseState.copy$default(productPurchaseState, null, null, null, null, null, null, i, bigDecimal, null, getInputState(productPurchaseState, bigDecimal, i), false, false, null, 7487, null)));
        updateAdvisoryFees$default(this, false, 1, null);
    }

    static /* synthetic */ void updateAdvisoryFees$default(ProductPurchaseViewModel productPurchaseViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        productPurchaseViewModel.updateAdvisoryFees(z);
    }

    private final void updateAdvisoryFees(boolean debounce) {
        Job launch$default;
        Job job = this.updateAdvisoryFeesJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductPurchaseViewModel$updateAdvisoryFees$1(this, debounce, null), 3, null);
        this.updateAdvisoryFeesJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getAdvisoryFees(ProductPurchaseState productPurchaseState, Continuation<? super LiveDataResult<AdvisoryFeesEntity>> continuation) {
        ProductPurchaseViewModel$getAdvisoryFees$1 productPurchaseViewModel$getAdvisoryFees$1;
        int i;
        TradingAmountEntity tradingAmountEntity;
        Either either;
        if (continuation instanceof ProductPurchaseViewModel$getAdvisoryFees$1) {
            productPurchaseViewModel$getAdvisoryFees$1 = (ProductPurchaseViewModel$getAdvisoryFees$1) continuation;
            if ((productPurchaseViewModel$getAdvisoryFees$1.label & Integer.MIN_VALUE) != 0) {
                productPurchaseViewModel$getAdvisoryFees$1.label -= Integer.MIN_VALUE;
                Object obj = productPurchaseViewModel$getAdvisoryFees$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = productPurchaseViewModel$getAdvisoryFees$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    GetInstrumentFeesUseCase getInstrumentFeesUseCase = this.getInstrumentFeesUseCase;
                    String portfolioId = productPurchaseState.getPortfolioId();
                    String instrumentId = productPurchaseState.getInstrumentId();
                    TradingSideEntity tradingSideEntity = TradingSideEntity.Buy;
                    TradingTypeEntity tradingTypeEntity = TradingTypeEntity.Market;
                    int i2 = WhenMappings.$EnumSwitchMapping$0[productPurchaseState.getInputMode().ordinal()];
                    if (i2 == 1) {
                        tradingAmountEntity = new TradingAmountEntity(TradingAmountTypeEntity.Quantity, productPurchaseState.getQuantity());
                    } else {
                        if (i2 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        tradingAmountEntity = new TradingAmountEntity(TradingAmountTypeEntity.Money, productPurchaseState.getAmount().doubleValue());
                    }
                    EstimateFeesRequestEntity estimateFeesRequestEntity = new EstimateFeesRequestEntity(portfolioId, instrumentId, null, tradingSideEntity, tradingTypeEntity, tradingAmountEntity, TradingOrderCadenceEntity.ONE_OFF);
                    productPurchaseViewModel$getAdvisoryFees$1.L$0 = SpillingKt.nullOutSpilledVariable(productPurchaseState);
                    productPurchaseViewModel$getAdvisoryFees$1.label = 1;
                    obj = getInstrumentFeesUseCase.execute2(estimateFeesRequestEntity, (Continuation<? super Either<? extends MfErrorEntity, EstimateFeesEntity>>) productPurchaseViewModel$getAdvisoryFees$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    AdvisoryFeesEntity advisoryFee = ((EstimateFeesEntity) ((Either.Right) either).getValue()).getAdvisoryFee();
                    if (advisoryFee == null) {
                        BigDecimal ZERO = BigDecimal.ZERO;
                        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
                        BigDecimal ZERO2 = BigDecimal.ZERO;
                        Intrinsics.checkNotNullExpressionValue(ZERO2, "ZERO");
                        advisoryFee = new AdvisoryFeesEntity(null, ZERO, ZERO2);
                    }
                    return new LiveDataResult.Success(advisoryFee);
                }
                if (either instanceof Either.Left) {
                    return new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue());
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        productPurchaseViewModel$getAdvisoryFees$1 = new ProductPurchaseViewModel$getAdvisoryFees$1(this, continuation);
        Object obj2 = productPurchaseViewModel$getAdvisoryFees$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = productPurchaseViewModel$getAdvisoryFees$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductPurchaseState.InputState getInputState(ProductPurchaseState productPurchaseState, BigDecimal bigDecimal, int i) {
        ProductPurchaseState.TradingLimits tradingLimits;
        ProductPurchaseState.InputState.Valid valid;
        LiveDataResult<ProductPurchaseState.TradingLimits> limits = productPurchaseState.getLimits();
        LiveDataResult.Success success = limits instanceof LiveDataResult.Success ? (LiveDataResult.Success) limits : null;
        if (success != null && (tradingLimits = (ProductPurchaseState.TradingLimits) success.getData()) != null) {
            if (tradingLimits.getMaxSuitableInvestmentAmount().signum() == 0) {
                valid = ProductPurchaseState.InputState.NoAllowanceInsufficientRequirements.INSTANCE;
            } else if (bigDecimal.signum() == 0) {
                valid = ProductPurchaseState.InputState.NoInput.INSTANCE;
            } else {
                long j = i;
                BigDecimal valueOf = BigDecimal.valueOf(j);
                Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                if (valueOf.compareTo(productPurchaseState.getLotSize()) < 0) {
                    valid = ProductPurchaseState.InputState.LowQuantity.INSTANCE;
                } else {
                    BigDecimal valueOf2 = BigDecimal.valueOf(j);
                    Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
                    BigDecimal remainder = valueOf2.remainder(productPurchaseState.getLotSize());
                    Intrinsics.checkNotNullExpressionValue(remainder, "remainder(...)");
                    if (remainder.signum() != 0) {
                        valid = new ProductPurchaseState.InputState.InvalidMultiple(productPurchaseState.getLotSize());
                    } else if (bigDecimal.compareTo(tradingLimits.getAvailableCash()) > 0) {
                        valid = ProductPurchaseState.InputState.NotEnoughCash.INSTANCE;
                    } else {
                        BigDecimal valueOf3 = BigDecimal.valueOf(j);
                        Intrinsics.checkNotNullExpressionValue(valueOf3, "valueOf(...)");
                        if (valueOf3.compareTo(tradingLimits.getMinimumInvestmentQuantity()) < 0) {
                            valid = new ProductPurchaseState.InputState.BelowMinimumAmount(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bigDecimal, false, null, 6, null));
                        } else if (bigDecimal.compareTo(tradingLimits.getMaxAllowedInvestmentAmount()) > 0) {
                            valid = ProductPurchaseState.InputState.AboveMaxAllowance.INSTANCE;
                        } else if (i == 0) {
                            valid = ProductPurchaseState.InputState.NoInput.INSTANCE;
                        } else {
                            valid = ProductPurchaseState.InputState.Valid.INSTANCE;
                        }
                    }
                }
            }
            if (valid != null) {
                return valid;
            }
        }
        return ProductPurchaseState.InputState.NoInput.INSTANCE;
    }

    private final ProductPurchaseState buildInitialState(DetailedInstrumentEntity complexProduct, String portfolioId) {
        BigDecimal bigDecimal;
        GetComplexProductMetaDataUseCase.Meta<Double> lotSize;
        if (complexProduct == null || portfolioId == null) {
            throw new IllegalStateException("certificate and portfolioId cannot be null");
        }
        GetComplexProductMetaDataUseCase.ComplexProductCommon invoke = this.getComplexProductMetaDataUseCase.invoke(complexProduct);
        GetComplexProductMetaDataUseCase.Meta<BigDecimal> tradablePricePerUnit = invoke.getTradablePricePerUnit();
        if (tradablePricePerUnit == null) {
            throw new IllegalStateException("Price cannot be null");
        }
        this.mInstrumentEntity = complexProduct;
        String id = complexProduct.getId();
        BigDecimal raw = tradablePricePerUnit.getRaw();
        GetComplexProductMetaDataUseCase.BondMetaData bondMetaData = invoke instanceof GetComplexProductMetaDataUseCase.BondMetaData ? (GetComplexProductMetaDataUseCase.BondMetaData) invoke : null;
        if (bondMetaData == null || (lotSize = bondMetaData.getLotSize()) == null || (bigDecimal = BigDecimal.valueOf(lotSize.getRaw().doubleValue())) == null) {
            bigDecimal = BigDecimal.ONE;
        }
        BigDecimal bigDecimal2 = bigDecimal;
        Intrinsics.checkNotNull(bigDecimal2);
        ProductPurchaseState.Header header = new ProductPurchaseState.Header(complexProduct.getName(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13152getCertificateBuyPageDetailsCertificateInfoPriceJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, tradablePricePerUnit.getFormatted())), complexProduct.getLogo());
        BigDecimal ZERO = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        return new ProductPurchaseState(portfolioId, id, raw, bigDecimal2, null, header, 0, ZERO, ProductPurchaseState.InputMode.QUANTITY, ProductPurchaseState.InputState.NoInput.INSTANCE, false, false, new LiveDataResult.Loading(false, null, 3, null), 2048, null);
    }

    public final void onConfirmOrder() {
        ProductPurchaseState value = this.purchaseStateFlow.getValue();
        NavigationFlow<GsRoute> navigationFlow = this.navigationFlow;
        String portfolioId = value.getPortfolioId();
        int quantity = value.getQuantity();
        DetailedInstrumentEntity detailedInstrumentEntity = this.mInstrumentEntity;
        if (detailedInstrumentEntity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentEntity");
            detailedInstrumentEntity = null;
        }
        LiveDataResult<AdvisoryFeesEntity> advisoryFees = value.getAdvisoryFees();
        LiveDataResult.Success success = advisoryFees instanceof LiveDataResult.Success ? (LiveDataResult.Success) advisoryFees : null;
        NavigationFlow.goToRoute$default(navigationFlow, new GsRoute.ProductReview(detailedInstrumentEntity, portfolioId, quantity, success != null ? (AdvisoryFeesEntity) success.getData() : null), null, 2, null);
    }

    public final void verifyW8BenEligibility() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductPurchaseViewModel$verifyW8BenEligibility$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object internalVerifyW8BenEligibility(Continuation<? super Either<MfError, Boolean>> continuation) {
        ProductPurchaseViewModel$internalVerifyW8BenEligibility$1 productPurchaseViewModel$internalVerifyW8BenEligibility$1;
        int i;
        boolean z;
        DefaultRaise defaultRaise;
        Throwable th;
        RaiseCancellationException e;
        if (continuation instanceof ProductPurchaseViewModel$internalVerifyW8BenEligibility$1) {
            productPurchaseViewModel$internalVerifyW8BenEligibility$1 = (ProductPurchaseViewModel$internalVerifyW8BenEligibility$1) continuation;
            if ((productPurchaseViewModel$internalVerifyW8BenEligibility$1.label & Integer.MIN_VALUE) != 0) {
                productPurchaseViewModel$internalVerifyW8BenEligibility$1.label -= Integer.MIN_VALUE;
                Object obj = productPurchaseViewModel$internalVerifyW8BenEligibility$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = productPurchaseViewModel$internalVerifyW8BenEligibility$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    z = false;
                    DefaultRaise defaultRaise2 = new DefaultRaise(false);
                    try {
                        DefaultRaise defaultRaise3 = defaultRaise2;
                        DetailedInstrumentEntity detailedInstrumentEntity = (DetailedInstrumentEntity) ((Parcelable) BundleCompat.getParcelable(this.arguments, GsRoute.PRODUCT_DETAIL_KEY, DetailedInstrumentEntity.class));
                        Currency currency = null;
                        String id = detailedInstrumentEntity != null ? detailedInstrumentEntity.getId() : null;
                        if (id == null) {
                            defaultRaise = defaultRaise2;
                            return new Either.Right(Boxing.boxBoolean(z));
                        }
                        DetailedInstrumentEntity detailedInstrumentEntity2 = this.mInstrumentEntity;
                        if (detailedInstrumentEntity2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentEntity");
                            detailedInstrumentEntity2 = null;
                        }
                        String currency2 = detailedInstrumentEntity2.getCurrency();
                        Currency[] values = Currency.values();
                        int length = values.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                break;
                            }
                            Currency currency3 = values[i2];
                            Currency currency4 = currency3;
                            if (currency2 != null && StringsKt.equals(currency2, currency4.getKey(), true)) {
                                currency = currency3;
                                break;
                            }
                            i2++;
                        }
                        Currency currency5 = currency;
                        if (currency5 == null) {
                            currency5 = Currency.Undefined;
                        }
                        ?? r6 = currency5 == Currency.USD ? 1 : 0;
                        RequireW8BenSubmissionUseCase requireW8BenSubmissionUseCase = this.requireW8BenSubmissionUseCase;
                        RequestInstrumentTaxDocumentParams requestInstrumentTaxDocumentParams = new RequestInstrumentTaxDocumentParams(id, r6);
                        productPurchaseViewModel$internalVerifyW8BenEligibility$1.L$0 = defaultRaise2;
                        productPurchaseViewModel$internalVerifyW8BenEligibility$1.L$1 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
                        productPurchaseViewModel$internalVerifyW8BenEligibility$1.L$2 = SpillingKt.nullOutSpilledVariable(id);
                        productPurchaseViewModel$internalVerifyW8BenEligibility$1.L$3 = SpillingKt.nullOutSpilledVariable(id);
                        productPurchaseViewModel$internalVerifyW8BenEligibility$1.I$0 = 0;
                        productPurchaseViewModel$internalVerifyW8BenEligibility$1.I$1 = 0;
                        productPurchaseViewModel$internalVerifyW8BenEligibility$1.I$2 = 0;
                        productPurchaseViewModel$internalVerifyW8BenEligibility$1.I$3 = 0;
                        productPurchaseViewModel$internalVerifyW8BenEligibility$1.I$4 = 0;
                        productPurchaseViewModel$internalVerifyW8BenEligibility$1.I$5 = r6;
                        productPurchaseViewModel$internalVerifyW8BenEligibility$1.label = 1;
                        Object execute2 = requireW8BenSubmissionUseCase.execute2(requestInstrumentTaxDocumentParams, (Continuation<? super Either<? extends MfErrorEntity, Boolean>>) productPurchaseViewModel$internalVerifyW8BenEligibility$1);
                        if (execute2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        defaultRaise = defaultRaise2;
                        obj = execute2;
                    } catch (RaiseCancellationException e2) {
                        defaultRaise = defaultRaise2;
                        e = e2;
                        defaultRaise.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    } catch (Throwable th2) {
                        defaultRaise = defaultRaise2;
                        th = th2;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i3 = productPurchaseViewModel$internalVerifyW8BenEligibility$1.I$5;
                    int i4 = productPurchaseViewModel$internalVerifyW8BenEligibility$1.I$4;
                    int i5 = productPurchaseViewModel$internalVerifyW8BenEligibility$1.I$3;
                    int i6 = productPurchaseViewModel$internalVerifyW8BenEligibility$1.I$2;
                    int i7 = productPurchaseViewModel$internalVerifyW8BenEligibility$1.I$1;
                    int i8 = productPurchaseViewModel$internalVerifyW8BenEligibility$1.I$0;
                    defaultRaise = (DefaultRaise) productPurchaseViewModel$internalVerifyW8BenEligibility$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (RaiseCancellationException e3) {
                        e = e3;
                        defaultRaise.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    } catch (Throwable th3) {
                        th = th3;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                z = Intrinsics.areEqual(((Either) obj).getOrNull(), Boxing.boxBoolean(true));
                return new Either.Right(Boxing.boxBoolean(z));
            }
        }
        productPurchaseViewModel$internalVerifyW8BenEligibility$1 = new ProductPurchaseViewModel$internalVerifyW8BenEligibility$1(this, continuation);
        Object obj2 = productPurchaseViewModel$internalVerifyW8BenEligibility$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = productPurchaseViewModel$internalVerifyW8BenEligibility$1.label;
        if (i != 0) {
        }
        z = Intrinsics.areEqual(((Either) obj2).getOrNull(), Boxing.boxBoolean(true));
        return new Either.Right(Boxing.boxBoolean(z));
    }
}
