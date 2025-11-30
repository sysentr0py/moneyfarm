package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.legacy.Invoice;
import com.moneyfarm.data.mappers.payment.InvoicesMapper;
import com.moneyfarm.domain.entities.payment.InvoiceEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PaymentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/payment/InvoiceEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PaymentRepositoryImpl$getInvoices$2", f = "PaymentRepositoryImpl.kt", i = {1}, l = {131, 132}, m = "invokeSuspend", n = {"invoices"}, s = {"L$0"})
/* loaded from: classes9.dex */
final class PaymentRepositoryImpl$getInvoices$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends InvoiceEntity>>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ PaymentRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentRepositoryImpl$getInvoices$2(PaymentRepositoryImpl paymentRepositoryImpl, Continuation<? super PaymentRepositoryImpl$getInvoices$2> continuation) {
        super(1, continuation);
        this.this$0 = paymentRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PaymentRepositoryImpl$getInvoices$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends InvoiceEntity>> continuation) {
        return invoke2((Continuation<? super List<InvoiceEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<InvoiceEntity>> continuation) {
        return ((PaymentRepositoryImpl$getInvoices$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0034, code lost:
    
        if (r6 == r0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x006c A[LOOP:0: B:7:0x0066->B:9:0x006c, LOOP_END] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        MfClientManagerDelegate mfClientManagerDelegate2;
        List list;
        InvoicesMapper invoicesMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.invoices(this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                List list2 = (List) obj;
                List<Invoice> list3 = list;
                PaymentRepositoryImpl paymentRepositoryImpl = this.this$0;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                for (Invoice invoice : list3) {
                    invoicesMapper = paymentRepositoryImpl.invoicesMapper;
                    arrayList.add(invoicesMapper.mapFrom2(TuplesKt.to(invoice, list2)));
                }
                return arrayList;
            }
            ResultKt.throwOnFailure(obj);
        }
        List list4 = (List) obj;
        mfClientManagerDelegate2 = this.this$0.mfClientManager;
        this.L$0 = list4;
        this.label = 2;
        Object invoicesDiscrepancies = mfClientManagerDelegate2.invoicesDiscrepancies(this);
        if (invoicesDiscrepancies != coroutine_suspended) {
            list = list4;
            obj = invoicesDiscrepancies;
            List list22 = (List) obj;
            List<Invoice> list32 = list;
            PaymentRepositoryImpl paymentRepositoryImpl2 = this.this$0;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list32, 10));
            while (r0.hasNext()) {
            }
            return arrayList2;
        }
        return coroutine_suspended;
    }
}
