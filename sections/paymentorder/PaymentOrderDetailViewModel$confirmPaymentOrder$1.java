package com.moneyfarm.sections.paymentorder;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.moneyfarm.data.publicApi.payment.ConfirmPaymentOrderRequest;
import com.moneyfarm.data.publicApi.payment.PaymentOrder;
import com.moneyfarm.data.utils.ApiResult;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.analytics.stats.b;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PaymentOrderDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.paymentorder.PaymentOrderDetailViewModel$confirmPaymentOrder$1", f = "PaymentOrderDetailViewModel.kt", i = {1, 2, 3}, l = {b.o, 113, 113, 114}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes10.dex */
public final class PaymentOrderDetailViewModel$confirmPaymentOrder$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $paymentOrderId;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PaymentOrderDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentOrderDetailViewModel$confirmPaymentOrder$1(PaymentOrderDetailViewModel paymentOrderDetailViewModel, String str, Continuation<? super PaymentOrderDetailViewModel$confirmPaymentOrder$1> continuation) {
        super(2, continuation);
        this.this$0 = paymentOrderDetailViewModel;
        this.$paymentOrderId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentOrderDetailViewModel$confirmPaymentOrder$1(this.this$0, this.$paymentOrderId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaymentOrderDetailViewModel$confirmPaymentOrder$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0069, code lost:
    
        if (r11 == r0) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00aa  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        PaymentOrderDetailViewModel paymentOrderDetailViewModel;
        ApiResult apiResult;
        ApiResult apiResult2;
        MutableLiveData mutableLiveData3;
        Object details;
        MutableLiveData mutableLiveData4;
        MutableLiveData mutableLiveData5;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableLiveData = this.this$0.mLoadingLiveData;
            mutableLiveData.setValue(Boxing.boxBoolean(true));
            this.label = 1;
            obj = this.this$0.getDatamanager().confirmPaymentOrder(this.$paymentOrderId, new ConfirmPaymentOrderRequest(null), this);
        } else {
            if (i != 1) {
                if (i == 2) {
                    paymentOrderDetailViewModel = (PaymentOrderDetailViewModel) this.L$1;
                    apiResult = (ApiResult) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = apiResult;
                    this.L$1 = null;
                    this.label = 3;
                    if (paymentOrderDetailViewModel.persistPayeeDetails((String) obj, this) != coroutine_suspended) {
                        apiResult2 = apiResult;
                        mutableLiveData3 = this.this$0.mPaymentOrderDetailLiveData;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(apiResult2);
                        this.L$1 = mutableLiveData3;
                        this.label = 4;
                        details = this.this$0.getDetails((PaymentOrder) ((ApiResult.Success) apiResult2).getValue(), this);
                        if (details != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutableLiveData4 = (MutableLiveData) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    mutableLiveData4.setValue(obj);
                    mutableLiveData5 = this.this$0.mLoadingLiveData;
                    mutableLiveData5.setValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                }
                apiResult2 = (ApiResult) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutableLiveData3 = this.this$0.mPaymentOrderDetailLiveData;
                this.L$0 = SpillingKt.nullOutSpilledVariable(apiResult2);
                this.L$1 = mutableLiveData3;
                this.label = 4;
                details = this.this$0.getDetails((PaymentOrder) ((ApiResult.Success) apiResult2).getValue(), this);
                if (details != coroutine_suspended) {
                    mutableLiveData4 = mutableLiveData3;
                    obj = details;
                    mutableLiveData4.setValue(obj);
                    mutableLiveData5 = this.this$0.mLoadingLiveData;
                    mutableLiveData5.setValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            ResultKt.throwOnFailure(obj);
        }
        ApiResult apiResult3 = (ApiResult) obj;
        if (apiResult3 instanceof ApiResult.Success) {
            paymentOrderDetailViewModel = this.this$0;
            this.L$0 = apiResult3;
            this.L$1 = paymentOrderDetailViewModel;
            this.label = 2;
            Object productId = paymentOrderDetailViewModel.getProductId(((PaymentOrder) ((ApiResult.Success) apiResult3).getValue()).getDestination().getPortfolioId(), this);
            if (productId != coroutine_suspended) {
                apiResult = apiResult3;
                obj = productId;
                this.L$0 = apiResult;
                this.L$1 = null;
                this.label = 3;
                if (paymentOrderDetailViewModel.persistPayeeDetails((String) obj, this) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (apiResult3 instanceof ApiResult.Error) {
            mutableLiveData2 = this.this$0.mErrorRetryLiveData;
            final PaymentOrderDetailViewModel paymentOrderDetailViewModel2 = this.this$0;
            final String str = this.$paymentOrderId;
            mutableLiveData2.setValue(new Function0() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailViewModel$confirmPaymentOrder$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = PaymentOrderDetailViewModel$confirmPaymentOrder$1.invokeSuspend$lambda$0(PaymentOrderDetailViewModel.this, str);
                    return invokeSuspend$lambda$0;
                }
            });
            mutableLiveData5 = this.this$0.mLoadingLiveData;
            mutableLiveData5.setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(PaymentOrderDetailViewModel paymentOrderDetailViewModel, String str) {
        paymentOrderDetailViewModel.confirmPaymentOrder(str);
        return Unit.INSTANCE;
    }
}
