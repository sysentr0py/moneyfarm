package com.moneyfarm.sections.paymentorder;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.moneyfarm.data.publicApi.payment.PaymentOrder;
import com.moneyfarm.data.publicApi.payment.PaymentOrderStatus;
import com.moneyfarm.data.utils.ApiResult;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PaymentOrderDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.paymentorder.PaymentOrderDetailViewModel$getPaymentOrder$1", f = "PaymentOrderDetailViewModel.kt", i = {1, 1, 1, 2, 2, 2, 3, 3, 3}, l = {77, 80, 80, 81}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT, "entry", "$i$a$-let-PaymentOrderDetailViewModel$getPaymentOrder$1$2", OnfidoLauncher.KEY_RESULT, "entry", "$i$a$-let-PaymentOrderDetailViewModel$getPaymentOrder$1$2", OnfidoLauncher.KEY_RESULT, "entry", "$i$a$-let-PaymentOrderDetailViewModel$getPaymentOrder$1$2"}, s = {"L$0", "L$2", "I$0", "L$0", "L$2", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class PaymentOrderDetailViewModel$getPaymentOrder$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $paymentOrderId;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ PaymentOrderDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentOrderDetailViewModel$getPaymentOrder$1(PaymentOrderDetailViewModel paymentOrderDetailViewModel, String str, Continuation<? super PaymentOrderDetailViewModel$getPaymentOrder$1> continuation) {
        super(2, continuation);
        this.this$0 = paymentOrderDetailViewModel;
        this.$paymentOrderId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentOrderDetailViewModel$getPaymentOrder$1(this.this$0, this.$paymentOrderId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaymentOrderDetailViewModel$getPaymentOrder$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x008c, code lost:
    
        if (r12 == r0) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0102  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        Object obj2;
        MutableLiveData mutableLiveData3;
        ApiResult apiResult;
        PaymentOrder paymentOrder;
        PaymentOrderDetailViewModel paymentOrderDetailViewModel;
        PaymentOrderDetailViewModel paymentOrderDetailViewModel2;
        int i;
        PaymentOrder paymentOrder2;
        PaymentOrderDetailViewModel paymentOrderDetailViewModel3;
        ApiResult apiResult2;
        MutableLiveData mutableLiveData4;
        Object details;
        MutableLiveData mutableLiveData5;
        MutableLiveData mutableLiveData6;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutableLiveData = this.this$0.mLoadingLiveData;
            mutableLiveData.setValue(Boxing.boxBoolean(true));
            this.label = 1;
            obj = this.this$0.getDatamanager().getPaymentOrders(new String[]{PaymentOrderStatus.Confirmed.getKey(), PaymentOrderStatus.Draft.getKey()}, this);
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    i = this.I$0;
                    paymentOrderDetailViewModel = (PaymentOrderDetailViewModel) this.L$3;
                    paymentOrder = (PaymentOrder) this.L$2;
                    paymentOrderDetailViewModel2 = (PaymentOrderDetailViewModel) this.L$1;
                    apiResult = (ApiResult) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(apiResult);
                    this.L$1 = paymentOrderDetailViewModel2;
                    this.L$2 = paymentOrder;
                    this.L$3 = null;
                    this.I$0 = i;
                    this.label = 3;
                    if (paymentOrderDetailViewModel.persistPayeeDetails((String) obj, this) != coroutine_suspended) {
                        paymentOrder2 = paymentOrder;
                        paymentOrderDetailViewModel3 = paymentOrderDetailViewModel2;
                        apiResult2 = apiResult;
                        mutableLiveData4 = paymentOrderDetailViewModel3.mPaymentOrderDetailLiveData;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(apiResult2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(paymentOrder2);
                        this.L$2 = mutableLiveData4;
                        this.I$0 = i;
                        this.label = 4;
                        details = paymentOrderDetailViewModel3.getDetails(paymentOrder2, this);
                        if (details != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutableLiveData5 = (MutableLiveData) this.L$2;
                    ResultKt.throwOnFailure(obj);
                    mutableLiveData5.setValue(obj);
                    mutableLiveData6 = this.this$0.mLoadingLiveData;
                    mutableLiveData6.setValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                }
                i = this.I$0;
                paymentOrder2 = (PaymentOrder) this.L$2;
                paymentOrderDetailViewModel3 = (PaymentOrderDetailViewModel) this.L$1;
                apiResult2 = (ApiResult) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutableLiveData4 = paymentOrderDetailViewModel3.mPaymentOrderDetailLiveData;
                this.L$0 = SpillingKt.nullOutSpilledVariable(apiResult2);
                this.L$1 = SpillingKt.nullOutSpilledVariable(paymentOrder2);
                this.L$2 = mutableLiveData4;
                this.I$0 = i;
                this.label = 4;
                details = paymentOrderDetailViewModel3.getDetails(paymentOrder2, this);
                if (details != coroutine_suspended) {
                    mutableLiveData5 = mutableLiveData4;
                    obj = details;
                    mutableLiveData5.setValue(obj);
                    mutableLiveData6 = this.this$0.mLoadingLiveData;
                    mutableLiveData6.setValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            ResultKt.throwOnFailure(obj);
        }
        ApiResult apiResult3 = (ApiResult) obj;
        if (apiResult3 instanceof ApiResult.Success) {
            Iterable iterable = (Iterable) ((ApiResult.Success) apiResult3).getValue();
            String str = this.$paymentOrderId;
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (Intrinsics.areEqual(((PaymentOrder) obj2).getId(), str)) {
                    break;
                }
            }
            PaymentOrder paymentOrder3 = (PaymentOrder) obj2;
            if (paymentOrder3 != null) {
                PaymentOrderDetailViewModel paymentOrderDetailViewModel4 = this.this$0;
                String portfolioId = paymentOrder3.getDestination().getPortfolioId();
                this.L$0 = SpillingKt.nullOutSpilledVariable(apiResult3);
                this.L$1 = paymentOrderDetailViewModel4;
                this.L$2 = paymentOrder3;
                this.L$3 = paymentOrderDetailViewModel4;
                this.I$0 = 0;
                this.label = 2;
                Object productId = paymentOrderDetailViewModel4.getProductId(portfolioId, this);
                if (productId != coroutine_suspended) {
                    apiResult = apiResult3;
                    obj = productId;
                    paymentOrder = paymentOrder3;
                    paymentOrderDetailViewModel = paymentOrderDetailViewModel4;
                    paymentOrderDetailViewModel2 = paymentOrderDetailViewModel;
                    i = 0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(apiResult);
                    this.L$1 = paymentOrderDetailViewModel2;
                    this.L$2 = paymentOrder;
                    this.L$3 = null;
                    this.I$0 = i;
                    this.label = 3;
                    if (paymentOrderDetailViewModel.persistPayeeDetails((String) obj, this) != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            final PaymentOrderDetailViewModel paymentOrderDetailViewModel5 = this.this$0;
            final String str2 = this.$paymentOrderId;
            mutableLiveData3 = paymentOrderDetailViewModel5.mErrorRetryLiveData;
            mutableLiveData3.setValue(new Function0() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailViewModel$getPaymentOrder$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$3$lambda$2;
                    invokeSuspend$lambda$3$lambda$2 = PaymentOrderDetailViewModel$getPaymentOrder$1.invokeSuspend$lambda$3$lambda$2(PaymentOrderDetailViewModel.this, str2);
                    return invokeSuspend$lambda$3$lambda$2;
                }
            });
        } else if (apiResult3 instanceof ApiResult.Error) {
            mutableLiveData2 = this.this$0.mErrorRetryLiveData;
            final PaymentOrderDetailViewModel paymentOrderDetailViewModel6 = this.this$0;
            final String str3 = this.$paymentOrderId;
            mutableLiveData2.setValue(new Function0() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailViewModel$getPaymentOrder$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$4;
                    invokeSuspend$lambda$4 = PaymentOrderDetailViewModel$getPaymentOrder$1.invokeSuspend$lambda$4(PaymentOrderDetailViewModel.this, str3);
                    return invokeSuspend$lambda$4;
                }
            });
        } else {
            throw new NoWhenBranchMatchedException();
        }
        mutableLiveData6 = this.this$0.mLoadingLiveData;
        mutableLiveData6.setValue(Boxing.boxBoolean(false));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$3$lambda$2(PaymentOrderDetailViewModel paymentOrderDetailViewModel, String str) {
        paymentOrderDetailViewModel.getPaymentOrder(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4(PaymentOrderDetailViewModel paymentOrderDetailViewModel, String str) {
        paymentOrderDetailViewModel.getPaymentOrder(str);
        return Unit.INSTANCE;
    }
}
