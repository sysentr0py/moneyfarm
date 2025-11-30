package com.moneyfarm.sections.instrument.order.history;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter;
import com.moneyfarm.sections.instrument.order.model.OrderHistoryUIModel;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* compiled from: OrderHistoryViewModel.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch;", "before", "Lcom/moneyfarm/sections/instrument/order/model/OrderHistoryUIModel;", "after"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.order.history.OrderHistoryViewModel$orderHistoryStock$2$1", f = "OrderHistoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class OrderHistoryViewModel$orderHistoryStock$2$1 extends SuspendLambda implements Function3<OrderHistoryUIModel, OrderHistoryUIModel, Continuation<? super OrderHistoryAdapter.BaseSearch>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OrderHistoryViewModel$orderHistoryStock$2$1(Continuation<? super OrderHistoryViewModel$orderHistoryStock$2$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(OrderHistoryUIModel orderHistoryUIModel, OrderHistoryUIModel orderHistoryUIModel2, Continuation<? super OrderHistoryAdapter.BaseSearch> continuation) {
        OrderHistoryViewModel$orderHistoryStock$2$1 orderHistoryViewModel$orderHistoryStock$2$1 = new OrderHistoryViewModel$orderHistoryStock$2$1(continuation);
        orderHistoryViewModel$orderHistoryStock$2$1.L$0 = orderHistoryUIModel;
        orderHistoryViewModel$orderHistoryStock$2$1.L$1 = orderHistoryUIModel2;
        return orderHistoryViewModel$orderHistoryStock$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final Date date;
        OrderHistoryUIModel orderHistoryUIModel = (OrderHistoryUIModel) this.L$0;
        OrderHistoryUIModel orderHistoryUIModel2 = (OrderHistoryUIModel) this.L$1;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean z = false;
        if (orderHistoryUIModel != null && orderHistoryUIModel2 != null) {
            Calendar calendar = Calendar.getInstance();
            Date date2 = orderHistoryUIModel.getDate();
            if (date2 != null) {
                calendar.setTime(date2);
            }
            Calendar calendar2 = Calendar.getInstance();
            Date date3 = orderHistoryUIModel2.getDate();
            if (date3 != null) {
                calendar2.setTime(date3);
            }
            if (calendar.get(5) != calendar2.get(5)) {
                z = true;
            }
        }
        if ((orderHistoryUIModel != null && orderHistoryUIModel2 != null && !z) || orderHistoryUIModel2 == null || (date = orderHistoryUIModel2.getDate()) == null) {
            return null;
        }
        return new OrderHistoryAdapter.BaseSearch.HeaderDate(date) { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryViewModel$orderHistoryStock$2$1$1$1
            private final String text;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.text = MfStringUtils.INSTANCE.formatPrettyDate(date);
            }

            @Override // com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter.BaseSearch.HeaderDate
            public String getText() {
                return this.text;
            }
        };
    }
}
