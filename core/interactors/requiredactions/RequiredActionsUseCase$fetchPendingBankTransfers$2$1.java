package com.moneyfarm.core.interactors.requiredactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase;
import com.moneyfarm.data.publicApi.payment.PaymentMethodType;
import com.moneyfarm.data.publicApi.payment.PaymentOrder;
import com.moneyfarm.router.AppRoute;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RequiredActionsUseCase.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "bankTransfers", "", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$fetchPendingBankTransfers$2$1", f = "RequiredActionsUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class RequiredActionsUseCase$fetchPendingBankTransfers$2$1 extends SuspendLambda implements Function2<List<? extends PaymentOrder>, Continuation<? super Unit>, Object> {
    final /* synthetic */ LiveEvent<MfViewModel.ActivityEvent> $activityEventLiveEvent;
    final /* synthetic */ LiveEvent<AppRoute.RouteTo> $appRouterNavigationLiveEvent;
    final /* synthetic */ List<RequiredActionsUseCase.Action> $this_buildList;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequiredActionsUseCase$fetchPendingBankTransfers$2$1(List<RequiredActionsUseCase.Action> list, LiveEvent<MfViewModel.ActivityEvent> liveEvent, LiveEvent<AppRoute.RouteTo> liveEvent2, Continuation<? super RequiredActionsUseCase$fetchPendingBankTransfers$2$1> continuation) {
        super(2, continuation);
        this.$this_buildList = list;
        this.$activityEventLiveEvent = liveEvent;
        this.$appRouterNavigationLiveEvent = liveEvent2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RequiredActionsUseCase$fetchPendingBankTransfers$2$1 requiredActionsUseCase$fetchPendingBankTransfers$2$1 = new RequiredActionsUseCase$fetchPendingBankTransfers$2$1(this.$this_buildList, this.$activityEventLiveEvent, this.$appRouterNavigationLiveEvent, continuation);
        requiredActionsUseCase$fetchPendingBankTransfers$2$1.L$0 = obj;
        return requiredActionsUseCase$fetchPendingBankTransfers$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(List<? extends PaymentOrder> list, Continuation<? super Unit> continuation) {
        return invoke2((List<PaymentOrder>) list, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<PaymentOrder> list, Continuation<? super Unit> continuation) {
        return ((RequiredActionsUseCase$fetchPendingBankTransfers$2$1) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<RequiredActionsUseCase.Action> list2 = this.$this_buildList;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((PaymentOrder) obj2).getPaymentMethod().getType() == PaymentMethodType.BankTransfer) {
                arrayList.add(obj2);
            }
        }
        final Function2 function2 = new Function2() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$fetchPendingBankTransfers$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj3, Object obj4) {
                int invokeSuspend$lambda$1;
                invokeSuspend$lambda$1 = RequiredActionsUseCase$fetchPendingBankTransfers$2$1.invokeSuspend$lambda$1((PaymentOrder) obj3, (PaymentOrder) obj4);
                return Integer.valueOf(invokeSuspend$lambda$1);
            }
        };
        List<PaymentOrder> sortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$fetchPendingBankTransfers$2$1$$ExternalSyntheticLambda1
            @Override // java.util.Comparator
            public final int compare(Object obj3, Object obj4) {
                int invokeSuspend$lambda$2;
                invokeSuspend$lambda$2 = RequiredActionsUseCase$fetchPendingBankTransfers$2$1.invokeSuspend$lambda$2(Function2.this, obj3, obj4);
                return invokeSuspend$lambda$2;
            }
        });
        final LiveEvent<MfViewModel.ActivityEvent> liveEvent = this.$activityEventLiveEvent;
        final LiveEvent<AppRoute.RouteTo> liveEvent2 = this.$appRouterNavigationLiveEvent;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedWith, 10));
        for (final PaymentOrder paymentOrder : sortedWith) {
            arrayList2.add(new RequiredActionsUseCase.Action.PendingBankTransfer(paymentOrder.getAmount(), new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$fetchPendingBankTransfers$2$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$4$lambda$3;
                    invokeSuspend$lambda$4$lambda$3 = RequiredActionsUseCase$fetchPendingBankTransfers$2$1.invokeSuspend$lambda$4$lambda$3(LiveEvent.this, liveEvent2, paymentOrder);
                    return invokeSuspend$lambda$4$lambda$3;
                }
            }));
        }
        list2.addAll(arrayList2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invokeSuspend$lambda$2(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invokeSuspend$lambda$1(PaymentOrder paymentOrder, PaymentOrder paymentOrder2) {
        return paymentOrder.getCreatedAt().compareTo(paymentOrder2.getCreatedAt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4$lambda$3(LiveEvent liveEvent, LiveEvent liveEvent2, PaymentOrder paymentOrder) {
        liveEvent.postValue(MfViewModel.ActivityEvent.FinishActivity.INSTANCE);
        liveEvent2.postValue(new AppRoute.RouteToPaymentOrder(paymentOrder.getId()));
        return Unit.INSTANCE;
    }
}
