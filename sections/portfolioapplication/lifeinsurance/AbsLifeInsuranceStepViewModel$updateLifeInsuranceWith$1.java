package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AbsLifeInsuranceStepViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel$updateLifeInsuranceWith$1", f = "AbsLifeInsuranceStepViewModel.kt", i = {2, 3, 4, 5}, l = {37, 38, 40, 42, 45, 46}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT}, s = {"L$0", "L$0", "L$0", "L$0"})
/* loaded from: classes10.dex */
public final class AbsLifeInsuranceStepViewModel$updateLifeInsuranceWith$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>>, Object> $apiCall;
    Object L$0;
    int label;
    final /* synthetic */ AbsLifeInsuranceStepViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbsLifeInsuranceStepViewModel$updateLifeInsuranceWith$1(AbsLifeInsuranceStepViewModel absLifeInsuranceStepViewModel, Function1<? super Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>>, ? extends Object> function1, Continuation<? super AbsLifeInsuranceStepViewModel$updateLifeInsuranceWith$1> continuation) {
        super(2, continuation);
        this.this$0 = absLifeInsuranceStepViewModel;
        this.$apiCall = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AbsLifeInsuranceStepViewModel$updateLifeInsuranceWith$1(this.this$0, this.$apiCall, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AbsLifeInsuranceStepViewModel$updateLifeInsuranceWith$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0097, code lost:
    
        if (r5.this$0.getCommonSideEffectChannel().send(com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel.SideEffect.ReloadParentFlow.INSTANCE, r5) == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00bb, code lost:
    
        if (r5.this$0.getProtectedUiStateFlow().emit(new com.moneyfarm.domain.entities.LiveDataResult.Failure((com.moneyfarm.domain.entities.error.MfErrorEntity) r3.getValue()), r5) == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00dd, code lost:
    
        if (r5.this$0.notifyEntityChanged((com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity) ((arrow.core.Either.Right) r1).getValue(), r5) == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0064, code lost:
    
        if (r6 == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0057, code lost:
    
        if (r5.this$0.getProtectedUiStateFlow().emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 3, null), r5) == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x00fd, code lost:
    
        if (r5.this$0.getProtectedUiStateFlow().emit(new com.moneyfarm.domain.entities.LiveDataResult.Success(kotlin.Unit.INSTANCE), r5) == r0) goto L37;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0007. Please report as an issue. */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Either either;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (!(this.this$0.getProtectedUiStateFlow().getValue() instanceof LiveDataResult.Loading)) {
                    this.label = 1;
                    break;
                } else {
                    return Unit.INSTANCE;
                }
            case 1:
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>>, Object> function1 = this.$apiCall;
                this.label = 2;
                obj = function1.invoke(this);
                break;
            case 2:
                ResultKt.throwOnFailure(obj);
                either = (Either) obj;
                if (either instanceof Either.Left) {
                    Either.Left left = (Either.Left) either;
                    if (!AbsLifeInsuranceStepViewModel.Companion.isInconsistentStateError((MfErrorEntity) left.getValue())) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        this.label = 4;
                        break;
                    } else {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        this.label = 3;
                        break;
                    }
                } else {
                    if (!(either instanceof Either.Right)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                    this.label = 5;
                    break;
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
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.label = 6;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
