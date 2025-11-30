package com.moneyfarm.sections.addfunds;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.payment.CreateInvestmentOrderRequestEntity;
import com.moneyfarm.domain.entities.payment.CreatePaymentOrderRequestEntity;
import com.moneyfarm.domain.entities.payment.InvestmentOrderFrequencyEntity;
import com.moneyfarm.domain.entities.payment.PaymentMethodTypeEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderDestinationEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderFrequencyEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderFrequencyTypeEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderPaymentMethodDetailsEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderPaymentMethodEntity;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenState;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: UpdateRecurringPaymentOrderMainViewModel.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010#\u001a\u00020$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0017R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainViewModel;", "Landroidx/lifecycle/ViewModel;", "arguments", "Landroid/os/Bundle;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "paymentRepository", "Lcom/moneyfarm/domain/repository/PaymentRepository;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/repository/PaymentRepository;)V", "route", "Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder;", "portfolioId", "", "getPortfolioId", "()Ljava/lang/String;", "portfolioName", "getPortfolioName", "_isBusyFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isBusyFlow", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiStateFlow", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState;", "uiStateFlow", "getUiStateFlow", "sideEffectChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainSideEffect;", "sideEffectFlow", "Lkotlinx/coroutines/flow/Flow;", "getSideEffectFlow", "()Lkotlinx/coroutines/flow/Flow;", "updateOrder", "", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class UpdateRecurringPaymentOrderMainViewModel extends ViewModel {
    private final MutableStateFlow<Boolean> _isBusyFlow;
    private final MutableStateFlow<UpdateRecurringPaymentOrderMainScreenState> _uiStateFlow;
    private final Datamanager datamanager;
    private final StateFlow<Boolean> isBusyFlow;
    private final PaymentRepository paymentRepository;
    private final String portfolioId;
    private final String portfolioName;
    private final AppRoute.RouteToUpdateRecurringPaymentOrder route;
    private final Channel<UpdateRecurringPaymentOrderMainSideEffect> sideEffectChannel;
    private final StateFlow<UpdateRecurringPaymentOrderMainScreenState> uiStateFlow;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public UpdateRecurringPaymentOrderMainViewModel(Bundle bundle, Datamanager datamanager, PaymentRepository paymentRepository) {
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(paymentRepository, "paymentRepository");
        this.datamanager = datamanager;
        this.paymentRepository = paymentRepository;
        AppRoute.RouteToUpdateRecurringPaymentOrder routeToUpdateRecurringPaymentOrder = bundle != null ? (AppRoute.RouteToUpdateRecurringPaymentOrder) ((Parcelable) BundleCompat.getParcelable(bundle, "route", AppRoute.RouteToUpdateRecurringPaymentOrder.class)) : null;
        if (routeToUpdateRecurringPaymentOrder != null) {
            this.route = routeToUpdateRecurringPaymentOrder;
            this.portfolioId = routeToUpdateRecurringPaymentOrder.getPortfolioId();
            this.portfolioName = routeToUpdateRecurringPaymentOrder.getPortfolioName();
            MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
            this._isBusyFlow = MutableStateFlow;
            this.isBusyFlow = MutableStateFlow;
            MutableStateFlow<UpdateRecurringPaymentOrderMainScreenState> MutableStateFlow2 = StateFlowKt.MutableStateFlow(INSTANCE.mapToUiState(routeToUpdateRecurringPaymentOrder));
            this._uiStateFlow = MutableStateFlow2;
            this.uiStateFlow = MutableStateFlow2;
            this.sideEffectChannel = ChannelKt.Channel$default(0, null, null, 7, null);
            return;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final String getPortfolioName() {
        return this.portfolioName;
    }

    public final StateFlow<Boolean> isBusyFlow() {
        return this.isBusyFlow;
    }

    public final StateFlow<UpdateRecurringPaymentOrderMainScreenState> getUiStateFlow() {
        return this.uiStateFlow;
    }

    public final Flow<UpdateRecurringPaymentOrderMainSideEffect> getSideEffectFlow() {
        return FlowKt.receiveAsFlow(this.sideEffectChannel);
    }

    public final void updateOrder() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UpdateRecurringPaymentOrderMainViewModel$updateOrder$1(this, null), 3, null);
    }

    /* compiled from: UpdateRecurringPaymentOrderMainViewModel.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0004\b\u000f\u0010\u0010J>\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0015H\u0087@¢\u0006\u0002\u0010\u0016J\f\u0010\u0017\u001a\u00020\u0018*\u00020\u0019H\u0002¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainViewModel$Companion;", "", "<init>", "()V", "updateInvestmentOrder", "", "Lcom/moneyfarm/domain/repository/PaymentRepository;", "portfolioId", "", "newAmount", "Ljava/math/BigDecimal;", "dayOfMonth", "", "config", "Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$OrderConfig$Investment;", "updateInvestmentOrder-jX019a0", "(Lcom/moneyfarm/domain/repository/PaymentRepository;Ljava/lang/String;Ljava/math/BigDecimal;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePaymentOrder", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "paymentRepository", "Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$OrderConfig$DirectDebit;", "(Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/repository/PaymentRepository;Ljava/lang/String;Ljava/math/BigDecimal;ILcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$OrderConfig$DirectDebit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapToUiState", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState;", "Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(7:5|6|7|(1:(1:(5:11|12|13|14|15)(2:18|19))(4:20|21|22|23))(5:36|37|38|(1:40)|26)|24|(4:27|13|14|15)|26))|48|6|7|(0)(0)|24|(0)|26|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0061, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x005e, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0145  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
        /* JADX WARN: Type inference failed for: r10v4, types: [arrow.core.raise.Raise] */
        /* JADX WARN: Type inference failed for: r11v3, types: [arrow.core.raise.Raise] */
        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v10, types: [arrow.core.raise.DefaultRaise] */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v19 */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v20 */
        /* JADX WARN: Type inference failed for: r2v3, types: [arrow.core.raise.DefaultRaise] */
        /* JADX WARN: Type inference failed for: r2v4, types: [arrow.core.raise.DefaultRaise] */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* renamed from: updateInvestmentOrder-jX019a0, reason: not valid java name */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object m18281updateInvestmentOrderjX019a0(PaymentRepository paymentRepository, String str, BigDecimal bigDecimal, int i, String str2, Continuation<? super Boolean> continuation) {
            UpdateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1 updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1;
            Object obj;
            Object coroutine_suspended;
            int i2;
            Either.Left left;
            int i3;
            DefaultRaise defaultRaise;
            String str3;
            BigDecimal bigDecimal2;
            int i4;
            String str4;
            int i5;
            int i6;
            DefaultRaise defaultRaise2;
            DefaultRaise defaultRaise3;
            int i7;
            Raise raise;
            PaymentRepository paymentRepository2 = paymentRepository;
            ?? r2 = "RI-";
            if (continuation instanceof UpdateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1) {
                updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1 = (UpdateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1) continuation;
                if ((updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.label & Integer.MIN_VALUE) != 0) {
                    updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.label -= Integer.MIN_VALUE;
                    obj = updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.result;
                    coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i2 = updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.label;
                    if (i2 != 0) {
                        ResultKt.throwOnFailure(obj);
                        i3 = 0;
                        DefaultRaise defaultRaise4 = new DefaultRaise(false);
                        try {
                            defaultRaise = defaultRaise4;
                            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$0 = paymentRepository2;
                            str3 = str;
                            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$1 = str3;
                            bigDecimal2 = bigDecimal;
                            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$2 = bigDecimal2;
                            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$4 = defaultRaise4;
                            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$5 = defaultRaise;
                            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$6 = defaultRaise;
                            i4 = i;
                            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$0 = i4;
                            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$1 = 0;
                            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$2 = 0;
                            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$3 = 0;
                            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$4 = 0;
                            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.label = 1;
                            Object deleteRecurringPayment = paymentRepository2.deleteRecurringPayment("RI-" + str2, updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1);
                            if (deleteRecurringPayment != coroutine_suspended) {
                                str4 = str2;
                                i5 = 0;
                                i6 = 0;
                                defaultRaise2 = defaultRaise;
                                defaultRaise3 = defaultRaise4;
                                obj = deleteRecurringPayment;
                                i7 = 0;
                            }
                            return coroutine_suspended;
                        } catch (RaiseCancellationException e) {
                            e = e;
                            r2 = defaultRaise4;
                            r2.complete();
                            left = new Either.Left(RaiseKt.raisedOrRethrow(e, r2));
                            return Boxing.boxBoolean(left.isRight());
                        } catch (Throwable th) {
                            th = th;
                            r2 = defaultRaise4;
                            r2.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i8 = updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$4;
                        int i9 = updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$3;
                        int i10 = updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$2;
                        int i11 = updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$1;
                        int i12 = updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$0;
                        raise = (Raise) updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$6;
                        DefaultRaise defaultRaise5 = (DefaultRaise) updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$4;
                        ResultKt.throwOnFailure(obj);
                        r2 = defaultRaise5;
                        raise.bind((Either) obj);
                        Unit unit = Unit.INSTANCE;
                        r2.complete();
                        left = new Either.Right(unit);
                        return Boxing.boxBoolean(left.isRight());
                    }
                    int i13 = updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$4;
                    int i14 = updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$3;
                    int i15 = updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$2;
                    int i16 = updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$1;
                    int i17 = updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$0;
                    ?? r10 = (Raise) updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$6;
                    ?? r11 = (Raise) updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$5;
                    DefaultRaise defaultRaise6 = (DefaultRaise) updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$4;
                    str4 = (String) updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$3;
                    BigDecimal bigDecimal3 = (BigDecimal) updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$2;
                    String str5 = (String) updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$1;
                    PaymentRepository paymentRepository3 = (PaymentRepository) updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        i3 = i13;
                        paymentRepository2 = paymentRepository3;
                        i7 = i14;
                        defaultRaise3 = defaultRaise6;
                        i4 = i17;
                        str3 = str5;
                        defaultRaise2 = r10;
                        defaultRaise = r11;
                        bigDecimal2 = bigDecimal3;
                        i6 = i16;
                        i5 = i15;
                    } catch (RaiseCancellationException e2) {
                        e = e2;
                        r2 = defaultRaise6;
                        r2.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, r2));
                        return Boxing.boxBoolean(left.isRight());
                    } catch (Throwable th2) {
                        th = th2;
                        r2 = defaultRaise6;
                        r2.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                    defaultRaise2.bind((Either) obj);
                    CreateInvestmentOrderRequestEntity createInvestmentOrderRequestEntity = new CreateInvestmentOrderRequestEntity(str3, bigDecimal2, new InvestmentOrderFrequencyEntity(PaymentOrderFrequencyTypeEntity.Monthly, Boxing.boxInt(i4)));
                    updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$0 = SpillingKt.nullOutSpilledVariable(paymentRepository2);
                    updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                    updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$2 = SpillingKt.nullOutSpilledVariable(bigDecimal2);
                    updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                    updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$4 = defaultRaise3;
                    updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$5 = SpillingKt.nullOutSpilledVariable(defaultRaise);
                    updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$6 = defaultRaise;
                    updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$0 = i4;
                    updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$1 = i6;
                    updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$2 = i5;
                    updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$3 = i7;
                    updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$4 = i3;
                    updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.label = 2;
                    obj = paymentRepository2.createInvestmentOrder(createInvestmentOrderRequestEntity, updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1);
                    if (obj != coroutine_suspended) {
                        raise = defaultRaise;
                        r2 = defaultRaise3;
                        raise.bind((Either) obj);
                        Unit unit2 = Unit.INSTANCE;
                        r2.complete();
                        left = new Either.Right(unit2);
                        return Boxing.boxBoolean(left.isRight());
                    }
                    return coroutine_suspended;
                }
            }
            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1 = new UpdateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1(this, continuation);
            obj = updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.result;
            coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i2 = updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.label;
            if (i2 != 0) {
            }
            defaultRaise2.bind((Either) obj);
            CreateInvestmentOrderRequestEntity createInvestmentOrderRequestEntity2 = new CreateInvestmentOrderRequestEntity(str3, bigDecimal2, new InvestmentOrderFrequencyEntity(PaymentOrderFrequencyTypeEntity.Monthly, Boxing.boxInt(i4)));
            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$0 = SpillingKt.nullOutSpilledVariable(paymentRepository2);
            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$2 = SpillingKt.nullOutSpilledVariable(bigDecimal2);
            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$3 = SpillingKt.nullOutSpilledVariable(str4);
            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$4 = defaultRaise3;
            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$5 = SpillingKt.nullOutSpilledVariable(defaultRaise);
            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.L$6 = defaultRaise;
            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$0 = i4;
            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$1 = i6;
            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$2 = i5;
            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$3 = i7;
            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.I$4 = i3;
            updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1.label = 2;
            obj = paymentRepository2.createInvestmentOrder(createInvestmentOrderRequestEntity2, updateRecurringPaymentOrderMainViewModel$Companion$updateInvestmentOrder$1);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x00ee, code lost:
        
            if (r15 == r1) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00f0, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0087, code lost:
        
            if (r15 == r1) goto L26;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object updatePaymentOrder(Datamanager datamanager, PaymentRepository paymentRepository, String str, BigDecimal bigDecimal, int i, AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.DirectDebit directDebit, Continuation<? super Boolean> continuation) {
            UpdateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1 updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1;
            int i2;
            ApiResult apiResult;
            boolean z;
            if (continuation instanceof UpdateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1) {
                updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1 = (UpdateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1) continuation;
                if ((updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.label & Integer.MIN_VALUE) != 0) {
                    updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.label -= Integer.MIN_VALUE;
                    Object obj = updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i2 = updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.label;
                    if (i2 != 0) {
                        ResultKt.throwOnFailure(obj);
                        String paymentOrderId = directDebit.getPaymentOrderId();
                        updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.L$0 = SpillingKt.nullOutSpilledVariable(datamanager);
                        updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.L$1 = paymentRepository;
                        updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.L$2 = str;
                        updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.L$3 = bigDecimal;
                        updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.L$4 = directDebit;
                        updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.I$0 = i;
                        updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.label = 1;
                        obj = datamanager.cancelPaymentOrder(paymentOrderId, updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1);
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i3 = updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.I$0;
                            ResultKt.throwOnFailure(obj);
                            z = ((Either) obj).isRight();
                            return Boxing.boxBoolean(z);
                        }
                        i = updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.I$0;
                        directDebit = (AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.DirectDebit) updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.L$4;
                        bigDecimal = (BigDecimal) updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.L$3;
                        str = (String) updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.L$2;
                        paymentRepository = (PaymentRepository) updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.L$1;
                        datamanager = (Datamanager) updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    apiResult = (ApiResult) obj;
                    if (!(apiResult instanceof ApiResult.Error)) {
                        z = false;
                        return Boxing.boxBoolean(z);
                    }
                    if (!(apiResult instanceof ApiResult.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    CreatePaymentOrderRequestEntity createPaymentOrderRequestEntity = new CreatePaymentOrderRequestEntity(new PaymentOrderPaymentMethodEntity(PaymentMethodTypeEntity.DirectDebit, new PaymentOrderPaymentMethodDetailsEntity.DirectDebit(directDebit.getBankAccount().getId(), directDebit.getDirectDebitMandateId())), new PaymentOrderFrequencyEntity(PaymentOrderFrequencyTypeEntity.Monthly, Boxing.boxInt(i)), bigDecimal, PaymentOrderDestinationEntity.Portfolio.m11231boximpl(PaymentOrderDestinationEntity.Portfolio.m11232constructorimpl(str)));
                    updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.L$0 = SpillingKt.nullOutSpilledVariable(datamanager);
                    updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.L$1 = SpillingKt.nullOutSpilledVariable(paymentRepository);
                    updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.L$2 = SpillingKt.nullOutSpilledVariable(str);
                    updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.L$3 = SpillingKt.nullOutSpilledVariable(bigDecimal);
                    updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.L$4 = SpillingKt.nullOutSpilledVariable(directDebit);
                    updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.I$0 = i;
                    updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.label = 2;
                    obj = paymentRepository.createPaymentOrder(createPaymentOrderRequestEntity, updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1);
                }
            }
            updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1 = new UpdateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1(this, continuation);
            Object obj2 = updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i2 = updateRecurringPaymentOrderMainViewModel$Companion$updatePaymentOrder$1.label;
            if (i2 != 0) {
            }
            apiResult = (ApiResult) obj2;
            if (!(apiResult instanceof ApiResult.Error)) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final UpdateRecurringPaymentOrderMainScreenState mapToUiState(AppRoute.RouteToUpdateRecurringPaymentOrder routeToUpdateRecurringPaymentOrder) {
            String m12960getAddFundsAvailableCashSummaryStepStepHeaderTitleJxLJQgU;
            UpdateRecurringPaymentOrderMainScreenState.SummaryEntry[] summaryEntryArr;
            String m15351x8025ab20;
            String m12959getAddFundsAvailableCashSummaryStepActionsNextTitleJxLJQgU;
            AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig orderConfig = routeToUpdateRecurringPaymentOrder.getOrderConfig();
            if (orderConfig instanceof AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.DirectDebit) {
                m12960getAddFundsAvailableCashSummaryStepStepHeaderTitleJxLJQgU = MfSSmithersKey.INSTANCE.m15633getPortfolioDirectDebitSetupTitleJxLJQgU();
                summaryEntryArr = new UpdateRecurringPaymentOrderMainScreenState.SummaryEntry[]{new UpdateRecurringPaymentOrderMainScreenState.SummaryEntry(MfSSmithersKey.INSTANCE.m15623getPortfolioDirectDebitSetupSummaryAccountNumberLabelJxLJQgU(), UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value.Raw.m18267boximpl(UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value.Raw.m18268constructorimpl(((AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.DirectDebit) routeToUpdateRecurringPaymentOrder.getOrderConfig()).getBankAccount().getName())), null)};
                m15351x8025ab20 = MfSSmithersKey.INSTANCE.m15630xac5e9b3();
                m12959getAddFundsAvailableCashSummaryStepActionsNextTitleJxLJQgU = MfSSmithersKey.INSTANCE.m15619getPortfolioDirectDebitSetupCtaConfirmJxLJQgU();
            } else {
                if (!(orderConfig instanceof AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.Investment)) {
                    throw new NoWhenBranchMatchedException();
                }
                m12960getAddFundsAvailableCashSummaryStepStepHeaderTitleJxLJQgU = MfSSmithersKey.INSTANCE.m12960getAddFundsAvailableCashSummaryStepStepHeaderTitleJxLJQgU();
                summaryEntryArr = new UpdateRecurringPaymentOrderMainScreenState.SummaryEntry[0];
                m15351x8025ab20 = MfSSmithersKey.INSTANCE.m15351x8025ab20();
                m12959getAddFundsAvailableCashSummaryStepActionsNextTitleJxLJQgU = MfSSmithersKey.INSTANCE.m12959getAddFundsAvailableCashSummaryStepActionsNextTitleJxLJQgU();
            }
            SpreadBuilder spreadBuilder = new SpreadBuilder(6);
            spreadBuilder.add(new UpdateRecurringPaymentOrderMainScreenState.SummaryEntry(MfSSmithersKey.INSTANCE.m15626getPortfolioDirectDebitSetupSummaryDestinationLabelJxLJQgU(), UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value.Raw.m18267boximpl(UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value.Raw.m18268constructorimpl(routeToUpdateRecurringPaymentOrder.getPortfolioName())), null));
            spreadBuilder.add(new UpdateRecurringPaymentOrderMainScreenState.SummaryEntry(MfSSmithersKey.INSTANCE.m15627getPortfolioDirectDebitSetupSummaryFrequencyLabelJxLJQgU(), UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value.I18n.m18259boximpl(UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value.I18n.m18260constructorimpl(MfSSmithersKey.INSTANCE.m15628getPortfolioDirectDebitSetupSummaryFrequencyValueMonthlyJxLJQgU())), null));
            spreadBuilder.addSpread(summaryEntryArr);
            spreadBuilder.add(new UpdateRecurringPaymentOrderMainScreenState.SummaryEntry(MfSSmithersKey.INSTANCE.m15625getPortfolioDirectDebitSetupSummaryDayOfMonthLabelJxLJQgU(), UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value.Raw.m18267boximpl(UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value.Raw.m18268constructorimpl(String.valueOf(routeToUpdateRecurringPaymentOrder.getDayOfMonth()))), null));
            spreadBuilder.add(new UpdateRecurringPaymentOrderMainScreenState.SummaryEntry(MfSSmithersKey.INSTANCE.m15629getPortfolioDirectDebitSetupSummaryMethodLabelJxLJQgU(), UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value.I18n.m18259boximpl(UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value.I18n.m18260constructorimpl(m15351x8025ab20)), null));
            spreadBuilder.add(new UpdateRecurringPaymentOrderMainScreenState.SummaryEntry(MfSSmithersKey.INSTANCE.m15624getPortfolioDirectDebitSetupSummaryAmountLabelJxLJQgU(), UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value.Raw.m18267boximpl(UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value.Raw.m18268constructorimpl(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, routeToUpdateRecurringPaymentOrder.getNewAmount(), false, null, 6, null))), null));
            return new UpdateRecurringPaymentOrderMainScreenState(m12960getAddFundsAvailableCashSummaryStepStepHeaderTitleJxLJQgU, CollectionsKt.listOf(spreadBuilder.toArray(new UpdateRecurringPaymentOrderMainScreenState.SummaryEntry[spreadBuilder.size()])), m12959getAddFundsAvailableCashSummaryStepActionsNextTitleJxLJQgU, null);
        }
    }
}
