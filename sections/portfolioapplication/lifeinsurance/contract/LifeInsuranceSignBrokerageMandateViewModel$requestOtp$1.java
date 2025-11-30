package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateViewModel;
import com.moneyfarm.ui.OTPInputGroup;
import com.onfido.api.client.codec.binary.BaseNCodec;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LifeInsuranceSignBrokerageMandateViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateViewModel$requestOtp$1", f = "LifeInsuranceSignBrokerageMandateViewModel.kt", i = {2}, l = {74, BaseNCodec.MIME_CHUNK_SIZE, 92}, m = "invokeSuspend", n = {"sendOtpState"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class LifeInsuranceSignBrokerageMandateViewModel$requestOtp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ LifeInsuranceSignBrokerageMandateViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceSignBrokerageMandateViewModel$requestOtp$1(LifeInsuranceSignBrokerageMandateViewModel lifeInsuranceSignBrokerageMandateViewModel, Continuation<? super LifeInsuranceSignBrokerageMandateViewModel$requestOtp$1> continuation) {
        super(2, continuation);
        this.this$0 = lifeInsuranceSignBrokerageMandateViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeInsuranceSignBrokerageMandateViewModel$requestOtp$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LifeInsuranceSignBrokerageMandateViewModel$requestOtp$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x010b, code lost:
    
        if (r14.emit(r1, r13) == r0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x010d, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008f, code lost:
    
        if (r14 == r0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0054, code lost:
    
        if (r14.emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 3, null), r13) == r0) goto L49;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow protectedUiStateFlow;
        MutableStateFlow protectedUiStateFlow2;
        Datamanager datamanager;
        UserDataSource userDataSource;
        MutableStateFlow mutableStateFlow;
        UserEntity.Contacts contacts;
        LifeInsuranceSignBrokerageMandateViewModel$otpRequestTimer$1 lifeInsuranceSignBrokerageMandateViewModel$otpRequestTimer$1;
        OTPInputGroup.SendOtpState sendOtpState;
        MutableStateFlow mutableStateFlow2;
        Object value;
        MutableStateFlow protectedUiStateFlow3;
        LiveDataResult success;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            protectedUiStateFlow = this.this$0.getProtectedUiStateFlow();
            if (!(protectedUiStateFlow.getValue() instanceof LiveDataResult.Loading)) {
                protectedUiStateFlow2 = this.this$0.getProtectedUiStateFlow();
                this.label = 1;
            } else {
                return Unit.INSTANCE;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            ApiResult apiResult = (ApiResult) obj;
            if (apiResult instanceof ApiResult.Error) {
                MfError mfError = ((ApiResult.Error) apiResult).getMfError();
                if ((mfError != null ? mfError.getType() : null) == MfError.TYPE.AuthenticationFailed) {
                    sendOtpState = OTPInputGroup.SendOtpState.WrongPassword;
                } else {
                    sendOtpState = OTPInputGroup.SendOtpState.ServerError;
                }
            } else if (apiResult instanceof ApiResult.Success) {
                lifeInsuranceSignBrokerageMandateViewModel$otpRequestTimer$1 = this.this$0.otpRequestTimer;
                lifeInsuranceSignBrokerageMandateViewModel$otpRequestTimer$1.run();
                sendOtpState = OTPInputGroup.SendOtpState.Success;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            OTPInputGroup.SendOtpState sendOtpState2 = sendOtpState;
            mutableStateFlow2 = this.this$0._otpGroupState;
            do {
                value = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value, LifeInsuranceSignBrokerageMandateViewModel.OTPGroupState.copy$default((LifeInsuranceSignBrokerageMandateViewModel.OTPGroupState) value, null, null, false, sendOtpState2, false, 23, null)));
            protectedUiStateFlow3 = this.this$0.getProtectedUiStateFlow();
            if (sendOtpState2 == OTPInputGroup.SendOtpState.ServerError) {
                success = new LiveDataResult.Failure(MfErrorEntity.EmptyError.INSTANCE);
            } else {
                success = new LiveDataResult.Success(Unit.INSTANCE);
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(sendOtpState2);
            this.label = 3;
        }
        datamanager = this.this$0.datamanager;
        userDataSource = this.this$0.userDataSource;
        UserEntity cachedUserEntity = userDataSource.getCachedUserEntity();
        String email = (cachedUserEntity == null || (contacts = cachedUserEntity.getContacts()) == null) ? null : contacts.getEmail();
        mutableStateFlow = this.this$0._otpGroupState;
        this.label = 2;
        obj = datamanager.requestTokenForOTPRequest(email, ((LifeInsuranceSignBrokerageMandateViewModel.OTPGroupState) mutableStateFlow.getValue()).getPassword(), this);
    }
}
