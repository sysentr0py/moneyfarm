package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateViewModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import com.salesforce.marketingcloud.push.g;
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
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LifeInsuranceSignBrokerageMandateViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateViewModel$signMandate$1", f = "LifeInsuranceSignBrokerageMandateViewModel.kt", i = {2, 2, 2, 2, 3, 3}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, b.n, 122, 129}, m = "invokeSuspend", n = {"this_$iv", g.h, "$i$f$fold", "$i$a$-fold-LifeInsuranceSignBrokerageMandateViewModel$signMandate$1$2", g.h, "$i$a$-let-LifeInsuranceSignBrokerageMandateViewModel$signMandate$1$3"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "I$0"})
/* loaded from: classes10.dex */
public final class LifeInsuranceSignBrokerageMandateViewModel$signMandate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LifeInsuranceSignBrokerageMandateViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceSignBrokerageMandateViewModel$signMandate$1(LifeInsuranceSignBrokerageMandateViewModel lifeInsuranceSignBrokerageMandateViewModel, Continuation<? super LifeInsuranceSignBrokerageMandateViewModel$signMandate$1> continuation) {
        super(2, continuation);
        this.this$0 = lifeInsuranceSignBrokerageMandateViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeInsuranceSignBrokerageMandateViewModel$signMandate$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LifeInsuranceSignBrokerageMandateViewModel$signMandate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0141, code lost:
    
        if (r4.emit(r2, r17) != r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0143, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00d3, code lost:
    
        if (r4.send(r9, r17) == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009b, code lost:
    
        if (r2 == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0068, code lost:
    
        if (r2.emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 3, null), r17) == r1) goto L43;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow protectedUiStateFlow;
        MutableStateFlow protectedUiStateFlow2;
        Trackers trackers;
        LifeInsuranceRepository lifeInsuranceRepository;
        MutableStateFlow mutableStateFlow;
        Object signBrokerageMandate;
        LiveDataResult.Success failure;
        MutableStateFlow mutableStateFlow2;
        Object value;
        Channel commonSideEffectChannel;
        MutableStateFlow protectedUiStateFlow3;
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
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            signBrokerageMandate = obj;
            Either either = (Either) signBrokerageMandate;
            LifeInsuranceSignBrokerageMandateViewModel lifeInsuranceSignBrokerageMandateViewModel = this.this$0;
            if (either instanceof Either.Right) {
                Success success = (Success) ((Either.Right) either).getValue();
                commonSideEffectChannel = lifeInsuranceSignBrokerageMandateViewModel.getCommonSideEffectChannel();
                AbsLifeInsuranceStepViewModel.SideEffect.GoToRoute goToRoute = new AbsLifeInsuranceStepViewModel.SideEffect.GoToRoute(LifeInsurancePortfolioApplicationRoute.Contract.Sign.INSTANCE);
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.L$1 = SpillingKt.nullOutSpilledVariable(success);
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 3;
            } else if (either instanceof Either.Left) {
                MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either).getValue();
                if ((mfErrorEntity instanceof MfErrorEntity.ApiErrorEntity) && ((MfErrorEntity.ApiErrorEntity) mfErrorEntity).getStatusCode() == 500) {
                    mutableStateFlow2 = lifeInsuranceSignBrokerageMandateViewModel._otpGroupState;
                    do {
                        value = mutableStateFlow2.getValue();
                    } while (!mutableStateFlow2.compareAndSet(value, LifeInsuranceSignBrokerageMandateViewModel.OTPGroupState.copy$default((LifeInsuranceSignBrokerageMandateViewModel.OTPGroupState) value, null, null, false, null, true, 15, null)));
                    failure = new LiveDataResult.Success(Unit.INSTANCE);
                } else {
                    failure = new LiveDataResult.Failure(mfErrorEntity);
                }
                protectedUiStateFlow3 = this.this$0.getProtectedUiStateFlow();
                this.L$0 = SpillingKt.nullOutSpilledVariable(failure);
                this.L$1 = null;
                this.I$0 = 0;
                this.label = 4;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            failure = new LiveDataResult.Success(Unit.INSTANCE);
            protectedUiStateFlow3 = this.this$0.getProtectedUiStateFlow();
            this.L$0 = SpillingKt.nullOutSpilledVariable(failure);
            this.L$1 = null;
            this.I$0 = 0;
            this.label = 4;
        }
        trackers = this.this$0.trackers;
        trackers.trackEvent(new TrackableEvent.InsuranceMandateStarted());
        lifeInsuranceRepository = this.this$0.lifeInsuranceRepository;
        mutableStateFlow = this.this$0._otpGroupState;
        this.label = 2;
        signBrokerageMandate = lifeInsuranceRepository.signBrokerageMandate(((LifeInsuranceSignBrokerageMandateViewModel.OTPGroupState) mutableStateFlow.getValue()).getOtp(), this);
    }
}
