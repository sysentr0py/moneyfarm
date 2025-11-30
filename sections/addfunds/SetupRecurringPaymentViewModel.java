package com.moneyfarm.sections.addfunds;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.BankAccountEntity;
import com.moneyfarm.domain.entities.payment.BankEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.addfunds.SetupRecurringPaymentScreenState;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: SetupRecurringPaymentViewModel.kt */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJM\u0010(\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00172 \u0010)\u001a\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0018\u0018\u00010\u00172\b\u0010*\u001a\u0004\u0018\u00010\u001d2\b\u0010+\u001a\u0004\u0018\u00010!H\u0000¢\u0006\u0004\b,\u0010-J\u001d\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u001dH\u0000¢\u0006\u0002\b1J)\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u001d2\b\b\u0002\u00105\u001a\u00020\u001dH\u0000¢\u0006\u0002\b6J\u0006\u00107\u001a\u000208J\u000e\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020;J\u000e\u0010<\u001a\u0002082\u0006\u0010=\u001a\u00020\u001dJ\u0016\u0010>\u001a\u0002082\u0006\u0010?\u001a\u00020!2\u0006\u00104\u001a\u00020\u001dJ,\u0010@\u001a \u0012\u0004\u0012\u00020B\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00180AH\u0082@¢\u0006\u0002\u0010CJ)\u0010D\u001a\b\u0012\u0004\u0012\u00020;0\u001a2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010F\u001a\u00020GH\u0000¢\u0006\u0002\bHR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R.\u0010\u0015\u001a\"\u0012\u001e\u0012\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0018\u0018\u00010\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0016X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u0016X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u001f\u0010#\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00170$¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006I"}, d2 = {"Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentViewModel;", "Landroidx/lifecycle/ViewModel;", "arguments", "Landroid/os/Bundle;", "paymentRepository", "Lcom/moneyfarm/domain/repository/PaymentRepository;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/domain/repository/PaymentRepository;Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "route", "Lcom/moneyfarm/router/AppRoute$RouteToSetupRecurringPayment;", "getRoute", "()Lcom/moneyfarm/router/AppRoute$RouteToSetupRecurringPayment;", "_navigationChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/router/AppRoute;", "navigationChannel", "Lkotlinx/coroutines/flow/Flow;", "getNavigationChannel", "()Lkotlinx/coroutines/flow/Flow;", "userAndBankAccountsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lkotlin/Pair;", "Lcom/moneyfarm/domain/entities/user/UserEntity;", "", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "selectedDayOverrideFlow", "", "getSelectedDayOverrideFlow$app_playStoreRelease", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "selectedSourceIdOverrideFlow", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;", "getSelectedSourceIdOverrideFlow$app_playStoreRelease", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "mapUiState", "userAndBankAccountsResult", "selectedDayOverride", "selected", "mapUiState$app_playStoreRelease", "(Lcom/moneyfarm/domain/entities/LiveDataResult;Ljava/lang/Integer;Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;)Lcom/moneyfarm/domain/entities/LiveDataResult;", "calculateDefaultPaymentDay", "recurringPlanDay", "processingTimeInDays", "calculateDefaultPaymentDay$app_playStoreRelease", "handleAlert", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Alert;", "selectedPaymentDay", "today", "handleAlert$app_playStoreRelease", "reloadSources", "", "selectSource", "source", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Source;", "selectPaymentDay", "day", "setupClicked", "sourceId", "getUserAndBankAccount", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildSources", "bankAccounts", "hasAvailableCash", "", "buildSources$app_playStoreRelease", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class SetupRecurringPaymentViewModel extends ViewModel {
    public static final int $stable = 8;
    private final Channel<AppRoute> _navigationChannel;
    private final Flow<AppRoute> navigationChannel;
    private final PaymentRepository paymentRepository;
    private final AppRoute.RouteToSetupRecurringPayment route;
    private final MutableStateFlow<Integer> selectedDayOverrideFlow;
    private final MutableStateFlow<SetupRecurringPaymentScreenState.SourceId> selectedSourceIdOverrideFlow;
    private final StateFlow<LiveDataResult<SetupRecurringPaymentScreenState>> uiStateFlow;
    private final MutableStateFlow<LiveDataResult<Pair<UserEntity, List<BankAccountEntity>>>> userAndBankAccountsFlow;
    private final UserDataSource userDataSource;

    public final int calculateDefaultPaymentDay$app_playStoreRelease(int recurringPlanDay, int processingTimeInDays) {
        return recurringPlanDay == 1 ? 28 - (processingTimeInDays == 1 ? 0 : processingTimeInDays) : recurringPlanDay - processingTimeInDays;
    }

    public SetupRecurringPaymentViewModel(Bundle bundle, PaymentRepository paymentRepository, UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(paymentRepository, "paymentRepository");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.paymentRepository = paymentRepository;
        this.userDataSource = userDataSource;
        AppRoute.RouteToSetupRecurringPayment routeToSetupRecurringPayment = bundle != null ? (AppRoute.RouteToSetupRecurringPayment) ((Parcelable) BundleCompat.getParcelable(bundle, "route", AppRoute.RouteToSetupRecurringPayment.class)) : null;
        if (routeToSetupRecurringPayment != null) {
            this.route = routeToSetupRecurringPayment;
            Channel<AppRoute> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
            this._navigationChannel = Channel$default;
            this.navigationChannel = FlowKt.receiveAsFlow(Channel$default);
            MutableStateFlow<LiveDataResult<Pair<UserEntity, List<BankAccountEntity>>>> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
            this.userAndBankAccountsFlow = MutableStateFlow;
            MutableStateFlow<Integer> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
            this.selectedDayOverrideFlow = MutableStateFlow2;
            MutableStateFlow<SetupRecurringPaymentScreenState.SourceId> MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
            this.selectedSourceIdOverrideFlow = MutableStateFlow3;
            this.uiStateFlow = FlowKt.stateIn(FlowKt.combine(MutableStateFlow, MutableStateFlow2, MutableStateFlow3, new SetupRecurringPaymentViewModel$uiStateFlow$1(this, null)), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 0L, 0L, 3, null), null);
            return;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public final AppRoute.RouteToSetupRecurringPayment getRoute() {
        return this.route;
    }

    public final Flow<AppRoute> getNavigationChannel() {
        return this.navigationChannel;
    }

    public final MutableStateFlow<Integer> getSelectedDayOverrideFlow$app_playStoreRelease() {
        return this.selectedDayOverrideFlow;
    }

    public final MutableStateFlow<SetupRecurringPaymentScreenState.SourceId> getSelectedSourceIdOverrideFlow$app_playStoreRelease() {
        return this.selectedSourceIdOverrideFlow;
    }

    public final StateFlow<LiveDataResult<SetupRecurringPaymentScreenState>> getUiStateFlow() {
        return this.uiStateFlow;
    }

    public static /* synthetic */ SetupRecurringPaymentScreenState.Alert handleAlert$app_playStoreRelease$default(SetupRecurringPaymentViewModel setupRecurringPaymentViewModel, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = LocalDate.now().getDayOfMonth();
        }
        return setupRecurringPaymentViewModel.handleAlert$app_playStoreRelease(i, i2, i3);
    }

    public final SetupRecurringPaymentScreenState.Alert handleAlert$app_playStoreRelease(int selectedPaymentDay, int recurringPlanDay, int today) {
        if (selectedPaymentDay > recurringPlanDay || selectedPaymentDay <= today) {
            return SetupRecurringPaymentScreenState.Alert.FirstPaymentNextMonth;
        }
        return null;
    }

    public final void reloadSources() {
        if (this.userAndBankAccountsFlow.getValue() instanceof LiveDataResult.Loading) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SetupRecurringPaymentViewModel$reloadSources$1(this, null), 3, null);
    }

    public final void selectSource(SetupRecurringPaymentScreenState.Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        SetupRecurringPaymentScreenState.SourceId value = this.selectedSourceIdOverrideFlow.getValue();
        if (value == null || value.getClass() != source.getId().getClass()) {
            this.selectedDayOverrideFlow.setValue(null);
        }
        this.selectedSourceIdOverrideFlow.setValue(source.getId());
    }

    public final void selectPaymentDay(int day) {
        this.selectedDayOverrideFlow.setValue(Integer.valueOf(day));
    }

    public final void setupClicked(SetupRecurringPaymentScreenState.SourceId sourceId, int selectedPaymentDay) {
        Pair pair;
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        if (Intrinsics.areEqual(sourceId, SetupRecurringPaymentScreenState.SourceId.Cash.INSTANCE)) {
            pair = TuplesKt.to(null, AppRoute.RouteToAddMoneyTopUp.AVAILABLE_CASH_SOURCE);
        } else if (sourceId instanceof SetupRecurringPaymentScreenState.SourceId.DirectDebit) {
            pair = TuplesKt.to(AppRoute.RouteToAddMoneyTopUp.Method.DirectDebit, ((SetupRecurringPaymentScreenState.SourceId.DirectDebit) sourceId).m18237unboximpl());
        } else {
            if (!Intrinsics.areEqual(sourceId, SetupRecurringPaymentScreenState.SourceId.NewBankAccount.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            pair = TuplesKt.to(null, null);
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SetupRecurringPaymentViewModel$setupClicked$1(this, selectedPaymentDay, (AppRoute.RouteToAddMoneyTopUp.Method) pair.component1(), (String) pair.component2(), null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getUserAndBankAccount(Continuation<? super Either<? extends MfErrorEntity, ? extends Pair<UserEntity, ? extends List<? extends BankAccountEntity>>>> continuation) {
        return CoroutineScopeKt.coroutineScope(new SetupRecurringPaymentViewModel$getUserAndBankAccount$2(this, null), continuation);
    }

    public final List<SetupRecurringPaymentScreenState.Source> buildSources$app_playStoreRelease(List<? extends BankAccountEntity> bankAccounts, boolean hasAvailableCash) {
        Intrinsics.checkNotNullParameter(bankAccounts, "bankAccounts");
        List createListBuilder = CollectionsKt.createListBuilder();
        for (BankAccountEntity bankAccountEntity : bankAccounts) {
            String id = bankAccountEntity.getId();
            StringBuilder sb = new StringBuilder();
            String mo11207getBankKn_wCyo = bankAccountEntity.mo11207getBankKn_wCyo();
            if (mo11207getBankKn_wCyo != null) {
                sb.append((mo11207getBankKn_wCyo != null ? BankEntity.m11214boximpl(mo11207getBankKn_wCyo) : null).m11222unboximpl());
                sb.append(" - ");
            }
            sb.append(bankAccountEntity.getName());
            Unit unit = Unit.INSTANCE;
            createListBuilder.add(new SetupRecurringPaymentScreenState.Source.DirectDebit(id, sb.toString()));
        }
        if (hasAvailableCash) {
            createListBuilder.add(SetupRecurringPaymentScreenState.Source.Cash.INSTANCE);
        }
        List<SetupRecurringPaymentScreenState.Source> build = CollectionsKt.build(createListBuilder);
        if (build.isEmpty()) {
            build = CollectionsKt.listOf(SetupRecurringPaymentScreenState.Source.NewBankAccount.INSTANCE);
        }
        return build;
    }

    public final LiveDataResult<SetupRecurringPaymentScreenState> mapUiState$app_playStoreRelease(LiveDataResult<Pair<UserEntity, List<BankAccountEntity>>> userAndBankAccountsResult, Integer selectedDayOverride, SetupRecurringPaymentScreenState.SourceId selected) {
        if (userAndBankAccountsResult == null) {
            return null;
        }
        if (userAndBankAccountsResult instanceof LiveDataResult.ErrorException) {
            return new LiveDataResult.ErrorException(((LiveDataResult.ErrorException) userAndBankAccountsResult).getErr());
        }
        if (userAndBankAccountsResult instanceof LiveDataResult.Failure) {
            return new LiveDataResult.Failure(((LiveDataResult.Failure) userAndBankAccountsResult).getErr());
        }
        if (userAndBankAccountsResult instanceof LiveDataResult.Loading) {
            LiveDataResult.Loading loading = (LiveDataResult.Loading) userAndBankAccountsResult;
            return new LiveDataResult.Loading(loading.getLoading(), loading.getLoadingMessage());
        }
        if (userAndBankAccountsResult instanceof LiveDataResult.Success) {
            Pair pair = (Pair) ((LiveDataResult.Success) userAndBankAccountsResult).getData();
            UserEntity userEntity = (UserEntity) pair.component1();
            List<SetupRecurringPaymentScreenState.Source> buildSources$app_playStoreRelease = buildSources$app_playStoreRelease((List) pair.component2(), userEntity.getFinancialInfo().getAvailableCash().doubleValue() > 0.0d);
            SetupRecurringPaymentScreenState.SourceId id = selected == null ? ((SetupRecurringPaymentScreenState.Source) CollectionsKt.first((List) buildSources$app_playStoreRelease)).getId() : selected;
            int intValue = selectedDayOverride != null ? selectedDayOverride.intValue() : calculateDefaultPaymentDay$app_playStoreRelease(this.route.getRecurringPlanDay(), id.getProcessingTimeInDays());
            return new LiveDataResult.Success(new SetupRecurringPaymentScreenState(userEntity.getPlatform(), MfStringUtils.INSTANCE.formatOrdinals(this.route.getRecurringPlanDay()), intValue, buildSources$app_playStoreRelease, id, handleAlert$app_playStoreRelease$default(this, intValue, calculateDefaultPaymentDay$app_playStoreRelease(this.route.getRecurringPlanDay(), id.getProcessingTimeInDays()), 0, 4, null), !r6.isEmpty()));
        }
        throw new NoWhenBranchMatchedException();
    }
}
