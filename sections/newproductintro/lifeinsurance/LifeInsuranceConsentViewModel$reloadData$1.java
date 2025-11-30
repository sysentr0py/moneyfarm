package com.moneyfarm.sections.newproductintro.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLegalRequirementsEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentViewModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LifeInsuranceConsentViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentViewModel$reloadData$1", f = "LifeInsuranceConsentViewModel.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class LifeInsuranceConsentViewModel$reloadData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LifeInsuranceConsentViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceConsentViewModel$reloadData$1(LifeInsuranceConsentViewModel lifeInsuranceConsentViewModel, Continuation<? super LifeInsuranceConsentViewModel$reloadData$1> continuation) {
        super(2, continuation);
        this.this$0 = lifeInsuranceConsentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeInsuranceConsentViewModel$reloadData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LifeInsuranceConsentViewModel$reloadData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        LifeInsuranceRepository lifeInsuranceRepository;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        LiveDataResult success;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._uiModelFlow;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, new LiveDataResult.Loading(false, null, 3, null)));
            lifeInsuranceRepository = this.this$0.lifeInsuranceRepository;
            this.label = 1;
            obj = lifeInsuranceRepository.getLifeInsuranceLegalRequirements(this);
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
        mutableStateFlow2 = this.this$0._uiModelFlow;
        do {
            value2 = mutableStateFlow2.getValue();
            if (either instanceof Either.Left) {
                success = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue());
            } else {
                if (!(either instanceof Either.Right)) {
                    throw new NoWhenBranchMatchedException();
                }
                Either.Right right = (Either.Right) either;
                success = new LiveDataResult.Success(new LifeInsuranceConsentViewModel.UIModel(((LifeInsuranceLegalRequirementsEntity) right.getValue()).getDigitalSellingAgreement(), ((LifeInsuranceLegalRequirementsEntity) right.getValue()).getDocumentationTransmissionAgreement()));
            }
        } while (!mutableStateFlow2.compareAndSet(value2, success));
        return Unit.INSTANCE;
    }
}
