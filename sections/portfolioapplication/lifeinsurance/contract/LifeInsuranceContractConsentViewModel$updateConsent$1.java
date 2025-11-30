package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.UpdateLifeInsuranceLegalRequirementsEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.analytics.stats.b;
import com.salesforce.marketingcloud.push.g;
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
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LifeInsuranceContractConsentViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentViewModel$updateConsent$1", f = "LifeInsuranceContractConsentViewModel.kt", i = {2, 3, 3}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, b.p, 121, 132}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT, g.h, "$i$a$-let-LifeInsuranceContractConsentViewModel$updateConsent$1$1"}, s = {"L$0", "L$0", "I$0"})
/* loaded from: classes10.dex */
public final class LifeInsuranceContractConsentViewModel$updateConsent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ LifeInsuranceContractConsentViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceContractConsentViewModel$updateConsent$1(LifeInsuranceContractConsentViewModel lifeInsuranceContractConsentViewModel, Continuation<? super LifeInsuranceContractConsentViewModel$updateConsent$1> continuation) {
        super(2, continuation);
        this.this$0 = lifeInsuranceContractConsentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeInsuranceContractConsentViewModel$updateConsent$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LifeInsuranceContractConsentViewModel$updateConsent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00ff, code lost:
    
        if (r15.emit(r1, r14) != r0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0101, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00de, code lost:
    
        if (r1.send(new com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel.SideEffect.GoToRoute(r6), r14) == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0094, code lost:
    
        if (r15 == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0060, code lost:
    
        if (r14.this$0.getProtectedUiStateFlow().emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 3, null), r14) == r0) goto L39;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Trackers trackers;
        LifeInsuranceRepository lifeInsuranceRepository;
        LifeInsurancePortfolioApplicationRoute.Contract.Sign sign;
        LiveDataResult.Failure failure;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.getProtectedUiStateFlow().getValue() instanceof LiveDataResult.Loading) {
                return Unit.INSTANCE;
            }
            this.label = 1;
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            Either either = (Either) obj;
            if (either instanceof Either.Left) {
                failure = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue());
                MutableStateFlow protectedUiStateFlow = this.this$0.getProtectedUiStateFlow();
                this.L$0 = SpillingKt.nullOutSpilledVariable(failure);
                this.I$0 = 0;
                this.label = 4;
            } else if (either instanceof Either.Right) {
                Channel commonSideEffectChannel = this.this$0.getCommonSideEffectChannel();
                if (this.this$0.getShowBrokerageMandate()) {
                    sign = LifeInsurancePortfolioApplicationRoute.Contract.SignBrokerageMandate.INSTANCE;
                } else {
                    sign = LifeInsurancePortfolioApplicationRoute.Contract.Sign.INSTANCE;
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.label = 3;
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
            MutableStateFlow protectedUiStateFlow2 = this.this$0.getProtectedUiStateFlow();
            this.L$0 = SpillingKt.nullOutSpilledVariable(failure);
            this.I$0 = 0;
            this.label = 4;
        }
        trackers = this.this$0.trackers;
        trackers.trackEvent(new TrackableEvent.InsuranceLegalStarted());
        lifeInsuranceRepository = this.this$0.lifeInsuranceRepository;
        this.label = 2;
        obj = lifeInsuranceRepository.updateLifeInsuranceLegalRequirements(new UpdateLifeInsuranceLegalRequirementsEntity(null, null, Boxing.boxBoolean(true), Boxing.boxBoolean(true), 3, null), this);
    }
}
