package com.moneyfarm.sections.transferout;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransferOutMoneyViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.transferout.TransferOutMoneyViewModel$availableCash$1", f = "TransferOutMoneyViewModel.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class TransferOutMoneyViewModel$availableCash$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TransferOutMoneyViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferOutMoneyViewModel$availableCash$1(TransferOutMoneyViewModel transferOutMoneyViewModel, Continuation<? super TransferOutMoneyViewModel$availableCash$1> continuation) {
        super(2, continuation);
        this.this$0 = transferOutMoneyViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferOutMoneyViewModel$availableCash$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TransferOutMoneyViewModel$availableCash$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair pair;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.getUserDataSource().getPortfolioDetail(this.this$0.getPortfolioId(), this);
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
        if (either instanceof Either.Right) {
            PortfolioDefinition portfolioDefinition = (PortfolioDefinition) ((Either.Right) either).getValue();
            pair = new Pair(Boxing.boxDouble(portfolioDefinition.getWithdrawableCash().doubleValue()), Boxing.boxDouble(portfolioDefinition.getUnsettledCash().doubleValue()));
        } else if (either instanceof Either.Left) {
            pair = new Pair(Boxing.boxDouble(0.0d), Boxing.boxDouble(0.0d));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        double doubleValue = ((Number) pair.component1()).doubleValue();
        double doubleValue2 = ((Number) pair.component2()).doubleValue();
        mutableLiveData = this.this$0.mAvailableAmountLiveData;
        mutableLiveData.postValue(Boxing.boxDouble(doubleValue >= 0.0d ? doubleValue : 0.0d));
        mutableLiveData2 = this.this$0.mUnsettledCashLiveData;
        mutableLiveData2.postValue(Boxing.boxDouble(doubleValue2));
        return Unit.INSTANCE;
    }
}
