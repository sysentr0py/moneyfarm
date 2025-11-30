package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import arrow.core.EitherKt;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.interactor.trading.RecurringOrderFirstExecutionDateUseCase;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringRoutes;
import com.moneyfarm.utils.InstantExtKt;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: RecurringPlanUpdatePeriodViewmodel.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001:\u000212B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ+\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0002\b%J\r\u0010&\u001a\u00020\u0017H\u0000¢\u0006\u0002\b'J\u001d\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b*J\u0015\u0010+\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u000bH\u0000¢\u0006\u0002\b,J\u0015\u0010-\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u000bH\u0000¢\u0006\u0002\b.J\u0015\u0010/\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u000bH\u0000¢\u0006\u0002\b0R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR#\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e0\u001d¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00063"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel;", "Landroidx/lifecycle/ViewModel;", "route", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringRoutes$UpdatePeriod;", "recurringOrderFirstExecutionDateUseCase", "Lcom/moneyfarm/domain/interactor/trading/RecurringOrderFirstExecutionDateUseCase;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "<init>", "(Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringRoutes$UpdatePeriod;Lcom/moneyfarm/domain/interactor/trading/RecurringOrderFirstExecutionDateUseCase;Lcom/moneyfarm/domain/repository/TradingRepository;)V", "currentPeriod", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$UiState$Period;", "portfolioId", "", "userSelectedPeriod", "Lkotlinx/coroutines/flow/MutableStateFlow;", "getUserSelectedPeriod$app_playStoreRelease", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "errorState", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "getErrorState$app_playStoreRelease", "navigateBack", "Lkotlinx/coroutines/channels/Channel;", "", "navigateBackFlow", "Lkotlinx/coroutines/flow/Flow;", "getNavigateBackFlow", "()Lkotlinx/coroutines/flow/Flow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "Larrow/core/Either;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$ErrorState;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$UiState;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "mapUiState", "error", "mapUiState$app_playStoreRelease", "dismissError", "dismissError$app_playStoreRelease", "onConfirm", TypedValues.CycleType.S_WAVE_PERIOD, "onConfirm$app_playStoreRelease", "updateSelectedPeriod", "updateSelectedPeriod$app_playStoreRelease", "periodTitle", "periodTitle$app_playStoreRelease", "periodSubtitle", "periodSubtitle$app_playStoreRelease", "ErrorState", "UiState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringPlanUpdatePeriodViewmodel extends ViewModel {
    public static final int $stable = 8;
    private final UiState.Period currentPeriod;
    private final MutableStateFlow<MfErrorEntity> errorState;
    private final Channel<Unit> navigateBack;
    private final Flow<Unit> navigateBackFlow;
    private final String portfolioId;
    private final RecurringOrderFirstExecutionDateUseCase recurringOrderFirstExecutionDateUseCase;
    private final TradingRepository tradingRepository;
    private final StateFlow<Either<ErrorState, UiState>> uiState;
    private final MutableStateFlow<UiState.Period> userSelectedPeriod;

    /* compiled from: RecurringPlanUpdatePeriodViewmodel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UiState.Period.values().length];
            try {
                iArr[UiState.Period.BEGINNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UiState.Period.MIDDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RecurringPlanUpdatePeriodViewmodel(RecurringRoutes.UpdatePeriod route, RecurringOrderFirstExecutionDateUseCase recurringOrderFirstExecutionDateUseCase, TradingRepository tradingRepository) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(recurringOrderFirstExecutionDateUseCase, "recurringOrderFirstExecutionDateUseCase");
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        this.recurringOrderFirstExecutionDateUseCase = recurringOrderFirstExecutionDateUseCase;
        this.tradingRepository = tradingRepository;
        UiState.Period fromDay = UiState.Period.INSTANCE.fromDay(route.getDayOfMonth());
        fromDay = fromDay == null ? UiState.Period.BEGINNING : fromDay;
        this.currentPeriod = fromDay;
        this.portfolioId = route.getPortfolioId();
        MutableStateFlow<UiState.Period> MutableStateFlow = StateFlowKt.MutableStateFlow(fromDay);
        this.userSelectedPeriod = MutableStateFlow;
        MutableStateFlow<MfErrorEntity> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.errorState = MutableStateFlow2;
        Channel<Unit> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this.navigateBack = Channel$default;
        this.navigateBackFlow = FlowKt.receiveAsFlow(Channel$default);
        this.uiState = FlowKt.stateIn(FlowKt.combine(MutableStateFlow, MutableStateFlow2, new RecurringPlanUpdatePeriodViewmodel$uiState$1(this, null)), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 5000L, 0L, 2, null), EitherKt.right(new UiState(null, null, null, false, null, 31, null)));
    }

    public final MutableStateFlow<UiState.Period> getUserSelectedPeriod$app_playStoreRelease() {
        return this.userSelectedPeriod;
    }

    public final MutableStateFlow<MfErrorEntity> getErrorState$app_playStoreRelease() {
        return this.errorState;
    }

    public final Flow<Unit> getNavigateBackFlow() {
        return this.navigateBackFlow;
    }

    public final StateFlow<Either<ErrorState, UiState>> getUiState() {
        return this.uiState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapUiState$lambda$4$lambda$2$lambda$1(RecurringPlanUpdatePeriodViewmodel recurringPlanUpdatePeriodViewmodel, UiState.Period period) {
        recurringPlanUpdatePeriodViewmodel.updateSelectedPeriod$app_playStoreRelease(period);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapUiState$lambda$4$lambda$3(RecurringPlanUpdatePeriodViewmodel recurringPlanUpdatePeriodViewmodel, UiState.Period period) {
        recurringPlanUpdatePeriodViewmodel.onConfirm$app_playStoreRelease(period, recurringPlanUpdatePeriodViewmodel.portfolioId);
        return Unit.INSTANCE;
    }

    public final void dismissError$app_playStoreRelease() {
        MutableStateFlow<MfErrorEntity> mutableStateFlow = this.errorState;
        do {
        } while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), null));
    }

    public final void onConfirm$app_playStoreRelease(UiState.Period period, String portfolioId) {
        Intrinsics.checkNotNullParameter(period, "period");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RecurringPlanUpdatePeriodViewmodel$onConfirm$1(this, portfolioId, period, null), 3, null);
    }

    public final void updateSelectedPeriod$app_playStoreRelease(UiState.Period period) {
        Intrinsics.checkNotNullParameter(period, "period");
        this.userSelectedPeriod.setValue(period);
    }

    public final String periodTitle$app_playStoreRelease(UiState.Period period) {
        Intrinsics.checkNotNullParameter(period, "period");
        int i = WhenMappings.$EnumSwitchMapping$0[period.ordinal()];
        if (i == 1) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16859getRecurringPlanEditSchedulePeriodBeginMonthTitleJxLJQgU(), new MfSParam[0]);
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16860getRecurringPlanEditSchedulePeriodMiddleMonthTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String periodSubtitle$app_playStoreRelease(UiState.Period period) {
        Intrinsics.checkNotNullParameter(period, "period");
        String formatDateLong = MfStringUtils.INSTANCE.formatDateLong(InstantExtKt.toDateWithDefaultTimeZone(this.recurringOrderFirstExecutionDateUseCase.invoke(period.getDayOfMonth())));
        if (formatDateLong == null) {
            formatDateLong = "";
        }
        int i = WhenMappings.$EnumSwitchMapping$0[period.ordinal()];
        if (i == 1) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16861getRecurringPlanEditSchedulePeriodSubtitleJxLJQgU(), new MfSParam(MfSParam.Key.Date.INSTANCE, formatDateLong));
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16861getRecurringPlanEditSchedulePeriodSubtitleJxLJQgU(), new MfSParam(MfSParam.Key.Date.INSTANCE, formatDateLong));
    }

    /* compiled from: RecurringPlanUpdatePeriodViewmodel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$ErrorState;", "", "error", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "dismissError", "Lkotlin/Function0;", "", "<init>", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;Lkotlin/jvm/functions/Function0;)V", "getError", "()Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "getDismissError", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ErrorState {
        public static final int $stable = 8;
        private final Function0<Unit> dismissError;
        private final MfErrorEntity error;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ErrorState copy$default(ErrorState errorState, MfErrorEntity mfErrorEntity, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                mfErrorEntity = errorState.error;
            }
            if ((i & 2) != 0) {
                function0 = errorState.dismissError;
            }
            return errorState.copy(mfErrorEntity, function0);
        }

        /* renamed from: component1, reason: from getter */
        public final MfErrorEntity getError() {
            return this.error;
        }

        public final Function0<Unit> component2() {
            return this.dismissError;
        }

        public final ErrorState copy(MfErrorEntity error, Function0<Unit> dismissError) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(dismissError, "dismissError");
            return new ErrorState(error, dismissError);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorState)) {
                return false;
            }
            ErrorState errorState = (ErrorState) other;
            return Intrinsics.areEqual(this.error, errorState.error) && Intrinsics.areEqual(this.dismissError, errorState.dismissError);
        }

        public int hashCode() {
            return (this.error.hashCode() * 31) + this.dismissError.hashCode();
        }

        public String toString() {
            return "ErrorState(error=" + this.error + ", dismissError=" + this.dismissError + ")";
        }

        public ErrorState(MfErrorEntity error, Function0<Unit> dismissError) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(dismissError, "dismissError");
            this.error = error;
            this.dismissError = dismissError;
        }

        public final Function0<Unit> getDismissError() {
            return this.dismissError;
        }

        public final MfErrorEntity getError() {
            return this.error;
        }
    }

    /* compiled from: RecurringPlanUpdatePeriodViewmodel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002#$BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JG\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$UiState;", "", "frequencyLabel", "", "dateLabel", "availablePeriods", "", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$UiState$PeriodEntry;", "confirmEnabled", "", "onConfirm", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLkotlin/jvm/functions/Function0;)V", "getFrequencyLabel", "()Ljava/lang/String;", "getDateLabel", "getAvailablePeriods", "()Ljava/util/List;", "getConfirmEnabled", "()Z", "getOnConfirm", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "PeriodEntry", "Period", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class UiState {
        public static final int $stable = 8;
        private final List<PeriodEntry> availablePeriods;
        private final boolean confirmEnabled;
        private final String dateLabel;
        private final String frequencyLabel;
        private final Function0<Unit> onConfirm;

        public UiState() {
            this(null, null, null, false, null, 31, null);
        }

        public static /* synthetic */ UiState copy$default(UiState uiState, String str, String str2, List list, boolean z, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = uiState.frequencyLabel;
            }
            if ((i & 2) != 0) {
                str2 = uiState.dateLabel;
            }
            if ((i & 4) != 0) {
                list = uiState.availablePeriods;
            }
            if ((i & 8) != 0) {
                z = uiState.confirmEnabled;
            }
            if ((i & 16) != 0) {
                function0 = uiState.onConfirm;
            }
            Function0 function02 = function0;
            List list2 = list;
            return uiState.copy(str, str2, list2, z, function02);
        }

        /* renamed from: component1, reason: from getter */
        public final String getFrequencyLabel() {
            return this.frequencyLabel;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDateLabel() {
            return this.dateLabel;
        }

        public final List<PeriodEntry> component3() {
            return this.availablePeriods;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getConfirmEnabled() {
            return this.confirmEnabled;
        }

        public final Function0<Unit> component5() {
            return this.onConfirm;
        }

        public final UiState copy(String frequencyLabel, String dateLabel, List<PeriodEntry> availablePeriods, boolean confirmEnabled, Function0<Unit> onConfirm) {
            Intrinsics.checkNotNullParameter(frequencyLabel, "frequencyLabel");
            Intrinsics.checkNotNullParameter(dateLabel, "dateLabel");
            Intrinsics.checkNotNullParameter(availablePeriods, "availablePeriods");
            Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
            return new UiState(frequencyLabel, dateLabel, availablePeriods, confirmEnabled, onConfirm);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiState)) {
                return false;
            }
            UiState uiState = (UiState) other;
            return Intrinsics.areEqual(this.frequencyLabel, uiState.frequencyLabel) && Intrinsics.areEqual(this.dateLabel, uiState.dateLabel) && Intrinsics.areEqual(this.availablePeriods, uiState.availablePeriods) && this.confirmEnabled == uiState.confirmEnabled && Intrinsics.areEqual(this.onConfirm, uiState.onConfirm);
        }

        public int hashCode() {
            return (((((((this.frequencyLabel.hashCode() * 31) + this.dateLabel.hashCode()) * 31) + this.availablePeriods.hashCode()) * 31) + Boolean.hashCode(this.confirmEnabled)) * 31) + this.onConfirm.hashCode();
        }

        public String toString() {
            return "UiState(frequencyLabel=" + this.frequencyLabel + ", dateLabel=" + this.dateLabel + ", availablePeriods=" + this.availablePeriods + ", confirmEnabled=" + this.confirmEnabled + ", onConfirm=" + this.onConfirm + ")";
        }

        public UiState(String frequencyLabel, String dateLabel, List<PeriodEntry> availablePeriods, boolean z, Function0<Unit> onConfirm) {
            Intrinsics.checkNotNullParameter(frequencyLabel, "frequencyLabel");
            Intrinsics.checkNotNullParameter(dateLabel, "dateLabel");
            Intrinsics.checkNotNullParameter(availablePeriods, "availablePeriods");
            Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
            this.frequencyLabel = frequencyLabel;
            this.dateLabel = dateLabel;
            this.availablePeriods = availablePeriods;
            this.confirmEnabled = z;
            this.onConfirm = onConfirm;
        }

        public /* synthetic */ UiState(String str, String str2, List list, boolean z, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? false : z, (i & 16) != 0 ? new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodViewmodel$UiState$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            } : function0);
        }

        public final String getFrequencyLabel() {
            return this.frequencyLabel;
        }

        public final String getDateLabel() {
            return this.dateLabel;
        }

        public final List<PeriodEntry> getAvailablePeriods() {
            return this.availablePeriods;
        }

        public final boolean getConfirmEnabled() {
            return this.confirmEnabled;
        }

        public final Function0<Unit> getOnConfirm() {
            return this.onConfirm;
        }

        /* compiled from: RecurringPlanUpdatePeriodViewmodel.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$UiState$PeriodEntry;", "", "title", "", "subtitle", "selected", "", "onClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getSelected", "()Z", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class PeriodEntry {
            public static final int $stable = 0;
            private final Function0<Unit> onClick;
            private final boolean selected;
            private final String subtitle;
            private final String title;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PeriodEntry copy$default(PeriodEntry periodEntry, String str, String str2, boolean z, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = periodEntry.title;
                }
                if ((i & 2) != 0) {
                    str2 = periodEntry.subtitle;
                }
                if ((i & 4) != 0) {
                    z = periodEntry.selected;
                }
                if ((i & 8) != 0) {
                    function0 = periodEntry.onClick;
                }
                return periodEntry.copy(str, str2, z, function0);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component2, reason: from getter */
            public final String getSubtitle() {
                return this.subtitle;
            }

            /* renamed from: component3, reason: from getter */
            public final boolean getSelected() {
                return this.selected;
            }

            public final Function0<Unit> component4() {
                return this.onClick;
            }

            public final PeriodEntry copy(String title, String subtitle, boolean selected, Function0<Unit> onClick) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                return new PeriodEntry(title, subtitle, selected, onClick);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PeriodEntry)) {
                    return false;
                }
                PeriodEntry periodEntry = (PeriodEntry) other;
                return Intrinsics.areEqual(this.title, periodEntry.title) && Intrinsics.areEqual(this.subtitle, periodEntry.subtitle) && this.selected == periodEntry.selected && Intrinsics.areEqual(this.onClick, periodEntry.onClick);
            }

            public int hashCode() {
                return (((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + Boolean.hashCode(this.selected)) * 31) + this.onClick.hashCode();
            }

            public String toString() {
                return "PeriodEntry(title=" + this.title + ", subtitle=" + this.subtitle + ", selected=" + this.selected + ", onClick=" + this.onClick + ")";
            }

            public PeriodEntry(String title, String subtitle, boolean z, Function0<Unit> onClick) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                this.title = title;
                this.subtitle = subtitle;
                this.selected = z;
                this.onClick = onClick;
            }

            public final Function0<Unit> getOnClick() {
                return this.onClick;
            }

            public final boolean getSelected() {
                return this.selected;
            }

            public final String getSubtitle() {
                return this.subtitle;
            }

            public final String getTitle() {
                return this.title;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: RecurringPlanUpdatePeriodViewmodel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$UiState$Period;", "", "dayOfMonth", "", "<init>", "(Ljava/lang/String;II)V", "getDayOfMonth", "()I", "BEGINNING", "MIDDLE", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Period {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Period[] $VALUES;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE;
            private final int dayOfMonth;
            public static final Period BEGINNING = new Period("BEGINNING", 0, 1);
            public static final Period MIDDLE = new Period("MIDDLE", 1, 16);

            private static final /* synthetic */ Period[] $values() {
                return new Period[]{BEGINNING, MIDDLE};
            }

            public static EnumEntries<Period> getEntries() {
                return $ENTRIES;
            }

            public static Period valueOf(String str) {
                return (Period) Enum.valueOf(Period.class, str);
            }

            public static Period[] values() {
                return (Period[]) $VALUES.clone();
            }

            private Period(String str, int i, int i2) {
                this.dayOfMonth = i2;
            }

            public final int getDayOfMonth() {
                return this.dayOfMonth;
            }

            static {
                Period[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
                INSTANCE = new Companion(null);
            }

            /* compiled from: RecurringPlanUpdatePeriodViewmodel.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$UiState$Period$Companion;", "", "<init>", "()V", "fromDay", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$UiState$Period;", "dayOfMonth", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                public final Period fromDay(int dayOfMonth) {
                    Object obj;
                    Iterator<E> it = Period.getEntries().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (((Period) obj).getDayOfMonth() == dayOfMonth) {
                            break;
                        }
                    }
                    return (Period) obj;
                }
            }
        }
    }

    public final Either<ErrorState, UiState> mapUiState$app_playStoreRelease(final UiState.Period userSelectedPeriod, MfErrorEntity error) {
        Intrinsics.checkNotNullParameter(userSelectedPeriod, "userSelectedPeriod");
        DefaultRaise defaultRaise = new DefaultRaise(false);
        try {
            DefaultRaise defaultRaise2 = defaultRaise;
            if (error != null) {
                defaultRaise2.raise(new ErrorState(error, new RecurringPlanUpdatePeriodViewmodel$mapUiState$1$1$1(this)));
                throw new KotlinNothingValueException();
            }
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16857getRecurringPlanEditScheduleMonthlyJxLJQgU(), new MfSParam[0]);
            String periodTitle$app_playStoreRelease = periodTitle$app_playStoreRelease(userSelectedPeriod);
            EnumEntries<UiState.Period> entries = UiState.Period.getEntries();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            Iterator<E> it = entries.iterator();
            while (true) {
                boolean z = true;
                if (!it.hasNext()) {
                    break;
                }
                final UiState.Period period = (UiState.Period) it.next();
                String periodTitle$app_playStoreRelease2 = periodTitle$app_playStoreRelease(period);
                String periodSubtitle$app_playStoreRelease = periodSubtitle$app_playStoreRelease(period);
                if (period != userSelectedPeriod) {
                    z = false;
                }
                arrayList.add(new UiState.PeriodEntry(periodTitle$app_playStoreRelease2, periodSubtitle$app_playStoreRelease, z, new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodViewmodel$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit mapUiState$lambda$4$lambda$2$lambda$1;
                        mapUiState$lambda$4$lambda$2$lambda$1 = RecurringPlanUpdatePeriodViewmodel.mapUiState$lambda$4$lambda$2$lambda$1(RecurringPlanUpdatePeriodViewmodel.this, period);
                        return mapUiState$lambda$4$lambda$2$lambda$1;
                    }
                }));
            }
            UiState uiState = new UiState(m12700smithersCeaDx_A, periodTitle$app_playStoreRelease, arrayList, userSelectedPeriod != this.currentPeriod, new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodViewmodel$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit mapUiState$lambda$4$lambda$3;
                    mapUiState$lambda$4$lambda$3 = RecurringPlanUpdatePeriodViewmodel.mapUiState$lambda$4$lambda$3(RecurringPlanUpdatePeriodViewmodel.this, userSelectedPeriod);
                    return mapUiState$lambda$4$lambda$3;
                }
            });
            defaultRaise.complete();
            return new Either.Right(uiState);
        } catch (RaiseCancellationException e) {
            defaultRaise.complete();
            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
        } catch (Throwable th) {
            defaultRaise.complete();
            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
        }
    }
}
