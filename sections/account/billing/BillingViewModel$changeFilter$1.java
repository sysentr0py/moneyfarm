package com.moneyfarm.sections.account.billing;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.payment.InvoiceEntity;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.account.billing.BillingViewModel;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BillingViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.billing.BillingViewModel$changeFilter$1", f = "BillingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class BillingViewModel$changeFilter$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $year;
    int label;
    final /* synthetic */ BillingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillingViewModel$changeFilter$1(BillingViewModel billingViewModel, int i, Continuation<? super BillingViewModel$changeFilter$1> continuation) {
        super(2, continuation);
        this.this$0 = billingViewModel;
        this.$year = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BillingViewModel$changeFilter$1(this.this$0, this.$year, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BillingViewModel$changeFilter$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        List list;
        List list2;
        BillingViewModel.BillingViewState.BillingState createBillingState;
        List list3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._viewState;
            int i = this.$year;
            BillingViewModel billingViewModel = this.this$0;
            do {
                value = mutableStateFlow.getValue();
                if (i > 0) {
                    list3 = billingViewModel.mFetchedInvoices;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list3) {
                        Date parseServerDate = MfStringUtils.INSTANCE.parseServerDate(((InvoiceEntity) obj2).getIssuedAt());
                        if (parseServerDate != null) {
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(parseServerDate);
                            if (calendar.get(1) == i) {
                                arrayList.add(obj2);
                            }
                        }
                    }
                    createBillingState = billingViewModel.createBillingState(arrayList, CollectionsKt.listOf(Boxing.boxInt(i)));
                } else {
                    list = billingViewModel.mFetchedInvoices;
                    list2 = billingViewModel.mFilterYears;
                    createBillingState = billingViewModel.createBillingState(list, list2);
                }
            } while (!mutableStateFlow.compareAndSet(value, createBillingState));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
