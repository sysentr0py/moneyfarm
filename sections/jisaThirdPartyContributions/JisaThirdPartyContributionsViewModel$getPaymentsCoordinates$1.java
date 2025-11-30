package com.moneyfarm.sections.jisaThirdPartyContributions;

import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.publicApi.PayeeDetails;
import com.moneyfarm.data.publicApi.PaymentReferenceRequest;
import com.moneyfarm.data.publicApi.PaymentReferenceResponse;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.jisaThirdPartyContributions.JisaThirdPartyContributionsViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JisaThirdPartyContributionsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.jisaThirdPartyContributions.JisaThirdPartyContributionsViewModel$getPaymentsCoordinates$1", f = "JisaThirdPartyContributionsViewModel.kt", i = {1}, l = {74, MenuKt.OutTransitionDuration}, m = "invokeSuspend", n = {"paymentCoordinates"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class JisaThirdPartyContributionsViewModel$getPaymentsCoordinates$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $portfolioId;
    Object L$0;
    int label;
    final /* synthetic */ JisaThirdPartyContributionsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JisaThirdPartyContributionsViewModel$getPaymentsCoordinates$1(JisaThirdPartyContributionsViewModel jisaThirdPartyContributionsViewModel, String str, Continuation<? super JisaThirdPartyContributionsViewModel$getPaymentsCoordinates$1> continuation) {
        super(2, continuation);
        this.this$0 = jisaThirdPartyContributionsViewModel;
        this.$portfolioId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JisaThirdPartyContributionsViewModel$getPaymentsCoordinates$1(this.this$0, this.$portfolioId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JisaThirdPartyContributionsViewModel$getPaymentsCoordinates$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        if (r8 == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        Datamanager datamanager;
        Datamanager datamanager2;
        ApiResult apiResult;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableLiveData = this.this$0.mPaymentDetails;
            mutableLiveData.setValue(new LiveDataResult.Loading(false, null, 3, null));
            datamanager = this.this$0.datamanager;
            this.label = 1;
            obj = datamanager.getPaymentsCoordinates(Product.JisaDiscretionary.getKey(), this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                apiResult = (ApiResult) this.L$0;
                ResultKt.throwOnFailure(obj);
                ApiResult apiResult2 = (ApiResult) obj;
                if ((apiResult instanceof ApiResult.Success) || !(apiResult2 instanceof ApiResult.Success)) {
                    mutableLiveData2 = this.this$0.mPaymentDetails;
                    mutableLiveData2.setValue(new LiveDataResult.Failure(new MfErrorEntity.Undefined(new IllegalStateException("Data not available"))));
                } else {
                    mutableLiveData3 = this.this$0.mPaymentDetails;
                    mutableLiveData3.setValue(new LiveDataResult.Success(new JisaThirdPartyContributionsViewModel.PortfolioDetails((PayeeDetails) ((ApiResult.Success) apiResult).getValue(), (PaymentReferenceResponse) ((ApiResult.Success) apiResult2).getValue())));
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        ApiResult apiResult3 = (ApiResult) obj;
        datamanager2 = this.this$0.datamanager;
        this.L$0 = apiResult3;
        this.label = 2;
        Object createPaymentReference = datamanager2.createPaymentReference(new PaymentReferenceRequest("bank-transfer", new PaymentReferenceRequest.Destination(this.$portfolioId)), this);
        if (createPaymentReference != coroutine_suspended) {
            apiResult = apiResult3;
            obj = createPaymentReference;
            ApiResult apiResult22 = (ApiResult) obj;
            if (apiResult instanceof ApiResult.Success) {
            }
            mutableLiveData2 = this.this$0.mPaymentDetails;
            mutableLiveData2.setValue(new LiveDataResult.Failure(new MfErrorEntity.Undefined(new IllegalStateException("Data not available"))));
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
