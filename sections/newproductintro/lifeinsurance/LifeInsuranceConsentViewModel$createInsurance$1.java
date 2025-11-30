package com.moneyfarm.sections.newproductintro.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.UpdateLifeInsuranceLegalRequirementsEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LifeInsuranceConsentViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentViewModel$createInsurance$1", f = "LifeInsuranceConsentViewModel.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class LifeInsuranceConsentViewModel$createInsurance$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LifeInsuranceConsentViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceConsentViewModel$createInsurance$1(LifeInsuranceConsentViewModel lifeInsuranceConsentViewModel, Continuation<? super LifeInsuranceConsentViewModel$createInsurance$1> continuation) {
        super(2, continuation);
        this.this$0 = lifeInsuranceConsentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeInsuranceConsentViewModel$createInsurance$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LifeInsuranceConsentViewModel$createInsurance$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Trackers trackers;
        LifeInsuranceRepository lifeInsuranceRepository;
        MutableStateFlow mErrorFlow;
        Object value;
        MutableStateFlow mLoadingFlow;
        Object value2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            trackers = this.this$0.trackers;
            trackers.trackEvent(new TrackableEvent.InsuranceConsentSelected());
            lifeInsuranceRepository = this.this$0.lifeInsuranceRepository;
            this.label = 1;
            obj = lifeInsuranceRepository.updateLifeInsuranceLegalRequirements(new UpdateLifeInsuranceLegalRequirementsEntity(Boxing.boxBoolean(true), Boxing.boxBoolean(true), null, null, 12, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Left) {
            mErrorFlow = this.this$0.getMErrorFlow();
            do {
                value = mErrorFlow.getValue();
            } while (!mErrorFlow.compareAndSet(value, (MfErrorEntity) ((Either.Left) either).getValue()));
            mLoadingFlow = this.this$0.getMLoadingFlow();
            do {
                value2 = mLoadingFlow.getValue();
                ((Boolean) value2).booleanValue();
            } while (!mLoadingFlow.compareAndSet(value2, Boxing.boxBoolean(false)));
        } else {
            if (!(either instanceof Either.Right)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.createPortfolio(ProductIntroType.LIFE_INSURANCE);
        }
        return Unit.INSTANCE;
    }
}
