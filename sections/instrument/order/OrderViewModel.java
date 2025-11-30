package com.moneyfarm.sections.instrument.order;

import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.google.firebase.perf.util.Constants;
import com.moneyfarm.core.interactors.fees.PromoFreeCashbackMapper;
import com.moneyfarm.core.interactors.fees.PromoFreeFeesUseCase;
import com.moneyfarm.core.interactors.trading.InstrumentDetailsUseCase;
import com.moneyfarm.core.interactors.trading.TradingOrderUseCase;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.trading.CancellationRequestUser;
import com.moneyfarm.domain.entities.trading.MarketFeeTypeEntity;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import com.moneyfarm.domain.entities.trading.ReservationTypeEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountTypeEntity;
import com.moneyfarm.domain.entities.trading.TradingCancellation;
import com.moneyfarm.domain.entities.trading.TradingCancellationStatus;
import com.moneyfarm.domain.entities.trading.TradingCostEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderDetailEntity;
import com.moneyfarm.domain.entities.trading.TradingReservationEntity;
import com.moneyfarm.domain.entities.trading.TradingTimeInForce;
import com.moneyfarm.domain.entities.trading.TradingTypeEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.navigation.AbsNavigationFlowViewModel;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.instrument.composable.BottomSheetEffect;
import com.moneyfarm.sections.instrument.composable.OrderItemUIModel;
import com.moneyfarm.sections.instrument.extensions.MarketFeesUtilsKt;
import com.moneyfarm.sections.instrument.model.OrderItemStyle;
import com.moneyfarm.sections.instrument.order.model.OrderResultStatus;
import com.moneyfarm.sections.instrument.order.model.OrderResultUIModel;
import com.moneyfarm.sections.instrument.order.model.OrderSideEffect;
import com.moneyfarm.sections.instrument.order.model.OrderStatus;
import com.moneyfarm.sections.instrument.order.model.OrderUIModel;
import com.moneyfarm.sections.instrument.order.navigation.OrderRoute;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.ui.models.NotificationUiModel;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: OrderViewModel.kt */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 L2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003LMNBM\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:J\u000e\u0010;\u001a\u0002082\u0006\u00109\u001a\u00020:J\u001c\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=2\u0006\u0010,\u001a\u00020-H\u0086@¢\u0006\u0002\u0010?J\u000e\u0010@\u001a\u0004\u0018\u00010A*\u00020BH\u0002J\u0012\u0010C\u001a\u0004\u0018\u00010A2\b\u0010D\u001a\u0004\u0018\u00010EJ\u0012\u0010F\u001a\u0004\u0018\u00010A2\b\u0010D\u001a\u0004\u0018\u00010EJ\u0006\u0010G\u001a\u000208J\u000e\u0010H\u001a\u0002082\u0006\u0010I\u001a\u00020)J\u0006\u0010J\u001a\u000208J\u0006\u0010K\u001a\u000208R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c0\u00188F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001aR\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0018¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u00188F¢\u0006\u0006\u001a\u0004\b'\u0010\u001aR\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u00188F¢\u0006\u0006\u001a\u0004\b+\u0010\u001aR\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u00102\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u0006O"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/OrderViewModel;", "Lcom/moneyfarm/navigation/AbsNavigationFlowViewModel;", "Lcom/moneyfarm/sections/instrument/order/navigation/OrderRoute;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "getTradingOrderUseCase", "Lcom/moneyfarm/core/interactors/trading/TradingOrderUseCase;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "instrumentDetailsUseCase", "Lcom/moneyfarm/core/interactors/trading/InstrumentDetailsUseCase;", "promoFreeFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/PromoFreeFeesUseCase;", "promoFreeCashbackMapper", "Lcom/moneyfarm/core/interactors/fees/PromoFreeCashbackMapper;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/core/interactors/trading/TradingOrderUseCase;Lcom/moneyfarm/core/utils/PreferencesManager;Lcom/moneyfarm/core/interactors/trading/InstrumentDetailsUseCase;Lcom/moneyfarm/core/interactors/fees/PromoFreeFeesUseCase;Lcom/moneyfarm/core/interactors/fees/PromoFreeCashbackMapper;Lcom/moneyfarm/navigation/routing/NavigationFlow;)V", "mNavigateLiveData", "Lkotlinx/coroutines/flow/MutableStateFlow;", "navigateLiveData", "Lkotlinx/coroutines/flow/StateFlow;", "getNavigateLiveData", "()Lkotlinx/coroutines/flow/StateFlow;", "mOrderResultState", "Lkotlin/Result;", "Lcom/moneyfarm/sections/instrument/order/model/OrderResultUIModel;", "orderResultState", "getOrderResultState", "mStateFlow", "Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OrderDetailState;", "stateFlow", "getStateFlow", "_sideEffectFlow", "Lcom/moneyfarm/sections/instrument/order/model/OrderSideEffect;", "sideEffectFlow", "getSideEffectFlow", "_bottomSheetEffect", "Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect;", "bottomSheetEffect", "getBottomSheetEffect", "order", "Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel;", "getOrder", "()Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel;", "setOrder", "(Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel;)V", "orderResult", "getOrderResult", "()Lcom/moneyfarm/sections/instrument/order/model/OrderResultUIModel;", "setOrderResult", "(Lcom/moneyfarm/sections/instrument/order/model/OrderResultUIModel;)V", "getOrderById", "", "orderId", "", "cancelOrder", "buildOrderDetailsScreenEntries", "", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel;", "(Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toNotification", "Lcom/moneyfarm/ui/models/NotificationUiModel;", "Lcom/moneyfarm/domain/entities/trading/TradingCancellation;", "getAutomatedNotification", "cancellationStatus", "Lcom/moneyfarm/domain/entities/trading/TradingCancellationStatus;", "getRegularNotification", "errorOrder", "updateBottomSheet", "state", "navigateToInstrumentDetail", "navigateToInstrumentTrading", "Companion", "OrderDetailState", "OperationUiButton", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OrderViewModel extends AbsNavigationFlowViewModel<OrderRoute> {
    private static final int BOND_CANCELLATION_LIMIT_DAYS = 14;
    private final MutableStateFlow<BottomSheetEffect> _bottomSheetEffect;
    private final MutableStateFlow<OrderSideEffect> _sideEffectFlow;
    private final TradingOrderUseCase getTradingOrderUseCase;
    private final InstrumentDetailsUseCase instrumentDetailsUseCase;
    private final MutableStateFlow<OrderRoute> mNavigateLiveData;
    private final MutableStateFlow<Result<OrderResultUIModel>> mOrderResultState;
    private final MutableStateFlow<OrderDetailState> mStateFlow;
    private OrderUIModel order;
    private OrderResultUIModel orderResult;
    private final PreferencesManager preferencesManager;
    private final PromoFreeCashbackMapper promoFreeCashbackMapper;
    private final PromoFreeFeesUseCase promoFreeFeesUseCase;
    private final StateFlow<OrderDetailState> stateFlow;
    private final TradingRepository tradingRepository;
    private final UserDataSource userDataSource;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final BigDecimal VOLATILITY_RESERVE = new BigDecimal(0.02d);

    /* compiled from: OrderViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TradingCancellationStatus.values().length];
            try {
                iArr[TradingCancellationStatus.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TradingCancellationStatus.Sent.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TradingCancellationStatus.Requested.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TradingCancellationStatus.Acknowledged.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TradingCancellationStatus.Complete.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TradingCancellationStatus.Rejected.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TradingCancellationStatus.Unknown.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderViewModel(UserDataSource userDataSource, TradingRepository tradingRepository, TradingOrderUseCase getTradingOrderUseCase, PreferencesManager preferencesManager, InstrumentDetailsUseCase instrumentDetailsUseCase, PromoFreeFeesUseCase promoFreeFeesUseCase, PromoFreeCashbackMapper promoFreeCashbackMapper, NavigationFlow<OrderRoute> navigationFlow) {
        super(navigationFlow);
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        Intrinsics.checkNotNullParameter(getTradingOrderUseCase, "getTradingOrderUseCase");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        Intrinsics.checkNotNullParameter(instrumentDetailsUseCase, "instrumentDetailsUseCase");
        Intrinsics.checkNotNullParameter(promoFreeFeesUseCase, "promoFreeFeesUseCase");
        Intrinsics.checkNotNullParameter(promoFreeCashbackMapper, "promoFreeCashbackMapper");
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        this.userDataSource = userDataSource;
        this.tradingRepository = tradingRepository;
        this.getTradingOrderUseCase = getTradingOrderUseCase;
        this.preferencesManager = preferencesManager;
        this.instrumentDetailsUseCase = instrumentDetailsUseCase;
        this.promoFreeFeesUseCase = promoFreeFeesUseCase;
        this.promoFreeCashbackMapper = promoFreeCashbackMapper;
        this.mNavigateLiveData = StateFlowKt.MutableStateFlow(null);
        this.mOrderResultState = StateFlowKt.MutableStateFlow(null);
        MutableStateFlow<OrderDetailState> MutableStateFlow = StateFlowKt.MutableStateFlow(OrderDetailState.Loading.INSTANCE);
        this.mStateFlow = MutableStateFlow;
        this.stateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this._sideEffectFlow = StateFlowKt.MutableStateFlow(OrderSideEffect.Idle.INSTANCE);
        this._bottomSheetEffect = StateFlowKt.MutableStateFlow(BottomSheetEffect.Hide.INSTANCE);
    }

    /* compiled from: OrderViewModel.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0012\u0010\u000e\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J*\u0010\u000f\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u001a\u0010\u0014\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u001a\u0010\u0017\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J\u001a\u0010\u0018\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J\u001a\u0010\u0019\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J\u001a\u0010\u001a\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J\"\u0010\u001b\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\f\u001a\u00020\rH\u0002J\u001a\u0010\u001f\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J\u001a\u0010 \u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J\u001a\u0010!\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J\u001a\u0010\"\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J\u001a\u0010#\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J!\u0010$\u001a\u00020\u001e*\u00020%2\u0010\b\u0002\u0010&\u001a\n\u0018\u00010'j\u0004\u0018\u0001`(¢\u0006\u0002\u0010)R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/OrderViewModel$Companion;", "", "<init>", "()V", "BOND_CANCELLATION_LIMIT_DAYS", "", "VOLATILITY_RESERVE", "Ljava/math/BigDecimal;", "addTicketInfo", "", "", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel;", "order", "Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel;", "addDivider", "addCostsAndFeesEntries", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "hasPromo", "", "gsIssuanceEntries", "orderDetail", "Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel$InstrumentUiModel$GSBond;", "addOrderStatusAndType", "addAssetPriceEntries", "addLimitPrice", "addAmountFilter", "addAmount", "privateMode", "getValuePortfolioBased", "", "addQuantityEntry", "addTotalCostEntry", "addOrderExpiryEntry", "addFxRate", "addVolatilityReservation", "getTimeInForceFormatted", "Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "expireOn", "", "Lcom/moneyfarm/domain/entities/DateTime;", "(Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;Ljava/lang/Long;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {

        /* compiled from: OrderViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;
            public static final /* synthetic */ int[] $EnumSwitchMapping$2;
            public static final /* synthetic */ int[] $EnumSwitchMapping$3;

            static {
                int[] iArr = new int[MarketFeeTypeEntity.values().length];
                try {
                    iArr[MarketFeeTypeEntity.CurrencyConversionFee.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MarketFeeTypeEntity.StampDuty.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MarketFeeTypeEntity.MyStampDuty.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[MarketFeeTypeEntity.GBStampDuty.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[MarketFeeTypeEntity.IEStampDuty.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[MarketFeeTypeEntity.HKStampDuty.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[MarketFeeTypeEntity.GBPTMLevy.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[MarketFeeTypeEntity.IEIrishPTML.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[MarketFeeTypeEntity.ItFinancialTransactionTax.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[MarketFeeTypeEntity.EsFinancialTransactionTax.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[MarketFeeTypeEntity.FrFinancialTransactionTax.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[MarketFeeTypeEntity.BeStockExchangeTax012.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[MarketFeeTypeEntity.BeStockExchangeTax035.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[MarketFeeTypeEntity.BeStockExchangeTax132.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[MarketFeeTypeEntity.ZASecurityTransferTax.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[MarketFeeTypeEntity.AccruedInterestWithholdingTax.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[MarketFeeTypeEntity.IssueDiscountWithholdingTax.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[MarketFeeTypeEntity.TradingFee.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[MarketFeeTypeEntity.AdvisoryFee.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[MarketFeeTypeEntity.AccruedInterest.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                try {
                    iArr[MarketFeeTypeEntity.Unknown.ordinal()] = 21;
                } catch (NoSuchFieldError unused21) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[OrderStatus.values().length];
                try {
                    iArr2[OrderStatus.Pending.ordinal()] = 1;
                } catch (NoSuchFieldError unused22) {
                }
                try {
                    iArr2[OrderStatus.Accepted.ordinal()] = 2;
                } catch (NoSuchFieldError unused23) {
                }
                try {
                    iArr2[OrderStatus.PartiallyFilled.ordinal()] = 3;
                } catch (NoSuchFieldError unused24) {
                }
                try {
                    iArr2[OrderStatus.Filled.ordinal()] = 4;
                } catch (NoSuchFieldError unused25) {
                }
                try {
                    iArr2[OrderStatus.Rejected.ordinal()] = 5;
                } catch (NoSuchFieldError unused26) {
                }
                try {
                    iArr2[OrderStatus.MissingResource.ordinal()] = 6;
                } catch (NoSuchFieldError unused27) {
                }
                try {
                    iArr2[OrderStatus.Expired.ordinal()] = 7;
                } catch (NoSuchFieldError unused28) {
                }
                try {
                    iArr2[OrderStatus.PartiallyFilledExpired.ordinal()] = 8;
                } catch (NoSuchFieldError unused29) {
                }
                try {
                    iArr2[OrderStatus.Cancelled.ordinal()] = 9;
                } catch (NoSuchFieldError unused30) {
                }
                try {
                    iArr2[OrderStatus.PartiallyFilledCancelled.ordinal()] = 10;
                } catch (NoSuchFieldError unused31) {
                }
                try {
                    iArr2[OrderStatus.Unknown.ordinal()] = 11;
                } catch (NoSuchFieldError unused32) {
                }
                $EnumSwitchMapping$1 = iArr2;
                int[] iArr3 = new int[TradingAmountTypeEntity.values().length];
                try {
                    iArr3[TradingAmountTypeEntity.Quantity.ordinal()] = 1;
                } catch (NoSuchFieldError unused33) {
                }
                try {
                    iArr3[TradingAmountTypeEntity.Money.ordinal()] = 2;
                } catch (NoSuchFieldError unused34) {
                }
                $EnumSwitchMapping$2 = iArr3;
                int[] iArr4 = new int[TradingTimeInForce.values().length];
                try {
                    iArr4[TradingTimeInForce.Day.ordinal()] = 1;
                } catch (NoSuchFieldError unused35) {
                }
                try {
                    iArr4[TradingTimeInForce.GoodTillDate.ordinal()] = 2;
                } catch (NoSuchFieldError unused36) {
                }
                try {
                    iArr4[TradingTimeInForce.GoodTillCancel.ordinal()] = 3;
                } catch (NoSuchFieldError unused37) {
                }
                $EnumSwitchMapping$3 = iArr4;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addTicketInfo(List<OrderItemUIModel> list, OrderUIModel orderUIModel) {
            list.add(new OrderItemUIModel.TicketInfo(orderUIModel.getTitleHeader(), orderUIModel.getSubTitleHeader(), orderUIModel.getIconUrl(), orderUIModel.getIconPlaceholderRes()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addDivider(List<OrderItemUIModel> list) {
            list.add(OrderItemUIModel.Divider.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:19:0x00f1 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0083 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void addCostsAndFeesEntries(List<OrderItemUIModel> list, OrderUIModel orderUIModel, UserEntity userEntity, boolean z) {
            OrderItemUIModel.InfoContent.Action action;
            if (userEntity.getPlatform() == PlatformEntity.IT && Math.abs(orderUIModel.totalWithholdingTaxCosts()) > 0.0d) {
                list.add(new OrderItemUIModel.ItemInfo(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13981getInstrumentOrderBondWithholdingTaxJxLJQgU(), new MfSParam[0]), new OrderItemUIModel.InfoContent.Action(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13983getInstrumentOrderBondWithholdingTaxInfoTitleJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13982getInstrumentOrderBondWithholdingTaxInfoDescriptionJxLJQgU(), new MfSParam[0]), null, 4, null), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, Math.abs(orderUIModel.totalWithholdingTaxCosts()), false, false, (String) null, false, 30, (Object) null), null, null, null, 56, null));
            }
            for (TradingCostEntity tradingCostEntity : CollectionsKt.sortedWith(orderUIModel.getCosts(), new Comparator() { // from class: com.moneyfarm.sections.instrument.order.OrderViewModel$Companion$addCostsAndFeesEntries$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(MarketFeesUtilsKt.order(((TradingCostEntity) t).getType())), Integer.valueOf(MarketFeesUtilsKt.order(((TradingCostEntity) t2).getType())));
                }
            })) {
                String title = MarketFeesUtilsKt.toTitle(tradingCostEntity.getType(), orderUIModel.getStatus());
                switch (WhenMappings.$EnumSwitchMapping$0[tradingCostEntity.getType().ordinal()]) {
                    case 1:
                        action = new OrderItemUIModel.InfoContent.Action(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14004getInstrumentOrderFxRateFeesModalTitleJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14003getInstrumentOrderFxRateFeesModalDescriptionJxLJQgU(), new MfSParam[0]), null, 4, null);
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                        action = null;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                if (tradingCostEntity.getType() == MarketFeeTypeEntity.TradingFee) {
                    if (tradingCostEntity.getValue() == 0.0d && !z) {
                    }
                    if (title == null) {
                        list.add(new OrderItemUIModel.ItemInfo(isNotAttached.m4toTextrcJrKQc(title, new MfSParam[0]), action, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, tradingCostEntity.getValue(), false, false, (String) null, false, 30, (Object) null), null, null, null, 56, null));
                    }
                } else if (tradingCostEntity.getValue() != 0.0d) {
                    if (title == null) {
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void gsIssuanceEntries(List<OrderItemUIModel> list, OrderUIModel.InstrumentUiModel.GSBond gSBond) {
            String formatDateMedium = MfStringUtils.INSTANCE.formatDateMedium(gSBond.getIssueDate());
            if (formatDateMedium != null) {
                list.add(new OrderItemUIModel.ItemInfo(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14009getInstrumentOrderIssueDateJxLJQgU(), new MfSParam[0]), null, formatDateMedium, null, null, null, 58, null));
            }
            String formatDateMedium2 = MfStringUtils.INSTANCE.formatDateMedium(gSBond.getMaturityDate());
            if (formatDateMedium2 != null) {
                list.add(new OrderItemUIModel.ItemInfo(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14013getInstrumentOrderMaturityDateJxLJQgU(), new MfSParam[0]), null, formatDateMedium2, null, null, null, 58, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addOrderStatusAndType(List<OrderItemUIModel> list, OrderUIModel orderUIModel) {
            Pair pair;
            OrderItemUIModel.InfoContent.Action action = null;
            if (orderUIModel.getStatus() == OrderStatus.Pending || orderUIModel.getStatus() == OrderStatus.Accepted) {
                int i = WhenMappings.$EnumSwitchMapping$1[orderUIModel.getStatus().ordinal()];
                if (i == 1) {
                    pair = new Pair(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14065getInstrumentOrderStatusPendingModalTitleJxLJQgU()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14064getInstrumentOrderStatusPendingModalDescriptionJxLJQgU()));
                } else {
                    pair = i != 2 ? null : new Pair(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14055getInstrumentOrderStatusAcceptedModalTitleJxLJQgU()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14054getInstrumentOrderStatusAcceptedModalDescriptionJxLJQgU()));
                }
                if (pair != null) {
                    action = new OrderItemUIModel.InfoContent.Action(isNotAttached.m4toTextrcJrKQc(((MfSSmithersKey) pair.getFirst()).m12710unboximpl(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(((MfSSmithersKey) pair.getSecond()).m12710unboximpl(), new MfSParam[0]), null, 4, null);
                }
            }
            list.add(new OrderItemUIModel.ItemInfo(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14052getInstrumentOrderStatusJxLJQgU(), new MfSParam[0]), action, orderUIModel.getStatus().getLabel(), null, Integer.valueOf(orderUIModel.getStatus().getColor()), new OrderItemStyle.Normal(false), 8, null));
            list.add(new OrderItemUIModel.ItemInfo(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14014getInstrumentOrderOrderTypeJxLJQgU(), new MfSParam[0]), null, orderUIModel.getOrderTypeLabel(), null, null, new OrderItemStyle.Normal(false), 26, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addAssetPriceEntries(List<OrderItemUIModel> list, OrderUIModel orderUIModel) {
            String m14010getInstrumentOrderLatestPriceJxLJQgU;
            String m13998getInstrumentOrderFilledPriceJxLJQgU;
            if (orderUIModel.getStatus() == OrderStatus.Filled) {
                MfS.Companion companion = MfS.INSTANCE;
                if (orderUIModel.getAssetType() == AssetTypeEntity.BOND) {
                    m13998getInstrumentOrderFilledPriceJxLJQgU = MfSSmithersKey.INSTANCE.m13979getInstrumentOrderBondPriceJxLJQgU();
                } else {
                    m13998getInstrumentOrderFilledPriceJxLJQgU = MfSSmithersKey.INSTANCE.m13998getInstrumentOrderFilledPriceJxLJQgU();
                }
                String m12700smithersCeaDx_A = companion.m12700smithersCeaDx_A(m13998getInstrumentOrderFilledPriceJxLJQgU, new MfSParam[0]);
                InstrumentUtils instrumentUtils = InstrumentUtils.INSTANCE;
                Double filledPrice = orderUIModel.getFilledPrice();
                list.add(new OrderItemUIModel.ItemInfo(m12700smithersCeaDx_A, null, instrumentUtils.formatInstrumentPrice(Double.valueOf(filledPrice != null ? filledPrice.doubleValue() : 0.0d), orderUIModel.getAssetType(), orderUIModel.getCurrency()), null, null, null, 58, null));
                return;
            }
            MfS.Companion companion2 = MfS.INSTANCE;
            if (orderUIModel.getInstrumentDetail() instanceof OrderUIModel.InstrumentUiModel.GSBond) {
                m14010getInstrumentOrderLatestPriceJxLJQgU = MfSSmithersKey.INSTANCE.m13979getInstrumentOrderBondPriceJxLJQgU();
            } else {
                m14010getInstrumentOrderLatestPriceJxLJQgU = MfSSmithersKey.INSTANCE.m14010getInstrumentOrderLatestPriceJxLJQgU();
            }
            MfSParam[] mfSParamArr = new MfSParam[1];
            MfSParam.Key.Hour hour = MfSParam.Key.Hour.INSTANCE;
            String lastUpdatePrice = orderUIModel.getLastUpdatePrice();
            if (lastUpdatePrice == null) {
                lastUpdatePrice = "";
            }
            mfSParamArr[0] = new MfSParam(hour, lastUpdatePrice);
            list.add(new OrderItemUIModel.ItemInfo(companion2.m12700smithersCeaDx_A(m14010getInstrumentOrderLatestPriceJxLJQgU, mfSParamArr), null, InstrumentUtils.INSTANCE.formatInstrumentPrice(Double.valueOf(orderUIModel.price()), orderUIModel.getAssetType(), orderUIModel.getCurrency()), null, null, null, 58, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addLimitPrice(List<OrderItemUIModel> list, OrderUIModel orderUIModel) {
            if (orderUIModel.isLimitOrder()) {
                String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14012getInstrumentOrderLimitPriceJxLJQgU(), new MfSParam[0]);
                InstrumentUtils instrumentUtils = InstrumentUtils.INSTANCE;
                Double limitPrice = orderUIModel.getLimitPrice();
                list.add(new OrderItemUIModel.ItemInfo(m12700smithersCeaDx_A, null, instrumentUtils.formatInstrumentPrice(Double.valueOf(limitPrice != null ? limitPrice.doubleValue() : 0.0d), orderUIModel.getAssetType(), orderUIModel.getCurrency()), null, null, null, 58, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addAmountFilter(List<OrderItemUIModel> list, OrderUIModel orderUIModel) {
            String m14022getInstrumentOrderQuantitySpecifiedJxLJQgU;
            String formatAmount$default;
            BigDecimal bigDecimal;
            MfS.Companion companion = MfS.INSTANCE;
            int i = WhenMappings.$EnumSwitchMapping$2[orderUIModel.getAmount().getType().ordinal()];
            if (i == 1) {
                m14022getInstrumentOrderQuantitySpecifiedJxLJQgU = MfSSmithersKey.INSTANCE.m14022getInstrumentOrderQuantitySpecifiedJxLJQgU();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                m14022getInstrumentOrderQuantitySpecifiedJxLJQgU = MfSSmithersKey.INSTANCE.m13974getInstrumentOrderAmountSpecifiedJxLJQgU();
            }
            String m12700smithersCeaDx_A = companion.m12700smithersCeaDx_A(m14022getInstrumentOrderQuantitySpecifiedJxLJQgU, new MfSParam[0]);
            if (orderUIModel.getAssetType() == AssetTypeEntity.BOND) {
                OrderUIModel.InstrumentUiModel instrumentDetail = orderUIModel.getInstrumentDetail();
                OrderUIModel.InstrumentUiModel.SecondaryMarketBond secondaryMarketBond = instrumentDetail instanceof OrderUIModel.InstrumentUiModel.SecondaryMarketBond ? (OrderUIModel.InstrumentUiModel.SecondaryMarketBond) instrumentDetail : null;
                if (secondaryMarketBond != null) {
                    TradingOrderDetailEntity.AccruedInterest accruedInterest = secondaryMarketBond.getAccruedInterest();
                    if (accruedInterest == null || (bigDecimal = accruedInterest.getAmount()) == null) {
                        bigDecimal = BigDecimal.ZERO;
                    }
                    OrderItemUIModel.InfoContent.Action action = new OrderItemUIModel.InfoContent.Action(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13977getInstrumentOrderBondAccruedInterestInfoTitleJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13976getInstrumentOrderBondAccruedInterestInfoDescriptionJxLJQgU(), new MfSParam[0]), null, 4, null);
                    InstrumentUtils instrumentUtils = InstrumentUtils.INSTANCE;
                    Intrinsics.checkNotNull(bigDecimal);
                    list.add(new OrderItemUIModel.ItemInfo(m12700smithersCeaDx_A, action, InstrumentUtils.formatCurrencyBasedInstrumentPrice$default(instrumentUtils, bigDecimal, 0, 0, null, 14, null), null, null, null, 56, null));
                    return;
                }
                return;
            }
            if (orderUIModel.getAmount().getType() == TradingAmountTypeEntity.Quantity) {
                formatAmount$default = OrderUIModel.quantityFormatted$default(orderUIModel, false, 1, null);
            } else {
                formatAmount$default = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, orderUIModel.totalAmount(), false, false, orderUIModel.getCurrency(), false, 22, (Object) null);
            }
            list.add(new OrderItemUIModel.ItemInfo(m12700smithersCeaDx_A, null, formatAmount$default, null, null, null, 58, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addAmount(List<OrderItemUIModel> list, OrderUIModel orderUIModel, boolean z) {
            String m12700smithersCeaDx_A;
            BigDecimal bigDecimal;
            String str = null;
            if (orderUIModel.getAssetType() == AssetTypeEntity.BOND) {
                OrderUIModel.InstrumentUiModel instrumentDetail = orderUIModel.getInstrumentDetail();
                OrderUIModel.InstrumentUiModel.SecondaryMarketBond secondaryMarketBond = instrumentDetail instanceof OrderUIModel.InstrumentUiModel.SecondaryMarketBond ? (OrderUIModel.InstrumentUiModel.SecondaryMarketBond) instrumentDetail : null;
                if (secondaryMarketBond != null) {
                    TradingOrderDetailEntity.AccruedInterest accruedInterest = secondaryMarketBond.getAccruedInterest();
                    if (accruedInterest == null || (bigDecimal = accruedInterest.getAmount()) == null) {
                        bigDecimal = BigDecimal.ZERO;
                    }
                    String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13975getInstrumentOrderBondAccruedInterestJxLJQgU(), new MfSParam[0]);
                    OrderItemUIModel.InfoContent.Action action = new OrderItemUIModel.InfoContent.Action(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13977getInstrumentOrderBondAccruedInterestInfoTitleJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13976getInstrumentOrderBondAccruedInterestInfoDescriptionJxLJQgU(), new MfSParam[0]), null, 4, null);
                    InstrumentUtils instrumentUtils = InstrumentUtils.INSTANCE;
                    Intrinsics.checkNotNull(bigDecimal);
                    list.add(new OrderItemUIModel.ItemInfo(m12700smithersCeaDx_A2, action, InstrumentUtils.formatCurrencyBasedInstrumentPrice$default(instrumentUtils, bigDecimal, 0, 0, null, 14, null), null, null, null, 56, null));
                    return;
                }
                return;
            }
            if (z) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13973getInstrumentOrderAmountObfuscatedJxLJQgU(), new MfSParam[0]);
            } else {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13972getInstrumentOrderAmountJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, OrderUIModel.quantityFormatted$default(orderUIModel, false, 1, null)), new MfSParam(MfSParam.Key.Price.INSTANCE, InstrumentUtils.INSTANCE.formatInstrumentPrice(Double.valueOf(orderUIModel.price()), orderUIModel.getAssetType(), orderUIModel.getCurrency())));
            }
            String str2 = m12700smithersCeaDx_A;
            String formatAmount$default = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, orderUIModel.totalAmount(), false, false, orderUIModel.getCurrency(), false, 22, (Object) null);
            String valuePortfolioBased = getValuePortfolioBased(orderUIModel);
            if (valuePortfolioBased != null) {
                str = "~" + valuePortfolioBased;
            }
            list.add(new OrderItemUIModel.ItemInfo(str2, null, formatAmount$default, str, null, null, 50, null));
        }

        private final String getValuePortfolioBased(OrderUIModel order) {
            Double localAmount = order.localAmount();
            if (localAmount == null) {
                return null;
            }
            return MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, localAmount.doubleValue(), false, false, (String) null, false, 30, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addQuantityEntry(List<OrderItemUIModel> list, OrderUIModel orderUIModel) {
            if (orderUIModel.getAssetType() == AssetTypeEntity.BOND) {
                list.add(new OrderItemUIModel.ItemInfo(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13980getInstrumentOrderBondQuantityJxLJQgU(), new MfSParam[0]), null, orderUIModel.quantityFormatted(true), null, null, null, 58, null));
                list.add(new OrderItemUIModel.ItemInfo(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13978getInstrumentOrderBondAmountJxLJQgU(), new MfSParam[0]), null, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, orderUIModel.quantity() * orderUIModel.price(), false, false, (String) null, false, 30, (Object) null), null, null, null, 58, null));
            } else {
                list.add(new OrderItemUIModel.ItemInfo(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14021getInstrumentOrderQuantityJxLJQgU(), new MfSParam[0]), null, orderUIModel.quantityFormatted(true), null, null, null, 58, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addTotalCostEntry(List<OrderItemUIModel> list, OrderUIModel orderUIModel) {
            String m14070getInstrumentOrderTotalAmountJxLJQgU;
            if (orderUIModel.getSide() == InstrumentTradingFlowTypeUI.Buy) {
                m14070getInstrumentOrderTotalAmountJxLJQgU = orderUIModel.getStatus() != OrderStatus.Filled ? MfSSmithersKey.INSTANCE.m15481getPortfolioAssetsInstrumentTradingReviewTotalCostJxLJQgU() : MfSSmithersKey.INSTANCE.m14071getInstrumentOrderTotalCostJxLJQgU();
            } else if (orderUIModel.getStatus() != OrderStatus.Filled) {
                m14070getInstrumentOrderTotalAmountJxLJQgU = MfSSmithersKey.INSTANCE.m15480getPortfolioAssetsInstrumentTradingReviewTotalAmountJxLJQgU();
            } else {
                m14070getInstrumentOrderTotalAmountJxLJQgU = MfSSmithersKey.INSTANCE.m14070getInstrumentOrderTotalAmountJxLJQgU();
            }
            list.add(new OrderItemUIModel.ItemInfo(MfS.INSTANCE.m12700smithersCeaDx_A(m14070getInstrumentOrderTotalAmountJxLJQgU, new MfSParam[0]), null, orderUIModel.orderCostAmount(), null, null, OrderItemStyle.Bold.INSTANCE, 26, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addOrderExpiryEntry(List<OrderItemUIModel> list, OrderUIModel orderUIModel) {
            if (orderUIModel.isLimitOrder()) {
                String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13994getInstrumentOrderExpireJxLJQgU(), new MfSParam[0]);
                TradingTimeInForce timeInForce = orderUIModel.getTimeInForce();
                String timeInForceFormatted = timeInForce != null ? getTimeInForceFormatted(timeInForce, orderUIModel.getExpireOn()) : null;
                if (timeInForceFormatted == null) {
                    timeInForceFormatted = "";
                }
                list.add(new OrderItemUIModel.ItemInfo(m12700smithersCeaDx_A, null, timeInForceFormatted, null, null, null, 58, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addFxRate(List<OrderItemUIModel> list, OrderUIModel orderUIModel) {
            String m4toTextrcJrKQc;
            String fxRateFormatted = orderUIModel.getFxRateFormatted();
            if (fxRateFormatted != null) {
                switch (WhenMappings.$EnumSwitchMapping$1[orderUIModel.getStatus().ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14000getInstrumentOrderFxRateEstJxLJQgU(), new MfSParam[0]);
                        break;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                        m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13999getInstrumentOrderFxRateJxLJQgU(), new MfSParam[0]);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                list.add(new OrderItemUIModel.ItemInfo(m4toTextrcJrKQc, null, fxRateFormatted, null, null, null, 58, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addVolatilityReservation(List<OrderItemUIModel> list, OrderUIModel orderUIModel) {
            Object obj;
            Iterator<T> it = orderUIModel.getTradingReservation().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (((TradingReservationEntity) obj).getType() == ReservationTypeEntity.VolatilityBuffer) {
                        break;
                    }
                }
            }
            TradingReservationEntity tradingReservationEntity = (TradingReservationEntity) obj;
            if (tradingReservationEntity != null) {
                OrderViewModel.INSTANCE.addDivider(list);
                TradingInfoModalUIModel.VolatilityReserveLimit volatilityReserveLimit = new TradingInfoModalUIModel.VolatilityReserveLimit(OrderViewModel.VOLATILITY_RESERVE);
                list.add(new OrderItemUIModel.ItemInfo(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15497xc1a67179(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, OrderViewModel.VOLATILITY_RESERVE, false, 2, null))), new OrderItemUIModel.InfoContent.Action(volatilityReserveLimit.getTitle(), volatilityReserveLimit.getDescription(), volatilityReserveLimit.getButtonTitle()), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, tradingReservationEntity.getValue(), false, false, (String) null, false, 30, (Object) null), null, null, null, 56, null));
            }
        }

        public static /* synthetic */ String getTimeInForceFormatted$default(Companion companion, TradingTimeInForce tradingTimeInForce, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                l = null;
            }
            return companion.getTimeInForceFormatted(tradingTimeInForce, l);
        }

        public final String getTimeInForceFormatted(TradingTimeInForce tradingTimeInForce, Long l) {
            String str;
            Intrinsics.checkNotNullParameter(tradingTimeInForce, "<this>");
            int i = WhenMappings.$EnumSwitchMapping$3[tradingTimeInForce.ordinal()];
            if (i == 1) {
                return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15291getPortfolioAssetsInstrumentTradingDayJxLJQgU(), new MfSParam[0]);
            }
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15289getPortfolioAssetsInstrumentTradingCanceledJxLJQgU(), new MfSParam[0]);
            }
            String m15309getPortfolioAssetsInstrumentTradingGoodUntilDateJxLJQgU = MfSSmithersKey.INSTANCE.m15309getPortfolioAssetsInstrumentTradingGoodUntilDateJxLJQgU();
            MfSParam[] mfSParamArr = new MfSParam[1];
            MfSParam.Key.Date date = MfSParam.Key.Date.INSTANCE;
            if (l != null) {
                str = MfStringUtils.INSTANCE.formatDateShortDayMonth(new Date(l.longValue()));
            } else {
                str = null;
            }
            mfSParamArr[0] = new MfSParam(date, str);
            return isNotAttached.m4toTextrcJrKQc(m15309getPortfolioAssetsInstrumentTradingGoodUntilDateJxLJQgU, mfSParamArr);
        }
    }

    public final StateFlow<OrderRoute> getNavigateLiveData() {
        return this.mNavigateLiveData;
    }

    public final StateFlow<Result<OrderResultUIModel>> getOrderResultState() {
        return this.mOrderResultState;
    }

    public final StateFlow<OrderDetailState> getStateFlow() {
        return this.stateFlow;
    }

    public final StateFlow<OrderSideEffect> getSideEffectFlow() {
        return this._sideEffectFlow;
    }

    public final StateFlow<BottomSheetEffect> getBottomSheetEffect() {
        return this._bottomSheetEffect;
    }

    public final OrderUIModel getOrder() {
        return this.order;
    }

    public final void setOrder(OrderUIModel orderUIModel) {
        this.order = orderUIModel;
    }

    public final OrderResultUIModel getOrderResult() {
        return this.orderResult;
    }

    public final void setOrderResult(OrderResultUIModel orderResultUIModel) {
        this.orderResult = orderResultUIModel;
    }

    public final void getOrderById(String orderId) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        MutableStateFlow<OrderDetailState> mutableStateFlow = this.mStateFlow;
        do {
        } while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), OrderDetailState.Loading.INSTANCE));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new OrderViewModel$getOrderById$2(this, orderId, null), 3, null);
    }

    public final void cancelOrder(String orderId) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        this.mStateFlow.setValue(OrderDetailState.Loading.INSTANCE);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new OrderViewModel$cancelOrder$1(this, orderId, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object buildOrderDetailsScreenEntries(OrderUIModel orderUIModel, Continuation<? super List<? extends OrderItemUIModel>> continuation) {
        OrderViewModel$buildOrderDetailsScreenEntries$1 orderViewModel$buildOrderDetailsScreenEntries$1;
        int i;
        UserEntity cachedUserEntity;
        Object invoke;
        List createListBuilder;
        List build;
        if (continuation instanceof OrderViewModel$buildOrderDetailsScreenEntries$1) {
            orderViewModel$buildOrderDetailsScreenEntries$1 = (OrderViewModel$buildOrderDetailsScreenEntries$1) continuation;
            if ((orderViewModel$buildOrderDetailsScreenEntries$1.label & Integer.MIN_VALUE) != 0) {
                orderViewModel$buildOrderDetailsScreenEntries$1.label -= Integer.MIN_VALUE;
                Object obj = orderViewModel$buildOrderDetailsScreenEntries$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = orderViewModel$buildOrderDetailsScreenEntries$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    cachedUserEntity = this.userDataSource.getCachedUserEntity();
                    if (cachedUserEntity != null) {
                        PromoFreeFeesUseCase promoFreeFeesUseCase = this.promoFreeFeesUseCase;
                        orderViewModel$buildOrderDetailsScreenEntries$1.L$0 = orderUIModel;
                        orderViewModel$buildOrderDetailsScreenEntries$1.L$1 = cachedUserEntity;
                        orderViewModel$buildOrderDetailsScreenEntries$1.I$0 = 0;
                        orderViewModel$buildOrderDetailsScreenEntries$1.label = 1;
                        invoke = promoFreeFeesUseCase.invoke(orderViewModel$buildOrderDetailsScreenEntries$1);
                        if (invoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return CollectionsKt.emptyList();
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i2 = orderViewModel$buildOrderDetailsScreenEntries$1.I$0;
                UserEntity userEntity = (UserEntity) orderViewModel$buildOrderDetailsScreenEntries$1.L$1;
                OrderUIModel orderUIModel2 = (OrderUIModel) orderViewModel$buildOrderDetailsScreenEntries$1.L$0;
                ResultKt.throwOnFailure(obj);
                cachedUserEntity = userEntity;
                orderUIModel = orderUIModel2;
                invoke = obj;
                PromoFreeFeesEntity promoFreeFeesEntity = (PromoFreeFeesEntity) ((Either) invoke).getOrNull();
                String instrumentId = orderUIModel.getInstrumentId();
                boolean hasAnyPromo = instrumentId != null ? this.promoFreeCashbackMapper.hasAnyPromo(promoFreeFeesEntity, instrumentId) : false;
                createListBuilder = CollectionsKt.createListBuilder();
                boolean privateModeEnabled = this.preferencesManager.getPrivateModeEnabled();
                if (orderUIModel.getStatus() != OrderStatus.Cancelled || orderUIModel.getStatus() == OrderStatus.Rejected) {
                    Companion companion = INSTANCE;
                    companion.addTicketInfo(createListBuilder, orderUIModel);
                    companion.addOrderStatusAndType(createListBuilder, orderUIModel);
                    companion.addLimitPrice(createListBuilder, orderUIModel);
                    companion.addAmountFilter(createListBuilder, orderUIModel);
                } else {
                    Companion companion2 = INSTANCE;
                    companion2.addTicketInfo(createListBuilder, orderUIModel);
                    companion2.addOrderStatusAndType(createListBuilder, orderUIModel);
                    if (orderUIModel.getInstrumentDetail() instanceof OrderUIModel.InstrumentUiModel.GSBond) {
                        companion2.gsIssuanceEntries(createListBuilder, (OrderUIModel.InstrumentUiModel.GSBond) orderUIModel.getInstrumentDetail());
                    }
                    companion2.addQuantityEntry(createListBuilder, orderUIModel);
                    companion2.addAssetPriceEntries(createListBuilder, orderUIModel);
                    companion2.addLimitPrice(createListBuilder, orderUIModel);
                    companion2.addAmount(createListBuilder, orderUIModel, privateModeEnabled);
                    companion2.addFxRate(createListBuilder, orderUIModel);
                    companion2.addOrderExpiryEntry(createListBuilder, orderUIModel);
                    companion2.addCostsAndFeesEntries(createListBuilder, orderUIModel, cachedUserEntity, hasAnyPromo);
                    companion2.addDivider(createListBuilder);
                    companion2.addTotalCostEntry(createListBuilder, orderUIModel);
                    if (orderUIModel.getFxRate() != null && orderUIModel.getOrderType() == TradingTypeEntity.Limit) {
                        companion2.addVolatilityReservation(createListBuilder, orderUIModel);
                    }
                }
                build = CollectionsKt.build(createListBuilder);
                if (build != null) {
                    return build;
                }
                return CollectionsKt.emptyList();
            }
        }
        orderViewModel$buildOrderDetailsScreenEntries$1 = new OrderViewModel$buildOrderDetailsScreenEntries$1(this, continuation);
        Object obj2 = orderViewModel$buildOrderDetailsScreenEntries$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = orderViewModel$buildOrderDetailsScreenEntries$1.label;
        if (i != 0) {
        }
        PromoFreeFeesEntity promoFreeFeesEntity2 = (PromoFreeFeesEntity) ((Either) invoke).getOrNull();
        String instrumentId2 = orderUIModel.getInstrumentId();
        if (instrumentId2 != null) {
        }
        createListBuilder = CollectionsKt.createListBuilder();
        boolean privateModeEnabled2 = this.preferencesManager.getPrivateModeEnabled();
        if (orderUIModel.getStatus() != OrderStatus.Cancelled) {
        }
        Companion companion3 = INSTANCE;
        companion3.addTicketInfo(createListBuilder, orderUIModel);
        companion3.addOrderStatusAndType(createListBuilder, orderUIModel);
        companion3.addLimitPrice(createListBuilder, orderUIModel);
        companion3.addAmountFilter(createListBuilder, orderUIModel);
        build = CollectionsKt.build(createListBuilder);
        if (build != null) {
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotificationUiModel toNotification(TradingCancellation tradingCancellation) {
        TradingCancellationStatus status;
        if (tradingCancellation.getUser() != null && tradingCancellation.getUser() == CancellationRequestUser.Automated && (status = tradingCancellation.getStatus()) != null && status.cancellationIsInProgress()) {
            return getAutomatedNotification(tradingCancellation.getStatus());
        }
        return getRegularNotification(tradingCancellation.getStatus());
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0055 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final NotificationUiModel getAutomatedNotification(TradingCancellationStatus cancellationStatus) {
        String str;
        String m4toTextrcJrKQc;
        switch (cancellationStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[cancellationStatus.ordinal()]) {
            case -1:
            case 6:
            case 7:
                str = null;
                if (str == null) {
                    return new NotificationUiModel(NotificationType.Info.INSTANCE, null, str, null, null, null, null, MenuKt.InTransitionDuration, null);
                }
                return null;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
            case 3:
                m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13966x5bdf08c8(), new MfSParam[0]);
                str = m4toTextrcJrKQc;
                if (str == null) {
                }
                break;
            case 4:
                m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13964x5ffbe2de(), new MfSParam[0]);
                str = m4toTextrcJrKQc;
                if (str == null) {
                }
                break;
            case 5:
                m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13965xeb4c0f8e(), new MfSParam[0]);
                str = m4toTextrcJrKQc;
                if (str == null) {
                }
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final NotificationUiModel getRegularNotification(TradingCancellationStatus cancellationStatus) {
        String str;
        String m4toTextrcJrKQc;
        switch (cancellationStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[cancellationStatus.ordinal()]) {
            case -1:
            case 5:
            case 7:
                str = null;
                if (str != null) {
                    return new NotificationUiModel(NotificationType.Info.INSTANCE, null, str, null, null, null, null, MenuKt.InTransitionDuration, null);
                }
                return null;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
            case 3:
            case 6:
                m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13988getInstrumentOrderCancelResultRequestedDescriptionJxLJQgU(), new MfSParam[0]);
                str = m4toTextrcJrKQc;
                if (str != null) {
                }
                break;
            case 4:
                m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13984getInstrumentOrderCancelResultAcknowledgedDescriptionJxLJQgU(), new MfSParam[0]);
                str = m4toTextrcJrKQc;
                if (str != null) {
                }
                break;
        }
    }

    public final void errorOrder() {
        String label;
        InstrumentTradingFlowTypeUI side;
        MfS.Companion companion = MfS.INSTANCE;
        String m13989getInstrumentOrderCancelResultTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13989getInstrumentOrderCancelResultTitleJxLJQgU();
        MfSParam[] mfSParamArr = new MfSParam[2];
        mfSParamArr[0] = new MfSParam(MfSParam.Key.Status.INSTANCE, OrderResultStatus.Rejected.getLabel());
        MfSParam.Key.Action action = MfSParam.Key.Action.INSTANCE;
        OrderUIModel orderUIModel = this.order;
        if (orderUIModel == null || (side = orderUIModel.getSide()) == null || (label = side.getLabel()) == null) {
            label = InstrumentTradingFlowTypeUI.Buy.getLabel();
        }
        mfSParamArr[1] = new MfSParam(action, label);
        this.orderResult = new OrderResultUIModel(companion.m12700smithersCeaDx_A(m13989getInstrumentOrderCancelResultTitleJxLJQgU, mfSParamArr), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13987getInstrumentOrderCancelResultRejectedDescriptionJxLJQgU(), new MfSParam[0]), OrderResultStatus.Rejected);
        this.mNavigateLiveData.tryEmit(OrderRoute.OrderCancelResult.INSTANCE);
    }

    public final void updateBottomSheet(BottomSheetEffect state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this._bottomSheetEffect.tryEmit(state);
    }

    public final void navigateToInstrumentDetail() {
        String instrumentId;
        OrderUIModel orderUIModel = this.order;
        if (orderUIModel == null || (instrumentId = orderUIModel.getInstrumentId()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new OrderViewModel$navigateToInstrumentDetail$1$1$1(this, instrumentId, orderUIModel, null), 3, null);
    }

    public final void navigateToInstrumentTrading() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new OrderViewModel$navigateToInstrumentTrading$1(this, null), 3, null);
    }

    /* compiled from: OrderViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OrderDetailState;", "", "Success", "Loading", "Error", "Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OrderDetailState$Error;", "Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OrderDetailState$Loading;", "Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OrderDetailState$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface OrderDetailState {

        /* compiled from: OrderViewModel.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OrderDetailState$Success;", "Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OrderDetailState;", "orderDetail", "", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel;", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "operationButton", "Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OperationUiButton;", "notifications", "Lcom/moneyfarm/ui/models/NotificationUiModel;", "<init>", "(Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OperationUiButton;Lcom/moneyfarm/ui/models/NotificationUiModel;)V", "getOrderDetail", "()Ljava/util/List;", "getAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getOrderType", "()Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "getOperationButton", "()Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OperationUiButton;", "getNotifications", "()Lcom/moneyfarm/ui/models/NotificationUiModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Success implements OrderDetailState {
            public static final int $stable = 8;
            private final AssetTypeEntity assetType;
            private final NotificationUiModel notifications;
            private final OperationUiButton operationButton;
            private final List<OrderItemUIModel> orderDetail;
            private final InstrumentTradingFlowTypeUI orderType;

            /* JADX WARN: Multi-variable type inference failed */
            public Success(List<? extends OrderItemUIModel> orderDetail, AssetTypeEntity assetType, InstrumentTradingFlowTypeUI orderType, OperationUiButton operationUiButton, NotificationUiModel notificationUiModel) {
                Intrinsics.checkNotNullParameter(orderDetail, "orderDetail");
                Intrinsics.checkNotNullParameter(assetType, "assetType");
                Intrinsics.checkNotNullParameter(orderType, "orderType");
                this.orderDetail = orderDetail;
                this.assetType = assetType;
                this.orderType = orderType;
                this.operationButton = operationUiButton;
                this.notifications = notificationUiModel;
            }

            public final List<OrderItemUIModel> getOrderDetail() {
                return this.orderDetail;
            }

            public final AssetTypeEntity getAssetType() {
                return this.assetType;
            }

            public final InstrumentTradingFlowTypeUI getOrderType() {
                return this.orderType;
            }

            public final OperationUiButton getOperationButton() {
                return this.operationButton;
            }

            public final NotificationUiModel getNotifications() {
                return this.notifications;
            }
        }

        /* compiled from: OrderViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OrderDetailState$Loading;", "Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OrderDetailState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Loading implements OrderDetailState {
            public static final int $stable = 0;
            public static final Loading INSTANCE = new Loading();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Loading)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1961630796;
            }

            public String toString() {
                return "Loading";
            }

            private Loading() {
            }
        }

        /* compiled from: OrderViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OrderDetailState$Error;", "Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OrderDetailState;", "error", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;)V", "getError", "()Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Error implements OrderDetailState {
            public static final int $stable = 8;
            private final MfErrorEntity error;

            public static /* synthetic */ Error copy$default(Error error, MfErrorEntity mfErrorEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    mfErrorEntity = error.error;
                }
                return error.copy(mfErrorEntity);
            }

            /* renamed from: component1, reason: from getter */
            public final MfErrorEntity getError() {
                return this.error;
            }

            public final Error copy(MfErrorEntity error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Error(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public String toString() {
                return "Error(error=" + this.error + ")";
            }

            public Error(MfErrorEntity error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            public final MfErrorEntity getError() {
                return this.error;
            }
        }
    }

    /* compiled from: OrderViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OperationUiButton;", "", "CancelButtonUiModel", "PlaceOrderAgain", "Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OperationUiButton$CancelButtonUiModel;", "Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OperationUiButton$PlaceOrderAgain;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface OperationUiButton {

        /* compiled from: OrderViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OperationUiButton$CancelButtonUiModel;", "Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OperationUiButton;", Constants.ENABLE_DISABLE, "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class CancelButtonUiModel implements OperationUiButton {
            public static final int $stable = 0;
            private final boolean isEnabled;

            public static /* synthetic */ CancelButtonUiModel copy$default(CancelButtonUiModel cancelButtonUiModel, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = cancelButtonUiModel.isEnabled;
                }
                return cancelButtonUiModel.copy(z);
            }

            /* renamed from: component1, reason: from getter */
            public final boolean getIsEnabled() {
                return this.isEnabled;
            }

            public final CancelButtonUiModel copy(boolean isEnabled) {
                return new CancelButtonUiModel(isEnabled);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CancelButtonUiModel) && this.isEnabled == ((CancelButtonUiModel) other).isEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isEnabled);
            }

            public String toString() {
                return "CancelButtonUiModel(isEnabled=" + this.isEnabled + ")";
            }

            public CancelButtonUiModel(boolean z) {
                this.isEnabled = z;
            }

            public final boolean isEnabled() {
                return this.isEnabled;
            }
        }

        /* compiled from: OrderViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OperationUiButton$PlaceOrderAgain;", "Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OperationUiButton;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class PlaceOrderAgain implements OperationUiButton {
            public static final int $stable = 0;
            public static final PlaceOrderAgain INSTANCE = new PlaceOrderAgain();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PlaceOrderAgain)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 174758252;
            }

            public String toString() {
                return "PlaceOrderAgain";
            }

            private PlaceOrderAgain() {
            }
        }
    }
}
