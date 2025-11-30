package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.domain.entities.payment.ActiveRecurringPayment;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.interactor.trading.RecurringOrderFirstExecutionDateUseCase;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.FeatureItem;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUiState;
import com.moneyfarm.sections.instrument.trading.InstrumentUtilsKt;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.utils.InstantExtKt;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringPlanMapper.kt */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001DB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J<\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ2\u0010\u0011\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u0017J>\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00142\u0006\u0010\b\u001a\u00020\t2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000f0\u0017J#\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000¢\u0006\u0002\b\"J*\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010'\u001a\u00020(J2\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020\u001b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010'\u001a\u00020(J\u001e\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0014H\u0002J\u0088\u0001\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\t2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00142\b\u00100\u001a\u0004\u0018\u00010\u001b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000f0\u00172\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e26\u00102\u001a2\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b4\u0012\b\b5\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\t¢\u0006\f\b4\u0012\b\b5\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u000f032\u0006\u0010'\u001a\u00020(J\u001f\u00107\u001a\u000208*\u00020\u00152\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000¢\u0006\u0002\b9J#\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00152\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000¢\u0006\u0002\b=J$\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\f2\u0006\u0010A\u001a\u00020B2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanMapper;", "", "recurringOrderFirstExecutionDateUseCase", "Lcom/moneyfarm/domain/interactor/trading/RecurringOrderFirstExecutionDateUseCase;", "<init>", "(Lcom/moneyfarm/domain/interactor/trading/RecurringOrderFirstExecutionDateUseCase;)V", "topContainer", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$TopContainer;", "totalPayment", "Ljava/math/BigDecimal;", "totalTrading", "hasRecurringPayments", "", "onNoPaymentCtaClick", "Lkotlin/Function0;", "", "onInsufficientFundsCtaClick", "investmentContainer", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$InvestmentContainer;", "tradingOrders", "", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "onInvestmentClick", "Lkotlin/Function1;", "paymentContainer", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$PaymentContainer;", "payments", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "onContainerCta", "onPaymentClick", "mapToPaymentEntry", "Lcom/moneyfarm/sections/addfunds/recurringPlan/PaymentEntry;", "payment", "onClick", "mapToPaymentEntry$app_playStoreRelease", "mapManageBottomSheet", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet$Confirmation;", "onPositiveClick", "onNegativeClick", "refreshKey", "Ljava/util/UUID;", "mapCancelPaymentConfirmationBottomSheet", "activeRecurringPayment", "calculateMissingPayment", "recurringAmount", "mapPickPaymentBottomSheet", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet$PickPaymentMethod;", "regularPlanAmount", "selectedPayment", "onUpdateLater", "onAdjust", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "toBasicInvestmentListItem", "Lcom/moneyfarm/sections/addfunds/recurringPlan/BasicInvestmentListItem;", "toBasicInvestmentListItem$app_playStoreRelease", "mapToSummary", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$Summary;", "tradingRecurringOrderEntity", "mapToSummary$app_playStoreRelease", "mapEmptyStateBanner", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$EmptyStateBanner;", "discoverInstrumentsMode", "platform", "Lcom/moneyfarm/data/enum/Platform;", "onCtaClick", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringPlanMapper {
    public static final int INSTRUMENT_PAGE_SIZE = 10;
    private final RecurringOrderFirstExecutionDateUseCase recurringOrderFirstExecutionDateUseCase;
    public static final int $stable = 8;

    public RecurringPlanMapper(RecurringOrderFirstExecutionDateUseCase recurringOrderFirstExecutionDateUseCase) {
        Intrinsics.checkNotNullParameter(recurringOrderFirstExecutionDateUseCase, "recurringOrderFirstExecutionDateUseCase");
        this.recurringOrderFirstExecutionDateUseCase = recurringOrderFirstExecutionDateUseCase;
    }

    public final RecurringPlanUiState.Success.TopContainer topContainer(BigDecimal totalPayment, BigDecimal totalTrading, boolean hasRecurringPayments, Function0<Unit> onNoPaymentCtaClick, Function0<Unit> onInsufficientFundsCtaClick) {
        Intrinsics.checkNotNullParameter(totalPayment, "totalPayment");
        Intrinsics.checkNotNullParameter(totalTrading, "totalTrading");
        Intrinsics.checkNotNullParameter(onNoPaymentCtaClick, "onNoPaymentCtaClick");
        Intrinsics.checkNotNullParameter(onInsufficientFundsCtaClick, "onInsufficientFundsCtaClick");
        if (!hasRecurringPayments && totalTrading.compareTo(BigDecimal.ZERO) > 0 && FeatureProviders.INSTANCE.isEnabled(new Feature.RegularInvestementsPayment())) {
            return new RecurringPlanUiState.Success.TopContainer.NoPayments(onNoPaymentCtaClick);
        }
        if (totalPayment.compareTo(totalTrading) < 0) {
            return new RecurringPlanUiState.Success.TopContainer.InsufficientFunds(new AlertCta.Link(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16847getRecurringPlanAlertNotEnoughFundsCtaUpdateJxLJQgU(), new MfSParam[0]), null, onInsufficientFundsCtaClick, 2, null));
        }
        return null;
    }

    public final RecurringPlanUiState.Success.InvestmentContainer investmentContainer(BigDecimal totalTrading, List<TradingRecurringOrderEntity> tradingOrders, final Function1<? super TradingRecurringOrderEntity, Unit> onInvestmentClick) {
        Intrinsics.checkNotNullParameter(tradingOrders, "tradingOrders");
        Intrinsics.checkNotNullParameter(onInvestmentClick, "onInvestmentClick");
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16905getRecurringPlanTotalJxLJQgU(), new MfSParam(MfSParam.Key.Amount.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, totalTrading, false, null, 6, null)));
        List<TradingRecurringOrderEntity> list = tradingOrders;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (final TradingRecurringOrderEntity tradingRecurringOrderEntity : list) {
            arrayList.add(toBasicInvestmentListItem$app_playStoreRelease(tradingRecurringOrderEntity, new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanMapper$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit investmentContainer$lambda$1$lambda$0;
                    investmentContainer$lambda$1$lambda$0 = RecurringPlanMapper.investmentContainer$lambda$1$lambda$0(Function1.this, tradingRecurringOrderEntity);
                    return investmentContainer$lambda$1$lambda$0;
                }
            }));
        }
        return new RecurringPlanUiState.Success.InvestmentContainer(m12700smithersCeaDx_A, CollectionsKt.take(arrayList, 10), tradingOrders.size() > 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit investmentContainer$lambda$1$lambda$0(Function1 function1, TradingRecurringOrderEntity tradingRecurringOrderEntity) {
        function1.invoke(tradingRecurringOrderEntity);
        return Unit.INSTANCE;
    }

    public final RecurringPlanUiState.Success.PaymentContainer paymentContainer(List<? extends ActiveRecurringPayment> payments, BigDecimal totalPayment, Function0<Unit> onContainerCta, final Function1<? super ActiveRecurringPayment, Unit> onPaymentClick) {
        Intrinsics.checkNotNullParameter(payments, "payments");
        Intrinsics.checkNotNullParameter(totalPayment, "totalPayment");
        Intrinsics.checkNotNullParameter(onContainerCta, "onContainerCta");
        Intrinsics.checkNotNullParameter(onPaymentClick, "onPaymentClick");
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16905getRecurringPlanTotalJxLJQgU(), new MfSParam(MfSParam.Key.Amount.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, totalPayment, false, null, 6, null)));
        List<? extends ActiveRecurringPayment> list = payments;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (final ActiveRecurringPayment activeRecurringPayment : list) {
            arrayList.add(mapToPaymentEntry$app_playStoreRelease(activeRecurringPayment, new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanMapper$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit paymentContainer$lambda$3$lambda$2;
                    paymentContainer$lambda$3$lambda$2 = RecurringPlanMapper.paymentContainer$lambda$3$lambda$2(Function1.this, activeRecurringPayment);
                    return paymentContainer$lambda$3$lambda$2;
                }
            }));
        }
        return new RecurringPlanUiState.Success.PaymentContainer(m12700smithersCeaDx_A, arrayList, onContainerCta);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit paymentContainer$lambda$3$lambda$2(Function1 function1, ActiveRecurringPayment activeRecurringPayment) {
        function1.invoke(activeRecurringPayment);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x002c, code lost:
    
        if (r1 != null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PaymentEntry mapToPaymentEntry$app_playStoreRelease(ActiveRecurringPayment payment, Function0<Unit> onClick) {
        String str;
        Intrinsics.checkNotNullParameter(payment, "payment");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Integer dayOfMonth = RecurringPlanViewModelKt.getDayOfMonth(payment);
        if (dayOfMonth != null) {
            str = MfStringUtils.INSTANCE.formatDateShortDayMonth(InstantExtKt.toDateWithDefaultTimeZone(this.recurringOrderFirstExecutionDateUseCase.invoke(dayOfMonth.intValue())));
        }
        str = "";
        return new PaymentEntry(RecurringPlanViewModelKt.getLabel(payment), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15352x4cf6ddf0(), new MfSParam(MfSParam.Key.Amount.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, RecurringPlanViewModelKt.getAmount(payment), false, null, 6, null)), new MfSParam(MfSParam.Key.Date.INSTANCE, str)), onClick);
    }

    public final RecurringPlanUiState.Success.BottomSheet.Confirmation mapManageBottomSheet(Function0<Unit> onPositiveClick, Function0<Unit> onNegativeClick, UUID refreshKey) {
        Intrinsics.checkNotNullParameter(onPositiveClick, "onPositiveClick");
        Intrinsics.checkNotNullParameter(onNegativeClick, "onNegativeClick");
        Intrinsics.checkNotNullParameter(refreshKey, "refreshKey");
        return new RecurringPlanUiState.Success.BottomSheet.Confirmation(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16901getRecurringPlanPaymentsUpdateTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16900getRecurringPlanPaymentsUpdateDescriptionJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16898getRecurringPlanPaymentsUpdateCtaDeleteJxLJQgU(), new MfSParam[0]), onPositiveClick, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16899getRecurringPlanPaymentsUpdateCtaEditJxLJQgU(), new MfSParam[0]), onNegativeClick, refreshKey);
    }

    public final RecurringPlanUiState.Success.BottomSheet.Confirmation mapCancelPaymentConfirmationBottomSheet(ActiveRecurringPayment activeRecurringPayment, Function0<Unit> onPositiveClick, Function0<Unit> onNegativeClick, UUID refreshKey) {
        String m12700smithersCeaDx_A;
        Intrinsics.checkNotNullParameter(activeRecurringPayment, "activeRecurringPayment");
        Intrinsics.checkNotNullParameter(onPositiveClick, "onPositiveClick");
        Intrinsics.checkNotNullParameter(onNegativeClick, "onNegativeClick");
        Intrinsics.checkNotNullParameter(refreshKey, "refreshKey");
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15968getPortfolioRecurringPlanCancelModalTitleJxLJQgU(), new MfSParam[0]);
        if (activeRecurringPayment instanceof ActiveRecurringPayment.Direct) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15967getPortfolioRecurringPlanCancelModalDirectDebitMarkdownJxLJQgU(), new MfSParam[0]);
        } else {
            if (!(activeRecurringPayment instanceof ActiveRecurringPayment.Investment)) {
                throw new NoWhenBranchMatchedException();
            }
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15964getPortfolioRecurringPlanCancelModalCashJxLJQgU(), new MfSParam[0]);
        }
        return new RecurringPlanUiState.Success.BottomSheet.Confirmation(m12700smithersCeaDx_A2, m12700smithersCeaDx_A, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15966getPortfolioRecurringPlanCancelModalCtaConfirmJxLJQgU(), new MfSParam[0]), onPositiveClick, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15965getPortfolioRecurringPlanCancelModalCtaCancelJxLJQgU(), new MfSParam[0]), onNegativeClick, refreshKey);
    }

    private final BigDecimal calculateMissingPayment(BigDecimal recurringAmount, List<? extends ActiveRecurringPayment> payments) {
        BigDecimal valueOf = BigDecimal.valueOf(0L);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        Iterator<T> it = payments.iterator();
        while (it.hasNext()) {
            valueOf = valueOf.add(RecurringPlanViewModelKt.getAmount((ActiveRecurringPayment) it.next()));
            Intrinsics.checkNotNullExpressionValue(valueOf, "add(...)");
        }
        BigDecimal subtract = recurringAmount.subtract(valueOf);
        Intrinsics.checkNotNullExpressionValue(subtract, "subtract(...)");
        return subtract;
    }

    public final RecurringPlanUiState.Success.BottomSheet.PickPaymentMethod mapPickPaymentBottomSheet(BigDecimal regularPlanAmount, List<? extends ActiveRecurringPayment> payments, final ActiveRecurringPayment selectedPayment, final Function1<? super ActiveRecurringPayment, Unit> onPaymentClick, Function0<Unit> onUpdateLater, final Function2<? super ActiveRecurringPayment, ? super BigDecimal, Unit> onAdjust, UUID refreshKey) {
        Intrinsics.checkNotNullParameter(regularPlanAmount, "regularPlanAmount");
        Intrinsics.checkNotNullParameter(payments, "payments");
        Intrinsics.checkNotNullParameter(onPaymentClick, "onPaymentClick");
        Intrinsics.checkNotNullParameter(onUpdateLater, "onUpdateLater");
        Intrinsics.checkNotNullParameter(onAdjust, "onAdjust");
        Intrinsics.checkNotNullParameter(refreshKey, "refreshKey");
        List<? extends ActiveRecurringPayment> list = payments;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual((ActiveRecurringPayment) obj, selectedPayment)) {
                arrayList.add(obj);
            }
        }
        final BigDecimal calculateMissingPayment = calculateMissingPayment(regularPlanAmount, arrayList);
        BigDecimal valueOf = BigDecimal.valueOf(0L);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        Iterator<T> it = list.iterator();
        BigDecimal bigDecimal = valueOf;
        while (it.hasNext()) {
            bigDecimal = bigDecimal.add(RecurringPlanViewModelKt.getAmount((ActiveRecurringPayment) it.next()));
            Intrinsics.checkNotNullExpressionValue(bigDecimal, "add(...)");
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (final ActiveRecurringPayment activeRecurringPayment : list) {
            arrayList2.add(TuplesKt.to(mapToPaymentEntry$app_playStoreRelease(activeRecurringPayment, new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanMapper$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit mapPickPaymentBottomSheet$lambda$9$lambda$8;
                    mapPickPaymentBottomSheet$lambda$9$lambda$8 = RecurringPlanMapper.mapPickPaymentBottomSheet$lambda$9$lambda$8(Function1.this, activeRecurringPayment);
                    return mapPickPaymentBottomSheet$lambda$9$lambda$8;
                }
            }), Boolean.valueOf(Intrinsics.areEqual(selectedPayment, activeRecurringPayment))));
        }
        ArrayList arrayList3 = arrayList2;
        return new RecurringPlanUiState.Success.BottomSheet.PickPaymentMethod(bigDecimal, regularPlanAmount, arrayList3.size() > 1 ? arrayList3 : null, calculateMissingPayment, onUpdateLater, selectedPayment != null ? new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanMapper$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit mapPickPaymentBottomSheet$lambda$12$lambda$11;
                mapPickPaymentBottomSheet$lambda$12$lambda$11 = RecurringPlanMapper.mapPickPaymentBottomSheet$lambda$12$lambda$11(Function2.this, selectedPayment, calculateMissingPayment);
                return mapPickPaymentBottomSheet$lambda$12$lambda$11;
            }
        } : null, refreshKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapPickPaymentBottomSheet$lambda$9$lambda$8(Function1 function1, ActiveRecurringPayment activeRecurringPayment) {
        function1.invoke(activeRecurringPayment);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapPickPaymentBottomSheet$lambda$12$lambda$11(Function2 function2, ActiveRecurringPayment activeRecurringPayment, BigDecimal bigDecimal) {
        function2.invoke(activeRecurringPayment, bigDecimal);
        return Unit.INSTANCE;
    }

    public final BasicInvestmentListItem toBasicInvestmentListItem$app_playStoreRelease(TradingRecurringOrderEntity tradingRecurringOrderEntity, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(tradingRecurringOrderEntity, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new BasicInvestmentListItem(tradingRecurringOrderEntity.getInstrument().getName(), tradingRecurringOrderEntity.getInstrument().getLogo(), InstrumentUtilsKt.getInstrumentLogoPlaceholderRes(tradingRecurringOrderEntity.getInstrument().getAssetType()), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, tradingRecurringOrderEntity.getTotalCost(), false, false, (String) null, false, 30, (Object) null), onClick);
    }

    public final RecurringPlanUiState.Success.Summary mapToSummary$app_playStoreRelease(TradingRecurringOrderEntity tradingRecurringOrderEntity, Function0<Unit> onClick) {
        String m12700smithersCeaDx_A;
        Intrinsics.checkNotNullParameter(tradingRecurringOrderEntity, "tradingRecurringOrderEntity");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16903getRecurringPlanSummaryTitleJxLJQgU(), new MfSParam[0]);
        MfS.Companion companion = MfS.INSTANCE;
        String m16902getRecurringPlanSummaryNextPurchaseJxLJQgU = MfSSmithersKey.INSTANCE.m16902getRecurringPlanSummaryNextPurchaseJxLJQgU();
        MfSParam[] mfSParamArr = new MfSParam[2];
        MfSParam.Key.Day day = MfSParam.Key.Day.INSTANCE;
        if (tradingRecurringOrderEntity.getDayOfMonth() == 1) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15504x9ae5c70a(), new MfSParam[0]);
        } else {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15506x10590610(), new MfSParam[0]);
        }
        mfSParamArr[0] = new MfSParam(day, m12700smithersCeaDx_A);
        mfSParamArr[1] = new MfSParam(MfSParam.Key.NextDate.INSTANCE, MfStringUtils.INSTANCE.formatDateShortDayMonth(tradingRecurringOrderEntity.getNextExecutionDate()));
        return new RecurringPlanUiState.Success.Summary(HugeIcons.INSTANCE.getIcon("calendar-02"), m12700smithersCeaDx_A2, companion.m12700smithersCeaDx_A(m16902getRecurringPlanSummaryNextPurchaseJxLJQgU, mfSParamArr), onClick);
    }

    public final RecurringPlanUiState.EmptyStateBanner mapEmptyStateBanner(boolean discoverInstrumentsMode, Platform platform, Function0<Unit> onCtaClick) {
        String m12700smithersCeaDx_A;
        String m12700smithersCeaDx_A2;
        String m12700smithersCeaDx_A3;
        List listOf;
        HugeIcons icon;
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
        if (discoverInstrumentsMode) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16880getRecurringPlanEmptyCardCtaJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16882getRecurringPlanEmptyCardDescriptionJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16885getRecurringPlanEmptyCardTitleJxLJQgU(), new MfSParam[0]);
            FeatureItem[] featureItemArr = new FeatureItem[3];
            featureItemArr[0] = new FeatureItem(HugeIcons.INSTANCE.getIcon("pie-chart"), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16870getRecurringPlanEmptyCardBullet1TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16868getRecurringPlanEmptyCardBullet1DescriptionJxLJQgU(), new MfSParam[0]), null, 8, null);
            featureItemArr[1] = new FeatureItem(HugeIcons.INSTANCE.getIcon("filter-vertical"), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16874getRecurringPlanEmptyCardBullet2TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16872getRecurringPlanEmptyCardBullet2DescriptionJxLJQgU(), new MfSParam[0]), null, 8, null);
            if (platform == Platform.IT) {
                icon = HugeIcons.INSTANCE.getIcon("coins-euro");
            } else {
                icon = HugeIcons.INSTANCE.getIcon("coins-pound");
            }
            featureItemArr[2] = new FeatureItem(icon, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16878getRecurringPlanEmptyCardBullet3TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16876getRecurringPlanEmptyCardBullet3DescriptionJxLJQgU(), new MfSParam[0]), null, 8, null);
            listOf = CollectionsKt.listOf((Object[]) featureItemArr);
        } else {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16881getRecurringPlanEmptyCardCtaNoPortfolioJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16883getRecurringPlanEmptyCardDescriptionNoPortfolioJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16886getRecurringPlanEmptyCardTitleNoPortfolioJxLJQgU(), new MfSParam[0]);
            listOf = CollectionsKt.listOf((Object[]) new FeatureItem[]{new FeatureItem(HugeIcons.INSTANCE.getIcon("checkmark-square-01"), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16871getRecurringPlanEmptyCardBullet1TitleNoPortfolioJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16869getRecurringPlanEmptyCardBullet1DescriptionNoPortfolioJxLJQgU(), new MfSParam[0]), null, 8, null), new FeatureItem(HugeIcons.INSTANCE.getIcon("check-list"), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16875getRecurringPlanEmptyCardBullet2TitleNoPortfolioJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16873getRecurringPlanEmptyCardBullet2DescriptionNoPortfolioJxLJQgU(), new MfSParam[0]), null, 8, null), new FeatureItem(HugeIcons.INSTANCE.getIcon("filter-vertical"), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16879getRecurringPlanEmptyCardBullet3TitleNoPortfolioJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16877getRecurringPlanEmptyCardBullet3DescriptionNoPortfolioJxLJQgU(), new MfSParam[0]), null, 8, null)});
        }
        return new RecurringPlanUiState.EmptyStateBanner(m12700smithersCeaDx_A3, m12700smithersCeaDx_A2, listOf, m12700smithersCeaDx_A, onCtaClick);
    }
}
