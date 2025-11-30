package com.moneyfarm.sections.addfunds;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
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
/* compiled from: SetupRecurringPaymentViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.SetupRecurringPaymentViewModel$reloadSources$1", f = "SetupRecurringPaymentViewModel.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class SetupRecurringPaymentViewModel$reloadSources$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ SetupRecurringPaymentViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetupRecurringPaymentViewModel$reloadSources$1(SetupRecurringPaymentViewModel setupRecurringPaymentViewModel, Continuation<? super SetupRecurringPaymentViewModel$reloadSources$1> continuation) {
        super(2, continuation);
        this.this$0 = setupRecurringPaymentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SetupRecurringPaymentViewModel$reloadSources$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SetupRecurringPaymentViewModel$reloadSources$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        Object userAndBankAccount;
        MutableStateFlow mutableStateFlow3;
        LiveDataResult failure;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0.userAndBankAccountsFlow;
            mutableStateFlow.setValue(new LiveDataResult.Loading(false, null, 3, null));
            mutableStateFlow2 = this.this$0.userAndBankAccountsFlow;
            this.L$0 = mutableStateFlow2;
            this.label = 1;
            userAndBankAccount = this.this$0.getUserAndBankAccount(this);
            if (userAndBankAccount == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableStateFlow3 = mutableStateFlow2;
            obj = userAndBankAccount;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableStateFlow3 = (MutableStateFlow) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Right) {
            failure = new LiveDataResult.Success((Pair) ((Either.Right) either).getValue());
        } else if (either instanceof Either.Left) {
            failure = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue());
        } else {
            throw new NoWhenBranchMatchedException();
        }
        mutableStateFlow3.setValue(failure);
        return Unit.INSTANCE;
    }
}
