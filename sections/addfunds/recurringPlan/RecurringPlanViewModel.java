package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.ActiveRecurringPayment;
import com.moneyfarm.domain.entities.payment.PaymentOrderPaymentMethodDetailsEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.trading.RecurringOrderStatusEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrdersSummaryEntity;
import com.moneyfarm.domain.interactor.portfolio.FindXOProductPortfolioUseCase;
import com.moneyfarm.domain.interactor.recurringOrder.GetRecurringPlanPaymentsUseCase;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanIntent;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUiState;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRootArgs;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: RecurringPlanViewModel.kt */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001dBG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J2\u0010/\u001a\u0014\u0012\u0004\u0012\u000201\u0012\n\u0012\b\u0012\u0004\u0012\u00020302002\b\u00104\u001a\u0004\u0018\u00010\u00032\u0006\u00105\u001a\u000206H\u0082@¢\u0006\u0002\u00107J\u0006\u00108\u001a\u000209J\u0012\u0010:\u001a\u0004\u0018\u00010;H\u0080@¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\u0002092\u0006\u0010?\u001a\u00020@H\u0000¢\u0006\u0002\bAJ\u0006\u0010B\u001a\u000209J\u0015\u0010C\u001a\u00020,2\u0006\u0010D\u001a\u00020'H\u0000¢\u0006\u0002\bEJ\u0015\u0010F\u001a\u00020G2\u0006\u0010D\u001a\u00020'H\u0000¢\u0006\u0002\bHJ\u0015\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020'H\u0000¢\u0006\u0002\bLJ[\u0010M\u001a\u00020N2\b\u00104\u001a\u0004\u0018\u00010\u00032\b\u0010O\u001a\u0004\u0018\u00010\u00032\f\u0010P\u001a\b\u0012\u0004\u0012\u0002030Q2\b\u0010R\u001a\u0004\u0018\u00010S2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020U0Q2\b\u0010V\u001a\u0004\u0018\u0001032\b\u0010W\u001a\u0004\u0018\u00010XH\u0000¢\u0006\u0002\bYJ-\u0010Z\u001a\u00020[2\u0006\u00104\u001a\u00020\u00032\u0006\u0010O\u001a\u00020\u00032\u0006\u0010\\\u001a\u00020]2\u0006\u0010W\u001a\u00020XH\u0000¢\u0006\u0002\b^J)\u0010_\u001a\u00020@2\b\u0010V\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u00020\u00032\b\u0010`\u001a\u0004\u0018\u00010]H\u0000¢\u0006\u0002\baJ\u0010\u0010b\u001a\u0002092\u0006\u0010c\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006e"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel;", "Landroidx/lifecycle/ViewModel;", "productId", "", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "paymentRepository", "Lcom/moneyfarm/domain/repository/PaymentRepository;", "findXOProductPortfolioUseCase", "Lcom/moneyfarm/domain/interactor/portfolio/FindXOProductPortfolioUseCase;", "getRecurringPlanPaymentsUseCase", "Lcom/moneyfarm/domain/interactor/recurringOrder/GetRecurringPlanPaymentsUseCase;", "recurringPlanMapper", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanMapper;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/domain/repository/PaymentRepository;Lcom/moneyfarm/domain/interactor/portfolio/FindXOProductPortfolioUseCase;Lcom/moneyfarm/domain/interactor/recurringOrder/GetRecurringPlanPaymentsUseCase;Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanMapper;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "productEntity", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "getProductEntity$app_playStoreRelease", "()Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "newUserMode", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$XoPacNewUsersCta$Value;", "getNewUserMode$app_playStoreRelease", "()Lcom/moneyfarm/core/facilities/featureproviding/Feature$XoPacNewUsersCta$Value;", "newUserMode$delegate", "Lkotlin/Lazy;", "_effects", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanEffect;", "effects", "Lkotlinx/coroutines/flow/Flow;", "getEffects", "()Lkotlinx/coroutines/flow/Flow;", "internalState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal;", "getInternalState$app_playStoreRelease", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "fetchRecurringOrders", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "portfolioId", "pageSize", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchInitialData", "", "portfolioOrNull", "Lcom/moneyfarm/domain/entities/account/AccountEntity$PortfolioPreview;", "portfolioOrNull$app_playStoreRelease", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onIntent", "intent", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "onIntent$app_playStoreRelease", "trackRecurringPlan", "mapToUiState", "internalData", "mapToUiState$app_playStoreRelease", "stateIsEmpty", "", "stateIsEmpty$app_playStoreRelease", "emptyStateBanner", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$EmptyStateBanner;", "internal", "emptyStateBanner$app_playStoreRelease", "recurringPlan", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success;", "portfolioName", "tradingOrders", "", "totalTrading", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrdersSummaryEntity;", "payments", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "firstTradingEntity", "bottomSheet", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal$BottomSheet;", "recurringPlan$app_playStoreRelease", "mapBottomSheet", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet;", "regularPlanAmount", "Ljava/math/BigDecimal;", "mapBottomSheet$app_playStoreRelease", "createPaymentIntent", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "createPaymentIntent$app_playStoreRelease", "deletePayment", "id", "Internal", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringPlanViewModel extends ViewModel {
    public static final int $stable = 8;
    private final Channel<RecurringPlanEffect> _effects;
    private final Datamanager dataManager;
    private final Flow<RecurringPlanEffect> effects;
    private final FindXOProductPortfolioUseCase findXOProductPortfolioUseCase;
    private final GetRecurringPlanPaymentsUseCase getRecurringPlanPaymentsUseCase;
    private final MutableStateFlow<Internal> internalState;

    /* renamed from: newUserMode$delegate, reason: from kotlin metadata */
    private final Lazy newUserMode;
    private final PaymentRepository paymentRepository;
    private final String productId;
    private final RecurringPlanMapper recurringPlanMapper;
    private final Trackers trackers;
    private final TradingRepository tradingRepository;
    private final StateFlow<RecurringPlanUiState> uiState;

    /* compiled from: RecurringPlanViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[XOProductEntity.values().length];
            try {
                iArr[XOProductEntity.Isa.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XOProductEntity.Gia.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Feature.XoPacNewUsersCta.Value.values().length];
            try {
                iArr2[Feature.XoPacNewUsersCta.Value.OpenAccount.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Feature.XoPacNewUsersCta.Value.Discover.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public RecurringPlanViewModel(String productId, TradingRepository tradingRepository, PaymentRepository paymentRepository, FindXOProductPortfolioUseCase findXOProductPortfolioUseCase, GetRecurringPlanPaymentsUseCase getRecurringPlanPaymentsUseCase, RecurringPlanMapper recurringPlanMapper, Datamanager dataManager, Trackers trackers) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        Intrinsics.checkNotNullParameter(paymentRepository, "paymentRepository");
        Intrinsics.checkNotNullParameter(findXOProductPortfolioUseCase, "findXOProductPortfolioUseCase");
        Intrinsics.checkNotNullParameter(getRecurringPlanPaymentsUseCase, "getRecurringPlanPaymentsUseCase");
        Intrinsics.checkNotNullParameter(recurringPlanMapper, "recurringPlanMapper");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.productId = productId;
        this.tradingRepository = tradingRepository;
        this.paymentRepository = paymentRepository;
        this.findXOProductPortfolioUseCase = findXOProductPortfolioUseCase;
        this.getRecurringPlanPaymentsUseCase = getRecurringPlanPaymentsUseCase;
        this.recurringPlanMapper = recurringPlanMapper;
        this.dataManager = dataManager;
        this.trackers = trackers;
        this.newUserMode = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Feature.XoPacNewUsersCta.Value newUserMode_delegate$lambda$0;
                newUserMode_delegate$lambda$0 = RecurringPlanViewModel.newUserMode_delegate$lambda$0();
                return newUserMode_delegate$lambda$0;
            }
        });
        Channel<RecurringPlanEffect> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._effects = Channel$default;
        this.effects = FlowKt.receiveAsFlow(Channel$default);
        MutableStateFlow<Internal> MutableStateFlow = StateFlowKt.MutableStateFlow(Internal.INSTANCE.loading());
        this.internalState = MutableStateFlow;
        final MutableStateFlow<Internal> mutableStateFlow = MutableStateFlow;
        this.uiState = FlowKt.stateIn(new Flow<RecurringPlanUiState>() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* renamed from: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$special$$inlined$map$1$2, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ RecurringPlanViewModel this$0;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$special$$inlined$map$1$2", f = "RecurringPlanViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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

                public AnonymousClass2(FlowCollector flowCollector, RecurringPlanViewModel recurringPlanViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = recurringPlanViewModel;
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
                                RecurringPlanUiState mapToUiState$app_playStoreRelease = this.this$0.mapToUiState$app_playStoreRelease((RecurringPlanViewModel.Internal) obj);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(mapToUiState$app_playStoreRelease, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super RecurringPlanUiState> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, this), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        }, ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 5000L, 0L, 2, null), RecurringPlanUiState.Loading.INSTANCE);
    }

    public final XOProductEntity getProductEntity$app_playStoreRelease() {
        ProductEntity productEntity;
        String str = this.productId;
        ProductEntity[] values = ProductEntity.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                productEntity = null;
                break;
            }
            productEntity = values[i];
            ProductEntity productEntity2 = productEntity;
            if (str != null && StringsKt.equals(str, productEntity2.getKey(), true)) {
                break;
            }
            i++;
        }
        ProductEntity productEntity3 = productEntity;
        if (productEntity3 != null) {
            return XOProductEntity.INSTANCE.fromProductEntity(productEntity3);
        }
        return null;
    }

    public final Feature.XoPacNewUsersCta.Value getNewUserMode$app_playStoreRelease() {
        return (Feature.XoPacNewUsersCta.Value) this.newUserMode.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Feature.XoPacNewUsersCta.Value newUserMode_delegate$lambda$0() {
        Feature.XoPacNewUsersCta.Value value = (Feature.XoPacNewUsersCta.Value) FeatureProviders.INSTANCE.getBehaviourValueOrNull(new Feature.XoPacNewUsersCta(), Reflection.getOrCreateKotlinClass(Feature.XoPacNewUsersCta.Value.class));
        return value == null ? Feature.XoPacNewUsersCta.Value.Discover : value;
    }

    public final Flow<RecurringPlanEffect> getEffects() {
        return this.effects;
    }

    public final MutableStateFlow<Internal> getInternalState$app_playStoreRelease() {
        return this.internalState;
    }

    public final StateFlow<RecurringPlanUiState> getUiState() {
        return this.uiState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchRecurringOrders(String str, int i, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<TradingRecurringOrderEntity>>> continuation) {
        return TradingRepository.getRecurringTradingOrders$default(this.tradingRepository, str, RecurringOrderStatusEntity.Active, null, null, Boxing.boxInt(i), continuation, 12, null);
    }

    public final void fetchInitialData() {
        if (!this.internalState.getValue().getInitialLoading()) {
            MutableStateFlow<Internal> mutableStateFlow = this.internalState;
            mutableStateFlow.setValue(Internal.copy$default(mutableStateFlow.getValue(), null, null, true, null, null, null, null, null, null, TypedValues.PositionType.TYPE_PERCENT_Y, null));
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecurringPlanViewModel$fetchInitialData$1(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object portfolioOrNull$app_playStoreRelease(Continuation<? super AccountEntity.PortfolioPreview> continuation) {
        RecurringPlanViewModel$portfolioOrNull$1 recurringPlanViewModel$portfolioOrNull$1;
        int i;
        if (continuation instanceof RecurringPlanViewModel$portfolioOrNull$1) {
            recurringPlanViewModel$portfolioOrNull$1 = (RecurringPlanViewModel$portfolioOrNull$1) continuation;
            if ((recurringPlanViewModel$portfolioOrNull$1.label & Integer.MIN_VALUE) != 0) {
                recurringPlanViewModel$portfolioOrNull$1.label -= Integer.MIN_VALUE;
                Object obj = recurringPlanViewModel$portfolioOrNull$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = recurringPlanViewModel$portfolioOrNull$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    XOProductEntity productEntity$app_playStoreRelease = getProductEntity$app_playStoreRelease();
                    if (productEntity$app_playStoreRelease == null) {
                        return null;
                    }
                    FindXOProductPortfolioUseCase findXOProductPortfolioUseCase = this.findXOProductPortfolioUseCase;
                    recurringPlanViewModel$portfolioOrNull$1.L$0 = SpillingKt.nullOutSpilledVariable(productEntity$app_playStoreRelease);
                    recurringPlanViewModel$portfolioOrNull$1.I$0 = 0;
                    recurringPlanViewModel$portfolioOrNull$1.label = 1;
                    obj = findXOProductPortfolioUseCase.execute2(productEntity$app_playStoreRelease, (Continuation<? super Either<? extends MfErrorEntity, AccountEntity.PortfolioPreview>>) recurringPlanViewModel$portfolioOrNull$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = recurringPlanViewModel$portfolioOrNull$1.I$0;
                    ResultKt.throwOnFailure(obj);
                }
                return (AccountEntity.PortfolioPreview) ((Either) obj).getOrNull();
            }
        }
        recurringPlanViewModel$portfolioOrNull$1 = new RecurringPlanViewModel$portfolioOrNull$1(this, continuation);
        Object obj2 = recurringPlanViewModel$portfolioOrNull$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = recurringPlanViewModel$portfolioOrNull$1.label;
        if (i != 0) {
        }
        return (AccountEntity.PortfolioPreview) ((Either) obj2).getOrNull();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onIntent$app_playStoreRelease(RecurringPlanIntent intent) {
        ProductIntroType productIntroType;
        Internal value;
        String str;
        String directDebitMandateId;
        AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.DirectDebit directDebit;
        Internal value2;
        Internal internal;
        Internal.BottomSheet.PickPayment pickPayment;
        Internal value3;
        Internal value4;
        Internal value5;
        RecurringPlanIntent.ManageRecurringPayment manageRecurringPayment;
        AppRoute.RouteToDiscoverXOProduct routeToDiscoverXOProduct;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (intent instanceof RecurringPlanIntent.OpenRecurringOrderPage) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecurringPlanViewModel$onIntent$1(this, intent, null), 3, null);
            return;
        }
        if (intent instanceof RecurringPlanIntent.AddInvestment) {
            String portfolioId = ((RecurringPlanIntent.AddInvestment) intent).getPortfolioId();
            if (portfolioId != null) {
                routeToDiscoverXOProduct = new AppRoute.RouteToDiscoverXOPortfolio(this.productId, portfolioId, XODiscoveryRootArgs.LaunchMode.RecurringPlanInstrumentSelection.INSTANCE);
            } else {
                XOProductEntity productEntity$app_playStoreRelease = getProductEntity$app_playStoreRelease();
                if (productEntity$app_playStoreRelease == null) {
                    return;
                } else {
                    routeToDiscoverXOProduct = new AppRoute.RouteToDiscoverXOProduct(productEntity$app_playStoreRelease, null, XODiscoveryRootArgs.LaunchMode.RecurringPlanInstrumentSelection.INSTANCE, 2, null);
                }
            }
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecurringPlanViewModel$onIntent$2(this, routeToDiscoverXOProduct, null), 3, null);
            return;
        }
        if (intent instanceof RecurringPlanIntent.GenericAddFunds) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecurringPlanViewModel$onIntent$3(this, intent, null), 3, null);
            return;
        }
        if (intent instanceof RecurringPlanIntent.SetPayment) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecurringPlanViewModel$onIntent$4(this, intent, null), 3, null);
            return;
        }
        if (!(intent instanceof RecurringPlanIntent.ManageRecurringPayment)) {
            if (intent instanceof RecurringPlanIntent.BannerUpdate) {
                MutableStateFlow<Internal> mutableStateFlow = this.internalState;
                do {
                    value4 = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value4, Internal.copy$default(value4, null, null, false, null, null, null, null, null, new Internal.BottomSheet.PickPayment(((RecurringPlanIntent.BannerUpdate) intent).getPayments(), null, null, 6, null), 255, null)));
                Unit unit = Unit.INSTANCE;
                return;
            }
            if (!(intent instanceof RecurringPlanIntent.DismissBottomSheet)) {
                if (intent instanceof RecurringPlanIntent.SelectPaymentBottomSheet) {
                    MutableStateFlow<Internal> mutableStateFlow2 = this.internalState;
                    do {
                        value2 = mutableStateFlow2.getValue();
                        internal = value2;
                        Internal.BottomSheet bottomSheet = internal.getBottomSheet();
                        pickPayment = bottomSheet instanceof Internal.BottomSheet.PickPayment ? (Internal.BottomSheet.PickPayment) bottomSheet : null;
                        if (pickPayment == null) {
                            return;
                        }
                    } while (!mutableStateFlow2.compareAndSet(value2, Internal.copy$default(internal, null, null, false, null, null, null, null, null, Internal.BottomSheet.PickPayment.copy$default(pickPayment, null, ((RecurringPlanIntent.SelectPaymentBottomSheet) intent).getItem(), null, 5, null), 255, null)));
                    Unit unit2 = Unit.INSTANCE;
                    return;
                }
                if (intent instanceof RecurringPlanIntent.AdjustPaymentAmount) {
                    RecurringPlanIntent.AdjustPaymentAmount adjustPaymentAmount = (RecurringPlanIntent.AdjustPaymentAmount) intent;
                    ActiveRecurringPayment item = adjustPaymentAmount.getItem();
                    if (item instanceof ActiveRecurringPayment.Investment) {
                        directDebit = AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.Investment.m17980boximpl(AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.Investment.m17981constructorimpl(((ActiveRecurringPayment.Investment) adjustPaymentAmount.getItem()).getOrder().getId()));
                    } else {
                        if (!(item instanceof ActiveRecurringPayment.Direct)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        PaymentOrderPaymentMethodDetailsEntity details = ((ActiveRecurringPayment.Direct) adjustPaymentAmount.getItem()).getOrder().getPaymentMethod().getDetails();
                        PaymentOrderPaymentMethodDetailsEntity.DirectDebit directDebit2 = details instanceof PaymentOrderPaymentMethodDetailsEntity.DirectDebit ? (PaymentOrderPaymentMethodDetailsEntity.DirectDebit) details : null;
                        if (directDebit2 == null || (directDebitMandateId = directDebit2.getDirectDebitMandateId()) == null) {
                            return;
                        } else {
                            directDebit = new AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.DirectDebit(((ActiveRecurringPayment.Direct) adjustPaymentAmount.getItem()).getOrder().getId(), directDebitMandateId, ((ActiveRecurringPayment.Direct) adjustPaymentAmount.getItem()).getAccount());
                        }
                    }
                    AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig orderConfig = directDebit;
                    Integer dayOfMonth = RecurringPlanViewModelKt.getDayOfMonth(adjustPaymentAmount.getItem());
                    if (dayOfMonth != null) {
                        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecurringPlanViewModel$onIntent$9(this, intent, dayOfMonth.intValue(), orderConfig, null), 3, null);
                        return;
                    }
                    return;
                }
                if (intent instanceof RecurringPlanIntent.CancelPayment) {
                    ActiveRecurringPayment item2 = ((RecurringPlanIntent.CancelPayment) intent).getItem();
                    if (item2 instanceof ActiveRecurringPayment.Investment) {
                        str = "RI-" + ((ActiveRecurringPayment.Investment) item2).getOrder().getId();
                    } else {
                        if (!(item2 instanceof ActiveRecurringPayment.Direct)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        str = "PO-" + ((ActiveRecurringPayment.Direct) item2).getOrder().getId();
                    }
                    deletePayment(str);
                    Unit unit3 = Unit.INSTANCE;
                    return;
                }
                int i = 2;
                if (intent instanceof RecurringPlanIntent.ShowCancelBottomSheet) {
                    MutableStateFlow<Internal> mutableStateFlow3 = this.internalState;
                    do {
                        value = mutableStateFlow3.getValue();
                    } while (!mutableStateFlow3.compareAndSet(value, Internal.copy$default(value, null, null, false, null, null, null, null, null, new Internal.BottomSheet.CancelPaymentConfirmation(((RecurringPlanIntent.ShowCancelBottomSheet) intent).getItem(), objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0), 255, null)));
                    Unit unit4 = Unit.INSTANCE;
                    return;
                }
                if (intent instanceof RecurringPlanIntent.EditPlanPeriod) {
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecurringPlanViewModel$onIntent$11(this, intent, null), 3, null);
                    return;
                }
                if (Intrinsics.areEqual(intent, RecurringPlanIntent.CreatePortfolio.INSTANCE)) {
                    XOProductEntity productEntity$app_playStoreRelease2 = getProductEntity$app_playStoreRelease();
                    int i2 = productEntity$app_playStoreRelease2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[productEntity$app_playStoreRelease2.ordinal()];
                    if (i2 == -1) {
                        productIntroType = null;
                    } else if (i2 == 1) {
                        productIntroType = ProductIntroType.ISA_XO;
                    } else {
                        if (i2 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        productIntroType = ProductIntroType.GIA_XO;
                    }
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecurringPlanViewModel$onIntent$12(this, productIntroType, null), 3, null);
                    return;
                }
                if (intent instanceof RecurringPlanIntent.NavigateToSeeMore) {
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecurringPlanViewModel$onIntent$13(this, null), 3, null);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            MutableStateFlow<Internal> mutableStateFlow4 = this.internalState;
            do {
                value3 = mutableStateFlow4.getValue();
            } while (!mutableStateFlow4.compareAndSet(value3, Internal.copy$default(value3, null, null, false, null, null, null, null, null, null, 255, null)));
            Unit unit5 = Unit.INSTANCE;
            return;
        }
        MutableStateFlow<Internal> mutableStateFlow5 = this.internalState;
        do {
            value5 = mutableStateFlow5.getValue();
            manageRecurringPayment = (RecurringPlanIntent.ManageRecurringPayment) intent;
        } while (!mutableStateFlow5.compareAndSet(value5, Internal.copy$default(value5, null, null, false, null, null, null, null, null, new Internal.BottomSheet.ManageRecurringPayment(manageRecurringPayment.getActiveRecurringPayment(), manageRecurringPayment.getPayments(), null, 4, null), 255, null)));
        Unit unit6 = Unit.INSTANCE;
    }

    public final void trackRecurringPlan() {
        Internal value = this.internalState.getValue();
        if (stateIsEmpty$app_playStoreRelease(value)) {
            if (value.getPortfolioId() != null) {
                this.trackers.trackEvent(new TrackableEvent.ShareInvestingViewRecurringEmptyExisting());
                return;
            } else {
                this.trackers.trackEvent(new TrackableEvent.ShareInvestingViewRecurringEmptyNew());
                return;
            }
        }
        this.trackers.trackEvent(new TrackableEvent.ShareInvestingViewRecurringDetails());
    }

    public final RecurringPlanUiState mapToUiState$app_playStoreRelease(Internal internalData) {
        Intrinsics.checkNotNullParameter(internalData, "internalData");
        if (internalData.getInitialLoading()) {
            return RecurringPlanUiState.Loading.INSTANCE;
        }
        if (internalData.getError() != null) {
            return new RecurringPlanUiState.Error(internalData.getError());
        }
        if (stateIsEmpty$app_playStoreRelease(internalData)) {
            return emptyStateBanner$app_playStoreRelease(internalData);
        }
        return recurringPlan$app_playStoreRelease(internalData.getPortfolioId(), internalData.getPortfolioName(), internalData.getTradingOrders(), internalData.getTotalTrading(), internalData.getPayments(), internalData.getFirstTradingEntity(), internalData.getBottomSheet());
    }

    public final boolean stateIsEmpty$app_playStoreRelease(Internal internalData) {
        Intrinsics.checkNotNullParameter(internalData, "internalData");
        return internalData.getTradingOrders().isEmpty();
    }

    public final RecurringPlanUiState.EmptyStateBanner emptyStateBanner$app_playStoreRelease(final Internal internal) {
        Intrinsics.checkNotNullParameter(internal, "internal");
        return this.recurringPlanMapper.mapEmptyStateBanner(internal.getPortfolioId() != null || getNewUserMode$app_playStoreRelease() == Feature.XoPacNewUsersCta.Value.Discover, this.dataManager.getPlatform(), new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit emptyStateBanner$lambda$10;
                emptyStateBanner$lambda$10 = RecurringPlanViewModel.emptyStateBanner$lambda$10(RecurringPlanViewModel.Internal.this, this);
                return emptyStateBanner$lambda$10;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit emptyStateBanner$lambda$10(Internal internal, RecurringPlanViewModel recurringPlanViewModel) {
        if (internal.getPortfolioId() != null) {
            recurringPlanViewModel.onIntent$app_playStoreRelease(new RecurringPlanIntent.AddInvestment(internal.getPortfolioId()));
        } else {
            int i = WhenMappings.$EnumSwitchMapping$1[recurringPlanViewModel.getNewUserMode$app_playStoreRelease().ordinal()];
            if (i == 1) {
                recurringPlanViewModel.onIntent$app_playStoreRelease(RecurringPlanIntent.CreatePortfolio.INSTANCE);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                recurringPlanViewModel.onIntent$app_playStoreRelease(new RecurringPlanIntent.AddInvestment(null));
            }
        }
        return Unit.INSTANCE;
    }

    public final RecurringPlanUiState.Success recurringPlan$app_playStoreRelease(final String portfolioId, String portfolioName, List<TradingRecurringOrderEntity> tradingOrders, final TradingRecurringOrdersSummaryEntity totalTrading, final List<? extends ActiveRecurringPayment> payments, final TradingRecurringOrderEntity firstTradingEntity, Internal.BottomSheet bottomSheet) {
        RecurringPlanUiState.Success.TopContainer topContainer;
        BigDecimal bigDecimal;
        BigDecimal bigDecimal2;
        Intrinsics.checkNotNullParameter(tradingOrders, "tradingOrders");
        Intrinsics.checkNotNullParameter(payments, "payments");
        BigDecimal valueOf = BigDecimal.valueOf(0L);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        Iterator<T> it = payments.iterator();
        BigDecimal bigDecimal3 = valueOf;
        while (it.hasNext()) {
            bigDecimal3 = bigDecimal3.add(RecurringPlanViewModelKt.getAmount((ActiveRecurringPayment) it.next()));
            Intrinsics.checkNotNullExpressionValue(bigDecimal3, "add(...)");
        }
        RecurringPlanUiState.Success.BottomSheet bottomSheet2 = null;
        if (portfolioId != null) {
            RecurringPlanMapper recurringPlanMapper = this.recurringPlanMapper;
            if (totalTrading == null || (bigDecimal2 = totalTrading.getEstimatedTotalMonthlyExpense()) == null) {
                bigDecimal2 = BigDecimal.ZERO;
            }
            BigDecimal bigDecimal4 = bigDecimal2;
            Intrinsics.checkNotNull(bigDecimal4);
            topContainer = recurringPlanMapper.topContainer(bigDecimal3, bigDecimal4, !payments.isEmpty(), new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit recurringPlan$lambda$14$lambda$12;
                    recurringPlan$lambda$14$lambda$12 = RecurringPlanViewModel.recurringPlan$lambda$14$lambda$12(RecurringPlanViewModel.this, firstTradingEntity, portfolioId, totalTrading);
                    return recurringPlan$lambda$14$lambda$12;
                }
            }, new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit recurringPlan$lambda$14$lambda$13;
                    recurringPlan$lambda$14$lambda$13 = RecurringPlanViewModel.recurringPlan$lambda$14$lambda$13(RecurringPlanViewModel.this, payments);
                    return recurringPlan$lambda$14$lambda$13;
                }
            });
        } else {
            topContainer = null;
        }
        RecurringPlanUiState.Success.InvestmentContainer investmentContainer = this.recurringPlanMapper.investmentContainer(totalTrading != null ? totalTrading.getEstimatedTotalMonthlyExpense() : null, tradingOrders, new Function1() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit recurringPlan$lambda$15;
                recurringPlan$lambda$15 = RecurringPlanViewModel.recurringPlan$lambda$15(RecurringPlanViewModel.this, (TradingRecurringOrderEntity) obj);
                return recurringPlan$lambda$15;
            }
        });
        RecurringPlanUiState.Success.PaymentContainer paymentContainer = portfolioId != null ? this.recurringPlanMapper.paymentContainer(payments, bigDecimal3, new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit recurringPlan$lambda$18$lambda$16;
                recurringPlan$lambda$18$lambda$16 = RecurringPlanViewModel.recurringPlan$lambda$18$lambda$16(RecurringPlanViewModel.this, firstTradingEntity, portfolioId, totalTrading);
                return recurringPlan$lambda$18$lambda$16;
            }
        }, new Function1() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit recurringPlan$lambda$18$lambda$17;
                recurringPlan$lambda$18$lambda$17 = RecurringPlanViewModel.recurringPlan$lambda$18$lambda$17(RecurringPlanViewModel.this, payments, (ActiveRecurringPayment) obj);
                return recurringPlan$lambda$18$lambda$17;
            }
        }) : null;
        RecurringPlanUiState.Success.Summary mapToSummary$app_playStoreRelease = firstTradingEntity != null ? this.recurringPlanMapper.mapToSummary$app_playStoreRelease(firstTradingEntity, new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit recurringPlan$lambda$20$lambda$19;
                recurringPlan$lambda$20$lambda$19 = RecurringPlanViewModel.recurringPlan$lambda$20$lambda$19(RecurringPlanViewModel.this, firstTradingEntity);
                return recurringPlan$lambda$20$lambda$19;
            }
        }) : null;
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(tradingOrders.isEmpty() ? MfSSmithersKey.INSTANCE.m16853getRecurringPlanCtaFirstInvestmentJxLJQgU() : MfSSmithersKey.INSTANCE.m16852getRecurringPlanCtaAddInvestmentJxLJQgU(), new MfSParam[0]);
        if (bottomSheet != null && portfolioId != null && portfolioName != null) {
            if (totalTrading == null || (bigDecimal = totalTrading.getEstimatedTotalMonthlyExpense()) == null) {
                bigDecimal = BigDecimal.ZERO;
            }
            Intrinsics.checkNotNull(bigDecimal);
            bottomSheet2 = mapBottomSheet$app_playStoreRelease(portfolioId, portfolioName, bigDecimal, bottomSheet);
        }
        return new RecurringPlanUiState.Success(investmentContainer, paymentContainer, mapToSummary$app_playStoreRelease, topContainer, bottomSheet2, m12700smithersCeaDx_A, new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit recurringPlan$lambda$22;
                recurringPlan$lambda$22 = RecurringPlanViewModel.recurringPlan$lambda$22(RecurringPlanViewModel.this, portfolioId);
                return recurringPlan$lambda$22;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit recurringPlan$lambda$14$lambda$12(RecurringPlanViewModel recurringPlanViewModel, TradingRecurringOrderEntity tradingRecurringOrderEntity, String str, TradingRecurringOrdersSummaryEntity tradingRecurringOrdersSummaryEntity) {
        recurringPlanViewModel.onIntent$app_playStoreRelease(recurringPlanViewModel.createPaymentIntent$app_playStoreRelease(tradingRecurringOrderEntity, str, tradingRecurringOrdersSummaryEntity != null ? tradingRecurringOrdersSummaryEntity.getEstimatedTotalMonthlyExpense() : null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit recurringPlan$lambda$14$lambda$13(RecurringPlanViewModel recurringPlanViewModel, List list) {
        recurringPlanViewModel.onIntent$app_playStoreRelease(new RecurringPlanIntent.BannerUpdate(list));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit recurringPlan$lambda$15(RecurringPlanViewModel recurringPlanViewModel, TradingRecurringOrderEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        recurringPlanViewModel.onIntent$app_playStoreRelease(new RecurringPlanIntent.OpenRecurringOrderPage(it.getInstrument().getId(), it.getPortfolioId()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit recurringPlan$lambda$18$lambda$16(RecurringPlanViewModel recurringPlanViewModel, TradingRecurringOrderEntity tradingRecurringOrderEntity, String str, TradingRecurringOrdersSummaryEntity tradingRecurringOrdersSummaryEntity) {
        recurringPlanViewModel.onIntent$app_playStoreRelease(recurringPlanViewModel.createPaymentIntent$app_playStoreRelease(tradingRecurringOrderEntity, str, tradingRecurringOrdersSummaryEntity != null ? tradingRecurringOrdersSummaryEntity.getEstimatedTotalMonthlyExpense() : null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit recurringPlan$lambda$18$lambda$17(RecurringPlanViewModel recurringPlanViewModel, List list, ActiveRecurringPayment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        recurringPlanViewModel.onIntent$app_playStoreRelease(new RecurringPlanIntent.ManageRecurringPayment(it, list));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit recurringPlan$lambda$20$lambda$19(RecurringPlanViewModel recurringPlanViewModel, TradingRecurringOrderEntity tradingRecurringOrderEntity) {
        recurringPlanViewModel.onIntent$app_playStoreRelease(new RecurringPlanIntent.EditPlanPeriod(tradingRecurringOrderEntity.getPortfolioId(), tradingRecurringOrderEntity.getDayOfMonth()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit recurringPlan$lambda$22(RecurringPlanViewModel recurringPlanViewModel, String str) {
        recurringPlanViewModel.onIntent$app_playStoreRelease(new RecurringPlanIntent.AddInvestment(str));
        return Unit.INSTANCE;
    }

    public final RecurringPlanUiState.Success.BottomSheet mapBottomSheet$app_playStoreRelease(final String portfolioId, final String portfolioName, final BigDecimal regularPlanAmount, final Internal.BottomSheet bottomSheet) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
        Intrinsics.checkNotNullParameter(regularPlanAmount, "regularPlanAmount");
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        if (bottomSheet instanceof Internal.BottomSheet.ManageRecurringPayment) {
            return this.recurringPlanMapper.mapManageBottomSheet(new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit mapBottomSheet$lambda$23;
                    mapBottomSheet$lambda$23 = RecurringPlanViewModel.mapBottomSheet$lambda$23(RecurringPlanViewModel.this, bottomSheet);
                    return mapBottomSheet$lambda$23;
                }
            }, new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit mapBottomSheet$lambda$25;
                    mapBottomSheet$lambda$25 = RecurringPlanViewModel.mapBottomSheet$lambda$25(RecurringPlanViewModel.this, bottomSheet, portfolioId, portfolioName, regularPlanAmount);
                    return mapBottomSheet$lambda$25;
                }
            }, ((Internal.BottomSheet.ManageRecurringPayment) bottomSheet).getKey());
        }
        if (bottomSheet instanceof Internal.BottomSheet.CancelPaymentConfirmation) {
            Internal.BottomSheet.CancelPaymentConfirmation cancelPaymentConfirmation = (Internal.BottomSheet.CancelPaymentConfirmation) bottomSheet;
            return this.recurringPlanMapper.mapCancelPaymentConfirmationBottomSheet(cancelPaymentConfirmation.getActiveRecurringPayment(), new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit mapBottomSheet$lambda$26;
                    mapBottomSheet$lambda$26 = RecurringPlanViewModel.mapBottomSheet$lambda$26(RecurringPlanViewModel.this, bottomSheet);
                    return mapBottomSheet$lambda$26;
                }
            }, new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit mapBottomSheet$lambda$27;
                    mapBottomSheet$lambda$27 = RecurringPlanViewModel.mapBottomSheet$lambda$27(RecurringPlanViewModel.this);
                    return mapBottomSheet$lambda$27;
                }
            }, cancelPaymentConfirmation.getKey());
        }
        if (!(bottomSheet instanceof Internal.BottomSheet.PickPayment)) {
            throw new NoWhenBranchMatchedException();
        }
        Internal.BottomSheet.PickPayment pickPayment = (Internal.BottomSheet.PickPayment) bottomSheet;
        return this.recurringPlanMapper.mapPickPaymentBottomSheet(regularPlanAmount, pickPayment.getPayments(), pickPayment.getSelectedPayment(), new Function1() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit mapBottomSheet$lambda$28;
                mapBottomSheet$lambda$28 = RecurringPlanViewModel.mapBottomSheet$lambda$28(RecurringPlanViewModel.this, (ActiveRecurringPayment) obj);
                return mapBottomSheet$lambda$28;
            }
        }, new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit mapBottomSheet$lambda$29;
                mapBottomSheet$lambda$29 = RecurringPlanViewModel.mapBottomSheet$lambda$29(RecurringPlanViewModel.this);
                return mapBottomSheet$lambda$29;
            }
        }, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit mapBottomSheet$lambda$31;
                mapBottomSheet$lambda$31 = RecurringPlanViewModel.mapBottomSheet$lambda$31(RecurringPlanViewModel.this, portfolioId, portfolioName, regularPlanAmount, bottomSheet, (ActiveRecurringPayment) obj, (BigDecimal) obj2);
                return mapBottomSheet$lambda$31;
            }
        }, pickPayment.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapBottomSheet$lambda$23(RecurringPlanViewModel recurringPlanViewModel, Internal.BottomSheet bottomSheet) {
        recurringPlanViewModel.onIntent$app_playStoreRelease(new RecurringPlanIntent.ShowCancelBottomSheet(((Internal.BottomSheet.ManageRecurringPayment) bottomSheet).getActiveRecurringPayment()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapBottomSheet$lambda$25(RecurringPlanViewModel recurringPlanViewModel, Internal.BottomSheet bottomSheet, String str, String str2, BigDecimal bigDecimal) {
        Internal.BottomSheet.ManageRecurringPayment manageRecurringPayment = (Internal.BottomSheet.ManageRecurringPayment) bottomSheet;
        ActiveRecurringPayment activeRecurringPayment = manageRecurringPayment.getActiveRecurringPayment();
        BigDecimal ZERO = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        List<ActiveRecurringPayment> payments = manageRecurringPayment.getPayments();
        BigDecimal valueOf = BigDecimal.valueOf(0L);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        Iterator<T> it = payments.iterator();
        BigDecimal bigDecimal2 = valueOf;
        while (it.hasNext()) {
            bigDecimal2 = bigDecimal2.add(RecurringPlanViewModelKt.getAmount((ActiveRecurringPayment) it.next()));
            Intrinsics.checkNotNullExpressionValue(bigDecimal2, "add(...)");
        }
        recurringPlanViewModel.onIntent$app_playStoreRelease(new RecurringPlanIntent.AdjustPaymentAmount(activeRecurringPayment, str, str2, ZERO, bigDecimal, bigDecimal2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapBottomSheet$lambda$26(RecurringPlanViewModel recurringPlanViewModel, Internal.BottomSheet bottomSheet) {
        recurringPlanViewModel.onIntent$app_playStoreRelease(new RecurringPlanIntent.CancelPayment(((Internal.BottomSheet.CancelPaymentConfirmation) bottomSheet).getActiveRecurringPayment()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapBottomSheet$lambda$27(RecurringPlanViewModel recurringPlanViewModel) {
        recurringPlanViewModel.onIntent$app_playStoreRelease(RecurringPlanIntent.DismissBottomSheet.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapBottomSheet$lambda$28(RecurringPlanViewModel recurringPlanViewModel, ActiveRecurringPayment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        recurringPlanViewModel.onIntent$app_playStoreRelease(new RecurringPlanIntent.SelectPaymentBottomSheet(it));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapBottomSheet$lambda$29(RecurringPlanViewModel recurringPlanViewModel) {
        recurringPlanViewModel.onIntent$app_playStoreRelease(RecurringPlanIntent.DismissBottomSheet.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapBottomSheet$lambda$31(RecurringPlanViewModel recurringPlanViewModel, String str, String str2, BigDecimal bigDecimal, Internal.BottomSheet bottomSheet, ActiveRecurringPayment payment, BigDecimal missingAmount) {
        Intrinsics.checkNotNullParameter(payment, "payment");
        Intrinsics.checkNotNullParameter(missingAmount, "missingAmount");
        List<ActiveRecurringPayment> payments = ((Internal.BottomSheet.PickPayment) bottomSheet).getPayments();
        BigDecimal valueOf = BigDecimal.valueOf(0L);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        Iterator<T> it = payments.iterator();
        BigDecimal bigDecimal2 = valueOf;
        while (it.hasNext()) {
            bigDecimal2 = bigDecimal2.add(RecurringPlanViewModelKt.getAmount((ActiveRecurringPayment) it.next()));
            Intrinsics.checkNotNullExpressionValue(bigDecimal2, "add(...)");
        }
        recurringPlanViewModel.onIntent$app_playStoreRelease(new RecurringPlanIntent.AdjustPaymentAmount(payment, str, str2, missingAmount, bigDecimal, bigDecimal2));
        return Unit.INSTANCE;
    }

    public final RecurringPlanIntent createPaymentIntent$app_playStoreRelease(TradingRecurringOrderEntity firstTradingEntity, String portfolioId, BigDecimal amount) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        if (amount == null) {
            return new RecurringPlanIntent.GenericAddFunds(portfolioId);
        }
        if (firstTradingEntity == null) {
            return new RecurringPlanIntent.GenericAddFunds(portfolioId);
        }
        return new RecurringPlanIntent.SetPayment(firstTradingEntity.getPortfolioId(), firstTradingEntity.getDayOfMonth(), amount);
    }

    private final void deletePayment(String id) {
        Internal value;
        MutableStateFlow<Internal> mutableStateFlow = this.internalState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, Internal.copy$default(value, null, null, true, null, null, null, null, null, null, 251, null)));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecurringPlanViewModel$deletePayment$2(this, id, null), 3, null);
    }

    /* compiled from: RecurringPlanViewModel.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000245Bm\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0\nHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0012HÆ\u0003J{\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u0010/\u001a\u00020\u00062\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00066"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal;", "", "portfolioId", "", "portfolioName", "initialLoading", "", "error", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "tradingOrders", "", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "totalTrading", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrdersSummaryEntity;", "payments", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "firstTradingEntity", "bottomSheet", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal$BottomSheet;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/moneyfarm/domain/entities/error/MfErrorEntity;Ljava/util/List;Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrdersSummaryEntity;Ljava/util/List;Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal$BottomSheet;)V", "getPortfolioId", "()Ljava/lang/String;", "getPortfolioName", "getInitialLoading", "()Z", "getError", "()Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "getTradingOrders", "()Ljava/util/List;", "getTotalTrading", "()Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrdersSummaryEntity;", "getPayments", "getFirstTradingEntity", "()Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "getBottomSheet", "()Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal$BottomSheet;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "BottomSheet", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Internal {
        private final BottomSheet bottomSheet;
        private final MfErrorEntity error;
        private final TradingRecurringOrderEntity firstTradingEntity;
        private final boolean initialLoading;
        private final List<ActiveRecurringPayment> payments;
        private final String portfolioId;
        private final String portfolioName;
        private final TradingRecurringOrdersSummaryEntity totalTrading;
        private final List<TradingRecurringOrderEntity> tradingOrders;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public static /* synthetic */ Internal copy$default(Internal internal, String str, String str2, boolean z, MfErrorEntity mfErrorEntity, List list, TradingRecurringOrdersSummaryEntity tradingRecurringOrdersSummaryEntity, List list2, TradingRecurringOrderEntity tradingRecurringOrderEntity, BottomSheet bottomSheet, int i, Object obj) {
            if ((i & 1) != 0) {
                str = internal.portfolioId;
            }
            if ((i & 2) != 0) {
                str2 = internal.portfolioName;
            }
            if ((i & 4) != 0) {
                z = internal.initialLoading;
            }
            if ((i & 8) != 0) {
                mfErrorEntity = internal.error;
            }
            if ((i & 16) != 0) {
                list = internal.tradingOrders;
            }
            if ((i & 32) != 0) {
                tradingRecurringOrdersSummaryEntity = internal.totalTrading;
            }
            if ((i & 64) != 0) {
                list2 = internal.payments;
            }
            if ((i & 128) != 0) {
                tradingRecurringOrderEntity = internal.firstTradingEntity;
            }
            if ((i & 256) != 0) {
                bottomSheet = internal.bottomSheet;
            }
            TradingRecurringOrderEntity tradingRecurringOrderEntity2 = tradingRecurringOrderEntity;
            BottomSheet bottomSheet2 = bottomSheet;
            TradingRecurringOrdersSummaryEntity tradingRecurringOrdersSummaryEntity2 = tradingRecurringOrdersSummaryEntity;
            List list3 = list2;
            List list4 = list;
            boolean z2 = z;
            return internal.copy(str, str2, z2, mfErrorEntity, list4, tradingRecurringOrdersSummaryEntity2, list3, tradingRecurringOrderEntity2, bottomSheet2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioName() {
            return this.portfolioName;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getInitialLoading() {
            return this.initialLoading;
        }

        /* renamed from: component4, reason: from getter */
        public final MfErrorEntity getError() {
            return this.error;
        }

        public final List<TradingRecurringOrderEntity> component5() {
            return this.tradingOrders;
        }

        /* renamed from: component6, reason: from getter */
        public final TradingRecurringOrdersSummaryEntity getTotalTrading() {
            return this.totalTrading;
        }

        public final List<ActiveRecurringPayment> component7() {
            return this.payments;
        }

        /* renamed from: component8, reason: from getter */
        public final TradingRecurringOrderEntity getFirstTradingEntity() {
            return this.firstTradingEntity;
        }

        /* renamed from: component9, reason: from getter */
        public final BottomSheet getBottomSheet() {
            return this.bottomSheet;
        }

        public final Internal copy(String portfolioId, String portfolioName, boolean initialLoading, MfErrorEntity error, List<TradingRecurringOrderEntity> tradingOrders, TradingRecurringOrdersSummaryEntity totalTrading, List<? extends ActiveRecurringPayment> payments, TradingRecurringOrderEntity firstTradingEntity, BottomSheet bottomSheet) {
            Intrinsics.checkNotNullParameter(tradingOrders, "tradingOrders");
            Intrinsics.checkNotNullParameter(payments, "payments");
            return new Internal(portfolioId, portfolioName, initialLoading, error, tradingOrders, totalTrading, payments, firstTradingEntity, bottomSheet);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.portfolioId, internal.portfolioId) && Intrinsics.areEqual(this.portfolioName, internal.portfolioName) && this.initialLoading == internal.initialLoading && Intrinsics.areEqual(this.error, internal.error) && Intrinsics.areEqual(this.tradingOrders, internal.tradingOrders) && Intrinsics.areEqual(this.totalTrading, internal.totalTrading) && Intrinsics.areEqual(this.payments, internal.payments) && Intrinsics.areEqual(this.firstTradingEntity, internal.firstTradingEntity) && Intrinsics.areEqual(this.bottomSheet, internal.bottomSheet);
        }

        public int hashCode() {
            String str = this.portfolioId;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.portfolioName;
            int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.initialLoading)) * 31;
            MfErrorEntity mfErrorEntity = this.error;
            int hashCode3 = (((hashCode2 + (mfErrorEntity == null ? 0 : mfErrorEntity.hashCode())) * 31) + this.tradingOrders.hashCode()) * 31;
            TradingRecurringOrdersSummaryEntity tradingRecurringOrdersSummaryEntity = this.totalTrading;
            int hashCode4 = (((hashCode3 + (tradingRecurringOrdersSummaryEntity == null ? 0 : tradingRecurringOrdersSummaryEntity.hashCode())) * 31) + this.payments.hashCode()) * 31;
            TradingRecurringOrderEntity tradingRecurringOrderEntity = this.firstTradingEntity;
            int hashCode5 = (hashCode4 + (tradingRecurringOrderEntity == null ? 0 : tradingRecurringOrderEntity.hashCode())) * 31;
            BottomSheet bottomSheet = this.bottomSheet;
            return hashCode5 + (bottomSheet != null ? bottomSheet.hashCode() : 0);
        }

        public String toString() {
            return "Internal(portfolioId=" + this.portfolioId + ", portfolioName=" + this.portfolioName + ", initialLoading=" + this.initialLoading + ", error=" + this.error + ", tradingOrders=" + this.tradingOrders + ", totalTrading=" + this.totalTrading + ", payments=" + this.payments + ", firstTradingEntity=" + this.firstTradingEntity + ", bottomSheet=" + this.bottomSheet + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Internal(String str, String str2, boolean z, MfErrorEntity mfErrorEntity, List<TradingRecurringOrderEntity> tradingOrders, TradingRecurringOrdersSummaryEntity tradingRecurringOrdersSummaryEntity, List<? extends ActiveRecurringPayment> payments, TradingRecurringOrderEntity tradingRecurringOrderEntity, BottomSheet bottomSheet) {
            Intrinsics.checkNotNullParameter(tradingOrders, "tradingOrders");
            Intrinsics.checkNotNullParameter(payments, "payments");
            this.portfolioId = str;
            this.portfolioName = str2;
            this.initialLoading = z;
            this.error = mfErrorEntity;
            this.tradingOrders = tradingOrders;
            this.totalTrading = tradingRecurringOrdersSummaryEntity;
            this.payments = payments;
            this.firstTradingEntity = tradingRecurringOrderEntity;
            this.bottomSheet = bottomSheet;
        }

        public /* synthetic */ Internal(String str, String str2, boolean z, MfErrorEntity mfErrorEntity, List list, TradingRecurringOrdersSummaryEntity tradingRecurringOrdersSummaryEntity, List list2, TradingRecurringOrderEntity tradingRecurringOrderEntity, BottomSheet bottomSheet, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, z, mfErrorEntity, list, tradingRecurringOrdersSummaryEntity, list2, tradingRecurringOrderEntity, (i & 256) != 0 ? null : bottomSheet);
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final String getPortfolioName() {
            return this.portfolioName;
        }

        public final boolean getInitialLoading() {
            return this.initialLoading;
        }

        public final MfErrorEntity getError() {
            return this.error;
        }

        public final List<TradingRecurringOrderEntity> getTradingOrders() {
            return this.tradingOrders;
        }

        public final TradingRecurringOrdersSummaryEntity getTotalTrading() {
            return this.totalTrading;
        }

        public final List<ActiveRecurringPayment> getPayments() {
            return this.payments;
        }

        public final TradingRecurringOrderEntity getFirstTradingEntity() {
            return this.firstTradingEntity;
        }

        public final BottomSheet getBottomSheet() {
            return this.bottomSheet;
        }

        /* compiled from: RecurringPlanViewModel.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal$BottomSheet;", "", "key", "Ljava/util/UUID;", "getKey", "()Ljava/util/UUID;", "PickPayment", "CancelPaymentConfirmation", "ManageRecurringPayment", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal$BottomSheet$CancelPaymentConfirmation;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal$BottomSheet$ManageRecurringPayment;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal$BottomSheet$PickPayment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public interface BottomSheet {
            UUID getKey();

            /* compiled from: RecurringPlanViewModel.kt */
            @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal$BottomSheet$PickPayment;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal$BottomSheet;", "payments", "", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "selectedPayment", "key", "Ljava/util/UUID;", "<init>", "(Ljava/util/List;Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;Ljava/util/UUID;)V", "getPayments", "()Ljava/util/List;", "getSelectedPayment", "()Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "getKey", "()Ljava/util/UUID;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class PickPayment implements BottomSheet {
                public static final int $stable = 8;
                private final UUID key;
                private final List<ActiveRecurringPayment> payments;
                private final ActiveRecurringPayment selectedPayment;

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ PickPayment copy$default(PickPayment pickPayment, List list, ActiveRecurringPayment activeRecurringPayment, UUID uuid, int i, Object obj) {
                    if ((i & 1) != 0) {
                        list = pickPayment.payments;
                    }
                    if ((i & 2) != 0) {
                        activeRecurringPayment = pickPayment.selectedPayment;
                    }
                    if ((i & 4) != 0) {
                        uuid = pickPayment.key;
                    }
                    return pickPayment.copy(list, activeRecurringPayment, uuid);
                }

                public final List<ActiveRecurringPayment> component1() {
                    return this.payments;
                }

                /* renamed from: component2, reason: from getter */
                public final ActiveRecurringPayment getSelectedPayment() {
                    return this.selectedPayment;
                }

                /* renamed from: component3, reason: from getter */
                public final UUID getKey() {
                    return this.key;
                }

                public final PickPayment copy(List<? extends ActiveRecurringPayment> payments, ActiveRecurringPayment selectedPayment, UUID key) {
                    Intrinsics.checkNotNullParameter(payments, "payments");
                    Intrinsics.checkNotNullParameter(key, "key");
                    return new PickPayment(payments, selectedPayment, key);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof PickPayment)) {
                        return false;
                    }
                    PickPayment pickPayment = (PickPayment) other;
                    return Intrinsics.areEqual(this.payments, pickPayment.payments) && Intrinsics.areEqual(this.selectedPayment, pickPayment.selectedPayment) && Intrinsics.areEqual(this.key, pickPayment.key);
                }

                public int hashCode() {
                    int hashCode = this.payments.hashCode() * 31;
                    ActiveRecurringPayment activeRecurringPayment = this.selectedPayment;
                    return ((hashCode + (activeRecurringPayment == null ? 0 : activeRecurringPayment.hashCode())) * 31) + this.key.hashCode();
                }

                public String toString() {
                    return "PickPayment(payments=" + this.payments + ", selectedPayment=" + this.selectedPayment + ", key=" + this.key + ")";
                }

                /* JADX WARN: Multi-variable type inference failed */
                public PickPayment(List<? extends ActiveRecurringPayment> payments, ActiveRecurringPayment activeRecurringPayment, UUID key) {
                    Intrinsics.checkNotNullParameter(payments, "payments");
                    Intrinsics.checkNotNullParameter(key, "key");
                    this.payments = payments;
                    this.selectedPayment = activeRecurringPayment;
                    this.key = key;
                }

                /* JADX WARN: Illegal instructions before constructor call */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* synthetic */ PickPayment(List list, ActiveRecurringPayment activeRecurringPayment, UUID uuid, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(list, activeRecurringPayment, uuid);
                    activeRecurringPayment = (i & 2) != 0 ? (ActiveRecurringPayment) CollectionsKt.firstOrNull(list) : activeRecurringPayment;
                    if ((i & 4) != 0) {
                        uuid = UUID.randomUUID();
                        Intrinsics.checkNotNullExpressionValue(uuid, "randomUUID(...)");
                    }
                }

                @Override // com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel.Internal.BottomSheet
                public UUID getKey() {
                    return this.key;
                }

                public final List<ActiveRecurringPayment> getPayments() {
                    return this.payments;
                }

                public final ActiveRecurringPayment getSelectedPayment() {
                    return this.selectedPayment;
                }
            }

            /* compiled from: RecurringPlanViewModel.kt */
            @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal$BottomSheet$CancelPaymentConfirmation;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal$BottomSheet;", "activeRecurringPayment", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "key", "Ljava/util/UUID;", "<init>", "(Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;Ljava/util/UUID;)V", "getActiveRecurringPayment", "()Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "getKey", "()Ljava/util/UUID;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class CancelPaymentConfirmation implements BottomSheet {
                public static final int $stable = 8;
                private final ActiveRecurringPayment activeRecurringPayment;
                private final UUID key;

                public static /* synthetic */ CancelPaymentConfirmation copy$default(CancelPaymentConfirmation cancelPaymentConfirmation, ActiveRecurringPayment activeRecurringPayment, UUID uuid, int i, Object obj) {
                    if ((i & 1) != 0) {
                        activeRecurringPayment = cancelPaymentConfirmation.activeRecurringPayment;
                    }
                    if ((i & 2) != 0) {
                        uuid = cancelPaymentConfirmation.key;
                    }
                    return cancelPaymentConfirmation.copy(activeRecurringPayment, uuid);
                }

                /* renamed from: component1, reason: from getter */
                public final ActiveRecurringPayment getActiveRecurringPayment() {
                    return this.activeRecurringPayment;
                }

                /* renamed from: component2, reason: from getter */
                public final UUID getKey() {
                    return this.key;
                }

                public final CancelPaymentConfirmation copy(ActiveRecurringPayment activeRecurringPayment, UUID key) {
                    Intrinsics.checkNotNullParameter(activeRecurringPayment, "activeRecurringPayment");
                    Intrinsics.checkNotNullParameter(key, "key");
                    return new CancelPaymentConfirmation(activeRecurringPayment, key);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof CancelPaymentConfirmation)) {
                        return false;
                    }
                    CancelPaymentConfirmation cancelPaymentConfirmation = (CancelPaymentConfirmation) other;
                    return Intrinsics.areEqual(this.activeRecurringPayment, cancelPaymentConfirmation.activeRecurringPayment) && Intrinsics.areEqual(this.key, cancelPaymentConfirmation.key);
                }

                public int hashCode() {
                    return (this.activeRecurringPayment.hashCode() * 31) + this.key.hashCode();
                }

                public String toString() {
                    return "CancelPaymentConfirmation(activeRecurringPayment=" + this.activeRecurringPayment + ", key=" + this.key + ")";
                }

                public CancelPaymentConfirmation(ActiveRecurringPayment activeRecurringPayment, UUID key) {
                    Intrinsics.checkNotNullParameter(activeRecurringPayment, "activeRecurringPayment");
                    Intrinsics.checkNotNullParameter(key, "key");
                    this.activeRecurringPayment = activeRecurringPayment;
                    this.key = key;
                }

                /* JADX WARN: Illegal instructions before constructor call */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* synthetic */ CancelPaymentConfirmation(ActiveRecurringPayment activeRecurringPayment, UUID uuid, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(activeRecurringPayment, uuid);
                    if ((i & 2) != 0) {
                        uuid = UUID.randomUUID();
                        Intrinsics.checkNotNullExpressionValue(uuid, "randomUUID(...)");
                    }
                }

                public final ActiveRecurringPayment getActiveRecurringPayment() {
                    return this.activeRecurringPayment;
                }

                @Override // com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel.Internal.BottomSheet
                public UUID getKey() {
                    return this.key;
                }
            }

            /* compiled from: RecurringPlanViewModel.kt */
            @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal$BottomSheet$ManageRecurringPayment;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal$BottomSheet;", "activeRecurringPayment", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "payments", "", "key", "Ljava/util/UUID;", "<init>", "(Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;Ljava/util/List;Ljava/util/UUID;)V", "getActiveRecurringPayment", "()Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "getPayments", "()Ljava/util/List;", "getKey", "()Ljava/util/UUID;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class ManageRecurringPayment implements BottomSheet {
                public static final int $stable = 8;
                private final ActiveRecurringPayment activeRecurringPayment;
                private final UUID key;
                private final List<ActiveRecurringPayment> payments;

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ ManageRecurringPayment copy$default(ManageRecurringPayment manageRecurringPayment, ActiveRecurringPayment activeRecurringPayment, List list, UUID uuid, int i, Object obj) {
                    if ((i & 1) != 0) {
                        activeRecurringPayment = manageRecurringPayment.activeRecurringPayment;
                    }
                    if ((i & 2) != 0) {
                        list = manageRecurringPayment.payments;
                    }
                    if ((i & 4) != 0) {
                        uuid = manageRecurringPayment.key;
                    }
                    return manageRecurringPayment.copy(activeRecurringPayment, list, uuid);
                }

                /* renamed from: component1, reason: from getter */
                public final ActiveRecurringPayment getActiveRecurringPayment() {
                    return this.activeRecurringPayment;
                }

                public final List<ActiveRecurringPayment> component2() {
                    return this.payments;
                }

                /* renamed from: component3, reason: from getter */
                public final UUID getKey() {
                    return this.key;
                }

                public final ManageRecurringPayment copy(ActiveRecurringPayment activeRecurringPayment, List<? extends ActiveRecurringPayment> payments, UUID key) {
                    Intrinsics.checkNotNullParameter(activeRecurringPayment, "activeRecurringPayment");
                    Intrinsics.checkNotNullParameter(payments, "payments");
                    Intrinsics.checkNotNullParameter(key, "key");
                    return new ManageRecurringPayment(activeRecurringPayment, payments, key);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ManageRecurringPayment)) {
                        return false;
                    }
                    ManageRecurringPayment manageRecurringPayment = (ManageRecurringPayment) other;
                    return Intrinsics.areEqual(this.activeRecurringPayment, manageRecurringPayment.activeRecurringPayment) && Intrinsics.areEqual(this.payments, manageRecurringPayment.payments) && Intrinsics.areEqual(this.key, manageRecurringPayment.key);
                }

                public int hashCode() {
                    return (((this.activeRecurringPayment.hashCode() * 31) + this.payments.hashCode()) * 31) + this.key.hashCode();
                }

                public String toString() {
                    return "ManageRecurringPayment(activeRecurringPayment=" + this.activeRecurringPayment + ", payments=" + this.payments + ", key=" + this.key + ")";
                }

                /* JADX WARN: Multi-variable type inference failed */
                public ManageRecurringPayment(ActiveRecurringPayment activeRecurringPayment, List<? extends ActiveRecurringPayment> payments, UUID key) {
                    Intrinsics.checkNotNullParameter(activeRecurringPayment, "activeRecurringPayment");
                    Intrinsics.checkNotNullParameter(payments, "payments");
                    Intrinsics.checkNotNullParameter(key, "key");
                    this.activeRecurringPayment = activeRecurringPayment;
                    this.payments = payments;
                    this.key = key;
                }

                /* JADX WARN: Illegal instructions before constructor call */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* synthetic */ ManageRecurringPayment(ActiveRecurringPayment activeRecurringPayment, List list, UUID uuid, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(activeRecurringPayment, list, uuid);
                    if ((i & 4) != 0) {
                        uuid = UUID.randomUUID();
                        Intrinsics.checkNotNullExpressionValue(uuid, "randomUUID(...)");
                    }
                }

                public final ActiveRecurringPayment getActiveRecurringPayment() {
                    return this.activeRecurringPayment;
                }

                @Override // com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel.Internal.BottomSheet
                public UUID getKey() {
                    return this.key;
                }

                public final List<ActiveRecurringPayment> getPayments() {
                    return this.payments;
                }
            }
        }

        /* compiled from: RecurringPlanViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal$Companion;", "", "<init>", "()V", "loading", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel$Internal;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Internal loading() {
                return new Internal(null, null, true, null, CollectionsKt.emptyList(), null, CollectionsKt.emptyList(), null, null, 258, null);
            }
        }
    }
}
