package com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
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
/* compiled from: LifeInsuranceQuestionnaireIntroViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire.LifeInsuranceQuestionnaireIntroViewModel$createLifeInsurance$1", f = "LifeInsuranceQuestionnaireIntroViewModel.kt", i = {2, 3, 4, 5}, l = {19, 20, 22, 26, 29, 30}, m = "invokeSuspend", n = {"newLifeInsurance", "newLifeInsurance", "newLifeInsurance", "newLifeInsurance"}, s = {"L$0", "L$0", "L$0", "L$0"})
/* loaded from: classes10.dex */
public final class LifeInsuranceQuestionnaireIntroViewModel$createLifeInsurance$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ LifeInsuranceQuestionnaireIntroViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceQuestionnaireIntroViewModel$createLifeInsurance$1(LifeInsuranceQuestionnaireIntroViewModel lifeInsuranceQuestionnaireIntroViewModel, Continuation<? super LifeInsuranceQuestionnaireIntroViewModel$createLifeInsurance$1> continuation) {
        super(2, continuation);
        this.this$0 = lifeInsuranceQuestionnaireIntroViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeInsuranceQuestionnaireIntroViewModel$createLifeInsurance$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LifeInsuranceQuestionnaireIntroViewModel$createLifeInsurance$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a4, code lost:
    
        if (r6.send(com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel.SideEffect.ReloadParentFlow.INSTANCE, r5) == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c8, code lost:
    
        if (r6.emit(new com.moneyfarm.domain.entities.LiveDataResult.Failure((com.moneyfarm.domain.entities.error.MfErrorEntity) r3.getValue()), r5) == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ea, code lost:
    
        if (r6 == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0071, code lost:
    
        if (r6 == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0057, code lost:
    
        if (r6.emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 3, null), r5) == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x010a, code lost:
    
        if (r6.emit(new com.moneyfarm.domain.entities.LiveDataResult.Success(kotlin.Unit.INSTANCE), r5) == r0) goto L37;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0007. Please report as an issue. */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow protectedUiStateFlow;
        MutableStateFlow protectedUiStateFlow2;
        LifeInsuranceRepository lifeInsuranceRepository;
        String str;
        Either either;
        Object notifyEntityChanged;
        boolean isLifeInsuranceAlreadyCreatedError;
        MutableStateFlow protectedUiStateFlow3;
        Channel commonSideEffectChannel;
        MutableStateFlow protectedUiStateFlow4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                protectedUiStateFlow = this.this$0.getProtectedUiStateFlow();
                if (!(protectedUiStateFlow.getValue() instanceof LiveDataResult.Loading)) {
                    protectedUiStateFlow2 = this.this$0.getProtectedUiStateFlow();
                    this.label = 1;
                    break;
                } else {
                    return Unit.INSTANCE;
                }
            case 1:
                ResultKt.throwOnFailure(obj);
                lifeInsuranceRepository = this.this$0.lifeInsuranceRepository;
                str = this.this$0.applicationId;
                this.label = 2;
                obj = lifeInsuranceRepository.createLifeInsurance(str, this);
                break;
            case 2:
                ResultKt.throwOnFailure(obj);
                either = (Either) obj;
                if (!(either instanceof Either.Left)) {
                    if (either instanceof Either.Right) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        this.label = 5;
                        notifyEntityChanged = this.this$0.notifyEntityChanged((LifeInsuranceEntity) ((Either.Right) either).getValue(), this);
                        break;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    Either.Left left = (Either.Left) either;
                    isLifeInsuranceAlreadyCreatedError = LifeInsuranceQuestionnaireIntroViewModel.INSTANCE.isLifeInsuranceAlreadyCreatedError((MfErrorEntity) left.getValue());
                    if (isLifeInsuranceAlreadyCreatedError) {
                        commonSideEffectChannel = this.this$0.getCommonSideEffectChannel();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        this.label = 3;
                        break;
                    } else {
                        protectedUiStateFlow3 = this.this$0.getProtectedUiStateFlow();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        this.label = 4;
                        break;
                    }
                }
                return coroutine_suspended;
            case 3:
            case 4:
            case 6:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 5:
                either = (Either) this.L$0;
                ResultKt.throwOnFailure(obj);
                protectedUiStateFlow4 = this.this$0.getProtectedUiStateFlow();
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.label = 6;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
