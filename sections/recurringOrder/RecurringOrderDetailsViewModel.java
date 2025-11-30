package com.moneyfarm.sections.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import arrow.core.EitherKt;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.interactors.fees.PromoFreeCashbackMapper;
import com.moneyfarm.core.interactors.fees.PromoFreeFeesUseCase;
import com.moneyfarm.core.interactors.trading.TradingInstrumentBaseConfigUseCase;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolioInstrument.TradingFeesEntity;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesEntity;
import com.moneyfarm.domain.entities.trading.MarketFeeEntity;
import com.moneyfarm.domain.entities.trading.MarketFeesEntity;
import com.moneyfarm.domain.entities.trading.NextRecurringPurchaseEstimateEntity;
import com.moneyfarm.domain.entities.trading.RecurringOrderStatusEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.interactor.trading.RecurringOrderNextPurchaseEstimateUseCase;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.ds.composables.models.TradingBreakdownSliceTextStyle;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.trading.InstrumentUtilsKt;
import com.moneyfarm.sections.instrument.trading.common.TradingBreakdownItemUIModel;
import com.moneyfarm.sections.instrument.trading.common.TradingBreakdownItemUIModelCommonMappers;
import com.moneyfarm.sections.instrument.trading.model.TradingInstrumentBaseConfig;
import com.moneyfarm.sections.recurringOrder.RecurringOrderBreakdownItemUIModelCustomAction;
import com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsScreenState;
import com.moneyfarm.utils.MfTimeUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: RecurringOrderDetailsViewModel.kt */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001>B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010(\u001a\u00020)J\u001a\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020+0\u001cH\u0082@¢\u0006\u0002\u0010,J\u001a\u0010-\u001a\u0010\u0012\u0004\u0012\u00020/\u0018\u00010.j\u0004\u0018\u0001`0*\u000201H\u0002Jd\u00102\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020/0.j\u0002`003*\u0002012\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u0002050\u001c2\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u0001070\u001c2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001c2\b\b\u0002\u00109\u001a\u00020:H\u0002J\u0015\u0010;\u001a\u00020)2\u0006\u0010<\u001a\u00020+H\u0000¢\u0006\u0002\b=R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R%\u0010\u001f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001c0 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020%\u0018\u00010$0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020%\u0018\u00010$0 8F¢\u0006\u0006\u001a\u0004\b'\u0010\"¨\u0006?"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "recurringOrderNextPurchaseEstimateUseCase", "Lcom/moneyfarm/domain/interactor/trading/RecurringOrderNextPurchaseEstimateUseCase;", "tradingInstrumentBaseConfigUseCase", "Lcom/moneyfarm/core/interactors/trading/TradingInstrumentBaseConfigUseCase;", "promoFreeFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/PromoFreeFeesUseCase;", "promoFreeCashbackMapper", "Lcom/moneyfarm/core/interactors/fees/PromoFreeCashbackMapper;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/domain/interactor/trading/RecurringOrderNextPurchaseEstimateUseCase;Lcom/moneyfarm/core/interactors/trading/TradingInstrumentBaseConfigUseCase;Lcom/moneyfarm/core/interactors/fees/PromoFreeFeesUseCase;Lcom/moneyfarm/core/interactors/fees/PromoFreeCashbackMapper;)V", "portfolioId", "", "instrumentId", "_sideEffects", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsEffect;", "sideEffects", "Lkotlinx/coroutines/flow/Flow;", "getSideEffects", "()Lkotlinx/coroutines/flow/Flow;", "_nextPurchaseEstimateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity;", "nextPurchaseEstimateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getNextPurchaseEstimateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiStateFlow", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState;", "uiStateFlow", "getUiStateFlow", "loadOrder", "", "loadPortfolio", "Lcom/moneyfarm/sections/instrument/trading/model/TradingInstrumentBaseConfig;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nextExecutionEntry", "Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel;", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderBreakdownItemUIModelCustomAction;", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderBreakdownItemUIModel;", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "buildListEntries", "", "marketFeesResult", "Lcom/moneyfarm/domain/entities/trading/MarketFeesEntity;", "tradingFeesResult", "Lcom/moneyfarm/domain/entities/portfolioInstrument/TradingFeesEntity;", "nextPurchaseEstimateResult", "hasFeePromo", "", "onEditOrder", "tradingInstrumentBaseConfig", "onEditOrder$app_playStoreRelease", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringOrderDetailsViewModel extends ViewModel {
    private final MutableStateFlow<Either<MfErrorEntity, NextRecurringPurchaseEstimateEntity>> _nextPurchaseEstimateFlow;
    private final Channel<RecurringOrderDetailsEffect> _sideEffects;
    private final MutableStateFlow<LiveDataResult<RecurringOrderDetailsScreenState>> _uiStateFlow;
    private final String instrumentId;
    private final String portfolioId;
    private final PromoFreeCashbackMapper promoFreeCashbackMapper;
    private final PromoFreeFeesUseCase promoFreeFeesUseCase;
    private final RecurringOrderNextPurchaseEstimateUseCase recurringOrderNextPurchaseEstimateUseCase;
    private final Flow<RecurringOrderDetailsEffect> sideEffects;
    private final TradingInstrumentBaseConfigUseCase tradingInstrumentBaseConfigUseCase;
    private final TradingRepository tradingRepository;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public RecurringOrderDetailsViewModel(SavedStateHandle savedStateHandle, TradingRepository tradingRepository, RecurringOrderNextPurchaseEstimateUseCase recurringOrderNextPurchaseEstimateUseCase, TradingInstrumentBaseConfigUseCase tradingInstrumentBaseConfigUseCase, PromoFreeFeesUseCase promoFreeFeesUseCase, PromoFreeCashbackMapper promoFreeCashbackMapper) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        Intrinsics.checkNotNullParameter(recurringOrderNextPurchaseEstimateUseCase, "recurringOrderNextPurchaseEstimateUseCase");
        Intrinsics.checkNotNullParameter(tradingInstrumentBaseConfigUseCase, "tradingInstrumentBaseConfigUseCase");
        Intrinsics.checkNotNullParameter(promoFreeFeesUseCase, "promoFreeFeesUseCase");
        Intrinsics.checkNotNullParameter(promoFreeCashbackMapper, "promoFreeCashbackMapper");
        this.tradingRepository = tradingRepository;
        this.recurringOrderNextPurchaseEstimateUseCase = recurringOrderNextPurchaseEstimateUseCase;
        this.tradingInstrumentBaseConfigUseCase = tradingInstrumentBaseConfigUseCase;
        this.promoFreeFeesUseCase = promoFreeFeesUseCase;
        this.promoFreeCashbackMapper = promoFreeCashbackMapper;
        Object obj = savedStateHandle.get("portfolioId");
        if (obj != null) {
            this.portfolioId = (String) obj;
            Object obj2 = savedStateHandle.get("instrumentId");
            if (obj2 != null) {
                this.instrumentId = (String) obj2;
                Channel<RecurringOrderDetailsEffect> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
                this._sideEffects = Channel$default;
                this.sideEffects = FlowKt.receiveAsFlow(Channel$default);
                this._nextPurchaseEstimateFlow = StateFlowKt.MutableStateFlow(null);
                this._uiStateFlow = StateFlowKt.MutableStateFlow(null);
                loadOrder();
                return;
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public final Flow<RecurringOrderDetailsEffect> getSideEffects() {
        return this.sideEffects;
    }

    public final StateFlow<Either<MfErrorEntity, NextRecurringPurchaseEstimateEntity>> getNextPurchaseEstimateFlow() {
        return this._nextPurchaseEstimateFlow;
    }

    public final StateFlow<LiveDataResult<RecurringOrderDetailsScreenState>> getUiStateFlow() {
        return this._uiStateFlow;
    }

    public final void loadOrder() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecurringOrderDetailsViewModel$loadOrder$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadPortfolio(Continuation<? super Either<? extends MfErrorEntity, TradingInstrumentBaseConfig>> continuation) {
        return this.tradingInstrumentBaseConfigUseCase.invoke(this.portfolioId, this.instrumentId, FeatureProviders.INSTANCE.isEnabled(new Feature.RecurringPlan()), continuation);
    }

    private final TradingBreakdownItemUIModel<RecurringOrderBreakdownItemUIModelCustomAction> nextExecutionEntry(TradingRecurringOrderEntity tradingRecurringOrderEntity) {
        String formatDateMedium = MfStringUtils.INSTANCE.formatDateMedium(tradingRecurringOrderEntity.getNextExecutionDate());
        if (formatDateMedium != null) {
            return new TradingBreakdownItemUIModel<>(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14041getInstrumentOrderRecurringOrderNextPurchaseDateJxLJQgU(), new MfSParam[0]), formatDateMedium, null, false, null, null, false, 124, null);
        }
        return null;
    }

    static /* synthetic */ List buildListEntries$default(RecurringOrderDetailsViewModel recurringOrderDetailsViewModel, TradingRecurringOrderEntity tradingRecurringOrderEntity, Either either, Either either2, Either either3, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return recurringOrderDetailsViewModel.buildListEntries(tradingRecurringOrderEntity, either, either2, either3, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<TradingBreakdownItemUIModel<RecurringOrderBreakdownItemUIModelCustomAction>> buildListEntries(TradingRecurringOrderEntity tradingRecurringOrderEntity, Either<? extends MfErrorEntity, MarketFeesEntity> either, Either<? extends MfErrorEntity, TradingFeesEntity> either2, Either<? extends MfErrorEntity, NextRecurringPurchaseEstimateEntity> either3, boolean z) {
        List createListBuilder = CollectionsKt.createListBuilder();
        Companion companion = INSTANCE;
        createListBuilder.add(companion.toListEntry(tradingRecurringOrderEntity.getStatus()));
        createListBuilder.add(companion.getOrderTypeEntry());
        createListBuilder.add(companion.getOrderFrequencyEntry());
        TradingBreakdownItemUIModel<RecurringOrderBreakdownItemUIModelCustomAction> nextExecutionEntry = nextExecutionEntry(tradingRecurringOrderEntity);
        if (nextExecutionEntry != null) {
            createListBuilder.add(nextExecutionEntry);
        }
        createListBuilder.add(companion.toListEntry(tradingRecurringOrderEntity.getAmount()));
        MarketFeesEntity orNull = either.getOrNull();
        double d = 0.0d;
        if (orNull != null) {
            createListBuilder.addAll(TradingBreakdownItemUIModelCommonMappers.INSTANCE.mapFromMarketFees(orNull));
            Iterator<T> it = orNull.getItems().iterator();
            double d2 = 0.0d;
            while (it.hasNext()) {
                d2 += ((MarketFeeEntity) it.next()).getAmount();
            }
            d = 0.0d + d2;
        }
        TradingFeesEntity orNull2 = either2.getOrNull();
        if (orNull2 != null) {
            createListBuilder.add(TradingBreakdownItemUIModelCommonMappers.INSTANCE.mapFromTradingFees(orNull2, z));
            d += orNull2.getAmount().doubleValue();
        }
        createListBuilder.add(new TradingBreakdownItemUIModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14043getInstrumentOrderRecurringOrderTotalJxLJQgU(), new MfSParam[0]), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, tradingRecurringOrderEntity.getAmount().getValue() + d, false, false, (String) null, false, 30, (Object) null), null, true, new TradingBreakdownSliceTextStyle(true, null, 2, null), null, false, 100, null));
        NextRecurringPurchaseEstimateEntity orNull3 = either3.getOrNull();
        if (orNull3 != null) {
            createListBuilder.add(INSTANCE.toListEntry(orNull3));
        }
        return CollectionsKt.build(createListBuilder);
    }

    public final void onEditOrder$app_playStoreRelease(TradingInstrumentBaseConfig tradingInstrumentBaseConfig) {
        Intrinsics.checkNotNullParameter(tradingInstrumentBaseConfig, "tradingInstrumentBaseConfig");
        PortfolioDefinition portfolioDefinition = tradingInstrumentBaseConfig.getPortfolioDefinition();
        if (portfolioDefinition == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecurringOrderDetailsViewModel$onEditOrder$1(this, portfolioDefinition, tradingInstrumentBaseConfig, null), 3, null);
    }

    /* compiled from: RecurringOrderDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JR\u0010\u0004\u001a:\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\u00060\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ.\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u0006*\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0013J\n\u0010\u001c\u001a\u00020\u001d*\u00020\rJ\u0014\u0010\u001e\u001a\f\u0012\u0004\u0012\u00020\u00160\u0015j\u0002`\u0017*\u00020\u001fJ\u0014\u0010\u001e\u001a\f\u0012\u0004\u0012\u00020\u00160\u0015j\u0002`\u0017*\u00020 J\u0014\u0010\u001e\u001a\f\u0012\u0004\u0012\u00020\u00160\u0015j\u0002`\u0017*\u00020!J\n\u0010\"\u001a\u00020#*\u00020$R\u001b\u0010\u0014\u001a\f\u0012\u0004\u0012\u00020\u00160\u0015j\u0002`\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001a\u001a\f\u0012\u0004\u0012\u00020\u00160\u0015j\u0002`\u00178F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsViewModel$Companion;", "", "<init>", "()V", "getFeesAndTradingRules", "Lkotlin/Triple;", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/trading/MarketFeesEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/TradingFeesEntity;", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity;", "Lcom/moneyfarm/domain/repository/TradingRepository;", "recurringOrder", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "(Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecurringTradingOrder", "portfolioId", "", "instrumentId", "(Lcom/moneyfarm/domain/repository/TradingRepository;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "OrderTypeEntry", "Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel;", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderBreakdownItemUIModelCustomAction;", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderBreakdownItemUIModel;", "getOrderTypeEntry", "()Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel;", "OrderFrequencyEntry", "getOrderFrequencyEntry", "mapToHeader", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState$Header;", "toListEntry", "Lcom/moneyfarm/domain/entities/trading/RecurringOrderStatusEntity;", "Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity;", "mapToAlert", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState$ProblemAlert;", "Lcom/moneyfarm/domain/entities/trading/NextRecurringPurchaseEstimateEntity$Problem;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {

        /* compiled from: RecurringOrderDetailsViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[RecurringOrderStatusEntity.values().length];
                try {
                    iArr[RecurringOrderStatusEntity.Active.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RecurringOrderStatusEntity.Cancelled.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[NextRecurringPurchaseEstimateEntity.Problem.values().length];
                try {
                    iArr2[NextRecurringPurchaseEstimateEntity.Problem.InsufficientAmount.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Object getFeesAndTradingRules(TradingRepository tradingRepository, TradingRecurringOrderEntity tradingRecurringOrderEntity, Continuation<? super Triple<? extends Either<? extends MfErrorEntity, MarketFeesEntity>, ? extends Either<? extends MfErrorEntity, TradingFeesEntity>, ? extends Either<? extends MfErrorEntity, InstrumentTradingRulesEntity>>> continuation) {
            return CoroutineScopeKt.coroutineScope(new RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2(tradingRepository, tradingRecurringOrderEntity, null), continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x003f  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object getRecurringTradingOrder(TradingRepository tradingRepository, String str, String str2, Continuation<? super Either<? extends MfErrorEntity, TradingRecurringOrderEntity>> continuation) {
            RecurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$1 recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$1;
            int i;
            Either either;
            Either right;
            if (continuation instanceof RecurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$1) {
                recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$1 = (RecurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$1) continuation;
                if ((recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$1.label & Integer.MIN_VALUE) != 0) {
                    recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$1.label -= Integer.MIN_VALUE;
                    RecurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$1 recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$12 = recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$1;
                    Object obj = recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$12.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$12.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        RecurringOrderStatusEntity recurringOrderStatusEntity = RecurringOrderStatusEntity.Active;
                        Integer boxInt = Boxing.boxInt(0);
                        Integer boxInt2 = Boxing.boxInt(1);
                        recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$12.L$0 = SpillingKt.nullOutSpilledVariable(tradingRepository);
                        recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$12.L$1 = SpillingKt.nullOutSpilledVariable(str);
                        recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$12.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                        recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$12.label = 1;
                        obj = tradingRepository.getRecurringTradingOrders(str, recurringOrderStatusEntity, str2, boxInt, boxInt2, recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$12);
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
                        TradingRecurringOrderEntity tradingRecurringOrderEntity = (TradingRecurringOrderEntity) CollectionsKt.firstOrNull(((PaginateEntity) ((Either.Right) either).getValue()).getItems());
                        return (tradingRecurringOrderEntity == null || (right = EitherKt.right(tradingRecurringOrderEntity)) == null) ? new Either.Left(MfErrorEntity.EmptyError.INSTANCE) : right;
                    }
                    if (either instanceof Either.Left) {
                        return either;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
            recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$1 = new RecurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$1(this, continuation);
            RecurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$1 recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$122 = recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$1;
            Object obj2 = recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$122.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = recurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$122.label;
            if (i != 0) {
            }
            either = (Either) obj2;
            if (!(either instanceof Either.Right)) {
            }
        }

        public final TradingBreakdownItemUIModel<RecurringOrderBreakdownItemUIModelCustomAction> getOrderTypeEntry() {
            return new TradingBreakdownItemUIModel<>(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15376getPortfolioAssetsInstrumentTradingOrderTypeJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15470xb303d8d8(), new MfSParam[0]), null, false, null, null, false, 124, null);
        }

        public final TradingBreakdownItemUIModel<RecurringOrderBreakdownItemUIModelCustomAction> getOrderFrequencyEntry() {
            return new TradingBreakdownItemUIModel<>(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15475x25f13594(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15476x6c574fe5(), new MfSParam[0]), null, false, null, null, false, 124, null);
        }

        public final RecurringOrderDetailsScreenState.Header mapToHeader(TradingRecurringOrderEntity tradingRecurringOrderEntity) {
            Intrinsics.checkNotNullParameter(tradingRecurringOrderEntity, "<this>");
            return new RecurringOrderDetailsScreenState.Header(tradingRecurringOrderEntity.getInstrument().getLogo(), InstrumentUtilsKt.getInstrumentLogoPlaceholderRes(tradingRecurringOrderEntity.getInstrument().getAssetType()), tradingRecurringOrderEntity.getInstrument().getName(), MfTimeUtil.INSTANCE.parseISOInstant(tradingRecurringOrderEntity.getCreatedAt()));
        }

        public final TradingBreakdownItemUIModel<RecurringOrderBreakdownItemUIModelCustomAction> toListEntry(RecurringOrderStatusEntity recurringOrderStatusEntity) {
            Intrinsics.checkNotNullParameter(recurringOrderStatusEntity, "<this>");
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14052getInstrumentOrderStatusJxLJQgU(), new MfSParam[0]);
            int i = WhenMappings.$EnumSwitchMapping$0[recurringOrderStatusEntity.ordinal()];
            if (i == 1) {
                return new TradingBreakdownItemUIModel<>(m12700smithersCeaDx_A, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14056getInstrumentOrderStatusActiveJxLJQgU(), new MfSParam[0]), null, false, null, new TradingBreakdownSliceTextStyle(false, TradingBreakdownSliceTextStyle.Color.Positive, 1, null), false, 92, null);
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return new TradingBreakdownItemUIModel<>(m12700smithersCeaDx_A, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14057getInstrumentOrderStatusCancelledJxLJQgU(), new MfSParam[0]), null, false, null, null, false, 124, null);
        }

        public final TradingBreakdownItemUIModel<RecurringOrderBreakdownItemUIModelCustomAction> toListEntry(TradingAmountEntity tradingAmountEntity) {
            Intrinsics.checkNotNullParameter(tradingAmountEntity, "<this>");
            return new TradingBreakdownItemUIModel<>(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15472getPortfolioAssetsInstrumentTradingReviewRecurringAmountJxLJQgU(), new MfSParam[0]), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, tradingAmountEntity.getValue(), false, false, (String) null, false, 30, (Object) null), null, false, null, null, false, 124, null);
        }

        public final TradingBreakdownItemUIModel<RecurringOrderBreakdownItemUIModelCustomAction> toListEntry(NextRecurringPurchaseEstimateEntity nextRecurringPurchaseEstimateEntity) {
            TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle;
            Intrinsics.checkNotNullParameter(nextRecurringPurchaseEstimateEntity, "<this>");
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14032getInstrumentOrderRecurringOrderNextEstimationJxLJQgU(), new MfSParam[0]);
            String formatAmount$default = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, nextRecurringPurchaseEstimateEntity.getEstimatedTotal(), false, null, 6, null);
            TradingBreakdownItemUIModel.InfoAction.Custom m19516boximpl = TradingBreakdownItemUIModel.InfoAction.Custom.m19516boximpl(TradingBreakdownItemUIModel.InfoAction.Custom.m19517constructorimpl(RecurringOrderBreakdownItemUIModelCustomAction.ShowNextPurchaseEstimate.INSTANCE));
            if (nextRecurringPurchaseEstimateEntity.getProblem() != null) {
                tradingBreakdownSliceTextStyle = new TradingBreakdownSliceTextStyle(true, TradingBreakdownSliceTextStyle.Color.Negative);
            } else {
                tradingBreakdownSliceTextStyle = new TradingBreakdownSliceTextStyle(false, null, 3, null);
            }
            return new TradingBreakdownItemUIModel<>(m12700smithersCeaDx_A, formatAmount$default, m19516boximpl, true, null, tradingBreakdownSliceTextStyle, false, 80, null);
        }

        public final RecurringOrderDetailsScreenState.ProblemAlert mapToAlert(NextRecurringPurchaseEstimateEntity.Problem problem) {
            Intrinsics.checkNotNullParameter(problem, "<this>");
            if (WhenMappings.$EnumSwitchMapping$1[problem.ordinal()] != 1) {
                throw new NoWhenBranchMatchedException();
            }
            return new RecurringOrderDetailsScreenState.ProblemAlert(MfSSmithersKey.INSTANCE.m14045x84a406a9(), MfSSmithersKey.INSTANCE.m14044xcfdfc3d(), null);
        }
    }
}
