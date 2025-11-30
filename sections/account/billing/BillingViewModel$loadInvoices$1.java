package com.moneyfarm.sections.account.billing;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.InvoiceEntity;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.account.billing.BillingViewModel;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
@DebugMetadata(c = "com.moneyfarm.sections.account.billing.BillingViewModel$loadInvoices$1", f = "BillingViewModel.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class BillingViewModel$loadInvoices$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BillingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillingViewModel$loadInvoices$1(BillingViewModel billingViewModel, Continuation<? super BillingViewModel$loadInvoices$1> continuation) {
        super(2, continuation);
        this.this$0 = billingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BillingViewModel$loadInvoices$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BillingViewModel$loadInvoices$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        PaymentRepository paymentRepository;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        BillingViewModel.BillingViewState.BillingState createBillingState;
        Integer num;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._viewState;
            mutableStateFlow.setValue(BillingViewModel.BillingViewState.Loading.INSTANCE);
            paymentRepository = this.this$0.paymentRepository;
            this.label = 1;
            obj = PaymentRepository.getInvoices$default(paymentRepository, null, this, 1, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Either.Right right = (Either) obj;
        BillingViewModel billingViewModel = this.this$0;
        if (right instanceof Either.Right) {
            List list6 = (List) ((Either.Right) right).getValue();
            list = billingViewModel.mFetchedInvoices;
            list.clear();
            list2 = billingViewModel.mFetchedInvoices;
            list2.addAll(list6);
            list3 = billingViewModel.mFilterYears;
            list3.clear();
            list4 = billingViewModel.mFilterYears;
            List<InvoiceEntity> list7 = list6;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
            for (InvoiceEntity invoiceEntity : list7) {
                Calendar calendar = Calendar.getInstance();
                Date parseServerDate = MfStringUtils.INSTANCE.parseServerDate(invoiceEntity.getIssuedAt());
                if (parseServerDate != null) {
                    calendar.setTime(parseServerDate);
                    num = Boxing.boxInt(calendar.get(1));
                } else {
                    num = null;
                }
                arrayList.add(num);
            }
            list4.addAll(CollectionsKt.filterNotNull(CollectionsKt.distinct(arrayList)));
            list5 = billingViewModel.mFilterYears;
            createBillingState = billingViewModel.createBillingState(list6, list5);
            right = new Either.Right(createBillingState);
        } else if (!(right instanceof Either.Left)) {
            throw new NoWhenBranchMatchedException();
        }
        BillingViewModel billingViewModel2 = this.this$0;
        if (right instanceof Either.Right) {
            BillingViewModel.BillingViewState.BillingState billingState = (BillingViewModel.BillingViewState.BillingState) ((Either.Right) right).getValue();
            mutableStateFlow3 = billingViewModel2._viewState;
            mutableStateFlow3.setValue(billingState);
        } else if (right instanceof Either.Left) {
            MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) right).getValue();
            mutableStateFlow2 = billingViewModel2._viewState;
            mutableStateFlow2.setValue(new BillingViewModel.BillingViewState.Error(mfErrorEntity));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
